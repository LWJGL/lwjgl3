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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.MemoryStack.*;

/**
 * <pre>{@code
 * struct drmServerInfo {
 *     int (* debug_print) (char const * format, va_list ap);
 *     int (* load_module) (char const * name);
 *     void (* get_perms) (gid_t * gid, mode_t * mode);
 * }}</pre>
 */
public class drmServerInfo extends Struct<drmServerInfo> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        DEBUG_PRINT,
        LOAD_MODULE,
        GET_PERMS;

    static {
        java.util.Objects.requireNonNull(debug_printI.DESCRIPTOR);
        java.util.Objects.requireNonNull(load_moduleI.DESCRIPTOR);
        java.util.Objects.requireNonNull(get_permsI.DESCRIPTOR);

        Layout layout = __struct(
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        DEBUG_PRINT = layout.offsetof(0);
        LOAD_MODULE = layout.offsetof(1);
        GET_PERMS = layout.offsetof(2);
    }

    protected drmServerInfo(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmServerInfo create(long address, @Nullable ByteBuffer container) {
        return new drmServerInfo(address, container);
    }

    /**
     * Creates a {@code drmServerInfo} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmServerInfo(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code debug_print} field. */
    @NativeType("int (*) (char const *, va_list)")
    public debug_print debug_print() { return ndebug_print(address()); }
    /** @return the value of the {@code load_module} field. */
    @NativeType("int (*) (char const *)")
    public load_module load_module() { return nload_module(address()); }
    /** @return the value of the {@code get_perms} field. */
    @NativeType("void (*) (gid_t *, mode_t *)")
    public get_perms get_perms() { return nget_perms(address()); }

    /** Sets the specified value to the {@code debug_print} field. */
    public drmServerInfo debug_print(@NativeType("int (*) (char const *, va_list)") debug_printI value) { ndebug_print(address(), value); return this; }
    /** Sets the specified value to the {@code load_module} field. */
    public drmServerInfo load_module(@NativeType("int (*) (char const *)") load_moduleI value) { nload_module(address(), value); return this; }
    /** Sets the specified value to the {@code get_perms} field. */
    public drmServerInfo get_perms(@NativeType("void (*) (gid_t *, mode_t *)") get_permsI value) { nget_perms(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public drmServerInfo set(
        debug_printI debug_print,
        load_moduleI load_module,
        get_permsI get_perms
    ) {
        debug_print(debug_print);
        load_module(load_module);
        get_perms(get_perms);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmServerInfo set(drmServerInfo src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmServerInfo} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmServerInfo malloc() {
        return new drmServerInfo(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmServerInfo} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmServerInfo calloc() {
        return new drmServerInfo(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmServerInfo} instance allocated with {@link BufferUtils}. */
    public static drmServerInfo create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmServerInfo(memAddress(container), container);
    }

    /** Returns a new {@code drmServerInfo} instance for the specified memory address. */
    public static drmServerInfo create(long address) {
        return new drmServerInfo(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmServerInfo createSafe(long address) {
        return address == NULL ? null : new drmServerInfo(address, null);
    }

    /**
     * Returns a new {@link drmServerInfo.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmServerInfo.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmServerInfo.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmServerInfo.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmServerInfo.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmServerInfo.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmServerInfo.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmServerInfo.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmServerInfo.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmServerInfo} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmServerInfo malloc(MemoryStack stack) {
        return new drmServerInfo(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmServerInfo} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmServerInfo calloc(MemoryStack stack) {
        return new drmServerInfo(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmServerInfo.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmServerInfo.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmServerInfo.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmServerInfo.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #debug_print}. */
    public static debug_print ndebug_print(long struct) { return debug_print.create(memGetAddress(struct + drmServerInfo.DEBUG_PRINT)); }
    /** Unsafe version of {@link #load_module}. */
    public static load_module nload_module(long struct) { return load_module.create(memGetAddress(struct + drmServerInfo.LOAD_MODULE)); }
    /** Unsafe version of {@link #get_perms}. */
    public static get_perms nget_perms(long struct) { return get_perms.create(memGetAddress(struct + drmServerInfo.GET_PERMS)); }

    /** Unsafe version of {@link #debug_print(debug_printI) debug_print}. */
    public static void ndebug_print(long struct, debug_printI value) { memPutAddress(struct + drmServerInfo.DEBUG_PRINT, value.address()); }
    /** Unsafe version of {@link #load_module(load_moduleI) load_module}. */
    public static void nload_module(long struct, load_moduleI value) { memPutAddress(struct + drmServerInfo.LOAD_MODULE, value.address()); }
    /** Unsafe version of {@link #get_perms(get_permsI) get_perms}. */
    public static void nget_perms(long struct, get_permsI value) { memPutAddress(struct + drmServerInfo.GET_PERMS, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmServerInfo.DEBUG_PRINT));
        check(memGetAddress(struct + drmServerInfo.LOAD_MODULE));
        check(memGetAddress(struct + drmServerInfo.GET_PERMS));
    }

    // -----------------------------------

    /** An array of {@link drmServerInfo} structs. */
    public static class Buffer extends StructBuffer<drmServerInfo, Buffer> implements NativeResource {

        private static final drmServerInfo ELEMENT_FACTORY = drmServerInfo.create(-1L);

        /**
         * Creates a new {@code drmServerInfo.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmServerInfo#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmServerInfo getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code debug_print} field. */
        @NativeType("int (*) (char const *, va_list)")
        public debug_print debug_print() { return drmServerInfo.ndebug_print(address()); }
        /** @return the value of the {@code load_module} field. */
        @NativeType("int (*) (char const *)")
        public load_module load_module() { return drmServerInfo.nload_module(address()); }
        /** @return the value of the {@code get_perms} field. */
        @NativeType("void (*) (gid_t *, mode_t *)")
        public get_perms get_perms() { return drmServerInfo.nget_perms(address()); }

        /** Sets the specified value to the {@code debug_print} field. */
        public drmServerInfo.Buffer debug_print(@NativeType("int (*) (char const *, va_list)") debug_printI value) { drmServerInfo.ndebug_print(address(), value); return this; }
        /** Sets the specified value to the {@code load_module} field. */
        public drmServerInfo.Buffer load_module(@NativeType("int (*) (char const *)") load_moduleI value) { drmServerInfo.nload_module(address(), value); return this; }
        /** Sets the specified value to the {@code get_perms} field. */
        public drmServerInfo.Buffer get_perms(@NativeType("void (*) (gid_t *, mode_t *)") get_permsI value) { drmServerInfo.nget_perms(address(), value); return this; }

    }

}