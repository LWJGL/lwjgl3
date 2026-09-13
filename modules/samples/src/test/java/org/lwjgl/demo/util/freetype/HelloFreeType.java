/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.util.freetype;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.util.freetype.FreeType.*;

public final class HelloFreeType {

    private HelloFreeType() { }

    static void main() {
        // For now just verify that the FreeType library loads correctly
        try (var stack = stackPush()) {
            var pp = stack.mallocPointer(1);

            var err = FT_Init_FreeType(pp);
            if (err != FT_Err_Ok) {
                throw new IllegalStateException("Failed to initialize FreeType: " + FT_Error_String(err));
            }

            var library = pp.get(0);

            var major = stack.mallocInt(1);
            var minor = stack.mallocInt(1);
            var patch = stack.mallocInt(1);

            FT_Library_Version(library, major, minor, patch);
            System.out.println("Loaded FreeType " + major.get(0) + "." + minor.get(0) + "." + patch.get(0));

            FT_Done_FreeType(library);
        }

        // TODO: add real FreeType sample
    }

}
