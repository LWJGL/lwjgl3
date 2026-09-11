/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.freetype;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke FT_List_Iterator} */
@FunctionalInterface
@NativeType("FT_List_Iterator")
public interface FT_List_Iterator extends Callback {

    UpcallBinder<FT_List_Iterator> $ = ffmUpcall(FT_List_Iterator.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_List_Iterator> binder() { return $; }

    /** Creates a {@code FT_List_Iterator} instance from the specified function pointer. */
    static FT_List_Iterator create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_List_Iterator createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_List_Iterator} instance that delegates to the specified callback. */
    static FT_List_Iterator create(FT_List_Iterator instance) { return $.container(instance, instance.address()); }

    /** {@code FT_Error (* FT_List_Iterator) (FT_ListNode node, void * user)} */
    @NativeType("FT_Error") int invoke(@FFMPointer @NativeType("FT_ListNode") long node, @FFMPointer @NativeType("void *") long user);

}