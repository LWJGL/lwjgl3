/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SOFTReopenDevice {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("alc")
    public interface Binding {
        boolean ReopenDeviceSOFT(MemorySegment __functionAddress, @FFMPointer long device, @FFMNullable @FFMPointer long deviceName, @FFMNullable @FFMPointer long attribs);
    }

    protected SOFTReopenDevice() {
        throw new UnsupportedOperationException();
    }

    // --- [ alcReopenDeviceSOFT ] ---

    /** {@code ALCboolean alcReopenDeviceSOFT(ALCdevice * device, ALCchar const * deviceName, ALCint const * attribs)} */
    public static boolean nalcReopenDeviceSOFT(long device, long deviceName, long attribs) {
        var __functionAddress = ALC.getICD().alcReopenDeviceSOFT;
        return $.ReopenDeviceSOFT(__functionAddress, device, deviceName, attribs);
    }

    /** {@code ALCboolean alcReopenDeviceSOFT(ALCdevice * device, ALCchar const * deviceName, ALCint const * attribs)} */
    public static @NativeType("ALCboolean") boolean alcReopenDeviceSOFT(@NativeType("ALCdevice *") long device, @Nullable @NativeType("ALCchar const *") ByteBuffer deviceName, @Nullable @NativeType("ALCint const *") IntBuffer attribs) {
        if (CHECKS) {
            checkNT1Safe(deviceName);
            checkNTSafe(attribs);
        }
        return nalcReopenDeviceSOFT(device, memAddressSafe(deviceName), memAddressSafe(attribs));
    }

    /** {@code ALCboolean alcReopenDeviceSOFT(ALCdevice * device, ALCchar const * deviceName, ALCint const * attribs)} */
    public static @NativeType("ALCboolean") boolean alcReopenDeviceSOFT(@NativeType("ALCdevice *") long device, @Nullable @NativeType("ALCchar const *") CharSequence deviceName, @Nullable @NativeType("ALCint const *") IntBuffer attribs) {
        if (CHECKS) {
            checkNTSafe(attribs);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(deviceName, true);
            var deviceNameEncoded = deviceName == null ? NULL : stack.getPointerAddress();
            return nalcReopenDeviceSOFT(device, deviceNameEncoded, memAddressSafe(attribs));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}