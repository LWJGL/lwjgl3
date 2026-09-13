/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.opengl;

import static org.lwjgl.opengl.GL41.*;
import static org.lwjgl.opengl.NVGPUShader5.*;
import static org.lwjgl.system.APIUtil.*;

final class GLChecks {

    private GLChecks() {
    }

    /**
     * Returns the number of bytes required to store the specified OpenGL type.
     *
     * @param type the OpenGL type to translate
     *
     * @return the number of bytes
     */
    static int typeToBytes(int type) {
        return switch (type) {
            case GL_BYTE, GL_UNSIGNED_BYTE -> 1;
            case GL_SHORT, GL_UNSIGNED_SHORT, GL_2_BYTES, GL_HALF_FLOAT -> 2;
            case GL_3_BYTES -> 3;
            case GL_INT, GL_UNSIGNED_INT, GL_FLOAT, GL_4_BYTES, GL_FIXED -> 4;
            case GL_DOUBLE, GL_INT64_NV, GL_UNSIGNED_INT64_NV -> 8;
            default -> throw new IllegalArgumentException(apiUnknownToken("Unsupported OpenGL type", type));
        };
    }

    /**
     * Returns the power-of-two of the number of bytes required to store the specified OpenGL type.
     *
     * @param type the OpenGL type to translate
     *
     * @return the number of bytes PoT value
     */
    static int typeToByteShift(int type) {
        return switch (type) {
            case GL_BYTE, GL_UNSIGNED_BYTE -> 0;
            case GL_SHORT, GL_UNSIGNED_SHORT, GL_2_BYTES, GL_HALF_FLOAT -> 1;
            case GL_INT, GL_UNSIGNED_INT, GL_FLOAT, GL_4_BYTES, GL_FIXED -> 2;
            case GL_DOUBLE, GL_INT64_NV, GL_UNSIGNED_INT64_NV -> 3;
            default -> throw new IllegalArgumentException(apiUnknownToken("Unsupported OpenGL type", type));
        };
    }

    /**
     * Queries the specified parameter of the specified texture object level. If direct-state-access functionality is not available, the texture must be
     * currently bound to the specified texture target.
     *
     * @param texture the texture object
     * @param target  the texture target
     * @param level   the texture level
     * @param pname   the parameter to query
     *
     * @return the parameter value
     */
    static int getTexLevelParameteri(int texture, int target, int level, int pname) {
        var caps = GL.getCapabilities();

        if (caps.OpenGL45) {
            return GL45.glGetTextureLevelParameteri(texture, level, pname);
        }
        if (caps.GL_ARB_direct_state_access) {
            return ARBDirectStateAccess.glGetTextureLevelParameteri(texture, level, pname);
        }
        if (caps.GL_EXT_direct_state_access) {
            return EXTDirectStateAccess.glGetTextureLevelParameteriEXT(texture, target, level, pname);
        }

        return glGetTexLevelParameteri(target, level, pname);
    }

}