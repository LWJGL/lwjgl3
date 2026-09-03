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
 * struct XrCreateSpatialImageTrackingDatabaseCompletionEXT {
 *     XrStructureType type;
 *     void * next;
 *     XrResult futureResult;
 *     XrSpatialImageTrackingDatabaseEXT database;
 * }}</pre>
 */
public class XrCreateSpatialImageTrackingDatabaseCompletionEXT extends Struct<XrCreateSpatialImageTrackingDatabaseCompletionEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        FUTURERESULT,
        DATABASE;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        FUTURERESULT = layout.offsetof(2);
        DATABASE = layout.offsetof(3);
    }

    protected XrCreateSpatialImageTrackingDatabaseCompletionEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrCreateSpatialImageTrackingDatabaseCompletionEXT create(long address, @Nullable ByteBuffer container) {
        return new XrCreateSpatialImageTrackingDatabaseCompletionEXT(address, container);
    }

    /**
     * Creates a {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrCreateSpatialImageTrackingDatabaseCompletionEXT(ByteBuffer container) {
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
    /** @return the value of the {@code futureResult} field. */
    @NativeType("XrResult")
    public int futureResult() { return nfutureResult(address()); }
    /** @return the value of the {@code database} field. */
    @NativeType("XrSpatialImageTrackingDatabaseEXT")
    public long database() { return ndatabase(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrCreateSpatialImageTrackingDatabaseCompletionEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_CREATE_SPATIAL_IMAGE_TRACKING_DATABASE_COMPLETION_EXT TYPE_CREATE_SPATIAL_IMAGE_TRACKING_DATABASE_COMPLETION_EXT} value to the {@code type} field. */
    public XrCreateSpatialImageTrackingDatabaseCompletionEXT type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_CREATE_SPATIAL_IMAGE_TRACKING_DATABASE_COMPLETION_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrCreateSpatialImageTrackingDatabaseCompletionEXT next(@NativeType("void *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code futureResult} field. */
    public XrCreateSpatialImageTrackingDatabaseCompletionEXT futureResult(@NativeType("XrResult") int value) { nfutureResult(address(), value); return this; }
    /** Sets the specified value to the {@code database} field. */
    public XrCreateSpatialImageTrackingDatabaseCompletionEXT database(XrSpatialImageTrackingDatabaseEXT value) { ndatabase(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrCreateSpatialImageTrackingDatabaseCompletionEXT set(
        int type,
        long next,
        int futureResult,
        XrSpatialImageTrackingDatabaseEXT database
    ) {
        type(type);
        next(next);
        futureResult(futureResult);
        database(database);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrCreateSpatialImageTrackingDatabaseCompletionEXT set(XrCreateSpatialImageTrackingDatabaseCompletionEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT malloc() {
        return new XrCreateSpatialImageTrackingDatabaseCompletionEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT calloc() {
        return new XrCreateSpatialImageTrackingDatabaseCompletionEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT} instance allocated with {@link BufferUtils}. */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrCreateSpatialImageTrackingDatabaseCompletionEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT} instance for the specified memory address. */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT create(long address) {
        return new XrCreateSpatialImageTrackingDatabaseCompletionEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrCreateSpatialImageTrackingDatabaseCompletionEXT createSafe(long address) {
        return address == NULL ? null : new XrCreateSpatialImageTrackingDatabaseCompletionEXT(address, null);
    }

    /** Downcasts the specified {@code XrFutureCompletionBaseHeaderEXT} instance to {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT}. */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT create(XrFutureCompletionBaseHeaderEXT value) {
        return new XrCreateSpatialImageTrackingDatabaseCompletionEXT(value.address(), __getContainer(value));
    }

    /**
     * Returns a new {@link XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /** Downcasts the specified {@code XrFutureCompletionBaseHeaderEXT.Buffer} instance to {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer}. */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer create(XrFutureCompletionBaseHeaderEXT.Buffer value) {
        return new XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer(value.address(), __getContainer(value), -1, 0, value.remaining(), value.remaining());
    }

    /**
     * Returns a new {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT malloc(MemoryStack stack) {
        return new XrCreateSpatialImageTrackingDatabaseCompletionEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT calloc(MemoryStack stack) {
        return new XrCreateSpatialImageTrackingDatabaseCompletionEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrCreateSpatialImageTrackingDatabaseCompletionEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrCreateSpatialImageTrackingDatabaseCompletionEXT.NEXT); }
    /** Unsafe version of {@link #futureResult}. */
    public static int nfutureResult(long struct) { return memGetInt(struct + XrCreateSpatialImageTrackingDatabaseCompletionEXT.FUTURERESULT); }
    /** Unsafe version of {@link #database}. */
    public static long ndatabase(long struct) { return memGetAddress(struct + XrCreateSpatialImageTrackingDatabaseCompletionEXT.DATABASE); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrCreateSpatialImageTrackingDatabaseCompletionEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrCreateSpatialImageTrackingDatabaseCompletionEXT.NEXT, value); }
    /** Unsafe version of {@link #futureResult(int) futureResult}. */
    public static void nfutureResult(long struct, int value) { memPutInt(struct + XrCreateSpatialImageTrackingDatabaseCompletionEXT.FUTURERESULT, value); }
    /** Unsafe version of {@link #database(XrSpatialImageTrackingDatabaseEXT) database}. */
    public static void ndatabase(long struct, XrSpatialImageTrackingDatabaseEXT value) { memPutAddress(struct + XrCreateSpatialImageTrackingDatabaseCompletionEXT.DATABASE, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + XrCreateSpatialImageTrackingDatabaseCompletionEXT.DATABASE));
    }

    // -----------------------------------

    /** An array of {@link XrCreateSpatialImageTrackingDatabaseCompletionEXT} structs. */
    public static class Buffer extends StructBuffer<XrCreateSpatialImageTrackingDatabaseCompletionEXT, Buffer> implements NativeResource {

        private static final XrCreateSpatialImageTrackingDatabaseCompletionEXT ELEMENT_FACTORY = XrCreateSpatialImageTrackingDatabaseCompletionEXT.create(-1L);

        /**
         * Creates a new {@code XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrCreateSpatialImageTrackingDatabaseCompletionEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrCreateSpatialImageTrackingDatabaseCompletionEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrCreateSpatialImageTrackingDatabaseCompletionEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void *")
        public long next() { return XrCreateSpatialImageTrackingDatabaseCompletionEXT.nnext(address()); }
        /** @return the value of the {@code futureResult} field. */
        @NativeType("XrResult")
        public int futureResult() { return XrCreateSpatialImageTrackingDatabaseCompletionEXT.nfutureResult(address()); }
        /** @return the value of the {@code database} field. */
        @NativeType("XrSpatialImageTrackingDatabaseEXT")
        public long database() { return XrCreateSpatialImageTrackingDatabaseCompletionEXT.ndatabase(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer type(@NativeType("XrStructureType") int value) { XrCreateSpatialImageTrackingDatabaseCompletionEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialImageTracking#XR_TYPE_CREATE_SPATIAL_IMAGE_TRACKING_DATABASE_COMPLETION_EXT TYPE_CREATE_SPATIAL_IMAGE_TRACKING_DATABASE_COMPLETION_EXT} value to the {@code type} field. */
        public XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer type$Default() { return type(EXTSpatialImageTracking.XR_TYPE_CREATE_SPATIAL_IMAGE_TRACKING_DATABASE_COMPLETION_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer next(@NativeType("void *") long value) { XrCreateSpatialImageTrackingDatabaseCompletionEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code futureResult} field. */
        public XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer futureResult(@NativeType("XrResult") int value) { XrCreateSpatialImageTrackingDatabaseCompletionEXT.nfutureResult(address(), value); return this; }
        /** Sets the specified value to the {@code database} field. */
        public XrCreateSpatialImageTrackingDatabaseCompletionEXT.Buffer database(XrSpatialImageTrackingDatabaseEXT value) { XrCreateSpatialImageTrackingDatabaseCompletionEXT.ndatabase(address(), value); return this; }

    }

}