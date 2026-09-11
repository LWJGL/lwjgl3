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
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class OpusFile {

    public static final Binding $ = ffmGenerate(Binding.class, Opus.LIBRARY_CONFIG);

    @FFMPrefix("opus_")
    public interface Binding {
        int head_parse(@FFMPointer long _head, @FFMPointer long _data, long _len);
        long granule_sample(@FFMPointer long _head, long _gp);
        int tags_parse(@FFMNullable @FFMPointer long _tags, @FFMPointer long _data, long _len);
        int tags_copy(@FFMPointer long _dst, @FFMPointer long _src);
        void tags_init(@FFMPointer long _tags);
        int tags_add(@FFMPointer long _tags, @FFMPointer long _tag, @FFMPointer long _value);
        int tags_add_comment(@FFMPointer long _tags, @FFMPointer long _comment);
        int tags_set_binary_suffix(@FFMPointer long _tags, @FFMNullable @FFMPointer long _data, int _len);
        @FFMPointer long tags_query(@FFMPointer long _tags, @FFMPointer long _tag, int _count);
        int tags_query_count(@FFMPointer long _tags, @FFMPointer long _tag);
        @FFMPointer long tags_get_binary_suffix(@FFMPointer long _tags, @FFMPointer long _len);
        int tags_get_album_gain(@FFMPointer long _tags, @FFMPointer long _gain_q8);
        int tags_get_track_gain(@FFMPointer long _tags, @FFMPointer long _gain_q8);
        void tags_clear(@FFMPointer long _tags);
        int tagcompare(@FFMPointer long _tag_name, @FFMPointer long _comment);
        int tagncompare(@FFMPointer long _tag_name, int _tag_len, @FFMPointer long _comment);
        int picture_tag_parse(@FFMPointer long _pic, @FFMPointer long _tag);
        void picture_tag_init(@FFMPointer long _pic);
        void picture_tag_clear(@FFMPointer long _pic);
        @FFMNoPrefix
        @FFMPointer long op_fopen(@FFMPointer long _cb, @FFMPointer long _path, @FFMPointer long _mode);
        @FFMNoPrefix
        @FFMPointer long op_fdopen(@FFMPointer long _cb, int _fd, @FFMPointer long _mode);
        @FFMNoPrefix
        @FFMPointer long op_freopen(@FFMPointer long _cb, @FFMPointer long _path, @FFMPointer long _mode, @FFMPointer long _stream);
        @FFMNoPrefix
        @FFMPointer long op_mem_stream_create(@FFMPointer long _cb, @FFMPointer long _data, long _size);
        @FFMNoPrefix
        int op_test(@FFMNullable @FFMPointer long _head, @FFMPointer long _initial_data, long _initial_bytes);
        @FFMNoPrefix
        @FFMPointer long op_open_file(@FFMPointer long _path, @FFMNullable @FFMPointer long _error);
        @FFMNoPrefix
        @FFMPointer long op_open_memory(@FFMPointer long _data, long _size, @FFMNullable @FFMPointer long _error);
        @FFMNoPrefix
        @FFMPointer long op_open_callbacks(@FFMPointer long _stream, @FFMPointer long _cb, @FFMPointer long _initial_data, long _initial_bytes, @FFMNullable @FFMPointer long _error);
        @FFMNoPrefix
        @FFMPointer long op_test_file(@FFMPointer long _path, @FFMNullable @FFMPointer long _error);
        @FFMNoPrefix
        @FFMPointer long op_test_memory(@FFMPointer long _data, long _size, @FFMNullable @FFMPointer long _error);
        @FFMNoPrefix
        @FFMPointer long op_test_callbacks(@FFMPointer long _stream, @FFMPointer long _cb, @FFMPointer long _initial_data, long _initial_bytes, @FFMNullable @FFMPointer long _error);
        @FFMNoPrefix
        int op_test_open(@FFMPointer long _of);
        @FFMNoPrefix
        void op_free(@FFMPointer long _of);
        @FFMNoPrefix
        @FFMBooleanInt boolean op_seekable(@FFMPointer long _of);
        @FFMNoPrefix
        int op_link_count(@FFMPointer long _of);
        @FFMNoPrefix
        int op_serialno(@FFMPointer long _of, int _li);
        @FFMNoPrefix
        int op_channel_count(@FFMPointer long _of, int _li);
        @FFMNoPrefix
        long op_raw_total(@FFMPointer long _of, int _li);
        @FFMNoPrefix
        long op_pcm_total(@FFMPointer long _of, int _li);
        @FFMNoPrefix
        @FFMPointer long op_head(@FFMPointer long _of, int _li);
        @FFMNoPrefix
        @FFMPointer long op_tags(@FFMPointer long _of, int _li);
        @FFMNoPrefix
        int op_current_link(@FFMPointer long _of);
        @FFMNoPrefix
        int op_bitrate(@FFMPointer long _of, int _li);
        @FFMNoPrefix
        int op_bitrate_instant(@FFMPointer long _of);
        @FFMNoPrefix
        long op_raw_tell(@FFMPointer long _of);
        @FFMNoPrefix
        long op_pcm_tell(@FFMPointer long _of);
        @FFMNoPrefix
        int op_raw_seek(@FFMPointer long _of, long _byte_offset);
        @FFMNoPrefix
        int op_pcm_seek(@FFMPointer long _of, long _pcm_offset);
        @FFMNoPrefix
        void op_set_decode_callback(@FFMPointer long _of, @FFMPointer long _decode_cb, @FFMPointer long _ctx);
        @FFMNoPrefix
        int op_set_gain_offset(@FFMPointer long _of, int _gain_type, int _gain_offset_q8);
        @FFMNoPrefix
        void op_set_dither_enabled(@FFMPointer long _of, @FFMBooleanInt boolean _enabled);
        @FFMNoPrefix
        int op_read(@FFMPointer long _of, @FFMPointer long _pcm, int _buf_size, @FFMNullable @FFMPointer long _li);
        @FFMNoPrefix
        int op_read_float(@FFMPointer long _of, @FFMPointer long _pcm, int _buf_size, @FFMNullable @FFMPointer long _li);
        @FFMNoPrefix
        int op_read_stereo(@FFMPointer long _of, @FFMPointer long _pcm, int _buf_size);
        @FFMNoPrefix
        int op_read_float_stereo(@FFMPointer long _of, @FFMPointer long _pcm, int _buf_size);
    }

    public static final int
        OP_FALSE         = -1,
        OP_EOF           = -2,
        OP_HOLE          = -3,
        OP_EREAD         = -128,
        OP_EFAULT        = -129,
        OP_EIMPL         = -130,
        OP_EINVAL        = -131,
        OP_ENOTFORMAT    = -132,
        OP_EBADHEADER    = -133,
        OP_EVERSION      = -134,
        OP_ENOTAUDIO     = -135,
        OP_EBADPACKET    = -136,
        OP_EBADLINK      = -137,
        OP_ENOSEEK       = -138,
        OP_EBADTIMESTAMP = -139;

    public static final int OPUS_CHANNEL_COUNT_MAX = 255;

    public static final int
        OP_PIC_FORMAT_UNKNOWN = -1,
        OP_PIC_FORMAT_URL     = 0,
        OP_PIC_FORMAT_JPEG    = 1,
        OP_PIC_FORMAT_PNG     = 2,
        OP_PIC_FORMAT_GIF     = 3;

    public static final int
        OP_SSL_SKIP_CERTIFICATE_CHECK_REQUEST = 6464,
        OP_HTTP_PROXY_HOST_REQUEST            = 6528,
        OP_HTTP_PROXY_PORT_REQUEST            = 6592,
        OP_HTTP_PROXY_USER_REQUEST            = 6656,
        OP_HTTP_PROXY_PASS_REQUEST            = 6720,
        OP_GET_SERVER_INFO_REQUEST            = 6784;

    public static final int OP_DEC_FORMAT_SHORT = 7008;

    public static final int OP_DEC_FORMAT_FLOAT = 7040;

    public static final int OP_DEC_USE_DEFAULT = 6720;

    public static final int OP_HEADER_GAIN = 0;

    public static final int OP_ALBUM_GAIN = 3007;

    public static final int OP_TRACK_GAIN = 3008;

    public static final int OP_ABSOLUTE_GAIN = 3009;

    protected OpusFile() {
        throw new UnsupportedOperationException();
    }

    // --- [ opus_head_parse ] ---

    /** {@code int opus_head_parse(OpusHead * _head, unsigned char const * _data, size_t _len)} */
    public static int opus_head_parse(@NativeType("OpusHead *") OpusHead _head, @NativeType("unsigned char const *") ByteBuffer _data) {
        return $.head_parse(_head.address(), memAddress(_data), (long)_data.remaining());
    }

    // --- [ opus_granule_sample ] ---

    /** {@code ogg_int64_t opus_granule_sample(OpusHead const * _head, ogg_int64_t _gp)} */
    public static @NativeType("ogg_int64_t") long opus_granule_sample(@NativeType("OpusHead const *") OpusHead _head, @NativeType("ogg_int64_t") long _gp) {
        return $.granule_sample(_head.address(), _gp);
    }

    // --- [ opus_tags_parse ] ---

    /** {@code int opus_tags_parse(OpusTags * _tags, unsigned char const * _data, size_t _len)} */
    public static int opus_tags_parse(@Nullable @NativeType("OpusTags *") OpusTags _tags, @NativeType("unsigned char const *") ByteBuffer _data) {
        return $.tags_parse(memAddressSafe(_tags), memAddress(_data), (long)_data.remaining());
    }

    // --- [ opus_tags_copy ] ---

    /** {@code int opus_tags_copy(OpusTags * _dst, OpusTags const * _src)} */
    public static int opus_tags_copy(@NativeType("OpusTags *") OpusTags _dst, @NativeType("OpusTags const *") OpusTags _src) {
        return $.tags_copy(_dst.address(), _src.address());
    }

    // --- [ opus_tags_init ] ---

    /** {@code void opus_tags_init(OpusTags * _tags)} */
    public static void opus_tags_init(@NativeType("OpusTags *") OpusTags _tags) {
        $.tags_init(_tags.address());
    }

    // --- [ opus_tags_add ] ---

    /** {@code int opus_tags_add(OpusTags * _tags, char const * _tag, char const * _value)} */
    public static int opus_tags_add(@NativeType("OpusTags *") OpusTags _tags, @NativeType("char const *") ByteBuffer _tag, @NativeType("char const *") ByteBuffer _value) {
        if (CHECKS) {
            checkNT1(_tag);
            checkNT1(_value);
        }
        return $.tags_add(_tags.address(), memAddress(_tag), memAddress(_value));
    }

    /** {@code int opus_tags_add(OpusTags * _tags, char const * _tag, char const * _value)} */
    public static int opus_tags_add(@NativeType("OpusTags *") OpusTags _tags, @NativeType("char const *") CharSequence _tag, @NativeType("char const *") CharSequence _value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(_tag, true);
            var _tagEncoded = stack.getPointerAddress();
            stack.nUTF8(_value, true);
            var _valueEncoded = stack.getPointerAddress();
            return $.tags_add(_tags.address(), _tagEncoded, _valueEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ opus_tags_add_comment ] ---

    /** {@code int opus_tags_add_comment(OpusTags * _tags, char const * _comment)} */
    public static int opus_tags_add_comment(@NativeType("OpusTags *") OpusTags _tags, @NativeType("char const *") ByteBuffer _comment) {
        if (CHECKS) {
            checkNT1(_comment);
        }
        return $.tags_add_comment(_tags.address(), memAddress(_comment));
    }

    /** {@code int opus_tags_add_comment(OpusTags * _tags, char const * _comment)} */
    public static int opus_tags_add_comment(@NativeType("OpusTags *") OpusTags _tags, @NativeType("char const *") CharSequence _comment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(_comment, true);
            var _commentEncoded = stack.getPointerAddress();
            return $.tags_add_comment(_tags.address(), _commentEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ opus_tags_set_binary_suffix ] ---

    /** {@code int opus_tags_set_binary_suffix(OpusTags * _tags, unsigned char const * _data, int _len)} */
    public static int opus_tags_set_binary_suffix(@NativeType("OpusTags *") OpusTags _tags, @Nullable @NativeType("unsigned char const *") ByteBuffer _data) {
        return $.tags_set_binary_suffix(_tags.address(), memAddressSafe(_data), remainingSafe(_data));
    }

    // --- [ opus_tags_query ] ---

    /** {@code char const * opus_tags_query(OpusTags const * _tags, char const * _tag, int _count)} */
    public static @Nullable @NativeType("char const *") String opus_tags_query(@NativeType("OpusTags const *") OpusTags _tags, @NativeType("char const *") ByteBuffer _tag, int _count) {
        if (CHECKS) {
            checkNT1(_tag);
        }
        var __result = $.tags_query(_tags.address(), memAddress(_tag), _count);
        return memUTF8Safe(__result);
    }

    /** {@code char const * opus_tags_query(OpusTags const * _tags, char const * _tag, int _count)} */
    public static @Nullable @NativeType("char const *") String opus_tags_query(@NativeType("OpusTags const *") OpusTags _tags, @NativeType("char const *") CharSequence _tag, int _count) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(_tag, true);
            var _tagEncoded = stack.getPointerAddress();
            var __result = $.tags_query(_tags.address(), _tagEncoded, _count);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ opus_tags_query_count ] ---

    /** {@code int opus_tags_query_count(OpusTags const * _tags, char const * _tag)} */
    public static int opus_tags_query_count(@NativeType("OpusTags const *") OpusTags _tags, @NativeType("char const *") ByteBuffer _tag) {
        if (CHECKS) {
            checkNT1(_tag);
        }
        return $.tags_query_count(_tags.address(), memAddress(_tag));
    }

    /** {@code int opus_tags_query_count(OpusTags const * _tags, char const * _tag)} */
    public static int opus_tags_query_count(@NativeType("OpusTags const *") OpusTags _tags, @NativeType("char const *") CharSequence _tag) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(_tag, true);
            var _tagEncoded = stack.getPointerAddress();
            return $.tags_query_count(_tags.address(), _tagEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ opus_tags_get_binary_suffix ] ---

    /** {@code unsigned char const * opus_tags_get_binary_suffix(OpusTags const * _tags, int * _len)} */
    public static @Nullable @NativeType("unsigned char const *") ByteBuffer opus_tags_get_binary_suffix(@NativeType("OpusTags const *") OpusTags _tags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var _len = stack.callocInt(1);
        try {
            var __result = $.tags_get_binary_suffix(_tags.address(), memAddress(_len));
            return memByteBufferSafe(__result, _len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ opus_tags_get_album_gain ] ---

    /** {@code int opus_tags_get_album_gain(OpusTags const * _tags, int * _gain_q8)} */
    public static int opus_tags_get_album_gain(@NativeType("OpusTags const *") OpusTags _tags, @NativeType("int *") IntBuffer _gain_q8) {
        if (CHECKS) {
            check(_gain_q8, 1);
        }
        return $.tags_get_album_gain(_tags.address(), memAddress(_gain_q8));
    }

    // --- [ opus_tags_get_track_gain ] ---

    /** {@code int opus_tags_get_track_gain(OpusTags const * _tags, int * _gain_q8)} */
    public static int opus_tags_get_track_gain(@NativeType("OpusTags const *") OpusTags _tags, @NativeType("int *") IntBuffer _gain_q8) {
        if (CHECKS) {
            check(_gain_q8, 1);
        }
        return $.tags_get_track_gain(_tags.address(), memAddress(_gain_q8));
    }

    // --- [ opus_tags_clear ] ---

    /** {@code void opus_tags_clear(OpusTags * _tags)} */
    public static void opus_tags_clear(@NativeType("OpusTags *") OpusTags _tags) {
        $.tags_clear(_tags.address());
    }

    // --- [ opus_tagcompare ] ---

    /** {@code int opus_tagcompare(char const * _tag_name, char const * _comment)} */
    public static int opus_tagcompare(@NativeType("char const *") ByteBuffer _tag_name, @NativeType("char const *") ByteBuffer _comment) {
        if (CHECKS) {
            checkNT1(_tag_name);
            checkNT1(_comment);
        }
        return $.tagcompare(memAddress(_tag_name), memAddress(_comment));
    }

    /** {@code int opus_tagcompare(char const * _tag_name, char const * _comment)} */
    public static int opus_tagcompare(@NativeType("char const *") CharSequence _tag_name, @NativeType("char const *") CharSequence _comment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(_tag_name, true);
            var _tag_nameEncoded = stack.getPointerAddress();
            stack.nUTF8(_comment, true);
            var _commentEncoded = stack.getPointerAddress();
            return $.tagcompare(_tag_nameEncoded, _commentEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ opus_tagncompare ] ---

    /** {@code int opus_tagncompare(char const * _tag_name, int _tag_len, char const * _comment)} */
    public static int opus_tagncompare(@NativeType("char const *") ByteBuffer _tag_name, @NativeType("char const *") ByteBuffer _comment) {
        if (CHECKS) {
            checkNT1(_comment);
        }
        return $.tagncompare(memAddress(_tag_name), _tag_name.remaining(), memAddress(_comment));
    }

    /** {@code int opus_tagncompare(char const * _tag_name, int _tag_len, char const * _comment)} */
    public static int opus_tagncompare(@NativeType("char const *") CharSequence _tag_name, @NativeType("char const *") CharSequence _comment) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var _tag_nameEncodedLength = stack.nASCII(_tag_name, false);
            var _tag_nameEncoded = stack.getPointerAddress();
            stack.nUTF8(_comment, true);
            var _commentEncoded = stack.getPointerAddress();
            return $.tagncompare(_tag_nameEncoded, _tag_nameEncodedLength, _commentEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ opus_picture_tag_parse ] ---

    /** {@code int opus_picture_tag_parse(OpusPictureTag * _pic, char const * _tag)} */
    public static int opus_picture_tag_parse(@NativeType("OpusPictureTag *") OpusPictureTag _pic, @NativeType("char const *") ByteBuffer _tag) {
        if (CHECKS) {
            checkNT1(_tag);
        }
        return $.picture_tag_parse(_pic.address(), memAddress(_tag));
    }

    /** {@code int opus_picture_tag_parse(OpusPictureTag * _pic, char const * _tag)} */
    public static int opus_picture_tag_parse(@NativeType("OpusPictureTag *") OpusPictureTag _pic, @NativeType("char const *") CharSequence _tag) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(_tag, true);
            var _tagEncoded = stack.getPointerAddress();
            return $.picture_tag_parse(_pic.address(), _tagEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ opus_picture_tag_init ] ---

    /** {@code void opus_picture_tag_init(OpusPictureTag * _pic)} */
    public static void opus_picture_tag_init(@NativeType("OpusPictureTag *") OpusPictureTag _pic) {
        $.picture_tag_init(_pic.address());
    }

    // --- [ opus_picture_tag_clear ] ---

    /** {@code void opus_picture_tag_clear(OpusPictureTag * _pic)} */
    public static void opus_picture_tag_clear(@NativeType("OpusPictureTag *") OpusPictureTag _pic) {
        $.picture_tag_clear(_pic.address());
    }

    // --- [ op_fopen ] ---

    /** {@code void * op_fopen(OpusFileCallbacks * _cb, char const * _path, char const * _mode)} */
    public static @NativeType("void *") long op_fopen(@NativeType("OpusFileCallbacks *") OpusFileCallbacks _cb, @NativeType("char const *") ByteBuffer _path, @NativeType("char const *") ByteBuffer _mode) {
        if (CHECKS) {
            checkNT1(_path);
            checkNT1(_mode);
        }
        return $.op_fopen(_cb.address(), memAddress(_path), memAddress(_mode));
    }

    /** {@code void * op_fopen(OpusFileCallbacks * _cb, char const * _path, char const * _mode)} */
    public static @NativeType("void *") long op_fopen(@NativeType("OpusFileCallbacks *") OpusFileCallbacks _cb, @NativeType("char const *") CharSequence _path, @NativeType("char const *") CharSequence _mode) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(_path, true);
            var _pathEncoded = stack.getPointerAddress();
            stack.nASCII(_mode, true);
            var _modeEncoded = stack.getPointerAddress();
            return $.op_fopen(_cb.address(), _pathEncoded, _modeEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ op_fdopen ] ---

    /** {@code void * op_fdopen(OpusFileCallbacks * _cb, int _fd, char const * _mode)} */
    public static @NativeType("void *") long op_fdopen(@NativeType("OpusFileCallbacks *") OpusFileCallbacks _cb, int _fd, @NativeType("char const *") ByteBuffer _mode) {
        if (CHECKS) {
            checkNT1(_mode);
        }
        return $.op_fdopen(_cb.address(), _fd, memAddress(_mode));
    }

    /** {@code void * op_fdopen(OpusFileCallbacks * _cb, int _fd, char const * _mode)} */
    public static @NativeType("void *") long op_fdopen(@NativeType("OpusFileCallbacks *") OpusFileCallbacks _cb, int _fd, @NativeType("char const *") CharSequence _mode) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(_mode, true);
            var _modeEncoded = stack.getPointerAddress();
            return $.op_fdopen(_cb.address(), _fd, _modeEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ op_freopen ] ---

    /** {@code void * op_freopen(OpusFileCallbacks * _cb, char const * _path, char const * _mode, void * _stream)} */
    public static @NativeType("void *") long op_freopen(@NativeType("OpusFileCallbacks *") OpusFileCallbacks _cb, @NativeType("char const *") ByteBuffer _path, @NativeType("char const *") ByteBuffer _mode, @NativeType("void *") long _stream) {
        if (CHECKS) {
            checkNT1(_path);
            checkNT1(_mode);
        }
        return $.op_freopen(_cb.address(), memAddress(_path), memAddress(_mode), _stream);
    }

    /** {@code void * op_freopen(OpusFileCallbacks * _cb, char const * _path, char const * _mode, void * _stream)} */
    public static @NativeType("void *") long op_freopen(@NativeType("OpusFileCallbacks *") OpusFileCallbacks _cb, @NativeType("char const *") CharSequence _path, @NativeType("char const *") CharSequence _mode, @NativeType("void *") long _stream) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(_path, true);
            var _pathEncoded = stack.getPointerAddress();
            stack.nASCII(_mode, true);
            var _modeEncoded = stack.getPointerAddress();
            return $.op_freopen(_cb.address(), _pathEncoded, _modeEncoded, _stream);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ op_mem_stream_create ] ---

    /** {@code void * op_mem_stream_create(OpusFileCallbacks * _cb, unsigned char const * _data, size_t _size)} */
    public static @NativeType("void *") long op_mem_stream_create(@NativeType("OpusFileCallbacks *") OpusFileCallbacks _cb, @NativeType("unsigned char const *") ByteBuffer _data) {
        return $.op_mem_stream_create(_cb.address(), memAddress(_data), (long)_data.remaining());
    }

    // --- [ op_test ] ---

    /** {@code int op_test(OpusHead * _head, unsigned char const * _initial_data, size_t _initial_bytes)} */
    public static int op_test(@Nullable @NativeType("OpusHead *") OpusHead _head, @NativeType("unsigned char const *") ByteBuffer _initial_data) {
        return $.op_test(memAddressSafe(_head), memAddress(_initial_data), (long)_initial_data.remaining());
    }

    // --- [ op_open_file ] ---

    /** {@code OggOpusFile * op_open_file(char const * _path, int * _error)} */
    public static @NativeType("OggOpusFile *") long op_open_file(@NativeType("char const *") ByteBuffer _path, @Nullable @NativeType("int *") IntBuffer _error) {
        if (CHECKS) {
            checkNT1(_path);
            checkSafe(_error, 1);
        }
        return $.op_open_file(memAddress(_path), memAddressSafe(_error));
    }

    /** {@code OggOpusFile * op_open_file(char const * _path, int * _error)} */
    public static @NativeType("OggOpusFile *") long op_open_file(@NativeType("char const *") CharSequence _path, @Nullable @NativeType("int *") IntBuffer _error) {
        if (CHECKS) {
            checkSafe(_error, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(_path, true);
            var _pathEncoded = stack.getPointerAddress();
            return $.op_open_file(_pathEncoded, memAddressSafe(_error));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ op_open_memory ] ---

    /** {@code OggOpusFile * op_open_memory(unsigned char const * _data, size_t _size, int * _error)} */
    public static @NativeType("OggOpusFile *") long op_open_memory(@NativeType("unsigned char const *") ByteBuffer _data, @Nullable @NativeType("int *") IntBuffer _error) {
        if (CHECKS) {
            checkSafe(_error, 1);
        }
        return $.op_open_memory(memAddress(_data), (long)_data.remaining(), memAddressSafe(_error));
    }

    // --- [ op_open_callbacks ] ---

    /** {@code OggOpusFile * op_open_callbacks(void * _stream, OpusFileCallbacks const * _cb, unsigned char const * _initial_data, size_t _initial_bytes, int * _error)} */
    public static long nop_open_callbacks(long _stream, long _cb, long _initial_data, long _initial_bytes, long _error) {
        if (CHECKS) {
            OpusFileCallbacks.validate(_cb);
        }
        return $.op_open_callbacks(_stream, _cb, _initial_data, _initial_bytes, _error);
    }

    /** {@code OggOpusFile * op_open_callbacks(void * _stream, OpusFileCallbacks const * _cb, unsigned char const * _initial_data, size_t _initial_bytes, int * _error)} */
    public static @NativeType("OggOpusFile *") long op_open_callbacks(@NativeType("void *") long _stream, @NativeType("OpusFileCallbacks const *") OpusFileCallbacks _cb, @NativeType("unsigned char const *") ByteBuffer _initial_data, @Nullable @NativeType("int *") IntBuffer _error) {
        if (CHECKS) {
            checkSafe(_error, 1);
        }
        return nop_open_callbacks(_stream, _cb.address(), memAddress(_initial_data), _initial_data.remaining(), memAddressSafe(_error));
    }

    // --- [ op_test_file ] ---

    /** {@code OggOpusFile * op_test_file(char const * _path, int * _error)} */
    public static @NativeType("OggOpusFile *") long op_test_file(@NativeType("char const *") ByteBuffer _path, @Nullable @NativeType("int *") IntBuffer _error) {
        if (CHECKS) {
            checkNT1(_path);
            checkSafe(_error, 1);
        }
        return $.op_test_file(memAddress(_path), memAddressSafe(_error));
    }

    /** {@code OggOpusFile * op_test_file(char const * _path, int * _error)} */
    public static @NativeType("OggOpusFile *") long op_test_file(@NativeType("char const *") CharSequence _path, @Nullable @NativeType("int *") IntBuffer _error) {
        if (CHECKS) {
            checkSafe(_error, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(_path, true);
            var _pathEncoded = stack.getPointerAddress();
            return $.op_test_file(_pathEncoded, memAddressSafe(_error));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ op_test_memory ] ---

    /** {@code OggOpusFile * op_test_memory(unsigned char const * _data, size_t _size, int * _error)} */
    public static @NativeType("OggOpusFile *") long op_test_memory(@NativeType("unsigned char const *") ByteBuffer _data, @Nullable @NativeType("int *") IntBuffer _error) {
        if (CHECKS) {
            checkSafe(_error, 1);
        }
        return $.op_test_memory(memAddress(_data), (long)_data.remaining(), memAddressSafe(_error));
    }

    // --- [ op_test_callbacks ] ---

    /** {@code OggOpusFile * op_test_callbacks(void * _stream, OpusFileCallbacks const * _cb, unsigned char const * _initial_data, size_t _initial_bytes, int * _error)} */
    public static long nop_test_callbacks(long _stream, long _cb, long _initial_data, long _initial_bytes, long _error) {
        if (CHECKS) {
            OpusFileCallbacks.validate(_cb);
        }
        return $.op_test_callbacks(_stream, _cb, _initial_data, _initial_bytes, _error);
    }

    /** {@code OggOpusFile * op_test_callbacks(void * _stream, OpusFileCallbacks const * _cb, unsigned char const * _initial_data, size_t _initial_bytes, int * _error)} */
    public static @NativeType("OggOpusFile *") long op_test_callbacks(@NativeType("void *") long _stream, @NativeType("OpusFileCallbacks const *") OpusFileCallbacks _cb, @NativeType("unsigned char const *") ByteBuffer _initial_data, @Nullable @NativeType("int *") IntBuffer _error) {
        if (CHECKS) {
            checkSafe(_error, 1);
        }
        return nop_test_callbacks(_stream, _cb.address(), memAddress(_initial_data), _initial_data.remaining(), memAddressSafe(_error));
    }

    // --- [ op_test_open ] ---

    /** {@code int op_test_open(OggOpusFile * _of)} */
    public static int op_test_open(@NativeType("OggOpusFile *") long _of) {
        return $.op_test_open(_of);
    }

    // --- [ op_free ] ---

    /** {@code void op_free(OggOpusFile * _of)} */
    public static void op_free(@NativeType("OggOpusFile *") long _of) {
        $.op_free(_of);
    }

    // --- [ op_seekable ] ---

    /** {@code int op_seekable(OggOpusFile const * _of)} */
    public static @NativeType("int") boolean op_seekable(@NativeType("OggOpusFile const *") long _of) {
        return $.op_seekable(_of);
    }

    // --- [ op_link_count ] ---

    /** {@code int op_link_count(OggOpusFile const * _of)} */
    public static int op_link_count(@NativeType("OggOpusFile const *") long _of) {
        return $.op_link_count(_of);
    }

    // --- [ op_serialno ] ---

    /** {@code opus_uint32 op_serialno(OggOpusFile const * _of, int _li)} */
    public static @NativeType("opus_uint32") int op_serialno(@NativeType("OggOpusFile const *") long _of, int _li) {
        return $.op_serialno(_of, _li);
    }

    // --- [ op_channel_count ] ---

    /** {@code int op_channel_count(OggOpusFile const * _of, int _li)} */
    public static int op_channel_count(@NativeType("OggOpusFile const *") long _of, int _li) {
        return $.op_channel_count(_of, _li);
    }

    // --- [ op_raw_total ] ---

    /** {@code long long op_raw_total(OggOpusFile const * _of, int _li)} */
    public static @NativeType("long long") long op_raw_total(@NativeType("OggOpusFile const *") long _of, int _li) {
        return $.op_raw_total(_of, _li);
    }

    // --- [ op_pcm_total ] ---

    /** {@code ogg_int64_t op_pcm_total(OggOpusFile const * _of, int _li)} */
    public static @NativeType("ogg_int64_t") long op_pcm_total(@NativeType("OggOpusFile const *") long _of, int _li) {
        return $.op_pcm_total(_of, _li);
    }

    // --- [ op_head ] ---

    /** {@code OpusHead const * op_head(OggOpusFile const * _of, int _li)} */
    public static @Nullable @NativeType("OpusHead const *") OpusHead op_head(@NativeType("OggOpusFile const *") long _of, int _li) {
        var __result = $.op_head(_of, _li);
        return OpusHead.createSafe(__result);
    }

    // --- [ op_tags ] ---

    /** {@code OpusTags const * op_tags(OggOpusFile const * _of, int _li)} */
    public static @Nullable @NativeType("OpusTags const *") OpusTags op_tags(@NativeType("OggOpusFile const *") long _of, int _li) {
        var __result = $.op_tags(_of, _li);
        return OpusTags.createSafe(__result);
    }

    // --- [ op_current_link ] ---

    /** {@code int op_current_link(OggOpusFile const * _of)} */
    public static int op_current_link(@NativeType("OggOpusFile const *") long _of) {
        return $.op_current_link(_of);
    }

    // --- [ op_bitrate ] ---

    /** {@code opus_int32 op_bitrate(OggOpusFile const * _of, int _li)} */
    public static @NativeType("opus_int32") int op_bitrate(@NativeType("OggOpusFile const *") long _of, int _li) {
        return $.op_bitrate(_of, _li);
    }

    // --- [ op_bitrate_instant ] ---

    /** {@code opus_int32 op_bitrate_instant(OggOpusFile * _of)} */
    public static @NativeType("opus_int32") int op_bitrate_instant(@NativeType("OggOpusFile *") long _of) {
        return $.op_bitrate_instant(_of);
    }

    // --- [ op_raw_tell ] ---

    /** {@code long long op_raw_tell(OggOpusFile const * _of)} */
    public static @NativeType("long long") long op_raw_tell(@NativeType("OggOpusFile const *") long _of) {
        return $.op_raw_tell(_of);
    }

    // --- [ op_pcm_tell ] ---

    /** {@code ogg_int64_t op_pcm_tell(OggOpusFile const * _of)} */
    public static @NativeType("ogg_int64_t") long op_pcm_tell(@NativeType("OggOpusFile const *") long _of) {
        return $.op_pcm_tell(_of);
    }

    // --- [ op_raw_seek ] ---

    /** {@code int op_raw_seek(OggOpusFile * _of, long long _byte_offset)} */
    public static int op_raw_seek(@NativeType("OggOpusFile *") long _of, @NativeType("long long") long _byte_offset) {
        return $.op_raw_seek(_of, _byte_offset);
    }

    // --- [ op_pcm_seek ] ---

    /** {@code int op_pcm_seek(OggOpusFile * _of, ogg_int64_t _pcm_offset)} */
    public static int op_pcm_seek(@NativeType("OggOpusFile *") long _of, @NativeType("ogg_int64_t") long _pcm_offset) {
        return $.op_pcm_seek(_of, _pcm_offset);
    }

    // --- [ op_set_decode_callback ] ---

    /** {@code void op_set_decode_callback(OggOpusFile * _of, op_decode_cb_func _decode_cb, void * _ctx)} */
    public static void op_set_decode_callback(@NativeType("OggOpusFile *") long _of, @NativeType("op_decode_cb_func") OPDecodeCBFunc _decode_cb, @NativeType("void *") long _ctx) {
        $.op_set_decode_callback(_of, _decode_cb.address(), _ctx);
    }

    // --- [ op_set_gain_offset ] ---

    /** {@code int op_set_gain_offset(OggOpusFile * _of, int _gain_type, opus_int32 _gain_offset_q8)} */
    public static int op_set_gain_offset(@NativeType("OggOpusFile *") long _of, int _gain_type, @NativeType("opus_int32") int _gain_offset_q8) {
        return $.op_set_gain_offset(_of, _gain_type, _gain_offset_q8);
    }

    // --- [ op_set_dither_enabled ] ---

    /** {@code void op_set_dither_enabled(OggOpusFile * _of, int _enabled)} */
    public static void op_set_dither_enabled(@NativeType("OggOpusFile *") long _of, @NativeType("int") boolean _enabled) {
        $.op_set_dither_enabled(_of, _enabled);
    }

    // --- [ op_read ] ---

    /** {@code int op_read(OggOpusFile * _of, opus_int16 * _pcm, int _buf_size, int * _li)} */
    public static int op_read(@NativeType("OggOpusFile *") long _of, @NativeType("opus_int16 *") ShortBuffer _pcm, @Nullable @NativeType("int *") IntBuffer _li) {
        if (CHECKS) {
            checkSafe(_li, 1);
        }
        return $.op_read(_of, memAddress(_pcm), _pcm.remaining(), memAddressSafe(_li));
    }

    // --- [ op_read_float ] ---

    /** {@code int op_read_float(OggOpusFile * _of, float * _pcm, int _buf_size, int * _li)} */
    public static int op_read_float(@NativeType("OggOpusFile *") long _of, @NativeType("float *") FloatBuffer _pcm, @Nullable @NativeType("int *") IntBuffer _li) {
        if (CHECKS) {
            checkSafe(_li, 1);
        }
        return $.op_read_float(_of, memAddress(_pcm), _pcm.remaining(), memAddressSafe(_li));
    }

    // --- [ op_read_stereo ] ---

    /** {@code int op_read_stereo(OggOpusFile * _of, opus_int16 * _pcm, int _buf_size)} */
    public static int op_read_stereo(@NativeType("OggOpusFile *") long _of, @NativeType("opus_int16 *") ShortBuffer _pcm) {
        return $.op_read_stereo(_of, memAddress(_pcm), _pcm.remaining());
    }

    // --- [ op_read_float_stereo ] ---

    /** {@code int op_read_float_stereo(OggOpusFile * _of, float * _pcm, int _buf_size)} */
    public static int op_read_float_stereo(@NativeType("OggOpusFile *") long _of, @NativeType("float *") FloatBuffer _pcm) {
        return $.op_read_float_stereo(_of, memAddress(_pcm), _pcm.remaining());
    }

}