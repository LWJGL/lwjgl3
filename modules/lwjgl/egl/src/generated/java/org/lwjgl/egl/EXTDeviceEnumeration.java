/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTDeviceEnumeration {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean QueryDevicesEXT(MemorySegment __functionAddress, int max_devices, @FFMNullable @FFMPointer long devices, @FFMPointer long num_devices);
    }

    protected EXTDeviceEnumeration() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglQueryDevicesEXT ] ---

    /** {@code EGLBoolean eglQueryDevicesEXT(EGLint max_devices, EGLDeviceEXT * devices, EGLint * num_devices)} */
    public static int neglQueryDevicesEXT(int max_devices, long devices, long num_devices) {
        var __functionAddress = EGL.getCapabilities().eglQueryDevicesEXT;
        return $.QueryDevicesEXT(__functionAddress, max_devices, devices, num_devices) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryDevicesEXT(EGLint max_devices, EGLDeviceEXT * devices, EGLint * num_devices)} */
    public static @NativeType("EGLBoolean") boolean eglQueryDevicesEXT(@Nullable @NativeType("EGLDeviceEXT *") PointerBuffer devices, @NativeType("EGLint *") IntBuffer num_devices) {
        if (CHECKS) {
            check(num_devices, 1);
        }
        return neglQueryDevicesEXT(remainingSafe(devices), memAddressSafe(devices), memAddress(num_devices)) != 0;
    }

}