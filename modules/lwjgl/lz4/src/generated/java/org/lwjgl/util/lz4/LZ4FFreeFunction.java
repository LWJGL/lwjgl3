/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.lz4;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke LZ4F_FreeFunction} */
@FunctionalInterface
@NativeType("LZ4F_FreeFunction")
public interface LZ4FFreeFunction extends Callback {

    UpcallBinder<LZ4FFreeFunction> $ = ffmUpcall(LZ4FFreeFunction.class, LZ4.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LZ4FFreeFunction> binder() { return $; }

    /** Creates a {@code LZ4FFreeFunction} instance from the specified function pointer. */
    static LZ4FFreeFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LZ4FFreeFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LZ4FFreeFunction} instance that delegates to the specified callback. */
    static LZ4FFreeFunction create(LZ4FFreeFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* LZ4F_FreeFunction) (void * opaqueState, void * address)} */
    void invoke(@FFMPointer @NativeType("void *") long opaqueState, @FFMPointer @NativeType("void *") long address);

}