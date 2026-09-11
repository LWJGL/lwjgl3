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

public class LLVMBitReader {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMBooleanInt boolean ParseBitcode(@FFMPointer long MemBuf, @FFMPointer long OutModule, @FFMPointer long OutMessage);
        @FFMBooleanInt boolean ParseBitcode2(@FFMPointer long MemBuf, @FFMPointer long OutModule);
        @FFMBooleanInt boolean ParseBitcodeInContext(@FFMPointer long ContextRef, @FFMPointer long MemBuf, @FFMPointer long OutModule, @FFMPointer long OutMessage);
        @FFMBooleanInt boolean ParseBitcodeInContext2(@FFMPointer long ContextRef, @FFMPointer long MemBuf, @FFMPointer long OutModule);
        @FFMBooleanInt boolean GetBitcodeModuleInContext(@FFMPointer long ContextRef, @FFMPointer long MemBuf, @FFMPointer long OutM, @FFMPointer long OutMessage);
        @FFMBooleanInt boolean GetBitcodeModuleInContext2(@FFMPointer long ContextRef, @FFMPointer long MemBuf, @FFMPointer long OutM);
        @FFMBooleanInt boolean GetBitcodeModule(@FFMPointer long MemBuf, @FFMPointer long OutM, @FFMPointer long OutMessage);
        @FFMBooleanInt boolean GetBitcodeModule2(@FFMPointer long MemBuf, @FFMPointer long OutM);
    }

    protected LLVMBitReader() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMParseBitcode ] ---

    /** {@code LLVMBool LLVMParseBitcode(LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutModule, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMParseBitcode(@NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutModule, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            check(OutModule, 1);
            check(OutMessage, 1);
        }
        return $.ParseBitcode(MemBuf, memAddress(OutModule), memAddress(OutMessage));
    }

    // --- [ LLVMParseBitcode2 ] ---

    /** {@code LLVMBool LLVMParseBitcode2(LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutModule)} */
    public static @NativeType("LLVMBool") boolean LLVMParseBitcode2(@NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutModule) {
        if (CHECKS) {
            check(OutModule, 1);
        }
        return $.ParseBitcode2(MemBuf, memAddress(OutModule));
    }

    // --- [ LLVMParseBitcodeInContext ] ---

    /** {@code LLVMBool LLVMParseBitcodeInContext(LLVMContextRef ContextRef, LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutModule, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMParseBitcodeInContext(@NativeType("LLVMContextRef") long ContextRef, @NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutModule, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            check(OutModule, 1);
            check(OutMessage, 1);
        }
        return $.ParseBitcodeInContext(ContextRef, MemBuf, memAddress(OutModule), memAddress(OutMessage));
    }

    // --- [ LLVMParseBitcodeInContext2 ] ---

    /** {@code LLVMBool LLVMParseBitcodeInContext2(LLVMContextRef ContextRef, LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutModule)} */
    public static @NativeType("LLVMBool") boolean LLVMParseBitcodeInContext2(@NativeType("LLVMContextRef") long ContextRef, @NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutModule) {
        if (CHECKS) {
            check(OutModule, 1);
        }
        return $.ParseBitcodeInContext2(ContextRef, MemBuf, memAddress(OutModule));
    }

    // --- [ LLVMGetBitcodeModuleInContext ] ---

    /** {@code LLVMBool LLVMGetBitcodeModuleInContext(LLVMContextRef ContextRef, LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutM, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMGetBitcodeModuleInContext(@NativeType("LLVMContextRef") long ContextRef, @NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutM, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            check(OutM, 1);
            check(OutMessage, 1);
        }
        return $.GetBitcodeModuleInContext(ContextRef, MemBuf, memAddress(OutM), memAddress(OutMessage));
    }

    // --- [ LLVMGetBitcodeModuleInContext2 ] ---

    /** {@code LLVMBool LLVMGetBitcodeModuleInContext2(LLVMContextRef ContextRef, LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutM)} */
    public static @NativeType("LLVMBool") boolean LLVMGetBitcodeModuleInContext2(@NativeType("LLVMContextRef") long ContextRef, @NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutM) {
        if (CHECKS) {
            check(OutM, 1);
        }
        return $.GetBitcodeModuleInContext2(ContextRef, MemBuf, memAddress(OutM));
    }

    // --- [ LLVMGetBitcodeModule ] ---

    /** {@code LLVMBool LLVMGetBitcodeModule(LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutM, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMGetBitcodeModule(@NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutM, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            check(OutM, 1);
            check(OutMessage, 1);
        }
        return $.GetBitcodeModule(MemBuf, memAddress(OutM), memAddress(OutMessage));
    }

    // --- [ LLVMGetBitcodeModule2 ] ---

    /** {@code LLVMBool LLVMGetBitcodeModule2(LLVMMemoryBufferRef MemBuf, LLVMModuleRef * OutM)} */
    public static @NativeType("LLVMBool") boolean LLVMGetBitcodeModule2(@NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMModuleRef *") PointerBuffer OutM) {
        if (CHECKS) {
            check(OutM, 1);
        }
        return $.GetBitcodeModule2(MemBuf, memAddress(OutM));
    }

}