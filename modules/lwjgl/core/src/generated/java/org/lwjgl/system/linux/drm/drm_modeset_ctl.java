/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.linux.drm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct drm_modeset_ctl {
 *     __u32 crtc;
 *     __u32 cmd;
 * }}</pre>
 */
@NativeType("struct drm_modeset_ctl")
public class drm_modeset_ctl extends Struct<drm_modeset_ctl> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        CRTC,
        CMD;

    static {
        Layout layout = __struct(
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        CRTC = layout.offsetof(0);
        CMD = layout.offsetof(1);
    }

    protected drm_modeset_ctl(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_modeset_ctl create(long address, @Nullable ByteBuffer container) {
        return new drm_modeset_ctl(address, container);
    }

    /**
     * Creates a {@code drm_modeset_ctl} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_modeset_ctl(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code crtc} field. */
    @NativeType("__u32")
    public int crtc() { return ncrtc(address()); }
    /** @return the value of the {@code cmd} field. */
    @NativeType("__u32")
    public int cmd() { return ncmd(address()); }

    /** Sets the specified value to the {@code crtc} field. */
    public drm_modeset_ctl crtc(@NativeType("__u32") int value) { ncrtc(address(), value); return this; }
    /** Sets the specified value to the {@code cmd} field. */
    public drm_modeset_ctl cmd(@NativeType("__u32") int value) { ncmd(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drm_modeset_ctl set(
        int crtc,
        int cmd
    ) {
        crtc(crtc);
        cmd(cmd);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_modeset_ctl set(drm_modeset_ctl src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_modeset_ctl} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_modeset_ctl malloc() {
        return new drm_modeset_ctl(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_modeset_ctl} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_modeset_ctl calloc() {
        return new drm_modeset_ctl(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_modeset_ctl} instance allocated with {@link BufferUtils}. */
    public static drm_modeset_ctl create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_modeset_ctl(memAddress(container), container);
    }

    /** Returns a new {@code drm_modeset_ctl} instance for the specified memory address. */
    public static drm_modeset_ctl create(long address) {
        return new drm_modeset_ctl(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_modeset_ctl createSafe(long address) {
        return address == NULL ? null : new drm_modeset_ctl(address, null);
    }

    /**
     * Returns a new {@link drm_modeset_ctl.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_modeset_ctl.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_modeset_ctl.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_modeset_ctl.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_modeset_ctl.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_modeset_ctl.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_modeset_ctl.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_modeset_ctl.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_modeset_ctl.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_modeset_ctl} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_modeset_ctl malloc(MemoryStack stack) {
        return new drm_modeset_ctl(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_modeset_ctl} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_modeset_ctl calloc(MemoryStack stack) {
        return new drm_modeset_ctl(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_modeset_ctl.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_modeset_ctl.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_modeset_ctl.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_modeset_ctl.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #crtc}. */
    public static int ncrtc(long struct) { return memGetInt(struct + drm_modeset_ctl.CRTC); }
    /** Unsafe version of {@link #cmd}. */
    public static int ncmd(long struct) { return memGetInt(struct + drm_modeset_ctl.CMD); }

    /** Unsafe version of {@link #crtc(int) crtc}. */
    public static void ncrtc(long struct, int value) { memPutInt(struct + drm_modeset_ctl.CRTC, value); }
    /** Unsafe version of {@link #cmd(int) cmd}. */
    public static void ncmd(long struct, int value) { memPutInt(struct + drm_modeset_ctl.CMD, value); }

    // -----------------------------------

    /** An array of {@link drm_modeset_ctl} structs. */
    public static class Buffer extends StructBuffer<drm_modeset_ctl, Buffer> implements NativeResource {

        private static final drm_modeset_ctl ELEMENT_FACTORY = drm_modeset_ctl.create(-1L);

        /**
         * Creates a new {@code drm_modeset_ctl.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_modeset_ctl#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_modeset_ctl getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code crtc} field. */
        @NativeType("__u32")
        public int crtc() { return drm_modeset_ctl.ncrtc(address()); }
        /** @return the value of the {@code cmd} field. */
        @NativeType("__u32")
        public int cmd() { return drm_modeset_ctl.ncmd(address()); }

        /** Sets the specified value to the {@code crtc} field. */
        public drm_modeset_ctl.Buffer crtc(@NativeType("__u32") int value) { drm_modeset_ctl.ncrtc(address(), value); return this; }
        /** Sets the specified value to the {@code cmd} field. */
        public drm_modeset_ctl.Buffer cmd(@NativeType("__u32") int value) { drm_modeset_ctl.ncmd(address(), value); return this; }

    }

}