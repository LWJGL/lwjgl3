/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTargetMips {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializeMipsTargetInfo();
        void InitializeMipsTarget();
        void InitializeMipsTargetMC();
        void InitializeMipsAsmPrinter();
        void InitializeMipsAsmParser();
        void InitializeMipsDisassembler();
    }

    protected LLVMTargetMips() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializeMipsTargetInfo ] ---

    /** {@code void LLVMInitializeMipsTargetInfo(void)} */
    public static void LLVMInitializeMipsTargetInfo() {
        $.InitializeMipsTargetInfo();
    }

    // --- [ LLVMInitializeMipsTarget ] ---

    /** {@code void LLVMInitializeMipsTarget(void)} */
    public static void LLVMInitializeMipsTarget() {
        $.InitializeMipsTarget();
    }

    // --- [ LLVMInitializeMipsTargetMC ] ---

    /** {@code void LLVMInitializeMipsTargetMC(void)} */
    public static void LLVMInitializeMipsTargetMC() {
        $.InitializeMipsTargetMC();
    }

    // --- [ LLVMInitializeMipsAsmPrinter ] ---

    /** {@code void LLVMInitializeMipsAsmPrinter(void)} */
    public static void LLVMInitializeMipsAsmPrinter() {
        $.InitializeMipsAsmPrinter();
    }

    // --- [ LLVMInitializeMipsAsmParser ] ---

    /** {@code void LLVMInitializeMipsAsmParser(void)} */
    public static void LLVMInitializeMipsAsmParser() {
        $.InitializeMipsAsmParser();
    }

    // --- [ LLVMInitializeMipsDisassembler ] ---

    /** {@code void LLVMInitializeMipsDisassembler(void)} */
    public static void LLVMInitializeMipsDisassembler() {
        $.InitializeMipsDisassembler();
    }

}