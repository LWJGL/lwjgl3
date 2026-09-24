/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opencl.templates

import org.lwjgl.generator.*
import opencl.*

val img_mem_properties = "IMGMemProperties".nativeClassCL("img_mem_properties", IMG) {
    longs(
        "MEM_ALLOC_FLAGS_IMG"..0x40D7L
    )

    longs(
        "MEM_ALLOC_RELAX_REQUIREMENTS_IMG".."1L << 0",
        "MEM_ALLOC_GPU_WRITE_COMBINE_IMG".."1L << 1",
        "MEM_ALLOC_GPU_CACHED_IMG".."1L << 2",
        "MEM_ALLOC_CPU_LOCAL_IMG".."1L << 3",
        "MEM_ALLOC_GPU_LOCAL_IMG".."1L << 4",
        "MEM_ALLOC_GPU_PRIVATE_IMG".."1L << 5"
    )

    ints(
        "DEVICE_MEMORY_CAPABILITIES_IMG"..0x40D8
    )
}