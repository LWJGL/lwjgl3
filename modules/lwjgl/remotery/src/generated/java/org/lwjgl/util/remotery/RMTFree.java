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

/** Callback function: {@link #invoke rmtFreePtr} */
@FunctionalInterface
@NativeType("rmtFreePtr")
public interface RMTFree extends Callback {

    UpcallBinder<RMTFree> $ = ffmUpcall(RMTFree.class, Remotery.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<RMTFree> binder() { return $; }

    /** Creates a {@code RMTFree} instance from the specified function pointer. */
    static RMTFree create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable RMTFree createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code RMTFree} instance that delegates to the specified callback. */
    static RMTFree create(RMTFree instance) { return $.container(instance, instance.address()); }

    /** {@code void (* rmtFreePtr) (void * mm_context, void * ptr)} */
    void invoke(@FFMPointer @NativeType("void *") long mm_context, @FFMPointer @NativeType("void *") long ptr);

}