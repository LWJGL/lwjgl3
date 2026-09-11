/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class EXTThreadLocalContext {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("alc")
    public interface Binding {
        boolean SetThreadContext(MemorySegment __functionAddress, @FFMNullable @FFMPointer long context);
        @FFMPointer long GetThreadContext(MemorySegment __functionAddress);
    }

    protected EXTThreadLocalContext() {
        throw new UnsupportedOperationException();
    }

    // --- [ alcSetThreadContext ] ---

    /** {@code ALCboolean alcSetThreadContext(ALCcontext * context)} */
    public static @NativeType("ALCboolean") boolean alcSetThreadContext(@NativeType("ALCcontext *") long context) {
        var __functionAddress = ALC.getICD().alcSetThreadContext;
        return $.SetThreadContext(__functionAddress, context);
    }

    // --- [ alcGetThreadContext ] ---

    /** {@code ALCcontext * alcGetThreadContext(void)} */
    public static @NativeType("ALCcontext *") long alcGetThreadContext() {
        var __functionAddress = ALC.getICD().alcGetThreadContext;
        return $.GetThreadContext(__functionAddress);
    }

}