/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val LLVMOrc = "LLVMOrc".nativeClass(
    Module.LLVM,
    prefixConstant = "LLVM",
    prefixMethod = "LLVM",
    binding = LLVM_BINDING_DELEGATE
) {
    LLVMJITSymbolGenericFlags.values(
        "JITSymbolGenericFlagsNone".."0",
        "JITSymbolGenericFlagsExported".."1 << 0",
        "JITSymbolGenericFlagsWeak".."1 << 1",
        "JITSymbolGenericFlagsCallable".."1 << 2",
        "JITSymbolGenericFlagsMaterializationSideEffectsOnly".."1 << 3"
    )

    LLVMOrcLookupKind.values(
        "OrcLookupKindStatic".."0",
        "OrcLookupKindDLSym"
    )

    LLVMOrcJITDylibLookupFlags.values(
        "OrcJITDylibLookupFlagsMatchExportedSymbolsOnly".."0",
        "OrcJITDylibLookupFlagsMatchAllSymbols"
    )

    LLVMOrcSymbolLookupFlags.values(
        "OrcSymbolLookupFlagsRequiredSymbol".."0",
        "OrcSymbolLookupFlagsWeaklyReferencedSymbol"
    )

    void(
        "OrcExecutionSessionSetErrorReporter",

        LLVMOrcExecutionSessionRef("ES"),
        LLVMOrcErrorReporterFunction("ReportError"),
        opaque_p("Ctx")
    )

    LLVMOrcSymbolStringPoolRef(
        "OrcExecutionSessionGetSymbolStringPool",

        LLVMOrcExecutionSessionRef("ES")
    )

    void(
        "OrcSymbolStringPoolClearDeadEntries",

        LLVMOrcSymbolStringPoolRef("SSP")
    )

    LLVMOrcSymbolStringPoolEntryRef(
        "OrcExecutionSessionIntern",

        LLVMOrcExecutionSessionRef("ES"),
        charUTF8.const.p("Name")
    )

    void(
        "OrcRetainSymbolStringPoolEntry",

        LLVMOrcSymbolStringPoolEntryRef("S")
    )

    void(
        "OrcExecutionSessionLookup",

        LLVMOrcExecutionSessionRef("ES"),
        LLVMOrcLookupKind("K"),
        nullable..LLVMOrcCJITDylibSearchOrder("SearchOrder"),
        AutoSize("SearchOrder")..size_t("SearchOrderSize"),
        nullable..LLVMOrcCLookupSet("Symbols"),
        AutoSize("Symbols")..size_t("SymbolsSize"),
        LLVMOrcExecutionSessionLookupHandleResultFunction("HandleResult"),
        nullable..opaque_p("Ctx")
    )

    void(
        "OrcReleaseSymbolStringPoolEntry",

        LLVMOrcSymbolStringPoolEntryRef("S")
    )

    charUTF8.const.p(
        "OrcSymbolStringPoolEntryStr",

        LLVMOrcSymbolStringPoolEntryRef("S")
    )

    void(
        "OrcReleaseResourceTracker",

        LLVMOrcResourceTrackerRef("RT")
    )

    void(
        "OrcResourceTrackerTransferTo",

        LLVMOrcResourceTrackerRef("SrcRT"),
        LLVMOrcResourceTrackerRef("DstRT")
    )

    LLVMErrorRef(
        "OrcResourceTrackerRemove",

        LLVMOrcResourceTrackerRef("RT")
    )

    void(
        "OrcDisposeDefinitionGenerator",

        LLVMOrcDefinitionGeneratorRef("DG")
    )

    void(
        "OrcDisposeMaterializationUnit",

        LLVMOrcMaterializationUnitRef("MU")
    )

    LLVMOrcMaterializationUnitRef(
        "OrcCreateCustomMaterializationUnit",

        charUTF8.const.p("Name"),
        opaque_p("Ctx"),
        LLVMOrcCSymbolFlagsMapPairs("Syms"),
        AutoSize("Syms")..size_t("NumSyms"),
        nullable..LLVMOrcSymbolStringPoolEntryRef("InitSym"),
        LLVMOrcMaterializationUnitMaterializeFunction("Materialize"),
        LLVMOrcMaterializationUnitDiscardFunction("Discard"),
        LLVMOrcMaterializationUnitDestroyFunction("Destroy")
    )

    LLVMOrcMaterializationUnitRef(
        "OrcAbsoluteSymbols",

        LLVMOrcCSymbolMapPairs("Syms"),
        AutoSize("Syms")..size_t("NumPairs")
    )

    LLVMOrcMaterializationUnitRef(
        "OrcLazyReexports",

        LLVMOrcLazyCallThroughManagerRef("LCTM"),
        LLVMOrcIndirectStubsManagerRef("ISM"),
        LLVMOrcJITDylibRef("SourceRef"),
        LLVMOrcCSymbolAliasMapPairs("CallableAliases"),
        AutoSize("CallableAliases")..size_t("NumPairs")
    )

    void(
        "OrcDisposeMaterializationResponsibility",

        LLVMOrcMaterializationResponsibilityRef("MR")
    )

    LLVMOrcJITDylibRef(
        "OrcMaterializationResponsibilityGetTargetDylib",

        LLVMOrcMaterializationResponsibilityRef("MR")
    )

    LLVMOrcExecutionSessionRef(
        "OrcMaterializationResponsibilityGetExecutionSession",

        LLVMOrcMaterializationResponsibilityRef("MR")
    )

    LLVMOrcCSymbolFlagsMapPairs(
        "OrcMaterializationResponsibilityGetSymbols",

        LLVMOrcMaterializationResponsibilityRef("MR"),
        AutoSizeResult..Check(1)..size_t.p("NumPairs")
    )

    void(
        "OrcDisposeCSymbolFlagsMap",

        LLVMOrcCSymbolFlagsMapPairs("Pairs")
    )

    LLVMOrcSymbolStringPoolEntryRef(
        "OrcMaterializationResponsibilityGetInitializerSymbol",

        LLVMOrcMaterializationResponsibilityRef("MR")
    )

    LLVMOrcSymbolStringPoolEntryRef.p(
        "OrcMaterializationResponsibilityGetRequestedSymbols",

        LLVMOrcMaterializationResponsibilityRef("MR"),
        AutoSizeResult..Check(1)..size_t.p("NumSymbols")
    )

    void(
        "OrcDisposeSymbols",

        Unsafe..LLVMOrcSymbolStringPoolEntryRef.p("Symbols")
    )

    LLVMErrorRef(
        "OrcMaterializationResponsibilityNotifyResolved",

        LLVMOrcMaterializationResponsibilityRef("MR"),
        LLVMOrcCSymbolMapPairs("Symbols"),
        AutoSize("Symbols")..size_t("NumPairs")
    )

    LLVMErrorRef(
        "OrcMaterializationResponsibilityNotifyEmitted",

        LLVMOrcMaterializationResponsibilityRef("MR"),
        LLVMOrcCSymbolDependenceGroup.p("SymbolDepGroups"),
        AutoSize("SymbolDepGroups")..size_t("NumSymbolDepGroups")
    )

    LLVMErrorRef(
        "OrcMaterializationResponsibilityDefineMaterializing",

        LLVMOrcMaterializationResponsibilityRef("MR"),
        LLVMOrcCSymbolFlagsMapPairs("Pairs"),
        AutoSize("Pairs")..size_t("NumPairs")
    )

    void(
        "OrcMaterializationResponsibilityFailMaterialization",

        LLVMOrcMaterializationResponsibilityRef("MR")
    )

    LLVMErrorRef(
        "OrcMaterializationResponsibilityReplace",

        LLVMOrcMaterializationResponsibilityRef("MR"),
        LLVMOrcMaterializationUnitRef("MU")
    )

    LLVMErrorRef(
        "OrcMaterializationResponsibilityDelegate",

        LLVMOrcMaterializationResponsibilityRef("MR"),
        LLVMOrcSymbolStringPoolEntryRef.p("Symbols"),
        AutoSize("Symbols")..size_t("NumSymbols"),
        Check(1)..LLVMOrcMaterializationResponsibilityRef.p("Result")
    )

    DeprecatedFunction..void(
        "OrcMaterializationResponsibilityAddDependencies",

        LLVMOrcMaterializationResponsibilityRef("MR"),
        LLVMOrcSymbolStringPoolEntryRef("Name"),
        LLVMOrcCDependenceMapPairs("Dependencies"),
        AutoSize("Dependencies")..size_t("NumPairs")
    )

    DeprecatedFunction..void(
        "OrcMaterializationResponsibilityAddDependenciesForAll",

        LLVMOrcMaterializationResponsibilityRef("MR"),
        LLVMOrcCDependenceMapPairs("Dependencies"),
        AutoSize("Dependencies")..size_t("NumPairs")
    )

    LLVMOrcJITDylibRef(
        "OrcExecutionSessionCreateBareJITDylib",

        LLVMOrcExecutionSessionRef("ES"),
        charUTF8.const.p("Name")
    )

    LLVMErrorRef(
        "OrcExecutionSessionCreateJITDylib",

        LLVMOrcExecutionSessionRef("ES"),
        Check(1)..LLVMOrcJITDylibRef.p("Result"),
        charUTF8.const.p("Name")
    )

    LLVMOrcJITDylibRef(
        "OrcExecutionSessionGetJITDylibByName",

        LLVMOrcExecutionSessionRef("ES"),
        charUTF8.const.p("Name")
    )

    LLVMOrcResourceTrackerRef(
        "OrcJITDylibCreateResourceTracker",

        LLVMOrcJITDylibRef("JD")
    )

    LLVMOrcResourceTrackerRef(
        "OrcJITDylibGetDefaultResourceTracker",

        LLVMOrcJITDylibRef("JD")
    )

    LLVMErrorRef(
        "OrcJITDylibDefine",

        LLVMOrcJITDylibRef("JD"),
        LLVMOrcMaterializationUnitRef("MU")
    )

    LLVMErrorRef(
        "OrcJITDylibClear",

        LLVMOrcJITDylibRef("JD")
    )

    void(
        "OrcJITDylibAddGenerator",

        LLVMOrcJITDylibRef("JD"),
        LLVMOrcDefinitionGeneratorRef("DG")
    )

    LLVMOrcDefinitionGeneratorRef(
        "OrcCreateCustomCAPIDefinitionGenerator",

        LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction("F"),
        nullable..opaque_p("Ctx"),
        nullable..LLVMOrcDisposeCAPIDefinitionGeneratorFunction("Dispose")
    )

    void(
        "OrcLookupStateContinueLookup",

        LLVMOrcLookupStateRef("S"),
        LLVMErrorRef("Err")
    )

    LLVMErrorRef(
        "OrcCreateDynamicLibrarySearchGeneratorForProcess",

        Check(1)..LLVMOrcDefinitionGeneratorRef.p("Result"),
        char("GlobalPrefx"),
        nullable..LLVMOrcSymbolPredicate("Filter"),
        nullable..opaque_p("FilterCtx")
    )

    LLVMErrorRef(
        "OrcCreateDynamicLibrarySearchGeneratorForPath",

        Check(1)..LLVMOrcDefinitionGeneratorRef.p("Result"),
        charUTF8.const.p("FileName"),
        char("GlobalPrefix"),
        nullable..LLVMOrcSymbolPredicate("Filter"),
        nullable..opaque_p("FilterCtx")
    )

    LLVMErrorRef(
        "OrcCreateStaticLibrarySearchGeneratorForPath",

        Check(1)..LLVMOrcDefinitionGeneratorRef.p("Result"),
        LLVMOrcObjectLayerRef("ObjLayer"),
        charUTF8.const.p("FileName")
    )

    LLVMOrcThreadSafeContextRef(
        "OrcCreateNewThreadSafeContext",

        void()
    )

    LLVMOrcThreadSafeContextRef(
        "OrcCreateNewThreadSafeContextFromLLVMContext",

        LLVMContextRef("Ctx")
    )

    void(
        "OrcDisposeThreadSafeContext",

        LLVMOrcThreadSafeContextRef("TSCtx")
    )

    LLVMOrcThreadSafeModuleRef(
        "OrcCreateNewThreadSafeModule",

        LLVMModuleRef("M"),
        LLVMOrcThreadSafeContextRef("TSCtx")
    )

    void(
        "OrcDisposeThreadSafeModule",

        LLVMOrcThreadSafeModuleRef("TSM")
    )

    LLVMErrorRef(
        "OrcThreadSafeModuleWithModuleDo",

        LLVMOrcThreadSafeModuleRef("TSM"),
        LLVMOrcGenericIRModuleOperationFunction("F"),
        opaque_p("Ctx")
    )

    LLVMErrorRef(
        "OrcJITTargetMachineBuilderDetectHost",

        Check(1)..LLVMOrcJITTargetMachineBuilderRef.p("Result")
    )

    LLVMOrcJITTargetMachineBuilderRef(
        "OrcJITTargetMachineBuilderCreateFromTargetMachine",

        LLVMTargetMachineRef("TM")
    )

    void(
        "OrcDisposeJITTargetMachineBuilder",

        LLVMOrcJITTargetMachineBuilderRef("JTMB")
    )

    charUTF8.p(
        "OrcJITTargetMachineBuilderGetTargetTriple",

        LLVMOrcJITTargetMachineBuilderRef("JTMB")
    )

    void(
        "OrcJITTargetMachineBuilderSetTargetTriple",

        LLVMOrcJITTargetMachineBuilderRef("JTMB"),
        charUTF8.const.p("TargetTriple")
    )

    LLVMErrorRef(
        "OrcObjectLayerAddObjectFile",

        LLVMOrcObjectLayerRef("ObjLayer"),
        LLVMOrcJITDylibRef("JD"),
        LLVMMemoryBufferRef("ObjBuffer")
    )

    LLVMErrorRef(
        "OrcObjectLayerAddObjectFileWithRT",

        LLVMOrcObjectLayerRef("ObjLayer"),
        LLVMOrcResourceTrackerRef("RT"),
        LLVMMemoryBufferRef("ObjBuffer")
    )

    void(
        "OrcObjectLayerEmit",

        LLVMOrcObjectLayerRef("ObjLayer"),
        LLVMOrcMaterializationResponsibilityRef("R"),
        LLVMMemoryBufferRef("ObjBuffer")
    )

    void(
        "OrcDisposeObjectLayer",

        LLVMOrcObjectLayerRef("ObjLayer")
    )

    void(
        "OrcIRTransformLayerEmit",

        LLVMOrcIRTransformLayerRef("IRTransformLayer"),
        LLVMOrcMaterializationResponsibilityRef("MR"),
        LLVMOrcThreadSafeModuleRef("TSM")
    )

    void(
        "OrcIRTransformLayerSetTransform",

        LLVMOrcIRTransformLayerRef("IRTransformLayer"),
        LLVMOrcIRTransformLayerTransformFunction("TransformFunction"),
        opaque_p("Ctx")
    )

    void(
        "OrcObjectTransformLayerSetTransform",

        LLVMOrcObjectTransformLayerRef("ObjTransformLayer"),
        LLVMOrcObjectTransformLayerTransformFunction("TransformFunction"),
        opaque_p("Ctx")
    )

    LLVMOrcIndirectStubsManagerRef(
        "OrcCreateLocalIndirectStubsManager",

        charUTF8.const.p("TargetTriple")
    )

    void(
        "OrcDisposeIndirectStubsManager",

        LLVMOrcIndirectStubsManagerRef("ISM")
    )

    LLVMErrorRef(
        "OrcCreateLocalLazyCallThroughManager",

        charUTF8.const.p("TargetTriple"),
        LLVMOrcExecutionSessionRef("ES"),
        LLVMOrcJITTargetAddress("ErrorHandlerAddr"),
        Check(1)..LLVMOrcLazyCallThroughManagerRef.p("LCTM")
    )

    void(
        "OrcDisposeLazyCallThroughManager",

        LLVMOrcLazyCallThroughManagerRef("LCTM")
    )

    LLVMOrcDumpObjectsRef(
        "OrcCreateDumpObjects",

        charUTF8.const.p("DumpDir"),
        charUTF8.const.p("IdentifierOverride")
    )

    void(
        "OrcDisposeDumpObjects",

        LLVMOrcDumpObjectsRef("DumpObjects")
    )

    LLVMErrorRef(
        "OrcDumpObjects_CallOperator",

        LLVMOrcDumpObjectsRef("DumpObjects"),
        Check(1)..LLVMMemoryBufferRef.p("ObjBuffer")
    )
}
