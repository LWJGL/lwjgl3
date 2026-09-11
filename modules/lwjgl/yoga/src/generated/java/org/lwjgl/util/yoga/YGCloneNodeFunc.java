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

/** Callback function: {@link #invoke YGCloneNodeFunc} */
@FunctionalInterface
@NativeType("YGCloneNodeFunc")
public interface YGCloneNodeFunc extends Callback {

    UpcallBinder<YGCloneNodeFunc> $ = ffmUpcall(YGCloneNodeFunc.class, Yoga.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<YGCloneNodeFunc> binder() { return $; }

    /** Creates a {@code YGCloneNodeFunc} instance from the specified function pointer. */
    static YGCloneNodeFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable YGCloneNodeFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code YGCloneNodeFunc} instance that delegates to the specified callback. */
    static YGCloneNodeFunc create(YGCloneNodeFunc instance) { return $.container(instance, instance.address()); }

    /** {@code YGNodeRef (* YGCloneNodeFunc) (YGNodeConstRef oldNode, YGNodeConstRef owner, size_t childIndex)} */
    @FFMPointer @NativeType("YGNodeRef") long invoke(@FFMPointer @NativeType("YGNodeConstRef") long oldNode, @FFMPointer @NativeType("YGNodeConstRef") long owner, @FFMPointer @NativeType("size_t") long childIndex);

}