/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class SOFTPauseDevice {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("alc")
    public interface Binding {
        void DevicePauseSOFT(MemorySegment __functionAddress, @FFMPointer long device);
        void DeviceResumeSOFT(MemorySegment __functionAddress, @FFMPointer long device);
    }

    protected SOFTPauseDevice() {
        throw new UnsupportedOperationException();
    }

    // --- [ alcDevicePauseSOFT ] ---

    /** {@code ALCvoid alcDevicePauseSOFT(ALCdevice * device)} */
    public static @NativeType("ALCvoid") void alcDevicePauseSOFT(@NativeType("ALCdevice *") long device) {
        var __functionAddress = ALC.getICD().alcDevicePauseSOFT;
        $.DevicePauseSOFT(__functionAddress, device);
    }

    // --- [ alcDeviceResumeSOFT ] ---

    /** {@code ALCvoid alcDeviceResumeSOFT(ALCdevice * device)} */
    public static @NativeType("ALCvoid") void alcDeviceResumeSOFT(@NativeType("ALCdevice *") long device) {
        var __functionAddress = ALC.getICD().alcDeviceResumeSOFT;
        $.DeviceResumeSOFT(__functionAddress, device);
    }

}