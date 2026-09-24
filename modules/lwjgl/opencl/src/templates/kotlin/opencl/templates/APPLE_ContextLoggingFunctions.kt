/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opencl.templates

import org.lwjgl.generator.*
import opencl.*

val APPLE_ContextLoggingFunctions = "APPLEContextLoggingFunctions".nativeClassCL("APPLE_ContextLoggingFunctions", APPLE) {
    longs(
        "clLogMessagesToSystemLogAPPLE".."CL.getICD().clLogMessagesToSystemLogAPPLE.address()"
    ).noPrefix()

    longs(
        "clLogMessagesToStdoutAPPLE".."CL.getICD().clLogMessagesToStdoutAPPLE.address()"
    ).noPrefix()

    longs(
        "clLogMessagesToStderrAPPLE".."CL.getICD().clLogMessagesToStderrAPPLE.address()"
    ).noPrefix()

    private..void("LogMessagesToSystemLogAPPLE", void())
    private..void("LogMessagesToStdoutAPPLE", void())
    private..void("LogMessagesToStderrAPPLE", void())
}