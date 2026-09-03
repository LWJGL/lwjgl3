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

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre><code>
 * struct XrCameraIntrinsicsBD {
 *     XrStructureType type;
 *     void * next;
 *     {@link XrVector2f XrVector2f} focalLength;
 *     {@link XrVector2f XrVector2f} principalPoint;
 *     {@link XrVector2f XrVector2f} fov;
 * }</code></pre>
 */
public class XrCameraIntrinsicsBD extends Struct<XrCameraIntrinsicsBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        FOCALLENGTH,
        PRINCIPALPOINT,
        FOV;

    static {
        XrVector2f.createSafe(NULL);

        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(XrVector2f.SIZEOF, XrVector2f.ALIGNOF),
            __member(XrVector2f.SIZEOF, XrVector2f.ALIGNOF),
            __member(XrVector2f.SIZEOF, XrVector2f.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        FOCALLENGTH = layout.offsetof(2);
        PRINCIPALPOINT = layout.offsetof(3);
        FOV = layout.offsetof(4);
    }

    protected XrCameraIntrinsicsBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraIntrinsicsBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraIntrinsicsBD(address, container);
    }

    /**
     * Creates a {@code XrCameraIntrinsicsBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraIntrinsicsBD(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    @NativeType("XrStructureType")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    @NativeType("void *")
    public long next() { return nnext(address()); }
    /** @return a {@link XrVector2f} view of the {@code focalLength} field. */
    public XrVector2f focalLength() { return nfocalLength(address()); }
    /** @return a {@link XrVector2f} view of the {@code principalPoint} field. */
    public XrVector2f principalPoint() { return nprincipalPoint(address()); }
    /** @return a {@link XrVector2f} view of the {@code fov} field. */
    public XrVector2f fov() { return nfov(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraIntrinsicsBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_INTRINSICS_BD TYPE_CAMERA_INTRINSICS_BD} value to the {@code type} field. */
    public XrCameraIntrinsicsBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_INTRINSICS_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraIntrinsicsBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Copies the specified {@link XrVector2f} to the {@code focalLength} field. */
    public XrCameraIntrinsicsBD focalLength(XrVector2f value) { nfocalLength(address(), value); return this; }
    /** Passes the {@code focalLength} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrCameraIntrinsicsBD focalLength(java.util.function.Consumer<XrVector2f> consumer) { consumer.accept(focalLength()); return this; }
    /** Copies the specified {@link XrVector2f} to the {@code principalPoint} field. */
    public XrCameraIntrinsicsBD principalPoint(XrVector2f value) { nprincipalPoint(address(), value); return this; }
    /** Passes the {@code principalPoint} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrCameraIntrinsicsBD principalPoint(java.util.function.Consumer<XrVector2f> consumer) { consumer.accept(principalPoint()); return this; }
    /** Copies the specified {@link XrVector2f} to the {@code fov} field. */
    public XrCameraIntrinsicsBD fov(XrVector2f value) { nfov(address(), value); return this; }
    /** Passes the {@code fov} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrCameraIntrinsicsBD fov(java.util.function.Consumer<XrVector2f> consumer) { consumer.accept(fov()); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraIntrinsicsBD set(
        int type,
        long next,
        XrVector2f focalLength,
        XrVector2f principalPoint,
        XrVector2f fov
    ) {
        type(type);
        next(next);
        focalLength(focalLength);
        principalPoint(principalPoint);
        fov(fov);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraIntrinsicsBD set(XrCameraIntrinsicsBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraIntrinsicsBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraIntrinsicsBD malloc() {
        return new XrCameraIntrinsicsBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraIntrinsicsBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraIntrinsicsBD calloc() {
        return new XrCameraIntrinsicsBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraIntrinsicsBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraIntrinsicsBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraIntrinsicsBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraIntrinsicsBD} instance for the specified memory address. */
    public static XrCameraIntrinsicsBD create(long address) {
        return new XrCameraIntrinsicsBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraIntrinsicsBD createSafe(long address) {
        return address == NULL ? null : new XrCameraIntrinsicsBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraIntrinsicsBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraIntrinsicsBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraIntrinsicsBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraIntrinsicsBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraIntrinsicsBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraIntrinsicsBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraIntrinsicsBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraIntrinsicsBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraIntrinsicsBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraIntrinsicsBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraIntrinsicsBD malloc(MemoryStack stack) {
        return new XrCameraIntrinsicsBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraIntrinsicsBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraIntrinsicsBD calloc(MemoryStack stack) {
        return new XrCameraIntrinsicsBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraIntrinsicsBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraIntrinsicsBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraIntrinsicsBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraIntrinsicsBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraIntrinsicsBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraIntrinsicsBD.NEXT); }
    /** Unsafe version of {@link #focalLength}. */
    public static XrVector2f nfocalLength(long struct) { return XrVector2f.create(struct + XrCameraIntrinsicsBD.FOCALLENGTH); }
    /** Unsafe version of {@link #principalPoint}. */
    public static XrVector2f nprincipalPoint(long struct) { return XrVector2f.create(struct + XrCameraIntrinsicsBD.PRINCIPALPOINT); }
    /** Unsafe version of {@link #fov}. */
    public static XrVector2f nfov(long struct) { return XrVector2f.create(struct + XrCameraIntrinsicsBD.FOV); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraIntrinsicsBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraIntrinsicsBD.NEXT, value); }
    /** Unsafe version of {@link #focalLength(XrVector2f) focalLength}. */
    public static void nfocalLength(long struct, XrVector2f value) { memCopy(value.address(), struct + XrCameraIntrinsicsBD.FOCALLENGTH, XrVector2f.SIZEOF); }
    /** Unsafe version of {@link #principalPoint(XrVector2f) principalPoint}. */
    public static void nprincipalPoint(long struct, XrVector2f value) { memCopy(value.address(), struct + XrCameraIntrinsicsBD.PRINCIPALPOINT, XrVector2f.SIZEOF); }
    /** Unsafe version of {@link #fov(XrVector2f) fov}. */
    public static void nfov(long struct, XrVector2f value) { memCopy(value.address(), struct + XrCameraIntrinsicsBD.FOV, XrVector2f.SIZEOF); }

    // -----------------------------------

    /** An array of {@link XrCameraIntrinsicsBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraIntrinsicsBD, Buffer> implements NativeResource {

        private static final XrCameraIntrinsicsBD ELEMENT_FACTORY = XrCameraIntrinsicsBD.create(-1L);

        /**
         * Creates a new {@code XrCameraIntrinsicsBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraIntrinsicsBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraIntrinsicsBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraIntrinsicsBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCameraIntrinsicsBD.nnext(address()); }
        /** @return a {@link XrVector2f} view of the {@code focalLength} field. */
        public XrVector2f focalLength() { return XrCameraIntrinsicsBD.nfocalLength(address()); }
        /** @return a {@link XrVector2f} view of the {@code principalPoint} field. */
        public XrVector2f principalPoint() { return XrCameraIntrinsicsBD.nprincipalPoint(address()); }
        /** @return a {@link XrVector2f} view of the {@code fov} field. */
        public XrVector2f fov() { return XrCameraIntrinsicsBD.nfov(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraIntrinsicsBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraIntrinsicsBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_INTRINSICS_BD TYPE_CAMERA_INTRINSICS_BD} value to the {@code type} field. */
        public XrCameraIntrinsicsBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_INTRINSICS_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraIntrinsicsBD.Buffer next(@NativeType("void *") long value) { XrCameraIntrinsicsBD.nnext(address(), value); return this; }
        /** Copies the specified {@link XrVector2f} to the {@code focalLength} field. */
        public XrCameraIntrinsicsBD.Buffer focalLength(XrVector2f value) { XrCameraIntrinsicsBD.nfocalLength(address(), value); return this; }
        /** Passes the {@code focalLength} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrCameraIntrinsicsBD.Buffer focalLength(java.util.function.Consumer<XrVector2f> consumer) { consumer.accept(focalLength()); return this; }
        /** Copies the specified {@link XrVector2f} to the {@code principalPoint} field. */
        public XrCameraIntrinsicsBD.Buffer principalPoint(XrVector2f value) { XrCameraIntrinsicsBD.nprincipalPoint(address(), value); return this; }
        /** Passes the {@code principalPoint} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrCameraIntrinsicsBD.Buffer principalPoint(java.util.function.Consumer<XrVector2f> consumer) { consumer.accept(principalPoint()); return this; }
        /** Copies the specified {@link XrVector2f} to the {@code fov} field. */
        public XrCameraIntrinsicsBD.Buffer fov(XrVector2f value) { XrCameraIntrinsicsBD.nfov(address(), value); return this; }
        /** Passes the {@code fov} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrCameraIntrinsicsBD.Buffer fov(java.util.function.Consumer<XrVector2f> consumer) { consumer.accept(fov()); return this; }

    }

}