/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTDirectContext {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("alc")
    public interface Binding {
        @FFMPointer long GetProcAddress2(MemorySegment __functionAddress, @FFMNullable @FFMPointer long device, @FFMPointer long funcName);
    }

    protected EXTDirectContext() {
        throw new UnsupportedOperationException();
    }

    // --- [ alcGetProcAddress2 ] ---

    /** {@code ALCvoid * alcGetProcAddress2(ALCdevice * device, ALchar const * funcName)} */
    public static long nalcGetProcAddress2(long device, long funcName) {
        var __functionAddress = ALC.getICD().alcGetProcAddress2;
        return $.GetProcAddress2(__functionAddress, device, funcName);
    }

    /** {@code ALCvoid * alcGetProcAddress2(ALCdevice * device, ALchar const * funcName)} */
    public static @NativeType("ALCvoid *") long alcGetProcAddress2(@NativeType("ALCdevice *") long device, @NativeType("ALchar const *") ByteBuffer funcName) {
        if (CHECKS) {
            checkNT1(funcName);
        }
        return nalcGetProcAddress2(device, memAddress(funcName));
    }

    /** {@code ALCvoid * alcGetProcAddress2(ALCdevice * device, ALchar const * funcName)} */
    public static @NativeType("ALCvoid *") long alcGetProcAddress2(@NativeType("ALCdevice *") long device, @NativeType("ALchar const *") CharSequence funcName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(funcName, true);
            var funcNameEncoded = stack.getPointerAddress();
            return nalcGetProcAddress2(device, funcNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}