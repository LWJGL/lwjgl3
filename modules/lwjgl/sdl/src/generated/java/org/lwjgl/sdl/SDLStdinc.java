/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLStdinc {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long malloc(long size);
        @FFMPointer long calloc(long nmemb, long size);
        @FFMPointer long realloc(@FFMNullable @FFMPointer long mem, long size);
        void free(@FFMNullable @FFMPointer long mem);
        void GetOriginalMemoryFunctions(@FFMNullable @FFMPointer long malloc_func, @FFMNullable @FFMPointer long calloc_func, @FFMNullable @FFMPointer long realloc_func, @FFMNullable @FFMPointer long free_func);
        void GetMemoryFunctions(@FFMNullable @FFMPointer long malloc_func, @FFMNullable @FFMPointer long calloc_func, @FFMNullable @FFMPointer long realloc_func, @FFMNullable @FFMPointer long free_func);
        boolean SetMemoryFunctions(@FFMPointer long malloc_func, @FFMPointer long calloc_func, @FFMPointer long realloc_func, @FFMPointer long free_func);
        @FFMPointer long aligned_alloc(long alignment, long size);
        void aligned_free(@FFMNullable @FFMPointer long mem);
        int GetNumAllocations();
        @FFMPointer long GetEnvironment();
        @FFMPointer long CreateEnvironment(boolean populated);
        @FFMPointer long GetEnvironmentVariable(@FFMPointer long env, @FFMPointer long name);
        @FFMPointer long GetEnvironmentVariables(@FFMPointer long env);
        boolean SetEnvironmentVariable(@FFMPointer long env, @FFMPointer long name, @FFMPointer long value, boolean overwrite);
        boolean UnsetEnvironmentVariable(@FFMPointer long env, @FFMPointer long name);
        void DestroyEnvironment(@FFMPointer long env);
        @FFMPointer long getenv(@FFMPointer long name);
        @FFMPointer long getenv_unsafe(@FFMPointer long name);
        int setenv_unsafe(@FFMPointer long name, @FFMPointer long value, int overwrite);
        int unsetenv_unsafe(@FFMPointer long name);
        void qsort(@FFMPointer long base, long nmemb, long size, @FFMPointer long compare);
        @FFMPointer long bsearch(@FFMPointer long key, @FFMPointer long base, long nmemb, long size, @FFMPointer long compare);
        void qsort_r(@FFMPointer long base, long nmemb, long size, @FFMPointer long compare, @FFMNullable @FFMPointer long userdata);
        @FFMPointer long bsearch_r(@FFMPointer long key, @FFMPointer long base, long nmemb, long size, @FFMPointer long compare, @FFMNullable @FFMPointer long userdata);
        short crc16(@FFMUnsigned short crc, @FFMPointer long data, long len);
        int crc32(@FFMUnsigned int crc, @FFMPointer long data, long len);
        int murmur3_32(@FFMPointer long data, long len, @FFMUnsigned int seed);
        @FFMPointer long memset4(@FFMPointer long dst, @FFMUnsigned int val, long dwords);
        int memcmp(@FFMPointer long s1, @FFMPointer long s2, long len);
        void srand(long seed);
        int rand(int n);
        float randf();
        int rand_bits();
        int rand_r(@FFMPointer long state, int n);
        float randf_r(@FFMPointer long state);
        int rand_bits_r(@FFMPointer long state);
    }

    public static final float SDL_FLT_EPSILON = 1.1920928955078125e-07F;

    public static final int SDL_INVALID_UNICODE_CODEPOINT = 0xFFFD;

    protected SDLStdinc() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_malloc ] ---

    /** {@code void * SDL_malloc(size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_malloc(@NativeType("size_t") long size) {
        var __result = $.malloc(size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ SDL_calloc ] ---

    /** {@code void * SDL_calloc(size_t nmemb, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_calloc(@NativeType("size_t") long nmemb, @NativeType("size_t") long size) {
        var __result = $.calloc(nmemb, size);
        return memByteBufferSafe(__result, (int)nmemb * (int)size);
    }

    // --- [ SDL_realloc ] ---

    /** {@code void * SDL_realloc(void * mem, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_realloc(@Nullable @NativeType("void *") ByteBuffer mem, @NativeType("size_t") long size) {
        var __result = $.realloc(memAddressSafe(mem), size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ SDL_free ] ---

    /** {@code void SDL_free(void * mem)} */
    public static void SDL_free(@Nullable @NativeType("void *") ByteBuffer mem) {
        $.free(memAddressSafe(mem));
    }

    /** {@code void SDL_free(void * mem)} */
    public static void SDL_free(@Nullable @NativeType("void *") IntBuffer mem) {
        $.free(memAddressSafe(mem));
    }

    /** {@code void SDL_free(void * mem)} */
    public static void SDL_free(@Nullable @NativeType("void *") LongBuffer mem) {
        $.free(memAddressSafe(mem));
    }

    /** {@code void SDL_free(void * mem)} */
    public static void SDL_free(@Nullable @NativeType("void *") PointerBuffer mem) {
        $.free(memAddressSafe(mem));
    }

    // --- [ SDL_GetOriginalMemoryFunctions ] ---

    /** {@code void SDL_GetOriginalMemoryFunctions(SDL_malloc_func * malloc_func, SDL_calloc_func * calloc_func, SDL_realloc_func * realloc_func, SDL_free_func * free_func)} */
    public static void SDL_GetOriginalMemoryFunctions(@Nullable @NativeType("SDL_malloc_func *") PointerBuffer malloc_func, @Nullable @NativeType("SDL_calloc_func *") PointerBuffer calloc_func, @Nullable @NativeType("SDL_realloc_func *") PointerBuffer realloc_func, @Nullable @NativeType("SDL_free_func *") PointerBuffer free_func) {
        if (CHECKS) {
            checkSafe(malloc_func, 1);
            checkSafe(calloc_func, 1);
            checkSafe(realloc_func, 1);
            checkSafe(free_func, 1);
        }
        $.GetOriginalMemoryFunctions(memAddressSafe(malloc_func), memAddressSafe(calloc_func), memAddressSafe(realloc_func), memAddressSafe(free_func));
    }

    // --- [ SDL_GetMemoryFunctions ] ---

    /** {@code void SDL_GetMemoryFunctions(SDL_malloc_func * malloc_func, SDL_calloc_func * calloc_func, SDL_realloc_func * realloc_func, SDL_free_func * free_func)} */
    public static void SDL_GetMemoryFunctions(@Nullable @NativeType("SDL_malloc_func *") PointerBuffer malloc_func, @Nullable @NativeType("SDL_calloc_func *") PointerBuffer calloc_func, @Nullable @NativeType("SDL_realloc_func *") PointerBuffer realloc_func, @Nullable @NativeType("SDL_free_func *") PointerBuffer free_func) {
        if (CHECKS) {
            checkSafe(malloc_func, 1);
            checkSafe(calloc_func, 1);
            checkSafe(realloc_func, 1);
            checkSafe(free_func, 1);
        }
        $.GetMemoryFunctions(memAddressSafe(malloc_func), memAddressSafe(calloc_func), memAddressSafe(realloc_func), memAddressSafe(free_func));
    }

    // --- [ SDL_SetMemoryFunctions ] ---

    /** {@code bool SDL_SetMemoryFunctions(SDL_malloc_func malloc_func, SDL_calloc_func calloc_func, SDL_realloc_func realloc_func, SDL_free_func free_func)} */
    public static @NativeType("bool") boolean SDL_SetMemoryFunctions(SDL_malloc_func malloc_func, SDL_calloc_func calloc_func, SDL_realloc_func realloc_func, SDL_free_func free_func) {
        return $.SetMemoryFunctions(malloc_func.address(), calloc_func.address(), realloc_func.address(), free_func.address());
    }

    // --- [ SDL_aligned_alloc ] ---

    /** {@code void * SDL_aligned_alloc(size_t alignment, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_aligned_alloc(@NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        var __result = $.aligned_alloc(alignment, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ SDL_aligned_free ] ---

    /** {@code void SDL_aligned_free(void * mem)} */
    public static void SDL_aligned_free(@Nullable @NativeType("void *") ByteBuffer mem) {
        $.aligned_free(memAddressSafe(mem));
    }

    // --- [ SDL_GetNumAllocations ] ---

    /** {@code int SDL_GetNumAllocations(void)} */
    public static int SDL_GetNumAllocations() {
        return $.GetNumAllocations();
    }

    // --- [ SDL_GetEnvironment ] ---

    /** {@code SDL_Environment * SDL_GetEnvironment(void)} */
    public static @NativeType("SDL_Environment *") long SDL_GetEnvironment() {
        return $.GetEnvironment();
    }

    // --- [ SDL_CreateEnvironment ] ---

    /** {@code SDL_Environment * SDL_CreateEnvironment(bool populated)} */
    public static @NativeType("SDL_Environment *") long SDL_CreateEnvironment(@NativeType("bool") boolean populated) {
        return $.CreateEnvironment(populated);
    }

    // --- [ SDL_GetEnvironmentVariable ] ---

    /** {@code char const * SDL_GetEnvironmentVariable(SDL_Environment * env, char const * name)} */
    public static @Nullable @NativeType("char const *") String SDL_GetEnvironmentVariable(@NativeType("SDL_Environment *") long env, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        var __result = $.GetEnvironmentVariable(env, memAddress(name));
        return memUTF8Safe(__result);
    }

    /** {@code char const * SDL_GetEnvironmentVariable(SDL_Environment * env, char const * name)} */
    public static @Nullable @NativeType("char const *") String SDL_GetEnvironmentVariable(@NativeType("SDL_Environment *") long env, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            var __result = $.GetEnvironmentVariable(env, nameEncoded);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetEnvironmentVariables ] ---

    /** {@code void * SDL_GetEnvironmentVariables(SDL_Environment * env)} */
    public static @NativeType("void *") long SDL_GetEnvironmentVariables(@NativeType("SDL_Environment *") long env) {
        return $.GetEnvironmentVariables(env);
    }

    // --- [ SDL_SetEnvironmentVariable ] ---

    /** {@code bool SDL_SetEnvironmentVariable(SDL_Environment * env, char const * name, char const * value, bool overwrite)} */
    public static @NativeType("bool") boolean SDL_SetEnvironmentVariable(@NativeType("SDL_Environment *") long env, @NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer value, @NativeType("bool") boolean overwrite) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(value);
        }
        return $.SetEnvironmentVariable(env, memAddress(name), memAddress(value), overwrite);
    }

    /** {@code bool SDL_SetEnvironmentVariable(SDL_Environment * env, char const * name, char const * value, bool overwrite)} */
    public static @NativeType("bool") boolean SDL_SetEnvironmentVariable(@NativeType("SDL_Environment *") long env, @NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence value, @NativeType("bool") boolean overwrite) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8(value, true);
            var valueEncoded = stack.getPointerAddress();
            return $.SetEnvironmentVariable(env, nameEncoded, valueEncoded, overwrite);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_UnsetEnvironmentVariable ] ---

    /** {@code bool SDL_UnsetEnvironmentVariable(SDL_Environment * env, char const * name)} */
    public static @NativeType("bool") boolean SDL_UnsetEnvironmentVariable(@NativeType("SDL_Environment *") long env, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.UnsetEnvironmentVariable(env, memAddress(name));
    }

    /** {@code bool SDL_UnsetEnvironmentVariable(SDL_Environment * env, char const * name)} */
    public static @NativeType("bool") boolean SDL_UnsetEnvironmentVariable(@NativeType("SDL_Environment *") long env, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.UnsetEnvironmentVariable(env, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_DestroyEnvironment ] ---

    /** {@code void SDL_DestroyEnvironment(SDL_Environment * env)} */
    public static void SDL_DestroyEnvironment(@NativeType("SDL_Environment *") long env) {
        $.DestroyEnvironment(env);
    }

    // --- [ SDL_getenv ] ---

    /** {@code char const * SDL_getenv(char const * name)} */
    public static @Nullable @NativeType("char const *") String SDL_getenv(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        var __result = $.getenv(memAddress(name));
        return memUTF8Safe(__result);
    }

    /** {@code char const * SDL_getenv(char const * name)} */
    public static @Nullable @NativeType("char const *") String SDL_getenv(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            var __result = $.getenv(nameEncoded);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_getenv_unsafe ] ---

    /** {@code char const * SDL_getenv_unsafe(char const * name)} */
    public static @Nullable @NativeType("char const *") String SDL_getenv_unsafe(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        var __result = $.getenv_unsafe(memAddress(name));
        return memUTF8Safe(__result);
    }

    /** {@code char const * SDL_getenv_unsafe(char const * name)} */
    public static @Nullable @NativeType("char const *") String SDL_getenv_unsafe(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            var __result = $.getenv_unsafe(nameEncoded);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_setenv_unsafe ] ---

    /** {@code int SDL_setenv_unsafe(char const * name, char const * value, int overwrite)} */
    public static int SDL_setenv_unsafe(@NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer value, int overwrite) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(value);
        }
        return $.setenv_unsafe(memAddress(name), memAddress(value), overwrite);
    }

    /** {@code int SDL_setenv_unsafe(char const * name, char const * value, int overwrite)} */
    public static int SDL_setenv_unsafe(@NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence value, int overwrite) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8(value, true);
            var valueEncoded = stack.getPointerAddress();
            return $.setenv_unsafe(nameEncoded, valueEncoded, overwrite);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_unsetenv_unsafe ] ---

    /** {@code int SDL_unsetenv_unsafe(char const * name)} */
    public static int SDL_unsetenv_unsafe(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.unsetenv_unsafe(memAddress(name));
    }

    /** {@code int SDL_unsetenv_unsafe(char const * name)} */
    public static int SDL_unsetenv_unsafe(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.unsetenv_unsafe(nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_qsort ] ---

    /** {@code void SDL_qsort(void * base, size_t nmemb, size_t size, SDL_CompareCallback compare)} */
    public static void SDL_qsort(@NativeType("void *") ByteBuffer base, @NativeType("size_t") long nmemb, @NativeType("size_t") long size, SDL_CompareCallback compare) {
        if (CHECKS) {
            check(base, nmemb * size);
        }
        $.qsort(memAddress(base), nmemb, size, compare.address());
    }

    // --- [ SDL_bsearch ] ---

    /** {@code void * SDL_bsearch(void const * key, void const * base, size_t nmemb, size_t size, SDL_CompareCallback compare)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_bsearch(@NativeType("void const *") ByteBuffer key, @NativeType("void const *") ByteBuffer base, @NativeType("size_t") long nmemb, @NativeType("size_t") long size, SDL_CompareCallback compare) {
        if (CHECKS) {
            check(key, size);
            check(base, nmemb * size);
        }
        var __result = $.bsearch(memAddress(key), memAddress(base), nmemb, size, compare.address());
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ SDL_qsort_r ] ---

    /** {@code void SDL_qsort_r(void * base, size_t nmemb, size_t size, SDL_CompareCallback_r compare, void * userdata)} */
    public static void SDL_qsort_r(@NativeType("void *") ByteBuffer base, @NativeType("size_t") long nmemb, @NativeType("size_t") long size, SDL_CompareCallback_r compare, @NativeType("void *") long userdata) {
        if (CHECKS) {
            check(base, nmemb * size);
        }
        $.qsort_r(memAddress(base), nmemb, size, compare.address(), userdata);
    }

    // --- [ SDL_bsearch_r ] ---

    /** {@code void * SDL_bsearch_r(void const * key, void const * base, size_t nmemb, size_t size, SDL_CompareCallback_r compare, void * userdata)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_bsearch_r(@NativeType("void const *") ByteBuffer key, @NativeType("void const *") ByteBuffer base, @NativeType("size_t") long nmemb, @NativeType("size_t") long size, SDL_CompareCallback_r compare, @NativeType("void *") long userdata) {
        if (CHECKS) {
            check(key, size);
            check(base, nmemb * size);
        }
        var __result = $.bsearch_r(memAddress(key), memAddress(base), nmemb, size, compare.address(), userdata);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ SDL_crc16 ] ---

    /** {@code Uint16 SDL_crc16(Uint16 crc, void const * data, size_t len)} */
    public static @NativeType("Uint16") short SDL_crc16(@NativeType("Uint16") short crc, @NativeType("void const *") ByteBuffer data) {
        return $.crc16(crc, memAddress(data), (long)data.remaining());
    }

    // --- [ SDL_crc32 ] ---

    /** {@code Uint32 SDL_crc32(Uint32 crc, void const * data, size_t len)} */
    public static @NativeType("Uint32") int SDL_crc32(@NativeType("Uint32") int crc, @NativeType("void const *") ByteBuffer data) {
        return $.crc32(crc, memAddress(data), (long)data.remaining());
    }

    // --- [ SDL_murmur3_32 ] ---

    /** {@code Uint32 SDL_murmur3_32(void const * data, size_t len, Uint32 seed)} */
    public static @NativeType("Uint32") int SDL_murmur3_32(@NativeType("void const *") ByteBuffer data, @NativeType("Uint32") int seed) {
        return $.murmur3_32(memAddress(data), (long)data.remaining(), seed);
    }

    // --- [ SDL_memset4 ] ---

    /** {@code void * SDL_memset4(void * dst, Uint32 val, size_t dwords)} */
    public static @NativeType("void *") long SDL_memset4(@NativeType("void *") ByteBuffer dst, @NativeType("Uint32") int val) {
        return $.memset4(memAddress(dst), val, Integer.toUnsignedLong(dst.remaining()) >> 2);
    }

    /** {@code void * SDL_memset4(void * dst, Uint32 val, size_t dwords)} */
    public static @NativeType("void *") long SDL_memset4(@NativeType("void *") IntBuffer dst, @NativeType("Uint32") int val) {
        return $.memset4(memAddress(dst), val, Integer.toUnsignedLong(dst.remaining()));
    }

    // --- [ SDL_memcmp ] ---

    /** {@code int SDL_memcmp(void const * s1, void const * s2, size_t len)} */
    public static int SDL_memcmp(@NativeType("void const *") ByteBuffer s1, @NativeType("void const *") ByteBuffer s2) {
        if (CHECKS) {
            check(s2, s1.remaining());
        }
        return $.memcmp(memAddress(s1), memAddress(s2), (long)s1.remaining());
    }

    // --- [ SDL_srand ] ---

    /** {@code void SDL_srand(Uint64 seed)} */
    public static void SDL_srand(@NativeType("Uint64") long seed) {
        $.srand(seed);
    }

    // --- [ SDL_rand ] ---

    /** {@code Sint32 SDL_rand(Sint32 n)} */
    public static @NativeType("Sint32") int SDL_rand(@NativeType("Sint32") int n) {
        return $.rand(n);
    }

    // --- [ SDL_randf ] ---

    /** {@code float SDL_randf(void)} */
    public static float SDL_randf() {
        return $.randf();
    }

    // --- [ SDL_rand_bits ] ---

    /** {@code Uint32 SDL_rand_bits(void)} */
    public static @NativeType("Uint32") int SDL_rand_bits() {
        return $.rand_bits();
    }

    // --- [ SDL_rand_r ] ---

    /** {@code Sint32 SDL_rand_r(Uint64 * state, Sint32 n)} */
    public static @NativeType("Sint32") int SDL_rand_r(@NativeType("Uint64 *") LongBuffer state, @NativeType("Sint32") int n) {
        if (CHECKS) {
            check(state, 1);
        }
        return $.rand_r(memAddress(state), n);
    }

    // --- [ SDL_randf_r ] ---

    /** {@code float SDL_randf_r(Uint64 * state)} */
    public static float SDL_randf_r(@NativeType("Uint64 *") LongBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        return $.randf_r(memAddress(state));
    }

    // --- [ SDL_rand_bits_r ] ---

    /** {@code Uint32 SDL_rand_bits_r(Uint64 * state)} */
    public static @NativeType("Uint32") int SDL_rand_bits_r(@NativeType("Uint64 *") LongBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        return $.rand_bits_r(memAddress(state));
    }

    // --- [ SDL_FOURCC ] ---

    /** {@code uint32_t SDL_FOURCC(uint8_t A, uint8_t B, uint8_t C, uint8_t D)} */
    public static @NativeType("uint32_t") int SDL_FOURCC(@NativeType("uint8_t") byte A, @NativeType("uint8_t") byte B, @NativeType("uint8_t") byte C, @NativeType("uint8_t") byte D) {
        return ((A & 0xFF) << 0) | ((B & 0xFF) << 8) | ((C & 0xFF) << 16) | ((D & 0xFF) << 24);
    }

}