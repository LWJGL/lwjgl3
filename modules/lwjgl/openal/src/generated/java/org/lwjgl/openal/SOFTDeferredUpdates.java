/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class SOFTDeferredUpdates {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        void DeferUpdatesSOFT(MemorySegment __functionAddress);
        void DeferUpdatesDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context);
        void ProcessUpdatesSOFT(MemorySegment __functionAddress);
        void ProcessUpdatesDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context);
    }

    public static final int AL_DEFERRED_UPDATES_SOFT = 0xC002;

    protected SOFTDeferredUpdates() {
        throw new UnsupportedOperationException();
    }

    // --- [ alDeferUpdatesSOFT ] ---

    /** {@code ALvoid alDeferUpdatesSOFT(void)} */
    public static @NativeType("ALvoid") void alDeferUpdatesSOFT() {
        var __functionAddress = AL.getICD().alDeferUpdatesSOFT;
        $.DeferUpdatesSOFT(__functionAddress);
    }

    // --- [ alDeferUpdatesDirectSOFT ] ---

    /** {@code ALvoid alDeferUpdatesDirectSOFT(ALCcontext * context)} */
    public static @NativeType("ALvoid") void alDeferUpdatesDirectSOFT(@NativeType("ALCcontext *") long context) {
        var __functionAddress = AL.getICD().alDeferUpdatesDirectSOFT;
        $.DeferUpdatesDirectSOFT(__functionAddress, context);
    }

    // --- [ alProcessUpdatesSOFT ] ---

    /** {@code ALvoid alProcessUpdatesSOFT(void)} */
    public static @NativeType("ALvoid") void alProcessUpdatesSOFT() {
        var __functionAddress = AL.getICD().alProcessUpdatesSOFT;
        $.ProcessUpdatesSOFT(__functionAddress);
    }

    // --- [ alProcessUpdatesDirectSOFT ] ---

    /** {@code ALvoid alProcessUpdatesDirectSOFT(ALCcontext * context)} */
    public static @NativeType("ALvoid") void alProcessUpdatesDirectSOFT(@NativeType("ALCcontext *") long context) {
        var __functionAddress = AL.getICD().alProcessUpdatesDirectSOFT;
        $.ProcessUpdatesDirectSOFT(__functionAddress, context);
    }

}