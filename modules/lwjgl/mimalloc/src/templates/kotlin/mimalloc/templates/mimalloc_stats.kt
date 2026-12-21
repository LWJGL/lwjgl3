/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package mimalloc.templates

import org.lwjgl.generator.*
import mimalloc.*

val mimalloc_stats = "mimalloc_stats".nativeClass(Module.MIMALLOC, prefix = "mi", prefixMethod = "mi_", binding = MIMALLOC_BINDING_DELEGATE) {
    ints(
        "MI_STAT_VERSION".."6",
        "MI_BIN_HUGE".."73",
    ).noPrefix()

    mi_chunkbin_t.values(
        "MI_CBIN_SMALL".."0",
        "MI_CBIN_OTHER",
        "MI_CBIN_MEDIUM",
        "MI_CBIN_LARGE",
        "MI_CBIN_HUGE",
        "MI_CBIN_NONE",
        "MI_CBIN_COUNT"
    ).noPrefix()

    bool(
        "heap_stats_get",

        nullable..mi_heap_t.p("heap"),
        mi_stats_t.p("stats")
    )

    MustBeDisposed..charUTF8.p(
        "heap_stats_get_json",

        nullable..mi_heap_t.p("heap"),
        AutoSize("buf")..size_t("buf_size"),
        nullable..charUTF8.p("buf")
    )

    void(
        "heap_stats_print_out",

        nullable..mi_heap_t.p("heap"),
        nullable..mi_output_fun("out"),
        nullable..opaque_p("arg")
    )

    bool(
        "theap_stats_get",

        mi_theap_t.p("theap"),
        mi_stats_t.p("stats")
    )

    void(
        "theap_stats_merge_to_heap",

        mi_theap_t.p("theap")
    )

    bool(
        "subproc_stats_get",

        mi_subproc_id_t("subproc_id"),
        mi_stats_t.p("stats")
    )

    MustBeDisposed..charUTF8.p(
        "subproc_stats_get_json",

        mi_subproc_id_t("subproc_id"),
        AutoSize("buf")..size_t("buf_size"),
        nullable..charUTF8.p("buf")
    )

    void(
        "subproc_stats_print_out",

        mi_subproc_id_t("subproc_id"),
        nullable..mi_output_fun("out"),
        nullable..opaque_p("arg")
    )

    void(
        "subproc_heap_stats_print_out",

        mi_subproc_id_t("subproc_id"),
        nullable..mi_output_fun("out"),
        nullable..opaque_p("arg")
    )

    bool(
        "stats_get",

        mi_stats_t.p("stats")
    )

    MustBeDisposed..charUTF8.p(
        "stats_get_json",

        AutoSize("buf")..size_t("buf_size"),
        nullable..charUTF8.p("buf")
    )

    void(
        "stats_print_out",

        nullable..mi_output_fun("out"),
        nullable..opaque_p("arg")
    )

    void(
        "heap_stats_merge_to_subproc",

        mi_heap_t.p("heap")
    )

    bool(
        "subproc_stats_get_exclusive",

        mi_subproc_id_t("subproc_id"),
        mi_stats_t.p("stats")
    )

    MustBeDisposed..charUTF8.p(
        "stats_as_json",

        mi_stats_t.p("stats"),
        AutoSize("buf")..size_t("buf_size"),
        nullable..charUTF8.p("buf")
    )

    size_t(
        "stats_get_bin_size",

        size_t("bin")
    )

    customMethod("""
    /** Initializes the statistics structure's size and version fields. */
    public static void mi_stats_header_init(mi_stats_t stats) {
        stats.size(mi_stats_t.SIZEOF);
        stats.version(MI_STAT_VERSION);
    }

    /** Clears the statistics structure and initializes its size and version fields. */
    public static void mi_stats_init(mi_stats_t stats) {
        memSet(stats.address(), 0, mi_stats_t.SIZEOF);
        mi_stats_header_init(stats);
    }""")
}
