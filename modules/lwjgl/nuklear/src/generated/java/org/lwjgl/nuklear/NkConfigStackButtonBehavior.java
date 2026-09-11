/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct nk_config_stack_button_behavior {
 *     int head;
 *     {@link NkConfigStackButtonBehaviorElement struct nk_config_stack_button_behavior_element} elements[8];
 * }</code></pre>
 */
@NativeType("struct nk_config_stack_button_behavior")
public class NkConfigStackButtonBehavior extends Struct<NkConfigStackButtonBehavior> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        HEAD,
        ELEMENTS;

    static {
        NkConfigStackButtonBehaviorElement.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __array(NkConfigStackButtonBehaviorElement.SIZEOF, NkConfigStackButtonBehaviorElement.ALIGNOF, 8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        HEAD = layout.offsetof(0);
        ELEMENTS = layout.offsetof(1);
    }

    protected NkConfigStackButtonBehavior(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkConfigStackButtonBehavior create(long address, @Nullable ByteBuffer container) {
        return new NkConfigStackButtonBehavior(address, container);
    }

    /**
     * Creates a {@code NkConfigStackButtonBehavior} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkConfigStackButtonBehavior(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code head} field. */
    public int head() { return nhead(address()); }
    /** @return a {@link NkConfigStackButtonBehaviorElement}.Buffer view of the {@code elements} field. */
    public @NativeType("struct nk_config_stack_button_behavior_element[8]") NkConfigStackButtonBehaviorElement.Buffer elements() { return nelements(address()); }
    /** @return a {@link NkConfigStackButtonBehaviorElement} view of the struct at the specified index of the {@code elements} field. */
    public @NativeType("struct nk_config_stack_button_behavior_element") NkConfigStackButtonBehaviorElement elements(int index) { return nelements(address(), index); }

    // -----------------------------------

    /** Returns a new {@code NkConfigStackButtonBehavior} instance for the specified memory address. */
    public static NkConfigStackButtonBehavior create(long address) {
        return new NkConfigStackButtonBehavior(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkConfigStackButtonBehavior createSafe(long address) {
        return address == NULL ? null : new NkConfigStackButtonBehavior(address, null);
    }

    /**
     * Create a {@link NkConfigStackButtonBehavior.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkConfigStackButtonBehavior.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkConfigStackButtonBehavior.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #head() head}. */
    public static int nhead(long struct) { return memGetInt(struct + NkConfigStackButtonBehavior.HEAD); }
    /** Unsafe version of {@link #elements() elements}. */
    public static NkConfigStackButtonBehaviorElement.Buffer nelements(long struct) { return NkConfigStackButtonBehaviorElement.create(struct + NkConfigStackButtonBehavior.ELEMENTS, 8); }
    /** Unsafe version of {@link #elements(int) elements}. */
    public static NkConfigStackButtonBehaviorElement nelements(long struct, int index) { return NkConfigStackButtonBehaviorElement.create(struct + NkConfigStackButtonBehavior.ELEMENTS + check(index, 8) * NkConfigStackButtonBehaviorElement.SIZEOF); }

    // -----------------------------------

    /** An array of {@link NkConfigStackButtonBehavior} structs. */
    public static class Buffer extends StructBuffer<NkConfigStackButtonBehavior, Buffer> {

        private static final NkConfigStackButtonBehavior ELEMENT_FACTORY = NkConfigStackButtonBehavior.create(-1L);

        /**
         * Creates a new {@code NkConfigStackButtonBehavior.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkConfigStackButtonBehavior#SIZEOF}, and its mark will be undefined.</p>
         *
         * <p>The created buffer instance holds a strong reference to the container object.</p>
         */
        public Buffer(ByteBuffer container) {
            super(container, container.remaining() / SIZEOF);
        }

        public Buffer(long address, int cap) {
            super(address, null, -1, 0, cap, cap);
        }

        Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
            super(address, container, mark, pos, lim, cap);
        }

        @Override
        protected Buffer self() {
            return this;
        }

        @Override
        protected Buffer create(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
            return new Buffer(address, container, mark, position, limit, capacity);
        }

        @Override
        protected NkConfigStackButtonBehavior getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code head} field. */
        public int head() { return NkConfigStackButtonBehavior.nhead(address()); }
        /** @return a {@link NkConfigStackButtonBehaviorElement}.Buffer view of the {@code elements} field. */
        public @NativeType("struct nk_config_stack_button_behavior_element[8]") NkConfigStackButtonBehaviorElement.Buffer elements() { return NkConfigStackButtonBehavior.nelements(address()); }
        /** @return a {@link NkConfigStackButtonBehaviorElement} view of the struct at the specified index of the {@code elements} field. */
        public @NativeType("struct nk_config_stack_button_behavior_element") NkConfigStackButtonBehaviorElement elements(int index) { return NkConfigStackButtonBehavior.nelements(address(), index); }

    }

}