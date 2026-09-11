/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nanovg;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.nanovg.NanoVG.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class NanoVGBGFX {

    public static final Binding $ = ffmGenerate(Binding.class, BGFX.LIBRARY_CONFIG);

    @FFMPrefix("nvg")
    public interface Binding {
        @FFMPointer long Create(@FFMBooleanInt boolean _edgeaa, @FFMUnsigned short _viewId, @FFMNullable @FFMPointer long _allocator);
        void Delete(@FFMPointer long _ctx);
        void SetViewId(@FFMPointer long _ctx, @FFMUnsigned short _viewId);
        short GetViewId(@FFMPointer long _ctx);
        @FFMPointer long luCreateFramebuffer(@FFMPointer long _ctx, int _width, int _height, int imageFlags);
        void luBindFramebuffer(@FFMNullable @FFMPointer long _framebuffer);
        void luDeleteFramebuffer(@FFMPointer long _framebuffer);
        void luSetViewFramebuffer(@FFMUnsigned short _view_id, @FFMPointer long _framebuffer);
        int CreateBgfxTexture(@FFMPointer long _ctx, @FFMUnsigned short _id, int _width, int _height, int flags);
        @FFMNoPrefix
        void org_lwjgl_nanovg_setup(@FFMPointer long realloc, @FFMPointer long free, @FFMPointer long nvgCreateInternal, @FFMPointer long nvgInternalParams, @FFMPointer long nvgDeleteInternal);
    }

    public static final int NVG_IMAGE_NODELETE = 1<<16;

    static {
        var allocator = getAllocator(Configuration.DEBUG_MEMORY_ALLOCATOR_INTERNAL.get(true));
        org_lwjgl_nanovg_setup(
            allocator.getRealloc(),
            allocator.getFree(),
            nvgCreateInternal,
            nvgInternalParams,
            nvgDeleteInternal
        );
    }

    protected NanoVGBGFX() {
        throw new UnsupportedOperationException();
    }

    // --- [ nvgCreate ] ---

    /** {@code NVGcontext * nvgCreate(int32_t _edgeaa, bgfx_view_id_t _viewId, bgfx_allocator_interface_t * _allocator)} */
    public static @NativeType("NVGcontext *") long nvgCreate(@NativeType("int32_t") boolean _edgeaa, @NativeType("bgfx_view_id_t") int _viewId) {
        return $.Create(_edgeaa, (short)_viewId, NULL);
    }

    // --- [ nvgDelete ] ---

    /** {@code void nvgDelete(NVGcontext * _ctx)} */
    public static void nvgDelete(@NativeType("NVGcontext *") long _ctx) {
        $.Delete(_ctx);
    }

    // --- [ nvgSetViewId ] ---

    /** {@code void nvgSetViewId(NVGcontext * _ctx, bgfx_view_id_t _viewId)} */
    public static void nvgSetViewId(@NativeType("NVGcontext *") long _ctx, @NativeType("bgfx_view_id_t") int _viewId) {
        $.SetViewId(_ctx, (short)_viewId);
    }

    // --- [ nvgGetViewId ] ---

    /** {@code uint16_t nvgGetViewId(NVGcontext * _ctx)} */
    public static @NativeType("uint16_t") short nvgGetViewId(@NativeType("NVGcontext *") long _ctx) {
        return $.GetViewId(_ctx);
    }

    // --- [ nvgluCreateFramebuffer ] ---

    /** {@code NVGLUframebuffer * nvgluCreateFramebuffer(NVGcontext * _ctx, int32_t _width, int32_t _height, int32_t imageFlags)} */
    public static @Nullable @NativeType("NVGLUframebuffer *") NVGLUFramebufferBGFX nvgluCreateFramebuffer(@NativeType("NVGcontext *") long _ctx, @NativeType("int32_t") int _width, @NativeType("int32_t") int _height, @NativeType("int32_t") int imageFlags) {
        var __result = $.luCreateFramebuffer(_ctx, _width, _height, imageFlags);
        return NVGLUFramebufferBGFX.createSafe(__result);
    }

    // --- [ nvgluBindFramebuffer ] ---

    /** {@code void nvgluBindFramebuffer(NVGLUframebuffer * _framebuffer)} */
    public static void nvgluBindFramebuffer(@Nullable @NativeType("NVGLUframebuffer *") NVGLUFramebufferBGFX _framebuffer) {
        $.luBindFramebuffer(memAddressSafe(_framebuffer));
    }

    // --- [ nvgluDeleteFramebuffer ] ---

    /** {@code void nvgluDeleteFramebuffer(NVGLUframebuffer * _framebuffer)} */
    public static void nvgluDeleteFramebuffer(@NativeType("NVGLUframebuffer *") NVGLUFramebufferBGFX _framebuffer) {
        $.luDeleteFramebuffer(_framebuffer.address());
    }

    // --- [ nvgluSetViewFramebuffer ] ---

    /** {@code void nvgluSetViewFramebuffer(bgfx_view_id_t _view_id, NVGLUframebuffer * _framebuffer)} */
    public static void nvgluSetViewFramebuffer(@NativeType("bgfx_view_id_t") int _view_id, @NativeType("NVGLUframebuffer *") NVGLUFramebufferBGFX _framebuffer) {
        $.luSetViewFramebuffer((short)_view_id, _framebuffer.address());
    }

    // --- [ nvgCreateBgfxTexture ] ---

    /** {@code int nvgCreateBgfxTexture(NVGcontext * _ctx, bgfx_texture_handle_t _id, int _width, int _height, int flags)} */
    public static int nvgCreateBgfxTexture(@NativeType("NVGcontext *") long _ctx, @NativeType("bgfx_texture_handle_t") short _id, int _width, int _height, int flags) {
        return $.CreateBgfxTexture(_ctx, _id, _width, _height, flags);
    }

    // --- [ org_lwjgl_nanovg_setup ] ---

    /** {@code void org_lwjgl_nanovg_setup(void * realloc, void * free, void * nvgCreateInternal, void * nvgInternalParams, void * nvgDeleteInternal)} */
    private static void org_lwjgl_nanovg_setup(@NativeType("void *") long realloc, @NativeType("void *") long free, @NativeType("void *") long nvgCreateInternal, @NativeType("void *") long nvgInternalParams, @NativeType("void *") long nvgDeleteInternal) {
        $.org_lwjgl_nanovg_setup(realloc, free, nvgCreateInternal, nvgInternalParams, nvgDeleteInternal);
    }

    private static class BGFX {
        private static final SharedLibrary library;
        static final FFMConfig LIBRARY_CONFIG;

        static {
            try {
                var bgfx = Class.forName("org.lwjgl.bgfx.BGFX");
                library = (SharedLibrary)bgfx.getMethod("getLibrary").invoke(null);
                LIBRARY_CONFIG = apiGetFFMConfig(library, NanoVG.LazyInit.BINDER_CONFIG);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        static SharedLibrary getLibrary() {
            return library;
        }
    }

}