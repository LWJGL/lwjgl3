/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.bgfx;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.bgfx.BGFX.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct bgfx_caps_t {
 *     bgfx_renderer_type_t rendererType;
 *     uint64_t supported;
 *     uint16_t vendorId;
 *     uint16_t deviceId;
 *     bool homogeneousDepth;
 *     bool originBottomLeft;
 *     uint8_t numGPUs;
 *     {@link BGFXCapsGPU bgfx_caps_gpu_t} gpu[4];
 *     {@link BGFXCapsLimits bgfx_caps_limits_t} limits;
 *     bool colorSpace[BGFX_COLOR_SPACE_COUNT];
 *     uint32_t formats[BGFX_TEXTURE_FORMAT_COUNT];
 *     uint32_t codecs[BGFX_VIDEO_CODEC_COUNT];
 * }</code></pre>
 */
@NativeType("struct bgfx_caps_t")
public class BGFXCaps extends Struct<BGFXCaps> {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        RENDERERTYPE,
        SUPPORTED,
        VENDORID,
        DEVICEID,
        HOMOGENEOUSDEPTH,
        ORIGINBOTTOMLEFT,
        NUMGPUS,
        GPU,
        LIMITS,
        COLORSPACE,
        FORMATS,
        CODECS;

    static {
        BGFXCapsGPU.createSafe(NULL);
        BGFXCapsLimits.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(8),
            __member(2),
            __member(2),
            __member(1),
            __member(1),
            __member(1),
            __array(BGFXCapsGPU.SIZEOF, BGFXCapsGPU.ALIGNOF, 4),
            __member(BGFXCapsLimits.SIZEOF, BGFXCapsLimits.ALIGNOF),
            __array(1, BGFX_COLOR_SPACE_COUNT),
            __array(4, BGFX_TEXTURE_FORMAT_COUNT),
            __array(4, BGFX_VIDEO_CODEC_COUNT)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        RENDERERTYPE = layout.offsetof(0);
        SUPPORTED = layout.offsetof(1);
        VENDORID = layout.offsetof(2);
        DEVICEID = layout.offsetof(3);
        HOMOGENEOUSDEPTH = layout.offsetof(4);
        ORIGINBOTTOMLEFT = layout.offsetof(5);
        NUMGPUS = layout.offsetof(6);
        GPU = layout.offsetof(7);
        LIMITS = layout.offsetof(8);
        COLORSPACE = layout.offsetof(9);
        FORMATS = layout.offsetof(10);
        CODECS = layout.offsetof(11);
    }

    protected BGFXCaps(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected BGFXCaps create(long address, @Nullable ByteBuffer container) {
        return new BGFXCaps(address, container);
    }

    /**
     * Creates a {@code BGFXCaps} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public BGFXCaps(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code rendererType} field. */
    public @NativeType("bgfx_renderer_type_t") int rendererType() { return nrendererType(address()); }
    /** @return the value of the {@code supported} field. */
    public @NativeType("uint64_t") long supported() { return nsupported(address()); }
    /** @return the value of the {@code vendorId} field. */
    public @NativeType("uint16_t") short vendorId() { return nvendorId(address()); }
    /** @return the value of the {@code deviceId} field. */
    public @NativeType("uint16_t") short deviceId() { return ndeviceId(address()); }
    /** @return the value of the {@code homogeneousDepth} field. */
    public @NativeType("bool") boolean homogeneousDepth() { return nhomogeneousDepth(address()); }
    /** @return the value of the {@code originBottomLeft} field. */
    public @NativeType("bool") boolean originBottomLeft() { return noriginBottomLeft(address()); }
    /** @return the value of the {@code numGPUs} field. */
    public @NativeType("uint8_t") byte numGPUs() { return nnumGPUs(address()); }
    /** @return a {@link BGFXCapsGPU}.Buffer view of the {@code gpu} field. */
    public @NativeType("bgfx_caps_gpu_t[4]") BGFXCapsGPU.Buffer gpu() { return ngpu(address()); }
    /** @return a {@link BGFXCapsGPU} view of the struct at the specified index of the {@code gpu} field. */
    public @NativeType("bgfx_caps_gpu_t") BGFXCapsGPU gpu(int index) { return ngpu(address(), index); }
    /** @return a {@link BGFXCapsLimits} view of the {@code limits} field. */
    public @NativeType("bgfx_caps_limits_t") BGFXCapsLimits limits() { return nlimits(address()); }
    /** @return a {@link ByteBuffer} view of the {@code colorSpace} field. */
    public @NativeType("bool[BGFX_COLOR_SPACE_COUNT]") ByteBuffer colorSpace() { return ncolorSpace(address()); }
    /** @return the value at the specified index of the {@code colorSpace} field. */
    public @NativeType("bool") boolean colorSpace(int index) { return ncolorSpace(address(), index); }
    /** @return a {@link IntBuffer} view of the {@code formats} field. */
    public @NativeType("uint32_t[BGFX_TEXTURE_FORMAT_COUNT]") IntBuffer formats() { return nformats(address()); }
    /** @return the value at the specified index of the {@code formats} field. */
    public @NativeType("uint32_t") int formats(int index) { return nformats(address(), index); }
    /** @return a {@link IntBuffer} view of the {@code codecs} field. */
    public @NativeType("uint32_t[BGFX_VIDEO_CODEC_COUNT]") IntBuffer codecs() { return ncodecs(address()); }
    /** @return the value at the specified index of the {@code codecs} field. */
    public @NativeType("uint32_t") int codecs(int index) { return ncodecs(address(), index); }

    // -----------------------------------

    /** Returns a new {@code BGFXCaps} instance for the specified memory address. */
    public static BGFXCaps create(long address) {
        return new BGFXCaps(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable BGFXCaps createSafe(long address) {
        return address == NULL ? null : new BGFXCaps(address, null);
    }

    // -----------------------------------

    /** Unsafe version of {@link #rendererType() rendererType}. */
    public static int nrendererType(long struct) { return memGetInt(struct + BGFXCaps.RENDERERTYPE); }
    /** Unsafe version of {@link #supported() supported}. */
    public static long nsupported(long struct) { return memGetLong(struct + BGFXCaps.SUPPORTED); }
    /** Unsafe version of {@link #vendorId() vendorId}. */
    public static short nvendorId(long struct) { return memGetShort(struct + BGFXCaps.VENDORID); }
    /** Unsafe version of {@link #deviceId() deviceId}. */
    public static short ndeviceId(long struct) { return memGetShort(struct + BGFXCaps.DEVICEID); }
    /** Unsafe version of {@link #homogeneousDepth() homogeneousDepth}. */
    public static boolean nhomogeneousDepth(long struct) { return memGetByte(struct + BGFXCaps.HOMOGENEOUSDEPTH) != 0; }
    /** Unsafe version of {@link #originBottomLeft() originBottomLeft}. */
    public static boolean noriginBottomLeft(long struct) { return memGetByte(struct + BGFXCaps.ORIGINBOTTOMLEFT) != 0; }
    /** Unsafe version of {@link #numGPUs() numGPUs}. */
    public static byte nnumGPUs(long struct) { return memGetByte(struct + BGFXCaps.NUMGPUS); }
    /** Unsafe version of {@link #gpu() gpu}. */
    public static BGFXCapsGPU.Buffer ngpu(long struct) { return BGFXCapsGPU.create(struct + BGFXCaps.GPU, Byte.toUnsignedInt(nnumGPUs(struct))); }
    /** Unsafe version of {@link #gpu(int) gpu}. */
    public static BGFXCapsGPU ngpu(long struct, int index) { return BGFXCapsGPU.create(struct + BGFXCaps.GPU + check(index, Byte.toUnsignedInt(nnumGPUs(struct))) * BGFXCapsGPU.SIZEOF); }
    /** Unsafe version of {@link #limits() limits}. */
    public static BGFXCapsLimits nlimits(long struct) { return BGFXCapsLimits.create(struct + BGFXCaps.LIMITS); }
    /** Unsafe version of {@link #colorSpace() colorSpace}. */
    public static ByteBuffer ncolorSpace(long struct) { return memByteBuffer(struct + BGFXCaps.COLORSPACE, BGFX_COLOR_SPACE_COUNT); }
    /** Unsafe version of {@link #colorSpace(int) colorSpace}. */
    public static boolean ncolorSpace(long struct, int index) { return memGetByte(struct + BGFXCaps.COLORSPACE + check(index, BGFX_COLOR_SPACE_COUNT) * 1) != 0; }
    /** Unsafe version of {@link #formats() formats}. */
    public static IntBuffer nformats(long struct) { return memIntBuffer(struct + BGFXCaps.FORMATS, BGFX_TEXTURE_FORMAT_COUNT); }
    /** Unsafe version of {@link #formats(int) formats}. */
    public static int nformats(long struct, int index) { return memGetInt(struct + BGFXCaps.FORMATS + check(index, BGFX_TEXTURE_FORMAT_COUNT) * 4); }
    /** Unsafe version of {@link #codecs() codecs}. */
    public static IntBuffer ncodecs(long struct) { return memIntBuffer(struct + BGFXCaps.CODECS, BGFX_VIDEO_CODEC_COUNT); }
    /** Unsafe version of {@link #codecs(int) codecs}. */
    public static int ncodecs(long struct, int index) { return memGetInt(struct + BGFXCaps.CODECS + check(index, BGFX_VIDEO_CODEC_COUNT) * 4); }

}