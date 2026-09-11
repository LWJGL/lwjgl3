/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMExecutionEngine {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void LinkInMCJIT();
        void LinkInInterpreter();
        @FFMPointer long CreateGenericValueOfInt(@FFMPointer long Ty, long N, @FFMBooleanInt boolean IsSigned);
        @FFMPointer long CreateGenericValueOfPointer(@FFMPointer long P);
        @FFMPointer long CreateGenericValueOfFloat(@FFMPointer long Ty, double N);
        int GenericValueIntWidth(@FFMPointer long GenValRef);
        long GenericValueToInt(@FFMPointer long GenVal, @FFMBooleanInt boolean IsSigned);
        @FFMPointer long GenericValueToPointer(@FFMPointer long GenVal);
        double GenericValueToFloat(@FFMPointer long TyRef, @FFMPointer long GenVal);
        void DisposeGenericValue(@FFMPointer long GenVal);
        @FFMBooleanInt boolean CreateExecutionEngineForModule(@FFMPointer long OutEE, @FFMPointer long M, @FFMPointer long OutError);
        @FFMBooleanInt boolean CreateInterpreterForModule(@FFMPointer long OutInterp, @FFMPointer long M, @FFMPointer long OutError);
        @FFMBooleanInt boolean CreateJITCompilerForModule(@FFMPointer long OutJIT, @FFMPointer long M, @FFMUnsigned int OptLevel, @FFMPointer long OutError);
        void InitializeMCJITCompilerOptions(@FFMPointer long Options, long SizeOfOptions);
        @FFMBooleanInt boolean CreateMCJITCompilerForModule(@FFMPointer long OutJIT, @FFMPointer long M, @FFMPointer long Options, long SizeOfOptions, @FFMPointer long OutError);
        void DisposeExecutionEngine(@FFMPointer long EE);
        void RunStaticConstructors(@FFMPointer long EE);
        void RunStaticDestructors(@FFMPointer long EE);
        int RunFunctionAsMain(@FFMPointer long EE, @FFMPointer long F, @FFMUnsigned int ArgC, @FFMPointer long ArgV, @FFMPointer long EnvP);
        @FFMPointer long RunFunction(@FFMPointer long EE, @FFMPointer long F, @FFMUnsigned int NumArgs, @FFMPointer long Args);
        void FreeMachineCodeForFunction(@FFMPointer long EE, @FFMPointer long F);
        void AddModule(@FFMPointer long EE, @FFMPointer long M);
        @FFMBooleanInt boolean RemoveModule(@FFMPointer long EE, @FFMPointer long M, @FFMPointer long OutMod, @FFMPointer long OutError);
        @FFMBooleanInt boolean FindFunction(@FFMPointer long EE, @FFMPointer long Name, @FFMPointer long OutFn);
        @FFMPointer long RecompileAndRelinkFunction(@FFMPointer long EE, @FFMPointer long Fn);
        @FFMPointer long GetExecutionEngineTargetData(@FFMPointer long EE);
        @FFMPointer long GetExecutionEngineTargetMachine(@FFMPointer long EE);
        void AddGlobalMapping(@FFMPointer long EE, @FFMPointer long Global, @FFMPointer long Addr);
        @FFMPointer long GetPointerToGlobal(@FFMPointer long EE, @FFMPointer long Global);
        long GetGlobalValueAddress(@FFMPointer long EE, @FFMPointer long Name);
        long GetFunctionAddress(@FFMPointer long EE, @FFMPointer long Name);
        @FFMBooleanInt boolean ExecutionEngineGetErrMsg(@FFMPointer long EE, @FFMPointer long OutError);
        @FFMPointer long CreateSimpleMCJITMemoryManager(@FFMPointer long Opaque, @FFMPointer long AllocateCodeSection, @FFMPointer long AllocateDataSection, @FFMPointer long FinalizeMemory, @FFMPointer long Destroy);
        void DisposeMCJITMemoryManager(@FFMPointer long MM);
        @FFMPointer long CreateGDBRegistrationListener();
        @FFMPointer long CreateIntelJITEventListener();
        @FFMPointer long CreateOProfileJITEventListener();
        @FFMPointer long CreatePerfJITEventListener();
    }

    protected LLVMExecutionEngine() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMLinkInMCJIT ] ---

    /** {@code void LLVMLinkInMCJIT(void)} */
    public static void LLVMLinkInMCJIT() {
        $.LinkInMCJIT();
    }

    // --- [ LLVMLinkInInterpreter ] ---

    /** {@code void LLVMLinkInInterpreter(void)} */
    public static void LLVMLinkInInterpreter() {
        $.LinkInInterpreter();
    }

    // --- [ LLVMCreateGenericValueOfInt ] ---

    /** {@code LLVMGenericValueRef LLVMCreateGenericValueOfInt(LLVMTypeRef Ty, unsigned long long N, LLVMBool IsSigned)} */
    public static @NativeType("LLVMGenericValueRef") long LLVMCreateGenericValueOfInt(@NativeType("LLVMTypeRef") long Ty, @NativeType("unsigned long long") long N, @NativeType("LLVMBool") boolean IsSigned) {
        return $.CreateGenericValueOfInt(Ty, N, IsSigned);
    }

    // --- [ LLVMCreateGenericValueOfPointer ] ---

    /** {@code LLVMGenericValueRef LLVMCreateGenericValueOfPointer(void * P)} */
    public static @NativeType("LLVMGenericValueRef") long LLVMCreateGenericValueOfPointer(@NativeType("void *") long P) {
        return $.CreateGenericValueOfPointer(P);
    }

    // --- [ LLVMCreateGenericValueOfFloat ] ---

    /** {@code LLVMGenericValueRef LLVMCreateGenericValueOfFloat(LLVMTypeRef Ty, double N)} */
    public static @NativeType("LLVMGenericValueRef") long LLVMCreateGenericValueOfFloat(@NativeType("LLVMTypeRef") long Ty, double N) {
        return $.CreateGenericValueOfFloat(Ty, N);
    }

    // --- [ LLVMGenericValueIntWidth ] ---

    /** {@code unsigned int LLVMGenericValueIntWidth(LLVMGenericValueRef GenValRef)} */
    public static @NativeType("unsigned int") int LLVMGenericValueIntWidth(@NativeType("LLVMGenericValueRef") long GenValRef) {
        return $.GenericValueIntWidth(GenValRef);
    }

    // --- [ LLVMGenericValueToInt ] ---

    /** {@code unsigned long long LLVMGenericValueToInt(LLVMGenericValueRef GenVal, LLVMBool IsSigned)} */
    public static @NativeType("unsigned long long") long LLVMGenericValueToInt(@NativeType("LLVMGenericValueRef") long GenVal, @NativeType("LLVMBool") boolean IsSigned) {
        return $.GenericValueToInt(GenVal, IsSigned);
    }

    // --- [ LLVMGenericValueToPointer ] ---

    /** {@code void * LLVMGenericValueToPointer(LLVMGenericValueRef GenVal)} */
    public static @NativeType("void *") long LLVMGenericValueToPointer(@NativeType("LLVMGenericValueRef") long GenVal) {
        return $.GenericValueToPointer(GenVal);
    }

    // --- [ LLVMGenericValueToFloat ] ---

    /** {@code double LLVMGenericValueToFloat(LLVMTypeRef TyRef, LLVMGenericValueRef GenVal)} */
    public static double LLVMGenericValueToFloat(@NativeType("LLVMTypeRef") long TyRef, @NativeType("LLVMGenericValueRef") long GenVal) {
        return $.GenericValueToFloat(TyRef, GenVal);
    }

    // --- [ LLVMDisposeGenericValue ] ---

    /** {@code void LLVMDisposeGenericValue(LLVMGenericValueRef GenVal)} */
    public static void LLVMDisposeGenericValue(@NativeType("LLVMGenericValueRef") long GenVal) {
        $.DisposeGenericValue(GenVal);
    }

    // --- [ LLVMCreateExecutionEngineForModule ] ---

    /** {@code LLVMBool LLVMCreateExecutionEngineForModule(LLVMExecutionEngineRef * OutEE, LLVMModuleRef M, char ** OutError)} */
    public static @NativeType("LLVMBool") boolean LLVMCreateExecutionEngineForModule(@NativeType("LLVMExecutionEngineRef *") PointerBuffer OutEE, @NativeType("LLVMModuleRef") long M, @NativeType("char **") PointerBuffer OutError) {
        if (CHECKS) {
            check(OutEE, 1);
            check(OutError, 1);
        }
        return $.CreateExecutionEngineForModule(memAddress(OutEE), M, memAddress(OutError));
    }

    // --- [ LLVMCreateInterpreterForModule ] ---

    /** {@code LLVMBool LLVMCreateInterpreterForModule(LLVMExecutionEngineRef * OutInterp, LLVMModuleRef M, char ** OutError)} */
    public static @NativeType("LLVMBool") boolean LLVMCreateInterpreterForModule(@NativeType("LLVMExecutionEngineRef *") PointerBuffer OutInterp, @NativeType("LLVMModuleRef") long M, @NativeType("char **") PointerBuffer OutError) {
        if (CHECKS) {
            check(OutInterp, 1);
            check(OutError, 1);
        }
        return $.CreateInterpreterForModule(memAddress(OutInterp), M, memAddress(OutError));
    }

    // --- [ LLVMCreateJITCompilerForModule ] ---

    /** {@code LLVMBool LLVMCreateJITCompilerForModule(LLVMExecutionEngineRef * OutJIT, LLVMModuleRef M, unsigned int OptLevel, char ** OutError)} */
    public static @NativeType("LLVMBool") boolean LLVMCreateJITCompilerForModule(@NativeType("LLVMExecutionEngineRef *") PointerBuffer OutJIT, @NativeType("LLVMModuleRef") long M, @NativeType("unsigned int") int OptLevel, @NativeType("char **") PointerBuffer OutError) {
        if (CHECKS) {
            check(OutJIT, 1);
            check(OutError, 1);
        }
        return $.CreateJITCompilerForModule(memAddress(OutJIT), M, OptLevel, memAddress(OutError));
    }

    // --- [ LLVMInitializeMCJITCompilerOptions ] ---

    /** {@code void LLVMInitializeMCJITCompilerOptions(struct LLVMMCJITCompilerOptions * Options, size_t SizeOfOptions)} */
    public static void LLVMInitializeMCJITCompilerOptions(@NativeType("struct LLVMMCJITCompilerOptions *") LLVMMCJITCompilerOptions.Buffer Options) {
        $.InitializeMCJITCompilerOptions(Options.address(), (long)Options.remaining());
    }

    // --- [ LLVMCreateMCJITCompilerForModule ] ---

    /** {@code LLVMBool LLVMCreateMCJITCompilerForModule(LLVMExecutionEngineRef * OutJIT, LLVMModuleRef M, struct LLVMMCJITCompilerOptions * Options, size_t SizeOfOptions, char ** OutError)} */
    public static @NativeType("LLVMBool") boolean LLVMCreateMCJITCompilerForModule(@NativeType("LLVMExecutionEngineRef *") PointerBuffer OutJIT, @NativeType("LLVMModuleRef") long M, @NativeType("struct LLVMMCJITCompilerOptions *") LLVMMCJITCompilerOptions.Buffer Options, @NativeType("char **") PointerBuffer OutError) {
        if (CHECKS) {
            check(OutJIT, 1);
            check(OutError, 1);
        }
        return $.CreateMCJITCompilerForModule(memAddress(OutJIT), M, Options.address(), (long)Options.remaining(), memAddress(OutError));
    }

    // --- [ LLVMDisposeExecutionEngine ] ---

    /** {@code void LLVMDisposeExecutionEngine(LLVMExecutionEngineRef EE)} */
    public static void LLVMDisposeExecutionEngine(@NativeType("LLVMExecutionEngineRef") long EE) {
        $.DisposeExecutionEngine(EE);
    }

    // --- [ LLVMRunStaticConstructors ] ---

    /** {@code void LLVMRunStaticConstructors(LLVMExecutionEngineRef EE)} */
    public static void LLVMRunStaticConstructors(@NativeType("LLVMExecutionEngineRef") long EE) {
        $.RunStaticConstructors(EE);
    }

    // --- [ LLVMRunStaticDestructors ] ---

    /** {@code void LLVMRunStaticDestructors(LLVMExecutionEngineRef EE)} */
    public static void LLVMRunStaticDestructors(@NativeType("LLVMExecutionEngineRef") long EE) {
        $.RunStaticDestructors(EE);
    }

    // --- [ LLVMRunFunctionAsMain ] ---

    /** {@code int LLVMRunFunctionAsMain(LLVMExecutionEngineRef EE, LLVMValueRef F, unsigned int ArgC, char const * const * ArgV, char const * const * EnvP)} */
    public static int LLVMRunFunctionAsMain(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("LLVMValueRef") long F, @NativeType("char const * const *") PointerBuffer ArgV, @NativeType("char const * const *") PointerBuffer EnvP) {
        if (CHECKS) {
            checkNT(EnvP);
        }
        return $.RunFunctionAsMain(EE, F, ArgV.remaining(), memAddress(ArgV), memAddress(EnvP));
    }

    // --- [ LLVMRunFunction ] ---

    /** {@code LLVMGenericValueRef LLVMRunFunction(LLVMExecutionEngineRef EE, LLVMValueRef F, unsigned int NumArgs, LLVMGenericValueRef * Args)} */
    public static @NativeType("LLVMGenericValueRef") long LLVMRunFunction(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("LLVMValueRef") long F, @NativeType("LLVMGenericValueRef *") PointerBuffer Args) {
        return $.RunFunction(EE, F, Args.remaining(), memAddress(Args));
    }

    // --- [ LLVMFreeMachineCodeForFunction ] ---

    /** {@code void LLVMFreeMachineCodeForFunction(LLVMExecutionEngineRef EE, LLVMValueRef F)} */
    public static void LLVMFreeMachineCodeForFunction(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("LLVMValueRef") long F) {
        $.FreeMachineCodeForFunction(EE, F);
    }

    // --- [ LLVMAddModule ] ---

    /** {@code void LLVMAddModule(LLVMExecutionEngineRef EE, LLVMModuleRef M)} */
    public static void LLVMAddModule(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("LLVMModuleRef") long M) {
        $.AddModule(EE, M);
    }

    // --- [ LLVMRemoveModule ] ---

    /** {@code LLVMBool LLVMRemoveModule(LLVMExecutionEngineRef EE, LLVMModuleRef M, LLVMModuleRef * OutMod, char ** OutError)} */
    public static @NativeType("LLVMBool") boolean LLVMRemoveModule(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("LLVMModuleRef") long M, @NativeType("LLVMModuleRef *") PointerBuffer OutMod, @NativeType("char **") PointerBuffer OutError) {
        if (CHECKS) {
            check(OutMod, 1);
            check(OutError, 1);
        }
        return $.RemoveModule(EE, M, memAddress(OutMod), memAddress(OutError));
    }

    // --- [ LLVMFindFunction ] ---

    /** {@code LLVMBool LLVMFindFunction(LLVMExecutionEngineRef EE, char const * Name, LLVMValueRef * OutFn)} */
    public static @NativeType("LLVMBool") boolean LLVMFindFunction(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMValueRef *") PointerBuffer OutFn) {
        if (CHECKS) {
            check(Name, 1);
            check(OutFn, 1);
        }
        return $.FindFunction(EE, memAddress(Name), memAddress(OutFn));
    }

    /** {@code LLVMBool LLVMFindFunction(LLVMExecutionEngineRef EE, char const * Name, LLVMValueRef * OutFn)} */
    public static @NativeType("LLVMBool") boolean LLVMFindFunction(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("char const *") CharSequence Name, @NativeType("LLVMValueRef *") PointerBuffer OutFn) {
        if (CHECKS) {
            check(Name, 1);
            check(OutFn, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.FindFunction(EE, NameEncoded, memAddress(OutFn));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMRecompileAndRelinkFunction ] ---

    /** {@code void * LLVMRecompileAndRelinkFunction(LLVMExecutionEngineRef EE, LLVMValueRef Fn)} */
    public static @NativeType("void *") long LLVMRecompileAndRelinkFunction(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("LLVMValueRef") long Fn) {
        return $.RecompileAndRelinkFunction(EE, Fn);
    }

    // --- [ LLVMGetExecutionEngineTargetData ] ---

    /** {@code LLVMTargetDataRef LLVMGetExecutionEngineTargetData(LLVMExecutionEngineRef EE)} */
    public static @NativeType("LLVMTargetDataRef") long LLVMGetExecutionEngineTargetData(@NativeType("LLVMExecutionEngineRef") long EE) {
        return $.GetExecutionEngineTargetData(EE);
    }

    // --- [ LLVMGetExecutionEngineTargetMachine ] ---

    /** {@code LLVMTargetMachineRef LLVMGetExecutionEngineTargetMachine(LLVMExecutionEngineRef EE)} */
    public static @NativeType("LLVMTargetMachineRef") long LLVMGetExecutionEngineTargetMachine(@NativeType("LLVMExecutionEngineRef") long EE) {
        return $.GetExecutionEngineTargetMachine(EE);
    }

    // --- [ LLVMAddGlobalMapping ] ---

    /** {@code void LLVMAddGlobalMapping(LLVMExecutionEngineRef EE, LLVMValueRef Global, void * Addr)} */
    public static void LLVMAddGlobalMapping(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("LLVMValueRef") long Global, @NativeType("void *") long Addr) {
        $.AddGlobalMapping(EE, Global, Addr);
    }

    // --- [ LLVMGetPointerToGlobal ] ---

    /** {@code void * LLVMGetPointerToGlobal(LLVMExecutionEngineRef EE, LLVMValueRef Global)} */
    public static @NativeType("void *") long LLVMGetPointerToGlobal(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("LLVMValueRef") long Global) {
        return $.GetPointerToGlobal(EE, Global);
    }

    // --- [ LLVMGetGlobalValueAddress ] ---

    /** {@code uint64_t LLVMGetGlobalValueAddress(LLVMExecutionEngineRef EE, char const * Name)} */
    public static @NativeType("uint64_t") long LLVMGetGlobalValueAddress(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.GetGlobalValueAddress(EE, memAddress(Name));
    }

    /** {@code uint64_t LLVMGetGlobalValueAddress(LLVMExecutionEngineRef EE, char const * Name)} */
    public static @NativeType("uint64_t") long LLVMGetGlobalValueAddress(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.GetGlobalValueAddress(EE, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetFunctionAddress ] ---

    /** {@code uint64_t LLVMGetFunctionAddress(LLVMExecutionEngineRef EE, char const * Name)} */
    public static @NativeType("uint64_t") long LLVMGetFunctionAddress(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.GetFunctionAddress(EE, memAddress(Name));
    }

    /** {@code uint64_t LLVMGetFunctionAddress(LLVMExecutionEngineRef EE, char const * Name)} */
    public static @NativeType("uint64_t") long LLVMGetFunctionAddress(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.GetFunctionAddress(EE, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMExecutionEngineGetErrMsg ] ---

    /** {@code LLVMBool LLVMExecutionEngineGetErrMsg(LLVMExecutionEngineRef EE, char ** OutError)} */
    public static @NativeType("LLVMBool") boolean LLVMExecutionEngineGetErrMsg(@NativeType("LLVMExecutionEngineRef") long EE, @NativeType("char **") PointerBuffer OutError) {
        if (CHECKS) {
            check(OutError, 1);
        }
        return $.ExecutionEngineGetErrMsg(EE, memAddress(OutError));
    }

    // --- [ LLVMCreateSimpleMCJITMemoryManager ] ---

    /** {@code LLVMMCJITMemoryManagerRef LLVMCreateSimpleMCJITMemoryManager(void * Opaque, uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *) AllocateCodeSection, uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *, LLVMBool) AllocateDataSection, LLVMBool (*) (void *, char **) FinalizeMemory, void (*) (void *) Destroy)} */
    public static @NativeType("LLVMMCJITMemoryManagerRef") long LLVMCreateSimpleMCJITMemoryManager(@NativeType("void *") long Opaque, @NativeType("uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *)") LLVMMemoryManagerAllocateCodeSectionCallback AllocateCodeSection, @NativeType("uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *, LLVMBool)") LLVMMemoryManagerAllocateDataSectionCallback AllocateDataSection, @NativeType("LLVMBool (*) (void *, char **)") LLVMMemoryManagerFinalizeMemoryCallback FinalizeMemory, @NativeType("void (*) (void *)") LLVMMemoryManagerDestroyCallback Destroy) {
        return $.CreateSimpleMCJITMemoryManager(Opaque, AllocateCodeSection.address(), AllocateDataSection.address(), FinalizeMemory.address(), Destroy.address());
    }

    // --- [ LLVMDisposeMCJITMemoryManager ] ---

    /** {@code void LLVMDisposeMCJITMemoryManager(LLVMMCJITMemoryManagerRef MM)} */
    public static void LLVMDisposeMCJITMemoryManager(@NativeType("LLVMMCJITMemoryManagerRef") long MM) {
        $.DisposeMCJITMemoryManager(MM);
    }

    // --- [ LLVMCreateGDBRegistrationListener ] ---

    /** {@code LLVMJITEventListenerRef LLVMCreateGDBRegistrationListener(void)} */
    public static @NativeType("LLVMJITEventListenerRef") long LLVMCreateGDBRegistrationListener() {
        return $.CreateGDBRegistrationListener();
    }

    // --- [ LLVMCreateIntelJITEventListener ] ---

    /** {@code LLVMJITEventListenerRef LLVMCreateIntelJITEventListener(void)} */
    public static @NativeType("LLVMJITEventListenerRef") long LLVMCreateIntelJITEventListener() {
        return $.CreateIntelJITEventListener();
    }

    // --- [ LLVMCreateOProfileJITEventListener ] ---

    /** {@code LLVMJITEventListenerRef LLVMCreateOProfileJITEventListener(void)} */
    public static @NativeType("LLVMJITEventListenerRef") long LLVMCreateOProfileJITEventListener() {
        return $.CreateOProfileJITEventListener();
    }

    // --- [ LLVMCreatePerfJITEventListener ] ---

    /** {@code LLVMJITEventListenerRef LLVMCreatePerfJITEventListener(void)} */
    public static @NativeType("LLVMJITEventListenerRef") long LLVMCreatePerfJITEventListener() {
        return $.CreatePerfJITEventListener();
    }

}