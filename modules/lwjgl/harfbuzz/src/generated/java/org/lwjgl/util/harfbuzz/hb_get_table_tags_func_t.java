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

/** Callback function: {@link #invoke hb_get_table_tags_func_t} */
@FunctionalInterface
@NativeType("hb_get_table_tags_func_t")
public interface hb_get_table_tags_func_t extends Callback {

    UpcallBinder<hb_get_table_tags_func_t> $ = ffmUpcall(hb_get_table_tags_func_t.class, HarfBuzz.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<hb_get_table_tags_func_t> binder() { return $; }

    /** Creates a {@code hb_get_table_tags_func_t} instance from the specified function pointer. */
    static hb_get_table_tags_func_t create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable hb_get_table_tags_func_t createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code hb_get_table_tags_func_t} instance that delegates to the specified callback. */
    static hb_get_table_tags_func_t create(hb_get_table_tags_func_t instance) { return $.container(instance, instance.address()); }

    /** {@code unsigned int (* hb_get_table_tags_func_t) (hb_face_t const * face, unsigned int start_offset, unsigned int * table_count, hb_tag_t * table_tags, void * user_data)} */
    @FFMUnsigned @NativeType("unsigned int") int invoke(@FFMPointer @NativeType("hb_face_t const *") long face, @NativeType("unsigned int") int start_offset, @FFMPointer @NativeType("unsigned int *") long table_count, @FFMPointer @NativeType("hb_tag_t *") long table_tags, @FFMPointer @NativeType("void *") long user_data);

}