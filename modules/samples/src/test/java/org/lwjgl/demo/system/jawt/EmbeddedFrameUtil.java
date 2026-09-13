/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.system.jawt;

import org.lwjgl.system.*;
import org.lwjgl.system.jawt.*;

import java.awt.*;
import java.util.regex.*;

import static org.lwjgl.glfw.GLFWNativeCocoa.*;
import static org.lwjgl.glfw.GLFWNativeWin32.*;
import static org.lwjgl.glfw.GLFWNativeX11.*;
import static org.lwjgl.system.jawt.JAWTFunctions.*;

final class EmbeddedFrameUtil {

    private static final int JAVA_VERSION;

    private static final JAWT awt;

    static {
        var p = Pattern.compile("^(?:1[.])?([1-9][0-9]*)[.-]");
        var m = p.matcher(System.getProperty("java.version"));

        if (!m.find()) {
            throw new IllegalStateException("Failed to parse java.version");
        }

        JAVA_VERSION = Integer.parseInt(m.group(1));

        awt = JAWT.calloc();
        awt.version(JAVA_VERSION < 9 ? JAWT_VERSION_1_7 : JAWT_VERSION_9);
        if (!JAWT_GetAWT(awt)) {
            throw new RuntimeException("GetAWT failed");
        }
    }

    private EmbeddedFrameUtil() {
    }

    private static String getEmbeddedFrameImpl() {
        return switch (Platform.get()) {
            case FREEBSD, LINUX -> "sun.awt.X11.XEmbeddedFrame";
            case MACOSX -> "sun.lwawt.macosx.CViewEmbeddedFrame";
            case WINDOWS -> "sun.awt.windows.WEmbeddedFrame";
        };
    }

    private static long getEmbeddedFrameHandle(long window) {
        return switch (Platform.get()) {
            case FREEBSD, LINUX -> glfwGetX11Window(window);
            case MACOSX -> glfwGetCocoaView(window);
            case WINDOWS -> glfwGetWin32Window(window);
        };
    }

    static Frame embeddedFrameCreate(long window) {
        if (JAVA_VERSION < 9) {
            try {
                @SuppressWarnings("unchecked")
                var EmdeddedFrame = (Class<? extends Frame>)Class.forName(getEmbeddedFrameImpl());
                var c = EmdeddedFrame.getConstructor(long.class);

                return c.newInstance(getEmbeddedFrameHandle(window));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            return nJAWT_CreateEmbeddedFrame(getEmbeddedFrameHandle(window), awt.CreateEmbeddedFrame());
        }
    }

    static void embeddedFrameSynthesizeWindowActivation(Frame embeddedFrame, boolean doActivate) {
        if (JAVA_VERSION < 9) {
            try {
                embeddedFrame
                    .getClass()
                    .getMethod("synthesizeWindowActivation", boolean.class)
                    .invoke(embeddedFrame, doActivate);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            JAWT_SynthesizeWindowActivation(embeddedFrame, doActivate, awt.SynthesizeWindowActivation());
        }
    }

    static void embeddedFrameSetBounds(Frame embeddedFrame, int x, int y, int width, int height) {
        if (JAVA_VERSION < 9) {
            try {
                var setLocationPrivate = embeddedFrame
                    .getClass()
                    .getSuperclass()
                    .getDeclaredMethod("setBoundsPrivate", int.class, int.class, int.class, int.class);
                setLocationPrivate.setAccessible(true);
                setLocationPrivate.invoke(embeddedFrame, x, y, width, height);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            JAWT_SetBounds(embeddedFrame, x, y, width, height, awt.SetBounds());
        }
    }

}