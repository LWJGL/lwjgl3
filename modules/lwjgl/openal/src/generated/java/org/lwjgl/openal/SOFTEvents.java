/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SOFTEvents {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        void EventControlSOFT(MemorySegment __functionAddress, int count, @FFMPointer long types, boolean enable);
        void EventControlDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, int count, @FFMPointer long types, boolean enable);
        void EventCallbackSOFT(MemorySegment __functionAddress, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userParam);
        void EventCallbackDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userParam);
        @FFMPointer long GetPointerSOFT(MemorySegment __functionAddress, int pname);
        @FFMPointer long GetPointerDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, int pname);
        void GetPointervSOFT(MemorySegment __functionAddress, int pname, @FFMPointer long values);
        void GetPointervDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, int pname, @FFMPointer long values);
    }

    public static final int
        AL_EVENT_CALLBACK_FUNCTION_SOFT   = 0x19A2,
        AL_EVENT_CALLBACK_USER_PARAM_SOFT = 0x19A3;

    public static final int
        AL_EVENT_TYPE_BUFFER_COMPLETED_SOFT     = 0x19A4,
        AL_EVENT_TYPE_SOURCE_STATE_CHANGED_SOFT = 0x19A5,
        AL_EVENT_TYPE_DISCONNECTED_SOFT         = 0x19A6;

    protected SOFTEvents() {
        throw new UnsupportedOperationException();
    }

    // --- [ alEventControlSOFT ] ---

    /** {@code void alEventControlSOFT(ALsizei count, ALenum const * types, ALboolean enable)} */
    public static void nalEventControlSOFT(int count, long types, boolean enable) {
        var __functionAddress = AL.getICD().alEventControlSOFT;
        $.EventControlSOFT(__functionAddress, count, types, enable);
    }

    /** {@code void alEventControlSOFT(ALsizei count, ALenum const * types, ALboolean enable)} */
    public static void alEventControlSOFT(@NativeType("ALenum const *") IntBuffer types, @NativeType("ALboolean") boolean enable) {
        nalEventControlSOFT(types.remaining(), memAddress(types), enable);
    }

    // --- [ alEventControlDirectSOFT ] ---

    /** {@code void alEventControlDirectSOFT(ALCcontext * context, ALsizei count, ALenum const * types, ALboolean enable)} */
    public static void nalEventControlDirectSOFT(long context, int count, long types, boolean enable) {
        var __functionAddress = AL.getICD().alEventControlDirectSOFT;
        $.EventControlDirectSOFT(__functionAddress, context, count, types, enable);
    }

    /** {@code void alEventControlDirectSOFT(ALCcontext * context, ALsizei count, ALenum const * types, ALboolean enable)} */
    public static void alEventControlDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALenum const *") IntBuffer types, @NativeType("ALboolean") boolean enable) {
        nalEventControlDirectSOFT(context, types.remaining(), memAddress(types), enable);
    }

    // --- [ alEventCallbackSOFT ] ---

    /** {@code void alEventCallbackSOFT(ALEVENTPROCSOFT callback, ALvoid * userParam)} */
    public static void nalEventCallbackSOFT(long callback, long userParam) {
        var __functionAddress = AL.getICD().alEventCallbackSOFT;
        $.EventCallbackSOFT(__functionAddress, callback, userParam);
    }

    /** {@code void alEventCallbackSOFT(ALEVENTPROCSOFT callback, ALvoid * userParam)} */
    public static void alEventCallbackSOFT(@Nullable @NativeType("ALEVENTPROCSOFT") SOFTEventProc callback, @NativeType("ALvoid *") long userParam) {
        nalEventCallbackSOFT(memAddressSafe(callback), userParam);
    }

    // --- [ alEventCallbackDirectSOFT ] ---

    /** {@code void alEventCallbackDirectSOFT(ALCcontext * context, ALEVENTPROCSOFT callback, ALvoid * userParam)} */
    public static void nalEventCallbackDirectSOFT(long context, long callback, long userParam) {
        var __functionAddress = AL.getICD().alEventCallbackDirectSOFT;
        $.EventCallbackDirectSOFT(__functionAddress, context, callback, userParam);
    }

    /** {@code void alEventCallbackDirectSOFT(ALCcontext * context, ALEVENTPROCSOFT callback, ALvoid * userParam)} */
    public static void alEventCallbackDirectSOFT(@NativeType("ALCcontext *") long context, @Nullable @NativeType("ALEVENTPROCSOFT") SOFTEventProc callback, @NativeType("ALvoid *") long userParam) {
        nalEventCallbackDirectSOFT(context, memAddressSafe(callback), userParam);
    }

    // --- [ alGetPointerSOFT ] ---

    /** {@code ALvoid * alGetPointerSOFT(ALenum pname)} */
    public static @NativeType("ALvoid *") long alGetPointerSOFT(@NativeType("ALenum") int pname) {
        var __functionAddress = AL.getICD().alGetPointerSOFT;
        return $.GetPointerSOFT(__functionAddress, pname);
    }

    // --- [ alGetPointerDirectSOFT ] ---

    /** {@code ALvoid * alGetPointerDirectSOFT(ALCcontext * context, ALenum pname)} */
    public static @NativeType("ALvoid *") long alGetPointerDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int pname) {
        var __functionAddress = AL.getICD().alGetPointerDirectSOFT;
        return $.GetPointerDirectSOFT(__functionAddress, context, pname);
    }

    // --- [ alGetPointervSOFT ] ---

    /** {@code void alGetPointervSOFT(ALenum pname, ALvoid ** values)} */
    public static void nalGetPointervSOFT(int pname, long values) {
        var __functionAddress = AL.getICD().alGetPointervSOFT;
        $.GetPointervSOFT(__functionAddress, pname, values);
    }

    /** {@code void alGetPointervSOFT(ALenum pname, ALvoid ** values)} */
    public static void alGetPointervSOFT(@NativeType("ALenum") int pname, @NativeType("ALvoid **") PointerBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetPointervSOFT(pname, memAddress(values));
    }

    // --- [ alGetPointervDirectSOFT ] ---

    /** {@code void alGetPointervDirectSOFT(ALCcontext * context, ALenum pname, ALvoid ** values)} */
    public static void nalGetPointervDirectSOFT(long context, int pname, long values) {
        var __functionAddress = AL.getICD().alGetPointervDirectSOFT;
        $.GetPointervDirectSOFT(__functionAddress, context, pname, values);
    }

    /** {@code void alGetPointervDirectSOFT(ALCcontext * context, ALenum pname, ALvoid ** values)} */
    public static void alGetPointervDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int pname, @NativeType("ALvoid **") PointerBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetPointervDirectSOFT(context, pname, memAddress(values));
    }

}