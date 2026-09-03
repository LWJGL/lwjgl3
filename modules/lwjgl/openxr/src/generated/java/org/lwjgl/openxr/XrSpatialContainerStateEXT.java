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
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct XrSpatialContainerStateEXT {
 *     XrStructureType type;
 *     void * next;
 *     XrBool32 visible;
 *     XrBool32 interactable;
 *     XrSpatialContainerBoundsModeEXT boundsMode;
 * }}</pre>
 */
public class XrSpatialContainerStateEXT extends Struct<XrSpatialContainerStateEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        VISIBLE,
        INTERACTABLE,
        BOUNDSMODE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        VISIBLE = layout.offsetof(2);
        INTERACTABLE = layout.offsetof(3);
        BOUNDSMODE = layout.offsetof(4);
    }

    protected XrSpatialContainerStateEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerStateEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerStateEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerStateEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerStateEXT(ByteBuffer container) {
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
    /** @return the value of the {@code visible} field. */
    @NativeType("XrBool32")
    public boolean visible() { return nvisible(address()) != 0; }
    /** @return the value of the {@code interactable} field. */
    @NativeType("XrBool32")
    public boolean interactable() { return ninteractable(address()) != 0; }
    /** @return the value of the {@code boundsMode} field. */
    @NativeType("XrSpatialContainerBoundsModeEXT")
    public int boundsMode() { return nboundsMode(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerStateEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_STATE_EXT TYPE_SPATIAL_CONTAINER_STATE_EXT} value to the {@code type} field. */
    public XrSpatialContainerStateEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_STATE_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerStateEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerStateEXT set(
        int type,
        long next
    ) {
        type(type);
        next(next);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerStateEXT set(XrSpatialContainerStateEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerStateEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerStateEXT malloc() {
        return new XrSpatialContainerStateEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerStateEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerStateEXT calloc() {
        return new XrSpatialContainerStateEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerStateEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerStateEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerStateEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerStateEXT} instance for the specified memory address. */
    public static XrSpatialContainerStateEXT create(long address) {
        return new XrSpatialContainerStateEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerStateEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerStateEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerStateEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerStateEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerStateEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerStateEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerStateEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerStateEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerStateEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerStateEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerStateEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerStateEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerStateEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerStateEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerStateEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerStateEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerStateEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerStateEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerStateEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerStateEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerStateEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerStateEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerStateEXT.NEXT); }
    /** Unsafe version of {@link #visible}. */
    public static int nvisible(long struct) { return memGetInt(struct + XrSpatialContainerStateEXT.VISIBLE); }
    /** Unsafe version of {@link #interactable}. */
    public static int ninteractable(long struct) { return memGetInt(struct + XrSpatialContainerStateEXT.INTERACTABLE); }
    /** Unsafe version of {@link #boundsMode}. */
    public static int nboundsMode(long struct) { return memGetInt(struct + XrSpatialContainerStateEXT.BOUNDSMODE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerStateEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerStateEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerStateEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerStateEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerStateEXT ELEMENT_FACTORY = XrSpatialContainerStateEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerStateEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerStateEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerStateEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerStateEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrSpatialContainerStateEXT.nnext(address()); }
        /** @return the value of the {@code visible} field. */
        @NativeType("XrBool32")
        public boolean visible() { return XrSpatialContainerStateEXT.nvisible(address()) != 0; }
        /** @return the value of the {@code interactable} field. */
        @NativeType("XrBool32")
        public boolean interactable() { return XrSpatialContainerStateEXT.ninteractable(address()) != 0; }
        /** @return the value of the {@code boundsMode} field. */
        @NativeType("XrSpatialContainerBoundsModeEXT")
        public int boundsMode() { return XrSpatialContainerStateEXT.nboundsMode(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerStateEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerStateEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_SPATIAL_CONTAINER_STATE_EXT TYPE_SPATIAL_CONTAINER_STATE_EXT} value to the {@code type} field. */
        public XrSpatialContainerStateEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_SPATIAL_CONTAINER_STATE_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerStateEXT.Buffer next(@NativeType("void *") long value) { XrSpatialContainerStateEXT.nnext(address(), value); return this; }

    }

}