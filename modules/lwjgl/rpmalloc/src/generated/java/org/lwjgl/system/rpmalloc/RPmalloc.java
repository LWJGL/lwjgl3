/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.rpmalloc;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class RPmalloc {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary RPMALLOC = Library.loadNative(RPmalloc.class, "org.lwjgl.rpmalloc", Configuration.RPMALLOC_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_rpmalloc")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(RPMALLOC, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("rp")
    public interface Binding {
        @FFMBooleanInt boolean malloc_initialize(@FFMNullable @FFMPointer long memory_interface);
        @FFMBooleanInt boolean malloc_initialize_config(@FFMNullable @FFMPointer long memory_interface, @FFMNullable @FFMPointer long config);
        @FFMPointer long malloc_config();
        void malloc_finalize();
        void malloc_thread_initialize();
        void malloc_thread_finalize();
        void malloc_thread_collect();
        @FFMBooleanInt boolean malloc_is_thread_initialized();
        void malloc_thread_statistics(@FFMPointer long stats);
        void malloc_global_statistics(@FFMPointer long stats);
        @FFMPointer long malloc(long size);
        @FFMPointer long zalloc(long size);
        @FFMPointer long calloc(long num, long size);
        @FFMPointer long realloc(@FFMNullable @FFMPointer long ptr, long size);
        @FFMPointer long aligned_realloc(@FFMNullable @FFMPointer long ptr, long alignment, long size, long oldsize, @FFMUnsigned int flags);
        @FFMPointer long aligned_alloc(long alignment, long size);
        @FFMPointer long aligned_zalloc(long alignment, long size);
        @FFMPointer long aligned_calloc(long alignment, long num, long size);
        @FFMPointer long memalign(long alignment, long size);
        int posix_memalign(@FFMPointer long memptr, long alignment, long size);
        void free(@FFMNullable @FFMPointer long ptr);
        long malloc_usable_size(@FFMPointer long ptr);
        @FFMPointer long malloc_heap_acquire();
        void malloc_heap_release(@FFMNullable @FFMPointer long heap);
        @FFMPointer long malloc_heap_alloc(@FFMPointer long heap, long size);
        @FFMPointer long malloc_heap_aligned_alloc(@FFMPointer long heap, long alignment, long size);
        @FFMPointer long malloc_heap_aligned_zalloc(@FFMPointer long heap, long alignment, long size);
        @FFMPointer long malloc_heap_calloc(@FFMPointer long heap, long num, long size);
        @FFMPointer long malloc_heap_aligned_calloc(@FFMPointer long heap, long alignment, long num, long size);
        @FFMPointer long malloc_heap_realloc(@FFMPointer long heap, @FFMNullable @FFMPointer long ptr, long size, @FFMUnsigned int flags);
        @FFMPointer long malloc_heap_aligned_realloc(@FFMPointer long heap, @FFMNullable @FFMPointer long ptr, long alignment, long size, @FFMUnsigned int flags);
        void malloc_heap_free(@FFMPointer long heap, @FFMNullable @FFMPointer long ptr);
        void malloc_heap_free_all(@FFMPointer long heap);
        @FFMByValue rpmalloc_heap_statistics_t.FFM malloc_heap_statistics(SegmentAllocator __allocator, @FFMPointer long heap);
        void malloc_heap_thread_set_current(@FFMNullable @FFMPointer long heap);
        @FFMPointer long malloc_get_heap_for_ptr(@FFMNullable @FFMPointer long ptr);
    }

    /** Returns the rpmalloc {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return RPMALLOC;
    }

    public static final String RPMALLOC_VERSION = "2.0.1";

    public static final int
        RPMALLOC_VERSION_MAJOR  = 2,
        RPMALLOC_VERSION_MINOR  = 0,
        RPMALLOC_VERSION_PATCH  = 1,
        RPMALLOC_VERSION_NUMBER = RPMALLOC_VERSION_MAJOR * 10000 + RPMALLOC_VERSION_MINOR * 100 + RPMALLOC_VERSION_PATCH;

    public static final int RPMALLOC_MAX_ALIGNMENT = 256 * 1024;

    public static final int
        RPMALLOC_NO_PRESERVE  = 1,
        RPMALLOC_GROW_OR_FAIL = 2;

    protected RPmalloc() {
        throw new UnsupportedOperationException();
    }

    // --- [ rpmalloc_initialize ] ---

    /** {@code int rpmalloc_initialize(rpmalloc_interface_t * memory_interface)} */
    public static @NativeType("int") boolean rpmalloc_initialize(@Nullable @NativeType("rpmalloc_interface_t *") rpmalloc_interface_t memory_interface) {
        return $.malloc_initialize(memAddressSafe(memory_interface));
    }

    // --- [ rpmalloc_initialize_config ] ---

    /** {@code int rpmalloc_initialize_config(rpmalloc_interface_t * memory_interface, rpmalloc_config_t * config)} */
    public static @NativeType("int") boolean rpmalloc_initialize_config(@Nullable @NativeType("rpmalloc_interface_t *") rpmalloc_interface_t memory_interface, @Nullable @NativeType("rpmalloc_config_t *") rpmalloc_config_t config) {
        return $.malloc_initialize_config(memAddressSafe(memory_interface), memAddressSafe(config));
    }

    // --- [ rpmalloc_config ] ---

    /** {@code rpmalloc_config_t const * rpmalloc_config(void)} */
    public static @NativeType("rpmalloc_config_t const *") rpmalloc_config_t rpmalloc_config() {
        var __result = $.malloc_config();
        return rpmalloc_config_t.create(__result);
    }

    // --- [ rpmalloc_finalize ] ---

    /** {@code void rpmalloc_finalize(void)} */
    public static void rpmalloc_finalize() {
        $.malloc_finalize();
    }

    // --- [ rpmalloc_thread_initialize ] ---

    /** {@code void rpmalloc_thread_initialize(void)} */
    public static void rpmalloc_thread_initialize() {
        $.malloc_thread_initialize();
    }

    // --- [ rpmalloc_thread_finalize ] ---

    /** {@code void rpmalloc_thread_finalize(void)} */
    public static void rpmalloc_thread_finalize() {
        $.malloc_thread_finalize();
    }

    // --- [ rpmalloc_thread_collect ] ---

    /** {@code void rpmalloc_thread_collect(void)} */
    public static void rpmalloc_thread_collect() {
        $.malloc_thread_collect();
    }

    // --- [ rpmalloc_is_thread_initialized ] ---

    /** {@code int rpmalloc_is_thread_initialized(void)} */
    public static @NativeType("int") boolean rpmalloc_is_thread_initialized() {
        return $.malloc_is_thread_initialized();
    }

    // --- [ rpmalloc_thread_statistics ] ---

    /** {@code void rpmalloc_thread_statistics(rpmalloc_thread_statistics_t * stats)} */
    public static void rpmalloc_thread_statistics(@NativeType("rpmalloc_thread_statistics_t *") rpmalloc_thread_statistics_t stats) {
        $.malloc_thread_statistics(stats.address());
    }

    // --- [ rpmalloc_global_statistics ] ---

    /** {@code void rpmalloc_global_statistics(rpmalloc_global_statistics_t * stats)} */
    public static void rpmalloc_global_statistics(@NativeType("rpmalloc_global_statistics_t *") rpmalloc_global_statistics_t stats) {
        $.malloc_global_statistics(stats.address());
    }

    // --- [ rpmalloc ] ---

    /** {@code void * rpmalloc(size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpmalloc(@NativeType("size_t") long size) {
        var __result = $.malloc(size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpzalloc ] ---

    /** {@code void * rpzalloc(size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpzalloc(@NativeType("size_t") long size) {
        var __result = $.zalloc(size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpcalloc ] ---

    /** {@code void * rpcalloc(size_t num, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpcalloc(@NativeType("size_t") long num, @NativeType("size_t") long size) {
        var __result = $.calloc(num, size);
        return memByteBufferSafe(__result, (int)num * (int)size);
    }

    // --- [ rprealloc ] ---

    /** {@code void * rprealloc(void * ptr, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rprealloc(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long size) {
        var __result = $.realloc(memAddressSafe(ptr), size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpaligned_realloc ] ---

    /** {@code void * rpaligned_realloc(void * ptr, size_t alignment, size_t size, size_t oldsize, unsigned int flags)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpaligned_realloc(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long alignment, @NativeType("size_t") long size, @NativeType("unsigned int") int flags) {
        var __result = $.aligned_realloc(memAddressSafe(ptr), alignment, size, (long)remainingSafe(ptr), flags);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpaligned_alloc ] ---

    /** {@code void * rpaligned_alloc(size_t alignment, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpaligned_alloc(@NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        var __result = $.aligned_alloc(alignment, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpaligned_zalloc ] ---

    /** {@code void * rpaligned_zalloc(size_t alignment, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpaligned_zalloc(@NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        var __result = $.aligned_zalloc(alignment, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpaligned_calloc ] ---

    /** {@code void * rpaligned_calloc(size_t alignment, size_t num, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpaligned_calloc(@NativeType("size_t") long alignment, @NativeType("size_t") long num, @NativeType("size_t") long size) {
        var __result = $.aligned_calloc(alignment, num, size);
        return memByteBufferSafe(__result, (int)num * (int)size);
    }

    // --- [ rpmemalign ] ---

    /** {@code void * rpmemalign(size_t alignment, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpmemalign(@NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        var __result = $.memalign(alignment, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpposix_memalign ] ---

    /** {@code int rpposix_memalign(void ** memptr, size_t alignment, size_t size)} */
    public static int rpposix_memalign(@NativeType("void **") PointerBuffer memptr, @NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        if (CHECKS) {
            check(memptr, 1);
        }
        return $.posix_memalign(memAddress(memptr), alignment, size);
    }

    // --- [ rpfree ] ---

    /** {@code void rpfree(void * ptr)} */
    public static void rpfree(@Nullable @NativeType("void *") ByteBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void rpfree(void * ptr)} */
    public static void rpfree(@Nullable @NativeType("void *") ShortBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void rpfree(void * ptr)} */
    public static void rpfree(@Nullable @NativeType("void *") IntBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void rpfree(void * ptr)} */
    public static void rpfree(@Nullable @NativeType("void *") LongBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void rpfree(void * ptr)} */
    public static void rpfree(@Nullable @NativeType("void *") FloatBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void rpfree(void * ptr)} */
    public static void rpfree(@Nullable @NativeType("void *") DoubleBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    /** {@code void rpfree(void * ptr)} */
    public static void rpfree(@Nullable @NativeType("void *") PointerBuffer ptr) {
        $.free(memAddressSafe(ptr));
    }

    // --- [ rpmalloc_usable_size ] ---

    /** {@code size_t rpmalloc_usable_size(void * ptr)} */
    public static @NativeType("size_t") long rpmalloc_usable_size(@NativeType("void *") ByteBuffer ptr) {
        return $.malloc_usable_size(memAddress(ptr));
    }

    /** {@code size_t rpmalloc_usable_size(void * ptr)} */
    public static @NativeType("size_t") long rpmalloc_usable_size(@NativeType("void *") ShortBuffer ptr) {
        return $.malloc_usable_size(memAddress(ptr));
    }

    /** {@code size_t rpmalloc_usable_size(void * ptr)} */
    public static @NativeType("size_t") long rpmalloc_usable_size(@NativeType("void *") IntBuffer ptr) {
        return $.malloc_usable_size(memAddress(ptr));
    }

    /** {@code size_t rpmalloc_usable_size(void * ptr)} */
    public static @NativeType("size_t") long rpmalloc_usable_size(@NativeType("void *") LongBuffer ptr) {
        return $.malloc_usable_size(memAddress(ptr));
    }

    /** {@code size_t rpmalloc_usable_size(void * ptr)} */
    public static @NativeType("size_t") long rpmalloc_usable_size(@NativeType("void *") FloatBuffer ptr) {
        return $.malloc_usable_size(memAddress(ptr));
    }

    /** {@code size_t rpmalloc_usable_size(void * ptr)} */
    public static @NativeType("size_t") long rpmalloc_usable_size(@NativeType("void *") DoubleBuffer ptr) {
        return $.malloc_usable_size(memAddress(ptr));
    }

    /** {@code size_t rpmalloc_usable_size(void * ptr)} */
    public static @NativeType("size_t") long rpmalloc_usable_size(@NativeType("void *") PointerBuffer ptr) {
        return $.malloc_usable_size(memAddress(ptr));
    }

    // --- [ rpmalloc_heap_acquire ] ---

    /** {@code rpmalloc_heap_t * rpmalloc_heap_acquire(void)} */
    public static @NativeType("rpmalloc_heap_t *") long rpmalloc_heap_acquire() {
        return $.malloc_heap_acquire();
    }

    // --- [ rpmalloc_heap_release ] ---

    /** {@code void rpmalloc_heap_release(rpmalloc_heap_t * heap)} */
    public static void rpmalloc_heap_release(@NativeType("rpmalloc_heap_t *") long heap) {
        $.malloc_heap_release(heap);
    }

    // --- [ rpmalloc_heap_alloc ] ---

    /** {@code void * rpmalloc_heap_alloc(rpmalloc_heap_t * heap, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpmalloc_heap_alloc(@NativeType("rpmalloc_heap_t *") long heap, @NativeType("size_t") long size) {
        var __result = $.malloc_heap_alloc(heap, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpmalloc_heap_aligned_alloc ] ---

    /** {@code void * rpmalloc_heap_aligned_alloc(rpmalloc_heap_t * heap, size_t alignment, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpmalloc_heap_aligned_alloc(@NativeType("rpmalloc_heap_t *") long heap, @NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        var __result = $.malloc_heap_aligned_alloc(heap, alignment, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpmalloc_heap_aligned_zalloc ] ---

    /** {@code void * rpmalloc_heap_aligned_zalloc(rpmalloc_heap_t * heap, size_t alignment, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpmalloc_heap_aligned_zalloc(@NativeType("rpmalloc_heap_t *") long heap, @NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        var __result = $.malloc_heap_aligned_zalloc(heap, alignment, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpmalloc_heap_calloc ] ---

    /** {@code void * rpmalloc_heap_calloc(rpmalloc_heap_t * heap, size_t num, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpmalloc_heap_calloc(@NativeType("rpmalloc_heap_t *") long heap, @NativeType("size_t") long num, @NativeType("size_t") long size) {
        var __result = $.malloc_heap_calloc(heap, num, size);
        return memByteBufferSafe(__result, (int)num * (int)size);
    }

    // --- [ rpmalloc_heap_aligned_calloc ] ---

    /** {@code void * rpmalloc_heap_aligned_calloc(rpmalloc_heap_t * heap, size_t alignment, size_t num, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpmalloc_heap_aligned_calloc(@NativeType("rpmalloc_heap_t *") long heap, @NativeType("size_t") long alignment, @NativeType("size_t") long num, @NativeType("size_t") long size) {
        var __result = $.malloc_heap_aligned_calloc(heap, alignment, num, size);
        return memByteBufferSafe(__result, (int)num * (int)size);
    }

    // --- [ rpmalloc_heap_realloc ] ---

    /** {@code void * rpmalloc_heap_realloc(rpmalloc_heap_t * heap, void * ptr, size_t size, unsigned int flags)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpmalloc_heap_realloc(@NativeType("rpmalloc_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long size, @NativeType("unsigned int") int flags) {
        var __result = $.malloc_heap_realloc(heap, memAddressSafe(ptr), size, flags);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpmalloc_heap_aligned_realloc ] ---

    /** {@code void * rpmalloc_heap_aligned_realloc(rpmalloc_heap_t * heap, void * ptr, size_t alignment, size_t size, unsigned int flags)} */
    public static @Nullable @NativeType("void *") ByteBuffer rpmalloc_heap_aligned_realloc(@NativeType("rpmalloc_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long alignment, @NativeType("size_t") long size, @NativeType("unsigned int") int flags) {
        var __result = $.malloc_heap_aligned_realloc(heap, memAddressSafe(ptr), alignment, size, flags);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ rpmalloc_heap_free ] ---

    /** {@code void rpmalloc_heap_free(rpmalloc_heap_t * heap, void * ptr)} */
    public static void rpmalloc_heap_free(@NativeType("rpmalloc_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer ptr) {
        $.malloc_heap_free(heap, memAddressSafe(ptr));
    }

    /** {@code void rpmalloc_heap_free(rpmalloc_heap_t * heap, void * ptr)} */
    public static void rpmalloc_heap_free(@NativeType("rpmalloc_heap_t *") long heap, @Nullable @NativeType("void *") ShortBuffer ptr) {
        $.malloc_heap_free(heap, memAddressSafe(ptr));
    }

    /** {@code void rpmalloc_heap_free(rpmalloc_heap_t * heap, void * ptr)} */
    public static void rpmalloc_heap_free(@NativeType("rpmalloc_heap_t *") long heap, @Nullable @NativeType("void *") IntBuffer ptr) {
        $.malloc_heap_free(heap, memAddressSafe(ptr));
    }

    /** {@code void rpmalloc_heap_free(rpmalloc_heap_t * heap, void * ptr)} */
    public static void rpmalloc_heap_free(@NativeType("rpmalloc_heap_t *") long heap, @Nullable @NativeType("void *") LongBuffer ptr) {
        $.malloc_heap_free(heap, memAddressSafe(ptr));
    }

    /** {@code void rpmalloc_heap_free(rpmalloc_heap_t * heap, void * ptr)} */
    public static void rpmalloc_heap_free(@NativeType("rpmalloc_heap_t *") long heap, @Nullable @NativeType("void *") FloatBuffer ptr) {
        $.malloc_heap_free(heap, memAddressSafe(ptr));
    }

    /** {@code void rpmalloc_heap_free(rpmalloc_heap_t * heap, void * ptr)} */
    public static void rpmalloc_heap_free(@NativeType("rpmalloc_heap_t *") long heap, @Nullable @NativeType("void *") DoubleBuffer ptr) {
        $.malloc_heap_free(heap, memAddressSafe(ptr));
    }

    /** {@code void rpmalloc_heap_free(rpmalloc_heap_t * heap, void * ptr)} */
    public static void rpmalloc_heap_free(@NativeType("rpmalloc_heap_t *") long heap, @Nullable @NativeType("void *") PointerBuffer ptr) {
        $.malloc_heap_free(heap, memAddressSafe(ptr));
    }

    // --- [ rpmalloc_heap_free_all ] ---

    /** {@code void rpmalloc_heap_free_all(rpmalloc_heap_t * heap)} */
    public static void rpmalloc_heap_free_all(@NativeType("rpmalloc_heap_t *") long heap) {
        $.malloc_heap_free_all(heap);
    }

    // --- [ rpmalloc_heap_statistics ] ---

    /** {@code struct rpmalloc_heap_statistics_t rpmalloc_heap_statistics(rpmalloc_heap_t * heap)} */
    public static void nrpmalloc_heap_statistics(long heap, long __result) {
        $.malloc_heap_statistics((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), heap);
    }

    /** {@code struct rpmalloc_heap_statistics_t rpmalloc_heap_statistics(rpmalloc_heap_t * heap)} */
    public static @NativeType("struct rpmalloc_heap_statistics_t") rpmalloc_heap_statistics_t rpmalloc_heap_statistics(@NativeType("rpmalloc_heap_t *") long heap, @NativeType("struct rpmalloc_heap_statistics_t") rpmalloc_heap_statistics_t __result) {
        nrpmalloc_heap_statistics(heap, __result.address());
        return __result;
    }

    // --- [ rpmalloc_heap_thread_set_current ] ---

    /** {@code void rpmalloc_heap_thread_set_current(rpmalloc_heap_t * heap)} */
    public static void rpmalloc_heap_thread_set_current(@NativeType("rpmalloc_heap_t *") long heap) {
        $.malloc_heap_thread_set_current(heap);
    }

    // --- [ rpmalloc_get_heap_for_ptr ] ---

    /** {@code rpmalloc_heap_t * rpmalloc_get_heap_for_ptr(void * ptr)} */
    public static @NativeType("rpmalloc_heap_t *") long rpmalloc_get_heap_for_ptr(@Nullable @NativeType("void *") ByteBuffer ptr) {
        return $.malloc_get_heap_for_ptr(memAddressSafe(ptr));
    }

    /** {@code rpmalloc_heap_t * rpmalloc_get_heap_for_ptr(void * ptr)} */
    public static @NativeType("rpmalloc_heap_t *") long rpmalloc_get_heap_for_ptr(@Nullable @NativeType("void *") ShortBuffer ptr) {
        return $.malloc_get_heap_for_ptr(memAddressSafe(ptr));
    }

    /** {@code rpmalloc_heap_t * rpmalloc_get_heap_for_ptr(void * ptr)} */
    public static @NativeType("rpmalloc_heap_t *") long rpmalloc_get_heap_for_ptr(@Nullable @NativeType("void *") IntBuffer ptr) {
        return $.malloc_get_heap_for_ptr(memAddressSafe(ptr));
    }

    /** {@code rpmalloc_heap_t * rpmalloc_get_heap_for_ptr(void * ptr)} */
    public static @NativeType("rpmalloc_heap_t *") long rpmalloc_get_heap_for_ptr(@Nullable @NativeType("void *") LongBuffer ptr) {
        return $.malloc_get_heap_for_ptr(memAddressSafe(ptr));
    }

    /** {@code rpmalloc_heap_t * rpmalloc_get_heap_for_ptr(void * ptr)} */
    public static @NativeType("rpmalloc_heap_t *") long rpmalloc_get_heap_for_ptr(@Nullable @NativeType("void *") FloatBuffer ptr) {
        return $.malloc_get_heap_for_ptr(memAddressSafe(ptr));
    }

    /** {@code rpmalloc_heap_t * rpmalloc_get_heap_for_ptr(void * ptr)} */
    public static @NativeType("rpmalloc_heap_t *") long rpmalloc_get_heap_for_ptr(@Nullable @NativeType("void *") DoubleBuffer ptr) {
        return $.malloc_get_heap_for_ptr(memAddressSafe(ptr));
    }

    /** {@code rpmalloc_heap_t * rpmalloc_get_heap_for_ptr(void * ptr)} */
    public static @NativeType("rpmalloc_heap_t *") long rpmalloc_get_heap_for_ptr(@Nullable @NativeType("void *") PointerBuffer ptr) {
        return $.malloc_get_heap_for_ptr(memAddressSafe(ptr));
    }

    public static final class Allocator implements MemoryAllocator {
        public Allocator() { }

        @Override public long getMalloc()                              { return getLibrary().getFunctionAddress("rpmalloc"); }
        @Override public long getCalloc()                              { return getLibrary().getFunctionAddress("rpcalloc"); }
        @Override public long getRealloc()                             { return getLibrary().getFunctionAddress("rprealloc"); }
        @Override public long getFree()                                { return getLibrary().getFunctionAddress("rpfree"); }
        @Override public long getAlignedAlloc()                        { return getLibrary().getFunctionAddress("rpaligned_alloc"); }
        @Override public long getAlignedFree()                         { return getLibrary().getFunctionAddress("rpfree"); }

        @Override public long malloc(long size)                        { return $.malloc(size); }
        @Override public long calloc(long num, long size)              { return $.calloc(num, size); }
        @Override public long realloc(long ptr, long size)             { return $.realloc(ptr, size); }
        @Override public void free(long ptr)                           { $.free(ptr); }
        @Override public long aligned_alloc(long alignment, long size) { return $.aligned_alloc(alignment, size); }
        @Override public void aligned_free(long ptr)                   { $.free(ptr); }
    }

}