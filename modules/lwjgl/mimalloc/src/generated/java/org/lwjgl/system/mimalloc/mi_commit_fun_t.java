/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.mimalloc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke mi_commit_fun_t} */
@FunctionalInterface
@NativeType("mi_commit_fun_t")
public interface mi_commit_fun_t extends Callback {

    UpcallBinder<mi_commit_fun_t> $ = ffmUpcall(mi_commit_fun_t.class, mimalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<mi_commit_fun_t> binder() { return $; }

    /** Creates a {@code mi_commit_fun_t} instance from the specified function pointer. */
    static mi_commit_fun_t create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable mi_commit_fun_t createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code mi_commit_fun_t} instance that delegates to the specified callback. */
    static mi_commit_fun_t create(mi_commit_fun_t instance) { return $.container(instance, instance.address()); }

    /** {@code bool (* mi_commit_fun_t) (bool commit, void * start, size_t size, bool * is_zero, void * user_arg)} */
    @NativeType("bool") boolean invoke(@NativeType("bool") boolean commit, @FFMPointer @NativeType("void *") long start, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("bool *") long is_zero, @FFMPointer @NativeType("void *") long user_arg);

}