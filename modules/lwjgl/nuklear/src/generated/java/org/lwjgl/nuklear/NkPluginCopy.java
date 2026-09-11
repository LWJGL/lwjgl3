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

/** Callback function: {@link #invoke nk_plugin_copy} */
@FunctionalInterface
@NativeType("nk_plugin_copy")
public interface NkPluginCopy extends Callback {

    UpcallBinder<NkPluginCopy> $ = ffmUpcall(NkPluginCopy.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkPluginCopy> binder() { return $; }

    /** Creates a {@code NkPluginCopy} instance from the specified function pointer. */
    static NkPluginCopy create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkPluginCopy createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkPluginCopy} instance that delegates to the specified callback. */
    static NkPluginCopy create(NkPluginCopy instance) { return $.container(instance, instance.address()); }

    /** {@code void (* nk_plugin_copy) (nk_handle handle, char const * text, int len)} */
    void invoke(@FFMPointer @NativeType("nk_handle") long handle, @FFMPointer @NativeType("char const *") long text, int len);

}