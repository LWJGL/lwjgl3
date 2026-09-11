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

public class METASpatialEntityMesh {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetSpaceTriangleMeshMETA(MemorySegment __functionAddress, @FFMPointer long space, @FFMPointer long getInfo, @FFMPointer long triangleMeshOutput);
    }

    public static final int XR_META_spatial_entity_mesh_SPEC_VERSION = 1;

    public static final String XR_META_SPATIAL_ENTITY_MESH_EXTENSION_NAME = "XR_META_spatial_entity_mesh";

    public static final int XR_SPACE_COMPONENT_TYPE_TRIANGLE_MESH_META = 1000269000;

    public static final int
        XR_TYPE_SPACE_TRIANGLE_MESH_GET_INFO_META = 1000269001,
        XR_TYPE_SPACE_TRIANGLE_MESH_META          = 1000269002;

    protected METASpatialEntityMesh() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetSpaceTriangleMeshMETA ] ---

    /** {@code XrResult xrGetSpaceTriangleMeshMETA(XrSpace space, XrSpaceTriangleMeshGetInfoMETA const * getInfo, XrSpaceTriangleMeshMETA * triangleMeshOutput)} */
    public static int nxrGetSpaceTriangleMeshMETA(XrSpace space, long getInfo, long triangleMeshOutput) {
        var __functionAddress = space.capabilities().xrGetSpaceTriangleMeshMETA;
        return $.GetSpaceTriangleMeshMETA(__functionAddress, space.address(), getInfo, triangleMeshOutput);
    }

    /** {@code XrResult xrGetSpaceTriangleMeshMETA(XrSpace space, XrSpaceTriangleMeshGetInfoMETA const * getInfo, XrSpaceTriangleMeshMETA * triangleMeshOutput)} */
    public static @NativeType("XrResult") int xrGetSpaceTriangleMeshMETA(XrSpace space, @NativeType("XrSpaceTriangleMeshGetInfoMETA const *") XrSpaceTriangleMeshGetInfoMETA getInfo, @NativeType("XrSpaceTriangleMeshMETA *") XrSpaceTriangleMeshMETA triangleMeshOutput) {
        return nxrGetSpaceTriangleMeshMETA(space, getInfo.address(), triangleMeshOutput.address());
    }

}