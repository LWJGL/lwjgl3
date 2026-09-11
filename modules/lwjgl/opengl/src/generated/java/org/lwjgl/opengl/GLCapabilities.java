/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import java.lang.foreign.*;
import java.util.*;
import java.util.function.IntFunction;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

public final class GLCapabilities {

    static final int ADDRESS_BUFFER_SIZE = 2274;

    // GL11
    public final MemorySegment
        glEnable,
        glDisable,
        glAccum,
        glAlphaFunc,
        glAreTexturesResident,
        glArrayElement,
        glBegin,
        glBindTexture,
        glBitmap,
        glBlendFunc,
        glCallList,
        glCallLists,
        glClear,
        glClearAccum,
        glClearColor,
        glClearDepth,
        glClearIndex,
        glClearStencil,
        glClipPlane,
        glColor3b,
        glColor3s,
        glColor3i,
        glColor3f,
        glColor3d,
        glColor3ub,
        glColor3us,
        glColor3ui,
        glColor3bv,
        glColor3sv,
        glColor3iv,
        glColor3fv,
        glColor3dv,
        glColor3ubv,
        glColor3usv,
        glColor3uiv,
        glColor4b,
        glColor4s,
        glColor4i,
        glColor4f,
        glColor4d,
        glColor4ub,
        glColor4us,
        glColor4ui,
        glColor4bv,
        glColor4sv,
        glColor4iv,
        glColor4fv,
        glColor4dv,
        glColor4ubv,
        glColor4usv,
        glColor4uiv,
        glColorMask,
        glColorMaterial,
        glColorPointer,
        glCopyPixels,
        glCullFace,
        glDeleteLists,
        glDepthFunc,
        glDepthMask,
        glDepthRange,
        glDisableClientState,
        glDrawArrays,
        glDrawBuffer,
        glDrawElements,
        glDrawPixels,
        glEdgeFlag,
        glEdgeFlagv,
        glEdgeFlagPointer,
        glEnableClientState,
        glEnd,
        glEvalCoord1f,
        glEvalCoord1fv,
        glEvalCoord1d,
        glEvalCoord1dv,
        glEvalCoord2f,
        glEvalCoord2fv,
        glEvalCoord2d,
        glEvalCoord2dv,
        glEvalMesh1,
        glEvalMesh2,
        glEvalPoint1,
        glEvalPoint2,
        glFeedbackBuffer,
        glFinish,
        glFlush,
        glFogi,
        glFogiv,
        glFogf,
        glFogfv,
        glFrontFace,
        glGenLists,
        glGenTextures,
        glDeleteTextures,
        glGetClipPlane,
        glGetBooleanv,
        glGetFloatv,
        glGetIntegerv,
        glGetDoublev,
        glGetError,
        glGetLightiv,
        glGetLightfv,
        glGetMapiv,
        glGetMapfv,
        glGetMapdv,
        glGetMaterialiv,
        glGetMaterialfv,
        glGetPixelMapfv,
        glGetPixelMapusv,
        glGetPixelMapuiv,
        glGetPointerv,
        glGetPolygonStipple,
        glGetString,
        glGetTexEnviv,
        glGetTexEnvfv,
        glGetTexGeniv,
        glGetTexGenfv,
        glGetTexGendv,
        glGetTexImage,
        glGetTexLevelParameteriv,
        glGetTexLevelParameterfv,
        glGetTexParameteriv,
        glGetTexParameterfv,
        glHint,
        glIndexi,
        glIndexub,
        glIndexs,
        glIndexf,
        glIndexd,
        glIndexiv,
        glIndexubv,
        glIndexsv,
        glIndexfv,
        glIndexdv,
        glIndexMask,
        glIndexPointer,
        glInitNames,
        glInterleavedArrays,
        glIsEnabled,
        glIsList,
        glIsTexture,
        glLightModeli,
        glLightModelf,
        glLightModeliv,
        glLightModelfv,
        glLighti,
        glLightf,
        glLightiv,
        glLightfv,
        glLineStipple,
        glLineWidth,
        glListBase,
        glLoadMatrixf,
        glLoadMatrixd,
        glLoadIdentity,
        glLoadName,
        glLogicOp,
        glMap1f,
        glMap1d,
        glMap2f,
        glMap2d,
        glMapGrid1f,
        glMapGrid1d,
        glMapGrid2f,
        glMapGrid2d,
        glMateriali,
        glMaterialf,
        glMaterialiv,
        glMaterialfv,
        glMatrixMode,
        glMultMatrixf,
        glMultMatrixd,
        glFrustum,
        glNewList,
        glEndList,
        glNormal3f,
        glNormal3b,
        glNormal3s,
        glNormal3i,
        glNormal3d,
        glNormal3fv,
        glNormal3bv,
        glNormal3sv,
        glNormal3iv,
        glNormal3dv,
        glNormalPointer,
        glOrtho,
        glPassThrough,
        glPixelMapfv,
        glPixelMapusv,
        glPixelMapuiv,
        glPixelStorei,
        glPixelStoref,
        glPixelTransferi,
        glPixelTransferf,
        glPixelZoom,
        glPointSize,
        glPolygonMode,
        glPolygonOffset,
        glPolygonStipple,
        glPushAttrib,
        glPushClientAttrib,
        glPopAttrib,
        glPopClientAttrib,
        glPopMatrix,
        glPopName,
        glPrioritizeTextures,
        glPushMatrix,
        glPushName,
        glRasterPos2i,
        glRasterPos2s,
        glRasterPos2f,
        glRasterPos2d,
        glRasterPos2iv,
        glRasterPos2sv,
        glRasterPos2fv,
        glRasterPos2dv,
        glRasterPos3i,
        glRasterPos3s,
        glRasterPos3f,
        glRasterPos3d,
        glRasterPos3iv,
        glRasterPos3sv,
        glRasterPos3fv,
        glRasterPos3dv,
        glRasterPos4i,
        glRasterPos4s,
        glRasterPos4f,
        glRasterPos4d,
        glRasterPos4iv,
        glRasterPos4sv,
        glRasterPos4fv,
        glRasterPos4dv,
        glReadBuffer,
        glReadPixels,
        glRecti,
        glRects,
        glRectf,
        glRectd,
        glRectiv,
        glRectsv,
        glRectfv,
        glRectdv,
        glRenderMode,
        glRotatef,
        glRotated,
        glScalef,
        glScaled,
        glScissor,
        glSelectBuffer,
        glShadeModel,
        glStencilFunc,
        glStencilMask,
        glStencilOp,
        glTexCoord1f,
        glTexCoord1s,
        glTexCoord1i,
        glTexCoord1d,
        glTexCoord1fv,
        glTexCoord1sv,
        glTexCoord1iv,
        glTexCoord1dv,
        glTexCoord2f,
        glTexCoord2s,
        glTexCoord2i,
        glTexCoord2d,
        glTexCoord2fv,
        glTexCoord2sv,
        glTexCoord2iv,
        glTexCoord2dv,
        glTexCoord3f,
        glTexCoord3s,
        glTexCoord3i,
        glTexCoord3d,
        glTexCoord3fv,
        glTexCoord3sv,
        glTexCoord3iv,
        glTexCoord3dv,
        glTexCoord4f,
        glTexCoord4s,
        glTexCoord4i,
        glTexCoord4d,
        glTexCoord4fv,
        glTexCoord4sv,
        glTexCoord4iv,
        glTexCoord4dv,
        glTexCoordPointer,
        glTexEnvi,
        glTexEnviv,
        glTexEnvf,
        glTexEnvfv,
        glTexGeni,
        glTexGeniv,
        glTexGenf,
        glTexGenfv,
        glTexGend,
        glTexGendv,
        glTexImage1D,
        glTexImage2D,
        glCopyTexImage1D,
        glCopyTexImage2D,
        glCopyTexSubImage1D,
        glCopyTexSubImage2D,
        glTexParameteri,
        glTexParameteriv,
        glTexParameterf,
        glTexParameterfv,
        glTexSubImage1D,
        glTexSubImage2D,
        glTranslatef,
        glTranslated,
        glVertex2f,
        glVertex2s,
        glVertex2i,
        glVertex2d,
        glVertex2fv,
        glVertex2sv,
        glVertex2iv,
        glVertex2dv,
        glVertex3f,
        glVertex3s,
        glVertex3i,
        glVertex3d,
        glVertex3fv,
        glVertex3sv,
        glVertex3iv,
        glVertex3dv,
        glVertex4f,
        glVertex4s,
        glVertex4i,
        glVertex4d,
        glVertex4fv,
        glVertex4sv,
        glVertex4iv,
        glVertex4dv,
        glVertexPointer,
        glViewport;

    // GL12
    public final MemorySegment
        glTexImage3D,
        glTexSubImage3D,
        glCopyTexSubImage3D,
        glDrawRangeElements;

    // GL13
    public final MemorySegment
        glCompressedTexImage3D,
        glCompressedTexImage2D,
        glCompressedTexImage1D,
        glCompressedTexSubImage3D,
        glCompressedTexSubImage2D,
        glCompressedTexSubImage1D,
        glGetCompressedTexImage,
        glSampleCoverage,
        glActiveTexture,
        glClientActiveTexture,
        glMultiTexCoord1f,
        glMultiTexCoord1s,
        glMultiTexCoord1i,
        glMultiTexCoord1d,
        glMultiTexCoord1fv,
        glMultiTexCoord1sv,
        glMultiTexCoord1iv,
        glMultiTexCoord1dv,
        glMultiTexCoord2f,
        glMultiTexCoord2s,
        glMultiTexCoord2i,
        glMultiTexCoord2d,
        glMultiTexCoord2fv,
        glMultiTexCoord2sv,
        glMultiTexCoord2iv,
        glMultiTexCoord2dv,
        glMultiTexCoord3f,
        glMultiTexCoord3s,
        glMultiTexCoord3i,
        glMultiTexCoord3d,
        glMultiTexCoord3fv,
        glMultiTexCoord3sv,
        glMultiTexCoord3iv,
        glMultiTexCoord3dv,
        glMultiTexCoord4f,
        glMultiTexCoord4s,
        glMultiTexCoord4i,
        glMultiTexCoord4d,
        glMultiTexCoord4fv,
        glMultiTexCoord4sv,
        glMultiTexCoord4iv,
        glMultiTexCoord4dv,
        glLoadTransposeMatrixf,
        glLoadTransposeMatrixd,
        glMultTransposeMatrixf,
        glMultTransposeMatrixd;

    // GL14
    public final MemorySegment
        glBlendColor,
        glBlendEquation,
        glFogCoordf,
        glFogCoordd,
        glFogCoordfv,
        glFogCoorddv,
        glFogCoordPointer,
        glMultiDrawArrays,
        glMultiDrawElements,
        glPointParameterf,
        glPointParameteri,
        glPointParameterfv,
        glPointParameteriv,
        glSecondaryColor3b,
        glSecondaryColor3s,
        glSecondaryColor3i,
        glSecondaryColor3f,
        glSecondaryColor3d,
        glSecondaryColor3ub,
        glSecondaryColor3us,
        glSecondaryColor3ui,
        glSecondaryColor3bv,
        glSecondaryColor3sv,
        glSecondaryColor3iv,
        glSecondaryColor3fv,
        glSecondaryColor3dv,
        glSecondaryColor3ubv,
        glSecondaryColor3usv,
        glSecondaryColor3uiv,
        glSecondaryColorPointer,
        glBlendFuncSeparate,
        glWindowPos2i,
        glWindowPos2s,
        glWindowPos2f,
        glWindowPos2d,
        glWindowPos2iv,
        glWindowPos2sv,
        glWindowPos2fv,
        glWindowPos2dv,
        glWindowPos3i,
        glWindowPos3s,
        glWindowPos3f,
        glWindowPos3d,
        glWindowPos3iv,
        glWindowPos3sv,
        glWindowPos3fv,
        glWindowPos3dv;

    // GL15
    public final MemorySegment
        glBindBuffer,
        glDeleteBuffers,
        glGenBuffers,
        glIsBuffer,
        glBufferData,
        glBufferSubData,
        glGetBufferSubData,
        glMapBuffer,
        glUnmapBuffer,
        glGetBufferParameteriv,
        glGetBufferPointerv,
        glGenQueries,
        glDeleteQueries,
        glIsQuery,
        glBeginQuery,
        glEndQuery,
        glGetQueryiv,
        glGetQueryObjectiv,
        glGetQueryObjectuiv;

    // GL20
    public final MemorySegment
        glCreateProgram,
        glDeleteProgram,
        glIsProgram,
        glCreateShader,
        glDeleteShader,
        glIsShader,
        glAttachShader,
        glDetachShader,
        glShaderSource,
        glCompileShader,
        glLinkProgram,
        glUseProgram,
        glValidateProgram,
        glUniform1f,
        glUniform2f,
        glUniform3f,
        glUniform4f,
        glUniform1i,
        glUniform2i,
        glUniform3i,
        glUniform4i,
        glUniform1fv,
        glUniform2fv,
        glUniform3fv,
        glUniform4fv,
        glUniform1iv,
        glUniform2iv,
        glUniform3iv,
        glUniform4iv,
        glUniformMatrix2fv,
        glUniformMatrix3fv,
        glUniformMatrix4fv,
        glGetShaderiv,
        glGetProgramiv,
        glGetShaderInfoLog,
        glGetProgramInfoLog,
        glGetAttachedShaders,
        glGetUniformLocation,
        glGetActiveUniform,
        glGetUniformfv,
        glGetUniformiv,
        glGetShaderSource,
        glVertexAttrib1f,
        glVertexAttrib1s,
        glVertexAttrib1d,
        glVertexAttrib2f,
        glVertexAttrib2s,
        glVertexAttrib2d,
        glVertexAttrib3f,
        glVertexAttrib3s,
        glVertexAttrib3d,
        glVertexAttrib4f,
        glVertexAttrib4s,
        glVertexAttrib4d,
        glVertexAttrib4Nub,
        glVertexAttrib1fv,
        glVertexAttrib1sv,
        glVertexAttrib1dv,
        glVertexAttrib2fv,
        glVertexAttrib2sv,
        glVertexAttrib2dv,
        glVertexAttrib3fv,
        glVertexAttrib3sv,
        glVertexAttrib3dv,
        glVertexAttrib4fv,
        glVertexAttrib4sv,
        glVertexAttrib4dv,
        glVertexAttrib4iv,
        glVertexAttrib4bv,
        glVertexAttrib4ubv,
        glVertexAttrib4usv,
        glVertexAttrib4uiv,
        glVertexAttrib4Nbv,
        glVertexAttrib4Nsv,
        glVertexAttrib4Niv,
        glVertexAttrib4Nubv,
        glVertexAttrib4Nusv,
        glVertexAttrib4Nuiv,
        glVertexAttribPointer,
        glEnableVertexAttribArray,
        glDisableVertexAttribArray,
        glBindAttribLocation,
        glGetActiveAttrib,
        glGetAttribLocation,
        glGetVertexAttribiv,
        glGetVertexAttribfv,
        glGetVertexAttribdv,
        glGetVertexAttribPointerv,
        glDrawBuffers,
        glBlendEquationSeparate,
        glStencilOpSeparate,
        glStencilFuncSeparate,
        glStencilMaskSeparate;

    // GL21
    public final MemorySegment
        glUniformMatrix2x3fv,
        glUniformMatrix3x2fv,
        glUniformMatrix2x4fv,
        glUniformMatrix4x2fv,
        glUniformMatrix3x4fv,
        glUniformMatrix4x3fv;

    // GL30
    public final MemorySegment
        glGetStringi,
        glClearBufferiv,
        glClearBufferuiv,
        glClearBufferfv,
        glClearBufferfi,
        glVertexAttribI1i,
        glVertexAttribI2i,
        glVertexAttribI3i,
        glVertexAttribI4i,
        glVertexAttribI1ui,
        glVertexAttribI2ui,
        glVertexAttribI3ui,
        glVertexAttribI4ui,
        glVertexAttribI1iv,
        glVertexAttribI2iv,
        glVertexAttribI3iv,
        glVertexAttribI4iv,
        glVertexAttribI1uiv,
        glVertexAttribI2uiv,
        glVertexAttribI3uiv,
        glVertexAttribI4uiv,
        glVertexAttribI4bv,
        glVertexAttribI4sv,
        glVertexAttribI4ubv,
        glVertexAttribI4usv,
        glVertexAttribIPointer,
        glGetVertexAttribIiv,
        glGetVertexAttribIuiv,
        glUniform1ui,
        glUniform2ui,
        glUniform3ui,
        glUniform4ui,
        glUniform1uiv,
        glUniform2uiv,
        glUniform3uiv,
        glUniform4uiv,
        glGetUniformuiv,
        glBindFragDataLocation,
        glGetFragDataLocation,
        glBeginConditionalRender,
        glEndConditionalRender,
        glMapBufferRange,
        glFlushMappedBufferRange,
        glClampColor,
        glIsRenderbuffer,
        glBindRenderbuffer,
        glDeleteRenderbuffers,
        glGenRenderbuffers,
        glRenderbufferStorage,
        glRenderbufferStorageMultisample,
        glGetRenderbufferParameteriv,
        glIsFramebuffer,
        glBindFramebuffer,
        glDeleteFramebuffers,
        glGenFramebuffers,
        glCheckFramebufferStatus,
        glFramebufferTexture1D,
        glFramebufferTexture2D,
        glFramebufferTexture3D,
        glFramebufferTextureLayer,
        glFramebufferRenderbuffer,
        glGetFramebufferAttachmentParameteriv,
        glBlitFramebuffer,
        glGenerateMipmap,
        glTexParameterIiv,
        glTexParameterIuiv,
        glGetTexParameterIiv,
        glGetTexParameterIuiv,
        glColorMaski,
        glGetBooleani_v,
        glGetIntegeri_v,
        glEnablei,
        glDisablei,
        glIsEnabledi,
        glBindBufferRange,
        glBindBufferBase,
        glBeginTransformFeedback,
        glEndTransformFeedback,
        glTransformFeedbackVaryings,
        glGetTransformFeedbackVarying,
        glBindVertexArray,
        glDeleteVertexArrays,
        glGenVertexArrays,
        glIsVertexArray;

    // GL31
    public final MemorySegment
        glDrawArraysInstanced,
        glDrawElementsInstanced,
        glCopyBufferSubData,
        glPrimitiveRestartIndex,
        glTexBuffer,
        glGetUniformIndices,
        glGetActiveUniformsiv,
        glGetActiveUniformName,
        glGetUniformBlockIndex,
        glGetActiveUniformBlockiv,
        glGetActiveUniformBlockName,
        glUniformBlockBinding;

    // GL32
    public final MemorySegment
        glGetBufferParameteri64v,
        glDrawElementsBaseVertex,
        glDrawRangeElementsBaseVertex,
        glDrawElementsInstancedBaseVertex,
        glMultiDrawElementsBaseVertex,
        glProvokingVertex,
        glTexImage2DMultisample,
        glTexImage3DMultisample,
        glGetMultisamplefv,
        glSampleMaski,
        glFramebufferTexture,
        glFenceSync,
        glIsSync,
        glDeleteSync,
        glClientWaitSync,
        glWaitSync,
        glGetInteger64v,
        glGetInteger64i_v,
        glGetSynciv;

    // GL33
    public final MemorySegment
        glBindFragDataLocationIndexed,
        glGetFragDataIndex,
        glGenSamplers,
        glDeleteSamplers,
        glIsSampler,
        glBindSampler,
        glSamplerParameteri,
        glSamplerParameterf,
        glSamplerParameteriv,
        glSamplerParameterfv,
        glSamplerParameterIiv,
        glSamplerParameterIuiv,
        glGetSamplerParameteriv,
        glGetSamplerParameterfv,
        glGetSamplerParameterIiv,
        glGetSamplerParameterIuiv,
        glQueryCounter,
        glGetQueryObjecti64v,
        glGetQueryObjectui64v,
        glVertexAttribDivisor,
        glVertexP2ui,
        glVertexP3ui,
        glVertexP4ui,
        glVertexP2uiv,
        glVertexP3uiv,
        glVertexP4uiv,
        glTexCoordP1ui,
        glTexCoordP2ui,
        glTexCoordP3ui,
        glTexCoordP4ui,
        glTexCoordP1uiv,
        glTexCoordP2uiv,
        glTexCoordP3uiv,
        glTexCoordP4uiv,
        glMultiTexCoordP1ui,
        glMultiTexCoordP2ui,
        glMultiTexCoordP3ui,
        glMultiTexCoordP4ui,
        glMultiTexCoordP1uiv,
        glMultiTexCoordP2uiv,
        glMultiTexCoordP3uiv,
        glMultiTexCoordP4uiv,
        glNormalP3ui,
        glNormalP3uiv,
        glColorP3ui,
        glColorP4ui,
        glColorP3uiv,
        glColorP4uiv,
        glSecondaryColorP3ui,
        glSecondaryColorP3uiv,
        glVertexAttribP1ui,
        glVertexAttribP2ui,
        glVertexAttribP3ui,
        glVertexAttribP4ui,
        glVertexAttribP1uiv,
        glVertexAttribP2uiv,
        glVertexAttribP3uiv,
        glVertexAttribP4uiv;

    // GL40
    public final MemorySegment
        glBlendEquationi,
        glBlendEquationSeparatei,
        glBlendFunci,
        glBlendFuncSeparatei,
        glDrawArraysIndirect,
        glDrawElementsIndirect,
        glUniform1d,
        glUniform2d,
        glUniform3d,
        glUniform4d,
        glUniform1dv,
        glUniform2dv,
        glUniform3dv,
        glUniform4dv,
        glUniformMatrix2dv,
        glUniformMatrix3dv,
        glUniformMatrix4dv,
        glUniformMatrix2x3dv,
        glUniformMatrix2x4dv,
        glUniformMatrix3x2dv,
        glUniformMatrix3x4dv,
        glUniformMatrix4x2dv,
        glUniformMatrix4x3dv,
        glGetUniformdv,
        glMinSampleShading,
        glGetSubroutineUniformLocation,
        glGetSubroutineIndex,
        glGetActiveSubroutineUniformiv,
        glGetActiveSubroutineUniformName,
        glGetActiveSubroutineName,
        glUniformSubroutinesuiv,
        glGetUniformSubroutineuiv,
        glGetProgramStageiv,
        glPatchParameteri,
        glPatchParameterfv,
        glBindTransformFeedback,
        glDeleteTransformFeedbacks,
        glGenTransformFeedbacks,
        glIsTransformFeedback,
        glPauseTransformFeedback,
        glResumeTransformFeedback,
        glDrawTransformFeedback,
        glDrawTransformFeedbackStream,
        glBeginQueryIndexed,
        glEndQueryIndexed,
        glGetQueryIndexediv;

    // GL41
    public final MemorySegment
        glReleaseShaderCompiler,
        glShaderBinary,
        glGetShaderPrecisionFormat,
        glDepthRangef,
        glClearDepthf,
        glGetProgramBinary,
        glProgramBinary,
        glProgramParameteri,
        glUseProgramStages,
        glActiveShaderProgram,
        glCreateShaderProgramv,
        glBindProgramPipeline,
        glDeleteProgramPipelines,
        glGenProgramPipelines,
        glIsProgramPipeline,
        glGetProgramPipelineiv,
        glProgramUniform1i,
        glProgramUniform2i,
        glProgramUniform3i,
        glProgramUniform4i,
        glProgramUniform1ui,
        glProgramUniform2ui,
        glProgramUniform3ui,
        glProgramUniform4ui,
        glProgramUniform1f,
        glProgramUniform2f,
        glProgramUniform3f,
        glProgramUniform4f,
        glProgramUniform1d,
        glProgramUniform2d,
        glProgramUniform3d,
        glProgramUniform4d,
        glProgramUniform1iv,
        glProgramUniform2iv,
        glProgramUniform3iv,
        glProgramUniform4iv,
        glProgramUniform1uiv,
        glProgramUniform2uiv,
        glProgramUniform3uiv,
        glProgramUniform4uiv,
        glProgramUniform1fv,
        glProgramUniform2fv,
        glProgramUniform3fv,
        glProgramUniform4fv,
        glProgramUniform1dv,
        glProgramUniform2dv,
        glProgramUniform3dv,
        glProgramUniform4dv,
        glProgramUniformMatrix2fv,
        glProgramUniformMatrix3fv,
        glProgramUniformMatrix4fv,
        glProgramUniformMatrix2dv,
        glProgramUniformMatrix3dv,
        glProgramUniformMatrix4dv,
        glProgramUniformMatrix2x3fv,
        glProgramUniformMatrix3x2fv,
        glProgramUniformMatrix2x4fv,
        glProgramUniformMatrix4x2fv,
        glProgramUniformMatrix3x4fv,
        glProgramUniformMatrix4x3fv,
        glProgramUniformMatrix2x3dv,
        glProgramUniformMatrix3x2dv,
        glProgramUniformMatrix2x4dv,
        glProgramUniformMatrix4x2dv,
        glProgramUniformMatrix3x4dv,
        glProgramUniformMatrix4x3dv,
        glValidateProgramPipeline,
        glGetProgramPipelineInfoLog,
        glVertexAttribL1d,
        glVertexAttribL2d,
        glVertexAttribL3d,
        glVertexAttribL4d,
        glVertexAttribL1dv,
        glVertexAttribL2dv,
        glVertexAttribL3dv,
        glVertexAttribL4dv,
        glVertexAttribLPointer,
        glGetVertexAttribLdv,
        glViewportArrayv,
        glViewportIndexedf,
        glViewportIndexedfv,
        glScissorArrayv,
        glScissorIndexed,
        glScissorIndexedv,
        glDepthRangeArrayv,
        glDepthRangeIndexed,
        glGetFloati_v,
        glGetDoublei_v;

    // GL42
    public final MemorySegment
        glGetActiveAtomicCounterBufferiv,
        glTexStorage1D,
        glTexStorage2D,
        glTexStorage3D,
        glDrawTransformFeedbackInstanced,
        glDrawTransformFeedbackStreamInstanced,
        glDrawArraysInstancedBaseInstance,
        glDrawElementsInstancedBaseInstance,
        glDrawElementsInstancedBaseVertexBaseInstance,
        glBindImageTexture,
        glMemoryBarrier,
        glGetInternalformativ;

    // GL43
    public final MemorySegment
        glClearBufferData,
        glClearBufferSubData,
        glDispatchCompute,
        glDispatchComputeIndirect,
        glCopyImageSubData,
        glDebugMessageControl,
        glDebugMessageInsert,
        glDebugMessageCallback,
        glGetDebugMessageLog,
        glPushDebugGroup,
        glPopDebugGroup,
        glObjectLabel,
        glGetObjectLabel,
        glObjectPtrLabel,
        glGetObjectPtrLabel,
        glFramebufferParameteri,
        glGetFramebufferParameteriv,
        glGetInternalformati64v,
        glInvalidateTexSubImage,
        glInvalidateTexImage,
        glInvalidateBufferSubData,
        glInvalidateBufferData,
        glInvalidateFramebuffer,
        glInvalidateSubFramebuffer,
        glMultiDrawArraysIndirect,
        glMultiDrawElementsIndirect,
        glGetProgramInterfaceiv,
        glGetProgramResourceIndex,
        glGetProgramResourceName,
        glGetProgramResourceiv,
        glGetProgramResourceLocation,
        glGetProgramResourceLocationIndex,
        glShaderStorageBlockBinding,
        glTexBufferRange,
        glTexStorage2DMultisample,
        glTexStorage3DMultisample,
        glTextureView,
        glBindVertexBuffer,
        glVertexAttribFormat,
        glVertexAttribIFormat,
        glVertexAttribLFormat,
        glVertexAttribBinding,
        glVertexBindingDivisor;

    // GL44
    public final MemorySegment
        glBufferStorage,
        glClearTexSubImage,
        glClearTexImage,
        glBindBuffersBase,
        glBindBuffersRange,
        glBindTextures,
        glBindSamplers,
        glBindImageTextures,
        glBindVertexBuffers;

    // GL45
    public final MemorySegment
        glClipControl,
        glCreateTransformFeedbacks,
        glTransformFeedbackBufferBase,
        glTransformFeedbackBufferRange,
        glGetTransformFeedbackiv,
        glGetTransformFeedbacki_v,
        glGetTransformFeedbacki64_v,
        glCreateBuffers,
        glNamedBufferStorage,
        glNamedBufferData,
        glNamedBufferSubData,
        glCopyNamedBufferSubData,
        glClearNamedBufferData,
        glClearNamedBufferSubData,
        glMapNamedBuffer,
        glMapNamedBufferRange,
        glUnmapNamedBuffer,
        glFlushMappedNamedBufferRange,
        glGetNamedBufferParameteriv,
        glGetNamedBufferParameteri64v,
        glGetNamedBufferPointerv,
        glGetNamedBufferSubData,
        glCreateFramebuffers,
        glNamedFramebufferRenderbuffer,
        glNamedFramebufferParameteri,
        glNamedFramebufferTexture,
        glNamedFramebufferTextureLayer,
        glNamedFramebufferDrawBuffer,
        glNamedFramebufferDrawBuffers,
        glNamedFramebufferReadBuffer,
        glInvalidateNamedFramebufferData,
        glInvalidateNamedFramebufferSubData,
        glClearNamedFramebufferiv,
        glClearNamedFramebufferuiv,
        glClearNamedFramebufferfv,
        glClearNamedFramebufferfi,
        glBlitNamedFramebuffer,
        glCheckNamedFramebufferStatus,
        glGetNamedFramebufferParameteriv,
        glGetNamedFramebufferAttachmentParameteriv,
        glCreateRenderbuffers,
        glNamedRenderbufferStorage,
        glNamedRenderbufferStorageMultisample,
        glGetNamedRenderbufferParameteriv,
        glCreateTextures,
        glTextureBuffer,
        glTextureBufferRange,
        glTextureStorage1D,
        glTextureStorage2D,
        glTextureStorage3D,
        glTextureStorage2DMultisample,
        glTextureStorage3DMultisample,
        glTextureSubImage1D,
        glTextureSubImage2D,
        glTextureSubImage3D,
        glCompressedTextureSubImage1D,
        glCompressedTextureSubImage2D,
        glCompressedTextureSubImage3D,
        glCopyTextureSubImage1D,
        glCopyTextureSubImage2D,
        glCopyTextureSubImage3D,
        glTextureParameterf,
        glTextureParameterfv,
        glTextureParameteri,
        glTextureParameterIiv,
        glTextureParameterIuiv,
        glTextureParameteriv,
        glGenerateTextureMipmap,
        glBindTextureUnit,
        glGetTextureImage,
        glGetCompressedTextureImage,
        glGetTextureLevelParameterfv,
        glGetTextureLevelParameteriv,
        glGetTextureParameterfv,
        glGetTextureParameterIiv,
        glGetTextureParameterIuiv,
        glGetTextureParameteriv,
        glCreateVertexArrays,
        glDisableVertexArrayAttrib,
        glEnableVertexArrayAttrib,
        glVertexArrayElementBuffer,
        glVertexArrayVertexBuffer,
        glVertexArrayVertexBuffers,
        glVertexArrayAttribFormat,
        glVertexArrayAttribIFormat,
        glVertexArrayAttribLFormat,
        glVertexArrayAttribBinding,
        glVertexArrayBindingDivisor,
        glGetVertexArrayiv,
        glGetVertexArrayIndexediv,
        glGetVertexArrayIndexed64iv,
        glCreateSamplers,
        glCreateProgramPipelines,
        glCreateQueries,
        glGetQueryBufferObjectiv,
        glGetQueryBufferObjectuiv,
        glGetQueryBufferObjecti64v,
        glGetQueryBufferObjectui64v,
        glMemoryBarrierByRegion,
        glGetTextureSubImage,
        glGetCompressedTextureSubImage,
        glTextureBarrier,
        glGetGraphicsResetStatus,
        glGetnMapdv,
        glGetnMapfv,
        glGetnMapiv,
        glGetnPixelMapfv,
        glGetnPixelMapuiv,
        glGetnPixelMapusv,
        glGetnPolygonStipple,
        glGetnTexImage,
        glReadnPixels,
        glGetnColorTable,
        glGetnConvolutionFilter,
        glGetnSeparableFilter,
        glGetnHistogram,
        glGetnMinmax,
        glGetnCompressedTexImage,
        glGetnUniformfv,
        glGetnUniformdv,
        glGetnUniformiv,
        glGetnUniformuiv;

    // GL46
    public final MemorySegment
        glMultiDrawArraysIndirectCount,
        glMultiDrawElementsIndirectCount,
        glPolygonOffsetClamp,
        glSpecializeShader;

    // AMD_debug_output
    public final MemorySegment
        glDebugMessageEnableAMD,
        glDebugMessageInsertAMD,
        glDebugMessageCallbackAMD,
        glGetDebugMessageLogAMD;

    // AMD_draw_buffers_blend
    public final MemorySegment
        glBlendFuncIndexedAMD,
        glBlendFuncSeparateIndexedAMD,
        glBlendEquationIndexedAMD,
        glBlendEquationSeparateIndexedAMD;

    // AMD_framebuffer_multisample_advanced
    public final MemorySegment
        glRenderbufferStorageMultisampleAdvancedAMD,
        glNamedRenderbufferStorageMultisampleAdvancedAMD;

    // AMD_framebuffer_sample_positions
    public final MemorySegment
        glFramebufferSamplePositionsfvAMD,
        glNamedFramebufferSamplePositionsfvAMD,
        glGetFramebufferParameterfvAMD,
        glGetNamedFramebufferParameterfvAMD;

    // AMD_gpu_shader_int64
    public final MemorySegment
        glUniform1i64NV,
        glUniform2i64NV,
        glUniform3i64NV,
        glUniform4i64NV,
        glUniform1i64vNV,
        glUniform2i64vNV,
        glUniform3i64vNV,
        glUniform4i64vNV,
        glUniform1ui64NV,
        glUniform2ui64NV,
        glUniform3ui64NV,
        glUniform4ui64NV,
        glUniform1ui64vNV,
        glUniform2ui64vNV,
        glUniform3ui64vNV,
        glUniform4ui64vNV,
        glGetUniformi64vNV,
        glGetUniformui64vNV,
        glProgramUniform1i64NV,
        glProgramUniform2i64NV,
        glProgramUniform3i64NV,
        glProgramUniform4i64NV,
        glProgramUniform1i64vNV,
        glProgramUniform2i64vNV,
        glProgramUniform3i64vNV,
        glProgramUniform4i64vNV,
        glProgramUniform1ui64NV,
        glProgramUniform2ui64NV,
        glProgramUniform3ui64NV,
        glProgramUniform4ui64NV,
        glProgramUniform1ui64vNV,
        glProgramUniform2ui64vNV,
        glProgramUniform3ui64vNV,
        glProgramUniform4ui64vNV;

    // AMD_interleaved_elements
    public final MemorySegment
        glVertexAttribParameteriAMD;

    // AMD_occlusion_query_event
    public final MemorySegment
        glQueryObjectParameteruiAMD;

    // AMD_performance_monitor
    public final MemorySegment
        glGetPerfMonitorGroupsAMD,
        glGetPerfMonitorCountersAMD,
        glGetPerfMonitorGroupStringAMD,
        glGetPerfMonitorCounterStringAMD,
        glGetPerfMonitorCounterInfoAMD,
        glGenPerfMonitorsAMD,
        glDeletePerfMonitorsAMD,
        glSelectPerfMonitorCountersAMD,
        glBeginPerfMonitorAMD,
        glEndPerfMonitorAMD,
        glGetPerfMonitorCounterDataAMD;

    // AMD_sample_positions
    public final MemorySegment
        glSetMultisamplefvAMD;

    // AMD_sparse_texture
    public final MemorySegment
        glTexStorageSparseAMD,
        glTextureStorageSparseAMD;

    // AMD_stencil_operation_extended
    public final MemorySegment
        glStencilOpValueAMD;

    // AMD_vertex_shader_tessellator
    public final MemorySegment
        glTessellationFactorAMD,
        glTessellationModeAMD;

    // APPLE_element_array
    public final MemorySegment
        glElementPointerAPPLE,
        glDrawElementArrayAPPLE,
        glDrawRangeElementArrayAPPLE,
        glMultiDrawElementArrayAPPLE,
        glMultiDrawRangeElementArrayAPPLE;

    // APPLE_fence
    public final MemorySegment
        glGenFencesAPPLE,
        glDeleteFencesAPPLE,
        glSetFenceAPPLE,
        glIsFenceAPPLE,
        glTestFenceAPPLE,
        glFinishFenceAPPLE,
        glTestObjectAPPLE,
        glFinishObjectAPPLE;

    // APPLE_flush_buffer_range
    public final MemorySegment
        glBufferParameteriAPPLE,
        glFlushMappedBufferRangeAPPLE;

    // APPLE_object_purgeable
    public final MemorySegment
        glObjectPurgeableAPPLE,
        glObjectUnpurgeableAPPLE,
        glGetObjectParameterivAPPLE;

    // APPLE_texture_range
    public final MemorySegment
        glTextureRangeAPPLE,
        glGetTexParameterPointervAPPLE;

    // APPLE_vertex_array_object
    public final MemorySegment
        glBindVertexArrayAPPLE,
        glDeleteVertexArraysAPPLE,
        glGenVertexArraysAPPLE,
        glIsVertexArrayAPPLE;

    // APPLE_vertex_array_range
    public final MemorySegment
        glVertexArrayRangeAPPLE,
        glFlushVertexArrayRangeAPPLE,
        glVertexArrayParameteriAPPLE;

    // APPLE_vertex_program_evaluators
    public final MemorySegment
        glEnableVertexAttribAPPLE,
        glDisableVertexAttribAPPLE,
        glIsVertexAttribEnabledAPPLE,
        glMapVertexAttrib1dAPPLE,
        glMapVertexAttrib1fAPPLE,
        glMapVertexAttrib2dAPPLE,
        glMapVertexAttrib2fAPPLE;

    // ARB_bindless_texture
    public final MemorySegment
        glGetTextureHandleARB,
        glGetTextureSamplerHandleARB,
        glMakeTextureHandleResidentARB,
        glMakeTextureHandleNonResidentARB,
        glGetImageHandleARB,
        glMakeImageHandleResidentARB,
        glMakeImageHandleNonResidentARB,
        glUniformHandleui64ARB,
        glUniformHandleui64vARB,
        glProgramUniformHandleui64ARB,
        glProgramUniformHandleui64vARB,
        glIsTextureHandleResidentARB,
        glIsImageHandleResidentARB,
        glVertexAttribL1ui64ARB,
        glVertexAttribL1ui64vARB,
        glGetVertexAttribLui64vARB;

    // ARB_buffer_storage
    public final MemorySegment
        glNamedBufferStorageEXT;

    // ARB_cl_event
    public final MemorySegment
        glCreateSyncFromCLeventARB;

    // ARB_clear_buffer_object
    public final MemorySegment
        glClearNamedBufferDataEXT,
        glClearNamedBufferSubDataEXT;

    // ARB_color_buffer_float
    public final MemorySegment
        glClampColorARB;

    // ARB_compute_variable_group_size
    public final MemorySegment
        glDispatchComputeGroupSizeARB;

    // ARB_debug_output
    public final MemorySegment
        glDebugMessageControlARB,
        glDebugMessageInsertARB,
        glDebugMessageCallbackARB,
        glGetDebugMessageLogARB;

    // ARB_draw_buffers
    public final MemorySegment
        glDrawBuffersARB;

    // ARB_draw_buffers_blend
    public final MemorySegment
        glBlendEquationiARB,
        glBlendEquationSeparateiARB,
        glBlendFunciARB,
        glBlendFuncSeparateiARB;

    // ARB_draw_instanced
    public final MemorySegment
        glDrawArraysInstancedARB,
        glDrawElementsInstancedARB;

    // ARB_ES3_2_compatibility
    public final MemorySegment
        glPrimitiveBoundingBoxARB;

    // ARB_framebuffer_no_attachments
    public final MemorySegment
        glNamedFramebufferParameteriEXT,
        glGetNamedFramebufferParameterivEXT;

    // ARB_geometry_shader4
    public final MemorySegment
        glProgramParameteriARB,
        glFramebufferTextureARB,
        glFramebufferTextureLayerARB,
        glFramebufferTextureFaceARB;

    // ARB_gl_spirv
    public final MemorySegment
        glSpecializeShaderARB;

    // ARB_gpu_shader_fp64
    public final MemorySegment
        glProgramUniform1dEXT,
        glProgramUniform2dEXT,
        glProgramUniform3dEXT,
        glProgramUniform4dEXT,
        glProgramUniform1dvEXT,
        glProgramUniform2dvEXT,
        glProgramUniform3dvEXT,
        glProgramUniform4dvEXT,
        glProgramUniformMatrix2dvEXT,
        glProgramUniformMatrix3dvEXT,
        glProgramUniformMatrix4dvEXT,
        glProgramUniformMatrix2x3dvEXT,
        glProgramUniformMatrix2x4dvEXT,
        glProgramUniformMatrix3x2dvEXT,
        glProgramUniformMatrix3x4dvEXT,
        glProgramUniformMatrix4x2dvEXT,
        glProgramUniformMatrix4x3dvEXT;

    // ARB_gpu_shader_int64
    public final MemorySegment
        glUniform1i64ARB,
        glUniform1i64vARB,
        glProgramUniform1i64ARB,
        glProgramUniform1i64vARB,
        glUniform2i64ARB,
        glUniform2i64vARB,
        glProgramUniform2i64ARB,
        glProgramUniform2i64vARB,
        glUniform3i64ARB,
        glUniform3i64vARB,
        glProgramUniform3i64ARB,
        glProgramUniform3i64vARB,
        glUniform4i64ARB,
        glUniform4i64vARB,
        glProgramUniform4i64ARB,
        glProgramUniform4i64vARB,
        glUniform1ui64ARB,
        glUniform1ui64vARB,
        glProgramUniform1ui64ARB,
        glProgramUniform1ui64vARB,
        glUniform2ui64ARB,
        glUniform2ui64vARB,
        glProgramUniform2ui64ARB,
        glProgramUniform2ui64vARB,
        glUniform3ui64ARB,
        glUniform3ui64vARB,
        glProgramUniform3ui64ARB,
        glProgramUniform3ui64vARB,
        glUniform4ui64ARB,
        glUniform4ui64vARB,
        glProgramUniform4ui64ARB,
        glProgramUniform4ui64vARB,
        glGetUniformi64vARB,
        glGetUniformui64vARB,
        glGetnUniformi64vARB,
        glGetnUniformui64vARB;

    // ARB_imaging
    public final MemorySegment
        glColorTable,
        glCopyColorTable,
        glColorTableParameteriv,
        glColorTableParameterfv,
        glGetColorTable,
        glGetColorTableParameteriv,
        glGetColorTableParameterfv,
        glColorSubTable,
        glCopyColorSubTable,
        glConvolutionFilter1D,
        glConvolutionFilter2D,
        glCopyConvolutionFilter1D,
        glCopyConvolutionFilter2D,
        glGetConvolutionFilter,
        glSeparableFilter2D,
        glGetSeparableFilter,
        glConvolutionParameteri,
        glConvolutionParameteriv,
        glConvolutionParameterf,
        glConvolutionParameterfv,
        glGetConvolutionParameteriv,
        glGetConvolutionParameterfv,
        glHistogram,
        glResetHistogram,
        glGetHistogram,
        glGetHistogramParameteriv,
        glGetHistogramParameterfv,
        glMinmax,
        glResetMinmax,
        glGetMinmax,
        glGetMinmaxParameteriv,
        glGetMinmaxParameterfv;

    // ARB_indirect_parameters
    public final MemorySegment
        glMultiDrawArraysIndirectCountARB,
        glMultiDrawElementsIndirectCountARB;

    // ARB_instanced_arrays
    public final MemorySegment
        glVertexAttribDivisorARB,
        glVertexArrayVertexAttribDivisorEXT;

    // ARB_matrix_palette
    public final MemorySegment
        glCurrentPaletteMatrixARB,
        glMatrixIndexuivARB,
        glMatrixIndexubvARB,
        glMatrixIndexusvARB,
        glMatrixIndexPointerARB;

    // ARB_multisample
    public final MemorySegment
        glSampleCoverageARB;

    // ARB_multitexture
    public final MemorySegment
        glActiveTextureARB,
        glClientActiveTextureARB,
        glMultiTexCoord1fARB,
        glMultiTexCoord1sARB,
        glMultiTexCoord1iARB,
        glMultiTexCoord1dARB,
        glMultiTexCoord1fvARB,
        glMultiTexCoord1svARB,
        glMultiTexCoord1ivARB,
        glMultiTexCoord1dvARB,
        glMultiTexCoord2fARB,
        glMultiTexCoord2sARB,
        glMultiTexCoord2iARB,
        glMultiTexCoord2dARB,
        glMultiTexCoord2fvARB,
        glMultiTexCoord2svARB,
        glMultiTexCoord2ivARB,
        glMultiTexCoord2dvARB,
        glMultiTexCoord3fARB,
        glMultiTexCoord3sARB,
        glMultiTexCoord3iARB,
        glMultiTexCoord3dARB,
        glMultiTexCoord3fvARB,
        glMultiTexCoord3svARB,
        glMultiTexCoord3ivARB,
        glMultiTexCoord3dvARB,
        glMultiTexCoord4fARB,
        glMultiTexCoord4sARB,
        glMultiTexCoord4iARB,
        glMultiTexCoord4dARB,
        glMultiTexCoord4fvARB,
        glMultiTexCoord4svARB,
        glMultiTexCoord4ivARB,
        glMultiTexCoord4dvARB;

    // ARB_occlusion_query
    public final MemorySegment
        glGenQueriesARB,
        glDeleteQueriesARB,
        glIsQueryARB,
        glBeginQueryARB,
        glEndQueryARB,
        glGetQueryivARB,
        glGetQueryObjectivARB,
        glGetQueryObjectuivARB;

    // ARB_parallel_shader_compile
    public final MemorySegment
        glMaxShaderCompilerThreadsARB;

    // ARB_point_parameters
    public final MemorySegment
        glPointParameterfARB,
        glPointParameterfvARB;

    // ARB_robustness
    public final MemorySegment
        glGetGraphicsResetStatusARB,
        glGetnMapdvARB,
        glGetnMapfvARB,
        glGetnMapivARB,
        glGetnPixelMapfvARB,
        glGetnPixelMapuivARB,
        glGetnPixelMapusvARB,
        glGetnPolygonStippleARB,
        glGetnTexImageARB,
        glReadnPixelsARB,
        glGetnColorTableARB,
        glGetnConvolutionFilterARB,
        glGetnSeparableFilterARB,
        glGetnHistogramARB,
        glGetnMinmaxARB,
        glGetnCompressedTexImageARB,
        glGetnUniformfvARB,
        glGetnUniformivARB,
        glGetnUniformuivARB,
        glGetnUniformdvARB;

    // ARB_sample_locations
    public final MemorySegment
        glFramebufferSampleLocationsfvARB,
        glNamedFramebufferSampleLocationsfvARB,
        glEvaluateDepthValuesARB;

    // ARB_sample_shading
    public final MemorySegment
        glMinSampleShadingARB;

    // ARB_shader_objects
    public final MemorySegment
        glDeleteObjectARB,
        glGetHandleARB,
        glDetachObjectARB,
        glCreateShaderObjectARB,
        glShaderSourceARB,
        glCompileShaderARB,
        glCreateProgramObjectARB,
        glAttachObjectARB,
        glLinkProgramARB,
        glUseProgramObjectARB,
        glValidateProgramARB,
        glUniform1fARB,
        glUniform2fARB,
        glUniform3fARB,
        glUniform4fARB,
        glUniform1iARB,
        glUniform2iARB,
        glUniform3iARB,
        glUniform4iARB,
        glUniform1fvARB,
        glUniform2fvARB,
        glUniform3fvARB,
        glUniform4fvARB,
        glUniform1ivARB,
        glUniform2ivARB,
        glUniform3ivARB,
        glUniform4ivARB,
        glUniformMatrix2fvARB,
        glUniformMatrix3fvARB,
        glUniformMatrix4fvARB,
        glGetObjectParameterfvARB,
        glGetObjectParameterivARB,
        glGetInfoLogARB,
        glGetAttachedObjectsARB,
        glGetUniformLocationARB,
        glGetActiveUniformARB,
        glGetUniformfvARB,
        glGetUniformivARB,
        glGetShaderSourceARB;

    // ARB_shading_language_include
    public final MemorySegment
        glNamedStringARB,
        glDeleteNamedStringARB,
        glCompileShaderIncludeARB,
        glIsNamedStringARB,
        glGetNamedStringARB,
        glGetNamedStringivARB;

    // ARB_sparse_buffer
    public final MemorySegment
        glBufferPageCommitmentARB,
        glNamedBufferPageCommitmentEXT,
        glNamedBufferPageCommitmentARB;

    // ARB_sparse_texture
    public final MemorySegment
        glTexPageCommitmentARB,
        glTexturePageCommitmentEXT;

    // ARB_texture_buffer_object
    public final MemorySegment
        glTexBufferARB;

    // ARB_texture_buffer_range
    public final MemorySegment
        glTextureBufferRangeEXT;

    // ARB_texture_compression
    public final MemorySegment
        glCompressedTexImage3DARB,
        glCompressedTexImage2DARB,
        glCompressedTexImage1DARB,
        glCompressedTexSubImage3DARB,
        glCompressedTexSubImage2DARB,
        glCompressedTexSubImage1DARB,
        glGetCompressedTexImageARB;

    // ARB_texture_storage
    public final MemorySegment
        glTextureStorage1DEXT,
        glTextureStorage2DEXT,
        glTextureStorage3DEXT;

    // ARB_texture_storage_multisample
    public final MemorySegment
        glTextureStorage2DMultisampleEXT,
        glTextureStorage3DMultisampleEXT;

    // ARB_transpose_matrix
    public final MemorySegment
        glLoadTransposeMatrixfARB,
        glLoadTransposeMatrixdARB,
        glMultTransposeMatrixfARB,
        glMultTransposeMatrixdARB;

    // ARB_vertex_attrib_64bit
    public final MemorySegment
        glVertexArrayVertexAttribLOffsetEXT;

    // ARB_vertex_attrib_binding
    public final MemorySegment
        glVertexArrayBindVertexBufferEXT,
        glVertexArrayVertexAttribFormatEXT,
        glVertexArrayVertexAttribIFormatEXT,
        glVertexArrayVertexAttribLFormatEXT,
        glVertexArrayVertexAttribBindingEXT,
        glVertexArrayVertexBindingDivisorEXT;

    // ARB_vertex_blend
    public final MemorySegment
        glWeightfvARB,
        glWeightbvARB,
        glWeightubvARB,
        glWeightsvARB,
        glWeightusvARB,
        glWeightivARB,
        glWeightuivARB,
        glWeightdvARB,
        glWeightPointerARB,
        glVertexBlendARB;

    // ARB_vertex_buffer_object
    public final MemorySegment
        glBindBufferARB,
        glDeleteBuffersARB,
        glGenBuffersARB,
        glIsBufferARB,
        glBufferDataARB,
        glBufferSubDataARB,
        glGetBufferSubDataARB,
        glMapBufferARB,
        glUnmapBufferARB,
        glGetBufferParameterivARB,
        glGetBufferPointervARB;

    // ARB_vertex_program
    public final MemorySegment
        glVertexAttrib1sARB,
        glVertexAttrib1fARB,
        glVertexAttrib1dARB,
        glVertexAttrib2sARB,
        glVertexAttrib2fARB,
        glVertexAttrib2dARB,
        glVertexAttrib3sARB,
        glVertexAttrib3fARB,
        glVertexAttrib3dARB,
        glVertexAttrib4sARB,
        glVertexAttrib4fARB,
        glVertexAttrib4dARB,
        glVertexAttrib4NubARB,
        glVertexAttrib1svARB,
        glVertexAttrib1fvARB,
        glVertexAttrib1dvARB,
        glVertexAttrib2svARB,
        glVertexAttrib2fvARB,
        glVertexAttrib2dvARB,
        glVertexAttrib3svARB,
        glVertexAttrib3fvARB,
        glVertexAttrib3dvARB,
        glVertexAttrib4fvARB,
        glVertexAttrib4bvARB,
        glVertexAttrib4svARB,
        glVertexAttrib4ivARB,
        glVertexAttrib4ubvARB,
        glVertexAttrib4usvARB,
        glVertexAttrib4uivARB,
        glVertexAttrib4dvARB,
        glVertexAttrib4NbvARB,
        glVertexAttrib4NsvARB,
        glVertexAttrib4NivARB,
        glVertexAttrib4NubvARB,
        glVertexAttrib4NusvARB,
        glVertexAttrib4NuivARB,
        glVertexAttribPointerARB,
        glEnableVertexAttribArrayARB,
        glDisableVertexAttribArrayARB,
        glProgramStringARB,
        glBindProgramARB,
        glDeleteProgramsARB,
        glGenProgramsARB,
        glProgramEnvParameter4dARB,
        glProgramEnvParameter4dvARB,
        glProgramEnvParameter4fARB,
        glProgramEnvParameter4fvARB,
        glProgramLocalParameter4dARB,
        glProgramLocalParameter4dvARB,
        glProgramLocalParameter4fARB,
        glProgramLocalParameter4fvARB,
        glGetProgramEnvParameterfvARB,
        glGetProgramEnvParameterdvARB,
        glGetProgramLocalParameterfvARB,
        glGetProgramLocalParameterdvARB,
        glGetProgramivARB,
        glGetProgramStringARB,
        glGetVertexAttribfvARB,
        glGetVertexAttribdvARB,
        glGetVertexAttribivARB,
        glGetVertexAttribPointervARB,
        glIsProgramARB;

    // ARB_vertex_shader
    public final MemorySegment
        glBindAttribLocationARB,
        glGetActiveAttribARB,
        glGetAttribLocationARB;

    // ARB_window_pos
    public final MemorySegment
        glWindowPos2iARB,
        glWindowPos2sARB,
        glWindowPos2fARB,
        glWindowPos2dARB,
        glWindowPos2ivARB,
        glWindowPos2svARB,
        glWindowPos2fvARB,
        glWindowPos2dvARB,
        glWindowPos3iARB,
        glWindowPos3sARB,
        glWindowPos3fARB,
        glWindowPos3dARB,
        glWindowPos3ivARB,
        glWindowPos3svARB,
        glWindowPos3fvARB,
        glWindowPos3dvARB;

    // EXT_bindable_uniform
    public final MemorySegment
        glUniformBufferEXT,
        glGetUniformBufferSizeEXT,
        glGetUniformOffsetEXT;

    // EXT_blend_color
    public final MemorySegment
        glBlendColorEXT;

    // EXT_blend_equation_separate
    public final MemorySegment
        glBlendEquationSeparateEXT;

    // EXT_blend_func_separate
    public final MemorySegment
        glBlendFuncSeparateEXT;

    // EXT_blend_minmax
    public final MemorySegment
        glBlendEquationEXT;

    // EXT_compiled_vertex_array
    public final MemorySegment
        glLockArraysEXT,
        glUnlockArraysEXT;

    // EXT_debug_label
    public final MemorySegment
        glLabelObjectEXT,
        glGetObjectLabelEXT;

    // EXT_debug_marker
    public final MemorySegment
        glInsertEventMarkerEXT,
        glPushGroupMarkerEXT,
        glPopGroupMarkerEXT;

    // EXT_depth_bounds_test
    public final MemorySegment
        glDepthBoundsEXT;

    // EXT_direct_state_access
    public final MemorySegment
        glClientAttribDefaultEXT,
        glPushClientAttribDefaultEXT,
        glMatrixLoadfEXT,
        glMatrixLoaddEXT,
        glMatrixMultfEXT,
        glMatrixMultdEXT,
        glMatrixLoadIdentityEXT,
        glMatrixRotatefEXT,
        glMatrixRotatedEXT,
        glMatrixScalefEXT,
        glMatrixScaledEXT,
        glMatrixTranslatefEXT,
        glMatrixTranslatedEXT,
        glMatrixOrthoEXT,
        glMatrixFrustumEXT,
        glMatrixPushEXT,
        glMatrixPopEXT,
        glTextureParameteriEXT,
        glTextureParameterivEXT,
        glTextureParameterfEXT,
        glTextureParameterfvEXT,
        glTextureImage1DEXT,
        glTextureImage2DEXT,
        glTextureSubImage1DEXT,
        glTextureSubImage2DEXT,
        glCopyTextureImage1DEXT,
        glCopyTextureImage2DEXT,
        glCopyTextureSubImage1DEXT,
        glCopyTextureSubImage2DEXT,
        glGetTextureImageEXT,
        glGetTextureParameterfvEXT,
        glGetTextureParameterivEXT,
        glGetTextureLevelParameterfvEXT,
        glGetTextureLevelParameterivEXT,
        glTextureImage3DEXT,
        glTextureSubImage3DEXT,
        glCopyTextureSubImage3DEXT,
        glBindMultiTextureEXT,
        glMultiTexCoordPointerEXT,
        glMultiTexEnvfEXT,
        glMultiTexEnvfvEXT,
        glMultiTexEnviEXT,
        glMultiTexEnvivEXT,
        glMultiTexGendEXT,
        glMultiTexGendvEXT,
        glMultiTexGenfEXT,
        glMultiTexGenfvEXT,
        glMultiTexGeniEXT,
        glMultiTexGenivEXT,
        glGetMultiTexEnvfvEXT,
        glGetMultiTexEnvivEXT,
        glGetMultiTexGendvEXT,
        glGetMultiTexGenfvEXT,
        glGetMultiTexGenivEXT,
        glMultiTexParameteriEXT,
        glMultiTexParameterivEXT,
        glMultiTexParameterfEXT,
        glMultiTexParameterfvEXT,
        glMultiTexImage1DEXT,
        glMultiTexImage2DEXT,
        glMultiTexSubImage1DEXT,
        glMultiTexSubImage2DEXT,
        glCopyMultiTexImage1DEXT,
        glCopyMultiTexImage2DEXT,
        glCopyMultiTexSubImage1DEXT,
        glCopyMultiTexSubImage2DEXT,
        glGetMultiTexImageEXT,
        glGetMultiTexParameterfvEXT,
        glGetMultiTexParameterivEXT,
        glGetMultiTexLevelParameterfvEXT,
        glGetMultiTexLevelParameterivEXT,
        glMultiTexImage3DEXT,
        glMultiTexSubImage3DEXT,
        glCopyMultiTexSubImage3DEXT,
        glEnableClientStateIndexedEXT,
        glDisableClientStateIndexedEXT,
        glEnableClientStateiEXT,
        glDisableClientStateiEXT,
        glGetFloatIndexedvEXT,
        glGetDoubleIndexedvEXT,
        glGetPointerIndexedvEXT,
        glGetFloati_vEXT,
        glGetDoublei_vEXT,
        glGetPointeri_vEXT,
        glEnableIndexedEXT,
        glDisableIndexedEXT,
        glIsEnabledIndexedEXT,
        glGetIntegerIndexedvEXT,
        glGetBooleanIndexedvEXT,
        glNamedProgramStringEXT,
        glNamedProgramLocalParameter4dEXT,
        glNamedProgramLocalParameter4dvEXT,
        glNamedProgramLocalParameter4fEXT,
        glNamedProgramLocalParameter4fvEXT,
        glGetNamedProgramLocalParameterdvEXT,
        glGetNamedProgramLocalParameterfvEXT,
        glGetNamedProgramivEXT,
        glGetNamedProgramStringEXT,
        glCompressedTextureImage3DEXT,
        glCompressedTextureImage2DEXT,
        glCompressedTextureImage1DEXT,
        glCompressedTextureSubImage3DEXT,
        glCompressedTextureSubImage2DEXT,
        glCompressedTextureSubImage1DEXT,
        glGetCompressedTextureImageEXT,
        glCompressedMultiTexImage3DEXT,
        glCompressedMultiTexImage2DEXT,
        glCompressedMultiTexImage1DEXT,
        glCompressedMultiTexSubImage3DEXT,
        glCompressedMultiTexSubImage2DEXT,
        glCompressedMultiTexSubImage1DEXT,
        glGetCompressedMultiTexImageEXT,
        glMatrixLoadTransposefEXT,
        glMatrixLoadTransposedEXT,
        glMatrixMultTransposefEXT,
        glMatrixMultTransposedEXT,
        glNamedBufferDataEXT,
        glNamedBufferSubDataEXT,
        glMapNamedBufferEXT,
        glUnmapNamedBufferEXT,
        glGetNamedBufferParameterivEXT,
        glGetNamedBufferSubDataEXT,
        glProgramUniform1fEXT,
        glProgramUniform2fEXT,
        glProgramUniform3fEXT,
        glProgramUniform4fEXT,
        glProgramUniform1iEXT,
        glProgramUniform2iEXT,
        glProgramUniform3iEXT,
        glProgramUniform4iEXT,
        glProgramUniform1fvEXT,
        glProgramUniform2fvEXT,
        glProgramUniform3fvEXT,
        glProgramUniform4fvEXT,
        glProgramUniform1ivEXT,
        glProgramUniform2ivEXT,
        glProgramUniform3ivEXT,
        glProgramUniform4ivEXT,
        glProgramUniformMatrix2fvEXT,
        glProgramUniformMatrix3fvEXT,
        glProgramUniformMatrix4fvEXT,
        glProgramUniformMatrix2x3fvEXT,
        glProgramUniformMatrix3x2fvEXT,
        glProgramUniformMatrix2x4fvEXT,
        glProgramUniformMatrix4x2fvEXT,
        glProgramUniformMatrix3x4fvEXT,
        glProgramUniformMatrix4x3fvEXT,
        glTextureBufferEXT,
        glMultiTexBufferEXT,
        glTextureParameterIivEXT,
        glTextureParameterIuivEXT,
        glGetTextureParameterIivEXT,
        glGetTextureParameterIuivEXT,
        glMultiTexParameterIivEXT,
        glMultiTexParameterIuivEXT,
        glGetMultiTexParameterIivEXT,
        glGetMultiTexParameterIuivEXT,
        glProgramUniform1uiEXT,
        glProgramUniform2uiEXT,
        glProgramUniform3uiEXT,
        glProgramUniform4uiEXT,
        glProgramUniform1uivEXT,
        glProgramUniform2uivEXT,
        glProgramUniform3uivEXT,
        glProgramUniform4uivEXT,
        glNamedProgramLocalParameters4fvEXT,
        glNamedProgramLocalParameterI4iEXT,
        glNamedProgramLocalParameterI4ivEXT,
        glNamedProgramLocalParametersI4ivEXT,
        glNamedProgramLocalParameterI4uiEXT,
        glNamedProgramLocalParameterI4uivEXT,
        glNamedProgramLocalParametersI4uivEXT,
        glGetNamedProgramLocalParameterIivEXT,
        glGetNamedProgramLocalParameterIuivEXT,
        glNamedRenderbufferStorageEXT,
        glGetNamedRenderbufferParameterivEXT,
        glNamedRenderbufferStorageMultisampleEXT,
        glNamedRenderbufferStorageMultisampleCoverageEXT,
        glCheckNamedFramebufferStatusEXT,
        glNamedFramebufferTexture1DEXT,
        glNamedFramebufferTexture2DEXT,
        glNamedFramebufferTexture3DEXT,
        glNamedFramebufferRenderbufferEXT,
        glGetNamedFramebufferAttachmentParameterivEXT,
        glGenerateTextureMipmapEXT,
        glGenerateMultiTexMipmapEXT,
        glFramebufferDrawBufferEXT,
        glFramebufferDrawBuffersEXT,
        glFramebufferReadBufferEXT,
        glGetFramebufferParameterivEXT,
        glNamedCopyBufferSubDataEXT,
        glNamedFramebufferTextureEXT,
        glNamedFramebufferTextureLayerEXT,
        glNamedFramebufferTextureFaceEXT,
        glTextureRenderbufferEXT,
        glMultiTexRenderbufferEXT,
        glVertexArrayVertexOffsetEXT,
        glVertexArrayColorOffsetEXT,
        glVertexArrayEdgeFlagOffsetEXT,
        glVertexArrayIndexOffsetEXT,
        glVertexArrayNormalOffsetEXT,
        glVertexArrayTexCoordOffsetEXT,
        glVertexArrayMultiTexCoordOffsetEXT,
        glVertexArrayFogCoordOffsetEXT,
        glVertexArraySecondaryColorOffsetEXT,
        glVertexArrayVertexAttribOffsetEXT,
        glVertexArrayVertexAttribIOffsetEXT,
        glEnableVertexArrayEXT,
        glDisableVertexArrayEXT,
        glEnableVertexArrayAttribEXT,
        glDisableVertexArrayAttribEXT,
        glGetVertexArrayIntegervEXT,
        glGetVertexArrayPointervEXT,
        glGetVertexArrayIntegeri_vEXT,
        glGetVertexArrayPointeri_vEXT,
        glMapNamedBufferRangeEXT,
        glFlushMappedNamedBufferRangeEXT;

    // EXT_draw_buffers2
    public final MemorySegment
        glColorMaskIndexedEXT;

    // EXT_draw_instanced
    public final MemorySegment
        glDrawArraysInstancedEXT,
        glDrawElementsInstancedEXT;

    // EXT_EGL_image_storage
    public final MemorySegment
        glEGLImageTargetTexStorageEXT,
        glEGLImageTargetTextureStorageEXT;

    // EXT_external_buffer
    public final MemorySegment
        glBufferStorageExternalEXT,
        glNamedBufferStorageExternalEXT;

    // EXT_fragment_shading_rate
    public final MemorySegment
        glShadingRateEXT,
        glShadingRateCombinerOpsEXT,
        glFramebufferShadingRateEXT,
        glGetFragmentShadingRatesEXT;

    // EXT_framebuffer_blit
    public final MemorySegment
        glBlitFramebufferEXT;

    // EXT_framebuffer_blit_layers
    public final MemorySegment
        glBlitFramebufferLayersEXT,
        glBlitFramebufferLayerEXT;

    // EXT_framebuffer_multisample
    public final MemorySegment
        glRenderbufferStorageMultisampleEXT;

    // EXT_framebuffer_object
    public final MemorySegment
        glIsRenderbufferEXT,
        glBindRenderbufferEXT,
        glDeleteRenderbuffersEXT,
        glGenRenderbuffersEXT,
        glRenderbufferStorageEXT,
        glGetRenderbufferParameterivEXT,
        glIsFramebufferEXT,
        glBindFramebufferEXT,
        glDeleteFramebuffersEXT,
        glGenFramebuffersEXT,
        glCheckFramebufferStatusEXT,
        glFramebufferTexture1DEXT,
        glFramebufferTexture2DEXT,
        glFramebufferTexture3DEXT,
        glFramebufferRenderbufferEXT,
        glGetFramebufferAttachmentParameterivEXT,
        glGenerateMipmapEXT;

    // EXT_geometry_shader4
    public final MemorySegment
        glProgramParameteriEXT,
        glFramebufferTextureEXT,
        glFramebufferTextureLayerEXT,
        glFramebufferTextureFaceEXT;

    // EXT_gpu_program_parameters
    public final MemorySegment
        glProgramEnvParameters4fvEXT,
        glProgramLocalParameters4fvEXT;

    // EXT_gpu_shader4
    public final MemorySegment
        glVertexAttribI1iEXT,
        glVertexAttribI2iEXT,
        glVertexAttribI3iEXT,
        glVertexAttribI4iEXT,
        glVertexAttribI1uiEXT,
        glVertexAttribI2uiEXT,
        glVertexAttribI3uiEXT,
        glVertexAttribI4uiEXT,
        glVertexAttribI1ivEXT,
        glVertexAttribI2ivEXT,
        glVertexAttribI3ivEXT,
        glVertexAttribI4ivEXT,
        glVertexAttribI1uivEXT,
        glVertexAttribI2uivEXT,
        glVertexAttribI3uivEXT,
        glVertexAttribI4uivEXT,
        glVertexAttribI4bvEXT,
        glVertexAttribI4svEXT,
        glVertexAttribI4ubvEXT,
        glVertexAttribI4usvEXT,
        glVertexAttribIPointerEXT,
        glGetVertexAttribIivEXT,
        glGetVertexAttribIuivEXT,
        glGetUniformuivEXT,
        glBindFragDataLocationEXT,
        glGetFragDataLocationEXT,
        glUniform1uiEXT,
        glUniform2uiEXT,
        glUniform3uiEXT,
        glUniform4uiEXT,
        glUniform1uivEXT,
        glUniform2uivEXT,
        glUniform3uivEXT,
        glUniform4uivEXT;

    // EXT_memory_object
    public final MemorySegment
        glGetUnsignedBytevEXT,
        glGetUnsignedBytei_vEXT,
        glDeleteMemoryObjectsEXT,
        glIsMemoryObjectEXT,
        glCreateMemoryObjectsEXT,
        glMemoryObjectParameterivEXT,
        glGetMemoryObjectParameterivEXT,
        glTexStorageMem2DEXT,
        glTexStorageMem2DMultisampleEXT,
        glTexStorageMem3DEXT,
        glTexStorageMem3DMultisampleEXT,
        glBufferStorageMemEXT,
        glTextureStorageMem2DEXT,
        glTextureStorageMem2DMultisampleEXT,
        glTextureStorageMem3DEXT,
        glTextureStorageMem3DMultisampleEXT,
        glNamedBufferStorageMemEXT,
        glTexStorageMem1DEXT,
        glTextureStorageMem1DEXT;

    // EXT_memory_object_fd
    public final MemorySegment
        glImportMemoryFdEXT;

    // EXT_memory_object_win32
    public final MemorySegment
        glImportMemoryWin32HandleEXT,
        glImportMemoryWin32NameEXT;

    // EXT_mesh_shader
    public final MemorySegment
        glDrawMeshTasksEXT,
        glDrawMeshTasksIndirectEXT,
        glMultiDrawMeshTasksIndirectEXT,
        glMultiDrawMeshTasksIndirectCountEXT;

    // EXT_point_parameters
    public final MemorySegment
        glPointParameterfEXT,
        glPointParameterfvEXT;

    // EXT_polygon_offset_clamp
    public final MemorySegment
        glPolygonOffsetClampEXT;

    // EXT_provoking_vertex
    public final MemorySegment
        glProvokingVertexEXT;

    // EXT_raster_multisample
    public final MemorySegment
        glRasterSamplesEXT;

    // EXT_secondary_color
    public final MemorySegment
        glSecondaryColor3bEXT,
        glSecondaryColor3sEXT,
        glSecondaryColor3iEXT,
        glSecondaryColor3fEXT,
        glSecondaryColor3dEXT,
        glSecondaryColor3ubEXT,
        glSecondaryColor3usEXT,
        glSecondaryColor3uiEXT,
        glSecondaryColor3bvEXT,
        glSecondaryColor3svEXT,
        glSecondaryColor3ivEXT,
        glSecondaryColor3fvEXT,
        glSecondaryColor3dvEXT,
        glSecondaryColor3ubvEXT,
        glSecondaryColor3usvEXT,
        glSecondaryColor3uivEXT,
        glSecondaryColorPointerEXT;

    // EXT_semaphore
    public final MemorySegment
        glGenSemaphoresEXT,
        glDeleteSemaphoresEXT,
        glIsSemaphoreEXT,
        glSemaphoreParameterui64vEXT,
        glGetSemaphoreParameterui64vEXT,
        glWaitSemaphoreEXT,
        glSignalSemaphoreEXT;

    // EXT_semaphore_fd
    public final MemorySegment
        glImportSemaphoreFdEXT;

    // EXT_semaphore_win32
    public final MemorySegment
        glImportSemaphoreWin32HandleEXT,
        glImportSemaphoreWin32NameEXT;

    // EXT_separate_shader_objects
    public final MemorySegment
        glUseShaderProgramEXT,
        glActiveProgramEXT,
        glCreateShaderProgramEXT;

    // EXT_shader_framebuffer_fetch_non_coherent
    public final MemorySegment
        glFramebufferFetchBarrierEXT;

    // EXT_shader_image_load_store
    public final MemorySegment
        glBindImageTextureEXT,
        glMemoryBarrierEXT;

    // EXT_stencil_clear_tag
    public final MemorySegment
        glStencilClearTagEXT;

    // EXT_stencil_two_side
    public final MemorySegment
        glActiveStencilFaceEXT;

    // EXT_texture_buffer_object
    public final MemorySegment
        glTexBufferEXT;

    // EXT_texture_integer
    public final MemorySegment
        glClearColorIiEXT,
        glClearColorIuiEXT,
        glTexParameterIivEXT,
        glTexParameterIuivEXT,
        glGetTexParameterIivEXT,
        glGetTexParameterIuivEXT;

    // EXT_texture_storage
    public final MemorySegment
        glTexStorage1DEXT,
        glTexStorage2DEXT,
        glTexStorage3DEXT;

    // EXT_timer_query
    public final MemorySegment
        glGetQueryObjecti64vEXT,
        glGetQueryObjectui64vEXT;

    // EXT_transform_feedback
    public final MemorySegment
        glBindBufferRangeEXT,
        glBindBufferOffsetEXT,
        glBindBufferBaseEXT,
        glBeginTransformFeedbackEXT,
        glEndTransformFeedbackEXT,
        glTransformFeedbackVaryingsEXT,
        glGetTransformFeedbackVaryingEXT;

    // EXT_vertex_attrib_64bit
    public final MemorySegment
        glVertexAttribL1dEXT,
        glVertexAttribL2dEXT,
        glVertexAttribL3dEXT,
        glVertexAttribL4dEXT,
        glVertexAttribL1dvEXT,
        glVertexAttribL2dvEXT,
        glVertexAttribL3dvEXT,
        glVertexAttribL4dvEXT,
        glVertexAttribLPointerEXT,
        glGetVertexAttribLdvEXT;

    // EXT_win32_keyed_mutex
    public final MemorySegment
        glAcquireKeyedMutexWin32EXT,
        glReleaseKeyedMutexWin32EXT;

    // EXT_window_rectangles
    public final MemorySegment
        glWindowRectanglesEXT;

    // EXT_x11_sync_object
    public final MemorySegment
        glImportSyncEXT;

    // GREMEDY_frame_terminator
    public final MemorySegment
        glFrameTerminatorGREMEDY;

    // GREMEDY_string_marker
    public final MemorySegment
        glStringMarkerGREMEDY;

    // INTEL_framebuffer_CMAA
    public final MemorySegment
        glApplyFramebufferAttachmentCMAAINTEL;

    // INTEL_map_texture
    public final MemorySegment
        glSyncTextureINTEL,
        glUnmapTexture2DINTEL,
        glMapTexture2DINTEL;

    // INTEL_performance_query
    public final MemorySegment
        glBeginPerfQueryINTEL,
        glCreatePerfQueryINTEL,
        glDeletePerfQueryINTEL,
        glEndPerfQueryINTEL,
        glGetFirstPerfQueryIdINTEL,
        glGetNextPerfQueryIdINTEL,
        glGetPerfCounterInfoINTEL,
        glGetPerfQueryDataINTEL,
        glGetPerfQueryIdByNameINTEL,
        glGetPerfQueryInfoINTEL;

    // KHR_blend_equation_advanced
    public final MemorySegment
        glBlendBarrierKHR;

    // KHR_parallel_shader_compile
    public final MemorySegment
        glMaxShaderCompilerThreadsKHR;

    // MESA_framebuffer_flip_y
    public final MemorySegment
        glFramebufferParameteriMESA,
        glGetFramebufferParameterivMESA;

    // NV_alpha_to_coverage_dither_control
    public final MemorySegment
        glAlphaToCoverageDitherControlNV;

    // NV_bindless_multi_draw_indirect
    public final MemorySegment
        glMultiDrawArraysIndirectBindlessNV,
        glMultiDrawElementsIndirectBindlessNV;

    // NV_bindless_multi_draw_indirect_count
    public final MemorySegment
        glMultiDrawArraysIndirectBindlessCountNV,
        glMultiDrawElementsIndirectBindlessCountNV;

    // NV_bindless_texture
    public final MemorySegment
        glGetTextureHandleNV,
        glGetTextureSamplerHandleNV,
        glMakeTextureHandleResidentNV,
        glMakeTextureHandleNonResidentNV,
        glGetImageHandleNV,
        glMakeImageHandleResidentNV,
        glMakeImageHandleNonResidentNV,
        glUniformHandleui64NV,
        glUniformHandleui64vNV,
        glProgramUniformHandleui64NV,
        glProgramUniformHandleui64vNV,
        glIsTextureHandleResidentNV,
        glIsImageHandleResidentNV;

    // NV_blend_equation_advanced
    public final MemorySegment
        glBlendParameteriNV,
        glBlendBarrierNV;

    // NV_clip_space_w_scaling
    public final MemorySegment
        glViewportPositionWScaleNV;

    // NV_command_list
    public final MemorySegment
        glCreateStatesNV,
        glDeleteStatesNV,
        glIsStateNV,
        glStateCaptureNV,
        glGetCommandHeaderNV,
        glGetStageIndexNV,
        glDrawCommandsNV,
        glDrawCommandsAddressNV,
        glDrawCommandsStatesNV,
        glDrawCommandsStatesAddressNV,
        glCreateCommandListsNV,
        glDeleteCommandListsNV,
        glIsCommandListNV,
        glListDrawCommandsStatesClientNV,
        glCommandListSegmentsNV,
        glCompileCommandListNV,
        glCallCommandListNV;

    // NV_conditional_render
    public final MemorySegment
        glBeginConditionalRenderNV,
        glEndConditionalRenderNV;

    // NV_conservative_raster
    public final MemorySegment
        glSubpixelPrecisionBiasNV;

    // NV_conservative_raster_dilate
    public final MemorySegment
        glConservativeRasterParameterfNV;

    // NV_conservative_raster_pre_snap_triangles
    public final MemorySegment
        glConservativeRasterParameteriNV;

    // NV_copy_image
    public final MemorySegment
        glCopyImageSubDataNV;

    // NV_depth_buffer_float
    public final MemorySegment
        glDepthRangedNV,
        glClearDepthdNV,
        glDepthBoundsdNV;

    // NV_draw_texture
    public final MemorySegment
        glDrawTextureNV;

    // NV_draw_vulkan_image
    public final MemorySegment
        glDrawVkImageNV,
        glGetVkProcAddrNV,
        glWaitVkSemaphoreNV,
        glSignalVkSemaphoreNV,
        glSignalVkFenceNV;

    // NV_explicit_multisample
    public final MemorySegment
        glGetMultisamplefvNV,
        glSampleMaskIndexedNV,
        glTexRenderbufferNV;

    // NV_fence
    public final MemorySegment
        glDeleteFencesNV,
        glGenFencesNV,
        glIsFenceNV,
        glTestFenceNV,
        glGetFenceivNV,
        glFinishFenceNV,
        glSetFenceNV;

    // NV_fragment_coverage_to_color
    public final MemorySegment
        glFragmentCoverageColorNV;

    // NV_framebuffer_mixed_samples
    public final MemorySegment
        glCoverageModulationTableNV,
        glGetCoverageModulationTableNV,
        glCoverageModulationNV;

    // NV_framebuffer_multisample_coverage
    public final MemorySegment
        glRenderbufferStorageMultisampleCoverageNV;

    // NV_gpu_multicast
    public final MemorySegment
        glRenderGpuMaskNV,
        glMulticastBufferSubDataNV,
        glMulticastCopyBufferSubDataNV,
        glMulticastCopyImageSubDataNV,
        glMulticastBlitFramebufferNV,
        glMulticastFramebufferSampleLocationsfvNV,
        glMulticastBarrierNV,
        glMulticastWaitSyncNV,
        glMulticastGetQueryObjectivNV,
        glMulticastGetQueryObjectuivNV,
        glMulticastGetQueryObjecti64vNV,
        glMulticastGetQueryObjectui64vNV;

    // NV_half_float
    public final MemorySegment
        glVertex2hNV,
        glVertex2hvNV,
        glVertex3hNV,
        glVertex3hvNV,
        glVertex4hNV,
        glVertex4hvNV,
        glNormal3hNV,
        glNormal3hvNV,
        glColor3hNV,
        glColor3hvNV,
        glColor4hNV,
        glColor4hvNV,
        glTexCoord1hNV,
        glTexCoord1hvNV,
        glTexCoord2hNV,
        glTexCoord2hvNV,
        glTexCoord3hNV,
        glTexCoord3hvNV,
        glTexCoord4hNV,
        glTexCoord4hvNV,
        glMultiTexCoord1hNV,
        glMultiTexCoord1hvNV,
        glMultiTexCoord2hNV,
        glMultiTexCoord2hvNV,
        glMultiTexCoord3hNV,
        glMultiTexCoord3hvNV,
        glMultiTexCoord4hNV,
        glMultiTexCoord4hvNV,
        glFogCoordhNV,
        glFogCoordhvNV,
        glSecondaryColor3hNV,
        glSecondaryColor3hvNV,
        glVertexWeighthNV,
        glVertexWeighthvNV,
        glVertexAttrib1hNV,
        glVertexAttrib1hvNV,
        glVertexAttrib2hNV,
        glVertexAttrib2hvNV,
        glVertexAttrib3hNV,
        glVertexAttrib3hvNV,
        glVertexAttrib4hNV,
        glVertexAttrib4hvNV,
        glVertexAttribs1hvNV,
        glVertexAttribs2hvNV,
        glVertexAttribs3hvNV,
        glVertexAttribs4hvNV;

    // NV_internalformat_sample_query
    public final MemorySegment
        glGetInternalformatSampleivNV;

    // NV_memory_attachment
    public final MemorySegment
        glGetMemoryObjectDetachedResourcesuivNV,
        glResetMemoryObjectParameterNV,
        glTexAttachMemoryNV,
        glBufferAttachMemoryNV,
        glTextureAttachMemoryNV,
        glNamedBufferAttachMemoryNV;

    // NV_memory_object_sparse
    public final MemorySegment
        glBufferPageCommitmentMemNV,
        glNamedBufferPageCommitmentMemNV,
        glTexPageCommitmentMemNV,
        glTexturePageCommitmentMemNV;

    // NV_mesh_shader
    public final MemorySegment
        glDrawMeshTasksNV,
        glDrawMeshTasksIndirectNV,
        glMultiDrawMeshTasksIndirectNV,
        glMultiDrawMeshTasksIndirectCountNV;

    // NV_path_rendering
    public final MemorySegment
        glPathCommandsNV,
        glPathCoordsNV,
        glPathSubCommandsNV,
        glPathSubCoordsNV,
        glPathStringNV,
        glPathGlyphsNV,
        glPathGlyphRangeNV,
        glPathGlyphIndexArrayNV,
        glPathMemoryGlyphIndexArrayNV,
        glCopyPathNV,
        glWeightPathsNV,
        glInterpolatePathsNV,
        glTransformPathNV,
        glPathParameterivNV,
        glPathParameteriNV,
        glPathParameterfvNV,
        glPathParameterfNV,
        glPathDashArrayNV,
        glGenPathsNV,
        glDeletePathsNV,
        glIsPathNV,
        glPathStencilFuncNV,
        glPathStencilDepthOffsetNV,
        glStencilFillPathNV,
        glStencilStrokePathNV,
        glStencilFillPathInstancedNV,
        glStencilStrokePathInstancedNV,
        glPathCoverDepthFuncNV,
        glPathColorGenNV,
        glPathTexGenNV,
        glPathFogGenNV,
        glCoverFillPathNV,
        glCoverStrokePathNV,
        glCoverFillPathInstancedNV,
        glCoverStrokePathInstancedNV,
        glStencilThenCoverFillPathNV,
        glStencilThenCoverStrokePathNV,
        glStencilThenCoverFillPathInstancedNV,
        glStencilThenCoverStrokePathInstancedNV,
        glPathGlyphIndexRangeNV,
        glProgramPathFragmentInputGenNV,
        glGetPathParameterivNV,
        glGetPathParameterfvNV,
        glGetPathCommandsNV,
        glGetPathCoordsNV,
        glGetPathDashArrayNV,
        glGetPathMetricsNV,
        glGetPathMetricRangeNV,
        glGetPathSpacingNV,
        glGetPathColorGenivNV,
        glGetPathColorGenfvNV,
        glGetPathTexGenivNV,
        glGetPathTexGenfvNV,
        glIsPointInFillPathNV,
        glIsPointInStrokePathNV,
        glGetPathLengthNV,
        glPointAlongPathNV,
        glMatrixLoad3x2fNV,
        glMatrixLoad3x3fNV,
        glMatrixLoadTranspose3x3fNV,
        glMatrixMult3x2fNV,
        glMatrixMult3x3fNV,
        glMatrixMultTranspose3x3fNV,
        glGetProgramResourcefvNV;

    // NV_pixel_data_range
    public final MemorySegment
        glPixelDataRangeNV,
        glFlushPixelDataRangeNV;

    // NV_point_sprite
    public final MemorySegment
        glPointParameteriNV,
        glPointParameterivNV;

    // NV_primitive_restart
    public final MemorySegment
        glPrimitiveRestartNV,
        glPrimitiveRestartIndexNV;

    // NV_query_resource
    public final MemorySegment
        glQueryResourceNV;

    // NV_query_resource_tag
    public final MemorySegment
        glGenQueryResourceTagNV,
        glDeleteQueryResourceTagNV,
        glQueryResourceTagNV;

    // NV_sample_locations
    public final MemorySegment
        glFramebufferSampleLocationsfvNV,
        glNamedFramebufferSampleLocationsfvNV,
        glResolveDepthValuesNV;

    // NV_scissor_exclusive
    public final MemorySegment
        glScissorExclusiveArrayvNV,
        glScissorExclusiveNV;

    // NV_shader_buffer_load
    public final MemorySegment
        glMakeBufferResidentNV,
        glMakeBufferNonResidentNV,
        glIsBufferResidentNV,
        glMakeNamedBufferResidentNV,
        glMakeNamedBufferNonResidentNV,
        glIsNamedBufferResidentNV,
        glGetBufferParameterui64vNV,
        glGetNamedBufferParameterui64vNV,
        glGetIntegerui64vNV,
        glUniformui64NV,
        glUniformui64vNV,
        glProgramUniformui64NV,
        glProgramUniformui64vNV;

    // NV_shading_rate_image
    public final MemorySegment
        glBindShadingRateImageNV,
        glShadingRateImagePaletteNV,
        glGetShadingRateImagePaletteNV,
        glShadingRateImageBarrierNV,
        glShadingRateSampleOrderNV,
        glShadingRateSampleOrderCustomNV,
        glGetShadingRateSampleLocationivNV;

    // NV_texture_barrier
    public final MemorySegment
        glTextureBarrierNV;

    // NV_texture_multisample
    public final MemorySegment
        glTexImage2DMultisampleCoverageNV,
        glTexImage3DMultisampleCoverageNV,
        glTextureImage2DMultisampleNV,
        glTextureImage3DMultisampleNV,
        glTextureImage2DMultisampleCoverageNV,
        glTextureImage3DMultisampleCoverageNV;

    // NV_timeline_semaphore
    public final MemorySegment
        glCreateSemaphoresNV,
        glSemaphoreParameterivNV,
        glGetSemaphoreParameterivNV;

    // NV_transform_feedback
    public final MemorySegment
        glBeginTransformFeedbackNV,
        glEndTransformFeedbackNV,
        glTransformFeedbackAttribsNV,
        glBindBufferRangeNV,
        glBindBufferOffsetNV,
        glBindBufferBaseNV,
        glTransformFeedbackVaryingsNV,
        glActiveVaryingNV,
        glGetVaryingLocationNV,
        glGetActiveVaryingNV,
        glGetTransformFeedbackVaryingNV,
        glTransformFeedbackStreamAttribsNV;

    // NV_transform_feedback2
    public final MemorySegment
        glBindTransformFeedbackNV,
        glDeleteTransformFeedbacksNV,
        glGenTransformFeedbacksNV,
        glIsTransformFeedbackNV,
        glPauseTransformFeedbackNV,
        glResumeTransformFeedbackNV,
        glDrawTransformFeedbackNV;

    // NV_vertex_array_range
    public final MemorySegment
        glVertexArrayRangeNV,
        glFlushVertexArrayRangeNV;

    // NV_vertex_attrib_integer_64bit
    public final MemorySegment
        glVertexAttribL1i64NV,
        glVertexAttribL2i64NV,
        glVertexAttribL3i64NV,
        glVertexAttribL4i64NV,
        glVertexAttribL1i64vNV,
        glVertexAttribL2i64vNV,
        glVertexAttribL3i64vNV,
        glVertexAttribL4i64vNV,
        glVertexAttribL1ui64NV,
        glVertexAttribL2ui64NV,
        glVertexAttribL3ui64NV,
        glVertexAttribL4ui64NV,
        glVertexAttribL1ui64vNV,
        glVertexAttribL2ui64vNV,
        glVertexAttribL3ui64vNV,
        glVertexAttribL4ui64vNV,
        glGetVertexAttribLi64vNV,
        glGetVertexAttribLui64vNV,
        glVertexAttribLFormatNV;

    // NV_vertex_buffer_unified_memory
    public final MemorySegment
        glBufferAddressRangeNV,
        glVertexFormatNV,
        glNormalFormatNV,
        glColorFormatNV,
        glIndexFormatNV,
        glTexCoordFormatNV,
        glEdgeFlagFormatNV,
        glSecondaryColorFormatNV,
        glFogCoordFormatNV,
        glVertexAttribFormatNV,
        glVertexAttribIFormatNV,
        glGetIntegerui64i_vNV;

    // NV_viewport_swizzle
    public final MemorySegment
        glViewportSwizzleNV;

    // NVX_conditional_render
    public final MemorySegment
        glBeginConditionalRenderNVX,
        glEndConditionalRenderNVX;

    // NVX_gpu_multicast2
    public final MemorySegment
        glAsyncCopyImageSubDataNVX,
        glAsyncCopyBufferSubDataNVX,
        glUploadGpuMaskNVX,
        glMulticastViewportArrayvNVX,
        glMulticastScissorArrayvNVX,
        glMulticastViewportPositionWScaleNVX;

    // NVX_progress_fence
    public final MemorySegment
        glCreateProgressFenceNVX,
        glSignalSemaphoreui64NVX,
        glWaitSemaphoreui64NVX,
        glClientWaitSemaphoreui64NVX;

    // OVR_multiview
    public final MemorySegment
        glFramebufferTextureMultiviewOVR,
        glNamedFramebufferTextureMultiviewOVR;

    /** When true, {@code GL11} is supported. */
    public final boolean OpenGL11;
    /** When true, {@code GL12} is supported. */
    public final boolean OpenGL12;
    /** When true, {@code GL13} is supported. */
    public final boolean OpenGL13;
    /** When true, {@code GL14} is supported. */
    public final boolean OpenGL14;
    /** When true, {@code GL15} is supported. */
    public final boolean OpenGL15;
    /** When true, {@code GL20} is supported. */
    public final boolean OpenGL20;
    /** When true, {@code GL21} is supported. */
    public final boolean OpenGL21;
    /** When true, {@code GL30} is supported. */
    public final boolean OpenGL30;
    /** When true, {@code GL31} is supported. */
    public final boolean OpenGL31;
    /** When true, {@code GL32} is supported. */
    public final boolean OpenGL32;
    /** When true, {@code GL33} is supported. */
    public final boolean OpenGL33;
    /** When true, {@code GL40} is supported. */
    public final boolean OpenGL40;
    /** When true, {@code GL41} is supported. */
    public final boolean OpenGL41;
    /** When true, {@code GL42} is supported. */
    public final boolean OpenGL42;
    /** When true, {@code GL43} is supported. */
    public final boolean OpenGL43;
    /** When true, {@code GL44} is supported. */
    public final boolean OpenGL44;
    /** When true, {@code GL45} is supported. */
    public final boolean OpenGL45;
    /** When true, {@code GL46} is supported. */
    public final boolean OpenGL46;
    /** When true, {@code 3DFX_texture_compression_FXT1} is supported. */
    public final boolean GL_3DFX_texture_compression_FXT1;
    /** When true, {@code AMD_blend_minmax_factor} is supported. */
    public final boolean GL_AMD_blend_minmax_factor;
    /** When true, {@code AMD_conservative_depth} is supported. */
    public final boolean GL_AMD_conservative_depth;
    /** When true, {@code AMD_debug_output} is supported. */
    public final boolean GL_AMD_debug_output;
    /** When true, {@code AMD_depth_clamp_separate} is supported. */
    public final boolean GL_AMD_depth_clamp_separate;
    /** When true, {@code AMD_draw_buffers_blend} is supported. */
    public final boolean GL_AMD_draw_buffers_blend;
    /** When true, {@code AMD_framebuffer_multisample_advanced} is supported. */
    public final boolean GL_AMD_framebuffer_multisample_advanced;
    /** When true, {@code AMD_framebuffer_sample_positions} is supported. */
    public final boolean GL_AMD_framebuffer_sample_positions;
    /** When true, {@code AMD_gcn_shader} is supported. */
    public final boolean GL_AMD_gcn_shader;
    /** When true, {@code AMD_gpu_shader_half_float} is supported. */
    public final boolean GL_AMD_gpu_shader_half_float;
    /** When true, {@code AMD_gpu_shader_half_float_fetch} is supported. */
    public final boolean GL_AMD_gpu_shader_half_float_fetch;
    /** When true, {@code AMD_gpu_shader_int16} is supported. */
    public final boolean GL_AMD_gpu_shader_int16;
    /** When true, {@code AMD_gpu_shader_int64} is supported. */
    public final boolean GL_AMD_gpu_shader_int64;
    /** When true, {@code AMD_interleaved_elements} is supported. */
    public final boolean GL_AMD_interleaved_elements;
    /** When true, {@code AMD_occlusion_query_event} is supported. */
    public final boolean GL_AMD_occlusion_query_event;
    /** When true, {@code AMD_performance_monitor} is supported. */
    public final boolean GL_AMD_performance_monitor;
    /** When true, {@code AMD_pinned_memory} is supported. */
    public final boolean GL_AMD_pinned_memory;
    /** When true, {@code AMD_query_buffer_object} is supported. */
    public final boolean GL_AMD_query_buffer_object;
    /** When true, {@code AMD_sample_positions} is supported. */
    public final boolean GL_AMD_sample_positions;
    /** When true, {@code AMD_seamless_cubemap_per_texture} is supported. */
    public final boolean GL_AMD_seamless_cubemap_per_texture;
    /** When true, {@code AMD_shader_atomic_counter_ops} is supported. */
    public final boolean GL_AMD_shader_atomic_counter_ops;
    /** When true, {@code AMD_shader_ballot} is supported. */
    public final boolean GL_AMD_shader_ballot;
    /** When true, {@code AMD_shader_explicit_vertex_parameter} is supported. */
    public final boolean GL_AMD_shader_explicit_vertex_parameter;
    /** When true, {@code AMD_shader_image_load_store_lod} is supported. */
    public final boolean GL_AMD_shader_image_load_store_lod;
    /** When true, {@code AMD_shader_stencil_export} is supported. */
    public final boolean GL_AMD_shader_stencil_export;
    /** When true, {@code AMD_shader_trinary_minmax} is supported. */
    public final boolean GL_AMD_shader_trinary_minmax;
    /** When true, {@code AMD_sparse_texture} is supported. */
    public final boolean GL_AMD_sparse_texture;
    /** When true, {@code AMD_stencil_operation_extended} is supported. */
    public final boolean GL_AMD_stencil_operation_extended;
    /** When true, {@code AMD_texture_gather_bias_lod} is supported. */
    public final boolean GL_AMD_texture_gather_bias_lod;
    /** When true, {@code AMD_texture_texture4} is supported. */
    public final boolean GL_AMD_texture_texture4;
    /** When true, {@code AMD_transform_feedback3_lines_triangles} is supported. */
    public final boolean GL_AMD_transform_feedback3_lines_triangles;
    /** When true, {@code AMD_transform_feedback4} is supported. */
    public final boolean GL_AMD_transform_feedback4;
    /** When true, {@code AMD_vertex_shader_layer} is supported. */
    public final boolean GL_AMD_vertex_shader_layer;
    /** When true, {@code AMD_vertex_shader_tessellator} is supported. */
    public final boolean GL_AMD_vertex_shader_tessellator;
    /** When true, {@code AMD_vertex_shader_viewport_index} is supported. */
    public final boolean GL_AMD_vertex_shader_viewport_index;
    /** When true, {@code APPLE_aux_depth_stencil} is supported. */
    public final boolean GL_APPLE_aux_depth_stencil;
    /** When true, {@code APPLE_client_storage} is supported. */
    public final boolean GL_APPLE_client_storage;
    /** When true, {@code APPLE_element_array} is supported. */
    public final boolean GL_APPLE_element_array;
    /** When true, {@code APPLE_fence} is supported. */
    public final boolean GL_APPLE_fence;
    /** When true, {@code APPLE_float_pixels} is supported. */
    public final boolean GL_APPLE_float_pixels;
    /** When true, {@code APPLE_flush_buffer_range} is supported. */
    public final boolean GL_APPLE_flush_buffer_range;
    /** When true, {@code APPLE_object_purgeable} is supported. */
    public final boolean GL_APPLE_object_purgeable;
    /** When true, {@code APPLE_rgb_422} is supported. */
    public final boolean GL_APPLE_rgb_422;
    /** When true, {@code APPLE_row_bytes} is supported. */
    public final boolean GL_APPLE_row_bytes;
    /** When true, {@code APPLE_texture_range} is supported. */
    public final boolean GL_APPLE_texture_range;
    /** When true, {@code APPLE_vertex_array_object} is supported. */
    public final boolean GL_APPLE_vertex_array_object;
    /** When true, {@code APPLE_vertex_array_range} is supported. */
    public final boolean GL_APPLE_vertex_array_range;
    /** When true, {@code APPLE_vertex_program_evaluators} is supported. */
    public final boolean GL_APPLE_vertex_program_evaluators;
    /** When true, {@code APPLE_ycbcr_422} is supported. */
    public final boolean GL_APPLE_ycbcr_422;
    /** When true, {@code ARB_arrays_of_arrays} is supported. */
    public final boolean GL_ARB_arrays_of_arrays;
    /** When true, {@code ARB_base_instance} is supported. */
    public final boolean GL_ARB_base_instance;
    /** When true, {@code ARB_bindless_texture} is supported. */
    public final boolean GL_ARB_bindless_texture;
    /** When true, {@code ARB_blend_func_extended} is supported. */
    public final boolean GL_ARB_blend_func_extended;
    /** When true, {@code ARB_buffer_storage} is supported. */
    public final boolean GL_ARB_buffer_storage;
    /** When true, {@code ARB_cl_event} is supported. */
    public final boolean GL_ARB_cl_event;
    /** When true, {@code ARB_clear_buffer_object} is supported. */
    public final boolean GL_ARB_clear_buffer_object;
    /** When true, {@code ARB_clear_texture} is supported. */
    public final boolean GL_ARB_clear_texture;
    /** When true, {@code ARB_clip_control} is supported. */
    public final boolean GL_ARB_clip_control;
    /** When true, {@code ARB_color_buffer_float} is supported. */
    public final boolean GL_ARB_color_buffer_float;
    /** When true, {@code ARB_compatibility} is supported. */
    public final boolean GL_ARB_compatibility;
    /** When true, {@code ARB_compressed_texture_pixel_storage} is supported. */
    public final boolean GL_ARB_compressed_texture_pixel_storage;
    /** When true, {@code ARB_compute_shader} is supported. */
    public final boolean GL_ARB_compute_shader;
    /** When true, {@code ARB_compute_variable_group_size} is supported. */
    public final boolean GL_ARB_compute_variable_group_size;
    /** When true, {@code ARB_conditional_render_inverted} is supported. */
    public final boolean GL_ARB_conditional_render_inverted;
    /** When true, {@code ARB_conservative_depth} is supported. */
    public final boolean GL_ARB_conservative_depth;
    /** When true, {@code ARB_copy_buffer} is supported. */
    public final boolean GL_ARB_copy_buffer;
    /** When true, {@code ARB_copy_image} is supported. */
    public final boolean GL_ARB_copy_image;
    /** When true, {@code ARB_cull_distance} is supported. */
    public final boolean GL_ARB_cull_distance;
    /** When true, {@code ARB_debug_output} is supported. */
    public final boolean GL_ARB_debug_output;
    /** When true, {@code ARB_depth_buffer_float} is supported. */
    public final boolean GL_ARB_depth_buffer_float;
    /** When true, {@code ARB_depth_clamp} is supported. */
    public final boolean GL_ARB_depth_clamp;
    /** When true, {@code ARB_depth_texture} is supported. */
    public final boolean GL_ARB_depth_texture;
    /** When true, {@code ARB_derivative_control} is supported. */
    public final boolean GL_ARB_derivative_control;
    /** When true, {@code ARB_direct_state_access} is supported. */
    public final boolean GL_ARB_direct_state_access;
    /** When true, {@code ARB_draw_buffers} is supported. */
    public final boolean GL_ARB_draw_buffers;
    /** When true, {@code ARB_draw_buffers_blend} is supported. */
    public final boolean GL_ARB_draw_buffers_blend;
    /** When true, {@code ARB_draw_elements_base_vertex} is supported. */
    public final boolean GL_ARB_draw_elements_base_vertex;
    /** When true, {@code ARB_draw_indirect} is supported. */
    public final boolean GL_ARB_draw_indirect;
    /** When true, {@code ARB_draw_instanced} is supported. */
    public final boolean GL_ARB_draw_instanced;
    /** When true, {@code ARB_enhanced_layouts} is supported. */
    public final boolean GL_ARB_enhanced_layouts;
    /** When true, {@code ARB_ES2_compatibility} is supported. */
    public final boolean GL_ARB_ES2_compatibility;
    /** When true, {@code ARB_ES3_1_compatibility} is supported. */
    public final boolean GL_ARB_ES3_1_compatibility;
    /** When true, {@code ARB_ES3_2_compatibility} is supported. */
    public final boolean GL_ARB_ES3_2_compatibility;
    /** When true, {@code ARB_ES3_compatibility} is supported. */
    public final boolean GL_ARB_ES3_compatibility;
    /** When true, {@code ARB_explicit_attrib_location} is supported. */
    public final boolean GL_ARB_explicit_attrib_location;
    /** When true, {@code ARB_explicit_uniform_location} is supported. */
    public final boolean GL_ARB_explicit_uniform_location;
    /** When true, {@code ARB_fragment_coord_conventions} is supported. */
    public final boolean GL_ARB_fragment_coord_conventions;
    /** When true, {@code ARB_fragment_layer_viewport} is supported. */
    public final boolean GL_ARB_fragment_layer_viewport;
    /** When true, {@code ARB_fragment_program} is supported. */
    public final boolean GL_ARB_fragment_program;
    /** When true, {@code ARB_fragment_program_shadow} is supported. */
    public final boolean GL_ARB_fragment_program_shadow;
    /** When true, {@code ARB_fragment_shader} is supported. */
    public final boolean GL_ARB_fragment_shader;
    /** When true, {@code ARB_fragment_shader_interlock} is supported. */
    public final boolean GL_ARB_fragment_shader_interlock;
    /** When true, {@code ARB_framebuffer_no_attachments} is supported. */
    public final boolean GL_ARB_framebuffer_no_attachments;
    /** When true, {@code ARB_framebuffer_object} is supported. */
    public final boolean GL_ARB_framebuffer_object;
    /** When true, {@code ARB_framebuffer_sRGB} is supported. */
    public final boolean GL_ARB_framebuffer_sRGB;
    /** When true, {@code ARB_geometry_shader4} is supported. */
    public final boolean GL_ARB_geometry_shader4;
    /** When true, {@code ARB_get_program_binary} is supported. */
    public final boolean GL_ARB_get_program_binary;
    /** When true, {@code ARB_get_texture_sub_image} is supported. */
    public final boolean GL_ARB_get_texture_sub_image;
    /** When true, {@code ARB_gl_spirv} is supported. */
    public final boolean GL_ARB_gl_spirv;
    /** When true, {@code ARB_gpu_shader5} is supported. */
    public final boolean GL_ARB_gpu_shader5;
    /** When true, {@code ARB_gpu_shader_fp64} is supported. */
    public final boolean GL_ARB_gpu_shader_fp64;
    /** When true, {@code ARB_gpu_shader_int64} is supported. */
    public final boolean GL_ARB_gpu_shader_int64;
    /** When true, {@code ARB_half_float_pixel} is supported. */
    public final boolean GL_ARB_half_float_pixel;
    /** When true, {@code ARB_half_float_vertex} is supported. */
    public final boolean GL_ARB_half_float_vertex;
    /** When true, {@code ARB_imaging} is supported. */
    public final boolean GL_ARB_imaging;
    /** When true, {@code ARB_indirect_parameters} is supported. */
    public final boolean GL_ARB_indirect_parameters;
    /** When true, {@code ARB_instanced_arrays} is supported. */
    public final boolean GL_ARB_instanced_arrays;
    /** When true, {@code ARB_internalformat_query} is supported. */
    public final boolean GL_ARB_internalformat_query;
    /** When true, {@code ARB_internalformat_query2} is supported. */
    public final boolean GL_ARB_internalformat_query2;
    /** When true, {@code ARB_invalidate_subdata} is supported. */
    public final boolean GL_ARB_invalidate_subdata;
    /** When true, {@code ARB_map_buffer_alignment} is supported. */
    public final boolean GL_ARB_map_buffer_alignment;
    /** When true, {@code ARB_map_buffer_range} is supported. */
    public final boolean GL_ARB_map_buffer_range;
    /** When true, {@code ARB_matrix_palette} is supported. */
    public final boolean GL_ARB_matrix_palette;
    /** When true, {@code ARB_multi_bind} is supported. */
    public final boolean GL_ARB_multi_bind;
    /** When true, {@code ARB_multi_draw_indirect} is supported. */
    public final boolean GL_ARB_multi_draw_indirect;
    /** When true, {@code ARB_multisample} is supported. */
    public final boolean GL_ARB_multisample;
    /** When true, {@code ARB_multitexture} is supported. */
    public final boolean GL_ARB_multitexture;
    /** When true, {@code ARB_occlusion_query} is supported. */
    public final boolean GL_ARB_occlusion_query;
    /** When true, {@code ARB_occlusion_query2} is supported. */
    public final boolean GL_ARB_occlusion_query2;
    /** When true, {@code ARB_parallel_shader_compile} is supported. */
    public final boolean GL_ARB_parallel_shader_compile;
    /** When true, {@code ARB_pipeline_statistics_query} is supported. */
    public final boolean GL_ARB_pipeline_statistics_query;
    /** When true, {@code ARB_pixel_buffer_object} is supported. */
    public final boolean GL_ARB_pixel_buffer_object;
    /** When true, {@code ARB_point_parameters} is supported. */
    public final boolean GL_ARB_point_parameters;
    /** When true, {@code ARB_point_sprite} is supported. */
    public final boolean GL_ARB_point_sprite;
    /** When true, {@code ARB_polygon_offset_clamp} is supported. */
    public final boolean GL_ARB_polygon_offset_clamp;
    /** When true, {@code ARB_post_depth_coverage} is supported. */
    public final boolean GL_ARB_post_depth_coverage;
    /** When true, {@code ARB_program_interface_query} is supported. */
    public final boolean GL_ARB_program_interface_query;
    /** When true, {@code ARB_provoking_vertex} is supported. */
    public final boolean GL_ARB_provoking_vertex;
    /** When true, {@code ARB_query_buffer_object} is supported. */
    public final boolean GL_ARB_query_buffer_object;
    /** When true, {@code ARB_robust_buffer_access_behavior} is supported. */
    public final boolean GL_ARB_robust_buffer_access_behavior;
    /** When true, {@code ARB_robustness} is supported. */
    public final boolean GL_ARB_robustness;
    /** When true, {@code ARB_robustness_application_isolation} is supported. */
    public final boolean GL_ARB_robustness_application_isolation;
    /** When true, {@code ARB_robustness_share_group_isolation} is supported. */
    public final boolean GL_ARB_robustness_share_group_isolation;
    /** When true, {@code ARB_sample_locations} is supported. */
    public final boolean GL_ARB_sample_locations;
    /** When true, {@code ARB_sample_shading} is supported. */
    public final boolean GL_ARB_sample_shading;
    /** When true, {@code ARB_sampler_objects} is supported. */
    public final boolean GL_ARB_sampler_objects;
    /** When true, {@code ARB_seamless_cube_map} is supported. */
    public final boolean GL_ARB_seamless_cube_map;
    /** When true, {@code ARB_seamless_cubemap_per_texture} is supported. */
    public final boolean GL_ARB_seamless_cubemap_per_texture;
    /** When true, {@code ARB_separate_shader_objects} is supported. */
    public final boolean GL_ARB_separate_shader_objects;
    /** When true, {@code ARB_shader_atomic_counter_ops} is supported. */
    public final boolean GL_ARB_shader_atomic_counter_ops;
    /** When true, {@code ARB_shader_atomic_counters} is supported. */
    public final boolean GL_ARB_shader_atomic_counters;
    /** When true, {@code ARB_shader_ballot} is supported. */
    public final boolean GL_ARB_shader_ballot;
    /** When true, {@code ARB_shader_bit_encoding} is supported. */
    public final boolean GL_ARB_shader_bit_encoding;
    /** When true, {@code ARB_shader_clock} is supported. */
    public final boolean GL_ARB_shader_clock;
    /** When true, {@code ARB_shader_draw_parameters} is supported. */
    public final boolean GL_ARB_shader_draw_parameters;
    /** When true, {@code ARB_shader_group_vote} is supported. */
    public final boolean GL_ARB_shader_group_vote;
    /** When true, {@code ARB_shader_image_load_store} is supported. */
    public final boolean GL_ARB_shader_image_load_store;
    /** When true, {@code ARB_shader_image_size} is supported. */
    public final boolean GL_ARB_shader_image_size;
    /** When true, {@code ARB_shader_objects} is supported. */
    public final boolean GL_ARB_shader_objects;
    /** When true, {@code ARB_shader_precision} is supported. */
    public final boolean GL_ARB_shader_precision;
    /** When true, {@code ARB_shader_stencil_export} is supported. */
    public final boolean GL_ARB_shader_stencil_export;
    /** When true, {@code ARB_shader_storage_buffer_object} is supported. */
    public final boolean GL_ARB_shader_storage_buffer_object;
    /** When true, {@code ARB_shader_subroutine} is supported. */
    public final boolean GL_ARB_shader_subroutine;
    /** When true, {@code ARB_shader_texture_image_samples} is supported. */
    public final boolean GL_ARB_shader_texture_image_samples;
    /** When true, {@code ARB_shader_texture_lod} is supported. */
    public final boolean GL_ARB_shader_texture_lod;
    /** When true, {@code ARB_shader_viewport_layer_array} is supported. */
    public final boolean GL_ARB_shader_viewport_layer_array;
    /** When true, {@code ARB_shading_language_100} is supported. */
    public final boolean GL_ARB_shading_language_100;
    /** When true, {@code ARB_shading_language_420pack} is supported. */
    public final boolean GL_ARB_shading_language_420pack;
    /** When true, {@code ARB_shading_language_include} is supported. */
    public final boolean GL_ARB_shading_language_include;
    /** When true, {@code ARB_shading_language_packing} is supported. */
    public final boolean GL_ARB_shading_language_packing;
    /** When true, {@code ARB_shadow} is supported. */
    public final boolean GL_ARB_shadow;
    /** When true, {@code ARB_shadow_ambient} is supported. */
    public final boolean GL_ARB_shadow_ambient;
    /** When true, {@code ARB_sparse_buffer} is supported. */
    public final boolean GL_ARB_sparse_buffer;
    /** When true, {@code ARB_sparse_texture} is supported. */
    public final boolean GL_ARB_sparse_texture;
    /** When true, {@code ARB_sparse_texture2} is supported. */
    public final boolean GL_ARB_sparse_texture2;
    /** When true, {@code ARB_sparse_texture_clamp} is supported. */
    public final boolean GL_ARB_sparse_texture_clamp;
    /** When true, {@code ARB_spirv_extensions} is supported. */
    public final boolean GL_ARB_spirv_extensions;
    /** When true, {@code ARB_stencil_texturing} is supported. */
    public final boolean GL_ARB_stencil_texturing;
    /** When true, {@code ARB_sync} is supported. */
    public final boolean GL_ARB_sync;
    /** When true, {@code ARB_tessellation_shader} is supported. */
    public final boolean GL_ARB_tessellation_shader;
    /** When true, {@code ARB_texture_barrier} is supported. */
    public final boolean GL_ARB_texture_barrier;
    /** When true, {@code ARB_texture_border_clamp} is supported. */
    public final boolean GL_ARB_texture_border_clamp;
    /** When true, {@code ARB_texture_buffer_object} is supported. */
    public final boolean GL_ARB_texture_buffer_object;
    /** When true, {@code ARB_texture_buffer_object_rgb32} is supported. */
    public final boolean GL_ARB_texture_buffer_object_rgb32;
    /** When true, {@code ARB_texture_buffer_range} is supported. */
    public final boolean GL_ARB_texture_buffer_range;
    /** When true, {@code ARB_texture_compression} is supported. */
    public final boolean GL_ARB_texture_compression;
    /** When true, {@code ARB_texture_compression_bptc} is supported. */
    public final boolean GL_ARB_texture_compression_bptc;
    /** When true, {@code ARB_texture_compression_rgtc} is supported. */
    public final boolean GL_ARB_texture_compression_rgtc;
    /** When true, {@code ARB_texture_cube_map} is supported. */
    public final boolean GL_ARB_texture_cube_map;
    /** When true, {@code ARB_texture_cube_map_array} is supported. */
    public final boolean GL_ARB_texture_cube_map_array;
    /** When true, {@code ARB_texture_env_add} is supported. */
    public final boolean GL_ARB_texture_env_add;
    /** When true, {@code ARB_texture_env_combine} is supported. */
    public final boolean GL_ARB_texture_env_combine;
    /** When true, {@code ARB_texture_env_crossbar} is supported. */
    public final boolean GL_ARB_texture_env_crossbar;
    /** When true, {@code ARB_texture_env_dot3} is supported. */
    public final boolean GL_ARB_texture_env_dot3;
    /** When true, {@code ARB_texture_filter_anisotropic} is supported. */
    public final boolean GL_ARB_texture_filter_anisotropic;
    /** When true, {@code ARB_texture_filter_minmax} is supported. */
    public final boolean GL_ARB_texture_filter_minmax;
    /** When true, {@code ARB_texture_float} is supported. */
    public final boolean GL_ARB_texture_float;
    /** When true, {@code ARB_texture_gather} is supported. */
    public final boolean GL_ARB_texture_gather;
    /** When true, {@code ARB_texture_mirror_clamp_to_edge} is supported. */
    public final boolean GL_ARB_texture_mirror_clamp_to_edge;
    /** When true, {@code ARB_texture_mirrored_repeat} is supported. */
    public final boolean GL_ARB_texture_mirrored_repeat;
    /** When true, {@code ARB_texture_multisample} is supported. */
    public final boolean GL_ARB_texture_multisample;
    /** When true, {@code ARB_texture_non_power_of_two} is supported. */
    public final boolean GL_ARB_texture_non_power_of_two;
    /** When true, {@code ARB_texture_query_levels} is supported. */
    public final boolean GL_ARB_texture_query_levels;
    /** When true, {@code ARB_texture_query_lod} is supported. */
    public final boolean GL_ARB_texture_query_lod;
    /** When true, {@code ARB_texture_rectangle} is supported. */
    public final boolean GL_ARB_texture_rectangle;
    /** When true, {@code ARB_texture_rg} is supported. */
    public final boolean GL_ARB_texture_rg;
    /** When true, {@code ARB_texture_rgb10_a2ui} is supported. */
    public final boolean GL_ARB_texture_rgb10_a2ui;
    /** When true, {@code ARB_texture_stencil8} is supported. */
    public final boolean GL_ARB_texture_stencil8;
    /** When true, {@code ARB_texture_storage} is supported. */
    public final boolean GL_ARB_texture_storage;
    /** When true, {@code ARB_texture_storage_multisample} is supported. */
    public final boolean GL_ARB_texture_storage_multisample;
    /** When true, {@code ARB_texture_swizzle} is supported. */
    public final boolean GL_ARB_texture_swizzle;
    /** When true, {@code ARB_texture_view} is supported. */
    public final boolean GL_ARB_texture_view;
    /** When true, {@code ARB_timer_query} is supported. */
    public final boolean GL_ARB_timer_query;
    /** When true, {@code ARB_transform_feedback2} is supported. */
    public final boolean GL_ARB_transform_feedback2;
    /** When true, {@code ARB_transform_feedback3} is supported. */
    public final boolean GL_ARB_transform_feedback3;
    /** When true, {@code ARB_transform_feedback_instanced} is supported. */
    public final boolean GL_ARB_transform_feedback_instanced;
    /** When true, {@code ARB_transform_feedback_overflow_query} is supported. */
    public final boolean GL_ARB_transform_feedback_overflow_query;
    /** When true, {@code ARB_transpose_matrix} is supported. */
    public final boolean GL_ARB_transpose_matrix;
    /** When true, {@code ARB_uniform_buffer_object} is supported. */
    public final boolean GL_ARB_uniform_buffer_object;
    /** When true, {@code ARB_vertex_array_bgra} is supported. */
    public final boolean GL_ARB_vertex_array_bgra;
    /** When true, {@code ARB_vertex_array_object} is supported. */
    public final boolean GL_ARB_vertex_array_object;
    /** When true, {@code ARB_vertex_attrib_64bit} is supported. */
    public final boolean GL_ARB_vertex_attrib_64bit;
    /** When true, {@code ARB_vertex_attrib_binding} is supported. */
    public final boolean GL_ARB_vertex_attrib_binding;
    /** When true, {@code ARB_vertex_blend} is supported. */
    public final boolean GL_ARB_vertex_blend;
    /** When true, {@code ARB_vertex_buffer_object} is supported. */
    public final boolean GL_ARB_vertex_buffer_object;
    /** When true, {@code ARB_vertex_program} is supported. */
    public final boolean GL_ARB_vertex_program;
    /** When true, {@code ARB_vertex_shader} is supported. */
    public final boolean GL_ARB_vertex_shader;
    /** When true, {@code ARB_vertex_type_10f_11f_11f_rev} is supported. */
    public final boolean GL_ARB_vertex_type_10f_11f_11f_rev;
    /** When true, {@code ARB_vertex_type_2_10_10_10_rev} is supported. */
    public final boolean GL_ARB_vertex_type_2_10_10_10_rev;
    /** When true, {@code ARB_viewport_array} is supported. */
    public final boolean GL_ARB_viewport_array;
    /** When true, {@code ARB_window_pos} is supported. */
    public final boolean GL_ARB_window_pos;
    /** When true, {@code ATI_meminfo} is supported. */
    public final boolean GL_ATI_meminfo;
    /** When true, {@code ATI_shader_texture_lod} is supported. */
    public final boolean GL_ATI_shader_texture_lod;
    /** When true, {@code ATI_texture_compression_3dc} is supported. */
    public final boolean GL_ATI_texture_compression_3dc;
    /** When true, {@code EXT_422_pixels} is supported. */
    public final boolean GL_EXT_422_pixels;
    /** When true, {@code EXT_abgr} is supported. */
    public final boolean GL_EXT_abgr;
    /** When true, {@code EXT_bgra} is supported. */
    public final boolean GL_EXT_bgra;
    /** When true, {@code EXT_bindable_uniform} is supported. */
    public final boolean GL_EXT_bindable_uniform;
    /** When true, {@code EXT_blend_color} is supported. */
    public final boolean GL_EXT_blend_color;
    /** When true, {@code EXT_blend_equation_separate} is supported. */
    public final boolean GL_EXT_blend_equation_separate;
    /** When true, {@code EXT_blend_func_separate} is supported. */
    public final boolean GL_EXT_blend_func_separate;
    /** When true, {@code EXT_blend_minmax} is supported. */
    public final boolean GL_EXT_blend_minmax;
    /** When true, {@code EXT_blend_subtract} is supported. */
    public final boolean GL_EXT_blend_subtract;
    /** When true, {@code EXT_clip_volume_hint} is supported. */
    public final boolean GL_EXT_clip_volume_hint;
    /** When true, {@code EXT_compiled_vertex_array} is supported. */
    public final boolean GL_EXT_compiled_vertex_array;
    /** When true, {@code EXT_debug_label} is supported. */
    public final boolean GL_EXT_debug_label;
    /** When true, {@code EXT_debug_marker} is supported. */
    public final boolean GL_EXT_debug_marker;
    /** When true, {@code EXT_depth_bounds_test} is supported. */
    public final boolean GL_EXT_depth_bounds_test;
    /** When true, {@code EXT_direct_state_access} is supported. */
    public final boolean GL_EXT_direct_state_access;
    /** When true, {@code EXT_draw_buffers2} is supported. */
    public final boolean GL_EXT_draw_buffers2;
    /** When true, {@code EXT_draw_instanced} is supported. */
    public final boolean GL_EXT_draw_instanced;
    /** When true, {@code EXT_EGL_image_storage} is supported. */
    public final boolean GL_EXT_EGL_image_storage;
    /** When true, {@code EXT_EGL_sync} is supported. */
    public final boolean GL_EXT_EGL_sync;
    /** When true, {@code EXT_external_buffer} is supported. */
    public final boolean GL_EXT_external_buffer;
    /** When true, {@code EXT_fragment_shading_rate} is supported. */
    public final boolean GL_EXT_fragment_shading_rate;
    /** When true, {@code EXT_fragment_shading_rate_attachment} is supported. */
    public final boolean GL_EXT_fragment_shading_rate_attachment;
    /** When true, {@code EXT_fragment_shading_rate_primitive} is supported. */
    public final boolean GL_EXT_fragment_shading_rate_primitive;
    /** When true, {@code EXT_framebuffer_blit} is supported. */
    public final boolean GL_EXT_framebuffer_blit;
    /** When true, {@code EXT_framebuffer_blit_layers} is supported. */
    public final boolean GL_EXT_framebuffer_blit_layers;
    /** When true, {@code EXT_framebuffer_multisample} is supported. */
    public final boolean GL_EXT_framebuffer_multisample;
    /** When true, {@code EXT_framebuffer_multisample_blit_scaled} is supported. */
    public final boolean GL_EXT_framebuffer_multisample_blit_scaled;
    /** When true, {@code EXT_framebuffer_object} is supported. */
    public final boolean GL_EXT_framebuffer_object;
    /** When true, {@code EXT_framebuffer_sRGB} is supported. */
    public final boolean GL_EXT_framebuffer_sRGB;
    /** When true, {@code EXT_geometry_shader4} is supported. */
    public final boolean GL_EXT_geometry_shader4;
    /** When true, {@code EXT_gpu_program_parameters} is supported. */
    public final boolean GL_EXT_gpu_program_parameters;
    /** When true, {@code EXT_gpu_shader4} is supported. */
    public final boolean GL_EXT_gpu_shader4;
    /** When true, {@code EXT_memory_object} is supported. */
    public final boolean GL_EXT_memory_object;
    /** When true, {@code EXT_memory_object_fd} is supported. */
    public final boolean GL_EXT_memory_object_fd;
    /** When true, {@code EXT_memory_object_win32} is supported. */
    public final boolean GL_EXT_memory_object_win32;
    /** When true, {@code EXT_mesh_shader} is supported. */
    public final boolean GL_EXT_mesh_shader;
    /** When true, {@code EXT_multiview_tessellation_geometry_shader} is supported. */
    public final boolean GL_EXT_multiview_tessellation_geometry_shader;
    /** When true, {@code EXT_multiview_texture_multisample} is supported. */
    public final boolean GL_EXT_multiview_texture_multisample;
    /** When true, {@code EXT_multiview_timer_query} is supported. */
    public final boolean GL_EXT_multiview_timer_query;
    /** When true, {@code EXT_packed_depth_stencil} is supported. */
    public final boolean GL_EXT_packed_depth_stencil;
    /** When true, {@code EXT_packed_float} is supported. */
    public final boolean GL_EXT_packed_float;
    /** When true, {@code EXT_pixel_buffer_object} is supported. */
    public final boolean GL_EXT_pixel_buffer_object;
    /** When true, {@code EXT_point_parameters} is supported. */
    public final boolean GL_EXT_point_parameters;
    /** When true, {@code EXT_polygon_offset_clamp} is supported. */
    public final boolean GL_EXT_polygon_offset_clamp;
    /** When true, {@code EXT_post_depth_coverage} is supported. */
    public final boolean GL_EXT_post_depth_coverage;
    /** When true, {@code EXT_provoking_vertex} is supported. */
    public final boolean GL_EXT_provoking_vertex;
    /** When true, {@code EXT_raster_multisample} is supported. */
    public final boolean GL_EXT_raster_multisample;
    /** When true, {@code EXT_secondary_color} is supported. */
    public final boolean GL_EXT_secondary_color;
    /** When true, {@code EXT_semaphore} is supported. */
    public final boolean GL_EXT_semaphore;
    /** When true, {@code EXT_semaphore_fd} is supported. */
    public final boolean GL_EXT_semaphore_fd;
    /** When true, {@code EXT_semaphore_win32} is supported. */
    public final boolean GL_EXT_semaphore_win32;
    /** When true, {@code EXT_separate_shader_objects} is supported. */
    public final boolean GL_EXT_separate_shader_objects;
    /** When true, {@code EXT_shader_framebuffer_fetch} is supported. */
    public final boolean GL_EXT_shader_framebuffer_fetch;
    /** When true, {@code EXT_shader_framebuffer_fetch_non_coherent} is supported. */
    public final boolean GL_EXT_shader_framebuffer_fetch_non_coherent;
    /** When true, {@code EXT_shader_image_load_formatted} is supported. */
    public final boolean GL_EXT_shader_image_load_formatted;
    /** When true, {@code EXT_shader_image_load_store} is supported. */
    public final boolean GL_EXT_shader_image_load_store;
    /** When true, {@code EXT_shader_integer_mix} is supported. */
    public final boolean GL_EXT_shader_integer_mix;
    /** When true, {@code EXT_shader_realtime_clock} is supported. */
    public final boolean GL_EXT_shader_realtime_clock;
    /** When true, {@code EXT_shader_samples_identical} is supported. */
    public final boolean GL_EXT_shader_samples_identical;
    /** When true, {@code EXT_shader_texture_samples} is supported. */
    public final boolean GL_EXT_shader_texture_samples;
    /** When true, {@code EXT_shadow_funcs} is supported. */
    public final boolean GL_EXT_shadow_funcs;
    /** When true, {@code EXT_shared_texture_palette} is supported. */
    public final boolean GL_EXT_shared_texture_palette;
    /** When true, {@code EXT_sparse_texture2} is supported. */
    public final boolean GL_EXT_sparse_texture2;
    /** When true, {@code EXT_stencil_clear_tag} is supported. */
    public final boolean GL_EXT_stencil_clear_tag;
    /** When true, {@code EXT_stencil_two_side} is supported. */
    public final boolean GL_EXT_stencil_two_side;
    /** When true, {@code EXT_stencil_wrap} is supported. */
    public final boolean GL_EXT_stencil_wrap;
    /** When true, {@code EXT_texture_array} is supported. */
    public final boolean GL_EXT_texture_array;
    /** When true, {@code EXT_texture_buffer_object} is supported. */
    public final boolean GL_EXT_texture_buffer_object;
    /** When true, {@code EXT_texture_compression_latc} is supported. */
    public final boolean GL_EXT_texture_compression_latc;
    /** When true, {@code EXT_texture_compression_rgtc} is supported. */
    public final boolean GL_EXT_texture_compression_rgtc;
    /** When true, {@code EXT_texture_compression_s3tc} is supported. */
    public final boolean GL_EXT_texture_compression_s3tc;
    /** When true, {@code EXT_texture_filter_anisotropic} is supported. */
    public final boolean GL_EXT_texture_filter_anisotropic;
    /** When true, {@code EXT_texture_filter_minmax} is supported. */
    public final boolean GL_EXT_texture_filter_minmax;
    /** When true, {@code EXT_texture_integer} is supported. */
    public final boolean GL_EXT_texture_integer;
    /** When true, {@code EXT_texture_mirror_clamp} is supported. */
    public final boolean GL_EXT_texture_mirror_clamp;
    /** When true, {@code EXT_texture_shadow_lod} is supported. */
    public final boolean GL_EXT_texture_shadow_lod;
    /** When true, {@code EXT_texture_shared_exponent} is supported. */
    public final boolean GL_EXT_texture_shared_exponent;
    /** When true, {@code EXT_texture_snorm} is supported. */
    public final boolean GL_EXT_texture_snorm;
    /** When true, {@code EXT_texture_sRGB} is supported. */
    public final boolean GL_EXT_texture_sRGB;
    /** When true, {@code EXT_texture_sRGB_decode} is supported. */
    public final boolean GL_EXT_texture_sRGB_decode;
    /** When true, {@code EXT_texture_sRGB_R8} is supported. */
    public final boolean GL_EXT_texture_sRGB_R8;
    /** When true, {@code EXT_texture_sRGB_RG8} is supported. */
    public final boolean GL_EXT_texture_sRGB_RG8;
    /** When true, {@code EXT_texture_storage} is supported. */
    public final boolean GL_EXT_texture_storage;
    /** When true, {@code EXT_texture_swizzle} is supported. */
    public final boolean GL_EXT_texture_swizzle;
    /** When true, {@code EXT_timer_query} is supported. */
    public final boolean GL_EXT_timer_query;
    /** When true, {@code EXT_transform_feedback} is supported. */
    public final boolean GL_EXT_transform_feedback;
    /** When true, {@code EXT_vertex_array_bgra} is supported. */
    public final boolean GL_EXT_vertex_array_bgra;
    /** When true, {@code EXT_vertex_attrib_64bit} is supported. */
    public final boolean GL_EXT_vertex_attrib_64bit;
    /** When true, {@code EXT_win32_keyed_mutex} is supported. */
    public final boolean GL_EXT_win32_keyed_mutex;
    /** When true, {@code EXT_window_rectangles} is supported. */
    public final boolean GL_EXT_window_rectangles;
    /** When true, {@code EXT_x11_sync_object} is supported. */
    public final boolean GL_EXT_x11_sync_object;
    /** When true, {@code GREMEDY_frame_terminator} is supported. */
    public final boolean GL_GREMEDY_frame_terminator;
    /** When true, {@code GREMEDY_string_marker} is supported. */
    public final boolean GL_GREMEDY_string_marker;
    /** When true, {@code INTEL_blackhole_render} is supported. */
    public final boolean GL_INTEL_blackhole_render;
    /** When true, {@code INTEL_conservative_rasterization} is supported. */
    public final boolean GL_INTEL_conservative_rasterization;
    /** When true, {@code INTEL_fragment_shader_ordering} is supported. */
    public final boolean GL_INTEL_fragment_shader_ordering;
    /** When true, {@code INTEL_framebuffer_CMAA} is supported. */
    public final boolean GL_INTEL_framebuffer_CMAA;
    /** When true, {@code INTEL_map_texture} is supported. */
    public final boolean GL_INTEL_map_texture;
    /** When true, {@code INTEL_performance_query} is supported. */
    public final boolean GL_INTEL_performance_query;
    /** When true, {@code INTEL_shader_integer_functions2} is supported. */
    public final boolean GL_INTEL_shader_integer_functions2;
    /** When true, {@code KHR_blend_equation_advanced} is supported. */
    public final boolean GL_KHR_blend_equation_advanced;
    /** When true, {@code KHR_blend_equation_advanced_coherent} is supported. */
    public final boolean GL_KHR_blend_equation_advanced_coherent;
    /** When true, {@code KHR_context_flush_control} is supported. */
    public final boolean GL_KHR_context_flush_control;
    /** When true, {@code KHR_debug} is supported. */
    public final boolean GL_KHR_debug;
    /** When true, {@code KHR_no_error} is supported. */
    public final boolean GL_KHR_no_error;
    /** When true, {@code KHR_parallel_shader_compile} is supported. */
    public final boolean GL_KHR_parallel_shader_compile;
    /** When true, {@code KHR_robust_buffer_access_behavior} is supported. */
    public final boolean GL_KHR_robust_buffer_access_behavior;
    /** When true, {@code KHR_robustness} is supported. */
    public final boolean GL_KHR_robustness;
    /** When true, {@code KHR_shader_subgroup} is supported. */
    public final boolean GL_KHR_shader_subgroup;
    /** When true, {@code KHR_texture_compression_astc_hdr} is supported. */
    public final boolean GL_KHR_texture_compression_astc_hdr;
    /** When true, {@code KHR_texture_compression_astc_ldr} is supported. */
    public final boolean GL_KHR_texture_compression_astc_ldr;
    /** When true, {@code KHR_texture_compression_astc_sliced_3d} is supported. */
    public final boolean GL_KHR_texture_compression_astc_sliced_3d;
    /** When true, {@code MESA_framebuffer_flip_x} is supported. */
    public final boolean GL_MESA_framebuffer_flip_x;
    /** When true, {@code MESA_framebuffer_flip_y} is supported. */
    public final boolean GL_MESA_framebuffer_flip_y;
    /** When true, {@code MESA_framebuffer_swap_xy} is supported. */
    public final boolean GL_MESA_framebuffer_swap_xy;
    /** When true, {@code MESA_tile_raster_order} is supported. */
    public final boolean GL_MESA_tile_raster_order;
    /** When true, {@code NV_alpha_to_coverage_dither_control} is supported. */
    public final boolean GL_NV_alpha_to_coverage_dither_control;
    /** When true, {@code NV_bindless_multi_draw_indirect} is supported. */
    public final boolean GL_NV_bindless_multi_draw_indirect;
    /** When true, {@code NV_bindless_multi_draw_indirect_count} is supported. */
    public final boolean GL_NV_bindless_multi_draw_indirect_count;
    /** When true, {@code NV_bindless_texture} is supported. */
    public final boolean GL_NV_bindless_texture;
    /** When true, {@code NV_blend_equation_advanced} is supported. */
    public final boolean GL_NV_blend_equation_advanced;
    /** When true, {@code NV_blend_equation_advanced_coherent} is supported. */
    public final boolean GL_NV_blend_equation_advanced_coherent;
    /** When true, {@code NV_blend_minmax_factor} is supported. */
    public final boolean GL_NV_blend_minmax_factor;
    /** When true, {@code NV_blend_square} is supported. */
    public final boolean GL_NV_blend_square;
    /** When true, {@code NV_clip_space_w_scaling} is supported. */
    public final boolean GL_NV_clip_space_w_scaling;
    /** When true, {@code NV_command_list} is supported. */
    public final boolean GL_NV_command_list;
    /** When true, {@code NV_compute_shader_derivatives} is supported. */
    public final boolean GL_NV_compute_shader_derivatives;
    /** When true, {@code NV_conditional_render} is supported. */
    public final boolean GL_NV_conditional_render;
    /** When true, {@code NV_conservative_raster} is supported. */
    public final boolean GL_NV_conservative_raster;
    /** When true, {@code NV_conservative_raster_dilate} is supported. */
    public final boolean GL_NV_conservative_raster_dilate;
    /** When true, {@code NV_conservative_raster_pre_snap} is supported. */
    public final boolean GL_NV_conservative_raster_pre_snap;
    /** When true, {@code NV_conservative_raster_pre_snap_triangles} is supported. */
    public final boolean GL_NV_conservative_raster_pre_snap_triangles;
    /** When true, {@code NV_conservative_raster_underestimation} is supported. */
    public final boolean GL_NV_conservative_raster_underestimation;
    /** When true, {@code NV_copy_depth_to_color} is supported. */
    public final boolean GL_NV_copy_depth_to_color;
    /** When true, {@code NV_copy_image} is supported. */
    public final boolean GL_NV_copy_image;
    /** When true, {@code NV_deep_texture3D} is supported. */
    public final boolean GL_NV_deep_texture3D;
    /** When true, {@code NV_depth_buffer_float} is supported. */
    public final boolean GL_NV_depth_buffer_float;
    /** When true, {@code NV_depth_clamp} is supported. */
    public final boolean GL_NV_depth_clamp;
    /** When true, {@code NV_draw_texture} is supported. */
    public final boolean GL_NV_draw_texture;
    /** When true, {@code NV_draw_vulkan_image} is supported. */
    public final boolean GL_NV_draw_vulkan_image;
    /** When true, {@code NV_ES3_1_compatibility} is supported. */
    public final boolean GL_NV_ES3_1_compatibility;
    /** When true, {@code NV_explicit_multisample} is supported. */
    public final boolean GL_NV_explicit_multisample;
    /** When true, {@code NV_fence} is supported. */
    public final boolean GL_NV_fence;
    /** When true, {@code NV_fill_rectangle} is supported. */
    public final boolean GL_NV_fill_rectangle;
    /** When true, {@code NV_float_buffer} is supported. */
    public final boolean GL_NV_float_buffer;
    /** When true, {@code NV_fog_distance} is supported. */
    public final boolean GL_NV_fog_distance;
    /** When true, {@code NV_fragment_coverage_to_color} is supported. */
    public final boolean GL_NV_fragment_coverage_to_color;
    /** When true, {@code NV_fragment_program4} is supported. */
    public final boolean GL_NV_fragment_program4;
    /** When true, {@code NV_fragment_program_option} is supported. */
    public final boolean GL_NV_fragment_program_option;
    /** When true, {@code NV_fragment_shader_barycentric} is supported. */
    public final boolean GL_NV_fragment_shader_barycentric;
    /** When true, {@code NV_fragment_shader_interlock} is supported. */
    public final boolean GL_NV_fragment_shader_interlock;
    /** When true, {@code NV_framebuffer_mixed_samples} is supported. */
    public final boolean GL_NV_framebuffer_mixed_samples;
    /** When true, {@code NV_framebuffer_multisample_coverage} is supported. */
    public final boolean GL_NV_framebuffer_multisample_coverage;
    /** When true, {@code NV_geometry_shader4} is supported. */
    public final boolean GL_NV_geometry_shader4;
    /** When true, {@code NV_geometry_shader_passthrough} is supported. */
    public final boolean GL_NV_geometry_shader_passthrough;
    /** When true, {@code NV_gpu_multicast} is supported. */
    public final boolean GL_NV_gpu_multicast;
    /** When true, {@code NV_gpu_shader5} is supported. */
    public final boolean GL_NV_gpu_shader5;
    /** When true, {@code NV_half_float} is supported. */
    public final boolean GL_NV_half_float;
    /** When true, {@code NV_internalformat_sample_query} is supported. */
    public final boolean GL_NV_internalformat_sample_query;
    /** When true, {@code NV_light_max_exponent} is supported. */
    public final boolean GL_NV_light_max_exponent;
    /** When true, {@code NV_memory_attachment} is supported. */
    public final boolean GL_NV_memory_attachment;
    /** When true, {@code NV_memory_object_sparse} is supported. */
    public final boolean GL_NV_memory_object_sparse;
    /** When true, {@code NV_mesh_shader} is supported. */
    public final boolean GL_NV_mesh_shader;
    /** When true, {@code NV_multisample_coverage} is supported. */
    public final boolean GL_NV_multisample_coverage;
    /** When true, {@code NV_multisample_filter_hint} is supported. */
    public final boolean GL_NV_multisample_filter_hint;
    /** When true, {@code NV_packed_depth_stencil} is supported. */
    public final boolean GL_NV_packed_depth_stencil;
    /** When true, {@code NV_path_rendering} is supported. */
    public final boolean GL_NV_path_rendering;
    /** When true, {@code NV_path_rendering_shared_edge} is supported. */
    public final boolean GL_NV_path_rendering_shared_edge;
    /** When true, {@code NV_pixel_data_range} is supported. */
    public final boolean GL_NV_pixel_data_range;
    /** When true, {@code NV_point_sprite} is supported. */
    public final boolean GL_NV_point_sprite;
    /** When true, {@code NV_primitive_restart} is supported. */
    public final boolean GL_NV_primitive_restart;
    /** When true, {@code NV_primitive_shading_rate} is supported. */
    public final boolean GL_NV_primitive_shading_rate;
    /** When true, {@code NV_query_resource} is supported. */
    public final boolean GL_NV_query_resource;
    /** When true, {@code NV_query_resource_tag} is supported. */
    public final boolean GL_NV_query_resource_tag;
    /** When true, {@code NV_representative_fragment_test} is supported. */
    public final boolean GL_NV_representative_fragment_test;
    /** When true, {@code NV_robustness_video_memory_purge} is supported. */
    public final boolean GL_NV_robustness_video_memory_purge;
    /** When true, {@code NV_sample_locations} is supported. */
    public final boolean GL_NV_sample_locations;
    /** When true, {@code NV_sample_mask_override_coverage} is supported. */
    public final boolean GL_NV_sample_mask_override_coverage;
    /** When true, {@code NV_scissor_exclusive} is supported. */
    public final boolean GL_NV_scissor_exclusive;
    /** When true, {@code NV_shader_atomic_float} is supported. */
    public final boolean GL_NV_shader_atomic_float;
    /** When true, {@code NV_shader_atomic_float64} is supported. */
    public final boolean GL_NV_shader_atomic_float64;
    /** When true, {@code NV_shader_atomic_fp16_vector} is supported. */
    public final boolean GL_NV_shader_atomic_fp16_vector;
    /** When true, {@code NV_shader_atomic_int64} is supported. */
    public final boolean GL_NV_shader_atomic_int64;
    /** When true, {@code NV_shader_buffer_load} is supported. */
    public final boolean GL_NV_shader_buffer_load;
    /** When true, {@code NV_shader_buffer_store} is supported. */
    public final boolean GL_NV_shader_buffer_store;
    /** When true, {@code NV_shader_subgroup_partitioned} is supported. */
    public final boolean GL_NV_shader_subgroup_partitioned;
    /** When true, {@code NV_shader_texture_footprint} is supported. */
    public final boolean GL_NV_shader_texture_footprint;
    /** When true, {@code NV_shader_thread_group} is supported. */
    public final boolean GL_NV_shader_thread_group;
    /** When true, {@code NV_shader_thread_shuffle} is supported. */
    public final boolean GL_NV_shader_thread_shuffle;
    /** When true, {@code NV_shading_rate_image} is supported. */
    public final boolean GL_NV_shading_rate_image;
    /** When true, {@code NV_stereo_view_rendering} is supported. */
    public final boolean GL_NV_stereo_view_rendering;
    /** When true, {@code NV_texgen_reflection} is supported. */
    public final boolean GL_NV_texgen_reflection;
    /** When true, {@code NV_texture_barrier} is supported. */
    public final boolean GL_NV_texture_barrier;
    /** When true, {@code NV_texture_compression_vtc} is supported. */
    public final boolean GL_NV_texture_compression_vtc;
    /** When true, {@code NV_texture_multisample} is supported. */
    public final boolean GL_NV_texture_multisample;
    /** When true, {@code NV_texture_rectangle_compressed} is supported. */
    public final boolean GL_NV_texture_rectangle_compressed;
    /** When true, {@code NV_texture_shader} is supported. */
    public final boolean GL_NV_texture_shader;
    /** When true, {@code NV_texture_shader2} is supported. */
    public final boolean GL_NV_texture_shader2;
    /** When true, {@code NV_texture_shader3} is supported. */
    public final boolean GL_NV_texture_shader3;
    /** When true, {@code NV_timeline_semaphore} is supported. */
    public final boolean GL_NV_timeline_semaphore;
    /** When true, {@code NV_transform_feedback} is supported. */
    public final boolean GL_NV_transform_feedback;
    /** When true, {@code NV_transform_feedback2} is supported. */
    public final boolean GL_NV_transform_feedback2;
    /** When true, {@code NV_uniform_buffer_std430_layout} is supported. */
    public final boolean GL_NV_uniform_buffer_std430_layout;
    /** When true, {@code NV_uniform_buffer_unified_memory} is supported. */
    public final boolean GL_NV_uniform_buffer_unified_memory;
    /** When true, {@code NV_vertex_array_range} is supported. */
    public final boolean GL_NV_vertex_array_range;
    /** When true, {@code NV_vertex_array_range2} is supported. */
    public final boolean GL_NV_vertex_array_range2;
    /** When true, {@code NV_vertex_attrib_integer_64bit} is supported. */
    public final boolean GL_NV_vertex_attrib_integer_64bit;
    /** When true, {@code NV_vertex_buffer_unified_memory} is supported. */
    public final boolean GL_NV_vertex_buffer_unified_memory;
    /** When true, {@code NV_viewport_array2} is supported. */
    public final boolean GL_NV_viewport_array2;
    /** When true, {@code NV_viewport_swizzle} is supported. */
    public final boolean GL_NV_viewport_swizzle;
    /** When true, {@code NVX_blend_equation_advanced_multi_draw_buffers} is supported. */
    public final boolean GL_NVX_blend_equation_advanced_multi_draw_buffers;
    /** When true, {@code NVX_conditional_render} is supported. */
    public final boolean GL_NVX_conditional_render;
    /** When true, {@code NVX_gpu_memory_info} is supported. */
    public final boolean GL_NVX_gpu_memory_info;
    /** When true, {@code NVX_gpu_multicast2} is supported. */
    public final boolean GL_NVX_gpu_multicast2;
    /** When true, {@code NVX_progress_fence} is supported. */
    public final boolean GL_NVX_progress_fence;
    /** When true, {@code OVR_multiview} is supported. */
    public final boolean GL_OVR_multiview;
    /** When true, {@code OVR_multiview2} is supported. */
    public final boolean GL_OVR_multiview2;
    /** When true, {@code S3_s3tc} is supported. */
    public final boolean GL_S3_s3tc;

    /** When true, deprecated functions are not available. */
    public final boolean forwardCompatible;

    /** Off-heap array of the above function addresses. */
    final PointerBuffer addresses;

    GLCapabilities(FunctionProvider provider, Set<String> ext, boolean fc, IntFunction<PointerBuffer> bufferFactory) {
        forwardCompatible = fc;

        var caps = bufferFactory.apply(ADDRESS_BUFFER_SIZE);

        OpenGL11 = check_GL11(provider, caps, ext, fc);
        OpenGL12 = check_GL12(provider, caps, ext);
        OpenGL13 = check_GL13(provider, caps, ext, fc);
        OpenGL14 = check_GL14(provider, caps, ext, fc);
        OpenGL15 = check_GL15(provider, caps, ext);
        OpenGL20 = check_GL20(provider, caps, ext);
        OpenGL21 = check_GL21(provider, caps, ext);
        OpenGL30 = check_GL30(provider, caps, ext);
        OpenGL31 = check_GL31(provider, caps, ext);
        OpenGL32 = check_GL32(provider, caps, ext);
        OpenGL33 = check_GL33(provider, caps, ext, fc);
        OpenGL40 = check_GL40(provider, caps, ext);
        OpenGL41 = check_GL41(provider, caps, ext);
        OpenGL42 = check_GL42(provider, caps, ext);
        OpenGL43 = check_GL43(provider, caps, ext);
        OpenGL44 = check_GL44(provider, caps, ext);
        OpenGL45 = check_GL45(provider, caps, ext);
        OpenGL46 = check_GL46(provider, caps, ext);
        GL_3DFX_texture_compression_FXT1 = ext.contains("GL_3DFX_texture_compression_FXT1");
        GL_AMD_blend_minmax_factor = ext.contains("GL_AMD_blend_minmax_factor");
        GL_AMD_conservative_depth = ext.contains("GL_AMD_conservative_depth");
        GL_AMD_debug_output = check_AMD_debug_output(provider, caps, ext);
        GL_AMD_depth_clamp_separate = ext.contains("GL_AMD_depth_clamp_separate");
        GL_AMD_draw_buffers_blend = check_AMD_draw_buffers_blend(provider, caps, ext);
        GL_AMD_framebuffer_multisample_advanced = check_AMD_framebuffer_multisample_advanced(provider, caps, ext);
        GL_AMD_framebuffer_sample_positions = check_AMD_framebuffer_sample_positions(provider, caps, ext);
        GL_AMD_gcn_shader = ext.contains("GL_AMD_gcn_shader");
        GL_AMD_gpu_shader_half_float = ext.contains("GL_AMD_gpu_shader_half_float");
        GL_AMD_gpu_shader_half_float_fetch = ext.contains("GL_AMD_gpu_shader_half_float_fetch");
        GL_AMD_gpu_shader_int16 = ext.contains("GL_AMD_gpu_shader_int16");
        GL_AMD_gpu_shader_int64 = check_AMD_gpu_shader_int64(provider, caps, ext);
        GL_AMD_interleaved_elements = check_AMD_interleaved_elements(provider, caps, ext);
        GL_AMD_occlusion_query_event = check_AMD_occlusion_query_event(provider, caps, ext);
        GL_AMD_performance_monitor = check_AMD_performance_monitor(provider, caps, ext);
        GL_AMD_pinned_memory = ext.contains("GL_AMD_pinned_memory");
        GL_AMD_query_buffer_object = ext.contains("GL_AMD_query_buffer_object");
        GL_AMD_sample_positions = check_AMD_sample_positions(provider, caps, ext);
        GL_AMD_seamless_cubemap_per_texture = ext.contains("GL_AMD_seamless_cubemap_per_texture");
        GL_AMD_shader_atomic_counter_ops = ext.contains("GL_AMD_shader_atomic_counter_ops");
        GL_AMD_shader_ballot = ext.contains("GL_AMD_shader_ballot");
        GL_AMD_shader_explicit_vertex_parameter = ext.contains("GL_AMD_shader_explicit_vertex_parameter");
        GL_AMD_shader_image_load_store_lod = ext.contains("GL_AMD_shader_image_load_store_lod");
        GL_AMD_shader_stencil_export = ext.contains("GL_AMD_shader_stencil_export");
        GL_AMD_shader_trinary_minmax = ext.contains("GL_AMD_shader_trinary_minmax");
        GL_AMD_sparse_texture = check_AMD_sparse_texture(provider, caps, ext);
        GL_AMD_stencil_operation_extended = check_AMD_stencil_operation_extended(provider, caps, ext);
        GL_AMD_texture_gather_bias_lod = ext.contains("GL_AMD_texture_gather_bias_lod");
        GL_AMD_texture_texture4 = ext.contains("GL_AMD_texture_texture4");
        GL_AMD_transform_feedback3_lines_triangles = ext.contains("GL_AMD_transform_feedback3_lines_triangles");
        GL_AMD_transform_feedback4 = ext.contains("GL_AMD_transform_feedback4");
        GL_AMD_vertex_shader_layer = ext.contains("GL_AMD_vertex_shader_layer");
        GL_AMD_vertex_shader_tessellator = check_AMD_vertex_shader_tessellator(provider, caps, ext);
        GL_AMD_vertex_shader_viewport_index = ext.contains("GL_AMD_vertex_shader_viewport_index");
        GL_APPLE_aux_depth_stencil = ext.contains("GL_APPLE_aux_depth_stencil");
        GL_APPLE_client_storage = ext.contains("GL_APPLE_client_storage");
        GL_APPLE_element_array = check_APPLE_element_array(provider, caps, ext);
        GL_APPLE_fence = check_APPLE_fence(provider, caps, ext);
        GL_APPLE_float_pixels = ext.contains("GL_APPLE_float_pixels");
        GL_APPLE_flush_buffer_range = check_APPLE_flush_buffer_range(provider, caps, ext);
        GL_APPLE_object_purgeable = check_APPLE_object_purgeable(provider, caps, ext);
        GL_APPLE_rgb_422 = ext.contains("GL_APPLE_rgb_422");
        GL_APPLE_row_bytes = ext.contains("GL_APPLE_row_bytes");
        GL_APPLE_texture_range = check_APPLE_texture_range(provider, caps, ext);
        GL_APPLE_vertex_array_object = check_APPLE_vertex_array_object(provider, caps, ext);
        GL_APPLE_vertex_array_range = check_APPLE_vertex_array_range(provider, caps, ext);
        GL_APPLE_vertex_program_evaluators = check_APPLE_vertex_program_evaluators(provider, caps, ext);
        GL_APPLE_ycbcr_422 = ext.contains("GL_APPLE_ycbcr_422");
        GL_ARB_arrays_of_arrays = ext.contains("GL_ARB_arrays_of_arrays");
        GL_ARB_base_instance = check_ARB_base_instance(provider, caps, ext);
        GL_ARB_bindless_texture = check_ARB_bindless_texture(provider, caps, ext);
        GL_ARB_blend_func_extended = check_ARB_blend_func_extended(provider, caps, ext);
        GL_ARB_buffer_storage = check_ARB_buffer_storage(provider, caps, ext);
        GL_ARB_cl_event = check_ARB_cl_event(provider, caps, ext);
        GL_ARB_clear_buffer_object = check_ARB_clear_buffer_object(provider, caps, ext);
        GL_ARB_clear_texture = check_ARB_clear_texture(provider, caps, ext);
        GL_ARB_clip_control = check_ARB_clip_control(provider, caps, ext);
        GL_ARB_color_buffer_float = check_ARB_color_buffer_float(provider, caps, ext);
        GL_ARB_compatibility = ext.contains("GL_ARB_compatibility");
        GL_ARB_compressed_texture_pixel_storage = ext.contains("GL_ARB_compressed_texture_pixel_storage");
        GL_ARB_compute_shader = check_ARB_compute_shader(provider, caps, ext);
        GL_ARB_compute_variable_group_size = check_ARB_compute_variable_group_size(provider, caps, ext);
        GL_ARB_conditional_render_inverted = ext.contains("GL_ARB_conditional_render_inverted");
        GL_ARB_conservative_depth = ext.contains("GL_ARB_conservative_depth");
        GL_ARB_copy_buffer = check_ARB_copy_buffer(provider, caps, ext);
        GL_ARB_copy_image = check_ARB_copy_image(provider, caps, ext);
        GL_ARB_cull_distance = ext.contains("GL_ARB_cull_distance");
        GL_ARB_debug_output = check_ARB_debug_output(provider, caps, ext);
        GL_ARB_depth_buffer_float = ext.contains("GL_ARB_depth_buffer_float");
        GL_ARB_depth_clamp = ext.contains("GL_ARB_depth_clamp");
        GL_ARB_depth_texture = ext.contains("GL_ARB_depth_texture");
        GL_ARB_derivative_control = ext.contains("GL_ARB_derivative_control");
        GL_ARB_direct_state_access = check_ARB_direct_state_access(provider, caps, ext);
        GL_ARB_draw_buffers = check_ARB_draw_buffers(provider, caps, ext);
        GL_ARB_draw_buffers_blend = check_ARB_draw_buffers_blend(provider, caps, ext);
        GL_ARB_draw_elements_base_vertex = check_ARB_draw_elements_base_vertex(provider, caps, ext);
        GL_ARB_draw_indirect = check_ARB_draw_indirect(provider, caps, ext);
        GL_ARB_draw_instanced = check_ARB_draw_instanced(provider, caps, ext);
        GL_ARB_enhanced_layouts = ext.contains("GL_ARB_enhanced_layouts");
        GL_ARB_ES2_compatibility = check_ARB_ES2_compatibility(provider, caps, ext);
        GL_ARB_ES3_1_compatibility = check_ARB_ES3_1_compatibility(provider, caps, ext);
        GL_ARB_ES3_2_compatibility = check_ARB_ES3_2_compatibility(provider, caps, ext);
        GL_ARB_ES3_compatibility = ext.contains("GL_ARB_ES3_compatibility");
        GL_ARB_explicit_attrib_location = ext.contains("GL_ARB_explicit_attrib_location");
        GL_ARB_explicit_uniform_location = ext.contains("GL_ARB_explicit_uniform_location");
        GL_ARB_fragment_coord_conventions = ext.contains("GL_ARB_fragment_coord_conventions");
        GL_ARB_fragment_layer_viewport = ext.contains("GL_ARB_fragment_layer_viewport");
        GL_ARB_fragment_program = ext.contains("GL_ARB_fragment_program");
        GL_ARB_fragment_program_shadow = ext.contains("GL_ARB_fragment_program_shadow");
        GL_ARB_fragment_shader = ext.contains("GL_ARB_fragment_shader");
        GL_ARB_fragment_shader_interlock = ext.contains("GL_ARB_fragment_shader_interlock");
        GL_ARB_framebuffer_no_attachments = check_ARB_framebuffer_no_attachments(provider, caps, ext);
        GL_ARB_framebuffer_object = check_ARB_framebuffer_object(provider, caps, ext);
        GL_ARB_framebuffer_sRGB = ext.contains("GL_ARB_framebuffer_sRGB");
        GL_ARB_geometry_shader4 = check_ARB_geometry_shader4(provider, caps, ext);
        GL_ARB_get_program_binary = check_ARB_get_program_binary(provider, caps, ext);
        GL_ARB_get_texture_sub_image = check_ARB_get_texture_sub_image(provider, caps, ext);
        GL_ARB_gl_spirv = check_ARB_gl_spirv(provider, caps, ext);
        GL_ARB_gpu_shader5 = ext.contains("GL_ARB_gpu_shader5");
        GL_ARB_gpu_shader_fp64 = check_ARB_gpu_shader_fp64(provider, caps, ext);
        GL_ARB_gpu_shader_int64 = check_ARB_gpu_shader_int64(provider, caps, ext);
        GL_ARB_half_float_pixel = ext.contains("GL_ARB_half_float_pixel");
        GL_ARB_half_float_vertex = ext.contains("GL_ARB_half_float_vertex");
        GL_ARB_imaging = check_ARB_imaging(provider, caps, ext, fc);
        GL_ARB_indirect_parameters = check_ARB_indirect_parameters(provider, caps, ext);
        GL_ARB_instanced_arrays = check_ARB_instanced_arrays(provider, caps, ext);
        GL_ARB_internalformat_query = check_ARB_internalformat_query(provider, caps, ext);
        GL_ARB_internalformat_query2 = check_ARB_internalformat_query2(provider, caps, ext);
        GL_ARB_invalidate_subdata = check_ARB_invalidate_subdata(provider, caps, ext);
        GL_ARB_map_buffer_alignment = ext.contains("GL_ARB_map_buffer_alignment");
        GL_ARB_map_buffer_range = check_ARB_map_buffer_range(provider, caps, ext);
        GL_ARB_matrix_palette = check_ARB_matrix_palette(provider, caps, ext);
        GL_ARB_multi_bind = check_ARB_multi_bind(provider, caps, ext);
        GL_ARB_multi_draw_indirect = check_ARB_multi_draw_indirect(provider, caps, ext);
        GL_ARB_multisample = check_ARB_multisample(provider, caps, ext);
        GL_ARB_multitexture = check_ARB_multitexture(provider, caps, ext);
        GL_ARB_occlusion_query = check_ARB_occlusion_query(provider, caps, ext);
        GL_ARB_occlusion_query2 = ext.contains("GL_ARB_occlusion_query2");
        GL_ARB_parallel_shader_compile = check_ARB_parallel_shader_compile(provider, caps, ext);
        GL_ARB_pipeline_statistics_query = ext.contains("GL_ARB_pipeline_statistics_query");
        GL_ARB_pixel_buffer_object = ext.contains("GL_ARB_pixel_buffer_object");
        GL_ARB_point_parameters = check_ARB_point_parameters(provider, caps, ext);
        GL_ARB_point_sprite = ext.contains("GL_ARB_point_sprite");
        GL_ARB_polygon_offset_clamp = check_ARB_polygon_offset_clamp(provider, caps, ext);
        GL_ARB_post_depth_coverage = ext.contains("GL_ARB_post_depth_coverage");
        GL_ARB_program_interface_query = check_ARB_program_interface_query(provider, caps, ext);
        GL_ARB_provoking_vertex = check_ARB_provoking_vertex(provider, caps, ext);
        GL_ARB_query_buffer_object = ext.contains("GL_ARB_query_buffer_object");
        GL_ARB_robust_buffer_access_behavior = ext.contains("GL_ARB_robust_buffer_access_behavior");
        GL_ARB_robustness = check_ARB_robustness(provider, caps, ext);
        GL_ARB_robustness_application_isolation = ext.contains("GL_ARB_robustness_application_isolation");
        GL_ARB_robustness_share_group_isolation = ext.contains("GL_ARB_robustness_share_group_isolation");
        GL_ARB_sample_locations = check_ARB_sample_locations(provider, caps, ext);
        GL_ARB_sample_shading = check_ARB_sample_shading(provider, caps, ext);
        GL_ARB_sampler_objects = check_ARB_sampler_objects(provider, caps, ext);
        GL_ARB_seamless_cube_map = ext.contains("GL_ARB_seamless_cube_map");
        GL_ARB_seamless_cubemap_per_texture = ext.contains("GL_ARB_seamless_cubemap_per_texture");
        GL_ARB_separate_shader_objects = check_ARB_separate_shader_objects(provider, caps, ext);
        GL_ARB_shader_atomic_counter_ops = ext.contains("GL_ARB_shader_atomic_counter_ops");
        GL_ARB_shader_atomic_counters = check_ARB_shader_atomic_counters(provider, caps, ext);
        GL_ARB_shader_ballot = ext.contains("GL_ARB_shader_ballot");
        GL_ARB_shader_bit_encoding = ext.contains("GL_ARB_shader_bit_encoding");
        GL_ARB_shader_clock = ext.contains("GL_ARB_shader_clock");
        GL_ARB_shader_draw_parameters = ext.contains("GL_ARB_shader_draw_parameters");
        GL_ARB_shader_group_vote = ext.contains("GL_ARB_shader_group_vote");
        GL_ARB_shader_image_load_store = check_ARB_shader_image_load_store(provider, caps, ext);
        GL_ARB_shader_image_size = ext.contains("GL_ARB_shader_image_size");
        GL_ARB_shader_objects = check_ARB_shader_objects(provider, caps, ext);
        GL_ARB_shader_precision = ext.contains("GL_ARB_shader_precision");
        GL_ARB_shader_stencil_export = ext.contains("GL_ARB_shader_stencil_export");
        GL_ARB_shader_storage_buffer_object = check_ARB_shader_storage_buffer_object(provider, caps, ext);
        GL_ARB_shader_subroutine = check_ARB_shader_subroutine(provider, caps, ext);
        GL_ARB_shader_texture_image_samples = ext.contains("GL_ARB_shader_texture_image_samples");
        GL_ARB_shader_texture_lod = ext.contains("GL_ARB_shader_texture_lod");
        GL_ARB_shader_viewport_layer_array = ext.contains("GL_ARB_shader_viewport_layer_array");
        GL_ARB_shading_language_100 = ext.contains("GL_ARB_shading_language_100");
        GL_ARB_shading_language_420pack = ext.contains("GL_ARB_shading_language_420pack");
        GL_ARB_shading_language_include = check_ARB_shading_language_include(provider, caps, ext);
        GL_ARB_shading_language_packing = ext.contains("GL_ARB_shading_language_packing");
        GL_ARB_shadow = ext.contains("GL_ARB_shadow");
        GL_ARB_shadow_ambient = ext.contains("GL_ARB_shadow_ambient");
        GL_ARB_sparse_buffer = check_ARB_sparse_buffer(provider, caps, ext);
        GL_ARB_sparse_texture = check_ARB_sparse_texture(provider, caps, ext);
        GL_ARB_sparse_texture2 = ext.contains("GL_ARB_sparse_texture2");
        GL_ARB_sparse_texture_clamp = ext.contains("GL_ARB_sparse_texture_clamp");
        GL_ARB_spirv_extensions = ext.contains("GL_ARB_spirv_extensions");
        GL_ARB_stencil_texturing = ext.contains("GL_ARB_stencil_texturing");
        GL_ARB_sync = check_ARB_sync(provider, caps, ext);
        GL_ARB_tessellation_shader = check_ARB_tessellation_shader(provider, caps, ext);
        GL_ARB_texture_barrier = check_ARB_texture_barrier(provider, caps, ext);
        GL_ARB_texture_border_clamp = ext.contains("GL_ARB_texture_border_clamp");
        GL_ARB_texture_buffer_object = check_ARB_texture_buffer_object(provider, caps, ext);
        GL_ARB_texture_buffer_object_rgb32 = ext.contains("GL_ARB_texture_buffer_object_rgb32");
        GL_ARB_texture_buffer_range = check_ARB_texture_buffer_range(provider, caps, ext);
        GL_ARB_texture_compression = check_ARB_texture_compression(provider, caps, ext);
        GL_ARB_texture_compression_bptc = ext.contains("GL_ARB_texture_compression_bptc");
        GL_ARB_texture_compression_rgtc = ext.contains("GL_ARB_texture_compression_rgtc");
        GL_ARB_texture_cube_map = ext.contains("GL_ARB_texture_cube_map");
        GL_ARB_texture_cube_map_array = ext.contains("GL_ARB_texture_cube_map_array");
        GL_ARB_texture_env_add = ext.contains("GL_ARB_texture_env_add");
        GL_ARB_texture_env_combine = ext.contains("GL_ARB_texture_env_combine");
        GL_ARB_texture_env_crossbar = ext.contains("GL_ARB_texture_env_crossbar");
        GL_ARB_texture_env_dot3 = ext.contains("GL_ARB_texture_env_dot3");
        GL_ARB_texture_filter_anisotropic = ext.contains("GL_ARB_texture_filter_anisotropic");
        GL_ARB_texture_filter_minmax = ext.contains("GL_ARB_texture_filter_minmax");
        GL_ARB_texture_float = ext.contains("GL_ARB_texture_float");
        GL_ARB_texture_gather = ext.contains("GL_ARB_texture_gather");
        GL_ARB_texture_mirror_clamp_to_edge = ext.contains("GL_ARB_texture_mirror_clamp_to_edge");
        GL_ARB_texture_mirrored_repeat = ext.contains("GL_ARB_texture_mirrored_repeat");
        GL_ARB_texture_multisample = check_ARB_texture_multisample(provider, caps, ext);
        GL_ARB_texture_non_power_of_two = ext.contains("GL_ARB_texture_non_power_of_two");
        GL_ARB_texture_query_levels = ext.contains("GL_ARB_texture_query_levels");
        GL_ARB_texture_query_lod = ext.contains("GL_ARB_texture_query_lod");
        GL_ARB_texture_rectangle = ext.contains("GL_ARB_texture_rectangle");
        GL_ARB_texture_rg = ext.contains("GL_ARB_texture_rg");
        GL_ARB_texture_rgb10_a2ui = ext.contains("GL_ARB_texture_rgb10_a2ui");
        GL_ARB_texture_stencil8 = ext.contains("GL_ARB_texture_stencil8");
        GL_ARB_texture_storage = check_ARB_texture_storage(provider, caps, ext);
        GL_ARB_texture_storage_multisample = check_ARB_texture_storage_multisample(provider, caps, ext);
        GL_ARB_texture_swizzle = ext.contains("GL_ARB_texture_swizzle");
        GL_ARB_texture_view = check_ARB_texture_view(provider, caps, ext);
        GL_ARB_timer_query = check_ARB_timer_query(provider, caps, ext);
        GL_ARB_transform_feedback2 = check_ARB_transform_feedback2(provider, caps, ext);
        GL_ARB_transform_feedback3 = check_ARB_transform_feedback3(provider, caps, ext);
        GL_ARB_transform_feedback_instanced = check_ARB_transform_feedback_instanced(provider, caps, ext);
        GL_ARB_transform_feedback_overflow_query = ext.contains("GL_ARB_transform_feedback_overflow_query");
        GL_ARB_transpose_matrix = check_ARB_transpose_matrix(provider, caps, ext);
        GL_ARB_uniform_buffer_object = check_ARB_uniform_buffer_object(provider, caps, ext);
        GL_ARB_vertex_array_bgra = ext.contains("GL_ARB_vertex_array_bgra");
        GL_ARB_vertex_array_object = check_ARB_vertex_array_object(provider, caps, ext);
        GL_ARB_vertex_attrib_64bit = check_ARB_vertex_attrib_64bit(provider, caps, ext);
        GL_ARB_vertex_attrib_binding = check_ARB_vertex_attrib_binding(provider, caps, ext);
        GL_ARB_vertex_blend = check_ARB_vertex_blend(provider, caps, ext);
        GL_ARB_vertex_buffer_object = check_ARB_vertex_buffer_object(provider, caps, ext);
        GL_ARB_vertex_program = check_ARB_vertex_program(provider, caps, ext);
        GL_ARB_vertex_shader = check_ARB_vertex_shader(provider, caps, ext);
        GL_ARB_vertex_type_10f_11f_11f_rev = ext.contains("GL_ARB_vertex_type_10f_11f_11f_rev");
        GL_ARB_vertex_type_2_10_10_10_rev = check_ARB_vertex_type_2_10_10_10_rev(provider, caps, ext, fc);
        GL_ARB_viewport_array = check_ARB_viewport_array(provider, caps, ext);
        GL_ARB_window_pos = check_ARB_window_pos(provider, caps, ext);
        GL_ATI_meminfo = ext.contains("GL_ATI_meminfo");
        GL_ATI_shader_texture_lod = ext.contains("GL_ATI_shader_texture_lod");
        GL_ATI_texture_compression_3dc = ext.contains("GL_ATI_texture_compression_3dc");
        GL_EXT_422_pixels = ext.contains("GL_EXT_422_pixels");
        GL_EXT_abgr = ext.contains("GL_EXT_abgr");
        GL_EXT_bgra = ext.contains("GL_EXT_bgra");
        GL_EXT_bindable_uniform = check_EXT_bindable_uniform(provider, caps, ext);
        GL_EXT_blend_color = check_EXT_blend_color(provider, caps, ext);
        GL_EXT_blend_equation_separate = check_EXT_blend_equation_separate(provider, caps, ext);
        GL_EXT_blend_func_separate = check_EXT_blend_func_separate(provider, caps, ext);
        GL_EXT_blend_minmax = check_EXT_blend_minmax(provider, caps, ext);
        GL_EXT_blend_subtract = ext.contains("GL_EXT_blend_subtract");
        GL_EXT_clip_volume_hint = ext.contains("GL_EXT_clip_volume_hint");
        GL_EXT_compiled_vertex_array = check_EXT_compiled_vertex_array(provider, caps, ext);
        GL_EXT_debug_label = check_EXT_debug_label(provider, caps, ext);
        GL_EXT_debug_marker = check_EXT_debug_marker(provider, caps, ext);
        GL_EXT_depth_bounds_test = check_EXT_depth_bounds_test(provider, caps, ext);
        GL_EXT_direct_state_access = check_EXT_direct_state_access(provider, caps, ext);
        GL_EXT_draw_buffers2 = check_EXT_draw_buffers2(provider, caps, ext);
        GL_EXT_draw_instanced = check_EXT_draw_instanced(provider, caps, ext);
        GL_EXT_EGL_image_storage = check_EXT_EGL_image_storage(provider, caps, ext);
        GL_EXT_EGL_sync = ext.contains("GL_EXT_EGL_sync");
        GL_EXT_external_buffer = check_EXT_external_buffer(provider, caps, ext);
        GL_EXT_fragment_shading_rate = check_EXT_fragment_shading_rate(provider, caps, ext);
        GL_EXT_fragment_shading_rate_attachment = ext.contains("GL_EXT_fragment_shading_rate_attachment");
        GL_EXT_fragment_shading_rate_primitive = ext.contains("GL_EXT_fragment_shading_rate_primitive");
        GL_EXT_framebuffer_blit = check_EXT_framebuffer_blit(provider, caps, ext);
        GL_EXT_framebuffer_blit_layers = check_EXT_framebuffer_blit_layers(provider, caps, ext);
        GL_EXT_framebuffer_multisample = check_EXT_framebuffer_multisample(provider, caps, ext);
        GL_EXT_framebuffer_multisample_blit_scaled = ext.contains("GL_EXT_framebuffer_multisample_blit_scaled");
        GL_EXT_framebuffer_object = check_EXT_framebuffer_object(provider, caps, ext);
        GL_EXT_framebuffer_sRGB = ext.contains("GL_EXT_framebuffer_sRGB");
        GL_EXT_geometry_shader4 = check_EXT_geometry_shader4(provider, caps, ext);
        GL_EXT_gpu_program_parameters = check_EXT_gpu_program_parameters(provider, caps, ext);
        GL_EXT_gpu_shader4 = check_EXT_gpu_shader4(provider, caps, ext);
        GL_EXT_memory_object = check_EXT_memory_object(provider, caps, ext);
        GL_EXT_memory_object_fd = check_EXT_memory_object_fd(provider, caps, ext);
        GL_EXT_memory_object_win32 = check_EXT_memory_object_win32(provider, caps, ext);
        GL_EXT_mesh_shader = check_EXT_mesh_shader(provider, caps, ext);
        GL_EXT_multiview_tessellation_geometry_shader = ext.contains("GL_EXT_multiview_tessellation_geometry_shader");
        GL_EXT_multiview_texture_multisample = ext.contains("GL_EXT_multiview_texture_multisample");
        GL_EXT_multiview_timer_query = ext.contains("GL_EXT_multiview_timer_query");
        GL_EXT_packed_depth_stencil = ext.contains("GL_EXT_packed_depth_stencil");
        GL_EXT_packed_float = ext.contains("GL_EXT_packed_float");
        GL_EXT_pixel_buffer_object = ext.contains("GL_EXT_pixel_buffer_object");
        GL_EXT_point_parameters = check_EXT_point_parameters(provider, caps, ext);
        GL_EXT_polygon_offset_clamp = check_EXT_polygon_offset_clamp(provider, caps, ext);
        GL_EXT_post_depth_coverage = ext.contains("GL_EXT_post_depth_coverage");
        GL_EXT_provoking_vertex = check_EXT_provoking_vertex(provider, caps, ext);
        GL_EXT_raster_multisample = check_EXT_raster_multisample(provider, caps, ext);
        GL_EXT_secondary_color = check_EXT_secondary_color(provider, caps, ext);
        GL_EXT_semaphore = check_EXT_semaphore(provider, caps, ext);
        GL_EXT_semaphore_fd = check_EXT_semaphore_fd(provider, caps, ext);
        GL_EXT_semaphore_win32 = check_EXT_semaphore_win32(provider, caps, ext);
        GL_EXT_separate_shader_objects = check_EXT_separate_shader_objects(provider, caps, ext);
        GL_EXT_shader_framebuffer_fetch = ext.contains("GL_EXT_shader_framebuffer_fetch");
        GL_EXT_shader_framebuffer_fetch_non_coherent = check_EXT_shader_framebuffer_fetch_non_coherent(provider, caps, ext);
        GL_EXT_shader_image_load_formatted = ext.contains("GL_EXT_shader_image_load_formatted");
        GL_EXT_shader_image_load_store = check_EXT_shader_image_load_store(provider, caps, ext);
        GL_EXT_shader_integer_mix = ext.contains("GL_EXT_shader_integer_mix");
        GL_EXT_shader_realtime_clock = ext.contains("GL_EXT_shader_realtime_clock");
        GL_EXT_shader_samples_identical = ext.contains("GL_EXT_shader_samples_identical");
        GL_EXT_shader_texture_samples = ext.contains("GL_EXT_shader_texture_samples");
        GL_EXT_shadow_funcs = ext.contains("GL_EXT_shadow_funcs");
        GL_EXT_shared_texture_palette = ext.contains("GL_EXT_shared_texture_palette");
        GL_EXT_sparse_texture2 = ext.contains("GL_EXT_sparse_texture2");
        GL_EXT_stencil_clear_tag = check_EXT_stencil_clear_tag(provider, caps, ext);
        GL_EXT_stencil_two_side = check_EXT_stencil_two_side(provider, caps, ext);
        GL_EXT_stencil_wrap = ext.contains("GL_EXT_stencil_wrap");
        GL_EXT_texture_array = check_EXT_texture_array(provider, caps, ext);
        GL_EXT_texture_buffer_object = check_EXT_texture_buffer_object(provider, caps, ext);
        GL_EXT_texture_compression_latc = ext.contains("GL_EXT_texture_compression_latc");
        GL_EXT_texture_compression_rgtc = ext.contains("GL_EXT_texture_compression_rgtc");
        GL_EXT_texture_compression_s3tc = ext.contains("GL_EXT_texture_compression_s3tc");
        GL_EXT_texture_filter_anisotropic = ext.contains("GL_EXT_texture_filter_anisotropic");
        GL_EXT_texture_filter_minmax = ext.contains("GL_EXT_texture_filter_minmax");
        GL_EXT_texture_integer = check_EXT_texture_integer(provider, caps, ext);
        GL_EXT_texture_mirror_clamp = ext.contains("GL_EXT_texture_mirror_clamp");
        GL_EXT_texture_shadow_lod = ext.contains("GL_EXT_texture_shadow_lod");
        GL_EXT_texture_shared_exponent = ext.contains("GL_EXT_texture_shared_exponent");
        GL_EXT_texture_snorm = ext.contains("GL_EXT_texture_snorm");
        GL_EXT_texture_sRGB = ext.contains("GL_EXT_texture_sRGB");
        GL_EXT_texture_sRGB_decode = ext.contains("GL_EXT_texture_sRGB_decode");
        GL_EXT_texture_sRGB_R8 = ext.contains("GL_EXT_texture_sRGB_R8");
        GL_EXT_texture_sRGB_RG8 = ext.contains("GL_EXT_texture_sRGB_RG8");
        GL_EXT_texture_storage = check_EXT_texture_storage(provider, caps, ext);
        GL_EXT_texture_swizzle = ext.contains("GL_EXT_texture_swizzle");
        GL_EXT_timer_query = check_EXT_timer_query(provider, caps, ext);
        GL_EXT_transform_feedback = check_EXT_transform_feedback(provider, caps, ext);
        GL_EXT_vertex_array_bgra = ext.contains("GL_EXT_vertex_array_bgra");
        GL_EXT_vertex_attrib_64bit = check_EXT_vertex_attrib_64bit(provider, caps, ext);
        GL_EXT_win32_keyed_mutex = check_EXT_win32_keyed_mutex(provider, caps, ext);
        GL_EXT_window_rectangles = check_EXT_window_rectangles(provider, caps, ext);
        GL_EXT_x11_sync_object = check_EXT_x11_sync_object(provider, caps, ext);
        GL_GREMEDY_frame_terminator = check_GREMEDY_frame_terminator(provider, caps, ext);
        GL_GREMEDY_string_marker = check_GREMEDY_string_marker(provider, caps, ext);
        GL_INTEL_blackhole_render = ext.contains("GL_INTEL_blackhole_render");
        GL_INTEL_conservative_rasterization = ext.contains("GL_INTEL_conservative_rasterization");
        GL_INTEL_fragment_shader_ordering = ext.contains("GL_INTEL_fragment_shader_ordering");
        GL_INTEL_framebuffer_CMAA = check_INTEL_framebuffer_CMAA(provider, caps, ext);
        GL_INTEL_map_texture = check_INTEL_map_texture(provider, caps, ext);
        GL_INTEL_performance_query = check_INTEL_performance_query(provider, caps, ext);
        GL_INTEL_shader_integer_functions2 = ext.contains("GL_INTEL_shader_integer_functions2");
        GL_KHR_blend_equation_advanced = check_KHR_blend_equation_advanced(provider, caps, ext);
        GL_KHR_blend_equation_advanced_coherent = ext.contains("GL_KHR_blend_equation_advanced_coherent");
        GL_KHR_context_flush_control = ext.contains("GL_KHR_context_flush_control");
        GL_KHR_debug = check_KHR_debug(provider, caps, ext);
        GL_KHR_no_error = ext.contains("GL_KHR_no_error");
        GL_KHR_parallel_shader_compile = check_KHR_parallel_shader_compile(provider, caps, ext);
        GL_KHR_robust_buffer_access_behavior = ext.contains("GL_KHR_robust_buffer_access_behavior");
        GL_KHR_robustness = check_KHR_robustness(provider, caps, ext);
        GL_KHR_shader_subgroup = ext.contains("GL_KHR_shader_subgroup");
        GL_KHR_texture_compression_astc_hdr = ext.contains("GL_KHR_texture_compression_astc_hdr");
        GL_KHR_texture_compression_astc_ldr = ext.contains("GL_KHR_texture_compression_astc_ldr");
        GL_KHR_texture_compression_astc_sliced_3d = ext.contains("GL_KHR_texture_compression_astc_sliced_3d");
        GL_MESA_framebuffer_flip_x = ext.contains("GL_MESA_framebuffer_flip_x");
        GL_MESA_framebuffer_flip_y = check_MESA_framebuffer_flip_y(provider, caps, ext);
        GL_MESA_framebuffer_swap_xy = ext.contains("GL_MESA_framebuffer_swap_xy");
        GL_MESA_tile_raster_order = ext.contains("GL_MESA_tile_raster_order");
        GL_NV_alpha_to_coverage_dither_control = check_NV_alpha_to_coverage_dither_control(provider, caps, ext);
        GL_NV_bindless_multi_draw_indirect = check_NV_bindless_multi_draw_indirect(provider, caps, ext);
        GL_NV_bindless_multi_draw_indirect_count = check_NV_bindless_multi_draw_indirect_count(provider, caps, ext);
        GL_NV_bindless_texture = check_NV_bindless_texture(provider, caps, ext);
        GL_NV_blend_equation_advanced = check_NV_blend_equation_advanced(provider, caps, ext);
        GL_NV_blend_equation_advanced_coherent = ext.contains("GL_NV_blend_equation_advanced_coherent");
        GL_NV_blend_minmax_factor = ext.contains("GL_NV_blend_minmax_factor");
        GL_NV_blend_square = ext.contains("GL_NV_blend_square");
        GL_NV_clip_space_w_scaling = check_NV_clip_space_w_scaling(provider, caps, ext);
        GL_NV_command_list = check_NV_command_list(provider, caps, ext);
        GL_NV_compute_shader_derivatives = ext.contains("GL_NV_compute_shader_derivatives");
        GL_NV_conditional_render = check_NV_conditional_render(provider, caps, ext);
        GL_NV_conservative_raster = check_NV_conservative_raster(provider, caps, ext);
        GL_NV_conservative_raster_dilate = check_NV_conservative_raster_dilate(provider, caps, ext);
        GL_NV_conservative_raster_pre_snap = ext.contains("GL_NV_conservative_raster_pre_snap");
        GL_NV_conservative_raster_pre_snap_triangles = check_NV_conservative_raster_pre_snap_triangles(provider, caps, ext);
        GL_NV_conservative_raster_underestimation = ext.contains("GL_NV_conservative_raster_underestimation");
        GL_NV_copy_depth_to_color = ext.contains("GL_NV_copy_depth_to_color");
        GL_NV_copy_image = check_NV_copy_image(provider, caps, ext);
        GL_NV_deep_texture3D = ext.contains("GL_NV_deep_texture3D");
        GL_NV_depth_buffer_float = check_NV_depth_buffer_float(provider, caps, ext);
        GL_NV_depth_clamp = ext.contains("GL_NV_depth_clamp");
        GL_NV_draw_texture = check_NV_draw_texture(provider, caps, ext);
        GL_NV_draw_vulkan_image = check_NV_draw_vulkan_image(provider, caps, ext);
        GL_NV_ES3_1_compatibility = ext.contains("GL_NV_ES3_1_compatibility");
        GL_NV_explicit_multisample = check_NV_explicit_multisample(provider, caps, ext);
        GL_NV_fence = check_NV_fence(provider, caps, ext);
        GL_NV_fill_rectangle = ext.contains("GL_NV_fill_rectangle");
        GL_NV_float_buffer = ext.contains("GL_NV_float_buffer");
        GL_NV_fog_distance = ext.contains("GL_NV_fog_distance");
        GL_NV_fragment_coverage_to_color = check_NV_fragment_coverage_to_color(provider, caps, ext);
        GL_NV_fragment_program4 = ext.contains("GL_NV_fragment_program4");
        GL_NV_fragment_program_option = ext.contains("GL_NV_fragment_program_option");
        GL_NV_fragment_shader_barycentric = ext.contains("GL_NV_fragment_shader_barycentric");
        GL_NV_fragment_shader_interlock = ext.contains("GL_NV_fragment_shader_interlock");
        GL_NV_framebuffer_mixed_samples = check_NV_framebuffer_mixed_samples(provider, caps, ext);
        GL_NV_framebuffer_multisample_coverage = check_NV_framebuffer_multisample_coverage(provider, caps, ext);
        GL_NV_geometry_shader4 = ext.contains("GL_NV_geometry_shader4");
        GL_NV_geometry_shader_passthrough = ext.contains("GL_NV_geometry_shader_passthrough");
        GL_NV_gpu_multicast = check_NV_gpu_multicast(provider, caps, ext);
        GL_NV_gpu_shader5 = check_NV_gpu_shader5(provider, caps, ext);
        GL_NV_half_float = check_NV_half_float(provider, caps, ext);
        GL_NV_internalformat_sample_query = check_NV_internalformat_sample_query(provider, caps, ext);
        GL_NV_light_max_exponent = ext.contains("GL_NV_light_max_exponent");
        GL_NV_memory_attachment = check_NV_memory_attachment(provider, caps, ext);
        GL_NV_memory_object_sparse = check_NV_memory_object_sparse(provider, caps, ext);
        GL_NV_mesh_shader = check_NV_mesh_shader(provider, caps, ext);
        GL_NV_multisample_coverage = ext.contains("GL_NV_multisample_coverage");
        GL_NV_multisample_filter_hint = ext.contains("GL_NV_multisample_filter_hint");
        GL_NV_packed_depth_stencil = ext.contains("GL_NV_packed_depth_stencil");
        GL_NV_path_rendering = check_NV_path_rendering(provider, caps, ext);
        GL_NV_path_rendering_shared_edge = ext.contains("GL_NV_path_rendering_shared_edge");
        GL_NV_pixel_data_range = check_NV_pixel_data_range(provider, caps, ext);
        GL_NV_point_sprite = check_NV_point_sprite(provider, caps, ext);
        GL_NV_primitive_restart = check_NV_primitive_restart(provider, caps, ext);
        GL_NV_primitive_shading_rate = ext.contains("GL_NV_primitive_shading_rate");
        GL_NV_query_resource = check_NV_query_resource(provider, caps, ext);
        GL_NV_query_resource_tag = check_NV_query_resource_tag(provider, caps, ext);
        GL_NV_representative_fragment_test = ext.contains("GL_NV_representative_fragment_test");
        GL_NV_robustness_video_memory_purge = ext.contains("GL_NV_robustness_video_memory_purge");
        GL_NV_sample_locations = check_NV_sample_locations(provider, caps, ext);
        GL_NV_sample_mask_override_coverage = ext.contains("GL_NV_sample_mask_override_coverage");
        GL_NV_scissor_exclusive = check_NV_scissor_exclusive(provider, caps, ext);
        GL_NV_shader_atomic_float = ext.contains("GL_NV_shader_atomic_float");
        GL_NV_shader_atomic_float64 = ext.contains("GL_NV_shader_atomic_float64");
        GL_NV_shader_atomic_fp16_vector = ext.contains("GL_NV_shader_atomic_fp16_vector");
        GL_NV_shader_atomic_int64 = ext.contains("GL_NV_shader_atomic_int64");
        GL_NV_shader_buffer_load = check_NV_shader_buffer_load(provider, caps, ext);
        GL_NV_shader_buffer_store = ext.contains("GL_NV_shader_buffer_store");
        GL_NV_shader_subgroup_partitioned = ext.contains("GL_NV_shader_subgroup_partitioned");
        GL_NV_shader_texture_footprint = ext.contains("GL_NV_shader_texture_footprint");
        GL_NV_shader_thread_group = ext.contains("GL_NV_shader_thread_group");
        GL_NV_shader_thread_shuffle = ext.contains("GL_NV_shader_thread_shuffle");
        GL_NV_shading_rate_image = check_NV_shading_rate_image(provider, caps, ext);
        GL_NV_stereo_view_rendering = ext.contains("GL_NV_stereo_view_rendering");
        GL_NV_texgen_reflection = ext.contains("GL_NV_texgen_reflection");
        GL_NV_texture_barrier = check_NV_texture_barrier(provider, caps, ext);
        GL_NV_texture_compression_vtc = ext.contains("GL_NV_texture_compression_vtc");
        GL_NV_texture_multisample = check_NV_texture_multisample(provider, caps, ext);
        GL_NV_texture_rectangle_compressed = ext.contains("GL_NV_texture_rectangle_compressed");
        GL_NV_texture_shader = ext.contains("GL_NV_texture_shader");
        GL_NV_texture_shader2 = ext.contains("GL_NV_texture_shader2");
        GL_NV_texture_shader3 = ext.contains("GL_NV_texture_shader3");
        GL_NV_timeline_semaphore = check_NV_timeline_semaphore(provider, caps, ext);
        GL_NV_transform_feedback = check_NV_transform_feedback(provider, caps, ext);
        GL_NV_transform_feedback2 = check_NV_transform_feedback2(provider, caps, ext);
        GL_NV_uniform_buffer_std430_layout = ext.contains("GL_NV_uniform_buffer_std430_layout");
        GL_NV_uniform_buffer_unified_memory = ext.contains("GL_NV_uniform_buffer_unified_memory");
        GL_NV_vertex_array_range = check_NV_vertex_array_range(provider, caps, ext);
        GL_NV_vertex_array_range2 = ext.contains("GL_NV_vertex_array_range2");
        GL_NV_vertex_attrib_integer_64bit = check_NV_vertex_attrib_integer_64bit(provider, caps, ext);
        GL_NV_vertex_buffer_unified_memory = check_NV_vertex_buffer_unified_memory(provider, caps, ext);
        GL_NV_viewport_array2 = ext.contains("GL_NV_viewport_array2");
        GL_NV_viewport_swizzle = check_NV_viewport_swizzle(provider, caps, ext);
        GL_NVX_blend_equation_advanced_multi_draw_buffers = ext.contains("GL_NVX_blend_equation_advanced_multi_draw_buffers");
        GL_NVX_conditional_render = check_NVX_conditional_render(provider, caps, ext);
        GL_NVX_gpu_memory_info = ext.contains("GL_NVX_gpu_memory_info");
        GL_NVX_gpu_multicast2 = check_NVX_gpu_multicast2(provider, caps, ext);
        GL_NVX_progress_fence = check_NVX_progress_fence(provider, caps, ext);
        GL_OVR_multiview = check_OVR_multiview(provider, caps, ext);
        GL_OVR_multiview2 = ext.contains("GL_OVR_multiview2");
        GL_S3_s3tc = ext.contains("GL_S3_s3tc");

        glEnable = get(caps, 0);
        glDisable = get(caps, 1);
        glAccum = get(caps, 2);
        glAlphaFunc = get(caps, 3);
        glAreTexturesResident = get(caps, 4);
        glArrayElement = get(caps, 5);
        glBegin = get(caps, 6);
        glBindTexture = get(caps, 7);
        glBitmap = get(caps, 8);
        glBlendFunc = get(caps, 9);
        glCallList = get(caps, 10);
        glCallLists = get(caps, 11);
        glClear = get(caps, 12);
        glClearAccum = get(caps, 13);
        glClearColor = get(caps, 14);
        glClearDepth = get(caps, 15);
        glClearIndex = get(caps, 16);
        glClearStencil = get(caps, 17);
        glClipPlane = get(caps, 18);
        glColor3b = get(caps, 19);
        glColor3s = get(caps, 20);
        glColor3i = get(caps, 21);
        glColor3f = get(caps, 22);
        glColor3d = get(caps, 23);
        glColor3ub = get(caps, 24);
        glColor3us = get(caps, 25);
        glColor3ui = get(caps, 26);
        glColor3bv = get(caps, 27);
        glColor3sv = get(caps, 28);
        glColor3iv = get(caps, 29);
        glColor3fv = get(caps, 30);
        glColor3dv = get(caps, 31);
        glColor3ubv = get(caps, 32);
        glColor3usv = get(caps, 33);
        glColor3uiv = get(caps, 34);
        glColor4b = get(caps, 35);
        glColor4s = get(caps, 36);
        glColor4i = get(caps, 37);
        glColor4f = get(caps, 38);
        glColor4d = get(caps, 39);
        glColor4ub = get(caps, 40);
        glColor4us = get(caps, 41);
        glColor4ui = get(caps, 42);
        glColor4bv = get(caps, 43);
        glColor4sv = get(caps, 44);
        glColor4iv = get(caps, 45);
        glColor4fv = get(caps, 46);
        glColor4dv = get(caps, 47);
        glColor4ubv = get(caps, 48);
        glColor4usv = get(caps, 49);
        glColor4uiv = get(caps, 50);
        glColorMask = get(caps, 51);
        glColorMaterial = get(caps, 52);
        glColorPointer = get(caps, 53);
        glCopyPixels = get(caps, 54);
        glCullFace = get(caps, 55);
        glDeleteLists = get(caps, 56);
        glDepthFunc = get(caps, 57);
        glDepthMask = get(caps, 58);
        glDepthRange = get(caps, 59);
        glDisableClientState = get(caps, 60);
        glDrawArrays = get(caps, 61);
        glDrawBuffer = get(caps, 62);
        glDrawElements = get(caps, 63);
        glDrawPixels = get(caps, 64);
        glEdgeFlag = get(caps, 65);
        glEdgeFlagv = get(caps, 66);
        glEdgeFlagPointer = get(caps, 67);
        glEnableClientState = get(caps, 68);
        glEnd = get(caps, 69);
        glEvalCoord1f = get(caps, 70);
        glEvalCoord1fv = get(caps, 71);
        glEvalCoord1d = get(caps, 72);
        glEvalCoord1dv = get(caps, 73);
        glEvalCoord2f = get(caps, 74);
        glEvalCoord2fv = get(caps, 75);
        glEvalCoord2d = get(caps, 76);
        glEvalCoord2dv = get(caps, 77);
        glEvalMesh1 = get(caps, 78);
        glEvalMesh2 = get(caps, 79);
        glEvalPoint1 = get(caps, 80);
        glEvalPoint2 = get(caps, 81);
        glFeedbackBuffer = get(caps, 82);
        glFinish = get(caps, 83);
        glFlush = get(caps, 84);
        glFogi = get(caps, 85);
        glFogiv = get(caps, 86);
        glFogf = get(caps, 87);
        glFogfv = get(caps, 88);
        glFrontFace = get(caps, 89);
        glGenLists = get(caps, 90);
        glGenTextures = get(caps, 91);
        glDeleteTextures = get(caps, 92);
        glGetClipPlane = get(caps, 93);
        glGetBooleanv = get(caps, 94);
        glGetFloatv = get(caps, 95);
        glGetIntegerv = get(caps, 96);
        glGetDoublev = get(caps, 97);
        glGetError = get(caps, 98);
        glGetLightiv = get(caps, 99);
        glGetLightfv = get(caps, 100);
        glGetMapiv = get(caps, 101);
        glGetMapfv = get(caps, 102);
        glGetMapdv = get(caps, 103);
        glGetMaterialiv = get(caps, 104);
        glGetMaterialfv = get(caps, 105);
        glGetPixelMapfv = get(caps, 106);
        glGetPixelMapusv = get(caps, 107);
        glGetPixelMapuiv = get(caps, 108);
        glGetPointerv = get(caps, 109);
        glGetPolygonStipple = get(caps, 110);
        glGetString = get(caps, 111);
        glGetTexEnviv = get(caps, 112);
        glGetTexEnvfv = get(caps, 113);
        glGetTexGeniv = get(caps, 114);
        glGetTexGenfv = get(caps, 115);
        glGetTexGendv = get(caps, 116);
        glGetTexImage = get(caps, 117);
        glGetTexLevelParameteriv = get(caps, 118);
        glGetTexLevelParameterfv = get(caps, 119);
        glGetTexParameteriv = get(caps, 120);
        glGetTexParameterfv = get(caps, 121);
        glHint = get(caps, 122);
        glIndexi = get(caps, 123);
        glIndexub = get(caps, 124);
        glIndexs = get(caps, 125);
        glIndexf = get(caps, 126);
        glIndexd = get(caps, 127);
        glIndexiv = get(caps, 128);
        glIndexubv = get(caps, 129);
        glIndexsv = get(caps, 130);
        glIndexfv = get(caps, 131);
        glIndexdv = get(caps, 132);
        glIndexMask = get(caps, 133);
        glIndexPointer = get(caps, 134);
        glInitNames = get(caps, 135);
        glInterleavedArrays = get(caps, 136);
        glIsEnabled = get(caps, 137);
        glIsList = get(caps, 138);
        glIsTexture = get(caps, 139);
        glLightModeli = get(caps, 140);
        glLightModelf = get(caps, 141);
        glLightModeliv = get(caps, 142);
        glLightModelfv = get(caps, 143);
        glLighti = get(caps, 144);
        glLightf = get(caps, 145);
        glLightiv = get(caps, 146);
        glLightfv = get(caps, 147);
        glLineStipple = get(caps, 148);
        glLineWidth = get(caps, 149);
        glListBase = get(caps, 150);
        glLoadMatrixf = get(caps, 151);
        glLoadMatrixd = get(caps, 152);
        glLoadIdentity = get(caps, 153);
        glLoadName = get(caps, 154);
        glLogicOp = get(caps, 155);
        glMap1f = get(caps, 156);
        glMap1d = get(caps, 157);
        glMap2f = get(caps, 158);
        glMap2d = get(caps, 159);
        glMapGrid1f = get(caps, 160);
        glMapGrid1d = get(caps, 161);
        glMapGrid2f = get(caps, 162);
        glMapGrid2d = get(caps, 163);
        glMateriali = get(caps, 164);
        glMaterialf = get(caps, 165);
        glMaterialiv = get(caps, 166);
        glMaterialfv = get(caps, 167);
        glMatrixMode = get(caps, 168);
        glMultMatrixf = get(caps, 169);
        glMultMatrixd = get(caps, 170);
        glFrustum = get(caps, 171);
        glNewList = get(caps, 172);
        glEndList = get(caps, 173);
        glNormal3f = get(caps, 174);
        glNormal3b = get(caps, 175);
        glNormal3s = get(caps, 176);
        glNormal3i = get(caps, 177);
        glNormal3d = get(caps, 178);
        glNormal3fv = get(caps, 179);
        glNormal3bv = get(caps, 180);
        glNormal3sv = get(caps, 181);
        glNormal3iv = get(caps, 182);
        glNormal3dv = get(caps, 183);
        glNormalPointer = get(caps, 184);
        glOrtho = get(caps, 185);
        glPassThrough = get(caps, 186);
        glPixelMapfv = get(caps, 187);
        glPixelMapusv = get(caps, 188);
        glPixelMapuiv = get(caps, 189);
        glPixelStorei = get(caps, 190);
        glPixelStoref = get(caps, 191);
        glPixelTransferi = get(caps, 192);
        glPixelTransferf = get(caps, 193);
        glPixelZoom = get(caps, 194);
        glPointSize = get(caps, 195);
        glPolygonMode = get(caps, 196);
        glPolygonOffset = get(caps, 197);
        glPolygonStipple = get(caps, 198);
        glPushAttrib = get(caps, 199);
        glPushClientAttrib = get(caps, 200);
        glPopAttrib = get(caps, 201);
        glPopClientAttrib = get(caps, 202);
        glPopMatrix = get(caps, 203);
        glPopName = get(caps, 204);
        glPrioritizeTextures = get(caps, 205);
        glPushMatrix = get(caps, 206);
        glPushName = get(caps, 207);
        glRasterPos2i = get(caps, 208);
        glRasterPos2s = get(caps, 209);
        glRasterPos2f = get(caps, 210);
        glRasterPos2d = get(caps, 211);
        glRasterPos2iv = get(caps, 212);
        glRasterPos2sv = get(caps, 213);
        glRasterPos2fv = get(caps, 214);
        glRasterPos2dv = get(caps, 215);
        glRasterPos3i = get(caps, 216);
        glRasterPos3s = get(caps, 217);
        glRasterPos3f = get(caps, 218);
        glRasterPos3d = get(caps, 219);
        glRasterPos3iv = get(caps, 220);
        glRasterPos3sv = get(caps, 221);
        glRasterPos3fv = get(caps, 222);
        glRasterPos3dv = get(caps, 223);
        glRasterPos4i = get(caps, 224);
        glRasterPos4s = get(caps, 225);
        glRasterPos4f = get(caps, 226);
        glRasterPos4d = get(caps, 227);
        glRasterPos4iv = get(caps, 228);
        glRasterPos4sv = get(caps, 229);
        glRasterPos4fv = get(caps, 230);
        glRasterPos4dv = get(caps, 231);
        glReadBuffer = get(caps, 232);
        glReadPixels = get(caps, 233);
        glRecti = get(caps, 234);
        glRects = get(caps, 235);
        glRectf = get(caps, 236);
        glRectd = get(caps, 237);
        glRectiv = get(caps, 238);
        glRectsv = get(caps, 239);
        glRectfv = get(caps, 240);
        glRectdv = get(caps, 241);
        glRenderMode = get(caps, 242);
        glRotatef = get(caps, 243);
        glRotated = get(caps, 244);
        glScalef = get(caps, 245);
        glScaled = get(caps, 246);
        glScissor = get(caps, 247);
        glSelectBuffer = get(caps, 248);
        glShadeModel = get(caps, 249);
        glStencilFunc = get(caps, 250);
        glStencilMask = get(caps, 251);
        glStencilOp = get(caps, 252);
        glTexCoord1f = get(caps, 253);
        glTexCoord1s = get(caps, 254);
        glTexCoord1i = get(caps, 255);
        glTexCoord1d = get(caps, 256);
        glTexCoord1fv = get(caps, 257);
        glTexCoord1sv = get(caps, 258);
        glTexCoord1iv = get(caps, 259);
        glTexCoord1dv = get(caps, 260);
        glTexCoord2f = get(caps, 261);
        glTexCoord2s = get(caps, 262);
        glTexCoord2i = get(caps, 263);
        glTexCoord2d = get(caps, 264);
        glTexCoord2fv = get(caps, 265);
        glTexCoord2sv = get(caps, 266);
        glTexCoord2iv = get(caps, 267);
        glTexCoord2dv = get(caps, 268);
        glTexCoord3f = get(caps, 269);
        glTexCoord3s = get(caps, 270);
        glTexCoord3i = get(caps, 271);
        glTexCoord3d = get(caps, 272);
        glTexCoord3fv = get(caps, 273);
        glTexCoord3sv = get(caps, 274);
        glTexCoord3iv = get(caps, 275);
        glTexCoord3dv = get(caps, 276);
        glTexCoord4f = get(caps, 277);
        glTexCoord4s = get(caps, 278);
        glTexCoord4i = get(caps, 279);
        glTexCoord4d = get(caps, 280);
        glTexCoord4fv = get(caps, 281);
        glTexCoord4sv = get(caps, 282);
        glTexCoord4iv = get(caps, 283);
        glTexCoord4dv = get(caps, 284);
        glTexCoordPointer = get(caps, 285);
        glTexEnvi = get(caps, 286);
        glTexEnviv = get(caps, 287);
        glTexEnvf = get(caps, 288);
        glTexEnvfv = get(caps, 289);
        glTexGeni = get(caps, 290);
        glTexGeniv = get(caps, 291);
        glTexGenf = get(caps, 292);
        glTexGenfv = get(caps, 293);
        glTexGend = get(caps, 294);
        glTexGendv = get(caps, 295);
        glTexImage1D = get(caps, 296);
        glTexImage2D = get(caps, 297);
        glCopyTexImage1D = get(caps, 298);
        glCopyTexImage2D = get(caps, 299);
        glCopyTexSubImage1D = get(caps, 300);
        glCopyTexSubImage2D = get(caps, 301);
        glTexParameteri = get(caps, 302);
        glTexParameteriv = get(caps, 303);
        glTexParameterf = get(caps, 304);
        glTexParameterfv = get(caps, 305);
        glTexSubImage1D = get(caps, 306);
        glTexSubImage2D = get(caps, 307);
        glTranslatef = get(caps, 308);
        glTranslated = get(caps, 309);
        glVertex2f = get(caps, 310);
        glVertex2s = get(caps, 311);
        glVertex2i = get(caps, 312);
        glVertex2d = get(caps, 313);
        glVertex2fv = get(caps, 314);
        glVertex2sv = get(caps, 315);
        glVertex2iv = get(caps, 316);
        glVertex2dv = get(caps, 317);
        glVertex3f = get(caps, 318);
        glVertex3s = get(caps, 319);
        glVertex3i = get(caps, 320);
        glVertex3d = get(caps, 321);
        glVertex3fv = get(caps, 322);
        glVertex3sv = get(caps, 323);
        glVertex3iv = get(caps, 324);
        glVertex3dv = get(caps, 325);
        glVertex4f = get(caps, 326);
        glVertex4s = get(caps, 327);
        glVertex4i = get(caps, 328);
        glVertex4d = get(caps, 329);
        glVertex4fv = get(caps, 330);
        glVertex4sv = get(caps, 331);
        glVertex4iv = get(caps, 332);
        glVertex4dv = get(caps, 333);
        glVertexPointer = get(caps, 334);
        glViewport = get(caps, 335);
        glTexImage3D = get(caps, 336);
        glTexSubImage3D = get(caps, 337);
        glCopyTexSubImage3D = get(caps, 338);
        glDrawRangeElements = get(caps, 339);
        glCompressedTexImage3D = get(caps, 340);
        glCompressedTexImage2D = get(caps, 341);
        glCompressedTexImage1D = get(caps, 342);
        glCompressedTexSubImage3D = get(caps, 343);
        glCompressedTexSubImage2D = get(caps, 344);
        glCompressedTexSubImage1D = get(caps, 345);
        glGetCompressedTexImage = get(caps, 346);
        glSampleCoverage = get(caps, 347);
        glActiveTexture = get(caps, 348);
        glClientActiveTexture = get(caps, 349);
        glMultiTexCoord1f = get(caps, 350);
        glMultiTexCoord1s = get(caps, 351);
        glMultiTexCoord1i = get(caps, 352);
        glMultiTexCoord1d = get(caps, 353);
        glMultiTexCoord1fv = get(caps, 354);
        glMultiTexCoord1sv = get(caps, 355);
        glMultiTexCoord1iv = get(caps, 356);
        glMultiTexCoord1dv = get(caps, 357);
        glMultiTexCoord2f = get(caps, 358);
        glMultiTexCoord2s = get(caps, 359);
        glMultiTexCoord2i = get(caps, 360);
        glMultiTexCoord2d = get(caps, 361);
        glMultiTexCoord2fv = get(caps, 362);
        glMultiTexCoord2sv = get(caps, 363);
        glMultiTexCoord2iv = get(caps, 364);
        glMultiTexCoord2dv = get(caps, 365);
        glMultiTexCoord3f = get(caps, 366);
        glMultiTexCoord3s = get(caps, 367);
        glMultiTexCoord3i = get(caps, 368);
        glMultiTexCoord3d = get(caps, 369);
        glMultiTexCoord3fv = get(caps, 370);
        glMultiTexCoord3sv = get(caps, 371);
        glMultiTexCoord3iv = get(caps, 372);
        glMultiTexCoord3dv = get(caps, 373);
        glMultiTexCoord4f = get(caps, 374);
        glMultiTexCoord4s = get(caps, 375);
        glMultiTexCoord4i = get(caps, 376);
        glMultiTexCoord4d = get(caps, 377);
        glMultiTexCoord4fv = get(caps, 378);
        glMultiTexCoord4sv = get(caps, 379);
        glMultiTexCoord4iv = get(caps, 380);
        glMultiTexCoord4dv = get(caps, 381);
        glLoadTransposeMatrixf = get(caps, 382);
        glLoadTransposeMatrixd = get(caps, 383);
        glMultTransposeMatrixf = get(caps, 384);
        glMultTransposeMatrixd = get(caps, 385);
        glBlendColor = get(caps, 386);
        glBlendEquation = get(caps, 387);
        glFogCoordf = get(caps, 388);
        glFogCoordd = get(caps, 389);
        glFogCoordfv = get(caps, 390);
        glFogCoorddv = get(caps, 391);
        glFogCoordPointer = get(caps, 392);
        glMultiDrawArrays = get(caps, 393);
        glMultiDrawElements = get(caps, 394);
        glPointParameterf = get(caps, 395);
        glPointParameteri = get(caps, 396);
        glPointParameterfv = get(caps, 397);
        glPointParameteriv = get(caps, 398);
        glSecondaryColor3b = get(caps, 399);
        glSecondaryColor3s = get(caps, 400);
        glSecondaryColor3i = get(caps, 401);
        glSecondaryColor3f = get(caps, 402);
        glSecondaryColor3d = get(caps, 403);
        glSecondaryColor3ub = get(caps, 404);
        glSecondaryColor3us = get(caps, 405);
        glSecondaryColor3ui = get(caps, 406);
        glSecondaryColor3bv = get(caps, 407);
        glSecondaryColor3sv = get(caps, 408);
        glSecondaryColor3iv = get(caps, 409);
        glSecondaryColor3fv = get(caps, 410);
        glSecondaryColor3dv = get(caps, 411);
        glSecondaryColor3ubv = get(caps, 412);
        glSecondaryColor3usv = get(caps, 413);
        glSecondaryColor3uiv = get(caps, 414);
        glSecondaryColorPointer = get(caps, 415);
        glBlendFuncSeparate = get(caps, 416);
        glWindowPos2i = get(caps, 417);
        glWindowPos2s = get(caps, 418);
        glWindowPos2f = get(caps, 419);
        glWindowPos2d = get(caps, 420);
        glWindowPos2iv = get(caps, 421);
        glWindowPos2sv = get(caps, 422);
        glWindowPos2fv = get(caps, 423);
        glWindowPos2dv = get(caps, 424);
        glWindowPos3i = get(caps, 425);
        glWindowPos3s = get(caps, 426);
        glWindowPos3f = get(caps, 427);
        glWindowPos3d = get(caps, 428);
        glWindowPos3iv = get(caps, 429);
        glWindowPos3sv = get(caps, 430);
        glWindowPos3fv = get(caps, 431);
        glWindowPos3dv = get(caps, 432);
        glBindBuffer = get(caps, 433);
        glDeleteBuffers = get(caps, 434);
        glGenBuffers = get(caps, 435);
        glIsBuffer = get(caps, 436);
        glBufferData = get(caps, 437);
        glBufferSubData = get(caps, 438);
        glGetBufferSubData = get(caps, 439);
        glMapBuffer = get(caps, 440);
        glUnmapBuffer = get(caps, 441);
        glGetBufferParameteriv = get(caps, 442);
        glGetBufferPointerv = get(caps, 443);
        glGenQueries = get(caps, 444);
        glDeleteQueries = get(caps, 445);
        glIsQuery = get(caps, 446);
        glBeginQuery = get(caps, 447);
        glEndQuery = get(caps, 448);
        glGetQueryiv = get(caps, 449);
        glGetQueryObjectiv = get(caps, 450);
        glGetQueryObjectuiv = get(caps, 451);
        glCreateProgram = get(caps, 452);
        glDeleteProgram = get(caps, 453);
        glIsProgram = get(caps, 454);
        glCreateShader = get(caps, 455);
        glDeleteShader = get(caps, 456);
        glIsShader = get(caps, 457);
        glAttachShader = get(caps, 458);
        glDetachShader = get(caps, 459);
        glShaderSource = get(caps, 460);
        glCompileShader = get(caps, 461);
        glLinkProgram = get(caps, 462);
        glUseProgram = get(caps, 463);
        glValidateProgram = get(caps, 464);
        glUniform1f = get(caps, 465);
        glUniform2f = get(caps, 466);
        glUniform3f = get(caps, 467);
        glUniform4f = get(caps, 468);
        glUniform1i = get(caps, 469);
        glUniform2i = get(caps, 470);
        glUniform3i = get(caps, 471);
        glUniform4i = get(caps, 472);
        glUniform1fv = get(caps, 473);
        glUniform2fv = get(caps, 474);
        glUniform3fv = get(caps, 475);
        glUniform4fv = get(caps, 476);
        glUniform1iv = get(caps, 477);
        glUniform2iv = get(caps, 478);
        glUniform3iv = get(caps, 479);
        glUniform4iv = get(caps, 480);
        glUniformMatrix2fv = get(caps, 481);
        glUniformMatrix3fv = get(caps, 482);
        glUniformMatrix4fv = get(caps, 483);
        glGetShaderiv = get(caps, 484);
        glGetProgramiv = get(caps, 485);
        glGetShaderInfoLog = get(caps, 486);
        glGetProgramInfoLog = get(caps, 487);
        glGetAttachedShaders = get(caps, 488);
        glGetUniformLocation = get(caps, 489);
        glGetActiveUniform = get(caps, 490);
        glGetUniformfv = get(caps, 491);
        glGetUniformiv = get(caps, 492);
        glGetShaderSource = get(caps, 493);
        glVertexAttrib1f = get(caps, 494);
        glVertexAttrib1s = get(caps, 495);
        glVertexAttrib1d = get(caps, 496);
        glVertexAttrib2f = get(caps, 497);
        glVertexAttrib2s = get(caps, 498);
        glVertexAttrib2d = get(caps, 499);
        glVertexAttrib3f = get(caps, 500);
        glVertexAttrib3s = get(caps, 501);
        glVertexAttrib3d = get(caps, 502);
        glVertexAttrib4f = get(caps, 503);
        glVertexAttrib4s = get(caps, 504);
        glVertexAttrib4d = get(caps, 505);
        glVertexAttrib4Nub = get(caps, 506);
        glVertexAttrib1fv = get(caps, 507);
        glVertexAttrib1sv = get(caps, 508);
        glVertexAttrib1dv = get(caps, 509);
        glVertexAttrib2fv = get(caps, 510);
        glVertexAttrib2sv = get(caps, 511);
        glVertexAttrib2dv = get(caps, 512);
        glVertexAttrib3fv = get(caps, 513);
        glVertexAttrib3sv = get(caps, 514);
        glVertexAttrib3dv = get(caps, 515);
        glVertexAttrib4fv = get(caps, 516);
        glVertexAttrib4sv = get(caps, 517);
        glVertexAttrib4dv = get(caps, 518);
        glVertexAttrib4iv = get(caps, 519);
        glVertexAttrib4bv = get(caps, 520);
        glVertexAttrib4ubv = get(caps, 521);
        glVertexAttrib4usv = get(caps, 522);
        glVertexAttrib4uiv = get(caps, 523);
        glVertexAttrib4Nbv = get(caps, 524);
        glVertexAttrib4Nsv = get(caps, 525);
        glVertexAttrib4Niv = get(caps, 526);
        glVertexAttrib4Nubv = get(caps, 527);
        glVertexAttrib4Nusv = get(caps, 528);
        glVertexAttrib4Nuiv = get(caps, 529);
        glVertexAttribPointer = get(caps, 530);
        glEnableVertexAttribArray = get(caps, 531);
        glDisableVertexAttribArray = get(caps, 532);
        glBindAttribLocation = get(caps, 533);
        glGetActiveAttrib = get(caps, 534);
        glGetAttribLocation = get(caps, 535);
        glGetVertexAttribiv = get(caps, 536);
        glGetVertexAttribfv = get(caps, 537);
        glGetVertexAttribdv = get(caps, 538);
        glGetVertexAttribPointerv = get(caps, 539);
        glDrawBuffers = get(caps, 540);
        glBlendEquationSeparate = get(caps, 541);
        glStencilOpSeparate = get(caps, 542);
        glStencilFuncSeparate = get(caps, 543);
        glStencilMaskSeparate = get(caps, 544);
        glUniformMatrix2x3fv = get(caps, 545);
        glUniformMatrix3x2fv = get(caps, 546);
        glUniformMatrix2x4fv = get(caps, 547);
        glUniformMatrix4x2fv = get(caps, 548);
        glUniformMatrix3x4fv = get(caps, 549);
        glUniformMatrix4x3fv = get(caps, 550);
        glGetStringi = get(caps, 551);
        glClearBufferiv = get(caps, 552);
        glClearBufferuiv = get(caps, 553);
        glClearBufferfv = get(caps, 554);
        glClearBufferfi = get(caps, 555);
        glVertexAttribI1i = get(caps, 556);
        glVertexAttribI2i = get(caps, 557);
        glVertexAttribI3i = get(caps, 558);
        glVertexAttribI4i = get(caps, 559);
        glVertexAttribI1ui = get(caps, 560);
        glVertexAttribI2ui = get(caps, 561);
        glVertexAttribI3ui = get(caps, 562);
        glVertexAttribI4ui = get(caps, 563);
        glVertexAttribI1iv = get(caps, 564);
        glVertexAttribI2iv = get(caps, 565);
        glVertexAttribI3iv = get(caps, 566);
        glVertexAttribI4iv = get(caps, 567);
        glVertexAttribI1uiv = get(caps, 568);
        glVertexAttribI2uiv = get(caps, 569);
        glVertexAttribI3uiv = get(caps, 570);
        glVertexAttribI4uiv = get(caps, 571);
        glVertexAttribI4bv = get(caps, 572);
        glVertexAttribI4sv = get(caps, 573);
        glVertexAttribI4ubv = get(caps, 574);
        glVertexAttribI4usv = get(caps, 575);
        glVertexAttribIPointer = get(caps, 576);
        glGetVertexAttribIiv = get(caps, 577);
        glGetVertexAttribIuiv = get(caps, 578);
        glUniform1ui = get(caps, 579);
        glUniform2ui = get(caps, 580);
        glUniform3ui = get(caps, 581);
        glUniform4ui = get(caps, 582);
        glUniform1uiv = get(caps, 583);
        glUniform2uiv = get(caps, 584);
        glUniform3uiv = get(caps, 585);
        glUniform4uiv = get(caps, 586);
        glGetUniformuiv = get(caps, 587);
        glBindFragDataLocation = get(caps, 588);
        glGetFragDataLocation = get(caps, 589);
        glBeginConditionalRender = get(caps, 590);
        glEndConditionalRender = get(caps, 591);
        glMapBufferRange = get(caps, 592);
        glFlushMappedBufferRange = get(caps, 593);
        glClampColor = get(caps, 594);
        glIsRenderbuffer = get(caps, 595);
        glBindRenderbuffer = get(caps, 596);
        glDeleteRenderbuffers = get(caps, 597);
        glGenRenderbuffers = get(caps, 598);
        glRenderbufferStorage = get(caps, 599);
        glRenderbufferStorageMultisample = get(caps, 600);
        glGetRenderbufferParameteriv = get(caps, 601);
        glIsFramebuffer = get(caps, 602);
        glBindFramebuffer = get(caps, 603);
        glDeleteFramebuffers = get(caps, 604);
        glGenFramebuffers = get(caps, 605);
        glCheckFramebufferStatus = get(caps, 606);
        glFramebufferTexture1D = get(caps, 607);
        glFramebufferTexture2D = get(caps, 608);
        glFramebufferTexture3D = get(caps, 609);
        glFramebufferTextureLayer = get(caps, 610);
        glFramebufferRenderbuffer = get(caps, 611);
        glGetFramebufferAttachmentParameteriv = get(caps, 612);
        glBlitFramebuffer = get(caps, 613);
        glGenerateMipmap = get(caps, 614);
        glTexParameterIiv = get(caps, 615);
        glTexParameterIuiv = get(caps, 616);
        glGetTexParameterIiv = get(caps, 617);
        glGetTexParameterIuiv = get(caps, 618);
        glColorMaski = get(caps, 619);
        glGetBooleani_v = get(caps, 620);
        glGetIntegeri_v = get(caps, 621);
        glEnablei = get(caps, 622);
        glDisablei = get(caps, 623);
        glIsEnabledi = get(caps, 624);
        glBindBufferRange = get(caps, 625);
        glBindBufferBase = get(caps, 626);
        glBeginTransformFeedback = get(caps, 627);
        glEndTransformFeedback = get(caps, 628);
        glTransformFeedbackVaryings = get(caps, 629);
        glGetTransformFeedbackVarying = get(caps, 630);
        glBindVertexArray = get(caps, 631);
        glDeleteVertexArrays = get(caps, 632);
        glGenVertexArrays = get(caps, 633);
        glIsVertexArray = get(caps, 634);
        glDrawArraysInstanced = get(caps, 635);
        glDrawElementsInstanced = get(caps, 636);
        glCopyBufferSubData = get(caps, 637);
        glPrimitiveRestartIndex = get(caps, 638);
        glTexBuffer = get(caps, 639);
        glGetUniformIndices = get(caps, 640);
        glGetActiveUniformsiv = get(caps, 641);
        glGetActiveUniformName = get(caps, 642);
        glGetUniformBlockIndex = get(caps, 643);
        glGetActiveUniformBlockiv = get(caps, 644);
        glGetActiveUniformBlockName = get(caps, 645);
        glUniformBlockBinding = get(caps, 646);
        glGetBufferParameteri64v = get(caps, 647);
        glDrawElementsBaseVertex = get(caps, 648);
        glDrawRangeElementsBaseVertex = get(caps, 649);
        glDrawElementsInstancedBaseVertex = get(caps, 650);
        glMultiDrawElementsBaseVertex = get(caps, 651);
        glProvokingVertex = get(caps, 652);
        glTexImage2DMultisample = get(caps, 653);
        glTexImage3DMultisample = get(caps, 654);
        glGetMultisamplefv = get(caps, 655);
        glSampleMaski = get(caps, 656);
        glFramebufferTexture = get(caps, 657);
        glFenceSync = get(caps, 658);
        glIsSync = get(caps, 659);
        glDeleteSync = get(caps, 660);
        glClientWaitSync = get(caps, 661);
        glWaitSync = get(caps, 662);
        glGetInteger64v = get(caps, 663);
        glGetInteger64i_v = get(caps, 664);
        glGetSynciv = get(caps, 665);
        glBindFragDataLocationIndexed = get(caps, 666);
        glGetFragDataIndex = get(caps, 667);
        glGenSamplers = get(caps, 668);
        glDeleteSamplers = get(caps, 669);
        glIsSampler = get(caps, 670);
        glBindSampler = get(caps, 671);
        glSamplerParameteri = get(caps, 672);
        glSamplerParameterf = get(caps, 673);
        glSamplerParameteriv = get(caps, 674);
        glSamplerParameterfv = get(caps, 675);
        glSamplerParameterIiv = get(caps, 676);
        glSamplerParameterIuiv = get(caps, 677);
        glGetSamplerParameteriv = get(caps, 678);
        glGetSamplerParameterfv = get(caps, 679);
        glGetSamplerParameterIiv = get(caps, 680);
        glGetSamplerParameterIuiv = get(caps, 681);
        glQueryCounter = get(caps, 682);
        glGetQueryObjecti64v = get(caps, 683);
        glGetQueryObjectui64v = get(caps, 684);
        glVertexAttribDivisor = get(caps, 685);
        glVertexP2ui = get(caps, 686);
        glVertexP3ui = get(caps, 687);
        glVertexP4ui = get(caps, 688);
        glVertexP2uiv = get(caps, 689);
        glVertexP3uiv = get(caps, 690);
        glVertexP4uiv = get(caps, 691);
        glTexCoordP1ui = get(caps, 692);
        glTexCoordP2ui = get(caps, 693);
        glTexCoordP3ui = get(caps, 694);
        glTexCoordP4ui = get(caps, 695);
        glTexCoordP1uiv = get(caps, 696);
        glTexCoordP2uiv = get(caps, 697);
        glTexCoordP3uiv = get(caps, 698);
        glTexCoordP4uiv = get(caps, 699);
        glMultiTexCoordP1ui = get(caps, 700);
        glMultiTexCoordP2ui = get(caps, 701);
        glMultiTexCoordP3ui = get(caps, 702);
        glMultiTexCoordP4ui = get(caps, 703);
        glMultiTexCoordP1uiv = get(caps, 704);
        glMultiTexCoordP2uiv = get(caps, 705);
        glMultiTexCoordP3uiv = get(caps, 706);
        glMultiTexCoordP4uiv = get(caps, 707);
        glNormalP3ui = get(caps, 708);
        glNormalP3uiv = get(caps, 709);
        glColorP3ui = get(caps, 710);
        glColorP4ui = get(caps, 711);
        glColorP3uiv = get(caps, 712);
        glColorP4uiv = get(caps, 713);
        glSecondaryColorP3ui = get(caps, 714);
        glSecondaryColorP3uiv = get(caps, 715);
        glVertexAttribP1ui = get(caps, 716);
        glVertexAttribP2ui = get(caps, 717);
        glVertexAttribP3ui = get(caps, 718);
        glVertexAttribP4ui = get(caps, 719);
        glVertexAttribP1uiv = get(caps, 720);
        glVertexAttribP2uiv = get(caps, 721);
        glVertexAttribP3uiv = get(caps, 722);
        glVertexAttribP4uiv = get(caps, 723);
        glBlendEquationi = get(caps, 724);
        glBlendEquationSeparatei = get(caps, 725);
        glBlendFunci = get(caps, 726);
        glBlendFuncSeparatei = get(caps, 727);
        glDrawArraysIndirect = get(caps, 728);
        glDrawElementsIndirect = get(caps, 729);
        glUniform1d = get(caps, 730);
        glUniform2d = get(caps, 731);
        glUniform3d = get(caps, 732);
        glUniform4d = get(caps, 733);
        glUniform1dv = get(caps, 734);
        glUniform2dv = get(caps, 735);
        glUniform3dv = get(caps, 736);
        glUniform4dv = get(caps, 737);
        glUniformMatrix2dv = get(caps, 738);
        glUniformMatrix3dv = get(caps, 739);
        glUniformMatrix4dv = get(caps, 740);
        glUniformMatrix2x3dv = get(caps, 741);
        glUniformMatrix2x4dv = get(caps, 742);
        glUniformMatrix3x2dv = get(caps, 743);
        glUniformMatrix3x4dv = get(caps, 744);
        glUniformMatrix4x2dv = get(caps, 745);
        glUniformMatrix4x3dv = get(caps, 746);
        glGetUniformdv = get(caps, 747);
        glMinSampleShading = get(caps, 748);
        glGetSubroutineUniformLocation = get(caps, 749);
        glGetSubroutineIndex = get(caps, 750);
        glGetActiveSubroutineUniformiv = get(caps, 751);
        glGetActiveSubroutineUniformName = get(caps, 752);
        glGetActiveSubroutineName = get(caps, 753);
        glUniformSubroutinesuiv = get(caps, 754);
        glGetUniformSubroutineuiv = get(caps, 755);
        glGetProgramStageiv = get(caps, 756);
        glPatchParameteri = get(caps, 757);
        glPatchParameterfv = get(caps, 758);
        glBindTransformFeedback = get(caps, 759);
        glDeleteTransformFeedbacks = get(caps, 760);
        glGenTransformFeedbacks = get(caps, 761);
        glIsTransformFeedback = get(caps, 762);
        glPauseTransformFeedback = get(caps, 763);
        glResumeTransformFeedback = get(caps, 764);
        glDrawTransformFeedback = get(caps, 765);
        glDrawTransformFeedbackStream = get(caps, 766);
        glBeginQueryIndexed = get(caps, 767);
        glEndQueryIndexed = get(caps, 768);
        glGetQueryIndexediv = get(caps, 769);
        glReleaseShaderCompiler = get(caps, 770);
        glShaderBinary = get(caps, 771);
        glGetShaderPrecisionFormat = get(caps, 772);
        glDepthRangef = get(caps, 773);
        glClearDepthf = get(caps, 774);
        glGetProgramBinary = get(caps, 775);
        glProgramBinary = get(caps, 776);
        glProgramParameteri = get(caps, 777);
        glUseProgramStages = get(caps, 778);
        glActiveShaderProgram = get(caps, 779);
        glCreateShaderProgramv = get(caps, 780);
        glBindProgramPipeline = get(caps, 781);
        glDeleteProgramPipelines = get(caps, 782);
        glGenProgramPipelines = get(caps, 783);
        glIsProgramPipeline = get(caps, 784);
        glGetProgramPipelineiv = get(caps, 785);
        glProgramUniform1i = get(caps, 786);
        glProgramUniform2i = get(caps, 787);
        glProgramUniform3i = get(caps, 788);
        glProgramUniform4i = get(caps, 789);
        glProgramUniform1ui = get(caps, 790);
        glProgramUniform2ui = get(caps, 791);
        glProgramUniform3ui = get(caps, 792);
        glProgramUniform4ui = get(caps, 793);
        glProgramUniform1f = get(caps, 794);
        glProgramUniform2f = get(caps, 795);
        glProgramUniform3f = get(caps, 796);
        glProgramUniform4f = get(caps, 797);
        glProgramUniform1d = get(caps, 798);
        glProgramUniform2d = get(caps, 799);
        glProgramUniform3d = get(caps, 800);
        glProgramUniform4d = get(caps, 801);
        glProgramUniform1iv = get(caps, 802);
        glProgramUniform2iv = get(caps, 803);
        glProgramUniform3iv = get(caps, 804);
        glProgramUniform4iv = get(caps, 805);
        glProgramUniform1uiv = get(caps, 806);
        glProgramUniform2uiv = get(caps, 807);
        glProgramUniform3uiv = get(caps, 808);
        glProgramUniform4uiv = get(caps, 809);
        glProgramUniform1fv = get(caps, 810);
        glProgramUniform2fv = get(caps, 811);
        glProgramUniform3fv = get(caps, 812);
        glProgramUniform4fv = get(caps, 813);
        glProgramUniform1dv = get(caps, 814);
        glProgramUniform2dv = get(caps, 815);
        glProgramUniform3dv = get(caps, 816);
        glProgramUniform4dv = get(caps, 817);
        glProgramUniformMatrix2fv = get(caps, 818);
        glProgramUniformMatrix3fv = get(caps, 819);
        glProgramUniformMatrix4fv = get(caps, 820);
        glProgramUniformMatrix2dv = get(caps, 821);
        glProgramUniformMatrix3dv = get(caps, 822);
        glProgramUniformMatrix4dv = get(caps, 823);
        glProgramUniformMatrix2x3fv = get(caps, 824);
        glProgramUniformMatrix3x2fv = get(caps, 825);
        glProgramUniformMatrix2x4fv = get(caps, 826);
        glProgramUniformMatrix4x2fv = get(caps, 827);
        glProgramUniformMatrix3x4fv = get(caps, 828);
        glProgramUniformMatrix4x3fv = get(caps, 829);
        glProgramUniformMatrix2x3dv = get(caps, 830);
        glProgramUniformMatrix3x2dv = get(caps, 831);
        glProgramUniformMatrix2x4dv = get(caps, 832);
        glProgramUniformMatrix4x2dv = get(caps, 833);
        glProgramUniformMatrix3x4dv = get(caps, 834);
        glProgramUniformMatrix4x3dv = get(caps, 835);
        glValidateProgramPipeline = get(caps, 836);
        glGetProgramPipelineInfoLog = get(caps, 837);
        glVertexAttribL1d = get(caps, 838);
        glVertexAttribL2d = get(caps, 839);
        glVertexAttribL3d = get(caps, 840);
        glVertexAttribL4d = get(caps, 841);
        glVertexAttribL1dv = get(caps, 842);
        glVertexAttribL2dv = get(caps, 843);
        glVertexAttribL3dv = get(caps, 844);
        glVertexAttribL4dv = get(caps, 845);
        glVertexAttribLPointer = get(caps, 846);
        glGetVertexAttribLdv = get(caps, 847);
        glViewportArrayv = get(caps, 848);
        glViewportIndexedf = get(caps, 849);
        glViewportIndexedfv = get(caps, 850);
        glScissorArrayv = get(caps, 851);
        glScissorIndexed = get(caps, 852);
        glScissorIndexedv = get(caps, 853);
        glDepthRangeArrayv = get(caps, 854);
        glDepthRangeIndexed = get(caps, 855);
        glGetFloati_v = get(caps, 856);
        glGetDoublei_v = get(caps, 857);
        glGetActiveAtomicCounterBufferiv = get(caps, 858);
        glTexStorage1D = get(caps, 859);
        glTexStorage2D = get(caps, 860);
        glTexStorage3D = get(caps, 861);
        glDrawTransformFeedbackInstanced = get(caps, 862);
        glDrawTransformFeedbackStreamInstanced = get(caps, 863);
        glDrawArraysInstancedBaseInstance = get(caps, 864);
        glDrawElementsInstancedBaseInstance = get(caps, 865);
        glDrawElementsInstancedBaseVertexBaseInstance = get(caps, 866);
        glBindImageTexture = get(caps, 867);
        glMemoryBarrier = get(caps, 868);
        glGetInternalformativ = get(caps, 869);
        glClearBufferData = get(caps, 870);
        glClearBufferSubData = get(caps, 871);
        glDispatchCompute = get(caps, 872);
        glDispatchComputeIndirect = get(caps, 873);
        glCopyImageSubData = get(caps, 874);
        glDebugMessageControl = get(caps, 875);
        glDebugMessageInsert = get(caps, 876);
        glDebugMessageCallback = get(caps, 877);
        glGetDebugMessageLog = get(caps, 878);
        glPushDebugGroup = get(caps, 879);
        glPopDebugGroup = get(caps, 880);
        glObjectLabel = get(caps, 881);
        glGetObjectLabel = get(caps, 882);
        glObjectPtrLabel = get(caps, 883);
        glGetObjectPtrLabel = get(caps, 884);
        glFramebufferParameteri = get(caps, 885);
        glGetFramebufferParameteriv = get(caps, 886);
        glGetInternalformati64v = get(caps, 887);
        glInvalidateTexSubImage = get(caps, 888);
        glInvalidateTexImage = get(caps, 889);
        glInvalidateBufferSubData = get(caps, 890);
        glInvalidateBufferData = get(caps, 891);
        glInvalidateFramebuffer = get(caps, 892);
        glInvalidateSubFramebuffer = get(caps, 893);
        glMultiDrawArraysIndirect = get(caps, 894);
        glMultiDrawElementsIndirect = get(caps, 895);
        glGetProgramInterfaceiv = get(caps, 896);
        glGetProgramResourceIndex = get(caps, 897);
        glGetProgramResourceName = get(caps, 898);
        glGetProgramResourceiv = get(caps, 899);
        glGetProgramResourceLocation = get(caps, 900);
        glGetProgramResourceLocationIndex = get(caps, 901);
        glShaderStorageBlockBinding = get(caps, 902);
        glTexBufferRange = get(caps, 903);
        glTexStorage2DMultisample = get(caps, 904);
        glTexStorage3DMultisample = get(caps, 905);
        glTextureView = get(caps, 906);
        glBindVertexBuffer = get(caps, 907);
        glVertexAttribFormat = get(caps, 908);
        glVertexAttribIFormat = get(caps, 909);
        glVertexAttribLFormat = get(caps, 910);
        glVertexAttribBinding = get(caps, 911);
        glVertexBindingDivisor = get(caps, 912);
        glBufferStorage = get(caps, 913);
        glClearTexSubImage = get(caps, 914);
        glClearTexImage = get(caps, 915);
        glBindBuffersBase = get(caps, 916);
        glBindBuffersRange = get(caps, 917);
        glBindTextures = get(caps, 918);
        glBindSamplers = get(caps, 919);
        glBindImageTextures = get(caps, 920);
        glBindVertexBuffers = get(caps, 921);
        glClipControl = get(caps, 922);
        glCreateTransformFeedbacks = get(caps, 923);
        glTransformFeedbackBufferBase = get(caps, 924);
        glTransformFeedbackBufferRange = get(caps, 925);
        glGetTransformFeedbackiv = get(caps, 926);
        glGetTransformFeedbacki_v = get(caps, 927);
        glGetTransformFeedbacki64_v = get(caps, 928);
        glCreateBuffers = get(caps, 929);
        glNamedBufferStorage = get(caps, 930);
        glNamedBufferData = get(caps, 931);
        glNamedBufferSubData = get(caps, 932);
        glCopyNamedBufferSubData = get(caps, 933);
        glClearNamedBufferData = get(caps, 934);
        glClearNamedBufferSubData = get(caps, 935);
        glMapNamedBuffer = get(caps, 936);
        glMapNamedBufferRange = get(caps, 937);
        glUnmapNamedBuffer = get(caps, 938);
        glFlushMappedNamedBufferRange = get(caps, 939);
        glGetNamedBufferParameteriv = get(caps, 940);
        glGetNamedBufferParameteri64v = get(caps, 941);
        glGetNamedBufferPointerv = get(caps, 942);
        glGetNamedBufferSubData = get(caps, 943);
        glCreateFramebuffers = get(caps, 944);
        glNamedFramebufferRenderbuffer = get(caps, 945);
        glNamedFramebufferParameteri = get(caps, 946);
        glNamedFramebufferTexture = get(caps, 947);
        glNamedFramebufferTextureLayer = get(caps, 948);
        glNamedFramebufferDrawBuffer = get(caps, 949);
        glNamedFramebufferDrawBuffers = get(caps, 950);
        glNamedFramebufferReadBuffer = get(caps, 951);
        glInvalidateNamedFramebufferData = get(caps, 952);
        glInvalidateNamedFramebufferSubData = get(caps, 953);
        glClearNamedFramebufferiv = get(caps, 954);
        glClearNamedFramebufferuiv = get(caps, 955);
        glClearNamedFramebufferfv = get(caps, 956);
        glClearNamedFramebufferfi = get(caps, 957);
        glBlitNamedFramebuffer = get(caps, 958);
        glCheckNamedFramebufferStatus = get(caps, 959);
        glGetNamedFramebufferParameteriv = get(caps, 960);
        glGetNamedFramebufferAttachmentParameteriv = get(caps, 961);
        glCreateRenderbuffers = get(caps, 962);
        glNamedRenderbufferStorage = get(caps, 963);
        glNamedRenderbufferStorageMultisample = get(caps, 964);
        glGetNamedRenderbufferParameteriv = get(caps, 965);
        glCreateTextures = get(caps, 966);
        glTextureBuffer = get(caps, 967);
        glTextureBufferRange = get(caps, 968);
        glTextureStorage1D = get(caps, 969);
        glTextureStorage2D = get(caps, 970);
        glTextureStorage3D = get(caps, 971);
        glTextureStorage2DMultisample = get(caps, 972);
        glTextureStorage3DMultisample = get(caps, 973);
        glTextureSubImage1D = get(caps, 974);
        glTextureSubImage2D = get(caps, 975);
        glTextureSubImage3D = get(caps, 976);
        glCompressedTextureSubImage1D = get(caps, 977);
        glCompressedTextureSubImage2D = get(caps, 978);
        glCompressedTextureSubImage3D = get(caps, 979);
        glCopyTextureSubImage1D = get(caps, 980);
        glCopyTextureSubImage2D = get(caps, 981);
        glCopyTextureSubImage3D = get(caps, 982);
        glTextureParameterf = get(caps, 983);
        glTextureParameterfv = get(caps, 984);
        glTextureParameteri = get(caps, 985);
        glTextureParameterIiv = get(caps, 986);
        glTextureParameterIuiv = get(caps, 987);
        glTextureParameteriv = get(caps, 988);
        glGenerateTextureMipmap = get(caps, 989);
        glBindTextureUnit = get(caps, 990);
        glGetTextureImage = get(caps, 991);
        glGetCompressedTextureImage = get(caps, 992);
        glGetTextureLevelParameterfv = get(caps, 993);
        glGetTextureLevelParameteriv = get(caps, 994);
        glGetTextureParameterfv = get(caps, 995);
        glGetTextureParameterIiv = get(caps, 996);
        glGetTextureParameterIuiv = get(caps, 997);
        glGetTextureParameteriv = get(caps, 998);
        glCreateVertexArrays = get(caps, 999);
        glDisableVertexArrayAttrib = get(caps, 1000);
        glEnableVertexArrayAttrib = get(caps, 1001);
        glVertexArrayElementBuffer = get(caps, 1002);
        glVertexArrayVertexBuffer = get(caps, 1003);
        glVertexArrayVertexBuffers = get(caps, 1004);
        glVertexArrayAttribFormat = get(caps, 1005);
        glVertexArrayAttribIFormat = get(caps, 1006);
        glVertexArrayAttribLFormat = get(caps, 1007);
        glVertexArrayAttribBinding = get(caps, 1008);
        glVertexArrayBindingDivisor = get(caps, 1009);
        glGetVertexArrayiv = get(caps, 1010);
        glGetVertexArrayIndexediv = get(caps, 1011);
        glGetVertexArrayIndexed64iv = get(caps, 1012);
        glCreateSamplers = get(caps, 1013);
        glCreateProgramPipelines = get(caps, 1014);
        glCreateQueries = get(caps, 1015);
        glGetQueryBufferObjectiv = get(caps, 1016);
        glGetQueryBufferObjectuiv = get(caps, 1017);
        glGetQueryBufferObjecti64v = get(caps, 1018);
        glGetQueryBufferObjectui64v = get(caps, 1019);
        glMemoryBarrierByRegion = get(caps, 1020);
        glGetTextureSubImage = get(caps, 1021);
        glGetCompressedTextureSubImage = get(caps, 1022);
        glTextureBarrier = get(caps, 1023);
        glGetGraphicsResetStatus = get(caps, 1024);
        glGetnMapdv = get(caps, 1025);
        glGetnMapfv = get(caps, 1026);
        glGetnMapiv = get(caps, 1027);
        glGetnPixelMapfv = get(caps, 1028);
        glGetnPixelMapuiv = get(caps, 1029);
        glGetnPixelMapusv = get(caps, 1030);
        glGetnPolygonStipple = get(caps, 1031);
        glGetnTexImage = get(caps, 1032);
        glReadnPixels = get(caps, 1033);
        glGetnColorTable = get(caps, 1034);
        glGetnConvolutionFilter = get(caps, 1035);
        glGetnSeparableFilter = get(caps, 1036);
        glGetnHistogram = get(caps, 1037);
        glGetnMinmax = get(caps, 1038);
        glGetnCompressedTexImage = get(caps, 1039);
        glGetnUniformfv = get(caps, 1040);
        glGetnUniformdv = get(caps, 1041);
        glGetnUniformiv = get(caps, 1042);
        glGetnUniformuiv = get(caps, 1043);
        glMultiDrawArraysIndirectCount = get(caps, 1044);
        glMultiDrawElementsIndirectCount = get(caps, 1045);
        glPolygonOffsetClamp = get(caps, 1046);
        glSpecializeShader = get(caps, 1047);
        glDebugMessageEnableAMD = get(caps, 1048);
        glDebugMessageInsertAMD = get(caps, 1049);
        glDebugMessageCallbackAMD = get(caps, 1050);
        glGetDebugMessageLogAMD = get(caps, 1051);
        glBlendFuncIndexedAMD = get(caps, 1052);
        glBlendFuncSeparateIndexedAMD = get(caps, 1053);
        glBlendEquationIndexedAMD = get(caps, 1054);
        glBlendEquationSeparateIndexedAMD = get(caps, 1055);
        glRenderbufferStorageMultisampleAdvancedAMD = get(caps, 1056);
        glNamedRenderbufferStorageMultisampleAdvancedAMD = get(caps, 1057);
        glFramebufferSamplePositionsfvAMD = get(caps, 1058);
        glNamedFramebufferSamplePositionsfvAMD = get(caps, 1059);
        glGetFramebufferParameterfvAMD = get(caps, 1060);
        glGetNamedFramebufferParameterfvAMD = get(caps, 1061);
        glUniform1i64NV = get(caps, 1062);
        glUniform2i64NV = get(caps, 1063);
        glUniform3i64NV = get(caps, 1064);
        glUniform4i64NV = get(caps, 1065);
        glUniform1i64vNV = get(caps, 1066);
        glUniform2i64vNV = get(caps, 1067);
        glUniform3i64vNV = get(caps, 1068);
        glUniform4i64vNV = get(caps, 1069);
        glUniform1ui64NV = get(caps, 1070);
        glUniform2ui64NV = get(caps, 1071);
        glUniform3ui64NV = get(caps, 1072);
        glUniform4ui64NV = get(caps, 1073);
        glUniform1ui64vNV = get(caps, 1074);
        glUniform2ui64vNV = get(caps, 1075);
        glUniform3ui64vNV = get(caps, 1076);
        glUniform4ui64vNV = get(caps, 1077);
        glGetUniformi64vNV = get(caps, 1078);
        glGetUniformui64vNV = get(caps, 1079);
        glProgramUniform1i64NV = get(caps, 1080);
        glProgramUniform2i64NV = get(caps, 1081);
        glProgramUniform3i64NV = get(caps, 1082);
        glProgramUniform4i64NV = get(caps, 1083);
        glProgramUniform1i64vNV = get(caps, 1084);
        glProgramUniform2i64vNV = get(caps, 1085);
        glProgramUniform3i64vNV = get(caps, 1086);
        glProgramUniform4i64vNV = get(caps, 1087);
        glProgramUniform1ui64NV = get(caps, 1088);
        glProgramUniform2ui64NV = get(caps, 1089);
        glProgramUniform3ui64NV = get(caps, 1090);
        glProgramUniform4ui64NV = get(caps, 1091);
        glProgramUniform1ui64vNV = get(caps, 1092);
        glProgramUniform2ui64vNV = get(caps, 1093);
        glProgramUniform3ui64vNV = get(caps, 1094);
        glProgramUniform4ui64vNV = get(caps, 1095);
        glVertexAttribParameteriAMD = get(caps, 1096);
        glQueryObjectParameteruiAMD = get(caps, 1097);
        glGetPerfMonitorGroupsAMD = get(caps, 1098);
        glGetPerfMonitorCountersAMD = get(caps, 1099);
        glGetPerfMonitorGroupStringAMD = get(caps, 1100);
        glGetPerfMonitorCounterStringAMD = get(caps, 1101);
        glGetPerfMonitorCounterInfoAMD = get(caps, 1102);
        glGenPerfMonitorsAMD = get(caps, 1103);
        glDeletePerfMonitorsAMD = get(caps, 1104);
        glSelectPerfMonitorCountersAMD = get(caps, 1105);
        glBeginPerfMonitorAMD = get(caps, 1106);
        glEndPerfMonitorAMD = get(caps, 1107);
        glGetPerfMonitorCounterDataAMD = get(caps, 1108);
        glSetMultisamplefvAMD = get(caps, 1109);
        glTexStorageSparseAMD = get(caps, 1110);
        glTextureStorageSparseAMD = get(caps, 1111);
        glStencilOpValueAMD = get(caps, 1112);
        glTessellationFactorAMD = get(caps, 1113);
        glTessellationModeAMD = get(caps, 1114);
        glElementPointerAPPLE = get(caps, 1115);
        glDrawElementArrayAPPLE = get(caps, 1116);
        glDrawRangeElementArrayAPPLE = get(caps, 1117);
        glMultiDrawElementArrayAPPLE = get(caps, 1118);
        glMultiDrawRangeElementArrayAPPLE = get(caps, 1119);
        glGenFencesAPPLE = get(caps, 1120);
        glDeleteFencesAPPLE = get(caps, 1121);
        glSetFenceAPPLE = get(caps, 1122);
        glIsFenceAPPLE = get(caps, 1123);
        glTestFenceAPPLE = get(caps, 1124);
        glFinishFenceAPPLE = get(caps, 1125);
        glTestObjectAPPLE = get(caps, 1126);
        glFinishObjectAPPLE = get(caps, 1127);
        glBufferParameteriAPPLE = get(caps, 1128);
        glFlushMappedBufferRangeAPPLE = get(caps, 1129);
        glObjectPurgeableAPPLE = get(caps, 1130);
        glObjectUnpurgeableAPPLE = get(caps, 1131);
        glGetObjectParameterivAPPLE = get(caps, 1132);
        glTextureRangeAPPLE = get(caps, 1133);
        glGetTexParameterPointervAPPLE = get(caps, 1134);
        glBindVertexArrayAPPLE = get(caps, 1135);
        glDeleteVertexArraysAPPLE = get(caps, 1136);
        glGenVertexArraysAPPLE = get(caps, 1137);
        glIsVertexArrayAPPLE = get(caps, 1138);
        glVertexArrayRangeAPPLE = get(caps, 1139);
        glFlushVertexArrayRangeAPPLE = get(caps, 1140);
        glVertexArrayParameteriAPPLE = get(caps, 1141);
        glEnableVertexAttribAPPLE = get(caps, 1142);
        glDisableVertexAttribAPPLE = get(caps, 1143);
        glIsVertexAttribEnabledAPPLE = get(caps, 1144);
        glMapVertexAttrib1dAPPLE = get(caps, 1145);
        glMapVertexAttrib1fAPPLE = get(caps, 1146);
        glMapVertexAttrib2dAPPLE = get(caps, 1147);
        glMapVertexAttrib2fAPPLE = get(caps, 1148);
        glGetTextureHandleARB = get(caps, 1149);
        glGetTextureSamplerHandleARB = get(caps, 1150);
        glMakeTextureHandleResidentARB = get(caps, 1151);
        glMakeTextureHandleNonResidentARB = get(caps, 1152);
        glGetImageHandleARB = get(caps, 1153);
        glMakeImageHandleResidentARB = get(caps, 1154);
        glMakeImageHandleNonResidentARB = get(caps, 1155);
        glUniformHandleui64ARB = get(caps, 1156);
        glUniformHandleui64vARB = get(caps, 1157);
        glProgramUniformHandleui64ARB = get(caps, 1158);
        glProgramUniformHandleui64vARB = get(caps, 1159);
        glIsTextureHandleResidentARB = get(caps, 1160);
        glIsImageHandleResidentARB = get(caps, 1161);
        glVertexAttribL1ui64ARB = get(caps, 1162);
        glVertexAttribL1ui64vARB = get(caps, 1163);
        glGetVertexAttribLui64vARB = get(caps, 1164);
        glNamedBufferStorageEXT = get(caps, 1165);
        glCreateSyncFromCLeventARB = get(caps, 1166);
        glClearNamedBufferDataEXT = get(caps, 1167);
        glClearNamedBufferSubDataEXT = get(caps, 1168);
        glClampColorARB = get(caps, 1169);
        glDispatchComputeGroupSizeARB = get(caps, 1170);
        glDebugMessageControlARB = get(caps, 1171);
        glDebugMessageInsertARB = get(caps, 1172);
        glDebugMessageCallbackARB = get(caps, 1173);
        glGetDebugMessageLogARB = get(caps, 1174);
        glDrawBuffersARB = get(caps, 1175);
        glBlendEquationiARB = get(caps, 1176);
        glBlendEquationSeparateiARB = get(caps, 1177);
        glBlendFunciARB = get(caps, 1178);
        glBlendFuncSeparateiARB = get(caps, 1179);
        glDrawArraysInstancedARB = get(caps, 1180);
        glDrawElementsInstancedARB = get(caps, 1181);
        glPrimitiveBoundingBoxARB = get(caps, 1182);
        glNamedFramebufferParameteriEXT = get(caps, 1183);
        glGetNamedFramebufferParameterivEXT = get(caps, 1184);
        glProgramParameteriARB = get(caps, 1185);
        glFramebufferTextureARB = get(caps, 1186);
        glFramebufferTextureLayerARB = get(caps, 1187);
        glFramebufferTextureFaceARB = get(caps, 1188);
        glSpecializeShaderARB = get(caps, 1189);
        glProgramUniform1dEXT = get(caps, 1190);
        glProgramUniform2dEXT = get(caps, 1191);
        glProgramUniform3dEXT = get(caps, 1192);
        glProgramUniform4dEXT = get(caps, 1193);
        glProgramUniform1dvEXT = get(caps, 1194);
        glProgramUniform2dvEXT = get(caps, 1195);
        glProgramUniform3dvEXT = get(caps, 1196);
        glProgramUniform4dvEXT = get(caps, 1197);
        glProgramUniformMatrix2dvEXT = get(caps, 1198);
        glProgramUniformMatrix3dvEXT = get(caps, 1199);
        glProgramUniformMatrix4dvEXT = get(caps, 1200);
        glProgramUniformMatrix2x3dvEXT = get(caps, 1201);
        glProgramUniformMatrix2x4dvEXT = get(caps, 1202);
        glProgramUniformMatrix3x2dvEXT = get(caps, 1203);
        glProgramUniformMatrix3x4dvEXT = get(caps, 1204);
        glProgramUniformMatrix4x2dvEXT = get(caps, 1205);
        glProgramUniformMatrix4x3dvEXT = get(caps, 1206);
        glUniform1i64ARB = get(caps, 1207);
        glUniform1i64vARB = get(caps, 1208);
        glProgramUniform1i64ARB = get(caps, 1209);
        glProgramUniform1i64vARB = get(caps, 1210);
        glUniform2i64ARB = get(caps, 1211);
        glUniform2i64vARB = get(caps, 1212);
        glProgramUniform2i64ARB = get(caps, 1213);
        glProgramUniform2i64vARB = get(caps, 1214);
        glUniform3i64ARB = get(caps, 1215);
        glUniform3i64vARB = get(caps, 1216);
        glProgramUniform3i64ARB = get(caps, 1217);
        glProgramUniform3i64vARB = get(caps, 1218);
        glUniform4i64ARB = get(caps, 1219);
        glUniform4i64vARB = get(caps, 1220);
        glProgramUniform4i64ARB = get(caps, 1221);
        glProgramUniform4i64vARB = get(caps, 1222);
        glUniform1ui64ARB = get(caps, 1223);
        glUniform1ui64vARB = get(caps, 1224);
        glProgramUniform1ui64ARB = get(caps, 1225);
        glProgramUniform1ui64vARB = get(caps, 1226);
        glUniform2ui64ARB = get(caps, 1227);
        glUniform2ui64vARB = get(caps, 1228);
        glProgramUniform2ui64ARB = get(caps, 1229);
        glProgramUniform2ui64vARB = get(caps, 1230);
        glUniform3ui64ARB = get(caps, 1231);
        glUniform3ui64vARB = get(caps, 1232);
        glProgramUniform3ui64ARB = get(caps, 1233);
        glProgramUniform3ui64vARB = get(caps, 1234);
        glUniform4ui64ARB = get(caps, 1235);
        glUniform4ui64vARB = get(caps, 1236);
        glProgramUniform4ui64ARB = get(caps, 1237);
        glProgramUniform4ui64vARB = get(caps, 1238);
        glGetUniformi64vARB = get(caps, 1239);
        glGetUniformui64vARB = get(caps, 1240);
        glGetnUniformi64vARB = get(caps, 1241);
        glGetnUniformui64vARB = get(caps, 1242);
        glColorTable = get(caps, 1243);
        glCopyColorTable = get(caps, 1244);
        glColorTableParameteriv = get(caps, 1245);
        glColorTableParameterfv = get(caps, 1246);
        glGetColorTable = get(caps, 1247);
        glGetColorTableParameteriv = get(caps, 1248);
        glGetColorTableParameterfv = get(caps, 1249);
        glColorSubTable = get(caps, 1250);
        glCopyColorSubTable = get(caps, 1251);
        glConvolutionFilter1D = get(caps, 1252);
        glConvolutionFilter2D = get(caps, 1253);
        glCopyConvolutionFilter1D = get(caps, 1254);
        glCopyConvolutionFilter2D = get(caps, 1255);
        glGetConvolutionFilter = get(caps, 1256);
        glSeparableFilter2D = get(caps, 1257);
        glGetSeparableFilter = get(caps, 1258);
        glConvolutionParameteri = get(caps, 1259);
        glConvolutionParameteriv = get(caps, 1260);
        glConvolutionParameterf = get(caps, 1261);
        glConvolutionParameterfv = get(caps, 1262);
        glGetConvolutionParameteriv = get(caps, 1263);
        glGetConvolutionParameterfv = get(caps, 1264);
        glHistogram = get(caps, 1265);
        glResetHistogram = get(caps, 1266);
        glGetHistogram = get(caps, 1267);
        glGetHistogramParameteriv = get(caps, 1268);
        glGetHistogramParameterfv = get(caps, 1269);
        glMinmax = get(caps, 1270);
        glResetMinmax = get(caps, 1271);
        glGetMinmax = get(caps, 1272);
        glGetMinmaxParameteriv = get(caps, 1273);
        glGetMinmaxParameterfv = get(caps, 1274);
        glMultiDrawArraysIndirectCountARB = get(caps, 1275);
        glMultiDrawElementsIndirectCountARB = get(caps, 1276);
        glVertexAttribDivisorARB = get(caps, 1277);
        glVertexArrayVertexAttribDivisorEXT = get(caps, 1278);
        glCurrentPaletteMatrixARB = get(caps, 1279);
        glMatrixIndexuivARB = get(caps, 1280);
        glMatrixIndexubvARB = get(caps, 1281);
        glMatrixIndexusvARB = get(caps, 1282);
        glMatrixIndexPointerARB = get(caps, 1283);
        glSampleCoverageARB = get(caps, 1284);
        glActiveTextureARB = get(caps, 1285);
        glClientActiveTextureARB = get(caps, 1286);
        glMultiTexCoord1fARB = get(caps, 1287);
        glMultiTexCoord1sARB = get(caps, 1288);
        glMultiTexCoord1iARB = get(caps, 1289);
        glMultiTexCoord1dARB = get(caps, 1290);
        glMultiTexCoord1fvARB = get(caps, 1291);
        glMultiTexCoord1svARB = get(caps, 1292);
        glMultiTexCoord1ivARB = get(caps, 1293);
        glMultiTexCoord1dvARB = get(caps, 1294);
        glMultiTexCoord2fARB = get(caps, 1295);
        glMultiTexCoord2sARB = get(caps, 1296);
        glMultiTexCoord2iARB = get(caps, 1297);
        glMultiTexCoord2dARB = get(caps, 1298);
        glMultiTexCoord2fvARB = get(caps, 1299);
        glMultiTexCoord2svARB = get(caps, 1300);
        glMultiTexCoord2ivARB = get(caps, 1301);
        glMultiTexCoord2dvARB = get(caps, 1302);
        glMultiTexCoord3fARB = get(caps, 1303);
        glMultiTexCoord3sARB = get(caps, 1304);
        glMultiTexCoord3iARB = get(caps, 1305);
        glMultiTexCoord3dARB = get(caps, 1306);
        glMultiTexCoord3fvARB = get(caps, 1307);
        glMultiTexCoord3svARB = get(caps, 1308);
        glMultiTexCoord3ivARB = get(caps, 1309);
        glMultiTexCoord3dvARB = get(caps, 1310);
        glMultiTexCoord4fARB = get(caps, 1311);
        glMultiTexCoord4sARB = get(caps, 1312);
        glMultiTexCoord4iARB = get(caps, 1313);
        glMultiTexCoord4dARB = get(caps, 1314);
        glMultiTexCoord4fvARB = get(caps, 1315);
        glMultiTexCoord4svARB = get(caps, 1316);
        glMultiTexCoord4ivARB = get(caps, 1317);
        glMultiTexCoord4dvARB = get(caps, 1318);
        glGenQueriesARB = get(caps, 1319);
        glDeleteQueriesARB = get(caps, 1320);
        glIsQueryARB = get(caps, 1321);
        glBeginQueryARB = get(caps, 1322);
        glEndQueryARB = get(caps, 1323);
        glGetQueryivARB = get(caps, 1324);
        glGetQueryObjectivARB = get(caps, 1325);
        glGetQueryObjectuivARB = get(caps, 1326);
        glMaxShaderCompilerThreadsARB = get(caps, 1327);
        glPointParameterfARB = get(caps, 1328);
        glPointParameterfvARB = get(caps, 1329);
        glGetGraphicsResetStatusARB = get(caps, 1330);
        glGetnMapdvARB = get(caps, 1331);
        glGetnMapfvARB = get(caps, 1332);
        glGetnMapivARB = get(caps, 1333);
        glGetnPixelMapfvARB = get(caps, 1334);
        glGetnPixelMapuivARB = get(caps, 1335);
        glGetnPixelMapusvARB = get(caps, 1336);
        glGetnPolygonStippleARB = get(caps, 1337);
        glGetnTexImageARB = get(caps, 1338);
        glReadnPixelsARB = get(caps, 1339);
        glGetnColorTableARB = get(caps, 1340);
        glGetnConvolutionFilterARB = get(caps, 1341);
        glGetnSeparableFilterARB = get(caps, 1342);
        glGetnHistogramARB = get(caps, 1343);
        glGetnMinmaxARB = get(caps, 1344);
        glGetnCompressedTexImageARB = get(caps, 1345);
        glGetnUniformfvARB = get(caps, 1346);
        glGetnUniformivARB = get(caps, 1347);
        glGetnUniformuivARB = get(caps, 1348);
        glGetnUniformdvARB = get(caps, 1349);
        glFramebufferSampleLocationsfvARB = get(caps, 1350);
        glNamedFramebufferSampleLocationsfvARB = get(caps, 1351);
        glEvaluateDepthValuesARB = get(caps, 1352);
        glMinSampleShadingARB = get(caps, 1353);
        glDeleteObjectARB = get(caps, 1354);
        glGetHandleARB = get(caps, 1355);
        glDetachObjectARB = get(caps, 1356);
        glCreateShaderObjectARB = get(caps, 1357);
        glShaderSourceARB = get(caps, 1358);
        glCompileShaderARB = get(caps, 1359);
        glCreateProgramObjectARB = get(caps, 1360);
        glAttachObjectARB = get(caps, 1361);
        glLinkProgramARB = get(caps, 1362);
        glUseProgramObjectARB = get(caps, 1363);
        glValidateProgramARB = get(caps, 1364);
        glUniform1fARB = get(caps, 1365);
        glUniform2fARB = get(caps, 1366);
        glUniform3fARB = get(caps, 1367);
        glUniform4fARB = get(caps, 1368);
        glUniform1iARB = get(caps, 1369);
        glUniform2iARB = get(caps, 1370);
        glUniform3iARB = get(caps, 1371);
        glUniform4iARB = get(caps, 1372);
        glUniform1fvARB = get(caps, 1373);
        glUniform2fvARB = get(caps, 1374);
        glUniform3fvARB = get(caps, 1375);
        glUniform4fvARB = get(caps, 1376);
        glUniform1ivARB = get(caps, 1377);
        glUniform2ivARB = get(caps, 1378);
        glUniform3ivARB = get(caps, 1379);
        glUniform4ivARB = get(caps, 1380);
        glUniformMatrix2fvARB = get(caps, 1381);
        glUniformMatrix3fvARB = get(caps, 1382);
        glUniformMatrix4fvARB = get(caps, 1383);
        glGetObjectParameterfvARB = get(caps, 1384);
        glGetObjectParameterivARB = get(caps, 1385);
        glGetInfoLogARB = get(caps, 1386);
        glGetAttachedObjectsARB = get(caps, 1387);
        glGetUniformLocationARB = get(caps, 1388);
        glGetActiveUniformARB = get(caps, 1389);
        glGetUniformfvARB = get(caps, 1390);
        glGetUniformivARB = get(caps, 1391);
        glGetShaderSourceARB = get(caps, 1392);
        glNamedStringARB = get(caps, 1393);
        glDeleteNamedStringARB = get(caps, 1394);
        glCompileShaderIncludeARB = get(caps, 1395);
        glIsNamedStringARB = get(caps, 1396);
        glGetNamedStringARB = get(caps, 1397);
        glGetNamedStringivARB = get(caps, 1398);
        glBufferPageCommitmentARB = get(caps, 1399);
        glNamedBufferPageCommitmentEXT = get(caps, 1400);
        glNamedBufferPageCommitmentARB = get(caps, 1401);
        glTexPageCommitmentARB = get(caps, 1402);
        glTexturePageCommitmentEXT = get(caps, 1403);
        glTexBufferARB = get(caps, 1404);
        glTextureBufferRangeEXT = get(caps, 1405);
        glCompressedTexImage3DARB = get(caps, 1406);
        glCompressedTexImage2DARB = get(caps, 1407);
        glCompressedTexImage1DARB = get(caps, 1408);
        glCompressedTexSubImage3DARB = get(caps, 1409);
        glCompressedTexSubImage2DARB = get(caps, 1410);
        glCompressedTexSubImage1DARB = get(caps, 1411);
        glGetCompressedTexImageARB = get(caps, 1412);
        glTextureStorage1DEXT = get(caps, 1413);
        glTextureStorage2DEXT = get(caps, 1414);
        glTextureStorage3DEXT = get(caps, 1415);
        glTextureStorage2DMultisampleEXT = get(caps, 1416);
        glTextureStorage3DMultisampleEXT = get(caps, 1417);
        glLoadTransposeMatrixfARB = get(caps, 1418);
        glLoadTransposeMatrixdARB = get(caps, 1419);
        glMultTransposeMatrixfARB = get(caps, 1420);
        glMultTransposeMatrixdARB = get(caps, 1421);
        glVertexArrayVertexAttribLOffsetEXT = get(caps, 1422);
        glVertexArrayBindVertexBufferEXT = get(caps, 1423);
        glVertexArrayVertexAttribFormatEXT = get(caps, 1424);
        glVertexArrayVertexAttribIFormatEXT = get(caps, 1425);
        glVertexArrayVertexAttribLFormatEXT = get(caps, 1426);
        glVertexArrayVertexAttribBindingEXT = get(caps, 1427);
        glVertexArrayVertexBindingDivisorEXT = get(caps, 1428);
        glWeightfvARB = get(caps, 1429);
        glWeightbvARB = get(caps, 1430);
        glWeightubvARB = get(caps, 1431);
        glWeightsvARB = get(caps, 1432);
        glWeightusvARB = get(caps, 1433);
        glWeightivARB = get(caps, 1434);
        glWeightuivARB = get(caps, 1435);
        glWeightdvARB = get(caps, 1436);
        glWeightPointerARB = get(caps, 1437);
        glVertexBlendARB = get(caps, 1438);
        glBindBufferARB = get(caps, 1439);
        glDeleteBuffersARB = get(caps, 1440);
        glGenBuffersARB = get(caps, 1441);
        glIsBufferARB = get(caps, 1442);
        glBufferDataARB = get(caps, 1443);
        glBufferSubDataARB = get(caps, 1444);
        glGetBufferSubDataARB = get(caps, 1445);
        glMapBufferARB = get(caps, 1446);
        glUnmapBufferARB = get(caps, 1447);
        glGetBufferParameterivARB = get(caps, 1448);
        glGetBufferPointervARB = get(caps, 1449);
        glVertexAttrib1sARB = get(caps, 1450);
        glVertexAttrib1fARB = get(caps, 1451);
        glVertexAttrib1dARB = get(caps, 1452);
        glVertexAttrib2sARB = get(caps, 1453);
        glVertexAttrib2fARB = get(caps, 1454);
        glVertexAttrib2dARB = get(caps, 1455);
        glVertexAttrib3sARB = get(caps, 1456);
        glVertexAttrib3fARB = get(caps, 1457);
        glVertexAttrib3dARB = get(caps, 1458);
        glVertexAttrib4sARB = get(caps, 1459);
        glVertexAttrib4fARB = get(caps, 1460);
        glVertexAttrib4dARB = get(caps, 1461);
        glVertexAttrib4NubARB = get(caps, 1462);
        glVertexAttrib1svARB = get(caps, 1463);
        glVertexAttrib1fvARB = get(caps, 1464);
        glVertexAttrib1dvARB = get(caps, 1465);
        glVertexAttrib2svARB = get(caps, 1466);
        glVertexAttrib2fvARB = get(caps, 1467);
        glVertexAttrib2dvARB = get(caps, 1468);
        glVertexAttrib3svARB = get(caps, 1469);
        glVertexAttrib3fvARB = get(caps, 1470);
        glVertexAttrib3dvARB = get(caps, 1471);
        glVertexAttrib4fvARB = get(caps, 1472);
        glVertexAttrib4bvARB = get(caps, 1473);
        glVertexAttrib4svARB = get(caps, 1474);
        glVertexAttrib4ivARB = get(caps, 1475);
        glVertexAttrib4ubvARB = get(caps, 1476);
        glVertexAttrib4usvARB = get(caps, 1477);
        glVertexAttrib4uivARB = get(caps, 1478);
        glVertexAttrib4dvARB = get(caps, 1479);
        glVertexAttrib4NbvARB = get(caps, 1480);
        glVertexAttrib4NsvARB = get(caps, 1481);
        glVertexAttrib4NivARB = get(caps, 1482);
        glVertexAttrib4NubvARB = get(caps, 1483);
        glVertexAttrib4NusvARB = get(caps, 1484);
        glVertexAttrib4NuivARB = get(caps, 1485);
        glVertexAttribPointerARB = get(caps, 1486);
        glEnableVertexAttribArrayARB = get(caps, 1487);
        glDisableVertexAttribArrayARB = get(caps, 1488);
        glProgramStringARB = get(caps, 1489);
        glBindProgramARB = get(caps, 1490);
        glDeleteProgramsARB = get(caps, 1491);
        glGenProgramsARB = get(caps, 1492);
        glProgramEnvParameter4dARB = get(caps, 1493);
        glProgramEnvParameter4dvARB = get(caps, 1494);
        glProgramEnvParameter4fARB = get(caps, 1495);
        glProgramEnvParameter4fvARB = get(caps, 1496);
        glProgramLocalParameter4dARB = get(caps, 1497);
        glProgramLocalParameter4dvARB = get(caps, 1498);
        glProgramLocalParameter4fARB = get(caps, 1499);
        glProgramLocalParameter4fvARB = get(caps, 1500);
        glGetProgramEnvParameterfvARB = get(caps, 1501);
        glGetProgramEnvParameterdvARB = get(caps, 1502);
        glGetProgramLocalParameterfvARB = get(caps, 1503);
        glGetProgramLocalParameterdvARB = get(caps, 1504);
        glGetProgramivARB = get(caps, 1505);
        glGetProgramStringARB = get(caps, 1506);
        glGetVertexAttribfvARB = get(caps, 1507);
        glGetVertexAttribdvARB = get(caps, 1508);
        glGetVertexAttribivARB = get(caps, 1509);
        glGetVertexAttribPointervARB = get(caps, 1510);
        glIsProgramARB = get(caps, 1511);
        glBindAttribLocationARB = get(caps, 1512);
        glGetActiveAttribARB = get(caps, 1513);
        glGetAttribLocationARB = get(caps, 1514);
        glWindowPos2iARB = get(caps, 1515);
        glWindowPos2sARB = get(caps, 1516);
        glWindowPos2fARB = get(caps, 1517);
        glWindowPos2dARB = get(caps, 1518);
        glWindowPos2ivARB = get(caps, 1519);
        glWindowPos2svARB = get(caps, 1520);
        glWindowPos2fvARB = get(caps, 1521);
        glWindowPos2dvARB = get(caps, 1522);
        glWindowPos3iARB = get(caps, 1523);
        glWindowPos3sARB = get(caps, 1524);
        glWindowPos3fARB = get(caps, 1525);
        glWindowPos3dARB = get(caps, 1526);
        glWindowPos3ivARB = get(caps, 1527);
        glWindowPos3svARB = get(caps, 1528);
        glWindowPos3fvARB = get(caps, 1529);
        glWindowPos3dvARB = get(caps, 1530);
        glUniformBufferEXT = get(caps, 1531);
        glGetUniformBufferSizeEXT = get(caps, 1532);
        glGetUniformOffsetEXT = get(caps, 1533);
        glBlendColorEXT = get(caps, 1534);
        glBlendEquationSeparateEXT = get(caps, 1535);
        glBlendFuncSeparateEXT = get(caps, 1536);
        glBlendEquationEXT = get(caps, 1537);
        glLockArraysEXT = get(caps, 1538);
        glUnlockArraysEXT = get(caps, 1539);
        glLabelObjectEXT = get(caps, 1540);
        glGetObjectLabelEXT = get(caps, 1541);
        glInsertEventMarkerEXT = get(caps, 1542);
        glPushGroupMarkerEXT = get(caps, 1543);
        glPopGroupMarkerEXT = get(caps, 1544);
        glDepthBoundsEXT = get(caps, 1545);
        glClientAttribDefaultEXT = get(caps, 1546);
        glPushClientAttribDefaultEXT = get(caps, 1547);
        glMatrixLoadfEXT = get(caps, 1548);
        glMatrixLoaddEXT = get(caps, 1549);
        glMatrixMultfEXT = get(caps, 1550);
        glMatrixMultdEXT = get(caps, 1551);
        glMatrixLoadIdentityEXT = get(caps, 1552);
        glMatrixRotatefEXT = get(caps, 1553);
        glMatrixRotatedEXT = get(caps, 1554);
        glMatrixScalefEXT = get(caps, 1555);
        glMatrixScaledEXT = get(caps, 1556);
        glMatrixTranslatefEXT = get(caps, 1557);
        glMatrixTranslatedEXT = get(caps, 1558);
        glMatrixOrthoEXT = get(caps, 1559);
        glMatrixFrustumEXT = get(caps, 1560);
        glMatrixPushEXT = get(caps, 1561);
        glMatrixPopEXT = get(caps, 1562);
        glTextureParameteriEXT = get(caps, 1563);
        glTextureParameterivEXT = get(caps, 1564);
        glTextureParameterfEXT = get(caps, 1565);
        glTextureParameterfvEXT = get(caps, 1566);
        glTextureImage1DEXT = get(caps, 1567);
        glTextureImage2DEXT = get(caps, 1568);
        glTextureSubImage1DEXT = get(caps, 1569);
        glTextureSubImage2DEXT = get(caps, 1570);
        glCopyTextureImage1DEXT = get(caps, 1571);
        glCopyTextureImage2DEXT = get(caps, 1572);
        glCopyTextureSubImage1DEXT = get(caps, 1573);
        glCopyTextureSubImage2DEXT = get(caps, 1574);
        glGetTextureImageEXT = get(caps, 1575);
        glGetTextureParameterfvEXT = get(caps, 1576);
        glGetTextureParameterivEXT = get(caps, 1577);
        glGetTextureLevelParameterfvEXT = get(caps, 1578);
        glGetTextureLevelParameterivEXT = get(caps, 1579);
        glTextureImage3DEXT = get(caps, 1580);
        glTextureSubImage3DEXT = get(caps, 1581);
        glCopyTextureSubImage3DEXT = get(caps, 1582);
        glBindMultiTextureEXT = get(caps, 1583);
        glMultiTexCoordPointerEXT = get(caps, 1584);
        glMultiTexEnvfEXT = get(caps, 1585);
        glMultiTexEnvfvEXT = get(caps, 1586);
        glMultiTexEnviEXT = get(caps, 1587);
        glMultiTexEnvivEXT = get(caps, 1588);
        glMultiTexGendEXT = get(caps, 1589);
        glMultiTexGendvEXT = get(caps, 1590);
        glMultiTexGenfEXT = get(caps, 1591);
        glMultiTexGenfvEXT = get(caps, 1592);
        glMultiTexGeniEXT = get(caps, 1593);
        glMultiTexGenivEXT = get(caps, 1594);
        glGetMultiTexEnvfvEXT = get(caps, 1595);
        glGetMultiTexEnvivEXT = get(caps, 1596);
        glGetMultiTexGendvEXT = get(caps, 1597);
        glGetMultiTexGenfvEXT = get(caps, 1598);
        glGetMultiTexGenivEXT = get(caps, 1599);
        glMultiTexParameteriEXT = get(caps, 1600);
        glMultiTexParameterivEXT = get(caps, 1601);
        glMultiTexParameterfEXT = get(caps, 1602);
        glMultiTexParameterfvEXT = get(caps, 1603);
        glMultiTexImage1DEXT = get(caps, 1604);
        glMultiTexImage2DEXT = get(caps, 1605);
        glMultiTexSubImage1DEXT = get(caps, 1606);
        glMultiTexSubImage2DEXT = get(caps, 1607);
        glCopyMultiTexImage1DEXT = get(caps, 1608);
        glCopyMultiTexImage2DEXT = get(caps, 1609);
        glCopyMultiTexSubImage1DEXT = get(caps, 1610);
        glCopyMultiTexSubImage2DEXT = get(caps, 1611);
        glGetMultiTexImageEXT = get(caps, 1612);
        glGetMultiTexParameterfvEXT = get(caps, 1613);
        glGetMultiTexParameterivEXT = get(caps, 1614);
        glGetMultiTexLevelParameterfvEXT = get(caps, 1615);
        glGetMultiTexLevelParameterivEXT = get(caps, 1616);
        glMultiTexImage3DEXT = get(caps, 1617);
        glMultiTexSubImage3DEXT = get(caps, 1618);
        glCopyMultiTexSubImage3DEXT = get(caps, 1619);
        glEnableClientStateIndexedEXT = get(caps, 1620);
        glDisableClientStateIndexedEXT = get(caps, 1621);
        glEnableClientStateiEXT = get(caps, 1622);
        glDisableClientStateiEXT = get(caps, 1623);
        glGetFloatIndexedvEXT = get(caps, 1624);
        glGetDoubleIndexedvEXT = get(caps, 1625);
        glGetPointerIndexedvEXT = get(caps, 1626);
        glGetFloati_vEXT = get(caps, 1627);
        glGetDoublei_vEXT = get(caps, 1628);
        glGetPointeri_vEXT = get(caps, 1629);
        glEnableIndexedEXT = get(caps, 1630);
        glDisableIndexedEXT = get(caps, 1631);
        glIsEnabledIndexedEXT = get(caps, 1632);
        glGetIntegerIndexedvEXT = get(caps, 1633);
        glGetBooleanIndexedvEXT = get(caps, 1634);
        glNamedProgramStringEXT = get(caps, 1635);
        glNamedProgramLocalParameter4dEXT = get(caps, 1636);
        glNamedProgramLocalParameter4dvEXT = get(caps, 1637);
        glNamedProgramLocalParameter4fEXT = get(caps, 1638);
        glNamedProgramLocalParameter4fvEXT = get(caps, 1639);
        glGetNamedProgramLocalParameterdvEXT = get(caps, 1640);
        glGetNamedProgramLocalParameterfvEXT = get(caps, 1641);
        glGetNamedProgramivEXT = get(caps, 1642);
        glGetNamedProgramStringEXT = get(caps, 1643);
        glCompressedTextureImage3DEXT = get(caps, 1644);
        glCompressedTextureImage2DEXT = get(caps, 1645);
        glCompressedTextureImage1DEXT = get(caps, 1646);
        glCompressedTextureSubImage3DEXT = get(caps, 1647);
        glCompressedTextureSubImage2DEXT = get(caps, 1648);
        glCompressedTextureSubImage1DEXT = get(caps, 1649);
        glGetCompressedTextureImageEXT = get(caps, 1650);
        glCompressedMultiTexImage3DEXT = get(caps, 1651);
        glCompressedMultiTexImage2DEXT = get(caps, 1652);
        glCompressedMultiTexImage1DEXT = get(caps, 1653);
        glCompressedMultiTexSubImage3DEXT = get(caps, 1654);
        glCompressedMultiTexSubImage2DEXT = get(caps, 1655);
        glCompressedMultiTexSubImage1DEXT = get(caps, 1656);
        glGetCompressedMultiTexImageEXT = get(caps, 1657);
        glMatrixLoadTransposefEXT = get(caps, 1658);
        glMatrixLoadTransposedEXT = get(caps, 1659);
        glMatrixMultTransposefEXT = get(caps, 1660);
        glMatrixMultTransposedEXT = get(caps, 1661);
        glNamedBufferDataEXT = get(caps, 1662);
        glNamedBufferSubDataEXT = get(caps, 1663);
        glMapNamedBufferEXT = get(caps, 1664);
        glUnmapNamedBufferEXT = get(caps, 1665);
        glGetNamedBufferParameterivEXT = get(caps, 1666);
        glGetNamedBufferSubDataEXT = get(caps, 1667);
        glProgramUniform1fEXT = get(caps, 1668);
        glProgramUniform2fEXT = get(caps, 1669);
        glProgramUniform3fEXT = get(caps, 1670);
        glProgramUniform4fEXT = get(caps, 1671);
        glProgramUniform1iEXT = get(caps, 1672);
        glProgramUniform2iEXT = get(caps, 1673);
        glProgramUniform3iEXT = get(caps, 1674);
        glProgramUniform4iEXT = get(caps, 1675);
        glProgramUniform1fvEXT = get(caps, 1676);
        glProgramUniform2fvEXT = get(caps, 1677);
        glProgramUniform3fvEXT = get(caps, 1678);
        glProgramUniform4fvEXT = get(caps, 1679);
        glProgramUniform1ivEXT = get(caps, 1680);
        glProgramUniform2ivEXT = get(caps, 1681);
        glProgramUniform3ivEXT = get(caps, 1682);
        glProgramUniform4ivEXT = get(caps, 1683);
        glProgramUniformMatrix2fvEXT = get(caps, 1684);
        glProgramUniformMatrix3fvEXT = get(caps, 1685);
        glProgramUniformMatrix4fvEXT = get(caps, 1686);
        glProgramUniformMatrix2x3fvEXT = get(caps, 1687);
        glProgramUniformMatrix3x2fvEXT = get(caps, 1688);
        glProgramUniformMatrix2x4fvEXT = get(caps, 1689);
        glProgramUniformMatrix4x2fvEXT = get(caps, 1690);
        glProgramUniformMatrix3x4fvEXT = get(caps, 1691);
        glProgramUniformMatrix4x3fvEXT = get(caps, 1692);
        glTextureBufferEXT = get(caps, 1693);
        glMultiTexBufferEXT = get(caps, 1694);
        glTextureParameterIivEXT = get(caps, 1695);
        glTextureParameterIuivEXT = get(caps, 1696);
        glGetTextureParameterIivEXT = get(caps, 1697);
        glGetTextureParameterIuivEXT = get(caps, 1698);
        glMultiTexParameterIivEXT = get(caps, 1699);
        glMultiTexParameterIuivEXT = get(caps, 1700);
        glGetMultiTexParameterIivEXT = get(caps, 1701);
        glGetMultiTexParameterIuivEXT = get(caps, 1702);
        glProgramUniform1uiEXT = get(caps, 1703);
        glProgramUniform2uiEXT = get(caps, 1704);
        glProgramUniform3uiEXT = get(caps, 1705);
        glProgramUniform4uiEXT = get(caps, 1706);
        glProgramUniform1uivEXT = get(caps, 1707);
        glProgramUniform2uivEXT = get(caps, 1708);
        glProgramUniform3uivEXT = get(caps, 1709);
        glProgramUniform4uivEXT = get(caps, 1710);
        glNamedProgramLocalParameters4fvEXT = get(caps, 1711);
        glNamedProgramLocalParameterI4iEXT = get(caps, 1712);
        glNamedProgramLocalParameterI4ivEXT = get(caps, 1713);
        glNamedProgramLocalParametersI4ivEXT = get(caps, 1714);
        glNamedProgramLocalParameterI4uiEXT = get(caps, 1715);
        glNamedProgramLocalParameterI4uivEXT = get(caps, 1716);
        glNamedProgramLocalParametersI4uivEXT = get(caps, 1717);
        glGetNamedProgramLocalParameterIivEXT = get(caps, 1718);
        glGetNamedProgramLocalParameterIuivEXT = get(caps, 1719);
        glNamedRenderbufferStorageEXT = get(caps, 1720);
        glGetNamedRenderbufferParameterivEXT = get(caps, 1721);
        glNamedRenderbufferStorageMultisampleEXT = get(caps, 1722);
        glNamedRenderbufferStorageMultisampleCoverageEXT = get(caps, 1723);
        glCheckNamedFramebufferStatusEXT = get(caps, 1724);
        glNamedFramebufferTexture1DEXT = get(caps, 1725);
        glNamedFramebufferTexture2DEXT = get(caps, 1726);
        glNamedFramebufferTexture3DEXT = get(caps, 1727);
        glNamedFramebufferRenderbufferEXT = get(caps, 1728);
        glGetNamedFramebufferAttachmentParameterivEXT = get(caps, 1729);
        glGenerateTextureMipmapEXT = get(caps, 1730);
        glGenerateMultiTexMipmapEXT = get(caps, 1731);
        glFramebufferDrawBufferEXT = get(caps, 1732);
        glFramebufferDrawBuffersEXT = get(caps, 1733);
        glFramebufferReadBufferEXT = get(caps, 1734);
        glGetFramebufferParameterivEXT = get(caps, 1735);
        glNamedCopyBufferSubDataEXT = get(caps, 1736);
        glNamedFramebufferTextureEXT = get(caps, 1737);
        glNamedFramebufferTextureLayerEXT = get(caps, 1738);
        glNamedFramebufferTextureFaceEXT = get(caps, 1739);
        glTextureRenderbufferEXT = get(caps, 1740);
        glMultiTexRenderbufferEXT = get(caps, 1741);
        glVertexArrayVertexOffsetEXT = get(caps, 1742);
        glVertexArrayColorOffsetEXT = get(caps, 1743);
        glVertexArrayEdgeFlagOffsetEXT = get(caps, 1744);
        glVertexArrayIndexOffsetEXT = get(caps, 1745);
        glVertexArrayNormalOffsetEXT = get(caps, 1746);
        glVertexArrayTexCoordOffsetEXT = get(caps, 1747);
        glVertexArrayMultiTexCoordOffsetEXT = get(caps, 1748);
        glVertexArrayFogCoordOffsetEXT = get(caps, 1749);
        glVertexArraySecondaryColorOffsetEXT = get(caps, 1750);
        glVertexArrayVertexAttribOffsetEXT = get(caps, 1751);
        glVertexArrayVertexAttribIOffsetEXT = get(caps, 1752);
        glEnableVertexArrayEXT = get(caps, 1753);
        glDisableVertexArrayEXT = get(caps, 1754);
        glEnableVertexArrayAttribEXT = get(caps, 1755);
        glDisableVertexArrayAttribEXT = get(caps, 1756);
        glGetVertexArrayIntegervEXT = get(caps, 1757);
        glGetVertexArrayPointervEXT = get(caps, 1758);
        glGetVertexArrayIntegeri_vEXT = get(caps, 1759);
        glGetVertexArrayPointeri_vEXT = get(caps, 1760);
        glMapNamedBufferRangeEXT = get(caps, 1761);
        glFlushMappedNamedBufferRangeEXT = get(caps, 1762);
        glColorMaskIndexedEXT = get(caps, 1763);
        glDrawArraysInstancedEXT = get(caps, 1764);
        glDrawElementsInstancedEXT = get(caps, 1765);
        glEGLImageTargetTexStorageEXT = get(caps, 1766);
        glEGLImageTargetTextureStorageEXT = get(caps, 1767);
        glBufferStorageExternalEXT = get(caps, 1768);
        glNamedBufferStorageExternalEXT = get(caps, 1769);
        glShadingRateEXT = get(caps, 1770);
        glShadingRateCombinerOpsEXT = get(caps, 1771);
        glFramebufferShadingRateEXT = get(caps, 1772);
        glGetFragmentShadingRatesEXT = get(caps, 1773);
        glBlitFramebufferEXT = get(caps, 1774);
        glBlitFramebufferLayersEXT = get(caps, 1775);
        glBlitFramebufferLayerEXT = get(caps, 1776);
        glRenderbufferStorageMultisampleEXT = get(caps, 1777);
        glIsRenderbufferEXT = get(caps, 1778);
        glBindRenderbufferEXT = get(caps, 1779);
        glDeleteRenderbuffersEXT = get(caps, 1780);
        glGenRenderbuffersEXT = get(caps, 1781);
        glRenderbufferStorageEXT = get(caps, 1782);
        glGetRenderbufferParameterivEXT = get(caps, 1783);
        glIsFramebufferEXT = get(caps, 1784);
        glBindFramebufferEXT = get(caps, 1785);
        glDeleteFramebuffersEXT = get(caps, 1786);
        glGenFramebuffersEXT = get(caps, 1787);
        glCheckFramebufferStatusEXT = get(caps, 1788);
        glFramebufferTexture1DEXT = get(caps, 1789);
        glFramebufferTexture2DEXT = get(caps, 1790);
        glFramebufferTexture3DEXT = get(caps, 1791);
        glFramebufferRenderbufferEXT = get(caps, 1792);
        glGetFramebufferAttachmentParameterivEXT = get(caps, 1793);
        glGenerateMipmapEXT = get(caps, 1794);
        glProgramParameteriEXT = get(caps, 1795);
        glFramebufferTextureEXT = get(caps, 1796);
        glFramebufferTextureLayerEXT = get(caps, 1797);
        glFramebufferTextureFaceEXT = get(caps, 1798);
        glProgramEnvParameters4fvEXT = get(caps, 1799);
        glProgramLocalParameters4fvEXT = get(caps, 1800);
        glVertexAttribI1iEXT = get(caps, 1801);
        glVertexAttribI2iEXT = get(caps, 1802);
        glVertexAttribI3iEXT = get(caps, 1803);
        glVertexAttribI4iEXT = get(caps, 1804);
        glVertexAttribI1uiEXT = get(caps, 1805);
        glVertexAttribI2uiEXT = get(caps, 1806);
        glVertexAttribI3uiEXT = get(caps, 1807);
        glVertexAttribI4uiEXT = get(caps, 1808);
        glVertexAttribI1ivEXT = get(caps, 1809);
        glVertexAttribI2ivEXT = get(caps, 1810);
        glVertexAttribI3ivEXT = get(caps, 1811);
        glVertexAttribI4ivEXT = get(caps, 1812);
        glVertexAttribI1uivEXT = get(caps, 1813);
        glVertexAttribI2uivEXT = get(caps, 1814);
        glVertexAttribI3uivEXT = get(caps, 1815);
        glVertexAttribI4uivEXT = get(caps, 1816);
        glVertexAttribI4bvEXT = get(caps, 1817);
        glVertexAttribI4svEXT = get(caps, 1818);
        glVertexAttribI4ubvEXT = get(caps, 1819);
        glVertexAttribI4usvEXT = get(caps, 1820);
        glVertexAttribIPointerEXT = get(caps, 1821);
        glGetVertexAttribIivEXT = get(caps, 1822);
        glGetVertexAttribIuivEXT = get(caps, 1823);
        glGetUniformuivEXT = get(caps, 1824);
        glBindFragDataLocationEXT = get(caps, 1825);
        glGetFragDataLocationEXT = get(caps, 1826);
        glUniform1uiEXT = get(caps, 1827);
        glUniform2uiEXT = get(caps, 1828);
        glUniform3uiEXT = get(caps, 1829);
        glUniform4uiEXT = get(caps, 1830);
        glUniform1uivEXT = get(caps, 1831);
        glUniform2uivEXT = get(caps, 1832);
        glUniform3uivEXT = get(caps, 1833);
        glUniform4uivEXT = get(caps, 1834);
        glGetUnsignedBytevEXT = get(caps, 1835);
        glGetUnsignedBytei_vEXT = get(caps, 1836);
        glDeleteMemoryObjectsEXT = get(caps, 1837);
        glIsMemoryObjectEXT = get(caps, 1838);
        glCreateMemoryObjectsEXT = get(caps, 1839);
        glMemoryObjectParameterivEXT = get(caps, 1840);
        glGetMemoryObjectParameterivEXT = get(caps, 1841);
        glTexStorageMem2DEXT = get(caps, 1842);
        glTexStorageMem2DMultisampleEXT = get(caps, 1843);
        glTexStorageMem3DEXT = get(caps, 1844);
        glTexStorageMem3DMultisampleEXT = get(caps, 1845);
        glBufferStorageMemEXT = get(caps, 1846);
        glTextureStorageMem2DEXT = get(caps, 1847);
        glTextureStorageMem2DMultisampleEXT = get(caps, 1848);
        glTextureStorageMem3DEXT = get(caps, 1849);
        glTextureStorageMem3DMultisampleEXT = get(caps, 1850);
        glNamedBufferStorageMemEXT = get(caps, 1851);
        glTexStorageMem1DEXT = get(caps, 1852);
        glTextureStorageMem1DEXT = get(caps, 1853);
        glImportMemoryFdEXT = get(caps, 1854);
        glImportMemoryWin32HandleEXT = get(caps, 1855);
        glImportMemoryWin32NameEXT = get(caps, 1856);
        glDrawMeshTasksEXT = get(caps, 1857);
        glDrawMeshTasksIndirectEXT = get(caps, 1858);
        glMultiDrawMeshTasksIndirectEXT = get(caps, 1859);
        glMultiDrawMeshTasksIndirectCountEXT = get(caps, 1860);
        glPointParameterfEXT = get(caps, 1861);
        glPointParameterfvEXT = get(caps, 1862);
        glPolygonOffsetClampEXT = get(caps, 1863);
        glProvokingVertexEXT = get(caps, 1864);
        glRasterSamplesEXT = get(caps, 1865);
        glSecondaryColor3bEXT = get(caps, 1866);
        glSecondaryColor3sEXT = get(caps, 1867);
        glSecondaryColor3iEXT = get(caps, 1868);
        glSecondaryColor3fEXT = get(caps, 1869);
        glSecondaryColor3dEXT = get(caps, 1870);
        glSecondaryColor3ubEXT = get(caps, 1871);
        glSecondaryColor3usEXT = get(caps, 1872);
        glSecondaryColor3uiEXT = get(caps, 1873);
        glSecondaryColor3bvEXT = get(caps, 1874);
        glSecondaryColor3svEXT = get(caps, 1875);
        glSecondaryColor3ivEXT = get(caps, 1876);
        glSecondaryColor3fvEXT = get(caps, 1877);
        glSecondaryColor3dvEXT = get(caps, 1878);
        glSecondaryColor3ubvEXT = get(caps, 1879);
        glSecondaryColor3usvEXT = get(caps, 1880);
        glSecondaryColor3uivEXT = get(caps, 1881);
        glSecondaryColorPointerEXT = get(caps, 1882);
        glGenSemaphoresEXT = get(caps, 1883);
        glDeleteSemaphoresEXT = get(caps, 1884);
        glIsSemaphoreEXT = get(caps, 1885);
        glSemaphoreParameterui64vEXT = get(caps, 1886);
        glGetSemaphoreParameterui64vEXT = get(caps, 1887);
        glWaitSemaphoreEXT = get(caps, 1888);
        glSignalSemaphoreEXT = get(caps, 1889);
        glImportSemaphoreFdEXT = get(caps, 1890);
        glImportSemaphoreWin32HandleEXT = get(caps, 1891);
        glImportSemaphoreWin32NameEXT = get(caps, 1892);
        glUseShaderProgramEXT = get(caps, 1893);
        glActiveProgramEXT = get(caps, 1894);
        glCreateShaderProgramEXT = get(caps, 1895);
        glFramebufferFetchBarrierEXT = get(caps, 1896);
        glBindImageTextureEXT = get(caps, 1897);
        glMemoryBarrierEXT = get(caps, 1898);
        glStencilClearTagEXT = get(caps, 1899);
        glActiveStencilFaceEXT = get(caps, 1900);
        glTexBufferEXT = get(caps, 1901);
        glClearColorIiEXT = get(caps, 1902);
        glClearColorIuiEXT = get(caps, 1903);
        glTexParameterIivEXT = get(caps, 1904);
        glTexParameterIuivEXT = get(caps, 1905);
        glGetTexParameterIivEXT = get(caps, 1906);
        glGetTexParameterIuivEXT = get(caps, 1907);
        glTexStorage1DEXT = get(caps, 1908);
        glTexStorage2DEXT = get(caps, 1909);
        glTexStorage3DEXT = get(caps, 1910);
        glGetQueryObjecti64vEXT = get(caps, 1911);
        glGetQueryObjectui64vEXT = get(caps, 1912);
        glBindBufferRangeEXT = get(caps, 1913);
        glBindBufferOffsetEXT = get(caps, 1914);
        glBindBufferBaseEXT = get(caps, 1915);
        glBeginTransformFeedbackEXT = get(caps, 1916);
        glEndTransformFeedbackEXT = get(caps, 1917);
        glTransformFeedbackVaryingsEXT = get(caps, 1918);
        glGetTransformFeedbackVaryingEXT = get(caps, 1919);
        glVertexAttribL1dEXT = get(caps, 1920);
        glVertexAttribL2dEXT = get(caps, 1921);
        glVertexAttribL3dEXT = get(caps, 1922);
        glVertexAttribL4dEXT = get(caps, 1923);
        glVertexAttribL1dvEXT = get(caps, 1924);
        glVertexAttribL2dvEXT = get(caps, 1925);
        glVertexAttribL3dvEXT = get(caps, 1926);
        glVertexAttribL4dvEXT = get(caps, 1927);
        glVertexAttribLPointerEXT = get(caps, 1928);
        glGetVertexAttribLdvEXT = get(caps, 1929);
        glAcquireKeyedMutexWin32EXT = get(caps, 1930);
        glReleaseKeyedMutexWin32EXT = get(caps, 1931);
        glWindowRectanglesEXT = get(caps, 1932);
        glImportSyncEXT = get(caps, 1933);
        glFrameTerminatorGREMEDY = get(caps, 1934);
        glStringMarkerGREMEDY = get(caps, 1935);
        glApplyFramebufferAttachmentCMAAINTEL = get(caps, 1936);
        glSyncTextureINTEL = get(caps, 1937);
        glUnmapTexture2DINTEL = get(caps, 1938);
        glMapTexture2DINTEL = get(caps, 1939);
        glBeginPerfQueryINTEL = get(caps, 1940);
        glCreatePerfQueryINTEL = get(caps, 1941);
        glDeletePerfQueryINTEL = get(caps, 1942);
        glEndPerfQueryINTEL = get(caps, 1943);
        glGetFirstPerfQueryIdINTEL = get(caps, 1944);
        glGetNextPerfQueryIdINTEL = get(caps, 1945);
        glGetPerfCounterInfoINTEL = get(caps, 1946);
        glGetPerfQueryDataINTEL = get(caps, 1947);
        glGetPerfQueryIdByNameINTEL = get(caps, 1948);
        glGetPerfQueryInfoINTEL = get(caps, 1949);
        glBlendBarrierKHR = get(caps, 1950);
        glMaxShaderCompilerThreadsKHR = get(caps, 1951);
        glFramebufferParameteriMESA = get(caps, 1952);
        glGetFramebufferParameterivMESA = get(caps, 1953);
        glAlphaToCoverageDitherControlNV = get(caps, 1954);
        glMultiDrawArraysIndirectBindlessNV = get(caps, 1955);
        glMultiDrawElementsIndirectBindlessNV = get(caps, 1956);
        glMultiDrawArraysIndirectBindlessCountNV = get(caps, 1957);
        glMultiDrawElementsIndirectBindlessCountNV = get(caps, 1958);
        glGetTextureHandleNV = get(caps, 1959);
        glGetTextureSamplerHandleNV = get(caps, 1960);
        glMakeTextureHandleResidentNV = get(caps, 1961);
        glMakeTextureHandleNonResidentNV = get(caps, 1962);
        glGetImageHandleNV = get(caps, 1963);
        glMakeImageHandleResidentNV = get(caps, 1964);
        glMakeImageHandleNonResidentNV = get(caps, 1965);
        glUniformHandleui64NV = get(caps, 1966);
        glUniformHandleui64vNV = get(caps, 1967);
        glProgramUniformHandleui64NV = get(caps, 1968);
        glProgramUniformHandleui64vNV = get(caps, 1969);
        glIsTextureHandleResidentNV = get(caps, 1970);
        glIsImageHandleResidentNV = get(caps, 1971);
        glBlendParameteriNV = get(caps, 1972);
        glBlendBarrierNV = get(caps, 1973);
        glViewportPositionWScaleNV = get(caps, 1974);
        glCreateStatesNV = get(caps, 1975);
        glDeleteStatesNV = get(caps, 1976);
        glIsStateNV = get(caps, 1977);
        glStateCaptureNV = get(caps, 1978);
        glGetCommandHeaderNV = get(caps, 1979);
        glGetStageIndexNV = get(caps, 1980);
        glDrawCommandsNV = get(caps, 1981);
        glDrawCommandsAddressNV = get(caps, 1982);
        glDrawCommandsStatesNV = get(caps, 1983);
        glDrawCommandsStatesAddressNV = get(caps, 1984);
        glCreateCommandListsNV = get(caps, 1985);
        glDeleteCommandListsNV = get(caps, 1986);
        glIsCommandListNV = get(caps, 1987);
        glListDrawCommandsStatesClientNV = get(caps, 1988);
        glCommandListSegmentsNV = get(caps, 1989);
        glCompileCommandListNV = get(caps, 1990);
        glCallCommandListNV = get(caps, 1991);
        glBeginConditionalRenderNV = get(caps, 1992);
        glEndConditionalRenderNV = get(caps, 1993);
        glSubpixelPrecisionBiasNV = get(caps, 1994);
        glConservativeRasterParameterfNV = get(caps, 1995);
        glConservativeRasterParameteriNV = get(caps, 1996);
        glCopyImageSubDataNV = get(caps, 1997);
        glDepthRangedNV = get(caps, 1998);
        glClearDepthdNV = get(caps, 1999);
        glDepthBoundsdNV = get(caps, 2000);
        glDrawTextureNV = get(caps, 2001);
        glDrawVkImageNV = get(caps, 2002);
        glGetVkProcAddrNV = get(caps, 2003);
        glWaitVkSemaphoreNV = get(caps, 2004);
        glSignalVkSemaphoreNV = get(caps, 2005);
        glSignalVkFenceNV = get(caps, 2006);
        glGetMultisamplefvNV = get(caps, 2007);
        glSampleMaskIndexedNV = get(caps, 2008);
        glTexRenderbufferNV = get(caps, 2009);
        glDeleteFencesNV = get(caps, 2010);
        glGenFencesNV = get(caps, 2011);
        glIsFenceNV = get(caps, 2012);
        glTestFenceNV = get(caps, 2013);
        glGetFenceivNV = get(caps, 2014);
        glFinishFenceNV = get(caps, 2015);
        glSetFenceNV = get(caps, 2016);
        glFragmentCoverageColorNV = get(caps, 2017);
        glCoverageModulationTableNV = get(caps, 2018);
        glGetCoverageModulationTableNV = get(caps, 2019);
        glCoverageModulationNV = get(caps, 2020);
        glRenderbufferStorageMultisampleCoverageNV = get(caps, 2021);
        glRenderGpuMaskNV = get(caps, 2022);
        glMulticastBufferSubDataNV = get(caps, 2023);
        glMulticastCopyBufferSubDataNV = get(caps, 2024);
        glMulticastCopyImageSubDataNV = get(caps, 2025);
        glMulticastBlitFramebufferNV = get(caps, 2026);
        glMulticastFramebufferSampleLocationsfvNV = get(caps, 2027);
        glMulticastBarrierNV = get(caps, 2028);
        glMulticastWaitSyncNV = get(caps, 2029);
        glMulticastGetQueryObjectivNV = get(caps, 2030);
        glMulticastGetQueryObjectuivNV = get(caps, 2031);
        glMulticastGetQueryObjecti64vNV = get(caps, 2032);
        glMulticastGetQueryObjectui64vNV = get(caps, 2033);
        glVertex2hNV = get(caps, 2034);
        glVertex2hvNV = get(caps, 2035);
        glVertex3hNV = get(caps, 2036);
        glVertex3hvNV = get(caps, 2037);
        glVertex4hNV = get(caps, 2038);
        glVertex4hvNV = get(caps, 2039);
        glNormal3hNV = get(caps, 2040);
        glNormal3hvNV = get(caps, 2041);
        glColor3hNV = get(caps, 2042);
        glColor3hvNV = get(caps, 2043);
        glColor4hNV = get(caps, 2044);
        glColor4hvNV = get(caps, 2045);
        glTexCoord1hNV = get(caps, 2046);
        glTexCoord1hvNV = get(caps, 2047);
        glTexCoord2hNV = get(caps, 2048);
        glTexCoord2hvNV = get(caps, 2049);
        glTexCoord3hNV = get(caps, 2050);
        glTexCoord3hvNV = get(caps, 2051);
        glTexCoord4hNV = get(caps, 2052);
        glTexCoord4hvNV = get(caps, 2053);
        glMultiTexCoord1hNV = get(caps, 2054);
        glMultiTexCoord1hvNV = get(caps, 2055);
        glMultiTexCoord2hNV = get(caps, 2056);
        glMultiTexCoord2hvNV = get(caps, 2057);
        glMultiTexCoord3hNV = get(caps, 2058);
        glMultiTexCoord3hvNV = get(caps, 2059);
        glMultiTexCoord4hNV = get(caps, 2060);
        glMultiTexCoord4hvNV = get(caps, 2061);
        glFogCoordhNV = get(caps, 2062);
        glFogCoordhvNV = get(caps, 2063);
        glSecondaryColor3hNV = get(caps, 2064);
        glSecondaryColor3hvNV = get(caps, 2065);
        glVertexWeighthNV = get(caps, 2066);
        glVertexWeighthvNV = get(caps, 2067);
        glVertexAttrib1hNV = get(caps, 2068);
        glVertexAttrib1hvNV = get(caps, 2069);
        glVertexAttrib2hNV = get(caps, 2070);
        glVertexAttrib2hvNV = get(caps, 2071);
        glVertexAttrib3hNV = get(caps, 2072);
        glVertexAttrib3hvNV = get(caps, 2073);
        glVertexAttrib4hNV = get(caps, 2074);
        glVertexAttrib4hvNV = get(caps, 2075);
        glVertexAttribs1hvNV = get(caps, 2076);
        glVertexAttribs2hvNV = get(caps, 2077);
        glVertexAttribs3hvNV = get(caps, 2078);
        glVertexAttribs4hvNV = get(caps, 2079);
        glGetInternalformatSampleivNV = get(caps, 2080);
        glGetMemoryObjectDetachedResourcesuivNV = get(caps, 2081);
        glResetMemoryObjectParameterNV = get(caps, 2082);
        glTexAttachMemoryNV = get(caps, 2083);
        glBufferAttachMemoryNV = get(caps, 2084);
        glTextureAttachMemoryNV = get(caps, 2085);
        glNamedBufferAttachMemoryNV = get(caps, 2086);
        glBufferPageCommitmentMemNV = get(caps, 2087);
        glNamedBufferPageCommitmentMemNV = get(caps, 2088);
        glTexPageCommitmentMemNV = get(caps, 2089);
        glTexturePageCommitmentMemNV = get(caps, 2090);
        glDrawMeshTasksNV = get(caps, 2091);
        glDrawMeshTasksIndirectNV = get(caps, 2092);
        glMultiDrawMeshTasksIndirectNV = get(caps, 2093);
        glMultiDrawMeshTasksIndirectCountNV = get(caps, 2094);
        glPathCommandsNV = get(caps, 2095);
        glPathCoordsNV = get(caps, 2096);
        glPathSubCommandsNV = get(caps, 2097);
        glPathSubCoordsNV = get(caps, 2098);
        glPathStringNV = get(caps, 2099);
        glPathGlyphsNV = get(caps, 2100);
        glPathGlyphRangeNV = get(caps, 2101);
        glPathGlyphIndexArrayNV = get(caps, 2102);
        glPathMemoryGlyphIndexArrayNV = get(caps, 2103);
        glCopyPathNV = get(caps, 2104);
        glWeightPathsNV = get(caps, 2105);
        glInterpolatePathsNV = get(caps, 2106);
        glTransformPathNV = get(caps, 2107);
        glPathParameterivNV = get(caps, 2108);
        glPathParameteriNV = get(caps, 2109);
        glPathParameterfvNV = get(caps, 2110);
        glPathParameterfNV = get(caps, 2111);
        glPathDashArrayNV = get(caps, 2112);
        glGenPathsNV = get(caps, 2113);
        glDeletePathsNV = get(caps, 2114);
        glIsPathNV = get(caps, 2115);
        glPathStencilFuncNV = get(caps, 2116);
        glPathStencilDepthOffsetNV = get(caps, 2117);
        glStencilFillPathNV = get(caps, 2118);
        glStencilStrokePathNV = get(caps, 2119);
        glStencilFillPathInstancedNV = get(caps, 2120);
        glStencilStrokePathInstancedNV = get(caps, 2121);
        glPathCoverDepthFuncNV = get(caps, 2122);
        glPathColorGenNV = get(caps, 2123);
        glPathTexGenNV = get(caps, 2124);
        glPathFogGenNV = get(caps, 2125);
        glCoverFillPathNV = get(caps, 2126);
        glCoverStrokePathNV = get(caps, 2127);
        glCoverFillPathInstancedNV = get(caps, 2128);
        glCoverStrokePathInstancedNV = get(caps, 2129);
        glStencilThenCoverFillPathNV = get(caps, 2130);
        glStencilThenCoverStrokePathNV = get(caps, 2131);
        glStencilThenCoverFillPathInstancedNV = get(caps, 2132);
        glStencilThenCoverStrokePathInstancedNV = get(caps, 2133);
        glPathGlyphIndexRangeNV = get(caps, 2134);
        glProgramPathFragmentInputGenNV = get(caps, 2135);
        glGetPathParameterivNV = get(caps, 2136);
        glGetPathParameterfvNV = get(caps, 2137);
        glGetPathCommandsNV = get(caps, 2138);
        glGetPathCoordsNV = get(caps, 2139);
        glGetPathDashArrayNV = get(caps, 2140);
        glGetPathMetricsNV = get(caps, 2141);
        glGetPathMetricRangeNV = get(caps, 2142);
        glGetPathSpacingNV = get(caps, 2143);
        glGetPathColorGenivNV = get(caps, 2144);
        glGetPathColorGenfvNV = get(caps, 2145);
        glGetPathTexGenivNV = get(caps, 2146);
        glGetPathTexGenfvNV = get(caps, 2147);
        glIsPointInFillPathNV = get(caps, 2148);
        glIsPointInStrokePathNV = get(caps, 2149);
        glGetPathLengthNV = get(caps, 2150);
        glPointAlongPathNV = get(caps, 2151);
        glMatrixLoad3x2fNV = get(caps, 2152);
        glMatrixLoad3x3fNV = get(caps, 2153);
        glMatrixLoadTranspose3x3fNV = get(caps, 2154);
        glMatrixMult3x2fNV = get(caps, 2155);
        glMatrixMult3x3fNV = get(caps, 2156);
        glMatrixMultTranspose3x3fNV = get(caps, 2157);
        glGetProgramResourcefvNV = get(caps, 2158);
        glPixelDataRangeNV = get(caps, 2159);
        glFlushPixelDataRangeNV = get(caps, 2160);
        glPointParameteriNV = get(caps, 2161);
        glPointParameterivNV = get(caps, 2162);
        glPrimitiveRestartNV = get(caps, 2163);
        glPrimitiveRestartIndexNV = get(caps, 2164);
        glQueryResourceNV = get(caps, 2165);
        glGenQueryResourceTagNV = get(caps, 2166);
        glDeleteQueryResourceTagNV = get(caps, 2167);
        glQueryResourceTagNV = get(caps, 2168);
        glFramebufferSampleLocationsfvNV = get(caps, 2169);
        glNamedFramebufferSampleLocationsfvNV = get(caps, 2170);
        glResolveDepthValuesNV = get(caps, 2171);
        glScissorExclusiveArrayvNV = get(caps, 2172);
        glScissorExclusiveNV = get(caps, 2173);
        glMakeBufferResidentNV = get(caps, 2174);
        glMakeBufferNonResidentNV = get(caps, 2175);
        glIsBufferResidentNV = get(caps, 2176);
        glMakeNamedBufferResidentNV = get(caps, 2177);
        glMakeNamedBufferNonResidentNV = get(caps, 2178);
        glIsNamedBufferResidentNV = get(caps, 2179);
        glGetBufferParameterui64vNV = get(caps, 2180);
        glGetNamedBufferParameterui64vNV = get(caps, 2181);
        glGetIntegerui64vNV = get(caps, 2182);
        glUniformui64NV = get(caps, 2183);
        glUniformui64vNV = get(caps, 2184);
        glProgramUniformui64NV = get(caps, 2185);
        glProgramUniformui64vNV = get(caps, 2186);
        glBindShadingRateImageNV = get(caps, 2187);
        glShadingRateImagePaletteNV = get(caps, 2188);
        glGetShadingRateImagePaletteNV = get(caps, 2189);
        glShadingRateImageBarrierNV = get(caps, 2190);
        glShadingRateSampleOrderNV = get(caps, 2191);
        glShadingRateSampleOrderCustomNV = get(caps, 2192);
        glGetShadingRateSampleLocationivNV = get(caps, 2193);
        glTextureBarrierNV = get(caps, 2194);
        glTexImage2DMultisampleCoverageNV = get(caps, 2195);
        glTexImage3DMultisampleCoverageNV = get(caps, 2196);
        glTextureImage2DMultisampleNV = get(caps, 2197);
        glTextureImage3DMultisampleNV = get(caps, 2198);
        glTextureImage2DMultisampleCoverageNV = get(caps, 2199);
        glTextureImage3DMultisampleCoverageNV = get(caps, 2200);
        glCreateSemaphoresNV = get(caps, 2201);
        glSemaphoreParameterivNV = get(caps, 2202);
        glGetSemaphoreParameterivNV = get(caps, 2203);
        glBeginTransformFeedbackNV = get(caps, 2204);
        glEndTransformFeedbackNV = get(caps, 2205);
        glTransformFeedbackAttribsNV = get(caps, 2206);
        glBindBufferRangeNV = get(caps, 2207);
        glBindBufferOffsetNV = get(caps, 2208);
        glBindBufferBaseNV = get(caps, 2209);
        glTransformFeedbackVaryingsNV = get(caps, 2210);
        glActiveVaryingNV = get(caps, 2211);
        glGetVaryingLocationNV = get(caps, 2212);
        glGetActiveVaryingNV = get(caps, 2213);
        glGetTransformFeedbackVaryingNV = get(caps, 2214);
        glTransformFeedbackStreamAttribsNV = get(caps, 2215);
        glBindTransformFeedbackNV = get(caps, 2216);
        glDeleteTransformFeedbacksNV = get(caps, 2217);
        glGenTransformFeedbacksNV = get(caps, 2218);
        glIsTransformFeedbackNV = get(caps, 2219);
        glPauseTransformFeedbackNV = get(caps, 2220);
        glResumeTransformFeedbackNV = get(caps, 2221);
        glDrawTransformFeedbackNV = get(caps, 2222);
        glVertexArrayRangeNV = get(caps, 2223);
        glFlushVertexArrayRangeNV = get(caps, 2224);
        glVertexAttribL1i64NV = get(caps, 2225);
        glVertexAttribL2i64NV = get(caps, 2226);
        glVertexAttribL3i64NV = get(caps, 2227);
        glVertexAttribL4i64NV = get(caps, 2228);
        glVertexAttribL1i64vNV = get(caps, 2229);
        glVertexAttribL2i64vNV = get(caps, 2230);
        glVertexAttribL3i64vNV = get(caps, 2231);
        glVertexAttribL4i64vNV = get(caps, 2232);
        glVertexAttribL1ui64NV = get(caps, 2233);
        glVertexAttribL2ui64NV = get(caps, 2234);
        glVertexAttribL3ui64NV = get(caps, 2235);
        glVertexAttribL4ui64NV = get(caps, 2236);
        glVertexAttribL1ui64vNV = get(caps, 2237);
        glVertexAttribL2ui64vNV = get(caps, 2238);
        glVertexAttribL3ui64vNV = get(caps, 2239);
        glVertexAttribL4ui64vNV = get(caps, 2240);
        glGetVertexAttribLi64vNV = get(caps, 2241);
        glGetVertexAttribLui64vNV = get(caps, 2242);
        glVertexAttribLFormatNV = get(caps, 2243);
        glBufferAddressRangeNV = get(caps, 2244);
        glVertexFormatNV = get(caps, 2245);
        glNormalFormatNV = get(caps, 2246);
        glColorFormatNV = get(caps, 2247);
        glIndexFormatNV = get(caps, 2248);
        glTexCoordFormatNV = get(caps, 2249);
        glEdgeFlagFormatNV = get(caps, 2250);
        glSecondaryColorFormatNV = get(caps, 2251);
        glFogCoordFormatNV = get(caps, 2252);
        glVertexAttribFormatNV = get(caps, 2253);
        glVertexAttribIFormatNV = get(caps, 2254);
        glGetIntegerui64i_vNV = get(caps, 2255);
        glViewportSwizzleNV = get(caps, 2256);
        glBeginConditionalRenderNVX = get(caps, 2257);
        glEndConditionalRenderNVX = get(caps, 2258);
        glAsyncCopyImageSubDataNVX = get(caps, 2259);
        glAsyncCopyBufferSubDataNVX = get(caps, 2260);
        glUploadGpuMaskNVX = get(caps, 2261);
        glMulticastViewportArrayvNVX = get(caps, 2262);
        glMulticastScissorArrayvNVX = get(caps, 2263);
        glMulticastViewportPositionWScaleNVX = get(caps, 2264);
        glCreateProgressFenceNVX = get(caps, 2265);
        glSignalSemaphoreui64NVX = get(caps, 2266);
        glWaitSemaphoreui64NVX = get(caps, 2267);
        glClientWaitSemaphoreui64NVX = get(caps, 2268);
        glFramebufferTextureMultiviewOVR = get(caps, 2269);
        glNamedFramebufferTextureMultiviewOVR = get(caps, 2270);

        addresses = ThreadLocalUtil.setupAddressBuffer(caps);
    }
    
    private static MemorySegment get(PointerBuffer caps, int index) {
        var address = caps.get(index);
        return address == NULL ? MemorySegment.NULL : MemorySegment.ofAddress(address);
    }

    /** Returns the buffer of OpenGL function pointers. */
    public PointerBuffer getAddressBuffer() {
        return addresses;
    }

    /** Ensures that the lwjgl_opengl shared library has been loaded. */
    public static void initialize() {
        // intentionally empty to trigger static initializer
    }

    private static boolean check_GL11(FunctionProvider provider, PointerBuffer caps, Set<String> ext, boolean fc) {
        if (!ext.contains("OpenGL11")) {
            return false;
        }

        int flag0 = !fc || ext.contains("GL_NV_vertex_buffer_unified_memory") ? 0 : Integer.MIN_VALUE;

        return ((fc || checkFunctions(provider, caps, new int[] {
            2, 3, 4, 5, 6, 8, 10, 11, 13, 16, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45,
            46, 47, 48, 49, 50, 52, 53, 54, 56, 64, 65, 66, 67, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 85, 86, 87, 88, 90, 93, 99, 100, 101,
            102, 103, 104, 105, 106, 107, 108, 110, 112, 113, 114, 115, 116, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 138, 140,
            141, 142, 143, 144, 145, 146, 147, 148, 150, 151, 152, 153, 154, 156, 157, 158, 159, 160, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 171,
            172, 173, 174, 175, 176, 177, 178, 179, 180, 181, 182, 183, 184, 185, 186, 187, 188, 189, 192, 193, 194, 198, 199, 200, 201, 202, 203, 204, 205,
            206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, 225, 226, 227, 228, 229, 230, 231, 234, 235, 236,
            237, 238, 239, 240, 241, 242, 243, 244, 245, 246, 248, 249, 253, 254, 255, 256, 257, 258, 259, 260, 261, 262, 263, 264, 265, 266, 267, 268, 269,
            270, 271, 272, 273, 274, 275, 276, 277, 278, 279, 280, 281, 282, 283, 284, 285, 286, 287, 288, 289, 290, 291, 292, 293, 294, 295, 308, 309, 310,
            311, 312, 313, 314, 315, 316, 317, 318, 319, 320, 321, 322, 323, 324, 325, 326, 327, 328, 329, 330, 331, 332, 333, 334
        },
            "glAccum", "glAlphaFunc", "glAreTexturesResident", "glArrayElement", "glBegin", "glBitmap", "glCallList", "glCallLists", "glClearAccum",
            "glClearIndex", "glClipPlane", "glColor3b", "glColor3s", "glColor3i", "glColor3f", "glColor3d", "glColor3ub", "glColor3us", "glColor3ui",
            "glColor3bv", "glColor3sv", "glColor3iv", "glColor3fv", "glColor3dv", "glColor3ubv", "glColor3usv", "glColor3uiv", "glColor4b", "glColor4s",
            "glColor4i", "glColor4f", "glColor4d", "glColor4ub", "glColor4us", "glColor4ui", "glColor4bv", "glColor4sv", "glColor4iv", "glColor4fv",
            "glColor4dv", "glColor4ubv", "glColor4usv", "glColor4uiv", "glColorMaterial", "glColorPointer", "glCopyPixels", "glDeleteLists", "glDrawPixels",
            "glEdgeFlag", "glEdgeFlagv", "glEdgeFlagPointer", "glEnd", "glEvalCoord1f", "glEvalCoord1fv", "glEvalCoord1d", "glEvalCoord1dv", "glEvalCoord2f",
            "glEvalCoord2fv", "glEvalCoord2d", "glEvalCoord2dv", "glEvalMesh1", "glEvalMesh2", "glEvalPoint1", "glEvalPoint2", "glFeedbackBuffer", "glFogi",
            "glFogiv", "glFogf", "glFogfv", "glGenLists", "glGetClipPlane", "glGetLightiv", "glGetLightfv", "glGetMapiv", "glGetMapfv", "glGetMapdv",
            "glGetMaterialiv", "glGetMaterialfv", "glGetPixelMapfv", "glGetPixelMapusv", "glGetPixelMapuiv", "glGetPolygonStipple", "glGetTexEnviv",
            "glGetTexEnvfv", "glGetTexGeniv", "glGetTexGenfv", "glGetTexGendv", "glIndexi", "glIndexub", "glIndexs", "glIndexf", "glIndexd", "glIndexiv",
            "glIndexubv", "glIndexsv", "glIndexfv", "glIndexdv", "glIndexMask", "glIndexPointer", "glInitNames", "glInterleavedArrays", "glIsList",
            "glLightModeli", "glLightModelf", "glLightModeliv", "glLightModelfv", "glLighti", "glLightf", "glLightiv", "glLightfv", "glLineStipple",
            "glListBase", "glLoadMatrixf", "glLoadMatrixd", "glLoadIdentity", "glLoadName", "glMap1f", "glMap1d", "glMap2f", "glMap2d", "glMapGrid1f",
            "glMapGrid1d", "glMapGrid2f", "glMapGrid2d", "glMateriali", "glMaterialf", "glMaterialiv", "glMaterialfv", "glMatrixMode", "glMultMatrixf",
            "glMultMatrixd", "glFrustum", "glNewList", "glEndList", "glNormal3f", "glNormal3b", "glNormal3s", "glNormal3i", "glNormal3d", "glNormal3fv",
            "glNormal3bv", "glNormal3sv", "glNormal3iv", "glNormal3dv", "glNormalPointer", "glOrtho", "glPassThrough", "glPixelMapfv", "glPixelMapusv",
            "glPixelMapuiv", "glPixelTransferi", "glPixelTransferf", "glPixelZoom", "glPolygonStipple", "glPushAttrib", "glPushClientAttrib", "glPopAttrib",
            "glPopClientAttrib", "glPopMatrix", "glPopName", "glPrioritizeTextures", "glPushMatrix", "glPushName", "glRasterPos2i", "glRasterPos2s",
            "glRasterPos2f", "glRasterPos2d", "glRasterPos2iv", "glRasterPos2sv", "glRasterPos2fv", "glRasterPos2dv", "glRasterPos3i", "glRasterPos3s",
            "glRasterPos3f", "glRasterPos3d", "glRasterPos3iv", "glRasterPos3sv", "glRasterPos3fv", "glRasterPos3dv", "glRasterPos4i", "glRasterPos4s",
            "glRasterPos4f", "glRasterPos4d", "glRasterPos4iv", "glRasterPos4sv", "glRasterPos4fv", "glRasterPos4dv", "glRecti", "glRects", "glRectf",
            "glRectd", "glRectiv", "glRectsv", "glRectfv", "glRectdv", "glRenderMode", "glRotatef", "glRotated", "glScalef", "glScaled", "glSelectBuffer",
            "glShadeModel", "glTexCoord1f", "glTexCoord1s", "glTexCoord1i", "glTexCoord1d", "glTexCoord1fv", "glTexCoord1sv", "glTexCoord1iv", "glTexCoord1dv",
            "glTexCoord2f", "glTexCoord2s", "glTexCoord2i", "glTexCoord2d", "glTexCoord2fv", "glTexCoord2sv", "glTexCoord2iv", "glTexCoord2dv", "glTexCoord3f",
            "glTexCoord3s", "glTexCoord3i", "glTexCoord3d", "glTexCoord3fv", "glTexCoord3sv", "glTexCoord3iv", "glTexCoord3dv", "glTexCoord4f", "glTexCoord4s",
            "glTexCoord4i", "glTexCoord4d", "glTexCoord4fv", "glTexCoord4sv", "glTexCoord4iv", "glTexCoord4dv", "glTexCoordPointer", "glTexEnvi", "glTexEnviv",
            "glTexEnvf", "glTexEnvfv", "glTexGeni", "glTexGeniv", "glTexGenf", "glTexGenfv", "glTexGend", "glTexGendv", "glTranslatef", "glTranslated",
            "glVertex2f", "glVertex2s", "glVertex2i", "glVertex2d", "glVertex2fv", "glVertex2sv", "glVertex2iv", "glVertex2dv", "glVertex3f", "glVertex3s",
            "glVertex3i", "glVertex3d", "glVertex3fv", "glVertex3sv", "glVertex3iv", "glVertex3dv", "glVertex4f", "glVertex4s", "glVertex4i", "glVertex4d",
            "glVertex4fv", "glVertex4sv", "glVertex4iv", "glVertex4dv", "glVertexPointer"
        )) && checkFunctions(provider, caps, new int[] {
            0, 1, 7, 9, 12, 14, 15, 17, 51, 55, 57, 58, 59, flag0 + 60, 61, 62, 63, flag0 + 68, 83, 84, 89, 91, 92, 94, 95, 96, 97, 98, 109, 111, 117, 118, 119,
            120, 121, 122, 137, 139, 149, 155, 190, 191, 195, 196, 197, 232, 233, 247, 250, 251, 252, 296, 297, 298, 299, 300, 301, 302, 303, 304, 305, 306,
            307, 335
        },
            "glEnable", "glDisable", "glBindTexture", "glBlendFunc", "glClear", "glClearColor", "glClearDepth", "glClearStencil", "glColorMask", "glCullFace",
            "glDepthFunc", "glDepthMask", "glDepthRange", "glDisableClientState", "glDrawArrays", "glDrawBuffer", "glDrawElements", "glEnableClientState",
            "glFinish", "glFlush", "glFrontFace", "glGenTextures", "glDeleteTextures", "glGetBooleanv", "glGetFloatv", "glGetIntegerv", "glGetDoublev",
            "glGetError", "glGetPointerv", "glGetString", "glGetTexImage", "glGetTexLevelParameteriv", "glGetTexLevelParameterfv", "glGetTexParameteriv",
            "glGetTexParameterfv", "glHint", "glIsEnabled", "glIsTexture", "glLineWidth", "glLogicOp", "glPixelStorei", "glPixelStoref", "glPointSize",
            "glPolygonMode", "glPolygonOffset", "glReadBuffer", "glReadPixels", "glScissor", "glStencilFunc", "glStencilMask", "glStencilOp", "glTexImage1D",
            "glTexImage2D", "glCopyTexImage1D", "glCopyTexImage2D", "glCopyTexSubImage1D", "glCopyTexSubImage2D", "glTexParameteri", "glTexParameteriv",
            "glTexParameterf", "glTexParameterfv", "glTexSubImage1D", "glTexSubImage2D", "glViewport"
        )) || reportMissing("GL", "OpenGL11");
    }

    private static boolean check_GL12(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL12")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            336, 337, 338, 339
        },
            "glTexImage3D", "glTexSubImage3D", "glCopyTexSubImage3D", "glDrawRangeElements"
        )) || reportMissing("GL", "OpenGL12");
    }

    private static boolean check_GL13(FunctionProvider provider, PointerBuffer caps, Set<String> ext, boolean fc) {
        if (!ext.contains("OpenGL13")) {
            return false;
        }

        return ((fc || checkFunctions(provider, caps, new int[] {
            349, 350, 351, 352, 353, 354, 355, 356, 357, 358, 359, 360, 361, 362, 363, 364, 365, 366, 367, 368, 369, 370, 371, 372, 373, 374, 375, 376, 377,
            378, 379, 380, 381, 382, 383, 384, 385
        },
            "glClientActiveTexture", "glMultiTexCoord1f", "glMultiTexCoord1s", "glMultiTexCoord1i", "glMultiTexCoord1d", "glMultiTexCoord1fv",
            "glMultiTexCoord1sv", "glMultiTexCoord1iv", "glMultiTexCoord1dv", "glMultiTexCoord2f", "glMultiTexCoord2s", "glMultiTexCoord2i",
            "glMultiTexCoord2d", "glMultiTexCoord2fv", "glMultiTexCoord2sv", "glMultiTexCoord2iv", "glMultiTexCoord2dv", "glMultiTexCoord3f",
            "glMultiTexCoord3s", "glMultiTexCoord3i", "glMultiTexCoord3d", "glMultiTexCoord3fv", "glMultiTexCoord3sv", "glMultiTexCoord3iv",
            "glMultiTexCoord3dv", "glMultiTexCoord4f", "glMultiTexCoord4s", "glMultiTexCoord4i", "glMultiTexCoord4d", "glMultiTexCoord4fv",
            "glMultiTexCoord4sv", "glMultiTexCoord4iv", "glMultiTexCoord4dv", "glLoadTransposeMatrixf", "glLoadTransposeMatrixd", "glMultTransposeMatrixf",
            "glMultTransposeMatrixd"
        )) && checkFunctions(provider, caps, new int[] {
            340, 341, 342, 343, 344, 345, 346, 347, 348
        },
            "glCompressedTexImage3D", "glCompressedTexImage2D", "glCompressedTexImage1D", "glCompressedTexSubImage3D", "glCompressedTexSubImage2D",
            "glCompressedTexSubImage1D", "glGetCompressedTexImage", "glSampleCoverage", "glActiveTexture"
        )) || reportMissing("GL", "OpenGL13");
    }

    private static boolean check_GL14(FunctionProvider provider, PointerBuffer caps, Set<String> ext, boolean fc) {
        if (!ext.contains("OpenGL14")) {
            return false;
        }

        return ((fc || checkFunctions(provider, caps, new int[] {
            388, 389, 390, 391, 392, 399, 400, 401, 402, 403, 404, 405, 406, 407, 408, 409, 410, 411, 412, 413, 414, 415, 417, 418, 419, 420, 421, 422, 423,
            424, 425, 426, 427, 428, 429, 430, 431, 432
        },
            "glFogCoordf", "glFogCoordd", "glFogCoordfv", "glFogCoorddv", "glFogCoordPointer", "glSecondaryColor3b", "glSecondaryColor3s", "glSecondaryColor3i",
            "glSecondaryColor3f", "glSecondaryColor3d", "glSecondaryColor3ub", "glSecondaryColor3us", "glSecondaryColor3ui", "glSecondaryColor3bv",
            "glSecondaryColor3sv", "glSecondaryColor3iv", "glSecondaryColor3fv", "glSecondaryColor3dv", "glSecondaryColor3ubv", "glSecondaryColor3usv",
            "glSecondaryColor3uiv", "glSecondaryColorPointer", "glWindowPos2i", "glWindowPos2s", "glWindowPos2f", "glWindowPos2d", "glWindowPos2iv",
            "glWindowPos2sv", "glWindowPos2fv", "glWindowPos2dv", "glWindowPos3i", "glWindowPos3s", "glWindowPos3f", "glWindowPos3d", "glWindowPos3iv",
            "glWindowPos3sv", "glWindowPos3fv", "glWindowPos3dv"
        )) && checkFunctions(provider, caps, new int[] {
            386, 387, 393, 394, 395, 396, 397, 398, 416
        },
            "glBlendColor", "glBlendEquation", "glMultiDrawArrays", "glMultiDrawElements", "glPointParameterf", "glPointParameteri", "glPointParameterfv",
            "glPointParameteriv", "glBlendFuncSeparate"
        )) || reportMissing("GL", "OpenGL14");
    }

    private static boolean check_GL15(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL15")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            433, 434, 435, 436, 437, 438, 439, 440, 441, 442, 443, 444, 445, 446, 447, 448, 449, 450, 451
        },
            "glBindBuffer", "glDeleteBuffers", "glGenBuffers", "glIsBuffer", "glBufferData", "glBufferSubData", "glGetBufferSubData", "glMapBuffer",
            "glUnmapBuffer", "glGetBufferParameteriv", "glGetBufferPointerv", "glGenQueries", "glDeleteQueries", "glIsQuery", "glBeginQuery", "glEndQuery",
            "glGetQueryiv", "glGetQueryObjectiv", "glGetQueryObjectuiv"
        )) || reportMissing("GL", "OpenGL15");
    }

    private static boolean check_GL20(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL20")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            452, 453, 454, 455, 456, 457, 458, 459, 460, 461, 462, 463, 464, 465, 466, 467, 468, 469, 470, 471, 472, 473, 474, 475, 476, 477, 478, 479, 480,
            481, 482, 483, 484, 485, 486, 487, 488, 489, 490, 491, 492, 493, 494, 495, 496, 497, 498, 499, 500, 501, 502, 503, 504, 505, 506, 507, 508, 509,
            510, 511, 512, 513, 514, 515, 516, 517, 518, 519, 520, 521, 522, 523, 524, 525, 526, 527, 528, 529, 530, 531, 532, 533, 534, 535, 536, 537, 538,
            539, 540, 541, 542, 543, 544
        },
            "glCreateProgram", "glDeleteProgram", "glIsProgram", "glCreateShader", "glDeleteShader", "glIsShader", "glAttachShader", "glDetachShader",
            "glShaderSource", "glCompileShader", "glLinkProgram", "glUseProgram", "glValidateProgram", "glUniform1f", "glUniform2f", "glUniform3f",
            "glUniform4f", "glUniform1i", "glUniform2i", "glUniform3i", "glUniform4i", "glUniform1fv", "glUniform2fv", "glUniform3fv", "glUniform4fv",
            "glUniform1iv", "glUniform2iv", "glUniform3iv", "glUniform4iv", "glUniformMatrix2fv", "glUniformMatrix3fv", "glUniformMatrix4fv", "glGetShaderiv",
            "glGetProgramiv", "glGetShaderInfoLog", "glGetProgramInfoLog", "glGetAttachedShaders", "glGetUniformLocation", "glGetActiveUniform",
            "glGetUniformfv", "glGetUniformiv", "glGetShaderSource", "glVertexAttrib1f", "glVertexAttrib1s", "glVertexAttrib1d", "glVertexAttrib2f",
            "glVertexAttrib2s", "glVertexAttrib2d", "glVertexAttrib3f", "glVertexAttrib3s", "glVertexAttrib3d", "glVertexAttrib4f", "glVertexAttrib4s",
            "glVertexAttrib4d", "glVertexAttrib4Nub", "glVertexAttrib1fv", "glVertexAttrib1sv", "glVertexAttrib1dv", "glVertexAttrib2fv", "glVertexAttrib2sv",
            "glVertexAttrib2dv", "glVertexAttrib3fv", "glVertexAttrib3sv", "glVertexAttrib3dv", "glVertexAttrib4fv", "glVertexAttrib4sv", "glVertexAttrib4dv",
            "glVertexAttrib4iv", "glVertexAttrib4bv", "glVertexAttrib4ubv", "glVertexAttrib4usv", "glVertexAttrib4uiv", "glVertexAttrib4Nbv",
            "glVertexAttrib4Nsv", "glVertexAttrib4Niv", "glVertexAttrib4Nubv", "glVertexAttrib4Nusv", "glVertexAttrib4Nuiv", "glVertexAttribPointer",
            "glEnableVertexAttribArray", "glDisableVertexAttribArray", "glBindAttribLocation", "glGetActiveAttrib", "glGetAttribLocation",
            "glGetVertexAttribiv", "glGetVertexAttribfv", "glGetVertexAttribdv", "glGetVertexAttribPointerv", "glDrawBuffers", "glBlendEquationSeparate",
            "glStencilOpSeparate", "glStencilFuncSeparate", "glStencilMaskSeparate"
        )) || reportMissing("GL", "OpenGL20");
    }

    private static boolean check_GL21(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL21")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            545, 546, 547, 548, 549, 550
        },
            "glUniformMatrix2x3fv", "glUniformMatrix3x2fv", "glUniformMatrix2x4fv", "glUniformMatrix4x2fv", "glUniformMatrix3x4fv", "glUniformMatrix4x3fv"
        )) || reportMissing("GL", "OpenGL21");
    }

    private static boolean check_GL30(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL30")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            551, 552, 553, 554, 555, 556, 557, 558, 559, 560, 561, 562, 563, 564, 565, 566, 567, 568, 569, 570, 571, 572, 573, 574, 575, 576, 577, 578, 579,
            580, 581, 582, 583, 584, 585, 586, 587, 588, 589, 590, 591, 592, 593, 594, 595, 596, 597, 598, 599, 600, 601, 602, 603, 604, 605, 606, 607, 608,
            609, 610, 611, 612, 613, 614, 615, 616, 617, 618, 619, 620, 621, 622, 623, 624, 625, 626, 627, 628, 629, 630, 631, 632, 633, 634
        },
            "glGetStringi", "glClearBufferiv", "glClearBufferuiv", "glClearBufferfv", "glClearBufferfi", "glVertexAttribI1i", "glVertexAttribI2i",
            "glVertexAttribI3i", "glVertexAttribI4i", "glVertexAttribI1ui", "glVertexAttribI2ui", "glVertexAttribI3ui", "glVertexAttribI4ui",
            "glVertexAttribI1iv", "glVertexAttribI2iv", "glVertexAttribI3iv", "glVertexAttribI4iv", "glVertexAttribI1uiv", "glVertexAttribI2uiv",
            "glVertexAttribI3uiv", "glVertexAttribI4uiv", "glVertexAttribI4bv", "glVertexAttribI4sv", "glVertexAttribI4ubv", "glVertexAttribI4usv",
            "glVertexAttribIPointer", "glGetVertexAttribIiv", "glGetVertexAttribIuiv", "glUniform1ui", "glUniform2ui", "glUniform3ui", "glUniform4ui",
            "glUniform1uiv", "glUniform2uiv", "glUniform3uiv", "glUniform4uiv", "glGetUniformuiv", "glBindFragDataLocation", "glGetFragDataLocation",
            "glBeginConditionalRender", "glEndConditionalRender", "glMapBufferRange", "glFlushMappedBufferRange", "glClampColor", "glIsRenderbuffer",
            "glBindRenderbuffer", "glDeleteRenderbuffers", "glGenRenderbuffers", "glRenderbufferStorage", "glRenderbufferStorageMultisample",
            "glGetRenderbufferParameteriv", "glIsFramebuffer", "glBindFramebuffer", "glDeleteFramebuffers", "glGenFramebuffers", "glCheckFramebufferStatus",
            "glFramebufferTexture1D", "glFramebufferTexture2D", "glFramebufferTexture3D", "glFramebufferTextureLayer", "glFramebufferRenderbuffer",
            "glGetFramebufferAttachmentParameteriv", "glBlitFramebuffer", "glGenerateMipmap", "glTexParameterIiv", "glTexParameterIuiv", "glGetTexParameterIiv",
            "glGetTexParameterIuiv", "glColorMaski", "glGetBooleani_v", "glGetIntegeri_v", "glEnablei", "glDisablei", "glIsEnabledi", "glBindBufferRange",
            "glBindBufferBase", "glBeginTransformFeedback", "glEndTransformFeedback", "glTransformFeedbackVaryings", "glGetTransformFeedbackVarying",
            "glBindVertexArray", "glDeleteVertexArrays", "glGenVertexArrays", "glIsVertexArray"
        )) || reportMissing("GL", "OpenGL30");
    }

    private static boolean check_GL31(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL31")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            635, 636, 637, 638, 639, 640, 641, 642, 643, 644, 645, 646
        },
            "glDrawArraysInstanced", "glDrawElementsInstanced", "glCopyBufferSubData", "glPrimitiveRestartIndex", "glTexBuffer", "glGetUniformIndices",
            "glGetActiveUniformsiv", "glGetActiveUniformName", "glGetUniformBlockIndex", "glGetActiveUniformBlockiv", "glGetActiveUniformBlockName",
            "glUniformBlockBinding"
        )) || reportMissing("GL", "OpenGL31");
    }

    private static boolean check_GL32(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL32")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            647, 648, 649, 650, 651, 652, 653, 654, 655, 656, 657, 658, 659, 660, 661, 662, 663, 664, 665
        },
            "glGetBufferParameteri64v", "glDrawElementsBaseVertex", "glDrawRangeElementsBaseVertex", "glDrawElementsInstancedBaseVertex",
            "glMultiDrawElementsBaseVertex", "glProvokingVertex", "glTexImage2DMultisample", "glTexImage3DMultisample", "glGetMultisamplefv", "glSampleMaski",
            "glFramebufferTexture", "glFenceSync", "glIsSync", "glDeleteSync", "glClientWaitSync", "glWaitSync", "glGetInteger64v", "glGetInteger64i_v",
            "glGetSynciv"
        )) || reportMissing("GL", "OpenGL32");
    }

    private static boolean check_GL33(FunctionProvider provider, PointerBuffer caps, Set<String> ext, boolean fc) {
        if (!ext.contains("OpenGL33")) {
            return false;
        }

        return ((fc || checkFunctions(provider, caps, new int[] {
            686, 687, 688, 689, 690, 691, 692, 693, 694, 695, 696, 697, 698, 699, 700, 701, 702, 703, 704, 705, 706, 707, 708, 709, 710, 711, 712, 713, 714,
            715
        },
            "glVertexP2ui", "glVertexP3ui", "glVertexP4ui", "glVertexP2uiv", "glVertexP3uiv", "glVertexP4uiv", "glTexCoordP1ui", "glTexCoordP2ui",
            "glTexCoordP3ui", "glTexCoordP4ui", "glTexCoordP1uiv", "glTexCoordP2uiv", "glTexCoordP3uiv", "glTexCoordP4uiv", "glMultiTexCoordP1ui",
            "glMultiTexCoordP2ui", "glMultiTexCoordP3ui", "glMultiTexCoordP4ui", "glMultiTexCoordP1uiv", "glMultiTexCoordP2uiv", "glMultiTexCoordP3uiv",
            "glMultiTexCoordP4uiv", "glNormalP3ui", "glNormalP3uiv", "glColorP3ui", "glColorP4ui", "glColorP3uiv", "glColorP4uiv", "glSecondaryColorP3ui",
            "glSecondaryColorP3uiv"
        )) && checkFunctions(provider, caps, new int[] {
            666, 667, 668, 669, 670, 671, 672, 673, 674, 675, 676, 677, 678, 679, 680, 681, 682, 683, 684, 685, 716, 717, 718, 719, 720, 721, 722, 723
        },
            "glBindFragDataLocationIndexed", "glGetFragDataIndex", "glGenSamplers", "glDeleteSamplers", "glIsSampler", "glBindSampler", "glSamplerParameteri",
            "glSamplerParameterf", "glSamplerParameteriv", "glSamplerParameterfv", "glSamplerParameterIiv", "glSamplerParameterIuiv", "glGetSamplerParameteriv",
            "glGetSamplerParameterfv", "glGetSamplerParameterIiv", "glGetSamplerParameterIuiv", "glQueryCounter", "glGetQueryObjecti64v",
            "glGetQueryObjectui64v", "glVertexAttribDivisor", "glVertexAttribP1ui", "glVertexAttribP2ui", "glVertexAttribP3ui", "glVertexAttribP4ui",
            "glVertexAttribP1uiv", "glVertexAttribP2uiv", "glVertexAttribP3uiv", "glVertexAttribP4uiv"
        )) || reportMissing("GL", "OpenGL33");
    }

    private static boolean check_GL40(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL40")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            724, 725, 726, 727, 728, 729, 730, 731, 732, 733, 734, 735, 736, 737, 738, 739, 740, 741, 742, 743, 744, 745, 746, 747, 748, 749, 750, 751, 752,
            753, 754, 755, 756, 757, 758, 759, 760, 761, 762, 763, 764, 765, 766, 767, 768, 769
        },
            "glBlendEquationi", "glBlendEquationSeparatei", "glBlendFunci", "glBlendFuncSeparatei", "glDrawArraysIndirect", "glDrawElementsIndirect",
            "glUniform1d", "glUniform2d", "glUniform3d", "glUniform4d", "glUniform1dv", "glUniform2dv", "glUniform3dv", "glUniform4dv", "glUniformMatrix2dv",
            "glUniformMatrix3dv", "glUniformMatrix4dv", "glUniformMatrix2x3dv", "glUniformMatrix2x4dv", "glUniformMatrix3x2dv", "glUniformMatrix3x4dv",
            "glUniformMatrix4x2dv", "glUniformMatrix4x3dv", "glGetUniformdv", "glMinSampleShading", "glGetSubroutineUniformLocation", "glGetSubroutineIndex",
            "glGetActiveSubroutineUniformiv", "glGetActiveSubroutineUniformName", "glGetActiveSubroutineName", "glUniformSubroutinesuiv",
            "glGetUniformSubroutineuiv", "glGetProgramStageiv", "glPatchParameteri", "glPatchParameterfv", "glBindTransformFeedback",
            "glDeleteTransformFeedbacks", "glGenTransformFeedbacks", "glIsTransformFeedback", "glPauseTransformFeedback", "glResumeTransformFeedback",
            "glDrawTransformFeedback", "glDrawTransformFeedbackStream", "glBeginQueryIndexed", "glEndQueryIndexed", "glGetQueryIndexediv"
        )) || reportMissing("GL", "OpenGL40");
    }

    private static boolean check_GL41(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL41")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            770, 771, 772, 773, 774, 775, 776, 777, 778, 779, 780, 781, 782, 783, 784, 785, 786, 787, 788, 789, 790, 791, 792, 793, 794, 795, 796, 797, 798,
            799, 800, 801, 802, 803, 804, 805, 806, 807, 808, 809, 810, 811, 812, 813, 814, 815, 816, 817, 818, 819, 820, 821, 822, 823, 824, 825, 826, 827,
            828, 829, 830, 831, 832, 833, 834, 835, 836, 837, 838, 839, 840, 841, 842, 843, 844, 845, 846, 847, 848, 849, 850, 851, 852, 853, 854, 855, 856,
            857
        },
            "glReleaseShaderCompiler", "glShaderBinary", "glGetShaderPrecisionFormat", "glDepthRangef", "glClearDepthf", "glGetProgramBinary",
            "glProgramBinary", "glProgramParameteri", "glUseProgramStages", "glActiveShaderProgram", "glCreateShaderProgramv", "glBindProgramPipeline",
            "glDeleteProgramPipelines", "glGenProgramPipelines", "glIsProgramPipeline", "glGetProgramPipelineiv", "glProgramUniform1i", "glProgramUniform2i",
            "glProgramUniform3i", "glProgramUniform4i", "glProgramUniform1ui", "glProgramUniform2ui", "glProgramUniform3ui", "glProgramUniform4ui",
            "glProgramUniform1f", "glProgramUniform2f", "glProgramUniform3f", "glProgramUniform4f", "glProgramUniform1d", "glProgramUniform2d",
            "glProgramUniform3d", "glProgramUniform4d", "glProgramUniform1iv", "glProgramUniform2iv", "glProgramUniform3iv", "glProgramUniform4iv",
            "glProgramUniform1uiv", "glProgramUniform2uiv", "glProgramUniform3uiv", "glProgramUniform4uiv", "glProgramUniform1fv", "glProgramUniform2fv",
            "glProgramUniform3fv", "glProgramUniform4fv", "glProgramUniform1dv", "glProgramUniform2dv", "glProgramUniform3dv", "glProgramUniform4dv",
            "glProgramUniformMatrix2fv", "glProgramUniformMatrix3fv", "glProgramUniformMatrix4fv", "glProgramUniformMatrix2dv", "glProgramUniformMatrix3dv",
            "glProgramUniformMatrix4dv", "glProgramUniformMatrix2x3fv", "glProgramUniformMatrix3x2fv", "glProgramUniformMatrix2x4fv",
            "glProgramUniformMatrix4x2fv", "glProgramUniformMatrix3x4fv", "glProgramUniformMatrix4x3fv", "glProgramUniformMatrix2x3dv",
            "glProgramUniformMatrix3x2dv", "glProgramUniformMatrix2x4dv", "glProgramUniformMatrix4x2dv", "glProgramUniformMatrix3x4dv",
            "glProgramUniformMatrix4x3dv", "glValidateProgramPipeline", "glGetProgramPipelineInfoLog", "glVertexAttribL1d", "glVertexAttribL2d",
            "glVertexAttribL3d", "glVertexAttribL4d", "glVertexAttribL1dv", "glVertexAttribL2dv", "glVertexAttribL3dv", "glVertexAttribL4dv",
            "glVertexAttribLPointer", "glGetVertexAttribLdv", "glViewportArrayv", "glViewportIndexedf", "glViewportIndexedfv", "glScissorArrayv",
            "glScissorIndexed", "glScissorIndexedv", "glDepthRangeArrayv", "glDepthRangeIndexed", "glGetFloati_v", "glGetDoublei_v"
        )) || reportMissing("GL", "OpenGL41");
    }

    private static boolean check_GL42(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL42")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            858, 859, 860, 861, 862, 863, 864, 865, 866, 867, 868, 869
        },
            "glGetActiveAtomicCounterBufferiv", "glTexStorage1D", "glTexStorage2D", "glTexStorage3D", "glDrawTransformFeedbackInstanced",
            "glDrawTransformFeedbackStreamInstanced", "glDrawArraysInstancedBaseInstance", "glDrawElementsInstancedBaseInstance",
            "glDrawElementsInstancedBaseVertexBaseInstance", "glBindImageTexture", "glMemoryBarrier", "glGetInternalformativ"
        )) || reportMissing("GL", "OpenGL42");
    }

    private static boolean check_GL43(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL43")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            870, 871, 872, 873, 874, 875, 876, 877, 878, 879, 880, 881, 882, 883, 884, 885, 886, 887, 888, 889, 890, 891, 892, 893, 894, 895, 896, 897, 898,
            899, 900, 901, 902, 903, 904, 905, 906, 907, 908, 909, 910, 911, 912
        },
            "glClearBufferData", "glClearBufferSubData", "glDispatchCompute", "glDispatchComputeIndirect", "glCopyImageSubData", "glDebugMessageControl",
            "glDebugMessageInsert", "glDebugMessageCallback", "glGetDebugMessageLog", "glPushDebugGroup", "glPopDebugGroup", "glObjectLabel",
            "glGetObjectLabel", "glObjectPtrLabel", "glGetObjectPtrLabel", "glFramebufferParameteri", "glGetFramebufferParameteriv", "glGetInternalformati64v",
            "glInvalidateTexSubImage", "glInvalidateTexImage", "glInvalidateBufferSubData", "glInvalidateBufferData", "glInvalidateFramebuffer",
            "glInvalidateSubFramebuffer", "glMultiDrawArraysIndirect", "glMultiDrawElementsIndirect", "glGetProgramInterfaceiv", "glGetProgramResourceIndex",
            "glGetProgramResourceName", "glGetProgramResourceiv", "glGetProgramResourceLocation", "glGetProgramResourceLocationIndex",
            "glShaderStorageBlockBinding", "glTexBufferRange", "glTexStorage2DMultisample", "glTexStorage3DMultisample", "glTextureView", "glBindVertexBuffer",
            "glVertexAttribFormat", "glVertexAttribIFormat", "glVertexAttribLFormat", "glVertexAttribBinding", "glVertexBindingDivisor"
        )) || reportMissing("GL", "OpenGL43");
    }

    private static boolean check_GL44(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL44")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            913, 914, 915, 916, 917, 918, 919, 920, 921
        },
            "glBufferStorage", "glClearTexSubImage", "glClearTexImage", "glBindBuffersBase", "glBindBuffersRange", "glBindTextures", "glBindSamplers",
            "glBindImageTextures", "glBindVertexBuffers"
        )) || reportMissing("GL", "OpenGL44");
    }

    private static boolean check_GL45(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL45")) {
            return false;
        }

        int flag0 = provider.getFunctionAddress("glGetMapdv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag1 = provider.getFunctionAddress("glGetMapfv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag2 = provider.getFunctionAddress("glGetMapiv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag3 = provider.getFunctionAddress("glGetPixelMapfv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag4 = provider.getFunctionAddress("glGetPixelMapuiv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag5 = provider.getFunctionAddress("glGetPixelMapusv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag6 = provider.getFunctionAddress("glGetPolygonStipple") != NULL ? 0 : Integer.MIN_VALUE;
        int flag7 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetColorTable") != NULL ? 0 : Integer.MIN_VALUE;
        int flag8 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetConvolutionFilter") != NULL ? 0 : Integer.MIN_VALUE;
        int flag9 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetSeparableFilter") != NULL ? 0 : Integer.MIN_VALUE;
        int flag10 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetHistogram") != NULL ? 0 : Integer.MIN_VALUE;
        int flag11 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetMinmax") != NULL ? 0 : Integer.MIN_VALUE;

        checkFunctions(provider, caps, new int[] {
            flag0 + 1025, flag1 + 1026, flag2 + 1027, flag3 + 1028, flag4 + 1029, flag5 + 1030, flag6 + 1031, 1032, flag7 + 1034, flag8 + 1035, flag9 + 1036,
            flag10 + 1037, flag11 + 1038, 1039, 1041
        },
            "glGetnMapdv", "glGetnMapfv", "glGetnMapiv", "glGetnPixelMapfv", "glGetnPixelMapuiv", "glGetnPixelMapusv", "glGetnPolygonStipple", "glGetnTexImage",
            "glGetnColorTable", "glGetnConvolutionFilter", "glGetnSeparableFilter", "glGetnHistogram", "glGetnMinmax", "glGetnCompressedTexImage",
            "glGetnUniformdv"
        );

        return (checkFunctions(provider, caps, new int[] {
            922, 923, 924, 925, 926, 927, 928, 929, 930, 931, 932, 933, 934, 935, 936, 937, 938, 939, 940, 941, 942, 943, 944, 945, 946, 947, 948, 949, 950,
            951, 952, 953, 954, 955, 956, 957, 958, 959, 960, 961, 962, 963, 964, 965, 966, 967, 968, 969, 970, 971, 972, 973, 974, 975, 976, 977, 978, 979,
            980, 981, 982, 983, 984, 985, 986, 987, 988, 989, 990, 991, 992, 993, 994, 995, 996, 997, 998, 999, 1000, 1001, 1002, 1003, 1004, 1005, 1006, 1007,
            1008, 1009, 1010, 1011, 1012, 1013, 1014, 1015, 1016, 1017, 1018, 1019, 1020, 1021, 1022, 1023, 1024, 1033, 1040, 1042, 1043
        },
            "glClipControl", "glCreateTransformFeedbacks", "glTransformFeedbackBufferBase", "glTransformFeedbackBufferRange", "glGetTransformFeedbackiv",
            "glGetTransformFeedbacki_v", "glGetTransformFeedbacki64_v", "glCreateBuffers", "glNamedBufferStorage", "glNamedBufferData", "glNamedBufferSubData",
            "glCopyNamedBufferSubData", "glClearNamedBufferData", "glClearNamedBufferSubData", "glMapNamedBuffer", "glMapNamedBufferRange",
            "glUnmapNamedBuffer", "glFlushMappedNamedBufferRange", "glGetNamedBufferParameteriv", "glGetNamedBufferParameteri64v", "glGetNamedBufferPointerv",
            "glGetNamedBufferSubData", "glCreateFramebuffers", "glNamedFramebufferRenderbuffer", "glNamedFramebufferParameteri", "glNamedFramebufferTexture",
            "glNamedFramebufferTextureLayer", "glNamedFramebufferDrawBuffer", "glNamedFramebufferDrawBuffers", "glNamedFramebufferReadBuffer",
            "glInvalidateNamedFramebufferData", "glInvalidateNamedFramebufferSubData", "glClearNamedFramebufferiv", "glClearNamedFramebufferuiv",
            "glClearNamedFramebufferfv", "glClearNamedFramebufferfi", "glBlitNamedFramebuffer", "glCheckNamedFramebufferStatus",
            "glGetNamedFramebufferParameteriv", "glGetNamedFramebufferAttachmentParameteriv", "glCreateRenderbuffers", "glNamedRenderbufferStorage",
            "glNamedRenderbufferStorageMultisample", "glGetNamedRenderbufferParameteriv", "glCreateTextures", "glTextureBuffer", "glTextureBufferRange",
            "glTextureStorage1D", "glTextureStorage2D", "glTextureStorage3D", "glTextureStorage2DMultisample", "glTextureStorage3DMultisample",
            "glTextureSubImage1D", "glTextureSubImage2D", "glTextureSubImage3D", "glCompressedTextureSubImage1D", "glCompressedTextureSubImage2D",
            "glCompressedTextureSubImage3D", "glCopyTextureSubImage1D", "glCopyTextureSubImage2D", "glCopyTextureSubImage3D", "glTextureParameterf",
            "glTextureParameterfv", "glTextureParameteri", "glTextureParameterIiv", "glTextureParameterIuiv", "glTextureParameteriv", "glGenerateTextureMipmap",
            "glBindTextureUnit", "glGetTextureImage", "glGetCompressedTextureImage", "glGetTextureLevelParameterfv", "glGetTextureLevelParameteriv",
            "glGetTextureParameterfv", "glGetTextureParameterIiv", "glGetTextureParameterIuiv", "glGetTextureParameteriv", "glCreateVertexArrays",
            "glDisableVertexArrayAttrib", "glEnableVertexArrayAttrib", "glVertexArrayElementBuffer", "glVertexArrayVertexBuffer", "glVertexArrayVertexBuffers",
            "glVertexArrayAttribFormat", "glVertexArrayAttribIFormat", "glVertexArrayAttribLFormat", "glVertexArrayAttribBinding",
            "glVertexArrayBindingDivisor", "glGetVertexArrayiv", "glGetVertexArrayIndexediv", "glGetVertexArrayIndexed64iv", "glCreateSamplers",
            "glCreateProgramPipelines", "glCreateQueries", "glGetQueryBufferObjectiv", "glGetQueryBufferObjectuiv", "glGetQueryBufferObjecti64v",
            "glGetQueryBufferObjectui64v", "glMemoryBarrierByRegion", "glGetTextureSubImage", "glGetCompressedTextureSubImage", "glTextureBarrier",
            "glGetGraphicsResetStatus", "glReadnPixels", "glGetnUniformfv", "glGetnUniformiv", "glGetnUniformuiv"
        )) || reportMissing("GL", "OpenGL45");
    }

    private static boolean check_GL46(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenGL46")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1044, 1045, 1046, 1047
        },
            "glMultiDrawArraysIndirectCount", "glMultiDrawElementsIndirectCount", "glPolygonOffsetClamp", "glSpecializeShader"
        )) || reportMissing("GL", "OpenGL46");
    }

    private static boolean check_AMD_debug_output(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_debug_output")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1048, 1049, 1050, 1051
        },
            "glDebugMessageEnableAMD", "glDebugMessageInsertAMD", "glDebugMessageCallbackAMD", "glGetDebugMessageLogAMD"
        )) || reportMissing("GL", "GL_AMD_debug_output");
    }

    private static boolean check_AMD_draw_buffers_blend(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_draw_buffers_blend")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1052, 1053, 1054, 1055
        },
            "glBlendFuncIndexedAMD", "glBlendFuncSeparateIndexedAMD", "glBlendEquationIndexedAMD", "glBlendEquationSeparateIndexedAMD"
        )) || reportMissing("GL", "GL_AMD_draw_buffers_blend");
    }

    private static boolean check_AMD_framebuffer_multisample_advanced(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_framebuffer_multisample_advanced")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1056, 1057
        },
            "glRenderbufferStorageMultisampleAdvancedAMD", "glNamedRenderbufferStorageMultisampleAdvancedAMD"
        )) || reportMissing("GL", "GL_AMD_framebuffer_multisample_advanced");
    }

    private static boolean check_AMD_framebuffer_sample_positions(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_framebuffer_sample_positions")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1058, flag0 + 1059, 1060, flag0 + 1061
        },
            "glFramebufferSamplePositionsfvAMD", "glNamedFramebufferSamplePositionsfvAMD", "glGetFramebufferParameterfvAMD",
            "glGetNamedFramebufferParameterfvAMD"
        )) || reportMissing("GL", "GL_AMD_framebuffer_sample_positions");
    }

    private static boolean check_AMD_gpu_shader_int64(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_gpu_shader_int64")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1062, 1063, 1064, 1065, 1066, 1067, 1068, 1069, 1070, 1071, 1072, 1073, 1074, 1075, 1076, 1077, 1078, 1079, flag0 + 1080, flag0 + 1081,
            flag0 + 1082, flag0 + 1083, flag0 + 1084, flag0 + 1085, flag0 + 1086, flag0 + 1087, flag0 + 1088, flag0 + 1089, flag0 + 1090, flag0 + 1091,
            flag0 + 1092, flag0 + 1093, flag0 + 1094, flag0 + 1095
        },
            "glUniform1i64NV", "glUniform2i64NV", "glUniform3i64NV", "glUniform4i64NV", "glUniform1i64vNV", "glUniform2i64vNV", "glUniform3i64vNV",
            "glUniform4i64vNV", "glUniform1ui64NV", "glUniform2ui64NV", "glUniform3ui64NV", "glUniform4ui64NV", "glUniform1ui64vNV", "glUniform2ui64vNV",
            "glUniform3ui64vNV", "glUniform4ui64vNV", "glGetUniformi64vNV", "glGetUniformui64vNV", "glProgramUniform1i64NV", "glProgramUniform2i64NV",
            "glProgramUniform3i64NV", "glProgramUniform4i64NV", "glProgramUniform1i64vNV", "glProgramUniform2i64vNV", "glProgramUniform3i64vNV",
            "glProgramUniform4i64vNV", "glProgramUniform1ui64NV", "glProgramUniform2ui64NV", "glProgramUniform3ui64NV", "glProgramUniform4ui64NV",
            "glProgramUniform1ui64vNV", "glProgramUniform2ui64vNV", "glProgramUniform3ui64vNV", "glProgramUniform4ui64vNV"
        )) || reportMissing("GL", "GL_AMD_gpu_shader_int64");
    }

    private static boolean check_AMD_interleaved_elements(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_interleaved_elements")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1096
        },
            "glVertexAttribParameteriAMD"
        )) || reportMissing("GL", "GL_AMD_interleaved_elements");
    }

    private static boolean check_AMD_occlusion_query_event(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_occlusion_query_event")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1097
        },
            "glQueryObjectParameteruiAMD"
        )) || reportMissing("GL", "GL_AMD_occlusion_query_event");
    }

    private static boolean check_AMD_performance_monitor(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_performance_monitor")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1098, 1099, 1100, 1101, 1102, 1103, 1104, 1105, 1106, 1107, 1108
        },
            "glGetPerfMonitorGroupsAMD", "glGetPerfMonitorCountersAMD", "glGetPerfMonitorGroupStringAMD", "glGetPerfMonitorCounterStringAMD",
            "glGetPerfMonitorCounterInfoAMD", "glGenPerfMonitorsAMD", "glDeletePerfMonitorsAMD", "glSelectPerfMonitorCountersAMD", "glBeginPerfMonitorAMD",
            "glEndPerfMonitorAMD", "glGetPerfMonitorCounterDataAMD"
        )) || reportMissing("GL", "GL_AMD_performance_monitor");
    }

    private static boolean check_AMD_sample_positions(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_sample_positions")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1109
        },
            "glSetMultisamplefvAMD"
        )) || reportMissing("GL", "GL_AMD_sample_positions");
    }

    private static boolean check_AMD_sparse_texture(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_sparse_texture")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1110, 1111
        },
            "glTexStorageSparseAMD", "glTextureStorageSparseAMD"
        )) || reportMissing("GL", "GL_AMD_sparse_texture");
    }

    private static boolean check_AMD_stencil_operation_extended(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_stencil_operation_extended")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1112
        },
            "glStencilOpValueAMD"
        )) || reportMissing("GL", "GL_AMD_stencil_operation_extended");
    }

    private static boolean check_AMD_vertex_shader_tessellator(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_AMD_vertex_shader_tessellator")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1113, 1114
        },
            "glTessellationFactorAMD", "glTessellationModeAMD"
        )) || reportMissing("GL", "GL_AMD_vertex_shader_tessellator");
    }

    private static boolean check_APPLE_element_array(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_APPLE_element_array")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1115, 1116, 1117, 1118, 1119
        },
            "glElementPointerAPPLE", "glDrawElementArrayAPPLE", "glDrawRangeElementArrayAPPLE", "glMultiDrawElementArrayAPPLE",
            "glMultiDrawRangeElementArrayAPPLE"
        )) || reportMissing("GL", "GL_APPLE_element_array");
    }

    private static boolean check_APPLE_fence(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_APPLE_fence")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1120, 1121, 1122, 1123, 1124, 1125, 1126, 1127
        },
            "glGenFencesAPPLE", "glDeleteFencesAPPLE", "glSetFenceAPPLE", "glIsFenceAPPLE", "glTestFenceAPPLE", "glFinishFenceAPPLE", "glTestObjectAPPLE",
            "glFinishObjectAPPLE"
        )) || reportMissing("GL", "GL_APPLE_fence");
    }

    private static boolean check_APPLE_flush_buffer_range(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_APPLE_flush_buffer_range")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1128, 1129
        },
            "glBufferParameteriAPPLE", "glFlushMappedBufferRangeAPPLE"
        )) || reportMissing("GL", "GL_APPLE_flush_buffer_range");
    }

    private static boolean check_APPLE_object_purgeable(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_APPLE_object_purgeable")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1130, 1131, 1132
        },
            "glObjectPurgeableAPPLE", "glObjectUnpurgeableAPPLE", "glGetObjectParameterivAPPLE"
        )) || reportMissing("GL", "GL_APPLE_object_purgeable");
    }

    private static boolean check_APPLE_texture_range(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_APPLE_texture_range")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1133, 1134
        },
            "glTextureRangeAPPLE", "glGetTexParameterPointervAPPLE"
        )) || reportMissing("GL", "GL_APPLE_texture_range");
    }

    private static boolean check_APPLE_vertex_array_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_APPLE_vertex_array_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1135, 1136, 1137, 1138
        },
            "glBindVertexArrayAPPLE", "glDeleteVertexArraysAPPLE", "glGenVertexArraysAPPLE", "glIsVertexArrayAPPLE"
        )) || reportMissing("GL", "GL_APPLE_vertex_array_object");
    }

    private static boolean check_APPLE_vertex_array_range(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_APPLE_vertex_array_range")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1139, 1140, 1141
        },
            "glVertexArrayRangeAPPLE", "glFlushVertexArrayRangeAPPLE", "glVertexArrayParameteriAPPLE"
        )) || reportMissing("GL", "GL_APPLE_vertex_array_range");
    }

    private static boolean check_APPLE_vertex_program_evaluators(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_APPLE_vertex_program_evaluators")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1142, 1143, 1144, 1145, 1146, 1147, 1148
        },
            "glEnableVertexAttribAPPLE", "glDisableVertexAttribAPPLE", "glIsVertexAttribEnabledAPPLE", "glMapVertexAttrib1dAPPLE", "glMapVertexAttrib1fAPPLE",
            "glMapVertexAttrib2dAPPLE", "glMapVertexAttrib2fAPPLE"
        )) || reportMissing("GL", "GL_APPLE_vertex_program_evaluators");
    }

    private static boolean check_ARB_base_instance(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_base_instance")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            864, 865, 866
        },
            "glDrawArraysInstancedBaseInstance", "glDrawElementsInstancedBaseInstance", "glDrawElementsInstancedBaseVertexBaseInstance"
        )) || reportMissing("GL", "GL_ARB_base_instance");
    }

    private static boolean check_ARB_bindless_texture(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_bindless_texture")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1149, 1150, 1151, 1152, 1153, 1154, 1155, 1156, 1157, 1158, 1159, 1160, 1161, 1162, 1163, 1164
        },
            "glGetTextureHandleARB", "glGetTextureSamplerHandleARB", "glMakeTextureHandleResidentARB", "glMakeTextureHandleNonResidentARB",
            "glGetImageHandleARB", "glMakeImageHandleResidentARB", "glMakeImageHandleNonResidentARB", "glUniformHandleui64ARB", "glUniformHandleui64vARB",
            "glProgramUniformHandleui64ARB", "glProgramUniformHandleui64vARB", "glIsTextureHandleResidentARB", "glIsImageHandleResidentARB",
            "glVertexAttribL1ui64ARB", "glVertexAttribL1ui64vARB", "glGetVertexAttribLui64vARB"
        )) || reportMissing("GL", "GL_ARB_bindless_texture");
    }

    private static boolean check_ARB_blend_func_extended(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_blend_func_extended")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            666, 667
        },
            "glBindFragDataLocationIndexed", "glGetFragDataIndex"
        )) || reportMissing("GL", "GL_ARB_blend_func_extended");
    }

    private static boolean check_ARB_buffer_storage(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_buffer_storage")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            913, flag0 + 1165
        },
            "glBufferStorage", "glNamedBufferStorageEXT"
        )) || reportMissing("GL", "GL_ARB_buffer_storage");
    }

    private static boolean check_ARB_cl_event(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_cl_event")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1166
        },
            "glCreateSyncFromCLeventARB"
        )) || reportMissing("GL", "GL_ARB_cl_event");
    }

    private static boolean check_ARB_clear_buffer_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_clear_buffer_object")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            870, 871, flag0 + 1167, flag0 + 1168
        },
            "glClearBufferData", "glClearBufferSubData", "glClearNamedBufferDataEXT", "glClearNamedBufferSubDataEXT"
        )) || reportMissing("GL", "GL_ARB_clear_buffer_object");
    }

    private static boolean check_ARB_clear_texture(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_clear_texture")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            914, 915
        },
            "glClearTexSubImage", "glClearTexImage"
        )) || reportMissing("GL", "GL_ARB_clear_texture");
    }

    private static boolean check_ARB_clip_control(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_clip_control")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            922
        },
            "glClipControl"
        )) || reportMissing("GL", "GL_ARB_clip_control");
    }

    private static boolean check_ARB_color_buffer_float(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_color_buffer_float")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1169
        },
            "glClampColorARB"
        )) || reportMissing("GL", "GL_ARB_color_buffer_float");
    }

    private static boolean check_ARB_compute_shader(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_compute_shader")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            872, 873
        },
            "glDispatchCompute", "glDispatchComputeIndirect"
        )) || reportMissing("GL", "GL_ARB_compute_shader");
    }

    private static boolean check_ARB_compute_variable_group_size(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_compute_variable_group_size")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1170
        },
            "glDispatchComputeGroupSizeARB"
        )) || reportMissing("GL", "GL_ARB_compute_variable_group_size");
    }

    private static boolean check_ARB_copy_buffer(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_copy_buffer")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            637
        },
            "glCopyBufferSubData"
        )) || reportMissing("GL", "GL_ARB_copy_buffer");
    }

    private static boolean check_ARB_copy_image(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_copy_image")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            874
        },
            "glCopyImageSubData"
        )) || reportMissing("GL", "GL_ARB_copy_image");
    }

    private static boolean check_ARB_debug_output(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_debug_output")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1171, 1172, 1173, 1174
        },
            "glDebugMessageControlARB", "glDebugMessageInsertARB", "glDebugMessageCallbackARB", "glGetDebugMessageLogARB"
        )) || reportMissing("GL", "GL_ARB_debug_output");
    }

    private static boolean check_ARB_direct_state_access(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_direct_state_access")) {
            return false;
        }

        int flag0 = ARB_transform_feedback2(ext) ? 0 : Integer.MIN_VALUE;
        int flag1 = ARB_uniform_buffer_object(ext) ? 0 : Integer.MIN_VALUE;
        int flag6 = ARB_buffer_storage(ext) ? 0 : Integer.MIN_VALUE;
        int flag7 = ARB_copy_buffer(ext) ? 0 : Integer.MIN_VALUE;
        int flag8 = ARB_clear_texture(ext) ? 0 : Integer.MIN_VALUE;
        int flag10 = ARB_map_buffer_range(ext) ? 0 : Integer.MIN_VALUE;
        int flag12 = ARB_framebuffer_object(ext) ? 0 : Integer.MIN_VALUE;
        int flag14 = ARB_framebuffer_no_attachments(ext) ? 0 : Integer.MIN_VALUE;
        int flag20 = ARB_invalidate_subdata(ext) ? 0 : Integer.MIN_VALUE;
        int flag34 = ARB_texture_buffer_object(ext) ? 0 : Integer.MIN_VALUE;
        int flag35 = ARB_texture_buffer_range(ext) ? 0 : Integer.MIN_VALUE;
        int flag36 = ARB_texture_storage(ext) ? 0 : Integer.MIN_VALUE;
        int flag39 = ARB_texture_storage_multisample(ext) ? 0 : Integer.MIN_VALUE;
        int flag42 = ARB_vertex_array_object(ext) ? 0 : Integer.MIN_VALUE;
        int flag46 = ARB_vertex_attrib_binding(ext) ? 0 : Integer.MIN_VALUE;
        int flag47 = ARB_multi_bind(ext) ? 0 : Integer.MIN_VALUE;
        int flag56 = ARB_sampler_objects(ext) ? 0 : Integer.MIN_VALUE;
        int flag57 = ARB_separate_shader_objects(ext) ? 0 : Integer.MIN_VALUE;
        int flag58 = ARB_query_buffer_object(ext) ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            flag0 + 923, flag1 + 924, flag1 + 925, flag0 + 926, flag0 + 927, flag0 + 928, 929, flag6 + 930, 931, 932, flag7 + 933, flag8 + 934, flag8 + 935,
            936, flag10 + 937, 938, flag10 + 939, 940, 941, 942, 943, flag12 + 944, flag12 + 945, flag14 + 946, flag12 + 947, flag12 + 948, flag12 + 949,
            flag12 + 950, flag12 + 951, flag20 + 952, flag20 + 953, flag12 + 954, flag12 + 955, flag12 + 956, flag12 + 957, flag12 + 958, flag12 + 959,
            flag14 + 960, flag12 + 961, flag12 + 962, flag12 + 963, flag12 + 964, flag12 + 965, 966, flag34 + 967, flag35 + 968, flag36 + 969, flag36 + 970,
            flag36 + 971, flag39 + 972, flag39 + 973, 974, 975, 976, 977, 978, 979, 980, 981, 982, 983, 984, 985, 986, 987, 988, flag12 + 989, 990, 991, 992,
            993, 994, 995, 996, 997, 998, flag42 + 999, flag42 + 1000, flag42 + 1001, flag42 + 1002, flag46 + 1003, flag47 + 1004, flag46 + 1005, flag46 + 1006,
            flag46 + 1007, flag46 + 1008, flag46 + 1009, flag42 + 1010, flag42 + 1011, flag42 + 1012, flag56 + 1013, flag57 + 1014, 1015, flag58 + 1018,
            flag58 + 1016, flag58 + 1019, flag58 + 1017
        },
            "glCreateTransformFeedbacks", "glTransformFeedbackBufferBase", "glTransformFeedbackBufferRange", "glGetTransformFeedbackiv",
            "glGetTransformFeedbacki_v", "glGetTransformFeedbacki64_v", "glCreateBuffers", "glNamedBufferStorage", "glNamedBufferData", "glNamedBufferSubData",
            "glCopyNamedBufferSubData", "glClearNamedBufferData", "glClearNamedBufferSubData", "glMapNamedBuffer", "glMapNamedBufferRange",
            "glUnmapNamedBuffer", "glFlushMappedNamedBufferRange", "glGetNamedBufferParameteriv", "glGetNamedBufferParameteri64v", "glGetNamedBufferPointerv",
            "glGetNamedBufferSubData", "glCreateFramebuffers", "glNamedFramebufferRenderbuffer", "glNamedFramebufferParameteri", "glNamedFramebufferTexture",
            "glNamedFramebufferTextureLayer", "glNamedFramebufferDrawBuffer", "glNamedFramebufferDrawBuffers", "glNamedFramebufferReadBuffer",
            "glInvalidateNamedFramebufferData", "glInvalidateNamedFramebufferSubData", "glClearNamedFramebufferiv", "glClearNamedFramebufferuiv",
            "glClearNamedFramebufferfv", "glClearNamedFramebufferfi", "glBlitNamedFramebuffer", "glCheckNamedFramebufferStatus",
            "glGetNamedFramebufferParameteriv", "glGetNamedFramebufferAttachmentParameteriv", "glCreateRenderbuffers", "glNamedRenderbufferStorage",
            "glNamedRenderbufferStorageMultisample", "glGetNamedRenderbufferParameteriv", "glCreateTextures", "glTextureBuffer", "glTextureBufferRange",
            "glTextureStorage1D", "glTextureStorage2D", "glTextureStorage3D", "glTextureStorage2DMultisample", "glTextureStorage3DMultisample",
            "glTextureSubImage1D", "glTextureSubImage2D", "glTextureSubImage3D", "glCompressedTextureSubImage1D", "glCompressedTextureSubImage2D",
            "glCompressedTextureSubImage3D", "glCopyTextureSubImage1D", "glCopyTextureSubImage2D", "glCopyTextureSubImage3D", "glTextureParameterf",
            "glTextureParameterfv", "glTextureParameteri", "glTextureParameterIiv", "glTextureParameterIuiv", "glTextureParameteriv", "glGenerateTextureMipmap",
            "glBindTextureUnit", "glGetTextureImage", "glGetCompressedTextureImage", "glGetTextureLevelParameterfv", "glGetTextureLevelParameteriv",
            "glGetTextureParameterfv", "glGetTextureParameterIiv", "glGetTextureParameterIuiv", "glGetTextureParameteriv", "glCreateVertexArrays",
            "glDisableVertexArrayAttrib", "glEnableVertexArrayAttrib", "glVertexArrayElementBuffer", "glVertexArrayVertexBuffer", "glVertexArrayVertexBuffers",
            "glVertexArrayAttribFormat", "glVertexArrayAttribIFormat", "glVertexArrayAttribLFormat", "glVertexArrayAttribBinding",
            "glVertexArrayBindingDivisor", "glGetVertexArrayiv", "glGetVertexArrayIndexediv", "glGetVertexArrayIndexed64iv", "glCreateSamplers",
            "glCreateProgramPipelines", "glCreateQueries", "glGetQueryBufferObjecti64v", "glGetQueryBufferObjectiv", "glGetQueryBufferObjectui64v",
            "glGetQueryBufferObjectuiv"
        )) || reportMissing("GL", "GL_ARB_direct_state_access");
    }

    private static boolean check_ARB_draw_buffers(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_draw_buffers")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1175
        },
            "glDrawBuffersARB"
        )) || reportMissing("GL", "GL_ARB_draw_buffers");
    }

    private static boolean check_ARB_draw_buffers_blend(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_draw_buffers_blend")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1176, 1177, 1178, 1179
        },
            "glBlendEquationiARB", "glBlendEquationSeparateiARB", "glBlendFunciARB", "glBlendFuncSeparateiARB"
        )) || reportMissing("GL", "GL_ARB_draw_buffers_blend");
    }

    private static boolean check_ARB_draw_elements_base_vertex(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_draw_elements_base_vertex")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            648, 649, 650, 651
        },
            "glDrawElementsBaseVertex", "glDrawRangeElementsBaseVertex", "glDrawElementsInstancedBaseVertex", "glMultiDrawElementsBaseVertex"
        )) || reportMissing("GL", "GL_ARB_draw_elements_base_vertex");
    }

    private static boolean check_ARB_draw_indirect(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_draw_indirect")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            728, 729
        },
            "glDrawArraysIndirect", "glDrawElementsIndirect"
        )) || reportMissing("GL", "GL_ARB_draw_indirect");
    }

    private static boolean check_ARB_draw_instanced(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_draw_instanced")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1180, 1181
        },
            "glDrawArraysInstancedARB", "glDrawElementsInstancedARB"
        )) || reportMissing("GL", "GL_ARB_draw_instanced");
    }

    private static boolean check_ARB_ES2_compatibility(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_ES2_compatibility")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            770, 771, 772, 773, 774
        },
            "glReleaseShaderCompiler", "glShaderBinary", "glGetShaderPrecisionFormat", "glDepthRangef", "glClearDepthf"
        )) || reportMissing("GL", "GL_ARB_ES2_compatibility");
    }

    private static boolean check_ARB_ES3_1_compatibility(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_ES3_1_compatibility")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1020
        },
            "glMemoryBarrierByRegion"
        )) || reportMissing("GL", "GL_ARB_ES3_1_compatibility");
    }

    private static boolean check_ARB_ES3_2_compatibility(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_ES3_2_compatibility")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1182
        },
            "glPrimitiveBoundingBoxARB"
        )) || reportMissing("GL", "GL_ARB_ES3_2_compatibility");
    }

    private static boolean check_ARB_framebuffer_no_attachments(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_framebuffer_no_attachments")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            885, 886, flag0 + 1183, flag0 + 1184
        },
            "glFramebufferParameteri", "glGetFramebufferParameteriv", "glNamedFramebufferParameteriEXT", "glGetNamedFramebufferParameterivEXT"
        )) || reportMissing("GL", "GL_ARB_framebuffer_no_attachments");
    }

    private static boolean check_ARB_framebuffer_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_framebuffer_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            595, 596, 597, 598, 599, 600, 601, 602, 603, 604, 605, 606, 607, 608, 609, 610, 611, 612, 613, 614
        },
            "glIsRenderbuffer", "glBindRenderbuffer", "glDeleteRenderbuffers", "glGenRenderbuffers", "glRenderbufferStorage",
            "glRenderbufferStorageMultisample", "glGetRenderbufferParameteriv", "glIsFramebuffer", "glBindFramebuffer", "glDeleteFramebuffers",
            "glGenFramebuffers", "glCheckFramebufferStatus", "glFramebufferTexture1D", "glFramebufferTexture2D", "glFramebufferTexture3D",
            "glFramebufferTextureLayer", "glFramebufferRenderbuffer", "glGetFramebufferAttachmentParameteriv", "glBlitFramebuffer", "glGenerateMipmap"
        )) || reportMissing("GL", "GL_ARB_framebuffer_object");
    }

    private static boolean check_ARB_geometry_shader4(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_geometry_shader4")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1185, 1186, 1187, 1188
        },
            "glProgramParameteriARB", "glFramebufferTextureARB", "glFramebufferTextureLayerARB", "glFramebufferTextureFaceARB"
        )) || reportMissing("GL", "GL_ARB_geometry_shader4");
    }

    private static boolean check_ARB_get_program_binary(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_get_program_binary")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            775, 776, 777
        },
            "glGetProgramBinary", "glProgramBinary", "glProgramParameteri"
        )) || reportMissing("GL", "GL_ARB_get_program_binary");
    }

    private static boolean check_ARB_get_texture_sub_image(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_get_texture_sub_image")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1021, 1022
        },
            "glGetTextureSubImage", "glGetCompressedTextureSubImage"
        )) || reportMissing("GL", "GL_ARB_get_texture_sub_image");
    }

    private static boolean check_ARB_gl_spirv(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_gl_spirv")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1189
        },
            "glSpecializeShaderARB"
        )) || reportMissing("GL", "GL_ARB_gl_spirv");
    }

    private static boolean check_ARB_gpu_shader_fp64(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_gpu_shader_fp64")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        checkFunctions(provider, caps, new int[] {
            flag0 + 1190, flag0 + 1191, flag0 + 1192, flag0 + 1193, flag0 + 1194, flag0 + 1195, flag0 + 1196, flag0 + 1197, flag0 + 1198, flag0 + 1199,
            flag0 + 1200, flag0 + 1201, flag0 + 1202, flag0 + 1203, flag0 + 1204, flag0 + 1205, flag0 + 1206
        },
            "glProgramUniform1dEXT", "glProgramUniform2dEXT", "glProgramUniform3dEXT", "glProgramUniform4dEXT", "glProgramUniform1dvEXT",
            "glProgramUniform2dvEXT", "glProgramUniform3dvEXT", "glProgramUniform4dvEXT", "glProgramUniformMatrix2dvEXT", "glProgramUniformMatrix3dvEXT",
            "glProgramUniformMatrix4dvEXT", "glProgramUniformMatrix2x3dvEXT", "glProgramUniformMatrix2x4dvEXT", "glProgramUniformMatrix3x2dvEXT",
            "glProgramUniformMatrix3x4dvEXT", "glProgramUniformMatrix4x2dvEXT", "glProgramUniformMatrix4x3dvEXT"
        );

        return (checkFunctions(provider, caps, new int[] {
            730, 731, 732, 733, 734, 735, 736, 737, 738, 739, 740, 741, 742, 743, 744, 745, 746, 747
        },
            "glUniform1d", "glUniform2d", "glUniform3d", "glUniform4d", "glUniform1dv", "glUniform2dv", "glUniform3dv", "glUniform4dv", "glUniformMatrix2dv",
            "glUniformMatrix3dv", "glUniformMatrix4dv", "glUniformMatrix2x3dv", "glUniformMatrix2x4dv", "glUniformMatrix3x2dv", "glUniformMatrix3x4dv",
            "glUniformMatrix4x2dv", "glUniformMatrix4x3dv", "glGetUniformdv"
        )) || reportMissing("GL", "GL_ARB_gpu_shader_fp64");
    }

    private static boolean check_ARB_gpu_shader_int64(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_gpu_shader_int64")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1207, 1208, 1209, 1210, 1211, 1212, 1213, 1214, 1215, 1216, 1217, 1218, 1219, 1220, 1221, 1222, 1223, 1224, 1225, 1226, 1227, 1228, 1229, 1230,
            1231, 1232, 1233, 1234, 1235, 1236, 1237, 1238, 1239, 1240, 1241, 1242
        },
            "glUniform1i64ARB", "glUniform1i64vARB", "glProgramUniform1i64ARB", "glProgramUniform1i64vARB", "glUniform2i64ARB", "glUniform2i64vARB",
            "glProgramUniform2i64ARB", "glProgramUniform2i64vARB", "glUniform3i64ARB", "glUniform3i64vARB", "glProgramUniform3i64ARB",
            "glProgramUniform3i64vARB", "glUniform4i64ARB", "glUniform4i64vARB", "glProgramUniform4i64ARB", "glProgramUniform4i64vARB", "glUniform1ui64ARB",
            "glUniform1ui64vARB", "glProgramUniform1ui64ARB", "glProgramUniform1ui64vARB", "glUniform2ui64ARB", "glUniform2ui64vARB",
            "glProgramUniform2ui64ARB", "glProgramUniform2ui64vARB", "glUniform3ui64ARB", "glUniform3ui64vARB", "glProgramUniform3ui64ARB",
            "glProgramUniform3ui64vARB", "glUniform4ui64ARB", "glUniform4ui64vARB", "glProgramUniform4ui64ARB", "glProgramUniform4ui64vARB",
            "glGetUniformi64vARB", "glGetUniformui64vARB", "glGetnUniformi64vARB", "glGetnUniformui64vARB"
        )) || reportMissing("GL", "GL_ARB_gpu_shader_int64");
    }

    private static boolean check_ARB_imaging(FunctionProvider provider, PointerBuffer caps, Set<String> ext, boolean fc) {
        if (!ext.contains("GL_ARB_imaging")) {
            return false;
        }

        return ((fc || checkFunctions(provider, caps, new int[] {
            1243, 1244, 1245, 1246, 1247, 1248, 1249, 1250, 1251, 1252, 1253, 1254, 1255, 1256, 1257, 1258, 1259, 1260, 1261, 1262, 1263, 1264, 1265, 1266,
            1267, 1268, 1269, 1270, 1271, 1272, 1273, 1274
        },
            "glColorTable", "glCopyColorTable", "glColorTableParameteriv", "glColorTableParameterfv", "glGetColorTable", "glGetColorTableParameteriv",
            "glGetColorTableParameterfv", "glColorSubTable", "glCopyColorSubTable", "glConvolutionFilter1D", "glConvolutionFilter2D",
            "glCopyConvolutionFilter1D", "glCopyConvolutionFilter2D", "glGetConvolutionFilter", "glSeparableFilter2D", "glGetSeparableFilter",
            "glConvolutionParameteri", "glConvolutionParameteriv", "glConvolutionParameterf", "glConvolutionParameterfv", "glGetConvolutionParameteriv",
            "glGetConvolutionParameterfv", "glHistogram", "glResetHistogram", "glGetHistogram", "glGetHistogramParameteriv", "glGetHistogramParameterfv",
            "glMinmax", "glResetMinmax", "glGetMinmax", "glGetMinmaxParameteriv", "glGetMinmaxParameterfv"
        )) && checkFunctions(provider, caps, new int[] {
            386, 387
        },
            "glBlendColor", "glBlendEquation"
        )) || reportMissing("GL", "GL_ARB_imaging");
    }

    private static boolean check_ARB_indirect_parameters(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_indirect_parameters")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1275, 1276
        },
            "glMultiDrawArraysIndirectCountARB", "glMultiDrawElementsIndirectCountARB"
        )) || reportMissing("GL", "GL_ARB_indirect_parameters");
    }

    private static boolean check_ARB_instanced_arrays(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_instanced_arrays")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        checkFunctions(provider, caps, new int[] {
            flag0 + 1278
        },
            "glVertexArrayVertexAttribDivisorEXT"
        );

        return (checkFunctions(provider, caps, new int[] {
            1277
        },
            "glVertexAttribDivisorARB"
        )) || reportMissing("GL", "GL_ARB_instanced_arrays");
    }

    private static boolean check_ARB_internalformat_query(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_internalformat_query")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            869
        },
            "glGetInternalformativ"
        )) || reportMissing("GL", "GL_ARB_internalformat_query");
    }

    private static boolean check_ARB_internalformat_query2(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_internalformat_query2")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            887
        },
            "glGetInternalformati64v"
        )) || reportMissing("GL", "GL_ARB_internalformat_query2");
    }

    private static boolean check_ARB_invalidate_subdata(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_invalidate_subdata")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            888, 889, 890, 891, 892, 893
        },
            "glInvalidateTexSubImage", "glInvalidateTexImage", "glInvalidateBufferSubData", "glInvalidateBufferData", "glInvalidateFramebuffer",
            "glInvalidateSubFramebuffer"
        )) || reportMissing("GL", "GL_ARB_invalidate_subdata");
    }

    private static boolean check_ARB_map_buffer_range(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_map_buffer_range")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            592, 593
        },
            "glMapBufferRange", "glFlushMappedBufferRange"
        )) || reportMissing("GL", "GL_ARB_map_buffer_range");
    }

    private static boolean check_ARB_matrix_palette(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_matrix_palette")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1279, 1280, 1281, 1282, 1283
        },
            "glCurrentPaletteMatrixARB", "glMatrixIndexuivARB", "glMatrixIndexubvARB", "glMatrixIndexusvARB", "glMatrixIndexPointerARB"
        )) || reportMissing("GL", "GL_ARB_matrix_palette");
    }

    private static boolean check_ARB_multi_bind(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_multi_bind")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            916, 917, 918, 919, 920, 921
        },
            "glBindBuffersBase", "glBindBuffersRange", "glBindTextures", "glBindSamplers", "glBindImageTextures", "glBindVertexBuffers"
        )) || reportMissing("GL", "GL_ARB_multi_bind");
    }

    private static boolean check_ARB_multi_draw_indirect(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_multi_draw_indirect")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            894, 895
        },
            "glMultiDrawArraysIndirect", "glMultiDrawElementsIndirect"
        )) || reportMissing("GL", "GL_ARB_multi_draw_indirect");
    }

    private static boolean check_ARB_multisample(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_multisample")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1284
        },
            "glSampleCoverageARB"
        )) || reportMissing("GL", "GL_ARB_multisample");
    }

    private static boolean check_ARB_multitexture(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_multitexture")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1285, 1286, 1287, 1288, 1289, 1290, 1291, 1292, 1293, 1294, 1295, 1296, 1297, 1298, 1299, 1300, 1301, 1302, 1303, 1304, 1305, 1306, 1307, 1308,
            1309, 1310, 1311, 1312, 1313, 1314, 1315, 1316, 1317, 1318
        },
            "glActiveTextureARB", "glClientActiveTextureARB", "glMultiTexCoord1fARB", "glMultiTexCoord1sARB", "glMultiTexCoord1iARB", "glMultiTexCoord1dARB",
            "glMultiTexCoord1fvARB", "glMultiTexCoord1svARB", "glMultiTexCoord1ivARB", "glMultiTexCoord1dvARB", "glMultiTexCoord2fARB", "glMultiTexCoord2sARB",
            "glMultiTexCoord2iARB", "glMultiTexCoord2dARB", "glMultiTexCoord2fvARB", "glMultiTexCoord2svARB", "glMultiTexCoord2ivARB", "glMultiTexCoord2dvARB",
            "glMultiTexCoord3fARB", "glMultiTexCoord3sARB", "glMultiTexCoord3iARB", "glMultiTexCoord3dARB", "glMultiTexCoord3fvARB", "glMultiTexCoord3svARB",
            "glMultiTexCoord3ivARB", "glMultiTexCoord3dvARB", "glMultiTexCoord4fARB", "glMultiTexCoord4sARB", "glMultiTexCoord4iARB", "glMultiTexCoord4dARB",
            "glMultiTexCoord4fvARB", "glMultiTexCoord4svARB", "glMultiTexCoord4ivARB", "glMultiTexCoord4dvARB"
        )) || reportMissing("GL", "GL_ARB_multitexture");
    }

    private static boolean check_ARB_occlusion_query(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_occlusion_query")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1319, 1320, 1321, 1322, 1323, 1324, 1325, 1326
        },
            "glGenQueriesARB", "glDeleteQueriesARB", "glIsQueryARB", "glBeginQueryARB", "glEndQueryARB", "glGetQueryivARB", "glGetQueryObjectivARB",
            "glGetQueryObjectuivARB"
        )) || reportMissing("GL", "GL_ARB_occlusion_query");
    }

    private static boolean check_ARB_parallel_shader_compile(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_parallel_shader_compile")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1327
        },
            "glMaxShaderCompilerThreadsARB"
        )) || reportMissing("GL", "GL_ARB_parallel_shader_compile");
    }

    private static boolean check_ARB_point_parameters(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_point_parameters")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1328, 1329
        },
            "glPointParameterfARB", "glPointParameterfvARB"
        )) || reportMissing("GL", "GL_ARB_point_parameters");
    }

    private static boolean check_ARB_polygon_offset_clamp(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_polygon_offset_clamp")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1046
        },
            "glPolygonOffsetClamp"
        )) || reportMissing("GL", "GL_ARB_polygon_offset_clamp");
    }

    private static boolean check_ARB_program_interface_query(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_program_interface_query")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            896, 897, 898, 899, 900, 901
        },
            "glGetProgramInterfaceiv", "glGetProgramResourceIndex", "glGetProgramResourceName", "glGetProgramResourceiv", "glGetProgramResourceLocation",
            "glGetProgramResourceLocationIndex"
        )) || reportMissing("GL", "GL_ARB_program_interface_query");
    }

    private static boolean check_ARB_provoking_vertex(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_provoking_vertex")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            652
        },
            "glProvokingVertex"
        )) || reportMissing("GL", "GL_ARB_provoking_vertex");
    }

    private static boolean check_ARB_robustness(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_robustness")) {
            return false;
        }

        int flag0 = provider.getFunctionAddress("glGetMapdv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag1 = provider.getFunctionAddress("glGetMapfv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag2 = provider.getFunctionAddress("glGetMapiv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag3 = provider.getFunctionAddress("glGetPixelMapfv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag4 = provider.getFunctionAddress("glGetPixelMapuiv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag5 = provider.getFunctionAddress("glGetPixelMapusv") != NULL ? 0 : Integer.MIN_VALUE;
        int flag6 = provider.getFunctionAddress("glGetPolygonStipple") != NULL ? 0 : Integer.MIN_VALUE;
        int flag7 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetColorTable") != NULL ? 0 : Integer.MIN_VALUE;
        int flag8 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetConvolutionFilter") != NULL ? 0 : Integer.MIN_VALUE;
        int flag9 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetSeparableFilter") != NULL ? 0 : Integer.MIN_VALUE;
        int flag10 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetHistogram") != NULL ? 0 : Integer.MIN_VALUE;
        int flag11 = ext.contains("GL_ARB_imaging") && provider.getFunctionAddress("glGetMinmax") != NULL ? 0 : Integer.MIN_VALUE;
        int flag12 = ext.contains("OpenGL13") ? 0 : Integer.MIN_VALUE;
        int flag13 = ext.contains("OpenGL20") ? 0 : Integer.MIN_VALUE;
        int flag15 = ext.contains("OpenGL30") ? 0 : Integer.MIN_VALUE;
        int flag16 = ext.contains("OpenGL40") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1330, flag0 + 1331, flag1 + 1332, flag2 + 1333, flag3 + 1334, flag4 + 1335, flag5 + 1336, flag6 + 1337, 1338, 1339, flag7 + 1340, flag8 + 1341,
            flag9 + 1342, flag10 + 1343, flag11 + 1344, flag12 + 1345, flag13 + 1346, flag13 + 1347, flag15 + 1348, flag16 + 1349
        },
            "glGetGraphicsResetStatusARB", "glGetnMapdvARB", "glGetnMapfvARB", "glGetnMapivARB", "glGetnPixelMapfvARB", "glGetnPixelMapuivARB",
            "glGetnPixelMapusvARB", "glGetnPolygonStippleARB", "glGetnTexImageARB", "glReadnPixelsARB", "glGetnColorTableARB", "glGetnConvolutionFilterARB",
            "glGetnSeparableFilterARB", "glGetnHistogramARB", "glGetnMinmaxARB", "glGetnCompressedTexImageARB", "glGetnUniformfvARB", "glGetnUniformivARB",
            "glGetnUniformuivARB", "glGetnUniformdvARB"
        )) || reportMissing("GL", "GL_ARB_robustness");
    }

    private static boolean check_ARB_sample_locations(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_sample_locations")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1350, 1351, 1352
        },
            "glFramebufferSampleLocationsfvARB", "glNamedFramebufferSampleLocationsfvARB", "glEvaluateDepthValuesARB"
        )) || reportMissing("GL", "GL_ARB_sample_locations");
    }

    private static boolean check_ARB_sample_shading(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_sample_shading")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1353
        },
            "glMinSampleShadingARB"
        )) || reportMissing("GL", "GL_ARB_sample_shading");
    }

    private static boolean check_ARB_sampler_objects(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_sampler_objects")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            668, 669, 670, 671, 672, 673, 674, 675, 676, 677, 678, 679, 680, 681
        },
            "glGenSamplers", "glDeleteSamplers", "glIsSampler", "glBindSampler", "glSamplerParameteri", "glSamplerParameterf", "glSamplerParameteriv",
            "glSamplerParameterfv", "glSamplerParameterIiv", "glSamplerParameterIuiv", "glGetSamplerParameteriv", "glGetSamplerParameterfv",
            "glGetSamplerParameterIiv", "glGetSamplerParameterIuiv"
        )) || reportMissing("GL", "GL_ARB_sampler_objects");
    }

    private static boolean check_ARB_separate_shader_objects(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_separate_shader_objects")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            778, 779, 780, 781, 782, 783, 784, 777, 785, 786, 787, 788, 789, 790, 791, 792, 793, 794, 795, 796, 797, 798, 799, 800, 801, 802, 803, 804, 805,
            806, 807, 808, 809, 810, 811, 812, 813, 814, 815, 816, 817, 818, 819, 820, 821, 822, 823, 824, 825, 826, 827, 828, 829, 830, 831, 832, 833, 834,
            835, 836, 837
        },
            "glUseProgramStages", "glActiveShaderProgram", "glCreateShaderProgramv", "glBindProgramPipeline", "glDeleteProgramPipelines",
            "glGenProgramPipelines", "glIsProgramPipeline", "glProgramParameteri", "glGetProgramPipelineiv", "glProgramUniform1i", "glProgramUniform2i",
            "glProgramUniform3i", "glProgramUniform4i", "glProgramUniform1ui", "glProgramUniform2ui", "glProgramUniform3ui", "glProgramUniform4ui",
            "glProgramUniform1f", "glProgramUniform2f", "glProgramUniform3f", "glProgramUniform4f", "glProgramUniform1d", "glProgramUniform2d",
            "glProgramUniform3d", "glProgramUniform4d", "glProgramUniform1iv", "glProgramUniform2iv", "glProgramUniform3iv", "glProgramUniform4iv",
            "glProgramUniform1uiv", "glProgramUniform2uiv", "glProgramUniform3uiv", "glProgramUniform4uiv", "glProgramUniform1fv", "glProgramUniform2fv",
            "glProgramUniform3fv", "glProgramUniform4fv", "glProgramUniform1dv", "glProgramUniform2dv", "glProgramUniform3dv", "glProgramUniform4dv",
            "glProgramUniformMatrix2fv", "glProgramUniformMatrix3fv", "glProgramUniformMatrix4fv", "glProgramUniformMatrix2dv", "glProgramUniformMatrix3dv",
            "glProgramUniformMatrix4dv", "glProgramUniformMatrix2x3fv", "glProgramUniformMatrix3x2fv", "glProgramUniformMatrix2x4fv",
            "glProgramUniformMatrix4x2fv", "glProgramUniformMatrix3x4fv", "glProgramUniformMatrix4x3fv", "glProgramUniformMatrix2x3dv",
            "glProgramUniformMatrix3x2dv", "glProgramUniformMatrix2x4dv", "glProgramUniformMatrix4x2dv", "glProgramUniformMatrix3x4dv",
            "glProgramUniformMatrix4x3dv", "glValidateProgramPipeline", "glGetProgramPipelineInfoLog"
        )) || reportMissing("GL", "GL_ARB_separate_shader_objects");
    }

    private static boolean check_ARB_shader_atomic_counters(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_shader_atomic_counters")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            858
        },
            "glGetActiveAtomicCounterBufferiv"
        )) || reportMissing("GL", "GL_ARB_shader_atomic_counters");
    }

    private static boolean check_ARB_shader_image_load_store(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_shader_image_load_store")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            867, 868
        },
            "glBindImageTexture", "glMemoryBarrier"
        )) || reportMissing("GL", "GL_ARB_shader_image_load_store");
    }

    private static boolean check_ARB_shader_objects(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_shader_objects")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1354, 1355, 1356, 1357, 1358, 1359, 1360, 1361, 1362, 1363, 1364, 1365, 1366, 1367, 1368, 1369, 1370, 1371, 1372, 1373, 1374, 1375, 1376, 1377,
            1378, 1379, 1380, 1381, 1382, 1383, 1384, 1385, 1386, 1387, 1388, 1389, 1390, 1391, 1392
        },
            "glDeleteObjectARB", "glGetHandleARB", "glDetachObjectARB", "glCreateShaderObjectARB", "glShaderSourceARB", "glCompileShaderARB",
            "glCreateProgramObjectARB", "glAttachObjectARB", "glLinkProgramARB", "glUseProgramObjectARB", "glValidateProgramARB", "glUniform1fARB",
            "glUniform2fARB", "glUniform3fARB", "glUniform4fARB", "glUniform1iARB", "glUniform2iARB", "glUniform3iARB", "glUniform4iARB", "glUniform1fvARB",
            "glUniform2fvARB", "glUniform3fvARB", "glUniform4fvARB", "glUniform1ivARB", "glUniform2ivARB", "glUniform3ivARB", "glUniform4ivARB",
            "glUniformMatrix2fvARB", "glUniformMatrix3fvARB", "glUniformMatrix4fvARB", "glGetObjectParameterfvARB", "glGetObjectParameterivARB",
            "glGetInfoLogARB", "glGetAttachedObjectsARB", "glGetUniformLocationARB", "glGetActiveUniformARB", "glGetUniformfvARB", "glGetUniformivARB",
            "glGetShaderSourceARB"
        )) || reportMissing("GL", "GL_ARB_shader_objects");
    }

    private static boolean check_ARB_shader_storage_buffer_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_shader_storage_buffer_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            902
        },
            "glShaderStorageBlockBinding"
        )) || reportMissing("GL", "GL_ARB_shader_storage_buffer_object");
    }

    private static boolean check_ARB_shader_subroutine(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_shader_subroutine")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            749, 750, 751, 752, 753, 754, 755, 756
        },
            "glGetSubroutineUniformLocation", "glGetSubroutineIndex", "glGetActiveSubroutineUniformiv", "glGetActiveSubroutineUniformName",
            "glGetActiveSubroutineName", "glUniformSubroutinesuiv", "glGetUniformSubroutineuiv", "glGetProgramStageiv"
        )) || reportMissing("GL", "GL_ARB_shader_subroutine");
    }

    private static boolean check_ARB_shading_language_include(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_shading_language_include")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1393, 1394, 1395, 1396, 1397, 1398
        },
            "glNamedStringARB", "glDeleteNamedStringARB", "glCompileShaderIncludeARB", "glIsNamedStringARB", "glGetNamedStringARB", "glGetNamedStringivARB"
        )) || reportMissing("GL", "GL_ARB_shading_language_include");
    }

    private static boolean check_ARB_sparse_buffer(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_sparse_buffer")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;
        int flag1 = ext.contains("GL_ARB_direct_state_access") ? 0 : Integer.MIN_VALUE;

        checkFunctions(provider, caps, new int[] {
            flag0 + 1400, flag1 + 1401
        },
            "glNamedBufferPageCommitmentEXT", "glNamedBufferPageCommitmentARB"
        );

        return (checkFunctions(provider, caps, new int[] {
            1399
        },
            "glBufferPageCommitmentARB"
        )) || reportMissing("GL", "GL_ARB_sparse_buffer");
    }

    private static boolean check_ARB_sparse_texture(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_sparse_texture")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1402, flag0 + 1403
        },
            "glTexPageCommitmentARB", "glTexturePageCommitmentEXT"
        )) || reportMissing("GL", "GL_ARB_sparse_texture");
    }

    private static boolean check_ARB_sync(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_sync")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            658, 659, 660, 661, 662, 663, 665
        },
            "glFenceSync", "glIsSync", "glDeleteSync", "glClientWaitSync", "glWaitSync", "glGetInteger64v", "glGetSynciv"
        )) || reportMissing("GL", "GL_ARB_sync");
    }

    private static boolean check_ARB_tessellation_shader(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_tessellation_shader")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            757, 758
        },
            "glPatchParameteri", "glPatchParameterfv"
        )) || reportMissing("GL", "GL_ARB_tessellation_shader");
    }

    private static boolean check_ARB_texture_barrier(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_texture_barrier")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1023
        },
            "glTextureBarrier"
        )) || reportMissing("GL", "GL_ARB_texture_barrier");
    }

    private static boolean check_ARB_texture_buffer_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_texture_buffer_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1404
        },
            "glTexBufferARB"
        )) || reportMissing("GL", "GL_ARB_texture_buffer_object");
    }

    private static boolean check_ARB_texture_buffer_range(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_texture_buffer_range")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            903, flag0 + 1405
        },
            "glTexBufferRange", "glTextureBufferRangeEXT"
        )) || reportMissing("GL", "GL_ARB_texture_buffer_range");
    }

    private static boolean check_ARB_texture_compression(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_texture_compression")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1406, 1407, 1408, 1409, 1410, 1411, 1412
        },
            "glCompressedTexImage3DARB", "glCompressedTexImage2DARB", "glCompressedTexImage1DARB", "glCompressedTexSubImage3DARB",
            "glCompressedTexSubImage2DARB", "glCompressedTexSubImage1DARB", "glGetCompressedTexImageARB"
        )) || reportMissing("GL", "GL_ARB_texture_compression");
    }

    private static boolean check_ARB_texture_multisample(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_texture_multisample")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            653, 654, 655, 656
        },
            "glTexImage2DMultisample", "glTexImage3DMultisample", "glGetMultisamplefv", "glSampleMaski"
        )) || reportMissing("GL", "GL_ARB_texture_multisample");
    }

    private static boolean check_ARB_texture_storage(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_texture_storage")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            859, 860, 861, flag0 + 1413, flag0 + 1414, flag0 + 1415
        },
            "glTexStorage1D", "glTexStorage2D", "glTexStorage3D", "glTextureStorage1DEXT", "glTextureStorage2DEXT", "glTextureStorage3DEXT"
        )) || reportMissing("GL", "GL_ARB_texture_storage");
    }

    private static boolean check_ARB_texture_storage_multisample(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_texture_storage_multisample")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            904, 905, flag0 + 1416, flag0 + 1417
        },
            "glTexStorage2DMultisample", "glTexStorage3DMultisample", "glTextureStorage2DMultisampleEXT", "glTextureStorage3DMultisampleEXT"
        )) || reportMissing("GL", "GL_ARB_texture_storage_multisample");
    }

    private static boolean check_ARB_texture_view(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_texture_view")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            906
        },
            "glTextureView"
        )) || reportMissing("GL", "GL_ARB_texture_view");
    }

    private static boolean check_ARB_timer_query(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_timer_query")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            682, 683, 684
        },
            "glQueryCounter", "glGetQueryObjecti64v", "glGetQueryObjectui64v"
        )) || reportMissing("GL", "GL_ARB_timer_query");
    }

    private static boolean check_ARB_transform_feedback2(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_transform_feedback2")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            759, 760, 761, 762, 763, 764, 765
        },
            "glBindTransformFeedback", "glDeleteTransformFeedbacks", "glGenTransformFeedbacks", "glIsTransformFeedback", "glPauseTransformFeedback",
            "glResumeTransformFeedback", "glDrawTransformFeedback"
        )) || reportMissing("GL", "GL_ARB_transform_feedback2");
    }

    private static boolean check_ARB_transform_feedback3(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_transform_feedback3")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            766, 767, 768, 769
        },
            "glDrawTransformFeedbackStream", "glBeginQueryIndexed", "glEndQueryIndexed", "glGetQueryIndexediv"
        )) || reportMissing("GL", "GL_ARB_transform_feedback3");
    }

    private static boolean check_ARB_transform_feedback_instanced(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_transform_feedback_instanced")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            862, 863
        },
            "glDrawTransformFeedbackInstanced", "glDrawTransformFeedbackStreamInstanced"
        )) || reportMissing("GL", "GL_ARB_transform_feedback_instanced");
    }

    private static boolean check_ARB_transpose_matrix(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_transpose_matrix")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1418, 1419, 1420, 1421
        },
            "glLoadTransposeMatrixfARB", "glLoadTransposeMatrixdARB", "glMultTransposeMatrixfARB", "glMultTransposeMatrixdARB"
        )) || reportMissing("GL", "GL_ARB_transpose_matrix");
    }

    private static boolean check_ARB_uniform_buffer_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_uniform_buffer_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            640, 641, 642, 643, 644, 645, 625, 626, 621, 646
        },
            "glGetUniformIndices", "glGetActiveUniformsiv", "glGetActiveUniformName", "glGetUniformBlockIndex", "glGetActiveUniformBlockiv",
            "glGetActiveUniformBlockName", "glBindBufferRange", "glBindBufferBase", "glGetIntegeri_v", "glUniformBlockBinding"
        )) || reportMissing("GL", "GL_ARB_uniform_buffer_object");
    }

    private static boolean check_ARB_vertex_array_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_vertex_array_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            631, 632, 633, 634
        },
            "glBindVertexArray", "glDeleteVertexArrays", "glGenVertexArrays", "glIsVertexArray"
        )) || reportMissing("GL", "GL_ARB_vertex_array_object");
    }

    private static boolean check_ARB_vertex_attrib_64bit(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_vertex_attrib_64bit")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            838, 839, 840, 841, 842, 843, 844, 845, 846, 847, flag0 + 1422
        },
            "glVertexAttribL1d", "glVertexAttribL2d", "glVertexAttribL3d", "glVertexAttribL4d", "glVertexAttribL1dv", "glVertexAttribL2dv",
            "glVertexAttribL3dv", "glVertexAttribL4dv", "glVertexAttribLPointer", "glGetVertexAttribLdv", "glVertexArrayVertexAttribLOffsetEXT"
        )) || reportMissing("GL", "GL_ARB_vertex_attrib_64bit");
    }

    private static boolean check_ARB_vertex_attrib_binding(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_vertex_attrib_binding")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            907, 908, 909, 910, 911, 912, flag0 + 1423, flag0 + 1424, flag0 + 1425, flag0 + 1426, flag0 + 1427, flag0 + 1428
        },
            "glBindVertexBuffer", "glVertexAttribFormat", "glVertexAttribIFormat", "glVertexAttribLFormat", "glVertexAttribBinding", "glVertexBindingDivisor",
            "glVertexArrayBindVertexBufferEXT", "glVertexArrayVertexAttribFormatEXT", "glVertexArrayVertexAttribIFormatEXT",
            "glVertexArrayVertexAttribLFormatEXT", "glVertexArrayVertexAttribBindingEXT", "glVertexArrayVertexBindingDivisorEXT"
        )) || reportMissing("GL", "GL_ARB_vertex_attrib_binding");
    }

    private static boolean check_ARB_vertex_blend(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_vertex_blend")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1429, 1430, 1431, 1432, 1433, 1434, 1435, 1436, 1437, 1438
        },
            "glWeightfvARB", "glWeightbvARB", "glWeightubvARB", "glWeightsvARB", "glWeightusvARB", "glWeightivARB", "glWeightuivARB", "glWeightdvARB",
            "glWeightPointerARB", "glVertexBlendARB"
        )) || reportMissing("GL", "GL_ARB_vertex_blend");
    }

    private static boolean check_ARB_vertex_buffer_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_vertex_buffer_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1439, 1440, 1441, 1442, 1443, 1444, 1445, 1446, 1447, 1448, 1449
        },
            "glBindBufferARB", "glDeleteBuffersARB", "glGenBuffersARB", "glIsBufferARB", "glBufferDataARB", "glBufferSubDataARB", "glGetBufferSubDataARB",
            "glMapBufferARB", "glUnmapBufferARB", "glGetBufferParameterivARB", "glGetBufferPointervARB"
        )) || reportMissing("GL", "GL_ARB_vertex_buffer_object");
    }

    private static boolean check_ARB_vertex_program(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_vertex_program")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1450, 1451, 1452, 1453, 1454, 1455, 1456, 1457, 1458, 1459, 1460, 1461, 1462, 1463, 1464, 1465, 1466, 1467, 1468, 1469, 1470, 1471, 1472, 1473,
            1474, 1475, 1476, 1477, 1478, 1479, 1480, 1481, 1482, 1483, 1484, 1485, 1486, 1487, 1488, 1489, 1490, 1491, 1492, 1493, 1494, 1495, 1496, 1497,
            1498, 1499, 1500, 1501, 1502, 1503, 1504, 1505, 1506, 1507, 1508, 1509, 1510, 1511
        },
            "glVertexAttrib1sARB", "glVertexAttrib1fARB", "glVertexAttrib1dARB", "glVertexAttrib2sARB", "glVertexAttrib2fARB", "glVertexAttrib2dARB",
            "glVertexAttrib3sARB", "glVertexAttrib3fARB", "glVertexAttrib3dARB", "glVertexAttrib4sARB", "glVertexAttrib4fARB", "glVertexAttrib4dARB",
            "glVertexAttrib4NubARB", "glVertexAttrib1svARB", "glVertexAttrib1fvARB", "glVertexAttrib1dvARB", "glVertexAttrib2svARB", "glVertexAttrib2fvARB",
            "glVertexAttrib2dvARB", "glVertexAttrib3svARB", "glVertexAttrib3fvARB", "glVertexAttrib3dvARB", "glVertexAttrib4fvARB", "glVertexAttrib4bvARB",
            "glVertexAttrib4svARB", "glVertexAttrib4ivARB", "glVertexAttrib4ubvARB", "glVertexAttrib4usvARB", "glVertexAttrib4uivARB", "glVertexAttrib4dvARB",
            "glVertexAttrib4NbvARB", "glVertexAttrib4NsvARB", "glVertexAttrib4NivARB", "glVertexAttrib4NubvARB", "glVertexAttrib4NusvARB",
            "glVertexAttrib4NuivARB", "glVertexAttribPointerARB", "glEnableVertexAttribArrayARB", "glDisableVertexAttribArrayARB", "glProgramStringARB",
            "glBindProgramARB", "glDeleteProgramsARB", "glGenProgramsARB", "glProgramEnvParameter4dARB", "glProgramEnvParameter4dvARB",
            "glProgramEnvParameter4fARB", "glProgramEnvParameter4fvARB", "glProgramLocalParameter4dARB", "glProgramLocalParameter4dvARB",
            "glProgramLocalParameter4fARB", "glProgramLocalParameter4fvARB", "glGetProgramEnvParameterfvARB", "glGetProgramEnvParameterdvARB",
            "glGetProgramLocalParameterfvARB", "glGetProgramLocalParameterdvARB", "glGetProgramivARB", "glGetProgramStringARB", "glGetVertexAttribfvARB",
            "glGetVertexAttribdvARB", "glGetVertexAttribivARB", "glGetVertexAttribPointervARB", "glIsProgramARB"
        )) || reportMissing("GL", "GL_ARB_vertex_program");
    }

    private static boolean check_ARB_vertex_shader(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_vertex_shader")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1451, 1450, 1452, 1454, 1453, 1455, 1457, 1456, 1458, 1460, 1459, 1461, 1462, 1464, 1463, 1465, 1467, 1466, 1468, 1470, 1469, 1471, 1472, 1474,
            1479, 1475, 1473, 1476, 1477, 1478, 1480, 1481, 1482, 1483, 1484, 1485, 1486, 1487, 1488, 1512, 1513, 1514, 1509, 1507, 1508, 1510
        },
            "glVertexAttrib1fARB", "glVertexAttrib1sARB", "glVertexAttrib1dARB", "glVertexAttrib2fARB", "glVertexAttrib2sARB", "glVertexAttrib2dARB",
            "glVertexAttrib3fARB", "glVertexAttrib3sARB", "glVertexAttrib3dARB", "glVertexAttrib4fARB", "glVertexAttrib4sARB", "glVertexAttrib4dARB",
            "glVertexAttrib4NubARB", "glVertexAttrib1fvARB", "glVertexAttrib1svARB", "glVertexAttrib1dvARB", "glVertexAttrib2fvARB", "glVertexAttrib2svARB",
            "glVertexAttrib2dvARB", "glVertexAttrib3fvARB", "glVertexAttrib3svARB", "glVertexAttrib3dvARB", "glVertexAttrib4fvARB", "glVertexAttrib4svARB",
            "glVertexAttrib4dvARB", "glVertexAttrib4ivARB", "glVertexAttrib4bvARB", "glVertexAttrib4ubvARB", "glVertexAttrib4usvARB", "glVertexAttrib4uivARB",
            "glVertexAttrib4NbvARB", "glVertexAttrib4NsvARB", "glVertexAttrib4NivARB", "glVertexAttrib4NubvARB", "glVertexAttrib4NusvARB",
            "glVertexAttrib4NuivARB", "glVertexAttribPointerARB", "glEnableVertexAttribArrayARB", "glDisableVertexAttribArrayARB", "glBindAttribLocationARB",
            "glGetActiveAttribARB", "glGetAttribLocationARB", "glGetVertexAttribivARB", "glGetVertexAttribfvARB", "glGetVertexAttribdvARB",
            "glGetVertexAttribPointervARB"
        )) || reportMissing("GL", "GL_ARB_vertex_shader");
    }

    private static boolean check_ARB_vertex_type_2_10_10_10_rev(FunctionProvider provider, PointerBuffer caps, Set<String> ext, boolean fc) {
        if (!ext.contains("GL_ARB_vertex_type_2_10_10_10_rev")) {
            return false;
        }

        return ((fc || checkFunctions(provider, caps, new int[] {
            686, 687, 688, 689, 690, 691, 692, 693, 694, 695, 696, 697, 698, 699, 700, 701, 702, 703, 704, 705, 706, 707, 708, 709, 710, 711, 712, 713, 714,
            715
        },
            "glVertexP2ui", "glVertexP3ui", "glVertexP4ui", "glVertexP2uiv", "glVertexP3uiv", "glVertexP4uiv", "glTexCoordP1ui", "glTexCoordP2ui",
            "glTexCoordP3ui", "glTexCoordP4ui", "glTexCoordP1uiv", "glTexCoordP2uiv", "glTexCoordP3uiv", "glTexCoordP4uiv", "glMultiTexCoordP1ui",
            "glMultiTexCoordP2ui", "glMultiTexCoordP3ui", "glMultiTexCoordP4ui", "glMultiTexCoordP1uiv", "glMultiTexCoordP2uiv", "glMultiTexCoordP3uiv",
            "glMultiTexCoordP4uiv", "glNormalP3ui", "glNormalP3uiv", "glColorP3ui", "glColorP4ui", "glColorP3uiv", "glColorP4uiv", "glSecondaryColorP3ui",
            "glSecondaryColorP3uiv"
        )) && checkFunctions(provider, caps, new int[] {
            716, 717, 718, 719, 720, 721, 722, 723
        },
            "glVertexAttribP1ui", "glVertexAttribP2ui", "glVertexAttribP3ui", "glVertexAttribP4ui", "glVertexAttribP1uiv", "glVertexAttribP2uiv",
            "glVertexAttribP3uiv", "glVertexAttribP4uiv"
        )) || reportMissing("GL", "GL_ARB_vertex_type_2_10_10_10_rev");
    }

    private static boolean check_ARB_viewport_array(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_viewport_array")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            848, 849, 850, 851, 852, 853, 854, 855, 856, 857
        },
            "glViewportArrayv", "glViewportIndexedf", "glViewportIndexedfv", "glScissorArrayv", "glScissorIndexed", "glScissorIndexedv", "glDepthRangeArrayv",
            "glDepthRangeIndexed", "glGetFloati_v", "glGetDoublei_v"
        )) || reportMissing("GL", "GL_ARB_viewport_array");
    }

    private static boolean check_ARB_window_pos(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_ARB_window_pos")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1515, 1516, 1517, 1518, 1519, 1520, 1521, 1522, 1523, 1524, 1525, 1526, 1527, 1528, 1529, 1530
        },
            "glWindowPos2iARB", "glWindowPos2sARB", "glWindowPos2fARB", "glWindowPos2dARB", "glWindowPos2ivARB", "glWindowPos2svARB", "glWindowPos2fvARB",
            "glWindowPos2dvARB", "glWindowPos3iARB", "glWindowPos3sARB", "glWindowPos3fARB", "glWindowPos3dARB", "glWindowPos3ivARB", "glWindowPos3svARB",
            "glWindowPos3fvARB", "glWindowPos3dvARB"
        )) || reportMissing("GL", "GL_ARB_window_pos");
    }

    private static boolean check_EXT_bindable_uniform(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_bindable_uniform")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1531, 1532, 1533
        },
            "glUniformBufferEXT", "glGetUniformBufferSizeEXT", "glGetUniformOffsetEXT"
        )) || reportMissing("GL", "GL_EXT_bindable_uniform");
    }

    private static boolean check_EXT_blend_color(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_blend_color")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1534
        },
            "glBlendColorEXT"
        )) || reportMissing("GL", "GL_EXT_blend_color");
    }

    private static boolean check_EXT_blend_equation_separate(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_blend_equation_separate")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1535
        },
            "glBlendEquationSeparateEXT"
        )) || reportMissing("GL", "GL_EXT_blend_equation_separate");
    }

    private static boolean check_EXT_blend_func_separate(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_blend_func_separate")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1536
        },
            "glBlendFuncSeparateEXT"
        )) || reportMissing("GL", "GL_EXT_blend_func_separate");
    }

    private static boolean check_EXT_blend_minmax(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_blend_minmax")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1537
        },
            "glBlendEquationEXT"
        )) || reportMissing("GL", "GL_EXT_blend_minmax");
    }

    private static boolean check_EXT_compiled_vertex_array(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_compiled_vertex_array")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1538, 1539
        },
            "glLockArraysEXT", "glUnlockArraysEXT"
        )) || reportMissing("GL", "GL_EXT_compiled_vertex_array");
    }

    private static boolean check_EXT_debug_label(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_debug_label")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1540, 1541
        },
            "glLabelObjectEXT", "glGetObjectLabelEXT"
        )) || reportMissing("GL", "GL_EXT_debug_label");
    }

    private static boolean check_EXT_debug_marker(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_debug_marker")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1542, 1543, 1544
        },
            "glInsertEventMarkerEXT", "glPushGroupMarkerEXT", "glPopGroupMarkerEXT"
        )) || reportMissing("GL", "GL_EXT_debug_marker");
    }

    private static boolean check_EXT_depth_bounds_test(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_depth_bounds_test")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1545
        },
            "glDepthBoundsEXT"
        )) || reportMissing("GL", "GL_EXT_depth_bounds_test");
    }

    private static boolean check_EXT_direct_state_access(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_direct_state_access")) {
            return false;
        }

        int flag0 = ext.contains("OpenGL12") ? 0 : Integer.MIN_VALUE;
        int flag3 = ext.contains("OpenGL13") ? 0 : Integer.MIN_VALUE;
        int flag42 = ext.contains("OpenGL30") ? 0 : Integer.MIN_VALUE;
        int flag55 = ext.contains("GL_ARB_vertex_program") ? 0 : Integer.MIN_VALUE;
        int flag82 = ext.contains("OpenGL15") ? 0 : Integer.MIN_VALUE;
        int flag88 = ext.contains("OpenGL20") ? 0 : Integer.MIN_VALUE;
        int flag107 = ext.contains("OpenGL21") ? 0 : Integer.MIN_VALUE;
        int flag113 = ext.contains("GL_EXT_texture_buffer_object") ? 0 : Integer.MIN_VALUE;
        int flag115 = ext.contains("GL_EXT_texture_integer") ? 0 : Integer.MIN_VALUE;
        int flag123 = ext.contains("GL_EXT_gpu_shader4") ? 0 : Integer.MIN_VALUE;
        int flag131 = ext.contains("GL_EXT_gpu_program_parameters") ? 0 : Integer.MIN_VALUE;
        int flag132 = ext.contains("GL_NV_gpu_program4") ? 0 : Integer.MIN_VALUE;
        int flag143 = ext.contains("GL_NV_framebuffer_multisample_coverage") ? 0 : Integer.MIN_VALUE;
        int flag157 = ext.contains("GL_EXT_geometry_shader4") || ext.contains("GL_NV_gpu_program4") ? 0 : Integer.MIN_VALUE;
        int flag160 = ext.contains("GL_NV_explicit_multisample") ? 0 : Integer.MIN_VALUE;

        checkFunctions(provider, caps, new int[] {
            flag42 + 1622, flag42 + 1623, flag42 + 1627, flag42 + 1628, flag42 + 1629
        },
            "glEnableClientStateiEXT", "glDisableClientStateiEXT", "glGetFloati_vEXT", "glGetDoublei_vEXT", "glGetPointeri_vEXT"
        );

        return (checkFunctions(provider, caps, new int[] {
            1546, 1547, 1548, 1549, 1550, 1551, 1552, 1553, 1554, 1555, 1556, 1557, 1558, 1559, 1560, 1561, 1562, 1563, 1564, 1565, 1566, 1567, 1568, 1569,
            1570, 1571, 1572, 1573, 1574, 1575, 1576, 1577, 1578, 1579, flag0 + 1580, flag0 + 1581, flag0 + 1582, flag3 + 1583, flag3 + 1584, flag3 + 1585,
            flag3 + 1586, flag3 + 1587, flag3 + 1588, flag3 + 1589, flag3 + 1590, flag3 + 1591, flag3 + 1592, flag3 + 1593, flag3 + 1594, flag3 + 1595,
            flag3 + 1596, flag3 + 1597, flag3 + 1598, flag3 + 1599, flag3 + 1600, flag3 + 1601, flag3 + 1602, flag3 + 1603, flag3 + 1604, flag3 + 1605,
            flag3 + 1606, flag3 + 1607, flag3 + 1608, flag3 + 1609, flag3 + 1610, flag3 + 1611, flag3 + 1612, flag3 + 1613, flag3 + 1614, flag3 + 1615,
            flag3 + 1616, flag3 + 1617, flag3 + 1618, flag3 + 1619, flag3 + 1620, flag3 + 1621, flag3 + 1624, flag3 + 1625, flag3 + 1626, flag3 + 1630,
            flag3 + 1631, flag3 + 1632, flag3 + 1633, flag3 + 1634, flag55 + 1635, flag55 + 1636, flag55 + 1637, flag55 + 1638, flag55 + 1639, flag55 + 1640,
            flag55 + 1641, flag55 + 1642, flag55 + 1643, flag3 + 1644, flag3 + 1645, flag3 + 1646, flag3 + 1647, flag3 + 1648, flag3 + 1649, flag3 + 1650,
            flag3 + 1651, flag3 + 1652, flag3 + 1653, flag3 + 1654, flag3 + 1655, flag3 + 1656, flag3 + 1657, flag3 + 1658, flag3 + 1659, flag3 + 1660,
            flag3 + 1661, flag82 + 1662, flag82 + 1663, flag82 + 1664, flag82 + 1665, flag82 + 1666, flag82 + 1667, flag88 + 1668, flag88 + 1669, flag88 + 1670,
            flag88 + 1671, flag88 + 1672, flag88 + 1673, flag88 + 1674, flag88 + 1675, flag88 + 1676, flag88 + 1677, flag88 + 1678, flag88 + 1679,
            flag88 + 1680, flag88 + 1681, flag88 + 1682, flag88 + 1683, flag88 + 1684, flag88 + 1685, flag88 + 1686, flag107 + 1687, flag107 + 1688,
            flag107 + 1689, flag107 + 1690, flag107 + 1691, flag107 + 1692, flag113 + 1693, flag113 + 1694, flag115 + 1695, flag115 + 1696, flag115 + 1697,
            flag115 + 1698, flag115 + 1699, flag115 + 1700, flag115 + 1701, flag115 + 1702, flag123 + 1703, flag123 + 1704, flag123 + 1705, flag123 + 1706,
            flag123 + 1707, flag123 + 1708, flag123 + 1709, flag123 + 1710, flag131 + 1711, flag132 + 1712, flag132 + 1713, flag132 + 1714, flag132 + 1715,
            flag132 + 1716, flag132 + 1717, flag132 + 1718, flag132 + 1719, flag42 + 1720, flag42 + 1721, flag42 + 1722, flag143 + 1723, flag42 + 1724,
            flag42 + 1725, flag42 + 1726, flag42 + 1727, flag42 + 1728, flag42 + 1729, flag42 + 1730, flag42 + 1731, flag42 + 1732, flag42 + 1733,
            flag42 + 1734, flag42 + 1735, flag42 + 1736, flag157 + 1737, flag157 + 1738, flag157 + 1739, flag160 + 1740, flag160 + 1741, flag42 + 1742,
            flag42 + 1743, flag42 + 1744, flag42 + 1745, flag42 + 1746, flag42 + 1747, flag42 + 1748, flag42 + 1749, flag42 + 1750, flag42 + 1751,
            flag42 + 1752, flag42 + 1753, flag42 + 1754, flag42 + 1755, flag42 + 1756, flag42 + 1757, flag42 + 1758, flag42 + 1759, flag42 + 1760,
            flag42 + 1761, flag42 + 1762
        },
            "glClientAttribDefaultEXT", "glPushClientAttribDefaultEXT", "glMatrixLoadfEXT", "glMatrixLoaddEXT", "glMatrixMultfEXT", "glMatrixMultdEXT",
            "glMatrixLoadIdentityEXT", "glMatrixRotatefEXT", "glMatrixRotatedEXT", "glMatrixScalefEXT", "glMatrixScaledEXT", "glMatrixTranslatefEXT",
            "glMatrixTranslatedEXT", "glMatrixOrthoEXT", "glMatrixFrustumEXT", "glMatrixPushEXT", "glMatrixPopEXT", "glTextureParameteriEXT",
            "glTextureParameterivEXT", "glTextureParameterfEXT", "glTextureParameterfvEXT", "glTextureImage1DEXT", "glTextureImage2DEXT",
            "glTextureSubImage1DEXT", "glTextureSubImage2DEXT", "glCopyTextureImage1DEXT", "glCopyTextureImage2DEXT", "glCopyTextureSubImage1DEXT",
            "glCopyTextureSubImage2DEXT", "glGetTextureImageEXT", "glGetTextureParameterfvEXT", "glGetTextureParameterivEXT", "glGetTextureLevelParameterfvEXT",
            "glGetTextureLevelParameterivEXT", "glTextureImage3DEXT", "glTextureSubImage3DEXT", "glCopyTextureSubImage3DEXT", "glBindMultiTextureEXT",
            "glMultiTexCoordPointerEXT", "glMultiTexEnvfEXT", "glMultiTexEnvfvEXT", "glMultiTexEnviEXT", "glMultiTexEnvivEXT", "glMultiTexGendEXT",
            "glMultiTexGendvEXT", "glMultiTexGenfEXT", "glMultiTexGenfvEXT", "glMultiTexGeniEXT", "glMultiTexGenivEXT", "glGetMultiTexEnvfvEXT",
            "glGetMultiTexEnvivEXT", "glGetMultiTexGendvEXT", "glGetMultiTexGenfvEXT", "glGetMultiTexGenivEXT", "glMultiTexParameteriEXT",
            "glMultiTexParameterivEXT", "glMultiTexParameterfEXT", "glMultiTexParameterfvEXT", "glMultiTexImage1DEXT", "glMultiTexImage2DEXT",
            "glMultiTexSubImage1DEXT", "glMultiTexSubImage2DEXT", "glCopyMultiTexImage1DEXT", "glCopyMultiTexImage2DEXT", "glCopyMultiTexSubImage1DEXT",
            "glCopyMultiTexSubImage2DEXT", "glGetMultiTexImageEXT", "glGetMultiTexParameterfvEXT", "glGetMultiTexParameterivEXT",
            "glGetMultiTexLevelParameterfvEXT", "glGetMultiTexLevelParameterivEXT", "glMultiTexImage3DEXT", "glMultiTexSubImage3DEXT",
            "glCopyMultiTexSubImage3DEXT", "glEnableClientStateIndexedEXT", "glDisableClientStateIndexedEXT", "glGetFloatIndexedvEXT", "glGetDoubleIndexedvEXT",
            "glGetPointerIndexedvEXT", "glEnableIndexedEXT", "glDisableIndexedEXT", "glIsEnabledIndexedEXT", "glGetIntegerIndexedvEXT",
            "glGetBooleanIndexedvEXT", "glNamedProgramStringEXT", "glNamedProgramLocalParameter4dEXT", "glNamedProgramLocalParameter4dvEXT",
            "glNamedProgramLocalParameter4fEXT", "glNamedProgramLocalParameter4fvEXT", "glGetNamedProgramLocalParameterdvEXT",
            "glGetNamedProgramLocalParameterfvEXT", "glGetNamedProgramivEXT", "glGetNamedProgramStringEXT", "glCompressedTextureImage3DEXT",
            "glCompressedTextureImage2DEXT", "glCompressedTextureImage1DEXT", "glCompressedTextureSubImage3DEXT", "glCompressedTextureSubImage2DEXT",
            "glCompressedTextureSubImage1DEXT", "glGetCompressedTextureImageEXT", "glCompressedMultiTexImage3DEXT", "glCompressedMultiTexImage2DEXT",
            "glCompressedMultiTexImage1DEXT", "glCompressedMultiTexSubImage3DEXT", "glCompressedMultiTexSubImage2DEXT", "glCompressedMultiTexSubImage1DEXT",
            "glGetCompressedMultiTexImageEXT", "glMatrixLoadTransposefEXT", "glMatrixLoadTransposedEXT", "glMatrixMultTransposefEXT",
            "glMatrixMultTransposedEXT", "glNamedBufferDataEXT", "glNamedBufferSubDataEXT", "glMapNamedBufferEXT", "glUnmapNamedBufferEXT",
            "glGetNamedBufferParameterivEXT", "glGetNamedBufferSubDataEXT", "glProgramUniform1fEXT", "glProgramUniform2fEXT", "glProgramUniform3fEXT",
            "glProgramUniform4fEXT", "glProgramUniform1iEXT", "glProgramUniform2iEXT", "glProgramUniform3iEXT", "glProgramUniform4iEXT",
            "glProgramUniform1fvEXT", "glProgramUniform2fvEXT", "glProgramUniform3fvEXT", "glProgramUniform4fvEXT", "glProgramUniform1ivEXT",
            "glProgramUniform2ivEXT", "glProgramUniform3ivEXT", "glProgramUniform4ivEXT", "glProgramUniformMatrix2fvEXT", "glProgramUniformMatrix3fvEXT",
            "glProgramUniformMatrix4fvEXT", "glProgramUniformMatrix2x3fvEXT", "glProgramUniformMatrix3x2fvEXT", "glProgramUniformMatrix2x4fvEXT",
            "glProgramUniformMatrix4x2fvEXT", "glProgramUniformMatrix3x4fvEXT", "glProgramUniformMatrix4x3fvEXT", "glTextureBufferEXT", "glMultiTexBufferEXT",
            "glTextureParameterIivEXT", "glTextureParameterIuivEXT", "glGetTextureParameterIivEXT", "glGetTextureParameterIuivEXT", "glMultiTexParameterIivEXT",
            "glMultiTexParameterIuivEXT", "glGetMultiTexParameterIivEXT", "glGetMultiTexParameterIuivEXT", "glProgramUniform1uiEXT", "glProgramUniform2uiEXT",
            "glProgramUniform3uiEXT", "glProgramUniform4uiEXT", "glProgramUniform1uivEXT", "glProgramUniform2uivEXT", "glProgramUniform3uivEXT",
            "glProgramUniform4uivEXT", "glNamedProgramLocalParameters4fvEXT", "glNamedProgramLocalParameterI4iEXT", "glNamedProgramLocalParameterI4ivEXT",
            "glNamedProgramLocalParametersI4ivEXT", "glNamedProgramLocalParameterI4uiEXT", "glNamedProgramLocalParameterI4uivEXT",
            "glNamedProgramLocalParametersI4uivEXT", "glGetNamedProgramLocalParameterIivEXT", "glGetNamedProgramLocalParameterIuivEXT",
            "glNamedRenderbufferStorageEXT", "glGetNamedRenderbufferParameterivEXT", "glNamedRenderbufferStorageMultisampleEXT",
            "glNamedRenderbufferStorageMultisampleCoverageEXT", "glCheckNamedFramebufferStatusEXT", "glNamedFramebufferTexture1DEXT",
            "glNamedFramebufferTexture2DEXT", "glNamedFramebufferTexture3DEXT", "glNamedFramebufferRenderbufferEXT",
            "glGetNamedFramebufferAttachmentParameterivEXT", "glGenerateTextureMipmapEXT", "glGenerateMultiTexMipmapEXT", "glFramebufferDrawBufferEXT",
            "glFramebufferDrawBuffersEXT", "glFramebufferReadBufferEXT", "glGetFramebufferParameterivEXT", "glNamedCopyBufferSubDataEXT",
            "glNamedFramebufferTextureEXT", "glNamedFramebufferTextureLayerEXT", "glNamedFramebufferTextureFaceEXT", "glTextureRenderbufferEXT",
            "glMultiTexRenderbufferEXT", "glVertexArrayVertexOffsetEXT", "glVertexArrayColorOffsetEXT", "glVertexArrayEdgeFlagOffsetEXT",
            "glVertexArrayIndexOffsetEXT", "glVertexArrayNormalOffsetEXT", "glVertexArrayTexCoordOffsetEXT", "glVertexArrayMultiTexCoordOffsetEXT",
            "glVertexArrayFogCoordOffsetEXT", "glVertexArraySecondaryColorOffsetEXT", "glVertexArrayVertexAttribOffsetEXT",
            "glVertexArrayVertexAttribIOffsetEXT", "glEnableVertexArrayEXT", "glDisableVertexArrayEXT", "glEnableVertexArrayAttribEXT",
            "glDisableVertexArrayAttribEXT", "glGetVertexArrayIntegervEXT", "glGetVertexArrayPointervEXT", "glGetVertexArrayIntegeri_vEXT",
            "glGetVertexArrayPointeri_vEXT", "glMapNamedBufferRangeEXT", "glFlushMappedNamedBufferRangeEXT"
        )) || reportMissing("GL", "GL_EXT_direct_state_access");
    }

    private static boolean check_EXT_draw_buffers2(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_draw_buffers2")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1763, 1634, 1633, 1630, 1631, 1632
        },
            "glColorMaskIndexedEXT", "glGetBooleanIndexedvEXT", "glGetIntegerIndexedvEXT", "glEnableIndexedEXT", "glDisableIndexedEXT", "glIsEnabledIndexedEXT"
        )) || reportMissing("GL", "GL_EXT_draw_buffers2");
    }

    private static boolean check_EXT_draw_instanced(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_draw_instanced")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1764, 1765
        },
            "glDrawArraysInstancedEXT", "glDrawElementsInstancedEXT"
        )) || reportMissing("GL", "GL_EXT_draw_instanced");
    }

    private static boolean check_EXT_EGL_image_storage(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_EGL_image_storage")) {
            return false;
        }

        int flag0 = hasDSA(ext) ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1766, flag0 + 1767
        },
            "glEGLImageTargetTexStorageEXT", "glEGLImageTargetTextureStorageEXT"
        )) || reportMissing("GL", "GL_EXT_EGL_image_storage");
    }

    private static boolean check_EXT_external_buffer(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_external_buffer")) {
            return false;
        }

        int flag0 = hasDSA(ext) ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1768, flag0 + 1769
        },
            "glBufferStorageExternalEXT", "glNamedBufferStorageExternalEXT"
        )) || reportMissing("GL", "GL_EXT_external_buffer");
    }

    private static boolean check_EXT_fragment_shading_rate(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_fragment_shading_rate")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1770, 1771, 1772, 1773
        },
            "glShadingRateEXT", "glShadingRateCombinerOpsEXT", "glFramebufferShadingRateEXT", "glGetFragmentShadingRatesEXT"
        )) || reportMissing("GL", "GL_EXT_fragment_shading_rate");
    }

    private static boolean check_EXT_framebuffer_blit(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_framebuffer_blit")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1774
        },
            "glBlitFramebufferEXT"
        )) || reportMissing("GL", "GL_EXT_framebuffer_blit");
    }

    private static boolean check_EXT_framebuffer_blit_layers(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_framebuffer_blit_layers")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1775, 1776
        },
            "glBlitFramebufferLayersEXT", "glBlitFramebufferLayerEXT"
        )) || reportMissing("GL", "GL_EXT_framebuffer_blit_layers");
    }

    private static boolean check_EXT_framebuffer_multisample(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_framebuffer_multisample")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1777
        },
            "glRenderbufferStorageMultisampleEXT"
        )) || reportMissing("GL", "GL_EXT_framebuffer_multisample");
    }

    private static boolean check_EXT_framebuffer_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_framebuffer_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1778, 1779, 1780, 1781, 1782, 1783, 1784, 1785, 1786, 1787, 1788, 1789, 1790, 1791, 1792, 1793, 1794
        },
            "glIsRenderbufferEXT", "glBindRenderbufferEXT", "glDeleteRenderbuffersEXT", "glGenRenderbuffersEXT", "glRenderbufferStorageEXT",
            "glGetRenderbufferParameterivEXT", "glIsFramebufferEXT", "glBindFramebufferEXT", "glDeleteFramebuffersEXT", "glGenFramebuffersEXT",
            "glCheckFramebufferStatusEXT", "glFramebufferTexture1DEXT", "glFramebufferTexture2DEXT", "glFramebufferTexture3DEXT",
            "glFramebufferRenderbufferEXT", "glGetFramebufferAttachmentParameterivEXT", "glGenerateMipmapEXT"
        )) || reportMissing("GL", "GL_EXT_framebuffer_object");
    }

    private static boolean check_EXT_geometry_shader4(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_geometry_shader4")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1795, 1796, 1797, 1798
        },
            "glProgramParameteriEXT", "glFramebufferTextureEXT", "glFramebufferTextureLayerEXT", "glFramebufferTextureFaceEXT"
        )) || reportMissing("GL", "GL_EXT_geometry_shader4");
    }

    private static boolean check_EXT_gpu_program_parameters(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_gpu_program_parameters")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1799, 1800
        },
            "glProgramEnvParameters4fvEXT", "glProgramLocalParameters4fvEXT"
        )) || reportMissing("GL", "GL_EXT_gpu_program_parameters");
    }

    private static boolean check_EXT_gpu_shader4(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_gpu_shader4")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1801, 1802, 1803, 1804, 1805, 1806, 1807, 1808, 1809, 1810, 1811, 1812, 1813, 1814, 1815, 1816, 1817, 1818, 1819, 1820, 1821, 1822, 1823, 1824,
            1825, 1826, 1827, 1828, 1829, 1830, 1831, 1832, 1833, 1834
        },
            "glVertexAttribI1iEXT", "glVertexAttribI2iEXT", "glVertexAttribI3iEXT", "glVertexAttribI4iEXT", "glVertexAttribI1uiEXT", "glVertexAttribI2uiEXT",
            "glVertexAttribI3uiEXT", "glVertexAttribI4uiEXT", "glVertexAttribI1ivEXT", "glVertexAttribI2ivEXT", "glVertexAttribI3ivEXT",
            "glVertexAttribI4ivEXT", "glVertexAttribI1uivEXT", "glVertexAttribI2uivEXT", "glVertexAttribI3uivEXT", "glVertexAttribI4uivEXT",
            "glVertexAttribI4bvEXT", "glVertexAttribI4svEXT", "glVertexAttribI4ubvEXT", "glVertexAttribI4usvEXT", "glVertexAttribIPointerEXT",
            "glGetVertexAttribIivEXT", "glGetVertexAttribIuivEXT", "glGetUniformuivEXT", "glBindFragDataLocationEXT", "glGetFragDataLocationEXT",
            "glUniform1uiEXT", "glUniform2uiEXT", "glUniform3uiEXT", "glUniform4uiEXT", "glUniform1uivEXT", "glUniform2uivEXT", "glUniform3uivEXT",
            "glUniform4uivEXT"
        )) || reportMissing("GL", "GL_EXT_gpu_shader4");
    }

    private static boolean check_EXT_memory_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_memory_object")) {
            return false;
        }

        int flag0 = hasDSA(ext) ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1835, 1836, 1837, 1838, 1839, 1840, 1841, 1842, 1843, 1844, 1845, 1846, flag0 + 1847, flag0 + 1848, flag0 + 1849, flag0 + 1850, flag0 + 1851, 1852,
            flag0 + 1853
        },
            "glGetUnsignedBytevEXT", "glGetUnsignedBytei_vEXT", "glDeleteMemoryObjectsEXT", "glIsMemoryObjectEXT", "glCreateMemoryObjectsEXT",
            "glMemoryObjectParameterivEXT", "glGetMemoryObjectParameterivEXT", "glTexStorageMem2DEXT", "glTexStorageMem2DMultisampleEXT",
            "glTexStorageMem3DEXT", "glTexStorageMem3DMultisampleEXT", "glBufferStorageMemEXT", "glTextureStorageMem2DEXT",
            "glTextureStorageMem2DMultisampleEXT", "glTextureStorageMem3DEXT", "glTextureStorageMem3DMultisampleEXT", "glNamedBufferStorageMemEXT",
            "glTexStorageMem1DEXT", "glTextureStorageMem1DEXT"
        )) || reportMissing("GL", "GL_EXT_memory_object");
    }

    private static boolean check_EXT_memory_object_fd(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_memory_object_fd")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1854
        },
            "glImportMemoryFdEXT"
        )) || reportMissing("GL", "GL_EXT_memory_object_fd");
    }

    private static boolean check_EXT_memory_object_win32(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_memory_object_win32")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1855, 1856
        },
            "glImportMemoryWin32HandleEXT", "glImportMemoryWin32NameEXT"
        )) || reportMissing("GL", "GL_EXT_memory_object_win32");
    }

    private static boolean check_EXT_mesh_shader(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_mesh_shader")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1857, 1858, 1859, 1860
        },
            "glDrawMeshTasksEXT", "glDrawMeshTasksIndirectEXT", "glMultiDrawMeshTasksIndirectEXT", "glMultiDrawMeshTasksIndirectCountEXT"
        )) || reportMissing("GL", "GL_EXT_mesh_shader");
    }

    private static boolean check_EXT_point_parameters(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_point_parameters")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1861, 1862
        },
            "glPointParameterfEXT", "glPointParameterfvEXT"
        )) || reportMissing("GL", "GL_EXT_point_parameters");
    }

    private static boolean check_EXT_polygon_offset_clamp(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_polygon_offset_clamp")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1863
        },
            "glPolygonOffsetClampEXT"
        )) || reportMissing("GL", "GL_EXT_polygon_offset_clamp");
    }

    private static boolean check_EXT_provoking_vertex(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_provoking_vertex")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1864
        },
            "glProvokingVertexEXT"
        )) || reportMissing("GL", "GL_EXT_provoking_vertex");
    }

    private static boolean check_EXT_raster_multisample(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_raster_multisample")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1865
        },
            "glRasterSamplesEXT"
        )) || reportMissing("GL", "GL_EXT_raster_multisample");
    }

    private static boolean check_EXT_secondary_color(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_secondary_color")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1866, 1867, 1868, 1869, 1870, 1871, 1872, 1873, 1874, 1875, 1876, 1877, 1878, 1879, 1880, 1881, 1882
        },
            "glSecondaryColor3bEXT", "glSecondaryColor3sEXT", "glSecondaryColor3iEXT", "glSecondaryColor3fEXT", "glSecondaryColor3dEXT",
            "glSecondaryColor3ubEXT", "glSecondaryColor3usEXT", "glSecondaryColor3uiEXT", "glSecondaryColor3bvEXT", "glSecondaryColor3svEXT",
            "glSecondaryColor3ivEXT", "glSecondaryColor3fvEXT", "glSecondaryColor3dvEXT", "glSecondaryColor3ubvEXT", "glSecondaryColor3usvEXT",
            "glSecondaryColor3uivEXT", "glSecondaryColorPointerEXT"
        )) || reportMissing("GL", "GL_EXT_secondary_color");
    }

    private static boolean check_EXT_semaphore(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_semaphore")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1835, 1836, 1883, 1884, 1885, 1886, 1887, 1888, 1889
        },
            "glGetUnsignedBytevEXT", "glGetUnsignedBytei_vEXT", "glGenSemaphoresEXT", "glDeleteSemaphoresEXT", "glIsSemaphoreEXT",
            "glSemaphoreParameterui64vEXT", "glGetSemaphoreParameterui64vEXT", "glWaitSemaphoreEXT", "glSignalSemaphoreEXT"
        )) || reportMissing("GL", "GL_EXT_semaphore");
    }

    private static boolean check_EXT_semaphore_fd(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_semaphore_fd")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1890
        },
            "glImportSemaphoreFdEXT"
        )) || reportMissing("GL", "GL_EXT_semaphore_fd");
    }

    private static boolean check_EXT_semaphore_win32(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_semaphore_win32")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1891, 1892
        },
            "glImportSemaphoreWin32HandleEXT", "glImportSemaphoreWin32NameEXT"
        )) || reportMissing("GL", "GL_EXT_semaphore_win32");
    }

    private static boolean check_EXT_separate_shader_objects(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_separate_shader_objects")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1893, 1894, 1895
        },
            "glUseShaderProgramEXT", "glActiveProgramEXT", "glCreateShaderProgramEXT"
        )) || reportMissing("GL", "GL_EXT_separate_shader_objects");
    }

    private static boolean check_EXT_shader_framebuffer_fetch_non_coherent(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_shader_framebuffer_fetch_non_coherent")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1896
        },
            "glFramebufferFetchBarrierEXT"
        )) || reportMissing("GL", "GL_EXT_shader_framebuffer_fetch_non_coherent");
    }

    private static boolean check_EXT_shader_image_load_store(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_shader_image_load_store")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1897, 1898
        },
            "glBindImageTextureEXT", "glMemoryBarrierEXT"
        )) || reportMissing("GL", "GL_EXT_shader_image_load_store");
    }

    private static boolean check_EXT_stencil_clear_tag(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_stencil_clear_tag")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1899
        },
            "glStencilClearTagEXT"
        )) || reportMissing("GL", "GL_EXT_stencil_clear_tag");
    }

    private static boolean check_EXT_stencil_two_side(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_stencil_two_side")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1900
        },
            "glActiveStencilFaceEXT"
        )) || reportMissing("GL", "GL_EXT_stencil_two_side");
    }

    private static boolean check_EXT_texture_array(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_texture_array")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1797
        },
            "glFramebufferTextureLayerEXT"
        )) || reportMissing("GL", "GL_EXT_texture_array");
    }

    private static boolean check_EXT_texture_buffer_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_texture_buffer_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1901
        },
            "glTexBufferEXT"
        )) || reportMissing("GL", "GL_EXT_texture_buffer_object");
    }

    private static boolean check_EXT_texture_integer(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_texture_integer")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1902, 1903, 1904, 1905, 1906, 1907
        },
            "glClearColorIiEXT", "glClearColorIuiEXT", "glTexParameterIivEXT", "glTexParameterIuivEXT", "glGetTexParameterIivEXT", "glGetTexParameterIuivEXT"
        )) || reportMissing("GL", "GL_EXT_texture_integer");
    }

    private static boolean check_EXT_texture_storage(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_texture_storage")) {
            return false;
        }

        int flag0 = hasDSA(ext) ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1908, 1909, 1910, flag0 + 1413, flag0 + 1414, flag0 + 1415
        },
            "glTexStorage1DEXT", "glTexStorage2DEXT", "glTexStorage3DEXT", "glTextureStorage1DEXT", "glTextureStorage2DEXT", "glTextureStorage3DEXT"
        )) || reportMissing("GL", "GL_EXT_texture_storage");
    }

    private static boolean check_EXT_timer_query(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_timer_query")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1911, 1912
        },
            "glGetQueryObjecti64vEXT", "glGetQueryObjectui64vEXT"
        )) || reportMissing("GL", "GL_EXT_timer_query");
    }

    private static boolean check_EXT_transform_feedback(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_transform_feedback")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1913, 1914, 1915, 1916, 1917, 1918, 1919, 1633, 1634
        },
            "glBindBufferRangeEXT", "glBindBufferOffsetEXT", "glBindBufferBaseEXT", "glBeginTransformFeedbackEXT", "glEndTransformFeedbackEXT",
            "glTransformFeedbackVaryingsEXT", "glGetTransformFeedbackVaryingEXT", "glGetIntegerIndexedvEXT", "glGetBooleanIndexedvEXT"
        )) || reportMissing("GL", "GL_EXT_transform_feedback");
    }

    private static boolean check_EXT_vertex_attrib_64bit(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_vertex_attrib_64bit")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1920, 1921, 1922, 1923, 1924, 1925, 1926, 1927, 1928, 1929, flag0 + 1422
        },
            "glVertexAttribL1dEXT", "glVertexAttribL2dEXT", "glVertexAttribL3dEXT", "glVertexAttribL4dEXT", "glVertexAttribL1dvEXT", "glVertexAttribL2dvEXT",
            "glVertexAttribL3dvEXT", "glVertexAttribL4dvEXT", "glVertexAttribLPointerEXT", "glGetVertexAttribLdvEXT", "glVertexArrayVertexAttribLOffsetEXT"
        )) || reportMissing("GL", "GL_EXT_vertex_attrib_64bit");
    }

    private static boolean check_EXT_win32_keyed_mutex(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_win32_keyed_mutex")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1930, 1931
        },
            "glAcquireKeyedMutexWin32EXT", "glReleaseKeyedMutexWin32EXT"
        )) || reportMissing("GL", "GL_EXT_win32_keyed_mutex");
    }

    private static boolean check_EXT_window_rectangles(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_window_rectangles")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1932
        },
            "glWindowRectanglesEXT"
        )) || reportMissing("GL", "GL_EXT_window_rectangles");
    }

    private static boolean check_EXT_x11_sync_object(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_EXT_x11_sync_object")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1933
        },
            "glImportSyncEXT"
        )) || reportMissing("GL", "GL_EXT_x11_sync_object");
    }

    private static boolean check_GREMEDY_frame_terminator(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_GREMEDY_frame_terminator")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1934
        },
            "glFrameTerminatorGREMEDY"
        )) || reportMissing("GL", "GL_GREMEDY_frame_terminator");
    }

    private static boolean check_GREMEDY_string_marker(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_GREMEDY_string_marker")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1935
        },
            "glStringMarkerGREMEDY"
        )) || reportMissing("GL", "GL_GREMEDY_string_marker");
    }

    private static boolean check_INTEL_framebuffer_CMAA(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_INTEL_framebuffer_CMAA")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1936
        },
            "glApplyFramebufferAttachmentCMAAINTEL"
        )) || reportMissing("GL", "GL_INTEL_framebuffer_CMAA");
    }

    private static boolean check_INTEL_map_texture(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_INTEL_map_texture")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1937, 1938, 1939
        },
            "glSyncTextureINTEL", "glUnmapTexture2DINTEL", "glMapTexture2DINTEL"
        )) || reportMissing("GL", "GL_INTEL_map_texture");
    }

    private static boolean check_INTEL_performance_query(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_INTEL_performance_query")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1940, 1941, 1942, 1943, 1944, 1945, 1946, 1947, 1948, 1949
        },
            "glBeginPerfQueryINTEL", "glCreatePerfQueryINTEL", "glDeletePerfQueryINTEL", "glEndPerfQueryINTEL", "glGetFirstPerfQueryIdINTEL",
            "glGetNextPerfQueryIdINTEL", "glGetPerfCounterInfoINTEL", "glGetPerfQueryDataINTEL", "glGetPerfQueryIdByNameINTEL", "glGetPerfQueryInfoINTEL"
        )) || reportMissing("GL", "GL_INTEL_performance_query");
    }

    private static boolean check_KHR_blend_equation_advanced(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_KHR_blend_equation_advanced")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1950
        },
            "glBlendBarrierKHR"
        )) || reportMissing("GL", "GL_KHR_blend_equation_advanced");
    }

    private static boolean check_KHR_debug(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_KHR_debug")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            875, 876, 877, 878, 879, 880, 881, 882, 883, 884
        },
            "glDebugMessageControl", "glDebugMessageInsert", "glDebugMessageCallback", "glGetDebugMessageLog", "glPushDebugGroup", "glPopDebugGroup",
            "glObjectLabel", "glGetObjectLabel", "glObjectPtrLabel", "glGetObjectPtrLabel"
        )) || reportMissing("GL", "GL_KHR_debug");
    }

    private static boolean check_KHR_parallel_shader_compile(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_KHR_parallel_shader_compile")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1951
        },
            "glMaxShaderCompilerThreadsKHR"
        )) || reportMissing("GL", "GL_KHR_parallel_shader_compile");
    }

    private static boolean check_KHR_robustness(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_KHR_robustness")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1024, 1033, 1040, 1042, 1043
        },
            "glGetGraphicsResetStatus", "glReadnPixels", "glGetnUniformfv", "glGetnUniformiv", "glGetnUniformuiv"
        )) || reportMissing("GL", "GL_KHR_robustness");
    }

    private static boolean check_MESA_framebuffer_flip_y(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_MESA_framebuffer_flip_y")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1952, 1953
        },
            "glFramebufferParameteriMESA", "glGetFramebufferParameterivMESA"
        )) || reportMissing("GL", "GL_MESA_framebuffer_flip_y");
    }

    private static boolean check_NV_alpha_to_coverage_dither_control(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_alpha_to_coverage_dither_control")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1954
        },
            "glAlphaToCoverageDitherControlNV"
        )) || reportMissing("GL", "GL_NV_alpha_to_coverage_dither_control");
    }

    private static boolean check_NV_bindless_multi_draw_indirect(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_bindless_multi_draw_indirect")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1955, 1956
        },
            "glMultiDrawArraysIndirectBindlessNV", "glMultiDrawElementsIndirectBindlessNV"
        )) || reportMissing("GL", "GL_NV_bindless_multi_draw_indirect");
    }

    private static boolean check_NV_bindless_multi_draw_indirect_count(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_bindless_multi_draw_indirect_count")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1957, 1958
        },
            "glMultiDrawArraysIndirectBindlessCountNV", "glMultiDrawElementsIndirectBindlessCountNV"
        )) || reportMissing("GL", "GL_NV_bindless_multi_draw_indirect_count");
    }

    private static boolean check_NV_bindless_texture(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_bindless_texture")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1959, 1960, 1961, 1962, 1963, 1964, 1965, 1966, 1967, 1968, 1969, 1970, 1971
        },
            "glGetTextureHandleNV", "glGetTextureSamplerHandleNV", "glMakeTextureHandleResidentNV", "glMakeTextureHandleNonResidentNV", "glGetImageHandleNV",
            "glMakeImageHandleResidentNV", "glMakeImageHandleNonResidentNV", "glUniformHandleui64NV", "glUniformHandleui64vNV", "glProgramUniformHandleui64NV",
            "glProgramUniformHandleui64vNV", "glIsTextureHandleResidentNV", "glIsImageHandleResidentNV"
        )) || reportMissing("GL", "GL_NV_bindless_texture");
    }

    private static boolean check_NV_blend_equation_advanced(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_blend_equation_advanced")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1972, 1973
        },
            "glBlendParameteriNV", "glBlendBarrierNV"
        )) || reportMissing("GL", "GL_NV_blend_equation_advanced");
    }

    private static boolean check_NV_clip_space_w_scaling(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_clip_space_w_scaling")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1974
        },
            "glViewportPositionWScaleNV"
        )) || reportMissing("GL", "GL_NV_clip_space_w_scaling");
    }

    private static boolean check_NV_command_list(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_command_list")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1975, 1976, 1977, 1978, 1979, 1980, 1981, 1982, 1983, 1984, 1985, 1986, 1987, 1988, 1989, 1990, 1991
        },
            "glCreateStatesNV", "glDeleteStatesNV", "glIsStateNV", "glStateCaptureNV", "glGetCommandHeaderNV", "glGetStageIndexNV", "glDrawCommandsNV",
            "glDrawCommandsAddressNV", "glDrawCommandsStatesNV", "glDrawCommandsStatesAddressNV", "glCreateCommandListsNV", "glDeleteCommandListsNV",
            "glIsCommandListNV", "glListDrawCommandsStatesClientNV", "glCommandListSegmentsNV", "glCompileCommandListNV", "glCallCommandListNV"
        )) || reportMissing("GL", "GL_NV_command_list");
    }

    private static boolean check_NV_conditional_render(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_conditional_render")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1992, 1993
        },
            "glBeginConditionalRenderNV", "glEndConditionalRenderNV"
        )) || reportMissing("GL", "GL_NV_conditional_render");
    }

    private static boolean check_NV_conservative_raster(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_conservative_raster")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1994
        },
            "glSubpixelPrecisionBiasNV"
        )) || reportMissing("GL", "GL_NV_conservative_raster");
    }

    private static boolean check_NV_conservative_raster_dilate(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_conservative_raster_dilate")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1995
        },
            "glConservativeRasterParameterfNV"
        )) || reportMissing("GL", "GL_NV_conservative_raster_dilate");
    }

    private static boolean check_NV_conservative_raster_pre_snap_triangles(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_conservative_raster_pre_snap_triangles")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1996
        },
            "glConservativeRasterParameteriNV"
        )) || reportMissing("GL", "GL_NV_conservative_raster_pre_snap_triangles");
    }

    private static boolean check_NV_copy_image(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_copy_image")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1997
        },
            "glCopyImageSubDataNV"
        )) || reportMissing("GL", "GL_NV_copy_image");
    }

    private static boolean check_NV_depth_buffer_float(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_depth_buffer_float")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1998, 1999, 2000
        },
            "glDepthRangedNV", "glClearDepthdNV", "glDepthBoundsdNV"
        )) || reportMissing("GL", "GL_NV_depth_buffer_float");
    }

    private static boolean check_NV_draw_texture(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_draw_texture")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2001
        },
            "glDrawTextureNV"
        )) || reportMissing("GL", "GL_NV_draw_texture");
    }

    private static boolean check_NV_draw_vulkan_image(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_draw_vulkan_image")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2002, 2003, 2004, 2005, 2006
        },
            "glDrawVkImageNV", "glGetVkProcAddrNV", "glWaitVkSemaphoreNV", "glSignalVkSemaphoreNV", "glSignalVkFenceNV"
        )) || reportMissing("GL", "GL_NV_draw_vulkan_image");
    }

    private static boolean check_NV_explicit_multisample(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_explicit_multisample")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2007, 2008, 2009
        },
            "glGetMultisamplefvNV", "glSampleMaskIndexedNV", "glTexRenderbufferNV"
        )) || reportMissing("GL", "GL_NV_explicit_multisample");
    }

    private static boolean check_NV_fence(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_fence")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2010, 2011, 2012, 2013, 2014, 2015, 2016
        },
            "glDeleteFencesNV", "glGenFencesNV", "glIsFenceNV", "glTestFenceNV", "glGetFenceivNV", "glFinishFenceNV", "glSetFenceNV"
        )) || reportMissing("GL", "GL_NV_fence");
    }

    private static boolean check_NV_fragment_coverage_to_color(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_fragment_coverage_to_color")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2017
        },
            "glFragmentCoverageColorNV"
        )) || reportMissing("GL", "GL_NV_fragment_coverage_to_color");
    }

    private static boolean check_NV_framebuffer_mixed_samples(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_framebuffer_mixed_samples")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            1865, 2018, 2019, 2020
        },
            "glRasterSamplesEXT", "glCoverageModulationTableNV", "glGetCoverageModulationTableNV", "glCoverageModulationNV"
        )) || reportMissing("GL", "GL_NV_framebuffer_mixed_samples");
    }

    private static boolean check_NV_framebuffer_multisample_coverage(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_framebuffer_multisample_coverage")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2021
        },
            "glRenderbufferStorageMultisampleCoverageNV"
        )) || reportMissing("GL", "GL_NV_framebuffer_multisample_coverage");
    }

    private static boolean check_NV_gpu_multicast(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_gpu_multicast")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2022, 2023, 2024, 2025, 2026, 2027, 2028, 2029, 2030, 2031, 2032, 2033
        },
            "glRenderGpuMaskNV", "glMulticastBufferSubDataNV", "glMulticastCopyBufferSubDataNV", "glMulticastCopyImageSubDataNV",
            "glMulticastBlitFramebufferNV", "glMulticastFramebufferSampleLocationsfvNV", "glMulticastBarrierNV", "glMulticastWaitSyncNV",
            "glMulticastGetQueryObjectivNV", "glMulticastGetQueryObjectuivNV", "glMulticastGetQueryObjecti64vNV", "glMulticastGetQueryObjectui64vNV"
        )) || reportMissing("GL", "GL_NV_gpu_multicast");
    }

    private static boolean check_NV_gpu_shader5(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_gpu_shader5")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_direct_state_access") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            1062, 1063, 1064, 1065, 1066, 1067, 1068, 1069, 1070, 1071, 1072, 1073, 1074, 1075, 1076, 1077, 1078, 1079, flag0 + 1080, flag0 + 1081,
            flag0 + 1082, flag0 + 1083, flag0 + 1084, flag0 + 1085, flag0 + 1086, flag0 + 1087, flag0 + 1088, flag0 + 1089, flag0 + 1090, flag0 + 1091,
            flag0 + 1092, flag0 + 1093, flag0 + 1094, flag0 + 1095
        },
            "glUniform1i64NV", "glUniform2i64NV", "glUniform3i64NV", "glUniform4i64NV", "glUniform1i64vNV", "glUniform2i64vNV", "glUniform3i64vNV",
            "glUniform4i64vNV", "glUniform1ui64NV", "glUniform2ui64NV", "glUniform3ui64NV", "glUniform4ui64NV", "glUniform1ui64vNV", "glUniform2ui64vNV",
            "glUniform3ui64vNV", "glUniform4ui64vNV", "glGetUniformi64vNV", "glGetUniformui64vNV", "glProgramUniform1i64NV", "glProgramUniform2i64NV",
            "glProgramUniform3i64NV", "glProgramUniform4i64NV", "glProgramUniform1i64vNV", "glProgramUniform2i64vNV", "glProgramUniform3i64vNV",
            "glProgramUniform4i64vNV", "glProgramUniform1ui64NV", "glProgramUniform2ui64NV", "glProgramUniform3ui64NV", "glProgramUniform4ui64NV",
            "glProgramUniform1ui64vNV", "glProgramUniform2ui64vNV", "glProgramUniform3ui64vNV", "glProgramUniform4ui64vNV"
        )) || reportMissing("GL", "GL_NV_gpu_shader5");
    }

    private static boolean check_NV_half_float(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_half_float")) {
            return false;
        }

        int flag0 = ext.contains("GL_EXT_fog_coord") ? 0 : Integer.MIN_VALUE;
        int flag2 = ext.contains("GL_EXT_secondary_color") ? 0 : Integer.MIN_VALUE;
        int flag4 = ext.contains("GL_EXT_vertex_weighting") ? 0 : Integer.MIN_VALUE;
        int flag6 = ext.contains("GL_NV_vertex_program") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            2034, 2035, 2036, 2037, 2038, 2039, 2040, 2041, 2042, 2043, 2044, 2045, 2046, 2047, 2048, 2049, 2050, 2051, 2052, 2053, 2054, 2055, 2056, 2057,
            2058, 2059, 2060, 2061, flag0 + 2062, flag0 + 2063, flag2 + 2064, flag2 + 2065, flag4 + 2066, flag4 + 2067, flag6 + 2068, flag6 + 2069,
            flag6 + 2070, flag6 + 2071, flag6 + 2072, flag6 + 2073, flag6 + 2074, flag6 + 2075, flag6 + 2076, flag6 + 2077, flag6 + 2078, flag6 + 2079
        },
            "glVertex2hNV", "glVertex2hvNV", "glVertex3hNV", "glVertex3hvNV", "glVertex4hNV", "glVertex4hvNV", "glNormal3hNV", "glNormal3hvNV", "glColor3hNV",
            "glColor3hvNV", "glColor4hNV", "glColor4hvNV", "glTexCoord1hNV", "glTexCoord1hvNV", "glTexCoord2hNV", "glTexCoord2hvNV", "glTexCoord3hNV",
            "glTexCoord3hvNV", "glTexCoord4hNV", "glTexCoord4hvNV", "glMultiTexCoord1hNV", "glMultiTexCoord1hvNV", "glMultiTexCoord2hNV",
            "glMultiTexCoord2hvNV", "glMultiTexCoord3hNV", "glMultiTexCoord3hvNV", "glMultiTexCoord4hNV", "glMultiTexCoord4hvNV", "glFogCoordhNV",
            "glFogCoordhvNV", "glSecondaryColor3hNV", "glSecondaryColor3hvNV", "glVertexWeighthNV", "glVertexWeighthvNV", "glVertexAttrib1hNV",
            "glVertexAttrib1hvNV", "glVertexAttrib2hNV", "glVertexAttrib2hvNV", "glVertexAttrib3hNV", "glVertexAttrib3hvNV", "glVertexAttrib4hNV",
            "glVertexAttrib4hvNV", "glVertexAttribs1hvNV", "glVertexAttribs2hvNV", "glVertexAttribs3hvNV", "glVertexAttribs4hvNV"
        )) || reportMissing("GL", "GL_NV_half_float");
    }

    private static boolean check_NV_internalformat_sample_query(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_internalformat_sample_query")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2080
        },
            "glGetInternalformatSampleivNV"
        )) || reportMissing("GL", "GL_NV_internalformat_sample_query");
    }

    private static boolean check_NV_memory_attachment(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_memory_attachment")) {
            return false;
        }

        int flag0 = hasDSA(ext) ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            2081, 2082, 2083, 2084, flag0 + 2085, flag0 + 2086
        },
            "glGetMemoryObjectDetachedResourcesuivNV", "glResetMemoryObjectParameterNV", "glTexAttachMemoryNV", "glBufferAttachMemoryNV",
            "glTextureAttachMemoryNV", "glNamedBufferAttachMemoryNV"
        )) || reportMissing("GL", "GL_NV_memory_attachment");
    }

    private static boolean check_NV_memory_object_sparse(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_memory_object_sparse")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2087, 2088, 2089, 2090
        },
            "glBufferPageCommitmentMemNV", "glNamedBufferPageCommitmentMemNV", "glTexPageCommitmentMemNV", "glTexturePageCommitmentMemNV"
        )) || reportMissing("GL", "GL_NV_memory_object_sparse");
    }

    private static boolean check_NV_mesh_shader(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_mesh_shader")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2091, 2092, 2093, 2094
        },
            "glDrawMeshTasksNV", "glDrawMeshTasksIndirectNV", "glMultiDrawMeshTasksIndirectNV", "glMultiDrawMeshTasksIndirectCountNV"
        )) || reportMissing("GL", "GL_NV_mesh_shader");
    }

    private static boolean check_NV_path_rendering(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_path_rendering")) {
            return false;
        }

        checkFunctions(provider, caps, new int[] {
            2102, 2103, 2105, 2123, 2124, 2125, 2130, 2131, 2132, 2133, 2134, 2135, 2144, 2145, 2146, 2147, 2152, 2153, 2154, 2155, 2156, 2157, 2158
        },
            "glPathGlyphIndexArrayNV", "glPathMemoryGlyphIndexArrayNV", "glWeightPathsNV", "glPathColorGenNV", "glPathTexGenNV", "glPathFogGenNV",
            "glStencilThenCoverFillPathNV", "glStencilThenCoverStrokePathNV", "glStencilThenCoverFillPathInstancedNV",
            "glStencilThenCoverStrokePathInstancedNV", "glPathGlyphIndexRangeNV", "glProgramPathFragmentInputGenNV", "glGetPathColorGenivNV",
            "glGetPathColorGenfvNV", "glGetPathTexGenivNV", "glGetPathTexGenfvNV", "glMatrixLoad3x2fNV", "glMatrixLoad3x3fNV", "glMatrixLoadTranspose3x3fNV",
            "glMatrixMult3x2fNV", "glMatrixMult3x3fNV", "glMatrixMultTranspose3x3fNV", "glGetProgramResourcefvNV"
        );

        return (checkFunctions(provider, caps, new int[] {
            2095, 2096, 2097, 2098, 2099, 2100, 2101, 2104, 2106, 2107, 2108, 2109, 2110, 2111, 2112, 2113, 2114, 2115, 2116, 2117, 2118, 2119, 2120, 2121,
            2122, 2126, 2127, 2128, 2129, 2136, 2137, 2138, 2139, 2140, 2141, 2142, 2143, 2148, 2149, 2150, 2151
        },
            "glPathCommandsNV", "glPathCoordsNV", "glPathSubCommandsNV", "glPathSubCoordsNV", "glPathStringNV", "glPathGlyphsNV", "glPathGlyphRangeNV",
            "glCopyPathNV", "glInterpolatePathsNV", "glTransformPathNV", "glPathParameterivNV", "glPathParameteriNV", "glPathParameterfvNV",
            "glPathParameterfNV", "glPathDashArrayNV", "glGenPathsNV", "glDeletePathsNV", "glIsPathNV", "glPathStencilFuncNV", "glPathStencilDepthOffsetNV",
            "glStencilFillPathNV", "glStencilStrokePathNV", "glStencilFillPathInstancedNV", "glStencilStrokePathInstancedNV", "glPathCoverDepthFuncNV",
            "glCoverFillPathNV", "glCoverStrokePathNV", "glCoverFillPathInstancedNV", "glCoverStrokePathInstancedNV", "glGetPathParameterivNV",
            "glGetPathParameterfvNV", "glGetPathCommandsNV", "glGetPathCoordsNV", "glGetPathDashArrayNV", "glGetPathMetricsNV", "glGetPathMetricRangeNV",
            "glGetPathSpacingNV", "glIsPointInFillPathNV", "glIsPointInStrokePathNV", "glGetPathLengthNV", "glPointAlongPathNV"
        )) || reportMissing("GL", "GL_NV_path_rendering");
    }

    private static boolean check_NV_pixel_data_range(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_pixel_data_range")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2159, 2160
        },
            "glPixelDataRangeNV", "glFlushPixelDataRangeNV"
        )) || reportMissing("GL", "GL_NV_pixel_data_range");
    }

    private static boolean check_NV_point_sprite(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_point_sprite")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2161, 2162
        },
            "glPointParameteriNV", "glPointParameterivNV"
        )) || reportMissing("GL", "GL_NV_point_sprite");
    }

    private static boolean check_NV_primitive_restart(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_primitive_restart")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2163, 2164
        },
            "glPrimitiveRestartNV", "glPrimitiveRestartIndexNV"
        )) || reportMissing("GL", "GL_NV_primitive_restart");
    }

    private static boolean check_NV_query_resource(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_query_resource")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2165
        },
            "glQueryResourceNV"
        )) || reportMissing("GL", "GL_NV_query_resource");
    }

    private static boolean check_NV_query_resource_tag(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_query_resource_tag")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2166, 2167, 2168
        },
            "glGenQueryResourceTagNV", "glDeleteQueryResourceTagNV", "glQueryResourceTagNV"
        )) || reportMissing("GL", "GL_NV_query_resource_tag");
    }

    private static boolean check_NV_sample_locations(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_sample_locations")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2169, 2170, 2171
        },
            "glFramebufferSampleLocationsfvNV", "glNamedFramebufferSampleLocationsfvNV", "glResolveDepthValuesNV"
        )) || reportMissing("GL", "GL_NV_sample_locations");
    }

    private static boolean check_NV_scissor_exclusive(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_scissor_exclusive")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2172, 2173
        },
            "glScissorExclusiveArrayvNV", "glScissorExclusiveNV"
        )) || reportMissing("GL", "GL_NV_scissor_exclusive");
    }

    private static boolean check_NV_shader_buffer_load(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_shader_buffer_load")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2174, 2175, 2176, 2177, 2178, 2179, 2180, 2181, 2182, 2183, 2184, 1079, 2185, 2186
        },
            "glMakeBufferResidentNV", "glMakeBufferNonResidentNV", "glIsBufferResidentNV", "glMakeNamedBufferResidentNV", "glMakeNamedBufferNonResidentNV",
            "glIsNamedBufferResidentNV", "glGetBufferParameterui64vNV", "glGetNamedBufferParameterui64vNV", "glGetIntegerui64vNV", "glUniformui64NV",
            "glUniformui64vNV", "glGetUniformui64vNV", "glProgramUniformui64NV", "glProgramUniformui64vNV"
        )) || reportMissing("GL", "GL_NV_shader_buffer_load");
    }

    private static boolean check_NV_shading_rate_image(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_shading_rate_image")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2187, 2188, 2189, 2190, 2191, 2192, 2193
        },
            "glBindShadingRateImageNV", "glShadingRateImagePaletteNV", "glGetShadingRateImagePaletteNV", "glShadingRateImageBarrierNV",
            "glShadingRateSampleOrderNV", "glShadingRateSampleOrderCustomNV", "glGetShadingRateSampleLocationivNV"
        )) || reportMissing("GL", "GL_NV_shading_rate_image");
    }

    private static boolean check_NV_texture_barrier(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_texture_barrier")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2194
        },
            "glTextureBarrierNV"
        )) || reportMissing("GL", "GL_NV_texture_barrier");
    }

    private static boolean check_NV_texture_multisample(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_texture_multisample")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2195, 2196, 2197, 2198, 2199, 2200
        },
            "glTexImage2DMultisampleCoverageNV", "glTexImage3DMultisampleCoverageNV", "glTextureImage2DMultisampleNV", "glTextureImage3DMultisampleNV",
            "glTextureImage2DMultisampleCoverageNV", "glTextureImage3DMultisampleCoverageNV"
        )) || reportMissing("GL", "GL_NV_texture_multisample");
    }

    private static boolean check_NV_timeline_semaphore(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_timeline_semaphore")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2201, 2202, 2203
        },
            "glCreateSemaphoresNV", "glSemaphoreParameterivNV", "glGetSemaphoreParameterivNV"
        )) || reportMissing("GL", "GL_NV_timeline_semaphore");
    }

    private static boolean check_NV_transform_feedback(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_transform_feedback")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2204, 2205, 2206, 2207, 2208, 2209, 2210, 2211, 2212, 2213, 2214, 2215
        },
            "glBeginTransformFeedbackNV", "glEndTransformFeedbackNV", "glTransformFeedbackAttribsNV", "glBindBufferRangeNV", "glBindBufferOffsetNV",
            "glBindBufferBaseNV", "glTransformFeedbackVaryingsNV", "glActiveVaryingNV", "glGetVaryingLocationNV", "glGetActiveVaryingNV",
            "glGetTransformFeedbackVaryingNV", "glTransformFeedbackStreamAttribsNV"
        )) || reportMissing("GL", "GL_NV_transform_feedback");
    }

    private static boolean check_NV_transform_feedback2(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_transform_feedback2")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2216, 2217, 2218, 2219, 2220, 2221, 2222
        },
            "glBindTransformFeedbackNV", "glDeleteTransformFeedbacksNV", "glGenTransformFeedbacksNV", "glIsTransformFeedbackNV", "glPauseTransformFeedbackNV",
            "glResumeTransformFeedbackNV", "glDrawTransformFeedbackNV"
        )) || reportMissing("GL", "GL_NV_transform_feedback2");
    }

    private static boolean check_NV_vertex_array_range(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_vertex_array_range")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2223, 2224
        },
            "glVertexArrayRangeNV", "glFlushVertexArrayRangeNV"
        )) || reportMissing("GL", "GL_NV_vertex_array_range");
    }

    private static boolean check_NV_vertex_attrib_integer_64bit(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_vertex_attrib_integer_64bit")) {
            return false;
        }

        int flag0 = ext.contains("GL_NV_vertex_buffer_unified_memory") ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            2225, 2226, 2227, 2228, 2229, 2230, 2231, 2232, 2233, 2234, 2235, 2236, 2237, 2238, 2239, 2240, 2241, 2242, flag0 + 2243
        },
            "glVertexAttribL1i64NV", "glVertexAttribL2i64NV", "glVertexAttribL3i64NV", "glVertexAttribL4i64NV", "glVertexAttribL1i64vNV",
            "glVertexAttribL2i64vNV", "glVertexAttribL3i64vNV", "glVertexAttribL4i64vNV", "glVertexAttribL1ui64NV", "glVertexAttribL2ui64NV",
            "glVertexAttribL3ui64NV", "glVertexAttribL4ui64NV", "glVertexAttribL1ui64vNV", "glVertexAttribL2ui64vNV", "glVertexAttribL3ui64vNV",
            "glVertexAttribL4ui64vNV", "glGetVertexAttribLi64vNV", "glGetVertexAttribLui64vNV", "glVertexAttribLFormatNV"
        )) || reportMissing("GL", "GL_NV_vertex_attrib_integer_64bit");
    }

    private static boolean check_NV_vertex_buffer_unified_memory(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_vertex_buffer_unified_memory")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2244, 2245, 2246, 2247, 2248, 2249, 2250, 2251, 2252, 2253, 2254, 2255
        },
            "glBufferAddressRangeNV", "glVertexFormatNV", "glNormalFormatNV", "glColorFormatNV", "glIndexFormatNV", "glTexCoordFormatNV", "glEdgeFlagFormatNV",
            "glSecondaryColorFormatNV", "glFogCoordFormatNV", "glVertexAttribFormatNV", "glVertexAttribIFormatNV", "glGetIntegerui64i_vNV"
        )) || reportMissing("GL", "GL_NV_vertex_buffer_unified_memory");
    }

    private static boolean check_NV_viewport_swizzle(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NV_viewport_swizzle")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2256
        },
            "glViewportSwizzleNV"
        )) || reportMissing("GL", "GL_NV_viewport_swizzle");
    }

    private static boolean check_NVX_conditional_render(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NVX_conditional_render")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2257, 2258
        },
            "glBeginConditionalRenderNVX", "glEndConditionalRenderNVX"
        )) || reportMissing("GL", "GL_NVX_conditional_render");
    }

    private static boolean check_NVX_gpu_multicast2(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NVX_gpu_multicast2")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2259, 2260, 2261, 2262, 2263, 2264
        },
            "glAsyncCopyImageSubDataNVX", "glAsyncCopyBufferSubDataNVX", "glUploadGpuMaskNVX", "glMulticastViewportArrayvNVX", "glMulticastScissorArrayvNVX",
            "glMulticastViewportPositionWScaleNVX"
        )) || reportMissing("GL", "GL_NVX_gpu_multicast2");
    }

    private static boolean check_NVX_progress_fence(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_NVX_progress_fence")) {
            return false;
        }

        return (checkFunctions(provider, caps, new int[] {
            2265, 2266, 2267, 2268
        },
            "glCreateProgressFenceNVX", "glSignalSemaphoreui64NVX", "glWaitSemaphoreui64NVX", "glClientWaitSemaphoreui64NVX"
        )) || reportMissing("GL", "GL_NVX_progress_fence");
    }

    private static boolean check_OVR_multiview(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("GL_OVR_multiview")) {
            return false;
        }

        int flag0 = hasDSA(ext) ? 0 : Integer.MIN_VALUE;

        return (checkFunctions(provider, caps, new int[] {
            2269, flag0 + 2270
        },
            "glFramebufferTextureMultiviewOVR", "glNamedFramebufferTextureMultiviewOVR"
        )) || reportMissing("GL", "GL_OVR_multiview");
    }

    private static boolean hasDSA(Set<String> ext) {
        return ext.contains("GL45") || ext.contains("GL_ARB_direct_state_access") || ext.contains("GL_EXT_direct_state_access");
    }

    private static boolean ARB_framebuffer_object(Set<String> ext) { return ext.contains("OpenGL30") || ext.contains("GL_ARB_framebuffer_object"); }
    private static boolean ARB_map_buffer_range(Set<String> ext) { return ext.contains("OpenGL30") || ext.contains("GL_ARB_map_buffer_range"); }
    private static boolean ARB_vertex_array_object(Set<String> ext) { return ext.contains("OpenGL30") || ext.contains("GL_ARB_vertex_array_object"); }
    private static boolean ARB_copy_buffer(Set<String> ext) { return ext.contains("OpenGL31") || ext.contains("GL_ARB_copy_buffer"); }
    private static boolean ARB_texture_buffer_object(Set<String> ext) { return ext.contains("OpenGL31") || ext.contains("GL_ARB_texture_buffer_object"); }
    private static boolean ARB_uniform_buffer_object(Set<String> ext) { return ext.contains("OpenGL31") || ext.contains("GL_ARB_uniform_buffer_object"); }
    private static boolean ARB_instanced_arrays(Set<String> ext) { return ext.contains("OpenGL33") || ext.contains("GL_ARB_instanced_arrays"); }
    private static boolean ARB_sampler_objects(Set<String> ext) { return ext.contains("OpenGL33") || ext.contains("GL_ARB_sampler_objects"); }
    private static boolean ARB_transform_feedback2(Set<String> ext) { return ext.contains("OpenGL40") || ext.contains("GL_ARB_transform_feedback2"); }
    private static boolean ARB_vertex_attrib_64bit(Set<String> ext) { return ext.contains("OpenGL41") || ext.contains("GL_ARB_vertex_attrib_64bit"); }
    private static boolean ARB_separate_shader_objects(Set<String> ext) { return ext.contains("OpenGL41") || ext.contains("GL_ARB_separate_shader_objects"); }
    private static boolean ARB_texture_storage(Set<String> ext) { return ext.contains("OpenGL42") || ext.contains("GL_ARB_texture_storage"); }
    private static boolean ARB_texture_storage_multisample(Set<String> ext) { return ext.contains("OpenGL43") || ext.contains("GL_ARB_texture_storage_multisample"); }
    private static boolean ARB_vertex_attrib_binding(Set<String> ext) { return ext.contains("OpenGL43") || ext.contains("GL_ARB_vertex_attrib_binding"); }
    private static boolean ARB_invalidate_subdata(Set<String> ext) { return ext.contains("OpenGL43") || ext.contains("GL_ARB_invalidate_subdata"); }
    private static boolean ARB_texture_buffer_range(Set<String> ext) { return ext.contains("OpenGL43") || ext.contains("GL_ARB_texture_buffer_range"); }
    private static boolean ARB_clear_buffer_object(Set<String> ext) { return ext.contains("OpenGL43") || ext.contains("GL_ARB_clear_buffer_object"); }
    private static boolean ARB_framebuffer_no_attachments(Set<String> ext) { return ext.contains("OpenGL43") || ext.contains("GL_ARB_framebuffer_no_attachments"); }
    private static boolean ARB_buffer_storage(Set<String> ext) { return ext.contains("OpenGL44") || ext.contains("GL_ARB_buffer_storage"); }
    private static boolean ARB_clear_texture(Set<String> ext) { return ext.contains("OpenGL44") || ext.contains("GL_ARB_clear_texture"); }
    private static boolean ARB_multi_bind(Set<String> ext) { return ext.contains("OpenGL44") || ext.contains("GL_ARB_multi_bind"); }
    private static boolean ARB_query_buffer_object(Set<String> ext) { return ext.contains("OpenGL44") || ext.contains("GL_ARB_query_buffer_object"); }

}
