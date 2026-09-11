/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke nk_plugin_alloc} */
@FunctionalInterface
@NativeType("nk_plugin_alloc")
public interface NkPluginAlloc extends Callback {

    UpcallBinder<NkPluginAlloc> $ = ffmUpcall(NkPluginAlloc.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkPluginAlloc> binder() { return $; }

    /** Creates a {@code NkPluginAlloc} instance from the specified function pointer. */
    static NkPluginAlloc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkPluginAlloc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkPluginAlloc} instance that delegates to the specified callback. */
    static NkPluginAlloc create(NkPluginAlloc instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* nk_plugin_alloc) (nk_handle handle, void * old, nk_size size)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("nk_handle") long handle, @FFMPointer @NativeType("void *") long old, @FFMPointer @NativeType("nk_size") long size);

}