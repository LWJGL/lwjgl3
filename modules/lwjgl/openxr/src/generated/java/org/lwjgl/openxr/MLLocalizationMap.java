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

public class MLLocalizationMap {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnableLocalizationEventsML(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info);
        int QueryLocalizationMapsML(MemorySegment __functionAddress, @FFMPointer long session, @FFMNullable @FFMPointer long queryInfo, @FFMUnsigned int mapCapacityInput, @FFMPointer long mapCountOutput, @FFMNullable @FFMPointer long maps);
        int RequestMapLocalizationML(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long requestInfo);
        int ImportLocalizationMapML(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long importInfo, @FFMNullable @FFMPointer long mapUuid);
        int CreateExportedLocalizationMapML(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long mapUuid, @FFMPointer long map);
        int DestroyExportedLocalizationMapML(MemorySegment __functionAddress, @FFMPointer long map);
        int GetExportedLocalizationMapDataML(MemorySegment __functionAddress, @FFMPointer long map, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
    }

    public static final int XR_ML_localization_map_SPEC_VERSION = 1;

    public static final String XR_ML_LOCALIZATION_MAP_EXTENSION_NAME = "XR_ML_localization_map";

    public static final int XR_OBJECT_TYPE_EXPORTED_LOCALIZATION_MAP_ML = 1000139000;

    public static final int
        XR_TYPE_LOCALIZATION_MAP_ML                = 1000139000,
        XR_TYPE_EVENT_DATA_LOCALIZATION_CHANGED_ML = 1000139001,
        XR_TYPE_MAP_LOCALIZATION_REQUEST_INFO_ML   = 1000139002,
        XR_TYPE_LOCALIZATION_MAP_IMPORT_INFO_ML    = 1000139003,
        XR_TYPE_LOCALIZATION_ENABLE_EVENTS_INFO_ML = 1000139004;

    public static final int
        XR_ERROR_LOCALIZATION_MAP_INCOMPATIBLE_ML                    = -1000139000,
        XR_ERROR_LOCALIZATION_MAP_UNAVAILABLE_ML                     = -1000139001,
        XR_ERROR_LOCALIZATION_MAP_FAIL_ML                            = -1000139002,
        XR_ERROR_LOCALIZATION_MAP_IMPORT_EXPORT_PERMISSION_DENIED_ML = -1000139003,
        XR_ERROR_LOCALIZATION_MAP_PERMISSION_DENIED_ML               = -1000139004,
        XR_ERROR_LOCALIZATION_MAP_ALREADY_EXISTS_ML                  = -1000139005,
        XR_ERROR_LOCALIZATION_MAP_CANNOT_EXPORT_CLOUD_MAP_ML         = -1000139006;

    public static final int XR_REFERENCE_SPACE_TYPE_LOCALIZATION_MAP_ML = 1000139000;

    public static final int XR_MAX_LOCALIZATION_MAP_NAME_LENGTH_ML = 64;

    public static final int
        XR_LOCALIZATION_MAP_STATE_NOT_LOCALIZED_ML                      = 0,
        XR_LOCALIZATION_MAP_STATE_LOCALIZED_ML                          = 1,
        XR_LOCALIZATION_MAP_STATE_LOCALIZATION_PENDING_ML               = 2,
        XR_LOCALIZATION_MAP_STATE_LOCALIZATION_SLEEPING_BEFORE_RETRY_ML = 3;

    public static final int
        XR_LOCALIZATION_MAP_TYPE_ON_DEVICE_ML = 0,
        XR_LOCALIZATION_MAP_TYPE_CLOUD_ML     = 1;

    public static final int
        XR_LOCALIZATION_MAP_CONFIDENCE_POOR_ML      = 0,
        XR_LOCALIZATION_MAP_CONFIDENCE_FAIR_ML      = 1,
        XR_LOCALIZATION_MAP_CONFIDENCE_GOOD_ML      = 2,
        XR_LOCALIZATION_MAP_CONFIDENCE_EXCELLENT_ML = 3;

    public static final long
        XR_LOCALIZATION_MAP_ERROR_UNKNOWN_BIT_ML            = 0x1L,
        XR_LOCALIZATION_MAP_ERROR_OUT_OF_MAPPED_AREA_BIT_ML = 0x2L,
        XR_LOCALIZATION_MAP_ERROR_LOW_FEATURE_COUNT_BIT_ML  = 0x4L,
        XR_LOCALIZATION_MAP_ERROR_EXCESSIVE_MOTION_BIT_ML   = 0x8L,
        XR_LOCALIZATION_MAP_ERROR_LOW_LIGHT_BIT_ML          = 0x10L,
        XR_LOCALIZATION_MAP_ERROR_HEADPOSE_BIT_ML           = 0x20L;

    protected MLLocalizationMap() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnableLocalizationEventsML ] ---

    /** {@code XrResult xrEnableLocalizationEventsML(XrSession session, XrLocalizationEnableEventsInfoML const * info)} */
    public static int nxrEnableLocalizationEventsML(XrSession session, long info) {
        var __functionAddress = session.capabilities().xrEnableLocalizationEventsML;
        return $.EnableLocalizationEventsML(__functionAddress, session.address(), info);
    }

    /** {@code XrResult xrEnableLocalizationEventsML(XrSession session, XrLocalizationEnableEventsInfoML const * info)} */
    public static @NativeType("XrResult") int xrEnableLocalizationEventsML(XrSession session, @NativeType("XrLocalizationEnableEventsInfoML const *") XrLocalizationEnableEventsInfoML info) {
        return nxrEnableLocalizationEventsML(session, info.address());
    }

    // --- [ xrQueryLocalizationMapsML ] ---

    /** {@code XrResult xrQueryLocalizationMapsML(XrSession session, XrLocalizationMapQueryInfoBaseHeaderML const * queryInfo, uint32_t mapCapacityInput, uint32_t * mapCountOutput, XrLocalizationMapML * maps)} */
    public static int nxrQueryLocalizationMapsML(XrSession session, long queryInfo, int mapCapacityInput, long mapCountOutput, long maps) {
        var __functionAddress = session.capabilities().xrQueryLocalizationMapsML;
        return $.QueryLocalizationMapsML(__functionAddress, session.address(), queryInfo, mapCapacityInput, mapCountOutput, maps);
    }

    /** {@code XrResult xrQueryLocalizationMapsML(XrSession session, XrLocalizationMapQueryInfoBaseHeaderML const * queryInfo, uint32_t mapCapacityInput, uint32_t * mapCountOutput, XrLocalizationMapML * maps)} */
    public static @NativeType("XrResult") int xrQueryLocalizationMapsML(XrSession session, @Nullable @NativeType("XrLocalizationMapQueryInfoBaseHeaderML const *") XrLocalizationMapQueryInfoBaseHeaderML queryInfo, @NativeType("uint32_t *") IntBuffer mapCountOutput, @NativeType("XrLocalizationMapML *") XrLocalizationMapML.@Nullable Buffer maps) {
        if (CHECKS) {
            check(mapCountOutput, 1);
        }
        return nxrQueryLocalizationMapsML(session, memAddressSafe(queryInfo), remainingSafe(maps), memAddress(mapCountOutput), memAddressSafe(maps));
    }

    // --- [ xrRequestMapLocalizationML ] ---

    /** {@code XrResult xrRequestMapLocalizationML(XrSession session, XrMapLocalizationRequestInfoML const * requestInfo)} */
    public static int nxrRequestMapLocalizationML(XrSession session, long requestInfo) {
        var __functionAddress = session.capabilities().xrRequestMapLocalizationML;
        return $.RequestMapLocalizationML(__functionAddress, session.address(), requestInfo);
    }

    /** {@code XrResult xrRequestMapLocalizationML(XrSession session, XrMapLocalizationRequestInfoML const * requestInfo)} */
    public static @NativeType("XrResult") int xrRequestMapLocalizationML(XrSession session, @NativeType("XrMapLocalizationRequestInfoML const *") XrMapLocalizationRequestInfoML requestInfo) {
        return nxrRequestMapLocalizationML(session, requestInfo.address());
    }

    // --- [ xrImportLocalizationMapML ] ---

    /** {@code XrResult xrImportLocalizationMapML(XrSession session, XrLocalizationMapImportInfoML const * importInfo, XrUuidEXT * mapUuid)} */
    public static int nxrImportLocalizationMapML(XrSession session, long importInfo, long mapUuid) {
        var __functionAddress = session.capabilities().xrImportLocalizationMapML;
        if (CHECKS) {
            XrLocalizationMapImportInfoML.validate(importInfo);
        }
        return $.ImportLocalizationMapML(__functionAddress, session.address(), importInfo, mapUuid);
    }

    /** {@code XrResult xrImportLocalizationMapML(XrSession session, XrLocalizationMapImportInfoML const * importInfo, XrUuidEXT * mapUuid)} */
    public static @NativeType("XrResult") int xrImportLocalizationMapML(XrSession session, @NativeType("XrLocalizationMapImportInfoML const *") XrLocalizationMapImportInfoML importInfo, @Nullable @NativeType("XrUuidEXT *") XrUuidEXT mapUuid) {
        return nxrImportLocalizationMapML(session, importInfo.address(), memAddressSafe(mapUuid));
    }

    // --- [ xrCreateExportedLocalizationMapML ] ---

    /** {@code XrResult xrCreateExportedLocalizationMapML(XrSession session, XrUuidEXT const * mapUuid, XrExportedLocalizationMapML * map)} */
    public static int nxrCreateExportedLocalizationMapML(XrSession session, long mapUuid, long map) {
        var __functionAddress = session.capabilities().xrCreateExportedLocalizationMapML;
        return $.CreateExportedLocalizationMapML(__functionAddress, session.address(), mapUuid, map);
    }

    /** {@code XrResult xrCreateExportedLocalizationMapML(XrSession session, XrUuidEXT const * mapUuid, XrExportedLocalizationMapML * map)} */
    public static @NativeType("XrResult") int xrCreateExportedLocalizationMapML(XrSession session, @NativeType("XrUuidEXT const *") XrUuidEXT mapUuid, @NativeType("XrExportedLocalizationMapML *") PointerBuffer map) {
        if (CHECKS) {
            check(map, 1);
        }
        return nxrCreateExportedLocalizationMapML(session, mapUuid.address(), memAddress(map));
    }

    // --- [ xrDestroyExportedLocalizationMapML ] ---

    /** {@code XrResult xrDestroyExportedLocalizationMapML(XrExportedLocalizationMapML map)} */
    public static @NativeType("XrResult") int xrDestroyExportedLocalizationMapML(XrExportedLocalizationMapML map) {
        var __functionAddress = map.capabilities().xrDestroyExportedLocalizationMapML;
        return $.DestroyExportedLocalizationMapML(__functionAddress, map.address());
    }

    // --- [ xrGetExportedLocalizationMapDataML ] ---

    /** {@code XrResult xrGetExportedLocalizationMapDataML(XrExportedLocalizationMapML map, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static int nxrGetExportedLocalizationMapDataML(XrExportedLocalizationMapML map, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = map.capabilities().xrGetExportedLocalizationMapDataML;
        return $.GetExportedLocalizationMapDataML(__functionAddress, map.address(), bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetExportedLocalizationMapDataML(XrExportedLocalizationMapML map, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static @NativeType("XrResult") int xrGetExportedLocalizationMapDataML(XrExportedLocalizationMapML map, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("char *") ByteBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetExportedLocalizationMapDataML(map, remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

}