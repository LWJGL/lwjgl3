/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glGenQueryResourceTagNVPROC) (jint, uintptr_t);
typedef void (*glDeleteQueryResourceTagNVPROC) (jint, uintptr_t);
typedef void (*glQueryResourceTagNVPROC) (jint, uintptr_t);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVQueryResourceTag_nglGenQueryResourceTagNV(JNIEnv *__env, jclass clazz, jint n, jlong tagIdsAddress) {
    glGenQueryResourceTagNVPROC glGenQueryResourceTagNV = (glGenQueryResourceTagNVPROC)tlsGetFunction(2166);
    uintptr_t tagIds = (uintptr_t)tagIdsAddress;
    UNUSED_PARAM(clazz)
    glGenQueryResourceTagNV(n, tagIds);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVQueryResourceTag_nglDeleteQueryResourceTagNV(JNIEnv *__env, jclass clazz, jint n, jlong tagIdsAddress) {
    glDeleteQueryResourceTagNVPROC glDeleteQueryResourceTagNV = (glDeleteQueryResourceTagNVPROC)tlsGetFunction(2167);
    uintptr_t tagIds = (uintptr_t)tagIdsAddress;
    UNUSED_PARAM(clazz)
    glDeleteQueryResourceTagNV(n, tagIds);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_NVQueryResourceTag_nglQueryResourceTagNV(JNIEnv *__env, jclass clazz, jint tagId, jlong tagStringAddress) {
    glQueryResourceTagNVPROC glQueryResourceTagNV = (glQueryResourceTagNVPROC)tlsGetFunction(2168);
    uintptr_t tagString = (uintptr_t)tagStringAddress;
    UNUSED_PARAM(clazz)
    glQueryResourceTagNV(tagId, tagString);
}

EXTERN_C_EXIT
