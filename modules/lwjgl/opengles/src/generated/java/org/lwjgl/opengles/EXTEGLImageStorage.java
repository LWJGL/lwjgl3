/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengles;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

public class EXTEGLImageStorage {

    static { GLES.initialize(); }

    protected EXTEGLImageStorage() {
        throw new UnsupportedOperationException();
    }

    // --- [ glEGLImageTargetTexStorageEXT ] ---

    /** {@code void glEGLImageTargetTexStorageEXT(GLenum target, GLeglImageOES image, int const * attrib_list)} */
    public static native void nglEGLImageTargetTexStorageEXT(int target, long image, long attrib_list);

    /** {@code void glEGLImageTargetTexStorageEXT(GLenum target, GLeglImageOES image, int const * attrib_list)} */
    public static void glEGLImageTargetTexStorageEXT(@NativeType("GLenum") int target, @NativeType("GLeglImageOES") long image, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
        if (CHECKS) {
            check(image);
            checkNTSafe(attrib_list);
        }
        nglEGLImageTargetTexStorageEXT(target, image, memAddressSafe(attrib_list));
    }

    // --- [ glEGLImageTargetTextureStorageEXT ] ---

    /** {@code void glEGLImageTargetTextureStorageEXT(GLuint texture, GLeglImageOES image, int const * attrib_list)} */
    public static native void nglEGLImageTargetTextureStorageEXT(int texture, long image, long attrib_list);

    /** {@code void glEGLImageTargetTextureStorageEXT(GLuint texture, GLeglImageOES image, int const * attrib_list)} */
    public static void glEGLImageTargetTextureStorageEXT(@NativeType("GLuint") int texture, @NativeType("GLeglImageOES") long image, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
        if (CHECKS) {
            check(image);
            checkNTSafe(attrib_list);
        }
        nglEGLImageTargetTextureStorageEXT(texture, image, memAddressSafe(attrib_list));
    }

}