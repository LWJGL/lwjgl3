/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/** Wraps an {@code XrCameraCaptureSessionBD} handle. */
public class XrCameraCaptureSessionBD extends DispatchableHandle {

    private final XrCameraDeviceBD cameraDeviceBD;

    /**
     * Creates an {@code XrCameraCaptureSessionBD} using the specified native handle and {@code XrCameraDeviceBD}.
     *
     * @param handle         the native {@code XrCameraCaptureSessionBD} handle
     * @param cameraDeviceBD the {@code XrCameraDeviceBD} from which {@code handle} was created
     */
    public XrCameraCaptureSessionBD(long handle, XrCameraDeviceBD cameraDeviceBD) {
        super(handle, cameraDeviceBD.getCapabilities());
        this.cameraDeviceBD = cameraDeviceBD;
    }

    /** Returns the {@code XrCameraDeviceBD} from which this handle was created. */
    public XrCameraDeviceBD getCameraDeviceBD() {
        return cameraDeviceBD;
    }

}
