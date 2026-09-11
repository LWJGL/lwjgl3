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

public class VARJOEnvironmentDepthEstimation {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SetEnvironmentDepthEstimationVARJO(MemorySegment __functionAddress, @FFMPointer long session, @FFMBooleanInt boolean enabled);
    }

    public static final int XR_VARJO_environment_depth_estimation_SPEC_VERSION = 1;

    public static final String XR_VARJO_ENVIRONMENT_DEPTH_ESTIMATION_EXTENSION_NAME = "XR_VARJO_environment_depth_estimation";

    protected VARJOEnvironmentDepthEstimation() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetEnvironmentDepthEstimationVARJO ] ---

    /** {@code XrResult xrSetEnvironmentDepthEstimationVARJO(XrSession session, XrBool32 enabled)} */
    public static @NativeType("XrResult") int xrSetEnvironmentDepthEstimationVARJO(XrSession session, @NativeType("XrBool32") boolean enabled) {
        var __functionAddress = session.capabilities().xrSetEnvironmentDepthEstimationVARJO;
        return $.SetEnvironmentDepthEstimationVARJO(__functionAddress, session.address(), enabled);
    }

}