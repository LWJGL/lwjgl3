/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.vulkan.khronos;

import org.joml2.*;
import org.lwjgl.*;
import org.lwjgl.sdl.*;
import org.lwjgl.system.*;
import org.lwjgl.vulkan.*;

import static org.lwjgl.sdl.SDLError.*;
import static org.lwjgl.sdl.SDLEvents.*;
import static org.lwjgl.sdl.SDLInit.*;
import static org.lwjgl.sdl.SDLKeycode.*;
import static org.lwjgl.sdl.SDLTimer.*;
import static org.lwjgl.sdl.SDLVideo.*;
import static org.lwjgl.sdl.SDLVulkan.*;

public class SDLWindow implements Window {

    final long handle;

    public SDLWindow(int width, int height, String title) {
        // SDL must use the same Vulkan implementation that created the instance.
        var path = Platform.get() == Platform.MACOSX && VK.getFunctionProvider() instanceof SharedLibrary library ? library.getPath() : null;
        if (!SDL_InitSubSystem(SDL_INIT_VIDEO) || !SDL_Vulkan_LoadLibrary(path)) {
            throw new IllegalStateException(SDL_GetError());
        }

        handle = SDL_CreateWindow(title, width, height, SDL_WINDOW_RESIZABLE | SDL_WINDOW_VULKAN);
    }

    @Override
    public PointerBuffer getRequiredExtensions() {
        var sdlRequiredExtensions = SDL_Vulkan_GetInstanceExtensions();
        if (sdlRequiredExtensions == null) {
            throw new RuntimeException("sdlRequiredExtensions returned null");
        }
        return sdlRequiredExtensions;
    }

    @Override
    public long create_surface(Demo.Instance instance) {
        if (instance == null) {
            return MemoryUtil.NULL;
        }
        try (var stack = MemoryStack.stackPush()) {
            var pl = stack.mallocLong(1);
            if (!SDL_Vulkan_CreateSurface(handle, instance.getHandle(), null, pl)) {
                throw new IllegalStateException(SDL_GetError());
            }
            return pl.get(0);
        }
    }

    @Override
    public Int2 getExtent() {
        try (var stack = MemoryStack.stackPush()) {
            var width  = stack.mallocInt(1);
            var height = stack.mallocInt(1);
            SDL_GetWindowSize(handle, width, height);
            return new Int2(width.get(0), height.get(0));
        }
    }

    @Override
    public void mainLoop(Demo app) {
        try (var stack = MemoryStack.stackPush()) {
            var event = SDL_Event.calloc(stack);

            mainLoop:
            while (true) {
                while (SDL_PollEvent(event)) {
                    switch (event.type()) {
                        case SDL_EVENT_QUIT -> {
                            break mainLoop;
                        }
                        case SDL_EVENT_KEY_UP -> {
                            if (event.key().key() == SDLK_ESCAPE) {
                                SDL_PushEvent(SDL_Event.calloc(stack)
                                    .type(SDL_EVENT_QUIT)
                                    .quit(it -> it
                                        .timestamp(SDL_GetTicksNS()))
                                );
                            }
                        }
                        case SDL_EVENT_WINDOW_RESIZED -> app.resize();
                    }
                }
                app.update();
            }
        }
    }

    @Override
    public void close() {
        SDL_DestroyWindow(handle);
        SDL_Vulkan_UnloadLibrary();
        SDL_QuitSubSystem(SDL_INIT_VIDEO);
        SDL_Quit();
    }
}