/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glBindBufferARBPROC) (jint, jint);
typedef void (*glDeleteBuffersARBPROC) (jint, uintptr_t);
typedef void (*glGenBuffersARBPROC) (jint, uintptr_t);
typedef jboolean (*glIsBufferARBPROC) (jint);
typedef void (*glBufferDataARBPROC) (jint, uintptr_t, uintptr_t, jint);
typedef void (*glBufferSubDataARBPROC) (jint, uintptr_t, uintptr_t, uintptr_t);
typedef void (*glGetBufferSubDataARBPROC) (jint, uintptr_t, uintptr_t, uintptr_t);
typedef uintptr_t (*glMapBufferARBPROC) (jint, jint);
typedef jboolean (*glUnmapBufferARBPROC) (jint);
typedef void (*glGetBufferParameterivARBPROC) (jint, jint, uintptr_t);
typedef void (*glGetBufferPointervARBPROC) (jint, jint, uintptr_t);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_glBindBufferARB(JNIEnv *__env, jclass clazz, jint target, jint buffer) {
    glBindBufferARBPROC glBindBufferARB = (glBindBufferARBPROC)tlsGetFunction(1439);
    UNUSED_PARAM(clazz)
    glBindBufferARB(target, buffer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_nglDeleteBuffersARB(JNIEnv *__env, jclass clazz, jint n, jlong buffersAddress) {
    glDeleteBuffersARBPROC glDeleteBuffersARB = (glDeleteBuffersARBPROC)tlsGetFunction(1440);
    uintptr_t buffers = (uintptr_t)buffersAddress;
    UNUSED_PARAM(clazz)
    glDeleteBuffersARB(n, buffers);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_nglGenBuffersARB(JNIEnv *__env, jclass clazz, jint n, jlong buffersAddress) {
    glGenBuffersARBPROC glGenBuffersARB = (glGenBuffersARBPROC)tlsGetFunction(1441);
    uintptr_t buffers = (uintptr_t)buffersAddress;
    UNUSED_PARAM(clazz)
    glGenBuffersARB(n, buffers);
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_glIsBufferARB(JNIEnv *__env, jclass clazz, jint buffer) {
    glIsBufferARBPROC glIsBufferARB = (glIsBufferARBPROC)tlsGetFunction(1442);
    UNUSED_PARAM(clazz)
    return glIsBufferARB(buffer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_nglBufferDataARB(JNIEnv *__env, jclass clazz, jint target, jlong size, jlong dataAddress, jint usage) {
    glBufferDataARBPROC glBufferDataARB = (glBufferDataARBPROC)tlsGetFunction(1443);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glBufferDataARB(target, (uintptr_t)size, data, usage);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_nglBufferSubDataARB(JNIEnv *__env, jclass clazz, jint target, jlong offset, jlong size, jlong dataAddress) {
    glBufferSubDataARBPROC glBufferSubDataARB = (glBufferSubDataARBPROC)tlsGetFunction(1444);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glBufferSubDataARB(target, (uintptr_t)offset, (uintptr_t)size, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_nglGetBufferSubDataARB(JNIEnv *__env, jclass clazz, jint target, jlong offset, jlong size, jlong dataAddress) {
    glGetBufferSubDataARBPROC glGetBufferSubDataARB = (glGetBufferSubDataARBPROC)tlsGetFunction(1445);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetBufferSubDataARB(target, (uintptr_t)offset, (uintptr_t)size, data);
}

JNIEXPORT jlong JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_nglMapBufferARB(JNIEnv *__env, jclass clazz, jint target, jint access) {
    glMapBufferARBPROC glMapBufferARB = (glMapBufferARBPROC)tlsGetFunction(1446);
    UNUSED_PARAM(clazz)
    return (jlong)glMapBufferARB(target, access);
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_glUnmapBufferARB(JNIEnv *__env, jclass clazz, jint target) {
    glUnmapBufferARBPROC glUnmapBufferARB = (glUnmapBufferARBPROC)tlsGetFunction(1447);
    UNUSED_PARAM(clazz)
    return glUnmapBufferARB(target);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_nglGetBufferParameterivARB(JNIEnv *__env, jclass clazz, jint target, jint pname, jlong paramsAddress) {
    glGetBufferParameterivARBPROC glGetBufferParameterivARB = (glGetBufferParameterivARBPROC)tlsGetFunction(1448);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glGetBufferParameterivARB(target, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBVertexBufferObject_nglGetBufferPointervARB(JNIEnv *__env, jclass clazz, jint target, jint pname, jlong paramsAddress) {
    glGetBufferPointervARBPROC glGetBufferPointervARB = (glGetBufferPointervARBPROC)tlsGetFunction(1449);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glGetBufferPointervARB(target, pname, params);
}

EXTERN_C_EXIT
