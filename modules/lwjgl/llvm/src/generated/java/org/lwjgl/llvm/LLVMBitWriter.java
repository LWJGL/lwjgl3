/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMBitWriter {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        int WriteBitcodeToFile(@FFMPointer long M, @FFMPointer long Path);
        int WriteBitcodeToFD(@FFMPointer long M, int FD, int ShouldClose, int Unbuffered);
        int WriteBitcodeToFileHandle(@FFMPointer long M, int Handle);
        @FFMPointer long WriteBitcodeToMemoryBuffer(@FFMPointer long M);
    }

    protected LLVMBitWriter() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMWriteBitcodeToFile ] ---

    /** {@code int LLVMWriteBitcodeToFile(LLVMModuleRef M, char const * Path)} */
    public static int LLVMWriteBitcodeToFile(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Path) {
        if (CHECKS) {
            checkNT1(Path);
        }
        return $.WriteBitcodeToFile(M, memAddress(Path));
    }

    /** {@code int LLVMWriteBitcodeToFile(LLVMModuleRef M, char const * Path)} */
    public static int LLVMWriteBitcodeToFile(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Path, true);
            var PathEncoded = stack.getPointerAddress();
            return $.WriteBitcodeToFile(M, PathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMWriteBitcodeToFD ] ---

    /** {@code int LLVMWriteBitcodeToFD(LLVMModuleRef M, int FD, int ShouldClose, int Unbuffered)} */
    public static int LLVMWriteBitcodeToFD(@NativeType("LLVMModuleRef") long M, int FD, int ShouldClose, int Unbuffered) {
        return $.WriteBitcodeToFD(M, FD, ShouldClose, Unbuffered);
    }

    // --- [ LLVMWriteBitcodeToFileHandle ] ---

    /** {@code int LLVMWriteBitcodeToFileHandle(LLVMModuleRef M, int Handle)} */
    public static int LLVMWriteBitcodeToFileHandle(@NativeType("LLVMModuleRef") long M, int Handle) {
        return $.WriteBitcodeToFileHandle(M, Handle);
    }

    // --- [ LLVMWriteBitcodeToMemoryBuffer ] ---

    /** {@code LLVMMemoryBufferRef LLVMWriteBitcodeToMemoryBuffer(LLVMModuleRef M)} */
    public static @NativeType("LLVMMemoryBufferRef") long LLVMWriteBitcodeToMemoryBuffer(@NativeType("LLVMModuleRef") long M) {
        return $.WriteBitcodeToMemoryBuffer(M);
    }

}