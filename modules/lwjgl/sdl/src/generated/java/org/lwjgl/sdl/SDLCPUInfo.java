/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class SDLCPUInfo {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int GetNumLogicalCPUCores();
        int GetCPUCacheLineSize();
        boolean HasAltiVec();
        boolean HasMMX();
        boolean HasSSE();
        boolean HasSSE2();
        boolean HasSSE3();
        boolean HasSSE41();
        boolean HasSSE42();
        boolean HasAVX();
        boolean HasAVX2();
        boolean HasAVX512F();
        boolean HasARMSIMD();
        boolean HasNEON();
        boolean HasLSX();
        boolean HasLASX();
        int GetSystemRAM();
        long GetSIMDAlignment();
        int GetSystemPageSize();
    }

    public static final int SDL_CACHELINE_SIZE = 128;

    protected SDLCPUInfo() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetNumLogicalCPUCores ] ---

    /** {@code int SDL_GetNumLogicalCPUCores(void)} */
    public static int SDL_GetNumLogicalCPUCores() {
        return $.GetNumLogicalCPUCores();
    }

    // --- [ SDL_GetCPUCacheLineSize ] ---

    /** {@code int SDL_GetCPUCacheLineSize(void)} */
    public static int SDL_GetCPUCacheLineSize() {
        return $.GetCPUCacheLineSize();
    }

    // --- [ SDL_HasAltiVec ] ---

    /** {@code bool SDL_HasAltiVec(void)} */
    public static @NativeType("bool") boolean SDL_HasAltiVec() {
        return $.HasAltiVec();
    }

    // --- [ SDL_HasMMX ] ---

    /** {@code bool SDL_HasMMX(void)} */
    public static @NativeType("bool") boolean SDL_HasMMX() {
        return $.HasMMX();
    }

    // --- [ SDL_HasSSE ] ---

    /** {@code bool SDL_HasSSE(void)} */
    public static @NativeType("bool") boolean SDL_HasSSE() {
        return $.HasSSE();
    }

    // --- [ SDL_HasSSE2 ] ---

    /** {@code bool SDL_HasSSE2(void)} */
    public static @NativeType("bool") boolean SDL_HasSSE2() {
        return $.HasSSE2();
    }

    // --- [ SDL_HasSSE3 ] ---

    /** {@code bool SDL_HasSSE3(void)} */
    public static @NativeType("bool") boolean SDL_HasSSE3() {
        return $.HasSSE3();
    }

    // --- [ SDL_HasSSE41 ] ---

    /** {@code bool SDL_HasSSE41(void)} */
    public static @NativeType("bool") boolean SDL_HasSSE41() {
        return $.HasSSE41();
    }

    // --- [ SDL_HasSSE42 ] ---

    /** {@code bool SDL_HasSSE42(void)} */
    public static @NativeType("bool") boolean SDL_HasSSE42() {
        return $.HasSSE42();
    }

    // --- [ SDL_HasAVX ] ---

    /** {@code bool SDL_HasAVX(void)} */
    public static @NativeType("bool") boolean SDL_HasAVX() {
        return $.HasAVX();
    }

    // --- [ SDL_HasAVX2 ] ---

    /** {@code bool SDL_HasAVX2(void)} */
    public static @NativeType("bool") boolean SDL_HasAVX2() {
        return $.HasAVX2();
    }

    // --- [ SDL_HasAVX512F ] ---

    /** {@code bool SDL_HasAVX512F(void)} */
    public static @NativeType("bool") boolean SDL_HasAVX512F() {
        return $.HasAVX512F();
    }

    // --- [ SDL_HasARMSIMD ] ---

    /** {@code bool SDL_HasARMSIMD(void)} */
    public static @NativeType("bool") boolean SDL_HasARMSIMD() {
        return $.HasARMSIMD();
    }

    // --- [ SDL_HasNEON ] ---

    /** {@code bool SDL_HasNEON(void)} */
    public static @NativeType("bool") boolean SDL_HasNEON() {
        return $.HasNEON();
    }

    // --- [ SDL_HasLSX ] ---

    /** {@code bool SDL_HasLSX(void)} */
    public static @NativeType("bool") boolean SDL_HasLSX() {
        return $.HasLSX();
    }

    // --- [ SDL_HasLASX ] ---

    /** {@code bool SDL_HasLASX(void)} */
    public static @NativeType("bool") boolean SDL_HasLASX() {
        return $.HasLASX();
    }

    // --- [ SDL_GetSystemRAM ] ---

    /** {@code int SDL_GetSystemRAM(void)} */
    public static int SDL_GetSystemRAM() {
        return $.GetSystemRAM();
    }

    // --- [ SDL_GetSIMDAlignment ] ---

    /** {@code size_t SDL_GetSIMDAlignment(void)} */
    public static @NativeType("size_t") long SDL_GetSIMDAlignment() {
        return $.GetSIMDAlignment();
    }

    // --- [ SDL_GetSystemPageSize ] ---

    /** {@code int SDL_GetSystemPageSize(void)} */
    public static int SDL_GetSystemPageSize() {
        return $.GetSystemPageSize();
    }

}