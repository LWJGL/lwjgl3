/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */

package org.lwjgl.demo.util.renderdoc;

import org.lwjgl.system.*;
import org.lwjgl.util.renderdoc.*;

import static org.lwjgl.util.renderdoc.RenderDoc.*;

public final class HelloRenderDoc {
    private HelloRenderDoc() { }

    static void main() {
        RenderDoc.create();

        try (var stack = MemoryStack.stackPush()) {
            var major = stack.mallocInt(1);
            var minor = stack.mallocInt(1);
            var patch = stack.mallocInt(1);

            RENDERDOC_GetAPIVersion(major, minor, patch);

            System.err.printf("API Version: %d.%d.%d%n", major.get(0), minor.get(0), patch.get(0));
        }
    }
}
