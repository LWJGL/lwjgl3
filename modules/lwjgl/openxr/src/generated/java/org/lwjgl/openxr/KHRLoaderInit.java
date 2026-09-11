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

public class KHRLoaderInit {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int InitializeLoaderKHR(MemorySegment __functionAddress, @FFMPointer long loaderInitInfo);
    }

    public static final int XR_KHR_loader_init_SPEC_VERSION = 2;

    public static final String XR_KHR_LOADER_INIT_EXTENSION_NAME = "XR_KHR_loader_init";

    protected KHRLoaderInit() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrInitializeLoaderKHR ] ---

    /** {@code XrResult xrInitializeLoaderKHR(XrLoaderInitInfoBaseHeaderKHR const * loaderInitInfo)} */
    public static int nxrInitializeLoaderKHR(long loaderInitInfo) {
        var __functionAddress = XR.getGlobalCommands().xrInitializeLoaderKHR;
        return $.InitializeLoaderKHR(__functionAddress, loaderInitInfo);
    }

    /** {@code XrResult xrInitializeLoaderKHR(XrLoaderInitInfoBaseHeaderKHR const * loaderInitInfo)} */
    public static @NativeType("XrResult") int xrInitializeLoaderKHR(@NativeType("XrLoaderInitInfoBaseHeaderKHR const *") XrLoaderInitInfoBaseHeaderKHR loaderInitInfo) {
        return nxrInitializeLoaderKHR(loaderInitInfo.address());
    }

}