/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.freetype;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke FT_Realloc_Func} */
@FunctionalInterface
@NativeType("FT_Realloc_Func")
public interface FT_Realloc_Func extends Callback {

    UpcallBinder<FT_Realloc_Func> $ = ffmUpcall(FT_Realloc_Func.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Realloc_Func> binder() { return $; }

    /** Creates a {@code FT_Realloc_Func} instance from the specified function pointer. */
    static FT_Realloc_Func create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Realloc_Func createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Realloc_Func} instance that delegates to the specified callback. */
    static FT_Realloc_Func create(FT_Realloc_Func instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* FT_Realloc_Func) (FT_Memory memory, long cur_size, long new_size, void * block)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("FT_Memory") long memory, @FFMCLong long cur_size, @FFMCLong long new_size, @FFMPointer @NativeType("void *") long block);

}