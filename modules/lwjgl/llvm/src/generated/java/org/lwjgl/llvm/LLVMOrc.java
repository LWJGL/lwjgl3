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

public class LLVMOrc {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void OrcExecutionSessionSetErrorReporter(@FFMPointer long ES, @FFMPointer long ReportError, @FFMPointer long Ctx);
        @FFMPointer long OrcExecutionSessionGetSymbolStringPool(@FFMPointer long ES);
        void OrcSymbolStringPoolClearDeadEntries(@FFMPointer long SSP);
        @FFMPointer long OrcExecutionSessionIntern(@FFMPointer long ES, @FFMPointer long Name);
        void OrcRetainSymbolStringPoolEntry(@FFMPointer long S);
        void OrcExecutionSessionLookup(@FFMPointer long ES, @FFMUnsigned int K, @FFMNullable @FFMPointer long SearchOrder, long SearchOrderSize, @FFMNullable @FFMPointer long Symbols, long SymbolsSize, @FFMPointer long HandleResult, @FFMNullable @FFMPointer long Ctx);
        void OrcReleaseSymbolStringPoolEntry(@FFMPointer long S);
        @FFMPointer long OrcSymbolStringPoolEntryStr(@FFMPointer long S);
        void OrcReleaseResourceTracker(@FFMPointer long RT);
        void OrcResourceTrackerTransferTo(@FFMPointer long SrcRT, @FFMPointer long DstRT);
        @FFMPointer long OrcResourceTrackerRemove(@FFMPointer long RT);
        void OrcDisposeDefinitionGenerator(@FFMPointer long DG);
        void OrcDisposeMaterializationUnit(@FFMPointer long MU);
        @FFMPointer long OrcCreateCustomMaterializationUnit(@FFMPointer long Name, @FFMPointer long Ctx, @FFMPointer long Syms, long NumSyms, @FFMNullable @FFMPointer long InitSym, @FFMPointer long Materialize, @FFMPointer long Discard, @FFMPointer long Destroy);
        @FFMPointer long OrcAbsoluteSymbols(@FFMPointer long Syms, long NumPairs);
        @FFMPointer long OrcLazyReexports(@FFMPointer long LCTM, @FFMPointer long ISM, @FFMPointer long SourceRef, @FFMPointer long CallableAliases, long NumPairs);
        void OrcDisposeMaterializationResponsibility(@FFMPointer long MR);
        @FFMPointer long OrcMaterializationResponsibilityGetTargetDylib(@FFMPointer long MR);
        @FFMPointer long OrcMaterializationResponsibilityGetExecutionSession(@FFMPointer long MR);
        @FFMPointer long OrcMaterializationResponsibilityGetSymbols(@FFMPointer long MR, @FFMPointer long NumPairs);
        void OrcDisposeCSymbolFlagsMap(@FFMPointer long Pairs);
        @FFMPointer long OrcMaterializationResponsibilityGetInitializerSymbol(@FFMPointer long MR);
        @FFMPointer long OrcMaterializationResponsibilityGetRequestedSymbols(@FFMPointer long MR, @FFMPointer long NumSymbols);
        void OrcDisposeSymbols(@FFMPointer long Symbols);
        @FFMPointer long OrcMaterializationResponsibilityNotifyResolved(@FFMPointer long MR, @FFMPointer long Symbols, long NumPairs);
        @FFMPointer long OrcMaterializationResponsibilityNotifyEmitted(@FFMPointer long MR, @FFMPointer long SymbolDepGroups, long NumSymbolDepGroups);
        @FFMPointer long OrcMaterializationResponsibilityDefineMaterializing(@FFMPointer long MR, @FFMPointer long Pairs, long NumPairs);
        void OrcMaterializationResponsibilityFailMaterialization(@FFMPointer long MR);
        @FFMPointer long OrcMaterializationResponsibilityReplace(@FFMPointer long MR, @FFMPointer long MU);
        @FFMPointer long OrcMaterializationResponsibilityDelegate(@FFMPointer long MR, @FFMPointer long Symbols, long NumSymbols, @FFMPointer long Result);
        void OrcMaterializationResponsibilityAddDependencies(@FFMPointer long MR, @FFMPointer long Name, @FFMPointer long Dependencies, long NumPairs);
        void OrcMaterializationResponsibilityAddDependenciesForAll(@FFMPointer long MR, @FFMPointer long Dependencies, long NumPairs);
        @FFMPointer long OrcExecutionSessionCreateBareJITDylib(@FFMPointer long ES, @FFMPointer long Name);
        @FFMPointer long OrcExecutionSessionCreateJITDylib(@FFMPointer long ES, @FFMPointer long Result, @FFMPointer long Name);
        @FFMPointer long OrcExecutionSessionGetJITDylibByName(@FFMPointer long ES, @FFMPointer long Name);
        @FFMPointer long OrcJITDylibCreateResourceTracker(@FFMPointer long JD);
        @FFMPointer long OrcJITDylibGetDefaultResourceTracker(@FFMPointer long JD);
        @FFMPointer long OrcJITDylibDefine(@FFMPointer long JD, @FFMPointer long MU);
        @FFMPointer long OrcJITDylibClear(@FFMPointer long JD);
        void OrcJITDylibAddGenerator(@FFMPointer long JD, @FFMPointer long DG);
        @FFMPointer long OrcCreateCustomCAPIDefinitionGenerator(@FFMPointer long F, @FFMNullable @FFMPointer long Ctx, @FFMNullable @FFMPointer long Dispose);
        void OrcLookupStateContinueLookup(@FFMPointer long S, @FFMPointer long Err);
        @FFMPointer long OrcCreateDynamicLibrarySearchGeneratorForProcess(@FFMPointer long Result, @FFMCChar byte GlobalPrefx, @FFMNullable @FFMPointer long Filter, @FFMNullable @FFMPointer long FilterCtx);
        @FFMPointer long OrcCreateDynamicLibrarySearchGeneratorForPath(@FFMPointer long Result, @FFMPointer long FileName, @FFMCChar byte GlobalPrefix, @FFMNullable @FFMPointer long Filter, @FFMNullable @FFMPointer long FilterCtx);
        @FFMPointer long OrcCreateStaticLibrarySearchGeneratorForPath(@FFMPointer long Result, @FFMPointer long ObjLayer, @FFMPointer long FileName);
        @FFMPointer long OrcCreateNewThreadSafeContext();
        @FFMPointer long OrcCreateNewThreadSafeContextFromLLVMContext(@FFMPointer long Ctx);
        void OrcDisposeThreadSafeContext(@FFMPointer long TSCtx);
        @FFMPointer long OrcCreateNewThreadSafeModule(@FFMPointer long M, @FFMPointer long TSCtx);
        void OrcDisposeThreadSafeModule(@FFMPointer long TSM);
        @FFMPointer long OrcThreadSafeModuleWithModuleDo(@FFMPointer long TSM, @FFMPointer long F, @FFMPointer long Ctx);
        @FFMPointer long OrcJITTargetMachineBuilderDetectHost(@FFMPointer long Result);
        @FFMPointer long OrcJITTargetMachineBuilderCreateFromTargetMachine(@FFMPointer long TM);
        void OrcDisposeJITTargetMachineBuilder(@FFMPointer long JTMB);
        @FFMPointer long OrcJITTargetMachineBuilderGetTargetTriple(@FFMPointer long JTMB);
        void OrcJITTargetMachineBuilderSetTargetTriple(@FFMPointer long JTMB, @FFMPointer long TargetTriple);
        @FFMPointer long OrcObjectLayerAddObjectFile(@FFMPointer long ObjLayer, @FFMPointer long JD, @FFMPointer long ObjBuffer);
        @FFMPointer long OrcObjectLayerAddObjectFileWithRT(@FFMPointer long ObjLayer, @FFMPointer long RT, @FFMPointer long ObjBuffer);
        void OrcObjectLayerEmit(@FFMPointer long ObjLayer, @FFMPointer long R, @FFMPointer long ObjBuffer);
        void OrcDisposeObjectLayer(@FFMPointer long ObjLayer);
        void OrcIRTransformLayerEmit(@FFMPointer long IRTransformLayer, @FFMPointer long MR, @FFMPointer long TSM);
        void OrcIRTransformLayerSetTransform(@FFMPointer long IRTransformLayer, @FFMPointer long TransformFunction, @FFMPointer long Ctx);
        void OrcObjectTransformLayerSetTransform(@FFMPointer long ObjTransformLayer, @FFMPointer long TransformFunction, @FFMPointer long Ctx);
        @FFMPointer long OrcCreateLocalIndirectStubsManager(@FFMPointer long TargetTriple);
        void OrcDisposeIndirectStubsManager(@FFMPointer long ISM);
        @FFMPointer long OrcCreateLocalLazyCallThroughManager(@FFMPointer long TargetTriple, @FFMPointer long ES, long ErrorHandlerAddr, @FFMPointer long LCTM);
        void OrcDisposeLazyCallThroughManager(@FFMPointer long LCTM);
        @FFMPointer long OrcCreateDumpObjects(@FFMPointer long DumpDir, @FFMPointer long IdentifierOverride);
        void OrcDisposeDumpObjects(@FFMPointer long DumpObjects);
        @FFMPointer long OrcDumpObjects_CallOperator(@FFMPointer long DumpObjects, @FFMPointer long ObjBuffer);
    }

    public static final int
        LLVMJITSymbolGenericFlagsNone                           = 0,
        LLVMJITSymbolGenericFlagsExported                       = 1 << 0,
        LLVMJITSymbolGenericFlagsWeak                           = 1 << 1,
        LLVMJITSymbolGenericFlagsCallable                       = 1 << 2,
        LLVMJITSymbolGenericFlagsMaterializationSideEffectsOnly = 1 << 3;

    public static final int
        LLVMOrcLookupKindStatic = 0,
        LLVMOrcLookupKindDLSym  = 1;

    public static final int
        LLVMOrcJITDylibLookupFlagsMatchExportedSymbolsOnly = 0,
        LLVMOrcJITDylibLookupFlagsMatchAllSymbols          = 1;

    public static final int
        LLVMOrcSymbolLookupFlagsRequiredSymbol         = 0,
        LLVMOrcSymbolLookupFlagsWeaklyReferencedSymbol = 1;

    protected LLVMOrc() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMOrcExecutionSessionSetErrorReporter ] ---

    /** {@code void LLVMOrcExecutionSessionSetErrorReporter(LLVMOrcExecutionSessionRef ES, LLVMOrcErrorReporterFunction ReportError, void * Ctx)} */
    public static void LLVMOrcExecutionSessionSetErrorReporter(@NativeType("LLVMOrcExecutionSessionRef") long ES, LLVMOrcErrorReporterFunction ReportError, @NativeType("void *") long Ctx) {
        $.OrcExecutionSessionSetErrorReporter(ES, ReportError.address(), Ctx);
    }

    // --- [ LLVMOrcExecutionSessionGetSymbolStringPool ] ---

    /** {@code LLVMOrcSymbolStringPoolRef LLVMOrcExecutionSessionGetSymbolStringPool(LLVMOrcExecutionSessionRef ES)} */
    public static @NativeType("LLVMOrcSymbolStringPoolRef") long LLVMOrcExecutionSessionGetSymbolStringPool(@NativeType("LLVMOrcExecutionSessionRef") long ES) {
        return $.OrcExecutionSessionGetSymbolStringPool(ES);
    }

    // --- [ LLVMOrcSymbolStringPoolClearDeadEntries ] ---

    /** {@code void LLVMOrcSymbolStringPoolClearDeadEntries(LLVMOrcSymbolStringPoolRef SSP)} */
    public static void LLVMOrcSymbolStringPoolClearDeadEntries(@NativeType("LLVMOrcSymbolStringPoolRef") long SSP) {
        $.OrcSymbolStringPoolClearDeadEntries(SSP);
    }

    // --- [ LLVMOrcExecutionSessionIntern ] ---

    /** {@code LLVMOrcSymbolStringPoolEntryRef LLVMOrcExecutionSessionIntern(LLVMOrcExecutionSessionRef ES, char const * Name)} */
    public static @NativeType("LLVMOrcSymbolStringPoolEntryRef") long LLVMOrcExecutionSessionIntern(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.OrcExecutionSessionIntern(ES, memAddress(Name));
    }

    /** {@code LLVMOrcSymbolStringPoolEntryRef LLVMOrcExecutionSessionIntern(LLVMOrcExecutionSessionRef ES, char const * Name)} */
    public static @NativeType("LLVMOrcSymbolStringPoolEntryRef") long LLVMOrcExecutionSessionIntern(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.OrcExecutionSessionIntern(ES, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcRetainSymbolStringPoolEntry ] ---

    /** {@code void LLVMOrcRetainSymbolStringPoolEntry(LLVMOrcSymbolStringPoolEntryRef S)} */
    public static void LLVMOrcRetainSymbolStringPoolEntry(@NativeType("LLVMOrcSymbolStringPoolEntryRef") long S) {
        $.OrcRetainSymbolStringPoolEntry(S);
    }

    // --- [ LLVMOrcExecutionSessionLookup ] ---

    /** {@code void LLVMOrcExecutionSessionLookup(LLVMOrcExecutionSessionRef ES, LLVMOrcLookupKind K, LLVMOrcCJITDylibSearchOrder SearchOrder, size_t SearchOrderSize, LLVMOrcCLookupSet Symbols, size_t SymbolsSize, LLVMOrcExecutionSessionLookupHandleResultFunction HandleResult, void * Ctx)} */
    public static void LLVMOrcExecutionSessionLookup(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("LLVMOrcLookupKind") int K, @NativeType("LLVMOrcCJITDylibSearchOrder") LLVMOrcCJITDylibSearchOrderElement.@Nullable Buffer SearchOrder, @NativeType("LLVMOrcCLookupSet") LLVMOrcCLookupSetElement.@Nullable Buffer Symbols, LLVMOrcExecutionSessionLookupHandleResultFunction HandleResult, @NativeType("void *") long Ctx) {
        $.OrcExecutionSessionLookup(ES, K, memAddressSafe(SearchOrder), (long)remainingSafe(SearchOrder), memAddressSafe(Symbols), (long)remainingSafe(Symbols), HandleResult.address(), Ctx);
    }

    // --- [ LLVMOrcReleaseSymbolStringPoolEntry ] ---

    /** {@code void LLVMOrcReleaseSymbolStringPoolEntry(LLVMOrcSymbolStringPoolEntryRef S)} */
    public static void LLVMOrcReleaseSymbolStringPoolEntry(@NativeType("LLVMOrcSymbolStringPoolEntryRef") long S) {
        $.OrcReleaseSymbolStringPoolEntry(S);
    }

    // --- [ LLVMOrcSymbolStringPoolEntryStr ] ---

    /** {@code char const * LLVMOrcSymbolStringPoolEntryStr(LLVMOrcSymbolStringPoolEntryRef S)} */
    public static @Nullable @NativeType("char const *") String LLVMOrcSymbolStringPoolEntryStr(@NativeType("LLVMOrcSymbolStringPoolEntryRef") long S) {
        var __result = $.OrcSymbolStringPoolEntryStr(S);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMOrcReleaseResourceTracker ] ---

    /** {@code void LLVMOrcReleaseResourceTracker(LLVMOrcResourceTrackerRef RT)} */
    public static void LLVMOrcReleaseResourceTracker(@NativeType("LLVMOrcResourceTrackerRef") long RT) {
        $.OrcReleaseResourceTracker(RT);
    }

    // --- [ LLVMOrcResourceTrackerTransferTo ] ---

    /** {@code void LLVMOrcResourceTrackerTransferTo(LLVMOrcResourceTrackerRef SrcRT, LLVMOrcResourceTrackerRef DstRT)} */
    public static void LLVMOrcResourceTrackerTransferTo(@NativeType("LLVMOrcResourceTrackerRef") long SrcRT, @NativeType("LLVMOrcResourceTrackerRef") long DstRT) {
        $.OrcResourceTrackerTransferTo(SrcRT, DstRT);
    }

    // --- [ LLVMOrcResourceTrackerRemove ] ---

    /** {@code LLVMErrorRef LLVMOrcResourceTrackerRemove(LLVMOrcResourceTrackerRef RT)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcResourceTrackerRemove(@NativeType("LLVMOrcResourceTrackerRef") long RT) {
        return $.OrcResourceTrackerRemove(RT);
    }

    // --- [ LLVMOrcDisposeDefinitionGenerator ] ---

    /** {@code void LLVMOrcDisposeDefinitionGenerator(LLVMOrcDefinitionGeneratorRef DG)} */
    public static void LLVMOrcDisposeDefinitionGenerator(@NativeType("LLVMOrcDefinitionGeneratorRef") long DG) {
        $.OrcDisposeDefinitionGenerator(DG);
    }

    // --- [ LLVMOrcDisposeMaterializationUnit ] ---

    /** {@code void LLVMOrcDisposeMaterializationUnit(LLVMOrcMaterializationUnitRef MU)} */
    public static void LLVMOrcDisposeMaterializationUnit(@NativeType("LLVMOrcMaterializationUnitRef") long MU) {
        $.OrcDisposeMaterializationUnit(MU);
    }

    // --- [ LLVMOrcCreateCustomMaterializationUnit ] ---

    /** {@code LLVMOrcMaterializationUnitRef LLVMOrcCreateCustomMaterializationUnit(char const * Name, void * Ctx, LLVMOrcCSymbolFlagsMapPairs Syms, size_t NumSyms, LLVMOrcSymbolStringPoolEntryRef InitSym, LLVMOrcMaterializationUnitMaterializeFunction Materialize, LLVMOrcMaterializationUnitDiscardFunction Discard, LLVMOrcMaterializationUnitDestroyFunction Destroy)} */
    public static @NativeType("LLVMOrcMaterializationUnitRef") long LLVMOrcCreateCustomMaterializationUnit(@NativeType("char const *") ByteBuffer Name, @NativeType("void *") long Ctx, @NativeType("LLVMOrcCSymbolFlagsMapPairs") LLVMOrcCSymbolFlagsMapPair.Buffer Syms, @NativeType("LLVMOrcSymbolStringPoolEntryRef") long InitSym, LLVMOrcMaterializationUnitMaterializeFunction Materialize, LLVMOrcMaterializationUnitDiscardFunction Discard, LLVMOrcMaterializationUnitDestroyFunction Destroy) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.OrcCreateCustomMaterializationUnit(memAddress(Name), Ctx, Syms.address(), (long)Syms.remaining(), InitSym, Materialize.address(), Discard.address(), Destroy.address());
    }

    /** {@code LLVMOrcMaterializationUnitRef LLVMOrcCreateCustomMaterializationUnit(char const * Name, void * Ctx, LLVMOrcCSymbolFlagsMapPairs Syms, size_t NumSyms, LLVMOrcSymbolStringPoolEntryRef InitSym, LLVMOrcMaterializationUnitMaterializeFunction Materialize, LLVMOrcMaterializationUnitDiscardFunction Discard, LLVMOrcMaterializationUnitDestroyFunction Destroy)} */
    public static @NativeType("LLVMOrcMaterializationUnitRef") long LLVMOrcCreateCustomMaterializationUnit(@NativeType("char const *") CharSequence Name, @NativeType("void *") long Ctx, @NativeType("LLVMOrcCSymbolFlagsMapPairs") LLVMOrcCSymbolFlagsMapPair.Buffer Syms, @NativeType("LLVMOrcSymbolStringPoolEntryRef") long InitSym, LLVMOrcMaterializationUnitMaterializeFunction Materialize, LLVMOrcMaterializationUnitDiscardFunction Discard, LLVMOrcMaterializationUnitDestroyFunction Destroy) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.OrcCreateCustomMaterializationUnit(NameEncoded, Ctx, Syms.address(), (long)Syms.remaining(), InitSym, Materialize.address(), Discard.address(), Destroy.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcAbsoluteSymbols ] ---

    /** {@code LLVMOrcMaterializationUnitRef LLVMOrcAbsoluteSymbols(LLVMOrcCSymbolMapPairs Syms, size_t NumPairs)} */
    public static @NativeType("LLVMOrcMaterializationUnitRef") long LLVMOrcAbsoluteSymbols(@NativeType("LLVMOrcCSymbolMapPairs") LLVMOrcCSymbolMapPair.Buffer Syms) {
        return $.OrcAbsoluteSymbols(Syms.address(), (long)Syms.remaining());
    }

    // --- [ LLVMOrcLazyReexports ] ---

    /** {@code LLVMOrcMaterializationUnitRef LLVMOrcLazyReexports(LLVMOrcLazyCallThroughManagerRef LCTM, LLVMOrcIndirectStubsManagerRef ISM, LLVMOrcJITDylibRef SourceRef, LLVMOrcCSymbolAliasMapPairs CallableAliases, size_t NumPairs)} */
    public static @NativeType("LLVMOrcMaterializationUnitRef") long LLVMOrcLazyReexports(@NativeType("LLVMOrcLazyCallThroughManagerRef") long LCTM, @NativeType("LLVMOrcIndirectStubsManagerRef") long ISM, @NativeType("LLVMOrcJITDylibRef") long SourceRef, @NativeType("LLVMOrcCSymbolAliasMapPairs") LLVMOrcCSymbolAliasMapPair.Buffer CallableAliases) {
        return $.OrcLazyReexports(LCTM, ISM, SourceRef, CallableAliases.address(), (long)CallableAliases.remaining());
    }

    // --- [ LLVMOrcDisposeMaterializationResponsibility ] ---

    /** {@code void LLVMOrcDisposeMaterializationResponsibility(LLVMOrcMaterializationResponsibilityRef MR)} */
    public static void LLVMOrcDisposeMaterializationResponsibility(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR) {
        $.OrcDisposeMaterializationResponsibility(MR);
    }

    // --- [ LLVMOrcMaterializationResponsibilityGetTargetDylib ] ---

    /** {@code LLVMOrcJITDylibRef LLVMOrcMaterializationResponsibilityGetTargetDylib(LLVMOrcMaterializationResponsibilityRef MR)} */
    public static @NativeType("LLVMOrcJITDylibRef") long LLVMOrcMaterializationResponsibilityGetTargetDylib(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR) {
        return $.OrcMaterializationResponsibilityGetTargetDylib(MR);
    }

    // --- [ LLVMOrcMaterializationResponsibilityGetExecutionSession ] ---

    /** {@code LLVMOrcExecutionSessionRef LLVMOrcMaterializationResponsibilityGetExecutionSession(LLVMOrcMaterializationResponsibilityRef MR)} */
    public static @NativeType("LLVMOrcExecutionSessionRef") long LLVMOrcMaterializationResponsibilityGetExecutionSession(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR) {
        return $.OrcMaterializationResponsibilityGetExecutionSession(MR);
    }

    // --- [ LLVMOrcMaterializationResponsibilityGetSymbols ] ---

    /** {@code LLVMOrcCSymbolFlagsMapPairs LLVMOrcMaterializationResponsibilityGetSymbols(LLVMOrcMaterializationResponsibilityRef MR, size_t * NumPairs)} */
    public static @NativeType("LLVMOrcCSymbolFlagsMapPairs") LLVMOrcCSymbolFlagsMapPair.@Nullable Buffer LLVMOrcMaterializationResponsibilityGetSymbols(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var NumPairs = stack.callocPointer(1);
        try {
            var __result = $.OrcMaterializationResponsibilityGetSymbols(MR, memAddress(NumPairs));
            return LLVMOrcCSymbolFlagsMapPair.createSafe(__result, (int)NumPairs.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcDisposeCSymbolFlagsMap ] ---

    /** {@code void LLVMOrcDisposeCSymbolFlagsMap(LLVMOrcCSymbolFlagsMapPairs Pairs)} */
    public static void LLVMOrcDisposeCSymbolFlagsMap(@NativeType("LLVMOrcCSymbolFlagsMapPairs") LLVMOrcCSymbolFlagsMapPair Pairs) {
        $.OrcDisposeCSymbolFlagsMap(Pairs.address());
    }

    // --- [ LLVMOrcMaterializationResponsibilityGetInitializerSymbol ] ---

    /** {@code LLVMOrcSymbolStringPoolEntryRef LLVMOrcMaterializationResponsibilityGetInitializerSymbol(LLVMOrcMaterializationResponsibilityRef MR)} */
    public static @NativeType("LLVMOrcSymbolStringPoolEntryRef") long LLVMOrcMaterializationResponsibilityGetInitializerSymbol(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR) {
        return $.OrcMaterializationResponsibilityGetInitializerSymbol(MR);
    }

    // --- [ LLVMOrcMaterializationResponsibilityGetRequestedSymbols ] ---

    /** {@code LLVMOrcSymbolStringPoolEntryRef * LLVMOrcMaterializationResponsibilityGetRequestedSymbols(LLVMOrcMaterializationResponsibilityRef MR, size_t * NumSymbols)} */
    public static @Nullable @NativeType("LLVMOrcSymbolStringPoolEntryRef *") PointerBuffer LLVMOrcMaterializationResponsibilityGetRequestedSymbols(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var NumSymbols = stack.callocPointer(1);
        try {
            var __result = $.OrcMaterializationResponsibilityGetRequestedSymbols(MR, memAddress(NumSymbols));
            return memPointerBufferSafe(__result, (int)NumSymbols.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcDisposeSymbols ] ---

    /** {@code void LLVMOrcDisposeSymbols(LLVMOrcSymbolStringPoolEntryRef * Symbols)} */
    public static void LLVMOrcDisposeSymbols(@NativeType("LLVMOrcSymbolStringPoolEntryRef *") PointerBuffer Symbols) {
        $.OrcDisposeSymbols(memAddress(Symbols));
    }

    // --- [ LLVMOrcMaterializationResponsibilityNotifyResolved ] ---

    /** {@code LLVMErrorRef LLVMOrcMaterializationResponsibilityNotifyResolved(LLVMOrcMaterializationResponsibilityRef MR, LLVMOrcCSymbolMapPairs Symbols, size_t NumPairs)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcMaterializationResponsibilityNotifyResolved(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR, @NativeType("LLVMOrcCSymbolMapPairs") LLVMOrcCSymbolMapPair.Buffer Symbols) {
        return $.OrcMaterializationResponsibilityNotifyResolved(MR, Symbols.address(), (long)Symbols.remaining());
    }

    // --- [ LLVMOrcMaterializationResponsibilityNotifyEmitted ] ---

    /** {@code LLVMErrorRef LLVMOrcMaterializationResponsibilityNotifyEmitted(LLVMOrcMaterializationResponsibilityRef MR, LLVMOrcCSymbolDependenceGroup * SymbolDepGroups, size_t NumSymbolDepGroups)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcMaterializationResponsibilityNotifyEmitted(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR, @NativeType("LLVMOrcCSymbolDependenceGroup *") LLVMOrcCSymbolDependenceGroup.Buffer SymbolDepGroups) {
        return $.OrcMaterializationResponsibilityNotifyEmitted(MR, SymbolDepGroups.address(), (long)SymbolDepGroups.remaining());
    }

    // --- [ LLVMOrcMaterializationResponsibilityDefineMaterializing ] ---

    /** {@code LLVMErrorRef LLVMOrcMaterializationResponsibilityDefineMaterializing(LLVMOrcMaterializationResponsibilityRef MR, LLVMOrcCSymbolFlagsMapPairs Pairs, size_t NumPairs)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcMaterializationResponsibilityDefineMaterializing(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR, @NativeType("LLVMOrcCSymbolFlagsMapPairs") LLVMOrcCSymbolFlagsMapPair.Buffer Pairs) {
        return $.OrcMaterializationResponsibilityDefineMaterializing(MR, Pairs.address(), (long)Pairs.remaining());
    }

    // --- [ LLVMOrcMaterializationResponsibilityFailMaterialization ] ---

    /** {@code void LLVMOrcMaterializationResponsibilityFailMaterialization(LLVMOrcMaterializationResponsibilityRef MR)} */
    public static void LLVMOrcMaterializationResponsibilityFailMaterialization(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR) {
        $.OrcMaterializationResponsibilityFailMaterialization(MR);
    }

    // --- [ LLVMOrcMaterializationResponsibilityReplace ] ---

    /** {@code LLVMErrorRef LLVMOrcMaterializationResponsibilityReplace(LLVMOrcMaterializationResponsibilityRef MR, LLVMOrcMaterializationUnitRef MU)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcMaterializationResponsibilityReplace(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR, @NativeType("LLVMOrcMaterializationUnitRef") long MU) {
        return $.OrcMaterializationResponsibilityReplace(MR, MU);
    }

    // --- [ LLVMOrcMaterializationResponsibilityDelegate ] ---

    /** {@code LLVMErrorRef LLVMOrcMaterializationResponsibilityDelegate(LLVMOrcMaterializationResponsibilityRef MR, LLVMOrcSymbolStringPoolEntryRef * Symbols, size_t NumSymbols, LLVMOrcMaterializationResponsibilityRef * Result)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcMaterializationResponsibilityDelegate(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR, @NativeType("LLVMOrcSymbolStringPoolEntryRef *") PointerBuffer Symbols, @NativeType("LLVMOrcMaterializationResponsibilityRef *") PointerBuffer Result) {
        if (CHECKS) {
            check(Result, 1);
        }
        return $.OrcMaterializationResponsibilityDelegate(MR, memAddress(Symbols), (long)Symbols.remaining(), memAddress(Result));
    }

    // --- [ LLVMOrcMaterializationResponsibilityAddDependencies ] ---

    /** {@code void LLVMOrcMaterializationResponsibilityAddDependencies(LLVMOrcMaterializationResponsibilityRef MR, LLVMOrcSymbolStringPoolEntryRef Name, LLVMOrcCDependenceMapPairs Dependencies, size_t NumPairs)} */
    @Deprecated
    public static void LLVMOrcMaterializationResponsibilityAddDependencies(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR, @NativeType("LLVMOrcSymbolStringPoolEntryRef") long Name, @NativeType("LLVMOrcCDependenceMapPairs") LLVMOrcCDependenceMapPair.Buffer Dependencies) {
        $.OrcMaterializationResponsibilityAddDependencies(MR, Name, Dependencies.address(), (long)Dependencies.remaining());
    }

    // --- [ LLVMOrcMaterializationResponsibilityAddDependenciesForAll ] ---

    /** {@code void LLVMOrcMaterializationResponsibilityAddDependenciesForAll(LLVMOrcMaterializationResponsibilityRef MR, LLVMOrcCDependenceMapPairs Dependencies, size_t NumPairs)} */
    @Deprecated
    public static void LLVMOrcMaterializationResponsibilityAddDependenciesForAll(@NativeType("LLVMOrcMaterializationResponsibilityRef") long MR, @NativeType("LLVMOrcCDependenceMapPairs") LLVMOrcCDependenceMapPair.Buffer Dependencies) {
        $.OrcMaterializationResponsibilityAddDependenciesForAll(MR, Dependencies.address(), (long)Dependencies.remaining());
    }

    // --- [ LLVMOrcExecutionSessionCreateBareJITDylib ] ---

    /** {@code LLVMOrcJITDylibRef LLVMOrcExecutionSessionCreateBareJITDylib(LLVMOrcExecutionSessionRef ES, char const * Name)} */
    public static @NativeType("LLVMOrcJITDylibRef") long LLVMOrcExecutionSessionCreateBareJITDylib(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.OrcExecutionSessionCreateBareJITDylib(ES, memAddress(Name));
    }

    /** {@code LLVMOrcJITDylibRef LLVMOrcExecutionSessionCreateBareJITDylib(LLVMOrcExecutionSessionRef ES, char const * Name)} */
    public static @NativeType("LLVMOrcJITDylibRef") long LLVMOrcExecutionSessionCreateBareJITDylib(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.OrcExecutionSessionCreateBareJITDylib(ES, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcExecutionSessionCreateJITDylib ] ---

    /** {@code LLVMErrorRef LLVMOrcExecutionSessionCreateJITDylib(LLVMOrcExecutionSessionRef ES, LLVMOrcJITDylibRef * Result, char const * Name)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcExecutionSessionCreateJITDylib(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("LLVMOrcJITDylibRef *") PointerBuffer Result, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            check(Result, 1);
            checkNT1(Name);
        }
        return $.OrcExecutionSessionCreateJITDylib(ES, memAddress(Result), memAddress(Name));
    }

    /** {@code LLVMErrorRef LLVMOrcExecutionSessionCreateJITDylib(LLVMOrcExecutionSessionRef ES, LLVMOrcJITDylibRef * Result, char const * Name)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcExecutionSessionCreateJITDylib(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("LLVMOrcJITDylibRef *") PointerBuffer Result, @NativeType("char const *") CharSequence Name) {
        if (CHECKS) {
            check(Result, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.OrcExecutionSessionCreateJITDylib(ES, memAddress(Result), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcExecutionSessionGetJITDylibByName ] ---

    /** {@code LLVMOrcJITDylibRef LLVMOrcExecutionSessionGetJITDylibByName(LLVMOrcExecutionSessionRef ES, char const * Name)} */
    public static @NativeType("LLVMOrcJITDylibRef") long LLVMOrcExecutionSessionGetJITDylibByName(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.OrcExecutionSessionGetJITDylibByName(ES, memAddress(Name));
    }

    /** {@code LLVMOrcJITDylibRef LLVMOrcExecutionSessionGetJITDylibByName(LLVMOrcExecutionSessionRef ES, char const * Name)} */
    public static @NativeType("LLVMOrcJITDylibRef") long LLVMOrcExecutionSessionGetJITDylibByName(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.OrcExecutionSessionGetJITDylibByName(ES, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcJITDylibCreateResourceTracker ] ---

    /** {@code LLVMOrcResourceTrackerRef LLVMOrcJITDylibCreateResourceTracker(LLVMOrcJITDylibRef JD)} */
    public static @NativeType("LLVMOrcResourceTrackerRef") long LLVMOrcJITDylibCreateResourceTracker(@NativeType("LLVMOrcJITDylibRef") long JD) {
        return $.OrcJITDylibCreateResourceTracker(JD);
    }

    // --- [ LLVMOrcJITDylibGetDefaultResourceTracker ] ---

    /** {@code LLVMOrcResourceTrackerRef LLVMOrcJITDylibGetDefaultResourceTracker(LLVMOrcJITDylibRef JD)} */
    public static @NativeType("LLVMOrcResourceTrackerRef") long LLVMOrcJITDylibGetDefaultResourceTracker(@NativeType("LLVMOrcJITDylibRef") long JD) {
        return $.OrcJITDylibGetDefaultResourceTracker(JD);
    }

    // --- [ LLVMOrcJITDylibDefine ] ---

    /** {@code LLVMErrorRef LLVMOrcJITDylibDefine(LLVMOrcJITDylibRef JD, LLVMOrcMaterializationUnitRef MU)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcJITDylibDefine(@NativeType("LLVMOrcJITDylibRef") long JD, @NativeType("LLVMOrcMaterializationUnitRef") long MU) {
        return $.OrcJITDylibDefine(JD, MU);
    }

    // --- [ LLVMOrcJITDylibClear ] ---

    /** {@code LLVMErrorRef LLVMOrcJITDylibClear(LLVMOrcJITDylibRef JD)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcJITDylibClear(@NativeType("LLVMOrcJITDylibRef") long JD) {
        return $.OrcJITDylibClear(JD);
    }

    // --- [ LLVMOrcJITDylibAddGenerator ] ---

    /** {@code void LLVMOrcJITDylibAddGenerator(LLVMOrcJITDylibRef JD, LLVMOrcDefinitionGeneratorRef DG)} */
    public static void LLVMOrcJITDylibAddGenerator(@NativeType("LLVMOrcJITDylibRef") long JD, @NativeType("LLVMOrcDefinitionGeneratorRef") long DG) {
        $.OrcJITDylibAddGenerator(JD, DG);
    }

    // --- [ LLVMOrcCreateCustomCAPIDefinitionGenerator ] ---

    /** {@code LLVMOrcDefinitionGeneratorRef LLVMOrcCreateCustomCAPIDefinitionGenerator(LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction F, void * Ctx, LLVMOrcDisposeCAPIDefinitionGeneratorFunction Dispose)} */
    public static @NativeType("LLVMOrcDefinitionGeneratorRef") long LLVMOrcCreateCustomCAPIDefinitionGenerator(LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction F, @NativeType("void *") long Ctx, @Nullable LLVMOrcDisposeCAPIDefinitionGeneratorFunction Dispose) {
        return $.OrcCreateCustomCAPIDefinitionGenerator(F.address(), Ctx, memAddressSafe(Dispose));
    }

    // --- [ LLVMOrcLookupStateContinueLookup ] ---

    /** {@code void LLVMOrcLookupStateContinueLookup(LLVMOrcLookupStateRef S, LLVMErrorRef Err)} */
    public static void LLVMOrcLookupStateContinueLookup(@NativeType("LLVMOrcLookupStateRef") long S, @NativeType("LLVMErrorRef") long Err) {
        $.OrcLookupStateContinueLookup(S, Err);
    }

    // --- [ LLVMOrcCreateDynamicLibrarySearchGeneratorForProcess ] ---

    /** {@code LLVMErrorRef LLVMOrcCreateDynamicLibrarySearchGeneratorForProcess(LLVMOrcDefinitionGeneratorRef * Result, char GlobalPrefx, LLVMOrcSymbolPredicate Filter, void * FilterCtx)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcCreateDynamicLibrarySearchGeneratorForProcess(@NativeType("LLVMOrcDefinitionGeneratorRef *") PointerBuffer Result, @NativeType("char") byte GlobalPrefx, @Nullable LLVMOrcSymbolPredicate Filter, @NativeType("void *") long FilterCtx) {
        if (CHECKS) {
            check(Result, 1);
        }
        return $.OrcCreateDynamicLibrarySearchGeneratorForProcess(memAddress(Result), GlobalPrefx, memAddressSafe(Filter), FilterCtx);
    }

    // --- [ LLVMOrcCreateDynamicLibrarySearchGeneratorForPath ] ---

    /** {@code LLVMErrorRef LLVMOrcCreateDynamicLibrarySearchGeneratorForPath(LLVMOrcDefinitionGeneratorRef * Result, char const * FileName, char GlobalPrefix, LLVMOrcSymbolPredicate Filter, void * FilterCtx)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcCreateDynamicLibrarySearchGeneratorForPath(@NativeType("LLVMOrcDefinitionGeneratorRef *") PointerBuffer Result, @NativeType("char const *") ByteBuffer FileName, @NativeType("char") byte GlobalPrefix, @Nullable LLVMOrcSymbolPredicate Filter, @NativeType("void *") long FilterCtx) {
        if (CHECKS) {
            check(Result, 1);
            checkNT1(FileName);
        }
        return $.OrcCreateDynamicLibrarySearchGeneratorForPath(memAddress(Result), memAddress(FileName), GlobalPrefix, memAddressSafe(Filter), FilterCtx);
    }

    /** {@code LLVMErrorRef LLVMOrcCreateDynamicLibrarySearchGeneratorForPath(LLVMOrcDefinitionGeneratorRef * Result, char const * FileName, char GlobalPrefix, LLVMOrcSymbolPredicate Filter, void * FilterCtx)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcCreateDynamicLibrarySearchGeneratorForPath(@NativeType("LLVMOrcDefinitionGeneratorRef *") PointerBuffer Result, @NativeType("char const *") CharSequence FileName, @NativeType("char") byte GlobalPrefix, @Nullable LLVMOrcSymbolPredicate Filter, @NativeType("void *") long FilterCtx) {
        if (CHECKS) {
            check(Result, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(FileName, true);
            var FileNameEncoded = stack.getPointerAddress();
            return $.OrcCreateDynamicLibrarySearchGeneratorForPath(memAddress(Result), FileNameEncoded, GlobalPrefix, memAddressSafe(Filter), FilterCtx);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcCreateStaticLibrarySearchGeneratorForPath ] ---

    /** {@code LLVMErrorRef LLVMOrcCreateStaticLibrarySearchGeneratorForPath(LLVMOrcDefinitionGeneratorRef * Result, LLVMOrcObjectLayerRef ObjLayer, char const * FileName)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcCreateStaticLibrarySearchGeneratorForPath(@NativeType("LLVMOrcDefinitionGeneratorRef *") PointerBuffer Result, @NativeType("LLVMOrcObjectLayerRef") long ObjLayer, @NativeType("char const *") ByteBuffer FileName) {
        if (CHECKS) {
            check(Result, 1);
            checkNT1(FileName);
        }
        return $.OrcCreateStaticLibrarySearchGeneratorForPath(memAddress(Result), ObjLayer, memAddress(FileName));
    }

    /** {@code LLVMErrorRef LLVMOrcCreateStaticLibrarySearchGeneratorForPath(LLVMOrcDefinitionGeneratorRef * Result, LLVMOrcObjectLayerRef ObjLayer, char const * FileName)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcCreateStaticLibrarySearchGeneratorForPath(@NativeType("LLVMOrcDefinitionGeneratorRef *") PointerBuffer Result, @NativeType("LLVMOrcObjectLayerRef") long ObjLayer, @NativeType("char const *") CharSequence FileName) {
        if (CHECKS) {
            check(Result, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(FileName, true);
            var FileNameEncoded = stack.getPointerAddress();
            return $.OrcCreateStaticLibrarySearchGeneratorForPath(memAddress(Result), ObjLayer, FileNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcCreateNewThreadSafeContext ] ---

    /** {@code LLVMOrcThreadSafeContextRef LLVMOrcCreateNewThreadSafeContext(void)} */
    public static @NativeType("LLVMOrcThreadSafeContextRef") long LLVMOrcCreateNewThreadSafeContext() {
        return $.OrcCreateNewThreadSafeContext();
    }

    // --- [ LLVMOrcCreateNewThreadSafeContextFromLLVMContext ] ---

    /** {@code LLVMOrcThreadSafeContextRef LLVMOrcCreateNewThreadSafeContextFromLLVMContext(LLVMContextRef Ctx)} */
    public static @NativeType("LLVMOrcThreadSafeContextRef") long LLVMOrcCreateNewThreadSafeContextFromLLVMContext(@NativeType("LLVMContextRef") long Ctx) {
        return $.OrcCreateNewThreadSafeContextFromLLVMContext(Ctx);
    }

    // --- [ LLVMOrcDisposeThreadSafeContext ] ---

    /** {@code void LLVMOrcDisposeThreadSafeContext(LLVMOrcThreadSafeContextRef TSCtx)} */
    public static void LLVMOrcDisposeThreadSafeContext(@NativeType("LLVMOrcThreadSafeContextRef") long TSCtx) {
        $.OrcDisposeThreadSafeContext(TSCtx);
    }

    // --- [ LLVMOrcCreateNewThreadSafeModule ] ---

    /** {@code LLVMOrcThreadSafeModuleRef LLVMOrcCreateNewThreadSafeModule(LLVMModuleRef M, LLVMOrcThreadSafeContextRef TSCtx)} */
    public static @NativeType("LLVMOrcThreadSafeModuleRef") long LLVMOrcCreateNewThreadSafeModule(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMOrcThreadSafeContextRef") long TSCtx) {
        return $.OrcCreateNewThreadSafeModule(M, TSCtx);
    }

    // --- [ LLVMOrcDisposeThreadSafeModule ] ---

    /** {@code void LLVMOrcDisposeThreadSafeModule(LLVMOrcThreadSafeModuleRef TSM)} */
    public static void LLVMOrcDisposeThreadSafeModule(@NativeType("LLVMOrcThreadSafeModuleRef") long TSM) {
        $.OrcDisposeThreadSafeModule(TSM);
    }

    // --- [ LLVMOrcThreadSafeModuleWithModuleDo ] ---

    /** {@code LLVMErrorRef LLVMOrcThreadSafeModuleWithModuleDo(LLVMOrcThreadSafeModuleRef TSM, LLVMOrcGenericIRModuleOperationFunction F, void * Ctx)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcThreadSafeModuleWithModuleDo(@NativeType("LLVMOrcThreadSafeModuleRef") long TSM, LLVMOrcGenericIRModuleOperationFunction F, @NativeType("void *") long Ctx) {
        return $.OrcThreadSafeModuleWithModuleDo(TSM, F.address(), Ctx);
    }

    // --- [ LLVMOrcJITTargetMachineBuilderDetectHost ] ---

    /** {@code LLVMErrorRef LLVMOrcJITTargetMachineBuilderDetectHost(LLVMOrcJITTargetMachineBuilderRef * Result)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcJITTargetMachineBuilderDetectHost(@NativeType("LLVMOrcJITTargetMachineBuilderRef *") PointerBuffer Result) {
        if (CHECKS) {
            check(Result, 1);
        }
        return $.OrcJITTargetMachineBuilderDetectHost(memAddress(Result));
    }

    // --- [ LLVMOrcJITTargetMachineBuilderCreateFromTargetMachine ] ---

    /** {@code LLVMOrcJITTargetMachineBuilderRef LLVMOrcJITTargetMachineBuilderCreateFromTargetMachine(LLVMTargetMachineRef TM)} */
    public static @NativeType("LLVMOrcJITTargetMachineBuilderRef") long LLVMOrcJITTargetMachineBuilderCreateFromTargetMachine(@NativeType("LLVMTargetMachineRef") long TM) {
        return $.OrcJITTargetMachineBuilderCreateFromTargetMachine(TM);
    }

    // --- [ LLVMOrcDisposeJITTargetMachineBuilder ] ---

    /** {@code void LLVMOrcDisposeJITTargetMachineBuilder(LLVMOrcJITTargetMachineBuilderRef JTMB)} */
    public static void LLVMOrcDisposeJITTargetMachineBuilder(@NativeType("LLVMOrcJITTargetMachineBuilderRef") long JTMB) {
        $.OrcDisposeJITTargetMachineBuilder(JTMB);
    }

    // --- [ LLVMOrcJITTargetMachineBuilderGetTargetTriple ] ---

    /** {@code char * LLVMOrcJITTargetMachineBuilderGetTargetTriple(LLVMOrcJITTargetMachineBuilderRef JTMB)} */
    public static @Nullable @NativeType("char *") String LLVMOrcJITTargetMachineBuilderGetTargetTriple(@NativeType("LLVMOrcJITTargetMachineBuilderRef") long JTMB) {
        var __result = $.OrcJITTargetMachineBuilderGetTargetTriple(JTMB);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMOrcJITTargetMachineBuilderSetTargetTriple ] ---

    /** {@code void LLVMOrcJITTargetMachineBuilderSetTargetTriple(LLVMOrcJITTargetMachineBuilderRef JTMB, char const * TargetTriple)} */
    public static void LLVMOrcJITTargetMachineBuilderSetTargetTriple(@NativeType("LLVMOrcJITTargetMachineBuilderRef") long JTMB, @NativeType("char const *") ByteBuffer TargetTriple) {
        if (CHECKS) {
            checkNT1(TargetTriple);
        }
        $.OrcJITTargetMachineBuilderSetTargetTriple(JTMB, memAddress(TargetTriple));
    }

    /** {@code void LLVMOrcJITTargetMachineBuilderSetTargetTriple(LLVMOrcJITTargetMachineBuilderRef JTMB, char const * TargetTriple)} */
    public static void LLVMOrcJITTargetMachineBuilderSetTargetTriple(@NativeType("LLVMOrcJITTargetMachineBuilderRef") long JTMB, @NativeType("char const *") CharSequence TargetTriple) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(TargetTriple, true);
            var TargetTripleEncoded = stack.getPointerAddress();
            $.OrcJITTargetMachineBuilderSetTargetTriple(JTMB, TargetTripleEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcObjectLayerAddObjectFile ] ---

    /** {@code LLVMErrorRef LLVMOrcObjectLayerAddObjectFile(LLVMOrcObjectLayerRef ObjLayer, LLVMOrcJITDylibRef JD, LLVMMemoryBufferRef ObjBuffer)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcObjectLayerAddObjectFile(@NativeType("LLVMOrcObjectLayerRef") long ObjLayer, @NativeType("LLVMOrcJITDylibRef") long JD, @NativeType("LLVMMemoryBufferRef") long ObjBuffer) {
        return $.OrcObjectLayerAddObjectFile(ObjLayer, JD, ObjBuffer);
    }

    // --- [ LLVMOrcObjectLayerAddObjectFileWithRT ] ---

    /** {@code LLVMErrorRef LLVMOrcObjectLayerAddObjectFileWithRT(LLVMOrcObjectLayerRef ObjLayer, LLVMOrcResourceTrackerRef RT, LLVMMemoryBufferRef ObjBuffer)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcObjectLayerAddObjectFileWithRT(@NativeType("LLVMOrcObjectLayerRef") long ObjLayer, @NativeType("LLVMOrcResourceTrackerRef") long RT, @NativeType("LLVMMemoryBufferRef") long ObjBuffer) {
        return $.OrcObjectLayerAddObjectFileWithRT(ObjLayer, RT, ObjBuffer);
    }

    // --- [ LLVMOrcObjectLayerEmit ] ---

    /** {@code void LLVMOrcObjectLayerEmit(LLVMOrcObjectLayerRef ObjLayer, LLVMOrcMaterializationResponsibilityRef R, LLVMMemoryBufferRef ObjBuffer)} */
    public static void LLVMOrcObjectLayerEmit(@NativeType("LLVMOrcObjectLayerRef") long ObjLayer, @NativeType("LLVMOrcMaterializationResponsibilityRef") long R, @NativeType("LLVMMemoryBufferRef") long ObjBuffer) {
        $.OrcObjectLayerEmit(ObjLayer, R, ObjBuffer);
    }

    // --- [ LLVMOrcDisposeObjectLayer ] ---

    /** {@code void LLVMOrcDisposeObjectLayer(LLVMOrcObjectLayerRef ObjLayer)} */
    public static void LLVMOrcDisposeObjectLayer(@NativeType("LLVMOrcObjectLayerRef") long ObjLayer) {
        $.OrcDisposeObjectLayer(ObjLayer);
    }

    // --- [ LLVMOrcIRTransformLayerEmit ] ---

    /** {@code void LLVMOrcIRTransformLayerEmit(LLVMOrcIRTransformLayerRef IRTransformLayer, LLVMOrcMaterializationResponsibilityRef MR, LLVMOrcThreadSafeModuleRef TSM)} */
    public static void LLVMOrcIRTransformLayerEmit(@NativeType("LLVMOrcIRTransformLayerRef") long IRTransformLayer, @NativeType("LLVMOrcMaterializationResponsibilityRef") long MR, @NativeType("LLVMOrcThreadSafeModuleRef") long TSM) {
        $.OrcIRTransformLayerEmit(IRTransformLayer, MR, TSM);
    }

    // --- [ LLVMOrcIRTransformLayerSetTransform ] ---

    /** {@code void LLVMOrcIRTransformLayerSetTransform(LLVMOrcIRTransformLayerRef IRTransformLayer, LLVMOrcIRTransformLayerTransformFunction TransformFunction, void * Ctx)} */
    public static void LLVMOrcIRTransformLayerSetTransform(@NativeType("LLVMOrcIRTransformLayerRef") long IRTransformLayer, LLVMOrcIRTransformLayerTransformFunction TransformFunction, @NativeType("void *") long Ctx) {
        $.OrcIRTransformLayerSetTransform(IRTransformLayer, TransformFunction.address(), Ctx);
    }

    // --- [ LLVMOrcObjectTransformLayerSetTransform ] ---

    /** {@code void LLVMOrcObjectTransformLayerSetTransform(LLVMOrcObjectTransformLayerRef ObjTransformLayer, LLVMOrcObjectTransformLayerTransformFunction TransformFunction, void * Ctx)} */
    public static void LLVMOrcObjectTransformLayerSetTransform(@NativeType("LLVMOrcObjectTransformLayerRef") long ObjTransformLayer, LLVMOrcObjectTransformLayerTransformFunction TransformFunction, @NativeType("void *") long Ctx) {
        $.OrcObjectTransformLayerSetTransform(ObjTransformLayer, TransformFunction.address(), Ctx);
    }

    // --- [ LLVMOrcCreateLocalIndirectStubsManager ] ---

    /** {@code LLVMOrcIndirectStubsManagerRef LLVMOrcCreateLocalIndirectStubsManager(char const * TargetTriple)} */
    public static @NativeType("LLVMOrcIndirectStubsManagerRef") long LLVMOrcCreateLocalIndirectStubsManager(@NativeType("char const *") ByteBuffer TargetTriple) {
        if (CHECKS) {
            checkNT1(TargetTriple);
        }
        return $.OrcCreateLocalIndirectStubsManager(memAddress(TargetTriple));
    }

    /** {@code LLVMOrcIndirectStubsManagerRef LLVMOrcCreateLocalIndirectStubsManager(char const * TargetTriple)} */
    public static @NativeType("LLVMOrcIndirectStubsManagerRef") long LLVMOrcCreateLocalIndirectStubsManager(@NativeType("char const *") CharSequence TargetTriple) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(TargetTriple, true);
            var TargetTripleEncoded = stack.getPointerAddress();
            return $.OrcCreateLocalIndirectStubsManager(TargetTripleEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcDisposeIndirectStubsManager ] ---

    /** {@code void LLVMOrcDisposeIndirectStubsManager(LLVMOrcIndirectStubsManagerRef ISM)} */
    public static void LLVMOrcDisposeIndirectStubsManager(@NativeType("LLVMOrcIndirectStubsManagerRef") long ISM) {
        $.OrcDisposeIndirectStubsManager(ISM);
    }

    // --- [ LLVMOrcCreateLocalLazyCallThroughManager ] ---

    /** {@code LLVMErrorRef LLVMOrcCreateLocalLazyCallThroughManager(char const * TargetTriple, LLVMOrcExecutionSessionRef ES, LLVMOrcJITTargetAddress ErrorHandlerAddr, LLVMOrcLazyCallThroughManagerRef * LCTM)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcCreateLocalLazyCallThroughManager(@NativeType("char const *") ByteBuffer TargetTriple, @NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("LLVMOrcJITTargetAddress") long ErrorHandlerAddr, @NativeType("LLVMOrcLazyCallThroughManagerRef *") PointerBuffer LCTM) {
        if (CHECKS) {
            checkNT1(TargetTriple);
            check(LCTM, 1);
        }
        return $.OrcCreateLocalLazyCallThroughManager(memAddress(TargetTriple), ES, ErrorHandlerAddr, memAddress(LCTM));
    }

    /** {@code LLVMErrorRef LLVMOrcCreateLocalLazyCallThroughManager(char const * TargetTriple, LLVMOrcExecutionSessionRef ES, LLVMOrcJITTargetAddress ErrorHandlerAddr, LLVMOrcLazyCallThroughManagerRef * LCTM)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcCreateLocalLazyCallThroughManager(@NativeType("char const *") CharSequence TargetTriple, @NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("LLVMOrcJITTargetAddress") long ErrorHandlerAddr, @NativeType("LLVMOrcLazyCallThroughManagerRef *") PointerBuffer LCTM) {
        if (CHECKS) {
            check(LCTM, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(TargetTriple, true);
            var TargetTripleEncoded = stack.getPointerAddress();
            return $.OrcCreateLocalLazyCallThroughManager(TargetTripleEncoded, ES, ErrorHandlerAddr, memAddress(LCTM));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcDisposeLazyCallThroughManager ] ---

    /** {@code void LLVMOrcDisposeLazyCallThroughManager(LLVMOrcLazyCallThroughManagerRef LCTM)} */
    public static void LLVMOrcDisposeLazyCallThroughManager(@NativeType("LLVMOrcLazyCallThroughManagerRef") long LCTM) {
        $.OrcDisposeLazyCallThroughManager(LCTM);
    }

    // --- [ LLVMOrcCreateDumpObjects ] ---

    /** {@code LLVMOrcDumpObjectsRef LLVMOrcCreateDumpObjects(char const * DumpDir, char const * IdentifierOverride)} */
    public static @NativeType("LLVMOrcDumpObjectsRef") long LLVMOrcCreateDumpObjects(@NativeType("char const *") ByteBuffer DumpDir, @NativeType("char const *") ByteBuffer IdentifierOverride) {
        if (CHECKS) {
            checkNT1(DumpDir);
            checkNT1(IdentifierOverride);
        }
        return $.OrcCreateDumpObjects(memAddress(DumpDir), memAddress(IdentifierOverride));
    }

    /** {@code LLVMOrcDumpObjectsRef LLVMOrcCreateDumpObjects(char const * DumpDir, char const * IdentifierOverride)} */
    public static @NativeType("LLVMOrcDumpObjectsRef") long LLVMOrcCreateDumpObjects(@NativeType("char const *") CharSequence DumpDir, @NativeType("char const *") CharSequence IdentifierOverride) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(DumpDir, true);
            var DumpDirEncoded = stack.getPointerAddress();
            stack.nUTF8(IdentifierOverride, true);
            var IdentifierOverrideEncoded = stack.getPointerAddress();
            return $.OrcCreateDumpObjects(DumpDirEncoded, IdentifierOverrideEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcDisposeDumpObjects ] ---

    /** {@code void LLVMOrcDisposeDumpObjects(LLVMOrcDumpObjectsRef DumpObjects)} */
    public static void LLVMOrcDisposeDumpObjects(@NativeType("LLVMOrcDumpObjectsRef") long DumpObjects) {
        $.OrcDisposeDumpObjects(DumpObjects);
    }

    // --- [ LLVMOrcDumpObjects_CallOperator ] ---

    /** {@code LLVMErrorRef LLVMOrcDumpObjects_CallOperator(LLVMOrcDumpObjectsRef DumpObjects, LLVMMemoryBufferRef * ObjBuffer)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcDumpObjects_CallOperator(@NativeType("LLVMOrcDumpObjectsRef") long DumpObjects, @NativeType("LLVMMemoryBufferRef *") PointerBuffer ObjBuffer) {
        if (CHECKS) {
            check(ObjBuffer, 1);
        }
        return $.OrcDumpObjects_CallOperator(DumpObjects, memAddress(ObjBuffer));
    }

}