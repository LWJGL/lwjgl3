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

/** Callback function: {@link #invoke hb_color_line_get_color_stops_func_t} */
@FunctionalInterface
@NativeType("hb_color_line_get_color_stops_func_t")
public interface hb_color_line_get_color_stops_func_t extends Callback {

    UpcallBinder<hb_color_line_get_color_stops_func_t> $ = ffmUpcall(hb_color_line_get_color_stops_func_t.class, HarfBuzz.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<hb_color_line_get_color_stops_func_t> binder() { return $; }

    /** Creates a {@code hb_color_line_get_color_stops_func_t} instance from the specified function pointer. */
    static hb_color_line_get_color_stops_func_t create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable hb_color_line_get_color_stops_func_t createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code hb_color_line_get_color_stops_func_t} instance that delegates to the specified callback. */
    static hb_color_line_get_color_stops_func_t create(hb_color_line_get_color_stops_func_t instance) { return $.container(instance, instance.address()); }

    /** {@code unsigned int (* hb_color_line_get_color_stops_func_t) (hb_color_line_t * color_line, void * color_line_data, unsigned int start, unsigned int * count, hb_color_stop_t * color_stops, void * user_data)} */
    @FFMUnsigned @NativeType("unsigned int") int invoke(@FFMPointer @NativeType("hb_color_line_t *") long color_line, @FFMPointer @NativeType("void *") long color_line_data, @NativeType("unsigned int") int start, @FFMPointer @NativeType("unsigned int *") long count, @FFMPointer @NativeType("hb_color_stop_t *") long color_stops, @FFMPointer @NativeType("void *") long user_data);

}