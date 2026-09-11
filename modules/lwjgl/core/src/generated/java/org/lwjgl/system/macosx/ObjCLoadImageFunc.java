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

/** Callback function: {@link #invoke objc_func_loadImage} */
@FunctionalInterface
@NativeType("objc_func_loadImage")
public interface ObjCLoadImageFunc extends Callback {

    UpcallBinder<ObjCLoadImageFunc> $ = ffmUpcall(ObjCLoadImageFunc.class, ObjCRuntime.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ObjCLoadImageFunc> binder() { return $; }

    /** Creates a {@code ObjCLoadImageFunc} instance from the specified function pointer. */
    static ObjCLoadImageFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ObjCLoadImageFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ObjCLoadImageFunc} instance that delegates to the specified callback. */
    static ObjCLoadImageFunc create(ObjCLoadImageFunc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* objc_func_loadImage) (struct mach_header const * header)} */
    void invoke(@FFMPointer @NativeType("struct mach_header const *") long header);

}