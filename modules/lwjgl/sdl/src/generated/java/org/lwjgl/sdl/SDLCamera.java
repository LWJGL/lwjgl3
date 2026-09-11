/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLCamera {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int GetNumCameraDrivers();
        @FFMPointer long GetCameraDriver(int index);
        @FFMPointer long GetCurrentCameraDriver();
        @FFMPointer long GetCameras(@FFMPointer long count);
        @FFMPointer long GetCameraSupportedFormats(@FFMUnsigned int instance_id, @FFMPointer long count);
        @FFMPointer long GetCameraName(@FFMUnsigned int instance_id);
        int GetCameraPosition(@FFMUnsigned int instance_id);
        @FFMPointer long OpenCamera(@FFMUnsigned int instance_id, @FFMNullable @FFMPointer long spec);
        int GetCameraPermissionState(@FFMPointer long camera);
        int GetCameraID(@FFMPointer long camera);
        int GetCameraProperties(@FFMPointer long camera);
        boolean GetCameraFormat(@FFMPointer long camera, @FFMPointer long spec);
        @FFMPointer long AcquireCameraFrame(@FFMPointer long camera, @FFMNullable @FFMPointer long timestampNS);
        void ReleaseCameraFrame(@FFMPointer long camera, @FFMPointer long frame);
        void CloseCamera(@FFMPointer long camera);
    }

    public static final int
        SDL_CAMERA_POSITION_UNKNOWN      = 0,
        SDL_CAMERA_POSITION_FRONT_FACING = 1,
        SDL_CAMERA_POSITION_BACK_FACING  = 2;

    public static final int
        SDL_CAMERA_PERMISSION_STATE_DENIED   = -1,
        SDL_CAMERA_PERMISSION_STATE_PENDING  = 0,
        SDL_CAMERA_PERMISSION_STATE_APPROVED = 1;

    protected SDLCamera() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetNumCameraDrivers ] ---

    /** {@code int SDL_GetNumCameraDrivers(void)} */
    public static int SDL_GetNumCameraDrivers() {
        return $.GetNumCameraDrivers();
    }

    // --- [ SDL_GetCameraDriver ] ---

    /** {@code char const * SDL_GetCameraDriver(int index)} */
    public static @Nullable @NativeType("char const *") String SDL_GetCameraDriver(int index) {
        var __result = $.GetCameraDriver(index);
        return memASCIISafe(__result);
    }

    // --- [ SDL_GetCurrentCameraDriver ] ---

    /** {@code char const * SDL_GetCurrentCameraDriver(void)} */
    public static @Nullable @NativeType("char const *") String SDL_GetCurrentCameraDriver() {
        var __result = $.GetCurrentCameraDriver();
        return memASCIISafe(__result);
    }

    // --- [ SDL_GetCameras ] ---

    /** {@code SDL_CameraID * SDL_GetCameras(int * count)} */
    public static @Nullable @NativeType("SDL_CameraID *") IntBuffer SDL_GetCameras() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetCameras(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetCameraSupportedFormats ] ---

    /** {@code SDL_CameraSpec ** SDL_GetCameraSupportedFormats(SDL_CameraID instance_id, int * count)} */
    public static @Nullable @NativeType("SDL_CameraSpec **") PointerBuffer SDL_GetCameraSupportedFormats(@NativeType("SDL_CameraID") int instance_id) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetCameraSupportedFormats(instance_id, memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetCameraName ] ---

    /** {@code char const * SDL_GetCameraName(SDL_CameraID instance_id)} */
    public static @Nullable @NativeType("char const *") String SDL_GetCameraName(@NativeType("SDL_CameraID") int instance_id) {
        var __result = $.GetCameraName(instance_id);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetCameraPosition ] ---

    /** {@code SDL_CameraPosition SDL_GetCameraPosition(SDL_CameraID instance_id)} */
    public static @NativeType("SDL_CameraPosition") int SDL_GetCameraPosition(@NativeType("SDL_CameraID") int instance_id) {
        return $.GetCameraPosition(instance_id);
    }

    // --- [ SDL_OpenCamera ] ---

    /** {@code SDL_Camera * SDL_OpenCamera(SDL_CameraID instance_id, SDL_CameraSpec const * spec)} */
    public static @NativeType("SDL_Camera *") long SDL_OpenCamera(@NativeType("SDL_CameraID") int instance_id, @Nullable @NativeType("SDL_CameraSpec const *") SDL_CameraSpec spec) {
        return $.OpenCamera(instance_id, memAddressSafe(spec));
    }

    // --- [ SDL_GetCameraPermissionState ] ---

    /** {@code SDL_CameraPermissionState SDL_GetCameraPermissionState(SDL_Camera * camera)} */
    public static @NativeType("SDL_CameraPermissionState") int SDL_GetCameraPermissionState(@NativeType("SDL_Camera *") long camera) {
        return $.GetCameraPermissionState(camera);
    }

    // --- [ SDL_GetCameraID ] ---

    /** {@code SDL_CameraID SDL_GetCameraID(SDL_Camera * camera)} */
    public static @NativeType("SDL_CameraID") int SDL_GetCameraID(@NativeType("SDL_Camera *") long camera) {
        return $.GetCameraID(camera);
    }

    // --- [ SDL_GetCameraProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetCameraProperties(SDL_Camera * camera)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetCameraProperties(@NativeType("SDL_Camera *") long camera) {
        return $.GetCameraProperties(camera);
    }

    // --- [ SDL_GetCameraFormat ] ---

    /** {@code bool SDL_GetCameraFormat(SDL_Camera * camera, SDL_CameraSpec * spec)} */
    public static @NativeType("bool") boolean SDL_GetCameraFormat(@NativeType("SDL_Camera *") long camera, @NativeType("SDL_CameraSpec *") SDL_CameraSpec spec) {
        return $.GetCameraFormat(camera, spec.address());
    }

    // --- [ SDL_AcquireCameraFrame ] ---

    /** {@code SDL_Surface * SDL_AcquireCameraFrame(SDL_Camera * camera, Uint64 * timestampNS)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_AcquireCameraFrame(@NativeType("SDL_Camera *") long camera, @Nullable @NativeType("Uint64 *") LongBuffer timestampNS) {
        if (CHECKS) {
            checkSafe(timestampNS, 1);
        }
        var __result = $.AcquireCameraFrame(camera, memAddressSafe(timestampNS));
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_ReleaseCameraFrame ] ---

    /** {@code void SDL_ReleaseCameraFrame(SDL_Camera * camera, SDL_Surface * frame)} */
    public static void SDL_ReleaseCameraFrame(@NativeType("SDL_Camera *") long camera, @NativeType("SDL_Surface *") SDL_Surface frame) {
        $.ReleaseCameraFrame(camera, frame.address());
    }

    // --- [ SDL_CloseCamera ] ---

    /** {@code void SDL_CloseCamera(SDL_Camera * camera)} */
    public static void SDL_CloseCamera(@NativeType("SDL_Camera *") long camera) {
        $.CloseCamera(camera);
    }

}