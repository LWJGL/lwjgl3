/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.opus;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke ope_write_func} */
@FunctionalInterface
@NativeType("ope_write_func")
public interface OPEWriteFunc extends Callback {

    UpcallBinder<OPEWriteFunc> $ = ffmUpcall(OPEWriteFunc.class, Opus.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<OPEWriteFunc> binder() { return $; }

    /** Creates a {@code OPEWriteFunc} instance from the specified function pointer. */
    static OPEWriteFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable OPEWriteFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code OPEWriteFunc} instance that delegates to the specified callback. */
    static OPEWriteFunc create(OPEWriteFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* ope_write_func) (void * user_data, unsigned char const * ptr, opus_int32 len)} */
    int invoke(@FFMPointer @NativeType("void *") long user_data, @FFMPointer @NativeType("unsigned char const *") long ptr, @NativeType("opus_int32") int len);

}