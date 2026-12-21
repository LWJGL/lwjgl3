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

/**
 * <pre>{@code
 * struct XrSpatialFilterArchetypeEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialArchetypeIdEXT archetype;
 * }}</pre>
 */
public class XrSpatialFilterArchetypeEXT extends Struct<XrSpatialFilterArchetypeEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        ARCHETYPE;

    static {
        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(8)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        ARCHETYPE = layout.offsetof(2);
    }

    protected XrSpatialFilterArchetypeEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialFilterArchetypeEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialFilterArchetypeEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialFilterArchetypeEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialFilterArchetypeEXT(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void const *") long next() { return nnext(address()); }
    /** @return the value of the {@code archetype} field. */
    public @NativeType("XrSpatialArchetypeIdEXT") long archetype() { return narchetype(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialFilterArchetypeEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialEntityArchetypes#XR_TYPE_SPATIAL_FILTER_ARCHETYPE_EXT TYPE_SPATIAL_FILTER_ARCHETYPE_EXT} value to the {@code type} field. */
    public XrSpatialFilterArchetypeEXT type$Default() { return type(EXTSpatialEntityArchetypes.XR_TYPE_SPATIAL_FILTER_ARCHETYPE_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialFilterArchetypeEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code archetype} field. */
    public XrSpatialFilterArchetypeEXT archetype(@NativeType("XrSpatialArchetypeIdEXT") long value) { narchetype(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialFilterArchetypeEXT set(
        int type,
        long next,
        long archetype
    ) {
        type(type);
        next(next);
        archetype(archetype);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialFilterArchetypeEXT set(XrSpatialFilterArchetypeEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialFilterArchetypeEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialFilterArchetypeEXT malloc() {
        return new XrSpatialFilterArchetypeEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialFilterArchetypeEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialFilterArchetypeEXT calloc() {
        return new XrSpatialFilterArchetypeEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialFilterArchetypeEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialFilterArchetypeEXT create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialFilterArchetypeEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialFilterArchetypeEXT} instance for the specified memory address. */
    public static XrSpatialFilterArchetypeEXT create(long address) {
        return new XrSpatialFilterArchetypeEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialFilterArchetypeEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialFilterArchetypeEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialFilterArchetypeEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialFilterArchetypeEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialFilterArchetypeEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialFilterArchetypeEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialFilterArchetypeEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialFilterArchetypeEXT.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialFilterArchetypeEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialFilterArchetypeEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialFilterArchetypeEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialFilterArchetypeEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialFilterArchetypeEXT malloc(MemoryStack stack) {
        return new XrSpatialFilterArchetypeEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialFilterArchetypeEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialFilterArchetypeEXT calloc(MemoryStack stack) {
        return new XrSpatialFilterArchetypeEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialFilterArchetypeEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialFilterArchetypeEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialFilterArchetypeEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialFilterArchetypeEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialFilterArchetypeEXT.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialFilterArchetypeEXT.NEXT); }
    /** Unsafe version of {@link #archetype() archetype}. */
    public static long narchetype(long struct) { return memGetLong(struct + XrSpatialFilterArchetypeEXT.ARCHETYPE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialFilterArchetypeEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialFilterArchetypeEXT.NEXT, value); }
    /** Unsafe version of {@link #archetype(long) archetype}. */
    public static void narchetype(long struct, long value) { memPutLong(struct + XrSpatialFilterArchetypeEXT.ARCHETYPE, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialFilterArchetypeEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialFilterArchetypeEXT, Buffer> implements NativeResource {

        private static final XrSpatialFilterArchetypeEXT ELEMENT_FACTORY = XrSpatialFilterArchetypeEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialFilterArchetypeEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialFilterArchetypeEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialFilterArchetypeEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrSpatialFilterArchetypeEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void const *") long next() { return XrSpatialFilterArchetypeEXT.nnext(address()); }
        /** @return the value of the {@code archetype} field. */
        public @NativeType("XrSpatialArchetypeIdEXT") long archetype() { return XrSpatialFilterArchetypeEXT.narchetype(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialFilterArchetypeEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialFilterArchetypeEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialEntityArchetypes#XR_TYPE_SPATIAL_FILTER_ARCHETYPE_EXT TYPE_SPATIAL_FILTER_ARCHETYPE_EXT} value to the {@code type} field. */
        public XrSpatialFilterArchetypeEXT.Buffer type$Default() { return type(EXTSpatialEntityArchetypes.XR_TYPE_SPATIAL_FILTER_ARCHETYPE_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialFilterArchetypeEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialFilterArchetypeEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code archetype} field. */
        public XrSpatialFilterArchetypeEXT.Buffer archetype(@NativeType("XrSpatialArchetypeIdEXT") long value) { XrSpatialFilterArchetypeEXT.narchetype(address(), value); return this; }

    }

}