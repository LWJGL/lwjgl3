/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package remotery.templates

import org.lwjgl.generator.*
import remotery.*

val RemoteryVulkan = "RemoteryVulkan".nativeClass(Module.REMOTERY, prefix = "RMT_", binding = REMOTERY_BINDING_DELEGATE) {
    NativeName("_rmt_BindVulkan")..rmtError(
        "BindVulkan",

        "VkInstance".handle("instance"),
        "VkPhysicalDevice".handle("physical_device"),
        "VkDevice".handle("device"),
        "VkQueue".handle("queue"),
        rmtVulkanFunctions.const.p("funcs"),
        Check(1)..rmtVulkanBind.p.p("out_bind")
    )

    NativeName("_rmt_UnbindVulkan")..void(
        "UnbindVulkan",

        rmtVulkanBind.p("bind")
    )

    NativeName("_rmt_BeginVulkanSample")..void(
        "BeginVulkanSample",

        rmtVulkanBind.p("bind"),
        "VkCommandBuffer".handle("command_buffer"),
        rmtPStr("name"),
        Check(1)..nullable..rmtU32.p("hash_cache")
    )

    NativeName("_rmt_EndVulkanSample")..void("EndVulkanSample")
}