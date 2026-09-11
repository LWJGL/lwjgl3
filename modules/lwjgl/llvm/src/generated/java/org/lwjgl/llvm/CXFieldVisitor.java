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
@NativeType("enum CXVisitorResult (*) (CXCursor, CXClientData)")
public interface CXFieldVisitor extends Callback {

    UpcallBinder<CXFieldVisitor> $ = ffmUpcall(CXFieldVisitor.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CXFieldVisitor> binder() { return $; }

    /** Creates a {@code CXFieldVisitor} instance from the specified function pointer. */
    static CXFieldVisitor create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CXFieldVisitor createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CXFieldVisitor} instance that delegates to the specified callback. */
    static CXFieldVisitor create(CXFieldVisitor instance) { return $.container(instance, instance.address()); }

    /** {@code enum CXVisitorResult (*) (CXCursor C, CXClientData client_data)} */
    @FFMUnsigned @NativeType("enum CXVisitorResult") int invoke(@FFMByValue CXCursor C, @FFMPointer @NativeType("CXClientData") long client_data);

}