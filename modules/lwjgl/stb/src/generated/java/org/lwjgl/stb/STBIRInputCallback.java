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

/** Callback function: {@link #invoke stbir_input_callback *} */
@FunctionalInterface
@NativeType("stbir_input_callback *")
public interface STBIRInputCallback extends Callback {

    UpcallBinder<STBIRInputCallback> $ = ffmUpcall(STBIRInputCallback.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIRInputCallback> binder() { return $; }

    /** Creates a {@code STBIRInputCallback} instance from the specified function pointer. */
    static STBIRInputCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIRInputCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIRInputCallback} instance that delegates to the specified callback. */
    static STBIRInputCallback create(STBIRInputCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void const * (* stbir_input_callback *) (void * optional_output, void const * input_ptr, int num_pixels, int x, int y, void * context)} */
    @FFMPointer @NativeType("void const *") long invoke(@FFMPointer @NativeType("void *") long optional_output, @FFMPointer @NativeType("void const *") long input_ptr, int num_pixels, int x, int y, @FFMPointer @NativeType("void *") long context);

}