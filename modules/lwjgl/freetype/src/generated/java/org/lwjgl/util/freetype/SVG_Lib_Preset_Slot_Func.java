/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.freetype;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke SVG_Lib_Preset_Slot_Func} */
@FunctionalInterface
@NativeType("SVG_Lib_Preset_Slot_Func")
public interface SVG_Lib_Preset_Slot_Func extends Callback {

    UpcallBinder<SVG_Lib_Preset_Slot_Func> $ = ffmUpcall(SVG_Lib_Preset_Slot_Func.class, FreeType.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SVG_Lib_Preset_Slot_Func> binder() { return $; }

    /** Creates a {@code SVG_Lib_Preset_Slot_Func} instance from the specified function pointer. */
    static SVG_Lib_Preset_Slot_Func create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SVG_Lib_Preset_Slot_Func createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SVG_Lib_Preset_Slot_Func} instance that delegates to the specified callback. */
    static SVG_Lib_Preset_Slot_Func create(SVG_Lib_Preset_Slot_Func instance) { return $.container(instance, instance.address()); }

    /** {@code FT_Error (* SVG_Lib_Preset_Slot_Func) (FT_GlyphSlot slot, FT_Bool cache, FT_Pointer * state)} */
    @NativeType("FT_Error") int invoke(@FFMPointer @NativeType("FT_GlyphSlot") long slot, @NativeType("FT_Bool") boolean cache, @FFMPointer @NativeType("FT_Pointer *") long state);

}