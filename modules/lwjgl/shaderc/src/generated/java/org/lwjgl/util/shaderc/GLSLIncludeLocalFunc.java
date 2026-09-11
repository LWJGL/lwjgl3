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

/** Callback function: {@link #invoke glsl_include_local_func} */
@FunctionalInterface
@NativeType("glsl_include_local_func")
public interface GLSLIncludeLocalFunc extends Callback {

    UpcallBinder<GLSLIncludeLocalFunc> $ = ffmUpcall(GLSLIncludeLocalFunc.class, Shaderc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLSLIncludeLocalFunc> binder() { return $; }

    /** Creates a {@code GLSLIncludeLocalFunc} instance from the specified function pointer. */
    static GLSLIncludeLocalFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLSLIncludeLocalFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLSLIncludeLocalFunc} instance that delegates to the specified callback. */
    static GLSLIncludeLocalFunc create(GLSLIncludeLocalFunc instance) { return $.container(instance, instance.address()); }

    /** {@code glsl_include_result_t * (* glsl_include_local_func) (void * ctx, char const * header_name, char const * includer_name, size_t include_depth)} */
    @FFMPointer @NativeType("glsl_include_result_t *") long invoke(@FFMPointer @NativeType("void *") long ctx, @FFMPointer @NativeType("char const *") long header_name, @FFMPointer @NativeType("char const *") long includer_name, @FFMPointer @NativeType("size_t") long include_depth);

}