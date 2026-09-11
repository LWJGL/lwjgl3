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

public class HarfBuzzGPU {

    static {
        HarfBuzz.getLibrary();
    }

    private static final SharedLibrary HARFBUZZ = Library.loadNative(HarfBuzzGPU.class, "org.lwjgl.harfbuzz", Configuration.HARFBUZZ_GPU_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("harfbuzz-gpu")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(HARFBUZZ, HarfBuzz.LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("hb_gpu_")
    public interface Binding {
        @FFMPointer long shader_source(@FFMUnsigned int stage, @FFMUnsigned int lang);
        @FFMPointer long draw_shader_source(@FFMUnsigned int stage, @FFMUnsigned int lang);
        @FFMPointer long draw_create_or_fail();
        @FFMPointer long draw_reference(@FFMPointer long draw);
        void draw_destroy(@FFMPointer long draw);
        @FFMBooleanInt boolean draw_set_user_data(@FFMPointer long draw, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long draw_get_user_data(@FFMPointer long draw, @FFMPointer long key);
        void draw_set_scale(@FFMPointer long draw, int x_scale, int y_scale);
        void draw_get_scale(@FFMPointer long draw, @FFMNullable @FFMPointer long x_scale, @FFMNullable @FFMPointer long y_scale);
        @FFMPointer long draw_get_funcs(@FFMPointer long draw);
        void draw_glyph(@FFMPointer long draw, @FFMPointer long font, @FFMUnsigned int glyph);
        @FFMBooleanInt boolean draw_glyph_or_fail(@FFMPointer long draw, @FFMPointer long font, @FFMUnsigned int glyph);
        @FFMPointer long draw_encode(@FFMPointer long draw, @FFMNullable @FFMPointer long extents);
        void draw_clear(@FFMPointer long draw);
        void draw_reset(@FFMPointer long draw);
        void draw_recycle_blob(@FFMPointer long draw, @FFMPointer long blob);
        @FFMPointer long paint_create_or_fail();
        @FFMPointer long paint_reference(@FFMPointer long paint);
        void paint_destroy(@FFMPointer long paint);
        @FFMBooleanInt boolean paint_set_user_data(@FFMPointer long paint, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long paint_get_user_data(@FFMPointer long paint, @FFMPointer long key);
        @FFMPointer long paint_get_funcs(@FFMPointer long paint);
        void paint_set_palette(@FFMPointer long paint, @FFMUnsigned int palette);
        int paint_get_palette(@FFMPointer long paint);
        void paint_clear_custom_palette_colors(@FFMPointer long paint);
        @FFMBooleanInt boolean paint_set_custom_palette_color(@FFMPointer long paint, @FFMUnsigned int color_index, @FFMUnsigned int color);
        void paint_set_scale(@FFMPointer long paint, int x_scale, int y_scale);
        void paint_get_scale(@FFMPointer long paint, @FFMNullable @FFMPointer long x_scale, @FFMNullable @FFMPointer long y_scale);
        void paint_glyph(@FFMPointer long paint, @FFMPointer long font, @FFMUnsigned int glyph);
        @FFMBooleanInt boolean paint_glyph_or_fail(@FFMPointer long paint, @FFMPointer long font, @FFMUnsigned int glyph);
        @FFMPointer long paint_encode(@FFMPointer long paint, @FFMPointer long extents);
        void paint_clear(@FFMPointer long paint);
        void paint_reset(@FFMPointer long paint);
        void paint_recycle_blob(@FFMPointer long paint, @FFMPointer long blob);
        @FFMPointer long paint_shader_source(@FFMUnsigned int stage, @FFMUnsigned int lang);
    }

    /** Returns the harfbuzz {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return HARFBUZZ;
    }

    public static final int
        HB_GPU_SHADER_LANG_INVALID = 0,
        HB_GPU_SHADER_LANG_GLSL    = 1,
        HB_GPU_SHADER_LANG_WGSL    = 2,
        HB_GPU_SHADER_LANG_MSL     = 3,
        HB_GPU_SHADER_LANG_HLSL    = 4;

    public static final int
        HB_GPU_SHADER_STAGE_VERTEX   = 0,
        HB_GPU_SHADER_STAGE_FRAGMENT = 1;

    protected HarfBuzzGPU() {
        throw new UnsupportedOperationException();
    }

    // --- [ hb_gpu_shader_source ] ---

    /** {@code char const * hb_gpu_shader_source(hb_gpu_shader_stage_t stage, hb_gpu_shader_lang_t lang)} */
    public static @Nullable @NativeType("char const *") String hb_gpu_shader_source(@NativeType("hb_gpu_shader_stage_t") int stage, @NativeType("hb_gpu_shader_lang_t") int lang) {
        var __result = $.shader_source(stage, lang);
        return memUTF8Safe(__result);
    }

    // --- [ hb_gpu_draw_shader_source ] ---

    /** {@code char const * hb_gpu_draw_shader_source(hb_gpu_shader_stage_t stage, hb_gpu_shader_lang_t lang)} */
    public static @Nullable @NativeType("char const *") String hb_gpu_draw_shader_source(@NativeType("hb_gpu_shader_stage_t") int stage, @NativeType("hb_gpu_shader_lang_t") int lang) {
        var __result = $.draw_shader_source(stage, lang);
        return memUTF8Safe(__result);
    }

    // --- [ hb_gpu_draw_create_or_fail ] ---

    /** {@code hb_gpu_draw_t * hb_gpu_draw_create_or_fail(void)} */
    public static @NativeType("hb_gpu_draw_t *") long hb_gpu_draw_create_or_fail() {
        return $.draw_create_or_fail();
    }

    // --- [ hb_gpu_draw_reference ] ---

    /** {@code hb_gpu_draw_t * hb_gpu_draw_reference(hb_gpu_draw_t * draw)} */
    public static @NativeType("hb_gpu_draw_t *") long hb_gpu_draw_reference(@NativeType("hb_gpu_draw_t *") long draw) {
        return $.draw_reference(draw);
    }

    // --- [ hb_gpu_draw_destroy ] ---

    /** {@code void hb_gpu_draw_destroy(hb_gpu_draw_t * draw)} */
    public static void hb_gpu_draw_destroy(@NativeType("hb_gpu_draw_t *") long draw) {
        $.draw_destroy(draw);
    }

    // --- [ hb_gpu_draw_set_user_data ] ---

    /** {@code hb_bool_t hb_gpu_draw_set_user_data(hb_gpu_draw_t * draw, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_gpu_draw_set_user_data(@NativeType("hb_gpu_draw_t *") long draw, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.draw_set_user_data(draw, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_gpu_draw_get_user_data ] ---

    /** {@code void * hb_gpu_draw_get_user_data(hb_gpu_draw_t const * draw, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_gpu_draw_get_user_data(@NativeType("hb_gpu_draw_t const *") long draw, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.draw_get_user_data(draw, key.address());
    }

    // --- [ hb_gpu_draw_set_scale ] ---

    /** {@code void hb_gpu_draw_set_scale(hb_gpu_draw_t * draw, int x_scale, int y_scale)} */
    public static void hb_gpu_draw_set_scale(@NativeType("hb_gpu_draw_t *") long draw, int x_scale, int y_scale) {
        $.draw_set_scale(draw, x_scale, y_scale);
    }

    // --- [ hb_gpu_draw_get_scale ] ---

    /** {@code void hb_gpu_draw_get_scale(hb_gpu_draw_t const * draw, int * x_scale, int * y_scale)} */
    public static void hb_gpu_draw_get_scale(@NativeType("hb_gpu_draw_t const *") long draw, @Nullable @NativeType("int *") IntBuffer x_scale, @Nullable @NativeType("int *") IntBuffer y_scale) {
        if (CHECKS) {
            checkSafe(x_scale, 1);
            checkSafe(y_scale, 1);
        }
        $.draw_get_scale(draw, memAddressSafe(x_scale), memAddressSafe(y_scale));
    }

    // --- [ hb_gpu_draw_get_funcs ] ---

    /** {@code hb_draw_funcs_t * hb_gpu_draw_get_funcs(hb_gpu_draw_t const * draw)} */
    public static @NativeType("hb_draw_funcs_t *") long hb_gpu_draw_get_funcs(@NativeType("hb_gpu_draw_t const *") long draw) {
        return $.draw_get_funcs(draw);
    }

    // --- [ hb_gpu_draw_glyph ] ---

    /** {@code void hb_gpu_draw_glyph(hb_gpu_draw_t * draw, hb_font_t * font, hb_codepoint_t glyph)} */
    public static void hb_gpu_draw_glyph(@NativeType("hb_gpu_draw_t *") long draw, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        $.draw_glyph(draw, font, glyph);
    }

    // --- [ hb_gpu_draw_glyph_or_fail ] ---

    /** {@code hb_bool_t hb_gpu_draw_glyph_or_fail(hb_gpu_draw_t * draw, hb_font_t * font, hb_codepoint_t glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_gpu_draw_glyph_or_fail(@NativeType("hb_gpu_draw_t *") long draw, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        return $.draw_glyph_or_fail(draw, font, glyph);
    }

    // --- [ hb_gpu_draw_encode ] ---

    /** {@code hb_blob_t * hb_gpu_draw_encode(hb_gpu_draw_t * draw, hb_glyph_extents_t * extents)} */
    public static @NativeType("hb_blob_t *") long hb_gpu_draw_encode(@NativeType("hb_gpu_draw_t *") long draw, @Nullable @NativeType("hb_glyph_extents_t *") hb_glyph_extents_t extents) {
        return $.draw_encode(draw, memAddressSafe(extents));
    }

    // --- [ hb_gpu_draw_clear ] ---

    /** {@code void hb_gpu_draw_clear(hb_gpu_draw_t * draw)} */
    public static void hb_gpu_draw_clear(@NativeType("hb_gpu_draw_t *") long draw) {
        $.draw_clear(draw);
    }

    // --- [ hb_gpu_draw_reset ] ---

    /** {@code void hb_gpu_draw_reset(hb_gpu_draw_t * draw)} */
    public static void hb_gpu_draw_reset(@NativeType("hb_gpu_draw_t *") long draw) {
        $.draw_reset(draw);
    }

    // --- [ hb_gpu_draw_recycle_blob ] ---

    /** {@code void hb_gpu_draw_recycle_blob(hb_gpu_draw_t * draw, hb_blob_t * blob)} */
    public static void hb_gpu_draw_recycle_blob(@NativeType("hb_gpu_draw_t *") long draw, @NativeType("hb_blob_t *") long blob) {
        $.draw_recycle_blob(draw, blob);
    }

    // --- [ hb_gpu_paint_create_or_fail ] ---

    /** {@code hb_gpu_paint_t * hb_gpu_paint_create_or_fail(void)} */
    public static @NativeType("hb_gpu_paint_t *") long hb_gpu_paint_create_or_fail() {
        return $.paint_create_or_fail();
    }

    // --- [ hb_gpu_paint_reference ] ---

    /** {@code hb_gpu_paint_t * hb_gpu_paint_reference(hb_gpu_paint_t * paint)} */
    public static @NativeType("hb_gpu_paint_t *") long hb_gpu_paint_reference(@NativeType("hb_gpu_paint_t *") long paint) {
        return $.paint_reference(paint);
    }

    // --- [ hb_gpu_paint_destroy ] ---

    /** {@code void hb_gpu_paint_destroy(hb_gpu_paint_t * paint)} */
    public static void hb_gpu_paint_destroy(@NativeType("hb_gpu_paint_t *") long paint) {
        $.paint_destroy(paint);
    }

    // --- [ hb_gpu_paint_set_user_data ] ---

    /** {@code hb_bool_t hb_gpu_paint_set_user_data(hb_gpu_paint_t * paint, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_gpu_paint_set_user_data(@NativeType("hb_gpu_paint_t *") long paint, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.paint_set_user_data(paint, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_gpu_paint_get_user_data ] ---

    /** {@code void * hb_gpu_paint_get_user_data(hb_gpu_paint_t const * paint, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_gpu_paint_get_user_data(@NativeType("hb_gpu_paint_t const *") long paint, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.paint_get_user_data(paint, key.address());
    }

    // --- [ hb_gpu_paint_get_funcs ] ---

    /** {@code hb_paint_funcs_t * hb_gpu_paint_get_funcs(hb_gpu_paint_t const * paint)} */
    public static @NativeType("hb_paint_funcs_t *") long hb_gpu_paint_get_funcs(@NativeType("hb_gpu_paint_t const *") long paint) {
        return $.paint_get_funcs(paint);
    }

    // --- [ hb_gpu_paint_set_palette ] ---

    /** {@code void hb_gpu_paint_set_palette(hb_gpu_paint_t * paint, unsigned palette)} */
    public static void hb_gpu_paint_set_palette(@NativeType("hb_gpu_paint_t *") long paint, @NativeType("unsigned") int palette) {
        $.paint_set_palette(paint, palette);
    }

    // --- [ hb_gpu_paint_get_palette ] ---

    /** {@code unsigned hb_gpu_paint_get_palette(hb_gpu_paint_t const * paint)} */
    public static @NativeType("unsigned") int hb_gpu_paint_get_palette(@NativeType("hb_gpu_paint_t const *") long paint) {
        return $.paint_get_palette(paint);
    }

    // --- [ hb_gpu_paint_clear_custom_palette_colors ] ---

    /** {@code void hb_gpu_paint_clear_custom_palette_colors(hb_gpu_paint_t * paint)} */
    public static void hb_gpu_paint_clear_custom_palette_colors(@NativeType("hb_gpu_paint_t *") long paint) {
        $.paint_clear_custom_palette_colors(paint);
    }

    // --- [ hb_gpu_paint_set_custom_palette_color ] ---

    /** {@code hb_bool_t hb_gpu_paint_set_custom_palette_color(hb_gpu_paint_t * paint, unsigned int color_index, hb_color_t color)} */
    public static @NativeType("hb_bool_t") boolean hb_gpu_paint_set_custom_palette_color(@NativeType("hb_gpu_paint_t *") long paint, @NativeType("unsigned int") int color_index, @NativeType("hb_color_t") int color) {
        return $.paint_set_custom_palette_color(paint, color_index, color);
    }

    // --- [ hb_gpu_paint_set_scale ] ---

    /** {@code void hb_gpu_paint_set_scale(hb_gpu_paint_t * paint, int x_scale, int y_scale)} */
    public static void hb_gpu_paint_set_scale(@NativeType("hb_gpu_paint_t *") long paint, int x_scale, int y_scale) {
        $.paint_set_scale(paint, x_scale, y_scale);
    }

    // --- [ hb_gpu_paint_get_scale ] ---

    /** {@code void hb_gpu_paint_get_scale(hb_gpu_paint_t const * paint, int * x_scale, int * y_scale)} */
    public static void hb_gpu_paint_get_scale(@NativeType("hb_gpu_paint_t const *") long paint, @Nullable @NativeType("int *") IntBuffer x_scale, @Nullable @NativeType("int *") IntBuffer y_scale) {
        if (CHECKS) {
            checkSafe(x_scale, 1);
            checkSafe(y_scale, 1);
        }
        $.paint_get_scale(paint, memAddressSafe(x_scale), memAddressSafe(y_scale));
    }

    // --- [ hb_gpu_paint_glyph ] ---

    /** {@code void hb_gpu_paint_glyph(hb_gpu_paint_t * paint, hb_font_t * font, hb_codepoint_t glyph)} */
    public static void hb_gpu_paint_glyph(@NativeType("hb_gpu_paint_t *") long paint, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        $.paint_glyph(paint, font, glyph);
    }

    // --- [ hb_gpu_paint_glyph_or_fail ] ---

    /** {@code hb_bool_t hb_gpu_paint_glyph_or_fail(hb_gpu_paint_t * paint, hb_font_t * font, hb_codepoint_t glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_gpu_paint_glyph_or_fail(@NativeType("hb_gpu_paint_t *") long paint, @NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        return $.paint_glyph_or_fail(paint, font, glyph);
    }

    // --- [ hb_gpu_paint_encode ] ---

    /** {@code hb_blob_t * hb_gpu_paint_encode(hb_gpu_paint_t * paint, hb_glyph_extents_t * extents)} */
    public static @NativeType("hb_blob_t *") long hb_gpu_paint_encode(@NativeType("hb_gpu_paint_t *") long paint, @NativeType("hb_glyph_extents_t *") hb_glyph_extents_t extents) {
        return $.paint_encode(paint, extents.address());
    }

    // --- [ hb_gpu_paint_clear ] ---

    /** {@code void hb_gpu_paint_clear(hb_gpu_paint_t * paint)} */
    public static void hb_gpu_paint_clear(@NativeType("hb_gpu_paint_t *") long paint) {
        $.paint_clear(paint);
    }

    // --- [ hb_gpu_paint_reset ] ---

    /** {@code void hb_gpu_paint_reset(hb_gpu_paint_t * paint)} */
    public static void hb_gpu_paint_reset(@NativeType("hb_gpu_paint_t *") long paint) {
        $.paint_reset(paint);
    }

    // --- [ hb_gpu_paint_recycle_blob ] ---

    /** {@code void hb_gpu_paint_recycle_blob(hb_gpu_paint_t * paint, hb_blob_t * blob)} */
    public static void hb_gpu_paint_recycle_blob(@NativeType("hb_gpu_paint_t *") long paint, @NativeType("hb_blob_t *") long blob) {
        $.paint_recycle_blob(paint, blob);
    }

    // --- [ hb_gpu_paint_shader_source ] ---

    /** {@code char const * hb_gpu_paint_shader_source(hb_gpu_shader_stage_t stage, hb_gpu_shader_lang_t lang)} */
    public static @Nullable @NativeType("char const *") String hb_gpu_paint_shader_source(@NativeType("hb_gpu_shader_stage_t") int stage, @NativeType("hb_gpu_shader_lang_t") int lang) {
        var __result = $.paint_shader_source(stage, lang);
        return memUTF8Safe(__result);
    }

}