/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.opus;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.util.opus.Opus.*;

public class OpusCustom {

    public static final Binding $ = ffmGenerate(Binding.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("opus_custom_")
    public interface Binding {
        @FFMPointer long mode_create(int Fs, int frame_size, @FFMNullable @FFMPointer long error);
        void mode_destroy(@FFMPointer long mode);
        int encoder_get_size(@FFMPointer long mode, int channels);
        int encoder_init(@FFMPointer long st, @FFMPointer long mode, int channels);
        @FFMPointer long encoder_create(@FFMPointer long mode, int channels, @FFMNullable @FFMPointer long error);
        void encoder_destroy(@FFMPointer long st);
        int encode_float(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long compressed, int maxCompressedBytes);
        int encode(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long compressed, int maxCompressedBytes);
        int encode24(@FFMPointer long st, @FFMPointer long pcm, int frame_size, @FFMPointer long compressed, int maxCompressedBytes);
        int decoder_get_size(@FFMPointer long mode, int channels);
        int decoder_init(@FFMPointer long st, @FFMPointer long mode, int channels);
        @FFMPointer long decoder_create(@FFMPointer long mode, int channels, @FFMNullable @FFMPointer long error);
        void decoder_destroy(@FFMPointer long st);
        int decode_float(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size);
        int decode(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size);
        int decode24(@FFMPointer long st, @FFMNullable @FFMPointer long data, int len, @FFMPointer long pcm, int frame_size);
    }

    public static final EncoderCTL ENCODER_CTL = ffmGenerate(EncoderCTL.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("opus_custom_encoder_")
    public interface EncoderCTL extends Opus.CTL {
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, int value);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, @FFMNullable @FFMPointer long address);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, @FFMNullable @FFMPointer long address, int value);
    }

    public static final DecoderCTL DECODER_CTL = ffmGenerate(DecoderCTL.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("opus_custom_decoder_")
    public interface DecoderCTL extends Opus.CTL {
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, int value);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, @FFMNullable @FFMPointer long address);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long st, int request, @FFMNullable @FFMPointer long address, int value);
    }

    protected OpusCustom() {
        throw new UnsupportedOperationException();
    }

    // --- [ opus_custom_mode_create ] ---

    /** {@code OpusCustomMode * opus_custom_mode_create(opus_int32 Fs, int frame_size, int * error)} */
    public static @NativeType("OpusCustomMode *") long opus_custom_mode_create(@NativeType("opus_int32") int Fs, int frame_size, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.mode_create(Fs, frame_size, memAddressSafe(error));
    }

    // --- [ opus_custom_mode_destroy ] ---

    /** {@code void opus_custom_mode_destroy(OpusCustomMode * mode)} */
    public static void opus_custom_mode_destroy(@NativeType("OpusCustomMode *") long mode) {
        $.mode_destroy(mode);
    }

    // --- [ opus_custom_encoder_get_size ] ---

    /** {@code int opus_custom_encoder_get_size(OpusCustomMode const * mode, int channels)} */
    public static int opus_custom_encoder_get_size(@NativeType("OpusCustomMode const *") long mode, int channels) {
        return $.encoder_get_size(mode, channels);
    }

    // --- [ opus_custom_encoder_init ] ---

    /** {@code int opus_custom_encoder_init(OpusCustomEncoder * st, OpusCustomMode const * mode, int channels)} */
    public static int opus_custom_encoder_init(@NativeType("OpusCustomEncoder *") long st, @NativeType("OpusCustomMode const *") long mode, int channels) {
        return $.encoder_init(st, mode, channels);
    }

    // --- [ opus_custom_encoder_create ] ---

    /** {@code OpusCustomEncoder * opus_custom_encoder_create(OpusCustomMode const * mode, int channels, int * error)} */
    public static @NativeType("OpusCustomEncoder *") long opus_custom_encoder_create(@NativeType("OpusCustomMode const *") long mode, int channels, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.encoder_create(mode, channels, memAddressSafe(error));
    }

    // --- [ opus_custom_encoder_destroy ] ---

    /** {@code void opus_custom_encoder_destroy(OpusCustomEncoder * st)} */
    public static void opus_custom_encoder_destroy(@NativeType("OpusCustomEncoder *") long st) {
        $.encoder_destroy(st);
    }

    // --- [ opus_custom_encode_float ] ---

    /** {@code int opus_custom_encode_float(OpusCustomEncoder * st, float const * pcm, int frame_size, unsigned char * compressed, int maxCompressedBytes)} */
    public static int opus_custom_encode_float(@NativeType("OpusCustomEncoder *") long st, @NativeType("float const *") FloatBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer compressed) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + Pointer.POINTER_SIZE));
        }
        return $.encode_float(st, memAddress(pcm), frame_size, memAddress(compressed), compressed.remaining());
    }

    // --- [ opus_custom_encode ] ---

    /** {@code int opus_custom_encode(OpusCustomEncoder * st, opus_int16 const * pcm, int frame_size, unsigned char * compressed, int maxCompressedBytes)} */
    public static int opus_custom_encode(@NativeType("OpusCustomEncoder *") long st, @NativeType("opus_int16 const *") ShortBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer compressed) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + Pointer.POINTER_SIZE));
        }
        return $.encode(st, memAddress(pcm), frame_size, memAddress(compressed), compressed.remaining());
    }

    // --- [ opus_custom_encode24 ] ---

    /** {@code int opus_custom_encode24(OpusCustomEncoder * st, opus_int32 const * pcm, int frame_size, unsigned char * compressed, int maxCompressedBytes)} */
    public static int opus_custom_encode24(@NativeType("OpusCustomEncoder *") long st, @NativeType("opus_int32 const *") IntBuffer pcm, int frame_size, @NativeType("unsigned char *") ByteBuffer compressed) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + Pointer.POINTER_SIZE));
        }
        return $.encode24(st, memAddress(pcm), frame_size, memAddress(compressed), compressed.remaining());
    }

    // --- [ opus_custom_encoder_ctl ] ---

    /** {@code int opus_custom_encoder_ctl(OpusCustomEncoder * st, int request)} */
    public static int opus_custom_encoder_ctl(@NativeType("OpusCustomEncoder *") long st, int request) {
        return ENCODER_CTL.ctl(st, request);
    }

    // --- [ opus_custom_encoder_ctl ] ---

    /** {@code int opus_custom_encoder_ctl(OpusCustomEncoder * st, int request, int value)} */
    private static int opus_custom_encoder_ctl(@NativeType("OpusCustomEncoder *") long st, int request, int value) {
        return ENCODER_CTL.ctl(st, request, value);
    }

    // --- [ opus_custom_encoder_ctl ] ---

    /** {@code int opus_custom_encoder_ctl(OpusCustomEncoder * st, int request, void * address)} */
    private static int opus_custom_encoder_ctl(@NativeType("OpusCustomEncoder *") long st, int request, @NativeType("void *") long address) {
        return ENCODER_CTL.ctl(st, request, address);
    }

    // --- [ opus_custom_encoder_ctl ] ---

    /** {@code int opus_custom_encoder_ctl(OpusCustomEncoder * st, int request, void * address, int value)} */
    private static int opus_custom_encoder_ctl(@NativeType("OpusCustomEncoder *") long st, int request, @NativeType("void *") long address, int value) {
        return ENCODER_CTL.ctl(st, request, address, value);
    }

    // --- [ opus_custom_decoder_get_size ] ---

    /** {@code int opus_custom_decoder_get_size(OpusCustomMode const * mode, int channels)} */
    public static int opus_custom_decoder_get_size(@NativeType("OpusCustomMode const *") long mode, int channels) {
        return $.decoder_get_size(mode, channels);
    }

    // --- [ opus_custom_decoder_init ] ---

    /** {@code int opus_custom_decoder_init(OpusCustomDecoder * st, OpusCustomMode const * mode, int channels)} */
    public static int opus_custom_decoder_init(@NativeType("OpusCustomDecoder *") long st, @NativeType("OpusCustomMode const *") long mode, int channels) {
        return $.decoder_init(st, mode, channels);
    }

    // --- [ opus_custom_decoder_create ] ---

    /** {@code OpusCustomDecoder * opus_custom_decoder_create(OpusCustomMode const * mode, int channels, int * error)} */
    public static @NativeType("OpusCustomDecoder *") long opus_custom_decoder_create(@NativeType("OpusCustomMode const *") long mode, int channels, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.decoder_create(mode, channels, memAddressSafe(error));
    }

    // --- [ opus_custom_decoder_destroy ] ---

    /** {@code void opus_custom_decoder_destroy(OpusCustomDecoder * st)} */
    public static void opus_custom_decoder_destroy(@NativeType("OpusCustomDecoder *") long st) {
        $.decoder_destroy(st);
    }

    // --- [ opus_custom_decode_float ] ---

    /** {@code int opus_custom_decode_float(OpusCustomDecoder * st, unsigned char const * data, int len, float * pcm, int frame_size)} */
    public static int opus_custom_decode_float(@NativeType("OpusCustomDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("float *") FloatBuffer pcm, int frame_size) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + (Pointer.POINTER_SIZE + 4)));
        }
        return $.decode_float(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size);
    }

    // --- [ opus_custom_decode ] ---

    /** {@code int opus_custom_decode(OpusCustomDecoder * st, unsigned char const * data, int len, opus_int16 * pcm, int frame_size)} */
    public static int opus_custom_decode(@NativeType("OpusCustomDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int16 *") ShortBuffer pcm, int frame_size) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + (Pointer.POINTER_SIZE + 4)));
        }
        return $.decode(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size);
    }

    // --- [ opus_custom_decode24 ] ---

    /** {@code int opus_custom_decode24(OpusCustomDecoder * st, unsigned char const * data, int len, opus_int32 * pcm, int frame_size)} */
    public static int opus_custom_decode24(@NativeType("OpusCustomDecoder *") long st, @Nullable @NativeType("unsigned char const *") ByteBuffer data, @NativeType("opus_int32 *") IntBuffer pcm, int frame_size) {
        if (CHECKS) {
            check(pcm, frame_size * memGetInt(st + (Pointer.POINTER_SIZE + 4)));
        }
        return $.decode24(st, memAddressSafe(data), remainingSafe(data), memAddress(pcm), frame_size);
    }

    // --- [ opus_custom_decoder_ctl ] ---

    /** {@code int opus_custom_decoder_ctl(OpusCustomDecoder * st, int request)} */
    public static int opus_custom_decoder_ctl(@NativeType("OpusCustomDecoder *") long st, int request) {
        return DECODER_CTL.ctl(st, request);
    }

    // --- [ opus_custom_decoder_ctl ] ---

    /** {@code int opus_custom_decoder_ctl(OpusCustomDecoder * st, int request, int value)} */
    private static int opus_custom_decoder_ctl(@NativeType("OpusCustomDecoder *") long st, int request, int value) {
        return DECODER_CTL.ctl(st, request, value);
    }

    // --- [ opus_custom_decoder_ctl ] ---

    /** {@code int opus_custom_decoder_ctl(OpusCustomDecoder * st, int request, void * address)} */
    private static int opus_custom_decoder_ctl(@NativeType("OpusCustomDecoder *") long st, int request, @NativeType("void *") long address) {
        return DECODER_CTL.ctl(st, request, address);
    }

    // --- [ opus_custom_decoder_ctl ] ---

    /** {@code int opus_custom_decoder_ctl(OpusCustomDecoder * st, int request, void * address, int value)} */
    private static int opus_custom_decoder_ctl(@NativeType("OpusCustomDecoder *") long st, int request, @NativeType("void *") long address, int value) {
        return DECODER_CTL.ctl(st, request, address, value);
    }

    public static int opus_custom_encoder_ctl(@NativeType("OpusCustomEncoder *") long st, CTLRequest request) {
        return request.invoke(ENCODER_CTL, st);
    }

    public static int opus_custom_decoder_ctl(@NativeType("OpusCustomDecoder *") long st, CTLRequest request) {
        return request.invoke(DECODER_CTL, st);
    }

}