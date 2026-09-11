/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SOFTSourceResampler {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        @FFMPointer long GetStringiSOFT(MemorySegment __functionAddress, int pname, int index);
        @FFMPointer long GetStringiDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, int pname, int index);
    }

    public static final int
        AL_NUM_RESAMPLERS_SOFT    = 0x1210,
        AL_DEFAULT_RESAMPLER_SOFT = 0x1211;

    public static final int AL_SOURCE_RESAMPLER_SOFT = 0x1212;

    public static final int AL_RESAMPLER_NAME_SOFT = 0x1213;

    protected SOFTSourceResampler() {
        throw new UnsupportedOperationException();
    }

    // --- [ alGetStringiSOFT ] ---

    /** {@code ALchar const * alGetStringiSOFT(ALenum pname, ALsizei index)} */
    public static long nalGetStringiSOFT(int pname, int index) {
        var __functionAddress = AL.getICD().alGetStringiSOFT;
        return $.GetStringiSOFT(__functionAddress, pname, index);
    }

    /** {@code ALchar const * alGetStringiSOFT(ALenum pname, ALsizei index)} */
    public static @Nullable @NativeType("ALchar const *") String alGetStringiSOFT(@NativeType("ALenum") int pname, @NativeType("ALsizei") int index) {
        var __result = nalGetStringiSOFT(pname, index);
        return memUTF8Safe(__result);
    }

    // --- [ alGetStringiDirectSOFT ] ---

    /** {@code ALchar const * alGetStringiDirectSOFT(ALCcontext * context, ALenum pname, ALsizei index)} */
    public static long nalGetStringiDirectSOFT(long context, int pname, int index) {
        var __functionAddress = AL.getICD().alGetStringiDirectSOFT;
        return $.GetStringiDirectSOFT(__functionAddress, context, pname, index);
    }

    /** {@code ALchar const * alGetStringiDirectSOFT(ALCcontext * context, ALenum pname, ALsizei index)} */
    public static @Nullable @NativeType("ALchar const *") String alGetStringiDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int pname, @NativeType("ALsizei") int index) {
        var __result = nalGetStringiDirectSOFT(context, pname, index);
        return memUTF8Safe(__result);
    }

}