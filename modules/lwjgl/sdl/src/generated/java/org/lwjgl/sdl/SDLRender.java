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

public class SDLRender {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int GetNumRenderDrivers();
        @FFMPointer long GetRenderDriver(int index);
        boolean CreateWindowAndRenderer(@FFMPointer long title, int width, int height, long window_flags, @FFMPointer long window, @FFMPointer long renderer);
        @FFMPointer long CreateRenderer(@FFMPointer long window, @FFMPointer long name);
        @FFMPointer long CreateRendererWithProperties(@FFMUnsigned int props);
        @FFMPointer long CreateGPURenderer(@FFMNullable @FFMPointer long device, @FFMNullable @FFMPointer long window);
        @FFMPointer long GetGPURendererDevice(@FFMPointer long renderer);
        @FFMPointer long CreateSoftwareRenderer(@FFMPointer long surface);
        @FFMPointer long GetRenderer(@FFMPointer long window);
        @FFMPointer long GetRenderWindow(@FFMPointer long renderer);
        @FFMPointer long GetRendererName(@FFMPointer long renderer);
        int GetRendererProperties(@FFMPointer long renderer);
        boolean GetRenderOutputSize(@FFMPointer long renderer, @FFMNullable @FFMPointer long w, @FFMNullable @FFMPointer long h);
        boolean GetCurrentRenderOutputSize(@FFMPointer long renderer, @FFMNullable @FFMPointer long w, @FFMNullable @FFMPointer long h);
        @FFMPointer long CreateTexture(@FFMPointer long renderer, @FFMUnsigned int format, @FFMUnsigned int access, int w, int h);
        @FFMPointer long CreateTextureFromSurface(@FFMPointer long renderer, @FFMPointer long surface);
        @FFMPointer long CreateTextureWithProperties(@FFMPointer long renderer, @FFMUnsigned int props);
        int GetTextureProperties(@FFMPointer long texture);
        @FFMPointer long GetRendererFromTexture(@FFMPointer long texture);
        boolean GetTextureSize(@FFMPointer long texture, @FFMNullable @FFMPointer long w, @FFMNullable @FFMPointer long h);
        boolean SetTexturePalette(@FFMPointer long texture, @FFMPointer long palette);
        @FFMPointer long GetTexturePalette(@FFMPointer long texture);
        boolean SetTextureColorMod(@FFMPointer long texture, @FFMUnsigned byte r, @FFMUnsigned byte g, @FFMUnsigned byte b);
        boolean SetTextureColorModFloat(@FFMPointer long texture, float r, float g, float b);
        boolean GetTextureColorMod(@FFMPointer long texture, @FFMNullable @FFMPointer long r, @FFMNullable @FFMPointer long g, @FFMNullable @FFMPointer long b);
        boolean GetTextureColorModFloat(@FFMPointer long texture, @FFMNullable @FFMPointer long r, @FFMNullable @FFMPointer long g, @FFMNullable @FFMPointer long b);
        boolean SetTextureAlphaMod(@FFMPointer long texture, @FFMUnsigned byte alpha);
        boolean SetTextureAlphaModFloat(@FFMPointer long texture, float alpha);
        boolean GetTextureAlphaMod(@FFMPointer long texture, @FFMPointer long alpha);
        boolean GetTextureAlphaModFloat(@FFMPointer long texture, @FFMPointer long alpha);
        boolean SetTextureBlendMode(@FFMPointer long texture, @FFMUnsigned int blendMode);
        boolean GetTextureBlendMode(@FFMPointer long texture, @FFMPointer long blendMode);
        boolean SetTextureScaleMode(@FFMPointer long texture, int scaleMode);
        boolean GetTextureScaleMode(@FFMPointer long texture, @FFMPointer long scaleMode);
        boolean UpdateTexture(@FFMPointer long texture, @FFMNullable @FFMPointer long rect, @FFMPointer long pixels, int pitch);
        boolean UpdateYUVTexture(@FFMPointer long texture, @FFMNullable @FFMPointer long rect, @FFMPointer long Yplane, int Ypitch, @FFMPointer long Uplane, int Upitch, @FFMPointer long Vplane, int Vpitch);
        boolean UpdateNVTexture(@FFMPointer long texture, @FFMNullable @FFMPointer long rect, @FFMPointer long Yplane, int Ypitch, @FFMPointer long UVplane, int UVpitch);
        boolean LockTexture(@FFMPointer long texture, @FFMNullable @FFMPointer long rect, @FFMPointer long pixels, @FFMPointer long pitch);
        boolean LockTextureToSurface(@FFMPointer long texture, @FFMNullable @FFMPointer long rect, @FFMPointer long surface);
        void UnlockTexture(@FFMPointer long texture);
        boolean SetRenderTarget(@FFMPointer long renderer, @FFMNullable @FFMPointer long texture);
        @FFMPointer long GetRenderTarget(@FFMPointer long renderer);
        boolean SetRenderLogicalPresentation(@FFMPointer long renderer, int w, int h, @FFMUnsigned int mode);
        boolean GetRenderLogicalPresentation(@FFMPointer long renderer, @FFMNullable @FFMPointer long w, @FFMNullable @FFMPointer long h, @FFMNullable @FFMPointer long mode);
        boolean GetRenderLogicalPresentationRect(@FFMPointer long renderer, @FFMPointer long rect);
        boolean RenderCoordinatesFromWindow(@FFMPointer long renderer, float window_x, float window_y, @FFMNullable @FFMPointer long x, @FFMNullable @FFMPointer long y);
        boolean RenderCoordinatesToWindow(@FFMPointer long renderer, float x, float y, @FFMNullable @FFMPointer long window_x, @FFMNullable @FFMPointer long window_y);
        boolean ConvertEventToRenderCoordinates(@FFMPointer long renderer, @FFMPointer long event);
        boolean SetRenderViewport(@FFMPointer long renderer, @FFMNullable @FFMPointer long rect);
        boolean GetRenderViewport(@FFMPointer long renderer, @FFMPointer long rect);
        boolean RenderViewportSet(@FFMPointer long renderer);
        boolean GetRenderSafeArea(@FFMPointer long renderer, @FFMPointer long rect);
        boolean SetRenderClipRect(@FFMPointer long renderer, @FFMNullable @FFMPointer long rect);
        boolean GetRenderClipRect(@FFMPointer long renderer, @FFMPointer long rect);
        boolean RenderClipEnabled(@FFMPointer long renderer);
        boolean SetRenderScale(@FFMPointer long renderer, float scaleX, float scaleY);
        boolean GetRenderScale(@FFMPointer long renderer, @FFMNullable @FFMPointer long scaleX, @FFMNullable @FFMPointer long scaleY);
        boolean SetRenderDrawColor(@FFMPointer long renderer, @FFMUnsigned byte r, @FFMUnsigned byte g, @FFMUnsigned byte b, @FFMUnsigned byte a);
        boolean SetRenderDrawColorFloat(@FFMPointer long renderer, float r, float g, float b, float a);
        boolean GetRenderDrawColor(@FFMPointer long renderer, @FFMNullable @FFMPointer long r, @FFMNullable @FFMPointer long g, @FFMNullable @FFMPointer long b, @FFMNullable @FFMPointer long a);
        boolean GetRenderDrawColorFloat(@FFMPointer long renderer, @FFMNullable @FFMPointer long r, @FFMNullable @FFMPointer long g, @FFMNullable @FFMPointer long b, @FFMNullable @FFMPointer long a);
        boolean SetRenderColorScale(@FFMPointer long renderer, float scale);
        boolean GetRenderColorScale(@FFMPointer long renderer, @FFMPointer long scale);
        boolean SetRenderDrawBlendMode(@FFMPointer long renderer, @FFMUnsigned int blendMode);
        boolean GetRenderDrawBlendMode(@FFMPointer long renderer, @FFMPointer long blendMode);
        boolean RenderClear(@FFMPointer long renderer);
        boolean RenderPoint(@FFMPointer long renderer, float x, float y);
        boolean RenderPoints(@FFMPointer long renderer, @FFMPointer long points, int count);
        boolean RenderLine(@FFMPointer long renderer, float x1, float y1, float x2, float y2);
        boolean RenderLines(@FFMPointer long renderer, @FFMPointer long points, int count);
        boolean RenderRect(@FFMPointer long renderer, @FFMNullable @FFMPointer long rect);
        boolean RenderRects(@FFMPointer long renderer, @FFMPointer long rects, int count);
        boolean RenderFillRect(@FFMPointer long renderer, @FFMNullable @FFMPointer long rect);
        boolean RenderFillRects(@FFMPointer long renderer, @FFMPointer long rects, int count);
        boolean RenderTexture(@FFMPointer long renderer, @FFMPointer long texture, @FFMNullable @FFMPointer long srcrect, @FFMNullable @FFMPointer long dstrect);
        boolean RenderTextureRotated(@FFMPointer long renderer, @FFMPointer long texture, @FFMNullable @FFMPointer long srcrect, @FFMNullable @FFMPointer long dstrect, double angle, @FFMNullable @FFMPointer long center, @FFMUnsigned int flip);
        boolean RenderTextureAffine(@FFMPointer long renderer, @FFMPointer long texture, @FFMNullable @FFMPointer long srcrect, @FFMNullable @FFMPointer long origin, @FFMNullable @FFMPointer long right, @FFMNullable @FFMPointer long down);
        boolean RenderTextureTiled(@FFMPointer long renderer, @FFMPointer long texture, @FFMNullable @FFMPointer long srcrect, float scale, @FFMNullable @FFMPointer long dstrect);
        boolean RenderTexture9Grid(@FFMPointer long renderer, @FFMPointer long texture, @FFMNullable @FFMPointer long srcrect, float left_width, float right_width, float top_height, float bottom_height, float scale, @FFMNullable @FFMPointer long dstrect);
        boolean RenderTexture9GridTiled(@FFMPointer long renderer, @FFMPointer long texture, @FFMNullable @FFMPointer long srcrect, float left_width, float right_width, float top_height, float bottom_height, float scale, @FFMNullable @FFMPointer long dstrect, float tileScale);
        boolean RenderGeometry(@FFMPointer long renderer, @FFMNullable @FFMPointer long texture, @FFMPointer long vertices, int num_vertices, @FFMNullable @FFMPointer long indices, int num_indices);
        boolean RenderGeometryRaw(@FFMPointer long renderer, @FFMNullable @FFMPointer long texture, @FFMPointer long xy, int xy_stride, @FFMPointer long color, int color_stride, @FFMNullable @FFMPointer long uv, int uv_stride, int num_vertices, @FFMNullable @FFMPointer long indices, int num_indices, int size_indices);
        boolean SetRenderTextureAddressMode(@FFMPointer long renderer, int u_mode, int v_mode);
        boolean GetRenderTextureAddressMode(@FFMPointer long renderer, @FFMNullable @FFMPointer long u_mode, @FFMNullable @FFMPointer long v_mode);
        @FFMPointer long RenderReadPixels(@FFMPointer long renderer, @FFMNullable @FFMPointer long rect);
        boolean RenderPresent(@FFMPointer long renderer);
        void DestroyTexture(@FFMPointer long texture);
        void DestroyRenderer(@FFMPointer long renderer);
        boolean FlushRenderer(@FFMPointer long renderer);
        @FFMPointer long GetRenderMetalLayer(@FFMPointer long renderer);
        @FFMPointer long GetRenderMetalCommandEncoder(@FFMPointer long renderer);
        boolean AddVulkanRenderSemaphores(@FFMPointer long renderer, @FFMUnsigned int wait_stage_mask, long wait_semaphore, long signal_semaphore);
        boolean SetRenderVSync(@FFMPointer long renderer, int vsync);
        boolean GetRenderVSync(@FFMPointer long renderer, @FFMPointer long vsync);
        boolean RenderDebugText(@FFMPointer long renderer, float x, float y, @FFMPointer long str);
        boolean SetDefaultTextureScaleMode(@FFMPointer long renderer, int scale_mode);
        boolean GetDefaultTextureScaleMode(@FFMPointer long renderer, @FFMNullable @FFMPointer long scale_mode);
        @FFMPointer long CreateGPURenderState(@FFMPointer long renderer, @FFMPointer long createinfo);
        boolean SetGPURenderStateFragmentUniforms(@FFMPointer long state, @FFMUnsigned int slot_index, @FFMPointer long data, @FFMUnsigned int length);
        boolean SetGPURenderState(@FFMPointer long renderer, @FFMPointer long state);
        void DestroyGPURenderState(@FFMPointer long state);
    }

    public static final String
        SDL_SOFTWARE_RENDERER = "software",
        SDL_GPU_RENDERER      = "gpu";

    public static final int
        SDL_TEXTUREACCESS_STATIC    = 0,
        SDL_TEXTUREACCESS_STREAMING = 1,
        SDL_TEXTUREACCESS_TARGET    = 2;

    public static final int
        SDL_TEXTURE_ADDRESS_INVALID = -1,
        SDL_TEXTURE_ADDRESS_AUTO    = 0,
        SDL_TEXTURE_ADDRESS_CLAMP   = 1,
        SDL_TEXTURE_ADDRESS_WRAP    = 2;

    public static final int
        SDL_LOGICAL_PRESENTATION_DISABLED      = 0,
        SDL_LOGICAL_PRESENTATION_STRETCH       = 1,
        SDL_LOGICAL_PRESENTATION_LETTERBOX     = 2,
        SDL_LOGICAL_PRESENTATION_OVERSCAN      = 3,
        SDL_LOGICAL_PRESENTATION_INTEGER_SCALE = 4;

    public static final String
        SDL_PROP_RENDERER_CREATE_NAME_STRING                               = "SDL.renderer.create.name",
        SDL_PROP_RENDERER_CREATE_WINDOW_POINTER                            = "SDL.renderer.create.window",
        SDL_PROP_RENDERER_CREATE_SURFACE_POINTER                           = "SDL.renderer.create.surface",
        SDL_PROP_RENDERER_CREATE_OUTPUT_COLORSPACE_NUMBER                  = "SDL.renderer.create.output_colorspace",
        SDL_PROP_RENDERER_CREATE_PRESENT_VSYNC_NUMBER                      = "SDL.renderer.create.present_vsync",
        SDL_PROP_RENDERER_CREATE_GPU_DEVICE_POINTER                        = "SDL.renderer.create.gpu.device",
        SDL_PROP_RENDERER_CREATE_GPU_SHADERS_SPIRV_BOOLEAN                 = "SDL.renderer.create.gpu.shaders_spirv",
        SDL_PROP_RENDERER_CREATE_GPU_SHADERS_DXIL_BOOLEAN                  = "SDL.renderer.create.gpu.shaders_dxil",
        SDL_PROP_RENDERER_CREATE_GPU_SHADERS_MSL_BOOLEAN                   = "SDL.renderer.create.gpu.shaders_msl",
        SDL_PROP_RENDERER_CREATE_VULKAN_INSTANCE_POINTER                   = "SDL.renderer.create.vulkan.instance",
        SDL_PROP_RENDERER_CREATE_VULKAN_SURFACE_NUMBER                     = "SDL.renderer.create.vulkan.surface",
        SDL_PROP_RENDERER_CREATE_VULKAN_PHYSICAL_DEVICE_POINTER            = "SDL.renderer.create.vulkan.physical_device",
        SDL_PROP_RENDERER_CREATE_VULKAN_DEVICE_POINTER                     = "SDL.renderer.create.vulkan.device",
        SDL_PROP_RENDERER_CREATE_VULKAN_GRAPHICS_QUEUE_FAMILY_INDEX_NUMBER = "SDL.renderer.create.vulkan.graphics_queue_family_index",
        SDL_PROP_RENDERER_CREATE_VULKAN_PRESENT_QUEUE_FAMILY_INDEX_NUMBER  = "SDL.renderer.create.vulkan.present_queue_family_index";

    public static final String
        SDL_PROP_RENDERER_NAME_STRING                               = "SDL.renderer.name",
        SDL_PROP_RENDERER_WINDOW_POINTER                            = "SDL.renderer.window",
        SDL_PROP_RENDERER_SURFACE_POINTER                           = "SDL.renderer.surface",
        SDL_PROP_RENDERER_VSYNC_NUMBER                              = "SDL.renderer.vsync",
        SDL_PROP_RENDERER_MAX_TEXTURE_SIZE_NUMBER                   = "SDL.renderer.max_texture_size",
        SDL_PROP_RENDERER_TEXTURE_FORMATS_POINTER                   = "SDL.renderer.texture_formats",
        SDL_PROP_RENDERER_TEXTURE_WRAPPING_BOOLEAN                  = "SDL.renderer.texture_wrapping",
        SDL_PROP_RENDERER_OUTPUT_COLORSPACE_NUMBER                  = "SDL.renderer.output_colorspace",
        SDL_PROP_RENDERER_HDR_ENABLED_BOOLEAN                       = "SDL.renderer.HDR_enabled",
        SDL_PROP_RENDERER_SDR_WHITE_POINT_FLOAT                     = "SDL.renderer.SDR_white_point",
        SDL_PROP_RENDERER_HDR_HEADROOM_FLOAT                        = "SDL.renderer.HDR_headroom",
        SDL_PROP_RENDERER_D3D9_DEVICE_POINTER                       = "SDL.renderer.d3d9.device",
        SDL_PROP_RENDERER_D3D11_DEVICE_POINTER                      = "SDL.renderer.d3d11.device",
        SDL_PROP_RENDERER_D3D11_SWAPCHAIN_POINTER                   = "SDL.renderer.d3d11.swap_chain",
        SDL_PROP_RENDERER_D3D12_DEVICE_POINTER                      = "SDL.renderer.d3d12.device",
        SDL_PROP_RENDERER_D3D12_SWAPCHAIN_POINTER                   = "SDL.renderer.d3d12.swap_chain",
        SDL_PROP_RENDERER_D3D12_COMMAND_QUEUE_POINTER               = "SDL.renderer.d3d12.command_queue",
        SDL_PROP_RENDERER_VULKAN_INSTANCE_POINTER                   = "SDL.renderer.vulkan.instance",
        SDL_PROP_RENDERER_VULKAN_SURFACE_NUMBER                     = "SDL.renderer.vulkan.surface",
        SDL_PROP_RENDERER_VULKAN_PHYSICAL_DEVICE_POINTER            = "SDL.renderer.vulkan.physical_device",
        SDL_PROP_RENDERER_VULKAN_DEVICE_POINTER                     = "SDL.renderer.vulkan.device",
        SDL_PROP_RENDERER_VULKAN_GRAPHICS_QUEUE_FAMILY_INDEX_NUMBER = "SDL.renderer.vulkan.graphics_queue_family_index",
        SDL_PROP_RENDERER_VULKAN_PRESENT_QUEUE_FAMILY_INDEX_NUMBER  = "SDL.renderer.vulkan.present_queue_family_index",
        SDL_PROP_RENDERER_VULKAN_SWAPCHAIN_IMAGE_COUNT_NUMBER       = "SDL.renderer.vulkan.swapchain_image_count",
        SDL_PROP_RENDERER_GPU_DEVICE_POINTER                        = "SDL.renderer.gpu.device";

    public static final String
        SDL_PROP_TEXTURE_CREATE_COLORSPACE_NUMBER           = "SDL.texture.create.colorspace",
        SDL_PROP_TEXTURE_CREATE_FORMAT_NUMBER               = "SDL.texture.create.format",
        SDL_PROP_TEXTURE_CREATE_ACCESS_NUMBER               = "SDL.texture.create.access",
        SDL_PROP_TEXTURE_CREATE_WIDTH_NUMBER                = "SDL.texture.create.width",
        SDL_PROP_TEXTURE_CREATE_HEIGHT_NUMBER               = "SDL.texture.create.height",
        SDL_PROP_TEXTURE_CREATE_PALETTE_POINTER             = "SDL.texture.create.palette",
        SDL_PROP_TEXTURE_CREATE_SDR_WHITE_POINT_FLOAT       = "SDL.texture.create.SDR_white_point",
        SDL_PROP_TEXTURE_CREATE_HDR_HEADROOM_FLOAT          = "SDL.texture.create.HDR_headroom",
        SDL_PROP_TEXTURE_CREATE_D3D11_TEXTURE_POINTER       = "SDL.texture.create.d3d11.texture",
        SDL_PROP_TEXTURE_CREATE_D3D11_TEXTURE_U_POINTER     = "SDL.texture.create.d3d11.texture_u",
        SDL_PROP_TEXTURE_CREATE_D3D11_TEXTURE_V_POINTER     = "SDL.texture.create.d3d11.texture_v",
        SDL_PROP_TEXTURE_CREATE_D3D12_TEXTURE_POINTER       = "SDL.texture.create.d3d12.texture",
        SDL_PROP_TEXTURE_CREATE_D3D12_TEXTURE_U_POINTER     = "SDL.texture.create.d3d12.texture_u",
        SDL_PROP_TEXTURE_CREATE_D3D12_TEXTURE_V_POINTER     = "SDL.texture.create.d3d12.texture_v",
        SDL_PROP_TEXTURE_CREATE_METAL_PIXELBUFFER_POINTER   = "SDL.texture.create.metal.pixelbuffer",
        SDL_PROP_TEXTURE_CREATE_OPENGL_TEXTURE_NUMBER       = "SDL.texture.create.opengl.texture",
        SDL_PROP_TEXTURE_CREATE_OPENGL_TEXTURE_UV_NUMBER    = "SDL.texture.create.opengl.texture_uv",
        SDL_PROP_TEXTURE_CREATE_OPENGL_TEXTURE_U_NUMBER     = "SDL.texture.create.opengl.texture_u",
        SDL_PROP_TEXTURE_CREATE_OPENGL_TEXTURE_V_NUMBER     = "SDL.texture.create.opengl.texture_v",
        SDL_PROP_TEXTURE_CREATE_OPENGLES2_TEXTURE_NUMBER    = "SDL.texture.create.opengles2.texture",
        SDL_PROP_TEXTURE_CREATE_OPENGLES2_TEXTURE_UV_NUMBER = "SDL.texture.create.opengles2.texture_uv",
        SDL_PROP_TEXTURE_CREATE_OPENGLES2_TEXTURE_U_NUMBER  = "SDL.texture.create.opengles2.texture_u",
        SDL_PROP_TEXTURE_CREATE_OPENGLES2_TEXTURE_V_NUMBER  = "SDL.texture.create.opengles2.texture_v",
        SDL_PROP_TEXTURE_CREATE_VULKAN_TEXTURE_NUMBER       = "SDL.texture.create.vulkan.texture",
        SDL_PROP_TEXTURE_CREATE_VULKAN_LAYOUT_NUMBER        = "SDL.texture.create.vulkan.layout",
        SDL_PROP_TEXTURE_CREATE_GPU_TEXTURE_POINTER         = "SDL.texture.create.gpu.texture",
        SDL_PROP_TEXTURE_CREATE_GPU_TEXTURE_UV_POINTER      = "SDL.texture.create.gpu.texture_uv",
        SDL_PROP_TEXTURE_CREATE_GPU_TEXTURE_U_POINTER       = "SDL.texture.create.gpu.texture_u",
        SDL_PROP_TEXTURE_CREATE_GPU_TEXTURE_V_POINTER       = "SDL.texture.create.gpu.texture_v";

    public static final String
        SDL_PROP_TEXTURE_COLORSPACE_NUMBER               = "SDL.texture.colorspace",
        SDL_PROP_TEXTURE_FORMAT_NUMBER                   = "SDL.texture.format",
        SDL_PROP_TEXTURE_ACCESS_NUMBER                   = "SDL.texture.access",
        SDL_PROP_TEXTURE_WIDTH_NUMBER                    = "SDL.texture.width",
        SDL_PROP_TEXTURE_HEIGHT_NUMBER                   = "SDL.texture.height",
        SDL_PROP_TEXTURE_SDR_WHITE_POINT_FLOAT           = "SDL.texture.SDR_white_point",
        SDL_PROP_TEXTURE_HDR_HEADROOM_FLOAT              = "SDL.texture.HDR_headroom",
        SDL_PROP_TEXTURE_D3D11_TEXTURE_POINTER           = "SDL.texture.d3d11.texture",
        SDL_PROP_TEXTURE_D3D11_TEXTURE_U_POINTER         = "SDL.texture.d3d11.texture_u",
        SDL_PROP_TEXTURE_D3D11_TEXTURE_V_POINTER         = "SDL.texture.d3d11.texture_v",
        SDL_PROP_TEXTURE_D3D12_TEXTURE_POINTER           = "SDL.texture.d3d12.texture",
        SDL_PROP_TEXTURE_D3D12_TEXTURE_U_POINTER         = "SDL.texture.d3d12.texture_u",
        SDL_PROP_TEXTURE_D3D12_TEXTURE_V_POINTER         = "SDL.texture.d3d12.texture_v",
        SDL_PROP_TEXTURE_OPENGL_TEXTURE_NUMBER           = "SDL.texture.opengl.texture",
        SDL_PROP_TEXTURE_OPENGL_TEXTURE_UV_NUMBER        = "SDL.texture.opengl.texture_uv",
        SDL_PROP_TEXTURE_OPENGL_TEXTURE_U_NUMBER         = "SDL.texture.opengl.texture_u",
        SDL_PROP_TEXTURE_OPENGL_TEXTURE_V_NUMBER         = "SDL.texture.opengl.texture_v",
        SDL_PROP_TEXTURE_OPENGL_TEXTURE_TARGET_NUMBER    = "SDL.texture.opengl.target",
        SDL_PROP_TEXTURE_OPENGL_TEX_W_FLOAT              = "SDL.texture.opengl.tex_w",
        SDL_PROP_TEXTURE_OPENGL_TEX_H_FLOAT              = "SDL.texture.opengl.tex_h",
        SDL_PROP_TEXTURE_OPENGLES2_TEXTURE_NUMBER        = "SDL.texture.opengles2.texture",
        SDL_PROP_TEXTURE_OPENGLES2_TEXTURE_UV_NUMBER     = "SDL.texture.opengles2.texture_uv",
        SDL_PROP_TEXTURE_OPENGLES2_TEXTURE_U_NUMBER      = "SDL.texture.opengles2.texture_u",
        SDL_PROP_TEXTURE_OPENGLES2_TEXTURE_V_NUMBER      = "SDL.texture.opengles2.texture_v",
        SDL_PROP_TEXTURE_OPENGLES2_TEXTURE_TARGET_NUMBER = "SDL.texture.opengles2.target",
        SDL_PROP_TEXTURE_VULKAN_TEXTURE_NUMBER           = "SDL.texture.vulkan.texture",
        SDL_PROP_TEXTURE_GPU_TEXTURE_POINTER             = "SDL.texture.gpu.texture",
        SDL_PROP_TEXTURE_GPU_TEXTURE_UV_POINTER          = "SDL.texture.gpu.texture_uv",
        SDL_PROP_TEXTURE_GPU_TEXTURE_U_POINTER           = "SDL.texture.gpu.texture_u",
        SDL_PROP_TEXTURE_GPU_TEXTURE_V_POINTER           = "SDL.texture.gpu.texture_v";

    public static final int
        SDL_RENDERER_VSYNC_DISABLED = 0,
        SDL_RENDERER_VSYNC_ADAPTIVE = -1;

    public static final int SDL_DEBUG_TEXT_FONT_CHARACTER_SIZE = 8;

    protected SDLRender() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetNumRenderDrivers ] ---

    /** {@code int SDL_GetNumRenderDrivers(void)} */
    public static int SDL_GetNumRenderDrivers() {
        return $.GetNumRenderDrivers();
    }

    // --- [ SDL_GetRenderDriver ] ---

    /** {@code char const * SDL_GetRenderDriver(int index)} */
    public static @Nullable @NativeType("char const *") String SDL_GetRenderDriver(int index) {
        var __result = $.GetRenderDriver(index);
        return memASCIISafe(__result);
    }

    // --- [ SDL_CreateWindowAndRenderer ] ---

    /** {@code bool SDL_CreateWindowAndRenderer(char const * title, int width, int height, SDL_WindowFlags window_flags, SDL_Window ** window, SDL_Renderer ** renderer)} */
    public static @NativeType("bool") boolean SDL_CreateWindowAndRenderer(@NativeType("char const *") ByteBuffer title, int width, int height, @NativeType("SDL_WindowFlags") long window_flags, @NativeType("SDL_Window **") PointerBuffer window, @NativeType("SDL_Renderer **") PointerBuffer renderer) {
        if (CHECKS) {
            checkNT1(title);
            check(window, 1);
            check(renderer, 1);
        }
        return $.CreateWindowAndRenderer(memAddress(title), width, height, window_flags, memAddress(window), memAddress(renderer));
    }

    /** {@code bool SDL_CreateWindowAndRenderer(char const * title, int width, int height, SDL_WindowFlags window_flags, SDL_Window ** window, SDL_Renderer ** renderer)} */
    public static @NativeType("bool") boolean SDL_CreateWindowAndRenderer(@NativeType("char const *") CharSequence title, int width, int height, @NativeType("SDL_WindowFlags") long window_flags, @NativeType("SDL_Window **") PointerBuffer window, @NativeType("SDL_Renderer **") PointerBuffer renderer) {
        if (CHECKS) {
            check(window, 1);
            check(renderer, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.CreateWindowAndRenderer(titleEncoded, width, height, window_flags, memAddress(window), memAddress(renderer));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_CreateRenderer ] ---

    /** {@code SDL_Renderer * SDL_CreateRenderer(SDL_Window * window, char const * name)} */
    public static @NativeType("SDL_Renderer *") long SDL_CreateRenderer(@NativeType("SDL_Window *") long window, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.CreateRenderer(window, memAddress(name));
    }

    /** {@code SDL_Renderer * SDL_CreateRenderer(SDL_Window * window, char const * name)} */
    public static @NativeType("SDL_Renderer *") long SDL_CreateRenderer(@NativeType("SDL_Window *") long window, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.CreateRenderer(window, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_CreateRendererWithProperties ] ---

    /** {@code SDL_Renderer * SDL_CreateRendererWithProperties(SDL_PropertiesID props)} */
    public static @NativeType("SDL_Renderer *") long SDL_CreateRendererWithProperties(@NativeType("SDL_PropertiesID") int props) {
        return $.CreateRendererWithProperties(props);
    }

    // --- [ SDL_CreateGPURenderer ] ---

    /** {@code SDL_Renderer * SDL_CreateGPURenderer(SDL_GPUDevice * device, SDL_Window * window)} */
    public static @NativeType("SDL_Renderer *") long SDL_CreateGPURenderer(@NativeType("SDL_GPUDevice *") long device, @NativeType("SDL_Window *") long window) {
        return $.CreateGPURenderer(device, window);
    }

    // --- [ SDL_GetGPURendererDevice ] ---

    /** {@code SDL_GPUDevice * SDL_GetGPURendererDevice(SDL_Renderer * renderer)} */
    public static @NativeType("SDL_GPUDevice *") long SDL_GetGPURendererDevice(@NativeType("SDL_Renderer *") long renderer) {
        return $.GetGPURendererDevice(renderer);
    }

    // --- [ SDL_CreateSoftwareRenderer ] ---

    /** {@code SDL_Renderer * SDL_CreateSoftwareRenderer(SDL_Surface * surface)} */
    public static @NativeType("SDL_Renderer *") long SDL_CreateSoftwareRenderer(@NativeType("SDL_Surface *") SDL_Surface surface) {
        return $.CreateSoftwareRenderer(surface.address());
    }

    // --- [ SDL_GetRenderer ] ---

    /** {@code SDL_Renderer * SDL_GetRenderer(SDL_Window * window)} */
    public static @NativeType("SDL_Renderer *") long SDL_GetRenderer(@NativeType("SDL_Window *") long window) {
        return $.GetRenderer(window);
    }

    // --- [ SDL_GetRenderWindow ] ---

    /** {@code SDL_Window * SDL_GetRenderWindow(SDL_Renderer * renderer)} */
    public static @NativeType("SDL_Window *") long SDL_GetRenderWindow(@NativeType("SDL_Renderer *") long renderer) {
        return $.GetRenderWindow(renderer);
    }

    // --- [ SDL_GetRendererName ] ---

    /** {@code char const * SDL_GetRendererName(SDL_Renderer * renderer)} */
    public static @Nullable @NativeType("char const *") String SDL_GetRendererName(@NativeType("SDL_Renderer *") long renderer) {
        var __result = $.GetRendererName(renderer);
        return memASCIISafe(__result);
    }

    // --- [ SDL_GetRendererProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetRendererProperties(SDL_Renderer * renderer)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetRendererProperties(@NativeType("SDL_Renderer *") long renderer) {
        return $.GetRendererProperties(renderer);
    }

    // --- [ SDL_GetRenderOutputSize ] ---

    /** {@code bool SDL_GetRenderOutputSize(SDL_Renderer * renderer, int * w, int * h)} */
    public static @NativeType("bool") boolean SDL_GetRenderOutputSize(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("int *") IntBuffer w, @Nullable @NativeType("int *") IntBuffer h) {
        if (CHECKS) {
            checkSafe(w, 1);
            checkSafe(h, 1);
        }
        return $.GetRenderOutputSize(renderer, memAddressSafe(w), memAddressSafe(h));
    }

    // --- [ SDL_GetCurrentRenderOutputSize ] ---

    /** {@code bool SDL_GetCurrentRenderOutputSize(SDL_Renderer * renderer, int * w, int * h)} */
    public static @NativeType("bool") boolean SDL_GetCurrentRenderOutputSize(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("int *") IntBuffer w, @Nullable @NativeType("int *") IntBuffer h) {
        if (CHECKS) {
            checkSafe(w, 1);
            checkSafe(h, 1);
        }
        return $.GetCurrentRenderOutputSize(renderer, memAddressSafe(w), memAddressSafe(h));
    }

    // --- [ SDL_CreateTexture ] ---

    /** {@code SDL_Texture * SDL_CreateTexture(SDL_Renderer * renderer, SDL_PixelFormat format, SDL_TextureAccess access, int w, int h)} */
    public static @Nullable @NativeType("SDL_Texture *") SDL_Texture SDL_CreateTexture(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_PixelFormat") int format, @NativeType("SDL_TextureAccess") int access, int w, int h) {
        var __result = $.CreateTexture(renderer, format, access, w, h);
        return SDL_Texture.createSafe(__result);
    }

    // --- [ SDL_CreateTextureFromSurface ] ---

    /** {@code SDL_Texture * SDL_CreateTextureFromSurface(SDL_Renderer * renderer, SDL_Surface * surface)} */
    public static @Nullable @NativeType("SDL_Texture *") SDL_Texture SDL_CreateTextureFromSurface(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Surface *") SDL_Surface surface) {
        var __result = $.CreateTextureFromSurface(renderer, surface.address());
        return SDL_Texture.createSafe(__result);
    }

    // --- [ SDL_CreateTextureWithProperties ] ---

    /** {@code SDL_Texture * SDL_CreateTextureWithProperties(SDL_Renderer * renderer, SDL_PropertiesID props)} */
    public static @Nullable @NativeType("SDL_Texture *") SDL_Texture SDL_CreateTextureWithProperties(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_PropertiesID") int props) {
        var __result = $.CreateTextureWithProperties(renderer, props);
        return SDL_Texture.createSafe(__result);
    }

    // --- [ SDL_GetTextureProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetTextureProperties(SDL_Texture * texture)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetTextureProperties(@NativeType("SDL_Texture *") SDL_Texture texture) {
        return $.GetTextureProperties(texture.address());
    }

    // --- [ SDL_GetRendererFromTexture ] ---

    /** {@code SDL_Renderer * SDL_GetRendererFromTexture(SDL_Texture * texture)} */
    public static @NativeType("SDL_Renderer *") long SDL_GetRendererFromTexture(@NativeType("SDL_Texture *") SDL_Texture texture) {
        return $.GetRendererFromTexture(texture.address());
    }

    // --- [ SDL_GetTextureSize ] ---

    /** {@code bool SDL_GetTextureSize(SDL_Texture * texture, float * w, float * h)} */
    public static @NativeType("bool") boolean SDL_GetTextureSize(@NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("float *") FloatBuffer w, @Nullable @NativeType("float *") FloatBuffer h) {
        if (CHECKS) {
            checkSafe(w, 1);
            checkSafe(h, 1);
        }
        return $.GetTextureSize(texture.address(), memAddressSafe(w), memAddressSafe(h));
    }

    // --- [ SDL_SetTexturePalette ] ---

    /** {@code bool SDL_SetTexturePalette(SDL_Texture * texture, SDL_Palette * palette)} */
    public static @NativeType("bool") boolean SDL_SetTexturePalette(@NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("SDL_Palette *") SDL_Palette palette) {
        return $.SetTexturePalette(texture.address(), palette.address());
    }

    // --- [ SDL_GetTexturePalette ] ---

    /** {@code SDL_Palette * SDL_GetTexturePalette(SDL_Texture * texture)} */
    public static @Nullable @NativeType("SDL_Palette *") SDL_Palette SDL_GetTexturePalette(@NativeType("SDL_Texture *") SDL_Texture texture) {
        var __result = $.GetTexturePalette(texture.address());
        return SDL_Palette.createSafe(__result);
    }

    // --- [ SDL_SetTextureColorMod ] ---

    /** {@code bool SDL_SetTextureColorMod(SDL_Texture * texture, Uint8 r, Uint8 g, Uint8 b)} */
    public static @NativeType("bool") boolean SDL_SetTextureColorMod(@NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("Uint8") byte r, @NativeType("Uint8") byte g, @NativeType("Uint8") byte b) {
        return $.SetTextureColorMod(texture.address(), r, g, b);
    }

    // --- [ SDL_SetTextureColorModFloat ] ---

    /** {@code bool SDL_SetTextureColorModFloat(SDL_Texture * texture, float r, float g, float b)} */
    public static @NativeType("bool") boolean SDL_SetTextureColorModFloat(@NativeType("SDL_Texture *") SDL_Texture texture, float r, float g, float b) {
        return $.SetTextureColorModFloat(texture.address(), r, g, b);
    }

    // --- [ SDL_GetTextureColorMod ] ---

    /** {@code bool SDL_GetTextureColorMod(SDL_Texture * texture, Uint8 * r, Uint8 * g, Uint8 * b)} */
    public static @NativeType("bool") boolean SDL_GetTextureColorMod(@NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("Uint8 *") ByteBuffer r, @Nullable @NativeType("Uint8 *") ByteBuffer g, @Nullable @NativeType("Uint8 *") ByteBuffer b) {
        if (CHECKS) {
            checkSafe(r, 1);
            checkSafe(g, 1);
            checkSafe(b, 1);
        }
        return $.GetTextureColorMod(texture.address(), memAddressSafe(r), memAddressSafe(g), memAddressSafe(b));
    }

    // --- [ SDL_GetTextureColorModFloat ] ---

    /** {@code bool SDL_GetTextureColorModFloat(SDL_Texture * texture, float * r, float * g, float * b)} */
    public static @NativeType("bool") boolean SDL_GetTextureColorModFloat(@NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("float *") FloatBuffer r, @Nullable @NativeType("float *") FloatBuffer g, @Nullable @NativeType("float *") FloatBuffer b) {
        if (CHECKS) {
            checkSafe(r, 1);
            checkSafe(g, 1);
            checkSafe(b, 1);
        }
        return $.GetTextureColorModFloat(texture.address(), memAddressSafe(r), memAddressSafe(g), memAddressSafe(b));
    }

    // --- [ SDL_SetTextureAlphaMod ] ---

    /** {@code bool SDL_SetTextureAlphaMod(SDL_Texture * texture, Uint8 alpha)} */
    public static @NativeType("bool") boolean SDL_SetTextureAlphaMod(@NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("Uint8") byte alpha) {
        return $.SetTextureAlphaMod(texture.address(), alpha);
    }

    // --- [ SDL_SetTextureAlphaModFloat ] ---

    /** {@code bool SDL_SetTextureAlphaModFloat(SDL_Texture * texture, float alpha)} */
    public static @NativeType("bool") boolean SDL_SetTextureAlphaModFloat(@NativeType("SDL_Texture *") SDL_Texture texture, float alpha) {
        return $.SetTextureAlphaModFloat(texture.address(), alpha);
    }

    // --- [ SDL_GetTextureAlphaMod ] ---

    /** {@code bool SDL_GetTextureAlphaMod(SDL_Texture * texture, Uint8 * alpha)} */
    public static @NativeType("bool") boolean SDL_GetTextureAlphaMod(@NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("Uint8 *") ByteBuffer alpha) {
        if (CHECKS) {
            check(alpha, 1);
        }
        return $.GetTextureAlphaMod(texture.address(), memAddress(alpha));
    }

    // --- [ SDL_GetTextureAlphaModFloat ] ---

    /** {@code bool SDL_GetTextureAlphaModFloat(SDL_Texture * texture, float * alpha)} */
    public static @NativeType("bool") boolean SDL_GetTextureAlphaModFloat(@NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("float *") FloatBuffer alpha) {
        if (CHECKS) {
            check(alpha, 1);
        }
        return $.GetTextureAlphaModFloat(texture.address(), memAddress(alpha));
    }

    // --- [ SDL_SetTextureBlendMode ] ---

    /** {@code bool SDL_SetTextureBlendMode(SDL_Texture * texture, SDL_BlendMode blendMode)} */
    public static @NativeType("bool") boolean SDL_SetTextureBlendMode(@NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("SDL_BlendMode") int blendMode) {
        return $.SetTextureBlendMode(texture.address(), blendMode);
    }

    // --- [ SDL_GetTextureBlendMode ] ---

    /** {@code bool SDL_GetTextureBlendMode(SDL_Texture * texture, SDL_BlendMode * blendMode)} */
    public static @NativeType("bool") boolean SDL_GetTextureBlendMode(@NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("SDL_BlendMode *") IntBuffer blendMode) {
        if (CHECKS) {
            check(blendMode, 1);
        }
        return $.GetTextureBlendMode(texture.address(), memAddress(blendMode));
    }

    // --- [ SDL_SetTextureScaleMode ] ---

    /** {@code bool SDL_SetTextureScaleMode(SDL_Texture * texture, SDL_ScaleMode scaleMode)} */
    public static @NativeType("bool") boolean SDL_SetTextureScaleMode(@NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("SDL_ScaleMode") int scaleMode) {
        return $.SetTextureScaleMode(texture.address(), scaleMode);
    }

    // --- [ SDL_GetTextureScaleMode ] ---

    /** {@code bool SDL_GetTextureScaleMode(SDL_Texture * texture, SDL_ScaleMode * scaleMode)} */
    public static @NativeType("bool") boolean SDL_GetTextureScaleMode(@NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("SDL_ScaleMode *") IntBuffer scaleMode) {
        if (CHECKS) {
            check(scaleMode, 1);
        }
        return $.GetTextureScaleMode(texture.address(), memAddress(scaleMode));
    }

    // --- [ SDL_UpdateTexture ] ---

    /** {@code bool SDL_UpdateTexture(SDL_Texture * texture, SDL_Rect const * rect, void const * pixels, int pitch)} */
    public static @NativeType("bool") boolean SDL_UpdateTexture(@NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_Rect const *") SDL_Rect rect, @NativeType("void const *") ByteBuffer pixels, int pitch) {
        return $.UpdateTexture(texture.address(), memAddressSafe(rect), memAddress(pixels), pitch);
    }

    // --- [ SDL_UpdateYUVTexture ] ---

    /** {@code bool SDL_UpdateYUVTexture(SDL_Texture * texture, SDL_Rect const * rect, Uint8 const * Yplane, int Ypitch, Uint8 const * Uplane, int Upitch, Uint8 const * Vplane, int Vpitch)} */
    public static @NativeType("bool") boolean SDL_UpdateYUVTexture(@NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_Rect const *") SDL_Rect rect, @NativeType("Uint8 const *") ByteBuffer Yplane, int Ypitch, @NativeType("Uint8 const *") ByteBuffer Uplane, int Upitch, @NativeType("Uint8 const *") ByteBuffer Vplane, int Vpitch) {
        return $.UpdateYUVTexture(texture.address(), memAddressSafe(rect), memAddress(Yplane), Ypitch, memAddress(Uplane), Upitch, memAddress(Vplane), Vpitch);
    }

    // --- [ SDL_UpdateNVTexture ] ---

    /** {@code bool SDL_UpdateNVTexture(SDL_Texture * texture, SDL_Rect const * rect, Uint8 const * Yplane, int Ypitch, Uint8 const * UVplane, int UVpitch)} */
    public static @NativeType("bool") boolean SDL_UpdateNVTexture(@NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_Rect const *") SDL_Rect rect, @NativeType("Uint8 const *") ByteBuffer Yplane, int Ypitch, @NativeType("Uint8 const *") ByteBuffer UVplane, int UVpitch) {
        return $.UpdateNVTexture(texture.address(), memAddressSafe(rect), memAddress(Yplane), Ypitch, memAddress(UVplane), UVpitch);
    }

    // --- [ SDL_LockTexture ] ---

    /** {@code bool SDL_LockTexture(SDL_Texture * texture, SDL_Rect const * rect, void ** pixels, int * pitch)} */
    public static @NativeType("bool") boolean SDL_LockTexture(@NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_Rect const *") SDL_Rect rect, @NativeType("void **") PointerBuffer pixels, @NativeType("int *") IntBuffer pitch) {
        if (CHECKS) {
            check(pixels, 1);
            check(pitch, 1);
        }
        return $.LockTexture(texture.address(), memAddressSafe(rect), memAddress(pixels), memAddress(pitch));
    }

    // --- [ SDL_LockTextureToSurface ] ---

    /** {@code bool SDL_LockTextureToSurface(SDL_Texture * texture, SDL_Rect const * rect, SDL_Surface ** surface)} */
    public static @NativeType("bool") boolean SDL_LockTextureToSurface(@NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_Rect const *") SDL_Rect rect, @NativeType("SDL_Surface **") PointerBuffer surface) {
        if (CHECKS) {
            check(surface, 1);
        }
        return $.LockTextureToSurface(texture.address(), memAddressSafe(rect), memAddress(surface));
    }

    // --- [ SDL_UnlockTexture ] ---

    /** {@code void SDL_UnlockTexture(SDL_Texture * texture)} */
    public static void SDL_UnlockTexture(@NativeType("SDL_Texture *") SDL_Texture texture) {
        $.UnlockTexture(texture.address());
    }

    // --- [ SDL_SetRenderTarget ] ---

    /** {@code bool SDL_SetRenderTarget(SDL_Renderer * renderer, SDL_Texture * texture)} */
    public static @NativeType("bool") boolean SDL_SetRenderTarget(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_Texture *") SDL_Texture texture) {
        return $.SetRenderTarget(renderer, memAddressSafe(texture));
    }

    // --- [ SDL_GetRenderTarget ] ---

    /** {@code SDL_Texture * SDL_GetRenderTarget(SDL_Renderer * renderer)} */
    public static @Nullable @NativeType("SDL_Texture *") SDL_Texture SDL_GetRenderTarget(@NativeType("SDL_Renderer *") long renderer) {
        var __result = $.GetRenderTarget(renderer);
        return SDL_Texture.createSafe(__result);
    }

    // --- [ SDL_SetRenderLogicalPresentation ] ---

    /** {@code bool SDL_SetRenderLogicalPresentation(SDL_Renderer * renderer, int w, int h, SDL_RendererLogicalPresentation mode)} */
    public static @NativeType("bool") boolean SDL_SetRenderLogicalPresentation(@NativeType("SDL_Renderer *") long renderer, int w, int h, @NativeType("SDL_RendererLogicalPresentation") int mode) {
        return $.SetRenderLogicalPresentation(renderer, w, h, mode);
    }

    // --- [ SDL_GetRenderLogicalPresentation ] ---

    /** {@code bool SDL_GetRenderLogicalPresentation(SDL_Renderer * renderer, int * w, int * h, SDL_RendererLogicalPresentation * mode)} */
    public static @NativeType("bool") boolean SDL_GetRenderLogicalPresentation(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("int *") IntBuffer w, @Nullable @NativeType("int *") IntBuffer h, @Nullable @NativeType("SDL_RendererLogicalPresentation *") IntBuffer mode) {
        if (CHECKS) {
            checkSafe(w, 1);
            checkSafe(h, 1);
            checkSafe(mode, 1);
        }
        return $.GetRenderLogicalPresentation(renderer, memAddressSafe(w), memAddressSafe(h), memAddressSafe(mode));
    }

    // --- [ SDL_GetRenderLogicalPresentationRect ] ---

    /** {@code bool SDL_GetRenderLogicalPresentationRect(SDL_Renderer * renderer, SDL_FRect * rect)} */
    public static @NativeType("bool") boolean SDL_GetRenderLogicalPresentationRect(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_FRect *") SDL_FRect rect) {
        return $.GetRenderLogicalPresentationRect(renderer, rect.address());
    }

    // --- [ SDL_RenderCoordinatesFromWindow ] ---

    /** {@code bool SDL_RenderCoordinatesFromWindow(SDL_Renderer * renderer, float window_x, float window_y, float * x, float * y)} */
    public static @NativeType("bool") boolean SDL_RenderCoordinatesFromWindow(@NativeType("SDL_Renderer *") long renderer, float window_x, float window_y, @Nullable @NativeType("float *") FloatBuffer x, @Nullable @NativeType("float *") FloatBuffer y) {
        if (CHECKS) {
            checkSafe(x, 1);
            checkSafe(y, 1);
        }
        return $.RenderCoordinatesFromWindow(renderer, window_x, window_y, memAddressSafe(x), memAddressSafe(y));
    }

    // --- [ SDL_RenderCoordinatesToWindow ] ---

    /** {@code bool SDL_RenderCoordinatesToWindow(SDL_Renderer * renderer, float x, float y, float * window_x, float * window_y)} */
    public static @NativeType("bool") boolean SDL_RenderCoordinatesToWindow(@NativeType("SDL_Renderer *") long renderer, float x, float y, @Nullable @NativeType("float *") FloatBuffer window_x, @Nullable @NativeType("float *") FloatBuffer window_y) {
        if (CHECKS) {
            checkSafe(window_x, 1);
            checkSafe(window_y, 1);
        }
        return $.RenderCoordinatesToWindow(renderer, x, y, memAddressSafe(window_x), memAddressSafe(window_y));
    }

    // --- [ SDL_ConvertEventToRenderCoordinates ] ---

    /** {@code bool SDL_ConvertEventToRenderCoordinates(SDL_Renderer * renderer, SDL_Event * event)} */
    public static @NativeType("bool") boolean SDL_ConvertEventToRenderCoordinates(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Event *") SDL_Event event) {
        return $.ConvertEventToRenderCoordinates(renderer, event.address());
    }

    // --- [ SDL_SetRenderViewport ] ---

    /** {@code bool SDL_SetRenderViewport(SDL_Renderer * renderer, SDL_Rect const * rect)} */
    public static @NativeType("bool") boolean SDL_SetRenderViewport(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_Rect const *") SDL_Rect rect) {
        return $.SetRenderViewport(renderer, memAddressSafe(rect));
    }

    // --- [ SDL_GetRenderViewport ] ---

    /** {@code bool SDL_GetRenderViewport(SDL_Renderer * renderer, SDL_Rect * rect)} */
    public static @NativeType("bool") boolean SDL_GetRenderViewport(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Rect *") SDL_Rect rect) {
        return $.GetRenderViewport(renderer, rect.address());
    }

    // --- [ SDL_RenderViewportSet ] ---

    /** {@code bool SDL_RenderViewportSet(SDL_Renderer * renderer)} */
    public static @NativeType("bool") boolean SDL_RenderViewportSet(@NativeType("SDL_Renderer *") long renderer) {
        return $.RenderViewportSet(renderer);
    }

    // --- [ SDL_GetRenderSafeArea ] ---

    /** {@code bool SDL_GetRenderSafeArea(SDL_Renderer * renderer, SDL_Rect * rect)} */
    public static @NativeType("bool") boolean SDL_GetRenderSafeArea(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Rect *") SDL_Rect rect) {
        return $.GetRenderSafeArea(renderer, rect.address());
    }

    // --- [ SDL_SetRenderClipRect ] ---

    /** {@code bool SDL_SetRenderClipRect(SDL_Renderer * renderer, SDL_Rect const * rect)} */
    public static @NativeType("bool") boolean SDL_SetRenderClipRect(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_Rect const *") SDL_Rect rect) {
        return $.SetRenderClipRect(renderer, memAddressSafe(rect));
    }

    // --- [ SDL_GetRenderClipRect ] ---

    /** {@code bool SDL_GetRenderClipRect(SDL_Renderer * renderer, SDL_Rect * rect)} */
    public static @NativeType("bool") boolean SDL_GetRenderClipRect(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Rect *") SDL_Rect rect) {
        return $.GetRenderClipRect(renderer, rect.address());
    }

    // --- [ SDL_RenderClipEnabled ] ---

    /** {@code bool SDL_RenderClipEnabled(SDL_Renderer * renderer)} */
    public static @NativeType("bool") boolean SDL_RenderClipEnabled(@NativeType("SDL_Renderer *") long renderer) {
        return $.RenderClipEnabled(renderer);
    }

    // --- [ SDL_SetRenderScale ] ---

    /** {@code bool SDL_SetRenderScale(SDL_Renderer * renderer, float scaleX, float scaleY)} */
    public static @NativeType("bool") boolean SDL_SetRenderScale(@NativeType("SDL_Renderer *") long renderer, float scaleX, float scaleY) {
        return $.SetRenderScale(renderer, scaleX, scaleY);
    }

    // --- [ SDL_GetRenderScale ] ---

    /** {@code bool SDL_GetRenderScale(SDL_Renderer * renderer, float * scaleX, float * scaleY)} */
    public static @NativeType("bool") boolean SDL_GetRenderScale(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("float *") FloatBuffer scaleX, @Nullable @NativeType("float *") FloatBuffer scaleY) {
        if (CHECKS) {
            checkSafe(scaleX, 1);
            checkSafe(scaleY, 1);
        }
        return $.GetRenderScale(renderer, memAddressSafe(scaleX), memAddressSafe(scaleY));
    }

    // --- [ SDL_SetRenderDrawColor ] ---

    /** {@code bool SDL_SetRenderDrawColor(SDL_Renderer * renderer, Uint8 r, Uint8 g, Uint8 b, Uint8 a)} */
    public static @NativeType("bool") boolean SDL_SetRenderDrawColor(@NativeType("SDL_Renderer *") long renderer, @NativeType("Uint8") byte r, @NativeType("Uint8") byte g, @NativeType("Uint8") byte b, @NativeType("Uint8") byte a) {
        return $.SetRenderDrawColor(renderer, r, g, b, a);
    }

    // --- [ SDL_SetRenderDrawColorFloat ] ---

    /** {@code bool SDL_SetRenderDrawColorFloat(SDL_Renderer * renderer, float r, float g, float b, float a)} */
    public static @NativeType("bool") boolean SDL_SetRenderDrawColorFloat(@NativeType("SDL_Renderer *") long renderer, float r, float g, float b, float a) {
        return $.SetRenderDrawColorFloat(renderer, r, g, b, a);
    }

    // --- [ SDL_GetRenderDrawColor ] ---

    /** {@code bool SDL_GetRenderDrawColor(SDL_Renderer * renderer, Uint8 * r, Uint8 * g, Uint8 * b, Uint8 * a)} */
    public static @NativeType("bool") boolean SDL_GetRenderDrawColor(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("Uint8 *") ByteBuffer r, @Nullable @NativeType("Uint8 *") ByteBuffer g, @Nullable @NativeType("Uint8 *") ByteBuffer b, @Nullable @NativeType("Uint8 *") ByteBuffer a) {
        if (CHECKS) {
            checkSafe(r, 1);
            checkSafe(g, 1);
            checkSafe(b, 1);
            checkSafe(a, 1);
        }
        return $.GetRenderDrawColor(renderer, memAddressSafe(r), memAddressSafe(g), memAddressSafe(b), memAddressSafe(a));
    }

    // --- [ SDL_GetRenderDrawColorFloat ] ---

    /** {@code bool SDL_GetRenderDrawColorFloat(SDL_Renderer * renderer, float * r, float * g, float * b, float * a)} */
    public static @NativeType("bool") boolean SDL_GetRenderDrawColorFloat(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("float *") FloatBuffer r, @Nullable @NativeType("float *") FloatBuffer g, @Nullable @NativeType("float *") FloatBuffer b, @Nullable @NativeType("float *") FloatBuffer a) {
        if (CHECKS) {
            checkSafe(r, 1);
            checkSafe(g, 1);
            checkSafe(b, 1);
            checkSafe(a, 1);
        }
        return $.GetRenderDrawColorFloat(renderer, memAddressSafe(r), memAddressSafe(g), memAddressSafe(b), memAddressSafe(a));
    }

    // --- [ SDL_SetRenderColorScale ] ---

    /** {@code bool SDL_SetRenderColorScale(SDL_Renderer * renderer, float scale)} */
    public static @NativeType("bool") boolean SDL_SetRenderColorScale(@NativeType("SDL_Renderer *") long renderer, float scale) {
        return $.SetRenderColorScale(renderer, scale);
    }

    // --- [ SDL_GetRenderColorScale ] ---

    /** {@code bool SDL_GetRenderColorScale(SDL_Renderer * renderer, float * scale)} */
    public static @NativeType("bool") boolean SDL_GetRenderColorScale(@NativeType("SDL_Renderer *") long renderer, @NativeType("float *") FloatBuffer scale) {
        if (CHECKS) {
            check(scale, 1);
        }
        return $.GetRenderColorScale(renderer, memAddress(scale));
    }

    // --- [ SDL_SetRenderDrawBlendMode ] ---

    /** {@code bool SDL_SetRenderDrawBlendMode(SDL_Renderer * renderer, SDL_BlendMode blendMode)} */
    public static @NativeType("bool") boolean SDL_SetRenderDrawBlendMode(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_BlendMode") int blendMode) {
        return $.SetRenderDrawBlendMode(renderer, blendMode);
    }

    // --- [ SDL_GetRenderDrawBlendMode ] ---

    /** {@code bool SDL_GetRenderDrawBlendMode(SDL_Renderer * renderer, SDL_BlendMode * blendMode)} */
    public static @NativeType("bool") boolean SDL_GetRenderDrawBlendMode(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_BlendMode *") IntBuffer blendMode) {
        if (CHECKS) {
            check(blendMode, 1);
        }
        return $.GetRenderDrawBlendMode(renderer, memAddress(blendMode));
    }

    // --- [ SDL_RenderClear ] ---

    /** {@code bool SDL_RenderClear(SDL_Renderer * renderer)} */
    public static @NativeType("bool") boolean SDL_RenderClear(@NativeType("SDL_Renderer *") long renderer) {
        return $.RenderClear(renderer);
    }

    // --- [ SDL_RenderPoint ] ---

    /** {@code bool SDL_RenderPoint(SDL_Renderer * renderer, float x, float y)} */
    public static @NativeType("bool") boolean SDL_RenderPoint(@NativeType("SDL_Renderer *") long renderer, float x, float y) {
        return $.RenderPoint(renderer, x, y);
    }

    // --- [ SDL_RenderPoints ] ---

    /** {@code bool SDL_RenderPoints(SDL_Renderer * renderer, SDL_FPoint const * points, int count)} */
    public static @NativeType("bool") boolean SDL_RenderPoints(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_FPoint const *") SDL_FPoint.Buffer points) {
        return $.RenderPoints(renderer, points.address(), points.remaining());
    }

    // --- [ SDL_RenderLine ] ---

    /** {@code bool SDL_RenderLine(SDL_Renderer * renderer, float x1, float y1, float x2, float y2)} */
    public static @NativeType("bool") boolean SDL_RenderLine(@NativeType("SDL_Renderer *") long renderer, float x1, float y1, float x2, float y2) {
        return $.RenderLine(renderer, x1, y1, x2, y2);
    }

    // --- [ SDL_RenderLines ] ---

    /** {@code bool SDL_RenderLines(SDL_Renderer * renderer, SDL_FPoint const * points, int count)} */
    public static @NativeType("bool") boolean SDL_RenderLines(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_FPoint const *") SDL_FPoint.Buffer points) {
        return $.RenderLines(renderer, points.address(), points.remaining());
    }

    // --- [ SDL_RenderRect ] ---

    /** {@code bool SDL_RenderRect(SDL_Renderer * renderer, SDL_FRect const * rect)} */
    public static @NativeType("bool") boolean SDL_RenderRect(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_FRect const *") SDL_FRect rect) {
        return $.RenderRect(renderer, memAddressSafe(rect));
    }

    // --- [ SDL_RenderRects ] ---

    /** {@code bool SDL_RenderRects(SDL_Renderer * renderer, SDL_FRect const * rects, int count)} */
    public static @NativeType("bool") boolean SDL_RenderRects(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_FRect const *") SDL_FRect.Buffer rects) {
        return $.RenderRects(renderer, rects.address(), rects.remaining());
    }

    // --- [ SDL_RenderFillRect ] ---

    /** {@code bool SDL_RenderFillRect(SDL_Renderer * renderer, SDL_FRect const * rect)} */
    public static @NativeType("bool") boolean SDL_RenderFillRect(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_FRect const *") SDL_FRect rect) {
        return $.RenderFillRect(renderer, memAddressSafe(rect));
    }

    // --- [ SDL_RenderFillRects ] ---

    /** {@code bool SDL_RenderFillRects(SDL_Renderer * renderer, SDL_FRect const * rects, int count)} */
    public static @NativeType("bool") boolean SDL_RenderFillRects(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_FRect const *") SDL_FRect.Buffer rects) {
        return $.RenderFillRects(renderer, rects.address(), rects.remaining());
    }

    // --- [ SDL_RenderTexture ] ---

    /** {@code bool SDL_RenderTexture(SDL_Renderer * renderer, SDL_Texture * texture, SDL_FRect const * srcrect, SDL_FRect const * dstrect)} */
    public static @NativeType("bool") boolean SDL_RenderTexture(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_FRect const *") SDL_FRect srcrect, @Nullable @NativeType("SDL_FRect const *") SDL_FRect dstrect) {
        return $.RenderTexture(renderer, texture.address(), memAddressSafe(srcrect), memAddressSafe(dstrect));
    }

    // --- [ SDL_RenderTextureRotated ] ---

    /** {@code bool SDL_RenderTextureRotated(SDL_Renderer * renderer, SDL_Texture * texture, SDL_FRect const * srcrect, SDL_FRect const * dstrect, double angle, SDL_FPoint const * center, SDL_FlipMode flip)} */
    public static @NativeType("bool") boolean SDL_RenderTextureRotated(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_FRect const *") SDL_FRect srcrect, @Nullable @NativeType("SDL_FRect const *") SDL_FRect dstrect, double angle, @Nullable @NativeType("SDL_FPoint const *") SDL_FPoint center, @NativeType("SDL_FlipMode") int flip) {
        return $.RenderTextureRotated(renderer, texture.address(), memAddressSafe(srcrect), memAddressSafe(dstrect), angle, memAddressSafe(center), flip);
    }

    // --- [ SDL_RenderTextureAffine ] ---

    /** {@code bool SDL_RenderTextureAffine(SDL_Renderer * renderer, SDL_Texture * texture, SDL_FRect const * srcrect, SDL_FPoint const * origin, SDL_FPoint const * right, SDL_FPoint const * down)} */
    public static @NativeType("bool") boolean SDL_RenderTextureAffine(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_FRect const *") SDL_FRect srcrect, @Nullable @NativeType("SDL_FPoint const *") SDL_FPoint origin, @Nullable @NativeType("SDL_FPoint const *") SDL_FPoint right, @Nullable @NativeType("SDL_FPoint const *") SDL_FPoint down) {
        return $.RenderTextureAffine(renderer, texture.address(), memAddressSafe(srcrect), memAddressSafe(origin), memAddressSafe(right), memAddressSafe(down));
    }

    // --- [ SDL_RenderTextureTiled ] ---

    /** {@code bool SDL_RenderTextureTiled(SDL_Renderer * renderer, SDL_Texture * texture, SDL_FRect const * srcrect, float scale, SDL_FRect const * dstrect)} */
    public static @NativeType("bool") boolean SDL_RenderTextureTiled(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_FRect const *") SDL_FRect srcrect, float scale, @Nullable @NativeType("SDL_FRect const *") SDL_FRect dstrect) {
        return $.RenderTextureTiled(renderer, texture.address(), memAddressSafe(srcrect), scale, memAddressSafe(dstrect));
    }

    // --- [ SDL_RenderTexture9Grid ] ---

    /** {@code bool SDL_RenderTexture9Grid(SDL_Renderer * renderer, SDL_Texture * texture, SDL_FRect const * srcrect, float left_width, float right_width, float top_height, float bottom_height, float scale, SDL_FRect const * dstrect)} */
    public static @NativeType("bool") boolean SDL_RenderTexture9Grid(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_FRect const *") SDL_FRect srcrect, float left_width, float right_width, float top_height, float bottom_height, float scale, @Nullable @NativeType("SDL_FRect const *") SDL_FRect dstrect) {
        return $.RenderTexture9Grid(renderer, texture.address(), memAddressSafe(srcrect), left_width, right_width, top_height, bottom_height, scale, memAddressSafe(dstrect));
    }

    // --- [ SDL_RenderTexture9GridTiled ] ---

    /** {@code bool SDL_RenderTexture9GridTiled(SDL_Renderer * renderer, SDL_Texture * texture, SDL_FRect const * srcrect, float left_width, float right_width, float top_height, float bottom_height, float scale, SDL_FRect const * dstrect, float tileScale)} */
    public static @NativeType("bool") boolean SDL_RenderTexture9GridTiled(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_Texture *") SDL_Texture texture, @Nullable @NativeType("SDL_FRect const *") SDL_FRect srcrect, float left_width, float right_width, float top_height, float bottom_height, float scale, @Nullable @NativeType("SDL_FRect const *") SDL_FRect dstrect, float tileScale) {
        return $.RenderTexture9GridTiled(renderer, texture.address(), memAddressSafe(srcrect), left_width, right_width, top_height, bottom_height, scale, memAddressSafe(dstrect), tileScale);
    }

    // --- [ SDL_RenderGeometry ] ---

    /** {@code bool SDL_RenderGeometry(SDL_Renderer * renderer, SDL_Texture * texture, SDL_Vertex const * vertices, int num_vertices, int const * indices, int num_indices)} */
    public static @NativeType("bool") boolean SDL_RenderGeometry(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("SDL_Vertex const *") SDL_Vertex.Buffer vertices, @Nullable @NativeType("int const *") IntBuffer indices) {
        return $.RenderGeometry(renderer, memAddressSafe(texture), vertices.address(), vertices.remaining(), memAddressSafe(indices), remainingSafe(indices));
    }

    // --- [ SDL_RenderGeometryRaw ] ---

    /** {@code bool SDL_RenderGeometryRaw(SDL_Renderer * renderer, SDL_Texture * texture, float const * xy, int xy_stride, SDL_FColor const * color, int color_stride, float const * uv, int uv_stride, int num_vertices, void const * indices, int num_indices, int size_indices)} */
    public static @NativeType("bool") boolean SDL_RenderGeometryRaw(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("float const *") FloatBuffer xy, int xy_stride, @NativeType("SDL_FColor const *") SDL_FColor.Buffer color, int color_stride, @Nullable @NativeType("float const *") FloatBuffer uv, int uv_stride, int num_vertices, @Nullable @NativeType("void const *") ByteBuffer indices, int num_indices, int size_indices) {
        if (CHECKS) {
            check(xy, (num_vertices * xy_stride) >> 2);
            check(color, (num_vertices * color_stride) / SDL_FColor.SIZEOF);
            checkSafe(uv, (num_vertices * uv_stride) >> 2);
            checkSafe(indices, num_indices * size_indices);
        }
        return $.RenderGeometryRaw(renderer, memAddressSafe(texture), memAddress(xy), xy_stride, color.address(), color_stride, memAddressSafe(uv), uv_stride, num_vertices, memAddressSafe(indices), num_indices, size_indices);
    }

    /** {@code bool SDL_RenderGeometryRaw(SDL_Renderer * renderer, SDL_Texture * texture, float const * xy, int xy_stride, SDL_FColor const * color, int color_stride, float const * uv, int uv_stride, int num_vertices, void const * indices, int num_indices, int size_indices)} */
    public static @NativeType("bool") boolean SDL_RenderGeometryRaw(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("float const *") FloatBuffer xy, int xy_stride, @NativeType("SDL_FColor const *") SDL_FColor.Buffer color, int color_stride, @Nullable @NativeType("float const *") FloatBuffer uv, int uv_stride, int num_vertices, @Nullable @NativeType("void const *") ShortBuffer indices, int num_indices, int size_indices) {
        if (CHECKS) {
            check(xy, (num_vertices * xy_stride) >> 2);
            check(color, (num_vertices * color_stride) / SDL_FColor.SIZEOF);
            checkSafe(uv, (num_vertices * uv_stride) >> 2);
            checkSafe(indices, (num_indices * size_indices) >> 1);
        }
        return $.RenderGeometryRaw(renderer, memAddressSafe(texture), memAddress(xy), xy_stride, color.address(), color_stride, memAddressSafe(uv), uv_stride, num_vertices, memAddressSafe(indices), num_indices, size_indices);
    }

    /** {@code bool SDL_RenderGeometryRaw(SDL_Renderer * renderer, SDL_Texture * texture, float const * xy, int xy_stride, SDL_FColor const * color, int color_stride, float const * uv, int uv_stride, int num_vertices, void const * indices, int num_indices, int size_indices)} */
    public static @NativeType("bool") boolean SDL_RenderGeometryRaw(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_Texture *") SDL_Texture texture, @NativeType("float const *") FloatBuffer xy, int xy_stride, @NativeType("SDL_FColor const *") SDL_FColor.Buffer color, int color_stride, @Nullable @NativeType("float const *") FloatBuffer uv, int uv_stride, int num_vertices, @Nullable @NativeType("void const *") IntBuffer indices, int num_indices, int size_indices) {
        if (CHECKS) {
            check(xy, (num_vertices * xy_stride) >> 2);
            check(color, (num_vertices * color_stride) / SDL_FColor.SIZEOF);
            checkSafe(uv, (num_vertices * uv_stride) >> 2);
            checkSafe(indices, (num_indices * size_indices) >> 2);
        }
        return $.RenderGeometryRaw(renderer, memAddressSafe(texture), memAddress(xy), xy_stride, color.address(), color_stride, memAddressSafe(uv), uv_stride, num_vertices, memAddressSafe(indices), num_indices, size_indices);
    }

    // --- [ SDL_SetRenderTextureAddressMode ] ---

    /** {@code bool SDL_SetRenderTextureAddressMode(SDL_Renderer * renderer, SDL_TextureAddressMode u_mode, SDL_TextureAddressMode v_mode)} */
    public static @NativeType("bool") boolean SDL_SetRenderTextureAddressMode(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_TextureAddressMode") int u_mode, @NativeType("SDL_TextureAddressMode") int v_mode) {
        return $.SetRenderTextureAddressMode(renderer, u_mode, v_mode);
    }

    // --- [ SDL_GetRenderTextureAddressMode ] ---

    /** {@code bool SDL_GetRenderTextureAddressMode(SDL_Renderer * renderer, SDL_TextureAddressMode * u_mode, SDL_TextureAddressMode * v_mode)} */
    public static @NativeType("bool") boolean SDL_GetRenderTextureAddressMode(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_TextureAddressMode *") IntBuffer u_mode, @Nullable @NativeType("SDL_TextureAddressMode *") IntBuffer v_mode) {
        if (CHECKS) {
            checkSafe(u_mode, 1);
            checkSafe(v_mode, 1);
        }
        return $.GetRenderTextureAddressMode(renderer, memAddressSafe(u_mode), memAddressSafe(v_mode));
    }

    // --- [ SDL_RenderReadPixels ] ---

    /** {@code SDL_Surface * SDL_RenderReadPixels(SDL_Renderer * renderer, SDL_Rect const * rect)} */
    public static @Nullable @NativeType("SDL_Surface *") SDL_Surface SDL_RenderReadPixels(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_Rect const *") SDL_Rect rect) {
        var __result = $.RenderReadPixels(renderer, memAddressSafe(rect));
        return SDL_Surface.createSafe(__result);
    }

    // --- [ SDL_RenderPresent ] ---

    /** {@code bool SDL_RenderPresent(SDL_Renderer * renderer)} */
    public static @NativeType("bool") boolean SDL_RenderPresent(@NativeType("SDL_Renderer *") long renderer) {
        return $.RenderPresent(renderer);
    }

    // --- [ SDL_DestroyTexture ] ---

    /** {@code void SDL_DestroyTexture(SDL_Texture * texture)} */
    public static void SDL_DestroyTexture(@NativeType("SDL_Texture *") SDL_Texture texture) {
        $.DestroyTexture(texture.address());
    }

    // --- [ SDL_DestroyRenderer ] ---

    /** {@code void SDL_DestroyRenderer(SDL_Renderer * renderer)} */
    public static void SDL_DestroyRenderer(@NativeType("SDL_Renderer *") long renderer) {
        $.DestroyRenderer(renderer);
    }

    // --- [ SDL_FlushRenderer ] ---

    /** {@code bool SDL_FlushRenderer(SDL_Renderer * renderer)} */
    public static @NativeType("bool") boolean SDL_FlushRenderer(@NativeType("SDL_Renderer *") long renderer) {
        return $.FlushRenderer(renderer);
    }

    // --- [ SDL_GetRenderMetalLayer ] ---

    /** {@code void * SDL_GetRenderMetalLayer(SDL_Renderer * renderer)} */
    public static @NativeType("void *") long SDL_GetRenderMetalLayer(@NativeType("SDL_Renderer *") long renderer) {
        return $.GetRenderMetalLayer(renderer);
    }

    // --- [ SDL_GetRenderMetalCommandEncoder ] ---

    /** {@code void * SDL_GetRenderMetalCommandEncoder(SDL_Renderer * renderer)} */
    public static @NativeType("void *") long SDL_GetRenderMetalCommandEncoder(@NativeType("SDL_Renderer *") long renderer) {
        return $.GetRenderMetalCommandEncoder(renderer);
    }

    // --- [ SDL_AddVulkanRenderSemaphores ] ---

    /** {@code bool SDL_AddVulkanRenderSemaphores(SDL_Renderer * renderer, Uint32 wait_stage_mask, Sint64 wait_semaphore, Sint64 signal_semaphore)} */
    public static @NativeType("bool") boolean SDL_AddVulkanRenderSemaphores(@NativeType("SDL_Renderer *") long renderer, @NativeType("Uint32") int wait_stage_mask, @NativeType("Sint64") long wait_semaphore, @NativeType("Sint64") long signal_semaphore) {
        return $.AddVulkanRenderSemaphores(renderer, wait_stage_mask, wait_semaphore, signal_semaphore);
    }

    // --- [ SDL_SetRenderVSync ] ---

    /** {@code bool SDL_SetRenderVSync(SDL_Renderer * renderer, int vsync)} */
    public static @NativeType("bool") boolean SDL_SetRenderVSync(@NativeType("SDL_Renderer *") long renderer, int vsync) {
        return $.SetRenderVSync(renderer, vsync);
    }

    // --- [ SDL_GetRenderVSync ] ---

    /** {@code bool SDL_GetRenderVSync(SDL_Renderer * renderer, int * vsync)} */
    public static @NativeType("bool") boolean SDL_GetRenderVSync(@NativeType("SDL_Renderer *") long renderer, @NativeType("int *") IntBuffer vsync) {
        if (CHECKS) {
            check(vsync, 1);
        }
        return $.GetRenderVSync(renderer, memAddress(vsync));
    }

    // --- [ SDL_RenderDebugText ] ---

    /** {@code bool SDL_RenderDebugText(SDL_Renderer * renderer, float x, float y, char const * str)} */
    public static @NativeType("bool") boolean SDL_RenderDebugText(@NativeType("SDL_Renderer *") long renderer, float x, float y, @NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.RenderDebugText(renderer, x, y, memAddress(str));
    }

    /** {@code bool SDL_RenderDebugText(SDL_Renderer * renderer, float x, float y, char const * str)} */
    public static @NativeType("bool") boolean SDL_RenderDebugText(@NativeType("SDL_Renderer *") long renderer, float x, float y, @NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.RenderDebugText(renderer, x, y, strEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_RenderDebugTextFormat ] ---

    /** {@code bool SDL_RenderDebugTextFormat(SDL_Renderer * renderer, float x, float y, char const * fmt, ...)} */
    @UnboundVariadic
    public static @NativeType("bool") boolean SDL_RenderDebugTextFormat(@NativeType("SDL_Renderer *") long renderer, float x, float y, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_SetDefaultTextureScaleMode ] ---

    /** {@code bool SDL_SetDefaultTextureScaleMode(SDL_Renderer * renderer, SDL_ScaleMode scale_mode)} */
    public static @NativeType("bool") boolean SDL_SetDefaultTextureScaleMode(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_ScaleMode") int scale_mode) {
        return $.SetDefaultTextureScaleMode(renderer, scale_mode);
    }

    // --- [ SDL_GetDefaultTextureScaleMode ] ---

    /** {@code bool SDL_GetDefaultTextureScaleMode(SDL_Renderer * renderer, SDL_ScaleMode * scale_mode)} */
    public static @NativeType("bool") boolean SDL_GetDefaultTextureScaleMode(@NativeType("SDL_Renderer *") long renderer, @Nullable @NativeType("SDL_ScaleMode *") IntBuffer scale_mode) {
        if (CHECKS) {
            checkSafe(scale_mode, 1);
        }
        return $.GetDefaultTextureScaleMode(renderer, memAddressSafe(scale_mode));
    }

    // --- [ SDL_CreateGPURenderState ] ---

    /** {@code SDL_GPURenderState * SDL_CreateGPURenderState(SDL_Renderer * renderer, SDL_GPURenderStateCreateInfo const * createinfo)} */
    public static long nSDL_CreateGPURenderState(long renderer, long createinfo) {
        if (CHECKS) {
            SDL_GPURenderStateCreateInfo.validate(createinfo);
        }
        return $.CreateGPURenderState(renderer, createinfo);
    }

    /** {@code SDL_GPURenderState * SDL_CreateGPURenderState(SDL_Renderer * renderer, SDL_GPURenderStateCreateInfo const * createinfo)} */
    public static @NativeType("SDL_GPURenderState *") long SDL_CreateGPURenderState(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_GPURenderStateCreateInfo const *") SDL_GPURenderStateCreateInfo createinfo) {
        return nSDL_CreateGPURenderState(renderer, createinfo.address());
    }

    // --- [ SDL_SetGPURenderStateFragmentUniforms ] ---

    /** {@code bool SDL_SetGPURenderStateFragmentUniforms(SDL_GPURenderState * state, Uint32 slot_index, void const * data, Uint32 length)} */
    public static @NativeType("bool") boolean SDL_SetGPURenderStateFragmentUniforms(@NativeType("SDL_GPURenderState *") long state, @NativeType("Uint32") int slot_index, @NativeType("void const *") ByteBuffer data) {
        return $.SetGPURenderStateFragmentUniforms(state, slot_index, memAddress(data), data.remaining());
    }

    // --- [ SDL_SetGPURenderState ] ---

    /** {@code bool SDL_SetGPURenderState(SDL_Renderer * renderer, SDL_GPURenderState * state)} */
    public static @NativeType("bool") boolean SDL_SetGPURenderState(@NativeType("SDL_Renderer *") long renderer, @NativeType("SDL_GPURenderState *") long state) {
        return $.SetGPURenderState(renderer, state);
    }

    // --- [ SDL_DestroyGPURenderState ] ---

    /** {@code void SDL_DestroyGPURenderState(SDL_GPURenderState * state)} */
    public static void SDL_DestroyGPURenderState(@NativeType("SDL_GPURenderState *") long state) {
        $.DestroyGPURenderState(state);
    }

}