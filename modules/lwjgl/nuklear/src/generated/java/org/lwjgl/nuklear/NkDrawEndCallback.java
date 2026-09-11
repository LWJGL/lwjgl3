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

/** Callback function: {@link #invoke nk_draw_end} */
@FunctionalInterface
@NativeType("nk_draw_end")
public interface NkDrawEndCallback extends Callback {

    UpcallBinder<NkDrawEndCallback> $ = ffmUpcall(NkDrawEndCallback.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkDrawEndCallback> binder() { return $; }

    /** Creates a {@code NkDrawEndCallback} instance from the specified function pointer. */
    static NkDrawEndCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkDrawEndCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkDrawEndCallback} instance that delegates to the specified callback. */
    static NkDrawEndCallback create(NkDrawEndCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* nk_draw_end) (struct nk_command_buffer * buffer, nk_handle userdata)} */
    void invoke(@FFMPointer @NativeType("struct nk_command_buffer *") long buffer, @FFMPointer @NativeType("nk_handle") long userdata);

}