/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class METAEnvironmentDepth {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateEnvironmentDepthProviderMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long environmentDepthProvider);
        int DestroyEnvironmentDepthProviderMETA(MemorySegment __functionAddress, @FFMPointer long environmentDepthProvider);
        int StartEnvironmentDepthProviderMETA(MemorySegment __functionAddress, @FFMPointer long environmentDepthProvider);
        int StopEnvironmentDepthProviderMETA(MemorySegment __functionAddress, @FFMPointer long environmentDepthProvider);
        int CreateEnvironmentDepthSwapchainMETA(MemorySegment __functionAddress, @FFMPointer long environmentDepthProvider, @FFMPointer long createInfo, @FFMPointer long swapchain);
        int DestroyEnvironmentDepthSwapchainMETA(MemorySegment __functionAddress, @FFMPointer long swapchain);
        int EnumerateEnvironmentDepthSwapchainImagesMETA(MemorySegment __functionAddress, @FFMPointer long swapchain, @FFMUnsigned int imageCapacityInput, @FFMPointer long imageCountOutput, @FFMNullable @FFMPointer long images);
        int GetEnvironmentDepthSwapchainStateMETA(MemorySegment __functionAddress, @FFMPointer long swapchain, @FFMPointer long state);
        int AcquireEnvironmentDepthImageMETA(MemorySegment __functionAddress, @FFMPointer long environmentDepthProvider, @FFMPointer long acquireInfo, @FFMPointer long environmentDepthImage);
        int SetEnvironmentDepthHandRemovalMETA(MemorySegment __functionAddress, @FFMPointer long environmentDepthProvider, @FFMPointer long setInfo);
    }

    public static final int XR_META_environment_depth_SPEC_VERSION = 2;

    public static final String XR_META_ENVIRONMENT_DEPTH_EXTENSION_NAME = "XR_META_environment_depth";

    public static final int
        XR_OBJECT_TYPE_ENVIRONMENT_DEPTH_PROVIDER_META  = 1000291000,
        XR_OBJECT_TYPE_ENVIRONMENT_DEPTH_SWAPCHAIN_META = 1000291001;

    public static final int
        XR_TYPE_ENVIRONMENT_DEPTH_PROVIDER_CREATE_INFO_META  = 1000291000,
        XR_TYPE_ENVIRONMENT_DEPTH_SWAPCHAIN_CREATE_INFO_META = 1000291001,
        XR_TYPE_ENVIRONMENT_DEPTH_SWAPCHAIN_STATE_META       = 1000291002,
        XR_TYPE_ENVIRONMENT_DEPTH_IMAGE_ACQUIRE_INFO_META    = 1000291003,
        XR_TYPE_ENVIRONMENT_DEPTH_IMAGE_VIEW_META            = 1000291004,
        XR_TYPE_ENVIRONMENT_DEPTH_IMAGE_META                 = 1000291005,
        XR_TYPE_ENVIRONMENT_DEPTH_HAND_REMOVAL_SET_INFO_META = 1000291006,
        XR_TYPE_SYSTEM_ENVIRONMENT_DEPTH_PROPERTIES_META     = 1000291007,
        XR_TYPE_ENVIRONMENT_DEPTH_IMAGE_TIMESTAMP_META       = 1000291008;

    public static final int XR_ENVIRONMENT_DEPTH_NOT_AVAILABLE_META = 1000291000;

    protected METAEnvironmentDepth() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateEnvironmentDepthProviderMETA ] ---

    /** {@code XrResult xrCreateEnvironmentDepthProviderMETA(XrSession session, XrEnvironmentDepthProviderCreateInfoMETA const * createInfo, XrEnvironmentDepthProviderMETA * environmentDepthProvider)} */
    public static int nxrCreateEnvironmentDepthProviderMETA(XrSession session, long createInfo, long environmentDepthProvider) {
        var __functionAddress = session.capabilities().xrCreateEnvironmentDepthProviderMETA;
        return $.CreateEnvironmentDepthProviderMETA(__functionAddress, session.address(), createInfo, environmentDepthProvider);
    }

    /** {@code XrResult xrCreateEnvironmentDepthProviderMETA(XrSession session, XrEnvironmentDepthProviderCreateInfoMETA const * createInfo, XrEnvironmentDepthProviderMETA * environmentDepthProvider)} */
    public static @NativeType("XrResult") int xrCreateEnvironmentDepthProviderMETA(XrSession session, @NativeType("XrEnvironmentDepthProviderCreateInfoMETA const *") XrEnvironmentDepthProviderCreateInfoMETA createInfo, @NativeType("XrEnvironmentDepthProviderMETA *") PointerBuffer environmentDepthProvider) {
        if (CHECKS) {
            check(environmentDepthProvider, 1);
        }
        return nxrCreateEnvironmentDepthProviderMETA(session, createInfo.address(), memAddress(environmentDepthProvider));
    }

    // --- [ xrDestroyEnvironmentDepthProviderMETA ] ---

    /** {@code XrResult xrDestroyEnvironmentDepthProviderMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider)} */
    public static @NativeType("XrResult") int xrDestroyEnvironmentDepthProviderMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider) {
        var __functionAddress = environmentDepthProvider.capabilities().xrDestroyEnvironmentDepthProviderMETA;
        return $.DestroyEnvironmentDepthProviderMETA(__functionAddress, environmentDepthProvider.address());
    }

    // --- [ xrStartEnvironmentDepthProviderMETA ] ---

    /** {@code XrResult xrStartEnvironmentDepthProviderMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider)} */
    public static @NativeType("XrResult") int xrStartEnvironmentDepthProviderMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider) {
        var __functionAddress = environmentDepthProvider.capabilities().xrStartEnvironmentDepthProviderMETA;
        return $.StartEnvironmentDepthProviderMETA(__functionAddress, environmentDepthProvider.address());
    }

    // --- [ xrStopEnvironmentDepthProviderMETA ] ---

    /** {@code XrResult xrStopEnvironmentDepthProviderMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider)} */
    public static @NativeType("XrResult") int xrStopEnvironmentDepthProviderMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider) {
        var __functionAddress = environmentDepthProvider.capabilities().xrStopEnvironmentDepthProviderMETA;
        return $.StopEnvironmentDepthProviderMETA(__functionAddress, environmentDepthProvider.address());
    }

    // --- [ xrCreateEnvironmentDepthSwapchainMETA ] ---

    /** {@code XrResult xrCreateEnvironmentDepthSwapchainMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, XrEnvironmentDepthSwapchainCreateInfoMETA const * createInfo, XrEnvironmentDepthSwapchainMETA * swapchain)} */
    public static int nxrCreateEnvironmentDepthSwapchainMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, long createInfo, long swapchain) {
        var __functionAddress = environmentDepthProvider.capabilities().xrCreateEnvironmentDepthSwapchainMETA;
        return $.CreateEnvironmentDepthSwapchainMETA(__functionAddress, environmentDepthProvider.address(), createInfo, swapchain);
    }

    /** {@code XrResult xrCreateEnvironmentDepthSwapchainMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, XrEnvironmentDepthSwapchainCreateInfoMETA const * createInfo, XrEnvironmentDepthSwapchainMETA * swapchain)} */
    public static @NativeType("XrResult") int xrCreateEnvironmentDepthSwapchainMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, @NativeType("XrEnvironmentDepthSwapchainCreateInfoMETA const *") XrEnvironmentDepthSwapchainCreateInfoMETA createInfo, @NativeType("XrEnvironmentDepthSwapchainMETA *") PointerBuffer swapchain) {
        if (CHECKS) {
            check(swapchain, 1);
        }
        return nxrCreateEnvironmentDepthSwapchainMETA(environmentDepthProvider, createInfo.address(), memAddress(swapchain));
    }

    // --- [ xrDestroyEnvironmentDepthSwapchainMETA ] ---

    /** {@code XrResult xrDestroyEnvironmentDepthSwapchainMETA(XrEnvironmentDepthSwapchainMETA swapchain)} */
    public static @NativeType("XrResult") int xrDestroyEnvironmentDepthSwapchainMETA(XrEnvironmentDepthSwapchainMETA swapchain) {
        var __functionAddress = swapchain.capabilities().xrDestroyEnvironmentDepthSwapchainMETA;
        return $.DestroyEnvironmentDepthSwapchainMETA(__functionAddress, swapchain.address());
    }

    // --- [ xrEnumerateEnvironmentDepthSwapchainImagesMETA ] ---

    /** {@code XrResult xrEnumerateEnvironmentDepthSwapchainImagesMETA(XrEnvironmentDepthSwapchainMETA swapchain, uint32_t imageCapacityInput, uint32_t * imageCountOutput, XrSwapchainImageBaseHeader * images)} */
    public static int nxrEnumerateEnvironmentDepthSwapchainImagesMETA(XrEnvironmentDepthSwapchainMETA swapchain, int imageCapacityInput, long imageCountOutput, long images) {
        var __functionAddress = swapchain.capabilities().xrEnumerateEnvironmentDepthSwapchainImagesMETA;
        return $.EnumerateEnvironmentDepthSwapchainImagesMETA(__functionAddress, swapchain.address(), imageCapacityInput, imageCountOutput, images);
    }

    /** {@code XrResult xrEnumerateEnvironmentDepthSwapchainImagesMETA(XrEnvironmentDepthSwapchainMETA swapchain, uint32_t imageCapacityInput, uint32_t * imageCountOutput, XrSwapchainImageBaseHeader * images)} */
    public static @NativeType("XrResult") int xrEnumerateEnvironmentDepthSwapchainImagesMETA(XrEnvironmentDepthSwapchainMETA swapchain, @NativeType("uint32_t *") IntBuffer imageCountOutput, @NativeType("XrSwapchainImageBaseHeader *") XrSwapchainImageBaseHeader.@Nullable Buffer images) {
        if (CHECKS) {
            check(imageCountOutput, 1);
        }
        return nxrEnumerateEnvironmentDepthSwapchainImagesMETA(swapchain, remainingSafe(images), memAddress(imageCountOutput), memAddressSafe(images));
    }

    // --- [ xrGetEnvironmentDepthSwapchainStateMETA ] ---

    /** {@code XrResult xrGetEnvironmentDepthSwapchainStateMETA(XrEnvironmentDepthSwapchainMETA swapchain, XrEnvironmentDepthSwapchainStateMETA * state)} */
    public static int nxrGetEnvironmentDepthSwapchainStateMETA(XrEnvironmentDepthSwapchainMETA swapchain, long state) {
        var __functionAddress = swapchain.capabilities().xrGetEnvironmentDepthSwapchainStateMETA;
        return $.GetEnvironmentDepthSwapchainStateMETA(__functionAddress, swapchain.address(), state);
    }

    /** {@code XrResult xrGetEnvironmentDepthSwapchainStateMETA(XrEnvironmentDepthSwapchainMETA swapchain, XrEnvironmentDepthSwapchainStateMETA * state)} */
    public static @NativeType("XrResult") int xrGetEnvironmentDepthSwapchainStateMETA(XrEnvironmentDepthSwapchainMETA swapchain, @NativeType("XrEnvironmentDepthSwapchainStateMETA *") XrEnvironmentDepthSwapchainStateMETA state) {
        return nxrGetEnvironmentDepthSwapchainStateMETA(swapchain, state.address());
    }

    // --- [ xrAcquireEnvironmentDepthImageMETA ] ---

    /** {@code XrResult xrAcquireEnvironmentDepthImageMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, XrEnvironmentDepthImageAcquireInfoMETA const * acquireInfo, XrEnvironmentDepthImageMETA * environmentDepthImage)} */
    public static int nxrAcquireEnvironmentDepthImageMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, long acquireInfo, long environmentDepthImage) {
        var __functionAddress = environmentDepthProvider.capabilities().xrAcquireEnvironmentDepthImageMETA;
        if (CHECKS) {
            XrEnvironmentDepthImageAcquireInfoMETA.validate(acquireInfo);
        }
        return $.AcquireEnvironmentDepthImageMETA(__functionAddress, environmentDepthProvider.address(), acquireInfo, environmentDepthImage);
    }

    /** {@code XrResult xrAcquireEnvironmentDepthImageMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, XrEnvironmentDepthImageAcquireInfoMETA const * acquireInfo, XrEnvironmentDepthImageMETA * environmentDepthImage)} */
    public static @NativeType("XrResult") int xrAcquireEnvironmentDepthImageMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, @NativeType("XrEnvironmentDepthImageAcquireInfoMETA const *") XrEnvironmentDepthImageAcquireInfoMETA acquireInfo, @NativeType("XrEnvironmentDepthImageMETA *") XrEnvironmentDepthImageMETA environmentDepthImage) {
        return nxrAcquireEnvironmentDepthImageMETA(environmentDepthProvider, acquireInfo.address(), environmentDepthImage.address());
    }

    // --- [ xrSetEnvironmentDepthHandRemovalMETA ] ---

    /** {@code XrResult xrSetEnvironmentDepthHandRemovalMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, XrEnvironmentDepthHandRemovalSetInfoMETA const * setInfo)} */
    public static int nxrSetEnvironmentDepthHandRemovalMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, long setInfo) {
        var __functionAddress = environmentDepthProvider.capabilities().xrSetEnvironmentDepthHandRemovalMETA;
        return $.SetEnvironmentDepthHandRemovalMETA(__functionAddress, environmentDepthProvider.address(), setInfo);
    }

    /** {@code XrResult xrSetEnvironmentDepthHandRemovalMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, XrEnvironmentDepthHandRemovalSetInfoMETA const * setInfo)} */
    public static @NativeType("XrResult") int xrSetEnvironmentDepthHandRemovalMETA(XrEnvironmentDepthProviderMETA environmentDepthProvider, @NativeType("XrEnvironmentDepthHandRemovalSetInfoMETA const *") XrEnvironmentDepthHandRemovalSetInfoMETA setInfo) {
        return nxrSetEnvironmentDepthHandRemovalMETA(environmentDepthProvider, setInfo.address());
    }

}