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
 * struct drm_lock {
 *     int context;
 *     enum drm_lock_flags flags;
 * }}</pre>
 */
@NativeType("struct drm_lock")
public class drm_lock extends Struct<drm_lock> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        CONTEXT,
        FLAGS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        CONTEXT = layout.offsetof(0);
        FLAGS = layout.offsetof(1);
    }

    protected drm_lock(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_lock create(long address, @Nullable ByteBuffer container) {
        return new drm_lock(address, container);
    }

    /**
     * Creates a {@code drm_lock} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_lock(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code context} field. */
    public int context() { return ncontext(address()); }
    /** @return the value of the {@code flags} field. */
    @NativeType("enum drm_lock_flags")
    public int flags() { return nflags(address()); }

    /** Sets the specified value to the {@code context} field. */
    public drm_lock context(int value) { ncontext(address(), value); return this; }
    /** Sets the specified value to the {@code flags} field. */
    public drm_lock flags(@NativeType("enum drm_lock_flags") int value) { nflags(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_lock set(
        int context,
        int flags
    ) {
        context(context);
        flags(flags);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_lock set(drm_lock src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_lock} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_lock malloc() {
        return new drm_lock(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_lock} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_lock calloc() {
        return new drm_lock(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_lock} instance allocated with {@link BufferUtils}. */
    public static drm_lock create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_lock(memAddress(container), container);
    }

    /** Returns a new {@code drm_lock} instance for the specified memory address. */
    public static drm_lock create(long address) {
        return new drm_lock(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_lock createSafe(long address) {
        return address == NULL ? null : new drm_lock(address, null);
    }

    /**
     * Returns a new {@link drm_lock.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_lock.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_lock.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_lock.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_lock.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_lock.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_lock.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_lock.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_lock.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_lock} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_lock malloc(MemoryStack stack) {
        return new drm_lock(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_lock} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_lock calloc(MemoryStack stack) {
        return new drm_lock(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_lock.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_lock.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_lock.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_lock.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #context}. */
    public static int ncontext(long struct) { return memGetInt(struct + drm_lock.CONTEXT); }
    /** Unsafe version of {@link #flags}. */
    public static int nflags(long struct) { return memGetInt(struct + drm_lock.FLAGS); }

    /** Unsafe version of {@link #context(int) context}. */
    public static void ncontext(long struct, int value) { memPutInt(struct + drm_lock.CONTEXT, value); }
    /** Unsafe version of {@link #flags(int) flags}. */
    public static void nflags(long struct, int value) { memPutInt(struct + drm_lock.FLAGS, value); }

    // -----------------------------------

    /** An array of {@link drm_lock} structs. */
    public static class Buffer extends StructBuffer<drm_lock, Buffer> implements NativeResource {

        private static final drm_lock ELEMENT_FACTORY = drm_lock.create(-1L);

        /**
         * Creates a new {@code drm_lock.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_lock#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_lock getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code context} field. */
        public int context() { return drm_lock.ncontext(address()); }
        /** @return the value of the {@code flags} field. */
        @NativeType("enum drm_lock_flags")
        public int flags() { return drm_lock.nflags(address()); }

        /** Sets the specified value to the {@code context} field. */
        public drm_lock.Buffer context(int value) { drm_lock.ncontext(address(), value); return this; }
        /** Sets the specified value to the {@code flags} field. */
        public drm_lock.Buffer flags(@NativeType("enum drm_lock_flags") int value) { drm_lock.nflags(address(), value); return this; }

    }

}