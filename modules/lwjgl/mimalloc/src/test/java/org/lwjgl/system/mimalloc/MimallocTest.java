/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.mimalloc;

import org.testng.annotations.*;

import static java.util.Objects.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.mimalloc.mimalloc.*;
import static org.lwjgl.system.mimalloc.mimalloc_profile.*;
import static org.lwjgl.system.mimalloc.mimalloc_stats.*;
import static org.testng.Assert.*;

@Test
public class MimallocTest {

    public void testHeapStats() {
        assertEquals(mi_version(), MI_MALLOC_VERSION);

        var heap = mi_heap_new();
        assertNotEquals(heap, NULL);
        try (var stack = stackPush()) {
            var theap = mi_heap_get_theap(heap);
            assertEquals(mi_theap_get_heap(theap), heap);

            var stats = mi_stats_t.malloc(stack);
            mi_stats_init(stats);
            assertTrue(mi_theap_stats_get(theap, stats));
            assertEquals(stats.version(), MI_STAT_VERSION);

            var p = requireNonNull(mi_theap_zalloc_csize(theap, 13));
            try {
                assertEquals(p.capacity(), 13);
                assertEquals(mi_wsize_from_size(p.capacity()), 2L);
                assertTrue(mi_allocated_size(p) >= mi_usable_size(p));
                assertEquals(mi_heap_of(p), heap);
            } finally {
                mi_free_small_local_nonnull(p);
            }

            mi_theap_collect(theap, true);
            mi_theap_stats_merge_to_heap(theap);
            assertTrue(mi_heap_stats_get(heap, stats));
            assertTrue(stats.allocated().total() >= 13);
            assertTrue(stats.malloc_count().total() >= 1);
            assertTrue(stats.free_count().total() >= 1);
            mi_thread_heap_release(heap);
        } finally {
            mi_heap_destroy(heap);
        }
    }

    public void testSizedReallocation() {
        var p = requireNonNull(mi_malloc(16));
        try {
            // The old size can be smaller than the usable size, even when growing in place.
            memSet(p, 0x7F);
            p = requireNonNull(mi_rezalloc_sized(p.limit(9), 16));
            assertEquals(p.get(8), (byte)0x7F);
            assertEquals(p.get(9), (byte)0);
            assertEquals(p.get(15), (byte)0);

            p = requireNonNull(mi_recalloc_sized(p, 4, 9, 4));
            assertEquals(p.capacity(), 36);
            assertEquals(p.get(8), (byte)0x7F);
            assertEquals(p.getInt(32), 0);
        } finally {
            mi_free_sized(p);
        }
    }

    public void testAlignedUsableSize() {
        try (var stack = stackPush()) {
            var before = stack.mallocPointer(1);
            var after = stack.mallocPointer(1);
            var p = requireNonNull(mi_uzalloc_aligned(33, 64, before));
            try {
                var usable = mi_usable_size(p);
                assertEquals(before.get(0), usable);
                p = requireNonNull(mi_urealloc_aligned(p, 129, 64, before, after));
                assertEquals(memAddress(p) & 63, 0L);
                assertEquals(before.get(0), usable);
                assertEquals(after.get(0), mi_usable_size(p));
            } finally {
                mi_free_sized_aligned(p, 64);
            }
        }
    }

    public void testHeapProfiler() {
        var heap = mi_heap_new();
        assertNotEquals(heap, NULL);
        var sampled = new long[2];
        try (var stack = stackPush();
             var onAlloc = mi_profiler_on_alloc_fun.create((profiler, data, ptr, size, rate, bytes, owner) -> {
                 mi_profiler_sample_data_t.create(data).user_data().putLong(0, ptr).putLong(8, size);
                 return 1L;
             });
             var onFree = mi_profiler_on_free_fun.create((profiler, data, ptr, owner) -> {
                 var sample = mi_profiler_sample_data_t.create(data).user_data();
                 sampled[0] = sample.getLong(0);
                 sampled[1] = sample.getLong(8);
             })) {
            var profiler = mi_profiler_t.calloc(stack)
                .sample_data_size(16)
                .initial_sample_rate(1)
                .on_alloc(onAlloc)
                .on_free(onFree);

            assertTrue(mi_heap_profile(heap, profiler));
            try {
                assertFalse(mi_profiler_start(profiler));
                // Non-main heaps check for a profiler every 1000 generic allocations.
                long address = NULL;
                for (int i = 0; i < 4096 && sampled[0] == NULL; i++) {
                    var p = requireNonNull(mi_heap_malloc(heap, 4096));
                    address = memAddress(p);
                    mi_free(p);
                }
                assertEquals(sampled[0], address);
                assertEquals(sampled[1], 4096L);
            } finally {
                mi_profiler_stop(profiler);
                mi_heap_profile(heap, null);
            }
        } finally {
            mi_heap_destroy(heap);
        }
    }

}
