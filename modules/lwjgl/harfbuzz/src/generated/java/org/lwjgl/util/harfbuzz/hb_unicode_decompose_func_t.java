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

/** Callback function: {@link #invoke hb_unicode_decompose_func_t} */
@FunctionalInterface
@NativeType("hb_unicode_decompose_func_t")
public interface hb_unicode_decompose_func_t extends Callback {

    UpcallBinder<hb_unicode_decompose_func_t> $ = ffmUpcall(hb_unicode_decompose_func_t.class, HarfBuzz.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<hb_unicode_decompose_func_t> binder() { return $; }

    /** Creates a {@code hb_unicode_decompose_func_t} instance from the specified function pointer. */
    static hb_unicode_decompose_func_t create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable hb_unicode_decompose_func_t createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code hb_unicode_decompose_func_t} instance that delegates to the specified callback. */
    static hb_unicode_decompose_func_t create(hb_unicode_decompose_func_t instance) { return $.container(instance, instance.address()); }

    /** {@code hb_bool_t (* hb_unicode_decompose_func_t) (hb_unicode_funcs_t * ufuncs, hb_codepoint_t ab, hb_codepoint_t * a, hb_codepoint_t * b, void * user_data)} */
    @NativeType("hb_bool_t") int invoke(@FFMPointer @NativeType("hb_unicode_funcs_t *") long ufuncs, @NativeType("hb_codepoint_t") int ab, @FFMPointer @NativeType("hb_codepoint_t *") long a, @FFMPointer @NativeType("hb_codepoint_t *") long b, @FFMPointer @NativeType("void *") long user_data);

}