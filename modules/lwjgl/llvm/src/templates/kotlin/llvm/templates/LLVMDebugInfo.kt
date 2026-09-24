/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val LLVMDebugInfo = "LLVMDebugInfo".nativeClass(
    Module.LLVM,
    prefixConstant = "LLVM",
    prefixMethod = "LLVM",
    binding = LLVM_BINDING_DELEGATE
) {
    LLVMDIFlags.values(
        "DIFlagZero".."0",
        "DIFlagPrivate",
        "DIFlagProtected",
        "DIFlagPublic",
        "DIFlagFwdDecl".."1 << 2",
        "DIFlagAppleBlock".."1 << 3",
        "DIFlagReservedBit4".."1 << 4",
        "DIFlagVirtual".."1 << 5",
        "DIFlagArtificial".."1 << 6",
        "DIFlagExplicit".."1 << 7",
        "DIFlagPrototyped".."1 << 8",
        "DIFlagObjcClassComplete".."1 << 9",
        "DIFlagObjectPointer".."1 << 10",
        "DIFlagVector".."1 << 11",
        "DIFlagStaticMember".."1 << 12",
        "DIFlagLValueReference".."1 << 13",
        "DIFlagRValueReference".."1 << 14",
        "DIFlagReserved".."1 << 15",
        "DIFlagSingleInheritance".."1 << 16",
        "DIFlagMultipleInheritance".."2 << 16",
        "DIFlagVirtualInheritance".."3 << 16",
        "DIFlagIntroducedVirtual".."1 << 18",
        "DIFlagBitField".."1 << 19",
        "DIFlagNoReturn".."1 << 20",
        "DIFlagTypePassByValue".."1 << 22",
        "DIFlagTypePassByReference".."1 << 23",
        "DIFlagEnumClass".."1 << 24",
        "DIFlagFixedEnum".."LLVMDIFlagEnumClass",
        "DIFlagThunk".."1 << 25",
        "DIFlagNonTrivial".."1 << 26",
        "DIFlagBigEndian".."1 << 27",
        "DIFlagLittleEndian".."1 << 28",
        "DIFlagIndirectVirtualBase".."(1 << 2) | (1 << 5)",
        "DIFlagAccessibility".."LLVMDIFlagPrivate | LLVMDIFlagProtected | LLVMDIFlagPublic",
        "DIFlagPtrToMemberRep".."LLVMDIFlagSingleInheritance | LLVMDIFlagMultipleInheritance | LLVMDIFlagVirtualInheritance"
    )

    LLVMDWARFSourceLanguage.values(
        "DWARFSourceLanguageC89".."0",
        "DWARFSourceLanguageC",
        "DWARFSourceLanguageAda83",
        "DWARFSourceLanguageC_plus_plus",
        "DWARFSourceLanguageCobol74",
        "DWARFSourceLanguageCobol85",
        "DWARFSourceLanguageFortran77",
        "DWARFSourceLanguageFortran90",
        "DWARFSourceLanguagePascal83",
        "DWARFSourceLanguageModula2",
        "DWARFSourceLanguageJava",
        "DWARFSourceLanguageC99",
        "DWARFSourceLanguageAda95",
        "DWARFSourceLanguageFortran95",
        "DWARFSourceLanguagePLI",
        "DWARFSourceLanguageObjC",
        "DWARFSourceLanguageObjC_plus_plus",
        "DWARFSourceLanguageUPC",
        "DWARFSourceLanguageD",
        "DWARFSourceLanguagePython",
        "DWARFSourceLanguageOpenCL",
        "DWARFSourceLanguageGo",
        "DWARFSourceLanguageModula3",
        "DWARFSourceLanguageHaskell",
        "DWARFSourceLanguageC_plus_plus_03",
        "DWARFSourceLanguageC_plus_plus_11",
        "DWARFSourceLanguageOCaml",
        "DWARFSourceLanguageRust",
        "DWARFSourceLanguageC11",
        "DWARFSourceLanguageSwift",
        "DWARFSourceLanguageJulia",
        "DWARFSourceLanguageDylan",
        "DWARFSourceLanguageC_plus_plus_14",
        "DWARFSourceLanguageFortran03",
        "DWARFSourceLanguageFortran08",
        "DWARFSourceLanguageRenderScript",
        "DWARFSourceLanguageBLISS",
        "DWARFSourceLanguageKotlin",
        "DWARFSourceLanguageZig",
        "DWARFSourceLanguageCrystal",
        "DWARFSourceLanguageC_plus_plus_17",
        "DWARFSourceLanguageC_plus_plus_20",
        "DWARFSourceLanguageC17",
        "DWARFSourceLanguageFortran18",
        "DWARFSourceLanguageAda2005",
        "DWARFSourceLanguageAda2012",
        "DWARFSourceLanguageHIP",
        "DWARFSourceLanguageAssembly",
        "DWARFSourceLanguageC_sharp",
        "DWARFSourceLanguageMojo",
        "DWARFSourceLanguageGLSL",
        "DWARFSourceLanguageGLSL_ES",
        "DWARFSourceLanguageHLSL",
        "DWARFSourceLanguageOpenCL_CPP",
        "DWARFSourceLanguageCPP_for_OpenCL",
        "DWARFSourceLanguageSYCL",
        "DWARFSourceLanguageRuby",
        "DWARFSourceLanguageMove",
        "DWARFSourceLanguageHylo",
        "DWARFSourceLanguageMetal",
        "DWARFSourceLanguageMips_Assembler",
        "DWARFSourceLanguageGOOGLE_RenderScript",
        "DWARFSourceLanguageBORLAND_Delphi"
    )

    LLVMDWARFEmissionKind.values(
        "DWARFEmissionNone".."0",
        "DWARFEmissionFull",
        "DWARFEmissionLineTablesOnly"
    )

    enum.values(
        "MDStringMetadataKind".."0",
        "ConstantAsMetadataMetadataKind",
        "LocalAsMetadataMetadataKind",
        "DistinctMDOperandPlaceholderMetadataKind",
        "MDTupleMetadataKind",
        "DILocationMetadataKind",
        "DIExpressionMetadataKind",
        "DIGlobalVariableExpressionMetadataKind",
        "GenericDINodeMetadataKind",
        "DISubrangeMetadataKind",
        "DIEnumeratorMetadataKind",
        "DIBasicTypeMetadataKind",
        "DIDerivedTypeMetadataKind",
        "DICompositeTypeMetadataKind",
        "DISubroutineTypeMetadataKind",
        "DIFileMetadataKind",
        "DICompileUnitMetadataKind",
        "DISubprogramMetadataKind",
        "DILexicalBlockMetadataKind",
        "DILexicalBlockFileMetadataKind",
        "DINamespaceMetadataKind",
        "DIModuleMetadataKind",
        "DITemplateTypeParameterMetadataKind",
        "DITemplateValueParameterMetadataKind",
        "DIGlobalVariableMetadataKind",
        "DILocalVariableMetadataKind",
        "DILabelMetadataKind",
        "DIObjCPropertyMetadataKind",
        "DIImportedEntityMetadataKind",
        "DIMacroMetadataKind",
        "DIMacroFileMetadataKind",
        "DICommonBlockMetadataKind",
        "DIStringTypeMetadataKind",
        "DIGenericSubrangeMetadataKind",
        "DIArgListMetadataKind",
        "DIAssignIDMetadataKind",
        "DISubrangeTypeMetadataKind",
        "DIFixedPointTypeMetadataKind"
    )

    LLVMChecksumKind.values(
        "CSK_MD5".."0",
        "CSK_SHA1",
        "CSK_SHA256"
    )

    LLVMDWARFMacinfoRecordType.values(
        "DWARFMacinfoRecordTypeDefine".."0x01",
        "DWARFMacinfoRecordTypeMacro".."0x02",
        "DWARFMacinfoRecordTypeStartFile".."0x03",
        "DWARFMacinfoRecordTypeEndFile".."0x04",
        "DWARFMacinfoRecordTypeVendorExt".."0xff"
    )

    unsigned_int(
        "DebugMetadataVersion",
        void()
    )

    unsigned_int(
        "GetModuleDebugMetadataVersion",

        LLVMModuleRef("Module")
    )

    LLVMBool(
        "StripModuleDebugInfo",

        LLVMModuleRef("Module")
    )

    LLVMDIBuilderRef(
        "CreateDIBuilderDisallowUnresolved",

        LLVMModuleRef("M")
    )

    LLVMDIBuilderRef(
        "CreateDIBuilder",

        LLVMModuleRef("M")
    )

    void(
        "DisposeDIBuilder",

        LLVMDIBuilderRef("Builder")
    )

    void(
        "DIBuilderFinalize",

        LLVMDIBuilderRef("Builder")
    )

    void(
        "DIBuilderFinalizeSubprogram",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Subprogram")
    )

    LLVMMetadataRef(
        "DIBuilderCreateCompileUnit",

        LLVMDIBuilderRef("Builder"),
        LLVMDWARFSourceLanguage("Lang"),
        LLVMMetadataRef("FileRef"),
        charUTF8.const.p("Producer"),
        AutoSize("Producer")..size_t("ProducerLen"),
        LLVMBool("isOptimized"),
        charUTF8.const.p("Flags"),
        AutoSize("Flags")..size_t("FlagsLen"),
        unsigned_int("RuntimeVer"),
        charUTF8.const.p("SplitName"),
        AutoSize("SplitName")..size_t("SplitNameLen"),
        LLVMDWARFEmissionKind("Kind"),
        unsigned_int("DWOId"),
        LLVMBool("SplitDebugInlining"),
        LLVMBool("DebugInfoForProfiling"),
        charUTF8.const.p("SysRoot"),
        AutoSize("SysRoot")..size_t("SysRootLen"),
        charUTF8.const.p("SDK"),
        AutoSize("SDK")..size_t("SDKLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateFile",

        LLVMDIBuilderRef("Builder"),
        charUTF8.const.p("Filename"),
        AutoSize("Filename")..size_t("FilenameLen"),
        charUTF8.const.p("Directory"),
        AutoSize("Directory")..size_t("DirectoryLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateFileWithChecksum",

        LLVMDIBuilderRef("Builder"),
        charUTF8.const.p("Filename"),
        AutoSize("Filename")..size_t("FilenameLen"),
        charUTF8.const.p("Directory"),
        AutoSize("Directory")..size_t("DirectoryLen"),
        LLVMChecksumKind("ChecksumKind"),
        char.const.p("Checksum"),
        AutoSize("Checksum")..size_t("ChecksumLen"),
        charUTF8.const.p("Source"),
        AutoSize("Source")..size_t("SourceLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateModule",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("ParentScope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        charUTF8.const.p("ConfigMacros"),
        AutoSize("ConfigMacros")..size_t("ConfigMacrosLen"),
        charUTF8.const.p("IncludePath"),
        AutoSize("IncludePath")..size_t("IncludePathLen"),
        charUTF8.const.p("APINotesFile"),
        AutoSize("APINotesFile")..size_t("APINotesFileLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateNameSpace",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("ParentScope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMBool("ExportSymbols")
    )

    LLVMMetadataRef(
        "DIBuilderCreateFunction",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        charUTF8.const.p("LinkageName"),
        AutoSize("LinkageName")..size_t("LinkageNameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNo"),
        LLVMMetadataRef("Ty"),
        LLVMBool("IsLocalToUnit"),
        LLVMBool("IsDefinition"),
        unsigned_int("ScopeLine"),
        LLVMDIFlags("Flags"),
        LLVMBool("IsOptimized")
    )

    LLVMMetadataRef(
        "DIBuilderCreateLexicalBlock",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        LLVMMetadataRef("File"),
        unsigned_int("Line"),
        unsigned_int("Column")
    )

    LLVMMetadataRef(
        "DIBuilderCreateLexicalBlockFile",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        LLVMMetadataRef("File"),
        unsigned_int("Discriminator")
    )

    LLVMMetadataRef(
        "DIBuilderCreateImportedModuleFromNamespace",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        LLVMMetadataRef("NS"),
        LLVMMetadataRef("File"),
        unsigned_int("Line")
    )

    LLVMMetadataRef(
        "DIBuilderCreateImportedModuleFromAlias",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        LLVMMetadataRef("ImportedEntity"),
        LLVMMetadataRef("File"),
        unsigned_int("Line"),
        nullable..LLVMMetadataRef.p("Elements"),
        AutoSize("Elements")..unsigned("NumElements")
    )

    LLVMMetadataRef(
        "DIBuilderCreateImportedModuleFromModule",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        LLVMMetadataRef("M"),
        LLVMMetadataRef("File"),
        unsigned_int("Line"),
        nullable..LLVMMetadataRef.p("Elements"),
        AutoSize("Elements")..unsigned("NumElements")
    )

    LLVMMetadataRef(
        "DIBuilderCreateImportedDeclaration",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        LLVMMetadataRef("Decl"),
        LLVMMetadataRef("File"),
        unsigned_int("Line"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        nullable..LLVMMetadataRef.p("Elements"),
        AutoSize("Elements")..unsigned("NumElements")
    )

    LLVMMetadataRef(
        "DIBuilderCreateDebugLocation",

        LLVMContextRef("Ctx"),
        unsigned_int("Line"),
        unsigned_int("Column"),
        LLVMMetadataRef("Scope"),
        LLVMMetadataRef("InlinedAt")
    )

    unsigned_int(
        "DILocationGetLine",

        LLVMMetadataRef("Location")
    )

    unsigned_int(
        "DILocationGetColumn",

        LLVMMetadataRef("Location")
    )

    LLVMMetadataRef(
        "DILocationGetScope",

        LLVMMetadataRef("Location")
    )

    LLVMMetadataRef(
        "DILocationGetInlinedAt",

        LLVMMetadataRef("Location")
    )

    LLVMMetadataRef(
        "DIScopeGetFile",

        LLVMMetadataRef("Scope")
    )

    charUTF8.const.p(
        "DIFileGetDirectory",

        LLVMMetadataRef("File"),
        AutoSizeResult..Check(1)..unsigned.p("Len")
    )

    charUTF8.const.p(
        "DIFileGetFilename",

        LLVMMetadataRef("File"),
        AutoSizeResult..Check(1)..unsigned.p("Len")
    )

    charUTF8.const.p(
        "DIFileGetSource",

        LLVMMetadataRef("File"),
        AutoSizeResult..Check(1)..unsigned.p("Len")
    )

    LLVMMetadataRef(
        "DIBuilderGetOrCreateTypeArray",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef.p("Data"),
        AutoSize("Data")..size_t("NumElements")
    )

    LLVMMetadataRef(
        "DIBuilderCreateSubroutineType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("File"),
        LLVMMetadataRef.p("ParameterTypes"),
        AutoSize("ParameterTypes")..unsigned_int("NumParameterTypes"),
        LLVMDIFlags("Flags")
    )

    LLVMMetadataRef(
        "DIBuilderCreateMacro",

        LLVMDIBuilderRef("Builder"),
        nullable..LLVMMetadataRef("ParentMacroFile"),
        unsigned("Line"),
        LLVMDWARFMacinfoRecordType("RecordType"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        charUTF8.const.p("Value"),
        AutoSize("Value")..size_t("ValueLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateTempMacroFile",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("ParentMacroFile"),
        unsigned("Line"),
        LLVMMetadataRef("File")
    )

    LLVMMetadataRef(
        "DIBuilderCreateEnumerator",

        LLVMDIBuilderRef("Builder"),
        char.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        int64_t("Value"),
        LLVMBool("IsUnsigned")
    )

    LLVMMetadataRef(
        "DIBuilderCreateEnumeratorOfArbitraryPrecision",

        LLVMDIBuilderRef("Builder"),
        char.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        uint64_t("SizeInBits"),
        Check("(SizeInBits + 63) / 64")..uint64_t.const.p("Words"),
        LLVMBool("IsUnsigned")
    )

    LLVMMetadataRef(
        "DIBuilderCreateEnumerationType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNumber"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        LLVMMetadataRef.p("Elements"),
        AutoSize("Elements")..unsigned_int("NumElements"),
        LLVMMetadataRef("ClassTy")
    )

    LLVMMetadataRef(
        "DIBuilderCreateUnionType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNumber"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        LLVMDIFlags("Flags"),
        LLVMMetadataRef.p("Elements"),
        AutoSize("Elements")..unsigned_int("NumElements"),
        unsigned_int("RunTimeLang"),
        charUTF8.const.p("UniqueId"),
        AutoSize("UniqueId")..size_t("UniqueIdLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateArrayType",

        LLVMDIBuilderRef("Builder"),
        uint64_t("Size"),
        uint32_t("AlignInBits"),
        LLVMMetadataRef("Ty"),
        LLVMMetadataRef.p("Subscripts"),
        AutoSize("Subscripts")..unsigned_int("NumSubscripts")
    )

    LLVMMetadataRef(
        "DIBuilderCreateSetType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        char.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned("LineNumber"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        LLVMMetadataRef("BaseTy")
    )

    LLVMMetadataRef(
        "DIBuilderCreateSubrangeType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        char.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        unsigned("LineNo"),
        LLVMMetadataRef("File"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        LLVMDIFlags("Flags"),
        LLVMMetadataRef("BaseTy"),
        LLVMMetadataRef("LowerBound"),
        LLVMMetadataRef("UpperBound"),
        LLVMMetadataRef("Stride"),
        LLVMMetadataRef("Bias")
    )

    LLVMMetadataRef(
        "DIBuilderCreateDynamicArrayType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        char.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        unsigned("LineNo"),
        LLVMMetadataRef("File"),
        uint64_t("Size"),
        uint32_t("AlignInBits"),
        LLVMMetadataRef("Ty"),
        LLVMMetadataRef.p("Subscripts"),
        AutoSize("Subscripts")..unsigned("NumSubscripts"),
        nullable..LLVMMetadataRef("DataLocation"),
        nullable..LLVMMetadataRef("Associated"),
        nullable..LLVMMetadataRef("Allocated"),
        nullable..LLVMMetadataRef("Rank"),
        LLVMMetadataRef("BitStride")
    )

    void(
        "ReplaceArrays",

        LLVMDIBuilderRef("Builder"),
        Check(1)..LLVMMetadataRef.p("T"),
        LLVMMetadataRef.p("Elements"),
        AutoSize("Elements")..unsigned("NumElements")
    )

    LLVMMetadataRef(
        "DIBuilderCreateVectorType",

        LLVMDIBuilderRef("Builder"),
        uint64_t("Size"),
        uint32_t("AlignInBits"),
        LLVMMetadataRef("Ty"),
        LLVMMetadataRef.p("Subscripts"),
        AutoSize("Subscripts")..unsigned_int("NumSubscripts")
    )

    LLVMMetadataRef(
        "DIBuilderCreateUnspecifiedType",

        LLVMDIBuilderRef("Builder"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateBasicType",

        LLVMDIBuilderRef("Builder"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        uint64_t("SizeInBits"),
        LLVMDWARFTypeEncoding("Encoding"),
        LLVMDIFlags("Flags")
    )

    LLVMMetadataRef(
        "DIBuilderCreatePointerType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("PointeeTy"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        unsigned_int("AddressSpace"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateStructType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNumber"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        LLVMDIFlags("Flags"),
        LLVMMetadataRef("DerivedFrom"),
        LLVMMetadataRef.p("Elements"),
        AutoSize("Elements")..unsigned_int("NumElements"),
        unsigned_int("RunTimeLang"),
        LLVMMetadataRef("VTableHolder"),
        charUTF8.const.p("UniqueId"),
        AutoSize("UniqueId")..size_t("UniqueIdLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateMemberType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNo"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        uint64_t("OffsetInBits"),
        LLVMDIFlags("Flags"),
        LLVMMetadataRef("Ty")
    )

    LLVMMetadataRef(
        "DIBuilderCreateStaticMemberType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNumber"),
        LLVMMetadataRef("Type"),
        LLVMDIFlags("Flags"),
        LLVMValueRef("ConstantVal"),
        uint32_t("AlignInBits")
    )

    LLVMMetadataRef(
        "DIBuilderCreateMemberPointerType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("PointeeType"),
        LLVMMetadataRef("ClassType"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        LLVMDIFlags("Flags")
    )

    LLVMMetadataRef(
        "DIBuilderCreateObjCIVar",

        LLVMDIBuilderRef("Builder"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNo"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        uint64_t("OffsetInBits"),
        LLVMDIFlags("Flags"),
        LLVMMetadataRef("Ty"),
        LLVMMetadataRef("PropertyNode")
    )

    LLVMMetadataRef(
        "DIBuilderCreateObjCProperty",

        LLVMDIBuilderRef("Builder"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNo"),
        charUTF8.const.p("GetterName"),
        AutoSize("GetterName")..size_t("GetterNameLen"),
        charUTF8.const.p("SetterName"),
        AutoSize("SetterName")..size_t("SetterNameLen"),
        unsigned_int("PropertyAttributes"),
        LLVMMetadataRef("Ty")
    )

    LLVMMetadataRef(
        "DIBuilderCreateObjectPointerType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Type"),
        LLVMBool("Implicit")
    )

    LLVMMetadataRef(
        "DIBuilderCreateQualifiedType",

        LLVMDIBuilderRef("Builder"),
        unsigned_int("Tag"),
        LLVMMetadataRef("Type")
    )

    LLVMMetadataRef(
        "DIBuilderCreateReferenceType",

        LLVMDIBuilderRef("Builder"),
        unsigned_int("Tag"),
        LLVMMetadataRef("Type")
    )

    LLVMMetadataRef(
        "DIBuilderCreateNullPtrType",

        LLVMDIBuilderRef("Builder")
    )

    LLVMMetadataRef(
        "DIBuilderCreateTypedef",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Type"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNo"),
        LLVMMetadataRef("Scope"),
        uint32_t("AlignInBits")
    )

    LLVMMetadataRef(
        "DIBuilderCreateInheritance",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Ty"),
        LLVMMetadataRef("BaseTy"),
        uint64_t("BaseOffset"),
        uint32_t("VBPtrOffset"),
        LLVMDIFlags("Flags")
    )

    LLVMMetadataRef(
        "DIBuilderCreateForwardDecl",

        LLVMDIBuilderRef("Builder"),
        unsigned_int("Tag"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("Scope"),
        LLVMMetadataRef("File"),
        unsigned_int("Line"),
        unsigned_int("RuntimeLang"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        charUTF8.const.p("UniqueIdentifier"),
        AutoSize("UniqueIdentifier")..size_t("UniqueIdentifierLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateReplaceableCompositeType",

        LLVMDIBuilderRef("Builder"),
        unsigned_int("Tag"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("Scope"),
        LLVMMetadataRef("File"),
        unsigned_int("Line"),
        unsigned_int("RuntimeLang"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        LLVMDIFlags("Flags"),
        charUTF8.const.p("UniqueIdentifier"),
        AutoSize("UniqueIdentifier")..size_t("UniqueIdentifierLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateBitFieldMemberType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNumber"),
        uint64_t("SizeInBits"),
        uint64_t("OffsetInBits"),
        uint64_t("StorageOffsetInBits"),
        LLVMDIFlags("Flags"),
        LLVMMetadataRef("Type")
    )

    LLVMMetadataRef(
        "DIBuilderCreateClassType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNumber"),
        uint64_t("SizeInBits"),
        uint32_t("AlignInBits"),
        uint64_t("OffsetInBits"),
        LLVMDIFlags("Flags"),
        LLVMMetadataRef("DerivedFrom"),
        LLVMMetadataRef.p("Elements"),
        AutoSize("Elements")..unsigned_int("NumElements"),
        LLVMMetadataRef("VTableHolder"),
        LLVMMetadataRef("TemplateParamsNode"),
        charUTF8.const.p("UniqueIdentifier"),
        AutoSize("UniqueIdentifier")..size_t("UniqueIdentifierLen")
    )

    LLVMMetadataRef(
        "DIBuilderCreateArtificialType",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Type")
    )

    charUTF8.const.p(
        "DITypeGetName",

        LLVMMetadataRef("DType"),
        AutoSizeResult..size_t.p("Length")
    )

    uint64_t(
        "DITypeGetSizeInBits",

        LLVMMetadataRef("DType")
    )

    uint64_t(
        "DITypeGetOffsetInBits",

        LLVMMetadataRef("DType")
    )

    uint32_t(
        "DITypeGetAlignInBits",

        LLVMMetadataRef("DType")
    )

    unsigned_int(
        "DITypeGetLine",

        LLVMMetadataRef("DType")
    )

    LLVMDIFlags(
        "DITypeGetFlags",

        LLVMMetadataRef("DType")
    )

    LLVMMetadataRef(
        "DIBuilderGetOrCreateSubrange",

        LLVMDIBuilderRef("Builder"),
        int64_t("LowerBound"),
        int64_t("Count")
    )

    LLVMMetadataRef(
        "DIBuilderGetOrCreateArray",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef.p("Data"),
        AutoSize("Data")..size_t("NumElements")
    )

    LLVMMetadataRef(
        "DIBuilderCreateExpression",

        LLVMDIBuilderRef("Builder"),
        uint64_t.p("Addr"),
        AutoSize("Addr")..size_t("Length")
    )

    LLVMMetadataRef(
        "DIBuilderCreateConstantValueExpression",

        LLVMDIBuilderRef("Builder"),
        uint64_t("Value")
    )

    LLVMMetadataRef(
        "DIBuilderCreateGlobalVariableExpression",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        charUTF8.const.p("Linkage"),
        AutoSize("Linkage")..size_t("LinkLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNo"),
        LLVMMetadataRef("Ty"),
        LLVMBool("LocalToUnit"),
        LLVMMetadataRef("Expr"),
        LLVMMetadataRef("Decl"),
        uint32_t("AlignInBits")
    )

    uint16_t(
        "GetDINodeTag",

        LLVMMetadataRef("MD")
    )

    LLVMMetadataRef(
        "DIGlobalVariableExpressionGetVariable",

        LLVMMetadataRef("GVE")
    )

    LLVMMetadataRef(
        "DIGlobalVariableExpressionGetExpression",

        LLVMMetadataRef("GVE")
    )

    LLVMMetadataRef(
        "DIVariableGetFile",

        LLVMMetadataRef("Var")
    )

    LLVMMetadataRef(
        "DIVariableGetScope",

        LLVMMetadataRef("Var")
    )

    unsigned(
        "DIVariableGetLine",

        LLVMMetadataRef("Var")
    )

    LLVMMetadataRef(
        "TemporaryMDNode",

        LLVMContextRef("Ctx"),
        LLVMMetadataRef.p("Data"),
        AutoSize("Data")..size_t("NumElements")
    )

    void(
        "DisposeTemporaryMDNode",

        LLVMMetadataRef("TempNode")
    )

    void(
        "MetadataReplaceAllUsesWith",

        LLVMMetadataRef("TempTargetMetadata"),
        LLVMMetadataRef("Replacement")
    )

    LLVMMetadataRef(
        "DIBuilderCreateTempGlobalVariableFwdDecl",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        charUTF8.const.p("Linkage"),
        AutoSize("Linkage")..size_t("LnkLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNo"),
        LLVMMetadataRef("Ty"),
        LLVMBool("LocalToUnit"),
        LLVMMetadataRef("Decl"),
        uint32_t("AlignInBits")
    )

    DeprecatedFunction..LLVMValueRef(
        "DIBuilderInsertDeclareBefore",

        LLVMDIBuilderRef("Builder"),
        LLVMValueRef("Storage"),
        LLVMMetadataRef("VarInfo"),
        LLVMMetadataRef("Expr"),
        LLVMMetadataRef("DebugLoc"),
        LLVMValueRef("Instr")
    )

    DeprecatedFunction..LLVMValueRef(
        "DIBuilderInsertDeclareAtEnd",

        LLVMDIBuilderRef("Builder"),
        LLVMValueRef("Storage"),
        LLVMMetadataRef("VarInfo"),
        LLVMMetadataRef("Expr"),
        LLVMMetadataRef("DebugLoc"),
        LLVMBasicBlockRef("Block")
    )

    DeprecatedFunction..LLVMValueRef(
        "DIBuilderInsertDbgValueBefore",

        LLVMDIBuilderRef("Builder"),
        LLVMValueRef("Val"),
        LLVMMetadataRef("VarInfo"),
        LLVMMetadataRef("Expr"),
        LLVMMetadataRef("DebugLoc"),
        LLVMValueRef("Instr")
    )

    DeprecatedFunction..LLVMValueRef(
        "DIBuilderInsertDbgValueAtEnd",

        LLVMDIBuilderRef("Builder"),
        LLVMValueRef("Val"),
        LLVMMetadataRef("VarInfo"),
        LLVMMetadataRef("Expr"),
        LLVMMetadataRef("DebugLoc"),
        LLVMBasicBlockRef("Block")
    )

    LLVMDbgRecordRef(
        "DIBuilderInsertDeclareRecordBefore",

        LLVMDIBuilderRef("Builder"),
        LLVMValueRef("Storage"),
        LLVMMetadataRef("VarInfo"),
        LLVMMetadataRef("Expr"),
        LLVMMetadataRef("DebugLoc"),
        LLVMValueRef("Instr")
    )

    LLVMDbgRecordRef(
        "DIBuilderInsertDeclareRecordAtEnd",

        LLVMDIBuilderRef("Builder"),
        LLVMValueRef("Storage"),
        LLVMMetadataRef("VarInfo"),
        LLVMMetadataRef("Expr"),
        LLVMMetadataRef("DebugLoc"),
        LLVMBasicBlockRef("Block")
    )

    LLVMDbgRecordRef(
        "DIBuilderInsertDbgValueRecordBefore",

        LLVMDIBuilderRef("Builder"),
        LLVMValueRef("Val"),
        LLVMMetadataRef("VarInfo"),
        LLVMMetadataRef("Expr"),
        LLVMMetadataRef("DebugLoc"),
        LLVMValueRef("Instr")
    )

    LLVMDbgRecordRef(
        "DIBuilderInsertDbgValueRecordAtEnd",

        LLVMDIBuilderRef("Builder"),
        LLVMValueRef("Val"),
        LLVMMetadataRef("VarInfo"),
        LLVMMetadataRef("Expr"),
        LLVMMetadataRef("DebugLoc"),
        LLVMBasicBlockRef("Block")
    )

    LLVMMetadataRef(
        "DIBuilderCreateAutoVariable",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNo"),
        LLVMMetadataRef("Ty"),
        LLVMBool("AlwaysPreserve"),
        LLVMDIFlags("Flags"),
        uint32_t("AlignInBits")
    )

    LLVMMetadataRef(
        "DIBuilderCreateParameterVariable",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Scope"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        unsigned_int("ArgNo"),
        LLVMMetadataRef("File"),
        unsigned_int("LineNo"),
        LLVMMetadataRef("Ty"),
        LLVMBool("AlwaysPreserve"),
        LLVMDIFlags("Flags")
    )

    LLVMMetadataRef(
        "GetSubprogram",

        LLVMValueRef("Func")
    )

    void(
        "SetSubprogram",

        LLVMValueRef("Func"),
        LLVMMetadataRef("SP")
    )

    unsigned(
        "DISubprogramGetLine",

        LLVMMetadataRef("Subprogram")
    )

    void(
        "DISubprogramReplaceType",

        LLVMMetadataRef("Subprogram"),
        LLVMMetadataRef("SubroutineType")
    )

    unsigned(
        "InstructionGetDebugLoc",

        LLVMValueRef("Inst")
    )

    void(
        "InstructionSetDebugLoc",

        LLVMValueRef("Inst"),
        nullable..LLVMMetadataRef("Loc")
    )

    LLVMMetadataRef(
        "DIBuilderCreateLabel",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("Context"),
        charUTF8.const.p("Name"),
        AutoSize("Name")..size_t("NameLen"),
        LLVMMetadataRef("File"),
        unsigned("LineNo"),
        LLVMBool("AlwaysPreserve")
    )

    LLVMDbgRecordRef(
        "DIBuilderInsertLabelBefore",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("LabelInfo"),
        LLVMMetadataRef("Location"),
        LLVMValueRef("InsertBefore")
    )

    LLVMDbgRecordRef(
        "DIBuilderInsertLabelAtEnd",

        LLVMDIBuilderRef("Builder"),
        LLVMMetadataRef("LabelInfo"),
        LLVMMetadataRef("Location"),
        LLVMBasicBlockRef("InsertAtEnd")
    )

    LLVMMetadataKind(
        "GetMetadataKind",

        LLVMMetadataRef("Metadata")
    )
}