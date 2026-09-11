/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class FBSpatialEntityContainer {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetSpaceContainerFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long space, @FFMPointer long spaceContainerOutput);
    }

    public static final int XR_FB_spatial_entity_container_SPEC_VERSION = 2;

    public static final String XR_FB_SPATIAL_ENTITY_CONTAINER_EXTENSION_NAME = "XR_FB_spatial_entity_container";

    public static final int XR_TYPE_SPACE_CONTAINER_FB = 1000199000;

    protected FBSpatialEntityContainer() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetSpaceContainerFB ] ---

    /** {@code XrResult xrGetSpaceContainerFB(XrSession session, XrSpace space, XrSpaceContainerFB * spaceContainerOutput)} */
    public static int nxrGetSpaceContainerFB(XrSession session, XrSpace space, long spaceContainerOutput) {
        var __functionAddress = session.capabilities().xrGetSpaceContainerFB;
        return $.GetSpaceContainerFB(__functionAddress, session.address(), space.address(), spaceContainerOutput);
    }

    /** {@code XrResult xrGetSpaceContainerFB(XrSession session, XrSpace space, XrSpaceContainerFB * spaceContainerOutput)} */
    public static @NativeType("XrResult") int xrGetSpaceContainerFB(XrSession session, XrSpace space, @NativeType("XrSpaceContainerFB *") XrSpaceContainerFB spaceContainerOutput) {
        return nxrGetSpaceContainerFB(session, space, spaceContainerOutput.address());
    }

}