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

public class ANDROIDTrackablesObject {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetTrackableObjectANDROID(MemorySegment __functionAddress, @FFMPointer long tracker, @FFMPointer long getInfo, @FFMPointer long objectOutput);
    }

    public static final int XR_ANDROID_trackables_object_SPEC_VERSION = 2;

    public static final String XR_ANDROID_TRACKABLES_OBJECT_EXTENSION_NAME = "XR_ANDROID_trackables_object";

    public static final int
        XR_TYPE_TRACKABLE_OBJECT_ANDROID               = 1000466000,
        XR_TYPE_TRACKABLE_OBJECT_CONFIGURATION_ANDROID = 1000466001;

    public static final int XR_TRACKABLE_TYPE_OBJECT_ANDROID = 1000466000;

    public static final int
        XR_OBJECT_LABEL_UNKNOWN_ANDROID  = 0,
        XR_OBJECT_LABEL_KEYBOARD_ANDROID = 1,
        XR_OBJECT_LABEL_MOUSE_ANDROID    = 2,
        XR_OBJECT_LABEL_LAPTOP_ANDROID   = 3;

    protected ANDROIDTrackablesObject() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetTrackableObjectANDROID ] ---

    /** {@code XrResult xrGetTrackableObjectANDROID(XrTrackableTrackerANDROID tracker, XrTrackableGetInfoANDROID const * getInfo, XrTrackableObjectANDROID * objectOutput)} */
    public static int nxrGetTrackableObjectANDROID(XrTrackableTrackerANDROID tracker, long getInfo, long objectOutput) {
        var __functionAddress = tracker.capabilities().xrGetTrackableObjectANDROID;
        if (CHECKS) {
            XrTrackableGetInfoANDROID.validate(getInfo);
        }
        return $.GetTrackableObjectANDROID(__functionAddress, tracker.address(), getInfo, objectOutput);
    }

    /** {@code XrResult xrGetTrackableObjectANDROID(XrTrackableTrackerANDROID tracker, XrTrackableGetInfoANDROID const * getInfo, XrTrackableObjectANDROID * objectOutput)} */
    public static @NativeType("XrResult") int xrGetTrackableObjectANDROID(XrTrackableTrackerANDROID tracker, @NativeType("XrTrackableGetInfoANDROID const *") XrTrackableGetInfoANDROID getInfo, @NativeType("XrTrackableObjectANDROID *") XrTrackableObjectANDROID objectOutput) {
        return nxrGetTrackableObjectANDROID(tracker, getInfo.address(), objectOutput.address());
    }

}