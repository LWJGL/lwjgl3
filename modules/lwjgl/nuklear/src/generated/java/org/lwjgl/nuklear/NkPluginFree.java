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

/** Callback function: {@link #invoke nk_plugin_free} */
@FunctionalInterface
@NativeType("nk_plugin_free")
public interface NkPluginFree extends Callback {

    UpcallBinder<NkPluginFree> $ = ffmUpcall(NkPluginFree.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkPluginFree> binder() { return $; }

    /** Creates a {@code NkPluginFree} instance from the specified function pointer. */
    static NkPluginFree create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkPluginFree createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkPluginFree} instance that delegates to the specified callback. */
    static NkPluginFree create(NkPluginFree instance) { return $.container(instance, instance.address()); }

    /** {@code void (* nk_plugin_free) (nk_handle handle, void * old)} */
    void invoke(@FFMPointer @NativeType("nk_handle") long handle, @FFMPointer @NativeType("void *") long old);

}