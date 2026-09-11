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

public class SOFTLoopback {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("alc")
    public interface Binding {
        @FFMPointer long LoopbackOpenDeviceSOFT(MemorySegment __functionAddress, @FFMNullable @FFMPointer long deviceName);
        boolean IsRenderFormatSupportedSOFT(MemorySegment __functionAddress, @FFMPointer long device, int frequency, int channels, int type);
        void RenderSamplesSOFT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long buffer, int samples);
    }

    public static final int
        ALC_BYTE_SOFT           = 0x1400,
        ALC_UNSIGNED_BYTE_SOFT  = 0x1401,
        ALC_SHORT_SOFT          = 0x1402,
        ALC_UNSIGNED_SHORT_SOFT = 0x1403,
        ALC_INT_SOFT            = 0x1404,
        ALC_UNSIGNED_INT_SOFT   = 0x1405,
        ALC_FLOAT_SOFT          = 0x1406;

    public static final int
        ALC_MONO_SOFT    = 0x1500,
        ALC_STEREO_SOFT  = 0x1501,
        ALC_QUAD_SOFT    = 0x1503,
        ALC_5POINT1_SOFT = 0x1504,
        ALC_6POINT1_SOFT = 0x1505,
        ALC_7POINT1_SOFT = 0x1506;

    public static final int
        ALC_FORMAT_CHANNELS_SOFT = 0x1990,
        ALC_FORMAT_TYPE_SOFT     = 0x1991;

    protected SOFTLoopback() {
        throw new UnsupportedOperationException();
    }

    // --- [ alcLoopbackOpenDeviceSOFT ] ---

    /** {@code ALCdevice * alcLoopbackOpenDeviceSOFT(ALCchar const * deviceName)} */
    public static long nalcLoopbackOpenDeviceSOFT(long deviceName) {
        var __functionAddress = ALC.getICD().alcLoopbackOpenDeviceSOFT;
        return $.LoopbackOpenDeviceSOFT(__functionAddress, deviceName);
    }

    /** {@code ALCdevice * alcLoopbackOpenDeviceSOFT(ALCchar const * deviceName)} */
    public static @NativeType("ALCdevice *") long alcLoopbackOpenDeviceSOFT(@Nullable @NativeType("ALCchar const *") ByteBuffer deviceName) {
        if (CHECKS) {
            checkNT1Safe(deviceName);
        }
        return nalcLoopbackOpenDeviceSOFT(memAddressSafe(deviceName));
    }

    /** {@code ALCdevice * alcLoopbackOpenDeviceSOFT(ALCchar const * deviceName)} */
    public static @NativeType("ALCdevice *") long alcLoopbackOpenDeviceSOFT(@Nullable @NativeType("ALCchar const *") CharSequence deviceName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(deviceName, true);
            var deviceNameEncoded = deviceName == null ? NULL : stack.getPointerAddress();
            return nalcLoopbackOpenDeviceSOFT(deviceNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alcIsRenderFormatSupportedSOFT ] ---

    /** {@code ALCboolean alcIsRenderFormatSupportedSOFT(ALCdevice * device, ALCsizei frequency, ALCenum channels, ALCenum type)} */
    public static @NativeType("ALCboolean") boolean alcIsRenderFormatSupportedSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCsizei") int frequency, @NativeType("ALCenum") int channels, @NativeType("ALCenum") int type) {
        var __functionAddress = ALC.getICD().alcIsRenderFormatSupportedSOFT;
        return $.IsRenderFormatSupportedSOFT(__functionAddress, device, frequency, channels, type);
    }

    // --- [ alcRenderSamplesSOFT ] ---

    /** {@code ALCvoid alcRenderSamplesSOFT(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static void nalcRenderSamplesSOFT(long device, long buffer, int samples) {
        var __functionAddress = ALC.getICD().alcRenderSamplesSOFT;
        $.RenderSamplesSOFT(__functionAddress, device, buffer, samples);
    }

    /** {@code ALCvoid alcRenderSamplesSOFT(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static @NativeType("ALCvoid") void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") ByteBuffer buffer, @NativeType("ALCsizei") int samples) {
        nalcRenderSamplesSOFT(device, memAddress(buffer), samples);
    }

    /** {@code ALCvoid alcRenderSamplesSOFT(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static @NativeType("ALCvoid") void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") ShortBuffer buffer, @NativeType("ALCsizei") int samples) {
        nalcRenderSamplesSOFT(device, memAddress(buffer), samples);
    }

    /** {@code ALCvoid alcRenderSamplesSOFT(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static @NativeType("ALCvoid") void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") IntBuffer buffer, @NativeType("ALCsizei") int samples) {
        nalcRenderSamplesSOFT(device, memAddress(buffer), samples);
    }

    /** {@code ALCvoid alcRenderSamplesSOFT(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static @NativeType("ALCvoid") void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") FloatBuffer buffer, @NativeType("ALCsizei") int samples) {
        nalcRenderSamplesSOFT(device, memAddress(buffer), samples);
    }

}