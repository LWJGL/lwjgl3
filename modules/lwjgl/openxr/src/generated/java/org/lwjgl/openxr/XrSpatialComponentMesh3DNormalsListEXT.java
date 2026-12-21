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
 * struct XrSpatialComponentMesh3DNormalsListEXT {
 *     XrStructureType type;
 *     void * next;
 *     uint32_t meshNormalsCount;
 *     {@link XrSpatialBufferEXT XrSpatialBufferEXT} * meshNormals;
 * }</code></pre>
 */
public class XrSpatialComponentMesh3DNormalsListEXT extends Struct<XrSpatialComponentMesh3DNormalsListEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        MESHNORMALSCOUNT,
        MESHNORMALS;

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
        MESHNORMALSCOUNT = layout.offsetof(2);
        MESHNORMALS = layout.offsetof(3);
    }

    protected XrSpatialComponentMesh3DNormalsListEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialComponentMesh3DNormalsListEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialComponentMesh3DNormalsListEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialComponentMesh3DNormalsListEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialComponentMesh3DNormalsListEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void *") long next() { return nnext(address()); }
    /** @return the value of the {@code meshNormalsCount} field. */
    public @NativeType("uint32_t") int meshNormalsCount() { return nmeshNormalsCount(address()); }
    /** @return a {@link XrSpatialBufferEXT.Buffer} view of the struct array pointed to by the {@code meshNormals} field. */
    public @NativeType("XrSpatialBufferEXT *") XrSpatialBufferEXT.Buffer meshNormals() { return nmeshNormals(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialComponentMesh3DNormalsListEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialMeshTracking#XR_TYPE_SPATIAL_COMPONENT_MESH_3D_NORMALS_LIST_EXT TYPE_SPATIAL_COMPONENT_MESH_3D_NORMALS_LIST_EXT} value to the {@code type} field. */
    public XrSpatialComponentMesh3DNormalsListEXT type$Default() { return type(EXTSpatialMeshTracking.XR_TYPE_SPATIAL_COMPONENT_MESH_3D_NORMALS_LIST_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialComponentMesh3DNormalsListEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the address of the specified {@link XrSpatialBufferEXT.Buffer} to the {@code meshNormals} field. */
    public XrSpatialComponentMesh3DNormalsListEXT meshNormals(@NativeType("XrSpatialBufferEXT *") XrSpatialBufferEXT.Buffer value) { nmeshNormals(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialComponentMesh3DNormalsListEXT set(
        int type,
        long next,
        XrSpatialBufferEXT.Buffer meshNormals
    ) {
        type(type);
        next(next);
        meshNormals(meshNormals);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialComponentMesh3DNormalsListEXT set(XrSpatialComponentMesh3DNormalsListEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialComponentMesh3DNormalsListEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentMesh3DNormalsListEXT malloc() {
        return new XrSpatialComponentMesh3DNormalsListEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentMesh3DNormalsListEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialComponentMesh3DNormalsListEXT calloc() {
        return new XrSpatialComponentMesh3DNormalsListEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialComponentMesh3DNormalsListEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialComponentMesh3DNormalsListEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialComponentMesh3DNormalsListEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialComponentMesh3DNormalsListEXT} instance for the specified memory address. */
    public static XrSpatialComponentMesh3DNormalsListEXT create(long address) {
        return new XrSpatialComponentMesh3DNormalsListEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialComponentMesh3DNormalsListEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialComponentMesh3DNormalsListEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DNormalsListEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DNormalsListEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DNormalsListEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DNormalsListEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DNormalsListEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DNormalsListEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialComponentMesh3DNormalsListEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DNormalsListEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialComponentMesh3DNormalsListEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialComponentMesh3DNormalsListEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentMesh3DNormalsListEXT malloc(MemoryStack stack) {
        return new XrSpatialComponentMesh3DNormalsListEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialComponentMesh3DNormalsListEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialComponentMesh3DNormalsListEXT calloc(MemoryStack stack) {
        return new XrSpatialComponentMesh3DNormalsListEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DNormalsListEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DNormalsListEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialComponentMesh3DNormalsListEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialComponentMesh3DNormalsListEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialComponentMesh3DNormalsListEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialComponentMesh3DNormalsListEXT.NEXT); }
    /** Unsafe version of {@link #meshNormalsCount() meshNormalsCount}. */
    public static int nmeshNormalsCount(long struct) { return memGetInt(struct + XrSpatialComponentMesh3DNormalsListEXT.MESHNORMALSCOUNT); }
    /** Unsafe version of {@link #meshNormals() meshNormals}. */
    public static XrSpatialBufferEXT.Buffer nmeshNormals(long struct) { return XrSpatialBufferEXT.create(memGetAddress(struct + XrSpatialComponentMesh3DNormalsListEXT.MESHNORMALS), nmeshNormalsCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialComponentMesh3DNormalsListEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialComponentMesh3DNormalsListEXT.NEXT, value); }
    /** Sets the specified value to the {@code meshNormalsCount} field of the specified {@code struct}. */
    public static void nmeshNormalsCount(long struct, int value) { memPutInt(struct + XrSpatialComponentMesh3DNormalsListEXT.MESHNORMALSCOUNT, value); }
    /** Unsafe version of {@link #meshNormals(XrSpatialBufferEXT.Buffer) meshNormals}. */
    public static void nmeshNormals(long struct, XrSpatialBufferEXT.Buffer value) {
        memPutAddress(struct + XrSpatialComponentMesh3DNormalsListEXT.MESHNORMALS, value.address());
        nmeshNormalsCount(struct, value.remaining());
    }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialComponentMesh3DNormalsListEXT.MESHNORMALS));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialComponentMesh3DNormalsListEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialComponentMesh3DNormalsListEXT, Buffer> implements NativeResource {

        private static final XrSpatialComponentMesh3DNormalsListEXT ELEMENT_FACTORY = XrSpatialComponentMesh3DNormalsListEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialComponentMesh3DNormalsListEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialComponentMesh3DNormalsListEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialComponentMesh3DNormalsListEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrSpatialComponentMesh3DNormalsListEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void *") long next() { return XrSpatialComponentMesh3DNormalsListEXT.nnext(address()); }
        /** @return the value of the {@code meshNormalsCount} field. */
        public @NativeType("uint32_t") int meshNormalsCount() { return XrSpatialComponentMesh3DNormalsListEXT.nmeshNormalsCount(address()); }
        /** @return a {@link XrSpatialBufferEXT.Buffer} view of the struct array pointed to by the {@code meshNormals} field. */
        public @NativeType("XrSpatialBufferEXT *") XrSpatialBufferEXT.Buffer meshNormals() { return XrSpatialComponentMesh3DNormalsListEXT.nmeshNormals(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialComponentMesh3DNormalsListEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialComponentMesh3DNormalsListEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialMeshTracking#XR_TYPE_SPATIAL_COMPONENT_MESH_3D_NORMALS_LIST_EXT TYPE_SPATIAL_COMPONENT_MESH_3D_NORMALS_LIST_EXT} value to the {@code type} field. */
        public XrSpatialComponentMesh3DNormalsListEXT.Buffer type$Default() { return type(EXTSpatialMeshTracking.XR_TYPE_SPATIAL_COMPONENT_MESH_3D_NORMALS_LIST_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialComponentMesh3DNormalsListEXT.Buffer next(@NativeType("void *") long value) { XrSpatialComponentMesh3DNormalsListEXT.nnext(address(), value); return this; }
        /** Sets the address of the specified {@link XrSpatialBufferEXT.Buffer} to the {@code meshNormals} field. */
        public XrSpatialComponentMesh3DNormalsListEXT.Buffer meshNormals(@NativeType("XrSpatialBufferEXT *") XrSpatialBufferEXT.Buffer value) { XrSpatialComponentMesh3DNormalsListEXT.nmeshNormals(address(), value); return this; }

    }

}