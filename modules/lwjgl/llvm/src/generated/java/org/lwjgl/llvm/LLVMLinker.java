/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMLinker {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMBooleanInt boolean LinkModules2(@FFMPointer long Dest, @FFMPointer long Src);
    }

    public static final int
        LLVMLinkerDestroySource          = 0,
        LLVMLinkerPreserveSource_Removed = 1;

    protected LLVMLinker() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMLinkModules2 ] ---

    /** {@code LLVMBool LLVMLinkModules2(LLVMModuleRef Dest, LLVMModuleRef Src)} */
    public static @NativeType("LLVMBool") boolean LLVMLinkModules2(@NativeType("LLVMModuleRef") long Dest, @NativeType("LLVMModuleRef") long Src) {
        return $.LinkModules2(Dest, Src);
    }

}