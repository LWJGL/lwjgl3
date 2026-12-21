/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.mimalloc;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class mimalloc_stats {

    public static final Binding $ = ffmGenerate(Binding.class, mimalloc.LIBRARY_CONFIG);

    @FFMPrefix("mi_")
    public interface Binding {
        boolean heap_stats_get(@FFMNullable @FFMPointer long heap, @FFMPointer long stats);
        @FFMPointer long heap_stats_get_json(@FFMNullable @FFMPointer long heap, long buf_size, @FFMNullable @FFMPointer long buf);
        void heap_stats_print_out(@FFMNullable @FFMPointer long heap, @FFMNullable @FFMPointer long out, @FFMNullable @FFMPointer long arg);
        boolean theap_stats_get(@FFMPointer long theap, @FFMPointer long stats);
        void theap_stats_merge_to_heap(@FFMPointer long theap);
        boolean subproc_stats_get(@FFMByValue mi_subproc_id_t.FFM subproc_id, @FFMPointer long stats);
        @FFMPointer long subproc_stats_get_json(@FFMByValue mi_subproc_id_t.FFM subproc_id, long buf_size, @FFMNullable @FFMPointer long buf);
        void subproc_stats_print_out(@FFMByValue mi_subproc_id_t.FFM subproc_id, @FFMNullable @FFMPointer long out, @FFMNullable @FFMPointer long arg);
        void subproc_heap_stats_print_out(@FFMByValue mi_subproc_id_t.FFM subproc_id, @FFMNullable @FFMPointer long out, @FFMNullable @FFMPointer long arg);
        boolean stats_get(@FFMPointer long stats);
        @FFMPointer long stats_get_json(long buf_size, @FFMNullable @FFMPointer long buf);
        void stats_print_out(@FFMNullable @FFMPointer long out, @FFMNullable @FFMPointer long arg);
        void heap_stats_merge_to_subproc(@FFMPointer long heap);
        boolean subproc_stats_get_exclusive(@FFMByValue mi_subproc_id_t.FFM subproc_id, @FFMPointer long stats);
        @FFMPointer long stats_as_json(@FFMPointer long stats, long buf_size, @FFMNullable @FFMPointer long buf);
        long stats_get_bin_size(long bin);
    }

    public static final int
        MI_STAT_VERSION = 6,
        MI_BIN_HUGE     = 73;

    public static final int
        MI_CBIN_SMALL  = 0,
        MI_CBIN_OTHER  = 1,
        MI_CBIN_MEDIUM = 2,
        MI_CBIN_LARGE  = 3,
        MI_CBIN_HUGE   = 4,
        MI_CBIN_NONE   = 5,
        MI_CBIN_COUNT  = 6;

    protected mimalloc_stats() {
        throw new UnsupportedOperationException();
    }

    // --- [ mi_heap_stats_get ] ---

    /** {@code bool mi_heap_stats_get(mi_heap_t * heap, mi_stats_t * stats)} */
    public static @NativeType("bool") boolean mi_heap_stats_get(@NativeType("mi_heap_t *") long heap, @NativeType("mi_stats_t *") mi_stats_t stats) {
        return $.heap_stats_get(heap, stats.address());
    }

    // --- [ mi_heap_stats_get_json ] ---

    /** {@code char * mi_heap_stats_get_json(mi_heap_t * heap, size_t buf_size, char * buf)} */
    public static @Nullable @NativeType("char *") ByteBuffer mi_heap_stats_get_json(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("char *") ByteBuffer buf) {
        var __result = $.heap_stats_get_json(heap, (long)remainingSafe(buf), memAddressSafe(buf));
        return memByteBufferNT1(__result);
    }

    // --- [ mi_heap_stats_print_out ] ---

    /** {@code void mi_heap_stats_print_out(mi_heap_t * heap, mi_output_fun out, void * arg)} */
    public static void mi_heap_stats_print_out(@NativeType("mi_heap_t *") long heap, @Nullable mi_output_fun out, @NativeType("void *") long arg) {
        $.heap_stats_print_out(heap, memAddressSafe(out), arg);
    }

    // --- [ mi_theap_stats_get ] ---

    /** {@code bool mi_theap_stats_get(mi_theap_t * theap, mi_stats_t * stats)} */
    public static @NativeType("bool") boolean mi_theap_stats_get(@NativeType("mi_theap_t *") long theap, @NativeType("mi_stats_t *") mi_stats_t stats) {
        return $.theap_stats_get(theap, stats.address());
    }

    // --- [ mi_theap_stats_merge_to_heap ] ---

    /** {@code void mi_theap_stats_merge_to_heap(mi_theap_t * theap)} */
    public static void mi_theap_stats_merge_to_heap(@NativeType("mi_theap_t *") long theap) {
        $.theap_stats_merge_to_heap(theap);
    }

    // --- [ mi_subproc_stats_get ] ---

    /** {@code bool mi_subproc_stats_get(mi_subproc_id_t subproc_id, mi_stats_t * stats)} */
    public static boolean nmi_subproc_stats_get(long subproc_id, long stats) {
        return $.subproc_stats_get(mi_subproc_id_t.$.ofAddress(subproc_id), stats);
    }

    /** {@code bool mi_subproc_stats_get(mi_subproc_id_t subproc_id, mi_stats_t * stats)} */
    public static @NativeType("bool") boolean mi_subproc_stats_get(mi_subproc_id_t subproc_id, @NativeType("mi_stats_t *") mi_stats_t stats) {
        return nmi_subproc_stats_get(subproc_id.address(), stats.address());
    }

    // --- [ mi_subproc_stats_get_json ] ---

    /** {@code char * mi_subproc_stats_get_json(mi_subproc_id_t subproc_id, size_t buf_size, char * buf)} */
    public static long nmi_subproc_stats_get_json(long subproc_id, long buf_size, long buf) {
        return $.subproc_stats_get_json(mi_subproc_id_t.$.ofAddress(subproc_id), buf_size, buf);
    }

    /** {@code char * mi_subproc_stats_get_json(mi_subproc_id_t subproc_id, size_t buf_size, char * buf)} */
    public static @Nullable @NativeType("char *") ByteBuffer mi_subproc_stats_get_json(mi_subproc_id_t subproc_id, @Nullable @NativeType("char *") ByteBuffer buf) {
        var __result = nmi_subproc_stats_get_json(subproc_id.address(), remainingSafe(buf), memAddressSafe(buf));
        return memByteBufferNT1(__result);
    }

    // --- [ mi_subproc_stats_print_out ] ---

    /** {@code void mi_subproc_stats_print_out(mi_subproc_id_t subproc_id, mi_output_fun out, void * arg)} */
    public static void nmi_subproc_stats_print_out(long subproc_id, long out, long arg) {
        $.subproc_stats_print_out(mi_subproc_id_t.$.ofAddress(subproc_id), out, arg);
    }

    /** {@code void mi_subproc_stats_print_out(mi_subproc_id_t subproc_id, mi_output_fun out, void * arg)} */
    public static void mi_subproc_stats_print_out(mi_subproc_id_t subproc_id, @Nullable mi_output_fun out, @NativeType("void *") long arg) {
        nmi_subproc_stats_print_out(subproc_id.address(), memAddressSafe(out), arg);
    }

    // --- [ mi_subproc_heap_stats_print_out ] ---

    /** {@code void mi_subproc_heap_stats_print_out(mi_subproc_id_t subproc_id, mi_output_fun out, void * arg)} */
    public static void nmi_subproc_heap_stats_print_out(long subproc_id, long out, long arg) {
        $.subproc_heap_stats_print_out(mi_subproc_id_t.$.ofAddress(subproc_id), out, arg);
    }

    /** {@code void mi_subproc_heap_stats_print_out(mi_subproc_id_t subproc_id, mi_output_fun out, void * arg)} */
    public static void mi_subproc_heap_stats_print_out(mi_subproc_id_t subproc_id, @Nullable mi_output_fun out, @NativeType("void *") long arg) {
        nmi_subproc_heap_stats_print_out(subproc_id.address(), memAddressSafe(out), arg);
    }

    // --- [ mi_stats_get ] ---

    /** {@code bool mi_stats_get(mi_stats_t * stats)} */
    public static @NativeType("bool") boolean mi_stats_get(@NativeType("mi_stats_t *") mi_stats_t stats) {
        return $.stats_get(stats.address());
    }

    // --- [ mi_stats_get_json ] ---

    /** {@code char * mi_stats_get_json(size_t buf_size, char * buf)} */
    public static @Nullable @NativeType("char *") ByteBuffer mi_stats_get_json(@Nullable @NativeType("char *") ByteBuffer buf) {
        var __result = $.stats_get_json((long)remainingSafe(buf), memAddressSafe(buf));
        return memByteBufferNT1(__result);
    }

    // --- [ mi_stats_print_out ] ---

    /** {@code void mi_stats_print_out(mi_output_fun out, void * arg)} */
    public static void mi_stats_print_out(@Nullable mi_output_fun out, @NativeType("void *") long arg) {
        $.stats_print_out(memAddressSafe(out), arg);
    }

    // --- [ mi_heap_stats_merge_to_subproc ] ---

    /** {@code void mi_heap_stats_merge_to_subproc(mi_heap_t * heap)} */
    public static void mi_heap_stats_merge_to_subproc(@NativeType("mi_heap_t *") long heap) {
        $.heap_stats_merge_to_subproc(heap);
    }

    // --- [ mi_subproc_stats_get_exclusive ] ---

    /** {@code bool mi_subproc_stats_get_exclusive(mi_subproc_id_t subproc_id, mi_stats_t * stats)} */
    public static boolean nmi_subproc_stats_get_exclusive(long subproc_id, long stats) {
        return $.subproc_stats_get_exclusive(mi_subproc_id_t.$.ofAddress(subproc_id), stats);
    }

    /** {@code bool mi_subproc_stats_get_exclusive(mi_subproc_id_t subproc_id, mi_stats_t * stats)} */
    public static @NativeType("bool") boolean mi_subproc_stats_get_exclusive(mi_subproc_id_t subproc_id, @NativeType("mi_stats_t *") mi_stats_t stats) {
        return nmi_subproc_stats_get_exclusive(subproc_id.address(), stats.address());
    }

    // --- [ mi_stats_as_json ] ---

    /** {@code char * mi_stats_as_json(mi_stats_t * stats, size_t buf_size, char * buf)} */
    public static @Nullable @NativeType("char *") ByteBuffer mi_stats_as_json(@NativeType("mi_stats_t *") mi_stats_t stats, @Nullable @NativeType("char *") ByteBuffer buf) {
        var __result = $.stats_as_json(stats.address(), (long)remainingSafe(buf), memAddressSafe(buf));
        return memByteBufferNT1(__result);
    }

    // --- [ mi_stats_get_bin_size ] ---

    /** {@code size_t mi_stats_get_bin_size(size_t bin)} */
    public static @NativeType("size_t") long mi_stats_get_bin_size(@NativeType("size_t") long bin) {
        return $.stats_get_bin_size(bin);
    }

    /** Initializes the statistics structure's size and version fields. */
    public static void mi_stats_header_init(mi_stats_t stats) {
        stats.size(mi_stats_t.SIZEOF);
        stats.version(MI_STAT_VERSION);
    }

    /** Clears the statistics structure and initializes its size and version fields. */
    public static void mi_stats_init(mi_stats_t stats) {
        memSet(stats.address(), 0, mi_stats_t.SIZEOF);
        mi_stats_header_init(stats);
    }

}