/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KHRExternalSemaphoreSyncFD {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int ReImportSemaphoreSyncFdKHR(MemorySegment __functionAddress, @FFMPointer long sema_object, @FFMNullable @FFMPointer long reimport_props, int fd);
    }

    public static final int CL_SEMAPHORE_HANDLE_SYNC_FD_KHR = 0x2058;

    protected KHRExternalSemaphoreSyncFD() {
        throw new UnsupportedOperationException();
    }

    // --- [ clReImportSemaphoreSyncFdKHR ] ---

    /** {@code cl_int clReImportSemaphoreSyncFdKHR(cl_semaphore_khr sema_object, cl_semaphore_reimport_properties_khr * reimport_props, int fd)} */
    public static int nclReImportSemaphoreSyncFdKHR(long sema_object, long reimport_props, int fd) {
        var __functionAddress = CL.getICD().clReImportSemaphoreSyncFdKHR;
        return $.ReImportSemaphoreSyncFdKHR(__functionAddress, sema_object, reimport_props, fd);
    }

    /** {@code cl_int clReImportSemaphoreSyncFdKHR(cl_semaphore_khr sema_object, cl_semaphore_reimport_properties_khr * reimport_props, int fd)} */
    public static @NativeType("cl_int") int clReImportSemaphoreSyncFdKHR(@NativeType("cl_semaphore_khr") long sema_object, @Nullable @NativeType("cl_semaphore_reimport_properties_khr *") LongBuffer reimport_props, int fd) {
        if (CHECKS) {
            checkNTSafe(reimport_props);
        }
        return nclReImportSemaphoreSyncFdKHR(sema_object, memAddressSafe(reimport_props), fd);
    }

}