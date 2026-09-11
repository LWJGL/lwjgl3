/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMIRReader {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMBooleanInt boolean ParseIRInContext(@FFMPointer long ContextRef, @FFMPointer long MemBuf, @FFMPointer long OutM, @FFMPointer long OutMessage);
        @FFMBooleanInt boolean ParseIRInContext2(@FFMPointer long ContextRef, @FFMPointer long MemBuf, @FFMPointer long OutM, @FFMPointer long OutMessage);
    }

    protected LLVMIRReader() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMParseIRInContext ] ---

    /** {@code LLVMBool LLVMParseIRInContext(LLVMContextRef ContextRef, LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutM, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMParseIRInContext(@NativeType("LLVMContextRef") long ContextRef, @NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutM, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            check(OutM, 1);
            check(OutMessage, 1);
        }
        return $.ParseIRInContext(ContextRef, MemBuf, memAddress(OutM), memAddress(OutMessage));
    }

    // --- [ LLVMParseIRInContext2 ] ---

    /** {@code LLVMBool LLVMParseIRInContext2(LLVMContextRef ContextRef, LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutM, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMParseIRInContext2(@NativeType("LLVMContextRef") long ContextRef, @NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutM, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            check(OutM, 1);
            check(OutMessage, 1);
        }
        return $.ParseIRInContext2(ContextRef, MemBuf, memAddress(OutM), memAddress(OutMessage));
    }

}