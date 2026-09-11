/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTSpatialEntity {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSpatialCapabilitiesEXT(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int capabilityCapacityInput, @FFMPointer long capabilityCountOutput, @FFMNullable @FFMPointer long capabilities);
        int EnumerateSpatialCapabilityComponentTypesEXT(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int capability, @FFMPointer long capabilityComponents);
        int EnumerateSpatialCapabilityFeaturesEXT(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int capability, @FFMUnsigned int capabilityFeatureCapacityInput, @FFMPointer long capabilityFeatureCountOutput, @FFMNullable @FFMPointer long capabilityFeatures);
        int CreateSpatialContextAsyncEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long future);
        int CreateSpatialContextCompleteEXT(MemorySegment __functionAddress, @FFMPointer long session, long future, @FFMPointer long completion);
        int DestroySpatialContextEXT(MemorySegment __functionAddress, @FFMPointer long spatialContext);
        int CreateSpatialDiscoverySnapshotAsyncEXT(MemorySegment __functionAddress, @FFMPointer long spatialContext, @FFMPointer long createInfo, @FFMPointer long future);
        int CreateSpatialDiscoverySnapshotCompleteEXT(MemorySegment __functionAddress, @FFMPointer long spatialContext, @FFMPointer long createSnapshotCompletionInfo, @FFMPointer long completion);
        int QuerySpatialComponentDataEXT(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMPointer long queryCondition, @FFMPointer long queryResult);
        int DestroySpatialSnapshotEXT(MemorySegment __functionAddress, @FFMPointer long snapshot);
        int CreateSpatialEntityFromIdEXT(MemorySegment __functionAddress, @FFMPointer long spatialContext, @FFMPointer long createInfo, @FFMPointer long spatialEntity);
        int DestroySpatialEntityEXT(MemorySegment __functionAddress, @FFMPointer long spatialEntity);
        int CreateSpatialUpdateSnapshotEXT(MemorySegment __functionAddress, @FFMPointer long spatialContext, @FFMPointer long createInfo, @FFMPointer long snapshot);
        int GetSpatialBufferStringEXT(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMPointer long info, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetSpatialBufferUint8EXT(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMPointer long info, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetSpatialBufferUint16EXT(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMPointer long info, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetSpatialBufferUint32EXT(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMPointer long info, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetSpatialBufferFloatEXT(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMPointer long info, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetSpatialBufferVector2fEXT(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMPointer long info, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetSpatialBufferVector3fEXT(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMPointer long info, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
    }

    public static final int XR_EXT_spatial_entity_SPEC_VERSION = 1;

    public static final String XR_EXT_SPATIAL_ENTITY_EXTENSION_NAME = "XR_EXT_spatial_entity";

    public static final int
        XR_OBJECT_TYPE_SPATIAL_ENTITY_EXT   = 1000740000,
        XR_OBJECT_TYPE_SPATIAL_CONTEXT_EXT  = 1000740001,
        XR_OBJECT_TYPE_SPATIAL_SNAPSHOT_EXT = 1000740002;

    public static final int
        XR_ERROR_SPATIAL_CAPABILITY_UNSUPPORTED_EXT               = -1000740001,
        XR_ERROR_SPATIAL_ENTITY_ID_INVALID_EXT                    = -1000740002,
        XR_ERROR_SPATIAL_BUFFER_ID_INVALID_EXT                    = -1000740003,
        XR_ERROR_SPATIAL_COMPONENT_UNSUPPORTED_FOR_CAPABILITY_EXT = -1000740004,
        XR_ERROR_SPATIAL_CAPABILITY_CONFIGURATION_INVALID_EXT     = -1000740005,
        XR_ERROR_SPATIAL_COMPONENT_NOT_ENABLED_EXT                = -1000740006;

    public static final int
        XR_TYPE_SPATIAL_CAPABILITY_COMPONENT_TYPES_EXT                = 1000740000,
        XR_TYPE_SPATIAL_CONTEXT_CREATE_INFO_EXT                       = 1000740001,
        XR_TYPE_CREATE_SPATIAL_CONTEXT_COMPLETION_EXT                 = 1000740002,
        XR_TYPE_SPATIAL_DISCOVERY_SNAPSHOT_CREATE_INFO_EXT            = 1000740003,
        XR_TYPE_CREATE_SPATIAL_DISCOVERY_SNAPSHOT_COMPLETION_INFO_EXT = 1000740004,
        XR_TYPE_CREATE_SPATIAL_DISCOVERY_SNAPSHOT_COMPLETION_EXT      = 1000740005,
        XR_TYPE_SPATIAL_COMPONENT_DATA_QUERY_CONDITION_EXT            = 1000740006,
        XR_TYPE_SPATIAL_COMPONENT_DATA_QUERY_RESULT_EXT               = 1000740007,
        XR_TYPE_SPATIAL_BUFFER_GET_INFO_EXT                           = 1000740008,
        XR_TYPE_SPATIAL_COMPONENT_BOUNDED_2D_LIST_EXT                 = 1000740009,
        XR_TYPE_SPATIAL_COMPONENT_BOUNDED_3D_LIST_EXT                 = 1000740010,
        XR_TYPE_SPATIAL_COMPONENT_PARENT_LIST_EXT                     = 1000740011,
        XR_TYPE_SPATIAL_COMPONENT_MESH_3D_LIST_EXT                    = 1000740012,
        XR_TYPE_SPATIAL_ENTITY_FROM_ID_CREATE_INFO_EXT                = 1000740013,
        XR_TYPE_SPATIAL_UPDATE_SNAPSHOT_CREATE_INFO_EXT               = 1000740014,
        XR_TYPE_EVENT_DATA_SPATIAL_DISCOVERY_RECOMMENDED_EXT          = 1000740015,
        XR_TYPE_SPATIAL_FILTER_TRACKING_STATE_EXT                     = 1000740016;

    public static final int
        XR_SPATIAL_COMPONENT_TYPE_BOUNDED_2D_EXT = 1,
        XR_SPATIAL_COMPONENT_TYPE_BOUNDED_3D_EXT = 2,
        XR_SPATIAL_COMPONENT_TYPE_PARENT_EXT     = 3,
        XR_SPATIAL_COMPONENT_TYPE_MESH_3D_EXT    = 4;

    public static final int
        XR_SPATIAL_ENTITY_TRACKING_STATE_STOPPED_EXT  = 1,
        XR_SPATIAL_ENTITY_TRACKING_STATE_PAUSED_EXT   = 2,
        XR_SPATIAL_ENTITY_TRACKING_STATE_TRACKING_EXT = 3;

    public static final int
        XR_SPATIAL_BUFFER_TYPE_UNKNOWN_EXT  = 0,
        XR_SPATIAL_BUFFER_TYPE_STRING_EXT   = 1,
        XR_SPATIAL_BUFFER_TYPE_UINT8_EXT    = 2,
        XR_SPATIAL_BUFFER_TYPE_UINT16_EXT   = 3,
        XR_SPATIAL_BUFFER_TYPE_UINT32_EXT   = 4,
        XR_SPATIAL_BUFFER_TYPE_FLOAT_EXT    = 5,
        XR_SPATIAL_BUFFER_TYPE_VECTOR2F_EXT = 6,
        XR_SPATIAL_BUFFER_TYPE_VECTOR3F_EXT = 7;

    protected EXTSpatialEntity() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSpatialCapabilitiesEXT ] ---

    /** {@code XrResult xrEnumerateSpatialCapabilitiesEXT(XrInstance instance, XrSystemId systemId, uint32_t capabilityCapacityInput, uint32_t * capabilityCountOutput, XrSpatialCapabilityEXT * capabilities)} */
    public static int nxrEnumerateSpatialCapabilitiesEXT(XrInstance instance, long systemId, int capabilityCapacityInput, long capabilityCountOutput, long capabilities) {
        var __functionAddress = instance.capabilities().xrEnumerateSpatialCapabilitiesEXT;
        return $.EnumerateSpatialCapabilitiesEXT(__functionAddress, instance.address(), systemId, capabilityCapacityInput, capabilityCountOutput, capabilities);
    }

    /** {@code XrResult xrEnumerateSpatialCapabilitiesEXT(XrInstance instance, XrSystemId systemId, uint32_t capabilityCapacityInput, uint32_t * capabilityCountOutput, XrSpatialCapabilityEXT * capabilities)} */
    public static @NativeType("XrResult") int xrEnumerateSpatialCapabilitiesEXT(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer capabilityCountOutput, @Nullable @NativeType("XrSpatialCapabilityEXT *") IntBuffer capabilities) {
        if (CHECKS) {
            check(capabilityCountOutput, 1);
        }
        return nxrEnumerateSpatialCapabilitiesEXT(instance, systemId, remainingSafe(capabilities), memAddress(capabilityCountOutput), memAddressSafe(capabilities));
    }

    // --- [ xrEnumerateSpatialCapabilityComponentTypesEXT ] ---

    /** {@code XrResult xrEnumerateSpatialCapabilityComponentTypesEXT(XrInstance instance, XrSystemId systemId, XrSpatialCapabilityEXT capability, XrSpatialCapabilityComponentTypesEXT * capabilityComponents)} */
    public static int nxrEnumerateSpatialCapabilityComponentTypesEXT(XrInstance instance, long systemId, int capability, long capabilityComponents) {
        var __functionAddress = instance.capabilities().xrEnumerateSpatialCapabilityComponentTypesEXT;
        return $.EnumerateSpatialCapabilityComponentTypesEXT(__functionAddress, instance.address(), systemId, capability, capabilityComponents);
    }

    /** {@code XrResult xrEnumerateSpatialCapabilityComponentTypesEXT(XrInstance instance, XrSystemId systemId, XrSpatialCapabilityEXT capability, XrSpatialCapabilityComponentTypesEXT * capabilityComponents)} */
    public static @NativeType("XrResult") int xrEnumerateSpatialCapabilityComponentTypesEXT(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("XrSpatialCapabilityEXT") int capability, @NativeType("XrSpatialCapabilityComponentTypesEXT *") XrSpatialCapabilityComponentTypesEXT capabilityComponents) {
        return nxrEnumerateSpatialCapabilityComponentTypesEXT(instance, systemId, capability, capabilityComponents.address());
    }

    // --- [ xrEnumerateSpatialCapabilityFeaturesEXT ] ---

    /** {@code XrResult xrEnumerateSpatialCapabilityFeaturesEXT(XrInstance instance, XrSystemId systemId, XrSpatialCapabilityEXT capability, uint32_t capabilityFeatureCapacityInput, uint32_t * capabilityFeatureCountOutput, XrSpatialCapabilityFeatureEXT * capabilityFeatures)} */
    public static int nxrEnumerateSpatialCapabilityFeaturesEXT(XrInstance instance, long systemId, int capability, int capabilityFeatureCapacityInput, long capabilityFeatureCountOutput, long capabilityFeatures) {
        var __functionAddress = instance.capabilities().xrEnumerateSpatialCapabilityFeaturesEXT;
        return $.EnumerateSpatialCapabilityFeaturesEXT(__functionAddress, instance.address(), systemId, capability, capabilityFeatureCapacityInput, capabilityFeatureCountOutput, capabilityFeatures);
    }

    /** {@code XrResult xrEnumerateSpatialCapabilityFeaturesEXT(XrInstance instance, XrSystemId systemId, XrSpatialCapabilityEXT capability, uint32_t capabilityFeatureCapacityInput, uint32_t * capabilityFeatureCountOutput, XrSpatialCapabilityFeatureEXT * capabilityFeatures)} */
    public static @NativeType("XrResult") int xrEnumerateSpatialCapabilityFeaturesEXT(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("XrSpatialCapabilityEXT") int capability, @NativeType("uint32_t *") IntBuffer capabilityFeatureCountOutput, @Nullable @NativeType("XrSpatialCapabilityFeatureEXT *") IntBuffer capabilityFeatures) {
        if (CHECKS) {
            check(capabilityFeatureCountOutput, 1);
        }
        return nxrEnumerateSpatialCapabilityFeaturesEXT(instance, systemId, capability, remainingSafe(capabilityFeatures), memAddress(capabilityFeatureCountOutput), memAddressSafe(capabilityFeatures));
    }

    // --- [ xrCreateSpatialContextAsyncEXT ] ---

    /** {@code XrResult xrCreateSpatialContextAsyncEXT(XrSession session, XrSpatialContextCreateInfoEXT const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateSpatialContextAsyncEXT(XrSession session, long createInfo, long future) {
        var __functionAddress = session.capabilities().xrCreateSpatialContextAsyncEXT;
        if (CHECKS) {
            XrSpatialContextCreateInfoEXT.validate(createInfo);
        }
        return $.CreateSpatialContextAsyncEXT(__functionAddress, session.address(), createInfo, future);
    }

    /** {@code XrResult xrCreateSpatialContextAsyncEXT(XrSession session, XrSpatialContextCreateInfoEXT const * createInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCreateSpatialContextAsyncEXT(XrSession session, @NativeType("XrSpatialContextCreateInfoEXT const *") XrSpatialContextCreateInfoEXT createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateSpatialContextAsyncEXT(session, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateSpatialContextCompleteEXT ] ---

    /** {@code XrResult xrCreateSpatialContextCompleteEXT(XrSession session, XrFutureEXT future, XrCreateSpatialContextCompletionEXT * completion)} */
    public static int nxrCreateSpatialContextCompleteEXT(XrSession session, long future, long completion) {
        var __functionAddress = session.capabilities().xrCreateSpatialContextCompleteEXT;
        return $.CreateSpatialContextCompleteEXT(__functionAddress, session.address(), future, completion);
    }

    /** {@code XrResult xrCreateSpatialContextCompleteEXT(XrSession session, XrFutureEXT future, XrCreateSpatialContextCompletionEXT * completion)} */
    public static @NativeType("XrResult") int xrCreateSpatialContextCompleteEXT(XrSession session, @NativeType("XrFutureEXT") long future, @NativeType("XrCreateSpatialContextCompletionEXT *") XrCreateSpatialContextCompletionEXT completion) {
        return nxrCreateSpatialContextCompleteEXT(session, future, completion.address());
    }

    // --- [ xrDestroySpatialContextEXT ] ---

    /** {@code XrResult xrDestroySpatialContextEXT(XrSpatialContextEXT spatialContext)} */
    public static @NativeType("XrResult") int xrDestroySpatialContextEXT(XrSpatialContextEXT spatialContext) {
        var __functionAddress = spatialContext.capabilities().xrDestroySpatialContextEXT;
        return $.DestroySpatialContextEXT(__functionAddress, spatialContext.address());
    }

    // --- [ xrCreateSpatialDiscoverySnapshotAsyncEXT ] ---

    /** {@code XrResult xrCreateSpatialDiscoverySnapshotAsyncEXT(XrSpatialContextEXT spatialContext, XrSpatialDiscoverySnapshotCreateInfoEXT const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateSpatialDiscoverySnapshotAsyncEXT(XrSpatialContextEXT spatialContext, long createInfo, long future) {
        var __functionAddress = spatialContext.capabilities().xrCreateSpatialDiscoverySnapshotAsyncEXT;
        return $.CreateSpatialDiscoverySnapshotAsyncEXT(__functionAddress, spatialContext.address(), createInfo, future);
    }

    /** {@code XrResult xrCreateSpatialDiscoverySnapshotAsyncEXT(XrSpatialContextEXT spatialContext, XrSpatialDiscoverySnapshotCreateInfoEXT const * createInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCreateSpatialDiscoverySnapshotAsyncEXT(XrSpatialContextEXT spatialContext, @NativeType("XrSpatialDiscoverySnapshotCreateInfoEXT const *") XrSpatialDiscoverySnapshotCreateInfoEXT createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateSpatialDiscoverySnapshotAsyncEXT(spatialContext, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateSpatialDiscoverySnapshotCompleteEXT ] ---

    /** {@code XrResult xrCreateSpatialDiscoverySnapshotCompleteEXT(XrSpatialContextEXT spatialContext, XrCreateSpatialDiscoverySnapshotCompletionInfoEXT const * createSnapshotCompletionInfo, XrCreateSpatialDiscoverySnapshotCompletionEXT * completion)} */
    public static int nxrCreateSpatialDiscoverySnapshotCompleteEXT(XrSpatialContextEXT spatialContext, long createSnapshotCompletionInfo, long completion) {
        var __functionAddress = spatialContext.capabilities().xrCreateSpatialDiscoverySnapshotCompleteEXT;
        if (CHECKS) {
            XrCreateSpatialDiscoverySnapshotCompletionInfoEXT.validate(createSnapshotCompletionInfo);
        }
        return $.CreateSpatialDiscoverySnapshotCompleteEXT(__functionAddress, spatialContext.address(), createSnapshotCompletionInfo, completion);
    }

    /** {@code XrResult xrCreateSpatialDiscoverySnapshotCompleteEXT(XrSpatialContextEXT spatialContext, XrCreateSpatialDiscoverySnapshotCompletionInfoEXT const * createSnapshotCompletionInfo, XrCreateSpatialDiscoverySnapshotCompletionEXT * completion)} */
    public static @NativeType("XrResult") int xrCreateSpatialDiscoverySnapshotCompleteEXT(XrSpatialContextEXT spatialContext, @NativeType("XrCreateSpatialDiscoverySnapshotCompletionInfoEXT const *") XrCreateSpatialDiscoverySnapshotCompletionInfoEXT createSnapshotCompletionInfo, @NativeType("XrCreateSpatialDiscoverySnapshotCompletionEXT *") XrCreateSpatialDiscoverySnapshotCompletionEXT completion) {
        return nxrCreateSpatialDiscoverySnapshotCompleteEXT(spatialContext, createSnapshotCompletionInfo.address(), completion.address());
    }

    // --- [ xrQuerySpatialComponentDataEXT ] ---

    /** {@code XrResult xrQuerySpatialComponentDataEXT(XrSpatialSnapshotEXT snapshot, XrSpatialComponentDataQueryConditionEXT const * queryCondition, XrSpatialComponentDataQueryResultEXT * queryResult)} */
    public static int nxrQuerySpatialComponentDataEXT(XrSpatialSnapshotEXT snapshot, long queryCondition, long queryResult) {
        var __functionAddress = snapshot.capabilities().xrQuerySpatialComponentDataEXT;
        return $.QuerySpatialComponentDataEXT(__functionAddress, snapshot.address(), queryCondition, queryResult);
    }

    /** {@code XrResult xrQuerySpatialComponentDataEXT(XrSpatialSnapshotEXT snapshot, XrSpatialComponentDataQueryConditionEXT const * queryCondition, XrSpatialComponentDataQueryResultEXT * queryResult)} */
    public static @NativeType("XrResult") int xrQuerySpatialComponentDataEXT(XrSpatialSnapshotEXT snapshot, @NativeType("XrSpatialComponentDataQueryConditionEXT const *") XrSpatialComponentDataQueryConditionEXT queryCondition, @NativeType("XrSpatialComponentDataQueryResultEXT *") XrSpatialComponentDataQueryResultEXT queryResult) {
        return nxrQuerySpatialComponentDataEXT(snapshot, queryCondition.address(), queryResult.address());
    }

    // --- [ xrDestroySpatialSnapshotEXT ] ---

    /** {@code XrResult xrDestroySpatialSnapshotEXT(XrSpatialSnapshotEXT snapshot)} */
    public static @NativeType("XrResult") int xrDestroySpatialSnapshotEXT(XrSpatialSnapshotEXT snapshot) {
        var __functionAddress = snapshot.capabilities().xrDestroySpatialSnapshotEXT;
        return $.DestroySpatialSnapshotEXT(__functionAddress, snapshot.address());
    }

    // --- [ xrCreateSpatialEntityFromIdEXT ] ---

    /** {@code XrResult xrCreateSpatialEntityFromIdEXT(XrSpatialContextEXT spatialContext, XrSpatialEntityFromIdCreateInfoEXT const * createInfo, XrSpatialEntityEXT * spatialEntity)} */
    public static int nxrCreateSpatialEntityFromIdEXT(XrSpatialContextEXT spatialContext, long createInfo, long spatialEntity) {
        var __functionAddress = spatialContext.capabilities().xrCreateSpatialEntityFromIdEXT;
        return $.CreateSpatialEntityFromIdEXT(__functionAddress, spatialContext.address(), createInfo, spatialEntity);
    }

    /** {@code XrResult xrCreateSpatialEntityFromIdEXT(XrSpatialContextEXT spatialContext, XrSpatialEntityFromIdCreateInfoEXT const * createInfo, XrSpatialEntityEXT * spatialEntity)} */
    public static @NativeType("XrResult") int xrCreateSpatialEntityFromIdEXT(XrSpatialContextEXT spatialContext, @NativeType("XrSpatialEntityFromIdCreateInfoEXT const *") XrSpatialEntityFromIdCreateInfoEXT createInfo, @NativeType("XrSpatialEntityEXT *") PointerBuffer spatialEntity) {
        if (CHECKS) {
            check(spatialEntity, 1);
        }
        return nxrCreateSpatialEntityFromIdEXT(spatialContext, createInfo.address(), memAddress(spatialEntity));
    }

    // --- [ xrDestroySpatialEntityEXT ] ---

    /** {@code XrResult xrDestroySpatialEntityEXT(XrSpatialEntityEXT spatialEntity)} */
    public static @NativeType("XrResult") int xrDestroySpatialEntityEXT(XrSpatialEntityEXT spatialEntity) {
        var __functionAddress = spatialEntity.capabilities().xrDestroySpatialEntityEXT;
        return $.DestroySpatialEntityEXT(__functionAddress, spatialEntity.address());
    }

    // --- [ xrCreateSpatialUpdateSnapshotEXT ] ---

    /** {@code XrResult xrCreateSpatialUpdateSnapshotEXT(XrSpatialContextEXT spatialContext, XrSpatialUpdateSnapshotCreateInfoEXT const * createInfo, XrSpatialSnapshotEXT * snapshot)} */
    public static int nxrCreateSpatialUpdateSnapshotEXT(XrSpatialContextEXT spatialContext, long createInfo, long snapshot) {
        var __functionAddress = spatialContext.capabilities().xrCreateSpatialUpdateSnapshotEXT;
        if (CHECKS) {
            XrSpatialUpdateSnapshotCreateInfoEXT.validate(createInfo);
        }
        return $.CreateSpatialUpdateSnapshotEXT(__functionAddress, spatialContext.address(), createInfo, snapshot);
    }

    /** {@code XrResult xrCreateSpatialUpdateSnapshotEXT(XrSpatialContextEXT spatialContext, XrSpatialUpdateSnapshotCreateInfoEXT const * createInfo, XrSpatialSnapshotEXT * snapshot)} */
    public static @NativeType("XrResult") int xrCreateSpatialUpdateSnapshotEXT(XrSpatialContextEXT spatialContext, @NativeType("XrSpatialUpdateSnapshotCreateInfoEXT const *") XrSpatialUpdateSnapshotCreateInfoEXT createInfo, @NativeType("XrSpatialSnapshotEXT *") PointerBuffer snapshot) {
        if (CHECKS) {
            check(snapshot, 1);
        }
        return nxrCreateSpatialUpdateSnapshotEXT(spatialContext, createInfo.address(), memAddress(snapshot));
    }

    // --- [ xrGetSpatialBufferStringEXT ] ---

    /** {@code XrResult xrGetSpatialBufferStringEXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static int nxrGetSpatialBufferStringEXT(XrSpatialSnapshotEXT snapshot, long info, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = snapshot.capabilities().xrGetSpatialBufferStringEXT;
        return $.GetSpatialBufferStringEXT(__functionAddress, snapshot.address(), info, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetSpatialBufferStringEXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static @NativeType("XrResult") int xrGetSpatialBufferStringEXT(XrSpatialSnapshotEXT snapshot, @NativeType("XrSpatialBufferGetInfoEXT const *") XrSpatialBufferGetInfoEXT info, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("char *") ByteBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetSpatialBufferStringEXT(snapshot, info.address(), remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetSpatialBufferUint8EXT ] ---

    /** {@code XrResult xrGetSpatialBufferUint8EXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint8_t * buffer)} */
    public static int nxrGetSpatialBufferUint8EXT(XrSpatialSnapshotEXT snapshot, long info, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = snapshot.capabilities().xrGetSpatialBufferUint8EXT;
        return $.GetSpatialBufferUint8EXT(__functionAddress, snapshot.address(), info, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetSpatialBufferUint8EXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint8_t * buffer)} */
    public static @NativeType("XrResult") int xrGetSpatialBufferUint8EXT(XrSpatialSnapshotEXT snapshot, @NativeType("XrSpatialBufferGetInfoEXT const *") XrSpatialBufferGetInfoEXT info, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("uint8_t *") ByteBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetSpatialBufferUint8EXT(snapshot, info.address(), remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetSpatialBufferUint16EXT ] ---

    /** {@code XrResult xrGetSpatialBufferUint16EXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint16_t * buffer)} */
    public static int nxrGetSpatialBufferUint16EXT(XrSpatialSnapshotEXT snapshot, long info, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = snapshot.capabilities().xrGetSpatialBufferUint16EXT;
        return $.GetSpatialBufferUint16EXT(__functionAddress, snapshot.address(), info, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetSpatialBufferUint16EXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint16_t * buffer)} */
    public static @NativeType("XrResult") int xrGetSpatialBufferUint16EXT(XrSpatialSnapshotEXT snapshot, @NativeType("XrSpatialBufferGetInfoEXT const *") XrSpatialBufferGetInfoEXT info, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("uint16_t *") ShortBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetSpatialBufferUint16EXT(snapshot, info.address(), remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetSpatialBufferUint32EXT ] ---

    /** {@code XrResult xrGetSpatialBufferUint32EXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint32_t * buffer)} */
    public static int nxrGetSpatialBufferUint32EXT(XrSpatialSnapshotEXT snapshot, long info, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = snapshot.capabilities().xrGetSpatialBufferUint32EXT;
        return $.GetSpatialBufferUint32EXT(__functionAddress, snapshot.address(), info, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetSpatialBufferUint32EXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint32_t * buffer)} */
    public static @NativeType("XrResult") int xrGetSpatialBufferUint32EXT(XrSpatialSnapshotEXT snapshot, @NativeType("XrSpatialBufferGetInfoEXT const *") XrSpatialBufferGetInfoEXT info, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("uint32_t *") IntBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetSpatialBufferUint32EXT(snapshot, info.address(), remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetSpatialBufferFloatEXT ] ---

    /** {@code XrResult xrGetSpatialBufferFloatEXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, float * buffer)} */
    public static int nxrGetSpatialBufferFloatEXT(XrSpatialSnapshotEXT snapshot, long info, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = snapshot.capabilities().xrGetSpatialBufferFloatEXT;
        return $.GetSpatialBufferFloatEXT(__functionAddress, snapshot.address(), info, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetSpatialBufferFloatEXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, float * buffer)} */
    public static @NativeType("XrResult") int xrGetSpatialBufferFloatEXT(XrSpatialSnapshotEXT snapshot, @NativeType("XrSpatialBufferGetInfoEXT const *") XrSpatialBufferGetInfoEXT info, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("float *") FloatBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetSpatialBufferFloatEXT(snapshot, info.address(), remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetSpatialBufferVector2fEXT ] ---

    /** {@code XrResult xrGetSpatialBufferVector2fEXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, XrVector2f * buffer)} */
    public static int nxrGetSpatialBufferVector2fEXT(XrSpatialSnapshotEXT snapshot, long info, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = snapshot.capabilities().xrGetSpatialBufferVector2fEXT;
        return $.GetSpatialBufferVector2fEXT(__functionAddress, snapshot.address(), info, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetSpatialBufferVector2fEXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, XrVector2f * buffer)} */
    public static @NativeType("XrResult") int xrGetSpatialBufferVector2fEXT(XrSpatialSnapshotEXT snapshot, @NativeType("XrSpatialBufferGetInfoEXT const *") XrSpatialBufferGetInfoEXT info, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @NativeType("XrVector2f *") XrVector2f.@Nullable Buffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetSpatialBufferVector2fEXT(snapshot, info.address(), remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetSpatialBufferVector3fEXT ] ---

    /** {@code XrResult xrGetSpatialBufferVector3fEXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, XrVector3f * buffer)} */
    public static int nxrGetSpatialBufferVector3fEXT(XrSpatialSnapshotEXT snapshot, long info, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = snapshot.capabilities().xrGetSpatialBufferVector3fEXT;
        return $.GetSpatialBufferVector3fEXT(__functionAddress, snapshot.address(), info, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetSpatialBufferVector3fEXT(XrSpatialSnapshotEXT snapshot, XrSpatialBufferGetInfoEXT const * info, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, XrVector3f * buffer)} */
    public static @NativeType("XrResult") int xrGetSpatialBufferVector3fEXT(XrSpatialSnapshotEXT snapshot, @NativeType("XrSpatialBufferGetInfoEXT const *") XrSpatialBufferGetInfoEXT info, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @NativeType("XrVector3f *") XrVector3f.@Nullable Buffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetSpatialBufferVector3fEXT(snapshot, info.address(), remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

}