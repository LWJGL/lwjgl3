/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.nanovg;

import org.testng.annotations.*;

import static org.lwjgl.nanovg.NanoVG.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.testng.Assert.*;

@Test
public class NVGColorTest {

    public void testByValue() {
        try (var stack = stackPush()) {
            var color  = NVGColor.malloc(stack);
            var result = NVGColor.malloc(stack);

            nvgRGBA((byte)0, (byte)127, (byte)128, (byte)255, color);
            assertEquals(color.r(), 0.0f);
            assertEquals(color.g(), 127 / 255.0f, 1E-6f);
            assertEquals(color.b(), 128 / 255.0f, 1E-6f);
            assertEquals(color.a(), 1.0f);

            nvgRGBAf(0.125f, 0.25f, 0.375f, 0.5f, color);
            for (var i = 0; i < 4; i++) {
                assertEquals(color.rgba(i), (i + 1) * 0.125f);
            }

            nvgTransRGBA(color, (byte)255, result);
            assertEquals(result.b(), 0.375f);
            assertEquals(result.a(), 1.0f);

            nvgTransRGBAf(color, 0.75f, result);
            assertEquals(result.r(), 0.125f);
            assertEquals(result.a(), 0.75f);
            assertEquals(color.a(), 0.5f);

            var other = nvgRGBAf(0.625f, 0.75f, 0.875f, 1.0f, NVGColor.malloc(stack));
            nvgLerpRGBA(color, other, 0.25f, result);
            for (var i = 0; i < 4; i++) {
                assertEquals(result.rgba(i), (i + 2) * 0.125f);
            }
        }
    }

}
