/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glWeightfvARBPROC) (jint, uintptr_t);
typedef void (*glWeightbvARBPROC) (jint, uintptr_t);
typedef void (*glWeightubvARBPROC) (jint, uintptr_t);
typedef void (*glWeightsvARBPROC) (jint, uintptr_t);
typedef void (*glWeightusvARBPROC) (jint, uintptr_t);
typedef void (*glWeightivARBPROC) (jint, uintptr_t);
typedef void (*glWeightuivARBPROC) (jint, uintptr_t);
typedef void (*glWeightdvARBPROC) (jint, uintptr_t);
typedef void (*glWeightPointerARBPROC) (jint, jint, jint, uintptr_t);
typedef void (*glVertexBlendARBPROC) (jint);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_nglWeightfvARB(JNIEnv *__env, jclass clazz, jint size, jlong weightsAddress) {
    glWeightfvARBPROC glWeightfvARB = (glWeightfvARBPROC)tlsGetFunction(1429);
    uintptr_t weights = (uintptr_t)weightsAddress;
    UNUSED_PARAM(clazz)
    glWeightfvARB(size, weights);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_nglWeightbvARB(JNIEnv *__env, jclass clazz, jint size, jlong weightsAddress) {
    glWeightbvARBPROC glWeightbvARB = (glWeightbvARBPROC)tlsGetFunction(1430);
    uintptr_t weights = (uintptr_t)weightsAddress;
    UNUSED_PARAM(clazz)
    glWeightbvARB(size, weights);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_nglWeightubvARB(JNIEnv *__env, jclass clazz, jint size, jlong weightsAddress) {
    glWeightubvARBPROC glWeightubvARB = (glWeightubvARBPROC)tlsGetFunction(1431);
    uintptr_t weights = (uintptr_t)weightsAddress;
    UNUSED_PARAM(clazz)
    glWeightubvARB(size, weights);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_nglWeightsvARB(JNIEnv *__env, jclass clazz, jint size, jlong weightsAddress) {
    glWeightsvARBPROC glWeightsvARB = (glWeightsvARBPROC)tlsGetFunction(1432);
    uintptr_t weights = (uintptr_t)weightsAddress;
    UNUSED_PARAM(clazz)
    glWeightsvARB(size, weights);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_nglWeightusvARB(JNIEnv *__env, jclass clazz, jint size, jlong weightsAddress) {
    glWeightusvARBPROC glWeightusvARB = (glWeightusvARBPROC)tlsGetFunction(1433);
    uintptr_t weights = (uintptr_t)weightsAddress;
    UNUSED_PARAM(clazz)
    glWeightusvARB(size, weights);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_nglWeightivARB(JNIEnv *__env, jclass clazz, jint size, jlong weightsAddress) {
    glWeightivARBPROC glWeightivARB = (glWeightivARBPROC)tlsGetFunction(1434);
    uintptr_t weights = (uintptr_t)weightsAddress;
    UNUSED_PARAM(clazz)
    glWeightivARB(size, weights);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_nglWeightuivARB(JNIEnv *__env, jclass clazz, jint size, jlong weightsAddress) {
    glWeightuivARBPROC glWeightuivARB = (glWeightuivARBPROC)tlsGetFunction(1435);
    uintptr_t weights = (uintptr_t)weightsAddress;
    UNUSED_PARAM(clazz)
    glWeightuivARB(size, weights);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_nglWeightdvARB(JNIEnv *__env, jclass clazz, jint size, jlong weightsAddress) {
    glWeightdvARBPROC glWeightdvARB = (glWeightdvARBPROC)tlsGetFunction(1436);
    uintptr_t weights = (uintptr_t)weightsAddress;
    UNUSED_PARAM(clazz)
    glWeightdvARB(size, weights);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_nglWeightPointerARB(JNIEnv *__env, jclass clazz, jint size, jint type, jint stride, jlong pointerAddress) {
    glWeightPointerARBPROC glWeightPointerARB = (glWeightPointerARBPROC)tlsGetFunction(1437);
    uintptr_t pointer = (uintptr_t)pointerAddress;
    UNUSED_PARAM(clazz)
    glWeightPointerARB(size, type, stride, pointer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBlend_glVertexBlendARB(JNIEnv *__env, jclass clazz, jint count) {
    glVertexBlendARBPROC glVertexBlendARB = (glVertexBlendARBPROC)tlsGetFunction(1438);
    UNUSED_PARAM(clazz)
    glVertexBlendARB(count);
}

EXTERN_C_EXIT
