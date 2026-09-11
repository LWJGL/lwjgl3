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
@NativeType("void (*) (CXFile, CXSourceLocation *, unsigned, CXClientData)")
public interface CXInclusionVisitor extends Callback {

    UpcallBinder<CXInclusionVisitor> $ = ffmUpcall(CXInclusionVisitor.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CXInclusionVisitor> binder() { return $; }

    /** Creates a {@code CXInclusionVisitor} instance from the specified function pointer. */
    static CXInclusionVisitor create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CXInclusionVisitor createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CXInclusionVisitor} instance that delegates to the specified callback. */
    static CXInclusionVisitor create(CXInclusionVisitor instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (CXFile included_file, CXSourceLocation * inclusion_stack, unsigned include_len, CXClientData client_data)} */
    void invoke(@FFMPointer @NativeType("CXFile") long included_file, @FFMPointer @NativeType("CXSourceLocation *") long inclusion_stack, @NativeType("unsigned") int include_len, @FFMPointer @NativeType("CXClientData") long client_data);

}