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

/** Callback function: {@link #invoke aiFileTellProc} */
@FunctionalInterface
@NativeType("aiFileTellProc")
public interface AIFileTellProc extends Callback {

    UpcallBinder<AIFileTellProc> $ = ffmUpcall(AIFileTellProc.class, Assimp.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<AIFileTellProc> binder() { return $; }

    /** Creates a {@code AIFileTellProc} instance from the specified function pointer. */
    static AIFileTellProc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable AIFileTellProc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code AIFileTellProc} instance that delegates to the specified callback. */
    static AIFileTellProc create(AIFileTellProc instance) { return $.container(instance, instance.address()); }

    /** {@code size_t (* aiFileTellProc) (struct aiFile * pFile)} */
    @FFMPointer @NativeType("size_t") long invoke(@FFMPointer @NativeType("struct aiFile *") long pFile);

}