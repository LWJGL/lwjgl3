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
 * struct XrCameraSupportedCapabilitiesBD {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t capabilityCount;
 *     {@link XrCameraSupportedCapabilityBaseHeaderBD XrCameraSupportedCapabilityBaseHeaderBD} ** capabilities;
 * }</code></pre>
 */
public class XrCameraSupportedCapabilitiesBD extends Struct<XrCameraSupportedCapabilitiesBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        CAPABILITYCOUNT,
        CAPABILITIES;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        CAPABILITYCOUNT = layout.offsetof(2);
        CAPABILITIES = layout.offsetof(3);
    }

    protected XrCameraSupportedCapabilitiesBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraSupportedCapabilitiesBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraSupportedCapabilitiesBD(address, container);
    }

    /**
     * Creates a {@code XrCameraSupportedCapabilitiesBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraSupportedCapabilitiesBD(ByteBuffer container) {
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
    /** @return the value of the {@code capabilityCount} field. */
    @NativeType("uint32_t")
    public int capabilityCount() { return ncapabilityCount(address()); }
    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code capabilities} field. */
    @NativeType("XrCameraSupportedCapabilityBaseHeaderBD **")
    public PointerBuffer capabilities() { return ncapabilities(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraSupportedCapabilitiesBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_BD TYPE_CAMERA_SUPPORTED_CAPABILITIES_BD} value to the {@code type} field. */
    public XrCameraSupportedCapabilitiesBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraSupportedCapabilitiesBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link PointerBuffer} to the {@code capabilities} field. */
    public XrCameraSupportedCapabilitiesBD capabilities(@NativeType("XrCameraSupportedCapabilityBaseHeaderBD **") PointerBuffer value) { ncapabilities(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraSupportedCapabilitiesBD set(
        int type,
        long next,
        PointerBuffer capabilities
    ) {
        type(type);
        next(next);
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
    public XrCameraSupportedCapabilitiesBD set(XrCameraSupportedCapabilitiesBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraSupportedCapabilitiesBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilitiesBD malloc() {
        return new XrCameraSupportedCapabilitiesBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilitiesBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraSupportedCapabilitiesBD calloc() {
        return new XrCameraSupportedCapabilitiesBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraSupportedCapabilitiesBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraSupportedCapabilitiesBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraSupportedCapabilitiesBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraSupportedCapabilitiesBD} instance for the specified memory address. */
    public static XrCameraSupportedCapabilitiesBD create(long address) {
        return new XrCameraSupportedCapabilitiesBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraSupportedCapabilitiesBD createSafe(long address) {
        return address == NULL ? null : new XrCameraSupportedCapabilitiesBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraSupportedCapabilitiesBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraSupportedCapabilitiesBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilitiesBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilitiesBD malloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilitiesBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraSupportedCapabilitiesBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraSupportedCapabilitiesBD calloc(MemoryStack stack) {
        return new XrCameraSupportedCapabilitiesBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraSupportedCapabilitiesBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraSupportedCapabilitiesBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraSupportedCapabilitiesBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraSupportedCapabilitiesBD.NEXT); }
    /** Unsafe version of {@link #capabilityCount}. */
    public static int ncapabilityCount(long struct) { return memGetInt(struct + XrCameraSupportedCapabilitiesBD.CAPABILITYCOUNT); }
    /** Unsafe version of {@link #capabilities() capabilities}. */
    public static PointerBuffer ncapabilities(long struct) { return memPointerBuffer(memGetAddress(struct + XrCameraSupportedCapabilitiesBD.CAPABILITIES), ncapabilityCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraSupportedCapabilitiesBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraSupportedCapabilitiesBD.NEXT, value); }
    /** Sets the specified value to the {@code capabilityCount} field of the specified {@code struct}. */
    public static void ncapabilityCount(long struct, int value) { memPutInt(struct + XrCameraSupportedCapabilitiesBD.CAPABILITYCOUNT, value); }
    /** Unsafe version of {@link #capabilities(PointerBuffer) capabilities}. */
    public static void ncapabilities(long struct, PointerBuffer value) { memPutAddress(struct + XrCameraSupportedCapabilitiesBD.CAPABILITIES, memAddress(value)); ncapabilityCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrCameraSupportedCapabilitiesBD.CAPABILITIES));
    }

    // -----------------------------------

    /** An array of {@link XrCameraSupportedCapabilitiesBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraSupportedCapabilitiesBD, Buffer> implements NativeResource {

        private static final XrCameraSupportedCapabilitiesBD ELEMENT_FACTORY = XrCameraSupportedCapabilitiesBD.create(-1L);

        /**
         * Creates a new {@code XrCameraSupportedCapabilitiesBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraSupportedCapabilitiesBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraSupportedCapabilitiesBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraSupportedCapabilitiesBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCameraSupportedCapabilitiesBD.nnext(address()); }
        /** @return the value of the {@code capabilityCount} field. */
        @NativeType("uint32_t")
        public int capabilityCount() { return XrCameraSupportedCapabilitiesBD.ncapabilityCount(address()); }
        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code capabilities} field. */
        @NativeType("XrCameraSupportedCapabilityBaseHeaderBD **")
        public PointerBuffer capabilities() { return XrCameraSupportedCapabilitiesBD.ncapabilities(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraSupportedCapabilitiesBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraSupportedCapabilitiesBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_BD TYPE_CAMERA_SUPPORTED_CAPABILITIES_BD} value to the {@code type} field. */
        public XrCameraSupportedCapabilitiesBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraSupportedCapabilitiesBD.Buffer next(@NativeType("void *") long value) { XrCameraSupportedCapabilitiesBD.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link PointerBuffer} to the {@code capabilities} field. */
        public XrCameraSupportedCapabilitiesBD.Buffer capabilities(@NativeType("XrCameraSupportedCapabilityBaseHeaderBD **") PointerBuffer value) { XrCameraSupportedCapabilitiesBD.ncapabilities(address(), value); return this; }

    }

}