/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke GLFWreallocatefun} */
@FunctionalInterface
@NativeType("GLFWreallocatefun")
public interface GLFWReallocateCallback extends Callback {

    UpcallBinder<GLFWReallocateCallback> $ = ffmUpcall(GLFWReallocateCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWReallocateCallback> binder() { return $; }

    /** Creates a {@code GLFWReallocateCallback} instance from the specified function pointer. */
    static GLFWReallocateCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWReallocateCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWReallocateCallback} instance that delegates to the specified callback. */
    static GLFWReallocateCallback create(GLFWReallocateCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* GLFWreallocatefun) (void * block, size_t size, void * user)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long block, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("void *") long user);

}