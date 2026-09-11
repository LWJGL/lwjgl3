/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class QCOMQueuePerfHint {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int QueueSetPerfHintQCOM(MemorySegment __functionAddress, @FFMPointer long queue, @FFMPointer long pPerfHintInfo);
    }

    public static final int VK_QCOM_QUEUE_PERF_HINT_SPEC_VERSION = 1;

    public static final String VK_QCOM_QUEUE_PERF_HINT_EXTENSION_NAME = "VK_QCOM_queue_perf_hint";

    public static final int
        VK_STRUCTURE_TYPE_PERF_HINT_INFO_QCOM                             = 1000302000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_QUEUE_PERF_HINT_FEATURES_QCOM   = 1000302001,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_QUEUE_PERF_HINT_PROPERTIES_QCOM = 1000302002;

    public static final int
        VK_PERF_HINT_TYPE_DEFAULT_QCOM          = 0,
        VK_PERF_HINT_TYPE_FREQUENCY_MIN_QCOM    = 1,
        VK_PERF_HINT_TYPE_FREQUENCY_MAX_QCOM    = 2,
        VK_PERF_HINT_TYPE_FREQUENCY_SCALED_QCOM = 3;

    protected QCOMQueuePerfHint() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkQueueSetPerfHintQCOM ] ---

    /** {@code VkResult vkQueueSetPerfHintQCOM(VkQueue queue, VkPerfHintInfoQCOM const * pPerfHintInfo)} */
    public static int nvkQueueSetPerfHintQCOM(VkQueue queue, long pPerfHintInfo) {
        var __functionAddress = queue.capabilities().vkQueueSetPerfHintQCOM;
        return $.QueueSetPerfHintQCOM(__functionAddress, queue.address(), pPerfHintInfo);
    }

    /** {@code VkResult vkQueueSetPerfHintQCOM(VkQueue queue, VkPerfHintInfoQCOM const * pPerfHintInfo)} */
    public static @NativeType("VkResult") int vkQueueSetPerfHintQCOM(VkQueue queue, @NativeType("VkPerfHintInfoQCOM const *") VkPerfHintInfoQCOM pPerfHintInfo) {
        return nvkQueueSetPerfHintQCOM(queue, pPerfHintInfo.address());
    }

}