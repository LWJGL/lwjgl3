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

/** Callback function: {@link #invoke aiFileReadProc} */
@FunctionalInterface
@NativeType("aiFileReadProc")
public interface AIFileReadProc extends Callback {

    UpcallBinder<AIFileReadProc> $ = ffmUpcall(AIFileReadProc.class, Assimp.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<AIFileReadProc> binder() { return $; }

    /** Creates a {@code AIFileReadProc} instance from the specified function pointer. */
    static AIFileReadProc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable AIFileReadProc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code AIFileReadProc} instance that delegates to the specified callback. */
    static AIFileReadProc create(AIFileReadProc instance) { return $.container(instance, instance.address()); }

    /** {@code size_t (* aiFileReadProc) (struct aiFile * pFile, char * pBuffer, size_t size, size_t count)} */
    @FFMPointer @NativeType("size_t") long invoke(@FFMPointer @NativeType("struct aiFile *") long pFile, @FFMPointer @NativeType("char *") long pBuffer, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("size_t") long count);

}