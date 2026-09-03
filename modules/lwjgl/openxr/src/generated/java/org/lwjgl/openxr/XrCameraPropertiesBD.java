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
 * struct XrCameraPropertiesBD {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t propertyCount;
 *     {@link XrCameraPropertyBaseHeaderBD XrCameraPropertyBaseHeaderBD} ** properties;
 * }</code></pre>
 */
public class XrCameraPropertiesBD extends Struct<XrCameraPropertiesBD> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        PROPERTYCOUNT,
        PROPERTIES;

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
        PROPERTYCOUNT = layout.offsetof(2);
        PROPERTIES = layout.offsetof(3);
    }

    protected XrCameraPropertiesBD(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCameraPropertiesBD create(long address, @Nullable ByteBuffer container) {
        return new XrCameraPropertiesBD(address, container);
    }

    /**
     * Creates a {@code XrCameraPropertiesBD} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCameraPropertiesBD(ByteBuffer container) {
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
    /** @return the value of the {@code propertyCount} field. */
    @NativeType("uint32_t")
    public int propertyCount() { return npropertyCount(address()); }
    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code properties} field. */
    @NativeType("XrCameraPropertyBaseHeaderBD **")
    public PointerBuffer properties() { return nproperties(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCameraPropertiesBD type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTIES_BD TYPE_CAMERA_PROPERTIES_BD} value to the {@code type} field. */
    public XrCameraPropertiesBD type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTIES_BD); }
    /** Sets the specified value to the {@code next} field. */
    public XrCameraPropertiesBD next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link PointerBuffer} to the {@code properties} field. */
    public XrCameraPropertiesBD properties(@NativeType("XrCameraPropertyBaseHeaderBD **") PointerBuffer value) { nproperties(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCameraPropertiesBD set(
        int type,
        long next,
        PointerBuffer properties
    ) {
        type(type);
        next(next);
        properties(properties);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCameraPropertiesBD set(XrCameraPropertiesBD src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCameraPropertiesBD} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCameraPropertiesBD malloc() {
        return new XrCameraPropertiesBD(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertiesBD} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCameraPropertiesBD calloc() {
        return new XrCameraPropertiesBD(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCameraPropertiesBD} instance allocated with {@link BufferUtils}. */
    public static XrCameraPropertiesBD create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCameraPropertiesBD(memAddress(container), container);
    }

    /** Returns a new {@code XrCameraPropertiesBD} instance for the specified memory address. */
    public static XrCameraPropertiesBD create(long address) {
        return new XrCameraPropertiesBD(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCameraPropertiesBD createSafe(long address) {
        return address == NULL ? null : new XrCameraPropertiesBD(address, null);
    }

    /**
     * Returns a new {@link XrCameraPropertiesBD.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesBD.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertiesBD.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesBD.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertiesBD.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesBD.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCameraPropertiesBD.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesBD.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCameraPropertiesBD.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrCameraPropertiesBD} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertiesBD malloc(MemoryStack stack) {
        return new XrCameraPropertiesBD(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCameraPropertiesBD} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCameraPropertiesBD calloc(MemoryStack stack) {
        return new XrCameraPropertiesBD(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCameraPropertiesBD.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesBD.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCameraPropertiesBD.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCameraPropertiesBD.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCameraPropertiesBD.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCameraPropertiesBD.NEXT); }
    /** Unsafe version of {@link #propertyCount}. */
    public static int npropertyCount(long struct) { return memGetInt(struct + XrCameraPropertiesBD.PROPERTYCOUNT); }
    /** Unsafe version of {@link #properties() properties}. */
    public static PointerBuffer nproperties(long struct) { return memPointerBuffer(memGetAddress(struct + XrCameraPropertiesBD.PROPERTIES), npropertyCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCameraPropertiesBD.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCameraPropertiesBD.NEXT, value); }
    /** Sets the specified value to the {@code propertyCount} field of the specified {@code struct}. */
    public static void npropertyCount(long struct, int value) { memPutInt(struct + XrCameraPropertiesBD.PROPERTYCOUNT, value); }
    /** Unsafe version of {@link #properties(PointerBuffer) properties}. */
    public static void nproperties(long struct, PointerBuffer value) { memPutAddress(struct + XrCameraPropertiesBD.PROPERTIES, memAddress(value)); npropertyCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrCameraPropertiesBD.PROPERTIES));
    }

    // -----------------------------------

    /** An array of {@link XrCameraPropertiesBD} structs. */
    public static class Buffer extends StructBuffer<XrCameraPropertiesBD, Buffer> implements NativeResource {

        private static final XrCameraPropertiesBD ELEMENT_FACTORY = XrCameraPropertiesBD.create(-1L);

        /**
         * Creates a new {@code XrCameraPropertiesBD.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCameraPropertiesBD#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCameraPropertiesBD getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCameraPropertiesBD.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCameraPropertiesBD.nnext(address()); }
        /** @return the value of the {@code propertyCount} field. */
        @NativeType("uint32_t")
        public int propertyCount() { return XrCameraPropertiesBD.npropertyCount(address()); }
        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code properties} field. */
        @NativeType("XrCameraPropertyBaseHeaderBD **")
        public PointerBuffer properties() { return XrCameraPropertiesBD.nproperties(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCameraPropertiesBD.Buffer type(@NativeType("XrStructureType") int value) { XrCameraPropertiesBD.ntype(address(), value); return this; }
        /** Sets the {@link BDCameraImage#XR_TYPE_CAMERA_PROPERTIES_BD TYPE_CAMERA_PROPERTIES_BD} value to the {@code type} field. */
        public XrCameraPropertiesBD.Buffer type$Default() { return type(BDCameraImage.XR_TYPE_CAMERA_PROPERTIES_BD); }
        /** Sets the specified value to the {@code next} field. */
        public XrCameraPropertiesBD.Buffer next(@NativeType("void *") long value) { XrCameraPropertiesBD.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link PointerBuffer} to the {@code properties} field. */
        public XrCameraPropertiesBD.Buffer properties(@NativeType("XrCameraPropertyBaseHeaderBD **") PointerBuffer value) { XrCameraPropertiesBD.nproperties(address(), value); return this; }

    }

}