/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.util.meshoptimizer;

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
        try (var stack = stackPush()) {
            var encoded = stack.malloc((int)meshopt_encodeMeshletBound(3, 1));
            var encodedSize = meshopt_encodeMeshlet(encoded, stack.ints(10, 20, 30), stack.bytes((byte)0, (byte)1, (byte)2));
            assertTrue(encodedSize > 0L);
            encoded.limit((int)encodedSize);

            var vertices = stack.malloc(12);
            var triangles = stack.malloc(8);
            vertices.putInt(8, 0x7BADF00D);
            triangles.putInt(4, 0x7BADF00D);

            assertThrows(IllegalArgumentException.class, () ->
                meshopt_decodeMeshlet(vertices.duplicate().limit(7), 3, 2, triangles.duplicate().limit(4), 1, 3, encoded));
            assertThrows(IllegalArgumentException.class, () ->
                meshopt_decodeMeshlet(vertices.duplicate().limit(8), 3, 2, triangles.duplicate().limit(3), 1, 3, encoded));

            assertEquals(meshopt_decodeMeshlet(vertices.duplicate().limit(8), 3, 2, triangles.duplicate().limit(4), 1, 3, encoded), 0);
            assertEquals(vertices.getShort(0), (short)10);
            assertEquals(vertices.getShort(2), (short)20);
            assertEquals(vertices.getShort(4), (short)30);
            assertEquals(triangles.get(0), (byte)0);
            assertEquals(triangles.get(1), (byte)1);
            assertEquals(triangles.get(2), (byte)2);
            assertEquals(vertices.getInt(8), 0x7BADF00D);
            assertEquals(triangles.getInt(4), 0x7BADF00D);

            var rawVertices = stack.mallocInt(5);
            var rawTriangles = stack.mallocInt(5);
            rawVertices.put(4, 0x7BADF00D);
            rawTriangles.put(4, 0x7BADF00D);

            assertThrows(IllegalArgumentException.class, () ->
                meshopt_decodeMeshletRaw(rawVertices.duplicate().limit(3), 3, rawTriangles.duplicate().limit(4), 1, encoded));
            assertThrows(IllegalArgumentException.class, () ->
                meshopt_decodeMeshletRaw(rawVertices.duplicate().limit(4), 3, rawTriangles.duplicate().limit(3), 1, encoded));

            assertEquals(meshopt_decodeMeshletRaw(rawVertices.duplicate().limit(4), 3, rawTriangles.duplicate().limit(4), 1, encoded), 0);
            assertEquals(rawVertices.get(0), 10);
            assertEquals(rawVertices.get(1), 20);
            assertEquals(rawVertices.get(2), 30);
            assertEquals(rawTriangles.get(0), 0x020100);
            assertEquals(rawVertices.get(4), 0x7BADF00D);
            assertEquals(rawTriangles.get(4), 0x7BADF00D);
        }
    }

    public void testVertexRemap() {
        try (var stack = stackPush()) {
            var positions = stack.floats(0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
            var streams = MeshoptStream.malloc(1, stack)
                .data(memByteBuffer(memAddress(positions), positions.remaining() * Float.BYTES))
                .size(3 * Float.BYTES)
                .stride(3 * Float.BYTES);
            var remap = stack.mallocInt(3);

            for (var indices : new IntBuffer[] {null, stack.ints(0, 1, 2)}) {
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
        try (var stack = stackPush()) {
            var levels = stack.malloc(1);
            var sources = stack.mallocInt(1);
            var indices = stack.ints(0, 1, 2);
            var uvs = stack.floats(0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f);

            assertEquals(meshopt_opacityMapMeasure(levels, sources, stack.mallocInt(1), indices, uvs, 3, 2 * Float.BYTES, 2, 2, 0, 0.0f), 1L);
            assertEquals(levels.get(0), (byte)0);
            assertEquals(sources.get(0), 0);

            var texture = stack.calloc(16);
            texture.put(3, (byte)0xFF).put(7, (byte)0xFF).put(11, (byte)0xFF).put(15, (byte)0xFF);
            texture.position(3);

            var result = stack.calloc((int)meshopt_opacityMapEntrySize(0, 2));
            var uv0 = stack.floats(0.0f, 0.0f);
            var uv1 = stack.floats(1.0f, 0.0f);
            var uv2 = stack.floats(0.0f, 1.0f);

            assertThrows(IllegalArgumentException.class, () ->
                meshopt_opacityMapRasterize(result, 0, 2, uv0, uv1, uv2, texture.duplicate().limit(15), 4, 8, 2, 2));

            meshopt_opacityMapRasterize(result, 0, 2, uv0, uv1, uv2, texture, 4, 8, 2, 2);
            assertEquals(result.get(0), (byte)1);
        }
    }

    public void testGenerateNormals() {
        try (var stack = stackPush()) {
            var positions = stack.floats(0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
            var indices = stack.ints(0, 1, 2, 2, 1, 0);
            var normals = stack.callocFloat(18);

            assertThrows(IllegalArgumentException.class, () ->
                meshopt_generateNormals(normals.duplicate().limit(8), null, positions, 3, 3 * Float.BYTES, 0.0f, 0.0f));
            assertThrows(IllegalArgumentException.class, () ->
                meshopt_generateNormals(normals.duplicate().limit(17), indices, positions, 3, 3 * Float.BYTES, 0.0f, 0.0f));

            meshopt_generateNormals(normals.duplicate().limit(9), null, positions, 3, 3 * Float.BYTES, 0.0f, 0.0f);
            for (var i = 0; i < 3; i++) {
                assertEquals(normals.get(i * 3 + 2), 1.0f, 1e-6f);
            }

            meshopt_generateNormals(normals, indices, positions, 3, 3 * Float.BYTES, 0.0f, 0.0f);
            for (var i = 0; i < 6; i++) {
                assertEquals(normals.get(i * 3 + 2), i < 3 ? 1.0f : -1.0f, 1e-6f);
            }
        }
    }

    public void testRemesh() {
        try (var stack = stackPush()) {
            var positions = stack.floats(0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
            var indices = stack.ints(0, 1, 2);
            var options = meshopt_RemeshShell | meshopt_RemeshSolve;
            var capacity = meshopt_remesh(null, indices, positions, 3, 3 * Float.BYTES, 8, options);
            assertTrue(capacity > 1);

            var triangles = stack.mallocFloat((int)capacity * 9);
            triangles.put(8, Float.NaN).put(9, Float.NaN);

            // Only one complete triangle fits.
            var bound = meshopt_remesh(triangles.duplicate().limit(17), indices, positions, 3, 3 * Float.BYTES, 8, options);
            assertTrue(Float.isFinite(triangles.get(8)));
            assertTrue(Float.isNaN(triangles.get(9)));

            var count = meshopt_remesh(triangles, indices, positions, 3, 3 * Float.BYTES, 8, options);
            assertTrue(count > 1 && count <= capacity && count <= bound);
            assertTrue(Float.isFinite(triangles.get(9)));
        }
    }

    public void testUnorm() {
        var rand = ThreadLocalRandom.current();

        for (var i = 0; i < 1000; i++) {
            for (var N : BITS) {
                var value = rand.nextFloat();

                var quantized = meshopt_quantizeUnorm(value, N);
                assertEquals(quantized, meshopt_quantizeUnorm_ref(value, N));

                var reconstructed = (float)quantized / ((1 << N) - 1);
                assertEquals(reconstructed, value, 1.0f / (1 << N));
            }
        }
    }

    public void testSnorm() {
        var rand = ThreadLocalRandom.current();

        for (var i = 0; i < 1000; i++) {
            for (var N : BITS) {
                var value = (rand.nextFloat() - 0.5f) * 2.0f;

                var quantized = meshopt_quantizeSnorm(value, N);
                assertEquals(quantized, meshopt_quantizeSnorm_ref(value, N));

                var reconstructed = (float)quantized / ((1 << (N - 1)) - 1);
                assertEquals(reconstructed, value, 1.0f / (1 << (N - 1)));
            }
        }
    }

    public void testQuantizeHalf() {
        var rand = ThreadLocalRandom.current();

        for (var i = 0; i < 10_000; i++) {
            var value = Math.max(6e-5f, rand.nextFloat() * 65504.0f);

            var quantized = meshopt_quantizeHalf(value);
            assertEquals(quantized, meshopt_quantizeHalf_ref(value));
        }
    }

    public void testQuantizeFloat() {
        var rand = ThreadLocalRandom.current();

        for (var i = 0; i < 1000; i++) {
            for (var N : BITS) {
                var value = rand.nextFloat();

                var quantized = meshopt_quantizeFloat(value, N);
                assertEquals(quantized, meshopt_quantizeFloat_ref(value, N));
            }
        }
    }

    public void testDequantizeHalf() {
        for (var i = 0; i < 0xFFFF; i++) {
            var dequantized = meshopt_dequantizeHalf((short)i);
            assertEquals(dequantized, meshopt_dequantizeHalf_ref((short)i));
        }
    }
}