/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package fmod.templates

import org.lwjgl.generator.*
import fmod.*

val FSBank = "FSBank".nativeClass(
    Module.FMOD,
    prefix = "FSBANK_",
    prefixMethod = "FSBank_",
    binding = simpleBinding(
        Module.FMOD,
        libraryName = "FSBANK",
        libraryExpression = "Configuration.FMOD_FSBANK_LIBRARY_NAME, \"fsbank\"",
        preamble = """
    static {
        // Make sure fmod is loaded first, fsbank depends on it.
        FMOD.getLibrary();
    }""")
) {

    ints(
        "INIT_NORMAL"..0x00000000,
        "INIT_IGNOREERRORS"..0x00000001,
        "INIT_WARNINGSASERRORS"..0x00000002,
        "INIT_CREATEINCLUDEHEADER"..0x00000004,
        "INIT_DONTLOADCACHEFILES"..0x00000008,
        "INIT_GENERATEPROGRESSITEMS"..0x00000010
    )

    ints(
        "BUILD_DEFAULT"..0x00000000,
        "BUILD_DISABLESYNCPOINTS"..0x00000001,
        "BUILD_DONTLOOP"..0x00000002,
        "BUILD_FILTERHIGHFREQ"..0x00000004,
        "BUILD_DISABLESEEKING"..0x00000008,
        "BUILD_OPTIMIZESAMPLERATE"..0x00000010,
        "BUILD_FSB5_DONTWRITENAMES"..0x00000080,
        "BUILD_NOGUID"..0x00000100,
        "BUILD_WRITEPEAKVOLUME"..0x00000200,
        "BUILD_ALIGN4K"..0x00000400,
        "BUILD_OVERRIDE_MASK".."FSBANK_BUILD_DISABLESYNCPOINTS | FSBANK_BUILD_DONTLOOP | FSBANK_BUILD_FILTERHIGHFREQ | FSBANK_BUILD_DISABLESEEKING | FSBANK_BUILD_OPTIMIZESAMPLERATE | FSBANK_BUILD_WRITEPEAKVOLUME",
        "BUILD_CACHE_VALIDATION_MASK".."FSBANK_BUILD_DONTLOOP | FSBANK_BUILD_FILTERHIGHFREQ | FSBANK_BUILD_OPTIMIZESAMPLERATE"
    )

    FSBANK_RESULT.values(
        "OK".."0",
        "ERR_CACHE_CHUNKNOTFOUND",
        "ERR_CANCELLED",
        "ERR_CANNOT_CONTINUE",
        "ERR_ENCODER",
        "ERR_ENCODER_INIT",
        "ERR_ENCODER_NOTSUPPORTED",
        "ERR_FILE_OS",
        "ERR_FILE_NOTFOUND",
        "ERR_FMOD",
        "ERR_INITIALIZED",
        "ERR_INVALID_FORMAT",
        "ERR_INVALID_PARAM",
        "ERR_MEMORY",
        "ERR_UNINITIALIZED",
        "ERR_WRITER_FORMAT",
        "WARN_CANNOTLOOP",
        "WARN_IGNORED_FILTERHIGHFREQ",
        "WARN_IGNORED_DISABLESEEKING",
        "WARN_FORCED_DONTWRITENAMES",
        "ERR_ENCODER_FILE_NOTFOUND",
        "ERR_ENCODER_FILE_BAD",
        "WARN_IGNORED_ALIGN4K"
    )

    FSBANK_FORMAT.values(
        "FORMAT_PCM".."0",
        "FORMAT_XMA",
        "FORMAT_AT9",
        "FORMAT_VORBIS",
        "FORMAT_FADPCM",
        "FORMAT_OPUS",
        "FORMAT_MAX"
    )

    FSBANK_FSBVERSION.values(
        "FSBVERSION_FSB5".."0",
        "FSBVERSION_MAX"
    )

    FSBANK_STATE.values(
        "STATE_DECODING".."0",
        "STATE_ANALYSING",
        "STATE_PREPROCESSING",
        "STATE_ENCODING",
        "STATE_WRITING",
        "STATE_FINISHED",
        "STATE_FAILED",
        "STATE_WARNING"
    )

    customMethod("""
    public static String FSBank_ErrorString(@NativeType("FSBANK_RESULT") int result) {
        return switch (result) {
            case FSBANK_OK                                  -> "No errors.";
            case FSBANK_ERR_CACHE_CHUNKNOTFOUND             -> "An expected chunk is missing from the cache, perhaps try deleting cache files.";
            case FSBANK_ERR_CANCELLED                       -> "The build process was cancelled during compilation by the user.";
            case FSBANK_ERR_CANNOT_CONTINUE                 -> "The build process cannot continue due to previously ignored errors.";
            case FSBANK_ERR_ENCODER                         -> "Encoder for chosen format has encountered an unexpected error.";
            case FSBANK_ERR_ENCODER_INIT                    -> "Encoder initialization failed.";
            case FSBANK_ERR_ENCODER_NOTSUPPORTED            -> "Encoder for chosen format is not supported on this platform.";
            case FSBANK_ERR_FILE_OS                         -> "An operating system based file error was encountered.";
            case FSBANK_ERR_FILE_NOTFOUND                   -> "A specified file could not be found.";
            case FSBANK_ERR_FMOD                            -> "Internal error from FMOD sub-system.";
            case FSBANK_ERR_INITIALIZED                     -> "Already initialized.";
            case FSBANK_ERR_INVALID_FORMAT                  -> "The format of the source file is invalid.";
            case FSBANK_ERR_INVALID_PARAM                   -> "An invalid parameter has been passed to this function.";
            case FSBANK_ERR_MEMORY                          -> "Run out of memory.";
            case FSBANK_ERR_UNINITIALIZED                   -> "Not initialized yet.";
            case FSBANK_ERR_WRITER_FORMAT                   -> "Chosen encode format is not supported by this FSB version.";
            case FSBANK_WARN_CANNOTLOOP                     -> "Source file is too short for seamless looping. Looping disabled.";
            case FSBANK_WARN_IGNORED_FILTERHIGHFREQ         -> "FSBANK_BUILD_FILTERHIGHFREQ flag ignored: feature only supported by XMA format.";
            case FSBANK_WARN_IGNORED_DISABLESEEKING         -> "FSBANK_BUILD_DISABLESEEKING flag ignored: feature only supported by XMA format.";
            case FSBANK_WARN_FORCED_DONTWRITENAMES          -> "FSBANK_BUILD_FSB5_DONTWRITENAMES flag forced: cannot write names when source is from memory.";
            case FSBANK_ERR_ENCODER_FILE_NOTFOUND           -> "External encoder dynamic library not found.";
            case FSBANK_ERR_ENCODER_FILE_BAD                -> "External encoder dynamic library could not be loaded, possibly incorrect binary format, incorrect architecture, or file corruption.";
            case FSBANK_WARN_IGNORED_ALIGN4K                -> "FSBANK_BUILD_ALIGN4K flag ignored: feature only supported by Opus, Vorbis, and FADPCM formats.";
            default                                         -> "Unknown error.";
        };
    }""")

    FSBANK_RESULT(
        "MemoryInit",

        nullable..FSBANK_MEMORY_ALLOC_CALLBACK("userAlloc"),
        nullable..FSBANK_MEMORY_REALLOC_CALLBACK("userRealloc"),
        nullable..FSBANK_MEMORY_FREE_CALLBACK("userFree")
    )

    FSBANK_RESULT(
        "Init",

        FSBANK_FSBVERSION("version"),
        FSBANK_INITFLAGS("flags"),
        unsigned_int("numSimultaneousJobs"),
        nullable..charUTF8.const.p("cacheDirectory")
    )

    FSBANK_RESULT(
        "Release",

        void()
    )

    FSBANK_RESULT(
        "Build",

        FSBANK_SUBSOUND.const.p("subSounds"),
        unsigned_int("numSubSounds"),
        FSBANK_FORMAT("encodeFormat"),
        FSBANK_BUILDFLAGS("buildFlags"),
        unsigned_int("quality"),
        nullable..charUTF8.const.p("encryptKey"),
        nullable..charUTF8.const.p("outputFileName")
    )

    FSBANK_RESULT(
        "FetchFSBMemory",

        Check(1)..void.const.p.p("data"),
        Check(1)..unsigned_int.p("length")
    )

    FSBANK_RESULT(
        "BuildCancel",

        void()
    )

    FSBANK_RESULT(
        "FetchNextProgressItem",

        Check(1)..FSBANK_PROGRESSITEM.const.p.p("progressItem")
    )

    FSBANK_RESULT(
        "ReleaseProgressItem",

        FSBANK_PROGRESSITEM.const.p("progressItem")
    )

    FSBANK_RESULT(
        "MemoryGetStats",

        nullable..Check(1)..unsigned_int.p("currentAllocated"),
        nullable..Check(1)..unsigned_int.p("maximumAllocated")
    )
}
