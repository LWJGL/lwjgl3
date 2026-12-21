/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class STBImage {

    public static final Binding $ = ffmGenerate(Binding.class, STB.LIBRARY_CONFIG);

    @FFMPrefix("stbi_")
    public interface Binding {
        @FFMPointer long load(@FFMPointer long filename, @FFMPointer long x, @FFMPointer long y, @FFMPointer long channels_in_file, int desired_channels);
        @FFMPointer long load_from_memory(@FFMPointer long buffer, int len, @FFMPointer long x, @FFMPointer long y, @FFMPointer long channels_in_file, int desired_channels);
        @FFMPointer long load_from_callbacks(@FFMPointer long clbk, @FFMNullable @FFMPointer long user, @FFMPointer long x, @FFMPointer long y, @FFMPointer long channels_in_file, int desired_channels);
        @FFMPointer long load_gif_from_memory(@FFMPointer long buffer, int len, @FFMPointer long delays, @FFMPointer long x, @FFMPointer long y, @FFMPointer long z, @FFMPointer long channels_in_file, int desired_channels);
        @FFMPointer long load_16(@FFMPointer long filename, @FFMPointer long x, @FFMPointer long y, @FFMPointer long channels_in_file, int desired_channels);
        @FFMPointer long load_16_from_memory(@FFMPointer long buffer, int len, @FFMPointer long x, @FFMPointer long y, @FFMPointer long channels_in_file, int desired_channels);
        @FFMPointer long load_16_from_callbacks(@FFMPointer long clbk, @FFMNullable @FFMPointer long user, @FFMPointer long x, @FFMPointer long y, @FFMPointer long channels_in_file, int desired_channels);
        @FFMPointer long loadf(@FFMPointer long filename, @FFMPointer long x, @FFMPointer long y, @FFMPointer long channels_in_file, int desired_channels);
        @FFMPointer long loadf_from_memory(@FFMPointer long buffer, int len, @FFMPointer long x, @FFMPointer long y, @FFMPointer long channels_in_file, int desired_channels);
        @FFMPointer long loadf_from_callbacks(@FFMPointer long clbk, @FFMNullable @FFMPointer long user, @FFMPointer long x, @FFMPointer long y, @FFMPointer long channels_in_file, int desired_channels);
        void hdr_to_ldr_gamma(float gamma);
        void hdr_to_ldr_scale(float scale);
        void ldr_to_hdr_gamma(float gamma);
        void ldr_to_hdr_scale(float scale);
        @FFMBooleanInt boolean is_hdr(@FFMPointer long filename);
        @FFMBooleanInt boolean is_hdr_from_memory(@FFMPointer long buffer, int len);
        @FFMBooleanInt boolean is_hdr_from_callbacks(@FFMPointer long clbk, @FFMNullable @FFMPointer long user);
        @FFMPointer long failure_reason();
        void image_free(@FFMPointer long retval_from_stbi_load);
        @FFMBooleanInt boolean info(@FFMPointer long filename, @FFMPointer long x, @FFMPointer long y, @FFMPointer long comp);
        @FFMBooleanInt boolean info_from_memory(@FFMPointer long buffer, int len, @FFMPointer long x, @FFMPointer long y, @FFMPointer long comp);
        @FFMBooleanInt boolean info_from_callbacks(@FFMPointer long clbk, @FFMNullable @FFMPointer long user, @FFMPointer long x, @FFMPointer long y, @FFMPointer long comp);
        @FFMByValue STBIInfoRes.FFM info2(SegmentAllocator __allocator, @FFMPointer long filename);
        @FFMByValue STBIInfoRes.FFM info2_from_memory(SegmentAllocator __allocator, @FFMPointer long buffer, int len);
        @FFMByValue STBIInfoRes.FFM info2_from_callbacks(SegmentAllocator __allocator, @FFMPointer long clbk, @FFMNullable @FFMPointer long user);
        @FFMBooleanInt boolean is_16_bit(@FFMPointer long filename);
        @FFMBooleanInt boolean is_16_bit_from_memory(@FFMPointer long buffer, int len);
        @FFMBooleanInt boolean is_16_bit_from_callbacks(@FFMPointer long clbk, @FFMNullable @FFMPointer long user);
        void set_unpremultiply_on_load(@FFMBooleanInt boolean flag_true_if_should_unpremultiply);
        void convert_iphone_png_to_rgb(@FFMBooleanInt boolean flag_true_if_should_convert);
        void set_flip_vertically_on_load(@FFMBooleanInt boolean flag_true_if_should_flip);
        void set_unpremultiply_on_load_thread(@FFMBooleanInt boolean flag_true_if_should_unpremultiply);
        void convert_iphone_png_to_rgb_thread(@FFMBooleanInt boolean flag_true_if_should_convert);
        void set_flip_vertically_on_load_thread(int flag_true_if_should_flip);
        @FFMPointer long zlib_decode_malloc_guesssize(@FFMPointer long buffer, int len, int initial_size, @FFMPointer long outlen);
        @FFMPointer long zlib_decode_malloc_guesssize_headerflag(@FFMPointer long buffer, int len, int initial_size, @FFMPointer long outlen, @FFMBooleanInt boolean parse_header);
        @FFMPointer long zlib_decode_malloc(@FFMPointer long buffer, int len, @FFMPointer long outlen);
        int zlib_decode_buffer(@FFMPointer long obuffer, int olen, @FFMPointer long ibuffer, int ilen);
        @FFMPointer long zlib_decode_noheader_malloc(@FFMPointer long buffer, int len, @FFMPointer long outlen);
        int zlib_decode_noheader_buffer(@FFMPointer long obuffer, int olen, @FFMPointer long ibuffer, int ilen);
    }

    public static final int
        STBI_default    = 0,
        STBI_grey       = 1,
        STBI_grey_alpha = 2,
        STBI_rgb        = 3,
        STBI_rgb_alpha  = 4;

    public static final int
        STBI_type_unsupported = 0,
        STBI_type_jpeg        = 1,
        STBI_type_png         = 2,
        STBI_type_gif         = 3,
        STBI_type_bmp         = 4,
        STBI_type_psd         = 5,
        STBI_type_pnm         = 6,
        STBI_type_hdr         = 7,
        STBI_type_tga         = 8;

    protected STBImage() {
        throw new UnsupportedOperationException();
    }

    // --- [ stbi_load ] ---

    /** {@code stbi_uc * stbi_load(char const * filename, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("stbi_uc *") ByteBuffer stbi_load(@NativeType("char const *") ByteBuffer filename, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            checkNT1(filename);
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var __result = $.load(memAddress(filename), memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
        return memByteBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    /** {@code stbi_uc * stbi_load(char const * filename, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("stbi_uc *") ByteBuffer stbi_load(@NativeType("char const *") CharSequence filename, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            var __result = $.load(filenameEncoded, memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
            return memByteBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_load_from_memory ] ---

    /** {@code stbi_uc * stbi_load_from_memory(stbi_uc const * buffer, int len, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("stbi_uc *") ByteBuffer stbi_load_from_memory(@NativeType("stbi_uc const *") ByteBuffer buffer, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var __result = $.load_from_memory(memAddress(buffer), buffer.remaining(), memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
        return memByteBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    // --- [ stbi_load_from_callbacks ] ---

    /** {@code stbi_uc * stbi_load_from_callbacks(stbi_io_callbacks const * clbk, void * user, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static long nstbi_load_from_callbacks(long clbk, long user, long x, long y, long channels_in_file, int desired_channels) {
        if (CHECKS) {
            STBIIOCallbacks.validate(clbk);
        }
        return $.load_from_callbacks(clbk, user, x, y, channels_in_file, desired_channels);
    }

    /** {@code stbi_uc * stbi_load_from_callbacks(stbi_io_callbacks const * clbk, void * user, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("stbi_uc *") ByteBuffer stbi_load_from_callbacks(@NativeType("stbi_io_callbacks const *") STBIIOCallbacks clbk, @NativeType("void *") long user, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var __result = nstbi_load_from_callbacks(clbk.address(), user, memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
        return memByteBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    // --- [ stbi_load_gif_from_memory ] ---

    /** {@code stbi_uc * stbi_load_gif_from_memory(stbi_uc const * buffer, int len, int ** delays, int * x, int * y, int * z, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("stbi_uc *") ByteBuffer stbi_load_gif_from_memory(@NativeType("stbi_uc const *") ByteBuffer buffer, @NativeType("int **") PointerBuffer delays, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer z, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(delays, 1);
            check(x, 1);
            check(y, 1);
            check(z, 1);
            check(channels_in_file, 1);
        }
        var __result = $.load_gif_from_memory(memAddress(buffer), buffer.remaining(), memAddress(delays), memAddress(x), memAddress(y), memAddress(z), memAddress(channels_in_file), desired_channels);
        return memByteBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * z.get(z.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    // --- [ stbi_load_16 ] ---

    /** {@code stbi_us * stbi_load_16(char const * filename, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("stbi_us *") ShortBuffer stbi_load_16(@NativeType("char const *") ByteBuffer filename, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            checkNT1(filename);
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var __result = $.load_16(memAddress(filename), memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
        return memShortBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    /** {@code stbi_us * stbi_load_16(char const * filename, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("stbi_us *") ShortBuffer stbi_load_16(@NativeType("char const *") CharSequence filename, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            var __result = $.load_16(filenameEncoded, memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
            return memShortBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_load_16_from_memory ] ---

    /** {@code stbi_us * stbi_load_16_from_memory(stbi_uc const * buffer, int len, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("stbi_us *") ShortBuffer stbi_load_16_from_memory(@NativeType("stbi_uc const *") ByteBuffer buffer, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var __result = $.load_16_from_memory(memAddress(buffer), buffer.remaining(), memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
        return memShortBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    // --- [ stbi_load_16_from_callbacks ] ---

    /** {@code stbi_us * stbi_load_16_from_callbacks(stbi_io_callbacks const * clbk, void * user, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static long nstbi_load_16_from_callbacks(long clbk, long user, long x, long y, long channels_in_file, int desired_channels) {
        if (CHECKS) {
            STBIIOCallbacks.validate(clbk);
        }
        return $.load_16_from_callbacks(clbk, user, x, y, channels_in_file, desired_channels);
    }

    /** {@code stbi_us * stbi_load_16_from_callbacks(stbi_io_callbacks const * clbk, void * user, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("stbi_us *") ShortBuffer stbi_load_16_from_callbacks(@NativeType("stbi_io_callbacks const *") STBIIOCallbacks clbk, @NativeType("void *") long user, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var __result = nstbi_load_16_from_callbacks(clbk.address(), user, memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
        return memShortBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    // --- [ stbi_loadf ] ---

    /** {@code float * stbi_loadf(char const * filename, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("float *") FloatBuffer stbi_loadf(@NativeType("char const *") ByteBuffer filename, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            checkNT1(filename);
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var __result = $.loadf(memAddress(filename), memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
        return memFloatBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    /** {@code float * stbi_loadf(char const * filename, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("float *") FloatBuffer stbi_loadf(@NativeType("char const *") CharSequence filename, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            var __result = $.loadf(filenameEncoded, memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
            return memFloatBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_loadf_from_memory ] ---

    /** {@code float * stbi_loadf_from_memory(stbi_uc const * buffer, int len, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("float *") FloatBuffer stbi_loadf_from_memory(@NativeType("stbi_uc const *") ByteBuffer buffer, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var __result = $.loadf_from_memory(memAddress(buffer), buffer.remaining(), memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
        return memFloatBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    // --- [ stbi_loadf_from_callbacks ] ---

    /** {@code float * stbi_loadf_from_callbacks(stbi_io_callbacks const * clbk, void * user, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static long nstbi_loadf_from_callbacks(long clbk, long user, long x, long y, long channels_in_file, int desired_channels) {
        if (CHECKS) {
            STBIIOCallbacks.validate(clbk);
        }
        return $.loadf_from_callbacks(clbk, user, x, y, channels_in_file, desired_channels);
    }

    /** {@code float * stbi_loadf_from_callbacks(stbi_io_callbacks const * clbk, void * user, int * x, int * y, int * channels_in_file, int desired_channels)} */
    public static @Nullable @NativeType("float *") FloatBuffer stbi_loadf_from_callbacks(@NativeType("stbi_io_callbacks const *") STBIIOCallbacks clbk, @NativeType("void *") long user, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer channels_in_file, int desired_channels) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(channels_in_file, 1);
        }
        var __result = nstbi_loadf_from_callbacks(clbk.address(), user, memAddress(x), memAddress(y), memAddress(channels_in_file), desired_channels);
        return memFloatBufferSafe(__result, x.get(x.position()) * y.get(y.position()) * (desired_channels != 0 ? desired_channels : channels_in_file.get(channels_in_file.position())));
    }

    // --- [ stbi_hdr_to_ldr_gamma ] ---

    /** {@code void stbi_hdr_to_ldr_gamma(float gamma)} */
    public static void stbi_hdr_to_ldr_gamma(float gamma) {
        $.hdr_to_ldr_gamma(gamma);
    }

    // --- [ stbi_hdr_to_ldr_scale ] ---

    /** {@code void stbi_hdr_to_ldr_scale(float scale)} */
    public static void stbi_hdr_to_ldr_scale(float scale) {
        $.hdr_to_ldr_scale(scale);
    }

    // --- [ stbi_ldr_to_hdr_gamma ] ---

    /** {@code void stbi_ldr_to_hdr_gamma(float gamma)} */
    public static void stbi_ldr_to_hdr_gamma(float gamma) {
        $.ldr_to_hdr_gamma(gamma);
    }

    // --- [ stbi_ldr_to_hdr_scale ] ---

    /** {@code void stbi_ldr_to_hdr_scale(float scale)} */
    public static void stbi_ldr_to_hdr_scale(float scale) {
        $.ldr_to_hdr_scale(scale);
    }

    // --- [ stbi_is_hdr ] ---

    /** {@code int stbi_is_hdr(char const * filename)} */
    public static @NativeType("int") boolean stbi_is_hdr(@NativeType("char const *") ByteBuffer filename) {
        if (CHECKS) {
            checkNT1(filename);
        }
        return $.is_hdr(memAddress(filename));
    }

    /** {@code int stbi_is_hdr(char const * filename)} */
    public static @NativeType("int") boolean stbi_is_hdr(@NativeType("char const *") CharSequence filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.is_hdr(filenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_is_hdr_from_memory ] ---

    /** {@code int stbi_is_hdr_from_memory(stbi_uc const * buffer, int len)} */
    public static @NativeType("int") boolean stbi_is_hdr_from_memory(@NativeType("stbi_uc const *") ByteBuffer buffer) {
        return $.is_hdr_from_memory(memAddress(buffer), buffer.remaining());
    }

    // --- [ stbi_is_hdr_from_callbacks ] ---

    /** {@code int stbi_is_hdr_from_callbacks(stbi_io_callbacks const * clbk, void * user)} */
    public static int nstbi_is_hdr_from_callbacks(long clbk, long user) {
        if (CHECKS) {
            STBIIOCallbacks.validate(clbk);
        }
        return $.is_hdr_from_callbacks(clbk, user) ? 1 : 0;
    }

    /** {@code int stbi_is_hdr_from_callbacks(stbi_io_callbacks const * clbk, void * user)} */
    public static @NativeType("int") boolean stbi_is_hdr_from_callbacks(@NativeType("stbi_io_callbacks const *") STBIIOCallbacks clbk, @NativeType("void *") long user) {
        return nstbi_is_hdr_from_callbacks(clbk.address(), user) != 0;
    }

    // --- [ stbi_failure_reason ] ---

    /** {@code char const * stbi_failure_reason(void)} */
    public static @Nullable @NativeType("char const *") String stbi_failure_reason() {
        var __result = $.failure_reason();
        return memASCIISafe(__result);
    }

    // --- [ stbi_image_free ] ---

    /** {@code void stbi_image_free(void * retval_from_stbi_load)} */
    public static void stbi_image_free(@NativeType("void *") ByteBuffer retval_from_stbi_load) {
        $.image_free(memAddress(retval_from_stbi_load));
    }

    /** {@code void stbi_image_free(void * retval_from_stbi_load)} */
    public static void stbi_image_free(@NativeType("void *") ShortBuffer retval_from_stbi_load) {
        $.image_free(memAddress(retval_from_stbi_load));
    }

    /** {@code void stbi_image_free(void * retval_from_stbi_load)} */
    public static void stbi_image_free(@NativeType("void *") FloatBuffer retval_from_stbi_load) {
        $.image_free(memAddress(retval_from_stbi_load));
    }

    // --- [ stbi_info ] ---

    /** {@code int stbi_info(char const * filename, int * x, int * y, int * comp)} */
    public static @NativeType("int") boolean stbi_info(@NativeType("char const *") ByteBuffer filename, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer comp) {
        if (CHECKS) {
            checkNT1(filename);
            check(x, 1);
            check(y, 1);
            check(comp, 1);
        }
        return $.info(memAddress(filename), memAddress(x), memAddress(y), memAddress(comp));
    }

    /** {@code int stbi_info(char const * filename, int * x, int * y, int * comp)} */
    public static @NativeType("int") boolean stbi_info(@NativeType("char const *") CharSequence filename, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer comp) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(comp, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.info(filenameEncoded, memAddress(x), memAddress(y), memAddress(comp));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_info_from_memory ] ---

    /** {@code int stbi_info_from_memory(stbi_uc const * buffer, int len, int * x, int * y, int * comp)} */
    public static @NativeType("int") boolean stbi_info_from_memory(@NativeType("stbi_uc const *") ByteBuffer buffer, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer comp) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(comp, 1);
        }
        return $.info_from_memory(memAddress(buffer), buffer.remaining(), memAddress(x), memAddress(y), memAddress(comp));
    }

    // --- [ stbi_info_from_callbacks ] ---

    /** {@code int stbi_info_from_callbacks(stbi_io_callbacks const * clbk, void * user, int * x, int * y, int * comp)} */
    public static int nstbi_info_from_callbacks(long clbk, long user, long x, long y, long comp) {
        if (CHECKS) {
            STBIIOCallbacks.validate(clbk);
        }
        return $.info_from_callbacks(clbk, user, x, y, comp) ? 1 : 0;
    }

    /** {@code int stbi_info_from_callbacks(stbi_io_callbacks const * clbk, void * user, int * x, int * y, int * comp)} */
    public static @NativeType("int") boolean stbi_info_from_callbacks(@NativeType("stbi_io_callbacks const *") STBIIOCallbacks clbk, @NativeType("void *") long user, @NativeType("int *") IntBuffer x, @NativeType("int *") IntBuffer y, @NativeType("int *") IntBuffer comp) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
            check(comp, 1);
        }
        return nstbi_info_from_callbacks(clbk.address(), user, memAddress(x), memAddress(y), memAddress(comp)) != 0;
    }

    // --- [ stbi_info2 ] ---

    /** {@code stbi_info_res stbi_info2(char const * filename)} */
    public static void nstbi_info2(long filename, long __result) {
        $.info2((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), filename);
    }

    /** {@code stbi_info_res stbi_info2(char const * filename)} */
    public static @NativeType("stbi_info_res") STBIInfoRes stbi_info2(@NativeType("char const *") ByteBuffer filename, @NativeType("stbi_info_res") STBIInfoRes __result) {
        if (CHECKS) {
            checkNT1(filename);
        }
        nstbi_info2(memAddress(filename), __result.address());
        return __result;
    }

    /** {@code stbi_info_res stbi_info2(char const * filename)} */
    public static @NativeType("stbi_info_res") STBIInfoRes stbi_info2(@NativeType("char const *") CharSequence filename, @NativeType("stbi_info_res") STBIInfoRes __result) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            nstbi_info2(filenameEncoded, __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_info2_from_memory ] ---

    /** {@code stbi_info_res stbi_info2_from_memory(stbi_uc const * buffer, int len)} */
    public static void nstbi_info2_from_memory(long buffer, int len, long __result) {
        $.info2_from_memory((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), buffer, len);
    }

    /** {@code stbi_info_res stbi_info2_from_memory(stbi_uc const * buffer, int len)} */
    public static @NativeType("stbi_info_res") STBIInfoRes stbi_info2_from_memory(@NativeType("stbi_uc const *") ByteBuffer buffer, @NativeType("stbi_info_res") STBIInfoRes __result) {
        nstbi_info2_from_memory(memAddress(buffer), buffer.remaining(), __result.address());
        return __result;
    }

    // --- [ stbi_info2_from_callbacks ] ---

    /** {@code stbi_info_res stbi_info2_from_callbacks(stbi_io_callbacks const * clbk, void * user)} */
    public static void nstbi_info2_from_callbacks(long clbk, long user, long __result) {
        if (CHECKS) {
            STBIIOCallbacks.validate(clbk);
        }
        $.info2_from_callbacks((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), clbk, user);
    }

    /** {@code stbi_info_res stbi_info2_from_callbacks(stbi_io_callbacks const * clbk, void * user)} */
    public static @NativeType("stbi_info_res") STBIInfoRes stbi_info2_from_callbacks(@NativeType("stbi_io_callbacks const *") STBIIOCallbacks clbk, @NativeType("void *") long user, @NativeType("stbi_info_res") STBIInfoRes __result) {
        nstbi_info2_from_callbacks(clbk.address(), user, __result.address());
        return __result;
    }

    // --- [ stbi_is_16_bit ] ---

    /** {@code int stbi_is_16_bit(char const * filename)} */
    public static @NativeType("int") boolean stbi_is_16_bit(@NativeType("char const *") ByteBuffer filename) {
        if (CHECKS) {
            checkNT1(filename);
        }
        return $.is_16_bit(memAddress(filename));
    }

    /** {@code int stbi_is_16_bit(char const * filename)} */
    public static @NativeType("int") boolean stbi_is_16_bit(@NativeType("char const *") CharSequence filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.is_16_bit(filenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_is_16_bit_from_memory ] ---

    /** {@code int stbi_is_16_bit_from_memory(stbi_uc const * buffer, int len)} */
    public static @NativeType("int") boolean stbi_is_16_bit_from_memory(@NativeType("stbi_uc const *") ByteBuffer buffer) {
        return $.is_16_bit_from_memory(memAddress(buffer), buffer.remaining());
    }

    // --- [ stbi_is_16_bit_from_callbacks ] ---

    /** {@code int stbi_is_16_bit_from_callbacks(stbi_io_callbacks const * clbk, void * user)} */
    public static int nstbi_is_16_bit_from_callbacks(long clbk, long user) {
        if (CHECKS) {
            STBIIOCallbacks.validate(clbk);
        }
        return $.is_16_bit_from_callbacks(clbk, user) ? 1 : 0;
    }

    /** {@code int stbi_is_16_bit_from_callbacks(stbi_io_callbacks const * clbk, void * user)} */
    public static @NativeType("int") boolean stbi_is_16_bit_from_callbacks(@NativeType("stbi_io_callbacks const *") STBIIOCallbacks clbk, @NativeType("void *") long user) {
        return nstbi_is_16_bit_from_callbacks(clbk.address(), user) != 0;
    }

    // --- [ stbi_set_unpremultiply_on_load ] ---

    /** {@code void stbi_set_unpremultiply_on_load(int flag_true_if_should_unpremultiply)} */
    public static void stbi_set_unpremultiply_on_load(@NativeType("int") boolean flag_true_if_should_unpremultiply) {
        $.set_unpremultiply_on_load(flag_true_if_should_unpremultiply);
    }

    // --- [ stbi_convert_iphone_png_to_rgb ] ---

    /** {@code void stbi_convert_iphone_png_to_rgb(int flag_true_if_should_convert)} */
    public static void stbi_convert_iphone_png_to_rgb(@NativeType("int") boolean flag_true_if_should_convert) {
        $.convert_iphone_png_to_rgb(flag_true_if_should_convert);
    }

    // --- [ stbi_set_flip_vertically_on_load ] ---

    /** {@code void stbi_set_flip_vertically_on_load(int flag_true_if_should_flip)} */
    public static void stbi_set_flip_vertically_on_load(@NativeType("int") boolean flag_true_if_should_flip) {
        $.set_flip_vertically_on_load(flag_true_if_should_flip);
    }

    // --- [ stbi_set_unpremultiply_on_load_thread ] ---

    /** {@code void stbi_set_unpremultiply_on_load_thread(int flag_true_if_should_unpremultiply)} */
    public static void stbi_set_unpremultiply_on_load_thread(@NativeType("int") boolean flag_true_if_should_unpremultiply) {
        $.set_unpremultiply_on_load_thread(flag_true_if_should_unpremultiply);
    }

    // --- [ stbi_convert_iphone_png_to_rgb_thread ] ---

    /** {@code void stbi_convert_iphone_png_to_rgb_thread(int flag_true_if_should_convert)} */
    public static void stbi_convert_iphone_png_to_rgb_thread(@NativeType("int") boolean flag_true_if_should_convert) {
        $.convert_iphone_png_to_rgb_thread(flag_true_if_should_convert);
    }

    // --- [ stbi_set_flip_vertically_on_load_thread ] ---

    /** {@code void stbi_set_flip_vertically_on_load_thread(int flag_true_if_should_flip)} */
    public static void stbi_set_flip_vertically_on_load_thread(int flag_true_if_should_flip) {
        $.set_flip_vertically_on_load_thread(flag_true_if_should_flip);
    }

    // --- [ stbi_zlib_decode_malloc_guesssize ] ---

    /** {@code char * stbi_zlib_decode_malloc_guesssize(char const * buffer, int len, int initial_size, int * outlen)} */
    public static @Nullable @NativeType("char *") ByteBuffer stbi_zlib_decode_malloc_guesssize(@NativeType("char const *") ByteBuffer buffer, int initial_size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var outlen = stack.callocInt(1);
            var __result = $.zlib_decode_malloc_guesssize(memAddress(buffer), buffer.remaining(), initial_size, memAddress(outlen));
            return memByteBufferSafe(__result, outlen.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_zlib_decode_malloc_guesssize_headerflag ] ---

    /** {@code char * stbi_zlib_decode_malloc_guesssize_headerflag(char const * buffer, int len, int initial_size, int * outlen, int parse_header)} */
    public static @Nullable @NativeType("char *") ByteBuffer stbi_zlib_decode_malloc_guesssize_headerflag(@NativeType("char const *") ByteBuffer buffer, int initial_size, @NativeType("int") boolean parse_header) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var outlen = stack.callocInt(1);
            var __result = $.zlib_decode_malloc_guesssize_headerflag(memAddress(buffer), buffer.remaining(), initial_size, memAddress(outlen), parse_header);
            return memByteBufferSafe(__result, outlen.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_zlib_decode_malloc ] ---

    /** {@code char * stbi_zlib_decode_malloc(char const * buffer, int len, int * outlen)} */
    public static @Nullable @NativeType("char *") ByteBuffer stbi_zlib_decode_malloc(@NativeType("char const *") ByteBuffer buffer) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var outlen = stack.callocInt(1);
            var __result = $.zlib_decode_malloc(memAddress(buffer), buffer.remaining(), memAddress(outlen));
            return memByteBufferSafe(__result, outlen.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_zlib_decode_buffer ] ---

    /** {@code int stbi_zlib_decode_buffer(char * obuffer, int olen, char const * ibuffer, int ilen)} */
    public static int stbi_zlib_decode_buffer(@NativeType("char *") ByteBuffer obuffer, @NativeType("char const *") ByteBuffer ibuffer) {
        return $.zlib_decode_buffer(memAddress(obuffer), obuffer.remaining(), memAddress(ibuffer), ibuffer.remaining());
    }

    // --- [ stbi_zlib_decode_noheader_malloc ] ---

    /** {@code char * stbi_zlib_decode_noheader_malloc(char const * buffer, int len, int * outlen)} */
    public static @Nullable @NativeType("char *") ByteBuffer stbi_zlib_decode_noheader_malloc(@NativeType("char const *") ByteBuffer buffer) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var outlen = stack.callocInt(1);
            var __result = $.zlib_decode_noheader_malloc(memAddress(buffer), buffer.remaining(), memAddress(outlen));
            return memByteBufferSafe(__result, outlen.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_zlib_decode_noheader_buffer ] ---

    /** {@code int stbi_zlib_decode_noheader_buffer(char * obuffer, int olen, char const * ibuffer, int ilen)} */
    public static int stbi_zlib_decode_noheader_buffer(@NativeType("char *") ByteBuffer obuffer, @NativeType("char const *") ByteBuffer ibuffer) {
        return $.zlib_decode_noheader_buffer(memAddress(obuffer), obuffer.remaining(), memAddress(ibuffer), ibuffer.remaining());
    }

}