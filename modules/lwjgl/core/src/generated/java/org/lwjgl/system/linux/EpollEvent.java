/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.linux;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct epoll_event {
 *     uint32_t events;
 *     {@link EpollData epoll_data_t} data;
 * }</code></pre>
 */
@NativeType("struct epoll_event")
public class EpollEvent extends Struct<EpollEvent> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        EVENTS,
        DATA;

    static {
        EpollData.createSafe(NULL);

        var layout = __struct(
            Platform.getArchitecture() == Platform.Architecture.X64 ? 1 : DEFAULT_PACK_ALIGNMENT, DEFAULT_ALIGN_AS,
            __member(4),
            __member(EpollData.SIZEOF, EpollData.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        EVENTS = layout.offsetof(0);
        DATA = layout.offsetof(1);
    }

    protected EpollEvent(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected EpollEvent create(long address, @Nullable ByteBuffer container) {
        return new EpollEvent(address, container);
    }

    /**
     * Creates a {@code EpollEvent} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public EpollEvent(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code events} field. */
    public @NativeType("uint32_t") int events() { return nevents(address()); }
    /** @return a {@link EpollData} view of the {@code data} field. */
    public @NativeType("epoll_data_t") EpollData data() { return ndata(address()); }

    /** Sets the specified value to the {@code events} field. */
    public EpollEvent events(@NativeType("uint32_t") int value) { nevents(address(), value); return this; }
    /** Copies the specified {@link EpollData} to the {@code data} field. */
    public EpollEvent data(@NativeType("epoll_data_t") EpollData value) { ndata(address(), value); return this; }
    /** Passes the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
    public EpollEvent data(java.util.function.Consumer<EpollData> consumer) { consumer.accept(data()); return this; }

    /** Initializes this struct with the specified values. */
    public EpollEvent set(
        int events,
        EpollData data
    ) {
        events(events);
        data(data);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public EpollEvent set(EpollEvent src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code EpollEvent} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static EpollEvent malloc() {
        return new EpollEvent(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code EpollEvent} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static EpollEvent calloc() {
        return new EpollEvent(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code EpollEvent} instance allocated with {@link BufferUtils}. */
    public static EpollEvent create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new EpollEvent(memAddress(container), container);
    }

    /** Returns a new {@code EpollEvent} instance for the specified memory address. */
    public static EpollEvent create(long address) {
        return new EpollEvent(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable EpollEvent createSafe(long address) {
        return address == NULL ? null : new EpollEvent(address, null);
    }

    /**
     * Returns a new {@link EpollEvent.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static EpollEvent.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link EpollEvent.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static EpollEvent.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link EpollEvent.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static EpollEvent.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link EpollEvent.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static EpollEvent.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static EpollEvent.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code EpollEvent} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static EpollEvent malloc(MemoryStack stack) {
        return new EpollEvent(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code EpollEvent} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static EpollEvent calloc(MemoryStack stack) {
        return new EpollEvent(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link EpollEvent.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static EpollEvent.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link EpollEvent.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static EpollEvent.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #events() events}. */
    public static int nevents(long struct) { return memGetInt(struct + EpollEvent.EVENTS); }
    /** Unsafe version of {@link #data() data}. */
    public static EpollData ndata(long struct) { return EpollData.create(struct + EpollEvent.DATA); }

    /** Unsafe version of {@link #events(int) events}. */
    public static void nevents(long struct, int value) { memPutInt(struct + EpollEvent.EVENTS, value); }
    /** Unsafe version of {@link #data(EpollData) data}. */
    public static void ndata(long struct, EpollData value) { memCopy(value.address(), struct + EpollEvent.DATA, EpollData.SIZEOF); }

    // -----------------------------------

    /** An array of {@link EpollEvent} structs. */
    public static class Buffer extends StructBuffer<EpollEvent, Buffer> implements NativeResource {

        private static final EpollEvent ELEMENT_FACTORY = EpollEvent.create(-1L);

        /**
         * Creates a new {@code EpollEvent.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link EpollEvent#SIZEOF}, and its mark will be undefined.</p>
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
        protected EpollEvent getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code events} field. */
        public @NativeType("uint32_t") int events() { return EpollEvent.nevents(address()); }
        /** @return a {@link EpollData} view of the {@code data} field. */
        public @NativeType("epoll_data_t") EpollData data() { return EpollEvent.ndata(address()); }

        /** Sets the specified value to the {@code events} field. */
        public EpollEvent.Buffer events(@NativeType("uint32_t") int value) { EpollEvent.nevents(address(), value); return this; }
        /** Copies the specified {@link EpollData} to the {@code data} field. */
        public EpollEvent.Buffer data(@NativeType("epoll_data_t") EpollData value) { EpollEvent.ndata(address(), value); return this; }
        /** Passes the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
        public EpollEvent.Buffer data(java.util.function.Consumer<EpollData> consumer) { consumer.accept(data()); return this; }

    }

}