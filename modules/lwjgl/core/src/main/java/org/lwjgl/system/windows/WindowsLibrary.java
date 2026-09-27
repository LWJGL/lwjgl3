/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.windows;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;
import java.nio.charset.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.windows.Kernel32.*;
import static org.lwjgl.system.windows.WindowsUtil.*;

/** Implements a {@link SharedLibrary} on the Windows OS. */
@NullMarked
public class WindowsLibrary extends SharedLibrary.Default {

    // GetModuleHandle and GetProcAddress must be manually implemented using FFM to bootstrap the Kernel32 bindings.

    // Only the unbound linker handles can be initialized by Native Image. Keep DLL lookups in the process.
    private static final class Bootstrap {
        static final MethodHandle GetModuleHandleW = Linker.nativeLinker().downcallHandle(
            FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS),
            Linker.Option.captureCallState("GetLastError")
        );

        static final MethodHandle GetProcAddress = Linker.nativeLinker().downcallHandle(
            FunctionDescriptor.of(ValueLayout.JAVA_LONG, ValueLayout.JAVA_LONG, ValueLayout.JAVA_LONG)
        );
    }

    private static final SymbolLookup KERNEL32 = SymbolLookup.libraryLookup("kernel32", Arena.global());

    private static final MemorySegment GET_MODULE_HANDLE = KERNEL32.findOrThrow("GetModuleHandleW");
    private static final MemorySegment GET_PROC_ADDRESS  = KERNEL32.findOrThrow("GetProcAddress");

    private static final long GetLastError = Linker.Option.captureStateLayout()
        .byteOffset(MemoryLayout.PathElement.groupElement("GetLastError"));

    /** The LWJGL dll handle. */
    public static final long HINSTANCE = GetModuleHandleBootstrap(Library.JNI_LIBRARY_NAME);

    public WindowsLibrary(String name) {
        this(name, loadLibrary(name));
    }

    public WindowsLibrary(String name, long address) {
        super(name, address);
    }

    private static long loadLibrary(String name) {
        long handle;
        try (var stack = stackPush()) {
            var pi = stack.mallocInt(1);
            handle = LoadLibrary(pi, stack.UTF16(name));
            if (handle == NULL) {
                throw new UnsatisfiedLinkError("Failed to load library: " + name + " (error code = " + pi.get(0) + ")");
            }
        }
        return handle;
    }

    @Override
    public @Nullable String getPath() {
        var maxLen = 256;

        var buffer = memAlloc(maxLen);
        try {
            while (true) {
                int len, err;
                try (var stack = stackPush()) {
                    var pi = stack.mallocInt(1);
                    len = GetModuleFileName(pi, address(), buffer);
                    err = pi.get(0);
                }
                if (err == 0) {
                    return len == 0 ? null : memUTF16(buffer, len);
                }
                if (err != 0x7A/*ERROR_INSUFFICIENT_BUFFER*/) {
                    return null;
                }
                buffer = memRealloc(buffer, maxLen = maxLen * 3 / 2);
            }
        } finally {
            memFree(buffer);
        }
    }

    @Override
    public long getFunctionAddress(ByteBuffer functionName) {
        if (CHECKS) {
            checkNT1(functionName);
        }
        try {
            return (long)Bootstrap.GetProcAddress.invokeExact(GET_PROC_ADDRESS, address, memAddress(functionName));
        } catch (Throwable _) {
            // cannot happen
            return NULL;
        }
    }

    @Override
    public void free() {
        try (var stack = stackPush()) {
            var pi = stack.mallocInt(1);
            if (!FreeLibrary(pi, address())) {
                windowsThrowException("Failed to unload library: " + getName(), pi);
            }
        }
    }

    static long GetModuleHandleBootstrap(String lpModuleName) {
        try (var stack = stackPush()) {
            var captureState = stack.allocate(Linker.Option.captureStateLayout());

            var handle = (MemorySegment)Bootstrap.GetModuleHandleW.invokeExact(
                GET_MODULE_HANDLE,
                captureState,
                stack.allocateFrom(lpModuleName, ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN
                    ? StandardCharsets.UTF_16LE
                    : StandardCharsets.UTF_16BE)
            );

            // A successful GetModuleHandleW may leave the previous last-error code intact.
            if (handle.address() == NULL) {
                var error = captureState.get(ValueLayout.JAVA_INT, GetLastError);
                throw new UnsatisfiedLinkError("Failed to retrieve " + lpModuleName + " module handle, error code = " + error);
            }

            return handle.address();
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

}