/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.util.meshoptimizer;

import org.lwjgl.system.*;
import org.testng.annotations.*;

import java.nio.*;
import java.util.concurrent.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.util.meshoptimizer.MeshOptimizer.*;
import static org.testng.Assert.*;

@Test
public class MeshOptimizerTest {

    private static final int[] BITS = {6, 8, 10, 12, 14, 16};

    public void testMeshletDecoding() {
        try (MemoryStack stack = stackPush()) {
            ByteBuffer encoded = stack.malloc((int)meshopt_encodeMeshletBound(3, 1));
            long encodedSize = meshopt_encodeMeshlet(encoded, stack.ints(10, 20, 30), stack.bytes((byte)0, (byte)1, (byte)2));
            assertTrue(encodedSize > 0L);
            encoded.limit((int)encodedSize);

            ByteBuffer vertices = stack.malloc(12);
            ByteBuffer triangles = stack.malloc(8);
            vertices.putInt(8, 0x7BADF00D);
            triangles.putInt(4, 0x7BADF00D);

            assertThrows(IllegalArgumentException.class, () ->
                meshopt_decodeMeshlet((ByteBuffer)vertices.duplicate().limit(7), 3, 2, (ByteBuffer)triangles.duplicate().limit(4), 1, 3, encoded));
            assertThrows(IllegalArgumentException.class, () ->
                meshopt_decodeMeshlet((ByteBuffer)vertices.duplicate().limit(8), 3, 2, (ByteBuffer)triangles.duplicate().limit(3), 1, 3, encoded));

            assertEquals(meshopt_decodeMeshlet((ByteBuffer)vertices.duplicate().limit(8), 3, 2, (ByteBuffer)triangles.duplicate().limit(4), 1, 3, encoded), 0);
            assertEquals(vertices.getShort(0), (short)10);
            assertEquals(vertices.getShort(2), (short)20);
            assertEquals(vertices.getShort(4), (short)30);
            assertEquals(triangles.get(0), (byte)0);
            assertEquals(triangles.get(1), (byte)1);
            assertEquals(triangles.get(2), (byte)2);
            assertEquals(vertices.getInt(8), 0x7BADF00D);
            assertEquals(triangles.getInt(4), 0x7BADF00D);

            IntBuffer rawVertices = stack.mallocInt(5);
            IntBuffer rawTriangles = stack.mallocInt(5);
            rawVertices.put(4, 0x7BADF00D);
            rawTriangles.put(4, 0x7BADF00D);

            assertThrows(IllegalArgumentException.class, () ->
                meshopt_decodeMeshletRaw((IntBuffer)rawVertices.duplicate().limit(3), 3, (IntBuffer)rawTriangles.duplicate().limit(4), 1, encoded));
            assertThrows(IllegalArgumentException.class, () ->
                meshopt_decodeMeshletRaw((IntBuffer)rawVertices.duplicate().limit(4), 3, (IntBuffer)rawTriangles.duplicate().limit(3), 1, encoded));

            assertEquals(meshopt_decodeMeshletRaw((IntBuffer)rawVertices.duplicate().limit(4), 3, (IntBuffer)rawTriangles.duplicate().limit(4), 1, encoded), 0);
            assertEquals(rawVertices.get(0), 10);
            assertEquals(rawVertices.get(1), 20);
            assertEquals(rawVertices.get(2), 30);
            assertEquals(rawTriangles.get(0), 0x020100);
            assertEquals(rawVertices.get(4), 0x7BADF00D);
            assertEquals(rawTriangles.get(4), 0x7BADF00D);
        }
    }

    public void testVertexRemap() {
        try (MemoryStack stack = stackPush()) {
            FloatBuffer positions = stack.floats(0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
            MeshoptStream.Buffer streams = MeshoptStream.malloc(1, stack)
                .data(memByteBuffer(memAddress(positions), positions.remaining() * Float.BYTES))
                .size(3 * Float.BYTES)
                .stride(3 * Float.BYTES);
            IntBuffer remap = stack.mallocInt(3);

            for (IntBuffer indices : new IntBuffer[] {null, stack.ints(0, 1, 2)}) {
                assertEquals(meshopt_generateVertexRemapMulti(remap, indices, 3, streams), 2L);
                assertEquals(remap.get(0), 0);
                assertEquals(remap.get(1), 1);
                assertEquals(remap.get(2), 0);

                assertEquals(meshopt_generateVertexRemapCustom(remap, indices, positions, 3, 3 * Float.BYTES, null, NULL), 2L);
                assertEquals(remap.get(0), 0);
                assertEquals(remap.get(1), 1);
                assertEquals(remap.get(2), 0);
            }
        }
    }

    public void testOpacityMap() {
        try (MemoryStack stack = stackPush()) {
            ByteBuffer levels = stack.malloc(1);
            IntBuffer sources = stack.mallocInt(1);
            IntBuffer indices = stack.ints(0, 1, 2);
            FloatBuffer uvs = stack.floats(0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f);

            assertEquals(meshopt_opacityMapMeasure(levels, sources, stack.mallocInt(1), indices, uvs, 3, 2 * Float.BYTES, 2, 2, 0, 0.0f), 1L);
            assertEquals(levels.get(0), (byte)0);
            assertEquals(sources.get(0), 0);

            ByteBuffer texture = stack.calloc(16);
            texture.put(3, (byte)0xFF).put(7, (byte)0xFF).put(11, (byte)0xFF).put(15, (byte)0xFF);
            texture.position(3);

            ByteBuffer result = stack.calloc((int)meshopt_opacityMapEntrySize(0, 2));
            FloatBuffer uv0 = stack.floats(0.0f, 0.0f);
            FloatBuffer uv1 = stack.floats(1.0f, 0.0f);
            FloatBuffer uv2 = stack.floats(0.0f, 1.0f);

            assertThrows(IllegalArgumentException.class, () ->
                meshopt_opacityMapRasterize(result, 0, 2, uv0, uv1, uv2, (ByteBuffer)texture.duplicate().limit(15), 4, 8, 2, 2));

            meshopt_opacityMapRasterize(result, 0, 2, uv0, uv1, uv2, texture, 4, 8, 2, 2);
            assertEquals(result.get(0), (byte)1);
        }
    }

    public void testUnorm() {
        ThreadLocalRandom rand = ThreadLocalRandom.current();

        for (int i = 0; i < 1000; i++) {
            for (int N : BITS) {
                float value = rand.nextFloat();

                int quantized = meshopt_quantizeUnorm(value, N);
                assertEquals(quantized, meshopt_quantizeUnorm_ref(value, N));

                float reconstructed = (float)quantized / ((1 << N) - 1);
                assertEquals(reconstructed, value, 1.0f / (1 << N));
            }
        }
    }

    public void testSnorm() {
        ThreadLocalRandom rand = ThreadLocalRandom.current();

        for (int i = 0; i < 1000; i++) {
            for (int N : BITS) {
                float value = (rand.nextFloat() - 0.5f) * 2.0f;

                int quantized = meshopt_quantizeSnorm(value, N);
                assertEquals(quantized, meshopt_quantizeSnorm_ref(value, N));

                float reconstructed = (float)quantized / ((1 << (N - 1)) - 1);
                assertEquals(reconstructed, value, 1.0f / (1 << (N - 1)));
            }
        }
    }

    public void testQuantizeHalf() {
        ThreadLocalRandom rand = ThreadLocalRandom.current();

        for (int i = 0; i < 10_000; i++) {
            float value = Math.max(6e-5f, rand.nextFloat() * 65504.0f);

            short quantized = meshopt_quantizeHalf(value);
            assertEquals(quantized, meshopt_quantizeHalf_ref(value));
        }
    }

    public void testQuantizeFloat() {
        ThreadLocalRandom rand = ThreadLocalRandom.current();

        for (int i = 0; i < 1000; i++) {
            for (int N : BITS) {
                float value = rand.nextFloat();

                float quantized = meshopt_quantizeFloat(value, N);
                assertEquals(quantized, meshopt_quantizeFloat_ref(value, N));
            }
        }
    }

    public void testDequantizeHalf() {
        for (int i = 0; i < 0xFFFF; i++) {
            float dequantized = meshopt_dequantizeHalf((short)i);
            assertEquals(dequantized, meshopt_dequantizeHalf_ref((short)i));
        }
    }
}