/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.xxhash;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class XXHash {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary XXHASH = new SharedLibrary.Delegate(Library.loadNative(XXHash.class, "org.lwjgl.xxhash", Configuration.XXHASH_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_xxhash")), true)) {
        @Override
        public long getFunctionAddress(ByteBuffer functionName) {
            return getFunctionAddress(memASCII(memAddress(functionName)));
        }

        @Override
        public long getFunctionAddress(CharSequence functionName) {
            // Prefer upstream dispatch entry points when the library provides them.
            long address = functionName.toString().startsWith("XXH3_") ? library.getFunctionAddress(functionName + "_dispatch") : NULL;
            return address == NULL ? library.getFunctionAddress(functionName) : address;
        }
    };

    static { apiSetupAllocator(XXHASH); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(XXHASH, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("XXH")
    public interface Binding {
        @FFMNoPrefix
        int XXH32(@FFMNullable @FFMPointer long input, long length, @FFMUnsigned int seed);
        @FFMNoPrefix
        @FFMPointer long XXH32_createState();
        @FFMNoPrefix
        int XXH32_freeState(@FFMPointer long statePtr);
        @FFMNoPrefix
        void XXH32_copyState(@FFMPointer long dst_state, @FFMPointer long src_state);
        @FFMNoPrefix
        int XXH32_reset(@FFMPointer long statePtr, @FFMUnsigned int seed);
        @FFMNoPrefix
        int XXH32_update(@FFMPointer long statePtr, @FFMNullable @FFMPointer long input, long length);
        @FFMNoPrefix
        int XXH32_digest(@FFMPointer long statePtr);
        @FFMNoPrefix
        void XXH32_canonicalFromHash(@FFMPointer long dst, @FFMUnsigned int hash);
        @FFMNoPrefix
        int XXH32_hashFromCanonical(@FFMPointer long src);
        @FFMNoPrefix
        long XXH64(@FFMNullable @FFMPointer long input, long length, long seed);
        @FFMNoPrefix
        @FFMPointer long XXH64_createState();
        @FFMNoPrefix
        int XXH64_freeState(@FFMPointer long statePtr);
        @FFMNoPrefix
        void XXH64_copyState(@FFMPointer long dst_state, @FFMPointer long src_state);
        @FFMNoPrefix
        int XXH64_reset(@FFMPointer long statePtr, long seed);
        @FFMNoPrefix
        int XXH64_update(@FFMPointer long statePtr, @FFMNullable @FFMPointer long input, long length);
        @FFMNoPrefix
        long XXH64_digest(@FFMPointer long statePtr);
        @FFMNoPrefix
        void XXH64_canonicalFromHash(@FFMPointer long dst, long hash);
        @FFMNoPrefix
        long XXH64_hashFromCanonical(@FFMPointer long src);
        @FFMNoPrefix
        long XXH3_64bits(@FFMPointer long data, long len);
        @FFMNoPrefix
        long XXH3_64bits_withSeed(@FFMPointer long data, long len, long seed);
        @FFMNoPrefix
        long XXH3_64bits_withSecret(@FFMPointer long data, long len, @FFMPointer long secret, long secretSize);
        @FFMNoPrefix
        @FFMPointer long XXH3_createState();
        @FFMNoPrefix
        int XXH3_freeState(@FFMPointer long statePtr);
        @FFMNoPrefix
        void XXH3_copyState(@FFMPointer long dst_state, @FFMPointer long srct_state);
        @FFMNoPrefix
        int XXH3_64bits_reset(@FFMPointer long statePtr);
        @FFMNoPrefix
        int XXH3_64bits_reset_withSeed(@FFMPointer long statePtr, long seed);
        @FFMNoPrefix
        int XXH3_64bits_reset_withSecret(@FFMPointer long statePtr, @FFMPointer long secret, long secretSize);
        @FFMNoPrefix
        int XXH3_64bits_update(@FFMPointer long statePtr, @FFMNullable @FFMPointer long input, long length);
        @FFMNoPrefix
        long XXH3_64bits_digest(@FFMPointer long statePtr);
        @FFMNoPrefix
        @FFMByValue XXH128Hash.FFM XXH3_128bits(SegmentAllocator __allocator, @FFMPointer long data, long len);
        @FFMNoPrefix
        @FFMByValue XXH128Hash.FFM XXH3_128bits_withSeed(SegmentAllocator __allocator, @FFMPointer long data, long len, long seed);
        @FFMNoPrefix
        @FFMByValue XXH128Hash.FFM XXH3_128bits_withSecret(SegmentAllocator __allocator, @FFMPointer long data, long len, @FFMPointer long secret, long secretSize);
        @FFMNoPrefix
        int XXH3_128bits_reset(@FFMPointer long statePtr);
        @FFMNoPrefix
        int XXH3_128bits_reset_withSeed(@FFMPointer long statePtr, long seed);
        @FFMNoPrefix
        int XXH3_128bits_reset_withSecret(@FFMPointer long statePtr, @FFMPointer long secret, long secretSize);
        @FFMNoPrefix
        int XXH3_128bits_update(@FFMPointer long statePtr, @FFMNullable @FFMPointer long input, long length);
        @FFMNoPrefix
        @FFMByValue XXH128Hash.FFM XXH3_128bits_digest(SegmentAllocator __allocator, @FFMPointer long statePtr);
        @FFMNoPrefix
        @FFMBooleanInt boolean XXH128_isEqual(@FFMByValue XXH128Hash.FFM h1, @FFMByValue XXH128Hash.FFM h2);
        @FFMNoPrefix
        int XXH128_cmp(@FFMPointer long h128_1, @FFMPointer long h128_2);
        @FFMNoPrefix
        void XXH128_canonicalFromHash(@FFMPointer long dst, @FFMByValue XXH128Hash.FFM hash);
        @FFMNoPrefix
        @FFMByValue XXH128Hash.FFM XXH128_hashFromCanonical(SegmentAllocator __allocator, @FFMPointer long src);
        @FFMName("XXH3_128bits_withSeed")
        @FFMByValue XXH128Hash.FFM XXH128(SegmentAllocator __allocator, @FFMPointer long data, long len, long seed);
        @FFMNoPrefix
        int XXH3_generateSecret(@FFMPointer long secretBuffer, long secretSize, @FFMNullable @FFMPointer long customSeed, long customSeedSize);
        @FFMNoPrefix
        void XXH3_generateSecret_fromSeed(@FFMPointer long secretBuffer, long seed);
        @FFMNoPrefix
        long XXH3_64bits_withSecretandSeed(@FFMNullable @FFMPointer long data, long len, @FFMPointer long secret, long secretSize, long seed);
        @FFMNoPrefix
        @FFMByValue XXH128Hash.FFM XXH3_128bits_withSecretandSeed(SegmentAllocator __allocator, @FFMNullable @FFMPointer long input, long length, @FFMPointer long secret, long secretSize, long seed);
        @FFMNoPrefix
        int XXH3_64bits_reset_withSecretandSeed(@FFMPointer long statePtr, @FFMPointer long secret, long secretSize, long seed64);
        @FFMNoPrefix
        int XXH3_128bits_reset_withSecretandSeed(@FFMPointer long statePtr, @FFMPointer long secret, long secretSize, long seed64);
    }

    /** Returns the xxhash {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return XXHASH;
    }

    public static final int
        XXH_OK    = 0,
        XXH_ERROR = 1;

    public static final int
        XXH_VERSION_MAJOR   = 0,
        XXH_VERSION_MINOR   = 8,
        XXH_VERSION_RELEASE = 3;

    public static final int XXH_VERSION_NUMBER = (XXH_VERSION_MAJOR *100*100 + XXH_VERSION_MINOR *100 + XXH_VERSION_RELEASE);

    public static final int
        XXH3_SECRET_SIZE_MIN     = 0x88,
        XXH3_INTERNALBUFFER_SIZE = 256,
        XXH3_SECRET_DEFAULT_SIZE = 192,
        XXH3_MIDSIZE_MAX         = 240;

    protected XXHash() {
        throw new UnsupportedOperationException();
    }

    // --- [ XXH32 ] ---

    /** {@code XXH32_hash_t XXH32(void const * input, size_t length, XXH32_hash_t seed)} */
    public static @NativeType("XXH32_hash_t") int XXH32(@Nullable @NativeType("void const *") ByteBuffer input, @NativeType("XXH32_hash_t") int seed) {
        return $.XXH32(memAddressSafe(input), (long)remainingSafe(input), seed);
    }

    // --- [ XXH32_createState ] ---

    /** {@code XXH32_state_t * XXH32_createState(void)} */
    public static @Nullable @NativeType("XXH32_state_t *") XXH32State XXH32_createState() {
        var __result = $.XXH32_createState();
        return XXH32State.createSafe(__result);
    }

    // --- [ XXH32_freeState ] ---

    /** {@code XXH_errorcode XXH32_freeState(XXH32_state_t * statePtr)} */
    public static @NativeType("XXH_errorcode") int XXH32_freeState(@NativeType("XXH32_state_t *") XXH32State statePtr) {
        return $.XXH32_freeState(statePtr.address());
    }

    // --- [ XXH32_copyState ] ---

    /** {@code void XXH32_copyState(XXH32_state_t * dst_state, XXH32_state_t const * src_state)} */
    public static void XXH32_copyState(@NativeType("XXH32_state_t *") XXH32State dst_state, @NativeType("XXH32_state_t const *") XXH32State src_state) {
        $.XXH32_copyState(dst_state.address(), src_state.address());
    }

    // --- [ XXH32_reset ] ---

    /** {@code XXH_errorcode XXH32_reset(XXH32_state_t * statePtr, XXH32_hash_t seed)} */
    public static @NativeType("XXH_errorcode") int XXH32_reset(@NativeType("XXH32_state_t *") XXH32State statePtr, @NativeType("XXH32_hash_t") int seed) {
        return $.XXH32_reset(statePtr.address(), seed);
    }

    // --- [ XXH32_update ] ---

    /** {@code XXH_errorcode XXH32_update(XXH32_state_t * statePtr, void const * input, size_t length)} */
    public static @NativeType("XXH_errorcode") int XXH32_update(@NativeType("XXH32_state_t *") XXH32State statePtr, @Nullable @NativeType("void const *") ByteBuffer input) {
        return $.XXH32_update(statePtr.address(), memAddressSafe(input), (long)remainingSafe(input));
    }

    // --- [ XXH32_digest ] ---

    /** {@code XXH32_hash_t XXH32_digest(XXH32_state_t const * statePtr)} */
    public static @NativeType("XXH32_hash_t") int XXH32_digest(@NativeType("XXH32_state_t const *") XXH32State statePtr) {
        return $.XXH32_digest(statePtr.address());
    }

    // --- [ XXH32_canonicalFromHash ] ---

    /** {@code void XXH32_canonicalFromHash(XXH32_canonical_t * dst, XXH32_hash_t hash)} */
    public static void XXH32_canonicalFromHash(@NativeType("XXH32_canonical_t *") XXH32Canonical dst, @NativeType("XXH32_hash_t") int hash) {
        $.XXH32_canonicalFromHash(dst.address(), hash);
    }

    // --- [ XXH32_hashFromCanonical ] ---

    /** {@code XXH32_hash_t XXH32_hashFromCanonical(XXH32_canonical_t const * src)} */
    public static @NativeType("XXH32_hash_t") int XXH32_hashFromCanonical(@NativeType("XXH32_canonical_t const *") XXH32Canonical src) {
        return $.XXH32_hashFromCanonical(src.address());
    }

    // --- [ XXH64 ] ---

    /** {@code XXH64_hash_t XXH64(void const * input, size_t length, XXH64_hash_t seed)} */
    public static @NativeType("XXH64_hash_t") long XXH64(@Nullable @NativeType("void const *") ByteBuffer input, @NativeType("XXH64_hash_t") long seed) {
        return $.XXH64(memAddressSafe(input), (long)remainingSafe(input), seed);
    }

    // --- [ XXH64_createState ] ---

    /** {@code XXH64_state_t * XXH64_createState(void)} */
    public static @Nullable @NativeType("XXH64_state_t *") XXH64State XXH64_createState() {
        var __result = $.XXH64_createState();
        return XXH64State.createSafe(__result);
    }

    // --- [ XXH64_freeState ] ---

    /** {@code XXH_errorcode XXH64_freeState(XXH64_state_t * statePtr)} */
    public static @NativeType("XXH_errorcode") int XXH64_freeState(@NativeType("XXH64_state_t *") XXH64State statePtr) {
        return $.XXH64_freeState(statePtr.address());
    }

    // --- [ XXH64_copyState ] ---

    /** {@code void XXH64_copyState(XXH64_state_t * dst_state, XXH64_state_t const * src_state)} */
    public static void XXH64_copyState(@NativeType("XXH64_state_t *") XXH64State dst_state, @NativeType("XXH64_state_t const *") XXH64State src_state) {
        $.XXH64_copyState(dst_state.address(), src_state.address());
    }

    // --- [ XXH64_reset ] ---

    /** {@code XXH_errorcode XXH64_reset(XXH64_state_t * statePtr, XXH64_hash_t seed)} */
    public static @NativeType("XXH_errorcode") int XXH64_reset(@NativeType("XXH64_state_t *") XXH64State statePtr, @NativeType("XXH64_hash_t") long seed) {
        return $.XXH64_reset(statePtr.address(), seed);
    }

    // --- [ XXH64_update ] ---

    /** {@code XXH_errorcode XXH64_update(XXH64_state_t * statePtr, void const * input, size_t length)} */
    public static @NativeType("XXH_errorcode") int XXH64_update(@NativeType("XXH64_state_t *") XXH64State statePtr, @Nullable @NativeType("void const *") ByteBuffer input) {
        return $.XXH64_update(statePtr.address(), memAddressSafe(input), (long)remainingSafe(input));
    }

    // --- [ XXH64_digest ] ---

    /** {@code XXH64_hash_t XXH64_digest(XXH64_state_t const * statePtr)} */
    public static @NativeType("XXH64_hash_t") long XXH64_digest(@NativeType("XXH64_state_t const *") XXH64State statePtr) {
        return $.XXH64_digest(statePtr.address());
    }

    // --- [ XXH64_canonicalFromHash ] ---

    /** {@code void XXH64_canonicalFromHash(XXH64_canonical_t * dst, XXH64_hash_t hash)} */
    public static void XXH64_canonicalFromHash(@NativeType("XXH64_canonical_t *") XXH64Canonical dst, @NativeType("XXH64_hash_t") long hash) {
        $.XXH64_canonicalFromHash(dst.address(), hash);
    }

    // --- [ XXH64_hashFromCanonical ] ---

    /** {@code XXH64_hash_t XXH64_hashFromCanonical(XXH64_canonical_t const * src)} */
    public static @NativeType("XXH64_hash_t") long XXH64_hashFromCanonical(@NativeType("XXH64_canonical_t const *") XXH64Canonical src) {
        return $.XXH64_hashFromCanonical(src.address());
    }

    // --- [ XXH3_64bits ] ---

    /** {@code XXH64_hash_t XXH3_64bits(void const * data, size_t len)} */
    public static @NativeType("XXH64_hash_t") long XXH3_64bits(@NativeType("void const *") ByteBuffer data) {
        return $.XXH3_64bits(memAddress(data), (long)data.remaining());
    }

    // --- [ XXH3_64bits_withSeed ] ---

    /** {@code XXH64_hash_t XXH3_64bits_withSeed(void const * data, size_t len, XXH64_hash_t seed)} */
    public static @NativeType("XXH64_hash_t") long XXH3_64bits_withSeed(@NativeType("void const *") ByteBuffer data, @NativeType("XXH64_hash_t") long seed) {
        return $.XXH3_64bits_withSeed(memAddress(data), (long)data.remaining(), seed);
    }

    // --- [ XXH3_64bits_withSecret ] ---

    /** {@code XXH64_hash_t XXH3_64bits_withSecret(void const * data, size_t len, void const * secret, size_t secretSize)} */
    public static @NativeType("XXH64_hash_t") long XXH3_64bits_withSecret(@NativeType("void const *") ByteBuffer data, @NativeType("void const *") ByteBuffer secret) {
        if (CHECKS) {
            check(secret, XXH3_SECRET_SIZE_MIN);
        }
        return $.XXH3_64bits_withSecret(memAddress(data), (long)data.remaining(), memAddress(secret), (long)secret.remaining());
    }

    // --- [ XXH3_createState ] ---

    /** {@code XXH3_state_t * XXH3_createState(void)} */
    public static @Nullable @NativeType("XXH3_state_t *") XXH3State XXH3_createState() {
        var __result = $.XXH3_createState();
        return XXH3State.createSafe(__result);
    }

    // --- [ XXH3_freeState ] ---

    /** {@code XXH_errorcode XXH3_freeState(XXH3_state_t * statePtr)} */
    public static @NativeType("XXH_errorcode") int XXH3_freeState(@NativeType("XXH3_state_t *") XXH3State statePtr) {
        return $.XXH3_freeState(statePtr.address());
    }

    // --- [ XXH3_copyState ] ---

    /** {@code void XXH3_copyState(XXH3_state_t * dst_state, XXH3_state_t const * srct_state)} */
    public static void XXH3_copyState(@NativeType("XXH3_state_t *") XXH3State dst_state, @NativeType("XXH3_state_t const *") XXH3State srct_state) {
        $.XXH3_copyState(dst_state.address(), srct_state.address());
    }

    // --- [ XXH3_64bits_reset ] ---

    /** {@code XXH_errorcode XXH3_64bits_reset(XXH3_state_t * statePtr)} */
    public static @NativeType("XXH_errorcode") int XXH3_64bits_reset(@NativeType("XXH3_state_t *") XXH3State statePtr) {
        return $.XXH3_64bits_reset(statePtr.address());
    }

    // --- [ XXH3_64bits_reset_withSeed ] ---

    /** {@code XXH_errorcode XXH3_64bits_reset_withSeed(XXH3_state_t * statePtr, XXH64_hash_t seed)} */
    public static @NativeType("XXH_errorcode") int XXH3_64bits_reset_withSeed(@NativeType("XXH3_state_t *") XXH3State statePtr, @NativeType("XXH64_hash_t") long seed) {
        return $.XXH3_64bits_reset_withSeed(statePtr.address(), seed);
    }

    // --- [ XXH3_64bits_reset_withSecret ] ---

    /** {@code XXH_errorcode XXH3_64bits_reset_withSecret(XXH3_state_t * statePtr, void const * secret, size_t secretSize)} */
    public static @NativeType("XXH_errorcode") int XXH3_64bits_reset_withSecret(@NativeType("XXH3_state_t *") XXH3State statePtr, @NativeType("void const *") ByteBuffer secret) {
        if (CHECKS) {
            check(secret, XXH3_SECRET_SIZE_MIN);
        }
        return $.XXH3_64bits_reset_withSecret(statePtr.address(), memAddress(secret), (long)secret.remaining());
    }

    // --- [ XXH3_64bits_update ] ---

    /** {@code XXH_errorcode XXH3_64bits_update(XXH3_state_t * statePtr, void const * input, size_t length)} */
    public static @NativeType("XXH_errorcode") int XXH3_64bits_update(@NativeType("XXH3_state_t *") XXH3State statePtr, @Nullable @NativeType("void const *") ByteBuffer input) {
        return $.XXH3_64bits_update(statePtr.address(), memAddressSafe(input), (long)remainingSafe(input));
    }

    // --- [ XXH3_64bits_digest ] ---

    /** {@code XXH64_hash_t XXH3_64bits_digest(XXH3_state_t const * statePtr)} */
    public static @NativeType("XXH64_hash_t") long XXH3_64bits_digest(@NativeType("XXH3_state_t const *") XXH3State statePtr) {
        return $.XXH3_64bits_digest(statePtr.address());
    }

    // --- [ XXH3_128bits ] ---

    /** {@code XXH128_hash_t XXH3_128bits(void const * data, size_t len)} */
    public static void nXXH3_128bits(long data, long len, long __result) {
        $.XXH3_128bits((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), data, len);
    }

    /** {@code XXH128_hash_t XXH3_128bits(void const * data, size_t len)} */
    public static @NativeType("XXH128_hash_t") XXH128Hash XXH3_128bits(@NativeType("void const *") ByteBuffer data, @NativeType("XXH128_hash_t") XXH128Hash __result) {
        nXXH3_128bits(memAddress(data), data.remaining(), __result.address());
        return __result;
    }

    // --- [ XXH3_128bits_withSeed ] ---

    /** {@code XXH128_hash_t XXH3_128bits_withSeed(void const * data, size_t len, XXH64_hash_t seed)} */
    public static void nXXH3_128bits_withSeed(long data, long len, long seed, long __result) {
        $.XXH3_128bits_withSeed((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), data, len, seed);
    }

    /** {@code XXH128_hash_t XXH3_128bits_withSeed(void const * data, size_t len, XXH64_hash_t seed)} */
    public static @NativeType("XXH128_hash_t") XXH128Hash XXH3_128bits_withSeed(@NativeType("void const *") ByteBuffer data, @NativeType("XXH64_hash_t") long seed, @NativeType("XXH128_hash_t") XXH128Hash __result) {
        nXXH3_128bits_withSeed(memAddress(data), data.remaining(), seed, __result.address());
        return __result;
    }

    // --- [ XXH3_128bits_withSecret ] ---

    /** {@code XXH128_hash_t XXH3_128bits_withSecret(void const * data, size_t len, void const * secret, size_t secretSize)} */
    public static void nXXH3_128bits_withSecret(long data, long len, long secret, long secretSize, long __result) {
        $.XXH3_128bits_withSecret((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), data, len, secret, secretSize);
    }

    /** {@code XXH128_hash_t XXH3_128bits_withSecret(void const * data, size_t len, void const * secret, size_t secretSize)} */
    public static @NativeType("XXH128_hash_t") XXH128Hash XXH3_128bits_withSecret(@NativeType("void const *") ByteBuffer data, @NativeType("void const *") ByteBuffer secret, @NativeType("XXH128_hash_t") XXH128Hash __result) {
        if (CHECKS) {
            check(secret, XXH3_SECRET_SIZE_MIN);
        }
        nXXH3_128bits_withSecret(memAddress(data), data.remaining(), memAddress(secret), secret.remaining(), __result.address());
        return __result;
    }

    // --- [ XXH3_128bits_reset ] ---

    /** {@code XXH_errorcode XXH3_128bits_reset(XXH3_state_t * statePtr)} */
    public static @NativeType("XXH_errorcode") int XXH3_128bits_reset(@NativeType("XXH3_state_t *") XXH3State statePtr) {
        return $.XXH3_128bits_reset(statePtr.address());
    }

    // --- [ XXH3_128bits_reset_withSeed ] ---

    /** {@code XXH_errorcode XXH3_128bits_reset_withSeed(XXH3_state_t * statePtr, XXH64_hash_t seed)} */
    public static @NativeType("XXH_errorcode") int XXH3_128bits_reset_withSeed(@NativeType("XXH3_state_t *") XXH3State statePtr, @NativeType("XXH64_hash_t") long seed) {
        return $.XXH3_128bits_reset_withSeed(statePtr.address(), seed);
    }

    // --- [ XXH3_128bits_reset_withSecret ] ---

    /** {@code XXH_errorcode XXH3_128bits_reset_withSecret(XXH3_state_t * statePtr, void const * secret, size_t secretSize)} */
    public static @NativeType("XXH_errorcode") int XXH3_128bits_reset_withSecret(@NativeType("XXH3_state_t *") XXH3State statePtr, @NativeType("void const *") ByteBuffer secret) {
        if (CHECKS) {
            check(secret, XXH3_SECRET_SIZE_MIN);
        }
        return $.XXH3_128bits_reset_withSecret(statePtr.address(), memAddress(secret), (long)secret.remaining());
    }

    // --- [ XXH3_128bits_update ] ---

    /** {@code XXH_errorcode XXH3_128bits_update(XXH3_state_t * statePtr, void const * input, size_t length)} */
    public static @NativeType("XXH_errorcode") int XXH3_128bits_update(@NativeType("XXH3_state_t *") XXH3State statePtr, @Nullable @NativeType("void const *") ByteBuffer input) {
        return $.XXH3_128bits_update(statePtr.address(), memAddressSafe(input), (long)remainingSafe(input));
    }

    // --- [ XXH3_128bits_digest ] ---

    /** {@code XXH128_hash_t XXH3_128bits_digest(XXH3_state_t const * statePtr)} */
    public static void nXXH3_128bits_digest(long statePtr, long __result) {
        $.XXH3_128bits_digest((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), statePtr);
    }

    /** {@code XXH128_hash_t XXH3_128bits_digest(XXH3_state_t const * statePtr)} */
    public static @NativeType("XXH128_hash_t") XXH128Hash XXH3_128bits_digest(@NativeType("XXH3_state_t const *") XXH3State statePtr, @NativeType("XXH128_hash_t") XXH128Hash __result) {
        nXXH3_128bits_digest(statePtr.address(), __result.address());
        return __result;
    }

    // --- [ XXH128_isEqual ] ---

    /** {@code int XXH128_isEqual(XXH128_hash_t h1, XXH128_hash_t h2)} */
    public static int nXXH128_isEqual(long h1, long h2) {
        return $.XXH128_isEqual(XXH128Hash.$.ofAddress(h1), XXH128Hash.$.ofAddress(h2)) ? 1 : 0;
    }

    /** {@code int XXH128_isEqual(XXH128_hash_t h1, XXH128_hash_t h2)} */
    public static @NativeType("int") boolean XXH128_isEqual(@NativeType("XXH128_hash_t") XXH128Hash h1, @NativeType("XXH128_hash_t") XXH128Hash h2) {
        return nXXH128_isEqual(h1.address(), h2.address()) != 0;
    }

    // --- [ XXH128_cmp ] ---

    /** {@code int XXH128_cmp(void const * h128_1, void const * h128_2)} */
    public static int XXH128_cmp(@NativeType("void const *") ByteBuffer h128_1, @NativeType("void const *") ByteBuffer h128_2) {
        if (CHECKS) {
            check(h128_1, XXH128Hash.SIZEOF);
            check(h128_2, XXH128Hash.SIZEOF);
        }
        return $.XXH128_cmp(memAddress(h128_1), memAddress(h128_2));
    }

    // --- [ XXH128_canonicalFromHash ] ---

    /** {@code void XXH128_canonicalFromHash(XXH128_canonical_t * dst, XXH128_hash_t hash)} */
    public static void nXXH128_canonicalFromHash(long dst, long hash) {
        $.XXH128_canonicalFromHash(dst, XXH128Hash.$.ofAddress(hash));
    }

    /** {@code void XXH128_canonicalFromHash(XXH128_canonical_t * dst, XXH128_hash_t hash)} */
    public static void XXH128_canonicalFromHash(@NativeType("XXH128_canonical_t *") XXH128Canonical dst, @NativeType("XXH128_hash_t") XXH128Hash hash) {
        nXXH128_canonicalFromHash(dst.address(), hash.address());
    }

    // --- [ XXH128_hashFromCanonical ] ---

    /** {@code XXH128_hash_t XXH128_hashFromCanonical(XXH128_canonical_t const * src)} */
    public static void nXXH128_hashFromCanonical(long src, long __result) {
        $.XXH128_hashFromCanonical((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), src);
    }

    /** {@code XXH128_hash_t XXH128_hashFromCanonical(XXH128_canonical_t const * src)} */
    public static @NativeType("XXH128_hash_t") XXH128Hash XXH128_hashFromCanonical(@NativeType("XXH128_canonical_t const *") XXH128Canonical src, @NativeType("XXH128_hash_t") XXH128Hash __result) {
        nXXH128_hashFromCanonical(src.address(), __result.address());
        return __result;
    }

    // --- [ XXH128 ] ---

    /** {@code XXH128_hash_t XXH128(void const * data, size_t len, XXH64_hash_t seed)} */
    public static void nXXH128(long data, long len, long seed, long __result) {
        $.XXH128((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), data, len, seed);
    }

    /** {@code XXH128_hash_t XXH128(void const * data, size_t len, XXH64_hash_t seed)} */
    public static @NativeType("XXH128_hash_t") XXH128Hash XXH128(@NativeType("void const *") ByteBuffer data, @NativeType("XXH64_hash_t") long seed, @NativeType("XXH128_hash_t") XXH128Hash __result) {
        nXXH128(memAddress(data), data.remaining(), seed, __result.address());
        return __result;
    }

    // --- [ XXH3_generateSecret ] ---

    /** {@code XXH_errorcode XXH3_generateSecret(void * secretBuffer, size_t secretSize, void const * customSeed, size_t customSeedSize)} */
    public static @NativeType("XXH_errorcode") int XXH3_generateSecret(@NativeType("void *") ByteBuffer secretBuffer, @Nullable @NativeType("void const *") ByteBuffer customSeed) {
        if (CHECKS) {
            check(secretBuffer, XXH3_SECRET_SIZE_MIN);
        }
        return $.XXH3_generateSecret(memAddress(secretBuffer), (long)secretBuffer.remaining(), memAddressSafe(customSeed), (long)remainingSafe(customSeed));
    }

    // --- [ XXH3_generateSecret_fromSeed ] ---

    /** {@code void XXH3_generateSecret_fromSeed(void * secretBuffer, XXH64_hash_t seed)} */
    public static void XXH3_generateSecret_fromSeed(@NativeType("void *") ByteBuffer secretBuffer, @NativeType("XXH64_hash_t") long seed) {
        if (CHECKS) {
            check(secretBuffer, XXH3_SECRET_DEFAULT_SIZE);
        }
        $.XXH3_generateSecret_fromSeed(memAddress(secretBuffer), seed);
    }

    // --- [ XXH3_64bits_withSecretandSeed ] ---

    /** {@code XXH64_hash_t XXH3_64bits_withSecretandSeed(void const * data, size_t len, void const * secret, size_t secretSize, XXH64_hash_t seed)} */
    public static @NativeType("XXH64_hash_t") long XXH3_64bits_withSecretandSeed(@Nullable @NativeType("void const *") ByteBuffer data, @NativeType("void const *") ByteBuffer secret, @NativeType("XXH64_hash_t") long seed) {
        if (CHECKS) {
            check(secret, XXH3_SECRET_SIZE_MIN);
        }
        return $.XXH3_64bits_withSecretandSeed(memAddressSafe(data), (long)remainingSafe(data), memAddress(secret), (long)secret.remaining(), seed);
    }

    // --- [ XXH3_128bits_withSecretandSeed ] ---

    /** {@code XXH128_hash_t XXH3_128bits_withSecretandSeed(void const * input, size_t length, void const * secret, size_t secretSize, XXH64_hash_t seed)} */
    public static void nXXH3_128bits_withSecretandSeed(long input, long length, long secret, long secretSize, long seed, long __result) {
        $.XXH3_128bits_withSecretandSeed((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), input, length, secret, secretSize, seed);
    }

    /** {@code XXH128_hash_t XXH3_128bits_withSecretandSeed(void const * input, size_t length, void const * secret, size_t secretSize, XXH64_hash_t seed)} */
    public static @NativeType("XXH128_hash_t") XXH128Hash XXH3_128bits_withSecretandSeed(@Nullable @NativeType("void const *") ByteBuffer input, @NativeType("void const *") ByteBuffer secret, @NativeType("XXH64_hash_t") long seed, @NativeType("XXH128_hash_t") XXH128Hash __result) {
        if (CHECKS) {
            check(secret, XXH3_SECRET_SIZE_MIN);
        }
        nXXH3_128bits_withSecretandSeed(memAddressSafe(input), remainingSafe(input), memAddress(secret), secret.remaining(), seed, __result.address());
        return __result;
    }

    // --- [ XXH3_64bits_reset_withSecretandSeed ] ---

    /** {@code XXH_errorcode XXH3_64bits_reset_withSecretandSeed(XXH3_state_t * statePtr, void const * secret, size_t secretSize, XXH64_hash_t seed64)} */
    public static @NativeType("XXH_errorcode") int XXH3_64bits_reset_withSecretandSeed(@NativeType("XXH3_state_t *") XXH3State statePtr, @NativeType("void const *") ByteBuffer secret, @NativeType("XXH64_hash_t") long seed64) {
        if (CHECKS) {
            check(secret, XXH3_SECRET_SIZE_MIN);
        }
        return $.XXH3_64bits_reset_withSecretandSeed(statePtr.address(), memAddress(secret), (long)secret.remaining(), seed64);
    }

    // --- [ XXH3_128bits_reset_withSecretandSeed ] ---

    /** {@code XXH_errorcode XXH3_128bits_reset_withSecretandSeed(XXH3_state_t * statePtr, void const * secret, size_t secretSize, XXH64_hash_t seed64)} */
    public static @NativeType("XXH_errorcode") int XXH3_128bits_reset_withSecretandSeed(@NativeType("XXH3_state_t *") XXH3State statePtr, @NativeType("void const *") ByteBuffer secret, @NativeType("XXH64_hash_t") long seed64) {
        if (CHECKS) {
            check(secret, XXH3_SECRET_SIZE_MIN);
        }
        return $.XXH3_128bits_reset_withSecretandSeed(statePtr.address(), memAddress(secret), (long)secret.remaining(), seed64);
    }

    /** {@code void XXH3_INITSTATE(XXH3_state_t * statePtr)} */
    public static void nXXH3_INITSTATE(long statePtr) {
        memPutLong(statePtr + XXH3State.SEED, 0L);
        memPutAddress(statePtr + XXH3State.EXTSECRET, NULL);
    }

    /** {@code void XXH3_INITSTATE(XXH3_state_t * statePtr)} */
    public static void XXH3_INITSTATE(@NativeType("XXH3_state_t *") XXH3State statePtr) {
        nXXH3_INITSTATE(statePtr.address());
    }

}