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

/** Callback function: {@link #invoke FT_Module_Requester} */
@FunctionalInterface
@NativeType("FT_Module_Requester")
public interface FT_Module_Requester extends Callback {

    UpcallBinder<FT_Module_Requester> $ = ffmUpcall(FT_Module_Requester.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Module_Requester> binder() { return $; }

    /** Creates a {@code FT_Module_Requester} instance from the specified function pointer. */
    static FT_Module_Requester create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Module_Requester createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Module_Requester} instance that delegates to the specified callback. */
    static FT_Module_Requester create(FT_Module_Requester instance) { return $.container(instance, instance.address()); }

    /** {@code FT_Module_Interface (* FT_Module_Requester) (FT_Module module, char const * name)} */
    @FFMPointer @NativeType("FT_Module_Interface") long invoke(@FFMPointer @NativeType("FT_Module") long module, @FFMPointer @NativeType("char const *") long name);

}