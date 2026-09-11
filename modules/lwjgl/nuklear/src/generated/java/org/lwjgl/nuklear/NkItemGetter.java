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

/** Callback function: {@link #invoke nk_item_getter} */
@FunctionalInterface
@NativeType("nk_item_getter")
public interface NkItemGetter extends Callback {

    UpcallBinder<NkItemGetter> $ = ffmUpcall(NkItemGetter.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkItemGetter> binder() { return $; }

    /** Creates a {@code NkItemGetter} instance from the specified function pointer. */
    static NkItemGetter create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkItemGetter createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkItemGetter} instance that delegates to the specified callback. */
    static NkItemGetter create(NkItemGetter instance) { return $.container(instance, instance.address()); }

    /** {@code void (* nk_item_getter) (void * userdata, int selected, char const ** item)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, int selected, @FFMPointer @NativeType("char const **") long item);

}