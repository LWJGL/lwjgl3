/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.hwloc;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class HWLocWindows {

    public static final Binding $ = ffmGenerate(Binding.class, HWLoc.LIBRARY_CONFIG);

    @FFMPrefix("hwloc_")
    public interface Binding {
        int windows_get_nr_processor_groups(@FFMPointer long topology, @FFMCLong @FFMUnsigned long flags);
        int windows_get_processor_group_cpuset(@FFMPointer long topology, @FFMUnsigned int pg_index, @FFMPointer long cpuset, @FFMCLong @FFMUnsigned long flags);
    }

    protected HWLocWindows() {
        throw new UnsupportedOperationException();
    }

    // --- [ hwloc_windows_get_nr_processor_groups ] ---

    /** {@code int hwloc_windows_get_nr_processor_groups(hwloc_topology_t topology, unsigned long flags)} */
    public static int hwloc_windows_get_nr_processor_groups(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned long") long flags) {
        return $.windows_get_nr_processor_groups(topology, flags);
    }

    // --- [ hwloc_windows_get_processor_group_cpuset ] ---

    /** {@code int hwloc_windows_get_processor_group_cpuset(hwloc_topology_t topology, unsigned pg_index, hwloc_cpuset_t cpuset, unsigned long flags)} */
    public static int hwloc_windows_get_processor_group_cpuset(@NativeType("hwloc_topology_t") long topology, @NativeType("unsigned") int pg_index, @NativeType("hwloc_cpuset_t") long cpuset, @NativeType("unsigned long") long flags) {
        return $.windows_get_processor_group_cpuset(topology, pg_index, cpuset, flags);
    }

}