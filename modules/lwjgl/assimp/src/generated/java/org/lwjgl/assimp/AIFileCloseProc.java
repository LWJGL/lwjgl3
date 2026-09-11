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

/** Callback function: {@link #invoke aiFileCloseProc} */
@FunctionalInterface
@NativeType("aiFileCloseProc")
public interface AIFileCloseProc extends Callback {

    UpcallBinder<AIFileCloseProc> $ = ffmUpcall(AIFileCloseProc.class, Assimp.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<AIFileCloseProc> binder() { return $; }

    /** Creates a {@code AIFileCloseProc} instance from the specified function pointer. */
    static AIFileCloseProc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable AIFileCloseProc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code AIFileCloseProc} instance that delegates to the specified callback. */
    static AIFileCloseProc create(AIFileCloseProc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* aiFileCloseProc) (struct aiFileIO * pFileIO, struct aiFile * pFile)} */
    void invoke(@FFMPointer @NativeType("struct aiFileIO *") long pFileIO, @FFMPointer @NativeType("struct aiFile *") long pFile);

}