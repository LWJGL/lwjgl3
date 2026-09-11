/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nuklear;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke nk_query_font_glyph_f} */
@FunctionalInterface
@NativeType("nk_query_font_glyph_f")
public interface NkQueryFontGlyphCallback extends Callback {

    UpcallBinder<NkQueryFontGlyphCallback> $ = ffmUpcall(NkQueryFontGlyphCallback.class, Nuklear.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<NkQueryFontGlyphCallback> binder() { return $; }

    /** Creates a {@code NkQueryFontGlyphCallback} instance from the specified function pointer. */
    static NkQueryFontGlyphCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable NkQueryFontGlyphCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code NkQueryFontGlyphCallback} instance that delegates to the specified callback. */
    static NkQueryFontGlyphCallback create(NkQueryFontGlyphCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* nk_query_font_glyph_f) (nk_handle handle, float font_height, struct nk_user_font_glyph * glyph, nk_rune codepoint, nk_rune next_codepoint)} */
    void invoke(@FFMPointer @NativeType("nk_handle") long handle, float font_height, @FFMPointer @NativeType("struct nk_user_font_glyph *") long glyph, @NativeType("nk_rune") int codepoint, @NativeType("nk_rune") int next_codepoint);

}