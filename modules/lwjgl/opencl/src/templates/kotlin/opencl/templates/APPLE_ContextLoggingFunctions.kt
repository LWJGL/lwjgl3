/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opencl.templates

import org.lwjgl.generator.*
import opencl.*

val APPLE_ContextLoggingFunctions = "APPLEContextLoggingFunctions".nativeClassCL("APPLE_ContextLoggingFunctions", APPLE) {
    LongConstant(
        "clLogMessagesToSystemLogAPPLE".."CL.getICD().clLogMessagesToSystemLogAPPLE.address()"
    ).noPrefix()

    LongConstant(
        "clLogMessagesToStdoutAPPLE".."CL.getICD().clLogMessagesToStdoutAPPLE.address()"
    ).noPrefix()

    LongConstant(
        "clLogMessagesToStderrAPPLE".."CL.getICD().clLogMessagesToStderrAPPLE.address()"
    ).noPrefix()

    private..void("LogMessagesToSystemLogAPPLE", void())
    private..void("LogMessagesToStdoutAPPLE", void())
    private..void("LogMessagesToStderrAPPLE", void())
}