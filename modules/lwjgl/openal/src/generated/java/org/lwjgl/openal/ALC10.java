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

public class ALC10 {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("alc")
    public interface Binding {
        @FFMPointer long OpenDevice(MemorySegment __functionAddress, @FFMNullable @FFMPointer long deviceSpecifier);
        boolean CloseDevice(MemorySegment __functionAddress, @FFMPointer long deviceHandle);
        @FFMPointer long CreateContext(MemorySegment __functionAddress, @FFMPointer long deviceHandle, @FFMNullable @FFMPointer long attrList);
        boolean MakeContextCurrent(MemorySegment __functionAddress, @FFMNullable @FFMPointer long context);
        void ProcessContext(MemorySegment __functionAddress, @FFMPointer long context);
        void SuspendContext(MemorySegment __functionAddress, @FFMPointer long context);
        void DestroyContext(MemorySegment __functionAddress, @FFMPointer long context);
        @FFMPointer long GetCurrentContext(MemorySegment __functionAddress);
        @FFMPointer long GetContextsDevice(MemorySegment __functionAddress, @FFMPointer long context);
        boolean IsExtensionPresent(MemorySegment __functionAddress, @FFMNullable @FFMPointer long deviceHandle, @FFMPointer long extName);
        @FFMPointer long GetProcAddress(MemorySegment __functionAddress, @FFMNullable @FFMPointer long deviceHandle, @FFMPointer long funcName);
        int GetEnumValue(MemorySegment __functionAddress, @FFMNullable @FFMPointer long deviceHandle, @FFMPointer long enumName);
        int GetError(MemorySegment __functionAddress, @FFMNullable @FFMPointer long deviceHandle);
        @FFMPointer long GetString(MemorySegment __functionAddress, @FFMNullable @FFMPointer long deviceHandle, int token);
        void GetIntegerv(MemorySegment __functionAddress, @FFMNullable @FFMPointer long deviceHandle, int token, int size, @FFMPointer long dest);
    }

    public static final int
        ALC_INVALID = 0xFFFFFFFF,
        ALC_FALSE   = 0x0,
        ALC_TRUE    = 0x1;

    public static final int
        ALC_FREQUENCY = 0x1007,
        ALC_REFRESH   = 0x1008,
        ALC_SYNC      = 0x1009;

    public static final int
        ALC_NO_ERROR        = 0x0,
        ALC_INVALID_DEVICE  = 0xA001,
        ALC_INVALID_CONTEXT = 0xA002,
        ALC_INVALID_ENUM    = 0xA003,
        ALC_INVALID_VALUE   = 0xA004,
        ALC_OUT_OF_MEMORY   = 0xA005;

    public static final int
        ALC_DEFAULT_DEVICE_SPECIFIER = 0x1004,
        ALC_DEVICE_SPECIFIER         = 0x1005,
        ALC_EXTENSIONS               = 0x1006;

    public static final int
        ALC_MAJOR_VERSION   = 0x1000,
        ALC_MINOR_VERSION   = 0x1001,
        ALC_ATTRIBUTES_SIZE = 0x1002,
        ALC_ALL_ATTRIBUTES  = 0x1003;

    protected ALC10() {
        throw new UnsupportedOperationException();
    }

    // --- [ alcOpenDevice ] ---

    /** {@code ALCdevice * alcOpenDevice(ALCchar const * deviceSpecifier)} */
    public static long nalcOpenDevice(long deviceSpecifier) {
        var __functionAddress = ALC.getICD().alcOpenDevice;
        return $.OpenDevice(__functionAddress, deviceSpecifier);
    }

    /** {@code ALCdevice * alcOpenDevice(ALCchar const * deviceSpecifier)} */
    public static @NativeType("ALCdevice *") long alcOpenDevice(@Nullable @NativeType("ALCchar const *") ByteBuffer deviceSpecifier) {
        if (CHECKS) {
            checkNT1Safe(deviceSpecifier);
        }
        return nalcOpenDevice(memAddressSafe(deviceSpecifier));
    }

    /** {@code ALCdevice * alcOpenDevice(ALCchar const * deviceSpecifier)} */
    public static @NativeType("ALCdevice *") long alcOpenDevice(@Nullable @NativeType("ALCchar const *") CharSequence deviceSpecifier) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(deviceSpecifier, true);
            var deviceSpecifierEncoded = deviceSpecifier == null ? NULL : stack.getPointerAddress();
            return nalcOpenDevice(deviceSpecifierEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alcCloseDevice ] ---

    /** {@code ALCboolean alcCloseDevice(ALCdevice const * deviceHandle)} */
    public static @NativeType("ALCboolean") boolean alcCloseDevice(@NativeType("ALCdevice const *") long deviceHandle) {
        var __functionAddress = ALC.getICD().alcCloseDevice;
        return $.CloseDevice(__functionAddress, deviceHandle);
    }

    // --- [ alcCreateContext ] ---

    /** {@code ALCcontext * alcCreateContext(ALCdevice const * deviceHandle, ALCint const * attrList)} */
    public static long nalcCreateContext(long deviceHandle, long attrList) {
        var __functionAddress = ALC.getICD().alcCreateContext;
        return $.CreateContext(__functionAddress, deviceHandle, attrList);
    }

    /** {@code ALCcontext * alcCreateContext(ALCdevice const * deviceHandle, ALCint const * attrList)} */
    public static @NativeType("ALCcontext *") long alcCreateContext(@NativeType("ALCdevice const *") long deviceHandle, @Nullable @NativeType("ALCint const *") IntBuffer attrList) {
        if (CHECKS) {
            checkNTSafe(attrList);
        }
        return nalcCreateContext(deviceHandle, memAddressSafe(attrList));
    }

    // --- [ alcMakeContextCurrent ] ---

    /** {@code ALCboolean alcMakeContextCurrent(ALCcontext * context)} */
    public static @NativeType("ALCboolean") boolean alcMakeContextCurrent(@NativeType("ALCcontext *") long context) {
        var __functionAddress = ALC.getICD().alcMakeContextCurrent;
        return $.MakeContextCurrent(__functionAddress, context);
    }

    // --- [ alcProcessContext ] ---

    /** {@code ALCvoid alcProcessContext(ALCcontext * context)} */
    public static @NativeType("ALCvoid") void alcProcessContext(@NativeType("ALCcontext *") long context) {
        var __functionAddress = ALC.getICD().alcProcessContext;
        $.ProcessContext(__functionAddress, context);
    }

    // --- [ alcSuspendContext ] ---

    /** {@code ALCvoid alcSuspendContext(ALCcontext * context)} */
    public static @NativeType("ALCvoid") void alcSuspendContext(@NativeType("ALCcontext *") long context) {
        var __functionAddress = ALC.getICD().alcSuspendContext;
        $.SuspendContext(__functionAddress, context);
    }

    // --- [ alcDestroyContext ] ---

    /** {@code ALCvoid alcDestroyContext(ALCcontext * context)} */
    public static @NativeType("ALCvoid") void alcDestroyContext(@NativeType("ALCcontext *") long context) {
        var __functionAddress = ALC.getICD().alcDestroyContext;
        $.DestroyContext(__functionAddress, context);
    }

    // --- [ alcGetCurrentContext ] ---

    /** {@code ALCcontext * alcGetCurrentContext(void)} */
    public static @NativeType("ALCcontext *") long alcGetCurrentContext() {
        var __functionAddress = ALC.getICD().alcGetCurrentContext;
        return $.GetCurrentContext(__functionAddress);
    }

    // --- [ alcGetContextsDevice ] ---

    /** {@code ALCdevice * alcGetContextsDevice(ALCcontext * context)} */
    public static @NativeType("ALCdevice *") long alcGetContextsDevice(@NativeType("ALCcontext *") long context) {
        var __functionAddress = ALC.getICD().alcGetContextsDevice;
        return $.GetContextsDevice(__functionAddress, context);
    }

    // --- [ alcIsExtensionPresent ] ---

    /** {@code ALCboolean alcIsExtensionPresent(ALCdevice const * deviceHandle, ALCchar const * extName)} */
    public static boolean nalcIsExtensionPresent(long deviceHandle, long extName) {
        var __functionAddress = ALC.getICD().alcIsExtensionPresent;
        return $.IsExtensionPresent(__functionAddress, deviceHandle, extName);
    }

    /** {@code ALCboolean alcIsExtensionPresent(ALCdevice const * deviceHandle, ALCchar const * extName)} */
    public static @NativeType("ALCboolean") boolean alcIsExtensionPresent(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") ByteBuffer extName) {
        if (CHECKS) {
            checkNT1(extName);
        }
        return nalcIsExtensionPresent(deviceHandle, memAddress(extName));
    }

    /** {@code ALCboolean alcIsExtensionPresent(ALCdevice const * deviceHandle, ALCchar const * extName)} */
    public static @NativeType("ALCboolean") boolean alcIsExtensionPresent(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") CharSequence extName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(extName, true);
            var extNameEncoded = stack.getPointerAddress();
            return nalcIsExtensionPresent(deviceHandle, extNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alcGetProcAddress ] ---

    /** {@code ALCvoid * alcGetProcAddress(ALCdevice const * deviceHandle, ALchar const * funcName)} */
    public static long nalcGetProcAddress(long deviceHandle, long funcName) {
        var __functionAddress = ALC.getICD().alcGetProcAddress;
        return $.GetProcAddress(__functionAddress, deviceHandle, funcName);
    }

    /** {@code ALCvoid * alcGetProcAddress(ALCdevice const * deviceHandle, ALchar const * funcName)} */
    public static @NativeType("ALCvoid *") long alcGetProcAddress(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALchar const *") ByteBuffer funcName) {
        if (CHECKS) {
            checkNT1(funcName);
        }
        return nalcGetProcAddress(deviceHandle, memAddress(funcName));
    }

    /** {@code ALCvoid * alcGetProcAddress(ALCdevice const * deviceHandle, ALchar const * funcName)} */
    public static @NativeType("ALCvoid *") long alcGetProcAddress(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALchar const *") CharSequence funcName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(funcName, true);
            var funcNameEncoded = stack.getPointerAddress();
            return nalcGetProcAddress(deviceHandle, funcNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alcGetEnumValue ] ---

    /** {@code ALCenum alcGetEnumValue(ALCdevice const * deviceHandle, ALCchar const * enumName)} */
    public static int nalcGetEnumValue(long deviceHandle, long enumName) {
        var __functionAddress = ALC.getICD().alcGetEnumValue;
        return $.GetEnumValue(__functionAddress, deviceHandle, enumName);
    }

    /** {@code ALCenum alcGetEnumValue(ALCdevice const * deviceHandle, ALCchar const * enumName)} */
    public static @NativeType("ALCenum") int alcGetEnumValue(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") ByteBuffer enumName) {
        if (CHECKS) {
            checkNT1(enumName);
        }
        return nalcGetEnumValue(deviceHandle, memAddress(enumName));
    }

    /** {@code ALCenum alcGetEnumValue(ALCdevice const * deviceHandle, ALCchar const * enumName)} */
    public static @NativeType("ALCenum") int alcGetEnumValue(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") CharSequence enumName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(enumName, true);
            var enumNameEncoded = stack.getPointerAddress();
            return nalcGetEnumValue(deviceHandle, enumNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alcGetError ] ---

    /** {@code ALCenum alcGetError(ALCdevice * deviceHandle)} */
    public static @NativeType("ALCenum") int alcGetError(@NativeType("ALCdevice *") long deviceHandle) {
        var __functionAddress = ALC.getICD().alcGetError;
        return $.GetError(__functionAddress, deviceHandle);
    }

    // --- [ alcGetString ] ---

    /** {@code ALCchar const * alcGetString(ALCdevice * deviceHandle, ALCenum token)} */
    public static long nalcGetString(long deviceHandle, int token) {
        var __functionAddress = ALC.getICD().alcGetString;
        return $.GetString(__functionAddress, deviceHandle, token);
    }

    /** {@code ALCchar const * alcGetString(ALCdevice * deviceHandle, ALCenum token)} */
    public static @Nullable @NativeType("ALCchar const *") String alcGetString(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int token) {
        var __result = nalcGetString(deviceHandle, token);
        return memUTF8Safe(__result);
    }

    // --- [ alcGetIntegerv ] ---

    /** {@code ALCvoid alcGetIntegerv(ALCdevice * deviceHandle, ALCenum token, ALCsizei size, ALCint * dest)} */
    public static void nalcGetIntegerv(long deviceHandle, int token, int size, long dest) {
        var __functionAddress = ALC.getICD().alcGetIntegerv;
        $.GetIntegerv(__functionAddress, deviceHandle, token, size, dest);
    }

    /** {@code ALCvoid alcGetIntegerv(ALCdevice * deviceHandle, ALCenum token, ALCsizei size, ALCint * dest)} */
    public static @NativeType("ALCvoid") void alcGetIntegerv(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int token, @NativeType("ALCint *") IntBuffer dest) {
        nalcGetIntegerv(deviceHandle, token, dest.remaining(), memAddress(dest));
    }

    /** {@code ALCvoid alcGetIntegerv(ALCdevice * deviceHandle, ALCenum token, ALCsizei size, ALCint * dest)} */
    public static @NativeType("ALCvoid") int alcGetInteger(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int token) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var dest = stack.callocInt(1);
            nalcGetIntegerv(deviceHandle, token, 1, memAddress(dest));
            return dest.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}