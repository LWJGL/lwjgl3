/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrPassthroughColorLutMETA} handle.
 *
 * @param address       the native {@code XrPassthroughColorLutMETA} handle
 * @param passthroughFB the {@code XrPassthroughFB} from which {@code address} was created
 */
public record XrPassthroughColorLutMETA(
    long address,
    XrPassthroughFB passthroughFB
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return passthroughFB.capabilities();
    }

}
