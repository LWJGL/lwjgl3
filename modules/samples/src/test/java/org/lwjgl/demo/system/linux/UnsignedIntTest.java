/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.system.linux;

import org.lwjgl.system.*;

import java.nio.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

/**
 * Tests uint32_t argument extension through LWJGL's FFM bindings.
 * Run with {@code ant demo -Dclass=org.lwjgl.demo.system.linux.UnsignedIntTest} to rebuild the native probes in common_tools.c.
 *
 * <p>The first and ninth integer arguments are unsigned in the callee, and are annotated with @FFMUnsigned in the binding. PPC64LE ELFv2 requires
 * unsigned arguments to be zero-extended to 64 bits, including stack arguments. The callee widens them to jlong and writes both results to memory;
 * returning an int would discard the upper bits and hide the problem. The control accepts jint and converts to uint32_t in C before calling the
 * same callee.</p>
 *
 * <p>Use an optimized native build (the default). On PPC64LE, high-bit-set inputs may produce sign-extended results in the direct call. A compiler
 * may repair the extension, particularly when loading the stack argument, so a passing case does not prove ABI compliance. Windows x64 should pass
 * all cases. A mismatch fails the test after printing every result.</p>
 */
public final class UnsignedIntTest {

    public static final Binding BINDING = ffmGenerate(Binding.class, MethodHandles.lookup());

    @FFMFunctionAddress
    public interface Binding {
        void unsignedArguments(MemorySegment address, @FFMUnsigned int a, int b, int c, int d, int e, int f, int g, int h, @FFMUnsigned int i, @FFMPointer long result);
        void control(MemorySegment address, int a, int b, int c, int d, int e, int f, int g, int h, int i, @FFMPointer long result);
    }

    private UnsignedIntTest() {}

    static void main() {
        System.out.printf("uint32_t arguments via FFM: %s %s, Java %s%n",
            System.getProperty("os.name"), System.getProperty("os.arch"), System.getProperty("java.version"));
        System.out.println("Argument locations refer to PPC64LE ELFv2: arg 1 = r3, arg 9 = stack.");

        var failures = 0;
        var controlFailures = 0;
        try (
            var library = Library.loadNative(UnsignedIntTest.class, "org.lwjgl", Library.JNI_LIBRARY_NAME, true);
            var stack = stackPush()
        ) {
            var directFunction  = apiGetFunctionAddress(library, "org_lwjgl_system_uint32_args");
            var controlFunction = apiGetFunctionAddress(library, "org_lwjgl_system_uint32_args_control");

            var direct  = stack.mallocLong(2);
            var control = stack.mallocLong(2);

            System.out.println("Input       Argument      Expected            Direct FFM          C control           Result");
            for (var value : new int[] { 0, 1, 0x7FFF_FFFF, 0x8000_0000, 0xDEAD_BEEF, 0xFFFF_FFFF }) {
                var expected = Integer.toUnsignedLong(value);
                // Sentinels also detect a probe that failed to write its output.
                direct.put(0, Long.MIN_VALUE).put(1, Long.MIN_VALUE);
                control.put(0, Long.MIN_VALUE).put(1, Long.MIN_VALUE);

                BINDING.unsignedArguments(directFunction, value, 1, 2, 3, 4, 5, 6, 7, value, memAddress(direct));
                BINDING.control(controlFunction, value, 1, 2, 3, 4, 5, 6, 7, value, memAddress(control));

                for (var i = 0; i < 2; i++) {
                    var passed = direct.get(i) == expected;
                    var controlPassed = control.get(i) == expected;
                    System.out.printf("0x%08X  %-12s  %016X    %016X    %016X    %s%n",
                        value, i == 0 ? "1 (register)" : "9 (stack)", expected, direct.get(i), control.get(i),
                        !controlPassed ? "CONTROL FAILED" : passed ? "PASS" : "FAIL");
                    if (!passed) {
                        failures++;
                    }
                    if (!controlPassed) {
                        controlFailures++;
                    }
                }
            }
        }

        if (controlFailures != 0) {
            throw new AssertionError("C control failed " + controlFailures + " cases; check the test setup.");
        }
        if (failures != 0) {
            throw new AssertionError("Incorrect uint32_t argument extension in " + failures + " direct FFM cases; C controls passed.");
        }
        System.out.println("All cases passed: no incorrect uint32_t widening observed on this platform/build.");
    }

}
