/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.glfw;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.system.macosx.*;

import java.lang.foreign.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.system.macosx.ObjCRuntime.*;

/**
 * Checks the first-thread requirement of the default GLFW library on macOS.
 *
 * <p>The {@code glfw_async} build supports a separate GLFW event thread when another toolkit runs the Cocoa event loop. See the package documentation
 * for initialization and threading requirements.</p>
 */
final class EventLoop {

    private static final class ObjC {
        public static final Binding BINDING = ffmGenerate(Binding.class, apiGetFFMConfig(ObjCRuntime.getLibrary(), GLFW.LazyInit.BINDER_CONFIG));

        @FFMFunctionAddress
        public interface Binding {

            @FFMPointer long currentThread(MemorySegment functionAddress, @FFMNullable @FFMPointer long receiver, @FFMNullable @FFMPointer long selector);

            boolean isMainThread(MemorySegment functionAddress, @FFMNullable @FFMPointer long receiver, @FFMNullable @FFMPointer long selector);
        }
    }

    private EventLoop() {
    }

    static void check() {
        if (Platform.get() == Platform.MACOSX && !isMainThread()) {
            throw new IllegalStateException(
                isJavaStartedOnFirstThread()
                    ? "GLFW may only be used on the main thread. This check may be disabled with Configuration.GLFW_CHECK_THREAD0."
                    : """
                      GLFW may only be used on the main thread and that thread must be the first thread in the process. Please run \
                      the JVM with -XstartOnFirstThread. This check may be disabled with Configuration.GLFW_CHECK_THREAD0."""
            );
        }
    }

    private static boolean isMainThread() {
        if (!Configuration.GLFW_CHECK_THREAD0.get(true) || Configuration.GLFW_LIBRARY_NAME.get("").contains("glfw_async")) {
            return true;
        }

        var objc_msgSend = ObjCRuntime.getLibrary().getFunctionAddress("objc_msgSend");

        var NSThread      = objc_getClass("NSThread");
        var currentThread = ObjC.BINDING.currentThread(MemorySegment.ofAddress(objc_msgSend), NSThread, sel_getUid("currentThread"));

        return ObjC.BINDING.isMainThread(MemorySegment.ofAddress(objc_msgSend), currentThread, sel_getUid("isMainThread"));
    }

    private static boolean isJavaStartedOnFirstThread() {
        return "1".equals(System.getenv().get("JAVA_STARTED_ON_FIRST_THREAD_" + ProcessHandle.current().pid()));
    }

}