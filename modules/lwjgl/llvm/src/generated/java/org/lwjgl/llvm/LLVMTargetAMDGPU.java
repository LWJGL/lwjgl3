/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTargetAMDGPU {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializeAMDGPUTargetInfo();
        void InitializeAMDGPUTarget();
        void InitializeAMDGPUTargetMC();
        void InitializeAMDGPUTargetMCA();
        void InitializeAMDGPUAsmPrinter();
        void InitializeAMDGPUAsmParser();
        void InitializeAMDGPUDisassembler();
    }

    protected LLVMTargetAMDGPU() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializeAMDGPUTargetInfo ] ---

    /** {@code void LLVMInitializeAMDGPUTargetInfo(void)} */
    public static void LLVMInitializeAMDGPUTargetInfo() {
        $.InitializeAMDGPUTargetInfo();
    }

    // --- [ LLVMInitializeAMDGPUTarget ] ---

    /** {@code void LLVMInitializeAMDGPUTarget(void)} */
    public static void LLVMInitializeAMDGPUTarget() {
        $.InitializeAMDGPUTarget();
    }

    // --- [ LLVMInitializeAMDGPUTargetMC ] ---

    /** {@code void LLVMInitializeAMDGPUTargetMC(void)} */
    public static void LLVMInitializeAMDGPUTargetMC() {
        $.InitializeAMDGPUTargetMC();
    }

    // --- [ LLVMInitializeAMDGPUTargetMCA ] ---

    /** {@code void LLVMInitializeAMDGPUTargetMCA(void)} */
    public static void LLVMInitializeAMDGPUTargetMCA() {
        $.InitializeAMDGPUTargetMCA();
    }

    // --- [ LLVMInitializeAMDGPUAsmPrinter ] ---

    /** {@code void LLVMInitializeAMDGPUAsmPrinter(void)} */
    public static void LLVMInitializeAMDGPUAsmPrinter() {
        $.InitializeAMDGPUAsmPrinter();
    }

    // --- [ LLVMInitializeAMDGPUAsmParser ] ---

    /** {@code void LLVMInitializeAMDGPUAsmParser(void)} */
    public static void LLVMInitializeAMDGPUAsmParser() {
        $.InitializeAMDGPUAsmParser();
    }

    // --- [ LLVMInitializeAMDGPUDisassembler ] ---

    /** {@code void LLVMInitializeAMDGPUDisassembler(void)} */
    public static void LLVMInitializeAMDGPUDisassembler() {
        $.InitializeAMDGPUDisassembler();
    }

}