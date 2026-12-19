/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
module org.lwjgl.vulkan {
    requires transitive org.lwjgl;

    requires static org.jspecify;

    exports org.lwjgl.vulkan;
    exports org.lwjgl.vulkan.video;
}