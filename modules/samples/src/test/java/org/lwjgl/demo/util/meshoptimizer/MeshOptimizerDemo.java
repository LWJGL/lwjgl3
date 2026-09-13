/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.util.meshoptimizer;

import org.joml.*;
import org.jspecify.annotations.*;
import org.lwjgl.*;
import org.lwjgl.assimp.*;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
import org.lwjgl.system.*;
import org.lwjgl.util.meshoptimizer.*;
import org.lwjgl.util.nfd.*;
import org.lwjgl.util.par.*;

import java.io.*;
import java.nio.*;
import java.nio.file.*;
import java.util.*;
import java.util.Random;
import java.util.concurrent.*;
import java.util.regex.*;

import static java.lang.Math.*;
import static org.lwjgl.assimp.Assimp.*;
import static org.lwjgl.demo.util.IOUtil.*;
import static org.lwjgl.glfw.Callbacks.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL31C.*;
import static org.lwjgl.opengl.GL33C.*;
import static org.lwjgl.stb.STBEasyFont.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.util.meshoptimizer.MeshOptimizer.*;
import static org.lwjgl.util.nfd.NativeFileDialog.*;
import static org.lwjgl.util.par.ParShapes.*;

public final class MeshOptimizerDemo {

    private static final Pattern REGEX_SPACE = Pattern.compile("\\s+");

    private static final NFDFilterItem.Buffer ASSIMP_FILTER_LIST;
    static {
        var formatCount = (int)aiGetImportFormatCount();

        var importers = new HashMap<String, String>(formatCount);
        for (var i = 0; i < formatCount; i++) {
            var desc = Objects.requireNonNull(aiGetImportFormatDescription(i));

            var name       = desc.mNameString();
            var extensions = desc.mFileExtensionsString();

            var importerIndex = name.indexOf(" Importer");
            importers.put(
                importerIndex == -1 ? name : name.substring(0, name.indexOf(" Importer")),
                String.join(",", REGEX_SPACE.split(extensions))
            );
        }

        var names = importers.keySet().toArray(new String[0]);
        Arrays.sort(names);

        ASSIMP_FILTER_LIST = NFDFilterItem.malloc(formatCount);
        for (var i = 0; i < names.length; i++) {
            ASSIMP_FILTER_LIST.get(i)
                .name(memUTF8(names[i]))
                .spec(memUTF8(importers.get(names[i])));
        }
    }

    private final long window;

    private int width  = 1024;
    private int height = 768;

    private ParShapesMesh mesh;
    private ParShapesMesh meshOptimized;
    private ParShapesMesh meshRender;

    private boolean hasNormals;

    private float acmr;
    private float acmrOptimized;
    private float ovdr;
    private float ovdrOptimized;

    private final Callback debugCB;

    private final int vao;
    private final int vboMesh;
    private final int iboMesh;

    private final int programMesh;
    private final int uniformModelViewProjectionMatrix;
    private final int uniformNormalMatrix;
    private final int uniformCubeSize;

    private final Matrix4d modelViewMatrix  = new Matrix4d();
    private final Matrix4d projectionMatrix = new Matrix4d();

    private final Matrix4d modelViewProjectionMatrix = new Matrix4d();
    private final Matrix3d normalMatrix              = new Matrix3d();

    private int meshKey = 1;

    private int
        slices       = 32,
        stacks       = 32,
        seed         = 7,
        subdivisions = 4;

    private int cubeSize;

    private final AIPropertyStore propertyStore;

    private int vcacheSize = 16;

    private int optimizationLevel = 2;

    private boolean fragmentShader = true;
    private boolean optimized      = true;
    private boolean wireframe;

    private final int vboHUD;
    private       int vboHUDVertexCount;
    private final int vboPerf;

    private final int programHUD;
    private final int uniformModelViewProjectionMatrixHUD;

    private final Matrix4d modelViewProjectionMatrixHUD = new Matrix4d();

    private final PerfGraph gpuGraph;
    private final GPUTimer  gpuTimer;

    private MeshOptimizerDemo() {
        GLFWErrorCallback.createPrint().set();
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        if (glfwGetPlatform() == GLFW_PLATFORM_COCOA) {
            glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
            glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 3);
            glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
            glfwWindowHint(GLFW_OPENGL_FORWARD_COMPAT, GLFW_TRUE);
            glfwWindowHint(GLFW_COCOA_RETINA_FRAMEBUFFER, GLFW_FALSE);
        }
        glfwWindowHint(GLFW_OPENGL_DEBUG_CONTEXT, GLFW_TRUE);

        window = glfwCreateWindow(width, height, "AMD Tootle demo", NULL, NULL);
        if (window == NULL) {
            throw new RuntimeException("Failed to create the GLFW window");
        }

        glfwMakeContextCurrent(window);
        var caps = GL.createCapabilities();
        if (!caps.OpenGL31) {
            throw new IllegalStateException("OpenGL 3.1 is required to run this demo.");
        }
        debugCB = GLUtil.setupDebugMessageCallback();
        if (debugCB != null) {
            if (caps.OpenGL43) {
                GL43.glDebugMessageControl(GL43.GL_DEBUG_SOURCE_API, GL43.GL_DEBUG_TYPE_OTHER, GL43.GL_DEBUG_SEVERITY_NOTIFICATION, null, false);
            } else if (caps.GL_KHR_debug) {
                KHRDebug.glDebugMessageControl(KHRDebug.GL_DEBUG_SOURCE_API, KHRDebug.GL_DEBUG_TYPE_OTHER, KHRDebug.GL_DEBUG_SEVERITY_NOTIFICATION, null, false);
            }
        }

        glfwSwapInterval(0);

        glfwSetKeyCallback(window, (window, key, _, action, mods) -> {
            if (action != GLFW_RELEASE) {
                return;
            }

            int scale;
            if ((mods & GLFW_MOD_CONTROL) != 0) {
                scale = 100;
            } else if ((mods & GLFW_MOD_SHIFT) != 0) {
                scale = 10;
            } else {
                scale = 1;
            }
            switch (key) {
                case GLFW_KEY_DOWN -> {
                    if (slices > 3) {
                        slices -= scale;
                        if (slices < 3) {
                            slices = 3;
                        }
                        updateMesh();
                    }
                }
                case GLFW_KEY_UP -> {
                    slices += scale;
                    updateMesh();
                }
                case GLFW_KEY_LEFT -> {
                    if (stacks > 1) {
                        stacks -= scale;
                        if (stacks < 1) {
                            stacks = 1;
                        }
                        updateMesh();
                    }
                }
                case GLFW_KEY_RIGHT -> {
                    stacks += scale;
                    updateMesh();
                }
                case GLFW_KEY_PAGE_DOWN -> {
                    if ((mods & GLFW_MOD_CONTROL) == 0) {
                        seed--;
                        updateMesh();
                    } else {
                        if (subdivisions > 1) {
                            subdivisions--;
                            updateMesh();
                        }
                    }
                }
                case GLFW_KEY_PAGE_UP -> {
                    if ((mods & GLFW_MOD_CONTROL) == 0) {
                        seed++;
                        updateMesh();
                    } else {
                        subdivisions++;
                        updateMesh();
                    }
                }
                case GLFW_KEY_MINUS, GLFW_KEY_KP_SUBTRACT -> {
                    if ((mods & GLFW_MOD_CONTROL) != 0) {
                        if (1 < cubeSize) {
                            setCubeSize(cubeSize - 1);
                        }
                    } else if (16 < vcacheSize) {
                        vcacheSize -= 8;
                        setMesh(mesh);
                    }
                }
                case GLFW_KEY_EQUAL, GLFW_KEY_KP_ADD -> {
                    if ((mods & GLFW_MOD_CONTROL) != 0) {
                        setCubeSize(cubeSize + 1);
                    } else if (vcacheSize < 32) {
                        vcacheSize += 8;
                        setMesh(mesh);
                    }
                }
                case GLFW_KEY_1, GLFW_KEY_2, GLFW_KEY_3, GLFW_KEY_4, GLFW_KEY_5, GLFW_KEY_6, GLFW_KEY_7, GLFW_KEY_8 -> updateMesh(key);
                case GLFW_KEY_F1, GLFW_KEY_F2, GLFW_KEY_F3 -> {
                    optimizationLevel = key - GLFW_KEY_F1;
                    setMesh(mesh);
                }
                case GLFW_KEY_F -> {
                    fragmentShader = !fragmentShader;
                    updateHUD();
                }
                case GLFW_KEY_O -> {
                    if ((mods & GLFW_MOD_CONTROL) != 0) {
                        meshKey = -1;
                        importMesh();
                    } else {
                        optimized = !optimized;
                        if (mesh != null) {
                            updateMeshGPU();
                        }
                        updateHUD();
                    }
                }
                case GLFW_KEY_W -> {
                    wireframe = !wireframe;
                    updateHUD();
                }
                case GLFW_KEY_ESCAPE -> glfwSetWindowShouldClose(window, true);
                case GLFW_KEY_SPACE -> {
                    if (mesh != null) {
                        shuffleMesh();
                    }
                }
            }
        });

        glfwSetFramebufferSizeCallback(window, (_, width, height) -> {
            this.width = width;
            this.height = height;
            updateViewport(width, height);
            updateHUD();
        });

        // center window
        var vidmode = Objects.requireNonNull(glfwGetVideoMode(glfwGetPrimaryMonitor()));
        glfwSetWindowPos(
            window,
            (vidmode.width() - width) / 2,
            (vidmode.height() - height) / 2
        );

        glfwShowWindow(window);

        glClearColor(0.0f, 0.0f, 0.0f, 0.0f);

        glEnable(GL_CULL_FACE);

        glEnable(GL_DEPTH_TEST);
        glDepthFunc(GL_LESS);

        updateViewport(width, height);

        vao = glGenVertexArrays();
        glBindVertexArray(vao); // bind and ignore

        vboMesh = glGenBuffers();
        iboMesh = glGenBuffers();
        vboHUD = glGenBuffers();
        vboPerf = glGenBuffers();

        glBindBuffer(GL_ARRAY_BUFFER, vboPerf);
        glBufferData(GL_ARRAY_BUFFER, 4 * 1024, GL_DYNAMIC_DRAW);
        glBindBuffer(GL_ARRAY_BUFFER, 0);

        updateMesh(GLFW_KEY_1);
        setCubeSize(8);

        programMesh = buildShaderProgram(
            """
            #version 330
            
            uniform mat4 mMVP;
            uniform mat3 mNORMAL;
            uniform int cubeSize;
            
            layout(location = 0) in vec3 iPosition;
            layout(location = 1) in vec3 iNormal;
            
            out vec3 vNormal;
            
            void main(void) {
              int x = gl_InstanceID / (cubeSize * cubeSize);
              int y = (gl_InstanceID / cubeSize) % cubeSize;
              int z = gl_InstanceID % cubeSize;
              float offset = -(cubeSize / 2);
              if (cubeSize + offset * 2 == 0) {
                offset += 0.5;\
              }
              gl_Position = mMVP * vec4(iPosition + vec3(offset + float(x), offset + float(y), offset + float(z)), 1.0);
              vNormal = mNORMAL * iNormal;
            }
            """,
            """
            #version 330
            
            in vec3 vNormal;
            
            layout(location = 0) out vec4 oColor;
            
            void main(void) {
              oColor = vec4(normalize(vNormal), 1.0);
            }
            """
        );
        uniformModelViewProjectionMatrix = glGetUniformLocation(programMesh, "mMVP");
        uniformNormalMatrix = glGetUniformLocation(programMesh, "mNORMAL");
        uniformCubeSize = glGetUniformLocation(programMesh, "cubeSize");

        programHUD = buildShaderProgram(
            """
            #version 330
            
            uniform mat4 mMVP;
            
            layout(location = 0) in vec2 iPosition;
            layout(location = 1) in vec4 iColor;
            
            out vec4 vColor;
            
            void main(void) {
              gl_Position = mMVP * vec4(iPosition, 0.0, 1.0);
              vColor = iColor;
            }
            """,
            """
            #version 330
            
            in vec4 vColor;
            
            layout(location = 0) out vec4 oColor;
            
            void main(void) {
              oColor = vColor;
            }
            """
        );
        uniformModelViewProjectionMatrixHUD = glGetUniformLocation(programHUD, "mMVP");

        gpuGraph = new PerfGraph();
        gpuTimer = new GPUTimer();

        propertyStore = aiCreatePropertyStore();
        if (propertyStore == null) {
            throw new OutOfMemoryError();
        }
        aiSetImportPropertyInteger(propertyStore, AI_CONFIG_PP_PTV_NORMALIZE, 1);

        NFD_Init();
    }

    static void main() {
        System.out.println("Press <SPACE> to shuffle the index buffer of the unoptimized mesh.");
        System.out.println("Press <CTRL+O> to load a custom mesh using Assimp.");
        System.out.println("Press <F1> to perform ACMR optimization.");
        System.out.println("Press <F2> to perform ACMR+Overdraw optimization.");
        System.out.println("Press <F3> to perform ACMR+Overdraw+Prefetch optimization.");
        System.out.println("Press <F> to toggle fragment shader (ON: full viewport, OFF: null viewport).");
        System.out.println("\tACMR is best measured with FS OFF");
        System.out.println("\tOVDR is best measured with FS ON");
        System.out.println("-----------------------------------------------------------------------------");

        try {
            new MeshOptimizerDemo().run();
        } finally {
            for (var item : ASSIMP_FILTER_LIST) {
                memFree(item.name());
                memFree(item.spec());
            }
            ASSIMP_FILTER_LIST.free();
        }
    }

    private void cleanup() {
        aiReleasePropertyStore(propertyStore);

        if (mesh != null) {
            par_shapes_free_mesh(meshOptimized);
            meshOptimized = null;

            par_shapes_free_mesh(mesh);
            mesh = null;
        }

        glDeleteProgram(programHUD);
        glDeleteProgram(programMesh);

        glDeleteBuffers(vboPerf);
        glDeleteBuffers(vboHUD);
        glDeleteBuffers(iboMesh);
        glDeleteBuffers(vboMesh);

        glDeleteVertexArrays(vao);

        GL.setCapabilities(null);

        glfwFreeCallbacks(window);
        glfwTerminate();
        Objects.requireNonNull(glfwSetErrorCallback(null)).free();

        if (debugCB != null) {
            debugCB.free();
        }

        NFD_Quit();
    }

    private void run() {
        try (var stack = stackPush()) {
            var gpuTimes = stack.callocFloat(3);

            while (!glfwWindowShouldClose(window)) {
                glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

                if (mesh != null) {
                    renderMesh(gpuTimes);
                }
                renderHUD();

                glfwSwapBuffers(window);
                glfwPollEvents();
            }
        } finally {
            cleanup();
        }
    }

    private static int buildShaderProgram(String vsh, String fsh) {
        var vshader = glCreateShader(GL_VERTEX_SHADER);
        glShaderSource(vshader, vsh);
        glCompileShader(vshader);
        if (glGetShaderi(vshader, GL_COMPILE_STATUS) == GL_FALSE) {
            throw new IllegalStateException(glGetShaderInfoLog(vshader));
        }

        var fshader = glCreateShader(GL_FRAGMENT_SHADER);
        glShaderSource(fshader, fsh);
        glCompileShader(fshader);
        if (glGetShaderi(fshader, GL_COMPILE_STATUS) == GL_FALSE) {
            throw new IllegalStateException(glGetShaderInfoLog(fshader));
        }

        var program = glCreateProgram();
        glAttachShader(program, vshader);
        glAttachShader(program, fshader);
        glLinkProgram(program);
        if (glGetProgrami(program, GL_LINK_STATUS) == GL_FALSE) {
            throw new IllegalStateException(glGetProgramInfoLog(program));
        }

        glDeleteShader(fshader);
        glDeleteShader(vshader);

        return program;
    }

    private void updateViewport(int width, int height) {
        glViewport(0, 0, width, height);

        var fovY  = 45.0;
        var zNear = 0.01;
        var zFar  = 100.0;

        var aspect = (double)width / height;

        var fH = tan(fovY / 360 * PI) * zNear;
        var fW = fH * aspect;

        projectionMatrix
            .setFrustum(-fW, fW, -fH, fH, zNear, zFar);

        modelViewProjectionMatrixHUD
            .setOrtho(0.0, width, height, 0.0, -1.0, 1.0)
            .translate(4.0, 4.0, 0.0)
            .scale(2.0, 2.0, 1.0);
    }

    private void renderMesh(FloatBuffer gpuTimes) {
        if (!fragmentShader) {
            if (Platform.get() != Platform.MACOSX) {
                glEnable(GL_RASTERIZER_DISCARD); // slower on macOS
            } else {
                glViewport(0, 0, 0, 0);
                glColorMask(false, false, false, false);
                glDepthMask(false);
            }
        }

        glUseProgram(programMesh);

        try (var frame = stackPush()) {
            var uniform = frame.mallocFloat(4 * 4);

            glUniformMatrix4fv(uniformModelViewProjectionMatrix, false,
                projectionMatrix
                    .mulPerspectiveAffine(modelViewMatrix, modelViewProjectionMatrix)
                    .get(uniform));

            glUniformMatrix3fv(uniformNormalMatrix, false,
                modelViewMatrix
                    .normal(normalMatrix)
                    .get(uniform));
        }
        glUniform1i(uniformCubeSize, cubeSize);

        glBindBuffer(GL_ARRAY_BUFFER, vboMesh);
        glEnableVertexAttribArray(0);
        glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
        if (hasNormals) {
            glEnableVertexAttribArray(1);
            glVertexAttribPointer(1, 3, GL_FLOAT, false, 0, meshRender.npoints() * 3 * 4);
        } else {
            setDefaultNormal();
        }

        gpuTimer.startGPUTimer();

        glDrawElementsInstanced(GL_TRIANGLES, meshRender.ntriangles() * 3, GL_UNSIGNED_INT, 0, cubeSize * cubeSize * cubeSize);

        if (hasNormals) {
            glDisableVertexAttribArray(1);
        }

        if (wireframe) {
            glEnable(GL_POLYGON_OFFSET_LINE);
            glPolygonMode(GL_FRONT_AND_BACK, GL_LINE);
            glPolygonOffset(-1, -1);

            if (hasNormals) {
                setDefaultNormal();
            }
            glDrawElementsInstanced(GL_TRIANGLES, meshRender.ntriangles() * 3, GL_UNSIGNED_INT, 0, cubeSize * cubeSize * cubeSize);

            glPolygonOffset(0.0f, 0.0f);
            glPolygonMode(GL_FRONT_AND_BACK, GL_FILL);
            glDisable(GL_POLYGON_OFFSET_LINE);
        }

        glDisableVertexAttribArray(0);
        glBindBuffer(GL_ARRAY_BUFFER, 0);

        if (!fragmentShader) {
            if (Platform.get() != Platform.MACOSX) {
                glDisable(GL_RASTERIZER_DISCARD);
            } else {
                glDepthMask(true);
                glColorMask(true, true, true, true);
                glViewport(0, 0, width, height);
            }
        }

        glUseProgram(0);

        // We may get multiple results.
        var n = gpuTimer.stopGPUTimer(gpuTimes, 3);
        for (var i = 0; i < n; i++) {
            gpuGraph.update(gpuTimes.get(i));
        }
    }

    private void setDefaultNormal() {
        var v = modelViewMatrix.normalizedPositiveY(new Vector3d());
        glVertexAttrib3f(1, (float)v.x, (float)v.y, (float)v.z);
    }

    private void renderHUD() {
        glUseProgram(programHUD);

        try (var frame = stackPush()) {
            glUniformMatrix4fv(uniformModelViewProjectionMatrixHUD, false, modelViewProjectionMatrixHUD.get(frame.mallocFloat(4 * 4)));
        }

        glBindBuffer(GL_ARRAY_BUFFER, vboHUD);
        glEnableVertexAttribArray(0);
        glVertexAttribPointer(0, 2, GL_FLOAT, false, 4 * 4, 0);
        glEnableVertexAttribArray(1);
        glVertexAttribPointer(1, 4, GL_UNSIGNED_BYTE, true, 4 * 4, 3 * 4);

        glDrawArrays(GL_TRIANGLES, 0, vboHUDVertexCount);

        glDisableVertexAttribArray(1);

        var avg = gpuGraph.getAverage();
        if (avg != 0.0f) {
            try (var frame = stackPush()) {
                var text  = frame.malloc(4 * 1024);
                var quads = stb_easy_font_print((width - 100) / 2, 8, String.format("%.2f ms", avg * 1000.0f), null, text);
                text.limit(quads * 4 * 16);

                var triangles = frame.malloc(quads * 6 * 16);
                copyQuadsToTriangles(text, triangles);

                glBindBuffer(GL_ARRAY_BUFFER, vboPerf);
                glBufferSubData(GL_ARRAY_BUFFER, 0, triangles);

                glVertexAttribPointer(0, 2, GL_FLOAT, false, 4 * 4, 0);
                glVertexAttrib4f(1, 1.0f, 1.0f, 1.0f, 1.0f);
                glDrawArrays(GL_TRIANGLES, 0, quads * 6);
            }
        }

        glDisableVertexAttribArray(0);
        glBindBuffer(GL_ARRAY_BUFFER, 0);

        glUseProgram(0);
    }

    private void setCubeSize(int size) {
        cubeSize = size;

        modelViewMatrix
            .translation(0.0, 0.0, -cubeSize * 2)
            .rotateX(toRadians(45.0))
            .rotateY(toRadians(45.0));

        updateHUD();
    }

    private void updateMesh() {
        if (meshKey != -1) {
            updateMesh(meshKey);
        }
    }

    private void updateMesh(int key) {
        meshKey = key;

        var mesh = switch (key) {
            case GLFW_KEY_1 -> par_shapes_create_parametric_sphere(slices, stacks);
            case GLFW_KEY_2 -> par_shapes_create_hemisphere(slices, stacks);
            case GLFW_KEY_3 -> par_shapes_create_cylinder(slices, stacks);
            case GLFW_KEY_4 -> par_shapes_create_torus(slices, stacks, 0.25f);
            case GLFW_KEY_5 -> par_shapes_create_trefoil_knot(slices, stacks, 1.0f);
            case GLFW_KEY_6 -> {
                var shape = par_shapes_create_klein_bottle(slices, stacks);
                if (shape != null) {
                    par_shapes_scale(shape, 0.1f, 0.1f, 0.1f);
                }
                yield shape;
            }
            case GLFW_KEY_7 -> {
                var program =
                    """
                    sx 2 sy 2
                    ry 90 rx 90
                    shape tube rx 15  call rlimb rx -15
                    shape tube rx -15 call llimb rx 15
                    shape tube ry 15  call rlimb ry -15
                    shape tube ry 15  call llimb ry -15
                    rule rlimb
                        sx 0.925 sy 0.925 tz 1 rx 1.2
                        call rlimb2
                    rule rlimb2.1
                        shape connect
                        call rlimb
                    rule rlimb2.1
                        rx 15  shape tube call rlimb rx -15
                        rx -15 shape tube call llimb rx 15
                    rule rlimb.1
                        call llimb
                    rule llimb.1
                        call rlimb
                    rule llimb.10
                        sx 0.925 sy 0.925
                        tz 1
                        rx -1.2
                        shape connect
                        call llimb""";

                var rand = new Random(seed);
                var shape = par_shapes_create_lsystem(program, slices, 60, _ -> rand.nextFloat(), NULL);
                if (shape != null) {
                    par_shapes_scale(shape, 0.05f, 0.05f, 0.05f);
                }
                yield shape;
            }
            case GLFW_KEY_8 -> par_shapes_create_rock(seed, subdivisions);
            default -> null;
        };

        if (mesh != null) {
            par_shapes_scale(mesh, 0.4f, 0.4f, 0.4f);
            setMesh(mesh);
        }
    }

    private static ParShapesMesh replaceMesh(ParShapesMesh oldMesh, ParShapesMesh newMesh) {
        if (oldMesh != null && oldMesh != newMesh) {
            par_shapes_free_mesh(oldMesh);
        }
        return newMesh;
    }

    private void setMesh(ParShapesMesh newMesh) {
        par_shapes_clone(
            mesh = replaceMesh(mesh, newMesh),
            meshOptimized = replaceMesh(meshOptimized, par_shapes_create_empty())
        );

        optimize(meshOptimized);
        updateMeshGPU();
        updateHUD();
    }

    private void updateMeshGPU() {
        var mesh = meshRender = optimized ? meshOptimized : this.mesh;

        var vc = mesh.npoints();

        glBindBuffer(GL_ARRAY_BUFFER, vboMesh);
        glBufferData(GL_ARRAY_BUFFER, vc * (3 + 3 + 2) * 4, GL_STATIC_DRAW);

        glBufferSubData(GL_ARRAY_BUFFER, vc * (0 + 0) * 4, mesh.points(vc * 3));

        var normals = mesh.normals(vc * 3);
        if (hasNormals = normals != null) {
            glBufferSubData(GL_ARRAY_BUFFER, vc * (3 + 0) * 4, normals);
        }

        var tc = mesh.ntriangles();

        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, iboMesh);
        glBufferData(GL_ELEMENT_ARRAY_BUFFER, mesh.triangles(tc * 3), GL_STATIC_DRAW);
    }

    private void updateHUD() {
        var color  = memAlloc(4);
        var buffer = memAlloc(1024 * 128);

        setColor(color, 255, 255, 255, 0);
        String[] meshes = {
            "Sphere",
            "Hemisphere",
            "Cylinder",
            "Torus",
            "Trefoil knot",
            "Klein bottle",
            "l-system",
            "Rock"
        };

        for (var i = 0; i < meshes.length; i++) {
            if (i == meshKey - GLFW_KEY_1) {
                setColor(color, 255, 0, 255, 255);
            } else {
                setColor(color, 255, 255, 255, 255);
            }

            print(0, i * 10, "(" + (i + 1) + ") " + meshes[i], color, buffer);
        }
        if (meshKey == -1) {
            setColor(color, 255, 0, 255, 255);
        } else {
            setColor(color, 255, 255, 255, 255);
        }
        var i = meshes.length;
        print(0, i * 10, "(Ctrl+O) Custom", color, buffer);
        i += 2;

        if (mesh != null) {
            setColor(color, 255, 255, 255, 255);
            print(4, i * 10, "Vertices: " + meshRender.npoints(), color, buffer);
            i++;
            print(0, i * 10, "Triangles: " + meshRender.ntriangles(), color, buffer);
        }

        String[] controls = {
            "(F1-3) Optimization Level:",
            "(-/+) VCache Size:",
            "(O) Optimized:",
            "(W) Wireframe:",
            "(F) Fragment Shader:",
            "(up/down) Slices:",
            "(left/right) Stacks:",
            "(page -/+) Seed:",
            "(CTRL page -/+) Subdivisions:",
            "(CTRL -/+) Instances:"
        };

        var alignment = stb_easy_font_width(controls[controls.length - 2]);

        var y = height / 2 - controls.length * 10 - 4;

        setColor(color, 255, 255, 0, 255);

        i = 0;
        y = print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + (optimizationLevel + 1), color, buffer);
        i++;
        y = print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + vcacheSize, color, buffer);
        i++;
        y = print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + (optimized ? "ON" : "OFF"), color, buffer);
        i++;
        y = print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + (wireframe ? "ON" : "OFF"), color, buffer);
        i++;
        y = print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + (fragmentShader ? "ON" : "OFF"), color, buffer);
        i++;

        if (meshKey == -1 || meshKey == GLFW_KEY_8) {
            setColor(color, 64, 64, 0, 255);
        }
        y = print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + slices, color, buffer);
        i++;
        if (meshKey == -1 || meshKey == GLFW_KEY_7) {
            setColor(color, 64, 64, 0, 255);
        }
        y = print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + stacks, color, buffer);
        i++;

        if (meshKey == GLFW_KEY_7 || meshKey == GLFW_KEY_8) {
            setColor(color, 255, 255, 0, 255);
        } else {
            setColor(color, 64, 64, 0, 255);
        }
        y = print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + seed, color, buffer);
        i++;
        if (meshKey == GLFW_KEY_8) {
            setColor(color, 255, 255, 0, 255);
        } else {
            setColor(color, 64, 64, 0, 255);
        }
        y = print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + subdivisions, color, buffer);
        i++;
        setColor(color, 255, 255, 0, 255);
        print(alignment - stb_easy_font_width(controls[i]), y, controls[i] + " " + cubeSize + "^3", color, buffer);

        if (mesh == null) {
            var msg = "Error in mesh generation!";

            setColor(color, 255, 0, 0, 255);
            print(
                (width / 2 - stb_easy_font_width(msg)) / 2,
                (height / 2 - 5) / 2,
                msg, color, buffer
            );
        } else {
            var msg = "ACMR: " + (optimized ? acmrOptimized : acmr);
            print((width / 2) - stb_easy_font_width(msg) - 2, 20, msg, color, buffer);

            msg = "OVDR: " + (optimized ? ovdrOptimized : ovdr);
            print((width / 2) - stb_easy_font_width(msg) - 2, 30, msg, color, buffer);
        }

        buffer.flip();

        // convert to triangles
        var triangles = copyQuadsToTriangles(buffer, null);
        try {
            vboHUDVertexCount = triangles.limit() >> 4;

            glBindBuffer(GL_ARRAY_BUFFER, vboHUD);
            glBufferData(GL_ARRAY_BUFFER, triangles, GL_STATIC_DRAW);
        } finally {
            memFree(triangles);
        }

        memFree(color);
        memFree(buffer);
    }

    private static void setColor(ByteBuffer color, int r, int g, int b, int a) {
        color
            .put(0, (byte)r)
            .put(1, (byte)g)
            .put(2, (byte)b)
            .put(3, (byte)a);
    }

    private static int print(int x, int y, String text, ByteBuffer color, ByteBuffer buffer) {
        var quads = stb_easy_font_print(x, y, text, color, buffer);
        buffer.position(buffer.position() + quads * (4 * 4 * 4));
        return y + 10;
    }

    private static ByteBuffer copyQuadsToTriangles(ByteBuffer quads, ByteBuffer triangles) {
        var vertexCount = quads.remaining() >> 4;
        var quadCount   = vertexCount >> 2;

        if (triangles == null) {
            triangles = memAlloc(quadCount * 6 * 16);
        }

        var s = memAddress(quads);
        var t = memAddress(triangles);

        for (var i = 0; i < quadCount; i++) {
            var quad = s + i * (4 * 16);

            var triangle = t + i * (6 * 16);

            memCopy(quad + 0 * 16, triangle + 0 * 16, 16);
            memCopy(quad + 2 * 16, triangle + 1 * 16, 16);
            memCopy(quad + 1 * 16, triangle + 2 * 16, 16);

            memCopy(quad + 0 * 16, triangle + 3 * 16, 16);
            memCopy(quad + 3 * 16, triangle + 4 * 16, 16);
            memCopy(quad + 2 * 16, triangle + 5 * 16, 16);
        }

        return triangles;
    }

    private void importMesh() {
        try (var stack = stackPush()) {
            var pp = stack.mallocPointer(1);

            var result = NFD_OpenDialog(pp, ASSIMP_FILTER_LIST, Paths.get("modules/samples/src/test/resources/demo").toAbsolutePath().toString());
            switch (result) {
                case NFD_OKAY -> {
                    var filePath = pp.getStringUTF8(0);
                    NFD_FreePath(pp.get(0));

                    var scene = importScene(stack, filePath);
                    if (scene != null) {
                        try {
                            var meshes = scene.mMeshes();
                            for (var i = 0; i < (meshes == null ? 0 : meshes.remaining()); i++) {
                                var aiMesh = AIMesh.create(meshes.get(i));
                                try {
                                    var mesh = copyAssimpToParShapes(aiMesh);
                                    par_shapes_scale(mesh, 0.4f, 0.4f, 0.4f);
                                    setMesh(mesh);
                                    break;
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        } finally {
                            aiFreeScene(scene);
                        }
                    } else {
                        System.err.println("Failed to load scene");
                    }
                }
                case NFD_ERROR -> System.err.format("Error: %s\n", NFD_GetError());
            }
        }
    }

    private @Nullable AIScene importScene(MemoryStack stack, String filePath) {
        // buffer cache (AIFileIO's OpenProc/CloseProc may be called multiple times per file)
        var dataMap = new HashMap<String, ByteBuffer>();

        var fileIO = AIFileIO.malloc(stack)
            .OpenProc((_, fileName, _) -> {
                var path = memUTF8(fileName);

                var buffer = dataMap.get(path);
                if (buffer == null) {
                    try {
                        buffer = ioResourceToByteBuffer(path, 8192);
                        dataMap.put(path, buffer);
                    } catch (IOException e) {
                        throw new RuntimeException("Could not open file: " + path, e);
                    }
                } else {
                    buffer.clear(); // reset position
                }

                var data = buffer;
                return AIFile.malloc(stack)
                    .ReadProc((_, pBuffer, size, count) -> {
                        var max = min(data.remaining() / size, count);
                        memCopy(memAddress(data), pBuffer, max * size);
                        data.position(data.position() + (int)(max * size));
                        return max;
                    })
                    .WriteProc((_, _, _, _) -> { throw new IllegalStateException(); })
                    .TellProc(_ -> data.position())
                    .FileSizeProc(_ -> data.limit())
                    .SeekProc((_, offset, origin) -> {
                        if (origin == aiOrigin_SET) {
                            data.position((int)offset);
                        } else if (origin == aiOrigin_CUR) {
                            data.position(data.position() + (int)offset);
                        } else if (origin == aiOrigin_END) {
                            data.position(data.limit() - (int)offset);
                        }
                        return 0;
                    })
                    .FlushProc(_ -> { throw new IllegalStateException(); })
                    .UserData(NULL)
                    .address();
            })
            .CloseProc((_, pFile) -> {
                var file = AIFile.create(pFile);

                file.FlushProc().free();
                file.SeekProc().free();
                file.FileSizeProc().free();
                file.TellProc().free();
                file.WriteProc().free();
                file.ReadProc().free();
            })
            .UserData(NULL);

        var logStream = AILogStream.malloc(stack);
        aiGetPredefinedLogStream(aiDefaultLogStream_STDERR, (CharSequence)null, logStream);
        aiAttachLogStream(logStream);

        aiEnableVerboseLogging(true);

        var scene = aiImportFileExWithProperties(filePath,
            aiProcess_JoinIdenticalVertices |
            aiProcess_Triangulate |
            aiProcess_GenSmoothNormals |
            aiProcess_PreTransformVertices,
            fileIO,
            propertyStore
        );

        aiDetachLogStream(logStream);

        fileIO.CloseProc().free();
        fileIO.OpenProc().free();

        return scene;
    }

    private static ParShapesMesh copyAssimpToParShapes(AIMesh aiMesh) {
        var mesh = par_shapes_create_empty();
        if (mesh == null) {
            throw new OutOfMemoryError();
        }

        memPutInt(mesh.address() + ParShapesMesh.NPOINTS, aiMesh.mNumVertices());
        memPutInt(mesh.address() + ParShapesMesh.NTRIANGLES, aiMesh.mNumFaces());

        memPutAddress(mesh.address() + ParShapesMesh.POINTS, memAddress(copyAssimpToParShapes(aiMesh.mVertices())));
        var normals = aiMesh.mNormals();
        if (normals != null) {
            memPutAddress(mesh.address() + ParShapesMesh.NORMALS, memAddress(copyAssimpToParShapes(normals)));
        }

        var faces = aiMesh.mFaces();

        var triangles = memAllocInt(faces.remaining() * 3);
        for (var face : faces) {
            var indices = face.mIndices();
            if (indices.remaining() != 3) {
                throw new IllegalStateException();
            }
            triangles.put(indices.get(0));
            triangles.put(indices.get(1));
            triangles.put(indices.get(2));
        }
        triangles.flip();

        memPutAddress(mesh.address() + ParShapesMesh.TRIANGLES, memAddress(triangles));

        return mesh;
    }

    private static FloatBuffer copyAssimpToParShapes(AIVector3D.Buffer ai) {
        var ps = memAllocFloat(ai.remaining() * 3);
        for (var i = 0; i < ai.remaining(); i++) {
            var v = ai.get(i);

            var p = i * 3;
            ps.put(p + 0, v.x());
            ps.put(p + 1, v.y());
            ps.put(p + 2, v.z());
        }
        return ps;
    }

    private void shuffleMesh() {
        var ntriangles = mesh.ntriangles();

        var order = new int[ntriangles];
        for (var i = 0; i < ntriangles; i++) {
            order[i] = i;
        }
        var random = ThreadLocalRandom.current();
        for (var i = order.length - 1; 0 < i; i--) {
            var index = random.nextInt(i + 1);
            var tmp   = order[index];
            order[index] = order[i];
            order[i] = tmp;
        }

        var triangles = mesh.triangles(mesh.ntriangles() * 3);
        var shuffled  = memAllocInt(triangles.remaining());
        try {
            for (var i = 0; i < ntriangles; i++) {
                var src = i * 3;
                var trg = order[i] * 3;

                shuffled.put(trg + 0, triangles.get(src + 0));
                shuffled.put(trg + 1, triangles.get(src + 1));
                shuffled.put(trg + 2, triangles.get(src + 2));
            }
            triangles.put(shuffled);
            triangles.flip();
            shuffled.flip();
        } finally {
            memFree(shuffled);
        }

        printStats("BEFORE", mesh);
        if (!optimized) {
            updateMeshGPU();
        }
        updateHUD();
    }

    private void optimize(ParShapesMesh mesh) {
        printStats("BEFORE", mesh);

        System.out.println("\nOptimizing...");
        var t = System.nanoTime();

        var indices = mesh.triangles(mesh.ntriangles() * 3);
        meshopt_optimizeVertexCache(indices, indices, mesh.npoints());

        if (0 < optimizationLevel) {
            var positions = mesh.points(mesh.npoints() * 3);
            meshopt_optimizeOverdraw(indices, indices, positions, mesh.npoints(), 3 * Float.BYTES, 1.05f);

            if (1 < optimizationLevel) {
                var remap = memAllocInt(mesh.npoints());

                meshopt_optimizeVertexFetchRemap(remap, indices);

                meshopt_remapIndexBuffer(indices, indices, mesh.ntriangles() * 3, remap);
                meshopt_remapVertexBuffer(
                    memByteBuffer(positions),
                    memByteBuffer(positions),
                    mesh.npoints(),
                    3 * Float.BYTES,
                    remap
                );

                var normals = mesh.normals(mesh.npoints() * 3);
                if (normals != null) {
                    meshopt_remapVertexBuffer(
                        memByteBuffer(normals),
                        memByteBuffer(normals),
                        mesh.npoints(),
                        3 * Float.BYTES,
                        remap
                    );
                }
            }
        }

        t = System.nanoTime() - t;
        System.out.println("DONE in " + (t / 1_000_000L) + "ms");

        printStats("AFTER", mesh);
    }

    private void printStats(String title, ParShapesMesh mesh) {
        System.out.println();
        System.out.println(title);

        try (var stack = stackPush()) {
            var vcacheStats = meshopt_analyzeVertexCache(
                mesh.triangles(mesh.ntriangles() * 3),
                mesh.npoints(),
                vcacheSize, 0, 0,
                //32, 32, 32, // NVIDIA
                //14, 64, 128, // AMD
                //128, 0, 0, // INTEL
                MeshoptVertexCacheStatistics.malloc(stack)
            );

            System.out.println("\tACMR: " + vcacheStats.acmr());
            System.out.println("\tATVR: " + vcacheStats.atvr());
            if ("BEFORE".equals(title)) {
                acmr = vcacheStats.acmr();
            } else {
                acmrOptimized = vcacheStats.acmr();
            }

            if (optimizationLevel != 0) {
                var overdrawStats = meshopt_analyzeOverdraw(
                    mesh.triangles(mesh.ntriangles() * 3),
                    mesh.points(mesh.npoints() * 3),
                    mesh.npoints(),
                    3 * Float.BYTES,
                    MeshoptOverdrawStatistics.malloc(stack)
                );

                var avg = max(0.0f, overdrawStats.overdraw());
                System.out.println("\tOverdraw: " + avg);
                System.out.println("\tPixels Covered: " + overdrawStats.pixels_covered());
                System.out.println("\tPixels Shaded: " + overdrawStats.pixels_shaded());
                if ("BEFORE".equals(title)) {
                    ovdr = avg;
                } else {
                    ovdrOptimized = avg;
                }
            } else {
                ovdr = ovdrOptimized = -1.0f;
            }
        }
    }

    // From NanoVG ExampleGL3

    private static final int GRAPH_HISTORY_COUNT = 100;
    private static final int GPU_QUERY_COUNT     = 5;

    static class PerfGraph {
        float[] values = new float[GRAPH_HISTORY_COUNT];
        int     head;

        void update(float frameTime) {
            head = (head + 1) % GRAPH_HISTORY_COUNT;
            values[head] = frameTime;
        }

        float getAverage() {
            float avg = 0;
            for (var i = 0; i < GRAPH_HISTORY_COUNT; i++) {
                avg += values[i];
            }
            return avg / GRAPH_HISTORY_COUNT;
        }
    }

    static class GPUTimer {
        final boolean supported;

        final IntBuffer queries;

        int cur,
            ret;

        GPUTimer() {
            var caps = GL.getCapabilities();
            supported = caps.OpenGL33 || caps.GL_ARB_timer_query;
            if (supported) {
                queries = BufferUtils.createIntBuffer(GPU_QUERY_COUNT);
                glGenQueries(queries);
            } else {
                queries = null;
            }
        }

        void startGPUTimer() {
            if (!supported) {
                return;
            }
            glBeginQuery(GL_TIME_ELAPSED, queries.get(cur % GPU_QUERY_COUNT));
            cur++;
        }

        int stopGPUTimer(FloatBuffer times, int maxTimes) {
            if (!supported) {
                return 0;
            }

            glEndQuery(GL_TIME_ELAPSED);

            var n = 0;
            try (var stack = stackPush()) {
                var available   = stack.ints(1);
                var timeElapsed = stack.mallocLong(1);
                while (available.get(0) != 0 && ret <= cur) {
                    // check for results if there are any
                    glGetQueryObjectiv(queries.get(ret % GPU_QUERY_COUNT), GL_QUERY_RESULT_AVAILABLE, available);
                    if (available.get(0) != 0) {
                        glGetQueryObjectui64v(queries.get(ret % GPU_QUERY_COUNT), GL_QUERY_RESULT, timeElapsed);
                        ret++;
                        if (n < maxTimes) {
                            times.put(n, (float)(timeElapsed.get(0) * 1e-9));
                            n++;
                        }
                    }
                }
            }
            return n;
        }
    }

}