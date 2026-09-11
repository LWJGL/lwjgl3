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

/** Callback function: {@link #invoke stbir__kernel_callback *} */
@FunctionalInterface
@NativeType("stbir__kernel_callback *")
public interface STBIRKernelCallback extends Callback {

    UpcallBinder<STBIRKernelCallback> $ = ffmUpcall(STBIRKernelCallback.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIRKernelCallback> binder() { return $; }

    /** Creates a {@code STBIRKernelCallback} instance from the specified function pointer. */
    static STBIRKernelCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIRKernelCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIRKernelCallback} instance that delegates to the specified callback. */
    static STBIRKernelCallback create(STBIRKernelCallback instance) { return $.container(instance, instance.address()); }

    /** {@code float (* stbir__kernel_callback *) (float x, float scale, void * user_data)} */
    float invoke(float x, float scale, @FFMPointer @NativeType("void *") long user_data);

}