/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMTargetMachine {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long GetFirstTarget();
        @FFMPointer long GetNextTarget(@FFMPointer long T);
        @FFMPointer long GetTargetFromName(@FFMPointer long Name);
        @FFMBooleanInt boolean GetTargetFromTriple(@FFMPointer long Triple, @FFMPointer long T, @FFMPointer long ErrorMessage);
        @FFMPointer long GetTargetName(@FFMPointer long T);
        @FFMPointer long GetTargetDescription(@FFMPointer long T);
        @FFMBooleanInt boolean TargetHasJIT(@FFMPointer long T);
        @FFMBooleanInt boolean TargetHasTargetMachine(@FFMPointer long T);
        @FFMBooleanInt boolean TargetHasAsmBackend(@FFMPointer long T);
        @FFMPointer long CreateTargetMachineOptions();
        void DisposeTargetMachineOptions(@FFMPointer long Options);
        void TargetMachineOptionsSetCPU(@FFMPointer long Options, @FFMPointer long CPU);
        void TargetMachineOptionsSetFeatures(@FFMPointer long Options, @FFMPointer long Features);
        void TargetMachineOptionsSetABI(@FFMPointer long Options, @FFMPointer long ABI);
        void TargetMachineOptionsSetCodeGenOptLevel(@FFMPointer long Options, @FFMUnsigned int Level);
        void TargetMachineOptionsSetRelocMode(@FFMPointer long Options, @FFMUnsigned int Reloc);
        void TargetMachineOptionsSetCodeModel(@FFMPointer long Options, @FFMUnsigned int CodeModel);
        @FFMPointer long CreateTargetMachineWithOptions(@FFMPointer long T, @FFMPointer long Triple, @FFMPointer long Options);
        @FFMPointer long CreateTargetMachine(@FFMPointer long T, @FFMPointer long Triple, @FFMPointer long CPU, @FFMPointer long Features, @FFMUnsigned int Level, @FFMUnsigned int Reloc, @FFMUnsigned int CodeModel);
        void DisposeTargetMachine(@FFMPointer long T);
        @FFMPointer long GetTargetMachineTarget(@FFMPointer long T);
        @FFMPointer long GetTargetMachineTriple(@FFMPointer long T);
        @FFMPointer long GetTargetMachineCPU(@FFMPointer long T);
        @FFMPointer long GetTargetMachineFeatureString(@FFMPointer long T);
        @FFMPointer long CreateTargetDataLayout(@FFMPointer long T);
        void SetTargetMachineAsmVerbosity(@FFMPointer long T, @FFMBooleanInt boolean VerboseAsm);
        void SetTargetMachineFastISel(@FFMPointer long T, @FFMBooleanInt boolean Enable);
        void SetTargetMachineGlobalISel(@FFMPointer long T, @FFMBooleanInt boolean Enable);
        void SetTargetMachineGlobalISelAbort(@FFMPointer long T, @FFMUnsigned int Mode);
        void SetTargetMachineMachineOutliner(@FFMPointer long T, @FFMBooleanInt boolean Enable);
        @FFMBooleanInt boolean TargetMachineEmitToFile(@FFMPointer long T, @FFMPointer long M, @FFMPointer long Filename, @FFMUnsigned int codegen, @FFMPointer long ErrorMessage);
        @FFMBooleanInt boolean TargetMachineEmitToMemoryBuffer(@FFMPointer long T, @FFMPointer long M, @FFMUnsigned int codegen, @FFMPointer long ErrorMessage, @FFMPointer long OutMemBuf);
        @FFMPointer long GetDefaultTargetTriple();
        @FFMPointer long NormalizeTargetTriple(@FFMPointer long triple);
        @FFMPointer long GetHostCPUName();
        @FFMPointer long GetHostCPUFeatures();
        void AddAnalysisPasses(@FFMPointer long T, @FFMPointer long PM);
    }

    public static final int
        LLVMCodeGenLevelNone       = 0,
        LLVMCodeGenLevelLess       = 1,
        LLVMCodeGenLevelDefault    = 2,
        LLVMCodeGenLevelAggressive = 3;

    public static final int
        LLVMRelocDefault      = 0,
        LLVMRelocStatic       = 1,
        LLVMRelocPIC          = 2,
        LLVMRelocDynamicNoPic = 3,
        LLVMRelocROPI         = 4,
        LLVMRelocRWPI         = 5,
        LLVMRelocROPI_RWPI    = 6;

    public static final int
        LLVMCodeModelDefault    = 0,
        LLVMCodeModelJITDefault = 1,
        LLVMCodeModelTiny       = 2,
        LLVMCodeModelSmall      = 3,
        LLVMCodeModelKernel     = 4,
        LLVMCodeModelMedium     = 5,
        LLVMCodeModelLarge      = 6;

    public static final int
        LLVMAssemblyFile = 0,
        LLVMObjectFile   = 1;

    public static final int
        LLVMGlobalISelAbortEnable          = 0,
        LLVMGlobalISelAbortDisable         = 1,
        LLVMGlobalISelAbortDisableWithDiag = 2;

    protected LLVMTargetMachine() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMGetFirstTarget ] ---

    /** {@code LLVMTargetRef LLVMGetFirstTarget(void)} */
    public static @NativeType("LLVMTargetRef") long LLVMGetFirstTarget() {
        return $.GetFirstTarget();
    }

    // --- [ LLVMGetNextTarget ] ---

    /** {@code LLVMTargetRef LLVMGetNextTarget(LLVMTargetRef T)} */
    public static @NativeType("LLVMTargetRef") long LLVMGetNextTarget(@NativeType("LLVMTargetRef") long T) {
        return $.GetNextTarget(T);
    }

    // --- [ LLVMGetTargetFromName ] ---

    /** {@code LLVMTargetRef LLVMGetTargetFromName(char const * Name)} */
    public static @NativeType("LLVMTargetRef") long LLVMGetTargetFromName(@NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.GetTargetFromName(memAddress(Name));
    }

    /** {@code LLVMTargetRef LLVMGetTargetFromName(char const * Name)} */
    public static @NativeType("LLVMTargetRef") long LLVMGetTargetFromName(@NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.GetTargetFromName(NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetTargetFromTriple ] ---

    /** {@code LLVMBool LLVMGetTargetFromTriple(char const * Triple, LLVMTargetRef * T, char ** ErrorMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMGetTargetFromTriple(@NativeType("char const *") ByteBuffer Triple, @NativeType("LLVMTargetRef *") PointerBuffer T, @NativeType("char **") PointerBuffer ErrorMessage) {
        if (CHECKS) {
            checkNT1(Triple);
            check(T, 1);
            check(ErrorMessage, 1);
        }
        return $.GetTargetFromTriple(memAddress(Triple), memAddress(T), memAddress(ErrorMessage));
    }

    /** {@code LLVMBool LLVMGetTargetFromTriple(char const * Triple, LLVMTargetRef * T, char ** ErrorMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMGetTargetFromTriple(@NativeType("char const *") CharSequence Triple, @NativeType("LLVMTargetRef *") PointerBuffer T, @NativeType("char **") PointerBuffer ErrorMessage) {
        if (CHECKS) {
            check(T, 1);
            check(ErrorMessage, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Triple, true);
            var TripleEncoded = stack.getPointerAddress();
            return $.GetTargetFromTriple(TripleEncoded, memAddress(T), memAddress(ErrorMessage));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetTargetName ] ---

    /** {@code char const * LLVMGetTargetName(LLVMTargetRef T)} */
    public static @Nullable @NativeType("char const *") String LLVMGetTargetName(@NativeType("LLVMTargetRef") long T) {
        var __result = $.GetTargetName(T);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMGetTargetDescription ] ---

    /** {@code char const * LLVMGetTargetDescription(LLVMTargetRef T)} */
    public static @Nullable @NativeType("char const *") String LLVMGetTargetDescription(@NativeType("LLVMTargetRef") long T) {
        var __result = $.GetTargetDescription(T);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMTargetHasJIT ] ---

    /** {@code LLVMBool LLVMTargetHasJIT(LLVMTargetRef T)} */
    public static @NativeType("LLVMBool") boolean LLVMTargetHasJIT(@NativeType("LLVMTargetRef") long T) {
        return $.TargetHasJIT(T);
    }

    // --- [ LLVMTargetHasTargetMachine ] ---

    /** {@code LLVMBool LLVMTargetHasTargetMachine(LLVMTargetRef T)} */
    public static @NativeType("LLVMBool") boolean LLVMTargetHasTargetMachine(@NativeType("LLVMTargetRef") long T) {
        return $.TargetHasTargetMachine(T);
    }

    // --- [ LLVMTargetHasAsmBackend ] ---

    /** {@code LLVMBool LLVMTargetHasAsmBackend(LLVMTargetRef T)} */
    public static @NativeType("LLVMBool") boolean LLVMTargetHasAsmBackend(@NativeType("LLVMTargetRef") long T) {
        return $.TargetHasAsmBackend(T);
    }

    // --- [ LLVMCreateTargetMachineOptions ] ---

    /** {@code LLVMTargetMachineOptionsRef LLVMCreateTargetMachineOptions(void)} */
    public static @NativeType("LLVMTargetMachineOptionsRef") long LLVMCreateTargetMachineOptions() {
        return $.CreateTargetMachineOptions();
    }

    // --- [ LLVMDisposeTargetMachineOptions ] ---

    /** {@code void LLVMDisposeTargetMachineOptions(LLVMTargetMachineOptionsRef Options)} */
    public static void LLVMDisposeTargetMachineOptions(@NativeType("LLVMTargetMachineOptionsRef") long Options) {
        $.DisposeTargetMachineOptions(Options);
    }

    // --- [ LLVMTargetMachineOptionsSetCPU ] ---

    /** {@code void LLVMTargetMachineOptionsSetCPU(LLVMTargetMachineOptionsRef Options, char const * CPU)} */
    public static void LLVMTargetMachineOptionsSetCPU(@NativeType("LLVMTargetMachineOptionsRef") long Options, @NativeType("char const *") ByteBuffer CPU) {
        if (CHECKS) {
            checkNT1(CPU);
        }
        $.TargetMachineOptionsSetCPU(Options, memAddress(CPU));
    }

    /** {@code void LLVMTargetMachineOptionsSetCPU(LLVMTargetMachineOptionsRef Options, char const * CPU)} */
    public static void LLVMTargetMachineOptionsSetCPU(@NativeType("LLVMTargetMachineOptionsRef") long Options, @NativeType("char const *") CharSequence CPU) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(CPU, true);
            var CPUEncoded = stack.getPointerAddress();
            $.TargetMachineOptionsSetCPU(Options, CPUEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMTargetMachineOptionsSetFeatures ] ---

    /** {@code void LLVMTargetMachineOptionsSetFeatures(LLVMTargetMachineOptionsRef Options, char const * Features)} */
    public static void LLVMTargetMachineOptionsSetFeatures(@NativeType("LLVMTargetMachineOptionsRef") long Options, @NativeType("char const *") ByteBuffer Features) {
        if (CHECKS) {
            checkNT1(Features);
        }
        $.TargetMachineOptionsSetFeatures(Options, memAddress(Features));
    }

    /** {@code void LLVMTargetMachineOptionsSetFeatures(LLVMTargetMachineOptionsRef Options, char const * Features)} */
    public static void LLVMTargetMachineOptionsSetFeatures(@NativeType("LLVMTargetMachineOptionsRef") long Options, @NativeType("char const *") CharSequence Features) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Features, true);
            var FeaturesEncoded = stack.getPointerAddress();
            $.TargetMachineOptionsSetFeatures(Options, FeaturesEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMTargetMachineOptionsSetABI ] ---

    /** {@code void LLVMTargetMachineOptionsSetABI(LLVMTargetMachineOptionsRef Options, char const * ABI)} */
    public static void LLVMTargetMachineOptionsSetABI(@NativeType("LLVMTargetMachineOptionsRef") long Options, @NativeType("char const *") ByteBuffer ABI) {
        if (CHECKS) {
            checkNT1(ABI);
        }
        $.TargetMachineOptionsSetABI(Options, memAddress(ABI));
    }

    /** {@code void LLVMTargetMachineOptionsSetABI(LLVMTargetMachineOptionsRef Options, char const * ABI)} */
    public static void LLVMTargetMachineOptionsSetABI(@NativeType("LLVMTargetMachineOptionsRef") long Options, @NativeType("char const *") CharSequence ABI) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(ABI, true);
            var ABIEncoded = stack.getPointerAddress();
            $.TargetMachineOptionsSetABI(Options, ABIEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMTargetMachineOptionsSetCodeGenOptLevel ] ---

    /** {@code void LLVMTargetMachineOptionsSetCodeGenOptLevel(LLVMTargetMachineOptionsRef Options, LLVMCodeGenOptLevel Level)} */
    public static void LLVMTargetMachineOptionsSetCodeGenOptLevel(@NativeType("LLVMTargetMachineOptionsRef") long Options, @NativeType("LLVMCodeGenOptLevel") int Level) {
        $.TargetMachineOptionsSetCodeGenOptLevel(Options, Level);
    }

    // --- [ LLVMTargetMachineOptionsSetRelocMode ] ---

    /** {@code void LLVMTargetMachineOptionsSetRelocMode(LLVMTargetMachineOptionsRef Options, LLVMRelocMode Reloc)} */
    public static void LLVMTargetMachineOptionsSetRelocMode(@NativeType("LLVMTargetMachineOptionsRef") long Options, @NativeType("LLVMRelocMode") int Reloc) {
        $.TargetMachineOptionsSetRelocMode(Options, Reloc);
    }

    // --- [ LLVMTargetMachineOptionsSetCodeModel ] ---

    /** {@code void LLVMTargetMachineOptionsSetCodeModel(LLVMTargetMachineOptionsRef Options, LLVMCodeModel CodeModel)} */
    public static void LLVMTargetMachineOptionsSetCodeModel(@NativeType("LLVMTargetMachineOptionsRef") long Options, @NativeType("LLVMCodeModel") int CodeModel) {
        $.TargetMachineOptionsSetCodeModel(Options, CodeModel);
    }

    // --- [ LLVMCreateTargetMachineWithOptions ] ---

    /** {@code LLVMTargetMachineRef LLVMCreateTargetMachineWithOptions(LLVMTargetRef T, char const * Triple, LLVMTargetMachineOptionsRef Options)} */
    public static @NativeType("LLVMTargetMachineRef") long LLVMCreateTargetMachineWithOptions(@NativeType("LLVMTargetRef") long T, @NativeType("char const *") ByteBuffer Triple, @NativeType("LLVMTargetMachineOptionsRef") long Options) {
        if (CHECKS) {
            checkNT1(Triple);
        }
        return $.CreateTargetMachineWithOptions(T, memAddress(Triple), Options);
    }

    /** {@code LLVMTargetMachineRef LLVMCreateTargetMachineWithOptions(LLVMTargetRef T, char const * Triple, LLVMTargetMachineOptionsRef Options)} */
    public static @NativeType("LLVMTargetMachineRef") long LLVMCreateTargetMachineWithOptions(@NativeType("LLVMTargetRef") long T, @NativeType("char const *") CharSequence Triple, @NativeType("LLVMTargetMachineOptionsRef") long Options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Triple, true);
            var TripleEncoded = stack.getPointerAddress();
            return $.CreateTargetMachineWithOptions(T, TripleEncoded, Options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMCreateTargetMachine ] ---

    /** {@code LLVMTargetMachineRef LLVMCreateTargetMachine(LLVMTargetRef T, char const * Triple, char const * CPU, char const * Features, LLVMCodeGenOptLevel Level, LLVMRelocMode Reloc, LLVMCodeModel CodeModel)} */
    public static @NativeType("LLVMTargetMachineRef") long LLVMCreateTargetMachine(@NativeType("LLVMTargetRef") long T, @NativeType("char const *") ByteBuffer Triple, @NativeType("char const *") ByteBuffer CPU, @NativeType("char const *") ByteBuffer Features, @NativeType("LLVMCodeGenOptLevel") int Level, @NativeType("LLVMRelocMode") int Reloc, @NativeType("LLVMCodeModel") int CodeModel) {
        if (CHECKS) {
            checkNT1(Triple);
            checkNT1(CPU);
            checkNT1(Features);
        }
        return $.CreateTargetMachine(T, memAddress(Triple), memAddress(CPU), memAddress(Features), Level, Reloc, CodeModel);
    }

    /** {@code LLVMTargetMachineRef LLVMCreateTargetMachine(LLVMTargetRef T, char const * Triple, char const * CPU, char const * Features, LLVMCodeGenOptLevel Level, LLVMRelocMode Reloc, LLVMCodeModel CodeModel)} */
    public static @NativeType("LLVMTargetMachineRef") long LLVMCreateTargetMachine(@NativeType("LLVMTargetRef") long T, @NativeType("char const *") CharSequence Triple, @NativeType("char const *") CharSequence CPU, @NativeType("char const *") CharSequence Features, @NativeType("LLVMCodeGenOptLevel") int Level, @NativeType("LLVMRelocMode") int Reloc, @NativeType("LLVMCodeModel") int CodeModel) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Triple, true);
            var TripleEncoded = stack.getPointerAddress();
            stack.nUTF8(CPU, true);
            var CPUEncoded = stack.getPointerAddress();
            stack.nUTF8(Features, true);
            var FeaturesEncoded = stack.getPointerAddress();
            return $.CreateTargetMachine(T, TripleEncoded, CPUEncoded, FeaturesEncoded, Level, Reloc, CodeModel);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDisposeTargetMachine ] ---

    /** {@code void LLVMDisposeTargetMachine(LLVMTargetMachineRef T)} */
    public static void LLVMDisposeTargetMachine(@NativeType("LLVMTargetMachineRef") long T) {
        $.DisposeTargetMachine(T);
    }

    // --- [ LLVMGetTargetMachineTarget ] ---

    /** {@code LLVMTargetRef LLVMGetTargetMachineTarget(LLVMTargetMachineRef T)} */
    public static @NativeType("LLVMTargetRef") long LLVMGetTargetMachineTarget(@NativeType("LLVMTargetMachineRef") long T) {
        return $.GetTargetMachineTarget(T);
    }

    // --- [ LLVMGetTargetMachineTriple ] ---

    /** {@code char * LLVMGetTargetMachineTriple(LLVMTargetMachineRef T)} */
    public static @Nullable @NativeType("char *") String LLVMGetTargetMachineTriple(@NativeType("LLVMTargetMachineRef") long T) {
        var __result = $.GetTargetMachineTriple(T);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMGetTargetMachineCPU ] ---

    /** {@code char * LLVMGetTargetMachineCPU(LLVMTargetMachineRef T)} */
    public static @Nullable @NativeType("char *") String LLVMGetTargetMachineCPU(@NativeType("LLVMTargetMachineRef") long T) {
        var __result = $.GetTargetMachineCPU(T);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMGetTargetMachineFeatureString ] ---

    /** {@code char * LLVMGetTargetMachineFeatureString(LLVMTargetMachineRef T)} */
    public static @Nullable @NativeType("char *") String LLVMGetTargetMachineFeatureString(@NativeType("LLVMTargetMachineRef") long T) {
        var __result = $.GetTargetMachineFeatureString(T);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMCreateTargetDataLayout ] ---

    /** {@code LLVMTargetDataRef LLVMCreateTargetDataLayout(LLVMTargetMachineRef T)} */
    public static @NativeType("LLVMTargetDataRef") long LLVMCreateTargetDataLayout(@NativeType("LLVMTargetMachineRef") long T) {
        return $.CreateTargetDataLayout(T);
    }

    // --- [ LLVMSetTargetMachineAsmVerbosity ] ---

    /** {@code void LLVMSetTargetMachineAsmVerbosity(LLVMTargetMachineRef T, LLVMBool VerboseAsm)} */
    public static void LLVMSetTargetMachineAsmVerbosity(@NativeType("LLVMTargetMachineRef") long T, @NativeType("LLVMBool") boolean VerboseAsm) {
        $.SetTargetMachineAsmVerbosity(T, VerboseAsm);
    }

    // --- [ LLVMSetTargetMachineFastISel ] ---

    /** {@code void LLVMSetTargetMachineFastISel(LLVMTargetMachineRef T, LLVMBool Enable)} */
    public static void LLVMSetTargetMachineFastISel(@NativeType("LLVMTargetMachineRef") long T, @NativeType("LLVMBool") boolean Enable) {
        $.SetTargetMachineFastISel(T, Enable);
    }

    // --- [ LLVMSetTargetMachineGlobalISel ] ---

    /** {@code void LLVMSetTargetMachineGlobalISel(LLVMTargetMachineRef T, LLVMBool Enable)} */
    public static void LLVMSetTargetMachineGlobalISel(@NativeType("LLVMTargetMachineRef") long T, @NativeType("LLVMBool") boolean Enable) {
        $.SetTargetMachineGlobalISel(T, Enable);
    }

    // --- [ LLVMSetTargetMachineGlobalISelAbort ] ---

    /** {@code void LLVMSetTargetMachineGlobalISelAbort(LLVMTargetMachineRef T, LLVMGlobalISelAbortMode Mode)} */
    public static void LLVMSetTargetMachineGlobalISelAbort(@NativeType("LLVMTargetMachineRef") long T, @NativeType("LLVMGlobalISelAbortMode") int Mode) {
        $.SetTargetMachineGlobalISelAbort(T, Mode);
    }

    // --- [ LLVMSetTargetMachineMachineOutliner ] ---

    /** {@code void LLVMSetTargetMachineMachineOutliner(LLVMTargetMachineRef T, LLVMBool Enable)} */
    public static void LLVMSetTargetMachineMachineOutliner(@NativeType("LLVMTargetMachineRef") long T, @NativeType("LLVMBool") boolean Enable) {
        $.SetTargetMachineMachineOutliner(T, Enable);
    }

    // --- [ LLVMTargetMachineEmitToFile ] ---

    /** {@code LLVMBool LLVMTargetMachineEmitToFile(LLVMTargetMachineRef T, LLVMModuleRef M, char const * Filename, LLVMCodeGenFileType codegen, char ** ErrorMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMTargetMachineEmitToFile(@NativeType("LLVMTargetMachineRef") long T, @NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Filename, @NativeType("LLVMCodeGenFileType") int codegen, @NativeType("char **") PointerBuffer ErrorMessage) {
        if (CHECKS) {
            checkNT1(Filename);
            check(ErrorMessage, 1);
        }
        return $.TargetMachineEmitToFile(T, M, memAddress(Filename), codegen, memAddress(ErrorMessage));
    }

    /** {@code LLVMBool LLVMTargetMachineEmitToFile(LLVMTargetMachineRef T, LLVMModuleRef M, char const * Filename, LLVMCodeGenFileType codegen, char ** ErrorMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMTargetMachineEmitToFile(@NativeType("LLVMTargetMachineRef") long T, @NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Filename, @NativeType("LLVMCodeGenFileType") int codegen, @NativeType("char **") PointerBuffer ErrorMessage) {
        if (CHECKS) {
            check(ErrorMessage, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Filename, true);
            var FilenameEncoded = stack.getPointerAddress();
            return $.TargetMachineEmitToFile(T, M, FilenameEncoded, codegen, memAddress(ErrorMessage));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMTargetMachineEmitToMemoryBuffer ] ---

    /** {@code LLVMBool LLVMTargetMachineEmitToMemoryBuffer(LLVMTargetMachineRef T, LLVMModuleRef M, LLVMCodeGenFileType codegen, char ** ErrorMessage, LLVMMemoryBufferRef * OutMemBuf)} */
    public static @NativeType("LLVMBool") boolean LLVMTargetMachineEmitToMemoryBuffer(@NativeType("LLVMTargetMachineRef") long T, @NativeType("LLVMModuleRef") long M, @NativeType("LLVMCodeGenFileType") int codegen, @NativeType("char **") PointerBuffer ErrorMessage, @NativeType("LLVMMemoryBufferRef *") PointerBuffer OutMemBuf) {
        if (CHECKS) {
            check(ErrorMessage, 1);
            check(OutMemBuf, 1);
        }
        return $.TargetMachineEmitToMemoryBuffer(T, M, codegen, memAddress(ErrorMessage), memAddress(OutMemBuf));
    }

    // --- [ LLVMGetDefaultTargetTriple ] ---

    /** {@code char * LLVMGetDefaultTargetTriple(void)} */
    public static @Nullable @NativeType("char *") String LLVMGetDefaultTargetTriple() {
        var __result = $.GetDefaultTargetTriple();
        return memUTF8Safe(__result);
    }

    // --- [ LLVMNormalizeTargetTriple ] ---

    /** {@code char * LLVMNormalizeTargetTriple(char const * triple)} */
    public static @Nullable @NativeType("char *") String LLVMNormalizeTargetTriple(@NativeType("char const *") ByteBuffer triple) {
        if (CHECKS) {
            checkNT1(triple);
        }
        var __result = $.NormalizeTargetTriple(memAddress(triple));
        return memUTF8Safe(__result);
    }

    /** {@code char * LLVMNormalizeTargetTriple(char const * triple)} */
    public static @Nullable @NativeType("char *") String LLVMNormalizeTargetTriple(@NativeType("char const *") CharSequence triple) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(triple, true);
            var tripleEncoded = stack.getPointerAddress();
            var __result = $.NormalizeTargetTriple(tripleEncoded);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetHostCPUName ] ---

    /** {@code char * LLVMGetHostCPUName(void)} */
    public static @Nullable @NativeType("char *") String LLVMGetHostCPUName() {
        var __result = $.GetHostCPUName();
        return memUTF8Safe(__result);
    }

    // --- [ LLVMGetHostCPUFeatures ] ---

    /** {@code char * LLVMGetHostCPUFeatures(void)} */
    public static @Nullable @NativeType("char *") String LLVMGetHostCPUFeatures() {
        var __result = $.GetHostCPUFeatures();
        return memUTF8Safe(__result);
    }

    // --- [ LLVMAddAnalysisPasses ] ---

    /** {@code void LLVMAddAnalysisPasses(LLVMTargetMachineRef T, LLVMPassManagerRef PM)} */
    public static void LLVMAddAnalysisPasses(@NativeType("LLVMTargetMachineRef") long T, @NativeType("LLVMPassManagerRef") long PM) {
        $.AddAnalysisPasses(T, PM);
    }

}