/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.jemalloc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke extent_purge_t} */
@FunctionalInterface
@NativeType("extent_purge_t")
public interface ExtentPurge extends Callback {

    UpcallBinder<ExtentPurge> $ = ffmUpcall(ExtentPurge.class, JEmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ExtentPurge> binder() { return $; }

    /** Creates a {@code ExtentPurge} instance from the specified function pointer. */
    static ExtentPurge create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ExtentPurge createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ExtentPurge} instance that delegates to the specified callback. */
    static ExtentPurge create(ExtentPurge instance) { return $.container(instance, instance.address()); }

    /** {@code bool (* extent_purge_t) (extent_hooks_t * extent_hooks, void * addr, size_t size, size_t offset, size_t length, unsigned int arena_ind)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("extent_hooks_t *") long extent_hooks, @FFMPointer @NativeType("void *") long addr, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("size_t") long offset, @FFMPointer @NativeType("size_t") long length, @NativeType("unsigned int") int arena_ind);

}