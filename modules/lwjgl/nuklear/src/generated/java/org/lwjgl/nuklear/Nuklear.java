/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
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

public class Nuklear {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary NUKLEAR = Library.loadNative(Nuklear.class, "org.lwjgl.nuklear", Configuration.NUKLEAR_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_nuklear")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(NUKLEAR, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("nk_")
    public interface Binding {
        boolean init_fixed(@FFMPointer long ctx, @FFMPointer long memory, long size, @FFMNullable @FFMPointer long font);
        boolean init(@FFMPointer long ctx, @FFMPointer long allocator, @FFMNullable @FFMPointer long font);
        boolean init_custom(@FFMPointer long ctx, @FFMPointer long cmds, @FFMPointer long pool, @FFMNullable @FFMPointer long font);
        void clear(@FFMPointer long ctx);
        void free(@FFMPointer long ctx);
        void set_user_data(@FFMPointer long ctx, @FFMByValue NkHandle.FFM handle);
        boolean begin(@FFMPointer long ctx, @FFMPointer long title, @FFMByValue NkRect.FFM bounds, @FFMUnsigned int flags);
        boolean begin_titled(@FFMPointer long ctx, @FFMPointer long name, @FFMPointer long title, @FFMByValue NkRect.FFM bounds, @FFMUnsigned int flags);
        void end(@FFMPointer long ctx);
        @FFMPointer long window_find(@FFMPointer long ctx, @FFMPointer long name);
        @FFMByValue NkRect.FFM window_get_bounds(SegmentAllocator __allocator, @FFMPointer long ctx);
        @FFMByValue NkVec2.FFM window_get_position(SegmentAllocator __allocator, @FFMPointer long ctx);
        @FFMByValue NkVec2.FFM window_get_size(SegmentAllocator __allocator, @FFMPointer long ctx);
        float window_get_width(@FFMPointer long ctx);
        float window_get_height(@FFMPointer long ctx);
        @FFMPointer long window_get_panel(@FFMPointer long ctx);
        @FFMByValue NkRect.FFM window_get_content_region(SegmentAllocator __allocator, @FFMPointer long ctx);
        @FFMByValue NkVec2.FFM window_get_content_region_min(SegmentAllocator __allocator, @FFMPointer long ctx);
        @FFMByValue NkVec2.FFM window_get_content_region_max(SegmentAllocator __allocator, @FFMPointer long ctx);
        @FFMByValue NkVec2.FFM window_get_content_region_size(SegmentAllocator __allocator, @FFMPointer long ctx);
        @FFMPointer long window_get_canvas(@FFMPointer long ctx);
        void window_get_scroll(@FFMPointer long ctx, @FFMNullable @FFMPointer long offset_x, @FFMNullable @FFMPointer long offset_y);
        boolean window_has_focus(@FFMPointer long ctx);
        boolean window_is_collapsed(@FFMPointer long ctx, @FFMPointer long name);
        boolean window_is_closed(@FFMPointer long ctx, @FFMPointer long name);
        boolean window_is_hidden(@FFMPointer long ctx, @FFMPointer long name);
        boolean window_is_active(@FFMPointer long ctx, @FFMPointer long name);
        boolean window_is_hovered(@FFMPointer long ctx);
        boolean window_is_any_hovered(@FFMPointer long ctx);
        boolean item_is_any_active(@FFMPointer long ctx);
        void window_set_bounds(@FFMPointer long ctx, @FFMPointer long name, @FFMByValue NkRect.FFM bounds);
        void window_set_position(@FFMPointer long ctx, @FFMPointer long name, @FFMByValue NkVec2.FFM position);
        void window_set_size(@FFMPointer long ctx, @FFMPointer long name, @FFMByValue NkVec2.FFM size);
        void window_set_focus(@FFMPointer long ctx, @FFMPointer long name);
        void window_set_scroll(@FFMPointer long ctx, @FFMUnsigned int offset_x, @FFMUnsigned int offset_y);
        void window_close(@FFMPointer long ctx, @FFMPointer long name);
        void window_collapse(@FFMPointer long ctx, @FFMPointer long name, @FFMUnsigned int c);
        void window_collapse_if(@FFMPointer long ctx, @FFMPointer long name, @FFMUnsigned int c, @FFMBooleanInt boolean cond);
        void window_show(@FFMPointer long ctx, @FFMPointer long name, @FFMUnsigned int s);
        void window_show_if(@FFMPointer long ctx, @FFMPointer long name, @FFMUnsigned int s, @FFMBooleanInt boolean cond);
        void rule_horizontal(@FFMPointer long ctx, @FFMByValue NkColor.FFM color, boolean rounding);
        void layout_set_min_row_height(@FFMPointer long ctx, float height);
        void layout_reset_min_row_height(@FFMPointer long ctx);
        @FFMByValue NkRect.FFM layout_widget_bounds(SegmentAllocator __allocator, @FFMPointer long ctx);
        float layout_ratio_from_pixel(@FFMPointer long ctx, float pixel_width);
        void layout_row_dynamic(@FFMPointer long ctx, float height, int cols);
        void layout_row_static(@FFMPointer long ctx, float height, int item_width, int cols);
        void layout_row_begin(@FFMPointer long ctx, @FFMUnsigned int fmt, float row_height, int cols);
        void layout_row_push(@FFMPointer long ctx, float value);
        void layout_row_end(@FFMPointer long ctx);
        void layout_row(@FFMPointer long ctx, @FFMUnsigned int fmt, float height, int cols, @FFMPointer long ratio);
        void layout_row_template_begin(@FFMPointer long ctx, float height);
        void layout_row_template_push_dynamic(@FFMPointer long ctx);
        void layout_row_template_push_variable(@FFMPointer long ctx, float min_width);
        void layout_row_template_push_static(@FFMPointer long ctx, float width);
        void layout_row_template_end(@FFMPointer long ctx);
        void layout_space_begin(@FFMPointer long ctx, @FFMUnsigned int fmt, float height, int widget_count);
        void layout_space_push(@FFMPointer long ctx, @FFMByValue NkRect.FFM rect);
        void layout_space_end(@FFMPointer long ctx);
        @FFMByValue NkRect.FFM layout_space_bounds(SegmentAllocator __allocator, @FFMPointer long ctx);
        @FFMByValue NkVec2.FFM layout_space_to_screen(SegmentAllocator __allocator, @FFMPointer long ctx, @FFMByValue NkVec2.FFM ret);
        @FFMByValue NkVec2.FFM layout_space_to_local(SegmentAllocator __allocator, @FFMPointer long ctx, @FFMByValue NkVec2.FFM ret);
        @FFMByValue NkRect.FFM layout_space_rect_to_screen(SegmentAllocator __allocator, @FFMPointer long ctx, @FFMByValue NkRect.FFM ret);
        @FFMByValue NkRect.FFM layout_space_rect_to_local(SegmentAllocator __allocator, @FFMPointer long ctx, @FFMByValue NkRect.FFM ret);
        void spacer(@FFMPointer long ctx);
        boolean group_begin(@FFMPointer long ctx, @FFMPointer long title, @FFMUnsigned int flags);
        boolean group_begin_titled(@FFMPointer long ctx, @FFMPointer long name, @FFMPointer long title, @FFMUnsigned int flags);
        void group_end(@FFMPointer long ctx);
        boolean group_scrolled_offset_begin(@FFMPointer long ctx, @FFMPointer long x_offset, @FFMPointer long y_offset, @FFMPointer long title, @FFMUnsigned int flags);
        boolean group_scrolled_begin(@FFMPointer long ctx, @FFMPointer long scroll, @FFMPointer long title, @FFMUnsigned int flags);
        void group_scrolled_end(@FFMPointer long ctx);
        void group_get_scroll(@FFMPointer long ctx, @FFMPointer long id, @FFMNullable @FFMPointer long x_offset, @FFMNullable @FFMPointer long y_offset);
        void group_set_scroll(@FFMPointer long ctx, @FFMPointer long id, @FFMUnsigned int x_offset, @FFMUnsigned int y_offset);
        boolean list_view_begin(@FFMPointer long ctx, @FFMPointer long view, @FFMPointer long title, @FFMUnsigned int flags, int row_height, int row_count);
        void list_view_end(@FFMPointer long view);
        boolean tree_push_hashed(@FFMPointer long ctx, @FFMUnsigned int type, @FFMPointer long title, @FFMUnsigned int initial_state, @FFMPointer long hash, int len, int seed);
        boolean tree_image_push_hashed(@FFMPointer long ctx, @FFMUnsigned int type, @FFMByValue NkImage.FFM img, @FFMPointer long title, @FFMUnsigned int initial_state, @FFMPointer long hash, int len, int seed);
        void tree_pop(@FFMPointer long ctx);
        boolean tree_state_push(@FFMPointer long ctx, @FFMUnsigned int type, @FFMPointer long title, @FFMPointer long state);
        boolean tree_state_image_push(@FFMPointer long ctx, @FFMUnsigned int type, @FFMByValue NkImage.FFM image, @FFMPointer long title, @FFMPointer long state);
        void tree_state_pop(@FFMPointer long ctx);
        boolean tree_element_push_hashed(@FFMPointer long ctx, @FFMUnsigned int type, @FFMPointer long title, @FFMUnsigned int initial_state, @FFMPointer long selected, @FFMPointer long hash, int len, int seed);
        boolean tree_element_image_push_hashed(@FFMPointer long ctx, @FFMUnsigned int type, @FFMByValue NkImage.FFM img, @FFMPointer long title, @FFMUnsigned int initial_state, @FFMPointer long selected, @FFMPointer long hash, int len, int seed);
        void tree_element_pop(@FFMPointer long ctx);
        void text(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMUnsigned int alignment);
        void text_colored(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMUnsigned int alignment, @FFMByValue NkColor.FFM color);
        void text_wrap(@FFMPointer long ctx, @FFMPointer long str, int len);
        void text_wrap_colored(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMByValue NkColor.FFM color);
        void label(@FFMPointer long ctx, @FFMPointer long str, @FFMUnsigned int align);
        void label_colored(@FFMPointer long ctx, @FFMPointer long str, @FFMUnsigned int align, @FFMByValue NkColor.FFM color);
        void label_wrap(@FFMPointer long ctx, @FFMPointer long str);
        void label_colored_wrap(@FFMPointer long ctx, @FFMPointer long str, @FFMByValue NkColor.FFM color);
        void image(@FFMPointer long ctx, @FFMByValue NkImage.FFM img);
        void image_color(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMByValue NkColor.FFM color);
        boolean link_text(@FFMPointer long ctx, @FFMPointer long title, int len, @FFMUnsigned int align);
        boolean link_label(@FFMPointer long ctx, @FFMPointer long title, @FFMUnsigned int align);
        boolean link_text_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMPointer long title, int len, @FFMUnsigned int align);
        boolean link_label_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMPointer long title, @FFMUnsigned int align);
        boolean link_text_underline(@FFMPointer long ctx, @FFMPointer long title, int len, @FFMUnsigned int align, @FFMUnsigned int underline);
        boolean link_label_underline(@FFMPointer long ctx, @FFMPointer long title, @FFMUnsigned int align, @FFMUnsigned int underline);
        boolean link_text_hover_underline(@FFMPointer long ctx, @FFMPointer long title, int len, @FFMUnsigned int align);
        boolean link_label_hover_underline(@FFMPointer long ctx, @FFMPointer long title, @FFMUnsigned int align);
        boolean link_text_no_underline(@FFMPointer long ctx, @FFMPointer long title, int len, @FFMUnsigned int align);
        boolean link_label_no_underline(@FFMPointer long ctx, @FFMPointer long title, @FFMUnsigned int align);
        boolean link_text_colored(@FFMPointer long ctx, @FFMPointer long title, int len, @FFMUnsigned int align, @FFMByValue NkColor.FFM color);
        boolean link_label_colored(@FFMPointer long ctx, @FFMPointer long title, @FFMUnsigned int align, @FFMByValue NkColor.FFM color);
        void button_set_behavior(@FFMPointer long ctx, @FFMUnsigned int behavior);
        boolean button_push_behavior(@FFMPointer long ctx, @FFMUnsigned int behavior);
        boolean button_pop_behavior(@FFMPointer long ctx);
        boolean button_text(@FFMPointer long ctx, @FFMPointer long title, int len);
        boolean button_label(@FFMPointer long ctx, @FFMPointer long title);
        boolean button_color(@FFMPointer long ctx, @FFMByValue NkColor.FFM color);
        boolean button_symbol(@FFMPointer long ctx, @FFMUnsigned int symbol);
        boolean button_image(@FFMPointer long ctx, @FFMByValue NkImage.FFM img);
        boolean button_symbol_label(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long text, @FFMUnsigned int text_alignment);
        boolean button_symbol_text(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long text, int len, @FFMUnsigned int alignment);
        boolean button_image_label(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long text, @FFMUnsigned int text_alignment);
        boolean button_image_text(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long text, int len, @FFMUnsigned int alignment);
        boolean button_text_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMPointer long title, int len);
        boolean button_label_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMPointer long title);
        boolean button_symbol_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMUnsigned int symbol);
        boolean button_image_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMByValue NkImage.FFM img);
        boolean button_symbol_text_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMUnsigned int symbol, @FFMPointer long title, int len, @FFMUnsigned int alignment);
        boolean button_symbol_label_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMUnsigned int symbol, @FFMPointer long title, @FFMUnsigned int text_alignment);
        boolean button_image_label_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMByValue NkImage.FFM img, @FFMPointer long title, @FFMUnsigned int text_alignment);
        boolean button_image_text_styled(@FFMPointer long ctx, @FFMPointer long style, @FFMByValue NkImage.FFM img, @FFMPointer long title, int len, @FFMUnsigned int alignment);
        boolean check_label(@FFMPointer long ctx, @FFMPointer long str, boolean active);
        boolean check_text(@FFMPointer long ctx, @FFMPointer long str, int len, boolean active);
        boolean check_text_align(@FFMPointer long ctx, @FFMPointer long str, int len, boolean active, @FFMUnsigned int widget_alignment, @FFMUnsigned int text_alignment);
        int check_flags_label(@FFMPointer long ctx, @FFMPointer long str, @FFMUnsigned int flags, @FFMUnsigned int value);
        int check_flags_text(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMUnsigned int flags, @FFMUnsigned int value);
        boolean checkbox_label(@FFMPointer long ctx, @FFMPointer long str, @FFMPointer long active);
        boolean checkbox_label_align(@FFMPointer long ctx, @FFMPointer long str, @FFMPointer long active, @FFMUnsigned int widget_alignment, @FFMUnsigned int text_alignment);
        boolean checkbox_text(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMPointer long active);
        boolean checkbox_text_align(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMPointer long active, @FFMUnsigned int widget_alignment, @FFMUnsigned int text_alignment);
        boolean checkbox_flags_label(@FFMPointer long ctx, @FFMPointer long str, @FFMPointer long flags, @FFMUnsigned int value);
        boolean checkbox_flags_text(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMPointer long flags, @FFMUnsigned int value);
        boolean radio_label(@FFMPointer long ctx, @FFMPointer long str, @FFMPointer long active);
        boolean radio_label_align(@FFMPointer long ctx, @FFMPointer long str, @FFMPointer long active, @FFMUnsigned int widget_alignment, @FFMUnsigned int text_alignment);
        boolean radio_text(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMPointer long active);
        boolean radio_text_align(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMPointer long active, @FFMUnsigned int widget_alignment, @FFMUnsigned int text_alignment);
        boolean option_label(@FFMPointer long ctx, @FFMPointer long str, boolean active);
        boolean option_label_align(@FFMPointer long ctx, @FFMPointer long str, boolean active, @FFMUnsigned int widget_alignment, @FFMUnsigned int text_alignment);
        boolean option_text(@FFMPointer long ctx, @FFMPointer long str, int len, boolean active);
        boolean option_text_align(@FFMPointer long ctx, @FFMPointer long str, int len, boolean active, @FFMUnsigned int widget_alignment, @FFMUnsigned int text_alignment);
        boolean selectable_label(@FFMPointer long ctx, @FFMPointer long str, @FFMUnsigned int align, @FFMPointer long value);
        boolean selectable_text(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMUnsigned int align, @FFMPointer long value);
        boolean selectable_image_label(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long str, @FFMUnsigned int align, @FFMPointer long value);
        boolean selectable_image_text(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long str, int len, @FFMUnsigned int align, @FFMPointer long value);
        boolean selectable_symbol_label(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long str, @FFMUnsigned int align, @FFMPointer long value);
        boolean selectable_symbol_text(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long str, int len, @FFMUnsigned int align, @FFMPointer long value);
        boolean select_label(@FFMPointer long ctx, @FFMPointer long str, @FFMUnsigned int align, boolean value);
        boolean select_text(@FFMPointer long ctx, @FFMPointer long str, int len, @FFMUnsigned int align, boolean value);
        boolean select_image_label(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long str, @FFMUnsigned int align, boolean value);
        boolean select_image_text(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long str, int len, @FFMUnsigned int align, boolean value);
        boolean select_symbol_label(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long str, @FFMUnsigned int align, boolean value);
        boolean select_symbol_text(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long str, int len, @FFMUnsigned int align, boolean value);
        float slide_float(@FFMPointer long ctx, float min, float val, float max, float step);
        int slide_int(@FFMPointer long ctx, int min, int val, int max, int step);
        boolean slider_float(@FFMPointer long ctx, float min, @FFMPointer long val, float max, float step);
        boolean slider_int(@FFMPointer long ctx, int min, @FFMPointer long val, int max, int step);
        boolean knob_float(@FFMPointer long ctx, float min, @FFMPointer long val, float max, float step, @FFMUnsigned int zero_direction, float dead_zone_degrees);
        boolean knob_int(@FFMPointer long ctx, int min, @FFMPointer long val, int max, int step, @FFMUnsigned int zero_direction, float dead_zone_degrees);
        boolean progress(@FFMPointer long ctx, @FFMPointer long cur, long max, boolean modifyable);
        long prog(@FFMPointer long ctx, long cur, long max, boolean modifyable);
        @FFMByValue NkColorf.FFM color_picker(SegmentAllocator __allocator, @FFMPointer long ctx, @FFMByValue NkColorf.FFM color, @FFMUnsigned int fmt);
        boolean color_pick(@FFMPointer long ctx, @FFMPointer long color, @FFMUnsigned int fmt);
        boolean property_int(@FFMPointer long ctx, @FFMPointer long name, int min, @FFMPointer long val, int max, int step, float inc_per_pixel);
        boolean property_float(@FFMPointer long ctx, @FFMPointer long name, float min, @FFMPointer long val, float max, float step, float inc_per_pixel);
        boolean property_double(@FFMPointer long ctx, @FFMPointer long name, double min, @FFMPointer long val, double max, double step, float inc_per_pixel);
        int propertyi(@FFMPointer long ctx, @FFMPointer long name, int min, int val, int max, int step, float inc_per_pixel);
        float propertyf(@FFMPointer long ctx, @FFMPointer long name, float min, float val, float max, float step, float inc_per_pixel);
        double propertyd(@FFMPointer long ctx, @FFMPointer long name, double min, double val, double max, double step, float inc_per_pixel);
        void edit_focus(@FFMPointer long ctx, @FFMUnsigned int flags);
        void edit_unfocus(@FFMPointer long ctx);
        int edit_string(@FFMPointer long ctx, @FFMUnsigned int flags, @FFMPointer long memory, @FFMPointer long len, int max, @FFMNullable @FFMPointer long filter);
        int edit_buffer(@FFMPointer long ctx, @FFMUnsigned int flags, @FFMPointer long edit, @FFMNullable @FFMPointer long filter);
        int edit_string_zero_terminated(@FFMPointer long ctx, @FFMUnsigned int flags, @FFMPointer long buffer, int max, @FFMNullable @FFMPointer long filter);
        boolean chart_begin(@FFMPointer long ctx, @FFMUnsigned int type, int num, float min, float max);
        boolean chart_begin_colored(@FFMPointer long ctx, @FFMUnsigned int type, @FFMByValue NkColor.FFM color, @FFMByValue NkColor.FFM active, int num, float min, float max);
        void chart_add_slot(@FFMPointer long ctx, @FFMUnsigned int type, int count, float min_value, float max_value);
        void chart_add_slot_colored(@FFMPointer long ctx, @FFMUnsigned int type, @FFMByValue NkColor.FFM color, @FFMByValue NkColor.FFM active, int count, float min_value, float max_value);
        int chart_push(@FFMPointer long ctx, float value);
        int chart_push_slot(@FFMPointer long ctx, float value, int slot);
        void chart_end(@FFMPointer long ctx);
        void plot(@FFMPointer long ctx, @FFMUnsigned int type, @FFMPointer long values, int count, int offset);
        void plot_function(@FFMPointer long ctx, @FFMUnsigned int type, @FFMPointer long userdata, @FFMPointer long value_getter, int count, int offset);
        boolean popup_begin(@FFMPointer long ctx, @FFMUnsigned int type, @FFMPointer long title, @FFMUnsigned int flags, @FFMByValue NkRect.FFM rect);
        void popup_close(@FFMPointer long ctx);
        void popup_end(@FFMPointer long ctx);
        void popup_get_scroll(@FFMPointer long ctx, @FFMNullable @FFMPointer long offset_x, @FFMNullable @FFMPointer long offset_y);
        void popup_set_scroll(@FFMPointer long ctx, @FFMUnsigned int offset_x, @FFMUnsigned int offset_y);
        int combo(@FFMPointer long ctx, @FFMPointer long items, int count, int selected, int item_height, @FFMByValue NkVec2.FFM size);
        int combo_separator(@FFMPointer long ctx, @FFMPointer long items_separated_by_separator, int separator, int selected, int count, int item_height, @FFMByValue NkVec2.FFM size);
        int combo_string(@FFMPointer long ctx, @FFMPointer long items_separated_by_zeros, int selected, int count, int item_height, @FFMByValue NkVec2.FFM size);
        int combo_callback(@FFMPointer long ctx, @FFMPointer long item_getter, @FFMPointer long userdata, int selected, int count, int item_height, @FFMByValue NkVec2.FFM size);
        boolean combobox(@FFMPointer long ctx, @FFMPointer long items, int count, @FFMPointer long selected, int item_height, @FFMByValue NkVec2.FFM size);
        boolean combobox_string(@FFMPointer long ctx, @FFMPointer long items_separated_by_zeros, @FFMPointer long selected, int count, int item_height, @FFMByValue NkVec2.FFM size);
        boolean combobox_separator(@FFMPointer long ctx, @FFMPointer long items_separated_by_separator, int separator, @FFMPointer long selected, int count, int item_height, @FFMByValue NkVec2.FFM size);
        boolean combobox_callback(@FFMPointer long ctx, @FFMPointer long item_getter, @FFMPointer long userdata, @FFMPointer long selected, int count, int item_height, @FFMByValue NkVec2.FFM size);
        boolean combo_begin_text(@FFMPointer long ctx, @FFMPointer long selected, int len, @FFMByValue NkVec2.FFM size);
        boolean combo_begin_label(@FFMPointer long ctx, @FFMPointer long selected, @FFMByValue NkVec2.FFM size);
        boolean combo_begin_color(@FFMPointer long ctx, @FFMByValue NkColor.FFM color, @FFMByValue NkVec2.FFM size);
        boolean combo_begin_symbol(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMByValue NkVec2.FFM size);
        boolean combo_begin_symbol_label(@FFMPointer long ctx, @FFMPointer long selected, @FFMUnsigned int symbol, @FFMByValue NkVec2.FFM size);
        boolean combo_begin_symbol_text(@FFMPointer long ctx, @FFMPointer long selected, int len, @FFMUnsigned int symbol, @FFMByValue NkVec2.FFM size);
        boolean combo_begin_image(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMByValue NkVec2.FFM size);
        boolean combo_begin_image_label(@FFMPointer long ctx, @FFMPointer long selected, @FFMByValue NkImage.FFM img, @FFMByValue NkVec2.FFM size);
        boolean combo_begin_image_text(@FFMPointer long ctx, @FFMPointer long selected, int len, @FFMByValue NkImage.FFM img, @FFMByValue NkVec2.FFM size);
        boolean combo_item_label(@FFMPointer long ctx, @FFMPointer long text, @FFMUnsigned int alignment);
        boolean combo_item_text(@FFMPointer long ctx, @FFMPointer long text, int len, @FFMUnsigned int alignment);
        boolean combo_item_image_label(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long text, @FFMUnsigned int alignment);
        boolean combo_item_image_text(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long text, int len, @FFMUnsigned int alignment);
        boolean combo_item_symbol_label(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long text, @FFMUnsigned int alignment);
        boolean combo_item_symbol_text(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long text, int len, @FFMUnsigned int alignment);
        void combo_close(@FFMPointer long ctx);
        void combo_end(@FFMPointer long ctx);
        boolean contextual_begin(@FFMPointer long ctx, @FFMUnsigned int flags, @FFMByValue NkVec2.FFM size, @FFMByValue NkRect.FFM trigger_bounds);
        boolean contextual_item_text(@FFMPointer long ctx, @FFMPointer long text, int len, @FFMUnsigned int align);
        boolean contextual_item_label(@FFMPointer long ctx, @FFMPointer long text, @FFMUnsigned int align);
        boolean contextual_item_image_label(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long text, @FFMUnsigned int alignment);
        boolean contextual_item_image_text(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long text, int len, @FFMUnsigned int alignment);
        boolean contextual_item_symbol_label(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long text, @FFMUnsigned int alignment);
        boolean contextual_item_symbol_text(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long text, int len, @FFMUnsigned int alignment);
        void contextual_close(@FFMPointer long ctx);
        void contextual_end(@FFMPointer long ctx);
        void tooltip(@FFMPointer long ctx, @FFMPointer long text);
        void tooltip_offset(@FFMPointer long ctx, @FFMPointer long text, @FFMUnsigned int position, @FFMByValue NkVec2.FFM offset);
        void do_tooltip(@FFMPointer long ctx, @FFMPointer long text, @FFMByValue NkRect.FFM bounds);
        void do_tooltip_delay(@FFMPointer long ctx, @FFMPointer long text, @FFMByValue NkRect.FFM bounds, @FFMPointer long timer);
        void do_tooltip_delay_clicked(@FFMPointer long ctx, @FFMPointer long text, @FFMByValue NkRect.FFM bounds, @FFMPointer long timer, @FFMPointer long clicked);
        boolean tooltip_begin(@FFMPointer long ctx, float width);
        boolean tooltip_begin_offset(@FFMPointer long ctx, float width, @FFMUnsigned int position, @FFMByValue NkVec2.FFM offset);
        void tooltip_end(@FFMPointer long ctx);
        void menubar_begin(@FFMPointer long ctx);
        void menubar_end(@FFMPointer long ctx);
        boolean menu_begin_text(@FFMPointer long ctx, @FFMPointer long text, int len, @FFMUnsigned int align, @FFMByValue NkVec2.FFM size);
        boolean menu_begin_label(@FFMPointer long ctx, @FFMPointer long text, @FFMUnsigned int align, @FFMByValue NkVec2.FFM size);
        boolean menu_begin_image(@FFMPointer long ctx, @FFMPointer long text, @FFMByValue NkImage.FFM img, @FFMByValue NkVec2.FFM size);
        boolean menu_begin_image_text(@FFMPointer long ctx, @FFMPointer long text, int len, @FFMUnsigned int align, @FFMByValue NkImage.FFM img, @FFMByValue NkVec2.FFM size);
        boolean menu_begin_image_label(@FFMPointer long ctx, @FFMPointer long text, @FFMUnsigned int align, @FFMByValue NkImage.FFM img, @FFMByValue NkVec2.FFM size);
        boolean menu_begin_symbol(@FFMPointer long ctx, @FFMPointer long text, @FFMUnsigned int symbol, @FFMByValue NkVec2.FFM size);
        boolean menu_begin_symbol_text(@FFMPointer long ctx, @FFMPointer long text, int len, @FFMUnsigned int align, @FFMUnsigned int symbol, @FFMByValue NkVec2.FFM size);
        boolean menu_begin_symbol_label(@FFMPointer long ctx, @FFMPointer long text, @FFMUnsigned int align, @FFMUnsigned int symbol, @FFMByValue NkVec2.FFM size);
        boolean menu_item_text(@FFMPointer long ctx, @FFMPointer long text, int len, @FFMUnsigned int align);
        boolean menu_item_label(@FFMPointer long ctx, @FFMPointer long text, @FFMUnsigned int alignment);
        boolean menu_item_image_label(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long text, @FFMUnsigned int alignment);
        boolean menu_item_image_text(@FFMPointer long ctx, @FFMByValue NkImage.FFM img, @FFMPointer long text, int len, @FFMUnsigned int alignment);
        boolean menu_item_symbol_text(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long text, int len, @FFMUnsigned int alignment);
        boolean menu_item_symbol_label(@FFMPointer long ctx, @FFMUnsigned int symbol, @FFMPointer long text, @FFMUnsigned int alignment);
        void menu_close(@FFMPointer long ctx);
        void menu_end(@FFMPointer long ctx);
        int convert(@FFMPointer long ctx, @FFMPointer long cmds, @FFMPointer long vertices, @FFMPointer long elements, @FFMPointer long config);
        void input_begin(@FFMPointer long ctx);
        void input_motion(@FFMPointer long ctx, int x, int y);
        void input_key(@FFMPointer long ctx, @FFMUnsigned int key, boolean down);
        void input_button(@FFMPointer long ctx, @FFMUnsigned int id, int x, int y, boolean down);
        void input_scroll(@FFMPointer long ctx, @FFMByValue NkVec2.FFM val);
        void input_char(@FFMPointer long ctx, @FFMCChar byte c);
        void input_glyph(@FFMPointer long ctx, @FFMPointer long glyph);
        void input_unicode(@FFMPointer long ctx, @FFMUnsigned int unicode);
        void input_end(@FFMPointer long ctx);
        void style_default(@FFMPointer long ctx);
        void style_from_table(@FFMPointer long ctx, @FFMPointer long table);
        void style_load_cursor(@FFMPointer long ctx, @FFMUnsigned int style, @FFMPointer long cursor);
        void style_load_all_cursors(@FFMPointer long ctx, @FFMPointer long cursors);
        @FFMPointer long style_get_color_by_name(@FFMUnsigned int c);
        void style_set_font(@FFMPointer long ctx, @FFMPointer long font);
        boolean style_set_cursor(@FFMPointer long ctx, @FFMUnsigned int style);
        void style_show_cursor(@FFMPointer long ctx);
        void style_hide_cursor(@FFMPointer long ctx);
        boolean style_push_font(@FFMPointer long ctx, @FFMPointer long font);
        boolean style_push_float(@FFMPointer long ctx, @FFMPointer long address, float value);
        boolean style_push_vec2(@FFMPointer long ctx, @FFMPointer long address, @FFMByValue NkVec2.FFM value);
        boolean style_push_style_item(@FFMPointer long ctx, @FFMPointer long address, @FFMByValue NkStyleItem.FFM value);
        boolean style_push_flags(@FFMPointer long ctx, @FFMPointer long address, @FFMUnsigned int value);
        boolean style_push_color(@FFMPointer long ctx, @FFMPointer long address, @FFMByValue NkColor.FFM value);
        boolean style_pop_font(@FFMPointer long ctx);
        boolean style_pop_float(@FFMPointer long ctx);
        boolean style_pop_vec2(@FFMPointer long ctx);
        boolean style_pop_style_item(@FFMPointer long ctx);
        boolean style_pop_flags(@FFMPointer long ctx);
        boolean style_pop_color(@FFMPointer long ctx);
        @FFMByValue NkRect.FFM widget_bounds(SegmentAllocator __allocator, @FFMPointer long ctx);
        @FFMByValue NkVec2.FFM widget_position(SegmentAllocator __allocator, @FFMPointer long ctx);
        @FFMByValue NkVec2.FFM widget_size(SegmentAllocator __allocator, @FFMPointer long ctx);
        float widget_width(@FFMPointer long ctx);
        float widget_height(@FFMPointer long ctx);
        boolean widget_is_hovered(@FFMPointer long ctx);
        boolean widget_is_mouse_clicked(@FFMPointer long ctx, @FFMUnsigned int btn);
        boolean widget_has_mouse_click_down(@FFMPointer long ctx, @FFMUnsigned int btn, boolean down);
        void spacing(@FFMPointer long ctx, int cols);
        void widget_disable_begin(@FFMPointer long ctx);
        void widget_disable_end(@FFMPointer long ctx);
        int widget(@FFMPointer long bounds, @FFMPointer long ctx);
        @FFMByValue NkColor.FFM rgb(SegmentAllocator __allocator, int r, int g, int b);
        @FFMByValue NkColor.FFM rgb_iv(SegmentAllocator __allocator, @FFMPointer long rgb);
        @FFMByValue NkColor.FFM rgb_bv(SegmentAllocator __allocator, @FFMPointer long rgb);
        @FFMByValue NkColor.FFM rgb_f(SegmentAllocator __allocator, float r, float g, float b);
        @FFMByValue NkColor.FFM rgb_fv(SegmentAllocator __allocator, @FFMPointer long rgb);
        @FFMByValue NkColor.FFM rgb_cf(SegmentAllocator __allocator, @FFMByValue NkColorf.FFM c);
        @FFMByValue NkColor.FFM rgb_hex(SegmentAllocator __allocator, @FFMPointer long rgb);
        @FFMByValue NkColor.FFM rgb_factor(SegmentAllocator __allocator, @FFMByValue NkColor.FFM col, float factor);
        @FFMByValue NkColor.FFM rgba(SegmentAllocator __allocator, int r, int g, int b, int a);
        @FFMByValue NkColor.FFM rgba_u32(SegmentAllocator __allocator, @FFMUnsigned int in);
        @FFMByValue NkColor.FFM rgba_iv(SegmentAllocator __allocator, @FFMPointer long rgba);
        @FFMByValue NkColor.FFM rgba_bv(SegmentAllocator __allocator, @FFMPointer long rgba);
        @FFMByValue NkColor.FFM rgba_f(SegmentAllocator __allocator, float r, float g, float b, float a);
        @FFMByValue NkColor.FFM rgba_fv(SegmentAllocator __allocator, @FFMPointer long rgba);
        @FFMByValue NkColor.FFM rgba_cf(SegmentAllocator __allocator, @FFMByValue NkColorf.FFM c);
        @FFMByValue NkColor.FFM rgba_hex(SegmentAllocator __allocator, @FFMPointer long rgba);
        @FFMByValue NkColorf.FFM hsva_colorf(SegmentAllocator __allocator, float h, float s, float v, float a);
        @FFMByValue NkColorf.FFM hsva_colorfv(SegmentAllocator __allocator, @FFMPointer long c);
        void colorf_hsva_f(@FFMPointer long out_h, @FFMPointer long out_s, @FFMPointer long out_v, @FFMPointer long out_a, @FFMByValue NkColorf.FFM in);
        void colorf_hsva_fv(@FFMPointer long hsva, @FFMByValue NkColorf.FFM in);
        @FFMByValue NkColor.FFM hsv(SegmentAllocator __allocator, int h, int s, int v);
        @FFMByValue NkColor.FFM hsv_iv(SegmentAllocator __allocator, @FFMPointer long hsv);
        @FFMByValue NkColor.FFM hsv_bv(SegmentAllocator __allocator, @FFMPointer long hsv);
        @FFMByValue NkColor.FFM hsv_f(SegmentAllocator __allocator, float h, float s, float v);
        @FFMByValue NkColor.FFM hsv_fv(SegmentAllocator __allocator, @FFMPointer long hsv);
        @FFMByValue NkColor.FFM hsva(SegmentAllocator __allocator, int h, int s, int v, int a);
        @FFMByValue NkColor.FFM hsva_iv(SegmentAllocator __allocator, @FFMPointer long hsva);
        @FFMByValue NkColor.FFM hsva_bv(SegmentAllocator __allocator, @FFMPointer long hsva);
        @FFMByValue NkColor.FFM hsva_f(SegmentAllocator __allocator, float h, float s, float v, float a);
        @FFMByValue NkColor.FFM hsva_fv(SegmentAllocator __allocator, @FFMPointer long hsva);
        void color_f(@FFMPointer long r, @FFMPointer long g, @FFMPointer long b, @FFMPointer long a, @FFMByValue NkColor.FFM color);
        void color_fv(@FFMPointer long rgba_out, @FFMByValue NkColor.FFM color);
        @FFMByValue NkColorf.FFM color_cf(SegmentAllocator __allocator, @FFMByValue NkColor.FFM color);
        void color_d(@FFMPointer long r, @FFMPointer long g, @FFMPointer long b, @FFMPointer long a, @FFMByValue NkColor.FFM color);
        void color_dv(@FFMPointer long rgba_out, @FFMByValue NkColor.FFM color);
        int color_u32(@FFMByValue NkColor.FFM color);
        void color_hex_rgba(@FFMPointer long output, @FFMByValue NkColor.FFM color);
        void color_hex_rgb(@FFMPointer long output, @FFMByValue NkColor.FFM color);
        void color_hsv_i(@FFMPointer long out_h, @FFMPointer long out_s, @FFMPointer long out_v, @FFMByValue NkColor.FFM color);
        void color_hsv_b(@FFMPointer long out_h, @FFMPointer long out_s, @FFMPointer long out_v, @FFMByValue NkColor.FFM color);
        void color_hsv_iv(@FFMPointer long hsv_out, @FFMByValue NkColor.FFM color);
        void color_hsv_bv(@FFMPointer long hsv_out, @FFMByValue NkColor.FFM color);
        void color_hsv_f(@FFMPointer long out_h, @FFMPointer long out_s, @FFMPointer long out_v, @FFMByValue NkColor.FFM color);
        void color_hsv_fv(@FFMPointer long hsv_out, @FFMByValue NkColor.FFM color);
        void color_hsva_i(@FFMPointer long h, @FFMPointer long s, @FFMPointer long v, @FFMPointer long a, @FFMByValue NkColor.FFM color);
        void color_hsva_b(@FFMPointer long h, @FFMPointer long s, @FFMPointer long v, @FFMPointer long a, @FFMByValue NkColor.FFM color);
        void color_hsva_iv(@FFMPointer long hsva_out, @FFMByValue NkColor.FFM color);
        void color_hsva_bv(@FFMPointer long hsva_out, @FFMByValue NkColor.FFM color);
        void color_hsva_f(@FFMPointer long out_h, @FFMPointer long out_s, @FFMPointer long out_v, @FFMPointer long out_a, @FFMByValue NkColor.FFM color);
        void color_hsva_fv(@FFMPointer long hsva_out, @FFMByValue NkColor.FFM color);
        @FFMByValue NkHandle.FFM handle_ptr(SegmentAllocator __allocator, @FFMPointer long ptr);
        @FFMByValue NkHandle.FFM handle_id(SegmentAllocator __allocator, int id);
        @FFMByValue NkImage.FFM image_handle(SegmentAllocator __allocator, @FFMByValue NkHandle.FFM handle);
        @FFMByValue NkImage.FFM image_ptr(SegmentAllocator __allocator, @FFMPointer long ptr);
        @FFMByValue NkImage.FFM image_id(SegmentAllocator __allocator, int id);
        boolean image_is_subimage(@FFMPointer long img);
        @FFMByValue NkImage.FFM subimage_ptr(SegmentAllocator __allocator, @FFMPointer long ptr, @FFMUnsigned short w, @FFMUnsigned short h, @FFMByValue NkRect.FFM sub_region);
        @FFMByValue NkImage.FFM subimage_id(SegmentAllocator __allocator, int id, @FFMUnsigned short w, @FFMUnsigned short h, @FFMByValue NkRect.FFM sub_region);
        @FFMByValue NkImage.FFM subimage_handle(SegmentAllocator __allocator, @FFMByValue NkHandle.FFM handle, @FFMUnsigned short w, @FFMUnsigned short h, @FFMByValue NkRect.FFM sub_region);
        @FFMByValue NkNineSlice.FFM nine_slice_handle(SegmentAllocator __allocator, @FFMByValue NkHandle.FFM handle, @FFMUnsigned short l, @FFMUnsigned short t, @FFMUnsigned short r, @FFMUnsigned short b);
        @FFMByValue NkNineSlice.FFM nine_slice_ptr(SegmentAllocator __allocator, @FFMPointer long ptr, @FFMUnsigned short l, @FFMUnsigned short t, @FFMUnsigned short r, @FFMUnsigned short b);
        @FFMByValue NkNineSlice.FFM nine_slice_id(SegmentAllocator __allocator, int id, @FFMUnsigned short l, @FFMUnsigned short t, @FFMUnsigned short r, @FFMUnsigned short b);
        @FFMBooleanInt boolean nine_slice_is_sub9slice(@FFMPointer long img);
        @FFMByValue NkNineSlice.FFM sub9slice_ptr(SegmentAllocator __allocator, @FFMPointer long ptr, @FFMUnsigned short w, @FFMUnsigned short h, @FFMByValue NkRect.FFM sub_region, @FFMUnsigned short l, @FFMUnsigned short t, @FFMUnsigned short r, @FFMUnsigned short b);
        @FFMByValue NkNineSlice.FFM sub9slice_id(SegmentAllocator __allocator, int id, @FFMUnsigned short w, @FFMUnsigned short h, @FFMByValue NkRect.FFM sub_region, @FFMUnsigned short l, @FFMUnsigned short t, @FFMUnsigned short r, @FFMUnsigned short b);
        @FFMByValue NkNineSlice.FFM sub9slice_handle(SegmentAllocator __allocator, @FFMByValue NkHandle.FFM handle, @FFMUnsigned short w, @FFMUnsigned short h, @FFMByValue NkRect.FFM sub_region, @FFMUnsigned short l, @FFMUnsigned short t, @FFMUnsigned short r, @FFMUnsigned short b);
        int murmur_hash(@FFMPointer long key, int len, @FFMUnsigned int seed);
        void triangle_from_direction(@FFMPointer long result, @FFMByValue NkRect.FFM r, float pad_x, float pad_y, @FFMUnsigned int direction);
        @FFMByValue NkVec2.FFM vec2(SegmentAllocator __allocator, float x, float y);
        @FFMByValue NkVec2.FFM vec2i(SegmentAllocator __allocator, int x, int y);
        @FFMByValue NkVec2.FFM vec2v(SegmentAllocator __allocator, @FFMPointer long xy);
        @FFMByValue NkVec2.FFM vec2iv(SegmentAllocator __allocator, @FFMPointer long xy);
        @FFMByValue NkRect.FFM get_null_rect(SegmentAllocator __allocator);
        @FFMByValue NkRect.FFM rect(SegmentAllocator __allocator, float x, float y, float w, float h);
        @FFMByValue NkRect.FFM recti(SegmentAllocator __allocator, int x, int y, int w, int h);
        @FFMByValue NkRect.FFM recta(SegmentAllocator __allocator, @FFMByValue NkVec2.FFM pos, @FFMByValue NkVec2.FFM size);
        @FFMByValue NkRect.FFM rectv(SegmentAllocator __allocator, @FFMPointer long xywh);
        @FFMByValue NkRect.FFM rectiv(SegmentAllocator __allocator, @FFMPointer long xywh);
        @FFMByValue NkVec2.FFM rect_pos(SegmentAllocator __allocator, @FFMByValue NkRect.FFM r);
        @FFMByValue NkVec2.FFM rect_size(SegmentAllocator __allocator, @FFMByValue NkRect.FFM r);
        int strlen(@FFMPointer long str);
        int stricmp(@FFMPointer long s1, @FFMPointer long s2);
        int stricmpn(@FFMPointer long s1, @FFMPointer long s2, int n);
        int strtoi(@FFMPointer long str, @FFMPointer long endptr);
        float strtof(@FFMPointer long str, @FFMPointer long endptr);
        @FFMBooleanInt boolean strfilter(@FFMPointer long str, @FFMPointer long regexp);
        @FFMBooleanInt boolean strmatch_fuzzy_string(@FFMPointer long str, @FFMPointer long pattern, @FFMPointer long out_score);
        int strmatch_fuzzy_text(@FFMPointer long txt, int txt_len, @FFMPointer long pattern, @FFMPointer long out_score);
        int utf_decode(@FFMPointer long c, @FFMPointer long u, int clen);
        int utf_encode(@FFMUnsigned int u, @FFMPointer long c, int clen);
        int utf_len(@FFMPointer long str, int byte_len);
        @FFMPointer long utf_at(@FFMPointer long buffer, int length, int index, @FFMPointer long unicode, @FFMPointer long len);
        void buffer_init(@FFMPointer long buffer, @FFMPointer long allocator, long size);
        void buffer_init_fixed(@FFMPointer long buffer, @FFMPointer long memory, long size);
        void buffer_info(@FFMPointer long status, @FFMPointer long buffer);
        void buffer_push(@FFMPointer long buffer, @FFMUnsigned int type, @FFMPointer long memory, long size, long align);
        void buffer_mark(@FFMPointer long buffer, @FFMUnsigned int type);
        void buffer_reset(@FFMPointer long buffer, @FFMUnsigned int type);
        void buffer_clear(@FFMPointer long buffer);
        void buffer_free(@FFMPointer long buffer);
        @FFMPointer long buffer_memory(@FFMPointer long buffer);
        @FFMPointer long buffer_memory_const(@FFMPointer long buffer);
        long buffer_total(@FFMPointer long buffer);
        void str_init(@FFMPointer long str, @FFMPointer long allocator, long size);
        void str_init_fixed(@FFMPointer long str, @FFMPointer long memory, long size);
        void str_clear(@FFMPointer long str);
        void str_free(@FFMPointer long str);
        int str_append_text_char(@FFMPointer long s, @FFMPointer long str, int len);
        int str_append_str_char(@FFMPointer long s, @FFMPointer long str);
        int str_append_text_utf8(@FFMPointer long s, @FFMPointer long str, int len);
        int str_append_str_utf8(@FFMPointer long s, @FFMPointer long str);
        int str_append_text_runes(@FFMPointer long s, @FFMPointer long runes, int len);
        int str_append_str_runes(@FFMPointer long s, @FFMPointer long runes);
        int str_insert_at_char(@FFMPointer long s, int pos, @FFMPointer long str, int len);
        int str_insert_at_rune(@FFMPointer long s, int pos, @FFMPointer long str, int len);
        int str_insert_text_char(@FFMPointer long s, int pos, @FFMPointer long str, int len);
        int str_insert_str_char(@FFMPointer long s, int pos, @FFMPointer long str);
        int str_insert_text_utf8(@FFMPointer long s, int pos, @FFMPointer long str, int len);
        int str_insert_str_utf8(@FFMPointer long s, int pos, @FFMPointer long str);
        int str_insert_text_runes(@FFMPointer long s, int pos, @FFMPointer long runes, int len);
        int str_insert_str_runes(@FFMPointer long s, int pos, @FFMPointer long runes);
        void str_remove_chars(@FFMPointer long s, int len);
        void str_remove_runes(@FFMPointer long str, int len);
        void str_delete_chars(@FFMPointer long s, int pos, int len);
        void str_delete_runes(@FFMPointer long s, int pos, int len);
        @FFMPointer long str_at_char(@FFMPointer long s, int pos);
        @FFMPointer long str_at_rune(@FFMPointer long s, int pos, @FFMPointer long unicode, @FFMPointer long len);
        int str_rune_at(@FFMPointer long s, int pos);
        @FFMPointer long str_at_char_const(@FFMPointer long s, int pos);
        @FFMPointer long str_at_const(@FFMPointer long s, int pos, @FFMPointer long unicode, @FFMPointer long len);
        @FFMPointer long str_get(@FFMPointer long s);
        @FFMPointer long str_get_const(@FFMPointer long s);
        int str_len(@FFMPointer long s);
        int str_len_char(@FFMPointer long s);
        boolean filter_default(@FFMPointer long edit, @FFMUnsigned int unicode);
        boolean filter_ascii(@FFMPointer long edit, @FFMUnsigned int unicode);
        boolean filter_float(@FFMPointer long edit, @FFMUnsigned int unicode);
        boolean filter_decimal(@FFMPointer long edit, @FFMUnsigned int unicode);
        boolean filter_hex(@FFMPointer long edit, @FFMUnsigned int unicode);
        boolean filter_oct(@FFMPointer long edit, @FFMUnsigned int unicode);
        boolean filter_binary(@FFMPointer long edit, @FFMUnsigned int unicode);
        void textedit_init(@FFMPointer long box, @FFMPointer long allocator, long size);
        void textedit_init_fixed(@FFMPointer long box, @FFMPointer long memory, long size);
        void textedit_free(@FFMPointer long box);
        void textedit_text(@FFMPointer long box, @FFMPointer long text, int total_len);
        void textedit_delete(@FFMPointer long box, int where, int len);
        void textedit_delete_selection(@FFMPointer long box);
        void textedit_select_all(@FFMPointer long box);
        boolean textedit_cut(@FFMPointer long box);
        boolean textedit_paste(@FFMPointer long box, @FFMPointer long ctext, int len);
        void textedit_undo(@FFMPointer long box);
        void textedit_redo(@FFMPointer long box);
        void stroke_line(@FFMPointer long b, float x0, float y0, float x1, float y1, float line_thickness, @FFMByValue NkColor.FFM color);
        void stroke_curve(@FFMPointer long b, float ax, float ay, float ctrl0x, float ctrl0y, float ctrl1x, float ctrl1y, float bx, float by, float line_thickness, @FFMByValue NkColor.FFM color);
        void stroke_rect(@FFMPointer long b, @FFMByValue NkRect.FFM rect, float rounding, float line_thickness, @FFMByValue NkColor.FFM color);
        void stroke_circle(@FFMPointer long b, @FFMByValue NkRect.FFM rect, float line_thickness, @FFMByValue NkColor.FFM color);
        void stroke_arc(@FFMPointer long b, float cx, float cy, float radius, float a_min, float a_max, float line_thickness, @FFMByValue NkColor.FFM color);
        void stroke_triangle(@FFMPointer long b, float x0, float y0, float x1, float y1, float x2, float y2, float line_thichness, @FFMByValue NkColor.FFM color);
        void stroke_polyline(@FFMPointer long b, @FFMPointer long points, int point_count, float line_thickness, @FFMByValue NkColor.FFM col);
        void stroke_polygon(@FFMPointer long b, @FFMPointer long points, int point_count, float line_thickness, @FFMByValue NkColor.FFM color);
        void fill_rect(@FFMPointer long b, @FFMByValue NkRect.FFM rect, float rounding, @FFMByValue NkColor.FFM color);
        void fill_rect_multi_color(@FFMPointer long b, @FFMByValue NkRect.FFM rect, @FFMByValue NkColor.FFM left, @FFMByValue NkColor.FFM top, @FFMByValue NkColor.FFM right, @FFMByValue NkColor.FFM bottom);
        void fill_circle(@FFMPointer long b, @FFMByValue NkRect.FFM rect, @FFMByValue NkColor.FFM color);
        void fill_arc(@FFMPointer long b, float cx, float cy, float radius, float a_min, float a_max, @FFMByValue NkColor.FFM color);
        void fill_triangle(@FFMPointer long b, float x0, float y0, float x1, float y1, float x2, float y2, @FFMByValue NkColor.FFM color);
        void fill_polygon(@FFMPointer long b, @FFMPointer long points, int point_count, @FFMByValue NkColor.FFM color);
        void draw_image(@FFMPointer long b, @FFMByValue NkRect.FFM rect, @FFMPointer long img, @FFMByValue NkColor.FFM color);
        void draw_nine_slice(@FFMPointer long b, @FFMByValue NkRect.FFM rect, @FFMPointer long slc, @FFMByValue NkColor.FFM color);
        void draw_text(@FFMPointer long b, @FFMByValue NkRect.FFM rect, @FFMPointer long string, int length, @FFMPointer long font, @FFMByValue NkColor.FFM bg, @FFMByValue NkColor.FFM fg);
        void push_scissor(@FFMPointer long b, @FFMByValue NkRect.FFM rect);
        void push_custom(@FFMPointer long b, @FFMByValue NkRect.FFM rect, @FFMPointer long callback, @FFMByValue NkHandle.FFM usr);
        @FFMPointer long _next(@FFMPointer long ctx, @FFMPointer long cmd);
        @FFMPointer long _begin(@FFMPointer long ctx);
        boolean input_has_mouse_click(@FFMPointer long i, @FFMUnsigned int id);
        boolean input_has_mouse_click_in_rect(@FFMPointer long i, @FFMUnsigned int id, @FFMByValue NkRect.FFM rect);
        boolean input_has_mouse_click_in_button_rect(@FFMPointer long i, @FFMUnsigned int id, @FFMByValue NkRect.FFM rect);
        boolean input_has_mouse_click_down_in_rect(@FFMPointer long i, @FFMUnsigned int id, @FFMByValue NkRect.FFM rect, boolean down);
        boolean input_is_mouse_click_in_rect(@FFMPointer long i, @FFMUnsigned int id, @FFMByValue NkRect.FFM rect);
        boolean input_is_mouse_click_down_in_rect(@FFMPointer long i, @FFMUnsigned int id, @FFMByValue NkRect.FFM b, boolean down);
        boolean input_any_mouse_click_in_rect(@FFMPointer long i, @FFMByValue NkRect.FFM rect);
        boolean input_is_mouse_prev_hovering_rect(@FFMPointer long i, @FFMByValue NkRect.FFM rect);
        boolean input_is_mouse_hovering_rect(@FFMPointer long i, @FFMByValue NkRect.FFM rect);
        boolean input_is_mouse_hovering_still_rect(@FFMPointer long i, @FFMByValue NkRect.FFM rect);
        boolean input_is_mouse_hovering_delay_rect(@FFMPointer long ctx, @FFMByValue NkRect.FFM rect, @FFMPointer long timer, float delay);
        boolean input_is_mouse_hovering_still_delay_rect(@FFMPointer long ctx, @FFMByValue NkRect.FFM rect, @FFMPointer long timer, float delay);
        boolean input_is_mouse_hovering_still_delay_clicked_rect(@FFMPointer long ctx, @FFMByValue NkRect.FFM rect, @FFMPointer long timer, float delay, @FFMPointer long clicked);
        boolean input_is_mouse_moved(@FFMPointer long i);
        boolean input_mouse_clicked(@FFMPointer long i, @FFMUnsigned int id, @FFMByValue NkRect.FFM rect);
        boolean input_is_mouse_down(@FFMPointer long i, @FFMUnsigned int id);
        boolean input_is_mouse_pressed(@FFMPointer long i, @FFMUnsigned int id);
        boolean input_is_mouse_released(@FFMPointer long i, @FFMUnsigned int id);
        boolean input_is_key_pressed(@FFMPointer long i, @FFMUnsigned int key);
        boolean input_is_key_released(@FFMPointer long i, @FFMUnsigned int key);
        boolean input_is_key_down(@FFMPointer long i, @FFMUnsigned int key);
        void draw_list_init(@FFMPointer long list);
        void draw_list_setup(@FFMPointer long canvas, @FFMPointer long config, @FFMPointer long cmds, @FFMPointer long vertices, @FFMPointer long elements, @FFMUnsigned int line_aa, @FFMUnsigned int shape_aa);
        @FFMPointer long _draw_list_begin(@FFMPointer long list, @FFMPointer long buffer);
        @FFMPointer long _draw_list_next(@FFMPointer long cmd, @FFMPointer long buffer, @FFMPointer long list);
        @FFMPointer long _draw_begin(@FFMPointer long ctx, @FFMPointer long buffer);
        @FFMPointer long _draw_end(@FFMPointer long ctx, @FFMPointer long buffer);
        @FFMPointer long _draw_next(@FFMPointer long cmd, @FFMPointer long buffer, @FFMPointer long ctx);
        void draw_list_path_clear(@FFMPointer long list);
        void draw_list_path_line_to(@FFMPointer long list, @FFMByValue NkVec2.FFM pos);
        void draw_list_path_arc_to_fast(@FFMPointer long list, @FFMByValue NkVec2.FFM center, float radius, int a_min, int a_max);
        void draw_list_path_arc_to(@FFMPointer long list, @FFMByValue NkVec2.FFM center, float radius, float a_min, float a_max, @FFMUnsigned int segments);
        void draw_list_path_rect_to(@FFMPointer long list, @FFMByValue NkVec2.FFM a, @FFMByValue NkVec2.FFM b, float rounding);
        void draw_list_path_curve_to(@FFMPointer long list, @FFMByValue NkVec2.FFM p2, @FFMByValue NkVec2.FFM p3, @FFMByValue NkVec2.FFM p4, @FFMUnsigned int num_segments);
        void draw_list_path_fill(@FFMPointer long list, @FFMByValue NkColor.FFM color);
        void draw_list_path_stroke(@FFMPointer long list, @FFMByValue NkColor.FFM color, @FFMUnsigned int closed, float thickness);
        void draw_list_stroke_line(@FFMPointer long list, @FFMByValue NkVec2.FFM a, @FFMByValue NkVec2.FFM b, @FFMByValue NkColor.FFM color, float thickness);
        void draw_list_stroke_rect(@FFMPointer long list, @FFMByValue NkRect.FFM rect, @FFMByValue NkColor.FFM color, float rounding, float thickness);
        void draw_list_stroke_triangle(@FFMPointer long list, @FFMByValue NkVec2.FFM a, @FFMByValue NkVec2.FFM b, @FFMByValue NkVec2.FFM c, @FFMByValue NkColor.FFM color, float thickness);
        void draw_list_stroke_circle(@FFMPointer long list, @FFMByValue NkVec2.FFM center, float radius, @FFMByValue NkColor.FFM color, @FFMUnsigned int segs, float thickness);
        void draw_list_stroke_curve(@FFMPointer long list, @FFMByValue NkVec2.FFM p0, @FFMByValue NkVec2.FFM cp0, @FFMByValue NkVec2.FFM cp1, @FFMByValue NkVec2.FFM p1, @FFMByValue NkColor.FFM color, @FFMUnsigned int segments, float thickness);
        void draw_list_stroke_poly_line(@FFMPointer long list, @FFMPointer long pnts, @FFMUnsigned int cnt, @FFMByValue NkColor.FFM color, @FFMUnsigned int closed, float thickness, @FFMUnsigned int aliasing);
        void draw_list_fill_rect(@FFMPointer long list, @FFMByValue NkRect.FFM rect, @FFMByValue NkColor.FFM color, float rounding);
        void draw_list_fill_rect_multi_color(@FFMPointer long list, @FFMByValue NkRect.FFM rect, @FFMByValue NkColor.FFM left, @FFMByValue NkColor.FFM top, @FFMByValue NkColor.FFM right, @FFMByValue NkColor.FFM bottom);
        void draw_list_fill_triangle(@FFMPointer long list, @FFMByValue NkVec2.FFM a, @FFMByValue NkVec2.FFM b, @FFMByValue NkVec2.FFM c, @FFMByValue NkColor.FFM color);
        void draw_list_fill_circle(@FFMPointer long list, @FFMByValue NkVec2.FFM center, float radius, @FFMByValue NkColor.FFM col, @FFMUnsigned int segs);
        void draw_list_fill_poly_convex(@FFMPointer long list, @FFMPointer long points, @FFMUnsigned int count, @FFMByValue NkColor.FFM color, @FFMUnsigned int aliasing);
        void draw_list_add_image(@FFMPointer long list, @FFMByValue NkImage.FFM texture, @FFMByValue NkRect.FFM rect, @FFMByValue NkColor.FFM color);
        void draw_list_add_text(@FFMPointer long list, @FFMPointer long font, @FFMByValue NkRect.FFM rect, @FFMPointer long text, int len, float font_height, @FFMByValue NkColor.FFM color);
        void draw_list_push_userdata(@FFMPointer long list, @FFMByValue NkHandle.FFM userdata);
        @FFMByValue NkStyleItem.FFM style_item_color(SegmentAllocator __allocator, @FFMByValue NkColor.FFM color);
        @FFMByValue NkStyleItem.FFM style_item_image(SegmentAllocator __allocator, @FFMByValue NkImage.FFM img);
        @FFMByValue NkStyleItem.FFM style_item_nine_slice(SegmentAllocator __allocator, @FFMByValue NkNineSlice.FFM slice);
        @FFMByValue NkStyleItem.FFM style_item_hide(SegmentAllocator __allocator);
        @FFMPointer long font_default_glyph_ranges();
        @FFMPointer long font_chinese_glyph_ranges();
        @FFMPointer long font_cyrillic_glyph_ranges();
        @FFMPointer long font_korean_glyph_ranges();
        void font_atlas_init(@FFMPointer long atlas, @FFMPointer long alloc);
        void font_atlas_init_custom(@FFMPointer long atlas, @FFMPointer long persistent, @FFMPointer long transient_);
        void font_atlas_begin(@FFMPointer long atlas);
        @FFMByValue NkFontConfig.FFM font_config(SegmentAllocator __allocator, float pixel_height);
        @FFMPointer long font_atlas_add(@FFMPointer long atlas, @FFMPointer long config);
        @FFMPointer long font_atlas_add_default(@FFMPointer long atlas, float height, @FFMNullable @FFMPointer long config);
        @FFMPointer long font_atlas_add_from_memory(@FFMPointer long atlas, @FFMPointer long memory, long size, float height, @FFMNullable @FFMPointer long config);
        @FFMPointer long font_atlas_add_from_file(@FFMPointer long atlas, @FFMPointer long file_path, float height, @FFMNullable @FFMPointer long config);
        @FFMPointer long font_atlas_add_compressed(@FFMPointer long atlas, @FFMPointer long memory, long size, float height, @FFMNullable @FFMPointer long config);
        @FFMPointer long font_atlas_add_compressed_base85(@FFMPointer long atlas, @FFMPointer long data, float height, @FFMNullable @FFMPointer long config);
        @FFMPointer long font_atlas_bake(@FFMPointer long atlas, @FFMPointer long width, @FFMPointer long height, @FFMUnsigned int fmt);
        void font_atlas_end(@FFMPointer long atlas, @FFMByValue NkHandle.FFM tex, @FFMNullable @FFMPointer long tex_null);
        @FFMPointer long font_find_glyph(@FFMPointer long font, @FFMUnsigned int unicode);
        void font_atlas_cleanup(@FFMPointer long atlas);
        void font_atlas_clear(@FFMPointer long atlas);
    }

    /** Returns the nuklear {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return NUKLEAR;
    }

    public static final int
        NK_UTF_INVALID       = 0xFFFD,
        NK_UTF_SIZE          = 4,
        NK_INPUT_MAX         = 16,
        NK_MAX_NUMBER_BUFFER = 64;

    public static final float
        NK_UNDEFINED                = -1.0f,
        NK_SCROLLBAR_HIDING_TIMEOUT = 4.0f,
        NK_WIDGET_DISABLED_FACTOR   = 0.5f;

    public static final int
        NK_TEXTEDIT_UNDOSTATECOUNT         = 99,
        NK_TEXTEDIT_UNDOCHARCOUNT          = 999,
        NK_MAX_LAYOUT_ROW_TEMPLATE_COLUMNS = 16,
        NK_CHART_MAX_SLOT                  = 4,
        NK_WINDOW_MAX_NAME                 = 64,
        NK_BUTTON_BEHAVIOR_STACK_SIZE      = 8,
        NK_FONT_STACK_SIZE                 = 8,
        NK_STYLE_ITEM_STACK_SIZE           = 16,
        NK_FLOAT_STACK_SIZE                = 32,
        NK_VECTOR_STACK_SIZE               = 16,
        NK_FLAGS_STACK_SIZE                = 32,
        NK_COLOR_STACK_SIZE                = 32;

    public static final int
        nk_false = 0,
        nk_true  = 1;

    public static final int
        NK_UP    = 0,
        NK_RIGHT = 1,
        NK_DOWN  = 2,
        NK_LEFT  = 3;

    public static final int
        NK_BUTTON_DEFAULT  = 0,
        NK_BUTTON_REPEATER = 1;

    public static final int
        NK_LINK_UNDERLINE_NONE   = 0,
        NK_LINK_UNDERLINE_HOVER  = 1,
        NK_LINK_UNDERLINE_ALWAYS = 2;

    public static final int
        NK_FIXED      = nk_false,
        NK_MODIFIABLE = nk_true;

    public static final int
        NK_VERTICAL   = 0,
        NK_HORIZONTAL = 1;

    public static final int
        NK_MINIMIZED = nk_false,
        NK_MAXIMIZED = nk_true;

    public static final int
        NK_HIDDEN = nk_false,
        NK_SHOWN  = nk_true;

    public static final int
        NK_CHART_LINES  = 0,
        NK_CHART_COLUMN = 1,
        NK_CHART_MAX    = 2;

    public static final int
        NK_CHART_HOVERING = 0x1,
        NK_CHART_CLICKED  = 0x2;

    public static final int
        NK_RGB  = 0,
        NK_RGBA = 1;

    public static final int
        NK_POPUP_STATIC  = 0,
        NK_POPUP_DYNAMIC = 1;

    public static final int
        NK_DYNAMIC = 0,
        NK_STATIC  = 1;

    public static final int
        NK_TREE_NODE = 0,
        NK_TREE_TAB  = 1;

    public static final int
        NK_ANTI_ALIASING_OFF = 0,
        NK_ANTI_ALIASING_ON  = 1;

    public static final int
        NK_CONVERT_SUCCESS             = 0x0,
        NK_CONVERT_INVALID_PARAM       = 0x1,
        NK_CONVERT_COMMAND_BUFFER_FULL = 1 << 1,
        NK_CONVERT_VERTEX_BUFFER_FULL  = 1 << 2,
        NK_CONVERT_ELEMENT_BUFFER_FULL = 1 << 3;

    public static final int
        NK_TOP_LEFT      = 0,
        NK_TOP_CENTER    = 1,
        NK_TOP_RIGHT     = 2,
        NK_MIDDLE_LEFT   = 3,
        NK_MIDDLE_CENTER = 4,
        NK_MIDDLE_RIGHT  = 5,
        NK_BOTTOM_LEFT   = 6,
        NK_BOTTOM_CENTER = 7,
        NK_BOTTOM_RIGHT  = 8;

    public static final int
        NK_SYMBOL_NONE                   = 0,
        NK_SYMBOL_X                      = 1,
        NK_SYMBOL_UNDERSCORE             = 2,
        NK_SYMBOL_CIRCLE_SOLID           = 3,
        NK_SYMBOL_CIRCLE_OUTLINE         = 4,
        NK_SYMBOL_RECT_SOLID             = 5,
        NK_SYMBOL_RECT_OUTLINE           = 6,
        NK_SYMBOL_TRIANGLE_UP            = 7,
        NK_SYMBOL_TRIANGLE_DOWN          = 8,
        NK_SYMBOL_TRIANGLE_LEFT          = 9,
        NK_SYMBOL_TRIANGLE_RIGHT         = 10,
        NK_SYMBOL_PLUS                   = 11,
        NK_SYMBOL_MINUS                  = 12,
        NK_SYMBOL_TRIANGLE_UP_OUTLINE    = 13,
        NK_SYMBOL_TRIANGLE_DOWN_OUTLINE  = 14,
        NK_SYMBOL_TRIANGLE_LEFT_OUTLINE  = 15,
        NK_SYMBOL_TRIANGLE_RIGHT_OUTLINE = 16,
        NK_SYMBOL_CHEVRON_UP             = 17,
        NK_SYMBOL_CHEVRON_RIGHT          = 18,
        NK_SYMBOL_CHEVRON_DOWN           = 19,
        NK_SYMBOL_CHEVRON_LEFT           = 20,
        NK_SYMBOL_HAMBURGER              = 21,
        NK_SYMBOL_MAX                    = 22;

    public static final int
        NK_KEY_NONE              = 0,
        NK_KEY_SHIFT             = 1,
        NK_KEY_CTRL              = 2,
        NK_KEY_DEL               = 3,
        NK_KEY_ENTER             = 4,
        NK_KEY_TAB               = 5,
        NK_KEY_BACKSPACE         = 6,
        NK_KEY_COPY              = 7,
        NK_KEY_CUT               = 8,
        NK_KEY_PASTE             = 9,
        NK_KEY_UP                = 10,
        NK_KEY_DOWN              = 11,
        NK_KEY_LEFT              = 12,
        NK_KEY_RIGHT             = 13,
        NK_KEY_TEXT_INSERT_MODE  = 14,
        NK_KEY_TEXT_REPLACE_MODE = 15,
        NK_KEY_TEXT_RESET_MODE   = 16,
        NK_KEY_TEXT_LINE_START   = 17,
        NK_KEY_TEXT_LINE_END     = 18,
        NK_KEY_TEXT_START        = 19,
        NK_KEY_TEXT_END          = 20,
        NK_KEY_TEXT_UNDO         = 21,
        NK_KEY_TEXT_REDO         = 22,
        NK_KEY_TEXT_SELECT_ALL   = 23,
        NK_KEY_TEXT_WORD_LEFT    = 24,
        NK_KEY_TEXT_WORD_RIGHT   = 25,
        NK_KEY_SCROLL_START      = 26,
        NK_KEY_SCROLL_END        = 27,
        NK_KEY_SCROLL_DOWN       = 28,
        NK_KEY_SCROLL_UP         = 29,
        NK_KEY_ALT               = 30,
        NK_KEY_F1                = 31,
        NK_KEY_F2                = 32,
        NK_KEY_F3                = 33,
        NK_KEY_F4                = 34,
        NK_KEY_F5                = 35,
        NK_KEY_F6                = 36,
        NK_KEY_F7                = 37,
        NK_KEY_F8                = 38,
        NK_KEY_F9                = 39,
        NK_KEY_F10               = 40,
        NK_KEY_F11               = 41,
        NK_KEY_F12               = 42,
        NK_KEY_MAX               = 43;

    public static final int
        NK_BUTTON_LEFT   = 0,
        NK_BUTTON_MIDDLE = 1,
        NK_BUTTON_RIGHT  = 2,
        NK_BUTTON_DOUBLE = 3,
        NK_BUTTON_X1     = 4,
        NK_BUTTON_X2     = 5,
        NK_BUTTON_MAX    = 6;

    public static final int
        NK_COLOR_TEXT                    = 0,
        NK_COLOR_WINDOW                  = 1,
        NK_COLOR_HEADER                  = 2,
        NK_COLOR_BORDER                  = 3,
        NK_COLOR_BUTTON                  = 4,
        NK_COLOR_BUTTON_HOVER            = 5,
        NK_COLOR_BUTTON_ACTIVE           = 6,
        NK_COLOR_TOGGLE                  = 7,
        NK_COLOR_TOGGLE_HOVER            = 8,
        NK_COLOR_TOGGLE_CURSOR           = 9,
        NK_COLOR_SELECT                  = 10,
        NK_COLOR_SELECT_ACTIVE           = 11,
        NK_COLOR_SLIDER                  = 12,
        NK_COLOR_SLIDER_CURSOR           = 13,
        NK_COLOR_SLIDER_CURSOR_HOVER     = 14,
        NK_COLOR_SLIDER_CURSOR_ACTIVE    = 15,
        NK_COLOR_PROPERTY                = 16,
        NK_COLOR_EDIT                    = 17,
        NK_COLOR_EDIT_CURSOR             = 18,
        NK_COLOR_COMBO                   = 19,
        NK_COLOR_CHART                   = 20,
        NK_COLOR_CHART_COLOR             = 21,
        NK_COLOR_CHART_COLOR_HIGHLIGHT   = 22,
        NK_COLOR_SCROLLBAR               = 23,
        NK_COLOR_SCROLLBAR_CURSOR        = 24,
        NK_COLOR_SCROLLBAR_CURSOR_HOVER  = 25,
        NK_COLOR_SCROLLBAR_CURSOR_ACTIVE = 26,
        NK_COLOR_TAB_HEADER              = 27,
        NK_COLOR_KNOB                    = 28,
        NK_COLOR_KNOB_CURSOR             = 29,
        NK_COLOR_KNOB_CURSOR_HOVER       = 30,
        NK_COLOR_KNOB_CURSOR_ACTIVE      = 31,
        NK_COLOR_COUNT                   = 32;

    public static final int
        NK_CURSOR_ARROW                      = 0,
        NK_CURSOR_TEXT                       = 1,
        NK_CURSOR_MOVE                       = 2,
        NK_CURSOR_RESIZE_VERTICAL            = 3,
        NK_CURSOR_RESIZE_HORIZONTAL          = 4,
        NK_CURSOR_RESIZE_TOP_LEFT_DOWN_RIGHT = 5,
        NK_CURSOR_RESIZE_TOP_RIGHT_DOWN_LEFT = 6,
        NK_CURSOR_COUNT                      = 7;

    public static final int
        NK_WIDGET_INVALID  = 0,
        NK_WIDGET_VALID    = 1,
        NK_WIDGET_ROM      = 2,
        NK_WIDGET_DISABLED = 3;

    public static final int
        NK_WIDGET_STATE_MODIFIED = 1 << 1,
        NK_WIDGET_STATE_INACTIVE = 1 << 2,
        NK_WIDGET_STATE_ENTERED  = 1 << 3,
        NK_WIDGET_STATE_HOVER    = 1 << 4,
        NK_WIDGET_STATE_ACTIVED  = 1 << 5,
        NK_WIDGET_STATE_LEFT     = 1 << 6,
        NK_WIDGET_STATE_HOVERED  = NK_WIDGET_STATE_HOVER|NK_WIDGET_STATE_MODIFIED,
        NK_WIDGET_STATE_ACTIVE   = NK_WIDGET_STATE_ACTIVED|NK_WIDGET_STATE_MODIFIED;

    public static final int
        NK_TEXT_ALIGN_LEFT     = 0x1,
        NK_TEXT_ALIGN_CENTERED = 0x2,
        NK_TEXT_ALIGN_RIGHT    = 0x4,
        NK_TEXT_ALIGN_TOP      = 0x8,
        NK_TEXT_ALIGN_MIDDLE   = 0x10,
        NK_TEXT_ALIGN_BOTTOM   = 0x20;

    public static final int
        NK_TEXT_LEFT     = NK_TEXT_ALIGN_MIDDLE|NK_TEXT_ALIGN_LEFT,
        NK_TEXT_CENTERED = NK_TEXT_ALIGN_MIDDLE|NK_TEXT_ALIGN_CENTERED,
        NK_TEXT_RIGHT    = NK_TEXT_ALIGN_MIDDLE|NK_TEXT_ALIGN_RIGHT;

    public static final int
        NK_EDIT_DEFAULT              = 0x0,
        NK_EDIT_READ_ONLY            = 1 << 0,
        NK_EDIT_AUTO_SELECT          = 1 << 1,
        NK_EDIT_SIG_ENTER            = 1 << 2,
        NK_EDIT_ALLOW_TAB            = 1 << 3,
        NK_EDIT_NO_CURSOR            = 1 << 4,
        NK_EDIT_SELECTABLE           = 1 << 5,
        NK_EDIT_CLIPBOARD            = 1 << 6,
        NK_EDIT_CTRL_ENTER_NEWLINE   = 1 << 7,
        NK_EDIT_NO_HORIZONTAL_SCROLL = 1 << 8,
        NK_EDIT_ALWAYS_INSERT_MODE   = 1 << 9,
        NK_EDIT_MULTILINE            = 1 << 10,
        NK_EDIT_GOTO_END_ON_ACTIVATE = 1 << 11;

    public static final int
        NK_EDIT_SIMPLE = NK_EDIT_ALWAYS_INSERT_MODE,
        NK_EDIT_FIELD  = NK_EDIT_SIMPLE|NK_EDIT_SELECTABLE|NK_EDIT_CLIPBOARD,
        NK_EDIT_BOX    = NK_EDIT_ALWAYS_INSERT_MODE|NK_EDIT_SELECTABLE|NK_EDIT_MULTILINE|NK_EDIT_ALLOW_TAB|NK_EDIT_CLIPBOARD,
        NK_EDIT_EDITOR = NK_EDIT_SELECTABLE|NK_EDIT_MULTILINE|NK_EDIT_ALLOW_TAB|NK_EDIT_CLIPBOARD;

    public static final int
        NK_EDIT_ACTIVE      = 1 << 0,
        NK_EDIT_INACTIVE    = 1 << 1,
        NK_EDIT_ACTIVATED   = 1 << 2,
        NK_EDIT_DEACTIVATED = 1 << 3,
        NK_EDIT_COMMITTED   = 1 << 4;

    public static final int
        NK_WINDOW_BORDER           = 1 << 0,
        NK_WINDOW_MOVABLE          = 1 << 1,
        NK_WINDOW_SCALABLE         = 1 << 2,
        NK_WINDOW_CLOSABLE         = 1 << 3,
        NK_WINDOW_MINIMIZABLE      = 1 << 4,
        NK_WINDOW_NO_SCROLLBAR     = 1 << 5,
        NK_WINDOW_TITLE            = 1 << 6,
        NK_WINDOW_SCROLL_AUTO_HIDE = 1 << 7,
        NK_WINDOW_BACKGROUND       = 1 << 8,
        NK_WINDOW_SCALE_LEFT       = 1 << 9,
        NK_WINDOW_NO_INPUT         = 1 << 10;

    public static final int
        NK_WIDGET_ALIGN_LEFT     = 0x01,
        NK_WIDGET_ALIGN_CENTERED = 0x02,
        NK_WIDGET_ALIGN_RIGHT    = 0x04,
        NK_WIDGET_ALIGN_TOP      = 0x08,
        NK_WIDGET_ALIGN_MIDDLE   = 0x10,
        NK_WIDGET_ALIGN_BOTTOM   = 0x20;

    public static final int
        NK_WIDGET_LEFT     = NK_WIDGET_ALIGN_MIDDLE|NK_WIDGET_ALIGN_LEFT,
        NK_WIDGET_CENTERED = NK_WIDGET_ALIGN_MIDDLE|NK_WIDGET_ALIGN_CENTERED,
        NK_WIDGET_RIGHT    = NK_WIDGET_ALIGN_MIDDLE|NK_WIDGET_ALIGN_RIGHT;

    public static final int
        NK_BUFFER_FIXED   = 0,
        NK_BUFFER_DYNAMIC = 1;

    public static final int
        NK_BUFFER_FRONT = 0,
        NK_BUFFER_BACK  = 1,
        NK_BUFFER_MAX   = 2;

    public static final int
        NK_TEXT_EDIT_SINGLE_LINE = 0,
        NK_TEXT_EDIT_MULTI_LINE  = 1;

    public static final int
        NK_TEXT_EDIT_MODE_VIEW    = 0,
        NK_TEXT_EDIT_MODE_INSERT  = 1,
        NK_TEXT_EDIT_MODE_REPLACE = 2;

    public static final int
        NK_FONT_ATLAS_ALPHA8 = 0,
        NK_FONT_ATLAS_RGBA32 = 1;

    public static final int
        NK_COMMAND_NOP              = 0,
        NK_COMMAND_SCISSOR          = 1,
        NK_COMMAND_LINE             = 2,
        NK_COMMAND_CURVE            = 3,
        NK_COMMAND_RECT             = 4,
        NK_COMMAND_RECT_FILLED      = 5,
        NK_COMMAND_RECT_MULTI_COLOR = 6,
        NK_COMMAND_CIRCLE           = 7,
        NK_COMMAND_CIRCLE_FILLED    = 8,
        NK_COMMAND_ARC              = 9,
        NK_COMMAND_ARC_FILLED       = 10,
        NK_COMMAND_TRIANGLE         = 11,
        NK_COMMAND_TRIANGLE_FILLED  = 12,
        NK_COMMAND_POLYGON          = 13,
        NK_COMMAND_POLYGON_FILLED   = 14,
        NK_COMMAND_POLYLINE         = 15,
        NK_COMMAND_TEXT             = 16,
        NK_COMMAND_IMAGE            = 17,
        NK_COMMAND_CUSTOM           = 18;

    public static final int
        NK_CLIPPING_OFF = nk_false,
        NK_CLIPPING_ON  = nk_true;

    public static final int
        NK_STROKE_OPEN   = nk_false,
        NK_STROKE_CLOSED = nk_true;

    public static final int
        NK_VERTEX_POSITION        = 0,
        NK_VERTEX_COLOR           = 1,
        NK_VERTEX_TEXCOORD        = 2,
        NK_VERTEX_ATTRIBUTE_COUNT = 3;

    public static final int
        NK_FORMAT_SCHAR               = 0,
        NK_FORMAT_SSHORT              = 1,
        NK_FORMAT_SINT                = 2,
        NK_FORMAT_UCHAR               = 3,
        NK_FORMAT_USHORT              = 4,
        NK_FORMAT_UINT                = 5,
        NK_FORMAT_FLOAT               = 6,
        NK_FORMAT_DOUBLE              = 7,
        NK_FORMAT_COLOR_BEGIN         = 8,
        NK_FORMAT_R8G8B8              = NK_FORMAT_COLOR_BEGIN,
        NK_FORMAT_R16G15B16           = 9,
        NK_FORMAT_R32G32B32           = 10,
        NK_FORMAT_R8G8B8A8            = 11,
        NK_FORMAT_B8G8R8A8            = 12,
        NK_FORMAT_R16G15B16A16        = 13,
        NK_FORMAT_R32G32B32A32        = 14,
        NK_FORMAT_R32G32B32A32_FLOAT  = 15,
        NK_FORMAT_R32G32B32A32_DOUBLE = 16,
        NK_FORMAT_RGB32               = 17,
        NK_FORMAT_RGBA32              = 18,
        NK_FORMAT_COLOR_END           = NK_FORMAT_RGBA32,
        NK_FORMAT_COUNT               = 19;

    public static final int
        NK_STYLE_ITEM_COLOR      = 0,
        NK_STYLE_ITEM_IMAGE      = 1,
        NK_STYLE_ITEM_NINE_SLICE = 2;

    public static final int
        NK_HEADER_LEFT  = 0,
        NK_HEADER_RIGHT = 1;

    public static final int
        NK_PANEL_NONE       = 0,
        NK_PANEL_WINDOW     = 1 << 0,
        NK_PANEL_GROUP      = 1 << 1,
        NK_PANEL_POPUP      = 1 << 2,
        NK_PANEL_CONTEXTUAL = 1 << 4,
        NK_PANEL_COMBO      = 1 << 5,
        NK_PANEL_MENU       = 1 << 6,
        NK_PANEL_TOOLTIP    = 1 << 7;

    public static final int
        NK_PANEL_SET_NONBLOCK = NK_PANEL_CONTEXTUAL|NK_PANEL_COMBO|NK_PANEL_MENU|NK_PANEL_TOOLTIP,
        NK_PANEL_SET_POPUP    = NK_PANEL_SET_NONBLOCK|NK_PANEL_POPUP,
        NK_PANEL_SET_SUB      = NK_PANEL_SET_POPUP|NK_PANEL_GROUP;

    public static final int
        NK_LAYOUT_DYNAMIC_FIXED = 0,
        NK_LAYOUT_DYNAMIC_ROW   = 1,
        NK_LAYOUT_DYNAMIC_FREE  = 2,
        NK_LAYOUT_DYNAMIC       = 3,
        NK_LAYOUT_STATIC_FIXED  = 4,
        NK_LAYOUT_STATIC_ROW    = 5,
        NK_LAYOUT_STATIC_FREE   = 6,
        NK_LAYOUT_STATIC        = 7,
        NK_LAYOUT_TEMPLATE      = 8,
        NK_LAYOUT_COUNT         = 9;

    public static final int
        NK_WINDOW_PRIVATE    = 1 << 11,
        NK_WINDOW_DYNAMIC    = NK_WINDOW_PRIVATE,
        NK_WINDOW_ROM        = 1 << 12,
        NK_WINDOW_HIDDEN     = 1 << 13,
        NK_WINDOW_CLOSED     = 1 << 14,
        NK_WINDOW_MINIMIZED  = 1 << 15,
        NK_WINDOW_REMOVE_ROM = 1 << 16;

    public static final int
        NK_COORD_UV    = 0,
        NK_COORD_PIXEL = 1;

    protected Nuklear() {
        throw new UnsupportedOperationException();
    }

    // --- [ nk_init_fixed ] ---

    /** {@code nk_bool nk_init_fixed(struct nk_context * ctx, void * memory, nk_size size, struct nk_user_font const * font)} */
    public static @NativeType("nk_bool") boolean nk_init_fixed(@NativeType("struct nk_context *") NkContext ctx, @NativeType("void *") ByteBuffer memory, @Nullable @NativeType("struct nk_user_font const *") NkUserFont font) {
        return $.init_fixed(ctx.address(), memAddress(memory), (long)memory.remaining(), memAddressSafe(font));
    }

    // --- [ nk_init ] ---

    /** {@code nk_bool nk_init(struct nk_context * ctx, struct nk_allocator const * allocator, struct nk_user_font const * font)} */
    public static @NativeType("nk_bool") boolean nk_init(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_allocator const *") NkAllocator allocator, @Nullable @NativeType("struct nk_user_font const *") NkUserFont font) {
        return $.init(ctx.address(), allocator.address(), memAddressSafe(font));
    }

    // --- [ nk_init_custom ] ---

    /** {@code nk_bool nk_init_custom(struct nk_context * ctx, struct nk_buffer * cmds, struct nk_buffer * pool, struct nk_user_font const * font)} */
    public static @NativeType("nk_bool") boolean nk_init_custom(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_buffer *") NkBuffer cmds, @NativeType("struct nk_buffer *") NkBuffer pool, @Nullable @NativeType("struct nk_user_font const *") NkUserFont font) {
        return $.init_custom(ctx.address(), cmds.address(), pool.address(), memAddressSafe(font));
    }

    // --- [ nk_clear ] ---

    /** {@code void nk_clear(struct nk_context * ctx)} */
    public static void nk_clear(@NativeType("struct nk_context *") NkContext ctx) {
        $.clear(ctx.address());
    }

    // --- [ nk_free ] ---

    /** {@code void nk_free(struct nk_context * ctx)} */
    public static void nk_free(@NativeType("struct nk_context *") NkContext ctx) {
        $.free(ctx.address());
    }

    // --- [ nk_set_user_data ] ---

    /** {@code void nk_set_user_data(struct nk_context * ctx, nk_handle handle)} */
    public static void nnk_set_user_data(long ctx, long handle) {
        $.set_user_data(ctx, NkHandle.$.ofAddress(handle));
    }

    /** {@code void nk_set_user_data(struct nk_context * ctx, nk_handle handle)} */
    public static void nk_set_user_data(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_handle") NkHandle handle) {
        nnk_set_user_data(ctx.address(), handle.address());
    }

    // --- [ nk_begin ] ---

    /** {@code nk_bool nk_begin(struct nk_context * ctx, char const * title, struct nk_rect bounds, nk_flags flags)} */
    public static boolean nnk_begin(long ctx, long title, long bounds, int flags) {
        return $.begin(ctx, title, NkRect.$.ofAddress(bounds), flags);
    }

    /** {@code nk_bool nk_begin(struct nk_context * ctx, char const * title, struct nk_rect bounds, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("struct nk_rect") NkRect bounds, @NativeType("nk_flags") int flags) {
        if (CHECKS) {
            checkNT1(title);
        }
        return nnk_begin(ctx.address(), memAddress(title), bounds.address(), flags);
    }

    /** {@code nk_bool nk_begin(struct nk_context * ctx, char const * title, struct nk_rect bounds, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("struct nk_rect") NkRect bounds, @NativeType("nk_flags") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return nnk_begin(ctx.address(), titleEncoded, bounds.address(), flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_begin_titled ] ---

    /** {@code nk_bool nk_begin_titled(struct nk_context * ctx, char const * name, char const * title, struct nk_rect bounds, nk_flags flags)} */
    public static boolean nnk_begin_titled(long ctx, long name, long title, long bounds, int flags) {
        return $.begin_titled(ctx, name, title, NkRect.$.ofAddress(bounds), flags);
    }

    /** {@code nk_bool nk_begin_titled(struct nk_context * ctx, char const * name, char const * title, struct nk_rect bounds, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_begin_titled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer title, @NativeType("struct nk_rect") NkRect bounds, @NativeType("nk_flags") int flags) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(title);
        }
        return nnk_begin_titled(ctx.address(), memAddress(name), memAddress(title), bounds.address(), flags);
    }

    /** {@code nk_bool nk_begin_titled(struct nk_context * ctx, char const * name, char const * title, struct nk_rect bounds, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_begin_titled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence title, @NativeType("struct nk_rect") NkRect bounds, @NativeType("nk_flags") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return nnk_begin_titled(ctx.address(), nameEncoded, titleEncoded, bounds.address(), flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_end ] ---

    /** {@code void nk_end(struct nk_context * ctx)} */
    public static void nk_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.end(ctx.address());
    }

    // --- [ nk_window_find ] ---

    /** {@code struct nk_window * nk_window_find(struct nk_context const * ctx, char const * name)} */
    public static @Nullable @NativeType("struct nk_window *") NkWindow nk_window_find(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        var __result = $.window_find(ctx.address(), memAddress(name));
        return NkWindow.createSafe(__result);
    }

    /** {@code struct nk_window * nk_window_find(struct nk_context const * ctx, char const * name)} */
    public static @Nullable @NativeType("struct nk_window *") NkWindow nk_window_find(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            var __result = $.window_find(ctx.address(), nameEncoded);
            return NkWindow.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_get_bounds ] ---

    /** {@code struct nk_rect nk_window_get_bounds(struct nk_context const * ctx)} */
    public static void nnk_window_get_bounds(long ctx, long __result) {
        $.window_get_bounds((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_rect nk_window_get_bounds(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_rect") NkRect nk_window_get_bounds(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect __result) {
        nnk_window_get_bounds(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_window_get_position ] ---

    /** {@code struct nk_vec2 nk_window_get_position(struct nk_context const * ctx)} */
    public static void nnk_window_get_position(long ctx, long __result) {
        $.window_get_position((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_vec2 nk_window_get_position(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_window_get_position(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_window_get_position(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_window_get_size ] ---

    /** {@code struct nk_vec2 nk_window_get_size(struct nk_context const * ctx)} */
    public static void nnk_window_get_size(long ctx, long __result) {
        $.window_get_size((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_vec2 nk_window_get_size(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_window_get_size(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_window_get_size(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_window_get_width ] ---

    /** {@code float nk_window_get_width(struct nk_context const * ctx)} */
    public static float nk_window_get_width(@NativeType("struct nk_context const *") NkContext ctx) {
        return $.window_get_width(ctx.address());
    }

    // --- [ nk_window_get_height ] ---

    /** {@code float nk_window_get_height(struct nk_context const * ctx)} */
    public static float nk_window_get_height(@NativeType("struct nk_context const *") NkContext ctx) {
        return $.window_get_height(ctx.address());
    }

    // --- [ nk_window_get_panel ] ---

    /** {@code struct nk_panel * nk_window_get_panel(struct nk_context const * ctx)} */
    public static @Nullable @NativeType("struct nk_panel *") NkPanel nk_window_get_panel(@NativeType("struct nk_context const *") NkContext ctx) {
        var __result = $.window_get_panel(ctx.address());
        return NkPanel.createSafe(__result);
    }

    // --- [ nk_window_get_content_region ] ---

    /** {@code struct nk_rect nk_window_get_content_region(struct nk_context const * ctx)} */
    public static void nnk_window_get_content_region(long ctx, long __result) {
        $.window_get_content_region((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_rect nk_window_get_content_region(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_rect") NkRect nk_window_get_content_region(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect __result) {
        nnk_window_get_content_region(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_window_get_content_region_min ] ---

    /** {@code struct nk_vec2 nk_window_get_content_region_min(struct nk_context const * ctx)} */
    public static void nnk_window_get_content_region_min(long ctx, long __result) {
        $.window_get_content_region_min((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_vec2 nk_window_get_content_region_min(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_window_get_content_region_min(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_window_get_content_region_min(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_window_get_content_region_max ] ---

    /** {@code struct nk_vec2 nk_window_get_content_region_max(struct nk_context const * ctx)} */
    public static void nnk_window_get_content_region_max(long ctx, long __result) {
        $.window_get_content_region_max((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_vec2 nk_window_get_content_region_max(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_window_get_content_region_max(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_window_get_content_region_max(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_window_get_content_region_size ] ---

    /** {@code struct nk_vec2 nk_window_get_content_region_size(struct nk_context const * ctx)} */
    public static void nnk_window_get_content_region_size(long ctx, long __result) {
        $.window_get_content_region_size((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_vec2 nk_window_get_content_region_size(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_window_get_content_region_size(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_window_get_content_region_size(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_window_get_canvas ] ---

    /** {@code struct nk_command_buffer * nk_window_get_canvas(struct nk_context const * ctx)} */
    public static @Nullable @NativeType("struct nk_command_buffer *") NkCommandBuffer nk_window_get_canvas(@NativeType("struct nk_context const *") NkContext ctx) {
        var __result = $.window_get_canvas(ctx.address());
        return NkCommandBuffer.createSafe(__result);
    }

    // --- [ nk_window_get_scroll ] ---

    /** {@code void nk_window_get_scroll(struct nk_context const * ctx, nk_uint * offset_x, nk_uint * offset_y)} */
    public static void nk_window_get_scroll(@NativeType("struct nk_context const *") NkContext ctx, @Nullable @NativeType("nk_uint *") IntBuffer offset_x, @Nullable @NativeType("nk_uint *") IntBuffer offset_y) {
        if (CHECKS) {
            checkSafe(offset_x, 1);
            checkSafe(offset_y, 1);
        }
        $.window_get_scroll(ctx.address(), memAddressSafe(offset_x), memAddressSafe(offset_y));
    }

    // --- [ nk_window_has_focus ] ---

    /** {@code nk_bool nk_window_has_focus(struct nk_context const * ctx)} */
    public static @NativeType("nk_bool") boolean nk_window_has_focus(@NativeType("struct nk_context const *") NkContext ctx) {
        return $.window_has_focus(ctx.address());
    }

    // --- [ nk_window_is_collapsed ] ---

    /** {@code nk_bool nk_window_is_collapsed(struct nk_context const * ctx, char const * name)} */
    public static @NativeType("nk_bool") boolean nk_window_is_collapsed(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.window_is_collapsed(ctx.address(), memAddress(name));
    }

    /** {@code nk_bool nk_window_is_collapsed(struct nk_context const * ctx, char const * name)} */
    public static @NativeType("nk_bool") boolean nk_window_is_collapsed(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.window_is_collapsed(ctx.address(), nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_is_closed ] ---

    /** {@code nk_bool nk_window_is_closed(struct nk_context const * ctx, char const * name)} */
    public static @NativeType("nk_bool") boolean nk_window_is_closed(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.window_is_closed(ctx.address(), memAddress(name));
    }

    /** {@code nk_bool nk_window_is_closed(struct nk_context const * ctx, char const * name)} */
    public static @NativeType("nk_bool") boolean nk_window_is_closed(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.window_is_closed(ctx.address(), nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_is_hidden ] ---

    /** {@code nk_bool nk_window_is_hidden(struct nk_context const * ctx, char const * name)} */
    public static @NativeType("nk_bool") boolean nk_window_is_hidden(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.window_is_hidden(ctx.address(), memAddress(name));
    }

    /** {@code nk_bool nk_window_is_hidden(struct nk_context const * ctx, char const * name)} */
    public static @NativeType("nk_bool") boolean nk_window_is_hidden(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.window_is_hidden(ctx.address(), nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_is_active ] ---

    /** {@code nk_bool nk_window_is_active(struct nk_context const * ctx, char const * name)} */
    public static @NativeType("nk_bool") boolean nk_window_is_active(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.window_is_active(ctx.address(), memAddress(name));
    }

    /** {@code nk_bool nk_window_is_active(struct nk_context const * ctx, char const * name)} */
    public static @NativeType("nk_bool") boolean nk_window_is_active(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.window_is_active(ctx.address(), nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_is_hovered ] ---

    /** {@code nk_bool nk_window_is_hovered(struct nk_context const * ctx)} */
    public static @NativeType("nk_bool") boolean nk_window_is_hovered(@NativeType("struct nk_context const *") NkContext ctx) {
        return $.window_is_hovered(ctx.address());
    }

    // --- [ nk_window_is_any_hovered ] ---

    /** {@code nk_bool nk_window_is_any_hovered(struct nk_context const * ctx)} */
    public static @NativeType("nk_bool") boolean nk_window_is_any_hovered(@NativeType("struct nk_context const *") NkContext ctx) {
        return $.window_is_any_hovered(ctx.address());
    }

    // --- [ nk_item_is_any_active ] ---

    /** {@code nk_bool nk_item_is_any_active(struct nk_context const * ctx)} */
    public static @NativeType("nk_bool") boolean nk_item_is_any_active(@NativeType("struct nk_context const *") NkContext ctx) {
        return $.item_is_any_active(ctx.address());
    }

    // --- [ nk_window_set_bounds ] ---

    /** {@code void nk_window_set_bounds(struct nk_context * ctx, char const * name, struct nk_rect bounds)} */
    public static void nnk_window_set_bounds(long ctx, long name, long bounds) {
        $.window_set_bounds(ctx, name, NkRect.$.ofAddress(bounds));
    }

    /** {@code void nk_window_set_bounds(struct nk_context * ctx, char const * name, struct nk_rect bounds)} */
    public static void nk_window_set_bounds(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, @NativeType("struct nk_rect") NkRect bounds) {
        if (CHECKS) {
            checkNT1(name);
        }
        nnk_window_set_bounds(ctx.address(), memAddress(name), bounds.address());
    }

    /** {@code void nk_window_set_bounds(struct nk_context * ctx, char const * name, struct nk_rect bounds)} */
    public static void nk_window_set_bounds(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, @NativeType("struct nk_rect") NkRect bounds) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            nnk_window_set_bounds(ctx.address(), nameEncoded, bounds.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_set_position ] ---

    /** {@code void nk_window_set_position(struct nk_context * ctx, char const * name, struct nk_vec2 position)} */
    public static void nnk_window_set_position(long ctx, long name, long position) {
        $.window_set_position(ctx, name, NkVec2.$.ofAddress(position));
    }

    /** {@code void nk_window_set_position(struct nk_context * ctx, char const * name, struct nk_vec2 position)} */
    public static void nk_window_set_position(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, @NativeType("struct nk_vec2") NkVec2 position) {
        if (CHECKS) {
            checkNT1(name);
        }
        nnk_window_set_position(ctx.address(), memAddress(name), position.address());
    }

    /** {@code void nk_window_set_position(struct nk_context * ctx, char const * name, struct nk_vec2 position)} */
    public static void nk_window_set_position(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, @NativeType("struct nk_vec2") NkVec2 position) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            nnk_window_set_position(ctx.address(), nameEncoded, position.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_set_size ] ---

    /** {@code void nk_window_set_size(struct nk_context * ctx, char const * name, struct nk_vec2 size)} */
    public static void nnk_window_set_size(long ctx, long name, long size) {
        $.window_set_size(ctx, name, NkVec2.$.ofAddress(size));
    }

    /** {@code void nk_window_set_size(struct nk_context * ctx, char const * name, struct nk_vec2 size)} */
    public static void nk_window_set_size(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(name);
        }
        nnk_window_set_size(ctx.address(), memAddress(name), size.address());
    }

    /** {@code void nk_window_set_size(struct nk_context * ctx, char const * name, struct nk_vec2 size)} */
    public static void nk_window_set_size(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            nnk_window_set_size(ctx.address(), nameEncoded, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_set_focus ] ---

    /** {@code void nk_window_set_focus(struct nk_context * ctx, char const * name)} */
    public static void nk_window_set_focus(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        $.window_set_focus(ctx.address(), memAddress(name));
    }

    /** {@code void nk_window_set_focus(struct nk_context * ctx, char const * name)} */
    public static void nk_window_set_focus(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.window_set_focus(ctx.address(), nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_set_scroll ] ---

    /** {@code void nk_window_set_scroll(struct nk_context * ctx, nk_uint offset_x, nk_uint offset_y)} */
    public static void nk_window_set_scroll(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_uint") int offset_x, @NativeType("nk_uint") int offset_y) {
        $.window_set_scroll(ctx.address(), offset_x, offset_y);
    }

    // --- [ nk_window_close ] ---

    /** {@code void nk_window_close(struct nk_context * ctx, char const * name)} */
    public static void nk_window_close(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        $.window_close(ctx.address(), memAddress(name));
    }

    /** {@code void nk_window_close(struct nk_context * ctx, char const * name)} */
    public static void nk_window_close(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.window_close(ctx.address(), nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_collapse ] ---

    /** {@code void nk_window_collapse(struct nk_context * ctx, char const * name, enum nk_collapse_states c)} */
    public static void nk_window_collapse(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, @NativeType("enum nk_collapse_states") int c) {
        if (CHECKS) {
            checkNT1(name);
        }
        $.window_collapse(ctx.address(), memAddress(name), c);
    }

    /** {@code void nk_window_collapse(struct nk_context * ctx, char const * name, enum nk_collapse_states c)} */
    public static void nk_window_collapse(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, @NativeType("enum nk_collapse_states") int c) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.window_collapse(ctx.address(), nameEncoded, c);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_collapse_if ] ---

    /** {@code void nk_window_collapse_if(struct nk_context * ctx, char const * name, enum nk_collapse_states c, int cond)} */
    public static void nk_window_collapse_if(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, @NativeType("enum nk_collapse_states") int c, @NativeType("int") boolean cond) {
        if (CHECKS) {
            checkNT1(name);
        }
        $.window_collapse_if(ctx.address(), memAddress(name), c, cond);
    }

    /** {@code void nk_window_collapse_if(struct nk_context * ctx, char const * name, enum nk_collapse_states c, int cond)} */
    public static void nk_window_collapse_if(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, @NativeType("enum nk_collapse_states") int c, @NativeType("int") boolean cond) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.window_collapse_if(ctx.address(), nameEncoded, c, cond);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_show ] ---

    /** {@code void nk_window_show(struct nk_context * ctx, char const * name, enum nk_show_states s)} */
    public static void nk_window_show(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, @NativeType("enum nk_show_states") int s) {
        if (CHECKS) {
            checkNT1(name);
        }
        $.window_show(ctx.address(), memAddress(name), s);
    }

    /** {@code void nk_window_show(struct nk_context * ctx, char const * name, enum nk_show_states s)} */
    public static void nk_window_show(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, @NativeType("enum nk_show_states") int s) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.window_show(ctx.address(), nameEncoded, s);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_window_show_if ] ---

    /** {@code void nk_window_show_if(struct nk_context * ctx, char const * name, enum nk_show_states s, int cond)} */
    public static void nk_window_show_if(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, @NativeType("enum nk_show_states") int s, @NativeType("int") boolean cond) {
        if (CHECKS) {
            checkNT1(name);
        }
        $.window_show_if(ctx.address(), memAddress(name), s, cond);
    }

    /** {@code void nk_window_show_if(struct nk_context * ctx, char const * name, enum nk_show_states s, int cond)} */
    public static void nk_window_show_if(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, @NativeType("enum nk_show_states") int s, @NativeType("int") boolean cond) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.window_show_if(ctx.address(), nameEncoded, s, cond);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_rule_horizontal ] ---

    /** {@code void nk_rule_horizontal(struct nk_context * ctx, struct nk_color color, nk_bool rounding)} */
    public static void nnk_rule_horizontal(long ctx, long color, boolean rounding) {
        $.rule_horizontal(ctx, NkColor.$.ofAddress(color), rounding);
    }

    /** {@code void nk_rule_horizontal(struct nk_context * ctx, struct nk_color color, nk_bool rounding)} */
    public static void nk_rule_horizontal(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_color") NkColor color, @NativeType("nk_bool") boolean rounding) {
        nnk_rule_horizontal(ctx.address(), color.address(), rounding);
    }

    // --- [ nk_layout_set_min_row_height ] ---

    /** {@code void nk_layout_set_min_row_height(struct nk_context * ctx, float height)} */
    public static void nk_layout_set_min_row_height(@NativeType("struct nk_context *") NkContext ctx, float height) {
        $.layout_set_min_row_height(ctx.address(), height);
    }

    // --- [ nk_layout_reset_min_row_height ] ---

    /** {@code void nk_layout_reset_min_row_height(struct nk_context * ctx)} */
    public static void nk_layout_reset_min_row_height(@NativeType("struct nk_context *") NkContext ctx) {
        $.layout_reset_min_row_height(ctx.address());
    }

    // --- [ nk_layout_widget_bounds ] ---

    /** {@code struct nk_rect nk_layout_widget_bounds(struct nk_context const * ctx)} */
    public static void nnk_layout_widget_bounds(long ctx, long __result) {
        $.layout_widget_bounds((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_rect nk_layout_widget_bounds(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_rect") NkRect nk_layout_widget_bounds(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect __result) {
        nnk_layout_widget_bounds(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_layout_ratio_from_pixel ] ---

    /** {@code float nk_layout_ratio_from_pixel(struct nk_context const * ctx, float pixel_width)} */
    public static float nk_layout_ratio_from_pixel(@NativeType("struct nk_context const *") NkContext ctx, float pixel_width) {
        return $.layout_ratio_from_pixel(ctx.address(), pixel_width);
    }

    // --- [ nk_layout_row_dynamic ] ---

    /** {@code void nk_layout_row_dynamic(struct nk_context * ctx, float height, nk_int cols)} */
    public static void nk_layout_row_dynamic(@NativeType("struct nk_context *") NkContext ctx, float height, @NativeType("nk_int") int cols) {
        $.layout_row_dynamic(ctx.address(), height, cols);
    }

    // --- [ nk_layout_row_static ] ---

    /** {@code void nk_layout_row_static(struct nk_context * ctx, float height, nk_int item_width, nk_int cols)} */
    public static void nk_layout_row_static(@NativeType("struct nk_context *") NkContext ctx, float height, @NativeType("nk_int") int item_width, @NativeType("nk_int") int cols) {
        $.layout_row_static(ctx.address(), height, item_width, cols);
    }

    // --- [ nk_layout_row_begin ] ---

    /** {@code void nk_layout_row_begin(struct nk_context * ctx, enum nk_layout_format fmt, float row_height, nk_int cols)} */
    public static void nk_layout_row_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_layout_format") int fmt, float row_height, @NativeType("nk_int") int cols) {
        $.layout_row_begin(ctx.address(), fmt, row_height, cols);
    }

    // --- [ nk_layout_row_push ] ---

    /** {@code void nk_layout_row_push(struct nk_context * ctx, float value)} */
    public static void nk_layout_row_push(@NativeType("struct nk_context *") NkContext ctx, float value) {
        $.layout_row_push(ctx.address(), value);
    }

    // --- [ nk_layout_row_end ] ---

    /** {@code void nk_layout_row_end(struct nk_context * ctx)} */
    public static void nk_layout_row_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.layout_row_end(ctx.address());
    }

    // --- [ nk_layout_row ] ---

    /** {@code void nk_layout_row(struct nk_context * ctx, enum nk_layout_format fmt, float height, nk_int cols, float const * ratio)} */
    public static void nk_layout_row(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_layout_format") int fmt, float height, @NativeType("float const *") FloatBuffer ratio) {
        $.layout_row(ctx.address(), fmt, height, ratio.remaining(), memAddress(ratio));
    }

    // --- [ nk_layout_row_template_begin ] ---

    /** {@code void nk_layout_row_template_begin(struct nk_context * ctx, float height)} */
    public static void nk_layout_row_template_begin(@NativeType("struct nk_context *") NkContext ctx, float height) {
        $.layout_row_template_begin(ctx.address(), height);
    }

    // --- [ nk_layout_row_template_push_dynamic ] ---

    /** {@code void nk_layout_row_template_push_dynamic(struct nk_context * ctx)} */
    public static void nk_layout_row_template_push_dynamic(@NativeType("struct nk_context *") NkContext ctx) {
        $.layout_row_template_push_dynamic(ctx.address());
    }

    // --- [ nk_layout_row_template_push_variable ] ---

    /** {@code void nk_layout_row_template_push_variable(struct nk_context * ctx, float min_width)} */
    public static void nk_layout_row_template_push_variable(@NativeType("struct nk_context *") NkContext ctx, float min_width) {
        $.layout_row_template_push_variable(ctx.address(), min_width);
    }

    // --- [ nk_layout_row_template_push_static ] ---

    /** {@code void nk_layout_row_template_push_static(struct nk_context * ctx, float width)} */
    public static void nk_layout_row_template_push_static(@NativeType("struct nk_context *") NkContext ctx, float width) {
        $.layout_row_template_push_static(ctx.address(), width);
    }

    // --- [ nk_layout_row_template_end ] ---

    /** {@code void nk_layout_row_template_end(struct nk_context * ctx)} */
    public static void nk_layout_row_template_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.layout_row_template_end(ctx.address());
    }

    // --- [ nk_layout_space_begin ] ---

    /** {@code void nk_layout_space_begin(struct nk_context * ctx, enum nk_layout_format fmt, float height, nk_int widget_count)} */
    public static void nk_layout_space_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_layout_format") int fmt, float height, @NativeType("nk_int") int widget_count) {
        $.layout_space_begin(ctx.address(), fmt, height, widget_count);
    }

    // --- [ nk_layout_space_push ] ---

    /** {@code void nk_layout_space_push(struct nk_context * ctx, struct nk_rect rect)} */
    public static void nnk_layout_space_push(long ctx, long rect) {
        $.layout_space_push(ctx, NkRect.$.ofAddress(rect));
    }

    /** {@code void nk_layout_space_push(struct nk_context * ctx, struct nk_rect rect)} */
    public static void nk_layout_space_push(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_rect") NkRect rect) {
        nnk_layout_space_push(ctx.address(), rect.address());
    }

    // --- [ nk_layout_space_end ] ---

    /** {@code void nk_layout_space_end(struct nk_context * ctx)} */
    public static void nk_layout_space_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.layout_space_end(ctx.address());
    }

    // --- [ nk_layout_space_bounds ] ---

    /** {@code struct nk_rect nk_layout_space_bounds(struct nk_context const * ctx)} */
    public static void nnk_layout_space_bounds(long ctx, long __result) {
        $.layout_space_bounds((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_rect nk_layout_space_bounds(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_rect") NkRect nk_layout_space_bounds(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect __result) {
        nnk_layout_space_bounds(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_layout_space_to_screen ] ---

    /** {@code struct nk_vec2 nk_layout_space_to_screen(struct nk_context const * ctx, struct nk_vec2 ret)} */
    public static void nnk_layout_space_to_screen(long ctx, long ret) {
        $.layout_space_to_screen((__size, _) -> MemorySegment.ofAddress(ret).reinterpret(__size), ctx, NkVec2.$.ofAddress(ret));
    }

    /** {@code struct nk_vec2 nk_layout_space_to_screen(struct nk_context const * ctx, struct nk_vec2 ret)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_layout_space_to_screen(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 ret) {
        nnk_layout_space_to_screen(ctx.address(), ret.address());
        return ret;
    }

    // --- [ nk_layout_space_to_local ] ---

    /** {@code struct nk_vec2 nk_layout_space_to_local(struct nk_context const * ctx, struct nk_vec2 ret)} */
    public static void nnk_layout_space_to_local(long ctx, long ret) {
        $.layout_space_to_local((__size, _) -> MemorySegment.ofAddress(ret).reinterpret(__size), ctx, NkVec2.$.ofAddress(ret));
    }

    /** {@code struct nk_vec2 nk_layout_space_to_local(struct nk_context const * ctx, struct nk_vec2 ret)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_layout_space_to_local(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 ret) {
        nnk_layout_space_to_local(ctx.address(), ret.address());
        return ret;
    }

    // --- [ nk_layout_space_rect_to_screen ] ---

    /** {@code struct nk_rect nk_layout_space_rect_to_screen(struct nk_context const * ctx, struct nk_rect ret)} */
    public static void nnk_layout_space_rect_to_screen(long ctx, long ret) {
        $.layout_space_rect_to_screen((__size, _) -> MemorySegment.ofAddress(ret).reinterpret(__size), ctx, NkRect.$.ofAddress(ret));
    }

    /** {@code struct nk_rect nk_layout_space_rect_to_screen(struct nk_context const * ctx, struct nk_rect ret)} */
    public static @NativeType("struct nk_rect") NkRect nk_layout_space_rect_to_screen(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect ret) {
        nnk_layout_space_rect_to_screen(ctx.address(), ret.address());
        return ret;
    }

    // --- [ nk_layout_space_rect_to_local ] ---

    /** {@code struct nk_rect nk_layout_space_rect_to_local(struct nk_context const * ctx, struct nk_rect ret)} */
    public static void nnk_layout_space_rect_to_local(long ctx, long ret) {
        $.layout_space_rect_to_local((__size, _) -> MemorySegment.ofAddress(ret).reinterpret(__size), ctx, NkRect.$.ofAddress(ret));
    }

    /** {@code struct nk_rect nk_layout_space_rect_to_local(struct nk_context const * ctx, struct nk_rect ret)} */
    public static @NativeType("struct nk_rect") NkRect nk_layout_space_rect_to_local(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect ret) {
        nnk_layout_space_rect_to_local(ctx.address(), ret.address());
        return ret;
    }

    // --- [ nk_spacer ] ---

    /** {@code void nk_spacer(struct nk_context * ctx)} */
    public static void nk_spacer(@NativeType("struct nk_context *") NkContext ctx) {
        $.spacer(ctx.address());
    }

    // --- [ nk_group_begin ] ---

    /** {@code nk_bool nk_group_begin(struct nk_context * ctx, char const * title, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_group_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int flags) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.group_begin(ctx.address(), memAddress(title), flags);
    }

    /** {@code nk_bool nk_group_begin(struct nk_context * ctx, char const * title, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_group_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.group_begin(ctx.address(), titleEncoded, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_group_begin_titled ] ---

    /** {@code nk_bool nk_group_begin_titled(struct nk_context * ctx, char const * name, char const * title, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_group_begin_titled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int flags) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(title);
        }
        return $.group_begin_titled(ctx.address(), memAddress(name), memAddress(title), flags);
    }

    /** {@code nk_bool nk_group_begin_titled(struct nk_context * ctx, char const * name, char const * title, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_group_begin_titled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.group_begin_titled(ctx.address(), nameEncoded, titleEncoded, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_group_end ] ---

    /** {@code void nk_group_end(struct nk_context * ctx)} */
    public static void nk_group_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.group_end(ctx.address());
    }

    // --- [ nk_group_scrolled_offset_begin ] ---

    /** {@code nk_bool nk_group_scrolled_offset_begin(struct nk_context * ctx, nk_uint * x_offset, nk_uint * y_offset, char const * title, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_group_scrolled_offset_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_uint *") IntBuffer x_offset, @NativeType("nk_uint *") IntBuffer y_offset, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int flags) {
        if (CHECKS) {
            check(x_offset, 1);
            check(y_offset, 1);
            checkNT1(title);
        }
        return $.group_scrolled_offset_begin(ctx.address(), memAddress(x_offset), memAddress(y_offset), memAddress(title), flags);
    }

    /** {@code nk_bool nk_group_scrolled_offset_begin(struct nk_context * ctx, nk_uint * x_offset, nk_uint * y_offset, char const * title, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_group_scrolled_offset_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_uint *") IntBuffer x_offset, @NativeType("nk_uint *") IntBuffer y_offset, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int flags) {
        if (CHECKS) {
            check(x_offset, 1);
            check(y_offset, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.group_scrolled_offset_begin(ctx.address(), memAddress(x_offset), memAddress(y_offset), titleEncoded, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_group_scrolled_begin ] ---

    /** {@code nk_bool nk_group_scrolled_begin(struct nk_context * ctx, struct nk_scroll * scroll, char const * title, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_group_scrolled_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_scroll *") NkScroll scroll, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int flags) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.group_scrolled_begin(ctx.address(), scroll.address(), memAddress(title), flags);
    }

    /** {@code nk_bool nk_group_scrolled_begin(struct nk_context * ctx, struct nk_scroll * scroll, char const * title, nk_flags flags)} */
    public static @NativeType("nk_bool") boolean nk_group_scrolled_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_scroll *") NkScroll scroll, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.group_scrolled_begin(ctx.address(), scroll.address(), titleEncoded, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_group_scrolled_end ] ---

    /** {@code void nk_group_scrolled_end(struct nk_context * ctx)} */
    public static void nk_group_scrolled_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.group_scrolled_end(ctx.address());
    }

    // --- [ nk_group_get_scroll ] ---

    /** {@code void nk_group_get_scroll(struct nk_context * ctx, char const * id, nk_uint * x_offset, nk_uint * y_offset)} */
    public static void nk_group_get_scroll(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer id, @Nullable @NativeType("nk_uint *") IntBuffer x_offset, @Nullable @NativeType("nk_uint *") IntBuffer y_offset) {
        if (CHECKS) {
            checkNT1(id);
            checkSafe(x_offset, 1);
            checkSafe(y_offset, 1);
        }
        $.group_get_scroll(ctx.address(), memAddress(id), memAddressSafe(x_offset), memAddressSafe(y_offset));
    }

    /** {@code void nk_group_get_scroll(struct nk_context * ctx, char const * id, nk_uint * x_offset, nk_uint * y_offset)} */
    public static void nk_group_get_scroll(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence id, @Nullable @NativeType("nk_uint *") IntBuffer x_offset, @Nullable @NativeType("nk_uint *") IntBuffer y_offset) {
        if (CHECKS) {
            checkSafe(x_offset, 1);
            checkSafe(y_offset, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(id, true);
            var idEncoded = stack.getPointerAddress();
            $.group_get_scroll(ctx.address(), idEncoded, memAddressSafe(x_offset), memAddressSafe(y_offset));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_group_set_scroll ] ---

    /** {@code void nk_group_set_scroll(struct nk_context * ctx, char const * id, nk_uint x_offset, nk_uint y_offset)} */
    public static void nk_group_set_scroll(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer id, @NativeType("nk_uint") int x_offset, @NativeType("nk_uint") int y_offset) {
        if (CHECKS) {
            checkNT1(id);
        }
        $.group_set_scroll(ctx.address(), memAddress(id), x_offset, y_offset);
    }

    /** {@code void nk_group_set_scroll(struct nk_context * ctx, char const * id, nk_uint x_offset, nk_uint y_offset)} */
    public static void nk_group_set_scroll(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence id, @NativeType("nk_uint") int x_offset, @NativeType("nk_uint") int y_offset) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(id, true);
            var idEncoded = stack.getPointerAddress();
            $.group_set_scroll(ctx.address(), idEncoded, x_offset, y_offset);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_list_view_begin ] ---

    /** {@code nk_bool nk_list_view_begin(struct nk_context * ctx, struct nk_list_view * view, char const * title, nk_flags flags, int row_height, int row_count)} */
    public static @NativeType("nk_bool") boolean nk_list_view_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_list_view *") NkListView view, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int flags, int row_height, int row_count) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.list_view_begin(ctx.address(), view.address(), memAddress(title), flags, row_height, row_count);
    }

    /** {@code nk_bool nk_list_view_begin(struct nk_context * ctx, struct nk_list_view * view, char const * title, nk_flags flags, int row_height, int row_count)} */
    public static @NativeType("nk_bool") boolean nk_list_view_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_list_view *") NkListView view, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int flags, int row_height, int row_count) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.list_view_begin(ctx.address(), view.address(), titleEncoded, flags, row_height, row_count);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_list_view_end ] ---

    /** {@code void nk_list_view_end(struct nk_list_view * view)} */
    public static void nk_list_view_end(@NativeType("struct nk_list_view *") NkListView view) {
        $.list_view_end(view.address());
    }

    // --- [ nk_tree_push_hashed ] ---

    /** {@code nk_bool nk_tree_push_hashed(struct nk_context * ctx, enum nk_tree_type type, char const * title, enum nk_collapse_states initial_state, char const * hash, nk_int len, nk_int seed)} */
    public static @NativeType("nk_bool") boolean nk_tree_push_hashed(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("char const *") ByteBuffer title, @NativeType("enum nk_collapse_states") int initial_state, @NativeType("char const *") ByteBuffer hash, @NativeType("nk_int") int seed) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.tree_push_hashed(ctx.address(), type, memAddress(title), initial_state, memAddress(hash), hash.remaining(), seed);
    }

    /** {@code nk_bool nk_tree_push_hashed(struct nk_context * ctx, enum nk_tree_type type, char const * title, enum nk_collapse_states initial_state, char const * hash, nk_int len, nk_int seed)} */
    public static @NativeType("nk_bool") boolean nk_tree_push_hashed(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("char const *") CharSequence title, @NativeType("enum nk_collapse_states") int initial_state, @NativeType("char const *") ByteBuffer hash, @NativeType("nk_int") int seed) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.tree_push_hashed(ctx.address(), type, titleEncoded, initial_state, memAddress(hash), hash.remaining(), seed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_tree_image_push_hashed ] ---

    /** {@code nk_bool nk_tree_image_push_hashed(struct nk_context * ctx, enum nk_tree_type type, struct nk_image img, char const * title, enum nk_collapse_states initial_state, char const * hash, nk_int len, nk_int seed)} */
    public static boolean nnk_tree_image_push_hashed(long ctx, int type, long img, long title, int initial_state, long hash, int len, int seed) {
        return $.tree_image_push_hashed(ctx, type, NkImage.$.ofAddress(img), title, initial_state, hash, len, seed);
    }

    /** {@code nk_bool nk_tree_image_push_hashed(struct nk_context * ctx, enum nk_tree_type type, struct nk_image img, char const * title, enum nk_collapse_states initial_state, char const * hash, nk_int len, nk_int seed)} */
    public static @NativeType("nk_bool") boolean nk_tree_image_push_hashed(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer title, @NativeType("enum nk_collapse_states") int initial_state, @NativeType("char const *") ByteBuffer hash, @NativeType("nk_int") int seed) {
        if (CHECKS) {
            checkNT1(title);
        }
        return nnk_tree_image_push_hashed(ctx.address(), type, img.address(), memAddress(title), initial_state, memAddress(hash), hash.remaining(), seed);
    }

    /** {@code nk_bool nk_tree_image_push_hashed(struct nk_context * ctx, enum nk_tree_type type, struct nk_image img, char const * title, enum nk_collapse_states initial_state, char const * hash, nk_int len, nk_int seed)} */
    public static @NativeType("nk_bool") boolean nk_tree_image_push_hashed(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence title, @NativeType("enum nk_collapse_states") int initial_state, @NativeType("char const *") ByteBuffer hash, @NativeType("nk_int") int seed) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return nnk_tree_image_push_hashed(ctx.address(), type, img.address(), titleEncoded, initial_state, memAddress(hash), hash.remaining(), seed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_tree_pop ] ---

    /** {@code void nk_tree_pop(struct nk_context * ctx)} */
    public static void nk_tree_pop(@NativeType("struct nk_context *") NkContext ctx) {
        $.tree_pop(ctx.address());
    }

    // --- [ nk_tree_state_push ] ---

    /** {@code nk_bool nk_tree_state_push(struct nk_context * ctx, enum nk_tree_type type, char const * title, enum nk_collapse_states * state)} */
    public static @NativeType("nk_bool") boolean nk_tree_state_push(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("char const *") ByteBuffer title, @NativeType("enum nk_collapse_states *") IntBuffer state) {
        if (CHECKS) {
            checkNT1(title);
            check(state, 1);
        }
        return $.tree_state_push(ctx.address(), type, memAddress(title), memAddress(state));
    }

    /** {@code nk_bool nk_tree_state_push(struct nk_context * ctx, enum nk_tree_type type, char const * title, enum nk_collapse_states * state)} */
    public static @NativeType("nk_bool") boolean nk_tree_state_push(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("char const *") CharSequence title, @NativeType("enum nk_collapse_states *") IntBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.tree_state_push(ctx.address(), type, titleEncoded, memAddress(state));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_tree_state_image_push ] ---

    /** {@code nk_bool nk_tree_state_image_push(struct nk_context * ctx, enum nk_tree_type type, struct nk_image image, char const * title, enum nk_collapse_states * state)} */
    public static boolean nnk_tree_state_image_push(long ctx, int type, long image, long title, long state) {
        return $.tree_state_image_push(ctx, type, NkImage.$.ofAddress(image), title, state);
    }

    /** {@code nk_bool nk_tree_state_image_push(struct nk_context * ctx, enum nk_tree_type type, struct nk_image image, char const * title, enum nk_collapse_states * state)} */
    public static @NativeType("nk_bool") boolean nk_tree_state_image_push(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("struct nk_image") NkImage image, @NativeType("char const *") ByteBuffer title, @NativeType("enum nk_collapse_states *") IntBuffer state) {
        if (CHECKS) {
            checkNT1(title);
            check(state, 1);
        }
        return nnk_tree_state_image_push(ctx.address(), type, image.address(), memAddress(title), memAddress(state));
    }

    /** {@code nk_bool nk_tree_state_image_push(struct nk_context * ctx, enum nk_tree_type type, struct nk_image image, char const * title, enum nk_collapse_states * state)} */
    public static @NativeType("nk_bool") boolean nk_tree_state_image_push(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("struct nk_image") NkImage image, @NativeType("char const *") CharSequence title, @NativeType("enum nk_collapse_states *") IntBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return nnk_tree_state_image_push(ctx.address(), type, image.address(), titleEncoded, memAddress(state));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_tree_state_pop ] ---

    /** {@code void nk_tree_state_pop(struct nk_context * ctx)} */
    public static void nk_tree_state_pop(@NativeType("struct nk_context *") NkContext ctx) {
        $.tree_state_pop(ctx.address());
    }

    // --- [ nk_tree_element_push_hashed ] ---

    /** {@code nk_bool nk_tree_element_push_hashed(struct nk_context * ctx, enum nk_tree_type type, char const * title, enum nk_collapse_states initial_state, nk_bool * selected, char const * hash, int len, int seed)} */
    public static @NativeType("nk_bool") boolean nk_tree_element_push_hashed(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("char const *") ByteBuffer title, @NativeType("enum nk_collapse_states") int initial_state, @NativeType("nk_bool *") ByteBuffer selected, @NativeType("char const *") ByteBuffer hash, int seed) {
        if (CHECKS) {
            checkNT1(title);
            check(selected, 1);
        }
        return $.tree_element_push_hashed(ctx.address(), type, memAddress(title), initial_state, memAddress(selected), memAddress(hash), hash.remaining(), seed);
    }

    /** {@code nk_bool nk_tree_element_push_hashed(struct nk_context * ctx, enum nk_tree_type type, char const * title, enum nk_collapse_states initial_state, nk_bool * selected, char const * hash, int len, int seed)} */
    public static @NativeType("nk_bool") boolean nk_tree_element_push_hashed(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("char const *") CharSequence title, @NativeType("enum nk_collapse_states") int initial_state, @NativeType("nk_bool *") ByteBuffer selected, @NativeType("char const *") ByteBuffer hash, int seed) {
        if (CHECKS) {
            check(selected, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.tree_element_push_hashed(ctx.address(), type, titleEncoded, initial_state, memAddress(selected), memAddress(hash), hash.remaining(), seed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_tree_element_image_push_hashed ] ---

    /** {@code nk_bool nk_tree_element_image_push_hashed(struct nk_context * ctx, enum nk_tree_type type, struct nk_image img, char const * title, enum nk_collapse_states initial_state, nk_bool * selected, char const * hash, int len, int seed)} */
    public static boolean nnk_tree_element_image_push_hashed(long ctx, int type, long img, long title, int initial_state, long selected, long hash, int len, int seed) {
        return $.tree_element_image_push_hashed(ctx, type, NkImage.$.ofAddress(img), title, initial_state, selected, hash, len, seed);
    }

    /** {@code nk_bool nk_tree_element_image_push_hashed(struct nk_context * ctx, enum nk_tree_type type, struct nk_image img, char const * title, enum nk_collapse_states initial_state, nk_bool * selected, char const * hash, int len, int seed)} */
    public static @NativeType("nk_bool") boolean nk_tree_element_image_push_hashed(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer title, @NativeType("enum nk_collapse_states") int initial_state, @NativeType("nk_bool *") ByteBuffer selected, @NativeType("char const *") ByteBuffer hash, int seed) {
        if (CHECKS) {
            checkNT1(title);
            check(selected, 1);
        }
        return nnk_tree_element_image_push_hashed(ctx.address(), type, img.address(), memAddress(title), initial_state, memAddress(selected), memAddress(hash), hash.remaining(), seed);
    }

    /** {@code nk_bool nk_tree_element_image_push_hashed(struct nk_context * ctx, enum nk_tree_type type, struct nk_image img, char const * title, enum nk_collapse_states initial_state, nk_bool * selected, char const * hash, int len, int seed)} */
    public static @NativeType("nk_bool") boolean nk_tree_element_image_push_hashed(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_tree_type") int type, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence title, @NativeType("enum nk_collapse_states") int initial_state, @NativeType("nk_bool *") ByteBuffer selected, @NativeType("char const *") ByteBuffer hash, int seed) {
        if (CHECKS) {
            check(selected, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return nnk_tree_element_image_push_hashed(ctx.address(), type, img.address(), titleEncoded, initial_state, memAddress(selected), memAddress(hash), hash.remaining(), seed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_tree_element_pop ] ---

    /** {@code void nk_tree_element_pop(struct nk_context * ctx)} */
    public static void nk_tree_element_pop(@NativeType("struct nk_context *") NkContext ctx) {
        $.tree_element_pop(ctx.address());
    }

    // --- [ nk_text ] ---

    /** {@code void nk_text(struct nk_context * ctx, char const * str, nk_int len, nk_flags alignment)} */
    public static void nk_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int alignment) {
        $.text(ctx.address(), memAddress(str), str.remaining(), alignment);
    }

    /** {@code void nk_text(struct nk_context * ctx, char const * str, nk_int len, nk_flags alignment)} */
    public static void nk_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            $.text(ctx.address(), strEncoded, strEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_text_colored ] ---

    /** {@code void nk_text_colored(struct nk_context * ctx, char const * str, nk_int len, nk_flags alignment, struct nk_color color)} */
    public static void nnk_text_colored(long ctx, long str, int len, int alignment, long color) {
        $.text_colored(ctx, str, len, alignment, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_text_colored(struct nk_context * ctx, char const * str, nk_int len, nk_flags alignment, struct nk_color color)} */
    public static void nk_text_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int alignment, @NativeType("struct nk_color") NkColor color) {
        nnk_text_colored(ctx.address(), memAddress(str), str.remaining(), alignment, color.address());
    }

    /** {@code void nk_text_colored(struct nk_context * ctx, char const * str, nk_int len, nk_flags alignment, struct nk_color color)} */
    public static void nk_text_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int alignment, @NativeType("struct nk_color") NkColor color) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            nnk_text_colored(ctx.address(), strEncoded, strEncodedLength, alignment, color.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_text_wrap ] ---

    /** {@code void nk_text_wrap(struct nk_context * ctx, char const * str, nk_int len)} */
    public static void nk_text_wrap(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str) {
        $.text_wrap(ctx.address(), memAddress(str), str.remaining());
    }

    /** {@code void nk_text_wrap(struct nk_context * ctx, char const * str, nk_int len)} */
    public static void nk_text_wrap(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            $.text_wrap(ctx.address(), strEncoded, strEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_text_wrap_colored ] ---

    /** {@code void nk_text_wrap_colored(struct nk_context * ctx, char const * str, nk_int len, struct nk_color color)} */
    public static void nnk_text_wrap_colored(long ctx, long str, int len, long color) {
        $.text_wrap_colored(ctx, str, len, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_text_wrap_colored(struct nk_context * ctx, char const * str, nk_int len, struct nk_color color)} */
    public static void nk_text_wrap_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("struct nk_color") NkColor color) {
        nnk_text_wrap_colored(ctx.address(), memAddress(str), str.remaining(), color.address());
    }

    /** {@code void nk_text_wrap_colored(struct nk_context * ctx, char const * str, nk_int len, struct nk_color color)} */
    public static void nk_text_wrap_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("struct nk_color") NkColor color) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            nnk_text_wrap_colored(ctx.address(), strEncoded, strEncodedLength, color.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_label ] ---

    /** {@code void nk_label(struct nk_context * ctx, char const * str, nk_flags align)} */
    public static void nk_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align) {
        if (CHECKS) {
            checkNT1(str);
        }
        $.label(ctx.address(), memAddress(str), align);
    }

    /** {@code void nk_label(struct nk_context * ctx, char const * str, nk_flags align)} */
    public static void nk_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            $.label(ctx.address(), strEncoded, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_label_colored ] ---

    /** {@code void nk_label_colored(struct nk_context * ctx, char const * str, nk_flags align, struct nk_color color)} */
    public static void nnk_label_colored(long ctx, long str, int align, long color) {
        $.label_colored(ctx, str, align, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_label_colored(struct nk_context * ctx, char const * str, nk_flags align, struct nk_color color)} */
    public static void nk_label_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            checkNT1(str);
        }
        nnk_label_colored(ctx.address(), memAddress(str), align, color.address());
    }

    /** {@code void nk_label_colored(struct nk_context * ctx, char const * str, nk_flags align, struct nk_color color)} */
    public static void nk_label_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("struct nk_color") NkColor color) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            nnk_label_colored(ctx.address(), strEncoded, align, color.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_label_wrap ] ---

    /** {@code void nk_label_wrap(struct nk_context * ctx, char const * str)} */
    public static void nk_label_wrap(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        $.label_wrap(ctx.address(), memAddress(str));
    }

    /** {@code void nk_label_wrap(struct nk_context * ctx, char const * str)} */
    public static void nk_label_wrap(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            $.label_wrap(ctx.address(), strEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_label_colored_wrap ] ---

    /** {@code void nk_label_colored_wrap(struct nk_context * ctx, char const * str, struct nk_color color)} */
    public static void nnk_label_colored_wrap(long ctx, long str, long color) {
        $.label_colored_wrap(ctx, str, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_label_colored_wrap(struct nk_context * ctx, char const * str, struct nk_color color)} */
    public static void nk_label_colored_wrap(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            checkNT1(str);
        }
        nnk_label_colored_wrap(ctx.address(), memAddress(str), color.address());
    }

    /** {@code void nk_label_colored_wrap(struct nk_context * ctx, char const * str, struct nk_color color)} */
    public static void nk_label_colored_wrap(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("struct nk_color") NkColor color) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            nnk_label_colored_wrap(ctx.address(), strEncoded, color.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_image ] ---

    /** {@code void nk_image(struct nk_context * ctx, struct nk_image img)} */
    public static void nnk_image(long ctx, long img) {
        $.image(ctx, NkImage.$.ofAddress(img));
    }

    /** {@code void nk_image(struct nk_context * ctx, struct nk_image img)} */
    public static void nk_image(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img) {
        nnk_image(ctx.address(), img.address());
    }

    // --- [ nk_image_color ] ---

    /** {@code void nk_image_color(struct nk_context * ctx, struct nk_image img, struct nk_color color)} */
    public static void nnk_image_color(long ctx, long img, long color) {
        $.image_color(ctx, NkImage.$.ofAddress(img), NkColor.$.ofAddress(color));
    }

    /** {@code void nk_image_color(struct nk_context * ctx, struct nk_image img, struct nk_color color)} */
    public static void nk_image_color(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_color") NkColor color) {
        nnk_image_color(ctx.address(), img.address(), color.address());
    }

    // --- [ nk_link_text ] ---

    /** {@code nk_bool nk_link_text(struct nk_context * ctx, char const * title, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align) {
        return $.link_text(ctx.address(), memAddress(title), title.remaining(), align);
    }

    /** {@code nk_bool nk_link_text(struct nk_context * ctx, char const * title, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var titleEncodedLength = stack.nUTF8(title, false);
            var titleEncoded = stack.getPointerAddress();
            return $.link_text(ctx.address(), titleEncoded, titleEncodedLength, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_label ] ---

    /** {@code nk_bool nk_link_label(struct nk_context * ctx, char const * title, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.link_label(ctx.address(), memAddress(title), align);
    }

    /** {@code nk_bool nk_link_label(struct nk_context * ctx, char const * title, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.link_label(ctx.address(), titleEncoded, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_text_styled ] ---

    /** {@code nk_bool nk_link_text_styled(struct nk_context * ctx, struct nk_style_link const * style, char const * title, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_text_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_link const *") NkStyleLink style, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align) {
        return $.link_text_styled(ctx.address(), style.address(), memAddress(title), title.remaining(), align);
    }

    /** {@code nk_bool nk_link_text_styled(struct nk_context * ctx, struct nk_style_link const * style, char const * title, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_text_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_link const *") NkStyleLink style, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var titleEncodedLength = stack.nUTF8(title, false);
            var titleEncoded = stack.getPointerAddress();
            return $.link_text_styled(ctx.address(), style.address(), titleEncoded, titleEncodedLength, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_label_styled ] ---

    /** {@code nk_bool nk_link_label_styled(struct nk_context * ctx, struct nk_style_link const * style, char const * title, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_label_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_link const *") NkStyleLink style, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.link_label_styled(ctx.address(), style.address(), memAddress(title), align);
    }

    /** {@code nk_bool nk_link_label_styled(struct nk_context * ctx, struct nk_style_link const * style, char const * title, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_label_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_link const *") NkStyleLink style, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.link_label_styled(ctx.address(), style.address(), titleEncoded, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_text_underline ] ---

    /** {@code nk_bool nk_link_text_underline(struct nk_context * ctx, char const * title, int len, nk_flags align, enum nk_link_underline underline)} */
    public static @NativeType("nk_bool") boolean nk_link_text_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align, @NativeType("enum nk_link_underline") int underline) {
        return $.link_text_underline(ctx.address(), memAddress(title), title.remaining(), align, underline);
    }

    /** {@code nk_bool nk_link_text_underline(struct nk_context * ctx, char const * title, int len, nk_flags align, enum nk_link_underline underline)} */
    public static @NativeType("nk_bool") boolean nk_link_text_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align, @NativeType("enum nk_link_underline") int underline) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var titleEncodedLength = stack.nUTF8(title, false);
            var titleEncoded = stack.getPointerAddress();
            return $.link_text_underline(ctx.address(), titleEncoded, titleEncodedLength, align, underline);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_label_underline ] ---

    /** {@code nk_bool nk_link_label_underline(struct nk_context * ctx, char const * title, nk_flags align, enum nk_link_underline underline)} */
    public static @NativeType("nk_bool") boolean nk_link_label_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align, @NativeType("enum nk_link_underline") int underline) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.link_label_underline(ctx.address(), memAddress(title), align, underline);
    }

    /** {@code nk_bool nk_link_label_underline(struct nk_context * ctx, char const * title, nk_flags align, enum nk_link_underline underline)} */
    public static @NativeType("nk_bool") boolean nk_link_label_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align, @NativeType("enum nk_link_underline") int underline) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.link_label_underline(ctx.address(), titleEncoded, align, underline);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_text_hover_underline ] ---

    /** {@code nk_bool nk_link_text_hover_underline(struct nk_context * ctx, char const * title, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_text_hover_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align) {
        return $.link_text_hover_underline(ctx.address(), memAddress(title), title.remaining(), align);
    }

    /** {@code nk_bool nk_link_text_hover_underline(struct nk_context * ctx, char const * title, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_text_hover_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var titleEncodedLength = stack.nUTF8(title, false);
            var titleEncoded = stack.getPointerAddress();
            return $.link_text_hover_underline(ctx.address(), titleEncoded, titleEncodedLength, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_label_hover_underline ] ---

    /** {@code nk_bool nk_link_label_hover_underline(struct nk_context * ctx, char const * title, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_label_hover_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.link_label_hover_underline(ctx.address(), memAddress(title), align);
    }

    /** {@code nk_bool nk_link_label_hover_underline(struct nk_context * ctx, char const * title, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_label_hover_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.link_label_hover_underline(ctx.address(), titleEncoded, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_text_no_underline ] ---

    /** {@code nk_bool nk_link_text_no_underline(struct nk_context * ctx, char const * title, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_text_no_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align) {
        return $.link_text_no_underline(ctx.address(), memAddress(title), title.remaining(), align);
    }

    /** {@code nk_bool nk_link_text_no_underline(struct nk_context * ctx, char const * title, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_text_no_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var titleEncodedLength = stack.nUTF8(title, false);
            var titleEncoded = stack.getPointerAddress();
            return $.link_text_no_underline(ctx.address(), titleEncoded, titleEncodedLength, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_label_no_underline ] ---

    /** {@code nk_bool nk_link_label_no_underline(struct nk_context * ctx, char const * title, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_label_no_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.link_label_no_underline(ctx.address(), memAddress(title), align);
    }

    /** {@code nk_bool nk_link_label_no_underline(struct nk_context * ctx, char const * title, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_link_label_no_underline(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.link_label_no_underline(ctx.address(), titleEncoded, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_text_colored ] ---

    /** {@code nk_bool nk_link_text_colored(struct nk_context * ctx, char const * title, int len, nk_flags align, struct nk_color color)} */
    public static boolean nnk_link_text_colored(long ctx, long title, int len, int align, long color) {
        return $.link_text_colored(ctx, title, len, align, NkColor.$.ofAddress(color));
    }

    /** {@code nk_bool nk_link_text_colored(struct nk_context * ctx, char const * title, int len, nk_flags align, struct nk_color color)} */
    public static @NativeType("nk_bool") boolean nk_link_text_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align, @NativeType("struct nk_color") NkColor color) {
        return nnk_link_text_colored(ctx.address(), memAddress(title), title.remaining(), align, color.address());
    }

    /** {@code nk_bool nk_link_text_colored(struct nk_context * ctx, char const * title, int len, nk_flags align, struct nk_color color)} */
    public static @NativeType("nk_bool") boolean nk_link_text_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align, @NativeType("struct nk_color") NkColor color) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var titleEncodedLength = stack.nUTF8(title, false);
            var titleEncoded = stack.getPointerAddress();
            return nnk_link_text_colored(ctx.address(), titleEncoded, titleEncodedLength, align, color.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_link_label_colored ] ---

    /** {@code nk_bool nk_link_label_colored(struct nk_context * ctx, char const * title, nk_flags align, struct nk_color color)} */
    public static boolean nnk_link_label_colored(long ctx, long title, int align, long color) {
        return $.link_label_colored(ctx, title, align, NkColor.$.ofAddress(color));
    }

    /** {@code nk_bool nk_link_label_colored(struct nk_context * ctx, char const * title, nk_flags align, struct nk_color color)} */
    public static @NativeType("nk_bool") boolean nk_link_label_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int align, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            checkNT1(title);
        }
        return nnk_link_label_colored(ctx.address(), memAddress(title), align, color.address());
    }

    /** {@code nk_bool nk_link_label_colored(struct nk_context * ctx, char const * title, nk_flags align, struct nk_color color)} */
    public static @NativeType("nk_bool") boolean nk_link_label_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int align, @NativeType("struct nk_color") NkColor color) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return nnk_link_label_colored(ctx.address(), titleEncoded, align, color.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_set_behavior ] ---

    /** {@code void nk_button_set_behavior(struct nk_context * ctx, enum nk_button_behavior behavior)} */
    public static void nk_button_set_behavior(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_button_behavior") int behavior) {
        $.button_set_behavior(ctx.address(), behavior);
    }

    // --- [ nk_button_push_behavior ] ---

    /** {@code nk_bool nk_button_push_behavior(struct nk_context * ctx, enum nk_button_behavior behavior)} */
    public static @NativeType("nk_bool") boolean nk_button_push_behavior(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_button_behavior") int behavior) {
        return $.button_push_behavior(ctx.address(), behavior);
    }

    // --- [ nk_button_pop_behavior ] ---

    /** {@code nk_bool nk_button_pop_behavior(struct nk_context * ctx)} */
    public static @NativeType("nk_bool") boolean nk_button_pop_behavior(@NativeType("struct nk_context *") NkContext ctx) {
        return $.button_pop_behavior(ctx.address());
    }

    // --- [ nk_button_text ] ---

    /** {@code nk_bool nk_button_text(struct nk_context * ctx, char const * title, nk_int len)} */
    public static @NativeType("nk_bool") boolean nk_button_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title) {
        return $.button_text(ctx.address(), memAddress(title), title.remaining());
    }

    /** {@code nk_bool nk_button_text(struct nk_context * ctx, char const * title, nk_int len)} */
    public static @NativeType("nk_bool") boolean nk_button_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var titleEncodedLength = stack.nUTF8(title, false);
            var titleEncoded = stack.getPointerAddress();
            return $.button_text(ctx.address(), titleEncoded, titleEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_label ] ---

    /** {@code nk_bool nk_button_label(struct nk_context * ctx, char const * title)} */
    public static @NativeType("nk_bool") boolean nk_button_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer title) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.button_label(ctx.address(), memAddress(title));
    }

    /** {@code nk_bool nk_button_label(struct nk_context * ctx, char const * title)} */
    public static @NativeType("nk_bool") boolean nk_button_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence title) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.button_label(ctx.address(), titleEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_color ] ---

    /** {@code nk_bool nk_button_color(struct nk_context * ctx, struct nk_color color)} */
    public static boolean nnk_button_color(long ctx, long color) {
        return $.button_color(ctx, NkColor.$.ofAddress(color));
    }

    /** {@code nk_bool nk_button_color(struct nk_context * ctx, struct nk_color color)} */
    public static @NativeType("nk_bool") boolean nk_button_color(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_color") NkColor color) {
        return nnk_button_color(ctx.address(), color.address());
    }

    // --- [ nk_button_symbol ] ---

    /** {@code nk_bool nk_button_symbol(struct nk_context * ctx, enum nk_symbol_type symbol)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol) {
        return $.button_symbol(ctx.address(), symbol);
    }

    // --- [ nk_button_image ] ---

    /** {@code nk_bool nk_button_image(struct nk_context * ctx, struct nk_image img)} */
    public static boolean nnk_button_image(long ctx, long img) {
        return $.button_image(ctx, NkImage.$.ofAddress(img));
    }

    /** {@code nk_bool nk_button_image(struct nk_context * ctx, struct nk_image img)} */
    public static @NativeType("nk_bool") boolean nk_button_image(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img) {
        return nnk_button_image(ctx.address(), img.address());
    }

    // --- [ nk_button_symbol_label ] ---

    /** {@code nk_bool nk_button_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return $.button_symbol_label(ctx.address(), symbol, memAddress(text), text_alignment);
    }

    /** {@code nk_bool nk_button_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int text_alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return $.button_symbol_label(ctx.address(), symbol, textEncoded, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_symbol_text ] ---

    /** {@code nk_bool nk_button_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        return $.button_symbol_text(ctx.address(), symbol, memAddress(text), text.remaining(), alignment);
    }

    /** {@code nk_bool nk_button_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return $.button_symbol_text(ctx.address(), symbol, textEncoded, textEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_image_label ] ---

    /** {@code nk_bool nk_button_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags text_alignment)} */
    public static boolean nnk_button_image_label(long ctx, long img, long text, int text_alignment) {
        return $.button_image_label(ctx, NkImage.$.ofAddress(img), text, text_alignment);
    }

    /** {@code nk_bool nk_button_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return nnk_button_image_label(ctx.address(), img.address(), memAddress(text), text_alignment);
    }

    /** {@code nk_bool nk_button_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int text_alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return nnk_button_image_label(ctx.address(), img.address(), textEncoded, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_image_text ] ---

    /** {@code nk_bool nk_button_image_text(struct nk_context * ctx, struct nk_image img, char const * text, nk_int len, nk_flags alignment)} */
    public static boolean nnk_button_image_text(long ctx, long img, long text, int len, int alignment) {
        return $.button_image_text(ctx, NkImage.$.ofAddress(img), text, len, alignment);
    }

    /** {@code nk_bool nk_button_image_text(struct nk_context * ctx, struct nk_image img, char const * text, nk_int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        return nnk_button_image_text(ctx.address(), img.address(), memAddress(text), text.remaining(), alignment);
    }

    /** {@code nk_bool nk_button_image_text(struct nk_context * ctx, struct nk_image img, char const * text, nk_int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return nnk_button_image_text(ctx.address(), img.address(), textEncoded, textEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_text_styled ] ---

    /** {@code nk_bool nk_button_text_styled(struct nk_context * ctx, struct nk_style_button const * style, char const * title, int len)} */
    public static @NativeType("nk_bool") boolean nk_button_text_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("char const *") ByteBuffer title, int len) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.button_text_styled(ctx.address(), style.address(), memAddress(title), len);
    }

    /** {@code nk_bool nk_button_text_styled(struct nk_context * ctx, struct nk_style_button const * style, char const * title, int len)} */
    public static @NativeType("nk_bool") boolean nk_button_text_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("char const *") CharSequence title, int len) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.button_text_styled(ctx.address(), style.address(), titleEncoded, len);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_label_styled ] ---

    /** {@code nk_bool nk_button_label_styled(struct nk_context * ctx, struct nk_style_button const * style, char const * title)} */
    public static @NativeType("nk_bool") boolean nk_button_label_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("char const *") ByteBuffer title) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.button_label_styled(ctx.address(), style.address(), memAddress(title));
    }

    /** {@code nk_bool nk_button_label_styled(struct nk_context * ctx, struct nk_style_button const * style, char const * title)} */
    public static @NativeType("nk_bool") boolean nk_button_label_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("char const *") CharSequence title) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.button_label_styled(ctx.address(), style.address(), titleEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_symbol_styled ] ---

    /** {@code nk_bool nk_button_symbol_styled(struct nk_context * ctx, struct nk_style_button const * style, enum nk_symbol_type symbol)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("enum nk_symbol_type") int symbol) {
        return $.button_symbol_styled(ctx.address(), style.address(), symbol);
    }

    // --- [ nk_button_image_styled ] ---

    /** {@code nk_bool nk_button_image_styled(struct nk_context * ctx, struct nk_style_button const * style, struct nk_image img)} */
    public static boolean nnk_button_image_styled(long ctx, long style, long img) {
        return $.button_image_styled(ctx, style, NkImage.$.ofAddress(img));
    }

    /** {@code nk_bool nk_button_image_styled(struct nk_context * ctx, struct nk_style_button const * style, struct nk_image img)} */
    public static @NativeType("nk_bool") boolean nk_button_image_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("struct nk_image") NkImage img) {
        return nnk_button_image_styled(ctx.address(), style.address(), img.address());
    }

    // --- [ nk_button_symbol_text_styled ] ---

    /** {@code nk_bool nk_button_symbol_text_styled(struct nk_context * ctx, struct nk_style_button const * style, enum nk_symbol_type symbol, char const * title, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol_text_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer title, int len, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.button_symbol_text_styled(ctx.address(), style.address(), symbol, memAddress(title), len, alignment);
    }

    /** {@code nk_bool nk_button_symbol_text_styled(struct nk_context * ctx, struct nk_style_button const * style, enum nk_symbol_type symbol, char const * title, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol_text_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence title, int len, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.button_symbol_text_styled(ctx.address(), style.address(), symbol, titleEncoded, len, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_symbol_label_styled ] ---

    /** {@code nk_bool nk_button_symbol_label_styled(struct nk_context * ctx, struct nk_style_button const * style, enum nk_symbol_type symbol, char const * title, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol_label_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.button_symbol_label_styled(ctx.address(), style.address(), symbol, memAddress(title), text_alignment);
    }

    /** {@code nk_bool nk_button_symbol_label_styled(struct nk_context * ctx, struct nk_style_button const * style, enum nk_symbol_type symbol, char const * title, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_symbol_label_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int text_alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.button_symbol_label_styled(ctx.address(), style.address(), symbol, titleEncoded, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_image_label_styled ] ---

    /** {@code nk_bool nk_button_image_label_styled(struct nk_context * ctx, struct nk_style_button const * style, struct nk_image img, char const * title, nk_flags text_alignment)} */
    public static boolean nnk_button_image_label_styled(long ctx, long style, long img, long title, int text_alignment) {
        return $.button_image_label_styled(ctx, style, NkImage.$.ofAddress(img), title, text_alignment);
    }

    /** {@code nk_bool nk_button_image_label_styled(struct nk_context * ctx, struct nk_style_button const * style, struct nk_image img, char const * title, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_image_label_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            checkNT1(title);
        }
        return nnk_button_image_label_styled(ctx.address(), style.address(), img.address(), memAddress(title), text_alignment);
    }

    /** {@code nk_bool nk_button_image_label_styled(struct nk_context * ctx, struct nk_style_button const * style, struct nk_image img, char const * title, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_image_label_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int text_alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return nnk_button_image_label_styled(ctx.address(), style.address(), img.address(), titleEncoded, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_button_image_text_styled ] ---

    /** {@code nk_bool nk_button_image_text_styled(struct nk_context * ctx, struct nk_style_button const * style, struct nk_image img, char const * title, int len, nk_flags alignment)} */
    public static boolean nnk_button_image_text_styled(long ctx, long style, long img, long title, int len, int alignment) {
        return $.button_image_text_styled(ctx, style, NkImage.$.ofAddress(img), title, len, alignment);
    }

    /** {@code nk_bool nk_button_image_text_styled(struct nk_context * ctx, struct nk_style_button const * style, struct nk_image img, char const * title, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_image_text_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer title, int len, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(title);
        }
        return nnk_button_image_text_styled(ctx.address(), style.address(), img.address(), memAddress(title), len, alignment);
    }

    /** {@code nk_bool nk_button_image_text_styled(struct nk_context * ctx, struct nk_style_button const * style, struct nk_image img, char const * title, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_button_image_text_styled(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_button const *") NkStyleButton style, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence title, int len, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return nnk_button_image_text_styled(ctx.address(), style.address(), img.address(), titleEncoded, len, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_check_label ] ---

    /** {@code nk_bool nk_check_label(struct nk_context * ctx, char const * str, nk_bool active)} */
    public static @NativeType("nk_bool") boolean nk_check_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool") boolean active) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.check_label(ctx.address(), memAddress(str), active);
    }

    /** {@code nk_bool nk_check_label(struct nk_context * ctx, char const * str, nk_bool active)} */
    public static @NativeType("nk_bool") boolean nk_check_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool") boolean active) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.check_label(ctx.address(), strEncoded, active);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_check_text ] ---

    /** {@code nk_bool nk_check_text(struct nk_context * ctx, char const * str, int len, nk_bool active)} */
    public static @NativeType("nk_bool") boolean nk_check_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool") boolean active) {
        return $.check_text(ctx.address(), memAddress(str), str.remaining(), active);
    }

    /** {@code nk_bool nk_check_text(struct nk_context * ctx, char const * str, int len, nk_bool active)} */
    public static @NativeType("nk_bool") boolean nk_check_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool") boolean active) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.check_text(ctx.address(), strEncoded, strEncodedLength, active);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_check_text_align ] ---

    /** {@code nk_bool nk_check_text_align(struct nk_context * ctx, char const * str, int len, nk_bool active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_check_text_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool") boolean active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        return $.check_text_align(ctx.address(), memAddress(str), str.remaining(), active, widget_alignment, text_alignment);
    }

    /** {@code nk_bool nk_check_text_align(struct nk_context * ctx, char const * str, int len, nk_bool active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_check_text_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool") boolean active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.check_text_align(ctx.address(), strEncoded, strEncodedLength, active, widget_alignment, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_check_flags_label ] ---

    /** {@code unsigned int nk_check_flags_label(struct nk_context * ctx, char const * str, unsigned int flags, unsigned int value)} */
    public static @NativeType("unsigned int") int nk_check_flags_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("unsigned int") int flags, @NativeType("unsigned int") int value) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.check_flags_label(ctx.address(), memAddress(str), flags, value);
    }

    /** {@code unsigned int nk_check_flags_label(struct nk_context * ctx, char const * str, unsigned int flags, unsigned int value)} */
    public static @NativeType("unsigned int") int nk_check_flags_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("unsigned int") int flags, @NativeType("unsigned int") int value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.check_flags_label(ctx.address(), strEncoded, flags, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_check_flags_text ] ---

    /** {@code unsigned int nk_check_flags_text(struct nk_context * ctx, char const * str, int len, unsigned int flags, unsigned int value)} */
    public static @NativeType("unsigned int") int nk_check_flags_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("unsigned int") int flags, @NativeType("unsigned int") int value) {
        return $.check_flags_text(ctx.address(), memAddress(str), str.remaining(), flags, value);
    }

    /** {@code unsigned int nk_check_flags_text(struct nk_context * ctx, char const * str, int len, unsigned int flags, unsigned int value)} */
    public static @NativeType("unsigned int") int nk_check_flags_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("unsigned int") int flags, @NativeType("unsigned int") int value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.check_flags_text(ctx.address(), strEncoded, strEncodedLength, flags, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_checkbox_label ] ---

    /** {@code nk_bool nk_checkbox_label(struct nk_context * ctx, char const * str, nk_bool * active)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool *") ByteBuffer active) {
        if (CHECKS) {
            checkNT1(str);
            check(active, 1);
        }
        return $.checkbox_label(ctx.address(), memAddress(str), memAddress(active));
    }

    /** {@code nk_bool nk_checkbox_label(struct nk_context * ctx, char const * str, nk_bool * active)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool *") ByteBuffer active) {
        if (CHECKS) {
            check(active, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.checkbox_label(ctx.address(), strEncoded, memAddress(active));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_checkbox_label_align ] ---

    /** {@code nk_bool nk_checkbox_label_align(struct nk_context * ctx, char const * str, nk_bool * active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_label_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool *") ByteBuffer active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            checkNT1(str);
            check(active, 1);
        }
        return $.checkbox_label_align(ctx.address(), memAddress(str), memAddress(active), widget_alignment, text_alignment);
    }

    /** {@code nk_bool nk_checkbox_label_align(struct nk_context * ctx, char const * str, nk_bool * active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_label_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool *") ByteBuffer active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            check(active, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.checkbox_label_align(ctx.address(), strEncoded, memAddress(active), widget_alignment, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_checkbox_text ] ---

    /** {@code nk_bool nk_checkbox_text(struct nk_context * ctx, char const * str, int len, nk_bool * active)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool *") ByteBuffer active) {
        if (CHECKS) {
            check(active, 1);
        }
        return $.checkbox_text(ctx.address(), memAddress(str), str.remaining(), memAddress(active));
    }

    /** {@code nk_bool nk_checkbox_text(struct nk_context * ctx, char const * str, int len, nk_bool * active)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool *") ByteBuffer active) {
        if (CHECKS) {
            check(active, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.checkbox_text(ctx.address(), strEncoded, strEncodedLength, memAddress(active));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_checkbox_text_align ] ---

    /** {@code nk_bool nk_checkbox_text_align(struct nk_context * ctx, char const * str, int len, nk_bool * active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_text_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool *") ByteBuffer active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            check(active, 1);
        }
        return $.checkbox_text_align(ctx.address(), memAddress(str), str.remaining(), memAddress(active), widget_alignment, text_alignment);
    }

    /** {@code nk_bool nk_checkbox_text_align(struct nk_context * ctx, char const * str, int len, nk_bool * active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_text_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool *") ByteBuffer active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            check(active, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.checkbox_text_align(ctx.address(), strEncoded, strEncodedLength, memAddress(active), widget_alignment, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_checkbox_flags_label ] ---

    /** {@code nk_bool nk_checkbox_flags_label(struct nk_context * ctx, char const * str, unsigned int * flags, unsigned int value)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_flags_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("unsigned int *") IntBuffer flags, @NativeType("unsigned int") int value) {
        if (CHECKS) {
            checkNT1(str);
            check(flags, 1);
        }
        return $.checkbox_flags_label(ctx.address(), memAddress(str), memAddress(flags), value);
    }

    /** {@code nk_bool nk_checkbox_flags_label(struct nk_context * ctx, char const * str, unsigned int * flags, unsigned int value)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_flags_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("unsigned int *") IntBuffer flags, @NativeType("unsigned int") int value) {
        if (CHECKS) {
            check(flags, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.checkbox_flags_label(ctx.address(), strEncoded, memAddress(flags), value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_checkbox_flags_text ] ---

    /** {@code nk_bool nk_checkbox_flags_text(struct nk_context * ctx, char const * str, int len, unsigned int * flags, unsigned int value)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_flags_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("unsigned int *") IntBuffer flags, @NativeType("unsigned int") int value) {
        if (CHECKS) {
            check(flags, 1);
        }
        return $.checkbox_flags_text(ctx.address(), memAddress(str), str.remaining(), memAddress(flags), value);
    }

    /** {@code nk_bool nk_checkbox_flags_text(struct nk_context * ctx, char const * str, int len, unsigned int * flags, unsigned int value)} */
    public static @NativeType("nk_bool") boolean nk_checkbox_flags_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("unsigned int *") IntBuffer flags, @NativeType("unsigned int") int value) {
        if (CHECKS) {
            check(flags, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.checkbox_flags_text(ctx.address(), strEncoded, strEncodedLength, memAddress(flags), value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_radio_label ] ---

    /** {@code nk_bool nk_radio_label(struct nk_context * ctx, char const * str, nk_bool * active)} */
    public static @NativeType("nk_bool") boolean nk_radio_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool *") ByteBuffer active) {
        if (CHECKS) {
            checkNT1(str);
            check(active, 1);
        }
        return $.radio_label(ctx.address(), memAddress(str), memAddress(active));
    }

    /** {@code nk_bool nk_radio_label(struct nk_context * ctx, char const * str, nk_bool * active)} */
    public static @NativeType("nk_bool") boolean nk_radio_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool *") ByteBuffer active) {
        if (CHECKS) {
            check(active, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.radio_label(ctx.address(), strEncoded, memAddress(active));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_radio_label_align ] ---

    /** {@code nk_bool nk_radio_label_align(struct nk_context * ctx, char const * str, nk_bool * active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_radio_label_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool *") ByteBuffer active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            checkNT1(str);
            check(active, 1);
        }
        return $.radio_label_align(ctx.address(), memAddress(str), memAddress(active), widget_alignment, text_alignment);
    }

    /** {@code nk_bool nk_radio_label_align(struct nk_context * ctx, char const * str, nk_bool * active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_radio_label_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool *") ByteBuffer active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            check(active, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.radio_label_align(ctx.address(), strEncoded, memAddress(active), widget_alignment, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_radio_text ] ---

    /** {@code nk_bool nk_radio_text(struct nk_context * ctx, char const * str, int len, nk_bool * active)} */
    public static @NativeType("nk_bool") boolean nk_radio_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool *") ByteBuffer active) {
        if (CHECKS) {
            check(active, 1);
        }
        return $.radio_text(ctx.address(), memAddress(str), str.remaining(), memAddress(active));
    }

    /** {@code nk_bool nk_radio_text(struct nk_context * ctx, char const * str, int len, nk_bool * active)} */
    public static @NativeType("nk_bool") boolean nk_radio_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool *") ByteBuffer active) {
        if (CHECKS) {
            check(active, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.radio_text(ctx.address(), strEncoded, strEncodedLength, memAddress(active));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_radio_text_align ] ---

    /** {@code nk_bool nk_radio_text_align(struct nk_context * ctx, char const * str, int len, nk_bool * active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_radio_text_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool *") ByteBuffer active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            check(active, 1);
        }
        return $.radio_text_align(ctx.address(), memAddress(str), str.remaining(), memAddress(active), widget_alignment, text_alignment);
    }

    /** {@code nk_bool nk_radio_text_align(struct nk_context * ctx, char const * str, int len, nk_bool * active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_radio_text_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool *") ByteBuffer active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            check(active, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.radio_text_align(ctx.address(), strEncoded, strEncodedLength, memAddress(active), widget_alignment, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_option_label ] ---

    /** {@code nk_bool nk_option_label(struct nk_context * ctx, char const * str, nk_bool active)} */
    public static @NativeType("nk_bool") boolean nk_option_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool") boolean active) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.option_label(ctx.address(), memAddress(str), active);
    }

    /** {@code nk_bool nk_option_label(struct nk_context * ctx, char const * str, nk_bool active)} */
    public static @NativeType("nk_bool") boolean nk_option_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool") boolean active) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.option_label(ctx.address(), strEncoded, active);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_option_label_align ] ---

    /** {@code nk_bool nk_option_label_align(struct nk_context * ctx, char const * str, nk_bool active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_option_label_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool") boolean active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.option_label_align(ctx.address(), memAddress(str), active, widget_alignment, text_alignment);
    }

    /** {@code nk_bool nk_option_label_align(struct nk_context * ctx, char const * str, nk_bool active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_option_label_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool") boolean active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.option_label_align(ctx.address(), strEncoded, active, widget_alignment, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_option_text ] ---

    /** {@code nk_bool nk_option_text(struct nk_context * ctx, char const * str, int len, nk_bool active)} */
    public static @NativeType("nk_bool") boolean nk_option_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool") boolean active) {
        return $.option_text(ctx.address(), memAddress(str), str.remaining(), active);
    }

    /** {@code nk_bool nk_option_text(struct nk_context * ctx, char const * str, int len, nk_bool active)} */
    public static @NativeType("nk_bool") boolean nk_option_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool") boolean active) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.option_text(ctx.address(), strEncoded, strEncodedLength, active);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_option_text_align ] ---

    /** {@code nk_bool nk_option_text_align(struct nk_context * ctx, char const * str, int len, nk_bool active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_option_text_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_bool") boolean active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        return $.option_text_align(ctx.address(), memAddress(str), str.remaining(), active, widget_alignment, text_alignment);
    }

    /** {@code nk_bool nk_option_text_align(struct nk_context * ctx, char const * str, int len, nk_bool active, nk_flags widget_alignment, nk_flags text_alignment)} */
    public static @NativeType("nk_bool") boolean nk_option_text_align(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_bool") boolean active, @NativeType("nk_flags") int widget_alignment, @NativeType("nk_flags") int text_alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.option_text_align(ctx.address(), strEncoded, strEncodedLength, active, widget_alignment, text_alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_selectable_label ] ---

    /** {@code nk_bool nk_selectable_label(struct nk_context * ctx, char const * str, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(str);
            check(value, 1);
        }
        return $.selectable_label(ctx.address(), memAddress(str), align, memAddress(value));
    }

    /** {@code nk_bool nk_selectable_label(struct nk_context * ctx, char const * str, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.selectable_label(ctx.address(), strEncoded, align, memAddress(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_selectable_text ] ---

    /** {@code nk_bool nk_selectable_text(struct nk_context * ctx, char const * str, int len, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.selectable_text(ctx.address(), memAddress(str), str.remaining(), align, memAddress(value));
    }

    /** {@code nk_bool nk_selectable_text(struct nk_context * ctx, char const * str, int len, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.selectable_text(ctx.address(), strEncoded, strEncodedLength, align, memAddress(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_selectable_image_label ] ---

    /** {@code nk_bool nk_selectable_image_label(struct nk_context * ctx, struct nk_image img, char const * str, nk_flags align, nk_bool * value)} */
    public static boolean nnk_selectable_image_label(long ctx, long img, long str, int align, long value) {
        return $.selectable_image_label(ctx, NkImage.$.ofAddress(img), str, align, value);
    }

    /** {@code nk_bool nk_selectable_image_label(struct nk_context * ctx, struct nk_image img, char const * str, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(str);
            check(value, 1);
        }
        return nnk_selectable_image_label(ctx.address(), img.address(), memAddress(str), align, memAddress(value));
    }

    /** {@code nk_bool nk_selectable_image_label(struct nk_context * ctx, struct nk_image img, char const * str, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return nnk_selectable_image_label(ctx.address(), img.address(), strEncoded, align, memAddress(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_selectable_image_text ] ---

    /** {@code nk_bool nk_selectable_image_text(struct nk_context * ctx, struct nk_image img, char const * str, int len, nk_flags align, nk_bool * value)} */
    public static boolean nnk_selectable_image_text(long ctx, long img, long str, int len, int align, long value) {
        return $.selectable_image_text(ctx, NkImage.$.ofAddress(img), str, len, align, value);
    }

    /** {@code nk_bool nk_selectable_image_text(struct nk_context * ctx, struct nk_image img, char const * str, int len, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return nnk_selectable_image_text(ctx.address(), img.address(), memAddress(str), str.remaining(), align, memAddress(value));
    }

    /** {@code nk_bool nk_selectable_image_text(struct nk_context * ctx, struct nk_image img, char const * str, int len, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return nnk_selectable_image_text(ctx.address(), img.address(), strEncoded, strEncodedLength, align, memAddress(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_selectable_symbol_label ] ---

    /** {@code nk_bool nk_selectable_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * str, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(str);
            check(value, 1);
        }
        return $.selectable_symbol_label(ctx.address(), symbol, memAddress(str), align, memAddress(value));
    }

    /** {@code nk_bool nk_selectable_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * str, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.selectable_symbol_label(ctx.address(), symbol, strEncoded, align, memAddress(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_selectable_symbol_text ] ---

    /** {@code nk_bool nk_selectable_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * str, int len, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.selectable_symbol_text(ctx.address(), symbol, memAddress(str), str.remaining(), align, memAddress(value));
    }

    /** {@code nk_bool nk_selectable_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * str, int len, nk_flags align, nk_bool * value)} */
    public static @NativeType("nk_bool") boolean nk_selectable_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.selectable_symbol_text(ctx.address(), symbol, strEncoded, strEncodedLength, align, memAddress(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_select_label ] ---

    /** {@code nk_bool nk_select_label(struct nk_context * ctx, char const * str, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.select_label(ctx.address(), memAddress(str), align, value);
    }

    /** {@code nk_bool nk_select_label(struct nk_context * ctx, char const * str, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.select_label(ctx.address(), strEncoded, align, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_select_text ] ---

    /** {@code nk_bool nk_select_text(struct nk_context * ctx, char const * str, int len, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        return $.select_text(ctx.address(), memAddress(str), str.remaining(), align, value);
    }

    /** {@code nk_bool nk_select_text(struct nk_context * ctx, char const * str, int len, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.select_text(ctx.address(), strEncoded, strEncodedLength, align, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_select_image_label ] ---

    /** {@code nk_bool nk_select_image_label(struct nk_context * ctx, struct nk_image img, char const * str, nk_flags align, nk_bool value)} */
    public static boolean nnk_select_image_label(long ctx, long img, long str, int align, boolean value) {
        return $.select_image_label(ctx, NkImage.$.ofAddress(img), str, align, value);
    }

    /** {@code nk_bool nk_select_image_label(struct nk_context * ctx, struct nk_image img, char const * str, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        if (CHECKS) {
            checkNT1(str);
        }
        return nnk_select_image_label(ctx.address(), img.address(), memAddress(str), align, value);
    }

    /** {@code nk_bool nk_select_image_label(struct nk_context * ctx, struct nk_image img, char const * str, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return nnk_select_image_label(ctx.address(), img.address(), strEncoded, align, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_select_image_text ] ---

    /** {@code nk_bool nk_select_image_text(struct nk_context * ctx, struct nk_image img, char const * str, int len, nk_flags align, nk_bool value)} */
    public static boolean nnk_select_image_text(long ctx, long img, long str, int len, int align, boolean value) {
        return $.select_image_text(ctx, NkImage.$.ofAddress(img), str, len, align, value);
    }

    /** {@code nk_bool nk_select_image_text(struct nk_context * ctx, struct nk_image img, char const * str, int len, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        return nnk_select_image_text(ctx.address(), img.address(), memAddress(str), str.remaining(), align, value);
    }

    /** {@code nk_bool nk_select_image_text(struct nk_context * ctx, struct nk_image img, char const * str, int len, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return nnk_select_image_text(ctx.address(), img.address(), strEncoded, strEncodedLength, align, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_select_symbol_label ] ---

    /** {@code nk_bool nk_select_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * str, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.select_symbol_label(ctx.address(), symbol, memAddress(str), align, value);
    }

    /** {@code nk_bool nk_select_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * str, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.select_symbol_label(ctx.address(), symbol, strEncoded, align, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_select_symbol_text ] ---

    /** {@code nk_bool nk_select_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * str, int len, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        return $.select_symbol_text(ctx.address(), symbol, memAddress(str), str.remaining(), align, value);
    }

    /** {@code nk_bool nk_select_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * str, int len, nk_flags align, nk_bool value)} */
    public static @NativeType("nk_bool") boolean nk_select_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence str, @NativeType("nk_flags") int align, @NativeType("nk_bool") boolean value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var strEncodedLength = stack.nUTF8(str, false);
            var strEncoded = stack.getPointerAddress();
            return $.select_symbol_text(ctx.address(), symbol, strEncoded, strEncodedLength, align, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_slide_float ] ---

    /** {@code float nk_slide_float(struct nk_context * ctx, float min, float val, float max, float step)} */
    public static float nk_slide_float(@NativeType("struct nk_context *") NkContext ctx, float min, float val, float max, float step) {
        return $.slide_float(ctx.address(), min, val, max, step);
    }

    // --- [ nk_slide_int ] ---

    /** {@code int nk_slide_int(struct nk_context * ctx, int min, int val, int max, int step)} */
    public static int nk_slide_int(@NativeType("struct nk_context *") NkContext ctx, int min, int val, int max, int step) {
        return $.slide_int(ctx.address(), min, val, max, step);
    }

    // --- [ nk_slider_float ] ---

    /** {@code nk_bool nk_slider_float(struct nk_context * ctx, float min, float * val, float max, float step)} */
    public static @NativeType("nk_bool") boolean nk_slider_float(@NativeType("struct nk_context *") NkContext ctx, float min, @NativeType("float *") FloatBuffer val, float max, float step) {
        if (CHECKS) {
            check(val, 1);
        }
        return $.slider_float(ctx.address(), min, memAddress(val), max, step);
    }

    // --- [ nk_slider_int ] ---

    /** {@code nk_bool nk_slider_int(struct nk_context * ctx, int min, int * val, int max, int step)} */
    public static @NativeType("nk_bool") boolean nk_slider_int(@NativeType("struct nk_context *") NkContext ctx, int min, @NativeType("int *") IntBuffer val, int max, int step) {
        if (CHECKS) {
            check(val, 1);
        }
        return $.slider_int(ctx.address(), min, memAddress(val), max, step);
    }

    // --- [ nk_knob_float ] ---

    /** {@code nk_bool nk_knob_float(struct nk_context * ctx, float min, float * val, float max, float step, enum nk_heading zero_direction, float dead_zone_degrees)} */
    public static @NativeType("nk_bool") boolean nk_knob_float(@NativeType("struct nk_context *") NkContext ctx, float min, @NativeType("float *") FloatBuffer val, float max, float step, @NativeType("enum nk_heading") int zero_direction, float dead_zone_degrees) {
        if (CHECKS) {
            check(val, 1);
        }
        return $.knob_float(ctx.address(), min, memAddress(val), max, step, zero_direction, dead_zone_degrees);
    }

    // --- [ nk_knob_int ] ---

    /** {@code nk_bool nk_knob_int(struct nk_context * ctx, int min, int * val, int max, int step, enum nk_heading zero_direction, float dead_zone_degrees)} */
    public static @NativeType("nk_bool") boolean nk_knob_int(@NativeType("struct nk_context *") NkContext ctx, int min, @NativeType("int *") IntBuffer val, int max, int step, @NativeType("enum nk_heading") int zero_direction, float dead_zone_degrees) {
        if (CHECKS) {
            check(val, 1);
        }
        return $.knob_int(ctx.address(), min, memAddress(val), max, step, zero_direction, dead_zone_degrees);
    }

    // --- [ nk_progress ] ---

    /** {@code nk_bool nk_progress(struct nk_context * ctx, nk_size * cur, nk_size max, nk_bool modifyable)} */
    public static @NativeType("nk_bool") boolean nk_progress(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_size *") PointerBuffer cur, @NativeType("nk_size") long max, @NativeType("nk_bool") boolean modifyable) {
        if (CHECKS) {
            check(cur, 1);
        }
        return $.progress(ctx.address(), memAddress(cur), max, modifyable);
    }

    // --- [ nk_prog ] ---

    /** {@code nk_size nk_prog(struct nk_context * ctx, nk_size cur, nk_size max, nk_bool modifyable)} */
    public static @NativeType("nk_size") long nk_prog(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_size") long cur, @NativeType("nk_size") long max, @NativeType("nk_bool") boolean modifyable) {
        return $.prog(ctx.address(), cur, max, modifyable);
    }

    // --- [ nk_color_picker ] ---

    /** {@code struct nk_colorf nk_color_picker(struct nk_context * ctx, struct nk_colorf color, enum nk_color_format fmt)} */
    public static void nnk_color_picker(long ctx, long color, int fmt) {
        $.color_picker((__size, _) -> MemorySegment.ofAddress(color).reinterpret(__size), ctx, NkColorf.$.ofAddress(color), fmt);
    }

    /** {@code struct nk_colorf nk_color_picker(struct nk_context * ctx, struct nk_colorf color, enum nk_color_format fmt)} */
    public static @NativeType("struct nk_colorf") NkColorf nk_color_picker(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_colorf") NkColorf color, @NativeType("enum nk_color_format") int fmt) {
        nnk_color_picker(ctx.address(), color.address(), fmt);
        return color;
    }

    // --- [ nk_color_pick ] ---

    /** {@code nk_bool nk_color_pick(struct nk_context * ctx, struct nk_colorf * color, enum nk_color_format fmt)} */
    public static @NativeType("nk_bool") boolean nk_color_pick(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_colorf *") NkColorf color, @NativeType("enum nk_color_format") int fmt) {
        return $.color_pick(ctx.address(), color.address(), fmt);
    }

    // --- [ nk_property_int ] ---

    /** {@code nk_bool nk_property_int(struct nk_context * ctx, char const * name, int min, int * val, int max, int step, float inc_per_pixel)} */
    public static @NativeType("nk_bool") boolean nk_property_int(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, int min, @NativeType("int *") IntBuffer val, int max, int step, float inc_per_pixel) {
        if (CHECKS) {
            checkNT1(name);
            check(val, 1);
        }
        return $.property_int(ctx.address(), memAddress(name), min, memAddress(val), max, step, inc_per_pixel);
    }

    /** {@code nk_bool nk_property_int(struct nk_context * ctx, char const * name, int min, int * val, int max, int step, float inc_per_pixel)} */
    public static @NativeType("nk_bool") boolean nk_property_int(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, int min, @NativeType("int *") IntBuffer val, int max, int step, float inc_per_pixel) {
        if (CHECKS) {
            check(val, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.property_int(ctx.address(), nameEncoded, min, memAddress(val), max, step, inc_per_pixel);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_property_float ] ---

    /** {@code nk_bool nk_property_float(struct nk_context * ctx, char const * name, float min, float * val, float max, float step, float inc_per_pixel)} */
    public static @NativeType("nk_bool") boolean nk_property_float(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, float min, @NativeType("float *") FloatBuffer val, float max, float step, float inc_per_pixel) {
        if (CHECKS) {
            checkNT1(name);
            check(val, 1);
        }
        return $.property_float(ctx.address(), memAddress(name), min, memAddress(val), max, step, inc_per_pixel);
    }

    /** {@code nk_bool nk_property_float(struct nk_context * ctx, char const * name, float min, float * val, float max, float step, float inc_per_pixel)} */
    public static @NativeType("nk_bool") boolean nk_property_float(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, float min, @NativeType("float *") FloatBuffer val, float max, float step, float inc_per_pixel) {
        if (CHECKS) {
            check(val, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.property_float(ctx.address(), nameEncoded, min, memAddress(val), max, step, inc_per_pixel);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_property_double ] ---

    /** {@code nk_bool nk_property_double(struct nk_context * ctx, char const * name, double min, double * val, double max, double step, float inc_per_pixel)} */
    public static @NativeType("nk_bool") boolean nk_property_double(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, double min, @NativeType("double *") DoubleBuffer val, double max, double step, float inc_per_pixel) {
        if (CHECKS) {
            checkNT1(name);
            check(val, 1);
        }
        return $.property_double(ctx.address(), memAddress(name), min, memAddress(val), max, step, inc_per_pixel);
    }

    /** {@code nk_bool nk_property_double(struct nk_context * ctx, char const * name, double min, double * val, double max, double step, float inc_per_pixel)} */
    public static @NativeType("nk_bool") boolean nk_property_double(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, double min, @NativeType("double *") DoubleBuffer val, double max, double step, float inc_per_pixel) {
        if (CHECKS) {
            check(val, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.property_double(ctx.address(), nameEncoded, min, memAddress(val), max, step, inc_per_pixel);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_propertyi ] ---

    /** {@code int nk_propertyi(struct nk_context * ctx, char const * name, int min, int val, int max, int step, float inc_per_pixel)} */
    public static int nk_propertyi(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, int min, int val, int max, int step, float inc_per_pixel) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.propertyi(ctx.address(), memAddress(name), min, val, max, step, inc_per_pixel);
    }

    /** {@code int nk_propertyi(struct nk_context * ctx, char const * name, int min, int val, int max, int step, float inc_per_pixel)} */
    public static int nk_propertyi(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, int min, int val, int max, int step, float inc_per_pixel) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.propertyi(ctx.address(), nameEncoded, min, val, max, step, inc_per_pixel);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_propertyf ] ---

    /** {@code float nk_propertyf(struct nk_context * ctx, char const * name, float min, float val, float max, float step, float inc_per_pixel)} */
    public static float nk_propertyf(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, float min, float val, float max, float step, float inc_per_pixel) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.propertyf(ctx.address(), memAddress(name), min, val, max, step, inc_per_pixel);
    }

    /** {@code float nk_propertyf(struct nk_context * ctx, char const * name, float min, float val, float max, float step, float inc_per_pixel)} */
    public static float nk_propertyf(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, float min, float val, float max, float step, float inc_per_pixel) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.propertyf(ctx.address(), nameEncoded, min, val, max, step, inc_per_pixel);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_propertyd ] ---

    /** {@code double nk_propertyd(struct nk_context * ctx, char const * name, double min, double val, double max, double step, float inc_per_pixel)} */
    public static double nk_propertyd(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer name, double min, double val, double max, double step, float inc_per_pixel) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.propertyd(ctx.address(), memAddress(name), min, val, max, step, inc_per_pixel);
    }

    /** {@code double nk_propertyd(struct nk_context * ctx, char const * name, double min, double val, double max, double step, float inc_per_pixel)} */
    public static double nk_propertyd(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence name, double min, double val, double max, double step, float inc_per_pixel) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.propertyd(ctx.address(), nameEncoded, min, val, max, step, inc_per_pixel);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_edit_focus ] ---

    /** {@code void nk_edit_focus(struct nk_context * ctx, nk_flags flags)} */
    public static void nk_edit_focus(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_flags") int flags) {
        $.edit_focus(ctx.address(), flags);
    }

    // --- [ nk_edit_unfocus ] ---

    /** {@code void nk_edit_unfocus(struct nk_context * ctx)} */
    public static void nk_edit_unfocus(@NativeType("struct nk_context *") NkContext ctx) {
        $.edit_unfocus(ctx.address());
    }

    // --- [ nk_edit_string ] ---

    /** {@code nk_flags nk_edit_string(struct nk_context * ctx, nk_flags flags, char * memory, int * len, int max, nk_plugin_filter filter)} */
    public static @NativeType("nk_flags") int nk_edit_string(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_flags") int flags, @NativeType("char *") ByteBuffer memory, @NativeType("int *") IntBuffer len, int max, @Nullable @NativeType("nk_plugin_filter") NkPluginFilter filter) {
        if (CHECKS) {
            checkNT1(memory);
            check(len, 1);
        }
        return $.edit_string(ctx.address(), flags, memAddress(memory), memAddress(len), max, memAddressSafe(filter));
    }

    /** {@code nk_flags nk_edit_string(struct nk_context * ctx, nk_flags flags, char * memory, int * len, int max, nk_plugin_filter filter)} */
    public static @NativeType("nk_flags") int nk_edit_string(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_flags") int flags, @NativeType("char *") CharSequence memory, @NativeType("int *") IntBuffer len, int max, @Nullable @NativeType("nk_plugin_filter") NkPluginFilter filter) {
        if (CHECKS) {
            check(len, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(memory, true);
            var memoryEncoded = stack.getPointerAddress();
            return $.edit_string(ctx.address(), flags, memoryEncoded, memAddress(len), max, memAddressSafe(filter));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_edit_buffer ] ---

    /** {@code nk_flags nk_edit_buffer(struct nk_context * ctx, nk_flags flags, struct nk_text_edit * edit, nk_plugin_filter filter)} */
    public static @NativeType("nk_flags") int nk_edit_buffer(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_flags") int flags, @NativeType("struct nk_text_edit *") NkTextEdit edit, @Nullable @NativeType("nk_plugin_filter") NkPluginFilter filter) {
        return $.edit_buffer(ctx.address(), flags, edit.address(), memAddressSafe(filter));
    }

    // --- [ nk_edit_string_zero_terminated ] ---

    /** {@code nk_flags nk_edit_string_zero_terminated(struct nk_context * ctx, nk_flags flags, char * buffer, int max, nk_plugin_filter filter)} */
    public static @NativeType("nk_flags") int nk_edit_string_zero_terminated(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_flags") int flags, @NativeType("char *") ByteBuffer buffer, int max, @Nullable @NativeType("nk_plugin_filter") NkPluginFilter filter) {
        if (CHECKS) {
            checkNT1(buffer);
        }
        return $.edit_string_zero_terminated(ctx.address(), flags, memAddress(buffer), max, memAddressSafe(filter));
    }

    /** {@code nk_flags nk_edit_string_zero_terminated(struct nk_context * ctx, nk_flags flags, char * buffer, int max, nk_plugin_filter filter)} */
    public static @NativeType("nk_flags") int nk_edit_string_zero_terminated(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_flags") int flags, @NativeType("char *") CharSequence buffer, int max, @Nullable @NativeType("nk_plugin_filter") NkPluginFilter filter) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(buffer, true);
            var bufferEncoded = stack.getPointerAddress();
            return $.edit_string_zero_terminated(ctx.address(), flags, bufferEncoded, max, memAddressSafe(filter));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_chart_begin ] ---

    /** {@code nk_bool nk_chart_begin(struct nk_context * ctx, enum nk_chart_type type, int num, float min, float max)} */
    public static @NativeType("nk_bool") boolean nk_chart_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_chart_type") int type, int num, float min, float max) {
        return $.chart_begin(ctx.address(), type, num, min, max);
    }

    // --- [ nk_chart_begin_colored ] ---

    /** {@code nk_bool nk_chart_begin_colored(struct nk_context * ctx, enum nk_chart_type type, struct nk_color color, struct nk_color active, int num, float min, float max)} */
    public static boolean nnk_chart_begin_colored(long ctx, int type, long color, long active, int num, float min, float max) {
        return $.chart_begin_colored(ctx, type, NkColor.$.ofAddress(color), NkColor.$.ofAddress(active), num, min, max);
    }

    /** {@code nk_bool nk_chart_begin_colored(struct nk_context * ctx, enum nk_chart_type type, struct nk_color color, struct nk_color active, int num, float min, float max)} */
    public static @NativeType("nk_bool") boolean nk_chart_begin_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_chart_type") int type, @NativeType("struct nk_color") NkColor color, @NativeType("struct nk_color") NkColor active, int num, float min, float max) {
        return nnk_chart_begin_colored(ctx.address(), type, color.address(), active.address(), num, min, max);
    }

    // --- [ nk_chart_add_slot ] ---

    /** {@code void nk_chart_add_slot(struct nk_context * ctx, enum nk_chart_type type, int count, float min_value, float max_value)} */
    public static void nk_chart_add_slot(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_chart_type") int type, int count, float min_value, float max_value) {
        $.chart_add_slot(ctx.address(), type, count, min_value, max_value);
    }

    // --- [ nk_chart_add_slot_colored ] ---

    /** {@code void nk_chart_add_slot_colored(struct nk_context * ctx, enum nk_chart_type type, struct nk_color color, struct nk_color active, int count, float min_value, float max_value)} */
    public static void nnk_chart_add_slot_colored(long ctx, int type, long color, long active, int count, float min_value, float max_value) {
        $.chart_add_slot_colored(ctx, type, NkColor.$.ofAddress(color), NkColor.$.ofAddress(active), count, min_value, max_value);
    }

    /** {@code void nk_chart_add_slot_colored(struct nk_context * ctx, enum nk_chart_type type, struct nk_color color, struct nk_color active, int count, float min_value, float max_value)} */
    public static void nk_chart_add_slot_colored(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_chart_type") int type, @NativeType("struct nk_color") NkColor color, @NativeType("struct nk_color") NkColor active, int count, float min_value, float max_value) {
        nnk_chart_add_slot_colored(ctx.address(), type, color.address(), active.address(), count, min_value, max_value);
    }

    // --- [ nk_chart_push ] ---

    /** {@code nk_flags nk_chart_push(struct nk_context * ctx, float value)} */
    public static @NativeType("nk_flags") int nk_chart_push(@NativeType("struct nk_context *") NkContext ctx, float value) {
        return $.chart_push(ctx.address(), value);
    }

    // --- [ nk_chart_push_slot ] ---

    /** {@code nk_flags nk_chart_push_slot(struct nk_context * ctx, float value, int slot)} */
    public static @NativeType("nk_flags") int nk_chart_push_slot(@NativeType("struct nk_context *") NkContext ctx, float value, int slot) {
        return $.chart_push_slot(ctx.address(), value, slot);
    }

    // --- [ nk_chart_end ] ---

    /** {@code void nk_chart_end(struct nk_context * ctx)} */
    public static void nk_chart_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.chart_end(ctx.address());
    }

    // --- [ nk_plot ] ---

    /** {@code void nk_plot(struct nk_context * ctx, enum nk_chart_type type, float const * values, int count, int offset)} */
    public static void nk_plot(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_chart_type") int type, @NativeType("float const *") FloatBuffer values, int count, int offset) {
        if (CHECKS) {
            check(values, offset + count);
        }
        $.plot(ctx.address(), type, memAddress(values), count, offset);
    }

    // --- [ nk_plot_function ] ---

    /** {@code void nk_plot_function(struct nk_context * ctx, enum nk_chart_type type, void * userdata, nk_value_getter value_getter, int count, int offset)} */
    public static void nk_plot_function(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_chart_type") int type, @NativeType("void *") long userdata, @NativeType("nk_value_getter") NkValueGetter value_getter, int count, int offset) {
        $.plot_function(ctx.address(), type, userdata, value_getter.address(), count, offset);
    }

    // --- [ nk_popup_begin ] ---

    /** {@code nk_bool nk_popup_begin(struct nk_context * ctx, enum nk_popup_type type, char const * title, nk_flags flags, struct nk_rect rect)} */
    public static boolean nnk_popup_begin(long ctx, int type, long title, int flags, long rect) {
        return $.popup_begin(ctx, type, title, flags, NkRect.$.ofAddress(rect));
    }

    /** {@code nk_bool nk_popup_begin(struct nk_context * ctx, enum nk_popup_type type, char const * title, nk_flags flags, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_popup_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_popup_type") int type, @NativeType("char const *") ByteBuffer title, @NativeType("nk_flags") int flags, @NativeType("struct nk_rect") NkRect rect) {
        if (CHECKS) {
            checkNT1(title);
        }
        return nnk_popup_begin(ctx.address(), type, memAddress(title), flags, rect.address());
    }

    /** {@code nk_bool nk_popup_begin(struct nk_context * ctx, enum nk_popup_type type, char const * title, nk_flags flags, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_popup_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_popup_type") int type, @NativeType("char const *") CharSequence title, @NativeType("nk_flags") int flags, @NativeType("struct nk_rect") NkRect rect) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return nnk_popup_begin(ctx.address(), type, titleEncoded, flags, rect.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_popup_close ] ---

    /** {@code void nk_popup_close(struct nk_context * ctx)} */
    public static void nk_popup_close(@NativeType("struct nk_context *") NkContext ctx) {
        $.popup_close(ctx.address());
    }

    // --- [ nk_popup_end ] ---

    /** {@code void nk_popup_end(struct nk_context * ctx)} */
    public static void nk_popup_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.popup_end(ctx.address());
    }

    // --- [ nk_popup_get_scroll ] ---

    /** {@code void nk_popup_get_scroll(struct nk_context const * ctx, nk_uint * offset_x, nk_uint * offset_y)} */
    public static void nk_popup_get_scroll(@NativeType("struct nk_context const *") NkContext ctx, @Nullable @NativeType("nk_uint *") IntBuffer offset_x, @Nullable @NativeType("nk_uint *") IntBuffer offset_y) {
        if (CHECKS) {
            checkSafe(offset_x, 1);
            checkSafe(offset_y, 1);
        }
        $.popup_get_scroll(ctx.address(), memAddressSafe(offset_x), memAddressSafe(offset_y));
    }

    // --- [ nk_popup_set_scroll ] ---

    /** {@code void nk_popup_set_scroll(struct nk_context * ctx, nk_uint offset_x, nk_uint offset_y)} */
    public static void nk_popup_set_scroll(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_uint") int offset_x, @NativeType("nk_uint") int offset_y) {
        $.popup_set_scroll(ctx.address(), offset_x, offset_y);
    }

    // --- [ nk_combo ] ---

    /** {@code int nk_combo(struct nk_context * ctx, char const * const * items, int count, int selected, int item_height, struct nk_vec2 size)} */
    public static int nnk_combo(long ctx, long items, int count, int selected, int item_height, long size) {
        return $.combo(ctx, items, count, selected, item_height, NkVec2.$.ofAddress(size));
    }

    /** {@code int nk_combo(struct nk_context * ctx, char const * const * items, int count, int selected, int item_height, struct nk_vec2 size)} */
    public static int nk_combo(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const * const *") PointerBuffer items, int selected, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_combo(ctx.address(), memAddress(items), items.remaining(), selected, item_height, size.address());
    }

    // --- [ nk_combo_separator ] ---

    /** {@code int nk_combo_separator(struct nk_context * ctx, char const * items_separated_by_separator, int separator, int selected, int count, int item_height, struct nk_vec2 size)} */
    public static int nnk_combo_separator(long ctx, long items_separated_by_separator, int separator, int selected, int count, int item_height, long size) {
        return $.combo_separator(ctx, items_separated_by_separator, separator, selected, count, item_height, NkVec2.$.ofAddress(size));
    }

    /** {@code int nk_combo_separator(struct nk_context * ctx, char const * items_separated_by_separator, int separator, int selected, int count, int item_height, struct nk_vec2 size)} */
    public static int nk_combo_separator(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer items_separated_by_separator, int separator, int selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(items_separated_by_separator);
        }
        return nnk_combo_separator(ctx.address(), memAddress(items_separated_by_separator), separator, selected, count, item_height, size.address());
    }

    /** {@code int nk_combo_separator(struct nk_context * ctx, char const * items_separated_by_separator, int separator, int selected, int count, int item_height, struct nk_vec2 size)} */
    public static int nk_combo_separator(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence items_separated_by_separator, int separator, int selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(items_separated_by_separator, true);
            var items_separated_by_separatorEncoded = stack.getPointerAddress();
            return nnk_combo_separator(ctx.address(), items_separated_by_separatorEncoded, separator, selected, count, item_height, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_string ] ---

    /** {@code int nk_combo_string(struct nk_context * ctx, char const * items_separated_by_zeros, int selected, int count, int item_height, struct nk_vec2 size)} */
    public static int nnk_combo_string(long ctx, long items_separated_by_zeros, int selected, int count, int item_height, long size) {
        return $.combo_string(ctx, items_separated_by_zeros, selected, count, item_height, NkVec2.$.ofAddress(size));
    }

    /** {@code int nk_combo_string(struct nk_context * ctx, char const * items_separated_by_zeros, int selected, int count, int item_height, struct nk_vec2 size)} */
    public static int nk_combo_string(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer items_separated_by_zeros, int selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(items_separated_by_zeros);
        }
        return nnk_combo_string(ctx.address(), memAddress(items_separated_by_zeros), selected, count, item_height, size.address());
    }

    /** {@code int nk_combo_string(struct nk_context * ctx, char const * items_separated_by_zeros, int selected, int count, int item_height, struct nk_vec2 size)} */
    public static int nk_combo_string(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence items_separated_by_zeros, int selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(items_separated_by_zeros, true);
            var items_separated_by_zerosEncoded = stack.getPointerAddress();
            return nnk_combo_string(ctx.address(), items_separated_by_zerosEncoded, selected, count, item_height, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_callback ] ---

    /** {@code int nk_combo_callback(struct nk_context * ctx, nk_item_getter item_getter, void * userdata, int selected, int count, int item_height, struct nk_vec2 size)} */
    public static int nnk_combo_callback(long ctx, long item_getter, long userdata, int selected, int count, int item_height, long size) {
        return $.combo_callback(ctx, item_getter, userdata, selected, count, item_height, NkVec2.$.ofAddress(size));
    }

    /** {@code int nk_combo_callback(struct nk_context * ctx, nk_item_getter item_getter, void * userdata, int selected, int count, int item_height, struct nk_vec2 size)} */
    public static int nk_combo_callback(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_item_getter") NkItemGetter item_getter, @NativeType("void *") long userdata, int selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_combo_callback(ctx.address(), item_getter.address(), userdata, selected, count, item_height, size.address());
    }

    // --- [ nk_combobox ] ---

    /** {@code nk_bool nk_combobox(struct nk_context * ctx, char const * const * items, int count, int * selected, int item_height, struct nk_vec2 size)} */
    public static boolean nnk_combobox(long ctx, long items, int count, long selected, int item_height, long size) {
        return $.combobox(ctx, items, count, selected, item_height, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combobox(struct nk_context * ctx, char const * const * items, int count, int * selected, int item_height, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combobox(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const * const *") PointerBuffer items, @NativeType("int *") IntBuffer selected, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            check(selected, 1);
        }
        return nnk_combobox(ctx.address(), memAddress(items), items.remaining(), memAddress(selected), item_height, size.address());
    }

    // --- [ nk_combobox_string ] ---

    /** {@code nk_bool nk_combobox_string(struct nk_context * ctx, char const * items_separated_by_zeros, int * selected, int count, int item_height, struct nk_vec2 size)} */
    public static boolean nnk_combobox_string(long ctx, long items_separated_by_zeros, long selected, int count, int item_height, long size) {
        return $.combobox_string(ctx, items_separated_by_zeros, selected, count, item_height, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combobox_string(struct nk_context * ctx, char const * items_separated_by_zeros, int * selected, int count, int item_height, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combobox_string(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer items_separated_by_zeros, @NativeType("int *") IntBuffer selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(items_separated_by_zeros);
            check(selected, 1);
        }
        return nnk_combobox_string(ctx.address(), memAddress(items_separated_by_zeros), memAddress(selected), count, item_height, size.address());
    }

    /** {@code nk_bool nk_combobox_string(struct nk_context * ctx, char const * items_separated_by_zeros, int * selected, int count, int item_height, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combobox_string(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence items_separated_by_zeros, @NativeType("int *") IntBuffer selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            check(selected, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(items_separated_by_zeros, true);
            var items_separated_by_zerosEncoded = stack.getPointerAddress();
            return nnk_combobox_string(ctx.address(), items_separated_by_zerosEncoded, memAddress(selected), count, item_height, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combobox_separator ] ---

    /** {@code nk_bool nk_combobox_separator(struct nk_context * ctx, char const * items_separated_by_separator, int separator, int * selected, int count, int item_height, struct nk_vec2 size)} */
    public static boolean nnk_combobox_separator(long ctx, long items_separated_by_separator, int separator, long selected, int count, int item_height, long size) {
        return $.combobox_separator(ctx, items_separated_by_separator, separator, selected, count, item_height, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combobox_separator(struct nk_context * ctx, char const * items_separated_by_separator, int separator, int * selected, int count, int item_height, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combobox_separator(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer items_separated_by_separator, int separator, @NativeType("int *") IntBuffer selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(items_separated_by_separator);
            check(selected, 1);
        }
        return nnk_combobox_separator(ctx.address(), memAddress(items_separated_by_separator), separator, memAddress(selected), count, item_height, size.address());
    }

    /** {@code nk_bool nk_combobox_separator(struct nk_context * ctx, char const * items_separated_by_separator, int separator, int * selected, int count, int item_height, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combobox_separator(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence items_separated_by_separator, int separator, @NativeType("int *") IntBuffer selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            check(selected, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(items_separated_by_separator, true);
            var items_separated_by_separatorEncoded = stack.getPointerAddress();
            return nnk_combobox_separator(ctx.address(), items_separated_by_separatorEncoded, separator, memAddress(selected), count, item_height, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combobox_callback ] ---

    /** {@code nk_bool nk_combobox_callback(struct nk_context * ctx, nk_item_getter item_getter, void * userdata, int * selected, int count, int item_height, struct nk_vec2 size)} */
    public static boolean nnk_combobox_callback(long ctx, long item_getter, long userdata, long selected, int count, int item_height, long size) {
        return $.combobox_callback(ctx, item_getter, userdata, selected, count, item_height, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combobox_callback(struct nk_context * ctx, nk_item_getter item_getter, void * userdata, int * selected, int count, int item_height, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combobox_callback(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_item_getter") NkItemGetter item_getter, @NativeType("void *") long userdata, @NativeType("int *") IntBuffer selected, int count, int item_height, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            check(selected, 1);
        }
        return nnk_combobox_callback(ctx.address(), item_getter.address(), userdata, memAddress(selected), count, item_height, size.address());
    }

    // --- [ nk_combo_begin_text ] ---

    /** {@code nk_bool nk_combo_begin_text(struct nk_context * ctx, char const * selected, int len, struct nk_vec2 size)} */
    public static boolean nnk_combo_begin_text(long ctx, long selected, int len, long size) {
        return $.combo_begin_text(ctx, selected, len, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combo_begin_text(struct nk_context * ctx, char const * selected, int len, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer selected, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_combo_begin_text(ctx.address(), memAddress(selected), selected.remaining(), size.address());
    }

    /** {@code nk_bool nk_combo_begin_text(struct nk_context * ctx, char const * selected, int len, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence selected, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var selectedEncodedLength = stack.nUTF8(selected, false);
            var selectedEncoded = stack.getPointerAddress();
            return nnk_combo_begin_text(ctx.address(), selectedEncoded, selectedEncodedLength, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_begin_label ] ---

    /** {@code nk_bool nk_combo_begin_label(struct nk_context * ctx, char const * selected, struct nk_vec2 size)} */
    public static boolean nnk_combo_begin_label(long ctx, long selected, long size) {
        return $.combo_begin_label(ctx, selected, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combo_begin_label(struct nk_context * ctx, char const * selected, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer selected, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(selected);
        }
        return nnk_combo_begin_label(ctx.address(), memAddress(selected), size.address());
    }

    /** {@code nk_bool nk_combo_begin_label(struct nk_context * ctx, char const * selected, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence selected, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(selected, true);
            var selectedEncoded = stack.getPointerAddress();
            return nnk_combo_begin_label(ctx.address(), selectedEncoded, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_begin_color ] ---

    /** {@code nk_bool nk_combo_begin_color(struct nk_context * ctx, struct nk_color color, struct nk_vec2 size)} */
    public static boolean nnk_combo_begin_color(long ctx, long color, long size) {
        return $.combo_begin_color(ctx, NkColor.$.ofAddress(color), NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combo_begin_color(struct nk_context * ctx, struct nk_color color, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_color(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_color") NkColor color, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_combo_begin_color(ctx.address(), color.address(), size.address());
    }

    // --- [ nk_combo_begin_symbol ] ---

    /** {@code nk_bool nk_combo_begin_symbol(struct nk_context * ctx, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static boolean nnk_combo_begin_symbol(long ctx, int symbol, long size) {
        return $.combo_begin_symbol(ctx, symbol, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combo_begin_symbol(struct nk_context * ctx, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_symbol(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_combo_begin_symbol(ctx.address(), symbol, size.address());
    }

    // --- [ nk_combo_begin_symbol_label ] ---

    /** {@code nk_bool nk_combo_begin_symbol_label(struct nk_context * ctx, char const * selected, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static boolean nnk_combo_begin_symbol_label(long ctx, long selected, int symbol, long size) {
        return $.combo_begin_symbol_label(ctx, selected, symbol, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combo_begin_symbol_label(struct nk_context * ctx, char const * selected, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer selected, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(selected);
        }
        return nnk_combo_begin_symbol_label(ctx.address(), memAddress(selected), symbol, size.address());
    }

    /** {@code nk_bool nk_combo_begin_symbol_label(struct nk_context * ctx, char const * selected, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence selected, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(selected, true);
            var selectedEncoded = stack.getPointerAddress();
            return nnk_combo_begin_symbol_label(ctx.address(), selectedEncoded, symbol, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_begin_symbol_text ] ---

    /** {@code nk_bool nk_combo_begin_symbol_text(struct nk_context * ctx, char const * selected, int len, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static boolean nnk_combo_begin_symbol_text(long ctx, long selected, int len, int symbol, long size) {
        return $.combo_begin_symbol_text(ctx, selected, len, symbol, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combo_begin_symbol_text(struct nk_context * ctx, char const * selected, int len, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer selected, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_combo_begin_symbol_text(ctx.address(), memAddress(selected), selected.remaining(), symbol, size.address());
    }

    /** {@code nk_bool nk_combo_begin_symbol_text(struct nk_context * ctx, char const * selected, int len, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence selected, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var selectedEncodedLength = stack.nUTF8(selected, false);
            var selectedEncoded = stack.getPointerAddress();
            return nnk_combo_begin_symbol_text(ctx.address(), selectedEncoded, selectedEncodedLength, symbol, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_begin_image ] ---

    /** {@code nk_bool nk_combo_begin_image(struct nk_context * ctx, struct nk_image img, struct nk_vec2 size)} */
    public static boolean nnk_combo_begin_image(long ctx, long img, long size) {
        return $.combo_begin_image(ctx, NkImage.$.ofAddress(img), NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combo_begin_image(struct nk_context * ctx, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_image(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_combo_begin_image(ctx.address(), img.address(), size.address());
    }

    // --- [ nk_combo_begin_image_label ] ---

    /** {@code nk_bool nk_combo_begin_image_label(struct nk_context * ctx, char const * selected, struct nk_image img, struct nk_vec2 size)} */
    public static boolean nnk_combo_begin_image_label(long ctx, long selected, long img, long size) {
        return $.combo_begin_image_label(ctx, selected, NkImage.$.ofAddress(img), NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combo_begin_image_label(struct nk_context * ctx, char const * selected, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer selected, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(selected);
        }
        return nnk_combo_begin_image_label(ctx.address(), memAddress(selected), img.address(), size.address());
    }

    /** {@code nk_bool nk_combo_begin_image_label(struct nk_context * ctx, char const * selected, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence selected, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(selected, true);
            var selectedEncoded = stack.getPointerAddress();
            return nnk_combo_begin_image_label(ctx.address(), selectedEncoded, img.address(), size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_begin_image_text ] ---

    /** {@code nk_bool nk_combo_begin_image_text(struct nk_context * ctx, char const * selected, int len, struct nk_image img, struct nk_vec2 size)} */
    public static boolean nnk_combo_begin_image_text(long ctx, long selected, int len, long img, long size) {
        return $.combo_begin_image_text(ctx, selected, len, NkImage.$.ofAddress(img), NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_combo_begin_image_text(struct nk_context * ctx, char const * selected, int len, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer selected, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_combo_begin_image_text(ctx.address(), memAddress(selected), selected.remaining(), img.address(), size.address());
    }

    /** {@code nk_bool nk_combo_begin_image_text(struct nk_context * ctx, char const * selected, int len, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_combo_begin_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence selected, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var selectedEncodedLength = stack.nUTF8(selected, false);
            var selectedEncoded = stack.getPointerAddress();
            return nnk_combo_begin_image_text(ctx.address(), selectedEncoded, selectedEncodedLength, img.address(), size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_item_label ] ---

    /** {@code nk_bool nk_combo_item_label(struct nk_context * ctx, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return $.combo_item_label(ctx.address(), memAddress(text), alignment);
    }

    /** {@code nk_bool nk_combo_item_label(struct nk_context * ctx, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return $.combo_item_label(ctx.address(), textEncoded, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_item_text ] ---

    /** {@code nk_bool nk_combo_item_text(struct nk_context * ctx, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        return $.combo_item_text(ctx.address(), memAddress(text), text.remaining(), alignment);
    }

    /** {@code nk_bool nk_combo_item_text(struct nk_context * ctx, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return $.combo_item_text(ctx.address(), textEncoded, textEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_item_image_label ] ---

    /** {@code nk_bool nk_combo_item_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags alignment)} */
    public static boolean nnk_combo_item_image_label(long ctx, long img, long text, int alignment) {
        return $.combo_item_image_label(ctx, NkImage.$.ofAddress(img), text, alignment);
    }

    /** {@code nk_bool nk_combo_item_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return nnk_combo_item_image_label(ctx.address(), img.address(), memAddress(text), alignment);
    }

    /** {@code nk_bool nk_combo_item_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return nnk_combo_item_image_label(ctx.address(), img.address(), textEncoded, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_item_image_text ] ---

    /** {@code nk_bool nk_combo_item_image_text(struct nk_context * ctx, struct nk_image img, char const * text, int len, nk_flags alignment)} */
    public static boolean nnk_combo_item_image_text(long ctx, long img, long text, int len, int alignment) {
        return $.combo_item_image_text(ctx, NkImage.$.ofAddress(img), text, len, alignment);
    }

    /** {@code nk_bool nk_combo_item_image_text(struct nk_context * ctx, struct nk_image img, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        return nnk_combo_item_image_text(ctx.address(), img.address(), memAddress(text), text.remaining(), alignment);
    }

    /** {@code nk_bool nk_combo_item_image_text(struct nk_context * ctx, struct nk_image img, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return nnk_combo_item_image_text(ctx.address(), img.address(), textEncoded, textEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_item_symbol_label ] ---

    /** {@code nk_bool nk_combo_item_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return $.combo_item_symbol_label(ctx.address(), symbol, memAddress(text), alignment);
    }

    /** {@code nk_bool nk_combo_item_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return $.combo_item_symbol_label(ctx.address(), symbol, textEncoded, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_item_symbol_text ] ---

    /** {@code nk_bool nk_combo_item_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        return $.combo_item_symbol_text(ctx.address(), symbol, memAddress(text), text.remaining(), alignment);
    }

    /** {@code nk_bool nk_combo_item_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_combo_item_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return $.combo_item_symbol_text(ctx.address(), symbol, textEncoded, textEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_combo_close ] ---

    /** {@code void nk_combo_close(struct nk_context * ctx)} */
    public static void nk_combo_close(@NativeType("struct nk_context *") NkContext ctx) {
        $.combo_close(ctx.address());
    }

    // --- [ nk_combo_end ] ---

    /** {@code void nk_combo_end(struct nk_context * ctx)} */
    public static void nk_combo_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.combo_end(ctx.address());
    }

    // --- [ nk_contextual_begin ] ---

    /** {@code nk_bool nk_contextual_begin(struct nk_context * ctx, nk_flags flags, struct nk_vec2 size, struct nk_rect trigger_bounds)} */
    public static boolean nnk_contextual_begin(long ctx, int flags, long size, long trigger_bounds) {
        return $.contextual_begin(ctx, flags, NkVec2.$.ofAddress(size), NkRect.$.ofAddress(trigger_bounds));
    }

    /** {@code nk_bool nk_contextual_begin(struct nk_context * ctx, nk_flags flags, struct nk_vec2 size, struct nk_rect trigger_bounds)} */
    public static @NativeType("nk_bool") boolean nk_contextual_begin(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_flags") int flags, @NativeType("struct nk_vec2") NkVec2 size, @NativeType("struct nk_rect") NkRect trigger_bounds) {
        return nnk_contextual_begin(ctx.address(), flags, size.address(), trigger_bounds.address());
    }

    // --- [ nk_contextual_item_text ] ---

    /** {@code nk_bool nk_contextual_item_text(struct nk_context * ctx, char const * text, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int align) {
        return $.contextual_item_text(ctx.address(), memAddress(text), text.remaining(), align);
    }

    /** {@code nk_bool nk_contextual_item_text(struct nk_context * ctx, char const * text, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return $.contextual_item_text(ctx.address(), textEncoded, textEncodedLength, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_contextual_item_label ] ---

    /** {@code nk_bool nk_contextual_item_label(struct nk_context * ctx, char const * text, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int align) {
        if (CHECKS) {
            checkNT1(text);
        }
        return $.contextual_item_label(ctx.address(), memAddress(text), align);
    }

    /** {@code nk_bool nk_contextual_item_label(struct nk_context * ctx, char const * text, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return $.contextual_item_label(ctx.address(), textEncoded, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_contextual_item_image_label ] ---

    /** {@code nk_bool nk_contextual_item_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags alignment)} */
    public static boolean nnk_contextual_item_image_label(long ctx, long img, long text, int alignment) {
        return $.contextual_item_image_label(ctx, NkImage.$.ofAddress(img), text, alignment);
    }

    /** {@code nk_bool nk_contextual_item_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return nnk_contextual_item_image_label(ctx.address(), img.address(), memAddress(text), alignment);
    }

    /** {@code nk_bool nk_contextual_item_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return nnk_contextual_item_image_label(ctx.address(), img.address(), textEncoded, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_contextual_item_image_text ] ---

    /** {@code nk_bool nk_contextual_item_image_text(struct nk_context * ctx, struct nk_image img, char const * text, int len, nk_flags alignment)} */
    public static boolean nnk_contextual_item_image_text(long ctx, long img, long text, int len, int alignment) {
        return $.contextual_item_image_text(ctx, NkImage.$.ofAddress(img), text, len, alignment);
    }

    /** {@code nk_bool nk_contextual_item_image_text(struct nk_context * ctx, struct nk_image img, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        return nnk_contextual_item_image_text(ctx.address(), img.address(), memAddress(text), text.remaining(), alignment);
    }

    /** {@code nk_bool nk_contextual_item_image_text(struct nk_context * ctx, struct nk_image img, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return nnk_contextual_item_image_text(ctx.address(), img.address(), textEncoded, textEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_contextual_item_symbol_label ] ---

    /** {@code nk_bool nk_contextual_item_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return $.contextual_item_symbol_label(ctx.address(), symbol, memAddress(text), alignment);
    }

    /** {@code nk_bool nk_contextual_item_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return $.contextual_item_symbol_label(ctx.address(), symbol, textEncoded, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_contextual_item_symbol_text ] ---

    /** {@code nk_bool nk_contextual_item_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        return $.contextual_item_symbol_text(ctx.address(), symbol, memAddress(text), text.remaining(), alignment);
    }

    /** {@code nk_bool nk_contextual_item_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_contextual_item_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return $.contextual_item_symbol_text(ctx.address(), symbol, textEncoded, textEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_contextual_close ] ---

    /** {@code void nk_contextual_close(struct nk_context * ctx)} */
    public static void nk_contextual_close(@NativeType("struct nk_context *") NkContext ctx) {
        $.contextual_close(ctx.address());
    }

    // --- [ nk_contextual_end ] ---

    /** {@code void nk_contextual_end(struct nk_context * ctx)} */
    public static void nk_contextual_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.contextual_end(ctx.address());
    }

    // --- [ nk_tooltip ] ---

    /** {@code void nk_tooltip(struct nk_context * ctx, char const * text)} */
    public static void nk_tooltip(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text) {
        if (CHECKS) {
            checkNT1(text);
        }
        $.tooltip(ctx.address(), memAddress(text));
    }

    /** {@code void nk_tooltip(struct nk_context * ctx, char const * text)} */
    public static void nk_tooltip(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            $.tooltip(ctx.address(), textEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_tooltip_offset ] ---

    /** {@code void nk_tooltip_offset(struct nk_context * ctx, char const * text, enum nk_tooltip_pos position, struct nk_vec2 offset)} */
    public static void nnk_tooltip_offset(long ctx, long text, int position, long offset) {
        $.tooltip_offset(ctx, text, position, NkVec2.$.ofAddress(offset));
    }

    /** {@code void nk_tooltip_offset(struct nk_context * ctx, char const * text, enum nk_tooltip_pos position, struct nk_vec2 offset)} */
    public static void nk_tooltip_offset(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("enum nk_tooltip_pos") int position, @NativeType("struct nk_vec2") NkVec2 offset) {
        if (CHECKS) {
            checkNT1(text);
        }
        nnk_tooltip_offset(ctx.address(), memAddress(text), position, offset.address());
    }

    /** {@code void nk_tooltip_offset(struct nk_context * ctx, char const * text, enum nk_tooltip_pos position, struct nk_vec2 offset)} */
    public static void nk_tooltip_offset(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("enum nk_tooltip_pos") int position, @NativeType("struct nk_vec2") NkVec2 offset) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            nnk_tooltip_offset(ctx.address(), textEncoded, position, offset.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_do_tooltip ] ---

    /** {@code void nk_do_tooltip(struct nk_context * ctx, char const * text, struct nk_rect bounds)} */
    public static void nnk_do_tooltip(long ctx, long text, long bounds) {
        $.do_tooltip(ctx, text, NkRect.$.ofAddress(bounds));
    }

    /** {@code void nk_do_tooltip(struct nk_context * ctx, char const * text, struct nk_rect bounds)} */
    public static void nk_do_tooltip(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("struct nk_rect") NkRect bounds) {
        if (CHECKS) {
            checkNT1(text);
        }
        nnk_do_tooltip(ctx.address(), memAddress(text), bounds.address());
    }

    /** {@code void nk_do_tooltip(struct nk_context * ctx, char const * text, struct nk_rect bounds)} */
    public static void nk_do_tooltip(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("struct nk_rect") NkRect bounds) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            nnk_do_tooltip(ctx.address(), textEncoded, bounds.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_do_tooltip_delay ] ---

    /** {@code void nk_do_tooltip_delay(struct nk_context * ctx, char const * text, struct nk_rect bounds, float * timer)} */
    public static void nnk_do_tooltip_delay(long ctx, long text, long bounds, long timer) {
        $.do_tooltip_delay(ctx, text, NkRect.$.ofAddress(bounds), timer);
    }

    /** {@code void nk_do_tooltip_delay(struct nk_context * ctx, char const * text, struct nk_rect bounds, float * timer)} */
    public static void nk_do_tooltip_delay(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("struct nk_rect") NkRect bounds, @NativeType("float *") FloatBuffer timer) {
        if (CHECKS) {
            checkNT1(text);
            check(timer, 1);
        }
        nnk_do_tooltip_delay(ctx.address(), memAddress(text), bounds.address(), memAddress(timer));
    }

    /** {@code void nk_do_tooltip_delay(struct nk_context * ctx, char const * text, struct nk_rect bounds, float * timer)} */
    public static void nk_do_tooltip_delay(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("struct nk_rect") NkRect bounds, @NativeType("float *") FloatBuffer timer) {
        if (CHECKS) {
            check(timer, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            nnk_do_tooltip_delay(ctx.address(), textEncoded, bounds.address(), memAddress(timer));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_do_tooltip_delay_clicked ] ---

    /** {@code void nk_do_tooltip_delay_clicked(struct nk_context * ctx, char const * text, struct nk_rect bounds, float * timer, nk_bool * clicked)} */
    public static void nnk_do_tooltip_delay_clicked(long ctx, long text, long bounds, long timer, long clicked) {
        $.do_tooltip_delay_clicked(ctx, text, NkRect.$.ofAddress(bounds), timer, clicked);
    }

    /** {@code void nk_do_tooltip_delay_clicked(struct nk_context * ctx, char const * text, struct nk_rect bounds, float * timer, nk_bool * clicked)} */
    public static void nk_do_tooltip_delay_clicked(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("struct nk_rect") NkRect bounds, @NativeType("float *") FloatBuffer timer, @NativeType("nk_bool *") ByteBuffer clicked) {
        if (CHECKS) {
            checkNT1(text);
            check(timer, 1);
            check(clicked, 1);
        }
        nnk_do_tooltip_delay_clicked(ctx.address(), memAddress(text), bounds.address(), memAddress(timer), memAddress(clicked));
    }

    /** {@code void nk_do_tooltip_delay_clicked(struct nk_context * ctx, char const * text, struct nk_rect bounds, float * timer, nk_bool * clicked)} */
    public static void nk_do_tooltip_delay_clicked(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("struct nk_rect") NkRect bounds, @NativeType("float *") FloatBuffer timer, @NativeType("nk_bool *") ByteBuffer clicked) {
        if (CHECKS) {
            check(timer, 1);
            check(clicked, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            nnk_do_tooltip_delay_clicked(ctx.address(), textEncoded, bounds.address(), memAddress(timer), memAddress(clicked));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_tooltip_begin ] ---

    /** {@code nk_bool nk_tooltip_begin(struct nk_context * ctx, float width)} */
    public static @NativeType("nk_bool") boolean nk_tooltip_begin(@NativeType("struct nk_context *") NkContext ctx, float width) {
        return $.tooltip_begin(ctx.address(), width);
    }

    // --- [ nk_tooltip_begin_offset ] ---

    /** {@code nk_bool nk_tooltip_begin_offset(struct nk_context * ctx, float width, enum nk_tooltip_pos position, struct nk_vec2 offset)} */
    public static boolean nnk_tooltip_begin_offset(long ctx, float width, int position, long offset) {
        return $.tooltip_begin_offset(ctx, width, position, NkVec2.$.ofAddress(offset));
    }

    /** {@code nk_bool nk_tooltip_begin_offset(struct nk_context * ctx, float width, enum nk_tooltip_pos position, struct nk_vec2 offset)} */
    public static @NativeType("nk_bool") boolean nk_tooltip_begin_offset(@NativeType("struct nk_context *") NkContext ctx, float width, @NativeType("enum nk_tooltip_pos") int position, @NativeType("struct nk_vec2") NkVec2 offset) {
        return nnk_tooltip_begin_offset(ctx.address(), width, position, offset.address());
    }

    // --- [ nk_tooltip_end ] ---

    /** {@code void nk_tooltip_end(struct nk_context * ctx)} */
    public static void nk_tooltip_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.tooltip_end(ctx.address());
    }

    // --- [ nk_menubar_begin ] ---

    /** {@code void nk_menubar_begin(struct nk_context * ctx)} */
    public static void nk_menubar_begin(@NativeType("struct nk_context *") NkContext ctx) {
        $.menubar_begin(ctx.address());
    }

    // --- [ nk_menubar_end ] ---

    /** {@code void nk_menubar_end(struct nk_context * ctx)} */
    public static void nk_menubar_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.menubar_end(ctx.address());
    }

    // --- [ nk_menu_begin_text ] ---

    /** {@code nk_bool nk_menu_begin_text(struct nk_context * ctx, char const * text, int len, nk_flags align, struct nk_vec2 size)} */
    public static boolean nnk_menu_begin_text(long ctx, long text, int len, int align, long size) {
        return $.menu_begin_text(ctx, text, len, align, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_menu_begin_text(struct nk_context * ctx, char const * text, int len, nk_flags align, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int align, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_menu_begin_text(ctx.address(), memAddress(text), text.remaining(), align, size.address());
    }

    /** {@code nk_bool nk_menu_begin_text(struct nk_context * ctx, char const * text, int len, nk_flags align, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int align, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_begin_text(ctx.address(), textEncoded, textEncodedLength, align, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_begin_label ] ---

    /** {@code nk_bool nk_menu_begin_label(struct nk_context * ctx, char const * text, nk_flags align, struct nk_vec2 size)} */
    public static boolean nnk_menu_begin_label(long ctx, long text, int align, long size) {
        return $.menu_begin_label(ctx, text, align, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_menu_begin_label(struct nk_context * ctx, char const * text, nk_flags align, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int align, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(text);
        }
        return nnk_menu_begin_label(ctx.address(), memAddress(text), align, size.address());
    }

    /** {@code nk_bool nk_menu_begin_label(struct nk_context * ctx, char const * text, nk_flags align, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int align, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_begin_label(ctx.address(), textEncoded, align, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_begin_image ] ---

    /** {@code nk_bool nk_menu_begin_image(struct nk_context * ctx, char const * text, struct nk_image img, struct nk_vec2 size)} */
    public static boolean nnk_menu_begin_image(long ctx, long text, long img, long size) {
        return $.menu_begin_image(ctx, text, NkImage.$.ofAddress(img), NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_menu_begin_image(struct nk_context * ctx, char const * text, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_image(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(text);
        }
        return nnk_menu_begin_image(ctx.address(), memAddress(text), img.address(), size.address());
    }

    /** {@code nk_bool nk_menu_begin_image(struct nk_context * ctx, char const * text, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_image(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_begin_image(ctx.address(), textEncoded, img.address(), size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_begin_image_text ] ---

    /** {@code nk_bool nk_menu_begin_image_text(struct nk_context * ctx, char const * text, int len, nk_flags align, struct nk_image img, struct nk_vec2 size)} */
    public static boolean nnk_menu_begin_image_text(long ctx, long text, int len, int align, long img, long size) {
        return $.menu_begin_image_text(ctx, text, len, align, NkImage.$.ofAddress(img), NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_menu_begin_image_text(struct nk_context * ctx, char const * text, int len, nk_flags align, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int align, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_menu_begin_image_text(ctx.address(), memAddress(text), text.remaining(), align, img.address(), size.address());
    }

    /** {@code nk_bool nk_menu_begin_image_text(struct nk_context * ctx, char const * text, int len, nk_flags align, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int align, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_begin_image_text(ctx.address(), textEncoded, textEncodedLength, align, img.address(), size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_begin_image_label ] ---

    /** {@code nk_bool nk_menu_begin_image_label(struct nk_context * ctx, char const * text, nk_flags align, struct nk_image img, struct nk_vec2 size)} */
    public static boolean nnk_menu_begin_image_label(long ctx, long text, int align, long img, long size) {
        return $.menu_begin_image_label(ctx, text, align, NkImage.$.ofAddress(img), NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_menu_begin_image_label(struct nk_context * ctx, char const * text, nk_flags align, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int align, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(text);
        }
        return nnk_menu_begin_image_label(ctx.address(), memAddress(text), align, img.address(), size.address());
    }

    /** {@code nk_bool nk_menu_begin_image_label(struct nk_context * ctx, char const * text, nk_flags align, struct nk_image img, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int align, @NativeType("struct nk_image") NkImage img, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_begin_image_label(ctx.address(), textEncoded, align, img.address(), size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_begin_symbol ] ---

    /** {@code nk_bool nk_menu_begin_symbol(struct nk_context * ctx, char const * text, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static boolean nnk_menu_begin_symbol(long ctx, long text, int symbol, long size) {
        return $.menu_begin_symbol(ctx, text, symbol, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_menu_begin_symbol(struct nk_context * ctx, char const * text, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_symbol(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(text);
        }
        return nnk_menu_begin_symbol(ctx.address(), memAddress(text), symbol, size.address());
    }

    /** {@code nk_bool nk_menu_begin_symbol(struct nk_context * ctx, char const * text, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_symbol(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_begin_symbol(ctx.address(), textEncoded, symbol, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_begin_symbol_text ] ---

    /** {@code nk_bool nk_menu_begin_symbol_text(struct nk_context * ctx, char const * text, int len, nk_flags align, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static boolean nnk_menu_begin_symbol_text(long ctx, long text, int len, int align, int symbol, long size) {
        return $.menu_begin_symbol_text(ctx, text, len, align, symbol, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_menu_begin_symbol_text(struct nk_context * ctx, char const * text, int len, nk_flags align, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int align, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        return nnk_menu_begin_symbol_text(ctx.address(), memAddress(text), text.remaining(), align, symbol, size.address());
    }

    /** {@code nk_bool nk_menu_begin_symbol_text(struct nk_context * ctx, char const * text, int len, nk_flags align, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int align, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_begin_symbol_text(ctx.address(), textEncoded, textEncodedLength, align, symbol, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_begin_symbol_label ] ---

    /** {@code nk_bool nk_menu_begin_symbol_label(struct nk_context * ctx, char const * text, nk_flags align, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static boolean nnk_menu_begin_symbol_label(long ctx, long text, int align, int symbol, long size) {
        return $.menu_begin_symbol_label(ctx, text, align, symbol, NkVec2.$.ofAddress(size));
    }

    /** {@code nk_bool nk_menu_begin_symbol_label(struct nk_context * ctx, char const * text, nk_flags align, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int align, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        if (CHECKS) {
            checkNT1(text);
        }
        return nnk_menu_begin_symbol_label(ctx.address(), memAddress(text), align, symbol, size.address());
    }

    /** {@code nk_bool nk_menu_begin_symbol_label(struct nk_context * ctx, char const * text, nk_flags align, enum nk_symbol_type symbol, struct nk_vec2 size)} */
    public static @NativeType("nk_bool") boolean nk_menu_begin_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int align, @NativeType("enum nk_symbol_type") int symbol, @NativeType("struct nk_vec2") NkVec2 size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_begin_symbol_label(ctx.address(), textEncoded, align, symbol, size.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_item_text ] ---

    /** {@code nk_bool nk_menu_item_text(struct nk_context * ctx, char const * text, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int align) {
        return $.menu_item_text(ctx.address(), memAddress(text), text.remaining(), align);
    }

    /** {@code nk_bool nk_menu_item_text(struct nk_context * ctx, char const * text, int len, nk_flags align)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int align) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return $.menu_item_text(ctx.address(), textEncoded, textEncodedLength, align);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_item_label ] ---

    /** {@code nk_bool nk_menu_item_label(struct nk_context * ctx, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return $.menu_item_label(ctx.address(), memAddress(text), alignment);
    }

    /** {@code nk_bool nk_menu_item_label(struct nk_context * ctx, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return $.menu_item_label(ctx.address(), textEncoded, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_item_image_label ] ---

    /** {@code nk_bool nk_menu_item_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags alignment)} */
    public static boolean nnk_menu_item_image_label(long ctx, long img, long text, int alignment) {
        return $.menu_item_image_label(ctx, NkImage.$.ofAddress(img), text, alignment);
    }

    /** {@code nk_bool nk_menu_item_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return nnk_menu_item_image_label(ctx.address(), img.address(), memAddress(text), alignment);
    }

    /** {@code nk_bool nk_menu_item_image_label(struct nk_context * ctx, struct nk_image img, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_image_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_item_image_label(ctx.address(), img.address(), textEncoded, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_item_image_text ] ---

    /** {@code nk_bool nk_menu_item_image_text(struct nk_context * ctx, struct nk_image img, char const * text, int len, nk_flags alignment)} */
    public static boolean nnk_menu_item_image_text(long ctx, long img, long text, int len, int alignment) {
        return $.menu_item_image_text(ctx, NkImage.$.ofAddress(img), text, len, alignment);
    }

    /** {@code nk_bool nk_menu_item_image_text(struct nk_context * ctx, struct nk_image img, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        return nnk_menu_item_image_text(ctx.address(), img.address(), memAddress(text), text.remaining(), alignment);
    }

    /** {@code nk_bool nk_menu_item_image_text(struct nk_context * ctx, struct nk_image img, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_image_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_image") NkImage img, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return nnk_menu_item_image_text(ctx.address(), img.address(), textEncoded, textEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_item_symbol_text ] ---

    /** {@code nk_bool nk_menu_item_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        return $.menu_item_symbol_text(ctx.address(), symbol, memAddress(text), text.remaining(), alignment);
    }

    /** {@code nk_bool nk_menu_item_symbol_text(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, int len, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_symbol_text(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            return $.menu_item_symbol_text(ctx.address(), symbol, textEncoded, textEncodedLength, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_item_symbol_label ] ---

    /** {@code nk_bool nk_menu_item_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") ByteBuffer text, @NativeType("nk_flags") int alignment) {
        if (CHECKS) {
            checkNT1(text);
        }
        return $.menu_item_symbol_label(ctx.address(), symbol, memAddress(text), alignment);
    }

    /** {@code nk_bool nk_menu_item_symbol_label(struct nk_context * ctx, enum nk_symbol_type symbol, char const * text, nk_flags alignment)} */
    public static @NativeType("nk_bool") boolean nk_menu_item_symbol_label(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_symbol_type") int symbol, @NativeType("char const *") CharSequence text, @NativeType("nk_flags") int alignment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return $.menu_item_symbol_label(ctx.address(), symbol, textEncoded, alignment);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_menu_close ] ---

    /** {@code void nk_menu_close(struct nk_context * ctx)} */
    public static void nk_menu_close(@NativeType("struct nk_context *") NkContext ctx) {
        $.menu_close(ctx.address());
    }

    // --- [ nk_menu_end ] ---

    /** {@code void nk_menu_end(struct nk_context * ctx)} */
    public static void nk_menu_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.menu_end(ctx.address());
    }

    // --- [ nk_convert ] ---

    /** {@code nk_flags nk_convert(struct nk_context * ctx, struct nk_buffer * cmds, struct nk_buffer * vertices, struct nk_buffer * elements, struct nk_convert_config const * config)} */
    public static int nnk_convert(long ctx, long cmds, long vertices, long elements, long config) {
        if (CHECKS) {
            NkConvertConfig.validate(config);
        }
        return $.convert(ctx, cmds, vertices, elements, config);
    }

    /** {@code nk_flags nk_convert(struct nk_context * ctx, struct nk_buffer * cmds, struct nk_buffer * vertices, struct nk_buffer * elements, struct nk_convert_config const * config)} */
    public static @NativeType("nk_flags") int nk_convert(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_buffer *") NkBuffer cmds, @NativeType("struct nk_buffer *") NkBuffer vertices, @NativeType("struct nk_buffer *") NkBuffer elements, @NativeType("struct nk_convert_config const *") NkConvertConfig config) {
        return nnk_convert(ctx.address(), cmds.address(), vertices.address(), elements.address(), config.address());
    }

    // --- [ nk_input_begin ] ---

    /** {@code void nk_input_begin(struct nk_context * ctx)} */
    public static void nk_input_begin(@NativeType("struct nk_context *") NkContext ctx) {
        $.input_begin(ctx.address());
    }

    // --- [ nk_input_motion ] ---

    /** {@code void nk_input_motion(struct nk_context * ctx, int x, int y)} */
    public static void nk_input_motion(@NativeType("struct nk_context *") NkContext ctx, int x, int y) {
        $.input_motion(ctx.address(), x, y);
    }

    // --- [ nk_input_key ] ---

    /** {@code void nk_input_key(struct nk_context * ctx, enum nk_keys key, nk_bool down)} */
    public static void nk_input_key(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_keys") int key, @NativeType("nk_bool") boolean down) {
        $.input_key(ctx.address(), key, down);
    }

    // --- [ nk_input_button ] ---

    /** {@code void nk_input_button(struct nk_context * ctx, enum nk_buttons id, int x, int y, nk_bool down)} */
    public static void nk_input_button(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_buttons") int id, int x, int y, @NativeType("nk_bool") boolean down) {
        $.input_button(ctx.address(), id, x, y, down);
    }

    // --- [ nk_input_scroll ] ---

    /** {@code void nk_input_scroll(struct nk_context * ctx, struct nk_vec2 val)} */
    public static void nnk_input_scroll(long ctx, long val) {
        $.input_scroll(ctx, NkVec2.$.ofAddress(val));
    }

    /** {@code void nk_input_scroll(struct nk_context * ctx, struct nk_vec2 val)} */
    public static void nk_input_scroll(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 val) {
        nnk_input_scroll(ctx.address(), val.address());
    }

    // --- [ nk_input_char ] ---

    /** {@code void nk_input_char(struct nk_context * ctx, char c)} */
    public static void nk_input_char(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char") byte c) {
        $.input_char(ctx.address(), c);
    }

    // --- [ nk_input_glyph ] ---

    /** {@code void nk_input_glyph(struct nk_context * ctx, char * glyph)} */
    public static void nk_input_glyph(@NativeType("struct nk_context *") NkContext ctx, @NativeType("char *") ByteBuffer glyph) {
        if (CHECKS) {
            check(glyph, 4);
        }
        $.input_glyph(ctx.address(), memAddress(glyph));
    }

    // --- [ nk_input_unicode ] ---

    /** {@code void nk_input_unicode(struct nk_context * ctx, nk_rune unicode)} */
    public static void nk_input_unicode(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_rune") int unicode) {
        $.input_unicode(ctx.address(), unicode);
    }

    // --- [ nk_input_end ] ---

    /** {@code void nk_input_end(struct nk_context * ctx)} */
    public static void nk_input_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.input_end(ctx.address());
    }

    // --- [ nk_style_default ] ---

    /** {@code void nk_style_default(struct nk_context * ctx)} */
    public static void nk_style_default(@NativeType("struct nk_context *") NkContext ctx) {
        $.style_default(ctx.address());
    }

    // --- [ nk_style_from_table ] ---

    /** {@code void nk_style_from_table(struct nk_context * ctx, struct nk_color const * table)} */
    public static void nk_style_from_table(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_color const *") NkColor.Buffer table) {
        if (CHECKS) {
            check(table, NK_COLOR_COUNT);
        }
        $.style_from_table(ctx.address(), table.address());
    }

    // --- [ nk_style_load_cursor ] ---

    /** {@code void nk_style_load_cursor(struct nk_context * ctx, enum nk_style_cursor style, struct nk_cursor * cursor)} */
    public static void nk_style_load_cursor(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_style_cursor") int style, @NativeType("struct nk_cursor *") NkCursor cursor) {
        $.style_load_cursor(ctx.address(), style, cursor.address());
    }

    // --- [ nk_style_load_all_cursors ] ---

    /** {@code void nk_style_load_all_cursors(struct nk_context * ctx, struct nk_cursor const * cursors)} */
    public static void nk_style_load_all_cursors(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_cursor const *") NkCursor.Buffer cursors) {
        if (CHECKS) {
            check(cursors, NK_CURSOR_COUNT);
        }
        $.style_load_all_cursors(ctx.address(), cursors.address());
    }

    // --- [ nk_style_get_color_by_name ] ---

    /** {@code char const * nk_style_get_color_by_name(enum nk_style_colors c)} */
    public static @Nullable @NativeType("char const *") String nk_style_get_color_by_name(@NativeType("enum nk_style_colors") int c) {
        var __result = $.style_get_color_by_name(c);
        return memUTF8Safe(__result);
    }

    // --- [ nk_style_set_font ] ---

    /** {@code void nk_style_set_font(struct nk_context * ctx, struct nk_user_font const * font)} */
    public static void nk_style_set_font(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_user_font const *") NkUserFont font) {
        $.style_set_font(ctx.address(), font.address());
    }

    // --- [ nk_style_set_cursor ] ---

    /** {@code nk_bool nk_style_set_cursor(struct nk_context * ctx, enum nk_style_cursor style)} */
    public static @NativeType("nk_bool") boolean nk_style_set_cursor(@NativeType("struct nk_context *") NkContext ctx, @NativeType("enum nk_style_cursor") int style) {
        return $.style_set_cursor(ctx.address(), style);
    }

    // --- [ nk_style_show_cursor ] ---

    /** {@code void nk_style_show_cursor(struct nk_context * ctx)} */
    public static void nk_style_show_cursor(@NativeType("struct nk_context *") NkContext ctx) {
        $.style_show_cursor(ctx.address());
    }

    // --- [ nk_style_hide_cursor ] ---

    /** {@code void nk_style_hide_cursor(struct nk_context * ctx)} */
    public static void nk_style_hide_cursor(@NativeType("struct nk_context *") NkContext ctx) {
        $.style_hide_cursor(ctx.address());
    }

    // --- [ nk_style_push_font ] ---

    /** {@code nk_bool nk_style_push_font(struct nk_context * ctx, struct nk_user_font const * font)} */
    public static @NativeType("nk_bool") boolean nk_style_push_font(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_user_font const *") NkUserFont font) {
        return $.style_push_font(ctx.address(), font.address());
    }

    // --- [ nk_style_push_float ] ---

    /** {@code nk_bool nk_style_push_float(struct nk_context * ctx, float * address, float value)} */
    public static @NativeType("nk_bool") boolean nk_style_push_float(@NativeType("struct nk_context *") NkContext ctx, @NativeType("float *") FloatBuffer address, float value) {
        if (CHECKS) {
            check(address, 1);
        }
        return $.style_push_float(ctx.address(), memAddress(address), value);
    }

    // --- [ nk_style_push_vec2 ] ---

    /** {@code nk_bool nk_style_push_vec2(struct nk_context * ctx, struct nk_vec2 * address, struct nk_vec2 value)} */
    public static boolean nnk_style_push_vec2(long ctx, long address, long value) {
        return $.style_push_vec2(ctx, address, NkVec2.$.ofAddress(value));
    }

    /** {@code nk_bool nk_style_push_vec2(struct nk_context * ctx, struct nk_vec2 * address, struct nk_vec2 value)} */
    public static @NativeType("nk_bool") boolean nk_style_push_vec2(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_vec2 *") NkVec2 address, @NativeType("struct nk_vec2") NkVec2 value) {
        return nnk_style_push_vec2(ctx.address(), address.address(), value.address());
    }

    // --- [ nk_style_push_style_item ] ---

    /** {@code nk_bool nk_style_push_style_item(struct nk_context * ctx, struct nk_style_item * address, struct nk_style_item value)} */
    public static boolean nnk_style_push_style_item(long ctx, long address, long value) {
        return $.style_push_style_item(ctx, address, NkStyleItem.$.ofAddress(value));
    }

    /** {@code nk_bool nk_style_push_style_item(struct nk_context * ctx, struct nk_style_item * address, struct nk_style_item value)} */
    public static @NativeType("nk_bool") boolean nk_style_push_style_item(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_style_item *") NkStyleItem address, @NativeType("struct nk_style_item") NkStyleItem value) {
        return nnk_style_push_style_item(ctx.address(), address.address(), value.address());
    }

    // --- [ nk_style_push_flags ] ---

    /** {@code nk_bool nk_style_push_flags(struct nk_context * ctx, nk_flags * address, nk_flags value)} */
    public static @NativeType("nk_bool") boolean nk_style_push_flags(@NativeType("struct nk_context *") NkContext ctx, @NativeType("nk_flags *") IntBuffer address, @NativeType("nk_flags") int value) {
        if (CHECKS) {
            check(address, 1);
        }
        return $.style_push_flags(ctx.address(), memAddress(address), value);
    }

    // --- [ nk_style_push_color ] ---

    /** {@code nk_bool nk_style_push_color(struct nk_context * ctx, struct nk_color * address, struct nk_color value)} */
    public static boolean nnk_style_push_color(long ctx, long address, long value) {
        return $.style_push_color(ctx, address, NkColor.$.ofAddress(value));
    }

    /** {@code nk_bool nk_style_push_color(struct nk_context * ctx, struct nk_color * address, struct nk_color value)} */
    public static @NativeType("nk_bool") boolean nk_style_push_color(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_color *") NkColor address, @NativeType("struct nk_color") NkColor value) {
        return nnk_style_push_color(ctx.address(), address.address(), value.address());
    }

    // --- [ nk_style_pop_font ] ---

    /** {@code nk_bool nk_style_pop_font(struct nk_context * ctx)} */
    public static @NativeType("nk_bool") boolean nk_style_pop_font(@NativeType("struct nk_context *") NkContext ctx) {
        return $.style_pop_font(ctx.address());
    }

    // --- [ nk_style_pop_float ] ---

    /** {@code nk_bool nk_style_pop_float(struct nk_context * ctx)} */
    public static @NativeType("nk_bool") boolean nk_style_pop_float(@NativeType("struct nk_context *") NkContext ctx) {
        return $.style_pop_float(ctx.address());
    }

    // --- [ nk_style_pop_vec2 ] ---

    /** {@code nk_bool nk_style_pop_vec2(struct nk_context * ctx)} */
    public static @NativeType("nk_bool") boolean nk_style_pop_vec2(@NativeType("struct nk_context *") NkContext ctx) {
        return $.style_pop_vec2(ctx.address());
    }

    // --- [ nk_style_pop_style_item ] ---

    /** {@code nk_bool nk_style_pop_style_item(struct nk_context * ctx)} */
    public static @NativeType("nk_bool") boolean nk_style_pop_style_item(@NativeType("struct nk_context *") NkContext ctx) {
        return $.style_pop_style_item(ctx.address());
    }

    // --- [ nk_style_pop_flags ] ---

    /** {@code nk_bool nk_style_pop_flags(struct nk_context * ctx)} */
    public static @NativeType("nk_bool") boolean nk_style_pop_flags(@NativeType("struct nk_context *") NkContext ctx) {
        return $.style_pop_flags(ctx.address());
    }

    // --- [ nk_style_pop_color ] ---

    /** {@code nk_bool nk_style_pop_color(struct nk_context * ctx)} */
    public static @NativeType("nk_bool") boolean nk_style_pop_color(@NativeType("struct nk_context *") NkContext ctx) {
        return $.style_pop_color(ctx.address());
    }

    // --- [ nk_widget_bounds ] ---

    /** {@code struct nk_rect nk_widget_bounds(struct nk_context const * ctx)} */
    public static void nnk_widget_bounds(long ctx, long __result) {
        $.widget_bounds((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_rect nk_widget_bounds(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_rect") NkRect nk_widget_bounds(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect __result) {
        nnk_widget_bounds(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_widget_position ] ---

    /** {@code struct nk_vec2 nk_widget_position(struct nk_context const * ctx)} */
    public static void nnk_widget_position(long ctx, long __result) {
        $.widget_position((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_vec2 nk_widget_position(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_widget_position(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_widget_position(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_widget_size ] ---

    /** {@code struct nk_vec2 nk_widget_size(struct nk_context const * ctx)} */
    public static void nnk_widget_size(long ctx, long __result) {
        $.widget_size((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx);
    }

    /** {@code struct nk_vec2 nk_widget_size(struct nk_context const * ctx)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_widget_size(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_widget_size(ctx.address(), __result.address());
        return __result;
    }

    // --- [ nk_widget_width ] ---

    /** {@code float nk_widget_width(struct nk_context const * ctx)} */
    public static float nk_widget_width(@NativeType("struct nk_context const *") NkContext ctx) {
        return $.widget_width(ctx.address());
    }

    // --- [ nk_widget_height ] ---

    /** {@code float nk_widget_height(struct nk_context const * ctx)} */
    public static float nk_widget_height(@NativeType("struct nk_context const *") NkContext ctx) {
        return $.widget_height(ctx.address());
    }

    // --- [ nk_widget_is_hovered ] ---

    /** {@code nk_bool nk_widget_is_hovered(struct nk_context const * ctx)} */
    public static @NativeType("nk_bool") boolean nk_widget_is_hovered(@NativeType("struct nk_context const *") NkContext ctx) {
        return $.widget_is_hovered(ctx.address());
    }

    // --- [ nk_widget_is_mouse_clicked ] ---

    /** {@code nk_bool nk_widget_is_mouse_clicked(struct nk_context const * ctx, enum nk_buttons btn)} */
    public static @NativeType("nk_bool") boolean nk_widget_is_mouse_clicked(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("enum nk_buttons") int btn) {
        return $.widget_is_mouse_clicked(ctx.address(), btn);
    }

    // --- [ nk_widget_has_mouse_click_down ] ---

    /** {@code nk_bool nk_widget_has_mouse_click_down(struct nk_context const * ctx, enum nk_buttons btn, nk_bool down)} */
    public static @NativeType("nk_bool") boolean nk_widget_has_mouse_click_down(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("enum nk_buttons") int btn, @NativeType("nk_bool") boolean down) {
        return $.widget_has_mouse_click_down(ctx.address(), btn, down);
    }

    // --- [ nk_spacing ] ---

    /** {@code void nk_spacing(struct nk_context * ctx, int cols)} */
    public static void nk_spacing(@NativeType("struct nk_context *") NkContext ctx, int cols) {
        $.spacing(ctx.address(), cols);
    }

    // --- [ nk_widget_disable_begin ] ---

    /** {@code void nk_widget_disable_begin(struct nk_context * ctx)} */
    public static void nk_widget_disable_begin(@NativeType("struct nk_context *") NkContext ctx) {
        $.widget_disable_begin(ctx.address());
    }

    // --- [ nk_widget_disable_end ] ---

    /** {@code void nk_widget_disable_end(struct nk_context * ctx)} */
    public static void nk_widget_disable_end(@NativeType("struct nk_context *") NkContext ctx) {
        $.widget_disable_end(ctx.address());
    }

    // --- [ nk_widget ] ---

    /** {@code enum nk_widget_layout_states nk_widget(struct nk_rect * bounds, struct nk_context const * ctx)} */
    public static @NativeType("enum nk_widget_layout_states") int nk_widget(@NativeType("struct nk_rect *") NkRect bounds, @NativeType("struct nk_context const *") NkContext ctx) {
        return $.widget(bounds.address(), ctx.address());
    }

    // --- [ nk_rgb ] ---

    /** {@code struct nk_color nk_rgb(int r, int g, int b)} */
    public static void nnk_rgb(int r, int g, int b, long __result) {
        $.rgb((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), r, g, b);
    }

    /** {@code struct nk_color nk_rgb(int r, int g, int b)} */
    public static @NativeType("struct nk_color") NkColor nk_rgb(int r, int g, int b, @NativeType("struct nk_color") NkColor __result) {
        nnk_rgb(r, g, b, __result.address());
        return __result;
    }

    // --- [ nk_rgb_iv ] ---

    /** {@code struct nk_color nk_rgb_iv(int const * rgb)} */
    public static void nnk_rgb_iv(long rgb, long __result) {
        $.rgb_iv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), rgb);
    }

    /** {@code struct nk_color nk_rgb_iv(int const * rgb)} */
    public static @NativeType("struct nk_color") NkColor nk_rgb_iv(@NativeType("int const *") IntBuffer rgb, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgb, 3);
        }
        nnk_rgb_iv(memAddress(rgb), __result.address());
        return __result;
    }

    // --- [ nk_rgb_bv ] ---

    /** {@code struct nk_color nk_rgb_bv(nk_byte const * rgb)} */
    public static void nnk_rgb_bv(long rgb, long __result) {
        $.rgb_bv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), rgb);
    }

    /** {@code struct nk_color nk_rgb_bv(nk_byte const * rgb)} */
    public static @NativeType("struct nk_color") NkColor nk_rgb_bv(@NativeType("nk_byte const *") ByteBuffer rgb, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgb, 3);
        }
        nnk_rgb_bv(memAddress(rgb), __result.address());
        return __result;
    }

    // --- [ nk_rgb_f ] ---

    /** {@code struct nk_color nk_rgb_f(float r, float g, float b)} */
    public static void nnk_rgb_f(float r, float g, float b, long __result) {
        $.rgb_f((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), r, g, b);
    }

    /** {@code struct nk_color nk_rgb_f(float r, float g, float b)} */
    public static @NativeType("struct nk_color") NkColor nk_rgb_f(float r, float g, float b, @NativeType("struct nk_color") NkColor __result) {
        nnk_rgb_f(r, g, b, __result.address());
        return __result;
    }

    // --- [ nk_rgb_fv ] ---

    /** {@code struct nk_color nk_rgb_fv(float const * rgb)} */
    public static void nnk_rgb_fv(long rgb, long __result) {
        $.rgb_fv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), rgb);
    }

    /** {@code struct nk_color nk_rgb_fv(float const * rgb)} */
    public static @NativeType("struct nk_color") NkColor nk_rgb_fv(@NativeType("float const *") FloatBuffer rgb, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgb, 3);
        }
        nnk_rgb_fv(memAddress(rgb), __result.address());
        return __result;
    }

    // --- [ nk_rgb_cf ] ---

    /** {@code struct nk_color nk_rgb_cf(struct nk_colorf c)} */
    public static void nnk_rgb_cf(long c, long __result) {
        $.rgb_cf((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkColorf.$.ofAddress(c));
    }

    /** {@code struct nk_color nk_rgb_cf(struct nk_colorf c)} */
    public static @NativeType("struct nk_color") NkColor nk_rgb_cf(@NativeType("struct nk_colorf") NkColorf c, @NativeType("struct nk_color") NkColor __result) {
        nnk_rgb_cf(c.address(), __result.address());
        return __result;
    }

    // --- [ nk_rgb_hex ] ---

    /** {@code struct nk_color nk_rgb_hex(char const * rgb)} */
    public static void nnk_rgb_hex(long rgb, long __result) {
        $.rgb_hex((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), rgb);
    }

    /** {@code struct nk_color nk_rgb_hex(char const * rgb)} */
    public static @NativeType("struct nk_color") NkColor nk_rgb_hex(@NativeType("char const *") ByteBuffer rgb, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgb, 6);
        }
        nnk_rgb_hex(memAddress(rgb), __result.address());
        return __result;
    }

    /** {@code struct nk_color nk_rgb_hex(char const * rgb)} */
    public static @NativeType("struct nk_color") NkColor nk_rgb_hex(@NativeType("char const *") CharSequence rgb, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgb, 6);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(rgb, true);
            var rgbEncoded = stack.getPointerAddress();
            nnk_rgb_hex(rgbEncoded, __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_rgb_factor ] ---

    /** {@code struct nk_color nk_rgb_factor(struct nk_color col, float factor)} */
    public static void nnk_rgb_factor(long col, float factor, long __result) {
        $.rgb_factor((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkColor.$.ofAddress(col), factor);
    }

    /** {@code struct nk_color nk_rgb_factor(struct nk_color col, float factor)} */
    public static @NativeType("struct nk_color") NkColor nk_rgb_factor(@NativeType("struct nk_color") NkColor col, float factor, @NativeType("struct nk_color") NkColor __result) {
        nnk_rgb_factor(col.address(), factor, __result.address());
        return __result;
    }

    // --- [ nk_rgba ] ---

    /** {@code struct nk_color nk_rgba(int r, int g, int b, int a)} */
    public static void nnk_rgba(int r, int g, int b, int a, long __result) {
        $.rgba((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), r, g, b, a);
    }

    /** {@code struct nk_color nk_rgba(int r, int g, int b, int a)} */
    public static @NativeType("struct nk_color") NkColor nk_rgba(int r, int g, int b, int a, @NativeType("struct nk_color") NkColor __result) {
        nnk_rgba(r, g, b, a, __result.address());
        return __result;
    }

    // --- [ nk_rgba_u32 ] ---

    /** {@code struct nk_color nk_rgba_u32(nk_uint in)} */
    public static void nnk_rgba_u32(int in, long __result) {
        $.rgba_u32((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), in);
    }

    /** {@code struct nk_color nk_rgba_u32(nk_uint in)} */
    public static @NativeType("struct nk_color") NkColor nk_rgba_u32(@NativeType("nk_uint") int in, @NativeType("struct nk_color") NkColor __result) {
        nnk_rgba_u32(in, __result.address());
        return __result;
    }

    // --- [ nk_rgba_iv ] ---

    /** {@code struct nk_color nk_rgba_iv(int const * rgba)} */
    public static void nnk_rgba_iv(long rgba, long __result) {
        $.rgba_iv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), rgba);
    }

    /** {@code struct nk_color nk_rgba_iv(int const * rgba)} */
    public static @NativeType("struct nk_color") NkColor nk_rgba_iv(@NativeType("int const *") IntBuffer rgba, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgba, 4);
        }
        nnk_rgba_iv(memAddress(rgba), __result.address());
        return __result;
    }

    // --- [ nk_rgba_bv ] ---

    /** {@code struct nk_color nk_rgba_bv(nk_byte const * rgba)} */
    public static void nnk_rgba_bv(long rgba, long __result) {
        $.rgba_bv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), rgba);
    }

    /** {@code struct nk_color nk_rgba_bv(nk_byte const * rgba)} */
    public static @NativeType("struct nk_color") NkColor nk_rgba_bv(@NativeType("nk_byte const *") ByteBuffer rgba, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgba, 4);
        }
        nnk_rgba_bv(memAddress(rgba), __result.address());
        return __result;
    }

    // --- [ nk_rgba_f ] ---

    /** {@code struct nk_color nk_rgba_f(float r, float g, float b, float a)} */
    public static void nnk_rgba_f(float r, float g, float b, float a, long __result) {
        $.rgba_f((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), r, g, b, a);
    }

    /** {@code struct nk_color nk_rgba_f(float r, float g, float b, float a)} */
    public static @NativeType("struct nk_color") NkColor nk_rgba_f(float r, float g, float b, float a, @NativeType("struct nk_color") NkColor __result) {
        nnk_rgba_f(r, g, b, a, __result.address());
        return __result;
    }

    // --- [ nk_rgba_fv ] ---

    /** {@code struct nk_color nk_rgba_fv(float const * rgba)} */
    public static void nnk_rgba_fv(long rgba, long __result) {
        $.rgba_fv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), rgba);
    }

    /** {@code struct nk_color nk_rgba_fv(float const * rgba)} */
    public static @NativeType("struct nk_color") NkColor nk_rgba_fv(@NativeType("float const *") FloatBuffer rgba, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgba, 4);
        }
        nnk_rgba_fv(memAddress(rgba), __result.address());
        return __result;
    }

    // --- [ nk_rgba_cf ] ---

    /** {@code struct nk_color nk_rgba_cf(struct nk_colorf c)} */
    public static void nnk_rgba_cf(long c, long __result) {
        $.rgba_cf((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkColorf.$.ofAddress(c));
    }

    /** {@code struct nk_color nk_rgba_cf(struct nk_colorf c)} */
    public static @NativeType("struct nk_color") NkColor nk_rgba_cf(@NativeType("struct nk_colorf") NkColorf c, @NativeType("struct nk_color") NkColor __result) {
        nnk_rgba_cf(c.address(), __result.address());
        return __result;
    }

    // --- [ nk_rgba_hex ] ---

    /** {@code struct nk_color nk_rgba_hex(char const * rgba)} */
    public static void nnk_rgba_hex(long rgba, long __result) {
        $.rgba_hex((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), rgba);
    }

    /** {@code struct nk_color nk_rgba_hex(char const * rgba)} */
    public static @NativeType("struct nk_color") NkColor nk_rgba_hex(@NativeType("char const *") ByteBuffer rgba, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgba, 8);
        }
        nnk_rgba_hex(memAddress(rgba), __result.address());
        return __result;
    }

    /** {@code struct nk_color nk_rgba_hex(char const * rgba)} */
    public static @NativeType("struct nk_color") NkColor nk_rgba_hex(@NativeType("char const *") CharSequence rgba, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(rgba, 8);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(rgba, true);
            var rgbaEncoded = stack.getPointerAddress();
            nnk_rgba_hex(rgbaEncoded, __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_hsva_colorf ] ---

    /** {@code struct nk_colorf nk_hsva_colorf(float h, float s, float v, float a)} */
    public static void nnk_hsva_colorf(float h, float s, float v, float a, long __result) {
        $.hsva_colorf((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), h, s, v, a);
    }

    /** {@code struct nk_colorf nk_hsva_colorf(float h, float s, float v, float a)} */
    public static @NativeType("struct nk_colorf") NkColorf nk_hsva_colorf(float h, float s, float v, float a, @NativeType("struct nk_colorf") NkColorf __result) {
        nnk_hsva_colorf(h, s, v, a, __result.address());
        return __result;
    }

    // --- [ nk_hsva_colorfv ] ---

    /** {@code struct nk_colorf nk_hsva_colorfv(float const * c)} */
    public static void nnk_hsva_colorfv(long c, long __result) {
        $.hsva_colorfv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), c);
    }

    /** {@code struct nk_colorf nk_hsva_colorfv(float const * c)} */
    public static @NativeType("struct nk_colorf") NkColorf nk_hsva_colorfv(@NativeType("float const *") FloatBuffer c, @NativeType("struct nk_colorf") NkColorf __result) {
        if (CHECKS) {
            check(c, 4);
        }
        nnk_hsva_colorfv(memAddress(c), __result.address());
        return __result;
    }

    // --- [ nk_colorf_hsva_f ] ---

    /** {@code void nk_colorf_hsva_f(float * out_h, float * out_s, float * out_v, float * out_a, struct nk_colorf in)} */
    public static void nnk_colorf_hsva_f(long out_h, long out_s, long out_v, long out_a, long in) {
        $.colorf_hsva_f(out_h, out_s, out_v, out_a, NkColorf.$.ofAddress(in));
    }

    /** {@code void nk_colorf_hsva_f(float * out_h, float * out_s, float * out_v, float * out_a, struct nk_colorf in)} */
    public static void nk_colorf_hsva_f(@NativeType("float *") FloatBuffer out_h, @NativeType("float *") FloatBuffer out_s, @NativeType("float *") FloatBuffer out_v, @NativeType("float *") FloatBuffer out_a, @NativeType("struct nk_colorf") NkColorf in) {
        if (CHECKS) {
            check(out_h, 1);
            check(out_s, 1);
            check(out_v, 1);
            check(out_a, 1);
        }
        nnk_colorf_hsva_f(memAddress(out_h), memAddress(out_s), memAddress(out_v), memAddress(out_a), in.address());
    }

    // --- [ nk_colorf_hsva_fv ] ---

    /** {@code void nk_colorf_hsva_fv(float * hsva, struct nk_colorf in)} */
    public static void nnk_colorf_hsva_fv(long hsva, long in) {
        $.colorf_hsva_fv(hsva, NkColorf.$.ofAddress(in));
    }

    /** {@code void nk_colorf_hsva_fv(float * hsva, struct nk_colorf in)} */
    public static void nk_colorf_hsva_fv(@NativeType("float *") FloatBuffer hsva, @NativeType("struct nk_colorf") NkColorf in) {
        if (CHECKS) {
            check(hsva, 4);
        }
        nnk_colorf_hsva_fv(memAddress(hsva), in.address());
    }

    // --- [ nk_hsv ] ---

    /** {@code struct nk_color nk_hsv(int h, int s, int v)} */
    public static void nnk_hsv(int h, int s, int v, long __result) {
        $.hsv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), h, s, v);
    }

    /** {@code struct nk_color nk_hsv(int h, int s, int v)} */
    public static @NativeType("struct nk_color") NkColor nk_hsv(int h, int s, int v, @NativeType("struct nk_color") NkColor __result) {
        nnk_hsv(h, s, v, __result.address());
        return __result;
    }

    // --- [ nk_hsv_iv ] ---

    /** {@code struct nk_color nk_hsv_iv(int const * hsv)} */
    public static void nnk_hsv_iv(long hsv, long __result) {
        $.hsv_iv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), hsv);
    }

    /** {@code struct nk_color nk_hsv_iv(int const * hsv)} */
    public static @NativeType("struct nk_color") NkColor nk_hsv_iv(@NativeType("int const *") IntBuffer hsv, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(hsv, 3);
        }
        nnk_hsv_iv(memAddress(hsv), __result.address());
        return __result;
    }

    // --- [ nk_hsv_bv ] ---

    /** {@code struct nk_color nk_hsv_bv(nk_byte const * hsv)} */
    public static void nnk_hsv_bv(long hsv, long __result) {
        $.hsv_bv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), hsv);
    }

    /** {@code struct nk_color nk_hsv_bv(nk_byte const * hsv)} */
    public static @NativeType("struct nk_color") NkColor nk_hsv_bv(@NativeType("nk_byte const *") ByteBuffer hsv, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(hsv, 3);
        }
        nnk_hsv_bv(memAddress(hsv), __result.address());
        return __result;
    }

    // --- [ nk_hsv_f ] ---

    /** {@code struct nk_color nk_hsv_f(float h, float s, float v)} */
    public static void nnk_hsv_f(float h, float s, float v, long __result) {
        $.hsv_f((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), h, s, v);
    }

    /** {@code struct nk_color nk_hsv_f(float h, float s, float v)} */
    public static @NativeType("struct nk_color") NkColor nk_hsv_f(float h, float s, float v, @NativeType("struct nk_color") NkColor __result) {
        nnk_hsv_f(h, s, v, __result.address());
        return __result;
    }

    // --- [ nk_hsv_fv ] ---

    /** {@code struct nk_color nk_hsv_fv(float const * hsv)} */
    public static void nnk_hsv_fv(long hsv, long __result) {
        $.hsv_fv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), hsv);
    }

    /** {@code struct nk_color nk_hsv_fv(float const * hsv)} */
    public static @NativeType("struct nk_color") NkColor nk_hsv_fv(@NativeType("float const *") FloatBuffer hsv, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(hsv, 3);
        }
        nnk_hsv_fv(memAddress(hsv), __result.address());
        return __result;
    }

    // --- [ nk_hsva ] ---

    /** {@code struct nk_color nk_hsva(int h, int s, int v, int a)} */
    public static void nnk_hsva(int h, int s, int v, int a, long __result) {
        $.hsva((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), h, s, v, a);
    }

    /** {@code struct nk_color nk_hsva(int h, int s, int v, int a)} */
    public static @NativeType("struct nk_color") NkColor nk_hsva(int h, int s, int v, int a, @NativeType("struct nk_color") NkColor __result) {
        nnk_hsva(h, s, v, a, __result.address());
        return __result;
    }

    // --- [ nk_hsva_iv ] ---

    /** {@code struct nk_color nk_hsva_iv(int const * hsva)} */
    public static void nnk_hsva_iv(long hsva, long __result) {
        $.hsva_iv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), hsva);
    }

    /** {@code struct nk_color nk_hsva_iv(int const * hsva)} */
    public static @NativeType("struct nk_color") NkColor nk_hsva_iv(@NativeType("int const *") IntBuffer hsva, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(hsva, 4);
        }
        nnk_hsva_iv(memAddress(hsva), __result.address());
        return __result;
    }

    // --- [ nk_hsva_bv ] ---

    /** {@code struct nk_color nk_hsva_bv(nk_byte const * hsva)} */
    public static void nnk_hsva_bv(long hsva, long __result) {
        $.hsva_bv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), hsva);
    }

    /** {@code struct nk_color nk_hsva_bv(nk_byte const * hsva)} */
    public static @NativeType("struct nk_color") NkColor nk_hsva_bv(@NativeType("nk_byte const *") ByteBuffer hsva, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(hsva, 4);
        }
        nnk_hsva_bv(memAddress(hsva), __result.address());
        return __result;
    }

    // --- [ nk_hsva_f ] ---

    /** {@code struct nk_color nk_hsva_f(float h, float s, float v, float a)} */
    public static void nnk_hsva_f(float h, float s, float v, float a, long __result) {
        $.hsva_f((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), h, s, v, a);
    }

    /** {@code struct nk_color nk_hsva_f(float h, float s, float v, float a)} */
    public static @NativeType("struct nk_color") NkColor nk_hsva_f(float h, float s, float v, float a, @NativeType("struct nk_color") NkColor __result) {
        nnk_hsva_f(h, s, v, a, __result.address());
        return __result;
    }

    // --- [ nk_hsva_fv ] ---

    /** {@code struct nk_color nk_hsva_fv(float const * hsva)} */
    public static void nnk_hsva_fv(long hsva, long __result) {
        $.hsva_fv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), hsva);
    }

    /** {@code struct nk_color nk_hsva_fv(float const * hsva)} */
    public static @NativeType("struct nk_color") NkColor nk_hsva_fv(@NativeType("float const *") FloatBuffer hsva, @NativeType("struct nk_color") NkColor __result) {
        if (CHECKS) {
            check(hsva, 4);
        }
        nnk_hsva_fv(memAddress(hsva), __result.address());
        return __result;
    }

    // --- [ nk_color_f ] ---

    /** {@code void nk_color_f(float * r, float * g, float * b, float * a, struct nk_color color)} */
    public static void nnk_color_f(long r, long g, long b, long a, long color) {
        $.color_f(r, g, b, a, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_f(float * r, float * g, float * b, float * a, struct nk_color color)} */
    public static void nk_color_f(@NativeType("float *") FloatBuffer r, @NativeType("float *") FloatBuffer g, @NativeType("float *") FloatBuffer b, @NativeType("float *") FloatBuffer a, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(r, 1);
            check(g, 1);
            check(b, 1);
            check(a, 1);
        }
        nnk_color_f(memAddress(r), memAddress(g), memAddress(b), memAddress(a), color.address());
    }

    // --- [ nk_color_fv ] ---

    /** {@code void nk_color_fv(float * rgba_out, struct nk_color color)} */
    public static void nnk_color_fv(long rgba_out, long color) {
        $.color_fv(rgba_out, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_fv(float * rgba_out, struct nk_color color)} */
    public static void nk_color_fv(@NativeType("float *") FloatBuffer rgba_out, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(rgba_out, 4);
        }
        nnk_color_fv(memAddress(rgba_out), color.address());
    }

    // --- [ nk_color_cf ] ---

    /** {@code struct nk_colorf nk_color_cf(struct nk_color color)} */
    public static void nnk_color_cf(long color, long __result) {
        $.color_cf((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkColor.$.ofAddress(color));
    }

    /** {@code struct nk_colorf nk_color_cf(struct nk_color color)} */
    public static @NativeType("struct nk_colorf") NkColorf nk_color_cf(@NativeType("struct nk_color") NkColor color, @NativeType("struct nk_colorf") NkColorf __result) {
        nnk_color_cf(color.address(), __result.address());
        return __result;
    }

    // --- [ nk_color_d ] ---

    /** {@code void nk_color_d(double * r, double * g, double * b, double * a, struct nk_color color)} */
    public static void nnk_color_d(long r, long g, long b, long a, long color) {
        $.color_d(r, g, b, a, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_d(double * r, double * g, double * b, double * a, struct nk_color color)} */
    public static void nk_color_d(@NativeType("double *") DoubleBuffer r, @NativeType("double *") DoubleBuffer g, @NativeType("double *") DoubleBuffer b, @NativeType("double *") DoubleBuffer a, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(r, 1);
            check(g, 1);
            check(b, 1);
            check(a, 1);
        }
        nnk_color_d(memAddress(r), memAddress(g), memAddress(b), memAddress(a), color.address());
    }

    // --- [ nk_color_dv ] ---

    /** {@code void nk_color_dv(double * rgba_out, struct nk_color color)} */
    public static void nnk_color_dv(long rgba_out, long color) {
        $.color_dv(rgba_out, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_dv(double * rgba_out, struct nk_color color)} */
    public static void nk_color_dv(@NativeType("double *") DoubleBuffer rgba_out, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(rgba_out, 4);
        }
        nnk_color_dv(memAddress(rgba_out), color.address());
    }

    // --- [ nk_color_u32 ] ---

    /** {@code nk_uint nk_color_u32(struct nk_color color)} */
    public static int nnk_color_u32(long color) {
        return $.color_u32(NkColor.$.ofAddress(color));
    }

    /** {@code nk_uint nk_color_u32(struct nk_color color)} */
    public static @NativeType("nk_uint") int nk_color_u32(@NativeType("struct nk_color") NkColor color) {
        return nnk_color_u32(color.address());
    }

    // --- [ nk_color_hex_rgba ] ---

    /** {@code void nk_color_hex_rgba(char * output, struct nk_color color)} */
    public static void nnk_color_hex_rgba(long output, long color) {
        $.color_hex_rgba(output, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hex_rgba(char * output, struct nk_color color)} */
    public static void nk_color_hex_rgba(@NativeType("char *") ByteBuffer output, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(output, 8);
        }
        nnk_color_hex_rgba(memAddress(output), color.address());
    }

    // --- [ nk_color_hex_rgb ] ---

    /** {@code void nk_color_hex_rgb(char * output, struct nk_color color)} */
    public static void nnk_color_hex_rgb(long output, long color) {
        $.color_hex_rgb(output, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hex_rgb(char * output, struct nk_color color)} */
    public static void nk_color_hex_rgb(@NativeType("char *") ByteBuffer output, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(output, 6);
        }
        nnk_color_hex_rgb(memAddress(output), color.address());
    }

    // --- [ nk_color_hsv_i ] ---

    /** {@code void nk_color_hsv_i(int * out_h, int * out_s, int * out_v, struct nk_color color)} */
    public static void nnk_color_hsv_i(long out_h, long out_s, long out_v, long color) {
        $.color_hsv_i(out_h, out_s, out_v, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsv_i(int * out_h, int * out_s, int * out_v, struct nk_color color)} */
    public static void nk_color_hsv_i(@NativeType("int *") IntBuffer out_h, @NativeType("int *") IntBuffer out_s, @NativeType("int *") IntBuffer out_v, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(out_h, 1);
            check(out_s, 1);
            check(out_v, 1);
        }
        nnk_color_hsv_i(memAddress(out_h), memAddress(out_s), memAddress(out_v), color.address());
    }

    // --- [ nk_color_hsv_b ] ---

    /** {@code void nk_color_hsv_b(nk_byte * out_h, nk_byte * out_s, nk_byte * out_v, struct nk_color color)} */
    public static void nnk_color_hsv_b(long out_h, long out_s, long out_v, long color) {
        $.color_hsv_b(out_h, out_s, out_v, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsv_b(nk_byte * out_h, nk_byte * out_s, nk_byte * out_v, struct nk_color color)} */
    public static void nk_color_hsv_b(@NativeType("nk_byte *") ByteBuffer out_h, @NativeType("nk_byte *") ByteBuffer out_s, @NativeType("nk_byte *") ByteBuffer out_v, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(out_h, 1);
            check(out_s, 1);
            check(out_v, 1);
        }
        nnk_color_hsv_b(memAddress(out_h), memAddress(out_s), memAddress(out_v), color.address());
    }

    // --- [ nk_color_hsv_iv ] ---

    /** {@code void nk_color_hsv_iv(int * hsv_out, struct nk_color color)} */
    public static void nnk_color_hsv_iv(long hsv_out, long color) {
        $.color_hsv_iv(hsv_out, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsv_iv(int * hsv_out, struct nk_color color)} */
    public static void nk_color_hsv_iv(@NativeType("int *") IntBuffer hsv_out, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(hsv_out, 3);
        }
        nnk_color_hsv_iv(memAddress(hsv_out), color.address());
    }

    // --- [ nk_color_hsv_bv ] ---

    /** {@code void nk_color_hsv_bv(nk_byte * hsv_out, struct nk_color color)} */
    public static void nnk_color_hsv_bv(long hsv_out, long color) {
        $.color_hsv_bv(hsv_out, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsv_bv(nk_byte * hsv_out, struct nk_color color)} */
    public static void nk_color_hsv_bv(@NativeType("nk_byte *") ByteBuffer hsv_out, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(hsv_out, 3);
        }
        nnk_color_hsv_bv(memAddress(hsv_out), color.address());
    }

    // --- [ nk_color_hsv_f ] ---

    /** {@code void nk_color_hsv_f(float * out_h, float * out_s, float * out_v, struct nk_color color)} */
    public static void nnk_color_hsv_f(long out_h, long out_s, long out_v, long color) {
        $.color_hsv_f(out_h, out_s, out_v, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsv_f(float * out_h, float * out_s, float * out_v, struct nk_color color)} */
    public static void nk_color_hsv_f(@NativeType("float *") FloatBuffer out_h, @NativeType("float *") FloatBuffer out_s, @NativeType("float *") FloatBuffer out_v, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(out_h, 1);
            check(out_s, 1);
            check(out_v, 1);
        }
        nnk_color_hsv_f(memAddress(out_h), memAddress(out_s), memAddress(out_v), color.address());
    }

    // --- [ nk_color_hsv_fv ] ---

    /** {@code void nk_color_hsv_fv(float * hsv_out, struct nk_color color)} */
    public static void nnk_color_hsv_fv(long hsv_out, long color) {
        $.color_hsv_fv(hsv_out, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsv_fv(float * hsv_out, struct nk_color color)} */
    public static void nk_color_hsv_fv(@NativeType("float *") FloatBuffer hsv_out, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(hsv_out, 3);
        }
        nnk_color_hsv_fv(memAddress(hsv_out), color.address());
    }

    // --- [ nk_color_hsva_i ] ---

    /** {@code void nk_color_hsva_i(int * h, int * s, int * v, int * a, struct nk_color color)} */
    public static void nnk_color_hsva_i(long h, long s, long v, long a, long color) {
        $.color_hsva_i(h, s, v, a, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsva_i(int * h, int * s, int * v, int * a, struct nk_color color)} */
    public static void nk_color_hsva_i(@NativeType("int *") IntBuffer h, @NativeType("int *") IntBuffer s, @NativeType("int *") IntBuffer v, @NativeType("int *") IntBuffer a, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(h, 1);
            check(s, 1);
            check(v, 1);
            check(a, 1);
        }
        nnk_color_hsva_i(memAddress(h), memAddress(s), memAddress(v), memAddress(a), color.address());
    }

    // --- [ nk_color_hsva_b ] ---

    /** {@code void nk_color_hsva_b(nk_byte * h, nk_byte * s, nk_byte * v, nk_byte * a, struct nk_color color)} */
    public static void nnk_color_hsva_b(long h, long s, long v, long a, long color) {
        $.color_hsva_b(h, s, v, a, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsva_b(nk_byte * h, nk_byte * s, nk_byte * v, nk_byte * a, struct nk_color color)} */
    public static void nk_color_hsva_b(@NativeType("nk_byte *") ByteBuffer h, @NativeType("nk_byte *") ByteBuffer s, @NativeType("nk_byte *") ByteBuffer v, @NativeType("nk_byte *") ByteBuffer a, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(h, 1);
            check(s, 1);
            check(v, 1);
            check(a, 1);
        }
        nnk_color_hsva_b(memAddress(h), memAddress(s), memAddress(v), memAddress(a), color.address());
    }

    // --- [ nk_color_hsva_iv ] ---

    /** {@code void nk_color_hsva_iv(int * hsva_out, struct nk_color color)} */
    public static void nnk_color_hsva_iv(long hsva_out, long color) {
        $.color_hsva_iv(hsva_out, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsva_iv(int * hsva_out, struct nk_color color)} */
    public static void nk_color_hsva_iv(@NativeType("int *") IntBuffer hsva_out, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(hsva_out, 4);
        }
        nnk_color_hsva_iv(memAddress(hsva_out), color.address());
    }

    // --- [ nk_color_hsva_bv ] ---

    /** {@code void nk_color_hsva_bv(nk_byte * hsva_out, struct nk_color color)} */
    public static void nnk_color_hsva_bv(long hsva_out, long color) {
        $.color_hsva_bv(hsva_out, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsva_bv(nk_byte * hsva_out, struct nk_color color)} */
    public static void nk_color_hsva_bv(@NativeType("nk_byte *") ByteBuffer hsva_out, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(hsva_out, 4);
        }
        nnk_color_hsva_bv(memAddress(hsva_out), color.address());
    }

    // --- [ nk_color_hsva_f ] ---

    /** {@code void nk_color_hsva_f(float * out_h, float * out_s, float * out_v, float * out_a, struct nk_color color)} */
    public static void nnk_color_hsva_f(long out_h, long out_s, long out_v, long out_a, long color) {
        $.color_hsva_f(out_h, out_s, out_v, out_a, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsva_f(float * out_h, float * out_s, float * out_v, float * out_a, struct nk_color color)} */
    public static void nk_color_hsva_f(@NativeType("float *") FloatBuffer out_h, @NativeType("float *") FloatBuffer out_s, @NativeType("float *") FloatBuffer out_v, @NativeType("float *") FloatBuffer out_a, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(out_h, 1);
            check(out_s, 1);
            check(out_v, 1);
            check(out_a, 1);
        }
        nnk_color_hsva_f(memAddress(out_h), memAddress(out_s), memAddress(out_v), memAddress(out_a), color.address());
    }

    // --- [ nk_color_hsva_fv ] ---

    /** {@code void nk_color_hsva_fv(float * hsva_out, struct nk_color color)} */
    public static void nnk_color_hsva_fv(long hsva_out, long color) {
        $.color_hsva_fv(hsva_out, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_color_hsva_fv(float * hsva_out, struct nk_color color)} */
    public static void nk_color_hsva_fv(@NativeType("float *") FloatBuffer hsva_out, @NativeType("struct nk_color") NkColor color) {
        if (CHECKS) {
            check(hsva_out, 4);
        }
        nnk_color_hsva_fv(memAddress(hsva_out), color.address());
    }

    // --- [ nk_handle_ptr ] ---

    /** {@code nk_handle nk_handle_ptr(void * ptr)} */
    public static void nnk_handle_ptr(long ptr, long __result) {
        $.handle_ptr((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ptr);
    }

    /** {@code nk_handle nk_handle_ptr(void * ptr)} */
    public static @NativeType("nk_handle") NkHandle nk_handle_ptr(@NativeType("void *") long ptr, @NativeType("nk_handle") NkHandle __result) {
        nnk_handle_ptr(ptr, __result.address());
        return __result;
    }

    // --- [ nk_handle_id ] ---

    /** {@code nk_handle nk_handle_id(int id)} */
    public static void nnk_handle_id(int id, long __result) {
        $.handle_id((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), id);
    }

    /** {@code nk_handle nk_handle_id(int id)} */
    public static @NativeType("nk_handle") NkHandle nk_handle_id(int id, @NativeType("nk_handle") NkHandle __result) {
        nnk_handle_id(id, __result.address());
        return __result;
    }

    // --- [ nk_image_handle ] ---

    /** {@code struct nk_image nk_image_handle(nk_handle handle)} */
    public static void nnk_image_handle(long handle, long __result) {
        $.image_handle((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkHandle.$.ofAddress(handle));
    }

    /** {@code struct nk_image nk_image_handle(nk_handle handle)} */
    public static @NativeType("struct nk_image") NkImage nk_image_handle(@NativeType("nk_handle") NkHandle handle, @NativeType("struct nk_image") NkImage __result) {
        nnk_image_handle(handle.address(), __result.address());
        return __result;
    }

    // --- [ nk_image_ptr ] ---

    /** {@code struct nk_image nk_image_ptr(void * ptr)} */
    public static void nnk_image_ptr(long ptr, long __result) {
        $.image_ptr((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ptr);
    }

    /** {@code struct nk_image nk_image_ptr(void * ptr)} */
    public static @NativeType("struct nk_image") NkImage nk_image_ptr(@NativeType("void *") long ptr, @NativeType("struct nk_image") NkImage __result) {
        nnk_image_ptr(ptr, __result.address());
        return __result;
    }

    // --- [ nk_image_id ] ---

    /** {@code struct nk_image nk_image_id(int id)} */
    public static void nnk_image_id(int id, long __result) {
        $.image_id((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), id);
    }

    /** {@code struct nk_image nk_image_id(int id)} */
    public static @NativeType("struct nk_image") NkImage nk_image_id(int id, @NativeType("struct nk_image") NkImage __result) {
        nnk_image_id(id, __result.address());
        return __result;
    }

    // --- [ nk_image_is_subimage ] ---

    /** {@code nk_bool nk_image_is_subimage(struct nk_image const * img)} */
    public static @NativeType("nk_bool") boolean nk_image_is_subimage(@NativeType("struct nk_image const *") NkImage img) {
        return $.image_is_subimage(img.address());
    }

    // --- [ nk_subimage_ptr ] ---

    /** {@code struct nk_image nk_subimage_ptr(void * ptr, nk_ushort w, nk_ushort h, struct nk_rect sub_region)} */
    public static void nnk_subimage_ptr(long ptr, short w, short h, long sub_region, long __result) {
        $.subimage_ptr((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ptr, w, h, NkRect.$.ofAddress(sub_region));
    }

    /** {@code struct nk_image nk_subimage_ptr(void * ptr, nk_ushort w, nk_ushort h, struct nk_rect sub_region)} */
    public static @NativeType("struct nk_image") NkImage nk_subimage_ptr(@NativeType("void *") long ptr, @NativeType("nk_ushort") short w, @NativeType("nk_ushort") short h, @NativeType("struct nk_rect") NkRect sub_region, @NativeType("struct nk_image") NkImage __result) {
        nnk_subimage_ptr(ptr, w, h, sub_region.address(), __result.address());
        return __result;
    }

    // --- [ nk_subimage_id ] ---

    /** {@code struct nk_image nk_subimage_id(int id, nk_ushort w, nk_ushort h, struct nk_rect sub_region)} */
    public static void nnk_subimage_id(int id, short w, short h, long sub_region, long __result) {
        $.subimage_id((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), id, w, h, NkRect.$.ofAddress(sub_region));
    }

    /** {@code struct nk_image nk_subimage_id(int id, nk_ushort w, nk_ushort h, struct nk_rect sub_region)} */
    public static @NativeType("struct nk_image") NkImage nk_subimage_id(int id, @NativeType("nk_ushort") short w, @NativeType("nk_ushort") short h, @NativeType("struct nk_rect") NkRect sub_region, @NativeType("struct nk_image") NkImage __result) {
        nnk_subimage_id(id, w, h, sub_region.address(), __result.address());
        return __result;
    }

    // --- [ nk_subimage_handle ] ---

    /** {@code struct nk_image nk_subimage_handle(nk_handle handle, nk_ushort w, nk_ushort h, struct nk_rect sub_region)} */
    public static void nnk_subimage_handle(long handle, short w, short h, long sub_region, long __result) {
        $.subimage_handle((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkHandle.$.ofAddress(handle), w, h, NkRect.$.ofAddress(sub_region));
    }

    /** {@code struct nk_image nk_subimage_handle(nk_handle handle, nk_ushort w, nk_ushort h, struct nk_rect sub_region)} */
    public static @NativeType("struct nk_image") NkImage nk_subimage_handle(@NativeType("nk_handle") NkHandle handle, @NativeType("nk_ushort") short w, @NativeType("nk_ushort") short h, @NativeType("struct nk_rect") NkRect sub_region, @NativeType("struct nk_image") NkImage __result) {
        nnk_subimage_handle(handle.address(), w, h, sub_region.address(), __result.address());
        return __result;
    }

    // --- [ nk_nine_slice_handle ] ---

    /** {@code struct nk_nine_slice nk_nine_slice_handle(nk_handle handle, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static void nnk_nine_slice_handle(long handle, short l, short t, short r, short b, long __result) {
        $.nine_slice_handle((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkHandle.$.ofAddress(handle), l, t, r, b);
    }

    /** {@code struct nk_nine_slice nk_nine_slice_handle(nk_handle handle, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static @NativeType("struct nk_nine_slice") NkNineSlice nk_nine_slice_handle(@NativeType("nk_handle") NkHandle handle, @NativeType("nk_ushort") short l, @NativeType("nk_ushort") short t, @NativeType("nk_ushort") short r, @NativeType("nk_ushort") short b, @NativeType("struct nk_nine_slice") NkNineSlice __result) {
        nnk_nine_slice_handle(handle.address(), l, t, r, b, __result.address());
        return __result;
    }

    // --- [ nk_nine_slice_ptr ] ---

    /** {@code struct nk_nine_slice nk_nine_slice_ptr(void * ptr, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static void nnk_nine_slice_ptr(long ptr, short l, short t, short r, short b, long __result) {
        $.nine_slice_ptr((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ptr, l, t, r, b);
    }

    /** {@code struct nk_nine_slice nk_nine_slice_ptr(void * ptr, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static @NativeType("struct nk_nine_slice") NkNineSlice nk_nine_slice_ptr(@NativeType("void *") long ptr, @NativeType("nk_ushort") short l, @NativeType("nk_ushort") short t, @NativeType("nk_ushort") short r, @NativeType("nk_ushort") short b, @NativeType("struct nk_nine_slice") NkNineSlice __result) {
        nnk_nine_slice_ptr(ptr, l, t, r, b, __result.address());
        return __result;
    }

    // --- [ nk_nine_slice_id ] ---

    /** {@code struct nk_nine_slice nk_nine_slice_id(int id, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static void nnk_nine_slice_id(int id, short l, short t, short r, short b, long __result) {
        $.nine_slice_id((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), id, l, t, r, b);
    }

    /** {@code struct nk_nine_slice nk_nine_slice_id(int id, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static @NativeType("struct nk_nine_slice") NkNineSlice nk_nine_slice_id(int id, @NativeType("nk_ushort") short l, @NativeType("nk_ushort") short t, @NativeType("nk_ushort") short r, @NativeType("nk_ushort") short b, @NativeType("struct nk_nine_slice") NkNineSlice __result) {
        nnk_nine_slice_id(id, l, t, r, b, __result.address());
        return __result;
    }

    // --- [ nk_nine_slice_is_sub9slice ] ---

    /** {@code int nk_nine_slice_is_sub9slice(struct nk_nine_slice const * img)} */
    public static @NativeType("int") boolean nk_nine_slice_is_sub9slice(@NativeType("struct nk_nine_slice const *") NkNineSlice img) {
        return $.nine_slice_is_sub9slice(img.address());
    }

    // --- [ nk_sub9slice_ptr ] ---

    /** {@code struct nk_nine_slice nk_sub9slice_ptr(void * ptr, nk_ushort w, nk_ushort h, struct nk_rect sub_region, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static void nnk_sub9slice_ptr(long ptr, short w, short h, long sub_region, short l, short t, short r, short b, long __result) {
        $.sub9slice_ptr((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ptr, w, h, NkRect.$.ofAddress(sub_region), l, t, r, b);
    }

    /** {@code struct nk_nine_slice nk_sub9slice_ptr(void * ptr, nk_ushort w, nk_ushort h, struct nk_rect sub_region, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static @NativeType("struct nk_nine_slice") NkNineSlice nk_sub9slice_ptr(@NativeType("void *") long ptr, @NativeType("nk_ushort") short w, @NativeType("nk_ushort") short h, @NativeType("struct nk_rect") NkRect sub_region, @NativeType("nk_ushort") short l, @NativeType("nk_ushort") short t, @NativeType("nk_ushort") short r, @NativeType("nk_ushort") short b, @NativeType("struct nk_nine_slice") NkNineSlice __result) {
        nnk_sub9slice_ptr(ptr, w, h, sub_region.address(), l, t, r, b, __result.address());
        return __result;
    }

    // --- [ nk_sub9slice_id ] ---

    /** {@code struct nk_nine_slice nk_sub9slice_id(int id, nk_ushort w, nk_ushort h, struct nk_rect sub_region, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static void nnk_sub9slice_id(int id, short w, short h, long sub_region, short l, short t, short r, short b, long __result) {
        $.sub9slice_id((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), id, w, h, NkRect.$.ofAddress(sub_region), l, t, r, b);
    }

    /** {@code struct nk_nine_slice nk_sub9slice_id(int id, nk_ushort w, nk_ushort h, struct nk_rect sub_region, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static @NativeType("struct nk_nine_slice") NkNineSlice nk_sub9slice_id(int id, @NativeType("nk_ushort") short w, @NativeType("nk_ushort") short h, @NativeType("struct nk_rect") NkRect sub_region, @NativeType("nk_ushort") short l, @NativeType("nk_ushort") short t, @NativeType("nk_ushort") short r, @NativeType("nk_ushort") short b, @NativeType("struct nk_nine_slice") NkNineSlice __result) {
        nnk_sub9slice_id(id, w, h, sub_region.address(), l, t, r, b, __result.address());
        return __result;
    }

    // --- [ nk_sub9slice_handle ] ---

    /** {@code struct nk_nine_slice nk_sub9slice_handle(nk_handle handle, nk_ushort w, nk_ushort h, struct nk_rect sub_region, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static void nnk_sub9slice_handle(long handle, short w, short h, long sub_region, short l, short t, short r, short b, long __result) {
        $.sub9slice_handle((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkHandle.$.ofAddress(handle), w, h, NkRect.$.ofAddress(sub_region), l, t, r, b);
    }

    /** {@code struct nk_nine_slice nk_sub9slice_handle(nk_handle handle, nk_ushort w, nk_ushort h, struct nk_rect sub_region, nk_ushort l, nk_ushort t, nk_ushort r, nk_ushort b)} */
    public static @NativeType("struct nk_nine_slice") NkNineSlice nk_sub9slice_handle(@NativeType("nk_handle") NkHandle handle, @NativeType("nk_ushort") short w, @NativeType("nk_ushort") short h, @NativeType("struct nk_rect") NkRect sub_region, @NativeType("nk_ushort") short l, @NativeType("nk_ushort") short t, @NativeType("nk_ushort") short r, @NativeType("nk_ushort") short b, @NativeType("struct nk_nine_slice") NkNineSlice __result) {
        nnk_sub9slice_handle(handle.address(), w, h, sub_region.address(), l, t, r, b, __result.address());
        return __result;
    }

    // --- [ nk_murmur_hash ] ---

    /** {@code nk_hash nk_murmur_hash(void const * key, int len, nk_hash seed)} */
    public static @NativeType("nk_hash") int nk_murmur_hash(@NativeType("void const *") ByteBuffer key, @NativeType("nk_hash") int seed) {
        return $.murmur_hash(memAddress(key), key.remaining(), seed);
    }

    // --- [ nk_triangle_from_direction ] ---

    /** {@code void nk_triangle_from_direction(struct nk_vec2 * result, struct nk_rect r, float pad_x, float pad_y, enum nk_heading direction)} */
    public static void nnk_triangle_from_direction(long result, long r, float pad_x, float pad_y, int direction) {
        $.triangle_from_direction(result, NkRect.$.ofAddress(r), pad_x, pad_y, direction);
    }

    /** {@code void nk_triangle_from_direction(struct nk_vec2 * result, struct nk_rect r, float pad_x, float pad_y, enum nk_heading direction)} */
    public static void nk_triangle_from_direction(@NativeType("struct nk_vec2 *") NkVec2 result, @NativeType("struct nk_rect") NkRect r, float pad_x, float pad_y, @NativeType("enum nk_heading") int direction) {
        nnk_triangle_from_direction(result.address(), r.address(), pad_x, pad_y, direction);
    }

    // --- [ nk_vec2 ] ---

    /** {@code struct nk_vec2 nk_vec2(float x, float y)} */
    public static void nnk_vec2(float x, float y, long __result) {
        $.vec2((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), x, y);
    }

    /** {@code struct nk_vec2 nk_vec2(float x, float y)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_vec2(float x, float y, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_vec2(x, y, __result.address());
        return __result;
    }

    // --- [ nk_vec2i ] ---

    /** {@code struct nk_vec2 nk_vec2i(int x, int y)} */
    public static void nnk_vec2i(int x, int y, long __result) {
        $.vec2i((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), x, y);
    }

    /** {@code struct nk_vec2 nk_vec2i(int x, int y)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_vec2i(int x, int y, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_vec2i(x, y, __result.address());
        return __result;
    }

    // --- [ nk_vec2v ] ---

    /** {@code struct nk_vec2 nk_vec2v(float const * xy)} */
    public static void nnk_vec2v(long xy, long __result) {
        $.vec2v((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), xy);
    }

    /** {@code struct nk_vec2 nk_vec2v(float const * xy)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_vec2v(@NativeType("float const *") FloatBuffer xy, @NativeType("struct nk_vec2") NkVec2 __result) {
        if (CHECKS) {
            check(xy, 2);
        }
        nnk_vec2v(memAddress(xy), __result.address());
        return __result;
    }

    // --- [ nk_vec2iv ] ---

    /** {@code struct nk_vec2 nk_vec2iv(int const * xy)} */
    public static void nnk_vec2iv(long xy, long __result) {
        $.vec2iv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), xy);
    }

    /** {@code struct nk_vec2 nk_vec2iv(int const * xy)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_vec2iv(@NativeType("int const *") IntBuffer xy, @NativeType("struct nk_vec2") NkVec2 __result) {
        if (CHECKS) {
            check(xy, 2);
        }
        nnk_vec2iv(memAddress(xy), __result.address());
        return __result;
    }

    // --- [ nk_get_null_rect ] ---

    /** {@code struct nk_rect nk_get_null_rect(void)} */
    public static void nnk_get_null_rect(long __result) {
        $.get_null_rect((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size));
    }

    /** {@code struct nk_rect nk_get_null_rect(void)} */
    public static @NativeType("struct nk_rect") NkRect nk_get_null_rect(@NativeType("struct nk_rect") NkRect __result) {
        nnk_get_null_rect(__result.address());
        return __result;
    }

    // --- [ nk_rect ] ---

    /** {@code struct nk_rect nk_rect(float x, float y, float w, float h)} */
    public static void nnk_rect(float x, float y, float w, float h, long __result) {
        $.rect((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), x, y, w, h);
    }

    /** {@code struct nk_rect nk_rect(float x, float y, float w, float h)} */
    public static @NativeType("struct nk_rect") NkRect nk_rect(float x, float y, float w, float h, @NativeType("struct nk_rect") NkRect __result) {
        nnk_rect(x, y, w, h, __result.address());
        return __result;
    }

    // --- [ nk_recti ] ---

    /** {@code struct nk_rect nk_recti(int x, int y, int w, int h)} */
    public static void nnk_recti(int x, int y, int w, int h, long __result) {
        $.recti((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), x, y, w, h);
    }

    /** {@code struct nk_rect nk_recti(int x, int y, int w, int h)} */
    public static @NativeType("struct nk_rect") NkRect nk_recti(int x, int y, int w, int h, @NativeType("struct nk_rect") NkRect __result) {
        nnk_recti(x, y, w, h, __result.address());
        return __result;
    }

    // --- [ nk_recta ] ---

    /** {@code struct nk_rect nk_recta(struct nk_vec2 pos, struct nk_vec2 size)} */
    public static void nnk_recta(long pos, long size, long __result) {
        $.recta((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkVec2.$.ofAddress(pos), NkVec2.$.ofAddress(size));
    }

    /** {@code struct nk_rect nk_recta(struct nk_vec2 pos, struct nk_vec2 size)} */
    public static @NativeType("struct nk_rect") NkRect nk_recta(@NativeType("struct nk_vec2") NkVec2 pos, @NativeType("struct nk_vec2") NkVec2 size, @NativeType("struct nk_rect") NkRect __result) {
        nnk_recta(pos.address(), size.address(), __result.address());
        return __result;
    }

    // --- [ nk_rectv ] ---

    /** {@code struct nk_rect nk_rectv(float const * xywh)} */
    public static void nnk_rectv(long xywh, long __result) {
        $.rectv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), xywh);
    }

    /** {@code struct nk_rect nk_rectv(float const * xywh)} */
    public static @NativeType("struct nk_rect") NkRect nk_rectv(@NativeType("float const *") FloatBuffer xywh, @NativeType("struct nk_rect") NkRect __result) {
        if (CHECKS) {
            check(xywh, 4);
        }
        nnk_rectv(memAddress(xywh), __result.address());
        return __result;
    }

    // --- [ nk_rectiv ] ---

    /** {@code struct nk_rect nk_rectiv(int const * xywh)} */
    public static void nnk_rectiv(long xywh, long __result) {
        $.rectiv((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), xywh);
    }

    /** {@code struct nk_rect nk_rectiv(int const * xywh)} */
    public static @NativeType("struct nk_rect") NkRect nk_rectiv(@NativeType("int const *") IntBuffer xywh, @NativeType("struct nk_rect") NkRect __result) {
        if (CHECKS) {
            check(xywh, 4);
        }
        nnk_rectiv(memAddress(xywh), __result.address());
        return __result;
    }

    // --- [ nk_rect_pos ] ---

    /** {@code struct nk_vec2 nk_rect_pos(struct nk_rect r)} */
    public static void nnk_rect_pos(long r, long __result) {
        $.rect_pos((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkRect.$.ofAddress(r));
    }

    /** {@code struct nk_vec2 nk_rect_pos(struct nk_rect r)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_rect_pos(@NativeType("struct nk_rect") NkRect r, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_rect_pos(r.address(), __result.address());
        return __result;
    }

    // --- [ nk_rect_size ] ---

    /** {@code struct nk_vec2 nk_rect_size(struct nk_rect r)} */
    public static void nnk_rect_size(long r, long __result) {
        $.rect_size((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkRect.$.ofAddress(r));
    }

    /** {@code struct nk_vec2 nk_rect_size(struct nk_rect r)} */
    public static @NativeType("struct nk_vec2") NkVec2 nk_rect_size(@NativeType("struct nk_rect") NkRect r, @NativeType("struct nk_vec2") NkVec2 __result) {
        nnk_rect_size(r.address(), __result.address());
        return __result;
    }

    // --- [ nk_strlen ] ---

    /** {@code int nk_strlen(char const * str)} */
    public static int nk_strlen(@NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.strlen(memAddress(str));
    }

    /** {@code int nk_strlen(char const * str)} */
    public static int nk_strlen(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.strlen(strEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_stricmp ] ---

    /** {@code int nk_stricmp(char const * s1, char const * s2)} */
    public static int nk_stricmp(@NativeType("char const *") ByteBuffer s1, @NativeType("char const *") ByteBuffer s2) {
        if (CHECKS) {
            checkNT1(s1);
            checkNT1(s2);
        }
        return $.stricmp(memAddress(s1), memAddress(s2));
    }

    /** {@code int nk_stricmp(char const * s1, char const * s2)} */
    public static int nk_stricmp(@NativeType("char const *") CharSequence s1, @NativeType("char const *") CharSequence s2) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(s1, true);
            var s1Encoded = stack.getPointerAddress();
            stack.nUTF8(s2, true);
            var s2Encoded = stack.getPointerAddress();
            return $.stricmp(s1Encoded, s2Encoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_stricmpn ] ---

    /** {@code int nk_stricmpn(char const * s1, char const * s2, int n)} */
    public static int nk_stricmpn(@NativeType("char const *") ByteBuffer s1, @NativeType("char const *") ByteBuffer s2, int n) {
        if (CHECKS) {
            checkNT1(s1);
            checkNT1(s2);
        }
        return $.stricmpn(memAddress(s1), memAddress(s2), n);
    }

    /** {@code int nk_stricmpn(char const * s1, char const * s2, int n)} */
    public static int nk_stricmpn(@NativeType("char const *") CharSequence s1, @NativeType("char const *") CharSequence s2, int n) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(s1, true);
            var s1Encoded = stack.getPointerAddress();
            stack.nUTF8(s2, true);
            var s2Encoded = stack.getPointerAddress();
            return $.stricmpn(s1Encoded, s2Encoded, n);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_strtoi ] ---

    /** {@code int nk_strtoi(char const * str, char ** endptr)} */
    public static int nk_strtoi(@NativeType("char const *") ByteBuffer str, @NativeType("char **") PointerBuffer endptr) {
        if (CHECKS) {
            checkNT1(str);
            check(endptr, 1);
        }
        return $.strtoi(memAddress(str), memAddress(endptr));
    }

    /** {@code int nk_strtoi(char const * str, char ** endptr)} */
    public static int nk_strtoi(@NativeType("char const *") CharSequence str, @NativeType("char **") PointerBuffer endptr) {
        if (CHECKS) {
            check(endptr, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.strtoi(strEncoded, memAddress(endptr));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_strtof ] ---

    /** {@code float nk_strtof(char const * str, char ** endptr)} */
    public static float nk_strtof(@NativeType("char const *") ByteBuffer str, @NativeType("char **") PointerBuffer endptr) {
        if (CHECKS) {
            checkNT1(str);
            check(endptr, 1);
        }
        return $.strtof(memAddress(str), memAddress(endptr));
    }

    /** {@code float nk_strtof(char const * str, char ** endptr)} */
    public static float nk_strtof(@NativeType("char const *") CharSequence str, @NativeType("char **") PointerBuffer endptr) {
        if (CHECKS) {
            check(endptr, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.strtof(strEncoded, memAddress(endptr));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_strfilter ] ---

    /** {@code int nk_strfilter(char const * str, char const * regexp)} */
    public static @NativeType("int") boolean nk_strfilter(@NativeType("char const *") ByteBuffer str, @NativeType("char const *") ByteBuffer regexp) {
        if (CHECKS) {
            checkNT1(str);
            checkNT1(regexp);
        }
        return $.strfilter(memAddress(str), memAddress(regexp));
    }

    /** {@code int nk_strfilter(char const * str, char const * regexp)} */
    public static @NativeType("int") boolean nk_strfilter(@NativeType("char const *") CharSequence str, @NativeType("char const *") CharSequence regexp) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            stack.nUTF8(regexp, true);
            var regexpEncoded = stack.getPointerAddress();
            return $.strfilter(strEncoded, regexpEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_strmatch_fuzzy_string ] ---

    /** {@code int nk_strmatch_fuzzy_string(char const * str, char const * pattern, int * out_score)} */
    public static @NativeType("int") boolean nk_strmatch_fuzzy_string(@NativeType("char const *") ByteBuffer str, @NativeType("char const *") ByteBuffer pattern, @NativeType("int *") IntBuffer out_score) {
        if (CHECKS) {
            checkNT1(str);
            checkNT1(pattern);
            check(out_score, 1);
        }
        return $.strmatch_fuzzy_string(memAddress(str), memAddress(pattern), memAddress(out_score));
    }

    /** {@code int nk_strmatch_fuzzy_string(char const * str, char const * pattern, int * out_score)} */
    public static @NativeType("int") boolean nk_strmatch_fuzzy_string(@NativeType("char const *") CharSequence str, @NativeType("char const *") CharSequence pattern, @NativeType("int *") IntBuffer out_score) {
        if (CHECKS) {
            check(out_score, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            stack.nUTF8(pattern, true);
            var patternEncoded = stack.getPointerAddress();
            return $.strmatch_fuzzy_string(strEncoded, patternEncoded, memAddress(out_score));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_strmatch_fuzzy_text ] ---

    /** {@code int nk_strmatch_fuzzy_text(char const * txt, int txt_len, char const * pattern, int * out_score)} */
    public static int nk_strmatch_fuzzy_text(@NativeType("char const *") ByteBuffer txt, @NativeType("char const *") ByteBuffer pattern, @NativeType("int *") IntBuffer out_score) {
        if (CHECKS) {
            checkNT1(pattern);
            check(out_score, 1);
        }
        return $.strmatch_fuzzy_text(memAddress(txt), txt.remaining(), memAddress(pattern), memAddress(out_score));
    }

    /** {@code int nk_strmatch_fuzzy_text(char const * txt, int txt_len, char const * pattern, int * out_score)} */
    public static int nk_strmatch_fuzzy_text(@NativeType("char const *") CharSequence txt, @NativeType("char const *") CharSequence pattern, @NativeType("int *") IntBuffer out_score) {
        if (CHECKS) {
            check(out_score, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var txtEncodedLength = stack.nUTF8(txt, false);
            var txtEncoded = stack.getPointerAddress();
            stack.nUTF8(pattern, true);
            var patternEncoded = stack.getPointerAddress();
            return $.strmatch_fuzzy_text(txtEncoded, txtEncodedLength, patternEncoded, memAddress(out_score));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_utf_decode ] ---

    /** {@code int nk_utf_decode(char const * c, nk_rune * u, int clen)} */
    public static int nk_utf_decode(@NativeType("char const *") ByteBuffer c, @NativeType("nk_rune *") IntBuffer u) {
        if (CHECKS) {
            check(u, 1);
        }
        return $.utf_decode(memAddress(c), memAddress(u), c.remaining());
    }

    // --- [ nk_utf_encode ] ---

    /** {@code int nk_utf_encode(nk_rune u, char * c, int clen)} */
    public static int nk_utf_encode(@NativeType("nk_rune") int u, @NativeType("char *") ByteBuffer c) {
        return $.utf_encode(u, memAddress(c), c.remaining());
    }

    // --- [ nk_utf_len ] ---

    /** {@code int nk_utf_len(char const * str, int byte_len)} */
    public static int nk_utf_len(@NativeType("char const *") ByteBuffer str) {
        return $.utf_len(memAddress(str), str.remaining());
    }

    // --- [ nk_utf_at ] ---

    /** {@code char const * nk_utf_at(char const * buffer, int length, int index, nk_rune * unicode, int * len)} */
    public static @Nullable @NativeType("char const *") ByteBuffer nk_utf_at(@NativeType("char const *") ByteBuffer buffer, int index, @NativeType("nk_rune *") IntBuffer unicode) {
        if (CHECKS) {
            check(unicode, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var len = stack.callocInt(1);
            var __result = $.utf_at(memAddress(buffer), buffer.remaining(), index, memAddress(unicode), memAddress(len));
            return memByteBufferSafe(__result, len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_buffer_init ] ---

    /** {@code void nk_buffer_init(struct nk_buffer * buffer, struct nk_allocator const * allocator, nk_size size)} */
    public static void nk_buffer_init(@NativeType("struct nk_buffer *") NkBuffer buffer, @NativeType("struct nk_allocator const *") NkAllocator allocator, @NativeType("nk_size") long size) {
        $.buffer_init(buffer.address(), allocator.address(), size);
    }

    // --- [ nk_buffer_init_fixed ] ---

    /** {@code void nk_buffer_init_fixed(struct nk_buffer * buffer, void * memory, nk_size size)} */
    public static void nk_buffer_init_fixed(@NativeType("struct nk_buffer *") NkBuffer buffer, @NativeType("void *") ByteBuffer memory) {
        $.buffer_init_fixed(buffer.address(), memAddress(memory), (long)memory.remaining());
    }

    // --- [ nk_buffer_info ] ---

    /** {@code void nk_buffer_info(struct nk_memory_status * status, struct nk_buffer const * buffer)} */
    public static void nk_buffer_info(@NativeType("struct nk_memory_status *") NkMemoryStatus status, @NativeType("struct nk_buffer const *") NkBuffer buffer) {
        $.buffer_info(status.address(), buffer.address());
    }

    // --- [ nk_buffer_push ] ---

    /** {@code void nk_buffer_push(struct nk_buffer * buffer, enum nk_buffer_allocation_type type, void const * memory, nk_size size, nk_size align)} */
    public static void nk_buffer_push(@NativeType("struct nk_buffer *") NkBuffer buffer, @NativeType("enum nk_buffer_allocation_type") int type, @NativeType("void const *") ByteBuffer memory, @NativeType("nk_size") long align) {
        $.buffer_push(buffer.address(), type, memAddress(memory), (long)memory.remaining(), align);
    }

    // --- [ nk_buffer_mark ] ---

    /** {@code void nk_buffer_mark(struct nk_buffer * buffer, enum nk_buffer_allocation_type type)} */
    public static void nk_buffer_mark(@NativeType("struct nk_buffer *") NkBuffer buffer, @NativeType("enum nk_buffer_allocation_type") int type) {
        $.buffer_mark(buffer.address(), type);
    }

    // --- [ nk_buffer_reset ] ---

    /** {@code void nk_buffer_reset(struct nk_buffer * buffer, enum nk_buffer_allocation_type type)} */
    public static void nk_buffer_reset(@NativeType("struct nk_buffer *") NkBuffer buffer, @NativeType("enum nk_buffer_allocation_type") int type) {
        $.buffer_reset(buffer.address(), type);
    }

    // --- [ nk_buffer_clear ] ---

    /** {@code void nk_buffer_clear(struct nk_buffer * buffer)} */
    public static void nk_buffer_clear(@NativeType("struct nk_buffer *") NkBuffer buffer) {
        $.buffer_clear(buffer.address());
    }

    // --- [ nk_buffer_free ] ---

    /** {@code void nk_buffer_free(struct nk_buffer * buffer)} */
    public static void nk_buffer_free(@NativeType("struct nk_buffer *") NkBuffer buffer) {
        $.buffer_free(buffer.address());
    }

    // --- [ nk_buffer_memory ] ---

    /** {@code void * nk_buffer_memory(struct nk_buffer * buffer)} */
    public static @NativeType("void *") long nk_buffer_memory(@NativeType("struct nk_buffer *") NkBuffer buffer) {
        return $.buffer_memory(buffer.address());
    }

    // --- [ nk_buffer_memory_const ] ---

    /** {@code void const * nk_buffer_memory_const(struct nk_buffer const * buffer)} */
    public static @NativeType("void const *") long nk_buffer_memory_const(@NativeType("struct nk_buffer const *") NkBuffer buffer) {
        return $.buffer_memory_const(buffer.address());
    }

    // --- [ nk_buffer_total ] ---

    /** {@code nk_size nk_buffer_total(struct nk_buffer const * buffer)} */
    public static @NativeType("nk_size") long nk_buffer_total(@NativeType("struct nk_buffer const *") NkBuffer buffer) {
        return $.buffer_total(buffer.address());
    }

    // --- [ nk_str_init ] ---

    /** {@code void nk_str_init(struct nk_str * str, struct nk_allocator const * allocator, nk_size size)} */
    public static void nk_str_init(@NativeType("struct nk_str *") NkStr str, @NativeType("struct nk_allocator const *") NkAllocator allocator, @NativeType("nk_size") long size) {
        $.str_init(str.address(), allocator.address(), size);
    }

    // --- [ nk_str_init_fixed ] ---

    /** {@code void nk_str_init_fixed(struct nk_str * str, void * memory, nk_size size)} */
    public static void nk_str_init_fixed(@NativeType("struct nk_str *") NkStr str, @NativeType("void *") ByteBuffer memory) {
        $.str_init_fixed(str.address(), memAddress(memory), (long)memory.remaining());
    }

    // --- [ nk_str_clear ] ---

    /** {@code void nk_str_clear(struct nk_str * str)} */
    public static void nk_str_clear(@NativeType("struct nk_str *") NkStr str) {
        $.str_clear(str.address());
    }

    // --- [ nk_str_free ] ---

    /** {@code void nk_str_free(struct nk_str * str)} */
    public static void nk_str_free(@NativeType("struct nk_str *") NkStr str) {
        $.str_free(str.address());
    }

    // --- [ nk_str_append_text_char ] ---

    /** {@code int nk_str_append_text_char(struct nk_str * s, char const * str, int len)} */
    public static int nk_str_append_text_char(@NativeType("struct nk_str *") NkStr s, @NativeType("char const *") ByteBuffer str) {
        return $.str_append_text_char(s.address(), memAddress(str), str.remaining());
    }

    // --- [ nk_str_append_str_char ] ---

    /** {@code int nk_str_append_str_char(struct nk_str * s, char const * str)} */
    public static int nk_str_append_str_char(@NativeType("struct nk_str *") NkStr s, @NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.str_append_str_char(s.address(), memAddress(str));
    }

    // --- [ nk_str_append_text_utf8 ] ---

    /** {@code int nk_str_append_text_utf8(struct nk_str * s, char const * str, int len)} */
    public static int nk_str_append_text_utf8(@NativeType("struct nk_str *") NkStr s, @NativeType("char const *") ByteBuffer str) {
        return $.str_append_text_utf8(s.address(), memAddress(str), str.remaining());
    }

    // --- [ nk_str_append_str_utf8 ] ---

    /** {@code int nk_str_append_str_utf8(struct nk_str * s, char const * str)} */
    public static int nk_str_append_str_utf8(@NativeType("struct nk_str *") NkStr s, @NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.str_append_str_utf8(s.address(), memAddress(str));
    }

    // --- [ nk_str_append_text_runes ] ---

    /** {@code int nk_str_append_text_runes(struct nk_str * s, nk_rune const * runes, int len)} */
    public static int nk_str_append_text_runes(@NativeType("struct nk_str *") NkStr s, @NativeType("nk_rune const *") IntBuffer runes) {
        return $.str_append_text_runes(s.address(), memAddress(runes), runes.remaining());
    }

    // --- [ nk_str_append_str_runes ] ---

    /** {@code int nk_str_append_str_runes(struct nk_str * s, nk_rune const * runes)} */
    public static int nk_str_append_str_runes(@NativeType("struct nk_str *") NkStr s, @NativeType("nk_rune const *") IntBuffer runes) {
        if (CHECKS) {
            checkNT(runes);
        }
        return $.str_append_str_runes(s.address(), memAddress(runes));
    }

    // --- [ nk_str_insert_at_char ] ---

    /** {@code int nk_str_insert_at_char(struct nk_str * s, int pos, char const * str, int len)} */
    public static int nk_str_insert_at_char(@NativeType("struct nk_str *") NkStr s, int pos, @NativeType("char const *") ByteBuffer str) {
        return $.str_insert_at_char(s.address(), pos, memAddress(str), str.remaining());
    }

    // --- [ nk_str_insert_at_rune ] ---

    /** {@code int nk_str_insert_at_rune(struct nk_str * s, int pos, char const * str, int len)} */
    public static int nk_str_insert_at_rune(@NativeType("struct nk_str *") NkStr s, int pos, @NativeType("char const *") ByteBuffer str) {
        return $.str_insert_at_rune(s.address(), pos, memAddress(str), str.remaining());
    }

    // --- [ nk_str_insert_text_char ] ---

    /** {@code int nk_str_insert_text_char(struct nk_str * s, int pos, char const * str, int len)} */
    public static int nk_str_insert_text_char(@NativeType("struct nk_str *") NkStr s, int pos, @NativeType("char const *") ByteBuffer str) {
        return $.str_insert_text_char(s.address(), pos, memAddress(str), str.remaining());
    }

    // --- [ nk_str_insert_str_char ] ---

    /** {@code int nk_str_insert_str_char(struct nk_str * s, int pos, char const * str)} */
    public static int nk_str_insert_str_char(@NativeType("struct nk_str *") NkStr s, int pos, @NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.str_insert_str_char(s.address(), pos, memAddress(str));
    }

    // --- [ nk_str_insert_text_utf8 ] ---

    /** {@code int nk_str_insert_text_utf8(struct nk_str * s, int pos, char const * str, int len)} */
    public static int nk_str_insert_text_utf8(@NativeType("struct nk_str *") NkStr s, int pos, @NativeType("char const *") ByteBuffer str) {
        return $.str_insert_text_utf8(s.address(), pos, memAddress(str), str.remaining());
    }

    // --- [ nk_str_insert_str_utf8 ] ---

    /** {@code int nk_str_insert_str_utf8(struct nk_str * s, int pos, char const * str)} */
    public static int nk_str_insert_str_utf8(@NativeType("struct nk_str *") NkStr s, int pos, @NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.str_insert_str_utf8(s.address(), pos, memAddress(str));
    }

    // --- [ nk_str_insert_text_runes ] ---

    /** {@code int nk_str_insert_text_runes(struct nk_str * s, int pos, nk_rune const * runes, int len)} */
    public static int nk_str_insert_text_runes(@NativeType("struct nk_str *") NkStr s, int pos, @NativeType("nk_rune const *") IntBuffer runes) {
        return $.str_insert_text_runes(s.address(), pos, memAddress(runes), runes.remaining());
    }

    // --- [ nk_str_insert_str_runes ] ---

    /** {@code int nk_str_insert_str_runes(struct nk_str * s, int pos, nk_rune const * runes)} */
    public static int nk_str_insert_str_runes(@NativeType("struct nk_str *") NkStr s, int pos, @NativeType("nk_rune const *") IntBuffer runes) {
        if (CHECKS) {
            checkNT(runes);
        }
        return $.str_insert_str_runes(s.address(), pos, memAddress(runes));
    }

    // --- [ nk_str_remove_chars ] ---

    /** {@code void nk_str_remove_chars(struct nk_str * s, int len)} */
    public static void nk_str_remove_chars(@NativeType("struct nk_str *") NkStr s, int len) {
        $.str_remove_chars(s.address(), len);
    }

    // --- [ nk_str_remove_runes ] ---

    /** {@code void nk_str_remove_runes(struct nk_str * str, int len)} */
    public static void nk_str_remove_runes(@NativeType("struct nk_str *") NkStr str, int len) {
        $.str_remove_runes(str.address(), len);
    }

    // --- [ nk_str_delete_chars ] ---

    /** {@code void nk_str_delete_chars(struct nk_str * s, int pos, int len)} */
    public static void nk_str_delete_chars(@NativeType("struct nk_str *") NkStr s, int pos, int len) {
        $.str_delete_chars(s.address(), pos, len);
    }

    // --- [ nk_str_delete_runes ] ---

    /** {@code void nk_str_delete_runes(struct nk_str * s, int pos, int len)} */
    public static void nk_str_delete_runes(@NativeType("struct nk_str *") NkStr s, int pos, int len) {
        $.str_delete_runes(s.address(), pos, len);
    }

    // --- [ nk_str_at_char ] ---

    /** {@code char * nk_str_at_char(struct nk_str * s, int pos)} */
    public static @Nullable @NativeType("char *") String nk_str_at_char(@NativeType("struct nk_str *") NkStr s, int pos) {
        var __result = $.str_at_char(s.address(), pos);
        return memUTF8Safe(__result);
    }

    // --- [ nk_str_at_rune ] ---

    /** {@code char * nk_str_at_rune(struct nk_str * s, int pos, nk_rune * unicode, int * len)} */
    public static @Nullable @NativeType("char *") ByteBuffer nk_str_at_rune(@NativeType("struct nk_str *") NkStr s, int pos, @NativeType("nk_rune *") IntBuffer unicode) {
        if (CHECKS) {
            check(unicode, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var len = stack.callocInt(1);
        try {
            var __result = $.str_at_rune(s.address(), pos, memAddress(unicode), memAddress(len));
            return memByteBufferSafe(__result, len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_str_rune_at ] ---

    /** {@code nk_rune nk_str_rune_at(struct nk_str const * s, int pos)} */
    public static @NativeType("nk_rune") int nk_str_rune_at(@NativeType("struct nk_str const *") NkStr s, int pos) {
        return $.str_rune_at(s.address(), pos);
    }

    // --- [ nk_str_at_char_const ] ---

    /** {@code char const * nk_str_at_char_const(struct nk_str const * s, int pos)} */
    public static @Nullable @NativeType("char const *") String nk_str_at_char_const(@NativeType("struct nk_str const *") NkStr s, int pos) {
        var __result = $.str_at_char_const(s.address(), pos);
        return memUTF8Safe(__result);
    }

    // --- [ nk_str_at_const ] ---

    /** {@code char const * nk_str_at_const(struct nk_str const * s, int pos, nk_rune * unicode, int * len)} */
    public static @Nullable @NativeType("char const *") ByteBuffer nk_str_at_const(@NativeType("struct nk_str const *") NkStr s, int pos, @NativeType("nk_rune *") IntBuffer unicode) {
        if (CHECKS) {
            check(unicode, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var len = stack.callocInt(1);
        try {
            var __result = $.str_at_const(s.address(), pos, memAddress(unicode), memAddress(len));
            return memByteBufferSafe(__result, len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_str_get ] ---

    /** {@code char * nk_str_get(struct nk_str * s)} */
    public static @Nullable @NativeType("char *") String nk_str_get(@NativeType("struct nk_str *") NkStr s) {
        var __result = $.str_get(s.address());
        return memUTF8Safe(__result);
    }

    // --- [ nk_str_get_const ] ---

    /** {@code char const * nk_str_get_const(struct nk_str const * s)} */
    public static @Nullable @NativeType("char const *") String nk_str_get_const(@NativeType("struct nk_str const *") NkStr s) {
        var __result = $.str_get_const(s.address());
        return memUTF8Safe(__result);
    }

    // --- [ nk_str_len ] ---

    /** {@code int nk_str_len(struct nk_str const * s)} */
    public static int nk_str_len(@NativeType("struct nk_str const *") NkStr s) {
        return $.str_len(s.address());
    }

    // --- [ nk_str_len_char ] ---

    /** {@code int nk_str_len_char(struct nk_str const * s)} */
    public static int nk_str_len_char(@NativeType("struct nk_str const *") NkStr s) {
        return $.str_len_char(s.address());
    }

    // --- [ nk_filter_default ] ---

    /** {@code nk_bool nk_filter_default(struct nk_text_edit const * edit, nk_rune unicode)} */
    public static @NativeType("nk_bool") boolean nk_filter_default(@NativeType("struct nk_text_edit const *") NkTextEdit edit, @NativeType("nk_rune") int unicode) {
        return $.filter_default(edit.address(), unicode);
    }

    // --- [ nk_filter_ascii ] ---

    /** {@code nk_bool nk_filter_ascii(struct nk_text_edit const * edit, nk_rune unicode)} */
    public static @NativeType("nk_bool") boolean nk_filter_ascii(@NativeType("struct nk_text_edit const *") NkTextEdit edit, @NativeType("nk_rune") int unicode) {
        return $.filter_ascii(edit.address(), unicode);
    }

    // --- [ nk_filter_float ] ---

    /** {@code nk_bool nk_filter_float(struct nk_text_edit const * edit, nk_rune unicode)} */
    public static @NativeType("nk_bool") boolean nk_filter_float(@NativeType("struct nk_text_edit const *") NkTextEdit edit, @NativeType("nk_rune") int unicode) {
        return $.filter_float(edit.address(), unicode);
    }

    // --- [ nk_filter_decimal ] ---

    /** {@code nk_bool nk_filter_decimal(struct nk_text_edit const * edit, nk_rune unicode)} */
    public static @NativeType("nk_bool") boolean nk_filter_decimal(@NativeType("struct nk_text_edit const *") NkTextEdit edit, @NativeType("nk_rune") int unicode) {
        return $.filter_decimal(edit.address(), unicode);
    }

    // --- [ nk_filter_hex ] ---

    /** {@code nk_bool nk_filter_hex(struct nk_text_edit const * edit, nk_rune unicode)} */
    public static @NativeType("nk_bool") boolean nk_filter_hex(@NativeType("struct nk_text_edit const *") NkTextEdit edit, @NativeType("nk_rune") int unicode) {
        return $.filter_hex(edit.address(), unicode);
    }

    // --- [ nk_filter_oct ] ---

    /** {@code nk_bool nk_filter_oct(struct nk_text_edit const * edit, nk_rune unicode)} */
    public static @NativeType("nk_bool") boolean nk_filter_oct(@NativeType("struct nk_text_edit const *") NkTextEdit edit, @NativeType("nk_rune") int unicode) {
        return $.filter_oct(edit.address(), unicode);
    }

    // --- [ nk_filter_binary ] ---

    /** {@code nk_bool nk_filter_binary(struct nk_text_edit const * edit, nk_rune unicode)} */
    public static @NativeType("nk_bool") boolean nk_filter_binary(@NativeType("struct nk_text_edit const *") NkTextEdit edit, @NativeType("nk_rune") int unicode) {
        return $.filter_binary(edit.address(), unicode);
    }

    // --- [ nk_textedit_init ] ---

    /** {@code void nk_textedit_init(struct nk_text_edit * box, struct nk_allocator const * allocator, nk_size size)} */
    public static void nk_textedit_init(@NativeType("struct nk_text_edit *") NkTextEdit box, @NativeType("struct nk_allocator const *") NkAllocator allocator, @NativeType("nk_size") long size) {
        $.textedit_init(box.address(), allocator.address(), size);
    }

    // --- [ nk_textedit_init_fixed ] ---

    /** {@code void nk_textedit_init_fixed(struct nk_text_edit * box, void * memory, nk_size size)} */
    public static void nk_textedit_init_fixed(@NativeType("struct nk_text_edit *") NkTextEdit box, @NativeType("void *") ByteBuffer memory) {
        $.textedit_init_fixed(box.address(), memAddress(memory), (long)memory.remaining());
    }

    // --- [ nk_textedit_free ] ---

    /** {@code void nk_textedit_free(struct nk_text_edit * box)} */
    public static void nk_textedit_free(@NativeType("struct nk_text_edit *") NkTextEdit box) {
        $.textedit_free(box.address());
    }

    // --- [ nk_textedit_text ] ---

    /** {@code void nk_textedit_text(struct nk_text_edit * box, char const * text, int total_len)} */
    public static void nk_textedit_text(@NativeType("struct nk_text_edit *") NkTextEdit box, @NativeType("char const *") ByteBuffer text) {
        $.textedit_text(box.address(), memAddress(text), text.remaining());
    }

    /** {@code void nk_textedit_text(struct nk_text_edit * box, char const * text, int total_len)} */
    public static void nk_textedit_text(@NativeType("struct nk_text_edit *") NkTextEdit box, @NativeType("char const *") CharSequence text) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            $.textedit_text(box.address(), textEncoded, textEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_textedit_delete ] ---

    /** {@code void nk_textedit_delete(struct nk_text_edit * box, int where, int len)} */
    public static void nk_textedit_delete(@NativeType("struct nk_text_edit *") NkTextEdit box, int where, int len) {
        $.textedit_delete(box.address(), where, len);
    }

    // --- [ nk_textedit_delete_selection ] ---

    /** {@code void nk_textedit_delete_selection(struct nk_text_edit * box)} */
    public static void nk_textedit_delete_selection(@NativeType("struct nk_text_edit *") NkTextEdit box) {
        $.textedit_delete_selection(box.address());
    }

    // --- [ nk_textedit_select_all ] ---

    /** {@code void nk_textedit_select_all(struct nk_text_edit * box)} */
    public static void nk_textedit_select_all(@NativeType("struct nk_text_edit *") NkTextEdit box) {
        $.textedit_select_all(box.address());
    }

    // --- [ nk_textedit_cut ] ---

    /** {@code nk_bool nk_textedit_cut(struct nk_text_edit * box)} */
    public static @NativeType("nk_bool") boolean nk_textedit_cut(@NativeType("struct nk_text_edit *") NkTextEdit box) {
        return $.textedit_cut(box.address());
    }

    // --- [ nk_textedit_paste ] ---

    /** {@code nk_bool nk_textedit_paste(struct nk_text_edit * box, char const * ctext, int len)} */
    public static @NativeType("nk_bool") boolean nk_textedit_paste(@NativeType("struct nk_text_edit *") NkTextEdit box, @NativeType("char const *") ByteBuffer ctext) {
        return $.textedit_paste(box.address(), memAddress(ctext), ctext.remaining());
    }

    /** {@code nk_bool nk_textedit_paste(struct nk_text_edit * box, char const * ctext, int len)} */
    public static @NativeType("nk_bool") boolean nk_textedit_paste(@NativeType("struct nk_text_edit *") NkTextEdit box, @NativeType("char const *") CharSequence ctext) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var ctextEncodedLength = stack.nUTF8(ctext, false);
            var ctextEncoded = stack.getPointerAddress();
            return $.textedit_paste(box.address(), ctextEncoded, ctextEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_textedit_undo ] ---

    /** {@code void nk_textedit_undo(struct nk_text_edit * box)} */
    public static void nk_textedit_undo(@NativeType("struct nk_text_edit *") NkTextEdit box) {
        $.textedit_undo(box.address());
    }

    // --- [ nk_textedit_redo ] ---

    /** {@code void nk_textedit_redo(struct nk_text_edit * box)} */
    public static void nk_textedit_redo(@NativeType("struct nk_text_edit *") NkTextEdit box) {
        $.textedit_redo(box.address());
    }

    // --- [ nk_stroke_line ] ---

    /** {@code void nk_stroke_line(struct nk_command_buffer * b, float x0, float y0, float x1, float y1, float line_thickness, struct nk_color color)} */
    public static void nnk_stroke_line(long b, float x0, float y0, float x1, float y1, float line_thickness, long color) {
        $.stroke_line(b, x0, y0, x1, y1, line_thickness, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_stroke_line(struct nk_command_buffer * b, float x0, float y0, float x1, float y1, float line_thickness, struct nk_color color)} */
    public static void nk_stroke_line(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, float x0, float y0, float x1, float y1, float line_thickness, @NativeType("struct nk_color") NkColor color) {
        nnk_stroke_line(b.address(), x0, y0, x1, y1, line_thickness, color.address());
    }

    // --- [ nk_stroke_curve ] ---

    /** {@code void nk_stroke_curve(struct nk_command_buffer * b, float ax, float ay, float ctrl0x, float ctrl0y, float ctrl1x, float ctrl1y, float bx, float by, float line_thickness, struct nk_color color)} */
    public static void nnk_stroke_curve(long b, float ax, float ay, float ctrl0x, float ctrl0y, float ctrl1x, float ctrl1y, float bx, float by, float line_thickness, long color) {
        $.stroke_curve(b, ax, ay, ctrl0x, ctrl0y, ctrl1x, ctrl1y, bx, by, line_thickness, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_stroke_curve(struct nk_command_buffer * b, float ax, float ay, float ctrl0x, float ctrl0y, float ctrl1x, float ctrl1y, float bx, float by, float line_thickness, struct nk_color color)} */
    public static void nk_stroke_curve(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, float ax, float ay, float ctrl0x, float ctrl0y, float ctrl1x, float ctrl1y, float bx, float by, float line_thickness, @NativeType("struct nk_color") NkColor color) {
        nnk_stroke_curve(b.address(), ax, ay, ctrl0x, ctrl0y, ctrl1x, ctrl1y, bx, by, line_thickness, color.address());
    }

    // --- [ nk_stroke_rect ] ---

    /** {@code void nk_stroke_rect(struct nk_command_buffer * b, struct nk_rect rect, float rounding, float line_thickness, struct nk_color color)} */
    public static void nnk_stroke_rect(long b, long rect, float rounding, float line_thickness, long color) {
        $.stroke_rect(b, NkRect.$.ofAddress(rect), rounding, line_thickness, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_stroke_rect(struct nk_command_buffer * b, struct nk_rect rect, float rounding, float line_thickness, struct nk_color color)} */
    public static void nk_stroke_rect(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, float rounding, float line_thickness, @NativeType("struct nk_color") NkColor color) {
        nnk_stroke_rect(b.address(), rect.address(), rounding, line_thickness, color.address());
    }

    // --- [ nk_stroke_circle ] ---

    /** {@code void nk_stroke_circle(struct nk_command_buffer * b, struct nk_rect rect, float line_thickness, struct nk_color color)} */
    public static void nnk_stroke_circle(long b, long rect, float line_thickness, long color) {
        $.stroke_circle(b, NkRect.$.ofAddress(rect), line_thickness, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_stroke_circle(struct nk_command_buffer * b, struct nk_rect rect, float line_thickness, struct nk_color color)} */
    public static void nk_stroke_circle(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, float line_thickness, @NativeType("struct nk_color") NkColor color) {
        nnk_stroke_circle(b.address(), rect.address(), line_thickness, color.address());
    }

    // --- [ nk_stroke_arc ] ---

    /** {@code void nk_stroke_arc(struct nk_command_buffer * b, float cx, float cy, float radius, float a_min, float a_max, float line_thickness, struct nk_color color)} */
    public static void nnk_stroke_arc(long b, float cx, float cy, float radius, float a_min, float a_max, float line_thickness, long color) {
        $.stroke_arc(b, cx, cy, radius, a_min, a_max, line_thickness, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_stroke_arc(struct nk_command_buffer * b, float cx, float cy, float radius, float a_min, float a_max, float line_thickness, struct nk_color color)} */
    public static void nk_stroke_arc(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, float cx, float cy, float radius, float a_min, float a_max, float line_thickness, @NativeType("struct nk_color") NkColor color) {
        nnk_stroke_arc(b.address(), cx, cy, radius, a_min, a_max, line_thickness, color.address());
    }

    // --- [ nk_stroke_triangle ] ---

    /** {@code void nk_stroke_triangle(struct nk_command_buffer * b, float x0, float y0, float x1, float y1, float x2, float y2, float line_thichness, struct nk_color color)} */
    public static void nnk_stroke_triangle(long b, float x0, float y0, float x1, float y1, float x2, float y2, float line_thichness, long color) {
        $.stroke_triangle(b, x0, y0, x1, y1, x2, y2, line_thichness, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_stroke_triangle(struct nk_command_buffer * b, float x0, float y0, float x1, float y1, float x2, float y2, float line_thichness, struct nk_color color)} */
    public static void nk_stroke_triangle(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, float x0, float y0, float x1, float y1, float x2, float y2, float line_thichness, @NativeType("struct nk_color") NkColor color) {
        nnk_stroke_triangle(b.address(), x0, y0, x1, y1, x2, y2, line_thichness, color.address());
    }

    // --- [ nk_stroke_polyline ] ---

    /** {@code void nk_stroke_polyline(struct nk_command_buffer * b, float const * points, int point_count, float line_thickness, struct nk_color col)} */
    public static void nnk_stroke_polyline(long b, long points, int point_count, float line_thickness, long col) {
        $.stroke_polyline(b, points, point_count, line_thickness, NkColor.$.ofAddress(col));
    }

    /** {@code void nk_stroke_polyline(struct nk_command_buffer * b, float const * points, int point_count, float line_thickness, struct nk_color col)} */
    public static void nk_stroke_polyline(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("float const *") FloatBuffer points, float line_thickness, @NativeType("struct nk_color") NkColor col) {
        nnk_stroke_polyline(b.address(), memAddress(points), points.remaining() >> 1, line_thickness, col.address());
    }

    // --- [ nk_stroke_polygon ] ---

    /** {@code void nk_stroke_polygon(struct nk_command_buffer * b, float const * points, int point_count, float line_thickness, struct nk_color color)} */
    public static void nnk_stroke_polygon(long b, long points, int point_count, float line_thickness, long color) {
        $.stroke_polygon(b, points, point_count, line_thickness, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_stroke_polygon(struct nk_command_buffer * b, float const * points, int point_count, float line_thickness, struct nk_color color)} */
    public static void nk_stroke_polygon(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("float const *") FloatBuffer points, float line_thickness, @NativeType("struct nk_color") NkColor color) {
        nnk_stroke_polygon(b.address(), memAddress(points), points.remaining() >> 1, line_thickness, color.address());
    }

    // --- [ nk_fill_rect ] ---

    /** {@code void nk_fill_rect(struct nk_command_buffer * b, struct nk_rect rect, float rounding, struct nk_color color)} */
    public static void nnk_fill_rect(long b, long rect, float rounding, long color) {
        $.fill_rect(b, NkRect.$.ofAddress(rect), rounding, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_fill_rect(struct nk_command_buffer * b, struct nk_rect rect, float rounding, struct nk_color color)} */
    public static void nk_fill_rect(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, float rounding, @NativeType("struct nk_color") NkColor color) {
        nnk_fill_rect(b.address(), rect.address(), rounding, color.address());
    }

    // --- [ nk_fill_rect_multi_color ] ---

    /** {@code void nk_fill_rect_multi_color(struct nk_command_buffer * b, struct nk_rect rect, struct nk_color left, struct nk_color top, struct nk_color right, struct nk_color bottom)} */
    public static void nnk_fill_rect_multi_color(long b, long rect, long left, long top, long right, long bottom) {
        $.fill_rect_multi_color(b, NkRect.$.ofAddress(rect), NkColor.$.ofAddress(left), NkColor.$.ofAddress(top), NkColor.$.ofAddress(right), NkColor.$.ofAddress(bottom));
    }

    /** {@code void nk_fill_rect_multi_color(struct nk_command_buffer * b, struct nk_rect rect, struct nk_color left, struct nk_color top, struct nk_color right, struct nk_color bottom)} */
    public static void nk_fill_rect_multi_color(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, @NativeType("struct nk_color") NkColor left, @NativeType("struct nk_color") NkColor top, @NativeType("struct nk_color") NkColor right, @NativeType("struct nk_color") NkColor bottom) {
        nnk_fill_rect_multi_color(b.address(), rect.address(), left.address(), top.address(), right.address(), bottom.address());
    }

    // --- [ nk_fill_circle ] ---

    /** {@code void nk_fill_circle(struct nk_command_buffer * b, struct nk_rect rect, struct nk_color color)} */
    public static void nnk_fill_circle(long b, long rect, long color) {
        $.fill_circle(b, NkRect.$.ofAddress(rect), NkColor.$.ofAddress(color));
    }

    /** {@code void nk_fill_circle(struct nk_command_buffer * b, struct nk_rect rect, struct nk_color color)} */
    public static void nk_fill_circle(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, @NativeType("struct nk_color") NkColor color) {
        nnk_fill_circle(b.address(), rect.address(), color.address());
    }

    // --- [ nk_fill_arc ] ---

    /** {@code void nk_fill_arc(struct nk_command_buffer * b, float cx, float cy, float radius, float a_min, float a_max, struct nk_color color)} */
    public static void nnk_fill_arc(long b, float cx, float cy, float radius, float a_min, float a_max, long color) {
        $.fill_arc(b, cx, cy, radius, a_min, a_max, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_fill_arc(struct nk_command_buffer * b, float cx, float cy, float radius, float a_min, float a_max, struct nk_color color)} */
    public static void nk_fill_arc(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, float cx, float cy, float radius, float a_min, float a_max, @NativeType("struct nk_color") NkColor color) {
        nnk_fill_arc(b.address(), cx, cy, radius, a_min, a_max, color.address());
    }

    // --- [ nk_fill_triangle ] ---

    /** {@code void nk_fill_triangle(struct nk_command_buffer * b, float x0, float y0, float x1, float y1, float x2, float y2, struct nk_color color)} */
    public static void nnk_fill_triangle(long b, float x0, float y0, float x1, float y1, float x2, float y2, long color) {
        $.fill_triangle(b, x0, y0, x1, y1, x2, y2, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_fill_triangle(struct nk_command_buffer * b, float x0, float y0, float x1, float y1, float x2, float y2, struct nk_color color)} */
    public static void nk_fill_triangle(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, float x0, float y0, float x1, float y1, float x2, float y2, @NativeType("struct nk_color") NkColor color) {
        nnk_fill_triangle(b.address(), x0, y0, x1, y1, x2, y2, color.address());
    }

    // --- [ nk_fill_polygon ] ---

    /** {@code void nk_fill_polygon(struct nk_command_buffer * b, float const * points, int point_count, struct nk_color color)} */
    public static void nnk_fill_polygon(long b, long points, int point_count, long color) {
        $.fill_polygon(b, points, point_count, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_fill_polygon(struct nk_command_buffer * b, float const * points, int point_count, struct nk_color color)} */
    public static void nk_fill_polygon(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("float const *") FloatBuffer points, @NativeType("struct nk_color") NkColor color) {
        nnk_fill_polygon(b.address(), memAddress(points), points.remaining() >> 1, color.address());
    }

    // --- [ nk_draw_image ] ---

    /** {@code void nk_draw_image(struct nk_command_buffer * b, struct nk_rect rect, struct nk_image const * img, struct nk_color color)} */
    public static void nnk_draw_image(long b, long rect, long img, long color) {
        $.draw_image(b, NkRect.$.ofAddress(rect), img, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_draw_image(struct nk_command_buffer * b, struct nk_rect rect, struct nk_image const * img, struct nk_color color)} */
    public static void nk_draw_image(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, @NativeType("struct nk_image const *") NkImage img, @NativeType("struct nk_color") NkColor color) {
        nnk_draw_image(b.address(), rect.address(), img.address(), color.address());
    }

    // --- [ nk_draw_nine_slice ] ---

    /** {@code void nk_draw_nine_slice(struct nk_command_buffer * b, struct nk_rect rect, struct nk_nine_slice const * slc, struct nk_color color)} */
    public static void nnk_draw_nine_slice(long b, long rect, long slc, long color) {
        $.draw_nine_slice(b, NkRect.$.ofAddress(rect), slc, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_draw_nine_slice(struct nk_command_buffer * b, struct nk_rect rect, struct nk_nine_slice const * slc, struct nk_color color)} */
    public static void nk_draw_nine_slice(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, @NativeType("struct nk_nine_slice const *") NkNineSlice slc, @NativeType("struct nk_color") NkColor color) {
        nnk_draw_nine_slice(b.address(), rect.address(), slc.address(), color.address());
    }

    // --- [ nk_draw_text ] ---

    /** {@code void nk_draw_text(struct nk_command_buffer * b, struct nk_rect rect, char const * string, int length, struct nk_user_font const * font, struct nk_color bg, struct nk_color fg)} */
    public static void nnk_draw_text(long b, long rect, long string, int length, long font, long bg, long fg) {
        $.draw_text(b, NkRect.$.ofAddress(rect), string, length, font, NkColor.$.ofAddress(bg), NkColor.$.ofAddress(fg));
    }

    /** {@code void nk_draw_text(struct nk_command_buffer * b, struct nk_rect rect, char const * string, int length, struct nk_user_font const * font, struct nk_color bg, struct nk_color fg)} */
    public static void nk_draw_text(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, @NativeType("char const *") ByteBuffer string, @NativeType("struct nk_user_font const *") NkUserFont font, @NativeType("struct nk_color") NkColor bg, @NativeType("struct nk_color") NkColor fg) {
        nnk_draw_text(b.address(), rect.address(), memAddress(string), string.remaining(), font.address(), bg.address(), fg.address());
    }

    /** {@code void nk_draw_text(struct nk_command_buffer * b, struct nk_rect rect, char const * string, int length, struct nk_user_font const * font, struct nk_color bg, struct nk_color fg)} */
    public static void nk_draw_text(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, @NativeType("char const *") CharSequence string, @NativeType("struct nk_user_font const *") NkUserFont font, @NativeType("struct nk_color") NkColor bg, @NativeType("struct nk_color") NkColor fg) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var stringEncodedLength = stack.nUTF8(string, false);
            var stringEncoded = stack.getPointerAddress();
            nnk_draw_text(b.address(), rect.address(), stringEncoded, stringEncodedLength, font.address(), bg.address(), fg.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_push_scissor ] ---

    /** {@code void nk_push_scissor(struct nk_command_buffer * b, struct nk_rect rect)} */
    public static void nnk_push_scissor(long b, long rect) {
        $.push_scissor(b, NkRect.$.ofAddress(rect));
    }

    /** {@code void nk_push_scissor(struct nk_command_buffer * b, struct nk_rect rect)} */
    public static void nk_push_scissor(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect) {
        nnk_push_scissor(b.address(), rect.address());
    }

    // --- [ nk_push_custom ] ---

    /** {@code void nk_push_custom(struct nk_command_buffer * b, struct nk_rect rect, nk_command_custom_callback callback, nk_handle usr)} */
    public static void nnk_push_custom(long b, long rect, long callback, long usr) {
        $.push_custom(b, NkRect.$.ofAddress(rect), callback, NkHandle.$.ofAddress(usr));
    }

    /** {@code void nk_push_custom(struct nk_command_buffer * b, struct nk_rect rect, nk_command_custom_callback callback, nk_handle usr)} */
    public static void nk_push_custom(@NativeType("struct nk_command_buffer *") NkCommandBuffer b, @NativeType("struct nk_rect") NkRect rect, @NativeType("nk_command_custom_callback") NkCommandCustomCallback callback, @NativeType("nk_handle") NkHandle usr) {
        nnk_push_custom(b.address(), rect.address(), callback.address(), usr.address());
    }

    // --- [ nk__next ] ---

    /** {@code struct nk_command const * nk__next(struct nk_context * ctx, struct nk_command const * cmd)} */
    public static @Nullable @NativeType("struct nk_command const *") NkCommand nk__next(@NativeType("struct nk_context *") NkContext ctx, @NativeType("struct nk_command const *") NkCommand cmd) {
        var __result = $._next(ctx.address(), cmd.address());
        return NkCommand.createSafe(__result);
    }

    // --- [ nk__begin ] ---

    /** {@code struct nk_command const * nk__begin(struct nk_context * ctx)} */
    public static @Nullable @NativeType("struct nk_command const *") NkCommand nk__begin(@NativeType("struct nk_context *") NkContext ctx) {
        var __result = $._begin(ctx.address());
        return NkCommand.createSafe(__result);
    }

    // --- [ nk_input_has_mouse_click ] ---

    /** {@code nk_bool nk_input_has_mouse_click(struct nk_input const * i, enum nk_buttons id)} */
    public static @NativeType("nk_bool") boolean nk_input_has_mouse_click(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id) {
        return $.input_has_mouse_click(i.address(), id);
    }

    // --- [ nk_input_has_mouse_click_in_rect ] ---

    /** {@code nk_bool nk_input_has_mouse_click_in_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect)} */
    public static boolean nnk_input_has_mouse_click_in_rect(long i, int id, long rect) {
        return $.input_has_mouse_click_in_rect(i, id, NkRect.$.ofAddress(rect));
    }

    /** {@code nk_bool nk_input_has_mouse_click_in_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_input_has_mouse_click_in_rect(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id, @NativeType("struct nk_rect") NkRect rect) {
        return nnk_input_has_mouse_click_in_rect(i.address(), id, rect.address());
    }

    // --- [ nk_input_has_mouse_click_in_button_rect ] ---

    /** {@code nk_bool nk_input_has_mouse_click_in_button_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect)} */
    public static boolean nnk_input_has_mouse_click_in_button_rect(long i, int id, long rect) {
        return $.input_has_mouse_click_in_button_rect(i, id, NkRect.$.ofAddress(rect));
    }

    /** {@code nk_bool nk_input_has_mouse_click_in_button_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_input_has_mouse_click_in_button_rect(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id, @NativeType("struct nk_rect") NkRect rect) {
        return nnk_input_has_mouse_click_in_button_rect(i.address(), id, rect.address());
    }

    // --- [ nk_input_has_mouse_click_down_in_rect ] ---

    /** {@code nk_bool nk_input_has_mouse_click_down_in_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect, nk_bool down)} */
    public static boolean nnk_input_has_mouse_click_down_in_rect(long i, int id, long rect, boolean down) {
        return $.input_has_mouse_click_down_in_rect(i, id, NkRect.$.ofAddress(rect), down);
    }

    /** {@code nk_bool nk_input_has_mouse_click_down_in_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect, nk_bool down)} */
    public static @NativeType("nk_bool") boolean nk_input_has_mouse_click_down_in_rect(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id, @NativeType("struct nk_rect") NkRect rect, @NativeType("nk_bool") boolean down) {
        return nnk_input_has_mouse_click_down_in_rect(i.address(), id, rect.address(), down);
    }

    // --- [ nk_input_is_mouse_click_in_rect ] ---

    /** {@code nk_bool nk_input_is_mouse_click_in_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect)} */
    public static boolean nnk_input_is_mouse_click_in_rect(long i, int id, long rect) {
        return $.input_is_mouse_click_in_rect(i, id, NkRect.$.ofAddress(rect));
    }

    /** {@code nk_bool nk_input_is_mouse_click_in_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_click_in_rect(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id, @NativeType("struct nk_rect") NkRect rect) {
        return nnk_input_is_mouse_click_in_rect(i.address(), id, rect.address());
    }

    // --- [ nk_input_is_mouse_click_down_in_rect ] ---

    /** {@code nk_bool nk_input_is_mouse_click_down_in_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect b, nk_bool down)} */
    public static boolean nnk_input_is_mouse_click_down_in_rect(long i, int id, long b, boolean down) {
        return $.input_is_mouse_click_down_in_rect(i, id, NkRect.$.ofAddress(b), down);
    }

    /** {@code nk_bool nk_input_is_mouse_click_down_in_rect(struct nk_input const * i, enum nk_buttons id, struct nk_rect b, nk_bool down)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_click_down_in_rect(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id, @NativeType("struct nk_rect") NkRect b, @NativeType("nk_bool") boolean down) {
        return nnk_input_is_mouse_click_down_in_rect(i.address(), id, b.address(), down);
    }

    // --- [ nk_input_any_mouse_click_in_rect ] ---

    /** {@code nk_bool nk_input_any_mouse_click_in_rect(struct nk_input const * i, struct nk_rect rect)} */
    public static boolean nnk_input_any_mouse_click_in_rect(long i, long rect) {
        return $.input_any_mouse_click_in_rect(i, NkRect.$.ofAddress(rect));
    }

    /** {@code nk_bool nk_input_any_mouse_click_in_rect(struct nk_input const * i, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_input_any_mouse_click_in_rect(@NativeType("struct nk_input const *") NkInput i, @NativeType("struct nk_rect") NkRect rect) {
        return nnk_input_any_mouse_click_in_rect(i.address(), rect.address());
    }

    // --- [ nk_input_is_mouse_prev_hovering_rect ] ---

    /** {@code nk_bool nk_input_is_mouse_prev_hovering_rect(struct nk_input const * i, struct nk_rect rect)} */
    public static boolean nnk_input_is_mouse_prev_hovering_rect(long i, long rect) {
        return $.input_is_mouse_prev_hovering_rect(i, NkRect.$.ofAddress(rect));
    }

    /** {@code nk_bool nk_input_is_mouse_prev_hovering_rect(struct nk_input const * i, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_prev_hovering_rect(@NativeType("struct nk_input const *") NkInput i, @NativeType("struct nk_rect") NkRect rect) {
        return nnk_input_is_mouse_prev_hovering_rect(i.address(), rect.address());
    }

    // --- [ nk_input_is_mouse_hovering_rect ] ---

    /** {@code nk_bool nk_input_is_mouse_hovering_rect(struct nk_input const * i, struct nk_rect rect)} */
    public static boolean nnk_input_is_mouse_hovering_rect(long i, long rect) {
        return $.input_is_mouse_hovering_rect(i, NkRect.$.ofAddress(rect));
    }

    /** {@code nk_bool nk_input_is_mouse_hovering_rect(struct nk_input const * i, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_hovering_rect(@NativeType("struct nk_input const *") NkInput i, @NativeType("struct nk_rect") NkRect rect) {
        return nnk_input_is_mouse_hovering_rect(i.address(), rect.address());
    }

    // --- [ nk_input_is_mouse_hovering_still_rect ] ---

    /** {@code nk_bool nk_input_is_mouse_hovering_still_rect(struct nk_input const * i, struct nk_rect rect)} */
    public static boolean nnk_input_is_mouse_hovering_still_rect(long i, long rect) {
        return $.input_is_mouse_hovering_still_rect(i, NkRect.$.ofAddress(rect));
    }

    /** {@code nk_bool nk_input_is_mouse_hovering_still_rect(struct nk_input const * i, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_hovering_still_rect(@NativeType("struct nk_input const *") NkInput i, @NativeType("struct nk_rect") NkRect rect) {
        return nnk_input_is_mouse_hovering_still_rect(i.address(), rect.address());
    }

    // --- [ nk_input_is_mouse_hovering_delay_rect ] ---

    /** {@code nk_bool nk_input_is_mouse_hovering_delay_rect(struct nk_context const * ctx, struct nk_rect rect, float * timer, float delay)} */
    public static boolean nnk_input_is_mouse_hovering_delay_rect(long ctx, long rect, long timer, float delay) {
        return $.input_is_mouse_hovering_delay_rect(ctx, NkRect.$.ofAddress(rect), timer, delay);
    }

    /** {@code nk_bool nk_input_is_mouse_hovering_delay_rect(struct nk_context const * ctx, struct nk_rect rect, float * timer, float delay)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_hovering_delay_rect(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect rect, @NativeType("float *") FloatBuffer timer, float delay) {
        if (CHECKS) {
            check(timer, 1);
        }
        return nnk_input_is_mouse_hovering_delay_rect(ctx.address(), rect.address(), memAddress(timer), delay);
    }

    // --- [ nk_input_is_mouse_hovering_still_delay_rect ] ---

    /** {@code nk_bool nk_input_is_mouse_hovering_still_delay_rect(struct nk_context const * ctx, struct nk_rect rect, float * timer, float delay)} */
    public static boolean nnk_input_is_mouse_hovering_still_delay_rect(long ctx, long rect, long timer, float delay) {
        return $.input_is_mouse_hovering_still_delay_rect(ctx, NkRect.$.ofAddress(rect), timer, delay);
    }

    /** {@code nk_bool nk_input_is_mouse_hovering_still_delay_rect(struct nk_context const * ctx, struct nk_rect rect, float * timer, float delay)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_hovering_still_delay_rect(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect rect, @NativeType("float *") FloatBuffer timer, float delay) {
        if (CHECKS) {
            check(timer, 1);
        }
        return nnk_input_is_mouse_hovering_still_delay_rect(ctx.address(), rect.address(), memAddress(timer), delay);
    }

    // --- [ nk_input_is_mouse_hovering_still_delay_clicked_rect ] ---

    /** {@code nk_bool nk_input_is_mouse_hovering_still_delay_clicked_rect(struct nk_context const * ctx, struct nk_rect rect, float * timer, float delay, nk_bool * clicked)} */
    public static boolean nnk_input_is_mouse_hovering_still_delay_clicked_rect(long ctx, long rect, long timer, float delay, long clicked) {
        return $.input_is_mouse_hovering_still_delay_clicked_rect(ctx, NkRect.$.ofAddress(rect), timer, delay, clicked);
    }

    /** {@code nk_bool nk_input_is_mouse_hovering_still_delay_clicked_rect(struct nk_context const * ctx, struct nk_rect rect, float * timer, float delay, nk_bool * clicked)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_hovering_still_delay_clicked_rect(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_rect") NkRect rect, @NativeType("float *") FloatBuffer timer, float delay, @NativeType("nk_bool *") ByteBuffer clicked) {
        if (CHECKS) {
            check(timer, 1);
            check(clicked, 1);
        }
        return nnk_input_is_mouse_hovering_still_delay_clicked_rect(ctx.address(), rect.address(), memAddress(timer), delay, memAddress(clicked));
    }

    // --- [ nk_input_is_mouse_moved ] ---

    /** {@code nk_bool nk_input_is_mouse_moved(struct nk_input const * i)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_moved(@NativeType("struct nk_input const *") NkInput i) {
        return $.input_is_mouse_moved(i.address());
    }

    // --- [ nk_input_mouse_clicked ] ---

    /** {@code nk_bool nk_input_mouse_clicked(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect)} */
    public static boolean nnk_input_mouse_clicked(long i, int id, long rect) {
        return $.input_mouse_clicked(i, id, NkRect.$.ofAddress(rect));
    }

    /** {@code nk_bool nk_input_mouse_clicked(struct nk_input const * i, enum nk_buttons id, struct nk_rect rect)} */
    public static @NativeType("nk_bool") boolean nk_input_mouse_clicked(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id, @NativeType("struct nk_rect") NkRect rect) {
        return nnk_input_mouse_clicked(i.address(), id, rect.address());
    }

    // --- [ nk_input_is_mouse_down ] ---

    /** {@code nk_bool nk_input_is_mouse_down(struct nk_input const * i, enum nk_buttons id)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_down(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id) {
        return $.input_is_mouse_down(i.address(), id);
    }

    // --- [ nk_input_is_mouse_pressed ] ---

    /** {@code nk_bool nk_input_is_mouse_pressed(struct nk_input const * i, enum nk_buttons id)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_pressed(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id) {
        return $.input_is_mouse_pressed(i.address(), id);
    }

    // --- [ nk_input_is_mouse_released ] ---

    /** {@code nk_bool nk_input_is_mouse_released(struct nk_input const * i, enum nk_buttons id)} */
    public static @NativeType("nk_bool") boolean nk_input_is_mouse_released(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_buttons") int id) {
        return $.input_is_mouse_released(i.address(), id);
    }

    // --- [ nk_input_is_key_pressed ] ---

    /** {@code nk_bool nk_input_is_key_pressed(struct nk_input const * i, enum nk_keys key)} */
    public static @NativeType("nk_bool") boolean nk_input_is_key_pressed(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_keys") int key) {
        return $.input_is_key_pressed(i.address(), key);
    }

    // --- [ nk_input_is_key_released ] ---

    /** {@code nk_bool nk_input_is_key_released(struct nk_input const * i, enum nk_keys key)} */
    public static @NativeType("nk_bool") boolean nk_input_is_key_released(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_keys") int key) {
        return $.input_is_key_released(i.address(), key);
    }

    // --- [ nk_input_is_key_down ] ---

    /** {@code nk_bool nk_input_is_key_down(struct nk_input const * i, enum nk_keys key)} */
    public static @NativeType("nk_bool") boolean nk_input_is_key_down(@NativeType("struct nk_input const *") NkInput i, @NativeType("enum nk_keys") int key) {
        return $.input_is_key_down(i.address(), key);
    }

    // --- [ nk_draw_list_init ] ---

    /** {@code void nk_draw_list_init(struct nk_draw_list * list)} */
    public static void nk_draw_list_init(@NativeType("struct nk_draw_list *") NkDrawList list) {
        $.draw_list_init(list.address());
    }

    // --- [ nk_draw_list_setup ] ---

    /** {@code void nk_draw_list_setup(struct nk_draw_list * canvas, struct nk_convert_config const * config, struct nk_buffer * cmds, struct nk_buffer * vertices, struct nk_buffer * elements, enum nk_anti_aliasing line_aa, enum nk_anti_aliasing shape_aa)} */
    public static void nnk_draw_list_setup(long canvas, long config, long cmds, long vertices, long elements, int line_aa, int shape_aa) {
        if (CHECKS) {
            NkConvertConfig.validate(config);
        }
        $.draw_list_setup(canvas, config, cmds, vertices, elements, line_aa, shape_aa);
    }

    /** {@code void nk_draw_list_setup(struct nk_draw_list * canvas, struct nk_convert_config const * config, struct nk_buffer * cmds, struct nk_buffer * vertices, struct nk_buffer * elements, enum nk_anti_aliasing line_aa, enum nk_anti_aliasing shape_aa)} */
    public static void nk_draw_list_setup(@NativeType("struct nk_draw_list *") NkDrawList canvas, @NativeType("struct nk_convert_config const *") NkConvertConfig config, @NativeType("struct nk_buffer *") NkBuffer cmds, @NativeType("struct nk_buffer *") NkBuffer vertices, @NativeType("struct nk_buffer *") NkBuffer elements, @NativeType("enum nk_anti_aliasing") int line_aa, @NativeType("enum nk_anti_aliasing") int shape_aa) {
        nnk_draw_list_setup(canvas.address(), config.address(), cmds.address(), vertices.address(), elements.address(), line_aa, shape_aa);
    }

    // --- [ nk__draw_list_begin ] ---

    /** {@code struct nk_draw_command const * nk__draw_list_begin(struct nk_draw_list const * list, struct nk_buffer const * buffer)} */
    public static @Nullable @NativeType("struct nk_draw_command const *") NkDrawCommand nk__draw_list_begin(@NativeType("struct nk_draw_list const *") NkDrawList list, @NativeType("struct nk_buffer const *") NkBuffer buffer) {
        var __result = $._draw_list_begin(list.address(), buffer.address());
        return NkDrawCommand.createSafe(__result);
    }

    // --- [ nk__draw_list_next ] ---

    /** {@code struct nk_draw_command const * nk__draw_list_next(struct nk_draw_command const * cmd, struct nk_buffer const * buffer, struct nk_draw_list const * list)} */
    public static @Nullable @NativeType("struct nk_draw_command const *") NkDrawCommand nk__draw_list_next(@NativeType("struct nk_draw_command const *") NkDrawCommand cmd, @NativeType("struct nk_buffer const *") NkBuffer buffer, @NativeType("struct nk_draw_list const *") NkDrawList list) {
        var __result = $._draw_list_next(cmd.address(), buffer.address(), list.address());
        return NkDrawCommand.createSafe(__result);
    }

    // --- [ nk__draw_begin ] ---

    /** {@code struct nk_draw_command const * nk__draw_begin(struct nk_context const * ctx, struct nk_buffer const * buffer)} */
    public static @Nullable @NativeType("struct nk_draw_command const *") NkDrawCommand nk__draw_begin(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_buffer const *") NkBuffer buffer) {
        var __result = $._draw_begin(ctx.address(), buffer.address());
        return NkDrawCommand.createSafe(__result);
    }

    // --- [ nk__draw_end ] ---

    /** {@code struct nk_draw_command const * nk__draw_end(struct nk_context const * ctx, struct nk_buffer const * buffer)} */
    public static @Nullable @NativeType("struct nk_draw_command const *") NkDrawCommand nk__draw_end(@NativeType("struct nk_context const *") NkContext ctx, @NativeType("struct nk_buffer const *") NkBuffer buffer) {
        var __result = $._draw_end(ctx.address(), buffer.address());
        return NkDrawCommand.createSafe(__result);
    }

    // --- [ nk__draw_next ] ---

    /** {@code struct nk_draw_command const * nk__draw_next(struct nk_draw_command const * cmd, struct nk_buffer const * buffer, struct nk_context const * ctx)} */
    public static @Nullable @NativeType("struct nk_draw_command const *") NkDrawCommand nk__draw_next(@NativeType("struct nk_draw_command const *") NkDrawCommand cmd, @NativeType("struct nk_buffer const *") NkBuffer buffer, @NativeType("struct nk_context const *") NkContext ctx) {
        var __result = $._draw_next(cmd.address(), buffer.address(), ctx.address());
        return NkDrawCommand.createSafe(__result);
    }

    // --- [ nk_draw_list_path_clear ] ---

    /** {@code void nk_draw_list_path_clear(struct nk_draw_list * list)} */
    public static void nk_draw_list_path_clear(@NativeType("struct nk_draw_list *") NkDrawList list) {
        $.draw_list_path_clear(list.address());
    }

    // --- [ nk_draw_list_path_line_to ] ---

    /** {@code void nk_draw_list_path_line_to(struct nk_draw_list * list, struct nk_vec2 pos)} */
    public static void nnk_draw_list_path_line_to(long list, long pos) {
        $.draw_list_path_line_to(list, NkVec2.$.ofAddress(pos));
    }

    /** {@code void nk_draw_list_path_line_to(struct nk_draw_list * list, struct nk_vec2 pos)} */
    public static void nk_draw_list_path_line_to(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 pos) {
        nnk_draw_list_path_line_to(list.address(), pos.address());
    }

    // --- [ nk_draw_list_path_arc_to_fast ] ---

    /** {@code void nk_draw_list_path_arc_to_fast(struct nk_draw_list * list, struct nk_vec2 center, float radius, int a_min, int a_max)} */
    public static void nnk_draw_list_path_arc_to_fast(long list, long center, float radius, int a_min, int a_max) {
        $.draw_list_path_arc_to_fast(list, NkVec2.$.ofAddress(center), radius, a_min, a_max);
    }

    /** {@code void nk_draw_list_path_arc_to_fast(struct nk_draw_list * list, struct nk_vec2 center, float radius, int a_min, int a_max)} */
    public static void nk_draw_list_path_arc_to_fast(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 center, float radius, int a_min, int a_max) {
        nnk_draw_list_path_arc_to_fast(list.address(), center.address(), radius, a_min, a_max);
    }

    // --- [ nk_draw_list_path_arc_to ] ---

    /** {@code void nk_draw_list_path_arc_to(struct nk_draw_list * list, struct nk_vec2 center, float radius, float a_min, float a_max, unsigned int segments)} */
    public static void nnk_draw_list_path_arc_to(long list, long center, float radius, float a_min, float a_max, int segments) {
        $.draw_list_path_arc_to(list, NkVec2.$.ofAddress(center), radius, a_min, a_max, segments);
    }

    /** {@code void nk_draw_list_path_arc_to(struct nk_draw_list * list, struct nk_vec2 center, float radius, float a_min, float a_max, unsigned int segments)} */
    public static void nk_draw_list_path_arc_to(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 center, float radius, float a_min, float a_max, @NativeType("unsigned int") int segments) {
        nnk_draw_list_path_arc_to(list.address(), center.address(), radius, a_min, a_max, segments);
    }

    // --- [ nk_draw_list_path_rect_to ] ---

    /** {@code void nk_draw_list_path_rect_to(struct nk_draw_list * list, struct nk_vec2 a, struct nk_vec2 b, float rounding)} */
    public static void nnk_draw_list_path_rect_to(long list, long a, long b, float rounding) {
        $.draw_list_path_rect_to(list, NkVec2.$.ofAddress(a), NkVec2.$.ofAddress(b), rounding);
    }

    /** {@code void nk_draw_list_path_rect_to(struct nk_draw_list * list, struct nk_vec2 a, struct nk_vec2 b, float rounding)} */
    public static void nk_draw_list_path_rect_to(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 a, @NativeType("struct nk_vec2") NkVec2 b, float rounding) {
        nnk_draw_list_path_rect_to(list.address(), a.address(), b.address(), rounding);
    }

    // --- [ nk_draw_list_path_curve_to ] ---

    /** {@code void nk_draw_list_path_curve_to(struct nk_draw_list * list, struct nk_vec2 p2, struct nk_vec2 p3, struct nk_vec2 p4, unsigned int num_segments)} */
    public static void nnk_draw_list_path_curve_to(long list, long p2, long p3, long p4, int num_segments) {
        $.draw_list_path_curve_to(list, NkVec2.$.ofAddress(p2), NkVec2.$.ofAddress(p3), NkVec2.$.ofAddress(p4), num_segments);
    }

    /** {@code void nk_draw_list_path_curve_to(struct nk_draw_list * list, struct nk_vec2 p2, struct nk_vec2 p3, struct nk_vec2 p4, unsigned int num_segments)} */
    public static void nk_draw_list_path_curve_to(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 p2, @NativeType("struct nk_vec2") NkVec2 p3, @NativeType("struct nk_vec2") NkVec2 p4, @NativeType("unsigned int") int num_segments) {
        nnk_draw_list_path_curve_to(list.address(), p2.address(), p3.address(), p4.address(), num_segments);
    }

    // --- [ nk_draw_list_path_fill ] ---

    /** {@code void nk_draw_list_path_fill(struct nk_draw_list * list, struct nk_color color)} */
    public static void nnk_draw_list_path_fill(long list, long color) {
        $.draw_list_path_fill(list, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_draw_list_path_fill(struct nk_draw_list * list, struct nk_color color)} */
    public static void nk_draw_list_path_fill(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_color") NkColor color) {
        nnk_draw_list_path_fill(list.address(), color.address());
    }

    // --- [ nk_draw_list_path_stroke ] ---

    /** {@code void nk_draw_list_path_stroke(struct nk_draw_list * list, struct nk_color color, enum nk_draw_list_stroke closed, float thickness)} */
    public static void nnk_draw_list_path_stroke(long list, long color, int closed, float thickness) {
        $.draw_list_path_stroke(list, NkColor.$.ofAddress(color), closed, thickness);
    }

    /** {@code void nk_draw_list_path_stroke(struct nk_draw_list * list, struct nk_color color, enum nk_draw_list_stroke closed, float thickness)} */
    public static void nk_draw_list_path_stroke(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_color") NkColor color, @NativeType("enum nk_draw_list_stroke") int closed, float thickness) {
        nnk_draw_list_path_stroke(list.address(), color.address(), closed, thickness);
    }

    // --- [ nk_draw_list_stroke_line ] ---

    /** {@code void nk_draw_list_stroke_line(struct nk_draw_list * list, struct nk_vec2 a, struct nk_vec2 b, struct nk_color color, float thickness)} */
    public static void nnk_draw_list_stroke_line(long list, long a, long b, long color, float thickness) {
        $.draw_list_stroke_line(list, NkVec2.$.ofAddress(a), NkVec2.$.ofAddress(b), NkColor.$.ofAddress(color), thickness);
    }

    /** {@code void nk_draw_list_stroke_line(struct nk_draw_list * list, struct nk_vec2 a, struct nk_vec2 b, struct nk_color color, float thickness)} */
    public static void nk_draw_list_stroke_line(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 a, @NativeType("struct nk_vec2") NkVec2 b, @NativeType("struct nk_color") NkColor color, float thickness) {
        nnk_draw_list_stroke_line(list.address(), a.address(), b.address(), color.address(), thickness);
    }

    // --- [ nk_draw_list_stroke_rect ] ---

    /** {@code void nk_draw_list_stroke_rect(struct nk_draw_list * list, struct nk_rect rect, struct nk_color color, float rounding, float thickness)} */
    public static void nnk_draw_list_stroke_rect(long list, long rect, long color, float rounding, float thickness) {
        $.draw_list_stroke_rect(list, NkRect.$.ofAddress(rect), NkColor.$.ofAddress(color), rounding, thickness);
    }

    /** {@code void nk_draw_list_stroke_rect(struct nk_draw_list * list, struct nk_rect rect, struct nk_color color, float rounding, float thickness)} */
    public static void nk_draw_list_stroke_rect(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_rect") NkRect rect, @NativeType("struct nk_color") NkColor color, float rounding, float thickness) {
        nnk_draw_list_stroke_rect(list.address(), rect.address(), color.address(), rounding, thickness);
    }

    // --- [ nk_draw_list_stroke_triangle ] ---

    /** {@code void nk_draw_list_stroke_triangle(struct nk_draw_list * list, struct nk_vec2 a, struct nk_vec2 b, struct nk_vec2 c, struct nk_color color, float thickness)} */
    public static void nnk_draw_list_stroke_triangle(long list, long a, long b, long c, long color, float thickness) {
        $.draw_list_stroke_triangle(list, NkVec2.$.ofAddress(a), NkVec2.$.ofAddress(b), NkVec2.$.ofAddress(c), NkColor.$.ofAddress(color), thickness);
    }

    /** {@code void nk_draw_list_stroke_triangle(struct nk_draw_list * list, struct nk_vec2 a, struct nk_vec2 b, struct nk_vec2 c, struct nk_color color, float thickness)} */
    public static void nk_draw_list_stroke_triangle(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 a, @NativeType("struct nk_vec2") NkVec2 b, @NativeType("struct nk_vec2") NkVec2 c, @NativeType("struct nk_color") NkColor color, float thickness) {
        nnk_draw_list_stroke_triangle(list.address(), a.address(), b.address(), c.address(), color.address(), thickness);
    }

    // --- [ nk_draw_list_stroke_circle ] ---

    /** {@code void nk_draw_list_stroke_circle(struct nk_draw_list * list, struct nk_vec2 center, float radius, struct nk_color color, unsigned int segs, float thickness)} */
    public static void nnk_draw_list_stroke_circle(long list, long center, float radius, long color, int segs, float thickness) {
        $.draw_list_stroke_circle(list, NkVec2.$.ofAddress(center), radius, NkColor.$.ofAddress(color), segs, thickness);
    }

    /** {@code void nk_draw_list_stroke_circle(struct nk_draw_list * list, struct nk_vec2 center, float radius, struct nk_color color, unsigned int segs, float thickness)} */
    public static void nk_draw_list_stroke_circle(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 center, float radius, @NativeType("struct nk_color") NkColor color, @NativeType("unsigned int") int segs, float thickness) {
        nnk_draw_list_stroke_circle(list.address(), center.address(), radius, color.address(), segs, thickness);
    }

    // --- [ nk_draw_list_stroke_curve ] ---

    /** {@code void nk_draw_list_stroke_curve(struct nk_draw_list * list, struct nk_vec2 p0, struct nk_vec2 cp0, struct nk_vec2 cp1, struct nk_vec2 p1, struct nk_color color, unsigned int segments, float thickness)} */
    public static void nnk_draw_list_stroke_curve(long list, long p0, long cp0, long cp1, long p1, long color, int segments, float thickness) {
        $.draw_list_stroke_curve(list, NkVec2.$.ofAddress(p0), NkVec2.$.ofAddress(cp0), NkVec2.$.ofAddress(cp1), NkVec2.$.ofAddress(p1), NkColor.$.ofAddress(color), segments, thickness);
    }

    /** {@code void nk_draw_list_stroke_curve(struct nk_draw_list * list, struct nk_vec2 p0, struct nk_vec2 cp0, struct nk_vec2 cp1, struct nk_vec2 p1, struct nk_color color, unsigned int segments, float thickness)} */
    public static void nk_draw_list_stroke_curve(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 p0, @NativeType("struct nk_vec2") NkVec2 cp0, @NativeType("struct nk_vec2") NkVec2 cp1, @NativeType("struct nk_vec2") NkVec2 p1, @NativeType("struct nk_color") NkColor color, @NativeType("unsigned int") int segments, float thickness) {
        nnk_draw_list_stroke_curve(list.address(), p0.address(), cp0.address(), cp1.address(), p1.address(), color.address(), segments, thickness);
    }

    // --- [ nk_draw_list_stroke_poly_line ] ---

    /** {@code void nk_draw_list_stroke_poly_line(struct nk_draw_list * list, struct nk_vec2 const * pnts, unsigned int cnt, struct nk_color color, enum nk_draw_list_stroke closed, float thickness, enum nk_anti_aliasing aliasing)} */
    public static void nnk_draw_list_stroke_poly_line(long list, long pnts, int cnt, long color, int closed, float thickness, int aliasing) {
        $.draw_list_stroke_poly_line(list, pnts, cnt, NkColor.$.ofAddress(color), closed, thickness, aliasing);
    }

    /** {@code void nk_draw_list_stroke_poly_line(struct nk_draw_list * list, struct nk_vec2 const * pnts, unsigned int cnt, struct nk_color color, enum nk_draw_list_stroke closed, float thickness, enum nk_anti_aliasing aliasing)} */
    public static void nk_draw_list_stroke_poly_line(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2 const *") NkVec2 pnts, @NativeType("unsigned int") int cnt, @NativeType("struct nk_color") NkColor color, @NativeType("enum nk_draw_list_stroke") int closed, float thickness, @NativeType("enum nk_anti_aliasing") int aliasing) {
        nnk_draw_list_stroke_poly_line(list.address(), pnts.address(), cnt, color.address(), closed, thickness, aliasing);
    }

    // --- [ nk_draw_list_fill_rect ] ---

    /** {@code void nk_draw_list_fill_rect(struct nk_draw_list * list, struct nk_rect rect, struct nk_color color, float rounding)} */
    public static void nnk_draw_list_fill_rect(long list, long rect, long color, float rounding) {
        $.draw_list_fill_rect(list, NkRect.$.ofAddress(rect), NkColor.$.ofAddress(color), rounding);
    }

    /** {@code void nk_draw_list_fill_rect(struct nk_draw_list * list, struct nk_rect rect, struct nk_color color, float rounding)} */
    public static void nk_draw_list_fill_rect(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_rect") NkRect rect, @NativeType("struct nk_color") NkColor color, float rounding) {
        nnk_draw_list_fill_rect(list.address(), rect.address(), color.address(), rounding);
    }

    // --- [ nk_draw_list_fill_rect_multi_color ] ---

    /** {@code void nk_draw_list_fill_rect_multi_color(struct nk_draw_list * list, struct nk_rect rect, struct nk_color left, struct nk_color top, struct nk_color right, struct nk_color bottom)} */
    public static void nnk_draw_list_fill_rect_multi_color(long list, long rect, long left, long top, long right, long bottom) {
        $.draw_list_fill_rect_multi_color(list, NkRect.$.ofAddress(rect), NkColor.$.ofAddress(left), NkColor.$.ofAddress(top), NkColor.$.ofAddress(right), NkColor.$.ofAddress(bottom));
    }

    /** {@code void nk_draw_list_fill_rect_multi_color(struct nk_draw_list * list, struct nk_rect rect, struct nk_color left, struct nk_color top, struct nk_color right, struct nk_color bottom)} */
    public static void nk_draw_list_fill_rect_multi_color(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_rect") NkRect rect, @NativeType("struct nk_color") NkColor left, @NativeType("struct nk_color") NkColor top, @NativeType("struct nk_color") NkColor right, @NativeType("struct nk_color") NkColor bottom) {
        nnk_draw_list_fill_rect_multi_color(list.address(), rect.address(), left.address(), top.address(), right.address(), bottom.address());
    }

    // --- [ nk_draw_list_fill_triangle ] ---

    /** {@code void nk_draw_list_fill_triangle(struct nk_draw_list * list, struct nk_vec2 a, struct nk_vec2 b, struct nk_vec2 c, struct nk_color color)} */
    public static void nnk_draw_list_fill_triangle(long list, long a, long b, long c, long color) {
        $.draw_list_fill_triangle(list, NkVec2.$.ofAddress(a), NkVec2.$.ofAddress(b), NkVec2.$.ofAddress(c), NkColor.$.ofAddress(color));
    }

    /** {@code void nk_draw_list_fill_triangle(struct nk_draw_list * list, struct nk_vec2 a, struct nk_vec2 b, struct nk_vec2 c, struct nk_color color)} */
    public static void nk_draw_list_fill_triangle(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 a, @NativeType("struct nk_vec2") NkVec2 b, @NativeType("struct nk_vec2") NkVec2 c, @NativeType("struct nk_color") NkColor color) {
        nnk_draw_list_fill_triangle(list.address(), a.address(), b.address(), c.address(), color.address());
    }

    // --- [ nk_draw_list_fill_circle ] ---

    /** {@code void nk_draw_list_fill_circle(struct nk_draw_list * list, struct nk_vec2 center, float radius, struct nk_color col, unsigned int segs)} */
    public static void nnk_draw_list_fill_circle(long list, long center, float radius, long col, int segs) {
        $.draw_list_fill_circle(list, NkVec2.$.ofAddress(center), radius, NkColor.$.ofAddress(col), segs);
    }

    /** {@code void nk_draw_list_fill_circle(struct nk_draw_list * list, struct nk_vec2 center, float radius, struct nk_color col, unsigned int segs)} */
    public static void nk_draw_list_fill_circle(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2") NkVec2 center, float radius, @NativeType("struct nk_color") NkColor col, @NativeType("unsigned int") int segs) {
        nnk_draw_list_fill_circle(list.address(), center.address(), radius, col.address(), segs);
    }

    // --- [ nk_draw_list_fill_poly_convex ] ---

    /** {@code void nk_draw_list_fill_poly_convex(struct nk_draw_list * list, struct nk_vec2 const * points, unsigned int count, struct nk_color color, enum nk_anti_aliasing aliasing)} */
    public static void nnk_draw_list_fill_poly_convex(long list, long points, int count, long color, int aliasing) {
        $.draw_list_fill_poly_convex(list, points, count, NkColor.$.ofAddress(color), aliasing);
    }

    /** {@code void nk_draw_list_fill_poly_convex(struct nk_draw_list * list, struct nk_vec2 const * points, unsigned int count, struct nk_color color, enum nk_anti_aliasing aliasing)} */
    public static void nk_draw_list_fill_poly_convex(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_vec2 const *") NkVec2.Buffer points, @NativeType("struct nk_color") NkColor color, @NativeType("enum nk_anti_aliasing") int aliasing) {
        nnk_draw_list_fill_poly_convex(list.address(), points.address(), points.remaining(), color.address(), aliasing);
    }

    // --- [ nk_draw_list_add_image ] ---

    /** {@code void nk_draw_list_add_image(struct nk_draw_list * list, struct nk_image texture, struct nk_rect rect, struct nk_color color)} */
    public static void nnk_draw_list_add_image(long list, long texture, long rect, long color) {
        $.draw_list_add_image(list, NkImage.$.ofAddress(texture), NkRect.$.ofAddress(rect), NkColor.$.ofAddress(color));
    }

    /** {@code void nk_draw_list_add_image(struct nk_draw_list * list, struct nk_image texture, struct nk_rect rect, struct nk_color color)} */
    public static void nk_draw_list_add_image(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_image") NkImage texture, @NativeType("struct nk_rect") NkRect rect, @NativeType("struct nk_color") NkColor color) {
        nnk_draw_list_add_image(list.address(), texture.address(), rect.address(), color.address());
    }

    // --- [ nk_draw_list_add_text ] ---

    /** {@code void nk_draw_list_add_text(struct nk_draw_list * list, struct nk_user_font const * font, struct nk_rect rect, char const * text, int len, float font_height, struct nk_color color)} */
    public static void nnk_draw_list_add_text(long list, long font, long rect, long text, int len, float font_height, long color) {
        $.draw_list_add_text(list, font, NkRect.$.ofAddress(rect), text, len, font_height, NkColor.$.ofAddress(color));
    }

    /** {@code void nk_draw_list_add_text(struct nk_draw_list * list, struct nk_user_font const * font, struct nk_rect rect, char const * text, int len, float font_height, struct nk_color color)} */
    public static void nk_draw_list_add_text(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_user_font const *") NkUserFont font, @NativeType("struct nk_rect") NkRect rect, @NativeType("char const *") ByteBuffer text, float font_height, @NativeType("struct nk_color") NkColor color) {
        nnk_draw_list_add_text(list.address(), font.address(), rect.address(), memAddress(text), text.remaining(), font_height, color.address());
    }

    /** {@code void nk_draw_list_add_text(struct nk_draw_list * list, struct nk_user_font const * font, struct nk_rect rect, char const * text, int len, float font_height, struct nk_color color)} */
    public static void nk_draw_list_add_text(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("struct nk_user_font const *") NkUserFont font, @NativeType("struct nk_rect") NkRect rect, @NativeType("char const *") CharSequence text, float font_height, @NativeType("struct nk_color") NkColor color) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            nnk_draw_list_add_text(list.address(), font.address(), rect.address(), textEncoded, textEncodedLength, font_height, color.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_draw_list_push_userdata ] ---

    /** {@code void nk_draw_list_push_userdata(struct nk_draw_list * list, nk_handle userdata)} */
    public static void nnk_draw_list_push_userdata(long list, long userdata) {
        $.draw_list_push_userdata(list, NkHandle.$.ofAddress(userdata));
    }

    /** {@code void nk_draw_list_push_userdata(struct nk_draw_list * list, nk_handle userdata)} */
    public static void nk_draw_list_push_userdata(@NativeType("struct nk_draw_list *") NkDrawList list, @NativeType("nk_handle") NkHandle userdata) {
        nnk_draw_list_push_userdata(list.address(), userdata.address());
    }

    // --- [ nk_style_item_color ] ---

    /** {@code struct nk_style_item nk_style_item_color(struct nk_color color)} */
    public static void nnk_style_item_color(long color, long __result) {
        $.style_item_color((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkColor.$.ofAddress(color));
    }

    /** {@code struct nk_style_item nk_style_item_color(struct nk_color color)} */
    public static @NativeType("struct nk_style_item") NkStyleItem nk_style_item_color(@NativeType("struct nk_color") NkColor color, @NativeType("struct nk_style_item") NkStyleItem __result) {
        nnk_style_item_color(color.address(), __result.address());
        return __result;
    }

    // --- [ nk_style_item_image ] ---

    /** {@code struct nk_style_item nk_style_item_image(struct nk_image img)} */
    public static void nnk_style_item_image(long img, long __result) {
        $.style_item_image((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkImage.$.ofAddress(img));
    }

    /** {@code struct nk_style_item nk_style_item_image(struct nk_image img)} */
    public static @NativeType("struct nk_style_item") NkStyleItem nk_style_item_image(@NativeType("struct nk_image") NkImage img, @NativeType("struct nk_style_item") NkStyleItem __result) {
        nnk_style_item_image(img.address(), __result.address());
        return __result;
    }

    // --- [ nk_style_item_nine_slice ] ---

    /** {@code struct nk_style_item nk_style_item_nine_slice(struct nk_nine_slice slice)} */
    public static void nnk_style_item_nine_slice(long slice, long __result) {
        $.style_item_nine_slice((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NkNineSlice.$.ofAddress(slice));
    }

    /** {@code struct nk_style_item nk_style_item_nine_slice(struct nk_nine_slice slice)} */
    public static @NativeType("struct nk_style_item") NkStyleItem nk_style_item_nine_slice(@NativeType("struct nk_nine_slice") NkNineSlice slice, @NativeType("struct nk_style_item") NkStyleItem __result) {
        nnk_style_item_nine_slice(slice.address(), __result.address());
        return __result;
    }

    // --- [ nk_style_item_hide ] ---

    /** {@code struct nk_style_item nk_style_item_hide(void)} */
    public static void nnk_style_item_hide(long __result) {
        $.style_item_hide((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size));
    }

    /** {@code struct nk_style_item nk_style_item_hide(void)} */
    public static @NativeType("struct nk_style_item") NkStyleItem nk_style_item_hide(@NativeType("struct nk_style_item") NkStyleItem __result) {
        nnk_style_item_hide(__result.address());
        return __result;
    }

    // --- [ nk_font_default_glyph_ranges ] ---

    /** {@code nk_rune const * nk_font_default_glyph_ranges(void)} */
    public static @Nullable @NativeType("nk_rune const *") IntBuffer nk_font_default_glyph_ranges() {
        var __result = $.font_default_glyph_ranges();
        return memIntBufferSafe(__result, 2);
    }

    /** {@code nk_rune const * nk_font_default_glyph_ranges(void)} */
    public static @Nullable @NativeType("nk_rune const *") IntBuffer nk_font_default_glyph_ranges(long length) {
        var __result = $.font_default_glyph_ranges();
        return memIntBufferSafe(__result, (int)length);
    }

    // --- [ nk_font_chinese_glyph_ranges ] ---

    /** {@code nk_rune const * nk_font_chinese_glyph_ranges(void)} */
    public static @Nullable @NativeType("nk_rune const *") IntBuffer nk_font_chinese_glyph_ranges() {
        var __result = $.font_chinese_glyph_ranges();
        return memIntBufferSafe(__result, 10);
    }

    /** {@code nk_rune const * nk_font_chinese_glyph_ranges(void)} */
    public static @Nullable @NativeType("nk_rune const *") IntBuffer nk_font_chinese_glyph_ranges(long length) {
        var __result = $.font_chinese_glyph_ranges();
        return memIntBufferSafe(__result, (int)length);
    }

    // --- [ nk_font_cyrillic_glyph_ranges ] ---

    /** {@code nk_rune const * nk_font_cyrillic_glyph_ranges(void)} */
    public static @Nullable @NativeType("nk_rune const *") IntBuffer nk_font_cyrillic_glyph_ranges() {
        var __result = $.font_cyrillic_glyph_ranges();
        return memIntBufferSafe(__result, 8);
    }

    /** {@code nk_rune const * nk_font_cyrillic_glyph_ranges(void)} */
    public static @Nullable @NativeType("nk_rune const *") IntBuffer nk_font_cyrillic_glyph_ranges(long length) {
        var __result = $.font_cyrillic_glyph_ranges();
        return memIntBufferSafe(__result, (int)length);
    }

    // --- [ nk_font_korean_glyph_ranges ] ---

    /** {@code nk_rune const * nk_font_korean_glyph_ranges(void)} */
    public static @Nullable @NativeType("nk_rune const *") IntBuffer nk_font_korean_glyph_ranges() {
        var __result = $.font_korean_glyph_ranges();
        return memIntBufferSafe(__result, 6);
    }

    /** {@code nk_rune const * nk_font_korean_glyph_ranges(void)} */
    public static @Nullable @NativeType("nk_rune const *") IntBuffer nk_font_korean_glyph_ranges(long length) {
        var __result = $.font_korean_glyph_ranges();
        return memIntBufferSafe(__result, (int)length);
    }

    // --- [ nk_font_atlas_init ] ---

    /** {@code void nk_font_atlas_init(struct nk_font_atlas * atlas, struct nk_allocator const * alloc)} */
    public static void nk_font_atlas_init(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("struct nk_allocator const *") NkAllocator alloc) {
        $.font_atlas_init(atlas.address(), alloc.address());
    }

    // --- [ nk_font_atlas_init_custom ] ---

    /** {@code void nk_font_atlas_init_custom(struct nk_font_atlas * atlas, struct nk_allocator const * persistent, struct nk_allocator const * transient_)} */
    public static void nk_font_atlas_init_custom(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("struct nk_allocator const *") NkAllocator persistent, @NativeType("struct nk_allocator const *") NkAllocator transient_) {
        $.font_atlas_init_custom(atlas.address(), persistent.address(), transient_.address());
    }

    // --- [ nk_font_atlas_begin ] ---

    /** {@code void nk_font_atlas_begin(struct nk_font_atlas * atlas)} */
    public static void nk_font_atlas_begin(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas) {
        $.font_atlas_begin(atlas.address());
    }

    // --- [ nk_font_config ] ---

    /** {@code struct nk_font_config nk_font_config(float pixel_height)} */
    public static void nnk_font_config(float pixel_height, long __result) {
        $.font_config((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), pixel_height);
    }

    /** {@code struct nk_font_config nk_font_config(float pixel_height)} */
    public static @NativeType("struct nk_font_config") NkFontConfig nk_font_config(float pixel_height, @NativeType("struct nk_font_config") NkFontConfig __result) {
        nnk_font_config(pixel_height, __result.address());
        return __result;
    }

    // --- [ nk_font_atlas_add ] ---

    /** {@code struct nk_font * nk_font_atlas_add(struct nk_font_atlas * atlas, struct nk_font_config const * config)} */
    public static @Nullable @NativeType("struct nk_font *") NkFont nk_font_atlas_add(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("struct nk_font_config const *") NkFontConfig config) {
        var __result = $.font_atlas_add(atlas.address(), config.address());
        return NkFont.createSafe(__result);
    }

    // --- [ nk_font_atlas_add_default ] ---

    /** {@code struct nk_font * nk_font_atlas_add_default(struct nk_font_atlas * atlas, float height, struct nk_font_config const * config)} */
    public static @Nullable @NativeType("struct nk_font *") NkFont nk_font_atlas_add_default(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, float height, @Nullable @NativeType("struct nk_font_config const *") NkFontConfig config) {
        var __result = $.font_atlas_add_default(atlas.address(), height, memAddressSafe(config));
        return NkFont.createSafe(__result);
    }

    // --- [ nk_font_atlas_add_from_memory ] ---

    /** {@code struct nk_font * nk_font_atlas_add_from_memory(struct nk_font_atlas * atlas, void * memory, nk_size size, float height, struct nk_font_config const * config)} */
    public static @Nullable @NativeType("struct nk_font *") NkFont nk_font_atlas_add_from_memory(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("void *") ByteBuffer memory, float height, @Nullable @NativeType("struct nk_font_config const *") NkFontConfig config) {
        var __result = $.font_atlas_add_from_memory(atlas.address(), memAddress(memory), (long)memory.remaining(), height, memAddressSafe(config));
        return NkFont.createSafe(__result);
    }

    // --- [ nk_font_atlas_add_from_file ] ---

    /** {@code struct nk_font * nk_font_atlas_add_from_file(struct nk_font_atlas * atlas, char const * file_path, float height, struct nk_font_config const * config)} */
    public static @Nullable @NativeType("struct nk_font *") NkFont nk_font_atlas_add_from_file(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("char const *") ByteBuffer file_path, float height, @Nullable @NativeType("struct nk_font_config const *") NkFontConfig config) {
        if (CHECKS) {
            checkNT1(file_path);
        }
        var __result = $.font_atlas_add_from_file(atlas.address(), memAddress(file_path), height, memAddressSafe(config));
        return NkFont.createSafe(__result);
    }

    /** {@code struct nk_font * nk_font_atlas_add_from_file(struct nk_font_atlas * atlas, char const * file_path, float height, struct nk_font_config const * config)} */
    public static @Nullable @NativeType("struct nk_font *") NkFont nk_font_atlas_add_from_file(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("char const *") CharSequence file_path, float height, @Nullable @NativeType("struct nk_font_config const *") NkFontConfig config) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file_path, true);
            var file_pathEncoded = stack.getPointerAddress();
            var __result = $.font_atlas_add_from_file(atlas.address(), file_pathEncoded, height, memAddressSafe(config));
            return NkFont.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_font_atlas_add_compressed ] ---

    /** {@code struct nk_font * nk_font_atlas_add_compressed(struct nk_font_atlas * atlas, void * memory, nk_size size, float height, struct nk_font_config const * config)} */
    public static @Nullable @NativeType("struct nk_font *") NkFont nk_font_atlas_add_compressed(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("void *") ByteBuffer memory, float height, @Nullable @NativeType("struct nk_font_config const *") NkFontConfig config) {
        var __result = $.font_atlas_add_compressed(atlas.address(), memAddress(memory), (long)memory.remaining(), height, memAddressSafe(config));
        return NkFont.createSafe(__result);
    }

    // --- [ nk_font_atlas_add_compressed_base85 ] ---

    /** {@code struct nk_font * nk_font_atlas_add_compressed_base85(struct nk_font_atlas * atlas, char const * data, float height, struct nk_font_config const * config)} */
    public static @Nullable @NativeType("struct nk_font *") NkFont nk_font_atlas_add_compressed_base85(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("char const *") ByteBuffer data, float height, @Nullable @NativeType("struct nk_font_config const *") NkFontConfig config) {
        if (CHECKS) {
            checkNT1(data);
        }
        var __result = $.font_atlas_add_compressed_base85(atlas.address(), memAddress(data), height, memAddressSafe(config));
        return NkFont.createSafe(__result);
    }

    /** {@code struct nk_font * nk_font_atlas_add_compressed_base85(struct nk_font_atlas * atlas, char const * data, float height, struct nk_font_config const * config)} */
    public static @Nullable @NativeType("struct nk_font *") NkFont nk_font_atlas_add_compressed_base85(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("char const *") CharSequence data, float height, @Nullable @NativeType("struct nk_font_config const *") NkFontConfig config) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(data, true);
            var dataEncoded = stack.getPointerAddress();
            var __result = $.font_atlas_add_compressed_base85(atlas.address(), dataEncoded, height, memAddressSafe(config));
            return NkFont.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nk_font_atlas_bake ] ---

    /** {@code void const * nk_font_atlas_bake(struct nk_font_atlas * atlas, int * width, int * height, enum nk_font_atlas_format fmt)} */
    public static @Nullable @NativeType("void const *") ByteBuffer nk_font_atlas_bake(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("int *") IntBuffer width, @NativeType("int *") IntBuffer height, @NativeType("enum nk_font_atlas_format") int fmt) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
        }
        var __result = $.font_atlas_bake(atlas.address(), memAddress(width), memAddress(height), fmt);
        return memByteBufferSafe(__result, width.get(width.position()) * height.get(height.position()) * (fmt == NK_FONT_ATLAS_RGBA32 ? 4 : 1));
    }

    // --- [ nk_font_atlas_end ] ---

    /** {@code void nk_font_atlas_end(struct nk_font_atlas * atlas, nk_handle tex, struct nk_draw_null_texture * tex_null)} */
    public static void nnk_font_atlas_end(long atlas, long tex, long tex_null) {
        $.font_atlas_end(atlas, NkHandle.$.ofAddress(tex), tex_null);
    }

    /** {@code void nk_font_atlas_end(struct nk_font_atlas * atlas, nk_handle tex, struct nk_draw_null_texture * tex_null)} */
    public static void nk_font_atlas_end(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas, @NativeType("nk_handle") NkHandle tex, @Nullable @NativeType("struct nk_draw_null_texture *") NkDrawNullTexture tex_null) {
        nnk_font_atlas_end(atlas.address(), tex.address(), memAddressSafe(tex_null));
    }

    // --- [ nk_font_find_glyph ] ---

    /** {@code struct nk_font_glyph const * nk_font_find_glyph(struct nk_font const * font, nk_rune unicode)} */
    public static @Nullable @NativeType("struct nk_font_glyph const *") NkFontGlyph nk_font_find_glyph(@NativeType("struct nk_font const *") NkFont font, @NativeType("nk_rune") int unicode) {
        var __result = $.font_find_glyph(font.address(), unicode);
        return NkFontGlyph.createSafe(__result);
    }

    // --- [ nk_font_atlas_cleanup ] ---

    /** {@code void nk_font_atlas_cleanup(struct nk_font_atlas * atlas)} */
    public static void nk_font_atlas_cleanup(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas) {
        $.font_atlas_cleanup(atlas.address());
    }

    // --- [ nk_font_atlas_clear ] ---

    /** {@code void nk_font_atlas_clear(struct nk_font_atlas * atlas)} */
    public static void nk_font_atlas_clear(@NativeType("struct nk_font_atlas *") NkFontAtlas atlas) {
        $.font_atlas_clear(atlas.address());
    }

}