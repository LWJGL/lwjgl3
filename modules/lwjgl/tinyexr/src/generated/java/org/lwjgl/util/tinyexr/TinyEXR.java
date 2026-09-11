/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.tinyexr;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class TinyEXR {

    private static final SharedLibrary TINYEXR = Library.loadNative(TinyEXR.class, "org.lwjgl.tinyexr", Configuration.TINYEXR_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_tinyexr")), true);

    static { apiSetupAllocator(TINYEXR); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(TINYEXR, MethodHandles.lookup());

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    public interface Binding {
        int LoadEXRWithLayer(@FFMPointer long out_rgba, @FFMPointer long width, @FFMPointer long height, @FFMPointer long filename, @FFMPointer long layer_name, @FFMPointer long err);
        int EXRLayers(@FFMPointer long filename, @FFMPointer long layer_names, @FFMPointer long num_layers, @FFMPointer long err);
        int IsEXRFromMemory(@FFMPointer long memory, long size);
        int EXRNumLevels(@FFMPointer long exr_image);
        void InitEXRHeader(@FFMPointer long exr_header);
        void EXRSetNameAttr(@FFMPointer long exr_header, @FFMPointer long name);
        void InitEXRImage(@FFMPointer long exr_image);
        int FreeEXRHeader(@FFMPointer long exr_header);
        int FreeEXRImage(@FFMPointer long exr_image);
        void FreeEXRErrorMessage(@FFMPointer long msg);
        int ParseEXRVersionFromFile(@FFMPointer long version, @FFMPointer long filename);
        int ParseEXRVersionFromMemory(@FFMPointer long version, @FFMPointer long memory, long size);
        int ParseEXRHeaderFromFile(@FFMPointer long header, @FFMPointer long version, @FFMPointer long filename, @FFMPointer long err);
        int ParseEXRHeaderFromMemory(@FFMPointer long header, @FFMPointer long version, @FFMPointer long memory, long size, @FFMPointer long err);
        int ParseEXRMultipartHeaderFromFile(@FFMPointer long headers, @FFMPointer long num_headers, @FFMPointer long version, @FFMPointer long filename, @FFMPointer long err);
        int ParseEXRMultipartHeaderFromMemory(@FFMPointer long headers, @FFMPointer long num_headers, @FFMPointer long version, @FFMPointer long memory, long size, @FFMPointer long err);
        int LoadEXRImageFromFile(@FFMPointer long image, @FFMPointer long header, @FFMPointer long filename, @FFMPointer long err);
        int LoadEXRImageFromMemory(@FFMPointer long image, @FFMPointer long header, @FFMPointer long memory, long size, @FFMPointer long err);
        int LoadEXRMultipartImageFromFile(@FFMPointer long images, @FFMPointer long headers, @FFMUnsigned int num_parts, @FFMPointer long filename, @FFMPointer long err);
        int LoadEXRMultipartImageFromMemory(@FFMPointer long images, @FFMPointer long headers, @FFMUnsigned int num_parts, @FFMPointer long memory, long size, @FFMPointer long err);
        int SaveEXRImageToFile(@FFMPointer long image, @FFMPointer long exr_header, @FFMPointer long filename, @FFMPointer long err);
        long SaveEXRImageToMemory(@FFMPointer long image, @FFMPointer long exr_header, @FFMPointer long memory, @FFMPointer long err);
        int SaveEXRMultipartImageToFile(@FFMPointer long images, @FFMPointer long exr_headers, @FFMUnsigned int num_parts, @FFMPointer long filename, @FFMPointer long err);
        long SaveEXRMultipartImageToMemory(@FFMPointer long images, @FFMPointer long exr_headers, @FFMUnsigned int num_parts, @FFMPointer long memory, @FFMPointer long err);
        int LoadDeepEXR(@FFMPointer long out_image, @FFMPointer long filename, @FFMPointer long err);
        int IsSpectralEXR(@FFMPointer long filename);
        int IsSpectralEXRFromMemory(@FFMPointer long memory, long size);
        int EXRGetSpectrumType(@FFMPointer long exr_header);
        void EXRFormatWavelength(@FFMPointer long buffer, long buffer_size, float wavelength_nm);
        void EXRSpectralChannelName(@FFMPointer long buffer, long buffer_size, float wavelength_nm, int stokes_component);
        void EXRReflectiveChannelName(@FFMPointer long buffer, long buffer_size, float wavelength_nm);
        float EXRParseSpectralChannelWavelength(@FFMPointer long channel_name);
        int EXRGetStokesComponent(@FFMPointer long channel_name);
        int EXRIsSpectralChannel(@FFMPointer long channel_name);
        int EXRGetWavelengths(@FFMPointer long exr_header, @FFMPointer long wavelengths, int max_wavelengths);
        int EXRSetSpectralAttributes(@FFMPointer long exr_header, int spectrum_type, @FFMPointer long units);
        @FFMPointer long EXRGetSpectralUnits(@FFMPointer long exr_header);
    }

    /** Returns the tinyexr {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return TINYEXR;
    }

    public static final int
        TINYEXR_SUCCESS                    = 0,
        TINYEXR_ERROR_INVALID_MAGIC_NUMBER = -1,
        TINYEXR_ERROR_INVALID_EXR_VERSION  = -2,
        TINYEXR_ERROR_INVALID_ARGUMENT     = -3,
        TINYEXR_ERROR_INVALID_DATA         = -4,
        TINYEXR_ERROR_INVALID_FILE         = -5,
        TINYEXR_ERROR_INVALID_PARAMETER    = -6,
        TINYEXR_ERROR_CANT_OPEN_FILE       = -7,
        TINYEXR_ERROR_UNSUPPORTED_FORMAT   = -8,
        TINYEXR_ERROR_INVALID_HEADER       = -9,
        TINYEXR_ERROR_UNSUPPORTED_FEATURE  = -10,
        TINYEXR_ERROR_CANT_WRITE_FILE      = -11,
        TINYEXR_ERROR_SERIALIZATION_FAILED = -12,
        TINYEXR_ERROR_LAYER_NOT_FOUND      = -13,
        TINYEXR_ERROR_DATA_TOO_LARGE       = -14;

    public static final int
        TINYEXR_PIXELTYPE_UINT  = 0,
        TINYEXR_PIXELTYPE_HALF  = 1,
        TINYEXR_PIXELTYPE_FLOAT = 2;

    public static final int
        TINYEXR_MAX_HEADER_ATTRIBUTES = 1024,
        TINYEXR_MAX_CUSTOM_ATTRIBUTES = 128;

    public static final int
        TINYEXR_COMPRESSIONTYPE_NONE  = 0,
        TINYEXR_COMPRESSIONTYPE_RLE   = 1,
        TINYEXR_COMPRESSIONTYPE_ZIPS  = 2,
        TINYEXR_COMPRESSIONTYPE_ZIP   = 3,
        TINYEXR_COMPRESSIONTYPE_PIZ   = 4,
        TINYEXR_COMPRESSIONTYPE_PXR24 = 5,
        TINYEXR_COMPRESSIONTYPE_B44   = 6,
        TINYEXR_COMPRESSIONTYPE_B44A  = 7,
        TINYEXR_COMPRESSIONTYPE_DWAA  = 8,
        TINYEXR_COMPRESSIONTYPE_DWAB  = 9,
        TINYEXR_COMPRESSIONTYPE_ZFP   = 128;

    public static final int
        TINYEXR_ZFP_COMPRESSIONTYPE_RATE      = 0,
        TINYEXR_ZFP_COMPRESSIONTYPE_PRECISION = 1,
        TINYEXR_ZFP_COMPRESSIONTYPE_ACCURACY  = 2;

    public static final int
        TINYEXR_TILE_ONE_LEVEL     = 0,
        TINYEXR_TILE_MIPMAP_LEVELS = 1,
        TINYEXR_TILE_RIPMAP_LEVELS = 2;

    public static final int
        TINYEXR_TILE_ROUND_DOWN = 0,
        TINYEXR_TILE_ROUND_UP   = 1;

    public static final int
        TINYEXR_SPECTRUM_REFLECTIVE = 0,
        TINYEXR_SPECTRUM_EMISSIVE   = 1,
        TINYEXR_SPECTRUM_POLARISED  = 2;

    protected TinyEXR() {
        throw new UnsupportedOperationException();
    }

    // --- [ LoadEXRWithLayer ] ---

    /** {@code int LoadEXRWithLayer(float ** out_rgba, int * width, int * height, char const * filename, char const * layer_name, char const ** err)} */
    public static int LoadEXRWithLayer(@NativeType("float **") PointerBuffer out_rgba, @NativeType("int *") IntBuffer width, @NativeType("int *") IntBuffer height, @NativeType("char const *") ByteBuffer filename, @NativeType("char const *") ByteBuffer layer_name, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(out_rgba, 1);
            check(width, 1);
            check(height, 1);
            checkNT1(filename);
            checkNT1(layer_name);
            check(err, 1);
        }
        return $.LoadEXRWithLayer(memAddress(out_rgba), memAddress(width), memAddress(height), memAddress(filename), memAddress(layer_name), memAddress(err));
    }

    /** {@code int LoadEXRWithLayer(float ** out_rgba, int * width, int * height, char const * filename, char const * layer_name, char const ** err)} */
    public static int LoadEXRWithLayer(@NativeType("float **") PointerBuffer out_rgba, @NativeType("int *") IntBuffer width, @NativeType("int *") IntBuffer height, @NativeType("char const *") CharSequence filename, @NativeType("char const *") CharSequence layer_name, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(out_rgba, 1);
            check(width, 1);
            check(height, 1);
            check(err, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            stack.nUTF8(layer_name, true);
            var layer_nameEncoded = stack.getPointerAddress();
            return $.LoadEXRWithLayer(memAddress(out_rgba), memAddress(width), memAddress(height), filenameEncoded, layer_nameEncoded, memAddress(err));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ EXRLayers ] ---

    /** {@code int EXRLayers(char const * filename, char const *** layer_names, int * num_layers, char const ** err)} */
    public static int EXRLayers(@NativeType("char const *") ByteBuffer filename, @NativeType("char const ***") PointerBuffer layer_names, @NativeType("int *") IntBuffer num_layers, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            checkNT1(filename);
            check(layer_names, 1);
            check(num_layers, 1);
            check(err, 1);
        }
        return $.EXRLayers(memAddress(filename), memAddress(layer_names), memAddress(num_layers), memAddress(err));
    }

    /** {@code int EXRLayers(char const * filename, char const *** layer_names, int * num_layers, char const ** err)} */
    public static int EXRLayers(@NativeType("char const *") CharSequence filename, @NativeType("char const ***") PointerBuffer layer_names, @NativeType("int *") IntBuffer num_layers, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(layer_names, 1);
            check(num_layers, 1);
            check(err, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.EXRLayers(filenameEncoded, memAddress(layer_names), memAddress(num_layers), memAddress(err));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ IsEXRFromMemory ] ---

    /** {@code int IsEXRFromMemory(unsigned char const * memory, size_t size)} */
    public static int IsEXRFromMemory(@NativeType("unsigned char const *") ByteBuffer memory) {
        return $.IsEXRFromMemory(memAddress(memory), (long)memory.remaining());
    }

    // --- [ EXRNumLevels ] ---

    /** {@code int EXRNumLevels(EXRImage const * exr_image)} */
    public static int nEXRNumLevels(long exr_image) {
        if (CHECKS) {
            EXRImage.validate(exr_image);
        }
        return $.EXRNumLevels(exr_image);
    }

    /** {@code int EXRNumLevels(EXRImage const * exr_image)} */
    public static int EXRNumLevels(@NativeType("EXRImage const *") EXRImage exr_image) {
        return nEXRNumLevels(exr_image.address());
    }

    // --- [ InitEXRHeader ] ---

    /** {@code void InitEXRHeader(EXRHeader * exr_header)} */
    public static void InitEXRHeader(@NativeType("EXRHeader *") EXRHeader exr_header) {
        $.InitEXRHeader(exr_header.address());
    }

    // --- [ EXRSetNameAttr ] ---

    /** {@code void EXRSetNameAttr(EXRHeader * exr_header, char const * name)} */
    public static void EXRSetNameAttr(@NativeType("EXRHeader *") EXRHeader exr_header, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        $.EXRSetNameAttr(exr_header.address(), memAddress(name));
    }

    /** {@code void EXRSetNameAttr(EXRHeader * exr_header, char const * name)} */
    public static void EXRSetNameAttr(@NativeType("EXRHeader *") EXRHeader exr_header, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.EXRSetNameAttr(exr_header.address(), nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ InitEXRImage ] ---

    /** {@code void InitEXRImage(EXRImage * exr_image)} */
    public static void InitEXRImage(@NativeType("EXRImage *") EXRImage exr_image) {
        $.InitEXRImage(exr_image.address());
    }

    // --- [ FreeEXRHeader ] ---

    /** {@code int FreeEXRHeader(EXRHeader * exr_header)} */
    public static int FreeEXRHeader(@NativeType("EXRHeader *") EXRHeader exr_header) {
        return $.FreeEXRHeader(exr_header.address());
    }

    // --- [ FreeEXRImage ] ---

    /** {@code int FreeEXRImage(EXRImage * exr_image)} */
    public static int FreeEXRImage(@NativeType("EXRImage *") EXRImage exr_image) {
        return $.FreeEXRImage(exr_image.address());
    }

    // --- [ FreeEXRErrorMessage ] ---

    /** {@code void FreeEXRErrorMessage(char const * msg)} */
    public static void FreeEXRErrorMessage(@NativeType("char const *") ByteBuffer msg) {
        $.FreeEXRErrorMessage(memAddress(msg));
    }

    // --- [ ParseEXRVersionFromFile ] ---

    /** {@code int ParseEXRVersionFromFile(EXRVersion * version, char const * filename)} */
    public static int ParseEXRVersionFromFile(@NativeType("EXRVersion *") EXRVersion version, @NativeType("char const *") ByteBuffer filename) {
        if (CHECKS) {
            checkNT1(filename);
        }
        return $.ParseEXRVersionFromFile(version.address(), memAddress(filename));
    }

    /** {@code int ParseEXRVersionFromFile(EXRVersion * version, char const * filename)} */
    public static int ParseEXRVersionFromFile(@NativeType("EXRVersion *") EXRVersion version, @NativeType("char const *") CharSequence filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.ParseEXRVersionFromFile(version.address(), filenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ParseEXRVersionFromMemory ] ---

    /** {@code int ParseEXRVersionFromMemory(EXRVersion * version, unsigned char const * memory, size_t size)} */
    public static int ParseEXRVersionFromMemory(@NativeType("EXRVersion *") EXRVersion version, @NativeType("unsigned char const *") ByteBuffer memory) {
        return $.ParseEXRVersionFromMemory(version.address(), memAddress(memory), (long)memory.remaining());
    }

    // --- [ ParseEXRHeaderFromFile ] ---

    /** {@code int ParseEXRHeaderFromFile(EXRHeader * header, EXRVersion const * version, char const * filename, char const ** err)} */
    public static int ParseEXRHeaderFromFile(@NativeType("EXRHeader *") EXRHeader header, @NativeType("EXRVersion const *") EXRVersion version, @NativeType("char const *") ByteBuffer filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            checkNT1(filename);
            check(err, 1);
        }
        return $.ParseEXRHeaderFromFile(header.address(), version.address(), memAddress(filename), memAddress(err));
    }

    /** {@code int ParseEXRHeaderFromFile(EXRHeader * header, EXRVersion const * version, char const * filename, char const ** err)} */
    public static int ParseEXRHeaderFromFile(@NativeType("EXRHeader *") EXRHeader header, @NativeType("EXRVersion const *") EXRVersion version, @NativeType("char const *") CharSequence filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(err, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.ParseEXRHeaderFromFile(header.address(), version.address(), filenameEncoded, memAddress(err));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ParseEXRHeaderFromMemory ] ---

    /** {@code int ParseEXRHeaderFromMemory(EXRHeader * header, EXRVersion const * version, unsigned char const * memory, size_t size, char const ** err)} */
    public static int ParseEXRHeaderFromMemory(@NativeType("EXRHeader *") EXRHeader header, @NativeType("EXRVersion const *") EXRVersion version, @NativeType("unsigned char const *") ByteBuffer memory, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(err, 1);
        }
        return $.ParseEXRHeaderFromMemory(header.address(), version.address(), memAddress(memory), (long)memory.remaining(), memAddress(err));
    }

    // --- [ ParseEXRMultipartHeaderFromFile ] ---

    /** {@code int ParseEXRMultipartHeaderFromFile(EXRHeader *** headers, int * num_headers, EXRVersion const * version, char const * filename, char const ** err)} */
    public static int ParseEXRMultipartHeaderFromFile(@NativeType("EXRHeader ***") PointerBuffer headers, @NativeType("int *") IntBuffer num_headers, @NativeType("EXRVersion const *") EXRVersion version, @NativeType("char const *") ByteBuffer filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(headers, 1);
            check(num_headers, 1);
            checkNT1(filename);
            check(err, 1);
        }
        return $.ParseEXRMultipartHeaderFromFile(memAddress(headers), memAddress(num_headers), version.address(), memAddress(filename), memAddress(err));
    }

    /** {@code int ParseEXRMultipartHeaderFromFile(EXRHeader *** headers, int * num_headers, EXRVersion const * version, char const * filename, char const ** err)} */
    public static int ParseEXRMultipartHeaderFromFile(@NativeType("EXRHeader ***") PointerBuffer headers, @NativeType("int *") IntBuffer num_headers, @NativeType("EXRVersion const *") EXRVersion version, @NativeType("char const *") CharSequence filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(headers, 1);
            check(num_headers, 1);
            check(err, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.ParseEXRMultipartHeaderFromFile(memAddress(headers), memAddress(num_headers), version.address(), filenameEncoded, memAddress(err));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ParseEXRMultipartHeaderFromMemory ] ---

    /** {@code int ParseEXRMultipartHeaderFromMemory(EXRHeader *** headers, int * num_headers, EXRVersion const * version, unsigned char const * memory, size_t size, char const ** err)} */
    public static int ParseEXRMultipartHeaderFromMemory(@NativeType("EXRHeader ***") PointerBuffer headers, @NativeType("int *") IntBuffer num_headers, @NativeType("EXRVersion const *") EXRVersion version, @NativeType("unsigned char const *") ByteBuffer memory, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(headers, 1);
            check(num_headers, 1);
            check(err, 1);
        }
        return $.ParseEXRMultipartHeaderFromMemory(memAddress(headers), memAddress(num_headers), version.address(), memAddress(memory), (long)memory.remaining(), memAddress(err));
    }

    // --- [ LoadEXRImageFromFile ] ---

    /** {@code int LoadEXRImageFromFile(EXRImage * image, EXRHeader const * header, char const * filename, char const ** err)} */
    public static int nLoadEXRImageFromFile(long image, long header, long filename, long err) {
        if (CHECKS) {
            EXRHeader.validate(header);
        }
        return $.LoadEXRImageFromFile(image, header, filename, err);
    }

    /** {@code int LoadEXRImageFromFile(EXRImage * image, EXRHeader const * header, char const * filename, char const ** err)} */
    public static int LoadEXRImageFromFile(@NativeType("EXRImage *") EXRImage image, @NativeType("EXRHeader const *") EXRHeader header, @NativeType("char const *") ByteBuffer filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            checkNT1(filename);
            check(err, 1);
        }
        return nLoadEXRImageFromFile(image.address(), header.address(), memAddress(filename), memAddress(err));
    }

    /** {@code int LoadEXRImageFromFile(EXRImage * image, EXRHeader const * header, char const * filename, char const ** err)} */
    public static int LoadEXRImageFromFile(@NativeType("EXRImage *") EXRImage image, @NativeType("EXRHeader const *") EXRHeader header, @NativeType("char const *") CharSequence filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(err, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return nLoadEXRImageFromFile(image.address(), header.address(), filenameEncoded, memAddress(err));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LoadEXRImageFromMemory ] ---

    /** {@code int LoadEXRImageFromMemory(EXRImage * image, EXRHeader const * header, unsigned char const * memory, size_t size, char const ** err)} */
    public static int nLoadEXRImageFromMemory(long image, long header, long memory, long size, long err) {
        if (CHECKS) {
            EXRHeader.validate(header);
        }
        return $.LoadEXRImageFromMemory(image, header, memory, size, err);
    }

    /** {@code int LoadEXRImageFromMemory(EXRImage * image, EXRHeader const * header, unsigned char const * memory, size_t size, char const ** err)} */
    public static int LoadEXRImageFromMemory(@NativeType("EXRImage *") EXRImage image, @NativeType("EXRHeader const *") EXRHeader header, @NativeType("unsigned char const *") ByteBuffer memory, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(err, 1);
        }
        return nLoadEXRImageFromMemory(image.address(), header.address(), memAddress(memory), memory.remaining(), memAddress(err));
    }

    // --- [ LoadEXRMultipartImageFromFile ] ---

    /** {@code int LoadEXRMultipartImageFromFile(EXRImage * images, EXRHeader const ** headers, unsigned int num_parts, char const * filename, char const ** err)} */
    public static int LoadEXRMultipartImageFromFile(@NativeType("EXRImage *") EXRImage.Buffer images, @NativeType("EXRHeader const **") PointerBuffer headers, @NativeType("char const *") ByteBuffer filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(headers, images.remaining());
            checkNT1(filename);
            check(err, 1);
        }
        return $.LoadEXRMultipartImageFromFile(images.address(), memAddress(headers), images.remaining(), memAddress(filename), memAddress(err));
    }

    /** {@code int LoadEXRMultipartImageFromFile(EXRImage * images, EXRHeader const ** headers, unsigned int num_parts, char const * filename, char const ** err)} */
    public static int LoadEXRMultipartImageFromFile(@NativeType("EXRImage *") EXRImage.Buffer images, @NativeType("EXRHeader const **") PointerBuffer headers, @NativeType("char const *") CharSequence filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(headers, images.remaining());
            check(err, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.LoadEXRMultipartImageFromFile(images.address(), memAddress(headers), images.remaining(), filenameEncoded, memAddress(err));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LoadEXRMultipartImageFromMemory ] ---

    /** {@code int LoadEXRMultipartImageFromMemory(EXRImage * images, EXRHeader const ** headers, unsigned int num_parts, unsigned char const * memory, size_t size, char const ** err)} */
    public static int LoadEXRMultipartImageFromMemory(@NativeType("EXRImage *") EXRImage.Buffer images, @NativeType("EXRHeader const **") PointerBuffer headers, @NativeType("unsigned char const *") ByteBuffer memory, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(headers, images.remaining());
            check(err, 1);
        }
        return $.LoadEXRMultipartImageFromMemory(images.address(), memAddress(headers), images.remaining(), memAddress(memory), (long)memory.remaining(), memAddress(err));
    }

    // --- [ SaveEXRImageToFile ] ---

    /** {@code int SaveEXRImageToFile(EXRImage const * image, EXRHeader const * exr_header, char const * filename, char const ** err)} */
    public static int nSaveEXRImageToFile(long image, long exr_header, long filename, long err) {
        if (CHECKS) {
            EXRImage.validate(image);
            EXRHeader.validate(exr_header);
        }
        return $.SaveEXRImageToFile(image, exr_header, filename, err);
    }

    /** {@code int SaveEXRImageToFile(EXRImage const * image, EXRHeader const * exr_header, char const * filename, char const ** err)} */
    public static int SaveEXRImageToFile(@NativeType("EXRImage const *") EXRImage image, @NativeType("EXRHeader const *") EXRHeader exr_header, @NativeType("char const *") ByteBuffer filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            checkNT1(filename);
            check(err, 1);
        }
        return nSaveEXRImageToFile(image.address(), exr_header.address(), memAddress(filename), memAddress(err));
    }

    /** {@code int SaveEXRImageToFile(EXRImage const * image, EXRHeader const * exr_header, char const * filename, char const ** err)} */
    public static int SaveEXRImageToFile(@NativeType("EXRImage const *") EXRImage image, @NativeType("EXRHeader const *") EXRHeader exr_header, @NativeType("char const *") CharSequence filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(err, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return nSaveEXRImageToFile(image.address(), exr_header.address(), filenameEncoded, memAddress(err));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SaveEXRImageToMemory ] ---

    /** {@code size_t SaveEXRImageToMemory(EXRImage const * image, EXRHeader const * exr_header, unsigned char ** memory, char const ** err)} */
    public static long nSaveEXRImageToMemory(long image, long exr_header, long memory, long err) {
        if (CHECKS) {
            EXRImage.validate(image);
            EXRHeader.validate(exr_header);
        }
        return $.SaveEXRImageToMemory(image, exr_header, memory, err);
    }

    /** {@code size_t SaveEXRImageToMemory(EXRImage const * image, EXRHeader const * exr_header, unsigned char ** memory, char const ** err)} */
    public static @NativeType("size_t") long SaveEXRImageToMemory(@NativeType("EXRImage const *") EXRImage image, @NativeType("EXRHeader const *") EXRHeader exr_header, @NativeType("unsigned char **") PointerBuffer memory, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(memory, 1);
            check(err, 1);
        }
        return nSaveEXRImageToMemory(image.address(), exr_header.address(), memAddress(memory), memAddress(err));
    }

    // --- [ SaveEXRMultipartImageToFile ] ---

    /** {@code int SaveEXRMultipartImageToFile(EXRImage const * images, EXRHeader const ** exr_headers, unsigned int num_parts, char const * filename, char const ** err)} */
    public static int nSaveEXRMultipartImageToFile(long images, long exr_headers, int num_parts, long filename, long err) {
        if (CHECKS) {
            Struct.validate(images, num_parts, EXRImage.SIZEOF, EXRImage::validate);
        }
        return $.SaveEXRMultipartImageToFile(images, exr_headers, num_parts, filename, err);
    }

    /** {@code int SaveEXRMultipartImageToFile(EXRImage const * images, EXRHeader const ** exr_headers, unsigned int num_parts, char const * filename, char const ** err)} */
    public static int SaveEXRMultipartImageToFile(@NativeType("EXRImage const *") EXRImage.Buffer images, @NativeType("EXRHeader const **") PointerBuffer exr_headers, @NativeType("char const *") ByteBuffer filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(exr_headers, images.remaining());
            checkNT1(filename);
            check(err, 1);
        }
        return nSaveEXRMultipartImageToFile(images.address(), memAddress(exr_headers), images.remaining(), memAddress(filename), memAddress(err));
    }

    /** {@code int SaveEXRMultipartImageToFile(EXRImage const * images, EXRHeader const ** exr_headers, unsigned int num_parts, char const * filename, char const ** err)} */
    public static int SaveEXRMultipartImageToFile(@NativeType("EXRImage const *") EXRImage.Buffer images, @NativeType("EXRHeader const **") PointerBuffer exr_headers, @NativeType("char const *") CharSequence filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(exr_headers, images.remaining());
            check(err, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return nSaveEXRMultipartImageToFile(images.address(), memAddress(exr_headers), images.remaining(), filenameEncoded, memAddress(err));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SaveEXRMultipartImageToMemory ] ---

    /** {@code size_t SaveEXRMultipartImageToMemory(EXRImage const * images, EXRHeader const ** exr_headers, unsigned int num_parts, unsigned char ** memory, char const ** err)} */
    public static long nSaveEXRMultipartImageToMemory(long images, long exr_headers, int num_parts, long memory, long err) {
        if (CHECKS) {
            Struct.validate(images, num_parts, EXRImage.SIZEOF, EXRImage::validate);
        }
        return $.SaveEXRMultipartImageToMemory(images, exr_headers, num_parts, memory, err);
    }

    /** {@code size_t SaveEXRMultipartImageToMemory(EXRImage const * images, EXRHeader const ** exr_headers, unsigned int num_parts, unsigned char ** memory, char const ** err)} */
    public static @NativeType("size_t") long SaveEXRMultipartImageToMemory(@NativeType("EXRImage const *") EXRImage.Buffer images, @NativeType("EXRHeader const **") PointerBuffer exr_headers, @NativeType("unsigned char **") PointerBuffer memory, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(exr_headers, images.remaining());
            check(memory, 1);
            check(err, 1);
        }
        return nSaveEXRMultipartImageToMemory(images.address(), memAddress(exr_headers), images.remaining(), memAddress(memory), memAddress(err));
    }

    // --- [ LoadDeepEXR ] ---

    /** {@code int LoadDeepEXR(DeepImage * out_image, char const * filename, char const ** err)} */
    public static int LoadDeepEXR(@NativeType("DeepImage *") DeepImage out_image, @NativeType("char const *") ByteBuffer filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            checkNT1(filename);
            check(err, 1);
        }
        return $.LoadDeepEXR(out_image.address(), memAddress(filename), memAddress(err));
    }

    /** {@code int LoadDeepEXR(DeepImage * out_image, char const * filename, char const ** err)} */
    public static int LoadDeepEXR(@NativeType("DeepImage *") DeepImage out_image, @NativeType("char const *") CharSequence filename, @NativeType("char const **") PointerBuffer err) {
        if (CHECKS) {
            check(err, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.LoadDeepEXR(out_image.address(), filenameEncoded, memAddress(err));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ IsSpectralEXR ] ---

    /** {@code int IsSpectralEXR(char const * filename)} */
    public static int IsSpectralEXR(@NativeType("char const *") ByteBuffer filename) {
        if (CHECKS) {
            checkNT1(filename);
        }
        return $.IsSpectralEXR(memAddress(filename));
    }

    /** {@code int IsSpectralEXR(char const * filename)} */
    public static int IsSpectralEXR(@NativeType("char const *") CharSequence filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.IsSpectralEXR(filenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ IsSpectralEXRFromMemory ] ---

    /** {@code int IsSpectralEXRFromMemory(unsigned char const * memory, size_t size)} */
    public static int IsSpectralEXRFromMemory(@NativeType("unsigned char const *") ByteBuffer memory) {
        return $.IsSpectralEXRFromMemory(memAddress(memory), (long)memory.remaining());
    }

    // --- [ EXRGetSpectrumType ] ---

    /** {@code int EXRGetSpectrumType(EXRHeader const * exr_header)} */
    public static int nEXRGetSpectrumType(long exr_header) {
        if (CHECKS) {
            EXRHeader.validate(exr_header);
        }
        return $.EXRGetSpectrumType(exr_header);
    }

    /** {@code int EXRGetSpectrumType(EXRHeader const * exr_header)} */
    public static int EXRGetSpectrumType(@NativeType("EXRHeader const *") EXRHeader exr_header) {
        return nEXRGetSpectrumType(exr_header.address());
    }

    // --- [ EXRFormatWavelength ] ---

    /** {@code void EXRFormatWavelength(char * buffer, size_t buffer_size, float wavelength_nm)} */
    public static void EXRFormatWavelength(@NativeType("char *") ByteBuffer buffer, float wavelength_nm) {
        $.EXRFormatWavelength(memAddress(buffer), (long)buffer.remaining(), wavelength_nm);
    }

    // --- [ EXRSpectralChannelName ] ---

    /** {@code void EXRSpectralChannelName(char * buffer, size_t buffer_size, float wavelength_nm, int stokes_component)} */
    public static void EXRSpectralChannelName(@NativeType("char *") ByteBuffer buffer, float wavelength_nm, int stokes_component) {
        $.EXRSpectralChannelName(memAddress(buffer), (long)buffer.remaining(), wavelength_nm, stokes_component);
    }

    // --- [ EXRReflectiveChannelName ] ---

    /** {@code void EXRReflectiveChannelName(char * buffer, size_t buffer_size, float wavelength_nm)} */
    public static void EXRReflectiveChannelName(@NativeType("char *") ByteBuffer buffer, float wavelength_nm) {
        $.EXRReflectiveChannelName(memAddress(buffer), (long)buffer.remaining(), wavelength_nm);
    }

    // --- [ EXRParseSpectralChannelWavelength ] ---

    /** {@code float EXRParseSpectralChannelWavelength(char const * channel_name)} */
    public static float EXRParseSpectralChannelWavelength(@NativeType("char const *") ByteBuffer channel_name) {
        if (CHECKS) {
            checkNT1(channel_name);
        }
        return $.EXRParseSpectralChannelWavelength(memAddress(channel_name));
    }

    /** {@code float EXRParseSpectralChannelWavelength(char const * channel_name)} */
    public static float EXRParseSpectralChannelWavelength(@NativeType("char const *") CharSequence channel_name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(channel_name, true);
            var channel_nameEncoded = stack.getPointerAddress();
            return $.EXRParseSpectralChannelWavelength(channel_nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ EXRGetStokesComponent ] ---

    /** {@code int EXRGetStokesComponent(char const * channel_name)} */
    public static int EXRGetStokesComponent(@NativeType("char const *") ByteBuffer channel_name) {
        if (CHECKS) {
            checkNT1(channel_name);
        }
        return $.EXRGetStokesComponent(memAddress(channel_name));
    }

    /** {@code int EXRGetStokesComponent(char const * channel_name)} */
    public static int EXRGetStokesComponent(@NativeType("char const *") CharSequence channel_name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(channel_name, true);
            var channel_nameEncoded = stack.getPointerAddress();
            return $.EXRGetStokesComponent(channel_nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ EXRIsSpectralChannel ] ---

    /** {@code int EXRIsSpectralChannel(char const * channel_name)} */
    public static int EXRIsSpectralChannel(@NativeType("char const *") ByteBuffer channel_name) {
        if (CHECKS) {
            checkNT1(channel_name);
        }
        return $.EXRIsSpectralChannel(memAddress(channel_name));
    }

    /** {@code int EXRIsSpectralChannel(char const * channel_name)} */
    public static int EXRIsSpectralChannel(@NativeType("char const *") CharSequence channel_name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(channel_name, true);
            var channel_nameEncoded = stack.getPointerAddress();
            return $.EXRIsSpectralChannel(channel_nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ EXRGetWavelengths ] ---

    /** {@code int EXRGetWavelengths(EXRHeader const * exr_header, float * wavelengths, int max_wavelengths)} */
    public static int nEXRGetWavelengths(long exr_header, long wavelengths, int max_wavelengths) {
        if (CHECKS) {
            EXRHeader.validate(exr_header);
        }
        return $.EXRGetWavelengths(exr_header, wavelengths, max_wavelengths);
    }

    /** {@code int EXRGetWavelengths(EXRHeader const * exr_header, float * wavelengths, int max_wavelengths)} */
    public static int EXRGetWavelengths(@NativeType("EXRHeader const *") EXRHeader exr_header, @NativeType("float *") FloatBuffer wavelengths) {
        return nEXRGetWavelengths(exr_header.address(), memAddress(wavelengths), wavelengths.remaining());
    }

    // --- [ EXRSetSpectralAttributes ] ---

    /** {@code int EXRSetSpectralAttributes(EXRHeader * exr_header, int spectrum_type, char const * units)} */
    public static int EXRSetSpectralAttributes(@NativeType("EXRHeader *") EXRHeader exr_header, int spectrum_type, @NativeType("char const *") ByteBuffer units) {
        if (CHECKS) {
            checkNT1(units);
        }
        return $.EXRSetSpectralAttributes(exr_header.address(), spectrum_type, memAddress(units));
    }

    /** {@code int EXRSetSpectralAttributes(EXRHeader * exr_header, int spectrum_type, char const * units)} */
    public static int EXRSetSpectralAttributes(@NativeType("EXRHeader *") EXRHeader exr_header, int spectrum_type, @NativeType("char const *") CharSequence units) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(units, true);
            var unitsEncoded = stack.getPointerAddress();
            return $.EXRSetSpectralAttributes(exr_header.address(), spectrum_type, unitsEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ EXRGetSpectralUnits ] ---

    /** {@code char const * EXRGetSpectralUnits(EXRHeader const * exr_header)} */
    public static long nEXRGetSpectralUnits(long exr_header) {
        if (CHECKS) {
            EXRHeader.validate(exr_header);
        }
        return $.EXRGetSpectralUnits(exr_header);
    }

    /** {@code char const * EXRGetSpectralUnits(EXRHeader const * exr_header)} */
    public static @Nullable @NativeType("char const *") String EXRGetSpectralUnits(@NativeType("EXRHeader const *") EXRHeader exr_header) {
        var __result = nEXRGetSpectralUnits(exr_header.address());
        return memASCIISafe(__result);
    }

}