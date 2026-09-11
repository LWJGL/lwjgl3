/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTargetARM {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializeARMTargetInfo();
        void InitializeARMTarget();
        void InitializeARMTargetMC();
        void InitializeARMAsmPrinter();
        void InitializeARMAsmParser();
        void InitializeARMDisassembler();
    }

    protected LLVMTargetARM() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializeARMTargetInfo ] ---

    /** {@code void LLVMInitializeARMTargetInfo(void)} */
    public static void LLVMInitializeARMTargetInfo() {
        $.InitializeARMTargetInfo();
    }

    // --- [ LLVMInitializeARMTarget ] ---

    /** {@code void LLVMInitializeARMTarget(void)} */
    public static void LLVMInitializeARMTarget() {
        $.InitializeARMTarget();
    }

    // --- [ LLVMInitializeARMTargetMC ] ---

    /** {@code void LLVMInitializeARMTargetMC(void)} */
    public static void LLVMInitializeARMTargetMC() {
        $.InitializeARMTargetMC();
    }

    // --- [ LLVMInitializeARMAsmPrinter ] ---

    /** {@code void LLVMInitializeARMAsmPrinter(void)} */
    public static void LLVMInitializeARMAsmPrinter() {
        $.InitializeARMAsmPrinter();
    }

    // --- [ LLVMInitializeARMAsmParser ] ---

    /** {@code void LLVMInitializeARMAsmParser(void)} */
    public static void LLVMInitializeARMAsmParser() {
        $.InitializeARMAsmParser();
    }

    // --- [ LLVMInitializeARMDisassembler ] ---

    /** {@code void LLVMInitializeARMDisassembler(void)} */
    public static void LLVMInitializeARMDisassembler() {
        $.InitializeARMDisassembler();
    }

}