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

public class MSFTSceneUnderstandingSerialization {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int DeserializeSceneMSFT(MemorySegment __functionAddress, @FFMPointer long sceneObserver, @FFMPointer long deserializeInfo);
        int GetSerializedSceneFragmentDataMSFT(MemorySegment __functionAddress, @FFMPointer long scene, @FFMPointer long getInfo, @FFMUnsigned int countInput, @FFMPointer long readOutput, @FFMNullable @FFMPointer long buffer);
    }

    public static final int XR_MSFT_scene_understanding_serialization_SPEC_VERSION = 2;

    public static final String XR_MSFT_SCENE_UNDERSTANDING_SERIALIZATION_EXTENSION_NAME = "XR_MSFT_scene_understanding_serialization";

    public static final int
        XR_TYPE_SERIALIZED_SCENE_FRAGMENT_DATA_GET_INFO_MSFT = 1000098000,
        XR_TYPE_SCENE_DESERIALIZE_INFO_MSFT                  = 1000098001;

    public static final int XR_SCENE_COMPUTE_FEATURE_SERIALIZE_SCENE_MSFT = 1000098000;

    public static final int XR_SCENE_COMPONENT_TYPE_SERIALIZED_SCENE_FRAGMENT_MSFT = 1000098000;

    protected MSFTSceneUnderstandingSerialization() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrDeserializeSceneMSFT ] ---

    /** {@code XrResult xrDeserializeSceneMSFT(XrSceneObserverMSFT sceneObserver, XrSceneDeserializeInfoMSFT const * deserializeInfo)} */
    public static int nxrDeserializeSceneMSFT(XrSceneObserverMSFT sceneObserver, long deserializeInfo) {
        var __functionAddress = sceneObserver.capabilities().xrDeserializeSceneMSFT;
        return $.DeserializeSceneMSFT(__functionAddress, sceneObserver.address(), deserializeInfo);
    }

    /** {@code XrResult xrDeserializeSceneMSFT(XrSceneObserverMSFT sceneObserver, XrSceneDeserializeInfoMSFT const * deserializeInfo)} */
    public static @NativeType("XrResult") int xrDeserializeSceneMSFT(XrSceneObserverMSFT sceneObserver, @NativeType("XrSceneDeserializeInfoMSFT const *") XrSceneDeserializeInfoMSFT deserializeInfo) {
        return nxrDeserializeSceneMSFT(sceneObserver, deserializeInfo.address());
    }

    // --- [ xrGetSerializedSceneFragmentDataMSFT ] ---

    /** {@code XrResult xrGetSerializedSceneFragmentDataMSFT(XrSceneMSFT scene, XrSerializedSceneFragmentDataGetInfoMSFT const * getInfo, uint32_t countInput, uint32_t * readOutput, uint8_t * buffer)} */
    public static int nxrGetSerializedSceneFragmentDataMSFT(XrSceneMSFT scene, long getInfo, int countInput, long readOutput, long buffer) {
        var __functionAddress = scene.capabilities().xrGetSerializedSceneFragmentDataMSFT;
        return $.GetSerializedSceneFragmentDataMSFT(__functionAddress, scene.address(), getInfo, countInput, readOutput, buffer);
    }

    /** {@code XrResult xrGetSerializedSceneFragmentDataMSFT(XrSceneMSFT scene, XrSerializedSceneFragmentDataGetInfoMSFT const * getInfo, uint32_t countInput, uint32_t * readOutput, uint8_t * buffer)} */
    public static @NativeType("XrResult") int xrGetSerializedSceneFragmentDataMSFT(XrSceneMSFT scene, @NativeType("XrSerializedSceneFragmentDataGetInfoMSFT const *") XrSerializedSceneFragmentDataGetInfoMSFT getInfo, @NativeType("uint32_t *") IntBuffer readOutput, @Nullable @NativeType("uint8_t *") ByteBuffer buffer) {
        if (CHECKS) {
            check(readOutput, 1);
        }
        return nxrGetSerializedSceneFragmentDataMSFT(scene, getInfo.address(), remainingSafe(buffer), memAddress(readOutput), memAddressSafe(buffer));
    }

}