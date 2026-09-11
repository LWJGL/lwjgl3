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

/** Callback function: {@link #invoke op_decode_cb_func} */
@FunctionalInterface
@NativeType("op_decode_cb_func")
public interface OPDecodeCBFunc extends Callback {

    UpcallBinder<OPDecodeCBFunc> $ = ffmUpcall(OPDecodeCBFunc.class, Opus.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<OPDecodeCBFunc> binder() { return $; }

    /** Creates a {@code OPDecodeCBFunc} instance from the specified function pointer. */
    static OPDecodeCBFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable OPDecodeCBFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code OPDecodeCBFunc} instance that delegates to the specified callback. */
    static OPDecodeCBFunc create(OPDecodeCBFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* op_decode_cb_func) (void * _ctx, OpusMSDecoder * _decoder, void * _pcm, ogg_packet const * _op, int _nsamples, int _nchannels, int _format, int _li)} */
    int invoke(@FFMPointer @NativeType("void *") long _ctx, @FFMPointer @NativeType("OpusMSDecoder *") long _decoder, @FFMPointer @NativeType("void *") long _pcm, @FFMPointer @NativeType("ogg_packet const *") long _op, int _nsamples, int _nchannels, int _format, int _li);

}