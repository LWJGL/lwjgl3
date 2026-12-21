/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package mimalloc.templates

import org.lwjgl.generator.*
import mimalloc.*

val mimalloc = "mimalloc".nativeClass(Module.MIMALLOC, prefix = "mi", prefixMethod = "mi_", binding = MIMALLOC_BINDING) {
    ints(
        "MI_MALLOC_VERSION".."30702"
    ).noPrefix()

    ints(
        "MI_SMALL_WSIZE_MAX".."128",
        "MI_SMALL_SIZE_MAX".."MI_SMALL_WSIZE_MAX * Pointer.POINTER_SIZE"
    ).noPrefix()

    mi_option_t.values(
        "option_show_errors".."0",
        "option_show_stats",
        "option_verbose",
        "option_deprecated_eager_commit",
        "option_arena_eager_commit",
        "option_purge_decommits",
        "option_allow_large_os_pages",
        "option_reserve_huge_os_pages",
        "option_reserve_huge_os_pages_at",
        "option_reserve_os_memory",
        "option_deprecated_segment_cache",
        "option_deprecated_page_reset",
        "option_deprecated_abandoned_page_purge",
        "option_deprecated_segment_reset",
        "option_deprecated_eager_commit_delay",
        "option_purge_delay",
        "option_use_numa_nodes",
        "option_disallow_os_alloc",
        "option_os_tag",
        "option_max_errors",
        "option_max_warnings",
        "option_deprecated_max_segment_reclaim",
        "option_destroy_on_exit",
        "option_arena_reserve",
        "option_arena_purge_mult",
        "option_deprecated_purge_extend_delay",
        "option_disallow_arena_alloc",
        "option_retry_on_oom",
        "option_deprecated_visit_abandoned",
        "option_guarded_min",
        "option_guarded_max",
        "option_deprecated_unsafe_guarded_precise",
        "option_guarded_sample_rate",
        "option_guarded_sample_seed",
        "option_generic_collect",
        "option_page_reclaim_on_free",
        "option_page_full_retain",
        "option_page_max_candidates",
        "option_max_vabits",
        "option_pagemap_commit",
        "option_page_commit_on_demand",
        "option_page_max_reclaim",
        "option_page_cross_thread_max_reclaim",
        "option_allow_thp",
        "option_arena_purge_min_size",
        "option_arena_max_object_size",
        "option_arena_is_numa_local",
        "option_stats_merge_on_collect",
        "option_profile_alloc_interval",
        "option_profile_inuse_interval",
        "option_profile_time_interval",
        "option_profile_sample_rate",
        "option_stats_merge_threshold",
        "option_arena_purge_immediate_size",
        "option_mte",

        "option_minimal_purge_size".."mi_option_arena_purge_min_size",
        "option_guarded_precise".."mi_option_deprecated_unsafe_guarded_precise"
    )

    void.p(
        "malloc",

        AutoSizeResult..size_t("size")
    )

    void.p(
        "calloc",

        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "realloc",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize")
    )

    void.p(
        "expand",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize")
    )

    void(
        "free",

        MultiTypeAll..Unsafe..nullable..void.p("p")
    )

    /*MustBeDisposed..charUTF8.p(
        "strdup",

        nullable..charUTF8.const.p("s")
    )

    MustBeDisposed..charUTF8.p(
        "strndup",

        nullable..charUTF8.const.p("s"),
        AutoSize("s")..size_t("n")
    )

    MustBeDisposed..charUTF8.p(
        "realpath",

        charUTF8.const.p("fname"),
        Unsafe..nullable..charUTF8.p("resolved_name")
    )*/

    void.p(
        "malloc_small",

        AutoSizeResult..size_t("size")
    )

    void.p(
        "zalloc_small",

        AutoSizeResult..size_t("size")
    )

    void.p(
        "zalloc",

        AutoSizeResult..size_t("size")
    )

    void.p(
        "mallocn",

        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "reallocn",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "reallocf",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize")
    )

    size_t(
        "usable_size",

        Unsafe..nullable..void.const.p("p")
    )

    size_t(
        "allocated_size",

        Unsafe..nullable..void.const.p("p")
    )

    size_t(
        "good_size",

        size_t("size")
    )

    void(
        "free_sized",

        MultiTypeAll..nullable..void.p("p"),
        AutoSize("p")..size_t("size")
    )

    DeprecatedFunction..void(
        "free_size",

        MultiTypeAll..nullable..void.p("p"),
        AutoSize("p")..size_t("size")
    )

    void(
        "free_small",

        MultiTypeAll..Unsafe..nullable..void.p("p")
    )

    void(
        "free_small_nonnull",

        MultiTypeAll..Unsafe..void.p("p")
    )

    void(
        "free_sized_aligned",

        MultiTypeAll..nullable..void.p("p"),
        AutoSize("p")..size_t("size"),
        size_t("alignment")
    )

    void(
        "free_aligned",

        MultiTypeAll..Unsafe..nullable..void.p("p"),
        size_t("alignment")
    )

    bool(
        "cfree",

        MultiTypeAll..Unsafe..nullable..void.p("p")
    )

    void.p(
        "malloc_aligned",

        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "malloc_aligned_at",

        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "zalloc_aligned",

        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "zalloc_aligned_at",

        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "calloc_aligned",

        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "calloc_aligned_at",

        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "realloc_aligned",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment")
    )

    void.p(
        "realloc_aligned_at",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment"),
        size_t("offset")
    )

    void(
        "register_deferred_free",

        nullable..mi_deferred_free_fun("deferred_free"),
        nullable..opaque_p("arg")
    )

    void(
        "register_output",

        nullable..mi_output_fun("out"),
        nullable..opaque_p("arg")
    )

    void(
        "register_error",

        nullable..mi_error_fun("fun"),
        nullable..opaque_p("arg")
    )

    void(
        "collect",

        bool("force")
    )

    int(
        "version",

        void()
    )

    void(
        "options_print",

        void()
    )

    void(
        "process_info_print",

        void()
    )

    void(
        "options_print_out",

        nullable..mi_output_fun("out"),
        nullable..opaque_p("arg")
    )

    void(
        "process_info_print_out",

        nullable..mi_output_fun("out"),
        nullable..opaque_p("arg")
    )

    void(
        "process_info",

        Check(1)..nullable..size_t.p("elapsed_msecs"),
        Check(1)..nullable..size_t.p("user_msecs"),
        Check(1)..nullable..size_t.p("system_msecs"),
        Check(1)..nullable..size_t.p("current_rss"),
        Check(1)..nullable..size_t.p("peak_rss"),
        Check(1)..nullable..size_t.p("current_commit"),
        Check(1)..nullable..size_t.p("peak_commit"),
        Check(1)..nullable..size_t.p("page_faults")
    )

    void("process_init", void())
    void("process_done", void())

    void("thread_init", void())
    void("thread_done", void())

    void(
        "thread_set_in_threadpool",

        void()
    )

    void.p(
        "umalloc",

        AutoSizeResult..size_t("size"),
        Check(1)..nullable..size_t.p("usable_size")
    )

    void.p(
        "uzalloc",

        AutoSizeResult..size_t("size"),
        Check(1)..nullable..size_t.p("usable_size")
    )

    void.p(
        "ucalloc",

        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size"),
        Check(1)..nullable..size_t.p("usable_size")
    )

    void.p(
        "urealloc",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        Check(1)..nullable..size_t.p("usable_size_pre"),
        Check(1)..nullable..size_t.p("usable_size_post")
    )

    void(
        "ufree",

        MultiTypeAll..Unsafe..nullable..void.p("p"),
        Check(1)..nullable..size_t.p("usable_size")
    )

    void.p(
        "umalloc_aligned",

        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        Check(1)..nullable..size_t.p("usable_size")
    )

    void.p(
        "uzalloc_aligned",

        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        Check(1)..nullable..size_t.p("usable_size")
    )

    void.p(
        "urealloc_aligned",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment"),
        Check(1)..nullable..size_t.p("usable_size_pre"),
        Check(1)..nullable..size_t.p("usable_size_post")
    )

    void.p(
        "umalloc_small",

        AutoSizeResult..size_t("size"),
        Check(1)..nullable..size_t.p("usable_size")
    )

    void.p(
        "uzalloc_small",

        AutoSizeResult..size_t("size"),
        Check(1)..nullable..size_t.p("usable_size")
    )

    mi_heap_t.p(
        "heap_new",

        void()
    )

    void(
        "heap_delete",

        nullable..mi_heap_t.p("heap")
    )

    void(
        "heap_destroy",

        nullable..mi_heap_t.p("heap")
    )

    void(
        "thread_heap_release",

        mi_heap_t.p("heap")
    )

    void(
        "heap_set_numa_affinity",

        mi_heap_t.p("heap"),
        int("numa_node")
    )

    void(
        "heap_set_debug_fill_preserve",

        mi_heap_t.p("heap"),
        size_t("preserve")
    )

    void(
        "heap_collect",

        mi_heap_t.p("heap"),
        bool("force")
    )

    mi_heap_t.p(
        "heap_main",

        void()
    )

    mi_heap_t.p(
        "heap_of",

        Unsafe..nullable..void.const.p("p")
    )

    bool(
        "heap_contains",

        mi_heap_t.const.p("heap"),
        Unsafe..nullable..void.const.p("p")
    )

    bool(
        "any_heap_contains",

        Unsafe..nullable..void.const.p("p")
    )

    void.p(
        "heap_malloc",

        mi_heap_t.p("theap"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "heap_zalloc",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "heap_calloc",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "heap_mallocn",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "heap_malloc_small",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "heap_zalloc_small",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("size")
    )

    /*MustBeDisposed..charUTF8.p(
        "heap_strdup",

        mi_heap_t.p("heap"),
        nullable..charUTF8.const.p("s")
    )

    MustBeDisposed..charUTF8.p(
        "heap_strndup",

        mi_heap_t.p("heap"),
        nullable..charUTF8.const.p("s"),
        AutoSize("s")..size_t("n")
    )

    MustBeDisposed..charUTF8.p(
        "heap_realpath",

        mi_heap_t.p("heap"),
        charUTF8.const.p("fname"),
        Unsafe..nullable..charUTF8.p("resolved_name")
    )*/

    void.p(
        "heap_realloc",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize")
    )

    void.p(
        "heap_reallocn",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "heap_reallocf",

        mi_heap_t.p("theap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize")
    )

    /*char.p(
        "heap_strdup",

        mi_heap_t.p("heap"),
        char.const.p("s")
    )

    char.p(
        "heap_strndup",

        mi_heap_t.p("heap"),
        char.const.p("s"),
        size_t("n")
    )

    char.p(
        "heap_realpath",

        mi_heap_t.p("heap"),
        char.const.p("fname"),
        char.p("resolved_name")
    )*/

    void.p(
        "heap_malloc_aligned",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "heap_malloc_aligned_at",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "heap_zalloc_aligned",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "heap_zalloc_aligned_at",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "heap_calloc_aligned",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "heap_calloc_aligned_at",

        mi_heap_t.p("heap"),
        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "heap_realloc_aligned",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment")
    )

    void.p(
        "heap_realloc_aligned_at",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "rezalloc_sized",

        nullable..void.p("p"),
        AutoSize("p")..size_t("oldsize"),
        AutoSizeResult..size_t("newsize")
    )

    DeprecatedFunction..void.p(
        "rezalloc",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize")
    )

    void.p(
        "recalloc_sized",

        Check("oldcount * size")..nullable..void.p("p"),
        size_t("oldcount"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size")
    )

    DeprecatedFunction..void.p(
        "recalloc",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "rezalloc_aligned_sized",

        nullable..void.p("p"),
        AutoSize("p")..size_t("oldsize"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment")
    )

    DeprecatedFunction..void.p(
        "rezalloc_aligned",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment")
    )

    void.p(
        "rezalloc_aligned_at_sized",

        nullable..void.p("p"),
        AutoSize("p")..size_t("oldsize"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment"),
        size_t("offset")
    )

    DeprecatedFunction..void.p(
        "rezalloc_aligned_at",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "recalloc_aligned_sized",

        Check("oldcount * size")..nullable..void.p("p"),
        size_t("oldcount"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    DeprecatedFunction..void.p(
        "recalloc_aligned",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "recalloc_aligned_at_sized",

        Check("oldcount * size")..nullable..void.p("p"),
        size_t("oldcount"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    DeprecatedFunction..void.p(
        "recalloc_aligned_at",

        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "heap_rezalloc_sized",

        mi_heap_t.p("heap"),
        nullable..void.p("p"),
        AutoSize("p")..size_t("oldsize"),
        AutoSizeResult..size_t("newsize")
    )

    DeprecatedFunction..void.p(
        "heap_rezalloc",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize")
    )

    void.p(
        "heap_recalloc_sized",

        mi_heap_t.p("heap"),
        Check("oldcount * size")..nullable..void.p("p"),
        size_t("oldcount"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size")
    )

    DeprecatedFunction..void.p(
        "heap_recalloc",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "heap_rezalloc_aligned_sized",

        mi_heap_t.p("heap"),
        nullable..void.p("p"),
        AutoSize("p")..size_t("oldsize"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment")
    )

    DeprecatedFunction..void.p(
        "heap_rezalloc_aligned",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment")
    )

    void.p(
        "heap_rezalloc_aligned_at_sized",

        mi_heap_t.p("heap"),
        nullable..void.p("p"),
        AutoSize("p")..size_t("oldsize"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment"),
        size_t("offset")
    )

    DeprecatedFunction..void.p(
        "heap_rezalloc_aligned_at",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment"),
        size_t("offset")
    )

    void.p(
        "heap_recalloc_aligned_sized",

        mi_heap_t.p("heap"),
        Check("oldcount * size")..nullable..void.p("p"),
        size_t("oldcount"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    DeprecatedFunction..void.p(
        "heap_recalloc_aligned",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "heap_recalloc_aligned_at_sized",

        mi_heap_t.p("heap"),
        Check("oldcount * size")..nullable..void.p("p"),
        size_t("oldcount"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    DeprecatedFunction..void.p(
        "heap_recalloc_aligned_at",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newcount"),
        AutoSizeResult..size_t("size"),
        size_t("alignment"),
        size_t("offset")
    )

    bool(
        "heap_visit_blocks",

        mi_heap_t.p("heap"),
        bool("visit_blocks"),
        mi_block_visit_fun("visitor"),
        nullable..opaque_p("arg")
    )

    bool(
        "heap_visit_abandoned_blocks",

        mi_heap_t.p("heap"),
        bool("visit_blocks"),
        mi_block_visit_fun("visitor"),
        nullable..opaque_p("arg")
    )

    bool(
        "is_redirected",

        void()
    )

    int(
        "reserve_huge_os_pages_interleave",

        size_t("pages"),
        size_t("numa_nodes"),
        size_t("timeout_msecs")
    )

    int(
        "reserve_huge_os_pages_at",

        size_t("pages"),
        int("numa_node"),
        size_t("timeout_msecs")
    )

    int(
        "reserve_os_memory",

        size_t("size"),
        bool("commit"),
        bool("allow_large")
    )

    bool(
        "manage_os_memory",

        void.p("start"),
        AutoSize("start")..size_t("size"),
        bool("is_committed"),
        bool("is_pinned"),
        bool("is_zero"),
        int("numa_node")
    )

    void(
        "debug_show_arenas",

        void()
    )

    void(
        "arenas_print",

        void()
    )

    void(
        "arenas_purge",

        void()
    )

    size_t(
        "arena_min_alignment",

        void()
    )

    size_t(
        "arena_min_size",

        void()
    )

    size_t(
        "arena_max_object_size",

        void()
    )

    void.p(
        "arena_area",

        mi_arena_id_t("arena_id"),
        AutoSizeResult..Check(1)..size_t.p("size")
    )

    int(
        "reserve_huge_os_pages_at_ex",

        size_t("pages"),
        int("numa_node"),
        size_t("timeout_msecs"),
        bool("exclusive"),
        Check(1)..nullable..mi_arena_id_t.p("arena_id")
    )

    int(
        "reserve_os_memory_ex",

        size_t("size"),
        bool("commit"),
        bool("allow_large"),
        bool("exclusive"),
        Check(1)..nullable..mi_arena_id_t.p("arena_id")
    )

    bool(
        "manage_os_memory_ex",

        void.p("start"),
        AutoSize("start")..size_t("size"),
        bool("is_committed"),
        bool("is_pinned"),
        bool("is_zero"),
        int("numa_node"),
        bool("exclusive"),
        Check(1)..nullable..mi_arena_id_t.p("arena_id")
    )

    bool(
        "arena_contains",

        mi_arena_id_t("arena_id"),
        Unsafe..nullable..void.const.p("p")
    )

    mi_heap_t.p(
        "heap_new_in_arena",

        mi_arena_id_t("arena_id")
    )

    mi_subproc_id_t(
        "subproc_main",

        void()
    )

    mi_subproc_id_t(
        "subproc_current",

        void()
    )

    mi_subproc_id_t(
        "subproc_new",

        void()
    )

    void(
        "subproc_destroy",

        mi_subproc_id_t("subproc")
    )

    void(
        "subproc_add_current_thread",

        mi_subproc_id_t("subproc")
    )

    bool(
        "subproc_visit_heaps",

        mi_subproc_id_t("subproc"),
        mi_heap_visit_fun("visitor"),
        nullable..opaque_p("arg")
    )

    mi_theap_t.p(
        "heap_get_theap",

        mi_heap_t.p("heap")
    )

    DeprecatedFunction..mi_theap_t.p(
        "heap_theap",

        mi_heap_t.p("heap")
    )

    mi_heap_t.p(
        "theap_get_heap",

        nullable..mi_theap_t.const.p("theap")
    )

    mi_theap_t.p(
        "theap_set_default",

        nullable..mi_theap_t.p("theap")
    )

    mi_theap_t.p(
        "theap_get_default",

        void()
    )

    void(
        "theap_collect",

        mi_theap_t.p("theap"),
        bool("force")
    )

    void.p(
        "theap_malloc",

        mi_theap_t.p("theap"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "theap_zalloc",

        mi_theap_t.p("theap"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "theap_calloc",

        mi_theap_t.p("theap"),
        AutoSizeResult..size_t("count"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "theap_malloc_small",

        mi_theap_t.p("theap"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "theap_zalloc_small",

        mi_theap_t.p("theap"),
        AutoSizeResult..size_t("size")
    )

    void.p(
        "theap_malloc_aligned",

        mi_theap_t.p("theap"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "theap_zalloc_aligned",

        mi_theap_t.p("theap"),
        AutoSizeResult..size_t("size"),
        size_t("alignment")
    )

    void.p(
        "theap_realloc",

        mi_theap_t.p("theap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize")
    )

    void.p(
        "theap_realloc_aligned",

        mi_theap_t.p("theap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment")
    )

    void.p(
        "theap_rezalloc_sized",

        mi_theap_t.p("theap"),
        nullable..void.p("p"),
        AutoSize("p")..size_t("oldsize"),
        AutoSizeResult..size_t("newsize")
    )

    void.p(
        "theap_rezalloc_aligned_sized",

        mi_theap_t.p("theap"),
        nullable..void.p("p"),
        AutoSize("p")..size_t("oldsize"),
        AutoSizeResult..size_t("newsize"),
        size_t("alignment")
    )

    DeprecatedFunction..void.p(
        "theap_rezalloc",

        mi_theap_t.p("theap"),
        Unsafe..nullable..void.p("p"),
        AutoSizeResult..size_t("newsize")
    )

    void(
        "theap_guarded_set_sample_rate",

        mi_theap_t.p("theap"),
        size_t("sample_rate"),
        size_t("seed")
    )

    void(
        "theap_guarded_set_size_bound",

        mi_theap_t.p("theap"),
        size_t("min"),
        size_t("max")
    )

    bool(
        "manage_memory",

        void.p("start"),
        AutoSize("start")..size_t("size"),
        bool("is_committed"),
        bool("is_pinned"),
        bool("is_zero"),
        int("numa_node"),
        bool("exclusive"),
        mi_commit_fun_t("commit_fun"),
        nullable..opaque_p("commit_fun_arg"),
        Check(1)..nullable..mi_arena_id_t.p("arena_id")
    )

    bool(
        "unsafe_heap_page_is_under_utilized",

        mi_heap_t.p("heap"),
        Unsafe..nullable..void.p("p"),
        size_t("perc_threshold")
    )

    void(
        "theap_delete",

        mi_theap_t.p("theap")
    )

    void(
        "theap_quiescent_abandon",

        mi_theap_t.p("theap")
    )

    size_t(
        "thread_id_of",

        Unsafe..nullable..void.const.p("p")
    )

    bool(
        "option_is_enabled",

        mi_option_t("option")
    )

    void(
        "option_enable",

        mi_option_t("option")
    )

    void(
        "option_disable",

        mi_option_t("option")
    )

    void(
        "option_set_enabled",

        mi_option_t("option"),
        bool("enable")
    )

    void(
        "option_set_enabled_default",

        mi_option_t("option"),
        bool("enable")
    )

    long(
        "option_get",

        mi_option_t("option")
    )

    long(
        "option_get_clamp",

        mi_option_t("option"),
        long("min"),
        long("max")
    )

    size_t(
        "option_get_size",

        mi_option_t("option")
    )

    void(
        "option_set",

        mi_option_t("option"),
        long("value")
    )

    void(
        "option_set_default",

        mi_option_t("option"),
        long("value")
    )

    void(
        "free_aligned_sized",

        MultiTypeAll..nullable..void.p("p"),
        size_t("alignment"),
        AutoSize("p")..size_t("size")
    )

    void.p(
        "wzalloc_small",

        AutoSizeResult("(int)wsize * Pointer.POINTER_SIZE")..size_t("wsize")
    )

    void.p(
        "wmalloc_small",

        AutoSizeResult("(int)wsize * Pointer.POINTER_SIZE")..size_t("wsize")
    )

    void.p(
        "theap_wmalloc_small",

        mi_theap_t.p("theap"),
        AutoSizeResult("(int)wsize * Pointer.POINTER_SIZE")..size_t("wsize")
    )

    void.p(
        "theap_wzalloc_small",

        mi_theap_t.p("theap"),
        AutoSizeResult("(int)wsize * Pointer.POINTER_SIZE")..size_t("wsize")
    )

    void(
        "free_small_local",

        MultiTypeAll..Unsafe..nullable..void.p("p")
    )

    void(
        "free_small_local_nonnull",

        MultiTypeAll..Unsafe..void.p("p")
    )

    // Header-only helpers.

    customMethod("""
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
    }""")

    // for MemoryAllocator::aligned_alloc compatibility.
    private..void.p(
        "aligned_alloc",

        size_t("alignment"),
        AutoSizeResult..size_t("size")
    )

    customMethod("""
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
    }""")
}