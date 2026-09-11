/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTargetWebAssembly {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializeWebAssemblyTargetInfo();
        void InitializeWebAssemblyTarget();
        void InitializeWebAssemblyTargetMC();
        void InitializeWebAssemblyAsmPrinter();
        void InitializeWebAssemblyAsmParser();
        void InitializeWebAssemblyDisassembler();
    }

    protected LLVMTargetWebAssembly() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializeWebAssemblyTargetInfo ] ---

    /** {@code void LLVMInitializeWebAssemblyTargetInfo(void)} */
    public static void LLVMInitializeWebAssemblyTargetInfo() {
        $.InitializeWebAssemblyTargetInfo();
    }

    // --- [ LLVMInitializeWebAssemblyTarget ] ---

    /** {@code void LLVMInitializeWebAssemblyTarget(void)} */
    public static void LLVMInitializeWebAssemblyTarget() {
        $.InitializeWebAssemblyTarget();
    }

    // --- [ LLVMInitializeWebAssemblyTargetMC ] ---

    /** {@code void LLVMInitializeWebAssemblyTargetMC(void)} */
    public static void LLVMInitializeWebAssemblyTargetMC() {
        $.InitializeWebAssemblyTargetMC();
    }

    // --- [ LLVMInitializeWebAssemblyAsmPrinter ] ---

    /** {@code void LLVMInitializeWebAssemblyAsmPrinter(void)} */
    public static void LLVMInitializeWebAssemblyAsmPrinter() {
        $.InitializeWebAssemblyAsmPrinter();
    }

    // --- [ LLVMInitializeWebAssemblyAsmParser ] ---

    /** {@code void LLVMInitializeWebAssemblyAsmParser(void)} */
    public static void LLVMInitializeWebAssemblyAsmParser() {
        $.InitializeWebAssemblyAsmParser();
    }

    // --- [ LLVMInitializeWebAssemblyDisassembler ] ---

    /** {@code void LLVMInitializeWebAssemblyDisassembler(void)} */
    public static void LLVMInitializeWebAssemblyDisassembler() {
        $.InitializeWebAssemblyDisassembler();
    }

}