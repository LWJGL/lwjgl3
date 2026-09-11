/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import java.lang.foreign.*;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class APPLEContextLoggingFunctions {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        void LogMessagesToSystemLogAPPLE(MemorySegment __functionAddress);
        void LogMessagesToStdoutAPPLE(MemorySegment __functionAddress);
        void LogMessagesToStderrAPPLE(MemorySegment __functionAddress);
    }

    public static final long clLogMessagesToSystemLogAPPLE = CL.getICD().clLogMessagesToSystemLogAPPLE.address();

    public static final long clLogMessagesToStdoutAPPLE = CL.getICD().clLogMessagesToStdoutAPPLE.address();

    public static final long clLogMessagesToStderrAPPLE = CL.getICD().clLogMessagesToStderrAPPLE.address();

    protected APPLEContextLoggingFunctions() {
        throw new UnsupportedOperationException();
    }

    // --- [ clLogMessagesToSystemLogAPPLE ] ---

    /** {@code void clLogMessagesToSystemLogAPPLE(void)} */
    private static void clLogMessagesToSystemLogAPPLE() {
        var __functionAddress = CL.getICD().clLogMessagesToSystemLogAPPLE;
        $.LogMessagesToSystemLogAPPLE(__functionAddress);
    }

    // --- [ clLogMessagesToStdoutAPPLE ] ---

    /** {@code void clLogMessagesToStdoutAPPLE(void)} */
    private static void clLogMessagesToStdoutAPPLE() {
        var __functionAddress = CL.getICD().clLogMessagesToStdoutAPPLE;
        $.LogMessagesToStdoutAPPLE(__functionAddress);
    }

    // --- [ clLogMessagesToStderrAPPLE ] ---

    /** {@code void clLogMessagesToStderrAPPLE(void)} */
    private static void clLogMessagesToStderrAPPLE() {
        var __functionAddress = CL.getICD().clLogMessagesToStderrAPPLE;
        $.LogMessagesToStderrAPPLE(__functionAddress);
    }

}