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

/** Callback function: {@link #invoke FT_Module_Destructor} */
@FunctionalInterface
@NativeType("FT_Module_Destructor")
public interface FT_Module_Destructor extends Callback {

    UpcallBinder<FT_Module_Destructor> $ = ffmUpcall(FT_Module_Destructor.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Module_Destructor> binder() { return $; }

    /** Creates a {@code FT_Module_Destructor} instance from the specified function pointer. */
    static FT_Module_Destructor create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Module_Destructor createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Module_Destructor} instance that delegates to the specified callback. */
    static FT_Module_Destructor create(FT_Module_Destructor instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FT_Module_Destructor) (FT_Module module)} */
    void invoke(@FFMPointer @NativeType("FT_Module") long module);

}