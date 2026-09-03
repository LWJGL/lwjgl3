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
 * struct XrSpatialImage2DDataEXT {
 *     XrSpatialImageTrackingDatabaseEXT imageTrackingDatabase;
 *     uint32_t referenceImageIndex;
 * }}</pre>
 */
public class XrSpatialImage2DDataEXT extends Struct<XrSpatialImage2DDataEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        IMAGETRACKINGDATABASE,
        REFERENCEIMAGEINDEX;

    static {
        Layout layout = __struct(
            __member(POINTER_SIZE),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        IMAGETRACKINGDATABASE = layout.offsetof(0);
        REFERENCEIMAGEINDEX = layout.offsetof(1);
    }

    protected XrSpatialImage2DDataEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialImage2DDataEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialImage2DDataEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialImage2DDataEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialImage2DDataEXT(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code imageTrackingDatabase} field. */
    @NativeType("XrSpatialImageTrackingDatabaseEXT")
    public long imageTrackingDatabase() { return nimageTrackingDatabase(address()); }
    /** @return the value of the {@code referenceImageIndex} field. */
    @NativeType("uint32_t")
    public int referenceImageIndex() { return nreferenceImageIndex(address()); }

    /** Sets the specified value to the {@code imageTrackingDatabase} field. */
    public XrSpatialImage2DDataEXT imageTrackingDatabase(XrSpatialImageTrackingDatabaseEXT value) { nimageTrackingDatabase(address(), value); return this; }
    /** Sets the specified value to the {@code referenceImageIndex} field. */
    public XrSpatialImage2DDataEXT referenceImageIndex(@NativeType("uint32_t") int value) { nreferenceImageIndex(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialImage2DDataEXT set(
        XrSpatialImageTrackingDatabaseEXT imageTrackingDatabase,
        int referenceImageIndex
    ) {
        imageTrackingDatabase(imageTrackingDatabase);
        referenceImageIndex(referenceImageIndex);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialImage2DDataEXT set(XrSpatialImage2DDataEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialImage2DDataEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialImage2DDataEXT malloc() {
        return new XrSpatialImage2DDataEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialImage2DDataEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialImage2DDataEXT calloc() {
        return new XrSpatialImage2DDataEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialImage2DDataEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialImage2DDataEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialImage2DDataEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialImage2DDataEXT} instance for the specified memory address. */
    public static XrSpatialImage2DDataEXT create(long address) {
        return new XrSpatialImage2DDataEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialImage2DDataEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialImage2DDataEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialImage2DDataEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImage2DDataEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImage2DDataEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImage2DDataEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImage2DDataEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialImage2DDataEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialImage2DDataEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialImage2DDataEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialImage2DDataEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialImage2DDataEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialImage2DDataEXT malloc(MemoryStack stack) {
        return new XrSpatialImage2DDataEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialImage2DDataEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialImage2DDataEXT calloc(MemoryStack stack) {
        return new XrSpatialImage2DDataEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialImage2DDataEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialImage2DDataEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialImage2DDataEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialImage2DDataEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #imageTrackingDatabase}. */
    public static long nimageTrackingDatabase(long struct) { return memGetAddress(struct + XrSpatialImage2DDataEXT.IMAGETRACKINGDATABASE); }
    /** Unsafe version of {@link #referenceImageIndex}. */
    public static int nreferenceImageIndex(long struct) { return memGetInt(struct + XrSpatialImage2DDataEXT.REFERENCEIMAGEINDEX); }

    /** Unsafe version of {@link #imageTrackingDatabase(XrSpatialImageTrackingDatabaseEXT) imageTrackingDatabase}. */
    public static void nimageTrackingDatabase(long struct, XrSpatialImageTrackingDatabaseEXT value) { memPutAddress(struct + XrSpatialImage2DDataEXT.IMAGETRACKINGDATABASE, value.address()); }
    /** Unsafe version of {@link #referenceImageIndex(int) referenceImageIndex}. */
    public static void nreferenceImageIndex(long struct, int value) { memPutInt(struct + XrSpatialImage2DDataEXT.REFERENCEIMAGEINDEX, value); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrSpatialImage2DDataEXT.IMAGETRACKINGDATABASE));
    }

    // -----------------------------------

    /** An array of {@link XrSpatialImage2DDataEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialImage2DDataEXT, Buffer> implements NativeResource {

        private static final XrSpatialImage2DDataEXT ELEMENT_FACTORY = XrSpatialImage2DDataEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialImage2DDataEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialImage2DDataEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialImage2DDataEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code imageTrackingDatabase} field. */
        @NativeType("XrSpatialImageTrackingDatabaseEXT")
        public long imageTrackingDatabase() { return XrSpatialImage2DDataEXT.nimageTrackingDatabase(address()); }
        /** @return the value of the {@code referenceImageIndex} field. */
        @NativeType("uint32_t")
        public int referenceImageIndex() { return XrSpatialImage2DDataEXT.nreferenceImageIndex(address()); }

        /** Sets the specified value to the {@code imageTrackingDatabase} field. */
        public XrSpatialImage2DDataEXT.Buffer imageTrackingDatabase(XrSpatialImageTrackingDatabaseEXT value) { XrSpatialImage2DDataEXT.nimageTrackingDatabase(address(), value); return this; }
        /** Sets the specified value to the {@code referenceImageIndex} field. */
        public XrSpatialImage2DDataEXT.Buffer referenceImageIndex(@NativeType("uint32_t") int value) { XrSpatialImage2DDataEXT.nreferenceImageIndex(address(), value); return this; }

    }

}