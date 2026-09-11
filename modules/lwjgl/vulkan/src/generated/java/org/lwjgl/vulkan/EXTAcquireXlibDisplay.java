/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTAcquireXlibDisplay {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int AcquireXlibDisplayEXT(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long dpy, long display);
        int GetRandROutputDisplayEXT(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long dpy, @FFMCLong @FFMUnsigned long rrOutput, @FFMPointer long pDisplay);
    }

    public static final int VK_EXT_ACQUIRE_XLIB_DISPLAY_SPEC_VERSION = 1;

    public static final String VK_EXT_ACQUIRE_XLIB_DISPLAY_EXTENSION_NAME = "VK_EXT_acquire_xlib_display";

    protected EXTAcquireXlibDisplay() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkAcquireXlibDisplayEXT ] ---

    /** {@code VkResult vkAcquireXlibDisplayEXT(VkPhysicalDevice physicalDevice, Display * dpy, VkDisplayKHR display)} */
    public static @NativeType("VkResult") int vkAcquireXlibDisplayEXT(VkPhysicalDevice physicalDevice, @NativeType("Display *") long dpy, @NativeType("VkDisplayKHR") long display) {
        var __functionAddress = physicalDevice.capabilities().vkAcquireXlibDisplayEXT;
        return $.AcquireXlibDisplayEXT(__functionAddress, physicalDevice.address(), dpy, display);
    }

    // --- [ vkGetRandROutputDisplayEXT ] ---

    /** {@code VkResult vkGetRandROutputDisplayEXT(VkPhysicalDevice physicalDevice, Display * dpy, RROutput rrOutput, VkDisplayKHR * pDisplay)} */
    public static int nvkGetRandROutputDisplayEXT(VkPhysicalDevice physicalDevice, long dpy, long rrOutput, long pDisplay) {
        var __functionAddress = physicalDevice.capabilities().vkGetRandROutputDisplayEXT;
        return $.GetRandROutputDisplayEXT(__functionAddress, physicalDevice.address(), dpy, rrOutput, pDisplay);
    }

    /** {@code VkResult vkGetRandROutputDisplayEXT(VkPhysicalDevice physicalDevice, Display * dpy, RROutput rrOutput, VkDisplayKHR * pDisplay)} */
    public static @NativeType("VkResult") int vkGetRandROutputDisplayEXT(VkPhysicalDevice physicalDevice, @NativeType("Display *") long dpy, @NativeType("RROutput") long rrOutput, @NativeType("VkDisplayKHR *") LongBuffer pDisplay) {
        if (CHECKS) {
            check(pDisplay, 1);
        }
        return nvkGetRandROutputDisplayEXT(physicalDevice, dpy, rrOutput, memAddress(pDisplay));
    }

}