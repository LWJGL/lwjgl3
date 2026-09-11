/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrSpatialContextEXT} handle.
 *
 * @param address the native {@code XrSpatialContextEXT} handle
 * @param session the {@code XrSession} from which {@code address} was created
 */
public record XrSpatialContextEXT(
    long address,
    XrSession session
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return session.capabilities();
    }

}
