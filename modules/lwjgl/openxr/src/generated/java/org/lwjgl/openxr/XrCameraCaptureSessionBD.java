/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrCameraCaptureSessionBD} handle.
 *
 * @param address        the native {@code XrCameraCaptureSessionBD} handle
 * @param cameraDeviceBD the {@code XrCameraDeviceBD} from which {@code address} was created
 */
public record XrCameraCaptureSessionBD(
    long address,
    XrCameraDeviceBD cameraDeviceBD
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return cameraDeviceBD.capabilities();
    }

}
