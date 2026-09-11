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

/** Callback function: {@link #invoke YGMeasureFunc} */
@FunctionalInterface
@NativeType("YGMeasureFunc")
public interface YGMeasureFunc extends Callback {

    UpcallBinder<YGMeasureFunc> $ = ffmUpcall(YGMeasureFunc.class, Yoga.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<YGMeasureFunc> binder() { return $; }

    /** Creates a {@code YGMeasureFunc} instance from the specified function pointer. */
    static YGMeasureFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable YGMeasureFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code YGMeasureFunc} instance that delegates to the specified callback. */
    static YGMeasureFunc create(YGMeasureFunc instance) { return $.container(instance, instance.address()); }

    /** {@code YGSize (* YGMeasureFunc) (YGNodeConstRef node, float width, YGMeasureMode widthMode, float height, YGMeasureMode heightMode)} */
    void invoke(@FFMPointer @NativeType("YGNodeConstRef") long node, float width, @NativeType("YGMeasureMode") int widthMode, float height, @NativeType("YGMeasureMode") int heightMode, @FFMUpcallReturn YGSize __result);

}