/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMLLJITUtils {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long OrcLLJITEnableDebugSupport(@FFMPointer long J);
    }

    protected LLVMLLJITUtils() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMOrcLLJITEnableDebugSupport ] ---

    /** {@code LLVMErrorRef LLVMOrcLLJITEnableDebugSupport(LLVMOrcLLJITRef J)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcLLJITEnableDebugSupport(@NativeType("LLVMOrcLLJITRef") long J) {
        return $.OrcLLJITEnableDebugSupport(J);
    }

}