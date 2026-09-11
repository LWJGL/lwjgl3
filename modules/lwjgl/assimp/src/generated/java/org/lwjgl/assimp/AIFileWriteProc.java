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

/** Callback function: {@link #invoke aiFileWriteProc} */
@FunctionalInterface
@NativeType("aiFileWriteProc")
public interface AIFileWriteProc extends Callback {

    UpcallBinder<AIFileWriteProc> $ = ffmUpcall(AIFileWriteProc.class, Assimp.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<AIFileWriteProc> binder() { return $; }

    /** Creates a {@code AIFileWriteProc} instance from the specified function pointer. */
    static AIFileWriteProc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable AIFileWriteProc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code AIFileWriteProc} instance that delegates to the specified callback. */
    static AIFileWriteProc create(AIFileWriteProc instance) { return $.container(instance, instance.address()); }

    /** {@code size_t (* aiFileWriteProc) (struct aiFile * pFile, char const * pBuffer, size_t memB, size_t count)} */
    @FFMPointer @NativeType("size_t") long invoke(@FFMPointer @NativeType("struct aiFile *") long pFile, @FFMPointer @NativeType("char const *") long pBuffer, @FFMPointer @NativeType("size_t") long memB, @FFMPointer @NativeType("size_t") long count);

}