/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.ktx;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke ktxStream_destruct} */
@FunctionalInterface
@NativeType("ktxStream_destruct")
public interface ktxStream_destruct extends Callback {

    UpcallBinder<ktxStream_destruct> $ = ffmUpcall(ktxStream_destruct.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxStream_destruct> binder() { return $; }

    /** Creates a {@code ktxStream_destruct} instance from the specified function pointer. */
    static ktxStream_destruct create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxStream_destruct createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxStream_destruct} instance that delegates to the specified callback. */
    static ktxStream_destruct create(ktxStream_destruct instance) { return $.container(instance, instance.address()); }

    /** {@code void (* ktxStream_destruct) (ktxStream * str)} */
    void invoke(@FFMPointer @NativeType("ktxStream *") long str);

}