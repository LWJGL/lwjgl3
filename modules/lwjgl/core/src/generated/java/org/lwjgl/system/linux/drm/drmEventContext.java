/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.linux.drm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct drmEventContext {
 *     int version;
 *     void (* vblank_handler) (int fd, unsigned int sequence, unsigned int tv_sec, unsigned int tv_usec, void * user_data);
 *     void (* page_flip_handler) (int fd, unsigned int sequence, unsigned int tv_sec, unsigned int tv_usec, void * user_data);
 *     void (* page_flip_handler2) (int fd, unsigned int sequence, unsigned int tv_sec, unsigned int tv_usec, unsigned int crtc_id, void * user_data);
 *     void (* sequence_handler) (int fd, uint64_t sequence, uint64_t ns, uint64_t user_data);
 * }}</pre>
 */
public class drmEventContext extends Struct<drmEventContext> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        VERSION,
        VBLANK_HANDLER,
        PAGE_FLIP_HANDLER,
        PAGE_FLIP_HANDLER2,
        SEQUENCE_HANDLER;

    static {
        java.util.Objects.requireNonNull(vblank_handlerI.DESCRIPTOR);
        java.util.Objects.requireNonNull(page_flip_handlerI.DESCRIPTOR);
        java.util.Objects.requireNonNull(page_flip_handler2I.DESCRIPTOR);
        java.util.Objects.requireNonNull(sequence_handlerI.DESCRIPTOR);

        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        VERSION = layout.offsetof(0);
        VBLANK_HANDLER = layout.offsetof(1);
        PAGE_FLIP_HANDLER = layout.offsetof(2);
        PAGE_FLIP_HANDLER2 = layout.offsetof(3);
        SEQUENCE_HANDLER = layout.offsetof(4);
    }

    protected drmEventContext(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmEventContext create(long address, @Nullable ByteBuffer container) {
        return new drmEventContext(address, container);
    }

    /**
     * Creates a {@code drmEventContext} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmEventContext(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code version} field. */
    public int version() { return nversion(address()); }
    /** @return the value of the {@code vblank_handler} field. */
    @NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, void *)")
    public vblank_handler vblank_handler() { return nvblank_handler(address()); }
    /** @return the value of the {@code page_flip_handler} field. */
    @NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, void *)")
    public page_flip_handler page_flip_handler() { return npage_flip_handler(address()); }
    /** @return the value of the {@code page_flip_handler2} field. */
    @NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, unsigned int, void *)")
    public page_flip_handler2 page_flip_handler2() { return npage_flip_handler2(address()); }
    /** @return the value of the {@code sequence_handler} field. */
    @NativeType("void (*) (int, uint64_t, uint64_t, uint64_t)")
    public sequence_handler sequence_handler() { return nsequence_handler(address()); }

    /** Sets the specified value to the {@code version} field. */
    public drmEventContext version(int value) { nversion(address(), value); return this; }
    /** Sets the specified value to the {@code vblank_handler} field. */
    public drmEventContext vblank_handler(@NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, void *)") vblank_handlerI value) { nvblank_handler(address(), value); return this; }
    /** Sets the specified value to the {@code page_flip_handler} field. */
    public drmEventContext page_flip_handler(@NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, void *)") page_flip_handlerI value) { npage_flip_handler(address(), value); return this; }
    /** Sets the specified value to the {@code page_flip_handler2} field. */
    public drmEventContext page_flip_handler2(@NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, unsigned int, void *)") page_flip_handler2I value) { npage_flip_handler2(address(), value); return this; }
    /** Sets the specified value to the {@code sequence_handler} field. */
    public drmEventContext sequence_handler(@NativeType("void (*) (int, uint64_t, uint64_t, uint64_t)") sequence_handlerI value) { nsequence_handler(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmEventContext set(
        int version,
        vblank_handlerI vblank_handler,
        page_flip_handlerI page_flip_handler,
        page_flip_handler2I page_flip_handler2,
        sequence_handlerI sequence_handler
    ) {
        version(version);
        vblank_handler(vblank_handler);
        page_flip_handler(page_flip_handler);
        page_flip_handler2(page_flip_handler2);
        sequence_handler(sequence_handler);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmEventContext set(drmEventContext src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmEventContext} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmEventContext malloc() {
        return new drmEventContext(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmEventContext} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmEventContext calloc() {
        return new drmEventContext(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmEventContext} instance allocated with {@link BufferUtils}. */
    public static drmEventContext create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmEventContext(memAddress(container), container);
    }

    /** Returns a new {@code drmEventContext} instance for the specified memory address. */
    public static drmEventContext create(long address) {
        return new drmEventContext(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmEventContext createSafe(long address) {
        return address == NULL ? null : new drmEventContext(address, null);
    }

    /**
     * Returns a new {@link drmEventContext.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmEventContext.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmEventContext.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmEventContext.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmEventContext.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmEventContext.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmEventContext.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmEventContext.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmEventContext.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmEventContext} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmEventContext malloc(MemoryStack stack) {
        return new drmEventContext(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmEventContext} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmEventContext calloc(MemoryStack stack) {
        return new drmEventContext(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmEventContext.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmEventContext.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmEventContext.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmEventContext.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #version}. */
    public static int nversion(long struct) { return memGetInt(struct + drmEventContext.VERSION); }
    /** Unsafe version of {@link #vblank_handler}. */
    public static vblank_handler nvblank_handler(long struct) { return vblank_handler.create(memGetAddress(struct + drmEventContext.VBLANK_HANDLER)); }
    /** Unsafe version of {@link #page_flip_handler}. */
    public static page_flip_handler npage_flip_handler(long struct) { return page_flip_handler.create(memGetAddress(struct + drmEventContext.PAGE_FLIP_HANDLER)); }
    /** Unsafe version of {@link #page_flip_handler2}. */
    public static page_flip_handler2 npage_flip_handler2(long struct) { return page_flip_handler2.create(memGetAddress(struct + drmEventContext.PAGE_FLIP_HANDLER2)); }
    /** Unsafe version of {@link #sequence_handler}. */
    public static sequence_handler nsequence_handler(long struct) { return sequence_handler.create(memGetAddress(struct + drmEventContext.SEQUENCE_HANDLER)); }

    /** Unsafe version of {@link #version(int) version}. */
    public static void nversion(long struct, int value) { memPutInt(struct + drmEventContext.VERSION, value); }
    /** Unsafe version of {@link #vblank_handler(vblank_handlerI) vblank_handler}. */
    public static void nvblank_handler(long struct, vblank_handlerI value) { memPutAddress(struct + drmEventContext.VBLANK_HANDLER, value.address()); }
    /** Unsafe version of {@link #page_flip_handler(page_flip_handlerI) page_flip_handler}. */
    public static void npage_flip_handler(long struct, page_flip_handlerI value) { memPutAddress(struct + drmEventContext.PAGE_FLIP_HANDLER, value.address()); }
    /** Unsafe version of {@link #page_flip_handler2(page_flip_handler2I) page_flip_handler2}. */
    public static void npage_flip_handler2(long struct, page_flip_handler2I value) { memPutAddress(struct + drmEventContext.PAGE_FLIP_HANDLER2, value.address()); }
    /** Unsafe version of {@link #sequence_handler(sequence_handlerI) sequence_handler}. */
    public static void nsequence_handler(long struct, sequence_handlerI value) { memPutAddress(struct + drmEventContext.SEQUENCE_HANDLER, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmEventContext.VBLANK_HANDLER));
        check(memGetAddress(struct + drmEventContext.PAGE_FLIP_HANDLER));
        check(memGetAddress(struct + drmEventContext.PAGE_FLIP_HANDLER2));
        check(memGetAddress(struct + drmEventContext.SEQUENCE_HANDLER));
    }

    // -----------------------------------

    /** An array of {@link drmEventContext} structs. */
    public static class Buffer extends StructBuffer<drmEventContext, Buffer> implements NativeResource {

        private static final drmEventContext ELEMENT_FACTORY = drmEventContext.create(-1L);

        /**
         * Creates a new {@code drmEventContext.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmEventContext#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmEventContext getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code version} field. */
        public int version() { return drmEventContext.nversion(address()); }
        /** @return the value of the {@code vblank_handler} field. */
        @NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, void *)")
        public vblank_handler vblank_handler() { return drmEventContext.nvblank_handler(address()); }
        /** @return the value of the {@code page_flip_handler} field. */
        @NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, void *)")
        public page_flip_handler page_flip_handler() { return drmEventContext.npage_flip_handler(address()); }
        /** @return the value of the {@code page_flip_handler2} field. */
        @NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, unsigned int, void *)")
        public page_flip_handler2 page_flip_handler2() { return drmEventContext.npage_flip_handler2(address()); }
        /** @return the value of the {@code sequence_handler} field. */
        @NativeType("void (*) (int, uint64_t, uint64_t, uint64_t)")
        public sequence_handler sequence_handler() { return drmEventContext.nsequence_handler(address()); }

        /** Sets the specified value to the {@code version} field. */
        public drmEventContext.Buffer version(int value) { drmEventContext.nversion(address(), value); return this; }
        /** Sets the specified value to the {@code vblank_handler} field. */
        public drmEventContext.Buffer vblank_handler(@NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, void *)") vblank_handlerI value) { drmEventContext.nvblank_handler(address(), value); return this; }
        /** Sets the specified value to the {@code page_flip_handler} field. */
        public drmEventContext.Buffer page_flip_handler(@NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, void *)") page_flip_handlerI value) { drmEventContext.npage_flip_handler(address(), value); return this; }
        /** Sets the specified value to the {@code page_flip_handler2} field. */
        public drmEventContext.Buffer page_flip_handler2(@NativeType("void (*) (int, unsigned int, unsigned int, unsigned int, unsigned int, void *)") page_flip_handler2I value) { drmEventContext.npage_flip_handler2(address(), value); return this; }
        /** Sets the specified value to the {@code sequence_handler} field. */
        public drmEventContext.Buffer sequence_handler(@NativeType("void (*) (int, uint64_t, uint64_t, uint64_t)") sequence_handlerI value) { drmEventContext.nsequence_handler(address(), value); return this; }

    }

}