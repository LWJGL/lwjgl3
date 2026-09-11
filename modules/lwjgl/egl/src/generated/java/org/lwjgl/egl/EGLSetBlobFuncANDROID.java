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

/** Callback function: {@link #invoke EGLSetBlobFuncANDROID} */
@FunctionalInterface
@NativeType("EGLSetBlobFuncANDROID")
public interface EGLSetBlobFuncANDROID extends Callback {

    UpcallBinder<EGLSetBlobFuncANDROID> $ = ffmUpcall(EGLSetBlobFuncANDROID.class, EGL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<EGLSetBlobFuncANDROID> binder() { return $; }

    /** Creates a {@code EGLSetBlobFuncANDROID} instance from the specified function pointer. */
    static EGLSetBlobFuncANDROID create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable EGLSetBlobFuncANDROID createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code EGLSetBlobFuncANDROID} instance that delegates to the specified callback. */
    static EGLSetBlobFuncANDROID create(EGLSetBlobFuncANDROID instance) { return $.container(instance, instance.address()); }

    /** {@code void (* EGLSetBlobFuncANDROID) (void const * key, EGLsizeiANDROID keySize, void const * value, EGLsizeiANDROID valueSize)} */
    void invoke(@FFMPointer @NativeType("void const *") long key, @FFMPointer @NativeType("EGLsizeiANDROID") long keySize, @FFMPointer @NativeType("void const *") long value, @FFMPointer @NativeType("EGLsizeiANDROID") long valueSize);

}