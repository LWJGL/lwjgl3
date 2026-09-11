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
@NativeType("enum CXVisitorResult (*) (void *, CXCursor, CXSourceRange)")
public interface CXCursorAndRangeVisit extends Callback {

    UpcallBinder<CXCursorAndRangeVisit> $ = ffmUpcall(CXCursorAndRangeVisit.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CXCursorAndRangeVisit> binder() { return $; }

    /** Creates a {@code CXCursorAndRangeVisit} instance from the specified function pointer. */
    static CXCursorAndRangeVisit create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CXCursorAndRangeVisit createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CXCursorAndRangeVisit} instance that delegates to the specified callback. */
    static CXCursorAndRangeVisit create(CXCursorAndRangeVisit instance) { return $.container(instance, instance.address()); }

    /** {@code enum CXVisitorResult (*) (void * context, CXCursor cursor, CXSourceRange range)} */
    @FFMUnsigned @NativeType("enum CXVisitorResult") int invoke(@FFMPointer @NativeType("void *") long context, @FFMByValue CXCursor cursor, @FFMByValue CXSourceRange range);

}