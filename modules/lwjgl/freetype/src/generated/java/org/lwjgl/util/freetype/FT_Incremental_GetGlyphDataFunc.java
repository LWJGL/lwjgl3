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

/** Callback function: {@link #invoke FT_Incremental_GetGlyphDataFunc} */
@FunctionalInterface
@NativeType("FT_Incremental_GetGlyphDataFunc")
public interface FT_Incremental_GetGlyphDataFunc extends Callback {

    UpcallBinder<FT_Incremental_GetGlyphDataFunc> $ = ffmUpcall(FT_Incremental_GetGlyphDataFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Incremental_GetGlyphDataFunc> binder() { return $; }

    /** Creates a {@code FT_Incremental_GetGlyphDataFunc} instance from the specified function pointer. */
    static FT_Incremental_GetGlyphDataFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Incremental_GetGlyphDataFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Incremental_GetGlyphDataFunc} instance that delegates to the specified callback. */
    static FT_Incremental_GetGlyphDataFunc create(FT_Incremental_GetGlyphDataFunc instance) { return $.container(instance, instance.address()); }

    /** {@code FT_Error (* FT_Incremental_GetGlyphDataFunc) (FT_Incremental incremental, FT_UInt glyph_index, FT_Data * adata)} */
    @NativeType("FT_Error") int invoke(@FFMPointer @NativeType("FT_Incremental") long incremental, @NativeType("FT_UInt") int glyph_index, @FFMPointer @NativeType("FT_Data *") long adata);

}