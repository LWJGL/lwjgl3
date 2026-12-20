/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.hwloc;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre>{@code
 * struct hwloc_topology_discovery_support {
 *     unsigned char pu;
 *     unsigned char numa;
 *     unsigned char numa_memory;
 *     unsigned char disallowed_pu;
 *     unsigned char disallowed_numa;
 *     unsigned char cpukind_efficiency;
 *     unsigned char pu_hw_id;
 * }}</pre>
 */
@NativeType("struct hwloc_topology_discovery_support")
public class hwloc_topology_discovery_support extends Struct<hwloc_topology_discovery_support> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        PU,
        NUMA,
        NUMA_MEMORY,
        DISALLOWED_PU,
        DISALLOWED_NUMA,
        CPUKIND_EFFICIENCY,
        PU_HW_ID;

    static {
        var layout = __struct(
            __member(1),
            __member(1),
            __member(1),
            __member(1),
            __member(1),
            __member(1),
            __member(1)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        PU = layout.offsetof(0);
        NUMA = layout.offsetof(1);
        NUMA_MEMORY = layout.offsetof(2);
        DISALLOWED_PU = layout.offsetof(3);
        DISALLOWED_NUMA = layout.offsetof(4);
        CPUKIND_EFFICIENCY = layout.offsetof(5);
        PU_HW_ID = layout.offsetof(6);
    }

    protected hwloc_topology_discovery_support(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected hwloc_topology_discovery_support create(long address, @Nullable ByteBuffer container) {
        return new hwloc_topology_discovery_support(address, container);
    }

    /**
     * Creates a {@code hwloc_topology_discovery_support} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public hwloc_topology_discovery_support(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code pu} field. */
    public @NativeType("unsigned char") boolean pu() { return npu(address()); }
    /** @return the value of the {@code numa} field. */
    public @NativeType("unsigned char") boolean numa() { return nnuma(address()); }
    /** @return the value of the {@code numa_memory} field. */
    public @NativeType("unsigned char") boolean numa_memory() { return nnuma_memory(address()); }
    /** @return the value of the {@code disallowed_pu} field. */
    public @NativeType("unsigned char") boolean disallowed_pu() { return ndisallowed_pu(address()); }
    /** @return the value of the {@code disallowed_numa} field. */
    public @NativeType("unsigned char") boolean disallowed_numa() { return ndisallowed_numa(address()); }
    /** @return the value of the {@code cpukind_efficiency} field. */
    public @NativeType("unsigned char") boolean cpukind_efficiency() { return ncpukind_efficiency(address()); }
    /** @return the value of the {@code pu_hw_id} field. */
    public @NativeType("unsigned char") boolean pu_hw_id() { return npu_hw_id(address()); }

    // -----------------------------------

    /** Returns a new {@code hwloc_topology_discovery_support} instance for the specified memory address. */
    public static hwloc_topology_discovery_support create(long address) {
        return new hwloc_topology_discovery_support(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable hwloc_topology_discovery_support createSafe(long address) {
        return address == NULL ? null : new hwloc_topology_discovery_support(address, null);
    }

    /**
     * Create a {@link hwloc_topology_discovery_support.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static hwloc_topology_discovery_support.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static hwloc_topology_discovery_support.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #pu() pu}. */
    public static boolean npu(long struct) { return memGetByte(struct + hwloc_topology_discovery_support.PU) != 0; }
    /** Unsafe version of {@link #numa() numa}. */
    public static boolean nnuma(long struct) { return memGetByte(struct + hwloc_topology_discovery_support.NUMA) != 0; }
    /** Unsafe version of {@link #numa_memory() numa_memory}. */
    public static boolean nnuma_memory(long struct) { return memGetByte(struct + hwloc_topology_discovery_support.NUMA_MEMORY) != 0; }
    /** Unsafe version of {@link #disallowed_pu() disallowed_pu}. */
    public static boolean ndisallowed_pu(long struct) { return memGetByte(struct + hwloc_topology_discovery_support.DISALLOWED_PU) != 0; }
    /** Unsafe version of {@link #disallowed_numa() disallowed_numa}. */
    public static boolean ndisallowed_numa(long struct) { return memGetByte(struct + hwloc_topology_discovery_support.DISALLOWED_NUMA) != 0; }
    /** Unsafe version of {@link #cpukind_efficiency() cpukind_efficiency}. */
    public static boolean ncpukind_efficiency(long struct) { return memGetByte(struct + hwloc_topology_discovery_support.CPUKIND_EFFICIENCY) != 0; }
    /** Unsafe version of {@link #pu_hw_id() pu_hw_id}. */
    public static boolean npu_hw_id(long struct) { return memGetByte(struct + hwloc_topology_discovery_support.PU_HW_ID) != 0; }

    // -----------------------------------

    /** An array of {@link hwloc_topology_discovery_support} structs. */
    public static class Buffer extends StructBuffer<hwloc_topology_discovery_support, Buffer> {

        private static final hwloc_topology_discovery_support ELEMENT_FACTORY = hwloc_topology_discovery_support.create(-1L);

        /**
         * Creates a new {@code hwloc_topology_discovery_support.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link hwloc_topology_discovery_support#SIZEOF}, and its mark will be undefined.</p>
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
        protected hwloc_topology_discovery_support getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code pu} field. */
        public @NativeType("unsigned char") boolean pu() { return hwloc_topology_discovery_support.npu(address()); }
        /** @return the value of the {@code numa} field. */
        public @NativeType("unsigned char") boolean numa() { return hwloc_topology_discovery_support.nnuma(address()); }
        /** @return the value of the {@code numa_memory} field. */
        public @NativeType("unsigned char") boolean numa_memory() { return hwloc_topology_discovery_support.nnuma_memory(address()); }
        /** @return the value of the {@code disallowed_pu} field. */
        public @NativeType("unsigned char") boolean disallowed_pu() { return hwloc_topology_discovery_support.ndisallowed_pu(address()); }
        /** @return the value of the {@code disallowed_numa} field. */
        public @NativeType("unsigned char") boolean disallowed_numa() { return hwloc_topology_discovery_support.ndisallowed_numa(address()); }
        /** @return the value of the {@code cpukind_efficiency} field. */
        public @NativeType("unsigned char") boolean cpukind_efficiency() { return hwloc_topology_discovery_support.ncpukind_efficiency(address()); }
        /** @return the value of the {@code pu_hw_id} field. */
        public @NativeType("unsigned char") boolean pu_hw_id() { return hwloc_topology_discovery_support.npu_hw_id(address()); }

    }

}