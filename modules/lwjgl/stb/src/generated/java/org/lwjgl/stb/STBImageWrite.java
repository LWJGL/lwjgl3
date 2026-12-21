/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class STBImageWrite {

    public static final Binding $ = ffmGenerate(Binding.class, STB.LIBRARY_CONFIG);

    @FFMPrefix("stbi_")
    public interface Binding {
        @FFMBooleanInt boolean write_png(@FFMPointer long filename, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes);
        @FFMBooleanInt boolean write_bmp(@FFMPointer long filename, int w, int h, int comp, @FFMPointer long data);
        @FFMBooleanInt boolean write_tga(@FFMPointer long filename, int w, int h, int comp, @FFMPointer long data);
        @FFMBooleanInt boolean write_hdr(@FFMPointer long filename, int w, int h, int comp, @FFMPointer long data);
        @FFMBooleanInt boolean write_jpg(@FFMPointer long filename, int w, int h, int comp, @FFMPointer long data, int quality);
        @FFMBooleanInt boolean write_png_to_func(@FFMPointer long func, @FFMNullable @FFMPointer long context, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes);
        @FFMBooleanInt boolean write_bmp_to_func(@FFMPointer long func, @FFMNullable @FFMPointer long context, int w, int h, int comp, @FFMPointer long data);
        @FFMBooleanInt boolean write_tga_to_func(@FFMPointer long func, @FFMNullable @FFMPointer long context, int w, int h, int comp, @FFMPointer long data);
        @FFMBooleanInt boolean write_hdr_to_func(@FFMPointer long func, @FFMNullable @FFMPointer long context, int w, int h, int comp, @FFMPointer long data);
        int write_jpg_to_func(@FFMPointer long func, @FFMNullable @FFMPointer long context, int w, int h, int comp, @FFMPointer long data, int quality);
        @FFMBooleanInt boolean write_bmp_strided(@FFMPointer long filename, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes);
        @FFMBooleanInt boolean write_bmp_strided_to_func(@FFMPointer long func, @FFMNullable @FFMPointer long context, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes);
        @FFMBooleanInt boolean write_tga_strided(@FFMPointer long filename, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes);
        @FFMBooleanInt boolean write_tga_strided_to_func(@FFMPointer long func, @FFMNullable @FFMPointer long context, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes);
        @FFMBooleanInt boolean write_hdr_strided(@FFMPointer long filename, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes);
        @FFMBooleanInt boolean write_hdr_strided_to_func(@FFMPointer long func, @FFMNullable @FFMPointer long context, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes);
        @FFMBooleanInt boolean write_jpg_strided(@FFMPointer long filename, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes, int quality);
        @FFMBooleanInt boolean write_jpg_strided_to_func(@FFMPointer long func, @FFMNullable @FFMPointer long context, int w, int h, int comp, @FFMPointer long data, long stride_in_bytes, int quality);
        void flip_vertically_on_write(@FFMBooleanInt boolean flip_boolean);
    }

    protected STBImageWrite() {
        throw new UnsupportedOperationException();
    }

    // --- [ stbi_write_png ] ---

    /** {@code int stbi_write_png(char const * filename, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_png(@NativeType("char const *") ByteBuffer filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            checkNT1(filename);
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        return $.write_png(memAddress(filename), w, h, comp, memAddress(data), stride_in_bytes);
    }

    /** {@code int stbi_write_png(char const * filename, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_png(@NativeType("char const *") CharSequence filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.write_png(filenameEncoded, w, h, comp, memAddress(data), stride_in_bytes);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_write_png_compression_level ] ---

    private static @NativeType("int *") IntBuffer stbi_write_png_compression_level() {
        return memIntBuffer(STB.getLibrary().getFunctionAddress("stbi_write_png_compression_level"), 1);
    }

    /** {@code int * stbi_write_png_compression_level(void)} */
    public static final IntBuffer stbi_write_png_compression_level = stbi_write_png_compression_level();

    // --- [ stbi_write_force_png_filter ] ---

    private static @NativeType("int *") IntBuffer stbi_write_force_png_filter() {
        return memIntBuffer(STB.getLibrary().getFunctionAddress("stbi_write_force_png_filter"), 1);
    }

    /** {@code int * stbi_write_force_png_filter(void)} */
    public static final IntBuffer stbi_write_force_png_filter = stbi_write_force_png_filter();

    // --- [ stbi_zlib_compress ] ---

    private static @NativeType("unsigned char * (*) (unsigned char *, int, int *, int) *") PointerBuffer stbi_zlib_compress() {
        return memPointerBuffer(STB.getLibrary().getFunctionAddress("stbi_zlib_compress"), 1);
    }

    /** {@code unsigned char * (*) (unsigned char *, int, int *, int) * stbi_zlib_compress(void)} */
    public static final PointerBuffer stbi_zlib_compress = stbi_zlib_compress();

    // --- [ stbi_write_bmp ] ---

    /** {@code int stbi_write_bmp(char const * filename, int w, int h, int comp, void const * data)} */
    public static @NativeType("int") boolean stbi_write_bmp(@NativeType("char const *") ByteBuffer filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data) {
        if (CHECKS) {
            checkNT1(filename);
            check(data, w * h * comp);
        }
        return $.write_bmp(memAddress(filename), w, h, comp, memAddress(data));
    }

    /** {@code int stbi_write_bmp(char const * filename, int w, int h, int comp, void const * data)} */
    public static @NativeType("int") boolean stbi_write_bmp(@NativeType("char const *") CharSequence filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data) {
        if (CHECKS) {
            check(data, w * h * comp);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.write_bmp(filenameEncoded, w, h, comp, memAddress(data));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_write_tga ] ---

    /** {@code int stbi_write_tga(char const * filename, int w, int h, int comp, void const * data)} */
    public static @NativeType("int") boolean stbi_write_tga(@NativeType("char const *") ByteBuffer filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data) {
        if (CHECKS) {
            checkNT1(filename);
            check(data, w * h * comp);
        }
        return $.write_tga(memAddress(filename), w, h, comp, memAddress(data));
    }

    /** {@code int stbi_write_tga(char const * filename, int w, int h, int comp, void const * data)} */
    public static @NativeType("int") boolean stbi_write_tga(@NativeType("char const *") CharSequence filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data) {
        if (CHECKS) {
            check(data, w * h * comp);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.write_tga(filenameEncoded, w, h, comp, memAddress(data));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_write_tga_with_rle ] ---

    private static @NativeType("int *") IntBuffer stbi_write_tga_with_rle() {
        return memIntBuffer(STB.getLibrary().getFunctionAddress("stbi_write_tga_with_rle"), 1);
    }

    /** {@code int * stbi_write_tga_with_rle(void)} */
    public static final IntBuffer stbi_write_tga_with_rle = stbi_write_tga_with_rle();

    // --- [ stbi_write_hdr ] ---

    /** {@code int stbi_write_hdr(char const * filename, int w, int h, int comp, float const * data)} */
    public static @NativeType("int") boolean stbi_write_hdr(@NativeType("char const *") ByteBuffer filename, int w, int h, int comp, @NativeType("float const *") FloatBuffer data) {
        if (CHECKS) {
            checkNT1(filename);
            check(data, w * h * comp);
        }
        return $.write_hdr(memAddress(filename), w, h, comp, memAddress(data));
    }

    /** {@code int stbi_write_hdr(char const * filename, int w, int h, int comp, float const * data)} */
    public static @NativeType("int") boolean stbi_write_hdr(@NativeType("char const *") CharSequence filename, int w, int h, int comp, @NativeType("float const *") FloatBuffer data) {
        if (CHECKS) {
            check(data, w * h * comp);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.write_hdr(filenameEncoded, w, h, comp, memAddress(data));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_write_jpg ] ---

    /** {@code int stbi_write_jpg(char const * filename, int w, int h, int comp, void const * data, int quality)} */
    public static @NativeType("int") boolean stbi_write_jpg(@NativeType("char const *") ByteBuffer filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, int quality) {
        if (CHECKS) {
            checkNT1(filename);
            check(data, w * h * comp);
        }
        return $.write_jpg(memAddress(filename), w, h, comp, memAddress(data), quality);
    }

    /** {@code int stbi_write_jpg(char const * filename, int w, int h, int comp, void const * data, int quality)} */
    public static @NativeType("int") boolean stbi_write_jpg(@NativeType("char const *") CharSequence filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, int quality) {
        if (CHECKS) {
            check(data, w * h * comp);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.write_jpg(filenameEncoded, w, h, comp, memAddress(data), quality);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_write_png_to_func ] ---

    /** {@code int stbi_write_png_to_func(stbi_write_func * func, void * context, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_png_to_func(@NativeType("stbi_write_func *") STBIWriteCallback func, @NativeType("void *") long context, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        return $.write_png_to_func(func.address(), context, w, h, comp, memAddress(data), stride_in_bytes);
    }

    // --- [ stbi_write_bmp_to_func ] ---

    /** {@code int stbi_write_bmp_to_func(stbi_write_func * func, void * context, int w, int h, int comp, void const * data)} */
    public static @NativeType("int") boolean stbi_write_bmp_to_func(@NativeType("stbi_write_func *") STBIWriteCallback func, @NativeType("void *") long context, int w, int h, int comp, @NativeType("void const *") ByteBuffer data) {
        if (CHECKS) {
            check(data, w * h * comp);
        }
        return $.write_bmp_to_func(func.address(), context, w, h, comp, memAddress(data));
    }

    // --- [ stbi_write_tga_to_func ] ---

    /** {@code int stbi_write_tga_to_func(stbi_write_func * func, void * context, int w, int h, int comp, void const * data)} */
    public static @NativeType("int") boolean stbi_write_tga_to_func(@NativeType("stbi_write_func *") STBIWriteCallback func, @NativeType("void *") long context, int w, int h, int comp, @NativeType("void const *") ByteBuffer data) {
        if (CHECKS) {
            check(data, w * h * comp);
        }
        return $.write_tga_to_func(func.address(), context, w, h, comp, memAddress(data));
    }

    // --- [ stbi_write_hdr_to_func ] ---

    /** {@code int stbi_write_hdr_to_func(stbi_write_func * func, void * context, int w, int h, int comp, float const * data)} */
    public static @NativeType("int") boolean stbi_write_hdr_to_func(@NativeType("stbi_write_func *") STBIWriteCallback func, @NativeType("void *") long context, int w, int h, int comp, @NativeType("float const *") FloatBuffer data) {
        if (CHECKS) {
            check(data, w * h * comp);
        }
        return $.write_hdr_to_func(func.address(), context, w, h, comp, memAddress(data));
    }

    // --- [ stbi_write_jpg_to_func ] ---

    /** {@code int stbi_write_jpg_to_func(stbi_write_func * func, void * context, int w, int h, int comp, void const * data, int quality)} */
    public static int stbi_write_jpg_to_func(@NativeType("stbi_write_func *") STBIWriteCallback func, @NativeType("void *") long context, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, int quality) {
        if (CHECKS) {
            check(data, w * h * comp);
        }
        return $.write_jpg_to_func(func.address(), context, w, h, comp, memAddress(data), quality);
    }

    // --- [ stbi_write_bmp_strided ] ---

    /** {@code int stbi_write_bmp_strided(char const * filename, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_bmp_strided(@NativeType("char const *") ByteBuffer filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            checkNT1(filename);
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        return $.write_bmp_strided(memAddress(filename), w, h, comp, memAddress(data), stride_in_bytes);
    }

    /** {@code int stbi_write_bmp_strided(char const * filename, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_bmp_strided(@NativeType("char const *") CharSequence filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.write_bmp_strided(filenameEncoded, w, h, comp, memAddress(data), stride_in_bytes);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_write_bmp_strided_to_func ] ---

    /** {@code int stbi_write_bmp_strided_to_func(stbi_write_func * func, void * context, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_bmp_strided_to_func(@NativeType("stbi_write_func *") STBIWriteCallback func, @NativeType("void *") long context, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        return $.write_bmp_strided_to_func(func.address(), context, w, h, comp, memAddress(data), stride_in_bytes);
    }

    // --- [ stbi_write_tga_strided ] ---

    /** {@code int stbi_write_tga_strided(char const * filename, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_tga_strided(@NativeType("char const *") ByteBuffer filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            checkNT1(filename);
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        return $.write_tga_strided(memAddress(filename), w, h, comp, memAddress(data), stride_in_bytes);
    }

    /** {@code int stbi_write_tga_strided(char const * filename, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_tga_strided(@NativeType("char const *") CharSequence filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.write_tga_strided(filenameEncoded, w, h, comp, memAddress(data), stride_in_bytes);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_write_tga_strided_to_func ] ---

    /** {@code int stbi_write_tga_strided_to_func(stbi_write_func * func, void * context, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_tga_strided_to_func(@NativeType("stbi_write_func *") STBIWriteCallback func, @NativeType("void *") long context, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        return $.write_tga_strided_to_func(func.address(), context, w, h, comp, memAddress(data), stride_in_bytes);
    }

    // --- [ stbi_write_hdr_strided ] ---

    /** {@code int stbi_write_hdr_strided(char const * filename, int w, int h, int comp, float const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_hdr_strided(@NativeType("char const *") ByteBuffer filename, int w, int h, int comp, @NativeType("float const *") FloatBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            checkNT1(filename);
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, Float.BYTES));
        }
        return $.write_hdr_strided(memAddress(filename), w, h, comp, memAddress(data), stride_in_bytes);
    }

    /** {@code int stbi_write_hdr_strided(char const * filename, int w, int h, int comp, float const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_hdr_strided(@NativeType("char const *") CharSequence filename, int w, int h, int comp, @NativeType("float const *") FloatBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, Float.BYTES));
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.write_hdr_strided(filenameEncoded, w, h, comp, memAddress(data), stride_in_bytes);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_write_hdr_strided_to_func ] ---

    /** {@code int stbi_write_hdr_strided_to_func(stbi_write_func * func, void * context, int w, int h, int comp, float const * data, ptrdiff_t stride_in_bytes)} */
    public static @NativeType("int") boolean stbi_write_hdr_strided_to_func(@NativeType("stbi_write_func *") STBIWriteCallback func, @NativeType("void *") long context, int w, int h, int comp, @NativeType("float const *") FloatBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, Float.BYTES));
        }
        return $.write_hdr_strided_to_func(func.address(), context, w, h, comp, memAddress(data), stride_in_bytes);
    }

    // --- [ stbi_write_jpg_strided ] ---

    /** {@code int stbi_write_jpg_strided(char const * filename, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes, int quality)} */
    public static @NativeType("int") boolean stbi_write_jpg_strided(@NativeType("char const *") ByteBuffer filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes, int quality) {
        if (CHECKS) {
            checkNT1(filename);
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        return $.write_jpg_strided(memAddress(filename), w, h, comp, memAddress(data), stride_in_bytes, quality);
    }

    /** {@code int stbi_write_jpg_strided(char const * filename, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes, int quality)} */
    public static @NativeType("int") boolean stbi_write_jpg_strided(@NativeType("char const *") CharSequence filename, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes, int quality) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.write_jpg_strided(filenameEncoded, w, h, comp, memAddress(data), stride_in_bytes, quality);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbi_write_jpg_strided_to_func ] ---

    /** {@code int stbi_write_jpg_strided_to_func(stbi_write_func * func, void * context, int w, int h, int comp, void const * data, ptrdiff_t stride_in_bytes, int quality)} */
    public static @NativeType("int") boolean stbi_write_jpg_strided_to_func(@NativeType("stbi_write_func *") STBIWriteCallback func, @NativeType("void *") long context, int w, int h, int comp, @NativeType("void const *") ByteBuffer data, @NativeType("ptrdiff_t") long stride_in_bytes, int quality) {
        if (CHECKS) {
            check(data, STB.requiredElements(data, w, h, comp, stride_in_bytes, 1));
        }
        return $.write_jpg_strided_to_func(func.address(), context, w, h, comp, memAddress(data), stride_in_bytes, quality);
    }

    // --- [ stbi_flip_vertically_on_write ] ---

    /** {@code void stbi_flip_vertically_on_write(int flip_boolean)} */
    public static void stbi_flip_vertically_on_write(@NativeType("int") boolean flip_boolean) {
        $.flip_vertically_on_write(flip_boolean);
    }

}