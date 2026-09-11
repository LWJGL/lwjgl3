/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTInteractionRenderModel {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateInteractionRenderModelIdsEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long getInfo, @FFMUnsigned int renderModelIdCapacityInput, @FFMPointer long renderModelIdCountOutput, @FFMNullable @FFMPointer long renderModelIds);
        int EnumerateRenderModelSubactionPathsEXT(MemorySegment __functionAddress, @FFMPointer long renderModel, @FFMNullable @FFMPointer long info, @FFMUnsigned int pathCapacityInput, @FFMPointer long pathCountOutput, @FFMNullable @FFMPointer long paths);
        int GetRenderModelPoseTopLevelUserPathEXT(MemorySegment __functionAddress, @FFMPointer long renderModel, @FFMPointer long info, @FFMPointer long topLevelUserPath);
    }

    public static final int XR_EXT_interaction_render_model_SPEC_VERSION = 1;

    public static final String XR_EXT_INTERACTION_RENDER_MODEL_EXTENSION_NAME = "XR_EXT_interaction_render_model";

    public static final int
        XR_TYPE_INTERACTION_RENDER_MODEL_IDS_ENUMERATE_INFO_EXT           = 1000301000,
        XR_TYPE_INTERACTION_RENDER_MODEL_SUBACTION_PATH_INFO_EXT          = 1000301001,
        XR_TYPE_EVENT_DATA_INTERACTION_RENDER_MODELS_CHANGED_EXT          = 1000301002,
        XR_TYPE_INTERACTION_RENDER_MODEL_TOP_LEVEL_USER_PATH_GET_INFO_EXT = 1000301003;

    public static final int XR_ERROR_NOT_INTERACTION_RENDER_MODEL_EXT = -1000301000;

    protected EXTInteractionRenderModel() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateInteractionRenderModelIdsEXT ] ---

    /** {@code XrResult xrEnumerateInteractionRenderModelIdsEXT(XrSession session, XrInteractionRenderModelIdsEnumerateInfoEXT const * getInfo, uint32_t renderModelIdCapacityInput, uint32_t * renderModelIdCountOutput, XrRenderModelIdEXT * renderModelIds)} */
    public static int nxrEnumerateInteractionRenderModelIdsEXT(XrSession session, long getInfo, int renderModelIdCapacityInput, long renderModelIdCountOutput, long renderModelIds) {
        var __functionAddress = session.capabilities().xrEnumerateInteractionRenderModelIdsEXT;
        return $.EnumerateInteractionRenderModelIdsEXT(__functionAddress, session.address(), getInfo, renderModelIdCapacityInput, renderModelIdCountOutput, renderModelIds);
    }

    /** {@code XrResult xrEnumerateInteractionRenderModelIdsEXT(XrSession session, XrInteractionRenderModelIdsEnumerateInfoEXT const * getInfo, uint32_t renderModelIdCapacityInput, uint32_t * renderModelIdCountOutput, XrRenderModelIdEXT * renderModelIds)} */
    public static @NativeType("XrResult") int xrEnumerateInteractionRenderModelIdsEXT(XrSession session, @NativeType("XrInteractionRenderModelIdsEnumerateInfoEXT const *") XrInteractionRenderModelIdsEnumerateInfoEXT getInfo, @NativeType("uint32_t *") IntBuffer renderModelIdCountOutput, @Nullable @NativeType("XrRenderModelIdEXT *") LongBuffer renderModelIds) {
        if (CHECKS) {
            check(renderModelIdCountOutput, 1);
        }
        return nxrEnumerateInteractionRenderModelIdsEXT(session, getInfo.address(), remainingSafe(renderModelIds), memAddress(renderModelIdCountOutput), memAddressSafe(renderModelIds));
    }

    // --- [ xrEnumerateRenderModelSubactionPathsEXT ] ---

    /** {@code XrResult xrEnumerateRenderModelSubactionPathsEXT(XrRenderModelEXT renderModel, XrInteractionRenderModelSubactionPathInfoEXT const * info, uint32_t pathCapacityInput, uint32_t * pathCountOutput, XrPath * paths)} */
    public static int nxrEnumerateRenderModelSubactionPathsEXT(XrRenderModelEXT renderModel, long info, int pathCapacityInput, long pathCountOutput, long paths) {
        var __functionAddress = renderModel.capabilities().xrEnumerateRenderModelSubactionPathsEXT;
        return $.EnumerateRenderModelSubactionPathsEXT(__functionAddress, renderModel.address(), info, pathCapacityInput, pathCountOutput, paths);
    }

    /** {@code XrResult xrEnumerateRenderModelSubactionPathsEXT(XrRenderModelEXT renderModel, XrInteractionRenderModelSubactionPathInfoEXT const * info, uint32_t pathCapacityInput, uint32_t * pathCountOutput, XrPath * paths)} */
    public static @NativeType("XrResult") int xrEnumerateRenderModelSubactionPathsEXT(XrRenderModelEXT renderModel, @Nullable @NativeType("XrInteractionRenderModelSubactionPathInfoEXT const *") XrInteractionRenderModelSubactionPathInfoEXT info, @NativeType("uint32_t *") IntBuffer pathCountOutput, @Nullable @NativeType("XrPath *") LongBuffer paths) {
        if (CHECKS) {
            check(pathCountOutput, 1);
        }
        return nxrEnumerateRenderModelSubactionPathsEXT(renderModel, memAddressSafe(info), remainingSafe(paths), memAddress(pathCountOutput), memAddressSafe(paths));
    }

    // --- [ xrGetRenderModelPoseTopLevelUserPathEXT ] ---

    /** {@code XrResult xrGetRenderModelPoseTopLevelUserPathEXT(XrRenderModelEXT renderModel, XrInteractionRenderModelTopLevelUserPathGetInfoEXT const * info, XrPath * topLevelUserPath)} */
    public static int nxrGetRenderModelPoseTopLevelUserPathEXT(XrRenderModelEXT renderModel, long info, long topLevelUserPath) {
        var __functionAddress = renderModel.capabilities().xrGetRenderModelPoseTopLevelUserPathEXT;
        if (CHECKS) {
            XrInteractionRenderModelTopLevelUserPathGetInfoEXT.validate(info);
        }
        return $.GetRenderModelPoseTopLevelUserPathEXT(__functionAddress, renderModel.address(), info, topLevelUserPath);
    }

    /** {@code XrResult xrGetRenderModelPoseTopLevelUserPathEXT(XrRenderModelEXT renderModel, XrInteractionRenderModelTopLevelUserPathGetInfoEXT const * info, XrPath * topLevelUserPath)} */
    public static @NativeType("XrResult") int xrGetRenderModelPoseTopLevelUserPathEXT(XrRenderModelEXT renderModel, @NativeType("XrInteractionRenderModelTopLevelUserPathGetInfoEXT const *") XrInteractionRenderModelTopLevelUserPathGetInfoEXT info, @NativeType("XrPath *") LongBuffer topLevelUserPath) {
        if (CHECKS) {
            check(topLevelUserPath, 1);
        }
        return nxrGetRenderModelPoseTopLevelUserPathEXT(renderModel, info.address(), memAddress(topLevelUserPath));
    }

}