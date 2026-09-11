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

/** Callback function: {@link #invoke aiFileOpenProc} */
@FunctionalInterface
@NativeType("aiFileOpenProc")
public interface AIFileOpenProc extends Callback {

    UpcallBinder<AIFileOpenProc> $ = ffmUpcall(AIFileOpenProc.class, Assimp.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<AIFileOpenProc> binder() { return $; }

    /** Creates a {@code AIFileOpenProc} instance from the specified function pointer. */
    static AIFileOpenProc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable AIFileOpenProc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code AIFileOpenProc} instance that delegates to the specified callback. */
    static AIFileOpenProc create(AIFileOpenProc instance) { return $.container(instance, instance.address()); }

    /** {@code struct aiFile * (* aiFileOpenProc) (struct aiFileIO * pFileIO, char const * fileName, char const * openMode)} */
    @FFMPointer @NativeType("struct aiFile *") long invoke(@FFMPointer @NativeType("struct aiFileIO *") long pFileIO, @FFMPointer @NativeType("char const *") long fileName, @FFMPointer @NativeType("char const *") long openMode);

}