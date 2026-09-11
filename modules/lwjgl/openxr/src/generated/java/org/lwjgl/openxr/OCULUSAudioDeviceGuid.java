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

public class OCULUSAudioDeviceGuid {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetAudioOutputDeviceGuidOculus(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long buffer);
        int GetAudioInputDeviceGuidOculus(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long buffer);
    }

    public static final int XR_OCULUS_audio_device_guid_SPEC_VERSION = 1;

    public static final String XR_OCULUS_AUDIO_DEVICE_GUID_EXTENSION_NAME = "XR_OCULUS_audio_device_guid";

    public static final int XR_MAX_AUDIO_DEVICE_STR_SIZE_OCULUS = 128;

    protected OCULUSAudioDeviceGuid() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetAudioOutputDeviceGuidOculus ] ---

    /** {@code XrResult xrGetAudioOutputDeviceGuidOculus(XrInstance instance, wchar_t * buffer)} */
    public static int nxrGetAudioOutputDeviceGuidOculus(XrInstance instance, long buffer) {
        var __functionAddress = instance.capabilities().xrGetAudioOutputDeviceGuidOculus;
        return $.GetAudioOutputDeviceGuidOculus(__functionAddress, instance.address(), buffer);
    }

    /** {@code XrResult xrGetAudioOutputDeviceGuidOculus(XrInstance instance, wchar_t * buffer)} */
    public static @NativeType("XrResult") int xrGetAudioOutputDeviceGuidOculus(XrInstance instance, @NativeType("wchar_t *") ByteBuffer buffer) {
        if (CHECKS) {
            check(buffer, XR_MAX_AUDIO_DEVICE_STR_SIZE_OCULUS);
        }
        return nxrGetAudioOutputDeviceGuidOculus(instance, memAddress(buffer));
    }

    // --- [ xrGetAudioInputDeviceGuidOculus ] ---

    /** {@code XrResult xrGetAudioInputDeviceGuidOculus(XrInstance instance, wchar_t * buffer)} */
    public static int nxrGetAudioInputDeviceGuidOculus(XrInstance instance, long buffer) {
        var __functionAddress = instance.capabilities().xrGetAudioInputDeviceGuidOculus;
        return $.GetAudioInputDeviceGuidOculus(__functionAddress, instance.address(), buffer);
    }

    /** {@code XrResult xrGetAudioInputDeviceGuidOculus(XrInstance instance, wchar_t * buffer)} */
    public static @NativeType("XrResult") int xrGetAudioInputDeviceGuidOculus(XrInstance instance, @NativeType("wchar_t *") ByteBuffer buffer) {
        if (CHECKS) {
            check(buffer, XR_MAX_AUDIO_DEVICE_STR_SIZE_OCULUS);
        }
        return nxrGetAudioInputDeviceGuidOculus(instance, memAddress(buffer));
    }

}