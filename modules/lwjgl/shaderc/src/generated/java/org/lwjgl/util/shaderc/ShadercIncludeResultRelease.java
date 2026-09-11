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

/** Callback function: {@link #invoke shaderc_include_result_release_fn} */
@FunctionalInterface
@NativeType("shaderc_include_result_release_fn")
public interface ShadercIncludeResultRelease extends Callback {

    UpcallBinder<ShadercIncludeResultRelease> $ = ffmUpcall(ShadercIncludeResultRelease.class, Shaderc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ShadercIncludeResultRelease> binder() { return $; }

    /** Creates a {@code ShadercIncludeResultRelease} instance from the specified function pointer. */
    static ShadercIncludeResultRelease create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ShadercIncludeResultRelease createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ShadercIncludeResultRelease} instance that delegates to the specified callback. */
    static ShadercIncludeResultRelease create(ShadercIncludeResultRelease instance) { return $.container(instance, instance.address()); }

    /** {@code void (* shaderc_include_result_release_fn) (void * user_data, shaderc_include_result * include_result)} */
    void invoke(@FFMPointer @NativeType("void *") long user_data, @FFMPointer @NativeType("shaderc_include_result *") long include_result);

}