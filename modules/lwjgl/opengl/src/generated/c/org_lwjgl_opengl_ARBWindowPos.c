/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glWindowPos2iARBPROC) (jint, jint);
typedef void (*glWindowPos2sARBPROC) (jshort, jshort);
typedef void (*glWindowPos2fARBPROC) (jfloat, jfloat);
typedef void (*glWindowPos2dARBPROC) (jdouble, jdouble);
typedef void (*glWindowPos2ivARBPROC) (uintptr_t);
typedef void (*glWindowPos2svARBPROC) (uintptr_t);
typedef void (*glWindowPos2fvARBPROC) (uintptr_t);
typedef void (*glWindowPos2dvARBPROC) (uintptr_t);
typedef void (*glWindowPos3iARBPROC) (jint, jint, jint);
typedef void (*glWindowPos3sARBPROC) (jshort, jshort, jshort);
typedef void (*glWindowPos3fARBPROC) (jfloat, jfloat, jfloat);
typedef void (*glWindowPos3dARBPROC) (jdouble, jdouble, jdouble);
typedef void (*glWindowPos3ivARBPROC) (uintptr_t);
typedef void (*glWindowPos3svARBPROC) (uintptr_t);
typedef void (*glWindowPos3fvARBPROC) (uintptr_t);
typedef void (*glWindowPos3dvARBPROC) (uintptr_t);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_glWindowPos2iARB(JNIEnv *__env, jclass clazz, jint x, jint y) {
    glWindowPos2iARBPROC glWindowPos2iARB = (glWindowPos2iARBPROC)tlsGetFunction(1515);
    UNUSED_PARAM(clazz)
    glWindowPos2iARB(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_glWindowPos2sARB(JNIEnv *__env, jclass clazz, jshort x, jshort y) {
    glWindowPos2sARBPROC glWindowPos2sARB = (glWindowPos2sARBPROC)tlsGetFunction(1516);
    UNUSED_PARAM(clazz)
    glWindowPos2sARB(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_glWindowPos2fARB(JNIEnv *__env, jclass clazz, jfloat x, jfloat y) {
    glWindowPos2fARBPROC glWindowPos2fARB = (glWindowPos2fARBPROC)tlsGetFunction(1517);
    UNUSED_PARAM(clazz)
    glWindowPos2fARB(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_glWindowPos2dARB(JNIEnv *__env, jclass clazz, jdouble x, jdouble y) {
    glWindowPos2dARBPROC glWindowPos2dARB = (glWindowPos2dARBPROC)tlsGetFunction(1518);
    UNUSED_PARAM(clazz)
    glWindowPos2dARB(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_nglWindowPos2ivARB(JNIEnv *__env, jclass clazz, jlong pAddress) {
    glWindowPos2ivARBPROC glWindowPos2ivARB = (glWindowPos2ivARBPROC)tlsGetFunction(1519);
    uintptr_t p = (uintptr_t)pAddress;
    UNUSED_PARAM(clazz)
    glWindowPos2ivARB(p);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_nglWindowPos2svARB(JNIEnv *__env, jclass clazz, jlong pAddress) {
    glWindowPos2svARBPROC glWindowPos2svARB = (glWindowPos2svARBPROC)tlsGetFunction(1520);
    uintptr_t p = (uintptr_t)pAddress;
    UNUSED_PARAM(clazz)
    glWindowPos2svARB(p);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_nglWindowPos2fvARB(JNIEnv *__env, jclass clazz, jlong pAddress) {
    glWindowPos2fvARBPROC glWindowPos2fvARB = (glWindowPos2fvARBPROC)tlsGetFunction(1521);
    uintptr_t p = (uintptr_t)pAddress;
    UNUSED_PARAM(clazz)
    glWindowPos2fvARB(p);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_nglWindowPos2dvARB(JNIEnv *__env, jclass clazz, jlong pAddress) {
    glWindowPos2dvARBPROC glWindowPos2dvARB = (glWindowPos2dvARBPROC)tlsGetFunction(1522);
    uintptr_t p = (uintptr_t)pAddress;
    UNUSED_PARAM(clazz)
    glWindowPos2dvARB(p);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_glWindowPos3iARB(JNIEnv *__env, jclass clazz, jint x, jint y, jint z) {
    glWindowPos3iARBPROC glWindowPos3iARB = (glWindowPos3iARBPROC)tlsGetFunction(1523);
    UNUSED_PARAM(clazz)
    glWindowPos3iARB(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_glWindowPos3sARB(JNIEnv *__env, jclass clazz, jshort x, jshort y, jshort z) {
    glWindowPos3sARBPROC glWindowPos3sARB = (glWindowPos3sARBPROC)tlsGetFunction(1524);
    UNUSED_PARAM(clazz)
    glWindowPos3sARB(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_glWindowPos3fARB(JNIEnv *__env, jclass clazz, jfloat x, jfloat y, jfloat z) {
    glWindowPos3fARBPROC glWindowPos3fARB = (glWindowPos3fARBPROC)tlsGetFunction(1525);
    UNUSED_PARAM(clazz)
    glWindowPos3fARB(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_glWindowPos3dARB(JNIEnv *__env, jclass clazz, jdouble x, jdouble y, jdouble z) {
    glWindowPos3dARBPROC glWindowPos3dARB = (glWindowPos3dARBPROC)tlsGetFunction(1526);
    UNUSED_PARAM(clazz)
    glWindowPos3dARB(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_nglWindowPos3ivARB(JNIEnv *__env, jclass clazz, jlong pAddress) {
    glWindowPos3ivARBPROC glWindowPos3ivARB = (glWindowPos3ivARBPROC)tlsGetFunction(1527);
    uintptr_t p = (uintptr_t)pAddress;
    UNUSED_PARAM(clazz)
    glWindowPos3ivARB(p);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_nglWindowPos3svARB(JNIEnv *__env, jclass clazz, jlong pAddress) {
    glWindowPos3svARBPROC glWindowPos3svARB = (glWindowPos3svARBPROC)tlsGetFunction(1528);
    uintptr_t p = (uintptr_t)pAddress;
    UNUSED_PARAM(clazz)
    glWindowPos3svARB(p);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_nglWindowPos3fvARB(JNIEnv *__env, jclass clazz, jlong pAddress) {
    glWindowPos3fvARBPROC glWindowPos3fvARB = (glWindowPos3fvARBPROC)tlsGetFunction(1529);
    uintptr_t p = (uintptr_t)pAddress;
    UNUSED_PARAM(clazz)
    glWindowPos3fvARB(p);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBWindowPos_nglWindowPos3dvARB(JNIEnv *__env, jclass clazz, jlong pAddress) {
    glWindowPos3dvARBPROC glWindowPos3dvARB = (glWindowPos3dvARBPROC)tlsGetFunction(1530);
    uintptr_t p = (uintptr_t)pAddress;
    UNUSED_PARAM(clazz)
    glWindowPos3dvARB(p);
}

EXTERN_C_EXIT
