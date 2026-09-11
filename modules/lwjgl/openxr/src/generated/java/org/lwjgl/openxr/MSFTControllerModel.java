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

public class MSFTControllerModel {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetControllerModelKeyMSFT(MemorySegment __functionAddress, @FFMPointer long session, long topLevelUserPath, @FFMPointer long controllerModelKeyState);
        int LoadControllerModelMSFT(MemorySegment __functionAddress, @FFMPointer long session, long modelKey, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetControllerModelPropertiesMSFT(MemorySegment __functionAddress, @FFMPointer long session, long modelKey, @FFMPointer long properties);
        int GetControllerModelStateMSFT(MemorySegment __functionAddress, @FFMPointer long session, long modelKey, @FFMPointer long state);
    }

    public static final int XR_MSFT_controller_model_SPEC_VERSION = 2;

    public static final String XR_MSFT_CONTROLLER_MODEL_EXTENSION_NAME = "XR_MSFT_controller_model";

    public static final int XR_MAX_CONTROLLER_MODEL_NODE_NAME_SIZE_MSFT = 64;

    public static final int
        XR_TYPE_CONTROLLER_MODEL_KEY_STATE_MSFT       = 1000055000,
        XR_TYPE_CONTROLLER_MODEL_NODE_PROPERTIES_MSFT = 1000055001,
        XR_TYPE_CONTROLLER_MODEL_PROPERTIES_MSFT      = 1000055002,
        XR_TYPE_CONTROLLER_MODEL_NODE_STATE_MSFT      = 1000055003,
        XR_TYPE_CONTROLLER_MODEL_STATE_MSFT           = 1000055004;

    public static final int XR_ERROR_CONTROLLER_MODEL_KEY_INVALID_MSFT = -1000055000;

    public static final long XR_NULL_CONTROLLER_MODEL_KEY_MSFT = 0x0L;

    protected MSFTControllerModel() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetControllerModelKeyMSFT ] ---

    /** {@code XrResult xrGetControllerModelKeyMSFT(XrSession session, XrPath topLevelUserPath, XrControllerModelKeyStateMSFT * controllerModelKeyState)} */
    public static int nxrGetControllerModelKeyMSFT(XrSession session, long topLevelUserPath, long controllerModelKeyState) {
        var __functionAddress = session.capabilities().xrGetControllerModelKeyMSFT;
        return $.GetControllerModelKeyMSFT(__functionAddress, session.address(), topLevelUserPath, controllerModelKeyState);
    }

    /** {@code XrResult xrGetControllerModelKeyMSFT(XrSession session, XrPath topLevelUserPath, XrControllerModelKeyStateMSFT * controllerModelKeyState)} */
    public static @NativeType("XrResult") int xrGetControllerModelKeyMSFT(XrSession session, @NativeType("XrPath") long topLevelUserPath, @NativeType("XrControllerModelKeyStateMSFT *") XrControllerModelKeyStateMSFT controllerModelKeyState) {
        return nxrGetControllerModelKeyMSFT(session, topLevelUserPath, controllerModelKeyState.address());
    }

    // --- [ xrLoadControllerModelMSFT ] ---

    /** {@code XrResult xrLoadControllerModelMSFT(XrSession session, XrControllerModelKeyMSFT modelKey, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint8_t * buffer)} */
    public static int nxrLoadControllerModelMSFT(XrSession session, long modelKey, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = session.capabilities().xrLoadControllerModelMSFT;
        return $.LoadControllerModelMSFT(__functionAddress, session.address(), modelKey, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrLoadControllerModelMSFT(XrSession session, XrControllerModelKeyMSFT modelKey, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, uint8_t * buffer)} */
    public static @NativeType("XrResult") int xrLoadControllerModelMSFT(XrSession session, @NativeType("XrControllerModelKeyMSFT") long modelKey, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("uint8_t *") ByteBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrLoadControllerModelMSFT(session, modelKey, remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetControllerModelPropertiesMSFT ] ---

    /** {@code XrResult xrGetControllerModelPropertiesMSFT(XrSession session, XrControllerModelKeyMSFT modelKey, XrControllerModelPropertiesMSFT * properties)} */
    public static int nxrGetControllerModelPropertiesMSFT(XrSession session, long modelKey, long properties) {
        var __functionAddress = session.capabilities().xrGetControllerModelPropertiesMSFT;
        return $.GetControllerModelPropertiesMSFT(__functionAddress, session.address(), modelKey, properties);
    }

    /** {@code XrResult xrGetControllerModelPropertiesMSFT(XrSession session, XrControllerModelKeyMSFT modelKey, XrControllerModelPropertiesMSFT * properties)} */
    public static @NativeType("XrResult") int xrGetControllerModelPropertiesMSFT(XrSession session, @NativeType("XrControllerModelKeyMSFT") long modelKey, @NativeType("XrControllerModelPropertiesMSFT *") XrControllerModelPropertiesMSFT properties) {
        return nxrGetControllerModelPropertiesMSFT(session, modelKey, properties.address());
    }

    // --- [ xrGetControllerModelStateMSFT ] ---

    /** {@code XrResult xrGetControllerModelStateMSFT(XrSession session, XrControllerModelKeyMSFT modelKey, XrControllerModelStateMSFT * state)} */
    public static int nxrGetControllerModelStateMSFT(XrSession session, long modelKey, long state) {
        var __functionAddress = session.capabilities().xrGetControllerModelStateMSFT;
        return $.GetControllerModelStateMSFT(__functionAddress, session.address(), modelKey, state);
    }

    /** {@code XrResult xrGetControllerModelStateMSFT(XrSession session, XrControllerModelKeyMSFT modelKey, XrControllerModelStateMSFT * state)} */
    public static @NativeType("XrResult") int xrGetControllerModelStateMSFT(XrSession session, @NativeType("XrControllerModelKeyMSFT") long modelKey, @NativeType("XrControllerModelStateMSFT *") XrControllerModelStateMSFT state) {
        return nxrGetControllerModelStateMSFT(session, modelKey, state.address());
    }

}