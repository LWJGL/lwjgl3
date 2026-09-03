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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre><code>
 * struct XrCameraCaptureSessionCreateInfoBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrCameraDeviceBD camera;
 *     uint32_t configCount;
 *     {@link XrCameraCapabilityBaseHeaderBD XrCameraCapabilityBaseHeaderBD} const * const * configs;
 * }</code></pre>
 */
public class XrCameraCaptureSessionCreateInfoBD extends Struct<XrCameraCaptureSessionCreateInfoBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        CAMERA,
        CONFIGCOUNT,
        CONFIGS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        CAMERA = layout.offsetof(2);
        CONFIGCOUNT = layout.offsetof(3);
        CONFIGS = layout.offsetof(4);
    }

    protected XrCameraCaptureSessionCreateInfoBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraCaptureSessionCreateInfoBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraCaptureSessionCreateInfoBD(address, container);
    }

    /**
     * Creates a {@code XrCameraCaptureSessionCreateInfoBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraCaptureSessionCreateInfoBD(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    @NativeType("XrStructureType")
    public int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    @NativeType("void const *")
    public long next() { return nnext(address()); }
    /** @return the value of the {@code camera} field. */
    @NativeType("XrCameraDeviceBD")
    public long camera() { return ncamera(address()); }
    /** @return the value of the {@code configCount} field. */
    @NativeType("uint32_t")
    public int configCount() { return nconfigCount(address()); }
    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code configs} field. */
    @NativeType("XrCameraCapabilityBaseHeaderBD const * const *")
    public PointerBuffer configs() { return nconfigs(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraCaptureSessionCreateInfoBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPTURE_SESSION_CREATE_INFO_BD TYPE_CAMERA_CAPTURE_SESSION_CREATE_INFO_BD} value to the {@code type} field. */
    public XrCameraCaptureSessionCreateInfoBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPTURE_SESSION_CREATE_INFO_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraCaptureSessionCreateInfoBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code camera} field. */
    public XrCameraCaptureSessionCreateInfoBD camera(XrCameraDeviceBD value) { ncamera(address(), value); return this; }
    /** Sets the address of the specified {@link PointerBuffer} to the {@code configs} field. */
    public XrCameraCaptureSessionCreateInfoBD configs(@NativeType("XrCameraCapabilityBaseHeaderBD const * const *") PointerBuffer value) { nconfigs(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraCaptureSessionCreateInfoBD set(
        int type,
        long next,
        XrCameraDeviceBD camera,
        PointerBuffer configs
    ) {
        type(type);
        next(next);
        camera(camera);
        configs(configs);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraCaptureSessionCreateInfoBD set(XrCameraCaptureSessionCreateInfoBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraCaptureSessionCreateInfoBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraCaptureSessionCreateInfoBD malloc() {
        return new XrCameraCaptureSessionCreateInfoBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCaptureSessionCreateInfoBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraCaptureSessionCreateInfoBD calloc() {
        return new XrCameraCaptureSessionCreateInfoBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCaptureSessionCreateInfoBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraCaptureSessionCreateInfoBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraCaptureSessionCreateInfoBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraCaptureSessionCreateInfoBD} instance for the specified memory address. */
    public static XrCameraCaptureSessionCreateInfoBD create(long address) {
        return new XrCameraCaptureSessionCreateInfoBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraCaptureSessionCreateInfoBD createSafe(long address) {
        return address == NULL ? null : new XrCameraCaptureSessionCreateInfoBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraCaptureSessionCreateInfoBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCaptureSessionCreateInfoBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraCaptureSessionCreateInfoBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCaptureSessionCreateInfoBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCaptureSessionCreateInfoBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCaptureSessionCreateInfoBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraCaptureSessionCreateInfoBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraCaptureSessionCreateInfoBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraCaptureSessionCreateInfoBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraCaptureSessionCreateInfoBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCaptureSessionCreateInfoBD malloc(MemoryStack stack) {
        return new XrCameraCaptureSessionCreateInfoBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraCaptureSessionCreateInfoBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCaptureSessionCreateInfoBD calloc(MemoryStack stack) {
        return new XrCameraCaptureSessionCreateInfoBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraCaptureSessionCreateInfoBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCaptureSessionCreateInfoBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCaptureSessionCreateInfoBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCaptureSessionCreateInfoBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraCaptureSessionCreateInfoBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraCaptureSessionCreateInfoBD.NEXT); }
    /** Unsafe version of {@link #camera}. */
    public static long ncamera(long struct) { return memGetAddress(struct + XrCameraCaptureSessionCreateInfoBD.CAMERA); }
    /** Unsafe version of {@link #configCount}. */
    public static int nconfigCount(long struct) { return memGetInt(struct + XrCameraCaptureSessionCreateInfoBD.CONFIGCOUNT); }
    /** Unsafe version of {@link #configs() configs}. */
    public static PointerBuffer nconfigs(long struct) { return memPointerBuffer(memGetAddress(struct + XrCameraCaptureSessionCreateInfoBD.CONFIGS), nconfigCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraCaptureSessionCreateInfoBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraCaptureSessionCreateInfoBD.NEXT, value); }
    /** Unsafe version of {@link #camera(XrCameraDeviceBD) camera}. */
    public static void ncamera(long struct, XrCameraDeviceBD value) { memPutAddress(struct + XrCameraCaptureSessionCreateInfoBD.CAMERA, value.address()); }
    /** Sets the specified value to the {@code configCount} field of the specified {@code struct}. */
    public static void nconfigCount(long struct, int value) { memPutInt(struct + XrCameraCaptureSessionCreateInfoBD.CONFIGCOUNT, value); }
    /** Unsafe version of {@link #configs(PointerBuffer) configs}. */
    public static void nconfigs(long struct, PointerBuffer value) { memPutAddress(struct + XrCameraCaptureSessionCreateInfoBD.CONFIGS, memAddress(value)); nconfigCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrCameraCaptureSessionCreateInfoBD.CAMERA));
        check(memGetAddress(struct + XrCameraCaptureSessionCreateInfoBD.CONFIGS));
    }

    // -----------------------------------

    /** An array of {@link XrCameraCaptureSessionCreateInfoBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraCaptureSessionCreateInfoBD, Buffer> implements NativeResource {

        private static final XrCameraCaptureSessionCreateInfoBD ELEMENT_FACTORY = XrCameraCaptureSessionCreateInfoBD.create(-1L);

        /**
         * Creates a new {@code XrCameraCaptureSessionCreateInfoBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraCaptureSessionCreateInfoBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraCaptureSessionCreateInfoBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraCaptureSessionCreateInfoBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraCaptureSessionCreateInfoBD.nnext(address()); }
        /** @return the value of the {@code camera} field. */
        @NativeType("XrCameraDeviceBD")
        public long camera() { return XrCameraCaptureSessionCreateInfoBD.ncamera(address()); }
        /** @return the value of the {@code configCount} field. */
        @NativeType("uint32_t")
        public int configCount() { return XrCameraCaptureSessionCreateInfoBD.nconfigCount(address()); }
        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code configs} field. */
        @NativeType("XrCameraCapabilityBaseHeaderBD const * const *")
        public PointerBuffer configs() { return XrCameraCaptureSessionCreateInfoBD.nconfigs(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraCaptureSessionCreateInfoBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraCaptureSessionCreateInfoBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPTURE_SESSION_CREATE_INFO_BD TYPE_CAMERA_CAPTURE_SESSION_CREATE_INFO_BD} value to the {@code type} field. */
        public XrCameraCaptureSessionCreateInfoBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPTURE_SESSION_CREATE_INFO_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraCaptureSessionCreateInfoBD.Buffer next(@NativeType("void const *") long value) { XrCameraCaptureSessionCreateInfoBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code camera} field. */
        public XrCameraCaptureSessionCreateInfoBD.Buffer camera(XrCameraDeviceBD value) { XrCameraCaptureSessionCreateInfoBD.ncamera(address(), value); return this; }
        /** Sets the address of the specified {@link PointerBuffer} to the {@code configs} field. */
        public XrCameraCaptureSessionCreateInfoBD.Buffer configs(@NativeType("XrCameraCapabilityBaseHeaderBD const * const *") PointerBuffer value) { XrCameraCaptureSessionCreateInfoBD.nconfigs(address(), value); return this; }

    }

}