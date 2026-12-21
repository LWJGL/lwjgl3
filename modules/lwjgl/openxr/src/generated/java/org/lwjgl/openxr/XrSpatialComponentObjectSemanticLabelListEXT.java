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
 * struct XrSpatialComponentObjectSemanticLabelListEXT {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t semanticLabelCount;
 *     XrSpatialObjectSemanticLabelEXT * semanticLabels;
 * }}</pre>
 */
public class XrSpatialComponentObjectSemanticLabelListEXT extends Struct<XrSpatialComponentObjectSemanticLabelListEXT> implements NativeResource {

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

    protected XrSpatialComponentObjectSemanticLabelListEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialComponentObjectSemanticLabelListEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialComponentObjectSemanticLabelListEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialComponentObjectSemanticLabelListEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialComponentObjectSemanticLabelListEXT(ByteBuffer container) {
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
    public @NativeType("XrSpatialObjectSemanticLabelEXT *") IntBuffer semanticLabels() { return nsemanticLabels(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialComponentObjectSemanticLabelListEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialObjectTracking#XR_TYPE_SPATIAL_COMPONENT_OBJECT_SEMANTIC_LABEL_LIST_EXT TYPE_SPATIAL_COMPONENT_OBJECT_SEMANTIC_LABEL_LIST_EXT} value to the {@code type} field. */
    public XrSpatialComponentObjectSemanticLabelListEXT type$Default() { return type(EXTSpatialObjectTracking.XR_TYPE_SPATIAL_COMPONENT_OBJECT_SEMANTIC_LABEL_LIST_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialComponentObjectSemanticLabelListEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link IntBuffer} to the {@code semanticLabels} field. */
    public XrSpatialComponentObjectSemanticLabelListEXT semanticLabels(@NativeType("XrSpatialObjectSemanticLabelEXT *") IntBuffer value) { nsemanticLabels(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialComponentObjectSemanticLabelListEXT set(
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
    public XrSpatialComponentObjectSemanticLabelListEXT set(XrSpatialComponentObjectSemanticLabelListEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialComponentObjectSemanticLabelListEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentObjectSemanticLabelListEXT malloc() {
        return new XrSpatialComponentObjectSemanticLabelListEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentObjectSemanticLabelListEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentObjectSemanticLabelListEXT calloc() {
        return new XrSpatialComponentObjectSemanticLabelListEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentObjectSemanticLabelListEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialComponentObjectSemanticLabelListEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialComponentObjectSemanticLabelListEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialComponentObjectSemanticLabelListEXT} instance for the specified memory address. */
    public static XrSpatialComponentObjectSemanticLabelListEXT create(long address) {
        return new XrSpatialComponentObjectSemanticLabelListEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialComponentObjectSemanticLabelListEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialComponentObjectSemanticLabelListEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialComponentObjectSemanticLabelListEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentObjectSemanticLabelListEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentObjectSemanticLabelListEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentObjectSemanticLabelListEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentObjectSemanticLabelListEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentObjectSemanticLabelListEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialComponentObjectSemanticLabelListEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentObjectSemanticLabelListEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialComponentObjectSemanticLabelListEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialComponentObjectSemanticLabelListEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentObjectSemanticLabelListEXT malloc(MemoryStack stack) {
        return new XrSpatialComponentObjectSemanticLabelListEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialComponentObjectSemanticLabelListEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentObjectSemanticLabelListEXT calloc(MemoryStack stack) {
        return new XrSpatialComponentObjectSemanticLabelListEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialComponentObjectSemanticLabelListEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentObjectSemanticLabelListEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentObjectSemanticLabelListEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentObjectSemanticLabelListEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialComponentObjectSemanticLabelListEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialComponentObjectSemanticLabelListEXT.NEXT); }
    /** Unsafe version of {@link #semanticLabelCount() semanticLabelCount}. */
    public static int nsemanticLabelCount(long struct) { return memGetInt(struct + XrSpatialComponentObjectSemanticLabelListEXT.SEMANTICLABELCOUNT); }
    /** Unsafe version of {@link #semanticLabels() semanticLabels}. */
    public static IntBuffer nsemanticLabels(long struct) { return memIntBuffer(memGetAddress(struct + XrSpatialComponentObjectSemanticLabelListEXT.SEMANTICLABELS), nsemanticLabelCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialComponentObjectSemanticLabelListEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialComponentObjectSemanticLabelListEXT.NEXT, value); }
    /** Sets the specified value to the {@code semanticLabelCount} field of the specified {@code struct}. */
    public static void nsemanticLabelCount(long struct, int value) { memPutInt(struct + XrSpatialComponentObjectSemanticLabelListEXT.SEMANTICLABELCOUNT, value); }
    /** Unsafe version of {@link #semanticLabels(IntBuffer) semanticLabels}. */
    public static void nsemanticLabels(long struct, IntBuffer value) {
        memPutAddress(struct + XrSpatialComponentObjectSemanticLabelListEXT.SEMANTICLABELS, memAddress(value));
        nsemanticLabelCount(struct, value.remaining());
    }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialComponentObjectSemanticLabelListEXT.SEMANTICLABELS));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialComponentObjectSemanticLabelListEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialComponentObjectSemanticLabelListEXT, Buffer> implements NativeResource {

        private static final XrSpatialComponentObjectSemanticLabelListEXT ELEMENT_FACTORY = XrSpatialComponentObjectSemanticLabelListEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialComponentObjectSemanticLabelListEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialComponentObjectSemanticLabelListEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialComponentObjectSemanticLabelListEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrSpatialComponentObjectSemanticLabelListEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void *") long next() { return XrSpatialComponentObjectSemanticLabelListEXT.nnext(address()); }
        /** @return the value of the {@code semanticLabelCount} field. */
        public @NativeType("uint32_t") int semanticLabelCount() { return XrSpatialComponentObjectSemanticLabelListEXT.nsemanticLabelCount(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code semanticLabels} field. */
        public @NativeType("XrSpatialObjectSemanticLabelEXT *") IntBuffer semanticLabels() { return XrSpatialComponentObjectSemanticLabelListEXT.nsemanticLabels(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialComponentObjectSemanticLabelListEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialComponentObjectSemanticLabelListEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialObjectTracking#XR_TYPE_SPATIAL_COMPONENT_OBJECT_SEMANTIC_LABEL_LIST_EXT TYPE_SPATIAL_COMPONENT_OBJECT_SEMANTIC_LABEL_LIST_EXT} value to the {@code type} field. */
        public XrSpatialComponentObjectSemanticLabelListEXT.Buffer type$Default() { return type(EXTSpatialObjectTracking.XR_TYPE_SPATIAL_COMPONENT_OBJECT_SEMANTIC_LABEL_LIST_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialComponentObjectSemanticLabelListEXT.Buffer next(@NativeType("void *") long value) { XrSpatialComponentObjectSemanticLabelListEXT.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link IntBuffer} to the {@code semanticLabels} field. */
        public XrSpatialComponentObjectSemanticLabelListEXT.Buffer semanticLabels(@NativeType("XrSpatialObjectSemanticLabelEXT *") IntBuffer value) { XrSpatialComponentObjectSemanticLabelListEXT.nsemanticLabels(address(), value); return this; }

    }

}