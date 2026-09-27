/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.util.opus;

import org.testng.annotations.*;

import java.lang.invoke.*;
import java.nio.*;
import java.util.*;
import java.util.function.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.util.opus.Opus.*;
import static org.lwjgl.util.opus.OpusCustom.*;
import static org.lwjgl.util.opus.OpusEnc.*;
import static org.lwjgl.util.opus.OpusFile.*;
import static org.lwjgl.util.opus.OpusMultistream.*;
import static org.lwjgl.util.opus.OpusProjection.*;
import static org.testng.Assert.*;

@Test
public class OpusTest {

    public void testFunctionPrefixes() {
        try (var stack = stackPush()) {
            var invalidHeader = stack.ASCII("not an Opus header");
            // OpusFile exports both opus_* functions and op_* prefix exceptions.
            assertEquals(opus_head_parse(OpusHead.calloc(stack), invalidHeader), OP_ENOTFORMAT);
            // op_test needs more bytes to determine the stream format.
            assertEquals(op_test(null, invalidHeader), OP_FALSE);
        }
    }

    private static ByteBuffer mapChannels(ByteBuffer mapping) {
        for (var i = 0; i < mapping.remaining(); i++) {
            mapping.put(mapping.position() + i, (byte)i);
        }
        return mapping;
    }

    /**
     * Bindings of encode/decode functions depend on internal codec state. This method tests if LWJGL reads the channel count from the correct struct offsets.
     */
    public void testChannels() {
        try (var stack = stackPush()) {
            var error = stack.callocInt(1);

            var application = OPUS_APPLICATION_AUDIO;

            testChannels(opus_encoder_create(48000, 1, application, error), error, 8, 1, Opus::opus_encoder_destroy);
            testChannels(opus_encoder_create(48000, 2, application, error), error, 8, 2, Opus::opus_encoder_destroy);
            testChannels(opus_decoder_create(48000, 1, error), error, 8, 1, Opus::opus_decoder_destroy);
            testChannels(opus_decoder_create(48000, 2, error), error, 8, 2, Opus::opus_decoder_destroy);

            testChannels(
                opus_multistream_encoder_create(48000, 1, 0, mapChannels(stack.malloc(1)), application, error),
                error, 0, 1, OpusMultistream::opus_multistream_encoder_destroy
            );
            testChannels(
                opus_multistream_encoder_create(48000, 254, 1, mapChannels(stack.malloc(255)), application, error),
                error, 0, 255, OpusMultistream::opus_multistream_encoder_destroy
            );

            long st;

            testChannels(
                st = opus_projection_ambisonics_encoder_create(48000, 9, 3, stack.mallocInt(1), stack.mallocInt(1), application, error),
                error, 8 + memGetInt(st) + memGetInt(st + 4), 9, OpusProjection::opus_projection_decoder_destroy
            );

            var mode = opus_custom_mode_create(48000, 64, error);
            check(error);
            testChannels(opus_custom_encoder_create(mode, 1, error), error, POINTER_SIZE, 1, OpusCustom::opus_custom_encoder_destroy);
            testChannels(opus_custom_encoder_create(mode, 2, error), error, POINTER_SIZE, 2, OpusCustom::opus_custom_encoder_destroy);
            testChannels(opus_custom_decoder_create(mode, 1, error), error, POINTER_SIZE + 4, 1, OpusCustom::opus_custom_decoder_destroy);
            testChannels(opus_custom_decoder_create(mode, 2, error), error, POINTER_SIZE + 4, 2, OpusCustom::opus_custom_decoder_destroy);
        }
    }

    private static void testChannels(long codec, IntBuffer error, int offset, int channels, LongConsumer destroyer) {
        check(error);
        assertNotEquals(codec, NULL);
        try {
            if (memGetInt(codec + offset) != channels) {
                throw new IllegalStateException();
            }
        } finally {
            destroyer.accept(codec);
        }
    }

    private static void check(IntBuffer error) {
        check(error.get(0));
    }

    private static void check(int error) {
        if (error != 0) {
            throw new IllegalStateException(opus_strerror(error));
        }
    }

    public void testEncoderCTL() {
        try (var stack = stackPush()) {
            var error = stack.callocInt(1);
            var pi    = stack.callocInt(1);

            var st = opus_encoder_create(48000, 2, OPUS_APPLICATION_AUDIO, error);
            check(error);

            pi.put(0, -1);
            check(opus_encoder_ctl(st, OPUS_GET_COMPLEXITY(pi)));
            assertNotEquals(pi.get(0), -1);

            check(opus_encoder_ctl(st, OPUS_SET_COMPLEXITY(1)));

            pi.put(0, -1);
            check(opus_encoder_ctl(st, OPUS_GET_COMPLEXITY(pi)));
            assertEquals(pi.get(0), 1);

            check(opus_encoder_ctl(st, OPUS_GET_SAMPLE_RATE(pi)));
            assertNotEquals(opus_encoder_ctl(st, OPUS_GET_GAIN(pi)), 0);

            check(opus_encoder_ctl(st, OPUS_RESET_STATE));
            check(opus_encoder_ctl(st, new CTLRequestV(OPUS_RESET_STATE)));

            opus_encoder_destroy(st);
        }
    }

    public void testCTLBindingLookupCaching() {
        var lookups = new HashMap<String, Integer>();
        var config = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(name -> {
            lookups.merge(name, 1, Integer::sum);
            return Opus.LIBRARY_CONFIG.getSymbolLookup().find(name);
        }).build();

        var binding = ffmGenerate(Opus.EncoderCTL.class, config);
        var projection = ffmGenerate(OpusProjection.EncoderCTL.class, config);
        assertTrue(lookups.isEmpty());

        try (var stack = stackPush()) {
            var error = stack.callocInt(1);
            var value = stack.callocInt(1);
            var encoder = opus_encoder_create(48000, 2, OPUS_APPLICATION_AUDIO, error);
            check(error);
            try {
                check(binding.ctl(encoder, OPUS_SET_COMPLEXITY_REQUEST, 0));
                check(binding.ctl(encoder, OPUS_GET_COMPLEXITY_REQUEST, memAddress(value)));
                check(binding.ctl(encoder, OPUS_RESET_STATE));
                var encoderLookups = lookups.get("opus_encoder_ctl");
                assertNotNull(encoderLookups);

                for (var i = 0; i < 5; i++) {
                    check(OPUS_SET_COMPLEXITY(i).invoke(binding, encoder));
                    check(OPUS_GET_COMPLEXITY(value).invoke(binding, encoder));
                    assertEquals(value.get(0), i);
                    check(new CTLRequestV(OPUS_RESET_STATE).invoke(binding, encoder));
                }
                assertEquals(lookups.get("opus_encoder_ctl"), encoderLookups);
            } finally {
                opus_encoder_destroy(encoder);
            }

            var projectionEncoder = opus_projection_ambisonics_encoder_create(48000, 16, 3, stack.mallocInt(1), stack.mallocInt(1), OPUS_APPLICATION_AUDIO, error);
            check(error);
            try {
                check(projection.ctl(projectionEncoder, OPUS_PROJECTION_GET_DEMIXING_MATRIX_SIZE_REQUEST, memAddress(value)));
                var matrix = stack.calloc(value.get(0));
                check(projection.ctl(projectionEncoder, OPUS_PROJECTION_GET_DEMIXING_MATRIX_REQUEST, memAddress(matrix), matrix.remaining()));
                var projectionLookups = lookups.get("opus_projection_encoder_ctl");
                assertNotNull(projectionLookups);

                for (var i = 0; i < 5; i++) {
                    check(OPUS_PROJECTION_GET_DEMIXING_MATRIX_SIZE(value).invoke(projection, projectionEncoder));
                    check(OPUS_PROJECTION_GET_DEMIXING_MATRIX(matrix).invoke(projection, projectionEncoder));
                }
                assertEquals(lookups.get("opus_projection_encoder_ctl"), projectionLookups);
                assertEquals(lookups.size(), 2);
            } finally {
                opus_projection_encoder_destroy(projectionEncoder);
            }
        }
    }

    public void testProjectionEncoderCTL() {
        try (var stack = stackPush()) {
            var error = stack.callocInt(1);

            var pi0 = stack.callocInt(1);
            var pi1 = stack.callocInt(1);

            var st = opus_projection_ambisonics_encoder_create(48000, 16, 3, pi0, pi1, OPUS_APPLICATION_AUDIO, error);
            check(error);

            try {
                var streams = pi0.get(0);
                var coupledStreams = pi1.get(0);

                check(opus_projection_encoder_ctl(st, OPUS_PROJECTION_GET_DEMIXING_MATRIX_SIZE(pi0)));
                var matrix = stack.calloc(pi0.get(0));
                check(opus_projection_encoder_ctl(st, OPUS_PROJECTION_GET_DEMIXING_MATRIX(matrix)));

                var decoder = opus_projection_decoder_create(48000, 16, streams, coupledStreams, matrix, error);
                check(error);
                try {
                    check(opus_projection_decoder_ctl(decoder, OPUS_RESET_STATE));
                    check(opus_projection_decoder_ctl(decoder, OPUS_GET_SAMPLE_RATE(pi0)));
                    assertEquals(pi0.get(0), 48000);
                } finally {
                    opus_projection_decoder_destroy(decoder);
                }
            } finally {
                opus_projection_encoder_destroy(st);
            }
        }
    }

    public void testDecoderCTL() {
        try (var stack = stackPush()) {
            var error = stack.callocInt(1);
            var pi    = stack.callocInt(1);

            var st = opus_decoder_create(48000, 2, error);
            check(error);

            check(opus_decoder_ctl(st, OPUS_RESET_STATE));
            check(opus_decoder_ctl(st, OPUS_GET_SAMPLE_RATE(pi)));
            check(opus_decoder_ctl(st, OPUS_GET_GAIN(pi)));
            check(opus_decoder_ctl(st, OPUS_SET_GAIN(256)));
            check(opus_decoder_ctl(st, OPUS_GET_GAIN(pi)));
            assertEquals(pi.get(0), 256);

            opus_decoder_destroy(st);
        }
    }

    public void testMultistreamCTL() {
        try (var stack = stackPush()) {
            var error = stack.callocInt(1);
            var value = stack.callocInt(1);
            var mapping = mapChannels(stack.malloc(1));

            var encoder = opus_multistream_encoder_create(48000, 1, 0, mapping, OPUS_APPLICATION_AUDIO, error);
            check(error);
            try {
                checkComplexity(encoder, OpusMultistream::opus_multistream_encoder_ctl, value);
                check(opus_multistream_encoder_ctl(encoder, OPUS_RESET_STATE));
            } finally {
                opus_multistream_encoder_destroy(encoder);
            }

            var decoder = opus_multistream_decoder_create(48000, 1, 0, mapping, error);
            check(error);
            try {
                check(opus_multistream_decoder_ctl(decoder, OPUS_RESET_STATE));
                check(opus_multistream_decoder_ctl(decoder, OPUS_GET_SAMPLE_RATE(value)));
                assertEquals(value.get(0), 48000);
            } finally {
                opus_multistream_decoder_destroy(decoder);
            }
        }
    }

    public void testCustomCTL() {
        try (var stack = stackPush()) {
            var error = stack.callocInt(1);
            var value = stack.callocInt(1);
            var mode = opus_custom_mode_create(48000, 64, error);
            check(error);
            try {
                var encoder = opus_custom_encoder_create(mode, 1, error);
                check(error);
                try {
                    check(opus_custom_encoder_ctl(encoder, OPUS_SET_COMPLEXITY(3)));
                    check(opus_custom_encoder_ctl(encoder, OPUS_GET_FINAL_RANGE(value)));
                    check(opus_custom_encoder_ctl(encoder, OPUS_RESET_STATE));
                } finally {
                    opus_custom_encoder_destroy(encoder);
                }

                var decoder = opus_custom_decoder_create(mode, 1, error);
                check(error);
                try {
                    check(opus_custom_decoder_ctl(decoder, OPUS_RESET_STATE));
                    check(opus_custom_decoder_ctl(decoder, OPUS_GET_FINAL_RANGE(value)));
                } finally {
                    opus_custom_decoder_destroy(decoder);
                }
            } finally {
                opus_custom_mode_destroy(mode);
            }
        }
    }

    public void testDREDDecoderCTL() {
        try (var stack = stackPush()) {
            var error = stack.callocInt(1);
            var decoder = opus_dred_decoder_create(error);
            check(error);
            try {
                assertEquals(opus_dred_decoder_ctl(decoder, Integer.MAX_VALUE), OPUS_UNIMPLEMENTED);
                assertEquals(opus_dred_decoder_ctl(decoder, new CTLRequestV(Integer.MAX_VALUE)), OPUS_UNIMPLEMENTED);
                assertEquals(opus_dred_decoder_ctl(decoder, new CTLRequestI(Integer.MAX_VALUE, 0)), OPUS_UNIMPLEMENTED);
                assertEquals(opus_dred_decoder_ctl(decoder, new CTLRequestP(Integer.MAX_VALUE, NULL)), OPUS_UNIMPLEMENTED);
                assertEquals(opus_dred_decoder_ctl(decoder, new CTLRequestPI(Integer.MAX_VALUE, NULL, 0)), OPUS_UNIMPLEMENTED);
            } finally {
                opus_dred_decoder_destroy(decoder);
            }
        }
    }

    public void testOggEncoderCTL() {
        try (var stack = stackPush()) {
            var error = stack.callocInt(1);
            var value = stack.callocInt(1);
            var comments = ope_comments_create();
            var encoder = ope_encoder_create_pull(comments, 48000, 2, 0, error);
            try {
                assertEquals(error.get(0), OPE_OK);
                assertNotEquals(encoder, NULL);
                assertEquals(ope_encoder_ctl(encoder, OPE_SET_DECISION_DELAY_REQUEST(4800)), OPE_OK);
                assertEquals(ope_encoder_ctl(encoder, OPE_GET_DECISION_DELAY_REQUEST(value)), OPE_OK);
                assertEquals(value.get(0), 4800);
                assertEquals(ope_encoder_ctl(encoder, Integer.MAX_VALUE), OPE_UNIMPLEMENTED);
            } finally {
                if (encoder != NULL) {
                    ope_encoder_destroy(encoder);
                }
                ope_comments_destroy(comments);
            }
        }
    }

    private static void checkComplexity(long encoder, BiFunction<Long, CTLRequest, Integer> ctl, IntBuffer value) {
        check(ctl.apply(encoder, OPUS_SET_COMPLEXITY(3)));
        check(ctl.apply(encoder, OPUS_GET_COMPLEXITY(value)));
        assertEquals(value.get(0), 3);
        check(ctl.apply(encoder, new CTLRequestV(OPUS_RESET_STATE)));
    }

}