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
 * <pre>{@code
 * struct XrSpatialCapabilityConfigurationImageTrackingEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialCapabilityEXT capability;
 *     uint32_t enabledComponentCount;
 *     XrSpatialComponentTypeEXT const * enabledComponents;
 *     uint32_t imageTrackingDatabaseCount;
 *     XrSpatialImageTrackingDatabaseEXT const * imageTrackingDatabases;
 * }}</pre>
 */
public class XrSpatialCapabilityConfigurationImageTrackingEXT extends Struct<XrSpatialCapabilityConfigurationImageTrackingEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        CAPABILITY,
        ENABLEDCOMPONENTCOUNT,
        ENABLEDCOMPONENTS,
        IMAGETRACKINGDATABASECOUNT,
        IMAGETRACKINGDATABASES;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        CAPABILITY = layout.offsetof(2);
        ENABLEDCOMPONENTCOUNT = layout.offsetof(3);
        ENABLEDCOMPONENTS = layout.offsetof(4);
        IMAGETRACKINGDATABASECOUNT = layout.offsetof(5);
        IMAGETRACKINGDATABASES = layout.offsetof(6);
    }

    protected XrSpatialCapabilityConfigurationImageTrackingEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialCapabilityConfigurationImageTrackingEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialCapabilityConfigurationImageTrackingEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialCapabilityConfigurationImageTrackingEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialCapabilityConfigurationImageTrackingEXT(ByteBuffer container) {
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
    /** @return the value of the {@code capability} field. */
    @NativeType("XrSpatialCapabilityEXT")
    public int capability() { return ncapability(address()); }
    /** @return the value of the {@code enabledComponentCount} field. */
    @NativeType("uint32_t")
    public int enabledComponentCount() { return nenabledComponentCount(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code enabledComponents} field. */
    @NativeType("XrSpatialComponentTypeEXT const *")
    public IntBuffer enabledComponents() { return nenabledComponents(address()); }
    /** @return the value of the {@code imageTrackingDatabaseCount} field. */
    @NativeType("uint32_t")
    public int imageTrackingDatabaseCount() { return nimageTrackingDatabaseCount(address()); }
    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code imageTrackingDatabases} field. */
    @NativeType("XrSpatialImageTrackingDatabaseEXT const *")
    public PointerBuffer imageTrackingDatabases() { return nimageTrackingDatabases(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialCapabilityConfigurationImageTrackingEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_CAPABILITY_CONFIGURATION_IMAGE_TRACKING_EXT TYPE_SPATIAL_CAPABILITY_CONFIGURATION_IMAGE_TRACKING_EXT} value to the {@code type} field. */
    public XrSpatialCapabilityConfigurationImageTrackingEXT type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_CAPABILITY_CONFIGURATION_IMAGE_TRACKING_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialCapabilityConfigurationImageTrackingEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code capability} field. */
    public XrSpatialCapabilityConfigurationImageTrackingEXT capability(@NativeType("XrSpatialCapabilityEXT") int value) { ncapability(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code enabledComponents} field. */
    public XrSpatialCapabilityConfigurationImageTrackingEXT enabledComponents(@NativeType("XrSpatialComponentTypeEXT const *") IntBuffer value) { nenabledComponents(address(), value); return this; }
    /** Sets the address of the specified {@link PointerBuffer} to the {@code imageTrackingDatabases} field. */
    public XrSpatialCapabilityConfigurationImageTrackingEXT imageTrackingDatabases(@NativeType("XrSpatialImageTrackingDatabaseEXT const *") PointerBuffer value) { nimageTrackingDatabases(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialCapabilityConfigurationImageTrackingEXT set(
        int type,
        long next,
        int capability,
        IntBuffer enabledComponents,
        PointerBuffer imageTrackingDatabases
    ) {
        type(type);
        next(next);
        capability(capability);
        enabledComponents(enabledComponents);
        imageTrackingDatabases(imageTrackingDatabases);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialCapabilityConfigurationImageTrackingEXT set(XrSpatialCapabilityConfigurationImageTrackingEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialCapabilityConfigurationImageTrackingEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT malloc() {
        return new XrSpatialCapabilityConfigurationImageTrackingEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialCapabilityConfigurationImageTrackingEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT calloc() {
        return new XrSpatialCapabilityConfigurationImageTrackingEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialCapabilityConfigurationImageTrackingEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialCapabilityConfigurationImageTrackingEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialCapabilityConfigurationImageTrackingEXT} instance for the specified memory address. */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT create(long address) {
        return new XrSpatialCapabilityConfigurationImageTrackingEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialCapabilityConfigurationImageTrackingEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialCapabilityConfigurationImageTrackingEXT(address, null);
    }

    /** Downcasts the specified {@code XrSpatialCapabilityConfigurationBaseHeaderEXT} instance to {@code XrSpatialCapabilityConfigurationImageTrackingEXT}. */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT create(XrSpatialCapabilityConfigurationBaseHeaderEXT value) {
        return new XrSpatialCapabilityConfigurationImageTrackingEXT(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrSpatialCapabilityConfigurationBaseHeaderEXT.Buffer} instance to {@code XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer}. */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer create(XrSpatialCapabilityConfigurationBaseHeaderEXT.Buffer value) {
        return new XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrSpatialCapabilityConfigurationImageTrackingEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT malloc(MemoryStack stack) {
        return new XrSpatialCapabilityConfigurationImageTrackingEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialCapabilityConfigurationImageTrackingEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT calloc(MemoryStack stack) {
        return new XrSpatialCapabilityConfigurationImageTrackingEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.NEXT); }
    /** Unsafe version of {@link #capability}. */
    public static int ncapability(long struct) { return memGetInt(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.CAPABILITY); }
    /** Unsafe version of {@link #enabledComponentCount}. */
    public static int nenabledComponentCount(long struct) { return memGetInt(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.ENABLEDCOMPONENTCOUNT); }
    /** Unsafe version of {@link #enabledComponents() enabledComponents}. */
    public static IntBuffer nenabledComponents(long struct) { return memIntBuffer(memGetAddress(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.ENABLEDCOMPONENTS), nenabledComponentCount(struct)); }
    /** Unsafe version of {@link #imageTrackingDatabaseCount}. */
    public static int nimageTrackingDatabaseCount(long struct) { return memGetInt(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.IMAGETRACKINGDATABASECOUNT); }
    /** Unsafe version of {@link #imageTrackingDatabases() imageTrackingDatabases}. */
    public static PointerBuffer nimageTrackingDatabases(long struct) { return memPointerBuffer(memGetAddress(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.IMAGETRACKINGDATABASES), nimageTrackingDatabaseCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.NEXT, value); }
    /** Unsafe version of {@link #capability(int) capability}. */
    public static void ncapability(long struct, int value) { memPutInt(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.CAPABILITY, value); }
    /** Sets the specified value to the {@code enabledComponentCount} field of the specified {@code struct}. */
    public static void nenabledComponentCount(long struct, int value) { memPutInt(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.ENABLEDCOMPONENTCOUNT, value); }
    /** Unsafe version of {@link #enabledComponents(IntBuffer) enabledComponents}. */
    public static void nenabledComponents(long struct, IntBuffer value) { memPutAddress(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.ENABLEDCOMPONENTS, memAddress(value)); nenabledComponentCount(struct, value.remaining()); }
    /** Sets the specified value to the {@code imageTrackingDatabaseCount} field of the specified {@code struct}. */
    public static void nimageTrackingDatabaseCount(long struct, int value) { memPutInt(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.IMAGETRACKINGDATABASECOUNT, value); }
    /** Unsafe version of {@link #imageTrackingDatabases(PointerBuffer) imageTrackingDatabases}. */
    public static void nimageTrackingDatabases(long struct, PointerBuffer value) { memPutAddress(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.IMAGETRACKINGDATABASES, memAddress(value)); nimageTrackingDatabaseCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.ENABLEDCOMPONENTS));
        check(memGetAddress(struct + XrSpatialCapabilityConfigurationImageTrackingEXT.IMAGETRACKINGDATABASES));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialCapabilityConfigurationImageTrackingEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialCapabilityConfigurationImageTrackingEXT, Buffer> implements NativeResource {

        private static final XrSpatialCapabilityConfigurationImageTrackingEXT ELEMENT_FACTORY = XrSpatialCapabilityConfigurationImageTrackingEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialCapabilityConfigurationImageTrackingEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialCapabilityConfigurationImageTrackingEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialCapabilityConfigurationImageTrackingEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialCapabilityConfigurationImageTrackingEXT.nnext(address()); }
        /** @return the value of the {@code capability} field. */
        @NativeType("XrSpatialCapabilityEXT")
        public int capability() { return XrSpatialCapabilityConfigurationImageTrackingEXT.ncapability(address()); }
        /** @return the value of the {@code enabledComponentCount} field. */
        @NativeType("uint32_t")
        public int enabledComponentCount() { return XrSpatialCapabilityConfigurationImageTrackingEXT.nenabledComponentCount(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code enabledComponents} field. */
        @NativeType("XrSpatialComponentTypeEXT const *")
        public IntBuffer enabledComponents() { return XrSpatialCapabilityConfigurationImageTrackingEXT.nenabledComponents(address()); }
        /** @return the value of the {@code imageTrackingDatabaseCount} field. */
        @NativeType("uint32_t")
        public int imageTrackingDatabaseCount() { return XrSpatialCapabilityConfigurationImageTrackingEXT.nimageTrackingDatabaseCount(address()); }
        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code imageTrackingDatabases} field. */
        @NativeType("XrSpatialImageTrackingDatabaseEXT const *")
        public PointerBuffer imageTrackingDatabases() { return XrSpatialCapabilityConfigurationImageTrackingEXT.nimageTrackingDatabases(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialCapabilityConfigurationImageTrackingEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_SPATIAL_CAPABILITY_CONFIGURATION_IMAGE_TRACKING_EXT TYPE_SPATIAL_CAPABILITY_CONFIGURATION_IMAGE_TRACKING_EXT} value to the {@code type} field. */
        public XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_SPATIAL_CAPABILITY_CONFIGURATION_IMAGE_TRACKING_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialCapabilityConfigurationImageTrackingEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code capability} field. */
        public XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer capability(@NativeType("XrSpatialCapabilityEXT") int value) { XrSpatialCapabilityConfigurationImageTrackingEXT.ncapability(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code enabledComponents} field. */
        public XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer enabledComponents(@NativeType("XrSpatialComponentTypeEXT const *") IntBuffer value) { XrSpatialCapabilityConfigurationImageTrackingEXT.nenabledComponents(address(), value); return this; }
        /** Sets the address of the specified {@link PointerBuffer} to the {@code imageTrackingDatabases} field. */
        public XrSpatialCapabilityConfigurationImageTrackingEXT.Buffer imageTrackingDatabases(@NativeType("XrSpatialImageTrackingDatabaseEXT const *") PointerBuffer value) { XrSpatialCapabilityConfigurationImageTrackingEXT.nimageTrackingDatabases(address(), value); return this; }

    }

}