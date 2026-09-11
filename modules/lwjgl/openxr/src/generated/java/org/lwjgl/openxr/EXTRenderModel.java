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

public class EXTRenderModel {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateRenderModelEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long renderModel);
        int DestroyRenderModelEXT(MemorySegment __functionAddress, @FFMPointer long renderModel);
        int GetRenderModelPropertiesEXT(MemorySegment __functionAddress, @FFMPointer long renderModel, @FFMNullable @FFMPointer long getInfo, @FFMPointer long properties);
        int CreateRenderModelSpaceEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long space);
        int CreateRenderModelAssetEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long asset);
        int DestroyRenderModelAssetEXT(MemorySegment __functionAddress, @FFMPointer long asset);
        int GetRenderModelAssetDataEXT(MemorySegment __functionAddress, @FFMPointer long asset, @FFMNullable @FFMPointer long getInfo, @FFMPointer long buffer);
        int GetRenderModelAssetPropertiesEXT(MemorySegment __functionAddress, @FFMPointer long asset, @FFMNullable @FFMPointer long getInfo, @FFMPointer long properties);
        int GetRenderModelStateEXT(MemorySegment __functionAddress, @FFMPointer long renderModel, @FFMPointer long getInfo, @FFMPointer long state);
    }

    public static final int XR_EXT_render_model_SPEC_VERSION = 1;

    public static final String XR_EXT_RENDER_MODEL_EXTENSION_NAME = "XR_EXT_render_model";

    public static final int XR_NULL_RENDER_MODEL_ID_EXT = 0;

    public static final int XR_MAX_RENDER_MODEL_ASSET_NODE_NAME_SIZE_EXT = 64;

    public static final int
        XR_OBJECT_TYPE_RENDER_MODEL_EXT       = 1000300000,
        XR_OBJECT_TYPE_RENDER_MODEL_ASSET_EXT = 1000300001;

    public static final int
        XR_TYPE_RENDER_MODEL_CREATE_INFO_EXT               = 1000300000,
        XR_TYPE_RENDER_MODEL_PROPERTIES_GET_INFO_EXT       = 1000300001,
        XR_TYPE_RENDER_MODEL_PROPERTIES_EXT                = 1000300002,
        XR_TYPE_RENDER_MODEL_SPACE_CREATE_INFO_EXT         = 1000300003,
        XR_TYPE_RENDER_MODEL_STATE_GET_INFO_EXT            = 1000300004,
        XR_TYPE_RENDER_MODEL_STATE_EXT                     = 1000300005,
        XR_TYPE_RENDER_MODEL_ASSET_CREATE_INFO_EXT         = 1000300006,
        XR_TYPE_RENDER_MODEL_ASSET_DATA_GET_INFO_EXT       = 1000300007,
        XR_TYPE_RENDER_MODEL_ASSET_DATA_EXT                = 1000300008,
        XR_TYPE_RENDER_MODEL_ASSET_PROPERTIES_GET_INFO_EXT = 1000300009,
        XR_TYPE_RENDER_MODEL_ASSET_PROPERTIES_EXT          = 1000300010;

    public static final int
        XR_ERROR_RENDER_MODEL_ID_INVALID_EXT              = -1000300000,
        XR_ERROR_RENDER_MODEL_ASSET_UNAVAILABLE_EXT       = -1000300001,
        XR_ERROR_RENDER_MODEL_GLTF_EXTENSION_REQUIRED_EXT = -1000300002;

    protected EXTRenderModel() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateRenderModelEXT ] ---

    /** {@code XrResult xrCreateRenderModelEXT(XrSession session, XrRenderModelCreateInfoEXT const * createInfo, XrRenderModelEXT * renderModel)} */
    public static int nxrCreateRenderModelEXT(XrSession session, long createInfo, long renderModel) {
        var __functionAddress = session.capabilities().xrCreateRenderModelEXT;
        return $.CreateRenderModelEXT(__functionAddress, session.address(), createInfo, renderModel);
    }

    /** {@code XrResult xrCreateRenderModelEXT(XrSession session, XrRenderModelCreateInfoEXT const * createInfo, XrRenderModelEXT * renderModel)} */
    public static @NativeType("XrResult") int xrCreateRenderModelEXT(XrSession session, @NativeType("XrRenderModelCreateInfoEXT const *") XrRenderModelCreateInfoEXT createInfo, @NativeType("XrRenderModelEXT *") PointerBuffer renderModel) {
        if (CHECKS) {
            check(renderModel, 1);
        }
        return nxrCreateRenderModelEXT(session, createInfo.address(), memAddress(renderModel));
    }

    // --- [ xrDestroyRenderModelEXT ] ---

    /** {@code XrResult xrDestroyRenderModelEXT(XrRenderModelEXT renderModel)} */
    public static @NativeType("XrResult") int xrDestroyRenderModelEXT(XrRenderModelEXT renderModel) {
        var __functionAddress = renderModel.capabilities().xrDestroyRenderModelEXT;
        return $.DestroyRenderModelEXT(__functionAddress, renderModel.address());
    }

    // --- [ xrGetRenderModelPropertiesEXT ] ---

    /** {@code XrResult xrGetRenderModelPropertiesEXT(XrRenderModelEXT renderModel, XrRenderModelPropertiesGetInfoEXT const * getInfo, XrRenderModelPropertiesEXT * properties)} */
    public static int nxrGetRenderModelPropertiesEXT(XrRenderModelEXT renderModel, long getInfo, long properties) {
        var __functionAddress = renderModel.capabilities().xrGetRenderModelPropertiesEXT;
        return $.GetRenderModelPropertiesEXT(__functionAddress, renderModel.address(), getInfo, properties);
    }

    /** {@code XrResult xrGetRenderModelPropertiesEXT(XrRenderModelEXT renderModel, XrRenderModelPropertiesGetInfoEXT const * getInfo, XrRenderModelPropertiesEXT * properties)} */
    public static @NativeType("XrResult") int xrGetRenderModelPropertiesEXT(XrRenderModelEXT renderModel, @Nullable @NativeType("XrRenderModelPropertiesGetInfoEXT const *") XrRenderModelPropertiesGetInfoEXT getInfo, @NativeType("XrRenderModelPropertiesEXT *") XrRenderModelPropertiesEXT properties) {
        return nxrGetRenderModelPropertiesEXT(renderModel, memAddressSafe(getInfo), properties.address());
    }

    // --- [ xrCreateRenderModelSpaceEXT ] ---

    /** {@code XrResult xrCreateRenderModelSpaceEXT(XrSession session, XrRenderModelSpaceCreateInfoEXT const * createInfo, XrSpace * space)} */
    public static int nxrCreateRenderModelSpaceEXT(XrSession session, long createInfo, long space) {
        var __functionAddress = session.capabilities().xrCreateRenderModelSpaceEXT;
        if (CHECKS) {
            XrRenderModelSpaceCreateInfoEXT.validate(createInfo);
        }
        return $.CreateRenderModelSpaceEXT(__functionAddress, session.address(), createInfo, space);
    }

    /** {@code XrResult xrCreateRenderModelSpaceEXT(XrSession session, XrRenderModelSpaceCreateInfoEXT const * createInfo, XrSpace * space)} */
    public static @NativeType("XrResult") int xrCreateRenderModelSpaceEXT(XrSession session, @NativeType("XrRenderModelSpaceCreateInfoEXT const *") XrRenderModelSpaceCreateInfoEXT createInfo, @NativeType("XrSpace *") PointerBuffer space) {
        if (CHECKS) {
            check(space, 1);
        }
        return nxrCreateRenderModelSpaceEXT(session, createInfo.address(), memAddress(space));
    }

    // --- [ xrCreateRenderModelAssetEXT ] ---

    /** {@code XrResult xrCreateRenderModelAssetEXT(XrSession session, XrRenderModelAssetCreateInfoEXT const * createInfo, XrRenderModelAssetEXT * asset)} */
    public static int nxrCreateRenderModelAssetEXT(XrSession session, long createInfo, long asset) {
        var __functionAddress = session.capabilities().xrCreateRenderModelAssetEXT;
        return $.CreateRenderModelAssetEXT(__functionAddress, session.address(), createInfo, asset);
    }

    /** {@code XrResult xrCreateRenderModelAssetEXT(XrSession session, XrRenderModelAssetCreateInfoEXT const * createInfo, XrRenderModelAssetEXT * asset)} */
    public static @NativeType("XrResult") int xrCreateRenderModelAssetEXT(XrSession session, @NativeType("XrRenderModelAssetCreateInfoEXT const *") XrRenderModelAssetCreateInfoEXT createInfo, @NativeType("XrRenderModelAssetEXT *") PointerBuffer asset) {
        if (CHECKS) {
            check(asset, 1);
        }
        return nxrCreateRenderModelAssetEXT(session, createInfo.address(), memAddress(asset));
    }

    // --- [ xrDestroyRenderModelAssetEXT ] ---

    /** {@code XrResult xrDestroyRenderModelAssetEXT(XrRenderModelAssetEXT asset)} */
    public static @NativeType("XrResult") int xrDestroyRenderModelAssetEXT(XrRenderModelAssetEXT asset) {
        var __functionAddress = asset.capabilities().xrDestroyRenderModelAssetEXT;
        return $.DestroyRenderModelAssetEXT(__functionAddress, asset.address());
    }

    // --- [ xrGetRenderModelAssetDataEXT ] ---

    /** {@code XrResult xrGetRenderModelAssetDataEXT(XrRenderModelAssetEXT asset, XrRenderModelAssetDataGetInfoEXT const * getInfo, XrRenderModelAssetDataEXT * buffer)} */
    public static int nxrGetRenderModelAssetDataEXT(XrRenderModelAssetEXT asset, long getInfo, long buffer) {
        var __functionAddress = asset.capabilities().xrGetRenderModelAssetDataEXT;
        return $.GetRenderModelAssetDataEXT(__functionAddress, asset.address(), getInfo, buffer);
    }

    /** {@code XrResult xrGetRenderModelAssetDataEXT(XrRenderModelAssetEXT asset, XrRenderModelAssetDataGetInfoEXT const * getInfo, XrRenderModelAssetDataEXT * buffer)} */
    public static @NativeType("XrResult") int xrGetRenderModelAssetDataEXT(XrRenderModelAssetEXT asset, @Nullable @NativeType("XrRenderModelAssetDataGetInfoEXT const *") XrRenderModelAssetDataGetInfoEXT getInfo, @NativeType("XrRenderModelAssetDataEXT *") XrRenderModelAssetDataEXT buffer) {
        return nxrGetRenderModelAssetDataEXT(asset, memAddressSafe(getInfo), buffer.address());
    }

    // --- [ xrGetRenderModelAssetPropertiesEXT ] ---

    /** {@code XrResult xrGetRenderModelAssetPropertiesEXT(XrRenderModelAssetEXT asset, XrRenderModelAssetPropertiesGetInfoEXT const * getInfo, XrRenderModelAssetPropertiesEXT * properties)} */
    public static int nxrGetRenderModelAssetPropertiesEXT(XrRenderModelAssetEXT asset, long getInfo, long properties) {
        var __functionAddress = asset.capabilities().xrGetRenderModelAssetPropertiesEXT;
        return $.GetRenderModelAssetPropertiesEXT(__functionAddress, asset.address(), getInfo, properties);
    }

    /** {@code XrResult xrGetRenderModelAssetPropertiesEXT(XrRenderModelAssetEXT asset, XrRenderModelAssetPropertiesGetInfoEXT const * getInfo, XrRenderModelAssetPropertiesEXT * properties)} */
    public static @NativeType("XrResult") int xrGetRenderModelAssetPropertiesEXT(XrRenderModelAssetEXT asset, @Nullable @NativeType("XrRenderModelAssetPropertiesGetInfoEXT const *") XrRenderModelAssetPropertiesGetInfoEXT getInfo, @NativeType("XrRenderModelAssetPropertiesEXT *") XrRenderModelAssetPropertiesEXT properties) {
        return nxrGetRenderModelAssetPropertiesEXT(asset, memAddressSafe(getInfo), properties.address());
    }

    // --- [ xrGetRenderModelStateEXT ] ---

    /** {@code XrResult xrGetRenderModelStateEXT(XrRenderModelEXT renderModel, XrRenderModelStateGetInfoEXT const * getInfo, XrRenderModelStateEXT * state)} */
    public static int nxrGetRenderModelStateEXT(XrRenderModelEXT renderModel, long getInfo, long state) {
        var __functionAddress = renderModel.capabilities().xrGetRenderModelStateEXT;
        return $.GetRenderModelStateEXT(__functionAddress, renderModel.address(), getInfo, state);
    }

    /** {@code XrResult xrGetRenderModelStateEXT(XrRenderModelEXT renderModel, XrRenderModelStateGetInfoEXT const * getInfo, XrRenderModelStateEXT * state)} */
    public static @NativeType("XrResult") int xrGetRenderModelStateEXT(XrRenderModelEXT renderModel, @NativeType("XrRenderModelStateGetInfoEXT const *") XrRenderModelStateGetInfoEXT getInfo, @NativeType("XrRenderModelStateEXT *") XrRenderModelStateEXT state) {
        return nxrGetRenderModelStateEXT(renderModel, getInfo.address(), state.address());
    }

}