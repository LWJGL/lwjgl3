/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package harfbuzz.templates

import org.lwjgl.generator.*
import harfbuzz.*

val hb_vector = "HarfBuzzVector".nativeClass(Module.HARFBUZZ, prefix = "HB_VECTOR", prefixMethod = "hb_vector_", binding = HARFBUZZ_VECTOR_BINDING) {
	javaImport("static org.lwjgl.util.harfbuzz.HarfBuzz.*")

	hb_vector_format_t.values(
		"FORMAT_INVALID".."HB_TAG_NONE",
		"FORMAT_SVG".."HB_TAG ('s','v','g',' ')",
		"FORMAT_PDF".."HB_TAG ('p','d','f',' ')"
	)

	hb_vector_extents_mode_t.values(
		"EXTENTS_MODE_NONE".."0",
		"EXTENTS_MODE_EXPAND"
	)

	hb_vector_draw_t.p(
		"draw_create_or_fail",

		hb_vector_format_t("format")
	)

	hb_vector_draw_t.p(
		"draw_reference",

		hb_vector_draw_t.p("draw")
	)

	void(
		"draw_destroy",

		hb_vector_draw_t.p("draw")
	)

	hb_bool_t(
		"draw_set_user_data",

		hb_vector_draw_t.p("draw"),
		hb_user_data_key_t.p("key"),
		nullable..opaque_p("data"),
		nullable..hb_destroy_func_t("destroy"),
		hb_bool_t("replace")
	)

	opaque_p(
		"draw_get_user_data",

		hb_vector_draw_t.const.p("draw"),
		hb_user_data_key_t.p("key")
	)

	void(
		"draw_set_transform",

		hb_vector_draw_t.p("draw"),
		float("xx"), float("yx"),
		float("xy"), float("yy"),
		float("dx"), float("dy")
	)

	void(
		"draw_get_transform",

		hb_vector_draw_t.const.p("draw"),
		Check(1)..nullable..float.p("xx"), Check(1)..nullable..float.p("yx"),
		Check(1)..nullable..float.p("xy"), Check(1)..nullable..float.p("yy"),
		Check(1)..nullable..float.p("dx"), Check(1)..nullable..float.p("dy")
	)

	void(
		"draw_set_scale_factor",

		hb_vector_draw_t.p("draw"),
		float("x_scale_factor"),
		float("y_scale_factor")
	)

	void(
		"draw_get_scale_factor",

		hb_vector_draw_t.const.p("draw"),
		Check(1)..nullable..float.p("x_scale_factor"),
		Check(1)..nullable..float.p("y_scale_factor")
	)

	void(
		"draw_set_extents",

		hb_vector_draw_t.p("draw"),
		hb_vector_extents_t.const.p("extents")
	)

	hb_bool_t(
		"draw_get_extents",

		hb_vector_draw_t.const.p("draw"),
		hb_vector_extents_t.p("extents")
	)

	hb_bool_t(
		"draw_set_glyph_extents",

		hb_vector_draw_t.p("draw"),
		hb_glyph_extents_t.const.p("glyph_extents")
	)

	hb_vector_format_t(
		"draw_get_format",

		hb_vector_draw_t.const.p("draw")
	)

	hb_draw_funcs_t.p(
		"draw_get_funcs",

		hb_vector_draw_t.const.p("draw")
	)

	void(
		"draw_new_path",

		hb_vector_draw_t.p("draw")
	)

	void(
		"draw_glyph",

		hb_vector_draw_t.p("draw"),
		hb_font_t.p("font"),
		hb_codepoint_t("glyph"),
		hb_vector_extents_mode_t("extents_mode")
	)

	hb_bool_t(
		"draw_glyph_or_fail",

		hb_vector_draw_t.p("draw"),
		hb_font_t.p("font"),
		hb_codepoint_t("glyph"),
		hb_vector_extents_mode_t("extents_mode")
	)

	void(
		"draw_set_precision",

		hb_vector_draw_t.p("draw"),
		unsigned("precision")
	)

	unsigned(
		"draw_get_precision",

		hb_vector_draw_t.const.p("draw")
	)

	void(
		"draw_set_foreground",

		hb_vector_draw_t.p("draw"),
		hb_color_t("foreground")
	)

	hb_color_t(
		"draw_get_foreground",

		hb_vector_draw_t.const.p("draw")
	)

	void(
		"draw_set_background",

		hb_vector_draw_t.p("draw"),
		hb_color_t("background")
	)

	hb_color_t(
		"draw_get_background",

		hb_vector_draw_t.const.p("draw")
	)

	hb_blob_t.p(
		"draw_render",

		hb_vector_draw_t.p("draw")
	)

	void(
		"draw_clear",

		hb_vector_draw_t.p("draw")
	)

	void(
		"draw_reset",

		hb_vector_draw_t.p("draw")
	)

	void(
		"draw_recycle_blob",

		hb_vector_draw_t.p("draw"),
		hb_blob_t.p("blob")
	)

	hb_vector_paint_t.p(
		"paint_create_or_fail",

		hb_vector_format_t("format")
	)

	hb_vector_paint_t.p(
		"paint_reference",

		hb_vector_paint_t.p("paint")
	)

	void(
		"paint_destroy",

		hb_vector_paint_t.p("paint")
	)

	hb_bool_t(
		"paint_set_user_data",

		hb_vector_paint_t.p("paint"),
		hb_user_data_key_t.p("key"),
		nullable..opaque_p("data"),
		nullable..hb_destroy_func_t("destroy"),
		hb_bool_t("replace")
	)

	opaque_p(
		"paint_get_user_data",

		hb_vector_paint_t.const.p("paint"),
		hb_user_data_key_t.p("key")
	)

	void(
		"paint_set_transform",

		hb_vector_paint_t.p("paint"),
		float("xx"), float("yx"),
		float("xy"), float("yy"),
		float("dx"), float("dy")
	)

	void(
		"paint_get_transform",

		hb_vector_paint_t.const.p("paint"),
		Check(1)..nullable..float.p("xx"), Check(1)..nullable..float.p("yx"),
		Check(1)..nullable..float.p("xy"), Check(1)..nullable..float.p("yy"),
		Check(1)..nullable..float.p("dx"), Check(1)..nullable..float.p("dy")
	)

	void(
		"paint_set_scale_factor",

		hb_vector_paint_t.p("paint"),
		float("x_scale_factor"),
		float("y_scale_factor")
	)

	void(
		"paint_get_scale_factor",

		hb_vector_paint_t.const.p("paint"),
		Check(1)..nullable..float.p("x_scale_factor"),
		Check(1)..nullable..float.p("y_scale_factor")
	)

	void(
		"paint_set_extents",

		hb_vector_paint_t.p("paint"),
		hb_vector_extents_t.const.p("extents")
	)

	hb_bool_t(
		"paint_get_extents",

		hb_vector_paint_t.const.p("paint"),
		hb_vector_extents_t.p("extents")
	)

	hb_bool_t(
		"paint_set_glyph_extents",

		hb_vector_paint_t.p("paint"),
		hb_glyph_extents_t.const.p("glyph_extents")
	)

	void(
		"paint_set_foreground",

		hb_vector_paint_t.p("paint"),
		hb_color_t("foreground")
	)

	hb_color_t(
		"paint_get_foreground",

		hb_vector_paint_t.const.p("paint")
	)

	void(
		"paint_set_background",

		hb_vector_paint_t.p("paint"),
		hb_color_t("background")
	)

	hb_color_t(
		"paint_get_background",

		hb_vector_paint_t.const.p("paint")
	)

	void(
		"paint_set_palette",

		hb_vector_paint_t.p("paint"),
		int("palette")
	)

	int(
		"paint_get_palette",

		hb_vector_paint_t.const.p("paint")
	)

	void(
		"paint_set_custom_palette_color",

		hb_vector_paint_t.p("paint"),
		unsigned_int("color_index"),
		hb_color_t("color")
	)

	void(
		"paint_clear_custom_palette_colors",

		hb_vector_paint_t.p("paint")
	)

	hb_vector_format_t(
		"paint_get_format",

		hb_vector_paint_t.const.p("paint")
	)

	hb_paint_funcs_t.p(
		"paint_get_funcs",

		hb_vector_paint_t.const.p("paint")
	)

	void(
		"paint_glyph",

		hb_vector_paint_t.p("paint"),
		hb_font_t.p("font"),
		hb_codepoint_t("glyph"),
		hb_vector_extents_mode_t("extents_mode")
	)

	hb_bool_t(
		"paint_glyph_or_fail",

		hb_vector_paint_t.p("paint"),
		hb_font_t.p("font"),
		hb_codepoint_t("glyph"),
		hb_vector_extents_mode_t("extents_mode")
	)

	void(
		"paint_set_precision",

		hb_vector_paint_t.p("paint"),
		unsigned("precision")
	)

	unsigned(
		"paint_get_precision",

		hb_vector_paint_t.const.p("paint")
	)

	void(
		"paint_set_svg_prefix",

		hb_vector_paint_t.p("paint"),
		nullable..charASCII.const.p("prefix")
	)

	charASCII.const.p(
		"paint_get_svg_prefix",

		hb_vector_paint_t.const.p("paint")
	)

	hb_blob_t.p(
		"paint_render",

		hb_vector_paint_t.p("paint")
	)

	void(
		"paint_clear",

		hb_vector_paint_t.p("paint")
	)

	void(
		"paint_reset",

		hb_vector_paint_t.p("paint")
	)

	void(
		"paint_recycle_blob",

		hb_vector_paint_t.p("paint"),
		hb_blob_t.p("blob")
	)
}