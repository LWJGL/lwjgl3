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

public class METAVirtualKeyboard {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateVirtualKeyboardMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long keyboard);
        int DestroyVirtualKeyboardMETA(MemorySegment __functionAddress, @FFMPointer long keyboard);
        int CreateVirtualKeyboardSpaceMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long keyboard, @FFMPointer long createInfo, @FFMPointer long keyboardSpace);
        int SuggestVirtualKeyboardLocationMETA(MemorySegment __functionAddress, @FFMPointer long keyboard, @FFMPointer long locationInfo);
        int GetVirtualKeyboardScaleMETA(MemorySegment __functionAddress, @FFMPointer long keyboard, @FFMPointer long scale);
        int SetVirtualKeyboardModelVisibilityMETA(MemorySegment __functionAddress, @FFMPointer long keyboard, @FFMPointer long modelVisibility);
        int GetVirtualKeyboardModelAnimationStatesMETA(MemorySegment __functionAddress, @FFMPointer long keyboard, @FFMPointer long animationStates);
        int GetVirtualKeyboardDirtyTexturesMETA(MemorySegment __functionAddress, @FFMPointer long keyboard, @FFMUnsigned int textureIdCapacityInput, @FFMPointer long textureIdCountOutput, @FFMNullable @FFMPointer long textureIds);
        int GetVirtualKeyboardTextureDataMETA(MemorySegment __functionAddress, @FFMPointer long keyboard, long textureId, @FFMPointer long textureData);
        int SendVirtualKeyboardInputMETA(MemorySegment __functionAddress, @FFMPointer long keyboard, @FFMPointer long info, @FFMPointer long interactorRootPose);
        int ChangeVirtualKeyboardTextContextMETA(MemorySegment __functionAddress, @FFMPointer long keyboard, @FFMPointer long changeInfo);
    }

    public static final int XR_META_virtual_keyboard_SPEC_VERSION = 1;

    public static final String XR_META_VIRTUAL_KEYBOARD_EXTENSION_NAME = "XR_META_virtual_keyboard";

    public static final int XR_MAX_VIRTUAL_KEYBOARD_COMMIT_TEXT_SIZE_META = 3992;

    public static final int XR_OBJECT_TYPE_VIRTUAL_KEYBOARD_META = 1000219000;

    public static final int
        XR_TYPE_SYSTEM_VIRTUAL_KEYBOARD_PROPERTIES_META         = 1000219001,
        XR_TYPE_VIRTUAL_KEYBOARD_CREATE_INFO_META               = 1000219002,
        XR_TYPE_VIRTUAL_KEYBOARD_SPACE_CREATE_INFO_META         = 1000219003,
        XR_TYPE_VIRTUAL_KEYBOARD_LOCATION_INFO_META             = 1000219004,
        XR_TYPE_VIRTUAL_KEYBOARD_MODEL_VISIBILITY_SET_INFO_META = 1000219005,
        XR_TYPE_VIRTUAL_KEYBOARD_ANIMATION_STATE_META           = 1000219006,
        XR_TYPE_VIRTUAL_KEYBOARD_MODEL_ANIMATION_STATES_META    = 1000219007,
        XR_TYPE_VIRTUAL_KEYBOARD_TEXTURE_DATA_META              = 1000219009,
        XR_TYPE_VIRTUAL_KEYBOARD_INPUT_INFO_META                = 1000219010,
        XR_TYPE_VIRTUAL_KEYBOARD_TEXT_CONTEXT_CHANGE_INFO_META  = 1000219011,
        XR_TYPE_EVENT_DATA_VIRTUAL_KEYBOARD_COMMIT_TEXT_META    = 1000219014,
        XR_TYPE_EVENT_DATA_VIRTUAL_KEYBOARD_BACKSPACE_META      = 1000219015,
        XR_TYPE_EVENT_DATA_VIRTUAL_KEYBOARD_ENTER_META          = 1000219016,
        XR_TYPE_EVENT_DATA_VIRTUAL_KEYBOARD_SHOWN_META          = 1000219017,
        XR_TYPE_EVENT_DATA_VIRTUAL_KEYBOARD_HIDDEN_META         = 1000219018;

    public static final int
        XR_VIRTUAL_KEYBOARD_LOCATION_TYPE_CUSTOM_META = 0,
        XR_VIRTUAL_KEYBOARD_LOCATION_TYPE_FAR_META    = 1,
        XR_VIRTUAL_KEYBOARD_LOCATION_TYPE_DIRECT_META = 2;

    public static final int
        XR_VIRTUAL_KEYBOARD_INPUT_SOURCE_CONTROLLER_RAY_LEFT_META         = 1,
        XR_VIRTUAL_KEYBOARD_INPUT_SOURCE_CONTROLLER_RAY_RIGHT_META        = 2,
        XR_VIRTUAL_KEYBOARD_INPUT_SOURCE_HAND_RAY_LEFT_META               = 3,
        XR_VIRTUAL_KEYBOARD_INPUT_SOURCE_HAND_RAY_RIGHT_META              = 4,
        XR_VIRTUAL_KEYBOARD_INPUT_SOURCE_CONTROLLER_DIRECT_LEFT_META      = 5,
        XR_VIRTUAL_KEYBOARD_INPUT_SOURCE_CONTROLLER_DIRECT_RIGHT_META     = 6,
        XR_VIRTUAL_KEYBOARD_INPUT_SOURCE_HAND_DIRECT_INDEX_TIP_LEFT_META  = 7,
        XR_VIRTUAL_KEYBOARD_INPUT_SOURCE_HAND_DIRECT_INDEX_TIP_RIGHT_META = 8;

    public static final long XR_VIRTUAL_KEYBOARD_INPUT_STATE_PRESSED_BIT_META = 0x1L;

    protected METAVirtualKeyboard() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateVirtualKeyboardMETA ] ---

    /** {@code XrResult xrCreateVirtualKeyboardMETA(XrSession session, XrVirtualKeyboardCreateInfoMETA const * createInfo, XrVirtualKeyboardMETA * keyboard)} */
    public static int nxrCreateVirtualKeyboardMETA(XrSession session, long createInfo, long keyboard) {
        var __functionAddress = session.capabilities().xrCreateVirtualKeyboardMETA;
        return $.CreateVirtualKeyboardMETA(__functionAddress, session.address(), createInfo, keyboard);
    }

    /** {@code XrResult xrCreateVirtualKeyboardMETA(XrSession session, XrVirtualKeyboardCreateInfoMETA const * createInfo, XrVirtualKeyboardMETA * keyboard)} */
    public static @NativeType("XrResult") int xrCreateVirtualKeyboardMETA(XrSession session, @NativeType("XrVirtualKeyboardCreateInfoMETA const *") XrVirtualKeyboardCreateInfoMETA createInfo, @NativeType("XrVirtualKeyboardMETA *") PointerBuffer keyboard) {
        if (CHECKS) {
            check(keyboard, 1);
        }
        return nxrCreateVirtualKeyboardMETA(session, createInfo.address(), memAddress(keyboard));
    }

    // --- [ xrDestroyVirtualKeyboardMETA ] ---

    /** {@code XrResult xrDestroyVirtualKeyboardMETA(XrVirtualKeyboardMETA keyboard)} */
    public static @NativeType("XrResult") int xrDestroyVirtualKeyboardMETA(XrVirtualKeyboardMETA keyboard) {
        var __functionAddress = keyboard.capabilities().xrDestroyVirtualKeyboardMETA;
        return $.DestroyVirtualKeyboardMETA(__functionAddress, keyboard.address());
    }

    // --- [ xrCreateVirtualKeyboardSpaceMETA ] ---

    /** {@code XrResult xrCreateVirtualKeyboardSpaceMETA(XrSession session, XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardSpaceCreateInfoMETA const * createInfo, XrSpace * keyboardSpace)} */
    public static int nxrCreateVirtualKeyboardSpaceMETA(XrSession session, XrVirtualKeyboardMETA keyboard, long createInfo, long keyboardSpace) {
        var __functionAddress = session.capabilities().xrCreateVirtualKeyboardSpaceMETA;
        if (CHECKS) {
            XrVirtualKeyboardSpaceCreateInfoMETA.validate(createInfo);
        }
        return $.CreateVirtualKeyboardSpaceMETA(__functionAddress, session.address(), keyboard.address(), createInfo, keyboardSpace);
    }

    /** {@code XrResult xrCreateVirtualKeyboardSpaceMETA(XrSession session, XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardSpaceCreateInfoMETA const * createInfo, XrSpace * keyboardSpace)} */
    public static @NativeType("XrResult") int xrCreateVirtualKeyboardSpaceMETA(XrSession session, XrVirtualKeyboardMETA keyboard, @NativeType("XrVirtualKeyboardSpaceCreateInfoMETA const *") XrVirtualKeyboardSpaceCreateInfoMETA createInfo, @NativeType("XrSpace *") PointerBuffer keyboardSpace) {
        if (CHECKS) {
            check(keyboardSpace, 1);
        }
        return nxrCreateVirtualKeyboardSpaceMETA(session, keyboard, createInfo.address(), memAddress(keyboardSpace));
    }

    // --- [ xrSuggestVirtualKeyboardLocationMETA ] ---

    /** {@code XrResult xrSuggestVirtualKeyboardLocationMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardLocationInfoMETA const * locationInfo)} */
    public static int nxrSuggestVirtualKeyboardLocationMETA(XrVirtualKeyboardMETA keyboard, long locationInfo) {
        var __functionAddress = keyboard.capabilities().xrSuggestVirtualKeyboardLocationMETA;
        if (CHECKS) {
            XrVirtualKeyboardLocationInfoMETA.validate(locationInfo);
        }
        return $.SuggestVirtualKeyboardLocationMETA(__functionAddress, keyboard.address(), locationInfo);
    }

    /** {@code XrResult xrSuggestVirtualKeyboardLocationMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardLocationInfoMETA const * locationInfo)} */
    public static @NativeType("XrResult") int xrSuggestVirtualKeyboardLocationMETA(XrVirtualKeyboardMETA keyboard, @NativeType("XrVirtualKeyboardLocationInfoMETA const *") XrVirtualKeyboardLocationInfoMETA locationInfo) {
        return nxrSuggestVirtualKeyboardLocationMETA(keyboard, locationInfo.address());
    }

    // --- [ xrGetVirtualKeyboardScaleMETA ] ---

    /** {@code XrResult xrGetVirtualKeyboardScaleMETA(XrVirtualKeyboardMETA keyboard, float * scale)} */
    public static int nxrGetVirtualKeyboardScaleMETA(XrVirtualKeyboardMETA keyboard, long scale) {
        var __functionAddress = keyboard.capabilities().xrGetVirtualKeyboardScaleMETA;
        return $.GetVirtualKeyboardScaleMETA(__functionAddress, keyboard.address(), scale);
    }

    /** {@code XrResult xrGetVirtualKeyboardScaleMETA(XrVirtualKeyboardMETA keyboard, float * scale)} */
    public static @NativeType("XrResult") int xrGetVirtualKeyboardScaleMETA(XrVirtualKeyboardMETA keyboard, @NativeType("float *") FloatBuffer scale) {
        if (CHECKS) {
            check(scale, 1);
        }
        return nxrGetVirtualKeyboardScaleMETA(keyboard, memAddress(scale));
    }

    // --- [ xrSetVirtualKeyboardModelVisibilityMETA ] ---

    /** {@code XrResult xrSetVirtualKeyboardModelVisibilityMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardModelVisibilitySetInfoMETA const * modelVisibility)} */
    public static int nxrSetVirtualKeyboardModelVisibilityMETA(XrVirtualKeyboardMETA keyboard, long modelVisibility) {
        var __functionAddress = keyboard.capabilities().xrSetVirtualKeyboardModelVisibilityMETA;
        return $.SetVirtualKeyboardModelVisibilityMETA(__functionAddress, keyboard.address(), modelVisibility);
    }

    /** {@code XrResult xrSetVirtualKeyboardModelVisibilityMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardModelVisibilitySetInfoMETA const * modelVisibility)} */
    public static @NativeType("XrResult") int xrSetVirtualKeyboardModelVisibilityMETA(XrVirtualKeyboardMETA keyboard, @NativeType("XrVirtualKeyboardModelVisibilitySetInfoMETA const *") XrVirtualKeyboardModelVisibilitySetInfoMETA modelVisibility) {
        return nxrSetVirtualKeyboardModelVisibilityMETA(keyboard, modelVisibility.address());
    }

    // --- [ xrGetVirtualKeyboardModelAnimationStatesMETA ] ---

    /** {@code XrResult xrGetVirtualKeyboardModelAnimationStatesMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardModelAnimationStatesMETA * animationStates)} */
    public static int nxrGetVirtualKeyboardModelAnimationStatesMETA(XrVirtualKeyboardMETA keyboard, long animationStates) {
        var __functionAddress = keyboard.capabilities().xrGetVirtualKeyboardModelAnimationStatesMETA;
        return $.GetVirtualKeyboardModelAnimationStatesMETA(__functionAddress, keyboard.address(), animationStates);
    }

    /** {@code XrResult xrGetVirtualKeyboardModelAnimationStatesMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardModelAnimationStatesMETA * animationStates)} */
    public static @NativeType("XrResult") int xrGetVirtualKeyboardModelAnimationStatesMETA(XrVirtualKeyboardMETA keyboard, @NativeType("XrVirtualKeyboardModelAnimationStatesMETA *") XrVirtualKeyboardModelAnimationStatesMETA animationStates) {
        return nxrGetVirtualKeyboardModelAnimationStatesMETA(keyboard, animationStates.address());
    }

    // --- [ xrGetVirtualKeyboardDirtyTexturesMETA ] ---

    /** {@code XrResult xrGetVirtualKeyboardDirtyTexturesMETA(XrVirtualKeyboardMETA keyboard, uint32_t textureIdCapacityInput, uint32_t * textureIdCountOutput, uint64_t * textureIds)} */
    public static int nxrGetVirtualKeyboardDirtyTexturesMETA(XrVirtualKeyboardMETA keyboard, int textureIdCapacityInput, long textureIdCountOutput, long textureIds) {
        var __functionAddress = keyboard.capabilities().xrGetVirtualKeyboardDirtyTexturesMETA;
        return $.GetVirtualKeyboardDirtyTexturesMETA(__functionAddress, keyboard.address(), textureIdCapacityInput, textureIdCountOutput, textureIds);
    }

    /** {@code XrResult xrGetVirtualKeyboardDirtyTexturesMETA(XrVirtualKeyboardMETA keyboard, uint32_t textureIdCapacityInput, uint32_t * textureIdCountOutput, uint64_t * textureIds)} */
    public static @NativeType("XrResult") int xrGetVirtualKeyboardDirtyTexturesMETA(XrVirtualKeyboardMETA keyboard, @NativeType("uint32_t *") IntBuffer textureIdCountOutput, @Nullable @NativeType("uint64_t *") LongBuffer textureIds) {
        if (CHECKS) {
            check(textureIdCountOutput, 1);
        }
        return nxrGetVirtualKeyboardDirtyTexturesMETA(keyboard, remainingSafe(textureIds), memAddress(textureIdCountOutput), memAddressSafe(textureIds));
    }

    // --- [ xrGetVirtualKeyboardTextureDataMETA ] ---

    /** {@code XrResult xrGetVirtualKeyboardTextureDataMETA(XrVirtualKeyboardMETA keyboard, uint64_t textureId, XrVirtualKeyboardTextureDataMETA * textureData)} */
    public static int nxrGetVirtualKeyboardTextureDataMETA(XrVirtualKeyboardMETA keyboard, long textureId, long textureData) {
        var __functionAddress = keyboard.capabilities().xrGetVirtualKeyboardTextureDataMETA;
        return $.GetVirtualKeyboardTextureDataMETA(__functionAddress, keyboard.address(), textureId, textureData);
    }

    /** {@code XrResult xrGetVirtualKeyboardTextureDataMETA(XrVirtualKeyboardMETA keyboard, uint64_t textureId, XrVirtualKeyboardTextureDataMETA * textureData)} */
    public static @NativeType("XrResult") int xrGetVirtualKeyboardTextureDataMETA(XrVirtualKeyboardMETA keyboard, @NativeType("uint64_t") long textureId, @NativeType("XrVirtualKeyboardTextureDataMETA *") XrVirtualKeyboardTextureDataMETA textureData) {
        return nxrGetVirtualKeyboardTextureDataMETA(keyboard, textureId, textureData.address());
    }

    // --- [ xrSendVirtualKeyboardInputMETA ] ---

    /** {@code XrResult xrSendVirtualKeyboardInputMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardInputInfoMETA const * info, XrPosef * interactorRootPose)} */
    public static int nxrSendVirtualKeyboardInputMETA(XrVirtualKeyboardMETA keyboard, long info, long interactorRootPose) {
        var __functionAddress = keyboard.capabilities().xrSendVirtualKeyboardInputMETA;
        return $.SendVirtualKeyboardInputMETA(__functionAddress, keyboard.address(), info, interactorRootPose);
    }

    /** {@code XrResult xrSendVirtualKeyboardInputMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardInputInfoMETA const * info, XrPosef * interactorRootPose)} */
    public static @NativeType("XrResult") int xrSendVirtualKeyboardInputMETA(XrVirtualKeyboardMETA keyboard, @NativeType("XrVirtualKeyboardInputInfoMETA const *") XrVirtualKeyboardInputInfoMETA info, @NativeType("XrPosef *") XrPosef interactorRootPose) {
        return nxrSendVirtualKeyboardInputMETA(keyboard, info.address(), interactorRootPose.address());
    }

    // --- [ xrChangeVirtualKeyboardTextContextMETA ] ---

    /** {@code XrResult xrChangeVirtualKeyboardTextContextMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardTextContextChangeInfoMETA const * changeInfo)} */
    public static int nxrChangeVirtualKeyboardTextContextMETA(XrVirtualKeyboardMETA keyboard, long changeInfo) {
        var __functionAddress = keyboard.capabilities().xrChangeVirtualKeyboardTextContextMETA;
        if (CHECKS) {
            XrVirtualKeyboardTextContextChangeInfoMETA.validate(changeInfo);
        }
        return $.ChangeVirtualKeyboardTextContextMETA(__functionAddress, keyboard.address(), changeInfo);
    }

    /** {@code XrResult xrChangeVirtualKeyboardTextContextMETA(XrVirtualKeyboardMETA keyboard, XrVirtualKeyboardTextContextChangeInfoMETA const * changeInfo)} */
    public static @NativeType("XrResult") int xrChangeVirtualKeyboardTextContextMETA(XrVirtualKeyboardMETA keyboard, @NativeType("XrVirtualKeyboardTextContextChangeInfoMETA const *") XrVirtualKeyboardTextContextChangeInfoMETA changeInfo) {
        return nxrChangeVirtualKeyboardTextContextMETA(keyboard, changeInfo.address());
    }

}