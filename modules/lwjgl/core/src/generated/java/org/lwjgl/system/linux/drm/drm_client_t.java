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

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct drm_client_t {
 *     int idx;
 *     int auth;
 *     unsigned long pid;
 *     unsigned long uid;
 *     unsigned long magic;
 *     unsigned long iocs;
 * }}</pre>
 */
public class drm_client_t extends Struct<drm_client_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        IDX,
        AUTH,
        PID,
        UID,
        MAGIC,
        IOCS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4),
            __member(CLONG_SIZE),
            __member(CLONG_SIZE),
            __member(CLONG_SIZE),
            __member(CLONG_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        IDX = layout.offsetof(0);
        AUTH = layout.offsetof(1);
        PID = layout.offsetof(2);
        UID = layout.offsetof(3);
        MAGIC = layout.offsetof(4);
        IOCS = layout.offsetof(5);
    }

    protected drm_client_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_client_t create(long address, @Nullable ByteBuffer container) {
        return new drm_client_t(address, container);
    }

    /**
     * Creates a {@code drm_client_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_client_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code idx} field. */
    public int idx() { return nidx(address()); }
    /** @return the value of the {@code auth} field. */
    public int auth() { return nauth(address()); }
    /** @return the value of the {@code pid} field. */
    @NativeType("unsigned long")
    public long pid() { return npid(address()); }
    /** @return the value of the {@code uid} field. */
    @NativeType("unsigned long")
    public long uid() { return nuid(address()); }
    /** @return the value of the {@code magic} field. */
    @NativeType("unsigned long")
    public long magic() { return nmagic(address()); }
    /** @return the value of the {@code iocs} field. */
    @NativeType("unsigned long")
    public long iocs() { return niocs(address()); }

    /** Sets the specified value to the {@code idx} field. */
    public drm_client_t idx(int value) { nidx(address(), value); return this; }
    /** Sets the specified value to the {@code auth} field. */
    public drm_client_t auth(int value) { nauth(address(), value); return this; }
    /** Sets the specified value to the {@code pid} field. */
    public drm_client_t pid(@NativeType("unsigned long") long value) { npid(address(), value); return this; }
    /** Sets the specified value to the {@code uid} field. */
    public drm_client_t uid(@NativeType("unsigned long") long value) { nuid(address(), value); return this; }
    /** Sets the specified value to the {@code magic} field. */
    public drm_client_t magic(@NativeType("unsigned long") long value) { nmagic(address(), value); return this; }
    /** Sets the specified value to the {@code iocs} field. */
    public drm_client_t iocs(@NativeType("unsigned long") long value) { niocs(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_client_t set(
        int idx,
        int auth,
        long pid,
        long uid,
        long magic,
        long iocs
    ) {
        idx(idx);
        auth(auth);
        pid(pid);
        uid(uid);
        magic(magic);
        iocs(iocs);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_client_t set(drm_client_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_client_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_client_t malloc() {
        return new drm_client_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_client_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_client_t calloc() {
        return new drm_client_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_client_t} instance allocated with {@link BufferUtils}. */
    public static drm_client_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_client_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_client_t} instance for the specified memory address. */
    public static drm_client_t create(long address) {
        return new drm_client_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_client_t createSafe(long address) {
        return address == NULL ? null : new drm_client_t(address, null);
    }

    /**
     * Returns a new {@link drm_client_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_client_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_client_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_client_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_client_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_client_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_client_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_client_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_client_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_client_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_client_t malloc(MemoryStack stack) {
        return new drm_client_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_client_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_client_t calloc(MemoryStack stack) {
        return new drm_client_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_client_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_client_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_client_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_client_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #idx}. */
    public static int nidx(long struct) { return memGetInt(struct + drm_client_t.IDX); }
    /** Unsafe version of {@link #auth}. */
    public static int nauth(long struct) { return memGetInt(struct + drm_client_t.AUTH); }
    /** Unsafe version of {@link #pid}. */
    public static long npid(long struct) { return memGetCLong(struct + drm_client_t.PID); }
    /** Unsafe version of {@link #uid}. */
    public static long nuid(long struct) { return memGetCLong(struct + drm_client_t.UID); }
    /** Unsafe version of {@link #magic}. */
    public static long nmagic(long struct) { return memGetCLong(struct + drm_client_t.MAGIC); }
    /** Unsafe version of {@link #iocs}. */
    public static long niocs(long struct) { return memGetCLong(struct + drm_client_t.IOCS); }

    /** Unsafe version of {@link #idx(int) idx}. */
    public static void nidx(long struct, int value) { memPutInt(struct + drm_client_t.IDX, value); }
    /** Unsafe version of {@link #auth(int) auth}. */
    public static void nauth(long struct, int value) { memPutInt(struct + drm_client_t.AUTH, value); }
    /** Unsafe version of {@link #pid(long) pid}. */
    public static void npid(long struct, long value) { memPutCLong(struct + drm_client_t.PID, value); }
    /** Unsafe version of {@link #uid(long) uid}. */
    public static void nuid(long struct, long value) { memPutCLong(struct + drm_client_t.UID, value); }
    /** Unsafe version of {@link #magic(long) magic}. */
    public static void nmagic(long struct, long value) { memPutCLong(struct + drm_client_t.MAGIC, value); }
    /** Unsafe version of {@link #iocs(long) iocs}. */
    public static void niocs(long struct, long value) { memPutCLong(struct + drm_client_t.IOCS, value); }

    // -----------------------------------

    /** An array of {@link drm_client_t} structs. */
    public static class Buffer extends StructBuffer<drm_client_t, Buffer> implements NativeResource {

        private static final drm_client_t ELEMENT_FACTORY = drm_client_t.create(-1L);

        /**
         * Creates a new {@code drm_client_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_client_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_client_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code idx} field. */
        public int idx() { return drm_client_t.nidx(address()); }
        /** @return the value of the {@code auth} field. */
        public int auth() { return drm_client_t.nauth(address()); }
        /** @return the value of the {@code pid} field. */
        @NativeType("unsigned long")
        public long pid() { return drm_client_t.npid(address()); }
        /** @return the value of the {@code uid} field. */
        @NativeType("unsigned long")
        public long uid() { return drm_client_t.nuid(address()); }
        /** @return the value of the {@code magic} field. */
        @NativeType("unsigned long")
        public long magic() { return drm_client_t.nmagic(address()); }
        /** @return the value of the {@code iocs} field. */
        @NativeType("unsigned long")
        public long iocs() { return drm_client_t.niocs(address()); }

        /** Sets the specified value to the {@code idx} field. */
        public drm_client_t.Buffer idx(int value) { drm_client_t.nidx(address(), value); return this; }
        /** Sets the specified value to the {@code auth} field. */
        public drm_client_t.Buffer auth(int value) { drm_client_t.nauth(address(), value); return this; }
        /** Sets the specified value to the {@code pid} field. */
        public drm_client_t.Buffer pid(@NativeType("unsigned long") long value) { drm_client_t.npid(address(), value); return this; }
        /** Sets the specified value to the {@code uid} field. */
        public drm_client_t.Buffer uid(@NativeType("unsigned long") long value) { drm_client_t.nuid(address(), value); return this; }
        /** Sets the specified value to the {@code magic} field. */
        public drm_client_t.Buffer magic(@NativeType("unsigned long") long value) { drm_client_t.nmagic(address(), value); return this; }
        /** Sets the specified value to the {@code iocs} field. */
        public drm_client_t.Buffer iocs(@NativeType("unsigned long") long value) { drm_client_t.niocs(address(), value); return this; }

    }

}