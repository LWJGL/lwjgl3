/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.msdfgen;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class MSDFGenExt {

    public static final Binding $ = ffmGenerate(Binding.class, MSDFGen.LIBRARY_CONFIG);

    @FFMPrefix("msdf_")
    public interface Binding {
        int ft_set_load_callback(@FFMNullable @FFMPointer long callback);
        @FFMPointer long ft_get_load_callback();
        int ft_init(@FFMPointer long handle);
        int ft_load_font(@FFMPointer long handle, @FFMPointer long fileName, @FFMPointer long font);
        int ft_adopt_font(@FFMPointer long face, @FFMPointer long font);
        int ft_load_font_data(@FFMPointer long handle, @FFMPointer long data, long size, @FFMPointer long font);
        int ft_font_load_glyph(@FFMPointer long font, @FFMUnsigned int cp, int coordinateScaling, @FFMNullable @FFMPointer long advance, @FFMPointer long shape);
        int ft_font_load_glyph_by_index(@FFMPointer long font, @FFMUnsigned int index, int coordinateScaling, @FFMNullable @FFMPointer long advance, @FFMPointer long shape);
        int ft_font_get_glyph_index(@FFMPointer long font, @FFMUnsigned int cp, @FFMPointer long index);
        int ft_font_get_kerning(@FFMPointer long font, @FFMUnsigned int cp1, @FFMUnsigned int cp2, @FFMPointer long kerning);
        int ft_font_get_kerning_by_index(@FFMPointer long font, @FFMUnsigned int index1, @FFMUnsigned int index2, @FFMPointer long kerning);
        int ft_font_set_variation_axis(@FFMPointer long handle, @FFMPointer long font, @FFMPointer long name, double coordinate);
        int ft_font_set_variation_axis_by_tag(@FFMPointer long handle, @FFMPointer long font, @FFMPointer long tag, double coordinate);
        void ft_font_destroy(@FFMPointer long font);
        void ft_deinit(@FFMPointer long handle);
    }

    public static final int
        MSDF_FONT_SCALING_NONE          = 0,
        MSDF_FONT_SCALING_EM_NORMALIZED = 1,
        MSDF_FONT_SCALING_LEGACY        = 2;

    protected MSDFGenExt() {
        throw new UnsupportedOperationException();
    }

    // --- [ msdf_ft_set_load_callback ] ---

    /** {@code int msdf_ft_set_load_callback(void * (*) (char const *) callback)} */
    public static int msdf_ft_set_load_callback(@Nullable @NativeType("void * (*) (char const *)") MSDFGenFTLoadCallback callback) {
        return $.ft_set_load_callback(memAddressSafe(callback));
    }

    // --- [ msdf_ft_get_load_callback ] ---

    /** {@code void * (*) (char const *) msdf_ft_get_load_callback(void)} */
    public static @Nullable @NativeType("void * (*) (char const *)") MSDFGenFTLoadCallback msdf_ft_get_load_callback() {
        return MSDFGenFTLoadCallback.createSafe($.ft_get_load_callback());
    }

    // --- [ msdf_ft_init ] ---

    /** {@code int msdf_ft_init(msdf_ft_handle * handle)} */
    public static int msdf_ft_init(@NativeType("msdf_ft_handle *") PointerBuffer handle) {
        if (CHECKS) {
            check(handle, 1);
        }
        return $.ft_init(memAddress(handle));
    }

    // --- [ msdf_ft_load_font ] ---

    /** {@code int msdf_ft_load_font(msdf_ft_handle handle, char const * fileName, msdf_ft_font_handle * font)} */
    public static int msdf_ft_load_font(@NativeType("msdf_ft_handle") long handle, @NativeType("char const *") ByteBuffer fileName, @NativeType("msdf_ft_font_handle *") PointerBuffer font) {
        if (CHECKS) {
            checkNT1(fileName);
            check(font, 1);
        }
        return $.ft_load_font(handle, memAddress(fileName), memAddress(font));
    }

    /** {@code int msdf_ft_load_font(msdf_ft_handle handle, char const * fileName, msdf_ft_font_handle * font)} */
    public static int msdf_ft_load_font(@NativeType("msdf_ft_handle") long handle, @NativeType("char const *") CharSequence fileName, @NativeType("msdf_ft_font_handle *") PointerBuffer font) {
        if (CHECKS) {
            check(font, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(fileName, true);
            var fileNameEncoded = stack.getPointerAddress();
            return $.ft_load_font(handle, fileNameEncoded, memAddress(font));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ msdf_ft_adopt_font ] ---

    /** {@code int msdf_ft_adopt_font(void * face, msdf_ft_font_handle * font)} */
    public static int msdf_ft_adopt_font(@NativeType("void *") long face, @NativeType("msdf_ft_font_handle *") PointerBuffer font) {
        if (CHECKS) {
            check(font, 1);
        }
        return $.ft_adopt_font(face, memAddress(font));
    }

    // --- [ msdf_ft_load_font_data ] ---

    /** {@code int msdf_ft_load_font_data(msdf_ft_handle handle, void const * data, size_t size, msdf_ft_font_handle * font)} */
    public static int msdf_ft_load_font_data(@NativeType("msdf_ft_handle") long handle, @NativeType("void const *") ByteBuffer data, @NativeType("msdf_ft_font_handle *") PointerBuffer font) {
        if (CHECKS) {
            check(font, 1);
        }
        return $.ft_load_font_data(handle, memAddress(data), (long)data.remaining(), memAddress(font));
    }

    // --- [ msdf_ft_font_load_glyph ] ---

    /** {@code int msdf_ft_font_load_glyph(msdf_ft_font_handle font, unsigned cp, int coordinateScaling, double * advance, msdf_shape_handle * shape)} */
    public static int msdf_ft_font_load_glyph(@NativeType("msdf_ft_font_handle") long font, @NativeType("unsigned") int cp, int coordinateScaling, @Nullable @NativeType("double *") DoubleBuffer advance, @NativeType("msdf_shape_handle *") PointerBuffer shape) {
        if (CHECKS) {
            checkSafe(advance, 1);
            check(shape, 1);
        }
        return $.ft_font_load_glyph(font, cp, coordinateScaling, memAddressSafe(advance), memAddress(shape));
    }

    // --- [ msdf_ft_font_load_glyph_by_index ] ---

    /** {@code int msdf_ft_font_load_glyph_by_index(msdf_ft_font_handle font, unsigned index, int coordinateScaling, double * advance, msdf_shape_handle * shape)} */
    public static int msdf_ft_font_load_glyph_by_index(@NativeType("msdf_ft_font_handle") long font, @NativeType("unsigned") int index, int coordinateScaling, @Nullable @NativeType("double *") DoubleBuffer advance, @NativeType("msdf_shape_handle *") PointerBuffer shape) {
        if (CHECKS) {
            checkSafe(advance, 1);
            check(shape, 1);
        }
        return $.ft_font_load_glyph_by_index(font, index, coordinateScaling, memAddressSafe(advance), memAddress(shape));
    }

    // --- [ msdf_ft_font_get_glyph_index ] ---

    /** {@code int msdf_ft_font_get_glyph_index(msdf_ft_font_handle font, unsigned cp, unsigned * index)} */
    public static int msdf_ft_font_get_glyph_index(@NativeType("msdf_ft_font_handle") long font, @NativeType("unsigned") int cp, @NativeType("unsigned *") IntBuffer index) {
        if (CHECKS) {
            check(index, 1);
        }
        return $.ft_font_get_glyph_index(font, cp, memAddress(index));
    }

    // --- [ msdf_ft_font_get_kerning ] ---

    /** {@code int msdf_ft_font_get_kerning(msdf_ft_font_handle font, unsigned cp1, unsigned cp2, double * kerning)} */
    public static int msdf_ft_font_get_kerning(@NativeType("msdf_ft_font_handle") long font, @NativeType("unsigned") int cp1, @NativeType("unsigned") int cp2, @NativeType("double *") DoubleBuffer kerning) {
        if (CHECKS) {
            check(kerning, 1);
        }
        return $.ft_font_get_kerning(font, cp1, cp2, memAddress(kerning));
    }

    // --- [ msdf_ft_font_get_kerning_by_index ] ---

    /** {@code int msdf_ft_font_get_kerning_by_index(msdf_ft_font_handle font, unsigned index1, unsigned index2, double * kerning)} */
    public static int msdf_ft_font_get_kerning_by_index(@NativeType("msdf_ft_font_handle") long font, @NativeType("unsigned") int index1, @NativeType("unsigned") int index2, @NativeType("double *") DoubleBuffer kerning) {
        if (CHECKS) {
            check(kerning, 1);
        }
        return $.ft_font_get_kerning_by_index(font, index1, index2, memAddress(kerning));
    }

    // --- [ msdf_ft_font_set_variation_axis ] ---

    /** {@code int msdf_ft_font_set_variation_axis(msdf_ft_handle handle, msdf_ft_font_handle font, char const * name, double coordinate)} */
    public static int msdf_ft_font_set_variation_axis(@NativeType("msdf_ft_handle") long handle, @NativeType("msdf_ft_font_handle") long font, @NativeType("char const *") ByteBuffer name, double coordinate) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.ft_font_set_variation_axis(handle, font, memAddress(name), coordinate);
    }

    /** {@code int msdf_ft_font_set_variation_axis(msdf_ft_handle handle, msdf_ft_font_handle font, char const * name, double coordinate)} */
    public static int msdf_ft_font_set_variation_axis(@NativeType("msdf_ft_handle") long handle, @NativeType("msdf_ft_font_handle") long font, @NativeType("char const *") CharSequence name, double coordinate) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.ft_font_set_variation_axis(handle, font, nameEncoded, coordinate);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ msdf_ft_font_set_variation_axis_by_tag ] ---

    /** {@code int msdf_ft_font_set_variation_axis_by_tag(msdf_ft_handle handle, msdf_ft_font_handle font, char const * tag, double coordinate)} */
    public static int msdf_ft_font_set_variation_axis_by_tag(@NativeType("msdf_ft_handle") long handle, @NativeType("msdf_ft_font_handle") long font, @NativeType("char const *") ByteBuffer tag, double coordinate) {
        if (CHECKS) {
            checkNT1(tag);
        }
        return $.ft_font_set_variation_axis_by_tag(handle, font, memAddress(tag), coordinate);
    }

    /** {@code int msdf_ft_font_set_variation_axis_by_tag(msdf_ft_handle handle, msdf_ft_font_handle font, char const * tag, double coordinate)} */
    public static int msdf_ft_font_set_variation_axis_by_tag(@NativeType("msdf_ft_handle") long handle, @NativeType("msdf_ft_font_handle") long font, @NativeType("char const *") CharSequence tag, double coordinate) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(tag, true);
            var tagEncoded = stack.getPointerAddress();
            return $.ft_font_set_variation_axis_by_tag(handle, font, tagEncoded, coordinate);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ msdf_ft_font_destroy ] ---

    /** {@code void msdf_ft_font_destroy(msdf_ft_font_handle font)} */
    public static void msdf_ft_font_destroy(@NativeType("msdf_ft_font_handle") long font) {
        $.ft_font_destroy(font);
    }

    // --- [ msdf_ft_deinit ] ---

    /** {@code void msdf_ft_deinit(msdf_ft_handle handle)} */
    public static void msdf_ft_deinit(@NativeType("msdf_ft_handle") long handle) {
        $.ft_deinit(handle);
    }

}