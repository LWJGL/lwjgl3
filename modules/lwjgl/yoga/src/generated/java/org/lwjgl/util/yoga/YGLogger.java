/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.yoga;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke YGLogger} */
@FunctionalInterface
@NativeType("YGLogger")
public interface YGLogger extends Callback {

    UpcallBinder<YGLogger> $ = ffmUpcall(YGLogger.class, Yoga.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<YGLogger> binder() { return $; }

    /** Creates a {@code YGLogger} instance from the specified function pointer. */
    static YGLogger create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable YGLogger createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code YGLogger} instance that delegates to the specified callback. */
    static YGLogger create(YGLogger instance) { return $.container(instance, instance.address()); }

    /** {@code int (* YGLogger) (YGConfigConstRef config, YGNodeConstRef node, YGLogLevel level, char const * format, va_list args)} */
    int invoke(@FFMPointer @NativeType("YGConfigConstRef") long config, @FFMPointer @NativeType("YGNodeConstRef") long node, @NativeType("YGLogLevel") int level, @FFMPointer @NativeType("char const *") long format, @FFMPointer @NativeType("va_list") long args);

}