/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class FBFoveation {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateFoveationProfileFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long profile);
        int DestroyFoveationProfileFB(MemorySegment __functionAddress, @FFMPointer long profile);
    }

    public static final int XR_FB_foveation_SPEC_VERSION = 1;

    public static final String XR_FB_FOVEATION_EXTENSION_NAME = "XR_FB_foveation";

    public static final int XR_OBJECT_TYPE_FOVEATION_PROFILE_FB = 1000114000;

    public static final int
        XR_TYPE_FOVEATION_PROFILE_CREATE_INFO_FB   = 1000114000,
        XR_TYPE_SWAPCHAIN_CREATE_INFO_FOVEATION_FB = 1000114001,
        XR_TYPE_SWAPCHAIN_STATE_FOVEATION_FB       = 1000114002;

    public static final long
        XR_SWAPCHAIN_CREATE_FOVEATION_SCALED_BIN_BIT_FB           = 0x1L,
        XR_SWAPCHAIN_CREATE_FOVEATION_FRAGMENT_DENSITY_MAP_BIT_FB = 0x2L;

    protected FBFoveation() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateFoveationProfileFB ] ---

    /** {@code XrResult xrCreateFoveationProfileFB(XrSession session, XrFoveationProfileCreateInfoFB const * createInfo, XrFoveationProfileFB * profile)} */
    public static int nxrCreateFoveationProfileFB(XrSession session, long createInfo, long profile) {
        var __functionAddress = session.capabilities().xrCreateFoveationProfileFB;
        return $.CreateFoveationProfileFB(__functionAddress, session.address(), createInfo, profile);
    }

    /** {@code XrResult xrCreateFoveationProfileFB(XrSession session, XrFoveationProfileCreateInfoFB const * createInfo, XrFoveationProfileFB * profile)} */
    public static @NativeType("XrResult") int xrCreateFoveationProfileFB(XrSession session, @NativeType("XrFoveationProfileCreateInfoFB const *") XrFoveationProfileCreateInfoFB createInfo, @NativeType("XrFoveationProfileFB *") PointerBuffer profile) {
        if (CHECKS) {
            check(profile, 1);
        }
        return nxrCreateFoveationProfileFB(session, createInfo.address(), memAddress(profile));
    }

    // --- [ xrDestroyFoveationProfileFB ] ---

    /** {@code XrResult xrDestroyFoveationProfileFB(XrFoveationProfileFB profile)} */
    public static @NativeType("XrResult") int xrDestroyFoveationProfileFB(XrFoveationProfileFB profile) {
        var __functionAddress = profile.capabilities().xrDestroyFoveationProfileFB;
        return $.DestroyFoveationProfileFB(__functionAddress, profile.address());
    }

}