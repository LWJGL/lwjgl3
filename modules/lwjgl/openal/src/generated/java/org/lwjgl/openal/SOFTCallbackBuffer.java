/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SOFTCallbackBuffer {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        void BufferCallbackSOFT(MemorySegment __functionAddress, @FFMUnsigned int buffer, int format, int freq, @FFMPointer long callback, @FFMPointer long userptr);
        void BufferCallbackDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int format, int freq, @FFMPointer long callback, @FFMPointer long userptr);
        void GetBufferPtrSOFT(MemorySegment __functionAddress, @FFMUnsigned int buffer, int param, @FFMPointer long ptr);
        void GetBufferPtrDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int param, @FFMPointer long ptr);
        void GetBuffer3PtrSOFT(MemorySegment __functionAddress, @FFMUnsigned int buffer, int param, @FFMPointer long ptr0, @FFMPointer long ptr1, @FFMPointer long ptr2);
        void GetBuffer3PtrDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int param, @FFMPointer long ptr0, @FFMPointer long ptr1, @FFMPointer long ptr2);
        void GetBufferPtrvSOFT(MemorySegment __functionAddress, @FFMUnsigned int buffer, int param, @FFMPointer long ptr);
        void GetBufferPtrvDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int param, @FFMPointer long ptr);
    }

    public static final int
        AL_BUFFER_CALLBACK_FUNCTION_SOFT   = 0x19A0,
        AL_BUFFER_CALLBACK_USER_PARAM_SOFT = 0x19A1;

    protected SOFTCallbackBuffer() {
        throw new UnsupportedOperationException();
    }

    // --- [ alBufferCallbackSOFT ] ---

    /** {@code ALvoid alBufferCallbackSOFT(ALuint buffer, ALenum format, ALsizei freq, ALBUFFERCALLBACKTYPESOFT callback, ALvoid * userptr)} */
    public static void nalBufferCallbackSOFT(int buffer, int format, int freq, long callback, long userptr) {
        var __functionAddress = AL.getICD().alBufferCallbackSOFT;
        $.BufferCallbackSOFT(__functionAddress, buffer, format, freq, callback, userptr);
    }

    /** {@code ALvoid alBufferCallbackSOFT(ALuint buffer, ALenum format, ALsizei freq, ALBUFFERCALLBACKTYPESOFT callback, ALvoid * userptr)} */
    public static @NativeType("ALvoid") void alBufferCallbackSOFT(@NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALsizei") int freq, @NativeType("ALBUFFERCALLBACKTYPESOFT") SOFTCallbackBufferType callback, @NativeType("ALvoid *") long userptr) {
        nalBufferCallbackSOFT(buffer, format, freq, callback.address(), userptr);
    }

    // --- [ alBufferCallbackDirectSOFT ] ---

    /** {@code ALvoid alBufferCallbackDirectSOFT(ALCcontext * context, ALuint buffer, ALenum format, ALsizei freq, ALBUFFERCALLBACKTYPESOFT callback, ALvoid * userptr)} */
    public static void nalBufferCallbackDirectSOFT(long context, int buffer, int format, int freq, long callback, long userptr) {
        var __functionAddress = AL.getICD().alBufferCallbackDirectSOFT;
        $.BufferCallbackDirectSOFT(__functionAddress, context, buffer, format, freq, callback, userptr);
    }

    /** {@code ALvoid alBufferCallbackDirectSOFT(ALCcontext * context, ALuint buffer, ALenum format, ALsizei freq, ALBUFFERCALLBACKTYPESOFT callback, ALvoid * userptr)} */
    public static @NativeType("ALvoid") void alBufferCallbackDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALsizei") int freq, @NativeType("ALBUFFERCALLBACKTYPESOFT") SOFTCallbackBufferType callback, @NativeType("ALvoid *") long userptr) {
        nalBufferCallbackDirectSOFT(context, buffer, format, freq, callback.address(), userptr);
    }

    // --- [ alGetBufferPtrSOFT ] ---

    /** {@code ALvoid alGetBufferPtrSOFT(ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static void nalGetBufferPtrSOFT(int buffer, int param, long ptr) {
        var __functionAddress = AL.getICD().alGetBufferPtrSOFT;
        $.GetBufferPtrSOFT(__functionAddress, buffer, param, ptr);
    }

    /** {@code ALvoid alGetBufferPtrSOFT(ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static @NativeType("ALvoid") void alGetBufferPtrSOFT(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALvoid **") PointerBuffer ptr) {
        if (CHECKS) {
            check(ptr, 1);
        }
        nalGetBufferPtrSOFT(buffer, param, memAddress(ptr));
    }

    /** {@code ALvoid alGetBufferPtrSOFT(ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static @NativeType("ALvoid") long alGetBufferPtrSOFT(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var ptr = stack.callocPointer(1);
            nalGetBufferPtrSOFT(buffer, param, memAddress(ptr));
            return ptr.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetBufferPtrDirectSOFT ] ---

    /** {@code ALvoid alGetBufferPtrDirectSOFT(ALCcontext * context, ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static void nalGetBufferPtrDirectSOFT(long context, int buffer, int param, long ptr) {
        var __functionAddress = AL.getICD().alGetBufferPtrDirectSOFT;
        $.GetBufferPtrDirectSOFT(__functionAddress, context, buffer, param, ptr);
    }

    /** {@code ALvoid alGetBufferPtrDirectSOFT(ALCcontext * context, ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static @NativeType("ALvoid") void alGetBufferPtrDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALvoid **") PointerBuffer ptr) {
        if (CHECKS) {
            check(ptr, 1);
        }
        nalGetBufferPtrDirectSOFT(context, buffer, param, memAddress(ptr));
    }

    /** {@code ALvoid alGetBufferPtrDirectSOFT(ALCcontext * context, ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static @NativeType("ALvoid") long alGetBufferPtrDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var ptr = stack.callocPointer(1);
            nalGetBufferPtrDirectSOFT(context, buffer, param, memAddress(ptr));
            return ptr.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetBuffer3PtrSOFT ] ---

    /** {@code ALvoid alGetBuffer3PtrSOFT(ALuint buffer, ALenum param, ALvoid ** ptr0, ALvoid ** ptr1, ALvoid ** ptr2)} */
    public static void nalGetBuffer3PtrSOFT(int buffer, int param, long ptr0, long ptr1, long ptr2) {
        var __functionAddress = AL.getICD().alGetBuffer3PtrSOFT;
        $.GetBuffer3PtrSOFT(__functionAddress, buffer, param, ptr0, ptr1, ptr2);
    }

    /** {@code ALvoid alGetBuffer3PtrSOFT(ALuint buffer, ALenum param, ALvoid ** ptr0, ALvoid ** ptr1, ALvoid ** ptr2)} */
    public static @NativeType("ALvoid") void alGetBuffer3PtrSOFT(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALvoid **") PointerBuffer ptr0, @NativeType("ALvoid **") PointerBuffer ptr1, @NativeType("ALvoid **") PointerBuffer ptr2) {
        if (CHECKS) {
            check(ptr0, 1);
            check(ptr1, 1);
            check(ptr2, 1);
        }
        nalGetBuffer3PtrSOFT(buffer, param, memAddress(ptr0), memAddress(ptr1), memAddress(ptr2));
    }

    // --- [ alGetBuffer3PtrDirectSOFT ] ---

    /** {@code ALvoid alGetBuffer3PtrDirectSOFT(ALCcontext * context, ALuint buffer, ALenum param, ALvoid ** ptr0, ALvoid ** ptr1, ALvoid ** ptr2)} */
    public static void nalGetBuffer3PtrDirectSOFT(long context, int buffer, int param, long ptr0, long ptr1, long ptr2) {
        var __functionAddress = AL.getICD().alGetBuffer3PtrDirectSOFT;
        $.GetBuffer3PtrDirectSOFT(__functionAddress, context, buffer, param, ptr0, ptr1, ptr2);
    }

    /** {@code ALvoid alGetBuffer3PtrDirectSOFT(ALCcontext * context, ALuint buffer, ALenum param, ALvoid ** ptr0, ALvoid ** ptr1, ALvoid ** ptr2)} */
    public static @NativeType("ALvoid") void alGetBuffer3PtrDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALvoid **") PointerBuffer ptr0, @NativeType("ALvoid **") PointerBuffer ptr1, @NativeType("ALvoid **") PointerBuffer ptr2) {
        if (CHECKS) {
            check(ptr0, 1);
            check(ptr1, 1);
            check(ptr2, 1);
        }
        nalGetBuffer3PtrDirectSOFT(context, buffer, param, memAddress(ptr0), memAddress(ptr1), memAddress(ptr2));
    }

    // --- [ alGetBufferPtrvSOFT ] ---

    /** {@code ALvoid alGetBufferPtrvSOFT(ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static void nalGetBufferPtrvSOFT(int buffer, int param, long ptr) {
        var __functionAddress = AL.getICD().alGetBufferPtrvSOFT;
        $.GetBufferPtrvSOFT(__functionAddress, buffer, param, ptr);
    }

    /** {@code ALvoid alGetBufferPtrvSOFT(ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static @NativeType("ALvoid") void alGetBufferPtrvSOFT(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALvoid **") PointerBuffer ptr) {
        if (CHECKS) {
            check(ptr, 1);
        }
        nalGetBufferPtrvSOFT(buffer, param, memAddress(ptr));
    }

    // --- [ alGetBufferPtrvDirectSOFT ] ---

    /** {@code ALvoid alGetBufferPtrvDirectSOFT(ALCcontext * context, ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static void nalGetBufferPtrvDirectSOFT(long context, int buffer, int param, long ptr) {
        var __functionAddress = AL.getICD().alGetBufferPtrvDirectSOFT;
        $.GetBufferPtrvDirectSOFT(__functionAddress, context, buffer, param, ptr);
    }

    /** {@code ALvoid alGetBufferPtrvDirectSOFT(ALCcontext * context, ALuint buffer, ALenum param, ALvoid ** ptr)} */
    public static @NativeType("ALvoid") void alGetBufferPtrvDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALvoid **") PointerBuffer ptr) {
        if (CHECKS) {
            check(ptr, 1);
        }
        nalGetBufferPtrvDirectSOFT(context, buffer, param, memAddress(ptr));
    }

}