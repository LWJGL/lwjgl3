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

/** Callback function: {@link #invoke GLFWallocatefun} */
@FunctionalInterface
@NativeType("GLFWallocatefun")
public interface GLFWAllocateCallback extends Callback {

    UpcallBinder<GLFWAllocateCallback> $ = ffmUpcall(GLFWAllocateCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWAllocateCallback> binder() { return $; }

    /** Creates a {@code GLFWAllocateCallback} instance from the specified function pointer. */
    static GLFWAllocateCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWAllocateCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWAllocateCallback} instance that delegates to the specified callback. */
    static GLFWAllocateCallback create(GLFWAllocateCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* GLFWallocatefun) (size_t size, void * user)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("void *") long user);

}