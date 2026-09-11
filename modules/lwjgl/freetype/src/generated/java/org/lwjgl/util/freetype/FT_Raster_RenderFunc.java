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

/** Callback function: {@link #invoke FT_Raster_RenderFunc} */
@FunctionalInterface
@NativeType("FT_Raster_RenderFunc")
public interface FT_Raster_RenderFunc extends Callback {

    UpcallBinder<FT_Raster_RenderFunc> $ = ffmUpcall(FT_Raster_RenderFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Raster_RenderFunc> binder() { return $; }

    /** Creates a {@code FT_Raster_RenderFunc} instance from the specified function pointer. */
    static FT_Raster_RenderFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Raster_RenderFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Raster_RenderFunc} instance that delegates to the specified callback. */
    static FT_Raster_RenderFunc create(FT_Raster_RenderFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* FT_Raster_RenderFunc) (FT_Raster raster, FT_Raster_Params const * params)} */
    int invoke(@FFMPointer @NativeType("FT_Raster") long raster, @FFMPointer @NativeType("FT_Raster_Params const *") long params);

}