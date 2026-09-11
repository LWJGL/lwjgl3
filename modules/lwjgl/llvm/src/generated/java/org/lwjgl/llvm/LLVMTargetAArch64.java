/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTargetAArch64 {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializeAArch64TargetInfo();
        void InitializeAArch64Target();
        void InitializeAArch64TargetMC();
        void InitializeAArch64AsmPrinter();
        void InitializeAArch64AsmParser();
        void InitializeAArch64Disassembler();
    }

    protected LLVMTargetAArch64() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializeAArch64TargetInfo ] ---

    /** {@code void LLVMInitializeAArch64TargetInfo(void)} */
    public static void LLVMInitializeAArch64TargetInfo() {
        $.InitializeAArch64TargetInfo();
    }

    // --- [ LLVMInitializeAArch64Target ] ---

    /** {@code void LLVMInitializeAArch64Target(void)} */
    public static void LLVMInitializeAArch64Target() {
        $.InitializeAArch64Target();
    }

    // --- [ LLVMInitializeAArch64TargetMC ] ---

    /** {@code void LLVMInitializeAArch64TargetMC(void)} */
    public static void LLVMInitializeAArch64TargetMC() {
        $.InitializeAArch64TargetMC();
    }

    // --- [ LLVMInitializeAArch64AsmPrinter ] ---

    /** {@code void LLVMInitializeAArch64AsmPrinter(void)} */
    public static void LLVMInitializeAArch64AsmPrinter() {
        $.InitializeAArch64AsmPrinter();
    }

    // --- [ LLVMInitializeAArch64AsmParser ] ---

    /** {@code void LLVMInitializeAArch64AsmParser(void)} */
    public static void LLVMInitializeAArch64AsmParser() {
        $.InitializeAArch64AsmParser();
    }

    // --- [ LLVMInitializeAArch64Disassembler ] ---

    /** {@code void LLVMInitializeAArch64Disassembler(void)} */
    public static void LLVMInitializeAArch64Disassembler() {
        $.InitializeAArch64Disassembler();
    }

}