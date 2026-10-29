/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.linux.liburing.templates

import org.lwjgl.generator.*
import core.linux.*
import core.linux.liburing.*

val LibIOURing = "LibIOURing".nativeClass(Module.CORE_LINUX_LIBURING, nativeSubPath = "linux", prefixConstant = "IORING_", prefixMethod = "io_uring_", binding = NativeBinding(Module.CORE_LINUX_LIBURING)) {
    nativeDirective(
        """DISABLE_WARNINGS()
#ifdef LWJGL_LINUX
    _Pragma("GCC diagnostic ignored \"-Wsign-compare\"")
#endif
#include "syscall.h"
ENABLE_WARNINGS()""")

    ints(
        "RW_ATTR_FLAG_PI".."1 << 0"
    )

    ints(
        "FILE_INDEX_ALLOC".."~0"
    )

    ints("MAX_ENTRIES".."4096")

    "enum io_uring_sqe_flags_bit".enum(
        "IOSQE_FIXED_FILE_BIT".."0",
        "IOSQE_IO_DRAIN_BIT",
        "IOSQE_IO_LINK_BIT",
        "IOSQE_IO_HARDLINK_BIT",
        "IOSQE_ASYNC_BIT",
        "IOSQE_BUFFER_SELECT_BIT",
        "IOSQE_CQE_SKIP_SUCCESS_BIT"
    ).noPrefix()

    ints(
        "IOSQE_FIXED_FILE".."1 << IOSQE_FIXED_FILE_BIT",
        "IOSQE_IO_DRAIN".."1 << IOSQE_IO_DRAIN_BIT",
        "IOSQE_IO_LINK".."1 << IOSQE_IO_LINK_BIT",
        "IOSQE_IO_HARDLINK".."1 << IOSQE_IO_HARDLINK_BIT",
        "IOSQE_ASYNC".."1 << IOSQE_ASYNC_BIT",
        "IOSQE_BUFFER_SELECT".."1 << IOSQE_BUFFER_SELECT_BIT",
        "IOSQE_CQE_SKIP_SUCCESS".."1 << IOSQE_CQE_SKIP_SUCCESS_BIT"
    ).noPrefix()

    ints(
        "SETUP_IOPOLL".."1 << 0",
        "SETUP_SQPOLL".."1 << 1",
        "SETUP_SQ_AFF".."1 << 2",
        "SETUP_CQSIZE".."1 << 3",
        "SETUP_CLAMP".."1 << 4",
        "SETUP_ATTACH_WQ".."1 << 5",
        "SETUP_R_DISABLED".."1 << 6",
        "SETUP_SUBMIT_ALL".."1 << 7",
        "SETUP_COOP_TASKRUN".."1 << 8",
        "SETUP_TASKRUN_FLAG".."1 << 9",
        "SETUP_SQE128".."1 << 10",
        "SETUP_CQE32".."1 << 11",
        "SETUP_SINGLE_ISSUER".."1 << 12",
        "SETUP_DEFER_TASKRUN".."1 << 13",
        "SETUP_NO_MMAP".."1 << 14",
        "SETUP_REGISTERED_FD_ONLY".."1 << 15",
        "SETUP_NO_SQARRAY".."1 << 16",
        "SETUP_HYBRID_IOPOLL".."1 << 17",
        "SETUP_CQE_MIXED".."1 << 18",
        "SETUP_SQE_MIXED".."1 << 19",
        "SETUP_SQ_REWIND".."1 << 20"
    )

    "enum io_uring_op".enum(
        "OP_NOP".."0",
        "OP_READV",
        "OP_WRITEV",
        "OP_FSYNC",
        "OP_READ_FIXED",
        "OP_WRITE_FIXED",
        "OP_POLL_ADD",
        "OP_POLL_REMOVE",
        "OP_SYNC_FILE_RANGE",
        "OP_SENDMSG",
        "OP_RECVMSG",
        "OP_TIMEOUT",
        "OP_TIMEOUT_REMOVE",
        "OP_ACCEPT",
        "OP_ASYNC_CANCEL",
        "OP_LINK_TIMEOUT",
        "OP_CONNECT",
        "OP_FALLOCATE",
        "OP_OPENAT",
        "OP_CLOSE",
        "OP_FILES_UPDATE",
        "OP_STATX",
        "OP_READ",
        "OP_WRITE",
        "OP_FADVISE",
        "OP_MADVISE",
        "OP_SEND",
        "OP_RECV",
        "OP_OPENAT2",
        "OP_EPOLL_CTL",
        "OP_SPLICE",
        "OP_PROVIDE_BUFFERS",
        "OP_REMOVE_BUFFERS",
        "OP_TEE",
        "OP_SHUTDOWN",
        "OP_RENAMEAT",
        "OP_UNLINKAT",
        "OP_MKDIRAT",
        "OP_SYMLINKAT",
        "OP_LINKAT",
        "OP_MSG_RING",
	    "OP_FSETXATTR",
	    "OP_SETXATTR",
	    "OP_FGETXATTR",
	    "OP_GETXATTR",
	    "OP_SOCKET",
	    "OP_URING_CMD",
        "OP_SEND_ZC",
        "OP_SENDMSG_ZC",
        "OP_READ_MULTISHOT",
        "OP_WAITID",
        "OP_FUTEX_WAIT",
        "OP_FUTEX_WAKE",
        "OP_FUTEX_WAITV",
        "OP_FIXED_FD_INSTALL",
        "OP_FTRUNCATE",
        "OP_BIND",
        "OP_LISTEN",
        "OP_RECV_ZC",
        "OP_EPOLL_WAIT",
        "OP_READV_FIXED",
        "OP_WRITEV_FIXED",
        "OP_PIPE",
        "OP_NOP128",
        "OP_URING_CMD128",
        "OP_LAST"
    )

    ints(
        "URING_CMD_FIXED".."1 << 0",
        "URING_CMD_MASK".."IORING_URING_CMD_FIXED"
    )

    ints(
        "FSYNC_DATASYNC".."1 << 0"
    )

    ints(
        "TIMEOUT_ABS".."1 << 0",
        "TIMEOUT_UPDATE".."1 << 1",
        "TIMEOUT_BOOTTIME".."1 << 2",
        "TIMEOUT_REALTIME".."1 << 3",
        "LINK_TIMEOUT_UPDATE".."1 << 4",
        "TIMEOUT_ETIME_SUCCESS".."1 << 5",
        "TIMEOUT_MULTISHOT".."1 << 6",
        "TIMEOUT_IMMEDIATE_ARG".."1 << 7",
        "TIMEOUT_CLOCK_MASK".."IORING_TIMEOUT_BOOTTIME | IORING_TIMEOUT_REALTIME",
        "TIMEOUT_UPDATE_MASK".."IORING_TIMEOUT_UPDATE | IORING_LINK_TIMEOUT_UPDATE"
    )

    ints(
        "SPLICE_F_FD_IN_FIXED".."1 << 31"
    )

    ints(
        "POLL_ADD_MULTI".."1 << 0",
        "POLL_UPDATE_EVENTS".."1 << 1",
        "POLL_UPDATE_USER_DATA".."1 << 2",
        "POLL_ADD_LEVEL".."1 << 3"
    )

    ints(
        "ASYNC_CANCEL_ALL".."1 << 0",
        "ASYNC_CANCEL_FD".."1 << 1",
        "ASYNC_CANCEL_ANY".."1 << 2",
        "ASYNC_CANCEL_FD_FIXED".."1 << 3",
        "ASYNC_CANCEL_USERDATA".."1 << 4",
        "ASYNC_CANCEL_OP".."1 << 5"
    )

    ints(
        "RECVSEND_POLL_FIRST".."1 << 0",
        "RECV_MULTISHOT".."1 << 1",
        "RECVSEND_FIXED_BUF".."1 << 2",
        "SEND_ZC_REPORT_USAGE".."1 << 3",
        "RECVSEND_BUNDLE".."1 << 4",
        "SEND_VECTORIZED".."1 << 5"
    )

    ints("NOTIF_USAGE_ZC_COPIED".."1 << 31")

    ints(
        "ACCEPT_MULTISHOT".."1 << 0",
        "ACCEPT_DONTWAIT".."1 << 1",
        "ACCEPT_POLL_FIRST".."1 << 2"
    )

    "enum io_uring_msg_ring_flags".enum(
        "MSG_DATA".."0",
        "MSG_SEND_FD"
    )

    ints(
        "MSG_RING_CQE_SKIP".."1 << 0",
        "MSG_RING_FLAGS_PASS".."1 << 1"
    )

    ints(
        "FIXED_FD_NO_CLOEXEC".."1 << 0"
    )

    ints(
        "NOP_INJECT_RESULT".."1 << 0",
        "NOP_CQE32".."1 << 5"
    )

    ints(
        "CQE_F_BUFFER".."1 << 0",
        "CQE_F_MORE".."1 << 1",
        "CQE_F_SOCK_NONEMPTY".."1 << 2",
        "CQE_F_NOTIF".."1 << 3",
        "CQE_F_BUF_MORE".."1 << 4",
        "CQE_F_SKIP".."1 << 5",
        "CQE_F_32".."1 << 15"
    )

    ints(
        "CQE_BUFFER_SHIFT".."16"
    )

    longs(
        "OFF_SQ_RING".."0L",
        "OFF_CQ_RING".."0x8000000L",
        "OFF_SQES".."0x10000000L",
        "OFF_PBUF_RING".."0x80000000L",
        "OFF_PBUF_SHIFT".."16",
        "OFF_MMAP_MASK".."0xf8000000L",
    )

    ints(
        "SQ_NEED_WAKEUP".."1 << 0",
        "SQ_CQ_OVERFLOW".."1 << 1",
        "SQ_TASKRUN".."1 << 2"
    )

    ints(
        "CQ_EVENTFD_DISABLED".."1 << 0"
    )

    ints(
        "ENTER_GETEVENTS".."1 << 0",
        "ENTER_SQ_WAKEUP".."1 << 1",
        "ENTER_SQ_WAIT".."1 << 2",
        "ENTER_EXT_ARG".."1 << 3",
        "ENTER_REGISTERED_RING".."1 << 4",
        "ENTER_ABS_TIMER".."1 << 5",
        "ENTER_EXT_ARG_REG".."1 << 6",
        "ENTER_NO_IOWAIT".."1 << 7"
    )

    ints(
        "FEAT_SINGLE_MMAP".."1 << 0",
        "FEAT_NODROP".."1 << 1",
        "FEAT_SUBMIT_STABLE".."1 << 2",
        "FEAT_RW_CUR_POS".."1 << 3",
        "FEAT_CUR_PERSONALITY".."1 << 4",
        "FEAT_FAST_POLL".."1 << 5",
        "FEAT_POLL_32BITS".."1 << 6",
        "FEAT_SQPOLL_NONFIXED".."1 << 7",
        "FEAT_EXT_ARG".."1 << 8",
        "FEAT_NATIVE_WORKERS".."1 << 9",
        "FEAT_RSRC_TAGS".."1 << 10",
        "FEAT_CQE_SKIP".."1 << 11",
        "FEAT_LINKED_FILE".."1 << 12",
        "FEAT_REG_REG_RING".."1 << 13",
        "FEAT_RECVSEND_BUNDLE".."1 << 14",
        "FEAT_MIN_TIMEOUT".."1 << 15",
        "FEAT_RW_ATTR".."1 << 16",
        "FEAT_NO_IOWAIT".."1 << 17"
    )

    "enum io_uring_register_op".enum(
        "REGISTER_BUFFERS".."0",
        "UNREGISTER_BUFFERS",
        "REGISTER_FILES",
        "UNREGISTER_FILES",
        "REGISTER_EVENTFD",
        "UNREGISTER_EVENTFD",
        "REGISTER_FILES_UPDATE",
        "REGISTER_EVENTFD_ASYNC",
        "REGISTER_PROBE",
        "REGISTER_PERSONALITY",
        "UNREGISTER_PERSONALITY",
        "REGISTER_RESTRICTIONS",
        "REGISTER_ENABLE_RINGS",
        "REGISTER_FILES2",
        "REGISTER_FILES_UPDATE2",
        "REGISTER_BUFFERS2",
        "REGISTER_BUFFERS_UPDATE",
        "REGISTER_IOWQ_AFF",
        "UNREGISTER_IOWQ_AFF",
        "REGISTER_IOWQ_MAX_WORKERS",
        "REGISTER_RING_FDS",
        "UNREGISTER_RING_FDS",
        "REGISTER_PBUF_RING",
        "UNREGISTER_PBUF_RING",
        "REGISTER_SYNC_CANCEL",
        "REGISTER_FILE_ALLOC_RANGE",
        "REGISTER_PBUF_STATUS",
        "REGISTER_NAPI",
        "UNREGISTER_NAPI",
        "REGISTER_CLOCK",
        "REGISTER_CLONE_BUFFERS",
        "REGISTER_SEND_MSG_RING",
        "REGISTER_ZCRX_IFQ",
        "REGISTER_RESIZE_RINGS",
        "REGISTER_MEM_REGION",
        "REGISTER_QUERY",
        "REGISTER_ZCRX_CTRL",
        "REGISTER_BPF_FILTER",

        "REGISTER_LAST",

        "REGISTER_USE_REGISTERED_RING".."1 << 31"
    )

    "enum io_wq_type".enum(
        "IO_WQ_BOUND".."0",
        "IO_WQ_UNBOUND"
    ).noPrefix()

    enum.values(
        "MEM_REGION_TYPE_USER".."1"
    )

    enum.values(
        "MEM_REGION_REG_WAIT_ARG".."1"
    )

    ints(
        "RSRC_REGISTER_SPARSE".."1 << 0"
    )

    ints(
        "REGISTER_FILES_SKIP".."-2"
    )

    ints(
        "IO_URING_OP_SUPPORTED".."1 << 0"
    ).noPrefix()

    enum.values(
        "REGISTER_SRC_REGISTERED".."1 << 0",
        "REGISTER_DST_REPLACE".."1 << 1"
    )

    "enum io_uring_register_pbuf_ring_flags".enum(
        "IOU_PBUF_RING_MMAP".."1",
        "IOU_PBUF_RING_INC".."2"
    ).noPrefix()

    "enum io_uring_register_restriction_op".enum(
        "RESTRICTION_REGISTER_OP".."0",
        "RESTRICTION_SQE_OP",
        "RESTRICTION_SQE_FLAGS_ALLOWED",
        "RESTRICTION_SQE_FLAGS_REQUIRED",
        "RESTRICTION_LAST"
    )

    enum.values(
        "REG_WAIT_TS".."1 << 0"
    )

    "enum io_uring_socket_op".enum(
        "SOCKET_URING_OP_SIOCINQ".."0",
        "SOCKET_URING_OP_SIOCOUTQ",
        "SOCKET_URING_OP_GETSOCKOPT",
        "SOCKET_URING_OP_SETSOCKOPT",
        "SOCKET_URING_OP_TX_TIMESTAMP",
        "SOCKET_URING_OP_GETSOCKNAME"
    ).noPrefix()

    ints(
        "TIMESTAMP_HW_SHIFT".."16",
        "TIMESTAMP_TYPE_SHIFT".."IORING_TIMESTAMP_HW_SHIFT + 1",
        "CQE_F_TSTAMP_HW".."1 << IORING_TIMESTAMP_HW_SHIFT"
    )

    ints("ZCRX_AREA_SHIFT".."48")
    longs("ZCRX_AREA_MASK".."~((1L << IORING_ZCRX_AREA_SHIFT) - 1)")

    "enum io_uring_zcrx_area_flags".enum(
        "ZCRX_AREA_DMABUF".."1"
    )

    "enum zcrx_reg_flags".enum(
        "ZCRX_REG_IMPORT".."1",
        "ZCRX_REG_NODEV"
    )

    "enum zcrx_features".enum(
        "ZCRX_FEATURE_RX_PAGE_SIZE".."1 << 0"
    )

    NativeName("__sys_io_uring_setup")..int(
        "setup",

        CaptureCallState.errno.param,
        unsigned("entries"),
        io_uring_params.p("p")
    )

    NativeName("__sys_io_uring_register")..int(
        "register",

        CaptureCallState.errno.param,
        unsigned_int("fd"),
        unsigned("opcode"),
        nullable..opaque_const_p("arg"),
        unsigned("nr_args")
    )

    NativeName("__sys_io_uring_enter2")..int(
        "enter2",

        CaptureCallState.errno.param,
        unsigned_int("fd"),
        unsigned("to_submit"),
        unsigned("min_complete"),
        unsigned("flags"),
        nullable..opaque_p("arg"),
        size_t("sz")
    )

    NativeName("__sys_io_uring_enter")..int(
        "enter",

        CaptureCallState.errno.param,
        unsigned_int("fd"),
        unsigned("to_submit"),
        unsigned("min_complete"),
        unsigned("flags"),
        nullable..sigset_t.p("sig")
    )
}