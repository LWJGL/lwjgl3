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

public class LLVMDisassembler {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long CreateDisasm(@FFMPointer long TripleName, @FFMNullable @FFMPointer long DisInfo, int TagType, @FFMNullable @FFMPointer long GetOpInfo, @FFMNullable @FFMPointer long SymbolLookUp);
        @FFMPointer long CreateDisasmCPU(@FFMPointer long Triple, @FFMPointer long CPU, @FFMNullable @FFMPointer long DisInfo, int TagType, @FFMNullable @FFMPointer long GetOpInfo, @FFMNullable @FFMPointer long SymbolLookUp);
        @FFMPointer long CreateDisasmCPUFeatures(@FFMPointer long Triple, @FFMPointer long CPU, @FFMPointer long Features, @FFMNullable @FFMPointer long DisInfo, int TagType, @FFMNullable @FFMPointer long GetOpInfo, @FFMNullable @FFMPointer long SymbolLookUp);
        int SetDisasmOptions(@FFMPointer long DC, long Options);
        void DisasmDispose(@FFMPointer long DC);
        long DisasmInstruction(@FFMPointer long DC, @FFMPointer long Bytes, long BytesSize, long PC, @FFMPointer long OutString, long OutStringSize);
    }

    public static final int
        LLVMDisassembler_VariantKind_None                    = 0,
        LLVMDisassembler_VariantKind_ARM_HI16                = 1,
        LLVMDisassembler_VariantKind_ARM_LO16                = 2,
        LLVMDisassembler_VariantKind_ARM64_PAGE              = 1,
        LLVMDisassembler_VariantKind_ARM64_PAGEOFF           = 2,
        LLVMDisassembler_VariantKind_ARM64_GOTPAGE           = 3,
        LLVMDisassembler_VariantKind_ARM64_GOTPAGEOFF        = 4,
        LLVMDisassembler_VariantKind_ARM64_TLVP              = 5,
        LLVMDisassembler_VariantKind_ARM64_TLVOFF            = 6,
        LLVMDisassembler_ReferenceType_InOut_None            = 0,
        LLVMDisassembler_ReferenceType_In_Branch             = 1,
        LLVMDisassembler_ReferenceType_In_PCrel_Load         = 2,
        LLVMDisassembler_ReferenceType_Out_SymbolStub        = 1,
        LLVMDisassembler_ReferenceType_Out_LitPool_SymAddr   = 2,
        LLVMDisassembler_ReferenceType_Out_LitPool_CstrAddr  = 3,
        LLVMDisassembler_ReferenceType_Out_Objc_CFString_Ref = 4,
        LLVMDisassembler_ReferenceType_Out_Objc_Message      = 5,
        LLVMDisassembler_ReferenceType_Out_Objc_Message_Ref  = 6,
        LLVMDisassembler_ReferenceType_Out_Objc_Selector_Ref = 7,
        LLVMDisassembler_ReferenceType_Out_Objc_Class_Ref    = 8,
        LLVMDisassembler_ReferenceType_DeMangled_Name        = 9;

    public static final long
        LLVMDisassembler_ReferenceType_In_ARM64_ADRP   = 0x100000001L,
        LLVMDisassembler_ReferenceType_In_ARM64_ADDXri = 0x100000002L,
        LLVMDisassembler_ReferenceType_In_ARM64_LDRXui = 0x100000003L,
        LLVMDisassembler_ReferenceType_In_ARM64_LDRXl  = 0x100000004L,
        LLVMDisassembler_ReferenceType_In_ARM64_ADR    = 0x100000005L;

    public static final int
        LLVMDisassembler_Option_UseMarkup         = 1,
        LLVMDisassembler_Option_PrintImmHex       = 2,
        LLVMDisassembler_Option_AsmPrinterVariant = 4,
        LLVMDisassembler_Option_SetInstrComments  = 8,
        LLVMDisassembler_Option_PrintLatency      = 16,
        LLVMDisassembler_Option_Color             = 32;

    protected LLVMDisassembler() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMCreateDisasm ] ---

    /** {@code LLVMDisasmContextRef LLVMCreateDisasm(char const * TripleName, void * DisInfo, int TagType, int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *) GetOpInfo, char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **) SymbolLookUp)} */
    public static @NativeType("LLVMDisasmContextRef") long LLVMCreateDisasm(@NativeType("char const *") ByteBuffer TripleName, @NativeType("void *") long DisInfo, int TagType, @Nullable @NativeType("int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *)") LLVMOpInfoCallback GetOpInfo, @Nullable @NativeType("char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **)") LLVMSymbolLookupCallback SymbolLookUp) {
        if (CHECKS) {
            checkNT1(TripleName);
        }
        return $.CreateDisasm(memAddress(TripleName), DisInfo, TagType, memAddressSafe(GetOpInfo), memAddressSafe(SymbolLookUp));
    }

    /** {@code LLVMDisasmContextRef LLVMCreateDisasm(char const * TripleName, void * DisInfo, int TagType, int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *) GetOpInfo, char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **) SymbolLookUp)} */
    public static @NativeType("LLVMDisasmContextRef") long LLVMCreateDisasm(@NativeType("char const *") CharSequence TripleName, @NativeType("void *") long DisInfo, int TagType, @Nullable @NativeType("int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *)") LLVMOpInfoCallback GetOpInfo, @Nullable @NativeType("char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **)") LLVMSymbolLookupCallback SymbolLookUp) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(TripleName, true);
            var TripleNameEncoded = stack.getPointerAddress();
            return $.CreateDisasm(TripleNameEncoded, DisInfo, TagType, memAddressSafe(GetOpInfo), memAddressSafe(SymbolLookUp));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMCreateDisasmCPU ] ---

    /** {@code LLVMDisasmContextRef LLVMCreateDisasmCPU(char const * Triple, char const * CPU, void * DisInfo, int TagType, int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *) GetOpInfo, char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **) SymbolLookUp)} */
    public static @NativeType("LLVMDisasmContextRef") long LLVMCreateDisasmCPU(@NativeType("char const *") ByteBuffer Triple, @NativeType("char const *") ByteBuffer CPU, @NativeType("void *") long DisInfo, int TagType, @Nullable @NativeType("int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *)") LLVMOpInfoCallback GetOpInfo, @Nullable @NativeType("char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **)") LLVMSymbolLookupCallback SymbolLookUp) {
        if (CHECKS) {
            checkNT1(Triple);
            checkNT1(CPU);
        }
        return $.CreateDisasmCPU(memAddress(Triple), memAddress(CPU), DisInfo, TagType, memAddressSafe(GetOpInfo), memAddressSafe(SymbolLookUp));
    }

    /** {@code LLVMDisasmContextRef LLVMCreateDisasmCPU(char const * Triple, char const * CPU, void * DisInfo, int TagType, int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *) GetOpInfo, char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **) SymbolLookUp)} */
    public static @NativeType("LLVMDisasmContextRef") long LLVMCreateDisasmCPU(@NativeType("char const *") CharSequence Triple, @NativeType("char const *") CharSequence CPU, @NativeType("void *") long DisInfo, int TagType, @Nullable @NativeType("int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *)") LLVMOpInfoCallback GetOpInfo, @Nullable @NativeType("char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **)") LLVMSymbolLookupCallback SymbolLookUp) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Triple, true);
            var TripleEncoded = stack.getPointerAddress();
            stack.nUTF8(CPU, true);
            var CPUEncoded = stack.getPointerAddress();
            return $.CreateDisasmCPU(TripleEncoded, CPUEncoded, DisInfo, TagType, memAddressSafe(GetOpInfo), memAddressSafe(SymbolLookUp));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMCreateDisasmCPUFeatures ] ---

    /** {@code LLVMDisasmContextRef LLVMCreateDisasmCPUFeatures(char const * Triple, char const * CPU, char const * Features, void * DisInfo, int TagType, int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *) GetOpInfo, char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **) SymbolLookUp)} */
    public static @NativeType("LLVMDisasmContextRef") long LLVMCreateDisasmCPUFeatures(@NativeType("char const *") ByteBuffer Triple, @NativeType("char const *") ByteBuffer CPU, @NativeType("char const *") ByteBuffer Features, @NativeType("void *") long DisInfo, int TagType, @Nullable @NativeType("int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *)") LLVMOpInfoCallback GetOpInfo, @Nullable @NativeType("char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **)") LLVMSymbolLookupCallback SymbolLookUp) {
        if (CHECKS) {
            checkNT1(Triple);
            checkNT1(CPU);
            checkNT1(Features);
        }
        return $.CreateDisasmCPUFeatures(memAddress(Triple), memAddress(CPU), memAddress(Features), DisInfo, TagType, memAddressSafe(GetOpInfo), memAddressSafe(SymbolLookUp));
    }

    /** {@code LLVMDisasmContextRef LLVMCreateDisasmCPUFeatures(char const * Triple, char const * CPU, char const * Features, void * DisInfo, int TagType, int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *) GetOpInfo, char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **) SymbolLookUp)} */
    public static @NativeType("LLVMDisasmContextRef") long LLVMCreateDisasmCPUFeatures(@NativeType("char const *") CharSequence Triple, @NativeType("char const *") CharSequence CPU, @NativeType("char const *") CharSequence Features, @NativeType("void *") long DisInfo, int TagType, @Nullable @NativeType("int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *)") LLVMOpInfoCallback GetOpInfo, @Nullable @NativeType("char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **)") LLVMSymbolLookupCallback SymbolLookUp) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Triple, true);
            var TripleEncoded = stack.getPointerAddress();
            stack.nUTF8(CPU, true);
            var CPUEncoded = stack.getPointerAddress();
            stack.nUTF8(Features, true);
            var FeaturesEncoded = stack.getPointerAddress();
            return $.CreateDisasmCPUFeatures(TripleEncoded, CPUEncoded, FeaturesEncoded, DisInfo, TagType, memAddressSafe(GetOpInfo), memAddressSafe(SymbolLookUp));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMSetDisasmOptions ] ---

    /** {@code int LLVMSetDisasmOptions(LLVMDisasmContextRef DC, uint64_t Options)} */
    public static int LLVMSetDisasmOptions(@NativeType("LLVMDisasmContextRef") long DC, @NativeType("uint64_t") long Options) {
        return $.SetDisasmOptions(DC, Options);
    }

    // --- [ LLVMDisasmDispose ] ---

    /** {@code void LLVMDisasmDispose(LLVMDisasmContextRef DC)} */
    public static void LLVMDisasmDispose(@NativeType("LLVMDisasmContextRef") long DC) {
        $.DisasmDispose(DC);
    }

    // --- [ LLVMDisasmInstruction ] ---

    /** {@code size_t LLVMDisasmInstruction(LLVMDisasmContextRef DC, uint8_t * Bytes, uint64_t BytesSize, uint64_t PC, char * OutString, size_t OutStringSize)} */
    public static @NativeType("size_t") long LLVMDisasmInstruction(@NativeType("LLVMDisasmContextRef") long DC, @NativeType("uint8_t *") ByteBuffer Bytes, @NativeType("uint64_t") long PC, @NativeType("char *") ByteBuffer OutString) {
        return $.DisasmInstruction(DC, memAddress(Bytes), (long)Bytes.remaining(), PC, memAddress(OutString), (long)OutString.remaining());
    }

}