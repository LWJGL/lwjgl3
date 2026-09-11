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

/** Callback function: {@link #invoke FT_Raster_DoneFunc} */
@FunctionalInterface
@NativeType("FT_Raster_DoneFunc")
public interface FT_Raster_DoneFunc extends Callback {

    UpcallBinder<FT_Raster_DoneFunc> $ = ffmUpcall(FT_Raster_DoneFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Raster_DoneFunc> binder() { return $; }

    /** Creates a {@code FT_Raster_DoneFunc} instance from the specified function pointer. */
    static FT_Raster_DoneFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Raster_DoneFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Raster_DoneFunc} instance that delegates to the specified callback. */
    static FT_Raster_DoneFunc create(FT_Raster_DoneFunc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FT_Raster_DoneFunc) (FT_Raster raster)} */
    void invoke(@FFMPointer @NativeType("FT_Raster") long raster);

}