/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val NV_shader_subgroup_partitioned = "NVShaderSubgroupPartitioned".nativeClassVK("NV_shader_subgroup_partitioned", type = "device", postfix = "NV") {
    ints(
        "NV_SHADER_SUBGROUP_PARTITIONED_SPEC_VERSION".."1"
    )

    strings(
        "NV_SHADER_SUBGROUP_PARTITIONED_EXTENSION_NAME".."VK_NV_shader_subgroup_partitioned"
    )

    VkSubgroupFeatureFlagBits.values(
        "SUBGROUP_FEATURE_PARTITIONED_BIT_NV"..0x00000100
    )
}