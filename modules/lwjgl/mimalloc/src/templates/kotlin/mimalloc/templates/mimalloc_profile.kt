/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package mimalloc.templates

import org.lwjgl.generator.*
import mimalloc.*

val mimalloc_profile = "mimalloc_profile".nativeClass(Module.MIMALLOC, prefix = "mi", prefixMethod = "mi_", binding = MIMALLOC_BINDING_DELEGATE) {
    ints(
        "MI_PROFILE_SAMPLE_DATA_MAX_SIZE".."1024"
    ).noPrefix()

    bool(
        "heap_profile",

        mi_heap_t.p("heap"),
        nullable..mi_profiler_t.p("profiler")
    )

    void(
        "heap_profile_disable",

        mi_heap_t.p("heap")
    )

    bool(
        "subproc_profile",

        mi_subproc_id_t("subproc_id"),
        nullable..mi_profiler_t.p("profiler")
    )

    bool(
        "profile",

        nullable..mi_profiler_t.p("profiler")
    )

    bool(
        "profiler_start",

        mi_profiler_t.p("profiler")
    )

    bool(
        "profiler_stop",

        mi_profiler_t.p("profiler")
    )

    void(
        "profiler_snapshot",

        mi_profiler_t.p("profiler")
    )

    mi_profiler_t.p(
        "pprof_profiler_new",

        size_t("initial_threshold"),
        nullable..charUTF8.const.p("base_file_name"),
        size_t("alloc_interval_size"),
        size_t("inuse_interval_size"),
        size_t("time_interval_secs")
    )

    void(
        "pprof_profiler_delete",

        nullable..mi_profiler_t.p("profiler")
    )
}
