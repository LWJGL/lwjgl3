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
 * struct drmDevice {
 *     char ** nodes;
 *     int available_nodes;
 *     int bustype;
 *     union {
 *         drmPciBusInfoPtr pci;
 *         drmUsbBusInfoPtr usb;
 *         drmPlatformBusInfoPtr platform;
 *         drmHost1xBusInfoPtr host1x;
 *         drmFauxBusInfoPtr faux;
 *     } businfo;
 *     union {
 *         drmPciDeviceInfoPtr pci;
 *         drmUsbDeviceInfoPtr usb;
 *         drmPlatformDeviceInfoPtr platform;
 *         drmHost1xDeviceInfoPtr host1x;
 *     } deviceinfo;
 * }}</pre>
 */
public class drmDevice extends Struct<drmDevice> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        NODES,
        AVAILABLE_NODES,
        BUSTYPE,
        BUSINFO,
            BUSINFO_PCI,
            BUSINFO_USB,
            BUSINFO_PLATFORM,
            BUSINFO_HOST1X,
            BUSINFO_FAUX,
        DEVICEINFO,
            DEVICEINFO_PCI,
            DEVICEINFO_USB,
            DEVICEINFO_PLATFORM,
            DEVICEINFO_HOST1X;

    static {
        Layout layout = __struct(
            __member(POINTER_SIZE),
            __member(4),
            __member(4),
            __union(
                __member(POINTER_SIZE),
                __member(POINTER_SIZE),
                __member(POINTER_SIZE),
                __member(POINTER_SIZE),
                __member(POINTER_SIZE)
            ),
            __union(
                __member(POINTER_SIZE),
                __member(POINTER_SIZE),
                __member(POINTER_SIZE),
                __member(POINTER_SIZE)
            )
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        NODES = layout.offsetof(0);
        AVAILABLE_NODES = layout.offsetof(1);
        BUSTYPE = layout.offsetof(2);
        BUSINFO = layout.offsetof(3);
            BUSINFO_PCI = layout.offsetof(4);
            BUSINFO_USB = layout.offsetof(5);
            BUSINFO_PLATFORM = layout.offsetof(6);
            BUSINFO_HOST1X = layout.offsetof(7);
            BUSINFO_FAUX = layout.offsetof(8);
        DEVICEINFO = layout.offsetof(9);
            DEVICEINFO_PCI = layout.offsetof(10);
            DEVICEINFO_USB = layout.offsetof(11);
            DEVICEINFO_PLATFORM = layout.offsetof(12);
            DEVICEINFO_HOST1X = layout.offsetof(13);
    }

    protected drmDevice(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected drmDevice create(long address, @Nullable ByteBuffer container) {
        return new drmDevice(address, container);
    }

    /**
     * Creates a {@code drmDevice} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public drmDevice(ByteBuffer container) {
        super(memAddress(container), __checkContainer(container, SIZEOF));
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return a {@link PointerBuffer} view of the data pointed to by the {@code nodes} field. */
    @NativeType("char **")
    public PointerBuffer nodes(int capacity) { return nnodes(address(), capacity); }
    /** @return the value of the {@code available_nodes} field. */
    public int available_nodes() { return navailable_nodes(address()); }
    /** @return the value of the {@code bustype} field. */
    public int bustype() { return nbustype(address()); }
    /** @return the value of the {@code businfo.pci} field. */
    @NativeType("drmPciBusInfoPtr")
    public long businfo_pci() { return nbusinfo_pci(address()); }
    /** @return the value of the {@code businfo.usb} field. */
    @NativeType("drmUsbBusInfoPtr")
    public long businfo_usb() { return nbusinfo_usb(address()); }
    /** @return the value of the {@code businfo.platform} field. */
    @NativeType("drmPlatformBusInfoPtr")
    public long businfo_platform() { return nbusinfo_platform(address()); }
    /** @return the value of the {@code businfo.host1x} field. */
    @NativeType("drmHost1xBusInfoPtr")
    public long businfo_host1x() { return nbusinfo_host1x(address()); }
    /** @return the value of the {@code businfo.faux} field. */
    @NativeType("drmFauxBusInfoPtr")
    public long businfo_faux() { return nbusinfo_faux(address()); }
    /** @return the value of the {@code deviceinfo.pci} field. */
    @NativeType("drmPciDeviceInfoPtr")
    public long deviceinfo_pci() { return ndeviceinfo_pci(address()); }
    /** @return the value of the {@code deviceinfo.usb} field. */
    @NativeType("drmUsbDeviceInfoPtr")
    public long deviceinfo_usb() { return ndeviceinfo_usb(address()); }
    /** @return the value of the {@code deviceinfo.platform} field. */
    @NativeType("drmPlatformDeviceInfoPtr")
    public long deviceinfo_platform() { return ndeviceinfo_platform(address()); }
    /** @return the value of the {@code deviceinfo.host1x} field. */
    @NativeType("drmHost1xDeviceInfoPtr")
    public long deviceinfo_host1x() { return ndeviceinfo_host1x(address()); }

    /** Sets the address of the specified {@link PointerBuffer} to the {@code nodes} field. */
    public drmDevice nodes(@NativeType("char **") PointerBuffer value) { nnodes(address(), value); return this; }
    /** Sets the specified value to the {@code available_nodes} field. */
    public drmDevice available_nodes(int value) { navailable_nodes(address(), value); return this; }
    /** Sets the specified value to the {@code bustype} field. */
    public drmDevice bustype(int value) { nbustype(address(), value); return this; }
    /** Sets the specified value to the {@code pci} field. */
    public drmDevice businfo_pci(@NativeType("drmPciBusInfoPtr") long value) { nbusinfo_pci(address(), value); return this; }
    /** Sets the specified value to the {@code usb} field. */
    public drmDevice businfo_usb(@NativeType("drmUsbBusInfoPtr") long value) { nbusinfo_usb(address(), value); return this; }
    /** Sets the specified value to the {@code platform} field. */
    public drmDevice businfo_platform(@NativeType("drmPlatformBusInfoPtr") long value) { nbusinfo_platform(address(), value); return this; }
    /** Sets the specified value to the {@code host1x} field. */
    public drmDevice businfo_host1x(@NativeType("drmHost1xBusInfoPtr") long value) { nbusinfo_host1x(address(), value); return this; }
    /** Sets the specified value to the {@code faux} field. */
    public drmDevice businfo_faux(@NativeType("drmFauxBusInfoPtr") long value) { nbusinfo_faux(address(), value); return this; }
    /** Sets the specified value to the {@code pci} field. */
    public drmDevice deviceinfo_pci(@NativeType("drmPciDeviceInfoPtr") long value) { ndeviceinfo_pci(address(), value); return this; }
    /** Sets the specified value to the {@code usb} field. */
    public drmDevice deviceinfo_usb(@NativeType("drmUsbDeviceInfoPtr") long value) { ndeviceinfo_usb(address(), value); return this; }
    /** Sets the specified value to the {@code platform} field. */
    public drmDevice deviceinfo_platform(@NativeType("drmPlatformDeviceInfoPtr") long value) { ndeviceinfo_platform(address(), value); return this; }
    /** Sets the specified value to the {@code host1x} field. */
    public drmDevice deviceinfo_host1x(@NativeType("drmHost1xDeviceInfoPtr") long value) { ndeviceinfo_host1x(address(), value); return this; }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public drmDevice set(drmDevice src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code drmDevice} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static drmDevice malloc() {
        return new drmDevice(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code drmDevice} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static drmDevice calloc() {
        return new drmDevice(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code drmDevice} instance allocated with {@link BufferUtils}. */
    public static drmDevice create() {
        ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
        return new drmDevice(memAddress(container), container);
    }

    /** Returns a new {@code drmDevice} instance for the specified memory address. */
    public static drmDevice create(long address) {
        return new drmDevice(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable drmDevice createSafe(long address) {
        return address == NULL ? null : new drmDevice(address, null);
    }

    /**
     * Returns a new {@link drmDevice.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmDevice.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link drmDevice.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static drmDevice.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmDevice.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static drmDevice.Buffer create(int capacity) {
        ByteBuffer container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link drmDevice.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static drmDevice.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static drmDevice.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code drmDevice} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static drmDevice malloc(MemoryStack stack) {
        return new drmDevice(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code drmDevice} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static drmDevice calloc(MemoryStack stack) {
        return new drmDevice(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link drmDevice.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmDevice.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link drmDevice.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static drmDevice.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #nodes(int) nodes}. */
    public static PointerBuffer nnodes(long struct, int capacity) { return memPointerBuffer(memGetAddress(struct + drmDevice.NODES), capacity); }
    /** Unsafe version of {@link #available_nodes}. */
    public static int navailable_nodes(long struct) { return memGetInt(struct + drmDevice.AVAILABLE_NODES); }
    /** Unsafe version of {@link #bustype}. */
    public static int nbustype(long struct) { return memGetInt(struct + drmDevice.BUSTYPE); }
    /** Unsafe version of {@link #businfo_pci}. */
    public static long nbusinfo_pci(long struct) { return memGetAddress(struct + drmDevice.BUSINFO_PCI); }
    /** Unsafe version of {@link #businfo_usb}. */
    public static long nbusinfo_usb(long struct) { return memGetAddress(struct + drmDevice.BUSINFO_USB); }
    /** Unsafe version of {@link #businfo_platform}. */
    public static long nbusinfo_platform(long struct) { return memGetAddress(struct + drmDevice.BUSINFO_PLATFORM); }
    /** Unsafe version of {@link #businfo_host1x}. */
    public static long nbusinfo_host1x(long struct) { return memGetAddress(struct + drmDevice.BUSINFO_HOST1X); }
    /** Unsafe version of {@link #businfo_faux}. */
    public static long nbusinfo_faux(long struct) { return memGetAddress(struct + drmDevice.BUSINFO_FAUX); }
    /** Unsafe version of {@link #deviceinfo_pci}. */
    public static long ndeviceinfo_pci(long struct) { return memGetAddress(struct + drmDevice.DEVICEINFO_PCI); }
    /** Unsafe version of {@link #deviceinfo_usb}. */
    public static long ndeviceinfo_usb(long struct) { return memGetAddress(struct + drmDevice.DEVICEINFO_USB); }
    /** Unsafe version of {@link #deviceinfo_platform}. */
    public static long ndeviceinfo_platform(long struct) { return memGetAddress(struct + drmDevice.DEVICEINFO_PLATFORM); }
    /** Unsafe version of {@link #deviceinfo_host1x}. */
    public static long ndeviceinfo_host1x(long struct) { return memGetAddress(struct + drmDevice.DEVICEINFO_HOST1X); }

    /** Unsafe version of {@link #nodes(PointerBuffer) nodes}. */
    public static void nnodes(long struct, PointerBuffer value) { memPutAddress(struct + drmDevice.NODES, memAddress(value)); }
    /** Unsafe version of {@link #available_nodes(int) available_nodes}. */
    public static void navailable_nodes(long struct, int value) { memPutInt(struct + drmDevice.AVAILABLE_NODES, value); }
    /** Unsafe version of {@link #bustype(int) bustype}. */
    public static void nbustype(long struct, int value) { memPutInt(struct + drmDevice.BUSTYPE, value); }
    /** Unsafe version of {@link #businfo_pci(long) businfo_pci}. */
    public static void nbusinfo_pci(long struct, long value) { memPutAddress(struct + drmDevice.BUSINFO_PCI, check(value)); }
    /** Unsafe version of {@link #businfo_usb(long) businfo_usb}. */
    public static void nbusinfo_usb(long struct, long value) { memPutAddress(struct + drmDevice.BUSINFO_USB, check(value)); }
    /** Unsafe version of {@link #businfo_platform(long) businfo_platform}. */
    public static void nbusinfo_platform(long struct, long value) { memPutAddress(struct + drmDevice.BUSINFO_PLATFORM, check(value)); }
    /** Unsafe version of {@link #businfo_host1x(long) businfo_host1x}. */
    public static void nbusinfo_host1x(long struct, long value) { memPutAddress(struct + drmDevice.BUSINFO_HOST1X, check(value)); }
    /** Unsafe version of {@link #businfo_faux(long) businfo_faux}. */
    public static void nbusinfo_faux(long struct, long value) { memPutAddress(struct + drmDevice.BUSINFO_FAUX, check(value)); }
    /** Unsafe version of {@link #deviceinfo_pci(long) deviceinfo_pci}. */
    public static void ndeviceinfo_pci(long struct, long value) { memPutAddress(struct + drmDevice.DEVICEINFO_PCI, check(value)); }
    /** Unsafe version of {@link #deviceinfo_usb(long) deviceinfo_usb}. */
    public static void ndeviceinfo_usb(long struct, long value) { memPutAddress(struct + drmDevice.DEVICEINFO_USB, check(value)); }
    /** Unsafe version of {@link #deviceinfo_platform(long) deviceinfo_platform}. */
    public static void ndeviceinfo_platform(long struct, long value) { memPutAddress(struct + drmDevice.DEVICEINFO_PLATFORM, check(value)); }
    /** Unsafe version of {@link #deviceinfo_host1x(long) deviceinfo_host1x}. */
    public static void ndeviceinfo_host1x(long struct, long value) { memPutAddress(struct + drmDevice.DEVICEINFO_HOST1X, check(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        check(memGetAddress(struct + drmDevice.NODES));
    }

    // -----------------------------------

    /** An array of {@link drmDevice} structs. */
    public static class Buffer extends StructBuffer<drmDevice, Buffer> implements NativeResource {

        private static final drmDevice ELEMENT_FACTORY = drmDevice.create(-1L);

        /**
         * Creates a new {@code drmDevice.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link drmDevice#SIZEOF}, and its mark will be undefined.</p>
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
        protected drmDevice getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return a {@link PointerBuffer} view of the data pointed to by the {@code nodes} field. */
        @NativeType("char **")
        public PointerBuffer nodes(int capacity) { return drmDevice.nnodes(address(), capacity); }
        /** @return the value of the {@code available_nodes} field. */
        public int available_nodes() { return drmDevice.navailable_nodes(address()); }
        /** @return the value of the {@code bustype} field. */
        public int bustype() { return drmDevice.nbustype(address()); }
        /** @return the value of the {@code businfo.pci} field. */
        @NativeType("drmPciBusInfoPtr")
        public long businfo_pci() { return drmDevice.nbusinfo_pci(address()); }
        /** @return the value of the {@code businfo.usb} field. */
        @NativeType("drmUsbBusInfoPtr")
        public long businfo_usb() { return drmDevice.nbusinfo_usb(address()); }
        /** @return the value of the {@code businfo.platform} field. */
        @NativeType("drmPlatformBusInfoPtr")
        public long businfo_platform() { return drmDevice.nbusinfo_platform(address()); }
        /** @return the value of the {@code businfo.host1x} field. */
        @NativeType("drmHost1xBusInfoPtr")
        public long businfo_host1x() { return drmDevice.nbusinfo_host1x(address()); }
        /** @return the value of the {@code businfo.faux} field. */
        @NativeType("drmFauxBusInfoPtr")
        public long businfo_faux() { return drmDevice.nbusinfo_faux(address()); }
        /** @return the value of the {@code deviceinfo.pci} field. */
        @NativeType("drmPciDeviceInfoPtr")
        public long deviceinfo_pci() { return drmDevice.ndeviceinfo_pci(address()); }
        /** @return the value of the {@code deviceinfo.usb} field. */
        @NativeType("drmUsbDeviceInfoPtr")
        public long deviceinfo_usb() { return drmDevice.ndeviceinfo_usb(address()); }
        /** @return the value of the {@code deviceinfo.platform} field. */
        @NativeType("drmPlatformDeviceInfoPtr")
        public long deviceinfo_platform() { return drmDevice.ndeviceinfo_platform(address()); }
        /** @return the value of the {@code deviceinfo.host1x} field. */
        @NativeType("drmHost1xDeviceInfoPtr")
        public long deviceinfo_host1x() { return drmDevice.ndeviceinfo_host1x(address()); }

        /** Sets the address of the specified {@link PointerBuffer} to the {@code nodes} field. */
        public drmDevice.Buffer nodes(@NativeType("char **") PointerBuffer value) { drmDevice.nnodes(address(), value); return this; }
        /** Sets the specified value to the {@code available_nodes} field. */
        public drmDevice.Buffer available_nodes(int value) { drmDevice.navailable_nodes(address(), value); return this; }
        /** Sets the specified value to the {@code bustype} field. */
        public drmDevice.Buffer bustype(int value) { drmDevice.nbustype(address(), value); return this; }
        /** Sets the specified value to the {@code pci} field. */
        public drmDevice.Buffer businfo_pci(@NativeType("drmPciBusInfoPtr") long value) { drmDevice.nbusinfo_pci(address(), value); return this; }
        /** Sets the specified value to the {@code usb} field. */
        public drmDevice.Buffer businfo_usb(@NativeType("drmUsbBusInfoPtr") long value) { drmDevice.nbusinfo_usb(address(), value); return this; }
        /** Sets the specified value to the {@code platform} field. */
        public drmDevice.Buffer businfo_platform(@NativeType("drmPlatformBusInfoPtr") long value) { drmDevice.nbusinfo_platform(address(), value); return this; }
        /** Sets the specified value to the {@code host1x} field. */
        public drmDevice.Buffer businfo_host1x(@NativeType("drmHost1xBusInfoPtr") long value) { drmDevice.nbusinfo_host1x(address(), value); return this; }
        /** Sets the specified value to the {@code faux} field. */
        public drmDevice.Buffer businfo_faux(@NativeType("drmFauxBusInfoPtr") long value) { drmDevice.nbusinfo_faux(address(), value); return this; }
        /** Sets the specified value to the {@code pci} field. */
        public drmDevice.Buffer deviceinfo_pci(@NativeType("drmPciDeviceInfoPtr") long value) { drmDevice.ndeviceinfo_pci(address(), value); return this; }
        /** Sets the specified value to the {@code usb} field. */
        public drmDevice.Buffer deviceinfo_usb(@NativeType("drmUsbDeviceInfoPtr") long value) { drmDevice.ndeviceinfo_usb(address(), value); return this; }
        /** Sets the specified value to the {@code platform} field. */
        public drmDevice.Buffer deviceinfo_platform(@NativeType("drmPlatformDeviceInfoPtr") long value) { drmDevice.ndeviceinfo_platform(address(), value); return this; }
        /** Sets the specified value to the {@code host1x} field. */
        public drmDevice.Buffer deviceinfo_host1x(@NativeType("drmHost1xDeviceInfoPtr") long value) { drmDevice.ndeviceinfo_host1x(address(), value); return this; }

    }

}