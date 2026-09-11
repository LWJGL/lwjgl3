/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "opengl.h"

typedef void (*glAccumPROC) (jint, jfloat);
typedef void (*glAlphaFuncPROC) (jint, jfloat);
typedef jboolean (*glAreTexturesResidentPROC) (jint, uintptr_t, uintptr_t);
typedef void (*glArrayElementPROC) (jint);
typedef void (*glBeginPROC) (jint);
typedef void (*glBitmapPROC) (jint, jint, jfloat, jfloat, jfloat, jfloat, uintptr_t);
typedef void (*glCallListPROC) (jint);
typedef void (*glCallListsPROC) (jint, jint, uintptr_t);
typedef void (*glClearAccumPROC) (jfloat, jfloat, jfloat, jfloat);
typedef void (*glClearIndexPROC) (jfloat);
typedef void (*glClipPlanePROC) (jint, uintptr_t);
typedef void (*glColor3bPROC) (jbyte, jbyte, jbyte);
typedef void (*glColor3sPROC) (jshort, jshort, jshort);
typedef void (*glColor3iPROC) (jint, jint, jint);
typedef void (*glColor3fPROC) (jfloat, jfloat, jfloat);
typedef void (*glColor3dPROC) (jdouble, jdouble, jdouble);
typedef void (*glColor3ubPROC) (uint8_t, uint8_t, uint8_t);
typedef void (*glColor3usPROC) (uint16_t, uint16_t, uint16_t);
typedef void (*glColor3uiPROC) (jint, jint, jint);
typedef void (*glColor3bvPROC) (uintptr_t);
typedef void (*glColor3svPROC) (uintptr_t);
typedef void (*glColor3ivPROC) (uintptr_t);
typedef void (*glColor3fvPROC) (uintptr_t);
typedef void (*glColor3dvPROC) (uintptr_t);
typedef void (*glColor3ubvPROC) (uintptr_t);
typedef void (*glColor3usvPROC) (uintptr_t);
typedef void (*glColor3uivPROC) (uintptr_t);
typedef void (*glColor4bPROC) (jbyte, jbyte, jbyte, jbyte);
typedef void (*glColor4sPROC) (jshort, jshort, jshort, jshort);
typedef void (*glColor4iPROC) (jint, jint, jint, jint);
typedef void (*glColor4fPROC) (jfloat, jfloat, jfloat, jfloat);
typedef void (*glColor4dPROC) (jdouble, jdouble, jdouble, jdouble);
typedef void (*glColor4ubPROC) (uint8_t, uint8_t, uint8_t, uint8_t);
typedef void (*glColor4usPROC) (uint16_t, uint16_t, uint16_t, uint16_t);
typedef void (*glColor4uiPROC) (jint, jint, jint, jint);
typedef void (*glColor4bvPROC) (uintptr_t);
typedef void (*glColor4svPROC) (uintptr_t);
typedef void (*glColor4ivPROC) (uintptr_t);
typedef void (*glColor4fvPROC) (uintptr_t);
typedef void (*glColor4dvPROC) (uintptr_t);
typedef void (*glColor4ubvPROC) (uintptr_t);
typedef void (*glColor4usvPROC) (uintptr_t);
typedef void (*glColor4uivPROC) (uintptr_t);
typedef void (*glColorMaterialPROC) (jint, jint);
typedef void (*glColorPointerPROC) (jint, jint, jint, uintptr_t);
typedef void (*glCopyPixelsPROC) (jint, jint, jint, jint, jint);
typedef void (*glDeleteListsPROC) (jint, jint);
typedef void (*glDisableClientStatePROC) (jint);
typedef void (*glDrawPixelsPROC) (jint, jint, jint, jint, uintptr_t);
typedef void (*glEdgeFlagPROC) (jboolean);
typedef void (*glEdgeFlagvPROC) (uintptr_t);
typedef void (*glEdgeFlagPointerPROC) (jint, uintptr_t);
typedef void (*glEnableClientStatePROC) (jint);
typedef void (*glEndPROC) (void);
typedef void (*glEvalCoord1fPROC) (jfloat);
typedef void (*glEvalCoord1fvPROC) (uintptr_t);
typedef void (*glEvalCoord1dPROC) (jdouble);
typedef void (*glEvalCoord1dvPROC) (uintptr_t);
typedef void (*glEvalCoord2fPROC) (jfloat, jfloat);
typedef void (*glEvalCoord2fvPROC) (uintptr_t);
typedef void (*glEvalCoord2dPROC) (jdouble, jdouble);
typedef void (*glEvalCoord2dvPROC) (uintptr_t);
typedef void (*glEvalMesh1PROC) (jint, jint, jint);
typedef void (*glEvalMesh2PROC) (jint, jint, jint, jint, jint);
typedef void (*glEvalPoint1PROC) (jint);
typedef void (*glEvalPoint2PROC) (jint, jint);
typedef void (*glFeedbackBufferPROC) (jint, jint, uintptr_t);
typedef void (*glFogiPROC) (jint, jint);
typedef void (*glFogivPROC) (jint, uintptr_t);
typedef void (*glFogfPROC) (jint, jfloat);
typedef void (*glFogfvPROC) (jint, uintptr_t);
typedef jint (*glGenListsPROC) (jint);
typedef void (*glGetClipPlanePROC) (jint, uintptr_t);
typedef void (*glGetLightivPROC) (jint, jint, uintptr_t);
typedef void (*glGetLightfvPROC) (jint, jint, uintptr_t);
typedef void (*glGetMapivPROC) (jint, jint, uintptr_t);
typedef void (*glGetMapfvPROC) (jint, jint, uintptr_t);
typedef void (*glGetMapdvPROC) (jint, jint, uintptr_t);
typedef void (*glGetMaterialivPROC) (jint, jint, uintptr_t);
typedef void (*glGetMaterialfvPROC) (jint, jint, uintptr_t);
typedef void (*glGetPixelMapfvPROC) (jint, uintptr_t);
typedef void (*glGetPixelMapusvPROC) (jint, uintptr_t);
typedef void (*glGetPixelMapuivPROC) (jint, uintptr_t);
typedef void (*glGetPolygonStipplePROC) (uintptr_t);
typedef void (*glGetTexEnvivPROC) (jint, jint, uintptr_t);
typedef void (*glGetTexEnvfvPROC) (jint, jint, uintptr_t);
typedef void (*glGetTexGenivPROC) (jint, jint, uintptr_t);
typedef void (*glGetTexGenfvPROC) (jint, jint, uintptr_t);
typedef void (*glGetTexGendvPROC) (jint, jint, uintptr_t);
typedef void (*glIndexiPROC) (jint);
typedef void (*glIndexubPROC) (uint8_t);
typedef void (*glIndexsPROC) (jshort);
typedef void (*glIndexfPROC) (jfloat);
typedef void (*glIndexdPROC) (jdouble);
typedef void (*glIndexivPROC) (uintptr_t);
typedef void (*glIndexubvPROC) (uintptr_t);
typedef void (*glIndexsvPROC) (uintptr_t);
typedef void (*glIndexfvPROC) (uintptr_t);
typedef void (*glIndexdvPROC) (uintptr_t);
typedef void (*glIndexMaskPROC) (jint);
typedef void (*glIndexPointerPROC) (jint, jint, uintptr_t);
typedef void (*glInitNamesPROC) (void);
typedef void (*glInterleavedArraysPROC) (jint, jint, uintptr_t);
typedef jboolean (*glIsListPROC) (jint);
typedef void (*glLightModeliPROC) (jint, jint);
typedef void (*glLightModelfPROC) (jint, jfloat);
typedef void (*glLightModelivPROC) (jint, uintptr_t);
typedef void (*glLightModelfvPROC) (jint, uintptr_t);
typedef void (*glLightiPROC) (jint, jint, jint);
typedef void (*glLightfPROC) (jint, jint, jfloat);
typedef void (*glLightivPROC) (jint, jint, uintptr_t);
typedef void (*glLightfvPROC) (jint, jint, uintptr_t);
typedef void (*glLineStipplePROC) (jint, uint16_t);
typedef void (*glListBasePROC) (jint);
typedef void (*glLoadMatrixfPROC) (uintptr_t);
typedef void (*glLoadMatrixdPROC) (uintptr_t);
typedef void (*glLoadIdentityPROC) (void);
typedef void (*glLoadNamePROC) (jint);
typedef void (*glMap1fPROC) (jint, jfloat, jfloat, jint, jint, uintptr_t);
typedef void (*glMap1dPROC) (jint, jdouble, jdouble, jint, jint, uintptr_t);
typedef void (*glMap2fPROC) (jint, jfloat, jfloat, jint, jint, jfloat, jfloat, jint, jint, uintptr_t);
typedef void (*glMap2dPROC) (jint, jdouble, jdouble, jint, jint, jdouble, jdouble, jint, jint, uintptr_t);
typedef void (*glMapGrid1fPROC) (jint, jfloat, jfloat);
typedef void (*glMapGrid1dPROC) (jint, jdouble, jdouble);
typedef void (*glMapGrid2fPROC) (jint, jfloat, jfloat, jint, jfloat, jfloat);
typedef void (*glMapGrid2dPROC) (jint, jdouble, jdouble, jint, jdouble, jdouble);
typedef void (*glMaterialiPROC) (jint, jint, jint);
typedef void (*glMaterialfPROC) (jint, jint, jfloat);
typedef void (*glMaterialivPROC) (jint, jint, uintptr_t);
typedef void (*glMaterialfvPROC) (jint, jint, uintptr_t);
typedef void (*glMatrixModePROC) (jint);
typedef void (*glMultMatrixfPROC) (uintptr_t);
typedef void (*glMultMatrixdPROC) (uintptr_t);
typedef void (*glFrustumPROC) (jdouble, jdouble, jdouble, jdouble, jdouble, jdouble);
typedef void (*glNewListPROC) (jint, jint);
typedef void (*glEndListPROC) (void);
typedef void (*glNormal3fPROC) (jfloat, jfloat, jfloat);
typedef void (*glNormal3bPROC) (jbyte, jbyte, jbyte);
typedef void (*glNormal3sPROC) (jshort, jshort, jshort);
typedef void (*glNormal3iPROC) (jint, jint, jint);
typedef void (*glNormal3dPROC) (jdouble, jdouble, jdouble);
typedef void (*glNormal3fvPROC) (uintptr_t);
typedef void (*glNormal3bvPROC) (uintptr_t);
typedef void (*glNormal3svPROC) (uintptr_t);
typedef void (*glNormal3ivPROC) (uintptr_t);
typedef void (*glNormal3dvPROC) (uintptr_t);
typedef void (*glNormalPointerPROC) (jint, jint, uintptr_t);
typedef void (*glOrthoPROC) (jdouble, jdouble, jdouble, jdouble, jdouble, jdouble);
typedef void (*glPassThroughPROC) (jfloat);
typedef void (*glPixelMapfvPROC) (jint, jint, uintptr_t);
typedef void (*glPixelMapusvPROC) (jint, jint, uintptr_t);
typedef void (*glPixelMapuivPROC) (jint, jint, uintptr_t);
typedef void (*glPixelTransferiPROC) (jint, jint);
typedef void (*glPixelTransferfPROC) (jint, jfloat);
typedef void (*glPixelZoomPROC) (jfloat, jfloat);
typedef void (*glPolygonStipplePROC) (uintptr_t);
typedef void (*glPushAttribPROC) (jint);
typedef void (*glPushClientAttribPROC) (jint);
typedef void (*glPopAttribPROC) (void);
typedef void (*glPopClientAttribPROC) (void);
typedef void (*glPopMatrixPROC) (void);
typedef void (*glPopNamePROC) (void);
typedef void (*glPrioritizeTexturesPROC) (jint, uintptr_t, uintptr_t);
typedef void (*glPushMatrixPROC) (void);
typedef void (*glPushNamePROC) (jint);
typedef void (*glRasterPos2iPROC) (jint, jint);
typedef void (*glRasterPos2sPROC) (jshort, jshort);
typedef void (*glRasterPos2fPROC) (jfloat, jfloat);
typedef void (*glRasterPos2dPROC) (jdouble, jdouble);
typedef void (*glRasterPos2ivPROC) (uintptr_t);
typedef void (*glRasterPos2svPROC) (uintptr_t);
typedef void (*glRasterPos2fvPROC) (uintptr_t);
typedef void (*glRasterPos2dvPROC) (uintptr_t);
typedef void (*glRasterPos3iPROC) (jint, jint, jint);
typedef void (*glRasterPos3sPROC) (jshort, jshort, jshort);
typedef void (*glRasterPos3fPROC) (jfloat, jfloat, jfloat);
typedef void (*glRasterPos3dPROC) (jdouble, jdouble, jdouble);
typedef void (*glRasterPos3ivPROC) (uintptr_t);
typedef void (*glRasterPos3svPROC) (uintptr_t);
typedef void (*glRasterPos3fvPROC) (uintptr_t);
typedef void (*glRasterPos3dvPROC) (uintptr_t);
typedef void (*glRasterPos4iPROC) (jint, jint, jint, jint);
typedef void (*glRasterPos4sPROC) (jshort, jshort, jshort, jshort);
typedef void (*glRasterPos4fPROC) (jfloat, jfloat, jfloat, jfloat);
typedef void (*glRasterPos4dPROC) (jdouble, jdouble, jdouble, jdouble);
typedef void (*glRasterPos4ivPROC) (uintptr_t);
typedef void (*glRasterPos4svPROC) (uintptr_t);
typedef void (*glRasterPos4fvPROC) (uintptr_t);
typedef void (*glRasterPos4dvPROC) (uintptr_t);
typedef void (*glRectiPROC) (jint, jint, jint, jint);
typedef void (*glRectsPROC) (jshort, jshort, jshort, jshort);
typedef void (*glRectfPROC) (jfloat, jfloat, jfloat, jfloat);
typedef void (*glRectdPROC) (jdouble, jdouble, jdouble, jdouble);
typedef void (*glRectivPROC) (uintptr_t, uintptr_t);
typedef void (*glRectsvPROC) (uintptr_t, uintptr_t);
typedef void (*glRectfvPROC) (uintptr_t, uintptr_t);
typedef void (*glRectdvPROC) (uintptr_t, uintptr_t);
typedef jint (*glRenderModePROC) (jint);
typedef void (*glRotatefPROC) (jfloat, jfloat, jfloat, jfloat);
typedef void (*glRotatedPROC) (jdouble, jdouble, jdouble, jdouble);
typedef void (*glScalefPROC) (jfloat, jfloat, jfloat);
typedef void (*glScaledPROC) (jdouble, jdouble, jdouble);
typedef void (*glSelectBufferPROC) (jint, uintptr_t);
typedef void (*glShadeModelPROC) (jint);
typedef void (*glTexCoord1fPROC) (jfloat);
typedef void (*glTexCoord1sPROC) (jshort);
typedef void (*glTexCoord1iPROC) (jint);
typedef void (*glTexCoord1dPROC) (jdouble);
typedef void (*glTexCoord1fvPROC) (uintptr_t);
typedef void (*glTexCoord1svPROC) (uintptr_t);
typedef void (*glTexCoord1ivPROC) (uintptr_t);
typedef void (*glTexCoord1dvPROC) (uintptr_t);
typedef void (*glTexCoord2fPROC) (jfloat, jfloat);
typedef void (*glTexCoord2sPROC) (jshort, jshort);
typedef void (*glTexCoord2iPROC) (jint, jint);
typedef void (*glTexCoord2dPROC) (jdouble, jdouble);
typedef void (*glTexCoord2fvPROC) (uintptr_t);
typedef void (*glTexCoord2svPROC) (uintptr_t);
typedef void (*glTexCoord2ivPROC) (uintptr_t);
typedef void (*glTexCoord2dvPROC) (uintptr_t);
typedef void (*glTexCoord3fPROC) (jfloat, jfloat, jfloat);
typedef void (*glTexCoord3sPROC) (jshort, jshort, jshort);
typedef void (*glTexCoord3iPROC) (jint, jint, jint);
typedef void (*glTexCoord3dPROC) (jdouble, jdouble, jdouble);
typedef void (*glTexCoord3fvPROC) (uintptr_t);
typedef void (*glTexCoord3svPROC) (uintptr_t);
typedef void (*glTexCoord3ivPROC) (uintptr_t);
typedef void (*glTexCoord3dvPROC) (uintptr_t);
typedef void (*glTexCoord4fPROC) (jfloat, jfloat, jfloat, jfloat);
typedef void (*glTexCoord4sPROC) (jshort, jshort, jshort, jshort);
typedef void (*glTexCoord4iPROC) (jint, jint, jint, jint);
typedef void (*glTexCoord4dPROC) (jdouble, jdouble, jdouble, jdouble);
typedef void (*glTexCoord4fvPROC) (uintptr_t);
typedef void (*glTexCoord4svPROC) (uintptr_t);
typedef void (*glTexCoord4ivPROC) (uintptr_t);
typedef void (*glTexCoord4dvPROC) (uintptr_t);
typedef void (*glTexCoordPointerPROC) (jint, jint, jint, uintptr_t);
typedef void (*glTexEnviPROC) (jint, jint, jint);
typedef void (*glTexEnvivPROC) (jint, jint, uintptr_t);
typedef void (*glTexEnvfPROC) (jint, jint, jfloat);
typedef void (*glTexEnvfvPROC) (jint, jint, uintptr_t);
typedef void (*glTexGeniPROC) (jint, jint, jint);
typedef void (*glTexGenivPROC) (jint, jint, uintptr_t);
typedef void (*glTexGenfPROC) (jint, jint, jfloat);
typedef void (*glTexGenfvPROC) (jint, jint, uintptr_t);
typedef void (*glTexGendPROC) (jint, jint, jdouble);
typedef void (*glTexGendvPROC) (jint, jint, uintptr_t);
typedef void (*glTranslatefPROC) (jfloat, jfloat, jfloat);
typedef void (*glTranslatedPROC) (jdouble, jdouble, jdouble);
typedef void (*glVertex2fPROC) (jfloat, jfloat);
typedef void (*glVertex2sPROC) (jshort, jshort);
typedef void (*glVertex2iPROC) (jint, jint);
typedef void (*glVertex2dPROC) (jdouble, jdouble);
typedef void (*glVertex2fvPROC) (uintptr_t);
typedef void (*glVertex2svPROC) (uintptr_t);
typedef void (*glVertex2ivPROC) (uintptr_t);
typedef void (*glVertex2dvPROC) (uintptr_t);
typedef void (*glVertex3fPROC) (jfloat, jfloat, jfloat);
typedef void (*glVertex3sPROC) (jshort, jshort, jshort);
typedef void (*glVertex3iPROC) (jint, jint, jint);
typedef void (*glVertex3dPROC) (jdouble, jdouble, jdouble);
typedef void (*glVertex3fvPROC) (uintptr_t);
typedef void (*glVertex3svPROC) (uintptr_t);
typedef void (*glVertex3ivPROC) (uintptr_t);
typedef void (*glVertex3dvPROC) (uintptr_t);
typedef void (*glVertex4fPROC) (jfloat, jfloat, jfloat, jfloat);
typedef void (*glVertex4sPROC) (jshort, jshort, jshort, jshort);
typedef void (*glVertex4iPROC) (jint, jint, jint, jint);
typedef void (*glVertex4dPROC) (jdouble, jdouble, jdouble, jdouble);
typedef void (*glVertex4fvPROC) (uintptr_t);
typedef void (*glVertex4svPROC) (uintptr_t);
typedef void (*glVertex4ivPROC) (uintptr_t);
typedef void (*glVertex4dvPROC) (uintptr_t);
typedef void (*glVertexPointerPROC) (jint, jint, jint, uintptr_t);

EXTERN_C_ENTER

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glAccum(JNIEnv *__env, jclass clazz, jint op, jfloat value) {
    glAccumPROC glAccum = (glAccumPROC)tlsGetFunction(2);
    UNUSED_PARAM(clazz)
    glAccum(op, value);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glAlphaFunc(JNIEnv *__env, jclass clazz, jint func, jfloat ref) {
    glAlphaFuncPROC glAlphaFunc = (glAlphaFuncPROC)tlsGetFunction(3);
    UNUSED_PARAM(clazz)
    glAlphaFunc(func, ref);
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_GL11_nglAreTexturesResident(JNIEnv *__env, jclass clazz, jint n, jlong texturesAddress, jlong residencesAddress) {
    glAreTexturesResidentPROC glAreTexturesResident = (glAreTexturesResidentPROC)tlsGetFunction(4);
    uintptr_t textures = (uintptr_t)texturesAddress;
    uintptr_t residences = (uintptr_t)residencesAddress;
    UNUSED_PARAM(clazz)
    return glAreTexturesResident(n, textures, residences);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glArrayElement(JNIEnv *__env, jclass clazz, jint i) {
    glArrayElementPROC glArrayElement = (glArrayElementPROC)tlsGetFunction(5);
    UNUSED_PARAM(clazz)
    glArrayElement(i);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glBegin(JNIEnv *__env, jclass clazz, jint mode) {
    glBeginPROC glBegin = (glBeginPROC)tlsGetFunction(6);
    UNUSED_PARAM(clazz)
    glBegin(mode);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglBitmap(JNIEnv *__env, jclass clazz, jint w, jint h, jfloat xOrig, jfloat yOrig, jfloat xInc, jfloat yInc, jlong dataAddress) {
    glBitmapPROC glBitmap = (glBitmapPROC)tlsGetFunction(8);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glBitmap(w, h, xOrig, yOrig, xInc, yInc, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glCallList(JNIEnv *__env, jclass clazz, jint list) {
    glCallListPROC glCallList = (glCallListPROC)tlsGetFunction(10);
    UNUSED_PARAM(clazz)
    glCallList(list);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglCallLists(JNIEnv *__env, jclass clazz, jint n, jint type, jlong listsAddress) {
    glCallListsPROC glCallLists = (glCallListsPROC)tlsGetFunction(11);
    uintptr_t lists = (uintptr_t)listsAddress;
    UNUSED_PARAM(clazz)
    glCallLists(n, type, lists);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glClearAccum(JNIEnv *__env, jclass clazz, jfloat red, jfloat green, jfloat blue, jfloat alpha) {
    glClearAccumPROC glClearAccum = (glClearAccumPROC)tlsGetFunction(13);
    UNUSED_PARAM(clazz)
    glClearAccum(red, green, blue, alpha);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glClearIndex(JNIEnv *__env, jclass clazz, jfloat index) {
    glClearIndexPROC glClearIndex = (glClearIndexPROC)tlsGetFunction(16);
    UNUSED_PARAM(clazz)
    glClearIndex(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglClipPlane(JNIEnv *__env, jclass clazz, jint plane, jlong equationAddress) {
    glClipPlanePROC glClipPlane = (glClipPlanePROC)tlsGetFunction(18);
    uintptr_t equation = (uintptr_t)equationAddress;
    UNUSED_PARAM(clazz)
    glClipPlane(plane, equation);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor3b(JNIEnv *__env, jclass clazz, jbyte red, jbyte green, jbyte blue) {
    glColor3bPROC glColor3b = (glColor3bPROC)tlsGetFunction(19);
    UNUSED_PARAM(clazz)
    glColor3b(red, green, blue);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor3s(JNIEnv *__env, jclass clazz, jshort red, jshort green, jshort blue) {
    glColor3sPROC glColor3s = (glColor3sPROC)tlsGetFunction(20);
    UNUSED_PARAM(clazz)
    glColor3s(red, green, blue);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor3i(JNIEnv *__env, jclass clazz, jint red, jint green, jint blue) {
    glColor3iPROC glColor3i = (glColor3iPROC)tlsGetFunction(21);
    UNUSED_PARAM(clazz)
    glColor3i(red, green, blue);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor3f(JNIEnv *__env, jclass clazz, jfloat red, jfloat green, jfloat blue) {
    glColor3fPROC glColor3f = (glColor3fPROC)tlsGetFunction(22);
    UNUSED_PARAM(clazz)
    glColor3f(red, green, blue);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor3d(JNIEnv *__env, jclass clazz, jdouble red, jdouble green, jdouble blue) {
    glColor3dPROC glColor3d = (glColor3dPROC)tlsGetFunction(23);
    UNUSED_PARAM(clazz)
    glColor3d(red, green, blue);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor3ub(JNIEnv *__env, jclass clazz, jbyte red, jbyte green, jbyte blue) {
    glColor3ubPROC glColor3ub = (glColor3ubPROC)tlsGetFunction(24);
    UNUSED_PARAM(clazz)
    glColor3ub((uint8_t)red, (uint8_t)green, (uint8_t)blue);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor3us(JNIEnv *__env, jclass clazz, jshort red, jshort green, jshort blue) {
    glColor3usPROC glColor3us = (glColor3usPROC)tlsGetFunction(25);
    UNUSED_PARAM(clazz)
    glColor3us((uint16_t)red, (uint16_t)green, (uint16_t)blue);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor3ui(JNIEnv *__env, jclass clazz, jint red, jint green, jint blue) {
    glColor3uiPROC glColor3ui = (glColor3uiPROC)tlsGetFunction(26);
    UNUSED_PARAM(clazz)
    glColor3ui(red, green, blue);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor3bv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor3bvPROC glColor3bv = (glColor3bvPROC)tlsGetFunction(27);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor3bv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor3sv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor3svPROC glColor3sv = (glColor3svPROC)tlsGetFunction(28);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor3sv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor3iv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor3ivPROC glColor3iv = (glColor3ivPROC)tlsGetFunction(29);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor3iv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor3fv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor3fvPROC glColor3fv = (glColor3fvPROC)tlsGetFunction(30);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor3fv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor3dv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor3dvPROC glColor3dv = (glColor3dvPROC)tlsGetFunction(31);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor3dv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor3ubv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor3ubvPROC glColor3ubv = (glColor3ubvPROC)tlsGetFunction(32);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor3ubv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor3usv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor3usvPROC glColor3usv = (glColor3usvPROC)tlsGetFunction(33);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor3usv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor3uiv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor3uivPROC glColor3uiv = (glColor3uivPROC)tlsGetFunction(34);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor3uiv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor4b(JNIEnv *__env, jclass clazz, jbyte red, jbyte green, jbyte blue, jbyte alpha) {
    glColor4bPROC glColor4b = (glColor4bPROC)tlsGetFunction(35);
    UNUSED_PARAM(clazz)
    glColor4b(red, green, blue, alpha);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor4s(JNIEnv *__env, jclass clazz, jshort red, jshort green, jshort blue, jshort alpha) {
    glColor4sPROC glColor4s = (glColor4sPROC)tlsGetFunction(36);
    UNUSED_PARAM(clazz)
    glColor4s(red, green, blue, alpha);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor4i(JNIEnv *__env, jclass clazz, jint red, jint green, jint blue, jint alpha) {
    glColor4iPROC glColor4i = (glColor4iPROC)tlsGetFunction(37);
    UNUSED_PARAM(clazz)
    glColor4i(red, green, blue, alpha);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor4f(JNIEnv *__env, jclass clazz, jfloat red, jfloat green, jfloat blue, jfloat alpha) {
    glColor4fPROC glColor4f = (glColor4fPROC)tlsGetFunction(38);
    UNUSED_PARAM(clazz)
    glColor4f(red, green, blue, alpha);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor4d(JNIEnv *__env, jclass clazz, jdouble red, jdouble green, jdouble blue, jdouble alpha) {
    glColor4dPROC glColor4d = (glColor4dPROC)tlsGetFunction(39);
    UNUSED_PARAM(clazz)
    glColor4d(red, green, blue, alpha);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor4ub(JNIEnv *__env, jclass clazz, jbyte red, jbyte green, jbyte blue, jbyte alpha) {
    glColor4ubPROC glColor4ub = (glColor4ubPROC)tlsGetFunction(40);
    UNUSED_PARAM(clazz)
    glColor4ub((uint8_t)red, (uint8_t)green, (uint8_t)blue, (uint8_t)alpha);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor4us(JNIEnv *__env, jclass clazz, jshort red, jshort green, jshort blue, jshort alpha) {
    glColor4usPROC glColor4us = (glColor4usPROC)tlsGetFunction(41);
    UNUSED_PARAM(clazz)
    glColor4us((uint16_t)red, (uint16_t)green, (uint16_t)blue, (uint16_t)alpha);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColor4ui(JNIEnv *__env, jclass clazz, jint red, jint green, jint blue, jint alpha) {
    glColor4uiPROC glColor4ui = (glColor4uiPROC)tlsGetFunction(42);
    UNUSED_PARAM(clazz)
    glColor4ui(red, green, blue, alpha);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor4bv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor4bvPROC glColor4bv = (glColor4bvPROC)tlsGetFunction(43);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor4bv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor4sv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor4svPROC glColor4sv = (glColor4svPROC)tlsGetFunction(44);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor4sv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor4iv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor4ivPROC glColor4iv = (glColor4ivPROC)tlsGetFunction(45);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor4iv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor4fv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor4fvPROC glColor4fv = (glColor4fvPROC)tlsGetFunction(46);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor4fv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor4dv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor4dvPROC glColor4dv = (glColor4dvPROC)tlsGetFunction(47);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor4dv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor4ubv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor4ubvPROC glColor4ubv = (glColor4ubvPROC)tlsGetFunction(48);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor4ubv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor4usv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor4usvPROC glColor4usv = (glColor4usvPROC)tlsGetFunction(49);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor4usv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColor4uiv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glColor4uivPROC glColor4uiv = (glColor4uivPROC)tlsGetFunction(50);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glColor4uiv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glColorMaterial(JNIEnv *__env, jclass clazz, jint face, jint mode) {
    glColorMaterialPROC glColorMaterial = (glColorMaterialPROC)tlsGetFunction(52);
    UNUSED_PARAM(clazz)
    glColorMaterial(face, mode);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglColorPointer(JNIEnv *__env, jclass clazz, jint size, jint type, jint stride, jlong pointerAddress) {
    glColorPointerPROC glColorPointer = (glColorPointerPROC)tlsGetFunction(53);
    uintptr_t pointer = (uintptr_t)pointerAddress;
    UNUSED_PARAM(clazz)
    glColorPointer(size, type, stride, pointer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glCopyPixels(JNIEnv *__env, jclass clazz, jint x, jint y, jint width, jint height, jint type) {
    glCopyPixelsPROC glCopyPixels = (glCopyPixelsPROC)tlsGetFunction(54);
    UNUSED_PARAM(clazz)
    glCopyPixels(x, y, width, height, type);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glDeleteLists(JNIEnv *__env, jclass clazz, jint list, jint range) {
    glDeleteListsPROC glDeleteLists = (glDeleteListsPROC)tlsGetFunction(56);
    UNUSED_PARAM(clazz)
    glDeleteLists(list, range);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glDisableClientState(JNIEnv *__env, jclass clazz, jint cap) {
    glDisableClientStatePROC glDisableClientState = (glDisableClientStatePROC)tlsGetFunction(60);
    UNUSED_PARAM(clazz)
    glDisableClientState(cap);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglDrawPixels(JNIEnv *__env, jclass clazz, jint width, jint height, jint format, jint type, jlong pixelsAddress) {
    glDrawPixelsPROC glDrawPixels = (glDrawPixelsPROC)tlsGetFunction(64);
    uintptr_t pixels = (uintptr_t)pixelsAddress;
    UNUSED_PARAM(clazz)
    glDrawPixels(width, height, format, type, pixels);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEdgeFlag(JNIEnv *__env, jclass clazz, jboolean flag) {
    glEdgeFlagPROC glEdgeFlag = (glEdgeFlagPROC)tlsGetFunction(65);
    UNUSED_PARAM(clazz)
    glEdgeFlag(flag);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglEdgeFlagv(JNIEnv *__env, jclass clazz, jlong flagAddress) {
    glEdgeFlagvPROC glEdgeFlagv = (glEdgeFlagvPROC)tlsGetFunction(66);
    uintptr_t flag = (uintptr_t)flagAddress;
    UNUSED_PARAM(clazz)
    glEdgeFlagv(flag);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglEdgeFlagPointer(JNIEnv *__env, jclass clazz, jint stride, jlong pointerAddress) {
    glEdgeFlagPointerPROC glEdgeFlagPointer = (glEdgeFlagPointerPROC)tlsGetFunction(67);
    uintptr_t pointer = (uintptr_t)pointerAddress;
    UNUSED_PARAM(clazz)
    glEdgeFlagPointer(stride, pointer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEnableClientState(JNIEnv *__env, jclass clazz, jint cap) {
    glEnableClientStatePROC glEnableClientState = (glEnableClientStatePROC)tlsGetFunction(68);
    UNUSED_PARAM(clazz)
    glEnableClientState(cap);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEnd(JNIEnv *__env, jclass clazz) {
    glEndPROC glEnd = (glEndPROC)tlsGetFunction(69);
    UNUSED_PARAM(clazz)
    glEnd();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEvalCoord1f(JNIEnv *__env, jclass clazz, jfloat u) {
    glEvalCoord1fPROC glEvalCoord1f = (glEvalCoord1fPROC)tlsGetFunction(70);
    UNUSED_PARAM(clazz)
    glEvalCoord1f(u);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglEvalCoord1fv(JNIEnv *__env, jclass clazz, jlong uAddress) {
    glEvalCoord1fvPROC glEvalCoord1fv = (glEvalCoord1fvPROC)tlsGetFunction(71);
    uintptr_t u = (uintptr_t)uAddress;
    UNUSED_PARAM(clazz)
    glEvalCoord1fv(u);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEvalCoord1d(JNIEnv *__env, jclass clazz, jdouble u) {
    glEvalCoord1dPROC glEvalCoord1d = (glEvalCoord1dPROC)tlsGetFunction(72);
    UNUSED_PARAM(clazz)
    glEvalCoord1d(u);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglEvalCoord1dv(JNIEnv *__env, jclass clazz, jlong uAddress) {
    glEvalCoord1dvPROC glEvalCoord1dv = (glEvalCoord1dvPROC)tlsGetFunction(73);
    uintptr_t u = (uintptr_t)uAddress;
    UNUSED_PARAM(clazz)
    glEvalCoord1dv(u);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEvalCoord2f(JNIEnv *__env, jclass clazz, jfloat u, jfloat v) {
    glEvalCoord2fPROC glEvalCoord2f = (glEvalCoord2fPROC)tlsGetFunction(74);
    UNUSED_PARAM(clazz)
    glEvalCoord2f(u, v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglEvalCoord2fv(JNIEnv *__env, jclass clazz, jlong uAddress) {
    glEvalCoord2fvPROC glEvalCoord2fv = (glEvalCoord2fvPROC)tlsGetFunction(75);
    uintptr_t u = (uintptr_t)uAddress;
    UNUSED_PARAM(clazz)
    glEvalCoord2fv(u);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEvalCoord2d(JNIEnv *__env, jclass clazz, jdouble u, jdouble v) {
    glEvalCoord2dPROC glEvalCoord2d = (glEvalCoord2dPROC)tlsGetFunction(76);
    UNUSED_PARAM(clazz)
    glEvalCoord2d(u, v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglEvalCoord2dv(JNIEnv *__env, jclass clazz, jlong uAddress) {
    glEvalCoord2dvPROC glEvalCoord2dv = (glEvalCoord2dvPROC)tlsGetFunction(77);
    uintptr_t u = (uintptr_t)uAddress;
    UNUSED_PARAM(clazz)
    glEvalCoord2dv(u);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEvalMesh1(JNIEnv *__env, jclass clazz, jint mode, jint i1, jint i2) {
    glEvalMesh1PROC glEvalMesh1 = (glEvalMesh1PROC)tlsGetFunction(78);
    UNUSED_PARAM(clazz)
    glEvalMesh1(mode, i1, i2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEvalMesh2(JNIEnv *__env, jclass clazz, jint mode, jint i1, jint i2, jint j1, jint j2) {
    glEvalMesh2PROC glEvalMesh2 = (glEvalMesh2PROC)tlsGetFunction(79);
    UNUSED_PARAM(clazz)
    glEvalMesh2(mode, i1, i2, j1, j2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEvalPoint1(JNIEnv *__env, jclass clazz, jint i) {
    glEvalPoint1PROC glEvalPoint1 = (glEvalPoint1PROC)tlsGetFunction(80);
    UNUSED_PARAM(clazz)
    glEvalPoint1(i);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEvalPoint2(JNIEnv *__env, jclass clazz, jint i, jint j) {
    glEvalPoint2PROC glEvalPoint2 = (glEvalPoint2PROC)tlsGetFunction(81);
    UNUSED_PARAM(clazz)
    glEvalPoint2(i, j);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglFeedbackBuffer(JNIEnv *__env, jclass clazz, jint size, jint type, jlong bufferAddress) {
    glFeedbackBufferPROC glFeedbackBuffer = (glFeedbackBufferPROC)tlsGetFunction(82);
    uintptr_t buffer = (uintptr_t)bufferAddress;
    UNUSED_PARAM(clazz)
    glFeedbackBuffer(size, type, buffer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glFogi(JNIEnv *__env, jclass clazz, jint pname, jint param) {
    glFogiPROC glFogi = (glFogiPROC)tlsGetFunction(85);
    UNUSED_PARAM(clazz)
    glFogi(pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglFogiv(JNIEnv *__env, jclass clazz, jint pname, jlong paramsAddress) {
    glFogivPROC glFogiv = (glFogivPROC)tlsGetFunction(86);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glFogiv(pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glFogf(JNIEnv *__env, jclass clazz, jint pname, jfloat param) {
    glFogfPROC glFogf = (glFogfPROC)tlsGetFunction(87);
    UNUSED_PARAM(clazz)
    glFogf(pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglFogfv(JNIEnv *__env, jclass clazz, jint pname, jlong paramsAddress) {
    glFogfvPROC glFogfv = (glFogfvPROC)tlsGetFunction(88);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glFogfv(pname, params);
}

JNIEXPORT jint JNICALL Java_org_lwjgl_opengl_GL11_glGenLists(JNIEnv *__env, jclass clazz, jint s) {
    glGenListsPROC glGenLists = (glGenListsPROC)tlsGetFunction(90);
    UNUSED_PARAM(clazz)
    return glGenLists(s);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetClipPlane(JNIEnv *__env, jclass clazz, jint plane, jlong equationAddress) {
    glGetClipPlanePROC glGetClipPlane = (glGetClipPlanePROC)tlsGetFunction(93);
    uintptr_t equation = (uintptr_t)equationAddress;
    UNUSED_PARAM(clazz)
    glGetClipPlane(plane, equation);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetLightiv(JNIEnv *__env, jclass clazz, jint light, jint pname, jlong dataAddress) {
    glGetLightivPROC glGetLightiv = (glGetLightivPROC)tlsGetFunction(99);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetLightiv(light, pname, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetLightfv(JNIEnv *__env, jclass clazz, jint light, jint pname, jlong dataAddress) {
    glGetLightfvPROC glGetLightfv = (glGetLightfvPROC)tlsGetFunction(100);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetLightfv(light, pname, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetMapiv(JNIEnv *__env, jclass clazz, jint target, jint query, jlong dataAddress) {
    glGetMapivPROC glGetMapiv = (glGetMapivPROC)tlsGetFunction(101);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetMapiv(target, query, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetMapfv(JNIEnv *__env, jclass clazz, jint target, jint query, jlong dataAddress) {
    glGetMapfvPROC glGetMapfv = (glGetMapfvPROC)tlsGetFunction(102);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetMapfv(target, query, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetMapdv(JNIEnv *__env, jclass clazz, jint target, jint query, jlong dataAddress) {
    glGetMapdvPROC glGetMapdv = (glGetMapdvPROC)tlsGetFunction(103);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetMapdv(target, query, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetMaterialiv(JNIEnv *__env, jclass clazz, jint face, jint pname, jlong dataAddress) {
    glGetMaterialivPROC glGetMaterialiv = (glGetMaterialivPROC)tlsGetFunction(104);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetMaterialiv(face, pname, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetMaterialfv(JNIEnv *__env, jclass clazz, jint face, jint pname, jlong dataAddress) {
    glGetMaterialfvPROC glGetMaterialfv = (glGetMaterialfvPROC)tlsGetFunction(105);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetMaterialfv(face, pname, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetPixelMapfv(JNIEnv *__env, jclass clazz, jint map, jlong dataAddress) {
    glGetPixelMapfvPROC glGetPixelMapfv = (glGetPixelMapfvPROC)tlsGetFunction(106);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetPixelMapfv(map, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetPixelMapusv(JNIEnv *__env, jclass clazz, jint map, jlong dataAddress) {
    glGetPixelMapusvPROC glGetPixelMapusv = (glGetPixelMapusvPROC)tlsGetFunction(107);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetPixelMapusv(map, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetPixelMapuiv(JNIEnv *__env, jclass clazz, jint map, jlong dataAddress) {
    glGetPixelMapuivPROC glGetPixelMapuiv = (glGetPixelMapuivPROC)tlsGetFunction(108);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetPixelMapuiv(map, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetPolygonStipple(JNIEnv *__env, jclass clazz, jlong patternAddress) {
    glGetPolygonStipplePROC glGetPolygonStipple = (glGetPolygonStipplePROC)tlsGetFunction(110);
    uintptr_t pattern = (uintptr_t)patternAddress;
    UNUSED_PARAM(clazz)
    glGetPolygonStipple(pattern);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetTexEnviv(JNIEnv *__env, jclass clazz, jint env, jint pname, jlong dataAddress) {
    glGetTexEnvivPROC glGetTexEnviv = (glGetTexEnvivPROC)tlsGetFunction(112);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetTexEnviv(env, pname, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetTexEnvfv(JNIEnv *__env, jclass clazz, jint env, jint pname, jlong dataAddress) {
    glGetTexEnvfvPROC glGetTexEnvfv = (glGetTexEnvfvPROC)tlsGetFunction(113);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetTexEnvfv(env, pname, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetTexGeniv(JNIEnv *__env, jclass clazz, jint coord, jint pname, jlong dataAddress) {
    glGetTexGenivPROC glGetTexGeniv = (glGetTexGenivPROC)tlsGetFunction(114);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetTexGeniv(coord, pname, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetTexGenfv(JNIEnv *__env, jclass clazz, jint coord, jint pname, jlong dataAddress) {
    glGetTexGenfvPROC glGetTexGenfv = (glGetTexGenfvPROC)tlsGetFunction(115);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetTexGenfv(coord, pname, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglGetTexGendv(JNIEnv *__env, jclass clazz, jint coord, jint pname, jlong dataAddress) {
    glGetTexGendvPROC glGetTexGendv = (glGetTexGendvPROC)tlsGetFunction(116);
    uintptr_t data = (uintptr_t)dataAddress;
    UNUSED_PARAM(clazz)
    glGetTexGendv(coord, pname, data);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glIndexi(JNIEnv *__env, jclass clazz, jint index) {
    glIndexiPROC glIndexi = (glIndexiPROC)tlsGetFunction(123);
    UNUSED_PARAM(clazz)
    glIndexi(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glIndexub(JNIEnv *__env, jclass clazz, jbyte index) {
    glIndexubPROC glIndexub = (glIndexubPROC)tlsGetFunction(124);
    UNUSED_PARAM(clazz)
    glIndexub((uint8_t)index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glIndexs(JNIEnv *__env, jclass clazz, jshort index) {
    glIndexsPROC glIndexs = (glIndexsPROC)tlsGetFunction(125);
    UNUSED_PARAM(clazz)
    glIndexs(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glIndexf(JNIEnv *__env, jclass clazz, jfloat index) {
    glIndexfPROC glIndexf = (glIndexfPROC)tlsGetFunction(126);
    UNUSED_PARAM(clazz)
    glIndexf(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glIndexd(JNIEnv *__env, jclass clazz, jdouble index) {
    glIndexdPROC glIndexd = (glIndexdPROC)tlsGetFunction(127);
    UNUSED_PARAM(clazz)
    glIndexd(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglIndexiv(JNIEnv *__env, jclass clazz, jlong indexAddress) {
    glIndexivPROC glIndexiv = (glIndexivPROC)tlsGetFunction(128);
    uintptr_t index = (uintptr_t)indexAddress;
    UNUSED_PARAM(clazz)
    glIndexiv(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglIndexubv(JNIEnv *__env, jclass clazz, jlong indexAddress) {
    glIndexubvPROC glIndexubv = (glIndexubvPROC)tlsGetFunction(129);
    uintptr_t index = (uintptr_t)indexAddress;
    UNUSED_PARAM(clazz)
    glIndexubv(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglIndexsv(JNIEnv *__env, jclass clazz, jlong indexAddress) {
    glIndexsvPROC glIndexsv = (glIndexsvPROC)tlsGetFunction(130);
    uintptr_t index = (uintptr_t)indexAddress;
    UNUSED_PARAM(clazz)
    glIndexsv(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglIndexfv(JNIEnv *__env, jclass clazz, jlong indexAddress) {
    glIndexfvPROC glIndexfv = (glIndexfvPROC)tlsGetFunction(131);
    uintptr_t index = (uintptr_t)indexAddress;
    UNUSED_PARAM(clazz)
    glIndexfv(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglIndexdv(JNIEnv *__env, jclass clazz, jlong indexAddress) {
    glIndexdvPROC glIndexdv = (glIndexdvPROC)tlsGetFunction(132);
    uintptr_t index = (uintptr_t)indexAddress;
    UNUSED_PARAM(clazz)
    glIndexdv(index);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glIndexMask(JNIEnv *__env, jclass clazz, jint mask) {
    glIndexMaskPROC glIndexMask = (glIndexMaskPROC)tlsGetFunction(133);
    UNUSED_PARAM(clazz)
    glIndexMask(mask);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglIndexPointer(JNIEnv *__env, jclass clazz, jint type, jint stride, jlong pointerAddress) {
    glIndexPointerPROC glIndexPointer = (glIndexPointerPROC)tlsGetFunction(134);
    uintptr_t pointer = (uintptr_t)pointerAddress;
    UNUSED_PARAM(clazz)
    glIndexPointer(type, stride, pointer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glInitNames(JNIEnv *__env, jclass clazz) {
    glInitNamesPROC glInitNames = (glInitNamesPROC)tlsGetFunction(135);
    UNUSED_PARAM(clazz)
    glInitNames();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglInterleavedArrays(JNIEnv *__env, jclass clazz, jint format, jint stride, jlong pointerAddress) {
    glInterleavedArraysPROC glInterleavedArrays = (glInterleavedArraysPROC)tlsGetFunction(136);
    uintptr_t pointer = (uintptr_t)pointerAddress;
    UNUSED_PARAM(clazz)
    glInterleavedArrays(format, stride, pointer);
}

JNIEXPORT jboolean JNICALL Java_org_lwjgl_opengl_GL11_glIsList(JNIEnv *__env, jclass clazz, jint list) {
    glIsListPROC glIsList = (glIsListPROC)tlsGetFunction(138);
    UNUSED_PARAM(clazz)
    return glIsList(list);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glLightModeli(JNIEnv *__env, jclass clazz, jint pname, jint param) {
    glLightModeliPROC glLightModeli = (glLightModeliPROC)tlsGetFunction(140);
    UNUSED_PARAM(clazz)
    glLightModeli(pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glLightModelf(JNIEnv *__env, jclass clazz, jint pname, jfloat param) {
    glLightModelfPROC glLightModelf = (glLightModelfPROC)tlsGetFunction(141);
    UNUSED_PARAM(clazz)
    glLightModelf(pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglLightModeliv(JNIEnv *__env, jclass clazz, jint pname, jlong paramsAddress) {
    glLightModelivPROC glLightModeliv = (glLightModelivPROC)tlsGetFunction(142);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glLightModeliv(pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglLightModelfv(JNIEnv *__env, jclass clazz, jint pname, jlong paramsAddress) {
    glLightModelfvPROC glLightModelfv = (glLightModelfvPROC)tlsGetFunction(143);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glLightModelfv(pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glLighti(JNIEnv *__env, jclass clazz, jint light, jint pname, jint param) {
    glLightiPROC glLighti = (glLightiPROC)tlsGetFunction(144);
    UNUSED_PARAM(clazz)
    glLighti(light, pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glLightf(JNIEnv *__env, jclass clazz, jint light, jint pname, jfloat param) {
    glLightfPROC glLightf = (glLightfPROC)tlsGetFunction(145);
    UNUSED_PARAM(clazz)
    glLightf(light, pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglLightiv(JNIEnv *__env, jclass clazz, jint light, jint pname, jlong paramsAddress) {
    glLightivPROC glLightiv = (glLightivPROC)tlsGetFunction(146);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glLightiv(light, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglLightfv(JNIEnv *__env, jclass clazz, jint light, jint pname, jlong paramsAddress) {
    glLightfvPROC glLightfv = (glLightfvPROC)tlsGetFunction(147);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glLightfv(light, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glLineStipple(JNIEnv *__env, jclass clazz, jint factor, jshort pattern) {
    glLineStipplePROC glLineStipple = (glLineStipplePROC)tlsGetFunction(148);
    UNUSED_PARAM(clazz)
    glLineStipple(factor, (uint16_t)pattern);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glListBase(JNIEnv *__env, jclass clazz, jint base) {
    glListBasePROC glListBase = (glListBasePROC)tlsGetFunction(150);
    UNUSED_PARAM(clazz)
    glListBase(base);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglLoadMatrixf(JNIEnv *__env, jclass clazz, jlong mAddress) {
    glLoadMatrixfPROC glLoadMatrixf = (glLoadMatrixfPROC)tlsGetFunction(151);
    uintptr_t m = (uintptr_t)mAddress;
    UNUSED_PARAM(clazz)
    glLoadMatrixf(m);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglLoadMatrixd(JNIEnv *__env, jclass clazz, jlong mAddress) {
    glLoadMatrixdPROC glLoadMatrixd = (glLoadMatrixdPROC)tlsGetFunction(152);
    uintptr_t m = (uintptr_t)mAddress;
    UNUSED_PARAM(clazz)
    glLoadMatrixd(m);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glLoadIdentity(JNIEnv *__env, jclass clazz) {
    glLoadIdentityPROC glLoadIdentity = (glLoadIdentityPROC)tlsGetFunction(153);
    UNUSED_PARAM(clazz)
    glLoadIdentity();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glLoadName(JNIEnv *__env, jclass clazz, jint name) {
    glLoadNamePROC glLoadName = (glLoadNamePROC)tlsGetFunction(154);
    UNUSED_PARAM(clazz)
    glLoadName(name);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglMap1f(JNIEnv *__env, jclass clazz, jint target, jfloat u1, jfloat u2, jint stride, jint order, jlong pointsAddress) {
    glMap1fPROC glMap1f = (glMap1fPROC)tlsGetFunction(156);
    uintptr_t points = (uintptr_t)pointsAddress;
    UNUSED_PARAM(clazz)
    glMap1f(target, u1, u2, stride, order, points);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglMap1d(JNIEnv *__env, jclass clazz, jint target, jdouble u1, jdouble u2, jint stride, jint order, jlong pointsAddress) {
    glMap1dPROC glMap1d = (glMap1dPROC)tlsGetFunction(157);
    uintptr_t points = (uintptr_t)pointsAddress;
    UNUSED_PARAM(clazz)
    glMap1d(target, u1, u2, stride, order, points);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglMap2f(JNIEnv *__env, jclass clazz, jint target, jfloat u1, jfloat u2, jint ustride, jint uorder, jfloat v1, jfloat v2, jint vstride, jint vorder, jlong pointsAddress) {
    glMap2fPROC glMap2f = (glMap2fPROC)tlsGetFunction(158);
    uintptr_t points = (uintptr_t)pointsAddress;
    UNUSED_PARAM(clazz)
    glMap2f(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, points);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglMap2d(JNIEnv *__env, jclass clazz, jint target, jdouble u1, jdouble u2, jint ustride, jint uorder, jdouble v1, jdouble v2, jint vstride, jint vorder, jlong pointsAddress) {
    glMap2dPROC glMap2d = (glMap2dPROC)tlsGetFunction(159);
    uintptr_t points = (uintptr_t)pointsAddress;
    UNUSED_PARAM(clazz)
    glMap2d(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, points);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glMapGrid1f(JNIEnv *__env, jclass clazz, jint n, jfloat u1, jfloat u2) {
    glMapGrid1fPROC glMapGrid1f = (glMapGrid1fPROC)tlsGetFunction(160);
    UNUSED_PARAM(clazz)
    glMapGrid1f(n, u1, u2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glMapGrid1d(JNIEnv *__env, jclass clazz, jint n, jdouble u1, jdouble u2) {
    glMapGrid1dPROC glMapGrid1d = (glMapGrid1dPROC)tlsGetFunction(161);
    UNUSED_PARAM(clazz)
    glMapGrid1d(n, u1, u2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glMapGrid2f(JNIEnv *__env, jclass clazz, jint un, jfloat u1, jfloat u2, jint vn, jfloat v1, jfloat v2) {
    glMapGrid2fPROC glMapGrid2f = (glMapGrid2fPROC)tlsGetFunction(162);
    UNUSED_PARAM(clazz)
    glMapGrid2f(un, u1, u2, vn, v1, v2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glMapGrid2d(JNIEnv *__env, jclass clazz, jint un, jdouble u1, jdouble u2, jint vn, jdouble v1, jdouble v2) {
    glMapGrid2dPROC glMapGrid2d = (glMapGrid2dPROC)tlsGetFunction(163);
    UNUSED_PARAM(clazz)
    glMapGrid2d(un, u1, u2, vn, v1, v2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glMateriali(JNIEnv *__env, jclass clazz, jint face, jint pname, jint param) {
    glMaterialiPROC glMateriali = (glMaterialiPROC)tlsGetFunction(164);
    UNUSED_PARAM(clazz)
    glMateriali(face, pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glMaterialf(JNIEnv *__env, jclass clazz, jint face, jint pname, jfloat param) {
    glMaterialfPROC glMaterialf = (glMaterialfPROC)tlsGetFunction(165);
    UNUSED_PARAM(clazz)
    glMaterialf(face, pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglMaterialiv(JNIEnv *__env, jclass clazz, jint face, jint pname, jlong paramsAddress) {
    glMaterialivPROC glMaterialiv = (glMaterialivPROC)tlsGetFunction(166);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glMaterialiv(face, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglMaterialfv(JNIEnv *__env, jclass clazz, jint face, jint pname, jlong paramsAddress) {
    glMaterialfvPROC glMaterialfv = (glMaterialfvPROC)tlsGetFunction(167);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glMaterialfv(face, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glMatrixMode(JNIEnv *__env, jclass clazz, jint mode) {
    glMatrixModePROC glMatrixMode = (glMatrixModePROC)tlsGetFunction(168);
    UNUSED_PARAM(clazz)
    glMatrixMode(mode);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglMultMatrixf(JNIEnv *__env, jclass clazz, jlong mAddress) {
    glMultMatrixfPROC glMultMatrixf = (glMultMatrixfPROC)tlsGetFunction(169);
    uintptr_t m = (uintptr_t)mAddress;
    UNUSED_PARAM(clazz)
    glMultMatrixf(m);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglMultMatrixd(JNIEnv *__env, jclass clazz, jlong mAddress) {
    glMultMatrixdPROC glMultMatrixd = (glMultMatrixdPROC)tlsGetFunction(170);
    uintptr_t m = (uintptr_t)mAddress;
    UNUSED_PARAM(clazz)
    glMultMatrixd(m);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glFrustum(JNIEnv *__env, jclass clazz, jdouble l, jdouble r, jdouble b, jdouble t, jdouble n, jdouble f) {
    glFrustumPROC glFrustum = (glFrustumPROC)tlsGetFunction(171);
    UNUSED_PARAM(clazz)
    glFrustum(l, r, b, t, n, f);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glNewList(JNIEnv *__env, jclass clazz, jint n, jint mode) {
    glNewListPROC glNewList = (glNewListPROC)tlsGetFunction(172);
    UNUSED_PARAM(clazz)
    glNewList(n, mode);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glEndList(JNIEnv *__env, jclass clazz) {
    glEndListPROC glEndList = (glEndListPROC)tlsGetFunction(173);
    UNUSED_PARAM(clazz)
    glEndList();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glNormal3f(JNIEnv *__env, jclass clazz, jfloat nx, jfloat ny, jfloat nz) {
    glNormal3fPROC glNormal3f = (glNormal3fPROC)tlsGetFunction(174);
    UNUSED_PARAM(clazz)
    glNormal3f(nx, ny, nz);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glNormal3b(JNIEnv *__env, jclass clazz, jbyte nx, jbyte ny, jbyte nz) {
    glNormal3bPROC glNormal3b = (glNormal3bPROC)tlsGetFunction(175);
    UNUSED_PARAM(clazz)
    glNormal3b(nx, ny, nz);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glNormal3s(JNIEnv *__env, jclass clazz, jshort nx, jshort ny, jshort nz) {
    glNormal3sPROC glNormal3s = (glNormal3sPROC)tlsGetFunction(176);
    UNUSED_PARAM(clazz)
    glNormal3s(nx, ny, nz);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glNormal3i(JNIEnv *__env, jclass clazz, jint nx, jint ny, jint nz) {
    glNormal3iPROC glNormal3i = (glNormal3iPROC)tlsGetFunction(177);
    UNUSED_PARAM(clazz)
    glNormal3i(nx, ny, nz);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glNormal3d(JNIEnv *__env, jclass clazz, jdouble nx, jdouble ny, jdouble nz) {
    glNormal3dPROC glNormal3d = (glNormal3dPROC)tlsGetFunction(178);
    UNUSED_PARAM(clazz)
    glNormal3d(nx, ny, nz);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglNormal3fv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glNormal3fvPROC glNormal3fv = (glNormal3fvPROC)tlsGetFunction(179);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glNormal3fv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglNormal3bv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glNormal3bvPROC glNormal3bv = (glNormal3bvPROC)tlsGetFunction(180);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glNormal3bv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglNormal3sv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glNormal3svPROC glNormal3sv = (glNormal3svPROC)tlsGetFunction(181);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glNormal3sv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglNormal3iv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glNormal3ivPROC glNormal3iv = (glNormal3ivPROC)tlsGetFunction(182);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glNormal3iv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglNormal3dv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glNormal3dvPROC glNormal3dv = (glNormal3dvPROC)tlsGetFunction(183);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glNormal3dv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglNormalPointer(JNIEnv *__env, jclass clazz, jint type, jint stride, jlong pointerAddress) {
    glNormalPointerPROC glNormalPointer = (glNormalPointerPROC)tlsGetFunction(184);
    uintptr_t pointer = (uintptr_t)pointerAddress;
    UNUSED_PARAM(clazz)
    glNormalPointer(type, stride, pointer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glOrtho(JNIEnv *__env, jclass clazz, jdouble l, jdouble r, jdouble b, jdouble t, jdouble n, jdouble f) {
    glOrthoPROC glOrtho = (glOrthoPROC)tlsGetFunction(185);
    UNUSED_PARAM(clazz)
    glOrtho(l, r, b, t, n, f);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPassThrough(JNIEnv *__env, jclass clazz, jfloat token) {
    glPassThroughPROC glPassThrough = (glPassThroughPROC)tlsGetFunction(186);
    UNUSED_PARAM(clazz)
    glPassThrough(token);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglPixelMapfv(JNIEnv *__env, jclass clazz, jint map, jint size, jlong valuesAddress) {
    glPixelMapfvPROC glPixelMapfv = (glPixelMapfvPROC)tlsGetFunction(187);
    uintptr_t values = (uintptr_t)valuesAddress;
    UNUSED_PARAM(clazz)
    glPixelMapfv(map, size, values);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglPixelMapusv(JNIEnv *__env, jclass clazz, jint map, jint size, jlong valuesAddress) {
    glPixelMapusvPROC glPixelMapusv = (glPixelMapusvPROC)tlsGetFunction(188);
    uintptr_t values = (uintptr_t)valuesAddress;
    UNUSED_PARAM(clazz)
    glPixelMapusv(map, size, values);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglPixelMapuiv(JNIEnv *__env, jclass clazz, jint map, jint size, jlong valuesAddress) {
    glPixelMapuivPROC glPixelMapuiv = (glPixelMapuivPROC)tlsGetFunction(189);
    uintptr_t values = (uintptr_t)valuesAddress;
    UNUSED_PARAM(clazz)
    glPixelMapuiv(map, size, values);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPixelTransferi(JNIEnv *__env, jclass clazz, jint pname, jint param) {
    glPixelTransferiPROC glPixelTransferi = (glPixelTransferiPROC)tlsGetFunction(192);
    UNUSED_PARAM(clazz)
    glPixelTransferi(pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPixelTransferf(JNIEnv *__env, jclass clazz, jint pname, jfloat param) {
    glPixelTransferfPROC glPixelTransferf = (glPixelTransferfPROC)tlsGetFunction(193);
    UNUSED_PARAM(clazz)
    glPixelTransferf(pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPixelZoom(JNIEnv *__env, jclass clazz, jfloat xfactor, jfloat yfactor) {
    glPixelZoomPROC glPixelZoom = (glPixelZoomPROC)tlsGetFunction(194);
    UNUSED_PARAM(clazz)
    glPixelZoom(xfactor, yfactor);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglPolygonStipple(JNIEnv *__env, jclass clazz, jlong patternAddress) {
    glPolygonStipplePROC glPolygonStipple = (glPolygonStipplePROC)tlsGetFunction(198);
    uintptr_t pattern = (uintptr_t)patternAddress;
    UNUSED_PARAM(clazz)
    glPolygonStipple(pattern);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPushAttrib(JNIEnv *__env, jclass clazz, jint mask) {
    glPushAttribPROC glPushAttrib = (glPushAttribPROC)tlsGetFunction(199);
    UNUSED_PARAM(clazz)
    glPushAttrib(mask);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPushClientAttrib(JNIEnv *__env, jclass clazz, jint mask) {
    glPushClientAttribPROC glPushClientAttrib = (glPushClientAttribPROC)tlsGetFunction(200);
    UNUSED_PARAM(clazz)
    glPushClientAttrib(mask);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPopAttrib(JNIEnv *__env, jclass clazz) {
    glPopAttribPROC glPopAttrib = (glPopAttribPROC)tlsGetFunction(201);
    UNUSED_PARAM(clazz)
    glPopAttrib();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPopClientAttrib(JNIEnv *__env, jclass clazz) {
    glPopClientAttribPROC glPopClientAttrib = (glPopClientAttribPROC)tlsGetFunction(202);
    UNUSED_PARAM(clazz)
    glPopClientAttrib();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPopMatrix(JNIEnv *__env, jclass clazz) {
    glPopMatrixPROC glPopMatrix = (glPopMatrixPROC)tlsGetFunction(203);
    UNUSED_PARAM(clazz)
    glPopMatrix();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPopName(JNIEnv *__env, jclass clazz) {
    glPopNamePROC glPopName = (glPopNamePROC)tlsGetFunction(204);
    UNUSED_PARAM(clazz)
    glPopName();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglPrioritizeTextures(JNIEnv *__env, jclass clazz, jint n, jlong texturesAddress, jlong prioritiesAddress) {
    glPrioritizeTexturesPROC glPrioritizeTextures = (glPrioritizeTexturesPROC)tlsGetFunction(205);
    uintptr_t textures = (uintptr_t)texturesAddress;
    uintptr_t priorities = (uintptr_t)prioritiesAddress;
    UNUSED_PARAM(clazz)
    glPrioritizeTextures(n, textures, priorities);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPushMatrix(JNIEnv *__env, jclass clazz) {
    glPushMatrixPROC glPushMatrix = (glPushMatrixPROC)tlsGetFunction(206);
    UNUSED_PARAM(clazz)
    glPushMatrix();
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glPushName(JNIEnv *__env, jclass clazz, jint name) {
    glPushNamePROC glPushName = (glPushNamePROC)tlsGetFunction(207);
    UNUSED_PARAM(clazz)
    glPushName(name);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos2i(JNIEnv *__env, jclass clazz, jint x, jint y) {
    glRasterPos2iPROC glRasterPos2i = (glRasterPos2iPROC)tlsGetFunction(208);
    UNUSED_PARAM(clazz)
    glRasterPos2i(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos2s(JNIEnv *__env, jclass clazz, jshort x, jshort y) {
    glRasterPos2sPROC glRasterPos2s = (glRasterPos2sPROC)tlsGetFunction(209);
    UNUSED_PARAM(clazz)
    glRasterPos2s(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos2f(JNIEnv *__env, jclass clazz, jfloat x, jfloat y) {
    glRasterPos2fPROC glRasterPos2f = (glRasterPos2fPROC)tlsGetFunction(210);
    UNUSED_PARAM(clazz)
    glRasterPos2f(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos2d(JNIEnv *__env, jclass clazz, jdouble x, jdouble y) {
    glRasterPos2dPROC glRasterPos2d = (glRasterPos2dPROC)tlsGetFunction(211);
    UNUSED_PARAM(clazz)
    glRasterPos2d(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos2iv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos2ivPROC glRasterPos2iv = (glRasterPos2ivPROC)tlsGetFunction(212);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos2iv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos2sv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos2svPROC glRasterPos2sv = (glRasterPos2svPROC)tlsGetFunction(213);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos2sv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos2fv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos2fvPROC glRasterPos2fv = (glRasterPos2fvPROC)tlsGetFunction(214);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos2fv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos2dv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos2dvPROC glRasterPos2dv = (glRasterPos2dvPROC)tlsGetFunction(215);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos2dv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos3i(JNIEnv *__env, jclass clazz, jint x, jint y, jint z) {
    glRasterPos3iPROC glRasterPos3i = (glRasterPos3iPROC)tlsGetFunction(216);
    UNUSED_PARAM(clazz)
    glRasterPos3i(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos3s(JNIEnv *__env, jclass clazz, jshort x, jshort y, jshort z) {
    glRasterPos3sPROC glRasterPos3s = (glRasterPos3sPROC)tlsGetFunction(217);
    UNUSED_PARAM(clazz)
    glRasterPos3s(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos3f(JNIEnv *__env, jclass clazz, jfloat x, jfloat y, jfloat z) {
    glRasterPos3fPROC glRasterPos3f = (glRasterPos3fPROC)tlsGetFunction(218);
    UNUSED_PARAM(clazz)
    glRasterPos3f(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos3d(JNIEnv *__env, jclass clazz, jdouble x, jdouble y, jdouble z) {
    glRasterPos3dPROC glRasterPos3d = (glRasterPos3dPROC)tlsGetFunction(219);
    UNUSED_PARAM(clazz)
    glRasterPos3d(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos3iv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos3ivPROC glRasterPos3iv = (glRasterPos3ivPROC)tlsGetFunction(220);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos3iv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos3sv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos3svPROC glRasterPos3sv = (glRasterPos3svPROC)tlsGetFunction(221);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos3sv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos3fv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos3fvPROC glRasterPos3fv = (glRasterPos3fvPROC)tlsGetFunction(222);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos3fv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos3dv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos3dvPROC glRasterPos3dv = (glRasterPos3dvPROC)tlsGetFunction(223);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos3dv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos4i(JNIEnv *__env, jclass clazz, jint x, jint y, jint z, jint w) {
    glRasterPos4iPROC glRasterPos4i = (glRasterPos4iPROC)tlsGetFunction(224);
    UNUSED_PARAM(clazz)
    glRasterPos4i(x, y, z, w);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos4s(JNIEnv *__env, jclass clazz, jshort x, jshort y, jshort z, jshort w) {
    glRasterPos4sPROC glRasterPos4s = (glRasterPos4sPROC)tlsGetFunction(225);
    UNUSED_PARAM(clazz)
    glRasterPos4s(x, y, z, w);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos4f(JNIEnv *__env, jclass clazz, jfloat x, jfloat y, jfloat z, jfloat w) {
    glRasterPos4fPROC glRasterPos4f = (glRasterPos4fPROC)tlsGetFunction(226);
    UNUSED_PARAM(clazz)
    glRasterPos4f(x, y, z, w);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRasterPos4d(JNIEnv *__env, jclass clazz, jdouble x, jdouble y, jdouble z, jdouble w) {
    glRasterPos4dPROC glRasterPos4d = (glRasterPos4dPROC)tlsGetFunction(227);
    UNUSED_PARAM(clazz)
    glRasterPos4d(x, y, z, w);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos4iv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos4ivPROC glRasterPos4iv = (glRasterPos4ivPROC)tlsGetFunction(228);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos4iv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos4sv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos4svPROC glRasterPos4sv = (glRasterPos4svPROC)tlsGetFunction(229);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos4sv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos4fv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos4fvPROC glRasterPos4fv = (glRasterPos4fvPROC)tlsGetFunction(230);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos4fv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRasterPos4dv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glRasterPos4dvPROC glRasterPos4dv = (glRasterPos4dvPROC)tlsGetFunction(231);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glRasterPos4dv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRecti(JNIEnv *__env, jclass clazz, jint x1, jint y1, jint x2, jint y2) {
    glRectiPROC glRecti = (glRectiPROC)tlsGetFunction(234);
    UNUSED_PARAM(clazz)
    glRecti(x1, y1, x2, y2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRects(JNIEnv *__env, jclass clazz, jshort x1, jshort y1, jshort x2, jshort y2) {
    glRectsPROC glRects = (glRectsPROC)tlsGetFunction(235);
    UNUSED_PARAM(clazz)
    glRects(x1, y1, x2, y2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRectf(JNIEnv *__env, jclass clazz, jfloat x1, jfloat y1, jfloat x2, jfloat y2) {
    glRectfPROC glRectf = (glRectfPROC)tlsGetFunction(236);
    UNUSED_PARAM(clazz)
    glRectf(x1, y1, x2, y2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRectd(JNIEnv *__env, jclass clazz, jdouble x1, jdouble y1, jdouble x2, jdouble y2) {
    glRectdPROC glRectd = (glRectdPROC)tlsGetFunction(237);
    UNUSED_PARAM(clazz)
    glRectd(x1, y1, x2, y2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRectiv(JNIEnv *__env, jclass clazz, jlong v1Address, jlong v2Address) {
    glRectivPROC glRectiv = (glRectivPROC)tlsGetFunction(238);
    uintptr_t v1 = (uintptr_t)v1Address;
    uintptr_t v2 = (uintptr_t)v2Address;
    UNUSED_PARAM(clazz)
    glRectiv(v1, v2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRectsv(JNIEnv *__env, jclass clazz, jlong v1Address, jlong v2Address) {
    glRectsvPROC glRectsv = (glRectsvPROC)tlsGetFunction(239);
    uintptr_t v1 = (uintptr_t)v1Address;
    uintptr_t v2 = (uintptr_t)v2Address;
    UNUSED_PARAM(clazz)
    glRectsv(v1, v2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRectfv(JNIEnv *__env, jclass clazz, jlong v1Address, jlong v2Address) {
    glRectfvPROC glRectfv = (glRectfvPROC)tlsGetFunction(240);
    uintptr_t v1 = (uintptr_t)v1Address;
    uintptr_t v2 = (uintptr_t)v2Address;
    UNUSED_PARAM(clazz)
    glRectfv(v1, v2);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglRectdv(JNIEnv *__env, jclass clazz, jlong v1Address, jlong v2Address) {
    glRectdvPROC glRectdv = (glRectdvPROC)tlsGetFunction(241);
    uintptr_t v1 = (uintptr_t)v1Address;
    uintptr_t v2 = (uintptr_t)v2Address;
    UNUSED_PARAM(clazz)
    glRectdv(v1, v2);
}

JNIEXPORT jint JNICALL Java_org_lwjgl_opengl_GL11_glRenderMode(JNIEnv *__env, jclass clazz, jint mode) {
    glRenderModePROC glRenderMode = (glRenderModePROC)tlsGetFunction(242);
    UNUSED_PARAM(clazz)
    return glRenderMode(mode);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRotatef(JNIEnv *__env, jclass clazz, jfloat angle, jfloat x, jfloat y, jfloat z) {
    glRotatefPROC glRotatef = (glRotatefPROC)tlsGetFunction(243);
    UNUSED_PARAM(clazz)
    glRotatef(angle, x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glRotated(JNIEnv *__env, jclass clazz, jdouble angle, jdouble x, jdouble y, jdouble z) {
    glRotatedPROC glRotated = (glRotatedPROC)tlsGetFunction(244);
    UNUSED_PARAM(clazz)
    glRotated(angle, x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glScalef(JNIEnv *__env, jclass clazz, jfloat x, jfloat y, jfloat z) {
    glScalefPROC glScalef = (glScalefPROC)tlsGetFunction(245);
    UNUSED_PARAM(clazz)
    glScalef(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glScaled(JNIEnv *__env, jclass clazz, jdouble x, jdouble y, jdouble z) {
    glScaledPROC glScaled = (glScaledPROC)tlsGetFunction(246);
    UNUSED_PARAM(clazz)
    glScaled(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglSelectBuffer(JNIEnv *__env, jclass clazz, jint size, jlong bufferAddress) {
    glSelectBufferPROC glSelectBuffer = (glSelectBufferPROC)tlsGetFunction(248);
    uintptr_t buffer = (uintptr_t)bufferAddress;
    UNUSED_PARAM(clazz)
    glSelectBuffer(size, buffer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glShadeModel(JNIEnv *__env, jclass clazz, jint mode) {
    glShadeModelPROC glShadeModel = (glShadeModelPROC)tlsGetFunction(249);
    UNUSED_PARAM(clazz)
    glShadeModel(mode);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord1f(JNIEnv *__env, jclass clazz, jfloat s) {
    glTexCoord1fPROC glTexCoord1f = (glTexCoord1fPROC)tlsGetFunction(253);
    UNUSED_PARAM(clazz)
    glTexCoord1f(s);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord1s(JNIEnv *__env, jclass clazz, jshort s) {
    glTexCoord1sPROC glTexCoord1s = (glTexCoord1sPROC)tlsGetFunction(254);
    UNUSED_PARAM(clazz)
    glTexCoord1s(s);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord1i(JNIEnv *__env, jclass clazz, jint s) {
    glTexCoord1iPROC glTexCoord1i = (glTexCoord1iPROC)tlsGetFunction(255);
    UNUSED_PARAM(clazz)
    glTexCoord1i(s);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord1d(JNIEnv *__env, jclass clazz, jdouble s) {
    glTexCoord1dPROC glTexCoord1d = (glTexCoord1dPROC)tlsGetFunction(256);
    UNUSED_PARAM(clazz)
    glTexCoord1d(s);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord1fv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord1fvPROC glTexCoord1fv = (glTexCoord1fvPROC)tlsGetFunction(257);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord1fv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord1sv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord1svPROC glTexCoord1sv = (glTexCoord1svPROC)tlsGetFunction(258);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord1sv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord1iv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord1ivPROC glTexCoord1iv = (glTexCoord1ivPROC)tlsGetFunction(259);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord1iv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord1dv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord1dvPROC glTexCoord1dv = (glTexCoord1dvPROC)tlsGetFunction(260);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord1dv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord2f(JNIEnv *__env, jclass clazz, jfloat s, jfloat t) {
    glTexCoord2fPROC glTexCoord2f = (glTexCoord2fPROC)tlsGetFunction(261);
    UNUSED_PARAM(clazz)
    glTexCoord2f(s, t);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord2s(JNIEnv *__env, jclass clazz, jshort s, jshort t) {
    glTexCoord2sPROC glTexCoord2s = (glTexCoord2sPROC)tlsGetFunction(262);
    UNUSED_PARAM(clazz)
    glTexCoord2s(s, t);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord2i(JNIEnv *__env, jclass clazz, jint s, jint t) {
    glTexCoord2iPROC glTexCoord2i = (glTexCoord2iPROC)tlsGetFunction(263);
    UNUSED_PARAM(clazz)
    glTexCoord2i(s, t);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord2d(JNIEnv *__env, jclass clazz, jdouble s, jdouble t) {
    glTexCoord2dPROC glTexCoord2d = (glTexCoord2dPROC)tlsGetFunction(264);
    UNUSED_PARAM(clazz)
    glTexCoord2d(s, t);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord2fv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord2fvPROC glTexCoord2fv = (glTexCoord2fvPROC)tlsGetFunction(265);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord2fv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord2sv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord2svPROC glTexCoord2sv = (glTexCoord2svPROC)tlsGetFunction(266);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord2sv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord2iv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord2ivPROC glTexCoord2iv = (glTexCoord2ivPROC)tlsGetFunction(267);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord2iv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord2dv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord2dvPROC glTexCoord2dv = (glTexCoord2dvPROC)tlsGetFunction(268);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord2dv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord3f(JNIEnv *__env, jclass clazz, jfloat s, jfloat t, jfloat r) {
    glTexCoord3fPROC glTexCoord3f = (glTexCoord3fPROC)tlsGetFunction(269);
    UNUSED_PARAM(clazz)
    glTexCoord3f(s, t, r);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord3s(JNIEnv *__env, jclass clazz, jshort s, jshort t, jshort r) {
    glTexCoord3sPROC glTexCoord3s = (glTexCoord3sPROC)tlsGetFunction(270);
    UNUSED_PARAM(clazz)
    glTexCoord3s(s, t, r);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord3i(JNIEnv *__env, jclass clazz, jint s, jint t, jint r) {
    glTexCoord3iPROC glTexCoord3i = (glTexCoord3iPROC)tlsGetFunction(271);
    UNUSED_PARAM(clazz)
    glTexCoord3i(s, t, r);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord3d(JNIEnv *__env, jclass clazz, jdouble s, jdouble t, jdouble r) {
    glTexCoord3dPROC glTexCoord3d = (glTexCoord3dPROC)tlsGetFunction(272);
    UNUSED_PARAM(clazz)
    glTexCoord3d(s, t, r);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord3fv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord3fvPROC glTexCoord3fv = (glTexCoord3fvPROC)tlsGetFunction(273);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord3fv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord3sv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord3svPROC glTexCoord3sv = (glTexCoord3svPROC)tlsGetFunction(274);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord3sv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord3iv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord3ivPROC glTexCoord3iv = (glTexCoord3ivPROC)tlsGetFunction(275);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord3iv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord3dv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord3dvPROC glTexCoord3dv = (glTexCoord3dvPROC)tlsGetFunction(276);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord3dv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord4f(JNIEnv *__env, jclass clazz, jfloat s, jfloat t, jfloat r, jfloat q) {
    glTexCoord4fPROC glTexCoord4f = (glTexCoord4fPROC)tlsGetFunction(277);
    UNUSED_PARAM(clazz)
    glTexCoord4f(s, t, r, q);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord4s(JNIEnv *__env, jclass clazz, jshort s, jshort t, jshort r, jshort q) {
    glTexCoord4sPROC glTexCoord4s = (glTexCoord4sPROC)tlsGetFunction(278);
    UNUSED_PARAM(clazz)
    glTexCoord4s(s, t, r, q);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord4i(JNIEnv *__env, jclass clazz, jint s, jint t, jint r, jint q) {
    glTexCoord4iPROC glTexCoord4i = (glTexCoord4iPROC)tlsGetFunction(279);
    UNUSED_PARAM(clazz)
    glTexCoord4i(s, t, r, q);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexCoord4d(JNIEnv *__env, jclass clazz, jdouble s, jdouble t, jdouble r, jdouble q) {
    glTexCoord4dPROC glTexCoord4d = (glTexCoord4dPROC)tlsGetFunction(280);
    UNUSED_PARAM(clazz)
    glTexCoord4d(s, t, r, q);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord4fv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord4fvPROC glTexCoord4fv = (glTexCoord4fvPROC)tlsGetFunction(281);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord4fv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord4sv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord4svPROC glTexCoord4sv = (glTexCoord4svPROC)tlsGetFunction(282);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord4sv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord4iv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord4ivPROC glTexCoord4iv = (glTexCoord4ivPROC)tlsGetFunction(283);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord4iv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoord4dv(JNIEnv *__env, jclass clazz, jlong vAddress) {
    glTexCoord4dvPROC glTexCoord4dv = (glTexCoord4dvPROC)tlsGetFunction(284);
    uintptr_t v = (uintptr_t)vAddress;
    UNUSED_PARAM(clazz)
    glTexCoord4dv(v);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexCoordPointer(JNIEnv *__env, jclass clazz, jint size, jint type, jint stride, jlong pointerAddress) {
    glTexCoordPointerPROC glTexCoordPointer = (glTexCoordPointerPROC)tlsGetFunction(285);
    uintptr_t pointer = (uintptr_t)pointerAddress;
    UNUSED_PARAM(clazz)
    glTexCoordPointer(size, type, stride, pointer);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexEnvi(JNIEnv *__env, jclass clazz, jint target, jint pname, jint param) {
    glTexEnviPROC glTexEnvi = (glTexEnviPROC)tlsGetFunction(286);
    UNUSED_PARAM(clazz)
    glTexEnvi(target, pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexEnviv(JNIEnv *__env, jclass clazz, jint target, jint pname, jlong paramsAddress) {
    glTexEnvivPROC glTexEnviv = (glTexEnvivPROC)tlsGetFunction(287);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glTexEnviv(target, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexEnvf(JNIEnv *__env, jclass clazz, jint target, jint pname, jfloat param) {
    glTexEnvfPROC glTexEnvf = (glTexEnvfPROC)tlsGetFunction(288);
    UNUSED_PARAM(clazz)
    glTexEnvf(target, pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexEnvfv(JNIEnv *__env, jclass clazz, jint target, jint pname, jlong paramsAddress) {
    glTexEnvfvPROC glTexEnvfv = (glTexEnvfvPROC)tlsGetFunction(289);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glTexEnvfv(target, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexGeni(JNIEnv *__env, jclass clazz, jint coord, jint pname, jint param) {
    glTexGeniPROC glTexGeni = (glTexGeniPROC)tlsGetFunction(290);
    UNUSED_PARAM(clazz)
    glTexGeni(coord, pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexGeniv(JNIEnv *__env, jclass clazz, jint coord, jint pname, jlong paramsAddress) {
    glTexGenivPROC glTexGeniv = (glTexGenivPROC)tlsGetFunction(291);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glTexGeniv(coord, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexGenf(JNIEnv *__env, jclass clazz, jint coord, jint pname, jfloat param) {
    glTexGenfPROC glTexGenf = (glTexGenfPROC)tlsGetFunction(292);
    UNUSED_PARAM(clazz)
    glTexGenf(coord, pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexGenfv(JNIEnv *__env, jclass clazz, jint coord, jint pname, jlong paramsAddress) {
    glTexGenfvPROC glTexGenfv = (glTexGenfvPROC)tlsGetFunction(293);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glTexGenfv(coord, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTexGend(JNIEnv *__env, jclass clazz, jint coord, jint pname, jdouble param) {
    glTexGendPROC glTexGend = (glTexGendPROC)tlsGetFunction(294);
    UNUSED_PARAM(clazz)
    glTexGend(coord, pname, param);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglTexGendv(JNIEnv *__env, jclass clazz, jint coord, jint pname, jlong paramsAddress) {
    glTexGendvPROC glTexGendv = (glTexGendvPROC)tlsGetFunction(295);
    uintptr_t params = (uintptr_t)paramsAddress;
    UNUSED_PARAM(clazz)
    glTexGendv(coord, pname, params);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTranslatef(JNIEnv *__env, jclass clazz, jfloat x, jfloat y, jfloat z) {
    glTranslatefPROC glTranslatef = (glTranslatefPROC)tlsGetFunction(308);
    UNUSED_PARAM(clazz)
    glTranslatef(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glTranslated(JNIEnv *__env, jclass clazz, jdouble x, jdouble y, jdouble z) {
    glTranslatedPROC glTranslated = (glTranslatedPROC)tlsGetFunction(309);
    UNUSED_PARAM(clazz)
    glTranslated(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex2f(JNIEnv *__env, jclass clazz, jfloat x, jfloat y) {
    glVertex2fPROC glVertex2f = (glVertex2fPROC)tlsGetFunction(310);
    UNUSED_PARAM(clazz)
    glVertex2f(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex2s(JNIEnv *__env, jclass clazz, jshort x, jshort y) {
    glVertex2sPROC glVertex2s = (glVertex2sPROC)tlsGetFunction(311);
    UNUSED_PARAM(clazz)
    glVertex2s(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex2i(JNIEnv *__env, jclass clazz, jint x, jint y) {
    glVertex2iPROC glVertex2i = (glVertex2iPROC)tlsGetFunction(312);
    UNUSED_PARAM(clazz)
    glVertex2i(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex2d(JNIEnv *__env, jclass clazz, jdouble x, jdouble y) {
    glVertex2dPROC glVertex2d = (glVertex2dPROC)tlsGetFunction(313);
    UNUSED_PARAM(clazz)
    glVertex2d(x, y);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex2fv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex2fvPROC glVertex2fv = (glVertex2fvPROC)tlsGetFunction(314);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex2fv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex2sv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex2svPROC glVertex2sv = (glVertex2svPROC)tlsGetFunction(315);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex2sv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex2iv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex2ivPROC glVertex2iv = (glVertex2ivPROC)tlsGetFunction(316);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex2iv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex2dv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex2dvPROC glVertex2dv = (glVertex2dvPROC)tlsGetFunction(317);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex2dv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex3f(JNIEnv *__env, jclass clazz, jfloat x, jfloat y, jfloat z) {
    glVertex3fPROC glVertex3f = (glVertex3fPROC)tlsGetFunction(318);
    UNUSED_PARAM(clazz)
    glVertex3f(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex3s(JNIEnv *__env, jclass clazz, jshort x, jshort y, jshort z) {
    glVertex3sPROC glVertex3s = (glVertex3sPROC)tlsGetFunction(319);
    UNUSED_PARAM(clazz)
    glVertex3s(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex3i(JNIEnv *__env, jclass clazz, jint x, jint y, jint z) {
    glVertex3iPROC glVertex3i = (glVertex3iPROC)tlsGetFunction(320);
    UNUSED_PARAM(clazz)
    glVertex3i(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex3d(JNIEnv *__env, jclass clazz, jdouble x, jdouble y, jdouble z) {
    glVertex3dPROC glVertex3d = (glVertex3dPROC)tlsGetFunction(321);
    UNUSED_PARAM(clazz)
    glVertex3d(x, y, z);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex3fv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex3fvPROC glVertex3fv = (glVertex3fvPROC)tlsGetFunction(322);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex3fv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex3sv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex3svPROC glVertex3sv = (glVertex3svPROC)tlsGetFunction(323);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex3sv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex3iv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex3ivPROC glVertex3iv = (glVertex3ivPROC)tlsGetFunction(324);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex3iv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex3dv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex3dvPROC glVertex3dv = (glVertex3dvPROC)tlsGetFunction(325);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex3dv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex4f(JNIEnv *__env, jclass clazz, jfloat x, jfloat y, jfloat z, jfloat w) {
    glVertex4fPROC glVertex4f = (glVertex4fPROC)tlsGetFunction(326);
    UNUSED_PARAM(clazz)
    glVertex4f(x, y, z, w);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex4s(JNIEnv *__env, jclass clazz, jshort x, jshort y, jshort z, jshort w) {
    glVertex4sPROC glVertex4s = (glVertex4sPROC)tlsGetFunction(327);
    UNUSED_PARAM(clazz)
    glVertex4s(x, y, z, w);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex4i(JNIEnv *__env, jclass clazz, jint x, jint y, jint z, jint w) {
    glVertex4iPROC glVertex4i = (glVertex4iPROC)tlsGetFunction(328);
    UNUSED_PARAM(clazz)
    glVertex4i(x, y, z, w);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_glVertex4d(JNIEnv *__env, jclass clazz, jdouble x, jdouble y, jdouble z, jdouble w) {
    glVertex4dPROC glVertex4d = (glVertex4dPROC)tlsGetFunction(329);
    UNUSED_PARAM(clazz)
    glVertex4d(x, y, z, w);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex4fv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex4fvPROC glVertex4fv = (glVertex4fvPROC)tlsGetFunction(330);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex4fv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex4sv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex4svPROC glVertex4sv = (glVertex4svPROC)tlsGetFunction(331);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex4sv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex4iv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex4ivPROC glVertex4iv = (glVertex4ivPROC)tlsGetFunction(332);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex4iv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertex4dv(JNIEnv *__env, jclass clazz, jlong coordsAddress) {
    glVertex4dvPROC glVertex4dv = (glVertex4dvPROC)tlsGetFunction(333);
    uintptr_t coords = (uintptr_t)coordsAddress;
    UNUSED_PARAM(clazz)
    glVertex4dv(coords);
}

JNIEXPORT void JNICALL Java_org_lwjgl_opengl_GL11_nglVertexPointer(JNIEnv *__env, jclass clazz, jint size, jint type, jint stride, jlong pointerAddress) {
    glVertexPointerPROC glVertexPointer = (glVertexPointerPROC)tlsGetFunction(334);
    uintptr_t pointer = (uintptr_t)pointerAddress;
    UNUSED_PARAM(clazz)
    glVertexPointer(size, type, stride, pointer);
}

EXTERN_C_EXIT
