/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package egl.templates

import egl.*
import org.lwjgl.generator.*

val NV_stream_socket = "NVStreamSocket".nativeClassEGL("NV_stream_socket", postfix = NV) {
    ints(
        "STREAM_PROTOCOL_SOCKET_NV"..0x324B
    )

    ints(
        "SOCKET_HANDLE_NV"..0x324C,
        "SOCKET_TYPE_NV"..0x324D
    )
}

val NV_stream_socket_unix = "NVStreamSocketUnix".nativeClassEGL("NV_stream_socket_unix", postfix = NV) {
    ints(
        "SOCKET_TYPE_UNIX_NV"..0x324E
    )
}

val NV_stream_socket_inet = "NVStreamSocketINet".nativeClassEGL("NV_stream_socket_inet", postfix = NV) {
    ints(
        "SOCKET_TYPE_INET_NV"..0x324F
    )
}