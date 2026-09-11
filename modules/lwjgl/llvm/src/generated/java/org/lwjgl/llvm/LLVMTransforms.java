/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTransforms {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void AddAggressiveInstCombinerPass(@FFMPointer long PM);
        void AddCoroEarlyPass(@FFMPointer long PM);
        void AddCoroSplitPass(@FFMPointer long PM);
        void AddCoroElidePass(@FFMPointer long PM);
        void AddCoroCleanupPass(@FFMPointer long PM);
        void PassManagerBuilderAddCoroutinePassesToExtensionPoints(@FFMPointer long PMB);
        void AddInstructionCombiningPass(@FFMPointer long PM);
        void AddInstructionSimplifyPass(@FFMPointer long PM);
        void AddArgumentPromotionPass(@FFMPointer long PM);
        void AddConstantMergePass(@FFMPointer long PM);
        void AddMergeFunctionsPass(@FFMPointer long PM);
        void AddCalledValuePropagationPass(@FFMPointer long PM);
        void AddDeadArgEliminationPass(@FFMPointer long PM);
        void AddFunctionAttrsPass(@FFMPointer long PM);
        void AddFunctionInliningPass(@FFMPointer long PM);
        void AddAlwaysInlinerPass(@FFMPointer long PM);
        void AddGlobalDCEPass(@FFMPointer long PM);
        void AddGlobalOptimizerPass(@FFMPointer long PM);
        void AddIPConstantPropagationPass(@FFMPointer long PM);
        void AddPruneEHPass(@FFMPointer long PM);
        void AddIPSCCPPass(@FFMPointer long PM);
        void AddInternalizePass(@FFMPointer long PM, @FFMUnsigned int AllButMain);
        void AddInternalizePassWithMustPreservePredicate(@FFMPointer long PM, @FFMPointer long Context, @FFMPointer long MustPreserve);
        void AddStripDeadPrototypesPass(@FFMPointer long PM);
        void AddStripSymbolsPass(@FFMPointer long PM);
        @FFMPointer long RunPasses(@FFMPointer long M, @FFMPointer long Passes, @FFMPointer long TM, @FFMPointer long Options);
        @FFMPointer long RunPassesOnFunction(@FFMPointer long F, @FFMPointer long Passes, @FFMPointer long TM, @FFMPointer long Options);
        @FFMPointer long CreatePassBuilderOptions();
        void PassBuilderOptionsSetVerifyEach(@FFMPointer long Options, @FFMBooleanInt boolean VerifyEach);
        void PassBuilderOptionsSetDebugLogging(@FFMPointer long Options, @FFMBooleanInt boolean DebugLogging);
        void PassBuilderOptionsSetAAPipeline(@FFMPointer long Options, @FFMPointer long AAPipeline);
        void PassBuilderOptionsSetLoopInterleaving(@FFMPointer long Options, @FFMBooleanInt boolean LoopInterleaving);
        void PassBuilderOptionsSetLoopVectorization(@FFMPointer long Options, @FFMBooleanInt boolean LoopVectorization);
        void PassBuilderOptionsSetSLPVectorization(@FFMPointer long Options, @FFMBooleanInt boolean SLPVectorization);
        void PassBuilderOptionsSetLoopUnrolling(@FFMPointer long Options, @FFMBooleanInt boolean LoopUnrolling);
        void PassBuilderOptionsSetForgetAllSCEVInLoopUnroll(@FFMPointer long Options, @FFMBooleanInt boolean ForgetAllSCEVInLoopUnroll);
        void PassBuilderOptionsSetLicmMssaOptCap(@FFMPointer long Options, @FFMUnsigned int LicmMssaOptCap);
        void PassBuilderOptionsSetLicmMssaNoAccForPromotionCap(@FFMPointer long Options, @FFMUnsigned int LicmMssaNoAccForPromotionCap);
        void PassBuilderOptionsSetCallGraphProfile(@FFMPointer long Options, @FFMBooleanInt boolean CallGraphProfile);
        void PassBuilderOptionsSetMergeFunctions(@FFMPointer long Options, @FFMBooleanInt boolean MergeFunctions);
        void PassBuilderOptionsSetInlinerThreshold(@FFMPointer long Options, int Threshold);
        void DisposePassBuilderOptions(@FFMPointer long Options);
        @FFMPointer long PassManagerBuilderCreate();
        void PassManagerBuilderDispose(@FFMPointer long PMB);
        void PassManagerBuilderSetOptLevel(@FFMPointer long PMB, @FFMUnsigned int OptLevel);
        void PassManagerBuilderSetSizeLevel(@FFMPointer long PMB, @FFMUnsigned int SizeLevel);
        void PassManagerBuilderSetDisableUnitAtATime(@FFMPointer long PMB, @FFMBooleanInt boolean Value);
        void PassManagerBuilderSetDisableUnrollLoops(@FFMPointer long PMB, @FFMBooleanInt boolean Value);
        void PassManagerBuilderSetDisableSimplifyLibCalls(@FFMPointer long PMB, @FFMBooleanInt boolean Value);
        void PassManagerBuilderUseInlinerWithThreshold(@FFMPointer long PMB, @FFMUnsigned int Threshold);
        void PassManagerBuilderPopulateFunctionPassManager(@FFMPointer long PMB, @FFMPointer long PM);
        void PassManagerBuilderPopulateModulePassManager(@FFMPointer long PMB, @FFMPointer long PM);
        void PassManagerBuilderPopulateLTOPassManager(@FFMPointer long PMB, @FFMPointer long PM, @FFMBooleanInt boolean Internalize, @FFMBooleanInt boolean RunInliner);
        void AddAggressiveDCEPass(@FFMPointer long PM);
        void AddDCEPass(@FFMPointer long PM);
        void AddBitTrackingDCEPass(@FFMPointer long PM);
        void AddAlignmentFromAssumptionsPass(@FFMPointer long PM);
        void AddCFGSimplificationPass(@FFMPointer long PM);
        void AddDeadStoreEliminationPass(@FFMPointer long PM);
        void AddScalarizerPass(@FFMPointer long PM);
        void AddMergedLoadStoreMotionPass(@FFMPointer long PM);
        void AddGVNPass(@FFMPointer long PM);
        void AddNewGVNPass(@FFMPointer long PM);
        void AddIndVarSimplifyPass(@FFMPointer long PM);
        void AddJumpThreadingPass(@FFMPointer long PM);
        void AddLICMPass(@FFMPointer long PM);
        void AddLoopDeletionPass(@FFMPointer long PM);
        void AddLoopIdiomPass(@FFMPointer long PM);
        void AddLoopRotatePass(@FFMPointer long PM);
        void AddLoopRerollPass(@FFMPointer long PM);
        void AddLoopUnrollPass(@FFMPointer long PM);
        void AddLoopUnrollAndJamPass(@FFMPointer long PM);
        void AddLoopUnswitchPass(@FFMPointer long PM);
        void AddLowerAtomicPass(@FFMPointer long PM);
        void AddMemCpyOptPass(@FFMPointer long PM);
        void AddPartiallyInlineLibCallsPass(@FFMPointer long PM);
        void AddReassociatePass(@FFMPointer long PM);
        void AddSCCPPass(@FFMPointer long PM);
        void AddScalarReplAggregatesPass(@FFMPointer long PM);
        void AddScalarReplAggregatesPassSSA(@FFMPointer long PM);
        void AddScalarReplAggregatesPassWithThreshold(@FFMPointer long PM, int Threshold);
        void AddSimplifyLibCallsPass(@FFMPointer long PM);
        void AddTailCallEliminationPass(@FFMPointer long PM);
        void AddConstantPropagationPass(@FFMPointer long PM);
        void AddDemoteMemoryToRegisterPass(@FFMPointer long PM);
        void AddVerifierPass(@FFMPointer long PM);
        void AddCorrelatedValuePropagationPass(@FFMPointer long PM);
        void AddEarlyCSEPass(@FFMPointer long PM);
        void AddEarlyCSEMemSSAPass(@FFMPointer long PM);
        void AddLowerExpectIntrinsicPass(@FFMPointer long PM);
        void AddLowerConstantIntrinsicsPass(@FFMPointer long PM);
        void AddTypeBasedAliasAnalysisPass(@FFMPointer long PM);
        void AddScopedNoAliasAAPass(@FFMPointer long PM);
        void AddBasicAliasAnalysisPass(@FFMPointer long PM);
        void AddUnifyFunctionExitNodesPass(@FFMPointer long PM);
        void AddLowerSwitchPass(@FFMPointer long PM);
        void AddPromoteMemoryToRegisterPass(@FFMPointer long PM);
        void AddAddDiscriminatorsPass(@FFMPointer long PM);
        void AddLoopVectorizePass(@FFMPointer long PM);
        void AddSLPVectorizePass(@FFMPointer long PM);
    }

    protected LLVMTransforms() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMAddAggressiveInstCombinerPass ] ---

    /** {@code void LLVMAddAggressiveInstCombinerPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddAggressiveInstCombinerPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddAggressiveInstCombinerPass(PM);
    }

    // --- [ LLVMAddCoroEarlyPass ] ---

    /** {@code void LLVMAddCoroEarlyPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddCoroEarlyPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddCoroEarlyPass(PM);
    }

    // --- [ LLVMAddCoroSplitPass ] ---

    /** {@code void LLVMAddCoroSplitPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddCoroSplitPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddCoroSplitPass(PM);
    }

    // --- [ LLVMAddCoroElidePass ] ---

    /** {@code void LLVMAddCoroElidePass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddCoroElidePass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddCoroElidePass(PM);
    }

    // --- [ LLVMAddCoroCleanupPass ] ---

    /** {@code void LLVMAddCoroCleanupPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddCoroCleanupPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddCoroCleanupPass(PM);
    }

    // --- [ LLVMPassManagerBuilderAddCoroutinePassesToExtensionPoints ] ---

    /** {@code void LLVMPassManagerBuilderAddCoroutinePassesToExtensionPoints(LLVMPassManagerBuilderRef PMB)} */
    @Deprecated
    public static void LLVMPassManagerBuilderAddCoroutinePassesToExtensionPoints(@NativeType("LLVMPassManagerBuilderRef") long PMB) {
        $.PassManagerBuilderAddCoroutinePassesToExtensionPoints(PMB);
    }

    // --- [ LLVMAddInstructionCombiningPass ] ---

    /** {@code void LLVMAddInstructionCombiningPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddInstructionCombiningPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddInstructionCombiningPass(PM);
    }

    // --- [ LLVMAddInstructionSimplifyPass ] ---

    /** {@code void LLVMAddInstructionSimplifyPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddInstructionSimplifyPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddInstructionSimplifyPass(PM);
    }

    // --- [ LLVMAddArgumentPromotionPass ] ---

    /** {@code void LLVMAddArgumentPromotionPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddArgumentPromotionPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddArgumentPromotionPass(PM);
    }

    // --- [ LLVMAddConstantMergePass ] ---

    /** {@code void LLVMAddConstantMergePass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddConstantMergePass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddConstantMergePass(PM);
    }

    // --- [ LLVMAddMergeFunctionsPass ] ---

    /** {@code void LLVMAddMergeFunctionsPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddMergeFunctionsPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddMergeFunctionsPass(PM);
    }

    // --- [ LLVMAddCalledValuePropagationPass ] ---

    /** {@code void LLVMAddCalledValuePropagationPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddCalledValuePropagationPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddCalledValuePropagationPass(PM);
    }

    // --- [ LLVMAddDeadArgEliminationPass ] ---

    /** {@code void LLVMAddDeadArgEliminationPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddDeadArgEliminationPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddDeadArgEliminationPass(PM);
    }

    // --- [ LLVMAddFunctionAttrsPass ] ---

    /** {@code void LLVMAddFunctionAttrsPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddFunctionAttrsPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddFunctionAttrsPass(PM);
    }

    // --- [ LLVMAddFunctionInliningPass ] ---

    /** {@code void LLVMAddFunctionInliningPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddFunctionInliningPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddFunctionInliningPass(PM);
    }

    // --- [ LLVMAddAlwaysInlinerPass ] ---

    /** {@code void LLVMAddAlwaysInlinerPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddAlwaysInlinerPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddAlwaysInlinerPass(PM);
    }

    // --- [ LLVMAddGlobalDCEPass ] ---

    /** {@code void LLVMAddGlobalDCEPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddGlobalDCEPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddGlobalDCEPass(PM);
    }

    // --- [ LLVMAddGlobalOptimizerPass ] ---

    /** {@code void LLVMAddGlobalOptimizerPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddGlobalOptimizerPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddGlobalOptimizerPass(PM);
    }

    // --- [ LLVMAddIPConstantPropagationPass ] ---

    /** {@code void LLVMAddIPConstantPropagationPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddIPConstantPropagationPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddIPConstantPropagationPass(PM);
    }

    // --- [ LLVMAddPruneEHPass ] ---

    /** {@code void LLVMAddPruneEHPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddPruneEHPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddPruneEHPass(PM);
    }

    // --- [ LLVMAddIPSCCPPass ] ---

    /** {@code void LLVMAddIPSCCPPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddIPSCCPPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddIPSCCPPass(PM);
    }

    // --- [ LLVMAddInternalizePass ] ---

    /** {@code void LLVMAddInternalizePass(LLVMPassManagerRef PM, unsigned int AllButMain)} */
    @Deprecated
    public static void LLVMAddInternalizePass(@NativeType("LLVMPassManagerRef") long PM, @NativeType("unsigned int") int AllButMain) {
        $.AddInternalizePass(PM, AllButMain);
    }

    // --- [ LLVMAddInternalizePassWithMustPreservePredicate ] ---

    /** {@code void LLVMAddInternalizePassWithMustPreservePredicate(LLVMPassManagerRef PM, void * Context, LLVMBool (*) (LLVMValueRef, void *) MustPreserve)} */
    @Deprecated
    public static void LLVMAddInternalizePassWithMustPreservePredicate(@NativeType("LLVMPassManagerRef") long PM, @NativeType("void *") long Context, @NativeType("LLVMBool (*) (LLVMValueRef, void *)") LLVMMustPreserve MustPreserve) {
        $.AddInternalizePassWithMustPreservePredicate(PM, Context, MustPreserve.address());
    }

    // --- [ LLVMAddStripDeadPrototypesPass ] ---

    /** {@code void LLVMAddStripDeadPrototypesPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddStripDeadPrototypesPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddStripDeadPrototypesPass(PM);
    }

    // --- [ LLVMAddStripSymbolsPass ] ---

    /** {@code void LLVMAddStripSymbolsPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddStripSymbolsPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddStripSymbolsPass(PM);
    }

    // --- [ LLVMRunPasses ] ---

    /** {@code LLVMErrorRef LLVMRunPasses(LLVMModuleRef M, char const * Passes, LLVMTargetMachineRef TM, LLVMPassBuilderOptionsRef Options)} */
    public static @NativeType("LLVMErrorRef") long LLVMRunPasses(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Passes, @NativeType("LLVMTargetMachineRef") long TM, @NativeType("LLVMPassBuilderOptionsRef") long Options) {
        if (CHECKS) {
            checkNT1(Passes);
        }
        return $.RunPasses(M, memAddress(Passes), TM, Options);
    }

    /** {@code LLVMErrorRef LLVMRunPasses(LLVMModuleRef M, char const * Passes, LLVMTargetMachineRef TM, LLVMPassBuilderOptionsRef Options)} */
    public static @NativeType("LLVMErrorRef") long LLVMRunPasses(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Passes, @NativeType("LLVMTargetMachineRef") long TM, @NativeType("LLVMPassBuilderOptionsRef") long Options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Passes, true);
            var PassesEncoded = stack.getPointerAddress();
            return $.RunPasses(M, PassesEncoded, TM, Options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMRunPassesOnFunction ] ---

    /** {@code LLVMErrorRef LLVMRunPassesOnFunction(LLVMValueRef F, char const * Passes, LLVMTargetMachineRef TM, LLVMPassBuilderOptionsRef Options)} */
    public static @NativeType("LLVMErrorRef") long LLVMRunPassesOnFunction(@NativeType("LLVMValueRef") long F, @NativeType("char const *") ByteBuffer Passes, @NativeType("LLVMTargetMachineRef") long TM, @NativeType("LLVMPassBuilderOptionsRef") long Options) {
        if (CHECKS) {
            checkNT1(Passes);
        }
        return $.RunPassesOnFunction(F, memAddress(Passes), TM, Options);
    }

    /** {@code LLVMErrorRef LLVMRunPassesOnFunction(LLVMValueRef F, char const * Passes, LLVMTargetMachineRef TM, LLVMPassBuilderOptionsRef Options)} */
    public static @NativeType("LLVMErrorRef") long LLVMRunPassesOnFunction(@NativeType("LLVMValueRef") long F, @NativeType("char const *") CharSequence Passes, @NativeType("LLVMTargetMachineRef") long TM, @NativeType("LLVMPassBuilderOptionsRef") long Options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Passes, true);
            var PassesEncoded = stack.getPointerAddress();
            return $.RunPassesOnFunction(F, PassesEncoded, TM, Options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMCreatePassBuilderOptions ] ---

    /** {@code LLVMPassBuilderOptionsRef LLVMCreatePassBuilderOptions(void)} */
    public static @NativeType("LLVMPassBuilderOptionsRef") long LLVMCreatePassBuilderOptions() {
        return $.CreatePassBuilderOptions();
    }

    // --- [ LLVMPassBuilderOptionsSetVerifyEach ] ---

    /** {@code void LLVMPassBuilderOptionsSetVerifyEach(LLVMPassBuilderOptionsRef Options, LLVMBool VerifyEach)} */
    public static void LLVMPassBuilderOptionsSetVerifyEach(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("LLVMBool") boolean VerifyEach) {
        $.PassBuilderOptionsSetVerifyEach(Options, VerifyEach);
    }

    // --- [ LLVMPassBuilderOptionsSetDebugLogging ] ---

    /** {@code void LLVMPassBuilderOptionsSetDebugLogging(LLVMPassBuilderOptionsRef Options, LLVMBool DebugLogging)} */
    public static void LLVMPassBuilderOptionsSetDebugLogging(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("LLVMBool") boolean DebugLogging) {
        $.PassBuilderOptionsSetDebugLogging(Options, DebugLogging);
    }

    // --- [ LLVMPassBuilderOptionsSetAAPipeline ] ---

    /** {@code void LLVMPassBuilderOptionsSetAAPipeline(LLVMPassBuilderOptionsRef Options, char const * AAPipeline)} */
    public static void LLVMPassBuilderOptionsSetAAPipeline(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("char const *") ByteBuffer AAPipeline) {
        if (CHECKS) {
            checkNT1(AAPipeline);
        }
        $.PassBuilderOptionsSetAAPipeline(Options, memAddress(AAPipeline));
    }

    /** {@code void LLVMPassBuilderOptionsSetAAPipeline(LLVMPassBuilderOptionsRef Options, char const * AAPipeline)} */
    public static void LLVMPassBuilderOptionsSetAAPipeline(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("char const *") CharSequence AAPipeline) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(AAPipeline, true);
            var AAPipelineEncoded = stack.getPointerAddress();
            $.PassBuilderOptionsSetAAPipeline(Options, AAPipelineEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMPassBuilderOptionsSetLoopInterleaving ] ---

    /** {@code void LLVMPassBuilderOptionsSetLoopInterleaving(LLVMPassBuilderOptionsRef Options, LLVMBool LoopInterleaving)} */
    public static void LLVMPassBuilderOptionsSetLoopInterleaving(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("LLVMBool") boolean LoopInterleaving) {
        $.PassBuilderOptionsSetLoopInterleaving(Options, LoopInterleaving);
    }

    // --- [ LLVMPassBuilderOptionsSetLoopVectorization ] ---

    /** {@code void LLVMPassBuilderOptionsSetLoopVectorization(LLVMPassBuilderOptionsRef Options, LLVMBool LoopVectorization)} */
    public static void LLVMPassBuilderOptionsSetLoopVectorization(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("LLVMBool") boolean LoopVectorization) {
        $.PassBuilderOptionsSetLoopVectorization(Options, LoopVectorization);
    }

    // --- [ LLVMPassBuilderOptionsSetSLPVectorization ] ---

    /** {@code void LLVMPassBuilderOptionsSetSLPVectorization(LLVMPassBuilderOptionsRef Options, LLVMBool SLPVectorization)} */
    public static void LLVMPassBuilderOptionsSetSLPVectorization(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("LLVMBool") boolean SLPVectorization) {
        $.PassBuilderOptionsSetSLPVectorization(Options, SLPVectorization);
    }

    // --- [ LLVMPassBuilderOptionsSetLoopUnrolling ] ---

    /** {@code void LLVMPassBuilderOptionsSetLoopUnrolling(LLVMPassBuilderOptionsRef Options, LLVMBool LoopUnrolling)} */
    public static void LLVMPassBuilderOptionsSetLoopUnrolling(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("LLVMBool") boolean LoopUnrolling) {
        $.PassBuilderOptionsSetLoopUnrolling(Options, LoopUnrolling);
    }

    // --- [ LLVMPassBuilderOptionsSetForgetAllSCEVInLoopUnroll ] ---

    /** {@code void LLVMPassBuilderOptionsSetForgetAllSCEVInLoopUnroll(LLVMPassBuilderOptionsRef Options, LLVMBool ForgetAllSCEVInLoopUnroll)} */
    public static void LLVMPassBuilderOptionsSetForgetAllSCEVInLoopUnroll(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("LLVMBool") boolean ForgetAllSCEVInLoopUnroll) {
        $.PassBuilderOptionsSetForgetAllSCEVInLoopUnroll(Options, ForgetAllSCEVInLoopUnroll);
    }

    // --- [ LLVMPassBuilderOptionsSetLicmMssaOptCap ] ---

    /** {@code void LLVMPassBuilderOptionsSetLicmMssaOptCap(LLVMPassBuilderOptionsRef Options, unsigned LicmMssaOptCap)} */
    public static void LLVMPassBuilderOptionsSetLicmMssaOptCap(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("unsigned") int LicmMssaOptCap) {
        $.PassBuilderOptionsSetLicmMssaOptCap(Options, LicmMssaOptCap);
    }

    // --- [ LLVMPassBuilderOptionsSetLicmMssaNoAccForPromotionCap ] ---

    /** {@code void LLVMPassBuilderOptionsSetLicmMssaNoAccForPromotionCap(LLVMPassBuilderOptionsRef Options, unsigned LicmMssaNoAccForPromotionCap)} */
    public static void LLVMPassBuilderOptionsSetLicmMssaNoAccForPromotionCap(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("unsigned") int LicmMssaNoAccForPromotionCap) {
        $.PassBuilderOptionsSetLicmMssaNoAccForPromotionCap(Options, LicmMssaNoAccForPromotionCap);
    }

    // --- [ LLVMPassBuilderOptionsSetCallGraphProfile ] ---

    /** {@code void LLVMPassBuilderOptionsSetCallGraphProfile(LLVMPassBuilderOptionsRef Options, LLVMBool CallGraphProfile)} */
    public static void LLVMPassBuilderOptionsSetCallGraphProfile(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("LLVMBool") boolean CallGraphProfile) {
        $.PassBuilderOptionsSetCallGraphProfile(Options, CallGraphProfile);
    }

    // --- [ LLVMPassBuilderOptionsSetMergeFunctions ] ---

    /** {@code void LLVMPassBuilderOptionsSetMergeFunctions(LLVMPassBuilderOptionsRef Options, LLVMBool MergeFunctions)} */
    public static void LLVMPassBuilderOptionsSetMergeFunctions(@NativeType("LLVMPassBuilderOptionsRef") long Options, @NativeType("LLVMBool") boolean MergeFunctions) {
        $.PassBuilderOptionsSetMergeFunctions(Options, MergeFunctions);
    }

    // --- [ LLVMPassBuilderOptionsSetInlinerThreshold ] ---

    /** {@code void LLVMPassBuilderOptionsSetInlinerThreshold(LLVMPassBuilderOptionsRef Options, int Threshold)} */
    public static void LLVMPassBuilderOptionsSetInlinerThreshold(@NativeType("LLVMPassBuilderOptionsRef") long Options, int Threshold) {
        $.PassBuilderOptionsSetInlinerThreshold(Options, Threshold);
    }

    // --- [ LLVMDisposePassBuilderOptions ] ---

    /** {@code void LLVMDisposePassBuilderOptions(LLVMPassBuilderOptionsRef Options)} */
    public static void LLVMDisposePassBuilderOptions(@NativeType("LLVMPassBuilderOptionsRef") long Options) {
        $.DisposePassBuilderOptions(Options);
    }

    // --- [ LLVMPassManagerBuilderCreate ] ---

    /** {@code LLVMPassManagerBuilderRef LLVMPassManagerBuilderCreate(void)} */
    @Deprecated
    public static @NativeType("LLVMPassManagerBuilderRef") long LLVMPassManagerBuilderCreate() {
        return $.PassManagerBuilderCreate();
    }

    // --- [ LLVMPassManagerBuilderDispose ] ---

    /** {@code void LLVMPassManagerBuilderDispose(LLVMPassManagerBuilderRef PMB)} */
    @Deprecated
    public static void LLVMPassManagerBuilderDispose(@NativeType("LLVMPassManagerBuilderRef") long PMB) {
        $.PassManagerBuilderDispose(PMB);
    }

    // --- [ LLVMPassManagerBuilderSetOptLevel ] ---

    /** {@code void LLVMPassManagerBuilderSetOptLevel(LLVMPassManagerBuilderRef PMB, unsigned int OptLevel)} */
    @Deprecated
    public static void LLVMPassManagerBuilderSetOptLevel(@NativeType("LLVMPassManagerBuilderRef") long PMB, @NativeType("unsigned int") int OptLevel) {
        $.PassManagerBuilderSetOptLevel(PMB, OptLevel);
    }

    // --- [ LLVMPassManagerBuilderSetSizeLevel ] ---

    /** {@code void LLVMPassManagerBuilderSetSizeLevel(LLVMPassManagerBuilderRef PMB, unsigned int SizeLevel)} */
    @Deprecated
    public static void LLVMPassManagerBuilderSetSizeLevel(@NativeType("LLVMPassManagerBuilderRef") long PMB, @NativeType("unsigned int") int SizeLevel) {
        $.PassManagerBuilderSetSizeLevel(PMB, SizeLevel);
    }

    // --- [ LLVMPassManagerBuilderSetDisableUnitAtATime ] ---

    /** {@code void LLVMPassManagerBuilderSetDisableUnitAtATime(LLVMPassManagerBuilderRef PMB, LLVMBool Value)} */
    @Deprecated
    public static void LLVMPassManagerBuilderSetDisableUnitAtATime(@NativeType("LLVMPassManagerBuilderRef") long PMB, @NativeType("LLVMBool") boolean Value) {
        $.PassManagerBuilderSetDisableUnitAtATime(PMB, Value);
    }

    // --- [ LLVMPassManagerBuilderSetDisableUnrollLoops ] ---

    /** {@code void LLVMPassManagerBuilderSetDisableUnrollLoops(LLVMPassManagerBuilderRef PMB, LLVMBool Value)} */
    @Deprecated
    public static void LLVMPassManagerBuilderSetDisableUnrollLoops(@NativeType("LLVMPassManagerBuilderRef") long PMB, @NativeType("LLVMBool") boolean Value) {
        $.PassManagerBuilderSetDisableUnrollLoops(PMB, Value);
    }

    // --- [ LLVMPassManagerBuilderSetDisableSimplifyLibCalls ] ---

    /** {@code void LLVMPassManagerBuilderSetDisableSimplifyLibCalls(LLVMPassManagerBuilderRef PMB, LLVMBool Value)} */
    @Deprecated
    public static void LLVMPassManagerBuilderSetDisableSimplifyLibCalls(@NativeType("LLVMPassManagerBuilderRef") long PMB, @NativeType("LLVMBool") boolean Value) {
        $.PassManagerBuilderSetDisableSimplifyLibCalls(PMB, Value);
    }

    // --- [ LLVMPassManagerBuilderUseInlinerWithThreshold ] ---

    /** {@code void LLVMPassManagerBuilderUseInlinerWithThreshold(LLVMPassManagerBuilderRef PMB, unsigned int Threshold)} */
    @Deprecated
    public static void LLVMPassManagerBuilderUseInlinerWithThreshold(@NativeType("LLVMPassManagerBuilderRef") long PMB, @NativeType("unsigned int") int Threshold) {
        $.PassManagerBuilderUseInlinerWithThreshold(PMB, Threshold);
    }

    // --- [ LLVMPassManagerBuilderPopulateFunctionPassManager ] ---

    /** {@code void LLVMPassManagerBuilderPopulateFunctionPassManager(LLVMPassManagerBuilderRef PMB, LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMPassManagerBuilderPopulateFunctionPassManager(@NativeType("LLVMPassManagerBuilderRef") long PMB, @NativeType("LLVMPassManagerRef") long PM) {
        $.PassManagerBuilderPopulateFunctionPassManager(PMB, PM);
    }

    // --- [ LLVMPassManagerBuilderPopulateModulePassManager ] ---

    /** {@code void LLVMPassManagerBuilderPopulateModulePassManager(LLVMPassManagerBuilderRef PMB, LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMPassManagerBuilderPopulateModulePassManager(@NativeType("LLVMPassManagerBuilderRef") long PMB, @NativeType("LLVMPassManagerRef") long PM) {
        $.PassManagerBuilderPopulateModulePassManager(PMB, PM);
    }

    // --- [ LLVMPassManagerBuilderPopulateLTOPassManager ] ---

    /** {@code void LLVMPassManagerBuilderPopulateLTOPassManager(LLVMPassManagerBuilderRef PMB, LLVMPassManagerRef PM, LLVMBool Internalize, LLVMBool RunInliner)} */
    @Deprecated
    public static void LLVMPassManagerBuilderPopulateLTOPassManager(@NativeType("LLVMPassManagerBuilderRef") long PMB, @NativeType("LLVMPassManagerRef") long PM, @NativeType("LLVMBool") boolean Internalize, @NativeType("LLVMBool") boolean RunInliner) {
        $.PassManagerBuilderPopulateLTOPassManager(PMB, PM, Internalize, RunInliner);
    }

    // --- [ LLVMAddAggressiveDCEPass ] ---

    /** {@code void LLVMAddAggressiveDCEPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddAggressiveDCEPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddAggressiveDCEPass(PM);
    }

    // --- [ LLVMAddDCEPass ] ---

    /** {@code void LLVMAddDCEPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddDCEPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddDCEPass(PM);
    }

    // --- [ LLVMAddBitTrackingDCEPass ] ---

    /** {@code void LLVMAddBitTrackingDCEPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddBitTrackingDCEPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddBitTrackingDCEPass(PM);
    }

    // --- [ LLVMAddAlignmentFromAssumptionsPass ] ---

    /** {@code void LLVMAddAlignmentFromAssumptionsPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddAlignmentFromAssumptionsPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddAlignmentFromAssumptionsPass(PM);
    }

    // --- [ LLVMAddCFGSimplificationPass ] ---

    /** {@code void LLVMAddCFGSimplificationPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddCFGSimplificationPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddCFGSimplificationPass(PM);
    }

    // --- [ LLVMAddDeadStoreEliminationPass ] ---

    /** {@code void LLVMAddDeadStoreEliminationPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddDeadStoreEliminationPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddDeadStoreEliminationPass(PM);
    }

    // --- [ LLVMAddScalarizerPass ] ---

    /** {@code void LLVMAddScalarizerPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddScalarizerPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddScalarizerPass(PM);
    }

    // --- [ LLVMAddMergedLoadStoreMotionPass ] ---

    /** {@code void LLVMAddMergedLoadStoreMotionPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddMergedLoadStoreMotionPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddMergedLoadStoreMotionPass(PM);
    }

    // --- [ LLVMAddGVNPass ] ---

    /** {@code void LLVMAddGVNPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddGVNPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddGVNPass(PM);
    }

    // --- [ LLVMAddNewGVNPass ] ---

    /** {@code void LLVMAddNewGVNPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddNewGVNPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddNewGVNPass(PM);
    }

    // --- [ LLVMAddIndVarSimplifyPass ] ---

    /** {@code void LLVMAddIndVarSimplifyPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddIndVarSimplifyPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddIndVarSimplifyPass(PM);
    }

    // --- [ LLVMAddJumpThreadingPass ] ---

    /** {@code void LLVMAddJumpThreadingPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddJumpThreadingPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddJumpThreadingPass(PM);
    }

    // --- [ LLVMAddLICMPass ] ---

    /** {@code void LLVMAddLICMPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLICMPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLICMPass(PM);
    }

    // --- [ LLVMAddLoopDeletionPass ] ---

    /** {@code void LLVMAddLoopDeletionPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLoopDeletionPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLoopDeletionPass(PM);
    }

    // --- [ LLVMAddLoopIdiomPass ] ---

    /** {@code void LLVMAddLoopIdiomPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLoopIdiomPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLoopIdiomPass(PM);
    }

    // --- [ LLVMAddLoopRotatePass ] ---

    /** {@code void LLVMAddLoopRotatePass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLoopRotatePass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLoopRotatePass(PM);
    }

    // --- [ LLVMAddLoopRerollPass ] ---

    /** {@code void LLVMAddLoopRerollPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLoopRerollPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLoopRerollPass(PM);
    }

    // --- [ LLVMAddLoopUnrollPass ] ---

    /** {@code void LLVMAddLoopUnrollPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLoopUnrollPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLoopUnrollPass(PM);
    }

    // --- [ LLVMAddLoopUnrollAndJamPass ] ---

    /** {@code void LLVMAddLoopUnrollAndJamPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLoopUnrollAndJamPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLoopUnrollAndJamPass(PM);
    }

    // --- [ LLVMAddLoopUnswitchPass ] ---

    /** {@code void LLVMAddLoopUnswitchPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLoopUnswitchPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLoopUnswitchPass(PM);
    }

    // --- [ LLVMAddLowerAtomicPass ] ---

    /** {@code void LLVMAddLowerAtomicPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLowerAtomicPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLowerAtomicPass(PM);
    }

    // --- [ LLVMAddMemCpyOptPass ] ---

    /** {@code void LLVMAddMemCpyOptPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddMemCpyOptPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddMemCpyOptPass(PM);
    }

    // --- [ LLVMAddPartiallyInlineLibCallsPass ] ---

    /** {@code void LLVMAddPartiallyInlineLibCallsPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddPartiallyInlineLibCallsPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddPartiallyInlineLibCallsPass(PM);
    }

    // --- [ LLVMAddReassociatePass ] ---

    /** {@code void LLVMAddReassociatePass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddReassociatePass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddReassociatePass(PM);
    }

    // --- [ LLVMAddSCCPPass ] ---

    /** {@code void LLVMAddSCCPPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddSCCPPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddSCCPPass(PM);
    }

    // --- [ LLVMAddScalarReplAggregatesPass ] ---

    /** {@code void LLVMAddScalarReplAggregatesPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddScalarReplAggregatesPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddScalarReplAggregatesPass(PM);
    }

    // --- [ LLVMAddScalarReplAggregatesPassSSA ] ---

    /** {@code void LLVMAddScalarReplAggregatesPassSSA(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddScalarReplAggregatesPassSSA(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddScalarReplAggregatesPassSSA(PM);
    }

    // --- [ LLVMAddScalarReplAggregatesPassWithThreshold ] ---

    /** {@code void LLVMAddScalarReplAggregatesPassWithThreshold(LLVMPassManagerRef PM, int Threshold)} */
    @Deprecated
    public static void LLVMAddScalarReplAggregatesPassWithThreshold(@NativeType("LLVMPassManagerRef") long PM, int Threshold) {
        $.AddScalarReplAggregatesPassWithThreshold(PM, Threshold);
    }

    // --- [ LLVMAddSimplifyLibCallsPass ] ---

    /** {@code void LLVMAddSimplifyLibCallsPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddSimplifyLibCallsPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddSimplifyLibCallsPass(PM);
    }

    // --- [ LLVMAddTailCallEliminationPass ] ---

    /** {@code void LLVMAddTailCallEliminationPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddTailCallEliminationPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddTailCallEliminationPass(PM);
    }

    // --- [ LLVMAddConstantPropagationPass ] ---

    /** {@code void LLVMAddConstantPropagationPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddConstantPropagationPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddConstantPropagationPass(PM);
    }

    // --- [ LLVMAddDemoteMemoryToRegisterPass ] ---

    /** {@code void LLVMAddDemoteMemoryToRegisterPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddDemoteMemoryToRegisterPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddDemoteMemoryToRegisterPass(PM);
    }

    // --- [ LLVMAddVerifierPass ] ---

    /** {@code void LLVMAddVerifierPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddVerifierPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddVerifierPass(PM);
    }

    // --- [ LLVMAddCorrelatedValuePropagationPass ] ---

    /** {@code void LLVMAddCorrelatedValuePropagationPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddCorrelatedValuePropagationPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddCorrelatedValuePropagationPass(PM);
    }

    // --- [ LLVMAddEarlyCSEPass ] ---

    /** {@code void LLVMAddEarlyCSEPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddEarlyCSEPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddEarlyCSEPass(PM);
    }

    // --- [ LLVMAddEarlyCSEMemSSAPass ] ---

    /** {@code void LLVMAddEarlyCSEMemSSAPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddEarlyCSEMemSSAPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddEarlyCSEMemSSAPass(PM);
    }

    // --- [ LLVMAddLowerExpectIntrinsicPass ] ---

    /** {@code void LLVMAddLowerExpectIntrinsicPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLowerExpectIntrinsicPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLowerExpectIntrinsicPass(PM);
    }

    // --- [ LLVMAddLowerConstantIntrinsicsPass ] ---

    /** {@code void LLVMAddLowerConstantIntrinsicsPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLowerConstantIntrinsicsPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLowerConstantIntrinsicsPass(PM);
    }

    // --- [ LLVMAddTypeBasedAliasAnalysisPass ] ---

    /** {@code void LLVMAddTypeBasedAliasAnalysisPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddTypeBasedAliasAnalysisPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddTypeBasedAliasAnalysisPass(PM);
    }

    // --- [ LLVMAddScopedNoAliasAAPass ] ---

    /** {@code void LLVMAddScopedNoAliasAAPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddScopedNoAliasAAPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddScopedNoAliasAAPass(PM);
    }

    // --- [ LLVMAddBasicAliasAnalysisPass ] ---

    /** {@code void LLVMAddBasicAliasAnalysisPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddBasicAliasAnalysisPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddBasicAliasAnalysisPass(PM);
    }

    // --- [ LLVMAddUnifyFunctionExitNodesPass ] ---

    /** {@code void LLVMAddUnifyFunctionExitNodesPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddUnifyFunctionExitNodesPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddUnifyFunctionExitNodesPass(PM);
    }

    // --- [ LLVMAddLowerSwitchPass ] ---

    /** {@code void LLVMAddLowerSwitchPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLowerSwitchPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLowerSwitchPass(PM);
    }

    // --- [ LLVMAddPromoteMemoryToRegisterPass ] ---

    /** {@code void LLVMAddPromoteMemoryToRegisterPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddPromoteMemoryToRegisterPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddPromoteMemoryToRegisterPass(PM);
    }

    // --- [ LLVMAddAddDiscriminatorsPass ] ---

    /** {@code void LLVMAddAddDiscriminatorsPass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddAddDiscriminatorsPass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddAddDiscriminatorsPass(PM);
    }

    // --- [ LLVMAddLoopVectorizePass ] ---

    /** {@code void LLVMAddLoopVectorizePass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddLoopVectorizePass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddLoopVectorizePass(PM);
    }

    // --- [ LLVMAddSLPVectorizePass ] ---

    /** {@code void LLVMAddSLPVectorizePass(LLVMPassManagerRef PM)} */
    @Deprecated
    public static void LLVMAddSLPVectorizePass(@NativeType("LLVMPassManagerRef") long PM) {
        $.AddSLPVectorizePass(PM);
    }

}