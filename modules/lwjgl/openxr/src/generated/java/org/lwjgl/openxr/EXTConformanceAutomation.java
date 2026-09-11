/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class EXTConformanceAutomation {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SetInputDeviceActiveEXT(MemorySegment __functionAddress, @FFMPointer long session, long interactionProfile, long topLevelPath, @FFMBooleanInt boolean isActive);
        int SetInputDeviceStateBoolEXT(MemorySegment __functionAddress, @FFMPointer long session, long topLevelPath, long inputSourcePath, @FFMBooleanInt boolean state);
        int SetInputDeviceStateFloatEXT(MemorySegment __functionAddress, @FFMPointer long session, long topLevelPath, long inputSourcePath, float state);
        int SetInputDeviceStateVector2fEXT(MemorySegment __functionAddress, @FFMPointer long session, long topLevelPath, long inputSourcePath, @FFMByValue XrVector2f.FFM state);
        int SetInputDeviceLocationEXT(MemorySegment __functionAddress, @FFMPointer long session, long topLevelPath, long inputSourcePath, @FFMPointer long space, @FFMByValue XrPosef.FFM pose);
    }

    public static final int XR_EXT_conformance_automation_SPEC_VERSION = 3;

    public static final String XR_EXT_CONFORMANCE_AUTOMATION_EXTENSION_NAME = "XR_EXT_conformance_automation";

    protected EXTConformanceAutomation() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetInputDeviceActiveEXT ] ---

    /** {@code XrResult xrSetInputDeviceActiveEXT(XrSession session, XrPath interactionProfile, XrPath topLevelPath, XrBool32 isActive)} */
    public static @NativeType("XrResult") int xrSetInputDeviceActiveEXT(XrSession session, @NativeType("XrPath") long interactionProfile, @NativeType("XrPath") long topLevelPath, @NativeType("XrBool32") boolean isActive) {
        var __functionAddress = session.capabilities().xrSetInputDeviceActiveEXT;
        return $.SetInputDeviceActiveEXT(__functionAddress, session.address(), interactionProfile, topLevelPath, isActive);
    }

    // --- [ xrSetInputDeviceStateBoolEXT ] ---

    /** {@code XrResult xrSetInputDeviceStateBoolEXT(XrSession session, XrPath topLevelPath, XrPath inputSourcePath, XrBool32 state)} */
    public static @NativeType("XrResult") int xrSetInputDeviceStateBoolEXT(XrSession session, @NativeType("XrPath") long topLevelPath, @NativeType("XrPath") long inputSourcePath, @NativeType("XrBool32") boolean state) {
        var __functionAddress = session.capabilities().xrSetInputDeviceStateBoolEXT;
        return $.SetInputDeviceStateBoolEXT(__functionAddress, session.address(), topLevelPath, inputSourcePath, state);
    }

    // --- [ xrSetInputDeviceStateFloatEXT ] ---

    /** {@code XrResult xrSetInputDeviceStateFloatEXT(XrSession session, XrPath topLevelPath, XrPath inputSourcePath, float state)} */
    public static @NativeType("XrResult") int xrSetInputDeviceStateFloatEXT(XrSession session, @NativeType("XrPath") long topLevelPath, @NativeType("XrPath") long inputSourcePath, float state) {
        var __functionAddress = session.capabilities().xrSetInputDeviceStateFloatEXT;
        return $.SetInputDeviceStateFloatEXT(__functionAddress, session.address(), topLevelPath, inputSourcePath, state);
    }

    // --- [ xrSetInputDeviceStateVector2fEXT ] ---

    /** {@code XrResult xrSetInputDeviceStateVector2fEXT(XrSession session, XrPath topLevelPath, XrPath inputSourcePath, XrVector2f state)} */
    public static int nxrSetInputDeviceStateVector2fEXT(XrSession session, long topLevelPath, long inputSourcePath, long state) {
        var __functionAddress = session.capabilities().xrSetInputDeviceStateVector2fEXT;
        return $.SetInputDeviceStateVector2fEXT(__functionAddress, session.address(), topLevelPath, inputSourcePath, XrVector2f.$.ofAddress(state));
    }

    /** {@code XrResult xrSetInputDeviceStateVector2fEXT(XrSession session, XrPath topLevelPath, XrPath inputSourcePath, XrVector2f state)} */
    public static @NativeType("XrResult") int xrSetInputDeviceStateVector2fEXT(XrSession session, @NativeType("XrPath") long topLevelPath, @NativeType("XrPath") long inputSourcePath, XrVector2f state) {
        return nxrSetInputDeviceStateVector2fEXT(session, topLevelPath, inputSourcePath, state.address());
    }

    // --- [ xrSetInputDeviceLocationEXT ] ---

    /** {@code XrResult xrSetInputDeviceLocationEXT(XrSession session, XrPath topLevelPath, XrPath inputSourcePath, XrSpace space, XrPosef pose)} */
    public static int nxrSetInputDeviceLocationEXT(XrSession session, long topLevelPath, long inputSourcePath, XrSpace space, long pose) {
        var __functionAddress = session.capabilities().xrSetInputDeviceLocationEXT;
        return $.SetInputDeviceLocationEXT(__functionAddress, session.address(), topLevelPath, inputSourcePath, space.address(), XrPosef.$.ofAddress(pose));
    }

    /** {@code XrResult xrSetInputDeviceLocationEXT(XrSession session, XrPath topLevelPath, XrPath inputSourcePath, XrSpace space, XrPosef pose)} */
    public static @NativeType("XrResult") int xrSetInputDeviceLocationEXT(XrSession session, @NativeType("XrPath") long topLevelPath, @NativeType("XrPath") long inputSourcePath, XrSpace space, XrPosef pose) {
        return nxrSetInputDeviceLocationEXT(session, topLevelPath, inputSourcePath, space, pose.address());
    }

}