/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.util.lz4;

import org.testng.annotations.*;

import java.lang.foreign.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.util.lz4.LZ4.*;
import static org.lwjgl.util.lz4.LZ4Frame.*;
import static org.lwjgl.util.lz4.LZ4HC.*;
import static org.testng.Assert.*;

@Test
public class LZ4Test {

    public void testNativeConstants() {
        assertEquals(LZ4_versionNumber(), LZ4_VERSION_NUMBER);
        assertEquals(LZ4_versionString(), LZ4_VERSION_STRING);
        assertEquals(LZ4_DECODER_RING_BUFFER_SIZE(65536), LZ4_decoderRingBufferSize(65536));
        assertEquals(LZ4StreamHC.SIZEOF, LZ4_sizeofStateHC());
    }

    public void testHCWorkspace() {
        var state = memAlloc(LZ4_STREAMHC_EXTSIZE);
        try {
            var stream = LZ4StreamHC.create(memAddress(state));
            assertEquals(LZ4_initStreamHC(state.limit(LZ4_STREAMHC_MINSIZE)), stream.address());
            assertEquals(stream.internal_donotuse().hasWorkspace(), 0);
            assertEquals(LZ4_initStreamHC(state.clear()), stream.address());
            assertEquals(stream.internal_donotuse().hasWorkspace(), 1);
        } finally {
            memFree(state);
        }
    }

    public void testMultithreadedFrame() {
        assertTrue(LZ4F_getMaxNbWorkers() >= 2);

        var cctx = LZ4F_createCompressionContext_advanced(LZ4F_defaultCMem, LZ4F_VERSION);
        var dctx = LZ4F_createDecompressionContext_advanced(LZ4F_defaultCMem, LZ4F_VERSION);
        try (var stack = stackPush(); var arena = Arena.ofConfined()) {
            // Three full 1 MiB jobs and a partial job for compressEnd.
            var src = arena.allocate(3 * 1024 * 1024 + 37).asByteBuffer();
            for (var i = 0; i < src.capacity(); i++) {
                src.put(i, (byte)((i >>> 12) + i % 251));
            }

            var prefs = LZ4FPreferences.calloc(stack).compressionLevel(LZ4HC_CLEVEL_OPT_MIN);
            prefs.frameInfo()
                .blockSizeID(LZ4F_max64KB)
                .contentSize(src.remaining())
                .blockChecksumFlag(LZ4F_blockChecksumEnabled)
                .contentChecksumFlag(LZ4F_contentChecksumEnabled);

            var blockSize = checkSize(LZ4F_getBlockSize(LZ4F_max64KB));
            var bound     = checkSize(LZ4F_compressFrameBound(src.remaining(), prefs));
            var reference = arena.allocate(bound).asByteBuffer();
            var frame     = arena.allocate(bound).asByteBuffer();
            var decoded   = arena.allocate(src.remaining()).asByteBuffer();

            for (var mode : new int[] { LZ4F_blockIndependent, LZ4F_blockLinked }) {
                // Linked blocks restart with a dictionary at each job boundary only in worker mode.
                prefs.frameInfo().blockMode(mode);
                prefs.nbWorkers(mode == LZ4F_blockIndependent ? 0 : 1);
                reference.clear();
                reference.limit(checkSize(LZ4F_compressFrame(reference, src, prefs)));

                frame.clear();
                frame.position(checkSize(LZ4F_compressBegin(cctx, frame, prefs.nbWorkers(2))));
                // A full block is buffered until the first job is complete.
                assertEquals(LZ4F_compressUpdate(cctx, frame, src.slice(0, blockSize), null), 0L);
                var rest = src.slice(blockSize, src.remaining() - blockSize);
                frame.position(frame.position() + checkSize(LZ4F_compressUpdate(cctx, frame, rest, null)));
                frame.position(frame.position() + checkSize(LZ4F_compressEnd(cctx, frame, null))).flip();
                assertEquals(frame, reference);

                memSet(decoded, 0);
                var srcSize = stack.pointers(frame.remaining());
                var dstSize = stack.pointers(decoded.remaining());
                assertEquals(LZ4F_decompress(dctx, decoded, dstSize, frame, srcSize, null), 0L);
                assertEquals(srcSize.get(0), frame.remaining());
                assertEquals(dstSize.get(0), src.remaining());
                assertEquals(decoded, src);
            }
        } finally {
            LZ4F_freeDecompressionContext(dctx);
            LZ4F_freeCompressionContext(cctx);
        }
    }

    public void testResumeFrame() {
        var cctx = LZ4F_createCompressionContext_advanced(LZ4F_defaultCMem, LZ4F_VERSION);
        var dctx = LZ4F_createDecompressionContext_advanced(LZ4F_defaultCMem, LZ4F_VERSION);
        try (var stack = stackPush()) {
            assertTrue(LZ4F_cctx_size(cctx) > 0);
            assertTrue(LZ4F_dctx_size(dctx) > 0);

            var first  = stack.calloc(256);
            var second = stack.calloc(256);
            second.putInt(0, 42);

            var prefs = LZ4FPreferences.calloc(stack).autoFlush(true).nbWorkers(1);
            prefs.frameInfo().blockMode(LZ4F_blockIndependent).contentSize(first.remaining() + second.remaining());
            var options = LZ4FCompressOptions.calloc(stack).stableSrc(LZ4F_srcStableUntilFlush).uncompressed(true);

            var frame = stack.malloc(1024);
            frame.position(checkSize(LZ4F_compressBegin(cctx, frame, prefs)));
            frame.position(frame.position() + checkSize(LZ4F_compressUpdate(cctx, frame, first, null)));
            var offset = frame.position();
            var size   = checkSize(LZ4F_compressUpdate(cctx, frame, second, options));
            assertEquals(size, LZ4F_BLOCK_HEADER_SIZE + second.remaining());
            frame.position(offset + size);
            frame.position(frame.position() + checkSize(LZ4F_compressEnd(cctx, frame, null))).flip();

            var info = LZ4FFrameInfo.malloc(stack);
            var srcSize = stack.pointers(frame.remaining());
            checkSize(LZ4F_getFrameInfo(dctx, info, frame, srcSize));
            assertEquals(LZ4F_resumeFrame(dctx, info, first.remaining(), null), 0L);

            frame.position(offset);
            srcSize.put(0, frame.remaining());
            var decoded = stack.malloc(second.remaining());
            var dstSize = stack.pointers(decoded.remaining());
            assertEquals(LZ4F_decompress(dctx, decoded, dstSize, frame, srcSize, null), 0L);
            assertEquals(dstSize.get(0), second.remaining());
            assertEquals(decoded, second);
        } finally {
            LZ4F_freeDecompressionContext(dctx);
            LZ4F_freeCompressionContext(cctx);
        }
    }

    private static int checkSize(long result) {
        if (LZ4F_isError(result)) {
            fail(LZ4F_getErrorName(result));
        }
        return (int)result;
    }
}