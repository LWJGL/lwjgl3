/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrSoundObstacleMaterialBD} handle.
 *
 * @param address                the native {@code XrSoundObstacleMaterialBD} handle
 * @param spatialAudioRendererBD the {@code XrSpatialAudioRendererBD} from which {@code address} was created
 */
public record XrSoundObstacleMaterialBD(
    long address,
    XrSpatialAudioRendererBD spatialAudioRendererBD
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return spatialAudioRendererBD.capabilities();
    }

}
