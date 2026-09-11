/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class ALTERALiveObjectTracking {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        void TrackLiveObjectsAltera(MemorySegment __functionAddress, @FFMPointer long platform);
        void ReportLiveObjectsAltera(MemorySegment __functionAddress, @FFMPointer long platform, @FFMPointer long report_fn, @FFMPointer long user_data);
    }

    protected ALTERALiveObjectTracking() {
        throw new UnsupportedOperationException();
    }

    // --- [ clTrackLiveObjectsAltera ] ---

    /** {@code void clTrackLiveObjectsAltera(cl_platform_id platform)} */
    public static void clTrackLiveObjectsAltera(@NativeType("cl_platform_id") long platform) {
        var __functionAddress = CL.getICD().clTrackLiveObjectsAltera;
        $.TrackLiveObjectsAltera(__functionAddress, platform);
    }

    // --- [ clReportLiveObjectsAltera ] ---

    /** {@code void clReportLiveObjectsAltera(cl_platform_id platform, void (*) (void *, void *, char const *, cl_uint) report_fn, void * user_data)} */
    public static void nclReportLiveObjectsAltera(long platform, long report_fn, long user_data) {
        var __functionAddress = CL.getICD().clReportLiveObjectsAltera;
        $.ReportLiveObjectsAltera(__functionAddress, platform, report_fn, user_data);
    }

    /** {@code void clReportLiveObjectsAltera(cl_platform_id platform, void (*) (void *, void *, char const *, cl_uint) report_fn, void * user_data)} */
    public static void clReportLiveObjectsAltera(@NativeType("cl_platform_id") long platform, @NativeType("void (*) (void *, void *, char const *, cl_uint)") CLReportLiveObjectsAlteraCallback report_fn, @NativeType("void *") long user_data) {
        nclReportLiveObjectsAltera(platform, report_fn.address(), user_data);
    }

}