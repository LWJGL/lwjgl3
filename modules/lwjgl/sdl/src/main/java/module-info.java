/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
module org.lwjgl.sdl {
    requires transitive org.lwjgl;

    requires static org.lwjgl.vulkan;

    requires static org.jspecify;

    exports org.lwjgl.sdl;
}
