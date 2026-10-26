/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.lang.invoke.*;

/** Bootstrap bindings to C adapters in the core library, independent of LWJGL's allocator and platform library loaders. */
public final class CoreNative {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = FFM.ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    public static final SymbolLookup LOOKUP;
    public static final FFMConfig LIBRARY_CONFIG;

    static {
        Library.initialize();
        LOOKUP = SymbolLookup.loaderLookup();
        LIBRARY_CONFIG = LazyInit.BINDER_CONFIG.withSymbolLookup(LOOKUP);
    }

    private CoreNative() { }
}
