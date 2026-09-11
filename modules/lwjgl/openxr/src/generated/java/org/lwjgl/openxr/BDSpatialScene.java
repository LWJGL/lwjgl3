/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class BDSpatialScene {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CaptureSceneAsyncBD(MemorySegment __functionAddress, @FFMPointer long provider, @FFMPointer long info, @FFMPointer long future);
        int CaptureSceneCompleteBD(MemorySegment __functionAddress, @FFMPointer long provider, long future, @FFMPointer long completion);
    }

    public static final int XR_BD_spatial_scene_SPEC_VERSION = 1;

    public static final String XR_BD_SPATIAL_SCENE_EXTENSION_NAME = "XR_BD_spatial_scene";

    public static final int
        XR_TYPE_SYSTEM_SPATIAL_SCENE_PROPERTIES_BD = 1000392000,
        XR_TYPE_SCENE_CAPTURE_INFO_BD              = 1000392001;

    public static final int XR_SENSE_DATA_PROVIDER_TYPE_SCENE_BD = 1000392000;

    public static final int XR_ERROR_SCENE_CAPTURE_FAILURE_BD = -1000392000;

    protected BDSpatialScene() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCaptureSceneAsyncBD ] ---

    /** {@code XrResult xrCaptureSceneAsyncBD(XrSenseDataProviderBD provider, XrSceneCaptureInfoBD const * info, XrFutureEXT * future)} */
    public static int nxrCaptureSceneAsyncBD(XrSenseDataProviderBD provider, long info, long future) {
        var __functionAddress = provider.capabilities().xrCaptureSceneAsyncBD;
        return $.CaptureSceneAsyncBD(__functionAddress, provider.address(), info, future);
    }

    /** {@code XrResult xrCaptureSceneAsyncBD(XrSenseDataProviderBD provider, XrSceneCaptureInfoBD const * info, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCaptureSceneAsyncBD(XrSenseDataProviderBD provider, @NativeType("XrSceneCaptureInfoBD const *") XrSceneCaptureInfoBD info, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCaptureSceneAsyncBD(provider, info.address(), memAddress(future));
    }

    // --- [ xrCaptureSceneCompleteBD ] ---

    /** {@code XrResult xrCaptureSceneCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static int nxrCaptureSceneCompleteBD(XrSenseDataProviderBD provider, long future, long completion) {
        var __functionAddress = provider.capabilities().xrCaptureSceneCompleteBD;
        return $.CaptureSceneCompleteBD(__functionAddress, provider.address(), future, completion);
    }

    /** {@code XrResult xrCaptureSceneCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static @NativeType("XrResult") int xrCaptureSceneCompleteBD(XrSenseDataProviderBD provider, @NativeType("XrFutureEXT") long future, @NativeType("XrFutureCompletionEXT *") XrFutureCompletionEXT completion) {
        return nxrCaptureSceneCompleteBD(provider, future, completion.address());
    }

}