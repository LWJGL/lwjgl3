/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.zstd;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke ZSTD_sequenceProducer_F} */
@FunctionalInterface
@NativeType("ZSTD_sequenceProducer_F")
public interface ZSTDSequenceProducer extends Callback {

    UpcallBinder<ZSTDSequenceProducer> $ = ffmUpcall(ZSTDSequenceProducer.class, Zstd.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ZSTDSequenceProducer> binder() { return $; }

    /** Creates a {@code ZSTDSequenceProducer} instance from the specified function pointer. */
    static ZSTDSequenceProducer create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ZSTDSequenceProducer createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ZSTDSequenceProducer} instance that delegates to the specified callback. */
    static ZSTDSequenceProducer create(ZSTDSequenceProducer instance) { return $.container(instance, instance.address()); }

    /** {@code size_t (* ZSTD_sequenceProducer_F) (void * sequenceProducerState, ZSTD_Sequence * outSeqs, size_t outSeqsCapacity, void const * src, size_t srcSize, void const * dict, size_t dictSize, int compressionLevel, size_t windowSize)} */
    @FFMPointer @NativeType("size_t") long invoke(@FFMPointer @NativeType("void *") long sequenceProducerState, @FFMPointer @NativeType("ZSTD_Sequence *") long outSeqs, @FFMPointer @NativeType("size_t") long outSeqsCapacity, @FFMPointer @NativeType("void const *") long src, @FFMPointer @NativeType("size_t") long srcSize, @FFMPointer @NativeType("void const *") long dict, @FFMPointer @NativeType("size_t") long dictSize, int compressionLevel, @FFMPointer @NativeType("size_t") long windowSize);

}