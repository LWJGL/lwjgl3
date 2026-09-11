/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

public final class IMGMemProperties {

    public static final long CL_MEM_ALLOC_FLAGS_IMG = 0x40D7L;

    public static final long
        CL_MEM_ALLOC_RELAX_REQUIREMENTS_IMG = 1L << 0,
        CL_MEM_ALLOC_GPU_WRITE_COMBINE_IMG  = 1L << 1,
        CL_MEM_ALLOC_GPU_CACHED_IMG         = 1L << 2,
        CL_MEM_ALLOC_CPU_LOCAL_IMG          = 1L << 3,
        CL_MEM_ALLOC_GPU_LOCAL_IMG          = 1L << 4,
        CL_MEM_ALLOC_GPU_PRIVATE_IMG        = 1L << 5;

    public static final int CL_DEVICE_MEMORY_CAPABILITIES_IMG = 0x40D8;

    private IMGMemProperties() {}

}