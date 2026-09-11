/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nanovg;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class NanoVG {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary NANOVG = Library.loadNative(NanoVG.class, "org.lwjgl.nanovg", Configuration.NANOVG_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_nanovg")), true);

    static { apiSetupAllocator(NANOVG); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(NANOVG, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("nvg")
    public interface Binding {
        void BeginFrame(@FFMPointer long ctx, float windowWidth, float windowHeight, float devicePixelRatio);
        void CancelFrame(@FFMPointer long ctx);
        void EndFrame(@FFMPointer long ctx);
        void GlobalCompositeOperation(@FFMPointer long ctx, int op);
        void GlobalCompositeBlendFunc(@FFMPointer long ctx, int sfactor, int dfactor);
        void GlobalCompositeBlendFuncSeparate(@FFMPointer long ctx, int srcRGB, int dstRGB, int srcAlpha, int dstAlpha);
        @FFMByValue NVGColor.FFM RGB(SegmentAllocator __allocator, @FFMUnsigned byte r, @FFMUnsigned byte g, @FFMUnsigned byte b);
        @FFMByValue NVGColor.FFM RGBf(SegmentAllocator __allocator, float r, float g, float b);
        @FFMByValue NVGColor.FFM RGBA(SegmentAllocator __allocator, @FFMUnsigned byte r, @FFMUnsigned byte g, @FFMUnsigned byte b, @FFMUnsigned byte a);
        @FFMByValue NVGColor.FFM RGBAf(SegmentAllocator __allocator, float r, float g, float b, float a);
        @FFMByValue NVGColor.FFM LerpRGBA(SegmentAllocator __allocator, @FFMByValue NVGColor.FFM c0, @FFMByValue NVGColor.FFM c1, float u);
        @FFMByValue NVGColor.FFM TransRGBA(SegmentAllocator __allocator, @FFMByValue NVGColor.FFM c0, @FFMUnsigned byte a);
        @FFMByValue NVGColor.FFM TransRGBAf(SegmentAllocator __allocator, @FFMByValue NVGColor.FFM c0, float a);
        @FFMByValue NVGColor.FFM HSL(SegmentAllocator __allocator, float h, float s, float l);
        @FFMByValue NVGColor.FFM HSLA(SegmentAllocator __allocator, float h, float s, float l, @FFMUnsigned byte a);
        void Save(@FFMPointer long ctx);
        void Restore(@FFMPointer long ctx);
        void Reset(@FFMPointer long ctx);
        void ShapeAntiAlias(@FFMPointer long ctx, @FFMBooleanInt boolean enabled);
        void StrokeColor(@FFMPointer long ctx, @FFMByValue NVGColor.FFM color);
        void StrokePaint(@FFMPointer long ctx, @FFMByValue NVGPaint.FFM paint);
        void FillColor(@FFMPointer long ctx, @FFMByValue NVGColor.FFM color);
        void FillPaint(@FFMPointer long ctx, @FFMByValue NVGPaint.FFM paint);
        void MiterLimit(@FFMPointer long ctx, float limit);
        void StrokeWidth(@FFMPointer long ctx, float size);
        void LineCap(@FFMPointer long ctx, int cap);
        void LineJoin(@FFMPointer long ctx, int join);
        void GlobalAlpha(@FFMPointer long ctx, float alpha);
        void ResetTransform(@FFMPointer long ctx);
        void Transform(@FFMPointer long ctx, float a, float b, float c, float d, float e, float f);
        void Translate(@FFMPointer long ctx, float x, float y);
        void Rotate(@FFMPointer long ctx, float angle);
        void SkewX(@FFMPointer long ctx, float angle);
        void SkewY(@FFMPointer long ctx, float angle);
        void Scale(@FFMPointer long ctx, float x, float y);
        void CurrentTransform(@FFMPointer long ctx, @FFMPointer long xform);
        void TransformIdentity(@FFMPointer long dst);
        void TransformTranslate(@FFMPointer long dst, float tx, float ty);
        void TransformScale(@FFMPointer long dst, float sx, float sy);
        void TransformRotate(@FFMPointer long dst, float a);
        void TransformSkewX(@FFMPointer long dst, float a);
        void TransformSkewY(@FFMPointer long dst, float a);
        void TransformMultiply(@FFMPointer long dst, @FFMPointer long src);
        void TransformPremultiply(@FFMPointer long dst, @FFMPointer long src);
        @FFMBooleanInt boolean TransformInverse(@FFMPointer long dst, @FFMPointer long src);
        void TransformPoint(@FFMPointer long dstx, @FFMPointer long dsty, @FFMPointer long xform, float srcx, float srcy);
        float DegToRad(float deg);
        float RadToDeg(float rad);
        int CreateImage(@FFMPointer long ctx, @FFMPointer long filename, int imageFlags);
        int CreateImageMem(@FFMPointer long ctx, int imageFlags, @FFMPointer long data, int ndata);
        int CreateImageRGBA(@FFMPointer long ctx, int w, int h, int imageFlags, @FFMPointer long data);
        void UpdateImage(@FFMPointer long ctx, int image, @FFMPointer long data);
        void ImageSize(@FFMPointer long ctx, int image, @FFMPointer long w, @FFMPointer long h);
        void DeleteImage(@FFMPointer long ctx, int image);
        @FFMByValue NVGPaint.FFM LinearGradient(SegmentAllocator __allocator, @FFMPointer long ctx, float sx, float sy, float ex, float ey, @FFMByValue NVGColor.FFM icol, @FFMByValue NVGColor.FFM ocol);
        @FFMByValue NVGPaint.FFM BoxGradient(SegmentAllocator __allocator, @FFMPointer long ctx, float x, float y, float w, float h, float r, float f, @FFMByValue NVGColor.FFM icol, @FFMByValue NVGColor.FFM ocol);
        @FFMByValue NVGPaint.FFM RadialGradient(SegmentAllocator __allocator, @FFMPointer long ctx, float cx, float cy, float inr, float outr, @FFMByValue NVGColor.FFM icol, @FFMByValue NVGColor.FFM ocol);
        @FFMByValue NVGPaint.FFM ImagePattern(SegmentAllocator __allocator, @FFMPointer long ctx, float ox, float oy, float ex, float ey, float angle, int image, float alpha);
        void Scissor(@FFMPointer long ctx, float x, float y, float w, float h);
        void IntersectScissor(@FFMPointer long ctx, float x, float y, float w, float h);
        void ResetScissor(@FFMPointer long ctx);
        void BeginPath(@FFMPointer long ctx);
        void MoveTo(@FFMPointer long ctx, float x, float y);
        void LineTo(@FFMPointer long ctx, float x, float y);
        void BezierTo(@FFMPointer long ctx, float c1x, float c1y, float c2x, float c2y, float x, float y);
        void QuadTo(@FFMPointer long ctx, float cx, float cy, float x, float y);
        void ArcTo(@FFMPointer long ctx, float x1, float y1, float x2, float y2, float radius);
        void ClosePath(@FFMPointer long ctx);
        void PathWinding(@FFMPointer long ctx, int dir);
        void Arc(@FFMPointer long ctx, float cx, float cy, float r, float a0, float a1, int dir);
        void Rect(@FFMPointer long ctx, float x, float y, float w, float h);
        void RoundedRect(@FFMPointer long ctx, float x, float y, float w, float h, float r);
        void RoundedRectVarying(@FFMPointer long ctx, float x, float y, float w, float h, float radTopLeft, float radTopRight, float radBottomRight, float radBottomLeft);
        void Ellipse(@FFMPointer long ctx, float cx, float cy, float rx, float ry);
        void Circle(@FFMPointer long ctx, float cx, float cy, float r);
        void Fill(@FFMPointer long ctx);
        void Stroke(@FFMPointer long ctx);
        int CreateFont(@FFMPointer long ctx, @FFMPointer long name, @FFMPointer long filename);
        int CreateFontAtIndex(@FFMPointer long ctx, @FFMPointer long name, @FFMPointer long filename, int fontIndex);
        int CreateFontMem(@FFMPointer long ctx, @FFMPointer long name, @FFMPointer long data, int ndata, @FFMBooleanInt boolean freeData);
        int CreateFontMemAtIndex(@FFMPointer long ctx, @FFMPointer long name, @FFMPointer long data, int ndata, @FFMBooleanInt boolean freeData, int fontIndex);
        int FindFont(@FFMPointer long ctx, @FFMPointer long name);
        int AddFallbackFontId(@FFMPointer long ctx, int baseFont, int fallbackFont);
        int AddFallbackFont(@FFMPointer long ctx, @FFMPointer long baseFont, @FFMPointer long fallbackFont);
        void ResetFallbackFontsId(@FFMPointer long ctx, int baseFont);
        void ResetFallbackFonts(@FFMPointer long ctx, @FFMPointer long baseFont);
        void FontSize(@FFMPointer long ctx, float size);
        void FontBlur(@FFMPointer long ctx, float blur);
        void TextLetterSpacing(@FFMPointer long ctx, float spacing);
        void TextLineHeight(@FFMPointer long ctx, float lineHeight);
        void TextAlign(@FFMPointer long ctx, int align);
        void FontFaceId(@FFMPointer long ctx, int font);
        void FontFace(@FFMPointer long ctx, @FFMPointer long font);
        float Text(@FFMPointer long ctx, float x, float y, @FFMPointer long string, @FFMNullable @FFMPointer long end);
        void TextBox(@FFMPointer long ctx, float x, float y, float breakRowWidth, @FFMPointer long string, @FFMNullable @FFMPointer long end);
        float TextBounds(@FFMPointer long ctx, float x, float y, @FFMPointer long string, @FFMNullable @FFMPointer long end, @FFMNullable @FFMPointer long bounds);
        void TextBoxBounds(@FFMPointer long ctx, float x, float y, float breakRowWidth, @FFMPointer long string, @FFMNullable @FFMPointer long end, @FFMNullable @FFMPointer long bounds);
        int TextGlyphPositions(@FFMPointer long ctx, float x, float y, @FFMPointer long string, @FFMNullable @FFMPointer long end, @FFMPointer long positions, int maxPositions);
        void TextMetrics(@FFMPointer long ctx, @FFMNullable @FFMPointer long ascender, @FFMNullable @FFMPointer long descender, @FFMNullable @FFMPointer long lineh);
        int TextBreakLines(@FFMPointer long ctx, @FFMPointer long string, @FFMNullable @FFMPointer long end, float breakRowWidth, @FFMPointer long rows, int maxRows);
    }

    /** Returns the nanovg {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return NANOVG;
    }

    public static final float NVG_PI = 3.1415927f;

    public static final int
        NVG_CCW = 0x1,
        NVG_CW  = 0x2;

    public static final int
        NVG_SOLID = 0x1,
        NVG_HOLE  = 0x2;

    public static final int
        NVG_BUTT   = 0,
        NVG_ROUND  = 1,
        NVG_SQUARE = 2,
        NVG_BEVEL  = 3,
        NVG_MITER  = 4;

    public static final int
        NVG_ALIGN_LEFT     = 1<<0,
        NVG_ALIGN_CENTER   = 1<<1,
        NVG_ALIGN_RIGHT    = 1<<2,
        NVG_ALIGN_TOP      = 1<<3,
        NVG_ALIGN_MIDDLE   = 1<<4,
        NVG_ALIGN_BOTTOM   = 1<<5,
        NVG_ALIGN_BASELINE = 1<<6;

    public static final int
        NVG_ZERO                = 1<<0,
        NVG_ONE                 = 1<<1,
        NVG_SRC_COLOR           = 1<<2,
        NVG_ONE_MINUS_SRC_COLOR = 1<<3,
        NVG_DST_COLOR           = 1<<4,
        NVG_ONE_MINUS_DST_COLOR = 1<<5,
        NVG_SRC_ALPHA           = 1<<6,
        NVG_ONE_MINUS_SRC_ALPHA = 1<<7,
        NVG_DST_ALPHA           = 1<<8,
        NVG_ONE_MINUS_DST_ALPHA = 1<<9,
        NVG_SRC_ALPHA_SATURATE  = 1<<10;

    public static final int
        NVG_SOURCE_OVER      = 0,
        NVG_SOURCE_IN        = 1,
        NVG_SOURCE_OUT       = 2,
        NVG_ATOP             = 3,
        NVG_DESTINATION_OVER = 4,
        NVG_DESTINATION_IN   = 5,
        NVG_DESTINATION_OUT  = 6,
        NVG_DESTINATION_ATOP = 7,
        NVG_LIGHTER          = 8,
        NVG_COPY             = 9,
        NVG_XOR              = 10;

    public static final int
        NVG_IMAGE_GENERATE_MIPMAPS = 1<<0,
        NVG_IMAGE_REPEATX          = 1<<1,
        NVG_IMAGE_REPEATY          = 1<<2,
        NVG_IMAGE_FLIPY            = 1<<3,
        NVG_IMAGE_PREMULTIPLIED    = 1<<4,
        NVG_IMAGE_NEAREST          = 1<<5;

    protected NanoVG() {
        throw new UnsupportedOperationException();
    }

    // --- [ nvgBeginFrame ] ---

    /** {@code void nvgBeginFrame(NVGcontext * ctx, float windowWidth, float windowHeight, float devicePixelRatio)} */
    public static void nvgBeginFrame(@NativeType("NVGcontext *") long ctx, float windowWidth, float windowHeight, float devicePixelRatio) {
        $.BeginFrame(ctx, windowWidth, windowHeight, devicePixelRatio);
    }

    // --- [ nvgCancelFrame ] ---

    /** {@code void nvgCancelFrame(NVGcontext * ctx)} */
    public static void nvgCancelFrame(@NativeType("NVGcontext *") long ctx) {
        $.CancelFrame(ctx);
    }

    // --- [ nvgEndFrame ] ---

    /** {@code void nvgEndFrame(NVGcontext * ctx)} */
    public static void nvgEndFrame(@NativeType("NVGcontext *") long ctx) {
        $.EndFrame(ctx);
    }

    // --- [ nvgGlobalCompositeOperation ] ---

    /** {@code void nvgGlobalCompositeOperation(NVGcontext * ctx, int op)} */
    public static void nvgGlobalCompositeOperation(@NativeType("NVGcontext *") long ctx, int op) {
        $.GlobalCompositeOperation(ctx, op);
    }

    // --- [ nvgGlobalCompositeBlendFunc ] ---

    /** {@code void nvgGlobalCompositeBlendFunc(NVGcontext * ctx, int sfactor, int dfactor)} */
    public static void nvgGlobalCompositeBlendFunc(@NativeType("NVGcontext *") long ctx, int sfactor, int dfactor) {
        $.GlobalCompositeBlendFunc(ctx, sfactor, dfactor);
    }

    // --- [ nvgGlobalCompositeBlendFuncSeparate ] ---

    /** {@code void nvgGlobalCompositeBlendFuncSeparate(NVGcontext * ctx, int srcRGB, int dstRGB, int srcAlpha, int dstAlpha)} */
    public static void nvgGlobalCompositeBlendFuncSeparate(@NativeType("NVGcontext *") long ctx, int srcRGB, int dstRGB, int srcAlpha, int dstAlpha) {
        $.GlobalCompositeBlendFuncSeparate(ctx, srcRGB, dstRGB, srcAlpha, dstAlpha);
    }

    // --- [ nvgRGB ] ---

    /** {@code NVGcolor nvgRGB(unsigned char r, unsigned char g, unsigned char b)} */
    public static void nnvgRGB(byte r, byte g, byte b, long __result) {
        $.RGB((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), r, g, b);
    }

    /** {@code NVGcolor nvgRGB(unsigned char r, unsigned char g, unsigned char b)} */
    public static @NativeType("NVGcolor") NVGColor nvgRGB(@NativeType("unsigned char") byte r, @NativeType("unsigned char") byte g, @NativeType("unsigned char") byte b, @NativeType("NVGcolor") NVGColor __result) {
        nnvgRGB(r, g, b, __result.address());
        return __result;
    }

    // --- [ nvgRGBf ] ---

    /** {@code NVGcolor nvgRGBf(float r, float g, float b)} */
    public static void nnvgRGBf(float r, float g, float b, long __result) {
        $.RGBf((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), r, g, b);
    }

    /** {@code NVGcolor nvgRGBf(float r, float g, float b)} */
    public static @NativeType("NVGcolor") NVGColor nvgRGBf(float r, float g, float b, @NativeType("NVGcolor") NVGColor __result) {
        nnvgRGBf(r, g, b, __result.address());
        return __result;
    }

    // --- [ nvgRGBA ] ---

    /** {@code NVGcolor nvgRGBA(unsigned char r, unsigned char g, unsigned char b, unsigned char a)} */
    public static void nnvgRGBA(byte r, byte g, byte b, byte a, long __result) {
        $.RGBA((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), r, g, b, a);
    }

    /** {@code NVGcolor nvgRGBA(unsigned char r, unsigned char g, unsigned char b, unsigned char a)} */
    public static @NativeType("NVGcolor") NVGColor nvgRGBA(@NativeType("unsigned char") byte r, @NativeType("unsigned char") byte g, @NativeType("unsigned char") byte b, @NativeType("unsigned char") byte a, @NativeType("NVGcolor") NVGColor __result) {
        nnvgRGBA(r, g, b, a, __result.address());
        return __result;
    }

    // --- [ nvgRGBAf ] ---

    /** {@code NVGcolor nvgRGBAf(float r, float g, float b, float a)} */
    public static void nnvgRGBAf(float r, float g, float b, float a, long __result) {
        $.RGBAf((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), r, g, b, a);
    }

    /** {@code NVGcolor nvgRGBAf(float r, float g, float b, float a)} */
    public static @NativeType("NVGcolor") NVGColor nvgRGBAf(float r, float g, float b, float a, @NativeType("NVGcolor") NVGColor __result) {
        nnvgRGBAf(r, g, b, a, __result.address());
        return __result;
    }

    // --- [ nvgLerpRGBA ] ---

    /** {@code NVGcolor nvgLerpRGBA(NVGcolor c0, NVGcolor c1, float u)} */
    public static void nnvgLerpRGBA(long c0, long c1, float u, long __result) {
        $.LerpRGBA((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NVGColor.$.ofAddress(c0), NVGColor.$.ofAddress(c1), u);
    }

    /** {@code NVGcolor nvgLerpRGBA(NVGcolor c0, NVGcolor c1, float u)} */
    public static @NativeType("NVGcolor") NVGColor nvgLerpRGBA(@NativeType("NVGcolor") NVGColor c0, @NativeType("NVGcolor") NVGColor c1, float u, @NativeType("NVGcolor") NVGColor __result) {
        nnvgLerpRGBA(c0.address(), c1.address(), u, __result.address());
        return __result;
    }

    // --- [ nvgTransRGBA ] ---

    /** {@code NVGcolor nvgTransRGBA(NVGcolor c0, unsigned char a)} */
    public static void nnvgTransRGBA(long c0, byte a, long __result) {
        $.TransRGBA((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NVGColor.$.ofAddress(c0), a);
    }

    /** {@code NVGcolor nvgTransRGBA(NVGcolor c0, unsigned char a)} */
    public static @NativeType("NVGcolor") NVGColor nvgTransRGBA(@NativeType("NVGcolor") NVGColor c0, @NativeType("unsigned char") byte a, @NativeType("NVGcolor") NVGColor __result) {
        nnvgTransRGBA(c0.address(), a, __result.address());
        return __result;
    }

    // --- [ nvgTransRGBAf ] ---

    /** {@code NVGcolor nvgTransRGBAf(NVGcolor c0, float a)} */
    public static void nnvgTransRGBAf(long c0, float a, long __result) {
        $.TransRGBAf((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), NVGColor.$.ofAddress(c0), a);
    }

    /** {@code NVGcolor nvgTransRGBAf(NVGcolor c0, float a)} */
    public static @NativeType("NVGcolor") NVGColor nvgTransRGBAf(@NativeType("NVGcolor") NVGColor c0, float a, @NativeType("NVGcolor") NVGColor __result) {
        nnvgTransRGBAf(c0.address(), a, __result.address());
        return __result;
    }

    // --- [ nvgHSL ] ---

    /** {@code NVGcolor nvgHSL(float h, float s, float l)} */
    public static void nnvgHSL(float h, float s, float l, long __result) {
        $.HSL((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), h, s, l);
    }

    /** {@code NVGcolor nvgHSL(float h, float s, float l)} */
    public static @NativeType("NVGcolor") NVGColor nvgHSL(float h, float s, float l, @NativeType("NVGcolor") NVGColor __result) {
        nnvgHSL(h, s, l, __result.address());
        return __result;
    }

    // --- [ nvgHSLA ] ---

    /** {@code NVGcolor nvgHSLA(float h, float s, float l, unsigned char a)} */
    public static void nnvgHSLA(float h, float s, float l, byte a, long __result) {
        $.HSLA((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), h, s, l, a);
    }

    /** {@code NVGcolor nvgHSLA(float h, float s, float l, unsigned char a)} */
    public static @NativeType("NVGcolor") NVGColor nvgHSLA(float h, float s, float l, @NativeType("unsigned char") byte a, @NativeType("NVGcolor") NVGColor __result) {
        nnvgHSLA(h, s, l, a, __result.address());
        return __result;
    }

    // --- [ nvgSave ] ---

    /** {@code void nvgSave(NVGcontext * ctx)} */
    public static void nvgSave(@NativeType("NVGcontext *") long ctx) {
        $.Save(ctx);
    }

    // --- [ nvgRestore ] ---

    /** {@code void nvgRestore(NVGcontext * ctx)} */
    public static void nvgRestore(@NativeType("NVGcontext *") long ctx) {
        $.Restore(ctx);
    }

    // --- [ nvgReset ] ---

    /** {@code void nvgReset(NVGcontext * ctx)} */
    public static void nvgReset(@NativeType("NVGcontext *") long ctx) {
        $.Reset(ctx);
    }

    // --- [ nvgShapeAntiAlias ] ---

    /** {@code void nvgShapeAntiAlias(NVGcontext * ctx, int enabled)} */
    public static void nvgShapeAntiAlias(@NativeType("NVGcontext *") long ctx, @NativeType("int") boolean enabled) {
        $.ShapeAntiAlias(ctx, enabled);
    }

    // --- [ nvgStrokeColor ] ---

    /** {@code void nvgStrokeColor(NVGcontext * ctx, NVGcolor color)} */
    public static void nnvgStrokeColor(long ctx, long color) {
        $.StrokeColor(ctx, NVGColor.$.ofAddress(color));
    }

    /** {@code void nvgStrokeColor(NVGcontext * ctx, NVGcolor color)} */
    public static void nvgStrokeColor(@NativeType("NVGcontext *") long ctx, @NativeType("NVGcolor") NVGColor color) {
        nnvgStrokeColor(ctx, color.address());
    }

    // --- [ nvgStrokePaint ] ---

    /** {@code void nvgStrokePaint(NVGcontext * ctx, NVGpaint paint)} */
    public static void nnvgStrokePaint(long ctx, long paint) {
        $.StrokePaint(ctx, NVGPaint.$.ofAddress(paint));
    }

    /** {@code void nvgStrokePaint(NVGcontext * ctx, NVGpaint paint)} */
    public static void nvgStrokePaint(@NativeType("NVGcontext *") long ctx, @NativeType("NVGpaint") NVGPaint paint) {
        nnvgStrokePaint(ctx, paint.address());
    }

    // --- [ nvgFillColor ] ---

    /** {@code void nvgFillColor(NVGcontext * ctx, NVGcolor color)} */
    public static void nnvgFillColor(long ctx, long color) {
        $.FillColor(ctx, NVGColor.$.ofAddress(color));
    }

    /** {@code void nvgFillColor(NVGcontext * ctx, NVGcolor color)} */
    public static void nvgFillColor(@NativeType("NVGcontext *") long ctx, @NativeType("NVGcolor") NVGColor color) {
        nnvgFillColor(ctx, color.address());
    }

    // --- [ nvgFillPaint ] ---

    /** {@code void nvgFillPaint(NVGcontext * ctx, NVGpaint paint)} */
    public static void nnvgFillPaint(long ctx, long paint) {
        $.FillPaint(ctx, NVGPaint.$.ofAddress(paint));
    }

    /** {@code void nvgFillPaint(NVGcontext * ctx, NVGpaint paint)} */
    public static void nvgFillPaint(@NativeType("NVGcontext *") long ctx, @NativeType("NVGpaint") NVGPaint paint) {
        nnvgFillPaint(ctx, paint.address());
    }

    // --- [ nvgMiterLimit ] ---

    /** {@code void nvgMiterLimit(NVGcontext * ctx, float limit)} */
    public static void nvgMiterLimit(@NativeType("NVGcontext *") long ctx, float limit) {
        $.MiterLimit(ctx, limit);
    }

    // --- [ nvgStrokeWidth ] ---

    /** {@code void nvgStrokeWidth(NVGcontext * ctx, float size)} */
    public static void nvgStrokeWidth(@NativeType("NVGcontext *") long ctx, float size) {
        $.StrokeWidth(ctx, size);
    }

    // --- [ nvgLineCap ] ---

    /** {@code void nvgLineCap(NVGcontext * ctx, int cap)} */
    public static void nvgLineCap(@NativeType("NVGcontext *") long ctx, int cap) {
        $.LineCap(ctx, cap);
    }

    // --- [ nvgLineJoin ] ---

    /** {@code void nvgLineJoin(NVGcontext * ctx, int join)} */
    public static void nvgLineJoin(@NativeType("NVGcontext *") long ctx, int join) {
        $.LineJoin(ctx, join);
    }

    // --- [ nvgGlobalAlpha ] ---

    /** {@code void nvgGlobalAlpha(NVGcontext * ctx, float alpha)} */
    public static void nvgGlobalAlpha(@NativeType("NVGcontext *") long ctx, float alpha) {
        $.GlobalAlpha(ctx, alpha);
    }

    // --- [ nvgResetTransform ] ---

    /** {@code void nvgResetTransform(NVGcontext * ctx)} */
    public static void nvgResetTransform(@NativeType("NVGcontext *") long ctx) {
        $.ResetTransform(ctx);
    }

    // --- [ nvgTransform ] ---

    /** {@code void nvgTransform(NVGcontext * ctx, float a, float b, float c, float d, float e, float f)} */
    public static void nvgTransform(@NativeType("NVGcontext *") long ctx, float a, float b, float c, float d, float e, float f) {
        $.Transform(ctx, a, b, c, d, e, f);
    }

    // --- [ nvgTranslate ] ---

    /** {@code void nvgTranslate(NVGcontext * ctx, float x, float y)} */
    public static void nvgTranslate(@NativeType("NVGcontext *") long ctx, float x, float y) {
        $.Translate(ctx, x, y);
    }

    // --- [ nvgRotate ] ---

    /** {@code void nvgRotate(NVGcontext * ctx, float angle)} */
    public static void nvgRotate(@NativeType("NVGcontext *") long ctx, float angle) {
        $.Rotate(ctx, angle);
    }

    // --- [ nvgSkewX ] ---

    /** {@code void nvgSkewX(NVGcontext * ctx, float angle)} */
    public static void nvgSkewX(@NativeType("NVGcontext *") long ctx, float angle) {
        $.SkewX(ctx, angle);
    }

    // --- [ nvgSkewY ] ---

    /** {@code void nvgSkewY(NVGcontext * ctx, float angle)} */
    public static void nvgSkewY(@NativeType("NVGcontext *") long ctx, float angle) {
        $.SkewY(ctx, angle);
    }

    // --- [ nvgScale ] ---

    /** {@code void nvgScale(NVGcontext * ctx, float x, float y)} */
    public static void nvgScale(@NativeType("NVGcontext *") long ctx, float x, float y) {
        $.Scale(ctx, x, y);
    }

    // --- [ nvgCurrentTransform ] ---

    /** {@code void nvgCurrentTransform(NVGcontext * ctx, float * xform)} */
    public static void nvgCurrentTransform(@NativeType("NVGcontext *") long ctx, @NativeType("float *") FloatBuffer xform) {
        if (CHECKS) {
            check(xform, 6);
        }
        $.CurrentTransform(ctx, memAddress(xform));
    }

    // --- [ nvgTransformIdentity ] ---

    /** {@code void nvgTransformIdentity(float * dst)} */
    public static void nvgTransformIdentity(@NativeType("float *") FloatBuffer dst) {
        if (CHECKS) {
            check(dst, 6);
        }
        $.TransformIdentity(memAddress(dst));
    }

    // --- [ nvgTransformTranslate ] ---

    /** {@code void nvgTransformTranslate(float * dst, float tx, float ty)} */
    public static void nvgTransformTranslate(@NativeType("float *") FloatBuffer dst, float tx, float ty) {
        if (CHECKS) {
            check(dst, 6);
        }
        $.TransformTranslate(memAddress(dst), tx, ty);
    }

    // --- [ nvgTransformScale ] ---

    /** {@code void nvgTransformScale(float * dst, float sx, float sy)} */
    public static void nvgTransformScale(@NativeType("float *") FloatBuffer dst, float sx, float sy) {
        if (CHECKS) {
            check(dst, 6);
        }
        $.TransformScale(memAddress(dst), sx, sy);
    }

    // --- [ nvgTransformRotate ] ---

    /** {@code void nvgTransformRotate(float * dst, float a)} */
    public static void nvgTransformRotate(@NativeType("float *") FloatBuffer dst, float a) {
        if (CHECKS) {
            check(dst, 6);
        }
        $.TransformRotate(memAddress(dst), a);
    }

    // --- [ nvgTransformSkewX ] ---

    /** {@code void nvgTransformSkewX(float * dst, float a)} */
    public static void nvgTransformSkewX(@NativeType("float *") FloatBuffer dst, float a) {
        if (CHECKS) {
            check(dst, 6);
        }
        $.TransformSkewX(memAddress(dst), a);
    }

    // --- [ nvgTransformSkewY ] ---

    /** {@code void nvgTransformSkewY(float * dst, float a)} */
    public static void nvgTransformSkewY(@NativeType("float *") FloatBuffer dst, float a) {
        if (CHECKS) {
            check(dst, 6);
        }
        $.TransformSkewY(memAddress(dst), a);
    }

    // --- [ nvgTransformMultiply ] ---

    /** {@code void nvgTransformMultiply(float * dst, float const * src)} */
    public static void nvgTransformMultiply(@NativeType("float *") FloatBuffer dst, @NativeType("float const *") FloatBuffer src) {
        if (CHECKS) {
            check(dst, 6);
            check(src, 6);
        }
        $.TransformMultiply(memAddress(dst), memAddress(src));
    }

    // --- [ nvgTransformPremultiply ] ---

    /** {@code void nvgTransformPremultiply(float * dst, float const * src)} */
    public static void nvgTransformPremultiply(@NativeType("float *") FloatBuffer dst, @NativeType("float const *") FloatBuffer src) {
        if (CHECKS) {
            check(dst, 6);
            check(src, 6);
        }
        $.TransformPremultiply(memAddress(dst), memAddress(src));
    }

    // --- [ nvgTransformInverse ] ---

    /** {@code int nvgTransformInverse(float * dst, float const * src)} */
    public static @NativeType("int") boolean nvgTransformInverse(@NativeType("float *") FloatBuffer dst, @NativeType("float const *") FloatBuffer src) {
        if (CHECKS) {
            check(dst, 6);
            check(src, 6);
        }
        return $.TransformInverse(memAddress(dst), memAddress(src));
    }

    // --- [ nvgTransformPoint ] ---

    /** {@code void nvgTransformPoint(float * dstx, float * dsty, float const * xform, float srcx, float srcy)} */
    public static void nvgTransformPoint(@NativeType("float *") FloatBuffer dstx, @NativeType("float *") FloatBuffer dsty, @NativeType("float const *") FloatBuffer xform, float srcx, float srcy) {
        if (CHECKS) {
            check(dstx, 1);
            check(dsty, 1);
            check(xform, 6);
        }
        $.TransformPoint(memAddress(dstx), memAddress(dsty), memAddress(xform), srcx, srcy);
    }

    // --- [ nvgDegToRad ] ---

    /** {@code float nvgDegToRad(float deg)} */
    public static float nvgDegToRad(float deg) {
        return $.DegToRad(deg);
    }

    // --- [ nvgRadToDeg ] ---

    /** {@code float nvgRadToDeg(float rad)} */
    public static float nvgRadToDeg(float rad) {
        return $.RadToDeg(rad);
    }

    // --- [ nvgCreateImage ] ---

    /** {@code int nvgCreateImage(NVGcontext * ctx, char const * filename, int imageFlags)} */
    public static int nvgCreateImage(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer filename, int imageFlags) {
        if (CHECKS) {
            checkNT1(filename);
        }
        return $.CreateImage(ctx, memAddress(filename), imageFlags);
    }

    /** {@code int nvgCreateImage(NVGcontext * ctx, char const * filename, int imageFlags)} */
    public static int nvgCreateImage(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence filename, int imageFlags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.CreateImage(ctx, filenameEncoded, imageFlags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgCreateImageMem ] ---

    /** {@code int nvgCreateImageMem(NVGcontext * ctx, int imageFlags, unsigned char * data, int ndata)} */
    public static int nvgCreateImageMem(@NativeType("NVGcontext *") long ctx, int imageFlags, @NativeType("unsigned char *") ByteBuffer data) {
        return $.CreateImageMem(ctx, imageFlags, memAddress(data), data.remaining());
    }

    // --- [ nvgCreateImageRGBA ] ---

    /** {@code int nvgCreateImageRGBA(NVGcontext * ctx, int w, int h, int imageFlags, unsigned char const * data)} */
    public static int nvgCreateImageRGBA(@NativeType("NVGcontext *") long ctx, int w, int h, int imageFlags, @NativeType("unsigned char const *") ByteBuffer data) {
        if (CHECKS) {
            check(data, w * h * 4);
        }
        return $.CreateImageRGBA(ctx, w, h, imageFlags, memAddress(data));
    }

    // --- [ nvgUpdateImage ] ---

    /** {@code void nvgUpdateImage(NVGcontext * ctx, int image, unsigned char const * data)} */
    public static void nvgUpdateImage(@NativeType("NVGcontext *") long ctx, int image, @NativeType("unsigned char const *") ByteBuffer data) {
        $.UpdateImage(ctx, image, memAddress(data));
    }

    // --- [ nvgImageSize ] ---

    /** {@code void nvgImageSize(NVGcontext * ctx, int image, int * w, int * h)} */
    public static void nvgImageSize(@NativeType("NVGcontext *") long ctx, int image, @NativeType("int *") IntBuffer w, @NativeType("int *") IntBuffer h) {
        if (CHECKS) {
            check(w, 1);
            check(h, 1);
        }
        $.ImageSize(ctx, image, memAddress(w), memAddress(h));
    }

    // --- [ nvgDeleteImage ] ---

    /** {@code void nvgDeleteImage(NVGcontext * ctx, int image)} */
    public static void nvgDeleteImage(@NativeType("NVGcontext *") long ctx, int image) {
        $.DeleteImage(ctx, image);
    }

    // --- [ nvgLinearGradient ] ---

    /** {@code NVGpaint nvgLinearGradient(NVGcontext * ctx, float sx, float sy, float ex, float ey, NVGcolor icol, NVGcolor ocol)} */
    public static void nnvgLinearGradient(long ctx, float sx, float sy, float ex, float ey, long icol, long ocol, long __result) {
        $.LinearGradient((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx, sx, sy, ex, ey, NVGColor.$.ofAddress(icol), NVGColor.$.ofAddress(ocol));
    }

    /** {@code NVGpaint nvgLinearGradient(NVGcontext * ctx, float sx, float sy, float ex, float ey, NVGcolor icol, NVGcolor ocol)} */
    public static @NativeType("NVGpaint") NVGPaint nvgLinearGradient(@NativeType("NVGcontext *") long ctx, float sx, float sy, float ex, float ey, @NativeType("NVGcolor") NVGColor icol, @NativeType("NVGcolor") NVGColor ocol, @NativeType("NVGpaint") NVGPaint __result) {
        nnvgLinearGradient(ctx, sx, sy, ex, ey, icol.address(), ocol.address(), __result.address());
        return __result;
    }

    // --- [ nvgBoxGradient ] ---

    /** {@code NVGpaint nvgBoxGradient(NVGcontext * ctx, float x, float y, float w, float h, float r, float f, NVGcolor icol, NVGcolor ocol)} */
    public static void nnvgBoxGradient(long ctx, float x, float y, float w, float h, float r, float f, long icol, long ocol, long __result) {
        $.BoxGradient((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx, x, y, w, h, r, f, NVGColor.$.ofAddress(icol), NVGColor.$.ofAddress(ocol));
    }

    /** {@code NVGpaint nvgBoxGradient(NVGcontext * ctx, float x, float y, float w, float h, float r, float f, NVGcolor icol, NVGcolor ocol)} */
    public static @NativeType("NVGpaint") NVGPaint nvgBoxGradient(@NativeType("NVGcontext *") long ctx, float x, float y, float w, float h, float r, float f, @NativeType("NVGcolor") NVGColor icol, @NativeType("NVGcolor") NVGColor ocol, @NativeType("NVGpaint") NVGPaint __result) {
        nnvgBoxGradient(ctx, x, y, w, h, r, f, icol.address(), ocol.address(), __result.address());
        return __result;
    }

    // --- [ nvgRadialGradient ] ---

    /** {@code NVGpaint nvgRadialGradient(NVGcontext * ctx, float cx, float cy, float inr, float outr, NVGcolor icol, NVGcolor ocol)} */
    public static void nnvgRadialGradient(long ctx, float cx, float cy, float inr, float outr, long icol, long ocol, long __result) {
        $.RadialGradient((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx, cx, cy, inr, outr, NVGColor.$.ofAddress(icol), NVGColor.$.ofAddress(ocol));
    }

    /** {@code NVGpaint nvgRadialGradient(NVGcontext * ctx, float cx, float cy, float inr, float outr, NVGcolor icol, NVGcolor ocol)} */
    public static @NativeType("NVGpaint") NVGPaint nvgRadialGradient(@NativeType("NVGcontext *") long ctx, float cx, float cy, float inr, float outr, @NativeType("NVGcolor") NVGColor icol, @NativeType("NVGcolor") NVGColor ocol, @NativeType("NVGpaint") NVGPaint __result) {
        nnvgRadialGradient(ctx, cx, cy, inr, outr, icol.address(), ocol.address(), __result.address());
        return __result;
    }

    // --- [ nvgImagePattern ] ---

    /** {@code NVGpaint nvgImagePattern(NVGcontext * ctx, float ox, float oy, float ex, float ey, float angle, int image, float alpha)} */
    public static void nnvgImagePattern(long ctx, float ox, float oy, float ex, float ey, float angle, int image, float alpha, long __result) {
        $.ImagePattern((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), ctx, ox, oy, ex, ey, angle, image, alpha);
    }

    /** {@code NVGpaint nvgImagePattern(NVGcontext * ctx, float ox, float oy, float ex, float ey, float angle, int image, float alpha)} */
    public static @NativeType("NVGpaint") NVGPaint nvgImagePattern(@NativeType("NVGcontext *") long ctx, float ox, float oy, float ex, float ey, float angle, int image, float alpha, @NativeType("NVGpaint") NVGPaint __result) {
        nnvgImagePattern(ctx, ox, oy, ex, ey, angle, image, alpha, __result.address());
        return __result;
    }

    // --- [ nvgScissor ] ---

    /** {@code void nvgScissor(NVGcontext * ctx, float x, float y, float w, float h)} */
    public static void nvgScissor(@NativeType("NVGcontext *") long ctx, float x, float y, float w, float h) {
        $.Scissor(ctx, x, y, w, h);
    }

    // --- [ nvgIntersectScissor ] ---

    /** {@code void nvgIntersectScissor(NVGcontext * ctx, float x, float y, float w, float h)} */
    public static void nvgIntersectScissor(@NativeType("NVGcontext *") long ctx, float x, float y, float w, float h) {
        $.IntersectScissor(ctx, x, y, w, h);
    }

    // --- [ nvgResetScissor ] ---

    /** {@code void nvgResetScissor(NVGcontext * ctx)} */
    public static void nvgResetScissor(@NativeType("NVGcontext *") long ctx) {
        $.ResetScissor(ctx);
    }

    // --- [ nvgBeginPath ] ---

    /** {@code void nvgBeginPath(NVGcontext * ctx)} */
    public static void nvgBeginPath(@NativeType("NVGcontext *") long ctx) {
        $.BeginPath(ctx);
    }

    // --- [ nvgMoveTo ] ---

    /** {@code void nvgMoveTo(NVGcontext * ctx, float x, float y)} */
    public static void nvgMoveTo(@NativeType("NVGcontext *") long ctx, float x, float y) {
        $.MoveTo(ctx, x, y);
    }

    // --- [ nvgLineTo ] ---

    /** {@code void nvgLineTo(NVGcontext * ctx, float x, float y)} */
    public static void nvgLineTo(@NativeType("NVGcontext *") long ctx, float x, float y) {
        $.LineTo(ctx, x, y);
    }

    // --- [ nvgBezierTo ] ---

    /** {@code void nvgBezierTo(NVGcontext * ctx, float c1x, float c1y, float c2x, float c2y, float x, float y)} */
    public static void nvgBezierTo(@NativeType("NVGcontext *") long ctx, float c1x, float c1y, float c2x, float c2y, float x, float y) {
        $.BezierTo(ctx, c1x, c1y, c2x, c2y, x, y);
    }

    // --- [ nvgQuadTo ] ---

    /** {@code void nvgQuadTo(NVGcontext * ctx, float cx, float cy, float x, float y)} */
    public static void nvgQuadTo(@NativeType("NVGcontext *") long ctx, float cx, float cy, float x, float y) {
        $.QuadTo(ctx, cx, cy, x, y);
    }

    // --- [ nvgArcTo ] ---

    /** {@code void nvgArcTo(NVGcontext * ctx, float x1, float y1, float x2, float y2, float radius)} */
    public static void nvgArcTo(@NativeType("NVGcontext *") long ctx, float x1, float y1, float x2, float y2, float radius) {
        $.ArcTo(ctx, x1, y1, x2, y2, radius);
    }

    // --- [ nvgClosePath ] ---

    /** {@code void nvgClosePath(NVGcontext * ctx)} */
    public static void nvgClosePath(@NativeType("NVGcontext *") long ctx) {
        $.ClosePath(ctx);
    }

    // --- [ nvgPathWinding ] ---

    /** {@code void nvgPathWinding(NVGcontext * ctx, int dir)} */
    public static void nvgPathWinding(@NativeType("NVGcontext *") long ctx, int dir) {
        $.PathWinding(ctx, dir);
    }

    // --- [ nvgArc ] ---

    /** {@code void nvgArc(NVGcontext * ctx, float cx, float cy, float r, float a0, float a1, int dir)} */
    public static void nvgArc(@NativeType("NVGcontext *") long ctx, float cx, float cy, float r, float a0, float a1, int dir) {
        $.Arc(ctx, cx, cy, r, a0, a1, dir);
    }

    // --- [ nvgRect ] ---

    /** {@code void nvgRect(NVGcontext * ctx, float x, float y, float w, float h)} */
    public static void nvgRect(@NativeType("NVGcontext *") long ctx, float x, float y, float w, float h) {
        $.Rect(ctx, x, y, w, h);
    }

    // --- [ nvgRoundedRect ] ---

    /** {@code void nvgRoundedRect(NVGcontext * ctx, float x, float y, float w, float h, float r)} */
    public static void nvgRoundedRect(@NativeType("NVGcontext *") long ctx, float x, float y, float w, float h, float r) {
        $.RoundedRect(ctx, x, y, w, h, r);
    }

    // --- [ nvgRoundedRectVarying ] ---

    /** {@code void nvgRoundedRectVarying(NVGcontext * ctx, float x, float y, float w, float h, float radTopLeft, float radTopRight, float radBottomRight, float radBottomLeft)} */
    public static void nvgRoundedRectVarying(@NativeType("NVGcontext *") long ctx, float x, float y, float w, float h, float radTopLeft, float radTopRight, float radBottomRight, float radBottomLeft) {
        $.RoundedRectVarying(ctx, x, y, w, h, radTopLeft, radTopRight, radBottomRight, radBottomLeft);
    }

    // --- [ nvgEllipse ] ---

    /** {@code void nvgEllipse(NVGcontext * ctx, float cx, float cy, float rx, float ry)} */
    public static void nvgEllipse(@NativeType("NVGcontext *") long ctx, float cx, float cy, float rx, float ry) {
        $.Ellipse(ctx, cx, cy, rx, ry);
    }

    // --- [ nvgCircle ] ---

    /** {@code void nvgCircle(NVGcontext * ctx, float cx, float cy, float r)} */
    public static void nvgCircle(@NativeType("NVGcontext *") long ctx, float cx, float cy, float r) {
        $.Circle(ctx, cx, cy, r);
    }

    // --- [ nvgFill ] ---

    /** {@code void nvgFill(NVGcontext * ctx)} */
    public static void nvgFill(@NativeType("NVGcontext *") long ctx) {
        $.Fill(ctx);
    }

    // --- [ nvgStroke ] ---

    /** {@code void nvgStroke(NVGcontext * ctx)} */
    public static void nvgStroke(@NativeType("NVGcontext *") long ctx) {
        $.Stroke(ctx);
    }

    // --- [ nvgCreateFont ] ---

    /** {@code int nvgCreateFont(NVGcontext * ctx, char const * name, char const * filename)} */
    public static int nvgCreateFont(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer filename) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(filename);
        }
        return $.CreateFont(ctx, memAddress(name), memAddress(filename));
    }

    /** {@code int nvgCreateFont(NVGcontext * ctx, char const * name, char const * filename)} */
    public static int nvgCreateFont(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nASCII(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.CreateFont(ctx, nameEncoded, filenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgCreateFontAtIndex ] ---

    /** {@code int nvgCreateFontAtIndex(NVGcontext * ctx, char const * name, char const * filename, int fontIndex)} */
    public static int nvgCreateFontAtIndex(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer filename, int fontIndex) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(filename);
        }
        return $.CreateFontAtIndex(ctx, memAddress(name), memAddress(filename), fontIndex);
    }

    /** {@code int nvgCreateFontAtIndex(NVGcontext * ctx, char const * name, char const * filename, int fontIndex)} */
    public static int nvgCreateFontAtIndex(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence filename, int fontIndex) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nASCII(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.CreateFontAtIndex(ctx, nameEncoded, filenameEncoded, fontIndex);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgCreateFontMem ] ---

    /** {@code int nvgCreateFontMem(NVGcontext * ctx, char const * name, unsigned char * data, int ndata, int freeData)} */
    public static int nvgCreateFontMem(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer name, @NativeType("unsigned char *") ByteBuffer data, @NativeType("int") boolean freeData) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.CreateFontMem(ctx, memAddress(name), memAddress(data), data.remaining(), freeData);
    }

    /** {@code int nvgCreateFontMem(NVGcontext * ctx, char const * name, unsigned char * data, int ndata, int freeData)} */
    public static int nvgCreateFontMem(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence name, @NativeType("unsigned char *") ByteBuffer data, @NativeType("int") boolean freeData) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.CreateFontMem(ctx, nameEncoded, memAddress(data), data.remaining(), freeData);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgCreateFontMemAtIndex ] ---

    /** {@code int nvgCreateFontMemAtIndex(NVGcontext * ctx, char const * name, unsigned char * data, int ndata, int freeData, int fontIndex)} */
    public static int nvgCreateFontMemAtIndex(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer name, @NativeType("unsigned char *") ByteBuffer data, @NativeType("int") boolean freeData, int fontIndex) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.CreateFontMemAtIndex(ctx, memAddress(name), memAddress(data), data.remaining(), freeData, fontIndex);
    }

    /** {@code int nvgCreateFontMemAtIndex(NVGcontext * ctx, char const * name, unsigned char * data, int ndata, int freeData, int fontIndex)} */
    public static int nvgCreateFontMemAtIndex(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence name, @NativeType("unsigned char *") ByteBuffer data, @NativeType("int") boolean freeData, int fontIndex) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.CreateFontMemAtIndex(ctx, nameEncoded, memAddress(data), data.remaining(), freeData, fontIndex);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgFindFont ] ---

    /** {@code int nvgFindFont(NVGcontext * ctx, char const * name)} */
    public static int nvgFindFont(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.FindFont(ctx, memAddress(name));
    }

    /** {@code int nvgFindFont(NVGcontext * ctx, char const * name)} */
    public static int nvgFindFont(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.FindFont(ctx, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgAddFallbackFontId ] ---

    /** {@code int nvgAddFallbackFontId(NVGcontext * ctx, int baseFont, int fallbackFont)} */
    public static int nvgAddFallbackFontId(@NativeType("NVGcontext *") long ctx, int baseFont, int fallbackFont) {
        return $.AddFallbackFontId(ctx, baseFont, fallbackFont);
    }

    // --- [ nvgAddFallbackFont ] ---

    /** {@code int nvgAddFallbackFont(NVGcontext * ctx, char const * baseFont, char const * fallbackFont)} */
    public static int nvgAddFallbackFont(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer baseFont, @NativeType("char const *") ByteBuffer fallbackFont) {
        if (CHECKS) {
            checkNT1(baseFont);
            checkNT1(fallbackFont);
        }
        return $.AddFallbackFont(ctx, memAddress(baseFont), memAddress(fallbackFont));
    }

    /** {@code int nvgAddFallbackFont(NVGcontext * ctx, char const * baseFont, char const * fallbackFont)} */
    public static int nvgAddFallbackFont(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence baseFont, @NativeType("char const *") CharSequence fallbackFont) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(baseFont, true);
            var baseFontEncoded = stack.getPointerAddress();
            stack.nASCII(fallbackFont, true);
            var fallbackFontEncoded = stack.getPointerAddress();
            return $.AddFallbackFont(ctx, baseFontEncoded, fallbackFontEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgResetFallbackFontsId ] ---

    /** {@code void nvgResetFallbackFontsId(NVGcontext * ctx, int baseFont)} */
    public static void nvgResetFallbackFontsId(@NativeType("NVGcontext *") long ctx, int baseFont) {
        $.ResetFallbackFontsId(ctx, baseFont);
    }

    // --- [ nvgResetFallbackFonts ] ---

    /** {@code void nvgResetFallbackFonts(NVGcontext * ctx, char const * baseFont)} */
    public static void nvgResetFallbackFonts(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer baseFont) {
        if (CHECKS) {
            checkNT1(baseFont);
        }
        $.ResetFallbackFonts(ctx, memAddress(baseFont));
    }

    /** {@code void nvgResetFallbackFonts(NVGcontext * ctx, char const * baseFont)} */
    public static void nvgResetFallbackFonts(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence baseFont) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(baseFont, true);
            var baseFontEncoded = stack.getPointerAddress();
            $.ResetFallbackFonts(ctx, baseFontEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgFontSize ] ---

    /** {@code void nvgFontSize(NVGcontext * ctx, float size)} */
    public static void nvgFontSize(@NativeType("NVGcontext *") long ctx, float size) {
        $.FontSize(ctx, size);
    }

    // --- [ nvgFontBlur ] ---

    /** {@code void nvgFontBlur(NVGcontext * ctx, float blur)} */
    public static void nvgFontBlur(@NativeType("NVGcontext *") long ctx, float blur) {
        $.FontBlur(ctx, blur);
    }

    // --- [ nvgTextLetterSpacing ] ---

    /** {@code void nvgTextLetterSpacing(NVGcontext * ctx, float spacing)} */
    public static void nvgTextLetterSpacing(@NativeType("NVGcontext *") long ctx, float spacing) {
        $.TextLetterSpacing(ctx, spacing);
    }

    // --- [ nvgTextLineHeight ] ---

    /** {@code void nvgTextLineHeight(NVGcontext * ctx, float lineHeight)} */
    public static void nvgTextLineHeight(@NativeType("NVGcontext *") long ctx, float lineHeight) {
        $.TextLineHeight(ctx, lineHeight);
    }

    // --- [ nvgTextAlign ] ---

    /** {@code void nvgTextAlign(NVGcontext * ctx, int align)} */
    public static void nvgTextAlign(@NativeType("NVGcontext *") long ctx, int align) {
        $.TextAlign(ctx, align);
    }

    // --- [ nvgFontFaceId ] ---

    /** {@code void nvgFontFaceId(NVGcontext * ctx, int font)} */
    public static void nvgFontFaceId(@NativeType("NVGcontext *") long ctx, int font) {
        $.FontFaceId(ctx, font);
    }

    // --- [ nvgFontFace ] ---

    /** {@code void nvgFontFace(NVGcontext * ctx, char const * font)} */
    public static void nvgFontFace(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer font) {
        if (CHECKS) {
            checkNT1(font);
        }
        $.FontFace(ctx, memAddress(font));
    }

    /** {@code void nvgFontFace(NVGcontext * ctx, char const * font)} */
    public static void nvgFontFace(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence font) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(font, true);
            var fontEncoded = stack.getPointerAddress();
            $.FontFace(ctx, fontEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgText ] ---

    /** {@code float nvgText(NVGcontext * ctx, float x, float y, char const * string, char const * end)} */
    public static float nvgText(@NativeType("NVGcontext *") long ctx, float x, float y, @NativeType("char const *") ByteBuffer string) {
        return $.Text(ctx, x, y, memAddress(string), memAddress(string) + string.remaining());
    }

    /** {@code float nvgText(NVGcontext * ctx, float x, float y, char const * string, char const * end)} */
    public static float nvgText(@NativeType("NVGcontext *") long ctx, float x, float y, @NativeType("char const *") CharSequence string) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var stringEncodedLength = stack.nUTF8(string, false);
            var stringEncoded = stack.getPointerAddress();
            return $.Text(ctx, x, y, stringEncoded, stringEncoded + stringEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgTextBox ] ---

    /** {@code void nvgTextBox(NVGcontext * ctx, float x, float y, float breakRowWidth, char const * string, char const * end)} */
    public static void nvgTextBox(@NativeType("NVGcontext *") long ctx, float x, float y, float breakRowWidth, @NativeType("char const *") ByteBuffer string) {
        $.TextBox(ctx, x, y, breakRowWidth, memAddress(string), memAddress(string) + string.remaining());
    }

    /** {@code void nvgTextBox(NVGcontext * ctx, float x, float y, float breakRowWidth, char const * string, char const * end)} */
    public static void nvgTextBox(@NativeType("NVGcontext *") long ctx, float x, float y, float breakRowWidth, @NativeType("char const *") CharSequence string) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var stringEncodedLength = stack.nUTF8(string, false);
            var stringEncoded = stack.getPointerAddress();
            $.TextBox(ctx, x, y, breakRowWidth, stringEncoded, stringEncoded + stringEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgTextBounds ] ---

    /** {@code float nvgTextBounds(NVGcontext * ctx, float x, float y, char const * string, char const * end, float * bounds)} */
    public static float nvgTextBounds(@NativeType("NVGcontext *") long ctx, float x, float y, @NativeType("char const *") ByteBuffer string, @Nullable @NativeType("float *") FloatBuffer bounds) {
        if (CHECKS) {
            checkSafe(bounds, 4);
        }
        return $.TextBounds(ctx, x, y, memAddress(string), memAddress(string) + string.remaining(), memAddressSafe(bounds));
    }

    /** {@code float nvgTextBounds(NVGcontext * ctx, float x, float y, char const * string, char const * end, float * bounds)} */
    public static float nvgTextBounds(@NativeType("NVGcontext *") long ctx, float x, float y, @NativeType("char const *") CharSequence string, @Nullable @NativeType("float *") FloatBuffer bounds) {
        if (CHECKS) {
            checkSafe(bounds, 4);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var stringEncodedLength = stack.nUTF8(string, false);
            var stringEncoded = stack.getPointerAddress();
            return $.TextBounds(ctx, x, y, stringEncoded, stringEncoded + stringEncodedLength, memAddressSafe(bounds));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgTextBoxBounds ] ---

    /** {@code void nvgTextBoxBounds(NVGcontext * ctx, float x, float y, float breakRowWidth, char const * string, char const * end, float * bounds)} */
    public static void nvgTextBoxBounds(@NativeType("NVGcontext *") long ctx, float x, float y, float breakRowWidth, @NativeType("char const *") ByteBuffer string, @Nullable @NativeType("float *") FloatBuffer bounds) {
        if (CHECKS) {
            checkSafe(bounds, 4);
        }
        $.TextBoxBounds(ctx, x, y, breakRowWidth, memAddress(string), memAddress(string) + string.remaining(), memAddressSafe(bounds));
    }

    /** {@code void nvgTextBoxBounds(NVGcontext * ctx, float x, float y, float breakRowWidth, char const * string, char const * end, float * bounds)} */
    public static void nvgTextBoxBounds(@NativeType("NVGcontext *") long ctx, float x, float y, float breakRowWidth, @NativeType("char const *") CharSequence string, @Nullable @NativeType("float *") FloatBuffer bounds) {
        if (CHECKS) {
            checkSafe(bounds, 4);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var stringEncodedLength = stack.nUTF8(string, false);
            var stringEncoded = stack.getPointerAddress();
            $.TextBoxBounds(ctx, x, y, breakRowWidth, stringEncoded, stringEncoded + stringEncodedLength, memAddressSafe(bounds));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgTextGlyphPositions ] ---

    /** {@code int nvgTextGlyphPositions(NVGcontext * ctx, float x, float y, char const * string, char const * end, NVGglyphPosition * positions, int maxPositions)} */
    public static int nvgTextGlyphPositions(@NativeType("NVGcontext *") long ctx, float x, float y, @NativeType("char const *") ByteBuffer string, @NativeType("NVGglyphPosition *") NVGGlyphPosition.Buffer positions) {
        return $.TextGlyphPositions(ctx, x, y, memAddress(string), memAddress(string) + string.remaining(), positions.address(), positions.remaining());
    }

    /** {@code int nvgTextGlyphPositions(NVGcontext * ctx, float x, float y, char const * string, char const * end, NVGglyphPosition * positions, int maxPositions)} */
    public static int nvgTextGlyphPositions(@NativeType("NVGcontext *") long ctx, float x, float y, @NativeType("char const *") CharSequence string, @NativeType("NVGglyphPosition *") NVGGlyphPosition.Buffer positions) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var stringEncodedLength = stack.nUTF8(string, false);
            var stringEncoded = stack.getPointerAddress();
            return $.TextGlyphPositions(ctx, x, y, stringEncoded, stringEncoded + stringEncodedLength, positions.address(), positions.remaining());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgTextMetrics ] ---

    /** {@code void nvgTextMetrics(NVGcontext * ctx, float * ascender, float * descender, float * lineh)} */
    public static void nvgTextMetrics(@NativeType("NVGcontext *") long ctx, @Nullable @NativeType("float *") FloatBuffer ascender, @Nullable @NativeType("float *") FloatBuffer descender, @Nullable @NativeType("float *") FloatBuffer lineh) {
        if (CHECKS) {
            checkSafe(ascender, 1);
            checkSafe(descender, 1);
            checkSafe(lineh, 1);
        }
        $.TextMetrics(ctx, memAddressSafe(ascender), memAddressSafe(descender), memAddressSafe(lineh));
    }

    // --- [ nvgTextBreakLines ] ---

    /** {@code int nvgTextBreakLines(NVGcontext * ctx, char const * string, char const * end, float breakRowWidth, NVGtextRow * rows, int maxRows)} */
    public static int nvgTextBreakLines(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") ByteBuffer string, float breakRowWidth, @NativeType("NVGtextRow *") NVGTextRow.Buffer rows) {
        return $.TextBreakLines(ctx, memAddress(string), memAddress(string) + string.remaining(), breakRowWidth, rows.address(), rows.remaining());
    }

    /** {@code int nvgTextBreakLines(NVGcontext * ctx, char const * string, char const * end, float breakRowWidth, NVGtextRow * rows, int maxRows)} */
    public static int nvgTextBreakLines(@NativeType("NVGcontext *") long ctx, @NativeType("char const *") CharSequence string, float breakRowWidth, @NativeType("NVGtextRow *") NVGTextRow.Buffer rows) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var stringEncodedLength = stack.nUTF8(string, false);
            var stringEncoded = stack.getPointerAddress();
            return $.TextBreakLines(ctx, stringEncoded, stringEncoded + stringEncodedLength, breakRowWidth, rows.address(), rows.remaining());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nvgCreateInternal ] ---

    private static @NativeType("void *") long nvgCreateInternal() {
        return NANOVG.getFunctionAddress("nvgCreateInternal");
    }

    /** {@code void * nvgCreateInternal(void)} */
    static final long nvgCreateInternal = nvgCreateInternal();

    // --- [ nvgInternalParams ] ---

    private static @NativeType("void *") long nvgInternalParams() {
        return NANOVG.getFunctionAddress("nvgInternalParams");
    }

    /** {@code void * nvgInternalParams(void)} */
    static final long nvgInternalParams = nvgInternalParams();

    // --- [ nvgDeleteInternal ] ---

    private static @NativeType("void *") long nvgDeleteInternal() {
        return NANOVG.getFunctionAddress("nvgDeleteInternal");
    }

    /** {@code void * nvgDeleteInternal(void)} */
    static final long nvgDeleteInternal = nvgDeleteInternal();

}