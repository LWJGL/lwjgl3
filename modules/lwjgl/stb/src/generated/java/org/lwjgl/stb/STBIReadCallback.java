/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("int (*) (void *, char *, int)")
public interface STBIReadCallback extends Callback {

    UpcallBinder<STBIReadCallback> $ = ffmUpcall(STBIReadCallback.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIReadCallback> binder() { return $; }

    /** Creates a {@code STBIReadCallback} instance from the specified function pointer. */
    static STBIReadCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIReadCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIReadCallback} instance that delegates to the specified callback. */
    static STBIReadCallback create(STBIReadCallback instance) { return $.container(instance, instance.address()); }

    /** {@code int (*) (void * user, char * data, int size)} */
    int invoke(@FFMPointer @NativeType("void *") long user, @FFMPointer @NativeType("char *") long data, int size);

    /**
     * Converts the specified {@link STBIReadCallback} arguments to a ByteBuffer.
     *
     * <p>This method may only be used inside a STBIReadCallback invocation.</p>
     *
     * @param data the STBIReadCallback {@code data} argument
     * @param size the STBIReadCallback {@code size} argument
     *
     * @return the data as a ByteBuffer
     */
    public static ByteBuffer getData(long data, int size) {
        return memByteBuffer(data, size);
    }

}