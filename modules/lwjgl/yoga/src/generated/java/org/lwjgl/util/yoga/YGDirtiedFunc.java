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

/** Callback function: {@link #invoke YGDirtiedFunc} */
@FunctionalInterface
@NativeType("YGDirtiedFunc")
public interface YGDirtiedFunc extends Callback {

    UpcallBinder<YGDirtiedFunc> $ = ffmUpcall(YGDirtiedFunc.class, Yoga.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<YGDirtiedFunc> binder() { return $; }

    /** Creates a {@code YGDirtiedFunc} instance from the specified function pointer. */
    static YGDirtiedFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable YGDirtiedFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code YGDirtiedFunc} instance that delegates to the specified callback. */
    static YGDirtiedFunc create(YGDirtiedFunc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* YGDirtiedFunc) (YGNodeConstRef node)} */
    void invoke(@FFMPointer @NativeType("YGNodeConstRef") long node);

}