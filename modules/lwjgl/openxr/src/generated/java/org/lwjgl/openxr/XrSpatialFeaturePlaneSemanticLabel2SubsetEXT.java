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

/**
 * <pre>{@code
 * struct XrSpatialFeaturePlaneSemanticLabel2SubsetEXT {
 *     XrStructureType type;
 *     void const * next;
 *     uint32_t semanticLabelCount;
 *     XrSpatialPlaneSemanticLabel2EXT const * semanticLabels;
 * }}</pre>
 */
public class XrSpatialFeaturePlaneSemanticLabel2SubsetEXT extends Struct<XrSpatialFeaturePlaneSemanticLabel2SubsetEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        SEMANTICLABELCOUNT,
        SEMANTICLABELS;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        SEMANTICLABELCOUNT = layout.offsetof(2);
        SEMANTICLABELS = layout.offsetof(3);
    }

    protected XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialFeaturePlaneSemanticLabel2SubsetEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialFeaturePlaneSemanticLabel2SubsetEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void const *") long next() { return nnext(address()); }
    /** @return the value of the {@code semanticLabelCount} field. */
    public @NativeType("uint32_t") int semanticLabelCount() { return nsemanticLabelCount(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code semanticLabels} field. */
    public @NativeType("XrSpatialPlaneSemanticLabel2EXT const *") IntBuffer semanticLabels() { return nsemanticLabels(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialPlaneSemanticLabel2#XR_TYPE_SPATIAL_FEATURE_PLANE_SEMANTIC_LABEL2_SUBSET_EXT TYPE_SPATIAL_FEATURE_PLANE_SEMANTIC_LABEL2_SUBSET_EXT} value to the {@code type} field. */
    public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT type$Default() { return type(EXTSpatialPlaneSemanticLabel2.XR_TYPE_SPATIAL_FEATURE_PLANE_SEMANTIC_LABEL2_SUBSET_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code semanticLabels} field. */
    public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT semanticLabels(@NativeType("XrSpatialPlaneSemanticLabel2EXT const *") IntBuffer value) { nsemanticLabels(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT set(
        int type,
        long next,
        IntBuffer semanticLabels
    ) {
        type(type);
        next(next);
        semanticLabels(semanticLabels);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT set(XrSpatialFeaturePlaneSemanticLabel2SubsetEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialFeaturePlaneSemanticLabel2SubsetEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT malloc() {
        return new XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialFeaturePlaneSemanticLabel2SubsetEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT calloc() {
        return new XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialFeaturePlaneSemanticLabel2SubsetEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialFeaturePlaneSemanticLabel2SubsetEXT} instance for the specified memory address. */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT create(long address) {
        return new XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialFeaturePlaneSemanticLabel2SubsetEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialFeaturePlaneSemanticLabel2SubsetEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT malloc(MemoryStack stack) {
        return new XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialFeaturePlaneSemanticLabel2SubsetEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT calloc(MemoryStack stack) {
        return new XrSpatialFeaturePlaneSemanticLabel2SubsetEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.NEXT); }
    /** Unsafe version of {@link #semanticLabelCount() semanticLabelCount}. */
    public static int nsemanticLabelCount(long struct) { return memGetInt(struct + XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.SEMANTICLABELCOUNT); }
    /** Unsafe version of {@link #semanticLabels() semanticLabels}. */
    public static IntBuffer nsemanticLabels(long struct) { return memIntBuffer(memGetAddress(struct + XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.SEMANTICLABELS), nsemanticLabelCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.NEXT, value); }
    /** Sets the specified value to the {@code semanticLabelCount} field of the specified {@code struct}. */
    public static void nsemanticLabelCount(long struct, int value) { memPutInt(struct + XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.SEMANTICLABELCOUNT, value); }
    /** Unsafe version of {@link #semanticLabels(IntBuffer) semanticLabels}. */
    public static void nsemanticLabels(long struct, IntBuffer value) {
        memPutAddress(struct + XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.SEMANTICLABELS, memAddress(value));
        nsemanticLabelCount(struct, value.remaining());
    }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.SEMANTICLABELS));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialFeaturePlaneSemanticLabel2SubsetEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialFeaturePlaneSemanticLabel2SubsetEXT, Buffer> implements NativeResource {

        private static final XrSpatialFeaturePlaneSemanticLabel2SubsetEXT ELEMENT_FACTORY = XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialFeaturePlaneSemanticLabel2SubsetEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialFeaturePlaneSemanticLabel2SubsetEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void const *") long next() { return XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.nnext(address()); }
        /** @return the value of the {@code semanticLabelCount} field. */
        public @NativeType("uint32_t") int semanticLabelCount() { return XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.nsemanticLabelCount(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code semanticLabels} field. */
        public @NativeType("XrSpatialPlaneSemanticLabel2EXT const *") IntBuffer semanticLabels() { return XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.nsemanticLabels(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialPlaneSemanticLabel2#XR_TYPE_SPATIAL_FEATURE_PLANE_SEMANTIC_LABEL2_SUBSET_EXT TYPE_SPATIAL_FEATURE_PLANE_SEMANTIC_LABEL2_SUBSET_EXT} value to the {@code type} field. */
        public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer type$Default() { return type(EXTSpatialPlaneSemanticLabel2.XR_TYPE_SPATIAL_FEATURE_PLANE_SEMANTIC_LABEL2_SUBSET_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code semanticLabels} field. */
        public XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.Buffer semanticLabels(@NativeType("XrSpatialPlaneSemanticLabel2EXT const *") IntBuffer value) { XrSpatialFeaturePlaneSemanticLabel2SubsetEXT.nsemanticLabels(address(), value); return this; }

    }

}