package core.linux.drm

import org.lwjgl.generator.*
import core.linux.*

val drmAddress = "drmAddress".handle
val drmBufDescPtr = "drmBufDescPtr".handle
val drmBufInfoPtr = "drmBufInfoPtr".handle
val drmBufMapPtr = "drmBufMapPtr".handle
val drmBufPtr = "drmBufPtr".handle
val drmDMAReqPtr = "drmDMAReqPtr".handle
val drmDevicePtr = "drmDevicePtr".handle
val drmEventContextPtr = "drmEventContextPtr".handle
val drmFauxBusInfoPtr = "drmFauxBusInfoPtr".handle
val drmHost1xBusInfoPtr = "drmHost1xBusInfoPtr".handle
val drmHost1xDeviceInfoPtr = "drmHost1xDeviceInfoPtr".handle
val drmHashTable = "drmHashTable".handle
val drmLockPtr = "drmLockPtr".handle
val drmRandomState = "drmRandomState".handle
val drmSLTable = "drmSLTable".handle
val drmPciBusInfoPtr = "drmPciBusInfoPtr".handle
val drmPciDeviceInfoPtr = "drmPciDeviceInfoPtr".handle
val drmPlatformBusInfoPtr = "drmPlatformBusInfoPtr".handle
val drmPlatformDeviceInfoPtr = "drmPlatformDeviceInfoPtr".handle
val drmRegionPtr = "drmRegionPtr".handle
val drmServerInfoPtr = "drmServerInfoPtr".handle
val drmSetVersionPtr = "drmSetVersionPtr".handle
val drmTextureRegionPtr = "drmTextureRegionPtr".handle
val drmUsbBusInfoPtr = "drmUsbBusInfoPtr".handle
val drmUsbDeviceInfoPtr = "drmUsbDeviceInfoPtr".handle
val drmVBlankPtr = "drmVBlankPtr".handle
val drmVBlankReplyPtr = "drmVBlankReplyPtr".handle
val drmVBlankReqPtr = "drmVBlankReqPtr".handle
val drmVersionPtr = "drmVersionPtr".handle
val drm_context_tFlagsPtr = "drm_context_tFlagsPtr".handle

val drmAddressPtr = typedef(void.p, "drmAddressPtr")
val drmSize = typedef(unsigned_int, "drmSize")
val drmSizePtr = typedef(unsigned_int.p, "drmSizePtr")
val drm_context_t = typedef(unsigned_int, "drm_context_t")
val drm_drawable_t = typedef(unsigned_int, "drm_drawable_t")
val drm_handle_t = typedef(unsigned_int, "drm_handle_t")
val drm_magic_t = typedef(unsigned_int, "drm_magic_t")

val drmBufDescFlags = "drmBufDescFlags".enumType
val drmDMAFlags = typedef(int, "drmDMAFlags")
val drmLockFlags = "drmLockFlags".enumType
val drmMapFlags = "drmMapFlags".enumType
val drmMapType = "drmMapType".enumType
val drmVBlankSeqType = "drmVBlankSeqType".enumType
val drm_context_tFlags = "drm_context_tFlags".enumType

val drmServerInfo = struct(Module.CORE_LINUX_DRM, "drmServerInfo") {
    Module.CORE_LINUX_DRM.callback {
        int(
            "debug_print",

            charUTF8.const.p("format"),
            va_list("ap")
        ) {}
    }("debug_print")
    Module.CORE_LINUX_DRM.callback {
        int(
            "load_module",

            charUTF8.const.p("name")
        ) {}
    }("load_module")
    Module.CORE_LINUX_DRM.callback {
        void(
            "get_perms",

             gid_t.p("gid"),
             mode_t.p("mode")
        ) {}
    }("get_perms")
}

val drmHashEntry = struct(Module.CORE_LINUX_DRM, "drmHashEntry") {
    int("fd")
    Module.CORE_LINUX_DRM.callback {
        void(
            "f",

             int("fd"),
             void.p("key"),
             void.p("value")
        ) {}
    }("f")
    void.p("tagTable")
}

val drmVersion = struct(Module.CORE_LINUX_DRM, "drmVersion") {
    int("version_major")
    int("version_minor")
    int("version_patchlevel")
    int("name_len")
    char.p("name")
    int("date_len")
    char.p("date")
    int("desc_len")
    char.p("desc")
}

val drmStatsT_data = struct(Module.CORE_LINUX_DRM, "drmStatsT_data") {
    unsigned_long("value")
    char.const.p("long_format")
    char.const.p("long_name")
    char.const.p("rate_format")
    char.const.p("rate_name")
    int("isvalue")
    char.const.p("mult_names")
    int("mult")
    int("verbose")
}

val drmStatsT = struct(Module.CORE_LINUX_DRM, "drmStatsT") {
    unsigned_long("count")
    drmStatsT_data("data")[15]
}

val drmBufDesc = struct(Module.CORE_LINUX_DRM, "drmBufDesc") {
    int("count")
    int("size")
    int("low_mark")
    int("high_mark")
}

val drmBufInfo = struct(Module.CORE_LINUX_DRM, "drmBufInfo") {
    int("count")
    drmBufDescPtr("list")
}

val drmBuf = struct(Module.CORE_LINUX_DRM, "drmBuf") {
    int("idx")
    int("total")
    int("used")
    drmAddress("address")
}

val drmBufMap = struct(Module.CORE_LINUX_DRM, "drmBufMap") {
    int("count")
    drmBufPtr("list")
}

val drmLock = struct(Module.CORE_LINUX_DRM, "drmLock") {
    unsigned_int("lock")
    char("padding")[60]
}

val drmDMAReq = struct(Module.CORE_LINUX_DRM, "drmDMAReq") {
    drm_context_t("context")
    int("send_count")
    int.p("send_list")
    int.p("send_sizes")
    drmDMAFlags("flags")
    int("request_count")
    int("request_size")
    int.p("request_list")
    int.p("request_sizes")
    int("granted_count")
}

val drmRegion = struct(Module.CORE_LINUX_DRM, "drmRegion") {
    drm_handle_t("handle")
    unsigned_int("offset")
    drmSize("size")
    drmAddress("map")
}

val drmTextureRegion = struct(Module.CORE_LINUX_DRM, "drmTextureRegion") {
    unsigned_char("next")
    unsigned_char("prev")
    unsigned_char("in_use")
    unsigned_char("padding")
    unsigned_int("age")
}

val drmVBlankReq = struct(Module.CORE_LINUX_DRM, "drmVBlankReq") {
    drmVBlankSeqType("type")
    unsigned_int("sequence")
    unsigned_long("signal")
}

val drmVBlankReply = struct(Module.CORE_LINUX_DRM, "drmVBlankReply") {
    drmVBlankSeqType("type")
    unsigned_int("sequence")
    long("tval_sec")
    long("tval_usec")
}

val drmVBlank = union(Module.CORE_LINUX_DRM, "drmVBlank") {
    drmVBlankReq("request")
    drmVBlankReply("reply")
}

val drmSetVersion = struct(Module.CORE_LINUX_DRM, "drmSetVersion") {
    int("drm_di_major")
    int("drm_di_minor")
    int("drm_dd_major")
    int("drm_dd_minor")
}

val drmEventContext = struct(Module.CORE_LINUX_DRM, "drmEventContext") {
    int("version")
    Module.CORE_LINUX_DRM.callback {
        void(
            "vblank_handler",

             int("fd"),
             unsigned_int("sequence"),
             unsigned_int("tv_sec"),
             unsigned_int("tv_usec"),
             void.p("user_data")
        ) {}
    }("vblank_handler")
    Module.CORE_LINUX_DRM.callback {
        void(
            "page_flip_handler",

             int("fd"),
             unsigned_int("sequence"),
             unsigned_int("tv_sec"),
             unsigned_int("tv_usec"),
             void.p("user_data")
        ) {}
    }("page_flip_handler")
    Module.CORE_LINUX_DRM.callback {
        void(
            "page_flip_handler2",

             int("fd"),
             unsigned_int("sequence"),
             unsigned_int("tv_sec"),
             unsigned_int("tv_usec"),
             unsigned_int("crtc_id"),
             void.p("user_data")
        ) {}
    }("page_flip_handler2")
    Module.CORE_LINUX_DRM.callback {
        void(
            "sequence_handler",

             int("fd"),
             uint64_t("sequence"),
             uint64_t("ns"),
             uint64_t("user_data")
        ) {}
    }("sequence_handler")
}

val drmPciBusInfo = struct(Module.CORE_LINUX_DRM, "drmPciBusInfo") {
    uint16_t("domain")
    uint8_t("bus")
    uint8_t("dev")
    uint8_t("func")
}

val drmPciDeviceInfo = struct(Module.CORE_LINUX_DRM, "drmPciDeviceInfo") {
    uint16_t("vendor_id")
    uint16_t("device_id")
    uint16_t("subvendor_id")
    uint16_t("subdevice_id")
    uint8_t("revision_id")
}

val drmUsbBusInfo = struct(Module.CORE_LINUX_DRM, "drmUsbBusInfo") {
    uint8_t("bus")
    uint8_t("dev")
}

val drmUsbDeviceInfo = struct(Module.CORE_LINUX_DRM, "drmUsbDeviceInfo") {
    uint16_t("vendor")
    uint16_t("product")
}

val drmPlatformBusInfo = struct(Module.CORE_LINUX_DRM, "drmPlatformBusInfo") {
    char("fullname")[512]
}

val drmPlatformDeviceInfo = struct(Module.CORE_LINUX_DRM, "drmPlatformDeviceInfo") {
    char.p.p("compatible")
}

val drmHost1xBusInfo = struct(Module.CORE_LINUX_DRM, "drmHost1xBusInfo") {
    char("fullname")[512]
}

val drmHost1xDeviceInfo = struct(Module.CORE_LINUX_DRM, "drmHost1xDeviceInfo") {
    char.p.p("compatible")
}

val drmFauxBusInfo = struct(Module.CORE_LINUX_DRM, "drmFauxBusInfo") {
    char("name")[512]
}

val drmDevice = struct(Module.CORE_LINUX_DRM, "drmDevice") {
    char.p.p("nodes")
    int("available_nodes")
    int("bustype")
    union {
        drmPciBusInfoPtr("pci")
        drmUsbBusInfoPtr("usb")
        drmPlatformBusInfoPtr("platform")
        drmHost1xBusInfoPtr("host1x")
        drmFauxBusInfoPtr("faux")
    }("businfo")
    union {
        drmPciDeviceInfoPtr("pci")
        drmUsbDeviceInfoPtr("usb")
        drmPlatformDeviceInfoPtr("platform")
        drmHost1xDeviceInfoPtr("host1x")
    }("deviceinfo")
}

val drm_ctx_flags = "enum drm_ctx_flags".enumType
val drm_dma_flags = "enum drm_dma_flags".enumType
val drm_lock_flags = "enum drm_lock_flags".enumType
val drm_map_flags = "enum drm_map_flags".enumType
val drm_map_type = "enum drm_map_type".enumType
val drm_stat_type = "enum drm_stat_type".enumType
val drm_vblank_seq_type = "enum drm_vblank_seq_type".enumType

val drm_clip_rect = struct(Module.CORE_LINUX_DRM, "drm_clip_rect", nativeName = "struct drm_clip_rect") {
    unsigned_short("x1")
    unsigned_short("y1")
    unsigned_short("x2")
    unsigned_short("y2")
}

val drm_drawable_info = struct(Module.CORE_LINUX_DRM, "drm_drawable_info", nativeName = "struct drm_drawable_info") {
    unsigned_int("num_rects")
    drm_clip_rect.p("rects")
}

val drm_tex_region = struct(Module.CORE_LINUX_DRM, "drm_tex_region", nativeName = "struct drm_tex_region") {
    unsigned_char("next")
    unsigned_char("prev")
    unsigned_char("in_use")
    unsigned_char("padding")
    unsigned_int("age")
}

val drm_hw_lock = struct(Module.CORE_LINUX_DRM, "drm_hw_lock", nativeName = "struct drm_hw_lock") {
    unsigned_int("lock")
    char("padding")[60]
}

val drm_version = struct(Module.CORE_LINUX_DRM, "drm_version", nativeName = "struct drm_version") {
    int("version_major")
    int("version_minor")
    int("version_patchlevel")
    __kernel_size_t("name_len")
    char.p("name")
    __kernel_size_t("date_len")
    char.p("date")
    __kernel_size_t("desc_len")
    char.p("desc")
}

val drm_unique = struct(Module.CORE_LINUX_DRM, "drm_unique", nativeName = "struct drm_unique") {
    __kernel_size_t("unique_len")
    char.p("unique")
}

val drm_list = struct(Module.CORE_LINUX_DRM, "drm_list", nativeName = "struct drm_list") {
    int("count")
    drm_version.p("version")
}

val drm_block = struct(Module.CORE_LINUX_DRM, "drm_block", nativeName = "struct drm_block") {
    int("unused")
}
val drm_control = struct(Module.CORE_LINUX_DRM, "drm_control", nativeName = "struct drm_control") {
    // The header uses an anonymous enum here.
    int("func")
    int("irq")
}

val drm_ctx_priv_map = struct(Module.CORE_LINUX_DRM, "drm_ctx_priv_map", nativeName = "struct drm_ctx_priv_map") {
    unsigned_int("ctx_id")
    void.p("handle")
}

val drm_map = struct(Module.CORE_LINUX_DRM, "drm_map", nativeName = "struct drm_map") {
    unsigned_long("offset")
    unsigned_long("size")
    drm_map_type("type")
    drm_map_flags("flags")
    void.p("handle")
    int("mtrr")
}

val drm_client = struct(Module.CORE_LINUX_DRM, "drm_client", nativeName = "struct drm_client") {
    int("idx")
    int("auth")
    unsigned_long("pid")
    unsigned_long("uid")
    unsigned_long("magic")
    unsigned_long("iocs")
}

val drm_stats = struct(Module.CORE_LINUX_DRM, "drm_stats", nativeName = "struct drm_stats") {
    unsigned_long("count")
    struct {
        unsigned_long("value")
        drm_stat_type("type")
    }("data")[15]
}

val drm_lock = struct(Module.CORE_LINUX_DRM, "drm_lock", nativeName = "struct drm_lock") {
    int("context")
    drm_lock_flags("flags")
}

val drm_buf_desc = struct(Module.CORE_LINUX_DRM, "drm_buf_desc", nativeName = "struct drm_buf_desc") {
    int("count")
    int("size")
    int("low_mark")
    int("high_mark")
    int("flags")
    unsigned_long("agp_start")
}

val drm_buf_info = struct(Module.CORE_LINUX_DRM, "drm_buf_info", nativeName = "struct drm_buf_info") {
    int("count")
    drm_buf_desc.p("list")
}

val drm_buf_free = struct(Module.CORE_LINUX_DRM, "drm_buf_free", nativeName = "struct drm_buf_free") {
    int("count")
    int.p("list")
}

val drm_buf_pub = struct(Module.CORE_LINUX_DRM, "drm_buf_pub", nativeName = "struct drm_buf_pub") {
    int("idx")
    int("total")
    int("used")
    void.p("address")
}

val drm_buf_map = struct(Module.CORE_LINUX_DRM, "drm_buf_map", nativeName = "struct drm_buf_map") {
    int("count")
    void.p("virtual")
    drm_buf_pub.p("list")
}

val drm_dma = struct(Module.CORE_LINUX_DRM, "drm_dma", nativeName = "struct drm_dma") {
    int("context")
    int("send_count")
    int.p("send_indices")
    int.p("send_sizes")
    drm_dma_flags("flags")
    int("request_count")
    int("request_size")
    int.p("request_indices")
    int.p("request_sizes")
    int("granted_count")
}

val drm_ctx = struct(Module.CORE_LINUX_DRM, "drm_ctx", nativeName = "struct drm_ctx") {
    drm_context_t("handle")
    drm_ctx_flags("flags")
}

val drm_ctx_res = struct(Module.CORE_LINUX_DRM, "drm_ctx_res", nativeName = "struct drm_ctx_res") {
    int("count")
    drm_ctx.p("contexts")
}

val drm_draw = struct(Module.CORE_LINUX_DRM, "drm_draw", nativeName = "struct drm_draw") {
    drm_drawable_t("handle")
}

val drm_update_draw = struct(Module.CORE_LINUX_DRM, "drm_update_draw", nativeName = "struct drm_update_draw") {
    drm_drawable_t("handle")
    unsigned_int("type")
    unsigned_int("num")
    unsigned_long_long("data")
}

val drm_auth = struct(Module.CORE_LINUX_DRM, "drm_auth", nativeName = "struct drm_auth") {
    drm_magic_t("magic")
}

val drm_irq_busid = struct(Module.CORE_LINUX_DRM, "drm_irq_busid", nativeName = "struct drm_irq_busid") {
    int("irq")
    int("busnum")
    int("devnum")
    int("funcnum")
}

val drm_wait_vblank_request = struct(Module.CORE_LINUX_DRM, "drm_wait_vblank_request", nativeName = "struct drm_wait_vblank_request") {
    drm_vblank_seq_type("type")
    unsigned_int("sequence")
    unsigned_long("signal")
}

val drm_wait_vblank_reply = struct(Module.CORE_LINUX_DRM, "drm_wait_vblank_reply", nativeName = "struct drm_wait_vblank_reply") {
    drm_vblank_seq_type("type")
    unsigned_int("sequence")
    long("tval_sec")
    long("tval_usec")
}

val drm_wait_vblank = union(Module.CORE_LINUX_DRM, "drm_wait_vblank", nativeName = "union drm_wait_vblank") {
    drm_wait_vblank_request("request")
    drm_wait_vblank_reply("reply")
}

val drm_modeset_ctl = struct(Module.CORE_LINUX_DRM, "drm_modeset_ctl", nativeName = "struct drm_modeset_ctl") {
    __u32("crtc")
    __u32("cmd")
}

val drm_agp_mode = struct(Module.CORE_LINUX_DRM, "drm_agp_mode", nativeName = "struct drm_agp_mode") {
    unsigned_long("mode")
}

val drm_agp_buffer = struct(Module.CORE_LINUX_DRM, "drm_agp_buffer", nativeName = "struct drm_agp_buffer") {
    unsigned_long("size")
    unsigned_long("handle")
    unsigned_long("type")
    unsigned_long("physical")
}

val drm_agp_binding = struct(Module.CORE_LINUX_DRM, "drm_agp_binding", nativeName = "struct drm_agp_binding") {
    unsigned_long("handle")
    unsigned_long("offset")
}

val drm_agp_info = struct(Module.CORE_LINUX_DRM, "drm_agp_info", nativeName = "struct drm_agp_info") {
    int("agp_version_major")
    int("agp_version_minor")
    unsigned_long("mode")
    unsigned_long("aperture_base")
    unsigned_long("aperture_size")
    unsigned_long("memory_allowed")
    unsigned_long("memory_used")
    unsigned_short("id_vendor")
    unsigned_short("id_device")
}

val drm_scatter_gather = struct(Module.CORE_LINUX_DRM, "drm_scatter_gather", nativeName = "struct drm_scatter_gather") {
    unsigned_long("size")
    unsigned_long("handle")
}

val drm_set_version = struct(Module.CORE_LINUX_DRM, "drm_set_version", nativeName = "struct drm_set_version") {
    int("drm_di_major")
    int("drm_di_minor")
    int("drm_dd_major")
    int("drm_dd_minor")
}

val drm_gem_close = struct(Module.CORE_LINUX_DRM, "drm_gem_close", nativeName = "struct drm_gem_close") {
    __u32("handle")
    __u32("pad")
}

val drm_gem_flink = struct(Module.CORE_LINUX_DRM, "drm_gem_flink", nativeName = "struct drm_gem_flink") {
    __u32("handle")
    __u32("name")
}

val drm_gem_open = struct(Module.CORE_LINUX_DRM, "drm_gem_open", nativeName = "struct drm_gem_open") {
    __u32("name")
    __u32("handle")
    __u64("size")
}

val drm_gem_change_handle = struct(Module.CORE_LINUX_DRM, "drm_gem_change_handle", nativeName = "struct drm_gem_change_handle") {
    __u32("handle")
    __u32("new_handle")
}

val drm_get_cap = struct(Module.CORE_LINUX_DRM, "drm_get_cap", nativeName = "struct drm_get_cap") {
    __u64("capability")
    __u64("value")
}

val drm_set_client_cap = struct(Module.CORE_LINUX_DRM, "drm_set_client_cap", nativeName = "struct drm_set_client_cap") {
    __u64("capability")
    __u64("value")
}

val drm_prime_handle = struct(Module.CORE_LINUX_DRM, "drm_prime_handle", nativeName = "struct drm_prime_handle") {
    __u32("handle")
    __u32("flags")
    __s32("fd")
}

val drm_syncobj_create = struct(Module.CORE_LINUX_DRM, "drm_syncobj_create", nativeName = "struct drm_syncobj_create") {
    __u32("handle")
    __u32("flags")
}

val drm_syncobj_destroy = struct(Module.CORE_LINUX_DRM, "drm_syncobj_destroy", nativeName = "struct drm_syncobj_destroy") {
    __u32("handle")
    __u32("pad")
}

val drm_syncobj_handle = struct(Module.CORE_LINUX_DRM, "drm_syncobj_handle", nativeName = "struct drm_syncobj_handle") {
    __u32("handle")
    __u32("flags")
    __s32("fd")
    __u32("pad")
    __u64("point")
}

val drm_syncobj_transfer = struct(Module.CORE_LINUX_DRM, "drm_syncobj_transfer", nativeName = "struct drm_syncobj_transfer") {
    __u32("src_handle")
    __u32("dst_handle")
    __u64("src_point")
    __u64("dst_point")
    __u32("flags")
    __u32("pad")
}

val drm_syncobj_wait = struct(Module.CORE_LINUX_DRM, "drm_syncobj_wait", nativeName = "struct drm_syncobj_wait") {
    __u64("handles")
    __s64("timeout_nsec")
    __u32("count_handles")
    __u32("flags")
    __u32("first_signaled")
    __u32("pad")
    __u64("deadline_nsec")
}

val drm_syncobj_timeline_wait = struct(Module.CORE_LINUX_DRM, "drm_syncobj_timeline_wait", nativeName = "struct drm_syncobj_timeline_wait") {
    __u64("handles")
    __u64("points")
    __s64("timeout_nsec")
    __u32("count_handles")
    __u32("flags")
    __u32("first_signaled")
    __u32("pad")
    __u64("deadline_nsec")
}

val drm_syncobj_eventfd = struct(Module.CORE_LINUX_DRM, "drm_syncobj_eventfd", nativeName = "struct drm_syncobj_eventfd") {
    __u32("handle")
    __u32("flags")
    __u64("point")
    __s32("fd")
    __u32("pad")
}

val drm_syncobj_array = struct(Module.CORE_LINUX_DRM, "drm_syncobj_array", nativeName = "struct drm_syncobj_array") {
    __u64("handles")
    __u32("count_handles")
    __u32("pad")
}

val drm_syncobj_timeline_array = struct(Module.CORE_LINUX_DRM, "drm_syncobj_timeline_array", nativeName = "struct drm_syncobj_timeline_array") {
    __u64("handles")
    __u64("points")
    __u32("count_handles")
    __u32("flags")
}

val drm_crtc_get_sequence = struct(Module.CORE_LINUX_DRM, "drm_crtc_get_sequence", nativeName = "struct drm_crtc_get_sequence") {
    __u32("crtc_id")
    __u32("active")
    __u64("sequence")
    __s64("sequence_ns")
}

val drm_crtc_queue_sequence = struct(Module.CORE_LINUX_DRM, "drm_crtc_queue_sequence", nativeName = "struct drm_crtc_queue_sequence") {
    __u32("crtc_id")
    __u32("flags")
    __u64("sequence")
    __u64("user_data")
}

val drm_set_client_name = struct(Module.CORE_LINUX_DRM, "drm_set_client_name", nativeName = "struct drm_set_client_name") {
    __u64("name_len")
    __u64("name")
}

val drm_event = struct(Module.CORE_LINUX_DRM, "drm_event", nativeName = "struct drm_event") {
    __u32("type")
    __u32("length")
}

val drm_event_vblank = struct(Module.CORE_LINUX_DRM, "drm_event_vblank", nativeName = "struct drm_event_vblank") {
    drm_event("base")
    __u64("user_data")
    __u32("tv_sec")
    __u32("tv_usec")
    __u32("sequence")
    __u32("crtc_id")
}

val drm_event_crtc_sequence = struct(Module.CORE_LINUX_DRM, "drm_event_crtc_sequence", nativeName = "struct drm_event_crtc_sequence") {
    drm_event("base")
    __u64("user_data")
    __s64("time_ns")
    __u64("sequence")
}

val drm_agp_binding_t = typedef(drm_agp_binding, "drm_agp_binding_t")
val drm_agp_buffer_t = typedef(drm_agp_buffer, "drm_agp_buffer_t")
val drm_agp_info_t = typedef(drm_agp_info, "drm_agp_info_t")
val drm_agp_mode_t = typedef(drm_agp_mode, "drm_agp_mode_t")
val drm_auth_t = typedef(drm_auth, "drm_auth_t")
val drm_block_t = typedef(drm_block, "drm_block_t")
val drm_buf_desc_t = typedef(drm_buf_desc, "drm_buf_desc_t")
val drm_buf_free_t = typedef(drm_buf_free, "drm_buf_free_t")
val drm_buf_info_t = typedef(drm_buf_info, "drm_buf_info_t")
val drm_buf_map_t = typedef(drm_buf_map, "drm_buf_map_t")
val drm_buf_pub_t = typedef(drm_buf_pub, "drm_buf_pub_t")
val drm_client_t = typedef(drm_client, "drm_client_t")
val drm_clip_rect_t = typedef(drm_clip_rect, "drm_clip_rect_t")
val drm_control_t = typedef(drm_control, "drm_control_t")
val drm_ctx_flags_t = typedef(drm_ctx_flags, "drm_ctx_flags_t")
val drm_ctx_priv_map_t = typedef(drm_ctx_priv_map, "drm_ctx_priv_map_t")
val drm_ctx_res_t = typedef(drm_ctx_res, "drm_ctx_res_t")
val drm_ctx_t = typedef(drm_ctx, "drm_ctx_t")
val drm_dma_flags_t = typedef(drm_dma_flags, "drm_dma_flags_t")
val drm_dma_t = typedef(drm_dma, "drm_dma_t")
val drm_draw_t = typedef(drm_draw, "drm_draw_t")
val drm_drawable_info_t = typedef(drm_drawable_info, "drm_drawable_info_t")
val drm_drawable_info_type_t = typedef(int, "drm_drawable_info_type_t")
val drm_hw_lock_t = typedef(drm_hw_lock, "drm_hw_lock_t")
val drm_irq_busid_t = typedef(drm_irq_busid, "drm_irq_busid_t")
val drm_list_t = typedef(drm_list, "drm_list_t")
val drm_lock_flags_t = typedef(drm_lock_flags, "drm_lock_flags_t")
val drm_lock_t = typedef(drm_lock, "drm_lock_t")
val drm_map_flags_t = typedef(drm_map_flags, "drm_map_flags_t")
val drm_map_t = typedef(drm_map, "drm_map_t")
val drm_map_type_t = typedef(drm_map_type, "drm_map_type_t")
val drm_scatter_gather_t = typedef(drm_scatter_gather, "drm_scatter_gather_t")
val drm_set_version_t = typedef(drm_set_version, "drm_set_version_t")
val drm_stat_type_t = typedef(drm_stat_type, "drm_stat_type_t")
val drm_stats_t = typedef(drm_stats, "drm_stats_t")
val drm_tex_region_t = typedef(drm_tex_region, "drm_tex_region_t")
val drm_unique_t = typedef(drm_unique, "drm_unique_t")
val drm_update_draw_t = typedef(drm_update_draw, "drm_update_draw_t")
val drm_vblank_seq_type_t = typedef(drm_vblank_seq_type, "drm_vblank_seq_type_t")
val drm_version_t = typedef(drm_version, "drm_version_t")
val drm_wait_vblank_t = typedef(drm_wait_vblank, "drm_wait_vblank_t")
