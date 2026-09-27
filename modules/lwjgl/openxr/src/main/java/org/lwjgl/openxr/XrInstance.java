/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.openxr;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;

import static org.lwjgl.openxr.XR10.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Wraps an {@code XrInstance} handle. */
public class XrInstance extends DispatchableHandle {

    public static final Binding BINDING = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {

        int GetInstanceProcAddr(MemorySegment functionAddress, @FFMNullable @FFMPointer long instance, @FFMNullable @FFMPointer long name, @FFMNullable @FFMPointer long function);
    }

    /**
     * Creates an {@code XrInstance} instance for the specified native handle.
     *
     * @param handle the native {@code XrInstance} handle
     * @param ci     the {@link XrInstanceCreateInfo} structured used to create the handle.
     */
    public XrInstance(long handle, XrInstanceCreateInfo ci) {
        super(handle, getInstanceCapabilities(handle, ci));
    }

    private static XRCapabilities getInstanceCapabilities(long handle, XrInstanceCreateInfo ci) {
        var appInfo = ci.applicationInfo();

        var apiVersion = appInfo.apiVersion() != 0
            ? appInfo.apiVersion()
            : XR_MAKE_VERSION(1, 0, 0);

        return new XRCapabilities(functionName -> {
            try (var stack = stackPush()) {
                var pp = stack.mallocPointer(1);

                var result = BINDING.GetInstanceProcAddr(XR.getGlobalCommands().xrGetInstanceProcAddr, handle, memAddress(functionName), pp.address());
                if (result != XR_SUCCESS && Checks.DEBUG_FUNCTIONS) {
                    apiLogMissing("XR", functionName);
                }

                return pp.get(0);
            }
        }, apiVersion, XR.getEnabledExtensionSet(apiVersion, ci.enabledExtensionNames()));
    }

}