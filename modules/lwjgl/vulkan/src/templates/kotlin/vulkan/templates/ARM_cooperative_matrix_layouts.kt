/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val ARM_cooperative_matrix_layouts = "ARMCooperativeMatrixLayouts".nativeClassVK("ARM_cooperative_matrix_layouts", type = "device", postfix = "ARM") {
    ints(
        "ARM_COOPERATIVE_MATRIX_LAYOUTS_SPEC_VERSION".."1"
    )

    strings(
        "ARM_COOPERATIVE_MATRIX_LAYOUTS_EXTENSION_NAME".."VK_ARM_cooperative_matrix_layouts"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_MATRIX_LAYOUTS_FEATURES_ARM".."1000670000"
    )
}