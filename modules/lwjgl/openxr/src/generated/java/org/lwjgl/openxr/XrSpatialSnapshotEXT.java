/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrSpatialSnapshotEXT} handle.
 *
 * @param address           the native {@code XrSpatialSnapshotEXT} handle
 * @param spatialContextEXT the {@code XrSpatialContextEXT} from which {@code address} was created
 */
public record XrSpatialSnapshotEXT(
    long address,
    XrSpatialContextEXT spatialContextEXT
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return spatialContextEXT.capabilities();
    }

}
