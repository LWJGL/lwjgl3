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

/** Callback function: {@link #invoke FT_Stream_IoFunc} */
@FunctionalInterface
@NativeType("FT_Stream_IoFunc")
public interface FT_Stream_IoFunc extends Callback {

    UpcallBinder<FT_Stream_IoFunc> $ = ffmUpcall(FT_Stream_IoFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Stream_IoFunc> binder() { return $; }

    /** Creates a {@code FT_Stream_IoFunc} instance from the specified function pointer. */
    static FT_Stream_IoFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Stream_IoFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Stream_IoFunc} instance that delegates to the specified callback. */
    static FT_Stream_IoFunc create(FT_Stream_IoFunc instance) { return $.container(instance, instance.address()); }

    /** {@code unsigned long (* FT_Stream_IoFunc) (FT_Stream stream, unsigned long offset, unsigned char * buffer, unsigned long count)} */
    @FFMCLong @FFMUnsigned @NativeType("unsigned long") long invoke(@FFMPointer @NativeType("FT_Stream") long stream, @FFMCLong @FFMUnsigned @NativeType("unsigned long") long offset, @FFMPointer @NativeType("unsigned char *") long buffer, @FFMCLong @FFMUnsigned @NativeType("unsigned long") long count);

}