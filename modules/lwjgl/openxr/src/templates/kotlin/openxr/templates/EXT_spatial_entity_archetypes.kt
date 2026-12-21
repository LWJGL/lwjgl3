/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val EXT_spatial_entity_archetypes = "EXTSpatialEntityArchetypes".nativeClassXR("EXT_spatial_entity_archetypes", type = "instance", postfix = "EXT") {
    ints(
        "EXT_spatial_entity_archetypes_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SPATIAL_ENTITY_ARCHETYPES_EXTENSION_NAME".."XR_EXT_spatial_entity_archetypes"
    )

    XrStructureType.values(
        "TYPE_SPATIAL_FILTER_ARCHETYPE_EXT".."1000842000"
    )

    XrResult(
        "EnumerateSpatialArchetypesEXT",

        XrSpatialSnapshotEXT("snapshot"),
        AutoSize("archetypes")..uint32_t("archetypeCapacityInput"),
        Check(1)..uint32_t.p("archetypeCountOutput"),
        nullable..XrSpatialArchetypeIdEXT.p("archetypes")
    )

    XrResult(
        "EnumerateSpatialArchetypeComponentTypesEXT",

        XrSpatialSnapshotEXT("snapshot"),
        XrSpatialArchetypeIdEXT("archetype"),
        AutoSize("componentTypes")..uint32_t("componentTypeCapacityInput"),
        Check(1)..uint32_t.p("componentTypeCountOutput"),
        nullable..XrSpatialComponentTypeEXT.p("componentTypes")
    )
}