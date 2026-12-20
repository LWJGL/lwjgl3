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
 * struct drm_event_crtc_sequence {
 *     {@link drm_event struct drm_event} base;
 *     __u64 user_data;
 *     __s64 time_ns;
 *     __u64 sequence;
 * }</code></pre>
 */
@NativeType("struct drm_event_crtc_sequence")
public class drm_event_crtc_sequence extends Struct<drm_event_crtc_sequence> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        BASE,
        USER_DATA,
        TIME_NS,
        SEQUENCE;

    static {
        drm_event.createSafe(NULL);

        Layout layout = __struct(
            __member(drm_event.SIZEOF, drm_event.ALIGNOF),
            __member(8),
            __member(8),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        BASE = layout.offsetof(0);
        USER_DATA = layout.offsetof(1);
        TIME_NS = layout.offsetof(2);
        SEQUENCE = layout.offsetof(3);
    }

    protected drm_event_crtc_sequence(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_event_crtc_sequence create(long address, @Nullable ByteBuffer container) {
        return new drm_event_crtc_sequence(address, container);
    }

    /**
     * Creates a {@code drm_event_crtc_sequence} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_event_crtc_sequence(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link drm_event} view of the {@code base} field. */
    @NativeType("struct drm_event")
    public drm_event base() { return nbase(address()); }
    /** @return the value of the {@code user_data} field. */
    @NativeType("__u64")
    public long user_data() { return nuser_data(address()); }
    /** @return the value of the {@code time_ns} field. */
    @NativeType("__s64")
    public long time_ns() { return ntime_ns(address()); }
    /** @return the value of the {@code sequence} field. */
    @NativeType("__u64")
    public long sequence() { return nsequence(address()); }

    /** Copies the specified {@link drm_event} to the {@code base} field. */
    public drm_event_crtc_sequence base(@NativeType("struct drm_event") drm_event value) { nbase(address(), value); return this; }
    /** Passes the {@code base} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drm_event_crtc_sequence base(java.util.function.Consumer<drm_event> consumer) { consumer.accept(base()); return this; }
    /** Sets the specified value to the {@code user_data} field. */
    public drm_event_crtc_sequence user_data(@NativeType("__u64") long value) { nuser_data(address(), value); return this; }
    /** Sets the specified value to the {@code time_ns} field. */
    public drm_event_crtc_sequence time_ns(@NativeType("__s64") long value) { ntime_ns(address(), value); return this; }
    /** Sets the specified value to the {@code sequence} field. */
    public drm_event_crtc_sequence sequence(@NativeType("__u64") long value) { nsequence(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_event_crtc_sequence set(
        drm_event base,
        long user_data,
        long time_ns,
        long sequence
    ) {
        base(base);
        user_data(user_data);
        time_ns(time_ns);
        sequence(sequence);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_event_crtc_sequence set(drm_event_crtc_sequence src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_event_crtc_sequence} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_event_crtc_sequence malloc() {
        return new drm_event_crtc_sequence(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_event_crtc_sequence} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_event_crtc_sequence calloc() {
        return new drm_event_crtc_sequence(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_event_crtc_sequence} instance allocated with {@link BufferUtils}. */
    public static drm_event_crtc_sequence create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_event_crtc_sequence(memAddress(container), container);
    }

    /** Returns a new {@code drm_event_crtc_sequence} instance for the specified memory address. */
    public static drm_event_crtc_sequence create(long address) {
        return new drm_event_crtc_sequence(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_event_crtc_sequence createSafe(long address) {
        return address == NULL ? null : new drm_event_crtc_sequence(address, null);
    }

    /**
     * Returns a new {@link drm_event_crtc_sequence.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_event_crtc_sequence.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_event_crtc_sequence.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_event_crtc_sequence.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_event_crtc_sequence.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_event_crtc_sequence.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_event_crtc_sequence.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_event_crtc_sequence.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_event_crtc_sequence.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_event_crtc_sequence} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_event_crtc_sequence malloc(MemoryStack stack) {
        return new drm_event_crtc_sequence(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_event_crtc_sequence} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_event_crtc_sequence calloc(MemoryStack stack) {
        return new drm_event_crtc_sequence(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_event_crtc_sequence.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_event_crtc_sequence.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_event_crtc_sequence.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_event_crtc_sequence.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #base}. */
    public static drm_event nbase(long struct) { return drm_event.create(struct + drm_event_crtc_sequence.BASE); }
    /** Unsafe version of {@link #user_data}. */
    public static long nuser_data(long struct) { return memGetLong(struct + drm_event_crtc_sequence.USER_DATA); }
    /** Unsafe version of {@link #time_ns}. */
    public static long ntime_ns(long struct) { return memGetLong(struct + drm_event_crtc_sequence.TIME_NS); }
    /** Unsafe version of {@link #sequence}. */
    public static long nsequence(long struct) { return memGetLong(struct + drm_event_crtc_sequence.SEQUENCE); }

    /** Unsafe version of {@link #base(drm_event) base}. */
    public static void nbase(long struct, drm_event value) { memCopy(value.address(), struct + drm_event_crtc_sequence.BASE, drm_event.SIZEOF); }
    /** Unsafe version of {@link #user_data(long) user_data}. */
    public static void nuser_data(long struct, long value) { memPutLong(struct + drm_event_crtc_sequence.USER_DATA, value); }
    /** Unsafe version of {@link #time_ns(long) time_ns}. */
    public static void ntime_ns(long struct, long value) { memPutLong(struct + drm_event_crtc_sequence.TIME_NS, value); }
    /** Unsafe version of {@link #sequence(long) sequence}. */
    public static void nsequence(long struct, long value) { memPutLong(struct + drm_event_crtc_sequence.SEQUENCE, value); }

    // -----------------------------------

    /** An array of {@link drm_event_crtc_sequence} structs. */
    public static class Buffer extends StructBuffer<drm_event_crtc_sequence, Buffer> implements NativeResource {

        private static final drm_event_crtc_sequence ELEMENT_FACTORY = drm_event_crtc_sequence.create(-1L);

        /**
         * Creates a new {@code drm_event_crtc_sequence.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_event_crtc_sequence#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_event_crtc_sequence getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link drm_event} view of the {@code base} field. */
        @NativeType("struct drm_event")
        public drm_event base() { return drm_event_crtc_sequence.nbase(address()); }
        /** @return the value of the {@code user_data} field. */
        @NativeType("__u64")
        public long user_data() { return drm_event_crtc_sequence.nuser_data(address()); }
        /** @return the value of the {@code time_ns} field. */
        @NativeType("__s64")
        public long time_ns() { return drm_event_crtc_sequence.ntime_ns(address()); }
        /** @return the value of the {@code sequence} field. */
        @NativeType("__u64")
        public long sequence() { return drm_event_crtc_sequence.nsequence(address()); }

        /** Copies the specified {@link drm_event} to the {@code base} field. */
        public drm_event_crtc_sequence.Buffer base(@NativeType("struct drm_event") drm_event value) { drm_event_crtc_sequence.nbase(address(), value); return this; }
        /** Passes the {@code base} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drm_event_crtc_sequence.Buffer base(java.util.function.Consumer<drm_event> consumer) { consumer.accept(base()); return this; }
        /** Sets the specified value to the {@code user_data} field. */
        public drm_event_crtc_sequence.Buffer user_data(@NativeType("__u64") long value) { drm_event_crtc_sequence.nuser_data(address(), value); return this; }
        /** Sets the specified value to the {@code time_ns} field. */
        public drm_event_crtc_sequence.Buffer time_ns(@NativeType("__s64") long value) { drm_event_crtc_sequence.ntime_ns(address(), value); return this; }
        /** Sets the specified value to the {@code sequence} field. */
        public drm_event_crtc_sequence.Buffer sequence(@NativeType("__u64") long value) { drm_event_crtc_sequence.nsequence(address(), value); return this; }

    }

}