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

/** Callback function: {@link #invoke nk_draw_begin} */
@FunctionalInterface
@NativeType("nk_draw_begin")
public interface NkDrawBeginCallback extends Callback {

    UpcallBinder<NkDrawBeginCallback> $ = ffmUpcall(NkDrawBeginCallback.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkDrawBeginCallback> binder() { return $; }

    /** Creates a {@code NkDrawBeginCallback} instance from the specified function pointer. */
    static NkDrawBeginCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkDrawBeginCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkDrawBeginCallback} instance that delegates to the specified callback. */
    static NkDrawBeginCallback create(NkDrawBeginCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* nk_draw_begin) (struct nk_command_buffer * buffer, nk_handle userdata)} */
    void invoke(@FFMPointer @NativeType("struct nk_command_buffer *") long buffer, @FFMPointer @NativeType("nk_handle") long userdata);

}