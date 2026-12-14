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
 * <pre><code>
 * struct drm_stats_t {
 *     unsigned long count;
 *     struct {
 *         unsigned long value;
 *         enum drm_stat_type type;
 *     } {@link data data}[15];
 * }</code></pre>
 */
public class drm_stats_t extends Struct<drm_stats_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        COUNT,
        DATA;

    static {
        Layout layout = __struct(
            __member(CLONG_SIZE),
            __array(data.SIZEOF, data.ALIGNOF, 15)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        COUNT = layout.offsetof(0);
        DATA = layout.offsetof(1);
    }

    protected drm_stats_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drm_stats_t create(long address, @Nullable ByteBuffer container) {
        return new drm_stats_t(address, container);
    }

    /**
     * Creates a {@code drm_stats_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drm_stats_t(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code count} field. */
    @NativeType("unsigned long")
    public long count() { return ncount(address()); }
    /** @return a {@link data}.Buffer view of the {@code data} field. */
    @NativeType("*[15]")
    public data.Buffer data() { return ndata(address()); }
    /** @return a {@link data} view of the struct at the specified index of the {@code data} field. */
    @NativeType("*")
    public data data(int index) { return ndata(address(), index); }

    /** Sets the specified value to the {@code count} field. */
    public drm_stats_t count(@NativeType("unsigned long") long value) { ncount(address(), value); return this; }
    /** Copies the specified {@link data.Buffer} to the {@code data} field. */
    public drm_stats_t data(@NativeType("*[15]") data.Buffer value) { ndata(address(), value); return this; }
    /** Copies the specified {@link data} at the specified index of the {@code data} field. */
    public drm_stats_t data(int index, @NativeType("*") data value) { ndata(address(), index, value); return this; }
    /** Passes the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drm_stats_t data(java.util.function.Consumer<data.Buffer> consumer) { consumer.accept(data()); return this; }
    /** Passes the element at {@code index} of the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
    public drm_stats_t data(int index, java.util.function.Consumer<data> consumer) { consumer.accept(data(index)); return this; }

    /** Initializes this struct with the specified values. */
    public drm_stats_t set(
        long count,
        data.Buffer data
    ) {
        count(count);
        data(data);

        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drm_stats_t set(drm_stats_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drm_stats_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drm_stats_t malloc() {
        return new drm_stats_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drm_stats_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drm_stats_t calloc() {
        return new drm_stats_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drm_stats_t} instance allocated with {@link BufferUtils}. */
    public static drm_stats_t create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drm_stats_t(memAddress(container), container);
    }

    /** Returns a new {@code drm_stats_t} instance for the specified memory address. */
    public static drm_stats_t create(long address) {
        return new drm_stats_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drm_stats_t createSafe(long address) {
        return address == NULL ? null : new drm_stats_t(address, null);
    }

    /**
     * Returns a new {@link drm_stats_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_stats_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drm_stats_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drm_stats_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_stats_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drm_stats_t.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drm_stats_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drm_stats_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drm_stats_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drm_stats_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_stats_t malloc(MemoryStack stack) {
        return new drm_stats_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drm_stats_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drm_stats_t calloc(MemoryStack stack) {
        return new drm_stats_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drm_stats_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_stats_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drm_stats_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drm_stats_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #count}. */
    public static long ncount(long struct) { return memGetCLong(struct + drm_stats_t.COUNT); }
    /** Unsafe version of {@link #data}. */
    public static data.Buffer ndata(long struct) { return data.create(struct + drm_stats_t.DATA, 15); }
    /** Unsafe version of {@link #data(int) data}. */
    public static data ndata(long struct, int index) {
        return data.create(struct + drm_stats_t.DATA + check(index, 15) * data.SIZEOF);
    }

    /** Unsafe version of {@link #count(long) count}. */
    public static void ncount(long struct, long value) { memPutCLong(struct + drm_stats_t.COUNT, value); }
    /** Unsafe version of {@link #data(data.Buffer) data}. */
    public static void ndata(long struct, data.Buffer value) {
        if (CHECKS) { checkGT(value, 15); }
        memCopy(value.address(), struct + drm_stats_t.DATA, value.remaining() * data.SIZEOF);
    }
    /** Unsafe version of {@link #data(int, data) data}. */
    public static void ndata(long struct, int index, data value) {
        memCopy(value.address(), struct + drm_stats_t.DATA + check(index, 15) * data.SIZEOF, data.SIZEOF);
    }

    // -----------------------------------

    /** An array of {@link drm_stats_t} structs. */
    public static class Buffer extends StructBuffer<drm_stats_t, Buffer> implements NativeResource {

        private static final drm_stats_t ELEMENT_FACTORY = drm_stats_t.create(-1L);

        /**
         * Creates a new {@code drm_stats_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drm_stats_t#SIZEOF}, and its mark will be undefined.</p>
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
        protected drm_stats_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code count} field. */
        @NativeType("unsigned long")
        public long count() { return drm_stats_t.ncount(address()); }
        /** @return a {@link data}.Buffer view of the {@code data} field. */
        @NativeType("*[15]")
        public data.Buffer data() { return drm_stats_t.ndata(address()); }
        /** @return a {@link data} view of the struct at the specified index of the {@code data} field. */
        @NativeType("*")
        public data data(int index) { return drm_stats_t.ndata(address(), index); }

        /** Sets the specified value to the {@code count} field. */
        public drm_stats_t.Buffer count(@NativeType("unsigned long") long value) { drm_stats_t.ncount(address(), value); return this; }
        /** Copies the specified {@link data.Buffer} to the {@code data} field. */
        public drm_stats_t.Buffer data(@NativeType("*[15]") data.Buffer value) { drm_stats_t.ndata(address(), value); return this; }
        /** Copies the specified {@link data} at the specified index of the {@code data} field. */
        public drm_stats_t.Buffer data(int index, @NativeType("*") data value) { drm_stats_t.ndata(address(), index, value); return this; }
        /** Passes the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drm_stats_t.Buffer data(java.util.function.Consumer<data.Buffer> consumer) { consumer.accept(data()); return this; }
        /** Passes the element at {@code index} of the {@code data} field to the specified {@link java.util.function.Consumer Consumer}. */
        public drm_stats_t.Buffer data(int index, java.util.function.Consumer<data> consumer) { consumer.accept(data(index)); return this; }

    }

    /**
     * <pre>{@code
     * struct {
     *     unsigned long value;
     *     enum drm_stat_type type;
     * }}</pre>
     */
    @NativeType("struct")
    public static class data extends Struct<data> implements NativeResource {
    
        /** The struct size in bytes. */
        public static final int SIZEOF;
    
        /** The struct alignment in bytes. */
        public static final int ALIGNOF;
    
        /** The struct member offsets. */
        public static final int
            VALUE,
            TYPE;
    
        static {
            Layout layout = __struct(
                __member(CLONG_SIZE),
                __member(4)
            );
    
            SIZEOF = layout.getSize();
            ALIGNOF = layout.getAlignment();
    
            VALUE = layout.offsetof(0);
            TYPE = layout.offsetof(1);
        }
    
        protected data(long address, @Nullable ByteBuffer container) {
            super(address, container);
        }
    
        @Override
        protected data create(long address, @Nullable ByteBuffer container) {
            return new data(address, container);
        }
    
        /**
         * Creates a {@code data} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
         * visible to the struct instance and vice versa.
         *
         * <p>The created instance holds a strong reference to the container object.</p>
         */
        public data(ByteBuffer container) {
            super(memAddress(container), __checkContainer(container, SIZEOF));
        }
    
        @Override
        public int sizeof() { return SIZEOF; }
    
        /** @return the value of the {@code value} field. */
        @NativeType("unsigned long")
        public long value() { return nvalue(address()); }
        /** @return the value of the {@code type} field. */
        @NativeType("enum drm_stat_type")
        public int type() { return ntype(address()); }
    
        /** Sets the specified value to the {@code value} field. */
        public data value(@NativeType("unsigned long") long value) { nvalue(address(), value); return this; }
        /** Sets the specified value to the {@code type} field. */
        public data type(@NativeType("enum drm_stat_type") int value) { ntype(address(), value); return this; }
    
        /** Initializes this struct with the specified values. */
        public data set(
            long value,
            int type
        ) {
            value(value);
            type(type);
    
            return this;
        }
    
        /**
         * Copies the specified struct data to this struct.
         *
         * @param src the source struct
         *
         * @return this struct
         */
        public data set(data src) {
            memCopy(src.address(), address(), SIZEOF);
            return this;
        }
    
        // -----------------------------------
    
        /** Returns a new {@code data} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
        public static data malloc() {
            return new data(nmemAllocChecked(SIZEOF), null);
        }
    
        /** Returns a new {@code data} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
        public static data calloc() {
            return new data(nmemCallocChecked(1, SIZEOF), null);
        }
    
        /** Returns a new {@code data} instance allocated with {@link BufferUtils}. */
        public static data create() {
            ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
            return new data(memAddress(container), container);
        }
    
        /** Returns a new {@code data} instance for the specified memory address. */
        public static data create(long address) {
            return new data(address, null);
        }
    
        /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
        public static @Nullable data createSafe(long address) {
            return address == NULL ? null : new data(address, null);
        }
    
        /**
         * Returns a new {@link data.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
         *
         * @param capacity the buffer capacity
         */
        public static data.Buffer malloc(int capacity) {
            return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
        }
    
        /**
         * Returns a new {@link data.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
         *
         * @param capacity the buffer capacity
         */
        public static data.Buffer calloc(int capacity) {
            return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
        }
    
        /**
         * Returns a new {@link data.Buffer} instance allocated with {@link BufferUtils}.
         *
         * @param capacity the buffer capacity
         */
        public static data.Buffer create(int capacity) {
            ByteBuffer container = __create(capacity, SIZEOF);
            return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
        }
    
        /**
         * Create a {@link data.Buffer} instance at the specified memory.
         *
         * @param address  the memory address
         * @param capacity the buffer capacity
         */
        public static data.Buffer create(long address, int capacity) {
            return new Buffer(address, capacity);
        }
    
        /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
        public static data.@Nullable Buffer createSafe(long address, int capacity) {
            return address == NULL ? null : new Buffer(address, capacity);
        }
    
        /**
         * Returns a new {@code data} instance allocated on the specified {@link MemoryStack}.
         *
         * @param stack the stack from which to allocate
         */
        public static data malloc(MemoryStack stack) {
            return new data(stack.nmalloc(ALIGNOF, SIZEOF), null);
        }
    
        /**
         * Returns a new {@code data} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
         *
         * @param stack the stack from which to allocate
         */
        public static data calloc(MemoryStack stack) {
            return new data(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
        }
    
        /**
         * Returns a new {@link data.Buffer} instance allocated on the specified {@link MemoryStack}.
         *
         * @param stack    the stack from which to allocate
         * @param capacity the buffer capacity
         */
        public static data.Buffer malloc(int capacity, MemoryStack stack) {
            return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
        }
    
        /**
         * Returns a new {@link data.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
         *
         * @param stack    the stack from which to allocate
         * @param capacity the buffer capacity
         */
        public static data.Buffer calloc(int capacity, MemoryStack stack) {
            return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
        }
    
        // -----------------------------------
    
        /** Unsafe version of {@link #value}. */
        public static long nvalue(long struct) { return memGetCLong(struct + data.VALUE); }
        /** Unsafe version of {@link #type}. */
        public static int ntype(long struct) { return memGetInt(struct + data.TYPE); }
    
        /** Unsafe version of {@link #value(long) value}. */
        public static void nvalue(long struct, long value) { memPutCLong(struct + data.VALUE, value); }
        /** Unsafe version of {@link #type(int) type}. */
        public static void ntype(long struct, int value) { memPutInt(struct + data.TYPE, value); }
    
        // -----------------------------------
    
        /** An array of {@link data} structs. */
        public static class Buffer extends StructBuffer<data, Buffer> implements NativeResource {
    
            private static final data ELEMENT_FACTORY = data.create(-1L);
    
            /**
             * Creates a new {@code data.Buffer} instance backed by the specified container.
             *
             * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
             * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
             * by {@link data#SIZEOF}, and its mark will be undefined.</p>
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
            protected data getElementFactory() {
                return ELEMENT_FACTORY;
            }
    
            /** @return the value of the {@code value} field. */
            @NativeType("unsigned long")
            public long value() { return data.nvalue(address()); }
            /** @return the value of the {@code type} field. */
            @NativeType("enum drm_stat_type")
            public int type() { return data.ntype(address()); }
    
            /** Sets the specified value to the {@code value} field. */
            public data.Buffer value(@NativeType("unsigned long") long value) { data.nvalue(address(), value); return this; }
            /** Sets the specified value to the {@code type} field. */
            public data.Buffer type(@NativeType("enum drm_stat_type") int value) { data.ntype(address(), value); return this; }
    
        }
    
    }

}