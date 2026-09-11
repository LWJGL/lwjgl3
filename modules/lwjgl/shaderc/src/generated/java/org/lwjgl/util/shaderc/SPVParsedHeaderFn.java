/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.shaderc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke spv_parsed_header_fn_t} */
@FunctionalInterface
@NativeType("spv_parsed_header_fn_t")
public interface SPVParsedHeaderFn extends Callback {

    UpcallBinder<SPVParsedHeaderFn> $ = ffmUpcall(SPVParsedHeaderFn.class, Shaderc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SPVParsedHeaderFn> binder() { return $; }

    /** Creates a {@code SPVParsedHeaderFn} instance from the specified function pointer. */
    static SPVParsedHeaderFn create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SPVParsedHeaderFn createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SPVParsedHeaderFn} instance that delegates to the specified callback. */
    static SPVParsedHeaderFn create(SPVParsedHeaderFn instance) { return $.container(instance, instance.address()); }

    /** {@code spv_result_t (* spv_parsed_header_fn_t) (void * user_data, spv_endianness_t endian, uint32_t magic, uint32_t version, uint32_t generator, uint32_t id_bound, uint32_t reserved)} */
    @NativeType("spv_result_t") int invoke(@FFMPointer @NativeType("void *") long user_data, @NativeType("spv_endianness_t") int endian, @NativeType("uint32_t") int magic, @NativeType("uint32_t") int version, @NativeType("uint32_t") int generator, @NativeType("uint32_t") int id_bound, @NativeType("uint32_t") int reserved);

}