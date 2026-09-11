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

/** Callback function: {@link #invoke nk_plugin_paste} */
@FunctionalInterface
@NativeType("nk_plugin_paste")
public interface NkPluginPaste extends Callback {

    UpcallBinder<NkPluginPaste> $ = ffmUpcall(NkPluginPaste.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkPluginPaste> binder() { return $; }

    /** Creates a {@code NkPluginPaste} instance from the specified function pointer. */
    static NkPluginPaste create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkPluginPaste createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkPluginPaste} instance that delegates to the specified callback. */
    static NkPluginPaste create(NkPluginPaste instance) { return $.container(instance, instance.address()); }

    /** {@code void (* nk_plugin_paste) (nk_handle handle, struct nk_text_edit * edit)} */
    void invoke(@FFMPointer @NativeType("nk_handle") long handle, @FFMPointer @NativeType("struct nk_text_edit *") long edit);

}