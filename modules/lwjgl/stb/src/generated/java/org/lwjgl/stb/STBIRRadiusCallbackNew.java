/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke stbir__radius_callback_new *} */
@FunctionalInterface
@NativeType("stbir__radius_callback_new *")
public interface STBIRRadiusCallbackNew extends Callback {

    UpcallBinder<STBIRRadiusCallbackNew> $ = ffmUpcall(STBIRRadiusCallbackNew.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIRRadiusCallbackNew> binder() { return $; }

    /** Creates a {@code STBIRRadiusCallbackNew} instance from the specified function pointer. */
    static STBIRRadiusCallbackNew create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIRRadiusCallbackNew createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIRRadiusCallbackNew} instance that delegates to the specified callback. */
    static STBIRRadiusCallbackNew create(STBIRRadiusCallbackNew instance) { return $.container(instance, instance.address()); }

    /** {@code stbir_real (* stbir__radius_callback_new *) (stbir_real scale, stbir_real inv_scale, int is_upsample, void * user_data)} */
    @NativeType("stbir_real") double invoke(@NativeType("stbir_real") double scale, @NativeType("stbir_real") double inv_scale, @FFMBooleanInt @NativeType("int") boolean is_upsample, @FFMPointer @NativeType("void *") long user_data);

}