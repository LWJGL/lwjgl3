/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.mimalloc;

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

public class mimalloc {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary MIMALLOC = Library.loadNative(mimalloc.class, "org.lwjgl.mimalloc", Configuration.MIMALLOC_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("mimalloc")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(MIMALLOC, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("mi_")
    public interface Binding {
        @FFMPointer long malloc(long size);
        @FFMPointer long calloc(long count, long size);
        @FFMPointer long realloc(@FFMNullable @FFMPointer long p, long newsize);
        @FFMPointer long expand(@FFMNullable @FFMPointer long p, long newsize);
        void free(@FFMNullable @FFMPointer long p);
        @FFMPointer long malloc_small(long size);
        @FFMPointer long zalloc_small(long size);
        @FFMPointer long zalloc(long size);
        @FFMPointer long mallocn(long count, long size);
        @FFMPointer long reallocn(@FFMNullable @FFMPointer long p, long count, long size);
        @FFMPointer long reallocf(@FFMNullable @FFMPointer long p, long newsize);
        long usable_size(@FFMNullable @FFMPointer long p);
        long allocated_size(@FFMNullable @FFMPointer long p);
        long good_size(long size);
        void free_sized(@FFMNullable @FFMPointer long p, long size);
        void free_size(@FFMNullable @FFMPointer long p, long size);
        void free_small(@FFMNullable @FFMPointer long p);
        void free_small_nonnull(@FFMPointer long p);
        void free_sized_aligned(@FFMNullable @FFMPointer long p, long size, long alignment);
        void free_aligned(@FFMNullable @FFMPointer long p, long alignment);
        boolean cfree(@FFMNullable @FFMPointer long p);
        @FFMPointer long malloc_aligned(long size, long alignment);
        @FFMPointer long malloc_aligned_at(long size, long alignment, long offset);
        @FFMPointer long zalloc_aligned(long size, long alignment);
        @FFMPointer long zalloc_aligned_at(long size, long alignment, long offset);
        @FFMPointer long calloc_aligned(long count, long size, long alignment);
        @FFMPointer long calloc_aligned_at(long count, long size, long alignment, long offset);
        @FFMPointer long realloc_aligned(@FFMNullable @FFMPointer long p, long newsize, long alignment);
        @FFMPointer long realloc_aligned_at(@FFMNullable @FFMPointer long p, long newsize, long alignment, long offset);
        void register_deferred_free(@FFMNullable @FFMPointer long deferred_free, @FFMNullable @FFMPointer long arg);
        void register_output(@FFMNullable @FFMPointer long out, @FFMNullable @FFMPointer long arg);
        void register_error(@FFMNullable @FFMPointer long fun, @FFMNullable @FFMPointer long arg);
        void collect(boolean force);
        int version();
        void options_print();
        void process_info_print();
        void options_print_out(@FFMNullable @FFMPointer long out, @FFMNullable @FFMPointer long arg);
        void process_info_print_out(@FFMNullable @FFMPointer long out, @FFMNullable @FFMPointer long arg);
        void process_info(@FFMNullable @FFMPointer long elapsed_msecs, @FFMNullable @FFMPointer long user_msecs, @FFMNullable @FFMPointer long system_msecs, @FFMNullable @FFMPointer long current_rss, @FFMNullable @FFMPointer long peak_rss, @FFMNullable @FFMPointer long current_commit, @FFMNullable @FFMPointer long peak_commit, @FFMNullable @FFMPointer long page_faults);
        void process_init();
        void process_done();
        void thread_init();
        void thread_done();
        void thread_set_in_threadpool();
        @FFMPointer long umalloc(long size, @FFMNullable @FFMPointer long usable_size);
        @FFMPointer long uzalloc(long size, @FFMNullable @FFMPointer long usable_size);
        @FFMPointer long ucalloc(long count, long size, @FFMNullable @FFMPointer long usable_size);
        @FFMPointer long urealloc(@FFMNullable @FFMPointer long p, long newsize, @FFMNullable @FFMPointer long usable_size_pre, @FFMNullable @FFMPointer long usable_size_post);
        void ufree(@FFMNullable @FFMPointer long p, @FFMNullable @FFMPointer long usable_size);
        @FFMPointer long umalloc_aligned(long size, long alignment, @FFMNullable @FFMPointer long usable_size);
        @FFMPointer long uzalloc_aligned(long size, long alignment, @FFMNullable @FFMPointer long usable_size);
        @FFMPointer long urealloc_aligned(@FFMNullable @FFMPointer long p, long newsize, long alignment, @FFMNullable @FFMPointer long usable_size_pre, @FFMNullable @FFMPointer long usable_size_post);
        @FFMPointer long umalloc_small(long size, @FFMNullable @FFMPointer long usable_size);
        @FFMPointer long uzalloc_small(long size, @FFMNullable @FFMPointer long usable_size);
        @FFMPointer long heap_new();
        void heap_delete(@FFMNullable @FFMPointer long heap);
        void heap_destroy(@FFMNullable @FFMPointer long heap);
        void thread_heap_release(@FFMPointer long heap);
        void heap_set_numa_affinity(@FFMPointer long heap, int numa_node);
        void heap_set_debug_fill_preserve(@FFMPointer long heap, long preserve);
        void heap_collect(@FFMPointer long heap, boolean force);
        @FFMPointer long heap_main();
        @FFMPointer long heap_of(@FFMNullable @FFMPointer long p);
        boolean heap_contains(@FFMPointer long heap, @FFMNullable @FFMPointer long p);
        boolean any_heap_contains(@FFMNullable @FFMPointer long p);
        @FFMPointer long heap_malloc(@FFMPointer long theap, long size);
        @FFMPointer long heap_zalloc(@FFMPointer long heap, long size);
        @FFMPointer long heap_calloc(@FFMPointer long heap, long count, long size);
        @FFMPointer long heap_mallocn(@FFMPointer long heap, long count, long size);
        @FFMPointer long heap_malloc_small(@FFMPointer long heap, long size);
        @FFMPointer long heap_zalloc_small(@FFMPointer long heap, long size);
        @FFMPointer long heap_realloc(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long newsize);
        @FFMPointer long heap_reallocn(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long count, long size);
        @FFMPointer long heap_reallocf(@FFMPointer long theap, @FFMNullable @FFMPointer long p, long newsize);
        @FFMPointer long heap_malloc_aligned(@FFMPointer long heap, long size, long alignment);
        @FFMPointer long heap_malloc_aligned_at(@FFMPointer long heap, long size, long alignment, long offset);
        @FFMPointer long heap_zalloc_aligned(@FFMPointer long heap, long size, long alignment);
        @FFMPointer long heap_zalloc_aligned_at(@FFMPointer long heap, long size, long alignment, long offset);
        @FFMPointer long heap_calloc_aligned(@FFMPointer long heap, long count, long size, long alignment);
        @FFMPointer long heap_calloc_aligned_at(@FFMPointer long heap, long count, long size, long alignment, long offset);
        @FFMPointer long heap_realloc_aligned(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long newsize, long alignment);
        @FFMPointer long heap_realloc_aligned_at(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long newsize, long alignment, long offset);
        @FFMPointer long rezalloc_sized(@FFMNullable @FFMPointer long p, long oldsize, long newsize);
        @FFMPointer long rezalloc(@FFMNullable @FFMPointer long p, long newsize);
        @FFMPointer long recalloc_sized(@FFMNullable @FFMPointer long p, long oldcount, long newcount, long size);
        @FFMPointer long recalloc(@FFMNullable @FFMPointer long p, long newcount, long size);
        @FFMPointer long rezalloc_aligned_sized(@FFMNullable @FFMPointer long p, long oldsize, long newsize, long alignment);
        @FFMPointer long rezalloc_aligned(@FFMNullable @FFMPointer long p, long newsize, long alignment);
        @FFMPointer long rezalloc_aligned_at_sized(@FFMNullable @FFMPointer long p, long oldsize, long newsize, long alignment, long offset);
        @FFMPointer long rezalloc_aligned_at(@FFMNullable @FFMPointer long p, long newsize, long alignment, long offset);
        @FFMPointer long recalloc_aligned_sized(@FFMNullable @FFMPointer long p, long oldcount, long newcount, long size, long alignment);
        @FFMPointer long recalloc_aligned(@FFMNullable @FFMPointer long p, long newcount, long size, long alignment);
        @FFMPointer long recalloc_aligned_at_sized(@FFMNullable @FFMPointer long p, long oldcount, long newcount, long size, long alignment, long offset);
        @FFMPointer long recalloc_aligned_at(@FFMNullable @FFMPointer long p, long newcount, long size, long alignment, long offset);
        @FFMPointer long heap_rezalloc_sized(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long oldsize, long newsize);
        @FFMPointer long heap_rezalloc(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long newsize);
        @FFMPointer long heap_recalloc_sized(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long oldcount, long newcount, long size);
        @FFMPointer long heap_recalloc(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long newcount, long size);
        @FFMPointer long heap_rezalloc_aligned_sized(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long oldsize, long newsize, long alignment);
        @FFMPointer long heap_rezalloc_aligned(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long newsize, long alignment);
        @FFMPointer long heap_rezalloc_aligned_at_sized(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long oldsize, long newsize, long alignment, long offset);
        @FFMPointer long heap_rezalloc_aligned_at(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long newsize, long alignment, long offset);
        @FFMPointer long heap_recalloc_aligned_sized(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long oldcount, long newcount, long size, long alignment);
        @FFMPointer long heap_recalloc_aligned(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long newcount, long size, long alignment);
        @FFMPointer long heap_recalloc_aligned_at_sized(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long oldcount, long newcount, long size, long alignment, long offset);
        @FFMPointer long heap_recalloc_aligned_at(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long newcount, long size, long alignment, long offset);
        boolean heap_visit_blocks(@FFMPointer long heap, boolean visit_blocks, @FFMPointer long visitor, @FFMNullable @FFMPointer long arg);
        boolean heap_visit_abandoned_blocks(@FFMPointer long heap, boolean visit_blocks, @FFMPointer long visitor, @FFMNullable @FFMPointer long arg);
        boolean is_redirected();
        int reserve_huge_os_pages_interleave(long pages, long numa_nodes, long timeout_msecs);
        int reserve_huge_os_pages_at(long pages, int numa_node, long timeout_msecs);
        int reserve_os_memory(long size, boolean commit, boolean allow_large);
        boolean manage_os_memory(@FFMPointer long start, long size, boolean is_committed, boolean is_pinned, boolean is_zero, int numa_node);
        void debug_show_arenas();
        void arenas_print();
        void arenas_purge();
        long arena_min_alignment();
        long arena_min_size();
        long arena_max_object_size();
        @FFMPointer long arena_area(@FFMPointer long arena_id, @FFMPointer long size);
        int reserve_huge_os_pages_at_ex(long pages, int numa_node, long timeout_msecs, boolean exclusive, @FFMNullable @FFMPointer long arena_id);
        int reserve_os_memory_ex(long size, boolean commit, boolean allow_large, boolean exclusive, @FFMNullable @FFMPointer long arena_id);
        boolean manage_os_memory_ex(@FFMPointer long start, long size, boolean is_committed, boolean is_pinned, boolean is_zero, int numa_node, boolean exclusive, @FFMNullable @FFMPointer long arena_id);
        boolean arena_contains(@FFMPointer long arena_id, @FFMNullable @FFMPointer long p);
        @FFMPointer long heap_new_in_arena(@FFMPointer long arena_id);
        @FFMByValue mi_subproc_id_t.FFM subproc_main(SegmentAllocator __allocator);
        @FFMByValue mi_subproc_id_t.FFM subproc_current(SegmentAllocator __allocator);
        @FFMByValue mi_subproc_id_t.FFM subproc_new(SegmentAllocator __allocator);
        void subproc_destroy(@FFMByValue mi_subproc_id_t.FFM subproc);
        void subproc_add_current_thread(@FFMByValue mi_subproc_id_t.FFM subproc);
        boolean subproc_visit_heaps(@FFMByValue mi_subproc_id_t.FFM subproc, @FFMPointer long visitor, @FFMNullable @FFMPointer long arg);
        @FFMPointer long heap_get_theap(@FFMPointer long heap);
        @FFMPointer long heap_theap(@FFMPointer long heap);
        @FFMPointer long theap_get_heap(@FFMNullable @FFMPointer long theap);
        @FFMPointer long theap_set_default(@FFMNullable @FFMPointer long theap);
        @FFMPointer long theap_get_default();
        void theap_collect(@FFMPointer long theap, boolean force);
        @FFMPointer long theap_malloc(@FFMPointer long theap, long size);
        @FFMPointer long theap_zalloc(@FFMPointer long theap, long size);
        @FFMPointer long theap_calloc(@FFMPointer long theap, long count, long size);
        @FFMPointer long theap_malloc_small(@FFMPointer long theap, long size);
        @FFMPointer long theap_zalloc_small(@FFMPointer long theap, long size);
        @FFMPointer long theap_malloc_aligned(@FFMPointer long theap, long size, long alignment);
        @FFMPointer long theap_zalloc_aligned(@FFMPointer long theap, long size, long alignment);
        @FFMPointer long theap_realloc(@FFMPointer long theap, @FFMNullable @FFMPointer long p, long newsize);
        @FFMPointer long theap_realloc_aligned(@FFMPointer long theap, @FFMNullable @FFMPointer long p, long newsize, long alignment);
        @FFMPointer long theap_rezalloc_sized(@FFMPointer long theap, @FFMNullable @FFMPointer long p, long oldsize, long newsize);
        @FFMPointer long theap_rezalloc_aligned_sized(@FFMPointer long theap, @FFMNullable @FFMPointer long p, long oldsize, long newsize, long alignment);
        @FFMPointer long theap_rezalloc(@FFMPointer long theap, @FFMNullable @FFMPointer long p, long newsize);
        void theap_guarded_set_sample_rate(@FFMPointer long theap, long sample_rate, long seed);
        void theap_guarded_set_size_bound(@FFMPointer long theap, long min, long max);
        boolean manage_memory(@FFMPointer long start, long size, boolean is_committed, boolean is_pinned, boolean is_zero, int numa_node, boolean exclusive, @FFMPointer long commit_fun, @FFMNullable @FFMPointer long commit_fun_arg, @FFMNullable @FFMPointer long arena_id);
        boolean unsafe_heap_page_is_under_utilized(@FFMPointer long heap, @FFMNullable @FFMPointer long p, long perc_threshold);
        void theap_delete(@FFMPointer long theap);
        void theap_quiescent_abandon(@FFMPointer long theap);
        long thread_id_of(@FFMNullable @FFMPointer long p);
        boolean option_is_enabled(@FFMUnsigned int option);
        void option_enable(@FFMUnsigned int option);
        void option_disable(@FFMUnsigned int option);
        void option_set_enabled(@FFMUnsigned int option, boolean enable);
        void option_set_enabled_default(@FFMUnsigned int option, boolean enable);
        @FFMCLong long option_get(@FFMUnsigned int option);
        @FFMCLong long option_get_clamp(@FFMUnsigned int option, @FFMCLong long min, @FFMCLong long max);
        long option_get_size(@FFMUnsigned int option);
        void option_set(@FFMUnsigned int option, @FFMCLong long value);
        void option_set_default(@FFMUnsigned int option, @FFMCLong long value);
        void free_aligned_sized(@FFMNullable @FFMPointer long p, long alignment, long size);
        @FFMPointer long wzalloc_small(long wsize);
        @FFMPointer long wmalloc_small(long wsize);
        @FFMPointer long theap_wmalloc_small(@FFMPointer long theap, long wsize);
        @FFMPointer long theap_wzalloc_small(@FFMPointer long theap, long wsize);
        void free_small_local(@FFMNullable @FFMPointer long p);
        void free_small_local_nonnull(@FFMPointer long p);
        @FFMPointer long aligned_alloc(long alignment, long size);
    }

    /** Returns the mimalloc {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return MIMALLOC;
    }

    public static final int MI_MALLOC_VERSION = 30702;

    public static final int
        MI_SMALL_WSIZE_MAX = 128,
        MI_SMALL_SIZE_MAX  = MI_SMALL_WSIZE_MAX * Pointer.POINTER_SIZE;

    public static final int
        mi_option_show_errors                       = 0,
        mi_option_show_stats                        = 1,
        mi_option_verbose                           = 2,
        mi_option_deprecated_eager_commit           = 3,
        mi_option_arena_eager_commit                = 4,
        mi_option_purge_decommits                   = 5,
        mi_option_allow_large_os_pages              = 6,
        mi_option_reserve_huge_os_pages             = 7,
        mi_option_reserve_huge_os_pages_at          = 8,
        mi_option_reserve_os_memory                 = 9,
        mi_option_deprecated_segment_cache          = 10,
        mi_option_deprecated_page_reset             = 11,
        mi_option_deprecated_abandoned_page_purge   = 12,
        mi_option_deprecated_segment_reset          = 13,
        mi_option_deprecated_eager_commit_delay     = 14,
        mi_option_purge_delay                       = 15,
        mi_option_use_numa_nodes                    = 16,
        mi_option_disallow_os_alloc                 = 17,
        mi_option_os_tag                            = 18,
        mi_option_max_errors                        = 19,
        mi_option_max_warnings                      = 20,
        mi_option_deprecated_max_segment_reclaim    = 21,
        mi_option_destroy_on_exit                   = 22,
        mi_option_arena_reserve                     = 23,
        mi_option_arena_purge_mult                  = 24,
        mi_option_deprecated_purge_extend_delay     = 25,
        mi_option_disallow_arena_alloc              = 26,
        mi_option_retry_on_oom                      = 27,
        mi_option_deprecated_visit_abandoned        = 28,
        mi_option_guarded_min                       = 29,
        mi_option_guarded_max                       = 30,
        mi_option_deprecated_unsafe_guarded_precise = 31,
        mi_option_guarded_sample_rate               = 32,
        mi_option_guarded_sample_seed               = 33,
        mi_option_generic_collect                   = 34,
        mi_option_page_reclaim_on_free              = 35,
        mi_option_page_full_retain                  = 36,
        mi_option_page_max_candidates               = 37,
        mi_option_max_vabits                        = 38,
        mi_option_pagemap_commit                    = 39,
        mi_option_page_commit_on_demand             = 40,
        mi_option_page_max_reclaim                  = 41,
        mi_option_page_cross_thread_max_reclaim     = 42,
        mi_option_allow_thp                         = 43,
        mi_option_arena_purge_min_size              = 44,
        mi_option_arena_max_object_size             = 45,
        mi_option_arena_is_numa_local               = 46,
        mi_option_stats_merge_on_collect            = 47,
        mi_option_profile_alloc_interval            = 48,
        mi_option_profile_inuse_interval            = 49,
        mi_option_profile_time_interval             = 50,
        mi_option_profile_sample_rate               = 51,
        mi_option_stats_merge_threshold             = 52,
        mi_option_arena_purge_immediate_size        = 53,
        mi_option_mte                               = 54,
        mi_option_minimal_purge_size                = mi_option_arena_purge_min_size,
        mi_option_guarded_precise                   = mi_option_deprecated_unsafe_guarded_precise;

    protected mimalloc() {
        throw new UnsupportedOperationException();
    }

    // --- [ mi_malloc ] ---

    /** {@code void * mi_malloc(size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_malloc(@NativeType("size_t") long size) {
        var __result = $.malloc(size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_calloc ] ---

    /** {@code void * mi_calloc(size_t count, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_calloc(@NativeType("size_t") long count, @NativeType("size_t") long size) {
        var __result = $.calloc(count, size);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_realloc ] ---

    /** {@code void * mi_realloc(void * p, size_t newsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_realloc(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.realloc(memAddressSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_expand ] ---

    /** {@code void * mi_expand(void * p, size_t newsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_expand(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.expand(memAddressSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_free ] ---

    /** {@code void mi_free(void * p)} */
    public static void mi_free(@Nullable @NativeType("void *") ByteBuffer p) {
        $.free(memAddressSafe(p));
    }

    /** {@code void mi_free(void * p)} */
    public static void mi_free(@Nullable @NativeType("void *") ShortBuffer p) {
        $.free(memAddressSafe(p));
    }

    /** {@code void mi_free(void * p)} */
    public static void mi_free(@Nullable @NativeType("void *") IntBuffer p) {
        $.free(memAddressSafe(p));
    }

    /** {@code void mi_free(void * p)} */
    public static void mi_free(@Nullable @NativeType("void *") LongBuffer p) {
        $.free(memAddressSafe(p));
    }

    /** {@code void mi_free(void * p)} */
    public static void mi_free(@Nullable @NativeType("void *") FloatBuffer p) {
        $.free(memAddressSafe(p));
    }

    /** {@code void mi_free(void * p)} */
    public static void mi_free(@Nullable @NativeType("void *") DoubleBuffer p) {
        $.free(memAddressSafe(p));
    }

    /** {@code void mi_free(void * p)} */
    public static void mi_free(@Nullable @NativeType("void *") PointerBuffer p) {
        $.free(memAddressSafe(p));
    }

    // --- [ mi_malloc_small ] ---

    /** {@code void * mi_malloc_small(size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_malloc_small(@NativeType("size_t") long size) {
        var __result = $.malloc_small(size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_zalloc_small ] ---

    /** {@code void * mi_zalloc_small(size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_zalloc_small(@NativeType("size_t") long size) {
        var __result = $.zalloc_small(size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_zalloc ] ---

    /** {@code void * mi_zalloc(size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_zalloc(@NativeType("size_t") long size) {
        var __result = $.zalloc(size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_mallocn ] ---

    /** {@code void * mi_mallocn(size_t count, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_mallocn(@NativeType("size_t") long count, @NativeType("size_t") long size) {
        var __result = $.mallocn(count, size);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_reallocn ] ---

    /** {@code void * mi_reallocn(void * p, size_t count, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_reallocn(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long count, @NativeType("size_t") long size) {
        var __result = $.reallocn(memAddressSafe(p), count, size);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_reallocf ] ---

    /** {@code void * mi_reallocf(void * p, size_t newsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_reallocf(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.reallocf(memAddressSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_usable_size ] ---

    /** {@code size_t mi_usable_size(void const * p)} */
    public static @NativeType("size_t") long mi_usable_size(@Nullable @NativeType("void const *") ByteBuffer p) {
        return $.usable_size(memAddressSafe(p));
    }

    // --- [ mi_allocated_size ] ---

    /** {@code size_t mi_allocated_size(void const * p)} */
    public static @NativeType("size_t") long mi_allocated_size(@Nullable @NativeType("void const *") ByteBuffer p) {
        return $.allocated_size(memAddressSafe(p));
    }

    // --- [ mi_good_size ] ---

    /** {@code size_t mi_good_size(size_t size)} */
    public static @NativeType("size_t") long mi_good_size(@NativeType("size_t") long size) {
        return $.good_size(size);
    }

    // --- [ mi_free_sized ] ---

    /** {@code void mi_free_sized(void * p, size_t size)} */
    public static void mi_free_sized(@Nullable @NativeType("void *") ByteBuffer p) {
        $.free_sized(memAddressSafe(p), (long)remainingSafe(p));
    }

    /** {@code void mi_free_sized(void * p, size_t size)} */
    public static void mi_free_sized(@Nullable @NativeType("void *") ShortBuffer p) {
        $.free_sized(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 1);
    }

    /** {@code void mi_free_sized(void * p, size_t size)} */
    public static void mi_free_sized(@Nullable @NativeType("void *") IntBuffer p) {
        $.free_sized(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 2);
    }

    /** {@code void mi_free_sized(void * p, size_t size)} */
    public static void mi_free_sized(@Nullable @NativeType("void *") LongBuffer p) {
        $.free_sized(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 3);
    }

    /** {@code void mi_free_sized(void * p, size_t size)} */
    public static void mi_free_sized(@Nullable @NativeType("void *") FloatBuffer p) {
        $.free_sized(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 2);
    }

    /** {@code void mi_free_sized(void * p, size_t size)} */
    public static void mi_free_sized(@Nullable @NativeType("void *") DoubleBuffer p) {
        $.free_sized(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 3);
    }

    /** {@code void mi_free_sized(void * p, size_t size)} */
    public static void mi_free_sized(@Nullable @NativeType("void *") PointerBuffer p) {
        $.free_sized(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << POINTER_SHIFT);
    }

    // --- [ mi_free_size ] ---

    /** {@code void mi_free_size(void * p, size_t size)} */
    @Deprecated
    public static void mi_free_size(@Nullable @NativeType("void *") ByteBuffer p) {
        $.free_size(memAddressSafe(p), (long)remainingSafe(p));
    }

    /** {@code void mi_free_size(void * p, size_t size)} */
    @Deprecated
    public static void mi_free_size(@Nullable @NativeType("void *") ShortBuffer p) {
        $.free_size(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 1);
    }

    /** {@code void mi_free_size(void * p, size_t size)} */
    @Deprecated
    public static void mi_free_size(@Nullable @NativeType("void *") IntBuffer p) {
        $.free_size(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 2);
    }

    /** {@code void mi_free_size(void * p, size_t size)} */
    @Deprecated
    public static void mi_free_size(@Nullable @NativeType("void *") LongBuffer p) {
        $.free_size(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 3);
    }

    /** {@code void mi_free_size(void * p, size_t size)} */
    @Deprecated
    public static void mi_free_size(@Nullable @NativeType("void *") FloatBuffer p) {
        $.free_size(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 2);
    }

    /** {@code void mi_free_size(void * p, size_t size)} */
    @Deprecated
    public static void mi_free_size(@Nullable @NativeType("void *") DoubleBuffer p) {
        $.free_size(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 3);
    }

    /** {@code void mi_free_size(void * p, size_t size)} */
    @Deprecated
    public static void mi_free_size(@Nullable @NativeType("void *") PointerBuffer p) {
        $.free_size(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << POINTER_SHIFT);
    }

    // --- [ mi_free_small ] ---

    /** {@code void mi_free_small(void * p)} */
    public static void mi_free_small(@Nullable @NativeType("void *") ByteBuffer p) {
        $.free_small(memAddressSafe(p));
    }

    /** {@code void mi_free_small(void * p)} */
    public static void mi_free_small(@Nullable @NativeType("void *") ShortBuffer p) {
        $.free_small(memAddressSafe(p));
    }

    /** {@code void mi_free_small(void * p)} */
    public static void mi_free_small(@Nullable @NativeType("void *") IntBuffer p) {
        $.free_small(memAddressSafe(p));
    }

    /** {@code void mi_free_small(void * p)} */
    public static void mi_free_small(@Nullable @NativeType("void *") LongBuffer p) {
        $.free_small(memAddressSafe(p));
    }

    /** {@code void mi_free_small(void * p)} */
    public static void mi_free_small(@Nullable @NativeType("void *") FloatBuffer p) {
        $.free_small(memAddressSafe(p));
    }

    /** {@code void mi_free_small(void * p)} */
    public static void mi_free_small(@Nullable @NativeType("void *") DoubleBuffer p) {
        $.free_small(memAddressSafe(p));
    }

    /** {@code void mi_free_small(void * p)} */
    public static void mi_free_small(@Nullable @NativeType("void *") PointerBuffer p) {
        $.free_small(memAddressSafe(p));
    }

    // --- [ mi_free_small_nonnull ] ---

    /** {@code void mi_free_small_nonnull(void * p)} */
    public static void mi_free_small_nonnull(@NativeType("void *") ByteBuffer p) {
        $.free_small_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_nonnull(void * p)} */
    public static void mi_free_small_nonnull(@NativeType("void *") ShortBuffer p) {
        $.free_small_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_nonnull(void * p)} */
    public static void mi_free_small_nonnull(@NativeType("void *") IntBuffer p) {
        $.free_small_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_nonnull(void * p)} */
    public static void mi_free_small_nonnull(@NativeType("void *") LongBuffer p) {
        $.free_small_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_nonnull(void * p)} */
    public static void mi_free_small_nonnull(@NativeType("void *") FloatBuffer p) {
        $.free_small_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_nonnull(void * p)} */
    public static void mi_free_small_nonnull(@NativeType("void *") DoubleBuffer p) {
        $.free_small_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_nonnull(void * p)} */
    public static void mi_free_small_nonnull(@NativeType("void *") PointerBuffer p) {
        $.free_small_nonnull(memAddress(p));
    }

    // --- [ mi_free_sized_aligned ] ---

    /** {@code void mi_free_sized_aligned(void * p, size_t size, size_t alignment)} */
    public static void mi_free_sized_aligned(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long alignment) {
        $.free_sized_aligned(memAddressSafe(p), (long)remainingSafe(p), alignment);
    }

    /** {@code void mi_free_sized_aligned(void * p, size_t size, size_t alignment)} */
    public static void mi_free_sized_aligned(@Nullable @NativeType("void *") ShortBuffer p, @NativeType("size_t") long alignment) {
        $.free_sized_aligned(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 1, alignment);
    }

    /** {@code void mi_free_sized_aligned(void * p, size_t size, size_t alignment)} */
    public static void mi_free_sized_aligned(@Nullable @NativeType("void *") IntBuffer p, @NativeType("size_t") long alignment) {
        $.free_sized_aligned(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 2, alignment);
    }

    /** {@code void mi_free_sized_aligned(void * p, size_t size, size_t alignment)} */
    public static void mi_free_sized_aligned(@Nullable @NativeType("void *") LongBuffer p, @NativeType("size_t") long alignment) {
        $.free_sized_aligned(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 3, alignment);
    }

    /** {@code void mi_free_sized_aligned(void * p, size_t size, size_t alignment)} */
    public static void mi_free_sized_aligned(@Nullable @NativeType("void *") FloatBuffer p, @NativeType("size_t") long alignment) {
        $.free_sized_aligned(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 2, alignment);
    }

    /** {@code void mi_free_sized_aligned(void * p, size_t size, size_t alignment)} */
    public static void mi_free_sized_aligned(@Nullable @NativeType("void *") DoubleBuffer p, @NativeType("size_t") long alignment) {
        $.free_sized_aligned(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << 3, alignment);
    }

    /** {@code void mi_free_sized_aligned(void * p, size_t size, size_t alignment)} */
    public static void mi_free_sized_aligned(@Nullable @NativeType("void *") PointerBuffer p, @NativeType("size_t") long alignment) {
        $.free_sized_aligned(memAddressSafe(p), Integer.toUnsignedLong(remainingSafe(p)) << POINTER_SHIFT, alignment);
    }

    // --- [ mi_free_aligned ] ---

    /** {@code void mi_free_aligned(void * p, size_t alignment)} */
    public static void mi_free_aligned(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned(memAddressSafe(p), alignment);
    }

    /** {@code void mi_free_aligned(void * p, size_t alignment)} */
    public static void mi_free_aligned(@Nullable @NativeType("void *") ShortBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned(memAddressSafe(p), alignment);
    }

    /** {@code void mi_free_aligned(void * p, size_t alignment)} */
    public static void mi_free_aligned(@Nullable @NativeType("void *") IntBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned(memAddressSafe(p), alignment);
    }

    /** {@code void mi_free_aligned(void * p, size_t alignment)} */
    public static void mi_free_aligned(@Nullable @NativeType("void *") LongBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned(memAddressSafe(p), alignment);
    }

    /** {@code void mi_free_aligned(void * p, size_t alignment)} */
    public static void mi_free_aligned(@Nullable @NativeType("void *") FloatBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned(memAddressSafe(p), alignment);
    }

    /** {@code void mi_free_aligned(void * p, size_t alignment)} */
    public static void mi_free_aligned(@Nullable @NativeType("void *") DoubleBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned(memAddressSafe(p), alignment);
    }

    /** {@code void mi_free_aligned(void * p, size_t alignment)} */
    public static void mi_free_aligned(@Nullable @NativeType("void *") PointerBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned(memAddressSafe(p), alignment);
    }

    // --- [ mi_cfree ] ---

    /** {@code bool mi_cfree(void * p)} */
    public static @NativeType("bool") boolean mi_cfree(@Nullable @NativeType("void *") ByteBuffer p) {
        return $.cfree(memAddressSafe(p));
    }

    /** {@code bool mi_cfree(void * p)} */
    public static @NativeType("bool") boolean mi_cfree(@Nullable @NativeType("void *") ShortBuffer p) {
        return $.cfree(memAddressSafe(p));
    }

    /** {@code bool mi_cfree(void * p)} */
    public static @NativeType("bool") boolean mi_cfree(@Nullable @NativeType("void *") IntBuffer p) {
        return $.cfree(memAddressSafe(p));
    }

    /** {@code bool mi_cfree(void * p)} */
    public static @NativeType("bool") boolean mi_cfree(@Nullable @NativeType("void *") LongBuffer p) {
        return $.cfree(memAddressSafe(p));
    }

    /** {@code bool mi_cfree(void * p)} */
    public static @NativeType("bool") boolean mi_cfree(@Nullable @NativeType("void *") FloatBuffer p) {
        return $.cfree(memAddressSafe(p));
    }

    /** {@code bool mi_cfree(void * p)} */
    public static @NativeType("bool") boolean mi_cfree(@Nullable @NativeType("void *") DoubleBuffer p) {
        return $.cfree(memAddressSafe(p));
    }

    /** {@code bool mi_cfree(void * p)} */
    public static @NativeType("bool") boolean mi_cfree(@Nullable @NativeType("void *") PointerBuffer p) {
        return $.cfree(memAddressSafe(p));
    }

    // --- [ mi_malloc_aligned ] ---

    /** {@code void * mi_malloc_aligned(size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_malloc_aligned(@NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.malloc_aligned(size, alignment);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_malloc_aligned_at ] ---

    /** {@code void * mi_malloc_aligned_at(size_t size, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_malloc_aligned_at(@NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.malloc_aligned_at(size, alignment, offset);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_zalloc_aligned ] ---

    /** {@code void * mi_zalloc_aligned(size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_zalloc_aligned(@NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.zalloc_aligned(size, alignment);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_zalloc_aligned_at ] ---

    /** {@code void * mi_zalloc_aligned_at(size_t size, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_zalloc_aligned_at(@NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.zalloc_aligned_at(size, alignment, offset);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_calloc_aligned ] ---

    /** {@code void * mi_calloc_aligned(size_t count, size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_calloc_aligned(@NativeType("size_t") long count, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.calloc_aligned(count, size, alignment);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_calloc_aligned_at ] ---

    /** {@code void * mi_calloc_aligned_at(size_t count, size_t size, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_calloc_aligned_at(@NativeType("size_t") long count, @NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.calloc_aligned_at(count, size, alignment, offset);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_realloc_aligned ] ---

    /** {@code void * mi_realloc_aligned(void * p, size_t newsize, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_realloc_aligned(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment) {
        var __result = $.realloc_aligned(memAddressSafe(p), newsize, alignment);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_realloc_aligned_at ] ---

    /** {@code void * mi_realloc_aligned_at(void * p, size_t newsize, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_realloc_aligned_at(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.realloc_aligned_at(memAddressSafe(p), newsize, alignment, offset);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_register_deferred_free ] ---

    /** {@code void mi_register_deferred_free(mi_deferred_free_fun deferred_free, void * arg)} */
    public static void mi_register_deferred_free(@Nullable mi_deferred_free_fun deferred_free, @NativeType("void *") long arg) {
        $.register_deferred_free(memAddressSafe(deferred_free), arg);
    }

    // --- [ mi_register_output ] ---

    /** {@code void mi_register_output(mi_output_fun out, void * arg)} */
    public static void mi_register_output(@Nullable mi_output_fun out, @NativeType("void *") long arg) {
        $.register_output(memAddressSafe(out), arg);
    }

    // --- [ mi_register_error ] ---

    /** {@code void mi_register_error(mi_error_fun fun, void * arg)} */
    public static void mi_register_error(@Nullable mi_error_fun fun, @NativeType("void *") long arg) {
        $.register_error(memAddressSafe(fun), arg);
    }

    // --- [ mi_collect ] ---

    /** {@code void mi_collect(bool force)} */
    public static void mi_collect(@NativeType("bool") boolean force) {
        $.collect(force);
    }

    // --- [ mi_version ] ---

    /** {@code int mi_version(void)} */
    public static int mi_version() {
        return $.version();
    }

    // --- [ mi_options_print ] ---

    /** {@code void mi_options_print(void)} */
    public static void mi_options_print() {
        $.options_print();
    }

    // --- [ mi_process_info_print ] ---

    /** {@code void mi_process_info_print(void)} */
    public static void mi_process_info_print() {
        $.process_info_print();
    }

    // --- [ mi_options_print_out ] ---

    /** {@code void mi_options_print_out(mi_output_fun out, void * arg)} */
    public static void mi_options_print_out(@Nullable mi_output_fun out, @NativeType("void *") long arg) {
        $.options_print_out(memAddressSafe(out), arg);
    }

    // --- [ mi_process_info_print_out ] ---

    /** {@code void mi_process_info_print_out(mi_output_fun out, void * arg)} */
    public static void mi_process_info_print_out(@Nullable mi_output_fun out, @NativeType("void *") long arg) {
        $.process_info_print_out(memAddressSafe(out), arg);
    }

    // --- [ mi_process_info ] ---

    /** {@code void mi_process_info(size_t * elapsed_msecs, size_t * user_msecs, size_t * system_msecs, size_t * current_rss, size_t * peak_rss, size_t * current_commit, size_t * peak_commit, size_t * page_faults)} */
    public static void mi_process_info(@Nullable @NativeType("size_t *") PointerBuffer elapsed_msecs, @Nullable @NativeType("size_t *") PointerBuffer user_msecs, @Nullable @NativeType("size_t *") PointerBuffer system_msecs, @Nullable @NativeType("size_t *") PointerBuffer current_rss, @Nullable @NativeType("size_t *") PointerBuffer peak_rss, @Nullable @NativeType("size_t *") PointerBuffer current_commit, @Nullable @NativeType("size_t *") PointerBuffer peak_commit, @Nullable @NativeType("size_t *") PointerBuffer page_faults) {
        if (CHECKS) {
            checkSafe(elapsed_msecs, 1);
            checkSafe(user_msecs, 1);
            checkSafe(system_msecs, 1);
            checkSafe(current_rss, 1);
            checkSafe(peak_rss, 1);
            checkSafe(current_commit, 1);
            checkSafe(peak_commit, 1);
            checkSafe(page_faults, 1);
        }
        $.process_info(memAddressSafe(elapsed_msecs), memAddressSafe(user_msecs), memAddressSafe(system_msecs), memAddressSafe(current_rss), memAddressSafe(peak_rss), memAddressSafe(current_commit), memAddressSafe(peak_commit), memAddressSafe(page_faults));
    }

    // --- [ mi_process_init ] ---

    /** {@code void mi_process_init(void)} */
    public static void mi_process_init() {
        $.process_init();
    }

    // --- [ mi_process_done ] ---

    /** {@code void mi_process_done(void)} */
    public static void mi_process_done() {
        $.process_done();
    }

    // --- [ mi_thread_init ] ---

    /** {@code void mi_thread_init(void)} */
    public static void mi_thread_init() {
        $.thread_init();
    }

    // --- [ mi_thread_done ] ---

    /** {@code void mi_thread_done(void)} */
    public static void mi_thread_done() {
        $.thread_done();
    }

    // --- [ mi_thread_set_in_threadpool ] ---

    /** {@code void mi_thread_set_in_threadpool(void)} */
    public static void mi_thread_set_in_threadpool() {
        $.thread_set_in_threadpool();
    }

    // --- [ mi_umalloc ] ---

    /** {@code void * mi_umalloc(size_t size, size_t * usable_size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_umalloc(@NativeType("size_t") long size, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        var __result = $.umalloc(size, memAddressSafe(usable_size));
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_uzalloc ] ---

    /** {@code void * mi_uzalloc(size_t size, size_t * usable_size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_uzalloc(@NativeType("size_t") long size, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        var __result = $.uzalloc(size, memAddressSafe(usable_size));
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_ucalloc ] ---

    /** {@code void * mi_ucalloc(size_t count, size_t size, size_t * usable_size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_ucalloc(@NativeType("size_t") long count, @NativeType("size_t") long size, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        var __result = $.ucalloc(count, size, memAddressSafe(usable_size));
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_urealloc ] ---

    /** {@code void * mi_urealloc(void * p, size_t newsize, size_t * usable_size_pre, size_t * usable_size_post)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_urealloc(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @Nullable @NativeType("size_t *") PointerBuffer usable_size_pre, @Nullable @NativeType("size_t *") PointerBuffer usable_size_post) {
        if (CHECKS) {
            checkSafe(usable_size_pre, 1);
            checkSafe(usable_size_post, 1);
        }
        var __result = $.urealloc(memAddressSafe(p), newsize, memAddressSafe(usable_size_pre), memAddressSafe(usable_size_post));
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_ufree ] ---

    /** {@code void mi_ufree(void * p, size_t * usable_size)} */
    public static void mi_ufree(@Nullable @NativeType("void *") ByteBuffer p, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        $.ufree(memAddressSafe(p), memAddressSafe(usable_size));
    }

    /** {@code void mi_ufree(void * p, size_t * usable_size)} */
    public static void mi_ufree(@Nullable @NativeType("void *") ShortBuffer p, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        $.ufree(memAddressSafe(p), memAddressSafe(usable_size));
    }

    /** {@code void mi_ufree(void * p, size_t * usable_size)} */
    public static void mi_ufree(@Nullable @NativeType("void *") IntBuffer p, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        $.ufree(memAddressSafe(p), memAddressSafe(usable_size));
    }

    /** {@code void mi_ufree(void * p, size_t * usable_size)} */
    public static void mi_ufree(@Nullable @NativeType("void *") LongBuffer p, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        $.ufree(memAddressSafe(p), memAddressSafe(usable_size));
    }

    /** {@code void mi_ufree(void * p, size_t * usable_size)} */
    public static void mi_ufree(@Nullable @NativeType("void *") FloatBuffer p, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        $.ufree(memAddressSafe(p), memAddressSafe(usable_size));
    }

    /** {@code void mi_ufree(void * p, size_t * usable_size)} */
    public static void mi_ufree(@Nullable @NativeType("void *") DoubleBuffer p, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        $.ufree(memAddressSafe(p), memAddressSafe(usable_size));
    }

    /** {@code void mi_ufree(void * p, size_t * usable_size)} */
    public static void mi_ufree(@Nullable @NativeType("void *") PointerBuffer p, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        $.ufree(memAddressSafe(p), memAddressSafe(usable_size));
    }

    // --- [ mi_umalloc_aligned ] ---

    /** {@code void * mi_umalloc_aligned(size_t size, size_t alignment, size_t * usable_size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_umalloc_aligned(@NativeType("size_t") long size, @NativeType("size_t") long alignment, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        var __result = $.umalloc_aligned(size, alignment, memAddressSafe(usable_size));
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_uzalloc_aligned ] ---

    /** {@code void * mi_uzalloc_aligned(size_t size, size_t alignment, size_t * usable_size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_uzalloc_aligned(@NativeType("size_t") long size, @NativeType("size_t") long alignment, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        var __result = $.uzalloc_aligned(size, alignment, memAddressSafe(usable_size));
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_urealloc_aligned ] ---

    /** {@code void * mi_urealloc_aligned(void * p, size_t newsize, size_t alignment, size_t * usable_size_pre, size_t * usable_size_post)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_urealloc_aligned(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment, @Nullable @NativeType("size_t *") PointerBuffer usable_size_pre, @Nullable @NativeType("size_t *") PointerBuffer usable_size_post) {
        if (CHECKS) {
            checkSafe(usable_size_pre, 1);
            checkSafe(usable_size_post, 1);
        }
        var __result = $.urealloc_aligned(memAddressSafe(p), newsize, alignment, memAddressSafe(usable_size_pre), memAddressSafe(usable_size_post));
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_umalloc_small ] ---

    /** {@code void * mi_umalloc_small(size_t size, size_t * usable_size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_umalloc_small(@NativeType("size_t") long size, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        var __result = $.umalloc_small(size, memAddressSafe(usable_size));
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_uzalloc_small ] ---

    /** {@code void * mi_uzalloc_small(size_t size, size_t * usable_size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_uzalloc_small(@NativeType("size_t") long size, @Nullable @NativeType("size_t *") PointerBuffer usable_size) {
        if (CHECKS) {
            checkSafe(usable_size, 1);
        }
        var __result = $.uzalloc_small(size, memAddressSafe(usable_size));
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_heap_new ] ---

    /** {@code mi_heap_t * mi_heap_new(void)} */
    public static @NativeType("mi_heap_t *") long mi_heap_new() {
        return $.heap_new();
    }

    // --- [ mi_heap_delete ] ---

    /** {@code void mi_heap_delete(mi_heap_t * heap)} */
    public static void mi_heap_delete(@NativeType("mi_heap_t *") long heap) {
        $.heap_delete(heap);
    }

    // --- [ mi_heap_destroy ] ---

    /** {@code void mi_heap_destroy(mi_heap_t * heap)} */
    public static void mi_heap_destroy(@NativeType("mi_heap_t *") long heap) {
        $.heap_destroy(heap);
    }

    // --- [ mi_thread_heap_release ] ---

    /** {@code void mi_thread_heap_release(mi_heap_t * heap)} */
    public static void mi_thread_heap_release(@NativeType("mi_heap_t *") long heap) {
        $.thread_heap_release(heap);
    }

    // --- [ mi_heap_set_numa_affinity ] ---

    /** {@code void mi_heap_set_numa_affinity(mi_heap_t * heap, int numa_node)} */
    public static void mi_heap_set_numa_affinity(@NativeType("mi_heap_t *") long heap, int numa_node) {
        $.heap_set_numa_affinity(heap, numa_node);
    }

    // --- [ mi_heap_set_debug_fill_preserve ] ---

    /** {@code void mi_heap_set_debug_fill_preserve(mi_heap_t * heap, size_t preserve)} */
    public static void mi_heap_set_debug_fill_preserve(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long preserve) {
        $.heap_set_debug_fill_preserve(heap, preserve);
    }

    // --- [ mi_heap_collect ] ---

    /** {@code void mi_heap_collect(mi_heap_t * heap, bool force)} */
    public static void mi_heap_collect(@NativeType("mi_heap_t *") long heap, @NativeType("bool") boolean force) {
        $.heap_collect(heap, force);
    }

    // --- [ mi_heap_main ] ---

    /** {@code mi_heap_t * mi_heap_main(void)} */
    public static @NativeType("mi_heap_t *") long mi_heap_main() {
        return $.heap_main();
    }

    // --- [ mi_heap_of ] ---

    /** {@code mi_heap_t * mi_heap_of(void const * p)} */
    public static @NativeType("mi_heap_t *") long mi_heap_of(@Nullable @NativeType("void const *") ByteBuffer p) {
        return $.heap_of(memAddressSafe(p));
    }

    // --- [ mi_heap_contains ] ---

    /** {@code bool mi_heap_contains(mi_heap_t const * heap, void const * p)} */
    public static @NativeType("bool") boolean mi_heap_contains(@NativeType("mi_heap_t const *") long heap, @Nullable @NativeType("void const *") ByteBuffer p) {
        return $.heap_contains(heap, memAddressSafe(p));
    }

    // --- [ mi_any_heap_contains ] ---

    /** {@code bool mi_any_heap_contains(void const * p)} */
    public static @NativeType("bool") boolean mi_any_heap_contains(@Nullable @NativeType("void const *") ByteBuffer p) {
        return $.any_heap_contains(memAddressSafe(p));
    }

    // --- [ mi_heap_malloc ] ---

    /** {@code void * mi_heap_malloc(mi_heap_t * theap, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_malloc(@NativeType("mi_heap_t *") long theap, @NativeType("size_t") long size) {
        var __result = $.heap_malloc(theap, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_heap_zalloc ] ---

    /** {@code void * mi_heap_zalloc(mi_heap_t * heap, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_zalloc(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long size) {
        var __result = $.heap_zalloc(heap, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_heap_calloc ] ---

    /** {@code void * mi_heap_calloc(mi_heap_t * heap, size_t count, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_calloc(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long count, @NativeType("size_t") long size) {
        var __result = $.heap_calloc(heap, count, size);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_heap_mallocn ] ---

    /** {@code void * mi_heap_mallocn(mi_heap_t * heap, size_t count, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_mallocn(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long count, @NativeType("size_t") long size) {
        var __result = $.heap_mallocn(heap, count, size);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_heap_malloc_small ] ---

    /** {@code void * mi_heap_malloc_small(mi_heap_t * heap, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_malloc_small(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long size) {
        var __result = $.heap_malloc_small(heap, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_heap_zalloc_small ] ---

    /** {@code void * mi_heap_zalloc_small(mi_heap_t * heap, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_zalloc_small(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long size) {
        var __result = $.heap_zalloc_small(heap, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_heap_realloc ] ---

    /** {@code void * mi_heap_realloc(mi_heap_t * heap, void * p, size_t newsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_realloc(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.heap_realloc(heap, memAddressSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_heap_reallocn ] ---

    /** {@code void * mi_heap_reallocn(mi_heap_t * heap, void * p, size_t count, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_reallocn(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long count, @NativeType("size_t") long size) {
        var __result = $.heap_reallocn(heap, memAddressSafe(p), count, size);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_heap_reallocf ] ---

    /** {@code void * mi_heap_reallocf(mi_heap_t * theap, void * p, size_t newsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_reallocf(@NativeType("mi_heap_t *") long theap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.heap_reallocf(theap, memAddressSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_heap_malloc_aligned ] ---

    /** {@code void * mi_heap_malloc_aligned(mi_heap_t * heap, size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_malloc_aligned(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.heap_malloc_aligned(heap, size, alignment);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_heap_malloc_aligned_at ] ---

    /** {@code void * mi_heap_malloc_aligned_at(mi_heap_t * heap, size_t size, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_malloc_aligned_at(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.heap_malloc_aligned_at(heap, size, alignment, offset);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_heap_zalloc_aligned ] ---

    /** {@code void * mi_heap_zalloc_aligned(mi_heap_t * heap, size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_zalloc_aligned(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.heap_zalloc_aligned(heap, size, alignment);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_heap_zalloc_aligned_at ] ---

    /** {@code void * mi_heap_zalloc_aligned_at(mi_heap_t * heap, size_t size, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_zalloc_aligned_at(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.heap_zalloc_aligned_at(heap, size, alignment, offset);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_heap_calloc_aligned ] ---

    /** {@code void * mi_heap_calloc_aligned(mi_heap_t * heap, size_t count, size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_calloc_aligned(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long count, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.heap_calloc_aligned(heap, count, size, alignment);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_heap_calloc_aligned_at ] ---

    /** {@code void * mi_heap_calloc_aligned_at(mi_heap_t * heap, size_t count, size_t size, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_calloc_aligned_at(@NativeType("mi_heap_t *") long heap, @NativeType("size_t") long count, @NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.heap_calloc_aligned_at(heap, count, size, alignment, offset);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_heap_realloc_aligned ] ---

    /** {@code void * mi_heap_realloc_aligned(mi_heap_t * heap, void * p, size_t newsize, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_realloc_aligned(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment) {
        var __result = $.heap_realloc_aligned(heap, memAddressSafe(p), newsize, alignment);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_heap_realloc_aligned_at ] ---

    /** {@code void * mi_heap_realloc_aligned_at(mi_heap_t * heap, void * p, size_t newsize, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_realloc_aligned_at(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.heap_realloc_aligned_at(heap, memAddressSafe(p), newsize, alignment, offset);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_rezalloc_sized ] ---

    /** {@code void * mi_rezalloc_sized(void * p, size_t oldsize, size_t newsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_rezalloc_sized(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.rezalloc_sized(memAddressSafe(p), (long)remainingSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_rezalloc ] ---

    /** {@code void * mi_rezalloc(void * p, size_t newsize)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_rezalloc(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.rezalloc(memAddressSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_recalloc_sized ] ---

    /** {@code void * mi_recalloc_sized(void * p, size_t oldcount, size_t newcount, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_recalloc_sized(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long oldcount, @NativeType("size_t") long newcount, @NativeType("size_t") long size) {
        if (CHECKS) {
            checkSafe(p, oldcount * size);
        }
        var __result = $.recalloc_sized(memAddressSafe(p), oldcount, newcount, size);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_recalloc ] ---

    /** {@code void * mi_recalloc(void * p, size_t newcount, size_t size)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_recalloc(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newcount, @NativeType("size_t") long size) {
        var __result = $.recalloc(memAddressSafe(p), newcount, size);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_rezalloc_aligned_sized ] ---

    /** {@code void * mi_rezalloc_aligned_sized(void * p, size_t oldsize, size_t newsize, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_rezalloc_aligned_sized(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment) {
        var __result = $.rezalloc_aligned_sized(memAddressSafe(p), (long)remainingSafe(p), newsize, alignment);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_rezalloc_aligned ] ---

    /** {@code void * mi_rezalloc_aligned(void * p, size_t newsize, size_t alignment)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_rezalloc_aligned(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment) {
        var __result = $.rezalloc_aligned(memAddressSafe(p), newsize, alignment);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_rezalloc_aligned_at_sized ] ---

    /** {@code void * mi_rezalloc_aligned_at_sized(void * p, size_t oldsize, size_t newsize, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_rezalloc_aligned_at_sized(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.rezalloc_aligned_at_sized(memAddressSafe(p), (long)remainingSafe(p), newsize, alignment, offset);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_rezalloc_aligned_at ] ---

    /** {@code void * mi_rezalloc_aligned_at(void * p, size_t newsize, size_t alignment, size_t offset)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_rezalloc_aligned_at(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.rezalloc_aligned_at(memAddressSafe(p), newsize, alignment, offset);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_recalloc_aligned_sized ] ---

    /** {@code void * mi_recalloc_aligned_sized(void * p, size_t oldcount, size_t newcount, size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_recalloc_aligned_sized(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long oldcount, @NativeType("size_t") long newcount, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        if (CHECKS) {
            checkSafe(p, oldcount * size);
        }
        var __result = $.recalloc_aligned_sized(memAddressSafe(p), oldcount, newcount, size, alignment);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_recalloc_aligned ] ---

    /** {@code void * mi_recalloc_aligned(void * p, size_t newcount, size_t size, size_t alignment)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_recalloc_aligned(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newcount, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.recalloc_aligned(memAddressSafe(p), newcount, size, alignment);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_recalloc_aligned_at_sized ] ---

    /** {@code void * mi_recalloc_aligned_at_sized(void * p, size_t oldcount, size_t newcount, size_t size, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_recalloc_aligned_at_sized(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long oldcount, @NativeType("size_t") long newcount, @NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        if (CHECKS) {
            checkSafe(p, oldcount * size);
        }
        var __result = $.recalloc_aligned_at_sized(memAddressSafe(p), oldcount, newcount, size, alignment, offset);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_recalloc_aligned_at ] ---

    /** {@code void * mi_recalloc_aligned_at(void * p, size_t newcount, size_t size, size_t alignment, size_t offset)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_recalloc_aligned_at(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newcount, @NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.recalloc_aligned_at(memAddressSafe(p), newcount, size, alignment, offset);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_heap_rezalloc_sized ] ---

    /** {@code void * mi_heap_rezalloc_sized(mi_heap_t * heap, void * p, size_t oldsize, size_t newsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_rezalloc_sized(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.heap_rezalloc_sized(heap, memAddressSafe(p), (long)remainingSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_heap_rezalloc ] ---

    /** {@code void * mi_heap_rezalloc(mi_heap_t * heap, void * p, size_t newsize)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_rezalloc(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.heap_rezalloc(heap, memAddressSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_heap_recalloc_sized ] ---

    /** {@code void * mi_heap_recalloc_sized(mi_heap_t * heap, void * p, size_t oldcount, size_t newcount, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_recalloc_sized(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long oldcount, @NativeType("size_t") long newcount, @NativeType("size_t") long size) {
        if (CHECKS) {
            checkSafe(p, oldcount * size);
        }
        var __result = $.heap_recalloc_sized(heap, memAddressSafe(p), oldcount, newcount, size);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_heap_recalloc ] ---

    /** {@code void * mi_heap_recalloc(mi_heap_t * heap, void * p, size_t newcount, size_t size)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_recalloc(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newcount, @NativeType("size_t") long size) {
        var __result = $.heap_recalloc(heap, memAddressSafe(p), newcount, size);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_heap_rezalloc_aligned_sized ] ---

    /** {@code void * mi_heap_rezalloc_aligned_sized(mi_heap_t * heap, void * p, size_t oldsize, size_t newsize, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_rezalloc_aligned_sized(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment) {
        var __result = $.heap_rezalloc_aligned_sized(heap, memAddressSafe(p), (long)remainingSafe(p), newsize, alignment);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_heap_rezalloc_aligned ] ---

    /** {@code void * mi_heap_rezalloc_aligned(mi_heap_t * heap, void * p, size_t newsize, size_t alignment)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_rezalloc_aligned(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment) {
        var __result = $.heap_rezalloc_aligned(heap, memAddressSafe(p), newsize, alignment);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_heap_rezalloc_aligned_at_sized ] ---

    /** {@code void * mi_heap_rezalloc_aligned_at_sized(mi_heap_t * heap, void * p, size_t oldsize, size_t newsize, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_rezalloc_aligned_at_sized(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.heap_rezalloc_aligned_at_sized(heap, memAddressSafe(p), (long)remainingSafe(p), newsize, alignment, offset);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_heap_rezalloc_aligned_at ] ---

    /** {@code void * mi_heap_rezalloc_aligned_at(mi_heap_t * heap, void * p, size_t newsize, size_t alignment, size_t offset)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_rezalloc_aligned_at(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.heap_rezalloc_aligned_at(heap, memAddressSafe(p), newsize, alignment, offset);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_heap_recalloc_aligned_sized ] ---

    /** {@code void * mi_heap_recalloc_aligned_sized(mi_heap_t * heap, void * p, size_t oldcount, size_t newcount, size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_recalloc_aligned_sized(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long oldcount, @NativeType("size_t") long newcount, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        if (CHECKS) {
            checkSafe(p, oldcount * size);
        }
        var __result = $.heap_recalloc_aligned_sized(heap, memAddressSafe(p), oldcount, newcount, size, alignment);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_heap_recalloc_aligned ] ---

    /** {@code void * mi_heap_recalloc_aligned(mi_heap_t * heap, void * p, size_t newcount, size_t size, size_t alignment)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_recalloc_aligned(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newcount, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.heap_recalloc_aligned(heap, memAddressSafe(p), newcount, size, alignment);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_heap_recalloc_aligned_at_sized ] ---

    /** {@code void * mi_heap_recalloc_aligned_at_sized(mi_heap_t * heap, void * p, size_t oldcount, size_t newcount, size_t size, size_t alignment, size_t offset)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_recalloc_aligned_at_sized(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long oldcount, @NativeType("size_t") long newcount, @NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        if (CHECKS) {
            checkSafe(p, oldcount * size);
        }
        var __result = $.heap_recalloc_aligned_at_sized(heap, memAddressSafe(p), oldcount, newcount, size, alignment, offset);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_heap_recalloc_aligned_at ] ---

    /** {@code void * mi_heap_recalloc_aligned_at(mi_heap_t * heap, void * p, size_t newcount, size_t size, size_t alignment, size_t offset)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_heap_recalloc_aligned_at(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newcount, @NativeType("size_t") long size, @NativeType("size_t") long alignment, @NativeType("size_t") long offset) {
        var __result = $.heap_recalloc_aligned_at(heap, memAddressSafe(p), newcount, size, alignment, offset);
        return memByteBufferSafe(__result, (int)newcount * (int)size);
    }

    // --- [ mi_heap_visit_blocks ] ---

    /** {@code bool mi_heap_visit_blocks(mi_heap_t * heap, bool visit_blocks, mi_block_visit_fun visitor, void * arg)} */
    public static @NativeType("bool") boolean mi_heap_visit_blocks(@NativeType("mi_heap_t *") long heap, @NativeType("bool") boolean visit_blocks, mi_block_visit_fun visitor, @NativeType("void *") long arg) {
        return $.heap_visit_blocks(heap, visit_blocks, visitor.address(), arg);
    }

    // --- [ mi_heap_visit_abandoned_blocks ] ---

    /** {@code bool mi_heap_visit_abandoned_blocks(mi_heap_t * heap, bool visit_blocks, mi_block_visit_fun visitor, void * arg)} */
    public static @NativeType("bool") boolean mi_heap_visit_abandoned_blocks(@NativeType("mi_heap_t *") long heap, @NativeType("bool") boolean visit_blocks, mi_block_visit_fun visitor, @NativeType("void *") long arg) {
        return $.heap_visit_abandoned_blocks(heap, visit_blocks, visitor.address(), arg);
    }

    // --- [ mi_is_redirected ] ---

    /** {@code bool mi_is_redirected(void)} */
    public static @NativeType("bool") boolean mi_is_redirected() {
        return $.is_redirected();
    }

    // --- [ mi_reserve_huge_os_pages_interleave ] ---

    /** {@code int mi_reserve_huge_os_pages_interleave(size_t pages, size_t numa_nodes, size_t timeout_msecs)} */
    public static int mi_reserve_huge_os_pages_interleave(@NativeType("size_t") long pages, @NativeType("size_t") long numa_nodes, @NativeType("size_t") long timeout_msecs) {
        return $.reserve_huge_os_pages_interleave(pages, numa_nodes, timeout_msecs);
    }

    // --- [ mi_reserve_huge_os_pages_at ] ---

    /** {@code int mi_reserve_huge_os_pages_at(size_t pages, int numa_node, size_t timeout_msecs)} */
    public static int mi_reserve_huge_os_pages_at(@NativeType("size_t") long pages, int numa_node, @NativeType("size_t") long timeout_msecs) {
        return $.reserve_huge_os_pages_at(pages, numa_node, timeout_msecs);
    }

    // --- [ mi_reserve_os_memory ] ---

    /** {@code int mi_reserve_os_memory(size_t size, bool commit, bool allow_large)} */
    public static int mi_reserve_os_memory(@NativeType("size_t") long size, @NativeType("bool") boolean commit, @NativeType("bool") boolean allow_large) {
        return $.reserve_os_memory(size, commit, allow_large);
    }

    // --- [ mi_manage_os_memory ] ---

    /** {@code bool mi_manage_os_memory(void * start, size_t size, bool is_committed, bool is_pinned, bool is_zero, int numa_node)} */
    public static @NativeType("bool") boolean mi_manage_os_memory(@NativeType("void *") ByteBuffer start, @NativeType("bool") boolean is_committed, @NativeType("bool") boolean is_pinned, @NativeType("bool") boolean is_zero, int numa_node) {
        return $.manage_os_memory(memAddress(start), (long)start.remaining(), is_committed, is_pinned, is_zero, numa_node);
    }

    // --- [ mi_debug_show_arenas ] ---

    /** {@code void mi_debug_show_arenas(void)} */
    public static void mi_debug_show_arenas() {
        $.debug_show_arenas();
    }

    // --- [ mi_arenas_print ] ---

    /** {@code void mi_arenas_print(void)} */
    public static void mi_arenas_print() {
        $.arenas_print();
    }

    // --- [ mi_arenas_purge ] ---

    /** {@code void mi_arenas_purge(void)} */
    public static void mi_arenas_purge() {
        $.arenas_purge();
    }

    // --- [ mi_arena_min_alignment ] ---

    /** {@code size_t mi_arena_min_alignment(void)} */
    public static @NativeType("size_t") long mi_arena_min_alignment() {
        return $.arena_min_alignment();
    }

    // --- [ mi_arena_min_size ] ---

    /** {@code size_t mi_arena_min_size(void)} */
    public static @NativeType("size_t") long mi_arena_min_size() {
        return $.arena_min_size();
    }

    // --- [ mi_arena_max_object_size ] ---

    /** {@code size_t mi_arena_max_object_size(void)} */
    public static @NativeType("size_t") long mi_arena_max_object_size() {
        return $.arena_max_object_size();
    }

    // --- [ mi_arena_area ] ---

    /** {@code void * mi_arena_area(mi_arena_id_t arena_id, size_t * size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_arena_area(@NativeType("mi_arena_id_t") long arena_id) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var size = stack.callocPointer(1);
        try {
            var __result = $.arena_area(arena_id, memAddress(size));
            return memByteBufferSafe(__result, (int)size.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ mi_reserve_huge_os_pages_at_ex ] ---

    /** {@code int mi_reserve_huge_os_pages_at_ex(size_t pages, int numa_node, size_t timeout_msecs, bool exclusive, mi_arena_id_t * arena_id)} */
    public static int mi_reserve_huge_os_pages_at_ex(@NativeType("size_t") long pages, int numa_node, @NativeType("size_t") long timeout_msecs, @NativeType("bool") boolean exclusive, @Nullable @NativeType("mi_arena_id_t *") PointerBuffer arena_id) {
        if (CHECKS) {
            checkSafe(arena_id, 1);
        }
        return $.reserve_huge_os_pages_at_ex(pages, numa_node, timeout_msecs, exclusive, memAddressSafe(arena_id));
    }

    // --- [ mi_reserve_os_memory_ex ] ---

    /** {@code int mi_reserve_os_memory_ex(size_t size, bool commit, bool allow_large, bool exclusive, mi_arena_id_t * arena_id)} */
    public static int mi_reserve_os_memory_ex(@NativeType("size_t") long size, @NativeType("bool") boolean commit, @NativeType("bool") boolean allow_large, @NativeType("bool") boolean exclusive, @Nullable @NativeType("mi_arena_id_t *") PointerBuffer arena_id) {
        if (CHECKS) {
            checkSafe(arena_id, 1);
        }
        return $.reserve_os_memory_ex(size, commit, allow_large, exclusive, memAddressSafe(arena_id));
    }

    // --- [ mi_manage_os_memory_ex ] ---

    /** {@code bool mi_manage_os_memory_ex(void * start, size_t size, bool is_committed, bool is_pinned, bool is_zero, int numa_node, bool exclusive, mi_arena_id_t * arena_id)} */
    public static @NativeType("bool") boolean mi_manage_os_memory_ex(@NativeType("void *") ByteBuffer start, @NativeType("bool") boolean is_committed, @NativeType("bool") boolean is_pinned, @NativeType("bool") boolean is_zero, int numa_node, @NativeType("bool") boolean exclusive, @Nullable @NativeType("mi_arena_id_t *") PointerBuffer arena_id) {
        if (CHECKS) {
            checkSafe(arena_id, 1);
        }
        return $.manage_os_memory_ex(memAddress(start), (long)start.remaining(), is_committed, is_pinned, is_zero, numa_node, exclusive, memAddressSafe(arena_id));
    }

    // --- [ mi_arena_contains ] ---

    /** {@code bool mi_arena_contains(mi_arena_id_t arena_id, void const * p)} */
    public static @NativeType("bool") boolean mi_arena_contains(@NativeType("mi_arena_id_t") long arena_id, @Nullable @NativeType("void const *") ByteBuffer p) {
        return $.arena_contains(arena_id, memAddressSafe(p));
    }

    // --- [ mi_heap_new_in_arena ] ---

    /** {@code mi_heap_t * mi_heap_new_in_arena(mi_arena_id_t arena_id)} */
    public static @NativeType("mi_heap_t *") long mi_heap_new_in_arena(@NativeType("mi_arena_id_t") long arena_id) {
        return $.heap_new_in_arena(arena_id);
    }

    // --- [ mi_subproc_main ] ---

    /** {@code mi_subproc_id_t mi_subproc_main(void)} */
    public static void nmi_subproc_main(long __result) {
        $.subproc_main((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size));
    }

    /** {@code mi_subproc_id_t mi_subproc_main(void)} */
    public static mi_subproc_id_t mi_subproc_main(mi_subproc_id_t __result) {
        nmi_subproc_main(__result.address());
        return __result;
    }

    // --- [ mi_subproc_current ] ---

    /** {@code mi_subproc_id_t mi_subproc_current(void)} */
    public static void nmi_subproc_current(long __result) {
        $.subproc_current((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size));
    }

    /** {@code mi_subproc_id_t mi_subproc_current(void)} */
    public static mi_subproc_id_t mi_subproc_current(mi_subproc_id_t __result) {
        nmi_subproc_current(__result.address());
        return __result;
    }

    // --- [ mi_subproc_new ] ---

    /** {@code mi_subproc_id_t mi_subproc_new(void)} */
    public static void nmi_subproc_new(long __result) {
        $.subproc_new((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size));
    }

    /** {@code mi_subproc_id_t mi_subproc_new(void)} */
    public static mi_subproc_id_t mi_subproc_new(mi_subproc_id_t __result) {
        nmi_subproc_new(__result.address());
        return __result;
    }

    // --- [ mi_subproc_destroy ] ---

    /** {@code void mi_subproc_destroy(mi_subproc_id_t subproc)} */
    public static void nmi_subproc_destroy(long subproc) {
        $.subproc_destroy(mi_subproc_id_t.$.ofAddress(subproc));
    }

    /** {@code void mi_subproc_destroy(mi_subproc_id_t subproc)} */
    public static void mi_subproc_destroy(mi_subproc_id_t subproc) {
        nmi_subproc_destroy(subproc.address());
    }

    // --- [ mi_subproc_add_current_thread ] ---

    /** {@code void mi_subproc_add_current_thread(mi_subproc_id_t subproc)} */
    public static void nmi_subproc_add_current_thread(long subproc) {
        $.subproc_add_current_thread(mi_subproc_id_t.$.ofAddress(subproc));
    }

    /** {@code void mi_subproc_add_current_thread(mi_subproc_id_t subproc)} */
    public static void mi_subproc_add_current_thread(mi_subproc_id_t subproc) {
        nmi_subproc_add_current_thread(subproc.address());
    }

    // --- [ mi_subproc_visit_heaps ] ---

    /** {@code bool mi_subproc_visit_heaps(mi_subproc_id_t subproc, mi_heap_visit_fun visitor, void * arg)} */
    public static boolean nmi_subproc_visit_heaps(long subproc, long visitor, long arg) {
        return $.subproc_visit_heaps(mi_subproc_id_t.$.ofAddress(subproc), visitor, arg);
    }

    /** {@code bool mi_subproc_visit_heaps(mi_subproc_id_t subproc, mi_heap_visit_fun visitor, void * arg)} */
    public static @NativeType("bool") boolean mi_subproc_visit_heaps(mi_subproc_id_t subproc, mi_heap_visit_fun visitor, @NativeType("void *") long arg) {
        return nmi_subproc_visit_heaps(subproc.address(), visitor.address(), arg);
    }

    // --- [ mi_heap_get_theap ] ---

    /** {@code mi_theap_t * mi_heap_get_theap(mi_heap_t * heap)} */
    public static @NativeType("mi_theap_t *") long mi_heap_get_theap(@NativeType("mi_heap_t *") long heap) {
        return $.heap_get_theap(heap);
    }

    // --- [ mi_heap_theap ] ---

    /** {@code mi_theap_t * mi_heap_theap(mi_heap_t * heap)} */
    @Deprecated
    public static @NativeType("mi_theap_t *") long mi_heap_theap(@NativeType("mi_heap_t *") long heap) {
        return $.heap_theap(heap);
    }

    // --- [ mi_theap_get_heap ] ---

    /** {@code mi_heap_t * mi_theap_get_heap(mi_theap_t const * theap)} */
    public static @NativeType("mi_heap_t *") long mi_theap_get_heap(@NativeType("mi_theap_t const *") long theap) {
        return $.theap_get_heap(theap);
    }

    // --- [ mi_theap_set_default ] ---

    /** {@code mi_theap_t * mi_theap_set_default(mi_theap_t * theap)} */
    public static @NativeType("mi_theap_t *") long mi_theap_set_default(@NativeType("mi_theap_t *") long theap) {
        return $.theap_set_default(theap);
    }

    // --- [ mi_theap_get_default ] ---

    /** {@code mi_theap_t * mi_theap_get_default(void)} */
    public static @NativeType("mi_theap_t *") long mi_theap_get_default() {
        return $.theap_get_default();
    }

    // --- [ mi_theap_collect ] ---

    /** {@code void mi_theap_collect(mi_theap_t * theap, bool force)} */
    public static void mi_theap_collect(@NativeType("mi_theap_t *") long theap, @NativeType("bool") boolean force) {
        $.theap_collect(theap, force);
    }

    // --- [ mi_theap_malloc ] ---

    /** {@code void * mi_theap_malloc(mi_theap_t * theap, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_malloc(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size) {
        var __result = $.theap_malloc(theap, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_theap_zalloc ] ---

    /** {@code void * mi_theap_zalloc(mi_theap_t * theap, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_zalloc(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size) {
        var __result = $.theap_zalloc(theap, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_theap_calloc ] ---

    /** {@code void * mi_theap_calloc(mi_theap_t * theap, size_t count, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_calloc(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long count, @NativeType("size_t") long size) {
        var __result = $.theap_calloc(theap, count, size);
        return memByteBufferSafe(__result, (int)count * (int)size);
    }

    // --- [ mi_theap_malloc_small ] ---

    /** {@code void * mi_theap_malloc_small(mi_theap_t * theap, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_malloc_small(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size) {
        var __result = $.theap_malloc_small(theap, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_theap_zalloc_small ] ---

    /** {@code void * mi_theap_zalloc_small(mi_theap_t * theap, size_t size)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_zalloc_small(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size) {
        var __result = $.theap_zalloc_small(theap, size);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_theap_malloc_aligned ] ---

    /** {@code void * mi_theap_malloc_aligned(mi_theap_t * theap, size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_malloc_aligned(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.theap_malloc_aligned(theap, size, alignment);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_theap_zalloc_aligned ] ---

    /** {@code void * mi_theap_zalloc_aligned(mi_theap_t * theap, size_t size, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_zalloc_aligned(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        var __result = $.theap_zalloc_aligned(theap, size, alignment);
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ mi_theap_realloc ] ---

    /** {@code void * mi_theap_realloc(mi_theap_t * theap, void * p, size_t newsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_realloc(@NativeType("mi_theap_t *") long theap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.theap_realloc(theap, memAddressSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_theap_realloc_aligned ] ---

    /** {@code void * mi_theap_realloc_aligned(mi_theap_t * theap, void * p, size_t newsize, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_realloc_aligned(@NativeType("mi_theap_t *") long theap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment) {
        var __result = $.theap_realloc_aligned(theap, memAddressSafe(p), newsize, alignment);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_theap_rezalloc_sized ] ---

    /** {@code void * mi_theap_rezalloc_sized(mi_theap_t * theap, void * p, size_t oldsize, size_t newsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_rezalloc_sized(@NativeType("mi_theap_t *") long theap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.theap_rezalloc_sized(theap, memAddressSafe(p), (long)remainingSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_theap_rezalloc_aligned_sized ] ---

    /** {@code void * mi_theap_rezalloc_aligned_sized(mi_theap_t * theap, void * p, size_t oldsize, size_t newsize, size_t alignment)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_rezalloc_aligned_sized(@NativeType("mi_theap_t *") long theap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize, @NativeType("size_t") long alignment) {
        var __result = $.theap_rezalloc_aligned_sized(theap, memAddressSafe(p), (long)remainingSafe(p), newsize, alignment);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_theap_rezalloc ] ---

    /** {@code void * mi_theap_rezalloc(mi_theap_t * theap, void * p, size_t newsize)} */
    @Deprecated
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_rezalloc(@NativeType("mi_theap_t *") long theap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long newsize) {
        var __result = $.theap_rezalloc(theap, memAddressSafe(p), newsize);
        return memByteBufferSafe(__result, (int)newsize);
    }

    // --- [ mi_theap_guarded_set_sample_rate ] ---

    /** {@code void mi_theap_guarded_set_sample_rate(mi_theap_t * theap, size_t sample_rate, size_t seed)} */
    public static void mi_theap_guarded_set_sample_rate(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long sample_rate, @NativeType("size_t") long seed) {
        $.theap_guarded_set_sample_rate(theap, sample_rate, seed);
    }

    // --- [ mi_theap_guarded_set_size_bound ] ---

    /** {@code void mi_theap_guarded_set_size_bound(mi_theap_t * theap, size_t min, size_t max)} */
    public static void mi_theap_guarded_set_size_bound(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long min, @NativeType("size_t") long max) {
        $.theap_guarded_set_size_bound(theap, min, max);
    }

    // --- [ mi_manage_memory ] ---

    /** {@code bool mi_manage_memory(void * start, size_t size, bool is_committed, bool is_pinned, bool is_zero, int numa_node, bool exclusive, mi_commit_fun_t commit_fun, void * commit_fun_arg, mi_arena_id_t * arena_id)} */
    public static @NativeType("bool") boolean mi_manage_memory(@NativeType("void *") ByteBuffer start, @NativeType("bool") boolean is_committed, @NativeType("bool") boolean is_pinned, @NativeType("bool") boolean is_zero, int numa_node, @NativeType("bool") boolean exclusive, mi_commit_fun_t commit_fun, @NativeType("void *") long commit_fun_arg, @Nullable @NativeType("mi_arena_id_t *") PointerBuffer arena_id) {
        if (CHECKS) {
            checkSafe(arena_id, 1);
        }
        return $.manage_memory(memAddress(start), (long)start.remaining(), is_committed, is_pinned, is_zero, numa_node, exclusive, commit_fun.address(), commit_fun_arg, memAddressSafe(arena_id));
    }

    // --- [ mi_unsafe_heap_page_is_under_utilized ] ---

    /** {@code bool mi_unsafe_heap_page_is_under_utilized(mi_heap_t * heap, void * p, size_t perc_threshold)} */
    public static @NativeType("bool") boolean mi_unsafe_heap_page_is_under_utilized(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long perc_threshold) {
        return $.unsafe_heap_page_is_under_utilized(heap, memAddressSafe(p), perc_threshold);
    }

    // --- [ mi_theap_delete ] ---

    /** {@code void mi_theap_delete(mi_theap_t * theap)} */
    public static void mi_theap_delete(@NativeType("mi_theap_t *") long theap) {
        $.theap_delete(theap);
    }

    // --- [ mi_theap_quiescent_abandon ] ---

    /** {@code void mi_theap_quiescent_abandon(mi_theap_t * theap)} */
    public static void mi_theap_quiescent_abandon(@NativeType("mi_theap_t *") long theap) {
        $.theap_quiescent_abandon(theap);
    }

    // --- [ mi_thread_id_of ] ---

    /** {@code size_t mi_thread_id_of(void const * p)} */
    public static @NativeType("size_t") long mi_thread_id_of(@Nullable @NativeType("void const *") ByteBuffer p) {
        return $.thread_id_of(memAddressSafe(p));
    }

    // --- [ mi_option_is_enabled ] ---

    /** {@code bool mi_option_is_enabled(mi_option_t option)} */
    public static @NativeType("bool") boolean mi_option_is_enabled(@NativeType("mi_option_t") int option) {
        return $.option_is_enabled(option);
    }

    // --- [ mi_option_enable ] ---

    /** {@code void mi_option_enable(mi_option_t option)} */
    public static void mi_option_enable(@NativeType("mi_option_t") int option) {
        $.option_enable(option);
    }

    // --- [ mi_option_disable ] ---

    /** {@code void mi_option_disable(mi_option_t option)} */
    public static void mi_option_disable(@NativeType("mi_option_t") int option) {
        $.option_disable(option);
    }

    // --- [ mi_option_set_enabled ] ---

    /** {@code void mi_option_set_enabled(mi_option_t option, bool enable)} */
    public static void mi_option_set_enabled(@NativeType("mi_option_t") int option, @NativeType("bool") boolean enable) {
        $.option_set_enabled(option, enable);
    }

    // --- [ mi_option_set_enabled_default ] ---

    /** {@code void mi_option_set_enabled_default(mi_option_t option, bool enable)} */
    public static void mi_option_set_enabled_default(@NativeType("mi_option_t") int option, @NativeType("bool") boolean enable) {
        $.option_set_enabled_default(option, enable);
    }

    // --- [ mi_option_get ] ---

    /** {@code long mi_option_get(mi_option_t option)} */
    public static long mi_option_get(@NativeType("mi_option_t") int option) {
        return $.option_get(option);
    }

    // --- [ mi_option_get_clamp ] ---

    /** {@code long mi_option_get_clamp(mi_option_t option, long min, long max)} */
    public static long mi_option_get_clamp(@NativeType("mi_option_t") int option, long min, long max) {
        return $.option_get_clamp(option, min, max);
    }

    // --- [ mi_option_get_size ] ---

    /** {@code size_t mi_option_get_size(mi_option_t option)} */
    public static @NativeType("size_t") long mi_option_get_size(@NativeType("mi_option_t") int option) {
        return $.option_get_size(option);
    }

    // --- [ mi_option_set ] ---

    /** {@code void mi_option_set(mi_option_t option, long value)} */
    public static void mi_option_set(@NativeType("mi_option_t") int option, long value) {
        $.option_set(option, value);
    }

    // --- [ mi_option_set_default ] ---

    /** {@code void mi_option_set_default(mi_option_t option, long value)} */
    public static void mi_option_set_default(@NativeType("mi_option_t") int option, long value) {
        $.option_set_default(option, value);
    }

    // --- [ mi_free_aligned_sized ] ---

    /** {@code void mi_free_aligned_sized(void * p, size_t alignment, size_t size)} */
    public static void mi_free_aligned_sized(@Nullable @NativeType("void *") ByteBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(p), alignment, (long)remainingSafe(p));
    }

    /** {@code void mi_free_aligned_sized(void * p, size_t alignment, size_t size)} */
    public static void mi_free_aligned_sized(@Nullable @NativeType("void *") ShortBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(p), alignment, Integer.toUnsignedLong(remainingSafe(p)) << 1);
    }

    /** {@code void mi_free_aligned_sized(void * p, size_t alignment, size_t size)} */
    public static void mi_free_aligned_sized(@Nullable @NativeType("void *") IntBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(p), alignment, Integer.toUnsignedLong(remainingSafe(p)) << 2);
    }

    /** {@code void mi_free_aligned_sized(void * p, size_t alignment, size_t size)} */
    public static void mi_free_aligned_sized(@Nullable @NativeType("void *") LongBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(p), alignment, Integer.toUnsignedLong(remainingSafe(p)) << 3);
    }

    /** {@code void mi_free_aligned_sized(void * p, size_t alignment, size_t size)} */
    public static void mi_free_aligned_sized(@Nullable @NativeType("void *") FloatBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(p), alignment, Integer.toUnsignedLong(remainingSafe(p)) << 2);
    }

    /** {@code void mi_free_aligned_sized(void * p, size_t alignment, size_t size)} */
    public static void mi_free_aligned_sized(@Nullable @NativeType("void *") DoubleBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(p), alignment, Integer.toUnsignedLong(remainingSafe(p)) << 3);
    }

    /** {@code void mi_free_aligned_sized(void * p, size_t alignment, size_t size)} */
    public static void mi_free_aligned_sized(@Nullable @NativeType("void *") PointerBuffer p, @NativeType("size_t") long alignment) {
        $.free_aligned_sized(memAddressSafe(p), alignment, Integer.toUnsignedLong(remainingSafe(p)) << POINTER_SHIFT);
    }

    // --- [ mi_wzalloc_small ] ---

    /** {@code void * mi_wzalloc_small(size_t wsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_wzalloc_small(@NativeType("size_t") long wsize) {
        var __result = $.wzalloc_small(wsize);
        return memByteBufferSafe(__result, (int)wsize * Pointer.POINTER_SIZE);
    }

    // --- [ mi_wmalloc_small ] ---

    /** {@code void * mi_wmalloc_small(size_t wsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_wmalloc_small(@NativeType("size_t") long wsize) {
        var __result = $.wmalloc_small(wsize);
        return memByteBufferSafe(__result, (int)wsize * Pointer.POINTER_SIZE);
    }

    // --- [ mi_theap_wmalloc_small ] ---

    /** {@code void * mi_theap_wmalloc_small(mi_theap_t * theap, size_t wsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_wmalloc_small(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long wsize) {
        var __result = $.theap_wmalloc_small(theap, wsize);
        return memByteBufferSafe(__result, (int)wsize * Pointer.POINTER_SIZE);
    }

    // --- [ mi_theap_wzalloc_small ] ---

    /** {@code void * mi_theap_wzalloc_small(mi_theap_t * theap, size_t wsize)} */
    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_wzalloc_small(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long wsize) {
        var __result = $.theap_wzalloc_small(theap, wsize);
        return memByteBufferSafe(__result, (int)wsize * Pointer.POINTER_SIZE);
    }

    // --- [ mi_free_small_local ] ---

    /** {@code void mi_free_small_local(void * p)} */
    public static void mi_free_small_local(@Nullable @NativeType("void *") ByteBuffer p) {
        $.free_small_local(memAddressSafe(p));
    }

    /** {@code void mi_free_small_local(void * p)} */
    public static void mi_free_small_local(@Nullable @NativeType("void *") ShortBuffer p) {
        $.free_small_local(memAddressSafe(p));
    }

    /** {@code void mi_free_small_local(void * p)} */
    public static void mi_free_small_local(@Nullable @NativeType("void *") IntBuffer p) {
        $.free_small_local(memAddressSafe(p));
    }

    /** {@code void mi_free_small_local(void * p)} */
    public static void mi_free_small_local(@Nullable @NativeType("void *") LongBuffer p) {
        $.free_small_local(memAddressSafe(p));
    }

    /** {@code void mi_free_small_local(void * p)} */
    public static void mi_free_small_local(@Nullable @NativeType("void *") FloatBuffer p) {
        $.free_small_local(memAddressSafe(p));
    }

    /** {@code void mi_free_small_local(void * p)} */
    public static void mi_free_small_local(@Nullable @NativeType("void *") DoubleBuffer p) {
        $.free_small_local(memAddressSafe(p));
    }

    /** {@code void mi_free_small_local(void * p)} */
    public static void mi_free_small_local(@Nullable @NativeType("void *") PointerBuffer p) {
        $.free_small_local(memAddressSafe(p));
    }

    // --- [ mi_free_small_local_nonnull ] ---

    /** {@code void mi_free_small_local_nonnull(void * p)} */
    public static void mi_free_small_local_nonnull(@NativeType("void *") ByteBuffer p) {
        $.free_small_local_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_local_nonnull(void * p)} */
    public static void mi_free_small_local_nonnull(@NativeType("void *") ShortBuffer p) {
        $.free_small_local_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_local_nonnull(void * p)} */
    public static void mi_free_small_local_nonnull(@NativeType("void *") IntBuffer p) {
        $.free_small_local_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_local_nonnull(void * p)} */
    public static void mi_free_small_local_nonnull(@NativeType("void *") LongBuffer p) {
        $.free_small_local_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_local_nonnull(void * p)} */
    public static void mi_free_small_local_nonnull(@NativeType("void *") FloatBuffer p) {
        $.free_small_local_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_local_nonnull(void * p)} */
    public static void mi_free_small_local_nonnull(@NativeType("void *") DoubleBuffer p) {
        $.free_small_local_nonnull(memAddress(p));
    }

    /** {@code void mi_free_small_local_nonnull(void * p)} */
    public static void mi_free_small_local_nonnull(@NativeType("void *") PointerBuffer p) {
        $.free_small_local_nonnull(memAddress(p));
    }

    // --- [ mi_aligned_alloc ] ---

    /** {@code void * mi_aligned_alloc(size_t alignment, size_t size)} */
    private static @Nullable @NativeType("void *") ByteBuffer mi_aligned_alloc(@NativeType("size_t") long alignment, @NativeType("size_t") long size) {
        var __result = $.aligned_alloc(alignment, size);
        return memByteBufferSafe(__result, (int)size);
    }

    public static @NativeType("size_t") long mi_wsize_from_size(@NativeType("size_t") long size) {
        return (size + Pointer.POINTER_SIZE - 1) >>> Pointer.POINTER_SHIFT;
    }

    public static @NativeType("void *") long nmi_malloc_csize(@NativeType("size_t") long size) {
        return Long.compareUnsigned(size, MI_SMALL_SIZE_MAX) <= 0 ? $.wmalloc_small(mi_wsize_from_size(size)) : $.malloc(size);
    }

    public static @Nullable @NativeType("void *") ByteBuffer mi_malloc_csize(@NativeType("size_t") long size) {
        return memByteBufferSafe(nmi_malloc_csize(size), (int)size);
    }

    public static @NativeType("void *") long nmi_zalloc_csize(@NativeType("size_t") long size) {
        return Long.compareUnsigned(size, MI_SMALL_SIZE_MAX) <= 0 ? $.wzalloc_small(mi_wsize_from_size(size)) : $.zalloc(size);
    }

    public static @Nullable @NativeType("void *") ByteBuffer mi_zalloc_csize(@NativeType("size_t") long size) {
        return memByteBufferSafe(nmi_zalloc_csize(size), (int)size);
    }

    public static @NativeType("void *") long nmi_theap_malloc_csize(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size) {
        return Long.compareUnsigned(size, MI_SMALL_SIZE_MAX) <= 0 ? $.theap_wmalloc_small(theap, mi_wsize_from_size(size)) : $.theap_malloc(theap, size);
    }

    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_malloc_csize(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size) {
        return memByteBufferSafe(nmi_theap_malloc_csize(theap, size), (int)size);
    }

    public static @NativeType("void *") long nmi_theap_zalloc_csize(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size) {
        return Long.compareUnsigned(size, MI_SMALL_SIZE_MAX) <= 0 ? $.theap_wzalloc_small(theap, mi_wsize_from_size(size)) : $.theap_zalloc(theap, size);
    }

    public static @Nullable @NativeType("void *") ByteBuffer mi_theap_zalloc_csize(@NativeType("mi_theap_t *") long theap, @NativeType("size_t") long size) {
        return memByteBufferSafe(nmi_theap_zalloc_csize(theap, size), (int)size);
    }

    public static void mi_free_csize(@NativeType("void *") long p, @NativeType("size_t") long size) {
        if (Long.compareUnsigned(size, MI_SMALL_SIZE_MAX) <= 0) {
            $.free_small(p);
        } else {
            $.free(p);
        }
    }

    public static void mi_free_csize_nonnull(@NativeType("void *") long p, @NativeType("size_t") long size) {
        if (Long.compareUnsigned(size, MI_SMALL_SIZE_MAX) <= 0) {
            $.free_small_nonnull(p);
        } else {
            $.free(p);
        }
    }

    public static void mi_free_csize_aligned(@NativeType("void *") long p, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        if (Long.compareUnsigned(alignment, size) <= 0) {
            mi_free_csize(p, size);
        } else {
            $.free(p);
        }
    }

    public static void mi_free_csize_aligned_nonnull(@NativeType("void *") long p, @NativeType("size_t") long size, @NativeType("size_t") long alignment) {
        if (Long.compareUnsigned(alignment, size) <= 0) {
            mi_free_csize_nonnull(p, size);
        } else {
            $.free(p);
        }
    }

    public static final class Allocator implements MemoryAllocator {
        public Allocator() { }

        @Override public long getMalloc()                              { return MIMALLOC.getFunctionAddress("mi_malloc"); }
        @Override public long getCalloc()                              { return MIMALLOC.getFunctionAddress("mi_calloc"); }
        @Override public long getRealloc()                             { return MIMALLOC.getFunctionAddress("mi_realloc"); }
        @Override public long getFree()                                { return MIMALLOC.getFunctionAddress("mi_free"); }
        @Override public long getAlignedAlloc()                        { return MIMALLOC.getFunctionAddress("mi_aligned_alloc"); }
        @Override public long getAlignedFree()                         { return MIMALLOC.getFunctionAddress("mi_free"); }

        @Override public long malloc(long size)                        { return $.malloc(size); }
        @Override public long calloc(long num, long size)              { return $.calloc(num, size); }
        @Override public long realloc(long ptr, long size)             { return $.realloc(ptr, size); }
        @Override public void free(long ptr)                           { $.free(ptr); }
        @Override public long aligned_alloc(long alignment, long size) { return $.malloc_aligned(size, alignment); }
        @Override public void aligned_free(long ptr)                   { $.free(ptr); }
    }

}