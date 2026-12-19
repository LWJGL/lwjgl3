/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
@SuppressWarnings("module")
module org.lwjgl.lz4 {
    requires transitive org.lwjgl;

    requires static org.jspecify;

    exports org.lwjgl.util.lz4;
}