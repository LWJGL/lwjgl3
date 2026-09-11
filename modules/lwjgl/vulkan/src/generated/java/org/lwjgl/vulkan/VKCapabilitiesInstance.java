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

        var caps = new MemorySegment[119];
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
        check_NV_cooperative_matrix(provider, caps, deviceExt);
        check_NV_cooperative_matrix2(provider, caps, deviceExt);
        check_NV_cooperative_vector(provider, caps, deviceExt);
        check_NV_coverage_reduction_mode(provider, caps, deviceExt);
        check_NV_external_memory_capabilities(provider, caps, ext);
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
        vkCreateDebugReportCallbackEXT = caps[37];
        vkDestroyDebugReportCallbackEXT = caps[38];
        vkDebugReportMessageEXT = caps[39];
        vkSetDebugUtilsObjectNameEXT = caps[40];
        vkSetDebugUtilsObjectTagEXT = caps[41];
        vkQueueBeginDebugUtilsLabelEXT = caps[42];
        vkQueueEndDebugUtilsLabelEXT = caps[43];
        vkQueueInsertDebugUtilsLabelEXT = caps[44];
        vkCmdBeginDebugUtilsLabelEXT = caps[45];
        vkCmdEndDebugUtilsLabelEXT = caps[46];
        vkCmdInsertDebugUtilsLabelEXT = caps[47];
        vkCreateDebugUtilsMessengerEXT = caps[48];
        vkDestroyDebugUtilsMessengerEXT = caps[49];
        vkSubmitDebugUtilsMessageEXT = caps[50];
        vkGetPhysicalDeviceDescriptorSizeEXT = caps[51];
        vkReleaseDisplayEXT = caps[52];
        vkCreateDirectFBSurfaceEXT = caps[53];
        vkGetPhysicalDeviceDirectFBPresentationSupportEXT = caps[54];
        vkGetPhysicalDeviceSurfaceCapabilities2EXT = caps[55];
        vkGetPhysicalDeviceSurfacePresentModes2EXT = caps[56];
        vkCreateHeadlessSurfaceEXT = caps[57];
        vkCreateMetalSurfaceEXT = caps[58];
        vkGetPhysicalDeviceMultisamplePropertiesEXT = caps[59];
        vkGetPhysicalDeviceToolPropertiesEXT = caps[60];
        vkCreateAndroidSurfaceKHR = caps[61];
        vkGetPhysicalDeviceCalibrateableTimeDomainsKHR = caps[62];
        vkGetPhysicalDeviceCooperativeMatrixPropertiesKHR = caps[63];
        vkGetPhysicalDevicePresentRectanglesKHR = caps[64];
        vkEnumeratePhysicalDeviceGroupsKHR = caps[65];
        vkGetPhysicalDeviceDisplayPropertiesKHR = caps[66];
        vkGetPhysicalDeviceDisplayPlanePropertiesKHR = caps[67];
        vkGetDisplayPlaneSupportedDisplaysKHR = caps[68];
        vkGetDisplayModePropertiesKHR = caps[69];
        vkCreateDisplayModeKHR = caps[70];
        vkGetDisplayPlaneCapabilitiesKHR = caps[71];
        vkCreateDisplayPlaneSurfaceKHR = caps[72];
        vkGetPhysicalDeviceExternalFencePropertiesKHR = caps[73];
        vkGetPhysicalDeviceExternalBufferPropertiesKHR = caps[74];
        vkGetPhysicalDeviceExternalSemaphorePropertiesKHR = caps[75];
        vkGetPhysicalDeviceFragmentShadingRatesKHR = caps[76];
        vkGetPhysicalDeviceDisplayProperties2KHR = caps[77];
        vkGetPhysicalDeviceDisplayPlaneProperties2KHR = caps[78];
        vkGetDisplayModeProperties2KHR = caps[79];
        vkGetDisplayPlaneCapabilities2KHR = caps[80];
        vkGetPhysicalDeviceFeatures2KHR = caps[81];
        vkGetPhysicalDeviceProperties2KHR = caps[82];
        vkGetPhysicalDeviceFormatProperties2KHR = caps[83];
        vkGetPhysicalDeviceImageFormatProperties2KHR = caps[84];
        vkGetPhysicalDeviceQueueFamilyProperties2KHR = caps[85];
        vkGetPhysicalDeviceMemoryProperties2KHR = caps[86];
        vkGetPhysicalDeviceSparseImageFormatProperties2KHR = caps[87];
        vkGetPhysicalDeviceSurfaceCapabilities2KHR = caps[88];
        vkGetPhysicalDeviceSurfaceFormats2KHR = caps[89];
        vkEnumeratePhysicalDeviceQueueFamilyPerformanceQueryCountersKHR = caps[90];
        vkGetPhysicalDeviceQueueFamilyPerformanceQueryPassesKHR = caps[91];
        vkDestroySurfaceKHR = caps[92];
        vkGetPhysicalDeviceSurfaceSupportKHR = caps[93];
        vkGetPhysicalDeviceSurfaceCapabilitiesKHR = caps[94];
        vkGetPhysicalDeviceSurfaceFormatsKHR = caps[95];
        vkGetPhysicalDeviceSurfacePresentModesKHR = caps[96];
        vkGetPhysicalDeviceVideoEncodeQualityLevelPropertiesKHR = caps[97];
        vkGetPhysicalDeviceVideoCapabilitiesKHR = caps[98];
        vkGetPhysicalDeviceVideoFormatPropertiesKHR = caps[99];
        vkCreateWaylandSurfaceKHR = caps[100];
        vkGetPhysicalDeviceWaylandPresentationSupportKHR = caps[101];
        vkCreateWin32SurfaceKHR = caps[102];
        vkGetPhysicalDeviceWin32PresentationSupportKHR = caps[103];
        vkCreateXcbSurfaceKHR = caps[104];
        vkGetPhysicalDeviceXcbPresentationSupportKHR = caps[105];
        vkCreateXlibSurfaceKHR = caps[106];
        vkGetPhysicalDeviceXlibPresentationSupportKHR = caps[107];
        vkCreateMacOSSurfaceMVK = caps[108];
        vkAcquireWinrtDisplayNV = caps[109];
        vkGetWinrtDisplayNV = caps[110];
        vkGetPhysicalDeviceCooperativeMatrixPropertiesNV = caps[111];
        vkGetPhysicalDeviceCooperativeMatrixFlexibleDimensionsPropertiesNV = caps[112];
        vkGetPhysicalDeviceCooperativeVectorPropertiesNV = caps[113];
        vkGetPhysicalDeviceSupportedFramebufferMixedSamplesCombinationsNV = caps[114];
        vkGetPhysicalDeviceExternalImageFormatPropertiesNV = caps[115];
        vkGetPhysicalDeviceOpticalFlowImageFormatsNV = caps[116];
        vkCreateUbmSurfaceSEC = caps[117];
        vkGetPhysicalDeviceUbmPresentationSupportSEC = caps[118];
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

    private static void check_EXT_debug_report(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_debug_report")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            37, 38, 39
        },
            "vkCreateDebugReportCallbackEXT", "vkDestroyDebugReportCallbackEXT", "vkDebugReportMessageEXT"
        ) || reportMissing("VK", "VK_EXT_debug_report");
    }

    private static void check_EXT_debug_utils(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_debug_utils")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50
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
            51
        },
            "vkGetPhysicalDeviceDescriptorSizeEXT"
        ) || reportMissing("VK", "VK_EXT_descriptor_heap");
    }

    private static void check_EXT_direct_mode_display(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_direct_mode_display")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            52
        },
            "vkReleaseDisplayEXT"
        ) || reportMissing("VK", "VK_EXT_direct_mode_display");
    }

    private static void check_EXT_directfb_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_directfb_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            53, 54
        },
            "vkCreateDirectFBSurfaceEXT", "vkGetPhysicalDeviceDirectFBPresentationSupportEXT"
        ) || reportMissing("VK", "VK_EXT_directfb_surface");
    }

    private static void check_EXT_display_surface_counter(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_display_surface_counter")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            55
        },
            "vkGetPhysicalDeviceSurfaceCapabilities2EXT"
        ) || reportMissing("VK", "VK_EXT_display_surface_counter");
    }

    private static void check_EXT_full_screen_exclusive(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_full_screen_exclusive")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            56
        },
            "vkGetPhysicalDeviceSurfacePresentModes2EXT"
        ) || reportMissing("VK", "VK_EXT_full_screen_exclusive");
    }

    private static void check_EXT_headless_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_headless_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            57
        },
            "vkCreateHeadlessSurfaceEXT"
        ) || reportMissing("VK", "VK_EXT_headless_surface");
    }

    private static void check_EXT_metal_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_metal_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            58
        },
            "vkCreateMetalSurfaceEXT"
        ) || reportMissing("VK", "VK_EXT_metal_surface");
    }

    private static void check_EXT_sample_locations(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_sample_locations")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            59
        },
            "vkGetPhysicalDeviceMultisamplePropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_sample_locations");
    }

    private static void check_EXT_tooling_info(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_tooling_info")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            60
        },
            "vkGetPhysicalDeviceToolPropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_tooling_info");
    }

    private static void check_KHR_android_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_android_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            61
        },
            "vkCreateAndroidSurfaceKHR"
        ) || reportMissing("VK", "VK_KHR_android_surface");
    }

    private static void check_KHR_calibrated_timestamps(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_calibrated_timestamps")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            62
        },
            "vkGetPhysicalDeviceCalibrateableTimeDomainsKHR"
        ) || reportMissing("VK", "VK_KHR_calibrated_timestamps");
    }

    private static void check_KHR_cooperative_matrix(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_cooperative_matrix")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            63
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
            flag0 + 64
        },
            "vkGetPhysicalDevicePresentRectanglesKHR"
        ) || reportMissing("VK", "VK_KHR_device_group");
    }

    private static void check_KHR_device_group_creation(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_device_group_creation")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            65
        },
            "vkEnumeratePhysicalDeviceGroupsKHR"
        ) || reportMissing("VK", "VK_KHR_device_group_creation");
    }

    private static void check_KHR_display(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_display")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            66, 67, 68, 69, 70, 71, 72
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
            73
        },
            "vkGetPhysicalDeviceExternalFencePropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_fence_capabilities");
    }

    private static void check_KHR_external_memory_capabilities(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_memory_capabilities")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            74
        },
            "vkGetPhysicalDeviceExternalBufferPropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_memory_capabilities");
    }

    private static void check_KHR_external_semaphore_capabilities(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_semaphore_capabilities")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            75
        },
            "vkGetPhysicalDeviceExternalSemaphorePropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_semaphore_capabilities");
    }

    private static void check_KHR_fragment_shading_rate(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_fragment_shading_rate")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            76
        },
            "vkGetPhysicalDeviceFragmentShadingRatesKHR"
        ) || reportMissing("VK", "VK_KHR_fragment_shading_rate");
    }

    private static void check_KHR_get_display_properties2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_get_display_properties2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            77, 78, 79, 80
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
            81, 82, 83, 84, 85, 86, 87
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
            88, 89
        },
            "vkGetPhysicalDeviceSurfaceCapabilities2KHR", "vkGetPhysicalDeviceSurfaceFormats2KHR"
        ) || reportMissing("VK", "VK_KHR_get_surface_capabilities2");
    }

    private static void check_KHR_performance_query(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_performance_query")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            90, 91
        },
            "vkEnumeratePhysicalDeviceQueueFamilyPerformanceQueryCountersKHR", "vkGetPhysicalDeviceQueueFamilyPerformanceQueryPassesKHR"
        ) || reportMissing("VK", "VK_KHR_performance_query");
    }

    private static void check_KHR_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            92, 93, 94, 95, 96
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
            flag0 + 64
        },
            "vkGetPhysicalDevicePresentRectanglesKHR"
        ) || reportMissing("VK", "VK_KHR_swapchain");
    }

    private static void check_KHR_video_encode_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_encode_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            97
        },
            "vkGetPhysicalDeviceVideoEncodeQualityLevelPropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_video_encode_queue");
    }

    private static void check_KHR_video_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            98, 99
        },
            "vkGetPhysicalDeviceVideoCapabilitiesKHR", "vkGetPhysicalDeviceVideoFormatPropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_video_queue");
    }

    private static void check_KHR_wayland_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_wayland_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            100, 101
        },
            "vkCreateWaylandSurfaceKHR", "vkGetPhysicalDeviceWaylandPresentationSupportKHR"
        ) || reportMissing("VK", "VK_KHR_wayland_surface");
    }

    private static void check_KHR_win32_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_win32_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            102, 103
        },
            "vkCreateWin32SurfaceKHR", "vkGetPhysicalDeviceWin32PresentationSupportKHR"
        ) || reportMissing("VK", "VK_KHR_win32_surface");
    }

    private static void check_KHR_xcb_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_xcb_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            104, 105
        },
            "vkCreateXcbSurfaceKHR", "vkGetPhysicalDeviceXcbPresentationSupportKHR"
        ) || reportMissing("VK", "VK_KHR_xcb_surface");
    }

    private static void check_KHR_xlib_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_xlib_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            106, 107
        },
            "vkCreateXlibSurfaceKHR", "vkGetPhysicalDeviceXlibPresentationSupportKHR"
        ) || reportMissing("VK", "VK_KHR_xlib_surface");
    }

    private static void check_MVK_macos_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_MVK_macos_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            108
        },
            "vkCreateMacOSSurfaceMVK"
        ) || reportMissing("VK", "VK_MVK_macos_surface");
    }

    private static void check_NV_acquire_winrt_display(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_acquire_winrt_display")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            109, 110
        },
            "vkAcquireWinrtDisplayNV", "vkGetWinrtDisplayNV"
        ) || reportMissing("VK", "VK_NV_acquire_winrt_display");
    }

    private static void check_NV_cooperative_matrix(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cooperative_matrix")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            111
        },
            "vkGetPhysicalDeviceCooperativeMatrixPropertiesNV"
        ) || reportMissing("VK", "VK_NV_cooperative_matrix");
    }

    private static void check_NV_cooperative_matrix2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cooperative_matrix2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            112
        },
            "vkGetPhysicalDeviceCooperativeMatrixFlexibleDimensionsPropertiesNV"
        ) || reportMissing("VK", "VK_NV_cooperative_matrix2");
    }

    private static void check_NV_cooperative_vector(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cooperative_vector")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            113
        },
            "vkGetPhysicalDeviceCooperativeVectorPropertiesNV"
        ) || reportMissing("VK", "VK_NV_cooperative_vector");
    }

    private static void check_NV_coverage_reduction_mode(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_coverage_reduction_mode")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            114
        },
            "vkGetPhysicalDeviceSupportedFramebufferMixedSamplesCombinationsNV"
        ) || reportMissing("VK", "VK_NV_coverage_reduction_mode");
    }

    private static void check_NV_external_memory_capabilities(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_external_memory_capabilities")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            115
        },
            "vkGetPhysicalDeviceExternalImageFormatPropertiesNV"
        ) || reportMissing("VK", "VK_NV_external_memory_capabilities");
    }

    private static void check_NV_optical_flow(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_optical_flow")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            116
        },
            "vkGetPhysicalDeviceOpticalFlowImageFormatsNV"
        ) || reportMissing("VK", "VK_NV_optical_flow");
    }

    private static void check_SEC_ubm_surface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_SEC_ubm_surface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            117, 118
        },
            "vkCreateUbmSurfaceSEC", "vkGetPhysicalDeviceUbmPresentationSupportSEC"
        ) || reportMissing("VK", "VK_SEC_ubm_surface");
    }

}
