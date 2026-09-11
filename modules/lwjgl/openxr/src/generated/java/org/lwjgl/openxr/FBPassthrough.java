/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class FBPassthrough {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreatePassthroughFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long outPassthrough);
        int DestroyPassthroughFB(MemorySegment __functionAddress, @FFMPointer long passthrough);
        int PassthroughStartFB(MemorySegment __functionAddress, @FFMPointer long passthrough);
        int PassthroughPauseFB(MemorySegment __functionAddress, @FFMPointer long passthrough);
        int CreatePassthroughLayerFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long outLayer);
        int DestroyPassthroughLayerFB(MemorySegment __functionAddress, @FFMPointer long layer);
        int PassthroughLayerPauseFB(MemorySegment __functionAddress, @FFMPointer long layer);
        int PassthroughLayerResumeFB(MemorySegment __functionAddress, @FFMPointer long layer);
        int PassthroughLayerSetStyleFB(MemorySegment __functionAddress, @FFMPointer long layer, @FFMPointer long style);
        int CreateGeometryInstanceFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long outGeometryInstance);
        int DestroyGeometryInstanceFB(MemorySegment __functionAddress, @FFMPointer long instance);
        int GeometryInstanceSetTransformFB(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long transformation);
    }

    public static final int XR_FB_passthrough_SPEC_VERSION = 5;

    public static final String XR_FB_PASSTHROUGH_EXTENSION_NAME = "XR_FB_passthrough";

    public static final int
        XR_TYPE_SYSTEM_PASSTHROUGH_PROPERTIES_FB              = 1000118000,
        XR_TYPE_PASSTHROUGH_CREATE_INFO_FB                    = 1000118001,
        XR_TYPE_PASSTHROUGH_LAYER_CREATE_INFO_FB              = 1000118002,
        XR_TYPE_COMPOSITION_LAYER_PASSTHROUGH_FB              = 1000118003,
        XR_TYPE_GEOMETRY_INSTANCE_CREATE_INFO_FB              = 1000118004,
        XR_TYPE_GEOMETRY_INSTANCE_TRANSFORM_FB                = 1000118005,
        XR_TYPE_SYSTEM_PASSTHROUGH_PROPERTIES2_FB             = 1000118006,
        XR_TYPE_PASSTHROUGH_STYLE_FB                          = 1000118020,
        XR_TYPE_PASSTHROUGH_COLOR_MAP_MONO_TO_RGBA_FB         = 1000118021,
        XR_TYPE_PASSTHROUGH_COLOR_MAP_MONO_TO_MONO_FB         = 1000118022,
        XR_TYPE_PASSTHROUGH_BRIGHTNESS_CONTRAST_SATURATION_FB = 1000118023,
        XR_TYPE_EVENT_DATA_PASSTHROUGH_STATE_CHANGED_FB       = 1000118030;

    public static final int
        XR_ERROR_UNEXPECTED_STATE_PASSTHROUGH_FB        = -1000118000,
        XR_ERROR_FEATURE_ALREADY_CREATED_PASSTHROUGH_FB = -1000118001,
        XR_ERROR_FEATURE_REQUIRED_PASSTHROUGH_FB        = -1000118002,
        XR_ERROR_NOT_PERMITTED_PASSTHROUGH_FB           = -1000118003,
        XR_ERROR_INSUFFICIENT_RESOURCES_PASSTHROUGH_FB  = -1000118004,
        XR_ERROR_UNKNOWN_PASSTHROUGH_FB                 = -1000118050;

    public static final int XR_PASSTHROUGH_COLOR_MAP_MONO_SIZE_FB = 256;

    public static final int
        XR_OBJECT_TYPE_PASSTHROUGH_FB       = 1000118000,
        XR_OBJECT_TYPE_PASSTHROUGH_LAYER_FB = 1000118002,
        XR_OBJECT_TYPE_GEOMETRY_INSTANCE_FB = 1000118004;

    public static final long
        XR_PASSTHROUGH_CAPABILITY_BIT_FB             = 0x1L,
        XR_PASSTHROUGH_CAPABILITY_COLOR_BIT_FB       = 0x2L,
        XR_PASSTHROUGH_CAPABILITY_LAYER_DEPTH_BIT_FB = 0x4L;

    public static final long
        XR_PASSTHROUGH_IS_RUNNING_AT_CREATION_BIT_FB = 0x1L,
        XR_PASSTHROUGH_LAYER_DEPTH_BIT_FB            = 0x2L;

    public static final int
        XR_PASSTHROUGH_LAYER_PURPOSE_RECONSTRUCTION_FB = 0,
        XR_PASSTHROUGH_LAYER_PURPOSE_PROJECTED_FB      = 1;

    public static final long
        XR_PASSTHROUGH_STATE_CHANGED_REINIT_REQUIRED_BIT_FB       = 0x1L,
        XR_PASSTHROUGH_STATE_CHANGED_NON_RECOVERABLE_ERROR_BIT_FB = 0x2L,
        XR_PASSTHROUGH_STATE_CHANGED_RECOVERABLE_ERROR_BIT_FB     = 0x4L,
        XR_PASSTHROUGH_STATE_CHANGED_RESTORED_ERROR_BIT_FB        = 0x8L;

    protected FBPassthrough() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreatePassthroughFB ] ---

    /** {@code XrResult xrCreatePassthroughFB(XrSession session, XrPassthroughCreateInfoFB const * createInfo, XrPassthroughFB * outPassthrough)} */
    public static int nxrCreatePassthroughFB(XrSession session, long createInfo, long outPassthrough) {
        var __functionAddress = session.capabilities().xrCreatePassthroughFB;
        return $.CreatePassthroughFB(__functionAddress, session.address(), createInfo, outPassthrough);
    }

    /** {@code XrResult xrCreatePassthroughFB(XrSession session, XrPassthroughCreateInfoFB const * createInfo, XrPassthroughFB * outPassthrough)} */
    public static @NativeType("XrResult") int xrCreatePassthroughFB(XrSession session, @NativeType("XrPassthroughCreateInfoFB const *") XrPassthroughCreateInfoFB createInfo, @NativeType("XrPassthroughFB *") PointerBuffer outPassthrough) {
        if (CHECKS) {
            check(outPassthrough, 1);
        }
        return nxrCreatePassthroughFB(session, createInfo.address(), memAddress(outPassthrough));
    }

    // --- [ xrDestroyPassthroughFB ] ---

    /** {@code XrResult xrDestroyPassthroughFB(XrPassthroughFB passthrough)} */
    public static @NativeType("XrResult") int xrDestroyPassthroughFB(XrPassthroughFB passthrough) {
        var __functionAddress = passthrough.capabilities().xrDestroyPassthroughFB;
        return $.DestroyPassthroughFB(__functionAddress, passthrough.address());
    }

    // --- [ xrPassthroughStartFB ] ---

    /** {@code XrResult xrPassthroughStartFB(XrPassthroughFB passthrough)} */
    public static @NativeType("XrResult") int xrPassthroughStartFB(XrPassthroughFB passthrough) {
        var __functionAddress = passthrough.capabilities().xrPassthroughStartFB;
        return $.PassthroughStartFB(__functionAddress, passthrough.address());
    }

    // --- [ xrPassthroughPauseFB ] ---

    /** {@code XrResult xrPassthroughPauseFB(XrPassthroughFB passthrough)} */
    public static @NativeType("XrResult") int xrPassthroughPauseFB(XrPassthroughFB passthrough) {
        var __functionAddress = passthrough.capabilities().xrPassthroughPauseFB;
        return $.PassthroughPauseFB(__functionAddress, passthrough.address());
    }

    // --- [ xrCreatePassthroughLayerFB ] ---

    /** {@code XrResult xrCreatePassthroughLayerFB(XrSession session, XrPassthroughLayerCreateInfoFB const * createInfo, XrPassthroughLayerFB * outLayer)} */
    public static int nxrCreatePassthroughLayerFB(XrSession session, long createInfo, long outLayer) {
        var __functionAddress = session.capabilities().xrCreatePassthroughLayerFB;
        if (CHECKS) {
            XrPassthroughLayerCreateInfoFB.validate(createInfo);
        }
        return $.CreatePassthroughLayerFB(__functionAddress, session.address(), createInfo, outLayer);
    }

    /** {@code XrResult xrCreatePassthroughLayerFB(XrSession session, XrPassthroughLayerCreateInfoFB const * createInfo, XrPassthroughLayerFB * outLayer)} */
    public static @NativeType("XrResult") int xrCreatePassthroughLayerFB(XrSession session, @NativeType("XrPassthroughLayerCreateInfoFB const *") XrPassthroughLayerCreateInfoFB createInfo, @NativeType("XrPassthroughLayerFB *") PointerBuffer outLayer) {
        if (CHECKS) {
            check(outLayer, 1);
        }
        return nxrCreatePassthroughLayerFB(session, createInfo.address(), memAddress(outLayer));
    }

    // --- [ xrDestroyPassthroughLayerFB ] ---

    /** {@code XrResult xrDestroyPassthroughLayerFB(XrPassthroughLayerFB layer)} */
    public static @NativeType("XrResult") int xrDestroyPassthroughLayerFB(XrPassthroughLayerFB layer) {
        var __functionAddress = layer.capabilities().xrDestroyPassthroughLayerFB;
        return $.DestroyPassthroughLayerFB(__functionAddress, layer.address());
    }

    // --- [ xrPassthroughLayerPauseFB ] ---

    /** {@code XrResult xrPassthroughLayerPauseFB(XrPassthroughLayerFB layer)} */
    public static @NativeType("XrResult") int xrPassthroughLayerPauseFB(XrPassthroughLayerFB layer) {
        var __functionAddress = layer.capabilities().xrPassthroughLayerPauseFB;
        return $.PassthroughLayerPauseFB(__functionAddress, layer.address());
    }

    // --- [ xrPassthroughLayerResumeFB ] ---

    /** {@code XrResult xrPassthroughLayerResumeFB(XrPassthroughLayerFB layer)} */
    public static @NativeType("XrResult") int xrPassthroughLayerResumeFB(XrPassthroughLayerFB layer) {
        var __functionAddress = layer.capabilities().xrPassthroughLayerResumeFB;
        return $.PassthroughLayerResumeFB(__functionAddress, layer.address());
    }

    // --- [ xrPassthroughLayerSetStyleFB ] ---

    /** {@code XrResult xrPassthroughLayerSetStyleFB(XrPassthroughLayerFB layer, XrPassthroughStyleFB const * style)} */
    public static int nxrPassthroughLayerSetStyleFB(XrPassthroughLayerFB layer, long style) {
        var __functionAddress = layer.capabilities().xrPassthroughLayerSetStyleFB;
        return $.PassthroughLayerSetStyleFB(__functionAddress, layer.address(), style);
    }

    /** {@code XrResult xrPassthroughLayerSetStyleFB(XrPassthroughLayerFB layer, XrPassthroughStyleFB const * style)} */
    public static @NativeType("XrResult") int xrPassthroughLayerSetStyleFB(XrPassthroughLayerFB layer, @NativeType("XrPassthroughStyleFB const *") XrPassthroughStyleFB style) {
        return nxrPassthroughLayerSetStyleFB(layer, style.address());
    }

    // --- [ xrCreateGeometryInstanceFB ] ---

    /** {@code XrResult xrCreateGeometryInstanceFB(XrSession session, XrGeometryInstanceCreateInfoFB const * createInfo, XrGeometryInstanceFB * outGeometryInstance)} */
    public static int nxrCreateGeometryInstanceFB(XrSession session, long createInfo, long outGeometryInstance) {
        var __functionAddress = session.capabilities().xrCreateGeometryInstanceFB;
        if (CHECKS) {
            XrGeometryInstanceCreateInfoFB.validate(createInfo);
        }
        return $.CreateGeometryInstanceFB(__functionAddress, session.address(), createInfo, outGeometryInstance);
    }

    /** {@code XrResult xrCreateGeometryInstanceFB(XrSession session, XrGeometryInstanceCreateInfoFB const * createInfo, XrGeometryInstanceFB * outGeometryInstance)} */
    public static @NativeType("XrResult") int xrCreateGeometryInstanceFB(XrSession session, @NativeType("XrGeometryInstanceCreateInfoFB const *") XrGeometryInstanceCreateInfoFB createInfo, @NativeType("XrGeometryInstanceFB *") PointerBuffer outGeometryInstance) {
        if (CHECKS) {
            check(outGeometryInstance, 1);
        }
        return nxrCreateGeometryInstanceFB(session, createInfo.address(), memAddress(outGeometryInstance));
    }

    // --- [ xrDestroyGeometryInstanceFB ] ---

    /** {@code XrResult xrDestroyGeometryInstanceFB(XrGeometryInstanceFB instance)} */
    public static @NativeType("XrResult") int xrDestroyGeometryInstanceFB(XrGeometryInstanceFB instance) {
        var __functionAddress = instance.capabilities().xrDestroyGeometryInstanceFB;
        return $.DestroyGeometryInstanceFB(__functionAddress, instance.address());
    }

    // --- [ xrGeometryInstanceSetTransformFB ] ---

    /** {@code XrResult xrGeometryInstanceSetTransformFB(XrGeometryInstanceFB instance, XrGeometryInstanceTransformFB const * transformation)} */
    public static int nxrGeometryInstanceSetTransformFB(XrGeometryInstanceFB instance, long transformation) {
        var __functionAddress = instance.capabilities().xrGeometryInstanceSetTransformFB;
        if (CHECKS) {
            XrGeometryInstanceTransformFB.validate(transformation);
        }
        return $.GeometryInstanceSetTransformFB(__functionAddress, instance.address(), transformation);
    }

    /** {@code XrResult xrGeometryInstanceSetTransformFB(XrGeometryInstanceFB instance, XrGeometryInstanceTransformFB const * transformation)} */
    public static @NativeType("XrResult") int xrGeometryInstanceSetTransformFB(XrGeometryInstanceFB instance, @NativeType("XrGeometryInstanceTransformFB const *") XrGeometryInstanceTransformFB transformation) {
        return nxrGeometryInstanceSetTransformFB(instance, transformation.address());
    }

}