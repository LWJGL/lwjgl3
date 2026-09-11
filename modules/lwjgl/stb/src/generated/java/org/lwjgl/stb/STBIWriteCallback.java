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

/** Callback function: {@link #invoke stbi_write_func *} */
@FunctionalInterface
@NativeType("stbi_write_func *")
public interface STBIWriteCallback extends Callback {

    UpcallBinder<STBIWriteCallback> $ = ffmUpcall(STBIWriteCallback.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIWriteCallback> binder() { return $; }

    /** Creates a {@code STBIWriteCallback} instance from the specified function pointer. */
    static STBIWriteCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIWriteCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIWriteCallback} instance that delegates to the specified callback. */
    static STBIWriteCallback create(STBIWriteCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* stbi_write_func *) (void * context, void * data, int size)} */
    void invoke(@FFMPointer @NativeType("void *") long context, @FFMPointer @NativeType("void *") long data, int size);

    /**
     * Converts the specified {@link STBIWriteCallback} arguments to a ByteBuffer.
     *
     * <p>This method may only be used inside a STBIWriteCallback invocation.</p>
     *
     * @param data the STBIWriteCallback {@code data} argument
     * @param size the STBIWriteCallback {@code size} argument
     *
     * @return the data as a ByteBuffer
     */
    public static ByteBuffer getData(long data, int size) {
        return memByteBuffer(data, size);
    }

}