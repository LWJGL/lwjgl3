/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class VARJOViewOffset {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SetViewOffsetVARJO(MemorySegment __functionAddress, @FFMPointer long session, float offset);
    }

    public static final int XR_VARJO_view_offset_SPEC_VERSION = 1;

    public static final String XR_VARJO_VIEW_OFFSET_EXTENSION_NAME = "XR_VARJO_view_offset";

    protected VARJOViewOffset() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetViewOffsetVARJO ] ---

    /** {@code XrResult xrSetViewOffsetVARJO(XrSession session, float offset)} */
    public static @NativeType("XrResult") int xrSetViewOffsetVARJO(XrSession session, float offset) {
        var __functionAddress = session.capabilities().xrSetViewOffsetVARJO;
        return $.SetViewOffsetVARJO(__functionAddress, session.address(), offset);
    }

}