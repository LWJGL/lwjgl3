/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ANDROIDTrackablesImage {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateTrackableImageDatabaseAsyncANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long future);
        int CreateTrackableImageDatabaseCompleteANDROID(MemorySegment __functionAddress, @FFMPointer long session, long future, @FFMPointer long completion);
        int DestroyTrackableImageDatabaseANDROID(MemorySegment __functionAddress, @FFMPointer long database);
        int AddTrackableImageDatabaseANDROID(MemorySegment __functionAddress, @FFMPointer long tracker, @FFMPointer long database);
        int RemoveTrackableImageDatabaseANDROID(MemorySegment __functionAddress, @FFMPointer long tracker, @FFMPointer long database);
        int GetTrackableImageANDROID(MemorySegment __functionAddress, @FFMPointer long tracker, @FFMPointer long getInfo, @FFMPointer long trackable);
    }

    public static final int XR_ANDROID_trackables_image_SPEC_VERSION = 1;

    public static final String XR_ANDROID_TRACKABLES_IMAGE_EXTENSION_NAME = "XR_ANDROID_trackables_image";

    public static final int
        XR_TYPE_SYSTEM_IMAGE_TRACKING_PROPERTIES_ANDROID           = 1000709000,
        XR_TYPE_TRACKABLE_IMAGE_DATABASE_ENTRY_ANDROID             = 1000709001,
        XR_TYPE_TRACKABLE_IMAGE_DATABASE_CREATE_INFO_ANDROID       = 1000709002,
        XR_TYPE_CREATE_TRACKABLE_IMAGE_DATABASE_COMPLETION_ANDROID = 1000709003,
        XR_TYPE_TRACKABLE_IMAGE_CONFIGURATION_ANDROID              = 1000709004,
        XR_TYPE_TRACKABLE_IMAGE_ANDROID                            = 1000709005,
        XR_TYPE_EVENT_DATA_IMAGE_TRACKING_LOST_ANDROID             = 1000709006;

    public static final int XR_OBJECT_TYPE_TRACKABLE_IMAGE_DATABASE_ANDROID = 1000709000;

    public static final int XR_ERROR_IMAGE_FORMAT_UNSUPPORTED_ANDROID = -1000709000;

    public static final int XR_TRACKABLE_TYPE_IMAGE_ANDROID = 1000709000;

    public static final int
        XR_TRACKABLE_IMAGE_TRACKING_MODE_DYNAMIC_ANDROID = 1,
        XR_TRACKABLE_IMAGE_TRACKING_MODE_STATIC_ANDROID  = 2;

    public static final int XR_TRACKABLE_IMAGE_FORMAT_R8G8B8A8_ANDROID = 1;

    protected ANDROIDTrackablesImage() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateTrackableImageDatabaseAsyncANDROID ] ---

    /** {@code XrResult xrCreateTrackableImageDatabaseAsyncANDROID(XrSession session, XrTrackableImageDatabaseCreateInfoANDROID const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateTrackableImageDatabaseAsyncANDROID(XrSession session, long createInfo, long future) {
        var __functionAddress = session.capabilities().xrCreateTrackableImageDatabaseAsyncANDROID;
        if (CHECKS) {
            XrTrackableImageDatabaseCreateInfoANDROID.validate(createInfo);
        }
        return $.CreateTrackableImageDatabaseAsyncANDROID(__functionAddress, session.address(), createInfo, future);
    }

    /** {@code XrResult xrCreateTrackableImageDatabaseAsyncANDROID(XrSession session, XrTrackableImageDatabaseCreateInfoANDROID const * createInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCreateTrackableImageDatabaseAsyncANDROID(XrSession session, @NativeType("XrTrackableImageDatabaseCreateInfoANDROID const *") XrTrackableImageDatabaseCreateInfoANDROID createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateTrackableImageDatabaseAsyncANDROID(session, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateTrackableImageDatabaseCompleteANDROID ] ---

    /** {@code XrResult xrCreateTrackableImageDatabaseCompleteANDROID(XrSession session, XrFutureEXT future, XrCreateTrackableImageDatabaseCompletionANDROID * completion)} */
    public static int nxrCreateTrackableImageDatabaseCompleteANDROID(XrSession session, long future, long completion) {
        var __functionAddress = session.capabilities().xrCreateTrackableImageDatabaseCompleteANDROID;
        return $.CreateTrackableImageDatabaseCompleteANDROID(__functionAddress, session.address(), future, completion);
    }

    /** {@code XrResult xrCreateTrackableImageDatabaseCompleteANDROID(XrSession session, XrFutureEXT future, XrCreateTrackableImageDatabaseCompletionANDROID * completion)} */
    public static @NativeType("XrResult") int xrCreateTrackableImageDatabaseCompleteANDROID(XrSession session, @NativeType("XrFutureEXT") long future, @NativeType("XrCreateTrackableImageDatabaseCompletionANDROID *") XrCreateTrackableImageDatabaseCompletionANDROID completion) {
        return nxrCreateTrackableImageDatabaseCompleteANDROID(session, future, completion.address());
    }

    // --- [ xrDestroyTrackableImageDatabaseANDROID ] ---

    /** {@code XrResult xrDestroyTrackableImageDatabaseANDROID(XrTrackableImageDatabaseANDROID database)} */
    public static @NativeType("XrResult") int xrDestroyTrackableImageDatabaseANDROID(XrTrackableImageDatabaseANDROID database) {
        var __functionAddress = database.capabilities().xrDestroyTrackableImageDatabaseANDROID;
        return $.DestroyTrackableImageDatabaseANDROID(__functionAddress, database.address());
    }

    // --- [ xrAddTrackableImageDatabaseANDROID ] ---

    /** {@code XrResult xrAddTrackableImageDatabaseANDROID(XrTrackableTrackerANDROID tracker, XrTrackableImageDatabaseANDROID database)} */
    public static @NativeType("XrResult") int xrAddTrackableImageDatabaseANDROID(XrTrackableTrackerANDROID tracker, XrTrackableImageDatabaseANDROID database) {
        var __functionAddress = tracker.capabilities().xrAddTrackableImageDatabaseANDROID;
        return $.AddTrackableImageDatabaseANDROID(__functionAddress, tracker.address(), database.address());
    }

    // --- [ xrRemoveTrackableImageDatabaseANDROID ] ---

    /** {@code XrResult xrRemoveTrackableImageDatabaseANDROID(XrTrackableTrackerANDROID tracker, XrTrackableImageDatabaseANDROID database)} */
    public static @NativeType("XrResult") int xrRemoveTrackableImageDatabaseANDROID(XrTrackableTrackerANDROID tracker, XrTrackableImageDatabaseANDROID database) {
        var __functionAddress = tracker.capabilities().xrRemoveTrackableImageDatabaseANDROID;
        return $.RemoveTrackableImageDatabaseANDROID(__functionAddress, tracker.address(), database.address());
    }

    // --- [ xrGetTrackableImageANDROID ] ---

    /** {@code XrResult xrGetTrackableImageANDROID(XrTrackableTrackerANDROID tracker, XrTrackableGetInfoANDROID const * getInfo, XrTrackableImageANDROID * trackable)} */
    public static int nxrGetTrackableImageANDROID(XrTrackableTrackerANDROID tracker, long getInfo, long trackable) {
        var __functionAddress = tracker.capabilities().xrGetTrackableImageANDROID;
        if (CHECKS) {
            XrTrackableGetInfoANDROID.validate(getInfo);
        }
        return $.GetTrackableImageANDROID(__functionAddress, tracker.address(), getInfo, trackable);
    }

    /** {@code XrResult xrGetTrackableImageANDROID(XrTrackableTrackerANDROID tracker, XrTrackableGetInfoANDROID const * getInfo, XrTrackableImageANDROID * trackable)} */
    public static @NativeType("XrResult") int xrGetTrackableImageANDROID(XrTrackableTrackerANDROID tracker, @NativeType("XrTrackableGetInfoANDROID const *") XrTrackableGetInfoANDROID getInfo, @NativeType("XrTrackableImageANDROID *") XrTrackableImageANDROID trackable) {
        return nxrGetTrackableImageANDROID(tracker, getInfo.address(), trackable.address());
    }

}