/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.linux.drm;

import org.lwjgl.system.*;

import java.lang.invoke.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.libffi.LibFFI.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (int, uint64_t, uint64_t, uint64_t)")
public interface sequence_handlerI extends CallbackI {

    Callback.Descriptor DESCRIPTOR = new Callback.Descriptor(
        sequence_handlerI.class,
        MethodHandles.lookup(),
        apiCreateCIF(
            ffi_type_void,
            ffi_type_sint32, ffi_type_uint64, ffi_type_uint64, ffi_type_uint64
        )
    );

    @Override
    default Callback.Descriptor getDescriptor() { return DESCRIPTOR; }

    @Override
    default void callback(long ret, long args) {
        invoke(
            memGetInt(memGetAddress(args)),
            memGetLong(memGetAddress(args + POINTER_SIZE)),
            memGetLong(memGetAddress(args + 2 * POINTER_SIZE)),
            memGetLong(memGetAddress(args + 3 * POINTER_SIZE))
        );
    }

    /** {@code void (*) (int fd, uint64_t sequence, uint64_t ns, uint64_t user_data)} */
    void invoke(int fd, @NativeType("uint64_t") long sequence, @NativeType("uint64_t") long ns, @NativeType("uint64_t") long user_data);

}