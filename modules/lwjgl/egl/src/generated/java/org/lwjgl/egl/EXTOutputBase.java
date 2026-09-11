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

public class EXTOutputBase {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean GetOutputLayersEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long attrib_list, @FFMNullable @FFMPointer long layers, int max_layers, @FFMPointer long num_layers);
        @FFMBooleanInt boolean GetOutputPortsEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long attrib_list, @FFMNullable @FFMPointer long ports, int max_ports, @FFMPointer long num_ports);
        @FFMBooleanInt boolean OutputLayerAttribEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long layer, int attribute, long value);
        @FFMBooleanInt boolean QueryOutputLayerAttribEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long layer, int attribute, @FFMPointer long value);
        @FFMPointer long QueryOutputLayerStringEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long layer, int name);
        @FFMBooleanInt boolean OutputPortAttribEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long port, int attribute, long value);
        @FFMBooleanInt boolean QueryOutputPortAttribEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long port, int attribute, @FFMPointer long value);
        @FFMPointer long QueryOutputPortStringEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long port, int name);
    }

    public static final int
        EGL_BAD_OUTPUT_LAYER_EXT = 0x322D,
        EGL_BAD_OUTPUT_PORT_EXT  = 0x322E,
        EGL_SWAP_INTERVAL_EXT    = 0x322F;

    public static final long
        EGL_NO_OUTPUT_LAYER_EXT = 0x0L,
        EGL_NO_OUTPUT_PORT_EXT  = 0x0L;

    protected EXTOutputBase() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglGetOutputLayersEXT ] ---

    /** {@code EGLBoolean eglGetOutputLayersEXT(EGLDisplay dpy, EGLAttrib const * attrib_list, EGLOutputLayerEXT * layers, EGLint max_layers, EGLint * num_layers)} */
    public static int neglGetOutputLayersEXT(long dpy, long attrib_list, long layers, int max_layers, long num_layers) {
        var __functionAddress = EGL.getCapabilities().eglGetOutputLayersEXT;
        return $.GetOutputLayersEXT(__functionAddress, dpy, attrib_list, layers, max_layers, num_layers) ? 1 : 0;
    }

    /** {@code EGLBoolean eglGetOutputLayersEXT(EGLDisplay dpy, EGLAttrib const * attrib_list, EGLOutputLayerEXT * layers, EGLint max_layers, EGLint * num_layers)} */
    public static @NativeType("EGLBoolean") boolean eglGetOutputLayersEXT(@NativeType("EGLDisplay") long dpy, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list, @Nullable @NativeType("EGLOutputLayerEXT *") PointerBuffer layers, @NativeType("EGLint *") IntBuffer num_layers) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
            check(num_layers, 1);
        }
        return neglGetOutputLayersEXT(dpy, memAddressSafe(attrib_list), memAddressSafe(layers), remainingSafe(layers), memAddress(num_layers)) != 0;
    }

    // --- [ eglGetOutputPortsEXT ] ---

    /** {@code EGLBoolean eglGetOutputPortsEXT(EGLDisplay dpy, EGLAttrib const * attrib_list, EGLOutputPortEXT * ports, EGLint max_ports, EGLint * num_ports)} */
    public static int neglGetOutputPortsEXT(long dpy, long attrib_list, long ports, int max_ports, long num_ports) {
        var __functionAddress = EGL.getCapabilities().eglGetOutputPortsEXT;
        return $.GetOutputPortsEXT(__functionAddress, dpy, attrib_list, ports, max_ports, num_ports) ? 1 : 0;
    }

    /** {@code EGLBoolean eglGetOutputPortsEXT(EGLDisplay dpy, EGLAttrib const * attrib_list, EGLOutputPortEXT * ports, EGLint max_ports, EGLint * num_ports)} */
    public static @NativeType("EGLBoolean") boolean eglGetOutputPortsEXT(@NativeType("EGLDisplay") long dpy, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list, @Nullable @NativeType("EGLOutputPortEXT *") PointerBuffer ports, @NativeType("EGLint *") IntBuffer num_ports) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
            check(num_ports, 1);
        }
        return neglGetOutputPortsEXT(dpy, memAddressSafe(attrib_list), memAddressSafe(ports), remainingSafe(ports), memAddress(num_ports)) != 0;
    }

    // --- [ eglOutputLayerAttribEXT ] ---

    /** {@code EGLBoolean eglOutputLayerAttribEXT(EGLDisplay dpy, EGLOutputLayerEXT layer, EGLint attribute, EGLAttrib value)} */
    public static @NativeType("EGLBoolean") boolean eglOutputLayerAttribEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLOutputLayerEXT") long layer, @NativeType("EGLint") int attribute, @NativeType("EGLAttrib") long value) {
        var __functionAddress = EGL.getCapabilities().eglOutputLayerAttribEXT;
        return $.OutputLayerAttribEXT(__functionAddress, dpy, layer, attribute, value);
    }

    // --- [ eglQueryOutputLayerAttribEXT ] ---

    /** {@code EGLBoolean eglQueryOutputLayerAttribEXT(EGLDisplay dpy, EGLOutputLayerEXT layer, EGLint attribute, EGLAttrib * value)} */
    public static int neglQueryOutputLayerAttribEXT(long dpy, long layer, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryOutputLayerAttribEXT;
        return $.QueryOutputLayerAttribEXT(__functionAddress, dpy, layer, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryOutputLayerAttribEXT(EGLDisplay dpy, EGLOutputLayerEXT layer, EGLint attribute, EGLAttrib * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryOutputLayerAttribEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLOutputLayerEXT") long layer, @NativeType("EGLint") int attribute, @NativeType("EGLAttrib *") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryOutputLayerAttribEXT(dpy, layer, attribute, memAddress(value)) != 0;
    }

    // --- [ eglQueryOutputLayerStringEXT ] ---

    /** {@code char * eglQueryOutputLayerStringEXT(EGLDisplay dpy, EGLOutputLayerEXT layer, EGLint name)} */
    public static long neglQueryOutputLayerStringEXT(long dpy, long layer, int name) {
        var __functionAddress = EGL.getCapabilities().eglQueryOutputLayerStringEXT;
        return $.QueryOutputLayerStringEXT(__functionAddress, dpy, layer, name);
    }

    /** {@code char * eglQueryOutputLayerStringEXT(EGLDisplay dpy, EGLOutputLayerEXT layer, EGLint name)} */
    public static @Nullable @NativeType("char *") String eglQueryOutputLayerStringEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLOutputLayerEXT") long layer, @NativeType("EGLint") int name) {
        var __result = neglQueryOutputLayerStringEXT(dpy, layer, name);
        return memASCIISafe(__result);
    }

    // --- [ eglOutputPortAttribEXT ] ---

    /** {@code EGLBoolean eglOutputPortAttribEXT(EGLDisplay dpy, EGLOutputPortEXT port, EGLint attribute, EGLAttrib value)} */
    public static @NativeType("EGLBoolean") boolean eglOutputPortAttribEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLOutputPortEXT") long port, @NativeType("EGLint") int attribute, @NativeType("EGLAttrib") long value) {
        var __functionAddress = EGL.getCapabilities().eglOutputPortAttribEXT;
        return $.OutputPortAttribEXT(__functionAddress, dpy, port, attribute, value);
    }

    // --- [ eglQueryOutputPortAttribEXT ] ---

    /** {@code EGLBoolean eglQueryOutputPortAttribEXT(EGLDisplay dpy, EGLOutputPortEXT port, EGLint attribute, EGLAttrib * value)} */
    public static int neglQueryOutputPortAttribEXT(long dpy, long port, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryOutputPortAttribEXT;
        return $.QueryOutputPortAttribEXT(__functionAddress, dpy, port, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryOutputPortAttribEXT(EGLDisplay dpy, EGLOutputPortEXT port, EGLint attribute, EGLAttrib * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryOutputPortAttribEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLOutputPortEXT") long port, @NativeType("EGLint") int attribute, @NativeType("EGLAttrib *") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryOutputPortAttribEXT(dpy, port, attribute, memAddress(value)) != 0;
    }

    // --- [ eglQueryOutputPortStringEXT ] ---

    /** {@code char * eglQueryOutputPortStringEXT(EGLDisplay dpy, EGLOutputPortEXT port, EGLint name)} */
    public static long neglQueryOutputPortStringEXT(long dpy, long port, int name) {
        var __functionAddress = EGL.getCapabilities().eglQueryOutputPortStringEXT;
        return $.QueryOutputPortStringEXT(__functionAddress, dpy, port, name);
    }

    /** {@code char * eglQueryOutputPortStringEXT(EGLDisplay dpy, EGLOutputPortEXT port, EGLint name)} */
    public static @Nullable @NativeType("char *") String eglQueryOutputPortStringEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLOutputPortEXT") long port, @NativeType("EGLint") int name) {
        var __result = neglQueryOutputPortStringEXT(dpy, port, name);
        return memASCIISafe(__result);
    }

}