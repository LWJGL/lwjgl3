/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (void *)")
public interface CXExecuteOnThread extends Callback {

    UpcallBinder<CXExecuteOnThread> $ = ffmUpcall(CXExecuteOnThread.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CXExecuteOnThread> binder() { return $; }

    /** Creates a {@code CXExecuteOnThread} instance from the specified function pointer. */
    static CXExecuteOnThread create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CXExecuteOnThread createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CXExecuteOnThread} instance that delegates to the specified callback. */
    static CXExecuteOnThread create(CXExecuteOnThread instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (void * user_data)} */
    void invoke(@FFMPointer @NativeType("void *") long user_data);

}