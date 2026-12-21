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

public class EXTAppConsumedSwapchain {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateAppConsumedSwapchainEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long appConsumedSwapchain);
        int DestroyAppConsumedSwapchainEXT(MemorySegment __functionAddress, @FFMPointer long appConsumedSwapchain);
        int GetAppConsumedSwapchainPropertiesEXT(MemorySegment __functionAddress, @FFMPointer long appConsumedSwapchain, @FFMPointer long properties);
        int EnumerateAppConsumedSwapchainImagesEXT(MemorySegment __functionAddress, @FFMPointer long appConsumedSwapchain, @FFMUnsigned int imageCapacityInput, @FFMPointer long imageCountOutput, @FFMNullable @FFMPointer long images);
        int AcquireAppConsumedSwapchainImageEXT(MemorySegment __functionAddress, @FFMPointer long appConsumedSwapchain, @FFMPointer long acquireInfo, @FFMPointer long image);
        int ReleaseAppConsumedSwapchainImageEXT(MemorySegment __functionAddress, @FFMPointer long appConsumedSwapchain, @FFMNullable @FFMPointer long releaseInfo);
    }

    public static final int XR_EXT_app_consumed_swapchain_SPEC_VERSION = 1;

    public static final String XR_EXT_APP_CONSUMED_SWAPCHAIN_EXTENSION_NAME = "XR_EXT_app_consumed_swapchain";

    public static final int XR_OBJECT_TYPE_APP_CONSUMED_SWAPCHAIN_EXT = 1000877000;

    public static final int
        XR_TYPE_APP_CONSUMED_SWAPCHAIN_CREATE_INFO_EXT        = 1000877000,
        XR_TYPE_APP_CONSUMED_SWAPCHAIN_PROPERTIES_EXT         = 1000877001,
        XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_ACQUIRE_INFO_EXT = 1000877002,
        XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_STATE_EXT        = 1000877003,
        XR_TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_RELEASE_INFO_EXT = 1000877004;

    protected EXTAppConsumedSwapchain() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateAppConsumedSwapchainEXT ] ---

    /** {@code XrResult xrCreateAppConsumedSwapchainEXT(XrSession session, XrAppConsumedSwapchainCreateInfoEXT const * createInfo, XrAppConsumedSwapchainEXT * appConsumedSwapchain)} */
    public static int nxrCreateAppConsumedSwapchainEXT(XrSession session, long createInfo, long appConsumedSwapchain) {
        var __functionAddress = session.capabilities().xrCreateAppConsumedSwapchainEXT;
        return $.CreateAppConsumedSwapchainEXT(__functionAddress, session.address(), createInfo, appConsumedSwapchain);
    }

    /** {@code XrResult xrCreateAppConsumedSwapchainEXT(XrSession session, XrAppConsumedSwapchainCreateInfoEXT const * createInfo, XrAppConsumedSwapchainEXT * appConsumedSwapchain)} */
    public static @NativeType("XrResult") int xrCreateAppConsumedSwapchainEXT(XrSession session, @NativeType("XrAppConsumedSwapchainCreateInfoEXT const *") XrAppConsumedSwapchainCreateInfoEXT createInfo, @NativeType("XrAppConsumedSwapchainEXT *") PointerBuffer appConsumedSwapchain) {
        if (CHECKS) {
            check(appConsumedSwapchain, 1);
        }
        return nxrCreateAppConsumedSwapchainEXT(session, createInfo.address(), memAddress(appConsumedSwapchain));
    }

    // --- [ xrDestroyAppConsumedSwapchainEXT ] ---

    /** {@code XrResult xrDestroyAppConsumedSwapchainEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain)} */
    public static @NativeType("XrResult") int xrDestroyAppConsumedSwapchainEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain) {
        var __functionAddress = appConsumedSwapchain.capabilities().xrDestroyAppConsumedSwapchainEXT;
        return $.DestroyAppConsumedSwapchainEXT(__functionAddress, appConsumedSwapchain.address());
    }

    // --- [ xrGetAppConsumedSwapchainPropertiesEXT ] ---

    /** {@code XrResult xrGetAppConsumedSwapchainPropertiesEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, XrAppConsumedSwapchainPropertiesEXT * properties)} */
    public static int nxrGetAppConsumedSwapchainPropertiesEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, long properties) {
        var __functionAddress = appConsumedSwapchain.capabilities().xrGetAppConsumedSwapchainPropertiesEXT;
        return $.GetAppConsumedSwapchainPropertiesEXT(__functionAddress, appConsumedSwapchain.address(), properties);
    }

    /** {@code XrResult xrGetAppConsumedSwapchainPropertiesEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, XrAppConsumedSwapchainPropertiesEXT * properties)} */
    public static @NativeType("XrResult") int xrGetAppConsumedSwapchainPropertiesEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, @NativeType("XrAppConsumedSwapchainPropertiesEXT *") XrAppConsumedSwapchainPropertiesEXT properties) {
        return nxrGetAppConsumedSwapchainPropertiesEXT(appConsumedSwapchain, properties.address());
    }

    // --- [ xrEnumerateAppConsumedSwapchainImagesEXT ] ---

    /** {@code XrResult xrEnumerateAppConsumedSwapchainImagesEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, uint32_t imageCapacityInput, uint32_t * imageCountOutput, XrSwapchainImageBaseHeader * images)} */
    public static int nxrEnumerateAppConsumedSwapchainImagesEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, int imageCapacityInput, long imageCountOutput, long images) {
        var __functionAddress = appConsumedSwapchain.capabilities().xrEnumerateAppConsumedSwapchainImagesEXT;
        return $.EnumerateAppConsumedSwapchainImagesEXT(__functionAddress, appConsumedSwapchain.address(), imageCapacityInput, imageCountOutput, images);
    }

    /** {@code XrResult xrEnumerateAppConsumedSwapchainImagesEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, uint32_t imageCapacityInput, uint32_t * imageCountOutput, XrSwapchainImageBaseHeader * images)} */
    public static @NativeType("XrResult") int xrEnumerateAppConsumedSwapchainImagesEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, @NativeType("uint32_t *") IntBuffer imageCountOutput, @NativeType("XrSwapchainImageBaseHeader *") XrSwapchainImageBaseHeader.@Nullable Buffer images) {
        if (CHECKS) {
            check(imageCountOutput, 1);
        }
        return nxrEnumerateAppConsumedSwapchainImagesEXT(appConsumedSwapchain, remainingSafe(images), memAddress(imageCountOutput), memAddressSafe(images));
    }

    // --- [ xrAcquireAppConsumedSwapchainImageEXT ] ---

    /** {@code XrResult xrAcquireAppConsumedSwapchainImageEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, XrAppConsumedSwapchainImageAcquireInfoEXT const * acquireInfo, XrAppConsumedSwapchainImageStateEXT * image)} */
    public static int nxrAcquireAppConsumedSwapchainImageEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, long acquireInfo, long image) {
        var __functionAddress = appConsumedSwapchain.capabilities().xrAcquireAppConsumedSwapchainImageEXT;
        return $.AcquireAppConsumedSwapchainImageEXT(__functionAddress, appConsumedSwapchain.address(), acquireInfo, image);
    }

    /** {@code XrResult xrAcquireAppConsumedSwapchainImageEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, XrAppConsumedSwapchainImageAcquireInfoEXT const * acquireInfo, XrAppConsumedSwapchainImageStateEXT * image)} */
    public static @NativeType("XrResult") int xrAcquireAppConsumedSwapchainImageEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, @NativeType("XrAppConsumedSwapchainImageAcquireInfoEXT const *") XrAppConsumedSwapchainImageAcquireInfoEXT acquireInfo, @NativeType("XrAppConsumedSwapchainImageStateEXT *") XrAppConsumedSwapchainImageStateEXT image) {
        return nxrAcquireAppConsumedSwapchainImageEXT(appConsumedSwapchain, acquireInfo.address(), image.address());
    }

    // --- [ xrReleaseAppConsumedSwapchainImageEXT ] ---

    /** {@code XrResult xrReleaseAppConsumedSwapchainImageEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, XrAppConsumedSwapchainImageReleaseInfoEXT const * releaseInfo)} */
    public static int nxrReleaseAppConsumedSwapchainImageEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, long releaseInfo) {
        var __functionAddress = appConsumedSwapchain.capabilities().xrReleaseAppConsumedSwapchainImageEXT;
        return $.ReleaseAppConsumedSwapchainImageEXT(__functionAddress, appConsumedSwapchain.address(), releaseInfo);
    }

    /** {@code XrResult xrReleaseAppConsumedSwapchainImageEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, XrAppConsumedSwapchainImageReleaseInfoEXT const * releaseInfo)} */
    public static @NativeType("XrResult") int xrReleaseAppConsumedSwapchainImageEXT(XrAppConsumedSwapchainEXT appConsumedSwapchain, @Nullable @NativeType("XrAppConsumedSwapchainImageReleaseInfoEXT const *") XrAppConsumedSwapchainImageReleaseInfoEXT releaseInfo) {
        return nxrReleaseAppConsumedSwapchainImageEXT(appConsumedSwapchain, memAddressSafe(releaseInfo));
    }

}