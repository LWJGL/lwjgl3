/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.harfbuzz;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.util.harfbuzz.HarfBuzz.*;

public class OpenType {

    public static final Binding $ = ffmGenerate(Binding.class, HarfBuzz.LIBRARY_CONFIG);

    @FFMPrefix("hb_ot_")
    public interface Binding {
        int fetch_bits(@FFMPointer long face, @FFMUnsigned int tag);
        int fetch_number(@FFMPointer long face, @FFMUnsigned int tag);
        @FFMBooleanInt boolean color_has_palettes(@FFMPointer long face);
        int color_palette_get_count(@FFMPointer long face);
        int color_palette_get_name_id(@FFMPointer long face, @FFMUnsigned int palette_index);
        int color_palette_color_get_name_id(@FFMPointer long face, @FFMUnsigned int color_index);
        int color_palette_get_flags(@FFMPointer long face, @FFMUnsigned int palette_index);
        int color_palette_get_colors(@FFMPointer long face, @FFMUnsigned int palette_index, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long color_count, @FFMNullable @FFMPointer long colors);
        @FFMBooleanInt boolean color_has_layers(@FFMPointer long face);
        int color_glyph_get_layers(@FFMPointer long face, @FFMUnsigned int glyph, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long layer_count, @FFMNullable @FFMPointer long layers);
        @FFMBooleanInt boolean color_has_paint(@FFMPointer long face);
        @FFMBooleanInt boolean color_glyph_has_paint(@FFMPointer long face, @FFMUnsigned int glyph);
        @FFMBooleanInt boolean color_has_svg(@FFMPointer long face);
        int color_get_svg_document_count(@FFMPointer long face);
        @FFMBooleanInt boolean color_glyph_get_svg_document_index(@FFMPointer long face, @FFMUnsigned int glyph, @FFMNullable @FFMPointer long svg_document_index);
        @FFMBooleanInt boolean color_get_svg_document_glyph_range(@FFMPointer long face, @FFMUnsigned int svg_document_index, @FFMNullable @FFMPointer long start_glyph_id, @FFMNullable @FFMPointer long end_glyph_id);
        @FFMPointer long color_glyph_reference_svg(@FFMPointer long face, @FFMUnsigned int glyph);
        @FFMBooleanInt boolean color_has_png(@FFMPointer long face);
        @FFMPointer long color_glyph_reference_png(@FFMPointer long font, @FFMUnsigned int glyph);
        void font_set_funcs(@FFMPointer long font);
        void tags_from_script_and_language(@FFMUnsigned int script, @FFMPointer long language, @FFMNullable @FFMPointer long script_count, @FFMNullable @FFMPointer long script_tags, @FFMNullable @FFMPointer long language_count, @FFMNullable @FFMPointer long language_tags);
        int tag_to_script(@FFMUnsigned int tag);
        @FFMPointer long tag_to_language(@FFMUnsigned int tag);
        void tags_to_script_and_language(@FFMUnsigned int script_tag, @FFMUnsigned int language_tag, @FFMNullable @FFMPointer long script, @FFMNullable @FFMPointer long language);
        @FFMBooleanInt boolean layout_has_glyph_classes(@FFMPointer long face);
        int layout_get_glyph_class(@FFMPointer long face, @FFMUnsigned int glyph);
        void layout_get_glyphs_in_class(@FFMPointer long face, @FFMUnsigned int klass, @FFMPointer long glyphs);
        int layout_get_attach_points(@FFMPointer long face, @FFMUnsigned int glyph, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long point_count, @FFMNullable @FFMPointer long point_array);
        int layout_get_ligature_carets(@FFMPointer long font, @FFMUnsigned int direction, @FFMUnsigned int glyph, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long caret_count, @FFMNullable @FFMPointer long caret_array);
        int layout_table_get_script_tags(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long script_count, @FFMNullable @FFMPointer long script_tags);
        @FFMBooleanInt boolean layout_table_find_script(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_tag, @FFMPointer long script_index);
        @FFMBooleanInt boolean layout_table_select_script(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_count, @FFMPointer long script_tags, @FFMPointer long script_index, @FFMNullable @FFMPointer long chosen_script);
        int layout_table_get_feature_tags(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long feature_count, @FFMNullable @FFMPointer long feature_tags);
        int layout_script_get_language_tags(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_index, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long language_count, @FFMNullable @FFMPointer long language_tags);
        @FFMBooleanInt boolean layout_script_select_language(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_index, @FFMUnsigned int language_count, @FFMPointer long language_tags, @FFMNullable @FFMPointer long language_index);
        @FFMBooleanInt boolean layout_script_select_language2(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_index, @FFMUnsigned int language_count, @FFMPointer long language_tags, @FFMNullable @FFMPointer long language_index, @FFMNullable @FFMPointer long chosen_language);
        @FFMBooleanInt boolean layout_language_get_required_feature_index(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_index, @FFMUnsigned int language_index, @FFMNullable @FFMPointer long feature_index);
        @FFMBooleanInt boolean layout_language_get_required_feature(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_index, @FFMUnsigned int language_index, @FFMNullable @FFMPointer long feature_index, @FFMNullable @FFMPointer long feature_tag);
        int layout_language_get_feature_indexes(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_index, @FFMUnsigned int language_index, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long feature_count, @FFMNullable @FFMPointer long feature_indexes);
        int layout_language_get_feature_tags(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_index, @FFMUnsigned int language_index, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long feature_count, @FFMNullable @FFMPointer long feature_tags);
        @FFMBooleanInt boolean layout_language_find_feature(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_index, @FFMUnsigned int language_index, @FFMUnsigned int feature_tag, @FFMNullable @FFMPointer long feature_index);
        int layout_feature_get_lookups(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int feature_index, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long lookup_count, @FFMNullable @FFMPointer long lookup_indexes);
        int layout_table_get_lookup_count(@FFMPointer long face, @FFMUnsigned int table_tag);
        void layout_collect_features(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMNullable @FFMPointer long scripts, @FFMNullable @FFMPointer long languages, @FFMNullable @FFMPointer long features, @FFMPointer long feature_indexes);
        void layout_collect_features_map(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int script_index, @FFMUnsigned int language_index, @FFMPointer long feature_map);
        void layout_collect_lookups(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMNullable @FFMPointer long scripts, @FFMNullable @FFMPointer long languages, @FFMNullable @FFMPointer long features, @FFMPointer long lookup_indexes);
        void layout_lookup_collect_glyphs(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int lookup_index, @FFMNullable @FFMPointer long glyphs_before, @FFMNullable @FFMPointer long glyphs_input, @FFMNullable @FFMPointer long glyphs_after, @FFMNullable @FFMPointer long glyphs_output);
        @FFMBooleanInt boolean layout_table_find_feature_variations(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMPointer long coords, @FFMUnsigned int num_coords, @FFMPointer long variations_index);
        int layout_feature_with_variations_get_lookups(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int feature_index, @FFMUnsigned int variations_index, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long lookup_count, @FFMNullable @FFMPointer long lookup_indexes);
        @FFMBooleanInt boolean layout_has_substitution(@FFMPointer long face);
        int layout_lookup_get_glyph_alternates(@FFMPointer long face, @FFMUnsigned int lookup_index, @FFMUnsigned int glyph, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long alternate_count, @FFMNullable @FFMPointer long alternate_glyphs);
        @FFMBooleanInt boolean layout_lookup_collect_glyph_alternates(@FFMPointer long face, @FFMUnsigned int lookup_index, @FFMPointer long alternate_count, @FFMPointer long alternate_glyphs);
        @FFMBooleanInt boolean layout_lookup_would_substitute(@FFMPointer long face, @FFMUnsigned int lookup_index, @FFMPointer long glyphs, @FFMUnsigned int glyphs_length, @FFMBooleanInt boolean zero_context);
        void layout_lookup_substitute_closure(@FFMPointer long face, @FFMUnsigned int lookup_index, @FFMPointer long glyphs);
        void layout_lookups_substitute_closure(@FFMPointer long face, @FFMPointer long lookups, @FFMPointer long glyphs);
        @FFMBooleanInt boolean layout_has_positioning(@FFMPointer long face);
        @FFMBooleanInt boolean layout_get_size_params(@FFMPointer long face, @FFMNullable @FFMPointer long design_size, @FFMNullable @FFMPointer long subfamily_id, @FFMNullable @FFMPointer long subfamily_name_id, @FFMNullable @FFMPointer long range_start, @FFMNullable @FFMPointer long range_end);
        int layout_lookup_get_optical_bound(@FFMPointer long font, @FFMUnsigned int lookup_index, @FFMUnsigned int direction, @FFMUnsigned int glyph);
        @FFMBooleanInt boolean layout_feature_get_name_ids(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int feature_index, @FFMNullable @FFMPointer long label_id, @FFMNullable @FFMPointer long tooltip_id, @FFMNullable @FFMPointer long sample_id, @FFMNullable @FFMPointer long num_named_parameters, @FFMNullable @FFMPointer long first_param_id);
        int layout_feature_get_characters(@FFMPointer long face, @FFMUnsigned int table_tag, @FFMUnsigned int feature_index, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long char_count, @FFMNullable @FFMPointer long characters);
        @FFMBooleanInt boolean layout_get_font_extents(@FFMPointer long font, @FFMUnsigned int direction, @FFMUnsigned int script_tag, @FFMUnsigned int language_tag, @FFMPointer long extents);
        @FFMBooleanInt boolean layout_get_font_extents2(@FFMPointer long font, @FFMUnsigned int direction, @FFMUnsigned int script, @FFMPointer long language, @FFMPointer long extents);
        int layout_get_horizontal_baseline_tag_for_script(@FFMUnsigned int script);
        @FFMBooleanInt boolean layout_get_baseline(@FFMPointer long font, @FFMUnsigned int baseline_tag, @FFMUnsigned int direction, @FFMUnsigned int script_tag, @FFMUnsigned int language_tag, @FFMNullable @FFMPointer long coord);
        @FFMBooleanInt boolean layout_get_baseline2(@FFMPointer long font, @FFMUnsigned int baseline_tag, @FFMUnsigned int direction, @FFMUnsigned int script, @FFMPointer long language, @FFMNullable @FFMPointer long coord);
        void layout_get_baseline_with_fallback(@FFMPointer long font, @FFMUnsigned int baseline_tag, @FFMUnsigned int direction, @FFMUnsigned int script_tag, @FFMUnsigned int language_tag, @FFMNullable @FFMPointer long coord);
        void layout_get_baseline_with_fallback2(@FFMPointer long font, @FFMUnsigned int baseline_tag, @FFMUnsigned int direction, @FFMUnsigned int script, @FFMPointer long language, @FFMNullable @FFMPointer long coord);
        int layout_get_extender_glyphs(@FFMPointer long face, @FFMUnsigned int script, @FFMNullable @FFMPointer long language, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long glyphs_count, @FFMNullable @FFMPointer long glyphs);
        @FFMBooleanInt boolean math_has_data(@FFMPointer long face);
        int math_get_constant(@FFMPointer long font, @FFMUnsigned int constant);
        int math_get_glyph_italics_correction(@FFMPointer long font, @FFMUnsigned int glyph);
        int math_get_glyph_top_accent_attachment(@FFMPointer long font, @FFMUnsigned int glyph);
        @FFMBooleanInt boolean math_is_glyph_extended_shape(@FFMPointer long face, @FFMUnsigned int glyph);
        int math_get_glyph_kerning(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int kern, int correction_height);
        int math_get_glyph_kernings(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int kern, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long entries_count, @FFMNullable @FFMPointer long kern_entries);
        int math_get_glyph_variants(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int direction, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long variants_count, @FFMNullable @FFMPointer long variants);
        int math_get_min_connector_overlap(@FFMPointer long font, @FFMUnsigned int direction);
        int math_get_glyph_assembly(@FFMPointer long font, @FFMUnsigned int glyph, @FFMUnsigned int direction, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long parts_count, @FFMNullable @FFMPointer long parts, @FFMNullable @FFMPointer long italics_correction);
        int meta_get_entry_tags(@FFMPointer long face, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long entries_count, @FFMNullable @FFMPointer long entries);
        @FFMPointer long meta_reference_entry(@FFMPointer long face, @FFMUnsigned int meta_tag);
        @FFMBooleanInt boolean metrics_get_position(@FFMPointer long font, @FFMUnsigned int metrics_tag, @FFMNullable @FFMPointer long position);
        void metrics_get_position_with_fallback(@FFMPointer long font, @FFMUnsigned int metrics_tag, @FFMNullable @FFMPointer long position);
        float metrics_get_variation(@FFMPointer long font, @FFMUnsigned int metrics_tag);
        int metrics_get_x_variation(@FFMPointer long font, @FFMUnsigned int metrics_tag);
        int metrics_get_y_variation(@FFMPointer long font, @FFMUnsigned int metrics_tag);
        @FFMPointer long name_list_names(@FFMPointer long face, @FFMPointer long num_entries);
        int name_get_utf8(@FFMPointer long face, @FFMUnsigned int name_id, @FFMPointer long language, @FFMNullable @FFMPointer long text_size, @FFMNullable @FFMPointer long text);
        int name_get_utf16(@FFMPointer long face, @FFMUnsigned int name_id, @FFMPointer long language, @FFMNullable @FFMPointer long text_size, @FFMNullable @FFMPointer long text);
        int name_get_utf32(@FFMPointer long face, @FFMUnsigned int name_id, @FFMPointer long language, @FFMNullable @FFMPointer long text_size, @FFMNullable @FFMPointer long text);
        void shape_glyphs_closure(@FFMPointer long font, @FFMPointer long buffer, @FFMNullable @FFMPointer long features, @FFMUnsigned int num_features, @FFMPointer long glyphs);
        void shape_plan_collect_lookups(@FFMPointer long shape_plan, @FFMUnsigned int table_tag, @FFMPointer long lookup_indexes);
        int shape_plan_get_feature_tags(@FFMPointer long shape_plan, @FFMUnsigned int start_offset, @FFMPointer long tag_count, @FFMPointer long tags);
        int shape_get_buffer_format_serial();
        @FFMBooleanInt boolean var_has_data(@FFMPointer long face);
        int var_get_axis_count(@FFMPointer long face);
        int var_get_axis_infos(@FFMPointer long face, @FFMUnsigned int start_offset, @FFMNullable @FFMPointer long axes_count, @FFMNullable @FFMPointer long axes_array);
        @FFMBooleanInt boolean var_find_axis_info(@FFMPointer long face, @FFMUnsigned int axis_tag, @FFMPointer long axis_info);
        int var_get_named_instance_count(@FFMPointer long face);
        int var_named_instance_get_subfamily_name_id(@FFMPointer long face, @FFMUnsigned int instance_index);
        int var_named_instance_get_postscript_name_id(@FFMPointer long face, @FFMUnsigned int instance_index);
        int var_named_instance_get_design_coords(@FFMPointer long face, @FFMUnsigned int instance_index, @FFMNullable @FFMPointer long coords_length, @FFMNullable @FFMPointer long coords);
        void var_normalize_variations(@FFMPointer long face, @FFMPointer long variations, @FFMUnsigned int variations_length, @FFMPointer long coords, @FFMUnsigned int coords_length);
        void var_normalize_coords(@FFMPointer long face, @FFMUnsigned int coords_length, @FFMPointer long design_coords, @FFMPointer long normalized_coords);
    }

    public static final int
        HB_OT_BITS_TAG_FS_TYPE           = HB_TAG ('f','s','t','p'),
        HB_OT_BITS_TAG_FS_SELECTION      = HB_TAG ('f','s','s','l'),
        HB_OT_BITS_TAG_MAC_STYLE         = HB_TAG ('m','c','s','t'),
        HB_OT_BITS_TAG_IS_FIXED_PITCH    = HB_TAG ('f','x','p','t'),
        HB_OT_BITS_TAG_UNICODE_RANGE_1   = HB_TAG ('u','r','n','1'),
        HB_OT_BITS_TAG_UNICODE_RANGE_2   = HB_TAG ('u','r','n','2'),
        HB_OT_BITS_TAG_UNICODE_RANGE_3   = HB_TAG ('u','r','n','3'),
        HB_OT_BITS_TAG_UNICODE_RANGE_4   = HB_TAG ('u','r','n','4'),
        HB_OT_BITS_TAG_CODE_PAGE_RANGE_1 = HB_TAG ('c','p','r','1'),
        HB_OT_BITS_TAG_CODE_PAGE_RANGE_2 = HB_TAG ('c','p','r','2');

    public static final int
        HB_OT_NUMBER_TAG_FONT_X_MIN = HB_TAG ('x','m','i','n'),
        HB_OT_NUMBER_TAG_FONT_Y_MIN = HB_TAG ('y','m','i','n'),
        HB_OT_NUMBER_TAG_FONT_X_MAX = HB_TAG ('x','m','a','x'),
        HB_OT_NUMBER_TAG_FONT_Y_MAX = HB_TAG ('y','m','a','x');

    public static final int
        HB_OT_COLOR_PALETTE_FLAG_DEFAULT                      = 0x0,
        HB_OT_COLOR_PALETTE_FLAG_USABLE_WITH_LIGHT_BACKGROUND = 0x1,
        HB_OT_COLOR_PALETTE_FLAG_USABLE_WITH_DARK_BACKGROUND  = 0x2;

    public static final int
        HB_OT_TAG_BASE             = HB_TAG('B','A','S','E'),
        HB_OT_TAG_GDEF             = HB_TAG('G','D','E','F'),
        HB_OT_TAG_GSUB             = HB_TAG('G','S','U','B'),
        HB_OT_TAG_GPOS             = HB_TAG('G','P','O','S'),
        HB_OT_TAG_JSTF             = HB_TAG('J','S','T','F'),
        HB_OT_TAG_DEFAULT_SCRIPT   = HB_TAG ('D', 'F', 'L', 'T'),
        HB_OT_TAG_DEFAULT_LANGUAGE = HB_TAG ('d', 'f', 'l', 't');

    public static final int
        HB_OT_MAX_TAGS_PER_SCRIPT   = 3,
        HB_OT_MAX_TAGS_PER_LANGUAGE = 3;

    public static final int
        HB_OT_LAYOUT_GLYPH_CLASS_UNCLASSIFIED = 0,
        HB_OT_LAYOUT_GLYPH_CLASS_BASE_GLYPH   = 1,
        HB_OT_LAYOUT_GLYPH_CLASS_LIGATURE     = 2,
        HB_OT_LAYOUT_GLYPH_CLASS_MARK         = 3,
        HB_OT_LAYOUT_GLYPH_CLASS_COMPONENT    = 4;

    public static final int
        HB_OT_LAYOUT_NO_SCRIPT_INDEX        = 0xFFFF,
        HB_OT_LAYOUT_NO_FEATURE_INDEX       = 0xFFFF,
        HB_OT_LAYOUT_DEFAULT_LANGUAGE_INDEX = 0xFFFF,
        HB_OT_LAYOUT_NO_VARIATIONS_INDEX    = 0xFFFFFFFF;

    public static final int
        HB_OT_LAYOUT_BASELINE_TAG_ROMAN                     = HB_TAG ('r','o','m','n'),
        HB_OT_LAYOUT_BASELINE_TAG_HANGING                   = HB_TAG ('h','a','n','g'),
        HB_OT_LAYOUT_BASELINE_TAG_IDEO_FACE_BOTTOM_OR_LEFT  = HB_TAG ('i','c','f','b'),
        HB_OT_LAYOUT_BASELINE_TAG_IDEO_FACE_TOP_OR_RIGHT    = HB_TAG ('i','c','f','t'),
        HB_OT_LAYOUT_BASELINE_TAG_IDEO_FACE_CENTRAL         = HB_TAG ('I','c','f','c'),
        HB_OT_LAYOUT_BASELINE_TAG_IDEO_EMBOX_BOTTOM_OR_LEFT = HB_TAG ('i','d','e','o'),
        HB_OT_LAYOUT_BASELINE_TAG_IDEO_EMBOX_TOP_OR_RIGHT   = HB_TAG ('i','d','t','p'),
        HB_OT_LAYOUT_BASELINE_TAG_IDEO_EMBOX_CENTRAL        = HB_TAG ('I','d','c','e'),
        HB_OT_LAYOUT_BASELINE_TAG_MATH                      = HB_TAG ('m','a','t','h');

    public static final int
        HB_OT_TAG_MATH        = HB_TAG('M','A','T','H'),
        HB_OT_TAG_MATH_SCRIPT = HB_TAG('m','a','t','h');

    public static final int
        HB_OT_MATH_CONSTANT_SCRIPT_PERCENT_SCALE_DOWN                     = 0,
        HB_OT_MATH_CONSTANT_SCRIPT_SCRIPT_PERCENT_SCALE_DOWN              = 1,
        HB_OT_MATH_CONSTANT_DELIMITED_SUB_FORMULA_MIN_HEIGHT              = 2,
        HB_OT_MATH_CONSTANT_DISPLAY_OPERATOR_MIN_HEIGHT                   = 3,
        HB_OT_MATH_CONSTANT_MATH_LEADING                                  = 4,
        HB_OT_MATH_CONSTANT_AXIS_HEIGHT                                   = 5,
        HB_OT_MATH_CONSTANT_ACCENT_BASE_HEIGHT                            = 6,
        HB_OT_MATH_CONSTANT_FLATTENED_ACCENT_BASE_HEIGHT                  = 7,
        HB_OT_MATH_CONSTANT_SUBSCRIPT_SHIFT_DOWN                          = 8,
        HB_OT_MATH_CONSTANT_SUBSCRIPT_TOP_MAX                             = 9,
        HB_OT_MATH_CONSTANT_SUBSCRIPT_BASELINE_DROP_MIN                   = 10,
        HB_OT_MATH_CONSTANT_SUPERSCRIPT_SHIFT_UP                          = 11,
        HB_OT_MATH_CONSTANT_SUPERSCRIPT_SHIFT_UP_CRAMPED                  = 12,
        HB_OT_MATH_CONSTANT_SUPERSCRIPT_BOTTOM_MIN                        = 13,
        HB_OT_MATH_CONSTANT_SUPERSCRIPT_BASELINE_DROP_MAX                 = 14,
        HB_OT_MATH_CONSTANT_SUB_SUPERSCRIPT_GAP_MIN                       = 15,
        HB_OT_MATH_CONSTANT_SUPERSCRIPT_BOTTOM_MAX_WITH_SUBSCRIPT         = 16,
        HB_OT_MATH_CONSTANT_SPACE_AFTER_SCRIPT                            = 17,
        HB_OT_MATH_CONSTANT_UPPER_LIMIT_GAP_MIN                           = 18,
        HB_OT_MATH_CONSTANT_UPPER_LIMIT_BASELINE_RISE_MIN                 = 19,
        HB_OT_MATH_CONSTANT_LOWER_LIMIT_GAP_MIN                           = 20,
        HB_OT_MATH_CONSTANT_LOWER_LIMIT_BASELINE_DROP_MIN                 = 21,
        HB_OT_MATH_CONSTANT_STACK_TOP_SHIFT_UP                            = 22,
        HB_OT_MATH_CONSTANT_STACK_TOP_DISPLAY_STYLE_SHIFT_UP              = 23,
        HB_OT_MATH_CONSTANT_STACK_BOTTOM_SHIFT_DOWN                       = 24,
        HB_OT_MATH_CONSTANT_STACK_BOTTOM_DISPLAY_STYLE_SHIFT_DOWN         = 25,
        HB_OT_MATH_CONSTANT_STACK_GAP_MIN                                 = 26,
        HB_OT_MATH_CONSTANT_STACK_DISPLAY_STYLE_GAP_MIN                   = 27,
        HB_OT_MATH_CONSTANT_STRETCH_STACK_TOP_SHIFT_UP                    = 28,
        HB_OT_MATH_CONSTANT_STRETCH_STACK_BOTTOM_SHIFT_DOWN               = 29,
        HB_OT_MATH_CONSTANT_STRETCH_STACK_GAP_ABOVE_MIN                   = 30,
        HB_OT_MATH_CONSTANT_STRETCH_STACK_GAP_BELOW_MIN                   = 31,
        HB_OT_MATH_CONSTANT_FRACTION_NUMERATOR_SHIFT_UP                   = 32,
        HB_OT_MATH_CONSTANT_FRACTION_NUMERATOR_DISPLAY_STYLE_SHIFT_UP     = 33,
        HB_OT_MATH_CONSTANT_FRACTION_DENOMINATOR_SHIFT_DOWN               = 34,
        HB_OT_MATH_CONSTANT_FRACTION_DENOMINATOR_DISPLAY_STYLE_SHIFT_DOWN = 35,
        HB_OT_MATH_CONSTANT_FRACTION_NUMERATOR_GAP_MIN                    = 36,
        HB_OT_MATH_CONSTANT_FRACTION_NUM_DISPLAY_STYLE_GAP_MIN            = 37,
        HB_OT_MATH_CONSTANT_FRACTION_RULE_THICKNESS                       = 38,
        HB_OT_MATH_CONSTANT_FRACTION_DENOMINATOR_GAP_MIN                  = 39,
        HB_OT_MATH_CONSTANT_FRACTION_DENOM_DISPLAY_STYLE_GAP_MIN          = 40,
        HB_OT_MATH_CONSTANT_SKEWED_FRACTION_HORIZONTAL_GAP                = 41,
        HB_OT_MATH_CONSTANT_SKEWED_FRACTION_VERTICAL_GAP                  = 42,
        HB_OT_MATH_CONSTANT_OVERBAR_VERTICAL_GAP                          = 43,
        HB_OT_MATH_CONSTANT_OVERBAR_RULE_THICKNESS                        = 44,
        HB_OT_MATH_CONSTANT_OVERBAR_EXTRA_ASCENDER                        = 45,
        HB_OT_MATH_CONSTANT_UNDERBAR_VERTICAL_GAP                         = 46,
        HB_OT_MATH_CONSTANT_UNDERBAR_RULE_THICKNESS                       = 47,
        HB_OT_MATH_CONSTANT_UNDERBAR_EXTRA_DESCENDER                      = 48,
        HB_OT_MATH_CONSTANT_RADICAL_VERTICAL_GAP                          = 49,
        HB_OT_MATH_CONSTANT_RADICAL_DISPLAY_STYLE_VERTICAL_GAP            = 50,
        HB_OT_MATH_CONSTANT_RADICAL_RULE_THICKNESS                        = 51,
        HB_OT_MATH_CONSTANT_RADICAL_EXTRA_ASCENDER                        = 52,
        HB_OT_MATH_CONSTANT_RADICAL_KERN_BEFORE_DEGREE                    = 53,
        HB_OT_MATH_CONSTANT_RADICAL_KERN_AFTER_DEGREE                     = 54,
        HB_OT_MATH_CONSTANT_RADICAL_DEGREE_BOTTOM_RAISE_PERCENT           = 55;

    public static final int
        HB_OT_MATH_KERN_TOP_RIGHT    = 0,
        HB_OT_MATH_KERN_TOP_LEFT     = 1,
        HB_OT_MATH_KERN_BOTTOM_RIGHT = 2,
        HB_OT_MATH_KERN_BOTTOM_LEFT  = 3;

    public static final int HB_OT_MATH_GLYPH_PART_FLAG_EXTENDER = 0x1;

    public static final int
        HB_OT_META_TAG_DESIGN_LANGUAGES    = HB_TAG ('d','l','n','g'),
        HB_OT_META_TAG_SUPPORTED_LANGUAGES = HB_TAG ('s','l','n','g');

    public static final int
        HB_OT_METRICS_TAG_HORIZONTAL_ASCENDER         = HB_TAG ('h','a','s','c'),
        HB_OT_METRICS_TAG_HORIZONTAL_DESCENDER        = HB_TAG ('h','d','s','c'),
        HB_OT_METRICS_TAG_HORIZONTAL_LINE_GAP         = HB_TAG ('h','l','g','p'),
        HB_OT_METRICS_TAG_HORIZONTAL_CLIPPING_ASCENT  = HB_TAG ('h','c','l','a'),
        HB_OT_METRICS_TAG_HORIZONTAL_CLIPPING_DESCENT = HB_TAG ('h','c','l','d'),
        HB_OT_METRICS_TAG_VERTICAL_ASCENDER           = HB_TAG ('v','a','s','c'),
        HB_OT_METRICS_TAG_VERTICAL_DESCENDER          = HB_TAG ('v','d','s','c'),
        HB_OT_METRICS_TAG_VERTICAL_LINE_GAP           = HB_TAG ('v','l','g','p'),
        HB_OT_METRICS_TAG_HORIZONTAL_CARET_RISE       = HB_TAG ('h','c','r','s'),
        HB_OT_METRICS_TAG_HORIZONTAL_CARET_RUN        = HB_TAG ('h','c','r','n'),
        HB_OT_METRICS_TAG_HORIZONTAL_CARET_OFFSET     = HB_TAG ('h','c','o','f'),
        HB_OT_METRICS_TAG_VERTICAL_CARET_RISE         = HB_TAG ('v','c','r','s'),
        HB_OT_METRICS_TAG_VERTICAL_CARET_RUN          = HB_TAG ('v','c','r','n'),
        HB_OT_METRICS_TAG_VERTICAL_CARET_OFFSET       = HB_TAG ('v','c','o','f'),
        HB_OT_METRICS_TAG_X_HEIGHT                    = HB_TAG ('x','h','g','t'),
        HB_OT_METRICS_TAG_CAP_HEIGHT                  = HB_TAG ('c','p','h','t'),
        HB_OT_METRICS_TAG_SUBSCRIPT_EM_X_SIZE         = HB_TAG ('s','b','x','s'),
        HB_OT_METRICS_TAG_SUBSCRIPT_EM_Y_SIZE         = HB_TAG ('s','b','y','s'),
        HB_OT_METRICS_TAG_SUBSCRIPT_EM_X_OFFSET       = HB_TAG ('s','b','x','o'),
        HB_OT_METRICS_TAG_SUBSCRIPT_EM_Y_OFFSET       = HB_TAG ('s','b','y','o'),
        HB_OT_METRICS_TAG_SUPERSCRIPT_EM_X_SIZE       = HB_TAG ('s','p','x','s'),
        HB_OT_METRICS_TAG_SUPERSCRIPT_EM_Y_SIZE       = HB_TAG ('s','p','y','s'),
        HB_OT_METRICS_TAG_SUPERSCRIPT_EM_X_OFFSET     = HB_TAG ('s','p','x','o'),
        HB_OT_METRICS_TAG_SUPERSCRIPT_EM_Y_OFFSET     = HB_TAG ('s','p','y','o'),
        HB_OT_METRICS_TAG_STRIKEOUT_SIZE              = HB_TAG ('s','t','r','s'),
        HB_OT_METRICS_TAG_STRIKEOUT_OFFSET            = HB_TAG ('s','t','r','o'),
        HB_OT_METRICS_TAG_UNDERLINE_SIZE              = HB_TAG ('u','n','d','s'),
        HB_OT_METRICS_TAG_UNDERLINE_OFFSET            = HB_TAG ('u','n','d','o');

    public static final int
        HB_OT_NAME_ID_COPYRIGHT             = 0,
        HB_OT_NAME_ID_FONT_FAMILY           = 1,
        HB_OT_NAME_ID_FONT_SUBFAMILY        = 2,
        HB_OT_NAME_ID_UNIQUE_ID             = 3,
        HB_OT_NAME_ID_FULL_NAME             = 4,
        HB_OT_NAME_ID_VERSION_STRING        = 5,
        HB_OT_NAME_ID_POSTSCRIPT_NAME       = 6,
        HB_OT_NAME_ID_TRADEMARK             = 7,
        HB_OT_NAME_ID_MANUFACTURER          = 8,
        HB_OT_NAME_ID_DESIGNER              = 9,
        HB_OT_NAME_ID_DESCRIPTION           = 10,
        HB_OT_NAME_ID_VENDOR_URL            = 11,
        HB_OT_NAME_ID_DESIGNER_URL          = 12,
        HB_OT_NAME_ID_LICENSE               = 13,
        HB_OT_NAME_ID_LICENSE_URL           = 14,
        HB_OT_NAME_ID_TYPOGRAPHIC_FAMILY    = 16,
        HB_OT_NAME_ID_TYPOGRAPHIC_SUBFAMILY = 17,
        HB_OT_NAME_ID_MAC_FULL_NAME         = 18,
        HB_OT_NAME_ID_SAMPLE_TEXT           = 19,
        HB_OT_NAME_ID_CID_FINDFONT_NAME     = 20,
        HB_OT_NAME_ID_WWS_FAMILY            = 21,
        HB_OT_NAME_ID_WWS_SUBFAMILY         = 22,
        HB_OT_NAME_ID_LIGHT_BACKGROUND      = 23,
        HB_OT_NAME_ID_DARK_BACKGROUND       = 24,
        HB_OT_NAME_ID_VARIATIONS_PS_PREFIX  = 25,
        HB_OT_NAME_ID_INVALID               = 0xFFFF;

    public static final int HB_OT_SHAPE_BUFFER_FORMAT_SERIAL = 1;

    public static final int
        HB_OT_TAG_VAR_AXIS_ITALIC       = HB_TAG('i','t','a','l'),
        HB_OT_TAG_VAR_AXIS_OPTICAL_SIZE = HB_TAG('o','p','s','z'),
        HB_OT_TAG_VAR_AXIS_SLANT        = HB_TAG('s','l','n','t'),
        HB_OT_TAG_VAR_AXIS_WIDTH        = HB_TAG('w','d','t','h'),
        HB_OT_TAG_VAR_AXIS_WEIGHT       = HB_TAG('w','g','h','t');

    public static final int HB_OT_VAR_AXIS_FLAG_HIDDEN = 0x1;

    protected OpenType() {
        throw new UnsupportedOperationException();
    }

    // --- [ hb_ot_fetch_bits ] ---

    /** {@code uint32_t hb_ot_fetch_bits(hb_face_t * face, hb_ot_bits_tag_t tag)} */
    public static @NativeType("uint32_t") int hb_ot_fetch_bits(@NativeType("hb_face_t *") long face, @NativeType("hb_ot_bits_tag_t") int tag) {
        return $.fetch_bits(face, tag);
    }

    // --- [ hb_ot_fetch_number ] ---

    /** {@code int32_t hb_ot_fetch_number(hb_face_t * face, hb_ot_number_tag_t tag)} */
    public static @NativeType("int32_t") int hb_ot_fetch_number(@NativeType("hb_face_t *") long face, @NativeType("hb_ot_number_tag_t") int tag) {
        return $.fetch_number(face, tag);
    }

    // --- [ hb_ot_color_has_palettes ] ---

    /** {@code hb_bool_t hb_ot_color_has_palettes(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_color_has_palettes(@NativeType("hb_face_t *") long face) {
        return $.color_has_palettes(face);
    }

    // --- [ hb_ot_color_palette_get_count ] ---

    /** {@code unsigned int hb_ot_color_palette_get_count(hb_face_t * face)} */
    public static @NativeType("unsigned int") int hb_ot_color_palette_get_count(@NativeType("hb_face_t *") long face) {
        return $.color_palette_get_count(face);
    }

    // --- [ hb_ot_color_palette_get_name_id ] ---

    /** {@code hb_ot_name_id_t hb_ot_color_palette_get_name_id(hb_face_t * face, unsigned int palette_index)} */
    public static @NativeType("hb_ot_name_id_t") int hb_ot_color_palette_get_name_id(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int palette_index) {
        return $.color_palette_get_name_id(face, palette_index);
    }

    // --- [ hb_ot_color_palette_color_get_name_id ] ---

    /** {@code hb_ot_name_id_t hb_ot_color_palette_color_get_name_id(hb_face_t * face, unsigned int color_index)} */
    public static @NativeType("hb_ot_name_id_t") int hb_ot_color_palette_color_get_name_id(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int color_index) {
        return $.color_palette_color_get_name_id(face, color_index);
    }

    // --- [ hb_ot_color_palette_get_flags ] ---

    /** {@code hb_ot_color_palette_flags_t hb_ot_color_palette_get_flags(hb_face_t * face, unsigned int palette_index)} */
    public static @NativeType("hb_ot_color_palette_flags_t") int hb_ot_color_palette_get_flags(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int palette_index) {
        return $.color_palette_get_flags(face, palette_index);
    }

    // --- [ hb_ot_color_palette_get_colors ] ---

    /** {@code unsigned int hb_ot_color_palette_get_colors(hb_face_t * face, unsigned int palette_index, unsigned int start_offset, unsigned int * color_count, hb_color_t * colors)} */
    public static @NativeType("unsigned int") int hb_ot_color_palette_get_colors(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int palette_index, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer color_count, @Nullable @NativeType("hb_color_t *") IntBuffer colors) {
        if (CHECKS) {
            checkSafe(color_count, 1);
            if (color_count != null) {
                checkSafe(colors, color_count.get(color_count.position()));
            }
        }
        return $.color_palette_get_colors(face, palette_index, start_offset, memAddressSafe(color_count), memAddressSafe(colors));
    }

    // --- [ hb_ot_color_has_layers ] ---

    /** {@code hb_bool_t hb_ot_color_has_layers(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_color_has_layers(@NativeType("hb_face_t *") long face) {
        return $.color_has_layers(face);
    }

    // --- [ hb_ot_color_glyph_get_layers ] ---

    /** {@code unsigned int hb_ot_color_glyph_get_layers(hb_face_t * face, hb_codepoint_t glyph, unsigned int start_offset, unsigned int * layer_count, hb_ot_color_layer_t * layers)} */
    public static @NativeType("unsigned int") int hb_ot_color_glyph_get_layers(@NativeType("hb_face_t *") long face, @NativeType("hb_codepoint_t") int glyph, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer layer_count, @NativeType("hb_ot_color_layer_t *") hb_ot_color_layer_t.@Nullable Buffer layers) {
        if (CHECKS) {
            checkSafe(layer_count, 1);
            if (layer_count != null) {
                checkSafe(layers, layer_count.get(layer_count.position()));
            }
        }
        return $.color_glyph_get_layers(face, glyph, start_offset, memAddressSafe(layer_count), memAddressSafe(layers));
    }

    // --- [ hb_ot_color_has_paint ] ---

    /** {@code hb_bool_t hb_ot_color_has_paint(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_color_has_paint(@NativeType("hb_face_t *") long face) {
        return $.color_has_paint(face);
    }

    // --- [ hb_ot_color_glyph_has_paint ] ---

    /** {@code hb_bool_t hb_ot_color_glyph_has_paint(hb_face_t * face, hb_codepoint_t glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_color_glyph_has_paint(@NativeType("hb_face_t *") long face, @NativeType("hb_codepoint_t") int glyph) {
        return $.color_glyph_has_paint(face, glyph);
    }

    // --- [ hb_ot_color_has_svg ] ---

    /** {@code hb_bool_t hb_ot_color_has_svg(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_color_has_svg(@NativeType("hb_face_t *") long face) {
        return $.color_has_svg(face);
    }

    // --- [ hb_ot_color_get_svg_document_count ] ---

    /** {@code unsigned int hb_ot_color_get_svg_document_count(hb_face_t * face)} */
    public static @NativeType("unsigned int") int hb_ot_color_get_svg_document_count(@NativeType("hb_face_t *") long face) {
        return $.color_get_svg_document_count(face);
    }

    // --- [ hb_ot_color_glyph_get_svg_document_index ] ---

    /** {@code hb_bool_t hb_ot_color_glyph_get_svg_document_index(hb_face_t * face, hb_codepoint_t glyph, unsigned int * svg_document_index)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_color_glyph_get_svg_document_index(@NativeType("hb_face_t *") long face, @NativeType("hb_codepoint_t") int glyph, @Nullable @NativeType("unsigned int *") IntBuffer svg_document_index) {
        if (CHECKS) {
            checkSafe(svg_document_index, 1);
        }
        return $.color_glyph_get_svg_document_index(face, glyph, memAddressSafe(svg_document_index));
    }

    // --- [ hb_ot_color_get_svg_document_glyph_range ] ---

    /** {@code hb_bool_t hb_ot_color_get_svg_document_glyph_range(hb_face_t * face, unsigned int svg_document_index, hb_codepoint_t * start_glyph_id, hb_codepoint_t * end_glyph_id)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_color_get_svg_document_glyph_range(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int svg_document_index, @Nullable @NativeType("hb_codepoint_t *") IntBuffer start_glyph_id, @Nullable @NativeType("hb_codepoint_t *") IntBuffer end_glyph_id) {
        if (CHECKS) {
            checkSafe(start_glyph_id, 1);
            checkSafe(end_glyph_id, 1);
        }
        return $.color_get_svg_document_glyph_range(face, svg_document_index, memAddressSafe(start_glyph_id), memAddressSafe(end_glyph_id));
    }

    // --- [ hb_ot_color_glyph_reference_svg ] ---

    /** {@code hb_blob_t * hb_ot_color_glyph_reference_svg(hb_face_t * face, hb_codepoint_t glyph)} */
    public static @NativeType("hb_blob_t *") long hb_ot_color_glyph_reference_svg(@NativeType("hb_face_t *") long face, @NativeType("hb_codepoint_t") int glyph) {
        return $.color_glyph_reference_svg(face, glyph);
    }

    // --- [ hb_ot_color_has_png ] ---

    /** {@code hb_bool_t hb_ot_color_has_png(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_color_has_png(@NativeType("hb_face_t *") long face) {
        return $.color_has_png(face);
    }

    // --- [ hb_ot_color_glyph_reference_png ] ---

    /** {@code hb_blob_t * hb_ot_color_glyph_reference_png(hb_font_t * font, hb_codepoint_t glyph)} */
    public static @NativeType("hb_blob_t *") long hb_ot_color_glyph_reference_png(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        return $.color_glyph_reference_png(font, glyph);
    }

    // --- [ hb_ot_font_set_funcs ] ---

    /** {@code void hb_ot_font_set_funcs(hb_font_t * font)} */
    public static void hb_ot_font_set_funcs(@NativeType("hb_font_t *") long font) {
        $.font_set_funcs(font);
    }

    // --- [ hb_ot_tags_from_script_and_language ] ---

    /** {@code void hb_ot_tags_from_script_and_language(hb_script_t script, hb_language_t language, unsigned int * script_count, hb_tag_t * script_tags, unsigned int * language_count, hb_tag_t * language_tags)} */
    public static void hb_ot_tags_from_script_and_language(@NativeType("hb_script_t") int script, @NativeType("hb_language_t") long language, @Nullable @NativeType("unsigned int *") IntBuffer script_count, @Nullable @NativeType("hb_tag_t *") IntBuffer script_tags, @Nullable @NativeType("unsigned int *") IntBuffer language_count, @Nullable @NativeType("hb_tag_t *") IntBuffer language_tags) {
        if (CHECKS) {
            checkSafe(script_count, 1);
            if (script_count != null) {
                checkSafe(script_tags, script_count.get(script_count.position()));
            }
            checkSafe(language_count, 1);
            if (language_count != null) {
                checkSafe(language_tags, language_count.get(language_count.position()));
            }
        }
        $.tags_from_script_and_language(script, language, memAddressSafe(script_count), memAddressSafe(script_tags), memAddressSafe(language_count), memAddressSafe(language_tags));
    }

    // --- [ hb_ot_tag_to_script ] ---

    /** {@code hb_script_t hb_ot_tag_to_script(hb_tag_t tag)} */
    public static @NativeType("hb_script_t") int hb_ot_tag_to_script(@NativeType("hb_tag_t") int tag) {
        return $.tag_to_script(tag);
    }

    // --- [ hb_ot_tag_to_language ] ---

    /** {@code hb_language_t hb_ot_tag_to_language(hb_tag_t tag)} */
    public static @NativeType("hb_language_t") long hb_ot_tag_to_language(@NativeType("hb_tag_t") int tag) {
        return $.tag_to_language(tag);
    }

    // --- [ hb_ot_tags_to_script_and_language ] ---

    /** {@code void hb_ot_tags_to_script_and_language(hb_tag_t script_tag, hb_tag_t language_tag, hb_script_t * script, hb_language_t * language)} */
    public static void hb_ot_tags_to_script_and_language(@NativeType("hb_tag_t") int script_tag, @NativeType("hb_tag_t") int language_tag, @Nullable @NativeType("hb_script_t *") IntBuffer script, @Nullable @NativeType("hb_language_t *") PointerBuffer language) {
        if (CHECKS) {
            checkSafe(script, 1);
            checkSafe(language, 1);
        }
        $.tags_to_script_and_language(script_tag, language_tag, memAddressSafe(script), memAddressSafe(language));
    }

    // --- [ hb_ot_layout_has_glyph_classes ] ---

    /** {@code hb_bool_t hb_ot_layout_has_glyph_classes(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_has_glyph_classes(@NativeType("hb_face_t *") long face) {
        return $.layout_has_glyph_classes(face);
    }

    // --- [ hb_ot_layout_get_glyph_class ] ---

    /** {@code hb_ot_layout_glyph_class_t hb_ot_layout_get_glyph_class(hb_face_t * face, hb_codepoint_t glyph)} */
    public static @NativeType("hb_ot_layout_glyph_class_t") int hb_ot_layout_get_glyph_class(@NativeType("hb_face_t *") long face, @NativeType("hb_codepoint_t") int glyph) {
        return $.layout_get_glyph_class(face, glyph);
    }

    // --- [ hb_ot_layout_get_glyphs_in_class ] ---

    /** {@code void hb_ot_layout_get_glyphs_in_class(hb_face_t * face, hb_ot_layout_glyph_class_t klass, hb_set_t * glyphs)} */
    public static void hb_ot_layout_get_glyphs_in_class(@NativeType("hb_face_t *") long face, @NativeType("hb_ot_layout_glyph_class_t") int klass, @NativeType("hb_set_t *") long glyphs) {
        $.layout_get_glyphs_in_class(face, klass, glyphs);
    }

    // --- [ hb_ot_layout_get_attach_points ] ---

    /** {@code unsigned int hb_ot_layout_get_attach_points(hb_face_t * face, hb_codepoint_t glyph, unsigned int start_offset, unsigned int * point_count, unsigned int * point_array)} */
    public static @NativeType("unsigned int") int hb_ot_layout_get_attach_points(@NativeType("hb_face_t *") long face, @NativeType("hb_codepoint_t") int glyph, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer point_count, @Nullable @NativeType("unsigned int *") IntBuffer point_array) {
        if (CHECKS) {
            checkSafe(point_count, 1);
            if (point_count != null) {
                checkSafe(point_array, point_count.get(point_count.position()));
            }
        }
        return $.layout_get_attach_points(face, glyph, start_offset, memAddressSafe(point_count), memAddressSafe(point_array));
    }

    // --- [ hb_ot_layout_get_ligature_carets ] ---

    /** {@code unsigned int hb_ot_layout_get_ligature_carets(hb_font_t * font, hb_direction_t direction, hb_codepoint_t glyph, unsigned int start_offset, unsigned int * caret_count, hb_position_t * caret_array)} */
    public static @NativeType("unsigned int") int hb_ot_layout_get_ligature_carets(@NativeType("hb_font_t *") long font, @NativeType("hb_direction_t") int direction, @NativeType("hb_codepoint_t") int glyph, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer caret_count, @Nullable @NativeType("hb_position_t *") IntBuffer caret_array) {
        if (CHECKS) {
            checkSafe(caret_count, 1);
            if (caret_count != null) {
                checkSafe(caret_array, caret_count.get(caret_count.position()));
            }
        }
        return $.layout_get_ligature_carets(font, direction, glyph, start_offset, memAddressSafe(caret_count), memAddressSafe(caret_array));
    }

    // --- [ hb_ot_layout_table_get_script_tags ] ---

    /** {@code unsigned int hb_ot_layout_table_get_script_tags(hb_face_t * face, hb_tag_t table_tag, unsigned int start_offset, unsigned int * script_count, hb_tag_t * script_tags)} */
    public static @NativeType("unsigned int") int hb_ot_layout_table_get_script_tags(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer script_count, @Nullable @NativeType("hb_tag_t *") IntBuffer script_tags) {
        if (CHECKS) {
            checkSafe(script_count, 1);
            if (script_count != null) {
                checkSafe(script_tags, script_count.get(script_count.position()));
            }
        }
        return $.layout_table_get_script_tags(face, table_tag, start_offset, memAddressSafe(script_count), memAddressSafe(script_tags));
    }

    // --- [ hb_ot_layout_table_find_script ] ---

    /** {@code hb_bool_t hb_ot_layout_table_find_script(hb_face_t * face, hb_tag_t table_tag, hb_tag_t script_tag, unsigned int * script_index)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_table_find_script(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("hb_tag_t") int script_tag, @NativeType("unsigned int *") IntBuffer script_index) {
        if (CHECKS) {
            check(script_index, 1);
        }
        return $.layout_table_find_script(face, table_tag, script_tag, memAddress(script_index));
    }

    // --- [ hb_ot_layout_table_select_script ] ---

    /** {@code hb_bool_t hb_ot_layout_table_select_script(hb_face_t * face, hb_tag_t table_tag, unsigned int script_count, hb_tag_t const * script_tags, unsigned int * script_index, hb_tag_t * chosen_script)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_table_select_script(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("hb_tag_t const *") IntBuffer script_tags, @NativeType("unsigned int *") IntBuffer script_index, @Nullable @NativeType("hb_tag_t *") IntBuffer chosen_script) {
        if (CHECKS) {
            check(script_index, 1);
            checkSafe(chosen_script, 1);
        }
        return $.layout_table_select_script(face, table_tag, script_tags.remaining(), memAddress(script_tags), memAddress(script_index), memAddressSafe(chosen_script));
    }

    // --- [ hb_ot_layout_table_get_feature_tags ] ---

    /** {@code unsigned int hb_ot_layout_table_get_feature_tags(hb_face_t * face, hb_tag_t table_tag, unsigned int start_offset, unsigned int * feature_count, hb_tag_t * feature_tags)} */
    public static @NativeType("unsigned int") int hb_ot_layout_table_get_feature_tags(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer feature_count, @Nullable @NativeType("hb_tag_t *") IntBuffer feature_tags) {
        if (CHECKS) {
            checkSafe(feature_count, 1);
            if (feature_count != null) {
                checkSafe(feature_tags, feature_count.get(feature_count.position()));
            }
        }
        return $.layout_table_get_feature_tags(face, table_tag, start_offset, memAddressSafe(feature_count), memAddressSafe(feature_tags));
    }

    // --- [ hb_ot_layout_script_get_language_tags ] ---

    /** {@code unsigned int hb_ot_layout_script_get_language_tags(hb_face_t * face, hb_tag_t table_tag, unsigned int script_index, unsigned int start_offset, unsigned int * language_count, hb_tag_t * language_tags)} */
    public static @NativeType("unsigned int") int hb_ot_layout_script_get_language_tags(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int script_index, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer language_count, @Nullable @NativeType("hb_tag_t *") IntBuffer language_tags) {
        if (CHECKS) {
            checkSafe(language_count, 1);
            if (language_count != null) {
                checkSafe(language_tags, language_count.get(language_count.position()));
            }
        }
        return $.layout_script_get_language_tags(face, table_tag, script_index, start_offset, memAddressSafe(language_count), memAddressSafe(language_tags));
    }

    // --- [ hb_ot_layout_script_select_language ] ---

    /** {@code hb_bool_t hb_ot_layout_script_select_language(hb_face_t * face, hb_tag_t table_tag, unsigned int script_index, unsigned int language_count, hb_tag_t const * language_tags, unsigned int * language_index)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_script_select_language(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int script_index, @NativeType("hb_tag_t const *") IntBuffer language_tags, @Nullable @NativeType("unsigned int *") IntBuffer language_index) {
        if (CHECKS) {
            checkSafe(language_index, 1);
        }
        return $.layout_script_select_language(face, table_tag, script_index, language_tags.remaining(), memAddress(language_tags), memAddressSafe(language_index));
    }

    // --- [ hb_ot_layout_script_select_language2 ] ---

    /** {@code hb_bool_t hb_ot_layout_script_select_language2(hb_face_t * face, hb_tag_t table_tag, unsigned int script_index, unsigned int language_count, hb_tag_t const * language_tags, unsigned int * language_index, hb_tag_t * chosen_language)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_script_select_language2(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int script_index, @NativeType("hb_tag_t const *") IntBuffer language_tags, @Nullable @NativeType("unsigned int *") IntBuffer language_index, @Nullable @NativeType("hb_tag_t *") IntBuffer chosen_language) {
        if (CHECKS) {
            checkSafe(language_index, 1);
            checkSafe(chosen_language, 1);
        }
        return $.layout_script_select_language2(face, table_tag, script_index, language_tags.remaining(), memAddress(language_tags), memAddressSafe(language_index), memAddressSafe(chosen_language));
    }

    // --- [ hb_ot_layout_language_get_required_feature_index ] ---

    /** {@code hb_bool_t hb_ot_layout_language_get_required_feature_index(hb_face_t * face, hb_tag_t table_tag, unsigned int script_index, unsigned int language_index, unsigned int * feature_index)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_language_get_required_feature_index(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int script_index, @NativeType("unsigned int") int language_index, @Nullable @NativeType("unsigned int *") IntBuffer feature_index) {
        if (CHECKS) {
            checkSafe(feature_index, 1);
        }
        return $.layout_language_get_required_feature_index(face, table_tag, script_index, language_index, memAddressSafe(feature_index));
    }

    // --- [ hb_ot_layout_language_get_required_feature ] ---

    /** {@code hb_bool_t hb_ot_layout_language_get_required_feature(hb_face_t * face, hb_tag_t table_tag, unsigned int script_index, unsigned int language_index, unsigned int * feature_index, hb_tag_t * feature_tag)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_language_get_required_feature(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int script_index, @NativeType("unsigned int") int language_index, @Nullable @NativeType("unsigned int *") IntBuffer feature_index, @Nullable @NativeType("hb_tag_t *") IntBuffer feature_tag) {
        if (CHECKS) {
            checkSafe(feature_index, 1);
            checkSafe(feature_tag, 1);
        }
        return $.layout_language_get_required_feature(face, table_tag, script_index, language_index, memAddressSafe(feature_index), memAddressSafe(feature_tag));
    }

    // --- [ hb_ot_layout_language_get_feature_indexes ] ---

    /** {@code unsigned int hb_ot_layout_language_get_feature_indexes(hb_face_t * face, hb_tag_t table_tag, unsigned int script_index, unsigned int language_index, unsigned int start_offset, unsigned int * feature_count, unsigned int * feature_indexes)} */
    public static @NativeType("unsigned int") int hb_ot_layout_language_get_feature_indexes(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int script_index, @NativeType("unsigned int") int language_index, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer feature_count, @Nullable @NativeType("unsigned int *") IntBuffer feature_indexes) {
        if (CHECKS) {
            checkSafe(feature_count, 1);
            if (feature_count != null) {
                checkSafe(feature_indexes, feature_count.get(feature_count.position()));
            }
        }
        return $.layout_language_get_feature_indexes(face, table_tag, script_index, language_index, start_offset, memAddressSafe(feature_count), memAddressSafe(feature_indexes));
    }

    // --- [ hb_ot_layout_language_get_feature_tags ] ---

    /** {@code unsigned int hb_ot_layout_language_get_feature_tags(hb_face_t * face, hb_tag_t table_tag, unsigned int script_index, unsigned int language_index, unsigned int start_offset, unsigned int * feature_count, hb_tag_t * feature_tags)} */
    public static @NativeType("unsigned int") int hb_ot_layout_language_get_feature_tags(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int script_index, @NativeType("unsigned int") int language_index, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer feature_count, @Nullable @NativeType("hb_tag_t *") IntBuffer feature_tags) {
        if (CHECKS) {
            checkSafe(feature_count, 1);
            if (feature_count != null) {
                checkSafe(feature_tags, feature_count.get(feature_count.position()));
            }
        }
        return $.layout_language_get_feature_tags(face, table_tag, script_index, language_index, start_offset, memAddressSafe(feature_count), memAddressSafe(feature_tags));
    }

    // --- [ hb_ot_layout_language_find_feature ] ---

    /** {@code hb_bool_t hb_ot_layout_language_find_feature(hb_face_t * face, hb_tag_t table_tag, unsigned int script_index, unsigned int language_index, hb_tag_t feature_tag, unsigned int * feature_index)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_language_find_feature(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int script_index, @NativeType("unsigned int") int language_index, @NativeType("hb_tag_t") int feature_tag, @Nullable @NativeType("unsigned int *") IntBuffer feature_index) {
        if (CHECKS) {
            checkSafe(feature_index, 1);
        }
        return $.layout_language_find_feature(face, table_tag, script_index, language_index, feature_tag, memAddressSafe(feature_index));
    }

    // --- [ hb_ot_layout_feature_get_lookups ] ---

    /** {@code unsigned int hb_ot_layout_feature_get_lookups(hb_face_t * face, hb_tag_t table_tag, unsigned int feature_index, unsigned int start_offset, unsigned int * lookup_count, unsigned int * lookup_indexes)} */
    public static @NativeType("unsigned int") int hb_ot_layout_feature_get_lookups(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int feature_index, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer lookup_count, @Nullable @NativeType("unsigned int *") IntBuffer lookup_indexes) {
        if (CHECKS) {
            checkSafe(lookup_count, 1);
            if (lookup_count != null) {
                checkSafe(lookup_indexes, lookup_count.get(lookup_count.position()));
            }
        }
        return $.layout_feature_get_lookups(face, table_tag, feature_index, start_offset, memAddressSafe(lookup_count), memAddressSafe(lookup_indexes));
    }

    // --- [ hb_ot_layout_table_get_lookup_count ] ---

    /** {@code unsigned int hb_ot_layout_table_get_lookup_count(hb_face_t * face, hb_tag_t table_tag)} */
    public static @NativeType("unsigned int") int hb_ot_layout_table_get_lookup_count(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag) {
        return $.layout_table_get_lookup_count(face, table_tag);
    }

    // --- [ hb_ot_layout_collect_features ] ---

    /** {@code void hb_ot_layout_collect_features(hb_face_t * face, hb_tag_t table_tag, hb_tag_t const * scripts, hb_tag_t const * languages, hb_tag_t const * features, hb_set_t * feature_indexes)} */
    public static void hb_ot_layout_collect_features(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @Nullable @NativeType("hb_tag_t const *") IntBuffer scripts, @Nullable @NativeType("hb_tag_t const *") IntBuffer languages, @Nullable @NativeType("hb_tag_t const *") IntBuffer features, @NativeType("hb_set_t *") long feature_indexes) {
        if (CHECKS) {
            checkNTSafe(scripts);
            checkNTSafe(languages);
            checkNTSafe(features);
        }
        $.layout_collect_features(face, table_tag, memAddressSafe(scripts), memAddressSafe(languages), memAddressSafe(features), feature_indexes);
    }

    // --- [ hb_ot_layout_collect_features_map ] ---

    /** {@code void hb_ot_layout_collect_features_map(hb_face_t * face, hb_tag_t table_tag, unsigned script_index, unsigned language_index, hb_map_t * feature_map)} */
    public static void hb_ot_layout_collect_features_map(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned") int script_index, @NativeType("unsigned") int language_index, @NativeType("hb_map_t *") long feature_map) {
        $.layout_collect_features_map(face, table_tag, script_index, language_index, feature_map);
    }

    // --- [ hb_ot_layout_collect_lookups ] ---

    /** {@code void hb_ot_layout_collect_lookups(hb_face_t * face, hb_tag_t table_tag, hb_tag_t const * scripts, hb_tag_t const * languages, hb_tag_t const * features, hb_set_t * lookup_indexes)} */
    public static void hb_ot_layout_collect_lookups(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @Nullable @NativeType("hb_tag_t const *") IntBuffer scripts, @Nullable @NativeType("hb_tag_t const *") IntBuffer languages, @Nullable @NativeType("hb_tag_t const *") IntBuffer features, @NativeType("hb_set_t *") long lookup_indexes) {
        if (CHECKS) {
            checkNTSafe(scripts);
            checkNTSafe(languages);
            checkNTSafe(features);
        }
        $.layout_collect_lookups(face, table_tag, memAddressSafe(scripts), memAddressSafe(languages), memAddressSafe(features), lookup_indexes);
    }

    // --- [ hb_ot_layout_lookup_collect_glyphs ] ---

    /** {@code void hb_ot_layout_lookup_collect_glyphs(hb_face_t * face, hb_tag_t table_tag, unsigned int lookup_index, hb_set_t * glyphs_before, hb_set_t * glyphs_input, hb_set_t * glyphs_after, hb_set_t * glyphs_output)} */
    public static void hb_ot_layout_lookup_collect_glyphs(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int lookup_index, @NativeType("hb_set_t *") long glyphs_before, @NativeType("hb_set_t *") long glyphs_input, @NativeType("hb_set_t *") long glyphs_after, @NativeType("hb_set_t *") long glyphs_output) {
        $.layout_lookup_collect_glyphs(face, table_tag, lookup_index, glyphs_before, glyphs_input, glyphs_after, glyphs_output);
    }

    // --- [ hb_ot_layout_table_find_feature_variations ] ---

    /** {@code hb_bool_t hb_ot_layout_table_find_feature_variations(hb_face_t * face, hb_tag_t table_tag, int const * coords, unsigned int num_coords, unsigned int * variations_index)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_table_find_feature_variations(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("int const *") IntBuffer coords, @NativeType("unsigned int *") IntBuffer variations_index) {
        if (CHECKS) {
            check(variations_index, 1);
        }
        return $.layout_table_find_feature_variations(face, table_tag, memAddress(coords), coords.remaining(), memAddress(variations_index));
    }

    // --- [ hb_ot_layout_feature_with_variations_get_lookups ] ---

    /** {@code unsigned int hb_ot_layout_feature_with_variations_get_lookups(hb_face_t * face, hb_tag_t table_tag, unsigned int feature_index, unsigned int variations_index, unsigned int start_offset, unsigned int * lookup_count, unsigned int * lookup_indexes)} */
    public static @NativeType("unsigned int") int hb_ot_layout_feature_with_variations_get_lookups(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int feature_index, @NativeType("unsigned int") int variations_index, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer lookup_count, @Nullable @NativeType("unsigned int *") IntBuffer lookup_indexes) {
        if (CHECKS) {
            checkSafe(lookup_count, 1);
            if (lookup_count != null) {
                checkSafe(lookup_indexes, lookup_count.get(lookup_count.position()));
            }
        }
        return $.layout_feature_with_variations_get_lookups(face, table_tag, feature_index, variations_index, start_offset, memAddressSafe(lookup_count), memAddressSafe(lookup_indexes));
    }

    // --- [ hb_ot_layout_has_substitution ] ---

    /** {@code hb_bool_t hb_ot_layout_has_substitution(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_has_substitution(@NativeType("hb_face_t *") long face) {
        return $.layout_has_substitution(face);
    }

    // --- [ hb_ot_layout_lookup_get_glyph_alternates ] ---

    /** {@code unsigned int hb_ot_layout_lookup_get_glyph_alternates(hb_face_t * face, unsigned int lookup_index, hb_codepoint_t glyph, unsigned int start_offset, unsigned int * alternate_count, hb_codepoint_t * alternate_glyphs)} */
    public static @NativeType("unsigned int") int hb_ot_layout_lookup_get_glyph_alternates(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int lookup_index, @NativeType("hb_codepoint_t") int glyph, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer alternate_count, @Nullable @NativeType("hb_codepoint_t *") IntBuffer alternate_glyphs) {
        if (CHECKS) {
            checkSafe(alternate_count, 1);
            if (alternate_count != null) {
                checkSafe(alternate_glyphs, alternate_count.get(alternate_count.position()));
            }
        }
        return $.layout_lookup_get_glyph_alternates(face, lookup_index, glyph, start_offset, memAddressSafe(alternate_count), memAddressSafe(alternate_glyphs));
    }

    // --- [ hb_ot_layout_lookup_collect_glyph_alternates ] ---

    /** {@code hb_bool_t hb_ot_layout_lookup_collect_glyph_alternates(hb_face_t * face, unsigned lookup_index, hb_map_t * alternate_count, hb_map_t * alternate_glyphs)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_lookup_collect_glyph_alternates(@NativeType("hb_face_t *") long face, @NativeType("unsigned") int lookup_index, @NativeType("hb_map_t *") long alternate_count, @NativeType("hb_map_t *") long alternate_glyphs) {
        return $.layout_lookup_collect_glyph_alternates(face, lookup_index, alternate_count, alternate_glyphs);
    }

    // --- [ hb_ot_layout_lookup_would_substitute ] ---

    /** {@code hb_bool_t hb_ot_layout_lookup_would_substitute(hb_face_t * face, unsigned int lookup_index, hb_codepoint_t const * glyphs, unsigned int glyphs_length, hb_bool_t zero_context)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_lookup_would_substitute(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int lookup_index, @NativeType("hb_codepoint_t const *") IntBuffer glyphs, @NativeType("hb_bool_t") boolean zero_context) {
        return $.layout_lookup_would_substitute(face, lookup_index, memAddress(glyphs), glyphs.remaining(), zero_context);
    }

    // --- [ hb_ot_layout_lookup_substitute_closure ] ---

    /** {@code void hb_ot_layout_lookup_substitute_closure(hb_face_t * face, unsigned int lookup_index, hb_set_t * glyphs)} */
    public static void hb_ot_layout_lookup_substitute_closure(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int lookup_index, @NativeType("hb_set_t *") long glyphs) {
        $.layout_lookup_substitute_closure(face, lookup_index, glyphs);
    }

    // --- [ hb_ot_layout_lookups_substitute_closure ] ---

    /** {@code void hb_ot_layout_lookups_substitute_closure(hb_face_t * face, hb_set_t const * lookups, hb_set_t * glyphs)} */
    public static void hb_ot_layout_lookups_substitute_closure(@NativeType("hb_face_t *") long face, @NativeType("hb_set_t const *") long lookups, @NativeType("hb_set_t *") long glyphs) {
        $.layout_lookups_substitute_closure(face, lookups, glyphs);
    }

    // --- [ hb_ot_layout_has_positioning ] ---

    /** {@code hb_bool_t hb_ot_layout_has_positioning(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_has_positioning(@NativeType("hb_face_t *") long face) {
        return $.layout_has_positioning(face);
    }

    // --- [ hb_ot_layout_get_size_params ] ---

    /** {@code hb_bool_t hb_ot_layout_get_size_params(hb_face_t * face, unsigned int * design_size, unsigned int * subfamily_id, hb_ot_name_id_t * subfamily_name_id, unsigned int * range_start, unsigned int * range_end)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_get_size_params(@NativeType("hb_face_t *") long face, @Nullable @NativeType("unsigned int *") IntBuffer design_size, @Nullable @NativeType("unsigned int *") IntBuffer subfamily_id, @Nullable @NativeType("hb_ot_name_id_t *") IntBuffer subfamily_name_id, @Nullable @NativeType("unsigned int *") IntBuffer range_start, @Nullable @NativeType("unsigned int *") IntBuffer range_end) {
        if (CHECKS) {
            checkSafe(design_size, 1);
            checkSafe(subfamily_id, 1);
            checkSafe(subfamily_name_id, 1);
            checkSafe(range_start, 1);
            checkSafe(range_end, 1);
        }
        return $.layout_get_size_params(face, memAddressSafe(design_size), memAddressSafe(subfamily_id), memAddressSafe(subfamily_name_id), memAddressSafe(range_start), memAddressSafe(range_end));
    }

    // --- [ hb_ot_layout_lookup_get_optical_bound ] ---

    /** {@code hb_position_t hb_ot_layout_lookup_get_optical_bound(hb_font_t * font, unsigned int lookup_index, hb_direction_t direction, hb_codepoint_t glyph)} */
    public static @NativeType("hb_position_t") int hb_ot_layout_lookup_get_optical_bound(@NativeType("hb_font_t *") long font, @NativeType("unsigned int") int lookup_index, @NativeType("hb_direction_t") int direction, @NativeType("hb_codepoint_t") int glyph) {
        return $.layout_lookup_get_optical_bound(font, lookup_index, direction, glyph);
    }

    // --- [ hb_ot_layout_feature_get_name_ids ] ---

    /** {@code hb_bool_t hb_ot_layout_feature_get_name_ids(hb_face_t * face, hb_tag_t table_tag, unsigned int feature_index, hb_ot_name_id_t * label_id, hb_ot_name_id_t * tooltip_id, hb_ot_name_id_t * sample_id, unsigned int * num_named_parameters, hb_ot_name_id_t * first_param_id)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_feature_get_name_ids(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int feature_index, @Nullable @NativeType("hb_ot_name_id_t *") IntBuffer label_id, @Nullable @NativeType("hb_ot_name_id_t *") IntBuffer tooltip_id, @Nullable @NativeType("hb_ot_name_id_t *") IntBuffer sample_id, @Nullable @NativeType("unsigned int *") IntBuffer num_named_parameters, @Nullable @NativeType("hb_ot_name_id_t *") IntBuffer first_param_id) {
        if (CHECKS) {
            checkSafe(label_id, 1);
            checkSafe(tooltip_id, 1);
            checkSafe(sample_id, 1);
            checkSafe(num_named_parameters, 1);
            checkSafe(first_param_id, 1);
        }
        return $.layout_feature_get_name_ids(face, table_tag, feature_index, memAddressSafe(label_id), memAddressSafe(tooltip_id), memAddressSafe(sample_id), memAddressSafe(num_named_parameters), memAddressSafe(first_param_id));
    }

    // --- [ hb_ot_layout_feature_get_characters ] ---

    /** {@code unsigned int hb_ot_layout_feature_get_characters(hb_face_t * face, hb_tag_t table_tag, unsigned int feature_index, unsigned int start_offset, unsigned int * char_count, hb_codepoint_t * characters)} */
    public static @NativeType("unsigned int") int hb_ot_layout_feature_get_characters(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int table_tag, @NativeType("unsigned int") int feature_index, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer char_count, @Nullable @NativeType("hb_codepoint_t *") IntBuffer characters) {
        if (CHECKS) {
            checkSafe(char_count, 1);
            if (char_count != null) {
                checkSafe(characters, char_count.get(char_count.position()));
            }
        }
        return $.layout_feature_get_characters(face, table_tag, feature_index, start_offset, memAddressSafe(char_count), memAddressSafe(characters));
    }

    // --- [ hb_ot_layout_get_font_extents ] ---

    /** {@code hb_bool_t hb_ot_layout_get_font_extents(hb_font_t * font, hb_direction_t direction, hb_tag_t script_tag, hb_tag_t language_tag, hb_font_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_get_font_extents(@NativeType("hb_font_t *") long font, @NativeType("hb_direction_t") int direction, @NativeType("hb_tag_t") int script_tag, @NativeType("hb_tag_t") int language_tag, @NativeType("hb_font_extents_t *") hb_font_extents_t extents) {
        return $.layout_get_font_extents(font, direction, script_tag, language_tag, extents.address());
    }

    // --- [ hb_ot_layout_get_font_extents2 ] ---

    /** {@code hb_bool_t hb_ot_layout_get_font_extents2(hb_font_t * font, hb_direction_t direction, hb_script_t script, hb_language_t language, hb_font_extents_t * extents)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_get_font_extents2(@NativeType("hb_font_t *") long font, @NativeType("hb_direction_t") int direction, @NativeType("hb_script_t") int script, @NativeType("hb_language_t") long language, @NativeType("hb_font_extents_t *") hb_font_extents_t extents) {
        return $.layout_get_font_extents2(font, direction, script, language, extents.address());
    }

    // --- [ hb_ot_layout_get_horizontal_baseline_tag_for_script ] ---

    /** {@code hb_ot_layout_baseline_tag_t hb_ot_layout_get_horizontal_baseline_tag_for_script(hb_script_t script)} */
    public static @NativeType("hb_ot_layout_baseline_tag_t") int hb_ot_layout_get_horizontal_baseline_tag_for_script(@NativeType("hb_script_t") int script) {
        return $.layout_get_horizontal_baseline_tag_for_script(script);
    }

    // --- [ hb_ot_layout_get_baseline ] ---

    /** {@code hb_bool_t hb_ot_layout_get_baseline(hb_font_t * font, hb_ot_layout_baseline_tag_t baseline_tag, hb_direction_t direction, hb_tag_t script_tag, hb_tag_t language_tag, hb_position_t * coord)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_get_baseline(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_layout_baseline_tag_t") int baseline_tag, @NativeType("hb_direction_t") int direction, @NativeType("hb_tag_t") int script_tag, @NativeType("hb_tag_t") int language_tag, @Nullable @NativeType("hb_position_t *") IntBuffer coord) {
        if (CHECKS) {
            checkSafe(coord, 1);
        }
        return $.layout_get_baseline(font, baseline_tag, direction, script_tag, language_tag, memAddressSafe(coord));
    }

    // --- [ hb_ot_layout_get_baseline2 ] ---

    /** {@code hb_bool_t hb_ot_layout_get_baseline2(hb_font_t * font, hb_ot_layout_baseline_tag_t baseline_tag, hb_direction_t direction, hb_script_t script, hb_language_t language, hb_position_t * coord)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_layout_get_baseline2(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_layout_baseline_tag_t") int baseline_tag, @NativeType("hb_direction_t") int direction, @NativeType("hb_script_t") int script, @NativeType("hb_language_t") long language, @Nullable @NativeType("hb_position_t *") IntBuffer coord) {
        if (CHECKS) {
            checkSafe(coord, 1);
        }
        return $.layout_get_baseline2(font, baseline_tag, direction, script, language, memAddressSafe(coord));
    }

    // --- [ hb_ot_layout_get_baseline_with_fallback ] ---

    /** {@code void hb_ot_layout_get_baseline_with_fallback(hb_font_t * font, hb_ot_layout_baseline_tag_t baseline_tag, hb_direction_t direction, hb_tag_t script_tag, hb_tag_t language_tag, hb_position_t * coord)} */
    public static void hb_ot_layout_get_baseline_with_fallback(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_layout_baseline_tag_t") int baseline_tag, @NativeType("hb_direction_t") int direction, @NativeType("hb_tag_t") int script_tag, @NativeType("hb_tag_t") int language_tag, @Nullable @NativeType("hb_position_t *") IntBuffer coord) {
        if (CHECKS) {
            checkSafe(coord, 1);
        }
        $.layout_get_baseline_with_fallback(font, baseline_tag, direction, script_tag, language_tag, memAddressSafe(coord));
    }

    // --- [ hb_ot_layout_get_baseline_with_fallback2 ] ---

    /** {@code void hb_ot_layout_get_baseline_with_fallback2(hb_font_t * font, hb_ot_layout_baseline_tag_t baseline_tag, hb_direction_t direction, hb_script_t script, hb_language_t language, hb_position_t * coord)} */
    public static void hb_ot_layout_get_baseline_with_fallback2(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_layout_baseline_tag_t") int baseline_tag, @NativeType("hb_direction_t") int direction, @NativeType("hb_script_t") int script, @NativeType("hb_language_t") long language, @Nullable @NativeType("hb_position_t *") IntBuffer coord) {
        if (CHECKS) {
            checkSafe(coord, 1);
        }
        $.layout_get_baseline_with_fallback2(font, baseline_tag, direction, script, language, memAddressSafe(coord));
    }

    // --- [ hb_ot_layout_get_extender_glyphs ] ---

    /** {@code unsigned int hb_ot_layout_get_extender_glyphs(hb_face_t * face, hb_script_t script, hb_language_t language, unsigned int start_offset, unsigned int * glyphs_count, hb_codepoint_t * glyphs)} */
    public static @NativeType("unsigned int") int hb_ot_layout_get_extender_glyphs(@NativeType("hb_face_t *") long face, @NativeType("hb_script_t") int script, @NativeType("hb_language_t") long language, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer glyphs_count, @Nullable @NativeType("hb_codepoint_t *") IntBuffer glyphs) {
        if (CHECKS) {
            checkSafe(glyphs_count, 1);
            if (glyphs_count != null) {
                checkSafe(glyphs, glyphs_count.get(glyphs_count.position()));
            }
        }
        return $.layout_get_extender_glyphs(face, script, language, start_offset, memAddressSafe(glyphs_count), memAddressSafe(glyphs));
    }

    // --- [ hb_ot_math_has_data ] ---

    /** {@code hb_bool_t hb_ot_math_has_data(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_math_has_data(@NativeType("hb_face_t *") long face) {
        return $.math_has_data(face);
    }

    // --- [ hb_ot_math_get_constant ] ---

    /** {@code hb_position_t hb_ot_math_get_constant(hb_font_t * font, hb_ot_math_constant_t constant)} */
    public static @NativeType("hb_position_t") int hb_ot_math_get_constant(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_math_constant_t") int constant) {
        return $.math_get_constant(font, constant);
    }

    // --- [ hb_ot_math_get_glyph_italics_correction ] ---

    /** {@code hb_position_t hb_ot_math_get_glyph_italics_correction(hb_font_t * font, hb_codepoint_t glyph)} */
    public static @NativeType("hb_position_t") int hb_ot_math_get_glyph_italics_correction(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        return $.math_get_glyph_italics_correction(font, glyph);
    }

    // --- [ hb_ot_math_get_glyph_top_accent_attachment ] ---

    /** {@code hb_position_t hb_ot_math_get_glyph_top_accent_attachment(hb_font_t * font, hb_codepoint_t glyph)} */
    public static @NativeType("hb_position_t") int hb_ot_math_get_glyph_top_accent_attachment(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph) {
        return $.math_get_glyph_top_accent_attachment(font, glyph);
    }

    // --- [ hb_ot_math_is_glyph_extended_shape ] ---

    /** {@code hb_bool_t hb_ot_math_is_glyph_extended_shape(hb_face_t * face, hb_codepoint_t glyph)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_math_is_glyph_extended_shape(@NativeType("hb_face_t *") long face, @NativeType("hb_codepoint_t") int glyph) {
        return $.math_is_glyph_extended_shape(face, glyph);
    }

    // --- [ hb_ot_math_get_glyph_kerning ] ---

    /** {@code hb_position_t hb_ot_math_get_glyph_kerning(hb_font_t * font, hb_codepoint_t glyph, hb_ot_math_kern_t kern, hb_position_t correction_height)} */
    public static @NativeType("hb_position_t") int hb_ot_math_get_glyph_kerning(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_ot_math_kern_t") int kern, @NativeType("hb_position_t") int correction_height) {
        return $.math_get_glyph_kerning(font, glyph, kern, correction_height);
    }

    // --- [ hb_ot_math_get_glyph_kernings ] ---

    /** {@code unsigned int hb_ot_math_get_glyph_kernings(hb_font_t * font, hb_codepoint_t glyph, hb_ot_math_kern_t kern, unsigned int start_offset, unsigned int * entries_count, hb_ot_math_kern_entry_t * kern_entries)} */
    public static @NativeType("unsigned int") int hb_ot_math_get_glyph_kernings(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_ot_math_kern_t") int kern, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer entries_count, @NativeType("hb_ot_math_kern_entry_t *") hb_ot_math_kern_entry_t.@Nullable Buffer kern_entries) {
        if (CHECKS) {
            checkSafe(entries_count, 1);
            if (entries_count != null) {
                checkSafe(kern_entries, entries_count.get(entries_count.position()));
            }
        }
        return $.math_get_glyph_kernings(font, glyph, kern, start_offset, memAddressSafe(entries_count), memAddressSafe(kern_entries));
    }

    // --- [ hb_ot_math_get_glyph_variants ] ---

    /** {@code unsigned int hb_ot_math_get_glyph_variants(hb_font_t * font, hb_codepoint_t glyph, hb_direction_t direction, unsigned int start_offset, unsigned int * variants_count, hb_ot_math_glyph_variant_t * variants)} */
    public static @NativeType("unsigned int") int hb_ot_math_get_glyph_variants(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_direction_t") int direction, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer variants_count, @NativeType("hb_ot_math_glyph_variant_t *") hb_ot_math_glyph_variant_t.@Nullable Buffer variants) {
        if (CHECKS) {
            checkSafe(variants_count, 1);
            if (variants_count != null) {
                checkSafe(variants, variants_count.get(variants_count.position()));
            }
        }
        return $.math_get_glyph_variants(font, glyph, direction, start_offset, memAddressSafe(variants_count), memAddressSafe(variants));
    }

    // --- [ hb_ot_math_get_min_connector_overlap ] ---

    /** {@code hb_position_t hb_ot_math_get_min_connector_overlap(hb_font_t * font, hb_direction_t direction)} */
    public static @NativeType("hb_position_t") int hb_ot_math_get_min_connector_overlap(@NativeType("hb_font_t *") long font, @NativeType("hb_direction_t") int direction) {
        return $.math_get_min_connector_overlap(font, direction);
    }

    // --- [ hb_ot_math_get_glyph_assembly ] ---

    /** {@code unsigned int hb_ot_math_get_glyph_assembly(hb_font_t * font, hb_codepoint_t glyph, hb_direction_t direction, unsigned int start_offset, unsigned int * parts_count, hb_ot_math_glyph_part_t * parts, hb_position_t * italics_correction)} */
    public static @NativeType("unsigned int") int hb_ot_math_get_glyph_assembly(@NativeType("hb_font_t *") long font, @NativeType("hb_codepoint_t") int glyph, @NativeType("hb_direction_t") int direction, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer parts_count, @NativeType("hb_ot_math_glyph_part_t *") hb_ot_math_glyph_part_t.@Nullable Buffer parts, @Nullable @NativeType("hb_position_t *") IntBuffer italics_correction) {
        if (CHECKS) {
            checkSafe(parts_count, 1);
            if (parts_count != null) {
                checkSafe(parts, parts_count.get(parts_count.position()));
            }
            checkSafe(italics_correction, 1);
        }
        return $.math_get_glyph_assembly(font, glyph, direction, start_offset, memAddressSafe(parts_count), memAddressSafe(parts), memAddressSafe(italics_correction));
    }

    // --- [ hb_ot_meta_get_entry_tags ] ---

    /** {@code unsigned int hb_ot_meta_get_entry_tags(hb_face_t * face, unsigned int start_offset, unsigned int * entries_count, hb_ot_meta_tag_t * entries)} */
    public static @NativeType("unsigned int") int hb_ot_meta_get_entry_tags(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer entries_count, @Nullable @NativeType("hb_ot_meta_tag_t *") IntBuffer entries) {
        if (CHECKS) {
            checkSafe(entries_count, 1);
            if (entries_count != null) {
                checkSafe(entries, entries_count.get(entries_count.position()));
            }
        }
        return $.meta_get_entry_tags(face, start_offset, memAddressSafe(entries_count), memAddressSafe(entries));
    }

    // --- [ hb_ot_meta_reference_entry ] ---

    /** {@code hb_blob_t * hb_ot_meta_reference_entry(hb_face_t * face, hb_ot_meta_tag_t meta_tag)} */
    public static @NativeType("hb_blob_t *") long hb_ot_meta_reference_entry(@NativeType("hb_face_t *") long face, @NativeType("hb_ot_meta_tag_t") int meta_tag) {
        return $.meta_reference_entry(face, meta_tag);
    }

    // --- [ hb_ot_metrics_get_position ] ---

    /** {@code hb_bool_t hb_ot_metrics_get_position(hb_font_t * font, hb_ot_metrics_tag_t metrics_tag, hb_position_t * position)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_metrics_get_position(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_metrics_tag_t") int metrics_tag, @Nullable @NativeType("hb_position_t *") IntBuffer position) {
        if (CHECKS) {
            checkSafe(position, 1);
        }
        return $.metrics_get_position(font, metrics_tag, memAddressSafe(position));
    }

    // --- [ hb_ot_metrics_get_position_with_fallback ] ---

    /** {@code void hb_ot_metrics_get_position_with_fallback(hb_font_t * font, hb_ot_metrics_tag_t metrics_tag, hb_position_t * position)} */
    public static void hb_ot_metrics_get_position_with_fallback(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_metrics_tag_t") int metrics_tag, @Nullable @NativeType("hb_position_t *") IntBuffer position) {
        if (CHECKS) {
            checkSafe(position, 1);
        }
        $.metrics_get_position_with_fallback(font, metrics_tag, memAddressSafe(position));
    }

    // --- [ hb_ot_metrics_get_variation ] ---

    /** {@code float hb_ot_metrics_get_variation(hb_font_t * font, hb_ot_metrics_tag_t metrics_tag)} */
    public static float hb_ot_metrics_get_variation(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_metrics_tag_t") int metrics_tag) {
        return $.metrics_get_variation(font, metrics_tag);
    }

    // --- [ hb_ot_metrics_get_x_variation ] ---

    /** {@code hb_position_t hb_ot_metrics_get_x_variation(hb_font_t * font, hb_ot_metrics_tag_t metrics_tag)} */
    public static @NativeType("hb_position_t") int hb_ot_metrics_get_x_variation(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_metrics_tag_t") int metrics_tag) {
        return $.metrics_get_x_variation(font, metrics_tag);
    }

    // --- [ hb_ot_metrics_get_y_variation ] ---

    /** {@code hb_position_t hb_ot_metrics_get_y_variation(hb_font_t * font, hb_ot_metrics_tag_t metrics_tag)} */
    public static @NativeType("hb_position_t") int hb_ot_metrics_get_y_variation(@NativeType("hb_font_t *") long font, @NativeType("hb_ot_metrics_tag_t") int metrics_tag) {
        return $.metrics_get_y_variation(font, metrics_tag);
    }

    // --- [ hb_ot_name_list_names ] ---

    /** {@code hb_ot_name_entry_t const * hb_ot_name_list_names(hb_face_t * face, unsigned int * num_entries)} */
    public static @NativeType("hb_ot_name_entry_t const *") hb_ot_name_entry_t.@Nullable Buffer hb_ot_name_list_names(@NativeType("hb_face_t *") long face) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var num_entries = stack.callocInt(1);
        try {
            var __result = $.name_list_names(face, memAddress(num_entries));
            return hb_ot_name_entry_t.createSafe(__result, num_entries.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ hb_ot_name_get_utf8 ] ---

    /** {@code unsigned int hb_ot_name_get_utf8(hb_face_t * face, hb_ot_name_id_t name_id, hb_language_t language, unsigned int * text_size, char * text)} */
    public static @NativeType("unsigned int") int hb_ot_name_get_utf8(@NativeType("hb_face_t *") long face, @NativeType("hb_ot_name_id_t") int name_id, @NativeType("hb_language_t") long language, @Nullable @NativeType("unsigned int *") IntBuffer text_size, @Nullable @NativeType("char *") ByteBuffer text) {
        if (CHECKS) {
            checkSafe(text_size, 1);
            if (text_size != null) {
                checkSafe(text, text_size.get(text_size.position()));
            }
        }
        return $.name_get_utf8(face, name_id, language, memAddressSafe(text_size), memAddressSafe(text));
    }

    // --- [ hb_ot_name_get_utf16 ] ---

    /** {@code unsigned int hb_ot_name_get_utf16(hb_face_t * face, hb_ot_name_id_t name_id, hb_language_t language, unsigned int * text_size, uint16_t * text)} */
    public static @NativeType("unsigned int") int hb_ot_name_get_utf16(@NativeType("hb_face_t *") long face, @NativeType("hb_ot_name_id_t") int name_id, @NativeType("hb_language_t") long language, @Nullable @NativeType("unsigned int *") IntBuffer text_size, @Nullable @NativeType("uint16_t *") ShortBuffer text) {
        if (CHECKS) {
            checkSafe(text_size, 1);
            if (text_size != null) {
                checkSafe(text, text_size.get(text_size.position()));
            }
        }
        return $.name_get_utf16(face, name_id, language, memAddressSafe(text_size), memAddressSafe(text));
    }

    // --- [ hb_ot_name_get_utf32 ] ---

    /** {@code unsigned int hb_ot_name_get_utf32(hb_face_t * face, hb_ot_name_id_t name_id, hb_language_t language, unsigned int * text_size, uint32_t * text)} */
    public static @NativeType("unsigned int") int hb_ot_name_get_utf32(@NativeType("hb_face_t *") long face, @NativeType("hb_ot_name_id_t") int name_id, @NativeType("hb_language_t") long language, @Nullable @NativeType("unsigned int *") IntBuffer text_size, @Nullable @NativeType("uint32_t *") IntBuffer text) {
        if (CHECKS) {
            checkSafe(text_size, 1);
            if (text_size != null) {
                checkSafe(text, text_size.get(text_size.position()));
            }
        }
        return $.name_get_utf32(face, name_id, language, memAddressSafe(text_size), memAddressSafe(text));
    }

    // --- [ hb_ot_shape_glyphs_closure ] ---

    /** {@code void hb_ot_shape_glyphs_closure(hb_font_t * font, hb_buffer_t * buffer, hb_feature_t const * features, unsigned int num_features, hb_set_t * glyphs)} */
    public static void hb_ot_shape_glyphs_closure(@NativeType("hb_font_t *") long font, @NativeType("hb_buffer_t *") long buffer, @NativeType("hb_feature_t const *") hb_feature_t.@Nullable Buffer features, @NativeType("hb_set_t *") long glyphs) {
        $.shape_glyphs_closure(font, buffer, memAddressSafe(features), remainingSafe(features), glyphs);
    }

    // --- [ hb_ot_shape_plan_collect_lookups ] ---

    /** {@code void hb_ot_shape_plan_collect_lookups(hb_shape_plan_t * shape_plan, hb_tag_t table_tag, hb_set_t * lookup_indexes)} */
    public static void hb_ot_shape_plan_collect_lookups(@NativeType("hb_shape_plan_t *") long shape_plan, @NativeType("hb_tag_t") int table_tag, @NativeType("hb_set_t *") long lookup_indexes) {
        $.shape_plan_collect_lookups(shape_plan, table_tag, lookup_indexes);
    }

    // --- [ hb_ot_shape_plan_get_feature_tags ] ---

    /** {@code unsigned int hb_ot_shape_plan_get_feature_tags(hb_shape_plan_t * shape_plan, unsigned int start_offset, unsigned int * tag_count, hb_tag_t * tags)} */
    public static @NativeType("unsigned int") int hb_ot_shape_plan_get_feature_tags(@NativeType("hb_shape_plan_t *") long shape_plan, @NativeType("unsigned int") int start_offset, @NativeType("unsigned int *") IntBuffer tag_count, @NativeType("hb_tag_t *") IntBuffer tags) {
        if (CHECKS) {
            check(tag_count, 1);
            check(tags, tag_count.get(tag_count.position()));
        }
        return $.shape_plan_get_feature_tags(shape_plan, start_offset, memAddress(tag_count), memAddress(tags));
    }

    // --- [ hb_ot_shape_get_buffer_format_serial ] ---

    /** {@code unsigned int hb_ot_shape_get_buffer_format_serial(void)} */
    public static @NativeType("unsigned int") int hb_ot_shape_get_buffer_format_serial() {
        return $.shape_get_buffer_format_serial();
    }

    // --- [ hb_ot_var_has_data ] ---

    /** {@code hb_bool_t hb_ot_var_has_data(hb_face_t * face)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_var_has_data(@NativeType("hb_face_t *") long face) {
        return $.var_has_data(face);
    }

    // --- [ hb_ot_var_get_axis_count ] ---

    /** {@code unsigned int hb_ot_var_get_axis_count(hb_face_t * face)} */
    public static @NativeType("unsigned int") int hb_ot_var_get_axis_count(@NativeType("hb_face_t *") long face) {
        return $.var_get_axis_count(face);
    }

    // --- [ hb_ot_var_get_axis_infos ] ---

    /** {@code unsigned int hb_ot_var_get_axis_infos(hb_face_t * face, unsigned int start_offset, unsigned int * axes_count, hb_ot_var_axis_info_t * axes_array)} */
    public static @NativeType("unsigned int") int hb_ot_var_get_axis_infos(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int start_offset, @Nullable @NativeType("unsigned int *") IntBuffer axes_count, @NativeType("hb_ot_var_axis_info_t *") hb_ot_var_axis_info_t.@Nullable Buffer axes_array) {
        if (CHECKS) {
            checkSafe(axes_count, 1);
            if (axes_count != null) {
                checkSafe(axes_array, axes_count.get(axes_count.position()));
            }
        }
        return $.var_get_axis_infos(face, start_offset, memAddressSafe(axes_count), memAddressSafe(axes_array));
    }

    // --- [ hb_ot_var_find_axis_info ] ---

    /** {@code hb_bool_t hb_ot_var_find_axis_info(hb_face_t * face, hb_tag_t axis_tag, hb_ot_var_axis_info_t * axis_info)} */
    public static @NativeType("hb_bool_t") boolean hb_ot_var_find_axis_info(@NativeType("hb_face_t *") long face, @NativeType("hb_tag_t") int axis_tag, @NativeType("hb_ot_var_axis_info_t *") hb_ot_var_axis_info_t axis_info) {
        return $.var_find_axis_info(face, axis_tag, axis_info.address());
    }

    // --- [ hb_ot_var_get_named_instance_count ] ---

    /** {@code unsigned int hb_ot_var_get_named_instance_count(hb_face_t * face)} */
    public static @NativeType("unsigned int") int hb_ot_var_get_named_instance_count(@NativeType("hb_face_t *") long face) {
        return $.var_get_named_instance_count(face);
    }

    // --- [ hb_ot_var_named_instance_get_subfamily_name_id ] ---

    /** {@code hb_ot_name_id_t hb_ot_var_named_instance_get_subfamily_name_id(hb_face_t * face, unsigned int instance_index)} */
    public static @NativeType("hb_ot_name_id_t") int hb_ot_var_named_instance_get_subfamily_name_id(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int instance_index) {
        return $.var_named_instance_get_subfamily_name_id(face, instance_index);
    }

    // --- [ hb_ot_var_named_instance_get_postscript_name_id ] ---

    /** {@code hb_ot_name_id_t hb_ot_var_named_instance_get_postscript_name_id(hb_face_t * face, unsigned int instance_index)} */
    public static @NativeType("hb_ot_name_id_t") int hb_ot_var_named_instance_get_postscript_name_id(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int instance_index) {
        return $.var_named_instance_get_postscript_name_id(face, instance_index);
    }

    // --- [ hb_ot_var_named_instance_get_design_coords ] ---

    /** {@code unsigned int hb_ot_var_named_instance_get_design_coords(hb_face_t * face, unsigned int instance_index, unsigned int * coords_length, float * coords)} */
    public static @NativeType("unsigned int") int hb_ot_var_named_instance_get_design_coords(@NativeType("hb_face_t *") long face, @NativeType("unsigned int") int instance_index, @Nullable @NativeType("unsigned int *") IntBuffer coords_length, @Nullable @NativeType("float *") FloatBuffer coords) {
        if (CHECKS) {
            checkSafe(coords_length, 1);
            if (coords_length != null) {
                checkSafe(coords, coords_length.get(coords_length.position()));
            }
        }
        return $.var_named_instance_get_design_coords(face, instance_index, memAddressSafe(coords_length), memAddressSafe(coords));
    }

    // --- [ hb_ot_var_normalize_variations ] ---

    /** {@code void hb_ot_var_normalize_variations(hb_face_t * face, hb_variation_t const * variations, unsigned int variations_length, int * coords, unsigned int coords_length)} */
    public static void hb_ot_var_normalize_variations(@NativeType("hb_face_t *") long face, @NativeType("hb_variation_t const *") hb_variation_t.Buffer variations, @NativeType("int *") IntBuffer coords) {
        $.var_normalize_variations(face, variations.address(), variations.remaining(), memAddress(coords), coords.remaining());
    }

    // --- [ hb_ot_var_normalize_coords ] ---

    /** {@code void hb_ot_var_normalize_coords(hb_face_t * face, unsigned int coords_length, float const * design_coords, int * normalized_coords)} */
    public static void hb_ot_var_normalize_coords(@NativeType("hb_face_t *") long face, @NativeType("float const *") FloatBuffer design_coords, @NativeType("int *") IntBuffer normalized_coords) {
        if (CHECKS) {
            check(normalized_coords, design_coords.remaining());
        }
        $.var_normalize_coords(face, design_coords.remaining(), memAddress(design_coords), memAddress(normalized_coords));
    }

}