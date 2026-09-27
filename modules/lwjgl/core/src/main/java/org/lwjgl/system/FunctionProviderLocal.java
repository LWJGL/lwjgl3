/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import java.lang.foreign.*;
import java.nio.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

/** A platform/device/context specific provider of native function addresses. */
public interface FunctionProviderLocal extends FunctionProvider {

    /** Like {@link #getFunctionAddress(long, CharSequence)}, but returns a {@code MemorySegment} instead of a raw address. */
    default MemorySegment getFunctionSegment(long handle, CharSequence functionName) {
        try (var stack = stackPush()) {
            var address = getFunctionAddress(handle, stack.ASCII(functionName));
            return address == NULL ? MemorySegment.NULL : MemorySegment.ofAddress(address);
        }
    }

    /** Like {@link #getFunctionAddress(long, ByteBuffer)}, but returns a {@code MemorySegment} instead of a raw address. */
    default MemorySegment getFunctionSegment(long handle, ByteBuffer functionName) {
        var address = getFunctionAddress(handle, functionName);
        return address == NULL ? MemorySegment.NULL : MemorySegment.ofAddress(address);
    }

    /** {@link CharSequence} version of {@link #getFunctionAddress(long, ByteBuffer)}. */
    default long getFunctionAddress(long handle, CharSequence functionName) {
        try (var stack = stackPush()) {
            return getFunctionAddress(handle, stack.ASCII(functionName));
        }
    }

    /**
     * Returns the function address of the specified function for the specified {@code handle}. If the function is not supported, returns 0L.
     *
     * @param handle       the handle to a platform/device/context
     * @param functionName the encoded name of the function to query
     *
     * @return the function address or 0L if the function is not supported
     */
    long getFunctionAddress(long handle, ByteBuffer functionName);

}