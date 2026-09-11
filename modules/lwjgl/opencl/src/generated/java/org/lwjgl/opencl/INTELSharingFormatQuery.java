/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class INTELSharingFormatQuery {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int GetSupportedGLTextureFormatsINTEL(MemorySegment __functionAddress, @FFMPointer long context, long flags, @FFMUnsigned int image_type, @FFMUnsigned int num_entries, @FFMNullable @FFMPointer long gl_formats, @FFMNullable @FFMPointer long num_texture_formats);
        int GetSupportedVA_APIMediaSurfaceFormatsINTEL(MemorySegment __functionAddress, @FFMPointer long context, long flags, @FFMUnsigned int image_type, @FFMUnsigned int plane, @FFMUnsigned int num_entries, @FFMNullable @FFMPointer long va_api_formats, @FFMNullable @FFMPointer long num_surface_formats);
    }

    protected INTELSharingFormatQuery() {
        throw new UnsupportedOperationException();
    }

    // --- [ clGetSupportedGLTextureFormatsINTEL ] ---

    /** {@code cl_int clGetSupportedGLTextureFormatsINTEL(cl_context context, cl_mem_flags flags, cl_mem_object_type image_type, cl_uint num_entries, GLenum * gl_formats, cl_uint * num_texture_formats)} */
    public static int nclGetSupportedGLTextureFormatsINTEL(long context, long flags, int image_type, int num_entries, long gl_formats, long num_texture_formats) {
        var __functionAddress = CL.getICD().clGetSupportedGLTextureFormatsINTEL;
        return $.GetSupportedGLTextureFormatsINTEL(__functionAddress, context, flags, image_type, num_entries, gl_formats, num_texture_formats);
    }

    /** {@code cl_int clGetSupportedGLTextureFormatsINTEL(cl_context context, cl_mem_flags flags, cl_mem_object_type image_type, cl_uint num_entries, GLenum * gl_formats, cl_uint * num_texture_formats)} */
    public static @NativeType("cl_int") int clGetSupportedGLTextureFormatsINTEL(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("cl_mem_object_type") int image_type, @Nullable @NativeType("GLenum *") IntBuffer gl_formats, @Nullable @NativeType("cl_uint *") IntBuffer num_texture_formats) {
        if (CHECKS) {
            checkSafe(num_texture_formats, 1);
        }
        return nclGetSupportedGLTextureFormatsINTEL(context, flags, image_type, remainingSafe(gl_formats), memAddressSafe(gl_formats), memAddressSafe(num_texture_formats));
    }

    // --- [ clGetSupportedVA_APIMediaSurfaceFormatsINTEL ] ---

    /** {@code cl_int clGetSupportedVA_APIMediaSurfaceFormatsINTEL(cl_context context, cl_mem_flags flags, cl_mem_object_type image_type, cl_uint plane, cl_uint num_entries, VAImageFormat * va_api_formats, cl_uint * num_surface_formats)} */
    public static int nclGetSupportedVA_APIMediaSurfaceFormatsINTEL(long context, long flags, int image_type, int plane, int num_entries, long va_api_formats, long num_surface_formats) {
        var __functionAddress = CL.getICD().clGetSupportedVA_APIMediaSurfaceFormatsINTEL;
        return $.GetSupportedVA_APIMediaSurfaceFormatsINTEL(__functionAddress, context, flags, image_type, plane, num_entries, va_api_formats, num_surface_formats);
    }

    /** {@code cl_int clGetSupportedVA_APIMediaSurfaceFormatsINTEL(cl_context context, cl_mem_flags flags, cl_mem_object_type image_type, cl_uint plane, cl_uint num_entries, VAImageFormat * va_api_formats, cl_uint * num_surface_formats)} */
    public static @NativeType("cl_int") int clGetSupportedVA_APIMediaSurfaceFormatsINTEL(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("cl_mem_object_type") int image_type, @NativeType("cl_uint") int plane, @Nullable @NativeType("VAImageFormat *") PointerBuffer va_api_formats, @Nullable @NativeType("cl_uint *") IntBuffer num_surface_formats) {
        if (CHECKS) {
            checkSafe(num_surface_formats, 1);
        }
        return nclGetSupportedVA_APIMediaSurfaceFormatsINTEL(context, flags, image_type, plane, remainingSafe(va_api_formats), memAddressSafe(va_api_formats), memAddressSafe(num_surface_formats));
    }

}