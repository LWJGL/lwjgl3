/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

/**
 * Wraps an {@code XrAction} handle.
 *
 * @param address   the native {@code XrAction} handle
 * @param actionSet the {@code XrActionSet} from which {@code address} was created
 */
public record XrAction(
    long address,
    XrActionSet actionSet
) implements DispatchableHandle {

    @Override
    public XRCapabilities capabilities() {
        return actionSet.capabilities();
    }

}
