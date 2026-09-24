/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val ClangIndex = "ClangIndex".nativeClass(
    Module.LLVM,
    prefixConstant = "CX",
    prefixMethod = "clang_",
    binding = CLANG_BINDING
) {
    nativeImport("clang-c/Index.h")

    ints(
        "CINDEX_VERSION_MAJOR".."0",
        "CINDEX_VERSION_MINOR".."64",
        "CINDEX_VERSION".."CINDEX_VERSION_MAJOR*10000 + CINDEX_VERSION_MINOR"
    ).noPrefix()

    strings(
        "CINDEX_VERSION_STRING".."0.64"
    ).noPrefix()

    CXErrorCode.values(
        "Error_Success".."0",
        "Error_Failure",
        "Error_Crashed",
        "Error_InvalidArguments",
        "Error_ASTReadError"
    )

    CXAvailabilityKind.values(
        "Availability_Available".."0",
        "Availability_Deprecated",
        "Availability_NotAvailable",
        "Availability_NotAccessible"
    )

    "enum CXCursor_ExceptionSpecificationKind".enum(
        "Cursor_ExceptionSpecificationKind_None".."0",
        "Cursor_ExceptionSpecificationKind_DynamicNone",
        "Cursor_ExceptionSpecificationKind_Dynamic",
        "Cursor_ExceptionSpecificationKind_MSAny",
        "Cursor_ExceptionSpecificationKind_BasicNoexcept",
        "Cursor_ExceptionSpecificationKind_ComputedNoexcept",
        "Cursor_ExceptionSpecificationKind_Unevaluated",
        "Cursor_ExceptionSpecificationKind_Uninstantiated",
        "Cursor_ExceptionSpecificationKind_Unparsed",
        "Cursor_ExceptionSpecificationKind_NoThrow"
    )

    "CXChoice".enum(
        "Choice_Default".."0",
        "Choice_Enabled",
        "Choice_Disabled"
    )

    "CXGlobalOptFlags".enum(
        "GlobalOpt_None".."0x0",
        "GlobalOpt_ThreadBackgroundPriorityForIndexing".."0x1",
        "GlobalOpt_ThreadBackgroundPriorityForEditing".."0x2",
        "GlobalOpt_ThreadBackgroundPriorityForAll".."CXGlobalOpt_ThreadBackgroundPriorityForIndexing | CXGlobalOpt_ThreadBackgroundPriorityForEditing"
    )

    CXDiagnosticSeverity.values(
        "Diagnostic_Ignored".."0",
        "Diagnostic_Note",
        "Diagnostic_Warning",
        "Diagnostic_Error",
        "Diagnostic_Fatal"
    )

    CXLoadDiag_Error.values(
        "LoadDiag_None".."0",
        "LoadDiag_Unknown",
        "LoadDiag_CannotLoad",
        "LoadDiag_InvalidFile"
    )

    "enum CXDiagnosticDisplayOptions".enum(
        "Diagnostic_DisplaySourceLocation".."0x01",
        "Diagnostic_DisplayColumn".."0x02",
        "Diagnostic_DisplaySourceRanges".."0x04",
        "Diagnostic_DisplayOption".."0x08",
        "Diagnostic_DisplayCategoryId".."0x10",
        "Diagnostic_DisplayCategoryName".."0x20"
    )

    "enum CXTranslationUnit_Flags".enum(
        "TranslationUnit_None".."0x0",
        "TranslationUnit_DetailedPreprocessingRecord".."0x01",
        "TranslationUnit_Incomplete".."0x02",
        "TranslationUnit_PrecompiledPreamble".."0x04",
        "TranslationUnit_CacheCompletionResults".."0x08",
        "TranslationUnit_ForSerialization".."0x10",
        "TranslationUnit_CXXChainedPCH".."0x20",
        "TranslationUnit_SkipFunctionBodies".."0x40",
        "TranslationUnit_IncludeBriefCommentsInCodeCompletion".."0x80",
        "TranslationUnit_CreatePreambleOnFirstParse".."0x100",
        "TranslationUnit_KeepGoing".."0x200",
        "TranslationUnit_SingleFileParse".."0x400",
        "TranslationUnit_LimitSkipFunctionBodiesToPreamble".."0x800",
        "TranslationUnit_IncludeAttributedTypes".."0x1000",
        "TranslationUnit_VisitImplicitAttributes".."0x2000",
        "TranslationUnit_IgnoreNonErrorsFromIncludedFiles".."0x4000",
        "TranslationUnit_RetainExcludedConditionalBlocks".."0x8000"
    )

    "enum CXSaveTranslationUnit_Flags".enum(
        "SaveTranslationUnit_None".."0x0"
    )

    "enum CXSaveError".enum(
        "SaveError_None".."0",
        "SaveError_Unknown",
        "SaveError_TranslationErrors",
        "SaveError_InvalidTU"
    )

    "enum CXReparse_Flags".enum(
        "Reparse_None".."0x0"
    )

    CXTUResourceUsageKind.values(
        "TUResourceUsage_AST".."1",
        "TUResourceUsage_Identifiers",
        "TUResourceUsage_Selectors",
        "TUResourceUsage_GlobalCompletionResults",
        "TUResourceUsage_SourceManagerContentCache",
        "TUResourceUsage_AST_SideTables",
        "TUResourceUsage_SourceManager_Membuffer_Malloc",
        "TUResourceUsage_SourceManager_Membuffer_MMap",
        "TUResourceUsage_ExternalASTSource_Membuffer_Malloc",
        "TUResourceUsage_ExternalASTSource_Membuffer_MMap",
        "TUResourceUsage_Preprocessor",
        "TUResourceUsage_PreprocessingRecord",
        "TUResourceUsage_SourceManager_DataStructures",
        "TUResourceUsage_Preprocessor_HeaderSearch",
        "TUResourceUsage_MEMORY_IN_BYTES_BEGIN".."CXTUResourceUsage_AST",
        "TUResourceUsage_MEMORY_IN_BYTES_END".."CXTUResourceUsage_Preprocessor_HeaderSearch",
        "TUResourceUsage_First".."CXTUResourceUsage_AST",
        "TUResourceUsage_Last".."CXTUResourceUsage_Preprocessor_HeaderSearch"
    )

    CXCursorKind.values(
        "Cursor_UnexposedDecl".."1",
        "Cursor_StructDecl",
        "Cursor_UnionDecl",
        "Cursor_ClassDecl",
        "Cursor_EnumDecl",
        "Cursor_FieldDecl",
        "Cursor_EnumConstantDecl",
        "Cursor_FunctionDecl",
        "Cursor_VarDecl",
        "Cursor_ParmDecl",
        "Cursor_ObjCInterfaceDecl",
        "Cursor_ObjCCategoryDecl",
        "Cursor_ObjCProtocolDecl",
        "Cursor_ObjCPropertyDecl",
        "Cursor_ObjCIvarDecl",
        "Cursor_ObjCInstanceMethodDecl",
        "Cursor_ObjCClassMethodDecl",
        "Cursor_ObjCImplementationDecl",
        "Cursor_ObjCCategoryImplDecl",
        "Cursor_TypedefDecl",
        "Cursor_CXXMethod",
        "Cursor_Namespace",
        "Cursor_LinkageSpec",
        "Cursor_Constructor",
        "Cursor_Destructor",
        "Cursor_ConversionFunction",
        "Cursor_TemplateTypeParameter",
        "Cursor_NonTypeTemplateParameter",
        "Cursor_TemplateTemplateParameter",
        "Cursor_FunctionTemplate",
        "Cursor_ClassTemplate",
        "Cursor_ClassTemplatePartialSpecialization",
        "Cursor_NamespaceAlias",
        "Cursor_UsingDirective",
        "Cursor_UsingDeclaration",
        "Cursor_TypeAliasDecl",
        "Cursor_ObjCSynthesizeDecl",
        "Cursor_ObjCDynamicDecl",
        "Cursor_CXXAccessSpecifier",
        "Cursor_FirstDecl".."CXCursor_UnexposedDecl",
        "Cursor_LastDecl".."CXCursor_CXXAccessSpecifier",
        "Cursor_FirstRef".."40",
        "Cursor_ObjCSuperClassRef".."40",
        "Cursor_ObjCProtocolRef",
        "Cursor_ObjCClassRef",
        "Cursor_TypeRef",
        "Cursor_CXXBaseSpecifier",
        "Cursor_TemplateRef",
        "Cursor_NamespaceRef",
        "Cursor_MemberRef",
        "Cursor_LabelRef",
        "Cursor_OverloadedDeclRef",
        "Cursor_VariableRef",
        "Cursor_LastRef".."CXCursor_VariableRef",
        "Cursor_FirstInvalid".."70",
        "Cursor_InvalidFile".."70",
        "Cursor_NoDeclFound",
        "Cursor_NotImplemented",
        "Cursor_InvalidCode",
        "Cursor_LastInvalid".."CXCursor_InvalidCode",
        "Cursor_FirstExpr".."100",
        "Cursor_UnexposedExpr".."100",
        "Cursor_DeclRefExpr",
        "Cursor_MemberRefExpr",
        "Cursor_CallExpr",
        "Cursor_ObjCMessageExpr",
        "Cursor_BlockExpr",
        "Cursor_IntegerLiteral",
        "Cursor_FloatingLiteral",
        "Cursor_ImaginaryLiteral",
        "Cursor_StringLiteral",
        "Cursor_CharacterLiteral",
        "Cursor_ParenExpr",
        "Cursor_UnaryOperator",
        "Cursor_ArraySubscriptExpr",
        "Cursor_BinaryOperator",
        "Cursor_CompoundAssignOperator",
        "Cursor_ConditionalOperator",
        "Cursor_CStyleCastExpr",
        "Cursor_CompoundLiteralExpr",
        "Cursor_InitListExpr",
        "Cursor_AddrLabelExpr",
        "Cursor_StmtExpr",
        "Cursor_GenericSelectionExpr",
        "Cursor_GNUNullExpr",
        "Cursor_CXXStaticCastExpr",
        "Cursor_CXXDynamicCastExpr",
        "Cursor_CXXReinterpretCastExpr",
        "Cursor_CXXConstCastExpr",
        "Cursor_CXXFunctionalCastExpr",
        "Cursor_CXXTypeidExpr",
        "Cursor_CXXBoolLiteralExpr",
        "Cursor_CXXNullPtrLiteralExpr",
        "Cursor_CXXThisExpr",
        "Cursor_CXXThrowExpr",
        "Cursor_CXXNewExpr",
        "Cursor_CXXDeleteExpr",
        "Cursor_UnaryExpr",
        "Cursor_ObjCStringLiteral",
        "Cursor_ObjCEncodeExpr",
        "Cursor_ObjCSelectorExpr",
        "Cursor_ObjCProtocolExpr",
        "Cursor_ObjCBridgedCastExpr",
        "Cursor_PackExpansionExpr",
        "Cursor_SizeOfPackExpr",
        "Cursor_LambdaExpr",
        "Cursor_ObjCBoolLiteralExpr",
        "Cursor_ObjCSelfExpr",
        "Cursor_ArraySectionExpr",
        "Cursor_ObjCAvailabilityCheckExpr",
        "Cursor_FixedPointLiteral",
        "Cursor_OMPArrayShapingExpr",
        "Cursor_OMPIteratorExpr",
        "Cursor_CXXAddrspaceCastExpr",
        "Cursor_ConceptSpecializationExpr",
        "Cursor_RequiresExpr",
        "Cursor_CXXParenListInitExpr",
        "Cursor_PackIndexingExpr",
        "Cursor_LastExpr".."CXCursor_PackIndexingExpr",
        "Cursor_FirstStmt".."200",
        "Cursor_UnexposedStmt".."200",
        "Cursor_LabelStmt",
        "Cursor_CompoundStmt",
        "Cursor_CaseStmt",
        "Cursor_DefaultStmt",
        "Cursor_IfStmt",
        "Cursor_SwitchStmt",
        "Cursor_WhileStmt",
        "Cursor_DoStmt",
        "Cursor_ForStmt",
        "Cursor_GotoStmt",
        "Cursor_IndirectGotoStmt",
        "Cursor_ContinueStmt",
        "Cursor_BreakStmt",
        "Cursor_ReturnStmt",
        "Cursor_GCCAsmStmt",
        "Cursor_AsmStmt".."CXCursor_GCCAsmStmt",
        "Cursor_ObjCAtTryStmt".."216",
        "Cursor_ObjCAtCatchStmt",
        "Cursor_ObjCAtFinallyStmt",
        "Cursor_ObjCAtThrowStmt",
        "Cursor_ObjCAtSynchronizedStmt",
        "Cursor_ObjCAutoreleasePoolStmt",
        "Cursor_ObjCForCollectionStmt",
        "Cursor_CXXCatchStmt",
        "Cursor_CXXTryStmt",
        "Cursor_CXXForRangeStmt",
        "Cursor_SEHTryStmt",
        "Cursor_SEHExceptStmt",
        "Cursor_SEHFinallyStmt",
        "Cursor_MSAsmStmt",
        "Cursor_NullStmt",
        "Cursor_DeclStmt",
        "Cursor_OMPParallelDirective",
        "Cursor_OMPSimdDirective",
        "Cursor_OMPForDirective",
        "Cursor_OMPSectionsDirective",
        "Cursor_OMPSectionDirective",
        "Cursor_OMPSingleDirective",
        "Cursor_OMPParallelForDirective",
        "Cursor_OMPParallelSectionsDirective",
        "Cursor_OMPTaskDirective",
        "Cursor_OMPMasterDirective",
        "Cursor_OMPCriticalDirective",
        "Cursor_OMPTaskyieldDirective",
        "Cursor_OMPBarrierDirective",
        "Cursor_OMPTaskwaitDirective",
        "Cursor_OMPFlushDirective",
        "Cursor_SEHLeaveStmt",
        "Cursor_OMPOrderedDirective",
        "Cursor_OMPAtomicDirective",
        "Cursor_OMPForSimdDirective",
        "Cursor_OMPParallelForSimdDirective",
        "Cursor_OMPTargetDirective",
        "Cursor_OMPTeamsDirective",
        "Cursor_OMPTaskgroupDirective",
        "Cursor_OMPCancellationPointDirective",
        "Cursor_OMPCancelDirective",
        "Cursor_OMPTargetDataDirective",
        "Cursor_OMPTaskLoopDirective",
        "Cursor_OMPTaskLoopSimdDirective",
        "Cursor_OMPDistributeDirective",
        "Cursor_OMPTargetEnterDataDirective",
        "Cursor_OMPTargetExitDataDirective",
        "Cursor_OMPTargetParallelDirective",
        "Cursor_OMPTargetParallelForDirective",
        "Cursor_OMPTargetUpdateDirective",
        "Cursor_OMPDistributeParallelForDirective",
        "Cursor_OMPDistributeParallelForSimdDirective",
        "Cursor_OMPDistributeSimdDirective",
        "Cursor_OMPTargetParallelForSimdDirective",
        "Cursor_OMPTargetSimdDirective",
        "Cursor_OMPTeamsDistributeDirective",
        "Cursor_OMPTeamsDistributeSimdDirective",
        "Cursor_OMPTeamsDistributeParallelForSimdDirective",
        "Cursor_OMPTeamsDistributeParallelForDirective",
        "Cursor_OMPTargetTeamsDirective",
        "Cursor_OMPTargetTeamsDistributeDirective",
        "Cursor_OMPTargetTeamsDistributeParallelForDirective",
        "Cursor_OMPTargetTeamsDistributeParallelForSimdDirective",
        "Cursor_OMPTargetTeamsDistributeSimdDirective",
        "Cursor_BuiltinBitCastExpr",
        "Cursor_OMPMasterTaskLoopDirective",
        "Cursor_OMPParallelMasterTaskLoopDirective",
        "Cursor_OMPMasterTaskLoopSimdDirective",
        "Cursor_OMPParallelMasterTaskLoopSimdDirective",
        "Cursor_OMPParallelMasterDirective",
        "Cursor_OMPDepobjDirective",
        "Cursor_OMPScanDirective",
        "Cursor_OMPTileDirective",
        "Cursor_OMPCanonicalLoop",
        "Cursor_OMPInteropDirective",
        "Cursor_OMPDispatchDirective",
        "Cursor_OMPMaskedDirective",
        "Cursor_OMPUnrollDirective",
        "Cursor_OMPMetaDirective",
        "Cursor_OMPGenericLoopDirective",
        "Cursor_OMPTeamsGenericLoopDirective",
        "Cursor_OMPTargetTeamsGenericLoopDirective",
        "Cursor_OMPParallelGenericLoopDirective",
        "Cursor_OMPTargetParallelGenericLoopDirective",
        "Cursor_OMPParallelMaskedDirective",
        "Cursor_OMPMaskedTaskLoopDirective",
        "Cursor_OMPMaskedTaskLoopSimdDirective",
        "Cursor_OMPParallelMaskedTaskLoopDirective",
        "Cursor_OMPParallelMaskedTaskLoopSimdDirective",
        "Cursor_OMPErrorDirective",
        "Cursor_OMPScopeDirective",
        "Cursor_OMPReverseDirective",
        "Cursor_OMPInterchangeDirective",
        "Cursor_OMPAssumeDirective",
        "Cursor_OMPStripeDirective",
        "Cursor_OMPFuseDirective",
        "Cursor_OpenACCComputeConstruct".."320",
        "Cursor_OpenACCLoopConstruct",
        "Cursor_OpenACCCombinedConstruct",
        "Cursor_OpenACCDataConstruct",
        "Cursor_OpenACCEnterDataConstruct",
        "Cursor_OpenACCExitDataConstruct",
        "Cursor_OpenACCHostDataConstruct",
        "Cursor_OpenACCWaitConstruct",
        "Cursor_OpenACCInitConstruct",
        "Cursor_OpenACCShutdownConstruct",
        "Cursor_OpenACCSetConstruct",
        "Cursor_OpenACCUpdateConstruct",
        "Cursor_OpenACCAtomicConstruct",
        "Cursor_OpenACCCacheConstruct",
        "Cursor_LastStmt".."CXCursor_OpenACCCacheConstruct",
        "Cursor_TranslationUnit".."350",
        "Cursor_FirstAttr".."400",
        "Cursor_UnexposedAttr".."400",
        "Cursor_IBActionAttr",
        "Cursor_IBOutletAttr",
        "Cursor_IBOutletCollectionAttr",
        "Cursor_CXXFinalAttr",
        "Cursor_CXXOverrideAttr",
        "Cursor_AnnotateAttr",
        "Cursor_AsmLabelAttr",
        "Cursor_PackedAttr",
        "Cursor_PureAttr",
        "Cursor_ConstAttr",
        "Cursor_NoDuplicateAttr",
        "Cursor_CUDAConstantAttr",
        "Cursor_CUDADeviceAttr",
        "Cursor_CUDAGlobalAttr",
        "Cursor_CUDAHostAttr",
        "Cursor_CUDASharedAttr",
        "Cursor_VisibilityAttr",
        "Cursor_DLLExport",
        "Cursor_DLLImport",
        "Cursor_NSReturnsRetained",
        "Cursor_NSReturnsNotRetained",
        "Cursor_NSReturnsAutoreleased",
        "Cursor_NSConsumesSelf",
        "Cursor_NSConsumed",
        "Cursor_ObjCException",
        "Cursor_ObjCNSObject",
        "Cursor_ObjCIndependentClass",
        "Cursor_ObjCPreciseLifetime",
        "Cursor_ObjCReturnsInnerPointer",
        "Cursor_ObjCRequiresSuper",
        "Cursor_ObjCRootClass",
        "Cursor_ObjCSubclassingRestricted",
        "Cursor_ObjCExplicitProtocolImpl",
        "Cursor_ObjCDesignatedInitializer",
        "Cursor_ObjCRuntimeVisible",
        "Cursor_ObjCBoxable",
        "Cursor_FlagEnum",
        "Cursor_ConvergentAttr",
        "Cursor_WarnUnusedAttr",
        "Cursor_WarnUnusedResultAttr",
        "Cursor_AlignedAttr",
        "Cursor_LastAttr".."CXCursor_AlignedAttr",
        "Cursor_PreprocessingDirective".."500",
        "Cursor_MacroDefinition",
        "Cursor_MacroExpansion",
        "Cursor_MacroInstantiation".."CXCursor_MacroExpansion",
        "Cursor_InclusionDirective".."503",
        "Cursor_FirstPreprocessing".."CXCursor_PreprocessingDirective",
        "Cursor_LastPreprocessing".."CXCursor_InclusionDirective",
        "Cursor_ModuleImportDecl".."600",
        "Cursor_TypeAliasTemplateDecl",
        "Cursor_StaticAssert",
        "Cursor_FriendDecl",
        "Cursor_ConceptDecl",
        "Cursor_FirstExtraDecl".."CXCursor_ModuleImportDecl",
        "Cursor_LastExtraDecl".."CXCursor_ConceptDecl",
        "Cursor_OverloadCandidate".."700"
    )

    CXLinkageKind.values(
        "Linkage_Invalid".."0",
        "Linkage_NoLinkage",
        "Linkage_Internal",
        "Linkage_UniqueExternal",
        "Linkage_External"
    )

    CXVisibilityKind.values(
        "Visibility_Invalid".."0",
        "Visibility_Hidden",
        "Visibility_Protected",
        "Visibility_Default"
    )

    CXLanguageKind.values(
        "Language_Invalid".."0",
        "Language_C",
        "Language_ObjC",
        "Language_CPlusPlus"
    )

    CXTLSKind.values(
        "TLS_None".."0",
        "TLS_Dynamic",
        "TLS_Static"
    )

    CXTypeKind.values(
        "Type_Invalid".."0",
        "Type_Unexposed",
        "Type_Void",
        "Type_Bool",
        "Type_Char_U",
        "Type_UChar",
        "Type_Char16",
        "Type_Char32",
        "Type_UShort",
        "Type_UInt",
        "Type_ULong",
        "Type_ULongLong",
        "Type_UInt128",
        "Type_Char_S",
        "Type_SChar",
        "Type_WChar",
        "Type_Short",
        "Type_Int",
        "Type_Long",
        "Type_LongLong",
        "Type_Int128",
        "Type_Float",
        "Type_Double",
        "Type_LongDouble",
        "Type_NullPtr",
        "Type_Overload",
        "Type_Dependent",
        "Type_ObjCId",
        "Type_ObjCClass",
        "Type_ObjCSel",
        "Type_Float128",
        "Type_Half",
        "Type_Float16",
        "Type_ShortAccum",
        "Type_Accum",
        "Type_LongAccum",
        "Type_UShortAccum",
        "Type_UAccum",
        "Type_ULongAccum",
        "Type_BFloat16",
        "Type_Ibm128",
        "Type_FirstBuiltin".."CXType_Void",
        "Type_LastBuiltin".."CXType_Ibm128",
        "Type_Complex".."100",
        "Type_Pointer",
        "Type_BlockPointer",
        "Type_LValueReference",
        "Type_RValueReference",
        "Type_Record",
        "Type_Enum",
        "Type_Typedef",
        "Type_ObjCInterface",
        "Type_ObjCObjectPointer",
        "Type_FunctionNoProto",
        "Type_FunctionProto",
        "Type_ConstantArray",
        "Type_Vector",
        "Type_IncompleteArray",
        "Type_VariableArray",
        "Type_DependentSizedArray",
        "Type_MemberPointer",
        "Type_Auto",
        "Type_Elaborated",
        "Type_Pipe",
        "Type_OCLImage1dRO",
        "Type_OCLImage1dArrayRO",
        "Type_OCLImage1dBufferRO",
        "Type_OCLImage2dRO",
        "Type_OCLImage2dArrayRO",
        "Type_OCLImage2dDepthRO",
        "Type_OCLImage2dArrayDepthRO",
        "Type_OCLImage2dMSAARO",
        "Type_OCLImage2dArrayMSAARO",
        "Type_OCLImage2dMSAADepthRO",
        "Type_OCLImage2dArrayMSAADepthRO",
        "Type_OCLImage3dRO",
        "Type_OCLImage1dWO",
        "Type_OCLImage1dArrayWO",
        "Type_OCLImage1dBufferWO",
        "Type_OCLImage2dWO",
        "Type_OCLImage2dArrayWO",
        "Type_OCLImage2dDepthWO",
        "Type_OCLImage2dArrayDepthWO",
        "Type_OCLImage2dMSAAWO",
        "Type_OCLImage2dArrayMSAAWO",
        "Type_OCLImage2dMSAADepthWO",
        "Type_OCLImage2dArrayMSAADepthWO",
        "Type_OCLImage3dWO",
        "Type_OCLImage1dRW",
        "Type_OCLImage1dArrayRW",
        "Type_OCLImage1dBufferRW",
        "Type_OCLImage2dRW",
        "Type_OCLImage2dArrayRW",
        "Type_OCLImage2dDepthRW",
        "Type_OCLImage2dArrayDepthRW",
        "Type_OCLImage2dMSAARW",
        "Type_OCLImage2dArrayMSAARW",
        "Type_OCLImage2dMSAADepthRW",
        "Type_OCLImage2dArrayMSAADepthRW",
        "Type_OCLImage3dRW",
        "Type_OCLSampler",
        "Type_OCLEvent",
        "Type_OCLQueue",
        "Type_OCLReserveID",
        "Type_ObjCObject",
        "Type_ObjCTypeParam",
        "Type_Attributed",
        "Type_OCLIntelSubgroupAVCMcePayload",
        "Type_OCLIntelSubgroupAVCImePayload",
        "Type_OCLIntelSubgroupAVCRefPayload",
        "Type_OCLIntelSubgroupAVCSicPayload",
        "Type_OCLIntelSubgroupAVCMceResult",
        "Type_OCLIntelSubgroupAVCImeResult",
        "Type_OCLIntelSubgroupAVCRefResult",
        "Type_OCLIntelSubgroupAVCSicResult",

        "Type_OCLIntelSubgroupAVCImeResultSingleReferenceStreamout".."172",
        "Type_OCLIntelSubgroupAVCImeResultDualReferenceStreamout",
        "Type_OCLIntelSubgroupAVCImeSingleReferenceStreamin",
        "Type_OCLIntelSubgroupAVCImeDualReferenceStreamin",

        /* Old aliases for AVC OpenCL extension types. */
        "Type_OCLIntelSubgroupAVCImeResultSingleRefStreamout".."172",
        "Type_OCLIntelSubgroupAVCImeResultDualRefStreamout",
        "Type_OCLIntelSubgroupAVCImeSingleRefStreamin",
        "Type_OCLIntelSubgroupAVCImeDualRefStreamin",

        "Type_ExtVector",
        "Type_Atomic",
        "Type_BTFTagAttributed",
        "Type_HLSLResource",
        "Type_HLSLAttributedResource",
        "Type_HLSLInlineSpirv"
    )

    CXCallingConv.values(
        "CallingConv_Default".."0",
        "CallingConv_C",
        "CallingConv_X86StdCall",
        "CallingConv_X86FastCall",
        "CallingConv_X86ThisCall",
        "CallingConv_X86Pascal",
        "CallingConv_AAPCS",
        "CallingConv_AAPCS_VFP",
        "CallingConv_X86RegCall",
        "CallingConv_IntelOclBicc",
        "CallingConv_Win64",
        "CallingConv_X86_64Win64".."CXCallingConv_Win64",
        "CallingConv_X86_64SysV".."11",
        "CallingConv_X86VectorCall",
        "CallingConv_Swift",
        "CallingConv_PreserveMost",
        "CallingConv_PreserveAll",
        "CallingConv_AArch64VectorCall",
        "CallingConv_SwiftAsync",
        "CallingConv_AArch64SVEPCS",
        "CallingConv_M68kRTD",
        "CallingConv_PreserveNone",
        "CallingConv_RISCVVectorCall",
        "CallingConv_RISCVVLSCall_32",
        "CallingConv_RISCVVLSCall_64",
        "CallingConv_RISCVVLSCall_128",
        "CallingConv_RISCVVLSCall_256",
        "CallingConv_RISCVVLSCall_512",
        "CallingConv_RISCVVLSCall_1024",
        "CallingConv_RISCVVLSCall_2048",
        "CallingConv_RISCVVLSCall_4096",
        "CallingConv_RISCVVLSCall_8192",
        "CallingConv_RISCVVLSCall_16384",
        "CallingConv_RISCVVLSCall_32768",
        "CallingConv_RISCVVLSCall_65536",
        "CallingConv_Invalid".."100",
        "CallingConv_Unexposed".."200"
    )

    CXTemplateArgumentKind.values(
        "TemplateArgumentKind_Null".."0",
        "TemplateArgumentKind_Type",
        "TemplateArgumentKind_Declaration",
        "TemplateArgumentKind_NullPtr",
        "TemplateArgumentKind_Integral",
        "TemplateArgumentKind_Template",
        "TemplateArgumentKind_TemplateExpansion",
        "TemplateArgumentKind_Expression",
        "TemplateArgumentKind_Pack",
        "TemplateArgumentKind_Invalid"
    )

    CXTypeNullabilityKind.values(
        "TypeNullability_NonNull".."0",
        "TypeNullability_Nullable",
        "TypeNullability_Unspecified",
        "TypeNullability_Invalid",
        "TypeNullability_NullableResult"
    )

    CXTypeLayoutError.values(
        "TypeLayoutError_Invalid".."-1",
        "TypeLayoutError_Incomplete".."-2",
        "TypeLayoutError_Dependent".."-3",
        "TypeLayoutError_NotConstantSize".."-4",
        "TypeLayoutError_InvalidFieldName".."-5",
        "TypeLayoutError_Undeduced".."-6"
    )

    CXRefQualifierKind.values(
        "RefQualifier_None".."0",
        "RefQualifier_LValue",
        "RefQualifier_RValue"
    )

    CX_CXXAccessSpecifier.values(
        "_CXXInvalidAccessSpecifier".."0",
        "_CXXPublic",
        "_CXXProtected",
        "_CXXPrivate"
    )

    CX_StorageClass.values(
        "_SC_Invalid".."0",
        "_SC_None",
        "_SC_Extern",
        "_SC_Static",
        "_SC_PrivateExtern",
        "_SC_OpenCLWorkGroupLocal",
        "_SC_Auto",
        "_SC_Register"
    )

    CX_BinaryOperatorKind.values(
        "_BO_Invalid".."0",
        "_BO_PtrMemD",
        "_BO_PtrMemI",
        "_BO_Mul",
        "_BO_Div",
        "_BO_Rem",
        "_BO_Add",
        "_BO_Sub",
        "_BO_Shl",
        "_BO_Shr",
        "_BO_Cmp",
        "_BO_LT",
        "_BO_GT",
        "_BO_LE",
        "_BO_GE",
        "_BO_EQ",
        "_BO_NE",
        "_BO_And",
        "_BO_Xor",
        "_BO_Or",
        "_BO_LAnd",
        "_BO_LOr",
        "_BO_Assign",
        "_BO_MulAssign",
        "_BO_DivAssign",
        "_BO_RemAssign",
        "_BO_AddAssign",
        "_BO_SubAssign",
        "_BO_ShlAssign",
        "_BO_ShrAssign",
        "_BO_AndAssign",
        "_BO_XorAssign",
        "_BO_OrAssign",
        "_BO_Comma",
        "_BO_LAST".."CX_BO_Comma"
    )

    CXChildVisitResult.values(
        "ChildVisit_Break".."0",
        "ChildVisit_Continue",
        "ChildVisit_Recurse"
    )

    CXPrintingPolicyProperty.values(
        "PrintingPolicy_Indentation".."0",
        "PrintingPolicy_SuppressSpecifiers",
        "PrintingPolicy_SuppressTagKeyword",
        "PrintingPolicy_IncludeTagDefinition",
        "PrintingPolicy_SuppressScope",
        "PrintingPolicy_SuppressUnwrittenScope",
        "PrintingPolicy_SuppressInitializers",
        "PrintingPolicy_ConstantArraySizeAsWritten",
        "PrintingPolicy_AnonymousTagLocations",
        "PrintingPolicy_SuppressStrongLifetime",
        "PrintingPolicy_SuppressLifetimeQualifiers",
        "PrintingPolicy_SuppressTemplateArgsInCXXConstructors",
        "PrintingPolicy_Bool",
        "PrintingPolicy_Restrict",
        "PrintingPolicy_Alignof",
        "PrintingPolicy_UnderscoreAlignof",
        "PrintingPolicy_UseVoidForZeroParams",
        "PrintingPolicy_TerseOutput",
        "PrintingPolicy_PolishForDeclaration",
        "PrintingPolicy_Half",
        "PrintingPolicy_MSWChar",
        "PrintingPolicy_IncludeNewlines",
        "PrintingPolicy_MSVCFormatting",
        "PrintingPolicy_ConstantsAsWritten",
        "PrintingPolicy_SuppressImplicitBase",
        "PrintingPolicy_FullyQualifiedName",
        "PrintingPolicy_LastProperty".."CXPrintingPolicy_FullyQualifiedName"
    )

    "CXObjCPropertyAttrKind".enum(
        "ObjCPropertyAttr_noattr".."0x00",
        "ObjCPropertyAttr_readonly".."0x01",
        "ObjCPropertyAttr_getter".."0x02",
        "ObjCPropertyAttr_assign".."0x04",
        "ObjCPropertyAttr_readwrite".."0x08",
        "ObjCPropertyAttr_retain".."0x10",
        "ObjCPropertyAttr_copy".."0x20",
        "ObjCPropertyAttr_nonatomic".."0x40",
        "ObjCPropertyAttr_setter".."0x80",
        "ObjCPropertyAttr_atomic".."0x100",
        "ObjCPropertyAttr_weak".."0x200",
        "ObjCPropertyAttr_strong".."0x400",
        "ObjCPropertyAttr_unsafe_unretained".."0x800",
        "ObjCPropertyAttr_class".."0x1000"
    )

    "CXObjCDeclQualifierKind".enum(
        "ObjCDeclQualifier_None".."0x0",
        "ObjCDeclQualifier_In".."0x1",
        "ObjCDeclQualifier_Inout".."0x2",
        "ObjCDeclQualifier_Out".."0x4",
        "ObjCDeclQualifier_Bycopy".."0x8",
        "ObjCDeclQualifier_Byref".."0x10",
        "ObjCDeclQualifier_Oneway".."0x20"
    )

    CXNameRefFlags.values(
        "NameRange_WantQualifier".."0x1",
        "NameRange_WantTemplateArgs".."0x2",
        "NameRange_WantSinglePiece".."0x4"
    )

    CXTokenKind.values(
        "Token_Punctuation".."0",
        "Token_Keyword",
        "Token_Identifier",
        "Token_Literal",
        "Token_Comment"
    )

    CXCompletionChunkKind.values(
        "CompletionChunk_Optional".."0",
        "CompletionChunk_TypedText",
        "CompletionChunk_Text",
        "CompletionChunk_Placeholder",
        "CompletionChunk_Informative",
        "CompletionChunk_CurrentParameter",
        "CompletionChunk_LeftParen",
        "CompletionChunk_RightParen",
        "CompletionChunk_LeftBracket",
        "CompletionChunk_RightBracket",
        "CompletionChunk_LeftBrace",
        "CompletionChunk_RightBrace",
        "CompletionChunk_LeftAngle",
        "CompletionChunk_RightAngle",
        "CompletionChunk_Comma",
        "CompletionChunk_ResultType",
        "CompletionChunk_Colon",
        "CompletionChunk_SemiColon",
        "CompletionChunk_Equal",
        "CompletionChunk_HorizontalSpace",
        "CompletionChunk_VerticalSpace"
    )

    "enum CXCodeComplete_Flags".enum(
        "CodeComplete_IncludeMacros".."0x01",
        "CodeComplete_IncludeCodePatterns".."0x02",
        "CodeComplete_IncludeBriefComments".."0x04",
        "CodeComplete_SkipPreamble".."0x08",
        "CodeComplete_IncludeCompletionsWithFixIts".."0x10"
    )

    "enum CXCompletionContext".enum(
        "CompletionContext_Unexposed".."0",
        "CompletionContext_AnyType".."1 << 0",
        "CompletionContext_AnyValue".."1 << 1",
        "CompletionContext_ObjCObjectValue".."1 << 2",
        "CompletionContext_ObjCSelectorValue".."1 << 3",
        "CompletionContext_CXXClassTypeValue".."1 << 4",
        "CompletionContext_DotMemberAccess".."1 << 5",
        "CompletionContext_ArrowMemberAccess".."1 << 6",
        "CompletionContext_ObjCPropertyAccess".."1 << 7",
        "CompletionContext_EnumTag".."1 << 8",
        "CompletionContext_UnionTag".."1 << 9",
        "CompletionContext_StructTag".."1 << 10",
        "CompletionContext_ClassTag".."1 << 11",
        "CompletionContext_Namespace".."1 << 12",
        "CompletionContext_NestedNameSpecifier".."1 << 13",
        "CompletionContext_ObjCInterface".."1 << 14",
        "CompletionContext_ObjCProtocol".."1 << 15",
        "CompletionContext_ObjCCategory".."1 << 16",
        "CompletionContext_ObjCInstanceMessage".."1 << 17",
        "CompletionContext_ObjCClassMessage".."1 << 18",
        "CompletionContext_ObjCSelectorName".."1 << 19",
        "CompletionContext_MacroName".."1 << 20",
        "CompletionContext_NaturalLanguage".."1 << 21",
        "CompletionContext_IncludedFile".."1 << 22",
        "CompletionContext_Unknown".."((1 << 23) - 1)"
    )

    CXEvalResultKind.values(
        "Eval_Int".."1",
        "Eval_Float",
        "Eval_ObjCStrLiteral",
        "Eval_StrLiteral",
        "Eval_CFStr",
        "Eval_Other",
        "Eval_UnExposed".."0"
    )

    CXVisitorResult.values(
        "Visit_Break".."0",
        "Visit_Continue"
    )

    CXResult.values(
        "Result_Success".."0",
        "Result_Invalid",
        "Result_VisitBreak"
    )

    CXIdxEntityKind.values(
        "IdxEntity_Unexposed".."0",
        "IdxEntity_Typedef",
        "IdxEntity_Function",
        "IdxEntity_Variable",
        "IdxEntity_Field",
        "IdxEntity_EnumConstant",
        "IdxEntity_ObjCClass",
        "IdxEntity_ObjCProtocol",
        "IdxEntity_ObjCCategory",
        "IdxEntity_ObjCInstanceMethod",
        "IdxEntity_ObjCClassMethod",
        "IdxEntity_ObjCProperty",
        "IdxEntity_ObjCIvar",
        "IdxEntity_Enum",
        "IdxEntity_Struct",
        "IdxEntity_Union",
        "IdxEntity_CXXClass",
        "IdxEntity_CXXNamespace",
        "IdxEntity_CXXNamespaceAlias",
        "IdxEntity_CXXStaticVariable",
        "IdxEntity_CXXStaticMethod",
        "IdxEntity_CXXInstanceMethod",
        "IdxEntity_CXXConstructor",
        "IdxEntity_CXXDestructor",
        "IdxEntity_CXXConversionFunction",
        "IdxEntity_CXXTypeAlias",
        "IdxEntity_CXXInterface",
        "IdxEntity_CXXConcept"
    )

    CXIdxEntityLanguage.values(
        "IdxEntityLang_None".."0",
        "IdxEntityLang_C",
        "IdxEntityLang_ObjC",
        "IdxEntityLang_CXX",
        "IdxEntityLang_Swift"
    )

    CXIdxEntityCXXTemplateKind.values(
        "IdxEntity_NonTemplate".."0",
        "IdxEntity_Template",
        "IdxEntity_TemplatePartialSpecialization",
        "IdxEntity_TemplateSpecialization"
    )

    CXIdxAttrKind.values(
        "IdxAttr_Unexposed".."0",
        "IdxAttr_IBAction",
        "IdxAttr_IBOutlet",
        "IdxAttr_IBOutletCollection"
    )

    "CXIdxDeclInfoFlags".enum(
        "IdxDeclFlag_Skipped".."0x1"
    )

    CXIdxObjCContainerKind.values(
        "IdxObjCContainer_ForwardRef".."0",
        "IdxObjCContainer_Interface",
        "IdxObjCContainer_Implementation"
    )

    CXIdxEntityRefKind.values(
        "IdxEntityRef_Direct".."1",
        "IdxEntityRef_Implicit"
    )

    CXSymbolRole.values(
        "SymbolRole_None".."0",
        "SymbolRole_Declaration".."1 << 0",
        "SymbolRole_Definition".."1 << 1",
        "SymbolRole_Reference".."1 << 2",
        "SymbolRole_Read".."1 << 3",
        "SymbolRole_Write".."1 << 4",
        "SymbolRole_Call".."1 << 5",
        "SymbolRole_Dynamic".."1 << 6",
        "SymbolRole_AddressOf".."1 << 7",
        "SymbolRole_Implicit".."1 << 8"
    )

    CXIndexOptFlags.values(
        "IndexOpt_None".."0x0",
        "IndexOpt_SuppressRedundantRefs".."0x1",
        "IndexOpt_IndexFunctionLocalSymbols".."0x2",
        "IndexOpt_IndexImplicitTemplateInstantiations".."0x4",
        "IndexOpt_SuppressWarnings".."0x8",
        "IndexOpt_SkipParsedBodiesInSession".."0x10"
    )

    CXBinaryOperatorKind.values(
        "BinaryOperator_Invalid".."0",
        "BinaryOperator_PtrMemD",
        "BinaryOperator_PtrMemI",
        "BinaryOperator_Mul",
        "BinaryOperator_Div",
        "BinaryOperator_Rem",
        "BinaryOperator_Add",
        "BinaryOperator_Sub",
        "BinaryOperator_Shl",
        "BinaryOperator_Shr",
        "BinaryOperator_Cmp",
        "BinaryOperator_LT",
        "BinaryOperator_GT",
        "BinaryOperator_LE",
        "BinaryOperator_GE",
        "BinaryOperator_EQ",
        "BinaryOperator_NE",
        "BinaryOperator_And",
        "BinaryOperator_Xor",
        "BinaryOperator_Or",
        "BinaryOperator_LAnd",
        "BinaryOperator_LOr",
        "BinaryOperator_Assign",
        "BinaryOperator_MulAssign",
        "BinaryOperator_DivAssign",
        "BinaryOperator_RemAssign",
        "BinaryOperator_AddAssign",
        "BinaryOperator_SubAssign",
        "BinaryOperator_ShlAssign",
        "BinaryOperator_ShrAssign",
        "BinaryOperator_AndAssign",
        "BinaryOperator_XorAssign",
        "BinaryOperator_OrAssign",
        "BinaryOperator_Comma",
        "BinaryOperator_Last".."CXBinaryOperator_Comma"
    )

    CXUnaryOperatorKind.values(
        "UnaryOperator_Invalid".."0",
        "UnaryOperator_PostInc",
        "UnaryOperator_PostDec",
        "UnaryOperator_PreInc",
        "UnaryOperator_PreDec",
        "UnaryOperator_AddrOf",
        "UnaryOperator_Deref",
        "UnaryOperator_Plus",
        "UnaryOperator_Minus",
        "UnaryOperator_Not",
        "UnaryOperator_LNot",
        "UnaryOperator_Real",
        "UnaryOperator_Imag",
        "UnaryOperator_Extension",
        "UnaryOperator_Coawait"
    )

    charUTF8.const.p(
        "getCString",

        CXString("string")
    )

    void(
        "disposeString",

        CXString("string")
    )

    void(
        "disposeStringSet",

        Input..CXStringSet.p("set")
    )

    CXIndex(
        "createIndex",

        intb("excludeDeclarationsFromPCH"),
        intb("displayDiagnostics")
    )

    void(
        "disposeIndex",

        CXIndex("index")
    )

    CXIndex(
        "createIndexWithOptions",

        CXIndexOptions.const.p("options")
    )

    void(
        "CXIndex_setGlobalOptions",

        CXIndex("index"),
        unsigned("options")
    )

    unsigned(
        "CXIndex_getGlobalOptions",

        CXIndex("index")
    )

    void(
        "CXIndex_setInvocationEmissionPathOption",

        CXIndex("index"),
        nullable..charUTF8.const.p("Path")
    )

    CXString(
        "getFileName",

        CXFile("SFile")
    )

    time_t(
        "getFileTime",

        CXFile("SFile")
    )

    int(
        "getFileUniqueID",

        CXFile("file"),
        CXFileUniqueID.p("outID")
    )

    unsignedb(
        "isFileMultipleIncludeGuarded",

        CXTranslationUnit("tu"),
        CXFile("file")
    )

    CXFile(
        "getFile",

        CXTranslationUnit("tu"),
        charUTF8.const.p("file_name")
    )

    char.const.p(
        "getFileContents",

        CXTranslationUnit("tu"),
        CXFile("file"),
        AutoSizeResult..size_t.p("size")
    )

    intb(
        "File_isEqual",

        nullable..CXFile("file1"),
        nullable..CXFile("file2")
    )

    CXString(
        "File_tryGetRealPathName",

        CXFile("file")
    )

    CXSourceLocation("getNullLocation", void())

    unsignedb(
        "equalLocations",

        CXSourceLocation("loc1"),
        CXSourceLocation("loc2")
    )

    unsignedb(
        "isBeforeInTranslationUnit",

        CXSourceLocation("loc1"),
        CXSourceLocation("loc2")
    )

    CXSourceLocation(
        "getLocation",

        CXTranslationUnit("tu"),
        CXFile("file"),
        unsigned("line"),
        unsigned("column")
    )

    CXSourceLocation(
        "getLocationForOffset",

        CXTranslationUnit("tu"),
        CXFile("file"),
        unsigned("offset")
    )

    intb(
        "Location_isInSystemHeader",

        CXSourceLocation("location")
    )

    intb(
        "Location_isFromMainFile",

        CXSourceLocation("location")
    )

    CXSourceRange("getNullRange", void())

    CXSourceRange(
        "getRange",

        CXSourceLocation("begin"),
        CXSourceLocation("end")
    )

    unsignedb(
        "equalRanges",

        CXSourceRange("range1"),
        CXSourceRange("range2")
    )

    intb(
        "Range_isNull",

        CXSourceRange("range")
    )

    void(
        "getExpansionLocation",

        CXSourceLocation("location"),
        Check(1)..nullable..CXFile.p("file"),
        Check(1)..nullable..unsigned.p("line"),
        Check(1)..nullable..unsigned.p("column"),
        Check(1)..nullable..unsigned.p("offset")
    )

    void(
        "getPresumedLocation",

        CXSourceLocation("location"),
        Check(1)..nullable..CXString.p("filename"),
        Check(1)..nullable..unsigned.p("line"),
        Check(1)..nullable..unsigned.p("column")
    )

    /*void(
        "getInstantiationLocation",

        CXSourceLocation("location"),
        CXFile.p("file"),
        unsigned.p("line"),
        unsigned.p("column"),
        unsigned.p("offset")
    )*/

    void(
        "getSpellingLocation",

        CXSourceLocation("location"),
        Check(1)..nullable..CXFile.p("file"),
        Check(1)..nullable..unsigned.p("line"),
        Check(1)..nullable..unsigned.p("column"),
        Check(1)..nullable..unsigned.p("offset")
    )

    void(
        "getFileLocation",

        CXSourceLocation("location"),
        Check(1)..nullable..CXFile.p("file"),
        Check(1)..nullable..unsigned.p("line"),
        Check(1)..nullable..unsigned.p("column"),
        Check(1)..nullable..unsigned.p("offset")
    )

    CXSourceLocation(
        "getRangeStart",

        CXSourceRange("range")
    )

    CXSourceLocation(
        "getRangeEnd",

        CXSourceRange("range")
    )

    CXSourceRangeList.p(
        "getSkippedRanges",

        CXTranslationUnit("tu"),
        CXFile("file")
    )

    CXSourceRangeList.p(
        "getAllSkippedRanges",

        CXTranslationUnit("tu")
    )

    void(
        "disposeSourceRangeList",

        Input..CXSourceRangeList.p("ranges")
    )

    unsigned(
        "getNumDiagnosticsInSet",

        CXDiagnosticSet("Diags")
    )

    CXDiagnostic(
        "getDiagnosticInSet",

        CXDiagnosticSet("Diags"),
        unsigned("Index")
    )

    CXDiagnosticSet(
        "loadDiagnostics",

        charUTF8.const.p("file"),
        Check(1)..CXLoadDiag_Error.p("error"),
        CXString.p("errorString")
    )

    void(
        "disposeDiagnosticSet",

        CXDiagnosticSet("Diags")
    )

    CXDiagnosticSet(
        "getChildDiagnostics",

        CXDiagnostic("D")
    )

    unsigned(
        "getNumDiagnostics",

        CXTranslationUnit("Unit")
    )

    CXDiagnostic(
        "getDiagnostic",

        CXTranslationUnit("Unit"),
        unsigned("Index")
    )

    CXDiagnosticSet(
        "getDiagnosticSetFromTU",

        CXTranslationUnit("Unit")
    )

    void(
        "disposeDiagnostic",

        CXDiagnostic("Diagnostic")
    )

    CXString(
        "formatDiagnostic",

        CXDiagnostic("Diagnostic"),
        unsigned("Options")
    )

    unsigned(
        "defaultDiagnosticDisplayOptions",
        void()
    )

    CXDiagnosticSeverity(
        "getDiagnosticSeverity",

        CXDiagnostic("Diagnostic")
    )

    CXSourceLocation(
        "getDiagnosticLocation",

        CXDiagnostic("Diagnostic")
    )

    CXString(
        "getDiagnosticSpelling",

        CXDiagnostic("Diagnostic")
    )

    CXString(
        "getDiagnosticOption",

        CXDiagnostic("Diag"),
        nullable..CXString.p("Disable")
    )

    unsigned(
        "getDiagnosticCategory",

        CXDiagnostic("Diagnostic")
    )

    /*CXString(
        "getDiagnosticCategoryName",

        unsigned("Category")
    )*/

    CXString(
        "getDiagnosticCategoryText",

        CXDiagnostic("Diagnostic")
    )

    unsigned(
        "getDiagnosticNumRanges",

        CXDiagnostic("Diagnostic")
    )

    CXSourceRange(
        "getDiagnosticRange",

        CXDiagnostic("Diagnostic"),
        unsigned("Range")
    )

    unsigned(
        "getDiagnosticNumFixIts",

        CXDiagnostic("Diagnostic")
    )

    CXString(
        "getDiagnosticFixIt",

        CXDiagnostic("Diagnostic"),
        unsigned("FixIt"),
        CXSourceRange.p("ReplacementRange")
    )

    CXString(
        "getTranslationUnitSpelling",

        CXTranslationUnit("CTUnit")
    )

    CXTranslationUnit(
        "createTranslationUnitFromSourceFile",

        CXIndex("CIdx"),
        nullable..charUTF8.const.p("source_filename"),
        AutoSize("clang_command_line_args")..int("num_clang_command_line_args"),
        nullable..charUTF8.const.p.const.p("clang_command_line_args"),
        AutoSize("unsaved_files")..unsigned("num_unsaved_files"),
        Input..nullable..CXUnsavedFile.p("unsaved_files")
    )

    CXTranslationUnit(
        "createTranslationUnit",

        CXIndex("CIdx"),
        charUTF8.const.p("ast_filename")
    )

    CXErrorCode(
        "createTranslationUnit2",

        CXIndex("CIdx"),
        charUTF8.const.p("ast_filename"),
        Check(1)..CXTranslationUnit.p("out_TU")
    )

    unsigned(
        "defaultEditingTranslationUnitOptions",
        void()
    )

    CXTranslationUnit(
        "parseTranslationUnit",

        CXIndex("CIdx"),
        nullable..charUTF8.const.p("source_filename"),
        nullable..charUTF8.const.p.const.p("command_line_args"),
        AutoSize("command_line_args")..int("num_command_line_args"),
        Input..nullable..CXUnsavedFile.p("unsaved_files"),
        AutoSize("unsaved_files")..unsigned("num_unsaved_files"),
        unsigned("options")
    )

    CXErrorCode(
        "parseTranslationUnit2",

        CXIndex("CIdx"),
        nullable..charUTF8.const.p("source_filename"),
        nullable..charUTF8.const.p.const.p("command_line_args"),
        AutoSize("command_line_args")..int("num_command_line_args"),
        Input..nullable..CXUnsavedFile.p("unsaved_files"),
        AutoSize("unsaved_files")..unsigned("num_unsaved_files"),
        unsigned("options"),
        Check(1)..CXTranslationUnit.p("out_TU")
    )

    CXErrorCode(
        "parseTranslationUnit2FullArgv",

        CXIndex("CIdx"),
        nullable..charUTF8.const.p("source_filename"),
        charUTF8.const.p.const.p("command_line_args"),
        AutoSize("command_line_args")..int("num_command_line_args"),
        nullable..CXUnsavedFile.p("unsaved_files"),
        AutoSize("unsaved_files")..unsigned("num_unsaved_files"),
        unsigned("options"),
        Check(1)..CXTranslationUnit.p("out_TU")
    )

    unsigned(
        "defaultSaveOptions",

        CXTranslationUnit("TU")
    )

    int(
        "saveTranslationUnit",

        CXTranslationUnit("TU"),
        charUTF8.const.p("FileName"),
        unsigned("options")
    )

    unsignedb(
        "suspendTranslationUnit",

        CXTranslationUnit("TU")
    )

    void(
        "disposeTranslationUnit",

        CXTranslationUnit("TU")
    )

    unsigned(
        "defaultReparseOptions",

        CXTranslationUnit("TU")
    )

    int(
        "reparseTranslationUnit",

        CXTranslationUnit("TU"),
        AutoSize("unsaved_files")..unsigned("num_unsaved_files"),
        Input..nullable..CXUnsavedFile.p("unsaved_files"),
        unsigned("options")
    )

    charUTF8.const.p(
        "getTUResourceUsageName",

        CXTUResourceUsageKind("kind")
    )

    CXTUResourceUsage(
        "getCXTUResourceUsage",

        CXTranslationUnit("TU")
    )

    void(
        "disposeCXTUResourceUsage",

        CXTUResourceUsage("usage")
    )

    CXTargetInfo(
        "getTranslationUnitTargetInfo",

        CXTranslationUnit("CTUnit")
    )

    void(
        "TargetInfo_dispose",

        CXTargetInfo("Info")
    )

    CXString(
        "TargetInfo_getTriple",

        CXTargetInfo("Info")
    )

    int(
        "TargetInfo_getPointerWidth",

        CXTargetInfo("Info")
    )

    CXCursor("getNullCursor", void())

    CXCursor(
        "getTranslationUnitCursor",

        CXTranslationUnit("TU")
    )

    unsignedb(
        "equalCursors",

        CXCursor("A"),
        CXCursor("B")
    )

    intb(
        "Cursor_isNull",

        CXCursor("cursor")
    )

    unsigned(
        "hashCursor",

        CXCursor("cursor")
    )

    CXCursorKind(
        "getCursorKind",

        CXCursor("cursor")
    )

    unsignedb(
        "isDeclaration",

        CXCursorKind("kind")
    )

    unsignedb(
        "isInvalidDeclaration",

        CXCursor("cursor")
    )

    unsignedb(
        "isReference",

        CXCursorKind("kind")
    )

    unsignedb(
        "isExpression",

        CXCursorKind("kind")
    )

    unsignedb(
        "isStatement",

        CXCursorKind("kind")
    )

    unsignedb(
        "isAttribute",

        CXCursorKind("kind")
    )

    unsignedb(
        "Cursor_hasAttrs",

        CXCursor("C")
    )

    unsignedb(
        "isInvalid",

        CXCursorKind("kind")
    )

    unsignedb(
        "isTranslationUnit",

        CXCursorKind("kind")
    )

    unsignedb(
        "isPreprocessing",

        CXCursorKind("kind")
    )

    unsignedb(
        "isUnexposed",

        CXCursorKind("kind")
    )

    CXLinkageKind(
        "getCursorLinkage",

        CXCursor("cursor")
    )

    CXVisibilityKind(
        "getCursorVisibility",

        CXCursor("cursor")
    )

    CXAvailabilityKind(
        "getCursorAvailability",

        CXCursor("cursor")
    )

    int(
        "getCursorPlatformAvailability",

        CXCursor("cursor"),
        Check(1)..nullable..int.p("always_deprecated"),
        nullable..CXString.p("deprecated_message"),
        Check(1)..nullable..int.p("always_unavailable"),
        nullable..CXString.p("unavailable_message"),
        Check(1)..nullable..CXPlatformAvailability.p("availability"),
        AutoSize("availability")..int("availability_size")
    )

    void(
        "disposeCXPlatformAvailability",

        CXPlatformAvailability.p("availability")
    )

    CXCursor(
        "Cursor_getVarDeclInitializer",

        CXCursor("cursor")
    )

    int(
        "Cursor_hasVarDeclGlobalStorage",

        CXCursor("cursor")
    )

    int(
        "Cursor_hasVarDeclExternalStorage",

        CXCursor("cursor")
    )

    CXLanguageKind(
        "getCursorLanguage",

        CXCursor("cursor")
    )

    CXTLSKind(
        "getCursorTLSKind",

        CXCursor("cursor")
    )

    CXTranslationUnit(
        "Cursor_getTranslationUnit",

        CXCursor("cursor")
    )

    CXCursorSet("createCXCursorSet", void())

    void(
        "disposeCXCursorSet",

        CXCursorSet("cset")
    )

    unsignedb(
        "CXCursorSet_contains",

        CXCursorSet("cset"),
        CXCursor("cursor")
    )

    unsignedb(
        "CXCursorSet_insert",

        CXCursorSet("cset"),
        CXCursor("cursor")
    )

    CXCursor(
        "getCursorSemanticParent",

        CXCursor("cursor")
    )

    CXCursor(
        "getCursorLexicalParent",

        CXCursor("cursor")
    )

    void(
        "getOverriddenCursors",

        CXCursor("cursor"),
        Check(1)..CXCursor.p.p("overridden"),
        Check(1)..unsigned.p("num_overridden")
    )

    void(
        "disposeOverriddenCursors",

        Unsafe..CXCursor.p("overridden")
    )

    CXFile(
        "getIncludedFile",

        CXCursor("cursor")
    )

    CXCursor(
        "getCursor",

        CXTranslationUnit("TU"),
        CXSourceLocation("location")
    )

    CXSourceLocation(
        "getCursorLocation",

        CXCursor("cursor")
    )

    CXSourceRange(
        "getCursorExtent",

        CXCursor("cursor")
    )

    CXType(
        "getCursorType",

        CXCursor("C")
    )

    CXString(
        "getTypeSpelling",

        CXType("CT")
    )

    CXType(
        "getTypedefDeclUnderlyingType",

        CXCursor("C")
    )

    CXType(
        "getEnumDeclIntegerType",

        CXCursor("C")
    )

    long_long(
        "getEnumConstantDeclValue",

        CXCursor("C")
    )

    unsigned_long_long(
        "getEnumConstantDeclUnsignedValue",

        CXCursor("C")
    )

    unsignedb(
        "Cursor_isBitField",

        CXCursor("C")
    )

    int(
        "getFieldDeclBitWidth",

        CXCursor("C")
    )

    int(
        "Cursor_getNumArguments",

        CXCursor("C")
    )

    CXCursor(
        "Cursor_getArgument",

        CXCursor("C"),
        unsigned("i")
    )

    int(
        "Cursor_getNumTemplateArguments",

        CXCursor("C")
    )

    CXTemplateArgumentKind(
        "Cursor_getTemplateArgumentKind",

        CXCursor("C"),
        unsigned("I")
    )

    CXType(
        "Cursor_getTemplateArgumentType",

        CXCursor("C"),
        unsigned("I")
    )

    long_long(
        "Cursor_getTemplateArgumentValue",

        CXCursor("C"),
        unsigned("I")
    )

    unsigned_long_long(
        "Cursor_getTemplateArgumentUnsignedValue",

        CXCursor("C"),
        unsigned("I")
    )

    unsignedb(
        "equalTypes",

        CXType("A"),
        CXType("B")
    )

    CXType(
        "getCanonicalType",

        CXType("T")
    )

    unsignedb(
        "isConstQualifiedType",

        CXType("T")
    )

    unsignedb(
        "Cursor_isMacroFunctionLike",

        CXCursor("C")
    )

    unsignedb(
        "Cursor_isMacroBuiltin",

        CXCursor("C")
    )

    unsignedb(
        "Cursor_isFunctionInlined",

        CXCursor("C")
    )

    unsignedb(
        "isVolatileQualifiedType",

        CXType("T")
    )

    unsignedb(
        "isRestrictQualifiedType",

        CXType("T")
    )

    unsigned(
        "getAddressSpace",

        CXType("T")
    )

    CXString(
        "getTypedefName",

        CXType("CT")
    )

    CXType(
        "getPointeeType",

        CXType("T")
    )

    CXType(
        "getUnqualifiedType",

        CXType("CT")
    )

    CXType(
        "getNonReferenceType",

        CXType("CT")
    )

    CXCursor(
        "getTypeDeclaration",

        CXType("T")
    )

    CXString(
        "getDeclObjCTypeEncoding",

        CXCursor("C")
    )

    CXString(
        "Type_getObjCEncoding",

        CXType("type")
    )

    CXString(
        "getTypeKindSpelling",

        CXTypeKind("K")
    )

    CXCallingConv(
        "getFunctionTypeCallingConv",

        CXType("T")
    )

    CXType(
        "getResultType",

        CXType("T")
    )

    int(
        "getExceptionSpecificationType",

        CXType("T")
    )

    int(
        "getNumArgTypes",

        CXType("T")
    )

    CXType(
        "getArgType",

        CXType("T"),
        unsigned("i")
    )

    CXType(
        "Type_getObjCObjectBaseType",

        CXType("T")
    )

    unsigned(
        "Type_getNumObjCProtocolRefs",

        CXType("T")
    )

    CXCursor(
        "Type_getObjCProtocolDecl",

        CXType("T"),
        unsigned("i")
    )

    unsigned(
        "Type_getNumObjCTypeArgs",

        CXType("T")
    )

    CXType(
        "Type_getObjCTypeArg",

        CXType("T"),
        unsigned("i")
    )

    unsignedb(
        "isFunctionTypeVariadic",

        CXType("T")
    )

    CXType(
        "getCursorResultType",

        CXCursor("C")
    )

    int(
        "getCursorExceptionSpecificationType",

        CXCursor("C")
    )

    unsignedb(
        "isPODType",

        CXType("T")
    )

    CXType(
        "getElementType",

        CXType("T")
    )

    long_long(
        "getNumElements",

        CXType("T")
    )

    CXType(
        "getArrayElementType",

        CXType("T")
    )

    long_long(
        "getArraySize",

        CXType("T")
    )

    CXType(
        "Type_getNamedType",

        CXType("T")
    )

    unsignedb(
        "Type_isTransparentTagTypedef",

        CXType("T")
    )

    CXTypeNullabilityKind(
        "Type_getNullability",

        CXType("T")
    )

    long_long(
        "Type_getAlignOf",

        CXType("T")
    )

    CXType(
        "Type_getClassType",

        CXType("T")
    )

    long_long(
        "Type_getSizeOf",

        CXType("T")
    )

    long_long(
        "Type_getOffsetOf",

        CXType("T"),
        charUTF8.const.p("S")
    )

    CXType(
        "Type_getModifiedType",

        CXType("T")
    )

    CXType(
        "Type_getValueType",

        CXType("CT")
    )

    long_long(
        "Cursor_getOffsetOfField",

        CXCursor("C")
    )

    unsignedb(
        "Cursor_isAnonymous",

        CXCursor("C")
    )

    unsignedb(
        "Cursor_isAnonymousRecordDecl",

        CXCursor("C")
    )

    unsignedb(
        "Cursor_isInlineNamespace",

        CXCursor("C")
    )

    int(
        "Type_getNumTemplateArguments",

        CXType("T")
    )

    CXType(
        "Type_getTemplateArgumentAsType",

        CXType("T"),
        unsigned("i")
    )

    CXRefQualifierKind(
        "Type_getCXXRefQualifier",

        CXType("T")
    )

    unsignedb(
        "isVirtualBase",

        CXCursor("cursor")
    )

    long_long(
        "getOffsetOfBase",

        CXCursor("Parent"),
        CXCursor("Base")
    )

    CX_CXXAccessSpecifier(
        "getCXXAccessSpecifier",

        CXCursor("cursor")
    )

    CX_BinaryOperatorKind(
        "Cursor_getBinaryOpcode",

        CXCursor("cursor")
    )

    CXString(
        "Cursor_getBinaryOpcodeStr",

        CX_BinaryOperatorKind("Op")
    )

    CX_StorageClass(
        "Cursor_getStorageClass",

        CXCursor("cursor")
    )

    unsigned(
        "getNumOverloadedDecls",

        CXCursor("cursor")
    )

    CXCursor(
        "getOverloadedDecl",

        CXCursor("cursor"),
        unsigned("index")
    )

    CXType(
        "getIBOutletCollectionType",

        CXCursor("cursor")
    )

    unsignedb(
        "visitChildren",

        CXCursor("parent"),
        CXCursorVisitor("visitor"),
        nullable..CXClientData("client_data")
    )

    CXString(
        "getCursorUSR",

        CXCursor("cursor")
    )

    CXString(
        "constructUSR_ObjCClass",

        charUTF8.const.p("class_name")
    )

    CXString(
        "constructUSR_ObjCCategory",

        charUTF8.const.p("class_name"),
        charUTF8.const.p("category_name")
    )

    CXString(
        "constructUSR_ObjCProtocol",

        charUTF8.const.p("protocol_name")
    )

    CXString(
        "constructUSR_ObjCIvar",

        charUTF8.const.p("name"),
        CXString("classUSR")
    )

    CXString(
        "constructUSR_ObjCMethod",

        charUTF8.const.p("name"),
        unsignedb("isInstanceMethod"),
        CXString("classUSR")
    )

    CXString(
        "constructUSR_ObjCProperty",

        charUTF8.const.p("property"),
        CXString("classUSR")
    )

    CXString(
        "getCursorSpelling",

        CXCursor("cursor")
    )

    CXSourceRange(
        "Cursor_getSpellingNameRange",

        CXCursor("cursor"),
        unsigned("pieceIndex"),
        unsigned("options")
    )

    unsigned(
        "PrintingPolicy_getProperty",

        CXPrintingPolicy("Policy"),
        CXPrintingPolicyProperty("Property")
    )

    void(
        "PrintingPolicy_setProperty",

        CXPrintingPolicy("Policy"),
        CXPrintingPolicyProperty("Property"),
        unsigned("Value")
    )

    CXPrintingPolicy(
        "getCursorPrintingPolicy",

        CXCursor("cursor")
    )

    void(
        "PrintingPolicy_dispose",

        CXPrintingPolicy("Policy")
    )

    CXString(
        "getCursorPrettyPrinted",

        CXCursor("Cursor"),
        CXPrintingPolicy("Policy")
    )

    CXString(
        "getTypePrettyPrinted",

        CXType("CT"),
        CXPrintingPolicy("cxPolicy")
    )

    CXString(
        "getFullyQualifiedName",

        CXType("CT"),
        CXPrintingPolicy("Policy"),
        unsigned("WithGlobalNsPrefix")
    )

    CXString(
        "getCursorDisplayName",

        CXCursor("cursor")
    )

    CXCursor(
        "getCursorReferenced",

        CXCursor("cursor")
    )

    CXCursor(
        "getCursorDefinition",

        CXCursor("cursor")
    )

    unsignedb(
        "isCursorDefinition",

        CXCursor("cursor")
    )

    CXCursor(
        "getCanonicalCursor",

        CXCursor("cursor")
    )

    int(
        "Cursor_getObjCSelectorIndex",

        CXCursor("cursor")
    )

    intb(
        "Cursor_isDynamicCall",

        CXCursor("C")
    )

    CXType(
        "Cursor_getReceiverType",

        CXCursor("C")
    )

    unsigned(
        "Cursor_getObjCPropertyAttributes",

        CXCursor("C"),
        unsigned("reserved")
    )

    CXString(
        "Cursor_getObjCPropertyGetterName",

        CXCursor("C")
    )

    CXString(
        "Cursor_getObjCPropertySetterName",

        CXCursor("C")
    )

    unsigned(
        "Cursor_getObjCDeclQualifiers",

        CXCursor("C")
    )

    unsignedb(
        "Cursor_isObjCOptional",

        CXCursor("C")
    )

    unsignedb(
        "Cursor_isVariadic",

        CXCursor("C")
    )

    unsignedb(
        "Cursor_isExternalSymbol",

        CXCursor("C"),
        Check(1)..nullable..CXString.p("language"),
        Check(1)..nullable..CXString.p("definedIn"),
        Check(1)..nullable..unsigned.p("isGenerated")
    )

    CXSourceRange(
        "Cursor_getCommentRange",

        CXCursor("C")
    )

    CXString(
        "Cursor_getRawCommentText",

        CXCursor("C")
    )

    CXString(
        "Cursor_getBriefCommentText",

        CXCursor("C")
    )

    CXString(
        "Cursor_getMangling",

        CXCursor("cursor")
    )

    CXStringSet.p(
        "Cursor_getCXXManglings",

        CXCursor("cursor")
    )

    CXStringSet.p(
        "Cursor_getObjCManglings",

        CXCursor("cursor")
    )

    CXString(
        "Cursor_getGCCAssemblyTemplate",

        CXCursor("Cursor")
    )

    unsignedb(
        "Cursor_isGCCAssemblyHasGoto",

        CXCursor("Cursor")
    )

    unsigned(
        "Cursor_getGCCAssemblyNumOutputs",

        CXCursor("Cursor")
    )

    unsigned(
        "Cursor_getGCCAssemblyNumInputs",

        CXCursor("Cursor")
    )

    unsignedb(
        "Cursor_getGCCAssemblyInput",

        CXCursor("Cursor"),
        unsigned("Index"),
        nullable..CXString.p("Constraint"),
        nullable..CXCursor.p("Expr")
    )

    unsignedb(
        "Cursor_getGCCAssemblyOutput",

        CXCursor("Cursor"),
        unsigned("Index"),
        nullable..CXString.p("Constraint"),
        nullable..CXCursor.p("Expr")
    )

    unsigned(
        "Cursor_getGCCAssemblyNumClobbers",

        CXCursor("Cursor")
    )

    CXString(
        "Cursor_getGCCAssemblyClobber",

        CXCursor("Cursor"),
        unsigned("Index")
    )

    unsignedb(
        "Cursor_isGCCAssemblyVolatile",

        CXCursor("Cursor")
    )

    CXModule(
        "Cursor_getModule",

        CXCursor("C")
    )

    CXModule(
        "getModuleForFile",

        CXTranslationUnit("TU"),
        CXFile("file")
    )

    CXFile(
        "Module_getASTFile",

        CXModule("Module")
    )

    CXModule(
        "Module_getParent",

        CXModule("Module")
    )

    CXString(
        "Module_getName",

        CXModule("Module")
    )

    CXString(
        "Module_getFullName",

        CXModule("Module")
    )

    intb(
        "Module_isSystem",

        CXModule("Module")
    )

    unsigned(
        "Module_getNumTopLevelHeaders",

        CXTranslationUnit("TU"),
        CXModule("Module")
    )

    CXFile(
        "Module_getTopLevelHeader",

        CXTranslationUnit("TU"),
        CXModule("Module"),
        unsigned("Index")
    )

    unsignedb(
        "CXXConstructor_isConvertingConstructor",

        CXCursor("C")
    )

    unsignedb(
        "CXXConstructor_isCopyConstructor",

        CXCursor("C")
    )

    unsignedb(
        "CXXConstructor_isDefaultConstructor",

        CXCursor("C")
    )

    unsignedb(
        "CXXConstructor_isMoveConstructor",

        CXCursor("C")
    )

    unsignedb(
        "CXXField_isMutable",

        CXCursor("C")
    )

    unsignedb(
        "CXXMethod_isDefaulted",

        CXCursor("C")
    )

    unsignedb(
        "CXXMethod_isDeleted",

        CXCursor("C")
    )

    unsignedb(
        "CXXMethod_isPureVirtual",

        CXCursor("C")
    )

    unsignedb(
        "CXXMethod_isStatic",

        CXCursor("C")
    )

    unsignedb(
        "CXXMethod_isVirtual",

        CXCursor("C")
    )

    unsignedb(
        "CXXMethod_isCopyAssignmentOperator",

        CXCursor("C")
    )

    unsignedb(
        "CXXMethod_isMoveAssignmentOperator",

        CXCursor("C")
    )

    unsignedb(
        "CXXMethod_isExplicit",

        CXCursor("C")
    )

    unsignedb(
        "CXXRecord_isAbstract",

        CXCursor("C")
    )

    unsignedb(
        "EnumDecl_isScoped",

        CXCursor("C")
    )

    unsignedb(
        "CXXMethod_isConst",

        CXCursor("C")
    )

    CXCursorKind(
        "getTemplateCursorKind",

        CXCursor("C")
    )

    CXCursor(
        "getSpecializedCursorTemplate",

        CXCursor("C")
    )

    CXSourceRange(
        "getCursorReferenceNameRange",

        CXCursor("C"),
        unsigned("NameFlags"),
        unsigned("PieceIndex")
    )

    CXToken.p(
        "getToken",

        CXTranslationUnit("TU"),
        CXSourceLocation("Location")
    )

    CXTokenKind(
        "getTokenKind",

        CXToken("token")
    )

    CXString(
        "getTokenSpelling",

        CXTranslationUnit("TU"),
        CXToken("token")
    )

    CXSourceLocation(
        "getTokenLocation",

        CXTranslationUnit("TU"),
        CXToken("token")
    )

    CXSourceRange(
        "getTokenExtent",

        CXTranslationUnit("TU"),
        CXToken("token")
    )

    void(
        "tokenize",

        CXTranslationUnit("TU"),
        CXSourceRange("Range"),
        Check(1)..CXToken.p.p("Tokens"),
        Check(1)..unsigned.p("NumTokens")
    )

    void(
        "annotateTokens",

        CXTranslationUnit("TU"),
        Input..CXToken.p("Tokens"),
        AutoSize("Tokens", "Cursors")..unsigned("NumTokens"),
        CXCursor.p("Cursors")
    )

    void(
        "disposeTokens",

        CXTranslationUnit("TU"),
        Input..CXToken.p("Tokens"),
        AutoSize("Tokens")..unsigned("NumTokens")
    )

    CXString(
        "getCursorKindSpelling",

        CXCursorKind("Kind")
    )

    void(
        "getDefinitionSpellingAndExtent",

        CXCursor("cursor"),
        Check(1)..nullable..char.const.p.p("startBuf"),
        Check(1)..nullable..char.const.p.p("endBuf"),
        Check(1)..nullable..unsigned.p("startLine"),
        Check(1)..nullable..unsigned.p("startColumn"),
        Check(1)..nullable..unsigned.p("endLine"),
        Check(1)..nullable..unsigned.p("endColumn")
    )

    void("enableStackTraces", void())

    void(
        "executeOnThread",

        CXExecuteOnThread("fn"),
        nullable..opaque_p("user_data"),
        unsigned("stack_size")
    )

    CXCompletionChunkKind(
        "getCompletionChunkKind",

        CXCompletionString("completion_string"),
        unsigned("chunk_number")
    )

    CXString(
        "getCompletionChunkText",

        CXCompletionString("completion_string"),
        unsigned("chunk_number")
    )

    CXCompletionString(
        "getCompletionChunkCompletionString",

        CXCompletionString("completion_string"),
        unsigned("chunk_number")
    )

    unsigned(
        "getNumCompletionChunks",

        CXCompletionString("completion_string")
    )

    unsigned(
        "getCompletionPriority",

        CXCompletionString("completion_string")
    )

    CXAvailabilityKind(
        "getCompletionAvailability",

        CXCompletionString("completion_string")
    )

    unsigned(
        "getCompletionNumAnnotations",

        CXCompletionString("completion_string")
    )

    CXString(
        "getCompletionAnnotation",

        CXCompletionString("completion_string"),
        unsigned("annotation_number")
    )

    CXString(
        "getCompletionParent",

        CXCompletionString("completion_string"),
        Check(1)..nullable..CXCursorKind.p("kind")
    )

    CXString(
        "getCompletionBriefComment",

        CXCompletionString("completion_string")
    )

    CXCompletionString(
        "getCursorCompletionString",

        CXCursor("cursor")
    )

    unsigned(
        "getCompletionNumFixIts",

        CXCodeCompleteResults.p("results"),
        unsigned("completion_index")
    )

    CXString(
        "getCompletionFixIt",

        CXCodeCompleteResults.p("results"),
        unsigned("completion_index"),
        unsigned("fixit_index"),
        CXSourceRange.p("replacement_range")
    )

    unsigned("defaultCodeCompleteOptions", void())

    CXCodeCompleteResults.p(
        "codeCompleteAt",

        CXTranslationUnit("TU"),
        charUTF8.const.p("complete_filename"),
        unsigned("complete_line"),
        unsigned("complete_column"),
        nullable..CXUnsavedFile.p("unsaved_files"),
        AutoSize("unsaved_files")..unsigned("num_unsaved_files"),
        unsigned("options")
    )

    void(
        "sortCodeCompletionResults",

        CXCompletionResult.p("Results"),
        AutoSize("Results")..unsigned("NumResults")
    )

    void(
        "disposeCodeCompleteResults",

        CXCodeCompleteResults.p("Results")
    )

    unsigned(
        "codeCompleteGetNumDiagnostics",

        CXCodeCompleteResults.p("Results")
    )

    CXDiagnostic(
        "codeCompleteGetDiagnostic",

        CXCodeCompleteResults.p("Results"),
        unsigned("Index")
    )

    unsigned_long_long(
        "codeCompleteGetContexts",

        CXCodeCompleteResults.p("Results")
    )

    CXCursorKind(
        "codeCompleteGetContainerKind",

        CXCodeCompleteResults.p("Results"),
        Check(1)..unsigned.p("IsIncomplete")
    )

    CXString(
        "codeCompleteGetContainerUSR",

        CXCodeCompleteResults.p("Results")
    )

    CXString(
        "codeCompleteGetObjCSelector",

        CXCodeCompleteResults.p("Results")
    )

    CXString(
        "getClangVersion",
        void()
    )

    void(
        "toggleCrashRecovery",

        unsignedb("isEnabled")
    )

    void(
        "getInclusions",

        CXTranslationUnit("tu"),
        CXInclusionVisitor("visitor"),
        nullable..CXClientData("client_data")
    )

    CXEvalResult(
        "Cursor_Evaluate",

        CXCursor("C")
    )

    CXEvalResultKind(
        "EvalResult_getKind",

        CXEvalResult("E")
    )

    int(
        "EvalResult_getAsInt",

        CXEvalResult("E")
    )

    long_long(
        "EvalResult_getAsLongLong",

        CXEvalResult("E")
    )

    unsignedb(
        "EvalResult_isUnsignedInt",

        CXEvalResult("E")
    )

    unsigned_long_long(
        "EvalResult_getAsUnsigned",

        CXEvalResult("E")
    )

    double(
        "EvalResult_getAsDouble",

        CXEvalResult("E")
    )

    charUTF8.const.p(
        "EvalResult_getAsStr",

        CXEvalResult("E")
    )

    void(
        "EvalResult_dispose",

        CXEvalResult("E")
    )

    CXRemapping(
        "getRemappings",

        charUTF8.const.p("path")
    )

    CXRemapping(
        "getRemappingsFromFileList",

        charUTF8.const.p.p("filePaths"),
        AutoSize("filePaths")..unsigned("numFiles")
    )

    unsigned(
        "remap_getNumFiles",

        CXRemapping("Remapping")
    )

    void(
        "remap_getFilenames",

        CXRemapping("Remapping"),
        unsigned("index"),
        nullable..CXString.p("original"),
        nullable..CXString.p("transformed")
    )

    void(
        "remap_dispose",

        CXRemapping("Remapping")
    )

    CXResult(
        "findReferencesInFile",

        CXCursor("cursor"),
        CXFile("file"),
        CXCursorAndRangeVisitor("visitor")
    )

    CXResult(
        "findIncludesInFile",

        CXTranslationUnit("TU"),
        CXFile("file"),
        CXCursorAndRangeVisitor("visitor")
    )

    intb(
        "index_isEntityObjCContainerKind",

        CXIdxEntityKind("kind")
    )

    CXIdxObjCContainerDeclInfo.const.p(
        "index_getObjCContainerDeclInfo",

        CXIdxDeclInfo.const.p("info")
    )

    CXIdxObjCInterfaceDeclInfo.const.p(
        "index_getObjCInterfaceDeclInfo",

        CXIdxDeclInfo.const.p("info")
    )

    CXIdxObjCCategoryDeclInfo.const.p(
        "index_getObjCCategoryDeclInfo",

        CXIdxDeclInfo.const.p("info")
    )

    CXIdxObjCProtocolRefListInfo.const.p(
        "index_getObjCProtocolRefListInfo",

        CXIdxDeclInfo.const.p("info")
    )

    CXIdxObjCPropertyDeclInfo.const.p(
        "index_getObjCPropertyDeclInfo",

        CXIdxDeclInfo.const.p("info")
    )

    CXIdxIBOutletCollectionAttrInfo.const.p(
        "index_getIBOutletCollectionAttrInfo",

        CXIdxAttrInfo.const.p("info")
    )

    CXIdxCXXClassDeclInfo.const.p(
        "index_getCXXClassDeclInfo",

        CXIdxDeclInfo.const.p("info")
    )

    CXIdxClientContainer(
        "index_getClientContainer",

        CXIdxContainerInfo.const.p("info")
    )

    void(
        "index_setClientContainer",

        CXIdxContainerInfo.const.p("info"),
        CXIdxClientContainer("container")
    )

    CXIdxClientEntity(
        "index_getClientEntity",

        CXIdxEntityInfo.const.p("info")
    )

    void(
        "index_setClientEntity",

        CXIdxEntityInfo.const.p("info"),
        CXIdxClientEntity("entity")
    )

    CXIndexAction(
        "IndexAction_create",

        CXIndex("CIdx")
    )

    void(
        "IndexAction_dispose",

        CXIndexAction("action")
    )

    int(
        "indexSourceFile",

        CXIndexAction("action"),
        nullable..CXClientData("client_data"),
        IndexerCallbacks.p("index_callbacks"),
        unsigned("index_callbacks_size"),
        unsigned("index_options"),
        charUTF8.const.p("source_filename"),
        nullable..charUTF8.const.p.const.p("command_line_args"),
        AutoSize("command_line_args")..int("num_command_line_args"),
        nullable..CXUnsavedFile.p("unsaved_files"),
        AutoSize("unsaved_files")..unsigned("num_unsaved_files"),
        Check(1)..nullable..CXTranslationUnit.p("out_TU"),
        unsigned("TU_options")
    )

    int(
        "indexSourceFileFullArgv",

        CXIndexAction("action"),
        nullable..CXClientData("client_data"),
        IndexerCallbacks.p("index_callbacks"),
        unsigned("index_callbacks_size"),
        unsigned("index_options"),
        charUTF8.const.p("source_filename"),
        charUTF8.const.p.const.p("command_line_args"),
        AutoSize("command_line_args")..int("num_command_line_args"),
        nullable..CXUnsavedFile.p("unsaved_files"),
        AutoSize("unsaved_files")..unsigned("num_unsaved_files"),
        Check(1)..nullable..CXTranslationUnit.p("out_TU"),
        unsigned("TU_options")
    )

    intb(
        "indexTranslationUnit",

        CXIndexAction("action"),
        nullable..CXClientData("client_data"),
        IndexerCallbacks.p("index_callbacks"),
        unsigned("index_callbacks_size"),
        unsigned("index_options"),
        CXTranslationUnit("TU")
    )

    void(
        "indexLoc_getFileLocation",

        CXIdxLoc("loc"),
        Check(1)..nullable..CXIdxClientFile.p("indexFile"),
        Check(1)..nullable..CXFile.p("file"),
        Check(1)..nullable..unsigned.p("line"),
        Check(1)..nullable..unsigned.p("column"),
        Check(1)..nullable..unsigned.p("offset")
    )

    CXSourceLocation(
        "indexLoc_getCXSourceLocation",

        CXIdxLoc("loc")
    )

    unsignedb(
        "Type_visitFields",

        CXType("T"),
        CXFieldVisitor("visitor"),
        nullable..CXClientData("client_data")
    )

    unsignedb(
        "visitCXXBaseClasses",

        CXType("T"),
        CXFieldVisitor("visitor"),
        nullable..CXClientData("client_data")
    )

    unsignedb(
        "visitCXXMethods",

        CXType("T"),
        CXFieldVisitor("visitor"),
        nullable..CXClientData("client_data")
    )

    CXString(
        "getBinaryOperatorKindSpelling",

        CXBinaryOperatorKind("kind")
    )

    CXBinaryOperatorKind(
        "getCursorBinaryOperatorKind",

        CXCursor("cursor")
    )

    CXString(
        "getUnaryOperatorKindSpelling",

        CXUnaryOperatorKind("kind")
    )

    CXUnaryOperatorKind(
        "getCursorUnaryOperatorKind",

        CXCursor("cursor")
    )
}