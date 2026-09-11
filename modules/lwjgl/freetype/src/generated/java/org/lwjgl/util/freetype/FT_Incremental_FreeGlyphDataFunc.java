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

/** Callback function: {@link #invoke FT_Incremental_FreeGlyphDataFunc} */
@FunctionalInterface
@NativeType("FT_Incremental_FreeGlyphDataFunc")
public interface FT_Incremental_FreeGlyphDataFunc extends Callback {

    UpcallBinder<FT_Incremental_FreeGlyphDataFunc> $ = ffmUpcall(FT_Incremental_FreeGlyphDataFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Incremental_FreeGlyphDataFunc> binder() { return $; }

    /** Creates a {@code FT_Incremental_FreeGlyphDataFunc} instance from the specified function pointer. */
    static FT_Incremental_FreeGlyphDataFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Incremental_FreeGlyphDataFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Incremental_FreeGlyphDataFunc} instance that delegates to the specified callback. */
    static FT_Incremental_FreeGlyphDataFunc create(FT_Incremental_FreeGlyphDataFunc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FT_Incremental_FreeGlyphDataFunc) (FT_Incremental incremental, FT_Data * data)} */
    void invoke(@FFMPointer @NativeType("FT_Incremental") long incremental, @FFMPointer @NativeType("FT_Data *") long data);

}