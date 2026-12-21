/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTSpatialEntityArchetypes {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSpatialArchetypesEXT(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMUnsigned int archetypeCapacityInput, @FFMPointer long archetypeCountOutput, @FFMNullable @FFMPointer long archetypes);
        int EnumerateSpatialArchetypeComponentTypesEXT(MemorySegment __functionAddress, @FFMPointer long snapshot, long archetype, @FFMUnsigned int componentTypeCapacityInput, @FFMPointer long componentTypeCountOutput, @FFMNullable @FFMPointer long componentTypes);
    }

    public static final int XR_EXT_spatial_entity_archetypes_SPEC_VERSION = 1;

    public static final String XR_EXT_SPATIAL_ENTITY_ARCHETYPES_EXTENSION_NAME = "XR_EXT_spatial_entity_archetypes";

    public static final int XR_TYPE_SPATIAL_FILTER_ARCHETYPE_EXT = 1000842000;

    protected EXTSpatialEntityArchetypes() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSpatialArchetypesEXT ] ---

    /** {@code XrResult xrEnumerateSpatialArchetypesEXT(XrSpatialSnapshotEXT snapshot, uint32_t archetypeCapacityInput, uint32_t * archetypeCountOutput, XrSpatialArchetypeIdEXT * archetypes)} */
    public static int nxrEnumerateSpatialArchetypesEXT(XrSpatialSnapshotEXT snapshot, int archetypeCapacityInput, long archetypeCountOutput, long archetypes) {
        var __functionAddress = snapshot.capabilities().xrEnumerateSpatialArchetypesEXT;
        return $.EnumerateSpatialArchetypesEXT(__functionAddress, snapshot.address(), archetypeCapacityInput, archetypeCountOutput, archetypes);
    }

    /** {@code XrResult xrEnumerateSpatialArchetypesEXT(XrSpatialSnapshotEXT snapshot, uint32_t archetypeCapacityInput, uint32_t * archetypeCountOutput, XrSpatialArchetypeIdEXT * archetypes)} */
    public static @NativeType("XrResult") int xrEnumerateSpatialArchetypesEXT(XrSpatialSnapshotEXT snapshot, @NativeType("uint32_t *") IntBuffer archetypeCountOutput, @Nullable @NativeType("XrSpatialArchetypeIdEXT *") LongBuffer archetypes) {
        if (CHECKS) {
            check(archetypeCountOutput, 1);
        }
        return nxrEnumerateSpatialArchetypesEXT(snapshot, remainingSafe(archetypes), memAddress(archetypeCountOutput), memAddressSafe(archetypes));
    }

    // --- [ xrEnumerateSpatialArchetypeComponentTypesEXT ] ---

    /** {@code XrResult xrEnumerateSpatialArchetypeComponentTypesEXT(XrSpatialSnapshotEXT snapshot, XrSpatialArchetypeIdEXT archetype, uint32_t componentTypeCapacityInput, uint32_t * componentTypeCountOutput, XrSpatialComponentTypeEXT * componentTypes)} */
    public static int nxrEnumerateSpatialArchetypeComponentTypesEXT(XrSpatialSnapshotEXT snapshot, long archetype, int componentTypeCapacityInput, long componentTypeCountOutput, long componentTypes) {
        var __functionAddress = snapshot.capabilities().xrEnumerateSpatialArchetypeComponentTypesEXT;
        return $.EnumerateSpatialArchetypeComponentTypesEXT(__functionAddress, snapshot.address(), archetype, componentTypeCapacityInput, componentTypeCountOutput, componentTypes);
    }

    /** {@code XrResult xrEnumerateSpatialArchetypeComponentTypesEXT(XrSpatialSnapshotEXT snapshot, XrSpatialArchetypeIdEXT archetype, uint32_t componentTypeCapacityInput, uint32_t * componentTypeCountOutput, XrSpatialComponentTypeEXT * componentTypes)} */
    public static @NativeType("XrResult") int xrEnumerateSpatialArchetypeComponentTypesEXT(XrSpatialSnapshotEXT snapshot, @NativeType("XrSpatialArchetypeIdEXT") long archetype, @NativeType("uint32_t *") IntBuffer componentTypeCountOutput, @Nullable @NativeType("XrSpatialComponentTypeEXT *") IntBuffer componentTypes) {
        if (CHECKS) {
            check(componentTypeCountOutput, 1);
        }
        return nxrEnumerateSpatialArchetypeComponentTypesEXT(snapshot, archetype, remainingSafe(componentTypes), memAddress(componentTypeCountOutput), memAddressSafe(componentTypes));
    }

}