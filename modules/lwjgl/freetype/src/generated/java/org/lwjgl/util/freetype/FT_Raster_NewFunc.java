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

/** Callback function: {@link #invoke FT_Raster_NewFunc} */
@FunctionalInterface
@NativeType("FT_Raster_NewFunc")
public interface FT_Raster_NewFunc extends Callback {

    UpcallBinder<FT_Raster_NewFunc> $ = ffmUpcall(FT_Raster_NewFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Raster_NewFunc> binder() { return $; }

    /** Creates a {@code FT_Raster_NewFunc} instance from the specified function pointer. */
    static FT_Raster_NewFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Raster_NewFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Raster_NewFunc} instance that delegates to the specified callback. */
    static FT_Raster_NewFunc create(FT_Raster_NewFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* FT_Raster_NewFunc) (void * memory, FT_Raster * raster)} */
    int invoke(@FFMPointer @NativeType("void *") long memory, @FFMPointer @NativeType("FT_Raster *") long raster);

}