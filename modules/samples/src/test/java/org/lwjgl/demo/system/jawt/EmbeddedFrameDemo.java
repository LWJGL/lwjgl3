/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.system.jawt;

import org.lwjgl.demo.opengl.*;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
import org.lwjgl.system.*;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.concurrent.*;

import static org.lwjgl.demo.system.jawt.EmbeddedFrameUtil.*;
import static org.lwjgl.glfw.Callbacks.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.system.MemoryUtil.*;

/** AWT frame embedded in GLFW using jawt. */
public final class EmbeddedFrameDemo {

    private static boolean focused;

    private static GLXGears gears;

    private EmbeddedFrameDemo() {
    }

    static void main() {
        if (Platform.get() == Platform.MACOSX) {
            Toolkit.getDefaultToolkit();
        }

        GLFWErrorCallback.createPrint().set();
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize glfw");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        glfwWindowHint(GLFW_SCALE_TO_MONITOR, GLFW_TRUE);
        glfwWindowHint(GLFW_OPENGL_DEBUG_CONTEXT, GLFW_TRUE);
        if (glfwGetPlatform() == GLFW_PLATFORM_COCOA) {
            glfwWindowHint(GLFW_COCOA_RETINA_FRAMEBUFFER, GLFW_FALSE);
        }

        var WIDTH  = 300;
        var HEIGHT = 300;

        var window = glfwCreateWindow(WIDTH, HEIGHT, "GLFW Gears Demo", NULL, NULL);
        if (window == NULL) {
            throw new RuntimeException("Failed to create the GLFW window");
        }

        var FRAME_WIDTH  = 200;
        var FRAME_HEIGHT = 32;

        var ef = embeddedFrameCreate(window);
        System.out.println("Embedded frame implementation: " + ef.getClass());
        //ef.setFocusableWindowState(false);

        var pane = new JPanel();
        pane.setLayout(new BoxLayout(pane, BoxLayout.LINE_AXIS));
        ef.add(pane);

        var btn = new JButton("JButton");
        btn.addActionListener(_ -> System.out.println("Button clicked!"));
        pane.add(btn);

        var text = new JTextField("JTextField", 20);
        pane.add(text);

        glfwSetFramebufferSizeCallback(window, (_, width, height) -> {
            if (width == 0 || height == 0) {
                return;
            }

            gears.setSize(width, height);

            EventQueue.invokeLater(() -> {
                embeddedFrameSetBounds(ef, width - FRAME_WIDTH, height - FRAME_HEIGHT, FRAME_WIDTH, FRAME_HEIGHT);
                ef.invalidate();
            });
        });
        glfwSetWindowFocusCallback(window, (_, focused) -> {
            EmbeddedFrameDemo.focused = focused;
            System.out.println("GLFW " + (focused ? "gained" : "lost") + " focus");
        });
        glfwSetMouseButtonCallback(window, (windowHnd, _, _, _) -> {
            if (!focused) {
                glfwFocusWindow(windowHnd);
            }
        });
        glfwSetKeyCallback(window, (windowHnd, key, _, action, _) -> {
            if (action != GLFW_RELEASE) {
                return;
            }

            switch (key) {
                case GLFW_KEY_ESCAPE -> glfwSetWindowShouldClose(windowHnd, true);
                default -> System.out.println("GLFW key: " + key);
            }
        });

        glfwMakeContextCurrent(window);
        GL.createCapabilities();
        var debugProc = GLUtil.setupDebugMessageCallback();

        gears = new GLXGears();

        glfwSetWindowRefreshCallback(window, windowHnd -> {
            gears.render();
            gears.animate();
            glfwSwapBuffers(windowHnd);
        });

        glfwSwapInterval(1);
        glfwShowWindow(window);

        while (!glfwWindowShouldClose(window)) {
            glfwPollEvents();

            gears.render();
            gears.animate();

            glfwSwapBuffers(window);
        }

        // clean-up

        var latch = new CountDownLatch(1);

        EventQueue.invokeLater(() -> {
            ef.dispose();
            latch.countDown();
        });

        try {
            // Wait for the frame to be disposed
            while (!latch.await(10, TimeUnit.MILLISECONDS)) {
                glfwPollEvents();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (debugProc != null) {
            debugProc.free();
        }

        glfwFreeCallbacks(window);
        glfwDestroyWindow(window);

        glfwTerminate();
        Objects.requireNonNull(glfwSetErrorCallback(null)).free();
    }

}