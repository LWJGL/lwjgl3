/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.opus;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.util.opus.Opus.*;

public class OpusEnc {

    public static final Binding $ = ffmGenerate(Binding.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("ope_")
    public interface Binding {
        @FFMPointer long comments_create();
        @FFMPointer long comments_copy(@FFMPointer long comments);
        void comments_destroy(@FFMPointer long comments);
        int comments_add(@FFMPointer long comments, @FFMPointer long tag, @FFMPointer long val);
        int comments_add_string(@FFMPointer long comments, @FFMPointer long tag_and_val);
        int comments_add_picture(@FFMPointer long comments, @FFMPointer long filename, int picture_type, @FFMNullable @FFMPointer long description);
        int comments_add_picture_from_memory(@FFMPointer long comments, @FFMPointer long ptr, long size, int picture_type, @FFMNullable @FFMPointer long description);
        @FFMPointer long encoder_create_file(@FFMPointer long path, @FFMPointer long comments, int rate, int channels, int family, @FFMNullable @FFMPointer long error);
        @FFMPointer long encoder_create_callbacks(@FFMPointer long callbacks, @FFMPointer long user_data, @FFMPointer long comments, int rate, int channels, int family, @FFMNullable @FFMPointer long error);
        @FFMPointer long encoder_create_pull(@FFMPointer long comments, int rate, int channels, int family, @FFMNullable @FFMPointer long error);
        int encoder_deferred_init_with_mapping(@FFMPointer long enc, int family, int streams, int coupled_streams, @FFMPointer long mapping);
        int encoder_write_float(@FFMPointer long enc, @FFMPointer long pcm, int samples_per_channel);
        int encoder_write(@FFMPointer long enc, @FFMPointer long pcm, int samples_per_channel);
        @FFMBooleanInt boolean encoder_get_page(@FFMPointer long enc, @FFMPointer long page, @FFMPointer long len, @FFMBooleanInt boolean flush);
        int encoder_drain(@FFMPointer long enc);
        void encoder_destroy(@FFMPointer long enc);
        int encoder_chain_current(@FFMPointer long enc, @FFMPointer long comments);
        int encoder_continue_new_file(@FFMPointer long enc, @FFMPointer long path, @FFMPointer long comments);
        int encoder_continue_new_callbacks(@FFMPointer long enc, @FFMPointer long user_data, @FFMPointer long comments);
        int encoder_flush_header(@FFMPointer long enc);
        @FFMPointer long strerror(int error);
        @FFMPointer long get_version_string();
        int get_abi_version();
    }

    public static final EncoderCTL ENCODER_CTL = ffmGenerate(EncoderCTL.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("ope_encoder_")
    public interface EncoderCTL extends Opus.CTL {
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long enc, int request);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long enc, int request, int value);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long enc, int request, @FFMNullable @FFMPointer long address);
        @FFMFirstVariadicArg(2)
        int ctl(@FFMPointer long enc, int request, @FFMNullable @FFMPointer long address, int value);
    }

    public static final int OPE_API_VERSION = 0;

    public static final int
        OPE_OK              = 0,
        OPE_BAD_ARG         = -11,
        OPE_INTERNAL_ERROR  = -13,
        OPE_UNIMPLEMENTED   = -15,
        OPE_ALLOC_FAIL      = -17,
        OPE_CANNOT_OPEN     = -30,
        OPE_TOO_LATE        = -31,
        OPE_INVALID_PICTURE = -32,
        OPE_INVALID_ICON    = -33,
        OPE_WRITE_FAIL      = -34,
        OPE_CLOSE_FAIL      = -35;

    public static final int
        OPE_SET_DECISION_DELAY_REQUEST     = 14000,
        OPE_GET_DECISION_DELAY_REQUEST     = 14001,
        OPE_SET_MUXING_DELAY_REQUEST       = 14002,
        OPE_GET_MUXING_DELAY_REQUEST       = 14003,
        OPE_SET_COMMENT_PADDING_REQUEST    = 14004,
        OPE_GET_COMMENT_PADDING_REQUEST    = 14005,
        OPE_SET_SERIALNO_REQUEST           = 14006,
        OPE_GET_SERIALNO_REQUEST           = 14007,
        OPE_SET_PACKET_CALLBACK_REQUEST    = 14008,
        OPE_SET_HEADER_GAIN_REQUEST        = 14010,
        OPE_GET_HEADER_GAIN_REQUEST        = 14011,
        OPE_GET_NB_STREAMS_REQUEST         = 14013,
        OPE_GET_NB_COUPLED_STREAMS_REQUEST = 14015;

    protected OpusEnc() {
        throw new UnsupportedOperationException();
    }

    // --- [ ope_comments_create ] ---

    /** {@code OggOpusComments * ope_comments_create(void)} */
    public static @NativeType("OggOpusComments *") long ope_comments_create() {
        return $.comments_create();
    }

    // --- [ ope_comments_copy ] ---

    /** {@code OggOpusComments * ope_comments_copy(OggOpusComments * comments)} */
    public static @NativeType("OggOpusComments *") long ope_comments_copy(@NativeType("OggOpusComments *") long comments) {
        return $.comments_copy(comments);
    }

    // --- [ ope_comments_destroy ] ---

    /** {@code void ope_comments_destroy(OggOpusComments * comments)} */
    public static void ope_comments_destroy(@NativeType("OggOpusComments *") long comments) {
        $.comments_destroy(comments);
    }

    // --- [ ope_comments_add ] ---

    /** {@code int ope_comments_add(OggOpusComments * comments, char const * tag, char const * val)} */
    public static int ope_comments_add(@NativeType("OggOpusComments *") long comments, @NativeType("char const *") ByteBuffer tag, @NativeType("char const *") ByteBuffer val) {
        if (CHECKS) {
            checkNT1(tag);
            checkNT1(val);
        }
        return $.comments_add(comments, memAddress(tag), memAddress(val));
    }

    /** {@code int ope_comments_add(OggOpusComments * comments, char const * tag, char const * val)} */
    public static int ope_comments_add(@NativeType("OggOpusComments *") long comments, @NativeType("char const *") CharSequence tag, @NativeType("char const *") CharSequence val) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(tag, true);
            var tagEncoded = stack.getPointerAddress();
            stack.nUTF8(val, true);
            var valEncoded = stack.getPointerAddress();
            return $.comments_add(comments, tagEncoded, valEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ope_comments_add_string ] ---

    /** {@code int ope_comments_add_string(OggOpusComments * comments, char const * tag_and_val)} */
    public static int ope_comments_add_string(@NativeType("OggOpusComments *") long comments, @NativeType("char const *") ByteBuffer tag_and_val) {
        if (CHECKS) {
            checkNT1(tag_and_val);
        }
        return $.comments_add_string(comments, memAddress(tag_and_val));
    }

    /** {@code int ope_comments_add_string(OggOpusComments * comments, char const * tag_and_val)} */
    public static int ope_comments_add_string(@NativeType("OggOpusComments *") long comments, @NativeType("char const *") CharSequence tag_and_val) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(tag_and_val, true);
            var tag_and_valEncoded = stack.getPointerAddress();
            return $.comments_add_string(comments, tag_and_valEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ope_comments_add_picture ] ---

    /** {@code int ope_comments_add_picture(OggOpusComments * comments, char const * filename, int picture_type, char const * description)} */
    public static int ope_comments_add_picture(@NativeType("OggOpusComments *") long comments, @NativeType("char const *") ByteBuffer filename, int picture_type, @Nullable @NativeType("char const *") ByteBuffer description) {
        if (CHECKS) {
            checkNT1(filename);
            checkNT1Safe(description);
        }
        return $.comments_add_picture(comments, memAddress(filename), picture_type, memAddressSafe(description));
    }

    /** {@code int ope_comments_add_picture(OggOpusComments * comments, char const * filename, int picture_type, char const * description)} */
    public static int ope_comments_add_picture(@NativeType("OggOpusComments *") long comments, @NativeType("char const *") CharSequence filename, int picture_type, @Nullable @NativeType("char const *") CharSequence description) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            stack.nUTF8Safe(description, true);
            var descriptionEncoded = description == null ? NULL : stack.getPointerAddress();
            return $.comments_add_picture(comments, filenameEncoded, picture_type, descriptionEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ope_comments_add_picture_from_memory ] ---

    /** {@code int ope_comments_add_picture_from_memory(OggOpusComments * comments, char const * ptr, size_t size, int picture_type, char const * description)} */
    public static int ope_comments_add_picture_from_memory(@NativeType("OggOpusComments *") long comments, @NativeType("char const *") ByteBuffer ptr, int picture_type, @Nullable @NativeType("char const *") ByteBuffer description) {
        if (CHECKS) {
            checkNT1Safe(description);
        }
        return $.comments_add_picture_from_memory(comments, memAddress(ptr), (long)ptr.remaining(), picture_type, memAddressSafe(description));
    }

    /** {@code int ope_comments_add_picture_from_memory(OggOpusComments * comments, char const * ptr, size_t size, int picture_type, char const * description)} */
    public static int ope_comments_add_picture_from_memory(@NativeType("OggOpusComments *") long comments, @NativeType("char const *") ByteBuffer ptr, int picture_type, @Nullable @NativeType("char const *") CharSequence description) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(description, true);
            var descriptionEncoded = description == null ? NULL : stack.getPointerAddress();
            return $.comments_add_picture_from_memory(comments, memAddress(ptr), (long)ptr.remaining(), picture_type, descriptionEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ope_encoder_create_file ] ---

    /** {@code OggOpusEnc * ope_encoder_create_file(char const * path, OggOpusComments * comments, opus_int32 rate, int channels, int family, int * error)} */
    public static @NativeType("OggOpusEnc *") long ope_encoder_create_file(@NativeType("char const *") ByteBuffer path, @NativeType("OggOpusComments *") long comments, @NativeType("opus_int32") int rate, int channels, int family, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkNT1(path);
            checkSafe(error, 1);
        }
        return $.encoder_create_file(memAddress(path), comments, rate, channels, family, memAddressSafe(error));
    }

    /** {@code OggOpusEnc * ope_encoder_create_file(char const * path, OggOpusComments * comments, opus_int32 rate, int channels, int family, int * error)} */
    public static @NativeType("OggOpusEnc *") long ope_encoder_create_file(@NativeType("char const *") CharSequence path, @NativeType("OggOpusComments *") long comments, @NativeType("opus_int32") int rate, int channels, int family, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.encoder_create_file(pathEncoded, comments, rate, channels, family, memAddressSafe(error));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ope_encoder_create_callbacks ] ---

    /** {@code OggOpusEnc * ope_encoder_create_callbacks(OpusEncCallbacks const * callbacks, void * user_data, OggOpusComments * comments, opus_int32 rate, int channels, int family, int * error)} */
    public static long nope_encoder_create_callbacks(long callbacks, long user_data, long comments, int rate, int channels, int family, long error) {
        if (CHECKS) {
            OpusEncCallbacks.validate(callbacks);
        }
        return $.encoder_create_callbacks(callbacks, user_data, comments, rate, channels, family, error);
    }

    /** {@code OggOpusEnc * ope_encoder_create_callbacks(OpusEncCallbacks const * callbacks, void * user_data, OggOpusComments * comments, opus_int32 rate, int channels, int family, int * error)} */
    public static @NativeType("OggOpusEnc *") long ope_encoder_create_callbacks(@NativeType("OpusEncCallbacks const *") OpusEncCallbacks callbacks, @NativeType("void *") long user_data, @NativeType("OggOpusComments *") long comments, @NativeType("opus_int32") int rate, int channels, int family, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return nope_encoder_create_callbacks(callbacks.address(), user_data, comments, rate, channels, family, memAddressSafe(error));
    }

    // --- [ ope_encoder_create_pull ] ---

    /** {@code OggOpusEnc * ope_encoder_create_pull(OggOpusComments * comments, opus_int32 rate, int channels, int family, int * error)} */
    public static @NativeType("OggOpusEnc *") long ope_encoder_create_pull(@NativeType("OggOpusComments *") long comments, @NativeType("opus_int32") int rate, int channels, int family, @Nullable @NativeType("int *") IntBuffer error) {
        if (CHECKS) {
            checkSafe(error, 1);
        }
        return $.encoder_create_pull(comments, rate, channels, family, memAddressSafe(error));
    }

    // --- [ ope_encoder_deferred_init_with_mapping ] ---

    /** {@code int ope_encoder_deferred_init_with_mapping(OggOpusEnc * enc, int family, int streams, int coupled_streams, unsigned char const * mapping)} */
    public static int ope_encoder_deferred_init_with_mapping(@NativeType("OggOpusEnc *") long enc, int family, int streams, int coupled_streams, @NativeType("unsigned char const *") ByteBuffer mapping) {
        return $.encoder_deferred_init_with_mapping(enc, family, streams, coupled_streams, memAddress(mapping));
    }

    // --- [ ope_encoder_write_float ] ---

    /** {@code int ope_encoder_write_float(OggOpusEnc * enc, float const * pcm, int samples_per_channel)} */
    public static int ope_encoder_write_float(@NativeType("OggOpusEnc *") long enc, @NativeType("float const *") FloatBuffer pcm, int samples_per_channel) {
        return $.encoder_write_float(enc, memAddress(pcm), samples_per_channel);
    }

    // --- [ ope_encoder_write ] ---

    /** {@code int ope_encoder_write(OggOpusEnc * enc, opus_int16 const * pcm, int samples_per_channel)} */
    public static int ope_encoder_write(@NativeType("OggOpusEnc *") long enc, @NativeType("opus_int16 const *") ShortBuffer pcm, int samples_per_channel) {
        return $.encoder_write(enc, memAddress(pcm), samples_per_channel);
    }

    // --- [ ope_encoder_get_page ] ---

    /** {@code int ope_encoder_get_page(OggOpusEnc * enc, unsigned char ** page, opus_int32 * len, int flush)} */
    public static @NativeType("int") boolean ope_encoder_get_page(@NativeType("OggOpusEnc *") long enc, @NativeType("unsigned char **") PointerBuffer page, @NativeType("opus_int32 *") IntBuffer len, @NativeType("int") boolean flush) {
        if (CHECKS) {
            check(page, 1);
            check(len, 1);
        }
        return $.encoder_get_page(enc, memAddress(page), memAddress(len), flush);
    }

    // --- [ ope_encoder_drain ] ---

    /** {@code int ope_encoder_drain(OggOpusEnc * enc)} */
    public static int ope_encoder_drain(@NativeType("OggOpusEnc *") long enc) {
        return $.encoder_drain(enc);
    }

    // --- [ ope_encoder_destroy ] ---

    /** {@code void ope_encoder_destroy(OggOpusEnc * enc)} */
    public static void ope_encoder_destroy(@NativeType("OggOpusEnc *") long enc) {
        $.encoder_destroy(enc);
    }

    // --- [ ope_encoder_chain_current ] ---

    /** {@code int ope_encoder_chain_current(OggOpusEnc * enc, OggOpusComments * comments)} */
    public static int ope_encoder_chain_current(@NativeType("OggOpusEnc *") long enc, @NativeType("OggOpusComments *") long comments) {
        return $.encoder_chain_current(enc, comments);
    }

    // --- [ ope_encoder_continue_new_file ] ---

    /** {@code int ope_encoder_continue_new_file(OggOpusEnc * enc, char const * path, OggOpusComments * comments)} */
    public static int ope_encoder_continue_new_file(@NativeType("OggOpusEnc *") long enc, @NativeType("char const *") ByteBuffer path, @NativeType("OggOpusComments *") long comments) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.encoder_continue_new_file(enc, memAddress(path), comments);
    }

    /** {@code int ope_encoder_continue_new_file(OggOpusEnc * enc, char const * path, OggOpusComments * comments)} */
    public static int ope_encoder_continue_new_file(@NativeType("OggOpusEnc *") long enc, @NativeType("char const *") CharSequence path, @NativeType("OggOpusComments *") long comments) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.encoder_continue_new_file(enc, pathEncoded, comments);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ope_encoder_continue_new_callbacks ] ---

    /** {@code int ope_encoder_continue_new_callbacks(OggOpusEnc * enc, void * user_data, OggOpusComments * comments)} */
    public static int ope_encoder_continue_new_callbacks(@NativeType("OggOpusEnc *") long enc, @NativeType("void *") long user_data, @NativeType("OggOpusComments *") long comments) {
        return $.encoder_continue_new_callbacks(enc, user_data, comments);
    }

    // --- [ ope_encoder_flush_header ] ---

    /** {@code int ope_encoder_flush_header(OggOpusEnc * enc)} */
    public static int ope_encoder_flush_header(@NativeType("OggOpusEnc *") long enc) {
        return $.encoder_flush_header(enc);
    }

    // --- [ ope_encoder_ctl ] ---

    /** {@code int ope_encoder_ctl(OggOpusEnc * enc, int request)} */
    public static int ope_encoder_ctl(@NativeType("OggOpusEnc *") long enc, int request) {
        return ENCODER_CTL.ctl(enc, request);
    }

    // --- [ ope_encoder_ctl ] ---

    /** {@code int ope_encoder_ctl(OggOpusEnc * enc, int request, int value)} */
    private static int ope_encoder_ctl(@NativeType("OggOpusEnc *") long enc, int request, int value) {
        return ENCODER_CTL.ctl(enc, request, value);
    }

    // --- [ ope_encoder_ctl ] ---

    /** {@code int ope_encoder_ctl(OggOpusEnc * enc, int request, void * address)} */
    private static int ope_encoder_ctl(@NativeType("OggOpusEnc *") long enc, int request, @NativeType("void *") long address) {
        return ENCODER_CTL.ctl(enc, request, address);
    }

    // --- [ ope_encoder_ctl ] ---

    /** {@code int ope_encoder_ctl(OggOpusEnc * enc, int request, void * address, int value)} */
    private static int ope_encoder_ctl(@NativeType("OggOpusEnc *") long enc, int request, @NativeType("void *") long address, int value) {
        return ENCODER_CTL.ctl(enc, request, address, value);
    }

    // --- [ ope_strerror ] ---

    /** {@code char const * ope_strerror(int error)} */
    public static @Nullable @NativeType("char const *") String ope_strerror(int error) {
        var __result = $.strerror(error);
        return memUTF8Safe(__result);
    }

    // --- [ ope_get_version_string ] ---

    /** {@code char const * ope_get_version_string(void)} */
    public static @Nullable @NativeType("char const *") String ope_get_version_string() {
        var __result = $.get_version_string();
        return memUTF8Safe(__result);
    }

    // --- [ ope_get_abi_version ] ---

    /** {@code int ope_get_abi_version(void)} */
    public static int ope_get_abi_version() {
        return $.get_abi_version();
    }

    public static int ope_encoder_ctl(@NativeType("OggOpusEnc *") long enc, CTLRequest request) {
        return request.invoke(ENCODER_CTL, enc);
    }

    public static CTLRequest OPE_SET_DECISION_DELAY_REQUEST(int value) { return new CTLRequestI(OPE_SET_DECISION_DELAY_REQUEST, value); }
    public static CTLRequest OPE_GET_DECISION_DELAY_REQUEST(IntBuffer __result) { return new CTLRequestP(OPE_GET_DECISION_DELAY_REQUEST, memAddress(__result)); }

    public static CTLRequest OPE_SET_MUXING_DELAY_REQUEST(int value) { return new CTLRequestI(OPE_SET_MUXING_DELAY_REQUEST, value); }
    public static CTLRequest OPE_GET_MUXING_DELAY_REQUEST(IntBuffer __result) { return new CTLRequestP(OPE_GET_MUXING_DELAY_REQUEST, memAddress(__result)); }

    public static CTLRequest OPE_SET_COMMENT_PADDING_REQUEST(int value) { return new CTLRequestI(OPE_SET_COMMENT_PADDING_REQUEST, value); }
    public static CTLRequest OPE_GET_COMMENT_PADDING_REQUEST(IntBuffer __result) { return new CTLRequestP(OPE_GET_COMMENT_PADDING_REQUEST, memAddress(__result)); }

    public static CTLRequest OPE_SET_SERIALNO_REQUEST(int value) { return new CTLRequestI(OPE_SET_SERIALNO_REQUEST, value); }
    public static CTLRequest OPE_GET_SERIALNO_REQUEST(IntBuffer __result) { return new CTLRequestP(OPE_GET_SERIALNO_REQUEST, memAddress(__result)); }

    public static CTLRequest OPE_SET_PACKET_CALLBACK_REQUEST(OPEPacketFunc value) { return new CTLRequestP(OPE_SET_PACKET_CALLBACK_REQUEST, value.address()); }

    public static CTLRequest OPE_SET_HEADER_GAIN_REQUEST(int value) { return new CTLRequestI(OPE_SET_HEADER_GAIN_REQUEST, value); }
    public static CTLRequest OPE_GET_HEADER_GAIN_REQUEST(IntBuffer __result) { return new CTLRequestP(OPE_GET_HEADER_GAIN_REQUEST, memAddress(__result)); }

    public static CTLRequest OPE_GET_NB_STREAMS_REQUEST(IntBuffer __result) { return new CTLRequestP(OPE_GET_NB_STREAMS_REQUEST, memAddress(__result)); }
    public static CTLRequest OPE_GET_NB_COUPLED_STREAMS_REQUEST(IntBuffer __result) { return new CTLRequestP(OPE_GET_NB_COUPLED_STREAMS_REQUEST, memAddress(__result)); }

}