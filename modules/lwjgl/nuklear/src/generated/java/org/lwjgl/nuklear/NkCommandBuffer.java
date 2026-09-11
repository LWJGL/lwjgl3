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
 * struct nk_command_buffer {
 *     {@link NkBuffer struct nk_buffer} * base;
 *     {@link NkRect struct nk_rect} clip;
 *     int use_clipping;
 *     {@link NkHandle nk_handle} userdata;
 *     nk_size begin;
 *     nk_size end;
 *     nk_size last;
 * }</code></pre>
 */
@NativeType("struct nk_command_buffer")
public class NkCommandBuffer extends Struct<NkCommandBuffer> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        BASE,
        CLIP,
        USE_CLIPPING,
        USERDATA,
        BEGIN,
        END,
        LAST;

    static {
        NkRect.createSafe(NULL);
        NkHandle.createSafe(NULL);

        var layout = __struct(
            __member(POINTER_SIZE),
            __member(NkRect.SIZEOF, NkRect.ALIGNOF),
            __member(4),
            __member(NkHandle.SIZEOF, NkHandle.ALIGNOF),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        BASE = layout.offsetof(0);
        CLIP = layout.offsetof(1);
        USE_CLIPPING = layout.offsetof(2);
        USERDATA = layout.offsetof(3);
        BEGIN = layout.offsetof(4);
        END = layout.offsetof(5);
        LAST = layout.offsetof(6);
    }

    protected NkCommandBuffer(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkCommandBuffer create(long address, @Nullable ByteBuffer container) {
        return new NkCommandBuffer(address, container);
    }

    /**
     * Creates a {@code NkCommandBuffer} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkCommandBuffer(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link NkBuffer} view of the struct pointed to by the {@code base} field. */
    public @Nullable @NativeType("struct nk_buffer *") NkBuffer base() { return nbase(address()); }
    /** @return a {@link NkRect} view of the {@code clip} field. */
    public @NativeType("struct nk_rect") NkRect clip() { return nclip(address()); }
    /** @return the value of the {@code use_clipping} field. */
    public int use_clipping() { return nuse_clipping(address()); }
    /** @return a {@link NkHandle} view of the {@code userdata} field. */
    public @NativeType("nk_handle") NkHandle userdata() { return nuserdata(address()); }
    /** @return the value of the {@code begin} field. */
    public @NativeType("nk_size") long begin() { return nbegin(address()); }
    /** @return the value of the {@code end} field. */
    public @NativeType("nk_size") long end() { return nend(address()); }
    /** @return the value of the {@code last} field. */
    public @NativeType("nk_size") long last() { return nlast(address()); }

    // -----------------------------------

    /** Returns a new {@code NkCommandBuffer} instance for the specified memory address. */
    public static NkCommandBuffer create(long address) {
        return new NkCommandBuffer(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkCommandBuffer createSafe(long address) {
        return address == NULL ? null : new NkCommandBuffer(address, null);
    }

    /**
     * Create a {@link NkCommandBuffer.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkCommandBuffer.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkCommandBuffer.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #base() base}. */
    public static @Nullable NkBuffer nbase(long struct) { return NkBuffer.createSafe(memGetAddress(struct + NkCommandBuffer.BASE)); }
    /** Unsafe version of {@link #clip() clip}. */
    public static NkRect nclip(long struct) { return NkRect.create(struct + NkCommandBuffer.CLIP); }
    /** Unsafe version of {@link #use_clipping() use_clipping}. */
    public static int nuse_clipping(long struct) { return memGetInt(struct + NkCommandBuffer.USE_CLIPPING); }
    /** Unsafe version of {@link #userdata() userdata}. */
    public static NkHandle nuserdata(long struct) { return NkHandle.create(struct + NkCommandBuffer.USERDATA); }
    /** Unsafe version of {@link #begin() begin}. */
    public static long nbegin(long struct) { return memGetAddress(struct + NkCommandBuffer.BEGIN); }
    /** Unsafe version of {@link #end() end}. */
    public static long nend(long struct) { return memGetAddress(struct + NkCommandBuffer.END); }
    /** Unsafe version of {@link #last() last}. */
    public static long nlast(long struct) { return memGetAddress(struct + NkCommandBuffer.LAST); }

    // -----------------------------------

    /** An array of {@link NkCommandBuffer} structs. */
    public static class Buffer extends StructBuffer<NkCommandBuffer, Buffer> {

        private static final NkCommandBuffer ELEMENT_FACTORY = NkCommandBuffer.create(-1L);

        /**
         * Creates a new {@code NkCommandBuffer.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkCommandBuffer#SIZEOF}, and its mark will be undefined.</p>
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
        protected NkCommandBuffer getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link NkBuffer} view of the struct pointed to by the {@code base} field. */
        public @Nullable @NativeType("struct nk_buffer *") NkBuffer base() { return NkCommandBuffer.nbase(address()); }
        /** @return a {@link NkRect} view of the {@code clip} field. */
        public @NativeType("struct nk_rect") NkRect clip() { return NkCommandBuffer.nclip(address()); }
        /** @return the value of the {@code use_clipping} field. */
        public int use_clipping() { return NkCommandBuffer.nuse_clipping(address()); }
        /** @return a {@link NkHandle} view of the {@code userdata} field. */
        public @NativeType("nk_handle") NkHandle userdata() { return NkCommandBuffer.nuserdata(address()); }
        /** @return the value of the {@code begin} field. */
        public @NativeType("nk_size") long begin() { return NkCommandBuffer.nbegin(address()); }
        /** @return the value of the {@code end} field. */
        public @NativeType("nk_size") long end() { return NkCommandBuffer.nend(address()); }
        /** @return the value of the {@code last} field. */
        public @NativeType("nk_size") long last() { return NkCommandBuffer.nlast(address()); }

    }

}