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

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (void *, int)")
public interface STBISkipCallback extends Callback {

    UpcallBinder<STBISkipCallback> $ = ffmUpcall(STBISkipCallback.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBISkipCallback> binder() { return $; }

    /** Creates a {@code STBISkipCallback} instance from the specified function pointer. */
    static STBISkipCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBISkipCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBISkipCallback} instance that delegates to the specified callback. */
    static STBISkipCallback create(STBISkipCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (void * user, int n)} */
    void invoke(@FFMPointer @NativeType("void *") long user, int n);

}