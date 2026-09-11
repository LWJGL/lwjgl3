/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glGenFencesAPPLEPROC) (jint, uintptr_t);
typedef void (*glDeleteFencesAPPLEPROC) (jint, uintptr_t);
typedef void (*glSetFenceAPPLEPROC) (jint);
typedef jboolean (*glIsFenceAPPLEPROC) (jint);
typedef jboolean (*glTestFenceAPPLEPROC) (jint);
typedef void (*glFinishFenceAPPLEPROC) (jint);
typedef jboolean (*glTestObjectAPPLEPROC) (jint, jint);
typedef void (*glFinishObjectAPPLEPROC) (jint, jint);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_APPLEFence_nglGenFencesAPPLE(JNIEnv *__env, jclass clazz, jint n, jlong fencesAddress) {
    glGenFencesAPPLEPROC glGenFencesAPPLE = (glGenFencesAPPLEPROC)tlsGetFunction(1120);
    uintptr_t fences = (uintptr_t)fencesAddress;
    UNUSED_PARAM(clazz)
    glGenFencesAPPLE(n, fences);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_APPLEFence_nglDeleteFencesAPPLE(JNIEnv *__env, jclass clazz, jint n, jlong fencesAddress) {
    glDeleteFencesAPPLEPROC glDeleteFencesAPPLE = (glDeleteFencesAPPLEPROC)tlsGetFunction(1121);
    uintptr_t fences = (uintptr_t)fencesAddress;
    UNUSED_PARAM(clazz)
    glDeleteFencesAPPLE(n, fences);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_APPLEFence_glSetFenceAPPLE(JNIEnv *__env, jclass clazz, jint fence) {
    glSetFenceAPPLEPROC glSetFenceAPPLE = (glSetFenceAPPLEPROC)tlsGetFunction(1122);
    UNUSED_PARAM(clazz)
    glSetFenceAPPLE(fence);
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_APPLEFence_glIsFenceAPPLE(JNIEnv *__env, jclass clazz, jint fence) {
    glIsFenceAPPLEPROC glIsFenceAPPLE = (glIsFenceAPPLEPROC)tlsGetFunction(1123);
    UNUSED_PARAM(clazz)
    return glIsFenceAPPLE(fence);
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_APPLEFence_glTestFenceAPPLE(JNIEnv *__env, jclass clazz, jint fence) {
    glTestFenceAPPLEPROC glTestFenceAPPLE = (glTestFenceAPPLEPROC)tlsGetFunction(1124);
    UNUSED_PARAM(clazz)
    return glTestFenceAPPLE(fence);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_APPLEFence_glFinishFenceAPPLE(JNIEnv *__env, jclass clazz, jint fence) {
    glFinishFenceAPPLEPROC glFinishFenceAPPLE = (glFinishFenceAPPLEPROC)tlsGetFunction(1125);
    UNUSED_PARAM(clazz)
    glFinishFenceAPPLE(fence);
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_APPLEFence_glTestObjectAPPLE(JNIEnv *__env, jclass clazz, jint object, jint name) {
    glTestObjectAPPLEPROC glTestObjectAPPLE = (glTestObjectAPPLEPROC)tlsGetFunction(1126);
    UNUSED_PARAM(clazz)
    return glTestObjectAPPLE(object, name);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_APPLEFence_glFinishObjectAPPLE(JNIEnv *__env, jclass clazz, jint object, jint name) {
    glFinishObjectAPPLEPROC glFinishObjectAPPLE = (glFinishObjectAPPLEPROC)tlsGetFunction(1127);
    UNUSED_PARAM(clazz)
    glFinishObjectAPPLE(object, name);
}

EXTERN_C_EXIT
