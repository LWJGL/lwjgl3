/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.lz4;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * <pre><code>
 * struct LZ4F_CustomMem {
 *     {@link LZ4FAllocFunction LZ4F_AllocFunction} customAlloc;
 *     {@link LZ4FCallocFunction LZ4F_CallocFunction} customCalloc;
 *     {@link LZ4FFreeFunction LZ4F_FreeFunction} customFree;
 *     void * opaqueState;
 * }</code></pre>
 */
@NativeType("struct LZ4F_CustomMem")
public class LZ4FCustomMem extends Struct<LZ4FCustomMem> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        CUSTOMALLOC,
        CUSTOMCALLOC,
        CUSTOMFREE,
        OPAQUESTATE;

    static {
        java.util.Objects.requireNonNull(LZ4FAllocFunction.$);
        java.util.Objects.requireNonNull(LZ4FCallocFunction.$);
        java.util.Objects.requireNonNull(LZ4FFreeFunction.$);

        var layout = __struct(
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        CUSTOMALLOC = layout.offsetof(0);
        CUSTOMCALLOC = layout.offsetof(1);
        CUSTOMFREE = layout.offsetof(2);
        OPAQUESTATE = layout.offsetof(3);
    }

    /** Native layout model for by-value calls. */
    public interface FFM {}

    /** The FFM binder for this struct. */
    public static final StructBinder<FFM> $ = ffmStruct(FFM.class, LZ4.LazyInit.BINDER_CONFIG)
        .m("customAlloc", opaque.p())
        .m("customCalloc", opaque.p())
        .m("customFree", opaque.p())
        .m("opaqueState", opaque.p())
        .build();

    protected LZ4FCustomMem(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected LZ4FCustomMem create(long address, @Nullable ByteBuffer container) {
        return new LZ4FCustomMem(address, container);
    }

    /**
     * Creates a {@code LZ4FCustomMem} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public LZ4FCustomMem(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code customAlloc} field. */
    public @Nullable @NativeType("LZ4F_AllocFunction") LZ4FAllocFunction customAlloc() { return ncustomAlloc(address()); }
    /** @return the value of the {@code customCalloc} field. */
    public @Nullable @NativeType("LZ4F_CallocFunction") LZ4FCallocFunction customCalloc() { return ncustomCalloc(address()); }
    /** @return the value of the {@code customFree} field. */
    public @Nullable @NativeType("LZ4F_FreeFunction") LZ4FFreeFunction customFree() { return ncustomFree(address()); }
    /** @return the value of the {@code opaqueState} field. */
    public @NativeType("void *") long opaqueState() { return nopaqueState(address()); }

    /** Sets the specified value to the {@code customAlloc} field. */
    public LZ4FCustomMem customAlloc(@Nullable @NativeType("LZ4F_AllocFunction") LZ4FAllocFunction value) { ncustomAlloc(address(), value); return this; }
    /** Sets the specified value to the {@code customCalloc} field. */
    public LZ4FCustomMem customCalloc(@Nullable @NativeType("LZ4F_CallocFunction") LZ4FCallocFunction value) { ncustomCalloc(address(), value); return this; }
    /** Sets the specified value to the {@code customFree} field. */
    public LZ4FCustomMem customFree(@Nullable @NativeType("LZ4F_FreeFunction") LZ4FFreeFunction value) { ncustomFree(address(), value); return this; }
    /** Sets the specified value to the {@code opaqueState} field. */
    public LZ4FCustomMem opaqueState(@NativeType("void *") long value) { nopaqueState(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public LZ4FCustomMem set(
        @Nullable LZ4FAllocFunction customAlloc,
        @Nullable LZ4FCallocFunction customCalloc,
        @Nullable LZ4FFreeFunction customFree,
        long opaqueState
    ) {
        customAlloc(customAlloc);
        customCalloc(customCalloc);
        customFree(customFree);
        opaqueState(opaqueState);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public LZ4FCustomMem set(LZ4FCustomMem src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code LZ4FCustomMem} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static LZ4FCustomMem malloc() {
        return new LZ4FCustomMem(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code LZ4FCustomMem} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static LZ4FCustomMem calloc() {
        return new LZ4FCustomMem(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code LZ4FCustomMem} instance allocated with {@link BufferUtils}. */
    public static LZ4FCustomMem create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new LZ4FCustomMem(memAddress(container), container);
    }

    /** Returns a new {@code LZ4FCustomMem} instance for the specified memory address. */
    public static LZ4FCustomMem create(long address) {
        return new LZ4FCustomMem(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable LZ4FCustomMem createSafe(long address) {
        return address == NULL ? null : new LZ4FCustomMem(address, null);
    }

    /**
     * Returns a new {@link LZ4FCustomMem.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static LZ4FCustomMem.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link LZ4FCustomMem.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static LZ4FCustomMem.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link LZ4FCustomMem.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static LZ4FCustomMem.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link LZ4FCustomMem.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static LZ4FCustomMem.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static LZ4FCustomMem.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code LZ4FCustomMem} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static LZ4FCustomMem malloc(MemoryStack stack) {
        return new LZ4FCustomMem(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code LZ4FCustomMem} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static LZ4FCustomMem calloc(MemoryStack stack) {
        return new LZ4FCustomMem(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link LZ4FCustomMem.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static LZ4FCustomMem.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link LZ4FCustomMem.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static LZ4FCustomMem.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #customAlloc() customAlloc}. */
    public static @Nullable LZ4FAllocFunction ncustomAlloc(long struct) { return LZ4FAllocFunction.createSafe(memGetAddress(struct + LZ4FCustomMem.CUSTOMALLOC)); }
    /** Unsafe version of {@link #customCalloc() customCalloc}. */
    public static @Nullable LZ4FCallocFunction ncustomCalloc(long struct) { return LZ4FCallocFunction.createSafe(memGetAddress(struct + LZ4FCustomMem.CUSTOMCALLOC)); }
    /** Unsafe version of {@link #customFree() customFree}. */
    public static @Nullable LZ4FFreeFunction ncustomFree(long struct) { return LZ4FFreeFunction.createSafe(memGetAddress(struct + LZ4FCustomMem.CUSTOMFREE)); }
    /** Unsafe version of {@link #opaqueState() opaqueState}. */
    public static long nopaqueState(long struct) { return memGetAddress(struct + LZ4FCustomMem.OPAQUESTATE); }

    /** Unsafe version of {@link #customAlloc(LZ4FAllocFunction) customAlloc}. */
    public static void ncustomAlloc(long struct, @Nullable LZ4FAllocFunction value) { memPutAddress(struct + LZ4FCustomMem.CUSTOMALLOC, memAddressSafe(value)); }
    /** Unsafe version of {@link #customCalloc(LZ4FCallocFunction) customCalloc}. */
    public static void ncustomCalloc(long struct, @Nullable LZ4FCallocFunction value) { memPutAddress(struct + LZ4FCustomMem.CUSTOMCALLOC, memAddressSafe(value)); }
    /** Unsafe version of {@link #customFree(LZ4FFreeFunction) customFree}. */
    public static void ncustomFree(long struct, @Nullable LZ4FFreeFunction value) { memPutAddress(struct + LZ4FCustomMem.CUSTOMFREE, memAddressSafe(value)); }
    /** Unsafe version of {@link #opaqueState(long) opaqueState}. */
    public static void nopaqueState(long struct, long value) { memPutAddress(struct + LZ4FCustomMem.OPAQUESTATE, value); }

    // -----------------------------------

    /** An array of {@link LZ4FCustomMem} structs. */
    public static class Buffer extends StructBuffer<LZ4FCustomMem, Buffer> implements NativeResource {

        private static final LZ4FCustomMem ELEMENT_FACTORY = LZ4FCustomMem.create(-1L);

        /**
         * Creates a new {@code LZ4FCustomMem.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link LZ4FCustomMem#SIZEOF}, and its mark will be undefined.</p>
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
        protected LZ4FCustomMem getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code customAlloc} field. */
        public @Nullable @NativeType("LZ4F_AllocFunction") LZ4FAllocFunction customAlloc() { return LZ4FCustomMem.ncustomAlloc(address()); }
        /** @return the value of the {@code customCalloc} field. */
        public @Nullable @NativeType("LZ4F_CallocFunction") LZ4FCallocFunction customCalloc() { return LZ4FCustomMem.ncustomCalloc(address()); }
        /** @return the value of the {@code customFree} field. */
        public @Nullable @NativeType("LZ4F_FreeFunction") LZ4FFreeFunction customFree() { return LZ4FCustomMem.ncustomFree(address()); }
        /** @return the value of the {@code opaqueState} field. */
        public @NativeType("void *") long opaqueState() { return LZ4FCustomMem.nopaqueState(address()); }

        /** Sets the specified value to the {@code customAlloc} field. */
        public LZ4FCustomMem.Buffer customAlloc(@Nullable @NativeType("LZ4F_AllocFunction") LZ4FAllocFunction value) { LZ4FCustomMem.ncustomAlloc(address(), value); return this; }
        /** Sets the specified value to the {@code customCalloc} field. */
        public LZ4FCustomMem.Buffer customCalloc(@Nullable @NativeType("LZ4F_CallocFunction") LZ4FCallocFunction value) { LZ4FCustomMem.ncustomCalloc(address(), value); return this; }
        /** Sets the specified value to the {@code customFree} field. */
        public LZ4FCustomMem.Buffer customFree(@Nullable @NativeType("LZ4F_FreeFunction") LZ4FFreeFunction value) { LZ4FCustomMem.ncustomFree(address(), value); return this; }
        /** Sets the specified value to the {@code opaqueState} field. */
        public LZ4FCustomMem.Buffer opaqueState(@NativeType("void *") long value) { LZ4FCustomMem.nopaqueState(address(), value); return this; }

    }

}