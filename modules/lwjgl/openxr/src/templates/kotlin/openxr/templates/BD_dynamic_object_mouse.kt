/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val BD_dynamic_object_mouse = "BDDynamicObjectMouse".nativeClassXR("BD_dynamic_object_mouse", type = "instance", postfix = "BD") {
    ints(
        "BD_dynamic_object_mouse_SPEC_VERSION".."1"
    )

    strings(
        "BD_DYNAMIC_OBJECT_MOUSE_EXTENSION_NAME".."XR_BD_dynamic_object_mouse"
    )

    XrStructureType.values(
        "TYPE_SYSTEM_DYNAMIC_OBJECT_MOUSE_PROPERTIES_BD".."1000748000"
    )

    XrDynamicObjectTypeBD.values(
        "DYNAMIC_OBJECT_TYPE_MOUSE_BD".."1000748000"
    )
}