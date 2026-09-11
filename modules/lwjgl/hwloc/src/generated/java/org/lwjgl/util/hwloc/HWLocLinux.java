/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.hwloc;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class HWLocLinux {

    public static final Binding $ = ffmGenerate(Binding.class, HWLoc.LIBRARY_CONFIG);

    @FFMPrefix("hwloc_")
    public interface Binding {
        int linux_set_tid_cpubind(@FFMPointer long topology, @FFMUnsigned int tid, @FFMPointer long set);
        int linux_get_tid_cpubind(@FFMPointer long topology, @FFMUnsigned int tid, @FFMPointer long set);
        int linux_get_tid_last_cpu_location(@FFMPointer long topology, @FFMUnsigned int tid, @FFMPointer long set);
        int linux_read_path_as_cpumask(@FFMPointer long path, @FFMPointer long set);
    }

    protected HWLocLinux() {
        throw new UnsupportedOperationException();
    }

    // --- [ hwloc_linux_set_tid_cpubind ] ---

    /** {@code int hwloc_linux_set_tid_cpubind(hwloc_topology_t topology, pid_t tid, hwloc_const_cpuset_t set)} */
    public static int hwloc_linux_set_tid_cpubind(@NativeType("hwloc_topology_t") long topology, @NativeType("pid_t") int tid, @NativeType("hwloc_const_cpuset_t") long set) {
        return $.linux_set_tid_cpubind(topology, tid, set);
    }

    // --- [ hwloc_linux_get_tid_cpubind ] ---

    /** {@code int hwloc_linux_get_tid_cpubind(hwloc_topology_t topology, pid_t tid, hwloc_cpuset_t set)} */
    public static int hwloc_linux_get_tid_cpubind(@NativeType("hwloc_topology_t") long topology, @NativeType("pid_t") int tid, @NativeType("hwloc_cpuset_t") long set) {
        return $.linux_get_tid_cpubind(topology, tid, set);
    }

    // --- [ hwloc_linux_get_tid_last_cpu_location ] ---

    /** {@code int hwloc_linux_get_tid_last_cpu_location(hwloc_topology_t topology, pid_t tid, hwloc_bitmap_t set)} */
    public static int hwloc_linux_get_tid_last_cpu_location(@NativeType("hwloc_topology_t") long topology, @NativeType("pid_t") int tid, @NativeType("hwloc_bitmap_t") long set) {
        return $.linux_get_tid_last_cpu_location(topology, tid, set);
    }

    // --- [ hwloc_linux_read_path_as_cpumask ] ---

    /** {@code int hwloc_linux_read_path_as_cpumask(char const * path, hwloc_bitmap_t set)} */
    public static int hwloc_linux_read_path_as_cpumask(@NativeType("char const *") ByteBuffer path, @NativeType("hwloc_bitmap_t") long set) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.linux_read_path_as_cpumask(memAddress(path), set);
    }

    /** {@code int hwloc_linux_read_path_as_cpumask(char const * path, hwloc_bitmap_t set)} */
    public static int hwloc_linux_read_path_as_cpumask(@NativeType("char const *") CharSequence path, @NativeType("hwloc_bitmap_t") long set) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.linux_read_path_as_cpumask(pathEncoded, set);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}