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

/** Callback function: {@link #invoke ope_packet_func} */
@FunctionalInterface
@NativeType("ope_packet_func")
public interface OPEPacketFunc extends Callback {

    UpcallBinder<OPEPacketFunc> $ = ffmUpcall(OPEPacketFunc.class, Opus.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<OPEPacketFunc> binder() { return $; }

    /** Creates a {@code OPEPacketFunc} instance from the specified function pointer. */
    static OPEPacketFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable OPEPacketFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code OPEPacketFunc} instance that delegates to the specified callback. */
    static OPEPacketFunc create(OPEPacketFunc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* ope_packet_func) (void * user_data, unsigned char const * packet_ptr, opus_int32 packet_len, opus_uint32 flags)} */
    void invoke(@FFMPointer @NativeType("void *") long user_data, @FFMPointer @NativeType("unsigned char const *") long packet_ptr, @NativeType("opus_int32") int packet_len, @NativeType("opus_uint32") int flags);

}