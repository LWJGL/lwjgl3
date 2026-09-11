/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.spng;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SPNG {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary SPNG = Library.loadNative(SPNG.class, "org.lwjgl.spng", Configuration.SPNG_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_spng")), true);

    static { apiSetupAllocator(SPNG); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(SPNG, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("spng_")
    public interface Binding {
        @FFMPointer long ctx_new(int flags);
        @FFMPointer long ctx_new2(@FFMPointer long alloc, int flags);
        void ctx_free(@FFMPointer long ctx);
        int set_png_buffer(@FFMPointer long ctx, @FFMPointer long buf, long size);
        int set_png_stream(@FFMPointer long ctx, @FFMPointer long rw_func, @FFMNullable @FFMPointer long user);
        @FFMPointer long get_png_buffer(@FFMPointer long ctx, @FFMPointer long len, @FFMPointer long error);
        int set_image_limits(@FFMPointer long ctx, @FFMUnsigned int width, @FFMUnsigned int height);
        int get_image_limits(@FFMPointer long ctx, @FFMPointer long width, @FFMPointer long height);
        int set_chunk_limits(@FFMPointer long ctx, long chunk_size, long cache_size);
        int get_chunk_limits(@FFMPointer long ctx, @FFMPointer long chunk_size, @FFMPointer long cache_size);
        int set_crc_action(@FFMPointer long ctx, int critical, int ancillary);
        int set_option(@FFMPointer long ctx, @FFMUnsigned int option, int value);
        int get_option(@FFMPointer long ctx, @FFMUnsigned int option, @FFMPointer long value);
        int decoded_image_size(@FFMPointer long ctx, int fmt, @FFMPointer long len);
        int decode_image(@FFMPointer long ctx, @FFMPointer long out, long len, int fmt, int flags);
        int decode_scanline(@FFMPointer long ctx, @FFMPointer long out, long len);
        int decode_row(@FFMPointer long ctx, @FFMPointer long out, long len);
        int decode_chunks(@FFMPointer long ctx);
        int get_row_info(@FFMPointer long ctx, @FFMPointer long row_info);
        int encode_image(@FFMPointer long ctx, @FFMPointer long img, long len, int fmt, int flags);
        int encode_scanline(@FFMPointer long ctx, @FFMPointer long scanline, long len);
        int encode_row(@FFMPointer long ctx, @FFMPointer long row, long len);
        int encode_chunks(@FFMPointer long ctx);
        int get_ihdr(@FFMPointer long ctx, @FFMPointer long ihdr);
        int get_plte(@FFMPointer long ctx, @FFMPointer long plte);
        int get_trns(@FFMPointer long ctx, @FFMPointer long trns);
        int get_chrm(@FFMPointer long ctx, @FFMPointer long chrm);
        int get_chrm_int(@FFMPointer long ctx, @FFMPointer long chrm_int);
        int get_gama(@FFMPointer long ctx, @FFMPointer long gamma);
        int get_gama_int(@FFMPointer long ctx, @FFMPointer long gama_int);
        int get_iccp(@FFMPointer long ctx, @FFMPointer long iccp);
        int get_sbit(@FFMPointer long ctx, @FFMPointer long sbit);
        int get_srgb(@FFMPointer long ctx, @FFMPointer long rendering_intent);
        int get_text(@FFMPointer long ctx, @FFMPointer long text, @FFMPointer long n_text);
        int get_bkgd(@FFMPointer long ctx, @FFMPointer long bkgd);
        int get_hist(@FFMPointer long ctx, @FFMPointer long hist);
        int get_phys(@FFMPointer long ctx, @FFMPointer long phys);
        int get_splt(@FFMPointer long ctx, @FFMPointer long splt, @FFMPointer long n_splt);
        int get_time(@FFMPointer long ctx, @FFMPointer long time);
        int get_unknown_chunks(@FFMPointer long ctx, @FFMPointer long chunks, @FFMPointer long n_chunks);
        int get_offs(@FFMPointer long ctx, @FFMPointer long offs);
        int get_exif(@FFMPointer long ctx, @FFMPointer long exif);
        int set_ihdr(@FFMPointer long ctx, @FFMPointer long ihdr);
        int set_plte(@FFMPointer long ctx, @FFMPointer long plte);
        int set_trns(@FFMPointer long ctx, @FFMPointer long trns);
        int set_chrm(@FFMPointer long ctx, @FFMPointer long chrm);
        int set_chrm_int(@FFMPointer long ctx, @FFMPointer long chrm_int);
        int set_gama(@FFMPointer long ctx, double gamma);
        int set_gama_int(@FFMPointer long ctx, @FFMUnsigned int gamma);
        int set_iccp(@FFMPointer long ctx, @FFMPointer long iccp);
        int set_sbit(@FFMPointer long ctx, @FFMPointer long sbit);
        int set_srgb(@FFMPointer long ctx, @FFMUnsigned byte rendering_intent);
        int set_text(@FFMPointer long ctx, @FFMPointer long text, @FFMUnsigned int n_text);
        int set_bkgd(@FFMPointer long ctx, @FFMPointer long bkgd);
        int set_hist(@FFMPointer long ctx, @FFMPointer long hist);
        int set_phys(@FFMPointer long ctx, @FFMPointer long phys);
        int set_splt(@FFMPointer long ctx, @FFMPointer long splt, @FFMUnsigned int n_splt);
        int set_time(@FFMPointer long ctx, @FFMPointer long time);
        int set_unknown_chunks(@FFMPointer long ctx, @FFMPointer long chunks, @FFMUnsigned int n_chunks);
        int set_offs(@FFMPointer long ctx, @FFMPointer long offs);
        int set_exif(@FFMPointer long ctx, @FFMPointer long exif);
        @FFMPointer long strerror(int err);
        @FFMPointer long version_string();
    }

    /** Returns the spng {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return SPNG;
    }

    public static final int
        SPNG_VERSION_MAJOR = 0,
        SPNG_VERSION_MINOR = 7,
        SPNG_VERSION_PATCH = 4;

    public static final int
        SPNG_IO_ERROR                 = -2,
        SPNG_IO_EOF                   = -1,
        SPNG_OK                       = 0,
        SPNG_EINVAL                   = 1,
        SPNG_EMEM                     = 2,
        SPNG_EOVERFLOW                = 3,
        SPNG_ESIGNATURE               = 4,
        SPNG_EWIDTH                   = 5,
        SPNG_EHEIGHT                  = 6,
        SPNG_EUSER_WIDTH              = 7,
        SPNG_EUSER_HEIGHT             = 8,
        SPNG_EBIT_DEPTH               = 9,
        SPNG_ECOLOR_TYPE              = 10,
        SPNG_ECOMPRESSION_METHOD      = 11,
        SPNG_EFILTER_METHOD           = 12,
        SPNG_EINTERLACE_METHOD        = 13,
        SPNG_EIHDR_SIZE               = 14,
        SPNG_ENOIHDR                  = 15,
        SPNG_ECHUNK_POS               = 16,
        SPNG_ECHUNK_SIZE              = 17,
        SPNG_ECHUNK_CRC               = 18,
        SPNG_ECHUNK_TYPE              = 19,
        SPNG_ECHUNK_UNKNOWN_CRITICAL  = 20,
        SPNG_EDUP_PLTE                = 21,
        SPNG_EDUP_CHRM                = 22,
        SPNG_EDUP_GAMA                = 23,
        SPNG_EDUP_ICCP                = 24,
        SPNG_EDUP_SBIT                = 25,
        SPNG_EDUP_SRGB                = 26,
        SPNG_EDUP_BKGD                = 27,
        SPNG_EDUP_HIST                = 28,
        SPNG_EDUP_TRNS                = 29,
        SPNG_EDUP_PHYS                = 30,
        SPNG_EDUP_TIME                = 31,
        SPNG_EDUP_OFFS                = 32,
        SPNG_EDUP_EXIF                = 33,
        SPNG_ECHRM                    = 34,
        SPNG_EPLTE_IDX                = 35,
        SPNG_ETRNS_COLOR_TYPE         = 36,
        SPNG_ETRNS_NO_PLTE            = 37,
        SPNG_EGAMA                    = 38,
        SPNG_EICCP_NAME               = 39,
        SPNG_EICCP_COMPRESSION_METHOD = 40,
        SPNG_ESBIT                    = 41,
        SPNG_ESRGB                    = 42,
        SPNG_ETEXT                    = 43,
        SPNG_ETEXT_KEYWORD            = 44,
        SPNG_EZTXT                    = 45,
        SPNG_EZTXT_COMPRESSION_METHOD = 46,
        SPNG_EITXT                    = 47,
        SPNG_EITXT_COMPRESSION_FLAG   = 48,
        SPNG_EITXT_COMPRESSION_METHOD = 49,
        SPNG_EITXT_LANG_TAG           = 50,
        SPNG_EITXT_TRANSLATED_KEY     = 51,
        SPNG_EBKGD_NO_PLTE            = 52,
        SPNG_EBKGD_PLTE_IDX           = 53,
        SPNG_EHIST_NO_PLTE            = 54,
        SPNG_EPHYS                    = 55,
        SPNG_ESPLT_NAME               = 56,
        SPNG_ESPLT_DUP_NAME           = 57,
        SPNG_ESPLT_DEPTH              = 58,
        SPNG_ETIME                    = 59,
        SPNG_EOFFS                    = 60,
        SPNG_EEXIF                    = 61,
        SPNG_EIDAT_TOO_SHORT          = 62,
        SPNG_EIDAT_STREAM             = 63,
        SPNG_EZLIB                    = 64,
        SPNG_EFILTER                  = 65,
        SPNG_EBUFSIZ                  = 66,
        SPNG_EIO                      = 67,
        SPNG_EOF                      = 68,
        SPNG_EBUF_SET                 = 69,
        SPNG_EBADSTATE                = 70,
        SPNG_EFMT                     = 71,
        SPNG_EFLAGS                   = 72,
        SPNG_ECHUNKAVAIL              = 73,
        SPNG_ENCODE_ONLY              = 74,
        SPNG_EOI                      = 75,
        SPNG_ENOPLTE                  = 76,
        SPNG_ECHUNK_LIMITS            = 77,
        SPNG_EZLIB_INIT               = 78,
        SPNG_ECHUNK_STDLEN            = 79,
        SPNG_EINTERNAL                = 80,
        SPNG_ECTXTYPE                 = 81,
        SPNG_ENOSRC                   = 82,
        SPNG_ENODST                   = 83,
        SPNG_EOPSTATE                 = 84,
        SPNG_ENOTFINAL                = 85;

    public static final int
        SPNG_TEXT = 1,
        SPNG_ZTXT = 2,
        SPNG_ITXT = 3;

    public static final int
        SPNG_COLOR_TYPE_GRAYSCALE       = 0,
        SPNG_COLOR_TYPE_TRUECOLOR       = 2,
        SPNG_COLOR_TYPE_INDEXED         = 3,
        SPNG_COLOR_TYPE_GRAYSCALE_ALPHA = 4,
        SPNG_COLOR_TYPE_TRUECOLOR_ALPHA = 6;

    public static final int
        SPNG_FILTER_NONE    = 0,
        SPNG_FILTER_SUB     = 1,
        SPNG_FILTER_UP      = 2,
        SPNG_FILTER_AVERAGE = 3,
        SPNG_FILTER_PAETH   = 4;

    public static final int
        SPNG_DISABLE_FILTERING   = 0,
        SPNG_FILTER_CHOICE_NONE  = 8,
        SPNG_FILTER_CHOICE_SUB   = 16,
        SPNG_FILTER_CHOICE_UP    = 32,
        SPNG_FILTER_CHOICE_AVG   = 64,
        SPNG_FILTER_CHOICE_PAETH = 128,
        SPNG_FILTER_CHOICE_ALL   = (8|16|32|64|128);

    public static final int
        SPNG_INTERLACE_NONE  = 0,
        SPNG_INTERLACE_ADAM7 = 1;

    public static final int
        SPNG_FMT_RGBA8  = 1,
        SPNG_FMT_RGBA16 = 2,
        SPNG_FMT_RGB8   = 4,
        SPNG_FMT_GA8    = 16,
        SPNG_FMT_GA16   = 32,
        SPNG_FMT_G8     = 64,
        SPNG_FMT_PNG    = 256,
        SPNG_FMT_RAW    = 512;

    public static final int
        SPNG_CTX_IGNORE_ADLER32 = 1,
        SPNG_CTX_ENCODER        = 2;

    public static final int
        SPNG_DECODE_USE_TRNS    = 1,
        SPNG_DECODE_USE_GAMA    = 2,
        SPNG_DECODE_USE_SBIT    = 8,
        SPNG_DECODE_TRNS        = 1,
        SPNG_DECODE_GAMMA       = 2,
        SPNG_DECODE_PROGRESSIVE = 256;

    public static final int
        SPNG_CRC_ERROR   = 0,
        SPNG_CRC_DISCARD = 1,
        SPNG_CRC_USE     = 2;

    public static final int
        SPNG_ENCODE_PROGRESSIVE = 1,
        SPNG_ENCODE_FINALIZE    = 2;

    public static final int
        SPNG_AFTER_IHDR = 1,
        SPNG_AFTER_PLTE = 2,
        SPNG_AFTER_IDAT = 8;

    public static final int
        SPNG_KEEP_UNKNOWN_CHUNKS       = 1,
        SPNG_IMG_COMPRESSION_LEVEL     = 2,
        SPNG_IMG_WINDOW_BITS           = 3,
        SPNG_IMG_MEM_LEVEL             = 4,
        SPNG_IMG_COMPRESSION_STRATEGY  = 5,
        SPNG_TEXT_COMPRESSION_LEVEL    = 6,
        SPNG_TEXT_WINDOW_BITS          = 7,
        SPNG_TEXT_MEM_LEVEL            = 8,
        SPNG_TEXT_COMPRESSION_STRATEGY = 9,
        SPNG_FILTER_CHOICE             = 10,
        SPNG_CHUNK_COUNT_LIMIT         = 11,
        SPNG_ENCODE_TO_BUFFER          = 12;

    protected SPNG() {
        throw new UnsupportedOperationException();
    }

    // --- [ spng_ctx_new ] ---

    /** {@code spng_ctx * spng_ctx_new(int flags)} */
    public static @NativeType("spng_ctx *") long spng_ctx_new(int flags) {
        return $.ctx_new(flags);
    }

    // --- [ spng_ctx_new2 ] ---

    /** {@code spng_ctx * spng_ctx_new2(struct spng_alloc * alloc, int flags)} */
    public static @NativeType("spng_ctx *") long spng_ctx_new2(@NativeType("struct spng_alloc *") spng_alloc alloc, int flags) {
        return $.ctx_new2(alloc.address(), flags);
    }

    // --- [ spng_ctx_free ] ---

    /** {@code void spng_ctx_free(spng_ctx * ctx)} */
    public static void spng_ctx_free(@NativeType("spng_ctx *") long ctx) {
        $.ctx_free(ctx);
    }

    // --- [ spng_set_png_buffer ] ---

    /** {@code int spng_set_png_buffer(spng_ctx * ctx, void const * buf, size_t size)} */
    public static int spng_set_png_buffer(@NativeType("spng_ctx *") long ctx, @NativeType("void const *") ByteBuffer buf) {
        return $.set_png_buffer(ctx, memAddress(buf), (long)buf.remaining());
    }

    // --- [ spng_set_png_stream ] ---

    /** {@code int spng_set_png_stream(spng_ctx * ctx, spng_rw_fn * rw_func, void * user)} */
    public static int spng_set_png_stream(@NativeType("spng_ctx *") long ctx, @NativeType("spng_rw_fn *") spng_rw_fn rw_func, @NativeType("void *") long user) {
        return $.set_png_stream(ctx, rw_func.address(), user);
    }

    // --- [ spng_get_png_buffer ] ---

    /** {@code void * spng_get_png_buffer(spng_ctx * ctx, size_t * len, int * error)} */
    public static @Nullable @NativeType("void *") ByteBuffer spng_get_png_buffer(@NativeType("spng_ctx *") long ctx, @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            check(error, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var len = stack.callocPointer(1);
        try {
            var __result = $.get_png_buffer(ctx, memAddress(len), memAddress(error));
            return memByteBufferSafe(__result, (int)len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ spng_set_image_limits ] ---

    /** {@code int spng_set_image_limits(spng_ctx * ctx, uint32_t width, uint32_t height)} */
    public static int spng_set_image_limits(@NativeType("spng_ctx *") long ctx, @NativeType("uint32_t") int width, @NativeType("uint32_t") int height) {
        return $.set_image_limits(ctx, width, height);
    }

    // --- [ spng_get_image_limits ] ---

    /** {@code int spng_get_image_limits(spng_ctx * ctx, uint32_t * width, uint32_t * height)} */
    public static int spng_get_image_limits(@NativeType("spng_ctx *") long ctx, @NativeType("uint32_t *") IntBuffer width, @NativeType("uint32_t *") IntBuffer height) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
        }
        return $.get_image_limits(ctx, memAddress(width), memAddress(height));
    }

    // --- [ spng_set_chunk_limits ] ---

    /** {@code int spng_set_chunk_limits(spng_ctx * ctx, size_t chunk_size, size_t cache_size)} */
    public static int spng_set_chunk_limits(@NativeType("spng_ctx *") long ctx, @NativeType("size_t") long chunk_size, @NativeType("size_t") long cache_size) {
        return $.set_chunk_limits(ctx, chunk_size, cache_size);
    }

    // --- [ spng_get_chunk_limits ] ---

    /** {@code int spng_get_chunk_limits(spng_ctx * ctx, size_t * chunk_size, size_t * cache_size)} */
    public static int spng_get_chunk_limits(@NativeType("spng_ctx *") long ctx, @NativeType("size_t *") PointerBuffer chunk_size, @NativeType("size_t *") PointerBuffer cache_size) {
        if (CHECKS) {
            check(chunk_size, 1);
            check(cache_size, 1);
        }
        return $.get_chunk_limits(ctx, memAddress(chunk_size), memAddress(cache_size));
    }

    // --- [ spng_set_crc_action ] ---

    /** {@code int spng_set_crc_action(spng_ctx * ctx, int critical, int ancillary)} */
    public static int spng_set_crc_action(@NativeType("spng_ctx *") long ctx, int critical, int ancillary) {
        return $.set_crc_action(ctx, critical, ancillary);
    }

    // --- [ spng_set_option ] ---

    /** {@code int spng_set_option(spng_ctx * ctx, enum spng_option option, int value)} */
    public static int spng_set_option(@NativeType("spng_ctx *") long ctx, @NativeType("enum spng_option") int option, int value) {
        return $.set_option(ctx, option, value);
    }

    // --- [ spng_get_option ] ---

    /** {@code int spng_get_option(spng_ctx * ctx, enum spng_option option, int * value)} */
    public static int spng_get_option(@NativeType("spng_ctx *") long ctx, @NativeType("enum spng_option") int option, @NativeType("int *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.get_option(ctx, option, memAddress(value));
    }

    // --- [ spng_decoded_image_size ] ---

    /** {@code int spng_decoded_image_size(spng_ctx * ctx, int fmt, size_t * len)} */
    public static int spng_decoded_image_size(@NativeType("spng_ctx *") long ctx, int fmt, @NativeType("size_t *") PointerBuffer len) {
        if (CHECKS) {
            check(len, 1);
        }
        return $.decoded_image_size(ctx, fmt, memAddress(len));
    }

    // --- [ spng_decode_image ] ---

    /** {@code int spng_decode_image(spng_ctx * ctx, void * out, size_t len, int fmt, int flags)} */
    public static int spng_decode_image(@NativeType("spng_ctx *") long ctx, @NativeType("void *") ByteBuffer out, int fmt, int flags) {
        return $.decode_image(ctx, memAddress(out), (long)out.remaining(), fmt, flags);
    }

    // --- [ spng_decode_scanline ] ---

    /** {@code int spng_decode_scanline(spng_ctx * ctx, void * out, size_t len)} */
    public static int spng_decode_scanline(@NativeType("spng_ctx *") long ctx, @NativeType("void *") ByteBuffer out) {
        return $.decode_scanline(ctx, memAddress(out), (long)out.remaining());
    }

    // --- [ spng_decode_row ] ---

    /** {@code int spng_decode_row(spng_ctx * ctx, void * out, size_t len)} */
    public static int spng_decode_row(@NativeType("spng_ctx *") long ctx, @NativeType("void *") ByteBuffer out) {
        return $.decode_row(ctx, memAddress(out), (long)out.remaining());
    }

    // --- [ spng_decode_chunks ] ---

    /** {@code int spng_decode_chunks(spng_ctx * ctx)} */
    public static int spng_decode_chunks(@NativeType("spng_ctx *") long ctx) {
        return $.decode_chunks(ctx);
    }

    // --- [ spng_get_row_info ] ---

    /** {@code int spng_get_row_info(spng_ctx * ctx, struct spng_row_info * row_info)} */
    public static int spng_get_row_info(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_row_info *") spng_row_info row_info) {
        return $.get_row_info(ctx, row_info.address());
    }

    // --- [ spng_encode_image ] ---

    /** {@code int spng_encode_image(spng_ctx * ctx, void const * img, size_t len, int fmt, int flags)} */
    public static int spng_encode_image(@NativeType("spng_ctx *") long ctx, @NativeType("void const *") ByteBuffer img, int fmt, int flags) {
        return $.encode_image(ctx, memAddress(img), (long)img.remaining(), fmt, flags);
    }

    // --- [ spng_encode_scanline ] ---

    /** {@code int spng_encode_scanline(spng_ctx * ctx, void const * scanline, size_t len)} */
    public static int spng_encode_scanline(@NativeType("spng_ctx *") long ctx, @NativeType("void const *") ByteBuffer scanline) {
        return $.encode_scanline(ctx, memAddress(scanline), (long)scanline.remaining());
    }

    // --- [ spng_encode_row ] ---

    /** {@code int spng_encode_row(spng_ctx * ctx, void const * row, size_t len)} */
    public static int spng_encode_row(@NativeType("spng_ctx *") long ctx, @NativeType("void const *") ByteBuffer row) {
        return $.encode_row(ctx, memAddress(row), (long)row.remaining());
    }

    // --- [ spng_encode_chunks ] ---

    /** {@code int spng_encode_chunks(spng_ctx * ctx)} */
    public static int spng_encode_chunks(@NativeType("spng_ctx *") long ctx) {
        return $.encode_chunks(ctx);
    }

    // --- [ spng_get_ihdr ] ---

    /** {@code int spng_get_ihdr(spng_ctx * ctx, struct spng_ihdr * ihdr)} */
    public static int spng_get_ihdr(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_ihdr *") spng_ihdr ihdr) {
        return $.get_ihdr(ctx, ihdr.address());
    }

    // --- [ spng_get_plte ] ---

    /** {@code int spng_get_plte(spng_ctx * ctx, struct spng_plte * plte)} */
    public static int spng_get_plte(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_plte *") spng_plte plte) {
        return $.get_plte(ctx, plte.address());
    }

    // --- [ spng_get_trns ] ---

    /** {@code int spng_get_trns(spng_ctx * ctx, struct spng_trns * trns)} */
    public static int spng_get_trns(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_trns *") spng_trns trns) {
        return $.get_trns(ctx, trns.address());
    }

    // --- [ spng_get_chrm ] ---

    /** {@code int spng_get_chrm(spng_ctx * ctx, struct spng_chrm * chrm)} */
    public static int spng_get_chrm(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_chrm *") spng_chrm chrm) {
        return $.get_chrm(ctx, chrm.address());
    }

    // --- [ spng_get_chrm_int ] ---

    /** {@code int spng_get_chrm_int(spng_ctx * ctx, struct spng_chrm_int * chrm_int)} */
    public static int spng_get_chrm_int(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_chrm_int *") spng_chrm_int chrm_int) {
        return $.get_chrm_int(ctx, chrm_int.address());
    }

    // --- [ spng_get_gama ] ---

    /** {@code int spng_get_gama(spng_ctx * ctx, double * gamma)} */
    public static int spng_get_gama(@NativeType("spng_ctx *") long ctx, @NativeType("double *") DoubleBuffer gamma) {
        if (CHECKS) {
            check(gamma, 1);
        }
        return $.get_gama(ctx, memAddress(gamma));
    }

    // --- [ spng_get_gama_int ] ---

    /** {@code int spng_get_gama_int(spng_ctx * ctx, uint32_t * gama_int)} */
    public static int spng_get_gama_int(@NativeType("spng_ctx *") long ctx, @NativeType("uint32_t *") IntBuffer gama_int) {
        if (CHECKS) {
            check(gama_int, 1);
        }
        return $.get_gama_int(ctx, memAddress(gama_int));
    }

    // --- [ spng_get_iccp ] ---

    /** {@code int spng_get_iccp(spng_ctx * ctx, struct spng_iccp * iccp)} */
    public static int spng_get_iccp(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_iccp *") spng_iccp iccp) {
        return $.get_iccp(ctx, iccp.address());
    }

    // --- [ spng_get_sbit ] ---

    /** {@code int spng_get_sbit(spng_ctx * ctx, struct spng_sbit * sbit)} */
    public static int spng_get_sbit(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_sbit *") spng_sbit sbit) {
        return $.get_sbit(ctx, sbit.address());
    }

    // --- [ spng_get_srgb ] ---

    /** {@code int spng_get_srgb(spng_ctx * ctx, uint8_t * rendering_intent)} */
    public static int spng_get_srgb(@NativeType("spng_ctx *") long ctx, @NativeType("uint8_t *") ByteBuffer rendering_intent) {
        if (CHECKS) {
            check(rendering_intent, 1);
        }
        return $.get_srgb(ctx, memAddress(rendering_intent));
    }

    // --- [ spng_get_text ] ---

    /** {@code int spng_get_text(spng_ctx * ctx, struct spng_text * text, uint32_t * n_text)} */
    public static int spng_get_text(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_text *") spng_text text, @NativeType("uint32_t *") IntBuffer n_text) {
        if (CHECKS) {
            check(n_text, 1);
        }
        return $.get_text(ctx, text.address(), memAddress(n_text));
    }

    // --- [ spng_get_bkgd ] ---

    /** {@code int spng_get_bkgd(spng_ctx * ctx, struct spng_bkgd * bkgd)} */
    public static int spng_get_bkgd(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_bkgd *") spng_bkgd bkgd) {
        return $.get_bkgd(ctx, bkgd.address());
    }

    // --- [ spng_get_hist ] ---

    /** {@code int spng_get_hist(spng_ctx * ctx, struct spng_hist * hist)} */
    public static int spng_get_hist(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_hist *") spng_hist hist) {
        return $.get_hist(ctx, hist.address());
    }

    // --- [ spng_get_phys ] ---

    /** {@code int spng_get_phys(spng_ctx * ctx, struct spng_phys * phys)} */
    public static int spng_get_phys(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_phys *") spng_phys phys) {
        return $.get_phys(ctx, phys.address());
    }

    // --- [ spng_get_splt ] ---

    /** {@code int spng_get_splt(spng_ctx * ctx, struct spng_splt * splt, uint32_t * n_splt)} */
    public static int spng_get_splt(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_splt *") spng_splt splt, @NativeType("uint32_t *") IntBuffer n_splt) {
        if (CHECKS) {
            check(n_splt, 1);
        }
        return $.get_splt(ctx, splt.address(), memAddress(n_splt));
    }

    // --- [ spng_get_time ] ---

    /** {@code int spng_get_time(spng_ctx * ctx, struct spng_time * time)} */
    public static int spng_get_time(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_time *") spng_time time) {
        return $.get_time(ctx, time.address());
    }

    // --- [ spng_get_unknown_chunks ] ---

    /** {@code int spng_get_unknown_chunks(spng_ctx * ctx, struct spng_unknown_chunk * chunks, uint32_t * n_chunks)} */
    public static int spng_get_unknown_chunks(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_unknown_chunk *") spng_unknown_chunk chunks, @NativeType("uint32_t *") IntBuffer n_chunks) {
        if (CHECKS) {
            check(n_chunks, 1);
        }
        return $.get_unknown_chunks(ctx, chunks.address(), memAddress(n_chunks));
    }

    // --- [ spng_get_offs ] ---

    /** {@code int spng_get_offs(spng_ctx * ctx, struct spng_offs * offs)} */
    public static int spng_get_offs(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_offs *") spng_offs offs) {
        return $.get_offs(ctx, offs.address());
    }

    // --- [ spng_get_exif ] ---

    /** {@code int spng_get_exif(spng_ctx * ctx, struct spng_exif * exif)} */
    public static int spng_get_exif(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_exif *") spng_exif exif) {
        return $.get_exif(ctx, exif.address());
    }

    // --- [ spng_set_ihdr ] ---

    /** {@code int spng_set_ihdr(spng_ctx * ctx, struct spng_ihdr * ihdr)} */
    public static int spng_set_ihdr(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_ihdr *") spng_ihdr ihdr) {
        return $.set_ihdr(ctx, ihdr.address());
    }

    // --- [ spng_set_plte ] ---

    /** {@code int spng_set_plte(spng_ctx * ctx, struct spng_plte * plte)} */
    public static int spng_set_plte(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_plte *") spng_plte plte) {
        return $.set_plte(ctx, plte.address());
    }

    // --- [ spng_set_trns ] ---

    /** {@code int spng_set_trns(spng_ctx * ctx, struct spng_trns * trns)} */
    public static int spng_set_trns(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_trns *") spng_trns trns) {
        return $.set_trns(ctx, trns.address());
    }

    // --- [ spng_set_chrm ] ---

    /** {@code int spng_set_chrm(spng_ctx * ctx, struct spng_chrm * chrm)} */
    public static int spng_set_chrm(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_chrm *") spng_chrm chrm) {
        return $.set_chrm(ctx, chrm.address());
    }

    // --- [ spng_set_chrm_int ] ---

    /** {@code int spng_set_chrm_int(spng_ctx * ctx, struct spng_chrm_int * chrm_int)} */
    public static int spng_set_chrm_int(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_chrm_int *") spng_chrm_int chrm_int) {
        return $.set_chrm_int(ctx, chrm_int.address());
    }

    // --- [ spng_set_gama ] ---

    /** {@code int spng_set_gama(spng_ctx * ctx, double gamma)} */
    public static int spng_set_gama(@NativeType("spng_ctx *") long ctx, double gamma) {
        return $.set_gama(ctx, gamma);
    }

    // --- [ spng_set_gama_int ] ---

    /** {@code int spng_set_gama_int(spng_ctx * ctx, uint32_t gamma)} */
    public static int spng_set_gama_int(@NativeType("spng_ctx *") long ctx, @NativeType("uint32_t") int gamma) {
        return $.set_gama_int(ctx, gamma);
    }

    // --- [ spng_set_iccp ] ---

    /** {@code int spng_set_iccp(spng_ctx * ctx, struct spng_iccp * iccp)} */
    public static int spng_set_iccp(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_iccp *") spng_iccp iccp) {
        return $.set_iccp(ctx, iccp.address());
    }

    // --- [ spng_set_sbit ] ---

    /** {@code int spng_set_sbit(spng_ctx * ctx, struct spng_sbit * sbit)} */
    public static int spng_set_sbit(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_sbit *") spng_sbit sbit) {
        return $.set_sbit(ctx, sbit.address());
    }

    // --- [ spng_set_srgb ] ---

    /** {@code int spng_set_srgb(spng_ctx * ctx, uint8_t rendering_intent)} */
    public static int spng_set_srgb(@NativeType("spng_ctx *") long ctx, @NativeType("uint8_t") byte rendering_intent) {
        return $.set_srgb(ctx, rendering_intent);
    }

    // --- [ spng_set_text ] ---

    /** {@code int spng_set_text(spng_ctx * ctx, struct spng_text * text, uint32_t n_text)} */
    public static int spng_set_text(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_text *") spng_text text, @NativeType("uint32_t") int n_text) {
        return $.set_text(ctx, text.address(), n_text);
    }

    // --- [ spng_set_bkgd ] ---

    /** {@code int spng_set_bkgd(spng_ctx * ctx, struct spng_bkgd * bkgd)} */
    public static int spng_set_bkgd(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_bkgd *") spng_bkgd bkgd) {
        return $.set_bkgd(ctx, bkgd.address());
    }

    // --- [ spng_set_hist ] ---

    /** {@code int spng_set_hist(spng_ctx * ctx, struct spng_hist * hist)} */
    public static int spng_set_hist(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_hist *") spng_hist hist) {
        return $.set_hist(ctx, hist.address());
    }

    // --- [ spng_set_phys ] ---

    /** {@code int spng_set_phys(spng_ctx * ctx, struct spng_phys * phys)} */
    public static int spng_set_phys(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_phys *") spng_phys phys) {
        return $.set_phys(ctx, phys.address());
    }

    // --- [ spng_set_splt ] ---

    /** {@code int spng_set_splt(spng_ctx * ctx, struct spng_splt * splt, uint32_t n_splt)} */
    public static int spng_set_splt(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_splt *") spng_splt splt, @NativeType("uint32_t") int n_splt) {
        return $.set_splt(ctx, splt.address(), n_splt);
    }

    // --- [ spng_set_time ] ---

    /** {@code int spng_set_time(spng_ctx * ctx, struct spng_time * time)} */
    public static int spng_set_time(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_time *") spng_time time) {
        return $.set_time(ctx, time.address());
    }

    // --- [ spng_set_unknown_chunks ] ---

    /** {@code int spng_set_unknown_chunks(spng_ctx * ctx, struct spng_unknown_chunk * chunks, uint32_t n_chunks)} */
    public static int spng_set_unknown_chunks(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_unknown_chunk *") spng_unknown_chunk.Buffer chunks) {
        return $.set_unknown_chunks(ctx, chunks.address(), chunks.remaining());
    }

    // --- [ spng_set_offs ] ---

    /** {@code int spng_set_offs(spng_ctx * ctx, struct spng_offs * offs)} */
    public static int spng_set_offs(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_offs *") spng_offs offs) {
        return $.set_offs(ctx, offs.address());
    }

    // --- [ spng_set_exif ] ---

    /** {@code int spng_set_exif(spng_ctx * ctx, struct spng_exif * exif)} */
    public static int spng_set_exif(@NativeType("spng_ctx *") long ctx, @NativeType("struct spng_exif *") spng_exif exif) {
        return $.set_exif(ctx, exif.address());
    }

    // --- [ spng_strerror ] ---

    /** {@code char const * spng_strerror(int err)} */
    public static @Nullable @NativeType("char const *") String spng_strerror(int err) {
        var __result = $.strerror(err);
        return memASCIISafe(__result);
    }

    // --- [ spng_version_string ] ---

    /** {@code char const * spng_version_string(void)} */
    public static @Nullable @NativeType("char const *") String spng_version_string() {
        var __result = $.version_string();
        return memASCIISafe(__result);
    }

}