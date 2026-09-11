/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SOFTSourceStartDelay {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        void SourcePlayAtTimeSOFT(MemorySegment __functionAddress, @FFMUnsigned int source, long start_time);
        void SourcePlayAtTimeDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, long start_time);
        void SourcePlayAtTimevSOFT(MemorySegment __functionAddress, int n, @FFMPointer long sources, long start_time);
        void SourcePlayAtTimevDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, int n, @FFMPointer long sources, long start_time);
    }

    protected SOFTSourceStartDelay() {
        throw new UnsupportedOperationException();
    }

    // --- [ alSourcePlayAtTimeSOFT ] ---

    /** {@code ALvoid alSourcePlayAtTimeSOFT(ALuint source, ALint64SOFT start_time)} */
    public static @NativeType("ALvoid") void alSourcePlayAtTimeSOFT(@NativeType("ALuint") int source, @NativeType("ALint64SOFT") long start_time) {
        var __functionAddress = AL.getICD().alSourcePlayAtTimeSOFT;
        $.SourcePlayAtTimeSOFT(__functionAddress, source, start_time);
    }

    // --- [ alSourcePlayAtTimeDirectSOFT ] ---

    /** {@code ALvoid alSourcePlayAtTimeDirectSOFT(ALCcontext * context, ALuint source, ALint64SOFT start_time)} */
    public static @NativeType("ALvoid") void alSourcePlayAtTimeDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALint64SOFT") long start_time) {
        var __functionAddress = AL.getICD().alSourcePlayAtTimeDirectSOFT;
        $.SourcePlayAtTimeDirectSOFT(__functionAddress, context, source, start_time);
    }

    // --- [ alSourcePlayAtTimevSOFT ] ---

    /** {@code ALvoid alSourcePlayAtTimevSOFT(ALsizei n, ALuint const * sources, ALint64SOFT start_time)} */
    public static void nalSourcePlayAtTimevSOFT(int n, long sources, long start_time) {
        var __functionAddress = AL.getICD().alSourcePlayAtTimevSOFT;
        $.SourcePlayAtTimevSOFT(__functionAddress, n, sources, start_time);
    }

    /** {@code ALvoid alSourcePlayAtTimevSOFT(ALsizei n, ALuint const * sources, ALint64SOFT start_time)} */
    public static @NativeType("ALvoid") void alSourcePlayAtTimevSOFT(@NativeType("ALuint const *") IntBuffer sources, @NativeType("ALint64SOFT") long start_time) {
        nalSourcePlayAtTimevSOFT(sources.remaining(), memAddress(sources), start_time);
    }

    // --- [ alSourcePlayAtTimevDirectSOFT ] ---

    /** {@code ALvoid alSourcePlayAtTimevDirectSOFT(ALCcontext * context, ALsizei n, ALuint const * sources, ALint64SOFT start_time)} */
    public static void nalSourcePlayAtTimevDirectSOFT(long context, int n, long sources, long start_time) {
        var __functionAddress = AL.getICD().alSourcePlayAtTimevDirectSOFT;
        $.SourcePlayAtTimevDirectSOFT(__functionAddress, context, n, sources, start_time);
    }

    /** {@code ALvoid alSourcePlayAtTimevDirectSOFT(ALCcontext * context, ALsizei n, ALuint const * sources, ALint64SOFT start_time)} */
    public static @NativeType("ALvoid") void alSourcePlayAtTimevDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint const *") IntBuffer sources, @NativeType("ALint64SOFT") long start_time) {
        nalSourcePlayAtTimevDirectSOFT(context, sources.remaining(), memAddress(sources), start_time);
    }

}