/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTSpatialPersistence {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSpatialPersistenceScopesEXT(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int persistenceScopeCapacityInput, @FFMPointer long persistenceScopeCountOutput, @FFMNullable @FFMPointer long persistenceScopes);
        int CreateSpatialPersistenceContextAsyncEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long future);
        int CreateSpatialPersistenceContextCompleteEXT(MemorySegment __functionAddress, @FFMPointer long session, long future, @FFMPointer long completion);
        int DestroySpatialPersistenceContextEXT(MemorySegment __functionAddress, @FFMPointer long persistenceContext);
    }

    public static final int XR_EXT_spatial_persistence_SPEC_VERSION = 1;

    public static final String XR_EXT_SPATIAL_PERSISTENCE_EXTENSION_NAME = "XR_EXT_spatial_persistence";

    public static final int XR_SPATIAL_COMPONENT_TYPE_PERSISTENCE_EXT = 1000763000;

    public static final int XR_OBJECT_TYPE_SPATIAL_PERSISTENCE_CONTEXT_EXT = 1000763000;

    public static final int XR_ERROR_SPATIAL_PERSISTENCE_SCOPE_UNSUPPORTED_EXT = -1000763001;

    public static final int
        XR_TYPE_SPATIAL_PERSISTENCE_CONTEXT_CREATE_INFO_EXT       = 1000763000,
        XR_TYPE_CREATE_SPATIAL_PERSISTENCE_CONTEXT_COMPLETION_EXT = 1000763001,
        XR_TYPE_SPATIAL_CONTEXT_PERSISTENCE_CONFIG_EXT            = 1000763002,
        XR_TYPE_SPATIAL_DISCOVERY_PERSISTENCE_UUID_FILTER_EXT     = 1000763003,
        XR_TYPE_SPATIAL_COMPONENT_PERSISTENCE_LIST_EXT            = 1000763004;

    public static final int XR_SPATIAL_PERSISTENCE_SCOPE_SYSTEM_MANAGED_EXT = 1;

    public static final int XR_SPATIAL_PERSISTENCE_CONTEXT_RESULT_SUCCESS_EXT = 0;

    public static final int
        XR_SPATIAL_PERSISTENCE_STATE_LOADED_EXT    = 1,
        XR_SPATIAL_PERSISTENCE_STATE_NOT_FOUND_EXT = 2;

    protected EXTSpatialPersistence() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSpatialPersistenceScopesEXT ] ---

    /** {@code XrResult xrEnumerateSpatialPersistenceScopesEXT(XrInstance instance, XrSystemId systemId, uint32_t persistenceScopeCapacityInput, uint32_t * persistenceScopeCountOutput, XrSpatialPersistenceScopeEXT * persistenceScopes)} */
    public static int nxrEnumerateSpatialPersistenceScopesEXT(XrInstance instance, long systemId, int persistenceScopeCapacityInput, long persistenceScopeCountOutput, long persistenceScopes) {
        var __functionAddress = instance.capabilities().xrEnumerateSpatialPersistenceScopesEXT;
        return $.EnumerateSpatialPersistenceScopesEXT(__functionAddress, instance.address(), systemId, persistenceScopeCapacityInput, persistenceScopeCountOutput, persistenceScopes);
    }

    /** {@code XrResult xrEnumerateSpatialPersistenceScopesEXT(XrInstance instance, XrSystemId systemId, uint32_t persistenceScopeCapacityInput, uint32_t * persistenceScopeCountOutput, XrSpatialPersistenceScopeEXT * persistenceScopes)} */
    public static @NativeType("XrResult") int xrEnumerateSpatialPersistenceScopesEXT(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer persistenceScopeCountOutput, @Nullable @NativeType("XrSpatialPersistenceScopeEXT *") IntBuffer persistenceScopes) {
        if (CHECKS) {
            check(persistenceScopeCountOutput, 1);
        }
        return nxrEnumerateSpatialPersistenceScopesEXT(instance, systemId, remainingSafe(persistenceScopes), memAddress(persistenceScopeCountOutput), memAddressSafe(persistenceScopes));
    }

    // --- [ xrCreateSpatialPersistenceContextAsyncEXT ] ---

    /** {@code XrResult xrCreateSpatialPersistenceContextAsyncEXT(XrSession session, XrSpatialPersistenceContextCreateInfoEXT const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateSpatialPersistenceContextAsyncEXT(XrSession session, long createInfo, long future) {
        var __functionAddress = session.capabilities().xrCreateSpatialPersistenceContextAsyncEXT;
        return $.CreateSpatialPersistenceContextAsyncEXT(__functionAddress, session.address(), createInfo, future);
    }

    /** {@code XrResult xrCreateSpatialPersistenceContextAsyncEXT(XrSession session, XrSpatialPersistenceContextCreateInfoEXT const * createInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCreateSpatialPersistenceContextAsyncEXT(XrSession session, @NativeType("XrSpatialPersistenceContextCreateInfoEXT const *") XrSpatialPersistenceContextCreateInfoEXT createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateSpatialPersistenceContextAsyncEXT(session, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateSpatialPersistenceContextCompleteEXT ] ---

    /** {@code XrResult xrCreateSpatialPersistenceContextCompleteEXT(XrSession session, XrFutureEXT future, XrCreateSpatialPersistenceContextCompletionEXT * completion)} */
    public static int nxrCreateSpatialPersistenceContextCompleteEXT(XrSession session, long future, long completion) {
        var __functionAddress = session.capabilities().xrCreateSpatialPersistenceContextCompleteEXT;
        return $.CreateSpatialPersistenceContextCompleteEXT(__functionAddress, session.address(), future, completion);
    }

    /** {@code XrResult xrCreateSpatialPersistenceContextCompleteEXT(XrSession session, XrFutureEXT future, XrCreateSpatialPersistenceContextCompletionEXT * completion)} */
    public static @NativeType("XrResult") int xrCreateSpatialPersistenceContextCompleteEXT(XrSession session, @NativeType("XrFutureEXT") long future, @NativeType("XrCreateSpatialPersistenceContextCompletionEXT *") XrCreateSpatialPersistenceContextCompletionEXT completion) {
        return nxrCreateSpatialPersistenceContextCompleteEXT(session, future, completion.address());
    }

    // --- [ xrDestroySpatialPersistenceContextEXT ] ---

    /** {@code XrResult xrDestroySpatialPersistenceContextEXT(XrSpatialPersistenceContextEXT persistenceContext)} */
    public static @NativeType("XrResult") int xrDestroySpatialPersistenceContextEXT(XrSpatialPersistenceContextEXT persistenceContext) {
        var __functionAddress = persistenceContext.capabilities().xrDestroySpatialPersistenceContextEXT;
        return $.DestroySpatialPersistenceContextEXT(__functionAddress, persistenceContext.address());
    }

}