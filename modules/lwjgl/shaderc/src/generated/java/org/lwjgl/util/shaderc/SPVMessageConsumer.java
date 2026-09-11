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

/** Callback function: {@link #invoke spv_message_consumer} */
@FunctionalInterface
@NativeType("spv_message_consumer")
public interface SPVMessageConsumer extends Callback {

    UpcallBinder<SPVMessageConsumer> $ = ffmUpcall(SPVMessageConsumer.class, Shaderc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SPVMessageConsumer> binder() { return $; }

    /** Creates a {@code SPVMessageConsumer} instance from the specified function pointer. */
    static SPVMessageConsumer create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SPVMessageConsumer createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SPVMessageConsumer} instance that delegates to the specified callback. */
    static SPVMessageConsumer create(SPVMessageConsumer instance) { return $.container(instance, instance.address()); }

    /** {@code void (* spv_message_consumer) (spv_message_level_t level, char const * source, spv_position_t const * position, char const * message)} */
    void invoke(@NativeType("spv_message_level_t") int level, @FFMPointer @NativeType("char const *") long source, @FFMPointer @NativeType("spv_position_t const *") long position, @FFMPointer @NativeType("char const *") long message);

}