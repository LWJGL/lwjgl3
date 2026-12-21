/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;
import java.util.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;

/**
 * Reports the enabled capabilities and function pointers of a Vulkan {@code VkInstance}.
 * 
 * <p>The addresses are cached for future use. This class also allows developers to query the capabilities made available to the Vulkan instance handle.</p>
 */
@SuppressWarnings("SimplifiableIfStatement")
public final class VKCapabilitiesInstance {

    /** Function pointers for VK10 */
    public final MemorySegment
        vkDestroyInstance,
        vkEnumeratePhysicalDevices,
        vkGetPhysicalDeviceFeatures,
        vkGetPhysicalDeviceFormatProperties,
        vkGetPhysicalDeviceImageFormatProperties,
        vkGetPhysicalDeviceProperties,
        vkGetPhysicalDeviceQueueFamilyProperties,
        vkGetPhysicalDeviceMemoryProperties,
        vkCreateDevice,
        vkEnumerateDeviceExtensionProperties,
        vkEnumerateDeviceLayerProperties,
        vkGetPhysicalDeviceSparseImageFormatProperties;

    /** Function pointers for VK11 */
    public final MemorySegment
        vkEnumeratePhysicalDeviceGroups,
        vkGetPhysicalDeviceFeatures2,
        vkGetPhysicalDeviceProperties2,
        vkGetPhysicalDeviceFormatProperties2,
        vkGetPhysicalDeviceImageFormatProperties2,
        vkGetPhysicalDeviceQueueFamilyProperties2,
        vkGetPhysicalDeviceMemoryProperties2,
        vkGetPhysicalDeviceSparseImageFormatProperties2,
        vkGetPhysicalDeviceExternalBufferProperties,
        vkGetPhysicalDeviceExternalFenceProperties,
        vkGetPhysicalDeviceExternalSemaphoreProperties;

    /** Function pointers for VK13 */
    public final MemorySegment
        vkGetPhysicalDeviceToolProperties;

    /** Function pointers for ARM_data_graph */
    public final MemorySegment
        vkGetPhysicalDeviceQueueFamilyDataGraphPropertiesARM,
        vkGetPhysicalDeviceQueueFamilyDataGraphProcessingEnginePropertiesARM;

    /** Function pointers for ARM_data_graph_instruction_set_tosa */
    public final MemorySegment
        vkGetPhysicalDeviceQueueFamilyDataGraphEngineOperationPropertiesARM;

    /** Function pointers for ARM_data_graph_optical_flow */
    public final MemorySegment
        vkGetPhysicalDeviceQueueFamilyDataGraphOpticalFlowImageFormatsARM;

    /** Function pointers for ARM_performance_counters_by_region */
    public final MemorySegment
        vkEnumeratePhysicalDeviceQueueFamilyPerformanceCountersByRegionARM;

    /** Function pointers for ARM_shader_instrumentation */
    public final MemorySegment
        vkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM;

    /** Function pointers for ARM_tensors */
    public final MemorySegment
        vkGetPhysicalDeviceExternalTensorPropertiesARM;

    /** Function pointers for EXT_acquire_drm_display */
    public final MemorySegment
        vkAcquireDrmDisplayEXT,
        vkGetDrmDisplayEXT;

    /** Function pointers for EXT_acquire_xlib_display */
    public final MemorySegment
        vkAcquireXlibDisplayEXT,
        vkGetRandROutputDisplayEXT;

    /** Function pointers for EXT_calibrated_timestamps */
    public final MemorySegment
        vkGetPhysicalDeviceCalibrateableTimeDomainsEXT;

    /** Function pointers for EXT_cooperative_matrix_maintenance1 */
    public final MemorySegment
        vkGetPhysicalDeviceCooperativeMatrixProperties2EXT;

    /** Function pointers for EXT_cooperative_vector */
    public final MemorySegment
        vkGetPhysicalDeviceCooperativeVectorPropertiesEXT;

    /** Function pointers for EXT_debug_report */
    public final MemorySegment
        vkCreateDebugReportCallbackEXT,
        vkDestroyDebugReportCallbackEXT,
        vkDebugReportMessageEXT;

    /** Function pointers for EXT_debug_utils */
    public final MemorySegment
        vkSetDebugUtilsObjectNameEXT,
        vkSetDebugUtilsObjectTagEXT,
        vkQueueBeginDebugUtilsLabelEXT,
        vkQueueEndDebugUtilsLabelEXT,
        vkQueueInsertDebugUtilsLabelEXT,
        vkCmdBeginDebugUtilsLabelEXT,
        vkCmdEndDebugUtilsLabelEXT,
        vkCmdInsertDebugUtilsLabelEXT,
        vkCreateDebugUtilsMessengerEXT,
        vkDestroyDebugUtilsMessengerEXT,
        vkSubmitDebugUtilsMessageEXT;

    /** Function pointers for EXT_descriptor_heap */
    public final MemorySegment
        vkGetPhysicalDeviceDescriptorSizeEXT;

    /** Function pointers for EXT_direct_mode_display */
    public final MemorySegment
        vkReleaseDisplayEXT;

    /** Function pointers for EXT_directfb_surface */
    public final MemorySegment
        vkCreateDirectFBSurfaceEXT,
        vkGetPhysicalDeviceDirectFBPresentationSupportEXT;

    /** Function pointers for EXT_display_surface_counter */
    public final MemorySegment
        vkGetPhysicalDeviceSurfaceCapabilities2EXT;

    /** Function pointers for EXT_full_screen_exclusive */
    public final MemorySegment
        vkGetPhysicalDeviceSurfacePresentModes2EXT;

    /** Function pointers for EXT_headless_surface */
    public final MemorySegment
        vkCreateHeadlessSurfaceEXT;

    /** Function pointers for EXT_metal_surface */
    public final MemorySegment
        vkCreateMetalSurfaceEXT;

    /** Function pointers for EXT_sample_locations */
    public final MemorySegment
        vkGetPhysicalDeviceMultisamplePropertiesEXT;

    /** Function pointers for EXT_tooling_info */
    public final MemorySegment
        vkGetPhysicalDeviceToolPropertiesEXT;

    /** Function pointers for KHR_android_surface */
    public final MemorySegment
        vkCreateAndroidSurfaceKHR;

    /** Function pointers for KHR_calibrated_timestamps */
    public final MemorySegment
        vkGetPhysicalDeviceCalibrateableTimeDomainsKHR;

    /** Function pointers for KHR_cooperative_matrix */
    public final MemorySegment
        vkGetPhysicalDeviceCooperativeMatrixPropertiesKHR;

    /** Function pointers for KHR_device_group */
    public final MemorySegment
        vkGetPhysicalDevicePresentRectanglesKHR;

    /** Function pointers for KHR_device_group_creation */
    public final MemorySegment
        vkEnumeratePhysicalDeviceGroupsKHR;

    /** Function pointers for KHR_display */
    public final MemorySegment
        vkGetPhysicalDeviceDisplayPropertiesKHR,
        vkGetPhysicalDeviceDisplayPlanePropertiesKHR,
        vkGetDisplayPlaneSupportedDisplaysKHR,
        vkGetDisplayModePropertiesKHR,
        vkCreateDisplayModeKHR,
        vkGetDisplayPlaneCapabilitiesKHR,
        vkCreateDisplayPlaneSurfaceKHR;

    /** Function pointers for KHR_external_fence_capabilities */
    public final MemorySegment
        vkGetPhysicalDeviceExternalFencePropertiesKHR;

    /** Function pointers for KHR_external_memory_capabilities */
    public final MemorySegment
        vkGetPhysicalDeviceExternalBufferPropertiesKHR;

    /** Function pointers for KHR_external_semaphore_capabilities */
    public final MemorySegment
        vkGetPhysicalDeviceExternalSemaphorePropertiesKHR;

    /** Function pointers for KHR_fragment_shading_rate */
    public final MemorySegment
        vkGetPhysicalDeviceFragmentShadingRatesKHR;

    /** Function pointers for KHR_get_display_properties2 */
    public final MemorySegment
        vkGetPhysicalDeviceDisplayProperties2KHR,
        vkGetPhysicalDeviceDisplayPlaneProperties2KHR,
        vkGetDisplayModeProperties2KHR,
        vkGetDisplayPlaneCapabilities2KHR;

    /** Function pointers for KHR_get_physical_device_properties2 */
    public final MemorySegment
        vkGetPhysicalDeviceFeatures2KHR,
        vkGetPhysicalDeviceProperties2KHR,
        vkGetPhysicalDeviceFormatProperties2KHR,
        vkGetPhysicalDeviceImageFormatProperties2KHR,
        vkGetPhysicalDeviceQueueFamilyProperties2KHR,
        vkGetPhysicalDeviceMemoryProperties2KHR,
        vkGetPhysicalDeviceSparseImageFormatProperties2KHR;

    /** Function pointers for KHR_get_surface_capabilities2 */
    public final MemorySegment
        vkGetPhysicalDeviceSurfaceCapabilities2KHR,
        vkGetPhysicalDeviceSurfaceFormats2KHR;

    /** Function pointers for KHR_performance_query */
    public final MemorySegment
        vkEnumeratePhysicalDeviceQueueFamilyPerformanceQueryCountersKHR,
        vkGetPhysicalDeviceQueueFamilyPerformanceQueryPassesKHR;

    /** Function pointers for KHR_surface */
    public final MemorySegment
        vkDestroySurfaceKHR,
        vkGetPhysicalDeviceSurfaceSupportKHR,
        vkGetPhysicalDeviceSurfaceCapabilitiesKHR,
        vkGetPhysicalDeviceSurfaceFormatsKHR,
        vkGetPhysicalDeviceSurfacePresentModesKHR;

    /** Function pointers for KHR_video_encode_queue */
    public final MemorySegment
        vkGetPhysicalDeviceVideoEncodeQualityLevelPropertiesKHR;

    /** Function pointers for KHR_video_queue */
    public final MemorySegment
        vkGetPhysicalDeviceVideoCapabilitiesKHR,
        vkGetPhysicalDeviceVideoFormatPropertiesKHR;

    /** Function pointers for KHR_wayland_surface */
    public final MemorySegment
        vkCreateWaylandSurfaceKHR,
        vkGetPhysicalDeviceWaylandPresentationSupportKHR;

    /** Function pointers for KHR_win32_surface */
    public final MemorySegment
        vkCreateWin32SurfaceKHR,
        vkGetPhysicalDeviceWin32PresentationSupportKHR;

    /** Function pointers for KHR_xcb_surface */
    public final MemorySegment
        vkCreateXcbSurfaceKHR,
        vkGetPhysicalDeviceXcbPresentationSupportKHR;

    /** Function pointers for KHR_xlib_surface */
    public final MemorySegment
        vkCreateXlibSurfaceKHR,
        vkGetPhysicalDeviceXlibPresentationSupportKHR;

    /** Function pointers for MVK_macos_surface */
    public final MemorySegment
        vkCreateMacOSSurfaceMVK;

    /** Function pointers for NV_acquire_winrt_display */
    public final MemorySegment
        vkAcquireWinrtDisplayNV,
        vkGetWinrtDisplayNV;

    /** Function pointers for NV_application_driver_state */
    public final MemorySegment
        vkGetApplicationDriverStateDataNV,
        vkRestoreApplicationDriverStateNV;

    /** Function pointers for NV_cooperative_matrix */
    public final MemorySegment
        vkGetPhysicalDeviceCooperativeMatrixPropertiesNV;

    /** Function pointers for NV_cooperative_matrix2 */
    public final MemorySegment
        vkGetPhysicalDeviceCooperativeMatrixFlexibleDimensionsPropertiesNV;

    /** Function pointers for NV_cooperative_vector */
    public final MemorySegment
        vkGetPhysicalDeviceCooperativeVectorPropertiesNV;

    /** Function pointers for NV_coverage_reduction_mode */
    public final MemorySegment
        vkGetPhysicalDeviceSupportedFramebufferMixedSamplesCombinationsNV;

    /** Function pointers for NV_external_memory_capabilities */
    public final MemorySegment
        vkGetPhysicalDeviceExternalImageFormatPropertiesNV;

    /** Function pointers for NV_internal_handle */
    public final MemorySegment
        vkGetPhysicalDeviceInternalHandleNV;

    /** Function pointers for NV_optical_flow */
    public final MemorySegment
        vkGetPhysicalDeviceOpticalFlowImageFormatsNV;

    /** Function pointers for SEC_ubm_surface */
    public final MemorySegment
        vkCreateUbmSurfaceSEC,
        vkGetPhysicalDeviceUbmPresentationSupportSEC;

    /** The Vulkan API version number. */
    public final int apiVersion;


    VKCapabilitiesInstance(FunctionProvider provider, int apiVersion, Set<String> ext, Set<String> deviceExt) {
        this.apiVersion = apiVersion;

        var caps = new MemorySegment[123];
        Arrays.fill(caps, MemorySegment.NULL);

        check_VK10(provider, caps, ext);
        check_VK11(provider, caps, ext);
        check_VK13(provider, caps, ext);
        check_ARM_data_graph(provider, caps, deviceExt);
        check_ARM_data_graph_instruction_set_tosa(provider, caps, deviceExt);
        check_ARM_data_graph_optical_flow(provider, caps, deviceExt);
        check_ARM_performance_counters_by_region(provider, caps, deviceExt);
        check_ARM_shader_instrumentation(provider, caps, deviceExt);
        check_ARM_tensors(provider, caps, deviceExt);
        check_EXT_acquire_drm_display(provider, caps, ext);
        check_EXT_acquire_xlib_display(provider, caps, ext);
        check_EXT_calibrated_timestamps(provider, caps, deviceExt);
        check_EXT_cooperative_matrix_maintenance1(provider, caps, deviceExt);
        check_EXT_cooperative_vector(provider, caps, deviceExt);
        check_EXT_debug_report(provider, caps, ext);
        check_EXT_debug_utils(provider, caps, ext);
        check_EXT_descriptor_heap(provider, caps, deviceExt);
        check_EXT_direct_mode_display(provider, caps, ext);
        check_EXT_directfb_surface(provider, caps, ext);
        check_EXT_display_surface_counter(provider, caps, ext);
        check_EXT_full_screen_exclusive(provider, caps, deviceExt);
        check_EXT_headless_surface(provider, caps, ext);
        check_EXT_metal_surface(provider, caps, ext);
        check_EXT_sample_locations(provider, caps, deviceExt);
        check_EXT_tooling_info(provider, caps, deviceExt);
        check_KHR_android_surface(provider, caps, ext);
        check_KHR_calibrated_timestamps(provider, caps, deviceExt);
        check_KHR_cooperative_matrix(provider, caps, deviceExt);
        check_KHR_device_group(provider, caps, deviceExt);
        check_KHR_device_group_creation(provider, caps, ext);
        check_KHR_display(provider, caps, ext);
        check_KHR_external_fence_capabilities(provider, caps, ext);
        check_KHR_external_memory_capabilities(provider, caps, ext);
        check_KHR_external_semaphore_capabilities(provider, caps, ext);
        check_KHR_fragment_shading_rate(provider, caps, deviceExt);
        check_KHR_get_display_properties2(provider, caps, ext);
        check_KHR_get_physical_device_properties2(provider, caps, ext);
        check_KHR_get_surface_capabilities2(provider, caps, ext);
        check_KHR_performance_query(provider, caps, deviceExt);
        check_KHR_surface(provider, caps, ext);
        check_KHR_swapchain(provider, caps, deviceExt);
        check_KHR_video_encode_queue(provider, caps, deviceExt);
        check_KHR_video_queue(provider, caps, deviceExt);
        check_KHR_wayland_surface(provider, caps, ext);
        check_KHR_win32_surface(provider, caps, ext);
        check_KHR_xcb_surface(provider, caps, ext);
        check_KHR_xlib_surface(provider, caps, ext);
        check_MVK_macos_surface(provider, caps, ext);
        check_NV_acquire_winrt_display(provider, caps, deviceExt);
        check_NV_application_driver_state(provider, caps, ext);
        check_NV_cooperative_matrix(provider, caps, deviceExt);
        check_NV_cooperative_matrix2(provider, caps, deviceExt);
        check_NV_cooperative_vector(provider, caps, deviceExt);
        check_NV_coverage_reduction_mode(provider, caps, deviceExt);
        check_NV_external_memory_capabilities(provider, caps, ext);
        check_NV_internal_handle(provider, caps, deviceExt);
        check_NV_optical_flow(provider, caps, deviceExt);
        check_SEC_ubm_surface(provider, caps, ext);

        vkDestroyInstance = caps[0];
        vkEnumeratePhysicalDevices = caps[1];
        vkGetPhysicalDeviceFeatures = caps[2];
        vkGetPhysicalDeviceFormatProperties = caps[3];
        vkGetPhysicalDeviceImageFormatProperties = caps[4];
        vkGetPhysicalDeviceProperties = caps[5];
        vkGetPhysicalDeviceQueueFamilyProperties = caps[6];
        vkGetPhysicalDeviceMemoryProperties = caps[7];
        vkCreateDevice = caps[8];
        vkEnumerateDeviceExtensionProperties = caps[9];
        vkEnumerateDeviceLayerProperties = caps[10];
        vkGetPhysicalDeviceSparseImageFormatProperties = caps[11];
        vkEnumeratePhysicalDeviceGroups = caps[12];
        vkGetPhysicalDeviceFeatures2 = caps[13];
        vkGetPhysicalDeviceProperties2 = caps[14];
        vkGetPhysicalDeviceFormatProperties2 = caps[15];
        vkGetPhysicalDeviceImageFormatProperties2 = caps[16];
        vkGetPhysicalDeviceQueueFamilyProperties2 = caps[17];
        vkGetPhysicalDeviceMemoryProperties2 = caps[18];
        vkGetPhysicalDeviceSparseImageFormatProperties2 = caps[19];
        vkGetPhysicalDeviceExternalBufferProperties = caps[20];
        vkGetPhysicalDeviceExternalFenceProperties = caps[21];
        vkGetPhysicalDeviceExternalSemaphoreProperties = caps[22];
        vkGetPhysicalDeviceToolProperties = caps[23];
        vkGetPhysicalDeviceQueueFamilyDataGraphPropertiesARM = caps[24];
        vkGetPhysicalDeviceQueueFamilyDataGraphProcessingEnginePropertiesARM = caps[25];
        vkGetPhysicalDeviceQueueFamilyDataGraphEngineOperationPropertiesARM = caps[26];
        vkGetPhysicalDeviceQueueFamilyDataGraphOpticalFlowImageFormatsARM = caps[27];
        vkEnumeratePhysicalDeviceQueueFamilyPerformanceCountersByRegionARM = caps[28];
        vkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM = caps[29];
        vkGetPhysicalDeviceExternalTensorPropertiesARM = caps[30];
        vkAcquireDrmDisplayEXT = caps[31];
        vkGetDrmDisplayEXT = caps[32];
        vkAcquireXlibDisplayEXT = caps[33];
        vkGetRandROutputDisplayEXT = caps[34];
        vkGetPhysicalDeviceCalibrateableTimeDomainsEXT = caps[35];
        vkGetPhysicalDeviceCooperativeMatrixProperties2EXT = caps[36];
        vkGetPhysicalDeviceCooperativeVectorPropertiesEXT = caps[37];
        vkCreateDebugReportCallbackEXT = caps[38];
        vkDestroyDebugReportCallbackEXT = caps[39];
        vkDebugReportMessageEXT = caps[40];
        vkSetDebugUtilsObjectNameEXT = caps[41];
        vkSetDebugUtilsObjectTagEXT = caps[42];
        vkQueueBeginDebugUtilsLabelEXT = caps[43];
        vkQueueEndDebugUtilsLabelEXT = caps[44];
        vkQueueInsertDebugUtilsLabelEXT = caps[45];
        vkCmdBeginDebugUtilsLabelEXT = caps[46];
        vkCmdEndDebugUtilsLabelEXT = caps[47];
        vkCmdInsertDebugUtilsLabelEXT = caps[48];
        vkCreateDebugUtilsMessengerEXT = caps[49];
        vkDestroyDebugUtilsMessengerEXT = caps[50];
        vkSubmitDebugUtilsMessageEXT = caps[51];
        vkGetPhysicalDeviceDescriptorSizeEXT = caps[52];
        vkReleaseDisplayEXT = caps[53];
        vkCreateDirectFBSurfaceEXT = caps[54];
        vkGetPhysicalDeviceDirectFBPresentationSupportEXT = caps[55];
        vkGetPhysicalDeviceSurfaceCapabilities2EXT = caps[56];
        vkGetPhysicalDeviceSurfacePresentModes2EXT = caps[57];
        vkCreateHeadlessSurfaceEXT = caps[58];
        vkCreateMetalSurfaceEXT = caps[59];
        vkGetPhysicalDeviceMultisamplePropertiesEXT = caps[60];
        vkGetPhysicalDeviceToolPropertiesEXT = caps[61];
        vkCreateAndroidSurfaceKHR = caps[62];
        vkGetPhysicalDeviceCalibrateableTimeDomainsKHR = caps[63];
        vkGetPhysicalDeviceCooperativeMatrixPropertiesKHR = caps[64];
        vkGetPhysicalDevicePresentRectanglesKHR = caps[65];
        vkEnumeratePhysicalDeviceGroupsKHR = caps[66];
        vkGetPhysicalDeviceDisplayPropertiesKHR = caps[67];
        vkGetPhysicalDeviceDisplayPlanePropertiesKHR = caps[68];
        vkGetDisplayPlaneSupportedDisplaysKHR = caps[69];
        vkGetDisplayModePropertiesKHR = caps[70];
        vkCreateDisplayModeKHR = caps[71];
        vkGetDisplayPlaneCapabilitiesKHR = caps[72];
        vkCreateDisplayPlaneSurfaceKHR = caps[73];
        vkGetPhysicalDeviceExternalFencePropertiesKHR = caps[74];
        vkGetPhysicalDeviceExternalBufferPropertiesKHR = caps[75];
        vkGetPhysicalDeviceExternalSemaphorePropertiesKHR = caps[76];
        vkGetPhysicalDeviceFragmentShadingRatesKHR = caps[77];
        vkGetPhysicalDeviceDisplayProperties2KHR = caps[78];
        vkGetPhysicalDeviceDisplayPlaneProperties2KHR = caps[79];
        vkGetDisplayModeProperties2KHR = caps[80];
        vkGetDisplayPlaneCapabilities2KHR = caps[81];
        vkGetPhysicalDeviceFeatures2KHR = caps[82];
        vkGetPhysicalDeviceProperties2KHR = caps[83];
        vkGetPhysicalDeviceFormatProperties2KHR = caps[84];
        vkGetPhysicalDeviceImageFormatProperties2KHR = caps[85];
        vkGetPhysicalDeviceQueueFamilyProperties2KHR = caps[86];
        vkGetPhysicalDeviceMemoryProperties2KHR = caps[87];
        vkGetPhysicalDeviceSparseImageFormatProperties2KHR = caps[88];
        vkGetPhysicalDeviceSurfaceCapabilities2KHR = caps[89];
        vkGetPhysicalDeviceSurfaceFormats2KHR = caps[90];
        vkEnumeratePhysicalDeviceQueueFamilyPerformanceQueryCountersKHR = caps[91];
        vkGetPhysicalDeviceQueueFamilyPerformanceQueryPassesKHR = caps[92];
        vkDestroySurfaceKHR = caps[93];
        vkGetPhysicalDeviceSurfaceSupportKHR = caps[94];
        vkGetPhysicalDeviceSurfaceCapabilitiesKHR = caps[95];
        vkGetPhysicalDeviceSurfaceFormatsKHR = caps[96];
        vkGetPhysicalDeviceSurfacePresentModesKHR = caps[97];
        vkGetPhysicalDeviceVideoEncodeQualityLevelPropertiesKHR = caps[98];
        vkGetPhysicalDeviceVideoCapabilitiesKHR = caps[99];
        vkGetPhysicalDeviceVideoFormatPropertiesKHR = caps[100];
        vkCreateWaylandSurfaceKHR = caps[101];
        vkGetPhysicalDeviceWaylandPresentationSupportKHR = caps[102];
        vkCreateWin32SurfaceKHR = caps[103];
        vkGetPhysicalDeviceWin32PresentationSupportKHR = caps[104];
        vkCreateXcbSurfaceKHR = caps[105];
        vkGetPhysicalDeviceXcbPresentationSupportKHR = caps[106];
        vkCreateXlibSurfaceKHR = caps[107];
        vkGetPhysicalDeviceXlibPresentationSupportKHR = caps[108];
        vkCreateMacOSSurfaceMVK = caps[109];
        vkAcquireWinrtDisplayNV = caps[110];
        vkGetWinrtDisplayNV = caps[111];
        vkGetApplicationDriverStateDataNV = caps[112];
        vkRestoreApplicationDriverStateNV = caps[113];
        vkGetPhysicalDeviceCooperativeMatrixPropertiesNV = caps[114];
        vkGetPhysicalDeviceCooperativeMatrixFlexibleDimensionsPropertiesNV = caps[115];
        vkGetPhysicalDeviceCooperativeVectorPropertiesNV = caps[116];
        vkGetPhysicalDeviceSupportedFramebufferMixedSamplesCombinationsNV = caps[117];
        vkGetPhysicalDeviceExternalImageFormatPropertiesNV = caps[118];
        vkGetPhysicalDeviceInternalHandleNV = caps[119];
        vkGetPhysicalDeviceOpticalFlowImageFormatsNV = caps[120];
        vkCreateUbmSurfaceSEC = caps[121];
        vkGetPhysicalDeviceUbmPresentationSupportSEC = caps[122];
    }

    private static void check_VK10(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("Vulkan10")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11
        },
            "vkDestroyInstance", "vkEnumeratePhysicalDevices", "vkGetPhysicalDeviceFeatures", "vkGetPhysicalDeviceFormatProperties",
            "vkGetPhysicalDeviceImageFormatProperties", "vkGetPhysicalDeviceProperties", "vkGetPhysicalDeviceQueueFamilyProperties",
            "vkGetPhysicalDeviceMemoryProperties", "vkCreateDevice", "vkEnumerateDeviceExtensionProperties", "vkEnumerateDeviceLayerProperties",
            "vkGetPhysicalDeviceSparseImageFormatProperties"
        ) || reportMissing("VK", "Vulkan10");
    }

    private static void check_VK11(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("Vulkan11")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22
        },
            "vkEnumeratePhysicalDeviceGroups", "vkGetPhysicalDeviceFeatures2", "vkGetPhysicalDeviceProperties2", "vkGetPhysicalDeviceFormatProperties2",
            "vkGetPhysicalDeviceImageFormatProperties2", "vkGetPhysicalDeviceQueueFamilyProperties2", "vkGetPhysicalDeviceMemoryProperties2",
            "vkGetPhysicalDeviceSparseImageFormatProperties2", "vkGetPhysicalDeviceExternalBufferProperties", "vkGetPhysicalDeviceExternalFenceProperties",
            "vkGetPhysicalDeviceExternalSemaphoreProperties"
        ) || reportMissing("VK", "Vulkan11");
    }

    private static void check_VK13(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("Vulkan13")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            23
        },
            "vkGetPhysicalDeviceToolProperties"
        ) || reportMissing("VK", "Vulkan13");
    }

    private static void check_ARM_data_graph(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_data_graph")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            24, 25
        },
            "vkGetPhysicalDeviceQueueFamilyDataGraphPropertiesARM", "vkGetPhysicalDeviceQueueFamilyDataGraphProcessingEnginePropertiesARM"
        ) || reportMissing("VK", "VK_ARM_data_graph");
    }

    private static void check_ARM_data_graph_instruction_set_tosa(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_data_graph_instruction_set_tosa")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            26
        },
            "vkGetPhysicalDeviceQueueFamilyDataGraphEngineOperationPropertiesARM"
        ) || reportMissing("VK", "VK_ARM_data_graph_instruction_set_tosa");
    }

    private static void check_ARM_data_graph_optical_flow(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_data_graph_optical_flow")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            27, 26
        },
            "vkGetPhysicalDeviceQueueFamilyDataGraphOpticalFlowImageFormatsARM", "vkGetPhysicalDeviceQueueFamilyDataGraphEngineOperationPropertiesARM"
        ) || reportMissing("VK", "VK_ARM_data_graph_optical_flow");
    }

    private static void check_ARM_performance_counters_by_region(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_performance_counters_by_region")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            28
        },
            "vkEnumeratePhysicalDeviceQueueFamilyPerformanceCountersByRegionARM"
        ) || reportMissing("VK", "VK_ARM_performance_counters_by_region");
    }

    private static void check_ARM_shader_instrumentation(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_shader_instrumentation")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            29
        },
            "vkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM"
        ) || reportMissing("VK", "VK_ARM_shader_instrumentation");
    }

    private static void check_ARM_tensors(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_tensors")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            30
        },
            "vkGetPhysicalDeviceExternalTensorPropertiesARM"
        ) || reportMissing("VK", "VK_ARM_tensors");
    }

    private static void check_EXT_acquire_drm_display(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_acquire_drm_display")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            31, 32
        },
            "vkAcquireDrmDisplayEXT", "vkGetDrmDisplayEXT"
        ) || reportMissing("VK", "VK_EXT_acquire_drm_display");
    }

    private static void check_EXT_acquire_xlib_display(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_acquire_xlib_display")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            33, 34
        },
            "vkAcquireXlibDisplayEXT", "vkGetRandROutputDisplayEXT"
        ) || reportMissing("VK", "VK_EXT_acquire_xlib_display");
    }

    private static void check_EXT_calibrated_timestamps(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_calibrated_timestamps")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            35
        },
            "vkGetPhysicalDeviceCalibrateableTimeDomainsEXT"
        ) || reportMissing("VK", "VK_EXT_calibrated_timestamps");
    }

    private static void check_EXT_cooperative_matrix_maintenance1(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_cooperative_matrix_maintenance1")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            36
        },
            "vkGetPhysicalDeviceCooperativeMatrixProperties2EXT"
        ) || reportMissing("VK", "VK_EXT_cooperative_matrix_maintenance1");
    }

    private static void check_EXT_cooperative_vector(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_cooperative_vector")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            37
        },
            "vkGetPhysicalDeviceCooperativeVectorPropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_cooperative_vector");
    }

    private static void check_EXT_debug_report(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_debug_report")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            38, 39, 40
        },
            "vkCreateDebugReportCallbackEXT", "vkDestroyDebugReportCallbackEXT", "vkDebugReportMessageEXT"
        ) || reportMissing("VK", "VK_EXT_debug_report");
    }

    private static void check_EXT_debug_utils(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_debug_utils")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51
        },
            "vkSetDebugUtilsObjectNameEXT", "vkSetDebugUtilsObjectTagEXT", "vkQueueBeginDebugUtilsLabelEXT", "vkQueueEndDebugUtilsLabelEXT",
            "vkQueueInsertDebugUtilsLabelEXT", "vkCmdBeginDebugUtilsLabelEXT", "vkCmdEndDebugUtilsLabelEXT", "vkCmdInsertDebugUtilsLabelEXT",
            "vkCreateDebugUtilsMessengerEXT", "vkDestroyDebugUtilsMessengerEXT", "vkSubmitDebugUtilsMessageEXT"
        ) || reportMissing("VK", "VK_EXT_debug_utils");
    }

    private static void check_EXT_descriptor_heap(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_descriptor_heap")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            52
        },
            "vkGetPhysicalDeviceDescriptorSizeEXT"
        ) || reportMissing("VK", "VK_EXT_descriptor_heap");
    }

    private static void check_EXT_direct_mode_display(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_direct_mode_display")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            53
        },
            "vkReleaseDisplayEXT"
        ) || reportMissing("VK", "VK_EXT_direct_mode_display");
    }

    private static void check_EXT_directfb_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_directfb_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            54, 55
        },
            "vkCreateDirectFBSurfaceEXT", "vkGetPhysicalDeviceDirectFBPresentationSupportEXT"
        ) || reportMissing("VK", "VK_EXT_directfb_surface");
    }

    private static void check_EXT_display_surface_counter(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_display_surface_counter")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            56
        },
            "vkGetPhysicalDeviceSurfaceCapabilities2EXT"
        ) || reportMissing("VK", "VK_EXT_display_surface_counter");
    }

    private static void check_EXT_full_screen_exclusive(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_full_screen_exclusive")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            57
        },
            "vkGetPhysicalDeviceSurfacePresentModes2EXT"
        ) || reportMissing("VK", "VK_EXT_full_screen_exclusive");
    }

    private static void check_EXT_headless_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_headless_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            58
        },
            "vkCreateHeadlessSurfaceEXT"
        ) || reportMissing("VK", "VK_EXT_headless_surface");
    }

    private static void check_EXT_metal_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_metal_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            59
        },
            "vkCreateMetalSurfaceEXT"
        ) || reportMissing("VK", "VK_EXT_metal_surface");
    }

    private static void check_EXT_sample_locations(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_sample_locations")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            60
        },
            "vkGetPhysicalDeviceMultisamplePropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_sample_locations");
    }

    private static void check_EXT_tooling_info(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_tooling_info")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            61
        },
            "vkGetPhysicalDeviceToolPropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_tooling_info");
    }

    private static void check_KHR_android_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_android_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            62
        },
            "vkCreateAndroidSurfaceKHR"
        ) || reportMissing("VK", "VK_KHR_android_surface");
    }

    private static void check_KHR_calibrated_timestamps(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_calibrated_timestamps")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            63
        },
            "vkGetPhysicalDeviceCalibrateableTimeDomainsKHR"
        ) || reportMissing("VK", "VK_KHR_calibrated_timestamps");
    }

    private static void check_KHR_cooperative_matrix(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_cooperative_matrix")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            64
        },
            "vkGetPhysicalDeviceCooperativeMatrixPropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_cooperative_matrix");
    }

    private static void check_KHR_device_group(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_device_group")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_surface") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            flag0 + 65
        },
            "vkGetPhysicalDevicePresentRectanglesKHR"
        ) || reportMissing("VK", "VK_KHR_device_group");
    }

    private static void check_KHR_device_group_creation(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_device_group_creation")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            66
        },
            "vkEnumeratePhysicalDeviceGroupsKHR"
        ) || reportMissing("VK", "VK_KHR_device_group_creation");
    }

    private static void check_KHR_display(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_display")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            67, 68, 69, 70, 71, 72, 73
        },
            "vkGetPhysicalDeviceDisplayPropertiesKHR", "vkGetPhysicalDeviceDisplayPlanePropertiesKHR", "vkGetDisplayPlaneSupportedDisplaysKHR",
            "vkGetDisplayModePropertiesKHR", "vkCreateDisplayModeKHR", "vkGetDisplayPlaneCapabilitiesKHR", "vkCreateDisplayPlaneSurfaceKHR"
        ) || reportMissing("VK", "VK_KHR_display");
    }

    private static void check_KHR_external_fence_capabilities(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_fence_capabilities")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            74
        },
            "vkGetPhysicalDeviceExternalFencePropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_fence_capabilities");
    }

    private static void check_KHR_external_memory_capabilities(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_memory_capabilities")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            75
        },
            "vkGetPhysicalDeviceExternalBufferPropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_memory_capabilities");
    }

    private static void check_KHR_external_semaphore_capabilities(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_semaphore_capabilities")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            76
        },
            "vkGetPhysicalDeviceExternalSemaphorePropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_semaphore_capabilities");
    }

    private static void check_KHR_fragment_shading_rate(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_fragment_shading_rate")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            77
        },
            "vkGetPhysicalDeviceFragmentShadingRatesKHR"
        ) || reportMissing("VK", "VK_KHR_fragment_shading_rate");
    }

    private static void check_KHR_get_display_properties2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_get_display_properties2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            78, 79, 80, 81
        },
            "vkGetPhysicalDeviceDisplayProperties2KHR", "vkGetPhysicalDeviceDisplayPlaneProperties2KHR", "vkGetDisplayModeProperties2KHR",
            "vkGetDisplayPlaneCapabilities2KHR"
        ) || reportMissing("VK", "VK_KHR_get_display_properties2");
    }

    private static void check_KHR_get_physical_device_properties2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_get_physical_device_properties2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            82, 83, 84, 85, 86, 87, 88
        },
            "vkGetPhysicalDeviceFeatures2KHR", "vkGetPhysicalDeviceProperties2KHR", "vkGetPhysicalDeviceFormatProperties2KHR",
            "vkGetPhysicalDeviceImageFormatProperties2KHR", "vkGetPhysicalDeviceQueueFamilyProperties2KHR", "vkGetPhysicalDeviceMemoryProperties2KHR",
            "vkGetPhysicalDeviceSparseImageFormatProperties2KHR"
        ) || reportMissing("VK", "VK_KHR_get_physical_device_properties2");
    }

    private static void check_KHR_get_surface_capabilities2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_get_surface_capabilities2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            89, 90
        },
            "vkGetPhysicalDeviceSurfaceCapabilities2KHR", "vkGetPhysicalDeviceSurfaceFormats2KHR"
        ) || reportMissing("VK", "VK_KHR_get_surface_capabilities2");
    }

    private static void check_KHR_performance_query(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_performance_query")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            91, 92
        },
            "vkEnumeratePhysicalDeviceQueueFamilyPerformanceQueryCountersKHR", "vkGetPhysicalDeviceQueueFamilyPerformanceQueryPassesKHR"
        ) || reportMissing("VK", "VK_KHR_performance_query");
    }

    private static void check_KHR_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            93, 94, 95, 96, 97
        },
            "vkDestroySurfaceKHR", "vkGetPhysicalDeviceSurfaceSupportKHR", "vkGetPhysicalDeviceSurfaceCapabilitiesKHR", "vkGetPhysicalDeviceSurfaceFormatsKHR",
            "vkGetPhysicalDeviceSurfacePresentModesKHR"
        ) || reportMissing("VK", "VK_KHR_surface");
    }

    private static void check_KHR_swapchain(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_swapchain")) {
            return;
        }

        var flag0 = ext.contains("Vulkan11") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            flag0 + 65
        },
            "vkGetPhysicalDevicePresentRectanglesKHR"
        ) || reportMissing("VK", "VK_KHR_swapchain");
    }

    private static void check_KHR_video_encode_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_encode_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            98
        },
            "vkGetPhysicalDeviceVideoEncodeQualityLevelPropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_video_encode_queue");
    }

    private static void check_KHR_video_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            99, 100
        },
            "vkGetPhysicalDeviceVideoCapabilitiesKHR", "vkGetPhysicalDeviceVideoFormatPropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_video_queue");
    }

    private static void check_KHR_wayland_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_wayland_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            101, 102
        },
            "vkCreateWaylandSurfaceKHR", "vkGetPhysicalDeviceWaylandPresentationSupportKHR"
        ) || reportMissing("VK", "VK_KHR_wayland_surface");
    }

    private static void check_KHR_win32_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_win32_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            103, 104
        },
            "vkCreateWin32SurfaceKHR", "vkGetPhysicalDeviceWin32PresentationSupportKHR"
        ) || reportMissing("VK", "VK_KHR_win32_surface");
    }

    private static void check_KHR_xcb_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_xcb_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            105, 106
        },
            "vkCreateXcbSurfaceKHR", "vkGetPhysicalDeviceXcbPresentationSupportKHR"
        ) || reportMissing("VK", "VK_KHR_xcb_surface");
    }

    private static void check_KHR_xlib_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_xlib_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            107, 108
        },
            "vkCreateXlibSurfaceKHR", "vkGetPhysicalDeviceXlibPresentationSupportKHR"
        ) || reportMissing("VK", "VK_KHR_xlib_surface");
    }

    private static void check_MVK_macos_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_MVK_macos_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            109
        },
            "vkCreateMacOSSurfaceMVK"
        ) || reportMissing("VK", "VK_MVK_macos_surface");
    }

    private static void check_NV_acquire_winrt_display(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_acquire_winrt_display")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            110, 111
        },
            "vkAcquireWinrtDisplayNV", "vkGetWinrtDisplayNV"
        ) || reportMissing("VK", "VK_NV_acquire_winrt_display");
    }

    private static void check_NV_application_driver_state(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_application_driver_state")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            112, 113
        },
            "vkGetApplicationDriverStateDataNV", "vkRestoreApplicationDriverStateNV"
        ) || reportMissing("VK", "VK_NV_application_driver_state");
    }

    private static void check_NV_cooperative_matrix(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cooperative_matrix")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            114
        },
            "vkGetPhysicalDeviceCooperativeMatrixPropertiesNV"
        ) || reportMissing("VK", "VK_NV_cooperative_matrix");
    }

    private static void check_NV_cooperative_matrix2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cooperative_matrix2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            115
        },
            "vkGetPhysicalDeviceCooperativeMatrixFlexibleDimensionsPropertiesNV"
        ) || reportMissing("VK", "VK_NV_cooperative_matrix2");
    }

    private static void check_NV_cooperative_vector(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cooperative_vector")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            116
        },
            "vkGetPhysicalDeviceCooperativeVectorPropertiesNV"
        ) || reportMissing("VK", "VK_NV_cooperative_vector");
    }

    private static void check_NV_coverage_reduction_mode(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_coverage_reduction_mode")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            117
        },
            "vkGetPhysicalDeviceSupportedFramebufferMixedSamplesCombinationsNV"
        ) || reportMissing("VK", "VK_NV_coverage_reduction_mode");
    }

    private static void check_NV_external_memory_capabilities(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_external_memory_capabilities")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            118
        },
            "vkGetPhysicalDeviceExternalImageFormatPropertiesNV"
        ) || reportMissing("VK", "VK_NV_external_memory_capabilities");
    }

    private static void check_NV_internal_handle(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_internal_handle")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            119
        },
            "vkGetPhysicalDeviceInternalHandleNV"
        ) || reportMissing("VK", "VK_NV_internal_handle");
    }

    private static void check_NV_optical_flow(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_optical_flow")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            120
        },
            "vkGetPhysicalDeviceOpticalFlowImageFormatsNV"
        ) || reportMissing("VK", "VK_NV_optical_flow");
    }

    private static void check_SEC_ubm_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_SEC_ubm_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            121, 122
        },
            "vkCreateUbmSurfaceSEC", "vkGetPhysicalDeviceUbmPresentationSupportSEC"
        ) || reportMissing("VK", "VK_SEC_ubm_surface");
    }

}
