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
        void set_platform_data(@FFMPointer long _data);
        @FFMPointer long get_internal_data();
        long override_internal_texture_ptr(@FFMUnsigned short _handle, long _ptr, @FFMUnsigned short _layerIndex);
        long override_internal_texture(@FFMUnsigned short _handle, @FFMUnsigned short _width, @FFMUnsigned short _height, @FFMUnsigned byte _numMips, @FFMUnsigned int _format, long _flags);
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

    // --- [ bgfx_set_platform_data ] ---

    /** {@code void bgfx_set_platform_data(bgfx_platform_data_t const * _data)} */
    public static void bgfx_set_platform_data(@NativeType("bgfx_platform_data_t const *") BGFXPlatformData _data) {
        $.set_platform_data(_data.address());
    }

    // --- [ bgfx_get_internal_data ] ---

    /** {@code bgfx_internal_data_t const * bgfx_get_internal_data(void)} */
    public static @Nullable @NativeType("bgfx_internal_data_t const *") BGFXInternalData bgfx_get_internal_data() {
        var __result = $.get_internal_data();
        return BGFXInternalData.createSafe(__result);
    }

    // --- [ bgfx_override_internal_texture_ptr ] ---

    /** {@code uintptr_t bgfx_override_internal_texture_ptr(bgfx_texture_handle_t _handle, uintptr_t _ptr, uint16_t _layerIndex)} */
    public static @NativeType("uintptr_t") long bgfx_override_internal_texture_ptr(@NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uintptr_t") long _ptr, @NativeType("uint16_t") short _layerIndex) {
        return $.override_internal_texture_ptr(_handle, _ptr, _layerIndex);
    }

    // --- [ bgfx_override_internal_texture ] ---

    /** {@code uintptr_t bgfx_override_internal_texture(bgfx_texture_handle_t _handle, uint16_t _width, uint16_t _height, uint8_t _numMips, bgfx_texture_format_t _format, uint64_t _flags)} */
    public static @NativeType("uintptr_t") long bgfx_override_internal_texture(@NativeType("bgfx_texture_handle_t") short _handle, @NativeType("uint16_t") int _width, @NativeType("uint16_t") int _height, @NativeType("uint8_t") int _numMips, @NativeType("bgfx_texture_format_t") int _format, @NativeType("uint64_t") long _flags) {
        return $.override_internal_texture(_handle, (short)_width, (short)_height, (byte)_numMips, _format, _flags);
    }

}