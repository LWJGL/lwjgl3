/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glDeleteObjectARBPROC) (uintptr_t);
typedef uintptr_t (*glGetHandleARBPROC) (jint);
typedef void (*glDetachObjectARBPROC) (uintptr_t, uintptr_t);
typedef uintptr_t (*glCreateShaderObjectARBPROC) (jint);
typedef void (*glShaderSourceARBPROC) (uintptr_t, jint, uintptr_t, uintptr_t);
typedef void (*glCompileShaderARBPROC) (uintptr_t);
typedef uintptr_t (*glCreateProgramObjectARBPROC) (void);
typedef void (*glAttachObjectARBPROC) (uintptr_t, uintptr_t);
typedef void (*glLinkProgramARBPROC) (uintptr_t);
typedef void (*glUseProgramObjectARBPROC) (uintptr_t);
typedef void (*glValidateProgramARBPROC) (uintptr_t);
typedef void (*glUniform1fARBPROC) (jint, jfloat);
typedef void (*glUniform2fARBPROC) (jint, jfloat, jfloat);
typedef void (*glUniform3fARBPROC) (jint, jfloat, jfloat, jfloat);
typedef void (*glUniform4fARBPROC) (jint, jfloat, jfloat, jfloat, jfloat);
typedef void (*glUniform1iARBPROC) (jint, jint);
typedef void (*glUniform2iARBPROC) (jint, jint, jint);
typedef void (*glUniform3iARBPROC) (jint, jint, jint, jint);
typedef void (*glUniform4iARBPROC) (jint, jint, jint, jint, jint);
typedef void (*glUniform1fvARBPROC) (jint, jint, uintptr_t);
typedef void (*glUniform2fvARBPROC) (jint, jint, uintptr_t);
typedef void (*glUniform3fvARBPROC) (jint, jint, uintptr_t);
typedef void (*glUniform4fvARBPROC) (jint, jint, uintptr_t);
typedef void (*glUniform1ivARBPROC) (jint, jint, uintptr_t);
typedef void (*glUniform2ivARBPROC) (jint, jint, uintptr_t);
typedef void (*glUniform3ivARBPROC) (jint, jint, uintptr_t);
typedef void (*glUniform4ivARBPROC) (jint, jint, uintptr_t);
typedef void (*glUniformMatrix2fvARBPROC) (jint, jint, jboolean, uintptr_t);
typedef void (*glUniformMatrix3fvARBPROC) (jint, jint, jboolean, uintptr_t);
typedef void (*glUniformMatrix4fvARBPROC) (jint, jint, jboolean, uintptr_t);
typedef void (*glGetObjectParameterfvARBPROC) (uintptr_t, jint, uintptr_t);
typedef void (*glGetObjectParameterivARBPROC) (uintptr_t, jint, uintptr_t);
typedef void (*glGetInfoLogARBPROC) (uintptr_t, jint, uintptr_t, uintptr_t);
typedef void (*glGetAttachedObjectsARBPROC) (uintptr_t, jint, uintptr_t, uintptr_t);
typedef jint (*glGetUniformLocationARBPROC) (uintptr_t, uintptr_t);
typedef void (*glGetActiveUniformARBPROC) (uintptr_t, jint, jint, uintptr_t, uintptr_t, uintptr_t, uintptr_t);
typedef void (*glGetUniformfvARBPROC) (uintptr_t, jint, uintptr_t);
typedef void (*glGetUniformivARBPROC) (uintptr_t, jint, uintptr_t);
typedef void (*glGetShaderSourceARBPROC) (uintptr_t, jint, uintptr_t, uintptr_t);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglDeleteObjectARB(JNIEnv *__env, jclass clazz, jlong objAddress) {
    glDeleteObjectARBPROC glDeleteObjectARB = (glDeleteObjectARBPROC)tlsGetFunction(1354);
    uintptr_t obj = (uintptr_t)objAddress;
    UNUSED_PARAM(clazz)
    glDeleteObjectARB(obj);
}

JNIEXPORT jlong JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glGetHandleARB(JNIEnv *__env, jclass clazz, jint pname) {
    glGetHandleARBPROC glGetHandleARB = (glGetHandleARBPROC)tlsGetFunction(1355);
    UNUSED_PARAM(clazz)
    return (jlong)glGetHandleARB(pname);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglDetachObjectARB(JNIEnv *__env, jclass clazz, jlong containerObjAddress, jlong attachedObjAddress) {
    glDetachObjectARBPROC glDetachObjectARB = (glDetachObjectARBPROC)tlsGetFunction(1356);
    uintptr_t containerObj = (uintptr_t)containerObjAddress;
    uintptr_t attachedObj = (uintptr_t)attachedObjAddress;
    UNUSED_PARAM(clazz)
    glDetachObjectARB(containerObj, attachedObj);
}

JNIEXPORT jlong JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glCreateShaderObjectARB(JNIEnv *__env, jclass clazz, jint shaderType) {
    glCreateShaderObjectARBPROC glCreateShaderObjectARB = (glCreateShaderObjectARBPROC)tlsGetFunction(1357);
    UNUSED_PARAM(clazz)
    return (jlong)glCreateShaderObjectARB(shaderType);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglShaderSourceARB(JNIEnv *__env, jclass clazz, jlong shaderObjAddress, jint count, jlong stringAddress, jlong lengthAddress) {
    glShaderSourceARBPROC glShaderSourceARB = (glShaderSourceARBPROC)tlsGetFunction(1358);
    uintptr_t shaderObj = (uintptr_t)shaderObjAddress;
    uintptr_t string = (uintptr_t)stringAddress;
    uintptr_t length = (uintptr_t)lengthAddress;
    UNUSED_PARAM(clazz)
    glShaderSourceARB(shaderObj, count, string, length);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglCompileShaderARB(JNIEnv *__env, jclass clazz, jlong shaderObjAddress) {
    glCompileShaderARBPROC glCompileShaderARB = (glCompileShaderARBPROC)tlsGetFunction(1359);
    uintptr_t shaderObj = (uintptr_t)shaderObjAddress;
    UNUSED_PARAM(clazz)
    glCompileShaderARB(shaderObj);
}

JNIEXPORT jlong JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glCreateProgramObjectARB(JNIEnv *__env, jclass clazz) {
    glCreateProgramObjectARBPROC glCreateProgramObjectARB = (glCreateProgramObjectARBPROC)tlsGetFunction(1360);
    UNUSED_PARAM(clazz)
    return (jlong)glCreateProgramObjectARB();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglAttachObjectARB(JNIEnv *__env, jclass clazz, jlong containerObjAddress, jlong objAddress) {
    glAttachObjectARBPROC glAttachObjectARB = (glAttachObjectARBPROC)tlsGetFunction(1361);
    uintptr_t containerObj = (uintptr_t)containerObjAddress;
    uintptr_t obj = (uintptr_t)objAddress;
    UNUSED_PARAM(clazz)
    glAttachObjectARB(containerObj, obj);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglLinkProgramARB(JNIEnv *__env, jclass clazz, jlong programObjAddress) {
    glLinkProgramARBPROC glLinkProgramARB = (glLinkProgramARBPROC)tlsGetFunction(1362);
    uintptr_t programObj = (uintptr_t)programObjAddress;
    UNUSED_PARAM(clazz)
    glLinkProgramARB(programObj);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUseProgramObjectARB(JNIEnv *__env, jclass clazz, jlong programObjAddress) {
    glUseProgramObjectARBPROC glUseProgramObjectARB = (glUseProgramObjectARBPROC)tlsGetFunction(1363);
    uintptr_t programObj = (uintptr_t)programObjAddress;
    UNUSED_PARAM(clazz)
    glUseProgramObjectARB(programObj);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglValidateProgramARB(JNIEnv *__env, jclass clazz, jlong programObjAddress) {
    glValidateProgramARBPROC glValidateProgramARB = (glValidateProgramARBPROC)tlsGetFunction(1364);
    uintptr_t programObj = (uintptr_t)programObjAddress;
    UNUSED_PARAM(clazz)
    glValidateProgramARB(programObj);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glUniform1fARB(JNIEnv *__env, jclass clazz, jint location, jfloat v0) {
    glUniform1fARBPROC glUniform1fARB = (glUniform1fARBPROC)tlsGetFunction(1365);
    UNUSED_PARAM(clazz)
    glUniform1fARB(location, v0);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glUniform2fARB(JNIEnv *__env, jclass clazz, jint location, jfloat v0, jfloat v1) {
    glUniform2fARBPROC glUniform2fARB = (glUniform2fARBPROC)tlsGetFunction(1366);
    UNUSED_PARAM(clazz)
    glUniform2fARB(location, v0, v1);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glUniform3fARB(JNIEnv *__env, jclass clazz, jint location, jfloat v0, jfloat v1, jfloat v2) {
    glUniform3fARBPROC glUniform3fARB = (glUniform3fARBPROC)tlsGetFunction(1367);
    UNUSED_PARAM(clazz)
    glUniform3fARB(location, v0, v1, v2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glUniform4fARB(JNIEnv *__env, jclass clazz, jint location, jfloat v0, jfloat v1, jfloat v2, jfloat v3) {
    glUniform4fARBPROC glUniform4fARB = (glUniform4fARBPROC)tlsGetFunction(1368);
    UNUSED_PARAM(clazz)
    glUniform4fARB(location, v0, v1, v2, v3);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glUniform1iARB(JNIEnv *__env, jclass clazz, jint location, jint v0) {
    glUniform1iARBPROC glUniform1iARB = (glUniform1iARBPROC)tlsGetFunction(1369);
    UNUSED_PARAM(clazz)
    glUniform1iARB(location, v0);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glUniform2iARB(JNIEnv *__env, jclass clazz, jint location, jint v0, jint v1) {
    glUniform2iARBPROC glUniform2iARB = (glUniform2iARBPROC)tlsGetFunction(1370);
    UNUSED_PARAM(clazz)
    glUniform2iARB(location, v0, v1);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glUniform3iARB(JNIEnv *__env, jclass clazz, jint location, jint v0, jint v1, jint v2) {
    glUniform3iARBPROC glUniform3iARB = (glUniform3iARBPROC)tlsGetFunction(1371);
    UNUSED_PARAM(clazz)
    glUniform3iARB(location, v0, v1, v2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_glUniform4iARB(JNIEnv *__env, jclass clazz, jint location, jint v0, jint v1, jint v2, jint v3) {
    glUniform4iARBPROC glUniform4iARB = (glUniform4iARBPROC)tlsGetFunction(1372);
    UNUSED_PARAM(clazz)
    glUniform4iARB(location, v0, v1, v2, v3);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniform1fvARB(JNIEnv *__env, jclass clazz, jint location, jint count, jlong valueAddress) {
    glUniform1fvARBPROC glUniform1fvARB = (glUniform1fvARBPROC)tlsGetFunction(1373);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniform1fvARB(location, count, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniform2fvARB(JNIEnv *__env, jclass clazz, jint location, jint count, jlong valueAddress) {
    glUniform2fvARBPROC glUniform2fvARB = (glUniform2fvARBPROC)tlsGetFunction(1374);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniform2fvARB(location, count, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniform3fvARB(JNIEnv *__env, jclass clazz, jint location, jint count, jlong valueAddress) {
    glUniform3fvARBPROC glUniform3fvARB = (glUniform3fvARBPROC)tlsGetFunction(1375);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniform3fvARB(location, count, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniform4fvARB(JNIEnv *__env, jclass clazz, jint location, jint count, jlong valueAddress) {
    glUniform4fvARBPROC glUniform4fvARB = (glUniform4fvARBPROC)tlsGetFunction(1376);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniform4fvARB(location, count, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniform1ivARB(JNIEnv *__env, jclass clazz, jint location, jint count, jlong valueAddress) {
    glUniform1ivARBPROC glUniform1ivARB = (glUniform1ivARBPROC)tlsGetFunction(1377);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniform1ivARB(location, count, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniform2ivARB(JNIEnv *__env, jclass clazz, jint location, jint count, jlong valueAddress) {
    glUniform2ivARBPROC glUniform2ivARB = (glUniform2ivARBPROC)tlsGetFunction(1378);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniform2ivARB(location, count, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniform3ivARB(JNIEnv *__env, jclass clazz, jint location, jint count, jlong valueAddress) {
    glUniform3ivARBPROC glUniform3ivARB = (glUniform3ivARBPROC)tlsGetFunction(1379);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniform3ivARB(location, count, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniform4ivARB(JNIEnv *__env, jclass clazz, jint location, jint count, jlong valueAddress) {
    glUniform4ivARBPROC glUniform4ivARB = (glUniform4ivARBPROC)tlsGetFunction(1380);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniform4ivARB(location, count, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniformMatrix2fvARB(JNIEnv *__env, jclass clazz, jint location, jint count, jboolean transpose, jlong valueAddress) {
    glUniformMatrix2fvARBPROC glUniformMatrix2fvARB = (glUniformMatrix2fvARBPROC)tlsGetFunction(1381);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniformMatrix2fvARB(location, count, transpose, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniformMatrix3fvARB(JNIEnv *__env, jclass clazz, jint location, jint count, jboolean transpose, jlong valueAddress) {
    glUniformMatrix3fvARBPROC glUniformMatrix3fvARB = (glUniformMatrix3fvARBPROC)tlsGetFunction(1382);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniformMatrix3fvARB(location, count, transpose, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglUniformMatrix4fvARB(JNIEnv *__env, jclass clazz, jint location, jint count, jboolean transpose, jlong valueAddress) {
    glUniformMatrix4fvARBPROC glUniformMatrix4fvARB = (glUniformMatrix4fvARBPROC)tlsGetFunction(1383);
    uintptr_t value = (uintptr_t)valueAddress;
    UNUSED_PARAM(clazz)
    glUniformMatrix4fvARB(location, count, transpose, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglGetObjectParameterfvARB(JNIEnv *__env, jclass clazz, jlong objAddress, jint pname, jlong paramsAddress) {
    glGetObjectParameterfvARBPROC glGetObjectParameterfvARB = (glGetObjectParameterfvARBPROC)tlsGetFunction(1384);
    uintptr_t obj = (uintptr_t)objAddress;
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glGetObjectParameterfvARB(obj, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglGetObjectParameterivARB(JNIEnv *__env, jclass clazz, jlong objAddress, jint pname, jlong paramsAddress) {
    glGetObjectParameterivARBPROC glGetObjectParameterivARB = (glGetObjectParameterivARBPROC)tlsGetFunction(1385);
    uintptr_t obj = (uintptr_t)objAddress;
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glGetObjectParameterivARB(obj, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglGetInfoLogARB(JNIEnv *__env, jclass clazz, jlong objAddress, jint maxLength, jlong lengthAddress, jlong infoLogAddress) {
    glGetInfoLogARBPROC glGetInfoLogARB = (glGetInfoLogARBPROC)tlsGetFunction(1386);
    uintptr_t obj = (uintptr_t)objAddress;
    uintptr_t length = (uintptr_t)lengthAddress;
    uintptr_t infoLog = (uintptr_t)infoLogAddress;
    UNUSED_PARAM(clazz)
    glGetInfoLogARB(obj, maxLength, length, infoLog);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglGetAttachedObjectsARB(JNIEnv *__env, jclass clazz, jlong containerObjAddress, jint maxCount, jlong countAddress, jlong objAddress) {
    glGetAttachedObjectsARBPROC glGetAttachedObjectsARB = (glGetAttachedObjectsARBPROC)tlsGetFunction(1387);
    uintptr_t containerObj = (uintptr_t)containerObjAddress;
    uintptr_t count = (uintptr_t)countAddress;
    uintptr_t obj = (uintptr_t)objAddress;
    UNUSED_PARAM(clazz)
    glGetAttachedObjectsARB(containerObj, maxCount, count, obj);
}

JNIEXPORT jint JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglGetUniformLocationARB(JNIEnv *__env, jclass clazz, jlong programObjAddress, jlong nameAddress) {
    glGetUniformLocationARBPROC glGetUniformLocationARB = (glGetUniformLocationARBPROC)tlsGetFunction(1388);
    uintptr_t programObj = (uintptr_t)programObjAddress;
    uintptr_t name = (uintptr_t)nameAddress;
    UNUSED_PARAM(clazz)
    return glGetUniformLocationARB(programObj, name);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglGetActiveUniformARB(JNIEnv *__env, jclass clazz, jlong programObjAddress, jint index, jint maxLength, jlong lengthAddress, jlong sizeAddress, jlong typeAddress, jlong nameAddress) {
    glGetActiveUniformARBPROC glGetActiveUniformARB = (glGetActiveUniformARBPROC)tlsGetFunction(1389);
    uintptr_t programObj = (uintptr_t)programObjAddress;
    uintptr_t length = (uintptr_t)lengthAddress;
    uintptr_t size = (uintptr_t)sizeAddress;
    uintptr_t type = (uintptr_t)typeAddress;
    uintptr_t name = (uintptr_t)nameAddress;
    UNUSED_PARAM(clazz)
    glGetActiveUniformARB(programObj, index, maxLength, length, size, type, name);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglGetUniformfvARB(JNIEnv *__env, jclass clazz, jlong programObjAddress, jint location, jlong paramsAddress) {
    glGetUniformfvARBPROC glGetUniformfvARB = (glGetUniformfvARBPROC)tlsGetFunction(1390);
    uintptr_t programObj = (uintptr_t)programObjAddress;
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glGetUniformfvARB(programObj, location, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglGetUniformivARB(JNIEnv *__env, jclass clazz, jlong programObjAddress, jint location, jlong paramsAddress) {
    glGetUniformivARBPROC glGetUniformivARB = (glGetUniformivARBPROC)tlsGetFunction(1391);
    uintptr_t programObj = (uintptr_t)programObjAddress;
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glGetUniformivARB(programObj, location, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_ARBShaderObjectsAPPLE_nglGetShaderSourceARB(JNIEnv *__env, jclass clazz, jlong objAddress, jint maxLength, jlong lengthAddress, jlong sourceAddress) {
    glGetShaderSourceARBPROC glGetShaderSourceARB = (glGetShaderSourceARBPROC)tlsGetFunction(1392);
    uintptr_t obj = (uintptr_t)objAddress;
    uintptr_t length = (uintptr_t)lengthAddress;
    uintptr_t source = (uintptr_t)sourceAddress;
    UNUSED_PARAM(clazz)
    glGetShaderSourceARB(obj, maxLength, length, source);
}

EXTERN_C_EXIT
