/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrSpatialImageTrackingDatabaseEXT} handle.
 *
 * @param address the native {@code XrSpatialImageTrackingDatabaseEXT} handle
 * @param session the {@code XrSession} from which {@code address} was created
 */
public record XrSpatialImageTrackingDatabaseEXT(
    long address,
    XrSession session
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return session.capabilities();
    }

}
