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

/** Callback function: {@link #invoke aiFileSeek} */
@FunctionalInterface
@NativeType("aiFileSeek")
public interface AIFileSeek extends Callback {

    UpcallBinder<AIFileSeek> $ = ffmUpcall(AIFileSeek.class, Assimp.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<AIFileSeek> binder() { return $; }

    /** Creates a {@code AIFileSeek} instance from the specified function pointer. */
    static AIFileSeek create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable AIFileSeek createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code AIFileSeek} instance that delegates to the specified callback. */
    static AIFileSeek create(AIFileSeek instance) { return $.container(instance, instance.address()); }

    /** {@code aiReturn (* aiFileSeek) (struct aiFile * pFile, size_t offset, enum aiOrigin origin)} */
    @NativeType("aiReturn") int invoke(@FFMPointer @NativeType("struct aiFile *") long pFile, @FFMPointer @NativeType("size_t") long offset, @NativeType("enum aiOrigin") int origin);

}