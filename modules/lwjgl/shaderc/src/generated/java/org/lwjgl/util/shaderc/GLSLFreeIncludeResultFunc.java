/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.shaderc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke glsl_free_include_result_func} */
@FunctionalInterface
@NativeType("glsl_free_include_result_func")
public interface GLSLFreeIncludeResultFunc extends Callback {

    UpcallBinder<GLSLFreeIncludeResultFunc> $ = ffmUpcall(GLSLFreeIncludeResultFunc.class, Shaderc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLSLFreeIncludeResultFunc> binder() { return $; }

    /** Creates a {@code GLSLFreeIncludeResultFunc} instance from the specified function pointer. */
    static GLSLFreeIncludeResultFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLSLFreeIncludeResultFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLSLFreeIncludeResultFunc} instance that delegates to the specified callback. */
    static GLSLFreeIncludeResultFunc create(GLSLFreeIncludeResultFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* glsl_free_include_result_func) (void * ctx, glsl_include_result_t * result)} */
    int invoke(@FFMPointer @NativeType("void *") long ctx, @FFMPointer @NativeType("glsl_include_result_t *") long result);

}