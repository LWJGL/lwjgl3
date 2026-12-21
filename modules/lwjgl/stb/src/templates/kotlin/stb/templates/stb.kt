/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package stb.templates

import org.lwjgl.generator.*
import stb.*

val stb = "STB".nativeClass(Module.STB, prefix = "STB", prefixMethod = "stb_", binding = STB_BINDING) {
    javaImport("java.nio.Buffer", "org.jspecify.annotations.Nullable")

    customMethod("""
    static int requiredElements(@Nullable Buffer data, int w, int h, int elementsPerPixel, long strideInBytes, int elementSize) {
        if (h <= 0) {
            return 0;
        }
        if (strideInBytes % elementSize != 0) {
            throw new IllegalArgumentException("Stride must be a multiple of the element size.");
        }

        int row = Math.multiplyExact(w, elementsPerPixel);
        long stride = strideInBytes == 0 ? row : strideInBytes / elementSize;
        if (data == null) {
            // The resizer allocates complete rows and returns the allocation base for either stride direction.
            return Math.toIntExact(Math.multiplyExact(h, Math.absExact(stride)));
        }

        int lastRow = Math.toIntExact(Math.multiplyExact(h - 1L, stride));
        if (lastRow < -data.position()) {
            throw new IllegalArgumentException("Negative stride places the last row before the start of the buffer.");
        }
        return Math.addExact(Math.max(0, lastRow), row);
    }""")
}