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

public class SOFTSystemEvents {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("alc")
    public interface Binding {
        int EventIsSupportedSOFT(MemorySegment __functionAddress, int eventType, int deviceType);
        boolean EventControlSOFT(MemorySegment __functionAddress, int count, @FFMNullable @FFMPointer long events, boolean enable);
        void EventCallbackSOFT(MemorySegment __functionAddress, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userParam);
    }

    public static final int
        ALC_EVENT_TYPE_DEFAULT_DEVICE_CHANGED_SOFT = 0x19D6,
        ALC_EVENT_TYPE_DEVICE_ADDED_SOFT           = 0x19D7,
        ALC_EVENT_TYPE_DEVICE_REMOVED_SOFT         = 0x19D8;

    public static final int
        ALC_PLAYBACK_DEVICE_SOFT = 0x19D4,
        ALC_CAPTURE_DEVICE_SOFT  = 0x19D5;

    public static final int
        ALC_EVENT_SUPPORTED_SOFT     = 0x19D9,
        ALC_EVENT_NOT_SUPPORTED_SOFT = 0x19DA;

    protected SOFTSystemEvents() {
        throw new UnsupportedOperationException();
    }

    // --- [ alcEventIsSupportedSOFT ] ---

    /** {@code ALCenum alcEventIsSupportedSOFT(ALCenum eventType, ALCenum deviceType)} */
    public static @NativeType("ALCenum") int alcEventIsSupportedSOFT(@NativeType("ALCenum") int eventType, @NativeType("ALCenum") int deviceType) {
        var __functionAddress = ALC.getICD().alcEventIsSupportedSOFT;
        return $.EventIsSupportedSOFT(__functionAddress, eventType, deviceType);
    }

    // --- [ alcEventControlSOFT ] ---

    /** {@code ALCboolean alcEventControlSOFT(ALCsizei count, ALCenum const * events, ALCboolean enable)} */
    public static boolean nalcEventControlSOFT(int count, long events, boolean enable) {
        var __functionAddress = ALC.getICD().alcEventControlSOFT;
        return $.EventControlSOFT(__functionAddress, count, events, enable);
    }

    /** {@code ALCboolean alcEventControlSOFT(ALCsizei count, ALCenum const * events, ALCboolean enable)} */
    public static @NativeType("ALCboolean") boolean alcEventControlSOFT(@Nullable @NativeType("ALCenum const *") IntBuffer events, @NativeType("ALCboolean") boolean enable) {
        return nalcEventControlSOFT(remainingSafe(events), memAddressSafe(events), enable);
    }

    // --- [ alcEventCallbackSOFT ] ---

    /** {@code ALCvoid alcEventCallbackSOFT(ALCEVENTPROCTYPESOFT callback, ALCvoid * userParam)} */
    public static void nalcEventCallbackSOFT(long callback, long userParam) {
        var __functionAddress = ALC.getICD().alcEventCallbackSOFT;
        $.EventCallbackSOFT(__functionAddress, callback, userParam);
    }

    /** {@code ALCvoid alcEventCallbackSOFT(ALCEVENTPROCTYPESOFT callback, ALCvoid * userParam)} */
    public static @NativeType("ALCvoid") void alcEventCallbackSOFT(@Nullable @NativeType("ALCEVENTPROCTYPESOFT") SOFTSystemEventProc callback, @NativeType("ALCvoid *") long userParam) {
        nalcEventCallbackSOFT(memAddressSafe(callback), userParam);
    }

}