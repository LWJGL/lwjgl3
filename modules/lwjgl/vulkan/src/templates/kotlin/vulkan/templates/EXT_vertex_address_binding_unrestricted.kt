/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_vertex_address_binding_unrestricted = "EXTVertexAddressBindingUnrestricted".nativeClassVK("EXT_vertex_address_binding_unrestricted", type = "device", postfix = "EXT") {
    ints(
        "EXT_VERTEX_ADDRESS_BINDING_UNRESTRICTED_SPEC_VERSION".."1"
    )

    strings(
        "EXT_VERTEX_ADDRESS_BINDING_UNRESTRICTED_EXTENSION_NAME".."VK_EXT_vertex_address_binding_unrestricted"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_VERTEX_ADDRESS_BINDING_UNRESTRICTED_FEATURES_EXT".."1000679000"
    )
}