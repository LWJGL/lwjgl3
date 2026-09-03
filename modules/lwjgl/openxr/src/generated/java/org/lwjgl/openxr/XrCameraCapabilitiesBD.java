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
 * struct XrCameraCapabilitiesBD {
 *     XrStructureType type;
 *     void const * next;
 *     uint32_t capabilityCount;
 *     {@link XrCameraCapabilityBaseHeaderBD XrCameraCapabilityBaseHeaderBD} ** capabilities;
 * }</code></pre>
 */
public class XrCameraCapabilitiesBD extends Struct<XrCameraCapabilitiesBD> implements NativeResource {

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

    protected XrCameraCapabilitiesBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraCapabilitiesBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraCapabilitiesBD(address, container);
    }

    /**
     * Creates a {@code XrCameraCapabilitiesBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraCapabilitiesBD(ByteBuffer container) {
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
    /** @return the value of the {@code capabilityCount} field. */
    @NativeType("uint32_t")
    public int capabilityCount() { return ncapabilityCount(address()); }
    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code capabilities} field. */
    @NativeType("XrCameraCapabilityBaseHeaderBD **")
    public PointerBuffer capabilities() { return ncapabilities(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraCapabilitiesBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITIES_BD TYPE_CAMERA_CAPABILITIES_BD} value to the {@code type} field. */
    public XrCameraCapabilitiesBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITIES_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraCapabilitiesBD next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link PointerBuffer} to the {@code capabilities} field. */
    public XrCameraCapabilitiesBD capabilities(@NativeType("XrCameraCapabilityBaseHeaderBD **") PointerBuffer value) { ncapabilities(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraCapabilitiesBD set(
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
    public XrCameraCapabilitiesBD set(XrCameraCapabilitiesBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraCapabilitiesBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilitiesBD malloc() {
        return new XrCameraCapabilitiesBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilitiesBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraCapabilitiesBD calloc() {
        return new XrCameraCapabilitiesBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraCapabilitiesBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraCapabilitiesBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraCapabilitiesBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraCapabilitiesBD} instance for the specified memory address. */
    public static XrCameraCapabilitiesBD create(long address) {
        return new XrCameraCapabilitiesBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraCapabilitiesBD createSafe(long address) {
        return address == NULL ? null : new XrCameraCapabilitiesBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraCapabilitiesBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilitiesBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilitiesBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilitiesBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilitiesBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilitiesBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraCapabilitiesBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilitiesBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraCapabilitiesBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraCapabilitiesBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilitiesBD malloc(MemoryStack stack) {
        return new XrCameraCapabilitiesBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraCapabilitiesBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraCapabilitiesBD calloc(MemoryStack stack) {
        return new XrCameraCapabilitiesBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraCapabilitiesBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilitiesBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraCapabilitiesBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraCapabilitiesBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraCapabilitiesBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraCapabilitiesBD.NEXT); }
    /** Unsafe version of {@link #capabilityCount}. */
    public static int ncapabilityCount(long struct) { return memGetInt(struct + XrCameraCapabilitiesBD.CAPABILITYCOUNT); }
    /** Unsafe version of {@link #capabilities() capabilities}. */
    public static PointerBuffer ncapabilities(long struct) { return memPointerBuffer(memGetAddress(struct + XrCameraCapabilitiesBD.CAPABILITIES), ncapabilityCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraCapabilitiesBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraCapabilitiesBD.NEXT, value); }
    /** Sets the specified value to the {@code capabilityCount} field of the specified {@code struct}. */
    public static void ncapabilityCount(long struct, int value) { memPutInt(struct + XrCameraCapabilitiesBD.CAPABILITYCOUNT, value); }
    /** Unsafe version of {@link #capabilities(PointerBuffer) capabilities}. */
    public static void ncapabilities(long struct, PointerBuffer value) { memPutAddress(struct + XrCameraCapabilitiesBD.CAPABILITIES, memAddress(value)); ncapabilityCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrCameraCapabilitiesBD.CAPABILITIES));
    }

    // -----------------------------------

    /** An array of {@link XrCameraCapabilitiesBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraCapabilitiesBD, Buffer> implements NativeResource {

        private static final XrCameraCapabilitiesBD ELEMENT_FACTORY = XrCameraCapabilitiesBD.create(-1L);

        /**
         * Creates a new {@code XrCameraCapabilitiesBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraCapabilitiesBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraCapabilitiesBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraCapabilitiesBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrCameraCapabilitiesBD.nnext(address()); }
        /** @return the value of the {@code capabilityCount} field. */
        @NativeType("uint32_t")
        public int capabilityCount() { return XrCameraCapabilitiesBD.ncapabilityCount(address()); }
        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code capabilities} field. */
        @NativeType("XrCameraCapabilityBaseHeaderBD **")
        public PointerBuffer capabilities() { return XrCameraCapabilitiesBD.ncapabilities(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraCapabilitiesBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraCapabilitiesBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_CAPABILITIES_BD TYPE_CAMERA_CAPABILITIES_BD} value to the {@code type} field. */
        public XrCameraCapabilitiesBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_CAPABILITIES_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraCapabilitiesBD.Buffer next(@NativeType("void const *") long value) { XrCameraCapabilitiesBD.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link PointerBuffer} to the {@code capabilities} field. */
        public XrCameraCapabilitiesBD.Buffer capabilities(@NativeType("XrCameraCapabilityBaseHeaderBD **") PointerBuffer value) { XrCameraCapabilitiesBD.ncapabilities(address(), value); return this; }

    }

}