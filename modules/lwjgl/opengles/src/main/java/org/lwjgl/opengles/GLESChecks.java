/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.opengles;

import static org.lwjgl.opengles.GLES30.*;
import static org.lwjgl.opengles.NVGPUShader5.*;
import static org.lwjgl.system.APIUtil.*;

final class GLESChecks {

    private GLESChecks() {
    }

    /**
     * Returns the power-of-two of the number of bytes required to store the specified OpenGL ES type.
     *
     * @param type the OpenGL ES type to translate
     *
     * @return the number of bytes PoT value
     */
    static int typeToByteShift(int type) {
        return switch (type) {
            case GL_BYTE, GL_UNSIGNED_BYTE -> 0;
            case GL_SHORT, GL_UNSIGNED_SHORT, GL_HALF_FLOAT -> 1;
            case GL_INT, GL_UNSIGNED_INT, GL_FLOAT, GL_FIXED -> 2;
            case GL_INT64_NV, GL_UNSIGNED_INT64_NV -> 3;
            default -> throw new IllegalArgumentException(apiUnknownToken("Unsupported OpenGL ES type", type));
        };
    }

}