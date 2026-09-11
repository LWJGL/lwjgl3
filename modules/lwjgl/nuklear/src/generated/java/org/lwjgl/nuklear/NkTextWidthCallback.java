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

/** Callback function: {@link #invoke nk_text_width_f} */
@FunctionalInterface
@NativeType("nk_text_width_f")
public interface NkTextWidthCallback extends Callback {

    UpcallBinder<NkTextWidthCallback> $ = ffmUpcall(NkTextWidthCallback.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkTextWidthCallback> binder() { return $; }

    /** Creates a {@code NkTextWidthCallback} instance from the specified function pointer. */
    static NkTextWidthCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkTextWidthCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkTextWidthCallback} instance that delegates to the specified callback. */
    static NkTextWidthCallback create(NkTextWidthCallback instance) { return $.container(instance, instance.address()); }

    /** {@code float (* nk_text_width_f) (nk_handle handle, float h, char const * text, int len)} */
    float invoke(@FFMPointer @NativeType("nk_handle") long handle, float h, @FFMPointer @NativeType("char const *") long text, int len);

}