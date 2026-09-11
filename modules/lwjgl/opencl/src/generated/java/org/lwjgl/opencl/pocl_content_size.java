/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class pocl_content_size {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int SetContentSizeBufferPoCL(MemorySegment __functionAddress, @FFMPointer long buffer, @FFMPointer long content_size_buffer);
    }

    protected pocl_content_size() {
        throw new UnsupportedOperationException();
    }

    // --- [ clSetContentSizeBufferPoCL ] ---

    /** {@code cl_int clSetContentSizeBufferPoCL(cl_mem buffer, cl_mem content_size_buffer)} */
    public static @NativeType("cl_int") int clSetContentSizeBufferPoCL(@NativeType("cl_mem") long buffer, @NativeType("cl_mem") long content_size_buffer) {
        var __functionAddress = CL.getICD().clSetContentSizeBufferPoCL;
        return $.SetContentSizeBufferPoCL(__functionAddress, buffer, content_size_buffer);
    }

}