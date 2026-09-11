/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengles.h"

typedef void (*glShadingRateQCOMPROC) (jint);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengles_QCOMShadingRate_glShadingRateQCOM(JNIEnv *__env, jclass clazz, jint rate) {
    glShadingRateQCOMPROC glShadingRateQCOM = (glShadingRateQCOMPROC)tlsGetFunction(874);
    UNUSED_PARAM(clazz)
    glShadingRateQCOM(rate);
}

EXTERN_C_EXIT
