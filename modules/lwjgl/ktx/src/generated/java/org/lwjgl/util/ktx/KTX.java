/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.ktx;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KTX {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary KTX = Library.loadNative(KTX.class, "org.lwjgl.ktx", Configuration.KTX_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("ktx")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(KTX, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("ktx")
    public interface Binding {
        int LoadOpenGL(@FFMNullable @FFMPointer long pfnGLGetProcAddress);
        int Texture_CreateFromNamedFile(@FFMPointer long filename, @FFMUnsigned int createFlags, @FFMPointer long newTex);
        int Texture_CreateFromMemory(@FFMPointer long bytes, long size, @FFMUnsigned int createFlags, @FFMPointer long newTex);
        int Texture_CreateFromStream(@FFMPointer long stream, @FFMUnsigned int createFlags, @FFMPointer long newTex);
        @FFMPointer long Texture_GetData(@FFMPointer long This);
        int Texture_GetRowPitch(@FFMPointer long This, @FFMUnsigned int level);
        int Texture_GetElementSize(@FFMPointer long This);
        long Texture_GetDataSize(@FFMPointer long This);
        int Texture_GLUpload(@FFMPointer long This, @FFMPointer long pTexture, @FFMPointer long pTarget, @FFMPointer long pGlerror);
        int Texture_IterateLevelFaces(@FFMPointer long This, @FFMPointer long iterCb, @FFMNullable @FFMPointer long userdata);
        int Texture1_Create(@FFMPointer long createInfo, @FFMUnsigned int storageAllocation, @FFMPointer long newTex);
        int Texture1_CreateFromNamedFile(@FFMPointer long filename, @FFMUnsigned int createFlags, @FFMPointer long newTex);
        int Texture1_CreateFromMemory(@FFMPointer long bytes, long size, @FFMUnsigned int createFlags, @FFMPointer long newTex);
        int Texture1_CreateFromStream(@FFMPointer long stream, @FFMUnsigned int createFlags, @FFMPointer long newTex);
        void Texture1_Destroy(@FFMPointer long This);
        int Texture1_GetImageOffset(@FFMPointer long This, @FFMUnsigned int level, @FFMUnsigned int layer, @FFMUnsigned int faceSlice, @FFMPointer long pOffset);
        boolean Texture1_IsHDR(@FFMPointer long This);
        boolean Texture1_NeedsTranscoding(@FFMPointer long This);
        boolean Texture1_IsTranscodable(@FFMPointer long This);
        long Texture1_GetDataSizeUncompressed(@FFMPointer long This);
        long Texture1_GetImageSize(@FFMPointer long This, @FFMUnsigned int level);
        void Texture1_SetRgbaAstcMapping(@FFMPointer long This, @FFMUnsigned int mapping);
        int Texture1_GetRgbaAstcMapping(@FFMPointer long This);
        int Texture1_LoadImageData(@FFMPointer long This, @FFMPointer long pBuffer, long bufSize);
        int Texture1_WriteToNamedFile(@FFMPointer long This, @FFMPointer long dstname);
        int Texture1_WriteToMemory(@FFMPointer long This, @FFMPointer long bytes, @FFMPointer long size);
        int Texture1_WriteToStream(@FFMPointer long This, @FFMPointer long dststr);
        int Texture1_WriteKTX2ToNamedFile(@FFMPointer long This, @FFMPointer long dstname);
        int Texture1_WriteKTX2ToMemory(@FFMPointer long This, @FFMPointer long bytes, @FFMPointer long size);
        int Texture1_WriteKTX2ToStream(@FFMPointer long This, @FFMPointer long dststr);
        int Texture2_Create(@FFMPointer long createInfo, @FFMUnsigned int storageAllocation, @FFMPointer long newTex);
        int Texture2_CreateCopy(@FFMPointer long orig, @FFMPointer long newTex);
        int Texture2_CreateFromNamedFile(@FFMPointer long filename, @FFMUnsigned int createFlags, @FFMPointer long newTex);
        int Texture2_CreateFromMemory(@FFMPointer long bytes, long size, @FFMUnsigned int createFlags, @FFMPointer long newTex);
        int Texture2_CreateFromStream(@FFMPointer long stream, @FFMUnsigned int createFlags, @FFMPointer long newTex);
        void Texture2_Destroy(@FFMPointer long This);
        int Texture2_CompressBasis(@FFMPointer long This, @FFMUnsigned int quality);
        int Texture2_DeflateZstd(@FFMPointer long This, @FFMUnsigned int level);
        int Texture2_DeflateZLIB(@FFMPointer long This, @FFMUnsigned int level);
        void Texture2_GetComponentInfo(@FFMPointer long This, @FFMPointer long numComponents, @FFMPointer long componentByteLength);
        int Texture2_GetImageOffset(@FFMPointer long This, @FFMUnsigned int level, @FFMUnsigned int layer, @FFMUnsigned int faceSlice, @FFMPointer long pOffset);
        int Texture2_GetNumComponents(@FFMPointer long This);
        int Texture2_GetTransferFunction_e(@FFMPointer long This);
        int Texture2_GetOETF_e(@FFMPointer long This);
        int Texture2_GetOETF(@FFMPointer long This);
        int Texture2_GetColorModel_e(@FFMPointer long This);
        boolean Texture2_GetPremultipliedAlpha(@FFMPointer long This);
        int Texture2_GetPrimaries_e(@FFMPointer long This);
        boolean Texture2_IsHDR(@FFMPointer long This);
        boolean Texture2_NeedsTranscoding(@FFMPointer long This);
        boolean Texture2_IsTranscodable(@FFMPointer long This);
        long Texture2_GetDataSizeUncompressed(@FFMPointer long This);
        long Texture2_GetImageSize(@FFMPointer long This, @FFMUnsigned int level);
        int Texture2_SetTransferFunction(@FFMPointer long This, @FFMUnsigned int tf);
        int Texture2_SetOETF(@FFMPointer long This, @FFMUnsigned int oetf);
        int Texture2_SetPrimaries(@FFMPointer long This, @FFMUnsigned int primaries);
        int Texture2_LoadImageData(@FFMPointer long This, @FFMPointer long pBuffer, long bufSize);
        int Texture2_LoadDeflatedImageData(@FFMPointer long This, @FFMPointer long pBuffer, long bufSize);
        int Texture2_WriteToNamedFile(@FFMPointer long This, @FFMPointer long dstname);
        int Texture2_WriteToMemory(@FFMPointer long This, @FFMPointer long bytes, @FFMPointer long size);
        int Texture2_WriteToStream(@FFMPointer long This, @FFMPointer long dststr);
        int Texture2_CompressAstcEx(@FFMPointer long This, @FFMPointer long params);
        int Texture2_DecodeAstc(@FFMPointer long This);
        int Texture2_CompressAstc(@FFMPointer long This, @FFMUnsigned int quality);
        int Texture2_CompressBasisEx(@FFMPointer long This, @FFMPointer long params);
        int Texture2_TranscodeBasis(@FFMPointer long This, @FFMUnsigned int fmt, @FFMUnsigned int transcodeFlags);
        @FFMPointer long ErrorString(@FFMUnsigned int error);
        @FFMPointer long SupercompressionSchemeString(@FFMUnsigned int scheme);
        @FFMPointer long TranscodeFormatString(@FFMUnsigned int format);
        int HashList_Create(@FFMPointer long ppHl);
        int HashList_CreateCopy(@FFMPointer long ppHl, @FFMPointer long orig);
        void HashList_Construct(@FFMPointer long pHl);
        void HashList_ConstructCopy(@FFMPointer long pHl, @FFMPointer long orig);
        void HashList_Destroy(@FFMPointer long head);
        void HashList_Destruct(@FFMPointer long head);
        int HashList_AddKVPair(@FFMPointer long pHead, @FFMPointer long key, @FFMUnsigned int valueLen, @FFMPointer long value);
        int HashList_DeleteEntry(@FFMPointer long pHead, @FFMPointer long pEntry);
        int HashList_DeleteKVPair(@FFMPointer long pHead, @FFMPointer long key);
        int HashList_FindEntry(@FFMPointer long pHead, @FFMPointer long key, @FFMPointer long ppEntry);
        int HashList_FindValue(@FFMPointer long pHead, @FFMPointer long key, @FFMPointer long pValueLen, @FFMPointer long pValue);
        @FFMPointer long HashList_Next(@FFMPointer long entry);
        int HashList_Sort(@FFMPointer long pHead);
        int HashList_Serialize(@FFMPointer long pHead, @FFMPointer long kvdLen, @FFMPointer long kvd);
        int HashList_Deserialize(@FFMPointer long pHead, @FFMUnsigned int kvdLen, @FFMPointer long kvd);
        int HashListEntry_GetKey(@FFMPointer long This, @FFMPointer long pKeyLen, @FFMPointer long ppKey);
        int HashListEntry_GetValue(@FFMPointer long This, @FFMPointer long pValueLen, @FFMPointer long ppValue);
        int PrintInfoForNamedFile(@FFMPointer long filename);
        int PrintInfoForMemory(@FFMPointer long bytes, long size);
        int PrintKTX1InfoTextForStream(@FFMPointer long stream);
        int PrintKTX2InfoTextForMemory(@FFMPointer long bytes, long size);
        int PrintKTX2InfoTextForNamedFile(@FFMPointer long filename);
        int PrintKTX2InfoTextForStream(@FFMPointer long stream);
        int PrintKTX2InfoJSONForMemory(@FFMPointer long bytes, long size, @FFMUnsigned int base_indent, @FFMUnsigned int indent_width, boolean minified);
        int PrintKTX2InfoJSONForNamedFile(@FFMPointer long filename, @FFMUnsigned int base_indent, @FFMUnsigned int indent_width, boolean minified);
        int PrintKTX2InfoJSONForStream(@FFMPointer long stream, @FFMUnsigned int base_indent, @FFMUnsigned int indent_width, boolean minified);
        @FFMFunctionAddress
        void Destroy(MemorySegment __functionAddress, @FFMPointer long This);
        @FFMFunctionAddress
        int GetImageOffset(MemorySegment __functionAddress, @FFMPointer long This, @FFMUnsigned int level, @FFMUnsigned int layer, @FFMUnsigned int faceSlice, @FFMPointer long pOffset);
        @FFMFunctionAddress
        long GetDataSizeUncompressed(MemorySegment __functionAddress, @FFMPointer long This);
        @FFMFunctionAddress
        long GetImageSize(MemorySegment __functionAddress, @FFMPointer long This, @FFMUnsigned int level);
        @FFMFunctionAddress
        long GetLevelSize(MemorySegment __functionAddress, @FFMPointer long This, @FFMUnsigned int level);
        @FFMFunctionAddress
        int IterateLevels(MemorySegment __functionAddress, @FFMPointer long This, @FFMPointer long iterCb, @FFMNullable @FFMPointer long userdata);
        @FFMFunctionAddress
        int IterateLoadLevelFaces(MemorySegment __functionAddress, @FFMPointer long This, @FFMPointer long iterCb, @FFMNullable @FFMPointer long userdata);
        @FFMFunctionAddress
        int LoadImageData(MemorySegment __functionAddress, @FFMPointer long This, @FFMPointer long pBuffer, long bufSize);
        @FFMFunctionAddress
        boolean NeedsTranscoding(MemorySegment __functionAddress, @FFMPointer long This);
        @FFMFunctionAddress
        int SetImageFromMemory(MemorySegment __functionAddress, @FFMPointer long This, @FFMUnsigned int level, @FFMUnsigned int layer, @FFMUnsigned int faceSlice, @FFMPointer long src, long srcSize);
        @FFMFunctionAddress
        int WriteToNamedFile(MemorySegment __functionAddress, @FFMPointer long This, @FFMPointer long dstname);
        @FFMFunctionAddress
        int WriteToMemory(MemorySegment __functionAddress, @FFMPointer long This, @FFMPointer long bytes, @FFMPointer long size);
        @FFMFunctionAddress
        int WriteToStream(MemorySegment __functionAddress, @FFMPointer long This, @FFMPointer long dststr);
    }

    /** Returns the ktx {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return KTX;
    }

    public static final String KTX_ANIMDATA_KEY = "KTXanimData";

    public static final String KTX_ORIENTATION_KEY = "KTXorientation";

    public static final String KTX_SWIZZLE_KEY = "KTXswizzle";

    public static final String KTX_MAP_RANGE_KEY = "KTXmapRange";

    public static final String KTX_WRITER_KEY = "KTXwriter";

    public static final String KTX_WRITER_SCPARAMS_KEY = "KTXwriterScParams";

    public static final String KTX_ORIENTATION1_FMT = "S=%c";

    public static final String KTX_ORIENTATION2_FMT = "S=%c,T=%c";

    public static final String KTX_ORIENTATION3_FMT = "S=%c,T=%c,R=%c";

    public static final int KTX_GL_UNPACK_ALIGNMENT = 4;

    public static final int KTX_FACESLICE_WHOLE_LEVEL = 0xFFFFFFFF;

    public static final int KTX_TRUE = 1;

    public static final int KTX_FALSE = 0;

    public static final int KTX_ENDIAN_REF = 0x04030201;

    public static final int KTX_ENDIAN_REF_REV = 0x01020304;

    public static final int KTX_HEADER_SIZE = 64;

    public static final int
        KTX_SUCCESS                   = 0,
        KTX_FILE_DATA_ERROR           = 1,
        KTX_FILE_ISPIPE               = 2,
        KTX_FILE_OPEN_FAILED          = 3,
        KTX_FILE_OVERFLOW             = 4,
        KTX_FILE_READ_ERROR           = 5,
        KTX_FILE_SEEK_ERROR           = 6,
        KTX_FILE_UNEXPECTED_EOF       = 7,
        KTX_FILE_WRITE_ERROR          = 8,
        KTX_GL_ERROR                  = 9,
        KTX_INVALID_OPERATION         = 10,
        KTX_INVALID_VALUE             = 11,
        KTX_NOT_FOUND                 = 12,
        KTX_OUT_OF_MEMORY             = 13,
        KTX_TRANSCODE_FAILED          = 14,
        KTX_UNKNOWN_FILE_FORMAT       = 15,
        KTX_UNSUPPORTED_TEXTURE_TYPE  = 16,
        KTX_UNSUPPORTED_FEATURE       = 17,
        KTX_LIBRARY_NOT_LINKED        = 18,
        KTX_DECOMPRESS_LENGTH_ERROR   = 19,
        KTX_DECOMPRESS_CHECKSUM_ERROR = 20;

    public static final int
        KTX_ORIENT_X_LEFT  = 'l',
        KTX_ORIENT_X_RIGHT = 'r';

    public static final int
        KTX_ORIENT_Y_UP   = 'u',
        KTX_ORIENT_Y_DOWN = 'd';

    public static final int
        KTX_ORIENT_Z_IN  = 'i',
        KTX_ORIENT_Z_OUT = 'o';

    public static final int
        ktxTexture1_c = 1,
        ktxTexture2_c = 2;

    public static final int
        KTX_SS_NONE                       = 0,
        KTX_SS_BASIS_LZ                   = 1,
        KTX_SS_ZSTD                       = 2,
        KTX_SS_ZLIB                       = 3,
        KTX_SS_UASTC_HDR_6x6_INTERMEDIATE = 4,
        KTX_SS_BEGIN_RANGE                = KTX_SS_NONE,
        KTX_SS_END_RANGE                  = KTX_SS_UASTC_HDR_6x6_INTERMEDIATE,
        KTX_SS_BEGIN_VENDOR_RANGE         = 0x10000,
        KTX_SS_END_VENDOR_RANGE           = 0x1ffff,
        KTX_SS_BEGIN_RESERVED             = 0x20000;

    public static final int
        KTX_TEXTURE_CREATE_NO_STORAGE    = 0,
        KTX_TEXTURE_CREATE_ALLOC_STORAGE = 1;

    public static final int
        KTX_TEXTURE_CREATE_NO_FLAGS              = 0x00,
        KTX_TEXTURE_CREATE_LOAD_IMAGE_DATA_BIT   = 0x01,
        KTX_TEXTURE_CREATE_RAW_KVDATA_BIT        = 0x02,
        KTX_TEXTURE_CREATE_SKIP_KVDATA_BIT       = 0x04,
        KTX_TEXTURE_CREATE_CHECK_GLTF_BASISU_BIT = 0x08;

    public static final int
        eStreamTypeFile   = 1,
        eStreamTypeMemory = 2,
        eStreamTypeCustom = 3;

    public static final int
        KTX_MAP_RGBA_ASTC_TO_HDR = 0,
        KTX_MAP_RGBA_ASTC_TO_LDR = 1;

    public static final int
        KTX_PACK_UASTC_LEVEL_FASTEST                     = 0,
        KTX_PACK_UASTC_LEVEL_FASTER                      = 1,
        KTX_PACK_UASTC_LEVEL_DEFAULT                     = 2,
        KTX_PACK_UASTC_LEVEL_SLOWER                      = 3,
        KTX_PACK_UASTC_LEVEL_VERYSLOW                    = 4,
        KTX_PACK_UASTC_MAX_LEVEL                         = KTX_PACK_UASTC_LEVEL_VERYSLOW,
        KTX_PACK_UASTC_LEVEL_MASK                        = 0x7,
        KTX_PACK_UASTC_FAVOR_UASTC_ERROR                 = 8,
        KTX_PACK_UASTC_FAVOR_BC7_ERROR                   = 16,
        KTX_PACK_UASTC_ETC1_FASTER_HINTS                 = 64,
        KTX_PACK_UASTC_ETC1_FASTEST_HINTS                = 128,
        KTX_PACK_UASTC__ETC1_DISABLE_FLIP_AND_INDIVIDUAL = 256;

    public static final int
        KTX_PACK_ASTC_QUALITY_LEVEL_FASTEST    = 0,
        KTX_PACK_ASTC_QUALITY_LEVEL_FAST       = 10,
        KTX_PACK_ASTC_QUALITY_LEVEL_MEDIUM     = 60,
        KTX_PACK_ASTC_QUALITY_LEVEL_THOROUGH   = 98,
        KTX_PACK_ASTC_QUALITY_LEVEL_EXHAUSTIVE = 100,
        KTX_PACK_ASTC_QUALITY_LEVEL_MAX        = KTX_PACK_ASTC_QUALITY_LEVEL_EXHAUSTIVE;

    public static final int
        KTX_PACK_ASTC_BLOCK_DIMENSION_4x4   = 0,
        KTX_PACK_ASTC_BLOCK_DIMENSION_5x4   = 1,
        KTX_PACK_ASTC_BLOCK_DIMENSION_5x5   = 2,
        KTX_PACK_ASTC_BLOCK_DIMENSION_6x5   = 3,
        KTX_PACK_ASTC_BLOCK_DIMENSION_6x6   = 4,
        KTX_PACK_ASTC_BLOCK_DIMENSION_8x5   = 5,
        KTX_PACK_ASTC_BLOCK_DIMENSION_8x6   = 6,
        KTX_PACK_ASTC_BLOCK_DIMENSION_10x5  = 7,
        KTX_PACK_ASTC_BLOCK_DIMENSION_10x6  = 8,
        KTX_PACK_ASTC_BLOCK_DIMENSION_8x8   = 9,
        KTX_PACK_ASTC_BLOCK_DIMENSION_10x8  = 10,
        KTX_PACK_ASTC_BLOCK_DIMENSION_10x10 = 11,
        KTX_PACK_ASTC_BLOCK_DIMENSION_12x10 = 12,
        KTX_PACK_ASTC_BLOCK_DIMENSION_12x12 = 13,
        KTX_PACK_ASTC_BLOCK_DIMENSION_3x3x3 = 14,
        KTX_PACK_ASTC_BLOCK_DIMENSION_4x3x3 = 15,
        KTX_PACK_ASTC_BLOCK_DIMENSION_4x4x3 = 16,
        KTX_PACK_ASTC_BLOCK_DIMENSION_4x4x4 = 17,
        KTX_PACK_ASTC_BLOCK_DIMENSION_5x4x4 = 18,
        KTX_PACK_ASTC_BLOCK_DIMENSION_5x5x4 = 19,
        KTX_PACK_ASTC_BLOCK_DIMENSION_5x5x5 = 20,
        KTX_PACK_ASTC_BLOCK_DIMENSION_6x5x5 = 21,
        KTX_PACK_ASTC_BLOCK_DIMENSION_6x6x5 = 22,
        KTX_PACK_ASTC_BLOCK_DIMENSION_6x6x6 = 23,
        KTX_PACK_ASTC_BLOCK_DIMENSION_MAX   = KTX_PACK_ASTC_BLOCK_DIMENSION_6x6x6;

    public static final int
        KTX_PACK_ASTC_ENCODER_MODE_DEFAULT = 0,
        KTX_PACK_ASTC_ENCODER_MODE_LDR     = 1,
        KTX_PACK_ASTC_ENCODER_MODE_HDR     = 2,
        KTX_PACK_ASTC_ENCODER_MODE_MAX     = KTX_PACK_ASTC_ENCODER_MODE_HDR;

    public static final int
        KTX_BASIS_CODEC_NONE                       = 0,
        KTX_BASIS_CODEC_ETC1S                      = 1,
        KTX_BASIS_CODEC_UASTC_LDR_4x4              = 2,
        KTX_BASIS_CODEC_UASTC_HDR_4x4              = 3,
        KTX_BASIS_CODEC_UASTC_HDR_6x6_INTERMEDIATE = 4;

    public static final int
        KTX_TTF_ETC1_RGB          = 0,
        KTX_TTF_ETC2_RGBA         = 1,
        KTX_TTF_BC1_RGB           = 2,
        KTX_TTF_BC3_RGBA          = 3,
        KTX_TTF_BC4_R             = 4,
        KTX_TTF_BC5_RG            = 5,
        KTX_TTF_BC7_RGBA          = 6,
        KTX_TTF_PVRTC1_4_RGB      = 8,
        KTX_TTF_PVRTC1_4_RGBA     = 9,
        KTX_TTF_ASTC_LDR_4x4_RGBA = 10,
        KTX_TTF_PVRTC2_4_RGB      = 18,
        KTX_TTF_PVRTC2_4_RGBA     = 19,
        KTX_TTF_ETC2_EAC_R11      = 20,
        KTX_TTF_ETC2_EAC_RG11     = 21,
        KTX_TTF_RGBA32            = 13,
        KTX_TTF_RGB565            = 14,
        KTX_TTF_BGR565            = 15,
        KTX_TTF_RGBA4444          = 16,
        KTX_TTF_ETC               = 22,
        KTX_TTF_BC1_OR_3          = 23,
        KTX_TTF_RGB_HALF          = 24,
        KTX_TTF_RGBA_HALF         = 25,
        KTX_TTF_RGB_9E5           = 26,
        KTX_TTF_ASTC_HDR_4x4_RGBA = 29,
        KTX_TTF_ASTC_HDR_6x6_RGBA = 30,
        KTX_TTF_BC6HU_RGB         = 31,
        KTX_TTF_NOSELECTION       = 0x7FFFFFFF;

    public static final int
        KTX_TF_PVRTC_DECODE_TO_NEXT_POW2              = 2,
        KTX_TF_TRANSCODE_ALPHA_DATA_TO_OPAQUE_FORMATS = 4,
        KTX_TF_NO_ETC1S_CHROMA_FILTERING              = 64,
        KTX_TF_HIGH_QUALITY                           = 32;

    protected KTX() {
        throw new UnsupportedOperationException();
    }

    // --- [ ktxLoadOpenGL ] ---

    /** {@code KTX_error_code ktxLoadOpenGL(PFNGLGETPROCADDRESS pfnGLGetProcAddress)} */
    public static @NativeType("KTX_error_code") int ktxLoadOpenGL(@NativeType("PFNGLGETPROCADDRESS") long pfnGLGetProcAddress) {
        return $.LoadOpenGL(pfnGLGetProcAddress);
    }

    // --- [ ktxTexture_CreateFromNamedFile ] ---

    /** {@code KTX_error_code ktxTexture_CreateFromNamedFile(char const * const filename, ktxTextureCreateFlags createFlags, ktxTexture ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture_CreateFromNamedFile(@NativeType("char const * const") ByteBuffer filename, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture **") PointerBuffer newTex) {
        if (CHECKS) {
            checkNT1(filename);
            check(newTex, 1);
        }
        return $.Texture_CreateFromNamedFile(memAddress(filename), createFlags, memAddress(newTex));
    }

    /** {@code KTX_error_code ktxTexture_CreateFromNamedFile(char const * const filename, ktxTextureCreateFlags createFlags, ktxTexture ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture_CreateFromNamedFile(@NativeType("char const * const") CharSequence filename, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.Texture_CreateFromNamedFile(filenameEncoded, createFlags, memAddress(newTex));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxTexture_CreateFromMemory ] ---

    /** {@code KTX_error_code ktxTexture_CreateFromMemory(ktx_uint8_t const * bytes, ktx_size_t size, ktxTextureCreateFlags createFlags, ktxTexture ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture_CreateFromMemory(@NativeType("ktx_uint8_t const *") ByteBuffer bytes, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        return $.Texture_CreateFromMemory(memAddress(bytes), (long)bytes.remaining(), createFlags, memAddress(newTex));
    }

    // --- [ ktxTexture_CreateFromStream ] ---

    /** {@code KTX_error_code ktxTexture_CreateFromStream(struct ktxStream * stream, ktxTextureCreateFlags createFlags, ktxTexture ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture_CreateFromStream(@NativeType("struct ktxStream *") ktxStream stream, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        return $.Texture_CreateFromStream(stream.address(), createFlags, memAddress(newTex));
    }

    // --- [ ktxTexture_GetData ] ---

    /** {@code ktx_uint8_t * ktxTexture_GetData(ktxTexture * This)} */
    public static @Nullable @NativeType("ktx_uint8_t *") ByteBuffer ktxTexture_GetData(@NativeType("ktxTexture *") ktxTexture This) {
        var __result = $.Texture_GetData(This.address());
        return memByteBufferSafe(__result, (int)ktxTexture_GetDataSize(This));
    }

    /** {@code ktx_uint8_t * ktxTexture_GetData(ktxTexture * This)} */
    public static @Nullable @NativeType("ktx_uint8_t *") ByteBuffer ktxTexture_GetData(@NativeType("ktxTexture *") ktxTexture This, long length) {
        var __result = $.Texture_GetData(This.address());
        return memByteBufferSafe(__result, (int)length);
    }

    // --- [ ktxTexture_GetRowPitch ] ---

    /** {@code ktx_uint32_t ktxTexture_GetRowPitch(ktxTexture * This, ktx_uint32_t level)} */
    public static @NativeType("ktx_uint32_t") int ktxTexture_GetRowPitch(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level) {
        return $.Texture_GetRowPitch(This.address(), level);
    }

    // --- [ ktxTexture_GetElementSize ] ---

    /** {@code ktx_uint32_t ktxTexture_GetElementSize(ktxTexture * This)} */
    public static @NativeType("ktx_uint32_t") int ktxTexture_GetElementSize(@NativeType("ktxTexture *") ktxTexture This) {
        return $.Texture_GetElementSize(This.address());
    }

    // --- [ ktxTexture_GetDataSize ] ---

    /** {@code ktx_size_t ktxTexture_GetDataSize(ktxTexture * This)} */
    public static @NativeType("ktx_size_t") long ktxTexture_GetDataSize(@NativeType("ktxTexture *") ktxTexture This) {
        return $.Texture_GetDataSize(This.address());
    }

    // --- [ ktxTexture_GLUpload ] ---

    /** {@code KTX_error_code ktxTexture_GLUpload(ktxTexture * This, GLuint * pTexture, GLenum * pTarget, GLenum * pGlerror)} */
    public static @NativeType("KTX_error_code") int ktxTexture_GLUpload(@NativeType("ktxTexture *") ktxTexture This, @NativeType("GLuint *") IntBuffer pTexture, @NativeType("GLenum *") IntBuffer pTarget, @NativeType("GLenum *") IntBuffer pGlerror) {
        if (CHECKS) {
            check(pTexture, 1);
            check(pTarget, 1);
            check(pGlerror, 1);
        }
        return $.Texture_GLUpload(This.address(), memAddress(pTexture), memAddress(pTarget), memAddress(pGlerror));
    }

    // --- [ ktxTexture_IterateLevelFaces ] ---

    /** {@code KTX_error_code ktxTexture_IterateLevelFaces(ktxTexture * This, PFNKTXITERCB iterCb, void * userdata)} */
    public static @NativeType("KTX_error_code") int ktxTexture_IterateLevelFaces(@NativeType("ktxTexture *") ktxTexture This, PFNKTXITERCB iterCb, @NativeType("void *") long userdata) {
        return $.Texture_IterateLevelFaces(This.address(), iterCb.address(), userdata);
    }

    // --- [ ktxTexture1_Create ] ---

    /** {@code KTX_error_code ktxTexture1_Create(ktxTextureCreateInfo const * const createInfo, ktxTextureCreateStorageEnum storageAllocation, ktxTexture1 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_Create(@NativeType("ktxTextureCreateInfo const * const") ktxTextureCreateInfo createInfo, @NativeType("ktxTextureCreateStorageEnum") int storageAllocation, @NativeType("ktxTexture1 **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        return $.Texture1_Create(createInfo.address(), storageAllocation, memAddress(newTex));
    }

    // --- [ ktxTexture1_CreateFromNamedFile ] ---

    /** {@code KTX_error_code ktxTexture1_CreateFromNamedFile(char const * const filename, ktxTextureCreateFlags createFlags, ktxTexture1 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_CreateFromNamedFile(@NativeType("char const * const") ByteBuffer filename, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture1 **") PointerBuffer newTex) {
        if (CHECKS) {
            checkNT1(filename);
            check(newTex, 1);
        }
        return $.Texture1_CreateFromNamedFile(memAddress(filename), createFlags, memAddress(newTex));
    }

    /** {@code KTX_error_code ktxTexture1_CreateFromNamedFile(char const * const filename, ktxTextureCreateFlags createFlags, ktxTexture1 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_CreateFromNamedFile(@NativeType("char const * const") CharSequence filename, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture1 **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.Texture1_CreateFromNamedFile(filenameEncoded, createFlags, memAddress(newTex));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxTexture1_CreateFromMemory ] ---

    /** {@code KTX_error_code ktxTexture1_CreateFromMemory(ktx_uint8_t const * bytes, ktx_size_t size, ktxTextureCreateFlags createFlags, ktxTexture1 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_CreateFromMemory(@NativeType("ktx_uint8_t const *") ByteBuffer bytes, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture1 **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        return $.Texture1_CreateFromMemory(memAddress(bytes), (long)bytes.remaining(), createFlags, memAddress(newTex));
    }

    // --- [ ktxTexture1_CreateFromStream ] ---

    /** {@code KTX_error_code ktxTexture1_CreateFromStream(struct ktxStream * stream, ktxTextureCreateFlags createFlags, ktxTexture1 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_CreateFromStream(@NativeType("struct ktxStream *") ktxStream stream, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture1 **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        return $.Texture1_CreateFromStream(stream.address(), createFlags, memAddress(newTex));
    }

    // --- [ ktxTexture1_Destroy ] ---

    /** {@code void ktxTexture1_Destroy(ktxTexture1 * This)} */
    public static void ktxTexture1_Destroy(@NativeType("ktxTexture1 *") ktxTexture1 This) {
        $.Texture1_Destroy(This.address());
    }

    // --- [ ktxTexture1_GetImageOffset ] ---

    /** {@code KTX_error_code ktxTexture1_GetImageOffset(ktxTexture1 * This, ktx_uint32_t level, ktx_uint32_t layer, ktx_uint32_t faceSlice, ktx_size_t * pOffset)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_GetImageOffset(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("ktx_uint32_t") int level, @NativeType("ktx_uint32_t") int layer, @NativeType("ktx_uint32_t") int faceSlice, @NativeType("ktx_size_t *") PointerBuffer pOffset) {
        if (CHECKS) {
            check(pOffset, 1);
        }
        return $.Texture1_GetImageOffset(This.address(), level, layer, faceSlice, memAddress(pOffset));
    }

    // --- [ ktxTexture1_IsHDR ] ---

    /** {@code ktx_bool_t ktxTexture1_IsHDR(ktxTexture1 * This)} */
    public static @NativeType("ktx_bool_t") boolean ktxTexture1_IsHDR(@NativeType("ktxTexture1 *") ktxTexture1 This) {
        return $.Texture1_IsHDR(This.address());
    }

    // --- [ ktxTexture1_NeedsTranscoding ] ---

    /** {@code ktx_bool_t ktxTexture1_NeedsTranscoding(ktxTexture1 * This)} */
    public static @NativeType("ktx_bool_t") boolean ktxTexture1_NeedsTranscoding(@NativeType("ktxTexture1 *") ktxTexture1 This) {
        return $.Texture1_NeedsTranscoding(This.address());
    }

    // --- [ ktxTexture1_IsTranscodable ] ---

    /** {@code ktx_bool_t ktxTexture1_IsTranscodable(ktxTexture1 * This)} */
    public static @NativeType("ktx_bool_t") boolean ktxTexture1_IsTranscodable(@NativeType("ktxTexture1 *") ktxTexture1 This) {
        return $.Texture1_IsTranscodable(This.address());
    }

    // --- [ ktxTexture1_GetDataSizeUncompressed ] ---

    /** {@code ktx_size_t ktxTexture1_GetDataSizeUncompressed(ktxTexture1 * This)} */
    public static @NativeType("ktx_size_t") long ktxTexture1_GetDataSizeUncompressed(@NativeType("ktxTexture1 *") ktxTexture1 This) {
        return $.Texture1_GetDataSizeUncompressed(This.address());
    }

    // --- [ ktxTexture1_GetImageSize ] ---

    /** {@code ktx_size_t ktxTexture1_GetImageSize(ktxTexture1 * This, ktx_uint32_t level)} */
    public static @NativeType("ktx_size_t") long ktxTexture1_GetImageSize(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("ktx_uint32_t") int level) {
        return $.Texture1_GetImageSize(This.address(), level);
    }

    // --- [ ktxTexture1_SetRgbaAstcMapping ] ---

    /** {@code void ktxTexture1_SetRgbaAstcMapping(ktxTexture1 * This, ktx_rgba_astc_mapping_e mapping)} */
    public static void ktxTexture1_SetRgbaAstcMapping(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("ktx_rgba_astc_mapping_e") int mapping) {
        $.Texture1_SetRgbaAstcMapping(This.address(), mapping);
    }

    // --- [ ktxTexture1_GetRgbaAstcMapping ] ---

    /** {@code ktx_rgba_astc_mapping_e ktxTexture1_GetRgbaAstcMapping(ktxTexture1 * This)} */
    public static @NativeType("ktx_rgba_astc_mapping_e") int ktxTexture1_GetRgbaAstcMapping(@NativeType("ktxTexture1 *") ktxTexture1 This) {
        return $.Texture1_GetRgbaAstcMapping(This.address());
    }

    // --- [ ktxTexture1_LoadImageData ] ---

    /** {@code KTX_error_code ktxTexture1_LoadImageData(ktxTexture1 * This, ktx_uint8_t * pBuffer, ktx_size_t bufSize)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_LoadImageData(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("ktx_uint8_t *") ByteBuffer pBuffer) {
        return $.Texture1_LoadImageData(This.address(), memAddress(pBuffer), (long)pBuffer.remaining());
    }

    // --- [ ktxTexture1_WriteToNamedFile ] ---

    /** {@code KTX_error_code ktxTexture1_WriteToNamedFile(ktxTexture1 * This, char const * const dstname)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_WriteToNamedFile(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("char const * const") ByteBuffer dstname) {
        if (CHECKS) {
            checkNT1(dstname);
        }
        return $.Texture1_WriteToNamedFile(This.address(), memAddress(dstname));
    }

    /** {@code KTX_error_code ktxTexture1_WriteToNamedFile(ktxTexture1 * This, char const * const dstname)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_WriteToNamedFile(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("char const * const") CharSequence dstname) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(dstname, true);
            var dstnameEncoded = stack.getPointerAddress();
            return $.Texture1_WriteToNamedFile(This.address(), dstnameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxTexture1_WriteToMemory ] ---

    /** {@code KTX_error_code ktxTexture1_WriteToMemory(ktxTexture1 * This, ktx_uint8_t ** bytes, ktx_size_t * size)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_WriteToMemory(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("ktx_uint8_t **") PointerBuffer bytes, @NativeType("ktx_size_t *") PointerBuffer size) {
        if (CHECKS) {
            check(bytes, 1);
            check(size, 1);
        }
        return $.Texture1_WriteToMemory(This.address(), memAddress(bytes), memAddress(size));
    }

    // --- [ ktxTexture1_WriteToStream ] ---

    /** {@code KTX_error_code ktxTexture1_WriteToStream(ktxTexture1 * This, struct ktxStream * dststr)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_WriteToStream(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("struct ktxStream *") ktxStream dststr) {
        return $.Texture1_WriteToStream(This.address(), dststr.address());
    }

    // --- [ ktxTexture1_WriteKTX2ToNamedFile ] ---

    /** {@code KTX_error_code ktxTexture1_WriteKTX2ToNamedFile(ktxTexture1 * This, char const * const dstname)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_WriteKTX2ToNamedFile(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("char const * const") ByteBuffer dstname) {
        if (CHECKS) {
            checkNT1(dstname);
        }
        return $.Texture1_WriteKTX2ToNamedFile(This.address(), memAddress(dstname));
    }

    /** {@code KTX_error_code ktxTexture1_WriteKTX2ToNamedFile(ktxTexture1 * This, char const * const dstname)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_WriteKTX2ToNamedFile(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("char const * const") CharSequence dstname) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(dstname, true);
            var dstnameEncoded = stack.getPointerAddress();
            return $.Texture1_WriteKTX2ToNamedFile(This.address(), dstnameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxTexture1_WriteKTX2ToMemory ] ---

    /** {@code KTX_error_code ktxTexture1_WriteKTX2ToMemory(ktxTexture1 * This, ktx_uint8_t ** bytes, ktx_size_t * size)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_WriteKTX2ToMemory(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("ktx_uint8_t **") PointerBuffer bytes, @NativeType("ktx_size_t *") PointerBuffer size) {
        if (CHECKS) {
            check(bytes, 1);
            check(size, 1);
        }
        return $.Texture1_WriteKTX2ToMemory(This.address(), memAddress(bytes), memAddress(size));
    }

    // --- [ ktxTexture1_WriteKTX2ToStream ] ---

    /** {@code KTX_error_code ktxTexture1_WriteKTX2ToStream(ktxTexture1 * This, struct ktxStream * dststr)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_WriteKTX2ToStream(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("struct ktxStream *") ktxStream dststr) {
        return $.Texture1_WriteKTX2ToStream(This.address(), dststr.address());
    }

    // --- [ ktxTexture2_Create ] ---

    /** {@code KTX_error_code ktxTexture2_Create(ktxTextureCreateInfo const * const createInfo, ktxTextureCreateStorageEnum storageAllocation, ktxTexture2 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_Create(@NativeType("ktxTextureCreateInfo const * const") ktxTextureCreateInfo createInfo, @NativeType("ktxTextureCreateStorageEnum") int storageAllocation, @NativeType("ktxTexture2 **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        return $.Texture2_Create(createInfo.address(), storageAllocation, memAddress(newTex));
    }

    // --- [ ktxTexture2_CreateCopy ] ---

    /** {@code KTX_error_code ktxTexture2_CreateCopy(ktxTexture2 * orig, ktxTexture2 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_CreateCopy(@NativeType("ktxTexture2 *") ktxTexture2 orig, @NativeType("ktxTexture2 **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        return $.Texture2_CreateCopy(orig.address(), memAddress(newTex));
    }

    // --- [ ktxTexture2_CreateFromNamedFile ] ---

    /** {@code KTX_error_code ktxTexture2_CreateFromNamedFile(char const * const filename, ktxTextureCreateFlags createFlags, ktxTexture2 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_CreateFromNamedFile(@NativeType("char const * const") ByteBuffer filename, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture2 **") PointerBuffer newTex) {
        if (CHECKS) {
            checkNT1(filename);
            check(newTex, 1);
        }
        return $.Texture2_CreateFromNamedFile(memAddress(filename), createFlags, memAddress(newTex));
    }

    /** {@code KTX_error_code ktxTexture2_CreateFromNamedFile(char const * const filename, ktxTextureCreateFlags createFlags, ktxTexture2 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_CreateFromNamedFile(@NativeType("char const * const") CharSequence filename, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture2 **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.Texture2_CreateFromNamedFile(filenameEncoded, createFlags, memAddress(newTex));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxTexture2_CreateFromMemory ] ---

    /** {@code KTX_error_code ktxTexture2_CreateFromMemory(ktx_uint8_t const * bytes, ktx_size_t size, ktxTextureCreateFlags createFlags, ktxTexture2 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_CreateFromMemory(@NativeType("ktx_uint8_t const *") ByteBuffer bytes, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture2 **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        return $.Texture2_CreateFromMemory(memAddress(bytes), (long)bytes.remaining(), createFlags, memAddress(newTex));
    }

    // --- [ ktxTexture2_CreateFromStream ] ---

    /** {@code KTX_error_code ktxTexture2_CreateFromStream(struct ktxStream * stream, ktxTextureCreateFlags createFlags, ktxTexture2 ** newTex)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_CreateFromStream(@NativeType("struct ktxStream *") ktxStream stream, @NativeType("ktxTextureCreateFlags") int createFlags, @NativeType("ktxTexture2 **") PointerBuffer newTex) {
        if (CHECKS) {
            check(newTex, 1);
        }
        return $.Texture2_CreateFromStream(stream.address(), createFlags, memAddress(newTex));
    }

    // --- [ ktxTexture2_Destroy ] ---

    /** {@code void ktxTexture2_Destroy(ktxTexture2 * This)} */
    public static void ktxTexture2_Destroy(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        $.Texture2_Destroy(This.address());
    }

    // --- [ ktxTexture2_CompressBasis ] ---

    /** {@code KTX_error_code ktxTexture2_CompressBasis(ktxTexture2 * This, ktx_uint32_t quality)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_CompressBasis(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint32_t") int quality) {
        return $.Texture2_CompressBasis(This.address(), quality);
    }

    // --- [ ktxTexture2_DeflateZstd ] ---

    /** {@code KTX_error_code ktxTexture2_DeflateZstd(ktxTexture2 * This, ktx_uint32_t level)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_DeflateZstd(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint32_t") int level) {
        return $.Texture2_DeflateZstd(This.address(), level);
    }

    // --- [ ktxTexture2_DeflateZLIB ] ---

    /** {@code KTX_error_code ktxTexture2_DeflateZLIB(ktxTexture2 * This, ktx_uint32_t level)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_DeflateZLIB(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint32_t") int level) {
        return $.Texture2_DeflateZLIB(This.address(), level);
    }

    // --- [ ktxTexture2_GetComponentInfo ] ---

    /** {@code void ktxTexture2_GetComponentInfo(ktxTexture2 * This, ktx_uint32_t * numComponents, ktx_uint32_t * componentByteLength)} */
    public static void ktxTexture2_GetComponentInfo(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint32_t *") IntBuffer numComponents, @NativeType("ktx_uint32_t *") IntBuffer componentByteLength) {
        if (CHECKS) {
            check(numComponents, 1);
            check(componentByteLength, 1);
        }
        $.Texture2_GetComponentInfo(This.address(), memAddress(numComponents), memAddress(componentByteLength));
    }

    // --- [ ktxTexture2_GetImageOffset ] ---

    /** {@code KTX_error_code ktxTexture2_GetImageOffset(ktxTexture2 * This, ktx_uint32_t level, ktx_uint32_t layer, ktx_uint32_t faceSlice, ktx_size_t * pOffset)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_GetImageOffset(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint32_t") int level, @NativeType("ktx_uint32_t") int layer, @NativeType("ktx_uint32_t") int faceSlice, @NativeType("ktx_size_t *") PointerBuffer pOffset) {
        if (CHECKS) {
            check(pOffset, 1);
        }
        return $.Texture2_GetImageOffset(This.address(), level, layer, faceSlice, memAddress(pOffset));
    }

    // --- [ ktxTexture2_GetNumComponents ] ---

    /** {@code ktx_uint32_t ktxTexture2_GetNumComponents(ktxTexture2 * This)} */
    public static @NativeType("ktx_uint32_t") int ktxTexture2_GetNumComponents(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_GetNumComponents(This.address());
    }

    // --- [ ktxTexture2_GetTransferFunction_e ] ---

    /** {@code khr_df_transfer_e ktxTexture2_GetTransferFunction_e(ktxTexture2 * This)} */
    public static @NativeType("khr_df_transfer_e") int ktxTexture2_GetTransferFunction_e(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_GetTransferFunction_e(This.address());
    }

    // --- [ ktxTexture2_GetOETF_e ] ---

    /** {@code khr_df_transfer_e ktxTexture2_GetOETF_e(ktxTexture2 * This)} */
    public static @NativeType("khr_df_transfer_e") int ktxTexture2_GetOETF_e(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_GetOETF_e(This.address());
    }

    // --- [ ktxTexture2_GetOETF ] ---

    /** {@code ktx_uint32_t ktxTexture2_GetOETF(ktxTexture2 * This)} */
    public static @NativeType("ktx_uint32_t") int ktxTexture2_GetOETF(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_GetOETF(This.address());
    }

    // --- [ ktxTexture2_GetColorModel_e ] ---

    /** {@code khr_df_model_e ktxTexture2_GetColorModel_e(ktxTexture2 * This)} */
    public static @NativeType("khr_df_model_e") int ktxTexture2_GetColorModel_e(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_GetColorModel_e(This.address());
    }

    // --- [ ktxTexture2_GetPremultipliedAlpha ] ---

    /** {@code ktx_bool_t ktxTexture2_GetPremultipliedAlpha(ktxTexture2 * This)} */
    public static @NativeType("ktx_bool_t") boolean ktxTexture2_GetPremultipliedAlpha(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_GetPremultipliedAlpha(This.address());
    }

    // --- [ ktxTexture2_GetPrimaries_e ] ---

    /** {@code khr_df_primaries_e ktxTexture2_GetPrimaries_e(ktxTexture2 * This)} */
    public static @NativeType("khr_df_primaries_e") int ktxTexture2_GetPrimaries_e(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_GetPrimaries_e(This.address());
    }

    // --- [ ktxTexture2_IsHDR ] ---

    /** {@code ktx_bool_t ktxTexture2_IsHDR(ktxTexture2 * This)} */
    public static @NativeType("ktx_bool_t") boolean ktxTexture2_IsHDR(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_IsHDR(This.address());
    }

    // --- [ ktxTexture2_NeedsTranscoding ] ---

    /** {@code ktx_bool_t ktxTexture2_NeedsTranscoding(ktxTexture2 * This)} */
    public static @NativeType("ktx_bool_t") boolean ktxTexture2_NeedsTranscoding(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_NeedsTranscoding(This.address());
    }

    // --- [ ktxTexture2_IsTranscodable ] ---

    /** {@code ktx_bool_t ktxTexture2_IsTranscodable(ktxTexture2 * This)} */
    public static @NativeType("ktx_bool_t") boolean ktxTexture2_IsTranscodable(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_IsTranscodable(This.address());
    }

    // --- [ ktxTexture2_GetDataSizeUncompressed ] ---

    /** {@code ktx_size_t ktxTexture2_GetDataSizeUncompressed(ktxTexture2 * This)} */
    public static @NativeType("ktx_size_t") long ktxTexture2_GetDataSizeUncompressed(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_GetDataSizeUncompressed(This.address());
    }

    // --- [ ktxTexture2_GetImageSize ] ---

    /** {@code ktx_size_t ktxTexture2_GetImageSize(ktxTexture2 * This, ktx_uint32_t level)} */
    public static @NativeType("ktx_size_t") long ktxTexture2_GetImageSize(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint32_t") int level) {
        return $.Texture2_GetImageSize(This.address(), level);
    }

    // --- [ ktxTexture2_SetTransferFunction ] ---

    /** {@code KTX_error_code ktxTexture2_SetTransferFunction(ktxTexture2 * This, khr_df_transfer_e tf)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_SetTransferFunction(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("khr_df_transfer_e") int tf) {
        return $.Texture2_SetTransferFunction(This.address(), tf);
    }

    // --- [ ktxTexture2_SetOETF ] ---

    /** {@code KTX_error_code ktxTexture2_SetOETF(ktxTexture2 * This, khr_df_transfer_e oetf)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_SetOETF(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("khr_df_transfer_e") int oetf) {
        return $.Texture2_SetOETF(This.address(), oetf);
    }

    // --- [ ktxTexture2_SetPrimaries ] ---

    /** {@code KTX_error_code ktxTexture2_SetPrimaries(ktxTexture2 * This, khr_df_primaries_e primaries)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_SetPrimaries(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("khr_df_primaries_e") int primaries) {
        return $.Texture2_SetPrimaries(This.address(), primaries);
    }

    // --- [ ktxTexture2_LoadImageData ] ---

    /** {@code KTX_error_code ktxTexture2_LoadImageData(ktxTexture2 * This, ktx_uint8_t * pBuffer, ktx_size_t bufSize)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_LoadImageData(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint8_t *") ByteBuffer pBuffer) {
        return $.Texture2_LoadImageData(This.address(), memAddress(pBuffer), (long)pBuffer.remaining());
    }

    // --- [ ktxTexture2_LoadDeflatedImageData ] ---

    /** {@code KTX_error_code ktxTexture2_LoadDeflatedImageData(ktxTexture2 * This, ktx_uint8_t * pBuffer, ktx_size_t bufSize)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_LoadDeflatedImageData(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint8_t *") ByteBuffer pBuffer) {
        return $.Texture2_LoadDeflatedImageData(This.address(), memAddress(pBuffer), (long)pBuffer.remaining());
    }

    // --- [ ktxTexture2_WriteToNamedFile ] ---

    /** {@code KTX_error_code ktxTexture2_WriteToNamedFile(ktxTexture2 * This, char const * const dstname)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_WriteToNamedFile(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("char const * const") ByteBuffer dstname) {
        if (CHECKS) {
            checkNT1(dstname);
        }
        return $.Texture2_WriteToNamedFile(This.address(), memAddress(dstname));
    }

    /** {@code KTX_error_code ktxTexture2_WriteToNamedFile(ktxTexture2 * This, char const * const dstname)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_WriteToNamedFile(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("char const * const") CharSequence dstname) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(dstname, true);
            var dstnameEncoded = stack.getPointerAddress();
            return $.Texture2_WriteToNamedFile(This.address(), dstnameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxTexture2_WriteToMemory ] ---

    /** {@code KTX_error_code ktxTexture2_WriteToMemory(ktxTexture2 * This, ktx_uint8_t ** bytes, ktx_size_t * size)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_WriteToMemory(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint8_t **") PointerBuffer bytes, @NativeType("ktx_size_t *") PointerBuffer size) {
        if (CHECKS) {
            check(bytes, 1);
            check(size, 1);
        }
        return $.Texture2_WriteToMemory(This.address(), memAddress(bytes), memAddress(size));
    }

    // --- [ ktxTexture2_WriteToStream ] ---

    /** {@code KTX_error_code ktxTexture2_WriteToStream(ktxTexture2 * This, struct ktxStream * dststr)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_WriteToStream(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("struct ktxStream *") ktxStream dststr) {
        return $.Texture2_WriteToStream(This.address(), dststr.address());
    }

    // --- [ ktxTexture2_CompressAstcEx ] ---

    /** {@code KTX_error_code ktxTexture2_CompressAstcEx(ktxTexture2 * This, ktxAstcParams * params)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_CompressAstcEx(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktxAstcParams *") ktxAstcParams params) {
        return $.Texture2_CompressAstcEx(This.address(), params.address());
    }

    // --- [ ktxTexture2_DecodeAstc ] ---

    /** {@code KTX_error_code ktxTexture2_DecodeAstc(ktxTexture2 * This)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_DecodeAstc(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_DecodeAstc(This.address());
    }

    // --- [ ktxTexture2_CompressAstc ] ---

    /** {@code KTX_error_code ktxTexture2_CompressAstc(ktxTexture2 * This, ktx_uint32_t quality)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_CompressAstc(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_uint32_t") int quality) {
        return $.Texture2_CompressAstc(This.address(), quality);
    }

    // --- [ ktxTexture2_CompressBasisEx ] ---

    /** {@code KTX_error_code ktxTexture2_CompressBasisEx(ktxTexture2 * This, ktxBasisParams * params)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_CompressBasisEx(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktxBasisParams *") ktxBasisParams params) {
        return $.Texture2_CompressBasisEx(This.address(), params.address());
    }

    // --- [ ktxTexture2_TranscodeBasis ] ---

    /** {@code KTX_error_code ktxTexture2_TranscodeBasis(ktxTexture2 * This, ktx_transcode_fmt_e fmt, ktx_transcode_flags transcodeFlags)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_TranscodeBasis(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktx_transcode_fmt_e") int fmt, @NativeType("ktx_transcode_flags") int transcodeFlags) {
        return $.Texture2_TranscodeBasis(This.address(), fmt, transcodeFlags);
    }

    // --- [ ktxErrorString ] ---

    /** {@code char const * ktxErrorString(KTX_error_code error)} */
    public static @Nullable @NativeType("char const *") String ktxErrorString(@NativeType("KTX_error_code") int error) {
        var __result = $.ErrorString(error);
        return memASCIISafe(__result);
    }

    // --- [ ktxSupercompressionSchemeString ] ---

    /** {@code char const * ktxSupercompressionSchemeString(ktxSupercmpScheme scheme)} */
    public static @Nullable @NativeType("char const *") String ktxSupercompressionSchemeString(@NativeType("ktxSupercmpScheme") int scheme) {
        var __result = $.SupercompressionSchemeString(scheme);
        return memASCIISafe(__result);
    }

    // --- [ ktxTranscodeFormatString ] ---

    /** {@code char const * ktxTranscodeFormatString(ktx_transcode_fmt_e format)} */
    public static @Nullable @NativeType("char const *") String ktxTranscodeFormatString(@NativeType("ktx_transcode_fmt_e") int format) {
        var __result = $.TranscodeFormatString(format);
        return memASCIISafe(__result);
    }

    // --- [ ktxHashList_Create ] ---

    /** {@code KTX_error_code ktxHashList_Create(ktxHashList** ppHl)} */
    public static @NativeType("KTX_error_code") int ktxHashList_Create(@NativeType("ktxHashList**") PointerBuffer ppHl) {
        if (CHECKS) {
            check(ppHl, 1);
        }
        return $.HashList_Create(memAddress(ppHl));
    }

    // --- [ ktxHashList_CreateCopy ] ---

    /** {@code KTX_error_code ktxHashList_CreateCopy(ktxHashList** ppHl, ktxHashList orig)} */
    public static @NativeType("KTX_error_code") int ktxHashList_CreateCopy(@NativeType("ktxHashList**") PointerBuffer ppHl, @NativeType("ktxHashList") long orig) {
        if (CHECKS) {
            check(ppHl, 1);
        }
        return $.HashList_CreateCopy(memAddress(ppHl), orig);
    }

    // --- [ ktxHashList_Construct ] ---

    /** {@code void ktxHashList_Construct(ktxHashList* pHl)} */
    public static void ktxHashList_Construct(@NativeType("ktxHashList*") long pHl) {
        $.HashList_Construct(pHl);
    }

    // --- [ ktxHashList_ConstructCopy ] ---

    /** {@code void ktxHashList_ConstructCopy(ktxHashList* pHl, ktxHashList orig)} */
    public static void ktxHashList_ConstructCopy(@NativeType("ktxHashList*") long pHl, @NativeType("ktxHashList") long orig) {
        $.HashList_ConstructCopy(pHl, orig);
    }

    // --- [ ktxHashList_Destroy ] ---

    /** {@code void ktxHashList_Destroy(ktxHashList* head)} */
    public static void ktxHashList_Destroy(@NativeType("ktxHashList*") long head) {
        $.HashList_Destroy(head);
    }

    // --- [ ktxHashList_Destruct ] ---

    /** {@code void ktxHashList_Destruct(ktxHashList* head)} */
    public static void ktxHashList_Destruct(@NativeType("ktxHashList*") long head) {
        $.HashList_Destruct(head);
    }

    // --- [ ktxHashList_AddKVPair ] ---

    /** {@code KTX_error_code ktxHashList_AddKVPair(ktxHashList* pHead, char const * key, unsigned int valueLen, void const * value)} */
    public static @NativeType("KTX_error_code") int ktxHashList_AddKVPair(@NativeType("ktxHashList*") long pHead, @NativeType("char const *") ByteBuffer key, @NativeType("void const *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(key);
        }
        return $.HashList_AddKVPair(pHead, memAddress(key), value.remaining(), memAddress(value));
    }

    /** {@code KTX_error_code ktxHashList_AddKVPair(ktxHashList* pHead, char const * key, unsigned int valueLen, void const * value)} */
    public static @NativeType("KTX_error_code") int ktxHashList_AddKVPair(@NativeType("ktxHashList*") long pHead, @NativeType("char const *") CharSequence key, @NativeType("void const *") ByteBuffer value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(key, true);
            var keyEncoded = stack.getPointerAddress();
            return $.HashList_AddKVPair(pHead, keyEncoded, value.remaining(), memAddress(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxHashList_DeleteEntry ] ---

    /** {@code KTX_error_code ktxHashList_DeleteEntry(ktxHashList* pHead, ktxHashListEntry * pEntry)} */
    public static @NativeType("KTX_error_code") int ktxHashList_DeleteEntry(@NativeType("ktxHashList*") long pHead, @NativeType("ktxHashListEntry *") long pEntry) {
        return $.HashList_DeleteEntry(pHead, pEntry);
    }

    // --- [ ktxHashList_DeleteKVPair ] ---

    /** {@code KTX_error_code ktxHashList_DeleteKVPair(ktxHashList* pHead, char const * key)} */
    public static @NativeType("KTX_error_code") int ktxHashList_DeleteKVPair(@NativeType("ktxHashList*") long pHead, @NativeType("char const *") ByteBuffer key) {
        if (CHECKS) {
            checkNT1(key);
        }
        return $.HashList_DeleteKVPair(pHead, memAddress(key));
    }

    /** {@code KTX_error_code ktxHashList_DeleteKVPair(ktxHashList* pHead, char const * key)} */
    public static @NativeType("KTX_error_code") int ktxHashList_DeleteKVPair(@NativeType("ktxHashList*") long pHead, @NativeType("char const *") CharSequence key) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(key, true);
            var keyEncoded = stack.getPointerAddress();
            return $.HashList_DeleteKVPair(pHead, keyEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxHashList_FindEntry ] ---

    /** {@code KTX_error_code ktxHashList_FindEntry(ktxHashList* pHead, char const * key, ktxHashListEntry ** ppEntry)} */
    public static @NativeType("KTX_error_code") int ktxHashList_FindEntry(@NativeType("ktxHashList*") long pHead, @NativeType("char const *") ByteBuffer key, @NativeType("ktxHashListEntry **") PointerBuffer ppEntry) {
        if (CHECKS) {
            checkNT1(key);
            check(ppEntry, 1);
        }
        return $.HashList_FindEntry(pHead, memAddress(key), memAddress(ppEntry));
    }

    /** {@code KTX_error_code ktxHashList_FindEntry(ktxHashList* pHead, char const * key, ktxHashListEntry ** ppEntry)} */
    public static @NativeType("KTX_error_code") int ktxHashList_FindEntry(@NativeType("ktxHashList*") long pHead, @NativeType("char const *") CharSequence key, @NativeType("ktxHashListEntry **") PointerBuffer ppEntry) {
        if (CHECKS) {
            check(ppEntry, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(key, true);
            var keyEncoded = stack.getPointerAddress();
            return $.HashList_FindEntry(pHead, keyEncoded, memAddress(ppEntry));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxHashList_FindValue ] ---

    /** {@code KTX_error_code ktxHashList_FindValue(ktxHashList* pHead, char const * key, unsigned int * pValueLen, void ** pValue)} */
    public static @NativeType("KTX_error_code") int ktxHashList_FindValue(@NativeType("ktxHashList*") long pHead, @NativeType("char const *") ByteBuffer key, @NativeType("unsigned int *") IntBuffer pValueLen, @NativeType("void **") PointerBuffer pValue) {
        if (CHECKS) {
            checkNT1(key);
            check(pValueLen, 1);
            check(pValue, 1);
        }
        return $.HashList_FindValue(pHead, memAddress(key), memAddress(pValueLen), memAddress(pValue));
    }

    /** {@code KTX_error_code ktxHashList_FindValue(ktxHashList* pHead, char const * key, unsigned int * pValueLen, void ** pValue)} */
    public static @NativeType("KTX_error_code") int ktxHashList_FindValue(@NativeType("ktxHashList*") long pHead, @NativeType("char const *") CharSequence key, @NativeType("unsigned int *") IntBuffer pValueLen, @NativeType("void **") PointerBuffer pValue) {
        if (CHECKS) {
            check(pValueLen, 1);
            check(pValue, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(key, true);
            var keyEncoded = stack.getPointerAddress();
            return $.HashList_FindValue(pHead, keyEncoded, memAddress(pValueLen), memAddress(pValue));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxHashList_Next ] ---

    /** {@code ktxHashListEntry * ktxHashList_Next(ktxHashListEntry * entry)} */
    public static @NativeType("ktxHashListEntry *") long ktxHashList_Next(@NativeType("ktxHashListEntry *") long entry) {
        return $.HashList_Next(entry);
    }

    // --- [ ktxHashList_Sort ] ---

    /** {@code KTX_error_code ktxHashList_Sort(ktxHashList* pHead)} */
    public static @NativeType("KTX_error_code") int ktxHashList_Sort(@NativeType("ktxHashList*") long pHead) {
        return $.HashList_Sort(pHead);
    }

    // --- [ ktxHashList_Serialize ] ---

    /** {@code KTX_error_code ktxHashList_Serialize(ktxHashList* pHead, unsigned int * kvdLen, unsigned char ** kvd)} */
    public static @NativeType("KTX_error_code") int ktxHashList_Serialize(@NativeType("ktxHashList*") long pHead, @NativeType("unsigned int *") IntBuffer kvdLen, @NativeType("unsigned char **") PointerBuffer kvd) {
        if (CHECKS) {
            check(kvdLen, 1);
            check(kvd, 1);
        }
        return $.HashList_Serialize(pHead, memAddress(kvdLen), memAddress(kvd));
    }

    // --- [ ktxHashList_Deserialize ] ---

    /** {@code KTX_error_code ktxHashList_Deserialize(ktxHashList* pHead, unsigned int kvdLen, void * kvd)} */
    public static @NativeType("KTX_error_code") int ktxHashList_Deserialize(@NativeType("ktxHashList*") long pHead, @NativeType("void *") ByteBuffer kvd) {
        return $.HashList_Deserialize(pHead, kvd.remaining(), memAddress(kvd));
    }

    // --- [ ktxHashListEntry_GetKey ] ---

    /** {@code KTX_error_code ktxHashListEntry_GetKey(ktxHashListEntry * This, unsigned int * pKeyLen, char ** ppKey)} */
    public static @NativeType("KTX_error_code") int ktxHashListEntry_GetKey(@NativeType("ktxHashListEntry *") long This, @NativeType("unsigned int *") IntBuffer pKeyLen, @NativeType("char **") PointerBuffer ppKey) {
        if (CHECKS) {
            check(pKeyLen, 1);
            check(ppKey, 1);
        }
        return $.HashListEntry_GetKey(This, memAddress(pKeyLen), memAddress(ppKey));
    }

    // --- [ ktxHashListEntry_GetValue ] ---

    /** {@code KTX_error_code ktxHashListEntry_GetValue(ktxHashListEntry * This, unsigned int * pValueLen, void ** ppValue)} */
    public static @NativeType("KTX_error_code") int ktxHashListEntry_GetValue(@NativeType("ktxHashListEntry *") long This, @NativeType("unsigned int *") IntBuffer pValueLen, @NativeType("void **") PointerBuffer ppValue) {
        if (CHECKS) {
            check(pValueLen, 1);
            check(ppValue, 1);
        }
        return $.HashListEntry_GetValue(This, memAddress(pValueLen), memAddress(ppValue));
    }

    // --- [ ktxPrintInfoForNamedFile ] ---

    /** {@code KTX_error_code ktxPrintInfoForNamedFile(char const * const filename)} */
    public static @NativeType("KTX_error_code") int ktxPrintInfoForNamedFile(@NativeType("char const * const") ByteBuffer filename) {
        if (CHECKS) {
            checkNT1(filename);
        }
        return $.PrintInfoForNamedFile(memAddress(filename));
    }

    /** {@code KTX_error_code ktxPrintInfoForNamedFile(char const * const filename)} */
    public static @NativeType("KTX_error_code") int ktxPrintInfoForNamedFile(@NativeType("char const * const") CharSequence filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.PrintInfoForNamedFile(filenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxPrintInfoForMemory ] ---

    /** {@code KTX_error_code ktxPrintInfoForMemory(ktx_uint8_t const * bytes, ktx_size_t size)} */
    public static @NativeType("KTX_error_code") int ktxPrintInfoForMemory(@NativeType("ktx_uint8_t const *") ByteBuffer bytes) {
        return $.PrintInfoForMemory(memAddress(bytes), (long)bytes.remaining());
    }

    // --- [ ktxPrintKTX1InfoTextForStream ] ---

    /** {@code KTX_error_code ktxPrintKTX1InfoTextForStream(struct ktxStream * stream)} */
    public static @NativeType("KTX_error_code") int ktxPrintKTX1InfoTextForStream(@NativeType("struct ktxStream *") ktxStream stream) {
        return $.PrintKTX1InfoTextForStream(stream.address());
    }

    // --- [ ktxPrintKTX2InfoTextForMemory ] ---

    /** {@code KTX_error_code ktxPrintKTX2InfoTextForMemory(ktx_uint8_t const * bytes, ktx_size_t size)} */
    public static @NativeType("KTX_error_code") int ktxPrintKTX2InfoTextForMemory(@NativeType("ktx_uint8_t const *") ByteBuffer bytes) {
        return $.PrintKTX2InfoTextForMemory(memAddress(bytes), (long)bytes.remaining());
    }

    // --- [ ktxPrintKTX2InfoTextForNamedFile ] ---

    /** {@code KTX_error_code ktxPrintKTX2InfoTextForNamedFile(char const * const filename)} */
    public static @NativeType("KTX_error_code") int ktxPrintKTX2InfoTextForNamedFile(@NativeType("char const * const") ByteBuffer filename) {
        if (CHECKS) {
            checkNT1(filename);
        }
        return $.PrintKTX2InfoTextForNamedFile(memAddress(filename));
    }

    /** {@code KTX_error_code ktxPrintKTX2InfoTextForNamedFile(char const * const filename)} */
    public static @NativeType("KTX_error_code") int ktxPrintKTX2InfoTextForNamedFile(@NativeType("char const * const") CharSequence filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.PrintKTX2InfoTextForNamedFile(filenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxPrintKTX2InfoTextForStream ] ---

    /** {@code KTX_error_code ktxPrintKTX2InfoTextForStream(struct ktxStream * stream)} */
    public static @NativeType("KTX_error_code") int ktxPrintKTX2InfoTextForStream(@NativeType("struct ktxStream *") ktxStream stream) {
        return $.PrintKTX2InfoTextForStream(stream.address());
    }

    // --- [ ktxPrintKTX2InfoJSONForMemory ] ---

    /** {@code KTX_error_code ktxPrintKTX2InfoJSONForMemory(ktx_uint8_t const * bytes, ktx_size_t size, ktx_uint32_t base_indent, ktx_uint32_t indent_width, bool minified)} */
    public static @NativeType("KTX_error_code") int ktxPrintKTX2InfoJSONForMemory(@NativeType("ktx_uint8_t const *") ByteBuffer bytes, @NativeType("ktx_uint32_t") int base_indent, @NativeType("ktx_uint32_t") int indent_width, @NativeType("bool") boolean minified) {
        return $.PrintKTX2InfoJSONForMemory(memAddress(bytes), (long)bytes.remaining(), base_indent, indent_width, minified);
    }

    // --- [ ktxPrintKTX2InfoJSONForNamedFile ] ---

    /** {@code KTX_error_code ktxPrintKTX2InfoJSONForNamedFile(char const * const filename, ktx_uint32_t base_indent, ktx_uint32_t indent_width, bool minified)} */
    public static @NativeType("KTX_error_code") int ktxPrintKTX2InfoJSONForNamedFile(@NativeType("char const * const") ByteBuffer filename, @NativeType("ktx_uint32_t") int base_indent, @NativeType("ktx_uint32_t") int indent_width, @NativeType("bool") boolean minified) {
        if (CHECKS) {
            checkNT1(filename);
        }
        return $.PrintKTX2InfoJSONForNamedFile(memAddress(filename), base_indent, indent_width, minified);
    }

    /** {@code KTX_error_code ktxPrintKTX2InfoJSONForNamedFile(char const * const filename, ktx_uint32_t base_indent, ktx_uint32_t indent_width, bool minified)} */
    public static @NativeType("KTX_error_code") int ktxPrintKTX2InfoJSONForNamedFile(@NativeType("char const * const") CharSequence filename, @NativeType("ktx_uint32_t") int base_indent, @NativeType("ktx_uint32_t") int indent_width, @NativeType("bool") boolean minified) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.PrintKTX2InfoJSONForNamedFile(filenameEncoded, base_indent, indent_width, minified);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxPrintKTX2InfoJSONForStream ] ---

    /** {@code KTX_error_code ktxPrintKTX2InfoJSONForStream(struct ktxStream * stream, ktx_uint32_t base_indent, ktx_uint32_t indent_width, bool minified)} */
    public static @NativeType("KTX_error_code") int ktxPrintKTX2InfoJSONForStream(@NativeType("struct ktxStream *") ktxStream stream, @NativeType("ktx_uint32_t") int base_indent, @NativeType("ktx_uint32_t") int indent_width, @NativeType("bool") boolean minified) {
        return $.PrintKTX2InfoJSONForStream(stream.address(), base_indent, indent_width, minified);
    }

    // --- [ ktxDestroy ] ---

    /** {@code void ktxDestroy(ktxTexture * This, void * __functionAddress)} */
    private static void nktxDestroy(long This, long __functionAddress) {
        $.Destroy(MemorySegment.ofAddress(__functionAddress), This);
    }

    /** {@code void ktxDestroy(ktxTexture * This, void * __functionAddress)} */
    private static void ktxDestroy(@NativeType("ktxTexture *") ktxTexture This, @NativeType("void *") long __functionAddress) {
        nktxDestroy(This.address(), __functionAddress);
    }

    // --- [ ktxGetImageOffset ] ---

    /** {@code KTX_error_code ktxGetImageOffset(ktxTexture * This, ktx_uint32_t level, ktx_uint32_t layer, ktx_uint32_t faceSlice, ktx_size_t * pOffset, void * __functionAddress)} */
    private static int nktxGetImageOffset(long This, int level, int layer, int faceSlice, long pOffset, long __functionAddress) {
        return $.GetImageOffset(MemorySegment.ofAddress(__functionAddress), This, level, layer, faceSlice, pOffset);
    }

    /** {@code KTX_error_code ktxGetImageOffset(ktxTexture * This, ktx_uint32_t level, ktx_uint32_t layer, ktx_uint32_t faceSlice, ktx_size_t * pOffset, void * __functionAddress)} */
    private static @NativeType("KTX_error_code") int ktxGetImageOffset(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level, @NativeType("ktx_uint32_t") int layer, @NativeType("ktx_uint32_t") int faceSlice, @NativeType("ktx_size_t *") PointerBuffer pOffset, @NativeType("void *") long __functionAddress) {
        if (CHECKS) {
            check(pOffset, 1);
        }
        return nktxGetImageOffset(This.address(), level, layer, faceSlice, memAddress(pOffset), __functionAddress);
    }

    // --- [ ktxGetDataSizeUncompressed ] ---

    /** {@code ktx_size_t ktxGetDataSizeUncompressed(ktxTexture * This, void * __functionAddress)} */
    private static long nktxGetDataSizeUncompressed(long This, long __functionAddress) {
        return $.GetDataSizeUncompressed(MemorySegment.ofAddress(__functionAddress), This);
    }

    /** {@code ktx_size_t ktxGetDataSizeUncompressed(ktxTexture * This, void * __functionAddress)} */
    private static @NativeType("ktx_size_t") long ktxGetDataSizeUncompressed(@NativeType("ktxTexture *") ktxTexture This, @NativeType("void *") long __functionAddress) {
        return nktxGetDataSizeUncompressed(This.address(), __functionAddress);
    }

    // --- [ ktxGetImageSize ] ---

    /** {@code ktx_size_t ktxGetImageSize(ktxTexture * This, ktx_uint32_t level, void * __functionAddress)} */
    private static long nktxGetImageSize(long This, int level, long __functionAddress) {
        return $.GetImageSize(MemorySegment.ofAddress(__functionAddress), This, level);
    }

    /** {@code ktx_size_t ktxGetImageSize(ktxTexture * This, ktx_uint32_t level, void * __functionAddress)} */
    private static @NativeType("ktx_size_t") long ktxGetImageSize(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level, @NativeType("void *") long __functionAddress) {
        return nktxGetImageSize(This.address(), level, __functionAddress);
    }

    // --- [ ktxGetLevelSize ] ---

    /** {@code ktx_size_t ktxGetLevelSize(ktxTexture * This, ktx_uint32_t level, void * __functionAddress)} */
    private static long nktxGetLevelSize(long This, int level, long __functionAddress) {
        return $.GetLevelSize(MemorySegment.ofAddress(__functionAddress), This, level);
    }

    /** {@code ktx_size_t ktxGetLevelSize(ktxTexture * This, ktx_uint32_t level, void * __functionAddress)} */
    private static @NativeType("ktx_size_t") long ktxGetLevelSize(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level, @NativeType("void *") long __functionAddress) {
        return nktxGetLevelSize(This.address(), level, __functionAddress);
    }

    // --- [ ktxIterateLevels ] ---

    /** {@code KTX_error_code ktxIterateLevels(ktxTexture * This, PFNKTXITERCB iterCb, void * userdata, void * __functionAddress)} */
    private static int nktxIterateLevels(long This, long iterCb, long userdata, long __functionAddress) {
        return $.IterateLevels(MemorySegment.ofAddress(__functionAddress), This, iterCb, userdata);
    }

    /** {@code KTX_error_code ktxIterateLevels(ktxTexture * This, PFNKTXITERCB iterCb, void * userdata, void * __functionAddress)} */
    private static @NativeType("KTX_error_code") int ktxIterateLevels(@NativeType("ktxTexture *") ktxTexture This, PFNKTXITERCB iterCb, @NativeType("void *") long userdata, @NativeType("void *") long __functionAddress) {
        return nktxIterateLevels(This.address(), iterCb.address(), userdata, __functionAddress);
    }

    // --- [ ktxIterateLoadLevelFaces ] ---

    /** {@code KTX_error_code ktxIterateLoadLevelFaces(ktxTexture * This, PFNKTXITERCB iterCb, void * userdata, void * __functionAddress)} */
    private static int nktxIterateLoadLevelFaces(long This, long iterCb, long userdata, long __functionAddress) {
        return $.IterateLoadLevelFaces(MemorySegment.ofAddress(__functionAddress), This, iterCb, userdata);
    }

    /** {@code KTX_error_code ktxIterateLoadLevelFaces(ktxTexture * This, PFNKTXITERCB iterCb, void * userdata, void * __functionAddress)} */
    private static @NativeType("KTX_error_code") int ktxIterateLoadLevelFaces(@NativeType("ktxTexture *") ktxTexture This, PFNKTXITERCB iterCb, @NativeType("void *") long userdata, @NativeType("void *") long __functionAddress) {
        return nktxIterateLoadLevelFaces(This.address(), iterCb.address(), userdata, __functionAddress);
    }

    // --- [ ktxLoadImageData ] ---

    /** {@code KTX_error_code ktxLoadImageData(ktxTexture * This, ktx_uint8_t * pBuffer, ktx_size_t bufSize, void * __functionAddress)} */
    private static int nktxLoadImageData(long This, long pBuffer, long bufSize, long __functionAddress) {
        return $.LoadImageData(MemorySegment.ofAddress(__functionAddress), This, pBuffer, bufSize);
    }

    /** {@code KTX_error_code ktxLoadImageData(ktxTexture * This, ktx_uint8_t * pBuffer, ktx_size_t bufSize, void * __functionAddress)} */
    private static @NativeType("KTX_error_code") int ktxLoadImageData(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint8_t *") ByteBuffer pBuffer, @NativeType("void *") long __functionAddress) {
        return nktxLoadImageData(This.address(), memAddress(pBuffer), pBuffer.remaining(), __functionAddress);
    }

    // --- [ ktxNeedsTranscoding ] ---

    /** {@code ktx_bool_t ktxNeedsTranscoding(ktxTexture * This, void * __functionAddress)} */
    private static boolean nktxNeedsTranscoding(long This, long __functionAddress) {
        return $.NeedsTranscoding(MemorySegment.ofAddress(__functionAddress), This);
    }

    /** {@code ktx_bool_t ktxNeedsTranscoding(ktxTexture * This, void * __functionAddress)} */
    private static @NativeType("ktx_bool_t") boolean ktxNeedsTranscoding(@NativeType("ktxTexture *") ktxTexture This, @NativeType("void *") long __functionAddress) {
        return nktxNeedsTranscoding(This.address(), __functionAddress);
    }

    // --- [ ktxSetImageFromMemory ] ---

    /** {@code KTX_error_code ktxSetImageFromMemory(ktxTexture * This, ktx_uint32_t level, ktx_uint32_t layer, ktx_uint32_t faceSlice, ktx_uint8_t const * src, ktx_size_t srcSize, void * __functionAddress)} */
    private static int nktxSetImageFromMemory(long This, int level, int layer, int faceSlice, long src, long srcSize, long __functionAddress) {
        return $.SetImageFromMemory(MemorySegment.ofAddress(__functionAddress), This, level, layer, faceSlice, src, srcSize);
    }

    /** {@code KTX_error_code ktxSetImageFromMemory(ktxTexture * This, ktx_uint32_t level, ktx_uint32_t layer, ktx_uint32_t faceSlice, ktx_uint8_t const * src, ktx_size_t srcSize, void * __functionAddress)} */
    private static @NativeType("KTX_error_code") int ktxSetImageFromMemory(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level, @NativeType("ktx_uint32_t") int layer, @NativeType("ktx_uint32_t") int faceSlice, @NativeType("ktx_uint8_t const *") ByteBuffer src, @NativeType("void *") long __functionAddress) {
        return nktxSetImageFromMemory(This.address(), level, layer, faceSlice, memAddress(src), src.remaining(), __functionAddress);
    }

    // --- [ ktxWriteToNamedFile ] ---

    /** {@code KTX_error_code ktxWriteToNamedFile(ktxTexture * This, char const * const dstname, void * __functionAddress)} */
    private static int nktxWriteToNamedFile(long This, long dstname, long __functionAddress) {
        return $.WriteToNamedFile(MemorySegment.ofAddress(__functionAddress), This, dstname);
    }

    /** {@code KTX_error_code ktxWriteToNamedFile(ktxTexture * This, char const * const dstname, void * __functionAddress)} */
    private static @NativeType("KTX_error_code") int ktxWriteToNamedFile(@NativeType("ktxTexture *") ktxTexture This, @NativeType("char const * const") ByteBuffer dstname, @NativeType("void *") long __functionAddress) {
        if (CHECKS) {
            checkNT1(dstname);
        }
        return nktxWriteToNamedFile(This.address(), memAddress(dstname), __functionAddress);
    }

    /** {@code KTX_error_code ktxWriteToNamedFile(ktxTexture * This, char const * const dstname, void * __functionAddress)} */
    private static @NativeType("KTX_error_code") int ktxWriteToNamedFile(@NativeType("ktxTexture *") ktxTexture This, @NativeType("char const * const") CharSequence dstname, @NativeType("void *") long __functionAddress) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(dstname, true);
            var dstnameEncoded = stack.getPointerAddress();
            return nktxWriteToNamedFile(This.address(), dstnameEncoded, __functionAddress);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ ktxWriteToMemory ] ---

    /** {@code KTX_error_code ktxWriteToMemory(ktxTexture * This, ktx_uint8_t ** bytes, ktx_size_t * size, void * __functionAddress)} */
    private static int nktxWriteToMemory(long This, long bytes, long size, long __functionAddress) {
        return $.WriteToMemory(MemorySegment.ofAddress(__functionAddress), This, bytes, size);
    }

    /** {@code KTX_error_code ktxWriteToMemory(ktxTexture * This, ktx_uint8_t ** bytes, ktx_size_t * size, void * __functionAddress)} */
    private static @NativeType("KTX_error_code") int ktxWriteToMemory(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint8_t **") PointerBuffer bytes, @NativeType("ktx_size_t *") PointerBuffer size, @NativeType("void *") long __functionAddress) {
        if (CHECKS) {
            check(bytes, 1);
            check(size, 1);
        }
        return nktxWriteToMemory(This.address(), memAddress(bytes), memAddress(size), __functionAddress);
    }

    // --- [ ktxWriteToStream ] ---

    /** {@code KTX_error_code ktxWriteToStream(ktxTexture * This, ktxStream * dststr, void * __functionAddress)} */
    private static int nktxWriteToStream(long This, long dststr, long __functionAddress) {
        return $.WriteToStream(MemorySegment.ofAddress(__functionAddress), This, dststr);
    }

    /** {@code KTX_error_code ktxWriteToStream(ktxTexture * This, ktxStream * dststr, void * __functionAddress)} */
    private static @NativeType("KTX_error_code") int ktxWriteToStream(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktxStream *") long dststr, @NativeType("void *") long __functionAddress) {
        return nktxWriteToStream(This.address(), dststr, __functionAddress);
    }

    public static final byte[] KTX_IDENTIFIER_REF = {
        (byte)0xAB, (byte)0x4B, (byte)0x54, (byte)0x58,
        (byte)0x20, (byte)0x31, (byte)0x31, (byte)0xBB,
        (byte)0x0D, (byte)0x0A, (byte)0x1A, (byte)0x0A
    };

    public static final int KTX_ETC1S_DEFAULT_COMPRESSION_LEVEL;
    static {
        long p = KTX.getFunctionAddress("KTX_ETC1S_DEFAULT_COMPRESSION_LEVEL");
        KTX_ETC1S_DEFAULT_COMPRESSION_LEVEL = p == NULL ? 0 : memGetInt(p);
    }

    // --- [ vtbl macros ] ---

    public static void ktxTexture_Destroy(@NativeType("ktxTexture *") ktxTexture This) {
        ktxDestroy(This, This.vtbl().Destroy());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_GetImageOffset(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level, @NativeType("ktx_uint32_t") int layer, @NativeType("ktx_uint32_t") int faceSlice, @NativeType("ktx_size_t *") PointerBuffer pOffset) {
        return ktxGetImageOffset(This, level, layer, faceSlice, pOffset, This.vtbl().GetImageOffset());
    }

    public static @NativeType("ktx_size_t") long ktxTexture_GetDataSizeUncompressed(@NativeType("ktxTexture *") ktxTexture This) {
        return ktxGetDataSizeUncompressed(This, This.vtbl().GetDataSizeUncompressed());
    }

    public static @NativeType("ktx_size_t") long ktxTexture_GetImageSize(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level) {
        return ktxGetImageSize(This, level, This.vtbl().GetImageSize());
    }

    public static @NativeType("ktx_size_t") long ktxTexture_GetLevelSize(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level) {
        return ktxGetLevelSize(This, level, This.vtbl().GetLevelSize());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_IterateLevels(@NativeType("ktxTexture *") ktxTexture This, PFNKTXITERCB iterCb, @NativeType("void *") long userdata) {
        return ktxIterateLevels(This, iterCb, userdata, This.vtbl().IterateLevels());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_IterateLoadLevelFaces(@NativeType("ktxTexture *") ktxTexture This, PFNKTXITERCB iterCb, @NativeType("void *") long userdata) {
        return ktxIterateLoadLevelFaces(This, iterCb, userdata, This.vtbl().IterateLoadLevelFaces());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_LoadImageData(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint8_t *") ByteBuffer pBuffer) {
        return ktxLoadImageData(This, pBuffer, This.vtbl().LoadImageData());
    }

    public static @NativeType("ktx_bool_t") boolean ktxTexture_NeedsTranscoding(@NativeType("ktxTexture *") ktxTexture This) {
        return ktxNeedsTranscoding(This, This.vtbl().NeedsTranscoding());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_SetImageFromMemory(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint32_t") int level, @NativeType("ktx_uint32_t") int layer, @NativeType("ktx_uint32_t") int faceSlice, @NativeType("ktx_uint8_t const *") ByteBuffer src) {
        return ktxSetImageFromMemory(This, level, layer, faceSlice, src, This.vtbl().SetImageFromMemory());
    }

    public static @NativeType("KTX_error_code") int ktxWriteToNamedFile(@NativeType("ktxTexture *") ktxTexture This, @NativeType("char const * const") ByteBuffer dstname) {
        return ktxWriteToNamedFile(This, dstname, This.vtbl().WriteToNamedFile());
    }

    public static @NativeType("KTX_error_code") int ktxWriteToNamedFile(@NativeType("ktxTexture *") ktxTexture This, @NativeType("char const * const") CharSequence dstname) {
        return ktxWriteToNamedFile(This, dstname, This.vtbl().WriteToNamedFile());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_WriteToMemory(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktx_uint8_t **") PointerBuffer bytes, @NativeType("ktx_size_t *") PointerBuffer size) {
        return ktxWriteToMemory(This, bytes, size, This.vtbl().WriteToMemory());
    }

    public static @NativeType("KTX_error_code") int ktxTexture_WriteToStream(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktxStream *") long dststr) {
        return ktxWriteToStream(This, dststr, This.vtbl().WriteToStream());
    }

}