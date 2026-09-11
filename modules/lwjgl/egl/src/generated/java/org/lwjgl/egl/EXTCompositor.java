/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTCompositor {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean CompositorSetContextListEXT(MemorySegment __functionAddress, @FFMPointer long external_ref_ids, int num_entries);
        @FFMBooleanInt boolean CompositorSetContextAttributesEXT(MemorySegment __functionAddress, int external_ref_id, @FFMPointer long context_attributes, int num_entries);
        @FFMBooleanInt boolean CompositorSetWindowListEXT(MemorySegment __functionAddress, int external_ref_id, @FFMPointer long external_win_ids, int num_entries);
        @FFMBooleanInt boolean CompositorSetWindowAttributesEXT(MemorySegment __functionAddress, int external_win_id, @FFMPointer long window_attributes, int num_entries);
        @FFMBooleanInt boolean CompositorBindTexWindowEXT(MemorySegment __functionAddress, int external_win_id);
        @FFMBooleanInt boolean CompositorSetSizeEXT(MemorySegment __functionAddress, int external_win_id, int width, int height);
        @FFMBooleanInt boolean CompositorSwapPolicyEXT(MemorySegment __functionAddress, int external_win_id, int policy);
    }

    public static final int EGL_PRIMARY_COMPOSITOR_CONTEXT_EXT = 0x3460;

    public static final int EGL_EXTERNAL_REF_ID_EXT = 0x3461;

    public static final int
        EGL_COMPOSITOR_DROP_NEWEST_FRAME_EXT = 0x3462,
        EGL_COMPOSITOR_KEEP_NEWEST_FRAME_EXT = 0x3463;

    protected EXTCompositor() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCompositorSetContextListEXT ] ---

    /** {@code EGLBoolean eglCompositorSetContextListEXT(EGLint const * external_ref_ids, EGLint num_entries)} */
    public static int neglCompositorSetContextListEXT(long external_ref_ids, int num_entries) {
        var __functionAddress = EGL.getCapabilities().eglCompositorSetContextListEXT;
        return $.CompositorSetContextListEXT(__functionAddress, external_ref_ids, num_entries) ? 1 : 0;
    }

    /** {@code EGLBoolean eglCompositorSetContextListEXT(EGLint const * external_ref_ids, EGLint num_entries)} */
    public static @NativeType("EGLBoolean") boolean eglCompositorSetContextListEXT(@NativeType("EGLint const *") IntBuffer external_ref_ids) {
        return neglCompositorSetContextListEXT(memAddress(external_ref_ids), external_ref_ids.remaining()) != 0;
    }

    // --- [ eglCompositorSetContextAttributesEXT ] ---

    /** {@code EGLBoolean eglCompositorSetContextAttributesEXT(EGLint external_ref_id, EGLint const * context_attributes, EGLint num_entries)} */
    public static int neglCompositorSetContextAttributesEXT(int external_ref_id, long context_attributes, int num_entries) {
        var __functionAddress = EGL.getCapabilities().eglCompositorSetContextAttributesEXT;
        return $.CompositorSetContextAttributesEXT(__functionAddress, external_ref_id, context_attributes, num_entries) ? 1 : 0;
    }

    /** {@code EGLBoolean eglCompositorSetContextAttributesEXT(EGLint external_ref_id, EGLint const * context_attributes, EGLint num_entries)} */
    public static @NativeType("EGLBoolean") boolean eglCompositorSetContextAttributesEXT(@NativeType("EGLint") int external_ref_id, @NativeType("EGLint const *") IntBuffer context_attributes) {
        return neglCompositorSetContextAttributesEXT(external_ref_id, memAddress(context_attributes), context_attributes.remaining()) != 0;
    }

    // --- [ eglCompositorSetWindowListEXT ] ---

    /** {@code EGLBoolean eglCompositorSetWindowListEXT(EGLint external_ref_id, EGLint const * external_win_ids, EGLint num_entries)} */
    public static int neglCompositorSetWindowListEXT(int external_ref_id, long external_win_ids, int num_entries) {
        var __functionAddress = EGL.getCapabilities().eglCompositorSetWindowListEXT;
        return $.CompositorSetWindowListEXT(__functionAddress, external_ref_id, external_win_ids, num_entries) ? 1 : 0;
    }

    /** {@code EGLBoolean eglCompositorSetWindowListEXT(EGLint external_ref_id, EGLint const * external_win_ids, EGLint num_entries)} */
    public static @NativeType("EGLBoolean") boolean eglCompositorSetWindowListEXT(@NativeType("EGLint") int external_ref_id, @NativeType("EGLint const *") IntBuffer external_win_ids) {
        return neglCompositorSetWindowListEXT(external_ref_id, memAddress(external_win_ids), external_win_ids.remaining()) != 0;
    }

    // --- [ eglCompositorSetWindowAttributesEXT ] ---

    /** {@code EGLBoolean eglCompositorSetWindowAttributesEXT(EGLint external_win_id, EGLint const * window_attributes, EGLint num_entries)} */
    public static int neglCompositorSetWindowAttributesEXT(int external_win_id, long window_attributes, int num_entries) {
        var __functionAddress = EGL.getCapabilities().eglCompositorSetWindowAttributesEXT;
        return $.CompositorSetWindowAttributesEXT(__functionAddress, external_win_id, window_attributes, num_entries) ? 1 : 0;
    }

    /** {@code EGLBoolean eglCompositorSetWindowAttributesEXT(EGLint external_win_id, EGLint const * window_attributes, EGLint num_entries)} */
    public static @NativeType("EGLBoolean") boolean eglCompositorSetWindowAttributesEXT(@NativeType("EGLint") int external_win_id, @NativeType("EGLint const *") IntBuffer window_attributes) {
        return neglCompositorSetWindowAttributesEXT(external_win_id, memAddress(window_attributes), window_attributes.remaining()) != 0;
    }

    // --- [ eglCompositorBindTexWindowEXT ] ---

    /** {@code EGLBoolean eglCompositorBindTexWindowEXT(EGLint external_win_id)} */
    public static @NativeType("EGLBoolean") boolean eglCompositorBindTexWindowEXT(@NativeType("EGLint") int external_win_id) {
        var __functionAddress = EGL.getCapabilities().eglCompositorBindTexWindowEXT;
        return $.CompositorBindTexWindowEXT(__functionAddress, external_win_id);
    }

    // --- [ eglCompositorSetSizeEXT ] ---

    /** {@code EGLBoolean eglCompositorSetSizeEXT(EGLint external_win_id, EGLint width, EGLint height)} */
    public static @NativeType("EGLBoolean") boolean eglCompositorSetSizeEXT(@NativeType("EGLint") int external_win_id, @NativeType("EGLint") int width, @NativeType("EGLint") int height) {
        var __functionAddress = EGL.getCapabilities().eglCompositorSetSizeEXT;
        return $.CompositorSetSizeEXT(__functionAddress, external_win_id, width, height);
    }

    // --- [ eglCompositorSwapPolicyEXT ] ---

    /** {@code EGLBoolean eglCompositorSwapPolicyEXT(EGLint external_win_id, EGLint policy)} */
    public static @NativeType("EGLBoolean") boolean eglCompositorSwapPolicyEXT(@NativeType("EGLint") int external_win_id, @NativeType("EGLint") int policy) {
        var __functionAddress = EGL.getCapabilities().eglCompositorSwapPolicyEXT;
        return $.CompositorSwapPolicyEXT(__functionAddress, external_win_id, policy);
    }

}