/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class WGLNVGPUAffinity {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMBooleanInt boolean EnumGpusNV(MemorySegment __functionAddress, @FFMUnsigned int gpuIndex, @FFMPointer long gpu);
        @FFMBooleanInt boolean EnumGpuDevicesNV(MemorySegment __functionAddress, @FFMPointer long gpu, @FFMUnsigned int deviceIndex, @FFMPointer long gpuDevice);
        @FFMPointer long CreateAffinityDCNV(MemorySegment __functionAddress, @FFMPointer long gpuList);
        @FFMBooleanInt boolean EnumGpusFromAffinityDCNV(MemorySegment __functionAddress, @FFMPointer long affinityDC, @FFMUnsigned int gpuIndex, @FFMPointer long gpu);
        @FFMBooleanInt boolean DeleteDCNV(MemorySegment __functionAddress, @FFMPointer long hdc);
    }

    public static final int ERROR_INCOMPATIBLE_AFFINITY_MASKS_NV = 0x20D0;

    public static final int ERROR_MISSING_AFFINITY_MASK_NV = 0x20D1;

    protected WGLNVGPUAffinity() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglEnumGpusNV ] ---

    /** {@code BOOL wglEnumGpusNV(UINT gpuIndex, HGPUNV * gpu)} */
    public static int nwglEnumGpusNV(int gpuIndex, long gpu) {
        var __functionAddress = GL.getCapabilitiesWGL().wglEnumGpusNV;
        return $.EnumGpusNV(__functionAddress, gpuIndex, gpu) ? 1 : 0;
    }

    /** {@code BOOL wglEnumGpusNV(UINT gpuIndex, HGPUNV * gpu)} */
    public static @NativeType("BOOL") boolean wglEnumGpusNV(@NativeType("UINT") int gpuIndex, @NativeType("HGPUNV *") PointerBuffer gpu) {
        if (CHECKS) {
            check(gpu, 1);
        }
        return nwglEnumGpusNV(gpuIndex, memAddress(gpu)) != 0;
    }

    // --- [ wglEnumGpuDevicesNV ] ---

    /** {@code BOOL wglEnumGpuDevicesNV(HGPUNV gpu, UINT deviceIndex, PGPU_DEVICE gpuDevice)} */
    public static int nwglEnumGpuDevicesNV(long gpu, int deviceIndex, long gpuDevice) {
        var __functionAddress = GL.getCapabilitiesWGL().wglEnumGpuDevicesNV;
        return $.EnumGpuDevicesNV(__functionAddress, gpu, deviceIndex, gpuDevice) ? 1 : 0;
    }

    /** {@code BOOL wglEnumGpuDevicesNV(HGPUNV gpu, UINT deviceIndex, PGPU_DEVICE gpuDevice)} */
    public static @NativeType("BOOL") boolean wglEnumGpuDevicesNV(@NativeType("HGPUNV") long gpu, @NativeType("UINT") int deviceIndex, @NativeType("PGPU_DEVICE") GPU_DEVICE gpuDevice) {
        return nwglEnumGpuDevicesNV(gpu, deviceIndex, gpuDevice.address()) != 0;
    }

    // --- [ wglCreateAffinityDCNV ] ---

    /** {@code HDC wglCreateAffinityDCNV(HGPUNV const * gpuList)} */
    public static long nwglCreateAffinityDCNV(long gpuList) {
        var __functionAddress = GL.getCapabilitiesWGL().wglCreateAffinityDCNV;
        return $.CreateAffinityDCNV(__functionAddress, gpuList);
    }

    /** {@code HDC wglCreateAffinityDCNV(HGPUNV const * gpuList)} */
    public static @NativeType("HDC") long wglCreateAffinityDCNV(@NativeType("HGPUNV const *") PointerBuffer gpuList) {
        if (CHECKS) {
            checkNT(gpuList);
        }
        return nwglCreateAffinityDCNV(memAddress(gpuList));
    }

    // --- [ wglEnumGpusFromAffinityDCNV ] ---

    /** {@code BOOL wglEnumGpusFromAffinityDCNV(HDC affinityDC, UINT gpuIndex, HGPUNV * gpu)} */
    public static int nwglEnumGpusFromAffinityDCNV(long affinityDC, int gpuIndex, long gpu) {
        var __functionAddress = GL.getCapabilitiesWGL().wglEnumGpusFromAffinityDCNV;
        return $.EnumGpusFromAffinityDCNV(__functionAddress, affinityDC, gpuIndex, gpu) ? 1 : 0;
    }

    /** {@code BOOL wglEnumGpusFromAffinityDCNV(HDC affinityDC, UINT gpuIndex, HGPUNV * gpu)} */
    public static @NativeType("BOOL") boolean wglEnumGpusFromAffinityDCNV(@NativeType("HDC") long affinityDC, @NativeType("UINT") int gpuIndex, @NativeType("HGPUNV *") PointerBuffer gpu) {
        if (CHECKS) {
            check(gpu, 1);
        }
        return nwglEnumGpusFromAffinityDCNV(affinityDC, gpuIndex, memAddress(gpu)) != 0;
    }

    // --- [ wglDeleteDCNV ] ---

    /** {@code BOOL wglDeleteDCNV(HDC hdc)} */
    public static @NativeType("BOOL") boolean wglDeleteDCNV(@NativeType("HDC") long hdc) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDeleteDCNV;
        return $.DeleteDCNV(__functionAddress, hdc);
    }

}