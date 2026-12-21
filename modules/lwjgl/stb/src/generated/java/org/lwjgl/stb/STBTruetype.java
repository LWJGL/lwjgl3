/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class STBTruetype {

    public static final Binding $ = ffmGenerate(Binding.class, STB.LIBRARY_CONFIG);

    @FFMPrefix("stbtt_")
    public interface Binding {
        int BakeFontBitmap(@FFMPointer long data, int offset, float pixel_height, @FFMPointer long pixels, int pw, int ph, int first_char, int num_chars, @FFMPointer long chardata);
        void GetBakedQuad(@FFMPointer long chardata, int pw, int ph, int char_index, @FFMPointer long xpos, @FFMPointer long ypos, @FFMPointer long q, @FFMBooleanInt boolean opengl_fillrule);
        void GetScaledFontVMetrics(@FFMPointer long fontdata, int index, float size, @FFMPointer long ascent, @FFMPointer long descent, @FFMPointer long lineGap);
        @FFMBooleanInt boolean PackBegin(@FFMPointer long spc, @FFMNullable @FFMPointer long pixels, int width, int height, int stride_in_bytes, int padding, @FFMNullable @FFMPointer long alloc_context);
        void PackEnd(@FFMPointer long spc);
        @FFMBooleanInt boolean PackFontRange(@FFMPointer long spc, @FFMPointer long fontdata, int font_index, float font_size, int first_unicode_char_in_range, int num_chars_in_range, @FFMPointer long chardata_for_range);
        @FFMBooleanInt boolean PackFontRanges(@FFMPointer long spc, @FFMPointer long fontdata, int font_index, @FFMPointer long ranges, int num_ranges);
        void PackSetOversampling(@FFMPointer long spc, @FFMUnsigned int h_oversample, @FFMUnsigned int v_oversample);
        void PackSetSkipMissingCodepoints(@FFMPointer long spc, @FFMBooleanInt boolean skip);
        void GetPackedQuad(@FFMPointer long chardata, int pw, int ph, int char_index, @FFMPointer long xpos, @FFMPointer long ypos, @FFMPointer long q, @FFMBooleanInt boolean align_to_integer);
        int PackFontRangesGatherRects(@FFMPointer long spc, @FFMPointer long info, @FFMPointer long ranges, int num_ranges, @FFMPointer long rects);
        void PackFontRangesPackRects(@FFMPointer long spc, @FFMPointer long rects, int num_rects);
        @FFMBooleanInt boolean PackFontRangesRenderIntoRects(@FFMPointer long spc, @FFMPointer long info, @FFMPointer long ranges, int num_ranges, @FFMPointer long rects);
        int GetNumberOfFonts(@FFMPointer long data);
        int GetFontOffsetForIndex(@FFMPointer long data, int index);
        @FFMBooleanInt boolean InitFont(@FFMPointer long info, @FFMPointer long data, int offset);
        int FindGlyphIndex(@FFMPointer long info, int unicode_codepoint);
        float ScaleForPixelHeight(@FFMPointer long info, float pixels);
        float ScaleForPixelWidth(@FFMPointer long info, float pixels);
        float ScaleForMappingEmToPixels(@FFMPointer long info, float pixels);
        void GetFontVMetrics(@FFMPointer long info, @FFMNullable @FFMPointer long ascent, @FFMNullable @FFMPointer long descent, @FFMNullable @FFMPointer long lineGap);
        void GetFontHMetrics(@FFMPointer long info, @FFMNullable @FFMPointer long vertTypoAscender, @FFMNullable @FFMPointer long vertTypoDescender, @FFMNullable @FFMPointer long vertTypoLineGap);
        @FFMBooleanInt boolean GetFontVMetricsOS2(@FFMPointer long info, @FFMNullable @FFMPointer long typoAscent, @FFMNullable @FFMPointer long typoDescent, @FFMNullable @FFMPointer long typoLineGap);
        void GetFontBoundingBox(@FFMPointer long info, @FFMPointer long x0, @FFMPointer long y0, @FFMPointer long x1, @FFMPointer long y1);
        @FFMBooleanInt boolean GetFontUnderlineMetrics(@FFMPointer long info, @FFMPointer long position, @FFMPointer long thickness);
        void GetCodepointHMetrics(@FFMPointer long info, int codepoint, @FFMNullable @FFMPointer long advanceWidth, @FFMNullable @FFMPointer long leftSideBearing);
        void GetCodepointVMetrics(@FFMPointer long info, int codepoint, @FFMNullable @FFMPointer long advanceHeight, @FFMNullable @FFMPointer long topSideBearing);
        int GetCodepointKernAdvance(@FFMPointer long info, int ch1, int ch2);
        @FFMBooleanInt boolean GetCodepointBox(@FFMPointer long info, int codepoint, @FFMNullable @FFMPointer long x0, @FFMNullable @FFMPointer long y0, @FFMNullable @FFMPointer long x1, @FFMNullable @FFMPointer long y1);
        void GetGlyphHMetrics(@FFMPointer long info, int glyph_index, @FFMNullable @FFMPointer long advanceWidth, @FFMNullable @FFMPointer long leftSideBearing);
        void GetGlyphVMetrics(@FFMPointer long info, int glyph_index, @FFMNullable @FFMPointer long advanceHeight, @FFMNullable @FFMPointer long topSideBearing);
        int GetGlyphKernAdvance(@FFMPointer long info, int glyph1, int glyph2);
        @FFMBooleanInt boolean GetGlyphBox(@FFMPointer long info, int glyph_index, @FFMNullable @FFMPointer long x0, @FFMNullable @FFMPointer long y0, @FFMNullable @FFMPointer long x1, @FFMNullable @FFMPointer long y1);
        int GetKerningTableLength(@FFMPointer long info);
        int GetKerningTable(@FFMPointer long info, @FFMPointer long table, int table_length);
        @FFMBooleanInt boolean IsGlyphEmpty(@FFMPointer long info, int glyph_index);
        int GetCodepointShape(@FFMPointer long info, int unicode_codepoint, @FFMPointer long vertices);
        int GetGlyphShape(@FFMPointer long info, int glyph_index, @FFMPointer long vertices);
        void FreeShape(@FFMPointer long info, @FFMPointer long vertices);
        @FFMPointer long FindSVGDoc(@FFMPointer long info, int gl);
        int GetCodepointSVG(@FFMPointer long info, int unicode_codepoint, @FFMPointer long svg);
        int GetGlyphSVG(@FFMPointer long info, int gl, @FFMPointer long svg);
        void FreeBitmap(@FFMPointer long bitmap, @FFMNullable @FFMPointer long userdata);
        @FFMPointer long GetCodepointBitmap(@FFMPointer long info, float scale_x, float scale_y, int codepoint, @FFMPointer long width, @FFMPointer long height, @FFMNullable @FFMPointer long xoff, @FFMNullable @FFMPointer long yoff);
        @FFMPointer long GetCodepointBitmapSubpixel(@FFMPointer long info, float scale_x, float scale_y, float shift_x, float shift_y, int codepoint, @FFMPointer long width, @FFMPointer long height, @FFMNullable @FFMPointer long xoff, @FFMNullable @FFMPointer long yoff);
        void MakeCodepointBitmap(@FFMPointer long info, @FFMPointer long output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int codepoint);
        void MakeCodepointBitmapSubpixel(@FFMPointer long info, @FFMPointer long output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int codepoint);
        void MakeCodepointBitmapSubpixelPrefilter(@FFMPointer long info, @FFMPointer long output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, @FFMPointer long sub_x, @FFMPointer long sub_y, int codepoint);
        void GetCodepointBitmapBox(@FFMPointer long font, int codepoint, float scale_x, float scale_y, @FFMNullable @FFMPointer long ix0, @FFMNullable @FFMPointer long iy0, @FFMNullable @FFMPointer long ix1, @FFMNullable @FFMPointer long iy1);
        void GetCodepointBitmapBoxSubpixel(@FFMPointer long font, int codepoint, float scale_x, float scale_y, float shift_x, float shift_y, @FFMNullable @FFMPointer long ix0, @FFMNullable @FFMPointer long iy0, @FFMNullable @FFMPointer long ix1, @FFMNullable @FFMPointer long iy1);
        @FFMPointer long GetGlyphBitmap(@FFMPointer long info, float scale_x, float scale_y, int glyph, @FFMPointer long width, @FFMPointer long height, @FFMNullable @FFMPointer long xoff, @FFMNullable @FFMPointer long yoff);
        @FFMPointer long GetGlyphBitmapSubpixel(@FFMPointer long info, float scale_x, float scale_y, float shift_x, float shift_y, int glyph, @FFMPointer long width, @FFMPointer long height, @FFMNullable @FFMPointer long xoff, @FFMNullable @FFMPointer long yoff);
        void MakeGlyphBitmap(@FFMPointer long info, @FFMPointer long output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int glyph);
        void MakeGlyphBitmapSubpixel(@FFMPointer long info, @FFMPointer long output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int glyph);
        void MakeGlyphBitmapSubpixelPrefilter(@FFMPointer long info, @FFMPointer long output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, @FFMPointer long sub_x, @FFMPointer long sub_y, int glyph);
        void GetGlyphBitmapBox(@FFMPointer long font, int glyph, float scale_x, float scale_y, @FFMNullable @FFMPointer long ix0, @FFMNullable @FFMPointer long iy0, @FFMNullable @FFMPointer long ix1, @FFMNullable @FFMPointer long iy1);
        void GetGlyphBitmapBoxSubpixel(@FFMPointer long font, int glyph, float scale_x, float scale_y, float shift_x, float shift_y, @FFMNullable @FFMPointer long ix0, @FFMNullable @FFMPointer long iy0, @FFMNullable @FFMPointer long ix1, @FFMNullable @FFMPointer long iy1);
        void Rasterize(@FFMPointer long result, float flatness_in_pixels, @FFMPointer long vertices, int num_verts, float scale_x, float scale_y, float shift_x, float shift_y, int x_off, int y_off, @FFMBooleanInt boolean invert, @FFMNullable @FFMPointer long alloc_context);
        void FreeSDF(@FFMPointer long bitmap, @FFMNullable @FFMPointer long userdata);
        @FFMPointer long GetGlyphSDF(@FFMPointer long font, float scale, int glyph, int padding, @FFMUnsigned byte onedge_value, float pixel_dist_scale, @FFMPointer long width, @FFMPointer long height, @FFMPointer long xoff, @FFMPointer long yoff);
        @FFMPointer long GetCodepointSDF(@FFMPointer long font, float scale, int codepoint, int padding, @FFMUnsigned byte onedge_value, float pixel_dist_scale, @FFMPointer long width, @FFMPointer long height, @FFMPointer long xoff, @FFMPointer long yoff);
        int FindMatchingFont(@FFMPointer long fontdata, @FFMPointer long name, int flags);
        @FFMBooleanInt boolean CompareUTF8toUTF16_bigendian(@FFMPointer long s1, int len1, @FFMPointer long s2, int len2);
        @FFMPointer long GetFontNameString(@FFMPointer long font, @FFMPointer long length, int platformID, int encodingID, int languageID, int nameID);
        int GetFontNameDefault(@FFMPointer long font, @FFMNullable @FFMPointer long output_buffer, long output_buffer_len);
    }

    public static final byte
        STBTT_vmove  = 1,
        STBTT_vline  = 2,
        STBTT_vcurve = 3,
        STBTT_vcubic = 4;

    public static final int
        STBTT_MACSTYLE_DONTCARE   = 0,
        STBTT_MACSTYLE_BOLD       = 1,
        STBTT_MACSTYLE_ITALIC     = 2,
        STBTT_MACSTYLE_UNDERSCORE = 4,
        STBTT_MACSTYLE_NONE       = 8;

    public static final int
        STBTT_PLATFORM_ID_UNICODE   = 0,
        STBTT_PLATFORM_ID_MAC       = 1,
        STBTT_PLATFORM_ID_ISO       = 2,
        STBTT_PLATFORM_ID_MICROSOFT = 3;

    public static final int
        STBTT_UNICODE_EID_UNICODE_1_0      = 0,
        STBTT_UNICODE_EID_UNICODE_1_1      = 1,
        STBTT_UNICODE_EID_ISO_10646        = 2,
        STBTT_UNICODE_EID_UNICODE_2_0_BMP  = 3,
        STBTT_UNICODE_EID_UNICODE_2_0_FULL = 4;

    public static final int
        STBTT_MS_EID_SYMBOL       = 0,
        STBTT_MS_EID_UNICODE_BMP  = 1,
        STBTT_MS_EID_SHIFTJIS     = 2,
        STBTT_MS_EID_UNICODE_FULL = 10;

    public static final int
        STBTT_MAC_EID_ROMAN        = 0,
        STBTT_MAC_EID_JAPANESE     = 1,
        STBTT_MAC_EID_CHINESE_TRAD = 2,
        STBTT_MAC_EID_KOREAN       = 3,
        STBTT_MAC_EID_ARABIC       = 4,
        STBTT_MAC_EID_HEBREW       = 5,
        STBTT_MAC_EID_GREEK        = 6,
        STBTT_MAC_EID_RUSSIAN      = 7;

    public static final int
        STBTT_MS_LANG_ENGLISH  = 0x409,
        STBTT_MS_LANG_CHINESE  = 0x804,
        STBTT_MS_LANG_DUTCH    = 0x413,
        STBTT_MS_LANG_FRENCH   = 0x40C,
        STBTT_MS_LANG_GERMAN   = 0x407,
        STBTT_MS_LANG_HEBREW   = 0x40D,
        STBTT_MS_LANG_ITALIAN  = 0x410,
        STBTT_MS_LANG_JAPANESE = 0x411,
        STBTT_MS_LANG_KOREAN   = 0x412,
        STBTT_MS_LANG_RUSSIAN  = 0x419,
        STBTT_MS_LANG_SPANISH  = 0x409,
        STBTT_MS_LANG_SWEDISH  = 0x41D;

    public static final int
        STBTT_MAC_LANG_ENGLISH            = 0,
        STBTT_MAC_LANG_ARABIC             = 12,
        STBTT_MAC_LANG_DUTCH              = 4,
        STBTT_MAC_LANG_FRENCH             = 1,
        STBTT_MAC_LANG_GERMAN             = 2,
        STBTT_MAC_LANG_HEBREW             = 10,
        STBTT_MAC_LANG_ITALIAN            = 3,
        STBTT_MAC_LANG_JAPANESE           = 11,
        STBTT_MAC_LANG_KOREAN             = 23,
        STBTT_MAC_LANG_RUSSIAN            = 32,
        STBTT_MAC_LANG_SPANISH            = 6,
        STBTT_MAC_LANG_SWEDISH            = 5,
        STBTT_MAC_LANG_CHINESE_SIMPLIFIED = 33,
        STBTT_MAC_LANG_CHINESE_TRAD       = 19;

    protected STBTruetype() {
        throw new UnsupportedOperationException();
    }

    // --- [ stbtt_BakeFontBitmap ] ---

    /** {@code int stbtt_BakeFontBitmap(unsigned char const * data, int offset, float pixel_height, unsigned char * pixels, int pw, int ph, int first_char, int num_chars, stbtt_bakedchar * chardata)} */
    public static int stbtt_BakeFontBitmap(@NativeType("unsigned char const *") ByteBuffer data, float pixel_height, @NativeType("unsigned char *") ByteBuffer pixels, int pw, int ph, int first_char, @NativeType("stbtt_bakedchar *") STBTTBakedChar.Buffer chardata) {
        if (CHECKS) {
            check(pixels, pw * ph);
        }
        return $.BakeFontBitmap(memAddress(data), 0, pixel_height, memAddress(pixels), pw, ph, first_char, chardata.remaining(), chardata.address());
    }

    // --- [ stbtt_GetBakedQuad ] ---

    /** {@code void stbtt_GetBakedQuad(stbtt_bakedchar const * chardata, int pw, int ph, int char_index, float * xpos, float * ypos, stbtt_aligned_quad * q, int opengl_fillrule)} */
    public static void stbtt_GetBakedQuad(@NativeType("stbtt_bakedchar const *") STBTTBakedChar.Buffer chardata, int pw, int ph, int char_index, @NativeType("float *") FloatBuffer xpos, @NativeType("float *") FloatBuffer ypos, @NativeType("stbtt_aligned_quad *") STBTTAlignedQuad q, @NativeType("int") boolean opengl_fillrule) {
        if (CHECKS) {
            check(chardata, char_index + 1);
            check(xpos, 1);
            check(ypos, 1);
        }
        $.GetBakedQuad(chardata.address(), pw, ph, char_index, memAddress(xpos), memAddress(ypos), q.address(), opengl_fillrule);
    }

    // --- [ stbtt_GetScaledFontVMetrics ] ---

    /** {@code void stbtt_GetScaledFontVMetrics(unsigned char const * fontdata, int index, float size, float * ascent, float * descent, float * lineGap)} */
    public static void stbtt_GetScaledFontVMetrics(@NativeType("unsigned char const *") ByteBuffer fontdata, int index, float size, @NativeType("float *") FloatBuffer ascent, @NativeType("float *") FloatBuffer descent, @NativeType("float *") FloatBuffer lineGap) {
        if (CHECKS) {
            check(ascent, 1);
            check(descent, 1);
            check(lineGap, 1);
        }
        $.GetScaledFontVMetrics(memAddress(fontdata), index, size, memAddress(ascent), memAddress(descent), memAddress(lineGap));
    }

    // --- [ stbtt_PackBegin ] ---

    /** {@code int stbtt_PackBegin(stbtt_pack_context * spc, unsigned char * pixels, int width, int height, int stride_in_bytes, int padding, void * alloc_context)} */
    public static @NativeType("int") boolean stbtt_PackBegin(@NativeType("stbtt_pack_context *") STBTTPackContext spc, @Nullable @NativeType("unsigned char *") ByteBuffer pixels, int width, int height, int stride_in_bytes, int padding, @NativeType("void *") long alloc_context) {
        if (CHECKS) {
            checkSafe(pixels, (stride_in_bytes != 0 ? stride_in_bytes : width) * height);
        }
        return $.PackBegin(spc.address(), memAddressSafe(pixels), width, height, stride_in_bytes, padding, alloc_context);
    }

    /** {@code int stbtt_PackBegin(stbtt_pack_context * spc, unsigned char * pixels, int width, int height, int stride_in_bytes, int padding, void * alloc_context)} */
    public static @NativeType("int") boolean stbtt_PackBegin(@NativeType("stbtt_pack_context *") STBTTPackContext spc, @Nullable @NativeType("unsigned char *") ByteBuffer pixels, int width, int height, int stride_in_bytes, int padding) {
        if (CHECKS) {
            checkSafe(pixels, (stride_in_bytes != 0 ? stride_in_bytes : width) * height);
        }
        return $.PackBegin(spc.address(), memAddressSafe(pixels), width, height, stride_in_bytes, padding, NULL);
    }

    // --- [ stbtt_PackEnd ] ---

    /** {@code void stbtt_PackEnd(stbtt_pack_context * spc)} */
    public static void stbtt_PackEnd(@NativeType("stbtt_pack_context *") STBTTPackContext spc) {
        $.PackEnd(spc.address());
    }

    // --- [ STBTT_POINT_SIZE ] ---

    /** {@code int STBTT_POINT_SIZE(int font_size)} */
    public static int STBTT_POINT_SIZE(int font_size) {
        return -font_size;
    }

    // --- [ stbtt_PackFontRange ] ---

    /** {@code int stbtt_PackFontRange(stbtt_pack_context * spc, unsigned char const * fontdata, int font_index, float font_size, int first_unicode_char_in_range, int num_chars_in_range, stbtt_packedchar * chardata_for_range)} */
    public static @NativeType("int") boolean stbtt_PackFontRange(@NativeType("stbtt_pack_context *") STBTTPackContext spc, @NativeType("unsigned char const *") ByteBuffer fontdata, int font_index, float font_size, int first_unicode_char_in_range, @NativeType("stbtt_packedchar *") STBTTPackedchar.Buffer chardata_for_range) {
        return $.PackFontRange(spc.address(), memAddress(fontdata), font_index, font_size, first_unicode_char_in_range, chardata_for_range.remaining(), chardata_for_range.address());
    }

    // --- [ stbtt_PackFontRanges ] ---

    /** {@code int stbtt_PackFontRanges(stbtt_pack_context * spc, unsigned char const * fontdata, int font_index, stbtt_pack_range * ranges, int num_ranges)} */
    public static int nstbtt_PackFontRanges(long spc, long fontdata, int font_index, long ranges, int num_ranges) {
        if (CHECKS) {
            Struct.validate(ranges, num_ranges, STBTTPackRange.SIZEOF, STBTTPackRange::validate);
        }
        return $.PackFontRanges(spc, fontdata, font_index, ranges, num_ranges) ? 1 : 0;
    }

    /** {@code int stbtt_PackFontRanges(stbtt_pack_context * spc, unsigned char const * fontdata, int font_index, stbtt_pack_range * ranges, int num_ranges)} */
    public static @NativeType("int") boolean stbtt_PackFontRanges(@NativeType("stbtt_pack_context *") STBTTPackContext spc, @NativeType("unsigned char const *") ByteBuffer fontdata, int font_index, @NativeType("stbtt_pack_range *") STBTTPackRange.Buffer ranges) {
        return nstbtt_PackFontRanges(spc.address(), memAddress(fontdata), font_index, ranges.address(), ranges.remaining()) != 0;
    }

    // --- [ stbtt_PackSetOversampling ] ---

    /** {@code void stbtt_PackSetOversampling(stbtt_pack_context * spc, unsigned int h_oversample, unsigned int v_oversample)} */
    public static void stbtt_PackSetOversampling(@NativeType("stbtt_pack_context *") STBTTPackContext spc, @NativeType("unsigned int") int h_oversample, @NativeType("unsigned int") int v_oversample) {
        $.PackSetOversampling(spc.address(), h_oversample, v_oversample);
    }

    // --- [ stbtt_PackSetSkipMissingCodepoints ] ---

    /** {@code void stbtt_PackSetSkipMissingCodepoints(stbtt_pack_context * spc, int skip)} */
    public static void stbtt_PackSetSkipMissingCodepoints(@NativeType("stbtt_pack_context *") STBTTPackContext spc, @NativeType("int") boolean skip) {
        $.PackSetSkipMissingCodepoints(spc.address(), skip);
    }

    // --- [ stbtt_GetPackedQuad ] ---

    /** {@code void stbtt_GetPackedQuad(stbtt_packedchar const * chardata, int pw, int ph, int char_index, float * xpos, float * ypos, stbtt_aligned_quad * q, int align_to_integer)} */
    public static void stbtt_GetPackedQuad(@NativeType("stbtt_packedchar const *") STBTTPackedchar.Buffer chardata, int pw, int ph, int char_index, @NativeType("float *") FloatBuffer xpos, @NativeType("float *") FloatBuffer ypos, @NativeType("stbtt_aligned_quad *") STBTTAlignedQuad q, @NativeType("int") boolean align_to_integer) {
        if (CHECKS) {
            check(chardata, char_index + 1);
            check(xpos, 1);
            check(ypos, 1);
        }
        $.GetPackedQuad(chardata.address(), pw, ph, char_index, memAddress(xpos), memAddress(ypos), q.address(), align_to_integer);
    }

    // --- [ stbtt_PackFontRangesGatherRects ] ---

    /** {@code int stbtt_PackFontRangesGatherRects(stbtt_pack_context * spc, stbtt_fontinfo * info, stbtt_pack_range * ranges, int num_ranges, stbrp_rect * rects)} */
    public static int nstbtt_PackFontRangesGatherRects(long spc, long info, long ranges, int num_ranges, long rects) {
        if (CHECKS) {
            Struct.validate(ranges, num_ranges, STBTTPackRange.SIZEOF, STBTTPackRange::validate);
        }
        return $.PackFontRangesGatherRects(spc, info, ranges, num_ranges, rects);
    }

    /** {@code int stbtt_PackFontRangesGatherRects(stbtt_pack_context * spc, stbtt_fontinfo * info, stbtt_pack_range * ranges, int num_ranges, stbrp_rect * rects)} */
    public static int stbtt_PackFontRangesGatherRects(@NativeType("stbtt_pack_context *") STBTTPackContext spc, @NativeType("stbtt_fontinfo *") STBTTFontinfo info, @NativeType("stbtt_pack_range *") STBTTPackRange.Buffer ranges, @NativeType("stbrp_rect *") STBRPRect.Buffer rects) {
        return nstbtt_PackFontRangesGatherRects(spc.address(), info.address(), ranges.address(), ranges.remaining(), rects.address());
    }

    // --- [ stbtt_PackFontRangesPackRects ] ---

    /** {@code void stbtt_PackFontRangesPackRects(stbtt_pack_context * spc, stbrp_rect * rects, int num_rects)} */
    public static void stbtt_PackFontRangesPackRects(@NativeType("stbtt_pack_context *") STBTTPackContext spc, @NativeType("stbrp_rect *") STBRPRect.Buffer rects) {
        $.PackFontRangesPackRects(spc.address(), rects.address(), rects.remaining());
    }

    // --- [ stbtt_PackFontRangesRenderIntoRects ] ---

    /** {@code int stbtt_PackFontRangesRenderIntoRects(stbtt_pack_context * spc, stbtt_fontinfo * info, stbtt_pack_range * ranges, int num_ranges, stbrp_rect * rects)} */
    public static int nstbtt_PackFontRangesRenderIntoRects(long spc, long info, long ranges, int num_ranges, long rects) {
        if (CHECKS) {
            Struct.validate(ranges, num_ranges, STBTTPackRange.SIZEOF, STBTTPackRange::validate);
        }
        return $.PackFontRangesRenderIntoRects(spc, info, ranges, num_ranges, rects) ? 1 : 0;
    }

    /** {@code int stbtt_PackFontRangesRenderIntoRects(stbtt_pack_context * spc, stbtt_fontinfo * info, stbtt_pack_range * ranges, int num_ranges, stbrp_rect * rects)} */
    public static @NativeType("int") boolean stbtt_PackFontRangesRenderIntoRects(@NativeType("stbtt_pack_context *") STBTTPackContext spc, @NativeType("stbtt_fontinfo *") STBTTFontinfo info, @NativeType("stbtt_pack_range *") STBTTPackRange.Buffer ranges, @NativeType("stbrp_rect *") STBRPRect.Buffer rects) {
        return nstbtt_PackFontRangesRenderIntoRects(spc.address(), info.address(), ranges.address(), ranges.remaining(), rects.address()) != 0;
    }

    // --- [ stbtt_GetNumberOfFonts ] ---

    /** {@code int stbtt_GetNumberOfFonts(unsigned char const * data)} */
    public static int stbtt_GetNumberOfFonts(@NativeType("unsigned char const *") ByteBuffer data) {
        return $.GetNumberOfFonts(memAddress(data));
    }

    // --- [ stbtt_GetFontOffsetForIndex ] ---

    /** {@code int stbtt_GetFontOffsetForIndex(unsigned char const * data, int index)} */
    public static int stbtt_GetFontOffsetForIndex(@NativeType("unsigned char const *") ByteBuffer data, int index) {
        return $.GetFontOffsetForIndex(memAddress(data), index);
    }

    // --- [ stbtt_InitFont ] ---

    /** {@code int stbtt_InitFont(stbtt_fontinfo * info, unsigned char const * data, int offset)} */
    public static @NativeType("int") boolean stbtt_InitFont(@NativeType("stbtt_fontinfo *") STBTTFontinfo info, @NativeType("unsigned char const *") ByteBuffer data, int offset) {
        return $.InitFont(info.address(), memAddress(data), offset);
    }

    /** {@code int stbtt_InitFont(stbtt_fontinfo * info, unsigned char const * data, int offset)} */
    public static @NativeType("int") boolean stbtt_InitFont(@NativeType("stbtt_fontinfo *") STBTTFontinfo info, @NativeType("unsigned char const *") ByteBuffer data) {
        return $.InitFont(info.address(), memAddress(data), 0);
    }

    // --- [ stbtt_FindGlyphIndex ] ---

    /** {@code int stbtt_FindGlyphIndex(stbtt_fontinfo const * info, int unicode_codepoint)} */
    public static int stbtt_FindGlyphIndex(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int unicode_codepoint) {
        return $.FindGlyphIndex(info.address(), unicode_codepoint);
    }

    // --- [ stbtt_ScaleForPixelHeight ] ---

    /** {@code float stbtt_ScaleForPixelHeight(stbtt_fontinfo const * info, float pixels)} */
    public static float stbtt_ScaleForPixelHeight(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, float pixels) {
        return $.ScaleForPixelHeight(info.address(), pixels);
    }

    // --- [ stbtt_ScaleForPixelWidth ] ---

    /** {@code float stbtt_ScaleForPixelWidth(stbtt_fontinfo const * info, float pixels)} */
    public static float stbtt_ScaleForPixelWidth(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, float pixels) {
        return $.ScaleForPixelWidth(info.address(), pixels);
    }

    // --- [ stbtt_ScaleForMappingEmToPixels ] ---

    /** {@code float stbtt_ScaleForMappingEmToPixels(stbtt_fontinfo const * info, float pixels)} */
    public static float stbtt_ScaleForMappingEmToPixels(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, float pixels) {
        return $.ScaleForMappingEmToPixels(info.address(), pixels);
    }

    // --- [ stbtt_GetFontVMetrics ] ---

    /** {@code void stbtt_GetFontVMetrics(stbtt_fontinfo const * info, int * ascent, int * descent, int * lineGap)} */
    public static void stbtt_GetFontVMetrics(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @Nullable @NativeType("int *") IntBuffer ascent, @Nullable @NativeType("int *") IntBuffer descent, @Nullable @NativeType("int *") IntBuffer lineGap) {
        if (CHECKS) {
            checkSafe(ascent, 1);
            checkSafe(descent, 1);
            checkSafe(lineGap, 1);
        }
        $.GetFontVMetrics(info.address(), memAddressSafe(ascent), memAddressSafe(descent), memAddressSafe(lineGap));
    }

    // --- [ stbtt_GetFontHMetrics ] ---

    /** {@code void stbtt_GetFontHMetrics(stbtt_fontinfo const * info, int * vertTypoAscender, int * vertTypoDescender, int * vertTypoLineGap)} */
    public static void stbtt_GetFontHMetrics(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @Nullable @NativeType("int *") IntBuffer vertTypoAscender, @Nullable @NativeType("int *") IntBuffer vertTypoDescender, @Nullable @NativeType("int *") IntBuffer vertTypoLineGap) {
        if (CHECKS) {
            checkSafe(vertTypoAscender, 1);
            checkSafe(vertTypoDescender, 1);
            checkSafe(vertTypoLineGap, 1);
        }
        $.GetFontHMetrics(info.address(), memAddressSafe(vertTypoAscender), memAddressSafe(vertTypoDescender), memAddressSafe(vertTypoLineGap));
    }

    // --- [ stbtt_GetFontVMetricsOS2 ] ---

    /** {@code int stbtt_GetFontVMetricsOS2(stbtt_fontinfo const * info, int * typoAscent, int * typoDescent, int * typoLineGap)} */
    public static @NativeType("int") boolean stbtt_GetFontVMetricsOS2(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @Nullable @NativeType("int *") IntBuffer typoAscent, @Nullable @NativeType("int *") IntBuffer typoDescent, @Nullable @NativeType("int *") IntBuffer typoLineGap) {
        if (CHECKS) {
            checkSafe(typoAscent, 1);
            checkSafe(typoDescent, 1);
            checkSafe(typoLineGap, 1);
        }
        return $.GetFontVMetricsOS2(info.address(), memAddressSafe(typoAscent), memAddressSafe(typoDescent), memAddressSafe(typoLineGap));
    }

    // --- [ stbtt_GetFontBoundingBox ] ---

    /** {@code void stbtt_GetFontBoundingBox(stbtt_fontinfo const * info, int * x0, int * y0, int * x1, int * y1)} */
    public static void stbtt_GetFontBoundingBox(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("int *") IntBuffer x0, @NativeType("int *") IntBuffer y0, @NativeType("int *") IntBuffer x1, @NativeType("int *") IntBuffer y1) {
        if (CHECKS) {
            check(x0, 1);
            check(y0, 1);
            check(x1, 1);
            check(y1, 1);
        }
        $.GetFontBoundingBox(info.address(), memAddress(x0), memAddress(y0), memAddress(x1), memAddress(y1));
    }

    // --- [ stbtt_GetFontUnderlineMetrics ] ---

    /** {@code int stbtt_GetFontUnderlineMetrics(stbtt_fontinfo const * info, int * position, int * thickness)} */
    public static @NativeType("int") boolean stbtt_GetFontUnderlineMetrics(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("int *") IntBuffer position, @NativeType("int *") IntBuffer thickness) {
        if (CHECKS) {
            check(position, 1);
            check(thickness, 1);
        }
        return $.GetFontUnderlineMetrics(info.address(), memAddress(position), memAddress(thickness));
    }

    // --- [ stbtt_GetCodepointHMetrics ] ---

    /** {@code void stbtt_GetCodepointHMetrics(stbtt_fontinfo const * info, int codepoint, int * advanceWidth, int * leftSideBearing)} */
    public static void stbtt_GetCodepointHMetrics(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int codepoint, @Nullable @NativeType("int *") IntBuffer advanceWidth, @Nullable @NativeType("int *") IntBuffer leftSideBearing) {
        if (CHECKS) {
            checkSafe(advanceWidth, 1);
            checkSafe(leftSideBearing, 1);
        }
        $.GetCodepointHMetrics(info.address(), codepoint, memAddressSafe(advanceWidth), memAddressSafe(leftSideBearing));
    }

    // --- [ stbtt_GetCodepointVMetrics ] ---

    /** {@code void stbtt_GetCodepointVMetrics(stbtt_fontinfo const * info, int codepoint, int * advanceHeight, int * topSideBearing)} */
    public static void stbtt_GetCodepointVMetrics(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int codepoint, @Nullable @NativeType("int *") IntBuffer advanceHeight, @Nullable @NativeType("int *") IntBuffer topSideBearing) {
        if (CHECKS) {
            checkSafe(advanceHeight, 1);
            checkSafe(topSideBearing, 1);
        }
        $.GetCodepointVMetrics(info.address(), codepoint, memAddressSafe(advanceHeight), memAddressSafe(topSideBearing));
    }

    // --- [ stbtt_GetCodepointKernAdvance ] ---

    /** {@code int stbtt_GetCodepointKernAdvance(stbtt_fontinfo const * info, int ch1, int ch2)} */
    public static int stbtt_GetCodepointKernAdvance(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int ch1, int ch2) {
        return $.GetCodepointKernAdvance(info.address(), ch1, ch2);
    }

    // --- [ stbtt_GetCodepointBox ] ---

    /** {@code int stbtt_GetCodepointBox(stbtt_fontinfo const * info, int codepoint, int * x0, int * y0, int * x1, int * y1)} */
    public static @NativeType("int") boolean stbtt_GetCodepointBox(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int codepoint, @Nullable @NativeType("int *") IntBuffer x0, @Nullable @NativeType("int *") IntBuffer y0, @Nullable @NativeType("int *") IntBuffer x1, @Nullable @NativeType("int *") IntBuffer y1) {
        if (CHECKS) {
            checkSafe(x0, 1);
            checkSafe(y0, 1);
            checkSafe(x1, 1);
            checkSafe(y1, 1);
        }
        return $.GetCodepointBox(info.address(), codepoint, memAddressSafe(x0), memAddressSafe(y0), memAddressSafe(x1), memAddressSafe(y1));
    }

    // --- [ stbtt_GetGlyphHMetrics ] ---

    /** {@code void stbtt_GetGlyphHMetrics(stbtt_fontinfo const * info, int glyph_index, int * advanceWidth, int * leftSideBearing)} */
    public static void stbtt_GetGlyphHMetrics(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int glyph_index, @Nullable @NativeType("int *") IntBuffer advanceWidth, @Nullable @NativeType("int *") IntBuffer leftSideBearing) {
        if (CHECKS) {
            checkSafe(advanceWidth, 1);
            checkSafe(leftSideBearing, 1);
        }
        $.GetGlyphHMetrics(info.address(), glyph_index, memAddressSafe(advanceWidth), memAddressSafe(leftSideBearing));
    }

    // --- [ stbtt_GetGlyphVMetrics ] ---

    /** {@code void stbtt_GetGlyphVMetrics(stbtt_fontinfo const * info, int glyph_index, int * advanceHeight, int * topSideBearing)} */
    public static void stbtt_GetGlyphVMetrics(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int glyph_index, @Nullable @NativeType("int *") IntBuffer advanceHeight, @Nullable @NativeType("int *") IntBuffer topSideBearing) {
        if (CHECKS) {
            checkSafe(advanceHeight, 1);
            checkSafe(topSideBearing, 1);
        }
        $.GetGlyphVMetrics(info.address(), glyph_index, memAddressSafe(advanceHeight), memAddressSafe(topSideBearing));
    }

    // --- [ stbtt_GetGlyphKernAdvance ] ---

    /** {@code int stbtt_GetGlyphKernAdvance(stbtt_fontinfo const * info, int glyph1, int glyph2)} */
    public static int stbtt_GetGlyphKernAdvance(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int glyph1, int glyph2) {
        return $.GetGlyphKernAdvance(info.address(), glyph1, glyph2);
    }

    // --- [ stbtt_GetGlyphBox ] ---

    /** {@code int stbtt_GetGlyphBox(stbtt_fontinfo const * info, int glyph_index, int * x0, int * y0, int * x1, int * y1)} */
    public static @NativeType("int") boolean stbtt_GetGlyphBox(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int glyph_index, @Nullable @NativeType("int *") IntBuffer x0, @Nullable @NativeType("int *") IntBuffer y0, @Nullable @NativeType("int *") IntBuffer x1, @Nullable @NativeType("int *") IntBuffer y1) {
        if (CHECKS) {
            checkSafe(x0, 1);
            checkSafe(y0, 1);
            checkSafe(x1, 1);
            checkSafe(y1, 1);
        }
        return $.GetGlyphBox(info.address(), glyph_index, memAddressSafe(x0), memAddressSafe(y0), memAddressSafe(x1), memAddressSafe(y1));
    }

    // --- [ stbtt_GetKerningTableLength ] ---

    /** {@code int stbtt_GetKerningTableLength(stbtt_fontinfo const * info)} */
    public static int stbtt_GetKerningTableLength(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info) {
        return $.GetKerningTableLength(info.address());
    }

    // --- [ stbtt_GetKerningTable ] ---

    /** {@code int stbtt_GetKerningTable(stbtt_fontinfo const * info, stbtt_kerningentry * table, int table_length)} */
    public static int stbtt_GetKerningTable(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("stbtt_kerningentry *") STBTTKerningentry.Buffer table) {
        return $.GetKerningTable(info.address(), table.address(), table.remaining());
    }

    // --- [ stbtt_IsGlyphEmpty ] ---

    /** {@code int stbtt_IsGlyphEmpty(stbtt_fontinfo const * info, int glyph_index)} */
    public static @NativeType("int") boolean stbtt_IsGlyphEmpty(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int glyph_index) {
        return $.IsGlyphEmpty(info.address(), glyph_index);
    }

    // --- [ stbtt_GetCodepointShape ] ---

    /** {@code int stbtt_GetCodepointShape(stbtt_fontinfo const * info, int unicode_codepoint, stbtt_vertex ** vertices)} */
    public static int stbtt_GetCodepointShape(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int unicode_codepoint, @NativeType("stbtt_vertex **") PointerBuffer vertices) {
        if (CHECKS) {
            check(vertices, 1);
        }
        return $.GetCodepointShape(info.address(), unicode_codepoint, memAddress(vertices));
    }

    /** {@code int stbtt_GetCodepointShape(stbtt_fontinfo const * info, int unicode_codepoint, stbtt_vertex ** vertices)} */
    public static @NativeType("int") STBTTVertex.@Nullable Buffer stbtt_GetCodepointShape(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int unicode_codepoint) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var vertices = stack.pointers(NULL);
            var __result = $.GetCodepointShape(info.address(), unicode_codepoint, memAddress(vertices));
            return STBTTVertex.createSafe(vertices.get(0), __result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbtt_GetGlyphShape ] ---

    /** {@code int stbtt_GetGlyphShape(stbtt_fontinfo const * info, int glyph_index, stbtt_vertex ** vertices)} */
    public static int stbtt_GetGlyphShape(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int glyph_index, @NativeType("stbtt_vertex **") PointerBuffer vertices) {
        if (CHECKS) {
            check(vertices, 1);
        }
        return $.GetGlyphShape(info.address(), glyph_index, memAddress(vertices));
    }

    /** {@code int stbtt_GetGlyphShape(stbtt_fontinfo const * info, int glyph_index, stbtt_vertex ** vertices)} */
    public static @NativeType("int") STBTTVertex.@Nullable Buffer stbtt_GetGlyphShape(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int glyph_index) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var vertices = stack.pointers(NULL);
            var __result = $.GetGlyphShape(info.address(), glyph_index, memAddress(vertices));
            return STBTTVertex.createSafe(vertices.get(0), __result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbtt_FreeShape ] ---

    /** {@code void stbtt_FreeShape(stbtt_fontinfo const * info, stbtt_vertex * vertices)} */
    public static void stbtt_FreeShape(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("stbtt_vertex *") STBTTVertex.Buffer vertices) {
        if (CHECKS) {
            check(vertices, 1);
        }
        $.FreeShape(info.address(), vertices.address());
    }

    // --- [ stbtt_FindSVGDoc ] ---

    /** {@code unsigned char * stbtt_FindSVGDoc(stbtt_fontinfo const * info, int gl)} */
    public static @NativeType("unsigned char *") long stbtt_FindSVGDoc(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int gl) {
        return $.FindSVGDoc(info.address(), gl);
    }

    // --- [ stbtt_GetCodepointSVG ] ---

    /** {@code int stbtt_GetCodepointSVG(stbtt_fontinfo const * info, int unicode_codepoint, char const ** svg)} */
    public static int stbtt_GetCodepointSVG(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int unicode_codepoint, @NativeType("char const **") PointerBuffer svg) {
        if (CHECKS) {
            check(svg, 1);
        }
        return $.GetCodepointSVG(info.address(), unicode_codepoint, memAddress(svg));
    }

    // --- [ stbtt_GetGlyphSVG ] ---

    /** {@code int stbtt_GetGlyphSVG(stbtt_fontinfo const * info, int gl, char const ** svg)} */
    public static int stbtt_GetGlyphSVG(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, int gl, @NativeType("char const **") PointerBuffer svg) {
        if (CHECKS) {
            check(svg, 1);
        }
        return $.GetGlyphSVG(info.address(), gl, memAddress(svg));
    }

    // --- [ stbtt_FreeBitmap ] ---

    /** {@code void stbtt_FreeBitmap(unsigned char * bitmap, void * userdata)} */
    public static void stbtt_FreeBitmap(@NativeType("unsigned char *") ByteBuffer bitmap, @NativeType("void *") long userdata) {
        $.FreeBitmap(memAddress(bitmap), userdata);
    }

    /** {@code void stbtt_FreeBitmap(unsigned char * bitmap, void * userdata)} */
    public static void stbtt_FreeBitmap(@NativeType("unsigned char *") ByteBuffer bitmap) {
        $.FreeBitmap(memAddress(bitmap), NULL);
    }

    // --- [ stbtt_GetCodepointBitmap ] ---

    /** {@code unsigned char * stbtt_GetCodepointBitmap(stbtt_fontinfo const * info, float scale_x, float scale_y, int codepoint, int * width, int * height, int * xoff, int * yoff)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbtt_GetCodepointBitmap(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, float scale_x, float scale_y, int codepoint, @NativeType("int *") IntBuffer width, @NativeType("int *") IntBuffer height, @Nullable @NativeType("int *") IntBuffer xoff, @Nullable @NativeType("int *") IntBuffer yoff) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
            checkSafe(xoff, 1);
            checkSafe(yoff, 1);
        }
        var __result = $.GetCodepointBitmap(info.address(), scale_x, scale_y, codepoint, memAddress(width), memAddress(height), memAddressSafe(xoff), memAddressSafe(yoff));
        return memByteBufferSafe(__result, width.get(width.position()) * height.get(height.position()));
    }

    // --- [ stbtt_GetCodepointBitmapSubpixel ] ---

    /** {@code unsigned char * stbtt_GetCodepointBitmapSubpixel(stbtt_fontinfo const * info, float scale_x, float scale_y, float shift_x, float shift_y, int codepoint, int * width, int * height, int * xoff, int * yoff)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbtt_GetCodepointBitmapSubpixel(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, float scale_x, float scale_y, float shift_x, float shift_y, int codepoint, @NativeType("int *") IntBuffer width, @NativeType("int *") IntBuffer height, @Nullable @NativeType("int *") IntBuffer xoff, @Nullable @NativeType("int *") IntBuffer yoff) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
            checkSafe(xoff, 1);
            checkSafe(yoff, 1);
        }
        var __result = $.GetCodepointBitmapSubpixel(info.address(), scale_x, scale_y, shift_x, shift_y, codepoint, memAddress(width), memAddress(height), memAddressSafe(xoff), memAddressSafe(yoff));
        return memByteBufferSafe(__result, width.get(width.position()) * height.get(height.position()));
    }

    // --- [ stbtt_MakeCodepointBitmap ] ---

    /** {@code void stbtt_MakeCodepointBitmap(stbtt_fontinfo const * info, unsigned char * output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int codepoint)} */
    public static void stbtt_MakeCodepointBitmap(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("unsigned char *") ByteBuffer output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int codepoint) {
        if (CHECKS) {
            check(output, (out_stride != 0 ? out_stride : out_w) * out_h);
        }
        $.MakeCodepointBitmap(info.address(), memAddress(output), out_w, out_h, out_stride, scale_x, scale_y, codepoint);
    }

    // --- [ stbtt_MakeCodepointBitmapSubpixel ] ---

    /** {@code void stbtt_MakeCodepointBitmapSubpixel(stbtt_fontinfo const * info, unsigned char * output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int codepoint)} */
    public static void stbtt_MakeCodepointBitmapSubpixel(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("unsigned char *") ByteBuffer output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int codepoint) {
        if (CHECKS) {
            check(output, (out_stride != 0 ? out_stride : out_w) * out_h);
        }
        $.MakeCodepointBitmapSubpixel(info.address(), memAddress(output), out_w, out_h, out_stride, scale_x, scale_y, shift_x, shift_y, codepoint);
    }

    // --- [ stbtt_MakeCodepointBitmapSubpixelPrefilter ] ---

    /** {@code void stbtt_MakeCodepointBitmapSubpixelPrefilter(stbtt_fontinfo const * info, unsigned char * output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, float * sub_x, float * sub_y, int codepoint)} */
    public static void stbtt_MakeCodepointBitmapSubpixelPrefilter(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("unsigned char *") ByteBuffer output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, @NativeType("float *") FloatBuffer sub_x, @NativeType("float *") FloatBuffer sub_y, int codepoint) {
        if (CHECKS) {
            check(output, (out_stride != 0 ? out_stride : out_w) * out_h);
            check(sub_x, 1);
            check(sub_y, 1);
        }
        $.MakeCodepointBitmapSubpixelPrefilter(info.address(), memAddress(output), out_w, out_h, out_stride, scale_x, scale_y, shift_x, shift_y, oversample_x, oversample_y, memAddress(sub_x), memAddress(sub_y), codepoint);
    }

    // --- [ stbtt_GetCodepointBitmapBox ] ---

    /** {@code void stbtt_GetCodepointBitmapBox(stbtt_fontinfo const * font, int codepoint, float scale_x, float scale_y, int * ix0, int * iy0, int * ix1, int * iy1)} */
    public static void stbtt_GetCodepointBitmapBox(@NativeType("stbtt_fontinfo const *") STBTTFontinfo font, int codepoint, float scale_x, float scale_y, @Nullable @NativeType("int *") IntBuffer ix0, @Nullable @NativeType("int *") IntBuffer iy0, @Nullable @NativeType("int *") IntBuffer ix1, @Nullable @NativeType("int *") IntBuffer iy1) {
        if (CHECKS) {
            checkSafe(ix0, 1);
            checkSafe(iy0, 1);
            checkSafe(ix1, 1);
            checkSafe(iy1, 1);
        }
        $.GetCodepointBitmapBox(font.address(), codepoint, scale_x, scale_y, memAddressSafe(ix0), memAddressSafe(iy0), memAddressSafe(ix1), memAddressSafe(iy1));
    }

    // --- [ stbtt_GetCodepointBitmapBoxSubpixel ] ---

    /** {@code void stbtt_GetCodepointBitmapBoxSubpixel(stbtt_fontinfo const * font, int codepoint, float scale_x, float scale_y, float shift_x, float shift_y, int * ix0, int * iy0, int * ix1, int * iy1)} */
    public static void stbtt_GetCodepointBitmapBoxSubpixel(@NativeType("stbtt_fontinfo const *") STBTTFontinfo font, int codepoint, float scale_x, float scale_y, float shift_x, float shift_y, @Nullable @NativeType("int *") IntBuffer ix0, @Nullable @NativeType("int *") IntBuffer iy0, @Nullable @NativeType("int *") IntBuffer ix1, @Nullable @NativeType("int *") IntBuffer iy1) {
        if (CHECKS) {
            checkSafe(ix0, 1);
            checkSafe(iy0, 1);
            checkSafe(ix1, 1);
            checkSafe(iy1, 1);
        }
        $.GetCodepointBitmapBoxSubpixel(font.address(), codepoint, scale_x, scale_y, shift_x, shift_y, memAddressSafe(ix0), memAddressSafe(iy0), memAddressSafe(ix1), memAddressSafe(iy1));
    }

    // --- [ stbtt_GetGlyphBitmap ] ---

    /** {@code unsigned char * stbtt_GetGlyphBitmap(stbtt_fontinfo const * info, float scale_x, float scale_y, int glyph, int * width, int * height, int * xoff, int * yoff)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbtt_GetGlyphBitmap(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, float scale_x, float scale_y, int glyph, @NativeType("int *") IntBuffer width, @NativeType("int *") IntBuffer height, @Nullable @NativeType("int *") IntBuffer xoff, @Nullable @NativeType("int *") IntBuffer yoff) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
            checkSafe(xoff, 1);
            checkSafe(yoff, 1);
        }
        var __result = $.GetGlyphBitmap(info.address(), scale_x, scale_y, glyph, memAddress(width), memAddress(height), memAddressSafe(xoff), memAddressSafe(yoff));
        return memByteBufferSafe(__result, width.get(width.position()) * height.get(height.position()));
    }

    // --- [ stbtt_GetGlyphBitmapSubpixel ] ---

    /** {@code unsigned char * stbtt_GetGlyphBitmapSubpixel(stbtt_fontinfo const * info, float scale_x, float scale_y, float shift_x, float shift_y, int glyph, int * width, int * height, int * xoff, int * yoff)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbtt_GetGlyphBitmapSubpixel(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, float scale_x, float scale_y, float shift_x, float shift_y, int glyph, @NativeType("int *") IntBuffer width, @NativeType("int *") IntBuffer height, @Nullable @NativeType("int *") IntBuffer xoff, @Nullable @NativeType("int *") IntBuffer yoff) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
            checkSafe(xoff, 1);
            checkSafe(yoff, 1);
        }
        var __result = $.GetGlyphBitmapSubpixel(info.address(), scale_x, scale_y, shift_x, shift_y, glyph, memAddress(width), memAddress(height), memAddressSafe(xoff), memAddressSafe(yoff));
        return memByteBufferSafe(__result, width.get(width.position()) * height.get(height.position()));
    }

    // --- [ stbtt_MakeGlyphBitmap ] ---

    /** {@code void stbtt_MakeGlyphBitmap(stbtt_fontinfo const * info, unsigned char * output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int glyph)} */
    public static void stbtt_MakeGlyphBitmap(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("unsigned char *") ByteBuffer output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int glyph) {
        if (CHECKS) {
            check(output, (out_stride != 0 ? out_stride : out_w) * out_h);
        }
        $.MakeGlyphBitmap(info.address(), memAddress(output), out_w, out_h, out_stride, scale_x, scale_y, glyph);
    }

    // --- [ stbtt_MakeGlyphBitmapSubpixel ] ---

    /** {@code void stbtt_MakeGlyphBitmapSubpixel(stbtt_fontinfo const * info, unsigned char * output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int glyph)} */
    public static void stbtt_MakeGlyphBitmapSubpixel(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("unsigned char *") ByteBuffer output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int glyph) {
        if (CHECKS) {
            check(output, (out_stride != 0 ? out_stride : out_w) * out_h);
        }
        $.MakeGlyphBitmapSubpixel(info.address(), memAddress(output), out_w, out_h, out_stride, scale_x, scale_y, shift_x, shift_y, glyph);
    }

    // --- [ stbtt_MakeGlyphBitmapSubpixelPrefilter ] ---

    /** {@code void stbtt_MakeGlyphBitmapSubpixelPrefilter(stbtt_fontinfo const * info, unsigned char * output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, float * sub_x, float * sub_y, int glyph)} */
    public static void stbtt_MakeGlyphBitmapSubpixelPrefilter(@NativeType("stbtt_fontinfo const *") STBTTFontinfo info, @NativeType("unsigned char *") ByteBuffer output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, @NativeType("float *") FloatBuffer sub_x, @NativeType("float *") FloatBuffer sub_y, int glyph) {
        if (CHECKS) {
            check(output, (out_stride != 0 ? out_stride : out_w) * out_h);
            check(sub_x, 1);
            check(sub_y, 1);
        }
        $.MakeGlyphBitmapSubpixelPrefilter(info.address(), memAddress(output), out_w, out_h, out_stride, scale_x, scale_y, shift_x, shift_y, oversample_x, oversample_y, memAddress(sub_x), memAddress(sub_y), glyph);
    }

    // --- [ stbtt_GetGlyphBitmapBox ] ---

    /** {@code void stbtt_GetGlyphBitmapBox(stbtt_fontinfo const * font, int glyph, float scale_x, float scale_y, int * ix0, int * iy0, int * ix1, int * iy1)} */
    public static void stbtt_GetGlyphBitmapBox(@NativeType("stbtt_fontinfo const *") STBTTFontinfo font, int glyph, float scale_x, float scale_y, @Nullable @NativeType("int *") IntBuffer ix0, @Nullable @NativeType("int *") IntBuffer iy0, @Nullable @NativeType("int *") IntBuffer ix1, @Nullable @NativeType("int *") IntBuffer iy1) {
        if (CHECKS) {
            checkSafe(ix0, 1);
            checkSafe(iy0, 1);
            checkSafe(ix1, 1);
            checkSafe(iy1, 1);
        }
        $.GetGlyphBitmapBox(font.address(), glyph, scale_x, scale_y, memAddressSafe(ix0), memAddressSafe(iy0), memAddressSafe(ix1), memAddressSafe(iy1));
    }

    // --- [ stbtt_GetGlyphBitmapBoxSubpixel ] ---

    /** {@code void stbtt_GetGlyphBitmapBoxSubpixel(stbtt_fontinfo const * font, int glyph, float scale_x, float scale_y, float shift_x, float shift_y, int * ix0, int * iy0, int * ix1, int * iy1)} */
    public static void stbtt_GetGlyphBitmapBoxSubpixel(@NativeType("stbtt_fontinfo const *") STBTTFontinfo font, int glyph, float scale_x, float scale_y, float shift_x, float shift_y, @Nullable @NativeType("int *") IntBuffer ix0, @Nullable @NativeType("int *") IntBuffer iy0, @Nullable @NativeType("int *") IntBuffer ix1, @Nullable @NativeType("int *") IntBuffer iy1) {
        if (CHECKS) {
            checkSafe(ix0, 1);
            checkSafe(iy0, 1);
            checkSafe(ix1, 1);
            checkSafe(iy1, 1);
        }
        $.GetGlyphBitmapBoxSubpixel(font.address(), glyph, scale_x, scale_y, shift_x, shift_y, memAddressSafe(ix0), memAddressSafe(iy0), memAddressSafe(ix1), memAddressSafe(iy1));
    }

    // --- [ stbtt_Rasterize ] ---

    /** {@code void stbtt_Rasterize(stbtt__bitmap * result, float flatness_in_pixels, stbtt_vertex * vertices, int num_verts, float scale_x, float scale_y, float shift_x, float shift_y, int x_off, int y_off, int invert, void * alloc_context)} */
    public static void stbtt_Rasterize(@NativeType("stbtt__bitmap *") STBTTBitmap result, float flatness_in_pixels, @NativeType("stbtt_vertex *") STBTTVertex.Buffer vertices, float scale_x, float scale_y, float shift_x, float shift_y, int x_off, int y_off, @NativeType("int") boolean invert) {
        $.Rasterize(result.address(), flatness_in_pixels, vertices.address(), vertices.remaining(), scale_x, scale_y, shift_x, shift_y, x_off, y_off, invert, NULL);
    }

    // --- [ stbtt_FreeSDF ] ---

    /** {@code void stbtt_FreeSDF(unsigned char * bitmap, void * userdata)} */
    public static void stbtt_FreeSDF(@NativeType("unsigned char *") ByteBuffer bitmap, @NativeType("void *") long userdata) {
        $.FreeSDF(memAddress(bitmap), userdata);
    }

    /** {@code void stbtt_FreeSDF(unsigned char * bitmap, void * userdata)} */
    public static void stbtt_FreeSDF(@NativeType("unsigned char *") ByteBuffer bitmap) {
        $.FreeSDF(memAddress(bitmap), NULL);
    }

    // --- [ stbtt_GetGlyphSDF ] ---

    /** {@code unsigned char * stbtt_GetGlyphSDF(stbtt_fontinfo const * font, float scale, int glyph, int padding, unsigned char onedge_value, float pixel_dist_scale, int * width, int * height, int * xoff, int * yoff)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbtt_GetGlyphSDF(@NativeType("stbtt_fontinfo const *") STBTTFontinfo font, float scale, int glyph, int padding, @NativeType("unsigned char") byte onedge_value, float pixel_dist_scale, @NativeType("int *") IntBuffer width, @NativeType("int *") IntBuffer height, @NativeType("int *") IntBuffer xoff, @NativeType("int *") IntBuffer yoff) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
            check(xoff, 1);
            check(yoff, 1);
        }
        var __result = $.GetGlyphSDF(font.address(), scale, glyph, padding, onedge_value, pixel_dist_scale, memAddress(width), memAddress(height), memAddress(xoff), memAddress(yoff));
        return memByteBufferSafe(__result, width.get(width.position()) * height.get(height.position()));
    }

    // --- [ stbtt_GetCodepointSDF ] ---

    /** {@code unsigned char * stbtt_GetCodepointSDF(stbtt_fontinfo const * font, float scale, int codepoint, int padding, unsigned char onedge_value, float pixel_dist_scale, int * width, int * height, int * xoff, int * yoff)} */
    public static @Nullable @NativeType("unsigned char *") ByteBuffer stbtt_GetCodepointSDF(@NativeType("stbtt_fontinfo const *") STBTTFontinfo font, float scale, int codepoint, int padding, @NativeType("unsigned char") byte onedge_value, float pixel_dist_scale, @NativeType("int *") IntBuffer width, @NativeType("int *") IntBuffer height, @NativeType("int *") IntBuffer xoff, @NativeType("int *") IntBuffer yoff) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
            check(xoff, 1);
            check(yoff, 1);
        }
        var __result = $.GetCodepointSDF(font.address(), scale, codepoint, padding, onedge_value, pixel_dist_scale, memAddress(width), memAddress(height), memAddress(xoff), memAddress(yoff));
        return memByteBufferSafe(__result, width.get(width.position()) * height.get(height.position()));
    }

    // --- [ stbtt_FindMatchingFont ] ---

    /** {@code int stbtt_FindMatchingFont(unsigned char const * fontdata, char const * name, int flags)} */
    public static int stbtt_FindMatchingFont(@NativeType("unsigned char const *") ByteBuffer fontdata, @NativeType("char const *") ByteBuffer name, int flags) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.FindMatchingFont(memAddress(fontdata), memAddress(name), flags);
    }

    /** {@code int stbtt_FindMatchingFont(unsigned char const * fontdata, char const * name, int flags)} */
    public static int stbtt_FindMatchingFont(@NativeType("unsigned char const *") ByteBuffer fontdata, @NativeType("char const *") CharSequence name, int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.FindMatchingFont(memAddress(fontdata), nameEncoded, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbtt_CompareUTF8toUTF16_bigendian ] ---

    /** {@code int stbtt_CompareUTF8toUTF16_bigendian(char const * s1, int len1, char const * s2, int len2)} */
    public static @NativeType("int") boolean stbtt_CompareUTF8toUTF16_bigendian(@NativeType("char const *") ByteBuffer s1, @NativeType("char const *") ByteBuffer s2) {
        return $.CompareUTF8toUTF16_bigendian(memAddress(s1), s1.remaining(), memAddress(s2), s2.remaining());
    }

    // --- [ stbtt_GetFontNameString ] ---

    /** {@code char const * stbtt_GetFontNameString(stbtt_fontinfo const * font, int * length, int platformID, int encodingID, int languageID, int nameID)} */
    public static @Nullable @NativeType("char const *") ByteBuffer stbtt_GetFontNameString(@NativeType("stbtt_fontinfo const *") STBTTFontinfo font, int platformID, int encodingID, int languageID, int nameID) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var length = stack.callocInt(1);
        try {
            var __result = $.GetFontNameString(font.address(), memAddress(length), platformID, encodingID, languageID, nameID);
            return memByteBufferSafe(__result, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stbtt_GetFontNameDefault ] ---

    /** {@code int stbtt_GetFontNameDefault(stbtt_fontinfo const * font, char * output_buffer, size_t output_buffer_len)} */
    public static int stbtt_GetFontNameDefault(@NativeType("stbtt_fontinfo const *") STBTTFontinfo font, @Nullable @NativeType("char *") ByteBuffer output_buffer) {
        if (CHECKS) {
            checkSafe(output_buffer, 1);
        }
        return $.GetFontNameDefault(font.address(), memAddressSafe(output_buffer), (long)remainingSafe(output_buffer));
    }

}