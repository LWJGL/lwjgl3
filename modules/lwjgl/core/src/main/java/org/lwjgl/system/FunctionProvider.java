/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import java.lang.foreign.*;
import java.nio.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

/** A provider of native function addresses. */
@FunctionalInterface
public interface FunctionProvider {

    /** Like {@link #getFunctionAddress(CharSequence)}, but returns a {@code MemorySegment} instead of a raw address. */
    default MemorySegment getFunctionSegment(CharSequence functionName) {
        try (var stack = stackPush()) {
            var address = getFunctionAddress(stack.ASCII(functionName));
            return address == NULL ? MemorySegment.NULL : MemorySegment.ofAddress(address);
        }
    }

    /** Like {@link #getFunctionAddress(ByteBuffer)}, but returns a {@code MemorySegment} instead of a raw address. */
    default MemorySegment getFunctionSegment(ByteBuffer functionName) {
        var address = getFunctionAddress(functionName);
        return address == NULL ? MemorySegment.NULL : MemorySegment.ofAddress(address);
    }

    /** {@link CharSequence} version of {@link #getFunctionAddress(ByteBuffer)}. */
    default long getFunctionAddress(CharSequence functionName) {
        try (var stack = stackPush()) {
            return getFunctionAddress(stack.ASCII(functionName));
        }
    }

    /**
     * Returns the function address of the specified function. If the function is not supported, returns 0L.
     *
     * @param functionName the encoded name of the function to query
     *
     * @return the function address or 0L if the function is not supported
     */
    long getFunctionAddress(ByteBuffer functionName);

}