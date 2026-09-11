/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glFramebufferSamplePositionsfvAMDPROC) (jint, jint, jint, uintptr_t);
typedef void (*glNamedFramebufferSamplePositionsfvAMDPROC) (jint, jint, jint, uintptr_t);
typedef void (*glGetFramebufferParameterfvAMDPROC) (jint, jint, jint, jint, jint, uintptr_t);
typedef void (*glGetNamedFramebufferParameterfvAMDPROC) (jint, jint, jint, jint, jint, uintptr_t);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_AMDFramebufferSamplePositions_nglFramebufferSamplePositionsfvAMD(JNIEnv *__env, jclass clazz, jint target, jint numsamples, jint pixelindex, jlong valuesAddress) {
    glFramebufferSamplePositionsfvAMDPROC glFramebufferSamplePositionsfvAMD = (glFramebufferSamplePositionsfvAMDPROC)tlsGetFunction(1058);
    uintptr_t values = (uintptr_t)valuesAddress;
    UNUSED_PARAM(clazz)
    glFramebufferSamplePositionsfvAMD(target, numsamples, pixelindex, values);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_AMDFramebufferSamplePositions_nglNamedFramebufferSamplePositionsfvAMD(JNIEnv *__env, jclass clazz, jint framebuffer, jint numsamples, jint pixelindex, jlong valuesAddress) {
    glNamedFramebufferSamplePositionsfvAMDPROC glNamedFramebufferSamplePositionsfvAMD = (glNamedFramebufferSamplePositionsfvAMDPROC)tlsGetFunction(1059);
    uintptr_t values = (uintptr_t)valuesAddress;
    UNUSED_PARAM(clazz)
    glNamedFramebufferSamplePositionsfvAMD(framebuffer, numsamples, pixelindex, values);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_AMDFramebufferSamplePositions_nglGetFramebufferParameterfvAMD(JNIEnv *__env, jclass clazz, jint target, jint pname, jint numsamples, jint pixelindex, jint size, jlong valuesAddress) {
    glGetFramebufferParameterfvAMDPROC glGetFramebufferParameterfvAMD = (glGetFramebufferParameterfvAMDPROC)tlsGetFunction(1060);
    uintptr_t values = (uintptr_t)valuesAddress;
    UNUSED_PARAM(clazz)
    glGetFramebufferParameterfvAMD(target, pname, numsamples, pixelindex, size, values);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_AMDFramebufferSamplePositions_nglGetNamedFramebufferParameterfvAMD(JNIEnv *__env, jclass clazz, jint framebuffer, jint pname, jint numsamples, jint pixelindex, jint size, jlong valuesAddress) {
    glGetNamedFramebufferParameterfvAMDPROC glGetNamedFramebufferParameterfvAMD = (glGetNamedFramebufferParameterfvAMDPROC)tlsGetFunction(1061);
    uintptr_t values = (uintptr_t)valuesAddress;
    UNUSED_PARAM(clazz)
    glGetNamedFramebufferParameterfvAMD(framebuffer, pname, numsamples, pixelindex, size, values);
}

EXTERN_C_EXIT
