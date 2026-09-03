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
 * <pre><code>
 * struct XrSpatialContainerViewsLocateInfoEXT {
 *     XrStructureType type;
 *     void const * next;
 *     XrTime displayTime;
 *     uint32_t viewLocateInfoCount;
 *     {@link XrSpatialContainerViewLocateInfoEXT XrSpatialContainerViewLocateInfoEXT} const * viewLocateInfos;
 * }</code></pre>
 */
public class XrSpatialContainerViewsLocateInfoEXT extends Struct<XrSpatialContainerViewsLocateInfoEXT> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        DISPLAYTIME,
        VIEWLOCATEINFOCOUNT,
        VIEWLOCATEINFOS;

    static {
        Layout layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(8),
            __member(4),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        DISPLAYTIME = layout.offsetof(2);
        VIEWLOCATEINFOCOUNT = layout.offsetof(3);
        VIEWLOCATEINFOS = layout.offsetof(4);
    }

    protected XrSpatialContainerViewsLocateInfoEXT(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrSpatialContainerViewsLocateInfoEXT create(long address, @Nullable ByteBuffer container) {
        return new XrSpatialContainerViewsLocateInfoEXT(address, container);
    }

    /**
     * Creates a {@code XrSpatialContainerViewsLocateInfoEXT} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrSpatialContainerViewsLocateInfoEXT(ByteBuffer container) {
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
    /** @return the value of the {@code displayTime} field. */
    @NativeType("XrTime")
    public long displayTime() { return ndisplayTime(address()); }
    /** @return the value of the {@code viewLocateInfoCount} field. */
    @NativeType("uint32_t")
    public int viewLocateInfoCount() { return nviewLocateInfoCount(address()); }
    /** @return a {@link XrSpatialContainerViewLocateInfoEXT.Buffer} view of the struct array pointed to by the {@code viewLocateInfos} field. */
    @NativeType("XrSpatialContainerViewLocateInfoEXT const *")
    public XrSpatialContainerViewLocateInfoEXT.Buffer viewLocateInfos() { return nviewLocateInfos(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrSpatialContainerViewsLocateInfoEXT type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_VIEWS_LOCATE_INFO_EXT TYPE_SPATIAL_CONTAINER_VIEWS_LOCATE_INFO_EXT} value to the {@code type} field. */
    public XrSpatialContainerViewsLocateInfoEXT type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_VIEWS_LOCATE_INFO_EXT); }
    /** Sets the specified value to the {@code next} field. */
    public XrSpatialContainerViewsLocateInfoEXT next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Sets the specified value to the {@code displayTime} field. */
    public XrSpatialContainerViewsLocateInfoEXT displayTime(@NativeType("XrTime") long value) { ndisplayTime(address(), value); return this; }
    /** Sets the address of the specified {@link XrSpatialContainerViewLocateInfoEXT.Buffer} to the {@code viewLocateInfos} field. */
    public XrSpatialContainerViewsLocateInfoEXT viewLocateInfos(@NativeType("XrSpatialContainerViewLocateInfoEXT const *") XrSpatialContainerViewLocateInfoEXT.Buffer value) { nviewLocateInfos(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrSpatialContainerViewsLocateInfoEXT set(
        int type,
        long next,
        long displayTime,
        XrSpatialContainerViewLocateInfoEXT.Buffer viewLocateInfos
    ) {
        type(type);
        next(next);
        displayTime(displayTime);
        viewLocateInfos(viewLocateInfos);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrSpatialContainerViewsLocateInfoEXT set(XrSpatialContainerViewsLocateInfoEXT src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrSpatialContainerViewsLocateInfoEXT} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerViewsLocateInfoEXT malloc() {
        return new XrSpatialContainerViewsLocateInfoEXT(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerViewsLocateInfoEXT} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrSpatialContainerViewsLocateInfoEXT calloc() {
        return new XrSpatialContainerViewsLocateInfoEXT(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrSpatialContainerViewsLocateInfoEXT} instance allocated with {@link BufferUtils}. */
    public static XrSpatialContainerViewsLocateInfoEXT create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrSpatialContainerViewsLocateInfoEXT(memAddress(container), container);
    }

    /** Returns a new {@code XrSpatialContainerViewsLocateInfoEXT} instance for the specified memory address. */
    public static XrSpatialContainerViewsLocateInfoEXT create(long address) {
        return new XrSpatialContainerViewsLocateInfoEXT(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrSpatialContainerViewsLocateInfoEXT createSafe(long address) {
        return address == NULL ? null : new XrSpatialContainerViewsLocateInfoEXT(address, null);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewsLocateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewsLocateInfoEXT.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewsLocateInfoEXT.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewsLocateInfoEXT.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewsLocateInfoEXT.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewsLocateInfoEXT.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrSpatialContainerViewsLocateInfoEXT.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewsLocateInfoEXT.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrSpatialContainerViewsLocateInfoEXT.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrSpatialContainerViewsLocateInfoEXT} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerViewsLocateInfoEXT malloc(MemoryStack stack) {
        return new XrSpatialContainerViewsLocateInfoEXT(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrSpatialContainerViewsLocateInfoEXT} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrSpatialContainerViewsLocateInfoEXT calloc(MemoryStack stack) {
        return new XrSpatialContainerViewsLocateInfoEXT(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewsLocateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewsLocateInfoEXT.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrSpatialContainerViewsLocateInfoEXT.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrSpatialContainerViewsLocateInfoEXT.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrSpatialContainerViewsLocateInfoEXT.TYPE); }
    /** Unsafe version of {@link #next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrSpatialContainerViewsLocateInfoEXT.NEXT); }
    /** Unsafe version of {@link #displayTime}. */
    public static long ndisplayTime(long struct) { return memGetLong(struct + XrSpatialContainerViewsLocateInfoEXT.DISPLAYTIME); }
    /** Unsafe version of {@link #viewLocateInfoCount}. */
    public static int nviewLocateInfoCount(long struct) { return memGetInt(struct + XrSpatialContainerViewsLocateInfoEXT.VIEWLOCATEINFOCOUNT); }
    /** Unsafe version of {@link #viewLocateInfos}. */
    public static XrSpatialContainerViewLocateInfoEXT.Buffer nviewLocateInfos(long struct) { return XrSpatialContainerViewLocateInfoEXT.create(memGetAddress(struct + XrSpatialContainerViewsLocateInfoEXT.VIEWLOCATEINFOS), nviewLocateInfoCount(struct)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrSpatialContainerViewsLocateInfoEXT.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrSpatialContainerViewsLocateInfoEXT.NEXT, value); }
    /** Unsafe version of {@link #displayTime(long) displayTime}. */
    public static void ndisplayTime(long struct, long value) { memPutLong(struct + XrSpatialContainerViewsLocateInfoEXT.DISPLAYTIME, value); }
    /** Sets the specified value to the {@code viewLocateInfoCount} field of the specified {@code struct}. */
    public static void nviewLocateInfoCount(long struct, int value) { memPutInt(struct + XrSpatialContainerViewsLocateInfoEXT.VIEWLOCATEINFOCOUNT, value); }
    /** Unsafe version of {@link #viewLocateInfos(XrSpatialContainerViewLocateInfoEXT.Buffer) viewLocateInfos}. */
    public static void nviewLocateInfos(long struct, XrSpatialContainerViewLocateInfoEXT.Buffer value) { memPutAddress(struct + XrSpatialContainerViewsLocateInfoEXT.VIEWLOCATEINFOS, value.address()); nviewLocateInfoCount(struct, value.remaining()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        int viewLocateInfoCount = nviewLocateInfoCount(struct);
        long viewLocateInfos = memGetAddress(struct + XrSpatialContainerViewsLocateInfoEXT.VIEWLOCATEINFOS);
        check(viewLocateInfos);
        validate(viewLocateInfos, viewLocateInfoCount, XrSpatialContainerViewLocateInfoEXT.SIZEOF, XrSpatialContainerViewLocateInfoEXT::validate);
    }

    // -----------------------------------

    /** An array of {@link XrSpatialContainerViewsLocateInfoEXT} structs. */
    public static class Buffer extends StructBuffer<XrSpatialContainerViewsLocateInfoEXT, Buffer> implements NativeResource {

        private static final XrSpatialContainerViewsLocateInfoEXT ELEMENT_FACTORY = XrSpatialContainerViewsLocateInfoEXT.create(-1L);

        /**
         * Creates a new {@code XrSpatialContainerViewsLocateInfoEXT.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrSpatialContainerViewsLocateInfoEXT#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrSpatialContainerViewsLocateInfoEXT getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        @NativeType("XrStructureType")
        public int type() { return XrSpatialContainerViewsLocateInfoEXT.ntype(address()); }
        /** @return the value of the {@code next} field. */
        @NativeType("void const *")
        public long next() { return XrSpatialContainerViewsLocateInfoEXT.nnext(address()); }
        /** @return the value of the {@code displayTime} field. */
        @NativeType("XrTime")
        public long displayTime() { return XrSpatialContainerViewsLocateInfoEXT.ndisplayTime(address()); }
        /** @return the value of the {@code viewLocateInfoCount} field. */
        @NativeType("uint32_t")
        public int viewLocateInfoCount() { return XrSpatialContainerViewsLocateInfoEXT.nviewLocateInfoCount(address()); }
        /** @return a {@link XrSpatialContainerViewLocateInfoEXT.Buffer} view of the struct array pointed to by the {@code viewLocateInfos} field. */
        @NativeType("XrSpatialContainerViewLocateInfoEXT const *")
        public XrSpatialContainerViewLocateInfoEXT.Buffer viewLocateInfos() { return XrSpatialContainerViewsLocateInfoEXT.nviewLocateInfos(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrSpatialContainerViewsLocateInfoEXT.Buffer type(@NativeType("XrStructureType") int value) { XrSpatialContainerViewsLocateInfoEXT.ntype(address(), value); return this; }
        /** Sets the {@link EXTSpatialContainerSelfRendering#XR_TYPE_SPATIAL_CONTAINER_VIEWS_LOCATE_INFO_EXT TYPE_SPATIAL_CONTAINER_VIEWS_LOCATE_INFO_EXT} value to the {@code type} field. */
        public XrSpatialContainerViewsLocateInfoEXT.Buffer type$Default() { return type(EXTSpatialContainerSelfRendering.XR_TYPE_SPATIAL_CONTAINER_VIEWS_LOCATE_INFO_EXT); }
        /** Sets the specified value to the {@code next} field. */
        public XrSpatialContainerViewsLocateInfoEXT.Buffer next(@NativeType("void const *") long value) { XrSpatialContainerViewsLocateInfoEXT.nnext(address(), value); return this; }
        /** Sets the specified value to the {@code displayTime} field. */
        public XrSpatialContainerViewsLocateInfoEXT.Buffer displayTime(@NativeType("XrTime") long value) { XrSpatialContainerViewsLocateInfoEXT.ndisplayTime(address(), value); return this; }
        /** Sets the address of the specified {@link XrSpatialContainerViewLocateInfoEXT.Buffer} to the {@code viewLocateInfos} field. */
        public XrSpatialContainerViewsLocateInfoEXT.Buffer viewLocateInfos(@NativeType("XrSpatialContainerViewLocateInfoEXT const *") XrSpatialContainerViewLocateInfoEXT.Buffer value) { XrSpatialContainerViewsLocateInfoEXT.nviewLocateInfos(address(), value); return this; }

    }

}