/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.remotery;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class RemoteryMetal {

    public static final Binding $ = ffmGenerate(Binding.class, Remotery.LIBRARY_CONFIG);

    @FFMPrefix("rmt_")
    public interface Binding {
        @FFMName("_rmt_BindMetal")
        void BindMetal(@FFMPointer long command_buffer);
        @FFMName("_rmt_UnbindMetal")
        void UnbindMetal();
        @FFMName("_rmt_BeginMetalSample")
        int BeginMetalSample(@FFMPointer long name, @FFMNullable @FFMPointer long hash_cache);
        @FFMName("_rmt_EndMetalSample")
        void EndMetalSample();
    }

    protected RemoteryMetal() {
        throw new UnsupportedOperationException();
    }

    // --- [ rmt_BindMetal ] ---

    /** {@code void rmt_BindMetal(id command_buffer)} */
    public static void rmt_BindMetal(@NativeType("id") long command_buffer) {
        $.BindMetal(command_buffer);
    }

    // --- [ rmt_UnbindMetal ] ---

    /** {@code void rmt_UnbindMetal(void)} */
    public static void rmt_UnbindMetal() {
        $.UnbindMetal();
    }

    // --- [ rmt_BeginMetalSample ] ---

    /** {@code rmtError rmt_BeginMetalSample(rmtPStr name, rmtU32 * hash_cache)} */
    public static @NativeType("rmtError") int rmt_BeginMetalSample(@NativeType("rmtPStr") ByteBuffer name, @Nullable @NativeType("rmtU32 *") IntBuffer hash_cache) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(hash_cache, 1);
        }
        return $.BeginMetalSample(memAddress(name), memAddressSafe(hash_cache));
    }

    /** {@code rmtError rmt_BeginMetalSample(rmtPStr name, rmtU32 * hash_cache)} */
    public static @NativeType("rmtError") int rmt_BeginMetalSample(@NativeType("rmtPStr") CharSequence name, @Nullable @NativeType("rmtU32 *") IntBuffer hash_cache) {
        if (CHECKS) {
            checkSafe(hash_cache, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.BeginMetalSample(nameEncoded, memAddressSafe(hash_cache));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ rmt_EndMetalSample ] ---

    /** {@code void rmt_EndMetalSample(void)} */
    public static void rmt_EndMetalSample() {
        $.EndMetalSample();
    }

}