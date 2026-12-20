/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.bgfx;

import org.lwjgl.bgfx.*;
import org.lwjgl.glfw.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.invoke.*;
import java.nio.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

import static org.lwjgl.bgfx.BGFX.*;
import static org.lwjgl.glfw.Callbacks.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * bgfx demo: 25-C99
 *
 * <p>This demo is a Java port of
 * <a href="https://github.com/bkaradzic/bgfx/tree/master/examples/25-c99">https://github.com/bkaradzic/bgfx/tree/master/examples/25-c99</a>.</p>
 *
 * <p>Identical to {@link HelloBGFX}, but bgfx runs on a secondary thread. This is useful on macOS, where there are two options:</p>
 * <ul>
 *     <li>Option 1: Run without {@code -XstartOnFirstThread}. Both GLFW and bgfx can run on the main Java thread (like {@code HelloBGFX}), but for GLFW the {@code glfw_async} implementation <b>must</b> be used.</li>
 *     <li>Option 2: Run with {@code -XstartOnFirstThread}. The normal GLFW implementation can be used on the main Java thread, but bgfx must run on a secondary thread. This is the recommended approach.</li>
 * </ul>
 */
public final class HelloBGFXMT implements AutoCloseable {

    private record FramebufferSize(int width, int height) { }

    private final long window;

    private volatile FramebufferSize framebufferSize;

    private HelloBGFXMT(int width, int height) {
        GLFWErrorCallback.createThrow().set();
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_CLIENT_API, GLFW_NO_API);
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        if (glfwGetPlatform() == GLFW_PLATFORM_COCOA) {
            glfwWindowHint(GLFW_COCOA_RETINA_FRAMEBUFFER, GLFW_FALSE);
        }

        window = glfwCreateWindow(width, height, "25-C99 - Multithreaded", NULL, NULL);
        if (window == NULL) {
            throw new RuntimeException("Error creating GLFW window");
        }

        framebufferSize = new FramebufferSize(width, height);
        glfwSetFramebufferSizeCallback(window, (_, w, h) -> {
            if (w > 0 && h > 0) {
                framebufferSize = new FramebufferSize(w, h);
            }
        });

        glfwSetKeyCallback(window, (window, key, _, action, _) -> {
            if (action != GLFW_RELEASE) {
                return;
            }

            switch (key) {
                case GLFW_KEY_ESCAPE -> glfwSetWindowShouldClose(window, true);
            }
        });
    }

    @Override
    public void close() {
        glfwFreeCallbacks(window);
        glfwDestroyWindow(window);

        glfwTerminate();
        Objects.requireNonNull(glfwSetErrorCallback(null)).free();
    }

    static void main() {
        try (var bgfx = new HelloBGFXMT(1280, 720)) {
            bgfx.runEventLoop();
        }
    }

    private void runEventLoop() {
        var hasError = new AtomicBoolean();

        var graphicsLatch = new CountDownLatch(1);
        var graphicsThread = new Thread(() -> {
            try (var stack = stackPush(); var graphicsRenderer = new GraphicsRenderer(stack, window, framebufferSize)) {
                graphicsLatch.countDown();

                while (!glfwWindowShouldClose(window)) {
                    graphicsRenderer.render(framebufferSize);
                    bgfx_frame(BGFX_FRAME_NONE);
                }
            } catch (Throwable t) {
                t.printStackTrace();
                hasError.set(true);
                graphicsLatch.countDown();
                glfwPostEmptyEvent();
            }
        });
        graphicsThread.start();

        while (true) {
            try {
                glfwPollEvents();
                if (graphicsLatch.await(16, TimeUnit.MILLISECONDS)) {
                    break;
                }
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        }

        glfwShowWindow(window);
        while (!glfwWindowShouldClose(window) && !hasError.get()) {
            glfwWaitEvents();
        }

        try {
            graphicsThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static class GraphicsRenderer implements AutoCloseable {

        private final BGFXSwapChain swapChain;
        private final ByteBuffer    logo;

        GraphicsRenderer(MemoryStack stack, long window, FramebufferSize size) {
            var init = BGFXInit.malloc(stack);
            bgfx_init_ctor(init);
            swapChain = init.swapChain()
                .width(size.width())
                .height(size.height());

            switch (Platform.get()) {
                case FREEBSD, LINUX -> {
                    if (glfwGetPlatform() == GLFW_PLATFORM_WAYLAND) {
                        swapChain
                            .ndt(GLFWNativeWayland.glfwGetWaylandDisplay())
                            .nwh(GLFWNativeWayland.glfwGetWaylandWindow(window));
                        init.platformData().type(BGFX_NATIVE_WINDOW_HANDLE_TYPE_WAYLAND);
                    } else {
                        swapChain
                            .ndt(GLFWNativeX11.glfwGetX11Display())
                            .nwh(GLFWNativeX11.glfwGetX11Window(window));
                    }
                }
                case MACOSX -> swapChain.nwh(GLFWNativeCocoa.glfwGetCocoaWindow(window));
                case WINDOWS -> swapChain.nwh(GLFWNativeWin32.glfwGetWin32Window(window));
            }

            if (!bgfx_init(init)) {
                throw new RuntimeException("Error initializing bgfx renderer");
            }
            bgfx_reset(BGFX_RESET_VSYNC, swapChain);

            System.out.println("bgfx renderer: " + bgfx_get_renderer_name(bgfx_get_renderer_type()));

            // Enable debug text.
            bgfx_set_debug(BGFX_DEBUG_TEXT, BGFX_INVALID_HANDLE, 0);

            bgfx_set_view_clear(0, BGFX_CLEAR_COLOR | BGFX_CLEAR_DEPTH, 0x303030ff, 1.0f, 0);

            logo = Logo.createLogo();
        }

        @Override
        public void close() {
            bgfx_shutdown();
        }

        void render(FramebufferSize size) {
            var width  = size.width();
            var height = size.height();
            if (width != swapChain.width() || height != swapChain.height()) {
                bgfx_reset(BGFX_RESET_VSYNC, swapChain.width(width).height(height));
            }

            // Set view 0 default viewport.
            bgfx_set_view_rect(0, 0, 0, width, height, 0.0f, 1.0f);

            // This dummy draw call is here to make sure that view 0 is cleared
            // if no other draw calls are submitted to view 0.
            var encoder = bgfx_encoder_begin(true);
            bgfx_encoder_touch(encoder, 0);
            bgfx_encoder_end(encoder);

            // Use debug font to print information about this example.
            bgfx_dbg_text_clear(0, false);
            bgfx_dbg_text_image(
                Math.max(width / 2 / 8, 20) - 20,
                Math.max(height / 2 / 16, 6) - 6,
                40,
                12,
                logo,
                160
            );
            debugText(0, 1, 0x0f, "Color can be changed with ANSI \u001b[9;me\u001b[10;ms\u001b[11;mc\u001b[12;ma\u001b[13;mp\u001b[14;me\u001b[0m code too.");

            debugText(80, 1, 0x0f, "\u001b[;0m    \u001b[;1m    \u001b[; 2m    \u001b[; 3m    \u001b[; 4m    \u001b[; 5m    \u001b[; 6m    \u001b[; 7m    \u001b[0m");
            debugText(80, 2, 0x0f, "\u001b[;8m    \u001b[;9m    \u001b[;10m    \u001b[;11m    \u001b[;12m    \u001b[;13m    \u001b[;14m    \u001b[;15m    \u001b[0m");

            debugText(0, 3, 0x1f, "bgfx/examples/25-c99");
            debugText(0, 4, 0x3f, "Description: Initialization and debug text with C99 API.");
        }
    }

    /** {@code bgfx_dbg_text_printf} is variadic, so it is bound here, with a single string argument. */
    interface BGFXVarargs {
        BGFXVarargs $ = ffmGenerate(
            BGFXVarargs.class,
            ffmConfigBuilder(MethodHandles.lookup()).withFunctionProvider(BGFX.getLibrary()).build()
        );

        void bgfx_dbg_text_printf(@FFMUnsigned short _x, @FFMUnsigned short _y, @FFMUnsigned byte _attr, String _format, @FFMFirstVariadicArg String arg);
    }

    private static void debugText(int x, int y, int attr, String text) {
        BGFXVarargs.$.bgfx_dbg_text_printf((short)x, (short)y, (byte)attr, "%s", text);
    }

}