/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTargetPowerPC {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializePowerPCTargetInfo();
        void InitializePowerPCTarget();
        void InitializePowerPCTargetMC();
        void InitializePowerPCAsmPrinter();
        void InitializePowerPCAsmParser();
        void InitializePowerPCDisassembler();
    }

    protected LLVMTargetPowerPC() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializePowerPCTargetInfo ] ---

    /** {@code void LLVMInitializePowerPCTargetInfo(void)} */
    public static void LLVMInitializePowerPCTargetInfo() {
        $.InitializePowerPCTargetInfo();
    }

    // --- [ LLVMInitializePowerPCTarget ] ---

    /** {@code void LLVMInitializePowerPCTarget(void)} */
    public static void LLVMInitializePowerPCTarget() {
        $.InitializePowerPCTarget();
    }

    // --- [ LLVMInitializePowerPCTargetMC ] ---

    /** {@code void LLVMInitializePowerPCTargetMC(void)} */
    public static void LLVMInitializePowerPCTargetMC() {
        $.InitializePowerPCTargetMC();
    }

    // --- [ LLVMInitializePowerPCAsmPrinter ] ---

    /** {@code void LLVMInitializePowerPCAsmPrinter(void)} */
    public static void LLVMInitializePowerPCAsmPrinter() {
        $.InitializePowerPCAsmPrinter();
    }

    // --- [ LLVMInitializePowerPCAsmParser ] ---

    /** {@code void LLVMInitializePowerPCAsmParser(void)} */
    public static void LLVMInitializePowerPCAsmParser() {
        $.InitializePowerPCAsmParser();
    }

    // --- [ LLVMInitializePowerPCDisassembler ] ---

    /** {@code void LLVMInitializePowerPCDisassembler(void)} */
    public static void LLVMInitializePowerPCDisassembler() {
        $.InitializePowerPCDisassembler();
    }

}