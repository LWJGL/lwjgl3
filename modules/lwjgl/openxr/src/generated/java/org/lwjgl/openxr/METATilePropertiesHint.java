/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.ffm.FFM.*;

public class METATilePropertiesHint {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SetTilePropertiesHintMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long properties);
    }

    public static final int XR_META_tile_properties_hint_SPEC_VERSION = 1;

    public static final String XR_META_TILE_PROPERTIES_HINT_EXTENSION_NAME = "XR_META_tile_properties_hint";

    public static final int
        XR_TYPE_TILE_PROPERTIES_META      = 1000609000,
        XR_TYPE_TILE_PROPERTIES_HINT_META = 1000609001;

    protected METATilePropertiesHint() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetTilePropertiesHintMETA ] ---

    /** {@code XrResult xrSetTilePropertiesHintMETA(XrSession session, XrTilePropertiesHintMETA const * properties)} */
    public static int nxrSetTilePropertiesHintMETA(XrSession session, long properties) {
        var __functionAddress = session.capabilities().xrSetTilePropertiesHintMETA;
        if (CHECKS) {
            XrTilePropertiesHintMETA.validate(properties);
        }
        return $.SetTilePropertiesHintMETA(__functionAddress, session.address(), properties);
    }

    /** {@code XrResult xrSetTilePropertiesHintMETA(XrSession session, XrTilePropertiesHintMETA const * properties)} */
    public static @NativeType("XrResult") int xrSetTilePropertiesHintMETA(XrSession session, @NativeType("XrTilePropertiesHintMETA const *") XrTilePropertiesHintMETA properties) {
        return nxrSetTilePropertiesHintMETA(session, properties.address());
    }

}