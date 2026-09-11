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

/** Callback function: {@link #invoke rmtPropertyHandlerPtr} */
@FunctionalInterface
@NativeType("rmtPropertyHandlerPtr")
public interface RMTPropertyHandler extends Callback {

    UpcallBinder<RMTPropertyHandler> $ = ffmUpcall(RMTPropertyHandler.class, Remotery.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<RMTPropertyHandler> binder() { return $; }

    /** Creates a {@code RMTPropertyHandler} instance from the specified function pointer. */
    static RMTPropertyHandler create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable RMTPropertyHandler createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code RMTPropertyHandler} instance that delegates to the specified callback. */
    static RMTPropertyHandler create(RMTPropertyHandler instance) { return $.container(instance, instance.address()); }

    /** {@code void (* rmtPropertyHandlerPtr) (void * cbk_context, rmtProperty * root)} */
    void invoke(@FFMPointer @NativeType("void *") long cbk_context, @FFMPointer @NativeType("rmtProperty *") long root);

}