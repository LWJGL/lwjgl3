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

public class ANDROIDSpatialEntityBoundAnchor {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSpatialAnchorAttachableComponentsANDROID(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int attachableComponentCapacityInput, @FFMPointer long attachableComponentCountOutput, @FFMNullable @FFMPointer long attachableComponents);
    }

    public static final int XR_ANDROID_spatial_entity_bound_anchor_SPEC_VERSION = 2;

    public static final String XR_ANDROID_SPATIAL_ENTITY_BOUND_ANCHOR_EXTENSION_NAME = "XR_ANDROID_spatial_entity_bound_anchor";

    public static final int XR_ERROR_SPATIAL_ANCHOR_ATTACHABLE_COMPONENT_NOT_FOUND_ANDROID = -1000790001;

    public static final int XR_TYPE_SPATIAL_ANCHOR_PARENT_ANDROID = 1000790000;

    protected ANDROIDSpatialEntityBoundAnchor() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSpatialAnchorAttachableComponentsANDROID ] ---

    /** {@code XrResult xrEnumerateSpatialAnchorAttachableComponentsANDROID(XrInstance instance, XrSystemId systemId, uint32_t attachableComponentCapacityInput, uint32_t * attachableComponentCountOutput, XrSpatialComponentTypeEXT * attachableComponents)} */
    public static int nxrEnumerateSpatialAnchorAttachableComponentsANDROID(XrInstance instance, long systemId, int attachableComponentCapacityInput, long attachableComponentCountOutput, long attachableComponents) {
        var __functionAddress = instance.capabilities().xrEnumerateSpatialAnchorAttachableComponentsANDROID;
        return $.EnumerateSpatialAnchorAttachableComponentsANDROID(__functionAddress, instance.address(), systemId, attachableComponentCapacityInput, attachableComponentCountOutput, attachableComponents);
    }

    /** {@code XrResult xrEnumerateSpatialAnchorAttachableComponentsANDROID(XrInstance instance, XrSystemId systemId, uint32_t attachableComponentCapacityInput, uint32_t * attachableComponentCountOutput, XrSpatialComponentTypeEXT * attachableComponents)} */
    public static @NativeType("XrResult") int xrEnumerateSpatialAnchorAttachableComponentsANDROID(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer attachableComponentCountOutput, @Nullable @NativeType("XrSpatialComponentTypeEXT *") IntBuffer attachableComponents) {
        if (CHECKS) {
            check(attachableComponentCountOutput, 1);
        }
        return nxrEnumerateSpatialAnchorAttachableComponentsANDROID(instance, systemId, remainingSafe(attachableComponents), memAddress(attachableComponentCountOutput), memAddressSafe(attachableComponents));
    }

}