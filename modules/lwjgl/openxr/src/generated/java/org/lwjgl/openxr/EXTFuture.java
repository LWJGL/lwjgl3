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

public class EXTFuture {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int PollFutureEXT(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long pollInfo, @FFMPointer long pollResult);
        int CancelFutureEXT(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long cancelInfo);
    }

    public static final int XR_EXT_future_SPEC_VERSION = 2;

    public static final String XR_EXT_FUTURE_EXTENSION_NAME = "XR_EXT_future";

    public static final int XR_NULL_FUTURE_EXT = 0;

    public static final int
        XR_ERROR_FUTURE_PENDING_EXT = -1000469001,
        XR_ERROR_FUTURE_INVALID_EXT = -1000469002;

    public static final int
        XR_TYPE_FUTURE_CANCEL_INFO_EXT = 1000469000,
        XR_TYPE_FUTURE_POLL_INFO_EXT   = 1000469001,
        XR_TYPE_FUTURE_COMPLETION_EXT  = 1000469002,
        XR_TYPE_FUTURE_POLL_RESULT_EXT = 1000469003;

    public static final int
        XR_FUTURE_STATE_PENDING_EXT = 1,
        XR_FUTURE_STATE_READY_EXT   = 2;

    protected EXTFuture() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrPollFutureEXT ] ---

    /** {@code XrResult xrPollFutureEXT(XrInstance instance, XrFuturePollInfoEXT const * pollInfo, XrFuturePollResultEXT * pollResult)} */
    public static int nxrPollFutureEXT(XrInstance instance, long pollInfo, long pollResult) {
        var __functionAddress = instance.capabilities().xrPollFutureEXT;
        return $.PollFutureEXT(__functionAddress, instance.address(), pollInfo, pollResult);
    }

    /** {@code XrResult xrPollFutureEXT(XrInstance instance, XrFuturePollInfoEXT const * pollInfo, XrFuturePollResultEXT * pollResult)} */
    public static @NativeType("XrResult") int xrPollFutureEXT(XrInstance instance, @NativeType("XrFuturePollInfoEXT const *") XrFuturePollInfoEXT pollInfo, @NativeType("XrFuturePollResultEXT *") XrFuturePollResultEXT pollResult) {
        return nxrPollFutureEXT(instance, pollInfo.address(), pollResult.address());
    }

    // --- [ xrCancelFutureEXT ] ---

    /** {@code XrResult xrCancelFutureEXT(XrInstance instance, XrFutureCancelInfoEXT const * cancelInfo)} */
    public static int nxrCancelFutureEXT(XrInstance instance, long cancelInfo) {
        var __functionAddress = instance.capabilities().xrCancelFutureEXT;
        return $.CancelFutureEXT(__functionAddress, instance.address(), cancelInfo);
    }

    /** {@code XrResult xrCancelFutureEXT(XrInstance instance, XrFutureCancelInfoEXT const * cancelInfo)} */
    public static @NativeType("XrResult") int xrCancelFutureEXT(XrInstance instance, @NativeType("XrFutureCancelInfoEXT const *") XrFutureCancelInfoEXT cancelInfo) {
        return nxrCancelFutureEXT(instance, cancelInfo.address());
    }

}