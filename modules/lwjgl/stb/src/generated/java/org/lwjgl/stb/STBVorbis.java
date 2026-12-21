/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class STBVorbis {

    public static final Binding $ = ffmGenerate(Binding.class, STB.LIBRARY_CONFIG);

    @FFMPrefix("stb_vorbis_")
    public interface Binding {
        @FFMByValue STBVorbisInfo.FFM get_info(SegmentAllocator __allocator, @FFMPointer long f);
        @FFMByValue STBVorbisComment.FFM get_comment(SegmentAllocator __allocator, @FFMPointer long f);
        int get_error(@FFMPointer long f);
        void close(@FFMPointer long f);
        int get_sample_offset(@FFMPointer long f);
        long get_sample_offset64(@FFMPointer long f);
        int get_playback_sample_offset(@FFMPointer long f);
        long get_playback_sample_offset64(@FFMPointer long f);
        int get_file_offset(@FFMPointer long f);
        @FFMPointer long open_pushdata(@FFMPointer long datablock, int datablock_length_in_bytes, @FFMPointer long datablock_memory_consumed_in_bytes, @FFMPointer long error, @FFMNullable @FFMPointer long alloc_buffer);
        int decode_frame_pushdata(@FFMPointer long f, @FFMPointer long datablock, int datablock_length_in_bytes, @FFMNullable @FFMPointer long channels, @FFMPointer long output, @FFMPointer long samples);
        void flush_pushdata(@FFMPointer long f);
        int decode_filename(@FFMPointer long filename, @FFMPointer long channels, @FFMPointer long sample_rate, @FFMPointer long output);
        int decode_memory(@FFMPointer long mem, int len, @FFMPointer long channels, @FFMPointer long sample_rate, @FFMPointer long output);
        @FFMPointer long open_memory(@FFMPointer long mem, int len, @FFMPointer long error, @FFMNullable @FFMPointer long alloc_buffer);
        @FFMPointer long open_filename(@FFMPointer long filename, @FFMPointer long error, @FFMNullable @FFMPointer long alloc_buffer);
        @FFMBooleanInt boolean seek_frame(@FFMPointer long f, @FFMUnsigned int sample_number);
        @FFMBooleanInt boolean seek_frame64(@FFMPointer long f, long sample_number);
        @FFMBooleanInt boolean seek(@FFMPointer long f, @FFMUnsigned int sample_number);
        @FFMBooleanInt boolean seek64(@FFMPointer long f, long sample_number);
        @FFMBooleanInt boolean seek_start(@FFMPointer long f);
        int stream_length_in_samples(@FFMPointer long f);
        long stream_length_in_samples64(@FFMPointer long f);
        float stream_length_in_seconds(@FFMPointer long f);
        int get_frame_float(@FFMPointer long f, @FFMNullable @FFMPointer long channels, @FFMPointer long output);
        int get_frame_short(@FFMPointer long f, int num_c, @FFMPointer long buffer, int num_samples);
        int get_frame_short_interleaved(@FFMPointer long f, int num_c, @FFMPointer long buffer, int num_shorts);
        int get_samples_float(@FFMPointer long f, int channels, @FFMPointer long buffer, int num_samples);
        int get_samples_float_interleaved(@FFMPointer long f, int channels, @FFMPointer long buffer, int num_floats);
        int get_samples_short(@FFMPointer long f, int channels, @FFMPointer long buffer, int num_samples);
        int get_samples_short_interleaved(@FFMPointer long f, int channels, @FFMPointer long buffer, int num_shorts);
    }

    public static final int
        VORBIS__no_error                        = 0,
        VORBIS_need_more_data                   = 1,
        VORBIS_invalid_api_mixing               = 2,
        VORBIS_outofmem                         = 3,
        VORBIS_feature_not_supported            = 4,
        VORBIS_too_many_channels                = 5,
        VORBIS_file_open_failure                = 6,
        VORBIS_seek_without_length              = 7,
        VORBIS_unexpected_eof                   = 10,
        VORBIS_seek_invalid                     = 11,
        VORBIS_invalid_setup                    = 20,
        VORBIS_invalid_stream                   = 21,
        VORBIS_missing_capture_pattern          = 30,
        VORBIS_invalid_stream_structure_version = 31,
        VORBIS_continued_packet_flag_invalid    = 32,
        VORBIS_incorrect_stream_serial_number   = 33,
        VORBIS_invalid_first_page               = 34,
        VORBIS_bad_packet_type                  = 35,
        VORBIS_cant_find_last_page              = 36,
        VORBIS_seek_failed                      = 37,
        VORBIS_ogg_skeleton_not_supported       = 38,
        VORBIS_invalid_granule_pos              = 39;

    protected STBVorbis() {
        throw new UnsupportedOperationException();
    }

    // --- [ stb_vorbis_get_info ] ---

    /** {@code stb_vorbis_info stb_vorbis_get_info(stb_vorbis * f)} */
    public static void nstb_vorbis_get_info(long f, long __result) {
        $.get_info((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), f);
    }

    /** {@code stb_vorbis_info stb_vorbis_get_info(stb_vorbis * f)} */
    public static @NativeType("stb_vorbis_info") STBVorbisInfo stb_vorbis_get_info(@NativeType("stb_vorbis *") long f, @NativeType("stb_vorbis_info") STBVorbisInfo __result) {
        nstb_vorbis_get_info(f, __result.address());
        return __result;
    }

    // --- [ stb_vorbis_get_comment ] ---

    /** {@code stb_vorbis_comment stb_vorbis_get_comment(stb_vorbis * f)} */
    public static void nstb_vorbis_get_comment(long f, long __result) {
        $.get_comment((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), f);
    }

    /** {@code stb_vorbis_comment stb_vorbis_get_comment(stb_vorbis * f)} */
    public static @NativeType("stb_vorbis_comment") STBVorbisComment stb_vorbis_get_comment(@NativeType("stb_vorbis *") long f, @NativeType("stb_vorbis_comment") STBVorbisComment __result) {
        nstb_vorbis_get_comment(f, __result.address());
        return __result;
    }

    // --- [ stb_vorbis_get_error ] ---

    /** {@code int stb_vorbis_get_error(stb_vorbis * f)} */
    public static int stb_vorbis_get_error(@NativeType("stb_vorbis *") long f) {
        return $.get_error(f);
    }

    // --- [ stb_vorbis_close ] ---

    /** {@code void stb_vorbis_close(stb_vorbis * f)} */
    public static void stb_vorbis_close(@NativeType("stb_vorbis *") long f) {
        $.close(f);
    }

    // --- [ stb_vorbis_get_sample_offset ] ---

    /** {@code int stb_vorbis_get_sample_offset(stb_vorbis * f)} */
    public static int stb_vorbis_get_sample_offset(@NativeType("stb_vorbis *") long f) {
        return $.get_sample_offset(f);
    }

    // --- [ stb_vorbis_get_sample_offset64 ] ---

    /** {@code stb_vorbis_int64 stb_vorbis_get_sample_offset64(stb_vorbis * f)} */
    public static @NativeType("stb_vorbis_int64") long stb_vorbis_get_sample_offset64(@NativeType("stb_vorbis *") long f) {
        return $.get_sample_offset64(f);
    }

    // --- [ stb_vorbis_get_playback_sample_offset ] ---

    /** {@code int stb_vorbis_get_playback_sample_offset(stb_vorbis * f)} */
    public static int stb_vorbis_get_playback_sample_offset(@NativeType("stb_vorbis *") long f) {
        return $.get_playback_sample_offset(f);
    }

    // --- [ stb_vorbis_get_playback_sample_offset64 ] ---

    /** {@code stb_vorbis_int64 stb_vorbis_get_playback_sample_offset64(stb_vorbis * f)} */
    public static @NativeType("stb_vorbis_int64") long stb_vorbis_get_playback_sample_offset64(@NativeType("stb_vorbis *") long f) {
        return $.get_playback_sample_offset64(f);
    }

    // --- [ stb_vorbis_get_file_offset ] ---

    /** {@code unsigned int stb_vorbis_get_file_offset(stb_vorbis * f)} */
    public static @NativeType("unsigned int") int stb_vorbis_get_file_offset(@NativeType("stb_vorbis *") long f) {
        return $.get_file_offset(f);
    }

    // --- [ stb_vorbis_open_pushdata ] ---

    /** {@code stb_vorbis * stb_vorbis_open_pushdata(unsigned char const * datablock, int datablock_length_in_bytes, int * datablock_memory_consumed_in_bytes, int * error, stb_vorbis_alloc const * alloc_buffer)} */
    public static long nstb_vorbis_open_pushdata(long datablock, int datablock_length_in_bytes, long datablock_memory_consumed_in_bytes, long error, long alloc_buffer) {
        if (CHECKS) {
            if (alloc_buffer != NULL) {
                STBVorbisAlloc.validate(alloc_buffer);
            }
        }
        return $.open_pushdata(datablock, datablock_length_in_bytes, datablock_memory_consumed_in_bytes, error, alloc_buffer);
    }

    /** {@code stb_vorbis * stb_vorbis_open_pushdata(unsigned char const * datablock, int datablock_length_in_bytes, int * datablock_memory_consumed_in_bytes, int * error, stb_vorbis_alloc const * alloc_buffer)} */
    public static @NativeType("stb_vorbis *") long stb_vorbis_open_pushdata(@NativeType("unsigned char const *") ByteBuffer datablock, @NativeType("int *") IntBuffer datablock_memory_consumed_in_bytes, @NativeType("int *") IntBuffer error, @Nullable @NativeType("stb_vorbis_alloc const *") STBVorbisAlloc alloc_buffer) {
        if (CHECKS) {
            check(datablock_memory_consumed_in_bytes, 1);
            check(error, 1);
        }
        return nstb_vorbis_open_pushdata(memAddress(datablock), datablock.remaining(), memAddress(datablock_memory_consumed_in_bytes), memAddress(error), memAddressSafe(alloc_buffer));
    }

    // --- [ stb_vorbis_decode_frame_pushdata ] ---

    /** {@code int stb_vorbis_decode_frame_pushdata(stb_vorbis * f, unsigned char const * datablock, int datablock_length_in_bytes, int * channels, float *** output, int * samples)} */
    public static int stb_vorbis_decode_frame_pushdata(@NativeType("stb_vorbis *") long f, @NativeType("unsigned char const *") ByteBuffer datablock, @Nullable @NativeType("int *") IntBuffer channels, @NativeType("float ***") PointerBuffer output, @NativeType("int *") IntBuffer samples) {
        if (CHECKS) {
            checkSafe(channels, 1);
            check(output, 1);
            check(samples, 1);
        }
        return $.decode_frame_pushdata(f, memAddress(datablock), datablock.remaining(), memAddressSafe(channels), memAddress(output), memAddress(samples));
    }

    // --- [ stb_vorbis_flush_pushdata ] ---

    /** {@code void stb_vorbis_flush_pushdata(stb_vorbis * f)} */
    public static void stb_vorbis_flush_pushdata(@NativeType("stb_vorbis *") long f) {
        $.flush_pushdata(f);
    }

    // --- [ stb_vorbis_decode_filename ] ---

    /** {@code int stb_vorbis_decode_filename(char const * filename, int * channels, int * sample_rate, short ** output)} */
    public static int stb_vorbis_decode_filename(@NativeType("char const *") ByteBuffer filename, @NativeType("int *") IntBuffer channels, @NativeType("int *") IntBuffer sample_rate, @NativeType("short **") PointerBuffer output) {
        if (CHECKS) {
            checkNT1(filename);
            check(channels, 1);
            check(sample_rate, 1);
            check(output, 1);
        }
        return $.decode_filename(memAddress(filename), memAddress(channels), memAddress(sample_rate), memAddress(output));
    }

    /** {@code int stb_vorbis_decode_filename(char const * filename, int * channels, int * sample_rate, short ** output)} */
    public static int stb_vorbis_decode_filename(@NativeType("char const *") CharSequence filename, @NativeType("int *") IntBuffer channels, @NativeType("int *") IntBuffer sample_rate, @NativeType("short **") PointerBuffer output) {
        if (CHECKS) {
            check(channels, 1);
            check(sample_rate, 1);
            check(output, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.decode_filename(filenameEncoded, memAddress(channels), memAddress(sample_rate), memAddress(output));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code int stb_vorbis_decode_filename(char const * filename, int * channels, int * sample_rate, short ** output)} */
    public static @Nullable @NativeType("int") ShortBuffer stb_vorbis_decode_filename(@NativeType("char const *") CharSequence filename, @NativeType("int *") IntBuffer channels, @NativeType("int *") IntBuffer sample_rate) {
        if (CHECKS) {
            check(channels, 1);
            check(sample_rate, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            var output = stack.pointers(NULL);
            var __result = $.decode_filename(filenameEncoded, memAddress(channels), memAddress(sample_rate), memAddress(output));
            return memShortBufferSafe(output.get(0), __result * channels.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stb_vorbis_decode_memory ] ---

    /** {@code int stb_vorbis_decode_memory(unsigned char const * mem, int len, int * channels, int * sample_rate, short ** output)} */
    public static int stb_vorbis_decode_memory(@NativeType("unsigned char const *") ByteBuffer mem, @NativeType("int *") IntBuffer channels, @NativeType("int *") IntBuffer sample_rate, @NativeType("short **") PointerBuffer output) {
        if (CHECKS) {
            check(channels, 1);
            check(sample_rate, 1);
            check(output, 1);
        }
        return $.decode_memory(memAddress(mem), mem.remaining(), memAddress(channels), memAddress(sample_rate), memAddress(output));
    }

    /** {@code int stb_vorbis_decode_memory(unsigned char const * mem, int len, int * channels, int * sample_rate, short ** output)} */
    public static @Nullable @NativeType("int") ShortBuffer stb_vorbis_decode_memory(@NativeType("unsigned char const *") ByteBuffer mem, @NativeType("int *") IntBuffer channels, @NativeType("int *") IntBuffer sample_rate) {
        if (CHECKS) {
            check(channels, 1);
            check(sample_rate, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var output = stack.pointers(NULL);
            var __result = $.decode_memory(memAddress(mem), mem.remaining(), memAddress(channels), memAddress(sample_rate), memAddress(output));
            return memShortBufferSafe(output.get(0), __result * channels.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stb_vorbis_open_memory ] ---

    /** {@code stb_vorbis * stb_vorbis_open_memory(unsigned char const * mem, int len, int * error, stb_vorbis_alloc const * alloc_buffer)} */
    public static long nstb_vorbis_open_memory(long mem, int len, long error, long alloc_buffer) {
        if (CHECKS) {
            if (alloc_buffer != NULL) {
                STBVorbisAlloc.validate(alloc_buffer);
            }
        }
        return $.open_memory(mem, len, error, alloc_buffer);
    }

    /** {@code stb_vorbis * stb_vorbis_open_memory(unsigned char const * mem, int len, int * error, stb_vorbis_alloc const * alloc_buffer)} */
    public static @NativeType("stb_vorbis *") long stb_vorbis_open_memory(@NativeType("unsigned char const *") ByteBuffer mem, @NativeType("int *") IntBuffer error, @Nullable @NativeType("stb_vorbis_alloc const *") STBVorbisAlloc alloc_buffer) {
        if (CHECKS) {
            check(error, 1);
        }
        return nstb_vorbis_open_memory(memAddress(mem), mem.remaining(), memAddress(error), memAddressSafe(alloc_buffer));
    }

    // --- [ stb_vorbis_open_filename ] ---

    /** {@code stb_vorbis * stb_vorbis_open_filename(char const * filename, int * error, stb_vorbis_alloc const * alloc_buffer)} */
    public static long nstb_vorbis_open_filename(long filename, long error, long alloc_buffer) {
        if (CHECKS) {
            if (alloc_buffer != NULL) {
                STBVorbisAlloc.validate(alloc_buffer);
            }
        }
        return $.open_filename(filename, error, alloc_buffer);
    }

    /** {@code stb_vorbis * stb_vorbis_open_filename(char const * filename, int * error, stb_vorbis_alloc const * alloc_buffer)} */
    public static @NativeType("stb_vorbis *") long stb_vorbis_open_filename(@NativeType("char const *") ByteBuffer filename, @NativeType("int *") IntBuffer error, @Nullable @NativeType("stb_vorbis_alloc const *") STBVorbisAlloc alloc_buffer) {
        if (CHECKS) {
            checkNT1(filename);
            check(error, 1);
        }
        return nstb_vorbis_open_filename(memAddress(filename), memAddress(error), memAddressSafe(alloc_buffer));
    }

    /** {@code stb_vorbis * stb_vorbis_open_filename(char const * filename, int * error, stb_vorbis_alloc const * alloc_buffer)} */
    public static @NativeType("stb_vorbis *") long stb_vorbis_open_filename(@NativeType("char const *") CharSequence filename, @NativeType("int *") IntBuffer error, @Nullable @NativeType("stb_vorbis_alloc const *") STBVorbisAlloc alloc_buffer) {
        if (CHECKS) {
            check(error, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return nstb_vorbis_open_filename(filenameEncoded, memAddress(error), memAddressSafe(alloc_buffer));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ stb_vorbis_seek_frame ] ---

    /** {@code int stb_vorbis_seek_frame(stb_vorbis * f, unsigned int sample_number)} */
    public static @NativeType("int") boolean stb_vorbis_seek_frame(@NativeType("stb_vorbis *") long f, @NativeType("unsigned int") int sample_number) {
        return $.seek_frame(f, sample_number);
    }

    // --- [ stb_vorbis_seek_frame64 ] ---

    /** {@code int stb_vorbis_seek_frame64(stb_vorbis * f, stb_vorbis_int64 sample_number)} */
    public static @NativeType("int") boolean stb_vorbis_seek_frame64(@NativeType("stb_vorbis *") long f, @NativeType("stb_vorbis_int64") long sample_number) {
        return $.seek_frame64(f, sample_number);
    }

    // --- [ stb_vorbis_seek ] ---

    /** {@code int stb_vorbis_seek(stb_vorbis * f, unsigned int sample_number)} */
    public static @NativeType("int") boolean stb_vorbis_seek(@NativeType("stb_vorbis *") long f, @NativeType("unsigned int") int sample_number) {
        return $.seek(f, sample_number);
    }

    // --- [ stb_vorbis_seek64 ] ---

    /** {@code int stb_vorbis_seek64(stb_vorbis * f, stb_vorbis_int64 sample_number)} */
    public static @NativeType("int") boolean stb_vorbis_seek64(@NativeType("stb_vorbis *") long f, @NativeType("stb_vorbis_int64") long sample_number) {
        return $.seek64(f, sample_number);
    }

    // --- [ stb_vorbis_seek_start ] ---

    /** {@code int stb_vorbis_seek_start(stb_vorbis * f)} */
    public static @NativeType("int") boolean stb_vorbis_seek_start(@NativeType("stb_vorbis *") long f) {
        return $.seek_start(f);
    }

    // --- [ stb_vorbis_stream_length_in_samples ] ---

    /** {@code unsigned int stb_vorbis_stream_length_in_samples(stb_vorbis * f)} */
    public static @NativeType("unsigned int") int stb_vorbis_stream_length_in_samples(@NativeType("stb_vorbis *") long f) {
        return $.stream_length_in_samples(f);
    }

    // --- [ stb_vorbis_stream_length_in_samples64 ] ---

    /** {@code stb_vorbis_int64 stb_vorbis_stream_length_in_samples64(stb_vorbis * f)} */
    public static @NativeType("stb_vorbis_int64") long stb_vorbis_stream_length_in_samples64(@NativeType("stb_vorbis *") long f) {
        return $.stream_length_in_samples64(f);
    }

    // --- [ stb_vorbis_stream_length_in_seconds ] ---

    /** {@code float stb_vorbis_stream_length_in_seconds(stb_vorbis * f)} */
    public static float stb_vorbis_stream_length_in_seconds(@NativeType("stb_vorbis *") long f) {
        return $.stream_length_in_seconds(f);
    }

    // --- [ stb_vorbis_get_frame_float ] ---

    /** {@code int stb_vorbis_get_frame_float(stb_vorbis * f, int * channels, float *** output)} */
    public static int stb_vorbis_get_frame_float(@NativeType("stb_vorbis *") long f, @Nullable @NativeType("int *") IntBuffer channels, @NativeType("float ***") PointerBuffer output) {
        if (CHECKS) {
            checkSafe(channels, 1);
            check(output, 1);
        }
        return $.get_frame_float(f, memAddressSafe(channels), memAddress(output));
    }

    // --- [ stb_vorbis_get_frame_short ] ---

    /** {@code int stb_vorbis_get_frame_short(stb_vorbis * f, int num_c, short ** buffer, int num_samples)} */
    public static int stb_vorbis_get_frame_short(@NativeType("stb_vorbis *") long f, @NativeType("short **") PointerBuffer buffer, int num_samples) {
        return $.get_frame_short(f, buffer.remaining(), memAddress(buffer), num_samples);
    }

    // --- [ stb_vorbis_get_frame_short_interleaved ] ---

    /** {@code int stb_vorbis_get_frame_short_interleaved(stb_vorbis * f, int num_c, short * buffer, int num_shorts)} */
    public static int stb_vorbis_get_frame_short_interleaved(@NativeType("stb_vorbis *") long f, int num_c, @NativeType("short *") ShortBuffer buffer) {
        return $.get_frame_short_interleaved(f, num_c, memAddress(buffer), buffer.remaining());
    }

    // --- [ stb_vorbis_get_samples_float ] ---

    /** {@code int stb_vorbis_get_samples_float(stb_vorbis * f, int channels, float ** buffer, int num_samples)} */
    public static int stb_vorbis_get_samples_float(@NativeType("stb_vorbis *") long f, @NativeType("float **") PointerBuffer buffer, int num_samples) {
        return $.get_samples_float(f, buffer.remaining(), memAddress(buffer), num_samples);
    }

    // --- [ stb_vorbis_get_samples_float_interleaved ] ---

    /** {@code int stb_vorbis_get_samples_float_interleaved(stb_vorbis * f, int channels, float * buffer, int num_floats)} */
    public static int stb_vorbis_get_samples_float_interleaved(@NativeType("stb_vorbis *") long f, int channels, @NativeType("float *") FloatBuffer buffer) {
        return $.get_samples_float_interleaved(f, channels, memAddress(buffer), buffer.remaining());
    }

    // --- [ stb_vorbis_get_samples_short ] ---

    /** {@code int stb_vorbis_get_samples_short(stb_vorbis * f, int channels, short ** buffer, int num_samples)} */
    public static int stb_vorbis_get_samples_short(@NativeType("stb_vorbis *") long f, @NativeType("short **") PointerBuffer buffer, int num_samples) {
        return $.get_samples_short(f, buffer.remaining(), memAddress(buffer), num_samples);
    }

    // --- [ stb_vorbis_get_samples_short_interleaved ] ---

    /** {@code int stb_vorbis_get_samples_short_interleaved(stb_vorbis * f, int channels, short * buffer, int num_shorts)} */
    public static int stb_vorbis_get_samples_short_interleaved(@NativeType("stb_vorbis *") long f, int channels, @NativeType("short *") ShortBuffer buffer) {
        return $.get_samples_short_interleaved(f, channels, memAddress(buffer), buffer.remaining());
    }

}