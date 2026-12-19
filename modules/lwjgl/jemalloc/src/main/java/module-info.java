/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
module org.lwjgl.jemalloc {
    requires transitive org.lwjgl;

    requires static org.jspecify;

    exports org.lwjgl.system.jemalloc;
}