/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrSoundObjectBD} handle.
 *
 * @param address                the native {@code XrSoundObjectBD} handle
 * @param spatialAudioRendererBD the {@code XrSpatialAudioRendererBD} from which {@code address} was created
 */
public record XrSoundObjectBD(
    long address,
    XrSpatialAudioRendererBD spatialAudioRendererBD
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return spatialAudioRendererBD.capabilities();
    }

}
