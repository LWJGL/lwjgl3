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
 * <pre><code>
 * union drm_wait_vblank_t {
 *     {@link drm_wait_vblank_request struct drm_wait_vblank_request} request;
 *     {@link drm_wait_vblank_reply struct drm_wait_vblank_reply} reply;
 * }</code></pre>
 */
public class drm_wait_vblank_t extends Struct<drm_wait_vblank_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        REQUEST,
        REPLY;

    static {
        drm_wait_vblank_request.createSafe(NULL);
        drm_wait_vblank_reply.createSafe(NULL);

        Layout layout = __union(
            __member(drm_wait_vblank_request.SIZEOF, drm_wait_vblank_request.ALIGNOF),
            __member(drm_wait_vblank_reply.SIZEOF, drm_wait_vblank_reply.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        REQUEST = layout.offsetof(0);
        REPLY = layout.offsetof(1);
    }

    protected drm_wait_vblank_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_wait_vblank_t create(long address, @Nullable ByteBuffer container) {
        return new drm_wait_vblank_t(address, container);
    }

    /**
     * Creates a {@code drm_wait_vblank_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_wait_vblank_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link drm_wait_vblank_request} view of the {@code request} field. */
    @NativeType("struct drm_wait_vblank_request")
    public drm_wait_vblank_request request() { return nrequest(address()); }
    /** @return a {@link drm_wait_vblank_reply} view of the {@code reply} field. */
    @NativeType("struct drm_wait_vblank_reply")
    public drm_wait_vblank_reply reply() { return nreply(address()); }

    /** Copies the specified {@link drm_wait_vblank_request} to the {@code request} field. */
    public drm_wait_vblank_t request(@NativeType("struct drm_wait_vblank_request") drm_wait_vblank_request value) { nrequest(address(), value); return this; }
    /** Passes the {@code request} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drm_wait_vblank_t request(java.util.function.Consumer<drm_wait_vblank_request> consumer) { consumer.accept(request()); return this; }
    /** Copies the specified {@link drm_wait_vblank_reply} to the {@code reply} field. */
    public drm_wait_vblank_t reply(@NativeType("struct drm_wait_vblank_reply") drm_wait_vblank_reply value) { nreply(address(), value); return this; }
    /** Passes the {@code reply} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drm_wait_vblank_t reply(java.util.function.Consumer<drm_wait_vblank_reply> consumer) { consumer.accept(reply()); return this; }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_wait_vblank_t set(drm_wait_vblank_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_wait_vblank_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_wait_vblank_t malloc() {
        return new drm_wait_vblank_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_wait_vblank_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_wait_vblank_t calloc() {
        return new drm_wait_vblank_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_wait_vblank_t} instance allocated with {@link BufferUtils}. */
    public static drm_wait_vblank_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_wait_vblank_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_wait_vblank_t} instance for the specified memory address. */
    public static drm_wait_vblank_t create(long address) {
        return new drm_wait_vblank_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_wait_vblank_t createSafe(long address) {
        return address == NULL ? null : new drm_wait_vblank_t(address, null);
    }

    /**
     * Returns a new {@link drm_wait_vblank_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_wait_vblank_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_wait_vblank_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_wait_vblank_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_wait_vblank_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_wait_vblank_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_wait_vblank_t malloc(MemoryStack stack) {
        return new drm_wait_vblank_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_wait_vblank_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_wait_vblank_t calloc(MemoryStack stack) {
        return new drm_wait_vblank_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_wait_vblank_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_wait_vblank_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_wait_vblank_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #request}. */
    public static drm_wait_vblank_request nrequest(long struct) { return drm_wait_vblank_request.create(struct + drm_wait_vblank_t.REQUEST); }
    /** Unsafe version of {@link #reply}. */
    public static drm_wait_vblank_reply nreply(long struct) { return drm_wait_vblank_reply.create(struct + drm_wait_vblank_t.REPLY); }

    /** Unsafe version of {@link #request(drm_wait_vblank_request) request}. */
    public static void nrequest(long struct, drm_wait_vblank_request value) { memCopy(value.address(), struct + drm_wait_vblank_t.REQUEST, drm_wait_vblank_request.SIZEOF); }
    /** Unsafe version of {@link #reply(drm_wait_vblank_reply) reply}. */
    public static void nreply(long struct, drm_wait_vblank_reply value) { memCopy(value.address(), struct + drm_wait_vblank_t.REPLY, drm_wait_vblank_reply.SIZEOF); }

    // -----------------------------------

    /** An array of {@link drm_wait_vblank_t} structs. */
    public static class Buffer extends StructBuffer<drm_wait_vblank_t, Buffer> implements NativeResource {

        private static final drm_wait_vblank_t ELEMENT_FACTORY = drm_wait_vblank_t.create(-1L);

        /**
         * Creates a new {@code drm_wait_vblank_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_wait_vblank_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_wait_vblank_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link drm_wait_vblank_request} view of the {@code request} field. */
        @NativeType("struct drm_wait_vblank_request")
        public drm_wait_vblank_request request() { return drm_wait_vblank_t.nrequest(address()); }
        /** @return a {@link drm_wait_vblank_reply} view of the {@code reply} field. */
        @NativeType("struct drm_wait_vblank_reply")
        public drm_wait_vblank_reply reply() { return drm_wait_vblank_t.nreply(address()); }

        /** Copies the specified {@link drm_wait_vblank_request} to the {@code request} field. */
        public drm_wait_vblank_t.Buffer request(@NativeType("struct drm_wait_vblank_request") drm_wait_vblank_request value) { drm_wait_vblank_t.nrequest(address(), value); return this; }
        /** Passes the {@code request} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drm_wait_vblank_t.Buffer request(java.util.function.Consumer<drm_wait_vblank_request> consumer) { consumer.accept(request()); return this; }
        /** Copies the specified {@link drm_wait_vblank_reply} to the {@code reply} field. */
        public drm_wait_vblank_t.Buffer reply(@NativeType("struct drm_wait_vblank_reply") drm_wait_vblank_reply value) { drm_wait_vblank_t.nreply(address(), value); return this; }
        /** Passes the {@code reply} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drm_wait_vblank_t.Buffer reply(java.util.function.Consumer<drm_wait_vblank_reply> consumer) { consumer.accept(reply()); return this; }

    }

}