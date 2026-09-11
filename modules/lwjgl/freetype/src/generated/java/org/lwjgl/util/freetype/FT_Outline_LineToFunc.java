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

/** Callback function: {@link #invoke FT_Outline_LineToFunc} */
@FunctionalInterface
@NativeType("FT_Outline_LineToFunc")
public interface FT_Outline_LineToFunc extends Callback {

    UpcallBinder<FT_Outline_LineToFunc> $ = ffmUpcall(FT_Outline_LineToFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Outline_LineToFunc> binder() { return $; }

    /** Creates a {@code FT_Outline_LineToFunc} instance from the specified function pointer. */
    static FT_Outline_LineToFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Outline_LineToFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Outline_LineToFunc} instance that delegates to the specified callback. */
    static FT_Outline_LineToFunc create(FT_Outline_LineToFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* FT_Outline_LineToFunc) (FT_Vector const * to, void * user)} */
    int invoke(@FFMPointer @NativeType("FT_Vector const *") long to, @FFMPointer @NativeType("void *") long user);

}