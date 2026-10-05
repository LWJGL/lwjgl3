/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package par.templates

import org.lwjgl.generator.*
import par.*

val par_octasphere = "ParOctasphere".nativeClass(Module.PAR, prefix = "par_octasphere_", binding = PAR_BINDING.delegate("ParShapes.getLibrary()", "ParShapes.LIBRARY_CONFIG")) {

    ints("PAR_OCTASPHERE_MAX_SUBDIVISIONS".."5")

    par_octasphere_uv_mode.values(
        "UV_LATLONG"
    )

    par_octasphere_normals_mode.values(
        "NORMALS_SMOOTH"
    )

    void(
        "get_counts",

        par_octasphere_config.const.p("config"),
        Check(1)..uint32_t.p("num_indices"),
        Check(1)..uint32_t.p("num_vertices")
    )

    void(
        "populate",

        par_octasphere_config.const.p("config"),
        par_octasphere_mesh.p("mesh")
    )
}