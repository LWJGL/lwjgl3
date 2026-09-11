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
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SOFTHRTF {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("alc")
    public interface Binding {
        @FFMPointer long GetStringiSOFT(MemorySegment __functionAddress, @FFMPointer long device, int paramName, int index);
        boolean ResetDeviceSOFT(MemorySegment __functionAddress, @FFMPointer long device, @FFMNullable @FFMPointer long attrList);
    }

    public static final int ALC_HRTF_SOFT = 0x1992;

    public static final int ALC_HRTF_ID_SOFT = 0x1996;

    public static final int ALC_DONT_CARE_SOFT = 0x2;

    public static final int
        ALC_HRTF_STATUS_SOFT         = 0x1993,
        ALC_NUM_HRTF_SPECIFIERS_SOFT = 0x1994;

    public static final int ALC_HRTF_SPECIFIER_SOFT = 0x1995;

    public static final int
        ALC_HRTF_DISABLED_SOFT            = 0x0,
        ALC_HRTF_ENABLED_SOFT             = 0x1,
        ALC_HRTF_DENIED_SOFT              = 0x2,
        ALC_HRTF_REQUIRED_SOFT            = 0x3,
        ALC_HRTF_HEADPHONES_DETECTED_SOFT = 0x4,
        ALC_HRTF_UNSUPPORTED_FORMAT_SOFT  = 0x5;

    protected SOFTHRTF() {
        throw new UnsupportedOperationException();
    }

    // --- [ alcGetStringiSOFT ] ---

    /** {@code ALCchar const * alcGetStringiSOFT(ALCdevice * device, ALCenum paramName, ALCsizei index)} */
    public static long nalcGetStringiSOFT(long device, int paramName, int index) {
        var __functionAddress = ALC.getICD().alcGetStringiSOFT;
        return $.GetStringiSOFT(__functionAddress, device, paramName, index);
    }

    /** {@code ALCchar const * alcGetStringiSOFT(ALCdevice * device, ALCenum paramName, ALCsizei index)} */
    public static @Nullable @NativeType("ALCchar const *") String alcGetStringiSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCenum") int paramName, @NativeType("ALCsizei") int index) {
        var __result = nalcGetStringiSOFT(device, paramName, index);
        return memUTF8Safe(__result);
    }

    // --- [ alcResetDeviceSOFT ] ---

    /** {@code ALCboolean alcResetDeviceSOFT(ALCdevice * device, ALCint const * attrList)} */
    public static boolean nalcResetDeviceSOFT(long device, long attrList) {
        var __functionAddress = ALC.getICD().alcResetDeviceSOFT;
        return $.ResetDeviceSOFT(__functionAddress, device, attrList);
    }

    /** {@code ALCboolean alcResetDeviceSOFT(ALCdevice * device, ALCint const * attrList)} */
    public static @NativeType("ALCboolean") boolean alcResetDeviceSOFT(@NativeType("ALCdevice *") long device, @Nullable @NativeType("ALCint const *") IntBuffer attrList) {
        if (CHECKS) {
            checkNTSafe(attrList);
        }
        return nalcResetDeviceSOFT(device, memAddressSafe(attrList));
    }

}