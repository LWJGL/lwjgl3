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
 * union drmVBlank {
 *     {@link drmVBlankReq drmVBlankReq} request;
 *     {@link drmVBlankReply drmVBlankReply} reply;
 * }</code></pre>
 */
public class drmVBlank extends Struct<drmVBlank> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        REQUEST,
        REPLY;

    static {
        drmVBlankReq.createSafe(NULL);
        drmVBlankReply.createSafe(NULL);

        Layout layout = __union(
            __member(drmVBlankReq.SIZEOF, drmVBlankReq.ALIGNOF),
            __member(drmVBlankReply.SIZEOF, drmVBlankReply.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        REQUEST = layout.offsetof(0);
        REPLY = layout.offsetof(1);
    }

    protected drmVBlank(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmVBlank create(long address, @Nullable ByteBuffer container) {
        return new drmVBlank(address, container);
    }

    /**
     * Creates a {@code drmVBlank} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmVBlank(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link drmVBlankReq} view of the {@code request} field. */
    public drmVBlankReq request() { return nrequest(address()); }
    /** @return a {@link drmVBlankReply} view of the {@code reply} field. */
    public drmVBlankReply reply() { return nreply(address()); }

    /** Copies the specified {@link drmVBlankReq} to the {@code request} field. */
    public drmVBlank request(drmVBlankReq value) { nrequest(address(), value); return this; }
    /** Passes the {@code request} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drmVBlank request(java.util.function.Consumer<drmVBlankReq> consumer) { consumer.accept(request()); return this; }
    /** Copies the specified {@link drmVBlankReply} to the {@code reply} field. */
    public drmVBlank reply(drmVBlankReply value) { nreply(address(), value); return this; }
    /** Passes the {@code reply} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drmVBlank reply(java.util.function.Consumer<drmVBlankReply> consumer) { consumer.accept(reply()); return this; }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmVBlank set(drmVBlank src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmVBlank} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmVBlank malloc() {
        return new drmVBlank(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmVBlank} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmVBlank calloc() {
        return new drmVBlank(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmVBlank} instance allocated with {@link BufferUtils}. */
    public static drmVBlank create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmVBlank(memAddress(container), container);
    }

    /** Returns a new {@code drmVBlank} instance for the specified memory address. */
    public static drmVBlank create(long address) {
        return new drmVBlank(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmVBlank createSafe(long address) {
        return address == NULL ? null : new drmVBlank(address, null);
    }

    /**
     * Returns a new {@link drmVBlank.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmVBlank.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmVBlank.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmVBlank.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmVBlank.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmVBlank.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmVBlank.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmVBlank.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmVBlank.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmVBlank} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmVBlank malloc(MemoryStack stack) {
        return new drmVBlank(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmVBlank} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmVBlank calloc(MemoryStack stack) {
        return new drmVBlank(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmVBlank.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmVBlank.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmVBlank.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmVBlank.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #request}. */
    public static drmVBlankReq nrequest(long struct) { return drmVBlankReq.create(struct + drmVBlank.REQUEST); }
    /** Unsafe version of {@link #reply}. */
    public static drmVBlankReply nreply(long struct) { return drmVBlankReply.create(struct + drmVBlank.REPLY); }

    /** Unsafe version of {@link #request(drmVBlankReq) request}. */
    public static void nrequest(long struct, drmVBlankReq value) { memCopy(value.address(), struct + drmVBlank.REQUEST, drmVBlankReq.SIZEOF); }
    /** Unsafe version of {@link #reply(drmVBlankReply) reply}. */
    public static void nreply(long struct, drmVBlankReply value) { memCopy(value.address(), struct + drmVBlank.REPLY, drmVBlankReply.SIZEOF); }

    // -----------------------------------

    /** An array of {@link drmVBlank} structs. */
    public static class Buffer extends StructBuffer<drmVBlank, Buffer> implements NativeResource {

        private static final drmVBlank ELEMENT_FACTORY = drmVBlank.create(-1L);

        /**
         * Creates a new {@code drmVBlank.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmVBlank#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmVBlank getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link drmVBlankReq} view of the {@code request} field. */
        public drmVBlankReq request() { return drmVBlank.nrequest(address()); }
        /** @return a {@link drmVBlankReply} view of the {@code reply} field. */
        public drmVBlankReply reply() { return drmVBlank.nreply(address()); }

        /** Copies the specified {@link drmVBlankReq} to the {@code request} field. */
        public drmVBlank.Buffer request(drmVBlankReq value) { drmVBlank.nrequest(address(), value); return this; }
        /** Passes the {@code request} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drmVBlank.Buffer request(java.util.function.Consumer<drmVBlankReq> consumer) { consumer.accept(request()); return this; }
        /** Copies the specified {@link drmVBlankReply} to the {@code reply} field. */
        public drmVBlank.Buffer reply(drmVBlankReply value) { drmVBlank.nreply(address(), value); return this; }
        /** Passes the {@code reply} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drmVBlank.Buffer reply(java.util.function.Consumer<drmVBlankReply> consumer) { consumer.accept(reply()); return this; }

    }

}