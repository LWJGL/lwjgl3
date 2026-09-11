/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class FBSwapchainUpdateState {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int UpdateSwapchainFB(MemorySegment __functionAddress, @FFMPointer long swapchain, @FFMPointer long state);
        int GetSwapchainStateFB(MemorySegment __functionAddress, @FFMPointer long swapchain, @FFMPointer long state);
    }

    public static final int XR_FB_swapchain_update_state_SPEC_VERSION = 3;

    public static final String XR_FB_SWAPCHAIN_UPDATE_STATE_EXTENSION_NAME = "XR_FB_swapchain_update_state";

    protected FBSwapchainUpdateState() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrUpdateSwapchainFB ] ---

    /** {@code XrResult xrUpdateSwapchainFB(XrSwapchain swapchain, XrSwapchainStateBaseHeaderFB const * state)} */
    public static int nxrUpdateSwapchainFB(XrSwapchain swapchain, long state) {
        var __functionAddress = swapchain.capabilities().xrUpdateSwapchainFB;
        return $.UpdateSwapchainFB(__functionAddress, swapchain.address(), state);
    }

    /** {@code XrResult xrUpdateSwapchainFB(XrSwapchain swapchain, XrSwapchainStateBaseHeaderFB const * state)} */
    public static @NativeType("XrResult") int xrUpdateSwapchainFB(XrSwapchain swapchain, @NativeType("XrSwapchainStateBaseHeaderFB const *") XrSwapchainStateBaseHeaderFB state) {
        return nxrUpdateSwapchainFB(swapchain, state.address());
    }

    // --- [ xrGetSwapchainStateFB ] ---

    /** {@code XrResult xrGetSwapchainStateFB(XrSwapchain swapchain, XrSwapchainStateBaseHeaderFB * state)} */
    public static int nxrGetSwapchainStateFB(XrSwapchain swapchain, long state) {
        var __functionAddress = swapchain.capabilities().xrGetSwapchainStateFB;
        return $.GetSwapchainStateFB(__functionAddress, swapchain.address(), state);
    }

    /** {@code XrResult xrGetSwapchainStateFB(XrSwapchain swapchain, XrSwapchainStateBaseHeaderFB * state)} */
    public static @NativeType("XrResult") int xrGetSwapchainStateFB(XrSwapchain swapchain, @NativeType("XrSwapchainStateBaseHeaderFB *") XrSwapchainStateBaseHeaderFB state) {
        return nxrGetSwapchainStateFB(swapchain, state.address());
    }

}