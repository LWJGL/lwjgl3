/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLSurface {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long CreateSurface(int width, int height, @FFMUnsigned int format);
        @FFMPointer long CreateSurfaceFrom(int width, int height, @FFMUnsigned int format, @FFMNullable @FFMPointer long pixels, int pitch);
        void DestroySurface(@FFMPointer long surface);
        int GetSurfaceProperties(@FFMPointer long surface);
        boolean SetSurfaceColorspace(@FFMPointer long surface, @FFMUnsigned int colorspace);
        int GetSurfaceColorspace(@FFMPointer long surface);
        @FFMPointer long CreateSurfacePalette(@FFMPointer long surface);
        boolean SetSurfacePalette(@FFMPointer long surface, @FFMNullable @FFMPointer long palette);
        @FFMPointer long GetSurfacePalette(@FFMPointer long surface);
        boolean AddSurfaceAlternateImage(@FFMPointer long surface, @FFMPointer long image);
        boolean SurfaceHasAlternateImages(@FFMPointer long surface);
        @FFMPointer long GetSurfaceImages(@FFMPointer long surface, @FFMPointer long count);
        void RemoveSurfaceAlternateImages(@FFMPointer long surface);
        boolean LockSurface(@FFMPointer long surface);
        void UnlockSurface(@FFMPointer long surface);
        @FFMPointer long LoadSurface_IO(@FFMPointer long src, boolean closeio);
        @FFMPointer long LoadSurface(@FFMPointer long file);
        @FFMPointer long LoadBMP_IO(@FFMPointer long src, boolean closeio);
        @FFMPointer long LoadBMP(@FFMPointer long file);
        boolean SaveBMP_IO(@FFMPointer long surface, @FFMPointer long dst, boolean closeio);
        boolean SaveBMP(@FFMPointer long surface, @FFMPointer long file);
        @FFMPointer long LoadPNG_IO(@FFMPointer long src, boolean closeio);
        @FFMPointer long LoadPNG(@FFMPointer long file);
        boolean SavePNG_IO(@FFMPointer long surface, @FFMPointer long dst, boolean closeio);
        boolean SavePNG(@FFMPointer long surface, @FFMPointer long file);
        boolean SetSurfaceRLE(@FFMPointer long surface, boolean enabled);
        boolean SurfaceHasRLE(@FFMPointer long surface);
        boolean SetSurfaceColorKey(@FFMPointer long surface, boolean enabled, @FFMUnsigned int key);
        boolean SurfaceHasColorKey(@FFMPointer long surface);
        boolean GetSurfaceColorKey(@FFMPointer long surface, @FFMNullable @FFMPointer long key);
        boolean SetSurfaceColorMod(@FFMPointer long surface, @FFMUnsigned byte r, @FFMUnsigned byte g, @FFMUnsigned byte b);
        boolean GetSurfaceColorMod(@FFMPointer long surface, @FFMNullable @FFMPointer long r, @FFMNullable @FFMPointer long g, @FFMNullable @FFMPointer long b);
        boolean SetSurfaceAlphaMod(@FFMPointer long surface, @FFMUnsigned byte alpha);
        boolean GetSurfaceAlphaMod(@FFMPointer long surface, @FFMNullable @FFMPointer long alpha);
        boolean SetSurfaceBlendMode(@FFMPointer long surface, @FFMUnsigned int blendMode);
        boolean GetSurfaceBlendMode(@FFMPointer long surface, @FFMNullable @FFMPointer long blendMode);
        boolean SetSurfaceClipRect(@FFMPointer long surface, @FFMPointer long rect);
        boolean GetSurfaceClipRect(@FFMPointer long surface, @FFMPointer long rect);
        boolean FlipSurface(@FFMPointer long surface, @FFMUnsigned int flip);
        @FFMPointer long RotateSurface(@FFMPointer long surface, float angle);
        @FFMPointer long DuplicateSurface(@FFMPointer long surface);
        @FFMPointer long ScaleSurface(@FFMPointer long surface, int width, int height, int scaleMode);
        @FFMPointer long ConvertSurface(@FFMPointer long surface, @FFMUnsigned int format);
        @FFMPointer long ConvertSurfaceAndColorspace(@FFMPointer long surface, @FFMUnsigned int format, @FFMNullable @FFMPointer long palette, @FFMUnsigned int colorspace, @FFMUnsigned int props);
        boolean ConvertPixels(int width, int height, @FFMUnsigned int src_format, @FFMPointer long src, int src_pitch, @FFMUnsigned int dst_format, @FFMPointer long dst, int dst_pitch);
        boolean ConvertPixelsAndColorspace(int width, int height, @FFMUnsigned int src_format, @FFMUnsigned int src_colorspace, @FFMUnsigned int src_properties, @FFMPointer long src, int src_pitch, @FFMUnsigned int dst_format, @FFMUnsigned int dst_colorspace, @FFMUnsigned int dst_properties, @FFMPointer long dst, int dst_pitch);
        boolean PremultiplyAlpha(int width, int height, @FFMUnsigned int src_format, @FFMPointer long src, int src_pitch, @FFMUnsigned int dst_format, @FFMPointer long dst, int dst_pitch, boolean linear);
        boolean PremultiplySurfaceAlpha(@FFMPointer long surface, boolean linear);
        boolean ClearSurface(@FFMPointer long surface, float r, float g, float b, float a);
        boolean FillSurfaceRect(@FFMPointer long dst, @FFMNullable @FFMPointer long rect, @FFMUnsigned int color);
        boolean FillSurfaceRects(@FFMPointer long dst, @FFMPointer long rects, int count, @FFMUnsigned int color);
        boolean BlitSurface(@FFMPointer long src, @FFMNullable @FFMPointer long srcrect, @FFMPointer long dst, @FFMNullable @FFMPointer long dstrect);
        boolean BlitSurfaceUnchecked(@FFMPointer long src, @FFMPointer long srcrect, @FFMPointer long dst, @FFMPointer long dstrect);
        boolean BlitSurfaceScaled(@FFMPointer long src, @FFMNullable @FFMPointer long srcrect, @FFMPointer long dst, @FFMNullable @FFMPointer long dstrect, int scaleMode);
        boolean BlitSurfaceUncheckedScaled(@FFMPointer long src, @FFMPointer long srcrect, @FFMPointer long dst, @FFMPointer long dstrect, int scaleMode);
        boolean StretchSurface(@FFMPointer long src, @FFMNullable @FFMPointer long srcrect, @FFMPointer long dst, @FFMNullable @FFMPointer long dstrect, int scaleMode);
        boolean BlitSurfaceTiled(@FFMPointer long src, @FFMNullable @FFMPointer long srcrect, @FFMPointer long dst, @FFMNullable @FFMPointer long dstrect);
        boolean BlitSurfaceTiledWithScale(@FFMPointer long src, @FFMNullable @FFMPointer long srcrect, float scale, int scaleMode, @FFMPointer long dst, @FFMNullable @FFMPointer long dstrect);
        boolean BlitSurface9Grid(@FFMPointer long src, @FFMNullable @FFMPointer long srcrect, int left_width, int right_width, int top_height, int bottom_height, float scale, int scaleMode, @FFMPointer long dst, @FFMNullable @FFMPointer long dstrect);
        int MapSurfaceRGB(@FFMPointer long surface, @FFMUnsigned byte r, @FFMUnsigned byte g, @FFMUnsigned byte b);
        int MapSurfaceRGBA(@FFMPointer long surface, @FFMUnsigned byte r, @FFMUnsigned byte g, @FFMUnsigned byte b, @FFMUnsigned byte a);
        boolean ReadSurfacePixel(@FFMPointer long surface, int x, int y, @FFMNullable @FFMPointer long r, @FFMNullable @FFMPointer long g, @FFMNullable @FFMPointer long b, @FFMNullable @FFMPointer long a);
        boolean ReadSurfacePixelFloat(@FFMPointer long surface, int x, int y, @FFMNullable @FFMPointer long r, @FFMNullable @FFMPointer long g, @FFMNullable @FFMPointer long b, @FFMNullable @FFMPointer long a);
        boolean WriteSurfacePixel(@FFMPointer long surface, int x, int y, @FFMUnsigned byte r, @FFMUnsigned byte g, @FFMUnsigned byte b, @FFMUnsigned byte a);
        boolean WriteSurfacePixelFloat(@FFMPointer long surface, int x, int y, float r, float g, float b, float a);
    }

    public static final int
        SDL_SURFACE_PREALLOCATED = 0x00000001,
        SDL_SURFACE_LOCK_NEEDED  = 0x00000002,
        SDL_SURFACE_LOCKED       = 0x00000004,
        SDL_SURFACE_SIMD_ALIGNED = 0x00000008;

    public static final int
        SDL_SCALEMODE_INVALID  = -1,
        SDL_SCALEMODE_NEAREST  = 0,
        SDL_SCALEMODE_LINEAR   = 1,
        SDL_SCALEMODE_PIXELART = 2;

    public static final int
        SDL_FLIP_NONE                    = 0,
        SDL_FLIP_HORIZONTAL              = 1,
        SDL_FLIP_VERTICAL                = 2,
        SDL_FLIP_HORIZONTAL_AND_VERTICAL = (SDL_FLIP_HORIZONTAL | SDL_FLIP_VERTICAL);

    public static final String
        SDL_PROP_SURFACE_SDR_WHITE_POINT_FLOAT   = "SDL.surface.SDR_white_point",
        SDL_PROP_SURFACE_HDR_HEADROOM_FLOAT      = "SDL.surface.HDR_headroom",
        SDL_PROP_SURFACE_TONEMAP_OPERATOR_STRING = "SDL.surface.tonemap",
        SDL_PROP_SURFACE_HOTSPOT_X_NUMBER        = "SDL.surface.hotspot.x",
        SDL_PROP_SURFACE_HOTSPOT_Y_NUMBER        = "SDL.surface.hotspot.y",
        SDL_PROP_SURFACE_ROTATION_FLOAT          = "SDL.surface.rotation";

    protected SDLSurface() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_CreateSurface ] ---

    /** {@code SDL_Surface * SDL_CreateSurface(int width, int height, SDL_PixelFormat format)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_CreateSurface(int width, int height, @NativeType("SDL_PixelFormat") int format) {
        var __result = $.CreateSurface(width, height, format);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_CreateSurfaceFrom ] ---

    /** {@code SDL_Surface * SDL_CreateSurfaceFrom(int width, int height, SDL_PixelFormat format, void * pixels, int pitch)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_CreateSurfaceFrom(int width, int height, @NativeType("SDL_PixelFormat") int format, @Nullable @NativeType("void *") ByteBuffer pixels, int pitch) {
        if (CHECKS) {
            checkSafe(pixels, height * pitch);
        }
        var __result = $.CreateSurfaceFrom(width, height, format, memAddressSafe(pixels), pitch);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_DestroySurface ] ---

    /** {@code void SDL_DestroySurface(SDL_Surface * surface)} */
    public static void SDL_DestroySurface(@NativeType("SDL_Surface *") SDL_Surface surface) {
        $.DestroySurface(surface.address());
    }

    // --- [ SDL_GetSurfaceProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetSurfaceProperties(SDL_Surface * surface)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetSurfaceProperties(@NativeType("SDL_Surface *") SDL_Surface surface) {
        return $.GetSurfaceProperties(surface.address());
    }

    // --- [ SDL_SetSurfaceColorspace ] ---

    /** {@code bool SDL_SetSurfaceColorspace(SDL_Surface * surface, SDL_Colorspace colorspace)} */
    public static @NativeType("bool") boolean SDL_SetSurfaceColorspace(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_Colorspace") int colorspace) {
        return $.SetSurfaceColorspace(surface.address(), colorspace);
    }

    // --- [ SDL_GetSurfaceColorspace ] ---

    /** {@code SDL_Colorspace SDL_GetSurfaceColorspace(SDL_Surface * surface)} */
    public static @NativeType("SDL_Colorspace") int SDL_GetSurfaceColorspace(@NativeType("SDL_Surface *") SDL_Surface surface) {
        return $.GetSurfaceColorspace(surface.address());
    }

    // --- [ SDL_CreateSurfacePalette ] ---

    /** {@code SDL_Palette * SDL_CreateSurfacePalette(SDL_Surface * surface)} */
    public static @Nullable @NativeType("SDL_Palette *") SDL_Palette SDL_CreateSurfacePalette(@NativeType("SDL_Surface *") SDL_Surface surface) {
        var __result = $.CreateSurfacePalette(surface.address());
        return SDL_Palette.createSafe(__result);
    }

    // --- [ SDL_SetSurfacePalette ] ---

    /** {@code bool SDL_SetSurfacePalette(SDL_Surface * surface, SDL_Palette * palette)} */
    public static @NativeType("bool") boolean SDL_SetSurfacePalette(@NativeType("SDL_Surface *") SDL_Surface surface, @Nullable @NativeType("SDL_Palette *") SDL_Palette palette) {
        return $.SetSurfacePalette(surface.address(), memAddressSafe(palette));
    }

    // --- [ SDL_GetSurfacePalette ] ---

    /** {@code SDL_Palette * SDL_GetSurfacePalette(SDL_Surface * surface)} */
    public static @Nullable @NativeType("SDL_Palette *") SDL_Palette SDL_GetSurfacePalette(@NativeType("SDL_Surface *") SDL_Surface surface) {
        var __result = $.GetSurfacePalette(surface.address());
        return SDL_Palette.createSafe(__result);
    }

    // --- [ SDL_AddSurfaceAlternateImage ] ---

    /** {@code bool SDL_AddSurfaceAlternateImage(SDL_Surface * surface, SDL_Surface * image)} */
    public static @NativeType("bool") boolean SDL_AddSurfaceAlternateImage(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_Surface *") SDL_Surface image) {
        return $.AddSurfaceAlternateImage(surface.address(), image.address());
    }

    // --- [ SDL_SurfaceHasAlternateImages ] ---

    /** {@code bool SDL_SurfaceHasAlternateImages(SDL_Surface * surface)} */
    public static @NativeType("bool") boolean SDL_SurfaceHasAlternateImages(@NativeType("SDL_Surface *") SDL_Surface surface) {
        return $.SurfaceHasAlternateImages(surface.address());
    }

    // --- [ SDL_GetSurfaceImages ] ---

    /** {@code SDL_Surface ** SDL_GetSurfaceImages(SDL_Surface * surface, int * count)} */
    public static @Nullable @NativeType("SDL_Surface **") PointerBuffer SDL_GetSurfaceImages(@NativeType("SDL_Surface *") SDL_Surface surface) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetSurfaceImages(surface.address(), memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_RemoveSurfaceAlternateImages ] ---

    /** {@code void SDL_RemoveSurfaceAlternateImages(SDL_Surface * surface)} */
    public static void SDL_RemoveSurfaceAlternateImages(@NativeType("SDL_Surface *") SDL_Surface surface) {
        $.RemoveSurfaceAlternateImages(surface.address());
    }

    // --- [ SDL_LockSurface ] ---

    /** {@code bool SDL_LockSurface(SDL_Surface * surface)} */
    public static @NativeType("bool") boolean SDL_LockSurface(@NativeType("SDL_Surface *") SDL_Surface surface) {
        return $.LockSurface(surface.address());
    }

    // --- [ SDL_UnlockSurface ] ---

    /** {@code void SDL_UnlockSurface(SDL_Surface * surface)} */
    public static void SDL_UnlockSurface(@NativeType("SDL_Surface *") SDL_Surface surface) {
        $.UnlockSurface(surface.address());
    }

    // --- [ SDL_LoadSurface_IO ] ---

    /** {@code SDL_Surface * SDL_LoadSurface_IO(SDL_IOStream * src, bool closeio)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_LoadSurface_IO(@NativeType("SDL_IOStream *") long src, @NativeType("bool") boolean closeio) {
        var __result = $.LoadSurface_IO(src, closeio);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_LoadSurface ] ---

    /** {@code SDL_Surface * SDL_LoadSurface(char const * file)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_LoadSurface(@NativeType("char const *") ByteBuffer file) {
        if (CHECKS) {
            checkNT1(file);
        }
        var __result = $.LoadSurface(memAddress(file));
        return SDL_Surface.createSafe(__result);
    }

    /** {@code SDL_Surface * SDL_LoadSurface(char const * file)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_LoadSurface(@NativeType("char const *") CharSequence file) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            var __result = $.LoadSurface(fileEncoded);
            return SDL_Surface.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_LoadBMP_IO ] ---

    /** {@code SDL_Surface * SDL_LoadBMP_IO(SDL_IOStream * src, bool closeio)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_LoadBMP_IO(@NativeType("SDL_IOStream *") long src, @NativeType("bool") boolean closeio) {
        var __result = $.LoadBMP_IO(src, closeio);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_LoadBMP ] ---

    /** {@code SDL_Surface * SDL_LoadBMP(char const * file)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_LoadBMP(@NativeType("char const *") ByteBuffer file) {
        if (CHECKS) {
            checkNT1(file);
        }
        var __result = $.LoadBMP(memAddress(file));
        return SDL_Surface.createSafe(__result);
    }

    /** {@code SDL_Surface * SDL_LoadBMP(char const * file)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_LoadBMP(@NativeType("char const *") CharSequence file) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            var __result = $.LoadBMP(fileEncoded);
            return SDL_Surface.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SaveBMP_IO ] ---

    /** {@code bool SDL_SaveBMP_IO(SDL_Surface * surface, SDL_IOStream * dst, bool closeio)} */
    public static @NativeType("bool") boolean SDL_SaveBMP_IO(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_IOStream *") long dst, @NativeType("bool") boolean closeio) {
        return $.SaveBMP_IO(surface.address(), dst, closeio);
    }

    // --- [ SDL_SaveBMP ] ---

    /** {@code bool SDL_SaveBMP(SDL_Surface * surface, char const * file)} */
    public static @NativeType("bool") boolean SDL_SaveBMP(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("char const *") ByteBuffer file) {
        if (CHECKS) {
            checkNT1(file);
        }
        return $.SaveBMP(surface.address(), memAddress(file));
    }

    /** {@code bool SDL_SaveBMP(SDL_Surface * surface, char const * file)} */
    public static @NativeType("bool") boolean SDL_SaveBMP(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("char const *") CharSequence file) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            return $.SaveBMP(surface.address(), fileEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_LoadPNG_IO ] ---

    /** {@code SDL_Surface * SDL_LoadPNG_IO(SDL_IOStream * src, bool closeio)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_LoadPNG_IO(@NativeType("SDL_IOStream *") long src, @NativeType("bool") boolean closeio) {
        var __result = $.LoadPNG_IO(src, closeio);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_LoadPNG ] ---

    /** {@code SDL_Surface * SDL_LoadPNG(char const * file)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_LoadPNG(@NativeType("char const *") ByteBuffer file) {
        if (CHECKS) {
            checkNT1(file);
        }
        var __result = $.LoadPNG(memAddress(file));
        return SDL_Surface.createSafe(__result);
    }

    /** {@code SDL_Surface * SDL_LoadPNG(char const * file)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_LoadPNG(@NativeType("char const *") CharSequence file) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            var __result = $.LoadPNG(fileEncoded);
            return SDL_Surface.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SavePNG_IO ] ---

    /** {@code bool SDL_SavePNG_IO(SDL_Surface * surface, SDL_IOStream * dst, bool closeio)} */
    public static @NativeType("bool") boolean SDL_SavePNG_IO(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_IOStream *") long dst, @NativeType("bool") boolean closeio) {
        return $.SavePNG_IO(surface.address(), dst, closeio);
    }

    // --- [ SDL_SavePNG ] ---

    /** {@code bool SDL_SavePNG(SDL_Surface * surface, char const * file)} */
    public static @NativeType("bool") boolean SDL_SavePNG(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("char const *") ByteBuffer file) {
        if (CHECKS) {
            checkNT1(file);
        }
        return $.SavePNG(surface.address(), memAddress(file));
    }

    /** {@code bool SDL_SavePNG(SDL_Surface * surface, char const * file)} */
    public static @NativeType("bool") boolean SDL_SavePNG(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("char const *") CharSequence file) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            return $.SavePNG(surface.address(), fileEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetSurfaceRLE ] ---

    /** {@code bool SDL_SetSurfaceRLE(SDL_Surface * surface, bool enabled)} */
    public static @NativeType("bool") boolean SDL_SetSurfaceRLE(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("bool") boolean enabled) {
        return $.SetSurfaceRLE(surface.address(), enabled);
    }

    // --- [ SDL_SurfaceHasRLE ] ---

    /** {@code bool SDL_SurfaceHasRLE(SDL_Surface * surface)} */
    public static @NativeType("bool") boolean SDL_SurfaceHasRLE(@NativeType("SDL_Surface *") SDL_Surface surface) {
        return $.SurfaceHasRLE(surface.address());
    }

    // --- [ SDL_SetSurfaceColorKey ] ---

    /** {@code bool SDL_SetSurfaceColorKey(SDL_Surface * surface, bool enabled, Uint32 key)} */
    public static @NativeType("bool") boolean SDL_SetSurfaceColorKey(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("bool") boolean enabled, @NativeType("Uint32") int key) {
        return $.SetSurfaceColorKey(surface.address(), enabled, key);
    }

    // --- [ SDL_SurfaceHasColorKey ] ---

    /** {@code bool SDL_SurfaceHasColorKey(SDL_Surface * surface)} */
    public static @NativeType("bool") boolean SDL_SurfaceHasColorKey(@NativeType("SDL_Surface *") SDL_Surface surface) {
        return $.SurfaceHasColorKey(surface.address());
    }

    // --- [ SDL_GetSurfaceColorKey ] ---

    /** {@code bool SDL_GetSurfaceColorKey(SDL_Surface * surface, Uint32 * key)} */
    public static @NativeType("bool") boolean SDL_GetSurfaceColorKey(@NativeType("SDL_Surface *") SDL_Surface surface, @Nullable @NativeType("Uint32 *") IntBuffer key) {
        if (CHECKS) {
            checkSafe(key, 1);
        }
        return $.GetSurfaceColorKey(surface.address(), memAddressSafe(key));
    }

    // --- [ SDL_SetSurfaceColorMod ] ---

    /** {@code bool SDL_SetSurfaceColorMod(SDL_Surface * surface, Uint8 r, Uint8 g, Uint8 b)} */
    public static @NativeType("bool") boolean SDL_SetSurfaceColorMod(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("Uint8") byte r, @NativeType("Uint8") byte g, @NativeType("Uint8") byte b) {
        return $.SetSurfaceColorMod(surface.address(), r, g, b);
    }

    // --- [ SDL_GetSurfaceColorMod ] ---

    /** {@code bool SDL_GetSurfaceColorMod(SDL_Surface * surface, Uint8 * r, Uint8 * g, Uint8 * b)} */
    public static @NativeType("bool") boolean SDL_GetSurfaceColorMod(@NativeType("SDL_Surface *") SDL_Surface surface, @Nullable @NativeType("Uint8 *") ByteBuffer r, @Nullable @NativeType("Uint8 *") ByteBuffer g, @Nullable @NativeType("Uint8 *") ByteBuffer b) {
        if (CHECKS) {
            checkSafe(r, 1);
            checkSafe(g, 1);
            checkSafe(b, 1);
        }
        return $.GetSurfaceColorMod(surface.address(), memAddressSafe(r), memAddressSafe(g), memAddressSafe(b));
    }

    // --- [ SDL_SetSurfaceAlphaMod ] ---

    /** {@code bool SDL_SetSurfaceAlphaMod(SDL_Surface * surface, Uint8 alpha)} */
    public static @NativeType("bool") boolean SDL_SetSurfaceAlphaMod(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("Uint8") byte alpha) {
        return $.SetSurfaceAlphaMod(surface.address(), alpha);
    }

    // --- [ SDL_GetSurfaceAlphaMod ] ---

    /** {@code bool SDL_GetSurfaceAlphaMod(SDL_Surface * surface, Uint8 * alpha)} */
    public static @NativeType("bool") boolean SDL_GetSurfaceAlphaMod(@NativeType("SDL_Surface *") SDL_Surface surface, @Nullable @NativeType("Uint8 *") ByteBuffer alpha) {
        if (CHECKS) {
            checkSafe(alpha, 1);
        }
        return $.GetSurfaceAlphaMod(surface.address(), memAddressSafe(alpha));
    }

    // --- [ SDL_SetSurfaceBlendMode ] ---

    /** {@code bool SDL_SetSurfaceBlendMode(SDL_Surface * surface, SDL_BlendMode blendMode)} */
    public static @NativeType("bool") boolean SDL_SetSurfaceBlendMode(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_BlendMode") int blendMode) {
        return $.SetSurfaceBlendMode(surface.address(), blendMode);
    }

    // --- [ SDL_GetSurfaceBlendMode ] ---

    /** {@code bool SDL_GetSurfaceBlendMode(SDL_Surface * surface, SDL_BlendMode * blendMode)} */
    public static @NativeType("bool") boolean SDL_GetSurfaceBlendMode(@NativeType("SDL_Surface *") SDL_Surface surface, @Nullable @NativeType("SDL_BlendMode *") IntBuffer blendMode) {
        if (CHECKS) {
            checkSafe(blendMode, 1);
        }
        return $.GetSurfaceBlendMode(surface.address(), memAddressSafe(blendMode));
    }

    // --- [ SDL_SetSurfaceClipRect ] ---

    /** {@code bool SDL_SetSurfaceClipRect(SDL_Surface * surface, SDL_Rect const * rect)} */
    public static @NativeType("bool") boolean SDL_SetSurfaceClipRect(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_Rect const *") SDL_Rect rect) {
        return $.SetSurfaceClipRect(surface.address(), rect.address());
    }

    // --- [ SDL_GetSurfaceClipRect ] ---

    /** {@code bool SDL_GetSurfaceClipRect(SDL_Surface * surface, SDL_Rect * rect)} */
    public static @NativeType("bool") boolean SDL_GetSurfaceClipRect(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_Rect *") SDL_Rect rect) {
        return $.GetSurfaceClipRect(surface.address(), rect.address());
    }

    // --- [ SDL_FlipSurface ] ---

    /** {@code bool SDL_FlipSurface(SDL_Surface * surface, SDL_FlipMode flip)} */
    public static @NativeType("bool") boolean SDL_FlipSurface(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_FlipMode") int flip) {
        return $.FlipSurface(surface.address(), flip);
    }

    // --- [ SDL_RotateSurface ] ---

    /** {@code SDL_Surface * SDL_RotateSurface(SDL_Surface * surface, float angle)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_RotateSurface(@NativeType("SDL_Surface *") SDL_Surface surface, float angle) {
        var __result = $.RotateSurface(surface.address(), angle);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_DuplicateSurface ] ---

    /** {@code SDL_Surface * SDL_DuplicateSurface(SDL_Surface * surface)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_DuplicateSurface(@NativeType("SDL_Surface *") SDL_Surface surface) {
        var __result = $.DuplicateSurface(surface.address());
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_ScaleSurface ] ---

    /** {@code SDL_Surface * SDL_ScaleSurface(SDL_Surface * surface, int width, int height, SDL_ScaleMode scaleMode)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_ScaleSurface(@NativeType("SDL_Surface *") SDL_Surface surface, int width, int height, @NativeType("SDL_ScaleMode") int scaleMode) {
        var __result = $.ScaleSurface(surface.address(), width, height, scaleMode);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_ConvertSurface ] ---

    /** {@code SDL_Surface * SDL_ConvertSurface(SDL_Surface * surface, SDL_PixelFormat format)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_ConvertSurface(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_PixelFormat") int format) {
        var __result = $.ConvertSurface(surface.address(), format);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_ConvertSurfaceAndColorspace ] ---

    /** {@code SDL_Surface * SDL_ConvertSurfaceAndColorspace(SDL_Surface * surface, SDL_PixelFormat format, SDL_Palette * palette, SDL_Colorspace colorspace, SDL_PropertiesID props)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_ConvertSurfaceAndColorspace(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("SDL_PixelFormat") int format, @Nullable @NativeType("SDL_Palette *") SDL_Palette palette, @NativeType("SDL_Colorspace") int colorspace, @NativeType("SDL_PropertiesID") int props) {
        var __result = $.ConvertSurfaceAndColorspace(surface.address(), format, memAddressSafe(palette), colorspace, props);
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_ConvertPixels ] ---

    /** {@code bool SDL_ConvertPixels(int width, int height, SDL_PixelFormat src_format, void const * src, int src_pitch, SDL_PixelFormat dst_format, void * dst, int dst_pitch)} */
    public static @NativeType("bool") boolean SDL_ConvertPixels(int width, int height, @NativeType("SDL_PixelFormat") int src_format, @NativeType("void const *") ByteBuffer src, int src_pitch, @NativeType("SDL_PixelFormat") int dst_format, @NativeType("void *") ByteBuffer dst, int dst_pitch) {
        if (CHECKS) {
            check(src, height * src_pitch);
            check(dst, height * dst_pitch);
        }
        return $.ConvertPixels(width, height, src_format, memAddress(src), src_pitch, dst_format, memAddress(dst), dst_pitch);
    }

    // --- [ SDL_ConvertPixelsAndColorspace ] ---

    /** {@code bool SDL_ConvertPixelsAndColorspace(int width, int height, SDL_PixelFormat src_format, SDL_Colorspace src_colorspace, SDL_PropertiesID src_properties, void const * src, int src_pitch, SDL_PixelFormat dst_format, SDL_Colorspace dst_colorspace, SDL_PropertiesID dst_properties, void * dst, int dst_pitch)} */
    public static @NativeType("bool") boolean SDL_ConvertPixelsAndColorspace(int width, int height, @NativeType("SDL_PixelFormat") int src_format, @NativeType("SDL_Colorspace") int src_colorspace, @NativeType("SDL_PropertiesID") int src_properties, @NativeType("void const *") ByteBuffer src, int src_pitch, @NativeType("SDL_PixelFormat") int dst_format, @NativeType("SDL_Colorspace") int dst_colorspace, @NativeType("SDL_PropertiesID") int dst_properties, @NativeType("void *") ByteBuffer dst, int dst_pitch) {
        if (CHECKS) {
            check(src, height * src_pitch);
            check(dst, height * dst_pitch);
        }
        return $.ConvertPixelsAndColorspace(width, height, src_format, src_colorspace, src_properties, memAddress(src), src_pitch, dst_format, dst_colorspace, dst_properties, memAddress(dst), dst_pitch);
    }

    // --- [ SDL_PremultiplyAlpha ] ---

    /** {@code bool SDL_PremultiplyAlpha(int width, int height, SDL_PixelFormat src_format, void const * src, int src_pitch, SDL_PixelFormat dst_format, void * dst, int dst_pitch, bool linear)} */
    public static @NativeType("bool") boolean SDL_PremultiplyAlpha(int width, int height, @NativeType("SDL_PixelFormat") int src_format, @NativeType("void const *") ByteBuffer src, int src_pitch, @NativeType("SDL_PixelFormat") int dst_format, @NativeType("void *") ByteBuffer dst, int dst_pitch, @NativeType("bool") boolean linear) {
        if (CHECKS) {
            check(src, height * src_pitch);
            check(dst, height * dst_pitch);
        }
        return $.PremultiplyAlpha(width, height, src_format, memAddress(src), src_pitch, dst_format, memAddress(dst), dst_pitch, linear);
    }

    // --- [ SDL_PremultiplySurfaceAlpha ] ---

    /** {@code bool SDL_PremultiplySurfaceAlpha(SDL_Surface * surface, bool linear)} */
    public static @NativeType("bool") boolean SDL_PremultiplySurfaceAlpha(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("bool") boolean linear) {
        return $.PremultiplySurfaceAlpha(surface.address(), linear);
    }

    // --- [ SDL_ClearSurface ] ---

    /** {@code bool SDL_ClearSurface(SDL_Surface * surface, float r, float g, float b, float a)} */
    public static @NativeType("bool") boolean SDL_ClearSurface(@NativeType("SDL_Surface *") SDL_Surface surface, float r, float g, float b, float a) {
        return $.ClearSurface(surface.address(), r, g, b, a);
    }

    // --- [ SDL_FillSurfaceRect ] ---

    /** {@code bool SDL_FillSurfaceRect(SDL_Surface * dst, SDL_Rect const * rect, Uint32 color)} */
    public static @NativeType("bool") boolean SDL_FillSurfaceRect(@NativeType("SDL_Surface *") SDL_Surface dst, @Nullable @NativeType("SDL_Rect const *") SDL_Rect rect, @NativeType("Uint32") int color) {
        return $.FillSurfaceRect(dst.address(), memAddressSafe(rect), color);
    }

    // --- [ SDL_FillSurfaceRects ] ---

    /** {@code bool SDL_FillSurfaceRects(SDL_Surface * dst, SDL_Rect const * rects, int count, Uint32 color)} */
    public static @NativeType("bool") boolean SDL_FillSurfaceRects(@NativeType("SDL_Surface *") SDL_Surface dst, @NativeType("SDL_Rect const *") SDL_Rect.Buffer rects, @NativeType("Uint32") int color) {
        return $.FillSurfaceRects(dst.address(), rects.address(), rects.remaining(), color);
    }

    // --- [ SDL_BlitSurface ] ---

    /** {@code bool SDL_BlitSurface(SDL_Surface * src, SDL_Rect const * srcrect, SDL_Surface * dst, SDL_Rect const * dstrect)} */
    public static @NativeType("bool") boolean SDL_BlitSurface(@NativeType("SDL_Surface *") SDL_Surface src, @Nullable @NativeType("SDL_Rect const *") SDL_Rect srcrect, @NativeType("SDL_Surface *") SDL_Surface dst, @Nullable @NativeType("SDL_Rect const *") SDL_Rect dstrect) {
        return $.BlitSurface(src.address(), memAddressSafe(srcrect), dst.address(), memAddressSafe(dstrect));
    }

    // --- [ SDL_BlitSurfaceUnchecked ] ---

    /** {@code bool SDL_BlitSurfaceUnchecked(SDL_Surface * src, SDL_Rect const * srcrect, SDL_Surface * dst, SDL_Rect const * dstrect)} */
    public static @NativeType("bool") boolean SDL_BlitSurfaceUnchecked(@NativeType("SDL_Surface *") SDL_Surface src, @NativeType("SDL_Rect const *") SDL_Rect srcrect, @NativeType("SDL_Surface *") SDL_Surface dst, @NativeType("SDL_Rect const *") SDL_Rect dstrect) {
        return $.BlitSurfaceUnchecked(src.address(), srcrect.address(), dst.address(), dstrect.address());
    }

    // --- [ SDL_BlitSurfaceScaled ] ---

    /** {@code bool SDL_BlitSurfaceScaled(SDL_Surface * src, SDL_Rect const * srcrect, SDL_Surface * dst, SDL_Rect const * dstrect, SDL_ScaleMode scaleMode)} */
    public static @NativeType("bool") boolean SDL_BlitSurfaceScaled(@NativeType("SDL_Surface *") SDL_Surface src, @Nullable @NativeType("SDL_Rect const *") SDL_Rect srcrect, @NativeType("SDL_Surface *") SDL_Surface dst, @Nullable @NativeType("SDL_Rect const *") SDL_Rect dstrect, @NativeType("SDL_ScaleMode") int scaleMode) {
        return $.BlitSurfaceScaled(src.address(), memAddressSafe(srcrect), dst.address(), memAddressSafe(dstrect), scaleMode);
    }

    // --- [ SDL_BlitSurfaceUncheckedScaled ] ---

    /** {@code bool SDL_BlitSurfaceUncheckedScaled(SDL_Surface * src, SDL_Rect const * srcrect, SDL_Surface * dst, SDL_Rect const * dstrect, SDL_ScaleMode scaleMode)} */
    public static @NativeType("bool") boolean SDL_BlitSurfaceUncheckedScaled(@NativeType("SDL_Surface *") SDL_Surface src, @NativeType("SDL_Rect const *") SDL_Rect srcrect, @NativeType("SDL_Surface *") SDL_Surface dst, @NativeType("SDL_Rect const *") SDL_Rect dstrect, @NativeType("SDL_ScaleMode") int scaleMode) {
        return $.BlitSurfaceUncheckedScaled(src.address(), srcrect.address(), dst.address(), dstrect.address(), scaleMode);
    }

    // --- [ SDL_StretchSurface ] ---

    /** {@code bool SDL_StretchSurface(SDL_Surface * src, SDL_Rect const * srcrect, SDL_Surface * dst, SDL_Rect const * dstrect, SDL_ScaleMode scaleMode)} */
    public static @NativeType("bool") boolean SDL_StretchSurface(@NativeType("SDL_Surface *") SDL_Surface src, @Nullable @NativeType("SDL_Rect const *") SDL_Rect srcrect, @NativeType("SDL_Surface *") SDL_Surface dst, @Nullable @NativeType("SDL_Rect const *") SDL_Rect dstrect, @NativeType("SDL_ScaleMode") int scaleMode) {
        return $.StretchSurface(src.address(), memAddressSafe(srcrect), dst.address(), memAddressSafe(dstrect), scaleMode);
    }

    // --- [ SDL_BlitSurfaceTiled ] ---

    /** {@code bool SDL_BlitSurfaceTiled(SDL_Surface * src, SDL_Rect const * srcrect, SDL_Surface * dst, SDL_Rect const * dstrect)} */
    public static @NativeType("bool") boolean SDL_BlitSurfaceTiled(@NativeType("SDL_Surface *") SDL_Surface src, @Nullable @NativeType("SDL_Rect const *") SDL_Rect srcrect, @NativeType("SDL_Surface *") SDL_Surface dst, @Nullable @NativeType("SDL_Rect const *") SDL_Rect dstrect) {
        return $.BlitSurfaceTiled(src.address(), memAddressSafe(srcrect), dst.address(), memAddressSafe(dstrect));
    }

    // --- [ SDL_BlitSurfaceTiledWithScale ] ---

    /** {@code bool SDL_BlitSurfaceTiledWithScale(SDL_Surface * src, SDL_Rect const * srcrect, float scale, SDL_ScaleMode scaleMode, SDL_Surface * dst, SDL_Rect const * dstrect)} */
    public static @NativeType("bool") boolean SDL_BlitSurfaceTiledWithScale(@NativeType("SDL_Surface *") SDL_Surface src, @Nullable @NativeType("SDL_Rect const *") SDL_Rect srcrect, float scale, @NativeType("SDL_ScaleMode") int scaleMode, @NativeType("SDL_Surface *") SDL_Surface dst, @Nullable @NativeType("SDL_Rect const *") SDL_Rect dstrect) {
        return $.BlitSurfaceTiledWithScale(src.address(), memAddressSafe(srcrect), scale, scaleMode, dst.address(), memAddressSafe(dstrect));
    }

    // --- [ SDL_BlitSurface9Grid ] ---

    /** {@code bool SDL_BlitSurface9Grid(SDL_Surface * src, SDL_Rect const * srcrect, int left_width, int right_width, int top_height, int bottom_height, float scale, SDL_ScaleMode scaleMode, SDL_Surface * dst, SDL_Rect const * dstrect)} */
    public static @NativeType("bool") boolean SDL_BlitSurface9Grid(@NativeType("SDL_Surface *") SDL_Surface src, @Nullable @NativeType("SDL_Rect const *") SDL_Rect srcrect, int left_width, int right_width, int top_height, int bottom_height, float scale, @NativeType("SDL_ScaleMode") int scaleMode, @NativeType("SDL_Surface *") SDL_Surface dst, @Nullable @NativeType("SDL_Rect const *") SDL_Rect dstrect) {
        return $.BlitSurface9Grid(src.address(), memAddressSafe(srcrect), left_width, right_width, top_height, bottom_height, scale, scaleMode, dst.address(), memAddressSafe(dstrect));
    }

    // --- [ SDL_MapSurfaceRGB ] ---

    /** {@code Uint32 SDL_MapSurfaceRGB(SDL_Surface * surface, Uint8 r, Uint8 g, Uint8 b)} */
    public static @NativeType("Uint32") int SDL_MapSurfaceRGB(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("Uint8") byte r, @NativeType("Uint8") byte g, @NativeType("Uint8") byte b) {
        return $.MapSurfaceRGB(surface.address(), r, g, b);
    }

    // --- [ SDL_MapSurfaceRGBA ] ---

    /** {@code Uint32 SDL_MapSurfaceRGBA(SDL_Surface * surface, Uint8 r, Uint8 g, Uint8 b, Uint8 a)} */
    public static @NativeType("Uint32") int SDL_MapSurfaceRGBA(@NativeType("SDL_Surface *") SDL_Surface surface, @NativeType("Uint8") byte r, @NativeType("Uint8") byte g, @NativeType("Uint8") byte b, @NativeType("Uint8") byte a) {
        return $.MapSurfaceRGBA(surface.address(), r, g, b, a);
    }

    // --- [ SDL_ReadSurfacePixel ] ---

    /** {@code bool SDL_ReadSurfacePixel(SDL_Surface * surface, int x, int y, Uint8 * r, Uint8 * g, Uint8 * b, Uint8 * a)} */
    public static @NativeType("bool") boolean SDL_ReadSurfacePixel(@NativeType("SDL_Surface *") SDL_Surface surface, int x, int y, @Nullable @NativeType("Uint8 *") ByteBuffer r, @Nullable @NativeType("Uint8 *") ByteBuffer g, @Nullable @NativeType("Uint8 *") ByteBuffer b, @Nullable @NativeType("Uint8 *") ByteBuffer a) {
        if (CHECKS) {
            checkSafe(r, 1);
            checkSafe(g, 1);
            checkSafe(b, 1);
            checkSafe(a, 1);
        }
        return $.ReadSurfacePixel(surface.address(), x, y, memAddressSafe(r), memAddressSafe(g), memAddressSafe(b), memAddressSafe(a));
    }

    // --- [ SDL_ReadSurfacePixelFloat ] ---

    /** {@code bool SDL_ReadSurfacePixelFloat(SDL_Surface * surface, int x, int y, float * r, float * g, float * b, float * a)} */
    public static @NativeType("bool") boolean SDL_ReadSurfacePixelFloat(@NativeType("SDL_Surface *") SDL_Surface surface, int x, int y, @Nullable @NativeType("float *") FloatBuffer r, @Nullable @NativeType("float *") FloatBuffer g, @Nullable @NativeType("float *") FloatBuffer b, @Nullable @NativeType("float *") FloatBuffer a) {
        if (CHECKS) {
            checkSafe(r, 1);
            checkSafe(g, 1);
            checkSafe(b, 1);
            checkSafe(a, 1);
        }
        return $.ReadSurfacePixelFloat(surface.address(), x, y, memAddressSafe(r), memAddressSafe(g), memAddressSafe(b), memAddressSafe(a));
    }

    // --- [ SDL_WriteSurfacePixel ] ---

    /** {@code bool SDL_WriteSurfacePixel(SDL_Surface * surface, int x, int y, Uint8 r, Uint8 g, Uint8 b, Uint8 a)} */
    public static @NativeType("bool") boolean SDL_WriteSurfacePixel(@NativeType("SDL_Surface *") SDL_Surface surface, int x, int y, @NativeType("Uint8") byte r, @NativeType("Uint8") byte g, @NativeType("Uint8") byte b, @NativeType("Uint8") byte a) {
        return $.WriteSurfacePixel(surface.address(), x, y, r, g, b, a);
    }

    // --- [ SDL_WriteSurfacePixelFloat ] ---

    /** {@code bool SDL_WriteSurfacePixelFloat(SDL_Surface * surface, int x, int y, float r, float g, float b, float a)} */
    public static @NativeType("bool") boolean SDL_WriteSurfacePixelFloat(@NativeType("SDL_Surface *") SDL_Surface surface, int x, int y, float r, float g, float b, float a) {
        return $.WriteSurfacePixelFloat(surface.address(), x, y, r, g, b, a);
    }

    // --- [ SDL_MUSTLOCK ] ---

    /** {@code bool SDL_MUSTLOCK(SDL_Surface S)} */
    public static @NativeType("bool") boolean SDL_MUSTLOCK(SDL_Surface S) {
        return (S.flags() & SDL_SURFACE_LOCK_NEEDED) == SDL_SURFACE_LOCK_NEEDED;
    }

}