/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/**
 * <pre><code>
 * struct XrHdrMetadataSONY {
 *     XrStructureType type;
 *     void const * next;
 *     {@link XrXYColorSONY XrXYColorSONY} displayPrimaryRed;
 *     {@link XrXYColorSONY XrXYColorSONY} displayPrimaryGreen;
 *     {@link XrXYColorSONY XrXYColorSONY} displayPrimaryBlue;
 *     {@link XrXYColorSONY XrXYColorSONY} whitePoint;
 *     float maxLuminance;
 *     float minLuminance;
 *     float maxContentLightLevel;
 *     float maxFrameAverageLightLevel;
 * }</code></pre>
 */
public class XrHdrMetadataSONY extends Struct<XrHdrMetadataSONY> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        TYPE,
        NEXT,
        DISPLAYPRIMARYRED,
        DISPLAYPRIMARYGREEN,
        DISPLAYPRIMARYBLUE,
        WHITEPOINT,
        MAXLUMINANCE,
        MINLUMINANCE,
        MAXCONTENTLIGHTLEVEL,
        MAXFRAMEAVERAGELIGHTLEVEL;

    static {
        XrXYColorSONY.createSafe(NULL);

        var layout = __struct(
            __member(4),
            __member(POINTER_SIZE),
            __member(XrXYColorSONY.SIZEOF, XrXYColorSONY.ALIGNOF),
            __member(XrXYColorSONY.SIZEOF, XrXYColorSONY.ALIGNOF),
            __member(XrXYColorSONY.SIZEOF, XrXYColorSONY.ALIGNOF),
            __member(XrXYColorSONY.SIZEOF, XrXYColorSONY.ALIGNOF),
            __member(4),
            __member(4),
            __member(4),
            __member(4)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        TYPE = layout.offsetof(0);
        NEXT = layout.offsetof(1);
        DISPLAYPRIMARYRED = layout.offsetof(2);
        DISPLAYPRIMARYGREEN = layout.offsetof(3);
        DISPLAYPRIMARYBLUE = layout.offsetof(4);
        WHITEPOINT = layout.offsetof(5);
        MAXLUMINANCE = layout.offsetof(6);
        MINLUMINANCE = layout.offsetof(7);
        MAXCONTENTLIGHTLEVEL = layout.offsetof(8);
        MAXFRAMEAVERAGELIGHTLEVEL = layout.offsetof(9);
    }

    protected XrHdrMetadataSONY(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected XrHdrMetadataSONY create(long address, @Nullable ByteBuffer container) {
        return new XrHdrMetadataSONY(address, container);
    }

    /**
     * Creates a {@code XrHdrMetadataSONY} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public XrHdrMetadataSONY(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code type} field. */
    public @NativeType("XrStructureType") int type() { return ntype(address()); }
    /** @return the value of the {@code next} field. */
    public @NativeType("void const *") long next() { return nnext(address()); }
    /** @return a {@link XrXYColorSONY} view of the {@code displayPrimaryRed} field. */
    public XrXYColorSONY displayPrimaryRed() { return ndisplayPrimaryRed(address()); }
    /** @return a {@link XrXYColorSONY} view of the {@code displayPrimaryGreen} field. */
    public XrXYColorSONY displayPrimaryGreen() { return ndisplayPrimaryGreen(address()); }
    /** @return a {@link XrXYColorSONY} view of the {@code displayPrimaryBlue} field. */
    public XrXYColorSONY displayPrimaryBlue() { return ndisplayPrimaryBlue(address()); }
    /** @return a {@link XrXYColorSONY} view of the {@code whitePoint} field. */
    public XrXYColorSONY whitePoint() { return nwhitePoint(address()); }
    /** @return the value of the {@code maxLuminance} field. */
    public float maxLuminance() { return nmaxLuminance(address()); }
    /** @return the value of the {@code minLuminance} field. */
    public float minLuminance() { return nminLuminance(address()); }
    /** @return the value of the {@code maxContentLightLevel} field. */
    public float maxContentLightLevel() { return nmaxContentLightLevel(address()); }
    /** @return the value of the {@code maxFrameAverageLightLevel} field. */
    public float maxFrameAverageLightLevel() { return nmaxFrameAverageLightLevel(address()); }

    /** Sets the specified value to the {@code type} field. */
    public XrHdrMetadataSONY type(@NativeType("XrStructureType") int value) { ntype(address(), value); return this; }
    /** Sets the {@link SONYHdrMetadata#XR_TYPE_HDR_METADATA_SONY TYPE_HDR_METADATA_SONY} value to the {@code type} field. */
    public XrHdrMetadataSONY type$Default() { return type(SONYHdrMetadata.XR_TYPE_HDR_METADATA_SONY); }
    /** Sets the specified value to the {@code next} field. */
    public XrHdrMetadataSONY next(@NativeType("void const *") long value) { nnext(address(), value); return this; }
    /** Copies the specified {@link XrXYColorSONY} to the {@code displayPrimaryRed} field. */
    public XrHdrMetadataSONY displayPrimaryRed(XrXYColorSONY value) { ndisplayPrimaryRed(address(), value); return this; }
    /** Passes the {@code displayPrimaryRed} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrHdrMetadataSONY displayPrimaryRed(java.util.function.Consumer<XrXYColorSONY> consumer) { consumer.accept(displayPrimaryRed()); return this; }
    /** Copies the specified {@link XrXYColorSONY} to the {@code displayPrimaryGreen} field. */
    public XrHdrMetadataSONY displayPrimaryGreen(XrXYColorSONY value) { ndisplayPrimaryGreen(address(), value); return this; }
    /** Passes the {@code displayPrimaryGreen} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrHdrMetadataSONY displayPrimaryGreen(java.util.function.Consumer<XrXYColorSONY> consumer) { consumer.accept(displayPrimaryGreen()); return this; }
    /** Copies the specified {@link XrXYColorSONY} to the {@code displayPrimaryBlue} field. */
    public XrHdrMetadataSONY displayPrimaryBlue(XrXYColorSONY value) { ndisplayPrimaryBlue(address(), value); return this; }
    /** Passes the {@code displayPrimaryBlue} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrHdrMetadataSONY displayPrimaryBlue(java.util.function.Consumer<XrXYColorSONY> consumer) { consumer.accept(displayPrimaryBlue()); return this; }
    /** Copies the specified {@link XrXYColorSONY} to the {@code whitePoint} field. */
    public XrHdrMetadataSONY whitePoint(XrXYColorSONY value) { nwhitePoint(address(), value); return this; }
    /** Passes the {@code whitePoint} field to the specified {@link java.util.function.Consumer Consumer}. */
    public XrHdrMetadataSONY whitePoint(java.util.function.Consumer<XrXYColorSONY> consumer) { consumer.accept(whitePoint()); return this; }
    /** Sets the specified value to the {@code maxLuminance} field. */
    public XrHdrMetadataSONY maxLuminance(float value) { nmaxLuminance(address(), value); return this; }
    /** Sets the specified value to the {@code minLuminance} field. */
    public XrHdrMetadataSONY minLuminance(float value) { nminLuminance(address(), value); return this; }
    /** Sets the specified value to the {@code maxContentLightLevel} field. */
    public XrHdrMetadataSONY maxContentLightLevel(float value) { nmaxContentLightLevel(address(), value); return this; }
    /** Sets the specified value to the {@code maxFrameAverageLightLevel} field. */
    public XrHdrMetadataSONY maxFrameAverageLightLevel(float value) { nmaxFrameAverageLightLevel(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public XrHdrMetadataSONY set(
        int type,
        long next,
        XrXYColorSONY displayPrimaryRed,
        XrXYColorSONY displayPrimaryGreen,
        XrXYColorSONY displayPrimaryBlue,
        XrXYColorSONY whitePoint,
        float maxLuminance,
        float minLuminance,
        float maxContentLightLevel,
        float maxFrameAverageLightLevel
    ) {
        type(type);
        next(next);
        displayPrimaryRed(displayPrimaryRed);
        displayPrimaryGreen(displayPrimaryGreen);
        displayPrimaryBlue(displayPrimaryBlue);
        whitePoint(whitePoint);
        maxLuminance(maxLuminance);
        minLuminance(minLuminance);
        maxContentLightLevel(maxContentLightLevel);
        maxFrameAverageLightLevel(maxFrameAverageLightLevel);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public XrHdrMetadataSONY set(XrHdrMetadataSONY src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code XrHdrMetadataSONY} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static XrHdrMetadataSONY malloc() {
        return new XrHdrMetadataSONY(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code XrHdrMetadataSONY} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static XrHdrMetadataSONY calloc() {
        return new XrHdrMetadataSONY(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code XrHdrMetadataSONY} instance allocated with {@link BufferUtils}. */
    public static XrHdrMetadataSONY create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new XrHdrMetadataSONY(memAddress(container), container);
    }

    /** Returns a new {@code XrHdrMetadataSONY} instance for the specified memory address. */
    public static XrHdrMetadataSONY create(long address) {
        return new XrHdrMetadataSONY(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable XrHdrMetadataSONY createSafe(long address) {
        return address == NULL ? null : new XrHdrMetadataSONY(address, null);
    }

    /**
     * Returns a new {@link XrHdrMetadataSONY.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrHdrMetadataSONY.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link XrHdrMetadataSONY.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static XrHdrMetadataSONY.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrHdrMetadataSONY.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static XrHdrMetadataSONY.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link XrHdrMetadataSONY.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static XrHdrMetadataSONY.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static XrHdrMetadataSONY.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code XrHdrMetadataSONY} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static XrHdrMetadataSONY malloc(MemoryStack stack) {
        return new XrHdrMetadataSONY(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code XrHdrMetadataSONY} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static XrHdrMetadataSONY calloc(MemoryStack stack) {
        return new XrHdrMetadataSONY(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link XrHdrMetadataSONY.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrHdrMetadataSONY.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link XrHdrMetadataSONY.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static XrHdrMetadataSONY.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #type() type}. */
    public static int ntype(long struct) { return memGetInt(struct + XrHdrMetadataSONY.TYPE); }
    /** Unsafe version of {@link #next() next}. */
    public static long nnext(long struct) { return memGetAddress(struct + XrHdrMetadataSONY.NEXT); }
    /** Unsafe version of {@link #displayPrimaryRed() displayPrimaryRed}. */
    public static XrXYColorSONY ndisplayPrimaryRed(long struct) { return XrXYColorSONY.create(struct + XrHdrMetadataSONY.DISPLAYPRIMARYRED); }
    /** Unsafe version of {@link #displayPrimaryGreen() displayPrimaryGreen}. */
    public static XrXYColorSONY ndisplayPrimaryGreen(long struct) { return XrXYColorSONY.create(struct + XrHdrMetadataSONY.DISPLAYPRIMARYGREEN); }
    /** Unsafe version of {@link #displayPrimaryBlue() displayPrimaryBlue}. */
    public static XrXYColorSONY ndisplayPrimaryBlue(long struct) { return XrXYColorSONY.create(struct + XrHdrMetadataSONY.DISPLAYPRIMARYBLUE); }
    /** Unsafe version of {@link #whitePoint() whitePoint}. */
    public static XrXYColorSONY nwhitePoint(long struct) { return XrXYColorSONY.create(struct + XrHdrMetadataSONY.WHITEPOINT); }
    /** Unsafe version of {@link #maxLuminance() maxLuminance}. */
    public static float nmaxLuminance(long struct) { return memGetFloat(struct + XrHdrMetadataSONY.MAXLUMINANCE); }
    /** Unsafe version of {@link #minLuminance() minLuminance}. */
    public static float nminLuminance(long struct) { return memGetFloat(struct + XrHdrMetadataSONY.MINLUMINANCE); }
    /** Unsafe version of {@link #maxContentLightLevel() maxContentLightLevel}. */
    public static float nmaxContentLightLevel(long struct) { return memGetFloat(struct + XrHdrMetadataSONY.MAXCONTENTLIGHTLEVEL); }
    /** Unsafe version of {@link #maxFrameAverageLightLevel() maxFrameAverageLightLevel}. */
    public static float nmaxFrameAverageLightLevel(long struct) { return memGetFloat(struct + XrHdrMetadataSONY.MAXFRAMEAVERAGELIGHTLEVEL); }

    /** Unsafe version of {@link #type(int) type}. */
    public static void ntype(long struct, int value) { memPutInt(struct + XrHdrMetadataSONY.TYPE, value); }
    /** Unsafe version of {@link #next(long) next}. */
    public static void nnext(long struct, long value) { memPutAddress(struct + XrHdrMetadataSONY.NEXT, value); }
    /** Unsafe version of {@link #displayPrimaryRed(XrXYColorSONY) displayPrimaryRed}. */
    public static void ndisplayPrimaryRed(long struct, XrXYColorSONY value) { memCopy(value.address(), struct + XrHdrMetadataSONY.DISPLAYPRIMARYRED, XrXYColorSONY.SIZEOF); }
    /** Unsafe version of {@link #displayPrimaryGreen(XrXYColorSONY) displayPrimaryGreen}. */
    public static void ndisplayPrimaryGreen(long struct, XrXYColorSONY value) { memCopy(value.address(), struct + XrHdrMetadataSONY.DISPLAYPRIMARYGREEN, XrXYColorSONY.SIZEOF); }
    /** Unsafe version of {@link #displayPrimaryBlue(XrXYColorSONY) displayPrimaryBlue}. */
    public static void ndisplayPrimaryBlue(long struct, XrXYColorSONY value) { memCopy(value.address(), struct + XrHdrMetadataSONY.DISPLAYPRIMARYBLUE, XrXYColorSONY.SIZEOF); }
    /** Unsafe version of {@link #whitePoint(XrXYColorSONY) whitePoint}. */
    public static void nwhitePoint(long struct, XrXYColorSONY value) { memCopy(value.address(), struct + XrHdrMetadataSONY.WHITEPOINT, XrXYColorSONY.SIZEOF); }
    /** Unsafe version of {@link #maxLuminance(float) maxLuminance}. */
    public static void nmaxLuminance(long struct, float value) { memPutFloat(struct + XrHdrMetadataSONY.MAXLUMINANCE, value); }
    /** Unsafe version of {@link #minLuminance(float) minLuminance}. */
    public static void nminLuminance(long struct, float value) { memPutFloat(struct + XrHdrMetadataSONY.MINLUMINANCE, value); }
    /** Unsafe version of {@link #maxContentLightLevel(float) maxContentLightLevel}. */
    public static void nmaxContentLightLevel(long struct, float value) { memPutFloat(struct + XrHdrMetadataSONY.MAXCONTENTLIGHTLEVEL, value); }
    /** Unsafe version of {@link #maxFrameAverageLightLevel(float) maxFrameAverageLightLevel}. */
    public static void nmaxFrameAverageLightLevel(long struct, float value) { memPutFloat(struct + XrHdrMetadataSONY.MAXFRAMEAVERAGELIGHTLEVEL, value); }

    // -----------------------------------

    /** An array of {@link XrHdrMetadataSONY} structs. */
    public static class Buffer extends StructBuffer<XrHdrMetadataSONY, Buffer> implements NativeResource {

        private static final XrHdrMetadataSONY ELEMENT_FACTORY = XrHdrMetadataSONY.create(-1L);

        /**
         * Creates a new {@code XrHdrMetadataSONY.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link XrHdrMetadataSONY#SIZEOF}, and its mark will be undefined.</p>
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
        protected XrHdrMetadataSONY getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code type} field. */
        public @NativeType("XrStructureType") int type() { return XrHdrMetadataSONY.ntype(address()); }
        /** @return the value of the {@code next} field. */
        public @NativeType("void const *") long next() { return XrHdrMetadataSONY.nnext(address()); }
        /** @return a {@link XrXYColorSONY} view of the {@code displayPrimaryRed} field. */
        public XrXYColorSONY displayPrimaryRed() { return XrHdrMetadataSONY.ndisplayPrimaryRed(address()); }
        /** @return a {@link XrXYColorSONY} view of the {@code displayPrimaryGreen} field. */
        public XrXYColorSONY displayPrimaryGreen() { return XrHdrMetadataSONY.ndisplayPrimaryGreen(address()); }
        /** @return a {@link XrXYColorSONY} view of the {@code displayPrimaryBlue} field. */
        public XrXYColorSONY displayPrimaryBlue() { return XrHdrMetadataSONY.ndisplayPrimaryBlue(address()); }
        /** @return a {@link XrXYColorSONY} view of the {@code whitePoint} field. */
        public XrXYColorSONY whitePoint() { return XrHdrMetadataSONY.nwhitePoint(address()); }
        /** @return the value of the {@code maxLuminance} field. */
        public float maxLuminance() { return XrHdrMetadataSONY.nmaxLuminance(address()); }
        /** @return the value of the {@code minLuminance} field. */
        public float minLuminance() { return XrHdrMetadataSONY.nminLuminance(address()); }
        /** @return the value of the {@code maxContentLightLevel} field. */
        public float maxContentLightLevel() { return XrHdrMetadataSONY.nmaxContentLightLevel(address()); }
        /** @return the value of the {@code maxFrameAverageLightLevel} field. */
        public float maxFrameAverageLightLevel() { return XrHdrMetadataSONY.nmaxFrameAverageLightLevel(address()); }

        /** Sets the specified value to the {@code type} field. */
        public XrHdrMetadataSONY.Buffer type(@NativeType("XrStructureType") int value) { XrHdrMetadataSONY.ntype(address(), value); return this; }
        /** Sets the {@link SONYHdrMetadata#XR_TYPE_HDR_METADATA_SONY TYPE_HDR_METADATA_SONY} value to the {@code type} field. */
        public XrHdrMetadataSONY.Buffer type$Default() { return type(SONYHdrMetadata.XR_TYPE_HDR_METADATA_SONY); }
        /** Sets the specified value to the {@code next} field. */
        public XrHdrMetadataSONY.Buffer next(@NativeType("void const *") long value) { XrHdrMetadataSONY.nnext(address(), value); return this; }
        /** Copies the specified {@link XrXYColorSONY} to the {@code displayPrimaryRed} field. */
        public XrHdrMetadataSONY.Buffer displayPrimaryRed(XrXYColorSONY value) { XrHdrMetadataSONY.ndisplayPrimaryRed(address(), value); return this; }
        /** Passes the {@code displayPrimaryRed} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrHdrMetadataSONY.Buffer displayPrimaryRed(java.util.function.Consumer<XrXYColorSONY> consumer) { consumer.accept(displayPrimaryRed()); return this; }
        /** Copies the specified {@link XrXYColorSONY} to the {@code displayPrimaryGreen} field. */
        public XrHdrMetadataSONY.Buffer displayPrimaryGreen(XrXYColorSONY value) { XrHdrMetadataSONY.ndisplayPrimaryGreen(address(), value); return this; }
        /** Passes the {@code displayPrimaryGreen} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrHdrMetadataSONY.Buffer displayPrimaryGreen(java.util.function.Consumer<XrXYColorSONY> consumer) { consumer.accept(displayPrimaryGreen()); return this; }
        /** Copies the specified {@link XrXYColorSONY} to the {@code displayPrimaryBlue} field. */
        public XrHdrMetadataSONY.Buffer displayPrimaryBlue(XrXYColorSONY value) { XrHdrMetadataSONY.ndisplayPrimaryBlue(address(), value); return this; }
        /** Passes the {@code displayPrimaryBlue} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrHdrMetadataSONY.Buffer displayPrimaryBlue(java.util.function.Consumer<XrXYColorSONY> consumer) { consumer.accept(displayPrimaryBlue()); return this; }
        /** Copies the specified {@link XrXYColorSONY} to the {@code whitePoint} field. */
        public XrHdrMetadataSONY.Buffer whitePoint(XrXYColorSONY value) { XrHdrMetadataSONY.nwhitePoint(address(), value); return this; }
        /** Passes the {@code whitePoint} field to the specified {@link java.util.function.Consumer Consumer}. */
        public XrHdrMetadataSONY.Buffer whitePoint(java.util.function.Consumer<XrXYColorSONY> consumer) { consumer.accept(whitePoint()); return this; }
        /** Sets the specified value to the {@code maxLuminance} field. */
        public XrHdrMetadataSONY.Buffer maxLuminance(float value) { XrHdrMetadataSONY.nmaxLuminance(address(), value); return this; }
        /** Sets the specified value to the {@code minLuminance} field. */
        public XrHdrMetadataSONY.Buffer minLuminance(float value) { XrHdrMetadataSONY.nminLuminance(address(), value); return this; }
        /** Sets the specified value to the {@code maxContentLightLevel} field. */
        public XrHdrMetadataSONY.Buffer maxContentLightLevel(float value) { XrHdrMetadataSONY.nmaxContentLightLevel(address(), value); return this; }
        /** Sets the specified value to the {@code maxFrameAverageLightLevel} field. */
        public XrHdrMetadataSONY.Buffer maxFrameAverageLightLevel(float value) { XrHdrMetadataSONY.nmaxFrameAverageLightLevel(address(), value); return this; }

    }

}