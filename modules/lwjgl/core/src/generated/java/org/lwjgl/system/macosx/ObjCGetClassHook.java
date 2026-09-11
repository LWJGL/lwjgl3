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

/** Callback function: {@link #invoke objc_hook_getClass} */
@FunctionalInterface
@NativeType("objc_hook_getClass")
public interface ObjCGetClassHook extends Callback {

    UpcallBinder<ObjCGetClassHook> $ = ffmUpcall(ObjCGetClassHook.class, ObjCRuntime.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ObjCGetClassHook> binder() { return $; }

    /** Creates a {@code ObjCGetClassHook} instance from the specified function pointer. */
    static ObjCGetClassHook create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ObjCGetClassHook createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ObjCGetClassHook} instance that delegates to the specified callback. */
    static ObjCGetClassHook create(ObjCGetClassHook instance) { return $.container(instance, instance.address()); }

    /** {@code BOOL (* objc_hook_getClass) (char const * name, Class * outClass)} */
    @NativeType("BOOL") boolean invoke(@FFMPointer @NativeType("char const *") long name, @FFMPointer @NativeType("Class *") long outClass);

}