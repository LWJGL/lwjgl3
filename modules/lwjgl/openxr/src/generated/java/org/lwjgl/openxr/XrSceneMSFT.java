/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrSceneMSFT} handle.
 *
 * @param address           the native {@code XrSceneMSFT} handle
 * @param sceneObserverMSFT the {@code XrSceneObserverMSFT} from which {@code address} was created
 */
public record XrSceneMSFT(
    long address,
    XrSceneObserverMSFT sceneObserverMSFT
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return sceneObserverMSFT.capabilities();
    }

}
