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

public class LLVMDebugInfo {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        int DebugMetadataVersion();
        int GetModuleDebugMetadataVersion(@FFMPointer long Module);
        @FFMBooleanInt boolean StripModuleDebugInfo(@FFMPointer long Module);
        @FFMPointer long CreateDIBuilderDisallowUnresolved(@FFMPointer long M);
        @FFMPointer long CreateDIBuilder(@FFMPointer long M);
        void DisposeDIBuilder(@FFMPointer long Builder);
        void DIBuilderFinalize(@FFMPointer long Builder);
        void DIBuilderFinalizeSubprogram(@FFMPointer long Builder, @FFMPointer long Subprogram);
        @FFMPointer long DIBuilderCreateCompileUnit(@FFMPointer long Builder, @FFMUnsigned int Lang, @FFMPointer long FileRef, @FFMPointer long Producer, long ProducerLen, @FFMBooleanInt boolean isOptimized, @FFMPointer long Flags, long FlagsLen, @FFMUnsigned int RuntimeVer, @FFMPointer long SplitName, long SplitNameLen, @FFMUnsigned int Kind, @FFMUnsigned int DWOId, @FFMBooleanInt boolean SplitDebugInlining, @FFMBooleanInt boolean DebugInfoForProfiling, @FFMPointer long SysRoot, long SysRootLen, @FFMPointer long SDK, long SDKLen);
        @FFMPointer long DIBuilderCreateFile(@FFMPointer long Builder, @FFMPointer long Filename, long FilenameLen, @FFMPointer long Directory, long DirectoryLen);
        @FFMPointer long DIBuilderCreateFileWithChecksum(@FFMPointer long Builder, @FFMPointer long Filename, long FilenameLen, @FFMPointer long Directory, long DirectoryLen, @FFMUnsigned int ChecksumKind, @FFMPointer long Checksum, long ChecksumLen, @FFMPointer long Source, long SourceLen);
        @FFMPointer long DIBuilderCreateModule(@FFMPointer long Builder, @FFMPointer long ParentScope, @FFMPointer long Name, long NameLen, @FFMPointer long ConfigMacros, long ConfigMacrosLen, @FFMPointer long IncludePath, long IncludePathLen, @FFMPointer long APINotesFile, long APINotesFileLen);
        @FFMPointer long DIBuilderCreateNameSpace(@FFMPointer long Builder, @FFMPointer long ParentScope, @FFMPointer long Name, long NameLen, @FFMBooleanInt boolean ExportSymbols);
        @FFMPointer long DIBuilderCreateFunction(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long LinkageName, long LinkageNameLen, @FFMPointer long File, @FFMUnsigned int LineNo, @FFMPointer long Ty, @FFMBooleanInt boolean IsLocalToUnit, @FFMBooleanInt boolean IsDefinition, @FFMUnsigned int ScopeLine, @FFMUnsigned int Flags, @FFMBooleanInt boolean IsOptimized);
        @FFMPointer long DIBuilderCreateLexicalBlock(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long File, @FFMUnsigned int Line, @FFMUnsigned int Column);
        @FFMPointer long DIBuilderCreateLexicalBlockFile(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long File, @FFMUnsigned int Discriminator);
        @FFMPointer long DIBuilderCreateImportedModuleFromNamespace(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long NS, @FFMPointer long File, @FFMUnsigned int Line);
        @FFMPointer long DIBuilderCreateImportedModuleFromAlias(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long ImportedEntity, @FFMPointer long File, @FFMUnsigned int Line, @FFMNullable @FFMPointer long Elements, @FFMUnsigned int NumElements);
        @FFMPointer long DIBuilderCreateImportedModuleFromModule(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long M, @FFMPointer long File, @FFMUnsigned int Line, @FFMNullable @FFMPointer long Elements, @FFMUnsigned int NumElements);
        @FFMPointer long DIBuilderCreateImportedDeclaration(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Decl, @FFMPointer long File, @FFMUnsigned int Line, @FFMPointer long Name, long NameLen, @FFMNullable @FFMPointer long Elements, @FFMUnsigned int NumElements);
        @FFMPointer long DIBuilderCreateDebugLocation(@FFMPointer long Ctx, @FFMUnsigned int Line, @FFMUnsigned int Column, @FFMPointer long Scope, @FFMPointer long InlinedAt);
        int DILocationGetLine(@FFMPointer long Location);
        int DILocationGetColumn(@FFMPointer long Location);
        @FFMPointer long DILocationGetScope(@FFMPointer long Location);
        @FFMPointer long DILocationGetInlinedAt(@FFMPointer long Location);
        @FFMPointer long DIScopeGetFile(@FFMPointer long Scope);
        @FFMPointer long DIFileGetDirectory(@FFMPointer long File, @FFMPointer long Len);
        @FFMPointer long DIFileGetFilename(@FFMPointer long File, @FFMPointer long Len);
        @FFMPointer long DIFileGetSource(@FFMPointer long File, @FFMPointer long Len);
        @FFMPointer long DIBuilderGetOrCreateTypeArray(@FFMPointer long Builder, @FFMPointer long Data, long NumElements);
        @FFMPointer long DIBuilderCreateSubroutineType(@FFMPointer long Builder, @FFMPointer long File, @FFMPointer long ParameterTypes, @FFMUnsigned int NumParameterTypes, @FFMUnsigned int Flags);
        @FFMPointer long DIBuilderCreateMacro(@FFMPointer long Builder, @FFMNullable @FFMPointer long ParentMacroFile, @FFMUnsigned int Line, @FFMUnsigned int RecordType, @FFMPointer long Name, long NameLen, @FFMPointer long Value, long ValueLen);
        @FFMPointer long DIBuilderCreateTempMacroFile(@FFMPointer long Builder, @FFMPointer long ParentMacroFile, @FFMUnsigned int Line, @FFMPointer long File);
        @FFMPointer long DIBuilderCreateEnumerator(@FFMPointer long Builder, @FFMPointer long Name, long NameLen, long Value, @FFMBooleanInt boolean IsUnsigned);
        @FFMPointer long DIBuilderCreateEnumeratorOfArbitraryPrecision(@FFMPointer long Builder, @FFMPointer long Name, long NameLen, long SizeInBits, @FFMPointer long Words, @FFMBooleanInt boolean IsUnsigned);
        @FFMPointer long DIBuilderCreateEnumerationType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNumber, long SizeInBits, @FFMUnsigned int AlignInBits, @FFMPointer long Elements, @FFMUnsigned int NumElements, @FFMPointer long ClassTy);
        @FFMPointer long DIBuilderCreateUnionType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNumber, long SizeInBits, @FFMUnsigned int AlignInBits, @FFMUnsigned int Flags, @FFMPointer long Elements, @FFMUnsigned int NumElements, @FFMUnsigned int RunTimeLang, @FFMPointer long UniqueId, long UniqueIdLen);
        @FFMPointer long DIBuilderCreateArrayType(@FFMPointer long Builder, long Size, @FFMUnsigned int AlignInBits, @FFMPointer long Ty, @FFMPointer long Subscripts, @FFMUnsigned int NumSubscripts);
        @FFMPointer long DIBuilderCreateSetType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNumber, long SizeInBits, @FFMUnsigned int AlignInBits, @FFMPointer long BaseTy);
        @FFMPointer long DIBuilderCreateSubrangeType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMUnsigned int LineNo, @FFMPointer long File, long SizeInBits, @FFMUnsigned int AlignInBits, @FFMUnsigned int Flags, @FFMPointer long BaseTy, @FFMPointer long LowerBound, @FFMPointer long UpperBound, @FFMPointer long Stride, @FFMPointer long Bias);
        @FFMPointer long DIBuilderCreateDynamicArrayType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMUnsigned int LineNo, @FFMPointer long File, long Size, @FFMUnsigned int AlignInBits, @FFMPointer long Ty, @FFMPointer long Subscripts, @FFMUnsigned int NumSubscripts, @FFMNullable @FFMPointer long DataLocation, @FFMNullable @FFMPointer long Associated, @FFMNullable @FFMPointer long Allocated, @FFMNullable @FFMPointer long Rank, @FFMPointer long BitStride);
        void ReplaceArrays(@FFMPointer long Builder, @FFMPointer long T, @FFMPointer long Elements, @FFMUnsigned int NumElements);
        @FFMPointer long DIBuilderCreateVectorType(@FFMPointer long Builder, long Size, @FFMUnsigned int AlignInBits, @FFMPointer long Ty, @FFMPointer long Subscripts, @FFMUnsigned int NumSubscripts);
        @FFMPointer long DIBuilderCreateUnspecifiedType(@FFMPointer long Builder, @FFMPointer long Name, long NameLen);
        @FFMPointer long DIBuilderCreateBasicType(@FFMPointer long Builder, @FFMPointer long Name, long NameLen, long SizeInBits, @FFMUnsigned int Encoding, @FFMUnsigned int Flags);
        @FFMPointer long DIBuilderCreatePointerType(@FFMPointer long Builder, @FFMPointer long PointeeTy, long SizeInBits, @FFMUnsigned int AlignInBits, @FFMUnsigned int AddressSpace, @FFMPointer long Name, long NameLen);
        @FFMPointer long DIBuilderCreateStructType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNumber, long SizeInBits, @FFMUnsigned int AlignInBits, @FFMUnsigned int Flags, @FFMPointer long DerivedFrom, @FFMPointer long Elements, @FFMUnsigned int NumElements, @FFMUnsigned int RunTimeLang, @FFMPointer long VTableHolder, @FFMPointer long UniqueId, long UniqueIdLen);
        @FFMPointer long DIBuilderCreateMemberType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNo, long SizeInBits, @FFMUnsigned int AlignInBits, long OffsetInBits, @FFMUnsigned int Flags, @FFMPointer long Ty);
        @FFMPointer long DIBuilderCreateStaticMemberType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNumber, @FFMPointer long Type, @FFMUnsigned int Flags, @FFMPointer long ConstantVal, @FFMUnsigned int AlignInBits);
        @FFMPointer long DIBuilderCreateMemberPointerType(@FFMPointer long Builder, @FFMPointer long PointeeType, @FFMPointer long ClassType, long SizeInBits, @FFMUnsigned int AlignInBits, @FFMUnsigned int Flags);
        @FFMPointer long DIBuilderCreateObjCIVar(@FFMPointer long Builder, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNo, long SizeInBits, @FFMUnsigned int AlignInBits, long OffsetInBits, @FFMUnsigned int Flags, @FFMPointer long Ty, @FFMPointer long PropertyNode);
        @FFMPointer long DIBuilderCreateObjCProperty(@FFMPointer long Builder, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNo, @FFMPointer long GetterName, long GetterNameLen, @FFMPointer long SetterName, long SetterNameLen, @FFMUnsigned int PropertyAttributes, @FFMPointer long Ty);
        @FFMPointer long DIBuilderCreateObjectPointerType(@FFMPointer long Builder, @FFMPointer long Type, @FFMBooleanInt boolean Implicit);
        @FFMPointer long DIBuilderCreateQualifiedType(@FFMPointer long Builder, @FFMUnsigned int Tag, @FFMPointer long Type);
        @FFMPointer long DIBuilderCreateReferenceType(@FFMPointer long Builder, @FFMUnsigned int Tag, @FFMPointer long Type);
        @FFMPointer long DIBuilderCreateNullPtrType(@FFMPointer long Builder);
        @FFMPointer long DIBuilderCreateTypedef(@FFMPointer long Builder, @FFMPointer long Type, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNo, @FFMPointer long Scope, @FFMUnsigned int AlignInBits);
        @FFMPointer long DIBuilderCreateInheritance(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long BaseTy, long BaseOffset, @FFMUnsigned int VBPtrOffset, @FFMUnsigned int Flags);
        @FFMPointer long DIBuilderCreateForwardDecl(@FFMPointer long Builder, @FFMUnsigned int Tag, @FFMPointer long Name, long NameLen, @FFMPointer long Scope, @FFMPointer long File, @FFMUnsigned int Line, @FFMUnsigned int RuntimeLang, long SizeInBits, @FFMUnsigned int AlignInBits, @FFMPointer long UniqueIdentifier, long UniqueIdentifierLen);
        @FFMPointer long DIBuilderCreateReplaceableCompositeType(@FFMPointer long Builder, @FFMUnsigned int Tag, @FFMPointer long Name, long NameLen, @FFMPointer long Scope, @FFMPointer long File, @FFMUnsigned int Line, @FFMUnsigned int RuntimeLang, long SizeInBits, @FFMUnsigned int AlignInBits, @FFMUnsigned int Flags, @FFMPointer long UniqueIdentifier, long UniqueIdentifierLen);
        @FFMPointer long DIBuilderCreateBitFieldMemberType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNumber, long SizeInBits, long OffsetInBits, long StorageOffsetInBits, @FFMUnsigned int Flags, @FFMPointer long Type);
        @FFMPointer long DIBuilderCreateClassType(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNumber, long SizeInBits, @FFMUnsigned int AlignInBits, long OffsetInBits, @FFMUnsigned int Flags, @FFMPointer long DerivedFrom, @FFMPointer long Elements, @FFMUnsigned int NumElements, @FFMPointer long VTableHolder, @FFMPointer long TemplateParamsNode, @FFMPointer long UniqueIdentifier, long UniqueIdentifierLen);
        @FFMPointer long DIBuilderCreateArtificialType(@FFMPointer long Builder, @FFMPointer long Type);
        @FFMPointer long DITypeGetName(@FFMPointer long DType, @FFMPointer long Length);
        long DITypeGetSizeInBits(@FFMPointer long DType);
        long DITypeGetOffsetInBits(@FFMPointer long DType);
        int DITypeGetAlignInBits(@FFMPointer long DType);
        int DITypeGetLine(@FFMPointer long DType);
        int DITypeGetFlags(@FFMPointer long DType);
        @FFMPointer long DIBuilderGetOrCreateSubrange(@FFMPointer long Builder, long LowerBound, long Count);
        @FFMPointer long DIBuilderGetOrCreateArray(@FFMPointer long Builder, @FFMPointer long Data, long NumElements);
        @FFMPointer long DIBuilderCreateExpression(@FFMPointer long Builder, @FFMPointer long Addr, long Length);
        @FFMPointer long DIBuilderCreateConstantValueExpression(@FFMPointer long Builder, long Value);
        @FFMPointer long DIBuilderCreateGlobalVariableExpression(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long Linkage, long LinkLen, @FFMPointer long File, @FFMUnsigned int LineNo, @FFMPointer long Ty, @FFMBooleanInt boolean LocalToUnit, @FFMPointer long Expr, @FFMPointer long Decl, @FFMUnsigned int AlignInBits);
        short GetDINodeTag(@FFMPointer long MD);
        @FFMPointer long DIGlobalVariableExpressionGetVariable(@FFMPointer long GVE);
        @FFMPointer long DIGlobalVariableExpressionGetExpression(@FFMPointer long GVE);
        @FFMPointer long DIVariableGetFile(@FFMPointer long Var);
        @FFMPointer long DIVariableGetScope(@FFMPointer long Var);
        int DIVariableGetLine(@FFMPointer long Var);
        @FFMPointer long TemporaryMDNode(@FFMPointer long Ctx, @FFMPointer long Data, long NumElements);
        void DisposeTemporaryMDNode(@FFMPointer long TempNode);
        void MetadataReplaceAllUsesWith(@FFMPointer long TempTargetMetadata, @FFMPointer long Replacement);
        @FFMPointer long DIBuilderCreateTempGlobalVariableFwdDecl(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long Linkage, long LnkLen, @FFMPointer long File, @FFMUnsigned int LineNo, @FFMPointer long Ty, @FFMBooleanInt boolean LocalToUnit, @FFMPointer long Decl, @FFMUnsigned int AlignInBits);
        @FFMPointer long DIBuilderInsertDeclareBefore(@FFMPointer long Builder, @FFMPointer long Storage, @FFMPointer long VarInfo, @FFMPointer long Expr, @FFMPointer long DebugLoc, @FFMPointer long Instr);
        @FFMPointer long DIBuilderInsertDeclareAtEnd(@FFMPointer long Builder, @FFMPointer long Storage, @FFMPointer long VarInfo, @FFMPointer long Expr, @FFMPointer long DebugLoc, @FFMPointer long Block);
        @FFMPointer long DIBuilderInsertDbgValueBefore(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long VarInfo, @FFMPointer long Expr, @FFMPointer long DebugLoc, @FFMPointer long Instr);
        @FFMPointer long DIBuilderInsertDbgValueAtEnd(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long VarInfo, @FFMPointer long Expr, @FFMPointer long DebugLoc, @FFMPointer long Block);
        @FFMPointer long DIBuilderInsertDeclareRecordBefore(@FFMPointer long Builder, @FFMPointer long Storage, @FFMPointer long VarInfo, @FFMPointer long Expr, @FFMPointer long DebugLoc, @FFMPointer long Instr);
        @FFMPointer long DIBuilderInsertDeclareRecordAtEnd(@FFMPointer long Builder, @FFMPointer long Storage, @FFMPointer long VarInfo, @FFMPointer long Expr, @FFMPointer long DebugLoc, @FFMPointer long Block);
        @FFMPointer long DIBuilderInsertDbgValueRecordBefore(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long VarInfo, @FFMPointer long Expr, @FFMPointer long DebugLoc, @FFMPointer long Instr);
        @FFMPointer long DIBuilderInsertDbgValueRecordAtEnd(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long VarInfo, @FFMPointer long Expr, @FFMPointer long DebugLoc, @FFMPointer long Block);
        @FFMPointer long DIBuilderCreateAutoVariable(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNo, @FFMPointer long Ty, @FFMBooleanInt boolean AlwaysPreserve, @FFMUnsigned int Flags, @FFMUnsigned int AlignInBits);
        @FFMPointer long DIBuilderCreateParameterVariable(@FFMPointer long Builder, @FFMPointer long Scope, @FFMPointer long Name, long NameLen, @FFMUnsigned int ArgNo, @FFMPointer long File, @FFMUnsigned int LineNo, @FFMPointer long Ty, @FFMBooleanInt boolean AlwaysPreserve, @FFMUnsigned int Flags);
        @FFMPointer long GetSubprogram(@FFMPointer long Func);
        void SetSubprogram(@FFMPointer long Func, @FFMPointer long SP);
        int DISubprogramGetLine(@FFMPointer long Subprogram);
        void DISubprogramReplaceType(@FFMPointer long Subprogram, @FFMPointer long SubroutineType);
        int InstructionGetDebugLoc(@FFMPointer long Inst);
        void InstructionSetDebugLoc(@FFMPointer long Inst, @FFMNullable @FFMPointer long Loc);
        @FFMPointer long DIBuilderCreateLabel(@FFMPointer long Builder, @FFMPointer long Context, @FFMPointer long Name, long NameLen, @FFMPointer long File, @FFMUnsigned int LineNo, @FFMBooleanInt boolean AlwaysPreserve);
        @FFMPointer long DIBuilderInsertLabelBefore(@FFMPointer long Builder, @FFMPointer long LabelInfo, @FFMPointer long Location, @FFMPointer long InsertBefore);
        @FFMPointer long DIBuilderInsertLabelAtEnd(@FFMPointer long Builder, @FFMPointer long LabelInfo, @FFMPointer long Location, @FFMPointer long InsertAtEnd);
        int GetMetadataKind(@FFMPointer long Metadata);
    }

    public static final int
        LLVMDIFlagZero                = 0,
        LLVMDIFlagPrivate             = 1,
        LLVMDIFlagProtected           = 2,
        LLVMDIFlagPublic              = 3,
        LLVMDIFlagFwdDecl             = 1 << 2,
        LLVMDIFlagAppleBlock          = 1 << 3,
        LLVMDIFlagReservedBit4        = 1 << 4,
        LLVMDIFlagVirtual             = 1 << 5,
        LLVMDIFlagArtificial          = 1 << 6,
        LLVMDIFlagExplicit            = 1 << 7,
        LLVMDIFlagPrototyped          = 1 << 8,
        LLVMDIFlagObjcClassComplete   = 1 << 9,
        LLVMDIFlagObjectPointer       = 1 << 10,
        LLVMDIFlagVector              = 1 << 11,
        LLVMDIFlagStaticMember        = 1 << 12,
        LLVMDIFlagLValueReference     = 1 << 13,
        LLVMDIFlagRValueReference     = 1 << 14,
        LLVMDIFlagReserved            = 1 << 15,
        LLVMDIFlagSingleInheritance   = 1 << 16,
        LLVMDIFlagMultipleInheritance = 2 << 16,
        LLVMDIFlagVirtualInheritance  = 3 << 16,
        LLVMDIFlagIntroducedVirtual   = 1 << 18,
        LLVMDIFlagBitField            = 1 << 19,
        LLVMDIFlagNoReturn            = 1 << 20,
        LLVMDIFlagTypePassByValue     = 1 << 22,
        LLVMDIFlagTypePassByReference = 1 << 23,
        LLVMDIFlagEnumClass           = 1 << 24,
        LLVMDIFlagFixedEnum           = LLVMDIFlagEnumClass,
        LLVMDIFlagThunk               = 1 << 25,
        LLVMDIFlagNonTrivial          = 1 << 26,
        LLVMDIFlagBigEndian           = 1 << 27,
        LLVMDIFlagLittleEndian        = 1 << 28,
        LLVMDIFlagIndirectVirtualBase = (1 << 2) | (1 << 5),
        LLVMDIFlagAccessibility       = LLVMDIFlagPrivate | LLVMDIFlagProtected | LLVMDIFlagPublic,
        LLVMDIFlagPtrToMemberRep      = LLVMDIFlagSingleInheritance | LLVMDIFlagMultipleInheritance | LLVMDIFlagVirtualInheritance;

    public static final int
        LLVMDWARFSourceLanguageC89                 = 0,
        LLVMDWARFSourceLanguageC                   = 1,
        LLVMDWARFSourceLanguageAda83               = 2,
        LLVMDWARFSourceLanguageC_plus_plus         = 3,
        LLVMDWARFSourceLanguageCobol74             = 4,
        LLVMDWARFSourceLanguageCobol85             = 5,
        LLVMDWARFSourceLanguageFortran77           = 6,
        LLVMDWARFSourceLanguageFortran90           = 7,
        LLVMDWARFSourceLanguagePascal83            = 8,
        LLVMDWARFSourceLanguageModula2             = 9,
        LLVMDWARFSourceLanguageJava                = 10,
        LLVMDWARFSourceLanguageC99                 = 11,
        LLVMDWARFSourceLanguageAda95               = 12,
        LLVMDWARFSourceLanguageFortran95           = 13,
        LLVMDWARFSourceLanguagePLI                 = 14,
        LLVMDWARFSourceLanguageObjC                = 15,
        LLVMDWARFSourceLanguageObjC_plus_plus      = 16,
        LLVMDWARFSourceLanguageUPC                 = 17,
        LLVMDWARFSourceLanguageD                   = 18,
        LLVMDWARFSourceLanguagePython              = 19,
        LLVMDWARFSourceLanguageOpenCL              = 20,
        LLVMDWARFSourceLanguageGo                  = 21,
        LLVMDWARFSourceLanguageModula3             = 22,
        LLVMDWARFSourceLanguageHaskell             = 23,
        LLVMDWARFSourceLanguageC_plus_plus_03      = 24,
        LLVMDWARFSourceLanguageC_plus_plus_11      = 25,
        LLVMDWARFSourceLanguageOCaml               = 26,
        LLVMDWARFSourceLanguageRust                = 27,
        LLVMDWARFSourceLanguageC11                 = 28,
        LLVMDWARFSourceLanguageSwift               = 29,
        LLVMDWARFSourceLanguageJulia               = 30,
        LLVMDWARFSourceLanguageDylan               = 31,
        LLVMDWARFSourceLanguageC_plus_plus_14      = 32,
        LLVMDWARFSourceLanguageFortran03           = 33,
        LLVMDWARFSourceLanguageFortran08           = 34,
        LLVMDWARFSourceLanguageRenderScript        = 35,
        LLVMDWARFSourceLanguageBLISS               = 36,
        LLVMDWARFSourceLanguageKotlin              = 37,
        LLVMDWARFSourceLanguageZig                 = 38,
        LLVMDWARFSourceLanguageCrystal             = 39,
        LLVMDWARFSourceLanguageC_plus_plus_17      = 40,
        LLVMDWARFSourceLanguageC_plus_plus_20      = 41,
        LLVMDWARFSourceLanguageC17                 = 42,
        LLVMDWARFSourceLanguageFortran18           = 43,
        LLVMDWARFSourceLanguageAda2005             = 44,
        LLVMDWARFSourceLanguageAda2012             = 45,
        LLVMDWARFSourceLanguageHIP                 = 46,
        LLVMDWARFSourceLanguageAssembly            = 47,
        LLVMDWARFSourceLanguageC_sharp             = 48,
        LLVMDWARFSourceLanguageMojo                = 49,
        LLVMDWARFSourceLanguageGLSL                = 50,
        LLVMDWARFSourceLanguageGLSL_ES             = 51,
        LLVMDWARFSourceLanguageHLSL                = 52,
        LLVMDWARFSourceLanguageOpenCL_CPP          = 53,
        LLVMDWARFSourceLanguageCPP_for_OpenCL      = 54,
        LLVMDWARFSourceLanguageSYCL                = 55,
        LLVMDWARFSourceLanguageRuby                = 56,
        LLVMDWARFSourceLanguageMove                = 57,
        LLVMDWARFSourceLanguageHylo                = 58,
        LLVMDWARFSourceLanguageMetal               = 59,
        LLVMDWARFSourceLanguageMips_Assembler      = 60,
        LLVMDWARFSourceLanguageGOOGLE_RenderScript = 61,
        LLVMDWARFSourceLanguageBORLAND_Delphi      = 62;

    public static final int
        LLVMDWARFEmissionNone           = 0,
        LLVMDWARFEmissionFull           = 1,
        LLVMDWARFEmissionLineTablesOnly = 2;

    public static final int
        LLVMMDStringMetadataKind                     = 0,
        LLVMConstantAsMetadataMetadataKind           = 1,
        LLVMLocalAsMetadataMetadataKind              = 2,
        LLVMDistinctMDOperandPlaceholderMetadataKind = 3,
        LLVMMDTupleMetadataKind                      = 4,
        LLVMDILocationMetadataKind                   = 5,
        LLVMDIExpressionMetadataKind                 = 6,
        LLVMDIGlobalVariableExpressionMetadataKind   = 7,
        LLVMGenericDINodeMetadataKind                = 8,
        LLVMDISubrangeMetadataKind                   = 9,
        LLVMDIEnumeratorMetadataKind                 = 10,
        LLVMDIBasicTypeMetadataKind                  = 11,
        LLVMDIDerivedTypeMetadataKind                = 12,
        LLVMDICompositeTypeMetadataKind              = 13,
        LLVMDISubroutineTypeMetadataKind             = 14,
        LLVMDIFileMetadataKind                       = 15,
        LLVMDICompileUnitMetadataKind                = 16,
        LLVMDISubprogramMetadataKind                 = 17,
        LLVMDILexicalBlockMetadataKind               = 18,
        LLVMDILexicalBlockFileMetadataKind           = 19,
        LLVMDINamespaceMetadataKind                  = 20,
        LLVMDIModuleMetadataKind                     = 21,
        LLVMDITemplateTypeParameterMetadataKind      = 22,
        LLVMDITemplateValueParameterMetadataKind     = 23,
        LLVMDIGlobalVariableMetadataKind             = 24,
        LLVMDILocalVariableMetadataKind              = 25,
        LLVMDILabelMetadataKind                      = 26,
        LLVMDIObjCPropertyMetadataKind               = 27,
        LLVMDIImportedEntityMetadataKind             = 28,
        LLVMDIMacroMetadataKind                      = 29,
        LLVMDIMacroFileMetadataKind                  = 30,
        LLVMDICommonBlockMetadataKind                = 31,
        LLVMDIStringTypeMetadataKind                 = 32,
        LLVMDIGenericSubrangeMetadataKind            = 33,
        LLVMDIArgListMetadataKind                    = 34,
        LLVMDIAssignIDMetadataKind                   = 35,
        LLVMDISubrangeTypeMetadataKind               = 36,
        LLVMDIFixedPointTypeMetadataKind             = 37;

    public static final int
        LLVMCSK_MD5    = 0,
        LLVMCSK_SHA1   = 1,
        LLVMCSK_SHA256 = 2;

    public static final int
        LLVMDWARFMacinfoRecordTypeDefine    = 0x01,
        LLVMDWARFMacinfoRecordTypeMacro     = 0x02,
        LLVMDWARFMacinfoRecordTypeStartFile = 0x03,
        LLVMDWARFMacinfoRecordTypeEndFile   = 0x04,
        LLVMDWARFMacinfoRecordTypeVendorExt = 0xff;

    protected LLVMDebugInfo() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMDebugMetadataVersion ] ---

    /** {@code unsigned int LLVMDebugMetadataVersion(void)} */
    public static @NativeType("unsigned int") int LLVMDebugMetadataVersion() {
        return $.DebugMetadataVersion();
    }

    // --- [ LLVMGetModuleDebugMetadataVersion ] ---

    /** {@code unsigned int LLVMGetModuleDebugMetadataVersion(LLVMModuleRef Module)} */
    public static @NativeType("unsigned int") int LLVMGetModuleDebugMetadataVersion(@NativeType("LLVMModuleRef") long Module) {
        return $.GetModuleDebugMetadataVersion(Module);
    }

    // --- [ LLVMStripModuleDebugInfo ] ---

    /** {@code LLVMBool LLVMStripModuleDebugInfo(LLVMModuleRef Module)} */
    public static @NativeType("LLVMBool") boolean LLVMStripModuleDebugInfo(@NativeType("LLVMModuleRef") long Module) {
        return $.StripModuleDebugInfo(Module);
    }

    // --- [ LLVMCreateDIBuilderDisallowUnresolved ] ---

    /** {@code LLVMDIBuilderRef LLVMCreateDIBuilderDisallowUnresolved(LLVMModuleRef M)} */
    public static @NativeType("LLVMDIBuilderRef") long LLVMCreateDIBuilderDisallowUnresolved(@NativeType("LLVMModuleRef") long M) {
        return $.CreateDIBuilderDisallowUnresolved(M);
    }

    // --- [ LLVMCreateDIBuilder ] ---

    /** {@code LLVMDIBuilderRef LLVMCreateDIBuilder(LLVMModuleRef M)} */
    public static @NativeType("LLVMDIBuilderRef") long LLVMCreateDIBuilder(@NativeType("LLVMModuleRef") long M) {
        return $.CreateDIBuilder(M);
    }

    // --- [ LLVMDisposeDIBuilder ] ---

    /** {@code void LLVMDisposeDIBuilder(LLVMDIBuilderRef Builder)} */
    public static void LLVMDisposeDIBuilder(@NativeType("LLVMDIBuilderRef") long Builder) {
        $.DisposeDIBuilder(Builder);
    }

    // --- [ LLVMDIBuilderFinalize ] ---

    /** {@code void LLVMDIBuilderFinalize(LLVMDIBuilderRef Builder)} */
    public static void LLVMDIBuilderFinalize(@NativeType("LLVMDIBuilderRef") long Builder) {
        $.DIBuilderFinalize(Builder);
    }

    // --- [ LLVMDIBuilderFinalizeSubprogram ] ---

    /** {@code void LLVMDIBuilderFinalizeSubprogram(LLVMDIBuilderRef Builder, LLVMMetadataRef Subprogram)} */
    public static void LLVMDIBuilderFinalizeSubprogram(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Subprogram) {
        $.DIBuilderFinalizeSubprogram(Builder, Subprogram);
    }

    // --- [ LLVMDIBuilderCreateCompileUnit ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateCompileUnit(LLVMDIBuilderRef Builder, LLVMDWARFSourceLanguage Lang, LLVMMetadataRef FileRef, char const * Producer, size_t ProducerLen, LLVMBool isOptimized, char const * Flags, size_t FlagsLen, unsigned int RuntimeVer, char const * SplitName, size_t SplitNameLen, LLVMDWARFEmissionKind Kind, unsigned int DWOId, LLVMBool SplitDebugInlining, LLVMBool DebugInfoForProfiling, char const * SysRoot, size_t SysRootLen, char const * SDK, size_t SDKLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateCompileUnit(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMDWARFSourceLanguage") int Lang, @NativeType("LLVMMetadataRef") long FileRef, @NativeType("char const *") ByteBuffer Producer, @NativeType("LLVMBool") boolean isOptimized, @NativeType("char const *") ByteBuffer Flags, @NativeType("unsigned int") int RuntimeVer, @NativeType("char const *") ByteBuffer SplitName, @NativeType("LLVMDWARFEmissionKind") int Kind, @NativeType("unsigned int") int DWOId, @NativeType("LLVMBool") boolean SplitDebugInlining, @NativeType("LLVMBool") boolean DebugInfoForProfiling, @NativeType("char const *") ByteBuffer SysRoot, @NativeType("char const *") ByteBuffer SDK) {
        return $.DIBuilderCreateCompileUnit(Builder, Lang, FileRef, memAddress(Producer), (long)Producer.remaining(), isOptimized, memAddress(Flags), (long)Flags.remaining(), RuntimeVer, memAddress(SplitName), (long)SplitName.remaining(), Kind, DWOId, SplitDebugInlining, DebugInfoForProfiling, memAddress(SysRoot), (long)SysRoot.remaining(), memAddress(SDK), (long)SDK.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateCompileUnit(LLVMDIBuilderRef Builder, LLVMDWARFSourceLanguage Lang, LLVMMetadataRef FileRef, char const * Producer, size_t ProducerLen, LLVMBool isOptimized, char const * Flags, size_t FlagsLen, unsigned int RuntimeVer, char const * SplitName, size_t SplitNameLen, LLVMDWARFEmissionKind Kind, unsigned int DWOId, LLVMBool SplitDebugInlining, LLVMBool DebugInfoForProfiling, char const * SysRoot, size_t SysRootLen, char const * SDK, size_t SDKLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateCompileUnit(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMDWARFSourceLanguage") int Lang, @NativeType("LLVMMetadataRef") long FileRef, @NativeType("char const *") CharSequence Producer, @NativeType("LLVMBool") boolean isOptimized, @NativeType("char const *") CharSequence Flags, @NativeType("unsigned int") int RuntimeVer, @NativeType("char const *") CharSequence SplitName, @NativeType("LLVMDWARFEmissionKind") int Kind, @NativeType("unsigned int") int DWOId, @NativeType("LLVMBool") boolean SplitDebugInlining, @NativeType("LLVMBool") boolean DebugInfoForProfiling, @NativeType("char const *") CharSequence SysRoot, @NativeType("char const *") CharSequence SDK) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var ProducerEncodedLength = stack.nUTF8(Producer, false);
            var ProducerEncoded = stack.getPointerAddress();
            var FlagsEncodedLength = stack.nUTF8(Flags, false);
            var FlagsEncoded = stack.getPointerAddress();
            var SplitNameEncodedLength = stack.nUTF8(SplitName, false);
            var SplitNameEncoded = stack.getPointerAddress();
            var SysRootEncodedLength = stack.nUTF8(SysRoot, false);
            var SysRootEncoded = stack.getPointerAddress();
            var SDKEncodedLength = stack.nUTF8(SDK, false);
            var SDKEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateCompileUnit(Builder, Lang, FileRef, ProducerEncoded, ProducerEncodedLength, isOptimized, FlagsEncoded, FlagsEncodedLength, RuntimeVer, SplitNameEncoded, SplitNameEncodedLength, Kind, DWOId, SplitDebugInlining, DebugInfoForProfiling, SysRootEncoded, SysRootEncodedLength, SDKEncoded, SDKEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateFile ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateFile(LLVMDIBuilderRef Builder, char const * Filename, size_t FilenameLen, char const * Directory, size_t DirectoryLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateFile(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") ByteBuffer Filename, @NativeType("char const *") ByteBuffer Directory) {
        return $.DIBuilderCreateFile(Builder, memAddress(Filename), (long)Filename.remaining(), memAddress(Directory), (long)Directory.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateFile(LLVMDIBuilderRef Builder, char const * Filename, size_t FilenameLen, char const * Directory, size_t DirectoryLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateFile(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") CharSequence Filename, @NativeType("char const *") CharSequence Directory) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var FilenameEncodedLength = stack.nUTF8(Filename, false);
            var FilenameEncoded = stack.getPointerAddress();
            var DirectoryEncodedLength = stack.nUTF8(Directory, false);
            var DirectoryEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateFile(Builder, FilenameEncoded, FilenameEncodedLength, DirectoryEncoded, DirectoryEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateFileWithChecksum ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateFileWithChecksum(LLVMDIBuilderRef Builder, char const * Filename, size_t FilenameLen, char const * Directory, size_t DirectoryLen, LLVMChecksumKind ChecksumKind, char const * Checksum, size_t ChecksumLen, char const * Source, size_t SourceLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateFileWithChecksum(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") ByteBuffer Filename, @NativeType("char const *") ByteBuffer Directory, @NativeType("LLVMChecksumKind") int ChecksumKind, @NativeType("char const *") ByteBuffer Checksum, @NativeType("char const *") ByteBuffer Source) {
        return $.DIBuilderCreateFileWithChecksum(Builder, memAddress(Filename), (long)Filename.remaining(), memAddress(Directory), (long)Directory.remaining(), ChecksumKind, memAddress(Checksum), (long)Checksum.remaining(), memAddress(Source), (long)Source.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateFileWithChecksum(LLVMDIBuilderRef Builder, char const * Filename, size_t FilenameLen, char const * Directory, size_t DirectoryLen, LLVMChecksumKind ChecksumKind, char const * Checksum, size_t ChecksumLen, char const * Source, size_t SourceLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateFileWithChecksum(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") CharSequence Filename, @NativeType("char const *") CharSequence Directory, @NativeType("LLVMChecksumKind") int ChecksumKind, @NativeType("char const *") ByteBuffer Checksum, @NativeType("char const *") CharSequence Source) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var FilenameEncodedLength = stack.nUTF8(Filename, false);
            var FilenameEncoded = stack.getPointerAddress();
            var DirectoryEncodedLength = stack.nUTF8(Directory, false);
            var DirectoryEncoded = stack.getPointerAddress();
            var SourceEncodedLength = stack.nUTF8(Source, false);
            var SourceEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateFileWithChecksum(Builder, FilenameEncoded, FilenameEncodedLength, DirectoryEncoded, DirectoryEncodedLength, ChecksumKind, memAddress(Checksum), (long)Checksum.remaining(), SourceEncoded, SourceEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateModule ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateModule(LLVMDIBuilderRef Builder, LLVMMetadataRef ParentScope, char const * Name, size_t NameLen, char const * ConfigMacros, size_t ConfigMacrosLen, char const * IncludePath, size_t IncludePathLen, char const * APINotesFile, size_t APINotesFileLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateModule(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long ParentScope, @NativeType("char const *") ByteBuffer Name, @NativeType("char const *") ByteBuffer ConfigMacros, @NativeType("char const *") ByteBuffer IncludePath, @NativeType("char const *") ByteBuffer APINotesFile) {
        return $.DIBuilderCreateModule(Builder, ParentScope, memAddress(Name), (long)Name.remaining(), memAddress(ConfigMacros), (long)ConfigMacros.remaining(), memAddress(IncludePath), (long)IncludePath.remaining(), memAddress(APINotesFile), (long)APINotesFile.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateModule(LLVMDIBuilderRef Builder, LLVMMetadataRef ParentScope, char const * Name, size_t NameLen, char const * ConfigMacros, size_t ConfigMacrosLen, char const * IncludePath, size_t IncludePathLen, char const * APINotesFile, size_t APINotesFileLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateModule(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long ParentScope, @NativeType("char const *") CharSequence Name, @NativeType("char const *") CharSequence ConfigMacros, @NativeType("char const *") CharSequence IncludePath, @NativeType("char const *") CharSequence APINotesFile) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var ConfigMacrosEncodedLength = stack.nUTF8(ConfigMacros, false);
            var ConfigMacrosEncoded = stack.getPointerAddress();
            var IncludePathEncodedLength = stack.nUTF8(IncludePath, false);
            var IncludePathEncoded = stack.getPointerAddress();
            var APINotesFileEncodedLength = stack.nUTF8(APINotesFile, false);
            var APINotesFileEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateModule(Builder, ParentScope, NameEncoded, NameEncodedLength, ConfigMacrosEncoded, ConfigMacrosEncodedLength, IncludePathEncoded, IncludePathEncodedLength, APINotesFileEncoded, APINotesFileEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateNameSpace ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateNameSpace(LLVMDIBuilderRef Builder, LLVMMetadataRef ParentScope, char const * Name, size_t NameLen, LLVMBool ExportSymbols)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateNameSpace(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long ParentScope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMBool") boolean ExportSymbols) {
        return $.DIBuilderCreateNameSpace(Builder, ParentScope, memAddress(Name), (long)Name.remaining(), ExportSymbols);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateNameSpace(LLVMDIBuilderRef Builder, LLVMMetadataRef ParentScope, char const * Name, size_t NameLen, LLVMBool ExportSymbols)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateNameSpace(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long ParentScope, @NativeType("char const *") CharSequence Name, @NativeType("LLVMBool") boolean ExportSymbols) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateNameSpace(Builder, ParentScope, NameEncoded, NameEncodedLength, ExportSymbols);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateFunction ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateFunction(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, char const * LinkageName, size_t LinkageNameLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool IsLocalToUnit, LLVMBool IsDefinition, unsigned int ScopeLine, LLVMDIFlags Flags, LLVMBool IsOptimized)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateFunction(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("char const *") ByteBuffer LinkageName, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean IsLocalToUnit, @NativeType("LLVMBool") boolean IsDefinition, @NativeType("unsigned int") int ScopeLine, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMBool") boolean IsOptimized) {
        return $.DIBuilderCreateFunction(Builder, Scope, memAddress(Name), (long)Name.remaining(), memAddress(LinkageName), (long)LinkageName.remaining(), File, LineNo, Ty, IsLocalToUnit, IsDefinition, ScopeLine, Flags, IsOptimized);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateFunction(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, char const * LinkageName, size_t LinkageNameLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool IsLocalToUnit, LLVMBool IsDefinition, unsigned int ScopeLine, LLVMDIFlags Flags, LLVMBool IsOptimized)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateFunction(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("char const *") CharSequence LinkageName, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean IsLocalToUnit, @NativeType("LLVMBool") boolean IsDefinition, @NativeType("unsigned int") int ScopeLine, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMBool") boolean IsOptimized) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var LinkageNameEncodedLength = stack.nUTF8(LinkageName, false);
            var LinkageNameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateFunction(Builder, Scope, NameEncoded, NameEncodedLength, LinkageNameEncoded, LinkageNameEncodedLength, File, LineNo, Ty, IsLocalToUnit, IsDefinition, ScopeLine, Flags, IsOptimized);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateLexicalBlock ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateLexicalBlock(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, LLVMMetadataRef File, unsigned int Line, unsigned int Column)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateLexicalBlock(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line, @NativeType("unsigned int") int Column) {
        return $.DIBuilderCreateLexicalBlock(Builder, Scope, File, Line, Column);
    }

    // --- [ LLVMDIBuilderCreateLexicalBlockFile ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateLexicalBlockFile(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, LLVMMetadataRef File, unsigned int Discriminator)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateLexicalBlockFile(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Discriminator) {
        return $.DIBuilderCreateLexicalBlockFile(Builder, Scope, File, Discriminator);
    }

    // --- [ LLVMDIBuilderCreateImportedModuleFromNamespace ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateImportedModuleFromNamespace(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, LLVMMetadataRef NS, LLVMMetadataRef File, unsigned int Line)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateImportedModuleFromNamespace(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long NS, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line) {
        return $.DIBuilderCreateImportedModuleFromNamespace(Builder, Scope, NS, File, Line);
    }

    // --- [ LLVMDIBuilderCreateImportedModuleFromAlias ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateImportedModuleFromAlias(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, LLVMMetadataRef ImportedEntity, LLVMMetadataRef File, unsigned int Line, LLVMMetadataRef * Elements, unsigned NumElements)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateImportedModuleFromAlias(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long ImportedEntity, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line, @Nullable @NativeType("LLVMMetadataRef *") PointerBuffer Elements) {
        return $.DIBuilderCreateImportedModuleFromAlias(Builder, Scope, ImportedEntity, File, Line, memAddressSafe(Elements), remainingSafe(Elements));
    }

    // --- [ LLVMDIBuilderCreateImportedModuleFromModule ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateImportedModuleFromModule(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, LLVMMetadataRef M, LLVMMetadataRef File, unsigned int Line, LLVMMetadataRef * Elements, unsigned NumElements)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateImportedModuleFromModule(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long M, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line, @Nullable @NativeType("LLVMMetadataRef *") PointerBuffer Elements) {
        return $.DIBuilderCreateImportedModuleFromModule(Builder, Scope, M, File, Line, memAddressSafe(Elements), remainingSafe(Elements));
    }

    // --- [ LLVMDIBuilderCreateImportedDeclaration ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateImportedDeclaration(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, LLVMMetadataRef Decl, LLVMMetadataRef File, unsigned int Line, char const * Name, size_t NameLen, LLVMMetadataRef * Elements, unsigned NumElements)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateImportedDeclaration(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long Decl, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line, @NativeType("char const *") ByteBuffer Name, @Nullable @NativeType("LLVMMetadataRef *") PointerBuffer Elements) {
        return $.DIBuilderCreateImportedDeclaration(Builder, Scope, Decl, File, Line, memAddress(Name), (long)Name.remaining(), memAddressSafe(Elements), remainingSafe(Elements));
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateImportedDeclaration(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, LLVMMetadataRef Decl, LLVMMetadataRef File, unsigned int Line, char const * Name, size_t NameLen, LLVMMetadataRef * Elements, unsigned NumElements)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateImportedDeclaration(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long Decl, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line, @NativeType("char const *") CharSequence Name, @Nullable @NativeType("LLVMMetadataRef *") PointerBuffer Elements) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateImportedDeclaration(Builder, Scope, Decl, File, Line, NameEncoded, NameEncodedLength, memAddressSafe(Elements), remainingSafe(Elements));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateDebugLocation ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateDebugLocation(LLVMContextRef Ctx, unsigned int Line, unsigned int Column, LLVMMetadataRef Scope, LLVMMetadataRef InlinedAt)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateDebugLocation(@NativeType("LLVMContextRef") long Ctx, @NativeType("unsigned int") int Line, @NativeType("unsigned int") int Column, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long InlinedAt) {
        return $.DIBuilderCreateDebugLocation(Ctx, Line, Column, Scope, InlinedAt);
    }

    // --- [ LLVMDILocationGetLine ] ---

    /** {@code unsigned int LLVMDILocationGetLine(LLVMMetadataRef Location)} */
    public static @NativeType("unsigned int") int LLVMDILocationGetLine(@NativeType("LLVMMetadataRef") long Location) {
        return $.DILocationGetLine(Location);
    }

    // --- [ LLVMDILocationGetColumn ] ---

    /** {@code unsigned int LLVMDILocationGetColumn(LLVMMetadataRef Location)} */
    public static @NativeType("unsigned int") int LLVMDILocationGetColumn(@NativeType("LLVMMetadataRef") long Location) {
        return $.DILocationGetColumn(Location);
    }

    // --- [ LLVMDILocationGetScope ] ---

    /** {@code LLVMMetadataRef LLVMDILocationGetScope(LLVMMetadataRef Location)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDILocationGetScope(@NativeType("LLVMMetadataRef") long Location) {
        return $.DILocationGetScope(Location);
    }

    // --- [ LLVMDILocationGetInlinedAt ] ---

    /** {@code LLVMMetadataRef LLVMDILocationGetInlinedAt(LLVMMetadataRef Location)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDILocationGetInlinedAt(@NativeType("LLVMMetadataRef") long Location) {
        return $.DILocationGetInlinedAt(Location);
    }

    // --- [ LLVMDIScopeGetFile ] ---

    /** {@code LLVMMetadataRef LLVMDIScopeGetFile(LLVMMetadataRef Scope)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIScopeGetFile(@NativeType("LLVMMetadataRef") long Scope) {
        return $.DIScopeGetFile(Scope);
    }

    // --- [ LLVMDIFileGetDirectory ] ---

    /** {@code char const * LLVMDIFileGetDirectory(LLVMMetadataRef File, unsigned * Len)} */
    public static @Nullable @NativeType("char const *") String LLVMDIFileGetDirectory(@NativeType("LLVMMetadataRef") long File) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocInt(1);
            var __result = $.DIFileGetDirectory(File, memAddress(Len));
            return memUTF8Safe(__result, Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIFileGetFilename ] ---

    /** {@code char const * LLVMDIFileGetFilename(LLVMMetadataRef File, unsigned * Len)} */
    public static @Nullable @NativeType("char const *") String LLVMDIFileGetFilename(@NativeType("LLVMMetadataRef") long File) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocInt(1);
            var __result = $.DIFileGetFilename(File, memAddress(Len));
            return memUTF8Safe(__result, Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIFileGetSource ] ---

    /** {@code char const * LLVMDIFileGetSource(LLVMMetadataRef File, unsigned * Len)} */
    public static @Nullable @NativeType("char const *") String LLVMDIFileGetSource(@NativeType("LLVMMetadataRef") long File) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocInt(1);
            var __result = $.DIFileGetSource(File, memAddress(Len));
            return memUTF8Safe(__result, Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderGetOrCreateTypeArray ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderGetOrCreateTypeArray(LLVMDIBuilderRef Builder, LLVMMetadataRef * Data, size_t NumElements)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderGetOrCreateTypeArray(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef *") PointerBuffer Data) {
        return $.DIBuilderGetOrCreateTypeArray(Builder, memAddress(Data), (long)Data.remaining());
    }

    // --- [ LLVMDIBuilderCreateSubroutineType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateSubroutineType(LLVMDIBuilderRef Builder, LLVMMetadataRef File, LLVMMetadataRef * ParameterTypes, unsigned int NumParameterTypes, LLVMDIFlags Flags)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateSubroutineType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long File, @NativeType("LLVMMetadataRef *") PointerBuffer ParameterTypes, @NativeType("LLVMDIFlags") int Flags) {
        return $.DIBuilderCreateSubroutineType(Builder, File, memAddress(ParameterTypes), ParameterTypes.remaining(), Flags);
    }

    // --- [ LLVMDIBuilderCreateMacro ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateMacro(LLVMDIBuilderRef Builder, LLVMMetadataRef ParentMacroFile, unsigned Line, LLVMDWARFMacinfoRecordType RecordType, char const * Name, size_t NameLen, char const * Value, size_t ValueLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateMacro(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long ParentMacroFile, @NativeType("unsigned") int Line, @NativeType("LLVMDWARFMacinfoRecordType") int RecordType, @NativeType("char const *") ByteBuffer Name, @NativeType("char const *") ByteBuffer Value) {
        return $.DIBuilderCreateMacro(Builder, ParentMacroFile, Line, RecordType, memAddress(Name), (long)Name.remaining(), memAddress(Value), (long)Value.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateMacro(LLVMDIBuilderRef Builder, LLVMMetadataRef ParentMacroFile, unsigned Line, LLVMDWARFMacinfoRecordType RecordType, char const * Name, size_t NameLen, char const * Value, size_t ValueLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateMacro(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long ParentMacroFile, @NativeType("unsigned") int Line, @NativeType("LLVMDWARFMacinfoRecordType") int RecordType, @NativeType("char const *") CharSequence Name, @NativeType("char const *") CharSequence Value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var ValueEncodedLength = stack.nUTF8(Value, false);
            var ValueEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateMacro(Builder, ParentMacroFile, Line, RecordType, NameEncoded, NameEncodedLength, ValueEncoded, ValueEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateTempMacroFile ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateTempMacroFile(LLVMDIBuilderRef Builder, LLVMMetadataRef ParentMacroFile, unsigned Line, LLVMMetadataRef File)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateTempMacroFile(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long ParentMacroFile, @NativeType("unsigned") int Line, @NativeType("LLVMMetadataRef") long File) {
        return $.DIBuilderCreateTempMacroFile(Builder, ParentMacroFile, Line, File);
    }

    // --- [ LLVMDIBuilderCreateEnumerator ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateEnumerator(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen, int64_t Value, LLVMBool IsUnsigned)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateEnumerator(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") ByteBuffer Name, @NativeType("int64_t") long Value, @NativeType("LLVMBool") boolean IsUnsigned) {
        return $.DIBuilderCreateEnumerator(Builder, memAddress(Name), (long)Name.remaining(), Value, IsUnsigned);
    }

    // --- [ LLVMDIBuilderCreateEnumeratorOfArbitraryPrecision ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateEnumeratorOfArbitraryPrecision(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen, uint64_t SizeInBits, uint64_t const * Words, LLVMBool IsUnsigned)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateEnumeratorOfArbitraryPrecision(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") ByteBuffer Name, @NativeType("uint64_t") long SizeInBits, @NativeType("uint64_t const *") LongBuffer Words, @NativeType("LLVMBool") boolean IsUnsigned) {
        if (CHECKS) {
            check(Words, (SizeInBits + 63) / 64);
        }
        return $.DIBuilderCreateEnumeratorOfArbitraryPrecision(Builder, memAddress(Name), (long)Name.remaining(), SizeInBits, memAddress(Words), IsUnsigned);
    }

    // --- [ LLVMDIBuilderCreateEnumerationType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateEnumerationType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint32_t AlignInBits, LLVMMetadataRef * Elements, unsigned int NumElements, LLVMMetadataRef ClassTy)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateEnumerationType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMMetadataRef *") PointerBuffer Elements, @NativeType("LLVMMetadataRef") long ClassTy) {
        return $.DIBuilderCreateEnumerationType(Builder, Scope, memAddress(Name), (long)Name.remaining(), File, LineNumber, SizeInBits, AlignInBits, memAddress(Elements), Elements.remaining(), ClassTy);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateEnumerationType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint32_t AlignInBits, LLVMMetadataRef * Elements, unsigned int NumElements, LLVMMetadataRef ClassTy)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateEnumerationType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMMetadataRef *") PointerBuffer Elements, @NativeType("LLVMMetadataRef") long ClassTy) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateEnumerationType(Builder, Scope, NameEncoded, NameEncodedLength, File, LineNumber, SizeInBits, AlignInBits, memAddress(Elements), Elements.remaining(), ClassTy);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateUnionType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateUnionType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint32_t AlignInBits, LLVMDIFlags Flags, LLVMMetadataRef * Elements, unsigned int NumElements, unsigned int RunTimeLang, char const * UniqueId, size_t UniqueIdLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateUnionType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef *") PointerBuffer Elements, @NativeType("unsigned int") int RunTimeLang, @NativeType("char const *") ByteBuffer UniqueId) {
        return $.DIBuilderCreateUnionType(Builder, Scope, memAddress(Name), (long)Name.remaining(), File, LineNumber, SizeInBits, AlignInBits, Flags, memAddress(Elements), Elements.remaining(), RunTimeLang, memAddress(UniqueId), (long)UniqueId.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateUnionType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint32_t AlignInBits, LLVMDIFlags Flags, LLVMMetadataRef * Elements, unsigned int NumElements, unsigned int RunTimeLang, char const * UniqueId, size_t UniqueIdLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateUnionType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef *") PointerBuffer Elements, @NativeType("unsigned int") int RunTimeLang, @NativeType("char const *") CharSequence UniqueId) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var UniqueIdEncodedLength = stack.nUTF8(UniqueId, false);
            var UniqueIdEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateUnionType(Builder, Scope, NameEncoded, NameEncodedLength, File, LineNumber, SizeInBits, AlignInBits, Flags, memAddress(Elements), Elements.remaining(), RunTimeLang, UniqueIdEncoded, UniqueIdEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateArrayType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateArrayType(LLVMDIBuilderRef Builder, uint64_t Size, uint32_t AlignInBits, LLVMMetadataRef Ty, LLVMMetadataRef * Subscripts, unsigned int NumSubscripts)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateArrayType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("uint64_t") long Size, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMMetadataRef *") PointerBuffer Subscripts) {
        return $.DIBuilderCreateArrayType(Builder, Size, AlignInBits, Ty, memAddress(Subscripts), Subscripts.remaining());
    }

    // --- [ LLVMDIBuilderCreateSetType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateSetType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned LineNumber, uint64_t SizeInBits, uint32_t AlignInBits, LLVMMetadataRef BaseTy)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateSetType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMMetadataRef") long BaseTy) {
        return $.DIBuilderCreateSetType(Builder, Scope, memAddress(Name), (long)Name.remaining(), File, LineNumber, SizeInBits, AlignInBits, BaseTy);
    }

    // --- [ LLVMDIBuilderCreateSubrangeType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateSubrangeType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, unsigned LineNo, LLVMMetadataRef File, uint64_t SizeInBits, uint32_t AlignInBits, LLVMDIFlags Flags, LLVMMetadataRef BaseTy, LLVMMetadataRef LowerBound, LLVMMetadataRef UpperBound, LLVMMetadataRef Stride, LLVMMetadataRef Bias)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateSubrangeType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("unsigned") int LineNo, @NativeType("LLVMMetadataRef") long File, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long BaseTy, @NativeType("LLVMMetadataRef") long LowerBound, @NativeType("LLVMMetadataRef") long UpperBound, @NativeType("LLVMMetadataRef") long Stride, @NativeType("LLVMMetadataRef") long Bias) {
        return $.DIBuilderCreateSubrangeType(Builder, Scope, memAddress(Name), (long)Name.remaining(), LineNo, File, SizeInBits, AlignInBits, Flags, BaseTy, LowerBound, UpperBound, Stride, Bias);
    }

    // --- [ LLVMDIBuilderCreateDynamicArrayType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateDynamicArrayType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, unsigned LineNo, LLVMMetadataRef File, uint64_t Size, uint32_t AlignInBits, LLVMMetadataRef Ty, LLVMMetadataRef * Subscripts, unsigned NumSubscripts, LLVMMetadataRef DataLocation, LLVMMetadataRef Associated, LLVMMetadataRef Allocated, LLVMMetadataRef Rank, LLVMMetadataRef BitStride)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateDynamicArrayType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("unsigned") int LineNo, @NativeType("LLVMMetadataRef") long File, @NativeType("uint64_t") long Size, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMMetadataRef *") PointerBuffer Subscripts, @NativeType("LLVMMetadataRef") long DataLocation, @NativeType("LLVMMetadataRef") long Associated, @NativeType("LLVMMetadataRef") long Allocated, @NativeType("LLVMMetadataRef") long Rank, @NativeType("LLVMMetadataRef") long BitStride) {
        return $.DIBuilderCreateDynamicArrayType(Builder, Scope, memAddress(Name), (long)Name.remaining(), LineNo, File, Size, AlignInBits, Ty, memAddress(Subscripts), Subscripts.remaining(), DataLocation, Associated, Allocated, Rank, BitStride);
    }

    // --- [ LLVMReplaceArrays ] ---

    /** {@code void LLVMReplaceArrays(LLVMDIBuilderRef Builder, LLVMMetadataRef * T, LLVMMetadataRef * Elements, unsigned NumElements)} */
    public static void LLVMReplaceArrays(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef *") PointerBuffer T, @NativeType("LLVMMetadataRef *") PointerBuffer Elements) {
        if (CHECKS) {
            check(T, 1);
        }
        $.ReplaceArrays(Builder, memAddress(T), memAddress(Elements), Elements.remaining());
    }

    // --- [ LLVMDIBuilderCreateVectorType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateVectorType(LLVMDIBuilderRef Builder, uint64_t Size, uint32_t AlignInBits, LLVMMetadataRef Ty, LLVMMetadataRef * Subscripts, unsigned int NumSubscripts)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateVectorType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("uint64_t") long Size, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMMetadataRef *") PointerBuffer Subscripts) {
        return $.DIBuilderCreateVectorType(Builder, Size, AlignInBits, Ty, memAddress(Subscripts), Subscripts.remaining());
    }

    // --- [ LLVMDIBuilderCreateUnspecifiedType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateUnspecifiedType(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateUnspecifiedType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") ByteBuffer Name) {
        return $.DIBuilderCreateUnspecifiedType(Builder, memAddress(Name), (long)Name.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateUnspecifiedType(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateUnspecifiedType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateUnspecifiedType(Builder, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateBasicType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateBasicType(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen, uint64_t SizeInBits, LLVMDWARFTypeEncoding Encoding, LLVMDIFlags Flags)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateBasicType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") ByteBuffer Name, @NativeType("uint64_t") long SizeInBits, @NativeType("LLVMDWARFTypeEncoding") int Encoding, @NativeType("LLVMDIFlags") int Flags) {
        return $.DIBuilderCreateBasicType(Builder, memAddress(Name), (long)Name.remaining(), SizeInBits, Encoding, Flags);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateBasicType(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen, uint64_t SizeInBits, LLVMDWARFTypeEncoding Encoding, LLVMDIFlags Flags)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateBasicType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") CharSequence Name, @NativeType("uint64_t") long SizeInBits, @NativeType("LLVMDWARFTypeEncoding") int Encoding, @NativeType("LLVMDIFlags") int Flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateBasicType(Builder, NameEncoded, NameEncodedLength, SizeInBits, Encoding, Flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreatePointerType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreatePointerType(LLVMDIBuilderRef Builder, LLVMMetadataRef PointeeTy, uint64_t SizeInBits, uint32_t AlignInBits, unsigned int AddressSpace, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreatePointerType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long PointeeTy, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("unsigned int") int AddressSpace, @NativeType("char const *") ByteBuffer Name) {
        return $.DIBuilderCreatePointerType(Builder, PointeeTy, SizeInBits, AlignInBits, AddressSpace, memAddress(Name), (long)Name.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreatePointerType(LLVMDIBuilderRef Builder, LLVMMetadataRef PointeeTy, uint64_t SizeInBits, uint32_t AlignInBits, unsigned int AddressSpace, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreatePointerType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long PointeeTy, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("unsigned int") int AddressSpace, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreatePointerType(Builder, PointeeTy, SizeInBits, AlignInBits, AddressSpace, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateStructType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateStructType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint32_t AlignInBits, LLVMDIFlags Flags, LLVMMetadataRef DerivedFrom, LLVMMetadataRef * Elements, unsigned int NumElements, unsigned int RunTimeLang, LLVMMetadataRef VTableHolder, char const * UniqueId, size_t UniqueIdLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateStructType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long DerivedFrom, @NativeType("LLVMMetadataRef *") PointerBuffer Elements, @NativeType("unsigned int") int RunTimeLang, @NativeType("LLVMMetadataRef") long VTableHolder, @NativeType("char const *") ByteBuffer UniqueId) {
        return $.DIBuilderCreateStructType(Builder, Scope, memAddress(Name), (long)Name.remaining(), File, LineNumber, SizeInBits, AlignInBits, Flags, DerivedFrom, memAddress(Elements), Elements.remaining(), RunTimeLang, VTableHolder, memAddress(UniqueId), (long)UniqueId.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateStructType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint32_t AlignInBits, LLVMDIFlags Flags, LLVMMetadataRef DerivedFrom, LLVMMetadataRef * Elements, unsigned int NumElements, unsigned int RunTimeLang, LLVMMetadataRef VTableHolder, char const * UniqueId, size_t UniqueIdLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateStructType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long DerivedFrom, @NativeType("LLVMMetadataRef *") PointerBuffer Elements, @NativeType("unsigned int") int RunTimeLang, @NativeType("LLVMMetadataRef") long VTableHolder, @NativeType("char const *") CharSequence UniqueId) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var UniqueIdEncodedLength = stack.nUTF8(UniqueId, false);
            var UniqueIdEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateStructType(Builder, Scope, NameEncoded, NameEncodedLength, File, LineNumber, SizeInBits, AlignInBits, Flags, DerivedFrom, memAddress(Elements), Elements.remaining(), RunTimeLang, VTableHolder, UniqueIdEncoded, UniqueIdEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateMemberType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateMemberType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, uint64_t SizeInBits, uint32_t AlignInBits, uint64_t OffsetInBits, LLVMDIFlags Flags, LLVMMetadataRef Ty)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateMemberType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("uint64_t") long OffsetInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long Ty) {
        return $.DIBuilderCreateMemberType(Builder, Scope, memAddress(Name), (long)Name.remaining(), File, LineNo, SizeInBits, AlignInBits, OffsetInBits, Flags, Ty);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateMemberType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, uint64_t SizeInBits, uint32_t AlignInBits, uint64_t OffsetInBits, LLVMDIFlags Flags, LLVMMetadataRef Ty)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateMemberType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("uint64_t") long OffsetInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long Ty) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateMemberType(Builder, Scope, NameEncoded, NameEncodedLength, File, LineNo, SizeInBits, AlignInBits, OffsetInBits, Flags, Ty);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateStaticMemberType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateStaticMemberType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, LLVMMetadataRef Type, LLVMDIFlags Flags, LLVMValueRef ConstantVal, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateStaticMemberType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("LLVMMetadataRef") long Type, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMValueRef") long ConstantVal, @NativeType("uint32_t") int AlignInBits) {
        return $.DIBuilderCreateStaticMemberType(Builder, Scope, memAddress(Name), (long)Name.remaining(), File, LineNumber, Type, Flags, ConstantVal, AlignInBits);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateStaticMemberType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, LLVMMetadataRef Type, LLVMDIFlags Flags, LLVMValueRef ConstantVal, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateStaticMemberType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("LLVMMetadataRef") long Type, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMValueRef") long ConstantVal, @NativeType("uint32_t") int AlignInBits) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateStaticMemberType(Builder, Scope, NameEncoded, NameEncodedLength, File, LineNumber, Type, Flags, ConstantVal, AlignInBits);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateMemberPointerType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateMemberPointerType(LLVMDIBuilderRef Builder, LLVMMetadataRef PointeeType, LLVMMetadataRef ClassType, uint64_t SizeInBits, uint32_t AlignInBits, LLVMDIFlags Flags)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateMemberPointerType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long PointeeType, @NativeType("LLVMMetadataRef") long ClassType, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMDIFlags") int Flags) {
        return $.DIBuilderCreateMemberPointerType(Builder, PointeeType, ClassType, SizeInBits, AlignInBits, Flags);
    }

    // --- [ LLVMDIBuilderCreateObjCIVar ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateObjCIVar(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, uint64_t SizeInBits, uint32_t AlignInBits, uint64_t OffsetInBits, LLVMDIFlags Flags, LLVMMetadataRef Ty, LLVMMetadataRef PropertyNode)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateObjCIVar(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("uint64_t") long OffsetInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMMetadataRef") long PropertyNode) {
        return $.DIBuilderCreateObjCIVar(Builder, memAddress(Name), (long)Name.remaining(), File, LineNo, SizeInBits, AlignInBits, OffsetInBits, Flags, Ty, PropertyNode);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateObjCIVar(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, uint64_t SizeInBits, uint32_t AlignInBits, uint64_t OffsetInBits, LLVMDIFlags Flags, LLVMMetadataRef Ty, LLVMMetadataRef PropertyNode)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateObjCIVar(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("uint64_t") long OffsetInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMMetadataRef") long PropertyNode) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateObjCIVar(Builder, NameEncoded, NameEncodedLength, File, LineNo, SizeInBits, AlignInBits, OffsetInBits, Flags, Ty, PropertyNode);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateObjCProperty ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateObjCProperty(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, char const * GetterName, size_t GetterNameLen, char const * SetterName, size_t SetterNameLen, unsigned int PropertyAttributes, LLVMMetadataRef Ty)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateObjCProperty(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("char const *") ByteBuffer GetterName, @NativeType("char const *") ByteBuffer SetterName, @NativeType("unsigned int") int PropertyAttributes, @NativeType("LLVMMetadataRef") long Ty) {
        return $.DIBuilderCreateObjCProperty(Builder, memAddress(Name), (long)Name.remaining(), File, LineNo, memAddress(GetterName), (long)GetterName.remaining(), memAddress(SetterName), (long)SetterName.remaining(), PropertyAttributes, Ty);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateObjCProperty(LLVMDIBuilderRef Builder, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, char const * GetterName, size_t GetterNameLen, char const * SetterName, size_t SetterNameLen, unsigned int PropertyAttributes, LLVMMetadataRef Ty)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateObjCProperty(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("char const *") CharSequence GetterName, @NativeType("char const *") CharSequence SetterName, @NativeType("unsigned int") int PropertyAttributes, @NativeType("LLVMMetadataRef") long Ty) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var GetterNameEncodedLength = stack.nUTF8(GetterName, false);
            var GetterNameEncoded = stack.getPointerAddress();
            var SetterNameEncodedLength = stack.nUTF8(SetterName, false);
            var SetterNameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateObjCProperty(Builder, NameEncoded, NameEncodedLength, File, LineNo, GetterNameEncoded, GetterNameEncodedLength, SetterNameEncoded, SetterNameEncodedLength, PropertyAttributes, Ty);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateObjectPointerType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateObjectPointerType(LLVMDIBuilderRef Builder, LLVMMetadataRef Type, LLVMBool Implicit)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateObjectPointerType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Type, @NativeType("LLVMBool") boolean Implicit) {
        return $.DIBuilderCreateObjectPointerType(Builder, Type, Implicit);
    }

    // --- [ LLVMDIBuilderCreateQualifiedType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateQualifiedType(LLVMDIBuilderRef Builder, unsigned int Tag, LLVMMetadataRef Type)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateQualifiedType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("unsigned int") int Tag, @NativeType("LLVMMetadataRef") long Type) {
        return $.DIBuilderCreateQualifiedType(Builder, Tag, Type);
    }

    // --- [ LLVMDIBuilderCreateReferenceType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateReferenceType(LLVMDIBuilderRef Builder, unsigned int Tag, LLVMMetadataRef Type)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateReferenceType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("unsigned int") int Tag, @NativeType("LLVMMetadataRef") long Type) {
        return $.DIBuilderCreateReferenceType(Builder, Tag, Type);
    }

    // --- [ LLVMDIBuilderCreateNullPtrType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateNullPtrType(LLVMDIBuilderRef Builder)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateNullPtrType(@NativeType("LLVMDIBuilderRef") long Builder) {
        return $.DIBuilderCreateNullPtrType(Builder);
    }

    // --- [ LLVMDIBuilderCreateTypedef ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateTypedef(LLVMDIBuilderRef Builder, LLVMMetadataRef Type, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Scope, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateTypedef(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Type, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Scope, @NativeType("uint32_t") int AlignInBits) {
        return $.DIBuilderCreateTypedef(Builder, Type, memAddress(Name), (long)Name.remaining(), File, LineNo, Scope, AlignInBits);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateTypedef(LLVMDIBuilderRef Builder, LLVMMetadataRef Type, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Scope, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateTypedef(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Type, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Scope, @NativeType("uint32_t") int AlignInBits) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateTypedef(Builder, Type, NameEncoded, NameEncodedLength, File, LineNo, Scope, AlignInBits);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateInheritance ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateInheritance(LLVMDIBuilderRef Builder, LLVMMetadataRef Ty, LLVMMetadataRef BaseTy, uint64_t BaseOffset, uint32_t VBPtrOffset, LLVMDIFlags Flags)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateInheritance(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMMetadataRef") long BaseTy, @NativeType("uint64_t") long BaseOffset, @NativeType("uint32_t") int VBPtrOffset, @NativeType("LLVMDIFlags") int Flags) {
        return $.DIBuilderCreateInheritance(Builder, Ty, BaseTy, BaseOffset, VBPtrOffset, Flags);
    }

    // --- [ LLVMDIBuilderCreateForwardDecl ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateForwardDecl(LLVMDIBuilderRef Builder, unsigned int Tag, char const * Name, size_t NameLen, LLVMMetadataRef Scope, LLVMMetadataRef File, unsigned int Line, unsigned int RuntimeLang, uint64_t SizeInBits, uint32_t AlignInBits, char const * UniqueIdentifier, size_t UniqueIdentifierLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateForwardDecl(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("unsigned int") int Tag, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line, @NativeType("unsigned int") int RuntimeLang, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("char const *") ByteBuffer UniqueIdentifier) {
        return $.DIBuilderCreateForwardDecl(Builder, Tag, memAddress(Name), (long)Name.remaining(), Scope, File, Line, RuntimeLang, SizeInBits, AlignInBits, memAddress(UniqueIdentifier), (long)UniqueIdentifier.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateForwardDecl(LLVMDIBuilderRef Builder, unsigned int Tag, char const * Name, size_t NameLen, LLVMMetadataRef Scope, LLVMMetadataRef File, unsigned int Line, unsigned int RuntimeLang, uint64_t SizeInBits, uint32_t AlignInBits, char const * UniqueIdentifier, size_t UniqueIdentifierLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateForwardDecl(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("unsigned int") int Tag, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line, @NativeType("unsigned int") int RuntimeLang, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("char const *") CharSequence UniqueIdentifier) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var UniqueIdentifierEncodedLength = stack.nUTF8(UniqueIdentifier, false);
            var UniqueIdentifierEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateForwardDecl(Builder, Tag, NameEncoded, NameEncodedLength, Scope, File, Line, RuntimeLang, SizeInBits, AlignInBits, UniqueIdentifierEncoded, UniqueIdentifierEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateReplaceableCompositeType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateReplaceableCompositeType(LLVMDIBuilderRef Builder, unsigned int Tag, char const * Name, size_t NameLen, LLVMMetadataRef Scope, LLVMMetadataRef File, unsigned int Line, unsigned int RuntimeLang, uint64_t SizeInBits, uint32_t AlignInBits, LLVMDIFlags Flags, char const * UniqueIdentifier, size_t UniqueIdentifierLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateReplaceableCompositeType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("unsigned int") int Tag, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line, @NativeType("unsigned int") int RuntimeLang, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("char const *") ByteBuffer UniqueIdentifier) {
        return $.DIBuilderCreateReplaceableCompositeType(Builder, Tag, memAddress(Name), (long)Name.remaining(), Scope, File, Line, RuntimeLang, SizeInBits, AlignInBits, Flags, memAddress(UniqueIdentifier), (long)UniqueIdentifier.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateReplaceableCompositeType(LLVMDIBuilderRef Builder, unsigned int Tag, char const * Name, size_t NameLen, LLVMMetadataRef Scope, LLVMMetadataRef File, unsigned int Line, unsigned int RuntimeLang, uint64_t SizeInBits, uint32_t AlignInBits, LLVMDIFlags Flags, char const * UniqueIdentifier, size_t UniqueIdentifierLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateReplaceableCompositeType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("unsigned int") int Tag, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long Scope, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int Line, @NativeType("unsigned int") int RuntimeLang, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("char const *") CharSequence UniqueIdentifier) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var UniqueIdentifierEncodedLength = stack.nUTF8(UniqueIdentifier, false);
            var UniqueIdentifierEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateReplaceableCompositeType(Builder, Tag, NameEncoded, NameEncodedLength, Scope, File, Line, RuntimeLang, SizeInBits, AlignInBits, Flags, UniqueIdentifierEncoded, UniqueIdentifierEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateBitFieldMemberType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateBitFieldMemberType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint64_t OffsetInBits, uint64_t StorageOffsetInBits, LLVMDIFlags Flags, LLVMMetadataRef Type)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateBitFieldMemberType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint64_t") long OffsetInBits, @NativeType("uint64_t") long StorageOffsetInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long Type) {
        return $.DIBuilderCreateBitFieldMemberType(Builder, Scope, memAddress(Name), (long)Name.remaining(), File, LineNumber, SizeInBits, OffsetInBits, StorageOffsetInBits, Flags, Type);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateBitFieldMemberType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint64_t OffsetInBits, uint64_t StorageOffsetInBits, LLVMDIFlags Flags, LLVMMetadataRef Type)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateBitFieldMemberType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint64_t") long OffsetInBits, @NativeType("uint64_t") long StorageOffsetInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long Type) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateBitFieldMemberType(Builder, Scope, NameEncoded, NameEncodedLength, File, LineNumber, SizeInBits, OffsetInBits, StorageOffsetInBits, Flags, Type);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateClassType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateClassType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint32_t AlignInBits, uint64_t OffsetInBits, LLVMDIFlags Flags, LLVMMetadataRef DerivedFrom, LLVMMetadataRef * Elements, unsigned int NumElements, LLVMMetadataRef VTableHolder, LLVMMetadataRef TemplateParamsNode, char const * UniqueIdentifier, size_t UniqueIdentifierLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateClassType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("uint64_t") long OffsetInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long DerivedFrom, @NativeType("LLVMMetadataRef *") PointerBuffer Elements, @NativeType("LLVMMetadataRef") long VTableHolder, @NativeType("LLVMMetadataRef") long TemplateParamsNode, @NativeType("char const *") ByteBuffer UniqueIdentifier) {
        return $.DIBuilderCreateClassType(Builder, Scope, memAddress(Name), (long)Name.remaining(), File, LineNumber, SizeInBits, AlignInBits, OffsetInBits, Flags, DerivedFrom, memAddress(Elements), Elements.remaining(), VTableHolder, TemplateParamsNode, memAddress(UniqueIdentifier), (long)UniqueIdentifier.remaining());
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateClassType(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNumber, uint64_t SizeInBits, uint32_t AlignInBits, uint64_t OffsetInBits, LLVMDIFlags Flags, LLVMMetadataRef DerivedFrom, LLVMMetadataRef * Elements, unsigned int NumElements, LLVMMetadataRef VTableHolder, LLVMMetadataRef TemplateParamsNode, char const * UniqueIdentifier, size_t UniqueIdentifierLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateClassType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNumber, @NativeType("uint64_t") long SizeInBits, @NativeType("uint32_t") int AlignInBits, @NativeType("uint64_t") long OffsetInBits, @NativeType("LLVMDIFlags") int Flags, @NativeType("LLVMMetadataRef") long DerivedFrom, @NativeType("LLVMMetadataRef *") PointerBuffer Elements, @NativeType("LLVMMetadataRef") long VTableHolder, @NativeType("LLVMMetadataRef") long TemplateParamsNode, @NativeType("char const *") CharSequence UniqueIdentifier) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var UniqueIdentifierEncodedLength = stack.nUTF8(UniqueIdentifier, false);
            var UniqueIdentifierEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateClassType(Builder, Scope, NameEncoded, NameEncodedLength, File, LineNumber, SizeInBits, AlignInBits, OffsetInBits, Flags, DerivedFrom, memAddress(Elements), Elements.remaining(), VTableHolder, TemplateParamsNode, UniqueIdentifierEncoded, UniqueIdentifierEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateArtificialType ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateArtificialType(LLVMDIBuilderRef Builder, LLVMMetadataRef Type)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateArtificialType(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Type) {
        return $.DIBuilderCreateArtificialType(Builder, Type);
    }

    // --- [ LLVMDITypeGetName ] ---

    /** {@code char const * LLVMDITypeGetName(LLVMMetadataRef DType, size_t * Length)} */
    public static @Nullable @NativeType("char const *") String LLVMDITypeGetName(@NativeType("LLVMMetadataRef") long DType) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Length = stack.callocPointer(1);
            var __result = $.DITypeGetName(DType, memAddress(Length));
            return memUTF8Safe(__result, (int)Length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDITypeGetSizeInBits ] ---

    /** {@code uint64_t LLVMDITypeGetSizeInBits(LLVMMetadataRef DType)} */
    public static @NativeType("uint64_t") long LLVMDITypeGetSizeInBits(@NativeType("LLVMMetadataRef") long DType) {
        return $.DITypeGetSizeInBits(DType);
    }

    // --- [ LLVMDITypeGetOffsetInBits ] ---

    /** {@code uint64_t LLVMDITypeGetOffsetInBits(LLVMMetadataRef DType)} */
    public static @NativeType("uint64_t") long LLVMDITypeGetOffsetInBits(@NativeType("LLVMMetadataRef") long DType) {
        return $.DITypeGetOffsetInBits(DType);
    }

    // --- [ LLVMDITypeGetAlignInBits ] ---

    /** {@code uint32_t LLVMDITypeGetAlignInBits(LLVMMetadataRef DType)} */
    public static @NativeType("uint32_t") int LLVMDITypeGetAlignInBits(@NativeType("LLVMMetadataRef") long DType) {
        return $.DITypeGetAlignInBits(DType);
    }

    // --- [ LLVMDITypeGetLine ] ---

    /** {@code unsigned int LLVMDITypeGetLine(LLVMMetadataRef DType)} */
    public static @NativeType("unsigned int") int LLVMDITypeGetLine(@NativeType("LLVMMetadataRef") long DType) {
        return $.DITypeGetLine(DType);
    }

    // --- [ LLVMDITypeGetFlags ] ---

    /** {@code LLVMDIFlags LLVMDITypeGetFlags(LLVMMetadataRef DType)} */
    public static @NativeType("LLVMDIFlags") int LLVMDITypeGetFlags(@NativeType("LLVMMetadataRef") long DType) {
        return $.DITypeGetFlags(DType);
    }

    // --- [ LLVMDIBuilderGetOrCreateSubrange ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderGetOrCreateSubrange(LLVMDIBuilderRef Builder, int64_t LowerBound, int64_t Count)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderGetOrCreateSubrange(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("int64_t") long LowerBound, @NativeType("int64_t") long Count) {
        return $.DIBuilderGetOrCreateSubrange(Builder, LowerBound, Count);
    }

    // --- [ LLVMDIBuilderGetOrCreateArray ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderGetOrCreateArray(LLVMDIBuilderRef Builder, LLVMMetadataRef * Data, size_t NumElements)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderGetOrCreateArray(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef *") PointerBuffer Data) {
        return $.DIBuilderGetOrCreateArray(Builder, memAddress(Data), (long)Data.remaining());
    }

    // --- [ LLVMDIBuilderCreateExpression ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateExpression(LLVMDIBuilderRef Builder, uint64_t * Addr, size_t Length)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateExpression(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("uint64_t *") LongBuffer Addr) {
        return $.DIBuilderCreateExpression(Builder, memAddress(Addr), (long)Addr.remaining());
    }

    // --- [ LLVMDIBuilderCreateConstantValueExpression ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateConstantValueExpression(LLVMDIBuilderRef Builder, uint64_t Value)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateConstantValueExpression(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("uint64_t") long Value) {
        return $.DIBuilderCreateConstantValueExpression(Builder, Value);
    }

    // --- [ LLVMDIBuilderCreateGlobalVariableExpression ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateGlobalVariableExpression(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, char const * Linkage, size_t LinkLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool LocalToUnit, LLVMMetadataRef Expr, LLVMMetadataRef Decl, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateGlobalVariableExpression(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("char const *") ByteBuffer Linkage, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean LocalToUnit, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long Decl, @NativeType("uint32_t") int AlignInBits) {
        return $.DIBuilderCreateGlobalVariableExpression(Builder, Scope, memAddress(Name), (long)Name.remaining(), memAddress(Linkage), (long)Linkage.remaining(), File, LineNo, Ty, LocalToUnit, Expr, Decl, AlignInBits);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateGlobalVariableExpression(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, char const * Linkage, size_t LinkLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool LocalToUnit, LLVMMetadataRef Expr, LLVMMetadataRef Decl, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateGlobalVariableExpression(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("char const *") CharSequence Linkage, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean LocalToUnit, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long Decl, @NativeType("uint32_t") int AlignInBits) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var LinkageEncodedLength = stack.nUTF8(Linkage, false);
            var LinkageEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateGlobalVariableExpression(Builder, Scope, NameEncoded, NameEncodedLength, LinkageEncoded, LinkageEncodedLength, File, LineNo, Ty, LocalToUnit, Expr, Decl, AlignInBits);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetDINodeTag ] ---

    /** {@code uint16_t LLVMGetDINodeTag(LLVMMetadataRef MD)} */
    public static @NativeType("uint16_t") short LLVMGetDINodeTag(@NativeType("LLVMMetadataRef") long MD) {
        return $.GetDINodeTag(MD);
    }

    // --- [ LLVMDIGlobalVariableExpressionGetVariable ] ---

    /** {@code LLVMMetadataRef LLVMDIGlobalVariableExpressionGetVariable(LLVMMetadataRef GVE)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIGlobalVariableExpressionGetVariable(@NativeType("LLVMMetadataRef") long GVE) {
        return $.DIGlobalVariableExpressionGetVariable(GVE);
    }

    // --- [ LLVMDIGlobalVariableExpressionGetExpression ] ---

    /** {@code LLVMMetadataRef LLVMDIGlobalVariableExpressionGetExpression(LLVMMetadataRef GVE)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIGlobalVariableExpressionGetExpression(@NativeType("LLVMMetadataRef") long GVE) {
        return $.DIGlobalVariableExpressionGetExpression(GVE);
    }

    // --- [ LLVMDIVariableGetFile ] ---

    /** {@code LLVMMetadataRef LLVMDIVariableGetFile(LLVMMetadataRef Var)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIVariableGetFile(@NativeType("LLVMMetadataRef") long Var) {
        return $.DIVariableGetFile(Var);
    }

    // --- [ LLVMDIVariableGetScope ] ---

    /** {@code LLVMMetadataRef LLVMDIVariableGetScope(LLVMMetadataRef Var)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIVariableGetScope(@NativeType("LLVMMetadataRef") long Var) {
        return $.DIVariableGetScope(Var);
    }

    // --- [ LLVMDIVariableGetLine ] ---

    /** {@code unsigned LLVMDIVariableGetLine(LLVMMetadataRef Var)} */
    public static @NativeType("unsigned") int LLVMDIVariableGetLine(@NativeType("LLVMMetadataRef") long Var) {
        return $.DIVariableGetLine(Var);
    }

    // --- [ LLVMTemporaryMDNode ] ---

    /** {@code LLVMMetadataRef LLVMTemporaryMDNode(LLVMContextRef Ctx, LLVMMetadataRef * Data, size_t NumElements)} */
    public static @NativeType("LLVMMetadataRef") long LLVMTemporaryMDNode(@NativeType("LLVMContextRef") long Ctx, @NativeType("LLVMMetadataRef *") PointerBuffer Data) {
        return $.TemporaryMDNode(Ctx, memAddress(Data), (long)Data.remaining());
    }

    // --- [ LLVMDisposeTemporaryMDNode ] ---

    /** {@code void LLVMDisposeTemporaryMDNode(LLVMMetadataRef TempNode)} */
    public static void LLVMDisposeTemporaryMDNode(@NativeType("LLVMMetadataRef") long TempNode) {
        $.DisposeTemporaryMDNode(TempNode);
    }

    // --- [ LLVMMetadataReplaceAllUsesWith ] ---

    /** {@code void LLVMMetadataReplaceAllUsesWith(LLVMMetadataRef TempTargetMetadata, LLVMMetadataRef Replacement)} */
    public static void LLVMMetadataReplaceAllUsesWith(@NativeType("LLVMMetadataRef") long TempTargetMetadata, @NativeType("LLVMMetadataRef") long Replacement) {
        $.MetadataReplaceAllUsesWith(TempTargetMetadata, Replacement);
    }

    // --- [ LLVMDIBuilderCreateTempGlobalVariableFwdDecl ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateTempGlobalVariableFwdDecl(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, char const * Linkage, size_t LnkLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool LocalToUnit, LLVMMetadataRef Decl, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateTempGlobalVariableFwdDecl(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("char const *") ByteBuffer Linkage, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean LocalToUnit, @NativeType("LLVMMetadataRef") long Decl, @NativeType("uint32_t") int AlignInBits) {
        return $.DIBuilderCreateTempGlobalVariableFwdDecl(Builder, Scope, memAddress(Name), (long)Name.remaining(), memAddress(Linkage), (long)Linkage.remaining(), File, LineNo, Ty, LocalToUnit, Decl, AlignInBits);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateTempGlobalVariableFwdDecl(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, char const * Linkage, size_t LnkLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool LocalToUnit, LLVMMetadataRef Decl, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateTempGlobalVariableFwdDecl(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("char const *") CharSequence Linkage, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean LocalToUnit, @NativeType("LLVMMetadataRef") long Decl, @NativeType("uint32_t") int AlignInBits) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            var LinkageEncodedLength = stack.nUTF8(Linkage, false);
            var LinkageEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateTempGlobalVariableFwdDecl(Builder, Scope, NameEncoded, NameEncodedLength, LinkageEncoded, LinkageEncodedLength, File, LineNo, Ty, LocalToUnit, Decl, AlignInBits);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderInsertDeclareBefore ] ---

    /** {@code LLVMValueRef LLVMDIBuilderInsertDeclareBefore(LLVMDIBuilderRef Builder, LLVMValueRef Storage, LLVMMetadataRef VarInfo, LLVMMetadataRef Expr, LLVMMetadataRef DebugLoc, LLVMValueRef Instr)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMDIBuilderInsertDeclareBefore(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMValueRef") long Storage, @NativeType("LLVMMetadataRef") long VarInfo, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long DebugLoc, @NativeType("LLVMValueRef") long Instr) {
        return $.DIBuilderInsertDeclareBefore(Builder, Storage, VarInfo, Expr, DebugLoc, Instr);
    }

    // --- [ LLVMDIBuilderInsertDeclareAtEnd ] ---

    /** {@code LLVMValueRef LLVMDIBuilderInsertDeclareAtEnd(LLVMDIBuilderRef Builder, LLVMValueRef Storage, LLVMMetadataRef VarInfo, LLVMMetadataRef Expr, LLVMMetadataRef DebugLoc, LLVMBasicBlockRef Block)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMDIBuilderInsertDeclareAtEnd(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMValueRef") long Storage, @NativeType("LLVMMetadataRef") long VarInfo, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long DebugLoc, @NativeType("LLVMBasicBlockRef") long Block) {
        return $.DIBuilderInsertDeclareAtEnd(Builder, Storage, VarInfo, Expr, DebugLoc, Block);
    }

    // --- [ LLVMDIBuilderInsertDbgValueBefore ] ---

    /** {@code LLVMValueRef LLVMDIBuilderInsertDbgValueBefore(LLVMDIBuilderRef Builder, LLVMValueRef Val, LLVMMetadataRef VarInfo, LLVMMetadataRef Expr, LLVMMetadataRef DebugLoc, LLVMValueRef Instr)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMDIBuilderInsertDbgValueBefore(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMMetadataRef") long VarInfo, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long DebugLoc, @NativeType("LLVMValueRef") long Instr) {
        return $.DIBuilderInsertDbgValueBefore(Builder, Val, VarInfo, Expr, DebugLoc, Instr);
    }

    // --- [ LLVMDIBuilderInsertDbgValueAtEnd ] ---

    /** {@code LLVMValueRef LLVMDIBuilderInsertDbgValueAtEnd(LLVMDIBuilderRef Builder, LLVMValueRef Val, LLVMMetadataRef VarInfo, LLVMMetadataRef Expr, LLVMMetadataRef DebugLoc, LLVMBasicBlockRef Block)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMDIBuilderInsertDbgValueAtEnd(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMMetadataRef") long VarInfo, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long DebugLoc, @NativeType("LLVMBasicBlockRef") long Block) {
        return $.DIBuilderInsertDbgValueAtEnd(Builder, Val, VarInfo, Expr, DebugLoc, Block);
    }

    // --- [ LLVMDIBuilderInsertDeclareRecordBefore ] ---

    /** {@code LLVMDbgRecordRef LLVMDIBuilderInsertDeclareRecordBefore(LLVMDIBuilderRef Builder, LLVMValueRef Storage, LLVMMetadataRef VarInfo, LLVMMetadataRef Expr, LLVMMetadataRef DebugLoc, LLVMValueRef Instr)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMDIBuilderInsertDeclareRecordBefore(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMValueRef") long Storage, @NativeType("LLVMMetadataRef") long VarInfo, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long DebugLoc, @NativeType("LLVMValueRef") long Instr) {
        return $.DIBuilderInsertDeclareRecordBefore(Builder, Storage, VarInfo, Expr, DebugLoc, Instr);
    }

    // --- [ LLVMDIBuilderInsertDeclareRecordAtEnd ] ---

    /** {@code LLVMDbgRecordRef LLVMDIBuilderInsertDeclareRecordAtEnd(LLVMDIBuilderRef Builder, LLVMValueRef Storage, LLVMMetadataRef VarInfo, LLVMMetadataRef Expr, LLVMMetadataRef DebugLoc, LLVMBasicBlockRef Block)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMDIBuilderInsertDeclareRecordAtEnd(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMValueRef") long Storage, @NativeType("LLVMMetadataRef") long VarInfo, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long DebugLoc, @NativeType("LLVMBasicBlockRef") long Block) {
        return $.DIBuilderInsertDeclareRecordAtEnd(Builder, Storage, VarInfo, Expr, DebugLoc, Block);
    }

    // --- [ LLVMDIBuilderInsertDbgValueRecordBefore ] ---

    /** {@code LLVMDbgRecordRef LLVMDIBuilderInsertDbgValueRecordBefore(LLVMDIBuilderRef Builder, LLVMValueRef Val, LLVMMetadataRef VarInfo, LLVMMetadataRef Expr, LLVMMetadataRef DebugLoc, LLVMValueRef Instr)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMDIBuilderInsertDbgValueRecordBefore(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMMetadataRef") long VarInfo, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long DebugLoc, @NativeType("LLVMValueRef") long Instr) {
        return $.DIBuilderInsertDbgValueRecordBefore(Builder, Val, VarInfo, Expr, DebugLoc, Instr);
    }

    // --- [ LLVMDIBuilderInsertDbgValueRecordAtEnd ] ---

    /** {@code LLVMDbgRecordRef LLVMDIBuilderInsertDbgValueRecordAtEnd(LLVMDIBuilderRef Builder, LLVMValueRef Val, LLVMMetadataRef VarInfo, LLVMMetadataRef Expr, LLVMMetadataRef DebugLoc, LLVMBasicBlockRef Block)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMDIBuilderInsertDbgValueRecordAtEnd(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMMetadataRef") long VarInfo, @NativeType("LLVMMetadataRef") long Expr, @NativeType("LLVMMetadataRef") long DebugLoc, @NativeType("LLVMBasicBlockRef") long Block) {
        return $.DIBuilderInsertDbgValueRecordAtEnd(Builder, Val, VarInfo, Expr, DebugLoc, Block);
    }

    // --- [ LLVMDIBuilderCreateAutoVariable ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateAutoVariable(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool AlwaysPreserve, LLVMDIFlags Flags, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateAutoVariable(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean AlwaysPreserve, @NativeType("LLVMDIFlags") int Flags, @NativeType("uint32_t") int AlignInBits) {
        return $.DIBuilderCreateAutoVariable(Builder, Scope, memAddress(Name), (long)Name.remaining(), File, LineNo, Ty, AlwaysPreserve, Flags, AlignInBits);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateAutoVariable(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool AlwaysPreserve, LLVMDIFlags Flags, uint32_t AlignInBits)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateAutoVariable(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean AlwaysPreserve, @NativeType("LLVMDIFlags") int Flags, @NativeType("uint32_t") int AlignInBits) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateAutoVariable(Builder, Scope, NameEncoded, NameEncodedLength, File, LineNo, Ty, AlwaysPreserve, Flags, AlignInBits);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderCreateParameterVariable ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateParameterVariable(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, unsigned int ArgNo, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool AlwaysPreserve, LLVMDIFlags Flags)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateParameterVariable(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") ByteBuffer Name, @NativeType("unsigned int") int ArgNo, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean AlwaysPreserve, @NativeType("LLVMDIFlags") int Flags) {
        return $.DIBuilderCreateParameterVariable(Builder, Scope, memAddress(Name), (long)Name.remaining(), ArgNo, File, LineNo, Ty, AlwaysPreserve, Flags);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateParameterVariable(LLVMDIBuilderRef Builder, LLVMMetadataRef Scope, char const * Name, size_t NameLen, unsigned int ArgNo, LLVMMetadataRef File, unsigned int LineNo, LLVMMetadataRef Ty, LLVMBool AlwaysPreserve, LLVMDIFlags Flags)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateParameterVariable(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Scope, @NativeType("char const *") CharSequence Name, @NativeType("unsigned int") int ArgNo, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned int") int LineNo, @NativeType("LLVMMetadataRef") long Ty, @NativeType("LLVMBool") boolean AlwaysPreserve, @NativeType("LLVMDIFlags") int Flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateParameterVariable(Builder, Scope, NameEncoded, NameEncodedLength, ArgNo, File, LineNo, Ty, AlwaysPreserve, Flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetSubprogram ] ---

    /** {@code LLVMMetadataRef LLVMGetSubprogram(LLVMValueRef Func)} */
    public static @NativeType("LLVMMetadataRef") long LLVMGetSubprogram(@NativeType("LLVMValueRef") long Func) {
        return $.GetSubprogram(Func);
    }

    // --- [ LLVMSetSubprogram ] ---

    /** {@code void LLVMSetSubprogram(LLVMValueRef Func, LLVMMetadataRef SP)} */
    public static void LLVMSetSubprogram(@NativeType("LLVMValueRef") long Func, @NativeType("LLVMMetadataRef") long SP) {
        $.SetSubprogram(Func, SP);
    }

    // --- [ LLVMDISubprogramGetLine ] ---

    /** {@code unsigned LLVMDISubprogramGetLine(LLVMMetadataRef Subprogram)} */
    public static @NativeType("unsigned") int LLVMDISubprogramGetLine(@NativeType("LLVMMetadataRef") long Subprogram) {
        return $.DISubprogramGetLine(Subprogram);
    }

    // --- [ LLVMDISubprogramReplaceType ] ---

    /** {@code void LLVMDISubprogramReplaceType(LLVMMetadataRef Subprogram, LLVMMetadataRef SubroutineType)} */
    public static void LLVMDISubprogramReplaceType(@NativeType("LLVMMetadataRef") long Subprogram, @NativeType("LLVMMetadataRef") long SubroutineType) {
        $.DISubprogramReplaceType(Subprogram, SubroutineType);
    }

    // --- [ LLVMInstructionGetDebugLoc ] ---

    /** {@code unsigned LLVMInstructionGetDebugLoc(LLVMValueRef Inst)} */
    public static @NativeType("unsigned") int LLVMInstructionGetDebugLoc(@NativeType("LLVMValueRef") long Inst) {
        return $.InstructionGetDebugLoc(Inst);
    }

    // --- [ LLVMInstructionSetDebugLoc ] ---

    /** {@code void LLVMInstructionSetDebugLoc(LLVMValueRef Inst, LLVMMetadataRef Loc)} */
    public static void LLVMInstructionSetDebugLoc(@NativeType("LLVMValueRef") long Inst, @NativeType("LLVMMetadataRef") long Loc) {
        $.InstructionSetDebugLoc(Inst, Loc);
    }

    // --- [ LLVMDIBuilderCreateLabel ] ---

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateLabel(LLVMDIBuilderRef Builder, LLVMMetadataRef Context, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned LineNo, LLVMBool AlwaysPreserve)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateLabel(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Context, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned") int LineNo, @NativeType("LLVMBool") boolean AlwaysPreserve) {
        return $.DIBuilderCreateLabel(Builder, Context, memAddress(Name), (long)Name.remaining(), File, LineNo, AlwaysPreserve);
    }

    /** {@code LLVMMetadataRef LLVMDIBuilderCreateLabel(LLVMDIBuilderRef Builder, LLVMMetadataRef Context, char const * Name, size_t NameLen, LLVMMetadataRef File, unsigned LineNo, LLVMBool AlwaysPreserve)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDIBuilderCreateLabel(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Context, @NativeType("char const *") CharSequence Name, @NativeType("LLVMMetadataRef") long File, @NativeType("unsigned") int LineNo, @NativeType("LLVMBool") boolean AlwaysPreserve) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.DIBuilderCreateLabel(Builder, Context, NameEncoded, NameEncodedLength, File, LineNo, AlwaysPreserve);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDIBuilderInsertLabelBefore ] ---

    /** {@code LLVMDbgRecordRef LLVMDIBuilderInsertLabelBefore(LLVMDIBuilderRef Builder, LLVMMetadataRef LabelInfo, LLVMMetadataRef Location, LLVMValueRef InsertBefore)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMDIBuilderInsertLabelBefore(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long LabelInfo, @NativeType("LLVMMetadataRef") long Location, @NativeType("LLVMValueRef") long InsertBefore) {
        return $.DIBuilderInsertLabelBefore(Builder, LabelInfo, Location, InsertBefore);
    }

    // --- [ LLVMDIBuilderInsertLabelAtEnd ] ---

    /** {@code LLVMDbgRecordRef LLVMDIBuilderInsertLabelAtEnd(LLVMDIBuilderRef Builder, LLVMMetadataRef LabelInfo, LLVMMetadataRef Location, LLVMBasicBlockRef InsertAtEnd)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMDIBuilderInsertLabelAtEnd(@NativeType("LLVMDIBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long LabelInfo, @NativeType("LLVMMetadataRef") long Location, @NativeType("LLVMBasicBlockRef") long InsertAtEnd) {
        return $.DIBuilderInsertLabelAtEnd(Builder, LabelInfo, Location, InsertAtEnd);
    }

    // --- [ LLVMGetMetadataKind ] ---

    /** {@code LLVMMetadataKind LLVMGetMetadataKind(LLVMMetadataRef Metadata)} */
    public static @NativeType("LLVMMetadataKind") int LLVMGetMetadataKind(@NativeType("LLVMMetadataRef") long Metadata) {
        return $.GetMetadataKind(Metadata);
    }

}