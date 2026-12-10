/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.jmh;

import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.lang.invoke.*;

import static org.lwjgl.system.ffm.FFM.*;

/** The C standard library functions that the benchmarks compare against. */
interface LibC {
    LibC $ = ffmGenerate(
        LibC.class,
        ffmConfigBuilder(MethodHandles.lookup())
            .withSymbolLookup(Linker.nativeLinker().defaultLookup())
            .build()
    );

    @FFMPointer long malloc(long size);
    @FFMPointer long calloc(long num, long size);
    void free(@FFMNullable @FFMPointer long ptr);

    // Linux, macOS, FreeBSD
    @FFMPointer long aligned_alloc(long alignment, long size);

    // Windows
    @FFMPointer long _aligned_malloc(long size, long alignment);
    void _aligned_free(@FFMNullable @FFMPointer long ptr);

    @FFMPointer long memset(@FFMPointer long dest, int ch, long count);
    @FFMPointer long memcpy(@FFMPointer long dest, @FFMPointer long src, long count);
    long strlen(@FFMPointer long str);
}
