/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nanovg;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class NanoVGGLES2 {

    public static final Binding $ = ffmGenerate(Binding.class, NanoVG.LIBRARY_CONFIG);

    @FFMPrefix("nvgl")
    public interface Binding {
        @FFMName("nvglCreateImageFromHandleGLES2")
        int CreateImageFromHandle(@FFMPointer long ctx, @FFMUnsigned int textureId, int w, int h, int flags);
        @FFMName("nvglImageHandleGLES2")
        int ImageHandle(@FFMPointer long ctx, int image);
        @FFMName("nvgCreateGLES2")
        @FFMPointer long nvgCreate(@FFMPointer long functions, int flags);
        @FFMName("nvgDeleteGLES2")
        void nvgDelete(@FFMPointer long ctx);
        @FFMName("nvgluCreateFramebufferGLES2")
        @FFMPointer long uCreateFramebuffer(@FFMPointer long ctx, int w, int h, int imageFlags);
        @FFMName("nvgluBindFramebufferGLES2")
        void uBindFramebuffer(@FFMPointer long ctx, @FFMNullable @FFMPointer long fb);
        @FFMName("nvgluDeleteFramebufferGLES2")
        void uDeleteFramebuffer(@FFMPointer long ctx, @FFMPointer long fb);
    }

    public static final int
        NVG_ANTIALIAS       = 1<<0,
        NVG_STENCIL_STROKES = 1<<1,
        NVG_DEBUG           = 1<<2;

    public static final int NVG_IMAGE_NODELETE = 1<<16;

    protected NanoVGGLES2() {
        throw new UnsupportedOperationException();
    }

    // --- [ nvglCreateImageFromHandle ] ---

    /** {@code int nvglCreateImageFromHandle(NVGcontext * ctx, GLuint textureId, int w, int h, int flags)} */
    public static int nvglCreateImageFromHandle(@NativeType("NVGcontext *") long ctx, @NativeType("GLuint") int textureId, int w, int h, int flags) {
        return $.CreateImageFromHandle(ctx, textureId, w, h, flags);
    }

    // --- [ nvglImageHandle ] ---

    /** {@code GLuint nvglImageHandle(NVGcontext * ctx, int image)} */
    public static @NativeType("GLuint") int nvglImageHandle(@NativeType("NVGcontext *") long ctx, int image) {
        return $.ImageHandle(ctx, image);
    }

    // --- [ nvgCreate ] ---

    /** {@code NVGcontext * nvgCreate(void * functions, int flags)} */
    public static @NativeType("NVGcontext *") long nvgCreate(int flags) {
        var stack = MemoryStack.stackGet();
        var stackPointer = stack.getPointer();
        try {
            return $.nvgCreate(NanoVGGLConfig.configGLES(stack), flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgDelete ] ---

    /** {@code void nvgDelete(NVGcontext * ctx)} */
    public static void nvgDelete(@NativeType("NVGcontext *") long ctx) {
        $.nvgDelete(ctx);
    }

    // --- [ nvgluCreateFramebuffer ] ---

    /** {@code NVGLUframebuffer * nvgluCreateFramebuffer(NVGcontext * ctx, int w, int h, int imageFlags)} */
    public static @Nullable @NativeType("NVGLUframebuffer *") NVGLUFramebuffer nvgluCreateFramebuffer(@NativeType("NVGcontext *") long ctx, int w, int h, int imageFlags) {
        var __result = $.uCreateFramebuffer(ctx, w, h, imageFlags);
        return NVGLUFramebuffer.createSafe(__result);
    }

    // --- [ nvgluBindFramebuffer ] ---

    /** {@code void nvgluBindFramebuffer(NVGcontext * ctx, NVGLUframebuffer * fb)} */
    public static void nvgluBindFramebuffer(@NativeType("NVGcontext *") long ctx, @Nullable @NativeType("NVGLUframebuffer *") NVGLUFramebuffer fb) {
        $.uBindFramebuffer(ctx, memAddressSafe(fb));
    }

    // --- [ nvgluDeleteFramebuffer ] ---

    /** {@code void nvgluDeleteFramebuffer(NVGcontext * ctx, NVGLUframebuffer * fb)} */
    public static void nvgluDeleteFramebuffer(@NativeType("NVGcontext *") long ctx, @NativeType("NVGLUframebuffer *") NVGLUFramebuffer fb) {
        $.uDeleteFramebuffer(ctx, fb.address());
    }

}