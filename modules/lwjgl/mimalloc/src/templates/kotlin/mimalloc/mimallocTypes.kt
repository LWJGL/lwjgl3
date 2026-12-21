/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package mimalloc

import org.lwjgl.generator.*

val MIMALLOC_BINDING = simpleBinding(
    Module.MIMALLOC,
    libraryExpression = """Configuration.MIMALLOC_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("mimalloc"))""",
    bundledWithLWJGL = true
)

val MIMALLOC_BINDING_DELEGATE = MIMALLOC_BINDING.delegate("mimalloc.getLibrary()", "mimalloc.LIBRARY_CONFIG")

val mi_arena_id_t = "mi_arena_id_t".handle

val mi_heap_t = "mi_heap_t".opaque
val mi_theap_t = "mi_theap_t".opaque

val mi_option_t = "mi_option_t".enum

val mi_deferred_free_fun = Module.MIMALLOC.callback {
    void(
        "mi_deferred_free_fun",

        bool("force"),
        unsigned_long_long("heartbeat"),
        nullable..opaque_p("arg"),

        nativeType = "mi_deferred_free_fun"
    )
}

val mi_output_fun = Module.MIMALLOC.callback {
    void(
        "mi_output_fun",

        charASCII.const.p("msg"),
        nullable..opaque_p("arg"),

        nativeType = "mi_output_fun"
    )
}

val mi_error_fun = Module.MIMALLOC.callback {
    void(
        "mi_error_fun",

        int("err"),
        nullable..opaque_p("arg"),

        nativeType = "mi_error_fun"
    )
}

val mi_heap_area_t = struct(Module.MIMALLOC, "mi_heap_area_t") {
    opaque_p("blocks")
    size_t("reserved")
    size_t("committed")
    size_t("used")
    size_t("block_size")
    size_t("full_block_size")
    nullable..opaque_p("reserved1").private()
}

val mi_block_visit_fun = Module.MIMALLOC.callback {
    bool(
        "mi_block_visit_fun",

        mi_heap_t.const.p("heap"),
        mi_heap_area_t.const.p("area"),
        nullable..void.p("block"),
        AutoSize("block")..size_t("block_size"),
        nullable..opaque_p("arg"),

        nativeType = "mi_block_visit_fun"
    )
}

val mi_subproc_id_t = struct(Module.MIMALLOC, "mi_subproc_id_t") {
    nullable..void.p("_mi_subproc_id").private()
}

val mi_heap_visit_fun = Module.MIMALLOC.callback {
    bool(
        "mi_heap_visit_fun",

        mi_heap_t.p("heap"),
        nullable..opaque_p("arg"),

        nativeType = "mi_heap_visit_fun"
    )
}

val mi_commit_fun_t = Module.MIMALLOC.callback {
    bool(
        "mi_commit_fun_t",

        bool("commit"),
        void.p("start"),
        AutoSize("start")..size_t("size"),
        bool.p("is_zero"),
        nullable..opaque_p("user_arg"),

        nativeType = "mi_commit_fun_t"
    )
}

// mimalloc-stats.h

val mi_chunkbin_t = "mi_chunkbin_t".enum

val mi_stat_count_t = struct(Module.MIMALLOC, "mi_stat_count_t", mutable = false) {
    int64_t("total")
    int64_t("peak")
    int64_t("current")
}

val mi_stat_counter_t = struct(Module.MIMALLOC, "mi_stat_counter_t", mutable = false) {
    int64_t("total")
}

val mi_stats_t = struct(Module.MIMALLOC, "mi_stats_t", mutable = false) {
    javaImport("static org.lwjgl.system.mimalloc.mimalloc_stats.*")

    alignas(8)

    size_t("size").mutable()
    size_t("version").mutable()

    mi_stat_count_t("pages")
    mi_stat_count_t("reserved")
    mi_stat_count_t("committed")
    mi_stat_counter_t("reset")
    mi_stat_counter_t("purged")
    mi_stat_count_t("page_committed")
    mi_stat_count_t("pages_abandoned")
    mi_stat_count_t("threads")
    mi_stat_count_t("allocated")
    mi_stat_counter_t("malloc_count")
    mi_stat_counter_t("free_count")
    mi_stat_counter_t("freed")
    mi_stat_counter_t("malloc_requested")
    mi_stat_counter_t("mmap_calls")
    mi_stat_counter_t("commit_calls")
    mi_stat_counter_t("reset_calls")
    mi_stat_counter_t("purge_calls")
    mi_stat_counter_t("arena_count")
    mi_stat_counter_t("malloc_guarded_count")
    mi_stat_counter_t("arena_rollback_count")
    mi_stat_counter_t("arena_purges")
    mi_stat_counter_t("pages_extended")
    mi_stat_counter_t("pages_retire")
    mi_stat_counter_t("page_searches")
    mi_stat_counter_t("page_searches_count")
    mi_stat_count_t("segments")
    mi_stat_count_t("segments_abandoned")
    mi_stat_count_t("segments_cache")
    mi_stat_count_t("_segments_reserved")
    mi_stat_count_t("heaps")
    mi_stat_count_t("theaps")
    mi_stat_count_t("pages_os_abandoned")
    mi_stat_count_t("pages_os_allocated")
    mi_stat_counter_t("pages_reclaim_on_alloc")
    mi_stat_counter_t("pages_reclaim_on_free")
    mi_stat_counter_t("pages_reabandon_full")
    mi_stat_counter_t("pages_unabandon_busy_wait")
    mi_stat_counter_t("pages_unown_cas_retry")
    mi_stat_counter_t("heaps_delete_wait")
    mi_stat_counter_t("pages_stat_updates")
    mi_stat_counter_t("pages_stat_update_count")
    mi_stat_counter_t("profile_samples")
    mi_stat_count_t("malloc_normal")
    mi_stat_count_t("malloc_huge")
    mi_stat_counter_t("malloc_normal_count")
    mi_stat_counter_t("malloc_huge_count")

    mi_stat_count_t("_stat_reserved")[4].private()
    mi_stat_counter_t("_stat_counter_reserved")[4].private()

    mi_stat_count_t("malloc_bins")["MI_BIN_HUGE + 1"]
    mi_stat_count_t("page_bins")["MI_BIN_HUGE + 1"]
    mi_stat_count_t("chunk_bins")["MI_CBIN_COUNT"]
}

// mimalloc-profile.h

val _mi_profiler_t = struct(Module.MIMALLOC, "mi_profiler_t")

val mi_profiler_sample_data_t = struct(Module.MIMALLOC, "mi_profiler_sample_data_t", mutable = false) {
    size_t("user_data_size")
    opaque_p("user_data")[1].private()

    customMethod("""
    /** Returns the variable-length storage for this sample. */
    public ByteBuffer user_data() {
        return memByteBuffer(address() + USER_DATA, (int)user_data_size());
    }""")
}

val mi_profiler_on_alloc_fun = Module.MIMALLOC.callback {
    size_t(
        "mi_profiler_on_alloc_fun",

        _mi_profiler_t.p("profiler"),
        nullable..mi_profiler_sample_data_t.p("profiler_data"),
        opaque_p("ptr"),
        size_t("requested_size"),
        size_t("bytes_sample_rate"),
        uint64_t("bytes_since_last_sample"),
        mi_heap_t.p("heap"),

        nativeType = "mi_profiler_on_alloc_fun"
    )
}

val mi_profiler_on_free_fun = Module.MIMALLOC.callback {
    void(
        "mi_profiler_on_free_fun",

        _mi_profiler_t.p("profiler"),
        mi_profiler_sample_data_t.p("profiler_data"),
        opaque_p("ptr"),
        mi_heap_t.p("heap"),

        nativeType = "mi_profiler_on_free_fun"
    )
}

val mi_profiler_on_realloc_inplace_fun = Module.MIMALLOC.callback {
    size_t(
        "mi_profiler_on_realloc_inplace_fun",

        _mi_profiler_t.p("profiler"),
        nullable..mi_profiler_sample_data_t.p("profiler_data"),
        opaque_p("ptr"),
        size_t("old_size"),
        mi_heap_t.p("heap"),

        nativeType = "mi_profiler_on_realloc_inplace_fun"
    )
}

val mi_profiler_on_snapshot_fun = Module.MIMALLOC.callback {
    void(
        "mi_profiler_on_snapshot_fun",

        _mi_profiler_t.p("profiler"),

        nativeType = "mi_profiler_on_snapshot_fun"
    )
}

val mi_profiler_t = struct(Module.MIMALLOC, "mi_profiler_t") {
    nullable..opaque_p("reserved").private()
    size_t("sample_data_size")
    size_t("initial_sample_rate")
    nullable..mi_profiler_on_alloc_fun("on_alloc")
    nullable..mi_profiler_on_free_fun("on_free")
    nullable..mi_profiler_on_realloc_inplace_fun("on_realloc_inplace")
    nullable..mi_profiler_on_snapshot_fun("on_snapshot")
}