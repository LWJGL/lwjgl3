/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.nuklear.Nuklear.NK_MAX_NUMBER_BUFFER;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct nk_property_state {
 *     int active;
 *     int prev;
 *     char buffer[NK_MAX_NUMBER_BUFFER];
 *     int length;
 *     int cursor;
 *     int select_start;
 *     int select_end;
 *     nk_hash name;
 *     unsigned int seq;
 *     unsigned int old;
 *     int state;
 *     int prev_state;
 *     nk_hash prev_name;
 *     char prev_buffer[NK_MAX_NUMBER_BUFFER];
 *     int prev_length;
 * }}</pre>
 */
@NativeType("struct nk_property_state")
public class NkPropertyState extends Struct<NkPropertyState> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        ACTIVE,
        PREV,
        BUFFER,
        LENGTH,
        CURSOR,
        SELECT_START,
        SELECT_END,
        NAME,
        SEQ,
        OLD,
        STATE,
        PREV_STATE,
        PREV_NAME,
        PREV_BUFFER,
        PREV_LENGTH;

    static {
        var layout = __struct(
            __member(4),
            __member(4),
            __array(1, NK_MAX_NUMBER_BUFFER),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __member(4),
            __array(1, NK_MAX_NUMBER_BUFFER),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        ACTIVE = layout.offsetof(0);
        PREV = layout.offsetof(1);
        BUFFER = layout.offsetof(2);
        LENGTH = layout.offsetof(3);
        CURSOR = layout.offsetof(4);
        SELECT_START = layout.offsetof(5);
        SELECT_END = layout.offsetof(6);
        NAME = layout.offsetof(7);
        SEQ = layout.offsetof(8);
        OLD = layout.offsetof(9);
        STATE = layout.offsetof(10);
        PREV_STATE = layout.offsetof(11);
        PREV_NAME = layout.offsetof(12);
        PREV_BUFFER = layout.offsetof(13);
        PREV_LENGTH = layout.offsetof(14);
    }

    protected NkPropertyState(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected NkPropertyState create(long address, @Nullable ByteBuffer container) {
        return new NkPropertyState(address, container);
    }

    /**
     * Creates a {@code NkPropertyState} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public NkPropertyState(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code active} field. */
    public int active() { return nactive(address()); }
    /** @return the value of the {@code prev} field. */
    public int prev() { return nprev(address()); }
    /** @return a {@link ByteBuffer} view of the {@code buffer} field. */
    public @NativeType("char[NK_MAX_NUMBER_BUFFER]") ByteBuffer buffer() { return nbuffer(address()); }
    /** @return the value at the specified index of the {@code buffer} field. */
    public @NativeType("char") byte buffer(int index) { return nbuffer(address(), index); }
    /** @return the value of the {@code length} field. */
    public int length() { return nlength(address()); }
    /** @return the value of the {@code cursor} field. */
    public int cursor() { return ncursor(address()); }
    /** @return the value of the {@code select_start} field. */
    public int select_start() { return nselect_start(address()); }
    /** @return the value of the {@code select_end} field. */
    public int select_end() { return nselect_end(address()); }
    /** @return the value of the {@code name} field. */
    public @NativeType("nk_hash") int name() { return nname(address()); }
    /** @return the value of the {@code seq} field. */
    public @NativeType("unsigned int") int seq() { return nseq(address()); }
    /** @return the value of the {@code old} field. */
    public @NativeType("unsigned int") int old() { return nold(address()); }
    /** @return the value of the {@code state} field. */
    public int state() { return nstate(address()); }
    /** @return the value of the {@code prev_state} field. */
    public int prev_state() { return nprev_state(address()); }
    /** @return the value of the {@code prev_name} field. */
    public @NativeType("nk_hash") int prev_name() { return nprev_name(address()); }
    /** @return a {@link ByteBuffer} view of the {@code prev_buffer} field. */
    public @NativeType("char[NK_MAX_NUMBER_BUFFER]") ByteBuffer prev_buffer() { return nprev_buffer(address()); }
    /** @return the value at the specified index of the {@code prev_buffer} field. */
    public @NativeType("char") byte prev_buffer(int index) { return nprev_buffer(address(), index); }
    /** @return the value of the {@code prev_length} field. */
    public int prev_length() { return nprev_length(address()); }

    // -----------------------------------

    /** Returns a new {@code NkPropertyState} instance for the specified memory address. */
    public static NkPropertyState create(long address) {
        return new NkPropertyState(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable NkPropertyState createSafe(long address) {
        return address == NULL ? null : new NkPropertyState(address, null);
    }

    /**
     * Create a {@link NkPropertyState.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static NkPropertyState.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static NkPropertyState.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #active() active}. */
    public static int nactive(long struct) { return memGetInt(struct + NkPropertyState.ACTIVE); }
    /** Unsafe version of {@link #prev() prev}. */
    public static int nprev(long struct) { return memGetInt(struct + NkPropertyState.PREV); }
    /** Unsafe version of {@link #buffer() buffer}. */
    public static ByteBuffer nbuffer(long struct) { return memByteBuffer(struct + NkPropertyState.BUFFER, NK_MAX_NUMBER_BUFFER); }
    /** Unsafe version of {@link #buffer(int) buffer}. */
    public static byte nbuffer(long struct, int index) { return memGetByte(struct + NkPropertyState.BUFFER + check(index, NK_MAX_NUMBER_BUFFER) * 1); }
    /** Unsafe version of {@link #length() length}. */
    public static int nlength(long struct) { return memGetInt(struct + NkPropertyState.LENGTH); }
    /** Unsafe version of {@link #cursor() cursor}. */
    public static int ncursor(long struct) { return memGetInt(struct + NkPropertyState.CURSOR); }
    /** Unsafe version of {@link #select_start() select_start}. */
    public static int nselect_start(long struct) { return memGetInt(struct + NkPropertyState.SELECT_START); }
    /** Unsafe version of {@link #select_end() select_end}. */
    public static int nselect_end(long struct) { return memGetInt(struct + NkPropertyState.SELECT_END); }
    /** Unsafe version of {@link #name() name}. */
    public static int nname(long struct) { return memGetInt(struct + NkPropertyState.NAME); }
    /** Unsafe version of {@link #seq() seq}. */
    public static int nseq(long struct) { return memGetInt(struct + NkPropertyState.SEQ); }
    /** Unsafe version of {@link #old() old}. */
    public static int nold(long struct) { return memGetInt(struct + NkPropertyState.OLD); }
    /** Unsafe version of {@link #state() state}. */
    public static int nstate(long struct) { return memGetInt(struct + NkPropertyState.STATE); }
    /** Unsafe version of {@link #prev_state() prev_state}. */
    public static int nprev_state(long struct) { return memGetInt(struct + NkPropertyState.PREV_STATE); }
    /** Unsafe version of {@link #prev_name() prev_name}. */
    public static int nprev_name(long struct) { return memGetInt(struct + NkPropertyState.PREV_NAME); }
    /** Unsafe version of {@link #prev_buffer() prev_buffer}. */
    public static ByteBuffer nprev_buffer(long struct) { return memByteBuffer(struct + NkPropertyState.PREV_BUFFER, NK_MAX_NUMBER_BUFFER); }
    /** Unsafe version of {@link #prev_buffer(int) prev_buffer}. */
    public static byte nprev_buffer(long struct, int index) { return memGetByte(struct + NkPropertyState.PREV_BUFFER + check(index, NK_MAX_NUMBER_BUFFER) * 1); }
    /** Unsafe version of {@link #prev_length() prev_length}. */
    public static int nprev_length(long struct) { return memGetInt(struct + NkPropertyState.PREV_LENGTH); }

    // -----------------------------------

    /** An array of {@link NkPropertyState} structs. */
    public static class Buffer extends StructBuffer<NkPropertyState, Buffer> {

        private static final NkPropertyState ELEMENT_FACTORY = NkPropertyState.create(-1L);

        /**
         * Creates a new {@code NkPropertyState.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link NkPropertyState#SIZEOF}, and its mark will be undefined.</p>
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
        protected NkPropertyState getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code active} field. */
        public int active() { return NkPropertyState.nactive(address()); }
        /** @return the value of the {@code prev} field. */
        public int prev() { return NkPropertyState.nprev(address()); }
        /** @return a {@link ByteBuffer} view of the {@code buffer} field. */
        public @NativeType("char[NK_MAX_NUMBER_BUFFER]") ByteBuffer buffer() { return NkPropertyState.nbuffer(address()); }
        /** @return the value at the specified index of the {@code buffer} field. */
        public @NativeType("char") byte buffer(int index) { return NkPropertyState.nbuffer(address(), index); }
        /** @return the value of the {@code length} field. */
        public int length() { return NkPropertyState.nlength(address()); }
        /** @return the value of the {@code cursor} field. */
        public int cursor() { return NkPropertyState.ncursor(address()); }
        /** @return the value of the {@code select_start} field. */
        public int select_start() { return NkPropertyState.nselect_start(address()); }
        /** @return the value of the {@code select_end} field. */
        public int select_end() { return NkPropertyState.nselect_end(address()); }
        /** @return the value of the {@code name} field. */
        public @NativeType("nk_hash") int name() { return NkPropertyState.nname(address()); }
        /** @return the value of the {@code seq} field. */
        public @NativeType("unsigned int") int seq() { return NkPropertyState.nseq(address()); }
        /** @return the value of the {@code old} field. */
        public @NativeType("unsigned int") int old() { return NkPropertyState.nold(address()); }
        /** @return the value of the {@code state} field. */
        public int state() { return NkPropertyState.nstate(address()); }
        /** @return the value of the {@code prev_state} field. */
        public int prev_state() { return NkPropertyState.nprev_state(address()); }
        /** @return the value of the {@code prev_name} field. */
        public @NativeType("nk_hash") int prev_name() { return NkPropertyState.nprev_name(address()); }
        /** @return a {@link ByteBuffer} view of the {@code prev_buffer} field. */
        public @NativeType("char[NK_MAX_NUMBER_BUFFER]") ByteBuffer prev_buffer() { return NkPropertyState.nprev_buffer(address()); }
        /** @return the value at the specified index of the {@code prev_buffer} field. */
        public @NativeType("char") byte prev_buffer(int index) { return NkPropertyState.nprev_buffer(address(), index); }
        /** @return the value of the {@code prev_length} field. */
        public int prev_length() { return NkPropertyState.nprev_length(address()); }

    }

}