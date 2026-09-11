/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class FBTriangleMesh {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateTriangleMeshFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long outTriangleMesh);
        int DestroyTriangleMeshFB(MemorySegment __functionAddress, @FFMPointer long mesh);
        int TriangleMeshGetVertexBufferFB(MemorySegment __functionAddress, @FFMPointer long mesh, @FFMPointer long outVertexBuffer);
        int TriangleMeshGetIndexBufferFB(MemorySegment __functionAddress, @FFMPointer long mesh, @FFMPointer long outIndexBuffer);
        int TriangleMeshBeginUpdateFB(MemorySegment __functionAddress, @FFMPointer long mesh);
        int TriangleMeshEndUpdateFB(MemorySegment __functionAddress, @FFMPointer long mesh, @FFMUnsigned int vertexCount, @FFMUnsigned int triangleCount);
        int TriangleMeshBeginVertexBufferUpdateFB(MemorySegment __functionAddress, @FFMPointer long mesh, @FFMPointer long outVertexCount);
        int TriangleMeshEndVertexBufferUpdateFB(MemorySegment __functionAddress, @FFMPointer long mesh);
    }

    public static final int XR_FB_triangle_mesh_SPEC_VERSION = 2;

    public static final String XR_FB_TRIANGLE_MESH_EXTENSION_NAME = "XR_FB_triangle_mesh";

    public static final int XR_TYPE_TRIANGLE_MESH_CREATE_INFO_FB = 1000117001;

    public static final int XR_OBJECT_TYPE_TRIANGLE_MESH_FB = 1000117000;

    public static final long XR_TRIANGLE_MESH_MUTABLE_BIT_FB = 0x1L;

    public static final int
        XR_WINDING_ORDER_UNKNOWN_FB = 0,
        XR_WINDING_ORDER_CW_FB      = 1,
        XR_WINDING_ORDER_CCW_FB     = 2;

    protected FBTriangleMesh() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateTriangleMeshFB ] ---

    /** {@code XrResult xrCreateTriangleMeshFB(XrSession session, XrTriangleMeshCreateInfoFB const * createInfo, XrTriangleMeshFB * outTriangleMesh)} */
    public static int nxrCreateTriangleMeshFB(XrSession session, long createInfo, long outTriangleMesh) {
        var __functionAddress = session.capabilities().xrCreateTriangleMeshFB;
        return $.CreateTriangleMeshFB(__functionAddress, session.address(), createInfo, outTriangleMesh);
    }

    /** {@code XrResult xrCreateTriangleMeshFB(XrSession session, XrTriangleMeshCreateInfoFB const * createInfo, XrTriangleMeshFB * outTriangleMesh)} */
    public static @NativeType("XrResult") int xrCreateTriangleMeshFB(XrSession session, @NativeType("XrTriangleMeshCreateInfoFB const *") XrTriangleMeshCreateInfoFB createInfo, @NativeType("XrTriangleMeshFB *") PointerBuffer outTriangleMesh) {
        if (CHECKS) {
            check(outTriangleMesh, 1);
        }
        return nxrCreateTriangleMeshFB(session, createInfo.address(), memAddress(outTriangleMesh));
    }

    // --- [ xrDestroyTriangleMeshFB ] ---

    /** {@code XrResult xrDestroyTriangleMeshFB(XrTriangleMeshFB mesh)} */
    public static @NativeType("XrResult") int xrDestroyTriangleMeshFB(XrTriangleMeshFB mesh) {
        var __functionAddress = mesh.capabilities().xrDestroyTriangleMeshFB;
        return $.DestroyTriangleMeshFB(__functionAddress, mesh.address());
    }

    // --- [ xrTriangleMeshGetVertexBufferFB ] ---

    /** {@code XrResult xrTriangleMeshGetVertexBufferFB(XrTriangleMeshFB mesh, XrVector3f ** outVertexBuffer)} */
    public static int nxrTriangleMeshGetVertexBufferFB(XrTriangleMeshFB mesh, long outVertexBuffer) {
        var __functionAddress = mesh.capabilities().xrTriangleMeshGetVertexBufferFB;
        return $.TriangleMeshGetVertexBufferFB(__functionAddress, mesh.address(), outVertexBuffer);
    }

    /** {@code XrResult xrTriangleMeshGetVertexBufferFB(XrTriangleMeshFB mesh, XrVector3f ** outVertexBuffer)} */
    public static @NativeType("XrResult") int xrTriangleMeshGetVertexBufferFB(XrTriangleMeshFB mesh, @NativeType("XrVector3f **") PointerBuffer outVertexBuffer) {
        if (CHECKS) {
            check(outVertexBuffer, 1);
        }
        return nxrTriangleMeshGetVertexBufferFB(mesh, memAddress(outVertexBuffer));
    }

    // --- [ xrTriangleMeshGetIndexBufferFB ] ---

    /** {@code XrResult xrTriangleMeshGetIndexBufferFB(XrTriangleMeshFB mesh, uint32_t ** outIndexBuffer)} */
    public static int nxrTriangleMeshGetIndexBufferFB(XrTriangleMeshFB mesh, long outIndexBuffer) {
        var __functionAddress = mesh.capabilities().xrTriangleMeshGetIndexBufferFB;
        return $.TriangleMeshGetIndexBufferFB(__functionAddress, mesh.address(), outIndexBuffer);
    }

    /** {@code XrResult xrTriangleMeshGetIndexBufferFB(XrTriangleMeshFB mesh, uint32_t ** outIndexBuffer)} */
    public static @NativeType("XrResult") int xrTriangleMeshGetIndexBufferFB(XrTriangleMeshFB mesh, @NativeType("uint32_t **") PointerBuffer outIndexBuffer) {
        if (CHECKS) {
            check(outIndexBuffer, 1);
        }
        return nxrTriangleMeshGetIndexBufferFB(mesh, memAddress(outIndexBuffer));
    }

    // --- [ xrTriangleMeshBeginUpdateFB ] ---

    /** {@code XrResult xrTriangleMeshBeginUpdateFB(XrTriangleMeshFB mesh)} */
    public static @NativeType("XrResult") int xrTriangleMeshBeginUpdateFB(XrTriangleMeshFB mesh) {
        var __functionAddress = mesh.capabilities().xrTriangleMeshBeginUpdateFB;
        return $.TriangleMeshBeginUpdateFB(__functionAddress, mesh.address());
    }

    // --- [ xrTriangleMeshEndUpdateFB ] ---

    /** {@code XrResult xrTriangleMeshEndUpdateFB(XrTriangleMeshFB mesh, uint32_t vertexCount, uint32_t triangleCount)} */
    public static @NativeType("XrResult") int xrTriangleMeshEndUpdateFB(XrTriangleMeshFB mesh, @NativeType("uint32_t") int vertexCount, @NativeType("uint32_t") int triangleCount) {
        var __functionAddress = mesh.capabilities().xrTriangleMeshEndUpdateFB;
        return $.TriangleMeshEndUpdateFB(__functionAddress, mesh.address(), vertexCount, triangleCount);
    }

    // --- [ xrTriangleMeshBeginVertexBufferUpdateFB ] ---

    /** {@code XrResult xrTriangleMeshBeginVertexBufferUpdateFB(XrTriangleMeshFB mesh, uint32_t * outVertexCount)} */
    public static int nxrTriangleMeshBeginVertexBufferUpdateFB(XrTriangleMeshFB mesh, long outVertexCount) {
        var __functionAddress = mesh.capabilities().xrTriangleMeshBeginVertexBufferUpdateFB;
        return $.TriangleMeshBeginVertexBufferUpdateFB(__functionAddress, mesh.address(), outVertexCount);
    }

    /** {@code XrResult xrTriangleMeshBeginVertexBufferUpdateFB(XrTriangleMeshFB mesh, uint32_t * outVertexCount)} */
    public static @NativeType("XrResult") int xrTriangleMeshBeginVertexBufferUpdateFB(XrTriangleMeshFB mesh, @NativeType("uint32_t *") IntBuffer outVertexCount) {
        if (CHECKS) {
            check(outVertexCount, 1);
        }
        return nxrTriangleMeshBeginVertexBufferUpdateFB(mesh, memAddress(outVertexCount));
    }

    // --- [ xrTriangleMeshEndVertexBufferUpdateFB ] ---

    /** {@code XrResult xrTriangleMeshEndVertexBufferUpdateFB(XrTriangleMeshFB mesh)} */
    public static @NativeType("XrResult") int xrTriangleMeshEndVertexBufferUpdateFB(XrTriangleMeshFB mesh) {
        var __functionAddress = mesh.capabilities().xrTriangleMeshEndVertexBufferUpdateFB;
        return $.TriangleMeshEndVertexBufferUpdateFB(__functionAddress, mesh.address());
    }

}