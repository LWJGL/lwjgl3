/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.harfbuzz;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.util.harfbuzz.HarfBuzz.*;

public class HarfBuzzVector {

    static {
        HarfBuzz.getLibrary();
    }

    private static final SharedLibrary HARFBUZZ = Library.loadNative(HarfBuzzVector.class, "org.lwjgl.harfbuzz", Configuration.HARFBUZZ_VECTOR_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("harfbuzz-vector")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(HARFBUZZ, HarfBuzz.LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("hb_vector_")
    public interface Binding {
        @FFMPointer long draw_create_or_fail(@FFMUnsigned int format);
        @FFMPointer long draw_reference(@FFMPointer long draw);
        void draw_destroy(@FFMPointer long draw);
        @FFMBooleanInt boolean draw_set_user_data(@FFMPointer long draw, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long draw_get_user_data(@FFMPointer long draw, @FFMPointer long key);
        void draw_set_transform(@FFMPointer long draw, float xx, float yx, float xy, float yy, float dx, float dy);
        void draw_get_transform(@FFMPointer long draw, @FFMNullable @FFMPointer long xx, @FFMNullable @FFMPointer long yx, @FFMNullable @FFMPointer long xy, @FFMNullable @FFMPointer long yy, @FFMNullable @FFMPointer long dx, @FFMNullable @FFMPointer long dy);
        void draw_set_scale_factor(@FFMPointer long draw, float x_scale_factor, float y_scale_factor);
        void draw_get_scale_factor(@FFMPointer long draw, @FFMNullable @FFMPointer long x_scale_factor, @FFMNullable @FFMPointer long y_scale_factor);
        void draw_set_extents(@FFMPointer long draw, @FFMPointer long extents);
        @FFMBooleanInt boolean draw_get_extents(@FFMPointer long draw, @FFMPointer long extents);
        @FFMBooleanInt boolean draw_set_glyph_extents(@FFMPointer long draw, @FFMPointer long glyph_extents);
        int draw_get_format(@FFMPointer long draw);
        @FFMPointer long draw_get_funcs(@FFMPointer long draw);
        void draw_new_path(@FFMPointer long draw);
        void draw_glyph(@FFMPointer long draw, @FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int extents_mode);
        @FFMBooleanInt boolean draw_glyph_or_fail(@FFMPointer long draw, @FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int extents_mode);
        void draw_set_precision(@FFMPointer long draw, @FFMUnsigned int precision);
        int draw_get_precision(@FFMPointer long draw);
        void draw_set_foreground(@FFMPointer long draw, @FFMUnsigned int foreground);
        int draw_get_foreground(@FFMPointer long draw);
        void draw_set_background(@FFMPointer long draw, @FFMUnsigned int background);
        int draw_get_background(@FFMPointer long draw);
        @FFMPointer long draw_render(@FFMPointer long draw);
        void draw_clear(@FFMPointer long draw);
        void draw_reset(@FFMPointer long draw);
        void draw_recycle_blob(@FFMPointer long draw, @FFMPointer long blob);
        @FFMPointer long paint_create_or_fail(@FFMUnsigned int format);
        @FFMPointer long paint_reference(@FFMPointer long paint);
        void paint_destroy(@FFMPointer long paint);
        @FFMBooleanInt boolean paint_set_user_data(@FFMPointer long paint, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long paint_get_user_data(@FFMPointer long paint, @FFMPointer long key);
        void paint_set_transform(@FFMPointer long paint, float xx, float yx, float xy, float yy, float dx, float dy);
        void paint_get_transform(@FFMPointer long paint, @FFMNullable @FFMPointer long xx, @FFMNullable @FFMPointer long yx, @FFMNullable @FFMPointer long xy, @FFMNullable @FFMPointer long yy, @FFMNullable @FFMPointer long dx, @FFMNullable @FFMPointer long dy);
        void paint_set_scale_factor(@FFMPointer long paint, float x_scale_factor, float y_scale_factor);
        void paint_get_scale_factor(@FFMPointer long paint, @FFMNullable @FFMPointer long x_scale_factor, @FFMNullable @FFMPointer long y_scale_factor);
        void paint_set_extents(@FFMPointer long paint, @FFMPointer long extents);
        @FFMBooleanInt boolean paint_get_extents(@FFMPointer long paint, @FFMPointer long extents);
        @FFMBooleanInt boolean paint_set_glyph_extents(@FFMPointer long paint, @FFMPointer long glyph_extents);
        void paint_set_foreground(@FFMPointer long paint, @FFMUnsigned int foreground);
        int paint_get_foreground(@FFMPointer long paint);
        void paint_set_background(@FFMPointer long paint, @FFMUnsigned int background);
        int paint_get_background(@FFMPointer long paint);
        void paint_set_palette(@FFMPointer long paint, int palette);
        int paint_get_palette(@FFMPointer long paint);
        void paint_set_custom_palette_color(@FFMPointer long paint, @FFMUnsigned int color_index, @FFMUnsigned int color);
        void paint_clear_custom_palette_colors(@FFMPointer long paint);
        int paint_get_format(@FFMPointer long paint);
        @FFMPointer long paint_get_funcs(@FFMPointer long paint);
        void paint_glyph(@FFMPointer long paint, @FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int extents_mode);
        @FFMBooleanInt boolean paint_glyph_or_fail(@FFMPointer long paint, @FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int extents_mode);
        void paint_set_precision(@FFMPointer long paint, @FFMUnsigned int precision);
        int paint_get_precision(@FFMPointer long paint);
        void paint_set_svg_prefix(@FFMPointer long paint, @FFMNullable @FFMPointer long prefix);
        @FFMPointer long paint_get_svg_prefix(@FFMPointer long paint);
        @FFMPointer long paint_render(@FFMPointer long paint);
        void paint_clear(@FFMPointer long paint);
        void paint_reset(@FFMPointer long paint);
        void paint_recycle_blob(@FFMPointer long paint, @FFMPointer long blob);
    }

    /** Returns the harfbuzz {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return HARFBUZZ;
    }

    public static final int
        HB_VECTOR_FORMAT_INVALID = HB_TAG_NONE,
        HB_VECTOR_FORMAT_SVG     = HB_TAG ('s','v','g',' '),
        HB_VECTOR_FORMAT_PDF     = HB_TAG ('p','d','f',' ');

    public static final int
        HB_VECTOR_EXTENTS_MODE_NONE   = 0,
        HB_VECTOR_EXTENTS_MODE_EXPAND = 1;

    protected HarfBuzzVector() {
        throw new UnsupportedOperationException();
    }

    // --- [ hb_vector_draw_create_or_fail ] ---

    /** {@code hb_vector_draw_t * hb_vector_draw_create_or_fail(hb_vector_format_t format)} */
    public static @NativeType("hb_vector_draw_t *") long hb_vector_draw_create_or_fail(@NativeType("hb_vector_format_t") int format) {
        return $.draw_create_or_fail(format);
    }

    // --- [ hb_vector_draw_reference ] ---

    /** {@code hb_vector_draw_t * hb_vector_draw_reference(hb_vector_draw_t * draw)} */
    public static @NativeType("hb_vector_draw_t *") long hb_vector_draw_reference(@NativeType("hb_vector_draw_t *") long draw) {
        return $.draw_reference(draw);
    }

    // --- [ hb_vector_draw_destroy ] ---

    /** {@code void hb_vector_draw_destroy(hb_vector_draw_t * draw)} */
    public static void hb_vector_draw_destroy(@NativeType("hb_vector_draw_t *") long draw) {
        $.draw_destroy(draw);
    }

    // --- [ hb_vector_draw_set_user_data ] ---

    /** {@code hb_bool_t hb_vector_draw_set_user_data(hb_vector_draw_t * draw, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_vector_draw_set_user_data(@NativeType("hb_vector_draw_t *") long draw, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.draw_set_user_data(draw, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_vector_draw_get_user_data ] ---

    /** {@code void * hb_vector_draw_get_user_data(hb_vector_draw_t const * draw, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_vector_draw_get_user_data(@NativeType("hb_vector_draw_t const *") long draw, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.draw_get_user_data(draw, key.address());
    }

    // --- [ hb_vector_draw_set_transform ] ---

    /** {@code void hb_vector_draw_set_transform(hb_vector_draw_t * draw, float xx, float yx, float xy, float yy, float dx, float dy)} */
    public static void hb_vector_draw_set_transform(@NativeType("hb_vector_draw_t *") long draw, float xx, float yx, float xy, float yy, float dx, float dy) {
        $.draw_set_transform(draw, xx, yx, xy, yy, dx, dy);
    }

    // --- [ hb_vector_draw_get_transform ] ---

    /** {@code void hb_vector_draw_get_transform(hb_vector_draw_t const * draw, float * xx, float * yx, float * xy, float * yy, float * dx, float * dy)} */
    public static void hb_vector_draw_get_transform(@NativeType("hb_vector_draw_t const *") long draw, @Nullable @NativeType("float *") FloatBuffer xx, @Nullable @NativeType("float *") FloatBuffer yx, @Nullable @NativeType("float *") FloatBuffer xy, @Nullable @NativeType("float *") FloatBuffer yy, @Nullable @NativeType("float *") FloatBuffer dx, @Nullable @NativeType("float *") FloatBuffer dy) {
        if (CHECKS) {
            checkSafe(xx, 1);
            checkSafe(yx, 1);
            checkSafe(xy, 1);
            checkSafe(yy, 1);
            checkSafe(dx, 1);
            checkSafe(dy, 1);
        }
        $.draw_get_transform(draw, memAddressSafe(xx), memAddressSafe(yx), memAddressSafe(xy), memAddressSafe(yy), memAddressSafe(dx), memAddressSafe(dy));
    }

    // --- [ hb_vector_draw_set_scale_factor ] ---

    /** {@code void hb_vector_draw_set_scale_factor(hb_vector_draw_t * draw, float x_scale_factor, float y_scale_factor)} */
    public static void hb_vector_draw_set_scale_factor(@NativeType("hb_vector_draw_t *") long draw, float x_scale_factor, float y_scale_factor) {
        $.draw_set_scale_factor(draw, x_scale_factor, y_scale_factor);
    }

    // --- [ hb_vector_draw_get_scale_factor ] ---

    /** {@code void hb_vector_draw_get_scale_factor(hb_vector_draw_t const * draw, float * x_scale_factor, float * y_scale_factor)} */
    public static void hb_vector_draw_get_scale_factor(@NativeType("hb_vector_draw_t const *") long draw, @Nullable @NativeType("float *") FloatBuffer x_scale_factor, @Nullable @NativeType("float *") FloatBuffer y_scale_factor) {
        if (CHECKS) {
            checkSafe(x_scale_factor, 1);
            checkSafe(y_scale_factor, 1);
        }
        $.draw_get_scale_factor(draw, memAddressSafe(x_scale_factor), memAddressSafe(y_scale_factor));
    }

    // --- [ hb_vector_draw_set_extents ] ---

    /** {@code void hb_vector_draw_set_extents(hb_vector_draw_t * draw, hb_vector_extents_t const * extents)} */
    public static void hb_vector_draw_set_extents(@NativeType("hb_vector_draw_t *") long draw, @NativeType("hb_vector_extents_t const *") hb_vector_extents_t extents) {
        $.draw_set_extents(draw, extents.address());
    }

    // --- [ hb_vector_draw_get_extents ] ---

    /** {@code hb_bool_t hb_vector_draw_get_extents(hb_vector_draw_t const * draw, hb_vector_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_vector_draw_get_extents(@NativeType("hb_vector_draw_t const *") long draw, @NativeType("hb_vector_extents_t *") hb_vector_extents_t extents) {
        return $.draw_get_extents(draw, extents.address());
    }

    // --- [ hb_vector_draw_set_glyph_extents ] ---

    /** {@code hb_bool_t hb_vector_draw_set_glyph_extents(hb_vector_draw_t * draw, hb_glyph_extents_t const * glyph_extents)} */
    public static @NativeType("hb_bool_t") boolean hb_vector_draw_set_glyph_extents(@NativeType("hb_vector_draw_t *") long draw, @NativeType("hb_glyph_extents_t const *") hb_glyph_extents_t glyph_extents) {
        return $.draw_set_glyph_extents(draw, glyph_extents.address());
    }

    // --- [ hb_vector_draw_get_format ] ---

    /** {@code hb_vector_format_t hb_vector_draw_get_format(hb_vector_draw_t const * draw)} */
    public static @NativeType("hb_vector_format_t") int hb_vector_draw_get_format(@NativeType("hb_vector_draw_t const *") long draw) {
        return $.draw_get_format(draw);
    }

    // --- [ hb_vector_draw_get_funcs ] ---

    /** {@code hb_draw_funcs_t * hb_vector_draw_get_funcs(hb_vector_draw_t const * draw)} */
    public static @NativeType("hb_draw_funcs_t *") long hb_vector_draw_get_funcs(@NativeType("hb_vector_draw_t const *") long draw) {
        return $.draw_get_funcs(draw);
    }

    // --- [ hb_vector_draw_new_path ] ---

    /** {@code void hb_vector_draw_new_path(hb_vector_draw_t * draw)} */
    public static void hb_vector_draw_new_path(@NativeType("hb_vector_draw_t *") long draw) {
        $.draw_new_path(draw);
    }

    // --- [ hb_vector_draw_glyph ] ---

    /** {@code void hb_vector_draw_glyph(hb_vector_draw_t * draw, hb_font_t * font, hb_codepoint_t glyph, hb_vector_extents_mode_t extents_mode)} */
    public static void hb_vector_draw_glyph(@NativeType("hb_vector_draw_t *") long draw, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_vector_extents_mode_t") int extents_mode) {
        $.draw_glyph(draw, font, glyph, extents_mode);
    }

    // --- [ hb_vector_draw_glyph_or_fail ] ---

    /** {@code hb_bool_t hb_vector_draw_glyph_or_fail(hb_vector_draw_t * draw, hb_font_t * font, hb_codepoint_t glyph, hb_vector_extents_mode_t extents_mode)} */
    public static @NativeType("hb_bool_t") boolean hb_vector_draw_glyph_or_fail(@NativeType("hb_vector_draw_t *") long draw, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_vector_extents_mode_t") int extents_mode) {
        return $.draw_glyph_or_fail(draw, font, glyph, extents_mode);
    }

    // --- [ hb_vector_draw_set_precision ] ---

    /** {@code void hb_vector_draw_set_precision(hb_vector_draw_t * draw, unsigned precision)} */
    public static void hb_vector_draw_set_precision(@NativeType("hb_vector_draw_t *") long draw, @NativeType("unsigned") int precision) {
        $.draw_set_precision(draw, precision);
    }

    // --- [ hb_vector_draw_get_precision ] ---

    /** {@code unsigned hb_vector_draw_get_precision(hb_vector_draw_t const * draw)} */
    public static @NativeType("unsigned") int hb_vector_draw_get_precision(@NativeType("hb_vector_draw_t const *") long draw) {
        return $.draw_get_precision(draw);
    }

    // --- [ hb_vector_draw_set_foreground ] ---

    /** {@code void hb_vector_draw_set_foreground(hb_vector_draw_t * draw, hb_color_t foreground)} */
    public static void hb_vector_draw_set_foreground(@NativeType("hb_vector_draw_t *") long draw, @NativeType("hb_color_t") int foreground) {
        $.draw_set_foreground(draw, foreground);
    }

    // --- [ hb_vector_draw_get_foreground ] ---

    /** {@code hb_color_t hb_vector_draw_get_foreground(hb_vector_draw_t const * draw)} */
    public static @NativeType("hb_color_t") int hb_vector_draw_get_foreground(@NativeType("hb_vector_draw_t const *") long draw) {
        return $.draw_get_foreground(draw);
    }

    // --- [ hb_vector_draw_set_background ] ---

    /** {@code void hb_vector_draw_set_background(hb_vector_draw_t * draw, hb_color_t background)} */
    public static void hb_vector_draw_set_background(@NativeType("hb_vector_draw_t *") long draw, @NativeType("hb_color_t") int background) {
        $.draw_set_background(draw, background);
    }

    // --- [ hb_vector_draw_get_background ] ---

    /** {@code hb_color_t hb_vector_draw_get_background(hb_vector_draw_t const * draw)} */
    public static @NativeType("hb_color_t") int hb_vector_draw_get_background(@NativeType("hb_vector_draw_t const *") long draw) {
        return $.draw_get_background(draw);
    }

    // --- [ hb_vector_draw_render ] ---

    /** {@code hb_blob_t * hb_vector_draw_render(hb_vector_draw_t * draw)} */
    public static @NativeType("hb_blob_t *") long hb_vector_draw_render(@NativeType("hb_vector_draw_t *") long draw) {
        return $.draw_render(draw);
    }

    // --- [ hb_vector_draw_clear ] ---

    /** {@code void hb_vector_draw_clear(hb_vector_draw_t * draw)} */
    public static void hb_vector_draw_clear(@NativeType("hb_vector_draw_t *") long draw) {
        $.draw_clear(draw);
    }

    // --- [ hb_vector_draw_reset ] ---

    /** {@code void hb_vector_draw_reset(hb_vector_draw_t * draw)} */
    public static void hb_vector_draw_reset(@NativeType("hb_vector_draw_t *") long draw) {
        $.draw_reset(draw);
    }

    // --- [ hb_vector_draw_recycle_blob ] ---

    /** {@code void hb_vector_draw_recycle_blob(hb_vector_draw_t * draw, hb_blob_t * blob)} */
    public static void hb_vector_draw_recycle_blob(@NativeType("hb_vector_draw_t *") long draw, @NativeType("hb_blob_t *") long blob) {
        $.draw_recycle_blob(draw, blob);
    }

    // --- [ hb_vector_paint_create_or_fail ] ---

    /** {@code hb_vector_paint_t * hb_vector_paint_create_or_fail(hb_vector_format_t format)} */
    public static @NativeType("hb_vector_paint_t *") long hb_vector_paint_create_or_fail(@NativeType("hb_vector_format_t") int format) {
        return $.paint_create_or_fail(format);
    }

    // --- [ hb_vector_paint_reference ] ---

    /** {@code hb_vector_paint_t * hb_vector_paint_reference(hb_vector_paint_t * paint)} */
    public static @NativeType("hb_vector_paint_t *") long hb_vector_paint_reference(@NativeType("hb_vector_paint_t *") long paint) {
        return $.paint_reference(paint);
    }

    // --- [ hb_vector_paint_destroy ] ---

    /** {@code void hb_vector_paint_destroy(hb_vector_paint_t * paint)} */
    public static void hb_vector_paint_destroy(@NativeType("hb_vector_paint_t *") long paint) {
        $.paint_destroy(paint);
    }

    // --- [ hb_vector_paint_set_user_data ] ---

    /** {@code hb_bool_t hb_vector_paint_set_user_data(hb_vector_paint_t * paint, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_vector_paint_set_user_data(@NativeType("hb_vector_paint_t *") long paint, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.paint_set_user_data(paint, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_vector_paint_get_user_data ] ---

    /** {@code void * hb_vector_paint_get_user_data(hb_vector_paint_t const * paint, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_vector_paint_get_user_data(@NativeType("hb_vector_paint_t const *") long paint, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.paint_get_user_data(paint, key.address());
    }

    // --- [ hb_vector_paint_set_transform ] ---

    /** {@code void hb_vector_paint_set_transform(hb_vector_paint_t * paint, float xx, float yx, float xy, float yy, float dx, float dy)} */
    public static void hb_vector_paint_set_transform(@NativeType("hb_vector_paint_t *") long paint, float xx, float yx, float xy, float yy, float dx, float dy) {
        $.paint_set_transform(paint, xx, yx, xy, yy, dx, dy);
    }

    // --- [ hb_vector_paint_get_transform ] ---

    /** {@code void hb_vector_paint_get_transform(hb_vector_paint_t const * paint, float * xx, float * yx, float * xy, float * yy, float * dx, float * dy)} */
    public static void hb_vector_paint_get_transform(@NativeType("hb_vector_paint_t const *") long paint, @Nullable @NativeType("float *") FloatBuffer xx, @Nullable @NativeType("float *") FloatBuffer yx, @Nullable @NativeType("float *") FloatBuffer xy, @Nullable @NativeType("float *") FloatBuffer yy, @Nullable @NativeType("float *") FloatBuffer dx, @Nullable @NativeType("float *") FloatBuffer dy) {
        if (CHECKS) {
            checkSafe(xx, 1);
            checkSafe(yx, 1);
            checkSafe(xy, 1);
            checkSafe(yy, 1);
            checkSafe(dx, 1);
            checkSafe(dy, 1);
        }
        $.paint_get_transform(paint, memAddressSafe(xx), memAddressSafe(yx), memAddressSafe(xy), memAddressSafe(yy), memAddressSafe(dx), memAddressSafe(dy));
    }

    // --- [ hb_vector_paint_set_scale_factor ] ---

    /** {@code void hb_vector_paint_set_scale_factor(hb_vector_paint_t * paint, float x_scale_factor, float y_scale_factor)} */
    public static void hb_vector_paint_set_scale_factor(@NativeType("hb_vector_paint_t *") long paint, float x_scale_factor, float y_scale_factor) {
        $.paint_set_scale_factor(paint, x_scale_factor, y_scale_factor);
    }

    // --- [ hb_vector_paint_get_scale_factor ] ---

    /** {@code void hb_vector_paint_get_scale_factor(hb_vector_paint_t const * paint, float * x_scale_factor, float * y_scale_factor)} */
    public static void hb_vector_paint_get_scale_factor(@NativeType("hb_vector_paint_t const *") long paint, @Nullable @NativeType("float *") FloatBuffer x_scale_factor, @Nullable @NativeType("float *") FloatBuffer y_scale_factor) {
        if (CHECKS) {
            checkSafe(x_scale_factor, 1);
            checkSafe(y_scale_factor, 1);
        }
        $.paint_get_scale_factor(paint, memAddressSafe(x_scale_factor), memAddressSafe(y_scale_factor));
    }

    // --- [ hb_vector_paint_set_extents ] ---

    /** {@code void hb_vector_paint_set_extents(hb_vector_paint_t * paint, hb_vector_extents_t const * extents)} */
    public static void hb_vector_paint_set_extents(@NativeType("hb_vector_paint_t *") long paint, @NativeType("hb_vector_extents_t const *") hb_vector_extents_t extents) {
        $.paint_set_extents(paint, extents.address());
    }

    // --- [ hb_vector_paint_get_extents ] ---

    /** {@code hb_bool_t hb_vector_paint_get_extents(hb_vector_paint_t const * paint, hb_vector_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_vector_paint_get_extents(@NativeType("hb_vector_paint_t const *") long paint, @NativeType("hb_vector_extents_t *") hb_vector_extents_t extents) {
        return $.paint_get_extents(paint, extents.address());
    }

    // --- [ hb_vector_paint_set_glyph_extents ] ---

    /** {@code hb_bool_t hb_vector_paint_set_glyph_extents(hb_vector_paint_t * paint, hb_glyph_extents_t const * glyph_extents)} */
    public static @NativeType("hb_bool_t") boolean hb_vector_paint_set_glyph_extents(@NativeType("hb_vector_paint_t *") long paint, @NativeType("hb_glyph_extents_t const *") hb_glyph_extents_t glyph_extents) {
        return $.paint_set_glyph_extents(paint, glyph_extents.address());
    }

    // --- [ hb_vector_paint_set_foreground ] ---

    /** {@code void hb_vector_paint_set_foreground(hb_vector_paint_t * paint, hb_color_t foreground)} */
    public static void hb_vector_paint_set_foreground(@NativeType("hb_vector_paint_t *") long paint, @NativeType("hb_color_t") int foreground) {
        $.paint_set_foreground(paint, foreground);
    }

    // --- [ hb_vector_paint_get_foreground ] ---

    /** {@code hb_color_t hb_vector_paint_get_foreground(hb_vector_paint_t const * paint)} */
    public static @NativeType("hb_color_t") int hb_vector_paint_get_foreground(@NativeType("hb_vector_paint_t const *") long paint) {
        return $.paint_get_foreground(paint);
    }

    // --- [ hb_vector_paint_set_background ] ---

    /** {@code void hb_vector_paint_set_background(hb_vector_paint_t * paint, hb_color_t background)} */
    public static void hb_vector_paint_set_background(@NativeType("hb_vector_paint_t *") long paint, @NativeType("hb_color_t") int background) {
        $.paint_set_background(paint, background);
    }

    // --- [ hb_vector_paint_get_background ] ---

    /** {@code hb_color_t hb_vector_paint_get_background(hb_vector_paint_t const * paint)} */
    public static @NativeType("hb_color_t") int hb_vector_paint_get_background(@NativeType("hb_vector_paint_t const *") long paint) {
        return $.paint_get_background(paint);
    }

    // --- [ hb_vector_paint_set_palette ] ---

    /** {@code void hb_vector_paint_set_palette(hb_vector_paint_t * paint, int palette)} */
    public static void hb_vector_paint_set_palette(@NativeType("hb_vector_paint_t *") long paint, int palette) {
        $.paint_set_palette(paint, palette);
    }

    // --- [ hb_vector_paint_get_palette ] ---

    /** {@code int hb_vector_paint_get_palette(hb_vector_paint_t const * paint)} */
    public static int hb_vector_paint_get_palette(@NativeType("hb_vector_paint_t const *") long paint) {
        return $.paint_get_palette(paint);
    }

    // --- [ hb_vector_paint_set_custom_palette_color ] ---

    /** {@code void hb_vector_paint_set_custom_palette_color(hb_vector_paint_t * paint, unsigned int color_index, hb_color_t color)} */
    public static void hb_vector_paint_set_custom_palette_color(@NativeType("hb_vector_paint_t *") long paint, @NativeType("unsigned int") int color_index, @NativeType("hb_color_t") int color) {
        $.paint_set_custom_palette_color(paint, color_index, color);
    }

    // --- [ hb_vector_paint_clear_custom_palette_colors ] ---

    /** {@code void hb_vector_paint_clear_custom_palette_colors(hb_vector_paint_t * paint)} */
    public static void hb_vector_paint_clear_custom_palette_colors(@NativeType("hb_vector_paint_t *") long paint) {
        $.paint_clear_custom_palette_colors(paint);
    }

    // --- [ hb_vector_paint_get_format ] ---

    /** {@code hb_vector_format_t hb_vector_paint_get_format(hb_vector_paint_t const * paint)} */
    public static @NativeType("hb_vector_format_t") int hb_vector_paint_get_format(@NativeType("hb_vector_paint_t const *") long paint) {
        return $.paint_get_format(paint);
    }

    // --- [ hb_vector_paint_get_funcs ] ---

    /** {@code hb_paint_funcs_t * hb_vector_paint_get_funcs(hb_vector_paint_t const * paint)} */
    public static @NativeType("hb_paint_funcs_t *") long hb_vector_paint_get_funcs(@NativeType("hb_vector_paint_t const *") long paint) {
        return $.paint_get_funcs(paint);
    }

    // --- [ hb_vector_paint_glyph ] ---

    /** {@code void hb_vector_paint_glyph(hb_vector_paint_t * paint, hb_font_t * font, hb_codepoint_t glyph, hb_vector_extents_mode_t extents_mode)} */
    public static void hb_vector_paint_glyph(@NativeType("hb_vector_paint_t *") long paint, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_vector_extents_mode_t") int extents_mode) {
        $.paint_glyph(paint, font, glyph, extents_mode);
    }

    // --- [ hb_vector_paint_glyph_or_fail ] ---

    /** {@code hb_bool_t hb_vector_paint_glyph_or_fail(hb_vector_paint_t * paint, hb_font_t * font, hb_codepoint_t glyph, hb_vector_extents_mode_t extents_mode)} */
    public static @NativeType("hb_bool_t") boolean hb_vector_paint_glyph_or_fail(@NativeType("hb_vector_paint_t *") long paint, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_vector_extents_mode_t") int extents_mode) {
        return $.paint_glyph_or_fail(paint, font, glyph, extents_mode);
    }

    // --- [ hb_vector_paint_set_precision ] ---

    /** {@code void hb_vector_paint_set_precision(hb_vector_paint_t * paint, unsigned precision)} */
    public static void hb_vector_paint_set_precision(@NativeType("hb_vector_paint_t *") long paint, @NativeType("unsigned") int precision) {
        $.paint_set_precision(paint, precision);
    }

    // --- [ hb_vector_paint_get_precision ] ---

    /** {@code unsigned hb_vector_paint_get_precision(hb_vector_paint_t const * paint)} */
    public static @NativeType("unsigned") int hb_vector_paint_get_precision(@NativeType("hb_vector_paint_t const *") long paint) {
        return $.paint_get_precision(paint);
    }

    // --- [ hb_vector_paint_set_svg_prefix ] ---

    /** {@code void hb_vector_paint_set_svg_prefix(hb_vector_paint_t * paint, char const * prefix)} */
    public static void hb_vector_paint_set_svg_prefix(@NativeType("hb_vector_paint_t *") long paint, @Nullable @NativeType("char const *") ByteBuffer prefix) {
        if (CHECKS) {
            checkNT1Safe(prefix);
        }
        $.paint_set_svg_prefix(paint, memAddressSafe(prefix));
    }

    /** {@code void hb_vector_paint_set_svg_prefix(hb_vector_paint_t * paint, char const * prefix)} */
    public static void hb_vector_paint_set_svg_prefix(@NativeType("hb_vector_paint_t *") long paint, @Nullable @NativeType("char const *") CharSequence prefix) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCIISafe(prefix, true);
            var prefixEncoded = prefix == null ? NULL : stack.getPointerAddress();
            $.paint_set_svg_prefix(paint, prefixEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_vector_paint_get_svg_prefix ] ---

    /** {@code char const * hb_vector_paint_get_svg_prefix(hb_vector_paint_t const * paint)} */
    public static @Nullable @NativeType("char const *") String hb_vector_paint_get_svg_prefix(@NativeType("hb_vector_paint_t const *") long paint) {
        var __result = $.paint_get_svg_prefix(paint);
        return memASCIISafe(__result);
    }

    // --- [ hb_vector_paint_render ] ---

    /** {@code hb_blob_t * hb_vector_paint_render(hb_vector_paint_t * paint)} */
    public static @NativeType("hb_blob_t *") long hb_vector_paint_render(@NativeType("hb_vector_paint_t *") long paint) {
        return $.paint_render(paint);
    }

    // --- [ hb_vector_paint_clear ] ---

    /** {@code void hb_vector_paint_clear(hb_vector_paint_t * paint)} */
    public static void hb_vector_paint_clear(@NativeType("hb_vector_paint_t *") long paint) {
        $.paint_clear(paint);
    }

    // --- [ hb_vector_paint_reset ] ---

    /** {@code void hb_vector_paint_reset(hb_vector_paint_t * paint)} */
    public static void hb_vector_paint_reset(@NativeType("hb_vector_paint_t *") long paint) {
        $.paint_reset(paint);
    }

    // --- [ hb_vector_paint_recycle_blob ] ---

    /** {@code void hb_vector_paint_recycle_blob(hb_vector_paint_t * paint, hb_blob_t * blob)} */
    public static void hb_vector_paint_recycle_blob(@NativeType("hb_vector_paint_t *") long paint, @NativeType("hb_blob_t *") long blob) {
        $.paint_recycle_blob(paint, blob);
    }

}