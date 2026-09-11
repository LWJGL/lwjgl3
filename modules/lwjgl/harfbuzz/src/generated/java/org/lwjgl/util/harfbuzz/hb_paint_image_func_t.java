/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.harfbuzz;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke hb_paint_image_func_t} */
@FunctionalInterface
@NativeType("hb_paint_image_func_t")
public interface hb_paint_image_func_t extends Callback {

    UpcallBinder<hb_paint_image_func_t> $ = ffmUpcall(hb_paint_image_func_t.class, HarfBuzz.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<hb_paint_image_func_t> binder() { return $; }

    /** Creates a {@code hb_paint_image_func_t} instance from the specified function pointer. */
    static hb_paint_image_func_t create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable hb_paint_image_func_t createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code hb_paint_image_func_t} instance that delegates to the specified callback. */
    static hb_paint_image_func_t create(hb_paint_image_func_t instance) { return $.container(instance, instance.address()); }

    /** {@code hb_bool_t (* hb_paint_image_func_t) (hb_paint_funcs_t * funcs, void * paint_data, hb_blob_t * image, unsigned int width, unsigned int height, hb_tag_t format, float slant, hb_glyph_extents_t * extents, void * user_data)} */
    @NativeType("hb_bool_t") int invoke(@FFMPointer @NativeType("hb_paint_funcs_t *") long funcs, @FFMPointer @NativeType("void *") long paint_data, @FFMPointer @NativeType("hb_blob_t *") long image, @NativeType("unsigned int") int width, @NativeType("unsigned int") int height, @NativeType("hb_tag_t") int format, float slant, @FFMPointer @NativeType("hb_glyph_extents_t *") long extents, @FFMPointer @NativeType("void *") long user_data);

}