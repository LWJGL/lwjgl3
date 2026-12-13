/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.linux.drm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.JNI.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

public class LinuxDRM {

    private static final SharedLibrary CORE_LINUX_DRM = Library.loadNative(LinuxDRM.class, "org.lwjgl", Configuration.DRM_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("drm")));

    /** Contains the function pointers loaded from the core_linux_drm {@link SharedLibrary}. */
    public static final class Functions {

        private Functions() {}

        /** Function address. */
        public static final long
            drmIoctl                      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmIoctl"),
            drmGetHashTable               = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetHashTable"),
            drmGetEntry                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetEntry"),
            drmAvailable                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAvailable"),
            drmOpen                       = apiGetFunctionAddress(CORE_LINUX_DRM, "drmOpen"),
            drmOpenWithType               = apiGetFunctionAddress(CORE_LINUX_DRM, "drmOpenWithType"),
            drmOpenControl                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmOpenControl"),
            drmOpenRender                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmOpenRender"),
            drmClose                      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmClose"),
            drmGetVersion                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetVersion"),
            drmGetLibVersion              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetLibVersion"),
            drmGetCap                     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetCap"),
            drmFreeVersion                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmFreeVersion"),
            drmGetMagic                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetMagic"),
            drmGetBusid                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetBusid"),
            drmGetInterruptFromBusID      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetInterruptFromBusID"),
            drmGetMap                     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetMap"),
            drmGetClient                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetClient"),
            drmGetStats                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetStats"),
            drmSetInterfaceVersion        = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSetInterfaceVersion"),
            drmCommandNone                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCommandNone"),
            drmCommandRead                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCommandRead"),
            drmCommandWrite               = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCommandWrite"),
            drmCommandWriteRead           = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCommandWriteRead"),
            drmFreeBusid                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmFreeBusid"),
            drmSetBusid                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSetBusid"),
            drmAuthMagic                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAuthMagic"),
            drmAddMap                     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAddMap"),
            drmRmMap                      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmRmMap"),
            drmAddContextPrivateMapping   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAddContextPrivateMapping"),
            drmAddBufs                    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAddBufs"),
            drmMarkBufs                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmMarkBufs"),
            drmCreateContext              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCreateContext"),
            drmSetContextFlags            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSetContextFlags"),
            drmGetContextFlags            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetContextFlags"),
            drmAddContextTag              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAddContextTag"),
            drmDelContextTag              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmDelContextTag"),
            drmGetContextTag              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetContextTag"),
            drmGetReservedContextList     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetReservedContextList"),
            drmFreeReservedContextList    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmFreeReservedContextList"),
            drmSwitchToContext            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSwitchToContext"),
            drmDestroyContext             = apiGetFunctionAddress(CORE_LINUX_DRM, "drmDestroyContext"),
            drmCreateDrawable             = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCreateDrawable"),
            drmDestroyDrawable            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmDestroyDrawable"),
            drmUpdateDrawableInfo         = apiGetFunctionAddress(CORE_LINUX_DRM, "drmUpdateDrawableInfo"),
            drmCtlInstHandler             = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCtlInstHandler"),
            drmCtlUninstHandler           = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCtlUninstHandler"),
            drmSetClientCap               = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSetClientCap"),
            drmCrtcGetSequence            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCrtcGetSequence"),
            drmCrtcQueueSequence          = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCrtcQueueSequence"),
            drmMap                        = apiGetFunctionAddress(CORE_LINUX_DRM, "drmMap"),
            drmUnmap                      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmUnmap"),
            drmGetBufInfo                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetBufInfo"),
            drmMapBufs                    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmMapBufs"),
            drmUnmapBufs                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmUnmapBufs"),
            drmDMA                        = apiGetFunctionAddress(CORE_LINUX_DRM, "drmDMA"),
            drmFreeBufs                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmFreeBufs"),
            drmGetLock                    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetLock"),
            drmUnlock                     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmUnlock"),
            drmFinish                     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmFinish"),
            drmGetContextPrivateMapping   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetContextPrivateMapping"),
            drmAgpAcquire                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpAcquire"),
            drmAgpRelease                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpRelease"),
            drmAgpEnable                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpEnable"),
            drmAgpAlloc                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpAlloc"),
            drmAgpFree                    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpFree"),
            drmAgpBind                    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpBind"),
            drmAgpUnbind                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpUnbind"),
            drmAgpVersionMajor            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpVersionMajor"),
            drmAgpVersionMinor            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpVersionMinor"),
            drmAgpGetMode                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpGetMode"),
            drmAgpBase                    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpBase"),
            drmAgpSize                    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpSize"),
            drmAgpMemoryUsed              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpMemoryUsed"),
            drmAgpMemoryAvail             = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpMemoryAvail"),
            drmAgpVendorId                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpVendorId"),
            drmAgpDeviceId                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmAgpDeviceId"),
            drmScatterGatherAlloc         = apiGetFunctionAddress(CORE_LINUX_DRM, "drmScatterGatherAlloc"),
            drmScatterGatherFree          = apiGetFunctionAddress(CORE_LINUX_DRM, "drmScatterGatherFree"),
            drmWaitVBlank                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmWaitVBlank"),
            drmSetServerInfo              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSetServerInfo"),
            drmError                      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmError"),
            drmMalloc                     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmMalloc"),
            drmFree                       = apiGetFunctionAddress(CORE_LINUX_DRM, "drmFree"),
            drmHashCreate                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmHashCreate"),
            drmHashDestroy                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmHashDestroy"),
            drmHashLookup                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmHashLookup"),
            drmHashInsert                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmHashInsert"),
            drmHashDelete                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmHashDelete"),
            drmHashFirst                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmHashFirst"),
            drmHashNext                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmHashNext"),
            drmRandomCreate               = apiGetFunctionAddress(CORE_LINUX_DRM, "drmRandomCreate"),
            drmRandomDestroy              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmRandomDestroy"),
            drmRandom                     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmRandom"),
            drmRandomDouble               = apiGetFunctionAddress(CORE_LINUX_DRM, "drmRandomDouble"),
            drmSLCreate                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSLCreate"),
            drmSLDestroy                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSLDestroy"),
            drmSLLookup                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSLLookup"),
            drmSLInsert                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSLInsert"),
            drmSLDelete                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSLDelete"),
            drmSLNext                     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSLNext"),
            drmSLFirst                    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSLFirst"),
            drmSLDump                     = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSLDump"),
            drmSLLookupNeighbors          = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSLLookupNeighbors"),
            drmOpenOnce                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmOpenOnce"),
            drmOpenOnceWithType           = apiGetFunctionAddress(CORE_LINUX_DRM, "drmOpenOnceWithType"),
            drmCloseOnce                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCloseOnce"),
            drmSetMaster                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSetMaster"),
            drmDropMaster                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmDropMaster"),
            drmIsMaster                   = apiGetFunctionAddress(CORE_LINUX_DRM, "drmIsMaster"),
            drmHandleEvent                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmHandleEvent"),
            drmGetDeviceNameFromFd        = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetDeviceNameFromFd"),
            drmGetDeviceNameFromFd2       = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetDeviceNameFromFd2"),
            drmGetNodeTypeFromFd          = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetNodeTypeFromFd"),
            drmPrimeHandleToFD            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmPrimeHandleToFD"),
            drmPrimeFDToHandle            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmPrimeFDToHandle"),
            drmCloseBufferHandle          = apiGetFunctionAddress(CORE_LINUX_DRM, "drmCloseBufferHandle"),
            drmGetPrimaryDeviceNameFromFd = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetPrimaryDeviceNameFromFd"),
            drmGetRenderDeviceNameFromFd  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetRenderDeviceNameFromFd"),
            drmGetDevice                  = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetDevice"),
            drmFreeDevice                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmFreeDevice"),
            drmGetDevices                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetDevices"),
            drmFreeDevices                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmFreeDevices"),
            drmGetDevice2                 = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetDevice2"),
            drmGetDevices2                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetDevices2"),
            drmGetDeviceFromDevId         = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetDeviceFromDevId"),
            drmGetNodeTypeFromDevId       = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetNodeTypeFromDevId"),
            drmDevicesEqual               = apiGetFunctionAddress(CORE_LINUX_DRM, "drmDevicesEqual"),
            drmSyncobjCreate              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjCreate"),
            drmSyncobjDestroy             = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjDestroy"),
            drmSyncobjHandleToFD          = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjHandleToFD"),
            drmSyncobjFDToHandle          = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjFDToHandle"),
            drmSyncobjImportSyncFile      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjImportSyncFile"),
            drmSyncobjExportSyncFile      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjExportSyncFile"),
            drmSyncobjWait                = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjWait"),
            drmSyncobjReset               = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjReset"),
            drmSyncobjSignal              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjSignal"),
            drmSyncobjTimelineSignal      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjTimelineSignal"),
            drmSyncobjTimelineWait        = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjTimelineWait"),
            drmSyncobjQuery               = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjQuery"),
            drmSyncobjQuery2              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjQuery2"),
            drmSyncobjTransfer            = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjTransfer"),
            drmSyncobjEventfd             = apiGetFunctionAddress(CORE_LINUX_DRM, "drmSyncobjEventfd"),
            drmGetFormatModifierVendor    = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetFormatModifierVendor"),
            drmGetFormatModifierName      = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetFormatModifierName"),
            drmGetFormatName              = apiGetFunctionAddress(CORE_LINUX_DRM, "drmGetFormatName");

    }

    /** Returns the core_linux_drm {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return CORE_LINUX_DRM;
    }

    public static final String DRM_NAME = "drm";

    public static final int DRM_MIN_ORDER = 5;

    public static final int DRM_MAX_ORDER = 22;

    public static final int DRM_RAM_PERCENT = 10;

    public static final int _DRM_LOCK_HELD = 0x80000000;

    public static final int _DRM_LOCK_CONT = 0x40000000;

    public static final int _DRM_VBLANK_HIGH_CRTC_SHIFT = 1;

    public static final int _DRM_PRE_MODESET = 1;

    public static final int _DRM_POST_MODESET = 2;

    public static final int DRM_CAP_DUMB_BUFFER = 0x1;

    public static final int DRM_CAP_VBLANK_HIGH_CRTC = 0x2;

    public static final int DRM_CAP_DUMB_PREFERRED_DEPTH = 0x3;

    public static final int DRM_CAP_DUMB_PREFER_SHADOW = 0x4;

    public static final int DRM_CAP_PRIME = 0x5;

    public static final int DRM_PRIME_CAP_IMPORT = 0x1;

    public static final int DRM_PRIME_CAP_EXPORT = 0x2;

    public static final int DRM_CAP_TIMESTAMP_MONOTONIC = 0x6;

    public static final int DRM_CAP_ASYNC_PAGE_FLIP = 0x7;

    public static final int DRM_CAP_CURSOR_WIDTH = 0x8;

    public static final int DRM_CAP_CURSOR_HEIGHT = 0x9;

    public static final int DRM_CAP_ADDFB2_MODIFIERS = 0x10;

    public static final int DRM_CAP_PAGE_FLIP_TARGET = 0x11;

    public static final int DRM_CAP_CRTC_IN_VBLANK_EVENT = 0x12;

    public static final int DRM_CAP_SYNCOBJ = 0x13;

    public static final int DRM_CAP_SYNCOBJ_TIMELINE = 0x14;

    public static final int DRM_CAP_ATOMIC_ASYNC_PAGE_FLIP = 0x15;

    public static final int DRM_CLIENT_CAP_STEREO_3D = 1;

    public static final int DRM_CLIENT_CAP_UNIVERSAL_PLANES = 2;

    public static final int DRM_CLIENT_CAP_ATOMIC = 3;

    public static final int DRM_CLIENT_CAP_ASPECT_RATIO = 4;

    public static final int DRM_CLIENT_CAP_WRITEBACK_CONNECTORS = 5;

    public static final int DRM_CLIENT_CAP_CURSOR_PLANE_HOTSPOT = 6;

    public static final int DRM_CLIENT_CAP_PLANE_COLOR_PIPELINE = 7;

    public static final int DRM_RDWR = 0x2;

    public static final int DRM_CLOEXEC = 0x80000;

    public static final int DRM_CRTC_SEQUENCE_RELATIVE = 0x00000001;

    public static final int DRM_CRTC_SEQUENCE_NEXT_ON_MISS = 0x00000002;

    public static final int DRM_CLIENT_NAME_MAX_LEN = 64;

    public static final int DRM_IOCTL_BASE = 0x64;

    public static final int DRM_IOCTL_VERSION = Pointer.POINTER_SIZE == 64 ? 0xC0406400 : 0xC0246400;

    public static final int DRM_IOCTL_GET_UNIQUE = Pointer.POINTER_SIZE == 64 ? 0xC0106401 : 0xC0086401;

    public static final int DRM_IOCTL_GET_MAGIC = 0x80046402;

    public static final int DRM_IOCTL_IRQ_BUSID = 0xC0106403;

    public static final int DRM_IOCTL_GET_MAP = Pointer.POINTER_SIZE == 64 ? 0xC0286404 : 0xC0186404;

    public static final int DRM_IOCTL_GET_CLIENT = Pointer.POINTER_SIZE == 64 ? 0xC0286405 : 0xC0186405;

    public static final int DRM_IOCTL_GET_STATS = Pointer.POINTER_SIZE == 64 ? 0x80F86406 : 0x807C6406;

    public static final int DRM_IOCTL_SET_VERSION = 0xC0106407;

    public static final int DRM_IOCTL_MODESET_CTL = 0x40086408;

    public static final int DRM_IOCTL_GEM_CLOSE = 0x40086409;

    public static final int DRM_IOCTL_GEM_FLINK = 0xC008640A;

    public static final int DRM_IOCTL_GEM_OPEN = 0xC010640B;

    public static final int DRM_IOCTL_GET_CAP = 0xC010640C;

    public static final int DRM_IOCTL_SET_CLIENT_CAP = 0x4010640D;

    public static final int DRM_IOCTL_SET_UNIQUE = Pointer.POINTER_SIZE == 64 ? 0x40106410 : 0x40086410;

    public static final int DRM_IOCTL_AUTH_MAGIC = 0x40046411;

    public static final int DRM_IOCTL_BLOCK = 0xC0046412;

    public static final int DRM_IOCTL_UNBLOCK = 0xC0046413;

    public static final int DRM_IOCTL_CONTROL = 0x40086414;

    public static final int DRM_IOCTL_ADD_MAP = Pointer.POINTER_SIZE == 64 ? 0xC0286415 : 0xC0186415;

    public static final int DRM_IOCTL_ADD_BUFS = Pointer.POINTER_SIZE == 64 ? 0xC0206416 : 0xC0186416;

    public static final int DRM_IOCTL_MARK_BUFS = Pointer.POINTER_SIZE == 64 ? 0x40206417 : 0x40186417;

    public static final int DRM_IOCTL_INFO_BUFS = Pointer.POINTER_SIZE == 64 ? 0xC0106418 : 0xC0086418;

    public static final int DRM_IOCTL_MAP_BUFS = Pointer.POINTER_SIZE == 64 ? 0xC0186419 : 0xC00C6419;

    public static final int DRM_IOCTL_FREE_BUFS = Pointer.POINTER_SIZE == 64 ? 0x4010641A : 0x4008641A;

    public static final int DRM_IOCTL_RM_MAP = Pointer.POINTER_SIZE == 64 ? 0x4028641B : 0x4018641B;

    public static final int DRM_IOCTL_SET_SAREA_CTX = Pointer.POINTER_SIZE == 64 ? 0x4010641C : 0x4008641C;

    public static final int DRM_IOCTL_GET_SAREA_CTX = Pointer.POINTER_SIZE == 64 ? 0xC010641D : 0xC008641D;

    public static final int DRM_IOCTL_SET_MASTER = 0x641E;

    public static final int DRM_IOCTL_DROP_MASTER = 0x641F;

    public static final int DRM_IOCTL_ADD_CTX = 0xC0086420;

    public static final int DRM_IOCTL_RM_CTX = 0xC0086421;

    public static final int DRM_IOCTL_MOD_CTX = 0x40086422;

    public static final int DRM_IOCTL_GET_CTX = 0xC0086423;

    public static final int DRM_IOCTL_SWITCH_CTX = 0x40086424;

    public static final int DRM_IOCTL_NEW_CTX = 0x40086425;

    public static final int DRM_IOCTL_RES_CTX = Pointer.POINTER_SIZE == 64 ? 0xC0106426 : 0xC0086426;

    public static final int DRM_IOCTL_ADD_DRAW = 0xC0046427;

    public static final int DRM_IOCTL_RM_DRAW = 0xC0046428;

    public static final int DRM_IOCTL_DMA = Pointer.POINTER_SIZE == 64 ? 0xC0406429 : 0xC0286429;

    public static final int DRM_IOCTL_LOCK = 0x4008642A;

    public static final int DRM_IOCTL_UNLOCK = 0x4008642B;

    public static final int DRM_IOCTL_FINISH = 0x4008642C;

    public static final int DRM_IOCTL_PRIME_HANDLE_TO_FD = 0xC00C642D;

    public static final int DRM_IOCTL_PRIME_FD_TO_HANDLE = 0xC00C642E;

    public static final int DRM_IOCTL_AGP_ACQUIRE = 0x6430;

    public static final int DRM_IOCTL_AGP_RELEASE = 0x6431;

    public static final int DRM_IOCTL_AGP_ENABLE = Pointer.POINTER_SIZE == 64 ? 0x40086432 : 0x40046432;

    public static final int DRM_IOCTL_AGP_INFO = Pointer.POINTER_SIZE == 64 ? 0x80386433 : 0x80206433;

    public static final int DRM_IOCTL_AGP_ALLOC = Pointer.POINTER_SIZE == 64 ? 0xC0206434 : 0xC0106434;

    public static final int DRM_IOCTL_AGP_FREE = Pointer.POINTER_SIZE == 64 ? 0x40206435 : 0x40106435;

    public static final int DRM_IOCTL_AGP_BIND = Pointer.POINTER_SIZE == 64 ? 0x40106436 : 0x40086436;

    public static final int DRM_IOCTL_AGP_UNBIND = Pointer.POINTER_SIZE == 64 ? 0x40106437 : 0x40086437;

    public static final int DRM_IOCTL_SG_ALLOC = Pointer.POINTER_SIZE == 64 ? 0xC0106438 : 0xC0086438;

    public static final int DRM_IOCTL_SG_FREE = Pointer.POINTER_SIZE == 64 ? 0x40106439 : 0x40086439;

    public static final int DRM_IOCTL_WAIT_VBLANK = Pointer.POINTER_SIZE == 64 ? 0xC018643A : 0xC010643A;

    public static final int DRM_IOCTL_CRTC_GET_SEQUENCE = 0xC018643B;

    public static final int DRM_IOCTL_CRTC_QUEUE_SEQUENCE = 0xC018643C;

    public static final int DRM_IOCTL_UPDATE_DRAW = Pointer.POINTER_SIZE == 64 ? 0x4018643F : 0x4014643F;

    public static final int DRM_IOCTL_MODE_GETRESOURCES = 0xC04064A0;

    public static final int DRM_IOCTL_MODE_GETCRTC = 0xC06864A1;

    public static final int DRM_IOCTL_MODE_SETCRTC = 0xC06864A2;

    public static final int DRM_IOCTL_MODE_CURSOR = 0xC01C64A3;

    public static final int DRM_IOCTL_MODE_GETGAMMA = 0xC02064A4;

    public static final int DRM_IOCTL_MODE_SETGAMMA = 0xC02064A5;

    public static final int DRM_IOCTL_MODE_GETENCODER = 0xC01464A6;

    public static final int DRM_IOCTL_MODE_GETCONNECTOR = 0xC05064A7;

    public static final int DRM_IOCTL_MODE_ATTACHMODE = 0xC04864A8;

    public static final int DRM_IOCTL_MODE_DETACHMODE = 0xC04864A9;

    public static final int DRM_IOCTL_MODE_GETPROPERTY = 0xC04064AA;

    public static final int DRM_IOCTL_MODE_SETPROPERTY = 0xC01064AB;

    public static final int DRM_IOCTL_MODE_GETPROPBLOB = 0xC01064AC;

    public static final int DRM_IOCTL_MODE_GETFB = 0xC01C64AD;

    public static final int DRM_IOCTL_MODE_ADDFB = 0xC01C64AE;

    public static final int DRM_IOCTL_MODE_RMFB = 0xC00464AF;

    public static final int DRM_IOCTL_MODE_PAGE_FLIP = 0xC01864B0;

    public static final int DRM_IOCTL_MODE_DIRTYFB = 0xC01864B1;

    public static final int DRM_IOCTL_MODE_CREATE_DUMB = 0xC02064B2;

    public static final int DRM_IOCTL_MODE_MAP_DUMB = 0xC01064B3;

    public static final int DRM_IOCTL_MODE_DESTROY_DUMB = 0xC00464B4;

    public static final int DRM_IOCTL_MODE_GETPLANERESOURCES = Pointer.POINTER_SIZE == 64 ? 0xC01064B5 : 0xC00C64B5;

    public static final int DRM_IOCTL_MODE_GETPLANE = 0xC02064B6;

    public static final int DRM_IOCTL_MODE_SETPLANE = 0xC03064B7;

    public static final int DRM_IOCTL_MODE_ADDFB2 = Pointer.POINTER_SIZE == 64 ? 0xC06864B8 : 0xC06464B8;

    public static final int DRM_IOCTL_MODE_OBJ_GETPROPERTIES = Pointer.POINTER_SIZE == 64 ? 0xC02064B9 : 0xC01C64B9;

    public static final int DRM_IOCTL_MODE_OBJ_SETPROPERTY = Pointer.POINTER_SIZE == 64 ? 0xC01864BA : 0xC01464BA;

    public static final int DRM_IOCTL_MODE_CURSOR2 = 0xC02464BB;

    public static final int DRM_IOCTL_MODE_ATOMIC = 0xC03864BC;

    public static final int DRM_IOCTL_MODE_CREATEPROPBLOB = 0xC01064BD;

    public static final int DRM_IOCTL_MODE_DESTROYPROPBLOB = 0xC00464BE;

    public static final int DRM_IOCTL_SYNCOBJ_CREATE = 0xC00864BF;

    public static final int DRM_IOCTL_SYNCOBJ_DESTROY = 0xC00864C0;

    public static final int DRM_IOCTL_SYNCOBJ_HANDLE_TO_FD = 0xC01864C1;

    public static final int DRM_IOCTL_SYNCOBJ_FD_TO_HANDLE = 0xC01864C2;

    public static final int DRM_IOCTL_SYNCOBJ_WAIT = 0xC02864C3;

    public static final int DRM_IOCTL_SYNCOBJ_RESET = 0xC01064C4;

    public static final int DRM_IOCTL_SYNCOBJ_SIGNAL = 0xC01064C5;

    public static final int DRM_IOCTL_MODE_CREATE_LEASE = 0xC01864C6;

    public static final int DRM_IOCTL_MODE_LIST_LESSEES = 0xC01064C7;

    public static final int DRM_IOCTL_MODE_GET_LEASE = 0xC01064C8;

    public static final int DRM_IOCTL_MODE_REVOKE_LEASE = 0xC00464C9;

    public static final int DRM_IOCTL_SYNCOBJ_TIMELINE_WAIT = 0xC03064CA;

    public static final int DRM_IOCTL_SYNCOBJ_QUERY = 0xC01864CB;

    public static final int DRM_IOCTL_SYNCOBJ_TRANSFER = 0xC02064CC;

    public static final int DRM_IOCTL_SYNCOBJ_TIMELINE_SIGNAL = 0xC01864CD;

    public static final int DRM_IOCTL_MODE_GETFB2 = Pointer.POINTER_SIZE == 64 ? 0xC06864CE : 0xC06464CE;

    public static final int DRM_IOCTL_SYNCOBJ_EVENTFD = 0xC01864CF;

    public static final int DRM_IOCTL_MODE_CLOSEFB = 0xC00864D0;

    public static final int DRM_IOCTL_SET_CLIENT_NAME = 0xC01064D1;

    public static final int DRM_IOCTL_GEM_CHANGE_HANDLE = 0xC00864D2;

    public static final int DRM_COMMAND_BASE = 0x40;

    public static final int DRM_COMMAND_END = 0xA0;

    public static final int DRM_EVENT_VBLANK = 0x01;

    public static final int DRM_EVENT_FLIP_COMPLETE = 0x02;

    public static final int DRM_EVENT_CRTC_SEQUENCE = 0x03;

    public static final int _DRM_VBLANK_TYPES_MASK = 0x00000003;

    public static final int _DRM_VBLANK_FLAGS_MASK = 0x70000000;

    public static final int DRM_SYNCOBJ_CREATE_SIGNALED = (1 << 0);

    public static final int DRM_SYNCOBJ_FD_TO_HANDLE_FLAGS_IMPORT_SYNC_FILE = (1 << 0);

    public static final int DRM_SYNCOBJ_FD_TO_HANDLE_FLAGS_TIMELINE = (1 << 1);

    public static final int DRM_SYNCOBJ_HANDLE_TO_FD_FLAGS_EXPORT_SYNC_FILE = (1 << 0);

    public static final int DRM_SYNCOBJ_HANDLE_TO_FD_FLAGS_TIMELINE = (1 << 1);

    public static final int DRM_SYNCOBJ_WAIT_FLAGS_WAIT_ALL = (1 << 0);

    public static final int DRM_SYNCOBJ_WAIT_FLAGS_WAIT_FOR_SUBMIT = (1 << 1);

    public static final int DRM_SYNCOBJ_WAIT_FLAGS_WAIT_AVAILABLE = (1 << 2);

    public static final int DRM_SYNCOBJ_WAIT_FLAGS_WAIT_DEADLINE = (1 << 3);

    public static final int DRM_SYNCOBJ_QUERY_FLAGS_LAST_SUBMITTED = (1 << 0);

    public static final int
        ADD_COMMAND    = 0,
        RM_COMMAND     = 1,
        INST_HANDLER   = 2,
        UNINST_HANDLER = 3;

    public static final int DRAWABLE_CLIPRECTS = 0;

    public static final int
        _DRM_FRAME_BUFFER   = 0,
        _DRM_REGISTERS      = 1,
        _DRM_SHM            = 2,
        _DRM_AGP            = 3,
        _DRM_SCATTER_GATHER = 4,
        _DRM_CONSISTENT     = 5;

    public static final int
        _DRM_RESTRICTED      = 0x01,
        _DRM_READ_ONLY       = 0x02,
        _DRM_LOCKED          = 0x04,
        _DRM_KERNEL          = 0x08,
        _DRM_WRITE_COMBINING = 0x10,
        _DRM_CONTAINS_LOCK   = 0x20,
        _DRM_REMOVABLE       = 0x40,
        _DRM_DRIVER          = 0x80;

    public static final int
        _DRM_STAT_LOCK      = 0,
        _DRM_STAT_OPENS     = 1,
        _DRM_STAT_CLOSES    = 2,
        _DRM_STAT_IOCTLS    = 3,
        _DRM_STAT_LOCKS     = 4,
        _DRM_STAT_UNLOCKS   = 5,
        _DRM_STAT_VALUE     = 6,
        _DRM_STAT_BYTE      = 7,
        _DRM_STAT_COUNT     = 8,
        _DRM_STAT_IRQ       = 9,
        _DRM_STAT_PRIMARY   = 10,
        _DRM_STAT_SECONDARY = 11,
        _DRM_STAT_DMA       = 12,
        _DRM_STAT_SPECIAL   = 13,
        _DRM_STAT_MISSED    = 14;

    public static final int
        _DRM_LOCK_READY      = 0x01,
        _DRM_LOCK_QUIESCENT  = 0x02,
        _DRM_LOCK_FLUSH      = 0x04,
        _DRM_LOCK_FLUSH_ALL  = 0x08,
        _DRM_HALT_ALL_QUEUES = 0x10,
        _DRM_HALT_CUR_QUEUES = 0x20;

    public static final int
        _DRM_DMA_BLOCK        = 0x01,
        _DRM_DMA_WHILE_LOCKED = 0x02,
        _DRM_DMA_PRIORITY     = 0x04,
        _DRM_DMA_WAIT         = 0x10,
        _DRM_DMA_SMALLER_OK   = 0x20,
        _DRM_DMA_LARGER_OK    = 0x40;

    public static final int
        _DRM_CONTEXT_PRESERVED = 0x01,
        _DRM_CONTEXT_2DONLY    = 0x02;

    public static final int
        _DRM_VBLANK_ABSOLUTE       = 0x0,
        _DRM_VBLANK_RELATIVE       = 0x1,
        _DRM_VBLANK_HIGH_CRTC_MASK = 0x0000003e,
        _DRM_VBLANK_EVENT          = 0x4000000,
        _DRM_VBLANK_FLIP           = 0x8000000,
        _DRM_VBLANK_NEXTONMISS     = 0x10000000,
        _DRM_VBLANK_SECONDARY      = 0x20000000,
        _DRM_VBLANK_SIGNAL         = 0x40000000;

    public static final int DRM_MAX_MINOR = 64;

    public static final int DRM_NODE_NAME_MAX = 0x1C;

    public static final int DRM_DEV_DIRMODE = 0x1ED;

    public static final int DRM_DEV_MODE = 0x1B0;

    public static final String DRM_DEV_NAME = "%s/card%d";

    public static final String DRM_CONTROL_DEV_NAME = "%s/controlD%d";

    public static final String DRM_RENDER_DEV_NAME = "%s/renderD%d";

    public static final int DRM_IOC_READWRITE = 0x3;

    public static final int DRM_DEVICE_GET_PCI_REVISION = 0x1;

    public static final int DRM_IOC_VOID = 0x0;

    public static final int DRM_IOC_READ = 0x2;

    public static final int DRM_IOC_WRITE = 0x1;

    public static final int DRM_DEV_UID = 0;

    public static final int DRM_DEV_GID = 0;

    public static final String DRM_DIR_NAME = "/dev/dri";

    public static final String DRM_PRIMARY_MINOR_NAME = "card";

    public static final String DRM_CONTROL_MINOR_NAME = "controlD";

    public static final String DRM_RENDER_MINOR_NAME = "renderD";

    public static final String DRM_PROC_NAME = "/proc/dri/";

    public static final int DRM_ERR_NO_DEVICE = -1001;

    public static final int DRM_ERR_NO_ACCESS = -1002;

    public static final int DRM_ERR_NOT_ROOT = -1003;

    public static final int DRM_ERR_INVALID = -1004;

    public static final int DRM_ERR_NO_FD = -1005;

    public static final int DRM_AGP_NO_HANDLE = 0;

    public static final int DRM_VBLANK_HIGH_CRTC_SHIFT = 1;

    public static final int DRM_LOCK_HELD = 0x80000000;

    public static final int DRM_LOCK_CONT = 0x40000000;

    public static final int DRM_NODE_PRIMARY = 0;

    public static final int DRM_NODE_CONTROL = 1;

    public static final int DRM_NODE_RENDER = 2;

    public static final int DRM_NODE_MAX = 3;

    public static final int DRM_EVENT_CONTEXT_VERSION = 4;

    public static final int DRM_BUS_PCI = 0;

    public static final int DRM_BUS_USB = 1;

    public static final int DRM_BUS_PLATFORM = 2;

    public static final int DRM_BUS_HOST1X = 3;

    public static final int DRM_BUS_FAUX = 4;

    public static final int DRM_PLATFORM_DEVICE_NAME_LEN = 512;

    public static final int DRM_HOST1X_DEVICE_NAME_LEN = 512;

    public static final int DRM_FAUX_DEVICE_NAME_LEN = 512;

    public static final int
        DRM_FRAME_BUFFER   = 0,
        DRM_REGISTERS      = 1,
        DRM_SHM            = 2,
        DRM_AGP            = 3,
        DRM_SCATTER_GATHER = 4,
        DRM_CONSISTENT     = 5;

    public static final int
        DRM_RESTRICTED      = 0x0001,
        DRM_READ_ONLY       = 0x0002,
        DRM_LOCKED          = 0x0004,
        DRM_KERNEL          = 0x0008,
        DRM_WRITE_COMBINING = 0x0010,
        DRM_CONTAINS_LOCK   = 0x0020,
        DRM_REMOVABLE       = 0x0040;

    public static final int
        DRM_DMA_BLOCK        = 0x01,
        DRM_DMA_WHILE_LOCKED = 0x02,
        DRM_DMA_PRIORITY     = 0x04,
        DRM_DMA_WAIT         = 0x10,
        DRM_DMA_SMALLER_OK   = 0x20,
        DRM_DMA_LARGER_OK    = 0x40;

    public static final int
        DRM_PAGE_ALIGN    = 0x01,
        DRM_AGP_BUFFER    = 0x02,
        DRM_SG_BUFFER     = 0x04,
        DRM_FB_BUFFER     = 0x08,
        DRM_PCI_BUFFER_RO = 0x10;

    public static final int
        DRM_LOCK_READY      = 0x01,
        DRM_LOCK_QUIESCENT  = 0x02,
        DRM_LOCK_FLUSH      = 0x04,
        DRM_LOCK_FLUSH_ALL  = 0x08,
        DRM_HALT_ALL_QUEUES = 0x10,
        DRM_HALT_CUR_QUEUES = 0x20;

    public static final int
        DRM_CONTEXT_PRESERVED = 0x01,
        DRM_CONTEXT_2DONLY    = 0x02;

    public static final int
        DRM_VBLANK_ABSOLUTE       = 0x0,
        DRM_VBLANK_RELATIVE       = 0x1,
        DRM_VBLANK_HIGH_CRTC_MASK = 0x0000003e,
        DRM_VBLANK_EVENT          = 0x4000000,
        DRM_VBLANK_FLIP           = 0x8000000,
        DRM_VBLANK_NEXTONMISS     = 0x10000000,
        DRM_VBLANK_SECONDARY      = 0x20000000,
        DRM_VBLANK_SIGNAL         = 0x40000000;

    protected LinuxDRM() {
        throw new UnsupportedOperationException();
    }

    // --- [ drmIoctl ] ---

    /** {@code int drmIoctl(int fd, unsigned long request, void * arg)} */
    public static int ndrmIoctl(int fd, long request, long arg) {
        long __functionAddress = Functions.drmIoctl;
        return invokeNPI(fd, request, arg, __functionAddress);
    }

    /** {@code int drmIoctl(int fd, unsigned long request, void * arg)} */
    public static int drmIoctl(int fd, @NativeType("unsigned long") long request, @NativeType("void *") ByteBuffer arg) {
        return ndrmIoctl(fd, request, memAddress(arg));
    }

    // --- [ drmGetHashTable ] ---

    /** {@code drmHashTable drmGetHashTable(void)} */
    @NativeType("drmHashTable")
    public static long drmGetHashTable() {
        long __functionAddress = Functions.drmGetHashTable;
        return invokeP(__functionAddress);
    }

    // --- [ drmGetEntry ] ---

    /** {@code drmHashEntry * drmGetEntry(int fd)} */
    public static long ndrmGetEntry(int fd) {
        long __functionAddress = Functions.drmGetEntry;
        return invokeP(fd, __functionAddress);
    }

    /** {@code drmHashEntry * drmGetEntry(int fd)} */
    @NativeType("drmHashEntry *")
    public static @Nullable drmHashEntry drmGetEntry(int fd) {
        long __result = ndrmGetEntry(fd);
        return drmHashEntry.createSafe(__result);
    }

    // --- [ drmAvailable ] ---

    /** {@code int drmAvailable(void)} */
    public static int drmAvailable() {
        long __functionAddress = Functions.drmAvailable;
        return invokeI(__functionAddress);
    }

    // --- [ drmOpen ] ---

    /** {@code int drmOpen(char const * name, char const * busid)} */
    public static int ndrmOpen(long name, long busid) {
        long __functionAddress = Functions.drmOpen;
        return invokePPI(name, busid, __functionAddress);
    }

    /** {@code int drmOpen(char const * name, char const * busid)} */
    public static int drmOpen(@NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer busid) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(busid);
        }
        return ndrmOpen(memAddress(name), memAddress(busid));
    }

    /** {@code int drmOpen(char const * name, char const * busid)} */
    public static int drmOpen(@NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence busid) {
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            long nameEncoded = stack.getPointerAddress();
            stack.nUTF8(busid, true);
            long busidEncoded = stack.getPointerAddress();
            return ndrmOpen(nameEncoded, busidEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ drmOpenWithType ] ---

    /** {@code int drmOpenWithType(char const * name, char const * busid, int type)} */
    public static int ndrmOpenWithType(long name, long busid, int type) {
        long __functionAddress = Functions.drmOpenWithType;
        return invokePPI(name, busid, type, __functionAddress);
    }

    /** {@code int drmOpenWithType(char const * name, char const * busid, int type)} */
    public static int drmOpenWithType(@NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer busid, int type) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(busid);
        }
        return ndrmOpenWithType(memAddress(name), memAddress(busid), type);
    }

    /** {@code int drmOpenWithType(char const * name, char const * busid, int type)} */
    public static int drmOpenWithType(@NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence busid, int type) {
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            long nameEncoded = stack.getPointerAddress();
            stack.nUTF8(busid, true);
            long busidEncoded = stack.getPointerAddress();
            return ndrmOpenWithType(nameEncoded, busidEncoded, type);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ drmOpenControl ] ---

    /** {@code int drmOpenControl(int minor)} */
    public static int drmOpenControl(int minor) {
        long __functionAddress = Functions.drmOpenControl;
        return invokeI(minor, __functionAddress);
    }

    // --- [ drmOpenRender ] ---

    /** {@code int drmOpenRender(int minor)} */
    public static int drmOpenRender(int minor) {
        long __functionAddress = Functions.drmOpenRender;
        return invokeI(minor, __functionAddress);
    }

    // --- [ drmClose ] ---

    /** {@code int drmClose(int fd)} */
    public static int drmClose(int fd) {
        long __functionAddress = Functions.drmClose;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmGetVersion ] ---

    /** {@code drmVersionPtr drmGetVersion(int fd)} */
    @NativeType("drmVersionPtr")
    public static long drmGetVersion(int fd) {
        long __functionAddress = Functions.drmGetVersion;
        return invokeP(fd, __functionAddress);
    }

    // --- [ drmGetLibVersion ] ---

    /** {@code drmVersionPtr drmGetLibVersion(int fd)} */
    @NativeType("drmVersionPtr")
    public static long drmGetLibVersion(int fd) {
        long __functionAddress = Functions.drmGetLibVersion;
        return invokeP(fd, __functionAddress);
    }

    // --- [ drmGetCap ] ---

    /** {@code int drmGetCap(int fd, uint64_t capability, uint64_t * value)} */
    public static int ndrmGetCap(int fd, long capability, long value) {
        long __functionAddress = Functions.drmGetCap;
        return invokeJPI(fd, capability, value, __functionAddress);
    }

    /** {@code int drmGetCap(int fd, uint64_t capability, uint64_t * value)} */
    public static int drmGetCap(int fd, @NativeType("uint64_t") long capability, @NativeType("uint64_t *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return ndrmGetCap(fd, capability, memAddress(value));
    }

    // --- [ drmFreeVersion ] ---

    /** {@code void drmFreeVersion(drmVersionPtr version)} */
    public static void drmFreeVersion(@NativeType("drmVersionPtr") long version) {
        long __functionAddress = Functions.drmFreeVersion;
        if (CHECKS) {
            check(version);
        }
        invokePV(version, __functionAddress);
    }

    // --- [ drmGetMagic ] ---

    /** {@code int drmGetMagic(int fd, drm_magic_t * magic)} */
    public static int ndrmGetMagic(int fd, long magic) {
        long __functionAddress = Functions.drmGetMagic;
        return invokePI(fd, magic, __functionAddress);
    }

    /** {@code int drmGetMagic(int fd, drm_magic_t * magic)} */
    public static int drmGetMagic(int fd, @NativeType("drm_magic_t *") IntBuffer magic) {
        if (CHECKS) {
            check(magic, 1);
        }
        return ndrmGetMagic(fd, memAddress(magic));
    }

    // --- [ drmGetBusid ] ---

    /** {@code char * drmGetBusid(int fd)} */
    public static long ndrmGetBusid(int fd) {
        long __functionAddress = Functions.drmGetBusid;
        return invokeP(fd, __functionAddress);
    }

    /** {@code char * drmGetBusid(int fd)} */
    @NativeType("char *")
    public static @Nullable String drmGetBusid(int fd) {
        long __result = ndrmGetBusid(fd);
        return memUTF8Safe(__result);
    }

    // --- [ drmGetInterruptFromBusID ] ---

    /** {@code int drmGetInterruptFromBusID(int fd, int busnum, int devnum, int funcnum)} */
    public static int drmGetInterruptFromBusID(int fd, int busnum, int devnum, int funcnum) {
        long __functionAddress = Functions.drmGetInterruptFromBusID;
        return invokeI(fd, busnum, devnum, funcnum, __functionAddress);
    }

    // --- [ drmGetMap ] ---

    /** {@code int drmGetMap(int fd, int idx, drm_handle_t * offset, drmSize * size, drmMapType * type, drmMapFlags * flags, drm_handle_t * handle, int * mtrr)} */
    public static int ndrmGetMap(int fd, int idx, long offset, long size, long type, long flags, long handle, long mtrr) {
        long __functionAddress = Functions.drmGetMap;
        return invokePPPPPPI(fd, idx, offset, size, type, flags, handle, mtrr, __functionAddress);
    }

    /** {@code int drmGetMap(int fd, int idx, drm_handle_t * offset, drmSize * size, drmMapType * type, drmMapFlags * flags, drm_handle_t * handle, int * mtrr)} */
    public static int drmGetMap(int fd, int idx, @NativeType("drm_handle_t *") IntBuffer offset, @NativeType("drmSize *") IntBuffer size, @NativeType("drmMapType *") IntBuffer type, @NativeType("drmMapFlags *") IntBuffer flags, @NativeType("drm_handle_t *") IntBuffer handle, @NativeType("int *") IntBuffer mtrr) {
        if (CHECKS) {
            check(offset, 1);
            check(size, 1);
            check(type, 1);
            check(flags, 1);
            check(handle, 1);
            check(mtrr, 1);
        }
        return ndrmGetMap(fd, idx, memAddress(offset), memAddress(size), memAddress(type), memAddress(flags), memAddress(handle), memAddress(mtrr));
    }

    // --- [ drmGetClient ] ---

    /** {@code int drmGetClient(int fd, int idx, int * auth, int * pid, int * uid, unsigned long * magic, unsigned long * iocs)} */
    public static int ndrmGetClient(int fd, int idx, long auth, long pid, long uid, long magic, long iocs) {
        long __functionAddress = Functions.drmGetClient;
        return invokePPPPPI(fd, idx, auth, pid, uid, magic, iocs, __functionAddress);
    }

    /** {@code int drmGetClient(int fd, int idx, int * auth, int * pid, int * uid, unsigned long * magic, unsigned long * iocs)} */
    public static int drmGetClient(int fd, int idx, @NativeType("int *") IntBuffer auth, @NativeType("int *") IntBuffer pid, @NativeType("int *") IntBuffer uid, @NativeType("unsigned long *") CLongBuffer magic, @NativeType("unsigned long *") CLongBuffer iocs) {
        if (CHECKS) {
            check(auth, 1);
            check(pid, 1);
            check(uid, 1);
            check(magic, 1);
            check(iocs, 1);
        }
        return ndrmGetClient(fd, idx, memAddress(auth), memAddress(pid), memAddress(uid), memAddress(magic), memAddress(iocs));
    }

    // --- [ drmGetStats ] ---

    /** {@code int drmGetStats(int fd, drmStatsT * stats)} */
    public static int ndrmGetStats(int fd, long stats) {
        long __functionAddress = Functions.drmGetStats;
        return invokePI(fd, stats, __functionAddress);
    }

    /** {@code int drmGetStats(int fd, drmStatsT * stats)} */
    public static int drmGetStats(int fd, @NativeType("drmStatsT *") drmStatsT.Buffer stats) {
        return ndrmGetStats(fd, stats.address());
    }

    // --- [ drmSetInterfaceVersion ] ---

    /** {@code int drmSetInterfaceVersion(int fd, drmSetVersion * version)} */
    public static int ndrmSetInterfaceVersion(int fd, long version) {
        long __functionAddress = Functions.drmSetInterfaceVersion;
        return invokePI(fd, version, __functionAddress);
    }

    /** {@code int drmSetInterfaceVersion(int fd, drmSetVersion * version)} */
    public static int drmSetInterfaceVersion(int fd, @NativeType("drmSetVersion *") drmSetVersion.Buffer version) {
        return ndrmSetInterfaceVersion(fd, version.address());
    }

    // --- [ drmCommandNone ] ---

    /** {@code int drmCommandNone(int fd, unsigned long drmCommandIndex)} */
    public static int drmCommandNone(int fd, @NativeType("unsigned long") long drmCommandIndex) {
        long __functionAddress = Functions.drmCommandNone;
        return invokeNI(fd, drmCommandIndex, __functionAddress);
    }

    // --- [ drmCommandRead ] ---

    /** {@code int drmCommandRead(int fd, unsigned long drmCommandIndex, void * data, unsigned long size)} */
    public static int ndrmCommandRead(int fd, long drmCommandIndex, long data, long size) {
        long __functionAddress = Functions.drmCommandRead;
        return invokeNPNI(fd, drmCommandIndex, data, size, __functionAddress);
    }

    /** {@code int drmCommandRead(int fd, unsigned long drmCommandIndex, void * data, unsigned long size)} */
    public static int drmCommandRead(int fd, @NativeType("unsigned long") long drmCommandIndex, @NativeType("void *") ByteBuffer data, @NativeType("unsigned long") long size) {
        return ndrmCommandRead(fd, drmCommandIndex, memAddress(data), size);
    }

    // --- [ drmCommandWrite ] ---

    /** {@code int drmCommandWrite(int fd, unsigned long drmCommandIndex, void * data, unsigned long size)} */
    public static int ndrmCommandWrite(int fd, long drmCommandIndex, long data, long size) {
        long __functionAddress = Functions.drmCommandWrite;
        return invokeNPNI(fd, drmCommandIndex, data, size, __functionAddress);
    }

    /** {@code int drmCommandWrite(int fd, unsigned long drmCommandIndex, void * data, unsigned long size)} */
    public static int drmCommandWrite(int fd, @NativeType("unsigned long") long drmCommandIndex, @NativeType("void *") ByteBuffer data, @NativeType("unsigned long") long size) {
        return ndrmCommandWrite(fd, drmCommandIndex, memAddress(data), size);
    }

    // --- [ drmCommandWriteRead ] ---

    /** {@code int drmCommandWriteRead(int fd, unsigned long drmCommandIndex, void * data, unsigned long size)} */
    public static int ndrmCommandWriteRead(int fd, long drmCommandIndex, long data, long size) {
        long __functionAddress = Functions.drmCommandWriteRead;
        return invokeNPNI(fd, drmCommandIndex, data, size, __functionAddress);
    }

    /** {@code int drmCommandWriteRead(int fd, unsigned long drmCommandIndex, void * data, unsigned long size)} */
    public static int drmCommandWriteRead(int fd, @NativeType("unsigned long") long drmCommandIndex, @NativeType("void *") ByteBuffer data, @NativeType("unsigned long") long size) {
        return ndrmCommandWriteRead(fd, drmCommandIndex, memAddress(data), size);
    }

    // --- [ drmFreeBusid ] ---

    /** {@code void drmFreeBusid(char const * busid)} */
    public static void ndrmFreeBusid(long busid) {
        long __functionAddress = Functions.drmFreeBusid;
        invokePV(busid, __functionAddress);
    }

    /** {@code void drmFreeBusid(char const * busid)} */
    public static void drmFreeBusid(@NativeType("char const *") ByteBuffer busid) {
        if (CHECKS) {
            checkNT1(busid);
        }
        ndrmFreeBusid(memAddress(busid));
    }

    /** {@code void drmFreeBusid(char const * busid)} */
    public static void drmFreeBusid(@NativeType("char const *") CharSequence busid) {
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        try {
            stack.nUTF8(busid, true);
            long busidEncoded = stack.getPointerAddress();
            ndrmFreeBusid(busidEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ drmSetBusid ] ---

    /** {@code int drmSetBusid(int fd, char const * busid)} */
    public static int ndrmSetBusid(int fd, long busid) {
        long __functionAddress = Functions.drmSetBusid;
        return invokePI(fd, busid, __functionAddress);
    }

    /** {@code int drmSetBusid(int fd, char const * busid)} */
    public static int drmSetBusid(int fd, @NativeType("char const *") ByteBuffer busid) {
        if (CHECKS) {
            checkNT1(busid);
        }
        return ndrmSetBusid(fd, memAddress(busid));
    }

    /** {@code int drmSetBusid(int fd, char const * busid)} */
    public static int drmSetBusid(int fd, @NativeType("char const *") CharSequence busid) {
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        try {
            stack.nUTF8(busid, true);
            long busidEncoded = stack.getPointerAddress();
            return ndrmSetBusid(fd, busidEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ drmAuthMagic ] ---

    /** {@code int drmAuthMagic(int fd, drm_magic_t magic)} */
    public static int drmAuthMagic(int fd, @NativeType("drm_magic_t") int magic) {
        long __functionAddress = Functions.drmAuthMagic;
        return invokeI(fd, magic, __functionAddress);
    }

    // --- [ drmAddMap ] ---

    /** {@code int drmAddMap(int fd, drm_handle_t offset, drmSize size, drmMapType type, drmMapFlags flags, drm_handle_t * handle)} */
    public static int ndrmAddMap(int fd, int offset, int size, int type, int flags, long handle) {
        long __functionAddress = Functions.drmAddMap;
        return invokePI(fd, offset, size, type, flags, handle, __functionAddress);
    }

    /** {@code int drmAddMap(int fd, drm_handle_t offset, drmSize size, drmMapType type, drmMapFlags flags, drm_handle_t * handle)} */
    public static int drmAddMap(int fd, @NativeType("drm_handle_t") int offset, @NativeType("drmSize") int size, @NativeType("drmMapType") int type, @NativeType("drmMapFlags") int flags, @NativeType("drm_handle_t *") IntBuffer handle) {
        if (CHECKS) {
            check(handle, 1);
        }
        return ndrmAddMap(fd, offset, size, type, flags, memAddress(handle));
    }

    // --- [ drmRmMap ] ---

    /** {@code int drmRmMap(int fd, drm_handle_t handle)} */
    public static int drmRmMap(int fd, @NativeType("drm_handle_t") int handle) {
        long __functionAddress = Functions.drmRmMap;
        return invokeI(fd, handle, __functionAddress);
    }

    // --- [ drmAddContextPrivateMapping ] ---

    /** {@code int drmAddContextPrivateMapping(int fd, drm_context_t ctx_id, drm_handle_t handle)} */
    public static int drmAddContextPrivateMapping(int fd, @NativeType("drm_context_t") int ctx_id, @NativeType("drm_handle_t") int handle) {
        long __functionAddress = Functions.drmAddContextPrivateMapping;
        return invokeI(fd, ctx_id, handle, __functionAddress);
    }

    // --- [ drmAddBufs ] ---

    /** {@code int drmAddBufs(int fd, int count, int size, drmBufDescFlags flags, int agp_offset)} */
    public static int drmAddBufs(int fd, int count, int size, @NativeType("drmBufDescFlags") int flags, int agp_offset) {
        long __functionAddress = Functions.drmAddBufs;
        return invokeI(fd, count, size, flags, agp_offset, __functionAddress);
    }

    // --- [ drmMarkBufs ] ---

    /** {@code int drmMarkBufs(int fd, double low, double high)} */
    public static int drmMarkBufs(int fd, double low, double high) {
        long __functionAddress = Functions.drmMarkBufs;
        return invokeI(fd, low, high, __functionAddress);
    }

    // --- [ drmCreateContext ] ---

    /** {@code int drmCreateContext(int fd, drm_context_t * handle)} */
    public static int ndrmCreateContext(int fd, long handle) {
        long __functionAddress = Functions.drmCreateContext;
        return invokePI(fd, handle, __functionAddress);
    }

    /** {@code int drmCreateContext(int fd, drm_context_t * handle)} */
    public static int drmCreateContext(int fd, @NativeType("drm_context_t *") IntBuffer handle) {
        if (CHECKS) {
            check(handle, 1);
        }
        return ndrmCreateContext(fd, memAddress(handle));
    }

    // --- [ drmSetContextFlags ] ---

    /** {@code int drmSetContextFlags(int fd, drm_context_t context, drm_context_tFlags flags)} */
    public static int drmSetContextFlags(int fd, @NativeType("drm_context_t") int context, @NativeType("drm_context_tFlags") int flags) {
        long __functionAddress = Functions.drmSetContextFlags;
        return invokeI(fd, context, flags, __functionAddress);
    }

    // --- [ drmGetContextFlags ] ---

    /** {@code int drmGetContextFlags(int fd, drm_context_t context, drm_context_tFlagsPtr flags)} */
    public static int drmGetContextFlags(int fd, @NativeType("drm_context_t") int context, @NativeType("drm_context_tFlagsPtr") long flags) {
        long __functionAddress = Functions.drmGetContextFlags;
        if (CHECKS) {
            check(flags);
        }
        return invokePI(fd, context, flags, __functionAddress);
    }

    // --- [ drmAddContextTag ] ---

    /** {@code int drmAddContextTag(int fd, drm_context_t context, void * tag)} */
    public static int ndrmAddContextTag(int fd, int context, long tag) {
        long __functionAddress = Functions.drmAddContextTag;
        return invokePI(fd, context, tag, __functionAddress);
    }

    /** {@code int drmAddContextTag(int fd, drm_context_t context, void * tag)} */
    public static int drmAddContextTag(int fd, @NativeType("drm_context_t") int context, @NativeType("void *") ByteBuffer tag) {
        return ndrmAddContextTag(fd, context, memAddress(tag));
    }

    // --- [ drmDelContextTag ] ---

    /** {@code int drmDelContextTag(int fd, drm_context_t context)} */
    public static int drmDelContextTag(int fd, @NativeType("drm_context_t") int context) {
        long __functionAddress = Functions.drmDelContextTag;
        return invokeI(fd, context, __functionAddress);
    }

    // --- [ drmGetContextTag ] ---

    /** {@code void * drmGetContextTag(int fd, drm_context_t context)} */
    @NativeType("void *")
    public static long drmGetContextTag(int fd, @NativeType("drm_context_t") int context) {
        long __functionAddress = Functions.drmGetContextTag;
        return invokeP(fd, context, __functionAddress);
    }

    // --- [ drmGetReservedContextList ] ---

    /** {@code drm_context_t * drmGetReservedContextList(int fd, int * count)} */
    public static long ndrmGetReservedContextList(int fd, long count) {
        long __functionAddress = Functions.drmGetReservedContextList;
        return invokePP(fd, count, __functionAddress);
    }

    /** {@code drm_context_t * drmGetReservedContextList(int fd, int * count)} */
    @NativeType("drm_context_t *")
    public static @Nullable IntBuffer drmGetReservedContextList(int fd) {
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        IntBuffer count = stack.callocInt(1);
        try {
            long __result = ndrmGetReservedContextList(fd, memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ drmFreeReservedContextList ] ---

    /** {@code void drmFreeReservedContextList(drm_context_t * contexts)} */
    public static void ndrmFreeReservedContextList(long contexts) {
        long __functionAddress = Functions.drmFreeReservedContextList;
        invokePV(contexts, __functionAddress);
    }

    /** {@code void drmFreeReservedContextList(drm_context_t * contexts)} */
    public static void drmFreeReservedContextList(@NativeType("drm_context_t *") IntBuffer contexts) {
        ndrmFreeReservedContextList(memAddress(contexts));
    }

    // --- [ drmSwitchToContext ] ---

    /** {@code int drmSwitchToContext(int fd, drm_context_t context)} */
    public static int drmSwitchToContext(int fd, @NativeType("drm_context_t") int context) {
        long __functionAddress = Functions.drmSwitchToContext;
        return invokeI(fd, context, __functionAddress);
    }

    // --- [ drmDestroyContext ] ---

    /** {@code int drmDestroyContext(int fd, drm_context_t handle)} */
    public static int drmDestroyContext(int fd, @NativeType("drm_context_t") int handle) {
        long __functionAddress = Functions.drmDestroyContext;
        return invokeI(fd, handle, __functionAddress);
    }

    // --- [ drmCreateDrawable ] ---

    /** {@code int drmCreateDrawable(int fd, drm_drawable_t * handle)} */
    public static int ndrmCreateDrawable(int fd, long handle) {
        long __functionAddress = Functions.drmCreateDrawable;
        return invokePI(fd, handle, __functionAddress);
    }

    /** {@code int drmCreateDrawable(int fd, drm_drawable_t * handle)} */
    public static int drmCreateDrawable(int fd, @NativeType("drm_drawable_t *") IntBuffer handle) {
        return ndrmCreateDrawable(fd, memAddress(handle));
    }

    // --- [ drmDestroyDrawable ] ---

    /** {@code int drmDestroyDrawable(int fd, drm_drawable_t handle)} */
    public static int drmDestroyDrawable(int fd, @NativeType("drm_drawable_t") int handle) {
        long __functionAddress = Functions.drmDestroyDrawable;
        return invokeI(fd, handle, __functionAddress);
    }

    // --- [ drmUpdateDrawableInfo ] ---

    /** {@code int drmUpdateDrawableInfo(int fd, drm_drawable_t handle, drm_drawable_info_type_t type, unsigned int num, void * data)} */
    public static int ndrmUpdateDrawableInfo(int fd, int handle, int type, int num, long data) {
        long __functionAddress = Functions.drmUpdateDrawableInfo;
        return invokePI(fd, handle, type, num, data, __functionAddress);
    }

    /** {@code int drmUpdateDrawableInfo(int fd, drm_drawable_t handle, drm_drawable_info_type_t type, unsigned int num, void * data)} */
    public static int drmUpdateDrawableInfo(int fd, @NativeType("drm_drawable_t") int handle, @NativeType("drm_drawable_info_type_t") int type, @NativeType("unsigned int") int num, @NativeType("void *") ByteBuffer data) {
        return ndrmUpdateDrawableInfo(fd, handle, type, num, memAddress(data));
    }

    // --- [ drmCtlInstHandler ] ---

    /** {@code int drmCtlInstHandler(int fd, int irq)} */
    public static int drmCtlInstHandler(int fd, int irq) {
        long __functionAddress = Functions.drmCtlInstHandler;
        return invokeI(fd, irq, __functionAddress);
    }

    // --- [ drmCtlUninstHandler ] ---

    /** {@code int drmCtlUninstHandler(int fd)} */
    public static int drmCtlUninstHandler(int fd) {
        long __functionAddress = Functions.drmCtlUninstHandler;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmSetClientCap ] ---

    /** {@code int drmSetClientCap(int fd, uint64_t capability, uint64_t value)} */
    public static int drmSetClientCap(int fd, @NativeType("uint64_t") long capability, @NativeType("uint64_t") long value) {
        long __functionAddress = Functions.drmSetClientCap;
        return invokeJJI(fd, capability, value, __functionAddress);
    }

    // --- [ drmCrtcGetSequence ] ---

    /** {@code int drmCrtcGetSequence(int fd, uint32_t crtcId, uint64_t * sequence, uint64_t * ns)} */
    public static int ndrmCrtcGetSequence(int fd, int crtcId, long sequence, long ns) {
        long __functionAddress = Functions.drmCrtcGetSequence;
        return invokePPI(fd, crtcId, sequence, ns, __functionAddress);
    }

    /** {@code int drmCrtcGetSequence(int fd, uint32_t crtcId, uint64_t * sequence, uint64_t * ns)} */
    public static int drmCrtcGetSequence(int fd, @NativeType("uint32_t") int crtcId, @NativeType("uint64_t *") LongBuffer sequence, @NativeType("uint64_t *") LongBuffer ns) {
        return ndrmCrtcGetSequence(fd, crtcId, memAddress(sequence), memAddress(ns));
    }

    // --- [ drmCrtcQueueSequence ] ---

    /** {@code int drmCrtcQueueSequence(int fd, uint32_t crtcId, uint32_t flags, uint64_t sequence, uint64_t * sequence_queued, uint64_t user_data)} */
    public static int ndrmCrtcQueueSequence(int fd, int crtcId, int flags, long sequence, long sequence_queued, long user_data) {
        long __functionAddress = Functions.drmCrtcQueueSequence;
        return invokeJPJI(fd, crtcId, flags, sequence, sequence_queued, user_data, __functionAddress);
    }

    /** {@code int drmCrtcQueueSequence(int fd, uint32_t crtcId, uint32_t flags, uint64_t sequence, uint64_t * sequence_queued, uint64_t user_data)} */
    public static int drmCrtcQueueSequence(int fd, @NativeType("uint32_t") int crtcId, @NativeType("uint32_t") int flags, @NativeType("uint64_t") long sequence, @NativeType("uint64_t *") LongBuffer sequence_queued, @NativeType("uint64_t") long user_data) {
        return ndrmCrtcQueueSequence(fd, crtcId, flags, sequence, memAddress(sequence_queued), user_data);
    }

    // --- [ drmMap ] ---

    /** {@code int drmMap(int fd, drm_handle_t handle, drmSize size, drmAddressPtr address)} */
    public static int ndrmMap(int fd, int handle, int size, long address) {
        long __functionAddress = Functions.drmMap;
        return invokePI(fd, handle, size, address, __functionAddress);
    }

    /** {@code int drmMap(int fd, drm_handle_t handle, drmSize size, drmAddressPtr address)} */
    public static int drmMap(int fd, @NativeType("drm_handle_t") int handle, @NativeType("drmSize") int size, @NativeType("drmAddressPtr") ByteBuffer address) {
        if (CHECKS) {
            check(address, 1);
        }
        return ndrmMap(fd, handle, size, memAddress(address));
    }

    // --- [ drmUnmap ] ---

    /** {@code int drmUnmap(drmAddress address, drmSize size)} */
    public static int drmUnmap(@NativeType("drmAddress") long address, @NativeType("drmSize") int size) {
        long __functionAddress = Functions.drmUnmap;
        if (CHECKS) {
            check(address);
        }
        return invokePI(address, size, __functionAddress);
    }

    // --- [ drmGetBufInfo ] ---

    /** {@code drmBufInfoPtr drmGetBufInfo(int fd)} */
    @NativeType("drmBufInfoPtr")
    public static long drmGetBufInfo(int fd) {
        long __functionAddress = Functions.drmGetBufInfo;
        return invokeP(fd, __functionAddress);
    }

    // --- [ drmMapBufs ] ---

    /** {@code drmBufMapPtr drmMapBufs(int fd)} */
    @NativeType("drmBufMapPtr")
    public static long drmMapBufs(int fd) {
        long __functionAddress = Functions.drmMapBufs;
        return invokeP(fd, __functionAddress);
    }

    // --- [ drmUnmapBufs ] ---

    /** {@code int drmUnmapBufs(drmBufMapPtr bufs)} */
    public static int drmUnmapBufs(@NativeType("drmBufMapPtr") long bufs) {
        long __functionAddress = Functions.drmUnmapBufs;
        if (CHECKS) {
            check(bufs);
        }
        return invokePI(bufs, __functionAddress);
    }

    // --- [ drmDMA ] ---

    /** {@code int drmDMA(int fd, drmDMAReqPtr request)} */
    public static int drmDMA(int fd, @NativeType("drmDMAReqPtr") long request) {
        long __functionAddress = Functions.drmDMA;
        if (CHECKS) {
            check(request);
        }
        return invokePI(fd, request, __functionAddress);
    }

    // --- [ drmFreeBufs ] ---

    /** {@code int drmFreeBufs(int fd, int count, int * list)} */
    public static int ndrmFreeBufs(int fd, int count, long list) {
        long __functionAddress = Functions.drmFreeBufs;
        return invokePI(fd, count, list, __functionAddress);
    }

    /** {@code int drmFreeBufs(int fd, int count, int * list)} */
    public static int drmFreeBufs(int fd, int count, @NativeType("int *") IntBuffer list) {
        return ndrmFreeBufs(fd, count, memAddress(list));
    }

    // --- [ drmGetLock ] ---

    /** {@code int drmGetLock(int fd, drm_context_t context, drmLockFlags flags)} */
    public static int drmGetLock(int fd, @NativeType("drm_context_t") int context, @NativeType("drmLockFlags") int flags) {
        long __functionAddress = Functions.drmGetLock;
        return invokeI(fd, context, flags, __functionAddress);
    }

    // --- [ drmUnlock ] ---

    /** {@code int drmUnlock(int fd, drm_context_t context)} */
    public static int drmUnlock(int fd, @NativeType("drm_context_t") int context) {
        long __functionAddress = Functions.drmUnlock;
        return invokeI(fd, context, __functionAddress);
    }

    // --- [ drmFinish ] ---

    /** {@code int drmFinish(int fd, int context, drmLockFlags flags)} */
    public static int drmFinish(int fd, int context, @NativeType("drmLockFlags") int flags) {
        long __functionAddress = Functions.drmFinish;
        return invokeI(fd, context, flags, __functionAddress);
    }

    // --- [ drmGetContextPrivateMapping ] ---

    /** {@code int drmGetContextPrivateMapping(int fd, drm_context_t ctx_id, drm_handle_t * handle)} */
    public static int ndrmGetContextPrivateMapping(int fd, int ctx_id, long handle) {
        long __functionAddress = Functions.drmGetContextPrivateMapping;
        return invokePI(fd, ctx_id, handle, __functionAddress);
    }

    /** {@code int drmGetContextPrivateMapping(int fd, drm_context_t ctx_id, drm_handle_t * handle)} */
    public static int drmGetContextPrivateMapping(int fd, @NativeType("drm_context_t") int ctx_id, @NativeType("drm_handle_t *") IntBuffer handle) {
        return ndrmGetContextPrivateMapping(fd, ctx_id, memAddress(handle));
    }

    // --- [ drmAgpAcquire ] ---

    /** {@code int drmAgpAcquire(int fd)} */
    public static int drmAgpAcquire(int fd) {
        long __functionAddress = Functions.drmAgpAcquire;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmAgpRelease ] ---

    /** {@code int drmAgpRelease(int fd)} */
    public static int drmAgpRelease(int fd) {
        long __functionAddress = Functions.drmAgpRelease;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmAgpEnable ] ---

    /** {@code int drmAgpEnable(int fd, unsigned long mode)} */
    public static int drmAgpEnable(int fd, @NativeType("unsigned long") long mode) {
        long __functionAddress = Functions.drmAgpEnable;
        return invokeNI(fd, mode, __functionAddress);
    }

    // --- [ drmAgpAlloc ] ---

    /** {@code int drmAgpAlloc(int fd, unsigned long size, unsigned long type, unsigned long * address, drm_handle_t * handle)} */
    public static int ndrmAgpAlloc(int fd, long size, long type, long address, long handle) {
        long __functionAddress = Functions.drmAgpAlloc;
        return invokeNNPPI(fd, size, type, address, handle, __functionAddress);
    }

    /** {@code int drmAgpAlloc(int fd, unsigned long size, unsigned long type, unsigned long * address, drm_handle_t * handle)} */
    public static int drmAgpAlloc(int fd, @NativeType("unsigned long") long size, @NativeType("unsigned long") long type, @NativeType("unsigned long *") CLongBuffer address, @NativeType("drm_handle_t *") IntBuffer handle) {
        return ndrmAgpAlloc(fd, size, type, memAddress(address), memAddress(handle));
    }

    // --- [ drmAgpFree ] ---

    /** {@code int drmAgpFree(int fd, drm_handle_t handle)} */
    public static int drmAgpFree(int fd, @NativeType("drm_handle_t") int handle) {
        long __functionAddress = Functions.drmAgpFree;
        return invokeI(fd, handle, __functionAddress);
    }

    // --- [ drmAgpBind ] ---

    /** {@code int drmAgpBind(int fd, drm_handle_t handle, unsigned long offset)} */
    public static int drmAgpBind(int fd, @NativeType("drm_handle_t") int handle, @NativeType("unsigned long") long offset) {
        long __functionAddress = Functions.drmAgpBind;
        return invokeNI(fd, handle, offset, __functionAddress);
    }

    // --- [ drmAgpUnbind ] ---

    /** {@code int drmAgpUnbind(int fd, drm_handle_t handle)} */
    public static int drmAgpUnbind(int fd, @NativeType("drm_handle_t") int handle) {
        long __functionAddress = Functions.drmAgpUnbind;
        return invokeI(fd, handle, __functionAddress);
    }

    // --- [ drmAgpVersionMajor ] ---

    /** {@code int drmAgpVersionMajor(int fd)} */
    public static int drmAgpVersionMajor(int fd) {
        long __functionAddress = Functions.drmAgpVersionMajor;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmAgpVersionMinor ] ---

    /** {@code int drmAgpVersionMinor(int fd)} */
    public static int drmAgpVersionMinor(int fd) {
        long __functionAddress = Functions.drmAgpVersionMinor;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmAgpGetMode ] ---

    /** {@code unsigned long drmAgpGetMode(int fd)} */
    @NativeType("unsigned long")
    public static long drmAgpGetMode(int fd) {
        long __functionAddress = Functions.drmAgpGetMode;
        return invokeN(fd, __functionAddress);
    }

    // --- [ drmAgpBase ] ---

    /** {@code unsigned long drmAgpBase(int fd)} */
    @NativeType("unsigned long")
    public static long drmAgpBase(int fd) {
        long __functionAddress = Functions.drmAgpBase;
        return invokeN(fd, __functionAddress);
    }

    // --- [ drmAgpSize ] ---

    /** {@code unsigned long drmAgpSize(int fd)} */
    @NativeType("unsigned long")
    public static long drmAgpSize(int fd) {
        long __functionAddress = Functions.drmAgpSize;
        return invokeN(fd, __functionAddress);
    }

    // --- [ drmAgpMemoryUsed ] ---

    /** {@code unsigned long drmAgpMemoryUsed(int fd)} */
    @NativeType("unsigned long")
    public static long drmAgpMemoryUsed(int fd) {
        long __functionAddress = Functions.drmAgpMemoryUsed;
        return invokeN(fd, __functionAddress);
    }

    // --- [ drmAgpMemoryAvail ] ---

    /** {@code unsigned long drmAgpMemoryAvail(int fd)} */
    @NativeType("unsigned long")
    public static long drmAgpMemoryAvail(int fd) {
        long __functionAddress = Functions.drmAgpMemoryAvail;
        return invokeN(fd, __functionAddress);
    }

    // --- [ drmAgpVendorId ] ---

    /** {@code unsigned int drmAgpVendorId(int fd)} */
    @NativeType("unsigned int")
    public static int drmAgpVendorId(int fd) {
        long __functionAddress = Functions.drmAgpVendorId;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmAgpDeviceId ] ---

    /** {@code unsigned int drmAgpDeviceId(int fd)} */
    @NativeType("unsigned int")
    public static int drmAgpDeviceId(int fd) {
        long __functionAddress = Functions.drmAgpDeviceId;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmScatterGatherAlloc ] ---

    /** {@code int drmScatterGatherAlloc(int fd, unsigned long size, drm_handle_t * handle)} */
    public static int ndrmScatterGatherAlloc(int fd, long size, long handle) {
        long __functionAddress = Functions.drmScatterGatherAlloc;
        return invokeNPI(fd, size, handle, __functionAddress);
    }

    /** {@code int drmScatterGatherAlloc(int fd, unsigned long size, drm_handle_t * handle)} */
    public static int drmScatterGatherAlloc(int fd, @NativeType("unsigned long") long size, @NativeType("drm_handle_t *") IntBuffer handle) {
        return ndrmScatterGatherAlloc(fd, size, memAddress(handle));
    }

    // --- [ drmScatterGatherFree ] ---

    /** {@code int drmScatterGatherFree(int fd, drm_handle_t handle)} */
    public static int drmScatterGatherFree(int fd, @NativeType("drm_handle_t") int handle) {
        long __functionAddress = Functions.drmScatterGatherFree;
        return invokeI(fd, handle, __functionAddress);
    }

    // --- [ drmWaitVBlank ] ---

    /** {@code int drmWaitVBlank(int fd, drmVBlankPtr vbl)} */
    public static int drmWaitVBlank(int fd, @NativeType("drmVBlankPtr") long vbl) {
        long __functionAddress = Functions.drmWaitVBlank;
        if (CHECKS) {
            check(vbl);
        }
        return invokePI(fd, vbl, __functionAddress);
    }

    // --- [ drmSetServerInfo ] ---

    /** {@code void drmSetServerInfo(drmServerInfoPtr info)} */
    public static void drmSetServerInfo(@NativeType("drmServerInfoPtr") long info) {
        long __functionAddress = Functions.drmSetServerInfo;
        if (CHECKS) {
            check(info);
        }
        invokePV(info, __functionAddress);
    }

    // --- [ drmError ] ---

    /** {@code int drmError(int err, char const * label)} */
    public static int ndrmError(int err, long label) {
        long __functionAddress = Functions.drmError;
        return invokePI(err, label, __functionAddress);
    }

    /** {@code int drmError(int err, char const * label)} */
    public static int drmError(int err, @NativeType("char const *") ByteBuffer label) {
        if (CHECKS) {
            checkNT1(label);
        }
        return ndrmError(err, memAddress(label));
    }

    /** {@code int drmError(int err, char const * label)} */
    public static int drmError(int err, @NativeType("char const *") CharSequence label) {
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        try {
            stack.nUTF8(label, true);
            long labelEncoded = stack.getPointerAddress();
            return ndrmError(err, labelEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ drmMalloc ] ---

    /** {@code void * drmMalloc(int size)} */
    public static long ndrmMalloc(int size) {
        long __functionAddress = Functions.drmMalloc;
        return invokeP(size, __functionAddress);
    }

    /** {@code void * drmMalloc(int size)} */
    @NativeType("void *")
    public static @Nullable ByteBuffer drmMalloc(int size) {
        long __result = ndrmMalloc(size);
        return memByteBufferSafe(__result, size);
    }

    // --- [ drmFree ] ---

    /** {@code void drmFree(void * pt)} */
    public static void ndrmFree(long pt) {
        long __functionAddress = Functions.drmFree;
        invokePV(pt, __functionAddress);
    }

    /** {@code void drmFree(void * pt)} */
    public static void drmFree(@NativeType("void *") ByteBuffer pt) {
        ndrmFree(memAddress(pt));
    }

    // --- [ drmHashCreate ] ---

    /** {@code drmHashTable drmHashCreate(void)} */
    @NativeType("drmHashTable")
    public static long drmHashCreate() {
        long __functionAddress = Functions.drmHashCreate;
        return invokeP(__functionAddress);
    }

    // --- [ drmHashDestroy ] ---

    /** {@code int drmHashDestroy(drmHashTable t)} */
    public static int drmHashDestroy(@NativeType("drmHashTable") long t) {
        long __functionAddress = Functions.drmHashDestroy;
        if (CHECKS) {
            check(t);
        }
        return invokePI(t, __functionAddress);
    }

    // --- [ drmHashLookup ] ---

    /** {@code int drmHashLookup(drmHashTable t, unsigned long key, void ** value)} */
    public static int ndrmHashLookup(long t, long key, long value) {
        long __functionAddress = Functions.drmHashLookup;
        if (CHECKS) {
            check(t);
        }
        return invokePNPI(t, key, value, __functionAddress);
    }

    /** {@code int drmHashLookup(drmHashTable t, unsigned long key, void ** value)} */
    public static int drmHashLookup(@NativeType("drmHashTable") long t, @NativeType("unsigned long") long key, @NativeType("void **") PointerBuffer value) {
        return ndrmHashLookup(t, key, memAddress(value));
    }

    // --- [ drmHashInsert ] ---

    /** {@code int drmHashInsert(drmHashTable t, unsigned long key, void * value)} */
    public static int ndrmHashInsert(long t, long key, long value) {
        long __functionAddress = Functions.drmHashInsert;
        if (CHECKS) {
            check(t);
        }
        return invokePNPI(t, key, value, __functionAddress);
    }

    /** {@code int drmHashInsert(drmHashTable t, unsigned long key, void * value)} */
    public static int drmHashInsert(@NativeType("drmHashTable") long t, @NativeType("unsigned long") long key, @NativeType("void *") ByteBuffer value) {
        return ndrmHashInsert(t, key, memAddress(value));
    }

    // --- [ drmHashDelete ] ---

    /** {@code int drmHashDelete(drmHashTable t, unsigned long key)} */
    public static int drmHashDelete(@NativeType("drmHashTable") long t, @NativeType("unsigned long") long key) {
        long __functionAddress = Functions.drmHashDelete;
        if (CHECKS) {
            check(t);
        }
        return invokePNI(t, key, __functionAddress);
    }

    // --- [ drmHashFirst ] ---

    /** {@code int drmHashFirst(drmHashTable t, unsigned long * key, void ** value)} */
    public static int ndrmHashFirst(long t, long key, long value) {
        long __functionAddress = Functions.drmHashFirst;
        if (CHECKS) {
            check(t);
        }
        return invokePPPI(t, key, value, __functionAddress);
    }

    /** {@code int drmHashFirst(drmHashTable t, unsigned long * key, void ** value)} */
    public static int drmHashFirst(@NativeType("drmHashTable") long t, @NativeType("unsigned long *") CLongBuffer key, @NativeType("void **") PointerBuffer value) {
        return ndrmHashFirst(t, memAddress(key), memAddress(value));
    }

    // --- [ drmHashNext ] ---

    /** {@code int drmHashNext(drmHashTable t, unsigned long * key, void ** value)} */
    public static int ndrmHashNext(long t, long key, long value) {
        long __functionAddress = Functions.drmHashNext;
        if (CHECKS) {
            check(t);
        }
        return invokePPPI(t, key, value, __functionAddress);
    }

    /** {@code int drmHashNext(drmHashTable t, unsigned long * key, void ** value)} */
    public static int drmHashNext(@NativeType("drmHashTable") long t, @NativeType("unsigned long *") CLongBuffer key, @NativeType("void **") PointerBuffer value) {
        return ndrmHashNext(t, memAddress(key), memAddress(value));
    }

    // --- [ drmRandomCreate ] ---

    /** {@code drmRandomState drmRandomCreate(unsigned long seed)} */
    @NativeType("drmRandomState")
    public static long drmRandomCreate(@NativeType("unsigned long") long seed) {
        long __functionAddress = Functions.drmRandomCreate;
        return invokeNP(seed, __functionAddress);
    }

    // --- [ drmRandomDestroy ] ---

    /** {@code int drmRandomDestroy(drmRandomState state)} */
    public static int drmRandomDestroy(@NativeType("drmRandomState") long state) {
        long __functionAddress = Functions.drmRandomDestroy;
        if (CHECKS) {
            check(state);
        }
        return invokePI(state, __functionAddress);
    }

    // --- [ drmRandom ] ---

    /** {@code unsigned long drmRandom(drmRandomState state)} */
    @NativeType("unsigned long")
    public static long drmRandom(@NativeType("drmRandomState") long state) {
        long __functionAddress = Functions.drmRandom;
        if (CHECKS) {
            check(state);
        }
        return invokePN(state, __functionAddress);
    }

    // --- [ drmRandomDouble ] ---

    /** {@code double drmRandomDouble(drmRandomState state)} */
    public static double drmRandomDouble(@NativeType("drmRandomState") long state) {
        long __functionAddress = Functions.drmRandomDouble;
        if (CHECKS) {
            check(state);
        }
        return invokePD(state, __functionAddress);
    }

    // --- [ drmSLCreate ] ---

    /** {@code drmSLTable drmSLCreate(void)} */
    @NativeType("drmSLTable")
    public static long drmSLCreate() {
        long __functionAddress = Functions.drmSLCreate;
        return invokeP(__functionAddress);
    }

    // --- [ drmSLDestroy ] ---

    /** {@code int drmSLDestroy(drmSLTable l)} */
    public static int drmSLDestroy(@NativeType("drmSLTable") long l) {
        long __functionAddress = Functions.drmSLDestroy;
        if (CHECKS) {
            check(l);
        }
        return invokePI(l, __functionAddress);
    }

    // --- [ drmSLLookup ] ---

    /** {@code int drmSLLookup(drmSLTable l, unsigned long key, void ** value)} */
    public static int ndrmSLLookup(long l, long key, long value) {
        long __functionAddress = Functions.drmSLLookup;
        if (CHECKS) {
            check(l);
        }
        return invokePNPI(l, key, value, __functionAddress);
    }

    /** {@code int drmSLLookup(drmSLTable l, unsigned long key, void ** value)} */
    public static int drmSLLookup(@NativeType("drmSLTable") long l, @NativeType("unsigned long") long key, @NativeType("void **") PointerBuffer value) {
        return ndrmSLLookup(l, key, memAddress(value));
    }

    // --- [ drmSLInsert ] ---

    /** {@code int drmSLInsert(drmSLTable l, unsigned long key, void * value)} */
    public static int ndrmSLInsert(long l, long key, long value) {
        long __functionAddress = Functions.drmSLInsert;
        if (CHECKS) {
            check(l);
        }
        return invokePNPI(l, key, value, __functionAddress);
    }

    /** {@code int drmSLInsert(drmSLTable l, unsigned long key, void * value)} */
    public static int drmSLInsert(@NativeType("drmSLTable") long l, @NativeType("unsigned long") long key, @NativeType("void *") ByteBuffer value) {
        return ndrmSLInsert(l, key, memAddress(value));
    }

    // --- [ drmSLDelete ] ---

    /** {@code int drmSLDelete(drmSLTable l, unsigned long key)} */
    public static int drmSLDelete(@NativeType("drmSLTable") long l, @NativeType("unsigned long") long key) {
        long __functionAddress = Functions.drmSLDelete;
        if (CHECKS) {
            check(l);
        }
        return invokePNI(l, key, __functionAddress);
    }

    // --- [ drmSLNext ] ---

    /** {@code int drmSLNext(drmSLTable l, unsigned long * key, void ** value)} */
    public static int ndrmSLNext(long l, long key, long value) {
        long __functionAddress = Functions.drmSLNext;
        if (CHECKS) {
            check(l);
        }
        return invokePPPI(l, key, value, __functionAddress);
    }

    /** {@code int drmSLNext(drmSLTable l, unsigned long * key, void ** value)} */
    public static int drmSLNext(@NativeType("drmSLTable") long l, @NativeType("unsigned long *") CLongBuffer key, @NativeType("void **") PointerBuffer value) {
        return ndrmSLNext(l, memAddress(key), memAddress(value));
    }

    // --- [ drmSLFirst ] ---

    /** {@code int drmSLFirst(drmSLTable l, unsigned long * key, void ** value)} */
    public static int ndrmSLFirst(long l, long key, long value) {
        long __functionAddress = Functions.drmSLFirst;
        if (CHECKS) {
            check(l);
        }
        return invokePPPI(l, key, value, __functionAddress);
    }

    /** {@code int drmSLFirst(drmSLTable l, unsigned long * key, void ** value)} */
    public static int drmSLFirst(@NativeType("drmSLTable") long l, @NativeType("unsigned long *") CLongBuffer key, @NativeType("void **") PointerBuffer value) {
        return ndrmSLFirst(l, memAddress(key), memAddress(value));
    }

    // --- [ drmSLDump ] ---

    /** {@code void drmSLDump(drmSLTable l)} */
    public static void drmSLDump(@NativeType("drmSLTable") long l) {
        long __functionAddress = Functions.drmSLDump;
        if (CHECKS) {
            check(l);
        }
        invokePV(l, __functionAddress);
    }

    // --- [ drmSLLookupNeighbors ] ---

    /** {@code int drmSLLookupNeighbors(drmSLTable l, unsigned long key, unsigned long * prev_key, void ** prev_value, unsigned long * next_key, void ** next_value)} */
    public static int ndrmSLLookupNeighbors(long l, long key, long prev_key, long prev_value, long next_key, long next_value) {
        long __functionAddress = Functions.drmSLLookupNeighbors;
        if (CHECKS) {
            check(l);
        }
        return invokePNPPPPI(l, key, prev_key, prev_value, next_key, next_value, __functionAddress);
    }

    /** {@code int drmSLLookupNeighbors(drmSLTable l, unsigned long key, unsigned long * prev_key, void ** prev_value, unsigned long * next_key, void ** next_value)} */
    public static int drmSLLookupNeighbors(@NativeType("drmSLTable") long l, @NativeType("unsigned long") long key, @NativeType("unsigned long *") CLongBuffer prev_key, @NativeType("void **") PointerBuffer prev_value, @NativeType("unsigned long *") CLongBuffer next_key, @NativeType("void **") PointerBuffer next_value) {
        return ndrmSLLookupNeighbors(l, key, memAddress(prev_key), memAddress(prev_value), memAddress(next_key), memAddress(next_value));
    }

    // --- [ drmOpenOnce ] ---

    /** {@code int drmOpenOnce(void * unused, char const * BusID, int * newlyopened)} */
    public static int ndrmOpenOnce(long unused, long BusID, long newlyopened) {
        long __functionAddress = Functions.drmOpenOnce;
        return invokePPPI(unused, BusID, newlyopened, __functionAddress);
    }

    /** {@code int drmOpenOnce(void * unused, char const * BusID, int * newlyopened)} */
    public static int drmOpenOnce(@NativeType("void *") ByteBuffer unused, @NativeType("char const *") ByteBuffer BusID, @NativeType("int *") IntBuffer newlyopened) {
        if (CHECKS) {
            checkNT1(BusID);
        }
        return ndrmOpenOnce(memAddress(unused), memAddress(BusID), memAddress(newlyopened));
    }

    /** {@code int drmOpenOnce(void * unused, char const * BusID, int * newlyopened)} */
    public static int drmOpenOnce(@NativeType("void *") ByteBuffer unused, @NativeType("char const *") CharSequence BusID, @NativeType("int *") IntBuffer newlyopened) {
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        try {
            stack.nUTF8(BusID, true);
            long BusIDEncoded = stack.getPointerAddress();
            return ndrmOpenOnce(memAddress(unused), BusIDEncoded, memAddress(newlyopened));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ drmOpenOnceWithType ] ---

    /** {@code int drmOpenOnceWithType(char const * BusID, int * newlyopened, int type)} */
    public static int ndrmOpenOnceWithType(long BusID, long newlyopened, int type) {
        long __functionAddress = Functions.drmOpenOnceWithType;
        return invokePPI(BusID, newlyopened, type, __functionAddress);
    }

    /** {@code int drmOpenOnceWithType(char const * BusID, int * newlyopened, int type)} */
    public static int drmOpenOnceWithType(@NativeType("char const *") ByteBuffer BusID, @NativeType("int *") IntBuffer newlyopened, int type) {
        if (CHECKS) {
            checkNT1(BusID);
        }
        return ndrmOpenOnceWithType(memAddress(BusID), memAddress(newlyopened), type);
    }

    /** {@code int drmOpenOnceWithType(char const * BusID, int * newlyopened, int type)} */
    public static int drmOpenOnceWithType(@NativeType("char const *") CharSequence BusID, @NativeType("int *") IntBuffer newlyopened, int type) {
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        try {
            stack.nUTF8(BusID, true);
            long BusIDEncoded = stack.getPointerAddress();
            return ndrmOpenOnceWithType(BusIDEncoded, memAddress(newlyopened), type);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ drmCloseOnce ] ---

    /** {@code void drmCloseOnce(int fd)} */
    public static void drmCloseOnce(int fd) {
        long __functionAddress = Functions.drmCloseOnce;
        invokeV(fd, __functionAddress);
    }

    // --- [ drmSetMaster ] ---

    /** {@code int drmSetMaster(int fd)} */
    public static int drmSetMaster(int fd) {
        long __functionAddress = Functions.drmSetMaster;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmDropMaster ] ---

    /** {@code int drmDropMaster(int fd)} */
    public static int drmDropMaster(int fd) {
        long __functionAddress = Functions.drmDropMaster;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmIsMaster ] ---

    /** {@code int drmIsMaster(int fd)} */
    public static int drmIsMaster(int fd) {
        long __functionAddress = Functions.drmIsMaster;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmHandleEvent ] ---

    /** {@code int drmHandleEvent(int fd, drmEventContextPtr evctx)} */
    public static int drmHandleEvent(int fd, @NativeType("drmEventContextPtr") long evctx) {
        long __functionAddress = Functions.drmHandleEvent;
        if (CHECKS) {
            check(evctx);
        }
        return invokePI(fd, evctx, __functionAddress);
    }

    // --- [ drmGetDeviceNameFromFd ] ---

    /** {@code char * drmGetDeviceNameFromFd(int fd)} */
    public static long ndrmGetDeviceNameFromFd(int fd) {
        long __functionAddress = Functions.drmGetDeviceNameFromFd;
        return invokeP(fd, __functionAddress);
    }

    /** {@code char * drmGetDeviceNameFromFd(int fd)} */
    @NativeType("char *")
    public static @Nullable String drmGetDeviceNameFromFd(int fd) {
        long __result = ndrmGetDeviceNameFromFd(fd);
        return memUTF8Safe(__result);
    }

    // --- [ drmGetDeviceNameFromFd2 ] ---

    /** {@code char * drmGetDeviceNameFromFd2(int fd)} */
    public static long ndrmGetDeviceNameFromFd2(int fd) {
        long __functionAddress = Functions.drmGetDeviceNameFromFd2;
        return invokeP(fd, __functionAddress);
    }

    /** {@code char * drmGetDeviceNameFromFd2(int fd)} */
    @NativeType("char *")
    public static @Nullable String drmGetDeviceNameFromFd2(int fd) {
        long __result = ndrmGetDeviceNameFromFd2(fd);
        return memUTF8Safe(__result);
    }

    // --- [ drmGetNodeTypeFromFd ] ---

    /** {@code int drmGetNodeTypeFromFd(int fd)} */
    public static int drmGetNodeTypeFromFd(int fd) {
        long __functionAddress = Functions.drmGetNodeTypeFromFd;
        return invokeI(fd, __functionAddress);
    }

    // --- [ drmPrimeHandleToFD ] ---

    /** {@code int drmPrimeHandleToFD(int fd, uint32_t handle, uint32_t flags, int * prime_fd)} */
    public static int ndrmPrimeHandleToFD(int fd, int handle, int flags, long prime_fd) {
        long __functionAddress = Functions.drmPrimeHandleToFD;
        return invokePI(fd, handle, flags, prime_fd, __functionAddress);
    }

    /** {@code int drmPrimeHandleToFD(int fd, uint32_t handle, uint32_t flags, int * prime_fd)} */
    public static int drmPrimeHandleToFD(int fd, @NativeType("uint32_t") int handle, @NativeType("uint32_t") int flags, @NativeType("int *") IntBuffer prime_fd) {
        return ndrmPrimeHandleToFD(fd, handle, flags, memAddress(prime_fd));
    }

    // --- [ drmPrimeFDToHandle ] ---

    /** {@code int drmPrimeFDToHandle(int fd, int prime_fd, uint32_t * handle)} */
    public static int ndrmPrimeFDToHandle(int fd, int prime_fd, long handle) {
        long __functionAddress = Functions.drmPrimeFDToHandle;
        return invokePI(fd, prime_fd, handle, __functionAddress);
    }

    /** {@code int drmPrimeFDToHandle(int fd, int prime_fd, uint32_t * handle)} */
    public static int drmPrimeFDToHandle(int fd, int prime_fd, @NativeType("uint32_t *") IntBuffer handle) {
        return ndrmPrimeFDToHandle(fd, prime_fd, memAddress(handle));
    }

    // --- [ drmCloseBufferHandle ] ---

    /** {@code int drmCloseBufferHandle(int fd, uint32_t handle)} */
    public static int drmCloseBufferHandle(int fd, @NativeType("uint32_t") int handle) {
        long __functionAddress = Functions.drmCloseBufferHandle;
        return invokeI(fd, handle, __functionAddress);
    }

    // --- [ drmGetPrimaryDeviceNameFromFd ] ---

    /** {@code char * drmGetPrimaryDeviceNameFromFd(int fd)} */
    public static long ndrmGetPrimaryDeviceNameFromFd(int fd) {
        long __functionAddress = Functions.drmGetPrimaryDeviceNameFromFd;
        return invokeP(fd, __functionAddress);
    }

    /** {@code char * drmGetPrimaryDeviceNameFromFd(int fd)} */
    @NativeType("char *")
    public static @Nullable String drmGetPrimaryDeviceNameFromFd(int fd) {
        long __result = ndrmGetPrimaryDeviceNameFromFd(fd);
        return memUTF8Safe(__result);
    }

    // --- [ drmGetRenderDeviceNameFromFd ] ---

    /** {@code char * drmGetRenderDeviceNameFromFd(int fd)} */
    public static long ndrmGetRenderDeviceNameFromFd(int fd) {
        long __functionAddress = Functions.drmGetRenderDeviceNameFromFd;
        return invokeP(fd, __functionAddress);
    }

    /** {@code char * drmGetRenderDeviceNameFromFd(int fd)} */
    @NativeType("char *")
    public static @Nullable String drmGetRenderDeviceNameFromFd(int fd) {
        long __result = ndrmGetRenderDeviceNameFromFd(fd);
        return memUTF8Safe(__result);
    }

    // --- [ drmGetDevice ] ---

    /** {@code int drmGetDevice(int fd, drmDevicePtr * device)} */
    public static int ndrmGetDevice(int fd, long device) {
        long __functionAddress = Functions.drmGetDevice;
        return invokePI(fd, device, __functionAddress);
    }

    /** {@code int drmGetDevice(int fd, drmDevicePtr * device)} */
    public static int drmGetDevice(int fd, @NativeType("drmDevicePtr *") PointerBuffer device) {
        return ndrmGetDevice(fd, memAddress(device));
    }

    // --- [ drmFreeDevice ] ---

    /** {@code void drmFreeDevice(drmDevicePtr * device)} */
    public static void ndrmFreeDevice(long device) {
        long __functionAddress = Functions.drmFreeDevice;
        invokePV(device, __functionAddress);
    }

    /** {@code void drmFreeDevice(drmDevicePtr * device)} */
    public static void drmFreeDevice(@NativeType("drmDevicePtr *") PointerBuffer device) {
        ndrmFreeDevice(memAddress(device));
    }

    // --- [ drmGetDevices ] ---

    /** {@code int drmGetDevices(drmDevicePtr * devices, int max_devices)} */
    public static int ndrmGetDevices(long devices, int max_devices) {
        long __functionAddress = Functions.drmGetDevices;
        return invokePI(devices, max_devices, __functionAddress);
    }

    /** {@code int drmGetDevices(drmDevicePtr * devices, int max_devices)} */
    public static int drmGetDevices(@NativeType("drmDevicePtr *") PointerBuffer devices, int max_devices) {
        return ndrmGetDevices(memAddress(devices), max_devices);
    }

    // --- [ drmFreeDevices ] ---

    /** {@code void drmFreeDevices(drmDevicePtr * devices, int count)} */
    public static void ndrmFreeDevices(long devices, int count) {
        long __functionAddress = Functions.drmFreeDevices;
        invokePV(devices, count, __functionAddress);
    }

    /** {@code void drmFreeDevices(drmDevicePtr * devices, int count)} */
    public static void drmFreeDevices(@NativeType("drmDevicePtr *") PointerBuffer devices, int count) {
        ndrmFreeDevices(memAddress(devices), count);
    }

    // --- [ drmGetDevice2 ] ---

    /** {@code int drmGetDevice2(int fd, uint32_t flags, drmDevicePtr * device)} */
    public static int ndrmGetDevice2(int fd, int flags, long device) {
        long __functionAddress = Functions.drmGetDevice2;
        return invokePI(fd, flags, device, __functionAddress);
    }

    /** {@code int drmGetDevice2(int fd, uint32_t flags, drmDevicePtr * device)} */
    public static int drmGetDevice2(int fd, @NativeType("uint32_t") int flags, @NativeType("drmDevicePtr *") PointerBuffer device) {
        return ndrmGetDevice2(fd, flags, memAddress(device));
    }

    // --- [ drmGetDevices2 ] ---

    /** {@code int drmGetDevices2(uint32_t flags, drmDevicePtr * devices, int max_devices)} */
    public static int ndrmGetDevices2(int flags, long devices, int max_devices) {
        long __functionAddress = Functions.drmGetDevices2;
        return invokePI(flags, devices, max_devices, __functionAddress);
    }

    /** {@code int drmGetDevices2(uint32_t flags, drmDevicePtr * devices, int max_devices)} */
    public static int drmGetDevices2(@NativeType("uint32_t") int flags, @NativeType("drmDevicePtr *") PointerBuffer devices, int max_devices) {
        return ndrmGetDevices2(flags, memAddress(devices), max_devices);
    }

    // --- [ drmGetDeviceFromDevId ] ---

    /** {@code int drmGetDeviceFromDevId(dev_t dev_id, uint32_t flags, drmDevicePtr * device)} */
    public static int ndrmGetDeviceFromDevId(long dev_id, int flags, long device) {
        long __functionAddress = Functions.drmGetDeviceFromDevId;
        return invokeJPI(dev_id, flags, device, __functionAddress);
    }

    /** {@code int drmGetDeviceFromDevId(dev_t dev_id, uint32_t flags, drmDevicePtr * device)} */
    public static int drmGetDeviceFromDevId(@NativeType("dev_t") long dev_id, @NativeType("uint32_t") int flags, @NativeType("drmDevicePtr *") PointerBuffer device) {
        return ndrmGetDeviceFromDevId(dev_id, flags, memAddress(device));
    }

    // --- [ drmGetNodeTypeFromDevId ] ---

    /** {@code int drmGetNodeTypeFromDevId(dev_t devid)} */
    public static int drmGetNodeTypeFromDevId(@NativeType("dev_t") long devid) {
        long __functionAddress = Functions.drmGetNodeTypeFromDevId;
        return invokeJI(devid, __functionAddress);
    }

    // --- [ drmDevicesEqual ] ---

    /** {@code int drmDevicesEqual(drmDevicePtr a, drmDevicePtr b)} */
    public static int drmDevicesEqual(@NativeType("drmDevicePtr") long a, @NativeType("drmDevicePtr") long b) {
        long __functionAddress = Functions.drmDevicesEqual;
        if (CHECKS) {
            check(a);
            check(b);
        }
        return invokePPI(a, b, __functionAddress);
    }

    // --- [ drmSyncobjCreate ] ---

    /** {@code int drmSyncobjCreate(int fd, uint32_t flags, uint32_t * handle)} */
    public static int ndrmSyncobjCreate(int fd, int flags, long handle) {
        long __functionAddress = Functions.drmSyncobjCreate;
        return invokePI(fd, flags, handle, __functionAddress);
    }

    /** {@code int drmSyncobjCreate(int fd, uint32_t flags, uint32_t * handle)} */
    public static int drmSyncobjCreate(int fd, @NativeType("uint32_t") int flags, @NativeType("uint32_t *") IntBuffer handle) {
        return ndrmSyncobjCreate(fd, flags, memAddress(handle));
    }

    // --- [ drmSyncobjDestroy ] ---

    /** {@code int drmSyncobjDestroy(int fd, uint32_t handle)} */
    public static int drmSyncobjDestroy(int fd, @NativeType("uint32_t") int handle) {
        long __functionAddress = Functions.drmSyncobjDestroy;
        return invokeI(fd, handle, __functionAddress);
    }

    // --- [ drmSyncobjHandleToFD ] ---

    /** {@code int drmSyncobjHandleToFD(int fd, uint32_t handle, int * obj_fd)} */
    public static int ndrmSyncobjHandleToFD(int fd, int handle, long obj_fd) {
        long __functionAddress = Functions.drmSyncobjHandleToFD;
        return invokePI(fd, handle, obj_fd, __functionAddress);
    }

    /** {@code int drmSyncobjHandleToFD(int fd, uint32_t handle, int * obj_fd)} */
    public static int drmSyncobjHandleToFD(int fd, @NativeType("uint32_t") int handle, @NativeType("int *") IntBuffer obj_fd) {
        return ndrmSyncobjHandleToFD(fd, handle, memAddress(obj_fd));
    }

    // --- [ drmSyncobjFDToHandle ] ---

    /** {@code int drmSyncobjFDToHandle(int fd, int obj_fd, uint32_t * handle)} */
    public static int ndrmSyncobjFDToHandle(int fd, int obj_fd, long handle) {
        long __functionAddress = Functions.drmSyncobjFDToHandle;
        return invokePI(fd, obj_fd, handle, __functionAddress);
    }

    /** {@code int drmSyncobjFDToHandle(int fd, int obj_fd, uint32_t * handle)} */
    public static int drmSyncobjFDToHandle(int fd, int obj_fd, @NativeType("uint32_t *") IntBuffer handle) {
        return ndrmSyncobjFDToHandle(fd, obj_fd, memAddress(handle));
    }

    // --- [ drmSyncobjImportSyncFile ] ---

    /** {@code int drmSyncobjImportSyncFile(int fd, uint32_t handle, int sync_file_fd)} */
    public static int drmSyncobjImportSyncFile(int fd, @NativeType("uint32_t") int handle, int sync_file_fd) {
        long __functionAddress = Functions.drmSyncobjImportSyncFile;
        return invokeI(fd, handle, sync_file_fd, __functionAddress);
    }

    // --- [ drmSyncobjExportSyncFile ] ---

    /** {@code int drmSyncobjExportSyncFile(int fd, uint32_t handle, int * sync_file_fd)} */
    public static int ndrmSyncobjExportSyncFile(int fd, int handle, long sync_file_fd) {
        long __functionAddress = Functions.drmSyncobjExportSyncFile;
        return invokePI(fd, handle, sync_file_fd, __functionAddress);
    }

    /** {@code int drmSyncobjExportSyncFile(int fd, uint32_t handle, int * sync_file_fd)} */
    public static int drmSyncobjExportSyncFile(int fd, @NativeType("uint32_t") int handle, @NativeType("int *") IntBuffer sync_file_fd) {
        return ndrmSyncobjExportSyncFile(fd, handle, memAddress(sync_file_fd));
    }

    // --- [ drmSyncobjWait ] ---

    /** {@code int drmSyncobjWait(int fd, uint32_t * handles, unsigned int num_handles, int64_t timeout_nsec, unsigned int flags, uint32_t * first_signaled)} */
    public static int ndrmSyncobjWait(int fd, long handles, int num_handles, long timeout_nsec, int flags, long first_signaled) {
        long __functionAddress = Functions.drmSyncobjWait;
        return invokePJPI(fd, handles, num_handles, timeout_nsec, flags, first_signaled, __functionAddress);
    }

    /** {@code int drmSyncobjWait(int fd, uint32_t * handles, unsigned int num_handles, int64_t timeout_nsec, unsigned int flags, uint32_t * first_signaled)} */
    public static int drmSyncobjWait(int fd, @NativeType("uint32_t *") IntBuffer handles, @NativeType("unsigned int") int num_handles, @NativeType("int64_t") long timeout_nsec, @NativeType("unsigned int") int flags, @NativeType("uint32_t *") IntBuffer first_signaled) {
        return ndrmSyncobjWait(fd, memAddress(handles), num_handles, timeout_nsec, flags, memAddress(first_signaled));
    }

    // --- [ drmSyncobjReset ] ---

    /** {@code int drmSyncobjReset(int fd, uint32_t const * handles, uint32_t handle_count)} */
    public static int ndrmSyncobjReset(int fd, long handles, int handle_count) {
        long __functionAddress = Functions.drmSyncobjReset;
        return invokePI(fd, handles, handle_count, __functionAddress);
    }

    /** {@code int drmSyncobjReset(int fd, uint32_t const * handles, uint32_t handle_count)} */
    public static int drmSyncobjReset(int fd, @NativeType("uint32_t const *") IntBuffer handles, @NativeType("uint32_t") int handle_count) {
        return ndrmSyncobjReset(fd, memAddress(handles), handle_count);
    }

    // --- [ drmSyncobjSignal ] ---

    /** {@code int drmSyncobjSignal(int fd, uint32_t const * handles, uint32_t handle_count)} */
    public static int ndrmSyncobjSignal(int fd, long handles, int handle_count) {
        long __functionAddress = Functions.drmSyncobjSignal;
        return invokePI(fd, handles, handle_count, __functionAddress);
    }

    /** {@code int drmSyncobjSignal(int fd, uint32_t const * handles, uint32_t handle_count)} */
    public static int drmSyncobjSignal(int fd, @NativeType("uint32_t const *") IntBuffer handles, @NativeType("uint32_t") int handle_count) {
        return ndrmSyncobjSignal(fd, memAddress(handles), handle_count);
    }

    // --- [ drmSyncobjTimelineSignal ] ---

    /** {@code int drmSyncobjTimelineSignal(int fd, uint32_t const * handles, uint64_t * points, uint32_t handle_count)} */
    public static int ndrmSyncobjTimelineSignal(int fd, long handles, long points, int handle_count) {
        long __functionAddress = Functions.drmSyncobjTimelineSignal;
        return invokePPI(fd, handles, points, handle_count, __functionAddress);
    }

    /** {@code int drmSyncobjTimelineSignal(int fd, uint32_t const * handles, uint64_t * points, uint32_t handle_count)} */
    public static int drmSyncobjTimelineSignal(int fd, @NativeType("uint32_t const *") IntBuffer handles, @NativeType("uint64_t *") LongBuffer points, @NativeType("uint32_t") int handle_count) {
        return ndrmSyncobjTimelineSignal(fd, memAddress(handles), memAddress(points), handle_count);
    }

    // --- [ drmSyncobjTimelineWait ] ---

    /** {@code int drmSyncobjTimelineWait(int fd, uint32_t * handles, uint64_t * points, unsigned int num_handles, int64_t timeout_nsec, unsigned int flags, uint32_t * first_signaled)} */
    public static int ndrmSyncobjTimelineWait(int fd, long handles, long points, int num_handles, long timeout_nsec, int flags, long first_signaled) {
        long __functionAddress = Functions.drmSyncobjTimelineWait;
        return invokePPJPI(fd, handles, points, num_handles, timeout_nsec, flags, first_signaled, __functionAddress);
    }

    /** {@code int drmSyncobjTimelineWait(int fd, uint32_t * handles, uint64_t * points, unsigned int num_handles, int64_t timeout_nsec, unsigned int flags, uint32_t * first_signaled)} */
    public static int drmSyncobjTimelineWait(int fd, @NativeType("uint32_t *") IntBuffer handles, @NativeType("uint64_t *") LongBuffer points, @NativeType("unsigned int") int num_handles, @NativeType("int64_t") long timeout_nsec, @NativeType("unsigned int") int flags, @NativeType("uint32_t *") IntBuffer first_signaled) {
        return ndrmSyncobjTimelineWait(fd, memAddress(handles), memAddress(points), num_handles, timeout_nsec, flags, memAddress(first_signaled));
    }

    // --- [ drmSyncobjQuery ] ---

    /** {@code int drmSyncobjQuery(int fd, uint32_t * handles, uint64_t * points, uint32_t handle_count)} */
    public static int ndrmSyncobjQuery(int fd, long handles, long points, int handle_count) {
        long __functionAddress = Functions.drmSyncobjQuery;
        return invokePPI(fd, handles, points, handle_count, __functionAddress);
    }

    /** {@code int drmSyncobjQuery(int fd, uint32_t * handles, uint64_t * points, uint32_t handle_count)} */
    public static int drmSyncobjQuery(int fd, @NativeType("uint32_t *") IntBuffer handles, @NativeType("uint64_t *") LongBuffer points, @NativeType("uint32_t") int handle_count) {
        return ndrmSyncobjQuery(fd, memAddress(handles), memAddress(points), handle_count);
    }

    // --- [ drmSyncobjQuery2 ] ---

    /** {@code int drmSyncobjQuery2(int fd, uint32_t * handles, uint64_t * points, uint32_t handle_count, uint32_t flags)} */
    public static int ndrmSyncobjQuery2(int fd, long handles, long points, int handle_count, int flags) {
        long __functionAddress = Functions.drmSyncobjQuery2;
        return invokePPI(fd, handles, points, handle_count, flags, __functionAddress);
    }

    /** {@code int drmSyncobjQuery2(int fd, uint32_t * handles, uint64_t * points, uint32_t handle_count, uint32_t flags)} */
    public static int drmSyncobjQuery2(int fd, @NativeType("uint32_t *") IntBuffer handles, @NativeType("uint64_t *") LongBuffer points, @NativeType("uint32_t") int handle_count, @NativeType("uint32_t") int flags) {
        return ndrmSyncobjQuery2(fd, memAddress(handles), memAddress(points), handle_count, flags);
    }

    // --- [ drmSyncobjTransfer ] ---

    /** {@code int drmSyncobjTransfer(int fd, uint32_t dst_handle, uint64_t dst_point, uint32_t src_handle, uint64_t src_point, uint32_t flags)} */
    public static int drmSyncobjTransfer(int fd, @NativeType("uint32_t") int dst_handle, @NativeType("uint64_t") long dst_point, @NativeType("uint32_t") int src_handle, @NativeType("uint64_t") long src_point, @NativeType("uint32_t") int flags) {
        long __functionAddress = Functions.drmSyncobjTransfer;
        return invokeJJI(fd, dst_handle, dst_point, src_handle, src_point, flags, __functionAddress);
    }

    // --- [ drmSyncobjEventfd ] ---

    /** {@code int drmSyncobjEventfd(int fd, uint32_t handle, uint64_t point, int ev_fd, uint32_t flags)} */
    public static int drmSyncobjEventfd(int fd, @NativeType("uint32_t") int handle, @NativeType("uint64_t") long point, int ev_fd, @NativeType("uint32_t") int flags) {
        long __functionAddress = Functions.drmSyncobjEventfd;
        return invokeJI(fd, handle, point, ev_fd, flags, __functionAddress);
    }

    // --- [ drmGetFormatModifierVendor ] ---

    /** {@code char * drmGetFormatModifierVendor(uint64_t modifier)} */
    public static long ndrmGetFormatModifierVendor(long modifier) {
        long __functionAddress = Functions.drmGetFormatModifierVendor;
        return invokeJP(modifier, __functionAddress);
    }

    /** {@code char * drmGetFormatModifierVendor(uint64_t modifier)} */
    @NativeType("char *")
    public static @Nullable String drmGetFormatModifierVendor(@NativeType("uint64_t") long modifier) {
        long __result = ndrmGetFormatModifierVendor(modifier);
        return memUTF8Safe(__result);
    }

    // --- [ drmGetFormatModifierName ] ---

    /** {@code char * drmGetFormatModifierName(uint64_t modifier)} */
    public static long ndrmGetFormatModifierName(long modifier) {
        long __functionAddress = Functions.drmGetFormatModifierName;
        return invokeJP(modifier, __functionAddress);
    }

    /** {@code char * drmGetFormatModifierName(uint64_t modifier)} */
    @NativeType("char *")
    public static @Nullable String drmGetFormatModifierName(@NativeType("uint64_t") long modifier) {
        long __result = ndrmGetFormatModifierName(modifier);
        return memUTF8Safe(__result);
    }

    // --- [ drmGetFormatName ] ---

    /** {@code char * drmGetFormatName(uint32_t format)} */
    public static long ndrmGetFormatName(int format) {
        long __functionAddress = Functions.drmGetFormatName;
        return invokeP(format, __functionAddress);
    }

    /** {@code char * drmGetFormatName(uint32_t format)} */
    @NativeType("char *")
    public static @Nullable String drmGetFormatName(@NativeType("uint32_t") int format) {
        long __result = ndrmGetFormatName(format);
        return memUTF8Safe(__result);
    }

    /** {@code int drmGetCap(int fd, uint64_t capability, uint64_t * value)} */
    public static int drmGetCap(int fd, @NativeType("uint64_t") long capability, @NativeType("uint64_t *") long[] value) {
        long __functionAddress = Functions.drmGetCap;
        if (CHECKS) {
            check(value, 1);
        }
        return invokeJPI(fd, capability, value, __functionAddress);
    }

    /** {@code int drmGetMagic(int fd, drm_magic_t * magic)} */
    public static int drmGetMagic(int fd, @NativeType("drm_magic_t *") int[] magic) {
        long __functionAddress = Functions.drmGetMagic;
        if (CHECKS) {
            check(magic, 1);
        }
        return invokePI(fd, magic, __functionAddress);
    }

    /** {@code int drmGetMap(int fd, int idx, drm_handle_t * offset, drmSize * size, drmMapType * type, drmMapFlags * flags, drm_handle_t * handle, int * mtrr)} */
    public static int drmGetMap(int fd, int idx, @NativeType("drm_handle_t *") int[] offset, @NativeType("drmSize *") int[] size, @NativeType("drmMapType *") int[] type, @NativeType("drmMapFlags *") int[] flags, @NativeType("drm_handle_t *") int[] handle, @NativeType("int *") int[] mtrr) {
        long __functionAddress = Functions.drmGetMap;
        if (CHECKS) {
            check(offset, 1);
            check(size, 1);
            check(type, 1);
            check(flags, 1);
            check(handle, 1);
            check(mtrr, 1);
        }
        return invokePPPPPPI(fd, idx, offset, size, type, flags, handle, mtrr, __functionAddress);
    }

    /** {@code int drmGetClient(int fd, int idx, int * auth, int * pid, int * uid, unsigned long * magic, unsigned long * iocs)} */
    public static int drmGetClient(int fd, int idx, @NativeType("int *") int[] auth, @NativeType("int *") int[] pid, @NativeType("int *") int[] uid, @NativeType("unsigned long *") CLongBuffer magic, @NativeType("unsigned long *") CLongBuffer iocs) {
        long __functionAddress = Functions.drmGetClient;
        if (CHECKS) {
            check(auth, 1);
            check(pid, 1);
            check(uid, 1);
            check(magic, 1);
            check(iocs, 1);
        }
        return invokePPPPPI(fd, idx, auth, pid, uid, memAddress(magic), memAddress(iocs), __functionAddress);
    }

    /** {@code int drmAddMap(int fd, drm_handle_t offset, drmSize size, drmMapType type, drmMapFlags flags, drm_handle_t * handle)} */
    public static int drmAddMap(int fd, @NativeType("drm_handle_t") int offset, @NativeType("drmSize") int size, @NativeType("drmMapType") int type, @NativeType("drmMapFlags") int flags, @NativeType("drm_handle_t *") int[] handle) {
        long __functionAddress = Functions.drmAddMap;
        if (CHECKS) {
            check(handle, 1);
        }
        return invokePI(fd, offset, size, type, flags, handle, __functionAddress);
    }

    /** {@code int drmCreateContext(int fd, drm_context_t * handle)} */
    public static int drmCreateContext(int fd, @NativeType("drm_context_t *") int[] handle) {
        long __functionAddress = Functions.drmCreateContext;
        if (CHECKS) {
            check(handle, 1);
        }
        return invokePI(fd, handle, __functionAddress);
    }

    /** {@code void drmFreeReservedContextList(drm_context_t * contexts)} */
    public static void drmFreeReservedContextList(@NativeType("drm_context_t *") int[] contexts) {
        long __functionAddress = Functions.drmFreeReservedContextList;
        invokePV(contexts, __functionAddress);
    }

    /** {@code int drmCreateDrawable(int fd, drm_drawable_t * handle)} */
    public static int drmCreateDrawable(int fd, @NativeType("drm_drawable_t *") int[] handle) {
        long __functionAddress = Functions.drmCreateDrawable;
        return invokePI(fd, handle, __functionAddress);
    }

    /** {@code int drmCrtcGetSequence(int fd, uint32_t crtcId, uint64_t * sequence, uint64_t * ns)} */
    public static int drmCrtcGetSequence(int fd, @NativeType("uint32_t") int crtcId, @NativeType("uint64_t *") long[] sequence, @NativeType("uint64_t *") long[] ns) {
        long __functionAddress = Functions.drmCrtcGetSequence;
        return invokePPI(fd, crtcId, sequence, ns, __functionAddress);
    }

    /** {@code int drmCrtcQueueSequence(int fd, uint32_t crtcId, uint32_t flags, uint64_t sequence, uint64_t * sequence_queued, uint64_t user_data)} */
    public static int drmCrtcQueueSequence(int fd, @NativeType("uint32_t") int crtcId, @NativeType("uint32_t") int flags, @NativeType("uint64_t") long sequence, @NativeType("uint64_t *") long[] sequence_queued, @NativeType("uint64_t") long user_data) {
        long __functionAddress = Functions.drmCrtcQueueSequence;
        return invokeJPJI(fd, crtcId, flags, sequence, sequence_queued, user_data, __functionAddress);
    }

    /** {@code int drmFreeBufs(int fd, int count, int * list)} */
    public static int drmFreeBufs(int fd, int count, @NativeType("int *") int[] list) {
        long __functionAddress = Functions.drmFreeBufs;
        return invokePI(fd, count, list, __functionAddress);
    }

    /** {@code int drmGetContextPrivateMapping(int fd, drm_context_t ctx_id, drm_handle_t * handle)} */
    public static int drmGetContextPrivateMapping(int fd, @NativeType("drm_context_t") int ctx_id, @NativeType("drm_handle_t *") int[] handle) {
        long __functionAddress = Functions.drmGetContextPrivateMapping;
        return invokePI(fd, ctx_id, handle, __functionAddress);
    }

    /** {@code int drmAgpAlloc(int fd, unsigned long size, unsigned long type, unsigned long * address, drm_handle_t * handle)} */
    public static int drmAgpAlloc(int fd, @NativeType("unsigned long") long size, @NativeType("unsigned long") long type, @NativeType("unsigned long *") CLongBuffer address, @NativeType("drm_handle_t *") int[] handle) {
        long __functionAddress = Functions.drmAgpAlloc;
        return invokeNNPPI(fd, size, type, memAddress(address), handle, __functionAddress);
    }

    /** {@code int drmScatterGatherAlloc(int fd, unsigned long size, drm_handle_t * handle)} */
    public static int drmScatterGatherAlloc(int fd, @NativeType("unsigned long") long size, @NativeType("drm_handle_t *") int[] handle) {
        long __functionAddress = Functions.drmScatterGatherAlloc;
        return invokeNPI(fd, size, handle, __functionAddress);
    }

    /** {@code int drmOpenOnce(void * unused, char const * BusID, int * newlyopened)} */
    public static int drmOpenOnce(@NativeType("void *") ByteBuffer unused, @NativeType("char const *") ByteBuffer BusID, @NativeType("int *") int[] newlyopened) {
        long __functionAddress = Functions.drmOpenOnce;
        if (CHECKS) {
            checkNT1(BusID);
        }
        return invokePPPI(memAddress(unused), memAddress(BusID), newlyopened, __functionAddress);
    }

    /** {@code int drmOpenOnce(void * unused, char const * BusID, int * newlyopened)} */
    public static int drmOpenOnce(@NativeType("void *") ByteBuffer unused, @NativeType("char const *") CharSequence BusID, @NativeType("int *") int[] newlyopened) {
        long __functionAddress = Functions.drmOpenOnce;
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        try {
            stack.nUTF8(BusID, true);
            long BusIDEncoded = stack.getPointerAddress();
            return invokePPPI(memAddress(unused), BusIDEncoded, newlyopened, __functionAddress);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code int drmOpenOnceWithType(char const * BusID, int * newlyopened, int type)} */
    public static int drmOpenOnceWithType(@NativeType("char const *") ByteBuffer BusID, @NativeType("int *") int[] newlyopened, int type) {
        long __functionAddress = Functions.drmOpenOnceWithType;
        if (CHECKS) {
            checkNT1(BusID);
        }
        return invokePPI(memAddress(BusID), newlyopened, type, __functionAddress);
    }

    /** {@code int drmOpenOnceWithType(char const * BusID, int * newlyopened, int type)} */
    public static int drmOpenOnceWithType(@NativeType("char const *") CharSequence BusID, @NativeType("int *") int[] newlyopened, int type) {
        long __functionAddress = Functions.drmOpenOnceWithType;
        MemoryStack stack = stackGet(); int stackPointer = stack.getPointer();
        try {
            stack.nUTF8(BusID, true);
            long BusIDEncoded = stack.getPointerAddress();
            return invokePPI(BusIDEncoded, newlyopened, type, __functionAddress);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code int drmPrimeHandleToFD(int fd, uint32_t handle, uint32_t flags, int * prime_fd)} */
    public static int drmPrimeHandleToFD(int fd, @NativeType("uint32_t") int handle, @NativeType("uint32_t") int flags, @NativeType("int *") int[] prime_fd) {
        long __functionAddress = Functions.drmPrimeHandleToFD;
        return invokePI(fd, handle, flags, prime_fd, __functionAddress);
    }

    /** {@code int drmPrimeFDToHandle(int fd, int prime_fd, uint32_t * handle)} */
    public static int drmPrimeFDToHandle(int fd, int prime_fd, @NativeType("uint32_t *") int[] handle) {
        long __functionAddress = Functions.drmPrimeFDToHandle;
        return invokePI(fd, prime_fd, handle, __functionAddress);
    }

    /** {@code int drmSyncobjCreate(int fd, uint32_t flags, uint32_t * handle)} */
    public static int drmSyncobjCreate(int fd, @NativeType("uint32_t") int flags, @NativeType("uint32_t *") int[] handle) {
        long __functionAddress = Functions.drmSyncobjCreate;
        return invokePI(fd, flags, handle, __functionAddress);
    }

    /** {@code int drmSyncobjHandleToFD(int fd, uint32_t handle, int * obj_fd)} */
    public static int drmSyncobjHandleToFD(int fd, @NativeType("uint32_t") int handle, @NativeType("int *") int[] obj_fd) {
        long __functionAddress = Functions.drmSyncobjHandleToFD;
        return invokePI(fd, handle, obj_fd, __functionAddress);
    }

    /** {@code int drmSyncobjFDToHandle(int fd, int obj_fd, uint32_t * handle)} */
    public static int drmSyncobjFDToHandle(int fd, int obj_fd, @NativeType("uint32_t *") int[] handle) {
        long __functionAddress = Functions.drmSyncobjFDToHandle;
        return invokePI(fd, obj_fd, handle, __functionAddress);
    }

    /** {@code int drmSyncobjExportSyncFile(int fd, uint32_t handle, int * sync_file_fd)} */
    public static int drmSyncobjExportSyncFile(int fd, @NativeType("uint32_t") int handle, @NativeType("int *") int[] sync_file_fd) {
        long __functionAddress = Functions.drmSyncobjExportSyncFile;
        return invokePI(fd, handle, sync_file_fd, __functionAddress);
    }

    /** {@code int drmSyncobjWait(int fd, uint32_t * handles, unsigned int num_handles, int64_t timeout_nsec, unsigned int flags, uint32_t * first_signaled)} */
    public static int drmSyncobjWait(int fd, @NativeType("uint32_t *") int[] handles, @NativeType("unsigned int") int num_handles, @NativeType("int64_t") long timeout_nsec, @NativeType("unsigned int") int flags, @NativeType("uint32_t *") int[] first_signaled) {
        long __functionAddress = Functions.drmSyncobjWait;
        return invokePJPI(fd, handles, num_handles, timeout_nsec, flags, first_signaled, __functionAddress);
    }

    /** {@code int drmSyncobjReset(int fd, uint32_t const * handles, uint32_t handle_count)} */
    public static int drmSyncobjReset(int fd, @NativeType("uint32_t const *") int[] handles, @NativeType("uint32_t") int handle_count) {
        long __functionAddress = Functions.drmSyncobjReset;
        return invokePI(fd, handles, handle_count, __functionAddress);
    }

    /** {@code int drmSyncobjSignal(int fd, uint32_t const * handles, uint32_t handle_count)} */
    public static int drmSyncobjSignal(int fd, @NativeType("uint32_t const *") int[] handles, @NativeType("uint32_t") int handle_count) {
        long __functionAddress = Functions.drmSyncobjSignal;
        return invokePI(fd, handles, handle_count, __functionAddress);
    }

    /** {@code int drmSyncobjTimelineSignal(int fd, uint32_t const * handles, uint64_t * points, uint32_t handle_count)} */
    public static int drmSyncobjTimelineSignal(int fd, @NativeType("uint32_t const *") int[] handles, @NativeType("uint64_t *") long[] points, @NativeType("uint32_t") int handle_count) {
        long __functionAddress = Functions.drmSyncobjTimelineSignal;
        return invokePPI(fd, handles, points, handle_count, __functionAddress);
    }

    /** {@code int drmSyncobjTimelineWait(int fd, uint32_t * handles, uint64_t * points, unsigned int num_handles, int64_t timeout_nsec, unsigned int flags, uint32_t * first_signaled)} */
    public static int drmSyncobjTimelineWait(int fd, @NativeType("uint32_t *") int[] handles, @NativeType("uint64_t *") long[] points, @NativeType("unsigned int") int num_handles, @NativeType("int64_t") long timeout_nsec, @NativeType("unsigned int") int flags, @NativeType("uint32_t *") int[] first_signaled) {
        long __functionAddress = Functions.drmSyncobjTimelineWait;
        return invokePPJPI(fd, handles, points, num_handles, timeout_nsec, flags, first_signaled, __functionAddress);
    }

    /** {@code int drmSyncobjQuery(int fd, uint32_t * handles, uint64_t * points, uint32_t handle_count)} */
    public static int drmSyncobjQuery(int fd, @NativeType("uint32_t *") int[] handles, @NativeType("uint64_t *") long[] points, @NativeType("uint32_t") int handle_count) {
        long __functionAddress = Functions.drmSyncobjQuery;
        return invokePPI(fd, handles, points, handle_count, __functionAddress);
    }

    /** {@code int drmSyncobjQuery2(int fd, uint32_t * handles, uint64_t * points, uint32_t handle_count, uint32_t flags)} */
    public static int drmSyncobjQuery2(int fd, @NativeType("uint32_t *") int[] handles, @NativeType("uint64_t *") long[] points, @NativeType("uint32_t") int handle_count, @NativeType("uint32_t") int flags) {
        long __functionAddress = Functions.drmSyncobjQuery2;
        return invokePPI(fd, handles, points, handle_count, flags, __functionAddress);
    }

    public static int DRM_IOCTL_NR(int ioctl) {
            return ioctl & 0xFF;
        }

        public static int DRM_IOC(int direction, int group, int number, int size) {
            return (direction << 30) | (size << 16) | (group << 8) | number;
        }

        public static int DRM_IO(int number) {
            return DRM_IOC(DRM_IOC_VOID, 100, number, 0);
        }

        /** The size argument is the sizeof(type) value used by the C DRM_IOR macro. */
        public static int DRM_IOR(int number, int size) {
            return DRM_IOC(DRM_IOC_READ, 100, number, size);
        }

        /** The size argument is the sizeof(type) value used by the C DRM_IOW macro. */
        public static int DRM_IOW(int number, int size) {
            return DRM_IOC(DRM_IOC_WRITE, 100, number, size);
        }

        /** The size argument is the sizeof(type) value used by the C DRM_IOWR macro. */
        public static int DRM_IOWR(int number, int size) {
            return DRM_IOC(DRM_IOC_READWRITE, 100, number, size);
        }

        public static int _DRM_LOCK_IS_HELD(int lock) {
            return lock & DRM_LOCK_HELD;
        }

        public static int _DRM_LOCK_IS_CONT(int lock) {
            return lock & DRM_LOCK_CONT;
        }

        public static int _DRM_LOCKING_CONTEXT(int lock) {
            return lock & ~(DRM_LOCK_HELD | DRM_LOCK_CONT);
        }

        public static long fourcc_mod_get_vendor(long modifier) {
            return (modifier >>> 56) & 0xFFL;
        }

}