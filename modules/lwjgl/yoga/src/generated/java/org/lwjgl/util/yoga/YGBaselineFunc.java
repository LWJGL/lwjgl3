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

/** Callback function: {@link #invoke YGBaselineFunc} */
@FunctionalInterface
@NativeType("YGBaselineFunc")
public interface YGBaselineFunc extends Callback {

    UpcallBinder<YGBaselineFunc> $ = ffmUpcall(YGBaselineFunc.class, Yoga.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<YGBaselineFunc> binder() { return $; }

    /** Creates a {@code YGBaselineFunc} instance from the specified function pointer. */
    static YGBaselineFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable YGBaselineFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code YGBaselineFunc} instance that delegates to the specified callback. */
    static YGBaselineFunc create(YGBaselineFunc instance) { return $.container(instance, instance.address()); }

    /** {@code float (* YGBaselineFunc) (YGNodeConstRef node, float width, float height)} */
    float invoke(@FFMPointer @NativeType("YGNodeConstRef") long node, float width, float height);

}