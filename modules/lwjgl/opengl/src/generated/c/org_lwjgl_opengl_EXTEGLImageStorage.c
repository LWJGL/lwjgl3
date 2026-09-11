/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glEGLImageTargetTexStorageEXTPROC) (jint, uintptr_t, uintptr_t);
typedef void (*glEGLImageTargetTextureStorageEXTPROC) (jint, uintptr_t, uintptr_t);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_EXTEGLImageStorage_nglEGLImageTargetTexStorageEXT(JNIEnv *__env, jclass clazz, jint target, jlong imageAddress, jlong attrib_listAddress) {
    glEGLImageTargetTexStorageEXTPROC glEGLImageTargetTexStorageEXT = (glEGLImageTargetTexStorageEXTPROC)tlsGetFunction(1766);
    uintptr_t image = (uintptr_t)imageAddress;
    uintptr_t attrib_list = (uintptr_t)attrib_listAddress;
    UNUSED_PARAM(clazz)
    glEGLImageTargetTexStorageEXT(target, image, attrib_list);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_EXTEGLImageStorage_nglEGLImageTargetTextureStorageEXT(JNIEnv *__env, jclass clazz, jint texture, jlong imageAddress, jlong attrib_listAddress) {
    glEGLImageTargetTextureStorageEXTPROC glEGLImageTargetTextureStorageEXT = (glEGLImageTargetTextureStorageEXTPROC)tlsGetFunction(1767);
    uintptr_t image = (uintptr_t)imageAddress;
    uintptr_t attrib_list = (uintptr_t)attrib_listAddress;
    UNUSED_PARAM(clazz)
    glEGLImageTargetTextureStorageEXT(texture, image, attrib_list);
}

EXTERN_C_EXIT
