/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct stbtt_fontinfo {
 *     void * userdata;
 *     unsigned char * data;
 *     int fontstart;
 *     int numGlyphs;
 *     int loca;
 *     int head;
 *     int glyf;
 *     int hhea;
 *     int hmtx;
 *     int vhea;
 *     int vmtx;
 *     int kern;
 *     int gpos;
 *     int svg;
 *     int index_map;
 *     int indexToLocFormat;
 *     {@link STBTTBuf stbtt__buf} cff;
 *     {@link STBTTBuf stbtt__buf} charstrings;
 *     {@link STBTTBuf stbtt__buf} gsubrs;
 *     {@link STBTTBuf stbtt__buf} subrs;
 *     {@link STBTTBuf stbtt__buf} fontdicts;
 *     {@link STBTTBuf stbtt__buf} fdselect;
 * }</code></pre>
 */
@NativeType("struct stbtt_fontinfo")
public class STBTTFontinfo extends Struct<STBTTFontinfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        USERDATA,
        DATA,
        FONTSTART,
        NUMGLYPHS,
        LOCA,
        HEAD,
        GLYF,
        HHEA,
        HMTX,
        VHEA,
        VMTX,
        KERN,
        GPOS,
        SVG,
        INDEX_MAP,
        INDEXTOLOCFORMAT,
        CFF,
        CHARSTRINGS,
        GSUBRS,
        SUBRS,
        FONTDICTS,
        FDSELECT;

    static {
        STBTTBuf.createSafe(NULL);

        var layout = __struct(
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(STBTTBuf.SIZEOF, STBTTBuf.ALIGNOF),
            __member(STBTTBuf.SIZEOF, STBTTBuf.ALIGNOF),
            __member(STBTTBuf.SIZEOF, STBTTBuf.ALIGNOF),
            __member(STBTTBuf.SIZEOF, STBTTBuf.ALIGNOF),
            __member(STBTTBuf.SIZEOF, STBTTBuf.ALIGNOF),
            __member(STBTTBuf.SIZEOF, STBTTBuf.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        USERDATA = layout.offsetof(0);
        DATA = layout.offsetof(1);
        FONTSTART = layout.offsetof(2);
        NUMGLYPHS = layout.offsetof(3);
        LOCA = layout.offsetof(4);
        HEAD = layout.offsetof(5);
        GLYF = layout.offsetof(6);
        HHEA = layout.offsetof(7);
        HMTX = layout.offsetof(8);
        VHEA = layout.offsetof(9);
        VMTX = layout.offsetof(10);
        KERN = layout.offsetof(11);
        GPOS = layout.offsetof(12);
        SVG = layout.offsetof(13);
        INDEX_MAP = layout.offsetof(14);
        INDEXTOLOCFORMAT = layout.offsetof(15);
        CFF = layout.offsetof(16);
        CHARSTRINGS = layout.offsetof(17);
        GSUBRS = layout.offsetof(18);
        SUBRS = layout.offsetof(19);
        FONTDICTS = layout.offsetof(20);
        FDSELECT = layout.offsetof(21);
    }

    protected STBTTFontinfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected STBTTFontinfo create(long address, @Nullable ByteBuffer container) {
        return new STBTTFontinfo(address, container);
    }

    /**
     * Creates a {@code STBTTFontinfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public STBTTFontinfo(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    // -----------------------------------

    /** Returns a new {@code STBTTFontinfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static STBTTFontinfo malloc() {
        return new STBTTFontinfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code STBTTFontinfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static STBTTFontinfo calloc() {
        return new STBTTFontinfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code STBTTFontinfo} instance allocated with {@link BufferUtils}. */
    public static STBTTFontinfo create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new STBTTFontinfo(memAddress(container), container);
    }

    /** Returns a new {@code STBTTFontinfo} instance for the specified memory address. */
    public static STBTTFontinfo create(long address) {
        return new STBTTFontinfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable STBTTFontinfo createSafe(long address) {
        return address == NULL ? null : new STBTTFontinfo(address, null);
    }

    /**
     * Returns a new {@link STBTTFontinfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBTTFontinfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link STBTTFontinfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBTTFontinfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBTTFontinfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static STBTTFontinfo.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link STBTTFontinfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static STBTTFontinfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static STBTTFontinfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code STBTTFontinfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static STBTTFontinfo malloc(MemoryStack stack) {
        return new STBTTFontinfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code STBTTFontinfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static STBTTFontinfo calloc(MemoryStack stack) {
        return new STBTTFontinfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link STBTTFontinfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBTTFontinfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBTTFontinfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBTTFontinfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    static long nuserdata(long struct) { return memGetAddress(struct + STBTTFontinfo.USERDATA); }
    static ByteBuffer ndata(long struct, int capacity) { return memByteBuffer(memGetAddress(struct + STBTTFontinfo.DATA), capacity); }
    static int nfontstart(long struct) { return memGetInt(struct + STBTTFontinfo.FONTSTART); }
    static int nnumGlyphs(long struct) { return memGetInt(struct + STBTTFontinfo.NUMGLYPHS); }
    static int nloca(long struct) { return memGetInt(struct + STBTTFontinfo.LOCA); }
    static int nhead(long struct) { return memGetInt(struct + STBTTFontinfo.HEAD); }
    static int nglyf(long struct) { return memGetInt(struct + STBTTFontinfo.GLYF); }
    static int nhhea(long struct) { return memGetInt(struct + STBTTFontinfo.HHEA); }
    static int nhmtx(long struct) { return memGetInt(struct + STBTTFontinfo.HMTX); }
    static int nvhea(long struct) { return memGetInt(struct + STBTTFontinfo.VHEA); }
    static int nvmtx(long struct) { return memGetInt(struct + STBTTFontinfo.VMTX); }
    static int nkern(long struct) { return memGetInt(struct + STBTTFontinfo.KERN); }
    static int ngpos(long struct) { return memGetInt(struct + STBTTFontinfo.GPOS); }
    static int nsvg(long struct) { return memGetInt(struct + STBTTFontinfo.SVG); }
    static int nindex_map(long struct) { return memGetInt(struct + STBTTFontinfo.INDEX_MAP); }
    static int nindexToLocFormat(long struct) { return memGetInt(struct + STBTTFontinfo.INDEXTOLOCFORMAT); }
    static STBTTBuf ncff(long struct) { return STBTTBuf.create(struct + STBTTFontinfo.CFF); }
    static STBTTBuf ncharstrings(long struct) { return STBTTBuf.create(struct + STBTTFontinfo.CHARSTRINGS); }
    static STBTTBuf ngsubrs(long struct) { return STBTTBuf.create(struct + STBTTFontinfo.GSUBRS); }
    static STBTTBuf nsubrs(long struct) { return STBTTBuf.create(struct + STBTTFontinfo.SUBRS); }
    static STBTTBuf nfontdicts(long struct) { return STBTTBuf.create(struct + STBTTFontinfo.FONTDICTS); }
    static STBTTBuf nfdselect(long struct) { return STBTTBuf.create(struct + STBTTFontinfo.FDSELECT); }

    // -----------------------------------

    /** An array of {@link STBTTFontinfo} structs. */
    public static class Buffer extends StructBuffer<STBTTFontinfo, Buffer> implements NativeResource {

        private static final STBTTFontinfo ELEMENT_FACTORY = STBTTFontinfo.create(-1L);

        /**
         * Creates a new {@code STBTTFontinfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link STBTTFontinfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected STBTTFontinfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

    }

}