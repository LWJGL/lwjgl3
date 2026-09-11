/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.zstd;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke ZSTD_freeFunction} */
@FunctionalInterface
@NativeType("ZSTD_freeFunction")
public interface ZSTDFreeFunction extends Callback {

    UpcallBinder<ZSTDFreeFunction> $ = ffmUpcall(ZSTDFreeFunction.class, Zstd.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ZSTDFreeFunction> binder() { return $; }

    /** Creates a {@code ZSTDFreeFunction} instance from the specified function pointer. */
    static ZSTDFreeFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ZSTDFreeFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ZSTDFreeFunction} instance that delegates to the specified callback. */
    static ZSTDFreeFunction create(ZSTDFreeFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* ZSTD_freeFunction) (void * opaque, void * address)} */
    void invoke(@FFMPointer @NativeType("void *") long opaque, @FFMPointer @NativeType("void *") long address);

}