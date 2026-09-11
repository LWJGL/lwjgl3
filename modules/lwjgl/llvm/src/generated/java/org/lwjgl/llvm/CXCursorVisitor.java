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
@NativeType("enum CXChildVisitResult (*) (CXCursor, CXCursor, CXClientData)")
public interface CXCursorVisitor extends Callback {

    UpcallBinder<CXCursorVisitor> $ = ffmUpcall(CXCursorVisitor.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CXCursorVisitor> binder() { return $; }

    /** Creates a {@code CXCursorVisitor} instance from the specified function pointer. */
    static CXCursorVisitor create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CXCursorVisitor createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CXCursorVisitor} instance that delegates to the specified callback. */
    static CXCursorVisitor create(CXCursorVisitor instance) { return $.container(instance, instance.address()); }

    /** {@code enum CXChildVisitResult (*) (CXCursor cursor, CXCursor parent, CXClientData client_data)} */
    @FFMUnsigned @NativeType("enum CXChildVisitResult") int invoke(@FFMByValue CXCursor cursor, @FFMByValue CXCursor parent, @FFMPointer @NativeType("CXClientData") long client_data);

}