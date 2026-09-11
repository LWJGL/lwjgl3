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

/** Callback function: {@link #invoke shaderc_include_resolve_fn} */
@FunctionalInterface
@NativeType("shaderc_include_resolve_fn")
public interface ShadercIncludeResolve extends Callback {

    UpcallBinder<ShadercIncludeResolve> $ = ffmUpcall(ShadercIncludeResolve.class, Shaderc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ShadercIncludeResolve> binder() { return $; }

    /** Creates a {@code ShadercIncludeResolve} instance from the specified function pointer. */
    static ShadercIncludeResolve create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ShadercIncludeResolve createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ShadercIncludeResolve} instance that delegates to the specified callback. */
    static ShadercIncludeResolve create(ShadercIncludeResolve instance) { return $.container(instance, instance.address()); }

    /** {@code shaderc_include_result * (* shaderc_include_resolve_fn) (void * user_data, char const * requested_source, int type, char const * requesting_source, size_t include_depth)} */
    @FFMPointer @NativeType("shaderc_include_result *") long invoke(@FFMPointer @NativeType("void *") long user_data, @FFMPointer @NativeType("char const *") long requested_source, int type, @FFMPointer @NativeType("char const *") long requesting_source, @FFMPointer @NativeType("size_t") long include_depth);

}