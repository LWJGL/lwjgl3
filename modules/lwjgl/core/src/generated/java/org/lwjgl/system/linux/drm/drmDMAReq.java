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
 * struct drmDMAReq {
 *     drm_context_t context;
 *     int send_count;
 *     int * send_list;
 *     int * send_sizes;
 *     drmDMAFlags flags;
 *     int request_count;
 *     int request_size;
 *     int * request_list;
 *     int * request_sizes;
 *     int granted_count;
 * }}</pre>
 */
public class drmDMAReq extends Struct<drmDMAReq> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        CONTEXT,
        SEND_COUNT,
        SEND_LIST,
        SEND_SIZES,
        FLAGS,
        REQUEST_COUNT,
        REQUEST_SIZE,
        REQUEST_LIST,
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
        SEND_LIST = layout.offsetof(2);
        SEND_SIZES = layout.offsetof(3);
        FLAGS = layout.offsetof(4);
        REQUEST_COUNT = layout.offsetof(5);
        REQUEST_SIZE = layout.offsetof(6);
        REQUEST_LIST = layout.offsetof(7);
        REQUEST_SIZES = layout.offsetof(8);
        GRANTED_COUNT = layout.offsetof(9);
    }

    protected drmDMAReq(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmDMAReq create(long address, @Nullable ByteBuffer container) {
        return new drmDMAReq(address, container);
    }

    /**
     * Creates a {@code drmDMAReq} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmDMAReq(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code context} field. */
    @NativeType("drm_context_t")
    public int context() { return ncontext(address()); }
    /** @return the value of the {@code send_count} field. */
    public int send_count() { return nsend_count(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code send_list} field. */
    @NativeType("int *")
    public IntBuffer send_list(int capacity) { return nsend_list(address(), capacity); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code send_sizes} field. */
    @NativeType("int *")
    public IntBuffer send_sizes(int capacity) { return nsend_sizes(address(), capacity); }
    /** @return the value of the {@code flags} field. */
    @NativeType("drmDMAFlags")
    public int flags() { return nflags(address()); }
    /** @return the value of the {@code request_count} field. */
    public int request_count() { return nrequest_count(address()); }
    /** @return the value of the {@code request_size} field. */
    public int request_size() { return nrequest_size(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code request_list} field. */
    @NativeType("int *")
    public IntBuffer request_list(int capacity) { return nrequest_list(address(), capacity); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code request_sizes} field. */
    @NativeType("int *")
    public IntBuffer request_sizes(int capacity) { return nrequest_sizes(address(), capacity); }
    /** @return the value of the {@code granted_count} field. */
    public int granted_count() { return ngranted_count(address()); }

    /** Sets the specified value to the {@code context} field. */
    public drmDMAReq context(@NativeType("drm_context_t") int value) { ncontext(address(), value); return this; }
    /** Sets the specified value to the {@code send_count} field. */
    public drmDMAReq send_count(int value) { nsend_count(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code send_list} field. */
    public drmDMAReq send_list(@NativeType("int *") IntBuffer value) { nsend_list(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code send_sizes} field. */
    public drmDMAReq send_sizes(@NativeType("int *") IntBuffer value) { nsend_sizes(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drmDMAReq flags(@NativeType("drmDMAFlags") int value) { nflags(address(), value); return this; }
    /** Sets the specified value to the {@code request_count} field. */
    public drmDMAReq request_count(int value) { nrequest_count(address(), value); return this; }
    /** Sets the specified value to the {@code request_size} field. */
    public drmDMAReq request_size(int value) { nrequest_size(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code request_list} field. */
    public drmDMAReq request_list(@NativeType("int *") IntBuffer value) { nrequest_list(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code request_sizes} field. */
    public drmDMAReq request_sizes(@NativeType("int *") IntBuffer value) { nrequest_sizes(address(), value); return this; }
    /** Sets the specified value to the {@code granted_count} field. */
    public drmDMAReq granted_count(int value) { ngranted_count(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmDMAReq set(
        int context,
        int send_count,
        IntBuffer send_list,
        IntBuffer send_sizes,
        int flags,
        int request_count,
        int request_size,
        IntBuffer request_list,
        IntBuffer request_sizes,
        int granted_count
    ) {
        context(context);
        send_count(send_count);
        send_list(send_list);
        send_sizes(send_sizes);
        flags(flags);
        request_count(request_count);
        request_size(request_size);
        request_list(request_list);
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
    public drmDMAReq set(drmDMAReq src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmDMAReq} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmDMAReq malloc() {
        return new drmDMAReq(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmDMAReq} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmDMAReq calloc() {
        return new drmDMAReq(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmDMAReq} instance allocated with {@link BufferUtils}. */
    public static drmDMAReq create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmDMAReq(memAddress(container), container);
    }

    /** Returns a new {@code drmDMAReq} instance for the specified memory address. */
    public static drmDMAReq create(long address) {
        return new drmDMAReq(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmDMAReq createSafe(long address) {
        return address == NULL ? null : new drmDMAReq(address, null);
    }

    /**
     * Returns a new {@link drmDMAReq.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmDMAReq.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmDMAReq.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmDMAReq.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmDMAReq.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmDMAReq.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmDMAReq.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmDMAReq.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmDMAReq.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmDMAReq} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmDMAReq malloc(MemoryStack stack) {
        return new drmDMAReq(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmDMAReq} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmDMAReq calloc(MemoryStack stack) {
        return new drmDMAReq(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmDMAReq.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmDMAReq.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmDMAReq.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmDMAReq.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #context}. */
    public static int ncontext(long struct) { return memGetInt(struct + drmDMAReq.CONTEXT); }
    /** Unsafe version of {@link #send_count}. */
    public static int nsend_count(long struct) { return memGetInt(struct + drmDMAReq.SEND_COUNT); }
    /** Unsafe version of {@link #send_list(int) send_list}. */
    public static IntBuffer nsend_list(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + drmDMAReq.SEND_LIST), capacity); }
    /** Unsafe version of {@link #send_sizes(int) send_sizes}. */
    public static IntBuffer nsend_sizes(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + drmDMAReq.SEND_SIZES), capacity); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drmDMAReq.FLAGS); }
    /** Unsafe version of {@link #request_count}. */
    public static int nrequest_count(long struct) { return memGetInt(struct + drmDMAReq.REQUEST_COUNT); }
    /** Unsafe version of {@link #request_size}. */
    public static int nrequest_size(long struct) { return memGetInt(struct + drmDMAReq.REQUEST_SIZE); }
    /** Unsafe version of {@link #request_list(int) request_list}. */
    public static IntBuffer nrequest_list(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + drmDMAReq.REQUEST_LIST), capacity); }
    /** Unsafe version of {@link #request_sizes(int) request_sizes}. */
    public static IntBuffer nrequest_sizes(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + drmDMAReq.REQUEST_SIZES), capacity); }
    /** Unsafe version of {@link #granted_count}. */
    public static int ngranted_count(long struct) { return memGetInt(struct + drmDMAReq.GRANTED_COUNT); }

    /** Unsafe version of {@link #context(int) context}. */
    public static void ncontext(long struct, int value) { memPutInt(struct + drmDMAReq.CONTEXT, value); }
    /** Unsafe version of {@link #send_count(int) send_count}. */
    public static void nsend_count(long struct, int value) { memPutInt(struct + drmDMAReq.SEND_COUNT, value); }
    /** Unsafe version of {@link #send_list(IntBuffer) send_list}. */
    public static void nsend_list(long struct, IntBuffer value) { memPutAddress(struct + drmDMAReq.SEND_LIST, memAddress(value)); }
    /** Unsafe version of {@link #send_sizes(IntBuffer) send_sizes}. */
    public static void nsend_sizes(long struct, IntBuffer value) { memPutAddress(struct + drmDMAReq.SEND_SIZES, memAddress(value)); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drmDMAReq.FLAGS, value); }
    /** Unsafe version of {@link #request_count(int) request_count}. */
    public static void nrequest_count(long struct, int value) { memPutInt(struct + drmDMAReq.REQUEST_COUNT, value); }
    /** Unsafe version of {@link #request_size(int) request_size}. */
    public static void nrequest_size(long struct, int value) { memPutInt(struct + drmDMAReq.REQUEST_SIZE, value); }
    /** Unsafe version of {@link #request_list(IntBuffer) request_list}. */
    public static void nrequest_list(long struct, IntBuffer value) { memPutAddress(struct + drmDMAReq.REQUEST_LIST, memAddress(value)); }
    /** Unsafe version of {@link #request_sizes(IntBuffer) request_sizes}. */
    public static void nrequest_sizes(long struct, IntBuffer value) { memPutAddress(struct + drmDMAReq.REQUEST_SIZES, memAddress(value)); }
    /** Unsafe version of {@link #granted_count(int) granted_count}. */
    public static void ngranted_count(long struct, int value) { memPutInt(struct + drmDMAReq.GRANTED_COUNT, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmDMAReq.SEND_LIST));
        check(memGetAddress(struct + drmDMAReq.SEND_SIZES));
        check(memGetAddress(struct + drmDMAReq.REQUEST_LIST));
        check(memGetAddress(struct + drmDMAReq.REQUEST_SIZES));
    }

    // -----------------------------------

    /** An array of {@link drmDMAReq} structs. */
    public static class Buffer extends StructBuffer<drmDMAReq, Buffer> implements NativeResource {

        private static final drmDMAReq ELEMENT_FACTORY = drmDMAReq.create(-1L);

        /**
         * Creates a new {@code drmDMAReq.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmDMAReq#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmDMAReq getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code context} field. */
        @NativeType("drm_context_t")
        public int context() { return drmDMAReq.ncontext(address()); }
        /** @return the value of the {@code send_count} field. */
        public int send_count() { return drmDMAReq.nsend_count(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code send_list} field. */
        @NativeType("int *")
        public IntBuffer send_list(int capacity) { return drmDMAReq.nsend_list(address(), capacity); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code send_sizes} field. */
        @NativeType("int *")
        public IntBuffer send_sizes(int capacity) { return drmDMAReq.nsend_sizes(address(), capacity); }
        /** @return the value of the {@code flags} field. */
        @NativeType("drmDMAFlags")
        public int flags() { return drmDMAReq.nflags(address()); }
        /** @return the value of the {@code request_count} field. */
        public int request_count() { return drmDMAReq.nrequest_count(address()); }
        /** @return the value of the {@code request_size} field. */
        public int request_size() { return drmDMAReq.nrequest_size(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code request_list} field. */
        @NativeType("int *")
        public IntBuffer request_list(int capacity) { return drmDMAReq.nrequest_list(address(), capacity); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code request_sizes} field. */
        @NativeType("int *")
        public IntBuffer request_sizes(int capacity) { return drmDMAReq.nrequest_sizes(address(), capacity); }
        /** @return the value of the {@code granted_count} field. */
        public int granted_count() { return drmDMAReq.ngranted_count(address()); }

        /** Sets the specified value to the {@code context} field. */
        public drmDMAReq.Buffer context(@NativeType("drm_context_t") int value) { drmDMAReq.ncontext(address(), value); return this; }
        /** Sets the specified value to the {@code send_count} field. */
        public drmDMAReq.Buffer send_count(int value) { drmDMAReq.nsend_count(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code send_list} field. */
        public drmDMAReq.Buffer send_list(@NativeType("int *") IntBuffer value) { drmDMAReq.nsend_list(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code send_sizes} field. */
        public drmDMAReq.Buffer send_sizes(@NativeType("int *") IntBuffer value) { drmDMAReq.nsend_sizes(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drmDMAReq.Buffer flags(@NativeType("drmDMAFlags") int value) { drmDMAReq.nflags(address(), value); return this; }
        /** Sets the specified value to the {@code request_count} field. */
        public drmDMAReq.Buffer request_count(int value) { drmDMAReq.nrequest_count(address(), value); return this; }
        /** Sets the specified value to the {@code request_size} field. */
        public drmDMAReq.Buffer request_size(int value) { drmDMAReq.nrequest_size(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code request_list} field. */
        public drmDMAReq.Buffer request_list(@NativeType("int *") IntBuffer value) { drmDMAReq.nrequest_list(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code request_sizes} field. */
        public drmDMAReq.Buffer request_sizes(@NativeType("int *") IntBuffer value) { drmDMAReq.nrequest_sizes(address(), value); return this; }
        /** Sets the specified value to the {@code granted_count} field. */
        public drmDMAReq.Buffer granted_count(int value) { drmDMAReq.ngranted_count(address(), value); return this; }

    }

}