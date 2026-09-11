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
 * struct nk_config_stack_style_item_element {
 *     {@link NkStyleItem struct nk_style_item} * pValues;
 *     {@link NkStyleItem struct nk_style_item} old_value;
 * }</code></pre>
 */
@NativeType("struct nk_config_stack_style_item_element")
public class NkConfigStackStyleItemElement extends Struct<NkConfigStackStyleItemElement> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        PVALUES,
        OLD_VALUE;

    static {
        NkStyleItem.createSafe(NULL);

        var layout = __struct(
            __member(POINTER_SIZE),
            __member(NkStyleItem.SIZEOF, NkStyleItem.ALIGNOF)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        PVALUES = layout.offsetof(0);
        OLD_VALUE = layout.offsetof(1);
    }

    protected NkConfigStackStyleItemElement(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkConfigStackStyleItemElement create(long address, @Nullable ByteBuffer container) {
        return new NkConfigStackStyleItemElement(address, container);
    }

    /**
     * Creates a {@code NkConfigStackStyleItemElement} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkConfigStackStyleItemElement(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link NkStyleItem} view of the struct pointed to by the {@code pValues} field. */
    public @NativeType("struct nk_style_item *") NkStyleItem pValues() { return npValues(address()); }
    /** @return a {@link NkStyleItem} view of the {@code old_value} field. */
    public @NativeType("struct nk_style_item") NkStyleItem old_value() { return nold_value(address()); }

    // -----------------------------------

    /** Returns a new {@code NkConfigStackStyleItemElement} instance for the specified memory address. */
    public static NkConfigStackStyleItemElement create(long address) {
        return new NkConfigStackStyleItemElement(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkConfigStackStyleItemElement createSafe(long address) {
        return address == NULL ? null : new NkConfigStackStyleItemElement(address, null);
    }

    /**
     * Create a {@link NkConfigStackStyleItemElement.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkConfigStackStyleItemElement.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkConfigStackStyleItemElement.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #pValues() pValues}. */
    public static NkStyleItem npValues(long struct) { return NkStyleItem.create(memGetAddress(struct + NkConfigStackStyleItemElement.PVALUES)); }
    /** Unsafe version of {@link #old_value() old_value}. */
    public static NkStyleItem nold_value(long struct) { return NkStyleItem.create(struct + NkConfigStackStyleItemElement.OLD_VALUE); }

    // -----------------------------------

    /** An array of {@link NkConfigStackStyleItemElement} structs. */
    public static class Buffer extends StructBuffer<NkConfigStackStyleItemElement, Buffer> {

        private static final NkConfigStackStyleItemElement ELEMENT_FACTORY = NkConfigStackStyleItemElement.create(-1L);

        /**
         * Creates a new {@code NkConfigStackStyleItemElement.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkConfigStackStyleItemElement#SIZEOF}, and its mark will be undefined.</p>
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
        protected NkConfigStackStyleItemElement getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link NkStyleItem} view of the struct pointed to by the {@code pValues} field. */
        public @NativeType("struct nk_style_item *") NkStyleItem pValues() { return NkConfigStackStyleItemElement.npValues(address()); }
        /** @return a {@link NkStyleItem} view of the {@code old_value} field. */
        public @NativeType("struct nk_style_item") NkStyleItem old_value() { return NkConfigStackStyleItemElement.nold_value(address()); }

    }

}