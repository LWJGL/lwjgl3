/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */

#define LWJGL_MALLOC_IMPLEMENTATION
#include "lwjgl_malloc.h"

#ifdef __clang__
    #pragma clang diagnostic ignored "-Wnullability-completeness"
#endif

#define VMA_IMPLEMENTATION
#define VMA_STATIC_VULKAN_FUNCTIONS 0
#define VMA_DYNAMIC_VULKAN_FUNCTIONS 0
#define VMA_SYSTEM_ALIGNED_MALLOC(size, alignment) org_lwjgl_aligned_alloc((alignment), (size))
#define VMA_SYSTEM_ALIGNED_FREE(ptr) org_lwjgl_aligned_free(ptr)
#define VMA_VULKAN_VERSION 1004000
#define VMA_DEDICATED_ALLOCATION 1
#define VMA_BIND_MEMORY2 1
#define VMA_GET_PHYSICAL_DEVICE_PROPERTIES2 1
#define VMA_MEMORY_BUDGET 1
#define VMA_BUFFER_DEVICE_ADDRESS 1
#define VMA_MEMORY_PRIORITY 1
#define VMA_KHR_MAINTENANCE4 1
#define VMA_KHR_MAINTENANCE5 1
#define VMA_KHR_EXTENDED_FLAGS 1
#define VMA_EXTERNAL_MEMORY 1
#ifdef LWJGL_WINDOWS
    #define VMA_EXTERNAL_MEMORY_WIN32 1
    #define VK_USE_PLATFORM_WIN32_KHR 1
#endif
#include "vk_mem_alloc.h"
