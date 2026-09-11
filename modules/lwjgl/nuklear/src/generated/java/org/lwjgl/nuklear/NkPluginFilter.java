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

/** Callback function: {@link #invoke nk_plugin_filter} */
@FunctionalInterface
@NativeType("nk_plugin_filter")
public interface NkPluginFilter extends Callback {

    UpcallBinder<NkPluginFilter> $ = ffmUpcall(NkPluginFilter.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkPluginFilter> binder() { return $; }

    /** Creates a {@code NkPluginFilter} instance from the specified function pointer. */
    static NkPluginFilter create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkPluginFilter createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkPluginFilter} instance that delegates to the specified callback. */
    static NkPluginFilter create(NkPluginFilter instance) { return $.container(instance, instance.address()); }

    /** {@code nk_bool (* nk_plugin_filter) (struct nk_text_edit const * edit, nk_rune unicode)} */
    @NativeType("nk_bool") boolean invoke(@FFMPointer @NativeType("struct nk_text_edit const *") long edit, @NativeType("nk_rune") int unicode);

}