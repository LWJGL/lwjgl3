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
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class mimalloc_profile {

    public static final Binding $ = ffmGenerate(Binding.class, mimalloc.LIBRARY_CONFIG);

    @FFMPrefix("mi_")
    public interface Binding {
        boolean heap_profile(@FFMPointer long heap, @FFMNullable @FFMPointer long profiler);
        void heap_profile_disable(@FFMPointer long heap);
        boolean subproc_profile(@FFMByValue mi_subproc_id_t.FFM subproc_id, @FFMNullable @FFMPointer long profiler);
        boolean profile(@FFMNullable @FFMPointer long profiler);
        boolean profiler_start(@FFMPointer long profiler);
        boolean profiler_stop(@FFMPointer long profiler);
        void profiler_snapshot(@FFMPointer long profiler);
        @FFMPointer long pprof_profiler_new(long initial_threshold, @FFMNullable @FFMPointer long base_file_name, long alloc_interval_size, long inuse_interval_size, long time_interval_secs);
        void pprof_profiler_delete(@FFMNullable @FFMPointer long profiler);
    }

    public static final int MI_PROFILE_SAMPLE_DATA_MAX_SIZE = 1024;

    protected mimalloc_profile() {
        throw new UnsupportedOperationException();
    }

    // --- [ mi_heap_profile ] ---

    /** {@code bool mi_heap_profile(mi_heap_t * heap, mi_profiler_t * profiler)} */
    public static @NativeType("bool") boolean mi_heap_profile(@NativeType("mi_heap_t *") long heap, @Nullable @NativeType("mi_profiler_t *") mi_profiler_t profiler) {
        return $.heap_profile(heap, memAddressSafe(profiler));
    }

    // --- [ mi_heap_profile_disable ] ---

    /** {@code void mi_heap_profile_disable(mi_heap_t * heap)} */
    public static void mi_heap_profile_disable(@NativeType("mi_heap_t *") long heap) {
        $.heap_profile_disable(heap);
    }

    // --- [ mi_subproc_profile ] ---

    /** {@code bool mi_subproc_profile(mi_subproc_id_t subproc_id, mi_profiler_t * profiler)} */
    public static boolean nmi_subproc_profile(long subproc_id, long profiler) {
        return $.subproc_profile(mi_subproc_id_t.$.ofAddress(subproc_id), profiler);
    }

    /** {@code bool mi_subproc_profile(mi_subproc_id_t subproc_id, mi_profiler_t * profiler)} */
    public static @NativeType("bool") boolean mi_subproc_profile(mi_subproc_id_t subproc_id, @Nullable @NativeType("mi_profiler_t *") mi_profiler_t profiler) {
        return nmi_subproc_profile(subproc_id.address(), memAddressSafe(profiler));
    }

    // --- [ mi_profile ] ---

    /** {@code bool mi_profile(mi_profiler_t * profiler)} */
    public static @NativeType("bool") boolean mi_profile(@Nullable @NativeType("mi_profiler_t *") mi_profiler_t profiler) {
        return $.profile(memAddressSafe(profiler));
    }

    // --- [ mi_profiler_start ] ---

    /** {@code bool mi_profiler_start(mi_profiler_t * profiler)} */
    public static @NativeType("bool") boolean mi_profiler_start(@NativeType("mi_profiler_t *") mi_profiler_t profiler) {
        return $.profiler_start(profiler.address());
    }

    // --- [ mi_profiler_stop ] ---

    /** {@code bool mi_profiler_stop(mi_profiler_t * profiler)} */
    public static @NativeType("bool") boolean mi_profiler_stop(@NativeType("mi_profiler_t *") mi_profiler_t profiler) {
        return $.profiler_stop(profiler.address());
    }

    // --- [ mi_profiler_snapshot ] ---

    /** {@code void mi_profiler_snapshot(mi_profiler_t * profiler)} */
    public static void mi_profiler_snapshot(@NativeType("mi_profiler_t *") mi_profiler_t profiler) {
        $.profiler_snapshot(profiler.address());
    }

    // --- [ mi_pprof_profiler_new ] ---

    /** {@code mi_profiler_t * mi_pprof_profiler_new(size_t initial_threshold, char const * base_file_name, size_t alloc_interval_size, size_t inuse_interval_size, size_t time_interval_secs)} */
    public static @Nullable @NativeType("mi_profiler_t *") mi_profiler_t mi_pprof_profiler_new(@NativeType("size_t") long initial_threshold, @Nullable @NativeType("char const *") ByteBuffer base_file_name, @NativeType("size_t") long alloc_interval_size, @NativeType("size_t") long inuse_interval_size, @NativeType("size_t") long time_interval_secs) {
        if (CHECKS) {
            checkNT1Safe(base_file_name);
        }
        var __result = $.pprof_profiler_new(initial_threshold, memAddressSafe(base_file_name), alloc_interval_size, inuse_interval_size, time_interval_secs);
        return mi_profiler_t.createSafe(__result);
    }

    /** {@code mi_profiler_t * mi_pprof_profiler_new(size_t initial_threshold, char const * base_file_name, size_t alloc_interval_size, size_t inuse_interval_size, size_t time_interval_secs)} */
    public static @Nullable @NativeType("mi_profiler_t *") mi_profiler_t mi_pprof_profiler_new(@NativeType("size_t") long initial_threshold, @Nullable @NativeType("char const *") CharSequence base_file_name, @NativeType("size_t") long alloc_interval_size, @NativeType("size_t") long inuse_interval_size, @NativeType("size_t") long time_interval_secs) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(base_file_name, true);
            var base_file_nameEncoded = base_file_name == null ? NULL : stack.getPointerAddress();
            var __result = $.pprof_profiler_new(initial_threshold, base_file_nameEncoded, alloc_interval_size, inuse_interval_size, time_interval_secs);
            return mi_profiler_t.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ mi_pprof_profiler_delete ] ---

    /** {@code void mi_pprof_profiler_delete(mi_profiler_t * profiler)} */
    public static void mi_pprof_profiler_delete(@Nullable @NativeType("mi_profiler_t *") mi_profiler_t profiler) {
        $.pprof_profiler_delete(memAddressSafe(profiler));
    }

}