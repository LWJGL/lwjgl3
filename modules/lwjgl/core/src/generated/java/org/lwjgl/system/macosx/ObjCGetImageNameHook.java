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

/** Callback function: {@link #invoke objc_hook_getImageName} */
@FunctionalInterface
@NativeType("objc_hook_getImageName")
public interface ObjCGetImageNameHook extends Callback {

    UpcallBinder<ObjCGetImageNameHook> $ = ffmUpcall(ObjCGetImageNameHook.class, ObjCRuntime.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ObjCGetImageNameHook> binder() { return $; }

    /** Creates a {@code ObjCGetImageNameHook} instance from the specified function pointer. */
    static ObjCGetImageNameHook create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ObjCGetImageNameHook createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ObjCGetImageNameHook} instance that delegates to the specified callback. */
    static ObjCGetImageNameHook create(ObjCGetImageNameHook instance) { return $.container(instance, instance.address()); }

    /** {@code BOOL (* objc_hook_getImageName) (Class cls, char const ** outImageName)} */
    @NativeType("BOOL") boolean invoke(@FFMPointer @NativeType("Class") long cls, @FFMPointer @NativeType("char const **") long outImageName);

}