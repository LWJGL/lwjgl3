/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.openxr;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL20.*;
import static org.lwjgl.system.MemoryStack.*;

final class ShadersGL {

    static final String texVertShader =
        """
        #version 330 core
        layout (location = 0) in vec3 aPos;
        layout (location = 1) in vec2 aTexCoord;
        
        out vec2 TexCoord;
        
        uniform mat4 model;
        uniform mat4 view;
        uniform mat4 projection;
        
        void main()
        {
            gl_Position = projection * view * model * vec4(aPos, 1.0);
            TexCoord = vec2(aTexCoord.x, aTexCoord.y);
        }""";

    static final String screenVertShader =
        """
        #version 330 core
        layout (location = 0) in vec2 aPos;
        layout (location = 1) in vec2 aTexCoords;
        
        out vec2 TexCoords;
        
        void main()
        {
            TexCoords = aTexCoords;
            gl_Position = vec4(aPos.x, aPos.y, 0.0, 1.0);
        }""";

    static final String texFragShader =
        """
        #version 330 core
        out vec4 FragColor;
        
        in vec2 TexCoords;
        
        uniform sampler2D textureSampler;
        
        void main()
        {
            vec3 col = texture(textureSampler, TexCoords).rgb;
            FragColor = vec4(col, 1.0);
        }""";

    static final String colVertShader =
        """
        #version 330 core
        layout (location = 0) in vec3 aPos;
        layout (location = 1) in vec3 aColorIn;
        
        out vec3 Color;
        
        uniform mat4 model;
        uniform mat4 view;
        uniform mat4 projection;
        
        void main()
        {
            //gl_Position = transform * vec4(aPos, 1.0f);
            gl_Position = projection * view * model * vec4(aPos, 1.0);
            Color = aColorIn;
        }""";

    static final String colFragShader =
        """
        #version 330 core
        in vec3 Color;\
        out vec4 FragColor;
        void main()
        {
           FragColor = vec4(Color, 1.0f);
        }""";


    private ShadersGL() {
    }

    static int createShaderProgram(String vertexShaderGlsl, String fragmentShaderGlsl) {
        var vertexShader = glCreateShader(GL_VERTEX_SHADER);
        glShaderSource(vertexShader, vertexShaderGlsl);
        glCompileShader(vertexShader);
        checkShader(vertexShader);

        var fragmentShader = glCreateShader(GL_FRAGMENT_SHADER);
        glShaderSource(fragmentShader, fragmentShaderGlsl);
        glCompileShader(fragmentShader);
        checkShader(fragmentShader);

        var program = glCreateProgram();

        glAttachShader(program, vertexShader);
        glAttachShader(program, fragmentShader);
        glLinkProgram(program);
        checkProgram(program);

        glDeleteShader(vertexShader);
        glDeleteShader(fragmentShader);

        return program;
    }

    static void checkShader(int shader) {
        try (var stack = stackPush()) {
            var pi = stack.mallocInt(1);
            glGetShaderiv(shader, GL_COMPILE_STATUS, pi);
            if (pi.get(0) == GL_FALSE) {
                throw new IllegalStateException("Compile shader failed: " + glGetShaderInfoLog(shader, 4096));
            }
        }
    }

    static void checkProgram(int program) {
        try (var stack = stackPush()) {
            var pi = stack.mallocInt(1);
            glGetProgramiv(program, GL_LINK_STATUS, pi);
            if (pi.get(0) == GL_FALSE) {
                throw new IllegalStateException("Link program failed: " + glGetProgramInfoLog(program, 4096));
            }
        }
    }

}
