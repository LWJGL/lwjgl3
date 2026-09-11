/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.spvc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke spvc_error_callback} */
@FunctionalInterface
@NativeType("spvc_error_callback")
public interface SpvcErrorCallback extends Callback {

    UpcallBinder<SpvcErrorCallback> $ = ffmUpcall(SpvcErrorCallback.class, Spvc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SpvcErrorCallback> binder() { return $; }

    /** Creates a {@code SpvcErrorCallback} instance from the specified function pointer. */
    static SpvcErrorCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SpvcErrorCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SpvcErrorCallback} instance that delegates to the specified callback. */
    static SpvcErrorCallback create(SpvcErrorCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* spvc_error_callback) (void * userdata, char const * error)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("char const *") long error);

    /**
     * Converts the specified {@code spvc_error_callback} argument to a String.
     *
     * <p>This method may only be used inside a {@code SpvcErrorCallback} invocation.</p>
     *
     * @param error the error argument to decode
     *
     * @return the error message as a String
     */
    public static String getError(long error) {
        return memUTF8(error);
    }

}