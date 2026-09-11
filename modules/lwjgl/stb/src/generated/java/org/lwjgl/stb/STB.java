/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import java.lang.invoke.*;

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

}