/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.util.yoga;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.testng.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.util.yoga.Yoga.*;
import static org.testng.Assert.*;

@Test
public class VAListTest {

    interface LibC {
        LibC $ = ffmGenerate(
            LibC.class,
            ffmConfigBuilder(MethodHandles.lookup())
                .withSymbolLookup(Linker.nativeLinker().defaultLookup())
                .build()
        );

        // A va_list argument is passed as a pointer on all supported platforms.
        int vsnprintf(@FFMPointer long buffer, long bufsz, @FFMPointer long format, @FFMPointer long vlist);
    }

    public void test_vsnprintf() {
        // init
        var logger = YGLogger.create((_, _, _, format, args) -> {
            try (var stack = MemoryStack.stackPush()) {
                var buffer = stack.calloc(128);

                var len = LibC.$.vsnprintf(memAddress(buffer), 128, format, args);

                assertEquals(len, 92);
                assertEquals(memASCII(format), "Measure function returned an invalid dimension to Yoga: [width=%f, height=%f]");
                assertEquals(memASCII(buffer, len), "Measure function returned an invalid dimension to Yoga: [width=-1.000000, height=-10.000000]");
            }
            return 0;
        });

        var config = YGConfigNew();
        YGConfigSetLogger(config, logger);

        var measureFunc = YGMeasureFunc.create((_, _, _, _, _, __result) -> __result
            .width(-1.0f)
            .height(-10.0f)
        );

        var node = YGNodeNewWithConfig(config);
        YGNodeSetMeasureFunc(node, measureFunc);

        // test
        YGNodeCalculateLayout(node, YGUndefined, YGUndefined, YGNodeStyleGetDirection(node));

        // cleanup
        YGNodeFree(node);
        measureFunc.free();

        YGConfigFree(config);
        logger.free();
    }
}
