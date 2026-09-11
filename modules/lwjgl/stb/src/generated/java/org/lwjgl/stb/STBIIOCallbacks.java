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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct stbi_io_callbacks {
 *     int (* read) (void * user, char * data, int size);
 *     void (* skip) (void * user, int n);
 *     int (* eof) (void * user);
 * }}</pre>
 */
@NativeType("struct stbi_io_callbacks")
public class STBIIOCallbacks extends Struct<STBIIOCallbacks> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        READ,
        SKIP,
        EOF;

    static {
        java.util.Objects.requireNonNull(STBIReadCallback.$);
        java.util.Objects.requireNonNull(STBISkipCallback.$);
        java.util.Objects.requireNonNull(STBIEOFCallback.$);

        var layout = __struct(
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        READ = layout.offsetof(0);
        SKIP = layout.offsetof(1);
        EOF = layout.offsetof(2);
    }

    protected STBIIOCallbacks(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected STBIIOCallbacks create(long address, @Nullable ByteBuffer container) {
        return new STBIIOCallbacks(address, container);
    }

    /**
     * Creates a {@code STBIIOCallbacks} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public STBIIOCallbacks(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code read} field. */
    public @NativeType("int (*) (void *, char *, int)") STBIReadCallback read() { return nread(address()); }
    /** @return the value of the {@code skip} field. */
    public @NativeType("void (*) (void *, int)") STBISkipCallback skip() { return nskip(address()); }
    /** @return the value of the {@code eof} field. */
    public @NativeType("int (*) (void *)") STBIEOFCallback eof() { return neof(address()); }

    /** Sets the specified value to the {@code read} field. */
    public STBIIOCallbacks read(@NativeType("int (*) (void *, char *, int)") STBIReadCallback value) { nread(address(), value); return this; }
    /** Sets the specified value to the {@code skip} field. */
    public STBIIOCallbacks skip(@NativeType("void (*) (void *, int)") STBISkipCallback value) { nskip(address(), value); return this; }
    /** Sets the specified value to the {@code eof} field. */
    public STBIIOCallbacks eof(@NativeType("int (*) (void *)") STBIEOFCallback value) { neof(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public STBIIOCallbacks set(
        STBIReadCallback read,
        STBISkipCallback skip,
        STBIEOFCallback eof
    ) {
        read(read);
        skip(skip);
        eof(eof);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public STBIIOCallbacks set(STBIIOCallbacks src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code STBIIOCallbacks} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static STBIIOCallbacks malloc() {
        return new STBIIOCallbacks(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code STBIIOCallbacks} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static STBIIOCallbacks calloc() {
        return new STBIIOCallbacks(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code STBIIOCallbacks} instance allocated with {@link BufferUtils}. */
    public static STBIIOCallbacks create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new STBIIOCallbacks(memAddress(container), container);
    }

    /** Returns a new {@code STBIIOCallbacks} instance for the specified memory address. */
    public static STBIIOCallbacks create(long address) {
        return new STBIIOCallbacks(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable STBIIOCallbacks createSafe(long address) {
        return address == NULL ? null : new STBIIOCallbacks(address, null);
    }

    /**
     * Returns a new {@link STBIIOCallbacks.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBIIOCallbacks.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link STBIIOCallbacks.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static STBIIOCallbacks.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBIIOCallbacks.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static STBIIOCallbacks.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link STBIIOCallbacks.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static STBIIOCallbacks.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static STBIIOCallbacks.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code STBIIOCallbacks} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static STBIIOCallbacks malloc(MemoryStack stack) {
        return new STBIIOCallbacks(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code STBIIOCallbacks} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static STBIIOCallbacks calloc(MemoryStack stack) {
        return new STBIIOCallbacks(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link STBIIOCallbacks.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBIIOCallbacks.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link STBIIOCallbacks.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static STBIIOCallbacks.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #read() read}. */
    public static STBIReadCallback nread(long struct) { return STBIReadCallback.create(memGetAddress(struct + STBIIOCallbacks.READ)); }
    /** Unsafe version of {@link #skip() skip}. */
    public static STBISkipCallback nskip(long struct) { return STBISkipCallback.create(memGetAddress(struct + STBIIOCallbacks.SKIP)); }
    /** Unsafe version of {@link #eof() eof}. */
    public static STBIEOFCallback neof(long struct) { return STBIEOFCallback.create(memGetAddress(struct + STBIIOCallbacks.EOF)); }

    /** Unsafe version of {@link #read(STBIReadCallback) read}. */
    public static void nread(long struct, STBIReadCallback value) { memPutAddress(struct + STBIIOCallbacks.READ, value.address()); }
    /** Unsafe version of {@link #skip(STBISkipCallback) skip}. */
    public static void nskip(long struct, STBISkipCallback value) { memPutAddress(struct + STBIIOCallbacks.SKIP, value.address()); }
    /** Unsafe version of {@link #eof(STBIEOFCallback) eof}. */
    public static void neof(long struct, STBIEOFCallback value) { memPutAddress(struct + STBIIOCallbacks.EOF, value.address()); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + STBIIOCallbacks.READ));
        check(memGetAddress(struct + STBIIOCallbacks.SKIP));
        check(memGetAddress(struct + STBIIOCallbacks.EOF));
    }

    // -----------------------------------

    /** An array of {@link STBIIOCallbacks} structs. */
    public static class Buffer extends StructBuffer<STBIIOCallbacks, Buffer> implements NativeResource {

        private static final STBIIOCallbacks ELEMENT_FACTORY = STBIIOCallbacks.create(-1L);

        /**
         * Creates a new {@code STBIIOCallbacks.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link STBIIOCallbacks#SIZEOF}, and its mark will be undefined.</p>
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
        protected STBIIOCallbacks getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code read} field. */
        public @NativeType("int (*) (void *, char *, int)") STBIReadCallback read() { return STBIIOCallbacks.nread(address()); }
        /** @return the value of the {@code skip} field. */
        public @NativeType("void (*) (void *, int)") STBISkipCallback skip() { return STBIIOCallbacks.nskip(address()); }
        /** @return the value of the {@code eof} field. */
        public @NativeType("int (*) (void *)") STBIEOFCallback eof() { return STBIIOCallbacks.neof(address()); }

        /** Sets the specified value to the {@code read} field. */
        public STBIIOCallbacks.Buffer read(@NativeType("int (*) (void *, char *, int)") STBIReadCallback value) { STBIIOCallbacks.nread(address(), value); return this; }
        /** Sets the specified value to the {@code skip} field. */
        public STBIIOCallbacks.Buffer skip(@NativeType("void (*) (void *, int)") STBISkipCallback value) { STBIIOCallbacks.nskip(address(), value); return this; }
        /** Sets the specified value to the {@code eof} field. */
        public STBIIOCallbacks.Buffer eof(@NativeType("int (*) (void *)") STBIEOFCallback value) { STBIIOCallbacks.neof(address(), value); return this; }

    }

}