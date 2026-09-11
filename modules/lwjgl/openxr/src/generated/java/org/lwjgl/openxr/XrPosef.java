/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * <pre><code>
 * struct XrPosef {
 *     {@link XrQuaternionf XrQuaternionf} orientation;
 *     {@link XrVector3f XrVector3f} position;
 * }</code></pre>
 */
public class XrPosef extends Struct<XrPosef> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        ORIENTATION,
        POSITION;

    static {
        XrQuaternionf.createSafe(NULL);
        XrVector3f.createSafe(NULL);

        var layout = __struct(
            __member(XrQuaternionf.SIZEOF, XrQuaternionf.ALIGNOF),
            __member(XrVector3f.SIZEOF, XrVector3f.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        ORIENTATION = layout.offsetof(0);
        POSITION = layout.offsetof(1);
    }

    /** Native layout model for by-value calls. */
    public interface FFM {}

    /** The FFM binder for this struct. */
    public static final StructBinder<FFM> $ = ffmStruct(FFM.class, XR.LazyInit.BINDER_CONFIG)
        .m("orientation", XrQuaternionf.$)
        .m("position", XrVector3f.$)
        .build();

    protected XrPosef(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrPosef create(long address, @Nullable ByteBuffer container) {
        return new XrPosef(address, container);
    }

    /**
     * Creates a {@code XrPosef} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrPosef(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link XrQuaternionf} view of the {@code orientation} field. */
    public XrQuaternionf orientation() { return norientation(address()); }
    /** @return a {@link XrVector3f} view of the {@code position} field. */
    public XrVector3f position$() { return nposition$(address()); }

    /** Copies the specified {@link XrQuaternionf} to the {@code orientation} field. */
    public XrPosef orientation(XrQuaternionf value) { norientation(address(), value); return this; }
    /** Passes the {@code orientation} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrPosef orientation(java.util.function.Consumer<XrQuaternionf> consumer) { consumer.accept(orientation()); return this; }
    /** Copies the specified {@link XrVector3f} to the {@code position} field. */
    public XrPosef position$(XrVector3f value) { nposition$(address(), value); return this; }
    /** Passes the {@code position} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrPosef position$(java.util.function.Consumer<XrVector3f> consumer) { consumer.accept(position$()); return this; }

    /** Initializes this struct with the specified values. */
    public XrPosef set(
        XrQuaternionf orientation,
        XrVector3f position$
    ) {
        orientation(orientation);
        position$(position$);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrPosef set(XrPosef src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrPosef} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrPosef malloc() {
        return new XrPosef(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrPosef} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrPosef calloc() {
        return new XrPosef(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrPosef} instance allocated with {@link BufferUtils}. */
    public static XrPosef create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrPosef(memAddress(container), container);
    }

    /** Returns a new {@code XrPosef} instance for the specified memory address. */
    public static XrPosef create(long address) {
        return new XrPosef(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrPosef createSafe(long address) {
        return address == NULL ? null : new XrPosef(address, null);
    }

    /**
     * Returns a new {@link XrPosef.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrPosef.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrPosef.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrPosef.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrPosef.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrPosef.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrPosef.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrPosef.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrPosef.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrPosef} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrPosef malloc(MemoryStack stack) {
        return new XrPosef(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrPosef} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrPosef calloc(MemoryStack stack) {
        return new XrPosef(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrPosef.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrPosef.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrPosef.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrPosef.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #orientation() orientation}. */
    public static XrQuaternionf norientation(long struct) { return XrQuaternionf.create(struct + XrPosef.ORIENTATION); }
    /** Unsafe version of {@link #position$() position$}. */
    public static XrVector3f nposition$(long struct) { return XrVector3f.create(struct + XrPosef.POSITION); }

    /** Unsafe version of {@link #orientation(XrQuaternionf) orientation}. */
    public static void norientation(long struct, XrQuaternionf value) { memCopy(value.address(), struct + XrPosef.ORIENTATION, XrQuaternionf.SIZEOF); }
    /** Unsafe version of {@link #position$(XrVector3f) position$}. */
    public static void nposition$(long struct, XrVector3f value) { memCopy(value.address(), struct + XrPosef.POSITION, XrVector3f.SIZEOF); }

    // -----------------------------------

    /** An array of {@link XrPosef} structs. */
    public static class Buffer extends StructBuffer<XrPosef, Buffer> implements NativeResource {

        private static final XrPosef ELEMENT_FACTORY = XrPosef.create(-1L);

        /**
         * Creates a new {@code XrPosef.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrPosef#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrPosef getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link XrQuaternionf} view of the {@code orientation} field. */
        public XrQuaternionf orientation() { return XrPosef.norientation(address()); }
        /** @return a {@link XrVector3f} view of the {@code position} field. */
        public XrVector3f position$() { return XrPosef.nposition$(address()); }

        /** Copies the specified {@link XrQuaternionf} to the {@code orientation} field. */
        public XrPosef.Buffer orientation(XrQuaternionf value) { XrPosef.norientation(address(), value); return this; }
        /** Passes the {@code orientation} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrPosef.Buffer orientation(java.util.function.Consumer<XrQuaternionf> consumer) { consumer.accept(orientation()); return this; }
        /** Copies the specified {@link XrVector3f} to the {@code position} field. */
        public XrPosef.Buffer position$(XrVector3f value) { XrPosef.nposition$(address(), value); return this; }
        /** Passes the {@code position} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrPosef.Buffer position$(java.util.function.Consumer<XrVector3f> consumer) { consumer.accept(position$()); return this; }

    }

}