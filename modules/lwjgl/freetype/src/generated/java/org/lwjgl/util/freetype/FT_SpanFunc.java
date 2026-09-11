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

/** Callback function: {@link #invoke FT_SpanFunc} */
@FunctionalInterface
@NativeType("FT_SpanFunc")
public interface FT_SpanFunc extends Callback {

    UpcallBinder<FT_SpanFunc> $ = ffmUpcall(FT_SpanFunc.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_SpanFunc> binder() { return $; }

    /** Creates a {@code FT_SpanFunc} instance from the specified function pointer. */
    static FT_SpanFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_SpanFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_SpanFunc} instance that delegates to the specified callback. */
    static FT_SpanFunc create(FT_SpanFunc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FT_SpanFunc) (int y, int count, FT_Span const * spans, void * user)} */
    void invoke(int y, int count, @FFMPointer @NativeType("FT_Span const *") long spans, @FFMPointer @NativeType("void *") long user);

}