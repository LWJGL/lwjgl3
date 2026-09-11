/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke EGLGetBlobFuncANDROID} */
@FunctionalInterface
@NativeType("EGLGetBlobFuncANDROID")
public interface EGLGetBlobFuncANDROID extends Callback {

    UpcallBinder<EGLGetBlobFuncANDROID> $ = ffmUpcall(EGLGetBlobFuncANDROID.class, EGL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<EGLGetBlobFuncANDROID> binder() { return $; }

    /** Creates a {@code EGLGetBlobFuncANDROID} instance from the specified function pointer. */
    static EGLGetBlobFuncANDROID create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable EGLGetBlobFuncANDROID createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code EGLGetBlobFuncANDROID} instance that delegates to the specified callback. */
    static EGLGetBlobFuncANDROID create(EGLGetBlobFuncANDROID instance) { return $.container(instance, instance.address()); }

    /** {@code EGLsizeiANDROID (* EGLGetBlobFuncANDROID) (void const * key, EGLsizeiANDROID keySize, void * value, EGLsizeiANDROID valueSize)} */
    @FFMPointer @NativeType("EGLsizeiANDROID") long invoke(@FFMPointer @NativeType("void const *") long key, @FFMPointer @NativeType("EGLsizeiANDROID") long keySize, @FFMPointer @NativeType("void *") long value, @FFMPointer @NativeType("EGLsizeiANDROID") long valueSize);

}