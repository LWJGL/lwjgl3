/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef jint (*glCreateProgressFenceNVXPROC) (void);
typedef void (*glSignalSemaphoreui64NVXPROC) (jint, jint, uintptr_t, uintptr_t);
typedef void (*glWaitSemaphoreui64NVXPROC) (jint, jint, uintptr_t, uintptr_t);
typedef void (*glClientWaitSemaphoreui64NVXPROC) (jint, uintptr_t, uintptr_t);

EXTERN_C_ENTER

JNIEXPORT jint JNICALL Java_org_lwjgl_opengl_NVXProgressFence_glCreateProgressFenceNVX(JNIEnv *__env, jclass clazz) {
    glCreateProgressFenceNVXPROC glCreateProgressFenceNVX = (glCreateProgressFenceNVXPROC)tlsGetFunction(2265);
    UNUSED_PARAM(clazz)
    return glCreateProgressFenceNVX();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVXProgressFence_nglSignalSemaphoreui64NVX(JNIEnv *__env, jclass clazz, jint signalGpu, jint fenceObjectCount, jlong semaphoreArrayAddress, jlong fenceValueArrayAddress) {
    glSignalSemaphoreui64NVXPROC glSignalSemaphoreui64NVX = (glSignalSemaphoreui64NVXPROC)tlsGetFunction(2266);
    uintptr_t semaphoreArray = (uintptr_t)semaphoreArrayAddress;
    uintptr_t fenceValueArray = (uintptr_t)fenceValueArrayAddress;
    UNUSED_PARAM(clazz)
    glSignalSemaphoreui64NVX(signalGpu, fenceObjectCount, semaphoreArray, fenceValueArray);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVXProgressFence_nglWaitSemaphoreui64NVX(JNIEnv *__env, jclass clazz, jint waitGpu, jint fenceObjectCount, jlong semaphoreArrayAddress, jlong fenceValueArrayAddress) {
    glWaitSemaphoreui64NVXPROC glWaitSemaphoreui64NVX = (glWaitSemaphoreui64NVXPROC)tlsGetFunction(2267);
    uintptr_t semaphoreArray = (uintptr_t)semaphoreArrayAddress;
    uintptr_t fenceValueArray = (uintptr_t)fenceValueArrayAddress;
    UNUSED_PARAM(clazz)
    glWaitSemaphoreui64NVX(waitGpu, fenceObjectCount, semaphoreArray, fenceValueArray);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVXProgressFence_nglClientWaitSemaphoreui64NVX(JNIEnv *__env, jclass clazz, jint fenceObjectCount, jlong semaphoreArrayAddress, jlong fenceValueArrayAddress) {
    glClientWaitSemaphoreui64NVXPROC glClientWaitSemaphoreui64NVX = (glClientWaitSemaphoreui64NVXPROC)tlsGetFunction(2268);
    uintptr_t semaphoreArray = (uintptr_t)semaphoreArrayAddress;
    uintptr_t fenceValueArray = (uintptr_t)fenceValueArrayAddress;
    UNUSED_PARAM(clazz)
    glClientWaitSemaphoreui64NVX(fenceObjectCount, semaphoreArray, fenceValueArray);
}

EXTERN_C_EXIT
