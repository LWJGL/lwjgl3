/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.assimp;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke aiLogStreamCallback} */
@FunctionalInterface
@NativeType("aiLogStreamCallback")
public interface AILogStreamCallback extends Callback {

    UpcallBinder<AILogStreamCallback> $ = ffmUpcall(AILogStreamCallback.class, Assimp.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<AILogStreamCallback> binder() { return $; }

    /** Creates a {@code AILogStreamCallback} instance from the specified function pointer. */
    static AILogStreamCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable AILogStreamCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code AILogStreamCallback} instance that delegates to the specified callback. */
    static AILogStreamCallback create(AILogStreamCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* aiLogStreamCallback) (char const * message, char * user)} */
    void invoke(@FFMPointer @NativeType("char const *") long message, @FFMPointer @NativeType("char *") long user);

}