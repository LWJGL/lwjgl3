/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.remotery;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class RemoteryGL {

    public static final Binding $ = ffmGenerate(Binding.class, Remotery.LIBRARY_CONFIG);

    @FFMPrefix("rmt_")
    public interface Binding {
        @FFMName("_rmt_BindOpenGL")
        void BindOpenGL();
        @FFMName("_rmt_UnbindOpenGL")
        void UnbindOpenGL();
        @FFMName("_rmt_BeginOpenGLSample")
        void BeginOpenGLSample(@FFMPointer long name, @FFMNullable @FFMPointer long hash_cache);
        @FFMName("_rmt_EndOpenGLSample")
        void EndOpenGLSample();
    }

    protected RemoteryGL() {
        throw new UnsupportedOperationException();
    }

    // --- [ rmt_BindOpenGL ] ---

    /** {@code void rmt_BindOpenGL(void)} */
    public static void rmt_BindOpenGL() {
        $.BindOpenGL();
    }

    // --- [ rmt_UnbindOpenGL ] ---

    /** {@code void rmt_UnbindOpenGL(void)} */
    public static void rmt_UnbindOpenGL() {
        $.UnbindOpenGL();
    }

    // --- [ rmt_BeginOpenGLSample ] ---

    /** {@code void rmt_BeginOpenGLSample(rmtPStr name, rmtU32 * hash_cache)} */
    public static void rmt_BeginOpenGLSample(@NativeType("rmtPStr") ByteBuffer name, @Nullable @NativeType("rmtU32 *") IntBuffer hash_cache) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(hash_cache, 1);
        }
        $.BeginOpenGLSample(memAddress(name), memAddressSafe(hash_cache));
    }

    /** {@code void rmt_BeginOpenGLSample(rmtPStr name, rmtU32 * hash_cache)} */
    public static void rmt_BeginOpenGLSample(@NativeType("rmtPStr") CharSequence name, @Nullable @NativeType("rmtU32 *") IntBuffer hash_cache) {
        if (CHECKS) {
            checkSafe(hash_cache, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.BeginOpenGLSample(nameEncoded, memAddressSafe(hash_cache));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ rmt_EndOpenGLSample ] ---

    /** {@code void rmt_EndOpenGLSample(void)} */
    public static void rmt_EndOpenGLSample() {
        $.EndOpenGLSample();
    }

}