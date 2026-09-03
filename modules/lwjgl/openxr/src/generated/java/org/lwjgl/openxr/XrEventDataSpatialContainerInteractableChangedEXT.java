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
 * struct XrEventDataSpatialContainerInteractableChangedEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrSpatialContainerEXT spatialContainer;
 *     XrBool32 interactable;
 * }}</pre>
 */
public class XrEventDataSpatialContainerInteractableChangedEXT extends Struct<XrEventDataSpatialContainerInteractableChangedEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        SPATIALCONTAINER,
        INTERACTABLE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        SPATIALCONTAINER = layout.offsetof(2);
        INTERACTABLE = layout.offsetof(3);
    }

    protected XrEventDataSpatialContainerInteractableChangedEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrEventDataSpatialContainerInteractableChangedEXT create(long address, @Nullable ByteBuffer container) {
        return new XrEventDataSpatialContainerInteractableChangedEXT(address, container);
    }

    /**
     * Creates a {@code XrEventDataSpatialContainerInteractableChangedEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrEventDataSpatialContainerInteractableChangedEXT(ByteBuffer container) {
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
    /** @return the value of the {@code spatialContainer} field. */
    @NativeType("XrSpatialContainerEXT")
    public long spatialContainer() { return nspatialContainer(address()); }
    /** @return the value of the {@code interactable} field. */
    @NativeType("XrBool32")
    public boolean interactable() { return ninteractable(address()) != 0; }

    /** Sets the specified value to the {@code type} field. */
    public XrEventDataSpatialContainerInteractableChangedEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainer#XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_INTERACTABLE_CHANGED_EXT TYPE_EVENT_DATA_SPATIAL_CONTAINER_INTERACTABLE_CHANGED_EXT} value to the {@code type} field. */
    public XrEventDataSpatialContainerInteractableChangedEXT type$Default() { return type(EXTSpatialContainer.XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_INTERACTABLE_CHANGED_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrEventDataSpatialContainerInteractableChangedEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrEventDataSpatialContainerInteractableChangedEXT set(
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
    public XrEventDataSpatialContainerInteractableChangedEXT set(XrEventDataSpatialContainerInteractableChangedEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrEventDataSpatialContainerInteractableChangedEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrEventDataSpatialContainerInteractableChangedEXT malloc() {
        return new XrEventDataSpatialContainerInteractableChangedEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrEventDataSpatialContainerInteractableChangedEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrEventDataSpatialContainerInteractableChangedEXT calloc() {
        return new XrEventDataSpatialContainerInteractableChangedEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrEventDataSpatialContainerInteractableChangedEXT} instance allocated with {@link BufferUtils}. */
    public static XrEventDataSpatialContainerInteractableChangedEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrEventDataSpatialContainerInteractableChangedEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrEventDataSpatialContainerInteractableChangedEXT} instance for the specified memory address. */
    public static XrEventDataSpatialContainerInteractableChangedEXT create(long address) {
        return new XrEventDataSpatialContainerInteractableChangedEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrEventDataSpatialContainerInteractableChangedEXT createSafe(long address) {
        return address == NULL ? null : new XrEventDataSpatialContainerInteractableChangedEXT(address, null);
    }

    /** Downcasts the specified {@code XrEventDataBaseHeader} instance to {@code XrEventDataSpatialContainerInteractableChangedEXT}. */
    public static XrEventDataSpatialContainerInteractableChangedEXT create(XrEventDataBaseHeader value) {
        return new XrEventDataSpatialContainerInteractableChangedEXT(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerInteractableChangedEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerInteractableChangedEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerInteractableChangedEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerInteractableChangedEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerInteractableChangedEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerInteractableChangedEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrEventDataSpatialContainerInteractableChangedEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerInteractableChangedEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrEventDataSpatialContainerInteractableChangedEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrEventDataBaseHeader.Buffer} instance to {@code XrEventDataSpatialContainerInteractableChangedEXT.Buffer}. */
    public static XrEventDataSpatialContainerInteractableChangedEXT.Buffer create(XrEventDataBaseHeader.Buffer value) {
        return new XrEventDataSpatialContainerInteractableChangedEXT.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrEventDataSpatialContainerInteractableChangedEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEventDataSpatialContainerInteractableChangedEXT malloc(MemoryStack stack) {
        return new XrEventDataSpatialContainerInteractableChangedEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrEventDataSpatialContainerInteractableChangedEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrEventDataSpatialContainerInteractableChangedEXT calloc(MemoryStack stack) {
        return new XrEventDataSpatialContainerInteractableChangedEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerInteractableChangedEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerInteractableChangedEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrEventDataSpatialContainerInteractableChangedEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrEventDataSpatialContainerInteractableChangedEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrEventDataSpatialContainerInteractableChangedEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrEventDataSpatialContainerInteractableChangedEXT.NEXT); }
    /** Unsafe version of {@link #spatialContainer}. */
    public static long nspatialContainer(long struct) { return memGetAddress(struct + XrEventDataSpatialContainerInteractableChangedEXT.SPATIALCONTAINER); }
    /** Unsafe version of {@link #interactable}. */
    public static int ninteractable(long struct) { return memGetInt(struct + XrEventDataSpatialContainerInteractableChangedEXT.INTERACTABLE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrEventDataSpatialContainerInteractableChangedEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrEventDataSpatialContainerInteractableChangedEXT.NEXT, value); }

    // -----------------------------------

    /** An array of {@link XrEventDataSpatialContainerInteractableChangedEXT} structs. */
    public static class Buffer extends StructBuffer<XrEventDataSpatialContainerInteractableChangedEXT, Buffer> implements NativeResource {

        private static final XrEventDataSpatialContainerInteractableChangedEXT ELEMENT_FACTORY = XrEventDataSpatialContainerInteractableChangedEXT.create(-1L);

        /**
         * Creates a new {@code XrEventDataSpatialContainerInteractableChangedEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrEventDataSpatialContainerInteractableChangedEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrEventDataSpatialContainerInteractableChangedEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrEventDataSpatialContainerInteractableChangedEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrEventDataSpatialContainerInteractableChangedEXT.nnext(address()); }
        /** @return the value of the {@code spatialContainer} field. */
        @NativeType("XrSpatialContainerEXT")
        public long spatialContainer() { return XrEventDataSpatialContainerInteractableChangedEXT.nspatialContainer(address()); }
        /** @return the value of the {@code interactable} field. */
        @NativeType("XrBool32")
        public boolean interactable() { return XrEventDataSpatialContainerInteractableChangedEXT.ninteractable(address()) != 0; }

        /** Sets the specified value to the {@code type} field. */
        public XrEventDataSpatialContainerInteractableChangedEXT.Buffer type(@NativeType("XrStructureType") int value) { XrEventDataSpatialContainerInteractableChangedEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainer#XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_INTERACTABLE_CHANGED_EXT TYPE_EVENT_DATA_SPATIAL_CONTAINER_INTERACTABLE_CHANGED_EXT} value to the {@code type} field. */
        public XrEventDataSpatialContainerInteractableChangedEXT.Buffer type$Default() { return type(EXTSpatialContainer.XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_INTERACTABLE_CHANGED_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrEventDataSpatialContainerInteractableChangedEXT.Buffer next(@NativeType("void const *") long value) { XrEventDataSpatialContainerInteractableChangedEXT.nnext(address(), value); return this; }

    }

}