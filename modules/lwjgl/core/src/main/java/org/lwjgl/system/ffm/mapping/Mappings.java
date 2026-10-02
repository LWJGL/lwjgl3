/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm.mapping;

import java.lang.foreign.*;
import java.util.*;

final class Mappings {
    private Mappings() { }

    static String typeName(MemoryLayout layout) {
        var name = layout.name();
        return name.isPresent() ? name.get() : switch (layout) {
            case StructLayout _ -> "struct";
            case UnionLayout _ -> "union";
            default -> throw new IllegalArgumentException("Layout must be named");
        };
    }

    static String nameConst(MemoryLayout layout) {
        return typeName(layout) + " const";
    }

    static void check(MemoryLayout layout) {
        if (layout.name().isEmpty()) {
            throw new IllegalArgumentException("Layout must be named");
        }
    }

    @SuppressWarnings("unchecked")
    static <L extends MemoryLayout> L withByteAlignment(L layout, long byteAlignment) {
        if (layout.byteAlignment() == byteAlignment) {
            return layout;
        }
        try {
            // Changing the alignment preserves the layout kind.
            return (L)layout.withByteAlignment(byteAlignment);
        } catch (IllegalArgumentException e) {
            // The current alignment may be stronger than the members or elements require.
            long minimum = switch (layout) {
                case SequenceLayout sequence -> sequence.elementLayout().byteAlignment();
                case GroupLayout group -> group.memberLayouts().stream().mapToLong(MemoryLayout::byteAlignment).max().orElse(1L);
                default -> throw new AssertionError(layout);
            };
            throw new IllegalArgumentException(
                "Invalid byte alignment " + byteAlignment + " for '" + typeName(layout) + "'. Expected a power of two of at least " + minimum, e
            );
        }
    }

    static MemoryLayout[] memberLayouts(List<? extends GroupMapping.Member> members) {
        var layouts = new MemoryLayout[members.size()];
        var names = HashSet.<String>newHashSet(members.size());
        for (int i = 0; i < layouts.length; i++) {
            var member = members.get(i);
            checkName(member, names);
            layouts[i] = member.layout();
        }
        return layouts;
    }

    private static void checkName(GroupMapping.Member member, Set<String> names) {
        switch (member) {
            case GroupMapping.Field field -> {
                if (!names.add(field.name())) {
                    throw new IllegalArgumentException("Duplicate group member '" + field.name() + "'");
                }
            }
            case GroupMapping.Anonymous group -> {
                for (var nested : group.mapping().members()) {
                    checkName(nested, names);
                }
            }
            case GroupMapping.Padding _ -> { }
        }
    }
}