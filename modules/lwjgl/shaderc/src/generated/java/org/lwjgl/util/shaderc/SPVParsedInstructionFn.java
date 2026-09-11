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

/** Callback function: {@link #invoke spv_parsed_instruction_fn_t} */
@FunctionalInterface
@NativeType("spv_parsed_instruction_fn_t")
public interface SPVParsedInstructionFn extends Callback {

    UpcallBinder<SPVParsedInstructionFn> $ = ffmUpcall(SPVParsedInstructionFn.class, Shaderc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SPVParsedInstructionFn> binder() { return $; }

    /** Creates a {@code SPVParsedInstructionFn} instance from the specified function pointer. */
    static SPVParsedInstructionFn create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SPVParsedInstructionFn createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SPVParsedInstructionFn} instance that delegates to the specified callback. */
    static SPVParsedInstructionFn create(SPVParsedInstructionFn instance) { return $.container(instance, instance.address()); }

    /** {@code spv_result_t (* spv_parsed_instruction_fn_t) (void * user_data, spv_parsed_instruction_t const * parsed_instruction)} */
    @NativeType("spv_result_t") int invoke(@FFMPointer @NativeType("void *") long user_data, @FFMPointer @NativeType("spv_parsed_instruction_t const *") long parsed_instruction);

}