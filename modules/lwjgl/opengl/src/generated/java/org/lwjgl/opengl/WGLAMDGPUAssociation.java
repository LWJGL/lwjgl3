/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class WGLAMDGPUAssociation {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        int GetGPUIDsAMD(MemorySegment __functionAddress, @FFMUnsigned int maxCount, @FFMNullable @FFMPointer long ids);
        int GetGPUInfoAMD(MemorySegment __functionAddress, @FFMUnsigned int id, int property, @FFMUnsigned int dataType, @FFMUnsigned int size, @FFMPointer long data);
        int GetContextGPUIDAMD(MemorySegment __functionAddress, @FFMPointer long hglrc);
        @FFMPointer long CreateAssociatedContextAMD(MemorySegment __functionAddress, @FFMUnsigned int id);
        @FFMPointer long CreateAssociatedContextAttribsAMD(MemorySegment __functionAddress, @FFMUnsigned int id, @FFMNullable @FFMPointer long shareContext, @FFMNullable @FFMPointer long attribList);
        @FFMBooleanInt boolean DeleteAssociatedContextAMD(MemorySegment __functionAddress, @FFMPointer long hglrc);
        @FFMBooleanInt boolean MakeAssociatedContextCurrentAMD(MemorySegment __functionAddress, @FFMPointer long hglrc);
        @FFMPointer long GetCurrentAssociatedContextAMD(MemorySegment __functionAddress);
        void BlitContextFramebufferAMD(MemorySegment __functionAddress, @FFMPointer long dstCtx, int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, @FFMUnsigned int mask, @FFMUnsigned int filter);
    }

    public static final int
        WGL_GPU_VENDOR_AMD                = 0x1F00,
        WGL_GPU_RENDERER_STRING_AMD       = 0x1F01,
        WGL_GPU_OPENGL_VERSION_STRING_AMD = 0x1F02,
        WGL_GPU_FASTEST_TARGET_GPUS_AMD   = 0x21A2,
        WGL_GPU_RAM_AMD                   = 0x21A3,
        WGL_GPU_CLOCK_AMD                 = 0x21A4,
        WGL_GPU_NUM_PIPES_AMD             = 0x21A5,
        WGL_GPU_NUM_SIMD_AMD              = 0x21A6,
        WGL_GPU_NUM_RB_AMD                = 0x21A7,
        WGL_GPU_NUM_SPI_AMD               = 0x21A8;

    protected WGLAMDGPUAssociation() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglGetGPUIDsAMD ] ---

    /** {@code UINT wglGetGPUIDsAMD(UINT maxCount, UINT * ids)} */
    public static int nwglGetGPUIDsAMD(int maxCount, long ids) {
        var __functionAddress = GL.getCapabilitiesWGL().wglGetGPUIDsAMD;
        return $.GetGPUIDsAMD(__functionAddress, maxCount, ids);
    }

    /** {@code UINT wglGetGPUIDsAMD(UINT maxCount, UINT * ids)} */
    public static @NativeType("UINT") int wglGetGPUIDsAMD(@Nullable @NativeType("UINT *") IntBuffer ids) {
        return nwglGetGPUIDsAMD(remainingSafe(ids), memAddressSafe(ids));
    }

    // --- [ wglGetGPUInfoAMD ] ---

    /** {@code int wglGetGPUInfoAMD(UINT id, int property, GLenum dataType, UINT size, void * data)} */
    public static int nwglGetGPUInfoAMD(int id, int property, int dataType, int size, long data) {
        var __functionAddress = GL.getCapabilitiesWGL().wglGetGPUInfoAMD;
        return $.GetGPUInfoAMD(__functionAddress, id, property, dataType, size, data);
    }

    /** {@code int wglGetGPUInfoAMD(UINT id, int property, GLenum dataType, UINT size, void * data)} */
    public static int wglGetGPUInfoAMD(@NativeType("UINT") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") ByteBuffer data) {
        return nwglGetGPUInfoAMD(id, property, dataType, data.remaining() >> GLChecks.typeToByteShift(dataType), memAddress(data));
    }

    /** {@code int wglGetGPUInfoAMD(UINT id, int property, GLenum dataType, UINT size, void * data)} */
    public static int wglGetGPUInfoAMD(@NativeType("UINT") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") IntBuffer data) {
        return nwglGetGPUInfoAMD(id, property, dataType, (int)((long)data.remaining() << 2 >> GLChecks.typeToByteShift(dataType)), memAddress(data));
    }

    /** {@code int wglGetGPUInfoAMD(UINT id, int property, GLenum dataType, UINT size, void * data)} */
    public static int wglGetGPUInfoAMD(@NativeType("UINT") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") FloatBuffer data) {
        return nwglGetGPUInfoAMD(id, property, dataType, (int)((long)data.remaining() << 2 >> GLChecks.typeToByteShift(dataType)), memAddress(data));
    }

    // --- [ wglGetContextGPUIDAMD ] ---

    /** {@code UINT wglGetContextGPUIDAMD(HGLRC hglrc)} */
    public static @NativeType("UINT") int wglGetContextGPUIDAMD(@NativeType("HGLRC") long hglrc) {
        var __functionAddress = GL.getCapabilitiesWGL().wglGetContextGPUIDAMD;
        return $.GetContextGPUIDAMD(__functionAddress, hglrc);
    }

    // --- [ wglCreateAssociatedContextAMD ] ---

    /** {@code HGLRC wglCreateAssociatedContextAMD(UINT id)} */
    public static @NativeType("HGLRC") long wglCreateAssociatedContextAMD(@NativeType("UINT") int id) {
        var __functionAddress = GL.getCapabilitiesWGL().wglCreateAssociatedContextAMD;
        return $.CreateAssociatedContextAMD(__functionAddress, id);
    }

    // --- [ wglCreateAssociatedContextAttribsAMD ] ---

    /** {@code HGLRC wglCreateAssociatedContextAttribsAMD(UINT id, HGLRC shareContext, int const * attribList)} */
    public static long nwglCreateAssociatedContextAttribsAMD(int id, long shareContext, long attribList) {
        var __functionAddress = GL.getCapabilitiesWGL().wglCreateAssociatedContextAttribsAMD;
        return $.CreateAssociatedContextAttribsAMD(__functionAddress, id, shareContext, attribList);
    }

    /** {@code HGLRC wglCreateAssociatedContextAttribsAMD(UINT id, HGLRC shareContext, int const * attribList)} */
    public static @NativeType("HGLRC") long wglCreateAssociatedContextAttribsAMD(@NativeType("UINT") int id, @NativeType("HGLRC") long shareContext, @Nullable @NativeType("int const *") IntBuffer attribList) {
        if (CHECKS) {
            checkNTSafe(attribList);
        }
        return nwglCreateAssociatedContextAttribsAMD(id, shareContext, memAddressSafe(attribList));
    }

    // --- [ wglDeleteAssociatedContextAMD ] ---

    /** {@code BOOL wglDeleteAssociatedContextAMD(HGLRC hglrc)} */
    public static @NativeType("BOOL") boolean wglDeleteAssociatedContextAMD(@NativeType("HGLRC") long hglrc) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDeleteAssociatedContextAMD;
        return $.DeleteAssociatedContextAMD(__functionAddress, hglrc);
    }

    // --- [ wglMakeAssociatedContextCurrentAMD ] ---

    /** {@code BOOL wglMakeAssociatedContextCurrentAMD(HGLRC hglrc)} */
    public static @NativeType("BOOL") boolean wglMakeAssociatedContextCurrentAMD(@NativeType("HGLRC") long hglrc) {
        var __functionAddress = GL.getCapabilitiesWGL().wglMakeAssociatedContextCurrentAMD;
        return $.MakeAssociatedContextCurrentAMD(__functionAddress, hglrc);
    }

    // --- [ wglGetCurrentAssociatedContextAMD ] ---

    /** {@code HGLRC wglGetCurrentAssociatedContextAMD(void)} */
    public static @NativeType("HGLRC") long wglGetCurrentAssociatedContextAMD() {
        var __functionAddress = GL.getCapabilitiesWGL().wglGetCurrentAssociatedContextAMD;
        return $.GetCurrentAssociatedContextAMD(__functionAddress);
    }

    // --- [ wglBlitContextFramebufferAMD ] ---

    /** {@code VOID wglBlitContextFramebufferAMD(HGLRC dstCtx, GLint srcX0, GLint srcY0, GLint srcX1, GLint srcY1, GLint dstX0, GLint dstY0, GLint dstX1, GLint dstY1, GLbitfield mask, GLenum filter)} */
    public static @NativeType("VOID") void wglBlitContextFramebufferAMD(@NativeType("HGLRC") long dstCtx, @NativeType("GLint") int srcX0, @NativeType("GLint") int srcY0, @NativeType("GLint") int srcX1, @NativeType("GLint") int srcY1, @NativeType("GLint") int dstX0, @NativeType("GLint") int dstY0, @NativeType("GLint") int dstX1, @NativeType("GLint") int dstY1, @NativeType("GLbitfield") int mask, @NativeType("GLenum") int filter) {
        var __functionAddress = GL.getCapabilitiesWGL().wglBlitContextFramebufferAMD;
        $.BlitContextFramebufferAMD(__functionAddress, dstCtx, srcX0, srcY0, srcX1, srcY1, dstX0, dstY0, dstX1, dstY1, mask, filter);
    }

}