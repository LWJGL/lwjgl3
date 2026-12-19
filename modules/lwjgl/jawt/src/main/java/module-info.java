/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
module org.lwjgl.jawt {
    requires transitive org.lwjgl;
    requires transitive java.desktop;

    requires static org.jspecify;

    exports org.lwjgl.system.jawt;
}