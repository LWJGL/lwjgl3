/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
module org.lwjgl.mimalloc {
    requires transitive org.lwjgl;

    requires static org.jspecify;

    exports org.lwjgl.system.mimalloc;
}