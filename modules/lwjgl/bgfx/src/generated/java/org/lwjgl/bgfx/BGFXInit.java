/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.bgfx;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct bgfx_init_t {
 *     bgfx_renderer_type_t type;
 *     bgfx_renderer_type_t backendType;
 *     uint16_t vendorId;
 *     uint16_t deviceId;
 *     uint64_t capabilities;
 *     bool debug;
 *     uint32_t diagnostics;
 *     bool profile;
 *     bool fallback;
 *     bool videoDecode;
 *     {@link BGFXPlatformData bgfx_platform_data_t} platformData;
 *     {@link BGFXSwapChain bgfx_swap_chain_t} swapChain;
 *     uint32_t reset;
 *     {@link BGFXInitLimits bgfx_init_limits_t} limits;
 *     {@link BGFXCallbackInterface bgfx_callback_interface_t} * callback;
 *     {@link BGFXAllocatorInterface bgfx_allocator_interface_t} * allocator;
 * }</code></pre>
 */
@NativeType("struct bgfx_init_t")
public class BGFXInit extends Struct<BGFXInit> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        BACKENDTYPE,
        VENDORID,
        DEVICEID,
        CAPABILITIES,
        DEBUG,
        DIAGNOSTICS,
        PROFILE,
        FALLBACK,
        VIDEODECODE,
        PLATFORMDATA,
        SWAPCHAIN,
        RESET,
        LIMITS,
        CALLBACK,
        ALLOCATOR;

    static {
        BGFXPlatformData.createSafe(NULL);
        BGFXSwapChain.createSafe(NULL);
        BGFXInitLimits.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(4),
            __member(2),
            __member(2),
            __member(8),
            __member(1),
            __member(4),
            __member(1),
            __member(1),
            __member(1),
            __member(BGFXPlatformData.SIZEOF, BGFXPlatformData.ALIGNOF),
            __member(BGFXSwapChain.SIZEOF, BGFXSwapChain.ALIGNOF),
            __member(4),
            __member(BGFXInitLimits.SIZEOF, BGFXInitLimits.ALIGNOF),
            __member(POINTER_SIZE),
            __member(POINTER_SIZE)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        BACKENDTYPE = layout.offsetof(1);
        VENDORID = layout.offsetof(2);
        DEVICEID = layout.offsetof(3);
        CAPABILITIES = layout.offsetof(4);
        DEBUG = layout.offsetof(5);
        DIAGNOSTICS = layout.offsetof(6);
        PROFILE = layout.offsetof(7);
        FALLBACK = layout.offsetof(8);
        VIDEODECODE = layout.offsetof(9);
        PLATFORMDATA = layout.offsetof(10);
        SWAPCHAIN = layout.offsetof(11);
        RESET = layout.offsetof(12);
        LIMITS = layout.offsetof(13);
        CALLBACK = layout.offsetof(14);
        ALLOCATOR = layout.offsetof(15);
    }

    protected BGFXInit(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected BGFXInit create(long address, @Nullable ByteBuffer container) {
        return new BGFXInit(address, container);
    }

    /**
     * Creates a {@code BGFXInit} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public BGFXInit(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("bgfx_renderer_type_t") int type() { return ntype(address()); }
    /** @return the value of the {@code backendType} field. */
    public @NativeType("bgfx_renderer_type_t") int backendType() { return nbackendType(address()); }
    /** @return the value of the {@code vendorId} field. */
    public @NativeType("uint16_t") short vendorId() { return nvendorId(address()); }
    /** @return the value of the {@code deviceId} field. */
    public @NativeType("uint16_t") short deviceId() { return ndeviceId(address()); }
    /** @return the value of the {@code capabilities} field. */
    public @NativeType("uint64_t") long capabilities() { return ncapabilities(address()); }
    /** @return the value of the {@code debug} field. */
    public @NativeType("bool") boolean debug() { return ndebug(address()); }
    /** @return the value of the {@code diagnostics} field. */
    public @NativeType("uint32_t") int diagnostics() { return ndiagnostics(address()); }
    /** @return the value of the {@code profile} field. */
    public @NativeType("bool") boolean profile() { return nprofile(address()); }
    /** @return the value of the {@code fallback} field. */
    public @NativeType("bool") boolean fallback() { return nfallback(address()); }
    /** @return the value of the {@code videoDecode} field. */
    public @NativeType("bool") boolean videoDecode() { return nvideoDecode(address()); }
    /** @return a {@link BGFXPlatformData} view of the {@code platformData} field. */
    public @NativeType("bgfx_platform_data_t") BGFXPlatformData platformData() { return nplatformData(address()); }
    /** @return a {@link BGFXSwapChain} view of the {@code swapChain} field. */
    public @NativeType("bgfx_swap_chain_t") BGFXSwapChain swapChain() { return nswapChain(address()); }
    /** @return the value of the {@code reset} field. */
    public @NativeType("uint32_t") int reset() { return nreset(address()); }
    /** @return a {@link BGFXInitLimits} view of the {@code limits} field. */
    public @NativeType("bgfx_init_limits_t") BGFXInitLimits limits() { return nlimits(address()); }
    /** @return a {@link BGFXCallbackInterface} view of the struct pointed to by the {@code callback} field. */
    public @Nullable @NativeType("bgfx_callback_interface_t *") BGFXCallbackInterface callback() { return ncallback(address()); }
    /** @return a {@link BGFXAllocatorInterface} view of the struct pointed to by the {@code allocator} field. */
    public @Nullable @NativeType("bgfx_allocator_interface_t *") BGFXAllocatorInterface allocator() { return nallocator(address()); }

    /** Sets the specified value to the {@code type} field. */
    public BGFXInit type(@NativeType("bgfx_renderer_type_t") int value) { ntype(address(), value); return this; }
    /** Sets the specified value to the {@code backendType} field. */
    public BGFXInit backendType(@NativeType("bgfx_renderer_type_t") int value) { nbackendType(address(), value); return this; }
    /** Sets the specified value to the {@code vendorId} field. */
    public BGFXInit vendorId(@NativeType("uint16_t") short value) { nvendorId(address(), value); return this; }
    /** Sets the specified value to the {@code deviceId} field. */
    public BGFXInit deviceId(@NativeType("uint16_t") short value) { ndeviceId(address(), value); return this; }
    /** Sets the specified value to the {@code capabilities} field. */
    public BGFXInit capabilities(@NativeType("uint64_t") long value) { ncapabilities(address(), value); return this; }
    /** Sets the specified value to the {@code debug} field. */
    public BGFXInit debug(@NativeType("bool") boolean value) { ndebug(address(), value); return this; }
    /** Sets the specified value to the {@code diagnostics} field. */
    public BGFXInit diagnostics(@NativeType("uint32_t") int value) { ndiagnostics(address(), value); return this; }
    /** Sets the specified value to the {@code profile} field. */
    public BGFXInit profile(@NativeType("bool") boolean value) { nprofile(address(), value); return this; }
    /** Sets the specified value to the {@code fallback} field. */
    public BGFXInit fallback(@NativeType("bool") boolean value) { nfallback(address(), value); return this; }
    /** Sets the specified value to the {@code videoDecode} field. */
    public BGFXInit videoDecode(@NativeType("bool") boolean value) { nvideoDecode(address(), value); return this; }
    /** Copies the specified {@link BGFXPlatformData} to the {@code platformData} field. */
    public BGFXInit platformData(@NativeType("bgfx_platform_data_t") BGFXPlatformData value) { nplatformData(address(), value); return this; }
    /** Passes the {@code platformData} field to the specified {@link java.util.function.Consumer Consumer}. */
    public BGFXInit platformData(java.util.function.Consumer<BGFXPlatformData> consumer) { consumer.accept(platformData()); return this; }
    /** Copies the specified {@link BGFXSwapChain} to the {@code swapChain} field. */
    public BGFXInit swapChain(@NativeType("bgfx_swap_chain_t") BGFXSwapChain value) { nswapChain(address(), value); return this; }
    /** Passes the {@code swapChain} field to the specified {@link java.util.function.Consumer Consumer}. */
    public BGFXInit swapChain(java.util.function.Consumer<BGFXSwapChain> consumer) { consumer.accept(swapChain()); return this; }
    /** Sets the specified value to the {@code reset} field. */
    public BGFXInit reset(@NativeType("uint32_t") int value) { nreset(address(), value); return this; }
    /** Copies the specified {@link BGFXInitLimits} to the {@code limits} field. */
    public BGFXInit limits(@NativeType("bgfx_init_limits_t") BGFXInitLimits value) { nlimits(address(), value); return this; }
    /** Passes the {@code limits} field to the specified {@link java.util.function.Consumer Consumer}. */
    public BGFXInit limits(java.util.function.Consumer<BGFXInitLimits> consumer) { consumer.accept(limits()); return this; }
    /** Sets the address of the specified {@link BGFXCallbackInterface} to the {@code callback} field. */
    public BGFXInit callback(@Nullable @NativeType("bgfx_callback_interface_t *") BGFXCallbackInterface value) { ncallback(address(), value); return this; }
    /** Sets the address of the specified {@link BGFXAllocatorInterface} to the {@code allocator} field. */
    public BGFXInit allocator(@Nullable @NativeType("bgfx_allocator_interface_t *") BGFXAllocatorInterface value) { nallocator(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public BGFXInit set(
        int type,
        int backendType,
        short vendorId,
        short deviceId,
        long capabilities,
        boolean debug,
        int diagnostics,
        boolean profile,
        boolean fallback,
        boolean videoDecode,
        BGFXPlatformData platformData,
        BGFXSwapChain swapChain,
        int reset,
        BGFXInitLimits limits,
        @Nullable BGFXCallbackInterface callback,
        @Nullable BGFXAllocatorInterface allocator
    ) {
        type(type);
        backendType(backendType);
        vendorId(vendorId);
        deviceId(deviceId);
        capabilities(capabilities);
        debug(debug);
        diagnostics(diagnostics);
        profile(profile);
        fallback(fallback);
        videoDecode(videoDecode);
        platformData(platformData);
        swapChain(swapChain);
        reset(reset);
        limits(limits);
        callback(callback);
        allocator(allocator);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public BGFXInit set(BGFXInit src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code BGFXInit} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static BGFXInit malloc() {
        return new BGFXInit(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code BGFXInit} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static BGFXInit calloc() {
        return new BGFXInit(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code BGFXInit} instance allocated with {@link BufferUtils}. */
    public static BGFXInit create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new BGFXInit(memAddress(container), container);
    }

    /** Returns a new {@code BGFXInit} instance for the specified memory address. */
    public static BGFXInit create(long address) {
        return new BGFXInit(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable BGFXInit createSafe(long address) {
        return address == NULL ? null : new BGFXInit(address, null);
    }

    /**
     * Returns a new {@code BGFXInit} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static BGFXInit malloc(MemoryStack stack) {
        return new BGFXInit(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code BGFXInit} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static BGFXInit calloc(MemoryStack stack) {
        return new BGFXInit(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + BGFXInit.TYPE); }
    /** Unsafe version of {@link #backendType() backendType}. */
    public static int nbackendType(long struct) { return memGetInt(struct + BGFXInit.BACKENDTYPE); }
    /** Unsafe version of {@link #vendorId() vendorId}. */
    public static short nvendorId(long struct) { return memGetShort(struct + BGFXInit.VENDORID); }
    /** Unsafe version of {@link #deviceId() deviceId}. */
    public static short ndeviceId(long struct) { return memGetShort(struct + BGFXInit.DEVICEID); }
    /** Unsafe version of {@link #capabilities() capabilities}. */
    public static long ncapabilities(long struct) { return memGetLong(struct + BGFXInit.CAPABILITIES); }
    /** Unsafe version of {@link #debug() debug}. */
    public static boolean ndebug(long struct) { return memGetByte(struct + BGFXInit.DEBUG) != 0; }
    /** Unsafe version of {@link #diagnostics() diagnostics}. */
    public static int ndiagnostics(long struct) { return memGetInt(struct + BGFXInit.DIAGNOSTICS); }
    /** Unsafe version of {@link #profile() profile}. */
    public static boolean nprofile(long struct) { return memGetByte(struct + BGFXInit.PROFILE) != 0; }
    /** Unsafe version of {@link #fallback() fallback}. */
    public static boolean nfallback(long struct) { return memGetByte(struct + BGFXInit.FALLBACK) != 0; }
    /** Unsafe version of {@link #videoDecode() videoDecode}. */
    public static boolean nvideoDecode(long struct) { return memGetByte(struct + BGFXInit.VIDEODECODE) != 0; }
    /** Unsafe version of {@link #platformData() platformData}. */
    public static BGFXPlatformData nplatformData(long struct) { return BGFXPlatformData.create(struct + BGFXInit.PLATFORMDATA); }
    /** Unsafe version of {@link #swapChain() swapChain}. */
    public static BGFXSwapChain nswapChain(long struct) { return BGFXSwapChain.create(struct + BGFXInit.SWAPCHAIN); }
    /** Unsafe version of {@link #reset() reset}. */
    public static int nreset(long struct) { return memGetInt(struct + BGFXInit.RESET); }
    /** Unsafe version of {@link #limits() limits}. */
    public static BGFXInitLimits nlimits(long struct) { return BGFXInitLimits.create(struct + BGFXInit.LIMITS); }
    /** Unsafe version of {@link #callback() callback}. */
    public static @Nullable BGFXCallbackInterface ncallback(long struct) { return BGFXCallbackInterface.createSafe(memGetAddress(struct + BGFXInit.CALLBACK)); }
    /** Unsafe version of {@link #allocator() allocator}. */
    public static @Nullable BGFXAllocatorInterface nallocator(long struct) { return BGFXAllocatorInterface.createSafe(memGetAddress(struct + BGFXInit.ALLOCATOR)); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + BGFXInit.TYPE, value); }
    /** Unsafe version of {@link #backendType(int) backendType}. */
    public static void nbackendType(long struct, int value) { memPutInt(struct + BGFXInit.BACKENDTYPE, value); }
    /** Unsafe version of {@link #vendorId(short) vendorId}. */
    public static void nvendorId(long struct, short value) { memPutShort(struct + BGFXInit.VENDORID, value); }
    /** Unsafe version of {@link #deviceId(short) deviceId}. */
    public static void ndeviceId(long struct, short value) { memPutShort(struct + BGFXInit.DEVICEID, value); }
    /** Unsafe version of {@link #capabilities(long) capabilities}. */
    public static void ncapabilities(long struct, long value) { memPutLong(struct + BGFXInit.CAPABILITIES, value); }
    /** Unsafe version of {@link #debug(boolean) debug}. */
    public static void ndebug(long struct, boolean value) { memPutByte(struct + BGFXInit.DEBUG, value ? (byte)1 : (byte)0); }
    /** Unsafe version of {@link #diagnostics(int) diagnostics}. */
    public static void ndiagnostics(long struct, int value) { memPutInt(struct + BGFXInit.DIAGNOSTICS, value); }
    /** Unsafe version of {@link #profile(boolean) profile}. */
    public static void nprofile(long struct, boolean value) { memPutByte(struct + BGFXInit.PROFILE, value ? (byte)1 : (byte)0); }
    /** Unsafe version of {@link #fallback(boolean) fallback}. */
    public static void nfallback(long struct, boolean value) { memPutByte(struct + BGFXInit.FALLBACK, value ? (byte)1 : (byte)0); }
    /** Unsafe version of {@link #videoDecode(boolean) videoDecode}. */
    public static void nvideoDecode(long struct, boolean value) { memPutByte(struct + BGFXInit.VIDEODECODE, value ? (byte)1 : (byte)0); }
    /** Unsafe version of {@link #platformData(BGFXPlatformData) platformData}. */
    public static void nplatformData(long struct, BGFXPlatformData value) { memCopy(value.address(), struct + BGFXInit.PLATFORMDATA, BGFXPlatformData.SIZEOF); }
    /** Unsafe version of {@link #swapChain(BGFXSwapChain) swapChain}. */
    public static void nswapChain(long struct, BGFXSwapChain value) { memCopy(value.address(), struct + BGFXInit.SWAPCHAIN, BGFXSwapChain.SIZEOF); }
    /** Unsafe version of {@link #reset(int) reset}. */
    public static void nreset(long struct, int value) { memPutInt(struct + BGFXInit.RESET, value); }
    /** Unsafe version of {@link #limits(BGFXInitLimits) limits}. */
    public static void nlimits(long struct, BGFXInitLimits value) { memCopy(value.address(), struct + BGFXInit.LIMITS, BGFXInitLimits.SIZEOF); }
    /** Unsafe version of {@link #callback(BGFXCallbackInterface) callback}. */
    public static void ncallback(long struct, @Nullable BGFXCallbackInterface value) { memPutAddress(struct + BGFXInit.CALLBACK, memAddressSafe(value)); }
    /** Unsafe version of {@link #allocator(BGFXAllocatorInterface) allocator}. */
    public static void nallocator(long struct, @Nullable BGFXAllocatorInterface value) { memPutAddress(struct + BGFXInit.ALLOCATOR, memAddressSafe(value)); }

    /**
     * Validates pointer members that should not be {@code NULL}.
     *
     * @param struct the struct to validate
     */
    public static void validate(long struct) {
        var callback = memGetAddress(struct + BGFXInit.CALLBACK);
        if (callback != NULL) {
            BGFXCallbackInterface.validate(callback);
        }
        var allocator = memGetAddress(struct + BGFXInit.ALLOCATOR);
        if (allocator != NULL) {
            BGFXAllocatorInterface.validate(allocator);
        }
    }

}