/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct nk_panel {
 *     enum nk_panel_type type;
 *     nk_flags flags;
 *     {@link NkRect struct nk_rect} bounds;
 *     nk_uint * offset_x;
 *     nk_uint * offset_y;
 *     float at_x;
 *     float at_y;
 *     float max_x;
 *     float footer_height;
 *     float header_height;
 *     float border;
 *     unsigned int has_scrolling;
 *     {@link NkRect struct nk_rect} clip;
 *     {@link NkMenuState struct nk_menu_state} menu;
 *     {@link NkRowLayout struct nk_row_layout} row;
 *     {@link NkChart struct nk_chart} chart;
 *     {@link NkCommandBuffer struct nk_command_buffer} * buffer;
 *     {@link NkPanel struct nk_panel} * parent;
 * }</code></pre>
 */
@NativeType("struct nk_panel")
public class NkPanel extends Struct<NkPanel> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        FLAGS,
        BOUNDS,
        OFFSET_X,
        OFFSET_Y,
        AT_X,
        AT_Y,
        MAX_X,
        FOOTER_HEIGHT,
        HEADER_HEIGHT,
        BORDER,
        HAS_SCROLLING,
        CLIP,
        MENU,
        ROW,
        CHART,
        BUFFER,
        PARENT;

    static {
        NkRect.createSafe(NULL);
        NkMenuState.createSafe(NULL);
        NkRowLayout.createSafe(NULL);
        NkChart.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(4),
            __member(NkRect.SIZEOF, NkRect.ALIGNOF),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(NkRect.SIZEOF, NkRect.ALIGNOF),
            __member(NkMenuState.SIZEOF, NkMenuState.ALIGNOF),
            __member(NkRowLayout.SIZEOF, NkRowLayout.ALIGNOF),
            __member(NkChart.SIZEOF, NkChart.ALIGNOF),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        FLAGS = layout.offsetof(1);
        BOUNDS = layout.offsetof(2);
        OFFSET_X = layout.offsetof(3);
        OFFSET_Y = layout.offsetof(4);
        AT_X = layout.offsetof(5);
        AT_Y = layout.offsetof(6);
        MAX_X = layout.offsetof(7);
        FOOTER_HEIGHT = layout.offsetof(8);
        HEADER_HEIGHT = layout.offsetof(9);
        BORDER = layout.offsetof(10);
        HAS_SCROLLING = layout.offsetof(11);
        CLIP = layout.offsetof(12);
        MENU = layout.offsetof(13);
        ROW = layout.offsetof(14);
        CHART = layout.offsetof(15);
        BUFFER = layout.offsetof(16);
        PARENT = layout.offsetof(17);
    }

    protected NkPanel(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkPanel create(long address, @Nullable ByteBuffer container) {
        return new NkPanel(address, container);
    }

    /**
     * Creates a {@code NkPanel} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkPanel(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("enum nk_panel_type") int type() { return ntype(address()); }
    /** @return the value of the {@code flags} field. */
    public @NativeType("nk_flags") int flags() { return nflags(address()); }
    /** @return a {@link NkRect} view of the {@code bounds} field. */
    public @NativeType("struct nk_rect") NkRect bounds() { return nbounds(address()); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code offset_x} field. */
    public @NativeType("nk_uint *") IntBuffer offset_x(int capacity) { return noffset_x(address(), capacity); }
    /** @return a {@link IntBuffer} view of the data pointed to by the {@code offset_y} field. */
    public @NativeType("nk_uint *") IntBuffer offset_y(int capacity) { return noffset_y(address(), capacity); }
    /** @return the value of the {@code at_x} field. */
    public float at_x() { return nat_x(address()); }
    /** @return the value of the {@code at_y} field. */
    public float at_y() { return nat_y(address()); }
    /** @return the value of the {@code max_x} field. */
    public float max_x() { return nmax_x(address()); }
    /** @return the value of the {@code footer_height} field. */
    public float footer_height() { return nfooter_height(address()); }
    /** @return the value of the {@code header_height} field. */
    public float header_height() { return nheader_height(address()); }
    /** @return the value of the {@code border} field. */
    public float border() { return nborder(address()); }
    /** @return the value of the {@code has_scrolling} field. */
    public @NativeType("unsigned int") int has_scrolling() { return nhas_scrolling(address()); }
    /** @return a {@link NkRect} view of the {@code clip} field. */
    public @NativeType("struct nk_rect") NkRect clip() { return nclip(address()); }
    /** @return a {@link NkMenuState} view of the {@code menu} field. */
    public @NativeType("struct nk_menu_state") NkMenuState menu() { return nmenu(address()); }
    /** @return a {@link NkRowLayout} view of the {@code row} field. */
    public @NativeType("struct nk_row_layout") NkRowLayout row() { return nrow(address()); }
    /** @return a {@link NkChart} view of the {@code chart} field. */
    public @NativeType("struct nk_chart") NkChart chart() { return nchart(address()); }
    /** @return a {@link NkCommandBuffer} view of the struct pointed to by the {@code buffer} field. */
    public @NativeType("struct nk_command_buffer *") NkCommandBuffer buffer() { return nbuffer(address()); }
    /** @return a {@link NkPanel} view of the struct pointed to by the {@code parent} field. */
    public @NativeType("struct nk_panel *") NkPanel parent() { return nparent(address()); }

    // -----------------------------------

    /** Returns a new {@code NkPanel} instance for the specified memory address. */
    public static NkPanel create(long address) {
        return new NkPanel(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkPanel createSafe(long address) {
        return address == NULL ? null : new NkPanel(address, null);
    }

    /**
     * Create a {@link NkPanel.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkPanel.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkPanel.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + NkPanel.TYPE); }
    /** Unsafe version of {@link #flags() flags}. */
    public static int nflags(long struct) { return memGetInt(struct + NkPanel.FLAGS); }
    /** Unsafe version of {@link #bounds() bounds}. */
    public static NkRect nbounds(long struct) { return NkRect.create(struct + NkPanel.BOUNDS); }
    /** Unsafe version of {@link #offset_x(int) offset_x}. */
    public static IntBuffer noffset_x(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + NkPanel.OFFSET_X), capacity); }
    /** Unsafe version of {@link #offset_y(int) offset_y}. */
    public static IntBuffer noffset_y(long struct, int capacity) { return memIntBuffer(memGetAddress(struct + NkPanel.OFFSET_Y), capacity); }
    /** Unsafe version of {@link #at_x() at_x}. */
    public static float nat_x(long struct) { return memGetFloat(struct + NkPanel.AT_X); }
    /** Unsafe version of {@link #at_y() at_y}. */
    public static float nat_y(long struct) { return memGetFloat(struct + NkPanel.AT_Y); }
    /** Unsafe version of {@link #max_x() max_x}. */
    public static float nmax_x(long struct) { return memGetFloat(struct + NkPanel.MAX_X); }
    /** Unsafe version of {@link #footer_height() footer_height}. */
    public static float nfooter_height(long struct) { return memGetFloat(struct + NkPanel.FOOTER_HEIGHT); }
    /** Unsafe version of {@link #header_height() header_height}. */
    public static float nheader_height(long struct) { return memGetFloat(struct + NkPanel.HEADER_HEIGHT); }
    /** Unsafe version of {@link #border() border}. */
    public static float nborder(long struct) { return memGetFloat(struct + NkPanel.BORDER); }
    /** Unsafe version of {@link #has_scrolling() has_scrolling}. */
    public static int nhas_scrolling(long struct) { return memGetInt(struct + NkPanel.HAS_SCROLLING); }
    /** Unsafe version of {@link #clip() clip}. */
    public static NkRect nclip(long struct) { return NkRect.create(struct + NkPanel.CLIP); }
    /** Unsafe version of {@link #menu() menu}. */
    public static NkMenuState nmenu(long struct) { return NkMenuState.create(struct + NkPanel.MENU); }
    /** Unsafe version of {@link #row() row}. */
    public static NkRowLayout nrow(long struct) { return NkRowLayout.create(struct + NkPanel.ROW); }
    /** Unsafe version of {@link #chart() chart}. */
    public static NkChart nchart(long struct) { return NkChart.create(struct + NkPanel.CHART); }
    /** Unsafe version of {@link #buffer() buffer}. */
    public static NkCommandBuffer nbuffer(long struct) { return NkCommandBuffer.create(memGetAddress(struct + NkPanel.BUFFER)); }
    /** Unsafe version of {@link #parent() parent}. */
    public static NkPanel nparent(long struct) { return NkPanel.create(memGetAddress(struct + NkPanel.PARENT)); }

    // -----------------------------------

    /** An array of {@link NkPanel} structs. */
    public static class Buffer extends StructBuffer<NkPanel, Buffer> {

        private static final NkPanel ELEMENT_FACTORY = NkPanel.create(-1L);

        /**
         * Creates a new {@code NkPanel.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkPanel#SIZEOF}, and its mark will be undefined.</p>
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
        protected NkPanel getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("enum nk_panel_type") int type() { return NkPanel.ntype(address()); }
        /** @return the value of the {@code flags} field. */
        public @NativeType("nk_flags") int flags() { return NkPanel.nflags(address()); }
        /** @return a {@link NkRect} view of the {@code bounds} field. */
        public @NativeType("struct nk_rect") NkRect bounds() { return NkPanel.nbounds(address()); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code offset_x} field. */
        public @NativeType("nk_uint *") IntBuffer offset_x(int capacity) { return NkPanel.noffset_x(address(), capacity); }
        /** @return a {@link IntBuffer} view of the data pointed to by the {@code offset_y} field. */
        public @NativeType("nk_uint *") IntBuffer offset_y(int capacity) { return NkPanel.noffset_y(address(), capacity); }
        /** @return the value of the {@code at_x} field. */
        public float at_x() { return NkPanel.nat_x(address()); }
        /** @return the value of the {@code at_y} field. */
        public float at_y() { return NkPanel.nat_y(address()); }
        /** @return the value of the {@code max_x} field. */
        public float max_x() { return NkPanel.nmax_x(address()); }
        /** @return the value of the {@code footer_height} field. */
        public float footer_height() { return NkPanel.nfooter_height(address()); }
        /** @return the value of the {@code header_height} field. */
        public float header_height() { return NkPanel.nheader_height(address()); }
        /** @return the value of the {@code border} field. */
        public float border() { return NkPanel.nborder(address()); }
        /** @return the value of the {@code has_scrolling} field. */
        public @NativeType("unsigned int") int has_scrolling() { return NkPanel.nhas_scrolling(address()); }
        /** @return a {@link NkRect} view of the {@code clip} field. */
        public @NativeType("struct nk_rect") NkRect clip() { return NkPanel.nclip(address()); }
        /** @return a {@link NkMenuState} view of the {@code menu} field. */
        public @NativeType("struct nk_menu_state") NkMenuState menu() { return NkPanel.nmenu(address()); }
        /** @return a {@link NkRowLayout} view of the {@code row} field. */
        public @NativeType("struct nk_row_layout") NkRowLayout row() { return NkPanel.nrow(address()); }
        /** @return a {@link NkChart} view of the {@code chart} field. */
        public @NativeType("struct nk_chart") NkChart chart() { return NkPanel.nchart(address()); }
        /** @return a {@link NkCommandBuffer} view of the struct pointed to by the {@code buffer} field. */
        public @NativeType("struct nk_command_buffer *") NkCommandBuffer buffer() { return NkPanel.nbuffer(address()); }
        /** @return a {@link NkPanel} view of the struct pointed to by the {@code parent} field. */
        public @NativeType("struct nk_panel *") NkPanel parent() { return NkPanel.nparent(address()); }

    }

}