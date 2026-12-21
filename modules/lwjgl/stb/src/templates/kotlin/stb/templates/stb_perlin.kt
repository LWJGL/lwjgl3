/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package stb.templates

import org.lwjgl.generator.*
import stb.*

val stb_perlin = "STBPerlin".nativeClass(Module.STB, prefix = "STB", prefixMethod = "stb_", binding = STB_BINDING_DELEGATE) {
    float(
        "perlin_noise3",

        float("x"),
        float("y"),
        float("z"),
        int("x_wrap"),
        int("y_wrap"),
        int("z_wrap")
    )

    float(
        "perlin_noise3_seed",

        float("x"),
        float("y"),
        float("z"),
        int("x_wrap"),
        int("y_wrap"),
        int("z_wrap"),
        int("seed")
    )

    float(
        "perlin_noise3_derivatives",

        float("x"),
        float("y"),
        float("z"),
        int("x_wrap"),
        int("y_wrap"),
        int("z_wrap"),
        int("seed"),
        nullable..Check(1)..float.p("dx"),
        nullable..Check(1)..float.p("dy"),
        nullable..Check(1)..float.p("dz")
    )

    float(
        "perlin_ridge_noise3",

        float("x"),
        float("y"),
        float("z"),
        float("lacunarity"),
        float("gain"),
        float("offset"),
        int("octaves")
    )

    float(
        "perlin_fbm_noise3",

        float("x"),
        float("y"),
        float("z"),
        float("lacunarity"),
        float("gain"),
        int("octaves")
    )

    float(
        "perlin_turbulence_noise3",

        float("x"),
        float("y"),
        float("z"),
        float("lacunarity"),
        float("gain"),
        int("octaves")
    )

    float(
        "perlin_noise3_wrap_nonpow2",

        float("x"),
        float("y"),
        float("z"),
        int("x_wrap"),
        int("y_wrap"),
        int("z_wrap"),
        unsigned_char("seed")
    )
}