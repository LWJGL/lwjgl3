/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.hwloc;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class HWLocShMem {

    public static final Binding $ = ffmGenerate(Binding.class, HWLoc.LIBRARY_CONFIG);

    @FFMPrefix("hwloc_")
    public interface Binding {
        int shmem_topology_get_length(@FFMPointer long topology, @FFMPointer long lengthp, @FFMCLong @FFMUnsigned long flags);
        int shmem_topology_write(@FFMPointer long topology, int fd, long fileoffset, @FFMPointer long mmap_address, long length, @FFMCLong @FFMUnsigned long flags);
        int shmem_topology_adopt(@FFMPointer long topologyp, int fd, long fileoffset, @FFMPointer long mmap_address, long length, @FFMCLong @FFMUnsigned long flags);
    }

    protected HWLocShMem() {
        throw new UnsupportedOperationException();
    }

    // --- [ hwloc_shmem_topology_get_length ] ---

    /** {@code int hwloc_shmem_topology_get_length(hwloc_topology_t topology, size_t * lengthp, unsigned long flags)} */
    public static int hwloc_shmem_topology_get_length(@NativeType("hwloc_topology_t") long topology, @NativeType("size_t *") PointerBuffer lengthp, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            check(lengthp, 1);
        }
        return $.shmem_topology_get_length(topology, memAddress(lengthp), flags);
    }

    // --- [ hwloc_shmem_topology_write ] ---

    /** {@code int hwloc_shmem_topology_write(hwloc_topology_t topology, int fd, hwloc_uint64_t fileoffset, void * mmap_address, size_t length, unsigned long flags)} */
    public static int hwloc_shmem_topology_write(@NativeType("hwloc_topology_t") long topology, int fd, @NativeType("hwloc_uint64_t") long fileoffset, @NativeType("void *") ByteBuffer mmap_address, @NativeType("unsigned long") long flags) {
        return $.shmem_topology_write(topology, fd, fileoffset, memAddress(mmap_address), (long)mmap_address.remaining(), flags);
    }

    // --- [ hwloc_shmem_topology_adopt ] ---

    /** {@code int hwloc_shmem_topology_adopt(hwloc_topology_t * topologyp, int fd, hwloc_uint64_t fileoffset, void * mmap_address, size_t length, unsigned long flags)} */
    public static int hwloc_shmem_topology_adopt(@NativeType("hwloc_topology_t *") PointerBuffer topologyp, int fd, @NativeType("hwloc_uint64_t") long fileoffset, @NativeType("void *") ByteBuffer mmap_address, @NativeType("unsigned long") long flags) {
        if (CHECKS) {
            check(topologyp, 1);
        }
        return $.shmem_topology_adopt(memAddress(topologyp), fd, fileoffset, memAddress(mmap_address), (long)mmap_address.remaining(), flags);
    }

}