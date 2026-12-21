/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke stbir_output_callback *} */
@FunctionalInterface
@NativeType("stbir_output_callback *")
public interface STBIROutputCallback extends Callback {

    UpcallBinder<STBIROutputCallback> $ = ffmUpcall(STBIROutputCallback.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIROutputCallback> binder() { return $; }

    /** Creates a {@code STBIROutputCallback} instance from the specified function pointer. */
    static STBIROutputCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIROutputCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIROutputCallback} instance that delegates to the specified callback. */
    static STBIROutputCallback create(STBIROutputCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* stbir_output_callback *) (void const * output_ptr, int num_pixels, int x, int y, void * context)} */
    void invoke(@FFMPointer @NativeType("void const *") long output_ptr, int num_pixels, int x, int y, @FFMPointer @NativeType("void *") long context);

}