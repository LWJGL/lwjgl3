/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm.shared;

import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.lang.invoke.*;

import static org.lwjgl.system.ffm.FFM.*;

public final class SharedBindings {

    public static final FFMConfig CONFIG = ffmConfigBuilder(MethodHandles.lookup())
        .withSymbolLookup(Linker.nativeLinker().defaultLookup())
        .withChecks(true)
        .build();

    public static final Binding BINDING = ffmGenerate(Binding.class, CONFIG);

    public interface Binding {
        long strlen(@FFMPointer long string);
    }

    private SharedBindings() { }
}
