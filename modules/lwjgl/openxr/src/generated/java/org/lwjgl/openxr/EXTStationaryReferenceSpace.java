/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTStationaryReferenceSpace {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetStationaryReferenceSpaceGenerationIdEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMNullable @FFMPointer long getInfo, @FFMPointer long generationIdResult);
    }

    public static final int XR_EXT_stationary_reference_space_SPEC_VERSION = 1;

    public static final String XR_EXT_STATIONARY_REFERENCE_SPACE_EXTENSION_NAME = "XR_EXT_stationary_reference_space";

    public static final int XR_REFERENCE_SPACE_TYPE_STATIONARY_EXT = 1000742000;

    public static final int
        XR_TYPE_STATIONARY_REFERENCE_SPACE_GENERATION_ID_GET_INFO_EXT = 1000742001,
        XR_TYPE_STATIONARY_REFERENCE_SPACE_GENERATION_ID_RESULT_EXT   = 1000742002;

    protected EXTStationaryReferenceSpace() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetStationaryReferenceSpaceGenerationIdEXT ] ---

    /** {@code XrResult xrGetStationaryReferenceSpaceGenerationIdEXT(XrSession session, XrStationaryReferenceSpaceGenerationIdGetInfoEXT const * getInfo, XrStationaryReferenceSpaceGenerationIdResultEXT * generationIdResult)} */
    public static int nxrGetStationaryReferenceSpaceGenerationIdEXT(XrSession session, long getInfo, long generationIdResult) {
        var __functionAddress = session.capabilities().xrGetStationaryReferenceSpaceGenerationIdEXT;
        return $.GetStationaryReferenceSpaceGenerationIdEXT(__functionAddress, session.address(), getInfo, generationIdResult);
    }

    /** {@code XrResult xrGetStationaryReferenceSpaceGenerationIdEXT(XrSession session, XrStationaryReferenceSpaceGenerationIdGetInfoEXT const * getInfo, XrStationaryReferenceSpaceGenerationIdResultEXT * generationIdResult)} */
    public static @NativeType("XrResult") int xrGetStationaryReferenceSpaceGenerationIdEXT(XrSession session, @Nullable @NativeType("XrStationaryReferenceSpaceGenerationIdGetInfoEXT const *") XrStationaryReferenceSpaceGenerationIdGetInfoEXT getInfo, @NativeType("XrStationaryReferenceSpaceGenerationIdResultEXT *") XrStationaryReferenceSpaceGenerationIdResultEXT generationIdResult) {
        return nxrGetStationaryReferenceSpaceGenerationIdEXT(session, memAddressSafe(getInfo), generationIdResult.address());
    }

}