/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrSenseDataSnapshotBD} handle.
 *
 * @param address             the native {@code XrSenseDataSnapshotBD} handle
 * @param senseDataProviderBD the {@code XrSenseDataProviderBD} from which {@code address} was created
 */
public record XrSenseDataSnapshotBD(
    long address,
    XrSenseDataProviderBD senseDataProviderBD
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return senseDataProviderBD.capabilities();
    }

}
