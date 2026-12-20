/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.harfbuzz;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class HarfBuzz {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary HARFBUZZ = switch (Configuration.HARFBUZZ_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("harfbuzz"))) {
        case SharedLibrary library -> library;
        case String name when "freetype".equals(name) -> {
            try {
                yield (SharedLibrary)Class
                    .forName("org.lwjgl.util.freetype.FreeType")
                    .getMethod("getLibrary")
                    .invoke(null, (Object[])null);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        case String name -> Library.loadNative(HarfBuzz.class, "org.lwjgl.harfbuzz", name, true);
        case Object value -> throw new ClassCastException("Unsupported HARFBUZZ_LIBRARY_NAME value: " + value);
    };

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(HARFBUZZ, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("hb_")
    public interface Binding {
        int tag_from_string(@FFMPointer long str, int len);
        void tag_to_string(@FFMUnsigned int tag, @FFMPointer long buf);
        int direction_from_string(@FFMPointer long str, int len);
        @FFMPointer long direction_to_string(@FFMUnsigned int direction);
        @FFMPointer long language_from_string(@FFMPointer long str, int len);
        @FFMPointer long language_to_string(@FFMPointer long language);
        @FFMPointer long language_get_default();
        @FFMBooleanInt boolean language_matches(@FFMPointer long language, @FFMPointer long specific);
        int script_from_iso15924_tag(@FFMUnsigned int tag);
        int script_from_string(@FFMPointer long str, int len);
        int script_to_iso15924_tag(@FFMUnsigned int script);
        int script_get_horizontal_direction(@FFMUnsigned int script);
        @FFMBooleanInt boolean feature_from_string(@FFMPointer long str, int len, @FFMPointer long feature);
        void feature_to_string(@FFMPointer long feature, @FFMPointer long buf, @FFMUnsigned int size);
        @FFMBooleanInt boolean variation_from_string(@FFMPointer long str, int len, @FFMPointer long variation);
        void variation_to_string(@FFMPointer long variation, @FFMPointer long buf, @FFMUnsigned int size);
        byte color_get_alpha(@FFMUnsigned int color);
        byte color_get_red(@FFMUnsigned int color);
        byte color_get_green(@FFMUnsigned int color);
        byte color_get_blue(@FFMUnsigned int color);
        @FFMPointer long blob_create(@FFMPointer long data, @FFMUnsigned int length, @FFMUnsigned int mode, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        @FFMPointer long blob_create_or_fail(@FFMPointer long data, @FFMUnsigned int length, @FFMUnsigned int mode, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        @FFMPointer long blob_create_from_file(@FFMPointer long file_name);
        @FFMPointer long blob_create_from_file_or_fail(@FFMPointer long file_name);
        @FFMPointer long blob_create_sub_blob(@FFMPointer long parent, @FFMUnsigned int offset, @FFMUnsigned int length);
        @FFMPointer long blob_copy_writable_or_fail(@FFMPointer long blob);
        @FFMPointer long blob_get_empty();
        @FFMPointer long blob_reference(@FFMPointer long blob);
        void blob_destroy(@FFMPointer long blob);
        @FFMBooleanInt boolean blob_set_user_data(@FFMPointer long blob, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long blob_get_user_data(@FFMPointer long blob, @FFMPointer long key);
        void blob_make_immutable(@FFMPointer long blob);
        @FFMBooleanInt boolean blob_is_immutable(@FFMPointer long blob);
        int blob_get_length(@FFMPointer long blob);
        @FFMPointer long blob_get_data(@FFMPointer long blob, @FFMPointer long length);
        @FFMPointer long blob_get_data_writable(@FFMPointer long blob, @FFMPointer long length);
        @FFMBooleanInt boolean segment_properties_equal(@FFMPointer long a, @FFMPointer long b);
        int segment_properties_hash(@FFMPointer long p);
        void segment_properties_overlay(@FFMPointer long p, @FFMPointer long src);
        @FFMPointer long buffer_create();
        @FFMPointer long buffer_create_similar(@FFMPointer long src);
        void buffer_reset(@FFMPointer long buffer);
        @FFMPointer long buffer_get_empty();
        @FFMPointer long buffer_reference(@FFMPointer long buffer);
        void buffer_destroy(@FFMPointer long buffer);
        @FFMBooleanInt boolean buffer_set_user_data(@FFMPointer long buffer, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long buffer_get_user_data(@FFMPointer long buffer, @FFMPointer long key);
        void buffer_set_content_type(@FFMPointer long buffer, @FFMUnsigned int content_type);
        int buffer_get_content_type(@FFMPointer long buffer);
        void buffer_set_unicode_funcs(@FFMPointer long buffer, @FFMNullable @FFMPointer long unicode_funcs);
        @FFMPointer long buffer_get_unicode_funcs(@FFMPointer long buffer);
        void buffer_set_direction(@FFMPointer long buffer, @FFMUnsigned int direction);
        int buffer_get_direction(@FFMPointer long buffer);
        void buffer_set_script(@FFMPointer long buffer, @FFMUnsigned int script);
        int buffer_get_script(@FFMPointer long buffer);
        void buffer_set_language(@FFMPointer long buffer, @FFMPointer long language);
        @FFMPointer long buffer_get_language(@FFMPointer long buffer);
        void buffer_set_segment_properties(@FFMPointer long buffer, @FFMPointer long props);
        void buffer_get_segment_properties(@FFMPointer long buffer, @FFMPointer long props);
        void buffer_guess_segment_properties(@FFMPointer long buffer);
        void buffer_set_flags(@FFMPointer long buffer, @FFMUnsigned int flags);
        int buffer_get_flags(@FFMPointer long buffer);
        void buffer_set_cluster_level(@FFMPointer long buffer, @FFMUnsigned int cluster_level);
        int buffer_get_cluster_level(@FFMPointer long buffer);
        void buffer_set_replacement_codepoint(@FFMPointer long buffer, @FFMUnsigned int replacement);
        int buffer_get_replacement_codepoint(@FFMPointer long buffer);
        void buffer_set_invisible_glyph(@FFMPointer long buffer, @FFMUnsigned int invisible);
        int buffer_get_invisible_glyph(@FFMPointer long buffer);
        void buffer_set_not_found_glyph(@FFMPointer long buffer, @FFMUnsigned int not_found);
        int buffer_get_not_found_glyph(@FFMPointer long buffer);
        void buffer_set_not_found_variation_selector_glyph(@FFMPointer long buffer, @FFMUnsigned int not_found_variation_selector);
        int buffer_get_not_found_variation_selector_glyph(@FFMPointer long buffer);
        void buffer_set_random_state(@FFMPointer long buffer, @FFMUnsigned int state);
        int buffer_get_random_state(@FFMPointer long buffer);
        void buffer_clear_contents(@FFMPointer long buffer);
        @FFMBooleanInt boolean buffer_pre_allocate(@FFMPointer long buffer, @FFMUnsigned int size);
        @FFMBooleanInt boolean buffer_allocation_successful(@FFMPointer long buffer);
        void buffer_reverse(@FFMPointer long buffer);
        void buffer_reverse_range(@FFMPointer long buffer, @FFMUnsigned int start, @FFMUnsigned int end);
        void buffer_reverse_clusters(@FFMPointer long buffer);
        void buffer_add(@FFMPointer long buffer, @FFMUnsigned int codepoint, @FFMUnsigned int cluster);
        void buffer_add_utf8(@FFMPointer long buffer, @FFMPointer long text, int text_length, @FFMUnsigned int item_offset, int item_length);
        void buffer_add_utf16(@FFMPointer long buffer, @FFMPointer long text, int text_length, @FFMUnsigned int item_offset, int item_length);
        void buffer_add_utf32(@FFMPointer long buffer, @FFMPointer long text, int text_length, @FFMUnsigned int item_offset, int item_length);
        void buffer_add_latin1(@FFMPointer long buffer, @FFMPointer long text, int text_length, @FFMUnsigned int item_offset, int item_length);
        void buffer_add_codepoints(@FFMPointer long buffer, @FFMPointer long text, int text_length, @FFMUnsigned int item_offset, int item_length);
        void buffer_append(@FFMPointer long buffer, @FFMPointer long source, @FFMUnsigned int start, @FFMUnsigned int end);
        @FFMBooleanInt boolean buffer_set_length(@FFMPointer long buffer, @FFMUnsigned int length);
        int buffer_get_length(@FFMPointer long buffer);
        @FFMPointer long buffer_get_glyph_infos(@FFMPointer long buffer, @FFMPointer long length);
        @FFMPointer long buffer_get_glyph_positions(@FFMPointer long buffer, @FFMPointer long length);
        @FFMBooleanInt boolean buffer_has_positions(@FFMPointer long buffer);
        void buffer_normalize_glyphs(@FFMPointer long buffer);
        int buffer_serialize_format_from_string(@FFMPointer long str, int len);
        @FFMPointer long buffer_serialize_format_to_string(@FFMUnsigned int format);
        @FFMPointer long buffer_serialize_list_formats();
        int buffer_serialize_glyphs(@FFMPointer long buffer, @FFMUnsigned int start, @FFMUnsigned int end, @FFMPointer long buf, @FFMUnsigned int buf_size, @FFMNullable @FFMPointer long buf_consumed, @FFMNullable @FFMPointer long font, @FFMUnsigned int format, @FFMUnsigned int flags);
        int buffer_serialize_unicode(@FFMPointer long buffer, @FFMUnsigned int start, @FFMUnsigned int end, @FFMPointer long buf, @FFMUnsigned int buf_size, @FFMNullable @FFMPointer long buf_consumed, @FFMUnsigned int format, @FFMUnsigned int flags);
        int buffer_serialize(@FFMPointer long buffer, @FFMUnsigned int start, @FFMUnsigned int end, @FFMPointer long buf, @FFMUnsigned int buf_size, @FFMNullable @FFMPointer long buf_consumed, @FFMNullable @FFMPointer long font, @FFMUnsigned int format, @FFMUnsigned int flags);
        @FFMBooleanInt boolean buffer_deserialize_glyphs(@FFMPointer long buffer, @FFMPointer long buf, int buf_len, @FFMNullable @FFMPointer long end_ptr, @FFMNullable @FFMPointer long font, @FFMUnsigned int format);
        @FFMBooleanInt boolean buffer_deserialize_unicode(@FFMPointer long buffer, @FFMPointer long buf, int buf_len, @FFMNullable @FFMPointer long end_ptr, @FFMUnsigned int format);
        @FFMBooleanInt boolean buffer_deserialize_glyphs2(@FFMPointer long buffer, @FFMPointer long buf, int buf_len, @FFMNullable @FFMPointer long buf_consumed, @FFMNullable @FFMPointer long font, @FFMUnsigned int format);
        @FFMBooleanInt boolean buffer_deserialize_unicode2(@FFMPointer long buffer, @FFMPointer long buf, int buf_len, @FFMNullable @FFMPointer long buf_consumed, @FFMUnsigned int format);
        int buffer_diff(@FFMPointer long buffer, @FFMPointer long reference, @FFMUnsigned int dottedcircle_glyph, @FFMUnsigned int position_fuzz);
        void buffer_set_message_func(@FFMPointer long buffer, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void buffer_changed(@FFMPointer long buffer);
        void draw_funcs_set_move_to_func(@FFMPointer long dfuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void draw_funcs_set_line_to_func(@FFMPointer long dfuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void draw_funcs_set_quadratic_to_func(@FFMPointer long dfuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void draw_funcs_set_cubic_to_func(@FFMPointer long dfuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void draw_funcs_set_close_path_func(@FFMPointer long dfuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void draw_funcs_set_set_budget_func(@FFMPointer long dfuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void draw_funcs_set_get_budget_func(@FFMPointer long dfuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void draw_funcs_set_get_budget_remaining_func(@FFMPointer long dfuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        @FFMPointer long draw_funcs_create();
        @FFMPointer long draw_funcs_get_empty();
        @FFMPointer long draw_funcs_reference(@FFMPointer long dfuncs);
        void draw_funcs_destroy(@FFMPointer long dfuncs);
        @FFMBooleanInt boolean draw_funcs_set_user_data(@FFMPointer long dfuncs, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long draw_funcs_get_user_data(@FFMPointer long dfuncs, @FFMPointer long key);
        void draw_funcs_make_immutable(@FFMPointer long dfuncs);
        @FFMBooleanInt boolean draw_funcs_is_immutable(@FFMPointer long dfuncs);
        @FFMBooleanInt boolean draw_set_budget(@FFMPointer long dfuncs, @FFMNullable @FFMPointer long draw_data, long budget);
        long draw_get_budget(@FFMPointer long dfuncs, @FFMNullable @FFMPointer long draw_data);
        long draw_get_budget_remaining(@FFMPointer long dfuncs, @FFMNullable @FFMPointer long draw_data);
        void draw_move_to(@FFMPointer long dfuncs, @FFMPointer long draw_data, @FFMPointer long st, float to_x, float to_y);
        void draw_line_to(@FFMPointer long dfuncs, @FFMPointer long draw_data, @FFMPointer long st, float to_x, float to_y);
        void draw_quadratic_to(@FFMPointer long dfuncs, @FFMPointer long draw_data, @FFMPointer long st, float control_x, float control_y, float to_x, float to_y);
        void draw_cubic_to(@FFMPointer long dfuncs, @FFMPointer long draw_data, @FFMPointer long st, float control1_x, float control1_y, float control2_x, float control2_y, float to_x, float to_y);
        void draw_close_path(@FFMPointer long dfuncs, @FFMPointer long draw_data, @FFMPointer long st);
        void draw_line(@FFMPointer long dfuncs, @FFMPointer long draw_data, @FFMPointer long st, float x0, float y0, float w0, float x1, float y1, float w1, @FFMUnsigned int cap);
        void draw_rectangle(@FFMPointer long dfuncs, @FFMPointer long draw_data, @FFMPointer long st, float x, float y, float w, float h, float stroke_width);
        void draw_circle(@FFMPointer long dfuncs, @FFMPointer long draw_data, @FFMPointer long st, float cx, float cy, float r, float stroke_width);
        int face_count(@FFMPointer long blob);
        @FFMPointer long face_create(@FFMPointer long blob, @FFMUnsigned int index);
        @FFMPointer long face_create_or_fail(@FFMPointer long blob, @FFMUnsigned int index);
        @FFMPointer long face_create_or_fail_using(@FFMPointer long blob, @FFMUnsigned int index, @FFMNullable @FFMPointer long loader_name);
        @FFMPointer long face_create_from_file_or_fail(@FFMPointer long file_name, @FFMUnsigned int index);
        @FFMPointer long face_create_from_file_or_fail_using(@FFMPointer long file_name, @FFMUnsigned int index, @FFMNullable @FFMPointer long loader_name);
        @FFMPointer long face_list_loaders();
        @FFMPointer long face_create_for_tables(@FFMPointer long reference_table_func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        @FFMPointer long face_get_empty();
        @FFMPointer long face_reference(@FFMPointer long face);
        void face_destroy(@FFMPointer long face);
        @FFMBooleanInt boolean face_set_user_data(@FFMPointer long face, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long face_get_user_data(@FFMPointer long face, @FFMPointer long key);
        void face_make_immutable(@FFMPointer long face);
        @FFMBooleanInt boolean face_is_immutable(@FFMPointer long face);
        @FFMPointer long face_reference_table(@FFMPointer long face, @FFMUnsigned int tag);
        @FFMPointer long face_reference_blob(@FFMPointer long face);
        void face_set_index(@FFMPointer long face, @FFMUnsigned int index);
        int face_get_index(@FFMPointer long face);
        void face_set_upem(@FFMPointer long face, @FFMUnsigned int upem);
        int face_get_upem(@FFMPointer long face);
        void face_set_glyph_count(@FFMPointer long face, @FFMUnsigned int glyph_count);
        int face_get_glyph_count(@FFMPointer long face);
        void face_set_get_table_tags_func(@FFMPointer long face, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        int face_get_table_tags(@FFMPointer long face, @FFMUnsigned int start_offset, @FFMPointer long table_count, @FFMPointer long table_tags);
        void face_collect_unicodes(@FFMPointer long face, @FFMPointer long out);
        void face_collect_nominal_glyph_mapping(@FFMPointer long face, @FFMPointer long mapping, @FFMNullable @FFMPointer long unicodes);
        void face_collect_variation_selectors(@FFMPointer long face, @FFMPointer long out);
        void face_collect_variation_unicodes(@FFMPointer long face, @FFMUnsigned int variation_selector, @FFMPointer long out);
        @FFMPointer long face_builder_create();
        @FFMBooleanInt boolean face_builder_add_table(@FFMPointer long face, @FFMUnsigned int tag, @FFMPointer long blob);
        void face_builder_sort_tables(@FFMPointer long face, @FFMPointer long tags);
        @FFMPointer long font_funcs_create();
        @FFMPointer long font_funcs_get_empty();
        @FFMPointer long font_funcs_reference(@FFMPointer long ffuncs);
        void font_funcs_destroy(@FFMPointer long ffuncs);
        @FFMBooleanInt boolean font_funcs_set_user_data(@FFMPointer long ffuncs, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long font_funcs_get_user_data(@FFMPointer long ffuncs, @FFMPointer long key);
        void font_funcs_make_immutable(@FFMPointer long ffuncs);
        @FFMBooleanInt boolean font_funcs_is_immutable(@FFMPointer long ffuncs);
        void font_funcs_set_font_h_extents_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_font_v_extents_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_nominal_glyph_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_nominal_glyphs_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_variation_glyph_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_h_advance_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_v_advance_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_h_advances_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_v_advances_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_h_origin_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_v_origin_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_h_origins_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_v_origins_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_h_kerning_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_extents_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_contour_point_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_name_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_glyph_from_name_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_draw_glyph_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_draw_glyph_or_fail_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_paint_glyph_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void font_funcs_set_paint_glyph_or_fail_func(@FFMPointer long ffuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        @FFMBooleanInt boolean font_get_h_extents(@FFMPointer long font, @FFMPointer long extents);
        @FFMBooleanInt boolean font_get_v_extents(@FFMPointer long font, @FFMPointer long extents);
        @FFMBooleanInt boolean font_get_nominal_glyph(@FFMPointer long font, @FFMUnsigned int unicode, @FFMPointer long glyph);
        @FFMBooleanInt boolean font_get_variation_glyph(@FFMPointer long font, @FFMUnsigned int unicode, @FFMUnsigned int variation_selector, @FFMPointer long glyph);
        int font_get_nominal_glyphs(@FFMPointer long font, @FFMUnsigned int count, @FFMPointer long first_unicode, @FFMUnsigned int unicode_stride, @FFMPointer long first_glyph, @FFMUnsigned int glyph_stride);
        int font_get_glyph_h_advance(@FFMPointer long font, @FFMUnsigned int glyph);
        int font_get_glyph_v_advance(@FFMPointer long font, @FFMUnsigned int glyph);
        void font_get_glyph_h_advances(@FFMPointer long font, @FFMUnsigned int count, @FFMPointer long first_glyph, @FFMUnsigned int glyph_stride, @FFMPointer long first_advance, @FFMUnsigned int advance_stride);
        void font_get_glyph_v_advances(@FFMPointer long font, @FFMUnsigned int count, @FFMPointer long first_glyph, @FFMUnsigned int glyph_stride, @FFMPointer long first_advance, @FFMUnsigned int advance_stride);
        @FFMBooleanInt boolean font_get_glyph_h_origin(@FFMPointer long font, @FFMUnsigned int glyph, @FFMPointer long x, @FFMPointer long y);
        @FFMBooleanInt boolean font_get_glyph_v_origin(@FFMPointer long font, @FFMUnsigned int glyph, @FFMPointer long x, @FFMPointer long y);
        @FFMBooleanInt boolean font_get_glyph_h_origins(@FFMPointer long font, @FFMUnsigned int count, @FFMPointer long first_glyph, @FFMUnsigned int glyph_stride, @FFMPointer long first_x, @FFMUnsigned int x_stride, @FFMPointer long first_y, @FFMUnsigned int y_stride);
        @FFMBooleanInt boolean font_get_glyph_v_origins(@FFMPointer long font, @FFMUnsigned int count, @FFMPointer long first_glyph, @FFMUnsigned int glyph_stride, @FFMPointer long first_x, @FFMUnsigned int x_stride, @FFMPointer long first_y, @FFMUnsigned int y_stride);
        int font_get_glyph_h_kerning(@FFMPointer long font, @FFMUnsigned int left_glyph, @FFMUnsigned int right_glyph);
        @FFMBooleanInt boolean font_get_glyph_extents(@FFMPointer long font, @FFMUnsigned int glyph, @FFMPointer long extents);
        @FFMBooleanInt boolean font_get_glyph_contour_point(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int point_index, @FFMPointer long x, @FFMPointer long y);
        @FFMBooleanInt boolean font_get_glyph_name(@FFMPointer long font, @FFMUnsigned int glyph, @FFMPointer long name, @FFMUnsigned int size);
        @FFMBooleanInt boolean font_get_glyph_from_name(@FFMPointer long font, @FFMPointer long name, int len, @FFMPointer long glyph);
        void font_draw_glyph(@FFMPointer long font, @FFMUnsigned int glyph, @FFMPointer long dfuncs, @FFMNullable @FFMPointer long draw_data);
        @FFMBooleanInt boolean font_draw_glyph_or_fail(@FFMPointer long font, @FFMUnsigned int glyph, @FFMPointer long dfuncs, @FFMNullable @FFMPointer long draw_data);
        void font_paint_glyph(@FFMPointer long font, @FFMUnsigned int glyph, @FFMPointer long pfuncs, @FFMNullable @FFMPointer long paint_data, @FFMUnsigned int palette_index, @FFMUnsigned int foreground);
        @FFMBooleanInt boolean font_paint_glyph_or_fail(@FFMPointer long font, @FFMUnsigned int glyph, @FFMPointer long pfuncs, @FFMNullable @FFMPointer long paint_data, @FFMUnsigned int palette_index, @FFMUnsigned int foreground);
        @FFMBooleanInt boolean font_get_glyph(@FFMPointer long font, @FFMUnsigned int unicode, @FFMUnsigned int variation_selector, @FFMPointer long glyph);
        void font_get_extents_for_direction(@FFMPointer long font, @FFMUnsigned int direction, @FFMPointer long extents);
        void font_get_glyph_advance_for_direction(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int direction, @FFMPointer long x, @FFMPointer long y);
        void font_get_glyph_advances_for_direction(@FFMPointer long font, @FFMUnsigned int direction, @FFMUnsigned int count, @FFMPointer long first_glyph, @FFMUnsigned int glyph_stride, @FFMPointer long first_advance, @FFMUnsigned int advance_stride);
        void font_get_glyph_origin_for_direction(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int direction, @FFMPointer long x, @FFMPointer long y);
        void font_add_glyph_origin_for_direction(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int direction, @FFMPointer long x, @FFMPointer long y);
        void font_subtract_glyph_origin_for_direction(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int direction, @FFMPointer long x, @FFMPointer long y);
        void font_get_glyph_kerning_for_direction(@FFMPointer long font, @FFMUnsigned int first_glyph, @FFMUnsigned int second_glyph, @FFMUnsigned int direction, @FFMPointer long x, @FFMPointer long y);
        @FFMBooleanInt boolean font_get_glyph_extents_for_origin(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int direction, @FFMPointer long extents);
        @FFMBooleanInt boolean font_get_glyph_contour_point_for_origin(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int point_index, @FFMUnsigned int direction, @FFMPointer long x, @FFMPointer long y);
        void font_glyph_to_string(@FFMPointer long font, @FFMUnsigned int glyph, @FFMPointer long s, @FFMUnsigned int size);
        @FFMBooleanInt boolean font_glyph_from_string(@FFMPointer long font, @FFMPointer long s, int len, @FFMPointer long glyph);
        @FFMPointer long font_create(@FFMPointer long face);
        @FFMPointer long font_create_without_funcs_or_fail(@FFMNullable @FFMPointer long face);
        @FFMPointer long font_create_sub_font(@FFMPointer long parent);
        @FFMPointer long font_get_empty();
        @FFMPointer long font_reference(@FFMPointer long font);
        void font_destroy(@FFMPointer long font);
        @FFMBooleanInt boolean font_set_user_data(@FFMPointer long font, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long font_get_user_data(@FFMPointer long font, @FFMPointer long key);
        void font_make_immutable(@FFMPointer long font);
        @FFMBooleanInt boolean font_is_immutable(@FFMPointer long font);
        int font_get_serial(@FFMPointer long font);
        void font_changed(@FFMPointer long font);
        void font_set_parent(@FFMPointer long font, @FFMNullable @FFMPointer long parent);
        @FFMPointer long font_get_parent(@FFMPointer long font);
        void font_set_face(@FFMPointer long font, @FFMNullable @FFMPointer long face);
        @FFMPointer long font_get_face(@FFMPointer long font);
        void font_set_funcs(@FFMPointer long font, @FFMNullable @FFMPointer long klass, @FFMNullable @FFMPointer long font_data, @FFMNullable @FFMPointer long destroy);
        void font_set_funcs_data(@FFMPointer long font, @FFMNullable @FFMPointer long font_data, @FFMNullable @FFMPointer long destroy);
        @FFMBooleanInt boolean font_set_funcs_using(@FFMPointer long font, @FFMNullable @FFMPointer long name);
        @FFMPointer long font_list_funcs();
        void font_set_scale(@FFMPointer long font, int x_scale, int y_scale);
        void font_get_scale(@FFMPointer long font, @FFMPointer long x_scale, @FFMPointer long y_scale);
        void font_set_ppem(@FFMPointer long font, @FFMUnsigned int x_ppem, @FFMUnsigned int y_ppem);
        void font_get_ppem(@FFMPointer long font, @FFMPointer long x_ppem, @FFMPointer long y_ppem);
        void font_set_ptem(@FFMPointer long font, float ptem);
        float font_get_ptem(@FFMPointer long font);
        @FFMBooleanInt boolean font_is_synthetic(@FFMPointer long font);
        void font_set_synthetic_bold(@FFMPointer long font, float x_embolden, float y_embolden, @FFMBooleanInt boolean in_place);
        void font_get_synthetic_bold(@FFMPointer long font, @FFMNullable @FFMPointer long x_embolden, @FFMNullable @FFMPointer long y_embolden, @FFMNullable @FFMPointer long in_place);
        void font_set_synthetic_slant(@FFMPointer long font, float slant);
        float font_get_synthetic_slant(@FFMPointer long font);
        void font_set_variations(@FFMPointer long font, @FFMPointer long variations, @FFMUnsigned int variations_length);
        void font_set_variation(@FFMPointer long font, @FFMUnsigned int tag, float value);
        void font_set_var_coords_design(@FFMPointer long font, @FFMPointer long coords, @FFMUnsigned int coords_length);
        @FFMPointer long font_get_var_coords_design(@FFMPointer long font, @FFMPointer long length);
        void font_set_var_coords_normalized(@FFMPointer long font, @FFMPointer long coords, @FFMUnsigned int coords_length);
        @FFMPointer long font_get_var_coords_normalized(@FFMPointer long font, @FFMPointer long length);
        void font_set_var_named_instance(@FFMPointer long font, @FFMUnsigned int instance_index);
        int font_get_var_named_instance(@FFMPointer long font);
        @FFMPointer long ft_face_create(@FFMPointer long ft_face, @FFMNullable @FFMPointer long destroy);
        @FFMPointer long ft_face_create_cached(@FFMPointer long ft_face);
        @FFMPointer long ft_face_create_referenced(@FFMPointer long ft_face);
        @FFMPointer long ft_face_create_from_file_or_fail(@FFMPointer long file_name, @FFMUnsigned int index);
        @FFMPointer long ft_face_create_from_blob_or_fail(@FFMPointer long blob, @FFMUnsigned int index);
        @FFMPointer long ft_font_create(@FFMPointer long ft_face, @FFMNullable @FFMPointer long destroy);
        @FFMPointer long ft_font_create_referenced(@FFMPointer long ft_face);
        @FFMPointer long ft_font_get_ft_face(@FFMPointer long font);
        @FFMPointer long ft_font_lock_face(@FFMPointer long font);
        void ft_font_unlock_face(@FFMPointer long font);
        void ft_font_set_load_flags(@FFMPointer long font, int load_flags);
        int ft_font_get_load_flags(@FFMPointer long font);
        void ft_font_changed(@FFMPointer long font);
        @FFMBooleanInt boolean ft_hb_font_changed(@FFMPointer long font);
        void ft_font_set_funcs(@FFMPointer long font);
        @FFMPointer long map_create();
        @FFMPointer long map_get_empty();
        @FFMPointer long map_reference(@FFMPointer long map);
        void map_destroy(@FFMPointer long map);
        @FFMBooleanInt boolean map_set_user_data(@FFMPointer long map, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long map_get_user_data(@FFMPointer long map, @FFMPointer long key);
        @FFMBooleanInt boolean map_allocation_successful(@FFMPointer long map);
        @FFMPointer long map_copy(@FFMPointer long map);
        void map_clear(@FFMPointer long map);
        @FFMBooleanInt boolean map_is_empty(@FFMPointer long map);
        int map_get_population(@FFMPointer long map);
        @FFMBooleanInt boolean map_is_equal(@FFMPointer long map, @FFMPointer long other);
        int map_hash(@FFMPointer long map);
        void map_set(@FFMPointer long map, @FFMUnsigned int key, @FFMUnsigned int value);
        int map_get(@FFMPointer long map, @FFMUnsigned int key);
        void map_del(@FFMPointer long map, @FFMUnsigned int key);
        @FFMBooleanInt boolean map_has(@FFMPointer long map, @FFMUnsigned int key);
        void map_update(@FFMPointer long map, @FFMPointer long other);
        @FFMBooleanInt boolean map_next(@FFMPointer long map, @FFMPointer long idx, @FFMPointer long key, @FFMPointer long value);
        void map_keys(@FFMPointer long map, @FFMPointer long keys);
        void map_values(@FFMPointer long map, @FFMPointer long values);
        void paint_funcs_set_set_budget_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_get_budget_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_get_budget_remaining_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        @FFMPointer long paint_funcs_create();
        @FFMPointer long paint_funcs_get_empty();
        @FFMPointer long paint_funcs_reference(@FFMPointer long funcs);
        void paint_funcs_destroy(@FFMPointer long funcs);
        @FFMBooleanInt boolean paint_funcs_set_user_data(@FFMPointer long funcs, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long paint_funcs_get_user_data(@FFMPointer long funcs, @FFMPointer long key);
        void paint_funcs_make_immutable(@FFMPointer long funcs);
        @FFMBooleanInt boolean paint_funcs_is_immutable(@FFMPointer long funcs);
        @FFMBooleanInt boolean paint_set_budget(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, long budget);
        long paint_get_budget(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data);
        long paint_get_budget_remaining(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data);
        int color_line_get_color_stops(@FFMPointer long color_line, @FFMUnsigned int start, @FFMPointer long count, @FFMPointer long color_stops);
        int color_line_get_extend(@FFMPointer long color_line);
        void paint_funcs_set_push_transform_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_pop_transform_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_color_glyph_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_fill_glyph_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_push_clip_glyph_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_push_clip_rectangle_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_push_clip_path_start_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_push_clip_path_end_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_pop_clip_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_color_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_image_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_linear_gradient_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_radial_gradient_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_sweep_gradient_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_push_group_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_push_group_for_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_pop_group_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_funcs_set_custom_palette_color_func(@FFMPointer long funcs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void paint_push_transform(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, float xx, float yx, float xy, float yy, float dx, float dy);
        void paint_push_font_transform(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMPointer long font);
        void paint_push_inverse_font_transform(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMPointer long font);
        void paint_pop_transform(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data);
        @FFMBooleanInt boolean paint_color_glyph(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMUnsigned int glyph, @FFMPointer long font);
        void paint_fill_glyph(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMUnsigned int glyph, @FFMPointer long font, @FFMBooleanInt boolean is_foreground, @FFMUnsigned int color);
        void paint_push_clip_glyph(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMUnsigned int glyph, @FFMPointer long font);
        void paint_push_clip_rectangle(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, float xmin, float ymin, float xmax, float ymax);
        @FFMPointer long paint_push_clip_path_start(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMPointer long draw_data);
        void paint_push_clip_path_end(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data);
        void paint_pop_clip(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data);
        void paint_color(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMBooleanInt boolean is_foreground, @FFMUnsigned int color);
        void paint_image(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMPointer long image, @FFMUnsigned int width, @FFMUnsigned int height, @FFMUnsigned int format, float slant, @FFMPointer long extents);
        void paint_linear_gradient(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMPointer long color_line, float x0, float yx0, float x1, float y1, float x2, float y2);
        void paint_radial_gradient(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMPointer long color_line, float x0, float y0, float r0, float x1, float y1, float r1);
        void paint_sweep_gradient(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMPointer long color_line, float x0, float y0, float start_angle, float end_angle);
        void paint_push_group(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data);
        void paint_push_group_for(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMUnsigned int mode);
        void paint_pop_group(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMUnsigned int mode);
        @FFMBooleanInt boolean paint_custom_palette_color(@FFMPointer long funcs, @FFMNullable @FFMPointer long paint_data, @FFMUnsigned int color_index, @FFMPointer long color);
        void paint_reduce_linear_anchors(float x0, float y0, float x1, float y1, float x2, float y2, @FFMPointer long xx0, @FFMPointer long yy0, @FFMPointer long xx1, @FFMPointer long yy1);
        void paint_normalize_color_line(@FFMPointer long stops, @FFMUnsigned int len, @FFMPointer long min, @FFMPointer long max);
        void paint_sweep_gradient_tiles(@FFMPointer long stops, @FFMUnsigned int n_stops, @FFMUnsigned int extend, float start_angle, float end_angle, @FFMPointer long emit_patch, @FFMNullable @FFMPointer long user_data);
        @FFMPointer long set_create();
        @FFMPointer long set_get_empty();
        @FFMPointer long set_reference(@FFMPointer long set);
        void set_destroy(@FFMPointer long set);
        @FFMBooleanInt boolean set_set_user_data(@FFMPointer long set, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long set_get_user_data(@FFMPointer long set, @FFMPointer long key);
        @FFMBooleanInt boolean set_allocation_successful(@FFMPointer long set);
        @FFMPointer long set_copy(@FFMPointer long set);
        void set_clear(@FFMPointer long set);
        @FFMBooleanInt boolean set_is_empty(@FFMPointer long set);
        void set_invert(@FFMPointer long set);
        @FFMBooleanInt boolean set_is_inverted(@FFMPointer long set);
        @FFMBooleanInt boolean set_has(@FFMPointer long set, @FFMUnsigned int codepoint);
        void set_add(@FFMPointer long set, @FFMUnsigned int codepoint);
        void set_add_range(@FFMPointer long set, @FFMUnsigned int first, @FFMUnsigned int last);
        void set_add_sorted_array(@FFMPointer long set, @FFMPointer long sorted_codepoints, @FFMUnsigned int num_codepoints);
        void set_del(@FFMPointer long set, @FFMUnsigned int codepoint);
        void set_del_range(@FFMPointer long set, @FFMUnsigned int first, @FFMUnsigned int last);
        @FFMBooleanInt boolean set_is_equal(@FFMPointer long set, @FFMPointer long other);
        @FFMBooleanInt boolean set_intersects(@FFMPointer long set, @FFMPointer long other);
        int set_hash(@FFMPointer long set);
        @FFMBooleanInt boolean set_is_subset(@FFMPointer long set, @FFMPointer long larger_set);
        void set_set(@FFMPointer long set, @FFMPointer long other);
        void set_union(@FFMPointer long set, @FFMPointer long other);
        void set_intersect(@FFMPointer long set, @FFMPointer long other);
        void set_subtract(@FFMPointer long set, @FFMPointer long other);
        void set_symmetric_difference(@FFMPointer long set, @FFMPointer long other);
        int set_get_population(@FFMPointer long set);
        int set_get_min(@FFMPointer long set);
        int set_get_max(@FFMPointer long set);
        @FFMBooleanInt boolean set_next(@FFMPointer long set, @FFMPointer long codepoint);
        @FFMBooleanInt boolean set_previous(@FFMPointer long set, @FFMPointer long codepoint);
        @FFMBooleanInt boolean set_next_range(@FFMPointer long set, @FFMPointer long first, @FFMPointer long last);
        @FFMBooleanInt boolean set_previous_range(@FFMPointer long set, @FFMPointer long first, @FFMPointer long last);
        int set_next_many(@FFMPointer long set, @FFMUnsigned int codepoint, @FFMPointer long out, @FFMUnsigned int size);
        void shape(@FFMPointer long font, @FFMPointer long buffer, @FFMNullable @FFMPointer long features, @FFMUnsigned int num_features);
        @FFMBooleanInt boolean shape_full(@FFMPointer long font, @FFMPointer long buffer, @FFMNullable @FFMPointer long features, @FFMUnsigned int num_features, @FFMNullable @FFMPointer long shaper_list);
        @FFMBooleanInt boolean shape_justify(@FFMPointer long font, @FFMPointer long buffer, @FFMNullable @FFMPointer long features, @FFMUnsigned int num_features, @FFMNullable @FFMPointer long shaper_list, float min_target_advance, float max_target_advance, @FFMPointer long advance, @FFMPointer long var_tag, @FFMPointer long var_value);
        @FFMPointer long shape_list_shapers();
        @FFMPointer long shape_plan_create(@FFMNullable @FFMPointer long face, @FFMPointer long props, @FFMNullable @FFMPointer long user_features, @FFMUnsigned int num_user_features, @FFMNullable @FFMPointer long shaper_list);
        @FFMPointer long shape_plan_create_cached(@FFMNullable @FFMPointer long face, @FFMPointer long props, @FFMNullable @FFMPointer long user_features, @FFMUnsigned int num_user_features, @FFMNullable @FFMPointer long shaper_list);
        @FFMPointer long shape_plan_create2(@FFMNullable @FFMPointer long face, @FFMPointer long props, @FFMNullable @FFMPointer long user_features, @FFMUnsigned int num_user_features, @FFMNullable @FFMPointer long coords, @FFMUnsigned int num_coords, @FFMNullable @FFMPointer long shaper_list);
        @FFMPointer long shape_plan_create_cached2(@FFMNullable @FFMPointer long face, @FFMPointer long props, @FFMNullable @FFMPointer long user_features, @FFMUnsigned int num_user_features, @FFMNullable @FFMPointer long coords, @FFMUnsigned int num_coords, @FFMNullable @FFMPointer long shaper_list);
        @FFMPointer long shape_plan_get_empty();
        @FFMPointer long shape_plan_reference(@FFMPointer long shape_plan);
        void shape_plan_destroy(@FFMPointer long shape_plan);
        @FFMBooleanInt boolean shape_plan_set_user_data(@FFMPointer long shape_plan, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long shape_plan_get_user_data(@FFMPointer long shape_plan, @FFMPointer long key);
        @FFMBooleanInt boolean shape_plan_execute(@FFMPointer long shape_plan, @FFMPointer long font, @FFMPointer long buffer, @FFMNullable @FFMPointer long features, @FFMUnsigned int num_features);
        @FFMPointer long shape_plan_get_shaper(@FFMPointer long shape_plan);
        float style_get_value(@FFMPointer long font, @FFMUnsigned int style_tag);
        @FFMPointer long unicode_funcs_get_default();
        @FFMPointer long unicode_funcs_create(@FFMPointer long parent);
        @FFMPointer long unicode_funcs_get_empty();
        @FFMPointer long unicode_funcs_reference(@FFMPointer long ufuncs);
        void unicode_funcs_destroy(@FFMPointer long ufuncs);
        @FFMBooleanInt boolean unicode_funcs_set_user_data(@FFMPointer long ufuncs, @FFMPointer long key, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long destroy, @FFMBooleanInt boolean replace);
        @FFMPointer long unicode_funcs_get_user_data(@FFMPointer long ufuncs, @FFMPointer long key);
        void unicode_funcs_make_immutable(@FFMPointer long ufuncs);
        @FFMBooleanInt boolean unicode_funcs_is_immutable(@FFMPointer long ufuncs);
        @FFMPointer long unicode_funcs_get_parent(@FFMPointer long ufuncs);
        void unicode_funcs_set_combining_class_func(@FFMPointer long ufuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void unicode_funcs_set_general_category_func(@FFMPointer long ufuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void unicode_funcs_set_mirroring_func(@FFMPointer long ufuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void unicode_funcs_set_script_func(@FFMPointer long ufuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void unicode_funcs_set_compose_func(@FFMPointer long ufuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        void unicode_funcs_set_decompose_func(@FFMPointer long ufuncs, @FFMPointer long func, @FFMNullable @FFMPointer long user_data, @FFMNullable @FFMPointer long destroy);
        int unicode_combining_class(@FFMPointer long ufuncs, @FFMUnsigned int unicode);
        int unicode_general_category(@FFMPointer long ufuncs, @FFMUnsigned int unicode);
        int unicode_mirroring(@FFMPointer long ufuncs, @FFMUnsigned int unicode);
        int unicode_script(@FFMPointer long ufuncs, @FFMUnsigned int unicode);
        @FFMBooleanInt boolean unicode_compose(@FFMPointer long ufuncs, @FFMUnsigned int a, @FFMUnsigned int b, @FFMPointer long ab);
        @FFMBooleanInt boolean unicode_decompose(@FFMPointer long ufuncs, @FFMUnsigned int ab, @FFMPointer long a, @FFMPointer long b);
        void version(@FFMPointer long major, @FFMPointer long minor, @FFMPointer long micro);
        @FFMPointer long version_string();
        @FFMBooleanInt boolean version_atleast(@FFMUnsigned int major, @FFMUnsigned int minor, @FFMUnsigned int micro);
    }

    /** Returns the harfbuzz {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return HARFBUZZ;
    }

    public static final long
        HB_BUDGET_DEFAULT   = Long.MIN_VALUE,
        HB_BUDGET_UNLIMITED = Long.MAX_VALUE;

    public static final int HB_CODEPOINT_INVALID = -1;

    public static final int
        HB_FEATURE_GLOBAL_START = 0,
        HB_FEATURE_GLOBAL_END   = -1;

    public static final int HB_TAG_NONE = HB_TAG('\u0000', '\u0000', '\u0000', '\u0000');

    public static final int HB_TAG_MAX = HB_TAG('\u00FF', '\u00FF', '\u00FF', '\u00FF');

    public static final int HB_TAG_MAX_SIGNED = HB_TAG('\u007F', '\u00FF', '\u00FF', '\u00FF');

    public static final int
        HB_DIRECTION_INVALID = 0,
        HB_DIRECTION_LTR     = 4,
        HB_DIRECTION_RTL     = 5,
        HB_DIRECTION_TTB     = 6,
        HB_DIRECTION_BTT     = 7;

    public static final int
        HB_SCRIPT_COMMON                 = HB_TAG ('Z','y','y','y'),
        HB_SCRIPT_INHERITED              = HB_TAG ('Z','i','n','h'),
        HB_SCRIPT_UNKNOWN                = HB_TAG ('Z','z','z','z'),
        HB_SCRIPT_ARABIC                 = HB_TAG ('A','r','a','b'),
        HB_SCRIPT_ARMENIAN               = HB_TAG ('A','r','m','n'),
        HB_SCRIPT_BENGALI                = HB_TAG ('B','e','n','g'),
        HB_SCRIPT_CYRILLIC               = HB_TAG ('C','y','r','l'),
        HB_SCRIPT_DEVANAGARI             = HB_TAG ('D','e','v','a'),
        HB_SCRIPT_GEORGIAN               = HB_TAG ('G','e','o','r'),
        HB_SCRIPT_GREEK                  = HB_TAG ('G','r','e','k'),
        HB_SCRIPT_GUJARATI               = HB_TAG ('G','u','j','r'),
        HB_SCRIPT_GURMUKHI               = HB_TAG ('G','u','r','u'),
        HB_SCRIPT_HANGUL                 = HB_TAG ('H','a','n','g'),
        HB_SCRIPT_HAN                    = HB_TAG ('H','a','n','i'),
        HB_SCRIPT_HEBREW                 = HB_TAG ('H','e','b','r'),
        HB_SCRIPT_HIRAGANA               = HB_TAG ('H','i','r','a'),
        HB_SCRIPT_KANNADA                = HB_TAG ('K','n','d','a'),
        HB_SCRIPT_KATAKANA               = HB_TAG ('K','a','n','a'),
        HB_SCRIPT_LAO                    = HB_TAG ('L','a','o','o'),
        HB_SCRIPT_LATIN                  = HB_TAG ('L','a','t','n'),
        HB_SCRIPT_MALAYALAM              = HB_TAG ('M','l','y','m'),
        HB_SCRIPT_ORIYA                  = HB_TAG ('O','r','y','a'),
        HB_SCRIPT_TAMIL                  = HB_TAG ('T','a','m','l'),
        HB_SCRIPT_TELUGU                 = HB_TAG ('T','e','l','u'),
        HB_SCRIPT_THAI                   = HB_TAG ('T','h','a','i'),
        HB_SCRIPT_TIBETAN                = HB_TAG ('T','i','b','t'),
        HB_SCRIPT_BOPOMOFO               = HB_TAG ('B','o','p','o'),
        HB_SCRIPT_BRAILLE                = HB_TAG ('B','r','a','i'),
        HB_SCRIPT_CANADIAN_SYLLABICS     = HB_TAG ('C','a','n','s'),
        HB_SCRIPT_CHEROKEE               = HB_TAG ('C','h','e','r'),
        HB_SCRIPT_ETHIOPIC               = HB_TAG ('E','t','h','i'),
        HB_SCRIPT_KHMER                  = HB_TAG ('K','h','m','r'),
        HB_SCRIPT_MONGOLIAN              = HB_TAG ('M','o','n','g'),
        HB_SCRIPT_MYANMAR                = HB_TAG ('M','y','m','r'),
        HB_SCRIPT_OGHAM                  = HB_TAG ('O','g','a','m'),
        HB_SCRIPT_RUNIC                  = HB_TAG ('R','u','n','r'),
        HB_SCRIPT_SINHALA                = HB_TAG ('S','i','n','h'),
        HB_SCRIPT_SYRIAC                 = HB_TAG ('S','y','r','c'),
        HB_SCRIPT_THAANA                 = HB_TAG ('T','h','a','a'),
        HB_SCRIPT_YI                     = HB_TAG ('Y','i','i','i'),
        HB_SCRIPT_DESERET                = HB_TAG ('D','s','r','t'),
        HB_SCRIPT_GOTHIC                 = HB_TAG ('G','o','t','h'),
        HB_SCRIPT_OLD_ITALIC             = HB_TAG ('I','t','a','l'),
        HB_SCRIPT_BUHID                  = HB_TAG ('B','u','h','d'),
        HB_SCRIPT_HANUNOO                = HB_TAG ('H','a','n','o'),
        HB_SCRIPT_TAGALOG                = HB_TAG ('T','g','l','g'),
        HB_SCRIPT_TAGBANWA               = HB_TAG ('T','a','g','b'),
        HB_SCRIPT_CYPRIOT                = HB_TAG ('C','p','r','t'),
        HB_SCRIPT_LIMBU                  = HB_TAG ('L','i','m','b'),
        HB_SCRIPT_LINEAR_B               = HB_TAG ('L','i','n','b'),
        HB_SCRIPT_OSMANYA                = HB_TAG ('O','s','m','a'),
        HB_SCRIPT_SHAVIAN                = HB_TAG ('S','h','a','w'),
        HB_SCRIPT_TAI_LE                 = HB_TAG ('T','a','l','e'),
        HB_SCRIPT_UGARITIC               = HB_TAG ('U','g','a','r'),
        HB_SCRIPT_BUGINESE               = HB_TAG ('B','u','g','i'),
        HB_SCRIPT_COPTIC                 = HB_TAG ('C','o','p','t'),
        HB_SCRIPT_GLAGOLITIC             = HB_TAG ('G','l','a','g'),
        HB_SCRIPT_KHAROSHTHI             = HB_TAG ('K','h','a','r'),
        HB_SCRIPT_NEW_TAI_LUE            = HB_TAG ('T','a','l','u'),
        HB_SCRIPT_OLD_PERSIAN            = HB_TAG ('X','p','e','o'),
        HB_SCRIPT_SYLOTI_NAGRI           = HB_TAG ('S','y','l','o'),
        HB_SCRIPT_TIFINAGH               = HB_TAG ('T','f','n','g'),
        HB_SCRIPT_BALINESE               = HB_TAG ('B','a','l','i'),
        HB_SCRIPT_CUNEIFORM              = HB_TAG ('X','s','u','x'),
        HB_SCRIPT_NKO                    = HB_TAG ('N','k','o','o'),
        HB_SCRIPT_PHAGS_PA               = HB_TAG ('P','h','a','g'),
        HB_SCRIPT_PHOENICIAN             = HB_TAG ('P','h','n','x'),
        HB_SCRIPT_CARIAN                 = HB_TAG ('C','a','r','i'),
        HB_SCRIPT_CHAM                   = HB_TAG ('C','h','a','m'),
        HB_SCRIPT_KAYAH_LI               = HB_TAG ('K','a','l','i'),
        HB_SCRIPT_LEPCHA                 = HB_TAG ('L','e','p','c'),
        HB_SCRIPT_LYCIAN                 = HB_TAG ('L','y','c','i'),
        HB_SCRIPT_LYDIAN                 = HB_TAG ('L','y','d','i'),
        HB_SCRIPT_OL_CHIKI               = HB_TAG ('O','l','c','k'),
        HB_SCRIPT_REJANG                 = HB_TAG ('R','j','n','g'),
        HB_SCRIPT_SAURASHTRA             = HB_TAG ('S','a','u','r'),
        HB_SCRIPT_SUNDANESE              = HB_TAG ('S','u','n','d'),
        HB_SCRIPT_VAI                    = HB_TAG ('V','a','i','i'),
        HB_SCRIPT_AVESTAN                = HB_TAG ('A','v','s','t'),
        HB_SCRIPT_BAMUM                  = HB_TAG ('B','a','m','u'),
        HB_SCRIPT_EGYPTIAN_HIEROGLYPHS   = HB_TAG ('E','g','y','p'),
        HB_SCRIPT_IMPERIAL_ARAMAIC       = HB_TAG ('A','r','m','i'),
        HB_SCRIPT_INSCRIPTIONAL_PAHLAVI  = HB_TAG ('P','h','l','i'),
        HB_SCRIPT_INSCRIPTIONAL_PARTHIAN = HB_TAG ('P','r','t','i'),
        HB_SCRIPT_JAVANESE               = HB_TAG ('J','a','v','a'),
        HB_SCRIPT_KAITHI                 = HB_TAG ('K','t','h','i'),
        HB_SCRIPT_LISU                   = HB_TAG ('L','i','s','u'),
        HB_SCRIPT_MEETEI_MAYEK           = HB_TAG ('M','t','e','i'),
        HB_SCRIPT_OLD_SOUTH_ARABIAN      = HB_TAG ('S','a','r','b'),
        HB_SCRIPT_OLD_TURKIC             = HB_TAG ('O','r','k','h'),
        HB_SCRIPT_SAMARITAN              = HB_TAG ('S','a','m','r'),
        HB_SCRIPT_TAI_THAM               = HB_TAG ('L','a','n','a'),
        HB_SCRIPT_TAI_VIET               = HB_TAG ('T','a','v','t'),
        HB_SCRIPT_BATAK                  = HB_TAG ('B','a','t','k'),
        HB_SCRIPT_BRAHMI                 = HB_TAG ('B','r','a','h'),
        HB_SCRIPT_MANDAIC                = HB_TAG ('M','a','n','d'),
        HB_SCRIPT_CHAKMA                 = HB_TAG ('C','a','k','m'),
        HB_SCRIPT_MEROITIC_CURSIVE       = HB_TAG ('M','e','r','c'),
        HB_SCRIPT_MEROITIC_HIEROGLYPHS   = HB_TAG ('M','e','r','o'),
        HB_SCRIPT_MIAO                   = HB_TAG ('P','l','r','d'),
        HB_SCRIPT_SHARADA                = HB_TAG ('S','h','r','d'),
        HB_SCRIPT_SORA_SOMPENG           = HB_TAG ('S','o','r','a'),
        HB_SCRIPT_TAKRI                  = HB_TAG ('T','a','k','r'),
        HB_SCRIPT_BASSA_VAH              = HB_TAG ('B','a','s','s'),
        HB_SCRIPT_CAUCASIAN_ALBANIAN     = HB_TAG ('A','g','h','b'),
        HB_SCRIPT_DUPLOYAN               = HB_TAG ('D','u','p','l'),
        HB_SCRIPT_ELBASAN                = HB_TAG ('E','l','b','a'),
        HB_SCRIPT_GRANTHA                = HB_TAG ('G','r','a','n'),
        HB_SCRIPT_KHOJKI                 = HB_TAG ('K','h','o','j'),
        HB_SCRIPT_KHUDAWADI              = HB_TAG ('S','i','n','d'),
        HB_SCRIPT_LINEAR_A               = HB_TAG ('L','i','n','a'),
        HB_SCRIPT_MAHAJANI               = HB_TAG ('M','a','h','j'),
        HB_SCRIPT_MANICHAEAN             = HB_TAG ('M','a','n','i'),
        HB_SCRIPT_MENDE_KIKAKUI          = HB_TAG ('M','e','n','d'),
        HB_SCRIPT_MODI                   = HB_TAG ('M','o','d','i'),
        HB_SCRIPT_MRO                    = HB_TAG ('M','r','o','o'),
        HB_SCRIPT_NABATAEAN              = HB_TAG ('N','b','a','t'),
        HB_SCRIPT_OLD_NORTH_ARABIAN      = HB_TAG ('N','a','r','b'),
        HB_SCRIPT_OLD_PERMIC             = HB_TAG ('P','e','r','m'),
        HB_SCRIPT_PAHAWH_HMONG           = HB_TAG ('H','m','n','g'),
        HB_SCRIPT_PALMYRENE              = HB_TAG ('P','a','l','m'),
        HB_SCRIPT_PAU_CIN_HAU            = HB_TAG ('P','a','u','c'),
        HB_SCRIPT_PSALTER_PAHLAVI        = HB_TAG ('P','h','l','p'),
        HB_SCRIPT_SIDDHAM                = HB_TAG ('S','i','d','d'),
        HB_SCRIPT_TIRHUTA                = HB_TAG ('T','i','r','h'),
        HB_SCRIPT_WARANG_CITI            = HB_TAG ('W','a','r','a'),
        HB_SCRIPT_AHOM                   = HB_TAG ('A','h','o','m'),
        HB_SCRIPT_ANATOLIAN_HIEROGLYPHS  = HB_TAG ('H','l','u','w'),
        HB_SCRIPT_HATRAN                 = HB_TAG ('H','a','t','r'),
        HB_SCRIPT_MULTANI                = HB_TAG ('M','u','l','t'),
        HB_SCRIPT_OLD_HUNGARIAN          = HB_TAG ('H','u','n','g'),
        HB_SCRIPT_SIGNWRITING            = HB_TAG ('S','g','n','w'),
        HB_SCRIPT_ADLAM                  = HB_TAG ('A','d','l','m'),
        HB_SCRIPT_BHAIKSUKI              = HB_TAG ('B','h','k','s'),
        HB_SCRIPT_MARCHEN                = HB_TAG ('M','a','r','c'),
        HB_SCRIPT_OSAGE                  = HB_TAG ('O','s','g','e'),
        HB_SCRIPT_TANGUT                 = HB_TAG ('T','a','n','g'),
        HB_SCRIPT_NEWA                   = HB_TAG ('N','e','w','a'),
        HB_SCRIPT_MASARAM_GONDI          = HB_TAG ('G','o','n','m'),
        HB_SCRIPT_NUSHU                  = HB_TAG ('N','s','h','u'),
        HB_SCRIPT_SOYOMBO                = HB_TAG ('S','o','y','o'),
        HB_SCRIPT_ZANABAZAR_SQUARE       = HB_TAG ('Z','a','n','b'),
        HB_SCRIPT_DOGRA                  = HB_TAG ('D','o','g','r'),
        HB_SCRIPT_GUNJALA_GONDI          = HB_TAG ('G','o','n','g'),
        HB_SCRIPT_HANIFI_ROHINGYA        = HB_TAG ('R','o','h','g'),
        HB_SCRIPT_MAKASAR                = HB_TAG ('M','a','k','a'),
        HB_SCRIPT_MEDEFAIDRIN            = HB_TAG ('M','e','d','f'),
        HB_SCRIPT_OLD_SOGDIAN            = HB_TAG ('S','o','g','o'),
        HB_SCRIPT_SOGDIAN                = HB_TAG ('S','o','g','d'),
        HB_SCRIPT_ELYMAIC                = HB_TAG ('E','l','y','m'),
        HB_SCRIPT_NANDINAGARI            = HB_TAG ('N','a','n','d'),
        HB_SCRIPT_NYIAKENG_PUACHUE_HMONG = HB_TAG ('H','m','n','p'),
        HB_SCRIPT_WANCHO                 = HB_TAG ('W','c','h','o'),
        HB_SCRIPT_CHORASMIAN             = HB_TAG ('C','h','r','s'),
        HB_SCRIPT_DIVES_AKURU            = HB_TAG ('D','i','a','k'),
        HB_SCRIPT_KHITAN_SMALL_SCRIPT    = HB_TAG ('K','i','t','s'),
        HB_SCRIPT_YEZIDI                 = HB_TAG ('Y','e','z','i'),
        HB_SCRIPT_CYPRO_MINOAN           = HB_TAG ('C','p','m','n'),
        HB_SCRIPT_OLD_UYGHUR             = HB_TAG ('O','u','g','r'),
        HB_SCRIPT_TANGSA                 = HB_TAG ('T','n','s','a'),
        HB_SCRIPT_TOTO                   = HB_TAG ('T','o','t','o'),
        HB_SCRIPT_VITHKUQI               = HB_TAG ('V','i','t','h'),
        HB_SCRIPT_MATH                   = HB_TAG ('Z','m','t','h'),
        HB_SCRIPT_KAWI                   = HB_TAG ('K','a','w','i'),
        HB_SCRIPT_NAG_MUNDARI            = HB_TAG ('N','a','g','m'),
        HB_SCRIPT_GARAY                  = HB_TAG ('G','a','r','a'),
        HB_SCRIPT_GURUNG_KHEMA           = HB_TAG ('G','u','k','h'),
        HB_SCRIPT_KIRAT_RAI              = HB_TAG ('K','r','a','i'),
        HB_SCRIPT_OL_ONAL                = HB_TAG ('O','n','a','o'),
        HB_SCRIPT_SUNUWAR                = HB_TAG ('S','u','n','u'),
        HB_SCRIPT_TODHRI                 = HB_TAG ('T','o','d','r'),
        HB_SCRIPT_TULU_TIGALARI          = HB_TAG ('T','u','t','g'),
        HB_SCRIPT_BERIA_ERFE             = HB_TAG('B','e','r','f'),
        HB_SCRIPT_SIDETIC                = HB_TAG ('S','i','d','t'),
        HB_SCRIPT_TAI_YO                 = HB_TAG ('T','a','y','o'),
        HB_SCRIPT_TOLONG_SIKI            = HB_TAG ('T','o','l','s'),
        HB_SCRIPT_JURCHEN                = HB_TAG ('J','u','r','c'),
        HB_SCRIPT_PROTO_CUNEIFORM        = HB_TAG ('P','c','u','n'),
        HB_SCRIPT_SEAL                   = HB_TAG ('S','e','a','l'),
        HB_SCRIPT_INVALID                = HB_TAG_NONE;

    public static final int HB_LANGUAGE_INVALID = 0;

    public static final int
        HB_MEMORY_MODE_DUPLICATE                  = 0,
        HB_MEMORY_MODE_READONLY                   = 1,
        HB_MEMORY_MODE_WRITABLE                   = 2,
        HB_MEMORY_MODE_READONLY_MAY_MAKE_WRITABLE = 3;

    public static final int
        HB_GLYPH_FLAG_UNSAFE_TO_BREAK        = 0x1,
        HB_GLYPH_FLAG_UNSAFE_TO_CONCAT       = 0x2,
        HB_GLYPH_FLAG_SAFE_TO_INSERT_TATWEEL = 0x4,
        HB_GLYPH_FLAG_DEFINED                = 0x00000007;

    public static final int
        HB_BUFFER_CONTENT_TYPE_INVALID = 0,
        HB_BUFFER_CONTENT_TYPE_UNICODE = 1,
        HB_BUFFER_CONTENT_TYPE_GLYPHS  = 2;

    public static final int
        HB_BUFFER_FLAG_DEFAULT                        = 0x0,
        HB_BUFFER_FLAG_BOT                            = 0x1,
        HB_BUFFER_FLAG_EOT                            = 0x2,
        HB_BUFFER_FLAG_PRESERVE_DEFAULT_IGNORABLES    = 0x4,
        HB_BUFFER_FLAG_REMOVE_DEFAULT_IGNORABLES      = 0x8,
        HB_BUFFER_FLAG_DO_NOT_INSERT_DOTTED_CIRCLE    = 0x10,
        HB_BUFFER_FLAG_VERIFY                         = 0x20,
        HB_BUFFER_FLAG_PRODUCE_UNSAFE_TO_CONCAT       = 0x40,
        HB_BUFFER_FLAG_PRODUCE_SAFE_TO_INSERT_TATWEEL = 0x80,
        HB_BUFFER_FLAG_DEFINED                        = 0xFF;

    public static final int
        HB_BUFFER_CLUSTER_LEVEL_MONOTONE_GRAPHEMES  = 0,
        HB_BUFFER_CLUSTER_LEVEL_MONOTONE_CHARACTERS = 1,
        HB_BUFFER_CLUSTER_LEVEL_CHARACTERS          = 2,
        HB_BUFFER_CLUSTER_LEVEL_GRAPHEMES           = 3,
        HB_BUFFER_CLUSTER_LEVEL_DEFAULT             = HB_BUFFER_CLUSTER_LEVEL_MONOTONE_GRAPHEMES;

    public static final int HB_BUFFER_REPLACEMENT_CODEPOINT_DEFAULT = 0xFFFD;

    public static final int
        HB_BUFFER_SERIALIZE_FLAG_DEFAULT        = 0x0,
        HB_BUFFER_SERIALIZE_FLAG_NO_CLUSTERS    = 0x1,
        HB_BUFFER_SERIALIZE_FLAG_NO_POSITIONS   = 0x2,
        HB_BUFFER_SERIALIZE_FLAG_NO_GLYPH_NAMES = 0x4,
        HB_BUFFER_SERIALIZE_FLAG_GLYPH_EXTENTS  = 0x8,
        HB_BUFFER_SERIALIZE_FLAG_GLYPH_FLAGS    = 0x10,
        HB_BUFFER_SERIALIZE_FLAG_NO_ADVANCES    = 0x20,
        HB_BUFFER_SERIALIZE_FLAG_DEFINED        = 0x3F;

    public static final int
        HB_BUFFER_SERIALIZE_FORMAT_TEXT    = HB_TAG('T','E','X','T'),
        HB_BUFFER_SERIALIZE_FORMAT_JSON    = HB_TAG('J','S','O','N'),
        HB_BUFFER_SERIALIZE_FORMAT_INVALID = HB_TAG_NONE;

    public static final int
        HB_BUFFER_DIFF_FLAG_EQUAL                 = 0x0,
        HB_BUFFER_DIFF_FLAG_CONTENT_TYPE_MISMATCH = 0x1,
        HB_BUFFER_DIFF_FLAG_LENGTH_MISMATCH       = 0x2,
        HB_BUFFER_DIFF_FLAG_NOTDEF_PRESENT        = 0x4,
        HB_BUFFER_DIFF_FLAG_DOTTED_CIRCLE_PRESENT = 0x8,
        HB_BUFFER_DIFF_FLAG_CODEPOINT_MISMATCH    = 0x10,
        HB_BUFFER_DIFF_FLAG_CLUSTER_MISMATCH      = 0x20,
        HB_BUFFER_DIFF_FLAG_GLYPH_FLAGS_MISMATCH  = 0x40,
        HB_BUFFER_DIFF_FLAG_POSITION_MISMATCH     = 0x80;

    public static final int
        HB_DRAW_LINE_CAP_BUTT   = 0,
        HB_DRAW_LINE_CAP_SQUARE = 1;

    public static final int HB_FONT_NO_VAR_NAMED_INSTANCE = 0xFFFFFFFF;

    public static final int HB_MAP_VALUE_INVALID = HB_CODEPOINT_INVALID;

    public static final int
        HB_PAINT_IMAGE_FORMAT_PNG  = HB_TAG('p', 'n', 'g', ' '),
        HB_PAINT_IMAGE_FORMAT_SVG  = HB_TAG('s', 'v', 'g', ' '),
        HB_PAINT_IMAGE_FORMAT_BGRA = HB_TAG('B', 'G', 'R', 'A');

    public static final int
        HB_PAINT_EXTEND_PAD     = 0,
        HB_PAINT_EXTEND_REPEAT  = 1,
        HB_PAINT_EXTEND_REFLECT = 2;

    public static final int
        HB_PAINT_COMPOSITE_MODE_CLEAR          = 0,
        HB_PAINT_COMPOSITE_MODE_SRC            = 1,
        HB_PAINT_COMPOSITE_MODE_DEST           = 2,
        HB_PAINT_COMPOSITE_MODE_SRC_OVER       = 3,
        HB_PAINT_COMPOSITE_MODE_DEST_OVER      = 4,
        HB_PAINT_COMPOSITE_MODE_SRC_IN         = 5,
        HB_PAINT_COMPOSITE_MODE_DEST_IN        = 6,
        HB_PAINT_COMPOSITE_MODE_SRC_OUT        = 7,
        HB_PAINT_COMPOSITE_MODE_DEST_OUT       = 8,
        HB_PAINT_COMPOSITE_MODE_SRC_ATOP       = 9,
        HB_PAINT_COMPOSITE_MODE_DEST_ATOP      = 10,
        HB_PAINT_COMPOSITE_MODE_XOR            = 11,
        HB_PAINT_COMPOSITE_MODE_PLUS           = 12,
        HB_PAINT_COMPOSITE_MODE_SCREEN         = 13,
        HB_PAINT_COMPOSITE_MODE_OVERLAY        = 14,
        HB_PAINT_COMPOSITE_MODE_DARKEN         = 15,
        HB_PAINT_COMPOSITE_MODE_LIGHTEN        = 16,
        HB_PAINT_COMPOSITE_MODE_COLOR_DODGE    = 17,
        HB_PAINT_COMPOSITE_MODE_COLOR_BURN     = 18,
        HB_PAINT_COMPOSITE_MODE_HARD_LIGHT     = 19,
        HB_PAINT_COMPOSITE_MODE_SOFT_LIGHT     = 20,
        HB_PAINT_COMPOSITE_MODE_DIFFERENCE     = 21,
        HB_PAINT_COMPOSITE_MODE_EXCLUSION      = 22,
        HB_PAINT_COMPOSITE_MODE_MULTIPLY       = 23,
        HB_PAINT_COMPOSITE_MODE_HSL_HUE        = 24,
        HB_PAINT_COMPOSITE_MODE_HSL_SATURATION = 25,
        HB_PAINT_COMPOSITE_MODE_HSL_COLOR      = 26,
        HB_PAINT_COMPOSITE_MODE_HSL_LUMINOSITY = 27;

    public static final int HB_SET_VALUE_INVALID = HB_CODEPOINT_INVALID;

    public static final int
        STYLE_TAG_ITALIC       = HB_TAG ('i','t','a','l'),
        STYLE_TAG_OPTICAL_SIZE = HB_TAG ('o','p','s','z'),
        STYLE_TAG_SLANT_ANGLE  = HB_TAG ('s','l','n','t'),
        STYLE_TAG_SLANT_RATIO  = HB_TAG ('S','l','n','t'),
        STYLE_TAG_WIDTH        = HB_TAG ('w','d','t','h'),
        STYLE_TAG_WEIGHT       = HB_TAG ('w','g','h','t');

    public static final int HB_UNICODE_MAX = 0x10FFFF;

    public static final int
        HB_UNICODE_GENERAL_CATEGORY_CONTROL             = 0,
        HB_UNICODE_GENERAL_CATEGORY_FORMAT              = 1,
        HB_UNICODE_GENERAL_CATEGORY_UNASSIGNED          = 2,
        HB_UNICODE_GENERAL_CATEGORY_PRIVATE_USE         = 3,
        HB_UNICODE_GENERAL_CATEGORY_SURROGATE           = 4,
        HB_UNICODE_GENERAL_CATEGORY_LOWERCASE_LETTER    = 5,
        HB_UNICODE_GENERAL_CATEGORY_MODIFIER_LETTER     = 6,
        HB_UNICODE_GENERAL_CATEGORY_OTHER_LETTER        = 7,
        HB_UNICODE_GENERAL_CATEGORY_TITLECASE_LETTER    = 8,
        HB_UNICODE_GENERAL_CATEGORY_UPPERCASE_LETTER    = 9,
        HB_UNICODE_GENERAL_CATEGORY_SPACING_MARK        = 10,
        HB_UNICODE_GENERAL_CATEGORY_ENCLOSING_MARK      = 11,
        HB_UNICODE_GENERAL_CATEGORY_NON_SPACING_MARK    = 12,
        HB_UNICODE_GENERAL_CATEGORY_DECIMAL_NUMBER      = 13,
        HB_UNICODE_GENERAL_CATEGORY_LETTER_NUMBER       = 14,
        HB_UNICODE_GENERAL_CATEGORY_OTHER_NUMBER        = 15,
        HB_UNICODE_GENERAL_CATEGORY_CONNECT_PUNCTUATION = 16,
        HB_UNICODE_GENERAL_CATEGORY_DASH_PUNCTUATION    = 17,
        HB_UNICODE_GENERAL_CATEGORY_CLOSE_PUNCTUATION   = 18,
        HB_UNICODE_GENERAL_CATEGORY_FINAL_PUNCTUATION   = 19,
        HB_UNICODE_GENERAL_CATEGORY_INITIAL_PUNCTUATION = 20,
        HB_UNICODE_GENERAL_CATEGORY_OTHER_PUNCTUATION   = 21,
        HB_UNICODE_GENERAL_CATEGORY_OPEN_PUNCTUATION    = 22,
        HB_UNICODE_GENERAL_CATEGORY_CURRENCY_SYMBOL     = 23,
        HB_UNICODE_GENERAL_CATEGORY_MODIFIER_SYMBOL     = 24,
        HB_UNICODE_GENERAL_CATEGORY_MATH_SYMBOL         = 25,
        HB_UNICODE_GENERAL_CATEGORY_OTHER_SYMBOL        = 26,
        HB_UNICODE_GENERAL_CATEGORY_LINE_SEPARATOR      = 27,
        HB_UNICODE_GENERAL_CATEGORY_PARAGRAPH_SEPARATOR = 28,
        HB_UNICODE_GENERAL_CATEGORY_SPACE_SEPARATOR     = 29;

    public static final int
        HB_UNICODE_COMBINING_CLASS_NOT_REORDERED        = 0,
        HB_UNICODE_COMBINING_CLASS_OVERLAY              = 1,
        HB_UNICODE_COMBINING_CLASS_NUKTA                = 7,
        HB_UNICODE_COMBINING_CLASS_KANA_VOICING         = 8,
        HB_UNICODE_COMBINING_CLASS_VIRAMA               = 9,
        HB_UNICODE_COMBINING_CLASS_CCC10                = 10,
        HB_UNICODE_COMBINING_CLASS_CCC11                = 11,
        HB_UNICODE_COMBINING_CLASS_CCC12                = 12,
        HB_UNICODE_COMBINING_CLASS_CCC13                = 13,
        HB_UNICODE_COMBINING_CLASS_CCC14                = 14,
        HB_UNICODE_COMBINING_CLASS_CCC15                = 15,
        HB_UNICODE_COMBINING_CLASS_CCC16                = 16,
        HB_UNICODE_COMBINING_CLASS_CCC17                = 17,
        HB_UNICODE_COMBINING_CLASS_CCC18                = 18,
        HB_UNICODE_COMBINING_CLASS_CCC19                = 19,
        HB_UNICODE_COMBINING_CLASS_CCC20                = 20,
        HB_UNICODE_COMBINING_CLASS_CCC21                = 21,
        HB_UNICODE_COMBINING_CLASS_CCC22                = 22,
        HB_UNICODE_COMBINING_CLASS_CCC23                = 23,
        HB_UNICODE_COMBINING_CLASS_CCC24                = 24,
        HB_UNICODE_COMBINING_CLASS_CCC25                = 25,
        HB_UNICODE_COMBINING_CLASS_CCC26                = 26,
        HB_UNICODE_COMBINING_CLASS_CCC27                = 27,
        HB_UNICODE_COMBINING_CLASS_CCC28                = 28,
        HB_UNICODE_COMBINING_CLASS_CCC29                = 29,
        HB_UNICODE_COMBINING_CLASS_CCC30                = 30,
        HB_UNICODE_COMBINING_CLASS_CCC31                = 31,
        HB_UNICODE_COMBINING_CLASS_CCC32                = 32,
        HB_UNICODE_COMBINING_CLASS_CCC33                = 33,
        HB_UNICODE_COMBINING_CLASS_CCC34                = 34,
        HB_UNICODE_COMBINING_CLASS_CCC35                = 35,
        HB_UNICODE_COMBINING_CLASS_CCC36                = 36,
        HB_UNICODE_COMBINING_CLASS_CCC84                = 84,
        HB_UNICODE_COMBINING_CLASS_CCC91                = 91,
        HB_UNICODE_COMBINING_CLASS_CCC103               = 103,
        HB_UNICODE_COMBINING_CLASS_CCC107               = 107,
        HB_UNICODE_COMBINING_CLASS_CCC118               = 118,
        HB_UNICODE_COMBINING_CLASS_CCC122               = 122,
        HB_UNICODE_COMBINING_CLASS_CCC129               = 129,
        HB_UNICODE_COMBINING_CLASS_CCC130               = 130,
        HB_UNICODE_COMBINING_CLASS_CCC132               = 132,
        HB_UNICODE_COMBINING_CLASS_ATTACHED_BELOW_LEFT  = 200,
        HB_UNICODE_COMBINING_CLASS_ATTACHED_BELOW       = 202,
        HB_UNICODE_COMBINING_CLASS_ATTACHED_ABOVE       = 214,
        HB_UNICODE_COMBINING_CLASS_ATTACHED_ABOVE_RIGHT = 216,
        HB_UNICODE_COMBINING_CLASS_BELOW_LEFT           = 218,
        HB_UNICODE_COMBINING_CLASS_BELOW                = 220,
        HB_UNICODE_COMBINING_CLASS_BELOW_RIGHT          = 222,
        HB_UNICODE_COMBINING_CLASS_LEFT                 = 224,
        HB_UNICODE_COMBINING_CLASS_RIGHT                = 226,
        HB_UNICODE_COMBINING_CLASS_ABOVE_LEFT           = 228,
        HB_UNICODE_COMBINING_CLASS_ABOVE                = 230,
        HB_UNICODE_COMBINING_CLASS_ABOVE_RIGHT          = 232,
        HB_UNICODE_COMBINING_CLASS_DOUBLE_BELOW         = 233,
        HB_UNICODE_COMBINING_CLASS_DOUBLE_ABOVE         = 234,
        HB_UNICODE_COMBINING_CLASS_IOTA_SUBSCRIPT       = 240,
        HB_UNICODE_COMBINING_CLASS_INVALID              = 255;

    public static final int HB_VERSION_MAJOR = 15;

    public static final int HB_VERSION_MINOR = 2;

    public static final int HB_VERSION_MICRO = 0;

    public static final String HB_VERSION_STRING = "15.2.0";

    protected HarfBuzz() {
        throw new UnsupportedOperationException();
    }

    // --- [ hb_tag_from_string ] ---

    /** {@code hb_tag_t hb_tag_from_string(char const * str, int len)} */
    public static @NativeType("hb_tag_t") int hb_tag_from_string(@NativeType("char const *") ByteBuffer str) {
        return $.tag_from_string(memAddress(str), str.remaining());
    }

    /** {@code hb_tag_t hb_tag_from_string(char const * str, int len)} */
    public static @NativeType("hb_tag_t") int hb_tag_from_string(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nASCII(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.tag_from_string(strEncoded, strEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_tag_to_string ] ---

    /** {@code void hb_tag_to_string(hb_tag_t tag, char * buf)} */
    public static void hb_tag_to_string(@NativeType("hb_tag_t") int tag, @NativeType("char *") ByteBuffer buf) {
        if (CHECKS) {
            check(buf, 4);
        }
        $.tag_to_string(tag, memAddress(buf));
    }

    // --- [ hb_direction_from_string ] ---

    /** {@code hb_direction_t hb_direction_from_string(char const * str, int len)} */
    public static @NativeType("hb_direction_t") int hb_direction_from_string(@NativeType("char const *") ByteBuffer str) {
        return $.direction_from_string(memAddress(str), str.remaining());
    }

    /** {@code hb_direction_t hb_direction_from_string(char const * str, int len)} */
    public static @NativeType("hb_direction_t") int hb_direction_from_string(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nASCII(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.direction_from_string(strEncoded, strEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_direction_to_string ] ---

    /** {@code char const * hb_direction_to_string(hb_direction_t direction)} */
    public static @Nullable @NativeType("char const *") String hb_direction_to_string(@NativeType("hb_direction_t") int direction) {
        var __result = $.direction_to_string(direction);
        return memASCIISafe(__result);
    }

    // --- [ hb_language_from_string ] ---

    /** {@code hb_language_t hb_language_from_string(char const * str, int len)} */
    public static @NativeType("hb_language_t") long hb_language_from_string(@NativeType("char const *") ByteBuffer str) {
        return $.language_from_string(memAddress(str), str.remaining());
    }

    /** {@code hb_language_t hb_language_from_string(char const * str, int len)} */
    public static @NativeType("hb_language_t") long hb_language_from_string(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nASCII(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.language_from_string(strEncoded, strEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_language_to_string ] ---

    /** {@code char const * hb_language_to_string(hb_language_t language)} */
    public static @Nullable @NativeType("char const *") String hb_language_to_string(@NativeType("hb_language_t") long language) {
        var __result = $.language_to_string(language);
        return memASCIISafe(__result);
    }

    // --- [ hb_language_get_default ] ---

    /** {@code hb_language_t hb_language_get_default(void)} */
    public static @NativeType("hb_language_t") long hb_language_get_default() {
        return $.language_get_default();
    }

    // --- [ hb_language_matches ] ---

    /** {@code hb_bool_t hb_language_matches(hb_language_t language, hb_language_t specific)} */
    public static @NativeType("hb_bool_t") boolean hb_language_matches(@NativeType("hb_language_t") long language, @NativeType("hb_language_t") long specific) {
        return $.language_matches(language, specific);
    }

    // --- [ hb_script_from_iso15924_tag ] ---

    /** {@code hb_script_t hb_script_from_iso15924_tag(hb_tag_t tag)} */
    public static @NativeType("hb_script_t") int hb_script_from_iso15924_tag(@NativeType("hb_tag_t") int tag) {
        return $.script_from_iso15924_tag(tag);
    }

    // --- [ hb_script_from_string ] ---

    /** {@code hb_script_t hb_script_from_string(char const * str, int len)} */
    public static @NativeType("hb_script_t") int hb_script_from_string(@NativeType("char const *") ByteBuffer str) {
        return $.script_from_string(memAddress(str), str.remaining());
    }

    /** {@code hb_script_t hb_script_from_string(char const * str, int len)} */
    public static @NativeType("hb_script_t") int hb_script_from_string(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nASCII(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.script_from_string(strEncoded, strEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_script_to_iso15924_tag ] ---

    /** {@code hb_tag_t hb_script_to_iso15924_tag(hb_script_t script)} */
    public static @NativeType("hb_tag_t") int hb_script_to_iso15924_tag(@NativeType("hb_script_t") int script) {
        return $.script_to_iso15924_tag(script);
    }

    // --- [ hb_script_get_horizontal_direction ] ---

    /** {@code hb_direction_t hb_script_get_horizontal_direction(hb_script_t script)} */
    public static @NativeType("hb_direction_t") int hb_script_get_horizontal_direction(@NativeType("hb_script_t") int script) {
        return $.script_get_horizontal_direction(script);
    }

    // --- [ hb_feature_from_string ] ---

    /** {@code hb_bool_t hb_feature_from_string(char const * str, int len, hb_feature_t * feature)} */
    public static @NativeType("hb_bool_t") boolean hb_feature_from_string(@NativeType("char const *") ByteBuffer str, @NativeType("hb_feature_t *") hb_feature_t feature) {
        return $.feature_from_string(memAddress(str), str.remaining(), feature.address());
    }

    /** {@code hb_bool_t hb_feature_from_string(char const * str, int len, hb_feature_t * feature)} */
    public static @NativeType("hb_bool_t") boolean hb_feature_from_string(@NativeType("char const *") CharSequence str, @NativeType("hb_feature_t *") hb_feature_t feature) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nASCII(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.feature_from_string(strEncoded, strEncodedLength, feature.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_feature_to_string ] ---

    /** {@code void hb_feature_to_string(hb_feature_t * feature, char * buf, unsigned int size)} */
    public static void hb_feature_to_string(@NativeType("hb_feature_t *") hb_feature_t feature, @NativeType("char *") ByteBuffer buf) {
        $.feature_to_string(feature.address(), memAddress(buf), buf.remaining());
    }

    // --- [ hb_variation_from_string ] ---

    /** {@code hb_bool_t hb_variation_from_string(char const * str, int len, hb_variation_t * variation)} */
    public static @NativeType("hb_bool_t") boolean hb_variation_from_string(@NativeType("char const *") ByteBuffer str, @NativeType("hb_variation_t *") hb_variation_t variation) {
        return $.variation_from_string(memAddress(str), str.remaining(), variation.address());
    }

    /** {@code hb_bool_t hb_variation_from_string(char const * str, int len, hb_variation_t * variation)} */
    public static @NativeType("hb_bool_t") boolean hb_variation_from_string(@NativeType("char const *") CharSequence str, @NativeType("hb_variation_t *") hb_variation_t variation) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nASCII(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.variation_from_string(strEncoded, strEncodedLength, variation.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_variation_to_string ] ---

    /** {@code void hb_variation_to_string(hb_variation_t * variation, char * buf, unsigned int size)} */
    public static void hb_variation_to_string(@NativeType("hb_variation_t *") hb_variation_t variation, @NativeType("char *") ByteBuffer buf) {
        $.variation_to_string(variation.address(), memAddress(buf), buf.remaining());
    }

    // --- [ hb_color_get_alpha ] ---

    /** {@code uint8_t hb_color_get_alpha(hb_color_t color)} */
    public static @NativeType("uint8_t") byte hb_color_get_alpha(@NativeType("hb_color_t") int color) {
        return $.color_get_alpha(color);
    }

    // --- [ hb_color_get_red ] ---

    /** {@code uint8_t hb_color_get_red(hb_color_t color)} */
    public static @NativeType("uint8_t") byte hb_color_get_red(@NativeType("hb_color_t") int color) {
        return $.color_get_red(color);
    }

    // --- [ hb_color_get_green ] ---

    /** {@code uint8_t hb_color_get_green(hb_color_t color)} */
    public static @NativeType("uint8_t") byte hb_color_get_green(@NativeType("hb_color_t") int color) {
        return $.color_get_green(color);
    }

    // --- [ hb_color_get_blue ] ---

    /** {@code uint8_t hb_color_get_blue(hb_color_t color)} */
    public static @NativeType("uint8_t") byte hb_color_get_blue(@NativeType("hb_color_t") int color) {
        return $.color_get_blue(color);
    }

    // --- [ hb_blob_create ] ---

    /** {@code hb_blob_t * hb_blob_create(char const * data, unsigned int length, hb_memory_mode_t mode, void * user_data, hb_destroy_func_t destroy)} */
    public static @NativeType("hb_blob_t *") long hb_blob_create(@NativeType("char const *") ByteBuffer data, @NativeType("hb_memory_mode_t") int mode, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        return $.blob_create(memAddress(data), data.remaining(), mode, user_data, memAddressSafe(destroy));
    }

    // --- [ hb_blob_create_or_fail ] ---

    /** {@code hb_blob_t * hb_blob_create_or_fail(char const * data, unsigned int length, hb_memory_mode_t mode, void * user_data, hb_destroy_func_t destroy)} */
    public static @NativeType("hb_blob_t *") long hb_blob_create_or_fail(@NativeType("char const *") ByteBuffer data, @NativeType("hb_memory_mode_t") int mode, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        return $.blob_create_or_fail(memAddress(data), data.remaining(), mode, user_data, memAddressSafe(destroy));
    }

    // --- [ hb_blob_create_from_file ] ---

    /** {@code hb_blob_t * hb_blob_create_from_file(char const * file_name)} */
    public static @NativeType("hb_blob_t *") long hb_blob_create_from_file(@NativeType("char const *") ByteBuffer file_name) {
        if (CHECKS) {
            checkNT1(file_name);
        }
        return $.blob_create_from_file(memAddress(file_name));
    }

    /** {@code hb_blob_t * hb_blob_create_from_file(char const * file_name)} */
    public static @NativeType("hb_blob_t *") long hb_blob_create_from_file(@NativeType("char const *") CharSequence file_name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file_name, true);
            var file_nameEncoded = stack.getPointerAddress();
            return $.blob_create_from_file(file_nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_blob_create_from_file_or_fail ] ---

    /** {@code hb_blob_t * hb_blob_create_from_file_or_fail(char const * file_name)} */
    public static @NativeType("hb_blob_t *") long hb_blob_create_from_file_or_fail(@NativeType("char const *") ByteBuffer file_name) {
        if (CHECKS) {
            checkNT1(file_name);
        }
        return $.blob_create_from_file_or_fail(memAddress(file_name));
    }

    /** {@code hb_blob_t * hb_blob_create_from_file_or_fail(char const * file_name)} */
    public static @NativeType("hb_blob_t *") long hb_blob_create_from_file_or_fail(@NativeType("char const *") CharSequence file_name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file_name, true);
            var file_nameEncoded = stack.getPointerAddress();
            return $.blob_create_from_file_or_fail(file_nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_blob_create_sub_blob ] ---

    /** {@code hb_blob_t * hb_blob_create_sub_blob(hb_blob_t * parent, unsigned int offset, unsigned int length)} */
    public static @NativeType("hb_blob_t *") long hb_blob_create_sub_blob(@NativeType("hb_blob_t *") long parent, @NativeType("unsigned int") int offset, @NativeType("unsigned int") int length) {
        return $.blob_create_sub_blob(parent, offset, length);
    }

    // --- [ hb_blob_copy_writable_or_fail ] ---

    /** {@code hb_blob_t * hb_blob_copy_writable_or_fail(hb_blob_t * blob)} */
    public static @NativeType("hb_blob_t *") long hb_blob_copy_writable_or_fail(@NativeType("hb_blob_t *") long blob) {
        return $.blob_copy_writable_or_fail(blob);
    }

    // --- [ hb_blob_get_empty ] ---

    /** {@code hb_blob_t * hb_blob_get_empty(void)} */
    public static @NativeType("hb_blob_t *") long hb_blob_get_empty() {
        return $.blob_get_empty();
    }

    // --- [ hb_blob_reference ] ---

    /** {@code hb_blob_t * hb_blob_reference(hb_blob_t * blob)} */
    public static @NativeType("hb_blob_t *") long hb_blob_reference(@NativeType("hb_blob_t *") long blob) {
        return $.blob_reference(blob);
    }

    // --- [ hb_blob_destroy ] ---

    /** {@code void hb_blob_destroy(hb_blob_t * blob)} */
    public static void hb_blob_destroy(@NativeType("hb_blob_t *") long blob) {
        $.blob_destroy(blob);
    }

    // --- [ hb_blob_set_user_data ] ---

    /** {@code hb_bool_t hb_blob_set_user_data(hb_blob_t * blob, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_blob_set_user_data(@NativeType("hb_blob_t *") long blob, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.blob_set_user_data(blob, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_blob_get_user_data ] ---

    /** {@code void * hb_blob_get_user_data(hb_blob_t const * blob, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_blob_get_user_data(@NativeType("hb_blob_t const *") long blob, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.blob_get_user_data(blob, key.address());
    }

    // --- [ hb_blob_make_immutable ] ---

    /** {@code void hb_blob_make_immutable(hb_blob_t * blob)} */
    public static void hb_blob_make_immutable(@NativeType("hb_blob_t *") long blob) {
        $.blob_make_immutable(blob);
    }

    // --- [ hb_blob_is_immutable ] ---

    /** {@code hb_bool_t hb_blob_is_immutable(hb_blob_t * blob)} */
    public static @NativeType("hb_bool_t") boolean hb_blob_is_immutable(@NativeType("hb_blob_t *") long blob) {
        return $.blob_is_immutable(blob);
    }

    // --- [ hb_blob_get_length ] ---

    /** {@code unsigned int hb_blob_get_length(hb_blob_t * blob)} */
    public static @NativeType("unsigned int") int hb_blob_get_length(@NativeType("hb_blob_t *") long blob) {
        return $.blob_get_length(blob);
    }

    // --- [ hb_blob_get_data ] ---

    /** {@code char const * hb_blob_get_data(hb_blob_t * blob, unsigned int * length)} */
    public static @Nullable @NativeType("char const *") ByteBuffer hb_blob_get_data(@NativeType("hb_blob_t *") long blob) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var length = stack.callocInt(1);
        try {
            var __result = $.blob_get_data(blob, memAddress(length));
            return memByteBufferSafe(__result, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_blob_get_data_writable ] ---

    /** {@code char * hb_blob_get_data_writable(hb_blob_t * blob, unsigned int * length)} */
    public static @Nullable @NativeType("char *") ByteBuffer hb_blob_get_data_writable(@NativeType("hb_blob_t *") long blob) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var length = stack.callocInt(1);
        try {
            var __result = $.blob_get_data_writable(blob, memAddress(length));
            return memByteBufferSafe(__result, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_segment_properties_equal ] ---

    /** {@code hb_bool_t hb_segment_properties_equal(hb_segment_properties_t const * a, hb_segment_properties_t const * b)} */
    public static @NativeType("hb_bool_t") boolean hb_segment_properties_equal(@NativeType("hb_segment_properties_t const *") hb_segment_properties_t a, @NativeType("hb_segment_properties_t const *") hb_segment_properties_t b) {
        return $.segment_properties_equal(a.address(), b.address());
    }

    // --- [ hb_segment_properties_hash ] ---

    /** {@code unsigned int hb_segment_properties_hash(hb_segment_properties_t const * p)} */
    public static @NativeType("unsigned int") int hb_segment_properties_hash(@NativeType("hb_segment_properties_t const *") hb_segment_properties_t p) {
        return $.segment_properties_hash(p.address());
    }

    // --- [ hb_segment_properties_overlay ] ---

    /** {@code void hb_segment_properties_overlay(hb_segment_properties_t * p, hb_segment_properties_t const * src)} */
    public static void hb_segment_properties_overlay(@NativeType("hb_segment_properties_t *") hb_segment_properties_t p, @NativeType("hb_segment_properties_t const *") hb_segment_properties_t src) {
        $.segment_properties_overlay(p.address(), src.address());
    }

    // --- [ hb_buffer_create ] ---

    /** {@code hb_buffer_t * hb_buffer_create(void)} */
    public static @NativeType("hb_buffer_t *") long hb_buffer_create() {
        return $.buffer_create();
    }

    // --- [ hb_buffer_create_similar ] ---

    /** {@code hb_buffer_t * hb_buffer_create_similar(hb_buffer_t const * src)} */
    public static @NativeType("hb_buffer_t *") long hb_buffer_create_similar(@NativeType("hb_buffer_t const *") long src) {
        return $.buffer_create_similar(src);
    }

    // --- [ hb_buffer_reset ] ---

    /** {@code void hb_buffer_reset(hb_buffer_t * buffer)} */
    public static void hb_buffer_reset(@NativeType("hb_buffer_t *") long buffer) {
        $.buffer_reset(buffer);
    }

    // --- [ hb_buffer_get_empty ] ---

    /** {@code hb_buffer_t * hb_buffer_get_empty(void)} */
    public static @NativeType("hb_buffer_t *") long hb_buffer_get_empty() {
        return $.buffer_get_empty();
    }

    // --- [ hb_buffer_reference ] ---

    /** {@code hb_buffer_t * hb_buffer_reference(hb_buffer_t * buffer)} */
    public static @NativeType("hb_buffer_t *") long hb_buffer_reference(@NativeType("hb_buffer_t *") long buffer) {
        return $.buffer_reference(buffer);
    }

    // --- [ hb_buffer_destroy ] ---

    /** {@code void hb_buffer_destroy(hb_buffer_t * buffer)} */
    public static void hb_buffer_destroy(@NativeType("hb_buffer_t *") long buffer) {
        $.buffer_destroy(buffer);
    }

    // --- [ hb_buffer_set_user_data ] ---

    /** {@code hb_bool_t hb_buffer_set_user_data(hb_buffer_t * buffer, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_buffer_set_user_data(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.buffer_set_user_data(buffer, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_buffer_get_user_data ] ---

    /** {@code void * hb_buffer_get_user_data(hb_buffer_t const * buffer, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_buffer_get_user_data(@NativeType("hb_buffer_t const *") long buffer, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.buffer_get_user_data(buffer, key.address());
    }

    // --- [ hb_buffer_set_content_type ] ---

    /** {@code void hb_buffer_set_content_type(hb_buffer_t * buffer, hb_buffer_content_type_t content_type)} */
    public static void hb_buffer_set_content_type(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_buffer_content_type_t") int content_type) {
        $.buffer_set_content_type(buffer, content_type);
    }

    // --- [ hb_buffer_get_content_type ] ---

    /** {@code hb_buffer_content_type_t hb_buffer_get_content_type(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_buffer_content_type_t") int hb_buffer_get_content_type(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_content_type(buffer);
    }

    // --- [ hb_buffer_set_unicode_funcs ] ---

    /** {@code void hb_buffer_set_unicode_funcs(hb_buffer_t * buffer, hb_unicode_funcs_t * unicode_funcs)} */
    public static void hb_buffer_set_unicode_funcs(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_unicode_funcs_t *") long unicode_funcs) {
        $.buffer_set_unicode_funcs(buffer, unicode_funcs);
    }

    // --- [ hb_buffer_get_unicode_funcs ] ---

    /** {@code hb_unicode_funcs_t * hb_buffer_get_unicode_funcs(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_unicode_funcs_t *") long hb_buffer_get_unicode_funcs(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_unicode_funcs(buffer);
    }

    // --- [ hb_buffer_set_direction ] ---

    /** {@code void hb_buffer_set_direction(hb_buffer_t * buffer, hb_direction_t direction)} */
    public static void hb_buffer_set_direction(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_direction_t") int direction) {
        $.buffer_set_direction(buffer, direction);
    }

    // --- [ hb_buffer_get_direction ] ---

    /** {@code hb_direction_t hb_buffer_get_direction(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_direction_t") int hb_buffer_get_direction(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_direction(buffer);
    }

    // --- [ hb_buffer_set_script ] ---

    /** {@code void hb_buffer_set_script(hb_buffer_t * buffer, hb_script_t script)} */
    public static void hb_buffer_set_script(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_script_t") int script) {
        $.buffer_set_script(buffer, script);
    }

    // --- [ hb_buffer_get_script ] ---

    /** {@code hb_script_t hb_buffer_get_script(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_script_t") int hb_buffer_get_script(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_script(buffer);
    }

    // --- [ hb_buffer_set_language ] ---

    /** {@code void hb_buffer_set_language(hb_buffer_t * buffer, hb_language_t language)} */
    public static void hb_buffer_set_language(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_language_t") long language) {
        $.buffer_set_language(buffer, language);
    }

    // --- [ hb_buffer_get_language ] ---

    /** {@code hb_language_t hb_buffer_get_language(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_language_t") long hb_buffer_get_language(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_language(buffer);
    }

    // --- [ hb_buffer_set_segment_properties ] ---

    /** {@code void hb_buffer_set_segment_properties(hb_buffer_t * buffer, hb_segment_properties_t const * props)} */
    public static void hb_buffer_set_segment_properties(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_segment_properties_t const *") hb_segment_properties_t props) {
        $.buffer_set_segment_properties(buffer, props.address());
    }

    // --- [ hb_buffer_get_segment_properties ] ---

    /** {@code void hb_buffer_get_segment_properties(hb_buffer_t const * buffer, hb_segment_properties_t * props)} */
    public static void hb_buffer_get_segment_properties(@NativeType("hb_buffer_t const *") long buffer, @NativeType("hb_segment_properties_t *") hb_segment_properties_t props) {
        $.buffer_get_segment_properties(buffer, props.address());
    }

    // --- [ hb_buffer_guess_segment_properties ] ---

    /** {@code void hb_buffer_guess_segment_properties(hb_buffer_t * buffer)} */
    public static void hb_buffer_guess_segment_properties(@NativeType("hb_buffer_t *") long buffer) {
        $.buffer_guess_segment_properties(buffer);
    }

    // --- [ hb_buffer_set_flags ] ---

    /** {@code void hb_buffer_set_flags(hb_buffer_t * buffer, hb_buffer_flags_t flags)} */
    public static void hb_buffer_set_flags(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_buffer_flags_t") int flags) {
        $.buffer_set_flags(buffer, flags);
    }

    // --- [ hb_buffer_get_flags ] ---

    /** {@code hb_buffer_flags_t hb_buffer_get_flags(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_buffer_flags_t") int hb_buffer_get_flags(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_flags(buffer);
    }

    // --- [ hb_buffer_set_cluster_level ] ---

    /** {@code void hb_buffer_set_cluster_level(hb_buffer_t * buffer, hb_buffer_cluster_level_t cluster_level)} */
    public static void hb_buffer_set_cluster_level(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_buffer_cluster_level_t") int cluster_level) {
        $.buffer_set_cluster_level(buffer, cluster_level);
    }

    // --- [ hb_buffer_get_cluster_level ] ---

    /** {@code hb_buffer_cluster_level_t hb_buffer_get_cluster_level(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_buffer_cluster_level_t") int hb_buffer_get_cluster_level(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_cluster_level(buffer);
    }

    // --- [ hb_buffer_set_replacement_codepoint ] ---

    /** {@code void hb_buffer_set_replacement_codepoint(hb_buffer_t * buffer, hb_codepoint_t replacement)} */
    public static void hb_buffer_set_replacement_codepoint(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_codepoint_t") int replacement) {
        $.buffer_set_replacement_codepoint(buffer, replacement);
    }

    // --- [ hb_buffer_get_replacement_codepoint ] ---

    /** {@code hb_codepoint_t hb_buffer_get_replacement_codepoint(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_codepoint_t") int hb_buffer_get_replacement_codepoint(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_replacement_codepoint(buffer);
    }

    // --- [ hb_buffer_set_invisible_glyph ] ---

    /** {@code void hb_buffer_set_invisible_glyph(hb_buffer_t * buffer, hb_codepoint_t invisible)} */
    public static void hb_buffer_set_invisible_glyph(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_codepoint_t") int invisible) {
        $.buffer_set_invisible_glyph(buffer, invisible);
    }

    // --- [ hb_buffer_get_invisible_glyph ] ---

    /** {@code hb_codepoint_t hb_buffer_get_invisible_glyph(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_codepoint_t") int hb_buffer_get_invisible_glyph(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_invisible_glyph(buffer);
    }

    // --- [ hb_buffer_set_not_found_glyph ] ---

    /** {@code void hb_buffer_set_not_found_glyph(hb_buffer_t * buffer, hb_codepoint_t not_found)} */
    public static void hb_buffer_set_not_found_glyph(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_codepoint_t") int not_found) {
        $.buffer_set_not_found_glyph(buffer, not_found);
    }

    // --- [ hb_buffer_get_not_found_glyph ] ---

    /** {@code hb_codepoint_t hb_buffer_get_not_found_glyph(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_codepoint_t") int hb_buffer_get_not_found_glyph(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_not_found_glyph(buffer);
    }

    // --- [ hb_buffer_set_not_found_variation_selector_glyph ] ---

    /** {@code void hb_buffer_set_not_found_variation_selector_glyph(hb_buffer_t * buffer, hb_codepoint_t not_found_variation_selector)} */
    public static void hb_buffer_set_not_found_variation_selector_glyph(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_codepoint_t") int not_found_variation_selector) {
        $.buffer_set_not_found_variation_selector_glyph(buffer, not_found_variation_selector);
    }

    // --- [ hb_buffer_get_not_found_variation_selector_glyph ] ---

    /** {@code hb_codepoint_t hb_buffer_get_not_found_variation_selector_glyph(hb_buffer_t const * buffer)} */
    public static @NativeType("hb_codepoint_t") int hb_buffer_get_not_found_variation_selector_glyph(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_not_found_variation_selector_glyph(buffer);
    }

    // --- [ hb_buffer_set_random_state ] ---

    /** {@code void hb_buffer_set_random_state(hb_buffer_t * buffer, unsigned state)} */
    public static void hb_buffer_set_random_state(@NativeType("hb_buffer_t *") long buffer, @NativeType("unsigned") int state) {
        $.buffer_set_random_state(buffer, state);
    }

    // --- [ hb_buffer_get_random_state ] ---

    /** {@code unsigned hb_buffer_get_random_state(hb_buffer_t const * buffer)} */
    public static @NativeType("unsigned") int hb_buffer_get_random_state(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_random_state(buffer);
    }

    // --- [ hb_buffer_clear_contents ] ---

    /** {@code void hb_buffer_clear_contents(hb_buffer_t * buffer)} */
    public static void hb_buffer_clear_contents(@NativeType("hb_buffer_t *") long buffer) {
        $.buffer_clear_contents(buffer);
    }

    // --- [ hb_buffer_pre_allocate ] ---

    /** {@code hb_bool_t hb_buffer_pre_allocate(hb_buffer_t * buffer, unsigned int size)} */
    public static @NativeType("hb_bool_t") boolean hb_buffer_pre_allocate(@NativeType("hb_buffer_t *") long buffer, @NativeType("unsigned int") int size) {
        return $.buffer_pre_allocate(buffer, size);
    }

    // --- [ hb_buffer_allocation_successful ] ---

    /** {@code hb_bool_t hb_buffer_allocation_successful(hb_buffer_t * buffer)} */
    public static @NativeType("hb_bool_t") boolean hb_buffer_allocation_successful(@NativeType("hb_buffer_t *") long buffer) {
        return $.buffer_allocation_successful(buffer);
    }

    // --- [ hb_buffer_reverse ] ---

    /** {@code void hb_buffer_reverse(hb_buffer_t * buffer)} */
    public static void hb_buffer_reverse(@NativeType("hb_buffer_t *") long buffer) {
        $.buffer_reverse(buffer);
    }

    // --- [ hb_buffer_reverse_range ] ---

    /** {@code void hb_buffer_reverse_range(hb_buffer_t * buffer, unsigned int start, unsigned int end)} */
    public static void hb_buffer_reverse_range(@NativeType("hb_buffer_t *") long buffer, @NativeType("unsigned int") int start, @NativeType("unsigned int") int end) {
        $.buffer_reverse_range(buffer, start, end);
    }

    // --- [ hb_buffer_reverse_clusters ] ---

    /** {@code void hb_buffer_reverse_clusters(hb_buffer_t * buffer)} */
    public static void hb_buffer_reverse_clusters(@NativeType("hb_buffer_t *") long buffer) {
        $.buffer_reverse_clusters(buffer);
    }

    // --- [ hb_buffer_add ] ---

    /** {@code void hb_buffer_add(hb_buffer_t * buffer, hb_codepoint_t codepoint, unsigned int cluster)} */
    public static void hb_buffer_add(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_codepoint_t") int codepoint, @NativeType("unsigned int") int cluster) {
        $.buffer_add(buffer, codepoint, cluster);
    }

    // --- [ hb_buffer_add_utf8 ] ---

    /** {@code void hb_buffer_add_utf8(hb_buffer_t * buffer, char const * text, int text_length, unsigned int item_offset, int item_length)} */
    public static void hb_buffer_add_utf8(@NativeType("hb_buffer_t *") long buffer, @NativeType("char const *") ByteBuffer text, @NativeType("unsigned int") int item_offset, int item_length) {
        $.buffer_add_utf8(buffer, memAddress(text), text.remaining(), item_offset, item_length);
    }

    /** {@code void hb_buffer_add_utf8(hb_buffer_t * buffer, char const * text, int text_length, unsigned int item_offset, int item_length)} */
    public static void hb_buffer_add_utf8(@NativeType("hb_buffer_t *") long buffer, @NativeType("char const *") CharSequence text, @NativeType("unsigned int") int item_offset, int item_length) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            $.buffer_add_utf8(buffer, textEncoded, textEncodedLength, item_offset, item_length);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_buffer_add_utf16 ] ---

    /** {@code void hb_buffer_add_utf16(hb_buffer_t * buffer, uint16_t const * text, int text_length, unsigned int item_offset, int item_length)} */
    public static void hb_buffer_add_utf16(@NativeType("hb_buffer_t *") long buffer, @NativeType("uint16_t const *") ByteBuffer text, @NativeType("unsigned int") int item_offset, int item_length) {
        $.buffer_add_utf16(buffer, memAddress(text), text.remaining() >> 1, item_offset, item_length);
    }

    /** {@code void hb_buffer_add_utf16(hb_buffer_t * buffer, uint16_t const * text, int text_length, unsigned int item_offset, int item_length)} */
    public static void hb_buffer_add_utf16(@NativeType("hb_buffer_t *") long buffer, @NativeType("uint16_t const *") CharSequence text, @NativeType("unsigned int") int item_offset, int item_length) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF16(text, false);
            var textEncoded = stack.getPointerAddress();
            $.buffer_add_utf16(buffer, textEncoded, textEncodedLength >> 1, item_offset, item_length);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_buffer_add_utf32 ] ---

    /** {@code void hb_buffer_add_utf32(hb_buffer_t * buffer, uint32_t const * text, int text_length, unsigned int item_offset, int item_length)} */
    public static void hb_buffer_add_utf32(@NativeType("hb_buffer_t *") long buffer, @NativeType("uint32_t const *") IntBuffer text, @NativeType("unsigned int") int item_offset, int item_length) {
        $.buffer_add_utf32(buffer, memAddress(text), text.remaining(), item_offset, item_length);
    }

    // --- [ hb_buffer_add_latin1 ] ---

    /** {@code void hb_buffer_add_latin1(hb_buffer_t * buffer, uint8_t const * text, int text_length, unsigned int item_offset, int item_length)} */
    public static void hb_buffer_add_latin1(@NativeType("hb_buffer_t *") long buffer, @NativeType("uint8_t const *") ByteBuffer text, @NativeType("unsigned int") int item_offset, int item_length) {
        $.buffer_add_latin1(buffer, memAddress(text), text.remaining(), item_offset, item_length);
    }

    // --- [ hb_buffer_add_codepoints ] ---

    /** {@code void hb_buffer_add_codepoints(hb_buffer_t * buffer, hb_codepoint_t const * text, int text_length, unsigned int item_offset, int item_length)} */
    public static void hb_buffer_add_codepoints(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_codepoint_t const *") IntBuffer text, @NativeType("unsigned int") int item_offset, int item_length) {
        $.buffer_add_codepoints(buffer, memAddress(text), text.remaining(), item_offset, item_length);
    }

    // --- [ hb_buffer_append ] ---

    /** {@code void hb_buffer_append(hb_buffer_t * buffer, hb_buffer_t const * source, unsigned int start, unsigned int end)} */
    public static void hb_buffer_append(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_buffer_t const *") long source, @NativeType("unsigned int") int start, @NativeType("unsigned int") int end) {
        $.buffer_append(buffer, source, start, end);
    }

    // --- [ hb_buffer_set_length ] ---

    /** {@code hb_bool_t hb_buffer_set_length(hb_buffer_t * buffer, unsigned int length)} */
    public static @NativeType("hb_bool_t") boolean hb_buffer_set_length(@NativeType("hb_buffer_t *") long buffer, @NativeType("unsigned int") int length) {
        return $.buffer_set_length(buffer, length);
    }

    // --- [ hb_buffer_get_length ] ---

    /** {@code unsigned int hb_buffer_get_length(hb_buffer_t const * buffer)} */
    public static @NativeType("unsigned int") int hb_buffer_get_length(@NativeType("hb_buffer_t const *") long buffer) {
        return $.buffer_get_length(buffer);
    }

    // --- [ hb_buffer_get_glyph_infos ] ---

    /** {@code hb_glyph_info_t * hb_buffer_get_glyph_infos(hb_buffer_t * buffer, unsigned int * length)} */
    public static @NativeType("hb_glyph_info_t *") hb_glyph_info_t.@Nullable Buffer hb_buffer_get_glyph_infos(@NativeType("hb_buffer_t *") long buffer) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var length = stack.callocInt(1);
        try {
            var __result = $.buffer_get_glyph_infos(buffer, memAddress(length));
            return hb_glyph_info_t.createSafe(__result, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_buffer_get_glyph_positions ] ---

    /** {@code hb_glyph_position_t * hb_buffer_get_glyph_positions(hb_buffer_t * buffer, unsigned int * length)} */
    public static @NativeType("hb_glyph_position_t *") hb_glyph_position_t.@Nullable Buffer hb_buffer_get_glyph_positions(@NativeType("hb_buffer_t *") long buffer) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var length = stack.callocInt(1);
        try {
            var __result = $.buffer_get_glyph_positions(buffer, memAddress(length));
            return hb_glyph_position_t.createSafe(__result, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_buffer_has_positions ] ---

    /** {@code hb_bool_t hb_buffer_has_positions(hb_buffer_t * buffer)} */
    public static @NativeType("hb_bool_t") boolean hb_buffer_has_positions(@NativeType("hb_buffer_t *") long buffer) {
        return $.buffer_has_positions(buffer);
    }

    // --- [ hb_buffer_normalize_glyphs ] ---

    /** {@code void hb_buffer_normalize_glyphs(hb_buffer_t * buffer)} */
    public static void hb_buffer_normalize_glyphs(@NativeType("hb_buffer_t *") long buffer) {
        $.buffer_normalize_glyphs(buffer);
    }

    // --- [ hb_buffer_serialize_format_from_string ] ---

    /** {@code hb_buffer_serialize_format_t hb_buffer_serialize_format_from_string(char const * str, int len)} */
    public static @NativeType("hb_buffer_serialize_format_t") int hb_buffer_serialize_format_from_string(@NativeType("char const *") ByteBuffer str) {
        return $.buffer_serialize_format_from_string(memAddress(str), str.remaining());
    }

    /** {@code hb_buffer_serialize_format_t hb_buffer_serialize_format_from_string(char const * str, int len)} */
    public static @NativeType("hb_buffer_serialize_format_t") int hb_buffer_serialize_format_from_string(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nASCII(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.buffer_serialize_format_from_string(strEncoded, strEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_buffer_serialize_format_to_string ] ---

    /** {@code char const * hb_buffer_serialize_format_to_string(hb_buffer_serialize_format_t format)} */
    public static @Nullable @NativeType("char const *") String hb_buffer_serialize_format_to_string(@NativeType("hb_buffer_serialize_format_t") int format) {
        var __result = $.buffer_serialize_format_to_string(format);
        return memASCIISafe(__result);
    }

    // --- [ hb_buffer_serialize_list_formats ] ---

    /** {@code char const ** hb_buffer_serialize_list_formats(void)} */
    public static @Nullable @NativeType("char const **") PointerBuffer hb_buffer_serialize_list_formats() {
        var __result = $.buffer_serialize_list_formats();
        return memPointerBufferSafe(__result, buffer_serialize_list_formats_COUNT);
    }

    /** {@code char const ** hb_buffer_serialize_list_formats(void)} */
    public static @Nullable @NativeType("char const **") PointerBuffer hb_buffer_serialize_list_formats(long length) {
        var __result = $.buffer_serialize_list_formats();
        return memPointerBufferSafe(__result, (int)length);
    }

    // --- [ hb_buffer_serialize_glyphs ] ---

    /** {@code unsigned int hb_buffer_serialize_glyphs(hb_buffer_t * buffer, unsigned int start, unsigned int end, char * buf, unsigned int buf_size, unsigned int * buf_consumed, hb_font_t * font, hb_buffer_serialize_format_t format, hb_buffer_serialize_flags_t flags)} */
    public static @NativeType("unsigned int") int hb_buffer_serialize_glyphs(@NativeType("hb_buffer_t *") long buffer, @NativeType("unsigned int") int start, @NativeType("unsigned int") int end, @NativeType("char *") ByteBuffer buf, @Nullable @NativeType("unsigned int *") IntBuffer buf_consumed, @NativeType("hb_font_t *") long font, @NativeType("hb_buffer_serialize_format_t") int format, @NativeType("hb_buffer_serialize_flags_t") int flags) {
        if (CHECKS) {
            checkSafe(buf_consumed, 1);
        }
        return $.buffer_serialize_glyphs(buffer, start, end, memAddress(buf), buf.remaining(), memAddressSafe(buf_consumed), font, format, flags);
    }

    // --- [ hb_buffer_serialize_unicode ] ---

    /** {@code unsigned int hb_buffer_serialize_unicode(hb_buffer_t * buffer, unsigned int start, unsigned int end, char * buf, unsigned int buf_size, unsigned int * buf_consumed, hb_buffer_serialize_format_t format, hb_buffer_serialize_flags_t flags)} */
    public static @NativeType("unsigned int") int hb_buffer_serialize_unicode(@NativeType("hb_buffer_t *") long buffer, @NativeType("unsigned int") int start, @NativeType("unsigned int") int end, @NativeType("char *") ByteBuffer buf, @Nullable @NativeType("unsigned int *") IntBuffer buf_consumed, @NativeType("hb_buffer_serialize_format_t") int format, @NativeType("hb_buffer_serialize_flags_t") int flags) {
        if (CHECKS) {
            checkSafe(buf_consumed, 1);
        }
        return $.buffer_serialize_unicode(buffer, start, end, memAddress(buf), buf.remaining(), memAddressSafe(buf_consumed), format, flags);
    }

    // --- [ hb_buffer_serialize ] ---

    /** {@code unsigned int hb_buffer_serialize(hb_buffer_t * buffer, unsigned int start, unsigned int end, char * buf, unsigned int buf_size, unsigned int * buf_consumed, hb_font_t * font, hb_buffer_serialize_format_t format, hb_buffer_serialize_flags_t flags)} */
    public static @NativeType("unsigned int") int hb_buffer_serialize(@NativeType("hb_buffer_t *") long buffer, @NativeType("unsigned int") int start, @NativeType("unsigned int") int end, @NativeType("char *") ByteBuffer buf, @Nullable @NativeType("unsigned int *") IntBuffer buf_consumed, @NativeType("hb_font_t *") long font, @NativeType("hb_buffer_serialize_format_t") int format, @NativeType("hb_buffer_serialize_flags_t") int flags) {
        if (CHECKS) {
            checkSafe(buf_consumed, 1);
        }
        return $.buffer_serialize(buffer, start, end, memAddress(buf), buf.remaining(), memAddressSafe(buf_consumed), font, format, flags);
    }

    // --- [ hb_buffer_deserialize_glyphs ] ---

    /** {@code hb_bool_t hb_buffer_deserialize_glyphs(hb_buffer_t * buffer, char const * buf, int buf_len, char const ** end_ptr, hb_font_t * font, hb_buffer_serialize_format_t format)} */
    public static @NativeType("hb_bool_t") boolean hb_buffer_deserialize_glyphs(@NativeType("hb_buffer_t *") long buffer, @NativeType("char const *") ByteBuffer buf, @Nullable @NativeType("char const **") PointerBuffer end_ptr, @NativeType("hb_font_t *") long font, @NativeType("hb_buffer_serialize_format_t") int format) {
        if (CHECKS) {
            checkSafe(end_ptr, 1);
        }
        return $.buffer_deserialize_glyphs(buffer, memAddress(buf), buf.remaining(), memAddressSafe(end_ptr), font, format);
    }

    // --- [ hb_buffer_deserialize_unicode ] ---

    /** {@code hb_bool_t hb_buffer_deserialize_unicode(hb_buffer_t * buffer, char const * buf, int buf_len, char const ** end_ptr, hb_buffer_serialize_format_t format)} */
    public static @NativeType("hb_bool_t") boolean hb_buffer_deserialize_unicode(@NativeType("hb_buffer_t *") long buffer, @NativeType("char const *") ByteBuffer buf, @Nullable @NativeType("char const **") PointerBuffer end_ptr, @NativeType("hb_buffer_serialize_format_t") int format) {
        if (CHECKS) {
            checkSafe(end_ptr, 1);
        }
        return $.buffer_deserialize_unicode(buffer, memAddress(buf), buf.remaining(), memAddressSafe(end_ptr), format);
    }

    // --- [ hb_buffer_deserialize_glyphs2 ] ---

    /** {@code hb_bool_t hb_buffer_deserialize_glyphs2(hb_buffer_t * buffer, char const * buf, int buf_len, unsigned int * buf_consumed, hb_font_t * font, hb_buffer_serialize_format_t format)} */
    public static @NativeType("hb_bool_t") boolean hb_buffer_deserialize_glyphs2(@NativeType("hb_buffer_t *") long buffer, @NativeType("char const *") ByteBuffer buf, @Nullable @NativeType("unsigned int *") IntBuffer buf_consumed, @NativeType("hb_font_t *") long font, @NativeType("hb_buffer_serialize_format_t") int format) {
        if (CHECKS) {
            checkSafe(buf_consumed, 1);
        }
        return $.buffer_deserialize_glyphs2(buffer, memAddress(buf), buf.remaining(), memAddressSafe(buf_consumed), font, format);
    }

    // --- [ hb_buffer_deserialize_unicode2 ] ---

    /** {@code hb_bool_t hb_buffer_deserialize_unicode2(hb_buffer_t * buffer, char const * buf, int buf_len, unsigned int * buf_consumed, hb_buffer_serialize_format_t format)} */
    public static @NativeType("hb_bool_t") boolean hb_buffer_deserialize_unicode2(@NativeType("hb_buffer_t *") long buffer, @NativeType("char const *") ByteBuffer buf, @Nullable @NativeType("unsigned int *") IntBuffer buf_consumed, @NativeType("hb_buffer_serialize_format_t") int format) {
        if (CHECKS) {
            checkSafe(buf_consumed, 1);
        }
        return $.buffer_deserialize_unicode2(buffer, memAddress(buf), buf.remaining(), memAddressSafe(buf_consumed), format);
    }

    // --- [ hb_buffer_diff ] ---

    /** {@code hb_buffer_diff_flags_t hb_buffer_diff(hb_buffer_t * buffer, hb_buffer_t * reference, hb_codepoint_t dottedcircle_glyph, unsigned int position_fuzz)} */
    public static @NativeType("hb_buffer_diff_flags_t") int hb_buffer_diff(@NativeType("hb_buffer_t *") long buffer, @NativeType("hb_buffer_t *") long reference, @NativeType("hb_codepoint_t") int dottedcircle_glyph, @NativeType("unsigned int") int position_fuzz) {
        return $.buffer_diff(buffer, reference, dottedcircle_glyph, position_fuzz);
    }

    // --- [ hb_buffer_set_message_func ] ---

    /** {@code void hb_buffer_set_message_func(hb_buffer_t * buffer, hb_buffer_message_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_buffer_set_message_func(@NativeType("hb_buffer_t *") long buffer, hb_buffer_message_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.buffer_set_message_func(buffer, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_buffer_changed ] ---

    /** {@code void hb_buffer_changed(hb_buffer_t * buffer)} */
    public static void hb_buffer_changed(@NativeType("hb_buffer_t *") long buffer) {
        $.buffer_changed(buffer);
    }

    // --- [ hb_draw_funcs_set_move_to_func ] ---

    /** {@code void hb_draw_funcs_set_move_to_func(hb_draw_funcs_t * dfuncs, hb_draw_move_to_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_draw_funcs_set_move_to_func(@NativeType("hb_draw_funcs_t *") long dfuncs, hb_draw_move_to_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.draw_funcs_set_move_to_func(dfuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_draw_funcs_set_line_to_func ] ---

    /** {@code void hb_draw_funcs_set_line_to_func(hb_draw_funcs_t * dfuncs, hb_draw_line_to_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_draw_funcs_set_line_to_func(@NativeType("hb_draw_funcs_t *") long dfuncs, hb_draw_line_to_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.draw_funcs_set_line_to_func(dfuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_draw_funcs_set_quadratic_to_func ] ---

    /** {@code void hb_draw_funcs_set_quadratic_to_func(hb_draw_funcs_t * dfuncs, hb_draw_quadratic_to_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_draw_funcs_set_quadratic_to_func(@NativeType("hb_draw_funcs_t *") long dfuncs, hb_draw_quadratic_to_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.draw_funcs_set_quadratic_to_func(dfuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_draw_funcs_set_cubic_to_func ] ---

    /** {@code void hb_draw_funcs_set_cubic_to_func(hb_draw_funcs_t * dfuncs, hb_draw_cubic_to_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_draw_funcs_set_cubic_to_func(@NativeType("hb_draw_funcs_t *") long dfuncs, hb_draw_cubic_to_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.draw_funcs_set_cubic_to_func(dfuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_draw_funcs_set_close_path_func ] ---

    /** {@code void hb_draw_funcs_set_close_path_func(hb_draw_funcs_t * dfuncs, hb_draw_close_path_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_draw_funcs_set_close_path_func(@NativeType("hb_draw_funcs_t *") long dfuncs, hb_draw_close_path_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.draw_funcs_set_close_path_func(dfuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_draw_funcs_set_set_budget_func ] ---

    /** {@code void hb_draw_funcs_set_set_budget_func(hb_draw_funcs_t * dfuncs, hb_draw_set_budget_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_draw_funcs_set_set_budget_func(@NativeType("hb_draw_funcs_t *") long dfuncs, hb_draw_set_budget_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.draw_funcs_set_set_budget_func(dfuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_draw_funcs_set_get_budget_func ] ---

    /** {@code void hb_draw_funcs_set_get_budget_func(hb_draw_funcs_t * dfuncs, hb_draw_get_budget_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_draw_funcs_set_get_budget_func(@NativeType("hb_draw_funcs_t *") long dfuncs, hb_draw_get_budget_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.draw_funcs_set_get_budget_func(dfuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_draw_funcs_set_get_budget_remaining_func ] ---

    /** {@code void hb_draw_funcs_set_get_budget_remaining_func(hb_draw_funcs_t * dfuncs, hb_draw_get_budget_remaining_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_draw_funcs_set_get_budget_remaining_func(@NativeType("hb_draw_funcs_t *") long dfuncs, hb_draw_get_budget_remaining_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.draw_funcs_set_get_budget_remaining_func(dfuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_draw_funcs_create ] ---

    /** {@code hb_draw_funcs_t * hb_draw_funcs_create(void)} */
    public static @NativeType("hb_draw_funcs_t *") long hb_draw_funcs_create() {
        return $.draw_funcs_create();
    }

    // --- [ hb_draw_funcs_get_empty ] ---

    /** {@code hb_draw_funcs_t * hb_draw_funcs_get_empty(void)} */
    public static @NativeType("hb_draw_funcs_t *") long hb_draw_funcs_get_empty() {
        return $.draw_funcs_get_empty();
    }

    // --- [ hb_draw_funcs_reference ] ---

    /** {@code hb_draw_funcs_t * hb_draw_funcs_reference(hb_draw_funcs_t * dfuncs)} */
    public static @NativeType("hb_draw_funcs_t *") long hb_draw_funcs_reference(@NativeType("hb_draw_funcs_t *") long dfuncs) {
        return $.draw_funcs_reference(dfuncs);
    }

    // --- [ hb_draw_funcs_destroy ] ---

    /** {@code void hb_draw_funcs_destroy(hb_draw_funcs_t * dfuncs)} */
    public static void hb_draw_funcs_destroy(@NativeType("hb_draw_funcs_t *") long dfuncs) {
        $.draw_funcs_destroy(dfuncs);
    }

    // --- [ hb_draw_funcs_set_user_data ] ---

    /** {@code hb_bool_t hb_draw_funcs_set_user_data(hb_draw_funcs_t * dfuncs, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_draw_funcs_set_user_data(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.draw_funcs_set_user_data(dfuncs, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_draw_funcs_get_user_data ] ---

    /** {@code void * hb_draw_funcs_get_user_data(hb_draw_funcs_t const * dfuncs, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_draw_funcs_get_user_data(@NativeType("hb_draw_funcs_t const *") long dfuncs, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.draw_funcs_get_user_data(dfuncs, key.address());
    }

    // --- [ hb_draw_funcs_make_immutable ] ---

    /** {@code void hb_draw_funcs_make_immutable(hb_draw_funcs_t * dfuncs)} */
    public static void hb_draw_funcs_make_immutable(@NativeType("hb_draw_funcs_t *") long dfuncs) {
        $.draw_funcs_make_immutable(dfuncs);
    }

    // --- [ hb_draw_funcs_is_immutable ] ---

    /** {@code hb_bool_t hb_draw_funcs_is_immutable(hb_draw_funcs_t * dfuncs)} */
    public static @NativeType("hb_bool_t") boolean hb_draw_funcs_is_immutable(@NativeType("hb_draw_funcs_t *") long dfuncs) {
        return $.draw_funcs_is_immutable(dfuncs);
    }

    // --- [ hb_draw_set_budget ] ---

    /** {@code hb_bool_t hb_draw_set_budget(hb_draw_funcs_t * dfuncs, void * draw_data, int64_t budget)} */
    public static @NativeType("hb_bool_t") boolean hb_draw_set_budget(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") long draw_data, @NativeType("int64_t") long budget) {
        return $.draw_set_budget(dfuncs, draw_data, budget);
    }

    // --- [ hb_draw_get_budget ] ---

    /** {@code int64_t hb_draw_get_budget(hb_draw_funcs_t * dfuncs, void * draw_data)} */
    public static @NativeType("int64_t") long hb_draw_get_budget(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") long draw_data) {
        return $.draw_get_budget(dfuncs, draw_data);
    }

    // --- [ hb_draw_get_budget_remaining ] ---

    /** {@code int64_t hb_draw_get_budget_remaining(hb_draw_funcs_t * dfuncs, void * draw_data)} */
    public static @NativeType("int64_t") long hb_draw_get_budget_remaining(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") long draw_data) {
        return $.draw_get_budget_remaining(dfuncs, draw_data);
    }

    // --- [ hb_draw_move_to ] ---

    /** {@code void hb_draw_move_to(hb_draw_funcs_t * dfuncs, void * draw_data, hb_draw_state_t * st, float to_x, float to_y)} */
    public static void hb_draw_move_to(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") ByteBuffer draw_data, @NativeType("hb_draw_state_t *") hb_draw_state_t st, float to_x, float to_y) {
        $.draw_move_to(dfuncs, memAddress(draw_data), st.address(), to_x, to_y);
    }

    // --- [ hb_draw_line_to ] ---

    /** {@code void hb_draw_line_to(hb_draw_funcs_t * dfuncs, void * draw_data, hb_draw_state_t * st, float to_x, float to_y)} */
    public static void hb_draw_line_to(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") ByteBuffer draw_data, @NativeType("hb_draw_state_t *") hb_draw_state_t st, float to_x, float to_y) {
        $.draw_line_to(dfuncs, memAddress(draw_data), st.address(), to_x, to_y);
    }

    // --- [ hb_draw_quadratic_to ] ---

    /** {@code void hb_draw_quadratic_to(hb_draw_funcs_t * dfuncs, void * draw_data, hb_draw_state_t * st, float control_x, float control_y, float to_x, float to_y)} */
    public static void hb_draw_quadratic_to(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") ByteBuffer draw_data, @NativeType("hb_draw_state_t *") hb_draw_state_t st, float control_x, float control_y, float to_x, float to_y) {
        $.draw_quadratic_to(dfuncs, memAddress(draw_data), st.address(), control_x, control_y, to_x, to_y);
    }

    // --- [ hb_draw_cubic_to ] ---

    /** {@code void hb_draw_cubic_to(hb_draw_funcs_t * dfuncs, void * draw_data, hb_draw_state_t * st, float control1_x, float control1_y, float control2_x, float control2_y, float to_x, float to_y)} */
    public static void hb_draw_cubic_to(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") ByteBuffer draw_data, @NativeType("hb_draw_state_t *") hb_draw_state_t st, float control1_x, float control1_y, float control2_x, float control2_y, float to_x, float to_y) {
        $.draw_cubic_to(dfuncs, memAddress(draw_data), st.address(), control1_x, control1_y, control2_x, control2_y, to_x, to_y);
    }

    // --- [ hb_draw_close_path ] ---

    /** {@code void hb_draw_close_path(hb_draw_funcs_t * dfuncs, void * draw_data, hb_draw_state_t * st)} */
    public static void hb_draw_close_path(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") ByteBuffer draw_data, @NativeType("hb_draw_state_t *") hb_draw_state_t st) {
        $.draw_close_path(dfuncs, memAddress(draw_data), st.address());
    }

    // --- [ hb_draw_line ] ---

    /** {@code void hb_draw_line(hb_draw_funcs_t * dfuncs, void * draw_data, hb_draw_state_t * st, float x0, float y0, float w0, float x1, float y1, float w1, hb_draw_line_cap_t cap)} */
    public static void hb_draw_line(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") ByteBuffer draw_data, @NativeType("hb_draw_state_t *") hb_draw_state_t st, float x0, float y0, float w0, float x1, float y1, float w1, @NativeType("hb_draw_line_cap_t") int cap) {
        $.draw_line(dfuncs, memAddress(draw_data), st.address(), x0, y0, w0, x1, y1, w1, cap);
    }

    // --- [ hb_draw_rectangle ] ---

    /** {@code void hb_draw_rectangle(hb_draw_funcs_t * dfuncs, void * draw_data, hb_draw_state_t * st, float x, float y, float w, float h, float stroke_width)} */
    public static void hb_draw_rectangle(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") ByteBuffer draw_data, @NativeType("hb_draw_state_t *") hb_draw_state_t st, float x, float y, float w, float h, float stroke_width) {
        $.draw_rectangle(dfuncs, memAddress(draw_data), st.address(), x, y, w, h, stroke_width);
    }

    // --- [ hb_draw_circle ] ---

    /** {@code void hb_draw_circle(hb_draw_funcs_t * dfuncs, void * draw_data, hb_draw_state_t * st, float cx, float cy, float r, float stroke_width)} */
    public static void hb_draw_circle(@NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") ByteBuffer draw_data, @NativeType("hb_draw_state_t *") hb_draw_state_t st, float cx, float cy, float r, float stroke_width) {
        $.draw_circle(dfuncs, memAddress(draw_data), st.address(), cx, cy, r, stroke_width);
    }

    // --- [ hb_face_count ] ---

    /** {@code unsigned int hb_face_count(hb_blob_t * blob)} */
    public static @NativeType("unsigned int") int hb_face_count(@NativeType("hb_blob_t *") long blob) {
        return $.face_count(blob);
    }

    // --- [ hb_face_create ] ---

    /** {@code hb_face_t * hb_face_create(hb_blob_t * blob, unsigned int index)} */
    public static @NativeType("hb_face_t *") long hb_face_create(@NativeType("hb_blob_t *") long blob, @NativeType("unsigned int") int index) {
        return $.face_create(blob, index);
    }

    // --- [ hb_face_create_or_fail ] ---

    /** {@code hb_face_t * hb_face_create_or_fail(hb_blob_t * blob, unsigned int index)} */
    public static @NativeType("hb_face_t *") long hb_face_create_or_fail(@NativeType("hb_blob_t *") long blob, @NativeType("unsigned int") int index) {
        return $.face_create_or_fail(blob, index);
    }

    // --- [ hb_face_create_or_fail_using ] ---

    /** {@code hb_face_t * hb_face_create_or_fail_using(hb_blob_t * blob, unsigned int index, char const * loader_name)} */
    public static @NativeType("hb_face_t *") long hb_face_create_or_fail_using(@NativeType("hb_blob_t *") long blob, @NativeType("unsigned int") int index, @Nullable @NativeType("char const *") ByteBuffer loader_name) {
        if (CHECKS) {
            checkNT1Safe(loader_name);
        }
        return $.face_create_or_fail_using(blob, index, memAddressSafe(loader_name));
    }

    /** {@code hb_face_t * hb_face_create_or_fail_using(hb_blob_t * blob, unsigned int index, char const * loader_name)} */
    public static @NativeType("hb_face_t *") long hb_face_create_or_fail_using(@NativeType("hb_blob_t *") long blob, @NativeType("unsigned int") int index, @Nullable @NativeType("char const *") CharSequence loader_name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(loader_name, true);
            var loader_nameEncoded = loader_name == null ? NULL : stack.getPointerAddress();
            return $.face_create_or_fail_using(blob, index, loader_nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_face_create_from_file_or_fail ] ---

    /** {@code hb_face_t * hb_face_create_from_file_or_fail(char const * file_name, unsigned int index)} */
    public static @NativeType("hb_face_t *") long hb_face_create_from_file_or_fail(@NativeType("char const *") ByteBuffer file_name, @NativeType("unsigned int") int index) {
        if (CHECKS) {
            checkNT1(file_name);
        }
        return $.face_create_from_file_or_fail(memAddress(file_name), index);
    }

    /** {@code hb_face_t * hb_face_create_from_file_or_fail(char const * file_name, unsigned int index)} */
    public static @NativeType("hb_face_t *") long hb_face_create_from_file_or_fail(@NativeType("char const *") CharSequence file_name, @NativeType("unsigned int") int index) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file_name, true);
            var file_nameEncoded = stack.getPointerAddress();
            return $.face_create_from_file_or_fail(file_nameEncoded, index);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_face_create_from_file_or_fail_using ] ---

    /** {@code hb_face_t * hb_face_create_from_file_or_fail_using(char const * file_name, unsigned int index, char const * loader_name)} */
    public static @NativeType("hb_face_t *") long hb_face_create_from_file_or_fail_using(@NativeType("char const *") ByteBuffer file_name, @NativeType("unsigned int") int index, @Nullable @NativeType("char const *") ByteBuffer loader_name) {
        if (CHECKS) {
            checkNT1(file_name);
            checkNT1Safe(loader_name);
        }
        return $.face_create_from_file_or_fail_using(memAddress(file_name), index, memAddressSafe(loader_name));
    }

    /** {@code hb_face_t * hb_face_create_from_file_or_fail_using(char const * file_name, unsigned int index, char const * loader_name)} */
    public static @NativeType("hb_face_t *") long hb_face_create_from_file_or_fail_using(@NativeType("char const *") CharSequence file_name, @NativeType("unsigned int") int index, @Nullable @NativeType("char const *") CharSequence loader_name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file_name, true);
            var file_nameEncoded = stack.getPointerAddress();
            stack.nUTF8Safe(loader_name, true);
            var loader_nameEncoded = loader_name == null ? NULL : stack.getPointerAddress();
            return $.face_create_from_file_or_fail_using(file_nameEncoded, index, loader_nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_face_list_loaders ] ---

    /** {@code char const ** hb_face_list_loaders(void)} */
    public static @Nullable @NativeType("char const **") PointerBuffer hb_face_list_loaders() {
        var __result = $.face_list_loaders();
        return memPointerBufferSafe(__result, face_list_loaders_COUNT);
    }

    /** {@code char const ** hb_face_list_loaders(void)} */
    public static @Nullable @NativeType("char const **") PointerBuffer hb_face_list_loaders(long length) {
        var __result = $.face_list_loaders();
        return memPointerBufferSafe(__result, (int)length);
    }

    // --- [ hb_face_create_for_tables ] ---

    /** {@code hb_face_t * hb_face_create_for_tables(hb_reference_table_func_t reference_table_func, void * user_data, hb_destroy_func_t destroy)} */
    public static @NativeType("hb_face_t *") long hb_face_create_for_tables(hb_reference_table_func_t reference_table_func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        return $.face_create_for_tables(reference_table_func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_face_get_empty ] ---

    /** {@code hb_face_t * hb_face_get_empty(void)} */
    public static @NativeType("hb_face_t *") long hb_face_get_empty() {
        return $.face_get_empty();
    }

    // --- [ hb_face_reference ] ---

    /** {@code hb_face_t * hb_face_reference(hb_face_t * face)} */
    public static @NativeType("hb_face_t *") long hb_face_reference(@NativeType("hb_face_t *") long face) {
        return $.face_reference(face);
    }

    // --- [ hb_face_destroy ] ---

    /** {@code void hb_face_destroy(hb_face_t * face)} */
    public static void hb_face_destroy(@NativeType("hb_face_t *") long face) {
        $.face_destroy(face);
    }

    // --- [ hb_face_set_user_data ] ---

    /** {@code hb_bool_t hb_face_set_user_data(hb_face_t * face, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_face_set_user_data(@NativeType("hb_face_t *") long face, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.face_set_user_data(face, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_face_get_user_data ] ---

    /** {@code void * hb_face_get_user_data(hb_face_t const * face, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_face_get_user_data(@NativeType("hb_face_t const *") long face, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.face_get_user_data(face, key.address());
    }

    // --- [ hb_face_make_immutable ] ---

    /** {@code void hb_face_make_immutable(hb_face_t * face)} */
    public static void hb_face_make_immutable(@NativeType("hb_face_t *") long face) {
        $.face_make_immutable(face);
    }

    // --- [ hb_face_is_immutable ] ---

    /** {@code hb_bool_t hb_face_is_immutable(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_face_is_immutable(@NativeType("hb_face_t *") long face) {
        return $.face_is_immutable(face);
    }

    // --- [ hb_face_reference_table ] ---

    /** {@code hb_blob_t * hb_face_reference_table(hb_face_t const * face, hb_tag_t tag)} */
    public static @NativeType("hb_blob_t *") long hb_face_reference_table(@NativeType("hb_face_t const *") long face, @NativeType("hb_tag_t") int tag) {
        return $.face_reference_table(face, tag);
    }

    // --- [ hb_face_reference_blob ] ---

    /** {@code hb_blob_t * hb_face_reference_blob(hb_face_t * face)} */
    public static @NativeType("hb_blob_t *") long hb_face_reference_blob(@NativeType("hb_face_t *") long face) {
        return $.face_reference_blob(face);
    }

    // --- [ hb_face_set_index ] ---

    /** {@code void hb_face_set_index(hb_face_t * face, unsigned int index)} */
    public static void hb_face_set_index(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int index) {
        $.face_set_index(face, index);
    }

    // --- [ hb_face_get_index ] ---

    /** {@code unsigned int hb_face_get_index(hb_face_t const * face)} */
    public static @NativeType("unsigned int") int hb_face_get_index(@NativeType("hb_face_t const *") long face) {
        return $.face_get_index(face);
    }

    // --- [ hb_face_set_upem ] ---

    /** {@code void hb_face_set_upem(hb_face_t * face, unsigned int upem)} */
    public static void hb_face_set_upem(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int upem) {
        $.face_set_upem(face, upem);
    }

    // --- [ hb_face_get_upem ] ---

    /** {@code unsigned int hb_face_get_upem(hb_face_t const * face)} */
    public static @NativeType("unsigned int") int hb_face_get_upem(@NativeType("hb_face_t const *") long face) {
        return $.face_get_upem(face);
    }

    // --- [ hb_face_set_glyph_count ] ---

    /** {@code void hb_face_set_glyph_count(hb_face_t * face, unsigned int glyph_count)} */
    public static void hb_face_set_glyph_count(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int glyph_count) {
        $.face_set_glyph_count(face, glyph_count);
    }

    // --- [ hb_face_get_glyph_count ] ---

    /** {@code unsigned int hb_face_get_glyph_count(hb_face_t const * face)} */
    public static @NativeType("unsigned int") int hb_face_get_glyph_count(@NativeType("hb_face_t const *") long face) {
        return $.face_get_glyph_count(face);
    }

    // --- [ hb_face_set_get_table_tags_func ] ---

    /** {@code void hb_face_set_get_table_tags_func(hb_face_t * face, hb_get_table_tags_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_face_set_get_table_tags_func(@NativeType("hb_face_t *") long face, hb_get_table_tags_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.face_set_get_table_tags_func(face, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_face_get_table_tags ] ---

    /** {@code unsigned int hb_face_get_table_tags(hb_face_t const * face, unsigned int start_offset, unsigned int * table_count, hb_tag_t * table_tags)} */
    public static @NativeType("unsigned int") int hb_face_get_table_tags(@NativeType("hb_face_t const *") long face, @NativeType("unsigned int") int start_offset, @NativeType("unsigned int *") IntBuffer table_count, @NativeType("hb_tag_t *") IntBuffer table_tags) {
        if (CHECKS) {
            check(table_count, 1);
            check(table_tags, table_count.get(table_count.position()));
        }
        return $.face_get_table_tags(face, start_offset, memAddress(table_count), memAddress(table_tags));
    }

    // --- [ hb_face_collect_unicodes ] ---

    /** {@code void hb_face_collect_unicodes(hb_face_t * face, hb_set_t * out)} */
    public static void hb_face_collect_unicodes(@NativeType("hb_face_t *") long face, @NativeType("hb_set_t *") long out) {
        $.face_collect_unicodes(face, out);
    }

    // --- [ hb_face_collect_nominal_glyph_mapping ] ---

    /** {@code void hb_face_collect_nominal_glyph_mapping(hb_face_t * face, hb_map_t * mapping, hb_set_t * unicodes)} */
    public static void hb_face_collect_nominal_glyph_mapping(@NativeType("hb_face_t *") long face, @NativeType("hb_map_t *") long mapping, @NativeType("hb_set_t *") long unicodes) {
        $.face_collect_nominal_glyph_mapping(face, mapping, unicodes);
    }

    // --- [ hb_face_collect_variation_selectors ] ---

    /** {@code void hb_face_collect_variation_selectors(hb_face_t * face, hb_set_t * out)} */
    public static void hb_face_collect_variation_selectors(@NativeType("hb_face_t *") long face, @NativeType("hb_set_t *") long out) {
        $.face_collect_variation_selectors(face, out);
    }

    // --- [ hb_face_collect_variation_unicodes ] ---

    /** {@code void hb_face_collect_variation_unicodes(hb_face_t * face, hb_codepoint_t variation_selector, hb_set_t * out)} */
    public static void hb_face_collect_variation_unicodes(@NativeType("hb_face_t *") long face, @NativeType("hb_codepoint_t") int variation_selector, @NativeType("hb_set_t *") long out) {
        $.face_collect_variation_unicodes(face, variation_selector, out);
    }

    // --- [ hb_face_builder_create ] ---

    /** {@code hb_face_t * hb_face_builder_create(void)} */
    public static @NativeType("hb_face_t *") long hb_face_builder_create() {
        return $.face_builder_create();
    }

    // --- [ hb_face_builder_add_table ] ---

    /** {@code hb_bool_t hb_face_builder_add_table(hb_face_t * face, hb_tag_t tag, hb_blob_t * blob)} */
    public static @NativeType("hb_bool_t") boolean hb_face_builder_add_table(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int tag, @NativeType("hb_blob_t *") long blob) {
        return $.face_builder_add_table(face, tag, blob);
    }

    // --- [ hb_face_builder_sort_tables ] ---

    /** {@code void hb_face_builder_sort_tables(hb_face_t * face, hb_tag_t const * tags)} */
    public static void hb_face_builder_sort_tables(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t const *") IntBuffer tags) {
        if (CHECKS) {
            checkNT(tags);
        }
        $.face_builder_sort_tables(face, memAddress(tags));
    }

    // --- [ hb_font_funcs_create ] ---

    /** {@code hb_font_funcs_t * hb_font_funcs_create(void)} */
    public static @NativeType("hb_font_funcs_t *") long hb_font_funcs_create() {
        return $.font_funcs_create();
    }

    // --- [ hb_font_funcs_get_empty ] ---

    /** {@code hb_font_funcs_t * hb_font_funcs_get_empty(void)} */
    public static @NativeType("hb_font_funcs_t *") long hb_font_funcs_get_empty() {
        return $.font_funcs_get_empty();
    }

    // --- [ hb_font_funcs_reference ] ---

    /** {@code hb_font_funcs_t * hb_font_funcs_reference(hb_font_funcs_t * ffuncs)} */
    public static @NativeType("hb_font_funcs_t *") long hb_font_funcs_reference(@NativeType("hb_font_funcs_t *") long ffuncs) {
        return $.font_funcs_reference(ffuncs);
    }

    // --- [ hb_font_funcs_destroy ] ---

    /** {@code void hb_font_funcs_destroy(hb_font_funcs_t * ffuncs)} */
    public static void hb_font_funcs_destroy(@NativeType("hb_font_funcs_t *") long ffuncs) {
        $.font_funcs_destroy(ffuncs);
    }

    // --- [ hb_font_funcs_set_user_data ] ---

    /** {@code hb_bool_t hb_font_funcs_set_user_data(hb_font_funcs_t * ffuncs, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_font_funcs_set_user_data(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.font_funcs_set_user_data(ffuncs, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_font_funcs_get_user_data ] ---

    /** {@code void * hb_font_funcs_get_user_data(hb_font_funcs_t const * ffuncs, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_font_funcs_get_user_data(@NativeType("hb_font_funcs_t const *") long ffuncs, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.font_funcs_get_user_data(ffuncs, key.address());
    }

    // --- [ hb_font_funcs_make_immutable ] ---

    /** {@code void hb_font_funcs_make_immutable(hb_font_funcs_t * ffuncs)} */
    public static void hb_font_funcs_make_immutable(@NativeType("hb_font_funcs_t *") long ffuncs) {
        $.font_funcs_make_immutable(ffuncs);
    }

    // --- [ hb_font_funcs_is_immutable ] ---

    /** {@code hb_bool_t hb_font_funcs_is_immutable(hb_font_funcs_t * ffuncs)} */
    public static @NativeType("hb_bool_t") boolean hb_font_funcs_is_immutable(@NativeType("hb_font_funcs_t *") long ffuncs) {
        return $.font_funcs_is_immutable(ffuncs);
    }

    // --- [ hb_font_funcs_set_font_h_extents_func ] ---

    /** {@code void hb_font_funcs_set_font_h_extents_func(hb_font_funcs_t * ffuncs, hb_font_get_font_h_extents_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_font_h_extents_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_font_h_extents_func_t") hb_font_get_font_extents_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_font_h_extents_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_font_v_extents_func ] ---

    /** {@code void hb_font_funcs_set_font_v_extents_func(hb_font_funcs_t * ffuncs, hb_font_get_font_v_extents_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_font_v_extents_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_font_v_extents_func_t") hb_font_get_font_extents_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_font_v_extents_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_nominal_glyph_func ] ---

    /** {@code void hb_font_funcs_set_nominal_glyph_func(hb_font_funcs_t * ffuncs, hb_font_get_nominal_glyph_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_nominal_glyph_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_get_nominal_glyph_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_nominal_glyph_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_nominal_glyphs_func ] ---

    /** {@code void hb_font_funcs_set_nominal_glyphs_func(hb_font_funcs_t * ffuncs, hb_font_get_nominal_glyphs_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_nominal_glyphs_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_get_nominal_glyphs_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_nominal_glyphs_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_variation_glyph_func ] ---

    /** {@code void hb_font_funcs_set_variation_glyph_func(hb_font_funcs_t * ffuncs, hb_font_get_variation_glyph_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_variation_glyph_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_get_variation_glyph_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_variation_glyph_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_h_advance_func ] ---

    /** {@code void hb_font_funcs_set_glyph_h_advance_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_h_advance_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_h_advance_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_glyph_h_advance_func_t") hb_font_get_glyph_advance_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_h_advance_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_v_advance_func ] ---

    /** {@code void hb_font_funcs_set_glyph_v_advance_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_v_advance_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_v_advance_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_glyph_v_advance_func_t") hb_font_get_glyph_advance_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_v_advance_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_h_advances_func ] ---

    /** {@code void hb_font_funcs_set_glyph_h_advances_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_h_advances_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_h_advances_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_glyph_h_advances_func_t") hb_font_get_glyph_advances_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_h_advances_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_v_advances_func ] ---

    /** {@code void hb_font_funcs_set_glyph_v_advances_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_v_advances_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_v_advances_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_glyph_v_advances_func_t") hb_font_get_glyph_advances_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_v_advances_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_h_origin_func ] ---

    /** {@code void hb_font_funcs_set_glyph_h_origin_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_h_origin_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_h_origin_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_glyph_h_origin_func_t") hb_font_get_glyph_origin_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_h_origin_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_v_origin_func ] ---

    /** {@code void hb_font_funcs_set_glyph_v_origin_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_v_origin_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_v_origin_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_glyph_v_origin_func_t") hb_font_get_glyph_origin_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_v_origin_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_h_origins_func ] ---

    /** {@code void hb_font_funcs_set_glyph_h_origins_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_h_origins_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_h_origins_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_glyph_h_origins_func_t") hb_font_get_glyph_origins_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_h_origins_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_v_origins_func ] ---

    /** {@code void hb_font_funcs_set_glyph_v_origins_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_v_origins_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_v_origins_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_glyph_v_origins_func_t") hb_font_get_glyph_origins_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_v_origins_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_h_kerning_func ] ---

    /** {@code void hb_font_funcs_set_glyph_h_kerning_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_h_kerning_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_h_kerning_func(@NativeType("hb_font_funcs_t *") long ffuncs, @NativeType("hb_font_get_glyph_h_kerning_func_t") hb_font_get_glyph_kerning_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_h_kerning_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_extents_func ] ---

    /** {@code void hb_font_funcs_set_glyph_extents_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_extents_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_extents_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_get_glyph_extents_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_extents_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_contour_point_func ] ---

    /** {@code void hb_font_funcs_set_glyph_contour_point_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_contour_point_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_contour_point_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_get_glyph_contour_point_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_contour_point_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_name_func ] ---

    /** {@code void hb_font_funcs_set_glyph_name_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_name_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_name_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_get_glyph_name_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_name_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_glyph_from_name_func ] ---

    /** {@code void hb_font_funcs_set_glyph_from_name_func(hb_font_funcs_t * ffuncs, hb_font_get_glyph_from_name_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_glyph_from_name_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_get_glyph_from_name_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_glyph_from_name_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_draw_glyph_func ] ---

    /** {@code void hb_font_funcs_set_draw_glyph_func(hb_font_funcs_t * ffuncs, hb_font_draw_glyph_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_draw_glyph_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_draw_glyph_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_draw_glyph_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_draw_glyph_or_fail_func ] ---

    /** {@code void hb_font_funcs_set_draw_glyph_or_fail_func(hb_font_funcs_t * ffuncs, hb_font_draw_glyph_or_fail_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_draw_glyph_or_fail_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_draw_glyph_or_fail_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_draw_glyph_or_fail_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_paint_glyph_func ] ---

    /** {@code void hb_font_funcs_set_paint_glyph_func(hb_font_funcs_t * ffuncs, hb_font_paint_glyph_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_paint_glyph_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_paint_glyph_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_paint_glyph_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_funcs_set_paint_glyph_or_fail_func ] ---

    /** {@code void hb_font_funcs_set_paint_glyph_or_fail_func(hb_font_funcs_t * ffuncs, hb_font_paint_glyph_or_fail_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_font_funcs_set_paint_glyph_or_fail_func(@NativeType("hb_font_funcs_t *") long ffuncs, hb_font_paint_glyph_or_fail_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.font_funcs_set_paint_glyph_or_fail_func(ffuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_get_h_extents ] ---

    /** {@code hb_bool_t hb_font_get_h_extents(hb_font_t * font, hb_font_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_h_extents(@NativeType("hb_font_t *") long font, @NativeType("hb_font_extents_t *") hb_font_extents_t extents) {
        return $.font_get_h_extents(font, extents.address());
    }

    // --- [ hb_font_get_v_extents ] ---

    /** {@code hb_bool_t hb_font_get_v_extents(hb_font_t * font, hb_font_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_v_extents(@NativeType("hb_font_t *") long font, @NativeType("hb_font_extents_t *") hb_font_extents_t extents) {
        return $.font_get_v_extents(font, extents.address());
    }

    // --- [ hb_font_get_nominal_glyph ] ---

    /** {@code hb_bool_t hb_font_get_nominal_glyph(hb_font_t * font, hb_codepoint_t unicode, hb_codepoint_t * glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_nominal_glyph(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int unicode, @NativeType("hb_codepoint_t *") IntBuffer glyph) {
        if (CHECKS) {
            check(glyph, 1);
        }
        return $.font_get_nominal_glyph(font, unicode, memAddress(glyph));
    }

    // --- [ hb_font_get_variation_glyph ] ---

    /** {@code hb_bool_t hb_font_get_variation_glyph(hb_font_t * font, hb_codepoint_t unicode, hb_codepoint_t variation_selector, hb_codepoint_t * glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_variation_glyph(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int unicode, @NativeType("hb_codepoint_t") int variation_selector, @NativeType("hb_codepoint_t *") IntBuffer glyph) {
        if (CHECKS) {
            check(glyph, 1);
        }
        return $.font_get_variation_glyph(font, unicode, variation_selector, memAddress(glyph));
    }

    // --- [ hb_font_get_nominal_glyphs ] ---

    /** {@code unsigned int hb_font_get_nominal_glyphs(hb_font_t * font, unsigned int count, hb_codepoint_t const * first_unicode, unsigned int unicode_stride, hb_codepoint_t * first_glyph, unsigned int glyph_stride)} */
    public static @NativeType("unsigned int") int hb_font_get_nominal_glyphs(@NativeType("hb_font_t *") long font, @NativeType("unsigned int") int count, @NativeType("hb_codepoint_t const *") IntBuffer first_unicode, @NativeType("unsigned int") int unicode_stride, @NativeType("hb_codepoint_t *") IntBuffer first_glyph, @NativeType("unsigned int") int glyph_stride) {
        if (CHECKS) {
            check(first_unicode, (count * unicode_stride) >> 2);
            check(first_glyph, (count * glyph_stride) >> 2);
        }
        return $.font_get_nominal_glyphs(font, count, memAddress(first_unicode), unicode_stride, memAddress(first_glyph), glyph_stride);
    }

    // --- [ hb_font_get_glyph_h_advance ] ---

    /** {@code hb_position_t hb_font_get_glyph_h_advance(hb_font_t * font, hb_codepoint_t glyph)} */
    public static @NativeType("hb_position_t") int hb_font_get_glyph_h_advance(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        return $.font_get_glyph_h_advance(font, glyph);
    }

    // --- [ hb_font_get_glyph_v_advance ] ---

    /** {@code hb_position_t hb_font_get_glyph_v_advance(hb_font_t * font, hb_codepoint_t glyph)} */
    public static @NativeType("hb_position_t") int hb_font_get_glyph_v_advance(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        return $.font_get_glyph_v_advance(font, glyph);
    }

    // --- [ hb_font_get_glyph_h_advances ] ---

    /** {@code void hb_font_get_glyph_h_advances(hb_font_t * font, unsigned int count, hb_codepoint_t const * first_glyph, unsigned int glyph_stride, hb_position_t * first_advance, unsigned int advance_stride)} */
    public static void hb_font_get_glyph_h_advances(@NativeType("hb_font_t *") long font, @NativeType("unsigned int") int count, @NativeType("hb_codepoint_t const *") IntBuffer first_glyph, @NativeType("unsigned int") int glyph_stride, @NativeType("hb_position_t *") IntBuffer first_advance, @NativeType("unsigned int") int advance_stride) {
        if (CHECKS) {
            check(first_glyph, (count * glyph_stride) >> 2);
            check(first_advance, (count * advance_stride) >> 2);
        }
        $.font_get_glyph_h_advances(font, count, memAddress(first_glyph), glyph_stride, memAddress(first_advance), advance_stride);
    }

    // --- [ hb_font_get_glyph_v_advances ] ---

    /** {@code void hb_font_get_glyph_v_advances(hb_font_t * font, unsigned int count, hb_codepoint_t const * first_glyph, unsigned int glyph_stride, hb_position_t * first_advance, unsigned int advance_stride)} */
    public static void hb_font_get_glyph_v_advances(@NativeType("hb_font_t *") long font, @NativeType("unsigned int") int count, @NativeType("hb_codepoint_t const *") IntBuffer first_glyph, @NativeType("unsigned int") int glyph_stride, @NativeType("hb_position_t *") IntBuffer first_advance, @NativeType("unsigned int") int advance_stride) {
        if (CHECKS) {
            check(first_glyph, (count * glyph_stride) >> 2);
            check(first_advance, (count * advance_stride) >> 2);
        }
        $.font_get_glyph_v_advances(font, count, memAddress(first_glyph), glyph_stride, memAddress(first_advance), advance_stride);
    }

    // --- [ hb_font_get_glyph_h_origin ] ---

    /** {@code hb_bool_t hb_font_get_glyph_h_origin(hb_font_t * font, hb_codepoint_t glyph, hb_position_t * x, hb_position_t * y)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_h_origin(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_position_t *") IntBuffer x, @NativeType("hb_position_t *") IntBuffer y) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
        }
        return $.font_get_glyph_h_origin(font, glyph, memAddress(x), memAddress(y));
    }

    // --- [ hb_font_get_glyph_v_origin ] ---

    /** {@code hb_bool_t hb_font_get_glyph_v_origin(hb_font_t * font, hb_codepoint_t glyph, hb_position_t * x, hb_position_t * y)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_v_origin(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_position_t *") IntBuffer x, @NativeType("hb_position_t *") IntBuffer y) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
        }
        return $.font_get_glyph_v_origin(font, glyph, memAddress(x), memAddress(y));
    }

    // --- [ hb_font_get_glyph_h_origins ] ---

    /** {@code hb_bool_t hb_font_get_glyph_h_origins(hb_font_t * font, unsigned int count, hb_codepoint_t const * first_glyph, unsigned glyph_stride, hb_position_t * first_x, unsigned x_stride, hb_position_t * first_y, unsigned y_stride)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_h_origins(@NativeType("hb_font_t *") long font, @NativeType("unsigned int") int count, @NativeType("hb_codepoint_t const *") IntBuffer first_glyph, @NativeType("unsigned") int glyph_stride, @NativeType("hb_position_t *") IntBuffer first_x, @NativeType("unsigned") int x_stride, @NativeType("hb_position_t *") IntBuffer first_y, @NativeType("unsigned") int y_stride) {
        if (CHECKS) {
            check(first_glyph, (count * glyph_stride) >> 2);
            check(first_x, (count * x_stride) >> 2);
            check(first_y, (count * y_stride) >> 2);
        }
        return $.font_get_glyph_h_origins(font, count, memAddress(first_glyph), glyph_stride, memAddress(first_x), x_stride, memAddress(first_y), y_stride);
    }

    // --- [ hb_font_get_glyph_v_origins ] ---

    /** {@code hb_bool_t hb_font_get_glyph_v_origins(hb_font_t * font, unsigned int count, hb_codepoint_t const * first_glyph, unsigned glyph_stride, hb_position_t * first_x, unsigned x_stride, hb_position_t * first_y, unsigned y_stride)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_v_origins(@NativeType("hb_font_t *") long font, @NativeType("unsigned int") int count, @NativeType("hb_codepoint_t const *") IntBuffer first_glyph, @NativeType("unsigned") int glyph_stride, @NativeType("hb_position_t *") IntBuffer first_x, @NativeType("unsigned") int x_stride, @NativeType("hb_position_t *") IntBuffer first_y, @NativeType("unsigned") int y_stride) {
        if (CHECKS) {
            check(first_glyph, (count * glyph_stride) >> 2);
            check(first_x, (count * x_stride) >> 2);
            check(first_y, (count * y_stride) >> 2);
        }
        return $.font_get_glyph_v_origins(font, count, memAddress(first_glyph), glyph_stride, memAddress(first_x), x_stride, memAddress(first_y), y_stride);
    }

    // --- [ hb_font_get_glyph_h_kerning ] ---

    /** {@code hb_position_t hb_font_get_glyph_h_kerning(hb_font_t * font, hb_codepoint_t left_glyph, hb_codepoint_t right_glyph)} */
    public static @NativeType("hb_position_t") int hb_font_get_glyph_h_kerning(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int left_glyph, @NativeType("hb_codepoint_t") int right_glyph) {
        return $.font_get_glyph_h_kerning(font, left_glyph, right_glyph);
    }

    // --- [ hb_font_get_glyph_extents ] ---

    /** {@code hb_bool_t hb_font_get_glyph_extents(hb_font_t * font, hb_codepoint_t glyph, hb_glyph_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_extents(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_glyph_extents_t *") hb_glyph_extents_t extents) {
        return $.font_get_glyph_extents(font, glyph, extents.address());
    }

    // --- [ hb_font_get_glyph_contour_point ] ---

    /** {@code hb_bool_t hb_font_get_glyph_contour_point(hb_font_t * font, hb_codepoint_t glyph, unsigned int point_index, hb_position_t * x, hb_position_t * y)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_contour_point(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("unsigned int") int point_index, @NativeType("hb_position_t *") IntBuffer x, @NativeType("hb_position_t *") IntBuffer y) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
        }
        return $.font_get_glyph_contour_point(font, glyph, point_index, memAddress(x), memAddress(y));
    }

    // --- [ hb_font_get_glyph_name ] ---

    /** {@code hb_bool_t hb_font_get_glyph_name(hb_font_t * font, hb_codepoint_t glyph, char * name, unsigned int size)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_name(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("char *") ByteBuffer name) {
        return $.font_get_glyph_name(font, glyph, memAddress(name), name.remaining());
    }

    // --- [ hb_font_get_glyph_from_name ] ---

    /** {@code hb_bool_t hb_font_get_glyph_from_name(hb_font_t * font, char const * name, int len, hb_codepoint_t * glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_from_name(@NativeType("hb_font_t *") long font, @NativeType("char const *") ByteBuffer name, @NativeType("hb_codepoint_t *") IntBuffer glyph) {
        if (CHECKS) {
            check(glyph, 1);
        }
        return $.font_get_glyph_from_name(font, memAddress(name), name.remaining(), memAddress(glyph));
    }

    /** {@code hb_bool_t hb_font_get_glyph_from_name(hb_font_t * font, char const * name, int len, hb_codepoint_t * glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_from_name(@NativeType("hb_font_t *") long font, @NativeType("char const *") CharSequence name, @NativeType("hb_codepoint_t *") IntBuffer glyph) {
        if (CHECKS) {
            check(glyph, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var nameEncodedLength = stack.nASCII(name, false);
            var nameEncoded = stack.getPointerAddress();
            return $.font_get_glyph_from_name(font, nameEncoded, nameEncodedLength, memAddress(glyph));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_font_draw_glyph ] ---

    /** {@code void hb_font_draw_glyph(hb_font_t * font, hb_codepoint_t glyph, hb_draw_funcs_t * dfuncs, void * draw_data)} */
    public static void hb_font_draw_glyph(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") long draw_data) {
        $.font_draw_glyph(font, glyph, dfuncs, draw_data);
    }

    // --- [ hb_font_draw_glyph_or_fail ] ---

    /** {@code hb_bool_t hb_font_draw_glyph_or_fail(hb_font_t * font, hb_codepoint_t glyph, hb_draw_funcs_t * dfuncs, void * draw_data)} */
    public static @NativeType("hb_bool_t") boolean hb_font_draw_glyph_or_fail(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_draw_funcs_t *") long dfuncs, @NativeType("void *") long draw_data) {
        return $.font_draw_glyph_or_fail(font, glyph, dfuncs, draw_data);
    }

    // --- [ hb_font_paint_glyph ] ---

    /** {@code void hb_font_paint_glyph(hb_font_t * font, hb_codepoint_t glyph, hb_draw_funcs_t * pfuncs, void * paint_data, unsigned int palette_index, hb_color_t foreground)} */
    public static void hb_font_paint_glyph(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_draw_funcs_t *") long pfuncs, @NativeType("void *") long paint_data, @NativeType("unsigned int") int palette_index, @NativeType("hb_color_t") int foreground) {
        $.font_paint_glyph(font, glyph, pfuncs, paint_data, palette_index, foreground);
    }

    // --- [ hb_font_paint_glyph_or_fail ] ---

    /** {@code hb_bool_t hb_font_paint_glyph_or_fail(hb_font_t * font, hb_codepoint_t glyph, hb_draw_funcs_t * pfuncs, void * paint_data, unsigned int palette_index, hb_color_t foreground)} */
    public static @NativeType("hb_bool_t") boolean hb_font_paint_glyph_or_fail(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_draw_funcs_t *") long pfuncs, @NativeType("void *") long paint_data, @NativeType("unsigned int") int palette_index, @NativeType("hb_color_t") int foreground) {
        return $.font_paint_glyph_or_fail(font, glyph, pfuncs, paint_data, palette_index, foreground);
    }

    // --- [ hb_font_get_glyph ] ---

    /** {@code hb_bool_t hb_font_get_glyph(hb_font_t * font, hb_codepoint_t unicode, hb_codepoint_t variation_selector, hb_codepoint_t * glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int unicode, @NativeType("hb_codepoint_t") int variation_selector, @NativeType("hb_codepoint_t *") IntBuffer glyph) {
        if (CHECKS) {
            check(glyph, 1);
        }
        return $.font_get_glyph(font, unicode, variation_selector, memAddress(glyph));
    }

    // --- [ hb_font_get_extents_for_direction ] ---

    /** {@code void hb_font_get_extents_for_direction(hb_font_t * font, hb_direction_t direction, hb_font_extents_t * extents)} */
    public static void hb_font_get_extents_for_direction(@NativeType("hb_font_t *") long font, @NativeType("hb_direction_t") int direction, @NativeType("hb_font_extents_t *") hb_font_extents_t extents) {
        $.font_get_extents_for_direction(font, direction, extents.address());
    }

    // --- [ hb_font_get_glyph_advance_for_direction ] ---

    /** {@code void hb_font_get_glyph_advance_for_direction(hb_font_t * font, hb_codepoint_t glyph, hb_direction_t direction, hb_position_t * x, hb_position_t * y)} */
    public static void hb_font_get_glyph_advance_for_direction(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_direction_t") int direction, @NativeType("hb_position_t *") IntBuffer x, @NativeType("hb_position_t *") IntBuffer y) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
        }
        $.font_get_glyph_advance_for_direction(font, glyph, direction, memAddress(x), memAddress(y));
    }

    // --- [ hb_font_get_glyph_advances_for_direction ] ---

    /** {@code void hb_font_get_glyph_advances_for_direction(hb_font_t * font, hb_direction_t direction, unsigned int count, hb_codepoint_t const * first_glyph, unsigned int glyph_stride, hb_position_t * first_advance, unsigned int advance_stride)} */
    public static void hb_font_get_glyph_advances_for_direction(@NativeType("hb_font_t *") long font, @NativeType("hb_direction_t") int direction, @NativeType("unsigned int") int count, @NativeType("hb_codepoint_t const *") IntBuffer first_glyph, @NativeType("unsigned int") int glyph_stride, @NativeType("hb_position_t *") IntBuffer first_advance, @NativeType("unsigned int") int advance_stride) {
        if (CHECKS) {
            check(first_glyph, (count * glyph_stride) >> 2);
            check(first_advance, (count * advance_stride) >> 2);
        }
        $.font_get_glyph_advances_for_direction(font, direction, count, memAddress(first_glyph), glyph_stride, memAddress(first_advance), advance_stride);
    }

    // --- [ hb_font_get_glyph_origin_for_direction ] ---

    /** {@code void hb_font_get_glyph_origin_for_direction(hb_font_t * font, hb_codepoint_t glyph, hb_direction_t direction, hb_position_t * x, hb_position_t * y)} */
    public static void hb_font_get_glyph_origin_for_direction(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_direction_t") int direction, @NativeType("hb_position_t *") IntBuffer x, @NativeType("hb_position_t *") IntBuffer y) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
        }
        $.font_get_glyph_origin_for_direction(font, glyph, direction, memAddress(x), memAddress(y));
    }

    // --- [ hb_font_add_glyph_origin_for_direction ] ---

    /** {@code void hb_font_add_glyph_origin_for_direction(hb_font_t * font, hb_codepoint_t glyph, hb_direction_t direction, hb_position_t * x, hb_position_t * y)} */
    public static void hb_font_add_glyph_origin_for_direction(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_direction_t") int direction, @NativeType("hb_position_t *") IntBuffer x, @NativeType("hb_position_t *") IntBuffer y) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
        }
        $.font_add_glyph_origin_for_direction(font, glyph, direction, memAddress(x), memAddress(y));
    }

    // --- [ hb_font_subtract_glyph_origin_for_direction ] ---

    /** {@code void hb_font_subtract_glyph_origin_for_direction(hb_font_t * font, hb_codepoint_t glyph, hb_direction_t direction, hb_position_t * x, hb_position_t * y)} */
    public static void hb_font_subtract_glyph_origin_for_direction(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_direction_t") int direction, @NativeType("hb_position_t *") IntBuffer x, @NativeType("hb_position_t *") IntBuffer y) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
        }
        $.font_subtract_glyph_origin_for_direction(font, glyph, direction, memAddress(x), memAddress(y));
    }

    // --- [ hb_font_get_glyph_kerning_for_direction ] ---

    /** {@code void hb_font_get_glyph_kerning_for_direction(hb_font_t * font, hb_codepoint_t first_glyph, hb_codepoint_t second_glyph, hb_direction_t direction, hb_position_t * x, hb_position_t * y)} */
    public static void hb_font_get_glyph_kerning_for_direction(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int first_glyph, @NativeType("hb_codepoint_t") int second_glyph, @NativeType("hb_direction_t") int direction, @NativeType("hb_position_t *") IntBuffer x, @NativeType("hb_position_t *") IntBuffer y) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
        }
        $.font_get_glyph_kerning_for_direction(font, first_glyph, second_glyph, direction, memAddress(x), memAddress(y));
    }

    // --- [ hb_font_get_glyph_extents_for_origin ] ---

    /** {@code hb_bool_t hb_font_get_glyph_extents_for_origin(hb_font_t * font, hb_codepoint_t glyph, hb_direction_t direction, hb_glyph_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_extents_for_origin(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_direction_t") int direction, @NativeType("hb_glyph_extents_t *") hb_glyph_extents_t extents) {
        return $.font_get_glyph_extents_for_origin(font, glyph, direction, extents.address());
    }

    // --- [ hb_font_get_glyph_contour_point_for_origin ] ---

    /** {@code hb_bool_t hb_font_get_glyph_contour_point_for_origin(hb_font_t * font, hb_codepoint_t glyph, unsigned int point_index, hb_direction_t direction, hb_position_t * x, hb_position_t * y)} */
    public static @NativeType("hb_bool_t") boolean hb_font_get_glyph_contour_point_for_origin(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("unsigned int") int point_index, @NativeType("hb_direction_t") int direction, @NativeType("hb_position_t *") IntBuffer x, @NativeType("hb_position_t *") IntBuffer y) {
        if (CHECKS) {
            check(x, 1);
            check(y, 1);
        }
        return $.font_get_glyph_contour_point_for_origin(font, glyph, point_index, direction, memAddress(x), memAddress(y));
    }

    // --- [ hb_font_glyph_to_string ] ---

    /** {@code void hb_font_glyph_to_string(hb_font_t * font, hb_codepoint_t glyph, char * s, unsigned int size)} */
    public static void hb_font_glyph_to_string(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("char *") ByteBuffer s) {
        $.font_glyph_to_string(font, glyph, memAddress(s), s.remaining());
    }

    // --- [ hb_font_glyph_from_string ] ---

    /** {@code hb_bool_t hb_font_glyph_from_string(hb_font_t * font, char const * s, int len, hb_codepoint_t * glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_font_glyph_from_string(@NativeType("hb_font_t *") long font, @NativeType("char const *") ByteBuffer s, @NativeType("hb_codepoint_t *") IntBuffer glyph) {
        if (CHECKS) {
            check(glyph, 1);
        }
        return $.font_glyph_from_string(font, memAddress(s), s.remaining(), memAddress(glyph));
    }

    /** {@code hb_bool_t hb_font_glyph_from_string(hb_font_t * font, char const * s, int len, hb_codepoint_t * glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_font_glyph_from_string(@NativeType("hb_font_t *") long font, @NativeType("char const *") CharSequence s, @NativeType("hb_codepoint_t *") IntBuffer glyph) {
        if (CHECKS) {
            check(glyph, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var sEncodedLength = stack.nASCII(s, false);
            var sEncoded = stack.getPointerAddress();
            return $.font_glyph_from_string(font, sEncoded, sEncodedLength, memAddress(glyph));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_font_create ] ---

    /** {@code hb_font_t * hb_font_create(hb_face_t * face)} */
    public static @NativeType("hb_font_t *") long hb_font_create(@NativeType("hb_face_t *") long face) {
        return $.font_create(face);
    }

    // --- [ hb_font_create_without_funcs_or_fail ] ---

    /** {@code hb_font_t * hb_font_create_without_funcs_or_fail(hb_face_t * face)} */
    public static @NativeType("hb_font_t *") long hb_font_create_without_funcs_or_fail(@NativeType("hb_face_t *") long face) {
        return $.font_create_without_funcs_or_fail(face);
    }

    // --- [ hb_font_create_sub_font ] ---

    /** {@code hb_font_t * hb_font_create_sub_font(hb_font_t * parent)} */
    public static @NativeType("hb_font_t *") long hb_font_create_sub_font(@NativeType("hb_font_t *") long parent) {
        return $.font_create_sub_font(parent);
    }

    // --- [ hb_font_get_empty ] ---

    /** {@code hb_font_t * hb_font_get_empty(void)} */
    public static @NativeType("hb_font_t *") long hb_font_get_empty() {
        return $.font_get_empty();
    }

    // --- [ hb_font_reference ] ---

    /** {@code hb_font_t * hb_font_reference(hb_font_t * font)} */
    public static @NativeType("hb_font_t *") long hb_font_reference(@NativeType("hb_font_t *") long font) {
        return $.font_reference(font);
    }

    // --- [ hb_font_destroy ] ---

    /** {@code void hb_font_destroy(hb_font_t * font)} */
    public static void hb_font_destroy(@NativeType("hb_font_t *") long font) {
        $.font_destroy(font);
    }

    // --- [ hb_font_set_user_data ] ---

    /** {@code hb_bool_t hb_font_set_user_data(hb_font_t * font, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_font_set_user_data(@NativeType("hb_font_t *") long font, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.font_set_user_data(font, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_font_get_user_data ] ---

    /** {@code void * hb_font_get_user_data(hb_font_t const * font, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_font_get_user_data(@NativeType("hb_font_t const *") long font, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.font_get_user_data(font, key.address());
    }

    // --- [ hb_font_make_immutable ] ---

    /** {@code void hb_font_make_immutable(hb_font_t * font)} */
    public static void hb_font_make_immutable(@NativeType("hb_font_t *") long font) {
        $.font_make_immutable(font);
    }

    // --- [ hb_font_is_immutable ] ---

    /** {@code hb_bool_t hb_font_is_immutable(hb_font_t * font)} */
    public static @NativeType("hb_bool_t") boolean hb_font_is_immutable(@NativeType("hb_font_t *") long font) {
        return $.font_is_immutable(font);
    }

    // --- [ hb_font_get_serial ] ---

    /** {@code unsigned int hb_font_get_serial(hb_font_t * font)} */
    public static @NativeType("unsigned int") int hb_font_get_serial(@NativeType("hb_font_t *") long font) {
        return $.font_get_serial(font);
    }

    // --- [ hb_font_changed ] ---

    /** {@code void hb_font_changed(hb_font_t * font)} */
    public static void hb_font_changed(@NativeType("hb_font_t *") long font) {
        $.font_changed(font);
    }

    // --- [ hb_font_set_parent ] ---

    /** {@code void hb_font_set_parent(hb_font_t * font, hb_font_t * parent)} */
    public static void hb_font_set_parent(@NativeType("hb_font_t *") long font, @NativeType("hb_font_t *") long parent) {
        $.font_set_parent(font, parent);
    }

    // --- [ hb_font_get_parent ] ---

    /** {@code hb_font_t * hb_font_get_parent(hb_font_t * font)} */
    public static @NativeType("hb_font_t *") long hb_font_get_parent(@NativeType("hb_font_t *") long font) {
        return $.font_get_parent(font);
    }

    // --- [ hb_font_set_face ] ---

    /** {@code void hb_font_set_face(hb_font_t * font, hb_face_t * face)} */
    @Deprecated
    public static void hb_font_set_face(@NativeType("hb_font_t *") long font, @NativeType("hb_face_t *") long face) {
        $.font_set_face(font, face);
    }

    // --- [ hb_font_get_face ] ---

    /** {@code hb_face_t * hb_font_get_face(hb_font_t * font)} */
    public static @NativeType("hb_face_t *") long hb_font_get_face(@NativeType("hb_font_t *") long font) {
        return $.font_get_face(font);
    }

    // --- [ hb_font_set_funcs ] ---

    /** {@code void hb_font_set_funcs(hb_font_t * font, hb_font_funcs_t * klass, void * font_data, hb_destroy_func_t destroy)} */
    public static void hb_font_set_funcs(@NativeType("hb_font_t *") long font, @NativeType("hb_font_funcs_t *") long klass, @NativeType("void *") long font_data, @Nullable hb_destroy_func_t destroy) {
        $.font_set_funcs(font, klass, font_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_set_funcs_data ] ---

    /** {@code void hb_font_set_funcs_data(hb_font_t * font, void * font_data, hb_destroy_func_t destroy)} */
    public static void hb_font_set_funcs_data(@NativeType("hb_font_t *") long font, @NativeType("void *") long font_data, @Nullable hb_destroy_func_t destroy) {
        $.font_set_funcs_data(font, font_data, memAddressSafe(destroy));
    }

    // --- [ hb_font_set_funcs_using ] ---

    /** {@code hb_bool_t hb_font_set_funcs_using(hb_font_t * font, char const * name)} */
    public static @NativeType("hb_bool_t") boolean hb_font_set_funcs_using(@NativeType("hb_font_t *") long font, @Nullable @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1Safe(name);
        }
        return $.font_set_funcs_using(font, memAddressSafe(name));
    }

    /** {@code hb_bool_t hb_font_set_funcs_using(hb_font_t * font, char const * name)} */
    public static @NativeType("hb_bool_t") boolean hb_font_set_funcs_using(@NativeType("hb_font_t *") long font, @Nullable @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(name, true);
            var nameEncoded = name == null ? NULL : stack.getPointerAddress();
            return $.font_set_funcs_using(font, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_font_list_funcs ] ---

    /** {@code char const ** hb_font_list_funcs(void)} */
    public static @Nullable @NativeType("char const **") PointerBuffer hb_font_list_funcs() {
        var __result = $.font_list_funcs();
        return memPointerBufferSafe(__result, font_list_funcs_COUNT);
    }

    /** {@code char const ** hb_font_list_funcs(void)} */
    public static @Nullable @NativeType("char const **") PointerBuffer hb_font_list_funcs(long length) {
        var __result = $.font_list_funcs();
        return memPointerBufferSafe(__result, (int)length);
    }

    // --- [ hb_font_set_scale ] ---

    /** {@code void hb_font_set_scale(hb_font_t * font, int x_scale, int y_scale)} */
    public static void hb_font_set_scale(@NativeType("hb_font_t *") long font, int x_scale, int y_scale) {
        $.font_set_scale(font, x_scale, y_scale);
    }

    // --- [ hb_font_get_scale ] ---

    /** {@code void hb_font_get_scale(hb_font_t * font, int * x_scale, int * y_scale)} */
    public static void hb_font_get_scale(@NativeType("hb_font_t *") long font, @NativeType("int *") IntBuffer x_scale, @NativeType("int *") IntBuffer y_scale) {
        if (CHECKS) {
            check(x_scale, 1);
            check(y_scale, 1);
        }
        $.font_get_scale(font, memAddress(x_scale), memAddress(y_scale));
    }

    // --- [ hb_font_set_ppem ] ---

    /** {@code void hb_font_set_ppem(hb_font_t * font, unsigned int x_ppem, unsigned int y_ppem)} */
    public static void hb_font_set_ppem(@NativeType("hb_font_t *") long font, @NativeType("unsigned int") int x_ppem, @NativeType("unsigned int") int y_ppem) {
        $.font_set_ppem(font, x_ppem, y_ppem);
    }

    // --- [ hb_font_get_ppem ] ---

    /** {@code void hb_font_get_ppem(hb_font_t * font, unsigned int * x_ppem, unsigned int * y_ppem)} */
    public static void hb_font_get_ppem(@NativeType("hb_font_t *") long font, @NativeType("unsigned int *") IntBuffer x_ppem, @NativeType("unsigned int *") IntBuffer y_ppem) {
        if (CHECKS) {
            check(x_ppem, 1);
            check(y_ppem, 1);
        }
        $.font_get_ppem(font, memAddress(x_ppem), memAddress(y_ppem));
    }

    // --- [ hb_font_set_ptem ] ---

    /** {@code void hb_font_set_ptem(hb_font_t * font, float ptem)} */
    public static void hb_font_set_ptem(@NativeType("hb_font_t *") long font, float ptem) {
        $.font_set_ptem(font, ptem);
    }

    // --- [ hb_font_get_ptem ] ---

    /** {@code float hb_font_get_ptem(hb_font_t * font)} */
    public static float hb_font_get_ptem(@NativeType("hb_font_t *") long font) {
        return $.font_get_ptem(font);
    }

    // --- [ hb_font_is_synthetic ] ---

    /** {@code hb_bool_t hb_font_is_synthetic(hb_font_t * font)} */
    public static @NativeType("hb_bool_t") boolean hb_font_is_synthetic(@NativeType("hb_font_t *") long font) {
        return $.font_is_synthetic(font);
    }

    // --- [ hb_font_set_synthetic_bold ] ---

    /** {@code void hb_font_set_synthetic_bold(hb_font_t * font, float x_embolden, float y_embolden, hb_bool_t in_place)} */
    public static void hb_font_set_synthetic_bold(@NativeType("hb_font_t *") long font, float x_embolden, float y_embolden, @NativeType("hb_bool_t") boolean in_place) {
        $.font_set_synthetic_bold(font, x_embolden, y_embolden, in_place);
    }

    // --- [ hb_font_get_synthetic_bold ] ---

    /** {@code void hb_font_get_synthetic_bold(hb_font_t * font, float * x_embolden, float * y_embolden, hb_bool_t * in_place)} */
    public static void hb_font_get_synthetic_bold(@NativeType("hb_font_t *") long font, @Nullable @NativeType("float *") FloatBuffer x_embolden, @Nullable @NativeType("float *") FloatBuffer y_embolden, @Nullable @NativeType("hb_bool_t *") IntBuffer in_place) {
        if (CHECKS) {
            checkSafe(x_embolden, 1);
            checkSafe(y_embolden, 1);
            checkSafe(in_place, 1);
        }
        $.font_get_synthetic_bold(font, memAddressSafe(x_embolden), memAddressSafe(y_embolden), memAddressSafe(in_place));
    }

    // --- [ hb_font_set_synthetic_slant ] ---

    /** {@code void hb_font_set_synthetic_slant(hb_font_t * font, float slant)} */
    public static void hb_font_set_synthetic_slant(@NativeType("hb_font_t *") long font, float slant) {
        $.font_set_synthetic_slant(font, slant);
    }

    // --- [ hb_font_get_synthetic_slant ] ---

    /** {@code float hb_font_get_synthetic_slant(hb_font_t * font)} */
    public static float hb_font_get_synthetic_slant(@NativeType("hb_font_t *") long font) {
        return $.font_get_synthetic_slant(font);
    }

    // --- [ hb_font_set_variations ] ---

    /** {@code void hb_font_set_variations(hb_font_t * font, hb_variation_t const * variations, unsigned int variations_length)} */
    public static void hb_font_set_variations(@NativeType("hb_font_t *") long font, @NativeType("hb_variation_t const *") hb_variation_t.Buffer variations) {
        $.font_set_variations(font, variations.address(), variations.remaining());
    }

    // --- [ hb_font_set_variation ] ---

    /** {@code void hb_font_set_variation(hb_font_t * font, hb_tag_t tag, float value)} */
    public static void hb_font_set_variation(@NativeType("hb_font_t *") long font, @NativeType("hb_tag_t") int tag, float value) {
        $.font_set_variation(font, tag, value);
    }

    // --- [ hb_font_set_var_coords_design ] ---

    /** {@code void hb_font_set_var_coords_design(hb_font_t * font, float const * coords, unsigned int coords_length)} */
    public static void hb_font_set_var_coords_design(@NativeType("hb_font_t *") long font, @NativeType("float const *") FloatBuffer coords) {
        $.font_set_var_coords_design(font, memAddress(coords), coords.remaining());
    }

    // --- [ hb_font_get_var_coords_design ] ---

    /** {@code float const * hb_font_get_var_coords_design(hb_font_t * font, unsigned int * length)} */
    public static @Nullable @NativeType("float const *") FloatBuffer hb_font_get_var_coords_design(@NativeType("hb_font_t *") long font) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var length = stack.callocInt(1);
        try {
            var __result = $.font_get_var_coords_design(font, memAddress(length));
            return memFloatBufferSafe(__result, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_font_set_var_coords_normalized ] ---

    /** {@code void hb_font_set_var_coords_normalized(hb_font_t * font, int const * coords, unsigned int coords_length)} */
    public static void hb_font_set_var_coords_normalized(@NativeType("hb_font_t *") long font, @NativeType("int const *") IntBuffer coords) {
        $.font_set_var_coords_normalized(font, memAddress(coords), coords.remaining());
    }

    // --- [ hb_font_get_var_coords_normalized ] ---

    /** {@code int const * hb_font_get_var_coords_normalized(hb_font_t * font, unsigned int * length)} */
    public static @Nullable @NativeType("int const *") IntBuffer hb_font_get_var_coords_normalized(@NativeType("hb_font_t *") long font) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var length = stack.callocInt(1);
        try {
            var __result = $.font_get_var_coords_normalized(font, memAddress(length));
            return memIntBufferSafe(__result, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_font_set_var_named_instance ] ---

    /** {@code void hb_font_set_var_named_instance(hb_font_t * font, unsigned int instance_index)} */
    public static void hb_font_set_var_named_instance(@NativeType("hb_font_t *") long font, @NativeType("unsigned int") int instance_index) {
        $.font_set_var_named_instance(font, instance_index);
    }

    // --- [ hb_font_get_var_named_instance ] ---

    /** {@code unsigned int hb_font_get_var_named_instance(hb_font_t * font)} */
    public static @NativeType("unsigned int") int hb_font_get_var_named_instance(@NativeType("hb_font_t *") long font) {
        return $.font_get_var_named_instance(font);
    }

    // --- [ hb_ft_face_create ] ---

    /** {@code hb_face_t * hb_ft_face_create(FT_Face ft_face, hb_destroy_func_t destroy)} */
    public static @NativeType("hb_face_t *") long hb_ft_face_create(@NativeType("FT_Face") long ft_face, @Nullable hb_destroy_func_t destroy) {
        return $.ft_face_create(ft_face, memAddressSafe(destroy));
    }

    // --- [ hb_ft_face_create_cached ] ---

    /** {@code hb_face_t * hb_ft_face_create_cached(FT_Face ft_face)} */
    public static @NativeType("hb_face_t *") long hb_ft_face_create_cached(@NativeType("FT_Face") long ft_face) {
        return $.ft_face_create_cached(ft_face);
    }

    // --- [ hb_ft_face_create_referenced ] ---

    /** {@code hb_face_t * hb_ft_face_create_referenced(FT_Face ft_face)} */
    public static @NativeType("hb_face_t *") long hb_ft_face_create_referenced(@NativeType("FT_Face") long ft_face) {
        return $.ft_face_create_referenced(ft_face);
    }

    // --- [ hb_ft_face_create_from_file_or_fail ] ---

    /** {@code hb_face_t * hb_ft_face_create_from_file_or_fail(char const * file_name, unsigned int index)} */
    public static @NativeType("hb_face_t *") long hb_ft_face_create_from_file_or_fail(@NativeType("char const *") ByteBuffer file_name, @NativeType("unsigned int") int index) {
        if (CHECKS) {
            checkNT1(file_name);
        }
        return $.ft_face_create_from_file_or_fail(memAddress(file_name), index);
    }

    /** {@code hb_face_t * hb_ft_face_create_from_file_or_fail(char const * file_name, unsigned int index)} */
    public static @NativeType("hb_face_t *") long hb_ft_face_create_from_file_or_fail(@NativeType("char const *") CharSequence file_name, @NativeType("unsigned int") int index) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file_name, true);
            var file_nameEncoded = stack.getPointerAddress();
            return $.ft_face_create_from_file_or_fail(file_nameEncoded, index);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_ft_face_create_from_blob_or_fail ] ---

    /** {@code hb_face_t * hb_ft_face_create_from_blob_or_fail(hb_blob_t * blob, unsigned int index)} */
    public static @NativeType("hb_face_t *") long hb_ft_face_create_from_blob_or_fail(@NativeType("hb_blob_t *") long blob, @NativeType("unsigned int") int index) {
        return $.ft_face_create_from_blob_or_fail(blob, index);
    }

    // --- [ hb_ft_font_create ] ---

    /** {@code hb_font_t * hb_ft_font_create(FT_Face ft_face, hb_destroy_func_t destroy)} */
    public static @NativeType("hb_font_t *") long hb_ft_font_create(@NativeType("FT_Face") long ft_face, @Nullable hb_destroy_func_t destroy) {
        return $.ft_font_create(ft_face, memAddressSafe(destroy));
    }

    // --- [ hb_ft_font_create_referenced ] ---

    /** {@code hb_font_t * hb_ft_font_create_referenced(FT_Face ft_face)} */
    public static @NativeType("hb_font_t *") long hb_ft_font_create_referenced(@NativeType("FT_Face") long ft_face) {
        return $.ft_font_create_referenced(ft_face);
    }

    // --- [ hb_ft_font_get_ft_face ] ---

    /** {@code FT_Face hb_ft_font_get_ft_face(hb_font_t * font)} */
    public static @NativeType("FT_Face") long hb_ft_font_get_ft_face(@NativeType("hb_font_t *") long font) {
        return $.ft_font_get_ft_face(font);
    }

    // --- [ hb_ft_font_lock_face ] ---

    /** {@code FT_Face hb_ft_font_lock_face(hb_font_t * font)} */
    public static @NativeType("FT_Face") long hb_ft_font_lock_face(@NativeType("hb_font_t *") long font) {
        return $.ft_font_lock_face(font);
    }

    // --- [ hb_ft_font_unlock_face ] ---

    /** {@code void hb_ft_font_unlock_face(hb_font_t * font)} */
    public static void hb_ft_font_unlock_face(@NativeType("hb_font_t *") long font) {
        $.ft_font_unlock_face(font);
    }

    // --- [ hb_ft_font_set_load_flags ] ---

    /** {@code void hb_ft_font_set_load_flags(hb_font_t * font, int load_flags)} */
    public static void hb_ft_font_set_load_flags(@NativeType("hb_font_t *") long font, int load_flags) {
        $.ft_font_set_load_flags(font, load_flags);
    }

    // --- [ hb_ft_font_get_load_flags ] ---

    /** {@code int hb_ft_font_get_load_flags(hb_font_t * font)} */
    public static int hb_ft_font_get_load_flags(@NativeType("hb_font_t *") long font) {
        return $.ft_font_get_load_flags(font);
    }

    // --- [ hb_ft_font_changed ] ---

    /** {@code void hb_ft_font_changed(hb_font_t * font)} */
    public static void hb_ft_font_changed(@NativeType("hb_font_t *") long font) {
        $.ft_font_changed(font);
    }

    // --- [ hb_ft_hb_font_changed ] ---

    /** {@code hb_bool_t hb_ft_hb_font_changed(hb_font_t * font)} */
    public static @NativeType("hb_bool_t") boolean hb_ft_hb_font_changed(@NativeType("hb_font_t *") long font) {
        return $.ft_hb_font_changed(font);
    }

    // --- [ hb_ft_font_set_funcs ] ---

    /** {@code void hb_ft_font_set_funcs(hb_font_t * font)} */
    public static void hb_ft_font_set_funcs(@NativeType("hb_font_t *") long font) {
        $.ft_font_set_funcs(font);
    }

    // --- [ hb_map_create ] ---

    /** {@code hb_map_t * hb_map_create(void)} */
    public static @NativeType("hb_map_t *") long hb_map_create() {
        return $.map_create();
    }

    // --- [ hb_map_get_empty ] ---

    /** {@code hb_map_t * hb_map_get_empty(void)} */
    public static @NativeType("hb_map_t *") long hb_map_get_empty() {
        return $.map_get_empty();
    }

    // --- [ hb_map_reference ] ---

    /** {@code hb_map_t * hb_map_reference(hb_map_t * map)} */
    public static @NativeType("hb_map_t *") long hb_map_reference(@NativeType("hb_map_t *") long map) {
        return $.map_reference(map);
    }

    // --- [ hb_map_destroy ] ---

    /** {@code void hb_map_destroy(hb_map_t * map)} */
    public static void hb_map_destroy(@NativeType("hb_map_t *") long map) {
        $.map_destroy(map);
    }

    // --- [ hb_map_set_user_data ] ---

    /** {@code hb_bool_t hb_map_set_user_data(hb_map_t * map, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_map_set_user_data(@NativeType("hb_map_t *") long map, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.map_set_user_data(map, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_map_get_user_data ] ---

    /** {@code void * hb_map_get_user_data(hb_map_t const * map, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_map_get_user_data(@NativeType("hb_map_t const *") long map, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.map_get_user_data(map, key.address());
    }

    // --- [ hb_map_allocation_successful ] ---

    /** {@code hb_bool_t hb_map_allocation_successful(hb_map_t const * map)} */
    public static @NativeType("hb_bool_t") boolean hb_map_allocation_successful(@NativeType("hb_map_t const *") long map) {
        return $.map_allocation_successful(map);
    }

    // --- [ hb_map_copy ] ---

    /** {@code hb_map_t * hb_map_copy(hb_map_t const * map)} */
    public static @NativeType("hb_map_t *") long hb_map_copy(@NativeType("hb_map_t const *") long map) {
        return $.map_copy(map);
    }

    // --- [ hb_map_clear ] ---

    /** {@code void hb_map_clear(hb_map_t * map)} */
    public static void hb_map_clear(@NativeType("hb_map_t *") long map) {
        $.map_clear(map);
    }

    // --- [ hb_map_is_empty ] ---

    /** {@code hb_bool_t hb_map_is_empty(hb_map_t const * map)} */
    public static @NativeType("hb_bool_t") boolean hb_map_is_empty(@NativeType("hb_map_t const *") long map) {
        return $.map_is_empty(map);
    }

    // --- [ hb_map_get_population ] ---

    /** {@code unsigned int hb_map_get_population(hb_map_t const * map)} */
    public static @NativeType("unsigned int") int hb_map_get_population(@NativeType("hb_map_t const *") long map) {
        return $.map_get_population(map);
    }

    // --- [ hb_map_is_equal ] ---

    /** {@code hb_bool_t hb_map_is_equal(hb_map_t const * map, hb_map_t const * other)} */
    public static @NativeType("hb_bool_t") boolean hb_map_is_equal(@NativeType("hb_map_t const *") long map, @NativeType("hb_map_t const *") long other) {
        return $.map_is_equal(map, other);
    }

    // --- [ hb_map_hash ] ---

    /** {@code unsigned int hb_map_hash(hb_map_t const * map)} */
    public static @NativeType("unsigned int") int hb_map_hash(@NativeType("hb_map_t const *") long map) {
        return $.map_hash(map);
    }

    // --- [ hb_map_set ] ---

    /** {@code void hb_map_set(hb_map_t * map, hb_codepoint_t key, hb_codepoint_t value)} */
    public static void hb_map_set(@NativeType("hb_map_t *") long map, @NativeType("hb_codepoint_t") int key, @NativeType("hb_codepoint_t") int value) {
        $.map_set(map, key, value);
    }

    // --- [ hb_map_get ] ---

    /** {@code hb_codepoint_t hb_map_get(hb_map_t const * map, hb_codepoint_t key)} */
    public static @NativeType("hb_codepoint_t") int hb_map_get(@NativeType("hb_map_t const *") long map, @NativeType("hb_codepoint_t") int key) {
        return $.map_get(map, key);
    }

    // --- [ hb_map_del ] ---

    /** {@code void hb_map_del(hb_map_t * map, hb_codepoint_t key)} */
    public static void hb_map_del(@NativeType("hb_map_t *") long map, @NativeType("hb_codepoint_t") int key) {
        $.map_del(map, key);
    }

    // --- [ hb_map_has ] ---

    /** {@code hb_bool_t hb_map_has(hb_map_t const * map, hb_codepoint_t key)} */
    public static @NativeType("hb_bool_t") boolean hb_map_has(@NativeType("hb_map_t const *") long map, @NativeType("hb_codepoint_t") int key) {
        return $.map_has(map, key);
    }

    // --- [ hb_map_update ] ---

    /** {@code void hb_map_update(hb_map_t * map, hb_map_t const * other)} */
    public static void hb_map_update(@NativeType("hb_map_t *") long map, @NativeType("hb_map_t const *") long other) {
        $.map_update(map, other);
    }

    // --- [ hb_map_next ] ---

    /** {@code hb_bool_t hb_map_next(hb_map_t const * map, int * idx, hb_codepoint_t * key, hb_codepoint_t * value)} */
    public static @NativeType("hb_bool_t") boolean hb_map_next(@NativeType("hb_map_t const *") long map, @NativeType("int *") IntBuffer idx, @NativeType("hb_codepoint_t *") IntBuffer key, @NativeType("hb_codepoint_t *") IntBuffer value) {
        if (CHECKS) {
            check(idx, 1);
            check(key, 1);
            check(value, 1);
        }
        return $.map_next(map, memAddress(idx), memAddress(key), memAddress(value));
    }

    // --- [ hb_map_keys ] ---

    /** {@code void hb_map_keys(hb_map_t const * map, hb_set_t * keys)} */
    public static void hb_map_keys(@NativeType("hb_map_t const *") long map, @NativeType("hb_set_t *") long keys) {
        $.map_keys(map, keys);
    }

    // --- [ hb_map_values ] ---

    /** {@code void hb_map_values(hb_map_t const * map, hb_set_t * values)} */
    public static void hb_map_values(@NativeType("hb_map_t const *") long map, @NativeType("hb_set_t *") long values) {
        $.map_values(map, values);
    }

    // --- [ hb_paint_funcs_set_set_budget_func ] ---

    /** {@code void hb_paint_funcs_set_set_budget_func(hb_paint_funcs_t * funcs, hb_paint_set_budget_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_set_budget_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_set_budget_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_set_budget_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_get_budget_func ] ---

    /** {@code void hb_paint_funcs_set_get_budget_func(hb_paint_funcs_t * funcs, hb_paint_get_budget_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_get_budget_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_get_budget_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_get_budget_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_get_budget_remaining_func ] ---

    /** {@code void hb_paint_funcs_set_get_budget_remaining_func(hb_paint_funcs_t * funcs, hb_paint_get_budget_remaining_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_get_budget_remaining_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_get_budget_remaining_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_get_budget_remaining_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_create ] ---

    /** {@code hb_paint_funcs_t * hb_paint_funcs_create(void)} */
    public static @NativeType("hb_paint_funcs_t *") long hb_paint_funcs_create() {
        return $.paint_funcs_create();
    }

    // --- [ hb_paint_funcs_get_empty ] ---

    /** {@code hb_paint_funcs_t * hb_paint_funcs_get_empty(void)} */
    public static @NativeType("hb_paint_funcs_t *") long hb_paint_funcs_get_empty() {
        return $.paint_funcs_get_empty();
    }

    // --- [ hb_paint_funcs_reference ] ---

    /** {@code hb_paint_funcs_t * hb_paint_funcs_reference(hb_paint_funcs_t * funcs)} */
    public static @NativeType("hb_paint_funcs_t *") long hb_paint_funcs_reference(@NativeType("hb_paint_funcs_t *") long funcs) {
        return $.paint_funcs_reference(funcs);
    }

    // --- [ hb_paint_funcs_destroy ] ---

    /** {@code void hb_paint_funcs_destroy(hb_paint_funcs_t * funcs)} */
    public static void hb_paint_funcs_destroy(@NativeType("hb_paint_funcs_t *") long funcs) {
        $.paint_funcs_destroy(funcs);
    }

    // --- [ hb_paint_funcs_set_user_data ] ---

    /** {@code hb_bool_t hb_paint_funcs_set_user_data(hb_paint_funcs_t * funcs, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_paint_funcs_set_user_data(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.paint_funcs_set_user_data(funcs, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_paint_funcs_get_user_data ] ---

    /** {@code void * hb_paint_funcs_get_user_data(hb_paint_funcs_t const * funcs, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_paint_funcs_get_user_data(@NativeType("hb_paint_funcs_t const *") long funcs, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.paint_funcs_get_user_data(funcs, key.address());
    }

    // --- [ hb_paint_funcs_make_immutable ] ---

    /** {@code void hb_paint_funcs_make_immutable(hb_paint_funcs_t * funcs)} */
    public static void hb_paint_funcs_make_immutable(@NativeType("hb_paint_funcs_t *") long funcs) {
        $.paint_funcs_make_immutable(funcs);
    }

    // --- [ hb_paint_funcs_is_immutable ] ---

    /** {@code hb_bool_t hb_paint_funcs_is_immutable(hb_paint_funcs_t * funcs)} */
    public static @NativeType("hb_bool_t") boolean hb_paint_funcs_is_immutable(@NativeType("hb_paint_funcs_t *") long funcs) {
        return $.paint_funcs_is_immutable(funcs);
    }

    // --- [ hb_paint_set_budget ] ---

    /** {@code hb_bool_t hb_paint_set_budget(hb_paint_funcs_t * funcs, void * paint_data, int64_t budget)} */
    public static @NativeType("hb_bool_t") boolean hb_paint_set_budget(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("int64_t") long budget) {
        return $.paint_set_budget(funcs, paint_data, budget);
    }

    // --- [ hb_paint_get_budget ] ---

    /** {@code int64_t hb_paint_get_budget(hb_paint_funcs_t * funcs, void * paint_data)} */
    public static @NativeType("int64_t") long hb_paint_get_budget(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data) {
        return $.paint_get_budget(funcs, paint_data);
    }

    // --- [ hb_paint_get_budget_remaining ] ---

    /** {@code int64_t hb_paint_get_budget_remaining(hb_paint_funcs_t * funcs, void * paint_data)} */
    public static @NativeType("int64_t") long hb_paint_get_budget_remaining(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data) {
        return $.paint_get_budget_remaining(funcs, paint_data);
    }

    // --- [ hb_color_line_get_color_stops ] ---

    /** {@code unsigned int hb_color_line_get_color_stops(hb_color_line_t * color_line, unsigned int start, unsigned int * count, hb_color_stop_t * color_stops)} */
    public static @NativeType("unsigned int") int hb_color_line_get_color_stops(@NativeType("hb_color_line_t *") hb_color_line_t color_line, @NativeType("unsigned int") int start, @NativeType("unsigned int *") IntBuffer count, @NativeType("hb_color_stop_t *") hb_color_stop_t color_stops) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.color_line_get_color_stops(color_line.address(), start, memAddress(count), color_stops.address());
    }

    // --- [ hb_color_line_get_extend ] ---

    /** {@code hb_paint_extend_t hb_color_line_get_extend(hb_color_line_t * color_line)} */
    public static @NativeType("hb_paint_extend_t") int hb_color_line_get_extend(@NativeType("hb_color_line_t *") hb_color_line_t color_line) {
        return $.color_line_get_extend(color_line.address());
    }

    // --- [ hb_paint_funcs_set_push_transform_func ] ---

    /** {@code void hb_paint_funcs_set_push_transform_func(hb_paint_funcs_t * funcs, hb_paint_push_transform_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_push_transform_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_push_transform_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_push_transform_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_pop_transform_func ] ---

    /** {@code void hb_paint_funcs_set_pop_transform_func(hb_paint_funcs_t * funcs, hb_paint_pop_transform_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_pop_transform_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_pop_transform_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_pop_transform_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_color_glyph_func ] ---

    /** {@code void hb_paint_funcs_set_color_glyph_func(hb_paint_funcs_t * funcs, hb_paint_color_glyph_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_color_glyph_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_color_glyph_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_color_glyph_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_fill_glyph_func ] ---

    /** {@code void hb_paint_funcs_set_fill_glyph_func(hb_paint_funcs_t * funcs, hb_paint_fill_glyph_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_fill_glyph_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_fill_glyph_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_fill_glyph_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_push_clip_glyph_func ] ---

    /** {@code void hb_paint_funcs_set_push_clip_glyph_func(hb_paint_funcs_t * funcs, hb_paint_push_clip_glyph_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_push_clip_glyph_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_push_clip_glyph_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_push_clip_glyph_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_push_clip_rectangle_func ] ---

    /** {@code void hb_paint_funcs_set_push_clip_rectangle_func(hb_paint_funcs_t * funcs, hb_paint_push_clip_rectangle_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_push_clip_rectangle_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_push_clip_rectangle_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_push_clip_rectangle_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_push_clip_path_start_func ] ---

    /** {@code void hb_paint_funcs_set_push_clip_path_start_func(hb_paint_funcs_t * funcs, hb_paint_push_clip_path_start_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_push_clip_path_start_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_push_clip_path_start_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_push_clip_path_start_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_push_clip_path_end_func ] ---

    /** {@code void hb_paint_funcs_set_push_clip_path_end_func(hb_paint_funcs_t * funcs, hb_paint_push_clip_path_end_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_push_clip_path_end_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_push_clip_path_end_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_push_clip_path_end_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_pop_clip_func ] ---

    /** {@code void hb_paint_funcs_set_pop_clip_func(hb_paint_funcs_t * funcs, hb_paint_pop_clip_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_pop_clip_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_pop_clip_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_pop_clip_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_color_func ] ---

    /** {@code void hb_paint_funcs_set_color_func(hb_paint_funcs_t * funcs, hb_paint_color_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_color_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_color_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_color_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_image_func ] ---

    /** {@code void hb_paint_funcs_set_image_func(hb_paint_funcs_t * funcs, hb_paint_image_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_image_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_image_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_image_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_linear_gradient_func ] ---

    /** {@code void hb_paint_funcs_set_linear_gradient_func(hb_paint_funcs_t * funcs, hb_paint_linear_gradient_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_linear_gradient_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_linear_gradient_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_linear_gradient_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_radial_gradient_func ] ---

    /** {@code void hb_paint_funcs_set_radial_gradient_func(hb_paint_funcs_t * funcs, hb_paint_radial_gradient_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_radial_gradient_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_radial_gradient_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_radial_gradient_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_sweep_gradient_func ] ---

    /** {@code void hb_paint_funcs_set_sweep_gradient_func(hb_paint_funcs_t * funcs, hb_paint_sweep_gradient_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_sweep_gradient_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_sweep_gradient_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_sweep_gradient_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_push_group_func ] ---

    /** {@code void hb_paint_funcs_set_push_group_func(hb_paint_funcs_t * funcs, hb_paint_push_group_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_push_group_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_push_group_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_push_group_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_push_group_for_func ] ---

    /** {@code void hb_paint_funcs_set_push_group_for_func(hb_paint_funcs_t * funcs, hb_paint_push_group_for_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_push_group_for_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_push_group_for_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_push_group_for_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_pop_group_func ] ---

    /** {@code void hb_paint_funcs_set_pop_group_func(hb_paint_funcs_t * funcs, hb_paint_pop_group_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_pop_group_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_pop_group_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_pop_group_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_funcs_set_custom_palette_color_func ] ---

    /** {@code void hb_paint_funcs_set_custom_palette_color_func(hb_paint_funcs_t * funcs, hb_paint_custom_palette_color_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_paint_funcs_set_custom_palette_color_func(@NativeType("hb_paint_funcs_t *") long funcs, hb_paint_custom_palette_color_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.paint_funcs_set_custom_palette_color_func(funcs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_paint_push_transform ] ---

    /** {@code void hb_paint_push_transform(hb_paint_funcs_t * funcs, void * paint_data, float xx, float yx, float xy, float yy, float dx, float dy)} */
    public static void hb_paint_push_transform(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, float xx, float yx, float xy, float yy, float dx, float dy) {
        $.paint_push_transform(funcs, paint_data, xx, yx, xy, yy, dx, dy);
    }

    // --- [ hb_paint_push_font_transform ] ---

    /** {@code void hb_paint_push_font_transform(hb_paint_funcs_t * funcs, void * paint_data, hb_font_t const * font)} */
    public static void hb_paint_push_font_transform(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_font_t const *") long font) {
        $.paint_push_font_transform(funcs, paint_data, font);
    }

    // --- [ hb_paint_push_inverse_font_transform ] ---

    /** {@code void hb_paint_push_inverse_font_transform(hb_paint_funcs_t * funcs, void * paint_data, hb_font_t const * font)} */
    public static void hb_paint_push_inverse_font_transform(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_font_t const *") long font) {
        $.paint_push_inverse_font_transform(funcs, paint_data, font);
    }

    // --- [ hb_paint_pop_transform ] ---

    /** {@code void hb_paint_pop_transform(hb_paint_funcs_t * funcs, void * paint_data)} */
    public static void hb_paint_pop_transform(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data) {
        $.paint_pop_transform(funcs, paint_data);
    }

    // --- [ hb_paint_color_glyph ] ---

    /** {@code hb_bool_t hb_paint_color_glyph(hb_paint_funcs_t * funcs, void * paint_data, hb_codepoint_t glyph, hb_font_t * font)} */
    public static @NativeType("hb_bool_t") boolean hb_paint_color_glyph(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_font_t *") long font) {
        return $.paint_color_glyph(funcs, paint_data, glyph, font);
    }

    // --- [ hb_paint_fill_glyph ] ---

    /** {@code void hb_paint_fill_glyph(hb_paint_funcs_t * funcs, void * paint_data, hb_codepoint_t glyph, hb_font_t * font, hb_bool_t is_foreground, hb_color_t color)} */
    public static void hb_paint_fill_glyph(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_font_t *") long font, @NativeType("hb_bool_t") boolean is_foreground, @NativeType("hb_color_t") int color) {
        $.paint_fill_glyph(funcs, paint_data, glyph, font, is_foreground, color);
    }

    // --- [ hb_paint_push_clip_glyph ] ---

    /** {@code void hb_paint_push_clip_glyph(hb_paint_funcs_t * funcs, void * paint_data, hb_codepoint_t glyph, hb_font_t * font)} */
    public static void hb_paint_push_clip_glyph(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_font_t *") long font) {
        $.paint_push_clip_glyph(funcs, paint_data, glyph, font);
    }

    // --- [ hb_paint_push_clip_rectangle ] ---

    /** {@code void hb_paint_push_clip_rectangle(hb_paint_funcs_t * funcs, void * paint_data, float xmin, float ymin, float xmax, float ymax)} */
    public static void hb_paint_push_clip_rectangle(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, float xmin, float ymin, float xmax, float ymax) {
        $.paint_push_clip_rectangle(funcs, paint_data, xmin, ymin, xmax, ymax);
    }

    // --- [ hb_paint_push_clip_path_start ] ---

    /** {@code hb_draw_funcs_t * hb_paint_push_clip_path_start(hb_paint_funcs_t * funcs, void * paint_data, void ** draw_data)} */
    public static @NativeType("hb_draw_funcs_t *") long hb_paint_push_clip_path_start(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("void **") PointerBuffer draw_data) {
        if (CHECKS) {
            check(draw_data, 1);
        }
        return $.paint_push_clip_path_start(funcs, paint_data, memAddress(draw_data));
    }

    // --- [ hb_paint_push_clip_path_end ] ---

    /** {@code void hb_paint_push_clip_path_end(hb_paint_funcs_t * funcs, void * paint_data)} */
    public static void hb_paint_push_clip_path_end(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data) {
        $.paint_push_clip_path_end(funcs, paint_data);
    }

    // --- [ hb_paint_pop_clip ] ---

    /** {@code void hb_paint_pop_clip(hb_paint_funcs_t * funcs, void * paint_data)} */
    public static void hb_paint_pop_clip(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data) {
        $.paint_pop_clip(funcs, paint_data);
    }

    // --- [ hb_paint_color ] ---

    /** {@code void hb_paint_color(hb_paint_funcs_t * funcs, void * paint_data, hb_bool_t is_foreground, hb_color_t color)} */
    public static void hb_paint_color(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_bool_t") boolean is_foreground, @NativeType("hb_color_t") int color) {
        $.paint_color(funcs, paint_data, is_foreground, color);
    }

    // --- [ hb_paint_image ] ---

    /** {@code void hb_paint_image(hb_paint_funcs_t * funcs, void * paint_data, hb_blob_t * image, unsigned int width, unsigned int height, hb_tag_t format, float slant, hb_glyph_extents_t * extents)} */
    public static void hb_paint_image(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_blob_t *") long image, @NativeType("unsigned int") int width, @NativeType("unsigned int") int height, @NativeType("hb_tag_t") int format, float slant, @NativeType("hb_glyph_extents_t *") hb_glyph_extents_t extents) {
        $.paint_image(funcs, paint_data, image, width, height, format, slant, extents.address());
    }

    // --- [ hb_paint_linear_gradient ] ---

    /** {@code void hb_paint_linear_gradient(hb_paint_funcs_t * funcs, void * paint_data, hb_color_line_t * color_line, float x0, float yx0, float x1, float y1, float x2, float y2)} */
    public static void hb_paint_linear_gradient(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_color_line_t *") hb_color_line_t color_line, float x0, float yx0, float x1, float y1, float x2, float y2) {
        $.paint_linear_gradient(funcs, paint_data, color_line.address(), x0, yx0, x1, y1, x2, y2);
    }

    // --- [ hb_paint_radial_gradient ] ---

    /** {@code void hb_paint_radial_gradient(hb_paint_funcs_t * funcs, void * paint_data, hb_color_line_t * color_line, float x0, float y0, float r0, float x1, float y1, float r1)} */
    public static void hb_paint_radial_gradient(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_color_line_t *") hb_color_line_t color_line, float x0, float y0, float r0, float x1, float y1, float r1) {
        $.paint_radial_gradient(funcs, paint_data, color_line.address(), x0, y0, r0, x1, y1, r1);
    }

    // --- [ hb_paint_sweep_gradient ] ---

    /** {@code void hb_paint_sweep_gradient(hb_paint_funcs_t * funcs, void * paint_data, hb_color_line_t * color_line, float x0, float y0, float start_angle, float end_angle)} */
    public static void hb_paint_sweep_gradient(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_color_line_t *") hb_color_line_t color_line, float x0, float y0, float start_angle, float end_angle) {
        $.paint_sweep_gradient(funcs, paint_data, color_line.address(), x0, y0, start_angle, end_angle);
    }

    // --- [ hb_paint_push_group ] ---

    /** {@code void hb_paint_push_group(hb_paint_funcs_t * funcs, void * paint_data)} */
    public static void hb_paint_push_group(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data) {
        $.paint_push_group(funcs, paint_data);
    }

    // --- [ hb_paint_push_group_for ] ---

    /** {@code void hb_paint_push_group_for(hb_paint_funcs_t * funcs, void * paint_data, hb_paint_composite_mode_t mode)} */
    public static void hb_paint_push_group_for(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_paint_composite_mode_t") int mode) {
        $.paint_push_group_for(funcs, paint_data, mode);
    }

    // --- [ hb_paint_pop_group ] ---

    /** {@code void hb_paint_pop_group(hb_paint_funcs_t * funcs, void * paint_data, hb_paint_composite_mode_t mode)} */
    public static void hb_paint_pop_group(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("hb_paint_composite_mode_t") int mode) {
        $.paint_pop_group(funcs, paint_data, mode);
    }

    // --- [ hb_paint_custom_palette_color ] ---

    /** {@code hb_bool_t hb_paint_custom_palette_color(hb_paint_funcs_t * funcs, void * paint_data, unsigned int color_index, hb_color_t * color)} */
    public static @NativeType("hb_bool_t") boolean hb_paint_custom_palette_color(@NativeType("hb_paint_funcs_t *") long funcs, @NativeType("void *") long paint_data, @NativeType("unsigned int") int color_index, @NativeType("hb_color_t *") IntBuffer color) {
        if (CHECKS) {
            check(color, 1);
        }
        return $.paint_custom_palette_color(funcs, paint_data, color_index, memAddress(color));
    }

    // --- [ hb_paint_reduce_linear_anchors ] ---

    /** {@code void hb_paint_reduce_linear_anchors(float x0, float y0, float x1, float y1, float x2, float y2, float * xx0, float * yy0, float * xx1, float * yy1)} */
    public static void hb_paint_reduce_linear_anchors(float x0, float y0, float x1, float y1, float x2, float y2, @NativeType("float *") FloatBuffer xx0, @NativeType("float *") FloatBuffer yy0, @NativeType("float *") FloatBuffer xx1, @NativeType("float *") FloatBuffer yy1) {
        if (CHECKS) {
            check(xx0, 1);
            check(yy0, 1);
            check(xx1, 1);
            check(yy1, 1);
        }
        $.paint_reduce_linear_anchors(x0, y0, x1, y1, x2, y2, memAddress(xx0), memAddress(yy0), memAddress(xx1), memAddress(yy1));
    }

    // --- [ hb_paint_normalize_color_line ] ---

    /** {@code void hb_paint_normalize_color_line(hb_color_stop_t * stops, unsigned int len, float * min, float * max)} */
    public static void hb_paint_normalize_color_line(@NativeType("hb_color_stop_t *") hb_color_stop_t.Buffer stops, @NativeType("float *") FloatBuffer min, @NativeType("float *") FloatBuffer max) {
        if (CHECKS) {
            check(min, 1);
            check(max, 1);
        }
        $.paint_normalize_color_line(stops.address(), stops.remaining(), memAddress(min), memAddress(max));
    }

    // --- [ hb_paint_sweep_gradient_tiles ] ---

    /** {@code void hb_paint_sweep_gradient_tiles(hb_color_stop_t * stops, unsigned int n_stops, hb_paint_extend_t extend, float start_angle, float end_angle, hb_paint_sweep_gradient_tile_func_t emit_patch, void * user_data)} */
    public static void hb_paint_sweep_gradient_tiles(@NativeType("hb_color_stop_t *") hb_color_stop_t.Buffer stops, @NativeType("hb_paint_extend_t") int extend, float start_angle, float end_angle, hb_paint_sweep_gradient_tile_func_t emit_patch, @NativeType("void *") long user_data) {
        $.paint_sweep_gradient_tiles(stops.address(), stops.remaining(), extend, start_angle, end_angle, emit_patch.address(), user_data);
    }

    // --- [ hb_set_create ] ---

    /** {@code hb_set_t * hb_set_create(void)} */
    public static @NativeType("hb_set_t *") long hb_set_create() {
        return $.set_create();
    }

    // --- [ hb_set_get_empty ] ---

    /** {@code hb_set_t * hb_set_get_empty(void)} */
    public static @NativeType("hb_set_t *") long hb_set_get_empty() {
        return $.set_get_empty();
    }

    // --- [ hb_set_reference ] ---

    /** {@code hb_set_t * hb_set_reference(hb_set_t * set)} */
    public static @NativeType("hb_set_t *") long hb_set_reference(@NativeType("hb_set_t *") long set) {
        return $.set_reference(set);
    }

    // --- [ hb_set_destroy ] ---

    /** {@code void hb_set_destroy(hb_set_t * set)} */
    public static void hb_set_destroy(@NativeType("hb_set_t *") long set) {
        $.set_destroy(set);
    }

    // --- [ hb_set_set_user_data ] ---

    /** {@code hb_bool_t hb_set_set_user_data(hb_set_t * set, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_set_set_user_data(@NativeType("hb_set_t *") long set, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.set_set_user_data(set, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_set_get_user_data ] ---

    /** {@code void * hb_set_get_user_data(hb_set_t const * set, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_set_get_user_data(@NativeType("hb_set_t const *") long set, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.set_get_user_data(set, key.address());
    }

    // --- [ hb_set_allocation_successful ] ---

    /** {@code hb_bool_t hb_set_allocation_successful(hb_set_t const * set)} */
    public static @NativeType("hb_bool_t") boolean hb_set_allocation_successful(@NativeType("hb_set_t const *") long set) {
        return $.set_allocation_successful(set);
    }

    // --- [ hb_set_copy ] ---

    /** {@code hb_set_t * hb_set_copy(hb_set_t const * set)} */
    public static @NativeType("hb_set_t *") long hb_set_copy(@NativeType("hb_set_t const *") long set) {
        return $.set_copy(set);
    }

    // --- [ hb_set_clear ] ---

    /** {@code void hb_set_clear(hb_set_t * set)} */
    public static void hb_set_clear(@NativeType("hb_set_t *") long set) {
        $.set_clear(set);
    }

    // --- [ hb_set_is_empty ] ---

    /** {@code hb_bool_t hb_set_is_empty(hb_set_t const * set)} */
    public static @NativeType("hb_bool_t") boolean hb_set_is_empty(@NativeType("hb_set_t const *") long set) {
        return $.set_is_empty(set);
    }

    // --- [ hb_set_invert ] ---

    /** {@code void hb_set_invert(hb_set_t * set)} */
    public static void hb_set_invert(@NativeType("hb_set_t *") long set) {
        $.set_invert(set);
    }

    // --- [ hb_set_is_inverted ] ---

    /** {@code hb_bool_t hb_set_is_inverted(hb_set_t const * set)} */
    public static @NativeType("hb_bool_t") boolean hb_set_is_inverted(@NativeType("hb_set_t const *") long set) {
        return $.set_is_inverted(set);
    }

    // --- [ hb_set_has ] ---

    /** {@code hb_bool_t hb_set_has(hb_set_t const * set, hb_codepoint_t codepoint)} */
    public static @NativeType("hb_bool_t") boolean hb_set_has(@NativeType("hb_set_t const *") long set, @NativeType("hb_codepoint_t") int codepoint) {
        return $.set_has(set, codepoint);
    }

    // --- [ hb_set_add ] ---

    /** {@code void hb_set_add(hb_set_t * set, hb_codepoint_t codepoint)} */
    public static void hb_set_add(@NativeType("hb_set_t *") long set, @NativeType("hb_codepoint_t") int codepoint) {
        $.set_add(set, codepoint);
    }

    // --- [ hb_set_add_range ] ---

    /** {@code void hb_set_add_range(hb_set_t * set, hb_codepoint_t first, hb_codepoint_t last)} */
    public static void hb_set_add_range(@NativeType("hb_set_t *") long set, @NativeType("hb_codepoint_t") int first, @NativeType("hb_codepoint_t") int last) {
        $.set_add_range(set, first, last);
    }

    // --- [ hb_set_add_sorted_array ] ---

    /** {@code void hb_set_add_sorted_array(hb_set_t * set, hb_codepoint_t const * sorted_codepoints, unsigned int num_codepoints)} */
    public static void hb_set_add_sorted_array(@NativeType("hb_set_t *") long set, @NativeType("hb_codepoint_t const *") IntBuffer sorted_codepoints) {
        $.set_add_sorted_array(set, memAddress(sorted_codepoints), sorted_codepoints.remaining());
    }

    // --- [ hb_set_del ] ---

    /** {@code void hb_set_del(hb_set_t * set, hb_codepoint_t codepoint)} */
    public static void hb_set_del(@NativeType("hb_set_t *") long set, @NativeType("hb_codepoint_t") int codepoint) {
        $.set_del(set, codepoint);
    }

    // --- [ hb_set_del_range ] ---

    /** {@code void hb_set_del_range(hb_set_t * set, hb_codepoint_t first, hb_codepoint_t last)} */
    public static void hb_set_del_range(@NativeType("hb_set_t *") long set, @NativeType("hb_codepoint_t") int first, @NativeType("hb_codepoint_t") int last) {
        $.set_del_range(set, first, last);
    }

    // --- [ hb_set_is_equal ] ---

    /** {@code hb_bool_t hb_set_is_equal(hb_set_t const * set, hb_set_t const * other)} */
    public static @NativeType("hb_bool_t") boolean hb_set_is_equal(@NativeType("hb_set_t const *") long set, @NativeType("hb_set_t const *") long other) {
        return $.set_is_equal(set, other);
    }

    // --- [ hb_set_intersects ] ---

    /** {@code hb_bool_t hb_set_intersects(hb_set_t const * set, hb_set_t const * other)} */
    public static @NativeType("hb_bool_t") boolean hb_set_intersects(@NativeType("hb_set_t const *") long set, @NativeType("hb_set_t const *") long other) {
        return $.set_intersects(set, other);
    }

    // --- [ hb_set_hash ] ---

    /** {@code unsigned int hb_set_hash(hb_set_t const * set)} */
    public static @NativeType("unsigned int") int hb_set_hash(@NativeType("hb_set_t const *") long set) {
        return $.set_hash(set);
    }

    // --- [ hb_set_is_subset ] ---

    /** {@code hb_bool_t hb_set_is_subset(hb_set_t const * set, hb_set_t const * larger_set)} */
    public static @NativeType("hb_bool_t") boolean hb_set_is_subset(@NativeType("hb_set_t const *") long set, @NativeType("hb_set_t const *") long larger_set) {
        return $.set_is_subset(set, larger_set);
    }

    // --- [ hb_set_set ] ---

    /** {@code void hb_set_set(hb_set_t * set, hb_set_t const * other)} */
    public static void hb_set_set(@NativeType("hb_set_t *") long set, @NativeType("hb_set_t const *") long other) {
        $.set_set(set, other);
    }

    // --- [ hb_set_union ] ---

    /** {@code void hb_set_union(hb_set_t * set, hb_set_t const * other)} */
    public static void hb_set_union(@NativeType("hb_set_t *") long set, @NativeType("hb_set_t const *") long other) {
        $.set_union(set, other);
    }

    // --- [ hb_set_intersect ] ---

    /** {@code void hb_set_intersect(hb_set_t * set, hb_set_t const * other)} */
    public static void hb_set_intersect(@NativeType("hb_set_t *") long set, @NativeType("hb_set_t const *") long other) {
        $.set_intersect(set, other);
    }

    // --- [ hb_set_subtract ] ---

    /** {@code void hb_set_subtract(hb_set_t * set, hb_set_t const * other)} */
    public static void hb_set_subtract(@NativeType("hb_set_t *") long set, @NativeType("hb_set_t const *") long other) {
        $.set_subtract(set, other);
    }

    // --- [ hb_set_symmetric_difference ] ---

    /** {@code void hb_set_symmetric_difference(hb_set_t * set, hb_set_t const * other)} */
    public static void hb_set_symmetric_difference(@NativeType("hb_set_t *") long set, @NativeType("hb_set_t const *") long other) {
        $.set_symmetric_difference(set, other);
    }

    // --- [ hb_set_get_population ] ---

    /** {@code unsigned int hb_set_get_population(hb_set_t const * set)} */
    public static @NativeType("unsigned int") int hb_set_get_population(@NativeType("hb_set_t const *") long set) {
        return $.set_get_population(set);
    }

    // --- [ hb_set_get_min ] ---

    /** {@code hb_codepoint_t hb_set_get_min(hb_set_t const * set)} */
    public static @NativeType("hb_codepoint_t") int hb_set_get_min(@NativeType("hb_set_t const *") long set) {
        return $.set_get_min(set);
    }

    // --- [ hb_set_get_max ] ---

    /** {@code hb_codepoint_t hb_set_get_max(hb_set_t const * set)} */
    public static @NativeType("hb_codepoint_t") int hb_set_get_max(@NativeType("hb_set_t const *") long set) {
        return $.set_get_max(set);
    }

    // --- [ hb_set_next ] ---

    /** {@code hb_bool_t hb_set_next(hb_set_t const * set, hb_codepoint_t * codepoint)} */
    public static @NativeType("hb_bool_t") boolean hb_set_next(@NativeType("hb_set_t const *") long set, @NativeType("hb_codepoint_t *") IntBuffer codepoint) {
        if (CHECKS) {
            check(codepoint, 1);
        }
        return $.set_next(set, memAddress(codepoint));
    }

    // --- [ hb_set_previous ] ---

    /** {@code hb_bool_t hb_set_previous(hb_set_t const * set, hb_codepoint_t * codepoint)} */
    public static @NativeType("hb_bool_t") boolean hb_set_previous(@NativeType("hb_set_t const *") long set, @NativeType("hb_codepoint_t *") IntBuffer codepoint) {
        if (CHECKS) {
            check(codepoint, 1);
        }
        return $.set_previous(set, memAddress(codepoint));
    }

    // --- [ hb_set_next_range ] ---

    /** {@code hb_bool_t hb_set_next_range(hb_set_t const * set, hb_codepoint_t * first, hb_codepoint_t * last)} */
    public static @NativeType("hb_bool_t") boolean hb_set_next_range(@NativeType("hb_set_t const *") long set, @NativeType("hb_codepoint_t *") IntBuffer first, @NativeType("hb_codepoint_t *") IntBuffer last) {
        if (CHECKS) {
            check(first, 1);
            check(last, 1);
        }
        return $.set_next_range(set, memAddress(first), memAddress(last));
    }

    // --- [ hb_set_previous_range ] ---

    /** {@code hb_bool_t hb_set_previous_range(hb_set_t const * set, hb_codepoint_t * first, hb_codepoint_t * last)} */
    public static @NativeType("hb_bool_t") boolean hb_set_previous_range(@NativeType("hb_set_t const *") long set, @NativeType("hb_codepoint_t *") IntBuffer first, @NativeType("hb_codepoint_t *") IntBuffer last) {
        if (CHECKS) {
            check(first, 1);
            check(last, 1);
        }
        return $.set_previous_range(set, memAddress(first), memAddress(last));
    }

    // --- [ hb_set_next_many ] ---

    /** {@code unsigned int hb_set_next_many(hb_set_t const * set, hb_codepoint_t codepoint, hb_codepoint_t * out, unsigned int size)} */
    public static @NativeType("unsigned int") int hb_set_next_many(@NativeType("hb_set_t const *") long set, @NativeType("hb_codepoint_t") int codepoint, @NativeType("hb_codepoint_t *") IntBuffer out) {
        return $.set_next_many(set, codepoint, memAddress(out), out.remaining());
    }

    // --- [ hb_shape ] ---

    /** {@code void hb_shape(hb_font_t * font, hb_buffer_t * buffer, hb_feature_t const * features, unsigned int num_features)} */
    public static void hb_shape(@NativeType("hb_font_t *") long font, @NativeType("hb_buffer_t *") long buffer, @NativeType("hb_feature_t const *") hb_feature_t.@Nullable Buffer features) {
        $.shape(font, buffer, memAddressSafe(features), remainingSafe(features));
    }

    // --- [ hb_shape_full ] ---

    /** {@code hb_bool_t hb_shape_full(hb_font_t * font, hb_buffer_t * buffer, hb_feature_t const * features, unsigned int num_features, char const * const * shaper_list)} */
    public static @NativeType("hb_bool_t") boolean hb_shape_full(@NativeType("hb_font_t *") long font, @NativeType("hb_buffer_t *") long buffer, @NativeType("hb_feature_t const *") hb_feature_t.@Nullable Buffer features, @Nullable @NativeType("char const * const *") PointerBuffer shaper_list) {
        if (CHECKS) {
            checkNTSafe(shaper_list);
        }
        return $.shape_full(font, buffer, memAddressSafe(features), remainingSafe(features), memAddressSafe(shaper_list));
    }

    // --- [ hb_shape_justify ] ---

    /** {@code hb_bool_t hb_shape_justify(hb_font_t * font, hb_buffer_t * buffer, hb_feature_t const * features, unsigned int num_features, char const * const * shaper_list, float min_target_advance, float max_target_advance, float * advance, hb_tag_t * var_tag, float * var_value)} */
    public static @NativeType("hb_bool_t") boolean hb_shape_justify(@NativeType("hb_font_t *") long font, @NativeType("hb_buffer_t *") long buffer, @NativeType("hb_feature_t const *") hb_feature_t.@Nullable Buffer features, @Nullable @NativeType("char const * const *") PointerBuffer shaper_list, float min_target_advance, float max_target_advance, @NativeType("float *") FloatBuffer advance, @NativeType("hb_tag_t *") IntBuffer var_tag, @NativeType("float *") FloatBuffer var_value) {
        if (CHECKS) {
            checkNTSafe(shaper_list);
            check(advance, 1);
            check(var_tag, 1);
            check(var_value, 1);
        }
        return $.shape_justify(font, buffer, memAddressSafe(features), remainingSafe(features), memAddressSafe(shaper_list), min_target_advance, max_target_advance, memAddress(advance), memAddress(var_tag), memAddress(var_value));
    }

    // --- [ hb_shape_list_shapers ] ---

    /** {@code char const ** hb_shape_list_shapers(void)} */
    public static @Nullable @NativeType("char const **") PointerBuffer hb_shape_list_shapers() {
        var __result = $.shape_list_shapers();
        return memPointerBufferSafe(__result, shape_list_shapers_COUNT);
    }

    /** {@code char const ** hb_shape_list_shapers(void)} */
    public static @Nullable @NativeType("char const **") PointerBuffer hb_shape_list_shapers(long length) {
        var __result = $.shape_list_shapers();
        return memPointerBufferSafe(__result, (int)length);
    }

    // --- [ hb_shape_plan_create ] ---

    /** {@code hb_shape_plan_t * hb_shape_plan_create(hb_face_t * face, hb_segment_properties_t const * props, hb_feature_t const * user_features, unsigned int num_user_features, char const * const * shaper_list)} */
    public static @NativeType("hb_shape_plan_t *") long hb_shape_plan_create(@NativeType("hb_face_t *") long face, @NativeType("hb_segment_properties_t const *") hb_segment_properties_t props, @NativeType("hb_feature_t const *") hb_feature_t.@Nullable Buffer user_features, @Nullable @NativeType("char const * const *") PointerBuffer shaper_list) {
        if (CHECKS) {
            checkNTSafe(shaper_list);
        }
        return $.shape_plan_create(face, props.address(), memAddressSafe(user_features), remainingSafe(user_features), memAddressSafe(shaper_list));
    }

    // --- [ hb_shape_plan_create_cached ] ---

    /** {@code hb_shape_plan_t * hb_shape_plan_create_cached(hb_face_t * face, hb_segment_properties_t const * props, hb_feature_t const * user_features, unsigned int num_user_features, char const * const * shaper_list)} */
    public static @NativeType("hb_shape_plan_t *") long hb_shape_plan_create_cached(@NativeType("hb_face_t *") long face, @NativeType("hb_segment_properties_t const *") hb_segment_properties_t props, @NativeType("hb_feature_t const *") hb_feature_t.@Nullable Buffer user_features, @Nullable @NativeType("char const * const *") PointerBuffer shaper_list) {
        if (CHECKS) {
            checkNTSafe(shaper_list);
        }
        return $.shape_plan_create_cached(face, props.address(), memAddressSafe(user_features), remainingSafe(user_features), memAddressSafe(shaper_list));
    }

    // --- [ hb_shape_plan_create2 ] ---

    /** {@code hb_shape_plan_t * hb_shape_plan_create2(hb_face_t * face, hb_segment_properties_t const * props, hb_feature_t const * user_features, unsigned int num_user_features, int const * coords, unsigned int num_coords, char const * const * shaper_list)} */
    public static @NativeType("hb_shape_plan_t *") long hb_shape_plan_create2(@NativeType("hb_face_t *") long face, @NativeType("hb_segment_properties_t const *") hb_segment_properties_t props, @NativeType("hb_feature_t const *") hb_feature_t.@Nullable Buffer user_features, @Nullable @NativeType("int const *") IntBuffer coords, @Nullable @NativeType("char const * const *") PointerBuffer shaper_list) {
        if (CHECKS) {
            checkNTSafe(shaper_list);
        }
        return $.shape_plan_create2(face, props.address(), memAddressSafe(user_features), remainingSafe(user_features), memAddressSafe(coords), remainingSafe(coords), memAddressSafe(shaper_list));
    }

    // --- [ hb_shape_plan_create_cached2 ] ---

    /** {@code hb_shape_plan_t * hb_shape_plan_create_cached2(hb_face_t * face, hb_segment_properties_t const * props, hb_feature_t const * user_features, unsigned int num_user_features, int const * coords, unsigned int num_coords, char const * const * shaper_list)} */
    public static @NativeType("hb_shape_plan_t *") long hb_shape_plan_create_cached2(@NativeType("hb_face_t *") long face, @NativeType("hb_segment_properties_t const *") hb_segment_properties_t props, @NativeType("hb_feature_t const *") hb_feature_t.@Nullable Buffer user_features, @Nullable @NativeType("int const *") IntBuffer coords, @Nullable @NativeType("char const * const *") PointerBuffer shaper_list) {
        if (CHECKS) {
            checkNTSafe(shaper_list);
        }
        return $.shape_plan_create_cached2(face, props.address(), memAddressSafe(user_features), remainingSafe(user_features), memAddressSafe(coords), remainingSafe(coords), memAddressSafe(shaper_list));
    }

    // --- [ hb_shape_plan_get_empty ] ---

    /** {@code hb_shape_plan_t * hb_shape_plan_get_empty(void)} */
    public static @NativeType("hb_shape_plan_t *") long hb_shape_plan_get_empty() {
        return $.shape_plan_get_empty();
    }

    // --- [ hb_shape_plan_reference ] ---

    /** {@code hb_shape_plan_t * hb_shape_plan_reference(hb_shape_plan_t * shape_plan)} */
    public static @NativeType("hb_shape_plan_t *") long hb_shape_plan_reference(@NativeType("hb_shape_plan_t *") long shape_plan) {
        return $.shape_plan_reference(shape_plan);
    }

    // --- [ hb_shape_plan_destroy ] ---

    /** {@code void hb_shape_plan_destroy(hb_shape_plan_t * shape_plan)} */
    public static void hb_shape_plan_destroy(@NativeType("hb_shape_plan_t *") long shape_plan) {
        $.shape_plan_destroy(shape_plan);
    }

    // --- [ hb_shape_plan_set_user_data ] ---

    /** {@code hb_bool_t hb_shape_plan_set_user_data(hb_shape_plan_t * shape_plan, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_shape_plan_set_user_data(@NativeType("hb_shape_plan_t *") long shape_plan, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.shape_plan_set_user_data(shape_plan, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_shape_plan_get_user_data ] ---

    /** {@code void * hb_shape_plan_get_user_data(hb_shape_plan_t const * shape_plan, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_shape_plan_get_user_data(@NativeType("hb_shape_plan_t const *") long shape_plan, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.shape_plan_get_user_data(shape_plan, key.address());
    }

    // --- [ hb_shape_plan_execute ] ---

    /** {@code hb_bool_t hb_shape_plan_execute(hb_shape_plan_t * shape_plan, hb_font_t * font, hb_buffer_t * buffer, hb_feature_t const * features, unsigned int num_features)} */
    public static @NativeType("hb_bool_t") boolean hb_shape_plan_execute(@NativeType("hb_shape_plan_t *") long shape_plan, @NativeType("hb_font_t *") long font, @NativeType("hb_buffer_t *") long buffer, @NativeType("hb_feature_t const *") hb_feature_t.@Nullable Buffer features) {
        return $.shape_plan_execute(shape_plan, font, buffer, memAddressSafe(features), remainingSafe(features));
    }

    // --- [ hb_shape_plan_get_shaper ] ---

    /** {@code char const * hb_shape_plan_get_shaper(hb_shape_plan_t * shape_plan)} */
    public static @Nullable @NativeType("char const *") String hb_shape_plan_get_shaper(@NativeType("hb_shape_plan_t *") long shape_plan) {
        var __result = $.shape_plan_get_shaper(shape_plan);
        return memASCIISafe(__result);
    }

    // --- [ hb_style_get_value ] ---

    /** {@code float hb_style_get_value(hb_font_t * font, hb_style_tag_t style_tag)} */
    public static float hb_style_get_value(@NativeType("hb_font_t *") long font, @NativeType("hb_style_tag_t") int style_tag) {
        return $.style_get_value(font, style_tag);
    }

    // --- [ hb_unicode_funcs_get_default ] ---

    /** {@code hb_unicode_funcs_t * hb_unicode_funcs_get_default(void)} */
    public static @NativeType("hb_unicode_funcs_t *") long hb_unicode_funcs_get_default() {
        return $.unicode_funcs_get_default();
    }

    // --- [ hb_unicode_funcs_create ] ---

    /** {@code hb_unicode_funcs_t * hb_unicode_funcs_create(hb_unicode_funcs_t * parent)} */
    public static @NativeType("hb_unicode_funcs_t *") long hb_unicode_funcs_create(@NativeType("hb_unicode_funcs_t *") long parent) {
        return $.unicode_funcs_create(parent);
    }

    // --- [ hb_unicode_funcs_get_empty ] ---

    /** {@code hb_unicode_funcs_t * hb_unicode_funcs_get_empty(void)} */
    public static @NativeType("hb_unicode_funcs_t *") long hb_unicode_funcs_get_empty() {
        return $.unicode_funcs_get_empty();
    }

    // --- [ hb_unicode_funcs_reference ] ---

    /** {@code hb_unicode_funcs_t * hb_unicode_funcs_reference(hb_unicode_funcs_t * ufuncs)} */
    public static @NativeType("hb_unicode_funcs_t *") long hb_unicode_funcs_reference(@NativeType("hb_unicode_funcs_t *") long ufuncs) {
        return $.unicode_funcs_reference(ufuncs);
    }

    // --- [ hb_unicode_funcs_destroy ] ---

    /** {@code void hb_unicode_funcs_destroy(hb_unicode_funcs_t * ufuncs)} */
    public static void hb_unicode_funcs_destroy(@NativeType("hb_unicode_funcs_t *") long ufuncs) {
        $.unicode_funcs_destroy(ufuncs);
    }

    // --- [ hb_unicode_funcs_set_user_data ] ---

    /** {@code hb_bool_t hb_unicode_funcs_set_user_data(hb_unicode_funcs_t * ufuncs, hb_user_data_key_t * key, void * data, hb_destroy_func_t destroy, hb_bool_t replace)} */
    public static @NativeType("hb_bool_t") boolean hb_unicode_funcs_set_user_data(@NativeType("hb_unicode_funcs_t *") long ufuncs, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key, @NativeType("void *") long data, @Nullable hb_destroy_func_t destroy, @NativeType("hb_bool_t") boolean replace) {
        return $.unicode_funcs_set_user_data(ufuncs, key.address(), data, memAddressSafe(destroy), replace);
    }

    // --- [ hb_unicode_funcs_get_user_data ] ---

    /** {@code void * hb_unicode_funcs_get_user_data(hb_unicode_funcs_t const * ufuncs, hb_user_data_key_t * key)} */
    public static @NativeType("void *") long hb_unicode_funcs_get_user_data(@NativeType("hb_unicode_funcs_t const *") long ufuncs, @NativeType("hb_user_data_key_t *") hb_user_data_key_t key) {
        return $.unicode_funcs_get_user_data(ufuncs, key.address());
    }

    // --- [ hb_unicode_funcs_make_immutable ] ---

    /** {@code void hb_unicode_funcs_make_immutable(hb_unicode_funcs_t * ufuncs)} */
    public static void hb_unicode_funcs_make_immutable(@NativeType("hb_unicode_funcs_t *") long ufuncs) {
        $.unicode_funcs_make_immutable(ufuncs);
    }

    // --- [ hb_unicode_funcs_is_immutable ] ---

    /** {@code hb_bool_t hb_unicode_funcs_is_immutable(hb_unicode_funcs_t * ufuncs)} */
    public static @NativeType("hb_bool_t") boolean hb_unicode_funcs_is_immutable(@NativeType("hb_unicode_funcs_t *") long ufuncs) {
        return $.unicode_funcs_is_immutable(ufuncs);
    }

    // --- [ hb_unicode_funcs_get_parent ] ---

    /** {@code hb_unicode_funcs_t * hb_unicode_funcs_get_parent(hb_unicode_funcs_t * ufuncs)} */
    public static @NativeType("hb_unicode_funcs_t *") long hb_unicode_funcs_get_parent(@NativeType("hb_unicode_funcs_t *") long ufuncs) {
        return $.unicode_funcs_get_parent(ufuncs);
    }

    // --- [ hb_unicode_funcs_set_combining_class_func ] ---

    /** {@code void hb_unicode_funcs_set_combining_class_func(hb_unicode_funcs_t * ufuncs, hb_unicode_combining_class_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_unicode_funcs_set_combining_class_func(@NativeType("hb_unicode_funcs_t *") long ufuncs, hb_unicode_combining_class_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.unicode_funcs_set_combining_class_func(ufuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_unicode_funcs_set_general_category_func ] ---

    /** {@code void hb_unicode_funcs_set_general_category_func(hb_unicode_funcs_t * ufuncs, hb_unicode_general_category_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_unicode_funcs_set_general_category_func(@NativeType("hb_unicode_funcs_t *") long ufuncs, hb_unicode_general_category_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.unicode_funcs_set_general_category_func(ufuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_unicode_funcs_set_mirroring_func ] ---

    /** {@code void hb_unicode_funcs_set_mirroring_func(hb_unicode_funcs_t * ufuncs, hb_unicode_mirroring_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_unicode_funcs_set_mirroring_func(@NativeType("hb_unicode_funcs_t *") long ufuncs, hb_unicode_mirroring_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.unicode_funcs_set_mirroring_func(ufuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_unicode_funcs_set_script_func ] ---

    /** {@code void hb_unicode_funcs_set_script_func(hb_unicode_funcs_t * ufuncs, hb_unicode_script_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_unicode_funcs_set_script_func(@NativeType("hb_unicode_funcs_t *") long ufuncs, hb_unicode_script_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.unicode_funcs_set_script_func(ufuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_unicode_funcs_set_compose_func ] ---

    /** {@code void hb_unicode_funcs_set_compose_func(hb_unicode_funcs_t * ufuncs, hb_unicode_compose_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_unicode_funcs_set_compose_func(@NativeType("hb_unicode_funcs_t *") long ufuncs, hb_unicode_compose_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.unicode_funcs_set_compose_func(ufuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_unicode_funcs_set_decompose_func ] ---

    /** {@code void hb_unicode_funcs_set_decompose_func(hb_unicode_funcs_t * ufuncs, hb_unicode_decompose_func_t func, void * user_data, hb_destroy_func_t destroy)} */
    public static void hb_unicode_funcs_set_decompose_func(@NativeType("hb_unicode_funcs_t *") long ufuncs, hb_unicode_decompose_func_t func, @NativeType("void *") long user_data, @Nullable hb_destroy_func_t destroy) {
        $.unicode_funcs_set_decompose_func(ufuncs, func.address(), user_data, memAddressSafe(destroy));
    }

    // --- [ hb_unicode_combining_class ] ---

    /** {@code hb_unicode_combining_class_t hb_unicode_combining_class(hb_unicode_funcs_t * ufuncs, hb_codepoint_t unicode)} */
    public static @NativeType("hb_unicode_combining_class_t") int hb_unicode_combining_class(@NativeType("hb_unicode_funcs_t *") long ufuncs, @NativeType("hb_codepoint_t") int unicode) {
        return $.unicode_combining_class(ufuncs, unicode);
    }

    // --- [ hb_unicode_general_category ] ---

    /** {@code hb_unicode_general_category_t hb_unicode_general_category(hb_unicode_funcs_t * ufuncs, hb_codepoint_t unicode)} */
    public static @NativeType("hb_unicode_general_category_t") int hb_unicode_general_category(@NativeType("hb_unicode_funcs_t *") long ufuncs, @NativeType("hb_codepoint_t") int unicode) {
        return $.unicode_general_category(ufuncs, unicode);
    }

    // --- [ hb_unicode_mirroring ] ---

    /** {@code hb_codepoint_t hb_unicode_mirroring(hb_unicode_funcs_t * ufuncs, hb_codepoint_t unicode)} */
    public static @NativeType("hb_codepoint_t") int hb_unicode_mirroring(@NativeType("hb_unicode_funcs_t *") long ufuncs, @NativeType("hb_codepoint_t") int unicode) {
        return $.unicode_mirroring(ufuncs, unicode);
    }

    // --- [ hb_unicode_script ] ---

    /** {@code hb_script_t hb_unicode_script(hb_unicode_funcs_t * ufuncs, hb_codepoint_t unicode)} */
    public static @NativeType("hb_script_t") int hb_unicode_script(@NativeType("hb_unicode_funcs_t *") long ufuncs, @NativeType("hb_codepoint_t") int unicode) {
        return $.unicode_script(ufuncs, unicode);
    }

    // --- [ hb_unicode_compose ] ---

    /** {@code hb_bool_t hb_unicode_compose(hb_unicode_funcs_t * ufuncs, hb_codepoint_t a, hb_codepoint_t b, hb_codepoint_t * ab)} */
    public static @NativeType("hb_bool_t") boolean hb_unicode_compose(@NativeType("hb_unicode_funcs_t *") long ufuncs, @NativeType("hb_codepoint_t") int a, @NativeType("hb_codepoint_t") int b, @NativeType("hb_codepoint_t *") IntBuffer ab) {
        if (CHECKS) {
            check(ab, 1);
        }
        return $.unicode_compose(ufuncs, a, b, memAddress(ab));
    }

    // --- [ hb_unicode_decompose ] ---

    /** {@code hb_bool_t hb_unicode_decompose(hb_unicode_funcs_t * ufuncs, hb_codepoint_t ab, hb_codepoint_t * a, hb_codepoint_t * b)} */
    public static @NativeType("hb_bool_t") boolean hb_unicode_decompose(@NativeType("hb_unicode_funcs_t *") long ufuncs, @NativeType("hb_codepoint_t") int ab, @NativeType("hb_codepoint_t *") IntBuffer a, @NativeType("hb_codepoint_t *") IntBuffer b) {
        if (CHECKS) {
            check(a, 1);
            check(b, 1);
        }
        return $.unicode_decompose(ufuncs, ab, memAddress(a), memAddress(b));
    }

    // --- [ hb_version ] ---

    /** {@code void hb_version(unsigned int * major, unsigned int * minor, unsigned int * micro)} */
    public static void hb_version(@NativeType("unsigned int *") IntBuffer major, @NativeType("unsigned int *") IntBuffer minor, @NativeType("unsigned int *") IntBuffer micro) {
        if (CHECKS) {
            check(major, 1);
            check(minor, 1);
            check(micro, 1);
        }
        $.version(memAddress(major), memAddress(minor), memAddress(micro));
    }

    // --- [ hb_version_string ] ---

    /** {@code char const * hb_version_string(void)} */
    public static @Nullable @NativeType("char const *") String hb_version_string() {
        var __result = $.version_string();
        return memASCIISafe(__result);
    }

    // --- [ hb_version_atleast ] ---

    /** {@code hb_bool_t hb_version_atleast(unsigned int major, unsigned int minor, unsigned int micro)} */
    public static @NativeType("hb_bool_t") boolean hb_version_atleast(@NativeType("unsigned int") int major, @NativeType("unsigned int") int minor, @NativeType("unsigned int") int micro) {
        return $.version_atleast(major, minor, micro);
    }

    public static int HB_TAG(int c1, int c2, int c3, int c4) {
        return ((c1 & 0xFF) << 24) | ((c2 & 0xFF)<< 16) | ((c3 & 0xFF) << 8) | (c4 & 0xFF);
    }

    /** Tests whether a text direction is valid. */
    public static boolean HB_DIRECTION_IS_VALID(@NativeType("hb_direction_t") int dir) {
        return (dir & ~3) == 4;
    }

    /** Tests whether a text direction is horizontal. Requires that the direction be valid. */
    public static boolean HB_DIRECTION_IS_HORIZONTAL(@NativeType("hb_direction_t") int dir) {
        return (dir & ~1) == 4;
    }

    /** Tests whether a text direction is vertical. Requires that the direction be valid. */
    public static boolean HB_DIRECTION_IS_VERTICAL(@NativeType("hb_direction_t") int dir) {
        return (dir & ~1) == 6;
    }

    /** Tests whether a text direction moves forward (from left to right, or from top to bottom). Requires that the direction be valid. */
    public static boolean HB_DIRECTION_IS_FORWARD(@NativeType("hb_direction_t") int dir) {
        return (dir & ~2) == 4;
    }

    /** Tests whether a text direction moves backward (from right to left, or from bottom to top). Requires that the direction be valid. */
    public static boolean HB_DIRECTION_IS_BACKWARD(@NativeType("hb_direction_t") int dir)	{
        return (dir & ~2) == 5;
    }

    /** Reverses a text direction. Requires that the direction be valid. */
    public static @NativeType("hb_direction_t") int HB_DIRECTION_REVERSE(@NativeType("hb_direction_t") int dir)	{
        return dir ^ 1;
    }

    public static int HB_COLOR(int b, int g, int r, int a) {
        return HB_TAG(b, g, r, a);
    }

    public static @NativeType("bool") boolean HB_BUFFER_CLUSTER_LEVEL_IS_MONOTONE(@NativeType("hb_buffer_cluster_level_t") int level) {
        return ((1 << level) & ((1 << HB_BUFFER_CLUSTER_LEVEL_MONOTONE_GRAPHEMES) | (1 << HB_BUFFER_CLUSTER_LEVEL_MONOTONE_CHARACTERS))) != 0;
    }

    public static @NativeType("bool") boolean HB_BUFFER_CLUSTER_LEVEL_IS_GRAPHEMES(@NativeType("hb_buffer_cluster_level_t") int level) {
        return ((1 << level) & ((1 << HB_BUFFER_CLUSTER_LEVEL_MONOTONE_GRAPHEMES) | (1 << HB_BUFFER_CLUSTER_LEVEL_GRAPHEMES))) != 0;
    }

    public static @NativeType("bool") boolean HB_BUFFER_CLUSTER_LEVEL_IS_CHARACTERS(@NativeType("hb_buffer_cluster_level_t") int level) {
        return ((1 << level) & ((1 << HB_BUFFER_CLUSTER_LEVEL_MONOTONE_CHARACTERS) | (1 << HB_BUFFER_CLUSTER_LEVEL_CHARACTERS))) != 0;
    }

    public static @NativeType("hb_glyph_flags_t") int hb_glyph_info_get_glyph_flags(@NativeType("hb_glyph_info_t const *") hb_glyph_info_t info) {
        return info.mask() & HB_GLYPH_FLAG_DEFINED;
    }

    /** The default {@code hb_segment_properties_t} of of freshly created {@code hb_buffer_t}. */
    public static final hb_segment_properties_t HB_SEGMENT_PROPERTIES_DEFAULT = hb_segment_properties_t.create().set(
        HB_DIRECTION_INVALID,
        HB_SCRIPT_INVALID,
        HB_LANGUAGE_INVALID
    );

    private static final int buffer_serialize_list_formats_COUNT;
    static {
        long formats = $.buffer_serialize_list_formats();
        int count = 0;
        while (memGetAddress(formats) != NULL) {
            count++;
            formats += POINTER_SIZE;
        }
        buffer_serialize_list_formats_COUNT = count;
    }

    public static final hb_draw_state_t HB_DRAW_STATE_DEFAULT = hb_draw_state_t.create();

    private static final int face_list_loaders_COUNT;
    static {
        long loaders = $.face_list_loaders();
        int count = 0;
        while (memGetAddress(loaders) != NULL) {
            count++;
            loaders += POINTER_SIZE;
        }
        face_list_loaders_COUNT = count;
    }

    private static final int font_list_funcs_COUNT;
    static {
        long funcs = $.font_list_funcs();
        int count = 0;
        while (memGetAddress(funcs) != NULL) {
            count++;
            funcs += POINTER_SIZE;
        }
        font_list_funcs_COUNT = count;
    }

    private static final int shape_list_shapers_COUNT;
    static {
        long shapers = $.shape_list_shapers();
        int count = 0;
        while (memGetAddress(shapers) != NULL) {
            count++;
            shapers += POINTER_SIZE;
        }
        shape_list_shapers_COUNT = count;
    }

    public static boolean HB_VERSION_ATLEAST(int major, int minor, int micro) {
        return major*10000 + minor*100 + micro <= HB_VERSION_MAJOR*10000 + HB_VERSION_MINOR*100 + HB_VERSION_MICRO;
    }

}