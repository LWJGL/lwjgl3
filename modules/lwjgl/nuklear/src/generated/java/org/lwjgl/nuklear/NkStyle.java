/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.nuklear.Nuklear.NK_CURSOR_COUNT;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct nk_style {
 *     {@link NkUserFont struct nk_user_font} * font;
 *     {@link NkCursor struct nk_cursor} * cursors[NK_CURSOR_COUNT];
 *     {@link NkCursor struct nk_cursor} * cursor_active;
 *     {@link NkCursor struct nk_cursor} * cursor_last;
 *     int cursor_visible;
 *     {@link NkStyleText struct nk_style_text} text;
 *     {@link NkStyleLink struct nk_style_link} link;
 *     {@link NkStyleButton struct nk_style_button} button;
 *     {@link NkStyleButton struct nk_style_button} contextual_button;
 *     {@link NkStyleButton struct nk_style_button} menu_button;
 *     {@link NkStyleToggle struct nk_style_toggle} option;
 *     {@link NkStyleToggle struct nk_style_toggle} checkbox;
 *     {@link NkStyleSelectable struct nk_style_selectable} selectable;
 *     {@link NkStyleSlider struct nk_style_slider} slider;
 *     {@link NkStyleKnob struct nk_style_knob} knob;
 *     {@link NkStyleProgress struct nk_style_progress} progress;
 *     {@link NkStyleProperty struct nk_style_property} property;
 *     {@link NkStyleEdit struct nk_style_edit} edit;
 *     {@link NkStyleChart struct nk_style_chart} chart;
 *     {@link NkStyleScrollbar struct nk_style_scrollbar} scrollh;
 *     {@link NkStyleScrollbar struct nk_style_scrollbar} scrollv;
 *     {@link NkStyleTab struct nk_style_tab} tab;
 *     {@link NkStyleCombo struct nk_style_combo} combo;
 *     {@link NkStyleWindow struct nk_style_window} window;
 * }</code></pre>
 */
@NativeType("struct nk_style")
public class NkStyle extends Struct<NkStyle> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        FONT,
        CURSORS,
        CURSOR_ACTIVE,
        CURSOR_LAST,
        CURSOR_VISIBLE,
        TEXT,
        LINK,
        BUTTON,
        CONTEXTUAL_BUTTON,
        MENU_BUTTON,
        OPTION,
        CHECKBOX,
        SELECTABLE,
        SLIDER,
        KNOB,
        PROGRESS,
        PROPERTY,
        EDIT,
        CHART,
        SCROLLH,
        SCROLLV,
        TAB,
        COMBO,
        WINDOW;

    static {
        NkStyleText.createSafe(NULL);
        NkStyleLink.createSafe(NULL);
        NkStyleButton.createSafe(NULL);
        NkStyleToggle.createSafe(NULL);
        NkStyleSelectable.createSafe(NULL);
        NkStyleSlider.createSafe(NULL);
        NkStyleKnob.createSafe(NULL);
        NkStyleProgress.createSafe(NULL);
        NkStyleProperty.createSafe(NULL);
        NkStyleEdit.createSafe(NULL);
        NkStyleChart.createSafe(NULL);
        NkStyleScrollbar.createSafe(NULL);
        NkStyleTab.createSafe(NULL);
        NkStyleCombo.createSafe(NULL);
        NkStyleWindow.createSafe(NULL);

        var layout = __struct(
            __member(POINTER_SIZE),
            __array(POINTER_SIZE, NK_CURSOR_COUNT),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(4),
            __member(NkStyleText.SIZEOF, NkStyleText.ALIGNOF),
            __member(NkStyleLink.SIZEOF, NkStyleLink.ALIGNOF),
            __member(NkStyleButton.SIZEOF, NkStyleButton.ALIGNOF),
            __member(NkStyleButton.SIZEOF, NkStyleButton.ALIGNOF),
            __member(NkStyleButton.SIZEOF, NkStyleButton.ALIGNOF),
            __member(NkStyleToggle.SIZEOF, NkStyleToggle.ALIGNOF),
            __member(NkStyleToggle.SIZEOF, NkStyleToggle.ALIGNOF),
            __member(NkStyleSelectable.SIZEOF, NkStyleSelectable.ALIGNOF),
            __member(NkStyleSlider.SIZEOF, NkStyleSlider.ALIGNOF),
            __member(NkStyleKnob.SIZEOF, NkStyleKnob.ALIGNOF),
            __member(NkStyleProgress.SIZEOF, NkStyleProgress.ALIGNOF),
            __member(NkStyleProperty.SIZEOF, NkStyleProperty.ALIGNOF),
            __member(NkStyleEdit.SIZEOF, NkStyleEdit.ALIGNOF),
            __member(NkStyleChart.SIZEOF, NkStyleChart.ALIGNOF),
            __member(NkStyleScrollbar.SIZEOF, NkStyleScrollbar.ALIGNOF),
            __member(NkStyleScrollbar.SIZEOF, NkStyleScrollbar.ALIGNOF),
            __member(NkStyleTab.SIZEOF, NkStyleTab.ALIGNOF),
            __member(NkStyleCombo.SIZEOF, NkStyleCombo.ALIGNOF),
            __member(NkStyleWindow.SIZEOF, NkStyleWindow.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        FONT = layout.offsetof(0);
        CURSORS = layout.offsetof(1);
        CURSOR_ACTIVE = layout.offsetof(2);
        CURSOR_LAST = layout.offsetof(3);
        CURSOR_VISIBLE = layout.offsetof(4);
        TEXT = layout.offsetof(5);
        LINK = layout.offsetof(6);
        BUTTON = layout.offsetof(7);
        CONTEXTUAL_BUTTON = layout.offsetof(8);
        MENU_BUTTON = layout.offsetof(9);
        OPTION = layout.offsetof(10);
        CHECKBOX = layout.offsetof(11);
        SELECTABLE = layout.offsetof(12);
        SLIDER = layout.offsetof(13);
        KNOB = layout.offsetof(14);
        PROGRESS = layout.offsetof(15);
        PROPERTY = layout.offsetof(16);
        EDIT = layout.offsetof(17);
        CHART = layout.offsetof(18);
        SCROLLH = layout.offsetof(19);
        SCROLLV = layout.offsetof(20);
        TAB = layout.offsetof(21);
        COMBO = layout.offsetof(22);
        WINDOW = layout.offsetof(23);
    }

    protected NkStyle(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkStyle create(long address, @Nullable ByteBuffer container) {
        return new NkStyle(address, container);
    }

    /**
     * Creates a {@code NkStyle} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkStyle(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link NkUserFont} view of the struct pointed to by the {@code font} field. */
    public @Nullable @NativeType("struct nk_user_font *") NkUserFont font() { return nfont(address()); }
    /** @return a {@link PointerBuffer} view of the {@code cursors} field. */
    public @NativeType("struct nk_cursor *[NK_CURSOR_COUNT]") PointerBuffer cursors() { return ncursors(address()); }
    /** @return a {@link NkCursor} view of the pointer at the specified index of the {@code cursors} field. */
    public @Nullable @NativeType("struct nk_cursor *") NkCursor cursors(int index) { return ncursors(address(), index); }
    /** @return a {@link NkCursor} view of the struct pointed to by the {@code cursor_active} field. */
    public @Nullable @NativeType("struct nk_cursor *") NkCursor cursor_active() { return ncursor_active(address()); }
    /** @return a {@link NkCursor} view of the struct pointed to by the {@code cursor_last} field. */
    public @Nullable @NativeType("struct nk_cursor *") NkCursor cursor_last() { return ncursor_last(address()); }
    /** @return the value of the {@code cursor_visible} field. */
    public @NativeType("int") boolean cursor_visible() { return ncursor_visible(address()) != 0; }
    /** @return a {@link NkStyleText} view of the {@code text} field. */
    public @NativeType("struct nk_style_text") NkStyleText text() { return ntext(address()); }
    /** @return a {@link NkStyleLink} view of the {@code link} field. */
    public @NativeType("struct nk_style_link") NkStyleLink link() { return nlink(address()); }
    /** @return a {@link NkStyleButton} view of the {@code button} field. */
    public @NativeType("struct nk_style_button") NkStyleButton button() { return nbutton(address()); }
    /** @return a {@link NkStyleButton} view of the {@code contextual_button} field. */
    public @NativeType("struct nk_style_button") NkStyleButton contextual_button() { return ncontextual_button(address()); }
    /** @return a {@link NkStyleButton} view of the {@code menu_button} field. */
    public @NativeType("struct nk_style_button") NkStyleButton menu_button() { return nmenu_button(address()); }
    /** @return a {@link NkStyleToggle} view of the {@code option} field. */
    public @NativeType("struct nk_style_toggle") NkStyleToggle option() { return noption(address()); }
    /** @return a {@link NkStyleToggle} view of the {@code checkbox} field. */
    public @NativeType("struct nk_style_toggle") NkStyleToggle checkbox() { return ncheckbox(address()); }
    /** @return a {@link NkStyleSelectable} view of the {@code selectable} field. */
    public @NativeType("struct nk_style_selectable") NkStyleSelectable selectable() { return nselectable(address()); }
    /** @return a {@link NkStyleSlider} view of the {@code slider} field. */
    public @NativeType("struct nk_style_slider") NkStyleSlider slider() { return nslider(address()); }
    /** @return a {@link NkStyleKnob} view of the {@code knob} field. */
    public @NativeType("struct nk_style_knob") NkStyleKnob knob() { return nknob(address()); }
    /** @return a {@link NkStyleProgress} view of the {@code progress} field. */
    public @NativeType("struct nk_style_progress") NkStyleProgress progress() { return nprogress(address()); }
    /** @return a {@link NkStyleProperty} view of the {@code property} field. */
    public @NativeType("struct nk_style_property") NkStyleProperty property() { return nproperty(address()); }
    /** @return a {@link NkStyleEdit} view of the {@code edit} field. */
    public @NativeType("struct nk_style_edit") NkStyleEdit edit() { return nedit(address()); }
    /** @return a {@link NkStyleChart} view of the {@code chart} field. */
    public @NativeType("struct nk_style_chart") NkStyleChart chart() { return nchart(address()); }
    /** @return a {@link NkStyleScrollbar} view of the {@code scrollh} field. */
    public @NativeType("struct nk_style_scrollbar") NkStyleScrollbar scrollh() { return nscrollh(address()); }
    /** @return a {@link NkStyleScrollbar} view of the {@code scrollv} field. */
    public @NativeType("struct nk_style_scrollbar") NkStyleScrollbar scrollv() { return nscrollv(address()); }
    /** @return a {@link NkStyleTab} view of the {@code tab} field. */
    public @NativeType("struct nk_style_tab") NkStyleTab tab() { return ntab(address()); }
    /** @return a {@link NkStyleCombo} view of the {@code combo} field. */
    public @NativeType("struct nk_style_combo") NkStyleCombo combo() { return ncombo(address()); }
    /** @return a {@link NkStyleWindow} view of the {@code window} field. */
    public @NativeType("struct nk_style_window") NkStyleWindow window() { return nwindow(address()); }

    /** Sets the address of the specified {@link NkUserFont} to the {@code font} field. */
    public NkStyle font(@Nullable @NativeType("struct nk_user_font *") NkUserFont value) { nfont(address(), value); return this; }
    /** Copies the specified {@link PointerBuffer} to the {@code cursors} field. */
    public NkStyle cursors(@NativeType("struct nk_cursor *[NK_CURSOR_COUNT]") PointerBuffer value) { ncursors(address(), value); return this; }
    /** Copies the address of the specified {@link NkCursor} at the specified index of the {@code cursors} field. */
    public NkStyle cursors(int index, @Nullable @NativeType("struct nk_cursor *") NkCursor value) { ncursors(address(), index, value); return this; }
    /** Passes the element at {@code index} of the {@code cursors} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle cursors(int index, java.util.function.Consumer<@Nullable NkCursor> consumer) { consumer.accept(cursors(index)); return this; }
    /** Sets the address of the specified {@link NkCursor} to the {@code cursor_active} field. */
    public NkStyle cursor_active(@Nullable @NativeType("struct nk_cursor *") NkCursor value) { ncursor_active(address(), value); return this; }
    /** Sets the address of the specified {@link NkCursor} to the {@code cursor_last} field. */
    public NkStyle cursor_last(@Nullable @NativeType("struct nk_cursor *") NkCursor value) { ncursor_last(address(), value); return this; }
    /** Sets the specified value to the {@code cursor_visible} field. */
    public NkStyle cursor_visible(@NativeType("int") boolean value) { ncursor_visible(address(), value ? 1 : 0); return this; }
    /** Copies the specified {@link NkStyleText} to the {@code text} field. */
    public NkStyle text(@NativeType("struct nk_style_text") NkStyleText value) { ntext(address(), value); return this; }
    /** Passes the {@code text} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle text(java.util.function.Consumer<NkStyleText> consumer) { consumer.accept(text()); return this; }
    /** Copies the specified {@link NkStyleLink} to the {@code link} field. */
    public NkStyle link(@NativeType("struct nk_style_link") NkStyleLink value) { nlink(address(), value); return this; }
    /** Passes the {@code link} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle link(java.util.function.Consumer<NkStyleLink> consumer) { consumer.accept(link()); return this; }
    /** Copies the specified {@link NkStyleButton} to the {@code button} field. */
    public NkStyle button(@NativeType("struct nk_style_button") NkStyleButton value) { nbutton(address(), value); return this; }
    /** Passes the {@code button} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle button(java.util.function.Consumer<NkStyleButton> consumer) { consumer.accept(button()); return this; }
    /** Copies the specified {@link NkStyleButton} to the {@code contextual_button} field. */
    public NkStyle contextual_button(@NativeType("struct nk_style_button") NkStyleButton value) { ncontextual_button(address(), value); return this; }
    /** Passes the {@code contextual_button} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle contextual_button(java.util.function.Consumer<NkStyleButton> consumer) { consumer.accept(contextual_button()); return this; }
    /** Copies the specified {@link NkStyleButton} to the {@code menu_button} field. */
    public NkStyle menu_button(@NativeType("struct nk_style_button") NkStyleButton value) { nmenu_button(address(), value); return this; }
    /** Passes the {@code menu_button} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle menu_button(java.util.function.Consumer<NkStyleButton> consumer) { consumer.accept(menu_button()); return this; }
    /** Copies the specified {@link NkStyleToggle} to the {@code option} field. */
    public NkStyle option(@NativeType("struct nk_style_toggle") NkStyleToggle value) { noption(address(), value); return this; }
    /** Passes the {@code option} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle option(java.util.function.Consumer<NkStyleToggle> consumer) { consumer.accept(option()); return this; }
    /** Copies the specified {@link NkStyleToggle} to the {@code checkbox} field. */
    public NkStyle checkbox(@NativeType("struct nk_style_toggle") NkStyleToggle value) { ncheckbox(address(), value); return this; }
    /** Passes the {@code checkbox} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle checkbox(java.util.function.Consumer<NkStyleToggle> consumer) { consumer.accept(checkbox()); return this; }
    /** Copies the specified {@link NkStyleSelectable} to the {@code selectable} field. */
    public NkStyle selectable(@NativeType("struct nk_style_selectable") NkStyleSelectable value) { nselectable(address(), value); return this; }
    /** Passes the {@code selectable} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle selectable(java.util.function.Consumer<NkStyleSelectable> consumer) { consumer.accept(selectable()); return this; }
    /** Copies the specified {@link NkStyleSlider} to the {@code slider} field. */
    public NkStyle slider(@NativeType("struct nk_style_slider") NkStyleSlider value) { nslider(address(), value); return this; }
    /** Passes the {@code slider} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle slider(java.util.function.Consumer<NkStyleSlider> consumer) { consumer.accept(slider()); return this; }
    /** Copies the specified {@link NkStyleKnob} to the {@code knob} field. */
    public NkStyle knob(@NativeType("struct nk_style_knob") NkStyleKnob value) { nknob(address(), value); return this; }
    /** Passes the {@code knob} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle knob(java.util.function.Consumer<NkStyleKnob> consumer) { consumer.accept(knob()); return this; }
    /** Copies the specified {@link NkStyleProgress} to the {@code progress} field. */
    public NkStyle progress(@NativeType("struct nk_style_progress") NkStyleProgress value) { nprogress(address(), value); return this; }
    /** Passes the {@code progress} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle progress(java.util.function.Consumer<NkStyleProgress> consumer) { consumer.accept(progress()); return this; }
    /** Copies the specified {@link NkStyleProperty} to the {@code property} field. */
    public NkStyle property(@NativeType("struct nk_style_property") NkStyleProperty value) { nproperty(address(), value); return this; }
    /** Passes the {@code property} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle property(java.util.function.Consumer<NkStyleProperty> consumer) { consumer.accept(property()); return this; }
    /** Copies the specified {@link NkStyleEdit} to the {@code edit} field. */
    public NkStyle edit(@NativeType("struct nk_style_edit") NkStyleEdit value) { nedit(address(), value); return this; }
    /** Passes the {@code edit} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle edit(java.util.function.Consumer<NkStyleEdit> consumer) { consumer.accept(edit()); return this; }
    /** Copies the specified {@link NkStyleChart} to the {@code chart} field. */
    public NkStyle chart(@NativeType("struct nk_style_chart") NkStyleChart value) { nchart(address(), value); return this; }
    /** Passes the {@code chart} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle chart(java.util.function.Consumer<NkStyleChart> consumer) { consumer.accept(chart()); return this; }
    /** Copies the specified {@link NkStyleScrollbar} to the {@code scrollh} field. */
    public NkStyle scrollh(@NativeType("struct nk_style_scrollbar") NkStyleScrollbar value) { nscrollh(address(), value); return this; }
    /** Passes the {@code scrollh} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle scrollh(java.util.function.Consumer<NkStyleScrollbar> consumer) { consumer.accept(scrollh()); return this; }
    /** Copies the specified {@link NkStyleScrollbar} to the {@code scrollv} field. */
    public NkStyle scrollv(@NativeType("struct nk_style_scrollbar") NkStyleScrollbar value) { nscrollv(address(), value); return this; }
    /** Passes the {@code scrollv} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle scrollv(java.util.function.Consumer<NkStyleScrollbar> consumer) { consumer.accept(scrollv()); return this; }
    /** Copies the specified {@link NkStyleTab} to the {@code tab} field. */
    public NkStyle tab(@NativeType("struct nk_style_tab") NkStyleTab value) { ntab(address(), value); return this; }
    /** Passes the {@code tab} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle tab(java.util.function.Consumer<NkStyleTab> consumer) { consumer.accept(tab()); return this; }
    /** Copies the specified {@link NkStyleCombo} to the {@code combo} field. */
    public NkStyle combo(@NativeType("struct nk_style_combo") NkStyleCombo value) { ncombo(address(), value); return this; }
    /** Passes the {@code combo} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle combo(java.util.function.Consumer<NkStyleCombo> consumer) { consumer.accept(combo()); return this; }
    /** Copies the specified {@link NkStyleWindow} to the {@code window} field. */
    public NkStyle window(@NativeType("struct nk_style_window") NkStyleWindow value) { nwindow(address(), value); return this; }
    /** Passes the {@code window} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyle window(java.util.function.Consumer<NkStyleWindow> consumer) { consumer.accept(window()); return this; }

    /** Initializes this struct with the specified values. */
    public NkStyle set(
        @Nullable NkUserFont font,
        PointerBuffer cursors,
        @Nullable NkCursor cursor_active,
        @Nullable NkCursor cursor_last,
        boolean cursor_visible,
        NkStyleText text,
        NkStyleLink link,
        NkStyleButton button,
        NkStyleButton contextual_button,
        NkStyleButton menu_button,
        NkStyleToggle option,
        NkStyleToggle checkbox,
        NkStyleSelectable selectable,
        NkStyleSlider slider,
        NkStyleKnob knob,
        NkStyleProgress progress,
        NkStyleProperty property,
        NkStyleEdit edit,
        NkStyleChart chart,
        NkStyleScrollbar scrollh,
        NkStyleScrollbar scrollv,
        NkStyleTab tab,
        NkStyleCombo combo,
        NkStyleWindow window
    ) {
        font(font);
        cursors(cursors);
        cursor_active(cursor_active);
        cursor_last(cursor_last);
        cursor_visible(cursor_visible);
        text(text);
        link(link);
        button(button);
        contextual_button(contextual_button);
        menu_button(menu_button);
        option(option);
        checkbox(checkbox);
        selectable(selectable);
        slider(slider);
        knob(knob);
        progress(progress);
        property(property);
        edit(edit);
        chart(chart);
        scrollh(scrollh);
        scrollv(scrollv);
        tab(tab);
        combo(combo);
        window(window);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public NkStyle set(NkStyle src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code NkStyle} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static NkStyle malloc() {
        return new NkStyle(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code NkStyle} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static NkStyle calloc() {
        return new NkStyle(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code NkStyle} instance allocated with {@link BufferUtils}. */
    public static NkStyle create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new NkStyle(memAddress(container), container);
    }

    /** Returns a new {@code NkStyle} instance for the specified memory address. */
    public static NkStyle create(long address) {
        return new NkStyle(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkStyle createSafe(long address) {
        return address == NULL ? null : new NkStyle(address, null);
    }

    /**
     * Returns a new {@link NkStyle.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NkStyle.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link NkStyle.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NkStyle.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NkStyle.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static NkStyle.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link NkStyle.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkStyle.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkStyle.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code NkStyle} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static NkStyle malloc(MemoryStack stack) {
        return new NkStyle(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code NkStyle} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static NkStyle calloc(MemoryStack stack) {
        return new NkStyle(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link NkStyle.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NkStyle.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NkStyle.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NkStyle.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #font() font}. */
    public static @Nullable NkUserFont nfont(long struct) { return NkUserFont.createSafe(memGetAddress(struct + NkStyle.FONT)); }
    /** Unsafe version of {@link #cursors() cursors}. */
    public static PointerBuffer ncursors(long struct) { return memPointerBuffer(struct + NkStyle.CURSORS, NK_CURSOR_COUNT); }
    /** Unsafe version of {@link #cursors(int) cursors}. */
    public static @Nullable NkCursor ncursors(long struct, int index) { return NkCursor.createSafe(memGetAddress(struct + NkStyle.CURSORS + check(index, NK_CURSOR_COUNT) * POINTER_SIZE)); }
    /** Unsafe version of {@link #cursor_active() cursor_active}. */
    public static @Nullable NkCursor ncursor_active(long struct) { return NkCursor.createSafe(memGetAddress(struct + NkStyle.CURSOR_ACTIVE)); }
    /** Unsafe version of {@link #cursor_last() cursor_last}. */
    public static @Nullable NkCursor ncursor_last(long struct) { return NkCursor.createSafe(memGetAddress(struct + NkStyle.CURSOR_LAST)); }
    /** Unsafe version of {@link #cursor_visible() cursor_visible}. */
    public static int ncursor_visible(long struct) { return memGetInt(struct + NkStyle.CURSOR_VISIBLE); }
    /** Unsafe version of {@link #text() text}. */
    public static NkStyleText ntext(long struct) { return NkStyleText.create(struct + NkStyle.TEXT); }
    /** Unsafe version of {@link #link() link}. */
    public static NkStyleLink nlink(long struct) { return NkStyleLink.create(struct + NkStyle.LINK); }
    /** Unsafe version of {@link #button() button}. */
    public static NkStyleButton nbutton(long struct) { return NkStyleButton.create(struct + NkStyle.BUTTON); }
    /** Unsafe version of {@link #contextual_button() contextual_button}. */
    public static NkStyleButton ncontextual_button(long struct) { return NkStyleButton.create(struct + NkStyle.CONTEXTUAL_BUTTON); }
    /** Unsafe version of {@link #menu_button() menu_button}. */
    public static NkStyleButton nmenu_button(long struct) { return NkStyleButton.create(struct + NkStyle.MENU_BUTTON); }
    /** Unsafe version of {@link #option() option}. */
    public static NkStyleToggle noption(long struct) { return NkStyleToggle.create(struct + NkStyle.OPTION); }
    /** Unsafe version of {@link #checkbox() checkbox}. */
    public static NkStyleToggle ncheckbox(long struct) { return NkStyleToggle.create(struct + NkStyle.CHECKBOX); }
    /** Unsafe version of {@link #selectable() selectable}. */
    public static NkStyleSelectable nselectable(long struct) { return NkStyleSelectable.create(struct + NkStyle.SELECTABLE); }
    /** Unsafe version of {@link #slider() slider}. */
    public static NkStyleSlider nslider(long struct) { return NkStyleSlider.create(struct + NkStyle.SLIDER); }
    /** Unsafe version of {@link #knob() knob}. */
    public static NkStyleKnob nknob(long struct) { return NkStyleKnob.create(struct + NkStyle.KNOB); }
    /** Unsafe version of {@link #progress() progress}. */
    public static NkStyleProgress nprogress(long struct) { return NkStyleProgress.create(struct + NkStyle.PROGRESS); }
    /** Unsafe version of {@link #property() property}. */
    public static NkStyleProperty nproperty(long struct) { return NkStyleProperty.create(struct + NkStyle.PROPERTY); }
    /** Unsafe version of {@link #edit() edit}. */
    public static NkStyleEdit nedit(long struct) { return NkStyleEdit.create(struct + NkStyle.EDIT); }
    /** Unsafe version of {@link #chart() chart}. */
    public static NkStyleChart nchart(long struct) { return NkStyleChart.create(struct + NkStyle.CHART); }
    /** Unsafe version of {@link #scrollh() scrollh}. */
    public static NkStyleScrollbar nscrollh(long struct) { return NkStyleScrollbar.create(struct + NkStyle.SCROLLH); }
    /** Unsafe version of {@link #scrollv() scrollv}. */
    public static NkStyleScrollbar nscrollv(long struct) { return NkStyleScrollbar.create(struct + NkStyle.SCROLLV); }
    /** Unsafe version of {@link #tab() tab}. */
    public static NkStyleTab ntab(long struct) { return NkStyleTab.create(struct + NkStyle.TAB); }
    /** Unsafe version of {@link #combo() combo}. */
    public static NkStyleCombo ncombo(long struct) { return NkStyleCombo.create(struct + NkStyle.COMBO); }
    /** Unsafe version of {@link #window() window}. */
    public static NkStyleWindow nwindow(long struct) { return NkStyleWindow.create(struct + NkStyle.WINDOW); }

    /** Unsafe version of {@link #font(NkUserFont) font}. */
    public static void nfont(long struct, @Nullable NkUserFont value) { memPutAddress(struct + NkStyle.FONT, memAddressSafe(value)); }
    /** Unsafe version of {@link #cursors(PointerBuffer) cursors}. */
    public static void ncursors(long struct, PointerBuffer value) {
        if (CHECKS) {
            checkGT(value, NK_CURSOR_COUNT);
        }
        memCopy(memAddress(value), struct + NkStyle.CURSORS, value.remaining() * POINTER_SIZE);
    }
    /** Unsafe version of {@link #cursors(int, NkCursor) cursors}. */
    public static void ncursors(long struct, int index, @Nullable NkCursor value) { memPutAddress(struct + NkStyle.CURSORS + check(index, NK_CURSOR_COUNT) * POINTER_SIZE, memAddressSafe(value)); }
    /** Unsafe version of {@link #cursor_active(NkCursor) cursor_active}. */
    public static void ncursor_active(long struct, @Nullable NkCursor value) { memPutAddress(struct + NkStyle.CURSOR_ACTIVE, memAddressSafe(value)); }
    /** Unsafe version of {@link #cursor_last(NkCursor) cursor_last}. */
    public static void ncursor_last(long struct, @Nullable NkCursor value) { memPutAddress(struct + NkStyle.CURSOR_LAST, memAddressSafe(value)); }
    /** Unsafe version of {@link #cursor_visible(boolean) cursor_visible}. */
    public static void ncursor_visible(long struct, int value) { memPutInt(struct + NkStyle.CURSOR_VISIBLE, value); }
    /** Unsafe version of {@link #text(NkStyleText) text}. */
    public static void ntext(long struct, NkStyleText value) { memCopy(value.address(), struct + NkStyle.TEXT, NkStyleText.SIZEOF); }
    /** Unsafe version of {@link #link(NkStyleLink) link}. */
    public static void nlink(long struct, NkStyleLink value) { memCopy(value.address(), struct + NkStyle.LINK, NkStyleLink.SIZEOF); }
    /** Unsafe version of {@link #button(NkStyleButton) button}. */
    public static void nbutton(long struct, NkStyleButton value) { memCopy(value.address(), struct + NkStyle.BUTTON, NkStyleButton.SIZEOF); }
    /** Unsafe version of {@link #contextual_button(NkStyleButton) contextual_button}. */
    public static void ncontextual_button(long struct, NkStyleButton value) { memCopy(value.address(), struct + NkStyle.CONTEXTUAL_BUTTON, NkStyleButton.SIZEOF); }
    /** Unsafe version of {@link #menu_button(NkStyleButton) menu_button}. */
    public static void nmenu_button(long struct, NkStyleButton value) { memCopy(value.address(), struct + NkStyle.MENU_BUTTON, NkStyleButton.SIZEOF); }
    /** Unsafe version of {@link #option(NkStyleToggle) option}. */
    public static void noption(long struct, NkStyleToggle value) { memCopy(value.address(), struct + NkStyle.OPTION, NkStyleToggle.SIZEOF); }
    /** Unsafe version of {@link #checkbox(NkStyleToggle) checkbox}. */
    public static void ncheckbox(long struct, NkStyleToggle value) { memCopy(value.address(), struct + NkStyle.CHECKBOX, NkStyleToggle.SIZEOF); }
    /** Unsafe version of {@link #selectable(NkStyleSelectable) selectable}. */
    public static void nselectable(long struct, NkStyleSelectable value) { memCopy(value.address(), struct + NkStyle.SELECTABLE, NkStyleSelectable.SIZEOF); }
    /** Unsafe version of {@link #slider(NkStyleSlider) slider}. */
    public static void nslider(long struct, NkStyleSlider value) { memCopy(value.address(), struct + NkStyle.SLIDER, NkStyleSlider.SIZEOF); }
    /** Unsafe version of {@link #knob(NkStyleKnob) knob}. */
    public static void nknob(long struct, NkStyleKnob value) { memCopy(value.address(), struct + NkStyle.KNOB, NkStyleKnob.SIZEOF); }
    /** Unsafe version of {@link #progress(NkStyleProgress) progress}. */
    public static void nprogress(long struct, NkStyleProgress value) { memCopy(value.address(), struct + NkStyle.PROGRESS, NkStyleProgress.SIZEOF); }
    /** Unsafe version of {@link #property(NkStyleProperty) property}. */
    public static void nproperty(long struct, NkStyleProperty value) { memCopy(value.address(), struct + NkStyle.PROPERTY, NkStyleProperty.SIZEOF); }
    /** Unsafe version of {@link #edit(NkStyleEdit) edit}. */
    public static void nedit(long struct, NkStyleEdit value) { memCopy(value.address(), struct + NkStyle.EDIT, NkStyleEdit.SIZEOF); }
    /** Unsafe version of {@link #chart(NkStyleChart) chart}. */
    public static void nchart(long struct, NkStyleChart value) { memCopy(value.address(), struct + NkStyle.CHART, NkStyleChart.SIZEOF); }
    /** Unsafe version of {@link #scrollh(NkStyleScrollbar) scrollh}. */
    public static void nscrollh(long struct, NkStyleScrollbar value) { memCopy(value.address(), struct + NkStyle.SCROLLH, NkStyleScrollbar.SIZEOF); }
    /** Unsafe version of {@link #scrollv(NkStyleScrollbar) scrollv}. */
    public static void nscrollv(long struct, NkStyleScrollbar value) { memCopy(value.address(), struct + NkStyle.SCROLLV, NkStyleScrollbar.SIZEOF); }
    /** Unsafe version of {@link #tab(NkStyleTab) tab}. */
    public static void ntab(long struct, NkStyleTab value) { memCopy(value.address(), struct + NkStyle.TAB, NkStyleTab.SIZEOF); }
    /** Unsafe version of {@link #combo(NkStyleCombo) combo}. */
    public static void ncombo(long struct, NkStyleCombo value) { memCopy(value.address(), struct + NkStyle.COMBO, NkStyleCombo.SIZEOF); }
    /** Unsafe version of {@link #window(NkStyleWindow) window}. */
    public static void nwindow(long struct, NkStyleWindow value) { memCopy(value.address(), struct + NkStyle.WINDOW, NkStyleWindow.SIZEOF); }

    // -----------------------------------

    /** An array of {@link NkStyle} structs. */
    public static class Buffer extends StructBuffer<NkStyle, Buffer> implements NativeResource {

        private static final NkStyle ELEMENT_FACTORY = NkStyle.create(-1L);

        /**
         * Creates a new {@code NkStyle.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkStyle#SIZEOF}, and its mark will be undefined.</p>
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
        protected NkStyle getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link NkUserFont} view of the struct pointed to by the {@code font} field. */
        public @Nullable @NativeType("struct nk_user_font *") NkUserFont font() { return NkStyle.nfont(address()); }
        /** @return a {@link PointerBuffer} view of the {@code cursors} field. */
        public @NativeType("struct nk_cursor *[NK_CURSOR_COUNT]") PointerBuffer cursors() { return NkStyle.ncursors(address()); }
        /** @return a {@link NkCursor} view of the pointer at the specified index of the {@code cursors} field. */
        public @Nullable @NativeType("struct nk_cursor *") NkCursor cursors(int index) { return NkStyle.ncursors(address(), index); }
        /** @return a {@link NkCursor} view of the struct pointed to by the {@code cursor_active} field. */
        public @Nullable @NativeType("struct nk_cursor *") NkCursor cursor_active() { return NkStyle.ncursor_active(address()); }
        /** @return a {@link NkCursor} view of the struct pointed to by the {@code cursor_last} field. */
        public @Nullable @NativeType("struct nk_cursor *") NkCursor cursor_last() { return NkStyle.ncursor_last(address()); }
        /** @return the value of the {@code cursor_visible} field. */
        public @NativeType("int") boolean cursor_visible() { return NkStyle.ncursor_visible(address()) != 0; }
        /** @return a {@link NkStyleText} view of the {@code text} field. */
        public @NativeType("struct nk_style_text") NkStyleText text() { return NkStyle.ntext(address()); }
        /** @return a {@link NkStyleLink} view of the {@code link} field. */
        public @NativeType("struct nk_style_link") NkStyleLink link() { return NkStyle.nlink(address()); }
        /** @return a {@link NkStyleButton} view of the {@code button} field. */
        public @NativeType("struct nk_style_button") NkStyleButton button() { return NkStyle.nbutton(address()); }
        /** @return a {@link NkStyleButton} view of the {@code contextual_button} field. */
        public @NativeType("struct nk_style_button") NkStyleButton contextual_button() { return NkStyle.ncontextual_button(address()); }
        /** @return a {@link NkStyleButton} view of the {@code menu_button} field. */
        public @NativeType("struct nk_style_button") NkStyleButton menu_button() { return NkStyle.nmenu_button(address()); }
        /** @return a {@link NkStyleToggle} view of the {@code option} field. */
        public @NativeType("struct nk_style_toggle") NkStyleToggle option() { return NkStyle.noption(address()); }
        /** @return a {@link NkStyleToggle} view of the {@code checkbox} field. */
        public @NativeType("struct nk_style_toggle") NkStyleToggle checkbox() { return NkStyle.ncheckbox(address()); }
        /** @return a {@link NkStyleSelectable} view of the {@code selectable} field. */
        public @NativeType("struct nk_style_selectable") NkStyleSelectable selectable() { return NkStyle.nselectable(address()); }
        /** @return a {@link NkStyleSlider} view of the {@code slider} field. */
        public @NativeType("struct nk_style_slider") NkStyleSlider slider() { return NkStyle.nslider(address()); }
        /** @return a {@link NkStyleKnob} view of the {@code knob} field. */
        public @NativeType("struct nk_style_knob") NkStyleKnob knob() { return NkStyle.nknob(address()); }
        /** @return a {@link NkStyleProgress} view of the {@code progress} field. */
        public @NativeType("struct nk_style_progress") NkStyleProgress progress() { return NkStyle.nprogress(address()); }
        /** @return a {@link NkStyleProperty} view of the {@code property} field. */
        public @NativeType("struct nk_style_property") NkStyleProperty property() { return NkStyle.nproperty(address()); }
        /** @return a {@link NkStyleEdit} view of the {@code edit} field. */
        public @NativeType("struct nk_style_edit") NkStyleEdit edit() { return NkStyle.nedit(address()); }
        /** @return a {@link NkStyleChart} view of the {@code chart} field. */
        public @NativeType("struct nk_style_chart") NkStyleChart chart() { return NkStyle.nchart(address()); }
        /** @return a {@link NkStyleScrollbar} view of the {@code scrollh} field. */
        public @NativeType("struct nk_style_scrollbar") NkStyleScrollbar scrollh() { return NkStyle.nscrollh(address()); }
        /** @return a {@link NkStyleScrollbar} view of the {@code scrollv} field. */
        public @NativeType("struct nk_style_scrollbar") NkStyleScrollbar scrollv() { return NkStyle.nscrollv(address()); }
        /** @return a {@link NkStyleTab} view of the {@code tab} field. */
        public @NativeType("struct nk_style_tab") NkStyleTab tab() { return NkStyle.ntab(address()); }
        /** @return a {@link NkStyleCombo} view of the {@code combo} field. */
        public @NativeType("struct nk_style_combo") NkStyleCombo combo() { return NkStyle.ncombo(address()); }
        /** @return a {@link NkStyleWindow} view of the {@code window} field. */
        public @NativeType("struct nk_style_window") NkStyleWindow window() { return NkStyle.nwindow(address()); }

        /** Sets the address of the specified {@link NkUserFont} to the {@code font} field. */
        public NkStyle.Buffer font(@Nullable @NativeType("struct nk_user_font *") NkUserFont value) { NkStyle.nfont(address(), value); return this; }
        /** Copies the specified {@link PointerBuffer} to the {@code cursors} field. */
        public NkStyle.Buffer cursors(@NativeType("struct nk_cursor *[NK_CURSOR_COUNT]") PointerBuffer value) { NkStyle.ncursors(address(), value); return this; }
        /** Copies the address of the specified {@link NkCursor} at the specified index of the {@code cursors} field. */
        public NkStyle.Buffer cursors(int index, @Nullable @NativeType("struct nk_cursor *") NkCursor value) { NkStyle.ncursors(address(), index, value); return this; }
        /** Passes the element at {@code index} of the {@code cursors} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer cursors(int index, java.util.function.Consumer<@Nullable NkCursor> consumer) { consumer.accept(cursors(index)); return this; }
        /** Sets the address of the specified {@link NkCursor} to the {@code cursor_active} field. */
        public NkStyle.Buffer cursor_active(@Nullable @NativeType("struct nk_cursor *") NkCursor value) { NkStyle.ncursor_active(address(), value); return this; }
        /** Sets the address of the specified {@link NkCursor} to the {@code cursor_last} field. */
        public NkStyle.Buffer cursor_last(@Nullable @NativeType("struct nk_cursor *") NkCursor value) { NkStyle.ncursor_last(address(), value); return this; }
        /** Sets the specified value to the {@code cursor_visible} field. */
        public NkStyle.Buffer cursor_visible(@NativeType("int") boolean value) { NkStyle.ncursor_visible(address(), value ? 1 : 0); return this; }
        /** Copies the specified {@link NkStyleText} to the {@code text} field. */
        public NkStyle.Buffer text(@NativeType("struct nk_style_text") NkStyleText value) { NkStyle.ntext(address(), value); return this; }
        /** Passes the {@code text} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer text(java.util.function.Consumer<NkStyleText> consumer) { consumer.accept(text()); return this; }
        /** Copies the specified {@link NkStyleLink} to the {@code link} field. */
        public NkStyle.Buffer link(@NativeType("struct nk_style_link") NkStyleLink value) { NkStyle.nlink(address(), value); return this; }
        /** Passes the {@code link} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer link(java.util.function.Consumer<NkStyleLink> consumer) { consumer.accept(link()); return this; }
        /** Copies the specified {@link NkStyleButton} to the {@code button} field. */
        public NkStyle.Buffer button(@NativeType("struct nk_style_button") NkStyleButton value) { NkStyle.nbutton(address(), value); return this; }
        /** Passes the {@code button} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer button(java.util.function.Consumer<NkStyleButton> consumer) { consumer.accept(button()); return this; }
        /** Copies the specified {@link NkStyleButton} to the {@code contextual_button} field. */
        public NkStyle.Buffer contextual_button(@NativeType("struct nk_style_button") NkStyleButton value) { NkStyle.ncontextual_button(address(), value); return this; }
        /** Passes the {@code contextual_button} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer contextual_button(java.util.function.Consumer<NkStyleButton> consumer) { consumer.accept(contextual_button()); return this; }
        /** Copies the specified {@link NkStyleButton} to the {@code menu_button} field. */
        public NkStyle.Buffer menu_button(@NativeType("struct nk_style_button") NkStyleButton value) { NkStyle.nmenu_button(address(), value); return this; }
        /** Passes the {@code menu_button} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer menu_button(java.util.function.Consumer<NkStyleButton> consumer) { consumer.accept(menu_button()); return this; }
        /** Copies the specified {@link NkStyleToggle} to the {@code option} field. */
        public NkStyle.Buffer option(@NativeType("struct nk_style_toggle") NkStyleToggle value) { NkStyle.noption(address(), value); return this; }
        /** Passes the {@code option} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer option(java.util.function.Consumer<NkStyleToggle> consumer) { consumer.accept(option()); return this; }
        /** Copies the specified {@link NkStyleToggle} to the {@code checkbox} field. */
        public NkStyle.Buffer checkbox(@NativeType("struct nk_style_toggle") NkStyleToggle value) { NkStyle.ncheckbox(address(), value); return this; }
        /** Passes the {@code checkbox} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer checkbox(java.util.function.Consumer<NkStyleToggle> consumer) { consumer.accept(checkbox()); return this; }
        /** Copies the specified {@link NkStyleSelectable} to the {@code selectable} field. */
        public NkStyle.Buffer selectable(@NativeType("struct nk_style_selectable") NkStyleSelectable value) { NkStyle.nselectable(address(), value); return this; }
        /** Passes the {@code selectable} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer selectable(java.util.function.Consumer<NkStyleSelectable> consumer) { consumer.accept(selectable()); return this; }
        /** Copies the specified {@link NkStyleSlider} to the {@code slider} field. */
        public NkStyle.Buffer slider(@NativeType("struct nk_style_slider") NkStyleSlider value) { NkStyle.nslider(address(), value); return this; }
        /** Passes the {@code slider} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer slider(java.util.function.Consumer<NkStyleSlider> consumer) { consumer.accept(slider()); return this; }
        /** Copies the specified {@link NkStyleKnob} to the {@code knob} field. */
        public NkStyle.Buffer knob(@NativeType("struct nk_style_knob") NkStyleKnob value) { NkStyle.nknob(address(), value); return this; }
        /** Passes the {@code knob} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer knob(java.util.function.Consumer<NkStyleKnob> consumer) { consumer.accept(knob()); return this; }
        /** Copies the specified {@link NkStyleProgress} to the {@code progress} field. */
        public NkStyle.Buffer progress(@NativeType("struct nk_style_progress") NkStyleProgress value) { NkStyle.nprogress(address(), value); return this; }
        /** Passes the {@code progress} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer progress(java.util.function.Consumer<NkStyleProgress> consumer) { consumer.accept(progress()); return this; }
        /** Copies the specified {@link NkStyleProperty} to the {@code property} field. */
        public NkStyle.Buffer property(@NativeType("struct nk_style_property") NkStyleProperty value) { NkStyle.nproperty(address(), value); return this; }
        /** Passes the {@code property} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer property(java.util.function.Consumer<NkStyleProperty> consumer) { consumer.accept(property()); return this; }
        /** Copies the specified {@link NkStyleEdit} to the {@code edit} field. */
        public NkStyle.Buffer edit(@NativeType("struct nk_style_edit") NkStyleEdit value) { NkStyle.nedit(address(), value); return this; }
        /** Passes the {@code edit} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer edit(java.util.function.Consumer<NkStyleEdit> consumer) { consumer.accept(edit()); return this; }
        /** Copies the specified {@link NkStyleChart} to the {@code chart} field. */
        public NkStyle.Buffer chart(@NativeType("struct nk_style_chart") NkStyleChart value) { NkStyle.nchart(address(), value); return this; }
        /** Passes the {@code chart} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer chart(java.util.function.Consumer<NkStyleChart> consumer) { consumer.accept(chart()); return this; }
        /** Copies the specified {@link NkStyleScrollbar} to the {@code scrollh} field. */
        public NkStyle.Buffer scrollh(@NativeType("struct nk_style_scrollbar") NkStyleScrollbar value) { NkStyle.nscrollh(address(), value); return this; }
        /** Passes the {@code scrollh} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer scrollh(java.util.function.Consumer<NkStyleScrollbar> consumer) { consumer.accept(scrollh()); return this; }
        /** Copies the specified {@link NkStyleScrollbar} to the {@code scrollv} field. */
        public NkStyle.Buffer scrollv(@NativeType("struct nk_style_scrollbar") NkStyleScrollbar value) { NkStyle.nscrollv(address(), value); return this; }
        /** Passes the {@code scrollv} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer scrollv(java.util.function.Consumer<NkStyleScrollbar> consumer) { consumer.accept(scrollv()); return this; }
        /** Copies the specified {@link NkStyleTab} to the {@code tab} field. */
        public NkStyle.Buffer tab(@NativeType("struct nk_style_tab") NkStyleTab value) { NkStyle.ntab(address(), value); return this; }
        /** Passes the {@code tab} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer tab(java.util.function.Consumer<NkStyleTab> consumer) { consumer.accept(tab()); return this; }
        /** Copies the specified {@link NkStyleCombo} to the {@code combo} field. */
        public NkStyle.Buffer combo(@NativeType("struct nk_style_combo") NkStyleCombo value) { NkStyle.ncombo(address(), value); return this; }
        /** Passes the {@code combo} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer combo(java.util.function.Consumer<NkStyleCombo> consumer) { consumer.accept(combo()); return this; }
        /** Copies the specified {@link NkStyleWindow} to the {@code window} field. */
        public NkStyle.Buffer window(@NativeType("struct nk_style_window") NkStyleWindow value) { NkStyle.nwindow(address(), value); return this; }
        /** Passes the {@code window} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyle.Buffer window(java.util.function.Consumer<NkStyleWindow> consumer) { consumer.accept(window()); return this; }

    }

}