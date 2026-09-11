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

public class FBScene {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetSpaceBoundingBox2DFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long space, @FFMPointer long boundingBox2DOutput);
        int GetSpaceBoundingBox3DFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long space, @FFMPointer long boundingBox3DOutput);
        int GetSpaceSemanticLabelsFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long space, @FFMPointer long semanticLabelsOutput);
        int GetSpaceBoundary2DFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long space, @FFMPointer long boundary2DOutput);
        int GetSpaceRoomLayoutFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long space, @FFMPointer long roomLayoutOutput);
    }

    public static final int XR_FB_scene_SPEC_VERSION = 4;

    public static final String XR_FB_SCENE_EXTENSION_NAME = "XR_FB_scene";

    public static final int
        XR_TYPE_SEMANTIC_LABELS_FB              = 1000175000,
        XR_TYPE_ROOM_LAYOUT_FB                  = 1000175001,
        XR_TYPE_BOUNDARY_2D_FB                  = 1000175002,
        XR_TYPE_SEMANTIC_LABELS_SUPPORT_INFO_FB = 1000175010;

    public static final long
        XR_SEMANTIC_LABELS_SUPPORT_MULTIPLE_SEMANTIC_LABELS_BIT_FB       = 0x1L,
        XR_SEMANTIC_LABELS_SUPPORT_ACCEPT_DESK_TO_TABLE_MIGRATION_BIT_FB = 0x2L,
        XR_SEMANTIC_LABELS_SUPPORT_ACCEPT_INVISIBLE_WALL_FACE_BIT_FB     = 0x4L;

    protected FBScene() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetSpaceBoundingBox2DFB ] ---

    /** {@code XrResult xrGetSpaceBoundingBox2DFB(XrSession session, XrSpace space, XrRect2Df * boundingBox2DOutput)} */
    public static int nxrGetSpaceBoundingBox2DFB(XrSession session, XrSpace space, long boundingBox2DOutput) {
        var __functionAddress = session.capabilities().xrGetSpaceBoundingBox2DFB;
        return $.GetSpaceBoundingBox2DFB(__functionAddress, session.address(), space.address(), boundingBox2DOutput);
    }

    /** {@code XrResult xrGetSpaceBoundingBox2DFB(XrSession session, XrSpace space, XrRect2Df * boundingBox2DOutput)} */
    public static @NativeType("XrResult") int xrGetSpaceBoundingBox2DFB(XrSession session, XrSpace space, @NativeType("XrRect2Df *") XrRect2Df boundingBox2DOutput) {
        return nxrGetSpaceBoundingBox2DFB(session, space, boundingBox2DOutput.address());
    }

    // --- [ xrGetSpaceBoundingBox3DFB ] ---

    /** {@code XrResult xrGetSpaceBoundingBox3DFB(XrSession session, XrSpace space, XrRect3DfFB * boundingBox3DOutput)} */
    public static int nxrGetSpaceBoundingBox3DFB(XrSession session, XrSpace space, long boundingBox3DOutput) {
        var __functionAddress = session.capabilities().xrGetSpaceBoundingBox3DFB;
        return $.GetSpaceBoundingBox3DFB(__functionAddress, session.address(), space.address(), boundingBox3DOutput);
    }

    /** {@code XrResult xrGetSpaceBoundingBox3DFB(XrSession session, XrSpace space, XrRect3DfFB * boundingBox3DOutput)} */
    public static @NativeType("XrResult") int xrGetSpaceBoundingBox3DFB(XrSession session, XrSpace space, @NativeType("XrRect3DfFB *") XrRect3DfFB boundingBox3DOutput) {
        return nxrGetSpaceBoundingBox3DFB(session, space, boundingBox3DOutput.address());
    }

    // --- [ xrGetSpaceSemanticLabelsFB ] ---

    /** {@code XrResult xrGetSpaceSemanticLabelsFB(XrSession session, XrSpace space, XrSemanticLabelsFB * semanticLabelsOutput)} */
    public static int nxrGetSpaceSemanticLabelsFB(XrSession session, XrSpace space, long semanticLabelsOutput) {
        var __functionAddress = session.capabilities().xrGetSpaceSemanticLabelsFB;
        return $.GetSpaceSemanticLabelsFB(__functionAddress, session.address(), space.address(), semanticLabelsOutput);
    }

    /** {@code XrResult xrGetSpaceSemanticLabelsFB(XrSession session, XrSpace space, XrSemanticLabelsFB * semanticLabelsOutput)} */
    public static @NativeType("XrResult") int xrGetSpaceSemanticLabelsFB(XrSession session, XrSpace space, @NativeType("XrSemanticLabelsFB *") XrSemanticLabelsFB semanticLabelsOutput) {
        return nxrGetSpaceSemanticLabelsFB(session, space, semanticLabelsOutput.address());
    }

    // --- [ xrGetSpaceBoundary2DFB ] ---

    /** {@code XrResult xrGetSpaceBoundary2DFB(XrSession session, XrSpace space, XrBoundary2DFB * boundary2DOutput)} */
    public static int nxrGetSpaceBoundary2DFB(XrSession session, XrSpace space, long boundary2DOutput) {
        var __functionAddress = session.capabilities().xrGetSpaceBoundary2DFB;
        return $.GetSpaceBoundary2DFB(__functionAddress, session.address(), space.address(), boundary2DOutput);
    }

    /** {@code XrResult xrGetSpaceBoundary2DFB(XrSession session, XrSpace space, XrBoundary2DFB * boundary2DOutput)} */
    public static @NativeType("XrResult") int xrGetSpaceBoundary2DFB(XrSession session, XrSpace space, @NativeType("XrBoundary2DFB *") XrBoundary2DFB boundary2DOutput) {
        return nxrGetSpaceBoundary2DFB(session, space, boundary2DOutput.address());
    }

    // --- [ xrGetSpaceRoomLayoutFB ] ---

    /** {@code XrResult xrGetSpaceRoomLayoutFB(XrSession session, XrSpace space, XrRoomLayoutFB * roomLayoutOutput)} */
    public static int nxrGetSpaceRoomLayoutFB(XrSession session, XrSpace space, long roomLayoutOutput) {
        var __functionAddress = session.capabilities().xrGetSpaceRoomLayoutFB;
        return $.GetSpaceRoomLayoutFB(__functionAddress, session.address(), space.address(), roomLayoutOutput);
    }

    /** {@code XrResult xrGetSpaceRoomLayoutFB(XrSession session, XrSpace space, XrRoomLayoutFB * roomLayoutOutput)} */
    public static @NativeType("XrResult") int xrGetSpaceRoomLayoutFB(XrSession session, XrSpace space, @NativeType("XrRoomLayoutFB *") XrRoomLayoutFB roomLayoutOutput) {
        return nxrGetSpaceRoomLayoutFB(session, space, roomLayoutOutput.address());
    }

}