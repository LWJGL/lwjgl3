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

/** Callback function: {@link #invoke FT_Generic_Finalizer} */
@FunctionalInterface
@NativeType("FT_Generic_Finalizer")
public interface FT_Generic_Finalizer extends Callback {

    UpcallBinder<FT_Generic_Finalizer> $ = ffmUpcall(FT_Generic_Finalizer.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FT_Generic_Finalizer> binder() { return $; }

    /** Creates a {@code FT_Generic_Finalizer} instance from the specified function pointer. */
    static FT_Generic_Finalizer create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FT_Generic_Finalizer createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FT_Generic_Finalizer} instance that delegates to the specified callback. */
    static FT_Generic_Finalizer create(FT_Generic_Finalizer instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FT_Generic_Finalizer) (void * object)} */
    void invoke(@FFMPointer @NativeType("void *") long object);

}