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
 * struct XrSpatialComponentPlaneSemanticLabel2ListEXT {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t semanticLabelCount;
 *     XrSpatialPlaneSemanticLabel2EXT * semanticLabels;
 * }}</pre>
 */
public class XrSpatialComponentPlaneSemanticLabel2ListEXT extends Struct<XrSpatialComponentPlaneSemanticLabel2ListEXT> implements NativeResource {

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

    protected XrSpatialComponentPlaneSemanticLabel2ListEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialComponentPlaneSemanticLabel2ListEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialComponentPlaneSemanticLabel2ListEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialComponentPlaneSemanticLabel2ListEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialComponentPlaneSemanticLabel2ListEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void *") long next() { return nnext(address()); }
    /** @return the value of the {@code semanticLabelCount} field. */
    public @NativeType("uint32_t") int semanticLabelCount() { return nsemanticLabelCount(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code semanticLabels} field. */
    public @NativeType("XrSpatialPlaneSemanticLabel2EXT *") IntBuffer semanticLabels() { return nsemanticLabels(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialComponentPlaneSemanticLabel2ListEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialPlaneSemanticLabel2#XR_TYPE_SPATIAL_COMPONENT_PLANE_SEMANTIC_LABEL2_LIST_EXT TYPE_SPATIAL_COMPONENT_PLANE_SEMANTIC_LABEL2_LIST_EXT} value to the {@code type} field. */
    public XrSpatialComponentPlaneSemanticLabel2ListEXT type$Default() { return type(EXTSpatialPlaneSemanticLabel2.XR_TYPE_SPATIAL_COMPONENT_PLANE_SEMANTIC_LABEL2_LIST_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialComponentPlaneSemanticLabel2ListEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code semanticLabels} field. */
    public XrSpatialComponentPlaneSemanticLabel2ListEXT semanticLabels(@NativeType("XrSpatialPlaneSemanticLabel2EXT *") IntBuffer value) { nsemanticLabels(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialComponentPlaneSemanticLabel2ListEXT set(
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
    public XrSpatialComponentPlaneSemanticLabel2ListEXT set(XrSpatialComponentPlaneSemanticLabel2ListEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialComponentPlaneSemanticLabel2ListEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT malloc() {
        return new XrSpatialComponentPlaneSemanticLabel2ListEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentPlaneSemanticLabel2ListEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT calloc() {
        return new XrSpatialComponentPlaneSemanticLabel2ListEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentPlaneSemanticLabel2ListEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialComponentPlaneSemanticLabel2ListEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialComponentPlaneSemanticLabel2ListEXT} instance for the specified memory address. */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT create(long address) {
        return new XrSpatialComponentPlaneSemanticLabel2ListEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialComponentPlaneSemanticLabel2ListEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialComponentPlaneSemanticLabel2ListEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialComponentPlaneSemanticLabel2ListEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT malloc(MemoryStack stack) {
        return new XrSpatialComponentPlaneSemanticLabel2ListEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialComponentPlaneSemanticLabel2ListEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT calloc(MemoryStack stack) {
        return new XrSpatialComponentPlaneSemanticLabel2ListEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialComponentPlaneSemanticLabel2ListEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialComponentPlaneSemanticLabel2ListEXT.NEXT); }
    /** Unsafe version of {@link #semanticLabelCount() semanticLabelCount}. */
    public static int nsemanticLabelCount(long struct) { return memGetInt(struct + XrSpatialComponentPlaneSemanticLabel2ListEXT.SEMANTICLABELCOUNT); }
    /** Unsafe version of {@link #semanticLabels() semanticLabels}. */
    public static IntBuffer nsemanticLabels(long struct) { return memIntBuffer(memGetAddress(struct + XrSpatialComponentPlaneSemanticLabel2ListEXT.SEMANTICLABELS), nsemanticLabelCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialComponentPlaneSemanticLabel2ListEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialComponentPlaneSemanticLabel2ListEXT.NEXT, value); }
    /** Sets the specified value to the {@code semanticLabelCount} field of the specified {@code struct}. */
    public static void nsemanticLabelCount(long struct, int value) { memPutInt(struct + XrSpatialComponentPlaneSemanticLabel2ListEXT.SEMANTICLABELCOUNT, value); }
    /** Unsafe version of {@link #semanticLabels(IntBuffer) semanticLabels}. */
    public static void nsemanticLabels(long struct, IntBuffer value) {
        memPutAddress(struct + XrSpatialComponentPlaneSemanticLabel2ListEXT.SEMANTICLABELS, memAddress(value));
        nsemanticLabelCount(struct, value.remaining());
    }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialComponentPlaneSemanticLabel2ListEXT.SEMANTICLABELS));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialComponentPlaneSemanticLabel2ListEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialComponentPlaneSemanticLabel2ListEXT, Buffer> implements NativeResource {

        private static final XrSpatialComponentPlaneSemanticLabel2ListEXT ELEMENT_FACTORY = XrSpatialComponentPlaneSemanticLabel2ListEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialComponentPlaneSemanticLabel2ListEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialComponentPlaneSemanticLabel2ListEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrSpatialComponentPlaneSemanticLabel2ListEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void *") long next() { return XrSpatialComponentPlaneSemanticLabel2ListEXT.nnext(address()); }
        /** @return the value of the {@code semanticLabelCount} field. */
        public @NativeType("uint32_t") int semanticLabelCount() { return XrSpatialComponentPlaneSemanticLabel2ListEXT.nsemanticLabelCount(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code semanticLabels} field. */
        public @NativeType("XrSpatialPlaneSemanticLabel2EXT *") IntBuffer semanticLabels() { return XrSpatialComponentPlaneSemanticLabel2ListEXT.nsemanticLabels(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialComponentPlaneSemanticLabel2ListEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialPlaneSemanticLabel2#XR_TYPE_SPATIAL_COMPONENT_PLANE_SEMANTIC_LABEL2_LIST_EXT TYPE_SPATIAL_COMPONENT_PLANE_SEMANTIC_LABEL2_LIST_EXT} value to the {@code type} field. */
        public XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer type$Default() { return type(EXTSpatialPlaneSemanticLabel2.XR_TYPE_SPATIAL_COMPONENT_PLANE_SEMANTIC_LABEL2_LIST_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer next(@NativeType("void *") long value) { XrSpatialComponentPlaneSemanticLabel2ListEXT.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code semanticLabels} field. */
        public XrSpatialComponentPlaneSemanticLabel2ListEXT.Buffer semanticLabels(@NativeType("XrSpatialPlaneSemanticLabel2EXT *") IntBuffer value) { XrSpatialComponentPlaneSemanticLabel2ListEXT.nsemanticLabels(address(), value); return this; }

    }

}