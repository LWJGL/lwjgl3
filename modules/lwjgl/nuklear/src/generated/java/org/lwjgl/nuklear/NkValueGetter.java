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

/** Callback function: {@link #invoke nk_value_getter} */
@FunctionalInterface
@NativeType("nk_value_getter")
public interface NkValueGetter extends Callback {

    UpcallBinder<NkValueGetter> $ = ffmUpcall(NkValueGetter.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkValueGetter> binder() { return $; }

    /** Creates a {@code NkValueGetter} instance from the specified function pointer. */
    static NkValueGetter create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkValueGetter createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkValueGetter} instance that delegates to the specified callback. */
    static NkValueGetter create(NkValueGetter instance) { return $.container(instance, instance.address()); }

    /** {@code float (* nk_value_getter) (void * userdata, int index)} */
    float invoke(@FFMPointer @NativeType("void *") long userdata, int index);

}