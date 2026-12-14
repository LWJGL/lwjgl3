package core.linux.drm.templates

import core.linux.*
import core.linux.drm.*
import org.lwjgl.generator.*

val DRM_BINDING = simpleBinding(
    Module.CORE_LINUX_DRM,
    libraryExpression = """Configuration.DRM_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("drm"))""",
    bundledWithLWJGL = false
)
val drm = "LinuxDRM".nativeClass(
    Module.CORE_LINUX_DRM,
    prefix = "DRM",
    prefixMethod = "drm_",
    binding = DRM_BINDING
) {
    StringConstant("NAME".."drm")
    IntConstant("MIN_ORDER".."5")
    IntConstant("MAX_ORDER".."22")
    IntConstant("RAM_PERCENT".."10")
    IntConstant("_DRM_LOCK_HELD".."0x80000000").noPrefix()
    IntConstant("_DRM_LOCK_CONT".."0x40000000").noPrefix()
    IntConstant("_DRM_VBLANK_HIGH_CRTC_SHIFT".."1").noPrefix()
    IntConstant("_DRM_PRE_MODESET".."1").noPrefix()
    IntConstant("_DRM_POST_MODESET".."2").noPrefix()
    IntConstant("CAP_DUMB_BUFFER".."0x1")
    IntConstant("CAP_VBLANK_HIGH_CRTC".."0x2")
    IntConstant("CAP_DUMB_PREFERRED_DEPTH".."0x3")
    IntConstant("CAP_DUMB_PREFER_SHADOW".."0x4")
    IntConstant("CAP_PRIME".."0x5")
    IntConstant("PRIME_CAP_IMPORT".."0x1")
    IntConstant("PRIME_CAP_EXPORT".."0x2")
    IntConstant("CAP_TIMESTAMP_MONOTONIC".."0x6")
    IntConstant("CAP_ASYNC_PAGE_FLIP".."0x7")
    IntConstant("CAP_CURSOR_WIDTH".."0x8")
    IntConstant("CAP_CURSOR_HEIGHT".."0x9")
    IntConstant("CAP_ADDFB2_MODIFIERS".."0x10")
    IntConstant("CAP_PAGE_FLIP_TARGET".."0x11")
    IntConstant("CAP_CRTC_IN_VBLANK_EVENT".."0x12")
    IntConstant("CAP_SYNCOBJ".."0x13")
    IntConstant("CAP_SYNCOBJ_TIMELINE".."0x14")
    IntConstant("CAP_ATOMIC_ASYNC_PAGE_FLIP".."0x15")
    IntConstant("CLIENT_CAP_STEREO_3D".."1")
    IntConstant("CLIENT_CAP_UNIVERSAL_PLANES".."2")
    IntConstant("CLIENT_CAP_ATOMIC".."3")
    IntConstant("CLIENT_CAP_ASPECT_RATIO".."4")
    IntConstant("CLIENT_CAP_WRITEBACK_CONNECTORS".."5")
    IntConstant("CLIENT_CAP_CURSOR_PLANE_HOTSPOT".."6")
    IntConstant("CLIENT_CAP_PLANE_COLOR_PIPELINE".."7")
    IntConstant("RDWR"..2)
    IntConstant("CLOEXEC"..0x80000)
    IntConstant("CRTC_SEQUENCE_RELATIVE".."0x00000001")
    IntConstant("CRTC_SEQUENCE_NEXT_ON_MISS".."0x00000002")
    IntConstant("CLIENT_NAME_MAX_LEN".."64")
    IntConstant("IOCTL_BASE"..100)
    IntConstant("IOCTL_VERSION".."Pointer.POINTER_SIZE == 64 ? 0xC0406400 : 0xC0246400")
    IntConstant("IOCTL_GET_UNIQUE".."Pointer.POINTER_SIZE == 64 ? 0xC0106401 : 0xC0086401")
    IntConstant("IOCTL_GET_MAGIC".."0x80046402")
    IntConstant("IOCTL_IRQ_BUSID".."0xC0106403")
    IntConstant("IOCTL_GET_MAP".."Pointer.POINTER_SIZE == 64 ? 0xC0286404 : 0xC0186404")
    IntConstant("IOCTL_GET_CLIENT".."Pointer.POINTER_SIZE == 64 ? 0xC0286405 : 0xC0186405")
    IntConstant("IOCTL_GET_STATS".."Pointer.POINTER_SIZE == 64 ? 0x80F86406 : 0x807C6406")
    IntConstant("IOCTL_SET_VERSION".."0xC0106407")
    IntConstant("IOCTL_MODESET_CTL".."0x40086408")
    IntConstant("IOCTL_GEM_CLOSE".."0x40086409")
    IntConstant("IOCTL_GEM_FLINK".."0xC008640A")
    IntConstant("IOCTL_GEM_OPEN".."0xC010640B")
    IntConstant("IOCTL_GET_CAP".."0xC010640C")
    IntConstant("IOCTL_SET_CLIENT_CAP".."0x4010640D")
    IntConstant("IOCTL_SET_UNIQUE".."Pointer.POINTER_SIZE == 64 ? 0x40106410 : 0x40086410")
    IntConstant("IOCTL_AUTH_MAGIC".."0x40046411")
    IntConstant("IOCTL_BLOCK".."0xC0046412")
    IntConstant("IOCTL_UNBLOCK".."0xC0046413")
    IntConstant("IOCTL_CONTROL".."0x40086414")
    IntConstant("IOCTL_ADD_MAP".."Pointer.POINTER_SIZE == 64 ? 0xC0286415 : 0xC0186415")
    IntConstant("IOCTL_ADD_BUFS".."Pointer.POINTER_SIZE == 64 ? 0xC0206416 : 0xC0186416")
    IntConstant("IOCTL_MARK_BUFS".."Pointer.POINTER_SIZE == 64 ? 0x40206417 : 0x40186417")
    IntConstant("IOCTL_INFO_BUFS".."Pointer.POINTER_SIZE == 64 ? 0xC0106418 : 0xC0086418")
    IntConstant("IOCTL_MAP_BUFS".."Pointer.POINTER_SIZE == 64 ? 0xC0186419 : 0xC00C6419")
    IntConstant("IOCTL_FREE_BUFS".."Pointer.POINTER_SIZE == 64 ? 0x4010641A : 0x4008641A")
    IntConstant("IOCTL_RM_MAP".."Pointer.POINTER_SIZE == 64 ? 0x4028641B : 0x4018641B")
    IntConstant("IOCTL_SET_SAREA_CTX".."Pointer.POINTER_SIZE == 64 ? 0x4010641C : 0x4008641C")
    IntConstant("IOCTL_GET_SAREA_CTX".."Pointer.POINTER_SIZE == 64 ? 0xC010641D : 0xC008641D")
    IntConstant("IOCTL_SET_MASTER".."0x641E")
    IntConstant("IOCTL_DROP_MASTER".."0x641F")
    IntConstant("IOCTL_ADD_CTX".."0xC0086420")
    IntConstant("IOCTL_RM_CTX".."0xC0086421")
    IntConstant("IOCTL_MOD_CTX".."0x40086422")
    IntConstant("IOCTL_GET_CTX".."0xC0086423")
    IntConstant("IOCTL_SWITCH_CTX".."0x40086424")
    IntConstant("IOCTL_NEW_CTX".."0x40086425")
    IntConstant("IOCTL_RES_CTX".."Pointer.POINTER_SIZE == 64 ? 0xC0106426 : 0xC0086426")
    IntConstant("IOCTL_ADD_DRAW".."0xC0046427")
    IntConstant("IOCTL_RM_DRAW".."0xC0046428")
    IntConstant("IOCTL_DMA".."Pointer.POINTER_SIZE == 64 ? 0xC0406429 : 0xC0286429")
    IntConstant("IOCTL_LOCK".."0x4008642A")
    IntConstant("IOCTL_UNLOCK".."0x4008642B")
    IntConstant("IOCTL_FINISH".."0x4008642C")
    IntConstant("IOCTL_PRIME_HANDLE_TO_FD".."0xC00C642D")
    IntConstant("IOCTL_PRIME_FD_TO_HANDLE".."0xC00C642E")
    IntConstant("IOCTL_AGP_ACQUIRE".."0x6430")
    IntConstant("IOCTL_AGP_RELEASE".."0x6431")
    IntConstant("IOCTL_AGP_ENABLE".."Pointer.POINTER_SIZE == 64 ? 0x40086432 : 0x40046432")
    IntConstant("IOCTL_AGP_INFO".."Pointer.POINTER_SIZE == 64 ? 0x80386433 : 0x80206433")
    IntConstant("IOCTL_AGP_ALLOC".."Pointer.POINTER_SIZE == 64 ? 0xC0206434 : 0xC0106434")
    IntConstant("IOCTL_AGP_FREE".."Pointer.POINTER_SIZE == 64 ? 0x40206435 : 0x40106435")
    IntConstant("IOCTL_AGP_BIND".."Pointer.POINTER_SIZE == 64 ? 0x40106436 : 0x40086436")
    IntConstant("IOCTL_AGP_UNBIND".."Pointer.POINTER_SIZE == 64 ? 0x40106437 : 0x40086437")
    IntConstant("IOCTL_SG_ALLOC".."Pointer.POINTER_SIZE == 64 ? 0xC0106438 : 0xC0086438")
    IntConstant("IOCTL_SG_FREE".."Pointer.POINTER_SIZE == 64 ? 0x40106439 : 0x40086439")
    IntConstant("IOCTL_WAIT_VBLANK".."Pointer.POINTER_SIZE == 64 ? 0xC018643A : 0xC010643A")
    IntConstant("IOCTL_CRTC_GET_SEQUENCE".."0xC018643B")
    IntConstant("IOCTL_CRTC_QUEUE_SEQUENCE".."0xC018643C")
    IntConstant("IOCTL_UPDATE_DRAW".."Pointer.POINTER_SIZE == 64 ? 0x4018643F : 0x4014643F")
    IntConstant("IOCTL_MODE_GETRESOURCES".."0xC04064A0")
    IntConstant("IOCTL_MODE_GETCRTC".."0xC06864A1")
    IntConstant("IOCTL_MODE_SETCRTC".."0xC06864A2")
    IntConstant("IOCTL_MODE_CURSOR".."0xC01C64A3")
    IntConstant("IOCTL_MODE_GETGAMMA".."0xC02064A4")
    IntConstant("IOCTL_MODE_SETGAMMA".."0xC02064A5")
    IntConstant("IOCTL_MODE_GETENCODER".."0xC01464A6")
    IntConstant("IOCTL_MODE_GETCONNECTOR".."0xC05064A7")
    IntConstant("IOCTL_MODE_ATTACHMODE".."0xC04864A8")
    IntConstant("IOCTL_MODE_DETACHMODE".."0xC04864A9")
    IntConstant("IOCTL_MODE_GETPROPERTY".."0xC04064AA")
    IntConstant("IOCTL_MODE_SETPROPERTY".."0xC01064AB")
    IntConstant("IOCTL_MODE_GETPROPBLOB".."0xC01064AC")
    IntConstant("IOCTL_MODE_GETFB".."0xC01C64AD")
    IntConstant("IOCTL_MODE_ADDFB".."0xC01C64AE")
    IntConstant("IOCTL_MODE_RMFB".."0xC00464AF")
    IntConstant("IOCTL_MODE_PAGE_FLIP".."0xC01864B0")
    IntConstant("IOCTL_MODE_DIRTYFB".."0xC01864B1")
    IntConstant("IOCTL_MODE_CREATE_DUMB".."0xC02064B2")
    IntConstant("IOCTL_MODE_MAP_DUMB".."0xC01064B3")
    IntConstant("IOCTL_MODE_DESTROY_DUMB".."0xC00464B4")
    IntConstant("IOCTL_MODE_GETPLANERESOURCES".."Pointer.POINTER_SIZE == 64 ? 0xC01064B5 : 0xC00C64B5")
    IntConstant("IOCTL_MODE_GETPLANE".."0xC02064B6")
    IntConstant("IOCTL_MODE_SETPLANE".."0xC03064B7")
    IntConstant("IOCTL_MODE_ADDFB2".."Pointer.POINTER_SIZE == 64 ? 0xC06864B8 : 0xC06464B8")
    IntConstant("IOCTL_MODE_OBJ_GETPROPERTIES".."Pointer.POINTER_SIZE == 64 ? 0xC02064B9 : 0xC01C64B9")
    IntConstant("IOCTL_MODE_OBJ_SETPROPERTY".."Pointer.POINTER_SIZE == 64 ? 0xC01864BA : 0xC01464BA")
    IntConstant("IOCTL_MODE_CURSOR2".."0xC02464BB")
    IntConstant("IOCTL_MODE_ATOMIC".."0xC03864BC")
    IntConstant("IOCTL_MODE_CREATEPROPBLOB".."0xC01064BD")
    IntConstant("IOCTL_MODE_DESTROYPROPBLOB".."0xC00464BE")
    IntConstant("IOCTL_SYNCOBJ_CREATE".."0xC00864BF")
    IntConstant("IOCTL_SYNCOBJ_DESTROY".."0xC00864C0")
    IntConstant("IOCTL_SYNCOBJ_HANDLE_TO_FD".."0xC01864C1")
    IntConstant("IOCTL_SYNCOBJ_FD_TO_HANDLE".."0xC01864C2")
    IntConstant("IOCTL_SYNCOBJ_WAIT".."0xC02864C3")
    IntConstant("IOCTL_SYNCOBJ_RESET".."0xC01064C4")
    IntConstant("IOCTL_SYNCOBJ_SIGNAL".."0xC01064C5")
    IntConstant("IOCTL_MODE_CREATE_LEASE".."0xC01864C6")
    IntConstant("IOCTL_MODE_LIST_LESSEES".."0xC01064C7")
    IntConstant("IOCTL_MODE_GET_LEASE".."0xC01064C8")
    IntConstant("IOCTL_MODE_REVOKE_LEASE".."0xC00464C9")
    IntConstant("IOCTL_SYNCOBJ_TIMELINE_WAIT".."0xC03064CA")
    IntConstant("IOCTL_SYNCOBJ_QUERY".."0xC01864CB")
    IntConstant("IOCTL_SYNCOBJ_TRANSFER".."0xC02064CC")
    IntConstant("IOCTL_SYNCOBJ_TIMELINE_SIGNAL".."0xC01864CD")
    IntConstant("IOCTL_MODE_GETFB2".."Pointer.POINTER_SIZE == 64 ? 0xC06864CE : 0xC06464CE")
    IntConstant("IOCTL_SYNCOBJ_EVENTFD".."0xC01864CF")
    IntConstant("IOCTL_MODE_CLOSEFB".."0xC00864D0")
    IntConstant("IOCTL_SET_CLIENT_NAME".."0xC01064D1")
    IntConstant("IOCTL_GEM_CHANGE_HANDLE".."0xC00864D2")
    IntConstant("COMMAND_BASE".."0x40")
    IntConstant("COMMAND_END".."0xA0")
    IntConstant("EVENT_VBLANK".."0x01")
    IntConstant("EVENT_FLIP_COMPLETE".."0x02")
    IntConstant("EVENT_CRTC_SEQUENCE".."0x03")
    IntConstant("_DRM_VBLANK_TYPES_MASK".."0x00000003").noPrefix()
    IntConstant("_DRM_VBLANK_FLAGS_MASK".."0x70000000").noPrefix()
    IntConstant("SYNCOBJ_CREATE_SIGNALED".."(1 << 0)")
    IntConstant("SYNCOBJ_FD_TO_HANDLE_FLAGS_IMPORT_SYNC_FILE".."(1 << 0)")
    IntConstant("SYNCOBJ_FD_TO_HANDLE_FLAGS_TIMELINE".."(1 << 1)")
    IntConstant("SYNCOBJ_HANDLE_TO_FD_FLAGS_EXPORT_SYNC_FILE".."(1 << 0)")
    IntConstant("SYNCOBJ_HANDLE_TO_FD_FLAGS_TIMELINE".."(1 << 1)")
    IntConstant("SYNCOBJ_WAIT_FLAGS_WAIT_ALL".."(1 << 0)")
    IntConstant("SYNCOBJ_WAIT_FLAGS_WAIT_FOR_SUBMIT".."(1 << 1)")
    IntConstant("SYNCOBJ_WAIT_FLAGS_WAIT_AVAILABLE".."(1 << 2)")
    IntConstant("SYNCOBJ_WAIT_FLAGS_WAIT_DEADLINE".."(1 << 3)")
    IntConstant("SYNCOBJ_QUERY_FLAGS_LAST_SUBMITTED".."(1 << 0)")

    EnumConstant(
        "ADD_COMMAND".enum("0"),
        "RM_COMMAND".enum,
        "INST_HANDLER".enum,
        "UNINST_HANDLER".enum
    ).noPrefix()

    EnumConstant(
        "DRAWABLE_CLIPRECTS".enum("0")
    ).noPrefix()

    EnumConstant(
        "_DRM_FRAME_BUFFER".enum("0"),
        "_DRM_REGISTERS".enum,
        "_DRM_SHM".enum,
        "_DRM_AGP".enum,
        "_DRM_SCATTER_GATHER".enum,
        "_DRM_CONSISTENT".enum
    ).noPrefix()

    EnumConstant(
        "_DRM_RESTRICTED".enum("0x01"),
        "_DRM_READ_ONLY".enum("0x02"),
        "_DRM_LOCKED".enum("0x04"),
        "_DRM_KERNEL".enum("0x08"),
        "_DRM_WRITE_COMBINING".enum(0x10),
        "_DRM_CONTAINS_LOCK".enum(0x20),
        "_DRM_REMOVABLE".enum(0x40),
        "_DRM_DRIVER".enum(0x80)
    ).noPrefix()

    EnumConstant(
        "_DRM_STAT_LOCK".enum("0"),
        "_DRM_STAT_OPENS".enum,
        "_DRM_STAT_CLOSES".enum,
        "_DRM_STAT_IOCTLS".enum,
        "_DRM_STAT_LOCKS".enum,
        "_DRM_STAT_UNLOCKS".enum,
        "_DRM_STAT_VALUE".enum,
        "_DRM_STAT_BYTE".enum,
        "_DRM_STAT_COUNT".enum,
        "_DRM_STAT_IRQ".enum,
        "_DRM_STAT_PRIMARY".enum,
        "_DRM_STAT_SECONDARY".enum,
        "_DRM_STAT_DMA".enum,
        "_DRM_STAT_SPECIAL".enum,
        "_DRM_STAT_MISSED".enum
    ).noPrefix()

    EnumConstant(
        "_DRM_LOCK_READY".enum("0x01"),
        "_DRM_LOCK_QUIESCENT".enum("0x02"),
        "_DRM_LOCK_FLUSH".enum("0x04"),
        "_DRM_LOCK_FLUSH_ALL".enum("0x08"),
        "_DRM_HALT_ALL_QUEUES".enum(0x10),
        "_DRM_HALT_CUR_QUEUES".enum(0x20)
    ).noPrefix()

    EnumConstant(
        "_DRM_DMA_BLOCK".enum("0x01"),
        "_DRM_DMA_WHILE_LOCKED".enum("0x02"),
        "_DRM_DMA_PRIORITY".enum("0x04"),
        "_DRM_DMA_WAIT".enum(0x10),
        "_DRM_DMA_SMALLER_OK".enum(0x20),
        "_DRM_DMA_LARGER_OK".enum(0x40)
    ).noPrefix()

    EnumConstant(
        "_DRM_CONTEXT_PRESERVED".enum("0x01"),
        "_DRM_CONTEXT_2DONLY".enum("0x02")
    ).noPrefix()

    EnumConstant(
        "_DRM_VBLANK_ABSOLUTE".enum("0x0"),
        "_DRM_VBLANK_RELATIVE".enum,
        "_DRM_VBLANK_HIGH_CRTC_MASK".enum("0x0000003e"),
        "_DRM_VBLANK_EVENT".enum(0x4000000),
        "_DRM_VBLANK_FLIP".enum(0x8000000),
        "_DRM_VBLANK_NEXTONMISS".enum(0x10000000),
        "_DRM_VBLANK_SECONDARY".enum(0x20000000),
        "_DRM_VBLANK_SIGNAL".enum(0x40000000)
    ).noPrefix()

    IntConstant("MAX_MINOR".."64")
    IntConstant("NODE_NAME_MAX"..28)
    IntConstant("DEV_DIRMODE"..493)
    IntConstant("DEV_MODE"..432)
    StringConstant("DEV_NAME".."%s/card%d")
    StringConstant("CONTROL_DEV_NAME".."%s/controlD%d")
    StringConstant("RENDER_DEV_NAME".."%s/renderD%d")
    IntConstant("IOC_READWRITE"..3)
    IntConstant("DEVICE_GET_PCI_REVISION"..1)
    IntConstant("IOC_VOID"..0)
    IntConstant("IOC_READ"..2)
    IntConstant("IOC_WRITE"..1)
    IntConstant("DEV_UID".."0")
    IntConstant("DEV_GID".."0")
    StringConstant("DIR_NAME".."/dev/dri")
    StringConstant("PRIMARY_MINOR_NAME".."card")
    StringConstant("CONTROL_MINOR_NAME".."controlD")
    StringConstant("RENDER_MINOR_NAME".."renderD")
    StringConstant("PROC_NAME".."/proc/dri/")
    IntConstant("ERR_NO_DEVICE".."-1001")
    IntConstant("ERR_NO_ACCESS".."-1002")
    IntConstant("ERR_NOT_ROOT".."-1003")
    IntConstant("ERR_INVALID".."-1004")
    IntConstant("ERR_NO_FD".."-1005")
    IntConstant("AGP_NO_HANDLE".."0")
    IntConstant("VBLANK_HIGH_CRTC_SHIFT".."1")
    IntConstant("LOCK_HELD".."0x80000000")
    IntConstant("LOCK_CONT".."0x40000000")
    IntConstant("NODE_PRIMARY".."0")
    IntConstant("NODE_CONTROL".."1")
    IntConstant("NODE_RENDER".."2")
    IntConstant("NODE_MAX".."3")
    IntConstant("EVENT_CONTEXT_VERSION".."4")
    IntConstant("BUS_PCI".."0")
    IntConstant("BUS_USB".."1")
    IntConstant("BUS_PLATFORM".."2")
    IntConstant("BUS_HOST1X".."3")
    IntConstant("BUS_FAUX".."4")
    IntConstant("PLATFORM_DEVICE_NAME_LEN".."512")
    IntConstant("HOST1X_DEVICE_NAME_LEN".."512")
    IntConstant("FAUX_DEVICE_NAME_LEN".."512")

    EnumConstant(
        "FRAME_BUFFER".enum("0"),
        "REGISTERS".enum,
        "SHM".enum,
        "AGP".enum,
        "SCATTER_GATHER".enum,
        "CONSISTENT".enum
    )

    EnumConstant(
        "RESTRICTED".enum("0x0001"),
        "READ_ONLY".enum("0x0002"),
        "LOCKED".enum("0x0004"),
        "KERNEL".enum("0x0008"),
        "WRITE_COMBINING".enum("0x0010"),
        "CONTAINS_LOCK".enum("0x0020"),
        "REMOVABLE".enum("0x0040")
    )

    EnumConstant(
        "DMA_BLOCK".enum("0x01"),
        "DMA_WHILE_LOCKED".enum("0x02"),
        "DMA_PRIORITY".enum("0x04"),
        "DMA_WAIT".enum(0x10),
        "DMA_SMALLER_OK".enum(0x20),
        "DMA_LARGER_OK".enum(0x40)
    )

    EnumConstant(
        "PAGE_ALIGN".enum("0x01"),
        "AGP_BUFFER".enum("0x02"),
        "SG_BUFFER".enum("0x04"),
        "FB_BUFFER".enum("0x08"),
        "PCI_BUFFER_RO".enum(0x10)
    )

    EnumConstant(
        "LOCK_READY".enum("0x01"),
        "LOCK_QUIESCENT".enum("0x02"),
        "LOCK_FLUSH".enum("0x04"),
        "LOCK_FLUSH_ALL".enum("0x08"),
        "HALT_ALL_QUEUES".enum(0x10),
        "HALT_CUR_QUEUES".enum(0x20)
    )

    EnumConstant(
        "CONTEXT_PRESERVED".enum("0x01"),
        "CONTEXT_2DONLY".enum("0x02")
    )

    EnumConstant(
        "VBLANK_ABSOLUTE".enum("0x0"),
        "VBLANK_RELATIVE".enum,
        "VBLANK_HIGH_CRTC_MASK".enum("0x0000003e"),
        "VBLANK_EVENT".enum(0x4000000),
        "VBLANK_FLIP".enum(0x8000000),
        "VBLANK_NEXTONMISS".enum(0x10000000),
        "VBLANK_SECONDARY".enum(0x20000000),
        "VBLANK_SIGNAL".enum(0x40000000)
    )

    int(
        "drmIoctl",

        int("fd"),
        unsigned_long("request"),
        Unsafe..void.p("arg"),

        noPrefix = true
    )

    drmHashTable(
        "drmGetHashTable",

        void(),

        noPrefix = true
    )

    drmHashEntry.p(
        "drmGetEntry",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmAvailable",

        void(),

        noPrefix = true
    )

    int(
        "drmOpen",

        charUTF8.const.p("name"),
        charUTF8.const.p("busid"),

        noPrefix = true
    )

    int(
        "drmOpenWithType",

        charUTF8.const.p("name"),
        charUTF8.const.p("busid"),
        int("type"),

        noPrefix = true
    )

    int(
        "drmOpenControl",

        int("minor"),

        noPrefix = true
    )

    int(
        "drmOpenRender",

        int("minor"),

        noPrefix = true
    )

    int(
        "drmClose",

        int("fd"),

        noPrefix = true
    )

    drmVersionPtr(
        "drmGetVersion",

        int("fd"),

        noPrefix = true
    )

    drmVersionPtr(
        "drmGetLibVersion",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmGetCap",

        int("fd"),
        uint64_t("capability"),
        Check(1)..uint64_t.p("value"),

        noPrefix = true
    )

    void(
        "drmFreeVersion",

        drmVersionPtr("version"),

        noPrefix = true
    )

    int(
        "drmGetMagic",

        int("fd"),
        Check(1)..drm_magic_t.p("magic"),

        noPrefix = true
    )

    charUTF8.p(
        "drmGetBusid",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmGetInterruptFromBusID",

        int("fd"),
        int("busnum"),
        int("devnum"),
        int("funcnum"),

        noPrefix = true
    )

    int(
        "drmGetMap",

        int("fd"),
        int("idx"),
        Check(1)..drm_handle_t.p("offset"),
        Check(1)..drmSize.p("size"),
        Check(1)..drmMapType.p("type"),
        Check(1)..drmMapFlags.p("flags"),
        Check(1)..drm_handle_t.p("handle"),
        Check(1)..int.p("mtrr"),

        noPrefix = true
    )

    int(
        "drmGetClient",

        int("fd"),
        int("idx"),
        Check(1)..int.p("auth"),
        Check(1)..int.p("pid"),
        Check(1)..int.p("uid"),
        Check(1)..unsigned_long.p("magic"),
        Check(1)..unsigned_long.p("iocs"),

        noPrefix = true
    )

    int(
        "drmGetStats",

        int("fd"),
        Unsafe..drmStatsT.p("stats"),

        noPrefix = true
    )

    int(
        "drmSetInterfaceVersion",

        int("fd"),
        Unsafe..drmSetVersion.p("version"),

        noPrefix = true
    )

    int(
        "drmCommandNone",

        int("fd"),
        unsigned_long("drmCommandIndex"),

        noPrefix = true
    )

    int(
        "drmCommandRead",

        int("fd"),
        unsigned_long("drmCommandIndex"),
        Unsafe..void.p("data"),
        unsigned_long("size"),

        noPrefix = true
    )

    int(
        "drmCommandWrite",

        int("fd"),
        unsigned_long("drmCommandIndex"),
        Unsafe..void.p("data"),
        unsigned_long("size"),

        noPrefix = true
    )

    int(
        "drmCommandWriteRead",

        int("fd"),
        unsigned_long("drmCommandIndex"),
        Unsafe..void.p("data"),
        unsigned_long("size"),

        noPrefix = true
    )

    void(
        "drmFreeBusid",

        charUTF8.const.p("busid"),

        noPrefix = true
    )

    int(
        "drmSetBusid",

        int("fd"),
        charUTF8.const.p("busid"),

        noPrefix = true
    )

    int(
        "drmAuthMagic",

        int("fd"),
        drm_magic_t("magic"),

        noPrefix = true
    )

    int(
        "drmAddMap",

        int("fd"),
        drm_handle_t("offset"),
        drmSize("size"),
        drmMapType("type"),
        drmMapFlags("flags"),
        Check(1)..drm_handle_t.p("handle"),

        noPrefix = true
    )

    int(
        "drmRmMap",

        int("fd"),
        drm_handle_t("handle"),

        noPrefix = true
    )

    int(
        "drmAddContextPrivateMapping",

        int("fd"),
        drm_context_t("ctx_id"),
        drm_handle_t("handle"),

        noPrefix = true
    )

    int(
        "drmAddBufs",

        int("fd"),
        int("count"),
        int("size"),
        drmBufDescFlags("flags"),
        int("agp_offset"),

        noPrefix = true
    )

    int(
        "drmMarkBufs",

        int("fd"),
        double("low"),
        double("high"),

        noPrefix = true
    )

    int(
        "drmCreateContext",

        int("fd"),
        Check(1)..drm_context_t.p("handle"),

        noPrefix = true
    )

    int(
        "drmSetContextFlags",

        int("fd"),
        drm_context_t("context"),
        drm_context_tFlags("flags"),

        noPrefix = true
    )

    int(
        "drmGetContextFlags",

        int("fd"),
        drm_context_t("context"),
        drm_context_tFlagsPtr("flags"),

        noPrefix = true
    )

    int(
        "drmAddContextTag",

        int("fd"),
        drm_context_t("context"),
        Unsafe..void.p("tag"),

        noPrefix = true
    )

    int(
        "drmDelContextTag",

        int("fd"),
        drm_context_t("context"),

        noPrefix = true
    )

    opaque_p(
        "drmGetContextTag",

        int("fd"),
        drm_context_t("context"),

        noPrefix = true
    )

    drm_context_t.p(
        "drmGetReservedContextList",

        int("fd"),
        AutoSizeResult..Check(1)..int.p("count"),

        noPrefix = true
    )

    void(
        "drmFreeReservedContextList",

        Unsafe..drm_context_t.p("contexts"),

        noPrefix = true
    )

    int(
        "drmSwitchToContext",

        int("fd"),
        drm_context_t("context"),

        noPrefix = true
    )

    int(
        "drmDestroyContext",

        int("fd"),
        drm_context_t("handle"),

        noPrefix = true
    )

    int(
        "drmCreateDrawable",

        int("fd"),
        Unsafe..drm_drawable_t.p("handle"),

        noPrefix = true
    )

    int(
        "drmDestroyDrawable",

        int("fd"),
        drm_drawable_t("handle"),

        noPrefix = true
    )

    int(
        "drmUpdateDrawableInfo",

        int("fd"),
        drm_drawable_t("handle"),
        drm_drawable_info_type_t("type"),
        unsigned_int("num"),
        Unsafe..void.p("data"),

        noPrefix = true
    )

    int(
        "drmCtlInstHandler",

        int("fd"),
        int("irq"),

        noPrefix = true
    )

    int(
        "drmCtlUninstHandler",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmSetClientCap",

        int("fd"),
        uint64_t("capability"),
        uint64_t("value"),

        noPrefix = true
    )

    int(
        "drmCrtcGetSequence",

        int("fd"),
        uint32_t("crtcId"),
        Unsafe..uint64_t.p("sequence"),
        Unsafe..uint64_t.p("ns"),

        noPrefix = true
    )

    int(
        "drmCrtcQueueSequence",

        int("fd"),
        uint32_t("crtcId"),
        uint32_t("flags"),
        uint64_t("sequence"),
        Unsafe..uint64_t.p("sequence_queued"),
        uint64_t("user_data"),

        noPrefix = true
    )

    int(
        "drmMap",

        int("fd"),
        drm_handle_t("handle"),
        drmSize("size"),
        Check(1)..drmAddressPtr("address"),

        noPrefix = true
    )

    int(
        "drmUnmap",

        drmAddress("address"),
        drmSize("size"),

        noPrefix = true
    )

    drmBufInfoPtr(
        "drmGetBufInfo",

        int("fd"),

        noPrefix = true
    )

    drmBufMapPtr(
        "drmMapBufs",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmUnmapBufs",

        drmBufMapPtr("bufs"),

        noPrefix = true
    )

    int(
        "drmDMA",

        int("fd"),
        drmDMAReqPtr("request"),

        noPrefix = true
    )

    int(
        "drmFreeBufs",

        int("fd"),
        int("count"),
        Unsafe..int.p("list"),

        noPrefix = true
    )

    int(
        "drmGetLock",

        int("fd"),
        drm_context_t("context"),
        drmLockFlags("flags"),

        noPrefix = true
    )

    int(
        "drmUnlock",

        int("fd"),
        drm_context_t("context"),

        noPrefix = true
    )

    int(
        "drmFinish",

        int("fd"),
        int("context"),
        drmLockFlags("flags"),

        noPrefix = true
    )

    int(
        "drmGetContextPrivateMapping",

        int("fd"),
        drm_context_t("ctx_id"),
        Unsafe..drm_handle_t.p("handle"),

        noPrefix = true
    )

    int(
        "drmAgpAcquire",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmAgpRelease",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmAgpEnable",

        int("fd"),
        unsigned_long("mode"),

        noPrefix = true
    )

    int(
        "drmAgpAlloc",

        int("fd"),
        unsigned_long("size"),
        unsigned_long("type"),
        Unsafe..unsigned_long.p("address"),
        Unsafe..drm_handle_t.p("handle"),

        noPrefix = true
    )

    int(
        "drmAgpFree",

        int("fd"),
        drm_handle_t("handle"),

        noPrefix = true
    )

    int(
        "drmAgpBind",

        int("fd"),
        drm_handle_t("handle"),
        unsigned_long("offset"),

        noPrefix = true
    )

    int(
        "drmAgpUnbind",

        int("fd"),
        drm_handle_t("handle"),

        noPrefix = true
    )

    int(
        "drmAgpVersionMajor",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmAgpVersionMinor",

        int("fd"),

        noPrefix = true
    )

    unsigned_long(
        "drmAgpGetMode",

        int("fd"),

        noPrefix = true
    )

    unsigned_long(
        "drmAgpBase",

        int("fd"),

        noPrefix = true
    )

    unsigned_long(
        "drmAgpSize",

        int("fd"),

        noPrefix = true
    )

    unsigned_long(
        "drmAgpMemoryUsed",

        int("fd"),

        noPrefix = true
    )

    unsigned_long(
        "drmAgpMemoryAvail",

        int("fd"),

        noPrefix = true
    )

    unsigned_int(
        "drmAgpVendorId",

        int("fd"),

        noPrefix = true
    )

    unsigned_int(
        "drmAgpDeviceId",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmScatterGatherAlloc",

        int("fd"),
        unsigned_long("size"),
        Unsafe..drm_handle_t.p("handle"),

        noPrefix = true
    )

    int(
        "drmScatterGatherFree",

        int("fd"),
        drm_handle_t("handle"),

        noPrefix = true
    )

    int(
        "drmWaitVBlank",

        int("fd"),
        drmVBlankPtr("vbl"),

        noPrefix = true
    )

    void(
        "drmSetServerInfo",

        drmServerInfoPtr("info"),

        noPrefix = true
    )

    int(
        "drmError",

        int("err"),
        charUTF8.const.p("label"),

        noPrefix = true
    )

    void.p(
        "drmMalloc",

        AutoSizeResult..int("size"),

        noPrefix = true
    )

    void(
        "drmFree",

        Unsafe..void.p("pt"),

        noPrefix = true
    )

    drmHashTable(
        "drmHashCreate",

        void(),

        noPrefix = true
    )

    int(
        "drmHashDestroy",

        drmHashTable("t"),

        noPrefix = true
    )

    int(
        "drmHashLookup",

        drmHashTable("t"),
        unsigned_long("key"),
        Unsafe..void.p.p("value"),

        noPrefix = true
    )

    int(
        "drmHashInsert",

        drmHashTable("t"),
        unsigned_long("key"),
        Unsafe..void.p("value"),

        noPrefix = true
    )

    int(
        "drmHashDelete",

        drmHashTable("t"),
        unsigned_long("key"),

        noPrefix = true
    )

    int(
        "drmHashFirst",

        drmHashTable("t"),
        Unsafe..unsigned_long.p("key"),
        Unsafe..void.p.p("value"),

        noPrefix = true
    )

    int(
        "drmHashNext",

        drmHashTable("t"),
        Unsafe..unsigned_long.p("key"),
        Unsafe..void.p.p("value"),

        noPrefix = true
    )

    drmRandomState(
        "drmRandomCreate",

        unsigned_long("seed"),

        noPrefix = true
    )

    int(
        "drmRandomDestroy",

        drmRandomState("state"),

        noPrefix = true
    )

    unsigned_long(
        "drmRandom",

        drmRandomState("state"),

        noPrefix = true
    )

    double(
        "drmRandomDouble",

        drmRandomState("state"),

        noPrefix = true
    )

    drmSLTable(
        "drmSLCreate",

        void(),

        noPrefix = true
    )

    int(
        "drmSLDestroy",

        drmSLTable("l"),

        noPrefix = true
    )

    int(
        "drmSLLookup",

        drmSLTable("l"),
        unsigned_long("key"),
        Unsafe..void.p.p("value"),

        noPrefix = true
    )

    int(
        "drmSLInsert",

        drmSLTable("l"),
        unsigned_long("key"),
        Unsafe..void.p("value"),

        noPrefix = true
    )

    int(
        "drmSLDelete",

        drmSLTable("l"),
        unsigned_long("key"),

        noPrefix = true
    )

    int(
        "drmSLNext",

        drmSLTable("l"),
        Unsafe..unsigned_long.p("key"),
        Unsafe..void.p.p("value"),

        noPrefix = true
    )

    int(
        "drmSLFirst",

        drmSLTable("l"),
        Unsafe..unsigned_long.p("key"),
        Unsafe..void.p.p("value"),

        noPrefix = true
    )

    void(
        "drmSLDump",

        drmSLTable("l"),

        noPrefix = true
    )

    int(
        "drmSLLookupNeighbors",

        drmSLTable("l"),
        unsigned_long("key"),
        Unsafe..unsigned_long.p("prev_key"),
        Unsafe..void.p.p("prev_value"),
        Unsafe..unsigned_long.p("next_key"),
        Unsafe..void.p.p("next_value"),

        noPrefix = true
    )

    int(
        "drmOpenOnce",

        Unsafe..void.p("unused"),
        charUTF8.const.p("BusID"),
        Unsafe..int.p("newlyopened"),

        noPrefix = true
    )

    int(
        "drmOpenOnceWithType",

        charUTF8.const.p("BusID"),
        Unsafe..int.p("newlyopened"),
        int("type"),

        noPrefix = true
    )

    void(
        "drmCloseOnce",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmSetMaster",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmDropMaster",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmIsMaster",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmHandleEvent",

        int("fd"),
        drmEventContextPtr("evctx"),

        noPrefix = true
    )

    charUTF8.p(
        "drmGetDeviceNameFromFd",

        int("fd"),

        noPrefix = true
    )

    charUTF8.p(
        "drmGetDeviceNameFromFd2",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmGetNodeTypeFromFd",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmPrimeHandleToFD",

        int("fd"),
        uint32_t("handle"),
        uint32_t("flags"),
        Unsafe..int.p("prime_fd"),

        noPrefix = true
    )

    int(
        "drmPrimeFDToHandle",

        int("fd"),
        int("prime_fd"),
        Unsafe..uint32_t.p("handle"),

        noPrefix = true
    )

    int(
        "drmCloseBufferHandle",

        int("fd"),
        uint32_t("handle"),

        noPrefix = true
    )

    charUTF8.p(
        "drmGetPrimaryDeviceNameFromFd",

        int("fd"),

        noPrefix = true
    )

    charUTF8.p(
        "drmGetRenderDeviceNameFromFd",

        int("fd"),

        noPrefix = true
    )

    int(
        "drmGetDevice",

        int("fd"),
        Unsafe..drmDevicePtr.p("device"),

        noPrefix = true
    )

    void(
        "drmFreeDevice",

        Unsafe..drmDevicePtr.p("device"),

        noPrefix = true
    )

    int(
        "drmGetDevices",

        Unsafe..drmDevicePtr.p("devices"),
        int("max_devices"),

        noPrefix = true
    )

    void(
        "drmFreeDevices",

        Unsafe..drmDevicePtr.p("devices"),
        int("count"),

        noPrefix = true
    )

    int(
        "drmGetDevice2",

        int("fd"),
        uint32_t("flags"),
        Unsafe..drmDevicePtr.p("device"),

        noPrefix = true
    )

    int(
        "drmGetDevices2",

        uint32_t("flags"),
        Unsafe..drmDevicePtr.p("devices"),
        int("max_devices"),

        noPrefix = true
    )

    int(
        "drmGetDeviceFromDevId",

        dev_t("dev_id"),
        uint32_t("flags"),
        Unsafe..drmDevicePtr.p("device"),

        noPrefix = true
    )

    int(
        "drmGetNodeTypeFromDevId",

        dev_t("devid"),

        noPrefix = true
    )

    int(
        "drmDevicesEqual",

        drmDevicePtr("a"),
        drmDevicePtr("b"),

        noPrefix = true
    )

    int(
        "drmSyncobjCreate",

        int("fd"),
        uint32_t("flags"),
        Unsafe..uint32_t.p("handle"),

        noPrefix = true
    )

    int(
        "drmSyncobjDestroy",

        int("fd"),
        uint32_t("handle"),

        noPrefix = true
    )

    int(
        "drmSyncobjHandleToFD",

        int("fd"),
        uint32_t("handle"),
        Unsafe..int.p("obj_fd"),

        noPrefix = true
    )

    int(
        "drmSyncobjFDToHandle",

        int("fd"),
        int("obj_fd"),
        Unsafe..uint32_t.p("handle"),

        noPrefix = true
    )

    int(
        "drmSyncobjImportSyncFile",

        int("fd"),
        uint32_t("handle"),
        int("sync_file_fd"),

        noPrefix = true
    )

    int(
        "drmSyncobjExportSyncFile",

        int("fd"),
        uint32_t("handle"),
        Unsafe..int.p("sync_file_fd"),

        noPrefix = true
    )

    int(
        "drmSyncobjWait",

        int("fd"),
        Unsafe..uint32_t.p("handles"),
        unsigned_int("num_handles"),
        int64_t("timeout_nsec"),
        unsigned_int("flags"),
        Unsafe..uint32_t.p("first_signaled"),

        noPrefix = true
    )

    int(
        "drmSyncobjReset",

        int("fd"),
        Unsafe..uint32_t.const.p("handles"),
        uint32_t("handle_count"),

        noPrefix = true
    )

    int(
        "drmSyncobjSignal",

        int("fd"),
        Unsafe..uint32_t.const.p("handles"),
        uint32_t("handle_count"),

        noPrefix = true
    )

    int(
        "drmSyncobjTimelineSignal",

        int("fd"),
        Unsafe..uint32_t.const.p("handles"),
        Unsafe..uint64_t.p("points"),
        uint32_t("handle_count"),

        noPrefix = true
    )

    int(
        "drmSyncobjTimelineWait",

        int("fd"),
        Unsafe..uint32_t.p("handles"),
        Unsafe..uint64_t.p("points"),
        unsigned_int("num_handles"),
        int64_t("timeout_nsec"),
        unsigned_int("flags"),
        Unsafe..uint32_t.p("first_signaled"),

        noPrefix = true
    )

    int(
        "drmSyncobjQuery",

        int("fd"),
        Unsafe..uint32_t.p("handles"),
        Unsafe..uint64_t.p("points"),
        uint32_t("handle_count"),

        noPrefix = true
    )

    int(
        "drmSyncobjQuery2",

        int("fd"),
        Unsafe..uint32_t.p("handles"),
        Unsafe..uint64_t.p("points"),
        uint32_t("handle_count"),
        uint32_t("flags"),

        noPrefix = true
    )

    int(
        "drmSyncobjTransfer",

        int("fd"),
        uint32_t("dst_handle"),
        uint64_t("dst_point"),
        uint32_t("src_handle"),
        uint64_t("src_point"),
        uint32_t("flags"),

        noPrefix = true
    )

    int(
        "drmSyncobjEventfd",

        int("fd"),
        uint32_t("handle"),
        uint64_t("point"),
        int("ev_fd"),
        uint32_t("flags"),

        noPrefix = true
    )

    charUTF8.p(
        "drmGetFormatModifierVendor",

        uint64_t("modifier"),

        noPrefix = true
    )

    charUTF8.p(
        "drmGetFormatModifierName",

        uint64_t("modifier"),

        noPrefix = true
    )

    charUTF8.p(
        "drmGetFormatName",

        uint32_t("format"),

        noPrefix = true
    )

    customMethod("""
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
    """)
}
