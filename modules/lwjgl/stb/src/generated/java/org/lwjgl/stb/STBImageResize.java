/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class STBImageResize {

    public static final Binding $ = ffmGenerate(Binding.class, STB.LIBRARY_CONFIG);

    @FFMPrefix("stbir_")
    public interface Binding {
        @FFMPointer long resize_uint8_srgb(@FFMPointer long input_pixels, int input_w, int input_h, long input_stride_in_bytes, @FFMNullable @FFMPointer long output_pixels, int output_w, int output_h, long output_stride_in_bytes, @FFMUnsigned int pixel_type);
        @FFMPointer long resize_uint8_linear(@FFMPointer long input_pixels, int input_w, int input_h, long input_stride_in_bytes, @FFMNullable @FFMPointer long output_pixels, int output_w, int output_h, long output_stride_in_bytes, @FFMUnsigned int pixel_type);
        @FFMPointer long resize_float_linear(@FFMPointer long input_pixels, int input_w, int input_h, long input_stride_in_bytes, @FFMNullable @FFMPointer long output_pixels, int output_w, int output_h, long output_stride_in_bytes, @FFMUnsigned int pixel_type);
        @FFMPointer long resize(@FFMPointer long input_pixels, int input_w, int input_h, long input_stride_in_bytes, @FFMNullable @FFMPointer long output_pixels, int output_w, int output_h, long output_stride_in_bytes, @FFMUnsigned int pixel_layout, @FFMUnsigned int data_type, @FFMUnsigned int edge, @FFMUnsigned int filter);
        void resize_init(@FFMPointer long resize, @FFMPointer long input_pixels, int input_w, int input_h, long input_stride_in_bytes, @FFMNullable @FFMPointer long output_pixels, int output_w, int output_h, long output_stride_in_bytes, @FFMUnsigned int pixel_layout, @FFMUnsigned int data_type);
        void set_datatypes(@FFMPointer long resize, @FFMUnsigned int input_type, @FFMUnsigned int output_type);
        void set_pixel_callbacks(@FFMPointer long resize, @FFMNullable @FFMPointer long input_cb, @FFMNullable @FFMPointer long output_cb);
        void set_user_data(@FFMPointer long resize, @FFMNullable @FFMPointer long user_data);
        void set_buffer_ptrs(@FFMPointer long resize, @FFMPointer long input_pixels, long input_stride_in_bytes, @FFMNullable @FFMPointer long output_pixels, long output_stride_in_bytes);
        int set_pixel_layouts(@FFMPointer long resize, @FFMUnsigned int input_pixel_layout, @FFMUnsigned int output_pixel_layout);
        int set_edgemodes(@FFMPointer long resize, @FFMUnsigned int horizontal_edge, @FFMUnsigned int vertical_edge);
        int set_filters(@FFMPointer long resize, @FFMUnsigned int horizontal_filter, @FFMUnsigned int vertical_filter);
        int set_filter_callbacks_new(@FFMPointer long resize, @FFMNullable @FFMPointer long horizontal_filter, @FFMNullable @FFMPointer long horizontal_support, @FFMNullable @FFMPointer long horizontal_radius, @FFMNullable @FFMPointer long vertical_filter, @FFMNullable @FFMPointer long vertical_support, @FFMNullable @FFMPointer long vertical_radius);
        int set_filter_callbacks(@FFMPointer long resize, @FFMNullable @FFMPointer long horizontal_filter, @FFMNullable @FFMPointer long horizontal_support, @FFMNullable @FFMPointer long vertical_filter, @FFMNullable @FFMPointer long vertical_support);
        int set_pixel_subrect(@FFMPointer long resize, int subx, int suby, int subw, int subh);
        int set_input_subrect(@FFMPointer long resize, double s0, double t0, double s1, double t1);
        int set_output_pixel_subrect(@FFMPointer long resize, int subx, int suby, int subw, int subh);
        int set_non_pm_alpha_speed_over_quality(@FFMPointer long resize, @FFMBooleanInt boolean non_pma_alpha_speed_over_quality);
        int build_samplers(@FFMPointer long resize);
        void free_samplers(@FFMPointer long resize);
        int resize_extended(@FFMPointer long resize);
        int build_samplers_with_splits(@FFMPointer long resize, int try_splits);
        int resize_extended_split(@FFMPointer long resize, int split_start, int split_count);
    }

    public static final int
        STBIR_1CHANNEL   = 1,
        STBIR_2CHANNEL   = 2,
        STBIR_RGB        = 3,
        STBIR_BGR        = 0,
        STBIR_4CHANNEL   = 5,
        STBIR_RGBA       = 4,
        STBIR_BGRA       = 6,
        STBIR_ARGB       = 7,
        STBIR_ABGR       = 8,
        STBIR_RA         = 9,
        STBIR_AR         = 10,
        STBIR_RGBA_PM    = 11,
        STBIR_BGRA_PM    = 12,
        STBIR_ARGB_PM    = 13,
        STBIR_ABGR_PM    = 14,
        STBIR_RA_PM      = 15,
        STBIR_AR_PM      = 16,
        STBIR_RGBA_NO_AW = 11,
        STBIR_BGRA_NO_AW = 12,
        STBIR_ARGB_NO_AW = 13,
        STBIR_ABGR_NO_AW = 14,
        STBIR_RA_NO_AW   = 15,
        STBIR_AR_NO_AW   = 16;

    public static final int
        STBIR_EDGE_CLAMP   = 0,
        STBIR_EDGE_REFLECT = 1,
        STBIR_EDGE_WRAP    = 2,
        STBIR_EDGE_ZERO    = 3;

    public static final int
        STBIR_FILTER_DEFAULT            = 0,
        STBIR_FILTER_BOX                = 1,
        STBIR_FILTER_TRIANGLE           = 2,
        STBIR_FILTER_CUBICBSPLINE       = 3,
        STBIR_FILTER_CATMULLROM         = 4,
        STBIR_FILTER_MITCHELL           = 5,
        STBIR_FILTER_POINT_SAMPLE       = 6,
        STBIR_FILTER_MITCHELL_QUARTER   = 7,
        STBIR_FILTER_MITCHELL_SIXTH     = 8,
        STBIR_FILTER_MITCHELL_NEG_SIXTH = 9,
        STBIR_FILTER_MITCHELL_NEG_THIRD = 10,
        STBIR_FILTER_LANCZOS4           = 11,
        STBIR_FILTER_LANCZOS5           = 12,
        STBIR_FILTER_MURATORI6          = 13,
        STBIR_FILTER_OTHER              = 14;

    public static final int
        STBIR_TYPE_UINT8            = 0,
        STBIR_TYPE_UINT8_SRGB       = 1,
        STBIR_TYPE_UINT8_SRGB_ALPHA = 2,
        STBIR_TYPE_UINT16           = 3,
        STBIR_TYPE_FLOAT            = 4,
        STBIR_TYPE_HALF_FLOAT       = 5;

    protected STBImageResize() {
        throw new UnsupportedOperationException();
    }

    // --- [ stbir_resize_uint8_srgb ] ---

    /** {@code unsigned char * stbir_resize_uint8_srgb(unsigned char const * input_pixels, int input_w, int input_h, stbir_int64 input_stride_in_bytes, unsigned char * output_pixels, int output_w, int output_h, stbir_int64 output_stride_in_bytes, stbir_pixel_layout pixel_type)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbir_resize_uint8_srgb(@NativeType("unsigned char const *") ByteBuffer input_pixels, int input_w, int input_h, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("unsigned char *") ByteBuffer output_pixels, int output_w, int output_h, @NativeType("stbir_int64") long output_stride_in_bytes, @NativeType("stbir_pixel_layout") int pixel_type) {
        int length = STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_type], output_stride_in_bytes, 1);
        if (CHECKS) {
            checkSafe(output_pixels, length);
        }
        var __result = $.resize_uint8_srgb(memAddress(input_pixels), input_w, input_h, input_stride_in_bytes, memAddressSafe(output_pixels), output_w, output_h, output_stride_in_bytes, pixel_type);
        return memByteBufferSafe(__result, length);
    }

    /** {@code unsigned char * stbir_resize_uint8_srgb(unsigned char const * input_pixels, int input_w, int input_h, stbir_int64 input_stride_in_bytes, unsigned char * output_pixels, int output_w, int output_h, stbir_int64 output_stride_in_bytes, stbir_pixel_layout pixel_type)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbir_resize_uint8_srgb(@NativeType("unsigned char const *") ByteBuffer input_pixels, int input_w, int input_h, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("unsigned char *") ByteBuffer output_pixels, int output_w, int output_h, @NativeType("stbir_int64") long output_stride_in_bytes, @NativeType("stbir_pixel_layout") int pixel_type, long length) {
        if (CHECKS) {
            checkSafe(output_pixels, length);
        }
        var __result = $.resize_uint8_srgb(memAddress(input_pixels), input_w, input_h, input_stride_in_bytes, memAddressSafe(output_pixels), output_w, output_h, output_stride_in_bytes, pixel_type);
        return memByteBufferSafe(__result, (int)length);
    }

    // --- [ stbir_resize_uint8_linear ] ---

    /** {@code unsigned char * stbir_resize_uint8_linear(unsigned char const * input_pixels, int input_w, int input_h, stbir_int64 input_stride_in_bytes, unsigned char * output_pixels, int output_w, int output_h, stbir_int64 output_stride_in_bytes, stbir_pixel_layout pixel_type)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbir_resize_uint8_linear(@NativeType("unsigned char const *") ByteBuffer input_pixels, int input_w, int input_h, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("unsigned char *") ByteBuffer output_pixels, int output_w, int output_h, @NativeType("stbir_int64") long output_stride_in_bytes, @NativeType("stbir_pixel_layout") int pixel_type) {
        int length = STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_type], output_stride_in_bytes, 1);
        if (CHECKS) {
            checkSafe(output_pixels, length);
        }
        var __result = $.resize_uint8_linear(memAddress(input_pixels), input_w, input_h, input_stride_in_bytes, memAddressSafe(output_pixels), output_w, output_h, output_stride_in_bytes, pixel_type);
        return memByteBufferSafe(__result, length);
    }

    /** {@code unsigned char * stbir_resize_uint8_linear(unsigned char const * input_pixels, int input_w, int input_h, stbir_int64 input_stride_in_bytes, unsigned char * output_pixels, int output_w, int output_h, stbir_int64 output_stride_in_bytes, stbir_pixel_layout pixel_type)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbir_resize_uint8_linear(@NativeType("unsigned char const *") ByteBuffer input_pixels, int input_w, int input_h, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("unsigned char *") ByteBuffer output_pixels, int output_w, int output_h, @NativeType("stbir_int64") long output_stride_in_bytes, @NativeType("stbir_pixel_layout") int pixel_type, long length) {
        if (CHECKS) {
            checkSafe(output_pixels, length);
        }
        var __result = $.resize_uint8_linear(memAddress(input_pixels), input_w, input_h, input_stride_in_bytes, memAddressSafe(output_pixels), output_w, output_h, output_stride_in_bytes, pixel_type);
        return memByteBufferSafe(__result, (int)length);
    }

    // --- [ stbir_resize_float_linear ] ---

    /** {@code float * stbir_resize_float_linear(float const * input_pixels, int input_w, int input_h, stbir_int64 input_stride_in_bytes, float * output_pixels, int output_w, int output_h, stbir_int64 output_stride_in_bytes, stbir_pixel_layout pixel_type)} */
    public static @Nullable @NativeType("float *") FloatBuffer stbir_resize_float_linear(@NativeType("float const *") FloatBuffer input_pixels, int input_w, int input_h, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("float *") FloatBuffer output_pixels, int output_w, int output_h, @NativeType("stbir_int64") long output_stride_in_bytes, @NativeType("stbir_pixel_layout") int pixel_type) {
        int length = STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_type], output_stride_in_bytes, Float.BYTES);
        if (CHECKS) {
            checkSafe(output_pixels, length);
        }
        var __result = $.resize_float_linear(memAddress(input_pixels), input_w, input_h, input_stride_in_bytes, memAddressSafe(output_pixels), output_w, output_h, output_stride_in_bytes, pixel_type);
        return memFloatBufferSafe(__result, length);
    }

    /** {@code float * stbir_resize_float_linear(float const * input_pixels, int input_w, int input_h, stbir_int64 input_stride_in_bytes, float * output_pixels, int output_w, int output_h, stbir_int64 output_stride_in_bytes, stbir_pixel_layout pixel_type)} */
    public static @Nullable @NativeType("float *") FloatBuffer stbir_resize_float_linear(@NativeType("float const *") FloatBuffer input_pixels, int input_w, int input_h, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("float *") FloatBuffer output_pixels, int output_w, int output_h, @NativeType("stbir_int64") long output_stride_in_bytes, @NativeType("stbir_pixel_layout") int pixel_type, long length) {
        if (CHECKS) {
            checkSafe(output_pixels, length);
        }
        var __result = $.resize_float_linear(memAddress(input_pixels), input_w, input_h, input_stride_in_bytes, memAddressSafe(output_pixels), output_w, output_h, output_stride_in_bytes, pixel_type);
        return memFloatBufferSafe(__result, (int)length);
    }

    // --- [ stbir_resize ] ---

    /** {@code void * stbir_resize(void const * input_pixels, int input_w, int input_h, stbir_int64 input_stride_in_bytes, void * output_pixels, int output_w, int output_h, stbir_int64 output_stride_in_bytes, stbir_pixel_layout pixel_layout, stbir_datatype data_type, stbir_edge edge, stbir_filter filter)} */
    public static @Nullable @NativeType("void *") ByteBuffer stbir_resize(@NativeType("void const *") ByteBuffer input_pixels, int input_w, int input_h, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("void *") ByteBuffer output_pixels, int output_w, int output_h, @NativeType("stbir_int64") long output_stride_in_bytes, @NativeType("stbir_pixel_layout") int pixel_layout, @NativeType("stbir_datatype") int data_type, @NativeType("stbir_edge") int edge, @NativeType("stbir_filter") int filter) {
        int length = STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_layout] * stbir_type_size[data_type], output_stride_in_bytes, 1);
        if (CHECKS) {
            checkSafe(output_pixels, length);
        }
        var __result = $.resize(memAddress(input_pixels), input_w, input_h, input_stride_in_bytes, memAddressSafe(output_pixels), output_w, output_h, output_stride_in_bytes, pixel_layout, data_type, edge, filter);
        return memByteBufferSafe(__result, length);
    }

    /** {@code void * stbir_resize(void const * input_pixels, int input_w, int input_h, stbir_int64 input_stride_in_bytes, void * output_pixels, int output_w, int output_h, stbir_int64 output_stride_in_bytes, stbir_pixel_layout pixel_layout, stbir_datatype data_type, stbir_edge edge, stbir_filter filter)} */
    public static @Nullable @NativeType("void *") ByteBuffer stbir_resize(@NativeType("void const *") ByteBuffer input_pixels, int input_w, int input_h, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("void *") ByteBuffer output_pixels, int output_w, int output_h, @NativeType("stbir_int64") long output_stride_in_bytes, @NativeType("stbir_pixel_layout") int pixel_layout, @NativeType("stbir_datatype") int data_type, @NativeType("stbir_edge") int edge, @NativeType("stbir_filter") int filter, long length) {
        if (CHECKS) {
            checkSafe(output_pixels, length);
        }
        var __result = $.resize(memAddress(input_pixels), input_w, input_h, input_stride_in_bytes, memAddressSafe(output_pixels), output_w, output_h, output_stride_in_bytes, pixel_layout, data_type, edge, filter);
        return memByteBufferSafe(__result, (int)length);
    }

    // --- [ stbir_resize_init ] ---

    /** {@code void stbir_resize_init(STBIR_RESIZE * resize, void const * input_pixels, int input_w, int input_h, stbir_int64 input_stride_in_bytes, void * output_pixels, int output_w, int output_h, stbir_int64 output_stride_in_bytes, stbir_pixel_layout pixel_layout, stbir_datatype data_type)} */
    public static void stbir_resize_init(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @NativeType("void const *") ByteBuffer input_pixels, int input_w, int input_h, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("void *") ByteBuffer output_pixels, int output_w, int output_h, @NativeType("stbir_int64") long output_stride_in_bytes, @NativeType("stbir_pixel_layout") int pixel_layout, @NativeType("stbir_datatype") int data_type) {
        if (CHECKS) {
            checkSafe(output_pixels, output_pixels == null ? 0 : STB.requiredElements(output_pixels, output_w, output_h, stbir_pixel_layout_channels[pixel_layout] * stbir_type_size[data_type], output_stride_in_bytes, 1));
        }
        $.resize_init(resize.address(), memAddress(input_pixels), input_w, input_h, input_stride_in_bytes, memAddressSafe(output_pixels), output_w, output_h, output_stride_in_bytes, pixel_layout, data_type);
    }

    // --- [ stbir_set_datatypes ] ---

    /** {@code void stbir_set_datatypes(STBIR_RESIZE * resize, stbir_datatype input_type, stbir_datatype output_type)} */
    public static void stbir_set_datatypes(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @NativeType("stbir_datatype") int input_type, @NativeType("stbir_datatype") int output_type) {
        $.set_datatypes(resize.address(), input_type, output_type);
    }

    // --- [ stbir_set_pixel_callbacks ] ---

    /** {@code void stbir_set_pixel_callbacks(STBIR_RESIZE * resize, stbir_input_callback * input_cb, stbir_output_callback * output_cb)} */
    public static void stbir_set_pixel_callbacks(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @Nullable @NativeType("stbir_input_callback *") STBIRInputCallback input_cb, @Nullable @NativeType("stbir_output_callback *") STBIROutputCallback output_cb) {
        $.set_pixel_callbacks(resize.address(), memAddressSafe(input_cb), memAddressSafe(output_cb));
    }

    // --- [ stbir_set_user_data ] ---

    /** {@code void stbir_set_user_data(STBIR_RESIZE * resize, void * user_data)} */
    public static void stbir_set_user_data(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @NativeType("void *") long user_data) {
        $.set_user_data(resize.address(), user_data);
    }

    // --- [ stbir_set_buffer_ptrs ] ---

    /** {@code void stbir_set_buffer_ptrs(STBIR_RESIZE * resize, void const * input_pixels, stbir_int64 input_stride_in_bytes, void * output_pixels, stbir_int64 output_stride_in_bytes)} */
    public static void stbir_set_buffer_ptrs(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @NativeType("void const *") ByteBuffer input_pixels, @NativeType("stbir_int64") long input_stride_in_bytes, @Nullable @NativeType("void *") ByteBuffer output_pixels, @NativeType("stbir_int64") long output_stride_in_bytes) {
        $.set_buffer_ptrs(resize.address(), memAddress(input_pixels), input_stride_in_bytes, memAddressSafe(output_pixels), output_stride_in_bytes);
    }

    // --- [ stbir_set_pixel_layouts ] ---

    /** {@code int stbir_set_pixel_layouts(STBIR_RESIZE * resize, stbir_pixel_layout input_pixel_layout, stbir_pixel_layout output_pixel_layout)} */
    public static int stbir_set_pixel_layouts(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @NativeType("stbir_pixel_layout") int input_pixel_layout, @NativeType("stbir_pixel_layout") int output_pixel_layout) {
        return $.set_pixel_layouts(resize.address(), input_pixel_layout, output_pixel_layout);
    }

    // --- [ stbir_set_edgemodes ] ---

    /** {@code int stbir_set_edgemodes(STBIR_RESIZE * resize, stbir_edge horizontal_edge, stbir_edge vertical_edge)} */
    public static int stbir_set_edgemodes(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @NativeType("stbir_edge") int horizontal_edge, @NativeType("stbir_edge") int vertical_edge) {
        return $.set_edgemodes(resize.address(), horizontal_edge, vertical_edge);
    }

    // --- [ stbir_set_filters ] ---

    /** {@code int stbir_set_filters(STBIR_RESIZE * resize, stbir_filter horizontal_filter, stbir_filter vertical_filter)} */
    public static int stbir_set_filters(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @NativeType("stbir_filter") int horizontal_filter, @NativeType("stbir_filter") int vertical_filter) {
        return $.set_filters(resize.address(), horizontal_filter, vertical_filter);
    }

    // --- [ stbir_set_filter_callbacks_new ] ---

    /** {@code int stbir_set_filter_callbacks_new(STBIR_RESIZE * resize, stbir__kernel_callback_new * horizontal_filter, stbir__support_callback_new * horizontal_support, stbir__radius_callback_new * horizontal_radius, stbir__kernel_callback_new * vertical_filter, stbir__support_callback_new * vertical_support, stbir__radius_callback_new * vertical_radius)} */
    public static int stbir_set_filter_callbacks_new(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew horizontal_filter, @Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew horizontal_support, @Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew horizontal_radius, @Nullable @NativeType("stbir__kernel_callback_new *") STBIRKernelCallbackNew vertical_filter, @Nullable @NativeType("stbir__support_callback_new *") STBIRSupportCallbackNew vertical_support, @Nullable @NativeType("stbir__radius_callback_new *") STBIRRadiusCallbackNew vertical_radius) {
        return $.set_filter_callbacks_new(resize.address(), memAddressSafe(horizontal_filter), memAddressSafe(horizontal_support), memAddressSafe(horizontal_radius), memAddressSafe(vertical_filter), memAddressSafe(vertical_support), memAddressSafe(vertical_radius));
    }

    // --- [ stbir_set_filter_callbacks ] ---

    /** {@code int stbir_set_filter_callbacks(STBIR_RESIZE * resize, stbir__kernel_callback * horizontal_filter, stbir__support_callback * horizontal_support, stbir__kernel_callback * vertical_filter, stbir__support_callback * vertical_support)} */
    public static int stbir_set_filter_callbacks(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback horizontal_filter, @Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback horizontal_support, @Nullable @NativeType("stbir__kernel_callback *") STBIRKernelCallback vertical_filter, @Nullable @NativeType("stbir__support_callback *") STBIRSupportCallback vertical_support) {
        return $.set_filter_callbacks(resize.address(), memAddressSafe(horizontal_filter), memAddressSafe(horizontal_support), memAddressSafe(vertical_filter), memAddressSafe(vertical_support));
    }

    // --- [ stbir_set_pixel_subrect ] ---

    /** {@code int stbir_set_pixel_subrect(STBIR_RESIZE * resize, int subx, int suby, int subw, int subh)} */
    public static int stbir_set_pixel_subrect(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, int subx, int suby, int subw, int subh) {
        return $.set_pixel_subrect(resize.address(), subx, suby, subw, subh);
    }

    // --- [ stbir_set_input_subrect ] ---

    /** {@code int stbir_set_input_subrect(STBIR_RESIZE * resize, stbir_real s0, stbir_real t0, stbir_real s1, stbir_real t1)} */
    public static int stbir_set_input_subrect(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @NativeType("stbir_real") double s0, @NativeType("stbir_real") double t0, @NativeType("stbir_real") double s1, @NativeType("stbir_real") double t1) {
        return $.set_input_subrect(resize.address(), s0, t0, s1, t1);
    }

    // --- [ stbir_set_output_pixel_subrect ] ---

    /** {@code int stbir_set_output_pixel_subrect(STBIR_RESIZE * resize, int subx, int suby, int subw, int subh)} */
    public static int stbir_set_output_pixel_subrect(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, int subx, int suby, int subw, int subh) {
        return $.set_output_pixel_subrect(resize.address(), subx, suby, subw, subh);
    }

    // --- [ stbir_set_non_pm_alpha_speed_over_quality ] ---

    /** {@code int stbir_set_non_pm_alpha_speed_over_quality(STBIR_RESIZE * resize, int non_pma_alpha_speed_over_quality)} */
    public static int stbir_set_non_pm_alpha_speed_over_quality(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, @NativeType("int") boolean non_pma_alpha_speed_over_quality) {
        return $.set_non_pm_alpha_speed_over_quality(resize.address(), non_pma_alpha_speed_over_quality);
    }

    // --- [ stbir_build_samplers ] ---

    /** {@code int stbir_build_samplers(STBIR_RESIZE * resize)} */
    public static int stbir_build_samplers(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize) {
        return $.build_samplers(resize.address());
    }

    // --- [ stbir_free_samplers ] ---

    /** {@code void stbir_free_samplers(STBIR_RESIZE * resize)} */
    public static void stbir_free_samplers(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize) {
        $.free_samplers(resize.address());
    }

    // --- [ stbir_resize_extended ] ---

    /** {@code int stbir_resize_extended(STBIR_RESIZE * resize)} */
    public static int stbir_resize_extended(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize) {
        return $.resize_extended(resize.address());
    }

    // --- [ stbir_build_samplers_with_splits ] ---

    /** {@code int stbir_build_samplers_with_splits(STBIR_RESIZE * resize, int try_splits)} */
    public static int stbir_build_samplers_with_splits(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, int try_splits) {
        return $.build_samplers_with_splits(resize.address(), try_splits);
    }

    // --- [ stbir_resize_extended_split ] ---

    /** {@code int stbir_resize_extended_split(STBIR_RESIZE * resize, int split_start, int split_count)} */
    public static int stbir_resize_extended_split(@NativeType("STBIR_RESIZE *") STBIR_RESIZE resize, int split_start, int split_count) {
        return $.resize_extended_split(resize.address(), split_start, split_count);
    }

    private static final int[] stbir_pixel_layout_channels = {
        3, 1, 2, 3, 4,
        4, 4, 4, 4, 2, 2,
        4, 4, 4, 4, 2, 2,
    };

    private static final int[] stbir_type_size = {
        1, 1, 1, 2, 4, 2
    };

}