/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val BD_dynamic_object_keyboard = "BDDynamicObjectKeyboard".nativeClassXR("BD_dynamic_object_keyboard", type = "instance", postfix = "BD") {
    ints(
        "BD_dynamic_object_keyboard_SPEC_VERSION".."1"
    )

    strings(
        "BD_DYNAMIC_OBJECT_KEYBOARD_EXTENSION_NAME".."XR_BD_dynamic_object_keyboard"
    )

    XrStructureType.values(
        "TYPE_SYSTEM_DYNAMIC_OBJECT_KEYBOARD_PROPERTIES_BD".."1000747000"
    )

    XrDynamicObjectTypeBD.values(
        "DYNAMIC_OBJECT_TYPE_KEYBOARD_BD".."1000747000"
    )
}