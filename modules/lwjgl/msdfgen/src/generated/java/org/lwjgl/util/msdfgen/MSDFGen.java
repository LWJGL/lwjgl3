/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.msdfgen;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class MSDFGen {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary MSDFGEN = Library.loadNative(MSDFGen.class, "org.lwjgl.msdfgen", Configuration.MSDFGEN_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_msdfgen")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(MSDFGEN, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("msdf_")
    public interface Binding {
        int bitmap_alloc(int type, int width, int height, @FFMPointer long bitmap);
        int bitmap_get_channel_count(@FFMPointer long bitmap, @FFMPointer long channel_count);
        int bitmap_get_pixels(@FFMPointer long bitmap, @FFMPointer long pixels);
        int bitmap_get_byte_size(@FFMPointer long bitmap, @FFMPointer long size);
        void bitmap_free(@FFMNullable @FFMPointer long bitmap);
        int shape_alloc(@FFMPointer long shape);
        int shape_get_bounds(@FFMPointer long shape, @FFMPointer long bounds);
        int shape_add_contour(@FFMPointer long shape, @FFMPointer long contour);
        int shape_remove_contour(@FFMPointer long shape, @FFMPointer long contour);
        int shape_get_contour_count(@FFMPointer long shape, @FFMPointer long size);
        int shape_get_contour(@FFMPointer long shape, long index, @FFMPointer long contour);
        int shape_get_edge_count(@FFMPointer long shape, @FFMPointer long count);
        int shape_get_y_axis_orientation(@FFMPointer long shape, @FFMPointer long yAxisOrientation);
        int shape_set_y_axis_orientation(@FFMPointer long shape, int yAxisOrientation);
        int shape_normalize(@FFMPointer long shape);
        int shape_validate(@FFMPointer long shape, @FFMPointer long result);
        int shape_bound(@FFMPointer long shape, @FFMPointer long bounds);
        int shape_bound_miters(@FFMPointer long shape, @FFMPointer long bounds, double border, double miter_limit, int polarity);
        int shape_orient_contours(@FFMPointer long shape);
        int shape_edge_colors_simple(@FFMPointer long shape, double angle_threshold);
        int shape_edge_colors_ink_trap(@FFMPointer long shape, double angle_threshold);
        int shape_edge_colors_by_distance(@FFMPointer long shape, double angle_threshold);
        int shape_one_shot_distance(@FFMPointer long shape, @FFMPointer long origin, @FFMPointer long distance);
        void shape_free(@FFMNullable @FFMPointer long shape);
        int contour_alloc(@FFMPointer long contour);
        int contour_add_edge(@FFMPointer long contour, @FFMPointer long segment);
        int contour_remove_edge(@FFMPointer long contour, @FFMPointer long segment);
        int contour_get_edge_count(@FFMPointer long contour, @FFMPointer long count);
        int contour_get_edge(@FFMPointer long contour, long index, @FFMPointer long segment);
        int contour_bound(@FFMPointer long contour, @FFMPointer long bounds);
        int contour_bound_miters(@FFMPointer long contour, @FFMPointer long bounds, double border, double miter_limit, int polarity);
        int contour_get_winding(@FFMPointer long contour, @FFMPointer long winding);
        int contour_reverse(@FFMPointer long contour);
        void contour_free(@FFMNullable @FFMPointer long contour);
        int segment_alloc(int type, @FFMPointer long segment);
        int segment_get_type(@FFMPointer long segment, @FFMPointer long type);
        int segment_get_point_count(@FFMPointer long segment, @FFMPointer long count);
        int segment_get_point(@FFMPointer long segment, long index, @FFMPointer long point);
        int segment_set_point(@FFMPointer long segment, long index, @FFMPointer long point);
        int segment_get_color(@FFMPointer long segment, @FFMPointer long color);
        int segment_set_color(@FFMPointer long segment, int color);
        int segment_get_direction(@FFMPointer long segment, double param, @FFMPointer long direction);
        int segment_get_direction_change(@FFMPointer long segment, double param, @FFMPointer long direction_change);
        int segment_point(@FFMPointer long segment, double param, @FFMPointer long point);
        int segment_bound(@FFMPointer long segment, @FFMPointer long bounds);
        int segment_move_start_point(@FFMPointer long segment, @FFMPointer long point);
        int segment_move_end_point(@FFMPointer long segment, @FFMPointer long point);
        void segment_free(@FFMNullable @FFMPointer long segment);
        int error_correction(@FFMPointer long bitmap, @FFMPointer long shape, @FFMPointer long transform);
        int error_correction_fast_distance(@FFMPointer long bitmap, @FFMPointer long transform);
        int error_correction_fast_edge(@FFMPointer long bitmap, @FFMPointer long transform);
        int generate_sdf(@FFMPointer long output, @FFMPointer long shape, @FFMPointer long transform);
        int generate_psdf(@FFMPointer long output, @FFMPointer long shape, @FFMPointer long transform);
        int generate_msdf(@FFMPointer long output, @FFMPointer long shape, @FFMPointer long transform);
        int generate_mtsdf(@FFMPointer long output, @FFMPointer long shape, @FFMPointer long transform);
        int generate_sdf_with_config(@FFMPointer long output, @FFMPointer long shape, @FFMPointer long transform, @FFMPointer long config);
        int generate_psdf_with_config(@FFMPointer long output, @FFMPointer long shape, @FFMPointer long transform, @FFMPointer long config);
        int generate_msdf_with_config(@FFMPointer long output, @FFMPointer long shape, @FFMPointer long transform, @FFMPointer long config);
        int generate_mtsdf_with_config(@FFMPointer long output, @FFMPointer long shape, @FFMPointer long transform, @FFMPointer long config);
        int render_sdf(@FFMPointer long output, @FFMPointer long sdf);
    }

    /** Returns the msdfgen {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return MSDFGEN;
    }

    public static final int MSDF_FALSE = 0;

    public static final int MSDF_TRUE = 1;

    public static final int
        MSDF_SUCCESS           = 0,
        MSDF_ERR_FAILED        = 1,
        MSDF_ERR_INVALID_ARG   = 2,
        MSDF_ERR_INVALID_TYPE  = 3,
        MSDF_ERR_INVALID_SIZE  = 4,
        MSDF_ERR_INVALID_INDEX = 5;

    public static final int
        MSDF_BITMAP_TYPE_SDF   = 0,
        MSDF_BITMAP_TYPE_PSDF  = 1,
        MSDF_BITMAP_TYPE_MSDF  = 2,
        MSDF_BITMAP_TYPE_MTSDF = 3;

    public static final int
        MSDF_SEGMENT_TYPE_LINEAR    = 0,
        MSDF_SEGMENT_TYPE_QUADRATIC = 1,
        MSDF_SEGMENT_TYPE_CUBIC     = 2;

    public static final int
        MSDF_EDGE_COLOR_BLACK   = 0,
        MSDF_EDGE_COLOR_RED     = 1,
        MSDF_EDGE_COLOR_GREEN   = 2,
        MSDF_EDGE_COLOR_YELLOW  = 3,
        MSDF_EDGE_COLOR_BLUE    = 4,
        MSDF_EDGE_COLOR_MAGENTA = 5,
        MSDF_EDGE_COLOR_CYAN    = 6,
        MSDF_EDGE_COLOR_WHITE   = 7;

    public static final int
        MSDF_ORIENTATION_Y_UPWARD   = 0,
        MSDF_ORIENTATION_Y_DOWNWARD = 1;

    public static final int
        MSDF_ERROR_CORRECTION_MODE_DISABLED       = 0,
        MSDF_ERROR_CORRECTION_MODE_INDISCRIMINATE = 1,
        MSDF_ERROR_CORRECTION_MODE_EDGE_PRIORITY  = 2,
        MSDF_ERROR_CORRECTION_MODE_EDGE_ONLY      = 3;

    public static final int
        MSDF_DISTANCE_CHECK_MODE_NONE    = 0,
        MSDF_DISTANCE_CHECK_MODE_AT_EDGE = 1,
        MSDF_DISTANCE_CHECK_MODE_ALWAYS  = 2;

    protected MSDFGen() {
        throw new UnsupportedOperationException();
    }

    // --- [ msdf_bitmap_alloc ] ---

    /** {@code int msdf_bitmap_alloc(int type, int width, int height, struct msdf_bitmap * bitmap)} */
    public static int msdf_bitmap_alloc(int type, int width, int height, @NativeType("struct msdf_bitmap *") MSDFGenBitmap bitmap) {
        return $.bitmap_alloc(type, width, height, bitmap.address());
    }

    // --- [ msdf_bitmap_get_channel_count ] ---

    /** {@code int msdf_bitmap_get_channel_count(struct msdf_bitmap const * bitmap, int * channel_count)} */
    public static int nmsdf_bitmap_get_channel_count(long bitmap, long channel_count) {
        if (CHECKS) {
            MSDFGenBitmap.validate(bitmap);
        }
        return $.bitmap_get_channel_count(bitmap, channel_count);
    }

    /** {@code int msdf_bitmap_get_channel_count(struct msdf_bitmap const * bitmap, int * channel_count)} */
    public static int msdf_bitmap_get_channel_count(@NativeType("struct msdf_bitmap const *") MSDFGenBitmap bitmap, @NativeType("int *") IntBuffer channel_count) {
        if (CHECKS) {
            check(channel_count, 1);
        }
        return nmsdf_bitmap_get_channel_count(bitmap.address(), memAddress(channel_count));
    }

    // --- [ msdf_bitmap_get_pixels ] ---

    /** {@code int msdf_bitmap_get_pixels(struct msdf_bitmap const * bitmap, void ** pixels)} */
    public static int nmsdf_bitmap_get_pixels(long bitmap, long pixels) {
        if (CHECKS) {
            MSDFGenBitmap.validate(bitmap);
        }
        return $.bitmap_get_pixels(bitmap, pixels);
    }

    /** {@code int msdf_bitmap_get_pixels(struct msdf_bitmap const * bitmap, void ** pixels)} */
    public static int msdf_bitmap_get_pixels(@NativeType("struct msdf_bitmap const *") MSDFGenBitmap bitmap, @NativeType("void **") PointerBuffer pixels) {
        if (CHECKS) {
            check(pixels, 1);
        }
        return nmsdf_bitmap_get_pixels(bitmap.address(), memAddress(pixels));
    }

    // --- [ msdf_bitmap_get_byte_size ] ---

    /** {@code int msdf_bitmap_get_byte_size(struct msdf_bitmap const * bitmap, size_t * size)} */
    public static int nmsdf_bitmap_get_byte_size(long bitmap, long size) {
        if (CHECKS) {
            MSDFGenBitmap.validate(bitmap);
        }
        return $.bitmap_get_byte_size(bitmap, size);
    }

    /** {@code int msdf_bitmap_get_byte_size(struct msdf_bitmap const * bitmap, size_t * size)} */
    public static int msdf_bitmap_get_byte_size(@NativeType("struct msdf_bitmap const *") MSDFGenBitmap bitmap, @NativeType("size_t *") PointerBuffer size) {
        if (CHECKS) {
            check(size, 1);
        }
        return nmsdf_bitmap_get_byte_size(bitmap.address(), memAddress(size));
    }

    // --- [ msdf_bitmap_free ] ---

    /** {@code void msdf_bitmap_free(struct msdf_bitmap * bitmap)} */
    public static void msdf_bitmap_free(@Nullable @NativeType("struct msdf_bitmap *") MSDFGenBitmap bitmap) {
        $.bitmap_free(memAddressSafe(bitmap));
    }

    // --- [ msdf_shape_alloc ] ---

    /** {@code int msdf_shape_alloc(msdf_shape_handle * shape)} */
    public static int msdf_shape_alloc(@NativeType("msdf_shape_handle *") PointerBuffer shape) {
        if (CHECKS) {
            check(shape, 1);
        }
        return $.shape_alloc(memAddress(shape));
    }

    // --- [ msdf_shape_get_bounds ] ---

    /** {@code int msdf_shape_get_bounds(msdf_shape_const_handle shape, struct msdf_bounds * bounds)} */
    public static int msdf_shape_get_bounds(@NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_bounds *") MSDFGenBounds bounds) {
        return $.shape_get_bounds(shape, bounds.address());
    }

    // --- [ msdf_shape_add_contour ] ---

    /** {@code int msdf_shape_add_contour(msdf_shape_handle shape, msdf_contour_const_handle * contour)} */
    public static int msdf_shape_add_contour(@NativeType("msdf_shape_handle") long shape, @NativeType("msdf_contour_const_handle *") PointerBuffer contour) {
        if (CHECKS) {
            check(contour, 1);
        }
        return $.shape_add_contour(shape, memAddress(contour));
    }

    // --- [ msdf_shape_remove_contour ] ---

    /** {@code int msdf_shape_remove_contour(msdf_shape_handle shape, msdf_contour_const_handle contour)} */
    public static int msdf_shape_remove_contour(@NativeType("msdf_shape_handle") long shape, @NativeType("msdf_contour_const_handle") long contour) {
        return $.shape_remove_contour(shape, contour);
    }

    // --- [ msdf_shape_get_contour_count ] ---

    /** {@code int msdf_shape_get_contour_count(msdf_shape_const_handle shape, size_t * size)} */
    public static int msdf_shape_get_contour_count(@NativeType("msdf_shape_const_handle") long shape, @NativeType("size_t *") PointerBuffer size) {
        if (CHECKS) {
            check(size, 1);
        }
        return $.shape_get_contour_count(shape, memAddress(size));
    }

    // --- [ msdf_shape_get_contour ] ---

    /** {@code int msdf_shape_get_contour(msdf_shape_const_handle shape, size_t index, msdf_contour_const_handle * contour)} */
    public static int msdf_shape_get_contour(@NativeType("msdf_shape_const_handle") long shape, @NativeType("size_t") long index, @NativeType("msdf_contour_const_handle *") PointerBuffer contour) {
        if (CHECKS) {
            check(contour, 1);
        }
        return $.shape_get_contour(shape, index, memAddress(contour));
    }

    // --- [ msdf_shape_get_edge_count ] ---

    /** {@code int msdf_shape_get_edge_count(msdf_shape_const_handle shape, size_t * count)} */
    public static int msdf_shape_get_edge_count(@NativeType("msdf_shape_const_handle") long shape, @NativeType("size_t *") PointerBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.shape_get_edge_count(shape, memAddress(count));
    }

    // --- [ msdf_shape_get_y_axis_orientation ] ---

    /** {@code int msdf_shape_get_y_axis_orientation(msdf_shape_const_handle shape, int * yAxisOrientation)} */
    public static int msdf_shape_get_y_axis_orientation(@NativeType("msdf_shape_const_handle") long shape, @NativeType("int *") IntBuffer yAxisOrientation) {
        if (CHECKS) {
            check(yAxisOrientation, 1);
        }
        return $.shape_get_y_axis_orientation(shape, memAddress(yAxisOrientation));
    }

    // --- [ msdf_shape_set_y_axis_orientation ] ---

    /** {@code int msdf_shape_set_y_axis_orientation(msdf_shape_handle shape, int yAxisOrientation)} */
    public static int msdf_shape_set_y_axis_orientation(@NativeType("msdf_shape_handle") long shape, int yAxisOrientation) {
        return $.shape_set_y_axis_orientation(shape, yAxisOrientation);
    }

    // --- [ msdf_shape_normalize ] ---

    /** {@code int msdf_shape_normalize(msdf_shape_handle shape)} */
    public static int msdf_shape_normalize(@NativeType("msdf_shape_handle") long shape) {
        return $.shape_normalize(shape);
    }

    // --- [ msdf_shape_validate ] ---

    /** {@code int msdf_shape_validate(msdf_shape_handle shape, int * result)} */
    public static int msdf_shape_validate(@NativeType("msdf_shape_handle") long shape, @NativeType("int *") IntBuffer result) {
        if (CHECKS) {
            check(result, 1);
        }
        return $.shape_validate(shape, memAddress(result));
    }

    // --- [ msdf_shape_bound ] ---

    /** {@code int msdf_shape_bound(msdf_shape_const_handle shape, struct msdf_bounds * bounds)} */
    public static int msdf_shape_bound(@NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_bounds *") MSDFGenBounds bounds) {
        return $.shape_bound(shape, bounds.address());
    }

    // --- [ msdf_shape_bound_miters ] ---

    /** {@code int msdf_shape_bound_miters(msdf_shape_const_handle shape, struct msdf_bounds * bounds, double border, double miter_limit, int polarity)} */
    public static int msdf_shape_bound_miters(@NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_bounds *") MSDFGenBounds bounds, double border, double miter_limit, int polarity) {
        return $.shape_bound_miters(shape, bounds.address(), border, miter_limit, polarity);
    }

    // --- [ msdf_shape_orient_contours ] ---

    /** {@code int msdf_shape_orient_contours(msdf_shape_handle shape)} */
    public static int msdf_shape_orient_contours(@NativeType("msdf_shape_handle") long shape) {
        return $.shape_orient_contours(shape);
    }

    // --- [ msdf_shape_edge_colors_simple ] ---

    /** {@code int msdf_shape_edge_colors_simple(msdf_shape_handle shape, double angle_threshold)} */
    public static int msdf_shape_edge_colors_simple(@NativeType("msdf_shape_handle") long shape, double angle_threshold) {
        return $.shape_edge_colors_simple(shape, angle_threshold);
    }

    // --- [ msdf_shape_edge_colors_ink_trap ] ---

    /** {@code int msdf_shape_edge_colors_ink_trap(msdf_shape_handle shape, double angle_threshold)} */
    public static int msdf_shape_edge_colors_ink_trap(@NativeType("msdf_shape_handle") long shape, double angle_threshold) {
        return $.shape_edge_colors_ink_trap(shape, angle_threshold);
    }

    // --- [ msdf_shape_edge_colors_by_distance ] ---

    /** {@code int msdf_shape_edge_colors_by_distance(msdf_shape_handle shape, double angle_threshold)} */
    public static int msdf_shape_edge_colors_by_distance(@NativeType("msdf_shape_handle") long shape, double angle_threshold) {
        return $.shape_edge_colors_by_distance(shape, angle_threshold);
    }

    // --- [ msdf_shape_one_shot_distance ] ---

    /** {@code int msdf_shape_one_shot_distance(msdf_shape_const_handle shape, struct msdf_vector2 const * origin, double * distance)} */
    public static int msdf_shape_one_shot_distance(@NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_vector2 const *") MSDFGenVector2 origin, @NativeType("double *") DoubleBuffer distance) {
        if (CHECKS) {
            check(distance, 1);
        }
        return $.shape_one_shot_distance(shape, origin.address(), memAddress(distance));
    }

    // --- [ msdf_shape_free ] ---

    /** {@code void msdf_shape_free(msdf_shape_handle shape)} */
    public static void msdf_shape_free(@NativeType("msdf_shape_handle") long shape) {
        $.shape_free(shape);
    }

    // --- [ msdf_contour_alloc ] ---

    /** {@code int msdf_contour_alloc(msdf_contour_handle * contour)} */
    public static int msdf_contour_alloc(@NativeType("msdf_contour_handle *") PointerBuffer contour) {
        if (CHECKS) {
            check(contour, 1);
        }
        return $.contour_alloc(memAddress(contour));
    }

    // --- [ msdf_contour_add_edge ] ---

    /** {@code int msdf_contour_add_edge(msdf_contour_handle contour, msdf_segment_handle segment)} */
    public static int msdf_contour_add_edge(@NativeType("msdf_contour_handle") long contour, @NativeType("msdf_segment_handle") long segment) {
        return $.contour_add_edge(contour, segment);
    }

    // --- [ msdf_contour_remove_edge ] ---

    /** {@code int msdf_contour_remove_edge(msdf_contour_handle contour, msdf_segment_handle segment)} */
    public static int msdf_contour_remove_edge(@NativeType("msdf_contour_handle") long contour, @NativeType("msdf_segment_handle") long segment) {
        return $.contour_remove_edge(contour, segment);
    }

    // --- [ msdf_contour_get_edge_count ] ---

    /** {@code int msdf_contour_get_edge_count(msdf_contour_const_handle contour, size_t * count)} */
    public static int msdf_contour_get_edge_count(@NativeType("msdf_contour_const_handle") long contour, @NativeType("size_t *") PointerBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.contour_get_edge_count(contour, memAddress(count));
    }

    // --- [ msdf_contour_get_edge ] ---

    /** {@code int msdf_contour_get_edge(msdf_contour_const_handle contour, size_t index, msdf_segment_const_handle * segment)} */
    public static int msdf_contour_get_edge(@NativeType("msdf_contour_const_handle") long contour, @NativeType("size_t") long index, @NativeType("msdf_segment_const_handle *") PointerBuffer segment) {
        if (CHECKS) {
            check(segment, 1);
        }
        return $.contour_get_edge(contour, index, memAddress(segment));
    }

    // --- [ msdf_contour_bound ] ---

    /** {@code int msdf_contour_bound(msdf_contour_const_handle contour, struct msdf_bounds * bounds)} */
    public static int msdf_contour_bound(@NativeType("msdf_contour_const_handle") long contour, @NativeType("struct msdf_bounds *") MSDFGenBounds bounds) {
        return $.contour_bound(contour, bounds.address());
    }

    // --- [ msdf_contour_bound_miters ] ---

    /** {@code int msdf_contour_bound_miters(msdf_contour_const_handle contour, struct msdf_bounds * bounds, double border, double miter_limit, int polarity)} */
    public static int msdf_contour_bound_miters(@NativeType("msdf_contour_const_handle") long contour, @NativeType("struct msdf_bounds *") MSDFGenBounds bounds, double border, double miter_limit, int polarity) {
        return $.contour_bound_miters(contour, bounds.address(), border, miter_limit, polarity);
    }

    // --- [ msdf_contour_get_winding ] ---

    /** {@code int msdf_contour_get_winding(msdf_contour_const_handle contour, int * winding)} */
    public static int msdf_contour_get_winding(@NativeType("msdf_contour_const_handle") long contour, @NativeType("int *") IntBuffer winding) {
        if (CHECKS) {
            check(winding, 1);
        }
        return $.contour_get_winding(contour, memAddress(winding));
    }

    // --- [ msdf_contour_reverse ] ---

    /** {@code int msdf_contour_reverse(msdf_contour_handle contour)} */
    public static int msdf_contour_reverse(@NativeType("msdf_contour_handle") long contour) {
        return $.contour_reverse(contour);
    }

    // --- [ msdf_contour_free ] ---

    /** {@code void msdf_contour_free(msdf_contour_handle contour)} */
    public static void msdf_contour_free(@NativeType("msdf_contour_handle") long contour) {
        $.contour_free(contour);
    }

    // --- [ msdf_segment_alloc ] ---

    /** {@code int msdf_segment_alloc(int type, msdf_segment_handle * segment)} */
    public static int msdf_segment_alloc(int type, @NativeType("msdf_segment_handle *") PointerBuffer segment) {
        if (CHECKS) {
            check(segment, 1);
        }
        return $.segment_alloc(type, memAddress(segment));
    }

    // --- [ msdf_segment_get_type ] ---

    /** {@code int msdf_segment_get_type(msdf_segment_const_handle segment, int * type)} */
    public static int msdf_segment_get_type(@NativeType("msdf_segment_const_handle") long segment, @NativeType("int *") IntBuffer type) {
        if (CHECKS) {
            check(type, 1);
        }
        return $.segment_get_type(segment, memAddress(type));
    }

    // --- [ msdf_segment_get_point_count ] ---

    /** {@code int msdf_segment_get_point_count(msdf_segment_const_handle segment, size_t * count)} */
    public static int msdf_segment_get_point_count(@NativeType("msdf_segment_const_handle") long segment, @NativeType("size_t *") PointerBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.segment_get_point_count(segment, memAddress(count));
    }

    // --- [ msdf_segment_get_point ] ---

    /** {@code int msdf_segment_get_point(msdf_segment_const_handle segment, size_t index, struct msdf_vector2 * point)} */
    public static int msdf_segment_get_point(@NativeType("msdf_segment_const_handle") long segment, @NativeType("size_t") long index, @NativeType("struct msdf_vector2 *") MSDFGenVector2 point) {
        return $.segment_get_point(segment, index, point.address());
    }

    // --- [ msdf_segment_set_point ] ---

    /** {@code int msdf_segment_set_point(msdf_segment_handle segment, size_t index, struct msdf_vector2 const * point)} */
    public static int msdf_segment_set_point(@NativeType("msdf_segment_handle") long segment, @NativeType("size_t") long index, @NativeType("struct msdf_vector2 const *") MSDFGenVector2 point) {
        return $.segment_set_point(segment, index, point.address());
    }

    // --- [ msdf_segment_get_color ] ---

    /** {@code int msdf_segment_get_color(msdf_segment_const_handle segment, int * color)} */
    public static int msdf_segment_get_color(@NativeType("msdf_segment_const_handle") long segment, @NativeType("int *") IntBuffer color) {
        if (CHECKS) {
            check(color, 1);
        }
        return $.segment_get_color(segment, memAddress(color));
    }

    // --- [ msdf_segment_set_color ] ---

    /** {@code int msdf_segment_set_color(msdf_segment_handle segment, int color)} */
    public static int msdf_segment_set_color(@NativeType("msdf_segment_handle") long segment, int color) {
        return $.segment_set_color(segment, color);
    }

    // --- [ msdf_segment_get_direction ] ---

    /** {@code int msdf_segment_get_direction(msdf_segment_const_handle segment, double param, struct msdf_vector2 * direction)} */
    public static int msdf_segment_get_direction(@NativeType("msdf_segment_const_handle") long segment, double param, @NativeType("struct msdf_vector2 *") MSDFGenVector2 direction) {
        return $.segment_get_direction(segment, param, direction.address());
    }

    // --- [ msdf_segment_get_direction_change ] ---

    /** {@code int msdf_segment_get_direction_change(msdf_segment_const_handle segment, double param, struct msdf_vector2 * direction_change)} */
    public static int msdf_segment_get_direction_change(@NativeType("msdf_segment_const_handle") long segment, double param, @NativeType("struct msdf_vector2 *") MSDFGenVector2 direction_change) {
        return $.segment_get_direction_change(segment, param, direction_change.address());
    }

    // --- [ msdf_segment_point ] ---

    /** {@code int msdf_segment_point(msdf_segment_const_handle segment, double param, struct msdf_vector2 * point)} */
    public static int msdf_segment_point(@NativeType("msdf_segment_const_handle") long segment, double param, @NativeType("struct msdf_vector2 *") MSDFGenVector2 point) {
        return $.segment_point(segment, param, point.address());
    }

    // --- [ msdf_segment_bound ] ---

    /** {@code int msdf_segment_bound(msdf_segment_const_handle segment, struct msdf_bounds * bounds)} */
    public static int msdf_segment_bound(@NativeType("msdf_segment_const_handle") long segment, @NativeType("struct msdf_bounds *") MSDFGenBounds bounds) {
        return $.segment_bound(segment, bounds.address());
    }

    // --- [ msdf_segment_move_start_point ] ---

    /** {@code int msdf_segment_move_start_point(msdf_segment_handle segment, struct msdf_vector2 const * point)} */
    public static int msdf_segment_move_start_point(@NativeType("msdf_segment_handle") long segment, @NativeType("struct msdf_vector2 const *") MSDFGenVector2 point) {
        return $.segment_move_start_point(segment, point.address());
    }

    // --- [ msdf_segment_move_end_point ] ---

    /** {@code int msdf_segment_move_end_point(msdf_segment_handle segment, struct msdf_vector2 const * point)} */
    public static int msdf_segment_move_end_point(@NativeType("msdf_segment_handle") long segment, @NativeType("struct msdf_vector2 const *") MSDFGenVector2 point) {
        return $.segment_move_end_point(segment, point.address());
    }

    // --- [ msdf_segment_free ] ---

    /** {@code void msdf_segment_free(msdf_segment_handle segment)} */
    public static void msdf_segment_free(@NativeType("msdf_segment_handle") long segment) {
        $.segment_free(segment);
    }

    // --- [ msdf_error_correction ] ---

    /** {@code int msdf_error_correction(struct msdf_bitmap * bitmap, msdf_shape_const_handle shape, struct msdf_transform const * transform)} */
    public static int msdf_error_correction(@NativeType("struct msdf_bitmap *") MSDFGenBitmap bitmap, @NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_transform const *") MSDFGenTransform transform) {
        return $.error_correction(bitmap.address(), shape, transform.address());
    }

    // --- [ msdf_error_correction_fast_distance ] ---

    /** {@code int msdf_error_correction_fast_distance(struct msdf_bitmap * bitmap, struct msdf_transform const * transform)} */
    public static int msdf_error_correction_fast_distance(@NativeType("struct msdf_bitmap *") MSDFGenBitmap bitmap, @NativeType("struct msdf_transform const *") MSDFGenTransform transform) {
        return $.error_correction_fast_distance(bitmap.address(), transform.address());
    }

    // --- [ msdf_error_correction_fast_edge ] ---

    /** {@code int msdf_error_correction_fast_edge(struct msdf_bitmap * bitmap, struct msdf_transform const * transform)} */
    public static int msdf_error_correction_fast_edge(@NativeType("struct msdf_bitmap *") MSDFGenBitmap bitmap, @NativeType("struct msdf_transform const *") MSDFGenTransform transform) {
        return $.error_correction_fast_edge(bitmap.address(), transform.address());
    }

    // --- [ msdf_generate_sdf ] ---

    /** {@code int msdf_generate_sdf(struct msdf_bitmap * output, msdf_shape_const_handle shape, struct msdf_transform const * transform)} */
    public static int msdf_generate_sdf(@NativeType("struct msdf_bitmap *") MSDFGenBitmap output, @NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_transform const *") MSDFGenTransform transform) {
        return $.generate_sdf(output.address(), shape, transform.address());
    }

    // --- [ msdf_generate_psdf ] ---

    /** {@code int msdf_generate_psdf(struct msdf_bitmap * output, msdf_shape_const_handle shape, struct msdf_transform const * transform)} */
    public static int msdf_generate_psdf(@NativeType("struct msdf_bitmap *") MSDFGenBitmap output, @NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_transform const *") MSDFGenTransform transform) {
        return $.generate_psdf(output.address(), shape, transform.address());
    }

    // --- [ msdf_generate_msdf ] ---

    /** {@code int msdf_generate_msdf(struct msdf_bitmap * output, msdf_shape_const_handle shape, struct msdf_transform const * transform)} */
    public static int msdf_generate_msdf(@NativeType("struct msdf_bitmap *") MSDFGenBitmap output, @NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_transform const *") MSDFGenTransform transform) {
        return $.generate_msdf(output.address(), shape, transform.address());
    }

    // --- [ msdf_generate_mtsdf ] ---

    /** {@code int msdf_generate_mtsdf(struct msdf_bitmap * output, msdf_shape_const_handle shape, struct msdf_transform const * transform)} */
    public static int msdf_generate_mtsdf(@NativeType("struct msdf_bitmap *") MSDFGenBitmap output, @NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_transform const *") MSDFGenTransform transform) {
        return $.generate_mtsdf(output.address(), shape, transform.address());
    }

    // --- [ msdf_generate_sdf_with_config ] ---

    /** {@code int msdf_generate_sdf_with_config(struct msdf_bitmap * output, msdf_shape_const_handle shape, struct msdf_transform const * transform, struct msdf_config const * config)} */
    public static int msdf_generate_sdf_with_config(@NativeType("struct msdf_bitmap *") MSDFGenBitmap output, @NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_transform const *") MSDFGenTransform transform, @NativeType("struct msdf_config const *") MSDFGenConfig config) {
        return $.generate_sdf_with_config(output.address(), shape, transform.address(), config.address());
    }

    // --- [ msdf_generate_psdf_with_config ] ---

    /** {@code int msdf_generate_psdf_with_config(struct msdf_bitmap * output, msdf_shape_const_handle shape, struct msdf_transform const * transform, struct msdf_config const * config)} */
    public static int msdf_generate_psdf_with_config(@NativeType("struct msdf_bitmap *") MSDFGenBitmap output, @NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_transform const *") MSDFGenTransform transform, @NativeType("struct msdf_config const *") MSDFGenConfig config) {
        return $.generate_psdf_with_config(output.address(), shape, transform.address(), config.address());
    }

    // --- [ msdf_generate_msdf_with_config ] ---

    /** {@code int msdf_generate_msdf_with_config(struct msdf_bitmap * output, msdf_shape_const_handle shape, struct msdf_transform const * transform, struct msdf_multichannel_config const * config)} */
    public static int msdf_generate_msdf_with_config(@NativeType("struct msdf_bitmap *") MSDFGenBitmap output, @NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_transform const *") MSDFGenTransform transform, @NativeType("struct msdf_multichannel_config const *") MSDFGenMultichannelConfig config) {
        return $.generate_msdf_with_config(output.address(), shape, transform.address(), config.address());
    }

    // --- [ msdf_generate_mtsdf_with_config ] ---

    /** {@code int msdf_generate_mtsdf_with_config(struct msdf_bitmap * output, msdf_shape_const_handle shape, struct msdf_transform const * transform, struct msdf_multichannel_config const * config)} */
    public static int msdf_generate_mtsdf_with_config(@NativeType("struct msdf_bitmap *") MSDFGenBitmap output, @NativeType("msdf_shape_const_handle") long shape, @NativeType("struct msdf_transform const *") MSDFGenTransform transform, @NativeType("struct msdf_multichannel_config const *") MSDFGenMultichannelConfig config) {
        return $.generate_mtsdf_with_config(output.address(), shape, transform.address(), config.address());
    }

    // --- [ msdf_render_sdf ] ---

    /** {@code int msdf_render_sdf(struct msdf_bitmap * output, struct msdf_bitmap * sdf)} */
    public static int msdf_render_sdf(@NativeType("struct msdf_bitmap *") MSDFGenBitmap output, @NativeType("struct msdf_bitmap *") MSDFGenBitmap sdf) {
        return $.render_sdf(output.address(), sdf.address());
    }

}