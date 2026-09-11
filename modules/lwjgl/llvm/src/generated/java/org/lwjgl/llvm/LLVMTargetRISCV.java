/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTargetRISCV {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializeRISCVTargetInfo();
        void InitializeRISCVTarget();
        void InitializeRISCVTargetMC();
        void InitializeRISCVTargetMCA();
        void InitializeRISCVAsmPrinter();
        void InitializeRISCVAsmParser();
        void InitializeRISCVDisassembler();
    }

    protected LLVMTargetRISCV() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializeRISCVTargetInfo ] ---

    /** {@code void LLVMInitializeRISCVTargetInfo(void)} */
    public static void LLVMInitializeRISCVTargetInfo() {
        $.InitializeRISCVTargetInfo();
    }

    // --- [ LLVMInitializeRISCVTarget ] ---

    /** {@code void LLVMInitializeRISCVTarget(void)} */
    public static void LLVMInitializeRISCVTarget() {
        $.InitializeRISCVTarget();
    }

    // --- [ LLVMInitializeRISCVTargetMC ] ---

    /** {@code void LLVMInitializeRISCVTargetMC(void)} */
    public static void LLVMInitializeRISCVTargetMC() {
        $.InitializeRISCVTargetMC();
    }

    // --- [ LLVMInitializeRISCVTargetMCA ] ---

    /** {@code void LLVMInitializeRISCVTargetMCA(void)} */
    public static void LLVMInitializeRISCVTargetMCA() {
        $.InitializeRISCVTargetMCA();
    }

    // --- [ LLVMInitializeRISCVAsmPrinter ] ---

    /** {@code void LLVMInitializeRISCVAsmPrinter(void)} */
    public static void LLVMInitializeRISCVAsmPrinter() {
        $.InitializeRISCVAsmPrinter();
    }

    // --- [ LLVMInitializeRISCVAsmParser ] ---

    /** {@code void LLVMInitializeRISCVAsmParser(void)} */
    public static void LLVMInitializeRISCVAsmParser() {
        $.InitializeRISCVAsmParser();
    }

    // --- [ LLVMInitializeRISCVDisassembler ] ---

    /** {@code void LLVMInitializeRISCVDisassembler(void)} */
    public static void LLVMInitializeRISCVDisassembler() {
        $.InitializeRISCVDisassembler();
    }

}