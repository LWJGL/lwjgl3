/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.openxr;

import org.lwjgl.system.*;

/** Base interface for OpenXR dispatchable handles. */
interface DispatchableHandle extends Pointer {
    /** Returns the {@link XRCapabilities} instance associated with this dispatchable handle. */
    XRCapabilities capabilities();
}