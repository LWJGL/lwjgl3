/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl;

import org.apache.tools.ant.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import static org.lwjgl.CheckNative.*;

/** Host-independent fixtures for the native compatibility checks. */
public final class CheckNativeTest {

    private static final Path LIBRARY = Path.of("test");

    public static void main(String[] args) throws IOException {
        testCompilerLog();
        testELF();
        testMacOS();
        testWindows();
    }

    private static String command(String program, String... args) {
        return "Executing '" + program + "' with arguments:\n'" + String.join("'\n'", args) + "'\n\n";
    }

    private static BufferedReader logReader(String text) {
        return new BufferedReader(new StringReader(text));
    }

    private static void testCompilerLog() throws IOException {
        var mixed = command("/bin/sh", "-c", "echo compiling")
            + command("/usr/bin/gcc", "-O2", "-c", "test.c")
            + command("gcc", "-shared", "test.o", "-o", "libtest.so")
            + command("C:\\Windows\\System32\\cmd.exe", "/c", "echo compiling")
            + command("CL.EXE", "/nologo", "/c", "test.cpp")
            + command("cl", "/LD", "test.obj", "/link");
        if (checkFlags(logReader(mixed), List.of("gcc", "cl"), List.of()) != 2) {
            throw new AssertionError("Expected two compilations");
        }

        var clang = List.of("clang");
        var flags = List.of("-march=x86-64-v2");
        var partial = command("clang", "-c", flags.getFirst(), "first.c") + command("clang", "-O2", "-c", "second.c");
        reject("missing -march=x86-64-v2", () -> checkFlags(logReader(partial), clang, flags));
        reject("unexpected compiler gcc", () -> checkFlags(logReader(command("gcc", "-O2", "-c", "test.c")), List.of("gcc-14"), List.of()));
        reject("no compiler invocations", () -> checkFlags(logReader(command("clang", "-dynamiclib", "test.o")), clang, flags));
    }

    private static void testELF() throws IOException {
        var header = new byte[20];
        header[0] = 0x7F;
        header[1] = 'E';
        header[2] = 'L';
        header[3] = 'F';
        header[4] = 2;
        header[5] = 1;
        for (var entry : Map.of("x64", 62, "arm64", 183, "ppc64le", 21, "riscv64", 243).entrySet()) {
            header[18] = entry.getValue().byteValue();
            checkELF(LIBRARY, entry.getKey(), header);
        }
        header[18] = 62;
        reject("for arm64", () -> checkELF(LIBRARY, "arm64", header));
        header[5] = 2;
        reject("little-endian", () -> checkELF(LIBRARY, "x64", header));
        checkGLIBC(LIBRARY, "GLIBC_2.9 GLIBC_2.28 GLIBCXX_3.4");
        reject("GLIBC_2.29", () -> checkGLIBC(LIBRARY, "GLIBC_2.28 GLIBC_2.29"));
    }

    private static void testMacOS() throws IOException {
        var legacy = "cmd LC_VERSION_MIN_MACOSX\n version 10.15\n sdk 14.0\n";
        var modern = "cmd LC_BUILD_VERSION\n minos 12.0\n sdk 15.0\ncmd LC_ID_DYLIB\n version 42\n";
        checkMacOS(LIBRARY, "x64", legacy);
        checkMacOS(LIBRARY, "arm64", modern);
        reject("expected one", () -> checkMacOS(LIBRARY, "arm64", legacy + modern));
        reject("expected one", () -> checkMacOS(LIBRARY, "arm64", "cmd LC_ID_DYLIB\n version 12.0"));
        reject("requires macOS", () -> checkMacOS(LIBRARY, "arm64", modern.replace("12.0", "12.0.1")));

        var kosmicKrisp = Path.of("org/lwjgl/vulkan/libvulkan_kosmickrisp.dylib");
        var macos26 = "cmd LC_BUILD_VERSION\n minos 26.0\n sdk 27.3\n";
        checkMacOS(kosmicKrisp, "arm64", macos26);
        reject("expected 26.0", () -> checkMacOS(kosmicKrisp, "arm64", macos26.replace("26.0", "26.0.1")));
        reject("expected 12.0", () -> checkMacOS(kosmicKrisp, "x64", macos26));
        reject("expected 12.0", () -> checkMacOS(Path.of("libMoltenVK.dylib"), "arm64", macos26));
    }

    private static void testWindows() throws IOException {
        checkPE(LIBRARY, "x64", "8664 machine (x64)");
        checkPE(LIBRARY, "arm64", "AA64 machine (ARM64)");
        reject("expected x64", () -> checkPE(LIBRARY, "x64", "AA64 machine (ARM64)"));
        reject("expected arm64", () -> checkPE(LIBRARY, "arm64", ""));
    }

    private static void reject(String message, RunnableWithIO test) throws IOException {
        try {
            test.run();
        } catch (BuildException e) {
            if (e.getMessage().contains(message)) {
                return;
            }
            throw e;
        }
        throw new AssertionError("Expected failure containing " + message);
    }

    @FunctionalInterface
    private interface RunnableWithIO {
        void run() throws IOException;
    }
}
