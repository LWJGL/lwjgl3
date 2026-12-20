/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.jemalloc;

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

public class JEmalloc {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary JEMALLOC = Library.loadNative(JEmalloc.class, "org.lwjgl.jemalloc", Configuration.JEMALLOC_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("jemalloc")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(JEMALLOC, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("je_")
    public interface Binding {

        MemorySegment malloc_message = apiGetFunctionAddress(JEMALLOC, "je_malloc_message");
        @FFMPointer long malloc(long size);
        @FFMPointer long calloc(long num, long size);
        int posix_memalign(@FFMPointer long memptr, long alignment, long size);
        @FFMPointer long aligned_alloc(long alignment, long size);
        @FFMPointer long realloc(@FFMNullable @FFMPointer long ptr, long size);
        void free(@FFMNullable @FFMPointer long ptr);
        void free_sized(@FFMNullable @FFMPointer long ptr, long size);
        void free_aligned_sized(@FFMNullable @FFMPointer long ptr, long alignment, long size);
        @FFMPointer long mallocx(long size, int flags);
        @FFMPointer long rallocx(@FFMNullable @FFMPointer long ptr, long size, int flags);
        long xallocx(@FFMNullable @FFMPointer long ptr, long size, long extra, int flags);
        long sallocx(@FFMPointer long ptr, int flags);
        void dallocx(@FFMPointer long ptr, int flags);
        void sdallocx(@FFMPointer long ptr, long size, int flags);
        long nallocx(long size, int flags);
        int mallctl(@FFMPointer long name, @FFMNullable @FFMPointer long oldp, @FFMNullable @FFMPointer long oldlenp, @FFMNullable @FFMPointer long newp, long newlen);
        int mallctlnametomib(@FFMPointer long name, @FFMPointer long mibp, @FFMPointer long miblenp);
        int mallctlbymib(@FFMPointer long mib, long miblen, @FFMNullable @FFMPointer long oldp, @FFMNullable @FFMPointer long oldlenp, @FFMNullable @FFMPointer long newp, long newlen);
        void malloc_stats_print(@FFMNullable @FFMPointer long write_cb, @FFMNullable @FFMPointer long cbopaque, @FFMNullable @FFMPointer long opts);
        long malloc_usable_size(@FFMPointer long ptr);
    }

    /** Returns the jemalloc {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return JEMALLOC;
    }

    public static final int
        JEMALLOC_VERSION_MAJOR  = 5,
        JEMALLOC_VERSION_MINOR  = 4,
        JEMALLOC_VERSION_BUGFIX = 0,
        JEMALLOC_VERSION_NREV   = 0;

    public static final String JEMALLOC_VERSION_GID = "7a34f18502e7b222724097cdcd499b437d189acc";

    public static final String JEMALLOC_VERSION = JEMALLOC_VERSION_MAJOR + "." + JEMALLOC_VERSION_MINOR + "." + JEMALLOC_VERSION_BUGFIX + "-" + JEMALLOC_VERSION_NREV + "-g" + JEMALLOC_VERSION_GID;

    public static final int JEMALLOC_INFALLIBLE_NEW = 0;

    public static final int
        MALLOCX_ZERO        = 0x40,
        MALLOCX_TCACHE_NONE = MALLOCX_TCACHE(-1);

    public static final int
        MALLCTL_ARENAS_ALL       = 0x1000,
        MALLCTL_ARENAS_DESTROYED = 0x1001;

    public static final int
        EXTENT_ALLOC_FLAG_PINNED = 0x1,
        EXTENT_ALLOC_FLAG_MASK   = 0xFF;

    static {
        // Force jemalloc to initialize before anyone else uses it.
        // This avoids a dangerous race when the first jemalloc functions are called concurrently.
        if (Platform.get() == Platform.WINDOWS) {
            $.free($.malloc(8L));
        }
    }

    protected JEmalloc() {
        throw new UnsupportedOperationException();
    }

    // --- [ je_malloc_message ] ---

    /** {@code void (*) (void *, char const *) * je_malloc_message(void)} */
    public static @NativeType("void (*) (void *, char const *) *") PointerBuffer je_malloc_message() {
        var __result = Binding.malloc_message.address();
        return memPointerBuffer(__result, 1);
    }

    // --- [ je_malloc ] ---

    /** {@code void * je_malloc(size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer je_malloc(@NativeType("size_t") long size) {
        var __result = $.malloc(size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ je_calloc ] ---

    /** {@code void * je_calloc(size_t num, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer je_calloc(@NativeType("size_t") long num, @NativeType("size_t") long size) {
        var __result = $.calloc(num, size);
        return memByteBufferSafe(__result, (int)num * (int)size);
    }

    // --- [ je_posix_memalign ] ---

    /** {@code int je_posix_memalign(void ** memptr, size_t alignment, size_t size)} */
    public static int je_posix_memalign(@NativeType("void **") PointerBuffer memptr, @NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        if (CHECKS) {
            check(memptr, 1);
        }
        return $.posix_memalign(memAddress(memptr), alignment, size);
    }

    // --- [ je_aligned_alloc ] ---

    /** {@code void * je_aligned_alloc(size_t alignment, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer je_aligned_alloc(@NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        var __result = $.aligned_alloc(alignment, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ je_realloc ] ---

    /** {@code void * je_realloc(void * ptr, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer je_realloc(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long size) {
        var __result = $.realloc(memAddressSafe(ptr), size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ je_free ] ---

    /** {@code void je_free(void * ptr)} */
    public static void je_free(@Nullable @NativeType("void *") ByteBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void je_free(void * ptr)} */
    public static void je_free(@Nullable @NativeType("void *") ShortBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void je_free(void * ptr)} */
    public static void je_free(@Nullable @NativeType("void *") IntBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void je_free(void * ptr)} */
    public static void je_free(@Nullable @NativeType("void *") LongBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void je_free(void * ptr)} */
    public static void je_free(@Nullable @NativeType("void *") FloatBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void je_free(void * ptr)} */
    public static void je_free(@Nullable @NativeType("void *") DoubleBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void je_free(void * ptr)} */
    public static void je_free(@Nullable @NativeType("void *") PointerBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    // --- [ je_free_sized ] ---

    /** {@code void je_free_sized(void * ptr, size_t size)} */
    public static void je_free_sized(@Nullable @NativeType("void *") ByteBuffer ptr) {
        $.free_sized(memAddressSafe(ptr), (long)remainingSafe(ptr));
    }

    /** {@code void je_free_sized(void * ptr, size_t size)} */
    public static void je_free_sized(@Nullable @NativeType("void *") ShortBuffer ptr) {
        $.free_sized(memAddressSafe(ptr), Integer.toUnsignedLong(remainingSafe(ptr)) << 1);
    }

    /** {@code void je_free_sized(void * ptr, size_t size)} */
    public static void je_free_sized(@Nullable @NativeType("void *") IntBuffer ptr) {
        $.free_sized(memAddressSafe(ptr), Integer.toUnsignedLong(remainingSafe(ptr)) << 2);
    }

    /** {@code void je_free_sized(void * ptr, size_t size)} */
    public static void je_free_sized(@Nullable @NativeType("void *") LongBuffer ptr) {
        $.free_sized(memAddressSafe(ptr), Integer.toUnsignedLong(remainingSafe(ptr)) << 3);
    }

    /** {@code void je_free_sized(void * ptr, size_t size)} */
    public static void je_free_sized(@Nullable @NativeType("void *") FloatBuffer ptr) {
        $.free_sized(memAddressSafe(ptr), Integer.toUnsignedLong(remainingSafe(ptr)) << 2);
    }

    /** {@code void je_free_sized(void * ptr, size_t size)} */
    public static void je_free_sized(@Nullable @NativeType("void *") DoubleBuffer ptr) {
        $.free_sized(memAddressSafe(ptr), Integer.toUnsignedLong(remainingSafe(ptr)) << 3);
    }

    /** {@code void je_free_sized(void * ptr, size_t size)} */
    public static void je_free_sized(@Nullable @NativeType("void *") PointerBuffer ptr) {
        $.free_sized(memAddressSafe(ptr), Integer.toUnsignedLong(remainingSafe(ptr)) << POINTER_SHIFT);
    }

    // --- [ je_free_aligned_sized ] ---

    /** {@code void je_free_aligned_sized(void * ptr, size_t alignment, size_t size)} */
    public static void je_free_aligned_sized(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(ptr), alignment, (long)remainingSafe(ptr));
    }

    /** {@code void je_free_aligned_sized(void * ptr, size_t alignment, size_t size)} */
    public static void je_free_aligned_sized(@Nullable @NativeType("void *") ShortBuffer ptr, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(ptr), alignment, Integer.toUnsignedLong(remainingSafe(ptr)) << 1);
    }

    /** {@code void je_free_aligned_sized(void * ptr, size_t alignment, size_t size)} */
    public static void je_free_aligned_sized(@Nullable @NativeType("void *") IntBuffer ptr, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(ptr), alignment, Integer.toUnsignedLong(remainingSafe(ptr)) << 2);
    }

    /** {@code void je_free_aligned_sized(void * ptr, size_t alignment, size_t size)} */
    public static void je_free_aligned_sized(@Nullable @NativeType("void *") LongBuffer ptr, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(ptr), alignment, Integer.toUnsignedLong(remainingSafe(ptr)) << 3);
    }

    /** {@code void je_free_aligned_sized(void * ptr, size_t alignment, size_t size)} */
    public static void je_free_aligned_sized(@Nullable @NativeType("void *") FloatBuffer ptr, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(ptr), alignment, Integer.toUnsignedLong(remainingSafe(ptr)) << 2);
    }

    /** {@code void je_free_aligned_sized(void * ptr, size_t alignment, size_t size)} */
    public static void je_free_aligned_sized(@Nullable @NativeType("void *") DoubleBuffer ptr, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(ptr), alignment, Integer.toUnsignedLong(remainingSafe(ptr)) << 3);
    }

    /** {@code void je_free_aligned_sized(void * ptr, size_t alignment, size_t size)} */
    public static void je_free_aligned_sized(@Nullable @NativeType("void *") PointerBuffer ptr, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(ptr), alignment, Integer.toUnsignedLong(remainingSafe(ptr)) << POINTER_SHIFT);
    }

    // --- [ je_mallocx ] ---

    /** {@code void * je_mallocx(size_t size, int flags)} */
    public static @Nullable @NativeType("void *") ByteBuffer je_mallocx(@NativeType("size_t") long size, int flags) {
        var __result = $.mallocx(size, flags);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ je_rallocx ] ---

    /** {@code void * je_rallocx(void * ptr, size_t size, int flags)} */
    public static @Nullable @NativeType("void *") ByteBuffer je_rallocx(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long size, int flags) {
        var __result = $.rallocx(memAddressSafe(ptr), size, flags);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ je_xallocx ] ---

    /** {@code size_t je_xallocx(void * ptr, size_t size, size_t extra, int flags)} */
    public static @NativeType("size_t") long je_xallocx(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long size, @NativeType("size_t") long extra, int flags) {
        return $.xallocx(memAddressSafe(ptr), size, extra, flags);
    }

    // --- [ je_sallocx ] ---

    /** {@code size_t je_sallocx(void const * ptr, int flags)} */
    public static @NativeType("size_t") long je_sallocx(@NativeType("void const *") ByteBuffer ptr, int flags) {
        return $.sallocx(memAddress(ptr), flags);
    }

    // --- [ je_dallocx ] ---

    /** {@code void je_dallocx(void * ptr, int flags)} */
    public static void je_dallocx(@NativeType("void *") ByteBuffer ptr, int flags) {
        $.dallocx(memAddress(ptr), flags);
    }

    /** {@code void je_dallocx(void * ptr, int flags)} */
    public static void je_dallocx(@NativeType("void *") ShortBuffer ptr, int flags) {
        $.dallocx(memAddress(ptr), flags);
    }

    /** {@code void je_dallocx(void * ptr, int flags)} */
    public static void je_dallocx(@NativeType("void *") IntBuffer ptr, int flags) {
        $.dallocx(memAddress(ptr), flags);
    }

    /** {@code void je_dallocx(void * ptr, int flags)} */
    public static void je_dallocx(@NativeType("void *") LongBuffer ptr, int flags) {
        $.dallocx(memAddress(ptr), flags);
    }

    /** {@code void je_dallocx(void * ptr, int flags)} */
    public static void je_dallocx(@NativeType("void *") FloatBuffer ptr, int flags) {
        $.dallocx(memAddress(ptr), flags);
    }

    /** {@code void je_dallocx(void * ptr, int flags)} */
    public static void je_dallocx(@NativeType("void *") DoubleBuffer ptr, int flags) {
        $.dallocx(memAddress(ptr), flags);
    }

    /** {@code void je_dallocx(void * ptr, int flags)} */
    public static void je_dallocx(@NativeType("void *") PointerBuffer ptr, int flags) {
        $.dallocx(memAddress(ptr), flags);
    }

    // --- [ je_sdallocx ] ---

    /** {@code void je_sdallocx(void * ptr, size_t size, int flags)} */
    public static void je_sdallocx(@NativeType("void *") ByteBuffer ptr, int flags) {
        $.sdallocx(memAddress(ptr), (long)ptr.remaining(), flags);
    }

    /** {@code void je_sdallocx(void * ptr, size_t size, int flags)} */
    public static void je_sdallocx(@NativeType("void *") ShortBuffer ptr, int flags) {
        $.sdallocx(memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 1, flags);
    }

    /** {@code void je_sdallocx(void * ptr, size_t size, int flags)} */
    public static void je_sdallocx(@NativeType("void *") IntBuffer ptr, int flags) {
        $.sdallocx(memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 2, flags);
    }

    /** {@code void je_sdallocx(void * ptr, size_t size, int flags)} */
    public static void je_sdallocx(@NativeType("void *") LongBuffer ptr, int flags) {
        $.sdallocx(memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 3, flags);
    }

    /** {@code void je_sdallocx(void * ptr, size_t size, int flags)} */
    public static void je_sdallocx(@NativeType("void *") FloatBuffer ptr, int flags) {
        $.sdallocx(memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 2, flags);
    }

    /** {@code void je_sdallocx(void * ptr, size_t size, int flags)} */
    public static void je_sdallocx(@NativeType("void *") DoubleBuffer ptr, int flags) {
        $.sdallocx(memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 3, flags);
    }

    /** {@code void je_sdallocx(void * ptr, size_t size, int flags)} */
    public static void je_sdallocx(@NativeType("void *") PointerBuffer ptr, int flags) {
        $.sdallocx(memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << POINTER_SHIFT, flags);
    }

    // --- [ je_nallocx ] ---

    /** {@code size_t je_nallocx(size_t size, int flags)} */
    public static @NativeType("size_t") long je_nallocx(@NativeType("size_t") long size, int flags) {
        return $.nallocx(size, flags);
    }

    // --- [ je_mallctl ] ---

    /** {@code int je_mallctl(char const * name, void * oldp, size_t * oldlenp, void * newp, size_t newlen)} */
    public static int je_mallctl(@NativeType("char const *") ByteBuffer name, @Nullable @NativeType("void *") ByteBuffer oldp, @Nullable @NativeType("size_t *") PointerBuffer oldlenp, @Nullable @NativeType("void *") ByteBuffer newp) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(oldlenp, 1);
        }
        return $.mallctl(memAddress(name), memAddressSafe(oldp), memAddressSafe(oldlenp), memAddressSafe(newp), (long)remainingSafe(newp));
    }

    /** {@code int je_mallctl(char const * name, void * oldp, size_t * oldlenp, void * newp, size_t newlen)} */
    public static int je_mallctl(@NativeType("char const *") CharSequence name, @Nullable @NativeType("void *") ByteBuffer oldp, @Nullable @NativeType("size_t *") PointerBuffer oldlenp, @Nullable @NativeType("void *") ByteBuffer newp) {
        if (CHECKS) {
            checkSafe(oldlenp, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.mallctl(nameEncoded, memAddressSafe(oldp), memAddressSafe(oldlenp), memAddressSafe(newp), (long)remainingSafe(newp));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ je_mallctlnametomib ] ---

    /** {@code int je_mallctlnametomib(char const * name, size_t * mibp, size_t * miblenp)} */
    public static int je_mallctlnametomib(@NativeType("char const *") ByteBuffer name, @NativeType("size_t *") PointerBuffer mibp, @NativeType("size_t *") PointerBuffer miblenp) {
        if (CHECKS) {
            checkNT1(name);
            check(miblenp, 1);
            check(mibp, miblenp.get(miblenp.position()));
        }
        return $.mallctlnametomib(memAddress(name), memAddress(mibp), memAddress(miblenp));
    }

    /** {@code int je_mallctlnametomib(char const * name, size_t * mibp, size_t * miblenp)} */
    public static int je_mallctlnametomib(@NativeType("char const *") CharSequence name, @NativeType("size_t *") PointerBuffer mibp, @NativeType("size_t *") PointerBuffer miblenp) {
        if (CHECKS) {
            check(miblenp, 1);
            check(mibp, miblenp.get(miblenp.position()));
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.mallctlnametomib(nameEncoded, memAddress(mibp), memAddress(miblenp));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ je_mallctlbymib ] ---

    /** {@code int je_mallctlbymib(size_t const * mib, size_t miblen, void * oldp, size_t * oldlenp, void * newp, size_t newlen)} */
    public static int je_mallctlbymib(@NativeType("size_t const *") PointerBuffer mib, @Nullable @NativeType("void *") ByteBuffer oldp, @Nullable @NativeType("size_t *") PointerBuffer oldlenp, @Nullable @NativeType("void *") ByteBuffer newp) {
        if (CHECKS) {
            checkSafe(oldlenp, 1);
        }
        return $.mallctlbymib(memAddress(mib), (long)mib.remaining(), memAddressSafe(oldp), memAddressSafe(oldlenp), memAddressSafe(newp), (long)remainingSafe(newp));
    }

    // --- [ je_malloc_stats_print ] ---

    /** {@code void je_malloc_stats_print(void (*) (void *, char const *) write_cb, void * cbopaque, char const * opts)} */
    public static void je_malloc_stats_print(@Nullable @NativeType("void (*) (void *, char const *)") MallocMessageCallback write_cb, @NativeType("void *") long cbopaque, @Nullable @NativeType("char const *") ByteBuffer opts) {
        if (CHECKS) {
            checkNT1Safe(opts);
        }
        $.malloc_stats_print(memAddressSafe(write_cb), cbopaque, memAddressSafe(opts));
    }

    /** {@code void je_malloc_stats_print(void (*) (void *, char const *) write_cb, void * cbopaque, char const * opts)} */
    public static void je_malloc_stats_print(@Nullable @NativeType("void (*) (void *, char const *)") MallocMessageCallback write_cb, @NativeType("void *") long cbopaque, @Nullable @NativeType("char const *") CharSequence opts) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCIISafe(opts, true);
            var optsEncoded = opts == null ? NULL : stack.getPointerAddress();
            $.malloc_stats_print(memAddressSafe(write_cb), cbopaque, optsEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ je_malloc_usable_size ] ---

    /** {@code size_t je_malloc_usable_size(void const * ptr)} */
    public static @NativeType("size_t") long je_malloc_usable_size(@NativeType("void const *") ByteBuffer ptr) {
        return $.malloc_usable_size(memAddress(ptr));
    }

    /**
     * Align the memory allocation to start at an address that is a multiple of {@code (1 << la)}. This macro does not validate that {@code la} is within the
     * valid range.
     *
     * @param la the alignment shift
     */
    public static int MALLOCX_LG_ALIGN(int la) {
        return la;
    }

    /**
     * Align the memory allocation to start at an address that is a multiple of {@code a}, where {@code a} is a power of two. This macro does not validate
     * that {@code a} is a power of 2.
     *
     * @param a the alignment
     */
    public static int MALLOCX_ALIGN(int a) {
        return Integer.numberOfTrailingZeros(a);
    }

    /**
     * Use the thread-specific cache (tcache) specified by the identifier {@code tc}, which must have been acquired via the {@code tcache.create} mallctl.
     * This macro does not validate that {@code tc} specifies a valid identifier.
     *
     * @param tc the thread-specific cache
     */
    public static int MALLOCX_TCACHE(int tc) {
        return (tc + 2) << 8;
    }

    /**
     * Use the arena specified by the index {@code a} (and by necessity bypass the thread cache). This macro has no effect for huge regions, nor for regions
     * that were allocated via an arena other than the one specified. This macro does not validate that {@code a} specifies an arena index in the valid range.
     *
     * @param a the arena index
     */
    public static int MALLOCX_ARENA(int a) {
        return (a + 1) << 20;
    }

    public static final class Allocator implements MemoryAllocator {
        public Allocator() { }

        @Override public long getMalloc()                              { return JEMALLOC.getFunctionAddress("je_malloc"); }
        @Override public long getCalloc()                              { return JEMALLOC.getFunctionAddress("je_calloc"); }
        @Override public long getRealloc()                             { return JEMALLOC.getFunctionAddress("je_realloc"); }
        @Override public long getFree()                                { return JEMALLOC.getFunctionAddress("je_free"); }
        @Override public long getAlignedAlloc()                        { return JEMALLOC.getFunctionAddress("je_aligned_alloc"); }
        @Override public long getAlignedFree()                         { return JEMALLOC.getFunctionAddress("je_free"); }

        @Override public long malloc(long size)                        { return $.malloc(size); }
        @Override public long calloc(long num, long size)              { return $.calloc(num, size); }
        @Override public long realloc(long ptr, long size)             { return $.realloc(ptr, size); }
        @Override public void free(long ptr)                           { $.free(ptr); }
        @Override public long aligned_alloc(long alignment, long size) { return $.aligned_alloc(alignment, size); }
        @Override public void aligned_free(long ptr)                   { $.free(ptr); }
    }

}