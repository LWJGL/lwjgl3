/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengles;

import org.lwjgl.system.*;

public class QCOMShadingRate {

    static { GLES.initialize(); }

    public static final int GL_SHADING_RATE_QCOM = 0x96A4;

    public static final int GL_SHADING_RATE_PRESERVE_ASPECT_RATIO_QCOM = 0x96A5;

    public static final int
        GL_SHADING_RATE_1X1_PIXELS_QCOM = 0x96A6,
        GL_SHADING_RATE_1X2_PIXELS_QCOM = 0x96A7,
        GL_SHADING_RATE_2X1_PIXELS_QCOM = 0x96A8,
        GL_SHADING_RATE_2X2_PIXELS_QCOM = 0x96A9,
        GL_SHADING_RATE_4X2_PIXELS_QCOM = 0x96AC,
        GL_SHADING_RATE_4X4_PIXELS_QCOM = 0x96AE;

    protected QCOMShadingRate() {
        throw new UnsupportedOperationException();
    }

    // --- [ glShadingRateQCOM ] ---

    /** {@code void glShadingRateQCOM(GLenum rate)} */
    public static native void glShadingRateQCOM(@NativeType("GLenum") int rate);

}