/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrDebugUtilsMessengerEXT} handle.
 *
 * @param address  the native {@code XrDebugUtilsMessengerEXT} handle
 * @param instance the {@code XrInstance} from which {@code address} was created
 */
public record XrDebugUtilsMessengerEXT(
    long address,
    XrInstance instance
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return instance.capabilities();
    }

}
