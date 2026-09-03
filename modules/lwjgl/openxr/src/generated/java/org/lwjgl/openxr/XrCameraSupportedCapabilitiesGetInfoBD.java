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
 * <pre>{@code
 * struct XrCameraSupportedCapabilitiesGetInfoBD {
 *     XrStructureType type;
 *     void const * next;
 *     XrCameraIdBD id;
 * }}</pre>
 */
public class XrCameraSupportedCapabilitiesGetInfoBD extends Struct<XrCameraSupportedCapabilitiesGetInfoBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        ID;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        ID = layout.offsetof(2);
    }

    protected XrCameraSupportedCapabilitiesGetInfoBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraSupportedCapabilitiesGetInfoBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraSupportedCapabilitiesGetInfoBD(address, container);
    }

    /**
     * Creates a {@code XrCameraSupportedCapabilitiesGetInfoBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraSupportedCapabilitiesGetInfoBD(ByteBuffer container) {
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
    /** @return the value of the {@code id} field. */
    @NativeType("XrCameraIdBD")
    public long id() { return nid(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraSupportedCapabilitiesGetInfoBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_GET_INFO_BD TYPE_CAMERA_SUPPORTED_CAPABILITIES_GET_INFO_BD} value to the {@code type} field. */
    public XrCameraSupportedCapabilitiesGetInfoBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_GET_INFO_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraSupportedCapabilitiesGetInfoBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code id} field. */
    public XrCameraSupportedCapabilitiesGetInfoBD id(@NativeType("XrCameraIdBD") long value) { nid(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraSupportedCapabilitiesGetInfoBD set(
        int type,
        long next,
        long id
    ) {
        type(type);
        next(next);
        id(id);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraSupportedCapabilitiesGetInfoBD set(XrCameraSupportedCapabilitiesGetInfoBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraSupportedCapabilitiesGetInfoBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilitiesGetInfoBD malloc() {
        return new XrCameraSupportedCapabilitiesGetInfoBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilitiesGetInfoBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilitiesGetInfoBD calloc() {
        return new XrCameraSupportedCapabilitiesGetInfoBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilitiesGetInfoBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraSupportedCapabilitiesGetInfoBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraSupportedCapabilitiesGetInfoBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraSupportedCapabilitiesGetInfoBD} instance for the specified memory address. */
    public static XrCameraSupportedCapabilitiesGetInfoBD create(long address) {
        return new XrCameraSupportedCapabilitiesGetInfoBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraSupportedCapabilitiesGetInfoBD createSafe(long address) {
        return address == NULL ? null : new XrCameraSupportedCapabilitiesGetInfoBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesGetInfoBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesGetInfoBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesGetInfoBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesGetInfoBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesGetInfoBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesGetInfoBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraSupportedCapabilitiesGetInfoBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesGetInfoBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraSupportedCapabilitiesGetInfoBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilitiesGetInfoBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilitiesGetInfoBD malloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilitiesGetInfoBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilitiesGetInfoBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilitiesGetInfoBD calloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilitiesGetInfoBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesGetInfoBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesGetInfoBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesGetInfoBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesGetInfoBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraSupportedCapabilitiesGetInfoBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraSupportedCapabilitiesGetInfoBD.NEXT); }
    /** Unsafe version of {@link #id}. */
    public static long nid(long struct) { return memGetLong(struct + XrCameraSupportedCapabilitiesGetInfoBD.ID); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraSupportedCapabilitiesGetInfoBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraSupportedCapabilitiesGetInfoBD.NEXT, value); }
    /** Unsafe version of {@link #id(long) id}. */
    public static void nid(long struct, long value) { memPutLong(struct + XrCameraSupportedCapabilitiesGetInfoBD.ID, value); }

    // -----------------------------------

    /** An array of {@link XrCameraSupportedCapabilitiesGetInfoBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraSupportedCapabilitiesGetInfoBD, Buffer> implements NativeResource {

        private static final XrCameraSupportedCapabilitiesGetInfoBD ELEMENT_FACTORY = XrCameraSupportedCapabilitiesGetInfoBD.create(-1L);

        /**
         * Creates a new {@code XrCameraSupportedCapabilitiesGetInfoBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraSupportedCapabilitiesGetInfoBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraSupportedCapabilitiesGetInfoBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraSupportedCapabilitiesGetInfoBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraSupportedCapabilitiesGetInfoBD.nnext(address()); }
        /** @return the value of the {@code id} field. */
        @NativeType("XrCameraIdBD")
        public long id() { return XrCameraSupportedCapabilitiesGetInfoBD.nid(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraSupportedCapabilitiesGetInfoBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraSupportedCapabilitiesGetInfoBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_GET_INFO_BD TYPE_CAMERA_SUPPORTED_CAPABILITIES_GET_INFO_BD} value to the {@code type} field. */
        public XrCameraSupportedCapabilitiesGetInfoBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_GET_INFO_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraSupportedCapabilitiesGetInfoBD.Buffer next(@NativeType("void const *") long value) { XrCameraSupportedCapabilitiesGetInfoBD.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code id} field. */
        public XrCameraSupportedCapabilitiesGetInfoBD.Buffer id(@NativeType("XrCameraIdBD") long value) { XrCameraSupportedCapabilitiesGetInfoBD.nid(address(), value); return this; }

    }

}