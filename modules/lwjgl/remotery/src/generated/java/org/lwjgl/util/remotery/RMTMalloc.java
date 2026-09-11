/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.remotery;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke rmtMallocPtr} */
@FunctionalInterface
@NativeType("rmtMallocPtr")
public interface RMTMalloc extends Callback {

    UpcallBinder<RMTMalloc> $ = ffmUpcall(RMTMalloc.class, Remotery.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<RMTMalloc> binder() { return $; }

    /** Creates a {@code RMTMalloc} instance from the specified function pointer. */
    static RMTMalloc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable RMTMalloc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code RMTMalloc} instance that delegates to the specified callback. */
    static RMTMalloc create(RMTMalloc instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* rmtMallocPtr) (void * mm_context, rmtU32 size)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long mm_context, @NativeType("rmtU32") int size);

}