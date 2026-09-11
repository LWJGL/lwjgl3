/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct nk_mouse_button {
 *     nk_bool down;
 *     unsigned int clicked;
 *     {@link NkVec2 struct nk_vec2} clicked_pos;
 * }</code></pre>
 */
@NativeType("struct nk_mouse_button")
public class NkMouseButton extends Struct<NkMouseButton> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        DOWN,
        CLICKED,
        CLICKED_POS;

    static {
        NkVec2.createSafe(NULL);

        var layout = __struct(
            __member(1),
            __member(4),
            __member(NkVec2.SIZEOF, NkVec2.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        DOWN = layout.offsetof(0);
        CLICKED = layout.offsetof(1);
        CLICKED_POS = layout.offsetof(2);
    }

    protected NkMouseButton(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkMouseButton create(long address, @Nullable ByteBuffer container) {
        return new NkMouseButton(address, container);
    }

    /**
     * Creates a {@code NkMouseButton} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkMouseButton(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code down} field. */
    public @NativeType("nk_bool") boolean down() { return ndown(address()); }
    /** @return the value of the {@code clicked} field. */
    public @NativeType("unsigned int") int clicked() { return nclicked(address()); }
    /** @return a {@link NkVec2} view of the {@code clicked_pos} field. */
    public @NativeType("struct nk_vec2") NkVec2 clicked_pos() { return nclicked_pos(address()); }

    // -----------------------------------

    /** Returns a new {@code NkMouseButton} instance for the specified memory address. */
    public static NkMouseButton create(long address) {
        return new NkMouseButton(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkMouseButton createSafe(long address) {
        return address == NULL ? null : new NkMouseButton(address, null);
    }

    /**
     * Create a {@link NkMouseButton.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkMouseButton.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkMouseButton.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #down() down}. */
    public static boolean ndown(long struct) { return memGetByte(struct + NkMouseButton.DOWN) != 0; }
    /** Unsafe version of {@link #clicked() clicked}. */
    public static int nclicked(long struct) { return memGetInt(struct + NkMouseButton.CLICKED); }
    /** Unsafe version of {@link #clicked_pos() clicked_pos}. */
    public static NkVec2 nclicked_pos(long struct) { return NkVec2.create(struct + NkMouseButton.CLICKED_POS); }

    // -----------------------------------

    /** An array of {@link NkMouseButton} structs. */
    public static class Buffer extends StructBuffer<NkMouseButton, Buffer> {

        private static final NkMouseButton ELEMENT_FACTORY = NkMouseButton.create(-1L);

        /**
         * Creates a new {@code NkMouseButton.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkMouseButton#SIZEOF}, and its mark will be undefined.</p>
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
        protected NkMouseButton getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code down} field. */
        public @NativeType("nk_bool") boolean down() { return NkMouseButton.ndown(address()); }
        /** @return the value of the {@code clicked} field. */
        public @NativeType("unsigned int") int clicked() { return NkMouseButton.nclicked(address()); }
        /** @return a {@link NkVec2} view of the {@code clicked_pos} field. */
        public @NativeType("struct nk_vec2") NkVec2 clicked_pos() { return NkMouseButton.nclicked_pos(address()); }

    }

}