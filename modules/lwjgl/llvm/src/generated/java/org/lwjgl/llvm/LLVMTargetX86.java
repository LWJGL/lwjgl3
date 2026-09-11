/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTargetX86 {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializeX86TargetInfo();
        void InitializeX86Target();
        void InitializeX86TargetMC();
        void InitializeX86TargetMCA();
        void InitializeX86AsmPrinter();
        void InitializeX86AsmParser();
        void InitializeX86Disassembler();
    }

    protected LLVMTargetX86() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializeX86TargetInfo ] ---

    /** {@code void LLVMInitializeX86TargetInfo(void)} */
    public static void LLVMInitializeX86TargetInfo() {
        $.InitializeX86TargetInfo();
    }

    // --- [ LLVMInitializeX86Target ] ---

    /** {@code void LLVMInitializeX86Target(void)} */
    public static void LLVMInitializeX86Target() {
        $.InitializeX86Target();
    }

    // --- [ LLVMInitializeX86TargetMC ] ---

    /** {@code void LLVMInitializeX86TargetMC(void)} */
    public static void LLVMInitializeX86TargetMC() {
        $.InitializeX86TargetMC();
    }

    // --- [ LLVMInitializeX86TargetMCA ] ---

    /** {@code void LLVMInitializeX86TargetMCA(void)} */
    public static void LLVMInitializeX86TargetMCA() {
        $.InitializeX86TargetMCA();
    }

    // --- [ LLVMInitializeX86AsmPrinter ] ---

    /** {@code void LLVMInitializeX86AsmPrinter(void)} */
    public static void LLVMInitializeX86AsmPrinter() {
        $.InitializeX86AsmPrinter();
    }

    // --- [ LLVMInitializeX86AsmParser ] ---

    /** {@code void LLVMInitializeX86AsmParser(void)} */
    public static void LLVMInitializeX86AsmParser() {
        $.InitializeX86AsmParser();
    }

    // --- [ LLVMInitializeX86Disassembler ] ---

    /** {@code void LLVMInitializeX86Disassembler(void)} */
    public static void LLVMInitializeX86Disassembler() {
        $.InitializeX86Disassembler();
    }

}