/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class FBSpatialEntityUser {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpaceUserFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long user);
        int GetSpaceUserIdFB(MemorySegment __functionAddress, @FFMPointer long user, @FFMPointer long userId);
        int DestroySpaceUserFB(MemorySegment __functionAddress, @FFMPointer long user);
    }

    public static final int XR_FB_spatial_entity_user_SPEC_VERSION = 1;

    public static final String XR_FB_SPATIAL_ENTITY_USER_EXTENSION_NAME = "XR_FB_spatial_entity_user";

    public static final int XR_TYPE_SPACE_USER_CREATE_INFO_FB = 1000241001;

    public static final int XR_OBJECT_TYPE_SPACE_USER_FB = 1000241000;

    protected FBSpatialEntityUser() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpaceUserFB ] ---

    /** {@code XrResult xrCreateSpaceUserFB(XrSession session, XrSpaceUserCreateInfoFB const * info, XrSpaceUserFB * user)} */
    public static int nxrCreateSpaceUserFB(XrSession session, long info, long user) {
        var __functionAddress = session.capabilities().xrCreateSpaceUserFB;
        return $.CreateSpaceUserFB(__functionAddress, session.address(), info, user);
    }

    /** {@code XrResult xrCreateSpaceUserFB(XrSession session, XrSpaceUserCreateInfoFB const * info, XrSpaceUserFB * user)} */
    public static @NativeType("XrResult") int xrCreateSpaceUserFB(XrSession session, @NativeType("XrSpaceUserCreateInfoFB const *") XrSpaceUserCreateInfoFB info, @NativeType("XrSpaceUserFB *") PointerBuffer user) {
        if (CHECKS) {
            check(user, 1);
        }
        return nxrCreateSpaceUserFB(session, info.address(), memAddress(user));
    }

    // --- [ xrGetSpaceUserIdFB ] ---

    /** {@code XrResult xrGetSpaceUserIdFB(XrSpaceUserFB user, XrSpaceUserIdFB * userId)} */
    public static int nxrGetSpaceUserIdFB(XrSpaceUserFB user, long userId) {
        var __functionAddress = user.capabilities().xrGetSpaceUserIdFB;
        return $.GetSpaceUserIdFB(__functionAddress, user.address(), userId);
    }

    /** {@code XrResult xrGetSpaceUserIdFB(XrSpaceUserFB user, XrSpaceUserIdFB * userId)} */
    public static @NativeType("XrResult") int xrGetSpaceUserIdFB(XrSpaceUserFB user, @NativeType("XrSpaceUserIdFB *") LongBuffer userId) {
        if (CHECKS) {
            check(userId, 1);
        }
        return nxrGetSpaceUserIdFB(user, memAddress(userId));
    }

    // --- [ xrDestroySpaceUserFB ] ---

    /** {@code XrResult xrDestroySpaceUserFB(XrSpaceUserFB user)} */
    public static @NativeType("XrResult") int xrDestroySpaceUserFB(XrSpaceUserFB user) {
        var __functionAddress = user.capabilities().xrDestroySpaceUserFB;
        return $.DestroySpaceUserFB(__functionAddress, user.address());
    }

}