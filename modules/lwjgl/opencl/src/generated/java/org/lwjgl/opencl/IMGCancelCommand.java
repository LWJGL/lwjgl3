/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class IMGCancelCommand {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int CancelCommandsIMG(MemorySegment __functionAddress, @FFMNullable @FFMPointer long event_list, long num_events_in_list);
    }

    public static final int CL_CANCELLED_IMG = -1126;

    protected IMGCancelCommand() {
        throw new UnsupportedOperationException();
    }

    // --- [ clCancelCommandsIMG ] ---

    /** {@code cl_int clCancelCommandsIMG(cl_event const * event_list, size_t num_events_in_list)} */
    public static int nclCancelCommandsIMG(long event_list, long num_events_in_list) {
        var __functionAddress = CL.getICD().clCancelCommandsIMG;
        return $.CancelCommandsIMG(__functionAddress, event_list, num_events_in_list);
    }

    /** {@code cl_int clCancelCommandsIMG(cl_event const * event_list, size_t num_events_in_list)} */
    public static @NativeType("cl_int") int clCancelCommandsIMG(@Nullable @NativeType("cl_event const *") PointerBuffer event_list) {
        return nclCancelCommandsIMG(memAddressSafe(event_list), remainingSafe(event_list));
    }

}