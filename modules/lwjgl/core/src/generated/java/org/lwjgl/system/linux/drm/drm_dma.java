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
 * struct drm_dma {
 *     int context;
 *     int send_count;
 *     int * send_indices;
 *     int * send_sizes;
 *     enum drm_dma_flags flags;
 *     int request_count;
 *     int request_size;
 *     int * request_indices;
 *     int * request_sizes;
 *     int granted_count;
 * }}</pre>
 */
@NativeType("struct drm_dma")
public class drm_dma extends Struct<drm_dma> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        CONTEXT,
        SEND_COUNT,
        SEND_INDICES,
        SEND_SIZES,
        FLAGS,
        REQUEST_COUNT,
        REQUEST_SIZE,
        REQUEST_INDICES,
        REQUEST_SIZES,
        GRANTED_COUNT;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        CONTEXT = layout.offsetof(0);
        SEND_COUNT = layout.offsetof(1);
        SEND_INDICES = layout.offsetof(2);
        SEND_SIZES = layout.offsetof(3);
        FLAGS = layout.offsetof(4);
        REQUEST_COUNT = layout.offsetof(5);
        REQUEST_SIZE = layout.offsetof(6);
        REQUEST_INDICES = layout.offsetof(7);
        REQUEST_SIZES = layout.offsetof(8);
        GRANTED_COUNT = layout.offsetof(9);
    }

    protected drm_dma(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_dma create(long address, @Nullable ByteBuffer container) {
        return new drm_dma(address, container);
    }

    /**
     * Creates a {@code drm_dma} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_dma(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code context} field. */
    public int context() { return ncontext(address()); }
    /** @return the value of the {@code send_count} field. */
    public int send_count() { return nsend_count(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code send_indices} field. */
    @NativeType("int *")
    public IntBuffer send_indices(int capacity) { return nsend_indices(address(), capacity); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code send_sizes} field. */
    @NativeType("int *")
    public IntBuffer send_sizes(int capacity) { return nsend_sizes(address(), capacity); }
    /** @return the value of the {@code flags} field. */
    @NativeType("enum drm_dma_flags")
    public int flags() { return nflags(address()); }
    /** @return the value of the {@code request_count} field. */
    public int request_count() { return nrequest_count(address()); }
    /** @return the value of the {@code request_size} field. */
    public int request_size() { return nrequest_size(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code request_indices} field. */
    @NativeType("int *")
    public IntBuffer request_indices(int capacity) { return nrequest_indices(address(), capacity); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code request_sizes} field. */
    @NativeType("int *")
    public IntBuffer request_sizes(int capacity) { return nrequest_sizes(address(), capacity); }
    /** @return the value of the {@code granted_count} field. */
    public int granted_count() { return ngranted_count(address()); }

    /** Sets the specified value to the {@code context} field. */
    public drm_dma context(int value) { ncontext(address(), value); return this; }
    /** Sets the specified value to the {@code send_count} field. */
    public drm_dma send_count(int value) { nsend_count(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code send_indices} field. */
    public drm_dma send_indices(@NativeType("int *") IntBuffer value) { nsend_indices(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code send_sizes} field. */
    public drm_dma send_sizes(@NativeType("int *") IntBuffer value) { nsend_sizes(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_dma flags(@NativeType("enum drm_dma_flags") int value) { nflags(address(), value); return this; }
    /** Sets the specified value to the {@code request_count} field. */
    public drm_dma request_count(int value) { nrequest_count(address(), value); return this; }
    /** Sets the specified value to the {@code request_size} field. */
    public drm_dma request_size(int value) { nrequest_size(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code request_indices} field. */
    public drm_dma request_indices(@NativeType("int *") IntBuffer value) { nrequest_indices(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code request_sizes} field. */
    public drm_dma request_sizes(@NativeType("int *") IntBuffer value) { nrequest_sizes(address(), value); return this; }
    /** Sets the specified value to the {@code granted_count} field. */
    public drm_dma granted_count(int value) { ngranted_count(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_dma set(
        int context,
        int send_count,
        IntBuffer send_indices,
        IntBuffer send_sizes,
        int flags,
        int request_count,
        int request_size,
        IntBuffer request_indices,
        IntBuffer request_sizes,
        int granted_count
    ) {
        context(context);
        send_count(send_count);
        send_indices(send_indices);
        send_sizes(send_sizes);
        flags(flags);
        request_count(request_count);
        request_size(request_size);
        request_indices(request_indices);
        request_sizes(request_sizes);
        granted_count(granted_count);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_dma set(drm_dma src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_dma} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_dma malloc() {
        return new drm_dma(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_dma} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_dma calloc() {
        return new drm_dma(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_dma} instance allocated with {@link BufferUtils}. */
    public static drm_dma create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_dma(memAddress(container), container);
    }

    /** Returns a new {@code drm_dma} instance for the specified memory address. */
    public static drm_dma create(long address) {
        return new drm_dma(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_dma createSafe(long address) {
        return address == NULL ? null : new drm_dma(address, null);
    }

    /**
     * Returns a new {@link drm_dma.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_dma.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_dma.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_dma.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_dma.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_dma.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_dma.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_dma.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_dma.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_dma} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_dma malloc(MemoryStack stack) {
        return new drm_dma(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_dma} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_dma calloc(MemoryStack stack) {
        return new drm_dma(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_dma.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_dma.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_dma.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_dma.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #context}. */
    public static int ncontext(long struct) { return memGetInt(struct + drm_dma.CONTEXT); }
    /** Unsafe version of {@link #send_count}. */
    public static int nsend_count(long struct) { return memGetInt(struct + drm_dma.SEND_COUNT); }
    /** Unsafe version of {@link #send_indices(int) send_indices}. */
    public static IntBuffer nsend_indices(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + drm_dma.SEND_INDICES), capacity); }
    /** Unsafe version of {@link #send_sizes(int) send_sizes}. */
    public static IntBuffer nsend_sizes(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + drm_dma.SEND_SIZES), capacity); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_dma.FLAGS); }
    /** Unsafe version of {@link #request_count}. */
    public static int nrequest_count(long struct) { return memGetInt(struct + drm_dma.REQUEST_COUNT); }
    /** Unsafe version of {@link #request_size}. */
    public static int nrequest_size(long struct) { return memGetInt(struct + drm_dma.REQUEST_SIZE); }
    /** Unsafe version of {@link #request_indices(int) request_indices}. */
    public static IntBuffer nrequest_indices(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + drm_dma.REQUEST_INDICES), capacity); }
    /** Unsafe version of {@link #request_sizes(int) request_sizes}. */
    public static IntBuffer nrequest_sizes(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + drm_dma.REQUEST_SIZES), capacity); }
    /** Unsafe version of {@link #granted_count}. */
    public static int ngranted_count(long struct) { return memGetInt(struct + drm_dma.GRANTED_COUNT); }

    /** Unsafe version of {@link #context(int) context}. */
    public static void ncontext(long struct, int value) { memPutInt(struct + drm_dma.CONTEXT, value); }
    /** Unsafe version of {@link #send_count(int) send_count}. */
    public static void nsend_count(long struct, int value) { memPutInt(struct + drm_dma.SEND_COUNT, value); }
    /** Unsafe version of {@link #send_indices(IntBuffer) send_indices}. */
    public static void nsend_indices(long struct, IntBuffer value) { memPutAddress(struct + drm_dma.SEND_INDICES, memAddress(value)); }
    /** Unsafe version of {@link #send_sizes(IntBuffer) send_sizes}. */
    public static void nsend_sizes(long struct, IntBuffer value) { memPutAddress(struct + drm_dma.SEND_SIZES, memAddress(value)); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_dma.FLAGS, value); }
    /** Unsafe version of {@link #request_count(int) request_count}. */
    public static void nrequest_count(long struct, int value) { memPutInt(struct + drm_dma.REQUEST_COUNT, value); }
    /** Unsafe version of {@link #request_size(int) request_size}. */
    public static void nrequest_size(long struct, int value) { memPutInt(struct + drm_dma.REQUEST_SIZE, value); }
    /** Unsafe version of {@link #request_indices(IntBuffer) request_indices}. */
    public static void nrequest_indices(long struct, IntBuffer value) { memPutAddress(struct + drm_dma.REQUEST_INDICES, memAddress(value)); }
    /** Unsafe version of {@link #request_sizes(IntBuffer) request_sizes}. */
    public static void nrequest_sizes(long struct, IntBuffer value) { memPutAddress(struct + drm_dma.REQUEST_SIZES, memAddress(value)); }
    /** Unsafe version of {@link #granted_count(int) granted_count}. */
    public static void ngranted_count(long struct, int value) { memPutInt(struct + drm_dma.GRANTED_COUNT, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drm_dma.SEND_INDICES));
        check(memGetAddress(struct + drm_dma.SEND_SIZES));
        check(memGetAddress(struct + drm_dma.REQUEST_INDICES));
        check(memGetAddress(struct + drm_dma.REQUEST_SIZES));
    }

    // -----------------------------------

    /** An array of {@link drm_dma} structs. */
    public static class Buffer extends StructBuffer<drm_dma, Buffer> implements NativeResource {

        private static final drm_dma ELEMENT_FACTORY = drm_dma.create(-1L);

        /**
         * Creates a new {@code drm_dma.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_dma#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_dma getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code context} field. */
        public int context() { return drm_dma.ncontext(address()); }
        /** @return the value of the {@code send_count} field. */
        public int send_count() { return drm_dma.nsend_count(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code send_indices} field. */
        @NativeType("int *")
        public IntBuffer send_indices(int capacity) { return drm_dma.nsend_indices(address(), capacity); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code send_sizes} field. */
        @NativeType("int *")
        public IntBuffer send_sizes(int capacity) { return drm_dma.nsend_sizes(address(), capacity); }
        /** @return the value of the {@code flags} field. */
        @NativeType("enum drm_dma_flags")
        public int flags() { return drm_dma.nflags(address()); }
        /** @return the value of the {@code request_count} field. */
        public int request_count() { return drm_dma.nrequest_count(address()); }
        /** @return the value of the {@code request_size} field. */
        public int request_size() { return drm_dma.nrequest_size(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code request_indices} field. */
        @NativeType("int *")
        public IntBuffer request_indices(int capacity) { return drm_dma.nrequest_indices(address(), capacity); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code request_sizes} field. */
        @NativeType("int *")
        public IntBuffer request_sizes(int capacity) { return drm_dma.nrequest_sizes(address(), capacity); }
        /** @return the value of the {@code granted_count} field. */
        public int granted_count() { return drm_dma.ngranted_count(address()); }

        /** Sets the specified value to the {@code context} field. */
        public drm_dma.Buffer context(int value) { drm_dma.ncontext(address(), value); return this; }
        /** Sets the specified value to the {@code send_count} field. */
        public drm_dma.Buffer send_count(int value) { drm_dma.nsend_count(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code send_indices} field. */
        public drm_dma.Buffer send_indices(@NativeType("int *") IntBuffer value) { drm_dma.nsend_indices(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code send_sizes} field. */
        public drm_dma.Buffer send_sizes(@NativeType("int *") IntBuffer value) { drm_dma.nsend_sizes(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_dma.Buffer flags(@NativeType("enum drm_dma_flags") int value) { drm_dma.nflags(address(), value); return this; }
        /** Sets the specified value to the {@code request_count} field. */
        public drm_dma.Buffer request_count(int value) { drm_dma.nrequest_count(address(), value); return this; }
        /** Sets the specified value to the {@code request_size} field. */
        public drm_dma.Buffer request_size(int value) { drm_dma.nrequest_size(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code request_indices} field. */
        public drm_dma.Buffer request_indices(@NativeType("int *") IntBuffer value) { drm_dma.nrequest_indices(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code request_sizes} field. */
        public drm_dma.Buffer request_sizes(@NativeType("int *") IntBuffer value) { drm_dma.nrequest_sizes(address(), value); return this; }
        /** Sets the specified value to the {@code granted_count} field. */
        public drm_dma.Buffer granted_count(int value) { drm_dma.ngranted_count(address(), value); return this; }

    }

}