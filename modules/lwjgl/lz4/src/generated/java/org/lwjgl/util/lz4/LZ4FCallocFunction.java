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

/** Callback function: {@link #invoke LZ4F_CallocFunction} */
@FunctionalInterface
@NativeType("LZ4F_CallocFunction")
public interface LZ4FCallocFunction extends Callback {

    UpcallBinder<LZ4FCallocFunction> $ = ffmUpcall(LZ4FCallocFunction.class, LZ4.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LZ4FCallocFunction> binder() { return $; }

    /** Creates a {@code LZ4FCallocFunction} instance from the specified function pointer. */
    static LZ4FCallocFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LZ4FCallocFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LZ4FCallocFunction} instance that delegates to the specified callback. */
    static LZ4FCallocFunction create(LZ4FCallocFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* LZ4F_CallocFunction) (void * opaqueState, size_t size)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long opaqueState, @FFMPointer @NativeType("size_t") long size);

}