/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
module org.lwjgl.vma {
    requires transitive org.lwjgl;
    requires transitive org.lwjgl.vulkan;

    requires static org.jspecify;

    exports org.lwjgl.util.vma;
}