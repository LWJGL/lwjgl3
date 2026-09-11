/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.freetype;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke FT_DebugHook_Func} */
@FunctionalInterface
@NativeType("FT_DebugHook_Func")
public interface FT_DebugHook_Func extends Callback {

    UpcallBinder<FT_DebugHook_Func> $ = ffmUpcall(FT_DebugHook_Func.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_DebugHook_Func> binder() { return $; }

    /** Creates a {@code FT_DebugHook_Func} instance from the specified function pointer. */
    static FT_DebugHook_Func create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_DebugHook_Func createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_DebugHook_Func} instance that delegates to the specified callback. */
    static FT_DebugHook_Func create(FT_DebugHook_Func instance) { return $.container(instance, instance.address()); }

    /** {@code FT_Error (* FT_DebugHook_Func) (void * arg)} */
    @NativeType("FT_Error") int invoke(@FFMPointer @NativeType("void *") long arg);

}