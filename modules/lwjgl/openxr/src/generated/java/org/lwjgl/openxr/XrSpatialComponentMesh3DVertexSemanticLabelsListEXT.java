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
 * <pre><code>
 * struct XrSpatialComponentMesh3DVertexSemanticLabelsListEXT {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t meshSemanticLabelsCount;
 *     {@link XrSpatialBufferEXT XrSpatialBufferEXT} * meshSemanticLabels;
 * }</code></pre>
 */
public class XrSpatialComponentMesh3DVertexSemanticLabelsListEXT extends Struct<XrSpatialComponentMesh3DVertexSemanticLabelsListEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        MESHSEMANTICLABELSCOUNT,
        MESHSEMANTICLABELS;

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
        MESHSEMANTICLABELSCOUNT = layout.offsetof(2);
        MESHSEMANTICLABELS = layout.offsetof(3);
    }

    protected XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialComponentMesh3DVertexSemanticLabelsListEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialComponentMesh3DVertexSemanticLabelsListEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void *") long next() { return nnext(address()); }
    /** @return the value of the {@code meshSemanticLabelsCount} field. */
    public @NativeType("uint32_t") int meshSemanticLabelsCount() { return nmeshSemanticLabelsCount(address()); }
    /** @return a {@link XrSpatialBufferEXT.Buffer} view of the struct array pointed to by the {@code meshSemanticLabels} field. */
    public @NativeType("XrSpatialBufferEXT *") XrSpatialBufferEXT.Buffer meshSemanticLabels() { return nmeshSemanticLabels(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialMeshTracking#XR_TYPE_SPATIAL_COMPONENT_MESH_3D_VERTEX_SEMANTIC_LABELS_LIST_EXT TYPE_SPATIAL_COMPONENT_MESH_3D_VERTEX_SEMANTIC_LABELS_LIST_EXT} value to the {@code type} field. */
    public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT type$Default() { return type(EXTSpatialMeshTracking.XR_TYPE_SPATIAL_COMPONENT_MESH_3D_VERTEX_SEMANTIC_LABELS_LIST_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link XrSpatialBufferEXT.Buffer} to the {@code meshSemanticLabels} field. */
    public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT meshSemanticLabels(@NativeType("XrSpatialBufferEXT *") XrSpatialBufferEXT.Buffer value) { nmeshSemanticLabels(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT set(
        int type,
        long next,
        XrSpatialBufferEXT.Buffer meshSemanticLabels
    ) {
        type(type);
        next(next);
        meshSemanticLabels(meshSemanticLabels);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT set(XrSpatialComponentMesh3DVertexSemanticLabelsListEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialComponentMesh3DVertexSemanticLabelsListEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT malloc() {
        return new XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentMesh3DVertexSemanticLabelsListEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT calloc() {
        return new XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentMesh3DVertexSemanticLabelsListEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialComponentMesh3DVertexSemanticLabelsListEXT} instance for the specified memory address. */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT create(long address) {
        return new XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialComponentMesh3DVertexSemanticLabelsListEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialComponentMesh3DVertexSemanticLabelsListEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT malloc(MemoryStack stack) {
        return new XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialComponentMesh3DVertexSemanticLabelsListEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT calloc(MemoryStack stack) {
        return new XrSpatialComponentMesh3DVertexSemanticLabelsListEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.NEXT); }
    /** Unsafe version of {@link #meshSemanticLabelsCount() meshSemanticLabelsCount}. */
    public static int nmeshSemanticLabelsCount(long struct) { return memGetInt(struct + XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.MESHSEMANTICLABELSCOUNT); }
    /** Unsafe version of {@link #meshSemanticLabels() meshSemanticLabels}. */
    public static XrSpatialBufferEXT.Buffer nmeshSemanticLabels(long struct) { return XrSpatialBufferEXT.create(memGetAddress(struct + XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.MESHSEMANTICLABELS), nmeshSemanticLabelsCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.NEXT, value); }
    /** Sets the specified value to the {@code meshSemanticLabelsCount} field of the specified {@code struct}. */
    public static void nmeshSemanticLabelsCount(long struct, int value) { memPutInt(struct + XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.MESHSEMANTICLABELSCOUNT, value); }
    /** Unsafe version of {@link #meshSemanticLabels(XrSpatialBufferEXT.Buffer) meshSemanticLabels}. */
    public static void nmeshSemanticLabels(long struct, XrSpatialBufferEXT.Buffer value) {
        memPutAddress(struct + XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.MESHSEMANTICLABELS, value.address());
        nmeshSemanticLabelsCount(struct, value.remaining());
    }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.MESHSEMANTICLABELS));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialComponentMesh3DVertexSemanticLabelsListEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialComponentMesh3DVertexSemanticLabelsListEXT, Buffer> implements NativeResource {

        private static final XrSpatialComponentMesh3DVertexSemanticLabelsListEXT ELEMENT_FACTORY = XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialComponentMesh3DVertexSemanticLabelsListEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialComponentMesh3DVertexSemanticLabelsListEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void *") long next() { return XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.nnext(address()); }
        /** @return the value of the {@code meshSemanticLabelsCount} field. */
        public @NativeType("uint32_t") int meshSemanticLabelsCount() { return XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.nmeshSemanticLabelsCount(address()); }
        /** @return a {@link XrSpatialBufferEXT.Buffer} view of the struct array pointed to by the {@code meshSemanticLabels} field. */
        public @NativeType("XrSpatialBufferEXT *") XrSpatialBufferEXT.Buffer meshSemanticLabels() { return XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.nmeshSemanticLabels(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialMeshTracking#XR_TYPE_SPATIAL_COMPONENT_MESH_3D_VERTEX_SEMANTIC_LABELS_LIST_EXT TYPE_SPATIAL_COMPONENT_MESH_3D_VERTEX_SEMANTIC_LABELS_LIST_EXT} value to the {@code type} field. */
        public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer type$Default() { return type(EXTSpatialMeshTracking.XR_TYPE_SPATIAL_COMPONENT_MESH_3D_VERTEX_SEMANTIC_LABELS_LIST_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer next(@NativeType("void *") long value) { XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link XrSpatialBufferEXT.Buffer} to the {@code meshSemanticLabels} field. */
        public XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.Buffer meshSemanticLabels(@NativeType("XrSpatialBufferEXT *") XrSpatialBufferEXT.Buffer value) { XrSpatialComponentMesh3DVertexSemanticLabelsListEXT.nmeshSemanticLabels(address(), value); return this; }

    }

}