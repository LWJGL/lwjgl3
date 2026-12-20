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

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct nk_style_link {
 *     {@link NkColor struct nk_color} text_normal;
 *     {@link NkColor struct nk_color} text_hover;
 *     {@link NkColor struct nk_color} text_active;
 *     enum nk_link_underline underline;
 *     float underline_thickness;
 *     {@link NkVec2 struct nk_vec2} padding;
 *     {@link NkVec2 struct nk_vec2} touch_padding;
 *     float color_factor;
 *     float disabled_factor;
 * }</code></pre>
 */
@NativeType("struct nk_style_link")
public class NkStyleLink extends Struct<NkStyleLink> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TEXT_NORMAL,
        TEXT_HOVER,
        TEXT_ACTIVE,
        UNDERLINE,
        UNDERLINE_THICKNESS,
        PADDING,
        TOUCH_PADDING,
        COLOR_FACTOR,
        DISABLED_FACTOR;

    static {
        NkColor.createSafe(NULL);
        NkVec2.createSafe(NULL);

        var layout = __struct(
            __member(NkColor.SIZEOF, NkColor.ALIGNOF),
            __member(NkColor.SIZEOF, NkColor.ALIGNOF),
            __member(NkColor.SIZEOF, NkColor.ALIGNOF),
            __member(4),
            __member(4),
            __member(NkVec2.SIZEOF, NkVec2.ALIGNOF),
            __member(NkVec2.SIZEOF, NkVec2.ALIGNOF),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TEXT_NORMAL = layout.offsetof(0);
        TEXT_HOVER = layout.offsetof(1);
        TEXT_ACTIVE = layout.offsetof(2);
        UNDERLINE = layout.offsetof(3);
        UNDERLINE_THICKNESS = layout.offsetof(4);
        PADDING = layout.offsetof(5);
        TOUCH_PADDING = layout.offsetof(6);
        COLOR_FACTOR = layout.offsetof(7);
        DISABLED_FACTOR = layout.offsetof(8);
    }

    protected NkStyleLink(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkStyleLink create(long address, @Nullable ByteBuffer container) {
        return new NkStyleLink(address, container);
    }

    /**
     * Creates a {@code NkStyleLink} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkStyleLink(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link NkColor} view of the {@code text_normal} field. */
    public @NativeType("struct nk_color") NkColor text_normal() { return ntext_normal(address()); }
    /** @return a {@link NkColor} view of the {@code text_hover} field. */
    public @NativeType("struct nk_color") NkColor text_hover() { return ntext_hover(address()); }
    /** @return a {@link NkColor} view of the {@code text_active} field. */
    public @NativeType("struct nk_color") NkColor text_active() { return ntext_active(address()); }
    /** @return the value of the {@code underline} field. */
    public @NativeType("enum nk_link_underline") int underline() { return nunderline(address()); }
    /** @return the value of the {@code underline_thickness} field. */
    public float underline_thickness() { return nunderline_thickness(address()); }
    /** @return a {@link NkVec2} view of the {@code padding} field. */
    public @NativeType("struct nk_vec2") NkVec2 padding() { return npadding(address()); }
    /** @return a {@link NkVec2} view of the {@code touch_padding} field. */
    public @NativeType("struct nk_vec2") NkVec2 touch_padding() { return ntouch_padding(address()); }
    /** @return the value of the {@code color_factor} field. */
    public float color_factor() { return ncolor_factor(address()); }
    /** @return the value of the {@code disabled_factor} field. */
    public float disabled_factor() { return ndisabled_factor(address()); }

    /** Copies the specified {@link NkColor} to the {@code text_normal} field. */
    public NkStyleLink text_normal(@NativeType("struct nk_color") NkColor value) { ntext_normal(address(), value); return this; }
    /** Passes the {@code text_normal} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyleLink text_normal(java.util.function.Consumer<NkColor> consumer) { consumer.accept(text_normal()); return this; }
    /** Copies the specified {@link NkColor} to the {@code text_hover} field. */
    public NkStyleLink text_hover(@NativeType("struct nk_color") NkColor value) { ntext_hover(address(), value); return this; }
    /** Passes the {@code text_hover} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyleLink text_hover(java.util.function.Consumer<NkColor> consumer) { consumer.accept(text_hover()); return this; }
    /** Copies the specified {@link NkColor} to the {@code text_active} field. */
    public NkStyleLink text_active(@NativeType("struct nk_color") NkColor value) { ntext_active(address(), value); return this; }
    /** Passes the {@code text_active} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyleLink text_active(java.util.function.Consumer<NkColor> consumer) { consumer.accept(text_active()); return this; }
    /** Sets the specified value to the {@code underline} field. */
    public NkStyleLink underline(@NativeType("enum nk_link_underline") int value) { nunderline(address(), value); return this; }
    /** Sets the specified value to the {@code underline_thickness} field. */
    public NkStyleLink underline_thickness(float value) { nunderline_thickness(address(), value); return this; }
    /** Copies the specified {@link NkVec2} to the {@code padding} field. */
    public NkStyleLink padding(@NativeType("struct nk_vec2") NkVec2 value) { npadding(address(), value); return this; }
    /** Passes the {@code padding} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyleLink padding(java.util.function.Consumer<NkVec2> consumer) { consumer.accept(padding()); return this; }
    /** Copies the specified {@link NkVec2} to the {@code touch_padding} field. */
    public NkStyleLink touch_padding(@NativeType("struct nk_vec2") NkVec2 value) { ntouch_padding(address(), value); return this; }
    /** Passes the {@code touch_padding} field to the specified {@link java.util.function.Consumer Consumer}. */
    public NkStyleLink touch_padding(java.util.function.Consumer<NkVec2> consumer) { consumer.accept(touch_padding()); return this; }
    /** Sets the specified value to the {@code color_factor} field. */
    public NkStyleLink color_factor(float value) { ncolor_factor(address(), value); return this; }
    /** Sets the specified value to the {@code disabled_factor} field. */
    public NkStyleLink disabled_factor(float value) { ndisabled_factor(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public NkStyleLink set(
        NkColor text_normal,
        NkColor text_hover,
        NkColor text_active,
        int underline,
        float underline_thickness,
        NkVec2 padding,
        NkVec2 touch_padding,
        float color_factor,
        float disabled_factor
    ) {
        text_normal(text_normal);
        text_hover(text_hover);
        text_active(text_active);
        underline(underline);
        underline_thickness(underline_thickness);
        padding(padding);
        touch_padding(touch_padding);
        color_factor(color_factor);
        disabled_factor(disabled_factor);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public NkStyleLink set(NkStyleLink src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code NkStyleLink} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static NkStyleLink malloc() {
        return new NkStyleLink(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code NkStyleLink} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static NkStyleLink calloc() {
        return new NkStyleLink(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code NkStyleLink} instance allocated with {@link BufferUtils}. */
    public static NkStyleLink create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new NkStyleLink(memAddress(container), container);
    }

    /** Returns a new {@code NkStyleLink} instance for the specified memory address. */
    public static NkStyleLink create(long address) {
        return new NkStyleLink(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkStyleLink createSafe(long address) {
        return address == NULL ? null : new NkStyleLink(address, null);
    }

    /**
     * Returns a new {@link NkStyleLink.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NkStyleLink.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link NkStyleLink.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NkStyleLink.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NkStyleLink.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static NkStyleLink.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link NkStyleLink.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkStyleLink.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkStyleLink.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code NkStyleLink} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static NkStyleLink malloc(MemoryStack stack) {
        return new NkStyleLink(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code NkStyleLink} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static NkStyleLink calloc(MemoryStack stack) {
        return new NkStyleLink(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link NkStyleLink.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NkStyleLink.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NkStyleLink.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NkStyleLink.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #text_normal() text_normal}. */
    public static NkColor ntext_normal(long struct) { return NkColor.create(struct + NkStyleLink.TEXT_NORMAL); }
    /** Unsafe version of {@link #text_hover() text_hover}. */
    public static NkColor ntext_hover(long struct) { return NkColor.create(struct + NkStyleLink.TEXT_HOVER); }
    /** Unsafe version of {@link #text_active() text_active}. */
    public static NkColor ntext_active(long struct) { return NkColor.create(struct + NkStyleLink.TEXT_ACTIVE); }
    /** Unsafe version of {@link #underline() underline}. */
    public static int nunderline(long struct) { return memGetInt(struct + NkStyleLink.UNDERLINE); }
    /** Unsafe version of {@link #underline_thickness() underline_thickness}. */
    public static float nunderline_thickness(long struct) { return memGetFloat(struct + NkStyleLink.UNDERLINE_THICKNESS); }
    /** Unsafe version of {@link #padding() padding}. */
    public static NkVec2 npadding(long struct) { return NkVec2.create(struct + NkStyleLink.PADDING); }
    /** Unsafe version of {@link #touch_padding() touch_padding}. */
    public static NkVec2 ntouch_padding(long struct) { return NkVec2.create(struct + NkStyleLink.TOUCH_PADDING); }
    /** Unsafe version of {@link #color_factor() color_factor}. */
    public static float ncolor_factor(long struct) { return memGetFloat(struct + NkStyleLink.COLOR_FACTOR); }
    /** Unsafe version of {@link #disabled_factor() disabled_factor}. */
    public static float ndisabled_factor(long struct) { return memGetFloat(struct + NkStyleLink.DISABLED_FACTOR); }

    /** Unsafe version of {@link #text_normal(NkColor) text_normal}. */
    public static void ntext_normal(long struct, NkColor value) { memCopy(value.address(), struct + NkStyleLink.TEXT_NORMAL, NkColor.SIZEOF); }
    /** Unsafe version of {@link #text_hover(NkColor) text_hover}. */
    public static void ntext_hover(long struct, NkColor value) { memCopy(value.address(), struct + NkStyleLink.TEXT_HOVER, NkColor.SIZEOF); }
    /** Unsafe version of {@link #text_active(NkColor) text_active}. */
    public static void ntext_active(long struct, NkColor value) { memCopy(value.address(), struct + NkStyleLink.TEXT_ACTIVE, NkColor.SIZEOF); }
    /** Unsafe version of {@link #underline(int) underline}. */
    public static void nunderline(long struct, int value) { memPutInt(struct + NkStyleLink.UNDERLINE, value); }
    /** Unsafe version of {@link #underline_thickness(float) underline_thickness}. */
    public static void nunderline_thickness(long struct, float value) { memPutFloat(struct + NkStyleLink.UNDERLINE_THICKNESS, value); }
    /** Unsafe version of {@link #padding(NkVec2) padding}. */
    public static void npadding(long struct, NkVec2 value) { memCopy(value.address(), struct + NkStyleLink.PADDING, NkVec2.SIZEOF); }
    /** Unsafe version of {@link #touch_padding(NkVec2) touch_padding}. */
    public static void ntouch_padding(long struct, NkVec2 value) { memCopy(value.address(), struct + NkStyleLink.TOUCH_PADDING, NkVec2.SIZEOF); }
    /** Unsafe version of {@link #color_factor(float) color_factor}. */
    public static void ncolor_factor(long struct, float value) { memPutFloat(struct + NkStyleLink.COLOR_FACTOR, value); }
    /** Unsafe version of {@link #disabled_factor(float) disabled_factor}. */
    public static void ndisabled_factor(long struct, float value) { memPutFloat(struct + NkStyleLink.DISABLED_FACTOR, value); }

    // -----------------------------------

    /** An array of {@link NkStyleLink} structs. */
    public static class Buffer extends StructBuffer<NkStyleLink, Buffer> implements NativeResource {

        private static final NkStyleLink ELEMENT_FACTORY = NkStyleLink.create(-1L);

        /**
         * Creates a new {@code NkStyleLink.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkStyleLink#SIZEOF}, and its mark will be undefined.</p>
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
        protected NkStyleLink getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link NkColor} view of the {@code text_normal} field. */
        public @NativeType("struct nk_color") NkColor text_normal() { return NkStyleLink.ntext_normal(address()); }
        /** @return a {@link NkColor} view of the {@code text_hover} field. */
        public @NativeType("struct nk_color") NkColor text_hover() { return NkStyleLink.ntext_hover(address()); }
        /** @return a {@link NkColor} view of the {@code text_active} field. */
        public @NativeType("struct nk_color") NkColor text_active() { return NkStyleLink.ntext_active(address()); }
        /** @return the value of the {@code underline} field. */
        public @NativeType("enum nk_link_underline") int underline() { return NkStyleLink.nunderline(address()); }
        /** @return the value of the {@code underline_thickness} field. */
        public float underline_thickness() { return NkStyleLink.nunderline_thickness(address()); }
        /** @return a {@link NkVec2} view of the {@code padding} field. */
        public @NativeType("struct nk_vec2") NkVec2 padding() { return NkStyleLink.npadding(address()); }
        /** @return a {@link NkVec2} view of the {@code touch_padding} field. */
        public @NativeType("struct nk_vec2") NkVec2 touch_padding() { return NkStyleLink.ntouch_padding(address()); }
        /** @return the value of the {@code color_factor} field. */
        public float color_factor() { return NkStyleLink.ncolor_factor(address()); }
        /** @return the value of the {@code disabled_factor} field. */
        public float disabled_factor() { return NkStyleLink.ndisabled_factor(address()); }

        /** Copies the specified {@link NkColor} to the {@code text_normal} field. */
        public NkStyleLink.Buffer text_normal(@NativeType("struct nk_color") NkColor value) { NkStyleLink.ntext_normal(address(), value); return this; }
        /** Passes the {@code text_normal} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyleLink.Buffer text_normal(java.util.function.Consumer<NkColor> consumer) { consumer.accept(text_normal()); return this; }
        /** Copies the specified {@link NkColor} to the {@code text_hover} field. */
        public NkStyleLink.Buffer text_hover(@NativeType("struct nk_color") NkColor value) { NkStyleLink.ntext_hover(address(), value); return this; }
        /** Passes the {@code text_hover} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyleLink.Buffer text_hover(java.util.function.Consumer<NkColor> consumer) { consumer.accept(text_hover()); return this; }
        /** Copies the specified {@link NkColor} to the {@code text_active} field. */
        public NkStyleLink.Buffer text_active(@NativeType("struct nk_color") NkColor value) { NkStyleLink.ntext_active(address(), value); return this; }
        /** Passes the {@code text_active} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyleLink.Buffer text_active(java.util.function.Consumer<NkColor> consumer) { consumer.accept(text_active()); return this; }
        /** Sets the specified value to the {@code underline} field. */
        public NkStyleLink.Buffer underline(@NativeType("enum nk_link_underline") int value) { NkStyleLink.nunderline(address(), value); return this; }
        /** Sets the specified value to the {@code underline_thickness} field. */
        public NkStyleLink.Buffer underline_thickness(float value) { NkStyleLink.nunderline_thickness(address(), value); return this; }
        /** Copies the specified {@link NkVec2} to the {@code padding} field. */
        public NkStyleLink.Buffer padding(@NativeType("struct nk_vec2") NkVec2 value) { NkStyleLink.npadding(address(), value); return this; }
        /** Passes the {@code padding} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyleLink.Buffer padding(java.util.function.Consumer<NkVec2> consumer) { consumer.accept(padding()); return this; }
        /** Copies the specified {@link NkVec2} to the {@code touch_padding} field. */
        public NkStyleLink.Buffer touch_padding(@NativeType("struct nk_vec2") NkVec2 value) { NkStyleLink.ntouch_padding(address(), value); return this; }
        /** Passes the {@code touch_padding} field to the specified {@link java.util.function.Consumer Consumer}. */
        public NkStyleLink.Buffer touch_padding(java.util.function.Consumer<NkVec2> consumer) { consumer.accept(touch_padding()); return this; }
        /** Sets the specified value to the {@code color_factor} field. */
        public NkStyleLink.Buffer color_factor(float value) { NkStyleLink.ncolor_factor(address(), value); return this; }
        /** Sets the specified value to the {@code disabled_factor} field. */
        public NkStyleLink.Buffer disabled_factor(float value) { NkStyleLink.ndisabled_factor(address(), value); return this; }

    }

}