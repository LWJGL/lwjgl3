/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.bgfx;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class BGFXPlatform {

    public static final Binding $ = ffmGenerate(Binding.class, BGFX.LIBRARY_CONFIG);

    @FFMPrefix("bgfx_")
    public interface Binding {
        int render_frame(int _msecs);
        @FFMPointer long get_internal_data();
    }

    public static final int
        BGFX_RENDER_FRAME_NO_CONTEXT = 0,
        BGFX_RENDER_FRAME_RENDER     = 1,
        BGFX_RENDER_FRAME_TIMEOUT    = 2,
        BGFX_RENDER_FRAME_EXITING    = 3,
        BGFX_RENDER_FRAME_COUNT      = 4;

    protected BGFXPlatform() {
        throw new UnsupportedOperationException();
    }

    // --- [ bgfx_render_frame ] ---

    /** {@code bgfx_render_frame_t bgfx_render_frame(int32_t _msecs)} */
    public static @NativeType("bgfx_render_frame_t") int bgfx_render_frame(@NativeType("int32_t") int _msecs) {
        return $.render_frame(_msecs);
    }

    // --- [ bgfx_get_internal_data ] ---

    /** {@code bgfx_internal_data_t const * bgfx_get_internal_data(void)} */
    public static @Nullable @NativeType("bgfx_internal_data_t const *") BGFXInternalData bgfx_get_internal_data() {
        var __result = $.get_internal_data();
        return BGFXInternalData.createSafe(__result);
    }

}