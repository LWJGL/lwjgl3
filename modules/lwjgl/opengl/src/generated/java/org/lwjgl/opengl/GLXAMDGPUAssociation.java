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

public class GLXAMDGPUAssociation {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        void BlitContextFramebufferAMD(MemorySegment __functionAddress, @FFMPointer long dstCtx, int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, @FFMUnsigned int mask, @FFMUnsigned int filter);
        @FFMPointer long CreateAssociatedContextAMD(MemorySegment __functionAddress, @FFMUnsigned int id, @FFMNullable @FFMPointer long share_list);
        @FFMPointer long CreateAssociatedContextAttribsAMD(MemorySegment __functionAddress, @FFMUnsigned int id, @FFMNullable @FFMPointer long share_list, @FFMPointer long attribList);
        @FFMBooleanInt boolean DeleteAssociatedContextAMD(MemorySegment __functionAddress, @FFMPointer long ctx);
        int GetContextGPUIDAMD(MemorySegment __functionAddress, @FFMPointer long ctx);
        @FFMPointer long GetCurrentAssociatedContextAMD(MemorySegment __functionAddress);
        int GetGPUIDsAMD(MemorySegment __functionAddress, @FFMUnsigned int maxCount, @FFMNullable @FFMPointer long ids);
        int GetGPUInfoAMD(MemorySegment __functionAddress, @FFMUnsigned int id, int property, @FFMUnsigned int dataType, @FFMUnsigned int size, @FFMPointer long data);
        @FFMBooleanInt boolean MakeAssociatedContextCurrentAMD(MemorySegment __functionAddress, @FFMPointer long ctx);
    }

    public static final int
        GLX_GPU_VENDOR_AMD                = 0x1F00,
        GLX_GPU_RENDERER_STRING_AMD       = 0x1F01,
        GLX_GPU_OPENGL_VERSION_STRING_AMD = 0x1F02,
        GLX_GPU_FASTEST_TARGET_GPUS_AMD   = 0x21A2,
        GLX_GPU_RAM_AMD                   = 0x21A3,
        GLX_GPU_CLOCK_AMD                 = 0x21A4,
        GLX_GPU_NUM_PIPES_AMD             = 0x21A5,
        GLX_GPU_NUM_SIMD_AMD              = 0x21A6,
        GLX_GPU_NUM_RB_AMD                = 0x21A7,
        GLX_GPU_NUM_SPI_AMD               = 0x21A8;

    protected GLXAMDGPUAssociation() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXBlitContextFramebufferAMD ] ---

    /** {@code void glXBlitContextFramebufferAMD(GLXContext dstCtx, GLint srcX0, GLint srcY0, GLint srcX1, GLint srcY1, GLint dstX0, GLint dstY0, GLint dstX1, GLint dstY1, GLbitfield mask, GLenum filter)} */
    public static void glXBlitContextFramebufferAMD(@NativeType("GLXContext") long dstCtx, @NativeType("GLint") int srcX0, @NativeType("GLint") int srcY0, @NativeType("GLint") int srcX1, @NativeType("GLint") int srcY1, @NativeType("GLint") int dstX0, @NativeType("GLint") int dstY0, @NativeType("GLint") int dstX1, @NativeType("GLint") int dstY1, @NativeType("GLbitfield") int mask, @NativeType("GLenum") int filter) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXBlitContextFramebufferAMD;
        $.BlitContextFramebufferAMD(__functionAddress, dstCtx, srcX0, srcY0, srcX1, srcY1, dstX0, dstY0, dstX1, dstY1, mask, filter);
    }

    // --- [ glXCreateAssociatedContextAMD ] ---

    /** {@code GLXContext glXCreateAssociatedContextAMD(unsigned int id, GLXContext share_list)} */
    public static @NativeType("GLXContext") long glXCreateAssociatedContextAMD(@NativeType("unsigned int") int id, @NativeType("GLXContext") long share_list) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCreateAssociatedContextAMD;
        return $.CreateAssociatedContextAMD(__functionAddress, id, share_list);
    }

    // --- [ glXCreateAssociatedContextAttribsAMD ] ---

    /** {@code GLXContext glXCreateAssociatedContextAttribsAMD(unsigned int id, GLXContext share_list, int const * attribList)} */
    public static long nglXCreateAssociatedContextAttribsAMD(int id, long share_list, long attribList) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCreateAssociatedContextAttribsAMD;
        return $.CreateAssociatedContextAttribsAMD(__functionAddress, id, share_list, attribList);
    }

    /** {@code GLXContext glXCreateAssociatedContextAttribsAMD(unsigned int id, GLXContext share_list, int const * attribList)} */
    public static @NativeType("GLXContext") long glXCreateAssociatedContextAttribsAMD(@NativeType("unsigned int") int id, @NativeType("GLXContext") long share_list, @NativeType("int const *") IntBuffer attribList) {
        if (CHECKS) {
            checkNT(attribList);
        }
        return nglXCreateAssociatedContextAttribsAMD(id, share_list, memAddress(attribList));
    }

    // --- [ glXDeleteAssociatedContextAMD ] ---

    /** {@code Bool glXDeleteAssociatedContextAMD(GLXContext ctx)} */
    public static @NativeType("Bool") boolean glXDeleteAssociatedContextAMD(@NativeType("GLXContext") long ctx) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXDeleteAssociatedContextAMD;
        return $.DeleteAssociatedContextAMD(__functionAddress, ctx);
    }

    // --- [ glXGetContextGPUIDAMD ] ---

    /** {@code unsigned int glXGetContextGPUIDAMD(GLXContext ctx)} */
    public static @NativeType("unsigned int") int glXGetContextGPUIDAMD(@NativeType("GLXContext") long ctx) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetContextGPUIDAMD;
        return $.GetContextGPUIDAMD(__functionAddress, ctx);
    }

    // --- [ glXGetCurrentAssociatedContextAMD ] ---

    /** {@code GLXContext glXGetCurrentAssociatedContextAMD(void)} */
    public static @NativeType("GLXContext") long glXGetCurrentAssociatedContextAMD() {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetCurrentAssociatedContextAMD;
        return $.GetCurrentAssociatedContextAMD(__functionAddress);
    }

    // --- [ glXGetGPUIDsAMD ] ---

    /** {@code unsigned int glXGetGPUIDsAMD(unsigned int maxCount, unsigned int * ids)} */
    public static int nglXGetGPUIDsAMD(int maxCount, long ids) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetGPUIDsAMD;
        return $.GetGPUIDsAMD(__functionAddress, maxCount, ids);
    }

    /** {@code unsigned int glXGetGPUIDsAMD(unsigned int maxCount, unsigned int * ids)} */
    public static @NativeType("unsigned int") int glXGetGPUIDsAMD(@Nullable @NativeType("unsigned int *") IntBuffer ids) {
        return nglXGetGPUIDsAMD(remainingSafe(ids), memAddressSafe(ids));
    }

    // --- [ glXGetGPUInfoAMD ] ---

    /** {@code int glXGetGPUInfoAMD(unsigned int id, int property, GLenum dataType, unsigned int size, void * data)} */
    public static int nglXGetGPUInfoAMD(int id, int property, int dataType, int size, long data) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXGetGPUInfoAMD;
        return $.GetGPUInfoAMD(__functionAddress, id, property, dataType, size, data);
    }

    /** {@code int glXGetGPUInfoAMD(unsigned int id, int property, GLenum dataType, unsigned int size, void * data)} */
    public static int glXGetGPUInfoAMD(@NativeType("unsigned int") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") ByteBuffer data) {
        return nglXGetGPUInfoAMD(id, property, dataType, data.remaining(), memAddress(data));
    }

    // --- [ glXMakeAssociatedContextCurrentAMD ] ---

    /** {@code Bool glXMakeAssociatedContextCurrentAMD(GLXContext ctx)} */
    public static @NativeType("Bool") boolean glXMakeAssociatedContextCurrentAMD(@NativeType("GLXContext") long ctx) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXMakeAssociatedContextCurrentAMD;
        return $.MakeAssociatedContextCurrentAMD(__functionAddress, ctx);
    }

}