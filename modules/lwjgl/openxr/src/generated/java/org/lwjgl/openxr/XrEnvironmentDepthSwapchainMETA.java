/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrEnvironmentDepthSwapchainMETA} handle.
 *
 * @param address                      the native {@code XrEnvironmentDepthSwapchainMETA} handle
 * @param environmentDepthProviderMETA the {@code XrEnvironmentDepthProviderMETA} from which {@code address} was created
 */
public record XrEnvironmentDepthSwapchainMETA(
    long address,
    XrEnvironmentDepthProviderMETA environmentDepthProviderMETA
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return environmentDepthProviderMETA.capabilities();
    }

}
