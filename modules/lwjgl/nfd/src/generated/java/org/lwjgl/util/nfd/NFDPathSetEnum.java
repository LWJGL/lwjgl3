/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.nfd;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct nfdpathsetenum_t {
 *     void * ptr;
 *     char[3 * POINTER_SIZE + 10 * 4];
 * }}</pre>
 */
@NativeType("struct nfdpathsetenum_t")
public class NFDPathSetEnum extends Struct<NFDPathSetEnum> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        PTR;

    static {
        var layout = __struct(
            __member(POINTER_SIZE),
            __padding(3 * POINTER_SIZE + 10 * 4, (Platform.get() == Platform.FREEBSD || Platform.get() == Platform.LINUX) && Configuration.NFD_LINUX_PORTAL.get(false))
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        PTR = layout.offsetof(0);
    }

    protected NFDPathSetEnum(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NFDPathSetEnum create(long address, @Nullable ByteBuffer container) {
        return new NFDPathSetEnum(address, container);
    }

    /**
     * Creates a {@code NFDPathSetEnum} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NFDPathSetEnum(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code ptr} field. */
    public @NativeType("void *") long ptr() { return nptr(address()); }

    // -----------------------------------

    /** Returns a new {@code NFDPathSetEnum} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static NFDPathSetEnum malloc() {
        return new NFDPathSetEnum(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code NFDPathSetEnum} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static NFDPathSetEnum calloc() {
        return new NFDPathSetEnum(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code NFDPathSetEnum} instance allocated with {@link BufferUtils}. */
    public static NFDPathSetEnum create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new NFDPathSetEnum(memAddress(container), container);
    }

    /** Returns a new {@code NFDPathSetEnum} instance for the specified memory address. */
    public static NFDPathSetEnum create(long address) {
        return new NFDPathSetEnum(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NFDPathSetEnum createSafe(long address) {
        return address == NULL ? null : new NFDPathSetEnum(address, null);
    }

    /**
     * Returns a new {@link NFDPathSetEnum.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NFDPathSetEnum.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link NFDPathSetEnum.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static NFDPathSetEnum.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NFDPathSetEnum.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static NFDPathSetEnum.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link NFDPathSetEnum.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NFDPathSetEnum.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NFDPathSetEnum.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code NFDPathSetEnum} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static NFDPathSetEnum malloc(MemoryStack stack) {
        return new NFDPathSetEnum(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code NFDPathSetEnum} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static NFDPathSetEnum calloc(MemoryStack stack) {
        return new NFDPathSetEnum(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link NFDPathSetEnum.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NFDPathSetEnum.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link NFDPathSetEnum.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static NFDPathSetEnum.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #ptr() ptr}. */
    public static long nptr(long struct) { return memGetAddress(struct + NFDPathSetEnum.PTR); }

    // -----------------------------------

    /** An array of {@link NFDPathSetEnum} structs. */
    public static class Buffer extends StructBuffer<NFDPathSetEnum, Buffer> implements NativeResource {

        private static final NFDPathSetEnum ELEMENT_FACTORY = NFDPathSetEnum.create(-1L);

        /**
         * Creates a new {@code NFDPathSetEnum.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NFDPathSetEnum#SIZEOF}, and its mark will be undefined.</p>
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
        protected NFDPathSetEnum getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code ptr} field. */
        public @NativeType("void *") long ptr() { return NFDPathSetEnum.nptr(address()); }

    }

}