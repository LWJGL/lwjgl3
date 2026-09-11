/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.jemalloc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (void *, char const *)")
public interface MallocMessageCallback extends Callback {

    UpcallBinder<MallocMessageCallback> $ = ffmUpcall(MallocMessageCallback.class, JEmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<MallocMessageCallback> binder() { return $; }

    /** Creates a {@code MallocMessageCallback} instance from the specified function pointer. */
    static MallocMessageCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable MallocMessageCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code MallocMessageCallback} instance that delegates to the specified callback. */
    static MallocMessageCallback create(MallocMessageCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (void * cbopaque, char const * s)} */
    void invoke(@FFMPointer @NativeType("void *") long cbopaque, @FFMPointer @NativeType("char const *") long s);

    /**
     * Converts the specified {@link MallocMessageCallback} arguments to a String.
     *
     * <p>This method may only be used inside a MallocMessageCallback invocation.</p>
     *
     * @param s the MallocMessageCallback {@code s} argument
     *
     * @return the message as a String
     */
    public static String getMessage(long s) {
        return memASCII(s);
    }

}