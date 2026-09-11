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

/** Callback function: {@link #invoke ZSTD_allocFunction} */
@FunctionalInterface
@NativeType("ZSTD_allocFunction")
public interface ZSTDAllocFunction extends Callback {

    UpcallBinder<ZSTDAllocFunction> $ = ffmUpcall(ZSTDAllocFunction.class, Zstd.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ZSTDAllocFunction> binder() { return $; }

    /** Creates a {@code ZSTDAllocFunction} instance from the specified function pointer. */
    static ZSTDAllocFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ZSTDAllocFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ZSTDAllocFunction} instance that delegates to the specified callback. */
    static ZSTDAllocFunction create(ZSTDAllocFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* ZSTD_allocFunction) (void * opaque, size_t size)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long opaque, @FFMPointer @NativeType("size_t") long size);

}