/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class STBPerlin {

    public static final Binding $ = ffmGenerate(Binding.class, STB.LIBRARY_CONFIG);

    @FFMPrefix("stb_")
    public interface Binding {
        float perlin_noise3(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap);
        float perlin_noise3_seed(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, int seed);
        float perlin_noise3_derivatives(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, int seed, @FFMNullable @FFMPointer long dx, @FFMNullable @FFMPointer long dy, @FFMNullable @FFMPointer long dz);
        float perlin_ridge_noise3(float x, float y, float z, float lacunarity, float gain, float offset, int octaves);
        float perlin_fbm_noise3(float x, float y, float z, float lacunarity, float gain, int octaves);
        float perlin_turbulence_noise3(float x, float y, float z, float lacunarity, float gain, int octaves);
        float perlin_noise3_wrap_nonpow2(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, @FFMUnsigned byte seed);
    }

    protected STBPerlin() {
        throw new UnsupportedOperationException();
    }

    // --- [ stb_perlin_noise3 ] ---

    /** {@code float stb_perlin_noise3(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap)} */
    public static float stb_perlin_noise3(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap) {
        return $.perlin_noise3(x, y, z, x_wrap, y_wrap, z_wrap);
    }

    // --- [ stb_perlin_noise3_seed ] ---

    /** {@code float stb_perlin_noise3_seed(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, int seed)} */
    public static float stb_perlin_noise3_seed(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, int seed) {
        return $.perlin_noise3_seed(x, y, z, x_wrap, y_wrap, z_wrap, seed);
    }

    // --- [ stb_perlin_noise3_derivatives ] ---

    /** {@code float stb_perlin_noise3_derivatives(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, int seed, float * dx, float * dy, float * dz)} */
    public static float stb_perlin_noise3_derivatives(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, int seed, @Nullable @NativeType("float *") FloatBuffer dx, @Nullable @NativeType("float *") FloatBuffer dy, @Nullable @NativeType("float *") FloatBuffer dz) {
        if (CHECKS) {
            checkSafe(dx, 1);
            checkSafe(dy, 1);
            checkSafe(dz, 1);
        }
        return $.perlin_noise3_derivatives(x, y, z, x_wrap, y_wrap, z_wrap, seed, memAddressSafe(dx), memAddressSafe(dy), memAddressSafe(dz));
    }

    // --- [ stb_perlin_ridge_noise3 ] ---

    /** {@code float stb_perlin_ridge_noise3(float x, float y, float z, float lacunarity, float gain, float offset, int octaves)} */
    public static float stb_perlin_ridge_noise3(float x, float y, float z, float lacunarity, float gain, float offset, int octaves) {
        return $.perlin_ridge_noise3(x, y, z, lacunarity, gain, offset, octaves);
    }

    // --- [ stb_perlin_fbm_noise3 ] ---

    /** {@code float stb_perlin_fbm_noise3(float x, float y, float z, float lacunarity, float gain, int octaves)} */
    public static float stb_perlin_fbm_noise3(float x, float y, float z, float lacunarity, float gain, int octaves) {
        return $.perlin_fbm_noise3(x, y, z, lacunarity, gain, octaves);
    }

    // --- [ stb_perlin_turbulence_noise3 ] ---

    /** {@code float stb_perlin_turbulence_noise3(float x, float y, float z, float lacunarity, float gain, int octaves)} */
    public static float stb_perlin_turbulence_noise3(float x, float y, float z, float lacunarity, float gain, int octaves) {
        return $.perlin_turbulence_noise3(x, y, z, lacunarity, gain, octaves);
    }

    // --- [ stb_perlin_noise3_wrap_nonpow2 ] ---

    /** {@code float stb_perlin_noise3_wrap_nonpow2(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, unsigned char seed)} */
    public static float stb_perlin_noise3_wrap_nonpow2(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, @NativeType("unsigned char") byte seed) {
        return $.perlin_noise3_wrap_nonpow2(x, y, z, x_wrap, y_wrap, z_wrap, seed);
    }

}