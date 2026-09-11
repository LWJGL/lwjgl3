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

/** Callback function: {@link #invoke rmtInputHandlerPtr} */
@FunctionalInterface
@NativeType("rmtInputHandlerPtr")
public interface RMTInputHandler extends Callback {

    UpcallBinder<RMTInputHandler> $ = ffmUpcall(RMTInputHandler.class, Remotery.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<RMTInputHandler> binder() { return $; }

    /** Creates a {@code RMTInputHandler} instance from the specified function pointer. */
    static RMTInputHandler create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable RMTInputHandler createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code RMTInputHandler} instance that delegates to the specified callback. */
    static RMTInputHandler create(RMTInputHandler instance) { return $.container(instance, instance.address()); }

    /** {@code void (* rmtInputHandlerPtr) (char const * text, void * context)} */
    void invoke(@FFMPointer @NativeType("char const *") long text, @FFMPointer @NativeType("void *") long context);

}