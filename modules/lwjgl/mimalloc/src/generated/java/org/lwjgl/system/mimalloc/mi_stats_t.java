/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.mimalloc;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.mimalloc.mimalloc_stats.*;

/**
 * <pre><code>
 * struct mi_stats_t {
 *     size_t size;
 *     size_t version;
 *     {@link mi_stat_count_t mi_stat_count_t} pages;
 *     {@link mi_stat_count_t mi_stat_count_t} reserved;
 *     {@link mi_stat_count_t mi_stat_count_t} committed;
 *     {@link mi_stat_counter_t mi_stat_counter_t} reset;
 *     {@link mi_stat_counter_t mi_stat_counter_t} purged;
 *     {@link mi_stat_count_t mi_stat_count_t} page_committed;
 *     {@link mi_stat_count_t mi_stat_count_t} pages_abandoned;
 *     {@link mi_stat_count_t mi_stat_count_t} threads;
 *     {@link mi_stat_count_t mi_stat_count_t} allocated;
 *     {@link mi_stat_counter_t mi_stat_counter_t} malloc_count;
 *     {@link mi_stat_counter_t mi_stat_counter_t} free_count;
 *     {@link mi_stat_counter_t mi_stat_counter_t} freed;
 *     {@link mi_stat_counter_t mi_stat_counter_t} malloc_requested;
 *     {@link mi_stat_counter_t mi_stat_counter_t} mmap_calls;
 *     {@link mi_stat_counter_t mi_stat_counter_t} commit_calls;
 *     {@link mi_stat_counter_t mi_stat_counter_t} reset_calls;
 *     {@link mi_stat_counter_t mi_stat_counter_t} purge_calls;
 *     {@link mi_stat_counter_t mi_stat_counter_t} arena_count;
 *     {@link mi_stat_counter_t mi_stat_counter_t} malloc_guarded_count;
 *     {@link mi_stat_counter_t mi_stat_counter_t} arena_rollback_count;
 *     {@link mi_stat_counter_t mi_stat_counter_t} arena_purges;
 *     {@link mi_stat_counter_t mi_stat_counter_t} pages_extended;
 *     {@link mi_stat_counter_t mi_stat_counter_t} pages_retire;
 *     {@link mi_stat_counter_t mi_stat_counter_t} page_searches;
 *     {@link mi_stat_counter_t mi_stat_counter_t} page_searches_count;
 *     {@link mi_stat_count_t mi_stat_count_t} segments;
 *     {@link mi_stat_count_t mi_stat_count_t} segments_abandoned;
 *     {@link mi_stat_count_t mi_stat_count_t} segments_cache;
 *     {@link mi_stat_count_t mi_stat_count_t} _segments_reserved;
 *     {@link mi_stat_count_t mi_stat_count_t} heaps;
 *     {@link mi_stat_count_t mi_stat_count_t} theaps;
 *     {@link mi_stat_count_t mi_stat_count_t} pages_os_abandoned;
 *     {@link mi_stat_count_t mi_stat_count_t} pages_os_allocated;
 *     {@link mi_stat_counter_t mi_stat_counter_t} pages_reclaim_on_alloc;
 *     {@link mi_stat_counter_t mi_stat_counter_t} pages_reclaim_on_free;
 *     {@link mi_stat_counter_t mi_stat_counter_t} pages_reabandon_full;
 *     {@link mi_stat_counter_t mi_stat_counter_t} pages_unabandon_busy_wait;
 *     {@link mi_stat_counter_t mi_stat_counter_t} pages_unown_cas_retry;
 *     {@link mi_stat_counter_t mi_stat_counter_t} heaps_delete_wait;
 *     {@link mi_stat_counter_t mi_stat_counter_t} pages_stat_updates;
 *     {@link mi_stat_counter_t mi_stat_counter_t} pages_stat_update_count;
 *     {@link mi_stat_counter_t mi_stat_counter_t} profile_samples;
 *     {@link mi_stat_count_t mi_stat_count_t} malloc_normal;
 *     {@link mi_stat_count_t mi_stat_count_t} malloc_huge;
 *     {@link mi_stat_counter_t mi_stat_counter_t} malloc_normal_count;
 *     {@link mi_stat_counter_t mi_stat_counter_t} malloc_huge_count;
 *     {@link mi_stat_count_t mi_stat_count_t} _stat_reserved[4];
 *     {@link mi_stat_counter_t mi_stat_counter_t} _stat_counter_reserved[4];
 *     {@link mi_stat_count_t mi_stat_count_t} malloc_bins[MI_BIN_HUGE + 1];
 *     {@link mi_stat_count_t mi_stat_count_t} page_bins[MI_BIN_HUGE + 1];
 *     {@link mi_stat_count_t mi_stat_count_t} chunk_bins[MI_CBIN_COUNT];
 * }</code></pre>
 */
public class mi_stats_t extends Struct<mi_stats_t> implements NativeResource {

    /** The struct size in bytes. */
    public static final int SIZEOF;

    /** The struct alignment in bytes. */
    public static final int ALIGNOF;

    /** The struct member offsets. */
    public static final int
        SIZE,
        VERSION,
        PAGES,
        RESERVED,
        COMMITTED,
        RESET,
        PURGED,
        PAGE_COMMITTED,
        PAGES_ABANDONED,
        THREADS,
        ALLOCATED,
        MALLOC_COUNT,
        FREE_COUNT,
        FREED,
        MALLOC_REQUESTED,
        MMAP_CALLS,
        COMMIT_CALLS,
        RESET_CALLS,
        PURGE_CALLS,
        ARENA_COUNT,
        MALLOC_GUARDED_COUNT,
        ARENA_ROLLBACK_COUNT,
        ARENA_PURGES,
        PAGES_EXTENDED,
        PAGES_RETIRE,
        PAGE_SEARCHES,
        PAGE_SEARCHES_COUNT,
        SEGMENTS,
        SEGMENTS_ABANDONED,
        SEGMENTS_CACHE,
        _SEGMENTS_RESERVED,
        HEAPS,
        THEAPS,
        PAGES_OS_ABANDONED,
        PAGES_OS_ALLOCATED,
        PAGES_RECLAIM_ON_ALLOC,
        PAGES_RECLAIM_ON_FREE,
        PAGES_REABANDON_FULL,
        PAGES_UNABANDON_BUSY_WAIT,
        PAGES_UNOWN_CAS_RETRY,
        HEAPS_DELETE_WAIT,
        PAGES_STAT_UPDATES,
        PAGES_STAT_UPDATE_COUNT,
        PROFILE_SAMPLES,
        MALLOC_NORMAL,
        MALLOC_HUGE,
        MALLOC_NORMAL_COUNT,
        MALLOC_HUGE_COUNT,
        _STAT_RESERVED,
        _STAT_COUNTER_RESERVED,
        MALLOC_BINS,
        PAGE_BINS,
        CHUNK_BINS;

    static {
        mi_stat_count_t.createSafe(NULL);
        mi_stat_counter_t.createSafe(NULL);

        var layout = __struct(
            DEFAULT_PACK_ALIGNMENT, 8,
            __member(POINTER_SIZE),
            __member(POINTER_SIZE),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __member(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF),
            __array(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF, 4),
            __array(mi_stat_counter_t.SIZEOF, mi_stat_counter_t.ALIGNOF, 4),
            __array(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF, MI_BIN_HUGE + 1),
            __array(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF, MI_BIN_HUGE + 1),
            __array(mi_stat_count_t.SIZEOF, mi_stat_count_t.ALIGNOF, MI_CBIN_COUNT)
        );

        SIZEOF = layout.getSize();
        ALIGNOF = layout.getAlignment();

        SIZE = layout.offsetof(0);
        VERSION = layout.offsetof(1);
        PAGES = layout.offsetof(2);
        RESERVED = layout.offsetof(3);
        COMMITTED = layout.offsetof(4);
        RESET = layout.offsetof(5);
        PURGED = layout.offsetof(6);
        PAGE_COMMITTED = layout.offsetof(7);
        PAGES_ABANDONED = layout.offsetof(8);
        THREADS = layout.offsetof(9);
        ALLOCATED = layout.offsetof(10);
        MALLOC_COUNT = layout.offsetof(11);
        FREE_COUNT = layout.offsetof(12);
        FREED = layout.offsetof(13);
        MALLOC_REQUESTED = layout.offsetof(14);
        MMAP_CALLS = layout.offsetof(15);
        COMMIT_CALLS = layout.offsetof(16);
        RESET_CALLS = layout.offsetof(17);
        PURGE_CALLS = layout.offsetof(18);
        ARENA_COUNT = layout.offsetof(19);
        MALLOC_GUARDED_COUNT = layout.offsetof(20);
        ARENA_ROLLBACK_COUNT = layout.offsetof(21);
        ARENA_PURGES = layout.offsetof(22);
        PAGES_EXTENDED = layout.offsetof(23);
        PAGES_RETIRE = layout.offsetof(24);
        PAGE_SEARCHES = layout.offsetof(25);
        PAGE_SEARCHES_COUNT = layout.offsetof(26);
        SEGMENTS = layout.offsetof(27);
        SEGMENTS_ABANDONED = layout.offsetof(28);
        SEGMENTS_CACHE = layout.offsetof(29);
        _SEGMENTS_RESERVED = layout.offsetof(30);
        HEAPS = layout.offsetof(31);
        THEAPS = layout.offsetof(32);
        PAGES_OS_ABANDONED = layout.offsetof(33);
        PAGES_OS_ALLOCATED = layout.offsetof(34);
        PAGES_RECLAIM_ON_ALLOC = layout.offsetof(35);
        PAGES_RECLAIM_ON_FREE = layout.offsetof(36);
        PAGES_REABANDON_FULL = layout.offsetof(37);
        PAGES_UNABANDON_BUSY_WAIT = layout.offsetof(38);
        PAGES_UNOWN_CAS_RETRY = layout.offsetof(39);
        HEAPS_DELETE_WAIT = layout.offsetof(40);
        PAGES_STAT_UPDATES = layout.offsetof(41);
        PAGES_STAT_UPDATE_COUNT = layout.offsetof(42);
        PROFILE_SAMPLES = layout.offsetof(43);
        MALLOC_NORMAL = layout.offsetof(44);
        MALLOC_HUGE = layout.offsetof(45);
        MALLOC_NORMAL_COUNT = layout.offsetof(46);
        MALLOC_HUGE_COUNT = layout.offsetof(47);
        _STAT_RESERVED = layout.offsetof(48);
        _STAT_COUNTER_RESERVED = layout.offsetof(49);
        MALLOC_BINS = layout.offsetof(50);
        PAGE_BINS = layout.offsetof(51);
        CHUNK_BINS = layout.offsetof(52);
    }

    protected mi_stats_t(long address, @Nullable ByteBuffer container) {
        super(address, container);
    }

    @Override
    protected mi_stats_t create(long address, @Nullable ByteBuffer container) {
        return new mi_stats_t(address, container);
    }

    /**
     * Creates a {@code mi_stats_t} instance at the current position of the specified {@link ByteBuffer} container. Changes to the buffer's content will be
     * visible to the struct instance and vice versa.
     *
     * <p>The created instance holds a strong reference to the container object.</p>
     */
    public mi_stats_t(ByteBuffer container) {
        __checkContainer(container, SIZEOF);
        super(memAddress(container), container);
    }

    @Override
    public int sizeof() { return SIZEOF; }

    /** @return the value of the {@code size} field. */
    public @NativeType("size_t") long size() { return nsize(address()); }
    /** @return the value of the {@code version} field. */
    public @NativeType("size_t") long version() { return nversion(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code pages} field. */
    public mi_stat_count_t pages() { return npages(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code reserved} field. */
    public mi_stat_count_t reserved() { return nreserved(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code committed} field. */
    public mi_stat_count_t committed() { return ncommitted(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code reset} field. */
    public mi_stat_counter_t reset$() { return nreset$(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code purged} field. */
    public mi_stat_counter_t purged() { return npurged(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code page_committed} field. */
    public mi_stat_count_t page_committed() { return npage_committed(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code pages_abandoned} field. */
    public mi_stat_count_t pages_abandoned() { return npages_abandoned(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code threads} field. */
    public mi_stat_count_t threads() { return nthreads(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code allocated} field. */
    public mi_stat_count_t allocated() { return nallocated(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code malloc_count} field. */
    public mi_stat_counter_t malloc_count() { return nmalloc_count(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code free_count} field. */
    public mi_stat_counter_t free_count() { return nfree_count(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code freed} field. */
    public mi_stat_counter_t freed() { return nfreed(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code malloc_requested} field. */
    public mi_stat_counter_t malloc_requested() { return nmalloc_requested(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code mmap_calls} field. */
    public mi_stat_counter_t mmap_calls() { return nmmap_calls(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code commit_calls} field. */
    public mi_stat_counter_t commit_calls() { return ncommit_calls(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code reset_calls} field. */
    public mi_stat_counter_t reset_calls() { return nreset_calls(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code purge_calls} field. */
    public mi_stat_counter_t purge_calls() { return npurge_calls(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code arena_count} field. */
    public mi_stat_counter_t arena_count() { return narena_count(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code malloc_guarded_count} field. */
    public mi_stat_counter_t malloc_guarded_count() { return nmalloc_guarded_count(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code arena_rollback_count} field. */
    public mi_stat_counter_t arena_rollback_count() { return narena_rollback_count(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code arena_purges} field. */
    public mi_stat_counter_t arena_purges() { return narena_purges(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code pages_extended} field. */
    public mi_stat_counter_t pages_extended() { return npages_extended(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code pages_retire} field. */
    public mi_stat_counter_t pages_retire() { return npages_retire(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code page_searches} field. */
    public mi_stat_counter_t page_searches() { return npage_searches(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code page_searches_count} field. */
    public mi_stat_counter_t page_searches_count() { return npage_searches_count(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code segments} field. */
    public mi_stat_count_t segments() { return nsegments(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code segments_abandoned} field. */
    public mi_stat_count_t segments_abandoned() { return nsegments_abandoned(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code segments_cache} field. */
    public mi_stat_count_t segments_cache() { return nsegments_cache(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code _segments_reserved} field. */
    public mi_stat_count_t _segments_reserved() { return n_segments_reserved(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code heaps} field. */
    public mi_stat_count_t heaps() { return nheaps(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code theaps} field. */
    public mi_stat_count_t theaps() { return ntheaps(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code pages_os_abandoned} field. */
    public mi_stat_count_t pages_os_abandoned() { return npages_os_abandoned(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code pages_os_allocated} field. */
    public mi_stat_count_t pages_os_allocated() { return npages_os_allocated(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code pages_reclaim_on_alloc} field. */
    public mi_stat_counter_t pages_reclaim_on_alloc() { return npages_reclaim_on_alloc(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code pages_reclaim_on_free} field. */
    public mi_stat_counter_t pages_reclaim_on_free() { return npages_reclaim_on_free(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code pages_reabandon_full} field. */
    public mi_stat_counter_t pages_reabandon_full() { return npages_reabandon_full(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code pages_unabandon_busy_wait} field. */
    public mi_stat_counter_t pages_unabandon_busy_wait() { return npages_unabandon_busy_wait(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code pages_unown_cas_retry} field. */
    public mi_stat_counter_t pages_unown_cas_retry() { return npages_unown_cas_retry(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code heaps_delete_wait} field. */
    public mi_stat_counter_t heaps_delete_wait() { return nheaps_delete_wait(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code pages_stat_updates} field. */
    public mi_stat_counter_t pages_stat_updates() { return npages_stat_updates(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code pages_stat_update_count} field. */
    public mi_stat_counter_t pages_stat_update_count() { return npages_stat_update_count(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code profile_samples} field. */
    public mi_stat_counter_t profile_samples() { return nprofile_samples(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code malloc_normal} field. */
    public mi_stat_count_t malloc_normal() { return nmalloc_normal(address()); }
    /** @return a {@link mi_stat_count_t} view of the {@code malloc_huge} field. */
    public mi_stat_count_t malloc_huge() { return nmalloc_huge(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code malloc_normal_count} field. */
    public mi_stat_counter_t malloc_normal_count() { return nmalloc_normal_count(address()); }
    /** @return a {@link mi_stat_counter_t} view of the {@code malloc_huge_count} field. */
    public mi_stat_counter_t malloc_huge_count() { return nmalloc_huge_count(address()); }
    /** @return a {@link mi_stat_count_t}.Buffer view of the {@code malloc_bins} field. */
    public @NativeType("mi_stat_count_t[MI_BIN_HUGE + 1]") mi_stat_count_t.Buffer malloc_bins() { return nmalloc_bins(address()); }
    /** @return a {@link mi_stat_count_t} view of the struct at the specified index of the {@code malloc_bins} field. */
    public mi_stat_count_t malloc_bins(int index) { return nmalloc_bins(address(), index); }
    /** @return a {@link mi_stat_count_t}.Buffer view of the {@code page_bins} field. */
    public @NativeType("mi_stat_count_t[MI_BIN_HUGE + 1]") mi_stat_count_t.Buffer page_bins() { return npage_bins(address()); }
    /** @return a {@link mi_stat_count_t} view of the struct at the specified index of the {@code page_bins} field. */
    public mi_stat_count_t page_bins(int index) { return npage_bins(address(), index); }
    /** @return a {@link mi_stat_count_t}.Buffer view of the {@code chunk_bins} field. */
    public @NativeType("mi_stat_count_t[MI_CBIN_COUNT]") mi_stat_count_t.Buffer chunk_bins() { return nchunk_bins(address()); }
    /** @return a {@link mi_stat_count_t} view of the struct at the specified index of the {@code chunk_bins} field. */
    public mi_stat_count_t chunk_bins(int index) { return nchunk_bins(address(), index); }

    /** Sets the specified value to the {@code size} field. */
    public mi_stats_t size(@NativeType("size_t") long value) { nsize(address(), value); return this; }
    /** Sets the specified value to the {@code version} field. */
    public mi_stats_t version(@NativeType("size_t") long value) { nversion(address(), value); return this; }

    /** Initializes this struct with the specified values. */
    public mi_stats_t set(
        long size,
        long version
    ) {
        size(size);
        version(version);
        return this;
    }

    /**
     * Copies the specified struct data to this struct.
     *
     * @param src the source struct
     *
     * @return this struct
     */
    public mi_stats_t set(mi_stats_t src) {
        memCopy(src.address(), address(), SIZEOF);
        return this;
    }

    // -----------------------------------

    /** Returns a new {@code mi_stats_t} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed. */
    public static mi_stats_t malloc() {
        return new mi_stats_t(nmemAllocChecked(SIZEOF), null);
    }

    /** Returns a new {@code mi_stats_t} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed. */
    public static mi_stats_t calloc() {
        return new mi_stats_t(nmemCallocChecked(1, SIZEOF), null);
    }

    /** Returns a new {@code mi_stats_t} instance allocated with {@link BufferUtils}. */
    public static mi_stats_t create() {
        var container = BufferUtils.createByteBuffer(SIZEOF);
        return new mi_stats_t(memAddress(container), container);
    }

    /** Returns a new {@code mi_stats_t} instance for the specified memory address. */
    public static mi_stats_t create(long address) {
        return new mi_stats_t(address, null);
    }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static @Nullable mi_stats_t createSafe(long address) {
        return address == NULL ? null : new mi_stats_t(address, null);
    }

    /**
     * Returns a new {@link mi_stats_t.Buffer} instance allocated with {@link MemoryUtil#memAlloc memAlloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static mi_stats_t.Buffer malloc(int capacity) {
        return new Buffer(nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
    }

    /**
     * Returns a new {@link mi_stats_t.Buffer} instance allocated with {@link MemoryUtil#memCalloc memCalloc}. The instance must be explicitly freed.
     *
     * @param capacity the buffer capacity
     */
    public static mi_stats_t.Buffer calloc(int capacity) {
        return new Buffer(nmemCallocChecked(capacity, SIZEOF), capacity);
    }

    /**
     * Returns a new {@link mi_stats_t.Buffer} instance allocated with {@link BufferUtils}.
     *
     * @param capacity the buffer capacity
     */
    public static mi_stats_t.Buffer create(int capacity) {
        var container = __create(capacity, SIZEOF);
        return new Buffer(memAddress(container), container, -1, 0, capacity, capacity);
    }

    /**
     * Create a {@link mi_stats_t.Buffer} instance at the specified memory.
     *
     * @param address  the memory address
     * @param capacity the buffer capacity
     */
    public static mi_stats_t.Buffer create(long address, int capacity) {
        return new Buffer(address, capacity);
    }

    /** Like {@link #create(long, int) create}, but returns {@code null} if {@code address} is {@code NULL}. */
    public static mi_stats_t.@Nullable Buffer createSafe(long address, int capacity) {
        return address == NULL ? null : new Buffer(address, capacity);
    }

    /**
     * Returns a new {@code mi_stats_t} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack the stack from which to allocate
     */
    public static mi_stats_t malloc(MemoryStack stack) {
        return new mi_stats_t(stack.nmalloc(ALIGNOF, SIZEOF), null);
    }

    /**
     * Returns a new {@code mi_stats_t} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack the stack from which to allocate
     */
    public static mi_stats_t calloc(MemoryStack stack) {
        return new mi_stats_t(stack.ncalloc(ALIGNOF, 1, SIZEOF), null);
    }

    /**
     * Returns a new {@link mi_stats_t.Buffer} instance allocated on the specified {@link MemoryStack}.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static mi_stats_t.Buffer malloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
    }

    /**
     * Returns a new {@link mi_stats_t.Buffer} instance allocated on the specified {@link MemoryStack} and initializes all its bits to zero.
     *
     * @param stack    the stack from which to allocate
     * @param capacity the buffer capacity
     */
    public static mi_stats_t.Buffer calloc(int capacity, MemoryStack stack) {
        return new Buffer(stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
    }

    // -----------------------------------

    /** Unsafe version of {@link #size() size}. */
    public static long nsize(long struct) { return memGetAddress(struct + mi_stats_t.SIZE); }
    /** Unsafe version of {@link #version() version}. */
    public static long nversion(long struct) { return memGetAddress(struct + mi_stats_t.VERSION); }
    /** Unsafe version of {@link #pages() pages}. */
    public static mi_stat_count_t npages(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.PAGES); }
    /** Unsafe version of {@link #reserved() reserved}. */
    public static mi_stat_count_t nreserved(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.RESERVED); }
    /** Unsafe version of {@link #committed() committed}. */
    public static mi_stat_count_t ncommitted(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.COMMITTED); }
    /** Unsafe version of {@link #reset$() reset$}. */
    public static mi_stat_counter_t nreset$(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.RESET); }
    /** Unsafe version of {@link #purged() purged}. */
    public static mi_stat_counter_t npurged(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PURGED); }
    /** Unsafe version of {@link #page_committed() page_committed}. */
    public static mi_stat_count_t npage_committed(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.PAGE_COMMITTED); }
    /** Unsafe version of {@link #pages_abandoned() pages_abandoned}. */
    public static mi_stat_count_t npages_abandoned(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.PAGES_ABANDONED); }
    /** Unsafe version of {@link #threads() threads}. */
    public static mi_stat_count_t nthreads(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.THREADS); }
    /** Unsafe version of {@link #allocated() allocated}. */
    public static mi_stat_count_t nallocated(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.ALLOCATED); }
    /** Unsafe version of {@link #malloc_count() malloc_count}. */
    public static mi_stat_counter_t nmalloc_count(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.MALLOC_COUNT); }
    /** Unsafe version of {@link #free_count() free_count}. */
    public static mi_stat_counter_t nfree_count(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.FREE_COUNT); }
    /** Unsafe version of {@link #freed() freed}. */
    public static mi_stat_counter_t nfreed(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.FREED); }
    /** Unsafe version of {@link #malloc_requested() malloc_requested}. */
    public static mi_stat_counter_t nmalloc_requested(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.MALLOC_REQUESTED); }
    /** Unsafe version of {@link #mmap_calls() mmap_calls}. */
    public static mi_stat_counter_t nmmap_calls(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.MMAP_CALLS); }
    /** Unsafe version of {@link #commit_calls() commit_calls}. */
    public static mi_stat_counter_t ncommit_calls(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.COMMIT_CALLS); }
    /** Unsafe version of {@link #reset_calls() reset_calls}. */
    public static mi_stat_counter_t nreset_calls(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.RESET_CALLS); }
    /** Unsafe version of {@link #purge_calls() purge_calls}. */
    public static mi_stat_counter_t npurge_calls(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PURGE_CALLS); }
    /** Unsafe version of {@link #arena_count() arena_count}. */
    public static mi_stat_counter_t narena_count(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.ARENA_COUNT); }
    /** Unsafe version of {@link #malloc_guarded_count() malloc_guarded_count}. */
    public static mi_stat_counter_t nmalloc_guarded_count(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.MALLOC_GUARDED_COUNT); }
    /** Unsafe version of {@link #arena_rollback_count() arena_rollback_count}. */
    public static mi_stat_counter_t narena_rollback_count(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.ARENA_ROLLBACK_COUNT); }
    /** Unsafe version of {@link #arena_purges() arena_purges}. */
    public static mi_stat_counter_t narena_purges(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.ARENA_PURGES); }
    /** Unsafe version of {@link #pages_extended() pages_extended}. */
    public static mi_stat_counter_t npages_extended(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGES_EXTENDED); }
    /** Unsafe version of {@link #pages_retire() pages_retire}. */
    public static mi_stat_counter_t npages_retire(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGES_RETIRE); }
    /** Unsafe version of {@link #page_searches() page_searches}. */
    public static mi_stat_counter_t npage_searches(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGE_SEARCHES); }
    /** Unsafe version of {@link #page_searches_count() page_searches_count}. */
    public static mi_stat_counter_t npage_searches_count(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGE_SEARCHES_COUNT); }
    /** Unsafe version of {@link #segments() segments}. */
    public static mi_stat_count_t nsegments(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.SEGMENTS); }
    /** Unsafe version of {@link #segments_abandoned() segments_abandoned}. */
    public static mi_stat_count_t nsegments_abandoned(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.SEGMENTS_ABANDONED); }
    /** Unsafe version of {@link #segments_cache() segments_cache}. */
    public static mi_stat_count_t nsegments_cache(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.SEGMENTS_CACHE); }
    /** Unsafe version of {@link #_segments_reserved() _segments_reserved}. */
    public static mi_stat_count_t n_segments_reserved(long struct) { return mi_stat_count_t.create(struct + mi_stats_t._SEGMENTS_RESERVED); }
    /** Unsafe version of {@link #heaps() heaps}. */
    public static mi_stat_count_t nheaps(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.HEAPS); }
    /** Unsafe version of {@link #theaps() theaps}. */
    public static mi_stat_count_t ntheaps(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.THEAPS); }
    /** Unsafe version of {@link #pages_os_abandoned() pages_os_abandoned}. */
    public static mi_stat_count_t npages_os_abandoned(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.PAGES_OS_ABANDONED); }
    /** Unsafe version of {@link #pages_os_allocated() pages_os_allocated}. */
    public static mi_stat_count_t npages_os_allocated(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.PAGES_OS_ALLOCATED); }
    /** Unsafe version of {@link #pages_reclaim_on_alloc() pages_reclaim_on_alloc}. */
    public static mi_stat_counter_t npages_reclaim_on_alloc(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGES_RECLAIM_ON_ALLOC); }
    /** Unsafe version of {@link #pages_reclaim_on_free() pages_reclaim_on_free}. */
    public static mi_stat_counter_t npages_reclaim_on_free(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGES_RECLAIM_ON_FREE); }
    /** Unsafe version of {@link #pages_reabandon_full() pages_reabandon_full}. */
    public static mi_stat_counter_t npages_reabandon_full(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGES_REABANDON_FULL); }
    /** Unsafe version of {@link #pages_unabandon_busy_wait() pages_unabandon_busy_wait}. */
    public static mi_stat_counter_t npages_unabandon_busy_wait(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGES_UNABANDON_BUSY_WAIT); }
    /** Unsafe version of {@link #pages_unown_cas_retry() pages_unown_cas_retry}. */
    public static mi_stat_counter_t npages_unown_cas_retry(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGES_UNOWN_CAS_RETRY); }
    /** Unsafe version of {@link #heaps_delete_wait() heaps_delete_wait}. */
    public static mi_stat_counter_t nheaps_delete_wait(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.HEAPS_DELETE_WAIT); }
    /** Unsafe version of {@link #pages_stat_updates() pages_stat_updates}. */
    public static mi_stat_counter_t npages_stat_updates(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGES_STAT_UPDATES); }
    /** Unsafe version of {@link #pages_stat_update_count() pages_stat_update_count}. */
    public static mi_stat_counter_t npages_stat_update_count(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PAGES_STAT_UPDATE_COUNT); }
    /** Unsafe version of {@link #profile_samples() profile_samples}. */
    public static mi_stat_counter_t nprofile_samples(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.PROFILE_SAMPLES); }
    /** Unsafe version of {@link #malloc_normal() malloc_normal}. */
    public static mi_stat_count_t nmalloc_normal(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.MALLOC_NORMAL); }
    /** Unsafe version of {@link #malloc_huge() malloc_huge}. */
    public static mi_stat_count_t nmalloc_huge(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.MALLOC_HUGE); }
    /** Unsafe version of {@link #malloc_normal_count() malloc_normal_count}. */
    public static mi_stat_counter_t nmalloc_normal_count(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.MALLOC_NORMAL_COUNT); }
    /** Unsafe version of {@link #malloc_huge_count() malloc_huge_count}. */
    public static mi_stat_counter_t nmalloc_huge_count(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t.MALLOC_HUGE_COUNT); }
    static mi_stat_count_t.Buffer n_stat_reserved(long struct) { return mi_stat_count_t.create(struct + mi_stats_t._STAT_RESERVED, 4); }
    static mi_stat_count_t n_stat_reserved(long struct, int index) { return mi_stat_count_t.create(struct + mi_stats_t._STAT_RESERVED + check(index, 4) * mi_stat_count_t.SIZEOF); }
    static mi_stat_counter_t.Buffer n_stat_counter_reserved(long struct) { return mi_stat_counter_t.create(struct + mi_stats_t._STAT_COUNTER_RESERVED, 4); }
    static mi_stat_counter_t n_stat_counter_reserved(long struct, int index) { return mi_stat_counter_t.create(struct + mi_stats_t._STAT_COUNTER_RESERVED + check(index, 4) * mi_stat_counter_t.SIZEOF); }
    /** Unsafe version of {@link #malloc_bins() malloc_bins}. */
    public static mi_stat_count_t.Buffer nmalloc_bins(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.MALLOC_BINS, MI_BIN_HUGE + 1); }
    /** Unsafe version of {@link #malloc_bins(int) malloc_bins}. */
    public static mi_stat_count_t nmalloc_bins(long struct, int index) { return mi_stat_count_t.create(struct + mi_stats_t.MALLOC_BINS + check(index, MI_BIN_HUGE + 1) * mi_stat_count_t.SIZEOF); }
    /** Unsafe version of {@link #page_bins() page_bins}. */
    public static mi_stat_count_t.Buffer npage_bins(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.PAGE_BINS, MI_BIN_HUGE + 1); }
    /** Unsafe version of {@link #page_bins(int) page_bins}. */
    public static mi_stat_count_t npage_bins(long struct, int index) { return mi_stat_count_t.create(struct + mi_stats_t.PAGE_BINS + check(index, MI_BIN_HUGE + 1) * mi_stat_count_t.SIZEOF); }
    /** Unsafe version of {@link #chunk_bins() chunk_bins}. */
    public static mi_stat_count_t.Buffer nchunk_bins(long struct) { return mi_stat_count_t.create(struct + mi_stats_t.CHUNK_BINS, MI_CBIN_COUNT); }
    /** Unsafe version of {@link #chunk_bins(int) chunk_bins}. */
    public static mi_stat_count_t nchunk_bins(long struct, int index) { return mi_stat_count_t.create(struct + mi_stats_t.CHUNK_BINS + check(index, MI_CBIN_COUNT) * mi_stat_count_t.SIZEOF); }

    /** Unsafe version of {@link #size(long) size}. */
    public static void nsize(long struct, long value) { memPutAddress(struct + mi_stats_t.SIZE, value); }
    /** Unsafe version of {@link #version(long) version}. */
    public static void nversion(long struct, long value) { memPutAddress(struct + mi_stats_t.VERSION, value); }

    // -----------------------------------

    /** An array of {@link mi_stats_t} structs. */
    public static class Buffer extends StructBuffer<mi_stats_t, Buffer> implements NativeResource {

        private static final mi_stats_t ELEMENT_FACTORY = mi_stats_t.create(-1L);

        /**
         * Creates a new {@code mi_stats_t.Buffer} instance backed by the specified container.
         *
         * <p>Changes to the container's content will be visible to the struct buffer instance and vice versa. The two buffers' position, limit, and mark values
         * will be independent. The new buffer's position will be zero, its capacity and its limit will be the number of bytes remaining in this buffer divided
         * by {@link mi_stats_t#SIZEOF}, and its mark will be undefined.</p>
         *
         * <p>The created buffer instance holds a strong reference to the container object.</p>
         */
        public Buffer(ByteBuffer container) {
            super(container, container.remaining() / SIZEOF);
        }

        public Buffer(long address, int cap) {
            super(address, null, -1, 0, cap, cap);
        }

        Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
            super(address, container, mark, pos, lim, cap);
        }

        @Override
        protected Buffer self() {
            return this;
        }

        @Override
        protected Buffer create(long address, @Nullable ByteBuffer container, int mark, int position, int limit, int capacity) {
            return new Buffer(address, container, mark, position, limit, capacity);
        }

        @Override
        protected mi_stats_t getElementFactory() {
            return ELEMENT_FACTORY;
        }

        /** @return the value of the {@code size} field. */
        public @NativeType("size_t") long size() { return mi_stats_t.nsize(address()); }
        /** @return the value of the {@code version} field. */
        public @NativeType("size_t") long version() { return mi_stats_t.nversion(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code pages} field. */
        public mi_stat_count_t pages() { return mi_stats_t.npages(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code reserved} field. */
        public mi_stat_count_t reserved() { return mi_stats_t.nreserved(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code committed} field. */
        public mi_stat_count_t committed() { return mi_stats_t.ncommitted(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code reset} field. */
        public mi_stat_counter_t reset$() { return mi_stats_t.nreset$(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code purged} field. */
        public mi_stat_counter_t purged() { return mi_stats_t.npurged(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code page_committed} field. */
        public mi_stat_count_t page_committed() { return mi_stats_t.npage_committed(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code pages_abandoned} field. */
        public mi_stat_count_t pages_abandoned() { return mi_stats_t.npages_abandoned(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code threads} field. */
        public mi_stat_count_t threads() { return mi_stats_t.nthreads(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code allocated} field. */
        public mi_stat_count_t allocated() { return mi_stats_t.nallocated(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code malloc_count} field. */
        public mi_stat_counter_t malloc_count() { return mi_stats_t.nmalloc_count(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code free_count} field. */
        public mi_stat_counter_t free_count() { return mi_stats_t.nfree_count(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code freed} field. */
        public mi_stat_counter_t freed() { return mi_stats_t.nfreed(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code malloc_requested} field. */
        public mi_stat_counter_t malloc_requested() { return mi_stats_t.nmalloc_requested(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code mmap_calls} field. */
        public mi_stat_counter_t mmap_calls() { return mi_stats_t.nmmap_calls(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code commit_calls} field. */
        public mi_stat_counter_t commit_calls() { return mi_stats_t.ncommit_calls(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code reset_calls} field. */
        public mi_stat_counter_t reset_calls() { return mi_stats_t.nreset_calls(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code purge_calls} field. */
        public mi_stat_counter_t purge_calls() { return mi_stats_t.npurge_calls(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code arena_count} field. */
        public mi_stat_counter_t arena_count() { return mi_stats_t.narena_count(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code malloc_guarded_count} field. */
        public mi_stat_counter_t malloc_guarded_count() { return mi_stats_t.nmalloc_guarded_count(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code arena_rollback_count} field. */
        public mi_stat_counter_t arena_rollback_count() { return mi_stats_t.narena_rollback_count(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code arena_purges} field. */
        public mi_stat_counter_t arena_purges() { return mi_stats_t.narena_purges(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code pages_extended} field. */
        public mi_stat_counter_t pages_extended() { return mi_stats_t.npages_extended(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code pages_retire} field. */
        public mi_stat_counter_t pages_retire() { return mi_stats_t.npages_retire(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code page_searches} field. */
        public mi_stat_counter_t page_searches() { return mi_stats_t.npage_searches(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code page_searches_count} field. */
        public mi_stat_counter_t page_searches_count() { return mi_stats_t.npage_searches_count(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code segments} field. */
        public mi_stat_count_t segments() { return mi_stats_t.nsegments(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code segments_abandoned} field. */
        public mi_stat_count_t segments_abandoned() { return mi_stats_t.nsegments_abandoned(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code segments_cache} field. */
        public mi_stat_count_t segments_cache() { return mi_stats_t.nsegments_cache(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code _segments_reserved} field. */
        public mi_stat_count_t _segments_reserved() { return mi_stats_t.n_segments_reserved(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code heaps} field. */
        public mi_stat_count_t heaps() { return mi_stats_t.nheaps(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code theaps} field. */
        public mi_stat_count_t theaps() { return mi_stats_t.ntheaps(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code pages_os_abandoned} field. */
        public mi_stat_count_t pages_os_abandoned() { return mi_stats_t.npages_os_abandoned(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code pages_os_allocated} field. */
        public mi_stat_count_t pages_os_allocated() { return mi_stats_t.npages_os_allocated(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code pages_reclaim_on_alloc} field. */
        public mi_stat_counter_t pages_reclaim_on_alloc() { return mi_stats_t.npages_reclaim_on_alloc(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code pages_reclaim_on_free} field. */
        public mi_stat_counter_t pages_reclaim_on_free() { return mi_stats_t.npages_reclaim_on_free(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code pages_reabandon_full} field. */
        public mi_stat_counter_t pages_reabandon_full() { return mi_stats_t.npages_reabandon_full(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code pages_unabandon_busy_wait} field. */
        public mi_stat_counter_t pages_unabandon_busy_wait() { return mi_stats_t.npages_unabandon_busy_wait(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code pages_unown_cas_retry} field. */
        public mi_stat_counter_t pages_unown_cas_retry() { return mi_stats_t.npages_unown_cas_retry(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code heaps_delete_wait} field. */
        public mi_stat_counter_t heaps_delete_wait() { return mi_stats_t.nheaps_delete_wait(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code pages_stat_updates} field. */
        public mi_stat_counter_t pages_stat_updates() { return mi_stats_t.npages_stat_updates(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code pages_stat_update_count} field. */
        public mi_stat_counter_t pages_stat_update_count() { return mi_stats_t.npages_stat_update_count(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code profile_samples} field. */
        public mi_stat_counter_t profile_samples() { return mi_stats_t.nprofile_samples(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code malloc_normal} field. */
        public mi_stat_count_t malloc_normal() { return mi_stats_t.nmalloc_normal(address()); }
        /** @return a {@link mi_stat_count_t} view of the {@code malloc_huge} field. */
        public mi_stat_count_t malloc_huge() { return mi_stats_t.nmalloc_huge(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code malloc_normal_count} field. */
        public mi_stat_counter_t malloc_normal_count() { return mi_stats_t.nmalloc_normal_count(address()); }
        /** @return a {@link mi_stat_counter_t} view of the {@code malloc_huge_count} field. */
        public mi_stat_counter_t malloc_huge_count() { return mi_stats_t.nmalloc_huge_count(address()); }
        /** @return a {@link mi_stat_count_t}.Buffer view of the {@code malloc_bins} field. */
        public @NativeType("mi_stat_count_t[MI_BIN_HUGE + 1]") mi_stat_count_t.Buffer malloc_bins() { return mi_stats_t.nmalloc_bins(address()); }
        /** @return a {@link mi_stat_count_t} view of the struct at the specified index of the {@code malloc_bins} field. */
        public mi_stat_count_t malloc_bins(int index) { return mi_stats_t.nmalloc_bins(address(), index); }
        /** @return a {@link mi_stat_count_t}.Buffer view of the {@code page_bins} field. */
        public @NativeType("mi_stat_count_t[MI_BIN_HUGE + 1]") mi_stat_count_t.Buffer page_bins() { return mi_stats_t.npage_bins(address()); }
        /** @return a {@link mi_stat_count_t} view of the struct at the specified index of the {@code page_bins} field. */
        public mi_stat_count_t page_bins(int index) { return mi_stats_t.npage_bins(address(), index); }
        /** @return a {@link mi_stat_count_t}.Buffer view of the {@code chunk_bins} field. */
        public @NativeType("mi_stat_count_t[MI_CBIN_COUNT]") mi_stat_count_t.Buffer chunk_bins() { return mi_stats_t.nchunk_bins(address()); }
        /** @return a {@link mi_stat_count_t} view of the struct at the specified index of the {@code chunk_bins} field. */
        public mi_stat_count_t chunk_bins(int index) { return mi_stats_t.nchunk_bins(address(), index); }

        /** Sets the specified value to the {@code size} field. */
        public mi_stats_t.Buffer size(@NativeType("size_t") long value) { mi_stats_t.nsize(address(), value); return this; }
        /** Sets the specified value to the {@code version} field. */
        public mi_stats_t.Buffer version(@NativeType("size_t") long value) { mi_stats_t.nversion(address(), value); return this; }

    }

}