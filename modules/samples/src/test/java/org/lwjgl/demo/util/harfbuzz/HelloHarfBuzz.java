/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.util.harfbuzz;

import org.lwjgl.util.harfbuzz.*;

import java.io.*;

import static org.lwjgl.demo.util.IOUtil.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.util.harfbuzz.HarfBuzz.*;
import static org.lwjgl.util.harfbuzz.HarfBuzzGPU.*;
import static org.testng.Assert.*;

public final class HelloHarfBuzz {

    private HelloHarfBuzz() { }

    static void main() {
        // For now just verify that the HarfBuzz library loads correctly
        System.out.println("Loaded HarfBuzz v" + hb_version_string());

        System.out.println("Loaded HarfBuzz GPU: " + HarfBuzzGPU.getLibrary());
        System.out.println("Loaded HarfBuzz Raster: " + HarfBuzzRaster.getLibrary());
        System.out.println("Loaded HarfBuzz Vector: " + HarfBuzzVector.getLibrary());

        // TODO: add real HarfBuzz sample

        // migrated from test/api/test-gpu.cc
        test_create_destroy();
        test_empty_encode();
        test_encode_glyph();
        test_reset();
        test_draw_funcs();
        test_shader_sources();
        test_recycle_blob();
    }

    private static void test_create_destroy() {
        var draw = hb_gpu_draw_create_or_fail();
        assertNotEquals(draw, NULL);

        var ref = hb_gpu_draw_reference(draw);
        assertEquals(ref, draw);
        hb_gpu_draw_destroy(ref);

        hb_gpu_draw_destroy(draw);
    }

    private static void test_empty_encode() {
        var draw = hb_gpu_draw_create_or_fail();
        assertNotEquals(draw, NULL);

        /* Encode with no curves should return empty blob. */
        try (var stack = stackPush()) {
            var ext = hb_glyph_extents_t.malloc(stack);

            var blob = hb_gpu_draw_encode(draw, ext);
            assertNotEquals(blob, NULL);
            assertEquals(hb_blob_get_length(blob), 0);
            hb_blob_destroy(blob);

            /* Extents should be zero. */
            assertEquals(ext.x_bearing(), 0);
            assertEquals(ext.y_bearing(), 0);
            assertEquals(ext.width(), 0);
            assertEquals(ext.height(), 0);
        }

        hb_gpu_draw_destroy(draw);
    }

    private static final String FONT_FILE = "demo/FiraSans.ttf";

    private static void test_encode_glyph() {
        var face = hb_test_open_font_file(FONT_FILE);
        assertNotEquals(face, NULL);

        var font = hb_font_create(face);

        var draw = hb_gpu_draw_create_or_fail();
        assertNotEquals(draw, NULL);

        // Draw glyph for 'a' (glyph index from cmap).
        int gid;
        try (var stack = stackPush()) {
            var pi    = stack.mallocInt(1);
            var found = hb_font_get_nominal_glyph(font, 'a', pi);
            assertTrue(found);

            gid = pi.get(0);
        }

        hb_gpu_draw_glyph(draw, font, gid);

        try (var stack = stackPush()) {
            var ext = hb_glyph_extents_t.malloc(stack);

            // Encode should produce non -empty blob.
            var blob = hb_gpu_draw_encode(draw, ext);
            assertNotEquals(blob, NULL);
            assertTrue(hb_blob_get_length(blob) > 0);

            // Blob size should be a multiple of 8 (RGBA16I texels).
            assertEquals(hb_blob_get_length(blob) % 8, 0);

            // Extents should be non -zero.
            /* Extents should be zero. */
            assertTrue(ext.width() > 0);
            assertTrue(ext.height() < 0); // height is negative(y - down)

            hb_blob_destroy(blob);
        }

        hb_gpu_draw_destroy(draw);
        hb_font_destroy(font);
        hb_face_destroy(face);
    }

    private static void test_reset() {
        var face = hb_test_open_font_file(FONT_FILE);
        var font = hb_font_create(face);

        var draw = hb_gpu_draw_create_or_fail();
        assertNotEquals(draw, NULL);

        try (var stack = stackPush()) {
            var pi = stack.mallocInt(1);
            hb_font_get_nominal_glyph(font, 'a', pi);
            var gid = pi.get(0);

            // Draw, encode, reset, encode again —should work.
            hb_gpu_draw_glyph(draw, font, gid);
            var blob1 = hb_gpu_draw_encode(draw, null);
            assertTrue(hb_blob_get_length(blob1) > 0);
            hb_blob_destroy(blob1);

            hb_gpu_draw_reset(draw);

            // After reset, encode should be empty.
            var blob2 = hb_gpu_draw_encode(draw, null);
            assertEquals(hb_blob_get_length(blob2), 0);
            hb_blob_destroy(blob2);

            // Draw again after reset.
            hb_gpu_draw_glyph(draw, font, gid);
            var blob3 = hb_gpu_draw_encode(draw, null);
            assertTrue(hb_blob_get_length(blob3) > 0);
            hb_blob_destroy(blob3);
        }

        hb_gpu_draw_destroy(draw);
        hb_font_destroy(font);
        hb_face_destroy(face);
    }

    private static void test_draw_funcs() {
        var draw = hb_gpu_draw_create_or_fail();
        assertNotEquals(draw, NULL);

        var funcs = hb_gpu_draw_get_funcs(draw);
        assertNotEquals(funcs, NULL);

        // Should be the same singleton each time.
        assertEquals(hb_gpu_draw_get_funcs(draw), funcs);

        hb_gpu_draw_destroy(draw);
    }

    private static void test_shader_sources() {
        assertNotEquals(hb_gpu_shader_source(HB_GPU_SHADER_STAGE_FRAGMENT, HB_GPU_SHADER_LANG_GLSL), NULL);
        assertNotEquals(hb_gpu_shader_source(HB_GPU_SHADER_STAGE_VERTEX, HB_GPU_SHADER_LANG_GLSL), NULL);

        assertNotEquals(hb_gpu_draw_shader_source(HB_GPU_SHADER_STAGE_FRAGMENT, HB_GPU_SHADER_LANG_GLSL), NULL);
        assertNotEquals(hb_gpu_draw_shader_source(HB_GPU_SHADER_STAGE_VERTEX, HB_GPU_SHADER_LANG_GLSL), NULL);

        assertNotEquals(hb_gpu_paint_shader_source(HB_GPU_SHADER_STAGE_FRAGMENT, HB_GPU_SHADER_LANG_GLSL), NULL);
        assertNotEquals(hb_gpu_paint_shader_source(HB_GPU_SHADER_STAGE_VERTEX, HB_GPU_SHADER_LANG_GLSL), NULL);
    }

    private static void test_recycle_blob() {
        var face = hb_test_open_font_file(FONT_FILE);
        var font = hb_font_create(face);

        var draw = hb_gpu_draw_create_or_fail();

        try (var stack = stackPush()) {
            var pi = stack.mallocInt(1);
            hb_font_get_nominal_glyph(font, 'b', pi);
            var gid = pi.get(0);
            hb_gpu_draw_glyph(draw, font, gid);
        }

        var blob = hb_gpu_draw_encode(draw, null);
        assertNotEquals(blob, NULL);

        // Recycle should not crash.
        hb_gpu_draw_recycle_blob(draw, blob);

        hb_gpu_draw_destroy(draw);
        hb_font_destroy(font);
        hb_face_destroy(face);
    }

    private static long hb_test_open_font_file(String font_path) { return hb_test_open_font_file_with_index(font_path, 0); }
    private static long hb_test_open_font_file_with_index(String font_path, int face_index) {
        var blob = NULL;
        try {
            var buffer = ioResourceToByteBuffer(font_path, 512 * 1024);

            blob = hb_blob_create_or_fail(buffer, HB_MEMORY_MODE_READONLY, NULL, null);
            assertNotEquals(blob, NULL, "Failed to load font file: " + font_path);

            return hb_face_create(blob, face_index);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (blob != NULL) {
                hb_blob_destroy(blob);
            }
        }
    }

}
