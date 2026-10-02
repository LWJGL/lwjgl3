/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm.mapping;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.util.*;

/**
 * A mapping for a group layout.
 *
 * <p>A group mapping is defined by its {@link #members}. The group layout is derived from the member mappings. Each field name must be unique in
 * its scope, including fields promoted from anonymous groups. Group binders are stored as their underlying mappings.</p>
 *
 * <p>For an anonymous group, derived pointer, array and const names use {@code struct} or {@code union} as the type name. Use {@link #typedef}
 * to give the group a specific name.</p>
 *
 * @param <L> the group layout type
 */
public interface GroupMapping<L extends GroupLayout>
    extends DataMapping<L> {

    /** A member of a group mapping: a named {@link Field}, an {@link Anonymous} group or {@link Padding}. */
    sealed interface Member permits Field, Anonymous, Padding {
        /**
         * Derives the member layout. This may create a new layout on each call. To reuse an existing layout, use the corresponding entry in the
         * enclosing group's {@link GroupLayout#memberLayouts() member layouts}.
         *
         * @return the member layout
         */
        MemoryLayout layout();
    }

    /**
     * A named group member.
     *
     * <p>The member layout uses the field name and preserves the alignment of the type mapping.</p>
     *
     * @param name    the member name, which must be non-blank and cannot contain a dot
     * @param mapping the member type mapping
     */
    record Field(String name, DataMapping<?> mapping) implements Member {
        public Field {
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(mapping, "mapping");
            if (name.isBlank() || name.indexOf('.') != -1) {
                throw new IllegalArgumentException("Invalid group member name '" + name + "'");
            }
            if (mapping instanceof GroupBinder<?, ?> binder) {
                mapping = binder.mapping();
            }
        }

        @Override
        public MemoryLayout layout() {
            return mapping.layout().withName(name);
        }
    }

    /** A nested group whose members are promoted to the enclosing scope. */
    record Anonymous(GroupMapping<?> mapping) implements Member {
        public Anonymous {
            Objects.requireNonNull(mapping, "mapping");
            if (mapping instanceof GroupBinder<?, ?> binder) {
                mapping = binder.mapping();
            }
        }

        @Override
        public GroupLayout layout() {
            var layout = mapping.layout();
            return layout.name().isEmpty() ? layout : layout.withoutName();
        }
    }

    /**
     * Padding between or after the members of a group.
     *
     * @param byteSize the padding size, in bytes
     */
    record Padding(long byteSize) implements Member {
        public Padding {
            if (byteSize <= 0L) {
                throw new IllegalArgumentException("Padding size must be positive: " + byteSize);
            }
        }

        @Override
        public PaddingLayout layout() {
            return MemoryLayout.paddingLayout(byteSize);
        }
    }

    /**
     * Returns the group members.
     *
     * <p>The list corresponds 1-to-1 with {@link GroupLayout#memberLayouts}: the member at index {@code i} describes the member layout at index {@code i}.
     * A nested group member maps to a {@code GroupMapping}, which provides its own members.</p>
     *
     * <p>The member mappings complement the member layouts with information that a {@link MemoryLayout} cannot express, such as the signedness of integer
     * members.</p>
     *
     * @return the group members
     */
    List<Member> members();

    /**
     * Returns the type mapping of a field, including fields promoted from anonymous groups at each level.
     *
     * @param name the field name or dotted path, e.g. {@code header.length}
     *
     * @throws IllegalArgumentException if the field is missing
     */
    default DataMapping<?> member(String name) {
        var mapping = findMember(name, 0);
        if (mapping == null) {
            throw new IllegalArgumentException("Unknown group member '" + name + "'");
        }
        return mapping;
    }

    private @Nullable DataMapping<?> findMember(String path, int start) {
        for (var member : members()) {
            switch (member) {
                case Field(var name, var mapping) -> {
                    if (path.startsWith(name, start)) {
                        int end = start + name.length();
                        if (end == path.length()) {
                            return mapping;
                        }
                        if (path.charAt(end) == '.' && mapping instanceof GroupMapping<?> group) {
                            return group.findMember(path, end + 1);
                        }
                    }
                }
                case Anonymous group -> {
                    var mapping = group.mapping().findMember(path, start);
                    if (mapping != null) {
                        return mapping;
                    }
                }
                case Padding _ -> { }
            }
        }
        return null;
    }

    @Override GroupMapping<L> withByteAlignment(long byteAlignment);
    @Override GroupMapping<L> typedef(String name);
    @Override GroupMapping<L> cconst();
}