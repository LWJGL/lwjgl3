/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.stb;

import org.lwjgl.stb.*;

import static org.lwjgl.stb.STBRectPack.*;
import static org.lwjgl.system.MemoryStack.*;

public final class RectPack {

    private RectPack() { }

    static void main() {
        try (var stack = stackPush()) {
            var nodes   = STBRPNode.calloc(3, stack);
            var context = STBRPContext.calloc(stack);

            stbrp_init_target(context, 60, 20, nodes);

            var rectangles = STBRPRect.calloc(3, stack);

            rectangles.get(0).w(40).h(10); // rectangle 1 has size 40x10
            rectangles.get(1).w(20).h(8); // rectangle 2 has size 20x8
            rectangles.get(2).w(25).h(9); // rectangle 3 has size 25x9

            if (stbrp_pack_rects(context, rectangles) != 1) {
                System.out.println("Rectangle packing failed :(");
                return;
            }

            for (var i = 0; i < 3; i++) {
                var rectangle = rectangles.get(i);
                System.out.println("Rectangle " + i + " was placed at (" + rectangle.x() + ", " + rectangle.y() + ")");
            }
        }
    }
}
