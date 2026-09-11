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

public class EXTDebugUtils {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SetDebugUtilsObjectNameEXT(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long nameInfo);
        int CreateDebugUtilsMessengerEXT(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long createInfo, @FFMPointer long messenger);
        int DestroyDebugUtilsMessengerEXT(MemorySegment __functionAddress, @FFMPointer long messenger);
        int SubmitDebugUtilsMessageEXT(MemorySegment __functionAddress, @FFMPointer long instance, long messageSeverity, long messageTypes, @FFMPointer long callbackData);
        int SessionBeginDebugUtilsLabelRegionEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long labelInfo);
        int SessionEndDebugUtilsLabelRegionEXT(MemorySegment __functionAddress, @FFMPointer long session);
        int SessionInsertDebugUtilsLabelEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long labelInfo);
    }

    public static final int XR_EXT_debug_utils_SPEC_VERSION = 5;

    public static final String XR_EXT_DEBUG_UTILS_EXTENSION_NAME = "XR_EXT_debug_utils";

    public static final int
        XR_TYPE_DEBUG_UTILS_OBJECT_NAME_INFO_EXT        = 1000019000,
        XR_TYPE_DEBUG_UTILS_MESSENGER_CALLBACK_DATA_EXT = 1000019001,
        XR_TYPE_DEBUG_UTILS_MESSENGER_CREATE_INFO_EXT   = 1000019002,
        XR_TYPE_DEBUG_UTILS_LABEL_EXT                   = 1000019003;

    public static final int XR_OBJECT_TYPE_DEBUG_UTILS_MESSENGER_EXT = 1000019000;

    public static final long
        XR_DEBUG_UTILS_MESSAGE_SEVERITY_VERBOSE_BIT_EXT = 0x1L,
        XR_DEBUG_UTILS_MESSAGE_SEVERITY_INFO_BIT_EXT    = 0x10L,
        XR_DEBUG_UTILS_MESSAGE_SEVERITY_WARNING_BIT_EXT = 0x100L,
        XR_DEBUG_UTILS_MESSAGE_SEVERITY_ERROR_BIT_EXT   = 0x1000L;

    public static final long
        XR_DEBUG_UTILS_MESSAGE_TYPE_GENERAL_BIT_EXT     = 0x1L,
        XR_DEBUG_UTILS_MESSAGE_TYPE_VALIDATION_BIT_EXT  = 0x2L,
        XR_DEBUG_UTILS_MESSAGE_TYPE_PERFORMANCE_BIT_EXT = 0x4L,
        XR_DEBUG_UTILS_MESSAGE_TYPE_CONFORMANCE_BIT_EXT = 0x8L;

    protected EXTDebugUtils() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetDebugUtilsObjectNameEXT ] ---

    /** {@code XrResult xrSetDebugUtilsObjectNameEXT(XrInstance instance, XrDebugUtilsObjectNameInfoEXT const * nameInfo)} */
    public static int nxrSetDebugUtilsObjectNameEXT(XrInstance instance, long nameInfo) {
        var __functionAddress = instance.capabilities().xrSetDebugUtilsObjectNameEXT;
        return $.SetDebugUtilsObjectNameEXT(__functionAddress, instance.address(), nameInfo);
    }

    /** {@code XrResult xrSetDebugUtilsObjectNameEXT(XrInstance instance, XrDebugUtilsObjectNameInfoEXT const * nameInfo)} */
    public static @NativeType("XrResult") int xrSetDebugUtilsObjectNameEXT(XrInstance instance, @NativeType("XrDebugUtilsObjectNameInfoEXT const *") XrDebugUtilsObjectNameInfoEXT nameInfo) {
        return nxrSetDebugUtilsObjectNameEXT(instance, nameInfo.address());
    }

    // --- [ xrCreateDebugUtilsMessengerEXT ] ---

    /** {@code XrResult xrCreateDebugUtilsMessengerEXT(XrInstance instance, XrDebugUtilsMessengerCreateInfoEXT const * createInfo, XrDebugUtilsMessengerEXT * messenger)} */
    public static int nxrCreateDebugUtilsMessengerEXT(XrInstance instance, long createInfo, long messenger) {
        var __functionAddress = instance.capabilities().xrCreateDebugUtilsMessengerEXT;
        if (CHECKS) {
            XrDebugUtilsMessengerCreateInfoEXT.validate(createInfo);
        }
        return $.CreateDebugUtilsMessengerEXT(__functionAddress, instance.address(), createInfo, messenger);
    }

    /** {@code XrResult xrCreateDebugUtilsMessengerEXT(XrInstance instance, XrDebugUtilsMessengerCreateInfoEXT const * createInfo, XrDebugUtilsMessengerEXT * messenger)} */
    public static @NativeType("XrResult") int xrCreateDebugUtilsMessengerEXT(XrInstance instance, @NativeType("XrDebugUtilsMessengerCreateInfoEXT const *") XrDebugUtilsMessengerCreateInfoEXT createInfo, @NativeType("XrDebugUtilsMessengerEXT *") PointerBuffer messenger) {
        if (CHECKS) {
            check(messenger, 1);
        }
        return nxrCreateDebugUtilsMessengerEXT(instance, createInfo.address(), memAddress(messenger));
    }

    // --- [ xrDestroyDebugUtilsMessengerEXT ] ---

    /** {@code XrResult xrDestroyDebugUtilsMessengerEXT(XrDebugUtilsMessengerEXT messenger)} */
    public static @NativeType("XrResult") int xrDestroyDebugUtilsMessengerEXT(XrDebugUtilsMessengerEXT messenger) {
        var __functionAddress = messenger.capabilities().xrDestroyDebugUtilsMessengerEXT;
        return $.DestroyDebugUtilsMessengerEXT(__functionAddress, messenger.address());
    }

    // --- [ xrSubmitDebugUtilsMessageEXT ] ---

    /** {@code XrResult xrSubmitDebugUtilsMessageEXT(XrInstance instance, XrDebugUtilsMessageSeverityFlagsEXT messageSeverity, XrDebugUtilsMessageTypeFlagsEXT messageTypes, XrDebugUtilsMessengerCallbackDataEXT const * callbackData)} */
    public static int nxrSubmitDebugUtilsMessageEXT(XrInstance instance, long messageSeverity, long messageTypes, long callbackData) {
        var __functionAddress = instance.capabilities().xrSubmitDebugUtilsMessageEXT;
        if (CHECKS) {
            XrDebugUtilsMessengerCallbackDataEXT.validate(callbackData);
        }
        return $.SubmitDebugUtilsMessageEXT(__functionAddress, instance.address(), messageSeverity, messageTypes, callbackData);
    }

    /** {@code XrResult xrSubmitDebugUtilsMessageEXT(XrInstance instance, XrDebugUtilsMessageSeverityFlagsEXT messageSeverity, XrDebugUtilsMessageTypeFlagsEXT messageTypes, XrDebugUtilsMessengerCallbackDataEXT const * callbackData)} */
    public static @NativeType("XrResult") int xrSubmitDebugUtilsMessageEXT(XrInstance instance, @NativeType("XrDebugUtilsMessageSeverityFlagsEXT") long messageSeverity, @NativeType("XrDebugUtilsMessageTypeFlagsEXT") long messageTypes, @NativeType("XrDebugUtilsMessengerCallbackDataEXT const *") XrDebugUtilsMessengerCallbackDataEXT callbackData) {
        return nxrSubmitDebugUtilsMessageEXT(instance, messageSeverity, messageTypes, callbackData.address());
    }

    // --- [ xrSessionBeginDebugUtilsLabelRegionEXT ] ---

    /** {@code XrResult xrSessionBeginDebugUtilsLabelRegionEXT(XrSession session, XrDebugUtilsLabelEXT const * labelInfo)} */
    public static int nxrSessionBeginDebugUtilsLabelRegionEXT(XrSession session, long labelInfo) {
        var __functionAddress = session.capabilities().xrSessionBeginDebugUtilsLabelRegionEXT;
        if (CHECKS) {
            XrDebugUtilsLabelEXT.validate(labelInfo);
        }
        return $.SessionBeginDebugUtilsLabelRegionEXT(__functionAddress, session.address(), labelInfo);
    }

    /** {@code XrResult xrSessionBeginDebugUtilsLabelRegionEXT(XrSession session, XrDebugUtilsLabelEXT const * labelInfo)} */
    public static @NativeType("XrResult") int xrSessionBeginDebugUtilsLabelRegionEXT(XrSession session, @NativeType("XrDebugUtilsLabelEXT const *") XrDebugUtilsLabelEXT labelInfo) {
        return nxrSessionBeginDebugUtilsLabelRegionEXT(session, labelInfo.address());
    }

    // --- [ xrSessionEndDebugUtilsLabelRegionEXT ] ---

    /** {@code XrResult xrSessionEndDebugUtilsLabelRegionEXT(XrSession session)} */
    public static @NativeType("XrResult") int xrSessionEndDebugUtilsLabelRegionEXT(XrSession session) {
        var __functionAddress = session.capabilities().xrSessionEndDebugUtilsLabelRegionEXT;
        return $.SessionEndDebugUtilsLabelRegionEXT(__functionAddress, session.address());
    }

    // --- [ xrSessionInsertDebugUtilsLabelEXT ] ---

    /** {@code XrResult xrSessionInsertDebugUtilsLabelEXT(XrSession session, XrDebugUtilsLabelEXT const * labelInfo)} */
    public static int nxrSessionInsertDebugUtilsLabelEXT(XrSession session, long labelInfo) {
        var __functionAddress = session.capabilities().xrSessionInsertDebugUtilsLabelEXT;
        if (CHECKS) {
            XrDebugUtilsLabelEXT.validate(labelInfo);
        }
        return $.SessionInsertDebugUtilsLabelEXT(__functionAddress, session.address(), labelInfo);
    }

    /** {@code XrResult xrSessionInsertDebugUtilsLabelEXT(XrSession session, XrDebugUtilsLabelEXT const * labelInfo)} */
    public static @NativeType("XrResult") int xrSessionInsertDebugUtilsLabelEXT(XrSession session, @NativeType("XrDebugUtilsLabelEXT const *") XrDebugUtilsLabelEXT labelInfo) {
        return nxrSessionInsertDebugUtilsLabelEXT(session, labelInfo.address());
    }

}