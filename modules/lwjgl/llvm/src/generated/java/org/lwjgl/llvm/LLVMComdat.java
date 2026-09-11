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

public class LLVMComdat {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long GetOrInsertComdat(@FFMPointer long M, @FFMPointer long Name);
        @FFMPointer long GetComdat(@FFMPointer long V);
        void SetComdat(@FFMPointer long V, @FFMPointer long C);
        int GetComdatSelectionKind(@FFMPointer long C);
        void SetComdatSelectionKind(@FFMPointer long C, @FFMUnsigned int Kind);
    }

    public static final int
        LLVMAnyComdatSelectionKind           = 0,
        LLVMExactMatchComdatSelectionKind    = 1,
        LLVMLargestComdatSelectionKind       = 2,
        LLVMNoDeduplicateComdatSelectionKind = 3,
        LLVMSameSizeComdatSelectionKind      = 4;

    protected LLVMComdat() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMGetOrInsertComdat ] ---

    /** {@code LLVMComdatRef LLVMGetOrInsertComdat(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("LLVMComdatRef") long LLVMGetOrInsertComdat(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.GetOrInsertComdat(M, memAddress(Name));
    }

    /** {@code LLVMComdatRef LLVMGetOrInsertComdat(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("LLVMComdatRef") long LLVMGetOrInsertComdat(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.GetOrInsertComdat(M, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetComdat ] ---

    /** {@code LLVMComdatRef LLVMGetComdat(LLVMValueRef V)} */
    public static @NativeType("LLVMComdatRef") long LLVMGetComdat(@NativeType("LLVMValueRef") long V) {
        return $.GetComdat(V);
    }

    // --- [ LLVMSetComdat ] ---

    /** {@code void LLVMSetComdat(LLVMValueRef V, LLVMComdatRef C)} */
    public static void LLVMSetComdat(@NativeType("LLVMValueRef") long V, @NativeType("LLVMComdatRef") long C) {
        $.SetComdat(V, C);
    }

    // --- [ LLVMGetComdatSelectionKind ] ---

    /** {@code LLVMComdatSelectionKind LLVMGetComdatSelectionKind(LLVMComdatRef C)} */
    public static @NativeType("LLVMComdatSelectionKind") int LLVMGetComdatSelectionKind(@NativeType("LLVMComdatRef") long C) {
        return $.GetComdatSelectionKind(C);
    }

    // --- [ LLVMSetComdatSelectionKind ] ---

    /** {@code void LLVMSetComdatSelectionKind(LLVMComdatRef C, LLVMComdatSelectionKind Kind)} */
    public static void LLVMSetComdatSelectionKind(@NativeType("LLVMComdatRef") long C, @NativeType("LLVMComdatSelectionKind") int Kind) {
        $.SetComdatSelectionKind(C, Kind);
    }

}