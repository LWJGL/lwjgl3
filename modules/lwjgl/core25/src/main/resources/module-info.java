/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
module org.lwjgl {
    requires static jdk.unsupported;

    exports org.lwjgl;
    exports org.lwjgl.system;
    exports org.lwjgl.system.ffm;
    exports org.lwjgl.system.ffm.mapping;
    exports org.lwjgl.system.freebsd;
    exports org.lwjgl.system.jni;
    exports org.lwjgl.system.libc;
    exports org.lwjgl.system.libffi;
    exports org.lwjgl.system.linux;
    exports org.lwjgl.system.linux.liburing;
    exports org.lwjgl.system.macosx;
    exports org.lwjgl.system.windows;
}