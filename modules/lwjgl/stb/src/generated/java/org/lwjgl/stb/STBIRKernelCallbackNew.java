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

/** Callback function: {@link #invoke stbir__kernel_callback_new *} */
@FunctionalInterface
@NativeType("stbir__kernel_callback_new *")
public interface STBIRKernelCallbackNew extends Callback {

    UpcallBinder<STBIRKernelCallbackNew> $ = ffmUpcall(STBIRKernelCallbackNew.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIRKernelCallbackNew> binder() { return $; }

    /** Creates a {@code STBIRKernelCallbackNew} instance from the specified function pointer. */
    static STBIRKernelCallbackNew create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIRKernelCallbackNew createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIRKernelCallbackNew} instance that delegates to the specified callback. */
    static STBIRKernelCallbackNew create(STBIRKernelCallbackNew instance) { return $.container(instance, instance.address()); }

    /** {@code stbir_real (* stbir__kernel_callback_new *) (stbir_real x, stbir_real scale, void * user_data)} */
    @NativeType("stbir_real") double invoke(@NativeType("stbir_real") double x, @NativeType("stbir_real") double scale, @FFMPointer @NativeType("void *") long user_data);

}