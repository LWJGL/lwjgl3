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

/** Callback function: {@link #invoke nk_command_custom_callback} */
@FunctionalInterface
@NativeType("nk_command_custom_callback")
public interface NkCommandCustomCallback extends Callback {

    UpcallBinder<NkCommandCustomCallback> $ = ffmUpcall(NkCommandCustomCallback.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkCommandCustomCallback> binder() { return $; }

    /** Creates a {@code NkCommandCustomCallback} instance from the specified function pointer. */
    static NkCommandCustomCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkCommandCustomCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkCommandCustomCallback} instance that delegates to the specified callback. */
    static NkCommandCustomCallback create(NkCommandCustomCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* nk_command_custom_callback) (void * canvas, short x, short y, unsigned short w, unsigned short h, nk_handle callback_data)} */
    void invoke(@FFMPointer @NativeType("void *") long canvas, short x, short y, @NativeType("unsigned short") short w, @NativeType("unsigned short") short h, @FFMPointer @NativeType("nk_handle") long callback_data);

}