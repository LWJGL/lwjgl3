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

/** Callback function: {@link #invoke FT_List_Destructor} */
@FunctionalInterface
@NativeType("FT_List_Destructor")
public interface FT_List_Destructor extends Callback {

    UpcallBinder<FT_List_Destructor> $ = ffmUpcall(FT_List_Destructor.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_List_Destructor> binder() { return $; }

    /** Creates a {@code FT_List_Destructor} instance from the specified function pointer. */
    static FT_List_Destructor create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_List_Destructor createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_List_Destructor} instance that delegates to the specified callback. */
    static FT_List_Destructor create(FT_List_Destructor instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FT_List_Destructor) (FT_Memory memory, void * data, void * user)} */
    void invoke(@FFMPointer @NativeType("FT_Memory") long memory, @FFMPointer @NativeType("void *") long data, @FFMPointer @NativeType("void *") long user);

}