/*
 * Copyright (c) Meta Platforms, Inc. and affiliates.
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package org.lwjgl.util.yoga;

import org.testng.annotations.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.util.yoga.YogaConfig.*;
import static org.lwjgl.util.yoga.YogaNode.*;
import static org.testng.AssertJUnit.*;
import static org.testng.AssertJUnit.assertEquals;

public class YogaNodeTest {
    @Test
    public void testBaseline() {
        var root = createNode();
        root.setFlexDirection(YogaFlexDirection.ROW);
        root.setAlignItems(YogaAlign.BASELINE);
        root.setWidth(100);
        root.setHeight(100);

        var child1 = createNode();
        child1.setWidth(40);
        child1.setHeight(40);
        root.addChildAt(child1, 0);

        var child2 = createNode();
        child2.setWidth(40);
        child2.setHeight(40);
        child2.setBaselineFunction((_, _, _) -> 0);
        root.addChildAt(child2, 1);

        root.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);

        assertEquals(0, (int)child1.getLayoutY());
        assertEquals(40, (int)child2.getLayoutY());

        child2.freeBaselineFunction();
    }

    @Test
    public void testMeasure() {
        var node = createNode();
        node.setMeasureFunction((_, _, _, _, _, __result) -> __result
            .width(200)
            .height(100));
        node.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);
        assertEquals(200, (int)node.getLayoutWidth());
        assertEquals(100, (int)node.getLayoutHeight());

        node.freeMeasureFunction();
    }

    @Test
    public void testMeasureFloat() {
        var node = createNode();
        node.setMeasureFunction((_, _, _, _, _, __result) -> __result
            .width(200.5f)
            .height(100.5f));
        node.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);
        assertEquals(201f, node.getLayoutWidth(), 0.01f);
        assertEquals(101f, node.getLayoutHeight(), 0.01f);

        node.freeMeasureFunction();
    }

    @Test
    public void testMeasureFloatMin() {
        var node = createNode();
        node.setMeasureFunction((_, _, _, _, _, __result) -> __result
            .width(Float.MIN_VALUE)
            .height(Float.MIN_VALUE));
        node.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);
        assertEquals(Float.MIN_VALUE, node.getLayoutWidth(), 0.01f);
        assertEquals(Float.MIN_VALUE, node.getLayoutHeight(), 0.01f);

        node.freeMeasureFunction();
    }

    @Test
    public void testMeasureFloatBigNumber() {
        var       node      = createNode();
        final var bigNumber = (float)10E5;
        node.setMeasureFunction((_, _, _, _, _, __result) -> __result
            .width(bigNumber)
            .height(bigNumber));
        node.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);
        assertEquals(bigNumber, node.getLayoutWidth(), 0.01f);
        assertEquals(bigNumber, node.getLayoutHeight(), 0.01f);

        node.freeMeasureFunction();
    }

    @Test
    public void testCopyStyle() {
        try (var stack = stackPush()) {
            var v = YGValue.malloc(stack);

            var node0 = createNode();
            assertTrue(YogaConstants.isUndefined(node0.getMaxHeight(v)));

            var node1 = createNode();
            node1.setMaxHeight(100);

            node0.copyStyle(node1);
            assertEquals(100, (int)node0.getMaxHeight(v).value());
        }
    }

    @Test
    public void testLayoutMargin() {
        var node = createNode();
        node.setWidth(100);
        node.setHeight(100);
        node.setMargin(YogaEdge.START, 1);
        node.setMargin(YogaEdge.END, 2);
        node.setMargin(YogaEdge.TOP, 3);
        node.setMargin(YogaEdge.BOTTOM, 4);
        node.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);

        assertEquals(1, (int)node.getLayoutMargin(YogaEdge.LEFT));
        assertEquals(2, (int)node.getLayoutMargin(YogaEdge.RIGHT));
        assertEquals(3, (int)node.getLayoutMargin(YogaEdge.TOP));
        assertEquals(4, (int)node.getLayoutMargin(YogaEdge.BOTTOM));
    }

    @Test
    public void testLayoutPadding() {
        var node = createNode();
        node.setWidth(100);
        node.setHeight(100);
        node.setPadding(YogaEdge.START, 1);
        node.setPadding(YogaEdge.END, 2);
        node.setPadding(YogaEdge.TOP, 3);
        node.setPadding(YogaEdge.BOTTOM, 4);
        node.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);

        assertEquals(1, (int)node.getLayoutPadding(YogaEdge.LEFT));
        assertEquals(2, (int)node.getLayoutPadding(YogaEdge.RIGHT));
        assertEquals(3, (int)node.getLayoutPadding(YogaEdge.TOP));
        assertEquals(4, (int)node.getLayoutPadding(YogaEdge.BOTTOM));
    }

    @Test
    public void testLayoutBorder() {
        var node = createNode();
        node.setWidth(100);
        node.setHeight(100);
        node.setBorder(YogaEdge.START, 1);
        node.setBorder(YogaEdge.END, 2);
        node.setBorder(YogaEdge.TOP, 3);
        node.setBorder(YogaEdge.BOTTOM, 4);
        node.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);

        assertEquals(1, (int)node.getLayoutBorder(YogaEdge.LEFT));
        assertEquals(2, (int)node.getLayoutBorder(YogaEdge.RIGHT));
        assertEquals(3, (int)node.getLayoutBorder(YogaEdge.TOP));
        assertEquals(4, (int)node.getLayoutBorder(YogaEdge.BOTTOM));
    }

    @Test
    public void testUseWebDefaults() {
        var config = YogaConfigFactory.create();
        config.setUseWebDefaults(true);
        var node = createNode(config);
        assertEquals(YogaFlexDirection.ROW.getValue(), node.getFlexDirection());
    }

    @Test
    public void testPercentPaddingOnRoot() {
        var node = createNode();
        node.setPaddingPercent(YogaEdge.ALL, 10);
        node.calculateLayout(50, 50);

        assertEquals(5, (int)node.getLayoutPadding(YogaEdge.LEFT));
        assertEquals(5, (int)node.getLayoutPadding(YogaEdge.RIGHT));
        assertEquals(5, (int)node.getLayoutPadding(YogaEdge.TOP));
        assertEquals(5, (int)node.getLayoutPadding(YogaEdge.BOTTOM));
    }

    @Test
    public void testDefaultEdgeValues() {
        var node = createNode();

        try (var stack = stackPush()) {
            var v = YogaValue.malloc(stack);

            for (var edge : YogaEdge.values()) {
                assertEquals(YogaUnit.UNDEFINED, node.getMargin(edge, v).unit());
                assertEquals(YogaUnit.UNDEFINED, node.getPadding(edge, v).unit());
                assertEquals(YogaUnit.UNDEFINED, node.getPosition(edge, v).unit());
                assertTrue(YogaConstants.isUndefined(node.getBorder(edge)));
            }
        }
    }

    @Test
    public void initiallyHasNewLayout() {
        var root = createNode();
        assertTrue(root.hasNewLayout());
    }

    @Test
    public void initialLayoutCanBeMarkedSeen() {
        var root = createNode();
        root.markLayoutSeen();
        assertFalse(root.hasNewLayout());
    }

    @Test
    public void calculatingLayoutMarksLayoutAsUnseen() {
        var root = createNode();
        root.markLayoutSeen();
        root.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);
        assertTrue(root.hasNewLayout());
    }

    @Test
    public void calculatedLayoutCanBeMarkedSeen() {
        var root = createNode();
        root.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);
        root.markLayoutSeen();
        assertFalse(root.hasNewLayout());
    }

    @Test
    public void recalculatingLayoutDoesMarkAsUnseen() {
        var root = createNode();
        root.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);
        root.markLayoutSeen();
        root.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);
        assertTrue(root.hasNewLayout());
    }

    @Test
    public void resetAlsoResetsLayoutSeen() {
        var root = createNode();
        root.markLayoutSeen();
        root.reset();
        assertTrue(root.hasNewLayout());
    }

    @Test
    public void directionIsPassedThrough() {
        var root = createNode();

        root.setDirection(YogaDirection.RTL);
        root.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);

        assertEquals(YogaDirection.RTL, root.getLayoutDirection());
    }

    @Test
    public void testResetApiShouldResetAllLayoutOutputs() {
        var config = YogaConfigFactory.create();
        config.setErrata(YogaErrata.STRETCH_FLEX_BASIS);
        var node = createNode(config);
        node.setWidth(100);
        node.setHeight(100);
        node.setMargin(YogaEdge.START, 1);
        node.setMargin(YogaEdge.END, 2);
        node.setMargin(YogaEdge.TOP, 3);
        node.setMargin(YogaEdge.BOTTOM, 4);
        node.setPadding(YogaEdge.START, 1);
        node.setPadding(YogaEdge.END, 2);
        node.setPadding(YogaEdge.TOP, 3);
        node.setPadding(YogaEdge.BOTTOM, 4);
        node.setBorder(YogaEdge.START, 1);
        node.setBorder(YogaEdge.END, 2);
        node.setBorder(YogaEdge.TOP, 3);
        node.setBorder(YogaEdge.BOTTOM, 4);
        node.setDirection(YogaDirection.RTL);
        node.markLayoutSeen();
        node.setMeasureFunction((_, _, _, _, _, __result) -> __result
            .width(100)
            .height(100));
        node.setBaselineFunction((_, _, height) -> height);

        node.calculateLayout(YogaConstants.UNDEFINED, YogaConstants.UNDEFINED);

        node.reset();

        assertEquals(0, (int)node.getLayoutHeight());
        assertEquals(0, (int)node.getLayoutWidth());
        assertEquals(0, (int)node.getLayoutMargin(YogaEdge.LEFT));
        assertEquals(0, (int)node.getLayoutMargin(YogaEdge.RIGHT));
        assertEquals(0, (int)node.getLayoutMargin(YogaEdge.TOP));
        assertEquals(0, (int)node.getLayoutMargin(YogaEdge.BOTTOM));
        assertEquals(0, (int)node.getLayoutPadding(YogaEdge.LEFT));
        assertEquals(0, (int)node.getLayoutPadding(YogaEdge.RIGHT));
        assertEquals(0, (int)node.getLayoutPadding(YogaEdge.TOP));
        assertEquals(0, (int)node.getLayoutPadding(YogaEdge.BOTTOM));
        assertEquals(0, (int)node.getLayoutBorder(YogaEdge.LEFT));
        assertEquals(0, (int)node.getLayoutBorder(YogaEdge.RIGHT));
        assertEquals(0, (int)node.getLayoutBorder(YogaEdge.TOP));
        assertEquals(0, (int)node.getLayoutBorder(YogaEdge.BOTTOM));
        assertEquals(YogaDirection.INHERIT, node.getLayoutDirection());
        assertTrue(node.hasNewLayout());
        assertFalse(node.isMeasureDefined());
        assertFalse(node.isBaselineDefined());
    }
}
