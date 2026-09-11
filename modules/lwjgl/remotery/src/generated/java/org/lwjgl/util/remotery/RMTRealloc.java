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

/** Callback function: {@link #invoke rmtReallocPtr} */
@FunctionalInterface
@NativeType("rmtReallocPtr")
public interface RMTRealloc extends Callback {

    UpcallBinder<RMTRealloc> $ = ffmUpcall(RMTRealloc.class, Remotery.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<RMTRealloc> binder() { return $; }

    /** Creates a {@code RMTRealloc} instance from the specified function pointer. */
    static RMTRealloc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable RMTRealloc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code RMTRealloc} instance that delegates to the specified callback. */
    static RMTRealloc create(RMTRealloc instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* rmtReallocPtr) (void * mm_context, void * ptr, rmtU32 size)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long mm_context, @FFMPointer @NativeType("void *") long ptr, @NativeType("rmtU32") int size);

}