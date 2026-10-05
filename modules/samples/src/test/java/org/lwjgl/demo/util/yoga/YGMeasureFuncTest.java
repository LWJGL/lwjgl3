/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.util.yoga;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.util.yoga.*;

import java.lang.foreign.*;
import java.lang.invoke.*;

import static java.lang.Math.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.util.yoga.Yoga.*;
import static org.testng.AssertJUnit.*;

// FFM port of YGIntrinsicSizeTest::test_contains_inner_text_long_word to test upcall that returns a struct by-value.
@NullMarked
public final class YGMeasureFuncTest {

    static {
        ffmConfig(
            YGMeasureFuncTest.class,
            ffmConfigBuilder(MethodHandles.lookup())
                .withFunctionProvider(Yoga.getLibrary())
                .build()
        );
    }

    public interface YGSize {
        StructBinder<YGSize> $ = ffmStruct(YGSize.class)
            .m("width", float32)
            .m("height", float32)
            .build();

        float width();
        float height();

        YGSize width(float value);
        YGSize height(float value);
    }

    @FFMDefinition("YGSize (*YGMeasureFunc)( YGNodeConstRef node, float width, YGMeasureMode widthMode, float height, YGMeasureMode heightMode);")
    @FunctionalInterface
    public interface YGMeasureFunc {
        UpcallBinder<YGMeasureFunc> $ = ffmUpcall(YGMeasureFunc.class);
        @FFMByValue YGSize invoke(@FFMPointer long node, float width, int widthMode, float height, int heightMode);
    }

    @FFMPrefix("YG")
    interface MyYoga extends Yoga.Binding {
        void NodeSetMeasureFunc(Arena arena, @FFMPointer long node, @Nullable YGMeasureFunc measureFunc);
    }

    private static final MyYoga YG = ffmGenerate(MyYoga.class);

    private static final float widthPerChar  = 10;
    private static final float heightPerChar = 10;

    private YGMeasureFuncTest() {
    }

    static void main() {
        try (var arena = Arena.ofConfined()) {
            var config = YG.ConfigNew();
            var root = YG.NodeNewWithConfig(config);
            try {
                testLayout(arena, config, root);
            } finally {
                YG.NodeFreeRecursive(root);
                YG.ConfigFree(config);
            }
        }
    }

    private static void testLayout(Arena arena, long config, long root) {
        YG.NodeStyleSetAlignItems(root, YGAlignFlexStart);
        YG.NodeStyleSetPositionType(root, YGPositionTypeAbsolute);
        YG.NodeStyleSetWidth(root, 2000f);
        YG.NodeStyleSetHeight(root, 2000f);

        var root_child0 = YG.NodeNewWithConfig(config);

        YG.NodeStyleSetFlexDirection(root_child0, YGFlexDirectionRow);
        YG.NodeInsertChild(root, root_child0, 0);

        var text = "LoremipsumdolorsitametconsecteturadipiscingelitSedeleifasdfettortoracauctorFuscerhoncusipsumtemporerosaliquamconsequatPraesentsoda";

        var __result = YGSize.$.allocate(arena);
        YG.NodeSetMeasureFunc(arena, root_child0, (_, width, widthMode, height, heightMode) -> {
            var measuredWidth = switch (widthMode) {
                case YGMeasureModeExactly -> width;
                case YGMeasureModeAtMost -> min(text.length() * widthPerChar, width);
                default -> text.length() * widthPerChar;
            };

            var measuredHeight = switch (heightMode) {
                case YGMeasureModeExactly -> height;
                case YGMeasureModeAtMost -> min(calculateHeight(text, max(measuredWidth, getWidestWordWidth(text))), height);
                default -> calculateHeight(text, max(measuredWidth, getWidestWordWidth(text)));
            };

            System.out.println("measuredWidth = " + measuredWidth);
            System.out.println("measuredHeight = " + measuredHeight);

            return __result
                .width(measuredWidth)
                .height(measuredHeight);
        });

        YG.NodeStyleSetDirection(root, YGDirectionLTR);
        YG.NodeCalculateLayout(root, YGUndefined, YGUndefined, YG.NodeStyleGetDirection(root));

        assertEquals(0f, YG.NodeLayoutGetLeft(root), 0.0f);
        assertEquals(0f, YG.NodeLayoutGetTop(root), 0.0f);
        assertEquals(2000f, YG.NodeLayoutGetWidth(root), 0.0f);
        assertEquals(2000f, YG.NodeLayoutGetHeight(root), 0.0f);

        assertEquals(0f, YG.NodeLayoutGetLeft(root_child0), 0.0f);
        assertEquals(0f, YG.NodeLayoutGetTop(root_child0), 0.0f);
        assertEquals(1300f, YG.NodeLayoutGetWidth(root_child0), 0.0f);
        assertEquals(10f, YG.NodeLayoutGetHeight(root_child0), 0.0f);
    }

    static float getWidestWordWidth(String text) {
        var widestWordLength = 0;

        var words = text.split(" ");
        for (var word : words) {
            var wordLength = word.length();
            if (widestWordLength < wordLength) {
                widestWordLength = wordLength;
            }
        }

        return widestWordLength * widthPerChar;
    }

    static float calculateHeight(String text, float measuredWidth) {
        if (text.length() * widthPerChar <= measuredWidth) {
            return heightPerChar;
        }

        var words = text.split(" ");

        float lines             = 1;
        float currentLineLength = 0;
        for (var word : words) {
            var wordWidth = word.length() * widthPerChar;
            if (wordWidth > measuredWidth) {
                if (currentLineLength > 0) {
                    lines++;
                }
                lines++;
                currentLineLength = 0;
            } else if (currentLineLength + wordWidth <= measuredWidth) {
                currentLineLength += wordWidth + widthPerChar;
            } else {
                lines++;
                currentLineLength = wordWidth + widthPerChar;
            }
        }

        return (currentLineLength == 0 ? lines - 1 : lines) * heightPerChar;
    }

}
