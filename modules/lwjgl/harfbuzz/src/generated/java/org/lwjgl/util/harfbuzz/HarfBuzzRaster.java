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
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class HarfBuzzRaster {

    static {
        HarfBuzz.getLibrary();
    }

    private static final SharedLibrary HARFBUZZ = Library.loadNative(HarfBuzzRaster.class, "org.lwjgl.harfbuzz", Configuration.HARFBUZZ_RASTER_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("harfbuzz-raster")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(HARFBUZZ, HarfBuzz.LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("hb_raster_")
    public interface Binding {
        @FFMPointer long image_create_or_fail();
        @FFMPointer long image_reference(@FFMPointer long image);
        void image_destroy(@FFMPointer long image);
        @FFMBooleanInt boolean image_set_user_data(@FFMPointer long image, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long image_get_user_data(@FFMPointer long image, @FFMPointer long key);
        @FFMBooleanInt boolean image_configure(@FFMPointer long image, @FFMUnsigned int format, @FFMPointer long extents);
        void image_clear(@FFMPointer long image);
        @FFMPointer long image_get_buffer(@FFMPointer long image);
        void image_get_extents(@FFMPointer long image, @FFMPointer long extents);
        int image_get_format(@FFMPointer long image);
        @FFMBooleanInt boolean image_deserialize_from_png_or_fail(@FFMPointer long image, @FFMPointer long png);
        @FFMPointer long image_serialize_to_png_or_fail(@FFMPointer long image);
        @FFMPointer long draw_create_or_fail();
        @FFMPointer long draw_reference(@FFMPointer long draw);
        void draw_destroy(@FFMPointer long draw);
        @FFMBooleanInt boolean draw_set_user_data(@FFMPointer long draw, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long draw_get_user_data(@FFMPointer long draw, @FFMPointer long key);
        void draw_set_transform(@FFMPointer long draw, float xx, float yx, float xy, float yy, float dx, float dy);
        void draw_set_scale_factor(@FFMPointer long draw, float x_scale_factor, float y_scale_factor);
        void draw_get_scale_factor(@FFMPointer long draw, @FFMNullable @FFMPointer long x_scale_factor, @FFMNullable @FFMPointer long y_scale_factor);
        void draw_get_transform(@FFMPointer long draw, @FFMNullable @FFMPointer long xx, @FFMNullable @FFMPointer long yx, @FFMNullable @FFMPointer long xy, @FFMNullable @FFMPointer long yy, @FFMNullable @FFMPointer long dx, @FFMNullable @FFMPointer long dy);
        void draw_set_extents(@FFMPointer long draw, @FFMPointer long extents);
        @FFMBooleanInt boolean draw_get_extents(@FFMPointer long draw, @FFMPointer long extents);
        @FFMBooleanInt boolean draw_set_glyph_extents(@FFMPointer long draw, @FFMPointer long glyph_extents);
        @FFMPointer long draw_get_funcs(@FFMPointer long draw);
        void draw_glyph(@FFMPointer long draw, @FFMPointer long font, @FFMUnsigned int glyph);
        @FFMBooleanInt boolean draw_glyph_or_fail(@FFMPointer long draw, @FFMPointer long font, @FFMUnsigned int glyph);
        @FFMPointer long draw_render(@FFMPointer long draw);
        void draw_clear(@FFMPointer long draw);
        void draw_reset(@FFMPointer long draw);
        void draw_recycle_image(@FFMPointer long draw, @FFMPointer long image);
        @FFMPointer long paint_create_or_fail();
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
        void paint_set_palette(@FFMPointer long paint, @FFMUnsigned int palette);
        int paint_get_palette(@FFMPointer long paint);
        void paint_clear_custom_palette_colors(@FFMPointer long paint);
        @FFMBooleanInt boolean paint_set_custom_palette_color(@FFMPointer long paint, @FFMUnsigned int color_index, @FFMUnsigned int color);
        @FFMPointer long paint_get_funcs(@FFMPointer long paint);
        void paint_glyph(@FFMPointer long paint, @FFMPointer long font, @FFMUnsigned int glyph);
        @FFMBooleanInt boolean paint_glyph_or_fail(@FFMPointer long paint, @FFMPointer long font, @FFMUnsigned int glyph);
        @FFMPointer long paint_render(@FFMPointer long paint);
        void paint_clear(@FFMPointer long paint);
        void paint_reset(@FFMPointer long paint);
        void paint_recycle_image(@FFMPointer long paint, @FFMPointer long image);
    }

    /** Returns the harfbuzz {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return HARFBUZZ;
    }

    public static final int
        HB_RASTER_FORMAT_A8     = 0,
        HB_RASTER_FORMAT_BGRA32 = 1;

    protected HarfBuzzRaster() {
        throw new UnsupportedOperationException();
    }

    // --- [ hb_raster_image_create_or_fail ] ---

    /** {@code hb_raster_image_t * hb_raster_image_create_or_fail(void)} */
    public static @NativeType("hb_raster_image_t *") long hb_raster_image_create_or_fail() {
        return $.image_create_or_fail();
    }

    // --- [ hb_raster_image_reference ] ---

    /** {@code hb_raster_image_t * hb_raster_image_reference(hb_raster_image_t * image)} */
    public static @NativeType("hb_raster_image_t *") long hb_raster_image_reference(@NativeType("hb_raster_image_t *") long image) {
        return $.image_reference(image);
    }

    // --- [ hb_raster_image_destroy ] ---

    /** {@code void hb_raster_image_destroy(hb_raster_image_t * image)} */
    public static void hb_raster_image_destroy(@NativeType("hb_raster_image_t *") long image) {
        $.image_destroy(image);
    }

    // --- [ hb_raster_image_set_user_data ] ---

    /** {@code hb_bool_t hb_raster_image_set_user_data(hb_raster_image_t * image, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_image_set_user_data(@NativeType("hb_raster_image_t *") long image, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.image_set_user_data(image, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_raster_image_get_user_data ] ---

    /** {@code void * hb_raster_image_get_user_data(hb_raster_image_t * image, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_raster_image_get_user_data(@NativeType("hb_raster_image_t *") long image, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.image_get_user_data(image, key.address());
    }

    // --- [ hb_raster_image_configure ] ---

    /** {@code hb_bool_t hb_raster_image_configure(hb_raster_image_t * image, hb_raster_format_t format, hb_raster_extents_t const * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_image_configure(@NativeType("hb_raster_image_t *") long image, @NativeType("hb_raster_format_t") int format, @NativeType("hb_raster_extents_t const *") hb_raster_extents_t extents) {
        return $.image_configure(image, format, extents.address());
    }

    // --- [ hb_raster_image_clear ] ---

    /** {@code void hb_raster_image_clear(hb_raster_image_t * image)} */
    public static void hb_raster_image_clear(@NativeType("hb_raster_image_t *") long image) {
        $.image_clear(image);
    }

    // --- [ hb_raster_image_get_buffer ] ---

    /** {@code uint8_t const * hb_raster_image_get_buffer(hb_raster_image_t * image)} */
    public static @Nullable @NativeType("uint8_t const *") ByteBuffer hb_raster_image_get_buffer(@NativeType("hb_raster_image_t *") long image, @NativeType("size_t") long length) {
        var __result = $.image_get_buffer(image);
        return memByteBufferSafe(__result, (int)length);
    }

    // --- [ hb_raster_image_get_extents ] ---

    /** {@code void hb_raster_image_get_extents(hb_raster_image_t * image, hb_raster_extents_t * extents)} */
    public static void hb_raster_image_get_extents(@NativeType("hb_raster_image_t *") long image, @NativeType("hb_raster_extents_t *") hb_raster_extents_t extents) {
        $.image_get_extents(image, extents.address());
    }

    // --- [ hb_raster_image_get_format ] ---

    /** {@code hb_raster_format_t hb_raster_image_get_format(hb_raster_image_t * image)} */
    public static @NativeType("hb_raster_format_t") int hb_raster_image_get_format(@NativeType("hb_raster_image_t *") long image) {
        return $.image_get_format(image);
    }

    // --- [ hb_raster_image_deserialize_from_png_or_fail ] ---

    /** {@code hb_bool_t hb_raster_image_deserialize_from_png_or_fail(hb_raster_image_t * image, hb_blob_t * png)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_image_deserialize_from_png_or_fail(@NativeType("hb_raster_image_t *") long image, @NativeType("hb_blob_t *") long png) {
        return $.image_deserialize_from_png_or_fail(image, png);
    }

    // --- [ hb_raster_image_serialize_to_png_or_fail ] ---

    /** {@code hb_blob_t * hb_raster_image_serialize_to_png_or_fail(hb_raster_image_t * image)} */
    public static @NativeType("hb_blob_t *") long hb_raster_image_serialize_to_png_or_fail(@NativeType("hb_raster_image_t *") long image) {
        return $.image_serialize_to_png_or_fail(image);
    }

    // --- [ hb_raster_draw_create_or_fail ] ---

    /** {@code hb_raster_draw_t * hb_raster_draw_create_or_fail(void)} */
    public static @NativeType("hb_raster_draw_t *") long hb_raster_draw_create_or_fail() {
        return $.draw_create_or_fail();
    }

    // --- [ hb_raster_draw_reference ] ---

    /** {@code hb_raster_draw_t * hb_raster_draw_reference(hb_raster_draw_t * draw)} */
    public static @NativeType("hb_raster_draw_t *") long hb_raster_draw_reference(@NativeType("hb_raster_draw_t *") long draw) {
        return $.draw_reference(draw);
    }

    // --- [ hb_raster_draw_destroy ] ---

    /** {@code void hb_raster_draw_destroy(hb_raster_draw_t * draw)} */
    public static void hb_raster_draw_destroy(@NativeType("hb_raster_draw_t *") long draw) {
        $.draw_destroy(draw);
    }

    // --- [ hb_raster_draw_set_user_data ] ---

    /** {@code hb_bool_t hb_raster_draw_set_user_data(hb_raster_draw_t * draw, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_draw_set_user_data(@NativeType("hb_raster_draw_t *") long draw, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.draw_set_user_data(draw, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_raster_draw_get_user_data ] ---

    /** {@code void * hb_raster_draw_get_user_data(hb_raster_draw_t * draw, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_raster_draw_get_user_data(@NativeType("hb_raster_draw_t *") long draw, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.draw_get_user_data(draw, key.address());
    }

    // --- [ hb_raster_draw_set_transform ] ---

    /** {@code void hb_raster_draw_set_transform(hb_raster_draw_t * draw, float xx, float yx, float xy, float yy, float dx, float dy)} */
    public static void hb_raster_draw_set_transform(@NativeType("hb_raster_draw_t *") long draw, float xx, float yx, float xy, float yy, float dx, float dy) {
        $.draw_set_transform(draw, xx, yx, xy, yy, dx, dy);
    }

    // --- [ hb_raster_draw_set_scale_factor ] ---

    /** {@code void hb_raster_draw_set_scale_factor(hb_raster_draw_t * draw, float x_scale_factor, float y_scale_factor)} */
    public static void hb_raster_draw_set_scale_factor(@NativeType("hb_raster_draw_t *") long draw, float x_scale_factor, float y_scale_factor) {
        $.draw_set_scale_factor(draw, x_scale_factor, y_scale_factor);
    }

    // --- [ hb_raster_draw_get_scale_factor ] ---

    /** {@code void hb_raster_draw_get_scale_factor(hb_raster_draw_t * draw, float * x_scale_factor, float * y_scale_factor)} */
    public static void hb_raster_draw_get_scale_factor(@NativeType("hb_raster_draw_t *") long draw, @Nullable @NativeType("float *") FloatBuffer x_scale_factor, @Nullable @NativeType("float *") FloatBuffer y_scale_factor) {
        if (CHECKS) {
            checkSafe(x_scale_factor, 1);
            checkSafe(y_scale_factor, 1);
        }
        $.draw_get_scale_factor(draw, memAddressSafe(x_scale_factor), memAddressSafe(y_scale_factor));
    }

    // --- [ hb_raster_draw_get_transform ] ---

    /** {@code void hb_raster_draw_get_transform(hb_raster_draw_t * draw, float * xx, float * yx, float * xy, float * yy, float * dx, float * dy)} */
    public static void hb_raster_draw_get_transform(@NativeType("hb_raster_draw_t *") long draw, @Nullable @NativeType("float *") FloatBuffer xx, @Nullable @NativeType("float *") FloatBuffer yx, @Nullable @NativeType("float *") FloatBuffer xy, @Nullable @NativeType("float *") FloatBuffer yy, @Nullable @NativeType("float *") FloatBuffer dx, @Nullable @NativeType("float *") FloatBuffer dy) {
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

    // --- [ hb_raster_draw_set_extents ] ---

    /** {@code void hb_raster_draw_set_extents(hb_raster_draw_t * draw, hb_raster_extents_t const * extents)} */
    public static void hb_raster_draw_set_extents(@NativeType("hb_raster_draw_t *") long draw, @NativeType("hb_raster_extents_t const *") hb_raster_extents_t extents) {
        $.draw_set_extents(draw, extents.address());
    }

    // --- [ hb_raster_draw_get_extents ] ---

    /** {@code hb_bool_t hb_raster_draw_get_extents(hb_raster_draw_t * draw, hb_raster_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_draw_get_extents(@NativeType("hb_raster_draw_t *") long draw, @NativeType("hb_raster_extents_t *") hb_raster_extents_t extents) {
        return $.draw_get_extents(draw, extents.address());
    }

    // --- [ hb_raster_draw_set_glyph_extents ] ---

    /** {@code hb_bool_t hb_raster_draw_set_glyph_extents(hb_raster_draw_t * draw, hb_glyph_extents_t const * glyph_extents)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_draw_set_glyph_extents(@NativeType("hb_raster_draw_t *") long draw, @NativeType("hb_glyph_extents_t const *") hb_glyph_extents_t glyph_extents) {
        return $.draw_set_glyph_extents(draw, glyph_extents.address());
    }

    // --- [ hb_raster_draw_get_funcs ] ---

    /** {@code hb_draw_funcs_t * hb_raster_draw_get_funcs(hb_raster_draw_t const * draw)} */
    public static @NativeType("hb_draw_funcs_t *") long hb_raster_draw_get_funcs(@NativeType("hb_raster_draw_t const *") long draw) {
        return $.draw_get_funcs(draw);
    }

    // --- [ hb_raster_draw_glyph ] ---

    /** {@code void hb_raster_draw_glyph(hb_raster_draw_t * draw, hb_font_t * font, hb_codepoint_t glyph)} */
    public static void hb_raster_draw_glyph(@NativeType("hb_raster_draw_t *") long draw, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        $.draw_glyph(draw, font, glyph);
    }

    // --- [ hb_raster_draw_glyph_or_fail ] ---

    /** {@code hb_bool_t hb_raster_draw_glyph_or_fail(hb_raster_draw_t * draw, hb_font_t * font, hb_codepoint_t glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_draw_glyph_or_fail(@NativeType("hb_raster_draw_t *") long draw, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        return $.draw_glyph_or_fail(draw, font, glyph);
    }

    // --- [ hb_raster_draw_render ] ---

    /** {@code hb_raster_image_t * hb_raster_draw_render(hb_raster_draw_t * draw)} */
    public static @NativeType("hb_raster_image_t *") long hb_raster_draw_render(@NativeType("hb_raster_draw_t *") long draw) {
        return $.draw_render(draw);
    }

    // --- [ hb_raster_draw_clear ] ---

    /** {@code void hb_raster_draw_clear(hb_raster_draw_t * draw)} */
    public static void hb_raster_draw_clear(@NativeType("hb_raster_draw_t *") long draw) {
        $.draw_clear(draw);
    }

    // --- [ hb_raster_draw_reset ] ---

    /** {@code void hb_raster_draw_reset(hb_raster_draw_t * draw)} */
    public static void hb_raster_draw_reset(@NativeType("hb_raster_draw_t *") long draw) {
        $.draw_reset(draw);
    }

    // --- [ hb_raster_draw_recycle_image ] ---

    /** {@code void hb_raster_draw_recycle_image(hb_raster_draw_t * draw, hb_raster_image_t * image)} */
    public static void hb_raster_draw_recycle_image(@NativeType("hb_raster_draw_t *") long draw, @NativeType("hb_raster_image_t *") long image) {
        $.draw_recycle_image(draw, image);
    }

    // --- [ hb_raster_paint_create_or_fail ] ---

    /** {@code hb_raster_paint_t * hb_raster_paint_create_or_fail(void)} */
    public static @NativeType("hb_raster_paint_t *") long hb_raster_paint_create_or_fail() {
        return $.paint_create_or_fail();
    }

    // --- [ hb_raster_paint_reference ] ---

    /** {@code hb_raster_paint_t * hb_raster_paint_reference(hb_raster_paint_t * paint)} */
    public static @NativeType("hb_raster_paint_t *") long hb_raster_paint_reference(@NativeType("hb_raster_paint_t *") long paint) {
        return $.paint_reference(paint);
    }

    // --- [ hb_raster_paint_destroy ] ---

    /** {@code void hb_raster_paint_destroy(hb_raster_paint_t * paint)} */
    public static void hb_raster_paint_destroy(@NativeType("hb_raster_paint_t *") long paint) {
        $.paint_destroy(paint);
    }

    // --- [ hb_raster_paint_set_user_data ] ---

    /** {@code hb_bool_t hb_raster_paint_set_user_data(hb_raster_paint_t * paint, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_paint_set_user_data(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.paint_set_user_data(paint, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_raster_paint_get_user_data ] ---

    /** {@code void * hb_raster_paint_get_user_data(hb_raster_paint_t * paint, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_raster_paint_get_user_data(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.paint_get_user_data(paint, key.address());
    }

    // --- [ hb_raster_paint_set_transform ] ---

    /** {@code void hb_raster_paint_set_transform(hb_raster_paint_t * paint, float xx, float yx, float xy, float yy, float dx, float dy)} */
    public static void hb_raster_paint_set_transform(@NativeType("hb_raster_paint_t *") long paint, float xx, float yx, float xy, float yy, float dx, float dy) {
        $.paint_set_transform(paint, xx, yx, xy, yy, dx, dy);
    }

    // --- [ hb_raster_paint_get_transform ] ---

    /** {@code void hb_raster_paint_get_transform(hb_raster_paint_t * paint, float * xx, float * yx, float * xy, float * yy, float * dx, float * dy)} */
    public static void hb_raster_paint_get_transform(@NativeType("hb_raster_paint_t *") long paint, @Nullable @NativeType("float *") FloatBuffer xx, @Nullable @NativeType("float *") FloatBuffer yx, @Nullable @NativeType("float *") FloatBuffer xy, @Nullable @NativeType("float *") FloatBuffer yy, @Nullable @NativeType("float *") FloatBuffer dx, @Nullable @NativeType("float *") FloatBuffer dy) {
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

    // --- [ hb_raster_paint_set_scale_factor ] ---

    /** {@code void hb_raster_paint_set_scale_factor(hb_raster_paint_t * paint, float x_scale_factor, float y_scale_factor)} */
    public static void hb_raster_paint_set_scale_factor(@NativeType("hb_raster_paint_t *") long paint, float x_scale_factor, float y_scale_factor) {
        $.paint_set_scale_factor(paint, x_scale_factor, y_scale_factor);
    }

    // --- [ hb_raster_paint_get_scale_factor ] ---

    /** {@code void hb_raster_paint_get_scale_factor(hb_raster_paint_t * paint, float * x_scale_factor, float * y_scale_factor)} */
    public static void hb_raster_paint_get_scale_factor(@NativeType("hb_raster_paint_t *") long paint, @Nullable @NativeType("float *") FloatBuffer x_scale_factor, @Nullable @NativeType("float *") FloatBuffer y_scale_factor) {
        if (CHECKS) {
            checkSafe(x_scale_factor, 1);
            checkSafe(y_scale_factor, 1);
        }
        $.paint_get_scale_factor(paint, memAddressSafe(x_scale_factor), memAddressSafe(y_scale_factor));
    }

    // --- [ hb_raster_paint_set_extents ] ---

    /** {@code void hb_raster_paint_set_extents(hb_raster_paint_t * paint, hb_raster_extents_t const * extents)} */
    public static void hb_raster_paint_set_extents(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_raster_extents_t const *") hb_raster_extents_t extents) {
        $.paint_set_extents(paint, extents.address());
    }

    // --- [ hb_raster_paint_get_extents ] ---

    /** {@code hb_bool_t hb_raster_paint_get_extents(hb_raster_paint_t * paint, hb_raster_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_paint_get_extents(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_raster_extents_t *") hb_raster_extents_t extents) {
        return $.paint_get_extents(paint, extents.address());
    }

    // --- [ hb_raster_paint_set_glyph_extents ] ---

    /** {@code hb_bool_t hb_raster_paint_set_glyph_extents(hb_raster_paint_t * paint, hb_glyph_extents_t const * glyph_extents)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_paint_set_glyph_extents(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_glyph_extents_t const *") hb_glyph_extents_t glyph_extents) {
        return $.paint_set_glyph_extents(paint, glyph_extents.address());
    }

    // --- [ hb_raster_paint_set_foreground ] ---

    /** {@code void hb_raster_paint_set_foreground(hb_raster_paint_t * paint, hb_color_t foreground)} */
    public static void hb_raster_paint_set_foreground(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_color_t") int foreground) {
        $.paint_set_foreground(paint, foreground);
    }

    // --- [ hb_raster_paint_get_foreground ] ---

    /** {@code hb_color_t hb_raster_paint_get_foreground(hb_raster_paint_t const * paint)} */
    public static @NativeType("hb_color_t") int hb_raster_paint_get_foreground(@NativeType("hb_raster_paint_t const *") long paint) {
        return $.paint_get_foreground(paint);
    }

    // --- [ hb_raster_paint_set_background ] ---

    /** {@code void hb_raster_paint_set_background(hb_raster_paint_t * paint, hb_color_t background)} */
    public static void hb_raster_paint_set_background(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_color_t") int background) {
        $.paint_set_background(paint, background);
    }

    // --- [ hb_raster_paint_get_background ] ---

    /** {@code hb_color_t hb_raster_paint_get_background(hb_raster_paint_t const * paint)} */
    public static @NativeType("hb_color_t") int hb_raster_paint_get_background(@NativeType("hb_raster_paint_t const *") long paint) {
        return $.paint_get_background(paint);
    }

    // --- [ hb_raster_paint_set_palette ] ---

    /** {@code void hb_raster_paint_set_palette(hb_raster_paint_t * paint, unsigned palette)} */
    public static void hb_raster_paint_set_palette(@NativeType("hb_raster_paint_t *") long paint, @NativeType("unsigned") int palette) {
        $.paint_set_palette(paint, palette);
    }

    // --- [ hb_raster_paint_get_palette ] ---

    /** {@code unsigned hb_raster_paint_get_palette(hb_raster_paint_t const * paint)} */
    public static @NativeType("unsigned") int hb_raster_paint_get_palette(@NativeType("hb_raster_paint_t const *") long paint) {
        return $.paint_get_palette(paint);
    }

    // --- [ hb_raster_paint_clear_custom_palette_colors ] ---

    /** {@code void hb_raster_paint_clear_custom_palette_colors(hb_raster_paint_t * paint)} */
    public static void hb_raster_paint_clear_custom_palette_colors(@NativeType("hb_raster_paint_t *") long paint) {
        $.paint_clear_custom_palette_colors(paint);
    }

    // --- [ hb_raster_paint_set_custom_palette_color ] ---

    /** {@code hb_bool_t hb_raster_paint_set_custom_palette_color(hb_raster_paint_t * paint, unsigned int color_index, hb_color_t color)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_paint_set_custom_palette_color(@NativeType("hb_raster_paint_t *") long paint, @NativeType("unsigned int") int color_index, @NativeType("hb_color_t") int color) {
        return $.paint_set_custom_palette_color(paint, color_index, color);
    }

    // --- [ hb_raster_paint_get_funcs ] ---

    /** {@code hb_paint_funcs_t * hb_raster_paint_get_funcs(hb_raster_paint_t const * paint)} */
    public static @NativeType("hb_paint_funcs_t *") long hb_raster_paint_get_funcs(@NativeType("hb_raster_paint_t const *") long paint) {
        return $.paint_get_funcs(paint);
    }

    // --- [ hb_raster_paint_glyph ] ---

    /** {@code void hb_raster_paint_glyph(hb_raster_paint_t * paint, hb_font_t * font, hb_codepoint_t glyph)} */
    public static void hb_raster_paint_glyph(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        $.paint_glyph(paint, font, glyph);
    }

    // --- [ hb_raster_paint_glyph_or_fail ] ---

    /** {@code hb_bool_t hb_raster_paint_glyph_or_fail(hb_raster_paint_t * paint, hb_font_t * font, hb_codepoint_t glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_raster_paint_glyph_or_fail(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        return $.paint_glyph_or_fail(paint, font, glyph);
    }

    // --- [ hb_raster_paint_render ] ---

    /** {@code hb_raster_image_t * hb_raster_paint_render(hb_raster_paint_t * paint)} */
    public static @NativeType("hb_raster_image_t *") long hb_raster_paint_render(@NativeType("hb_raster_paint_t *") long paint) {
        return $.paint_render(paint);
    }

    // --- [ hb_raster_paint_clear ] ---

    /** {@code void hb_raster_paint_clear(hb_raster_paint_t * paint)} */
    public static void hb_raster_paint_clear(@NativeType("hb_raster_paint_t *") long paint) {
        $.paint_clear(paint);
    }

    // --- [ hb_raster_paint_reset ] ---

    /** {@code void hb_raster_paint_reset(hb_raster_paint_t * paint)} */
    public static void hb_raster_paint_reset(@NativeType("hb_raster_paint_t *") long paint) {
        $.paint_reset(paint);
    }

    // --- [ hb_raster_paint_recycle_image ] ---

    /** {@code void hb_raster_paint_recycle_image(hb_raster_paint_t * paint, hb_raster_image_t * image)} */
    public static void hb_raster_paint_recycle_image(@NativeType("hb_raster_paint_t *") long paint, @NativeType("hb_raster_image_t *") long image) {
        $.paint_recycle_image(paint, image);
    }

}