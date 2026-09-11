/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTarget {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long GetModuleDataLayout(@FFMPointer long M);
        void SetModuleDataLayout(@FFMPointer long M, @FFMPointer long DL);
        @FFMPointer long CreateTargetData(@FFMPointer long StringRep);
        void DisposeTargetData(@FFMPointer long TD);
        void AddTargetLibraryInfo(@FFMPointer long TLI, @FFMPointer long PM);
        @FFMPointer long CopyStringRepOfTargetData(@FFMPointer long TD);
        int ByteOrder(@FFMPointer long TD);
        int PointerSize(@FFMPointer long TD);
        int PointerSizeForAS(@FFMPointer long TD, @FFMUnsigned int AS);
        @FFMPointer long IntPtrType(@FFMPointer long TD);
        @FFMPointer long IntPtrTypeForAS(@FFMPointer long TD, @FFMUnsigned int AS);
        @FFMPointer long IntPtrTypeInContext(@FFMPointer long C, @FFMPointer long TD);
        @FFMPointer long IntPtrTypeForASInContext(@FFMPointer long C, @FFMPointer long TD, @FFMUnsigned int AS);
        long SizeOfTypeInBits(@FFMPointer long TD, @FFMPointer long Ty);
        long StoreSizeOfType(@FFMPointer long TD, @FFMPointer long Ty);
        long ABISizeOfType(@FFMPointer long TD, @FFMPointer long Ty);
        int ABIAlignmentOfType(@FFMPointer long TD, @FFMPointer long Ty);
        int CallFrameAlignmentOfType(@FFMPointer long TD, @FFMPointer long Ty);
        int PreferredAlignmentOfType(@FFMPointer long TD, @FFMPointer long Ty);
        int PreferredAlignmentOfGlobal(@FFMPointer long TD, @FFMPointer long GlobalVar);
        int ElementAtOffset(@FFMPointer long TD, @FFMPointer long StructTy, long Offset);
        long OffsetOfElement(@FFMPointer long TD, @FFMPointer long StructTy, @FFMUnsigned int Element);
    }

    public static final int
        LLVMBigEndian    = 0,
        LLVMLittleEndian = 1;

    protected LLVMTarget() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMGetModuleDataLayout ] ---

    /** {@code LLVMTargetDataRef LLVMGetModuleDataLayout(LLVMModuleRef M)} */
    public static @NativeType("LLVMTargetDataRef") long LLVMGetModuleDataLayout(@NativeType("LLVMModuleRef") long M) {
        return $.GetModuleDataLayout(M);
    }

    // --- [ LLVMSetModuleDataLayout ] ---

    /** {@code void LLVMSetModuleDataLayout(LLVMModuleRef M, LLVMTargetDataRef DL)} */
    public static void LLVMSetModuleDataLayout(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMTargetDataRef") long DL) {
        $.SetModuleDataLayout(M, DL);
    }

    // --- [ LLVMCreateTargetData ] ---

    /** {@code LLVMTargetDataRef LLVMCreateTargetData(char const * StringRep)} */
    public static @NativeType("LLVMTargetDataRef") long LLVMCreateTargetData(@NativeType("char const *") ByteBuffer StringRep) {
        if (CHECKS) {
            checkNT1(StringRep);
        }
        return $.CreateTargetData(memAddress(StringRep));
    }

    /** {@code LLVMTargetDataRef LLVMCreateTargetData(char const * StringRep)} */
    public static @NativeType("LLVMTargetDataRef") long LLVMCreateTargetData(@NativeType("char const *") CharSequence StringRep) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(StringRep, true);
            var StringRepEncoded = stack.getPointerAddress();
            return $.CreateTargetData(StringRepEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDisposeTargetData ] ---

    /** {@code void LLVMDisposeTargetData(LLVMTargetDataRef TD)} */
    public static void LLVMDisposeTargetData(@NativeType("LLVMTargetDataRef") long TD) {
        $.DisposeTargetData(TD);
    }

    // --- [ LLVMAddTargetLibraryInfo ] ---

    /** {@code void LLVMAddTargetLibraryInfo(LLVMTargetLibraryInfoRef TLI, LLVMPassManagerRef PM)} */
    public static void LLVMAddTargetLibraryInfo(@NativeType("LLVMTargetLibraryInfoRef") long TLI, @NativeType("LLVMPassManagerRef") long PM) {
        $.AddTargetLibraryInfo(TLI, PM);
    }

    // --- [ LLVMCopyStringRepOfTargetData ] ---

    /** {@code char * LLVMCopyStringRepOfTargetData(LLVMTargetDataRef TD)} */
    public static @Nullable @NativeType("char *") String LLVMCopyStringRepOfTargetData(@NativeType("LLVMTargetDataRef") long TD) {
        var __result = $.CopyStringRepOfTargetData(TD);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMByteOrder ] ---

    /** {@code enum LLVMByteOrdering LLVMByteOrder(LLVMTargetDataRef TD)} */
    public static @NativeType("enum LLVMByteOrdering") int LLVMByteOrder(@NativeType("LLVMTargetDataRef") long TD) {
        return $.ByteOrder(TD);
    }

    // --- [ LLVMPointerSize ] ---

    /** {@code unsigned int LLVMPointerSize(LLVMTargetDataRef TD)} */
    public static @NativeType("unsigned int") int LLVMPointerSize(@NativeType("LLVMTargetDataRef") long TD) {
        return $.PointerSize(TD);
    }

    // --- [ LLVMPointerSizeForAS ] ---

    /** {@code unsigned int LLVMPointerSizeForAS(LLVMTargetDataRef TD, unsigned int AS)} */
    public static @NativeType("unsigned int") int LLVMPointerSizeForAS(@NativeType("LLVMTargetDataRef") long TD, @NativeType("unsigned int") int AS) {
        return $.PointerSizeForAS(TD, AS);
    }

    // --- [ LLVMIntPtrType ] ---

    /** {@code LLVMTypeRef LLVMIntPtrType(LLVMTargetDataRef TD)} */
    public static @NativeType("LLVMTypeRef") long LLVMIntPtrType(@NativeType("LLVMTargetDataRef") long TD) {
        return $.IntPtrType(TD);
    }

    // --- [ LLVMIntPtrTypeForAS ] ---

    /** {@code LLVMTypeRef LLVMIntPtrTypeForAS(LLVMTargetDataRef TD, unsigned int AS)} */
    public static @NativeType("LLVMTypeRef") long LLVMIntPtrTypeForAS(@NativeType("LLVMTargetDataRef") long TD, @NativeType("unsigned int") int AS) {
        return $.IntPtrTypeForAS(TD, AS);
    }

    // --- [ LLVMIntPtrTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMIntPtrTypeInContext(LLVMContextRef C, LLVMTargetDataRef TD)} */
    public static @NativeType("LLVMTypeRef") long LLVMIntPtrTypeInContext(@NativeType("LLVMContextRef") long C, @NativeType("LLVMTargetDataRef") long TD) {
        return $.IntPtrTypeInContext(C, TD);
    }

    // --- [ LLVMIntPtrTypeForASInContext ] ---

    /** {@code LLVMTypeRef LLVMIntPtrTypeForASInContext(LLVMContextRef C, LLVMTargetDataRef TD, unsigned int AS)} */
    public static @NativeType("LLVMTypeRef") long LLVMIntPtrTypeForASInContext(@NativeType("LLVMContextRef") long C, @NativeType("LLVMTargetDataRef") long TD, @NativeType("unsigned int") int AS) {
        return $.IntPtrTypeForASInContext(C, TD, AS);
    }

    // --- [ LLVMSizeOfTypeInBits ] ---

    /** {@code unsigned long long LLVMSizeOfTypeInBits(LLVMTargetDataRef TD, LLVMTypeRef Ty)} */
    public static @NativeType("unsigned long long") long LLVMSizeOfTypeInBits(@NativeType("LLVMTargetDataRef") long TD, @NativeType("LLVMTypeRef") long Ty) {
        return $.SizeOfTypeInBits(TD, Ty);
    }

    // --- [ LLVMStoreSizeOfType ] ---

    /** {@code unsigned long long LLVMStoreSizeOfType(LLVMTargetDataRef TD, LLVMTypeRef Ty)} */
    public static @NativeType("unsigned long long") long LLVMStoreSizeOfType(@NativeType("LLVMTargetDataRef") long TD, @NativeType("LLVMTypeRef") long Ty) {
        return $.StoreSizeOfType(TD, Ty);
    }

    // --- [ LLVMABISizeOfType ] ---

    /** {@code unsigned long long LLVMABISizeOfType(LLVMTargetDataRef TD, LLVMTypeRef Ty)} */
    public static @NativeType("unsigned long long") long LLVMABISizeOfType(@NativeType("LLVMTargetDataRef") long TD, @NativeType("LLVMTypeRef") long Ty) {
        return $.ABISizeOfType(TD, Ty);
    }

    // --- [ LLVMABIAlignmentOfType ] ---

    /** {@code unsigned int LLVMABIAlignmentOfType(LLVMTargetDataRef TD, LLVMTypeRef Ty)} */
    public static @NativeType("unsigned int") int LLVMABIAlignmentOfType(@NativeType("LLVMTargetDataRef") long TD, @NativeType("LLVMTypeRef") long Ty) {
        return $.ABIAlignmentOfType(TD, Ty);
    }

    // --- [ LLVMCallFrameAlignmentOfType ] ---

    /** {@code unsigned int LLVMCallFrameAlignmentOfType(LLVMTargetDataRef TD, LLVMTypeRef Ty)} */
    public static @NativeType("unsigned int") int LLVMCallFrameAlignmentOfType(@NativeType("LLVMTargetDataRef") long TD, @NativeType("LLVMTypeRef") long Ty) {
        return $.CallFrameAlignmentOfType(TD, Ty);
    }

    // --- [ LLVMPreferredAlignmentOfType ] ---

    /** {@code unsigned int LLVMPreferredAlignmentOfType(LLVMTargetDataRef TD, LLVMTypeRef Ty)} */
    public static @NativeType("unsigned int") int LLVMPreferredAlignmentOfType(@NativeType("LLVMTargetDataRef") long TD, @NativeType("LLVMTypeRef") long Ty) {
        return $.PreferredAlignmentOfType(TD, Ty);
    }

    // --- [ LLVMPreferredAlignmentOfGlobal ] ---

    /** {@code unsigned int LLVMPreferredAlignmentOfGlobal(LLVMTargetDataRef TD, LLVMValueRef GlobalVar)} */
    public static @NativeType("unsigned int") int LLVMPreferredAlignmentOfGlobal(@NativeType("LLVMTargetDataRef") long TD, @NativeType("LLVMValueRef") long GlobalVar) {
        return $.PreferredAlignmentOfGlobal(TD, GlobalVar);
    }

    // --- [ LLVMElementAtOffset ] ---

    /** {@code unsigned int LLVMElementAtOffset(LLVMTargetDataRef TD, LLVMTypeRef StructTy, unsigned long long Offset)} */
    public static @NativeType("unsigned int") int LLVMElementAtOffset(@NativeType("LLVMTargetDataRef") long TD, @NativeType("LLVMTypeRef") long StructTy, @NativeType("unsigned long long") long Offset) {
        return $.ElementAtOffset(TD, StructTy, Offset);
    }

    // --- [ LLVMOffsetOfElement ] ---

    /** {@code unsigned long long LLVMOffsetOfElement(LLVMTargetDataRef TD, LLVMTypeRef StructTy, unsigned int Element)} */
    public static @NativeType("unsigned long long") long LLVMOffsetOfElement(@NativeType("LLVMTargetDataRef") long TD, @NativeType("LLVMTypeRef") long StructTy, @NativeType("unsigned int") int Element) {
        return $.OffsetOfElement(TD, StructTy, Element);
    }

}