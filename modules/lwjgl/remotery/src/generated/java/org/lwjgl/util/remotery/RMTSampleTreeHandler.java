/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.remotery;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke rmtSampleTreeHandlerPtr} */
@FunctionalInterface
@NativeType("rmtSampleTreeHandlerPtr")
public interface RMTSampleTreeHandler extends Callback {

    UpcallBinder<RMTSampleTreeHandler> $ = ffmUpcall(RMTSampleTreeHandler.class, Remotery.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<RMTSampleTreeHandler> binder() { return $; }

    /** Creates a {@code RMTSampleTreeHandler} instance from the specified function pointer. */
    static RMTSampleTreeHandler create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable RMTSampleTreeHandler createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code RMTSampleTreeHandler} instance that delegates to the specified callback. */
    static RMTSampleTreeHandler create(RMTSampleTreeHandler instance) { return $.container(instance, instance.address()); }

    /** {@code void (* rmtSampleTreeHandlerPtr) (void * cbk_context, rmtSampleTree * sample_tree)} */
    void invoke(@FFMPointer @NativeType("void *") long cbk_context, @FFMPointer @NativeType("rmtSampleTree *") long sample_tree);

}