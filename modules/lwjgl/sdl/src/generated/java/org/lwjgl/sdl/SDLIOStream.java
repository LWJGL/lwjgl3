/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLIOStream {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long IOFromFile(@FFMPointer long file, @FFMPointer long mode);
        @FFMPointer long IOFromMem(@FFMPointer long mem, long size);
        @FFMPointer long IOFromConstMem(@FFMPointer long mem, long size);
        @FFMPointer long IOFromDynamicMem();
        @FFMPointer long OpenIO(@FFMPointer long iface, @FFMNullable @FFMPointer long userdata);
        boolean CloseIO(@FFMPointer long context);
        int GetIOProperties(@FFMPointer long context);
        int GetIOStatus(@FFMPointer long context);
        long GetIOSize(@FFMPointer long context);
        long SeekIO(@FFMPointer long context, long offset, @FFMUnsigned int whence);
        long TellIO(@FFMPointer long context);
        long ReadIO(@FFMPointer long context, @FFMPointer long ptr, long size);
        long WriteIO(@FFMPointer long context, @FFMPointer long ptr, long size);
        boolean FlushIO(@FFMPointer long context);
        @FFMPointer long LoadFile_IO(@FFMPointer long src, @FFMPointer long datasize, boolean closeio);
        @FFMPointer long LoadFile(@FFMPointer long file, @FFMPointer long datasize);
        boolean SaveFile_IO(@FFMPointer long src, @FFMPointer long data, long datasize, boolean closeio);
        boolean SaveFile(@FFMPointer long file, @FFMPointer long data, long datasize);
        boolean ReadU8(@FFMPointer long src, @FFMPointer long value);
        boolean ReadS8(@FFMPointer long src, @FFMPointer long value);
        boolean ReadU16LE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadS16LE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadU16BE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadS16BE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadU32LE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadS32LE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadU32BE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadS32BE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadU64LE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadS64LE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadU64BE(@FFMPointer long src, @FFMPointer long value);
        boolean ReadS64BE(@FFMPointer long src, @FFMPointer long value);
        boolean WriteU8(@FFMPointer long dst, @FFMUnsigned byte value);
        boolean WriteS8(@FFMPointer long dst, byte value);
        boolean WriteU16LE(@FFMPointer long dst, @FFMUnsigned short value);
        boolean WriteS16LE(@FFMPointer long dst, short value);
        boolean WriteU16BE(@FFMPointer long dst, @FFMUnsigned short value);
        boolean WriteS16BE(@FFMPointer long dst, short value);
        boolean WriteU32LE(@FFMPointer long dst, @FFMUnsigned int value);
        boolean WriteS32LE(@FFMPointer long dst, int value);
        boolean WriteU32BE(@FFMPointer long dst, @FFMUnsigned int value);
        boolean WriteS32BE(@FFMPointer long dst, int value);
        boolean WriteU64LE(@FFMPointer long dst, long value);
        boolean WriteS64LE(@FFMPointer long dst, long value);
        boolean WriteU64BE(@FFMPointer long dst, long value);
        boolean WriteS64BE(@FFMPointer long dst, long value);
    }

    public static final int
        SDL_IO_STATUS_READY     = 0,
        SDL_IO_STATUS_ERROR     = 1,
        SDL_IO_STATUS_EOF       = 2,
        SDL_IO_STATUS_NOT_READY = 3,
        SDL_IO_STATUS_READONLY  = 4,
        SDL_IO_STATUS_WRITEONLY = 5;

    public static final int
        SDL_IO_SEEK_SET = 0,
        SDL_IO_SEEK_CUR = 1,
        SDL_IO_SEEK_END = 2;

    public static final String
        SDL_PROP_IOSTREAM_WINDOWS_HANDLE_POINTER = "SDL.iostream.windows.handle",
        SDL_PROP_IOSTREAM_STDIO_FILE_POINTER     = "SDL.iostream.stdio.file",
        SDL_PROP_IOSTREAM_FILE_DESCRIPTOR_NUMBER = "SDL.iostream.file_descriptor",
        SDL_PROP_IOSTREAM_ANDROID_AASSET_POINTER = "SDL.iostream.android.aasset";

    public static final String
        SDL_PROP_IOSTREAM_MEMORY_POINTER           = "SDL.iostream.memory.base",
        SDL_PROP_IOSTREAM_MEMORY_SIZE_NUMBER       = "SDL.iostream.memory.size",
        SDL_PROP_IOSTREAM_MEMORY_FREE_FUNC_POINTER = "SDL.iostream.memory.free";

    public static final String
        SDL_PROP_IOSTREAM_DYNAMIC_MEMORY_POINTER   = "SDL.iostream.dynamic.memory",
        SDL_PROP_IOSTREAM_DYNAMIC_CHUNKSIZE_NUMBER = "SDL.iostream.dynamic.chunksize";

    protected SDLIOStream() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_IOFromFile ] ---

    /** {@code SDL_IOStream * SDL_IOFromFile(char const * file, char const * mode)} */
    public static @NativeType("SDL_IOStream *") long SDL_IOFromFile(@NativeType("char const *") ByteBuffer file, @NativeType("char const *") ByteBuffer mode) {
        if (CHECKS) {
            checkNT1(file);
            checkNT1(mode);
        }
        return $.IOFromFile(memAddress(file), memAddress(mode));
    }

    /** {@code SDL_IOStream * SDL_IOFromFile(char const * file, char const * mode)} */
    public static @NativeType("SDL_IOStream *") long SDL_IOFromFile(@NativeType("char const *") CharSequence file, @NativeType("char const *") CharSequence mode) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            stack.nASCII(mode, true);
            var modeEncoded = stack.getPointerAddress();
            return $.IOFromFile(fileEncoded, modeEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_IOFromMem ] ---

    /** {@code SDL_IOStream * SDL_IOFromMem(void * mem, size_t size)} */
    public static @NativeType("SDL_IOStream *") long SDL_IOFromMem(@NativeType("void *") ByteBuffer mem) {
        return $.IOFromMem(memAddress(mem), (long)mem.remaining());
    }

    // --- [ SDL_IOFromConstMem ] ---

    /** {@code SDL_IOStream * SDL_IOFromConstMem(void const * mem, size_t size)} */
    public static @NativeType("SDL_IOStream *") long SDL_IOFromConstMem(@NativeType("void const *") ByteBuffer mem) {
        return $.IOFromConstMem(memAddress(mem), (long)mem.remaining());
    }

    // --- [ SDL_IOFromDynamicMem ] ---

    /** {@code SDL_IOStream * SDL_IOFromDynamicMem(void)} */
    public static @NativeType("SDL_IOStream *") long SDL_IOFromDynamicMem() {
        return $.IOFromDynamicMem();
    }

    // --- [ SDL_OpenIO ] ---

    /** {@code SDL_IOStream * SDL_OpenIO(SDL_IOStreamInterface const * iface, void * userdata)} */
    public static long nSDL_OpenIO(long iface, long userdata) {
        if (CHECKS) {
            SDL_IOStreamInterface.validate(iface);
        }
        return $.OpenIO(iface, userdata);
    }

    /** {@code SDL_IOStream * SDL_OpenIO(SDL_IOStreamInterface const * iface, void * userdata)} */
    public static @NativeType("SDL_IOStream *") long SDL_OpenIO(@NativeType("SDL_IOStreamInterface const *") SDL_IOStreamInterface iface, @NativeType("void *") long userdata) {
        return nSDL_OpenIO(iface.address(), userdata);
    }

    // --- [ SDL_CloseIO ] ---

    /** {@code bool SDL_CloseIO(SDL_IOStream * context)} */
    public static @NativeType("bool") boolean SDL_CloseIO(@NativeType("SDL_IOStream *") long context) {
        return $.CloseIO(context);
    }

    // --- [ SDL_GetIOProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetIOProperties(SDL_IOStream * context)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetIOProperties(@NativeType("SDL_IOStream *") long context) {
        return $.GetIOProperties(context);
    }

    // --- [ SDL_GetIOStatus ] ---

    /** {@code SDL_IOStatus SDL_GetIOStatus(SDL_IOStream * context)} */
    public static @NativeType("SDL_IOStatus") int SDL_GetIOStatus(@NativeType("SDL_IOStream *") long context) {
        return $.GetIOStatus(context);
    }

    // --- [ SDL_GetIOSize ] ---

    /** {@code Sint64 SDL_GetIOSize(SDL_IOStream * context)} */
    public static @NativeType("Sint64") long SDL_GetIOSize(@NativeType("SDL_IOStream *") long context) {
        return $.GetIOSize(context);
    }

    // --- [ SDL_SeekIO ] ---

    /** {@code Sint64 SDL_SeekIO(SDL_IOStream * context, Sint64 offset, SDL_IOWhence whence)} */
    public static @NativeType("Sint64") long SDL_SeekIO(@NativeType("SDL_IOStream *") long context, @NativeType("Sint64") long offset, @NativeType("SDL_IOWhence") int whence) {
        return $.SeekIO(context, offset, whence);
    }

    // --- [ SDL_TellIO ] ---

    /** {@code Sint64 SDL_TellIO(SDL_IOStream * context)} */
    public static @NativeType("Sint64") long SDL_TellIO(@NativeType("SDL_IOStream *") long context) {
        return $.TellIO(context);
    }

    // --- [ SDL_ReadIO ] ---

    /** {@code size_t SDL_ReadIO(SDL_IOStream * context, void * ptr, size_t size)} */
    public static @NativeType("size_t") long SDL_ReadIO(@NativeType("SDL_IOStream *") long context, @NativeType("void *") ByteBuffer ptr) {
        return $.ReadIO(context, memAddress(ptr), (long)ptr.remaining());
    }

    // --- [ SDL_WriteIO ] ---

    /** {@code size_t SDL_WriteIO(SDL_IOStream * context, void const * ptr, size_t size)} */
    public static @NativeType("size_t") long SDL_WriteIO(@NativeType("SDL_IOStream *") long context, @NativeType("void const *") ByteBuffer ptr) {
        return $.WriteIO(context, memAddress(ptr), (long)ptr.remaining());
    }

    // --- [ SDL_IOprintf ] ---

    /** {@code size_t SDL_IOprintf(SDL_IOStream * context, char const * fmt, ...)} */
    @UnboundVariadic
    public static @NativeType("size_t") long SDL_IOprintf(@NativeType("SDL_IOStream *") long context, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_FlushIO ] ---

    /** {@code bool SDL_FlushIO(SDL_IOStream * context)} */
    public static @NativeType("bool") boolean SDL_FlushIO(@NativeType("SDL_IOStream *") long context) {
        return $.FlushIO(context);
    }

    // --- [ SDL_LoadFile_IO ] ---

    /** {@code void * SDL_LoadFile_IO(SDL_IOStream * src, size_t * datasize, bool closeio)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_LoadFile_IO(@NativeType("SDL_IOStream *") long src, @NativeType("bool") boolean closeio) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var datasize = stack.callocPointer(1);
        try {
            var __result = $.LoadFile_IO(src, memAddress(datasize), closeio);
            return memByteBufferSafe(__result, (int)datasize.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_LoadFile ] ---

    /** {@code void * SDL_LoadFile(char const * file, size_t * datasize)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_LoadFile(@NativeType("char const *") ByteBuffer file) {
        if (CHECKS) {
            checkNT1(file);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var datasize = stack.callocPointer(1);
        try {
            var __result = $.LoadFile(memAddress(file), memAddress(datasize));
            return memByteBufferSafe(__result, (int)datasize.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code void * SDL_LoadFile(char const * file, size_t * datasize)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_LoadFile(@NativeType("char const *") CharSequence file) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var datasize = stack.callocPointer(1);
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            var __result = $.LoadFile(fileEncoded, memAddress(datasize));
            return memByteBufferSafe(__result, (int)datasize.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SaveFile_IO ] ---

    /** {@code bool SDL_SaveFile_IO(SDL_IOStream * src, void const * data, size_t datasize, bool closeio)} */
    public static @NativeType("bool") boolean SDL_SaveFile_IO(@NativeType("SDL_IOStream *") long src, @NativeType("void const *") ByteBuffer data, @NativeType("bool") boolean closeio) {
        return $.SaveFile_IO(src, memAddress(data), (long)data.remaining(), closeio);
    }

    // --- [ SDL_SaveFile ] ---

    /** {@code bool SDL_SaveFile(char const * file, void const * data, size_t datasize)} */
    public static @NativeType("bool") boolean SDL_SaveFile(@NativeType("char const *") ByteBuffer file, @NativeType("void const *") ByteBuffer data) {
        if (CHECKS) {
            checkNT1(file);
        }
        return $.SaveFile(memAddress(file), memAddress(data), (long)data.remaining());
    }

    /** {@code bool SDL_SaveFile(char const * file, void const * data, size_t datasize)} */
    public static @NativeType("bool") boolean SDL_SaveFile(@NativeType("char const *") CharSequence file, @NativeType("void const *") ByteBuffer data) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            return $.SaveFile(fileEncoded, memAddress(data), (long)data.remaining());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_ReadU8 ] ---

    /** {@code bool SDL_ReadU8(SDL_IOStream * src, Uint8 * value)} */
    public static @NativeType("bool") boolean SDL_ReadU8(@NativeType("SDL_IOStream *") long src, @NativeType("Uint8 *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadU8(src, memAddress(value));
    }

    // --- [ SDL_ReadS8 ] ---

    /** {@code bool SDL_ReadS8(SDL_IOStream * src, Sint8 * value)} */
    public static @NativeType("bool") boolean SDL_ReadS8(@NativeType("SDL_IOStream *") long src, @NativeType("Sint8 *") ByteBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadS8(src, memAddress(value));
    }

    // --- [ SDL_ReadU16LE ] ---

    /** {@code bool SDL_ReadU16LE(SDL_IOStream * src, Uint16 * value)} */
    public static @NativeType("bool") boolean SDL_ReadU16LE(@NativeType("SDL_IOStream *") long src, @NativeType("Uint16 *") ShortBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadU16LE(src, memAddress(value));
    }

    // --- [ SDL_ReadS16LE ] ---

    /** {@code bool SDL_ReadS16LE(SDL_IOStream * src, Sint16 * value)} */
    public static @NativeType("bool") boolean SDL_ReadS16LE(@NativeType("SDL_IOStream *") long src, @NativeType("Sint16 *") ShortBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadS16LE(src, memAddress(value));
    }

    // --- [ SDL_ReadU16BE ] ---

    /** {@code bool SDL_ReadU16BE(SDL_IOStream * src, Uint16 * value)} */
    public static @NativeType("bool") boolean SDL_ReadU16BE(@NativeType("SDL_IOStream *") long src, @NativeType("Uint16 *") ShortBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadU16BE(src, memAddress(value));
    }

    // --- [ SDL_ReadS16BE ] ---

    /** {@code bool SDL_ReadS16BE(SDL_IOStream * src, Sint16 * value)} */
    public static @NativeType("bool") boolean SDL_ReadS16BE(@NativeType("SDL_IOStream *") long src, @NativeType("Sint16 *") ShortBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadS16BE(src, memAddress(value));
    }

    // --- [ SDL_ReadU32LE ] ---

    /** {@code bool SDL_ReadU32LE(SDL_IOStream * src, Uint32 * value)} */
    public static @NativeType("bool") boolean SDL_ReadU32LE(@NativeType("SDL_IOStream *") long src, @NativeType("Uint32 *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadU32LE(src, memAddress(value));
    }

    // --- [ SDL_ReadS32LE ] ---

    /** {@code bool SDL_ReadS32LE(SDL_IOStream * src, Sint32 * value)} */
    public static @NativeType("bool") boolean SDL_ReadS32LE(@NativeType("SDL_IOStream *") long src, @NativeType("Sint32 *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadS32LE(src, memAddress(value));
    }

    // --- [ SDL_ReadU32BE ] ---

    /** {@code bool SDL_ReadU32BE(SDL_IOStream * src, Uint32 * value)} */
    public static @NativeType("bool") boolean SDL_ReadU32BE(@NativeType("SDL_IOStream *") long src, @NativeType("Uint32 *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadU32BE(src, memAddress(value));
    }

    // --- [ SDL_ReadS32BE ] ---

    /** {@code bool SDL_ReadS32BE(SDL_IOStream * src, Sint32 * value)} */
    public static @NativeType("bool") boolean SDL_ReadS32BE(@NativeType("SDL_IOStream *") long src, @NativeType("Sint32 *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadS32BE(src, memAddress(value));
    }

    // --- [ SDL_ReadU64LE ] ---

    /** {@code bool SDL_ReadU64LE(SDL_IOStream * src, Uint64 * value)} */
    public static @NativeType("bool") boolean SDL_ReadU64LE(@NativeType("SDL_IOStream *") long src, @NativeType("Uint64 *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadU64LE(src, memAddress(value));
    }

    // --- [ SDL_ReadS64LE ] ---

    /** {@code bool SDL_ReadS64LE(SDL_IOStream * src, Sint64 * value)} */
    public static @NativeType("bool") boolean SDL_ReadS64LE(@NativeType("SDL_IOStream *") long src, @NativeType("Sint64 *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadS64LE(src, memAddress(value));
    }

    // --- [ SDL_ReadU64BE ] ---

    /** {@code bool SDL_ReadU64BE(SDL_IOStream * src, Uint64 * value)} */
    public static @NativeType("bool") boolean SDL_ReadU64BE(@NativeType("SDL_IOStream *") long src, @NativeType("Uint64 *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadU64BE(src, memAddress(value));
    }

    // --- [ SDL_ReadS64BE ] ---

    /** {@code bool SDL_ReadS64BE(SDL_IOStream * src, Sint64 * value)} */
    public static @NativeType("bool") boolean SDL_ReadS64BE(@NativeType("SDL_IOStream *") long src, @NativeType("Sint64 *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.ReadS64BE(src, memAddress(value));
    }

    // --- [ SDL_WriteU8 ] ---

    /** {@code bool SDL_WriteU8(SDL_IOStream * dst, Uint8 value)} */
    public static @NativeType("bool") boolean SDL_WriteU8(@NativeType("SDL_IOStream *") long dst, @NativeType("Uint8") byte value) {
        return $.WriteU8(dst, value);
    }

    // --- [ SDL_WriteS8 ] ---

    /** {@code bool SDL_WriteS8(SDL_IOStream * dst, Sint8 value)} */
    public static @NativeType("bool") boolean SDL_WriteS8(@NativeType("SDL_IOStream *") long dst, @NativeType("Sint8") byte value) {
        return $.WriteS8(dst, value);
    }

    // --- [ SDL_WriteU16LE ] ---

    /** {@code bool SDL_WriteU16LE(SDL_IOStream * dst, Uint16 value)} */
    public static @NativeType("bool") boolean SDL_WriteU16LE(@NativeType("SDL_IOStream *") long dst, @NativeType("Uint16") short value) {
        return $.WriteU16LE(dst, value);
    }

    // --- [ SDL_WriteS16LE ] ---

    /** {@code bool SDL_WriteS16LE(SDL_IOStream * dst, Sint16 value)} */
    public static @NativeType("bool") boolean SDL_WriteS16LE(@NativeType("SDL_IOStream *") long dst, @NativeType("Sint16") short value) {
        return $.WriteS16LE(dst, value);
    }

    // --- [ SDL_WriteU16BE ] ---

    /** {@code bool SDL_WriteU16BE(SDL_IOStream * dst, Uint16 value)} */
    public static @NativeType("bool") boolean SDL_WriteU16BE(@NativeType("SDL_IOStream *") long dst, @NativeType("Uint16") short value) {
        return $.WriteU16BE(dst, value);
    }

    // --- [ SDL_WriteS16BE ] ---

    /** {@code bool SDL_WriteS16BE(SDL_IOStream * dst, Sint16 value)} */
    public static @NativeType("bool") boolean SDL_WriteS16BE(@NativeType("SDL_IOStream *") long dst, @NativeType("Sint16") short value) {
        return $.WriteS16BE(dst, value);
    }

    // --- [ SDL_WriteU32LE ] ---

    /** {@code bool SDL_WriteU32LE(SDL_IOStream * dst, Uint32 value)} */
    public static @NativeType("bool") boolean SDL_WriteU32LE(@NativeType("SDL_IOStream *") long dst, @NativeType("Uint32") int value) {
        return $.WriteU32LE(dst, value);
    }

    // --- [ SDL_WriteS32LE ] ---

    /** {@code bool SDL_WriteS32LE(SDL_IOStream * dst, Sint32 value)} */
    public static @NativeType("bool") boolean SDL_WriteS32LE(@NativeType("SDL_IOStream *") long dst, @NativeType("Sint32") int value) {
        return $.WriteS32LE(dst, value);
    }

    // --- [ SDL_WriteU32BE ] ---

    /** {@code bool SDL_WriteU32BE(SDL_IOStream * dst, Uint32 value)} */
    public static @NativeType("bool") boolean SDL_WriteU32BE(@NativeType("SDL_IOStream *") long dst, @NativeType("Uint32") int value) {
        return $.WriteU32BE(dst, value);
    }

    // --- [ SDL_WriteS32BE ] ---

    /** {@code bool SDL_WriteS32BE(SDL_IOStream * dst, Sint32 value)} */
    public static @NativeType("bool") boolean SDL_WriteS32BE(@NativeType("SDL_IOStream *") long dst, @NativeType("Sint32") int value) {
        return $.WriteS32BE(dst, value);
    }

    // --- [ SDL_WriteU64LE ] ---

    /** {@code bool SDL_WriteU64LE(SDL_IOStream * dst, Uint64 value)} */
    public static @NativeType("bool") boolean SDL_WriteU64LE(@NativeType("SDL_IOStream *") long dst, @NativeType("Uint64") long value) {
        return $.WriteU64LE(dst, value);
    }

    // --- [ SDL_WriteS64LE ] ---

    /** {@code bool SDL_WriteS64LE(SDL_IOStream * dst, Sint64 value)} */
    public static @NativeType("bool") boolean SDL_WriteS64LE(@NativeType("SDL_IOStream *") long dst, @NativeType("Sint64") long value) {
        return $.WriteS64LE(dst, value);
    }

    // --- [ SDL_WriteU64BE ] ---

    /** {@code bool SDL_WriteU64BE(SDL_IOStream * dst, Uint64 value)} */
    public static @NativeType("bool") boolean SDL_WriteU64BE(@NativeType("SDL_IOStream *") long dst, @NativeType("Uint64") long value) {
        return $.WriteU64BE(dst, value);
    }

    // --- [ SDL_WriteS64BE ] ---

    /** {@code bool SDL_WriteS64BE(SDL_IOStream * dst, Sint64 value)} */
    public static @NativeType("bool") boolean SDL_WriteS64BE(@NativeType("SDL_IOStream *") long dst, @NativeType("Sint64") long value) {
        return $.WriteS64BE(dst, value);
    }

    /** {@code void SDL_INIT_INTERFACE(SDL_IOStreamInterface * iface)} */
    public static void SDL_INIT_INTERFACE(SDL_IOStreamInterface iface) {
        iface.clear();
        iface.version(SDL_IOStreamInterface.SIZEOF);
    }

}