/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrSceneMeshSnapshotANDROID} handle.
 *
 * @param address                    the native {@code XrSceneMeshSnapshotANDROID} handle
 * @param sceneMeshingTrackerANDROID the {@code XrSceneMeshingTrackerANDROID} from which {@code address} was created
 */
public record XrSceneMeshSnapshotANDROID(
    long address,
    XrSceneMeshingTrackerANDROID sceneMeshingTrackerANDROID
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return sceneMeshingTrackerANDROID.capabilities();
    }

}
