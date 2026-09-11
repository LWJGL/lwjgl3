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

/** Callback function: {@link #invoke glsl_include_system_func} */
@FunctionalInterface
@NativeType("glsl_include_system_func")
public interface GLSLIncludeSystemFunc extends Callback {

    UpcallBinder<GLSLIncludeSystemFunc> $ = ffmUpcall(GLSLIncludeSystemFunc.class, Shaderc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<GLSLIncludeSystemFunc> binder() { return $; }

    /** Creates a {@code GLSLIncludeSystemFunc} instance from the specified function pointer. */
    static GLSLIncludeSystemFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable GLSLIncludeSystemFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code GLSLIncludeSystemFunc} instance that delegates to the specified callback. */
    static GLSLIncludeSystemFunc create(GLSLIncludeSystemFunc instance) { return $.container(instance, instance.address()); }

    /** {@code glsl_include_result_t * (* glsl_include_system_func) (void * ctx, char const * header_name, char const * includer_name, size_t include_depth)} */
    @FFMPointer @NativeType("glsl_include_result_t *") long invoke(@FFMPointer @NativeType("void *") long ctx, @FFMPointer @NativeType("char const *") long header_name, @FFMPointer @NativeType("char const *") long includer_name, @FFMPointer @NativeType("size_t") long include_depth);

}