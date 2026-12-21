/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val EXT_app_consumed_swapchain = "EXTAppConsumedSwapchain".nativeClassXR("EXT_app_consumed_swapchain", type = "instance", postfix = "EXT") {
    ints(
        "EXT_app_consumed_swapchain_SPEC_VERSION".."1"
    )

    strings(
        "EXT_APP_CONSUMED_SWAPCHAIN_EXTENSION_NAME".."XR_EXT_app_consumed_swapchain"
    )

    XrObjectType.values(
        "OBJECT_TYPE_APP_CONSUMED_SWAPCHAIN_EXT".."1000877000"
    )

    XrStructureType.values(
        "TYPE_APP_CONSUMED_SWAPCHAIN_CREATE_INFO_EXT".."1000877000",
        "TYPE_APP_CONSUMED_SWAPCHAIN_PROPERTIES_EXT".."1000877001",
        "TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_ACQUIRE_INFO_EXT".."1000877002",
        "TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_STATE_EXT".."1000877003",
        "TYPE_APP_CONSUMED_SWAPCHAIN_IMAGE_RELEASE_INFO_EXT".."1000877004"
    )

    XrResult(
        "CreateAppConsumedSwapchainEXT",

        XrSession("session"),
        XrAppConsumedSwapchainCreateInfoEXT.const.p("createInfo"),
        Check(1)..XrAppConsumedSwapchainEXT.p("appConsumedSwapchain")
    )

    XrResult(
        "DestroyAppConsumedSwapchainEXT",

        XrAppConsumedSwapchainEXT("appConsumedSwapchain")
    )

    XrResult(
        "GetAppConsumedSwapchainPropertiesEXT",

        XrAppConsumedSwapchainEXT("appConsumedSwapchain"),
        XrAppConsumedSwapchainPropertiesEXT.p("properties")
    )

    XrResult(
        "EnumerateAppConsumedSwapchainImagesEXT",

        XrAppConsumedSwapchainEXT("appConsumedSwapchain"),
        AutoSize("images")..uint32_t("imageCapacityInput"),
        Check(1)..uint32_t.p("imageCountOutput"),
        nullable..XrSwapchainImageBaseHeader.p("images")
    )

    XrResult(
        "AcquireAppConsumedSwapchainImageEXT",

        XrAppConsumedSwapchainEXT("appConsumedSwapchain"),
        XrAppConsumedSwapchainImageAcquireInfoEXT.const.p("acquireInfo"),
        XrAppConsumedSwapchainImageStateEXT.p("image")
    )

    XrResult(
        "ReleaseAppConsumedSwapchainImageEXT",

        XrAppConsumedSwapchainEXT("appConsumedSwapchain"),
        nullable..XrAppConsumedSwapchainImageReleaseInfoEXT.const.p("releaseInfo")
    )
}