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
import static org.lwjgl.system.Pointer.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTImageRequirementsInfo {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int GetImageRequirementsInfoEXT(MemorySegment __functionAddress, @FFMPointer long context, @FFMNullable @FFMPointer long properties, long flags, @FFMPointer long image_format, @FFMPointer long image_desc, @FFMUnsigned int param_name, long param_value_size, @FFMNullable @FFMPointer long param_value, @FFMNullable @FFMPointer long param_value_size_ret);
    }

    public static final int
        CL_IMAGE_REQUIREMENTS_ROW_PITCH_ALIGNMENT_EXT    = 0x1290,
        CL_IMAGE_REQUIREMENTS_BASE_ADDRESS_ALIGNMENT_EXT = 0x1292,
        CL_IMAGE_REQUIREMENTS_SIZE_EXT                   = 0x12B2,
        CL_IMAGE_REQUIREMENTS_MAX_WIDTH_EXT              = 0x12B3,
        CL_IMAGE_REQUIREMENTS_MAX_HEIGHT_EXT             = 0x12B4,
        CL_IMAGE_REQUIREMENTS_MAX_DEPTH_EXT              = 0x12B5,
        CL_IMAGE_REQUIREMENTS_MAX_ARRAY_SIZE_EXT         = 0x12B6;

    protected EXTImageRequirementsInfo() {
        throw new UnsupportedOperationException();
    }

    // --- [ clGetImageRequirementsInfoEXT ] ---

    /** {@code cl_int clGetImageRequirementsInfoEXT(cl_context context, cl_mem_properties const * properties, cl_mem_flags flags, cl_image_format const * image_format, cl_image_desc const * image_desc, cl_image_requirements_info_ext param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static int nclGetImageRequirementsInfoEXT(long context, long properties, long flags, long image_format, long image_desc, int param_name, long param_value_size, long param_value, long param_value_size_ret) {
        var __functionAddress = CL.getICD().clGetImageRequirementsInfoEXT;
        return $.GetImageRequirementsInfoEXT(__functionAddress, context, properties, flags, image_format, image_desc, param_name, param_value_size, param_value, param_value_size_ret);
    }

    /** {@code cl_int clGetImageRequirementsInfoEXT(cl_context context, cl_mem_properties const * properties, cl_mem_flags flags, cl_image_format const * image_format, cl_image_desc const * image_desc, cl_image_requirements_info_ext param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetImageRequirementsInfoEXT(@NativeType("cl_context") long context, @Nullable @NativeType("cl_mem_properties const *") LongBuffer properties, @NativeType("cl_mem_flags") long flags, @NativeType("cl_image_format const *") CLImageFormat image_format, @NativeType("cl_image_desc const *") CLImageDesc image_desc, @NativeType("cl_image_requirements_info_ext") int param_name, @Nullable @NativeType("void *") ByteBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetImageRequirementsInfoEXT(context, memAddressSafe(properties), flags, image_format.address(), image_desc.address(), param_name, remainingSafe(param_value), memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetImageRequirementsInfoEXT(cl_context context, cl_mem_properties const * properties, cl_mem_flags flags, cl_image_format const * image_format, cl_image_desc const * image_desc, cl_image_requirements_info_ext param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetImageRequirementsInfoEXT(@NativeType("cl_context") long context, @Nullable @NativeType("cl_mem_properties const *") LongBuffer properties, @NativeType("cl_mem_flags") long flags, @NativeType("cl_image_format const *") CLImageFormat image_format, @NativeType("cl_image_desc const *") CLImageDesc image_desc, @NativeType("cl_image_requirements_info_ext") int param_name, @Nullable @NativeType("void *") IntBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetImageRequirementsInfoEXT(context, memAddressSafe(properties), flags, image_format.address(), image_desc.address(), param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << 2, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetImageRequirementsInfoEXT(cl_context context, cl_mem_properties const * properties, cl_mem_flags flags, cl_image_format const * image_format, cl_image_desc const * image_desc, cl_image_requirements_info_ext param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetImageRequirementsInfoEXT(@NativeType("cl_context") long context, @Nullable @NativeType("cl_mem_properties const *") LongBuffer properties, @NativeType("cl_mem_flags") long flags, @NativeType("cl_image_format const *") CLImageFormat image_format, @NativeType("cl_image_desc const *") CLImageDesc image_desc, @NativeType("cl_image_requirements_info_ext") int param_name, @Nullable @NativeType("void *") PointerBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetImageRequirementsInfoEXT(context, memAddressSafe(properties), flags, image_format.address(), image_desc.address(), param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << POINTER_SHIFT, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

}