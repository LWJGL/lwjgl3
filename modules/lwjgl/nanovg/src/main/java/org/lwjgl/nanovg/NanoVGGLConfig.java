/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.nanovg;

import org.lwjgl.*;
import org.lwjgl.system.*;

import java.lang.reflect.*;

import static org.lwjgl.system.MemoryUtil.*;

final class NanoVGGLConfig {

    private NanoVGGLConfig() {
    }

    // Use reflection to be able to compile without GL or GLES.

    static long configGL(MemoryStack stack) {
        return config(stack, getFunctionProvider("org.lwjgl.opengl.GL"));
    }

    static long configGLES(MemoryStack stack) {
        return config(stack, getFunctionProvider("org.lwjgl.opengles.GLES"));
    }

    private static FunctionProvider getFunctionProvider(String className) {
        try {
            var c = Class.forName(className);

            // verify context is current
            var getCapabilities = c.getMethod("getCapabilities");
            getCapabilities.invoke(null);

            var getFunctionProvider = c.getMethod("getFunctionProvider");
            return (FunctionProvider)getFunctionProvider.invoke(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static long config(MemoryStack stack, FunctionProvider fp) {
        String[] functions = {
            "glActiveTexture",
            "glAttachShader",
            "glBindAttribLocation",
            "glBindBuffer",
            "glBindBufferRange",
            "glBindFramebuffer",
            "glBindRenderbuffer",
            "glBindTexture",
            "glBindVertexArray",
            "glBlendFunc",
            "glBlendFuncSeparate",
            "glBufferData",
            "glCheckFramebufferStatus",
            "glColorMask",
            "glCompileShader",
            "glCreateProgram",
            "glCreateShader",
            "glCullFace",
            "glDeleteBuffers",
            "glDeleteFramebuffers",
            "glDeleteProgram",
            "glDeleteRenderbuffers",
            "glDeleteShader",
            "glDeleteTextures",
            "glDeleteVertexArrays",
            "glDetachShader",
            "glDisable",
            "glDisableVertexAttribArray",
            "glDrawArrays",
            "glEnable",
            "glEnableVertexAttribArray",
            "glFinish",
            "glFlush",
            "glFramebufferRenderbuffer",
            "glFramebufferTexture2D",
            "glFrontFace",
            "glGenBuffers",
            "glGenFramebuffers",
            "glGenRenderbuffers",
            "glGenTextures",
            "glGenVertexArrays",
            "glGenerateMipmap",
            "glGetError",
            "glGetIntegerv",
            "glGetProgramiv",
            "glGetProgramInfoLog",
            "glGetShaderiv",
            "glGetShaderInfoLog",
            "glGetUniformBlockIndex",
            "glGetUniformLocation",
            "glLinkProgram",
            "glPixelStorei",
            "glRenderbufferStorage",
            "glShaderSource",
            "glStencilFunc",
            "glStencilMask",
            "glStencilOp",
            "glStencilOpSeparate",
            "glTexImage2D",
            "glTexParameteri",
            "glTexSubImage2D",
            "glUniform1i",
            "glUniform2fv",
            "glUniform4fv",
            "glUniformBlockBinding",
            "glUseProgram",
            "glVertexAttribPointer"
        };

        var pointers = stack.mallocPointer(functions.length);
        for (var i = 0; i < functions.length; i++) {
            pointers.put(i, fp.getFunctionAddress(functions[i]));
        }
        return pointers.address();
    }

}