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

/** Callback function: {@link #invoke hb_font_get_glyph_advances_func_t} */
@FunctionalInterface
@NativeType("hb_font_get_glyph_advances_func_t")
public interface hb_font_get_glyph_advances_func_t extends Callback {

    UpcallBinder<hb_font_get_glyph_advances_func_t> $ = ffmUpcall(hb_font_get_glyph_advances_func_t.class, HarfBuzz.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<hb_font_get_glyph_advances_func_t> binder() { return $; }

    /** Creates a {@code hb_font_get_glyph_advances_func_t} instance from the specified function pointer. */
    static hb_font_get_glyph_advances_func_t create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable hb_font_get_glyph_advances_func_t createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code hb_font_get_glyph_advances_func_t} instance that delegates to the specified callback. */
    static hb_font_get_glyph_advances_func_t create(hb_font_get_glyph_advances_func_t instance) { return $.container(instance, instance.address()); }

    /** {@code void (* hb_font_get_glyph_advances_func_t) (hb_font_t * font, void * font_data, unsigned int count, hb_codepoint_t const * first_glyph, unsigned int glyph_stride, hb_position_t * first_advance, unsigned int advance_stride, void * user_data)} */
    void invoke(@FFMPointer @NativeType("hb_font_t *") long font, @FFMPointer @NativeType("void *") long font_data, @NativeType("unsigned int") int count, @FFMPointer @NativeType("hb_codepoint_t const *") long first_glyph, @NativeType("unsigned int") int glyph_stride, @FFMPointer @NativeType("hb_position_t *") long first_advance, @NativeType("unsigned int") int advance_stride, @FFMPointer @NativeType("void *") long user_data);

}