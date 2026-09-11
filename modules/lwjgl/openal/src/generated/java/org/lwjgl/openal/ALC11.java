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

public class ALC11 extends ALC10 {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("alc")
    public interface Binding {
        @FFMPointer long CaptureOpenDevice(MemorySegment __functionAddress, @FFMNullable @FFMPointer long deviceName, @FFMUnsigned int frequency, int format, int samples);
        boolean CaptureCloseDevice(MemorySegment __functionAddress, @FFMPointer long device);
        void CaptureStart(MemorySegment __functionAddress, @FFMPointer long device);
        void CaptureStop(MemorySegment __functionAddress, @FFMPointer long device);
        void CaptureSamples(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long buffer, int samples);
    }

    public static final int
        ALC_MONO_SOURCES   = 0x1010,
        ALC_STEREO_SOURCES = 0x1011;

    public static final int
        ALC_DEFAULT_ALL_DEVICES_SPECIFIER    = 0x1012,
        ALC_ALL_DEVICES_SPECIFIER            = 0x1013,
        ALC_CAPTURE_DEVICE_SPECIFIER         = 0x310,
        ALC_CAPTURE_DEFAULT_DEVICE_SPECIFIER = 0x311;

    public static final int ALC_CAPTURE_SAMPLES = 0x312;

    protected ALC11() {
        throw new UnsupportedOperationException();
    }

    // --- [ alcCaptureOpenDevice ] ---

    /** {@code ALCdevice * alcCaptureOpenDevice(ALCchar const * deviceName, ALCuint frequency, ALCenum format, ALCsizei samples)} */
    public static long nalcCaptureOpenDevice(long deviceName, int frequency, int format, int samples) {
        var __functionAddress = ALC.getICD().alcCaptureOpenDevice;
        return $.CaptureOpenDevice(__functionAddress, deviceName, frequency, format, samples);
    }

    /** {@code ALCdevice * alcCaptureOpenDevice(ALCchar const * deviceName, ALCuint frequency, ALCenum format, ALCsizei samples)} */
    public static @NativeType("ALCdevice *") long alcCaptureOpenDevice(@Nullable @NativeType("ALCchar const *") ByteBuffer deviceName, @NativeType("ALCuint") int frequency, @NativeType("ALCenum") int format, @NativeType("ALCsizei") int samples) {
        if (CHECKS) {
            checkNT1Safe(deviceName);
        }
        return nalcCaptureOpenDevice(memAddressSafe(deviceName), frequency, format, samples);
    }

    /** {@code ALCdevice * alcCaptureOpenDevice(ALCchar const * deviceName, ALCuint frequency, ALCenum format, ALCsizei samples)} */
    public static @NativeType("ALCdevice *") long alcCaptureOpenDevice(@Nullable @NativeType("ALCchar const *") CharSequence deviceName, @NativeType("ALCuint") int frequency, @NativeType("ALCenum") int format, @NativeType("ALCsizei") int samples) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(deviceName, true);
            var deviceNameEncoded = deviceName == null ? NULL : stack.getPointerAddress();
            return nalcCaptureOpenDevice(deviceNameEncoded, frequency, format, samples);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alcCaptureCloseDevice ] ---

    /** {@code ALCboolean alcCaptureCloseDevice(ALCdevice * device)} */
    public static @NativeType("ALCboolean") boolean alcCaptureCloseDevice(@NativeType("ALCdevice *") long device) {
        var __functionAddress = ALC.getICD().alcCaptureCloseDevice;
        return $.CaptureCloseDevice(__functionAddress, device);
    }

    // --- [ alcCaptureStart ] ---

    /** {@code ALCvoid alcCaptureStart(ALCdevice * device)} */
    public static @NativeType("ALCvoid") void alcCaptureStart(@NativeType("ALCdevice *") long device) {
        var __functionAddress = ALC.getICD().alcCaptureStart;
        $.CaptureStart(__functionAddress, device);
    }

    // --- [ alcCaptureStop ] ---

    /** {@code ALCvoid alcCaptureStop(ALCdevice * device)} */
    public static @NativeType("ALCvoid") void alcCaptureStop(@NativeType("ALCdevice *") long device) {
        var __functionAddress = ALC.getICD().alcCaptureStop;
        $.CaptureStop(__functionAddress, device);
    }

    // --- [ alcCaptureSamples ] ---

    /** {@code ALCvoid alcCaptureSamples(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static void nalcCaptureSamples(long device, long buffer, int samples) {
        var __functionAddress = ALC.getICD().alcCaptureSamples;
        $.CaptureSamples(__functionAddress, device, buffer, samples);
    }

    /** {@code ALCvoid alcCaptureSamples(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static @NativeType("ALCvoid") void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") ByteBuffer buffer, @NativeType("ALCsizei") int samples) {
        nalcCaptureSamples(device, memAddress(buffer), samples);
    }

    /** {@code ALCvoid alcCaptureSamples(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static @NativeType("ALCvoid") void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") ShortBuffer buffer, @NativeType("ALCsizei") int samples) {
        nalcCaptureSamples(device, memAddress(buffer), samples);
    }

    /** {@code ALCvoid alcCaptureSamples(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static @NativeType("ALCvoid") void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") IntBuffer buffer, @NativeType("ALCsizei") int samples) {
        nalcCaptureSamples(device, memAddress(buffer), samples);
    }

    /** {@code ALCvoid alcCaptureSamples(ALCdevice * device, ALCvoid * buffer, ALCsizei samples)} */
    public static @NativeType("ALCvoid") void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") FloatBuffer buffer, @NativeType("ALCsizei") int samples) {
        nalcCaptureSamples(device, memAddress(buffer), samples);
    }

}