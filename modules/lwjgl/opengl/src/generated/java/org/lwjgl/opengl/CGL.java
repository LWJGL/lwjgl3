/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class CGL {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMPrefix("CGL")
    public interface Binding {
        @FFMPointer long GetCurrentContext();
        int SetCurrentContext(@FFMNullable @FFMPointer long context);
        @FFMPointer long GetShareGroup(@FFMPointer long ctx);
        int ChoosePixelFormat(@FFMPointer long attribs, @FFMPointer long pix, @FFMPointer long npix);
        int DestroyPixelFormat(@FFMPointer long pix);
        int DescribePixelFormat(@FFMPointer long pix, int pix_num, @FFMUnsigned int attrib, @FFMPointer long value);
        void ReleasePixelFormat(@FFMPointer long pix);
        @FFMPointer long RetainPixelFormat(@FFMPointer long pix);
        int GetPixelFormatRetainCount(@FFMPointer long pix);
        int QueryRendererInfo(@FFMUnsigned int display_mask, @FFMPointer long rend, @FFMPointer long nrend);
        int DestroyRendererInfo(@FFMPointer long rend);
        int DescribeRenderer(@FFMPointer long rend, int rend_num, @FFMUnsigned int prop, @FFMPointer long value);
        int CreateContext(@FFMPointer long pix, @FFMNullable @FFMPointer long share, @FFMPointer long ctx);
        int DestroyContext(@FFMPointer long ctx);
        int CopyContext(@FFMPointer long src, @FFMPointer long dst, @FFMUnsigned int mask);
        @FFMPointer long RetainContext(@FFMPointer long ctx);
        void ReleaseContext(@FFMPointer long ctx);
        int GetContextRetainCount(@FFMPointer long ctx);
        @FFMPointer long GetPixelFormat(@FFMPointer long ctx);
        int CreatePBuffer(int width, int height, @FFMUnsigned int target, @FFMUnsigned int internalFormat, int max_level, @FFMPointer long pbuffer);
        int DestroyPBuffer(@FFMPointer long pbuffer);
        int DescribePBuffer(@FFMPointer long obj, @FFMPointer long width, @FFMPointer long height, @FFMPointer long target, @FFMPointer long internalFormat, @FFMPointer long mipmap);
        int TexImagePBuffer(@FFMPointer long ctx, @FFMPointer long pbuffer, @FFMUnsigned int source);
        @FFMPointer long RetainPBuffer(@FFMPointer long pbuffer);
        void ReleasePBuffer(@FFMPointer long pbuffer);
        int GetPBufferRetainCount(@FFMPointer long pbuffer);
        int SetOffScreen(@FFMPointer long ctx, int width, int height, int rowbytes, @FFMPointer long baseaddr);
        int GetOffScreen(@FFMPointer long ctx, @FFMPointer long width, @FFMPointer long height, @FFMPointer long rowbytes, @FFMPointer long baseaddr);
        int SetFullScreen(@FFMPointer long ctx);
        int SetFullScreenOnDisplay(@FFMPointer long ctx, @FFMUnsigned int display_mask);
        int SetPBuffer(@FFMPointer long ctx, @FFMPointer long pbuffer, @FFMUnsigned int face, int level, int screen);
        int GetPBuffer(@FFMPointer long ctx, @FFMPointer long pbuffer, @FFMPointer long face, @FFMPointer long level, @FFMPointer long screen);
        int ClearDrawable(@FFMPointer long ctx);
        int FlushDrawable(@FFMPointer long ctx);
        int Enable(@FFMPointer long ctx, @FFMUnsigned int pname);
        int Disable(@FFMPointer long ctx, @FFMUnsigned int pname);
        int IsEnabled(@FFMPointer long ctx, @FFMUnsigned int pname, @FFMPointer long enable);
        int SetParameter(@FFMPointer long ctx, @FFMUnsigned int pname, @FFMPointer long params);
        int GetParameter(@FFMPointer long ctx, @FFMUnsigned int pname, @FFMPointer long params);
        int SetVirtualScreen(@FFMPointer long ctx, int screen);
        int GetVirtualScreen(@FFMPointer long ctx, @FFMPointer long screen);
        int UpdateContext(@FFMPointer long ctx);
        int SetGlobalOption(@FFMUnsigned int pname, @FFMPointer long params);
        int GetGlobalOption(@FFMUnsigned int pname, @FFMPointer long params);
        int LockContext(@FFMPointer long context);
        int UnlockContext(@FFMPointer long context);
        void GetVersion(@FFMPointer long majorvers, @FFMPointer long minorvers);
        @FFMPointer long ErrorString(@FFMUnsigned int error);
    }

    public static final int
        kCGLPFAAllRenderers                       = 1,
        kCGLPFATripleBuffer                       = 3,
        kCGLPFADoubleBuffer                       = 5,
        kCGLPFAStereo                             = 6,
        kCGLPFAColorSize                          = 8,
        kCGLPFAAlphaSize                          = 11,
        kCGLPFADepthSize                          = 12,
        kCGLPFAStencilSize                        = 13,
        kCGLPFAMinimumPolicy                      = 51,
        kCGLPFAMaximumPolicy                      = 52,
        kCGLPFASampleBuffers                      = 55,
        kCGLPFASamples                            = 56,
        kCGLPFAColorFloat                         = 58,
        kCGLPFAMultisample                        = 59,
        kCGLPFASupersample                        = 60,
        kCGLPFASampleAlpha                        = 61,
        kCGLPFARendererID                         = 70,
        kCGLPFASingleRenderer                     = 71,
        kCGLPFANoRecovery                         = 72,
        kCGLPFAAccelerated                        = 73,
        kCGLPFAClosestPolicy                      = 74,
        kCGLPFABackingStore                       = 76,
        kCGLPFABackingVolatile                    = 77,
        kCGLPFADisplayMask                        = 84,
        kCGLPFAAllowOfflineRenderers              = 96,
        kCGLPFAAcceleratedCompute                 = 97,
        kCGLPFAOpenGLProfile                      = 99,
        kCGLPFASupportsAutomaticGraphicsSwitching = 101,
        kCGLPFAVirtualScreenCount                 = 128,
        kCGLPFAAuxBuffers                         = 7,
        kCGLPFAAccumSize                          = 14,
        kCGLPFAOffScreen                          = 53,
        kCGLPFAAuxDepthStencil                    = 57,
        kCGLPFAWindow                             = 80,
        kCGLPFACompliant                          = 83,
        kCGLPFAPBuffer                            = 90,
        kCGLPFARemotePBuffer                      = 91,
        kCGLPFARobust                             = 75,
        kCGLPFAMPSafe                             = 78,
        kCGLPFAMultiScreen                        = 81,
        kCGLPFAFullScreen                         = 54;

    public static final int
        kCGLRPOffScreen              = 53,
        kCGLRPRendererID             = 70,
        kCGLRPAccelerated            = 73,
        kCGLRPBackingStore           = 76,
        kCGLRPWindow                 = 80,
        kCGLRPCompliant              = 83,
        kCGLRPDisplayMask            = 84,
        kCGLRPBufferModes            = 100,
        kCGLRPColorModes             = 103,
        kCGLRPAccumModes             = 104,
        kCGLRPDepthModes             = 105,
        kCGLRPStencilModes           = 106,
        kCGLRPMaxAuxBuffers          = 107,
        kCGLRPMaxSampleBuffers       = 108,
        kCGLRPMaxSamples             = 109,
        kCGLRPSampleModes            = 110,
        kCGLRPSampleAlpha            = 111,
        kCGLRPVideoMemory            = 120,
        kCGLRPTextureMemory          = 121,
        kCGLRPGPUVertProcCapable     = 122,
        kCGLRPGPUFragProcCapable     = 123,
        kCGLRPRendererCount          = 128,
        kCGLRPOnline                 = 129,
        kCGLRPAcceleratedCompute     = 130,
        kCGLRPVideoMemoryMegabytes   = 131,
        kCGLRPTextureMemoryMegabytes = 132,
        kCGLRPRobust                 = 75,
        kCGLRPMPSafe                 = 78,
        kCGLRPMultiScreen            = 81,
        kCGLRPFullScreen             = 54;

    public static final int
        kCGLCESwapRectangle           = 201,
        kCGLCESwapLimit               = 203,
        kCGLCERasterization           = 221,
        kCGLCEStateValidation         = 301,
        kCGLCESurfaceBackingSize      = 305,
        kCGLCEDisplayListOptimization = 307,
        kCGLCEMPEngine                = 313;

    public static final int
        kCGLCPSwapRectangle          = 200,
        kCGLCPSwapInterval           = 222,
        kCGLCPDispatchTableSize      = 224,
        kCGLCPClientStorage          = 226,
        kCGLCPSurfaceTexture         = 228,
        kCGLCPSurfaceOrder           = 235,
        kCGLCPSurfaceOpacity         = 236,
        kCGLCPSurfaceBackingSize     = 304,
        kCGLCPSurfaceSurfaceVolatile = 306,
        kCGLCPReclaimResources       = 308,
        kCGLCPCurrentRendererID      = 309,
        kCGLCPGPUVertexProcessing    = 310,
        kCGLCPGPUFragmentProcessing  = 311,
        kCGLCPHasDrawable            = 314,
        kCGLCPMPSwapsInFlight        = 315;

    public static final int
        kCGLGOFormatCacheSize  = 501,
        kCGLGOClearFormatCache = 502,
        kCGLGORetainRenderers  = 503,
        kCGLGOResetLibrary     = 504,
        kCGLGOUseErrorHandler  = 505,
        kCGLGOUseBuildCache    = 506;

    public static final int
        kCGLOGLPVersion_Legacy   = 0x1000,
        kCGLOGLPVersion_3_2_Core = 0x3200;

    public static final int
        kCGLNoError         = 0,
        kCGLBadAttribute    = 10000,
        kCGLBadProperty     = 10001,
        kCGLBadPixelFormat  = 10002,
        kCGLBadRendererInfo = 10003,
        kCGLBadContext      = 10004,
        kCGLBadDrawable     = 10005,
        kCGLBadDisplay      = 10006,
        kCGLBadState        = 10007,
        kCGLBadValue        = 10008,
        kCGLBadMatch        = 10009,
        kCGLBadEnumeration  = 10010,
        kCGLBadOffScreen    = 10011,
        kCGLBadFullScreen   = 10012,
        kCGLBadWindow       = 10013,
        kCGLBadAddress      = 10014,
        kCGLBadCodeModule   = 10015,
        kCGLBadAlloc        = 10016,
        kCGLBadConnection   = 10017;

    public static final int
        kCGLMonoscopicBit   = 0x1,
        kCGLStereoscopicBit = 0x2,
        kCGLSingleBufferBit = 0x4,
        kCGLDoubleBufferBit = 0x8,
        kCGLTripleBufferBit = 0x10;

    public static final int
        kCGL0Bit   = 0x1,
        kCGL1Bit   = 0x2,
        kCGL2Bit   = 0x4,
        kCGL3Bit   = 0x8,
        kCGL4Bit   = 0x10,
        kCGL5Bit   = 0x20,
        kCGL6Bit   = 0x40,
        kCGL8Bit   = 0x80,
        kCGL10Bit  = 0x100,
        kCGL12Bit  = 0x200,
        kCGL16Bit  = 0x400,
        kCGL24Bit  = 0x800,
        kCGL32Bit  = 0x1000,
        kCGL48Bit  = 0x2000,
        kCGL64Bit  = 0x4000,
        kCGL96Bit  = 0x8000,
        kCGL128Bit = 0x10000;

    public static final int
        kCGLRGB444Bit       = 0x40,
        kCGLARGB4444Bit     = 0x80,
        kCGLRGB444A8Bit     = 0x100,
        kCGLRGB555Bit       = 0x200,
        kCGLARGB1555Bit     = 0x400,
        kCGLRGB555A8Bit     = 0x800,
        kCGLRGB565Bit       = 0x1000,
        kCGLRGB565A8Bit     = 0x2000,
        kCGLRGB888Bit       = 0x4000,
        kCGLARGB8888Bit     = 0x8000,
        kCGLRGB888A8Bit     = 0x10000,
        kCGLRGB101010Bit    = 0x20000,
        kCGLARGB2101010Bit  = 0x40000,
        kCGLRGB101010_A8Bit = 0x80000,
        kCGLRGB121212Bit    = 0x100000,
        kCGLARGB12121212Bit = 0x200000,
        kCGLRGB161616Bit    = 0x400000,
        kCGLRGBA16161616Bit = 0x800000,
        kCGLRGBFloat64Bit   = 0x1000000,
        kCGLRGBAFloat64Bit  = 0x2000000,
        kCGLRGBFloat128Bit  = 0x4000000,
        kCGLRGBAFloat128Bit = 0x8000000,
        kCGLRGBFloat256Bit  = 0x10000000,
        kCGLRGBAFloat256Bit = 0x20000000;

    public static final int
        kCGLSupersampleBit = 0x1,
        kCGLMultisampleBit = 0x2;

    protected CGL() {
        throw new UnsupportedOperationException();
    }

    // --- [ CGLGetCurrentContext ] ---

    /** {@code CGLContextObj CGLGetCurrentContext(void)} */
    public static @NativeType("CGLContextObj") long CGLGetCurrentContext() {
        return $.GetCurrentContext();
    }

    // --- [ CGLSetCurrentContext ] ---

    /** {@code CGLError CGLSetCurrentContext(CGLContextObj context)} */
    public static @NativeType("CGLError") int CGLSetCurrentContext(@NativeType("CGLContextObj") long context) {
        return $.SetCurrentContext(context);
    }

    // --- [ CGLGetShareGroup ] ---

    /** {@code CGLShareGroupObj CGLGetShareGroup(CGLContextObj ctx)} */
    public static @NativeType("CGLShareGroupObj") long CGLGetShareGroup(@NativeType("CGLContextObj") long ctx) {
        return $.GetShareGroup(ctx);
    }

    // --- [ CGLChoosePixelFormat ] ---

    /** {@code CGLError CGLChoosePixelFormat(CGLPixelFormatAttribute const * attribs, CGLPixelFormatObj * pix, GLint * npix)} */
    public static @NativeType("CGLError") int CGLChoosePixelFormat(@NativeType("CGLPixelFormatAttribute const *") IntBuffer attribs, @NativeType("CGLPixelFormatObj *") PointerBuffer pix, @NativeType("GLint *") IntBuffer npix) {
        if (CHECKS) {
            checkNT(attribs);
            check(pix, 1);
            check(npix, 1);
        }
        return $.ChoosePixelFormat(memAddress(attribs), memAddress(pix), memAddress(npix));
    }

    // --- [ CGLDestroyPixelFormat ] ---

    /** {@code CGLError CGLDestroyPixelFormat(CGLPixelFormatObj pix)} */
    public static @NativeType("CGLError") int CGLDestroyPixelFormat(@NativeType("CGLPixelFormatObj") long pix) {
        return $.DestroyPixelFormat(pix);
    }

    // --- [ CGLDescribePixelFormat ] ---

    /** {@code CGLError CGLDescribePixelFormat(CGLPixelFormatObj pix, GLint pix_num, CGLPixelFormatAttribute attrib, GLint * value)} */
    public static @NativeType("CGLError") int CGLDescribePixelFormat(@NativeType("CGLPixelFormatObj") long pix, @NativeType("GLint") int pix_num, @NativeType("CGLPixelFormatAttribute") int attrib, @NativeType("GLint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.DescribePixelFormat(pix, pix_num, attrib, memAddress(value));
    }

    // --- [ CGLReleasePixelFormat ] ---

    /** {@code void CGLReleasePixelFormat(CGLPixelFormatObj pix)} */
    public static void CGLReleasePixelFormat(@NativeType("CGLPixelFormatObj") long pix) {
        $.ReleasePixelFormat(pix);
    }

    // --- [ CGLRetainPixelFormat ] ---

    /** {@code CGLPixelFormatObj CGLRetainPixelFormat(CGLPixelFormatObj pix)} */
    public static @NativeType("CGLPixelFormatObj") long CGLRetainPixelFormat(@NativeType("CGLPixelFormatObj") long pix) {
        return $.RetainPixelFormat(pix);
    }

    // --- [ CGLGetPixelFormatRetainCount ] ---

    /** {@code GLuint CGLGetPixelFormatRetainCount(CGLPixelFormatObj pix)} */
    public static @NativeType("GLuint") int CGLGetPixelFormatRetainCount(@NativeType("CGLPixelFormatObj") long pix) {
        return $.GetPixelFormatRetainCount(pix);
    }

    // --- [ CGLQueryRendererInfo ] ---

    /** {@code CGLError CGLQueryRendererInfo(GLuint display_mask, CGLRendererInfoObj * rend, GLint * nrend)} */
    public static @NativeType("CGLError") int CGLQueryRendererInfo(@NativeType("GLuint") int display_mask, @NativeType("CGLRendererInfoObj *") PointerBuffer rend, @NativeType("GLint *") IntBuffer nrend) {
        if (CHECKS) {
            check(rend, 1);
            check(nrend, 1);
        }
        return $.QueryRendererInfo(display_mask, memAddress(rend), memAddress(nrend));
    }

    // --- [ CGLDestroyRendererInfo ] ---

    /** {@code CGLError CGLDestroyRendererInfo(CGLRendererInfoObj rend)} */
    public static @NativeType("CGLError") int CGLDestroyRendererInfo(@NativeType("CGLRendererInfoObj") long rend) {
        return $.DestroyRendererInfo(rend);
    }

    // --- [ CGLDescribeRenderer ] ---

    /** {@code CGLError CGLDescribeRenderer(CGLRendererInfoObj rend, GLint rend_num, CGLRendererProperty prop, GLint * value)} */
    public static @NativeType("CGLError") int CGLDescribeRenderer(@NativeType("CGLRendererInfoObj") long rend, @NativeType("GLint") int rend_num, @NativeType("CGLRendererProperty") int prop, @NativeType("GLint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.DescribeRenderer(rend, rend_num, prop, memAddress(value));
    }

    // --- [ CGLCreateContext ] ---

    /** {@code CGLError CGLCreateContext(CGLPixelFormatObj pix, CGLContextObj share, CGLContextObj * ctx)} */
    public static @NativeType("CGLError") int CGLCreateContext(@NativeType("CGLPixelFormatObj") long pix, @NativeType("CGLContextObj") long share, @NativeType("CGLContextObj *") PointerBuffer ctx) {
        if (CHECKS) {
            check(ctx, 1);
        }
        return $.CreateContext(pix, share, memAddress(ctx));
    }

    // --- [ CGLDestroyContext ] ---

    /** {@code CGLError CGLDestroyContext(CGLContextObj ctx)} */
    public static @NativeType("CGLError") int CGLDestroyContext(@NativeType("CGLContextObj") long ctx) {
        return $.DestroyContext(ctx);
    }

    // --- [ CGLCopyContext ] ---

    /** {@code CGLError CGLCopyContext(CGLContextObj src, CGLContextObj dst, GLbitfield mask)} */
    public static @NativeType("CGLError") int CGLCopyContext(@NativeType("CGLContextObj") long src, @NativeType("CGLContextObj") long dst, @NativeType("GLbitfield") int mask) {
        return $.CopyContext(src, dst, mask);
    }

    // --- [ CGLRetainContext ] ---

    /** {@code CGLContextObj CGLRetainContext(CGLContextObj ctx)} */
    public static @NativeType("CGLContextObj") long CGLRetainContext(@NativeType("CGLContextObj") long ctx) {
        return $.RetainContext(ctx);
    }

    // --- [ CGLReleaseContext ] ---

    /** {@code void CGLReleaseContext(CGLContextObj ctx)} */
    public static void CGLReleaseContext(@NativeType("CGLContextObj") long ctx) {
        $.ReleaseContext(ctx);
    }

    // --- [ CGLGetContextRetainCount ] ---

    /** {@code GLuint CGLGetContextRetainCount(CGLContextObj ctx)} */
    public static @NativeType("GLuint") int CGLGetContextRetainCount(@NativeType("CGLContextObj") long ctx) {
        return $.GetContextRetainCount(ctx);
    }

    // --- [ CGLGetPixelFormat ] ---

    /** {@code CGLPixelFormatObj CGLGetPixelFormat(CGLContextObj ctx)} */
    public static @NativeType("CGLPixelFormatObj") long CGLGetPixelFormat(@NativeType("CGLContextObj") long ctx) {
        return $.GetPixelFormat(ctx);
    }

    // --- [ CGLCreatePBuffer ] ---

    /** {@code CGLError CGLCreatePBuffer(GLsizei width, GLsizei height, GLenum target, GLenum internalFormat, GLint max_level, CGLPBufferObj * pbuffer)} */
    public static @NativeType("CGLError") int CGLCreatePBuffer(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int target, @NativeType("GLenum") int internalFormat, @NativeType("GLint") int max_level, @NativeType("CGLPBufferObj *") PointerBuffer pbuffer) {
        if (CHECKS) {
            check(pbuffer, 1);
        }
        return $.CreatePBuffer(width, height, target, internalFormat, max_level, memAddress(pbuffer));
    }

    // --- [ CGLDestroyPBuffer ] ---

    /** {@code CGLError CGLDestroyPBuffer(CGLPBufferObj pbuffer)} */
    public static @NativeType("CGLError") int CGLDestroyPBuffer(@NativeType("CGLPBufferObj") long pbuffer) {
        return $.DestroyPBuffer(pbuffer);
    }

    // --- [ CGLDescribePBuffer ] ---

    /** {@code CGLError CGLDescribePBuffer(CGLPBufferObj obj, GLsizei * width, GLsizei * height, GLenum * target, GLenum * internalFormat, GLint * mipmap)} */
    public static @NativeType("CGLError") int CGLDescribePBuffer(@NativeType("CGLPBufferObj") long obj, @NativeType("GLsizei *") IntBuffer width, @NativeType("GLsizei *") IntBuffer height, @NativeType("GLenum *") IntBuffer target, @NativeType("GLenum *") IntBuffer internalFormat, @NativeType("GLint *") IntBuffer mipmap) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
            check(target, 1);
            check(internalFormat, 1);
            check(mipmap, 1);
        }
        return $.DescribePBuffer(obj, memAddress(width), memAddress(height), memAddress(target), memAddress(internalFormat), memAddress(mipmap));
    }

    // --- [ CGLTexImagePBuffer ] ---

    /** {@code CGLError CGLTexImagePBuffer(CGLContextObj ctx, CGLPBufferObj pbuffer, GLenum source)} */
    public static @NativeType("CGLError") int CGLTexImagePBuffer(@NativeType("CGLContextObj") long ctx, @NativeType("CGLPBufferObj") long pbuffer, @NativeType("GLenum") int source) {
        return $.TexImagePBuffer(ctx, pbuffer, source);
    }

    // --- [ CGLRetainPBuffer ] ---

    /** {@code CGLPBufferObj CGLRetainPBuffer(CGLPBufferObj pbuffer)} */
    public static @NativeType("CGLPBufferObj") long CGLRetainPBuffer(@NativeType("CGLPBufferObj") long pbuffer) {
        return $.RetainPBuffer(pbuffer);
    }

    // --- [ CGLReleasePBuffer ] ---

    /** {@code void CGLReleasePBuffer(CGLPBufferObj pbuffer)} */
    public static void CGLReleasePBuffer(@NativeType("CGLPBufferObj") long pbuffer) {
        $.ReleasePBuffer(pbuffer);
    }

    // --- [ CGLGetPBufferRetainCount ] ---

    /** {@code GLuint CGLGetPBufferRetainCount(CGLPBufferObj pbuffer)} */
    public static @NativeType("GLuint") int CGLGetPBufferRetainCount(@NativeType("CGLPBufferObj") long pbuffer) {
        return $.GetPBufferRetainCount(pbuffer);
    }

    // --- [ CGLSetOffScreen ] ---

    /** {@code CGLError CGLSetOffScreen(CGLContextObj ctx, GLsizei width, GLsizei height, GLint rowbytes, void * baseaddr)} */
    public static @NativeType("CGLError") int CGLSetOffScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int rowbytes, @NativeType("void *") ByteBuffer baseaddr) {
        if (CHECKS) {
            check(baseaddr, rowbytes * height);
        }
        return $.SetOffScreen(ctx, width, height, rowbytes, memAddress(baseaddr));
    }

    // --- [ CGLGetOffScreen ] ---

    /** {@code CGLError CGLGetOffScreen(CGLContextObj ctx, GLsizei * width, GLsizei * height, GLint * rowbytes, void ** baseaddr)} */
    public static @NativeType("CGLError") int CGLGetOffScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLsizei *") IntBuffer width, @NativeType("GLsizei *") IntBuffer height, @NativeType("GLint *") IntBuffer rowbytes, @NativeType("void **") PointerBuffer baseaddr) {
        if (CHECKS) {
            check(width, 1);
            check(height, 1);
            check(rowbytes, 1);
            check(baseaddr, 1);
        }
        return $.GetOffScreen(ctx, memAddress(width), memAddress(height), memAddress(rowbytes), memAddress(baseaddr));
    }

    // --- [ CGLSetFullScreen ] ---

    /** {@code CGLError CGLSetFullScreen(CGLContextObj ctx)} */
    public static @NativeType("CGLError") int CGLSetFullScreen(@NativeType("CGLContextObj") long ctx) {
        return $.SetFullScreen(ctx);
    }

    // --- [ CGLSetFullScreenOnDisplay ] ---

    /** {@code CGLError CGLSetFullScreenOnDisplay(CGLContextObj ctx, GLuint display_mask)} */
    public static @NativeType("CGLError") int CGLSetFullScreenOnDisplay(@NativeType("CGLContextObj") long ctx, @NativeType("GLuint") int display_mask) {
        return $.SetFullScreenOnDisplay(ctx, display_mask);
    }

    // --- [ CGLSetPBuffer ] ---

    /** {@code CGLError CGLSetPBuffer(CGLContextObj ctx, CGLPBufferObj pbuffer, GLenum face, GLint level, GLint screen)} */
    public static @NativeType("CGLError") int CGLSetPBuffer(@NativeType("CGLContextObj") long ctx, @NativeType("CGLPBufferObj") long pbuffer, @NativeType("GLenum") int face, @NativeType("GLint") int level, @NativeType("GLint") int screen) {
        return $.SetPBuffer(ctx, pbuffer, face, level, screen);
    }

    // --- [ CGLGetPBuffer ] ---

    /** {@code CGLError CGLGetPBuffer(CGLContextObj ctx, CGLPBufferObj * pbuffer, GLenum * face, GLint * level, GLint * screen)} */
    public static @NativeType("CGLError") int CGLGetPBuffer(@NativeType("CGLContextObj") long ctx, @NativeType("CGLPBufferObj *") PointerBuffer pbuffer, @NativeType("GLenum *") IntBuffer face, @NativeType("GLint *") IntBuffer level, @NativeType("GLint *") IntBuffer screen) {
        if (CHECKS) {
            check(pbuffer, 1);
            check(face, 1);
            check(level, 1);
            check(screen, 1);
        }
        return $.GetPBuffer(ctx, memAddress(pbuffer), memAddress(face), memAddress(level), memAddress(screen));
    }

    // --- [ CGLClearDrawable ] ---

    /** {@code CGLError CGLClearDrawable(CGLContextObj ctx)} */
    public static @NativeType("CGLError") int CGLClearDrawable(@NativeType("CGLContextObj") long ctx) {
        return $.ClearDrawable(ctx);
    }

    // --- [ CGLFlushDrawable ] ---

    /** {@code CGLError CGLFlushDrawable(CGLContextObj ctx)} */
    public static @NativeType("CGLError") int CGLFlushDrawable(@NativeType("CGLContextObj") long ctx) {
        return $.FlushDrawable(ctx);
    }

    // --- [ CGLEnable ] ---

    /** {@code CGLError CGLEnable(CGLContextObj ctx, CGLContextEnable pname)} */
    public static @NativeType("CGLError") int CGLEnable(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextEnable") int pname) {
        return $.Enable(ctx, pname);
    }

    // --- [ CGLDisable ] ---

    /** {@code CGLError CGLDisable(CGLContextObj ctx, CGLContextEnable pname)} */
    public static @NativeType("CGLError") int CGLDisable(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextEnable") int pname) {
        return $.Disable(ctx, pname);
    }

    // --- [ CGLIsEnabled ] ---

    /** {@code CGLError CGLIsEnabled(CGLContextObj ctx, CGLContextEnable pname, GLint * enable)} */
    public static @NativeType("CGLError") int CGLIsEnabled(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextEnable") int pname, @NativeType("GLint *") IntBuffer enable) {
        if (CHECKS) {
            check(enable, 1);
        }
        return $.IsEnabled(ctx, pname, memAddress(enable));
    }

    // --- [ CGLSetParameter ] ---

    /** {@code CGLError CGLSetParameter(CGLContextObj ctx, CGLContextParameter pname, GLint const * params)} */
    public static @NativeType("CGLError") int CGLSetParameter(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextParameter") int pname, @NativeType("GLint const *") IntBuffer params) {
        if (CHECKS) {
            check(params, 1);
        }
        return $.SetParameter(ctx, pname, memAddress(params));
    }

    /** {@code CGLError CGLSetParameter(CGLContextObj ctx, CGLContextParameter pname, GLint const * params)} */
    public static @NativeType("CGLError") int CGLSetParameter(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextParameter") int pname, @NativeType("GLint const *") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.ints(param);
            return $.SetParameter(ctx, pname, memAddress(params));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ CGLGetParameter ] ---

    /** {@code CGLError CGLGetParameter(CGLContextObj ctx, CGLContextParameter pname, GLint * params)} */
    public static @NativeType("CGLError") int CGLGetParameter(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextParameter") int pname, @NativeType("GLint *") IntBuffer params) {
        if (CHECKS) {
            check(params, 1);
        }
        return $.GetParameter(ctx, pname, memAddress(params));
    }

    // --- [ CGLSetVirtualScreen ] ---

    /** {@code CGLError CGLSetVirtualScreen(CGLContextObj ctx, GLint screen)} */
    public static @NativeType("CGLError") int CGLSetVirtualScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLint") int screen) {
        return $.SetVirtualScreen(ctx, screen);
    }

    // --- [ CGLGetVirtualScreen ] ---

    /** {@code CGLError CGLGetVirtualScreen(CGLContextObj ctx, GLint * screen)} */
    public static @NativeType("CGLError") int CGLGetVirtualScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLint *") IntBuffer screen) {
        if (CHECKS) {
            check(screen, 1);
        }
        return $.GetVirtualScreen(ctx, memAddress(screen));
    }

    // --- [ CGLUpdateContext ] ---

    /** {@code CGLError CGLUpdateContext(CGLContextObj ctx)} */
    public static @NativeType("CGLError") int CGLUpdateContext(@NativeType("CGLContextObj") long ctx) {
        return $.UpdateContext(ctx);
    }

    // --- [ CGLSetGlobalOption ] ---

    /** {@code CGLError CGLSetGlobalOption(CGLGlobalOption pname, GLint const * params)} */
    public static @NativeType("CGLError") int CGLSetGlobalOption(@NativeType("CGLGlobalOption") int pname, @NativeType("GLint const *") IntBuffer params) {
        if (CHECKS) {
            check(params, 1);
        }
        return $.SetGlobalOption(pname, memAddress(params));
    }

    /** {@code CGLError CGLSetGlobalOption(CGLGlobalOption pname, GLint const * params)} */
    public static @NativeType("CGLError") int CGLSetGlobalOption(@NativeType("CGLGlobalOption") int pname, @NativeType("GLint const *") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.ints(param);
            return $.SetGlobalOption(pname, memAddress(params));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ CGLGetGlobalOption ] ---

    /** {@code CGLError CGLGetGlobalOption(CGLGlobalOption pname, GLint * params)} */
    public static @NativeType("CGLError") int CGLGetGlobalOption(@NativeType("CGLGlobalOption") int pname, @NativeType("GLint *") IntBuffer params) {
        if (CHECKS) {
            check(params, 1);
        }
        return $.GetGlobalOption(pname, memAddress(params));
    }

    // --- [ CGLLockContext ] ---

    /** {@code CGLError CGLLockContext(CGLContextObj context)} */
    public static @NativeType("CGLError") int CGLLockContext(@NativeType("CGLContextObj") long context) {
        return $.LockContext(context);
    }

    // --- [ CGLUnlockContext ] ---

    /** {@code CGLError CGLUnlockContext(CGLContextObj context)} */
    public static @NativeType("CGLError") int CGLUnlockContext(@NativeType("CGLContextObj") long context) {
        return $.UnlockContext(context);
    }

    // --- [ CGLGetVersion ] ---

    /** {@code void CGLGetVersion(GLint * majorvers, GLint * minorvers)} */
    public static void CGLGetVersion(@NativeType("GLint *") IntBuffer majorvers, @NativeType("GLint *") IntBuffer minorvers) {
        if (CHECKS) {
            check(majorvers, 1);
            check(minorvers, 1);
        }
        $.GetVersion(memAddress(majorvers), memAddress(minorvers));
    }

    // --- [ CGLErrorString ] ---

    /** {@code char const * CGLErrorString(CGLError error)} */
    public static @Nullable @NativeType("char const *") String CGLErrorString(@NativeType("CGLError") int error) {
        var __result = $.ErrorString(error);
        return memASCIISafe(__result);
    }

}