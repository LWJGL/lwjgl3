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

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("unsigned char * (*) (unsigned char *, int, int *, int)")
public interface STBIZlibCompress extends Callback {

    UpcallBinder<STBIZlibCompress> $ = ffmUpcall(STBIZlibCompress.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIZlibCompress> binder() { return $; }

    /** Creates a {@code STBIZlibCompress} instance from the specified function pointer. */
    static STBIZlibCompress create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIZlibCompress createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIZlibCompress} instance that delegates to the specified callback. */
    static STBIZlibCompress create(STBIZlibCompress instance) { return $.container(instance, instance.address()); }

    /** {@code unsigned char * (*) (unsigned char * data, int data_len, int * out_len, int quality)} */
    @FFMPointer @NativeType("unsigned char *") long invoke(@FFMPointer @NativeType("unsigned char *") long data, int data_len, @FFMPointer @NativeType("int *") long out_len, int quality);

}