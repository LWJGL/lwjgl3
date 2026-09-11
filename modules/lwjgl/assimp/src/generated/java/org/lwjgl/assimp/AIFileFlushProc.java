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

/** Callback function: {@link #invoke aiFileFlushProc} */
@FunctionalInterface
@NativeType("aiFileFlushProc")
public interface AIFileFlushProc extends Callback {

    UpcallBinder<AIFileFlushProc> $ = ffmUpcall(AIFileFlushProc.class, Assimp.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<AIFileFlushProc> binder() { return $; }

    /** Creates a {@code AIFileFlushProc} instance from the specified function pointer. */
    static AIFileFlushProc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable AIFileFlushProc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code AIFileFlushProc} instance that delegates to the specified callback. */
    static AIFileFlushProc create(AIFileFlushProc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* aiFileFlushProc) (struct aiFile * pFile)} */
    void invoke(@FFMPointer @NativeType("struct aiFile *") long pFile);

}