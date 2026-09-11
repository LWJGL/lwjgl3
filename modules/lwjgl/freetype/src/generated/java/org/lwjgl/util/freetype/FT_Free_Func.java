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

/** Callback function: {@link #invoke FT_Free_Func} */
@FunctionalInterface
@NativeType("FT_Free_Func")
public interface FT_Free_Func extends Callback {

    UpcallBinder<FT_Free_Func> $ = ffmUpcall(FT_Free_Func.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Free_Func> binder() { return $; }

    /** Creates a {@code FT_Free_Func} instance from the specified function pointer. */
    static FT_Free_Func create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Free_Func createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Free_Func} instance that delegates to the specified callback. */
    static FT_Free_Func create(FT_Free_Func instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FT_Free_Func) (FT_Memory memory, void * block)} */
    void invoke(@FFMPointer @NativeType("FT_Memory") long memory, @FFMPointer @NativeType("void *") long block);

}