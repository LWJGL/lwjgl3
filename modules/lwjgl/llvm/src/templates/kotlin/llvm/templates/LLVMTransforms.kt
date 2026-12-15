/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val LLVMTransforms = "LLVMTransforms".nativeClass(
    Module.LLVM,
    prefixConstant = "LLVM",
    prefixMethod = "LLVM",
    binding = LLVM_BINDING_DELEGATE
) {
    DeprecatedFunction..void(
        "AddAggressiveInstCombinerPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddCoroEarlyPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddCoroSplitPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddCoroElidePass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddCoroCleanupPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderAddCoroutinePassesToExtensionPoints",

        LLVMPassManagerBuilderRef("PMB")
    )

    DeprecatedFunction..void(
        "AddInstructionCombiningPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddInstructionSimplifyPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddArgumentPromotionPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddConstantMergePass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddMergeFunctionsPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddCalledValuePropagationPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddDeadArgEliminationPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddFunctionAttrsPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddFunctionInliningPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddAlwaysInlinerPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddGlobalDCEPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddGlobalOptimizerPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddIPConstantPropagationPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddPruneEHPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddIPSCCPPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddInternalizePass",

        LLVMPassManagerRef("PM"),
        unsigned_int("AllButMain")
    )

    DeprecatedFunction..void(
        "AddInternalizePassWithMustPreservePredicate",

        LLVMPassManagerRef("PM"),
        opaque_p("Context"),
        LLVMMustPreserve("MustPreserve")
    )

    DeprecatedFunction..void(
        "AddStripDeadPrototypesPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddStripSymbolsPass",

        LLVMPassManagerRef("PM")
    )

    LLVMErrorRef(
        "RunPasses",

        LLVMModuleRef("M"),
        charUTF8.const.p("Passes"),
        LLVMTargetMachineRef("TM"),
        LLVMPassBuilderOptionsRef("Options")
    )

    LLVMErrorRef(
        "RunPassesOnFunction",

        LLVMValueRef("F"),
        charUTF8.const.p("Passes"),
        LLVMTargetMachineRef("TM"),
        LLVMPassBuilderOptionsRef("Options")
    )

    LLVMPassBuilderOptionsRef(
        "CreatePassBuilderOptions",

        void()
    )

    void(
        "PassBuilderOptionsSetVerifyEach",

        LLVMPassBuilderOptionsRef("Options"),
        LLVMBool("VerifyEach")
    )

    void(
        "PassBuilderOptionsSetDebugLogging",

        LLVMPassBuilderOptionsRef("Options"),
        LLVMBool("DebugLogging")
    )

    void(
        "PassBuilderOptionsSetAAPipeline",

        LLVMPassBuilderOptionsRef("Options"),
        charUTF8.const.p("AAPipeline")
    )

    void(
        "PassBuilderOptionsSetLoopInterleaving",

        LLVMPassBuilderOptionsRef("Options"),
        LLVMBool("LoopInterleaving")
    )

    void(
        "PassBuilderOptionsSetLoopVectorization",

        LLVMPassBuilderOptionsRef("Options"),
        LLVMBool("LoopVectorization")
    )

    void(
        "PassBuilderOptionsSetSLPVectorization",

        LLVMPassBuilderOptionsRef("Options"),
        LLVMBool("SLPVectorization")
    )

    void(
        "PassBuilderOptionsSetLoopUnrolling",

        LLVMPassBuilderOptionsRef("Options"),
        LLVMBool("LoopUnrolling")
    )

    void(
        "PassBuilderOptionsSetForgetAllSCEVInLoopUnroll",

        LLVMPassBuilderOptionsRef("Options"),
        LLVMBool("ForgetAllSCEVInLoopUnroll")
    )

    void(
        "PassBuilderOptionsSetLicmMssaOptCap",

        LLVMPassBuilderOptionsRef("Options"),
        unsigned("LicmMssaOptCap"),
    )

    void(
        "PassBuilderOptionsSetLicmMssaNoAccForPromotionCap",

        LLVMPassBuilderOptionsRef("Options"),
        unsigned("LicmMssaNoAccForPromotionCap")
    )

    void(
        "PassBuilderOptionsSetCallGraphProfile",

        LLVMPassBuilderOptionsRef("Options"),
        LLVMBool("CallGraphProfile")
    )

    void(
        "PassBuilderOptionsSetMergeFunctions",

        LLVMPassBuilderOptionsRef("Options"),
        LLVMBool("MergeFunctions")
    )

    void(
        "PassBuilderOptionsSetInlinerThreshold",

        LLVMPassBuilderOptionsRef("Options"),
        int("Threshold")
    )

    void(
        "DisposePassBuilderOptions",

        LLVMPassBuilderOptionsRef("Options")
    )

    DeprecatedFunction..LLVMPassManagerBuilderRef(
        "PassManagerBuilderCreate",

        void()
    )

    DeprecatedFunction..void(
        "PassManagerBuilderDispose",

        LLVMPassManagerBuilderRef("PMB")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderSetOptLevel",

        LLVMPassManagerBuilderRef("PMB"),
        unsigned_int("OptLevel")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderSetSizeLevel",

        LLVMPassManagerBuilderRef("PMB"),
        unsigned_int("SizeLevel")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderSetDisableUnitAtATime",

        LLVMPassManagerBuilderRef("PMB"),
        LLVMBool("Value")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderSetDisableUnrollLoops",

        LLVMPassManagerBuilderRef("PMB"),
        LLVMBool("Value")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderSetDisableSimplifyLibCalls",

        LLVMPassManagerBuilderRef("PMB"),
        LLVMBool("Value")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderUseInlinerWithThreshold",

        LLVMPassManagerBuilderRef("PMB"),
        unsigned_int("Threshold")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderPopulateFunctionPassManager",

        LLVMPassManagerBuilderRef("PMB"),
        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderPopulateModulePassManager",

        LLVMPassManagerBuilderRef("PMB"),
        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "PassManagerBuilderPopulateLTOPassManager",

        LLVMPassManagerBuilderRef("PMB"),
        LLVMPassManagerRef("PM"),
        LLVMBool("Internalize"),
        LLVMBool("RunInliner")
    )

    DeprecatedFunction..void(
        "AddAggressiveDCEPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddDCEPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddBitTrackingDCEPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddAlignmentFromAssumptionsPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddCFGSimplificationPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddDeadStoreEliminationPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddScalarizerPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddMergedLoadStoreMotionPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddGVNPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddNewGVNPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddIndVarSimplifyPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddJumpThreadingPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLICMPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLoopDeletionPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLoopIdiomPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLoopRotatePass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLoopRerollPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLoopUnrollPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLoopUnrollAndJamPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLoopUnswitchPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLowerAtomicPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddMemCpyOptPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddPartiallyInlineLibCallsPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddReassociatePass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddSCCPPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddScalarReplAggregatesPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddScalarReplAggregatesPassSSA",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddScalarReplAggregatesPassWithThreshold",

        LLVMPassManagerRef("PM"),
        int("Threshold")
    )

    DeprecatedFunction..void(
        "AddSimplifyLibCallsPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddTailCallEliminationPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddConstantPropagationPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddDemoteMemoryToRegisterPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddVerifierPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddCorrelatedValuePropagationPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddEarlyCSEPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddEarlyCSEMemSSAPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLowerExpectIntrinsicPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLowerConstantIntrinsicsPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddTypeBasedAliasAnalysisPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddScopedNoAliasAAPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddBasicAliasAnalysisPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddUnifyFunctionExitNodesPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLowerSwitchPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddPromoteMemoryToRegisterPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddAddDiscriminatorsPass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddLoopVectorizePass",

        LLVMPassManagerRef("PM")
    )

    DeprecatedFunction..void(
        "AddSLPVectorizePass",

        LLVMPassManagerRef("PM")
    )
}