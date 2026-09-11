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

/** Callback function: {@link #invoke FT_Module_Constructor} */
@FunctionalInterface
@NativeType("FT_Module_Constructor")
public interface FT_Module_Constructor extends Callback {

    UpcallBinder<FT_Module_Constructor> $ = ffmUpcall(FT_Module_Constructor.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Module_Constructor> binder() { return $; }

    /** Creates a {@code FT_Module_Constructor} instance from the specified function pointer. */
    static FT_Module_Constructor create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Module_Constructor createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Module_Constructor} instance that delegates to the specified callback. */
    static FT_Module_Constructor create(FT_Module_Constructor instance) { return $.container(instance, instance.address()); }

    /** {@code FT_Error (* FT_Module_Constructor) (FT_Module module)} */
    @NativeType("FT_Error") int invoke(@FFMPointer @NativeType("FT_Module") long module);

}