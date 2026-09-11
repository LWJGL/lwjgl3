/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class MSFTSpatialGraphBridge {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpatialGraphNodeSpaceMSFT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long space);
        int TryCreateSpatialGraphStaticNodeBindingMSFT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long nodeBinding);
        int DestroySpatialGraphNodeBindingMSFT(MemorySegment __functionAddress, @FFMPointer long nodeBinding);
        int GetSpatialGraphNodeBindingPropertiesMSFT(MemorySegment __functionAddress, @FFMPointer long nodeBinding, @FFMNullable @FFMPointer long getInfo, @FFMPointer long properties);
    }

    public static final int XR_MSFT_spatial_graph_bridge_SPEC_VERSION = 2;

    public static final String XR_MSFT_SPATIAL_GRAPH_BRIDGE_EXTENSION_NAME = "XR_MSFT_spatial_graph_bridge";

    public static final int XR_GUID_SIZE_MSFT = 16;

    public static final int XR_OBJECT_TYPE_SPATIAL_GRAPH_NODE_BINDING_MSFT = 1000049000;

    public static final int
        XR_TYPE_SPATIAL_GRAPH_NODE_SPACE_CREATE_INFO_MSFT           = 1000049000,
        XR_TYPE_SPATIAL_GRAPH_STATIC_NODE_BINDING_CREATE_INFO_MSFT  = 1000049001,
        XR_TYPE_SPATIAL_GRAPH_NODE_BINDING_PROPERTIES_GET_INFO_MSFT = 1000049002,
        XR_TYPE_SPATIAL_GRAPH_NODE_BINDING_PROPERTIES_MSFT          = 1000049003;

    public static final int
        XR_SPATIAL_GRAPH_NODE_TYPE_STATIC_MSFT  = 1,
        XR_SPATIAL_GRAPH_NODE_TYPE_DYNAMIC_MSFT = 2;

    protected MSFTSpatialGraphBridge() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialGraphNodeSpaceMSFT ] ---

    /** {@code XrResult xrCreateSpatialGraphNodeSpaceMSFT(XrSession session, XrSpatialGraphNodeSpaceCreateInfoMSFT const * createInfo, XrSpace * space)} */
    public static int nxrCreateSpatialGraphNodeSpaceMSFT(XrSession session, long createInfo, long space) {
        var __functionAddress = session.capabilities().xrCreateSpatialGraphNodeSpaceMSFT;
        return $.CreateSpatialGraphNodeSpaceMSFT(__functionAddress, session.address(), createInfo, space);
    }

    /** {@code XrResult xrCreateSpatialGraphNodeSpaceMSFT(XrSession session, XrSpatialGraphNodeSpaceCreateInfoMSFT const * createInfo, XrSpace * space)} */
    public static @NativeType("XrResult") int xrCreateSpatialGraphNodeSpaceMSFT(XrSession session, @NativeType("XrSpatialGraphNodeSpaceCreateInfoMSFT const *") XrSpatialGraphNodeSpaceCreateInfoMSFT createInfo, @NativeType("XrSpace *") PointerBuffer space) {
        if (CHECKS) {
            check(space, 1);
        }
        return nxrCreateSpatialGraphNodeSpaceMSFT(session, createInfo.address(), memAddress(space));
    }

    // --- [ xrTryCreateSpatialGraphStaticNodeBindingMSFT ] ---

    /** {@code XrResult xrTryCreateSpatialGraphStaticNodeBindingMSFT(XrSession session, XrSpatialGraphStaticNodeBindingCreateInfoMSFT const * createInfo, XrSpatialGraphNodeBindingMSFT * nodeBinding)} */
    public static int nxrTryCreateSpatialGraphStaticNodeBindingMSFT(XrSession session, long createInfo, long nodeBinding) {
        var __functionAddress = session.capabilities().xrTryCreateSpatialGraphStaticNodeBindingMSFT;
        if (CHECKS) {
            XrSpatialGraphStaticNodeBindingCreateInfoMSFT.validate(createInfo);
        }
        return $.TryCreateSpatialGraphStaticNodeBindingMSFT(__functionAddress, session.address(), createInfo, nodeBinding);
    }

    /** {@code XrResult xrTryCreateSpatialGraphStaticNodeBindingMSFT(XrSession session, XrSpatialGraphStaticNodeBindingCreateInfoMSFT const * createInfo, XrSpatialGraphNodeBindingMSFT * nodeBinding)} */
    public static @NativeType("XrResult") int xrTryCreateSpatialGraphStaticNodeBindingMSFT(XrSession session, @NativeType("XrSpatialGraphStaticNodeBindingCreateInfoMSFT const *") XrSpatialGraphStaticNodeBindingCreateInfoMSFT createInfo, @NativeType("XrSpatialGraphNodeBindingMSFT *") PointerBuffer nodeBinding) {
        if (CHECKS) {
            check(nodeBinding, 1);
        }
        return nxrTryCreateSpatialGraphStaticNodeBindingMSFT(session, createInfo.address(), memAddress(nodeBinding));
    }

    // --- [ xrDestroySpatialGraphNodeBindingMSFT ] ---

    /** {@code XrResult xrDestroySpatialGraphNodeBindingMSFT(XrSpatialGraphNodeBindingMSFT nodeBinding)} */
    public static @NativeType("XrResult") int xrDestroySpatialGraphNodeBindingMSFT(XrSpatialGraphNodeBindingMSFT nodeBinding) {
        var __functionAddress = nodeBinding.capabilities().xrDestroySpatialGraphNodeBindingMSFT;
        return $.DestroySpatialGraphNodeBindingMSFT(__functionAddress, nodeBinding.address());
    }

    // --- [ xrGetSpatialGraphNodeBindingPropertiesMSFT ] ---

    /** {@code XrResult xrGetSpatialGraphNodeBindingPropertiesMSFT(XrSpatialGraphNodeBindingMSFT nodeBinding, XrSpatialGraphNodeBindingPropertiesGetInfoMSFT const * getInfo, XrSpatialGraphNodeBindingPropertiesMSFT * properties)} */
    public static int nxrGetSpatialGraphNodeBindingPropertiesMSFT(XrSpatialGraphNodeBindingMSFT nodeBinding, long getInfo, long properties) {
        var __functionAddress = nodeBinding.capabilities().xrGetSpatialGraphNodeBindingPropertiesMSFT;
        return $.GetSpatialGraphNodeBindingPropertiesMSFT(__functionAddress, nodeBinding.address(), getInfo, properties);
    }

    /** {@code XrResult xrGetSpatialGraphNodeBindingPropertiesMSFT(XrSpatialGraphNodeBindingMSFT nodeBinding, XrSpatialGraphNodeBindingPropertiesGetInfoMSFT const * getInfo, XrSpatialGraphNodeBindingPropertiesMSFT * properties)} */
    public static @NativeType("XrResult") int xrGetSpatialGraphNodeBindingPropertiesMSFT(XrSpatialGraphNodeBindingMSFT nodeBinding, @Nullable @NativeType("XrSpatialGraphNodeBindingPropertiesGetInfoMSFT const *") XrSpatialGraphNodeBindingPropertiesGetInfoMSFT getInfo, @NativeType("XrSpatialGraphNodeBindingPropertiesMSFT *") XrSpatialGraphNodeBindingPropertiesMSFT properties) {
        return nxrGetSpatialGraphNodeBindingPropertiesMSFT(nodeBinding, memAddressSafe(getInfo), properties.address());
    }

}