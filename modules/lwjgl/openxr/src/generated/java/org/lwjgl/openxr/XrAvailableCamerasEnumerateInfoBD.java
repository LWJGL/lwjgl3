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
 * struct XrAvailableCamerasEnumerateInfoBD {
 *     XrStructureType type;
 *     void const * next;
 *     {@link XrCameraPropertiesBD XrCameraPropertiesBD} const * properties;
 *     {@link XrCameraCapabilitiesBD XrCameraCapabilitiesBD} const * capabilities;
 * }</code></pre>
 */
public class XrAvailableCamerasEnumerateInfoBD extends Struct<XrAvailableCamerasEnumerateInfoBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        PROPERTIES,
        CAPABILITIES;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        PROPERTIES = layout.offsetof(2);
        CAPABILITIES = layout.offsetof(3);
    }

    protected XrAvailableCamerasEnumerateInfoBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrAvailableCamerasEnumerateInfoBD create(long address, @Nullable ByteBuffer container) {
        return new XrAvailableCamerasEnumerateInfoBD(address, container);
    }

    /**
     * Creates a {@code XrAvailableCamerasEnumerateInfoBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrAvailableCamerasEnumerateInfoBD(ByteBuffer container) {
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
    /** @return a {@link XrCameraPropertiesBD} view of the struct pointed to by the {@code properties} field. */
    @NativeType("XrCameraPropertiesBD const *")
    public @Nullable XrCameraPropertiesBD properties() { return nproperties(address()); }
    /** @return a {@link XrCameraCapabilitiesBD} view of the struct pointed to by the {@code capabilities} field. */
    @NativeType("XrCameraCapabilitiesBD const *")
    public @Nullable XrCameraCapabilitiesBD capabilities() { return ncapabilities(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrAvailableCamerasEnumerateInfoBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_AVAILABLE_CAMERAS_ENUMERATE_INFO_BD TYPE_AVAILABLE_CAMERAS_ENUMERATE_INFO_BD} value to the {@code type} field. */
    public XrAvailableCamerasEnumerateInfoBD type$Default() { return type(BDCameraImage.XR_TYPE_AVAILABLE_CAMERAS_ENUMERATE_INFO_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrAvailableCamerasEnumerateInfoBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link XrCameraPropertiesBD} to the {@code properties} field. */
    public XrAvailableCamerasEnumerateInfoBD properties(@Nullable @NativeType("XrCameraPropertiesBD const *") XrCameraPropertiesBD value) { nproperties(address(), value); return this; }
    /** Sets the address of the specified {@link XrCameraCapabilitiesBD} to the {@code capabilities} field. */
    public XrAvailableCamerasEnumerateInfoBD capabilities(@Nullable @NativeType("XrCameraCapabilitiesBD const *") XrCameraCapabilitiesBD value) { ncapabilities(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrAvailableCamerasEnumerateInfoBD set(
        int type,
        long next,
        @Nullable XrCameraPropertiesBD properties,
        @Nullable XrCameraCapabilitiesBD capabilities
    ) {
        type(type);
        next(next);
        properties(properties);
        capabilities(capabilities);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrAvailableCamerasEnumerateInfoBD set(XrAvailableCamerasEnumerateInfoBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrAvailableCamerasEnumerateInfoBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrAvailableCamerasEnumerateInfoBD malloc() {
        return new XrAvailableCamerasEnumerateInfoBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrAvailableCamerasEnumerateInfoBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrAvailableCamerasEnumerateInfoBD calloc() {
        return new XrAvailableCamerasEnumerateInfoBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrAvailableCamerasEnumerateInfoBD} instance allocated with {@link BufferUtils}. */
    public static XrAvailableCamerasEnumerateInfoBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrAvailableCamerasEnumerateInfoBD(memAddress(container), container);
    }

    /** Returns a new {@code XrAvailableCamerasEnumerateInfoBD} instance for the specified memory address. */
    public static XrAvailableCamerasEnumerateInfoBD create(long address) {
        return new XrAvailableCamerasEnumerateInfoBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrAvailableCamerasEnumerateInfoBD createSafe(long address) {
        return address == NULL ? null : new XrAvailableCamerasEnumerateInfoBD(address, null);
    }

    /**
     * Returns a new {@link XrAvailableCamerasEnumerateInfoBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAvailableCamerasEnumerateInfoBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrAvailableCamerasEnumerateInfoBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrAvailableCamerasEnumerateInfoBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAvailableCamerasEnumerateInfoBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrAvailableCamerasEnumerateInfoBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrAvailableCamerasEnumerateInfoBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrAvailableCamerasEnumerateInfoBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrAvailableCamerasEnumerateInfoBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrAvailableCamerasEnumerateInfoBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAvailableCamerasEnumerateInfoBD malloc(MemoryStack stack) {
        return new XrAvailableCamerasEnumerateInfoBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrAvailableCamerasEnumerateInfoBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrAvailableCamerasEnumerateInfoBD calloc(MemoryStack stack) {
        return new XrAvailableCamerasEnumerateInfoBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrAvailableCamerasEnumerateInfoBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAvailableCamerasEnumerateInfoBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrAvailableCamerasEnumerateInfoBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrAvailableCamerasEnumerateInfoBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrAvailableCamerasEnumerateInfoBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrAvailableCamerasEnumerateInfoBD.NEXT); }
    /** Unsafe version of {@link #properties}. */
    public static @Nullable XrCameraPropertiesBD nproperties(long struct) { return XrCameraPropertiesBD.createSafe(memGetAddress(struct + XrAvailableCamerasEnumerateInfoBD.PROPERTIES)); }
    /** Unsafe version of {@link #capabilities}. */
    public static @Nullable XrCameraCapabilitiesBD ncapabilities(long struct) { return XrCameraCapabilitiesBD.createSafe(memGetAddress(struct + XrAvailableCamerasEnumerateInfoBD.CAPABILITIES)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrAvailableCamerasEnumerateInfoBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrAvailableCamerasEnumerateInfoBD.NEXT, value); }
    /** Unsafe version of {@link #properties(XrCameraPropertiesBD) properties}. */
    public static void nproperties(long struct, @Nullable XrCameraPropertiesBD value) { memPutAddress(struct + XrAvailableCamerasEnumerateInfoBD.PROPERTIES, memAddressSafe(value)); }
    /** Unsafe version of {@link #capabilities(XrCameraCapabilitiesBD) capabilities}. */
    public static void ncapabilities(long struct, @Nullable XrCameraCapabilitiesBD value) { memPutAddress(struct + XrAvailableCamerasEnumerateInfoBD.CAPABILITIES, memAddressSafe(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        long properties = memGetAddress(struct + XrAvailableCamerasEnumerateInfoBD.PROPERTIES);
        if (properties != NULL) {
            XrCameraPropertiesBD.validate(properties);
        }
        long capabilities = memGetAddress(struct + XrAvailableCamerasEnumerateInfoBD.CAPABILITIES);
        if (capabilities != NULL) {
            XrCameraCapabilitiesBD.validate(capabilities);
        }
    }

    // -----------------------------------

    /** An array of {@link XrAvailableCamerasEnumerateInfoBD} structs. */
    public static class Buffer extends StructBuffer<XrAvailableCamerasEnumerateInfoBD, Buffer> implements NativeResource {

        private static final XrAvailableCamerasEnumerateInfoBD ELEMENT_FACTORY = XrAvailableCamerasEnumerateInfoBD.create(-1L);

        /**
         * Creates a new {@code XrAvailableCamerasEnumerateInfoBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrAvailableCamerasEnumerateInfoBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrAvailableCamerasEnumerateInfoBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrAvailableCamerasEnumerateInfoBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrAvailableCamerasEnumerateInfoBD.nnext(address()); }
        /** @return a {@link XrCameraPropertiesBD} view of the struct pointed to by the {@code properties} field. */
        @NativeType("XrCameraPropertiesBD const *")
        public @Nullable XrCameraPropertiesBD properties() { return XrAvailableCamerasEnumerateInfoBD.nproperties(address()); }
        /** @return a {@link XrCameraCapabilitiesBD} view of the struct pointed to by the {@code capabilities} field. */
        @NativeType("XrCameraCapabilitiesBD const *")
        public @Nullable XrCameraCapabilitiesBD capabilities() { return XrAvailableCamerasEnumerateInfoBD.ncapabilities(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrAvailableCamerasEnumerateInfoBD.Buffer type(@NativeType("XrStructureType") int value) { XrAvailableCamerasEnumerateInfoBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_AVAILABLE_CAMERAS_ENUMERATE_INFO_BD TYPE_AVAILABLE_CAMERAS_ENUMERATE_INFO_BD} value to the {@code type} field. */
        public XrAvailableCamerasEnumerateInfoBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_AVAILABLE_CAMERAS_ENUMERATE_INFO_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrAvailableCamerasEnumerateInfoBD.Buffer next(@NativeType("void const *") long value) { XrAvailableCamerasEnumerateInfoBD.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link XrCameraPropertiesBD} to the {@code properties} field. */
        public XrAvailableCamerasEnumerateInfoBD.Buffer properties(@Nullable @NativeType("XrCameraPropertiesBD const *") XrCameraPropertiesBD value) { XrAvailableCamerasEnumerateInfoBD.nproperties(address(), value); return this; }
        /** Sets the address of the specified {@link XrCameraCapabilitiesBD} to the {@code capabilities} field. */
        public XrAvailableCamerasEnumerateInfoBD.Buffer capabilities(@Nullable @NativeType("XrCameraCapabilitiesBD const *") XrCameraCapabilitiesBD value) { XrAvailableCamerasEnumerateInfoBD.ncapabilities(address(), value); return this; }

    }

}