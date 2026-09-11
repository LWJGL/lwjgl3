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

/** Callback function: {@link #invoke FT_Raster_SetModeFunc} */
@FunctionalInterface
@NativeType("FT_Raster_SetModeFunc")
public interface FT_Raster_SetModeFunc extends Callback {

    UpcallBinder<FT_Raster_SetModeFunc> $ = ffmUpcall(FT_Raster_SetModeFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Raster_SetModeFunc> binder() { return $; }

    /** Creates a {@code FT_Raster_SetModeFunc} instance from the specified function pointer. */
    static FT_Raster_SetModeFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Raster_SetModeFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Raster_SetModeFunc} instance that delegates to the specified callback. */
    static FT_Raster_SetModeFunc create(FT_Raster_SetModeFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* FT_Raster_SetModeFunc) (FT_Raster raster, unsigned long mode, void * args)} */
    int invoke(@FFMPointer @NativeType("FT_Raster") long raster, @FFMCLong @FFMUnsigned @NativeType("unsigned long") long mode, @FFMPointer @NativeType("void *") long args);

}