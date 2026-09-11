/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.macosx;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke objc_hook_lazyClassNamer} */
@FunctionalInterface
@NativeType("objc_hook_lazyClassNamer")
public interface ObjCLazyClassNamer extends Callback {

    UpcallBinder<ObjCLazyClassNamer> $ = ffmUpcall(ObjCLazyClassNamer.class, ObjCRuntime.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ObjCLazyClassNamer> binder() { return $; }

    /** Creates a {@code ObjCLazyClassNamer} instance from the specified function pointer. */
    static ObjCLazyClassNamer create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ObjCLazyClassNamer createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ObjCLazyClassNamer} instance that delegates to the specified callback. */
    static ObjCLazyClassNamer create(ObjCLazyClassNamer instance) { return $.container(instance, instance.address()); }

    /** {@code char const * (* objc_hook_lazyClassNamer) (Class cls)} */
    @FFMPointer @NativeType("char const *") long invoke(@FFMPointer @NativeType("Class") long cls);

}