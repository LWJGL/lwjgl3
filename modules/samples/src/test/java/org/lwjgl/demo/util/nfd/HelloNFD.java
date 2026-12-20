/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.util.nfd;

import org.lwjgl.*;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
import org.lwjgl.system.*;
import org.lwjgl.util.nfd.*;

import java.util.*;

import static org.lwjgl.glfw.Callbacks.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.glfw.GLFWNativeCocoa.*;
import static org.lwjgl.glfw.GLFWNativeWayland.*;
import static org.lwjgl.glfw.GLFWNativeWin32.*;
import static org.lwjgl.glfw.GLFWNativeX11.*;
import static org.lwjgl.opengl.GL11C.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.util.nfd.NativeFileDialog.*;

public final class HelloNFD {

    private HelloNFD() {
    }

    static void main() {
        int    mod;
        String modDescr;
        if (Platform.get() == Platform.MACOSX) {
            mod = GLFW_MOD_SUPER;
            modDescr = "Cmd";
        } else {
            mod = GLFW_MOD_CONTROL;
            modDescr = "Ctrl";
        }

        GLFWErrorCallback.createPrint().set();
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        var window = glfwCreateWindow(300, 300, "Hello NativeFileDialog!", NULL, NULL);
        if (window == NULL) {
            throw new RuntimeException("Failed to create the GLFW window");
        }

        int handleType;
        var handleWindow = switch (glfwGetPlatform()) {
            case GLFW_PLATFORM_X11 -> {
                handleType = NFD_WINDOW_HANDLE_TYPE_X11;
                yield glfwGetX11Window(window);
            }
            case GLFW_PLATFORM_WAYLAND -> {
                handleType = NFD_WINDOW_HANDLE_TYPE_WAYLAND;
                yield glfwGetWaylandWindow(window);
            }
            case GLFW_PLATFORM_COCOA -> {
                handleType = NFD_WINDOW_HANDLE_TYPE_COCOA;
                yield glfwGetCocoaWindow(window);
            }
            case GLFW_PLATFORM_WIN32 -> {
                handleType = NFD_WINDOW_HANDLE_TYPE_WINDOWS;
                yield glfwGetWin32Window(window);
            }
            default -> {
                handleType = NFD_WINDOW_HANDLE_TYPE_UNSET;
                yield NULL;
            }
        };

        glfwSetKeyCallback(window, (windowHnd, key, _, action, mods) -> {
            if (action == GLFW_RELEASE) {
                return;
            }

            switch (key) {
                case GLFW_KEY_ESCAPE -> glfwSetWindowShouldClose(windowHnd, true);
                case GLFW_KEY_O -> {
                    if ((mods & mod) != 0) {
                        if ((mods & GLFW_MOD_ALT) != 0) {
                            if ((mods & GLFW_MOD_SHIFT) != 0) {
                                openFolderMultiple(handleType, handleWindow);
                            } else {
                                openFolder(handleType, handleWindow);
                            }
                        } else if ((mods & GLFW_MOD_SHIFT) != 0) {
                            openMulti(handleType, handleWindow);
                        } else {
                            openSingle(handleType, handleWindow);
                        }
                    }
                }
                case GLFW_KEY_S -> {
                    if ((mods & mod) != 0) {
                        save(handleType, handleWindow);
                    }
                }
            }
        });

        if (handleType != NFD_WINDOW_HANDLE_TYPE_WAYLAND) {
            // Center window
            var vidmode = Objects.requireNonNull(glfwGetVideoMode(glfwGetPrimaryMonitor()));
            glfwSetWindowPos(
                window,
                (vidmode.width() - 300) / 2,
                (vidmode.height() - 300) / 2
            );
        }

        glfwMakeContextCurrent(window);
        GL.createCapabilities();

        glfwSwapInterval(1);

        System.out.println("Press " + modDescr + "+O to launch the single file open dialog.");
        System.out.println("Press " + modDescr + "+Shift+O to launch the multi file open dialog.");
        System.out.println("Press " + modDescr + "+Alt+O to launch the folder select dialog.");
        System.out.println("Press " + modDescr + "+Shift+Alt+O to launch the multi folder select dialog.");
        System.out.println("Press " + modDescr + "+S to launch the file save dialog.");

        if (NFD_Init() != NFD_OKAY) {
            throw new IllegalStateException(NFD_GetError());
        }
        try {
            if (handleType == NFD_WINDOW_HANDLE_TYPE_WAYLAND && NFD_SetWaylandDisplay(glfwGetWaylandDisplay()) != NFD_OKAY) {
                throw new IllegalStateException(NFD_GetError());
            }

            while (!glfwWindowShouldClose(window)) {
                glfwPollEvents();

                glClear(GL_COLOR_BUFFER_BIT);
                glfwSwapBuffers(window);
            }
        } finally {
            NFD_Quit();
        }

        GL.setCapabilities(null);

        glfwFreeCallbacks(window);
        glfwDestroyWindow(window);
        glfwTerminate();

        Objects.requireNonNull(glfwSetErrorCallback(null)).free();
    }

    private static void openSingle(int handleType, long handleWindow) {
        try (var stack = stackPush()) {
            var filters = NFDFilterItem.malloc(2, stack);
            filters.get(0)
                .name(stack.UTF8("Images"))
                .spec(stack.UTF8("png,jpg"));
            filters.get(1)
                .name(stack.UTF8("Documents"))
                .spec(stack.UTF8("doc,pdf,txt"));

            var pp = stack.mallocPointer(1);
            checkResult(
                NFD_OpenDialog_With(pp, NFDOpenDialogArgs.calloc(stack)
                    .filterList(filters)
                    .title(stack.UTF8("Import an image or document"))
                    .acceptLabel(stack.UTF8("Import"))
                    .cancelLabel(stack.UTF8("Skip"))
                    .parentWindow(it -> it
                        .type(handleType)
                        .handle(handleWindow))),
                pp
            );
        }
    }

    private static void openMulti(int handleType, long handleWindow) {
        try (var stack = stackPush()) {
            var filters = NFDFilterItem.malloc(2, stack);
            filters.get(0)
                .name(stack.UTF8("Images"))
                .spec(stack.UTF8("png,jpg"));
            filters.get(1)
                .name(stack.UTF8("Documents"))
                .spec(stack.UTF8("doc,pdf,txt"));

            var pp = stack.mallocPointer(1);

            var result = NFD_OpenDialogMultiple_With(pp, NFDOpenDialogArgs.calloc(stack)
                .filterList(filters)
                .parentWindow(it -> it
                    .type(handleType)
                    .handle(handleWindow)));

            switch (result) {
                case NFD_OKAY -> {
                    var pathSet = pp.get(0);

                    var psEnum = NFDPathSetEnum.calloc(stack);
                    NFD_PathSet_GetEnum(pathSet, psEnum);

                    var i = 0;
                    while (NFD_PathSet_EnumNext(psEnum, pp) == NFD_OKAY && pp.get(0) != NULL) {
                        System.out.format("Path %d: %s\n", i++, pp.getStringUTF8(0));
                        NFD_PathSet_FreePath(pp.get(0));
                    }

                    NFD_PathSet_FreeEnum(psEnum);
                    NFD_PathSet_Free(pathSet);
                }
                case NFD_CANCEL -> System.out.println("User pressed cancel.");
                default -> // NFD_ERROR
                    System.err.format("Error: %s\n", NFD_GetError());
            }
        }
    }

    private static void openFolder(int handleType, long handleWindow) {
        try (var stack = stackPush()) {
            var outPath = stack.mallocPointer(1);
            checkResult(
                NFD_PickFolder_With(outPath, NFDPickFolderArgs.calloc(stack)
                    .parentWindow(it -> it
                        .type(handleType)
                        .handle(handleWindow))),
                outPath
            );
        }
    }

    private static void openFolderMultiple(int handleType, long handleWindow) {
        try (var stack = stackPush()) {
            var pp = stack.mallocPointer(1);

            var result = NFD_PickFolderMultiple_With(pp, NFDPickFolderArgs.calloc(stack)
                .parentWindow(it -> it
                    .type(handleType)
                    .handle(handleWindow)));

            switch (result) {
                case NFD_OKAY -> {
                    var pathSet = pp.get(0);

                    var psEnum = NFDPathSetEnum.calloc(stack);
                    NFD_PathSet_GetEnum(pathSet, psEnum);

                    var i = 0;
                    while (NFD_PathSet_EnumNext(psEnum, pp) == NFD_OKAY && pp.get(0) != NULL) {
                        System.out.format("Path %d: %s\n", i++, pp.getStringUTF8(0));
                        NFD_PathSet_FreePath(pp.get(0));
                    }

                    NFD_PathSet_FreeEnum(psEnum);
                    NFD_PathSet_Free(pathSet);
                }
                case NFD_CANCEL -> System.out.println("User pressed cancel.");
                default -> // NFD_ERROR
                    System.err.format("Error: %s\n", NFD_GetError());
            }
        }
    }

    private static void save(int handleType, long handleWindow) {
        try (var stack = stackPush()) {
            var filters = NFDFilterItem.malloc(2, stack);
            filters.get(0)
                .name(stack.UTF8("Documents"))
                .spec(stack.UTF8("doc,pdf,txt"));
            filters.get(1)
                .name(stack.UTF8("Images"))
                .spec(stack.UTF8("png,jpg"));

            var pp = stack.mallocPointer(1);
            checkResult(
                NFD_SaveDialog_With(pp, NFDSaveDialogArgs.calloc(stack)
                    .filterList(filters)
                    .defaultName(stack.UTF8("test.txt"))
                    .parentWindow(it -> it
                        .type(handleType)
                        .handle(handleWindow))),
                pp
            );
        }
    }

    private static void checkResult(int result, PointerBuffer path) {
        switch (result) {
            case NFD_OKAY -> {
                System.out.println("Success!");
                System.out.println(path.getStringUTF8(0));
                NFD_FreePath(path.get(0));
            }
            case NFD_CANCEL -> System.out.println("User pressed cancel.");
            default -> // NFD_ERROR
                System.err.format("Error: %s\n", NFD_GetError());
        }
    }

}