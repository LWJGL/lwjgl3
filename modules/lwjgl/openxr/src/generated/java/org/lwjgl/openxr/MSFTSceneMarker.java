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

public class MSFTSceneMarker {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetSceneMarkerRawDataMSFT(MemorySegment __functionAddress, @FFMPointer long scene, @FFMPointer long markerId, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetSceneMarkerDecodedStringMSFT(MemorySegment __functionAddress, @FFMPointer long scene, @FFMPointer long markerId, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
    }

    public static final int XR_MSFT_scene_marker_SPEC_VERSION = 1;

    public static final String XR_MSFT_SCENE_MARKER_EXTENSION_NAME = "XR_MSFT_scene_marker";

    public static final int XR_SCENE_COMPUTE_FEATURE_MARKER_MSFT = 1000147000;

    public static final int XR_SCENE_COMPONENT_TYPE_MARKER_MSFT = 1000147000;

    public static final int
        XR_TYPE_SCENE_MARKERS_MSFT            = 1000147000,
        XR_TYPE_SCENE_MARKER_TYPE_FILTER_MSFT = 1000147001,
        XR_TYPE_SCENE_MARKER_QR_CODES_MSFT    = 1000147002;

    public static final int XR_SCENE_MARKER_DATA_NOT_STRING_MSFT = 1000147000;

    public static final int XR_SCENE_MARKER_TYPE_QR_CODE_MSFT = 1;

    public static final int
        XR_SCENE_MARKER_QR_CODE_SYMBOL_TYPE_QR_CODE_MSFT       = 1,
        XR_SCENE_MARKER_QR_CODE_SYMBOL_TYPE_MICRO_QR_CODE_MSFT = 2;

    protected MSFTSceneMarker() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetSceneMarkerRawDataMSFT ] ---

    /** {@code XrResult xrGetSceneMarkerRawDataMSFT(XrSceneMSFT scene, XrUuidMSFT const * markerId, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint8_t * buffer)} */
    public static int nxrGetSceneMarkerRawDataMSFT(XrSceneMSFT scene, long markerId, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = scene.capabilities().xrGetSceneMarkerRawDataMSFT;
        return $.GetSceneMarkerRawDataMSFT(__functionAddress, scene.address(), markerId, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetSceneMarkerRawDataMSFT(XrSceneMSFT scene, XrUuidMSFT const * markerId, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint8_t * buffer)} */
    public static @NativeType("XrResult") int xrGetSceneMarkerRawDataMSFT(XrSceneMSFT scene, @NativeType("XrUuidMSFT const *") XrUuidMSFT markerId, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("uint8_t *") ByteBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetSceneMarkerRawDataMSFT(scene, markerId.address(), remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetSceneMarkerDecodedStringMSFT ] ---

    /** {@code XrResult xrGetSceneMarkerDecodedStringMSFT(XrSceneMSFT scene, XrUuidMSFT const * markerId, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static int nxrGetSceneMarkerDecodedStringMSFT(XrSceneMSFT scene, long markerId, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = scene.capabilities().xrGetSceneMarkerDecodedStringMSFT;
        return $.GetSceneMarkerDecodedStringMSFT(__functionAddress, scene.address(), markerId, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetSceneMarkerDecodedStringMSFT(XrSceneMSFT scene, XrUuidMSFT const * markerId, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static @NativeType("XrResult") int xrGetSceneMarkerDecodedStringMSFT(XrSceneMSFT scene, @NativeType("XrUuidMSFT const *") XrUuidMSFT markerId, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("char *") ByteBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetSceneMarkerDecodedStringMSFT(scene, markerId.address(), remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

}