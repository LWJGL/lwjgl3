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

/** Callback function: {@link #invoke hb_draw_cubic_to_func_t} */
@FunctionalInterface
@NativeType("hb_draw_cubic_to_func_t")
public interface hb_draw_cubic_to_func_t extends Callback {

    UpcallBinder<hb_draw_cubic_to_func_t> $ = ffmUpcall(hb_draw_cubic_to_func_t.class, HarfBuzz.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<hb_draw_cubic_to_func_t> binder() { return $; }

    /** Creates a {@code hb_draw_cubic_to_func_t} instance from the specified function pointer. */
    static hb_draw_cubic_to_func_t create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable hb_draw_cubic_to_func_t createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code hb_draw_cubic_to_func_t} instance that delegates to the specified callback. */
    static hb_draw_cubic_to_func_t create(hb_draw_cubic_to_func_t instance) { return $.container(instance, instance.address()); }

    /** {@code void (* hb_draw_cubic_to_func_t) (hb_draw_funcs_t * dfuncs, void * draw_data, hb_draw_state_t * st, float control1_x, float control1_y, float control2_x, float control2_y, float to_x, float to_y, void * user_data)} */
    void invoke(@FFMPointer @NativeType("hb_draw_funcs_t *") long dfuncs, @FFMPointer @NativeType("void *") long draw_data, @FFMPointer @NativeType("hb_draw_state_t *") long st, float control1_x, float control1_y, float control2_x, float control2_y, float to_x, float to_y, @FFMPointer @NativeType("void *") long user_data);

}