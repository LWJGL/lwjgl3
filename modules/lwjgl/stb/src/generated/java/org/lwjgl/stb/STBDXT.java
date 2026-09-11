/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class STBDXT {

    public static final Binding $ = ffmGenerate(Binding.class, STB.LIBRARY_CONFIG);

    @FFMPrefix("stb_")
    public interface Binding {
        void compress_dxt_block(@FFMPointer long dest, @FFMPointer long src_rgba_four_bytes_per_pixel, @FFMBooleanInt boolean alpha, int mode);
        void compress_bc4_block(@FFMPointer long dest, @FFMPointer long src_r_one_byte_per_pixel);
        void compress_bc5_block(@FFMPointer long dest, @FFMPointer long src_rg_two_byte_per_pixel);
    }

    public static final int
        STB_DXT_NORMAL   = 0x0,
        STB_DXT_DITHER   = 0x1,
        STB_DXT_HIGHQUAL = 0x2;

    protected STBDXT() {
        throw new UnsupportedOperationException();
    }

    // --- [ stb_compress_dxt_block ] ---

    /** {@code void stb_compress_dxt_block(unsigned char * dest, unsigned char const * src_rgba_four_bytes_per_pixel, int alpha, int mode)} */
    public static void stb_compress_dxt_block(@NativeType("unsigned char *") ByteBuffer dest, @NativeType("unsigned char const *") ByteBuffer src_rgba_four_bytes_per_pixel, @NativeType("int") boolean alpha, int mode) {
        if (CHECKS) {
            check(dest, alpha ? 16 : 8);
            check(src_rgba_four_bytes_per_pixel, 64);
        }
        $.compress_dxt_block(memAddress(dest), memAddress(src_rgba_four_bytes_per_pixel), alpha, mode);
    }

    // --- [ stb_compress_bc4_block ] ---

    /** {@code void stb_compress_bc4_block(unsigned char * dest, unsigned char const * src_r_one_byte_per_pixel)} */
    public static void stb_compress_bc4_block(@NativeType("unsigned char *") ByteBuffer dest, @NativeType("unsigned char const *") ByteBuffer src_r_one_byte_per_pixel) {
        if (CHECKS) {
            check(dest, 8);
            check(src_r_one_byte_per_pixel, 16);
        }
        $.compress_bc4_block(memAddress(dest), memAddress(src_r_one_byte_per_pixel));
    }

    // --- [ stb_compress_bc5_block ] ---

    /** {@code void stb_compress_bc5_block(unsigned char * dest, unsigned char const * src_rg_two_byte_per_pixel)} */
    public static void stb_compress_bc5_block(@NativeType("unsigned char *") ByteBuffer dest, @NativeType("unsigned char const *") ByteBuffer src_rg_two_byte_per_pixel) {
        if (CHECKS) {
            check(dest, 16);
            check(src_rg_two_byte_per_pixel, 32);
        }
        $.compress_bc5_block(memAddress(dest), memAddress(src_rg_two_byte_per_pixel));
    }

}