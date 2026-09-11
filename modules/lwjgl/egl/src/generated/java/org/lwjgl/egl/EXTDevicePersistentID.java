/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTDevicePersistentID {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean QueryDeviceBinaryEXT(MemorySegment __functionAddress, @FFMPointer long device, int name, int max_size, @FFMNullable @FFMPointer long value, @FFMPointer long size);
    }

    public static final int EGL_DRIVER_NAME_EXT = 0x335E;

    public static final int
        EGL_DEVICE_UUID_EXT = 0x335C,
        EGL_DRIVER_UUID_EXT = 0x335D;

    protected EXTDevicePersistentID() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglQueryDeviceBinaryEXT ] ---

    /** {@code EGLBoolean eglQueryDeviceBinaryEXT(EGLDeviceEXT device, EGLint name, EGLint max_size, void * value, EGLint * size)} */
    public static int neglQueryDeviceBinaryEXT(long device, int name, int max_size, long value, long size) {
        var __functionAddress = EGL.getCapabilities().eglQueryDeviceBinaryEXT;
        return $.QueryDeviceBinaryEXT(__functionAddress, device, name, max_size, value, size) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryDeviceBinaryEXT(EGLDeviceEXT device, EGLint name, EGLint max_size, void * value, EGLint * size)} */
    public static @NativeType("EGLBoolean") boolean eglQueryDeviceBinaryEXT(@NativeType("EGLDeviceEXT") long device, @NativeType("EGLint") int name, @Nullable @NativeType("void *") ByteBuffer value, @NativeType("EGLint *") IntBuffer size) {
        if (CHECKS) {
            check(size, 1);
        }
        return neglQueryDeviceBinaryEXT(device, name, remainingSafe(value), memAddressSafe(value), memAddress(size)) != 0;
    }

}