/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.nanovg;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class NanoSVG {

    public static final Binding $ = ffmGenerate(Binding.class, NanoVG.LIBRARY_CONFIG);

    @FFMPrefix("nsvg")
    public interface Binding {
        @FFMPointer long ParseFromFile(@FFMPointer long filename, @FFMPointer long units, float dpi);
        @FFMPointer long Parse(@FFMPointer long input, @FFMPointer long units, float dpi);
        @FFMPointer long DuplicatePath(@FFMPointer long p);
        void Delete(@FFMPointer long image);
        @FFMPointer long CreateRasterizer();
        void Rasterize(@FFMPointer long r, @FFMPointer long image, float tx, float ty, float scale, @FFMPointer long dst, int w, int h, int stride);
        void DeleteRasterizer(@FFMPointer long rasterizer);
    }

    public static final int
        NSVG_PAINT_UNDEF           = -1,
        NSVG_PAINT_NONE            = 0,
        NSVG_PAINT_COLOR           = 1,
        NSVG_PAINT_LINEAR_GRADIENT = 2,
        NSVG_PAINT_RADIAL_GRADIENT = 3;

    public static final int
        NSVG_SPREAD_PAD     = 0,
        NSVG_SPREAD_REFLECT = 1,
        NSVG_SPREAD_REPEAT  = 2;

    public static final int
        NSVG_JOIN_MITER = 0,
        NSVG_JOIN_ROUND = 1,
        NSVG_JOIN_BEVEL = 2;

    public static final int
        NSVG_CAP_BUTT   = 0,
        NSVG_CAP_ROUND  = 1,
        NSVG_CAP_SQUARE = 2;

    public static final int
        NSVG_FILLRULE_NONZERO = 0,
        NSVG_FILLRULE_EVENODD = 1;

    public static final int NSVG_FLAGS_VISIBLE = 0x01;

    public static final int
        NSVG_PAINT_FILL    = 0x00,
        NSVG_PAINT_MARKERS = 0x01,
        NSVG_PAINT_STROKE  = 0x02;

    protected NanoSVG() {
        throw new UnsupportedOperationException();
    }

    // --- [ nsvgParseFromFile ] ---

    /** {@code NSVGimage * nsvgParseFromFile(char const * filename, char const * units, float dpi)} */
    public static @Nullable @NativeType("NSVGimage *") NSVGImage nsvgParseFromFile(@NativeType("char const *") ByteBuffer filename, @NativeType("char const *") ByteBuffer units, float dpi) {
        if (CHECKS) {
            checkNT1(filename);
            checkNT1(units);
        }
        var __result = $.ParseFromFile(memAddress(filename), memAddress(units), dpi);
        return NSVGImage.createSafe(__result);
    }

    /** {@code NSVGimage * nsvgParseFromFile(char const * filename, char const * units, float dpi)} */
    public static @Nullable @NativeType("NSVGimage *") NSVGImage nsvgParseFromFile(@NativeType("char const *") CharSequence filename, @NativeType("char const *") CharSequence units, float dpi) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            stack.nASCII(units, true);
            var unitsEncoded = stack.getPointerAddress();
            var __result = $.ParseFromFile(filenameEncoded, unitsEncoded, dpi);
            return NSVGImage.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nsvgParse ] ---

    /** {@code NSVGimage * nsvgParse(char * input, char const * units, float dpi)} */
    public static @Nullable @NativeType("NSVGimage *") NSVGImage nsvgParse(@NativeType("char *") ByteBuffer input, @NativeType("char const *") ByteBuffer units, float dpi) {
        if (CHECKS) {
            checkNT1(input);
            checkNT1(units);
        }
        var __result = $.Parse(memAddress(input), memAddress(units), dpi);
        return NSVGImage.createSafe(__result);
    }

    /** {@code NSVGimage * nsvgParse(char * input, char const * units, float dpi)} */
    public static @Nullable @NativeType("NSVGimage *") NSVGImage nsvgParse(@NativeType("char *") CharSequence input, @NativeType("char const *") CharSequence units, float dpi) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(input, true);
            var inputEncoded = stack.getPointerAddress();
            stack.nASCII(units, true);
            var unitsEncoded = stack.getPointerAddress();
            var __result = $.Parse(inputEncoded, unitsEncoded, dpi);
            return NSVGImage.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ nsvgDuplicatePath ] ---

    /** {@code NSVGpath * nsvgDuplicatePath(NSVGpath * p)} */
    public static @Nullable @NativeType("NSVGpath *") NSVGPath nsvgDuplicatePath(@NativeType("NSVGpath *") NSVGPath p) {
        var __result = $.DuplicatePath(p.address());
        return NSVGPath.createSafe(__result);
    }

    // --- [ nsvgDelete ] ---

    /** {@code void nsvgDelete(NSVGimage * image)} */
    public static void nsvgDelete(@NativeType("NSVGimage *") NSVGImage image) {
        $.Delete(image.address());
    }

    // --- [ nsvgCreateRasterizer ] ---

    /** {@code NSVGrasterizer * nsvgCreateRasterizer(void)} */
    public static @NativeType("NSVGrasterizer *") long nsvgCreateRasterizer() {
        return $.CreateRasterizer();
    }

    // --- [ nsvgRasterize ] ---

    /** {@code void nsvgRasterize(NSVGrasterizer * r, NSVGimage * image, float tx, float ty, float scale, unsigned char * dst, int w, int h, int stride)} */
    public static void nsvgRasterize(@NativeType("NSVGrasterizer *") long r, @NativeType("NSVGimage *") NSVGImage image, float tx, float ty, float scale, @NativeType("unsigned char *") ByteBuffer dst, int w, int h, int stride) {
        if (CHECKS) {
            check(dst, h * stride);
        }
        $.Rasterize(r, image.address(), tx, ty, scale, memAddress(dst), w, h, stride);
    }

    // --- [ nsvgDeleteRasterizer ] ---

    /** {@code void nsvgDeleteRasterizer(NSVGrasterizer * rasterizer)} */
    public static void nsvgDeleteRasterizer(@NativeType("NSVGrasterizer *") long rasterizer) {
        $.DeleteRasterizer(rasterizer);
    }

}