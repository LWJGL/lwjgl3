/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.Nullable;

import java.lang.invoke.*;
import java.nio.Buffer;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public final class STB {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary STB = Library.loadNative(STB.class, "org.lwjgl.stb", Configuration.STB_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_stb")), true);

    static { apiSetupAllocator(STB); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(STB, LazyInit.BINDER_CONFIG);

    /** Returns the stb {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return STB;
    }

    private STB() {
        throw new UnsupportedOperationException();
    }

    static int requiredElements(@Nullable Buffer data, int w, int h, int elementsPerPixel, long strideInBytes, int elementSize) {
        if (h <= 0) {
            return 0;
        }
        if (strideInBytes % elementSize != 0) {
            throw new IllegalArgumentException("Stride must be a multiple of the element size.");
        }

        int row = Math.multiplyExact(w, elementsPerPixel);
        long stride = strideInBytes == 0 ? row : strideInBytes / elementSize;
        if (data == null) {
            // The resizer allocates complete rows and returns the allocation base for either stride direction.
            return Math.toIntExact(Math.multiplyExact(h, Math.absExact(stride)));
        }

        int lastRow = Math.toIntExact(Math.multiplyExact(h - 1L, stride));
        if (lastRow < -data.position()) {
            throw new IllegalArgumentException("Negative stride places the last row before the start of the buffer.");
        }
        return Math.addExact(Math.max(0, lastRow), row);
    }

}