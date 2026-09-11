/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.macosx;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke EnumerationMutationHandler} */
@FunctionalInterface
@NativeType("EnumerationMutationHandler")
public interface EnumerationMutationHandler extends Callback {

    UpcallBinder<EnumerationMutationHandler> $ = ffmUpcall(EnumerationMutationHandler.class, ObjCRuntime.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<EnumerationMutationHandler> binder() { return $; }

    /** Creates a {@code EnumerationMutationHandler} instance from the specified function pointer. */
    static EnumerationMutationHandler create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable EnumerationMutationHandler createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code EnumerationMutationHandler} instance that delegates to the specified callback. */
    static EnumerationMutationHandler create(EnumerationMutationHandler instance) { return $.container(instance, instance.address()); }

    /** {@code void (* EnumerationMutationHandler) (id id)} */
    void invoke(@FFMPointer @NativeType("id") long id);

}