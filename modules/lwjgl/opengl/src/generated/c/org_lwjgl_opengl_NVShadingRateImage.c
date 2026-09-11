/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glBindShadingRateImageNVPROC) (jint);
typedef void (*glShadingRateImagePaletteNVPROC) (jint, jint, jint, uintptr_t);
typedef void (*glGetShadingRateImagePaletteNVPROC) (jint, jint, uintptr_t);
typedef void (*glShadingRateImageBarrierNVPROC) (jboolean);
typedef void (*glShadingRateSampleOrderNVPROC) (jint);
typedef void (*glShadingRateSampleOrderCustomNVPROC) (jint, jint, uintptr_t);
typedef void (*glGetShadingRateSampleLocationivNVPROC) (jint, jint, jint, uintptr_t);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVShadingRateImage_glBindShadingRateImageNV(JNIEnv *__env, jclass clazz, jint texture) {
    glBindShadingRateImageNVPROC glBindShadingRateImageNV = (glBindShadingRateImageNVPROC)tlsGetFunction(2187);
    UNUSED_PARAM(clazz)
    glBindShadingRateImageNV(texture);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVShadingRateImage_nglShadingRateImagePaletteNV(JNIEnv *__env, jclass clazz, jint viewport, jint first, jint count, jlong ratesAddress) {
    glShadingRateImagePaletteNVPROC glShadingRateImagePaletteNV = (glShadingRateImagePaletteNVPROC)tlsGetFunction(2188);
    uintptr_t rates = (uintptr_t)ratesAddress;
    UNUSED_PARAM(clazz)
    glShadingRateImagePaletteNV(viewport, first, count, rates);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVShadingRateImage_nglGetShadingRateImagePaletteNV(JNIEnv *__env, jclass clazz, jint viewport, jint entry, jlong rateAddress) {
    glGetShadingRateImagePaletteNVPROC glGetShadingRateImagePaletteNV = (glGetShadingRateImagePaletteNVPROC)tlsGetFunction(2189);
    uintptr_t rate = (uintptr_t)rateAddress;
    UNUSED_PARAM(clazz)
    glGetShadingRateImagePaletteNV(viewport, entry, rate);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVShadingRateImage_glShadingRateImageBarrierNV(JNIEnv *__env, jclass clazz, jboolean synchronize) {
    glShadingRateImageBarrierNVPROC glShadingRateImageBarrierNV = (glShadingRateImageBarrierNVPROC)tlsGetFunction(2190);
    UNUSED_PARAM(clazz)
    glShadingRateImageBarrierNV(synchronize);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVShadingRateImage_glShadingRateSampleOrderNV(JNIEnv *__env, jclass clazz, jint order) {
    glShadingRateSampleOrderNVPROC glShadingRateSampleOrderNV = (glShadingRateSampleOrderNVPROC)tlsGetFunction(2191);
    UNUSED_PARAM(clazz)
    glShadingRateSampleOrderNV(order);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVShadingRateImage_nglShadingRateSampleOrderCustomNV(JNIEnv *__env, jclass clazz, jint rate, jint samples, jlong locationsAddress) {
    glShadingRateSampleOrderCustomNVPROC glShadingRateSampleOrderCustomNV = (glShadingRateSampleOrderCustomNVPROC)tlsGetFunction(2192);
    uintptr_t locations = (uintptr_t)locationsAddress;
    UNUSED_PARAM(clazz)
    glShadingRateSampleOrderCustomNV(rate, samples, locations);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVShadingRateImage_nglGetShadingRateSampleLocationivNV(JNIEnv *__env, jclass clazz, jint rate, jint samples, jint index, jlong locationAddress) {
    glGetShadingRateSampleLocationivNVPROC glGetShadingRateSampleLocationivNV = (glGetShadingRateSampleLocationivNVPROC)tlsGetFunction(2193);
    uintptr_t location = (uintptr_t)locationAddress;
    UNUSED_PARAM(clazz)
    glGetShadingRateSampleLocationivNV(rate, samples, index, location);
}

EXTERN_C_EXIT
