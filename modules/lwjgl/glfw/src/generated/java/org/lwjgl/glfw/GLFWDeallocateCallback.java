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

/** Callback function: {@link #invoke GLFWdeallocatefun} */
@FunctionalInterface
@NativeType("GLFWdeallocatefun")
public interface GLFWDeallocateCallback extends Callback {

    UpcallBinder<GLFWDeallocateCallback> $ = ffmUpcall(GLFWDeallocateCallback.class, GLFW.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLFWDeallocateCallback> binder() { return $; }

    /** Creates a {@code GLFWDeallocateCallback} instance from the specified function pointer. */
    static GLFWDeallocateCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLFWDeallocateCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLFWDeallocateCallback} instance that delegates to the specified callback. */
    static GLFWDeallocateCallback create(GLFWDeallocateCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* GLFWdeallocatefun) (void * block, void * user)} */
    void invoke(@FFMPointer @NativeType("void *") long block, @FFMPointer @NativeType("void *") long user);

}