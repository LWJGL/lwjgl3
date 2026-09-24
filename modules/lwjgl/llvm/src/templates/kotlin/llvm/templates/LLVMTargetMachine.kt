/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val LLVMTargetMachine = "LLVMTargetMachine".nativeClass(
    Module.LLVM,
    prefixConstant = "LLVM",
    prefixMethod = "LLVM",
    binding = LLVM_BINDING_DELEGATE
) {
    LLVMCodeGenOptLevel.values(
        "CodeGenLevelNone".."0",
        "CodeGenLevelLess",
        "CodeGenLevelDefault",
        "CodeGenLevelAggressive"
    )

    LLVMRelocMode.values(
        "RelocDefault".."0",
        "RelocStatic",
        "RelocPIC",
        "RelocDynamicNoPic",
        "RelocROPI",
        "RelocRWPI",
        "RelocROPI_RWPI"
    )

    LLVMCodeModel.values(
        "CodeModelDefault".."0",
        "CodeModelJITDefault",
        "CodeModelTiny",
        "CodeModelSmall",
        "CodeModelKernel",
        "CodeModelMedium",
        "CodeModelLarge"
    )

    LLVMCodeGenFileType.values(
        "AssemblyFile".."0",
        "ObjectFile"
    )

    LLVMGlobalISelAbortMode.values(
        "GlobalISelAbortEnable".."0",
        "GlobalISelAbortDisable",
        "GlobalISelAbortDisableWithDiag"
    )

    LLVMTargetRef(
        "GetFirstTarget",

        void()
    )

    LLVMTargetRef(
        "GetNextTarget",

        LLVMTargetRef("T")
    )

    LLVMTargetRef(
        "GetTargetFromName",

        charUTF8.const.p("Name")
    )

    LLVMBool(
        "GetTargetFromTriple",

        charUTF8.const.p("Triple"),
        Check(1)..LLVMTargetRef.p("T"),
        Check(1)..charUTF8.p.p("ErrorMessage")
    )

    charUTF8.const.p(
        "GetTargetName",

        LLVMTargetRef("T")
    )

    charUTF8.const.p(
        "GetTargetDescription",

        LLVMTargetRef("T")
    )

    LLVMBool(
        "TargetHasJIT",

        LLVMTargetRef("T")
    )

    LLVMBool(
        "TargetHasTargetMachine",

        LLVMTargetRef("T")
    )

    LLVMBool(
        "TargetHasAsmBackend",

        LLVMTargetRef("T")
    )

    LLVMTargetMachineOptionsRef(
        "CreateTargetMachineOptions",

        void()
    )

    void(
        "DisposeTargetMachineOptions",

        LLVMTargetMachineOptionsRef("Options")
    )

    void(
        "TargetMachineOptionsSetCPU",

        LLVMTargetMachineOptionsRef("Options"),
        charUTF8.const.p("CPU")
    )

    void(
        "TargetMachineOptionsSetFeatures",

        LLVMTargetMachineOptionsRef("Options"),
        charUTF8.const.p("Features")
    )

    void(
        "TargetMachineOptionsSetABI",

        LLVMTargetMachineOptionsRef("Options"),
        charUTF8.const.p("ABI")
    )

    void(
        "TargetMachineOptionsSetCodeGenOptLevel",

        LLVMTargetMachineOptionsRef("Options"),
        LLVMCodeGenOptLevel("Level")
    )

    void(
        "TargetMachineOptionsSetRelocMode",

        LLVMTargetMachineOptionsRef("Options"),
        LLVMRelocMode("Reloc")
    )

    void(
        "TargetMachineOptionsSetCodeModel",

        LLVMTargetMachineOptionsRef("Options"),
        LLVMCodeModel("CodeModel")
    )

    LLVMTargetMachineRef(
        "CreateTargetMachineWithOptions",

        LLVMTargetRef("T"),
        charUTF8.const.p("Triple"),
        LLVMTargetMachineOptionsRef("Options")
    )

    LLVMTargetMachineRef(
        "CreateTargetMachine",

        LLVMTargetRef("T"),
        charUTF8.const.p("Triple"),
        charUTF8.const.p("CPU"),
        charUTF8.const.p("Features"),
        LLVMCodeGenOptLevel("Level"),
        LLVMRelocMode("Reloc"),
        LLVMCodeModel("CodeModel")
    )

    void(
        "DisposeTargetMachine",

        LLVMTargetMachineRef("T")
    )

    LLVMTargetRef(
        "GetTargetMachineTarget",

        LLVMTargetMachineRef("T")
    )

    charUTF8.p(
        "GetTargetMachineTriple",

        LLVMTargetMachineRef("T")
    )

    charUTF8.p(
        "GetTargetMachineCPU",

        LLVMTargetMachineRef("T")
    )

    charUTF8.p(
        "GetTargetMachineFeatureString",

        LLVMTargetMachineRef("T")
    )

    LLVMTargetDataRef(
        "CreateTargetDataLayout",

        LLVMTargetMachineRef("T")
    )

    void(
        "SetTargetMachineAsmVerbosity",

        LLVMTargetMachineRef("T"),
        LLVMBool("VerboseAsm")
    )

    void(
        "SetTargetMachineFastISel",

        LLVMTargetMachineRef("T"),
        LLVMBool("Enable")
    )

    void(
        "SetTargetMachineGlobalISel",

        LLVMTargetMachineRef("T"),
        LLVMBool("Enable")
    )

    void(
        "SetTargetMachineGlobalISelAbort",

        LLVMTargetMachineRef("T"),
        LLVMGlobalISelAbortMode("Mode")
    )

    void(
        "SetTargetMachineMachineOutliner",

        LLVMTargetMachineRef("T"),
        LLVMBool("Enable")
    )

    LLVMBool(
        "TargetMachineEmitToFile",

        LLVMTargetMachineRef("T"),
        LLVMModuleRef("M"),
        charUTF8.const.p("Filename"),
        LLVMCodeGenFileType("codegen"),
        Check(1)..charUTF8.p.p("ErrorMessage")
    )

    LLVMBool(
        "TargetMachineEmitToMemoryBuffer",

        LLVMTargetMachineRef("T"),
        LLVMModuleRef("M"),
        LLVMCodeGenFileType("codegen"),
        Check(1)..charUTF8.p.p("ErrorMessage"),
        Check(1)..LLVMMemoryBufferRef.p("OutMemBuf")
    )

    charUTF8.p(
        "GetDefaultTargetTriple",

        void()
    )

    charUTF8.p(
        "NormalizeTargetTriple",

        charUTF8.const.p("triple")
    )

    charUTF8.p(
        "GetHostCPUName",

        void()
    )

    charUTF8.p(
        "GetHostCPUFeatures",

        void()
    )

    void(
        "AddAnalysisPasses",

        LLVMTargetMachineRef("T"),
        LLVMPassManagerRef("PM")
    )
}