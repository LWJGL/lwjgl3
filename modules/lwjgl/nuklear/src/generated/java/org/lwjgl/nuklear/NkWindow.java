/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.nuklear.Nuklear.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct nk_window {
 *     unsigned int seq;
 *     nk_hash name;
 *     char name_string[NK_WINDOW_MAX_NAME];
 *     nk_flags flags;
 *     {@link NkRect struct nk_rect} bounds;
 *     {@link NkScroll struct nk_scroll} scrollbar;
 *     {@link NkCommandBuffer struct nk_command_buffer} buffer;
 *     {@link NkPanel struct nk_panel} * layout;
 *     float scrollbar_hiding_timer;
 *     {@link NkPropertyState struct nk_property_state} property;
 *     {@link NkPopupState struct nk_popup_state} popup;
 *     {@link NkEditState struct nk_edit_state} edit;
 *     unsigned int scrolled;
 *     nk_bool widgets_disabled;
 *     struct nk_table * tables;
 *     unsigned int table_count;
 *     {@link NkWindow struct nk_window} * next;
 *     {@link NkWindow struct nk_window} * prev;
 *     {@link NkWindow struct nk_window} * parent;
 * }</code></pre>
 */
@NativeType("struct nk_window")
public class NkWindow extends Struct<NkWindow> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        SEQ,
        NAME,
        NAME_STRING,
        FLAGS,
        BOUNDS,
        SCROLLBAR,
        BUFFER,
        LAYOUT,
        SCROLLBAR_HIDING_TIMER,
        PROPERTY,
        POPUP,
        EDIT,
        SCROLLED,
        WIDGETS_DISABLED,
        TABLES,
        TABLE_COUNT,
        NEXT,
        PREV,
        PARENT;

    static {
        NkRect.createSafe(NULL);
        NkScroll.createSafe(NULL);
        NkCommandBuffer.createSafe(NULL);
        NkPropertyState.createSafe(NULL);
        NkPopupState.createSafe(NULL);
        NkEditState.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(4),
            __array(1, NK_WINDOW_MAX_NAME),
            __member(4),
            __member(NkRect.SIZEOF, NkRect.ALIGNOF),
            __member(NkScroll.SIZEOF, NkScroll.ALIGNOF),
            __member(NkCommandBuffer.SIZEOF, NkCommandBuffer.ALIGNOF),
            __member(POINTER_SIZE),
            __member(4),
            __member(NkPropertyState.SIZEOF, NkPropertyState.ALIGNOF),
            __member(NkPopupState.SIZEOF, NkPopupState.ALIGNOF),
            __member(NkEditState.SIZEOF, NkEditState.ALIGNOF),
            __member(4),
            __member(1),
            __member(POINTER_SIZE),
            __member(4),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        SEQ = layout.offsetof(0);
        NAME = layout.offsetof(1);
        NAME_STRING = layout.offsetof(2);
        FLAGS = layout.offsetof(3);
        BOUNDS = layout.offsetof(4);
        SCROLLBAR = layout.offsetof(5);
        BUFFER = layout.offsetof(6);
        LAYOUT = layout.offsetof(7);
        SCROLLBAR_HIDING_TIMER = layout.offsetof(8);
        PROPERTY = layout.offsetof(9);
        POPUP = layout.offsetof(10);
        EDIT = layout.offsetof(11);
        SCROLLED = layout.offsetof(12);
        WIDGETS_DISABLED = layout.offsetof(13);
        TABLES = layout.offsetof(14);
        TABLE_COUNT = layout.offsetof(15);
        NEXT = layout.offsetof(16);
        PREV = layout.offsetof(17);
        PARENT = layout.offsetof(18);
    }

    protected NkWindow(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkWindow create(long address, @Nullable ByteBuffer container) {
        return new NkWindow(address, container);
    }

    /**
     * Creates a {@code NkWindow} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkWindow(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code seq} field. */
    public @NativeType("unsigned int") int seq() { return nseq(address()); }
    /** @return the value of the {@code name} field. */
    public @NativeType("nk_hash") int name() { return nname(address()); }
    /** @return a {@link ByteBuffer} view of the {@code name_string} field. */
    public @NativeType("char[NK_WINDOW_MAX_NAME]") ByteBuffer name_string() { return nname_string(address()); }
    /** @return the null-terminated string stored in the {@code name_string} field. */
    public @NativeType("char[NK_WINDOW_MAX_NAME]") String name_stringString() { return nname_stringString(address()); }
    /** @return the value of the {@code flags} field. */
    public @NativeType("nk_flags") int flags() { return nflags(address()); }
    /** @return a {@link NkRect} view of the {@code bounds} field. */
    public @NativeType("struct nk_rect") NkRect bounds() { return nbounds(address()); }
    /** @return a {@link NkScroll} view of the {@code scrollbar} field. */
    public @NativeType("struct nk_scroll") NkScroll scrollbar() { return nscrollbar(address()); }
    /** @return a {@link NkCommandBuffer} view of the {@code buffer} field. */
    public @NativeType("struct nk_command_buffer") NkCommandBuffer buffer() { return nbuffer(address()); }
    /** @return a {@link NkPanel} view of the struct pointed to by the {@code layout} field. */
    public @NativeType("struct nk_panel *") NkPanel layout() { return nlayout(address()); }
    /** @return the value of the {@code scrollbar_hiding_timer} field. */
    public float scrollbar_hiding_timer() { return nscrollbar_hiding_timer(address()); }
    /** @return a {@link NkPropertyState} view of the {@code property} field. */
    public @NativeType("struct nk_property_state") NkPropertyState property() { return nproperty(address()); }
    /** @return a {@link NkPopupState} view of the {@code popup} field. */
    public @NativeType("struct nk_popup_state") NkPopupState popup() { return npopup(address()); }
    /** @return a {@link NkEditState} view of the {@code edit} field. */
    public @NativeType("struct nk_edit_state") NkEditState edit() { return nedit(address()); }
    /** @return the value of the {@code scrolled} field. */
    public @NativeType("unsigned int") int scrolled() { return nscrolled(address()); }
    /** @return the value of the {@code widgets_disabled} field. */
    public @NativeType("nk_bool") boolean widgets_disabled() { return nwidgets_disabled(address()); }
    /** @return the value of the {@code tables} field. */
    public @NativeType("struct nk_table *") long tables() { return ntables(address()); }
    /** @return the value of the {@code table_count} field. */
    public @NativeType("unsigned int") int table_count() { return ntable_count(address()); }
    /** @return a {@link NkWindow} view of the struct pointed to by the {@code next} field. */
    public @NativeType("struct nk_window *") NkWindow next() { return nnext(address()); }
    /** @return a {@link NkWindow} view of the struct pointed to by the {@code prev} field. */
    public @NativeType("struct nk_window *") NkWindow prev() { return nprev(address()); }
    /** @return a {@link NkWindow} view of the struct pointed to by the {@code parent} field. */
    public @NativeType("struct nk_window *") NkWindow parent() { return nparent(address()); }

    // -----------------------------------

    /** Returns a new {@code NkWindow} instance for the specified memory address. */
    public static NkWindow create(long address) {
        return new NkWindow(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkWindow createSafe(long address) {
        return address == NULL ? null : new NkWindow(address, null);
    }

    /**
     * Create a {@link NkWindow.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkWindow.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkWindow.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #seq() seq}. */
    public static int nseq(long struct) { return memGetInt(struct + NkWindow.SEQ); }
    /** Unsafe version of {@link #name() name}. */
    public static int nname(long struct) { return memGetInt(struct + NkWindow.NAME); }
    /** Unsafe version of {@link #name_string() name_string}. */
    public static ByteBuffer nname_string(long struct) { return memByteBuffer(struct + NkWindow.NAME_STRING, NK_WINDOW_MAX_NAME); }
    /** Unsafe version of {@link #name_stringString() name_stringString}. */
    public static String nname_stringString(long struct) { return memUTF8(struct + NkWindow.NAME_STRING); }
    /** Unsafe version of {@link #flags() flags}. */
    public static int nflags(long struct) { return memGetInt(struct + NkWindow.FLAGS); }
    /** Unsafe version of {@link #bounds() bounds}. */
    public static NkRect nbounds(long struct) { return NkRect.create(struct + NkWindow.BOUNDS); }
    /** Unsafe version of {@link #scrollbar() scrollbar}. */
    public static NkScroll nscrollbar(long struct) { return NkScroll.create(struct + NkWindow.SCROLLBAR); }
    /** Unsafe version of {@link #buffer() buffer}. */
    public static NkCommandBuffer nbuffer(long struct) { return NkCommandBuffer.create(struct + NkWindow.BUFFER); }
    /** Unsafe version of {@link #layout() layout}. */
    public static NkPanel nlayout(long struct) { return NkPanel.create(memGetAddress(struct + NkWindow.LAYOUT)); }
    /** Unsafe version of {@link #scrollbar_hiding_timer() scrollbar_hiding_timer}. */
    public static float nscrollbar_hiding_timer(long struct) { return memGetFloat(struct + NkWindow.SCROLLBAR_HIDING_TIMER); }
    /** Unsafe version of {@link #property() property}. */
    public static NkPropertyState nproperty(long struct) { return NkPropertyState.create(struct + NkWindow.PROPERTY); }
    /** Unsafe version of {@link #popup() popup}. */
    public static NkPopupState npopup(long struct) { return NkPopupState.create(struct + NkWindow.POPUP); }
    /** Unsafe version of {@link #edit() edit}. */
    public static NkEditState nedit(long struct) { return NkEditState.create(struct + NkWindow.EDIT); }
    /** Unsafe version of {@link #scrolled() scrolled}. */
    public static int nscrolled(long struct) { return memGetInt(struct + NkWindow.SCROLLED); }
    /** Unsafe version of {@link #widgets_disabled() widgets_disabled}. */
    public static boolean nwidgets_disabled(long struct) { return memGetByte(struct + NkWindow.WIDGETS_DISABLED) != 0; }
    /** Unsafe version of {@link #tables() tables}. */
    public static long ntables(long struct) { return memGetAddress(struct + NkWindow.TABLES); }
    /** Unsafe version of {@link #table_count() table_count}. */
    public static int ntable_count(long struct) { return memGetInt(struct + NkWindow.TABLE_COUNT); }
    /** Unsafe version of {@link #next() next}. */
    public static NkWindow nnext(long struct) { return NkWindow.create(memGetAddress(struct + NkWindow.NEXT)); }
    /** Unsafe version of {@link #prev() prev}. */
    public static NkWindow nprev(long struct) { return NkWindow.create(memGetAddress(struct + NkWindow.PREV)); }
    /** Unsafe version of {@link #parent() parent}. */
    public static NkWindow nparent(long struct) { return NkWindow.create(memGetAddress(struct + NkWindow.PARENT)); }

    // -----------------------------------

    /** An array of {@link NkWindow} structs. */
    public static class Buffer extends StructBuffer<NkWindow, Buffer> {

        private static final NkWindow ELEMENT_FACTORY = NkWindow.create(-1L);

        /**
         * Creates a new {@code NkWindow.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkWindow#SIZEOF}, and its mark will be undefined.</p>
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
        protected NkWindow getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code seq} field. */
        public @NativeType("unsigned int") int seq() { return NkWindow.nseq(address()); }
        /** @return the value of the {@code name} field. */
        public @NativeType("nk_hash") int name() { return NkWindow.nname(address()); }
        /** @return a {@link ByteBuffer} view of the {@code name_string} field. */
        public @NativeType("char[NK_WINDOW_MAX_NAME]") ByteBuffer name_string() { return NkWindow.nname_string(address()); }
        /** @return the null-terminated string stored in the {@code name_string} field. */
        public @NativeType("char[NK_WINDOW_MAX_NAME]") String name_stringString() { return NkWindow.nname_stringString(address()); }
        /** @return the value of the {@code flags} field. */
        public @NativeType("nk_flags") int flags() { return NkWindow.nflags(address()); }
        /** @return a {@link NkRect} view of the {@code bounds} field. */
        public @NativeType("struct nk_rect") NkRect bounds() { return NkWindow.nbounds(address()); }
        /** @return a {@link NkScroll} view of the {@code scrollbar} field. */
        public @NativeType("struct nk_scroll") NkScroll scrollbar() { return NkWindow.nscrollbar(address()); }
        /** @return a {@link NkCommandBuffer} view of the {@code buffer} field. */
        public @NativeType("struct nk_command_buffer") NkCommandBuffer buffer() { return NkWindow.nbuffer(address()); }
        /** @return a {@link NkPanel} view of the struct pointed to by the {@code layout} field. */
        public @NativeType("struct nk_panel *") NkPanel layout() { return NkWindow.nlayout(address()); }
        /** @return the value of the {@code scrollbar_hiding_timer} field. */
        public float scrollbar_hiding_timer() { return NkWindow.nscrollbar_hiding_timer(address()); }
        /** @return a {@link NkPropertyState} view of the {@code property} field. */
        public @NativeType("struct nk_property_state") NkPropertyState property() { return NkWindow.nproperty(address()); }
        /** @return a {@link NkPopupState} view of the {@code popup} field. */
        public @NativeType("struct nk_popup_state") NkPopupState popup() { return NkWindow.npopup(address()); }
        /** @return a {@link NkEditState} view of the {@code edit} field. */
        public @NativeType("struct nk_edit_state") NkEditState edit() { return NkWindow.nedit(address()); }
        /** @return the value of the {@code scrolled} field. */
        public @NativeType("unsigned int") int scrolled() { return NkWindow.nscrolled(address()); }
        /** @return the value of the {@code widgets_disabled} field. */
        public @NativeType("nk_bool") boolean widgets_disabled() { return NkWindow.nwidgets_disabled(address()); }
        /** @return the value of the {@code tables} field. */
        public @NativeType("struct nk_table *") long tables() { return NkWindow.ntables(address()); }
        /** @return the value of the {@code table_count} field. */
        public @NativeType("unsigned int") int table_count() { return NkWindow.ntable_count(address()); }
        /** @return a {@link NkWindow} view of the struct pointed to by the {@code next} field. */
        public @NativeType("struct nk_window *") NkWindow next() { return NkWindow.nnext(address()); }
        /** @return a {@link NkWindow} view of the struct pointed to by the {@code prev} field. */
        public @NativeType("struct nk_window *") NkWindow prev() { return NkWindow.nprev(address()); }
        /** @return a {@link NkWindow} view of the struct pointed to by the {@code parent} field. */
        public @NativeType("struct nk_window *") NkWindow parent() { return NkWindow.nparent(address()); }

    }

}