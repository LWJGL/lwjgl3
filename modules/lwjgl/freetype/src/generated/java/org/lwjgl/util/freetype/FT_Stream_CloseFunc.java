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

/** Callback function: {@link #invoke FT_Stream_CloseFunc} */
@FunctionalInterface
@NativeType("FT_Stream_CloseFunc")
public interface FT_Stream_CloseFunc extends Callback {

    UpcallBinder<FT_Stream_CloseFunc> $ = ffmUpcall(FT_Stream_CloseFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Stream_CloseFunc> binder() { return $; }

    /** Creates a {@code FT_Stream_CloseFunc} instance from the specified function pointer. */
    static FT_Stream_CloseFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Stream_CloseFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Stream_CloseFunc} instance that delegates to the specified callback. */
    static FT_Stream_CloseFunc create(FT_Stream_CloseFunc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FT_Stream_CloseFunc) (FT_Stream stream)} */
    void invoke(@FFMPointer @NativeType("FT_Stream") long stream);

}