/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMCore {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary LLVM = Library.loadNative(LLVMCore.class, "org.lwjgl.llvm", Configuration.LLVM_LIBRARY_NAME, "LLVM", "LLVM-C");

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(LLVM, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializeCore(@FFMPointer long R);
        void Shutdown();
        void GetVersion(@FFMNullable @FFMPointer long Major, @FFMNullable @FFMPointer long Minor, @FFMNullable @FFMPointer long Patch);
        @FFMPointer long CreateMessage(@FFMPointer long Message);
        void DisposeMessage(@FFMPointer long Message);
        @FFMPointer long ContextCreate();
        @FFMPointer long GetGlobalContext();
        void ContextSetDiagnosticHandler(@FFMPointer long C, @FFMNullable @FFMPointer long Handler, @FFMNullable @FFMPointer long DiagnosticContext);
        @FFMPointer long ContextGetDiagnosticHandler(@FFMPointer long C);
        @FFMPointer long ContextGetDiagnosticContext(@FFMPointer long C);
        void ContextSetYieldCallback(@FFMPointer long C, @FFMNullable @FFMPointer long Callback, @FFMNullable @FFMPointer long OpaqueHandle);
        @FFMBooleanInt boolean ContextShouldDiscardValueNames(@FFMPointer long C);
        void ContextSetDiscardValueNames(@FFMPointer long C, @FFMBooleanInt boolean Discard);
        void ContextSetOpaquePointers(@FFMPointer long C, @FFMBooleanInt boolean OpaquePointers);
        void ContextDispose(@FFMPointer long C);
        @FFMPointer long GetDiagInfoDescription(@FFMPointer long DI);
        int GetDiagInfoSeverity(@FFMPointer long DI);
        int GetMDKindIDInContext(@FFMPointer long C, @FFMPointer long Name, @FFMUnsigned int SLen);
        int GetSyncScopeID(@FFMPointer long C, @FFMPointer long Name, long SLen);
        int GetMDKindID(@FFMPointer long Name, @FFMUnsigned int SLen);
        int GetEnumAttributeKindForName(@FFMPointer long Name, long SLen);
        int GetLastEnumAttributeKind();
        @FFMPointer long CreateEnumAttribute(@FFMPointer long C, @FFMUnsigned int KindID, long Val);
        int GetEnumAttributeKind(@FFMPointer long A);
        long GetEnumAttributeValue(@FFMPointer long A);
        @FFMPointer long CreateTypeAttribute(@FFMPointer long C, @FFMUnsigned int KindID, @FFMPointer long type_ref);
        @FFMPointer long GetTypeAttributeValue(@FFMPointer long A);
        @FFMPointer long CreateConstantRangeAttribute(@FFMPointer long C, @FFMUnsigned int KindID, @FFMUnsigned int NumBits, @FFMPointer long LowerWords, @FFMPointer long UpperWords);
        @FFMPointer long CreateStringAttribute(@FFMPointer long C, @FFMPointer long K, @FFMUnsigned int KLength, @FFMPointer long V, @FFMUnsigned int VLength);
        @FFMPointer long GetStringAttributeKind(@FFMPointer long A, @FFMPointer long Length);
        @FFMPointer long GetStringAttributeValue(@FFMPointer long A, @FFMPointer long Length);
        @FFMBooleanInt boolean IsEnumAttribute(@FFMPointer long A);
        @FFMBooleanInt boolean IsStringAttribute(@FFMPointer long A);
        @FFMBooleanInt boolean IsTypeAttribute(@FFMPointer long A);
        @FFMPointer long GetTypeByName2(@FFMPointer long C, @FFMPointer long Name);
        @FFMPointer long ModuleCreateWithName(@FFMPointer long ModuleID);
        @FFMPointer long ModuleCreateWithNameInContext(@FFMPointer long ModuleID, @FFMPointer long C);
        @FFMPointer long CloneModule(@FFMPointer long M);
        void DisposeModule(@FFMPointer long M);
        @FFMPointer long GetModuleIdentifier(@FFMPointer long M, @FFMPointer long Len);
        void SetModuleIdentifier(@FFMPointer long M, @FFMPointer long Ident, long Len);
        @FFMPointer long GetSourceFileName(@FFMPointer long M, @FFMPointer long Len);
        void SetSourceFileName(@FFMPointer long M, @FFMPointer long Name, long Len);
        @FFMPointer long GetDataLayoutStr(@FFMPointer long M);
        @FFMPointer long GetDataLayout(@FFMPointer long M);
        void SetDataLayout(@FFMPointer long M, @FFMPointer long DataLayoutStr);
        @FFMPointer long GetTarget(@FFMPointer long M);
        void SetTarget(@FFMPointer long M, @FFMPointer long Triple);
        @FFMPointer long CopyModuleFlagsMetadata(@FFMPointer long M, @FFMPointer long Len);
        void DisposeModuleFlagsMetadata(@FFMPointer long Entries);
        int ModuleFlagEntriesGetFlagBehavior(@FFMPointer long Entries, @FFMUnsigned int Index);
        @FFMPointer long ModuleFlagEntriesGetKey(@FFMPointer long Entries, @FFMUnsigned int Index, @FFMPointer long Len);
        @FFMPointer long ModuleFlagEntriesGetMetadata(@FFMPointer long Entries, @FFMUnsigned int Index);
        @FFMPointer long GetModuleFlag(@FFMPointer long M, @FFMPointer long Key, long KeyLen);
        void AddModuleFlag(@FFMPointer long M, @FFMUnsigned int Behavior, @FFMPointer long Key, long KeyLen, @FFMPointer long Val);
        void DumpModule(@FFMPointer long M);
        @FFMBooleanInt boolean PrintModuleToFile(@FFMPointer long M, @FFMPointer long Filename, @FFMPointer long ErrorMessage);
        @FFMPointer long PrintModuleToString(@FFMPointer long M);
        @FFMPointer long GetModuleInlineAsm(@FFMPointer long M, @FFMPointer long Len);
        void SetModuleInlineAsm2(@FFMPointer long M, @FFMPointer long Asm, long Len);
        void AppendModuleInlineAsm(@FFMPointer long M, @FFMPointer long Asm, long Len);
        @FFMPointer long GetInlineAsm(@FFMPointer long Ty, @FFMPointer long AsmString, long AsmStringSize, @FFMPointer long Constraints, long ConstraintsSize, @FFMBooleanInt boolean HasSideEffects, @FFMBooleanInt boolean IsAlignStack, @FFMUnsigned int Dialect, @FFMBooleanInt boolean CanThrow);
        @FFMPointer long GetInlineAsmAsmString(@FFMPointer long InlineAsmVal, @FFMPointer long Len);
        @FFMPointer long GetInlineAsmConstraintString(@FFMPointer long InlineAsmVal, @FFMPointer long Len);
        int GetInlineAsmDialect(@FFMPointer long InlineAsmVal);
        @FFMPointer long GetInlineAsmFunctionType(@FFMPointer long InlineAsmVal);
        @FFMBooleanInt boolean GetInlineAsmHasSideEffects(@FFMPointer long InlineAsmVal);
        @FFMBooleanInt boolean GetInlineAsmNeedsAlignedStack(@FFMPointer long InlineAsmVal);
        @FFMBooleanInt boolean GetInlineAsmCanUnwind(@FFMPointer long InlineAsmVal);
        @FFMPointer long GetModuleContext(@FFMPointer long M);
        @FFMPointer long GetTypeByName(@FFMPointer long M, @FFMPointer long Name);
        @FFMPointer long GetFirstNamedMetadata(@FFMPointer long M);
        @FFMPointer long GetLastNamedMetadata(@FFMPointer long M);
        @FFMPointer long GetNextNamedMetadata(@FFMPointer long NamedMDNode);
        @FFMPointer long GetPreviousNamedMetadata(@FFMPointer long NamedMDNode);
        @FFMPointer long GetNamedMetadata(@FFMPointer long M, @FFMPointer long Name, long NameLen);
        @FFMPointer long GetOrInsertNamedMetadata(@FFMPointer long M, @FFMPointer long Name, long NameLen);
        @FFMPointer long GetNamedMetadataName(@FFMPointer long NamedMD, @FFMPointer long NameLen);
        int GetNamedMetadataNumOperands(@FFMPointer long M, @FFMPointer long Name);
        void GetNamedMetadataOperands(@FFMPointer long M, @FFMPointer long Name, @FFMPointer long Dest);
        void AddNamedMetadataOperand(@FFMPointer long M, @FFMPointer long Name, @FFMPointer long Val);
        @FFMPointer long GetDebugLocDirectory(@FFMPointer long Val, @FFMPointer long Length);
        @FFMPointer long GetDebugLocFilename(@FFMPointer long Val, @FFMPointer long Length);
        int GetDebugLocLine(@FFMPointer long Val);
        int GetDebugLocColumn(@FFMPointer long Val);
        @FFMPointer long AddFunction(@FFMPointer long M, @FFMPointer long Name, @FFMPointer long FunctionTy);
        @FFMPointer long GetOrInsertFunction(@FFMPointer long M, @FFMPointer long Name, long NameLen, @FFMPointer long FunctionTy);
        @FFMPointer long GetNamedFunction(@FFMPointer long M, @FFMPointer long Name);
        @FFMPointer long GetNamedFunctionWithLength(@FFMPointer long M, @FFMPointer long Name, long Length);
        @FFMPointer long GetFirstFunction(@FFMPointer long M);
        @FFMPointer long GetLastFunction(@FFMPointer long M);
        @FFMPointer long GetNextFunction(@FFMPointer long Fn);
        @FFMPointer long GetPreviousFunction(@FFMPointer long Fn);
        void SetModuleInlineAsm(@FFMPointer long M, @FFMPointer long Asm);
        int GetTypeKind(@FFMPointer long Ty);
        @FFMBooleanInt boolean TypeIsSized(@FFMPointer long Ty);
        @FFMPointer long GetTypeContext(@FFMPointer long Ty);
        void DumpType(@FFMPointer long Val);
        @FFMPointer long PrintTypeToString(@FFMPointer long Val);
        @FFMPointer long Int1TypeInContext(@FFMPointer long C);
        @FFMPointer long Int8TypeInContext(@FFMPointer long C);
        @FFMPointer long Int16TypeInContext(@FFMPointer long C);
        @FFMPointer long Int32TypeInContext(@FFMPointer long C);
        @FFMPointer long Int64TypeInContext(@FFMPointer long C);
        @FFMPointer long Int128TypeInContext(@FFMPointer long C);
        @FFMPointer long IntTypeInContext(@FFMPointer long C, @FFMUnsigned int NumBits);
        @FFMPointer long Int1Type();
        @FFMPointer long Int8Type();
        @FFMPointer long Int16Type();
        @FFMPointer long Int32Type();
        @FFMPointer long Int64Type();
        @FFMPointer long Int128Type();
        @FFMPointer long IntType(@FFMUnsigned int NumBits);
        int GetIntTypeWidth(@FFMPointer long IntegerTy);
        @FFMPointer long HalfTypeInContext(@FFMPointer long C);
        @FFMPointer long BFloatTypeInContext(@FFMPointer long C);
        @FFMPointer long FloatTypeInContext(@FFMPointer long C);
        @FFMPointer long DoubleTypeInContext(@FFMPointer long C);
        @FFMPointer long X86FP80TypeInContext(@FFMPointer long C);
        @FFMPointer long FP128TypeInContext(@FFMPointer long C);
        @FFMPointer long PPCFP128TypeInContext(@FFMPointer long C);
        @FFMPointer long HalfType();
        @FFMPointer long BFloatType();
        @FFMPointer long FloatType();
        @FFMPointer long DoubleType();
        @FFMPointer long X86FP80Type();
        @FFMPointer long FP128Type();
        @FFMPointer long PPCFP128Type();
        @FFMPointer long FunctionType(@FFMPointer long ReturnType, @FFMPointer long ParamTypes, @FFMUnsigned int ParamCount, @FFMBooleanInt boolean IsVarArg);
        @FFMBooleanInt boolean IsFunctionVarArg(@FFMPointer long FunctionTy);
        @FFMPointer long GetReturnType(@FFMPointer long FunctionTy);
        int CountParamTypes(@FFMPointer long FunctionTy);
        void GetParamTypes(@FFMPointer long FunctionTy, @FFMPointer long Dest);
        @FFMPointer long StructTypeInContext(@FFMPointer long C, @FFMPointer long ElementTypes, @FFMUnsigned int ElementCount, @FFMBooleanInt boolean Packed);
        @FFMPointer long StructType(@FFMPointer long ElementTypes, @FFMUnsigned int ElementCount, @FFMBooleanInt boolean Packed);
        @FFMPointer long StructCreateNamed(@FFMPointer long C, @FFMPointer long Name);
        @FFMPointer long GetStructName(@FFMPointer long Ty);
        void StructSetBody(@FFMPointer long StructTy, @FFMPointer long ElementTypes, @FFMUnsigned int ElementCount, @FFMBooleanInt boolean Packed);
        int CountStructElementTypes(@FFMPointer long StructTy);
        void GetStructElementTypes(@FFMPointer long StructTy, @FFMPointer long Dest);
        @FFMPointer long StructGetTypeAtIndex(@FFMPointer long StructTy, @FFMUnsigned int i);
        @FFMBooleanInt boolean IsPackedStruct(@FFMPointer long StructTy);
        @FFMBooleanInt boolean IsOpaqueStruct(@FFMPointer long StructTy);
        @FFMBooleanInt boolean IsLiteralStruct(@FFMPointer long StructTy);
        @FFMPointer long GetElementType(@FFMPointer long Ty);
        void GetSubtypes(@FFMPointer long Tp, @FFMPointer long Arr);
        int GetNumContainedTypes(@FFMPointer long Tp);
        @FFMPointer long ArrayType(@FFMPointer long ElementType, @FFMUnsigned int ElementCount);
        @FFMPointer long ArrayType2(@FFMPointer long ElementType, long ElementCount);
        int GetArrayLength(@FFMPointer long ArrayTy);
        long GetArrayLength2(@FFMPointer long ArrayTy);
        @FFMPointer long PointerType(@FFMPointer long ElementType, @FFMUnsigned int AddressSpace);
        @FFMBooleanInt boolean PointerTypeIsOpaque(@FFMPointer long Ty);
        @FFMPointer long PointerTypeInContext(@FFMPointer long C, @FFMUnsigned int AddressSpace);
        int GetPointerAddressSpace(@FFMPointer long PointerTy);
        @FFMPointer long VectorType(@FFMPointer long ElementType, @FFMUnsigned int ElementCount);
        @FFMPointer long ScalableVectorType(@FFMPointer long ElementType, @FFMUnsigned int ElementCount);
        int GetVectorSize(@FFMPointer long VectorTy);
        @FFMPointer long GetConstantPtrAuthPointer(@FFMPointer long PtrAuth);
        @FFMPointer long GetConstantPtrAuthKey(@FFMPointer long PtrAuth);
        @FFMPointer long GetConstantPtrAuthDiscriminator(@FFMPointer long PtrAuth);
        @FFMPointer long GetConstantPtrAuthAddrDiscriminator(@FFMPointer long PtrAuth);
        @FFMPointer long VoidTypeInContext(@FFMPointer long C);
        @FFMPointer long LabelTypeInContext(@FFMPointer long C);
        @FFMPointer long X86MMXTypeInContext(@FFMPointer long C);
        @FFMPointer long X86AMXTypeInContext(@FFMPointer long C);
        @FFMPointer long TokenTypeInContext(@FFMPointer long C);
        @FFMPointer long MetadataTypeInContext(@FFMPointer long C);
        @FFMPointer long VoidType();
        @FFMPointer long LabelType();
        @FFMPointer long X86MMXType();
        @FFMPointer long X86AMXType();
        @FFMPointer long TargetExtTypeInContext(@FFMPointer long C, @FFMPointer long Name, @FFMNullable @FFMPointer long TypeParams, @FFMUnsigned int TypeParamCount, @FFMNullable @FFMPointer long IntParams, @FFMUnsigned int IntParamCount);
        @FFMPointer long GetTargetExtTypeName(@FFMPointer long TargetExtTy);
        int GetTargetExtTypeNumTypeParams(@FFMPointer long TargetExtTy);
        @FFMPointer long GetTargetExtTypeTypeParam(@FFMPointer long TargetExtTy, @FFMUnsigned int Idx);
        int GetTargetExtTypeNumIntParams(@FFMPointer long TargetExtTy);
        int GetTargetExtTypeIntParam(@FFMPointer long TargetExtTy, @FFMUnsigned int Idx);
        @FFMPointer long TypeOf(@FFMPointer long Val);
        int GetValueKind(@FFMPointer long Val);
        @FFMPointer long GetValueName2(@FFMPointer long Val, @FFMPointer long Length);
        void SetValueName2(@FFMPointer long Val, @FFMPointer long Name, long NameLen);
        void DumpValue(@FFMPointer long Val);
        @FFMPointer long PrintValueToString(@FFMPointer long Val);
        @FFMPointer long GetValueContext(@FFMPointer long Val);
        @FFMPointer long PrintDbgRecordToString(@FFMPointer long Record);
        void ReplaceAllUsesWith(@FFMPointer long OldVal, @FFMPointer long NewVal);
        @FFMBooleanInt boolean IsConstant(@FFMPointer long Val);
        @FFMBooleanInt boolean IsUndef(@FFMPointer long Val);
        @FFMBooleanInt boolean IsPoison(@FFMPointer long Val);
        @FFMPointer long IsAArgument(@FFMPointer long Val);
        @FFMPointer long IsABasicBlock(@FFMPointer long Val);
        @FFMPointer long IsAInlineAsm(@FFMPointer long Val);
        @FFMPointer long IsAUser(@FFMPointer long Val);
        @FFMPointer long IsAConstant(@FFMPointer long Val);
        @FFMPointer long IsABlockAddress(@FFMPointer long Val);
        @FFMPointer long IsAConstantAggregateZero(@FFMPointer long Val);
        @FFMPointer long IsAConstantArray(@FFMPointer long Val);
        @FFMPointer long IsAConstantDataSequential(@FFMPointer long Val);
        @FFMPointer long IsAConstantDataArray(@FFMPointer long Val);
        @FFMPointer long IsAConstantDataVector(@FFMPointer long Val);
        @FFMPointer long IsAConstantExpr(@FFMPointer long Val);
        @FFMPointer long IsAConstantFP(@FFMPointer long Val);
        @FFMPointer long IsAConstantInt(@FFMPointer long Val);
        @FFMPointer long IsAConstantPointerNull(@FFMPointer long Val);
        @FFMPointer long IsAConstantStruct(@FFMPointer long Val);
        @FFMPointer long IsAConstantTokenNone(@FFMPointer long Val);
        @FFMPointer long IsAConstantVector(@FFMPointer long Val);
        @FFMPointer long IsAConstantPtrAuth(@FFMPointer long Val);
        @FFMPointer long IsAGlobalValue(@FFMPointer long Val);
        @FFMPointer long IsAGlobalAlias(@FFMPointer long Val);
        @FFMPointer long IsAGlobalObject(@FFMPointer long Val);
        @FFMPointer long IsAFunction(@FFMPointer long Val);
        @FFMPointer long IsAGlobalVariable(@FFMPointer long Val);
        @FFMPointer long IsAGlobalIFunc(@FFMPointer long Val);
        @FFMPointer long IsAUndefValue(@FFMPointer long Val);
        @FFMPointer long IsAPoisonValue(@FFMPointer long Val);
        @FFMPointer long IsAInstruction(@FFMPointer long Val);
        @FFMPointer long IsAUnaryOperator(@FFMPointer long Val);
        @FFMPointer long IsABinaryOperator(@FFMPointer long Val);
        @FFMPointer long IsACallInst(@FFMPointer long Val);
        @FFMPointer long IsAIntrinsicInst(@FFMPointer long Val);
        @FFMPointer long IsADbgInfoIntrinsic(@FFMPointer long Val);
        @FFMPointer long IsADbgVariableIntrinsic(@FFMPointer long Val);
        @FFMPointer long IsADbgDeclareInst(@FFMPointer long Val);
        @FFMPointer long IsADbgLabelInst(@FFMPointer long Val);
        @FFMPointer long IsAMemIntrinsic(@FFMPointer long Val);
        @FFMPointer long IsAMemCpyInst(@FFMPointer long Val);
        @FFMPointer long IsAMemMoveInst(@FFMPointer long Val);
        @FFMPointer long IsAMemSetInst(@FFMPointer long Val);
        @FFMPointer long IsACmpInst(@FFMPointer long Val);
        @FFMPointer long IsAFCmpInst(@FFMPointer long Val);
        @FFMPointer long IsAICmpInst(@FFMPointer long Val);
        @FFMPointer long IsAExtractElementInst(@FFMPointer long Val);
        @FFMPointer long IsAGetElementPtrInst(@FFMPointer long Val);
        @FFMPointer long IsAInsertElementInst(@FFMPointer long Val);
        @FFMPointer long IsAInsertValueInst(@FFMPointer long Val);
        @FFMPointer long IsALandingPadInst(@FFMPointer long Val);
        @FFMPointer long IsAPHINode(@FFMPointer long Val);
        @FFMPointer long IsASelectInst(@FFMPointer long Val);
        @FFMPointer long IsAShuffleVectorInst(@FFMPointer long Val);
        @FFMPointer long IsAStoreInst(@FFMPointer long Val);
        @FFMPointer long IsABranchInst(@FFMPointer long Val);
        @FFMPointer long IsAIndirectBrInst(@FFMPointer long Val);
        @FFMPointer long IsAInvokeInst(@FFMPointer long Val);
        @FFMPointer long IsAReturnInst(@FFMPointer long Val);
        @FFMPointer long IsASwitchInst(@FFMPointer long Val);
        @FFMPointer long IsAUnreachableInst(@FFMPointer long Val);
        @FFMPointer long IsAResumeInst(@FFMPointer long Val);
        @FFMPointer long IsACleanupReturnInst(@FFMPointer long Val);
        @FFMPointer long IsACatchReturnInst(@FFMPointer long Val);
        @FFMPointer long IsACatchSwitchInst(@FFMPointer long Val);
        @FFMPointer long IsACallBrInst(@FFMPointer long Val);
        @FFMPointer long IsAFuncletPadInst(@FFMPointer long Val);
        @FFMPointer long IsACatchPadInst(@FFMPointer long Val);
        @FFMPointer long IsACleanupPadInst(@FFMPointer long Val);
        @FFMPointer long IsAUnaryInstruction(@FFMPointer long Val);
        @FFMPointer long IsAAllocaInst(@FFMPointer long Val);
        @FFMPointer long IsACastInst(@FFMPointer long Val);
        @FFMPointer long IsAAddrSpaceCastInst(@FFMPointer long Val);
        @FFMPointer long IsABitCastInst(@FFMPointer long Val);
        @FFMPointer long IsAFPExtInst(@FFMPointer long Val);
        @FFMPointer long IsAFPToSIInst(@FFMPointer long Val);
        @FFMPointer long IsAFPToUIInst(@FFMPointer long Val);
        @FFMPointer long IsAFPTruncInst(@FFMPointer long Val);
        @FFMPointer long IsAIntToPtrInst(@FFMPointer long Val);
        @FFMPointer long IsAPtrToIntInst(@FFMPointer long Val);
        @FFMPointer long IsASExtInst(@FFMPointer long Val);
        @FFMPointer long IsASIToFPInst(@FFMPointer long Val);
        @FFMPointer long IsATruncInst(@FFMPointer long Val);
        @FFMPointer long IsAUIToFPInst(@FFMPointer long Val);
        @FFMPointer long IsAZExtInst(@FFMPointer long Val);
        @FFMPointer long IsAExtractValueInst(@FFMPointer long Val);
        @FFMPointer long IsALoadInst(@FFMPointer long Val);
        @FFMPointer long IsAVAArgInst(@FFMPointer long Val);
        @FFMPointer long IsAFreezeInst(@FFMPointer long Val);
        @FFMPointer long IsAAtomicCmpXchgInst(@FFMPointer long Val);
        @FFMPointer long IsAAtomicRMWInst(@FFMPointer long Val);
        @FFMPointer long IsAFenceInst(@FFMPointer long Val);
        @FFMPointer long IsAMDNode(@FFMPointer long Val);
        @FFMPointer long IsAValueAsMetadata(@FFMPointer long Val);
        @FFMPointer long IsAMDString(@FFMPointer long Val);
        @FFMPointer long GetValueName(@FFMPointer long Val);
        void SetValueName(@FFMPointer long Val, @FFMPointer long Name);
        @FFMPointer long GetFirstUse(@FFMPointer long Val);
        @FFMPointer long GetNextUse(@FFMPointer long U);
        @FFMPointer long GetUser(@FFMPointer long U);
        @FFMPointer long GetUsedValue(@FFMPointer long U);
        @FFMPointer long GetOperand(@FFMPointer long Val, @FFMUnsigned int Index);
        @FFMPointer long GetOperandUse(@FFMPointer long Val, @FFMUnsigned int Index);
        void SetOperand(@FFMPointer long User, @FFMUnsigned int Index, @FFMPointer long Val);
        int GetNumOperands(@FFMPointer long Val);
        @FFMPointer long ConstNull(@FFMPointer long Ty);
        @FFMPointer long ConstAllOnes(@FFMPointer long Ty);
        @FFMPointer long GetUndef(@FFMPointer long Ty);
        @FFMPointer long GetPoison(@FFMPointer long Ty);
        @FFMBooleanInt boolean IsNull(@FFMPointer long Val);
        @FFMPointer long ConstPointerNull(@FFMPointer long Ty);
        @FFMPointer long ConstInt(@FFMPointer long IntTy, long N, @FFMBooleanInt boolean SignExtend);
        @FFMPointer long ConstIntOfArbitraryPrecision(@FFMPointer long IntTy, @FFMUnsigned int NumWords, @FFMPointer long Words);
        @FFMPointer long ConstIntOfString(@FFMPointer long IntTy, @FFMPointer long Text, @FFMUnsigned byte Radix);
        @FFMPointer long ConstIntOfStringAndSize(@FFMPointer long IntTy, @FFMPointer long Text, @FFMUnsigned int SLen, @FFMUnsigned byte Radix);
        @FFMPointer long ConstReal(@FFMPointer long RealTy, double N);
        @FFMPointer long ConstRealOfString(@FFMPointer long RealTy, @FFMPointer long Text);
        @FFMPointer long ConstRealOfStringAndSize(@FFMPointer long RealTy, @FFMPointer long Text, @FFMUnsigned int SLen);
        @FFMPointer long ConstFPFromBits(@FFMPointer long Ty, @FFMPointer long N);
        long ConstIntGetZExtValue(@FFMPointer long ConstantVal);
        long ConstIntGetSExtValue(@FFMPointer long ConstantVal);
        double ConstRealGetDouble(@FFMPointer long ConstantVal, @FFMPointer long losesInfo);
        @FFMPointer long ConstStringInContext(@FFMPointer long C, @FFMPointer long Str, @FFMUnsigned int Length, @FFMBooleanInt boolean DontNullTerminate);
        @FFMPointer long ConstStringInContext2(@FFMPointer long C, @FFMPointer long Str, @FFMUnsigned int Length, @FFMBooleanInt boolean DontNullTerminate);
        @FFMPointer long ConstString(@FFMPointer long Str, @FFMUnsigned int Length, @FFMBooleanInt boolean DontNullTerminate);
        @FFMBooleanInt boolean IsConstantString(@FFMPointer long c);
        @FFMPointer long GetAsString(@FFMPointer long c, @FFMPointer long Length);
        @FFMPointer long GetRawDataValues(@FFMPointer long c, @FFMPointer long SizeInBytes);
        @FFMPointer long ConstStructInContext(@FFMPointer long C, @FFMPointer long ConstantVals, @FFMUnsigned int Count, @FFMBooleanInt boolean Packed);
        @FFMPointer long ConstStruct(@FFMPointer long ConstantVals, @FFMUnsigned int Count, @FFMBooleanInt boolean Packed);
        @FFMPointer long ConstArray(@FFMPointer long ElementTy, @FFMPointer long ConstantVals, @FFMUnsigned int Length);
        @FFMPointer long ConstArray2(@FFMPointer long ElementTy, @FFMPointer long ConstantVals, long Length);
        @FFMPointer long ConstDataArray(@FFMPointer long ElementTy, @FFMPointer long Data, long SizeInBytes);
        @FFMPointer long ConstNamedStruct(@FFMPointer long StructTy, @FFMPointer long ConstantVals, @FFMUnsigned int Count);
        @FFMPointer long GetAggregateElement(@FFMPointer long C, @FFMUnsigned int Idx);
        @FFMPointer long GetElementAsConstant(@FFMPointer long C, @FFMUnsigned int idx);
        @FFMPointer long ConstVector(@FFMPointer long ScalarConstantVals, @FFMUnsigned int Size);
        @FFMPointer long ConstantPtrAuth(@FFMPointer long Ptr, @FFMPointer long Key, @FFMPointer long Disc, @FFMPointer long AddrDisc);
        int GetConstOpcode(@FFMPointer long ConstantVal);
        @FFMPointer long AlignOf(@FFMPointer long Ty);
        @FFMPointer long SizeOf(@FFMPointer long Ty);
        @FFMPointer long ConstNeg(@FFMPointer long ConstantVal);
        @FFMPointer long ConstNSWNeg(@FFMPointer long ConstantVal);
        @FFMPointer long ConstNUWNeg(@FFMPointer long ConstantVal);
        @FFMPointer long ConstFNeg(@FFMPointer long ConstantVal);
        @FFMPointer long ConstNot(@FFMPointer long ConstantVal);
        @FFMPointer long ConstAdd(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstNSWAdd(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstNUWAdd(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstFAdd(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstSub(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstNSWSub(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstNUWSub(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstFSub(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstMul(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstNSWMul(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstNUWMul(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstFMul(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstUDiv(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstExactUDiv(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstSDiv(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstExactSDiv(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstFDiv(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstURem(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstSRem(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstFRem(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstAnd(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstOr(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstXor(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstICmp(@FFMUnsigned int Predicate, @FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstFCmp(@FFMUnsigned int Predicate, @FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstShl(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstLShr(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstAShr(@FFMPointer long LHSConstant, @FFMPointer long RHSConstant);
        @FFMPointer long ConstGEP(@FFMPointer long ConstantVal, @FFMPointer long ConstantIndices, @FFMUnsigned int NumIndices);
        @FFMPointer long ConstGEP2(@FFMPointer long Ty, @FFMPointer long ConstantVal, @FFMPointer long ConstantIndices, @FFMUnsigned int NumIndices);
        @FFMPointer long ConstInBoundsGEP(@FFMPointer long ConstantVal, @FFMPointer long ConstantIndices, @FFMUnsigned int NumIndices);
        @FFMPointer long ConstInBoundsGEP2(@FFMPointer long Ty, @FFMPointer long ConstantVal, @FFMPointer long ConstantIndices, @FFMUnsigned int NumIndices);
        @FFMPointer long ConstGEPWithNoWrapFlags(@FFMPointer long Ty, @FFMPointer long ConstantVal, @FFMPointer long ConstantIndices, @FFMUnsigned int NumIndices, @FFMUnsigned int NoWrapFlags);
        @FFMPointer long ConstTrunc(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstSExt(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstZExt(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstFPTrunc(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstFPExt(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstUIToFP(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstSIToFP(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstFPToUI(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstFPToSI(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstPtrToInt(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstIntToPtr(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstBitCast(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstAddrSpaceCast(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstZExtOrBitCast(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstSExtOrBitCast(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstTruncOrBitCast(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstPointerCast(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstIntCast(@FFMPointer long ConstantVal, @FFMPointer long ToType, @FFMBooleanInt boolean isSigned);
        @FFMPointer long ConstFPCast(@FFMPointer long ConstantVal, @FFMPointer long ToType);
        @FFMPointer long ConstSelect(@FFMPointer long ConstantCondition, @FFMPointer long ConstantIfTrue, @FFMPointer long ConstantIfFalse);
        @FFMPointer long ConstExtractElement(@FFMPointer long VectorConstant, @FFMPointer long IndexConstant);
        @FFMPointer long ConstInsertElement(@FFMPointer long VectorConstant, @FFMPointer long ElementValueConstant, @FFMPointer long IndexConstant);
        @FFMPointer long ConstShuffleVector(@FFMPointer long VectorAConstant, @FFMPointer long VectorBConstant, @FFMPointer long MaskConstant);
        @FFMPointer long ConstExtractValue(@FFMPointer long AggConstant, @FFMPointer long IdxList, @FFMUnsigned int NumIdx);
        @FFMPointer long ConstInsertValue(@FFMPointer long AggConstant, @FFMPointer long ElementValueConstant, @FFMPointer long IdxList, @FFMUnsigned int NumIdx);
        @FFMPointer long BlockAddress(@FFMPointer long F, @FFMPointer long BB);
        @FFMPointer long GetBlockAddressFunction(@FFMPointer long BlockAddr);
        @FFMPointer long GetBlockAddressBasicBlock(@FFMPointer long BlockAddr);
        @FFMPointer long ConstInlineAsm(@FFMPointer long Ty, @FFMPointer long AsmString, @FFMPointer long Constraints, @FFMBooleanInt boolean HasSideEffects, @FFMBooleanInt boolean IsAlignStack);
        @FFMPointer long GetGlobalParent(@FFMPointer long Global);
        @FFMBooleanInt boolean IsDeclaration(@FFMPointer long Global);
        int GetLinkage(@FFMPointer long Global);
        void SetLinkage(@FFMPointer long Global, @FFMUnsigned int Linkage);
        @FFMPointer long GetSection(@FFMPointer long Global);
        void SetSection(@FFMPointer long Global, @FFMPointer long Section);
        int GetVisibility(@FFMPointer long Global);
        void SetVisibility(@FFMPointer long Global, @FFMUnsigned int Viz);
        int GetDLLStorageClass(@FFMPointer long Global);
        void SetDLLStorageClass(@FFMPointer long Global, @FFMUnsigned int Class);
        int GetUnnamedAddress(@FFMPointer long Global);
        void SetUnnamedAddress(@FFMPointer long Global, @FFMUnsigned int UnnamedAddr);
        @FFMPointer long GlobalGetValueType(@FFMPointer long Global);
        @FFMBooleanInt boolean HasUnnamedAddr(@FFMPointer long Global);
        void SetUnnamedAddr(@FFMPointer long Global, @FFMBooleanInt boolean HasUnnamedAddr);
        int GetAlignment(@FFMPointer long V);
        void SetAlignment(@FFMPointer long V, @FFMUnsigned int Bytes);
        void GlobalSetMetadata(@FFMPointer long Global, @FFMUnsigned int Kind, @FFMPointer long MD);
        void GlobalAddMetadata(@FFMPointer long Global, @FFMUnsigned int Kind, @FFMPointer long MD);
        void GlobalEraseMetadata(@FFMPointer long Global, @FFMUnsigned int Kind);
        void GlobalClearMetadata(@FFMPointer long Global);
        void GlobalAddDebugInfo(@FFMPointer long Global, @FFMPointer long GVE);
        @FFMPointer long GlobalCopyAllMetadata(@FFMPointer long Value, @FFMPointer long NumEntries);
        void DisposeValueMetadataEntries(@FFMPointer long Entries);
        int ValueMetadataEntriesGetKind(@FFMPointer long Entries, @FFMUnsigned int Index);
        @FFMPointer long ValueMetadataEntriesGetMetadata(@FFMPointer long Entries, @FFMUnsigned int Index);
        @FFMPointer long AddGlobal(@FFMPointer long M, @FFMPointer long Ty, @FFMPointer long Name);
        @FFMPointer long AddGlobalInAddressSpace(@FFMPointer long M, @FFMPointer long Ty, @FFMPointer long Name, @FFMUnsigned int AddressSpace);
        @FFMPointer long GetNamedGlobal(@FFMPointer long M, @FFMPointer long Name);
        @FFMPointer long GetNamedGlobalWithLength(@FFMPointer long M, @FFMPointer long Name, long Length);
        @FFMPointer long GetFirstGlobal(@FFMPointer long M);
        @FFMPointer long GetLastGlobal(@FFMPointer long M);
        @FFMPointer long GetNextGlobal(@FFMPointer long GlobalVar);
        @FFMPointer long GetPreviousGlobal(@FFMPointer long GlobalVar);
        void DeleteGlobal(@FFMPointer long GlobalVar);
        @FFMPointer long GetInitializer(@FFMPointer long GlobalVar);
        void SetInitializer(@FFMPointer long GlobalVar, @FFMPointer long ConstantVal);
        @FFMBooleanInt boolean IsThreadLocal(@FFMPointer long GlobalVar);
        void SetThreadLocal(@FFMPointer long GlobalVar, @FFMBooleanInt boolean IsThreadLocal);
        @FFMBooleanInt boolean IsGlobalConstant(@FFMPointer long GlobalVar);
        void SetGlobalConstant(@FFMPointer long GlobalVar, @FFMBooleanInt boolean IsConstant);
        int GetThreadLocalMode(@FFMPointer long GlobalVar);
        void SetThreadLocalMode(@FFMPointer long GlobalVar, @FFMUnsigned int Mode);
        @FFMBooleanInt boolean IsExternallyInitialized(@FFMPointer long GlobalVar);
        void SetExternallyInitialized(@FFMPointer long GlobalVar, @FFMBooleanInt boolean IsExtInit);
        @FFMPointer long AddAlias(@FFMPointer long M, @FFMPointer long Ty, @FFMPointer long Aliasee, @FFMPointer long Name);
        @FFMPointer long AddAlias2(@FFMPointer long M, @FFMPointer long ValueTy, @FFMUnsigned int AddrSpace, @FFMPointer long Aliasee, @FFMPointer long Name);
        @FFMPointer long GetNamedGlobalAlias(@FFMPointer long M, @FFMPointer long Name, long NameLen);
        @FFMPointer long GetFirstGlobalAlias(@FFMPointer long M);
        @FFMPointer long GetLastGlobalAlias(@FFMPointer long M);
        @FFMPointer long GetNextGlobalAlias(@FFMPointer long GA);
        @FFMPointer long GetPreviousGlobalAlias(@FFMPointer long GA);
        @FFMPointer long AliasGetAliasee(@FFMPointer long Alias);
        void AliasSetAliasee(@FFMPointer long Alias, @FFMPointer long Aliasee);
        void DeleteFunction(@FFMPointer long Fn);
        @FFMBooleanInt boolean HasPersonalityFn(@FFMPointer long Fn);
        @FFMPointer long GetPersonalityFn(@FFMPointer long Fn);
        void SetPersonalityFn(@FFMPointer long Fn, @FFMPointer long PersonalityFn);
        int LookupIntrinsicID(@FFMPointer long Name, long NameLen);
        int GetIntrinsicID(@FFMPointer long Fn);
        @FFMPointer long GetIntrinsicDeclaration(@FFMPointer long Mod, @FFMUnsigned int ID, @FFMPointer long ParamTypes, long ParamCount);
        @FFMPointer long IntrinsicGetType(@FFMPointer long Ctx, @FFMUnsigned int ID, @FFMPointer long ParamTypes, long ParamCount);
        @FFMPointer long IntrinsicGetName(@FFMUnsigned int ID, @FFMPointer long NameLength);
        @FFMPointer long IntrinsicCopyOverloadedName(@FFMUnsigned int ID, @FFMPointer long ParamTypes, long ParamCount, @FFMPointer long NameLength);
        @FFMPointer long IntrinsicCopyOverloadedName2(@FFMPointer long Mod, @FFMUnsigned int ID, @FFMPointer long ParamTypes, long ParamCount, @FFMPointer long NameLength);
        @FFMBooleanInt boolean IntrinsicIsOverloaded(@FFMUnsigned int ID);
        int GetFunctionCallConv(@FFMPointer long Fn);
        void SetFunctionCallConv(@FFMPointer long Fn, @FFMUnsigned int CC);
        @FFMPointer long GetGC(@FFMPointer long Fn);
        void SetGC(@FFMPointer long Fn, @FFMPointer long Name);
        @FFMPointer long GetPrefixData(@FFMPointer long Fn);
        @FFMBooleanInt boolean HasPrefixData(@FFMPointer long Fn);
        void SetPrefixData(@FFMPointer long Fn, @FFMPointer long prefixData);
        @FFMPointer long GetPrologueData(@FFMPointer long Fn);
        @FFMBooleanInt boolean HasPrologueData(@FFMPointer long Fn);
        void SetPrologueData(@FFMPointer long Fn, @FFMPointer long prologueData);
        void AddAttributeAtIndex(@FFMPointer long F, @FFMUnsigned int Idx, @FFMPointer long A);
        int GetAttributeCountAtIndex(@FFMPointer long F, @FFMUnsigned int Idx);
        void GetAttributesAtIndex(@FFMPointer long F, @FFMUnsigned int Idx, @FFMPointer long Attrs);
        @FFMPointer long GetEnumAttributeAtIndex(@FFMPointer long F, @FFMUnsigned int Idx, @FFMUnsigned int KindID);
        @FFMPointer long GetStringAttributeAtIndex(@FFMPointer long F, @FFMUnsigned int Idx, @FFMPointer long K, @FFMUnsigned int KLen);
        void RemoveEnumAttributeAtIndex(@FFMPointer long F, @FFMUnsigned int Idx, @FFMUnsigned int KindID);
        void RemoveStringAttributeAtIndex(@FFMPointer long F, @FFMUnsigned int Idx, @FFMPointer long K, @FFMUnsigned int KLen);
        void AddTargetDependentFunctionAttr(@FFMPointer long Fn, @FFMPointer long A, @FFMPointer long V);
        int CountParams(@FFMPointer long Fn);
        void GetParams(@FFMPointer long Fn, @FFMPointer long Params);
        @FFMPointer long GetParam(@FFMPointer long Fn, @FFMUnsigned int Index);
        @FFMPointer long GetParamParent(@FFMPointer long Inst);
        @FFMPointer long GetFirstParam(@FFMPointer long Fn);
        @FFMPointer long GetLastParam(@FFMPointer long Fn);
        @FFMPointer long GetNextParam(@FFMPointer long Arg);
        @FFMPointer long GetPreviousParam(@FFMPointer long Arg);
        void SetParamAlignment(@FFMPointer long Arg, @FFMUnsigned int Align);
        @FFMPointer long AddGlobalIFunc(@FFMPointer long M, @FFMPointer long Name, long NameLen, @FFMPointer long Ty, @FFMUnsigned int AddrSpace, @FFMPointer long Resolver);
        @FFMPointer long GetNamedGlobalIFunc(@FFMPointer long M, @FFMPointer long Name, long NameLen);
        @FFMPointer long GetFirstGlobalIFunc(@FFMPointer long M);
        @FFMPointer long GetLastGlobalIFunc(@FFMPointer long M);
        @FFMPointer long GetNextGlobalIFunc(@FFMPointer long IFunc);
        @FFMPointer long GetPreviousGlobalIFunc(@FFMPointer long IFunc);
        @FFMPointer long GetGlobalIFuncResolver(@FFMPointer long IFunc);
        void SetGlobalIFuncResolver(@FFMPointer long IFunc, @FFMPointer long Resolver);
        void EraseGlobalIFunc(@FFMPointer long IFunc);
        void RemoveGlobalIFunc(@FFMPointer long IFunc);
        @FFMPointer long MDStringInContext2(@FFMPointer long C, @FFMPointer long Str, long SLen);
        @FFMPointer long MDNodeInContext2(@FFMPointer long C, @FFMPointer long MDs, long Count);
        @FFMPointer long MDStringInContext(@FFMPointer long C, @FFMPointer long Str, @FFMUnsigned int SLen);
        @FFMPointer long MDString(@FFMPointer long Str, @FFMUnsigned int SLen);
        @FFMPointer long MDNodeInContext(@FFMPointer long C, @FFMPointer long Vals, @FFMUnsigned int Count);
        @FFMPointer long MDNode(@FFMPointer long Vals, @FFMUnsigned int Count);
        @FFMPointer long CreateOperandBundle(@FFMPointer long Tag, long TagLen, @FFMPointer long Args, @FFMUnsigned int NumArgs);
        void DisposeOperandBundle(@FFMPointer long Bundle);
        @FFMPointer long GetOperandBundleTag(@FFMPointer long Bundle, @FFMPointer long Len);
        int GetNumOperandBundleArgs(@FFMPointer long Bundle);
        @FFMPointer long GetOperandBundleArgAtIndex(@FFMPointer long Bundle, @FFMUnsigned int Index);
        @FFMPointer long MetadataAsValue(@FFMPointer long C, @FFMPointer long MD);
        @FFMPointer long ValueAsMetadata(@FFMPointer long Val);
        @FFMPointer long GetMDString(@FFMPointer long V, @FFMPointer long Length);
        int GetMDNodeNumOperands(@FFMPointer long V);
        void GetMDNodeOperands(@FFMPointer long V, @FFMPointer long Dest);
        void ReplaceMDNodeOperandWith(@FFMPointer long V, @FFMUnsigned int Index, @FFMNullable @FFMPointer long Replacement);
        @FFMPointer long BasicBlockAsValue(@FFMPointer long BB);
        @FFMBooleanInt boolean ValueIsBasicBlock(@FFMPointer long Val);
        @FFMPointer long ValueAsBasicBlock(@FFMPointer long Val);
        @FFMPointer long GetBasicBlockName(@FFMPointer long BB);
        @FFMPointer long GetBasicBlockParent(@FFMPointer long BB);
        @FFMPointer long GetBasicBlockTerminator(@FFMPointer long BB);
        int CountBasicBlocks(@FFMPointer long Fn);
        void GetBasicBlocks(@FFMPointer long Fn, @FFMPointer long BasicBlocks);
        @FFMPointer long GetFirstBasicBlock(@FFMPointer long Fn);
        @FFMPointer long GetLastBasicBlock(@FFMPointer long Fn);
        @FFMPointer long GetNextBasicBlock(@FFMPointer long BB);
        @FFMPointer long GetPreviousBasicBlock(@FFMPointer long BB);
        @FFMPointer long GetEntryBasicBlock(@FFMPointer long Fn);
        void InsertExistingBasicBlockAfterInsertBlock(@FFMPointer long Builder, @FFMPointer long BB);
        void AppendExistingBasicBlock(@FFMPointer long Fn, @FFMPointer long BB);
        @FFMPointer long CreateBasicBlockInContext(@FFMPointer long C, @FFMPointer long Name);
        @FFMPointer long AppendBasicBlockInContext(@FFMPointer long C, @FFMPointer long Fn, @FFMPointer long Name);
        @FFMPointer long AppendBasicBlock(@FFMPointer long Fn, @FFMPointer long Name);
        @FFMPointer long InsertBasicBlockInContext(@FFMPointer long C, @FFMPointer long BB, @FFMPointer long Name);
        @FFMPointer long InsertBasicBlock(@FFMPointer long InsertBeforeBB, @FFMPointer long Name);
        void DeleteBasicBlock(@FFMPointer long BB);
        void RemoveBasicBlockFromParent(@FFMPointer long BB);
        void MoveBasicBlockBefore(@FFMPointer long BB, @FFMPointer long MovePos);
        void MoveBasicBlockAfter(@FFMPointer long BB, @FFMPointer long MovePos);
        @FFMPointer long GetFirstInstruction(@FFMPointer long BB);
        @FFMPointer long GetLastInstruction(@FFMPointer long BB);
        @FFMBooleanInt boolean HasMetadata(@FFMPointer long Val);
        @FFMPointer long GetMetadata(@FFMPointer long Val, @FFMUnsigned int KindID);
        void SetMetadata(@FFMPointer long Val, @FFMUnsigned int KindID, @FFMPointer long Node);
        @FFMPointer long InstructionGetAllMetadataOtherThanDebugLoc(@FFMPointer long Instr, @FFMPointer long NumEntries);
        @FFMPointer long GetInstructionParent(@FFMPointer long Inst);
        @FFMPointer long GetNextInstruction(@FFMPointer long Inst);
        @FFMPointer long GetPreviousInstruction(@FFMPointer long Inst);
        void InstructionRemoveFromParent(@FFMPointer long Inst);
        void InstructionEraseFromParent(@FFMPointer long Inst);
        void DeleteInstruction(@FFMPointer long Inst);
        int GetInstructionOpcode(@FFMPointer long Inst);
        int GetICmpPredicate(@FFMPointer long Inst);
        @FFMBooleanInt boolean GetICmpSameSign(@FFMPointer long Inst);
        void SetICmpSameSign(@FFMPointer long Inst, @FFMBooleanInt boolean SameSign);
        int GetFCmpPredicate(@FFMPointer long Inst);
        @FFMPointer long InstructionClone(@FFMPointer long Inst);
        @FFMPointer long IsATerminatorInst(@FFMPointer long Inst);
        @FFMPointer long GetFirstDbgRecord(@FFMPointer long Inst);
        @FFMPointer long GetLastDbgRecord(@FFMPointer long Inst);
        @FFMPointer long GetNextDbgRecord(@FFMPointer long DbgRecord);
        @FFMPointer long GetPreviousDbgRecord(@FFMPointer long DbgRecord);
        @FFMPointer long DbgRecordGetDebugLoc(@FFMPointer long Rec);
        int DbgRecordGetKind(@FFMPointer long Rec);
        @FFMPointer long DbgVariableRecordGetValue(@FFMPointer long Rec, @FFMUnsigned int OpIdx);
        @FFMPointer long DbgVariableRecordGetVariable(@FFMPointer long Rec);
        @FFMPointer long DbgVariableRecordGetExpression(@FFMPointer long Rec);
        int GetNumArgOperands(@FFMPointer long Instr);
        void SetInstructionCallConv(@FFMPointer long Instr, @FFMUnsigned int CC);
        int GetInstructionCallConv(@FFMPointer long Instr);
        void SetInstrParamAlignment(@FFMPointer long Instr, @FFMUnsigned int index, @FFMUnsigned int Align);
        void AddCallSiteAttribute(@FFMPointer long C, @FFMUnsigned int Idx, @FFMPointer long A);
        int GetCallSiteAttributeCount(@FFMPointer long C, @FFMUnsigned int Idx);
        void GetCallSiteAttributes(@FFMPointer long C, @FFMUnsigned int Idx, @FFMPointer long Attrs);
        @FFMPointer long GetCallSiteEnumAttribute(@FFMPointer long C, @FFMUnsigned int Idx, @FFMUnsigned int KindID);
        @FFMPointer long GetCallSiteStringAttribute(@FFMPointer long C, @FFMUnsigned int Idx, @FFMPointer long K, @FFMUnsigned int KLen);
        void RemoveCallSiteEnumAttribute(@FFMPointer long C, @FFMUnsigned int Idx, @FFMUnsigned int KindID);
        void RemoveCallSiteStringAttribute(@FFMPointer long C, @FFMUnsigned int Idx, @FFMPointer long K, @FFMUnsigned int KLen);
        @FFMPointer long GetCalledFunctionType(@FFMPointer long C);
        @FFMPointer long GetCalledValue(@FFMPointer long Instr);
        int GetNumOperandBundles(@FFMPointer long C);
        @FFMPointer long GetOperandBundleAtIndex(@FFMPointer long C, @FFMUnsigned int Index);
        @FFMBooleanInt boolean IsTailCall(@FFMPointer long CallInst);
        void SetTailCall(@FFMPointer long CallInst, @FFMBooleanInt boolean IsTailCall);
        int GetTailCallKind(@FFMPointer long CallInst);
        void SetTailCallKind(@FFMPointer long CallInst, @FFMUnsigned int kind);
        @FFMPointer long GetNormalDest(@FFMPointer long InvokeInst);
        @FFMPointer long GetUnwindDest(@FFMPointer long InvokeInst);
        void SetNormalDest(@FFMPointer long InvokeInst, @FFMPointer long B);
        void SetUnwindDest(@FFMPointer long InvokeInst, @FFMPointer long B);
        @FFMPointer long GetCallBrDefaultDest(@FFMPointer long CallBr);
        int GetCallBrNumIndirectDests(@FFMPointer long CallBr);
        @FFMPointer long GetCallBrIndirectDest(@FFMPointer long CallBr, @FFMUnsigned int Idx);
        int GetNumSuccessors(@FFMPointer long Term);
        @FFMPointer long GetSuccessor(@FFMPointer long Term, @FFMUnsigned int i);
        void SetSuccessor(@FFMPointer long Term, @FFMUnsigned int i, @FFMPointer long block);
        @FFMBooleanInt boolean IsConditional(@FFMPointer long Branch);
        @FFMPointer long GetCondition(@FFMPointer long Branch);
        void SetCondition(@FFMPointer long Branch, @FFMPointer long Cond);
        @FFMPointer long GetSwitchDefaultDest(@FFMPointer long SwitchInstr);
        @FFMPointer long GetSwitchCaseValue(@FFMPointer long SwitchInstr, @FFMUnsigned int i);
        void SetSwitchCaseValue(@FFMPointer long SwitchInstr, @FFMUnsigned int i, @FFMPointer long CaseValue);
        @FFMPointer long GetAllocatedType(@FFMPointer long Alloca);
        @FFMBooleanInt boolean IsInBounds(@FFMPointer long GEP);
        void SetIsInBounds(@FFMPointer long GEP, @FFMBooleanInt boolean InBounds);
        @FFMPointer long GetGEPSourceElementType(@FFMPointer long GEP);
        int GEPGetNoWrapFlags(@FFMPointer long GEP);
        void GEPSetNoWrapFlags(@FFMPointer long GEP, @FFMUnsigned int NoWrapFlags);
        void AddIncoming(@FFMPointer long PhiNode, @FFMPointer long IncomingValues, @FFMPointer long IncomingBlocks, @FFMUnsigned int Count);
        int CountIncoming(@FFMPointer long PhiNode);
        @FFMPointer long GetIncomingValue(@FFMPointer long PhiNode, @FFMUnsigned int Index);
        @FFMPointer long GetIncomingBlock(@FFMPointer long PhiNode, @FFMUnsigned int Index);
        int GetNumIndices(@FFMPointer long Inst);
        @FFMPointer long GetIndices(@FFMPointer long Inst);
        @FFMPointer long CreateBuilderInContext(@FFMPointer long C);
        @FFMPointer long CreateBuilder();
        void PositionBuilder(@FFMPointer long Builder, @FFMPointer long Block, @FFMNullable @FFMPointer long Instr);
        void PositionBuilderBeforeDbgRecords(@FFMPointer long Builder, @FFMPointer long Block, @FFMNullable @FFMPointer long Instr);
        void PositionBuilderBefore(@FFMPointer long Builder, @FFMPointer long Instr);
        void PositionBuilderBeforeInstrAndDbgRecords(@FFMPointer long Builder, @FFMPointer long Instr);
        void PositionBuilderAtEnd(@FFMPointer long Builder, @FFMPointer long Block);
        @FFMPointer long GetInsertBlock(@FFMPointer long Builder);
        void ClearInsertionPosition(@FFMPointer long Builder);
        void InsertIntoBuilder(@FFMPointer long Builder, @FFMPointer long Instr);
        void InsertIntoBuilderWithName(@FFMPointer long Builder, @FFMPointer long Instr, @FFMPointer long Name);
        void DisposeBuilder(@FFMPointer long Builder);
        @FFMPointer long GetCurrentDebugLocation2(@FFMPointer long Builder);
        void SetCurrentDebugLocation2(@FFMPointer long Builder, @FFMNullable @FFMPointer long Loc);
        void SetInstDebugLocation(@FFMPointer long Builder, @FFMPointer long Inst);
        void AddMetadataToInst(@FFMPointer long Builder, @FFMPointer long Inst);
        @FFMPointer long BuilderGetDefaultFPMathTag(@FFMPointer long Builder);
        void BuilderSetDefaultFPMathTag(@FFMPointer long Builder, @FFMNullable @FFMPointer long FPMathTag);
        @FFMPointer long GetBuilderContext(@FFMPointer long Builder);
        void SetCurrentDebugLocation(@FFMPointer long Builder, @FFMPointer long L);
        @FFMPointer long GetCurrentDebugLocation(@FFMPointer long Builder);
        @FFMPointer long BuildRetVoid(@FFMPointer long Builder);
        @FFMPointer long BuildRet(@FFMPointer long Builder, @FFMPointer long V);
        @FFMPointer long BuildAggregateRet(@FFMPointer long Builder, @FFMPointer long RetVals, @FFMUnsigned int N);
        @FFMPointer long BuildBr(@FFMPointer long Builder, @FFMPointer long Dest);
        @FFMPointer long BuildCondBr(@FFMPointer long Builder, @FFMPointer long If, @FFMPointer long Then, @FFMPointer long Else);
        @FFMPointer long BuildSwitch(@FFMPointer long Builder, @FFMPointer long V, @FFMPointer long Else, @FFMUnsigned int NumCases);
        @FFMPointer long BuildIndirectBr(@FFMPointer long B, @FFMPointer long Addr, @FFMUnsigned int NumDests);
        @FFMPointer long BuildCallBr(@FFMPointer long B, @FFMPointer long Ty, @FFMPointer long Fn, @FFMPointer long DefaultDest, @FFMPointer long IndirectDests, @FFMUnsigned int NumIndirectDests, @FFMPointer long Args, @FFMUnsigned int NumArgs, @FFMPointer long Bundles, @FFMUnsigned int NumBundles, @FFMPointer long Name);
        @FFMPointer long BuildInvoke(@FFMPointer long Builder, @FFMPointer long Fn, @FFMPointer long Args, @FFMUnsigned int NumArgs, @FFMPointer long Then, @FFMPointer long Catch, @FFMPointer long Name);
        @FFMPointer long BuildInvoke2(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long Fn, @FFMPointer long Args, @FFMUnsigned int NumArgs, @FFMPointer long Then, @FFMPointer long Catch, @FFMPointer long Name);
        @FFMPointer long BuildInvokeWithOperandBundles(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long Fn, @FFMPointer long Args, @FFMUnsigned int NumArgs, @FFMPointer long Then, @FFMPointer long Catch, @FFMPointer long Bundles, @FFMUnsigned int NumBundles, @FFMPointer long Name);
        @FFMPointer long BuildUnreachable(@FFMPointer long Builder);
        @FFMPointer long BuildResume(@FFMPointer long B, @FFMPointer long Exn);
        @FFMPointer long BuildLandingPad(@FFMPointer long B, @FFMPointer long Ty, @FFMPointer long PersFn, @FFMUnsigned int NumClauses, @FFMPointer long Name);
        @FFMPointer long BuildCleanupRet(@FFMPointer long B, @FFMPointer long CatchPad, @FFMPointer long BB);
        @FFMPointer long BuildCatchRet(@FFMPointer long B, @FFMPointer long CatchPad, @FFMPointer long BB);
        @FFMPointer long BuildCatchPad(@FFMPointer long B, @FFMPointer long ParentPad, @FFMPointer long Args, @FFMUnsigned int NumArgs, @FFMPointer long Name);
        @FFMPointer long BuildCleanupPad(@FFMPointer long B, @FFMPointer long ParentPad, @FFMPointer long Args, @FFMUnsigned int NumArgs, @FFMPointer long Name);
        @FFMPointer long BuildCatchSwitch(@FFMPointer long B, @FFMPointer long ParentPad, @FFMPointer long UnwindBB, @FFMUnsigned int NumHandlers, @FFMPointer long Name);
        void AddCase(@FFMPointer long Switch, @FFMPointer long OnVal, @FFMPointer long Dest);
        void AddDestination(@FFMPointer long IndirectBr, @FFMPointer long Dest);
        int GetNumClauses(@FFMPointer long LandingPad);
        @FFMPointer long GetClause(@FFMPointer long LandingPad, @FFMUnsigned int Idx);
        void AddClause(@FFMPointer long LandingPad, @FFMPointer long ClauseVal);
        @FFMBooleanInt boolean IsCleanup(@FFMPointer long LandingPad);
        void SetCleanup(@FFMPointer long LandingPad, @FFMBooleanInt boolean Val);
        void AddHandler(@FFMPointer long CatchSwitch, @FFMPointer long Dest);
        int GetNumHandlers(@FFMPointer long CatchSwitch);
        void GetHandlers(@FFMPointer long CatchSwitch, @FFMPointer long Handlers);
        @FFMPointer long GetArgOperand(@FFMPointer long Funclet, @FFMUnsigned int i);
        void SetArgOperand(@FFMPointer long Funclet, @FFMUnsigned int i, @FFMPointer long value);
        @FFMPointer long GetParentCatchSwitch(@FFMPointer long CatchPad);
        void SetParentCatchSwitch(@FFMPointer long CatchPad, @FFMPointer long CatchSwitch);
        @FFMPointer long BuildAdd(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildNSWAdd(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildNUWAdd(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildFAdd(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildSub(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildNSWSub(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildNUWSub(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildFSub(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildMul(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildNSWMul(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildNUWMul(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildFMul(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildUDiv(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildExactUDiv(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildSDiv(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildExactSDiv(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildFDiv(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildURem(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildSRem(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildFRem(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildShl(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildLShr(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildAShr(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildAnd(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildOr(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildXor(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildBinOp(@FFMPointer long B, @FFMUnsigned int Op, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildNeg(@FFMPointer long Builder, @FFMPointer long V, @FFMPointer long Name);
        @FFMPointer long BuildNSWNeg(@FFMPointer long B, @FFMPointer long V, @FFMPointer long Name);
        @FFMPointer long BuildNUWNeg(@FFMPointer long B, @FFMPointer long V, @FFMPointer long Name);
        @FFMPointer long BuildFNeg(@FFMPointer long Builder, @FFMPointer long V, @FFMPointer long Name);
        @FFMBooleanInt boolean GetNUW(@FFMPointer long ArithInst);
        void SetNUW(@FFMPointer long ArithInst, @FFMBooleanInt boolean HasNUW);
        @FFMBooleanInt boolean GetNSW(@FFMPointer long ArithInst);
        void SetNSW(@FFMPointer long ArithInst, @FFMBooleanInt boolean HasNSW);
        @FFMBooleanInt boolean GetExact(@FFMPointer long DivOrShrInst);
        void SetExact(@FFMPointer long DivOrShrInst, @FFMBooleanInt boolean IsExact);
        @FFMBooleanInt boolean GetNNeg(@FFMPointer long NonNegInst);
        void SetNNeg(@FFMPointer long NonNegInst, @FFMBooleanInt boolean IsNonNeg);
        int GetFastMathFlags(@FFMPointer long FPMathInst);
        void SetFastMathFlags(@FFMPointer long FPMathInst, @FFMUnsigned int FMF);
        @FFMBooleanInt boolean CanValueUseFastMathFlags(@FFMPointer long Inst);
        @FFMBooleanInt boolean GetIsDisjoint(@FFMPointer long Inst);
        void SetIsDisjoint(@FFMPointer long Inst, @FFMBooleanInt boolean IsDisjoint);
        @FFMPointer long BuildNot(@FFMPointer long Builder, @FFMPointer long V, @FFMPointer long Name);
        @FFMPointer long BuildMalloc(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long Name);
        @FFMPointer long BuildArrayMalloc(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long Val, @FFMPointer long Name);
        @FFMPointer long BuildMemSet(@FFMPointer long B, @FFMPointer long Ptr, @FFMPointer long Val, @FFMPointer long Len, @FFMUnsigned int Align);
        @FFMPointer long BuildMemCpy(@FFMPointer long B, @FFMPointer long Dst, @FFMUnsigned int DstAlign, @FFMPointer long Src, @FFMUnsigned int SrcAlign, @FFMPointer long Size);
        @FFMPointer long BuildMemMove(@FFMPointer long B, @FFMPointer long Dst, @FFMUnsigned int DstAlign, @FFMPointer long Src, @FFMUnsigned int SrcAlign, @FFMPointer long Size);
        @FFMPointer long BuildAlloca(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long Name);
        @FFMPointer long BuildArrayAlloca(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long Val, @FFMPointer long Name);
        @FFMPointer long BuildFree(@FFMPointer long Builder, @FFMPointer long PointerVal);
        @FFMPointer long BuildLoad(@FFMPointer long Builder, @FFMPointer long PointerVal, @FFMPointer long Name);
        @FFMPointer long BuildLoad2(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long PointerVal, @FFMPointer long Name);
        @FFMPointer long BuildStore(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long Ptr);
        @FFMPointer long BuildGEP(@FFMPointer long B, @FFMPointer long Pointer, @FFMPointer long Indices, @FFMUnsigned int NumIndices, @FFMPointer long Name);
        @FFMPointer long BuildInBoundsGEP(@FFMPointer long B, @FFMPointer long Pointer, @FFMPointer long Indices, @FFMUnsigned int NumIndices, @FFMPointer long Name);
        @FFMPointer long BuildStructGEP(@FFMPointer long B, @FFMPointer long Pointer, @FFMUnsigned int Idx, @FFMPointer long Name);
        @FFMPointer long BuildGEP2(@FFMPointer long B, @FFMPointer long Ty, @FFMPointer long Pointer, @FFMPointer long Indices, @FFMUnsigned int NumIndices, @FFMPointer long Name);
        @FFMPointer long BuildInBoundsGEP2(@FFMPointer long B, @FFMPointer long Ty, @FFMPointer long Pointer, @FFMPointer long Indices, @FFMUnsigned int NumIndices, @FFMPointer long Name);
        @FFMPointer long BuildGEPWithNoWrapFlags(@FFMPointer long B, @FFMPointer long Ty, @FFMPointer long Pointer, @FFMPointer long Indices, @FFMUnsigned int NumIndices, @FFMPointer long Name, @FFMUnsigned int NoWrapFlags);
        @FFMPointer long BuildStructGEP2(@FFMPointer long B, @FFMPointer long Ty, @FFMPointer long Pointer, @FFMUnsigned int Idx, @FFMPointer long Name);
        @FFMPointer long BuildGlobalString(@FFMPointer long B, @FFMPointer long Str, @FFMPointer long Name);
        @FFMPointer long BuildGlobalStringPtr(@FFMPointer long B, @FFMPointer long Str, @FFMPointer long Name);
        @FFMBooleanInt boolean GetVolatile(@FFMPointer long Inst);
        void SetVolatile(@FFMPointer long MemoryAccessInst, @FFMBooleanInt boolean IsVolatile);
        @FFMBooleanInt boolean GetWeak(@FFMPointer long CmpXchgInst);
        void SetWeak(@FFMPointer long CmpXchgInst, @FFMBooleanInt boolean IsWeak);
        int GetOrdering(@FFMPointer long MemoryAccessInst);
        void SetOrdering(@FFMPointer long MemoryAccessInst, @FFMUnsigned int Ordering);
        int GetAtomicRMWBinOp(@FFMPointer long AtomicRMWInst);
        void SetAtomicRMWBinOp(@FFMPointer long AtomicRMWInst, @FFMUnsigned int BinOp);
        @FFMPointer long BuildTrunc(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildZExt(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildSExt(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildFPToUI(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildFPToSI(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildUIToFP(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildSIToFP(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildFPTrunc(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildFPExt(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildPtrToInt(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildIntToPtr(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildBitCast(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildAddrSpaceCast(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildZExtOrBitCast(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildSExtOrBitCast(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildTruncOrBitCast(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildCast(@FFMPointer long B, @FFMUnsigned int Op, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildPointerCast(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildIntCast2(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMBooleanInt boolean IsSigned, @FFMPointer long Name);
        @FFMPointer long BuildIntCast(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        int GetCastOpcode(@FFMPointer long Src, @FFMBooleanInt boolean SrcIsSigned, @FFMPointer long DestTy, @FFMBooleanInt boolean DestIsSigned);
        @FFMPointer long BuildFPCast(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long DestTy, @FFMPointer long Name);
        @FFMPointer long BuildICmp(@FFMPointer long Builder, @FFMUnsigned int Op, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildFCmp(@FFMPointer long Builder, @FFMUnsigned int Op, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildPhi(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long Name);
        @FFMPointer long BuildCall(@FFMPointer long Builder, @FFMPointer long Fn, @FFMPointer long Args, @FFMUnsigned int NumArgs, @FFMPointer long Name);
        @FFMPointer long BuildCall2(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long Fn, @FFMPointer long Args, @FFMUnsigned int NumArgs, @FFMPointer long Name);
        @FFMPointer long BuildCallWithOperandBundles(@FFMPointer long Builder, @FFMPointer long Ty, @FFMPointer long Fn, @FFMPointer long Args, @FFMUnsigned int NumArgs, @FFMPointer long Bundles, @FFMUnsigned int NumBundles, @FFMPointer long Name);
        @FFMPointer long BuildSelect(@FFMPointer long Builder, @FFMPointer long If, @FFMPointer long Then, @FFMPointer long Else, @FFMPointer long Name);
        @FFMPointer long BuildVAArg(@FFMPointer long Builder, @FFMPointer long List, @FFMPointer long Ty, @FFMPointer long Name);
        @FFMPointer long BuildExtractElement(@FFMPointer long Builder, @FFMPointer long VecVal, @FFMPointer long Index, @FFMPointer long Name);
        @FFMPointer long BuildInsertElement(@FFMPointer long Builder, @FFMPointer long VecVal, @FFMPointer long EltVal, @FFMPointer long Index, @FFMPointer long Name);
        @FFMPointer long BuildShuffleVector(@FFMPointer long Builder, @FFMPointer long V1, @FFMPointer long V2, @FFMPointer long Mask, @FFMPointer long Name);
        @FFMPointer long BuildExtractValue(@FFMPointer long Builder, @FFMPointer long AggVal, @FFMUnsigned int Index, @FFMPointer long Name);
        @FFMPointer long BuildInsertValue(@FFMPointer long Builder, @FFMPointer long AggVal, @FFMPointer long EltVal, @FFMUnsigned int Index, @FFMPointer long Name);
        @FFMPointer long BuildFreeze(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long Name);
        @FFMPointer long BuildIsNull(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long Name);
        @FFMPointer long BuildIsNotNull(@FFMPointer long Builder, @FFMPointer long Val, @FFMPointer long Name);
        @FFMPointer long BuildPtrDiff(@FFMPointer long Builder, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildPtrDiff2(@FFMPointer long Builder, @FFMPointer long ElemTy, @FFMPointer long LHS, @FFMPointer long RHS, @FFMPointer long Name);
        @FFMPointer long BuildFence(@FFMPointer long B, @FFMUnsigned int ordering, @FFMBooleanInt boolean singleThread, @FFMPointer long Name);
        @FFMPointer long BuildFenceSyncScope(@FFMPointer long B, @FFMUnsigned int ordering, @FFMUnsigned int SSID, @FFMPointer long Name);
        @FFMPointer long BuildAtomicRMW(@FFMPointer long B, @FFMUnsigned int op, @FFMPointer long PTR, @FFMPointer long Val, @FFMUnsigned int ordering, @FFMBooleanInt boolean singleThread);
        @FFMPointer long BuildAtomicRMWSyncScope(@FFMPointer long B, @FFMUnsigned int op, @FFMPointer long PTR, @FFMPointer long Val, @FFMUnsigned int ordering, @FFMUnsigned int SSID);
        @FFMPointer long BuildAtomicCmpXchg(@FFMPointer long B, @FFMPointer long Ptr, @FFMPointer long Cmp, @FFMPointer long New, @FFMUnsigned int SuccessOrdering, @FFMUnsigned int FailureOrdering, @FFMBooleanInt boolean SingleThread);
        @FFMPointer long BuildAtomicCmpXchgSyncScope(@FFMPointer long B, @FFMPointer long Ptr, @FFMPointer long Cmp, @FFMPointer long New, @FFMUnsigned int SuccessOrdering, @FFMUnsigned int FailureOrdering, @FFMUnsigned int SSID);
        int GetNumMaskElements(@FFMPointer long ShuffleVectorInst);
        int GetUndefMaskElem();
        int GetMaskValue(@FFMPointer long ShuffleVectorInst, @FFMUnsigned int Elt);
        @FFMBooleanInt boolean IsAtomicSingleThread(@FFMPointer long AtomicInst);
        void SetAtomicSingleThread(@FFMPointer long AtomicInst, @FFMBooleanInt boolean SingleThread);
        @FFMBooleanInt boolean IsAtomic(@FFMPointer long Inst);
        int GetAtomicSyncScopeID(@FFMPointer long AtomicInst);
        void SetAtomicSyncScopeID(@FFMPointer long AtomicInst, @FFMUnsigned int SSID);
        int GetCmpXchgSuccessOrdering(@FFMPointer long CmpXchgInst);
        void SetCmpXchgSuccessOrdering(@FFMPointer long CmpXchgInst, @FFMUnsigned int Ordering);
        int GetCmpXchgFailureOrdering(@FFMPointer long CmpXchgInst);
        void SetCmpXchgFailureOrdering(@FFMPointer long CmpXchgInst, @FFMUnsigned int Ordering);
        @FFMPointer long CreateModuleProviderForExistingModule(@FFMPointer long M);
        void DisposeModuleProvider(@FFMPointer long M);
        @FFMBooleanInt boolean CreateMemoryBufferWithContentsOfFile(@FFMPointer long Path, @FFMPointer long OutMemBuf, @FFMPointer long OutMessage);
        @FFMBooleanInt boolean CreateMemoryBufferWithSTDIN(@FFMPointer long OutMemBuf, @FFMPointer long OutMessage);
        @FFMPointer long CreateMemoryBufferWithMemoryRange(@FFMPointer long InputData, long InputDataLength, @FFMPointer long BufferName, @FFMBooleanInt boolean RequiresNullTerminator);
        @FFMPointer long CreateMemoryBufferWithMemoryRangeCopy(@FFMPointer long InputData, long InputDataLength, @FFMPointer long BufferName);
        @FFMPointer long GetBufferStart(@FFMPointer long MemBuf);
        long GetBufferSize(@FFMPointer long MemBuf);
        void DisposeMemoryBuffer(@FFMPointer long MemBuf);
        @FFMPointer long GetGlobalPassRegistry();
        @FFMPointer long CreatePassManager();
        @FFMPointer long CreateFunctionPassManagerForModule(@FFMPointer long M);
        @FFMPointer long CreateFunctionPassManager(@FFMPointer long MP);
        @FFMBooleanInt boolean RunPassManager(@FFMPointer long PM, @FFMPointer long M);
        @FFMBooleanInt boolean InitializeFunctionPassManager(@FFMPointer long FPM);
        @FFMBooleanInt boolean RunFunctionPassManager(@FFMPointer long FPM, @FFMPointer long F);
        @FFMBooleanInt boolean FinalizeFunctionPassManager(@FFMPointer long FPM);
        void DisposePassManager(@FFMPointer long PM);
        @FFMBooleanInt boolean StartMultithreaded();
        void StopMultithreaded();
        @FFMBooleanInt boolean IsMultithreaded();
    }

    /** Returns the LLVM {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return LLVM;
    }

    public static final int
        LLVMRet            = 1,
        LLVMBr             = 2,
        LLVMSwitch         = 3,
        LLVMIndirectBr     = 4,
        LLVMInvoke         = 5,
        LLVMUnreachable    = 7,
        LLVMCallBr         = 67,
        LLVMFNeg           = 66,
        LLVMAdd            = 8,
        LLVMFAdd           = 9,
        LLVMSub            = 10,
        LLVMFSub           = 11,
        LLVMMul            = 12,
        LLVMFMul           = 13,
        LLVMUDiv           = 14,
        LLVMSDiv           = 15,
        LLVMFDiv           = 16,
        LLVMURem           = 17,
        LLVMSRem           = 18,
        LLVMFRem           = 19,
        LLVMShl            = 20,
        LLVMLShr           = 21,
        LLVMAShr           = 22,
        LLVMAnd            = 23,
        LLVMOr             = 24,
        LLVMXor            = 25,
        LLVMAlloca         = 26,
        LLVMLoad           = 27,
        LLVMStore          = 28,
        LLVMGetElementPtr  = 29,
        LLVMTrunc          = 30,
        LLVMZExt           = 31,
        LLVMSExt           = 32,
        LLVMFPToUI         = 33,
        LLVMFPToSI         = 34,
        LLVMUIToFP         = 35,
        LLVMSIToFP         = 36,
        LLVMFPTrunc        = 37,
        LLVMFPExt          = 38,
        LLVMPtrToInt       = 39,
        LLVMPtrToAddr      = 69,
        LLVMIntToPtr       = 40,
        LLVMBitCast        = 41,
        LLVMAddrSpaceCast  = 60,
        LLVMICmp           = 42,
        LLVMFCmp           = 43,
        LLVMPHI            = 44,
        LLVMCall           = 45,
        LLVMSelect         = 46,
        LLVMUserOp1        = 47,
        LLVMUserOp2        = 48,
        LLVMVAArg          = 49,
        LLVMExtractElement = 50,
        LLVMInsertElement  = 51,
        LLVMShuffleVector  = 52,
        LLVMExtractValue   = 53,
        LLVMInsertValue    = 54,
        LLVMFreeze         = 68,
        LLVMFence          = 55,
        LLVMAtomicCmpXchg  = 56,
        LLVMAtomicRMW      = 57,
        LLVMResume         = 58,
        LLVMLandingPad     = 59,
        LLVMCleanupRet     = 61,
        LLVMCatchRet       = 62,
        LLVMCatchPad       = 63,
        LLVMCleanupPad     = 64,
        LLVMCatchSwitch    = 65;

    public static final int
        LLVMVoidTypeKind           = 0,
        LLVMHalfTypeKind           = 1,
        LLVMFloatTypeKind          = 2,
        LLVMDoubleTypeKind         = 3,
        LLVMX86_FP80TypeKind       = 4,
        LLVMFP128TypeKind          = 5,
        LLVMPPC_FP128TypeKind      = 6,
        LLVMLabelTypeKind          = 7,
        LLVMIntegerTypeKind        = 8,
        LLVMFunctionTypeKind       = 9,
        LLVMStructTypeKind         = 10,
        LLVMArrayTypeKind          = 11,
        LLVMPointerTypeKind        = 12,
        LLVMVectorTypeKind         = 13,
        LLVMMetadataTypeKind       = 14,
        LLVMTokenTypeKind          = 16,
        LLVMScalableVectorTypeKind = 17,
        LLVMBFloatTypeKind         = 18,
        LLVMX86_AMXTypeKind        = 19,
        LLVMTargetExtTypeKind      = 20;

    public static final int
        LLVMExternalLinkage            = 0,
        LLVMAvailableExternallyLinkage = 1,
        LLVMLinkOnceAnyLinkage         = 2,
        LLVMLinkOnceODRLinkage         = 3,
        LLVMLinkOnceODRAutoHideLinkage = 4,
        LLVMWeakAnyLinkage             = 5,
        LLVMWeakODRLinkage             = 6,
        LLVMAppendingLinkage           = 7,
        LLVMInternalLinkage            = 8,
        LLVMPrivateLinkage             = 9,
        LLVMDLLImportLinkage           = 10,
        LLVMDLLExportLinkage           = 11,
        LLVMExternalWeakLinkage        = 12,
        LLVMGhostLinkage               = 13,
        LLVMCommonLinkage              = 14,
        LLVMLinkerPrivateLinkage       = 15,
        LLVMLinkerPrivateWeakLinkage   = 16;

    public static final int
        LLVMDefaultVisibility   = 0,
        LLVMHiddenVisibility    = 1,
        LLVMProtectedVisibility = 2;

    public static final int
        LLVMNoUnnamedAddr     = 0,
        LLVMLocalUnnamedAddr  = 1,
        LLVMGlobalUnnamedAddr = 2;

    public static final int
        LLVMDefaultStorageClass   = 0,
        LLVMDLLImportStorageClass = 1,
        LLVMDLLExportStorageClass = 2;

    public static final int
        LLVMCCallConv             = 0,
        LLVMFastCallConv          = 8,
        LLVMColdCallConv          = 9,
        LLVMGHCCallConv           = 10,
        LLVMHiPECallConv          = 11,
        LLVMAnyRegCallConv        = 13,
        LLVMPreserveMostCallConv  = 14,
        LLVMPreserveAllCallConv   = 15,
        LLVMSwiftCallConv         = 16,
        LLVMCXXFASTTLSCallConv    = 17,
        LLVMX86StdcallCallConv    = 64,
        LLVMX86FastcallCallConv   = 65,
        LLVMARMAPCSCallConv       = 66,
        LLVMARMAAPCSCallConv      = 67,
        LLVMARMAAPCSVFPCallConv   = 68,
        LLVMMSP430INTRCallConv    = 69,
        LLVMX86ThisCallCallConv   = 70,
        LLVMPTXKernelCallConv     = 71,
        LLVMPTXDeviceCallConv     = 72,
        LLVMSPIRFUNCCallConv      = 75,
        LLVMSPIRKERNELCallConv    = 76,
        LLVMIntelOCLBICallConv    = 77,
        LLVMX8664SysVCallConv     = 78,
        LLVMWin64CallConv         = 79,
        LLVMX86VectorCallCallConv = 80,
        LLVMHHVMCallConv          = 81,
        LLVMHHVMCCallConv         = 82,
        LLVMX86INTRCallConv       = 83,
        LLVMAVRINTRCallConv       = 84,
        LLVMAVRSIGNALCallConv     = 85,
        LLVMAVRBUILTINCallConv    = 86,
        LLVMAMDGPUVSCallConv      = 87,
        LLVMAMDGPUGSCallConv      = 88,
        LLVMAMDGPUPSCallConv      = 89,
        LLVMAMDGPUCSCallConv      = 90,
        LLVMAMDGPUKERNELCallConv  = 91,
        LLVMX86RegCallCallConv    = 92,
        LLVMAMDGPUHSCallConv      = 93,
        LLVMMSP430BUILTINCallConv = 94,
        LLVMAMDGPULSCallConv      = 95,
        LLVMAMDGPUESCallConv      = 96;

    public static final int
        LLVMArgumentValueKind              = 0,
        LLVMBasicBlockValueKind            = 1,
        LLVMMemoryUseValueKind             = 2,
        LLVMMemoryDefValueKind             = 3,
        LLVMMemoryPhiValueKind             = 4,
        LLVMFunctionValueKind              = 5,
        LLVMGlobalAliasValueKind           = 6,
        LLVMGlobalIFuncValueKind           = 7,
        LLVMGlobalVariableValueKind        = 8,
        LLVMBlockAddressValueKind          = 9,
        LLVMConstantExprValueKind          = 10,
        LLVMConstantArrayValueKind         = 11,
        LLVMConstantStructValueKind        = 12,
        LLVMConstantVectorValueKind        = 13,
        LLVMUndefValueValueKind            = 14,
        LLVMConstantAggregateZeroValueKind = 15,
        LLVMConstantDataArrayValueKind     = 16,
        LLVMConstantDataVectorValueKind    = 17,
        LLVMConstantIntValueKind           = 18,
        LLVMConstantFPValueKind            = 19,
        LLVMConstantPointerNullValueKind   = 20,
        LLVMConstantTokenNoneValueKind     = 21,
        LLVMMetadataAsValueValueKind       = 22,
        LLVMInlineAsmValueKind             = 23,
        LLVMInstructionValueKind           = 24,
        LLVMPoisonValueValueKind           = 25,
        LLVMConstantTargetNoneValueKind    = 26,
        LLVMConstantPtrAuthValueKind       = 27;

    public static final int
        LLVMIntEQ  = 32,
        LLVMIntNE  = 33,
        LLVMIntUGT = 34,
        LLVMIntUGE = 35,
        LLVMIntULT = 36,
        LLVMIntULE = 37,
        LLVMIntSGT = 38,
        LLVMIntSGE = 39,
        LLVMIntSLT = 40,
        LLVMIntSLE = 41;

    public static final int
        LLVMRealPredicateFalse = 0,
        LLVMRealOEQ            = 1,
        LLVMRealOGT            = 2,
        LLVMRealOGE            = 3,
        LLVMRealOLT            = 4,
        LLVMRealOLE            = 5,
        LLVMRealONE            = 6,
        LLVMRealORD            = 7,
        LLVMRealUNO            = 8,
        LLVMRealUEQ            = 9,
        LLVMRealUGT            = 10,
        LLVMRealUGE            = 11,
        LLVMRealULT            = 12,
        LLVMRealULE            = 13,
        LLVMRealUNE            = 14,
        LLVMRealPredicateTrue  = 15;

    public static final int
        LLVMNotThreadLocal         = 0,
        LLVMGeneralDynamicTLSModel = 1,
        LLVMLocalDynamicTLSModel   = 2,
        LLVMInitialExecTLSModel    = 3,
        LLVMLocalExecTLSModel      = 4;

    public static final int
        LLVMAtomicOrderingNotAtomic              = 0,
        LLVMAtomicOrderingUnordered              = 1,
        LLVMAtomicOrderingMonotonic              = 2,
        LLVMAtomicOrderingAcquire                = 4,
        LLVMAtomicOrderingRelease                = 5,
        LLVMAtomicOrderingAcquireRelease         = 6,
        LLVMAtomicOrderingSequentiallyConsistent = 7;

    public static final int
        LLVMAtomicRMWBinOpXchg     = 0,
        LLVMAtomicRMWBinOpAdd      = 1,
        LLVMAtomicRMWBinOpSub      = 2,
        LLVMAtomicRMWBinOpAnd      = 3,
        LLVMAtomicRMWBinOpNand     = 4,
        LLVMAtomicRMWBinOpOr       = 5,
        LLVMAtomicRMWBinOpXor      = 6,
        LLVMAtomicRMWBinOpMax      = 7,
        LLVMAtomicRMWBinOpMin      = 8,
        LLVMAtomicRMWBinOpUMax     = 9,
        LLVMAtomicRMWBinOpUMin     = 10,
        LLVMAtomicRMWBinOpFAdd     = 11,
        LLVMAtomicRMWBinOpFSub     = 12,
        LLVMAtomicRMWBinOpFMax     = 13,
        LLVMAtomicRMWBinOpFMin     = 14,
        LLVMAtomicRMWBinOpUIncWrap = 15,
        LLVMAtomicRMWBinOpUDecWrap = 16,
        LLVMAtomicRMWBinOpUSubCond = 17,
        LLVMAtomicRMWBinOpUSubSat  = 18,
        LLVMAtomicRMWBinOpFMaximum = 19,
        LLVMAtomicRMWBinOpFMinimum = 20;

    public static final int
        LLVMDSError   = 0,
        LLVMDSWarning = 1,
        LLVMDSRemark  = 2,
        LLVMDSNote    = 3;

    public static final int
        LLVMInlineAsmDialectATT   = 0,
        LLVMInlineAsmDialectIntel = 1;

    public static final int
        LLVMModuleFlagBehaviorError        = 0,
        LLVMModuleFlagBehaviorWarning      = 1,
        LLVMModuleFlagBehaviorRequire      = 2,
        LLVMModuleFlagBehaviorOverride     = 3,
        LLVMModuleFlagBehaviorAppend       = 4,
        LLVMModuleFlagBehaviorAppendUnique = 5;

    public static final int
        LLVMAttributeReturnIndex   = 0,
        LLVMAttributeFunctionIndex = -1;

    public static final int
        LLVMTailCallKindNone     = 0,
        LLVMTailCallKindTail     = 1,
        LLVMTailCallKindMustTail = 2,
        LLVMTailCallKindNoTail   = 3;

    public static final int
        LLVMFastMathAllowReassoc    = 1 << 0,
        LLVMFastMathNoNaNs          = 1 << 1,
        LLVMFastMathNoInfs          = 1 << 2,
        LLVMFastMathNoSignedZeros   = 1 << 3,
        LLVMFastMathAllowReciprocal = 1 << 4,
        LLVMFastMathAllowContract   = 1 << 5,
        LLVMFastMathApproxFunc      = 1 << 6,
        LLVMFastMathNone            = 0,
        LLVMFastMathAll             = 
            LLVMFastMathAllowReassoc | LLVMFastMathNoNaNs |
            LLVMFastMathNoInfs | LLVMFastMathNoSignedZeros |
            LLVMFastMathAllowReciprocal | LLVMFastMathAllowContract |
            LLVMFastMathApproxFunc;

    public static final int
        LLVMGEPFlagInBounds = 1 << 0,
        LLVMGEPFlagNUSW     = 1 << 1,
        LLVMGEPFlagNUW      = 1 << 2;

    public static final int
        LLVMDbgRecordLabel   = 0,
        LLVMDbgRecordDeclare = 1,
        LLVMDbgRecordValue   = 2,
        LLVMDbgRecordAssign  = 3;

    protected LLVMCore() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializeCore ] ---

    /** {@code void LLVMInitializeCore(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeCore(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeCore(R);
    }

    // --- [ LLVMShutdown ] ---

    /** {@code void LLVMShutdown(void)} */
    public static void LLVMShutdown() {
        $.Shutdown();
    }

    // --- [ LLVMGetVersion ] ---

    /** {@code void LLVMGetVersion(unsigned * Major, unsigned * Minor, unsigned * Patch)} */
    public static void LLVMGetVersion(@Nullable @NativeType("unsigned *") IntBuffer Major, @Nullable @NativeType("unsigned *") IntBuffer Minor, @Nullable @NativeType("unsigned *") IntBuffer Patch) {
        if (CHECKS) {
            checkSafe(Major, 1);
            checkSafe(Minor, 1);
            checkSafe(Patch, 1);
        }
        $.GetVersion(memAddressSafe(Major), memAddressSafe(Minor), memAddressSafe(Patch));
    }

    // --- [ LLVMCreateMessage ] ---

    /** {@code char * LLVMCreateMessage(char const * Message)} */
    public static @NativeType("char *") String LLVMCreateMessage(@NativeType("char const *") ByteBuffer Message) {
        if (CHECKS) {
            checkNT1(Message);
        }
        var __result = $.CreateMessage(memAddress(Message));
        return memUTF8(__result);
    }

    /** {@code char * LLVMCreateMessage(char const * Message)} */
    public static @NativeType("char *") String LLVMCreateMessage(@NativeType("char const *") CharSequence Message) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Message, true);
            var MessageEncoded = stack.getPointerAddress();
            var __result = $.CreateMessage(MessageEncoded);
            return memUTF8(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDisposeMessage ] ---

    /** {@code void LLVMDisposeMessage(char * Message)} */
    public static void LLVMDisposeMessage(@NativeType("char *") ByteBuffer Message) {
        if (CHECKS) {
            checkNT1(Message);
        }
        $.DisposeMessage(memAddress(Message));
    }

    // --- [ LLVMContextCreate ] ---

    /** {@code LLVMContextRef LLVMContextCreate(void)} */
    public static @NativeType("LLVMContextRef") long LLVMContextCreate() {
        return $.ContextCreate();
    }

    // --- [ LLVMGetGlobalContext ] ---

    /** {@code LLVMContextRef LLVMGetGlobalContext(void)} */
    public static @NativeType("LLVMContextRef") long LLVMGetGlobalContext() {
        return $.GetGlobalContext();
    }

    // --- [ LLVMContextSetDiagnosticHandler ] ---

    /** {@code void LLVMContextSetDiagnosticHandler(LLVMContextRef C, void (*) (LLVMDiagnosticInfoRef, void *) Handler, void * DiagnosticContext)} */
    public static void LLVMContextSetDiagnosticHandler(@NativeType("LLVMContextRef") long C, @Nullable @NativeType("void (*) (LLVMDiagnosticInfoRef, void *)") LLVMDiagnosticHandler Handler, @NativeType("void *") long DiagnosticContext) {
        $.ContextSetDiagnosticHandler(C, memAddressSafe(Handler), DiagnosticContext);
    }

    // --- [ LLVMContextGetDiagnosticHandler ] ---

    /** {@code void (*) (LLVMDiagnosticInfoRef, void *) LLVMContextGetDiagnosticHandler(LLVMContextRef C)} */
    public static @Nullable @NativeType("void (*) (LLVMDiagnosticInfoRef, void *)") LLVMDiagnosticHandler LLVMContextGetDiagnosticHandler(@NativeType("LLVMContextRef") long C) {
        return LLVMDiagnosticHandler.createSafe($.ContextGetDiagnosticHandler(C));
    }

    // --- [ LLVMContextGetDiagnosticContext ] ---

    /** {@code void * LLVMContextGetDiagnosticContext(LLVMContextRef C)} */
    public static @NativeType("void *") long LLVMContextGetDiagnosticContext(@NativeType("LLVMContextRef") long C) {
        return $.ContextGetDiagnosticContext(C);
    }

    // --- [ LLVMContextSetYieldCallback ] ---

    /** {@code void LLVMContextSetYieldCallback(LLVMContextRef C, void (*) (LLVMContextRef, void *) Callback, void * OpaqueHandle)} */
    public static void LLVMContextSetYieldCallback(@NativeType("LLVMContextRef") long C, @Nullable @NativeType("void (*) (LLVMContextRef, void *)") LLVMYieldCallback Callback, @NativeType("void *") long OpaqueHandle) {
        $.ContextSetYieldCallback(C, memAddressSafe(Callback), OpaqueHandle);
    }

    // --- [ LLVMContextShouldDiscardValueNames ] ---

    /** {@code LLVMBool LLVMContextShouldDiscardValueNames(LLVMContextRef C)} */
    public static @NativeType("LLVMBool") boolean LLVMContextShouldDiscardValueNames(@NativeType("LLVMContextRef") long C) {
        return $.ContextShouldDiscardValueNames(C);
    }

    // --- [ LLVMContextSetDiscardValueNames ] ---

    /** {@code void LLVMContextSetDiscardValueNames(LLVMContextRef C, LLVMBool Discard)} */
    public static void LLVMContextSetDiscardValueNames(@NativeType("LLVMContextRef") long C, @NativeType("LLVMBool") boolean Discard) {
        $.ContextSetDiscardValueNames(C, Discard);
    }

    // --- [ LLVMContextSetOpaquePointers ] ---

    /** {@code void LLVMContextSetOpaquePointers(LLVMContextRef C, LLVMBool OpaquePointers)} */
    @Deprecated
    public static void LLVMContextSetOpaquePointers(@NativeType("LLVMContextRef") long C, @NativeType("LLVMBool") boolean OpaquePointers) {
        $.ContextSetOpaquePointers(C, OpaquePointers);
    }

    // --- [ LLVMContextDispose ] ---

    /** {@code void LLVMContextDispose(LLVMContextRef C)} */
    public static void LLVMContextDispose(@NativeType("LLVMContextRef") long C) {
        $.ContextDispose(C);
    }

    // --- [ LLVMGetDiagInfoDescription ] ---

    /** {@code char * LLVMGetDiagInfoDescription(LLVMDiagnosticInfoRef DI)} */
    public static @NativeType("char *") String LLVMGetDiagInfoDescription(@NativeType("LLVMDiagnosticInfoRef") long DI) {
        var __result = $.GetDiagInfoDescription(DI);
        return memUTF8(__result);
    }

    // --- [ LLVMGetDiagInfoSeverity ] ---

    /** {@code LLVMDiagnosticSeverity LLVMGetDiagInfoSeverity(LLVMDiagnosticInfoRef DI)} */
    public static @NativeType("LLVMDiagnosticSeverity") int LLVMGetDiagInfoSeverity(@NativeType("LLVMDiagnosticInfoRef") long DI) {
        return $.GetDiagInfoSeverity(DI);
    }

    // --- [ LLVMGetMDKindIDInContext ] ---

    /** {@code unsigned int LLVMGetMDKindIDInContext(LLVMContextRef C, char const * Name, unsigned int SLen)} */
    public static @NativeType("unsigned int") int LLVMGetMDKindIDInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Name) {
        return $.GetMDKindIDInContext(C, memAddress(Name), Name.remaining());
    }

    /** {@code unsigned int LLVMGetMDKindIDInContext(LLVMContextRef C, char const * Name, unsigned int SLen)} */
    public static @NativeType("unsigned int") int LLVMGetMDKindIDInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetMDKindIDInContext(C, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetSyncScopeID ] ---

    /** {@code unsigned LLVMGetSyncScopeID(LLVMContextRef C, char const * Name, size_t SLen)} */
    public static @NativeType("unsigned") int LLVMGetSyncScopeID(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Name) {
        return $.GetSyncScopeID(C, memAddress(Name), (long)Name.remaining());
    }

    /** {@code unsigned LLVMGetSyncScopeID(LLVMContextRef C, char const * Name, size_t SLen)} */
    public static @NativeType("unsigned") int LLVMGetSyncScopeID(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetSyncScopeID(C, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetMDKindID ] ---

    /** {@code unsigned int LLVMGetMDKindID(char const * Name, unsigned int SLen)} */
    public static @NativeType("unsigned int") int LLVMGetMDKindID(@NativeType("char const *") ByteBuffer Name) {
        return $.GetMDKindID(memAddress(Name), Name.remaining());
    }

    /** {@code unsigned int LLVMGetMDKindID(char const * Name, unsigned int SLen)} */
    public static @NativeType("unsigned int") int LLVMGetMDKindID(@NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetMDKindID(NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetEnumAttributeKindForName ] ---

    /** {@code unsigned int LLVMGetEnumAttributeKindForName(char const * Name, size_t SLen)} */
    public static @NativeType("unsigned int") int LLVMGetEnumAttributeKindForName(@NativeType("char const *") ByteBuffer Name) {
        return $.GetEnumAttributeKindForName(memAddress(Name), (long)Name.remaining());
    }

    /** {@code unsigned int LLVMGetEnumAttributeKindForName(char const * Name, size_t SLen)} */
    public static @NativeType("unsigned int") int LLVMGetEnumAttributeKindForName(@NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetEnumAttributeKindForName(NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetLastEnumAttributeKind ] ---

    /** {@code unsigned int LLVMGetLastEnumAttributeKind(void)} */
    public static @NativeType("unsigned int") int LLVMGetLastEnumAttributeKind() {
        return $.GetLastEnumAttributeKind();
    }

    // --- [ LLVMCreateEnumAttribute ] ---

    /** {@code LLVMAttributeRef LLVMCreateEnumAttribute(LLVMContextRef C, unsigned int KindID, uint64_t Val)} */
    public static @NativeType("LLVMAttributeRef") long LLVMCreateEnumAttribute(@NativeType("LLVMContextRef") long C, @NativeType("unsigned int") int KindID, @NativeType("uint64_t") long Val) {
        return $.CreateEnumAttribute(C, KindID, Val);
    }

    // --- [ LLVMGetEnumAttributeKind ] ---

    /** {@code unsigned int LLVMGetEnumAttributeKind(LLVMAttributeRef A)} */
    public static @NativeType("unsigned int") int LLVMGetEnumAttributeKind(@NativeType("LLVMAttributeRef") long A) {
        return $.GetEnumAttributeKind(A);
    }

    // --- [ LLVMGetEnumAttributeValue ] ---

    /** {@code uint64_t LLVMGetEnumAttributeValue(LLVMAttributeRef A)} */
    public static @NativeType("uint64_t") long LLVMGetEnumAttributeValue(@NativeType("LLVMAttributeRef") long A) {
        return $.GetEnumAttributeValue(A);
    }

    // --- [ LLVMCreateTypeAttribute ] ---

    /** {@code LLVMAttributeRef LLVMCreateTypeAttribute(LLVMContextRef C, unsigned KindID, LLVMTypeRef type_ref)} */
    public static @NativeType("LLVMAttributeRef") long LLVMCreateTypeAttribute(@NativeType("LLVMContextRef") long C, @NativeType("unsigned") int KindID, @NativeType("LLVMTypeRef") long type_ref) {
        return $.CreateTypeAttribute(C, KindID, type_ref);
    }

    // --- [ LLVMGetTypeAttributeValue ] ---

    /** {@code LLVMTypeRef LLVMGetTypeAttributeValue(LLVMAttributeRef A)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetTypeAttributeValue(@NativeType("LLVMAttributeRef") long A) {
        return $.GetTypeAttributeValue(A);
    }

    // --- [ LLVMCreateConstantRangeAttribute ] ---

    /** {@code LLVMAttributeRef LLVMCreateConstantRangeAttribute(LLVMContextRef C, unsigned KindID, unsigned NumBits, uint64_t const * LowerWords, uint64_t const * UpperWords)} */
    public static @NativeType("LLVMAttributeRef") long LLVMCreateConstantRangeAttribute(@NativeType("LLVMContextRef") long C, @NativeType("unsigned") int KindID, @NativeType("unsigned") int NumBits, @NativeType("uint64_t const *") LongBuffer LowerWords, @NativeType("uint64_t const *") LongBuffer UpperWords) {
        return $.CreateConstantRangeAttribute(C, KindID, NumBits, memAddress(LowerWords), memAddress(UpperWords));
    }

    // --- [ LLVMCreateStringAttribute ] ---

    /** {@code LLVMAttributeRef LLVMCreateStringAttribute(LLVMContextRef C, char const * K, unsigned int KLength, char const * V, unsigned int VLength)} */
    public static @NativeType("LLVMAttributeRef") long LLVMCreateStringAttribute(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer K, @NativeType("char const *") ByteBuffer V) {
        return $.CreateStringAttribute(C, memAddress(K), K.remaining(), memAddress(V), V.remaining());
    }

    /** {@code LLVMAttributeRef LLVMCreateStringAttribute(LLVMContextRef C, char const * K, unsigned int KLength, char const * V, unsigned int VLength)} */
    public static @NativeType("LLVMAttributeRef") long LLVMCreateStringAttribute(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence K, @NativeType("char const *") CharSequence V) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var KEncodedLength = stack.nUTF8(K, false);
            var KEncoded = stack.getPointerAddress();
            var VEncodedLength = stack.nUTF8(V, false);
            var VEncoded = stack.getPointerAddress();
            return $.CreateStringAttribute(C, KEncoded, KEncodedLength, VEncoded, VEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetStringAttributeKind ] ---

    /** {@code char const * LLVMGetStringAttributeKind(LLVMAttributeRef A, unsigned int * Length)} */
    public static @NativeType("char const *") String LLVMGetStringAttributeKind(@NativeType("LLVMAttributeRef") long A) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Length = stack.callocInt(1);
            var __result = $.GetStringAttributeKind(A, memAddress(Length));
            return memUTF8(__result, Length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetStringAttributeValue ] ---

    /** {@code char const * LLVMGetStringAttributeValue(LLVMAttributeRef A, unsigned int * Length)} */
    public static @NativeType("char const *") String LLVMGetStringAttributeValue(@NativeType("LLVMAttributeRef") long A) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Length = stack.callocInt(1);
            var __result = $.GetStringAttributeValue(A, memAddress(Length));
            return memUTF8(__result, Length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMIsEnumAttribute ] ---

    /** {@code LLVMBool LLVMIsEnumAttribute(LLVMAttributeRef A)} */
    public static @NativeType("LLVMBool") boolean LLVMIsEnumAttribute(@NativeType("LLVMAttributeRef") long A) {
        return $.IsEnumAttribute(A);
    }

    // --- [ LLVMIsStringAttribute ] ---

    /** {@code LLVMBool LLVMIsStringAttribute(LLVMAttributeRef A)} */
    public static @NativeType("LLVMBool") boolean LLVMIsStringAttribute(@NativeType("LLVMAttributeRef") long A) {
        return $.IsStringAttribute(A);
    }

    // --- [ LLVMIsTypeAttribute ] ---

    /** {@code LLVMBool LLVMIsTypeAttribute(LLVMAttributeRef A)} */
    public static @NativeType("LLVMBool") boolean LLVMIsTypeAttribute(@NativeType("LLVMAttributeRef") long A) {
        return $.IsTypeAttribute(A);
    }

    // --- [ LLVMGetTypeByName2 ] ---

    /** {@code LLVMTypeRef LLVMGetTypeByName2(LLVMContextRef C, char const * Name)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetTypeByName2(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.GetTypeByName2(C, memAddress(Name));
    }

    /** {@code LLVMTypeRef LLVMGetTypeByName2(LLVMContextRef C, char const * Name)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetTypeByName2(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.GetTypeByName2(C, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMModuleCreateWithName ] ---

    /** {@code LLVMModuleRef LLVMModuleCreateWithName(char const * ModuleID)} */
    public static @NativeType("LLVMModuleRef") long LLVMModuleCreateWithName(@NativeType("char const *") ByteBuffer ModuleID) {
        if (CHECKS) {
            checkNT1(ModuleID);
        }
        return $.ModuleCreateWithName(memAddress(ModuleID));
    }

    /** {@code LLVMModuleRef LLVMModuleCreateWithName(char const * ModuleID)} */
    public static @NativeType("LLVMModuleRef") long LLVMModuleCreateWithName(@NativeType("char const *") CharSequence ModuleID) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(ModuleID, true);
            var ModuleIDEncoded = stack.getPointerAddress();
            return $.ModuleCreateWithName(ModuleIDEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMModuleCreateWithNameInContext ] ---

    /** {@code LLVMModuleRef LLVMModuleCreateWithNameInContext(char const * ModuleID, LLVMContextRef C)} */
    public static @NativeType("LLVMModuleRef") long LLVMModuleCreateWithNameInContext(@NativeType("char const *") ByteBuffer ModuleID, @NativeType("LLVMContextRef") long C) {
        if (CHECKS) {
            checkNT1(ModuleID);
        }
        return $.ModuleCreateWithNameInContext(memAddress(ModuleID), C);
    }

    /** {@code LLVMModuleRef LLVMModuleCreateWithNameInContext(char const * ModuleID, LLVMContextRef C)} */
    public static @NativeType("LLVMModuleRef") long LLVMModuleCreateWithNameInContext(@NativeType("char const *") CharSequence ModuleID, @NativeType("LLVMContextRef") long C) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(ModuleID, true);
            var ModuleIDEncoded = stack.getPointerAddress();
            return $.ModuleCreateWithNameInContext(ModuleIDEncoded, C);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMCloneModule ] ---

    /** {@code LLVMModuleRef LLVMCloneModule(LLVMModuleRef M)} */
    public static @NativeType("LLVMModuleRef") long LLVMCloneModule(@NativeType("LLVMModuleRef") long M) {
        return $.CloneModule(M);
    }

    // --- [ LLVMDisposeModule ] ---

    /** {@code void LLVMDisposeModule(LLVMModuleRef M)} */
    public static void LLVMDisposeModule(@NativeType("LLVMModuleRef") long M) {
        $.DisposeModule(M);
    }

    // --- [ LLVMGetModuleIdentifier ] ---

    /** {@code char const * LLVMGetModuleIdentifier(LLVMModuleRef M, size_t * Len)} */
    public static @NativeType("char const *") String LLVMGetModuleIdentifier(@NativeType("LLVMModuleRef") long M) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocPointer(1);
            var __result = $.GetModuleIdentifier(M, memAddress(Len));
            return memUTF8(__result, (int)Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMSetModuleIdentifier ] ---

    /** {@code void LLVMSetModuleIdentifier(LLVMModuleRef M, char const * Ident, size_t Len)} */
    public static void LLVMSetModuleIdentifier(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Ident) {
        $.SetModuleIdentifier(M, memAddress(Ident), (long)Ident.remaining());
    }

    /** {@code void LLVMSetModuleIdentifier(LLVMModuleRef M, char const * Ident, size_t Len)} */
    public static void LLVMSetModuleIdentifier(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Ident) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var IdentEncodedLength = stack.nUTF8(Ident, false);
            var IdentEncoded = stack.getPointerAddress();
            $.SetModuleIdentifier(M, IdentEncoded, IdentEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetSourceFileName ] ---

    /** {@code char const * LLVMGetSourceFileName(LLVMModuleRef M, size_t * Len)} */
    public static @NativeType("char const *") String LLVMGetSourceFileName(@NativeType("LLVMModuleRef") long M) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocPointer(1);
            var __result = $.GetSourceFileName(M, memAddress(Len));
            return memUTF8(__result, (int)Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMSetSourceFileName ] ---

    /** {@code void LLVMSetSourceFileName(LLVMModuleRef M, char const * Name, size_t Len)} */
    public static void LLVMSetSourceFileName(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        $.SetSourceFileName(M, memAddress(Name), (long)Name.remaining());
    }

    /** {@code void LLVMSetSourceFileName(LLVMModuleRef M, char const * Name, size_t Len)} */
    public static void LLVMSetSourceFileName(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            $.SetSourceFileName(M, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetDataLayoutStr ] ---

    /** {@code char const * LLVMGetDataLayoutStr(LLVMModuleRef M)} */
    public static @NativeType("char const *") String LLVMGetDataLayoutStr(@NativeType("LLVMModuleRef") long M) {
        var __result = $.GetDataLayoutStr(M);
        return memUTF8(__result);
    }

    // --- [ LLVMGetDataLayout ] ---

    /** {@code char const * LLVMGetDataLayout(LLVMModuleRef M)} */
    public static @NativeType("char const *") String LLVMGetDataLayout(@NativeType("LLVMModuleRef") long M) {
        var __result = $.GetDataLayout(M);
        return memUTF8(__result);
    }

    // --- [ LLVMSetDataLayout ] ---

    /** {@code void LLVMSetDataLayout(LLVMModuleRef M, char const * DataLayoutStr)} */
    public static void LLVMSetDataLayout(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer DataLayoutStr) {
        if (CHECKS) {
            checkNT1(DataLayoutStr);
        }
        $.SetDataLayout(M, memAddress(DataLayoutStr));
    }

    /** {@code void LLVMSetDataLayout(LLVMModuleRef M, char const * DataLayoutStr)} */
    public static void LLVMSetDataLayout(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence DataLayoutStr) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(DataLayoutStr, true);
            var DataLayoutStrEncoded = stack.getPointerAddress();
            $.SetDataLayout(M, DataLayoutStrEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetTarget ] ---

    /** {@code char const * LLVMGetTarget(LLVMModuleRef M)} */
    public static @NativeType("char const *") String LLVMGetTarget(@NativeType("LLVMModuleRef") long M) {
        var __result = $.GetTarget(M);
        return memUTF8(__result);
    }

    // --- [ LLVMSetTarget ] ---

    /** {@code void LLVMSetTarget(LLVMModuleRef M, char const * Triple)} */
    public static void LLVMSetTarget(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Triple) {
        if (CHECKS) {
            checkNT1(Triple);
        }
        $.SetTarget(M, memAddress(Triple));
    }

    /** {@code void LLVMSetTarget(LLVMModuleRef M, char const * Triple)} */
    public static void LLVMSetTarget(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Triple) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Triple, true);
            var TripleEncoded = stack.getPointerAddress();
            $.SetTarget(M, TripleEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMCopyModuleFlagsMetadata ] ---

    /** {@code LLVMModuleFlagEntry * LLVMCopyModuleFlagsMetadata(LLVMModuleRef M, size_t * Len)} */
    public static @NativeType("LLVMModuleFlagEntry *") long LLVMCopyModuleFlagsMetadata(@NativeType("LLVMModuleRef") long M, @NativeType("size_t *") PointerBuffer Len) {
        if (CHECKS) {
            check(Len, 1);
        }
        return $.CopyModuleFlagsMetadata(M, memAddress(Len));
    }

    // --- [ LLVMDisposeModuleFlagsMetadata ] ---

    /** {@code void LLVMDisposeModuleFlagsMetadata(LLVMModuleFlagEntry * Entries)} */
    public static void LLVMDisposeModuleFlagsMetadata(@NativeType("LLVMModuleFlagEntry *") long Entries) {
        $.DisposeModuleFlagsMetadata(Entries);
    }

    // --- [ LLVMModuleFlagEntriesGetFlagBehavior ] ---

    /** {@code LLVMModuleFlagBehavior LLVMModuleFlagEntriesGetFlagBehavior(LLVMModuleFlagEntry * Entries, unsigned int Index)} */
    public static @NativeType("LLVMModuleFlagBehavior") int LLVMModuleFlagEntriesGetFlagBehavior(@NativeType("LLVMModuleFlagEntry *") long Entries, @NativeType("unsigned int") int Index) {
        return $.ModuleFlagEntriesGetFlagBehavior(Entries, Index);
    }

    // --- [ LLVMModuleFlagEntriesGetKey ] ---

    /** {@code char const * LLVMModuleFlagEntriesGetKey(LLVMModuleFlagEntry * Entries, unsigned int Index, size_t * Len)} */
    public static @NativeType("char const *") String LLVMModuleFlagEntriesGetKey(@NativeType("LLVMModuleFlagEntry *") long Entries, @NativeType("unsigned int") int Index) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocPointer(1);
            var __result = $.ModuleFlagEntriesGetKey(Entries, Index, memAddress(Len));
            return memUTF8(__result, (int)Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMModuleFlagEntriesGetMetadata ] ---

    /** {@code LLVMMetadataRef LLVMModuleFlagEntriesGetMetadata(LLVMModuleFlagEntry * Entries, unsigned int Index)} */
    public static @NativeType("LLVMMetadataRef") long LLVMModuleFlagEntriesGetMetadata(@NativeType("LLVMModuleFlagEntry *") long Entries, @NativeType("unsigned int") int Index) {
        return $.ModuleFlagEntriesGetMetadata(Entries, Index);
    }

    // --- [ LLVMGetModuleFlag ] ---

    /** {@code LLVMMetadataRef LLVMGetModuleFlag(LLVMModuleRef M, char const * Key, size_t KeyLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMGetModuleFlag(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Key) {
        return $.GetModuleFlag(M, memAddress(Key), (long)Key.remaining());
    }

    /** {@code LLVMMetadataRef LLVMGetModuleFlag(LLVMModuleRef M, char const * Key, size_t KeyLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMGetModuleFlag(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Key) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var KeyEncodedLength = stack.nUTF8(Key, false);
            var KeyEncoded = stack.getPointerAddress();
            return $.GetModuleFlag(M, KeyEncoded, KeyEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAddModuleFlag ] ---

    /** {@code void LLVMAddModuleFlag(LLVMModuleRef M, LLVMModuleFlagBehavior Behavior, char const * Key, size_t KeyLen, LLVMMetadataRef Val)} */
    public static void LLVMAddModuleFlag(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMModuleFlagBehavior") int Behavior, @NativeType("char const *") ByteBuffer Key, @NativeType("LLVMMetadataRef") long Val) {
        $.AddModuleFlag(M, Behavior, memAddress(Key), (long)Key.remaining(), Val);
    }

    /** {@code void LLVMAddModuleFlag(LLVMModuleRef M, LLVMModuleFlagBehavior Behavior, char const * Key, size_t KeyLen, LLVMMetadataRef Val)} */
    public static void LLVMAddModuleFlag(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMModuleFlagBehavior") int Behavior, @NativeType("char const *") CharSequence Key, @NativeType("LLVMMetadataRef") long Val) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var KeyEncodedLength = stack.nUTF8(Key, false);
            var KeyEncoded = stack.getPointerAddress();
            $.AddModuleFlag(M, Behavior, KeyEncoded, KeyEncodedLength, Val);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDumpModule ] ---

    /** {@code void LLVMDumpModule(LLVMModuleRef M)} */
    public static void LLVMDumpModule(@NativeType("LLVMModuleRef") long M) {
        $.DumpModule(M);
    }

    // --- [ LLVMPrintModuleToFile ] ---

    /** {@code LLVMBool LLVMPrintModuleToFile(LLVMModuleRef M, char const * Filename, char ** ErrorMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMPrintModuleToFile(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Filename, @NativeType("char **") PointerBuffer ErrorMessage) {
        if (CHECKS) {
            checkNT1(Filename);
            check(ErrorMessage, 1);
        }
        return $.PrintModuleToFile(M, memAddress(Filename), memAddress(ErrorMessage));
    }

    /** {@code LLVMBool LLVMPrintModuleToFile(LLVMModuleRef M, char const * Filename, char ** ErrorMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMPrintModuleToFile(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Filename, @NativeType("char **") PointerBuffer ErrorMessage) {
        if (CHECKS) {
            check(ErrorMessage, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Filename, true);
            var FilenameEncoded = stack.getPointerAddress();
            return $.PrintModuleToFile(M, FilenameEncoded, memAddress(ErrorMessage));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMPrintModuleToString ] ---

    /** {@code char * LLVMPrintModuleToString(LLVMModuleRef M)} */
    public static @NativeType("char *") String LLVMPrintModuleToString(@NativeType("LLVMModuleRef") long M) {
        var __result = $.PrintModuleToString(M);
        return memUTF8(__result);
    }

    // --- [ LLVMGetModuleInlineAsm ] ---

    /** {@code char const * LLVMGetModuleInlineAsm(LLVMModuleRef M, size_t * Len)} */
    public static @NativeType("char const *") String LLVMGetModuleInlineAsm(@NativeType("LLVMModuleRef") long M) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocPointer(1);
            var __result = $.GetModuleInlineAsm(M, memAddress(Len));
            return memUTF8(__result, (int)Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMSetModuleInlineAsm2 ] ---

    /** {@code void LLVMSetModuleInlineAsm2(LLVMModuleRef M, char const * Asm, size_t Len)} */
    public static void LLVMSetModuleInlineAsm2(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Asm) {
        $.SetModuleInlineAsm2(M, memAddress(Asm), (long)Asm.remaining());
    }

    /** {@code void LLVMSetModuleInlineAsm2(LLVMModuleRef M, char const * Asm, size_t Len)} */
    public static void LLVMSetModuleInlineAsm2(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Asm) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var AsmEncodedLength = stack.nUTF8(Asm, false);
            var AsmEncoded = stack.getPointerAddress();
            $.SetModuleInlineAsm2(M, AsmEncoded, AsmEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAppendModuleInlineAsm ] ---

    /** {@code void LLVMAppendModuleInlineAsm(LLVMModuleRef M, char const * Asm, size_t Len)} */
    public static void LLVMAppendModuleInlineAsm(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Asm) {
        $.AppendModuleInlineAsm(M, memAddress(Asm), (long)Asm.remaining());
    }

    /** {@code void LLVMAppendModuleInlineAsm(LLVMModuleRef M, char const * Asm, size_t Len)} */
    public static void LLVMAppendModuleInlineAsm(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Asm) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var AsmEncodedLength = stack.nUTF8(Asm, false);
            var AsmEncoded = stack.getPointerAddress();
            $.AppendModuleInlineAsm(M, AsmEncoded, AsmEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetInlineAsm ] ---

    /** {@code LLVMValueRef LLVMGetInlineAsm(LLVMTypeRef Ty, char const * AsmString, size_t AsmStringSize, char const * Constraints, size_t ConstraintsSize, LLVMBool HasSideEffects, LLVMBool IsAlignStack, LLVMInlineAsmDialect Dialect, LLVMBool CanThrow)} */
    public static @NativeType("LLVMValueRef") long LLVMGetInlineAsm(@NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") ByteBuffer AsmString, @NativeType("char const *") ByteBuffer Constraints, @NativeType("LLVMBool") boolean HasSideEffects, @NativeType("LLVMBool") boolean IsAlignStack, @NativeType("LLVMInlineAsmDialect") int Dialect, @NativeType("LLVMBool") boolean CanThrow) {
        return $.GetInlineAsm(Ty, memAddress(AsmString), (long)AsmString.remaining(), memAddress(Constraints), (long)Constraints.remaining(), HasSideEffects, IsAlignStack, Dialect, CanThrow);
    }

    /** {@code LLVMValueRef LLVMGetInlineAsm(LLVMTypeRef Ty, char const * AsmString, size_t AsmStringSize, char const * Constraints, size_t ConstraintsSize, LLVMBool HasSideEffects, LLVMBool IsAlignStack, LLVMInlineAsmDialect Dialect, LLVMBool CanThrow)} */
    public static @NativeType("LLVMValueRef") long LLVMGetInlineAsm(@NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") CharSequence AsmString, @NativeType("char const *") CharSequence Constraints, @NativeType("LLVMBool") boolean HasSideEffects, @NativeType("LLVMBool") boolean IsAlignStack, @NativeType("LLVMInlineAsmDialect") int Dialect, @NativeType("LLVMBool") boolean CanThrow) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var AsmStringEncodedLength = stack.nUTF8(AsmString, false);
            var AsmStringEncoded = stack.getPointerAddress();
            var ConstraintsEncodedLength = stack.nUTF8(Constraints, false);
            var ConstraintsEncoded = stack.getPointerAddress();
            return $.GetInlineAsm(Ty, AsmStringEncoded, AsmStringEncodedLength, ConstraintsEncoded, ConstraintsEncodedLength, HasSideEffects, IsAlignStack, Dialect, CanThrow);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetInlineAsmAsmString ] ---

    /** {@code char const * LLVMGetInlineAsmAsmString(LLVMValueRef InlineAsmVal, size_t * Len)} */
    public static @Nullable @NativeType("char const *") String LLVMGetInlineAsmAsmString(@NativeType("LLVMValueRef") long InlineAsmVal) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocPointer(1);
            var __result = $.GetInlineAsmAsmString(InlineAsmVal, memAddress(Len));
            return memUTF8Safe(__result, (int)Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetInlineAsmConstraintString ] ---

    /** {@code char const * LLVMGetInlineAsmConstraintString(LLVMValueRef InlineAsmVal, size_t * Len)} */
    public static @Nullable @NativeType("char const *") String LLVMGetInlineAsmConstraintString(@NativeType("LLVMValueRef") long InlineAsmVal) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocPointer(1);
            var __result = $.GetInlineAsmConstraintString(InlineAsmVal, memAddress(Len));
            return memUTF8Safe(__result, (int)Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetInlineAsmDialect ] ---

    /** {@code LLVMInlineAsmDialect LLVMGetInlineAsmDialect(LLVMValueRef InlineAsmVal)} */
    public static @NativeType("LLVMInlineAsmDialect") int LLVMGetInlineAsmDialect(@NativeType("LLVMValueRef") long InlineAsmVal) {
        return $.GetInlineAsmDialect(InlineAsmVal);
    }

    // --- [ LLVMGetInlineAsmFunctionType ] ---

    /** {@code LLVMTypeRef LLVMGetInlineAsmFunctionType(LLVMValueRef InlineAsmVal)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetInlineAsmFunctionType(@NativeType("LLVMValueRef") long InlineAsmVal) {
        return $.GetInlineAsmFunctionType(InlineAsmVal);
    }

    // --- [ LLVMGetInlineAsmHasSideEffects ] ---

    /** {@code LLVMBool LLVMGetInlineAsmHasSideEffects(LLVMValueRef InlineAsmVal)} */
    public static @NativeType("LLVMBool") boolean LLVMGetInlineAsmHasSideEffects(@NativeType("LLVMValueRef") long InlineAsmVal) {
        return $.GetInlineAsmHasSideEffects(InlineAsmVal);
    }

    // --- [ LLVMGetInlineAsmNeedsAlignedStack ] ---

    /** {@code LLVMBool LLVMGetInlineAsmNeedsAlignedStack(LLVMValueRef InlineAsmVal)} */
    public static @NativeType("LLVMBool") boolean LLVMGetInlineAsmNeedsAlignedStack(@NativeType("LLVMValueRef") long InlineAsmVal) {
        return $.GetInlineAsmNeedsAlignedStack(InlineAsmVal);
    }

    // --- [ LLVMGetInlineAsmCanUnwind ] ---

    /** {@code LLVMBool LLVMGetInlineAsmCanUnwind(LLVMValueRef InlineAsmVal)} */
    public static @NativeType("LLVMBool") boolean LLVMGetInlineAsmCanUnwind(@NativeType("LLVMValueRef") long InlineAsmVal) {
        return $.GetInlineAsmCanUnwind(InlineAsmVal);
    }

    // --- [ LLVMGetModuleContext ] ---

    /** {@code LLVMContextRef LLVMGetModuleContext(LLVMModuleRef M)} */
    public static @NativeType("LLVMContextRef") long LLVMGetModuleContext(@NativeType("LLVMModuleRef") long M) {
        return $.GetModuleContext(M);
    }

    // --- [ LLVMGetTypeByName ] ---

    /** {@code LLVMTypeRef LLVMGetTypeByName(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetTypeByName(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.GetTypeByName(M, memAddress(Name));
    }

    /** {@code LLVMTypeRef LLVMGetTypeByName(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetTypeByName(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.GetTypeByName(M, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetFirstNamedMetadata ] ---

    /** {@code LLVMNamedMDNodeRef LLVMGetFirstNamedMetadata(LLVMModuleRef M)} */
    public static @NativeType("LLVMNamedMDNodeRef") long LLVMGetFirstNamedMetadata(@NativeType("LLVMModuleRef") long M) {
        return $.GetFirstNamedMetadata(M);
    }

    // --- [ LLVMGetLastNamedMetadata ] ---

    /** {@code LLVMNamedMDNodeRef LLVMGetLastNamedMetadata(LLVMModuleRef M)} */
    public static @NativeType("LLVMNamedMDNodeRef") long LLVMGetLastNamedMetadata(@NativeType("LLVMModuleRef") long M) {
        return $.GetLastNamedMetadata(M);
    }

    // --- [ LLVMGetNextNamedMetadata ] ---

    /** {@code LLVMNamedMDNodeRef LLVMGetNextNamedMetadata(LLVMNamedMDNodeRef NamedMDNode)} */
    public static @NativeType("LLVMNamedMDNodeRef") long LLVMGetNextNamedMetadata(@NativeType("LLVMNamedMDNodeRef") long NamedMDNode) {
        return $.GetNextNamedMetadata(NamedMDNode);
    }

    // --- [ LLVMGetPreviousNamedMetadata ] ---

    /** {@code LLVMNamedMDNodeRef LLVMGetPreviousNamedMetadata(LLVMNamedMDNodeRef NamedMDNode)} */
    public static @NativeType("LLVMNamedMDNodeRef") long LLVMGetPreviousNamedMetadata(@NativeType("LLVMNamedMDNodeRef") long NamedMDNode) {
        return $.GetPreviousNamedMetadata(NamedMDNode);
    }

    // --- [ LLVMGetNamedMetadata ] ---

    /** {@code LLVMNamedMDNodeRef LLVMGetNamedMetadata(LLVMModuleRef M, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMNamedMDNodeRef") long LLVMGetNamedMetadata(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        return $.GetNamedMetadata(M, memAddress(Name), (long)Name.remaining());
    }

    /** {@code LLVMNamedMDNodeRef LLVMGetNamedMetadata(LLVMModuleRef M, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMNamedMDNodeRef") long LLVMGetNamedMetadata(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetNamedMetadata(M, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetOrInsertNamedMetadata ] ---

    /** {@code LLVMNamedMDNodeRef LLVMGetOrInsertNamedMetadata(LLVMModuleRef M, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMNamedMDNodeRef") long LLVMGetOrInsertNamedMetadata(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        return $.GetOrInsertNamedMetadata(M, memAddress(Name), (long)Name.remaining());
    }

    /** {@code LLVMNamedMDNodeRef LLVMGetOrInsertNamedMetadata(LLVMModuleRef M, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMNamedMDNodeRef") long LLVMGetOrInsertNamedMetadata(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetOrInsertNamedMetadata(M, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNamedMetadataName ] ---

    /** {@code char const * LLVMGetNamedMetadataName(LLVMNamedMDNodeRef NamedMD, size_t * NameLen)} */
    public static @NativeType("char const *") String LLVMGetNamedMetadataName(@NativeType("LLVMNamedMDNodeRef") long NamedMD) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameLen = stack.callocPointer(1);
            var __result = $.GetNamedMetadataName(NamedMD, memAddress(NameLen));
            return memUTF8(__result, (int)NameLen.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNamedMetadataNumOperands ] ---

    /** {@code unsigned int LLVMGetNamedMetadataNumOperands(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("unsigned int") int LLVMGetNamedMetadataNumOperands(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.GetNamedMetadataNumOperands(M, memAddress(Name));
    }

    /** {@code unsigned int LLVMGetNamedMetadataNumOperands(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("unsigned int") int LLVMGetNamedMetadataNumOperands(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.GetNamedMetadataNumOperands(M, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNamedMetadataOperands ] ---

    /** {@code void LLVMGetNamedMetadataOperands(LLVMModuleRef M, char const * Name, LLVMValueRef * Dest)} */
    public static void LLVMGetNamedMetadataOperands(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMValueRef *") PointerBuffer Dest) {
        if (CHECKS) {
            checkNT1(Name);
            if (DEBUG) {
                check(Dest, LLVMGetNamedMetadataNumOperands(M, Name));
            }
        }
        $.GetNamedMetadataOperands(M, memAddress(Name), memAddress(Dest));
    }

    /** {@code void LLVMGetNamedMetadataOperands(LLVMModuleRef M, char const * Name, LLVMValueRef * Dest)} */
    public static void LLVMGetNamedMetadataOperands(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name, @NativeType("LLVMValueRef *") PointerBuffer Dest) {
        if (CHECKS) {
            if (DEBUG) {
                check(Dest, LLVMGetNamedMetadataNumOperands(M, Name));
            }
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            $.GetNamedMetadataOperands(M, NameEncoded, memAddress(Dest));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAddNamedMetadataOperand ] ---

    /** {@code void LLVMAddNamedMetadataOperand(LLVMModuleRef M, char const * Name, LLVMValueRef Val)} */
    public static void LLVMAddNamedMetadataOperand(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMValueRef") long Val) {
        if (CHECKS) {
            checkNT1(Name);
        }
        $.AddNamedMetadataOperand(M, memAddress(Name), Val);
    }

    /** {@code void LLVMAddNamedMetadataOperand(LLVMModuleRef M, char const * Name, LLVMValueRef Val)} */
    public static void LLVMAddNamedMetadataOperand(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name, @NativeType("LLVMValueRef") long Val) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            $.AddNamedMetadataOperand(M, NameEncoded, Val);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetDebugLocDirectory ] ---

    /** {@code char const * LLVMGetDebugLocDirectory(LLVMValueRef Val, unsigned int * Length)} */
    public static @Nullable @NativeType("char const *") String LLVMGetDebugLocDirectory(@NativeType("LLVMValueRef") long Val) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Length = stack.callocInt(1);
            var __result = $.GetDebugLocDirectory(Val, memAddress(Length));
            return memUTF8Safe(__result, Length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetDebugLocFilename ] ---

    /** {@code char const * LLVMGetDebugLocFilename(LLVMValueRef Val, unsigned int * Length)} */
    public static @Nullable @NativeType("char const *") String LLVMGetDebugLocFilename(@NativeType("LLVMValueRef") long Val) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Length = stack.callocInt(1);
            var __result = $.GetDebugLocFilename(Val, memAddress(Length));
            return memUTF8Safe(__result, Length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetDebugLocLine ] ---

    /** {@code unsigned int LLVMGetDebugLocLine(LLVMValueRef Val)} */
    public static @NativeType("unsigned int") int LLVMGetDebugLocLine(@NativeType("LLVMValueRef") long Val) {
        return $.GetDebugLocLine(Val);
    }

    // --- [ LLVMGetDebugLocColumn ] ---

    /** {@code unsigned int LLVMGetDebugLocColumn(LLVMValueRef Val)} */
    public static @NativeType("unsigned int") int LLVMGetDebugLocColumn(@NativeType("LLVMValueRef") long Val) {
        return $.GetDebugLocColumn(Val);
    }

    // --- [ LLVMAddFunction ] ---

    /** {@code LLVMValueRef LLVMAddFunction(LLVMModuleRef M, char const * Name, LLVMTypeRef FunctionTy)} */
    public static @NativeType("LLVMValueRef") long LLVMAddFunction(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMTypeRef") long FunctionTy) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.AddFunction(M, memAddress(Name), FunctionTy);
    }

    /** {@code LLVMValueRef LLVMAddFunction(LLVMModuleRef M, char const * Name, LLVMTypeRef FunctionTy)} */
    public static @NativeType("LLVMValueRef") long LLVMAddFunction(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name, @NativeType("LLVMTypeRef") long FunctionTy) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.AddFunction(M, NameEncoded, FunctionTy);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetOrInsertFunction ] ---

    /** {@code LLVMValueRef LLVMGetOrInsertFunction(LLVMModuleRef M, char const * Name, size_t NameLen, LLVMTypeRef FunctionTy)} */
    public static @NativeType("LLVMValueRef") long LLVMGetOrInsertFunction(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMTypeRef") long FunctionTy) {
        return $.GetOrInsertFunction(M, memAddress(Name), (long)Name.remaining(), FunctionTy);
    }

    /** {@code LLVMValueRef LLVMGetOrInsertFunction(LLVMModuleRef M, char const * Name, size_t NameLen, LLVMTypeRef FunctionTy)} */
    public static @NativeType("LLVMValueRef") long LLVMGetOrInsertFunction(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name, @NativeType("LLVMTypeRef") long FunctionTy) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetOrInsertFunction(M, NameEncoded, NameEncodedLength, FunctionTy);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNamedFunction ] ---

    /** {@code LLVMValueRef LLVMGetNamedFunction(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedFunction(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.GetNamedFunction(M, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMGetNamedFunction(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedFunction(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.GetNamedFunction(M, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNamedFunctionWithLength ] ---

    /** {@code LLVMValueRef LLVMGetNamedFunctionWithLength(LLVMModuleRef M, char const * Name, size_t Length)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedFunctionWithLength(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        return $.GetNamedFunctionWithLength(M, memAddress(Name), (long)Name.remaining());
    }

    /** {@code LLVMValueRef LLVMGetNamedFunctionWithLength(LLVMModuleRef M, char const * Name, size_t Length)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedFunctionWithLength(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetNamedFunctionWithLength(M, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetFirstFunction ] ---

    /** {@code LLVMValueRef LLVMGetFirstFunction(LLVMModuleRef M)} */
    public static @NativeType("LLVMValueRef") long LLVMGetFirstFunction(@NativeType("LLVMModuleRef") long M) {
        return $.GetFirstFunction(M);
    }

    // --- [ LLVMGetLastFunction ] ---

    /** {@code LLVMValueRef LLVMGetLastFunction(LLVMModuleRef M)} */
    public static @NativeType("LLVMValueRef") long LLVMGetLastFunction(@NativeType("LLVMModuleRef") long M) {
        return $.GetLastFunction(M);
    }

    // --- [ LLVMGetNextFunction ] ---

    /** {@code LLVMValueRef LLVMGetNextFunction(LLVMValueRef Fn)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNextFunction(@NativeType("LLVMValueRef") long Fn) {
        return $.GetNextFunction(Fn);
    }

    // --- [ LLVMGetPreviousFunction ] ---

    /** {@code LLVMValueRef LLVMGetPreviousFunction(LLVMValueRef Fn)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPreviousFunction(@NativeType("LLVMValueRef") long Fn) {
        return $.GetPreviousFunction(Fn);
    }

    // --- [ LLVMSetModuleInlineAsm ] ---

    /** {@code void LLVMSetModuleInlineAsm(LLVMModuleRef M, char const * Asm)} */
    public static void LLVMSetModuleInlineAsm(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Asm) {
        if (CHECKS) {
            checkNT1(Asm);
        }
        $.SetModuleInlineAsm(M, memAddress(Asm));
    }

    /** {@code void LLVMSetModuleInlineAsm(LLVMModuleRef M, char const * Asm)} */
    public static void LLVMSetModuleInlineAsm(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Asm) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Asm, true);
            var AsmEncoded = stack.getPointerAddress();
            $.SetModuleInlineAsm(M, AsmEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetTypeKind ] ---

    /** {@code LLVMTypeKind LLVMGetTypeKind(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMTypeKind") int LLVMGetTypeKind(@NativeType("LLVMTypeRef") long Ty) {
        return $.GetTypeKind(Ty);
    }

    // --- [ LLVMTypeIsSized ] ---

    /** {@code LLVMBool LLVMTypeIsSized(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMBool") boolean LLVMTypeIsSized(@NativeType("LLVMTypeRef") long Ty) {
        return $.TypeIsSized(Ty);
    }

    // --- [ LLVMGetTypeContext ] ---

    /** {@code LLVMContextRef LLVMGetTypeContext(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMContextRef") long LLVMGetTypeContext(@NativeType("LLVMTypeRef") long Ty) {
        return $.GetTypeContext(Ty);
    }

    // --- [ LLVMDumpType ] ---

    /** {@code void LLVMDumpType(LLVMTypeRef Val)} */
    public static void LLVMDumpType(@NativeType("LLVMTypeRef") long Val) {
        $.DumpType(Val);
    }

    // --- [ LLVMPrintTypeToString ] ---

    /** {@code char * LLVMPrintTypeToString(LLVMTypeRef Val)} */
    public static @NativeType("char *") String LLVMPrintTypeToString(@NativeType("LLVMTypeRef") long Val) {
        var __result = $.PrintTypeToString(Val);
        return memUTF8(__result);
    }

    // --- [ LLVMInt1TypeInContext ] ---

    /** {@code LLVMTypeRef LLVMInt1TypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt1TypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.Int1TypeInContext(C);
    }

    // --- [ LLVMInt8TypeInContext ] ---

    /** {@code LLVMTypeRef LLVMInt8TypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt8TypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.Int8TypeInContext(C);
    }

    // --- [ LLVMInt16TypeInContext ] ---

    /** {@code LLVMTypeRef LLVMInt16TypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt16TypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.Int16TypeInContext(C);
    }

    // --- [ LLVMInt32TypeInContext ] ---

    /** {@code LLVMTypeRef LLVMInt32TypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt32TypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.Int32TypeInContext(C);
    }

    // --- [ LLVMInt64TypeInContext ] ---

    /** {@code LLVMTypeRef LLVMInt64TypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt64TypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.Int64TypeInContext(C);
    }

    // --- [ LLVMInt128TypeInContext ] ---

    /** {@code LLVMTypeRef LLVMInt128TypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt128TypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.Int128TypeInContext(C);
    }

    // --- [ LLVMIntTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMIntTypeInContext(LLVMContextRef C, unsigned int NumBits)} */
    public static @NativeType("LLVMTypeRef") long LLVMIntTypeInContext(@NativeType("LLVMContextRef") long C, @NativeType("unsigned int") int NumBits) {
        return $.IntTypeInContext(C, NumBits);
    }

    // --- [ LLVMInt1Type ] ---

    /** {@code LLVMTypeRef LLVMInt1Type(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt1Type() {
        return $.Int1Type();
    }

    // --- [ LLVMInt8Type ] ---

    /** {@code LLVMTypeRef LLVMInt8Type(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt8Type() {
        return $.Int8Type();
    }

    // --- [ LLVMInt16Type ] ---

    /** {@code LLVMTypeRef LLVMInt16Type(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt16Type() {
        return $.Int16Type();
    }

    // --- [ LLVMInt32Type ] ---

    /** {@code LLVMTypeRef LLVMInt32Type(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt32Type() {
        return $.Int32Type();
    }

    // --- [ LLVMInt64Type ] ---

    /** {@code LLVMTypeRef LLVMInt64Type(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt64Type() {
        return $.Int64Type();
    }

    // --- [ LLVMInt128Type ] ---

    /** {@code LLVMTypeRef LLVMInt128Type(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMInt128Type() {
        return $.Int128Type();
    }

    // --- [ LLVMIntType ] ---

    /** {@code LLVMTypeRef LLVMIntType(unsigned int NumBits)} */
    public static @NativeType("LLVMTypeRef") long LLVMIntType(@NativeType("unsigned int") int NumBits) {
        return $.IntType(NumBits);
    }

    // --- [ LLVMGetIntTypeWidth ] ---

    /** {@code unsigned int LLVMGetIntTypeWidth(LLVMTypeRef IntegerTy)} */
    public static @NativeType("unsigned int") int LLVMGetIntTypeWidth(@NativeType("LLVMTypeRef") long IntegerTy) {
        return $.GetIntTypeWidth(IntegerTy);
    }

    // --- [ LLVMHalfTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMHalfTypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMHalfTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.HalfTypeInContext(C);
    }

    // --- [ LLVMBFloatTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMBFloatTypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMBFloatTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.BFloatTypeInContext(C);
    }

    // --- [ LLVMFloatTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMFloatTypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMFloatTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.FloatTypeInContext(C);
    }

    // --- [ LLVMDoubleTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMDoubleTypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMDoubleTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.DoubleTypeInContext(C);
    }

    // --- [ LLVMX86FP80TypeInContext ] ---

    /** {@code LLVMTypeRef LLVMX86FP80TypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMX86FP80TypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.X86FP80TypeInContext(C);
    }

    // --- [ LLVMFP128TypeInContext ] ---

    /** {@code LLVMTypeRef LLVMFP128TypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMFP128TypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.FP128TypeInContext(C);
    }

    // --- [ LLVMPPCFP128TypeInContext ] ---

    /** {@code LLVMTypeRef LLVMPPCFP128TypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMPPCFP128TypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.PPCFP128TypeInContext(C);
    }

    // --- [ LLVMHalfType ] ---

    /** {@code LLVMTypeRef LLVMHalfType(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMHalfType() {
        return $.HalfType();
    }

    // --- [ LLVMBFloatType ] ---

    /** {@code LLVMTypeRef LLVMBFloatType(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMBFloatType() {
        return $.BFloatType();
    }

    // --- [ LLVMFloatType ] ---

    /** {@code LLVMTypeRef LLVMFloatType(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMFloatType() {
        return $.FloatType();
    }

    // --- [ LLVMDoubleType ] ---

    /** {@code LLVMTypeRef LLVMDoubleType(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMDoubleType() {
        return $.DoubleType();
    }

    // --- [ LLVMX86FP80Type ] ---

    /** {@code LLVMTypeRef LLVMX86FP80Type(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMX86FP80Type() {
        return $.X86FP80Type();
    }

    // --- [ LLVMFP128Type ] ---

    /** {@code LLVMTypeRef LLVMFP128Type(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMFP128Type() {
        return $.FP128Type();
    }

    // --- [ LLVMPPCFP128Type ] ---

    /** {@code LLVMTypeRef LLVMPPCFP128Type(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMPPCFP128Type() {
        return $.PPCFP128Type();
    }

    // --- [ LLVMFunctionType ] ---

    /** {@code LLVMTypeRef LLVMFunctionType(LLVMTypeRef ReturnType, LLVMTypeRef * ParamTypes, unsigned int ParamCount, LLVMBool IsVarArg)} */
    public static @NativeType("LLVMTypeRef") long LLVMFunctionType(@NativeType("LLVMTypeRef") long ReturnType, @NativeType("LLVMTypeRef *") PointerBuffer ParamTypes, @NativeType("LLVMBool") boolean IsVarArg) {
        return $.FunctionType(ReturnType, memAddress(ParamTypes), ParamTypes.remaining(), IsVarArg);
    }

    // --- [ LLVMIsFunctionVarArg ] ---

    /** {@code LLVMBool LLVMIsFunctionVarArg(LLVMTypeRef FunctionTy)} */
    public static @NativeType("LLVMBool") boolean LLVMIsFunctionVarArg(@NativeType("LLVMTypeRef") long FunctionTy) {
        return $.IsFunctionVarArg(FunctionTy);
    }

    // --- [ LLVMGetReturnType ] ---

    /** {@code LLVMTypeRef LLVMGetReturnType(LLVMTypeRef FunctionTy)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetReturnType(@NativeType("LLVMTypeRef") long FunctionTy) {
        return $.GetReturnType(FunctionTy);
    }

    // --- [ LLVMCountParamTypes ] ---

    /** {@code unsigned int LLVMCountParamTypes(LLVMTypeRef FunctionTy)} */
    public static @NativeType("unsigned int") int LLVMCountParamTypes(@NativeType("LLVMTypeRef") long FunctionTy) {
        return $.CountParamTypes(FunctionTy);
    }

    // --- [ LLVMGetParamTypes ] ---

    /** {@code void LLVMGetParamTypes(LLVMTypeRef FunctionTy, LLVMTypeRef * Dest)} */
    public static void LLVMGetParamTypes(@NativeType("LLVMTypeRef") long FunctionTy, @NativeType("LLVMTypeRef *") PointerBuffer Dest) {
        if (CHECKS) {
            if (DEBUG) {
                check(Dest, LLVMCountParamTypes(FunctionTy));
            }
        }
        $.GetParamTypes(FunctionTy, memAddress(Dest));
    }

    // --- [ LLVMStructTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMStructTypeInContext(LLVMContextRef C, LLVMTypeRef * ElementTypes, unsigned int ElementCount, LLVMBool Packed)} */
    public static @NativeType("LLVMTypeRef") long LLVMStructTypeInContext(@NativeType("LLVMContextRef") long C, @NativeType("LLVMTypeRef *") PointerBuffer ElementTypes, @NativeType("LLVMBool") boolean Packed) {
        return $.StructTypeInContext(C, memAddress(ElementTypes), ElementTypes.remaining(), Packed);
    }

    // --- [ LLVMStructType ] ---

    /** {@code LLVMTypeRef LLVMStructType(LLVMTypeRef * ElementTypes, unsigned int ElementCount, LLVMBool Packed)} */
    public static @NativeType("LLVMTypeRef") long LLVMStructType(@NativeType("LLVMTypeRef *") PointerBuffer ElementTypes, @NativeType("LLVMBool") boolean Packed) {
        return $.StructType(memAddress(ElementTypes), ElementTypes.remaining(), Packed);
    }

    // --- [ LLVMStructCreateNamed ] ---

    /** {@code LLVMTypeRef LLVMStructCreateNamed(LLVMContextRef C, char const * Name)} */
    public static @NativeType("LLVMTypeRef") long LLVMStructCreateNamed(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.StructCreateNamed(C, memAddress(Name));
    }

    /** {@code LLVMTypeRef LLVMStructCreateNamed(LLVMContextRef C, char const * Name)} */
    public static @NativeType("LLVMTypeRef") long LLVMStructCreateNamed(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.StructCreateNamed(C, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetStructName ] ---

    /** {@code char const * LLVMGetStructName(LLVMTypeRef Ty)} */
    public static @Nullable @NativeType("char const *") String LLVMGetStructName(@NativeType("LLVMTypeRef") long Ty) {
        var __result = $.GetStructName(Ty);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMStructSetBody ] ---

    /** {@code void LLVMStructSetBody(LLVMTypeRef StructTy, LLVMTypeRef * ElementTypes, unsigned int ElementCount, LLVMBool Packed)} */
    public static void LLVMStructSetBody(@NativeType("LLVMTypeRef") long StructTy, @NativeType("LLVMTypeRef *") PointerBuffer ElementTypes, @NativeType("LLVMBool") boolean Packed) {
        $.StructSetBody(StructTy, memAddress(ElementTypes), ElementTypes.remaining(), Packed);
    }

    // --- [ LLVMCountStructElementTypes ] ---

    /** {@code unsigned int LLVMCountStructElementTypes(LLVMTypeRef StructTy)} */
    public static @NativeType("unsigned int") int LLVMCountStructElementTypes(@NativeType("LLVMTypeRef") long StructTy) {
        return $.CountStructElementTypes(StructTy);
    }

    // --- [ LLVMGetStructElementTypes ] ---

    /** {@code void LLVMGetStructElementTypes(LLVMTypeRef StructTy, LLVMTypeRef * Dest)} */
    public static void LLVMGetStructElementTypes(@NativeType("LLVMTypeRef") long StructTy, @NativeType("LLVMTypeRef *") PointerBuffer Dest) {
        if (CHECKS) {
            if (DEBUG) {
                check(Dest, LLVMCountStructElementTypes(StructTy));
            }
        }
        $.GetStructElementTypes(StructTy, memAddress(Dest));
    }

    // --- [ LLVMStructGetTypeAtIndex ] ---

    /** {@code LLVMTypeRef LLVMStructGetTypeAtIndex(LLVMTypeRef StructTy, unsigned int i)} */
    public static @NativeType("LLVMTypeRef") long LLVMStructGetTypeAtIndex(@NativeType("LLVMTypeRef") long StructTy, @NativeType("unsigned int") int i) {
        return $.StructGetTypeAtIndex(StructTy, i);
    }

    // --- [ LLVMIsPackedStruct ] ---

    /** {@code LLVMBool LLVMIsPackedStruct(LLVMTypeRef StructTy)} */
    public static @NativeType("LLVMBool") boolean LLVMIsPackedStruct(@NativeType("LLVMTypeRef") long StructTy) {
        return $.IsPackedStruct(StructTy);
    }

    // --- [ LLVMIsOpaqueStruct ] ---

    /** {@code LLVMBool LLVMIsOpaqueStruct(LLVMTypeRef StructTy)} */
    public static @NativeType("LLVMBool") boolean LLVMIsOpaqueStruct(@NativeType("LLVMTypeRef") long StructTy) {
        return $.IsOpaqueStruct(StructTy);
    }

    // --- [ LLVMIsLiteralStruct ] ---

    /** {@code LLVMBool LLVMIsLiteralStruct(LLVMTypeRef StructTy)} */
    public static @NativeType("LLVMBool") boolean LLVMIsLiteralStruct(@NativeType("LLVMTypeRef") long StructTy) {
        return $.IsLiteralStruct(StructTy);
    }

    // --- [ LLVMGetElementType ] ---

    /** {@code LLVMTypeRef LLVMGetElementType(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetElementType(@NativeType("LLVMTypeRef") long Ty) {
        return $.GetElementType(Ty);
    }

    // --- [ LLVMGetSubtypes ] ---

    /** {@code void LLVMGetSubtypes(LLVMTypeRef Tp, LLVMTypeRef * Arr)} */
    public static void LLVMGetSubtypes(@NativeType("LLVMTypeRef") long Tp, @NativeType("LLVMTypeRef *") PointerBuffer Arr) {
        $.GetSubtypes(Tp, memAddress(Arr));
    }

    // --- [ LLVMGetNumContainedTypes ] ---

    /** {@code unsigned int LLVMGetNumContainedTypes(LLVMTypeRef Tp)} */
    public static @NativeType("unsigned int") int LLVMGetNumContainedTypes(@NativeType("LLVMTypeRef") long Tp) {
        return $.GetNumContainedTypes(Tp);
    }

    // --- [ LLVMArrayType ] ---

    /** {@code LLVMTypeRef LLVMArrayType(LLVMTypeRef ElementType, unsigned int ElementCount)} */
    public static @NativeType("LLVMTypeRef") long LLVMArrayType(@NativeType("LLVMTypeRef") long ElementType, @NativeType("unsigned int") int ElementCount) {
        return $.ArrayType(ElementType, ElementCount);
    }

    // --- [ LLVMArrayType2 ] ---

    /** {@code LLVMTypeRef LLVMArrayType2(LLVMTypeRef ElementType, uint64_t ElementCount)} */
    public static @NativeType("LLVMTypeRef") long LLVMArrayType2(@NativeType("LLVMTypeRef") long ElementType, @NativeType("uint64_t") long ElementCount) {
        return $.ArrayType2(ElementType, ElementCount);
    }

    // --- [ LLVMGetArrayLength ] ---

    /** {@code unsigned int LLVMGetArrayLength(LLVMTypeRef ArrayTy)} */
    public static @NativeType("unsigned int") int LLVMGetArrayLength(@NativeType("LLVMTypeRef") long ArrayTy) {
        return $.GetArrayLength(ArrayTy);
    }

    // --- [ LLVMGetArrayLength2 ] ---

    /** {@code uint64_t LLVMGetArrayLength2(LLVMTypeRef ArrayTy)} */
    public static @NativeType("uint64_t") long LLVMGetArrayLength2(@NativeType("LLVMTypeRef") long ArrayTy) {
        return $.GetArrayLength2(ArrayTy);
    }

    // --- [ LLVMPointerType ] ---

    /** {@code LLVMTypeRef LLVMPointerType(LLVMTypeRef ElementType, unsigned int AddressSpace)} */
    public static @NativeType("LLVMTypeRef") long LLVMPointerType(@NativeType("LLVMTypeRef") long ElementType, @NativeType("unsigned int") int AddressSpace) {
        return $.PointerType(ElementType, AddressSpace);
    }

    // --- [ LLVMPointerTypeIsOpaque ] ---

    /** {@code LLVMBool LLVMPointerTypeIsOpaque(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMBool") boolean LLVMPointerTypeIsOpaque(@NativeType("LLVMTypeRef") long Ty) {
        return $.PointerTypeIsOpaque(Ty);
    }

    // --- [ LLVMPointerTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMPointerTypeInContext(LLVMContextRef C, unsigned AddressSpace)} */
    public static @NativeType("LLVMTypeRef") long LLVMPointerTypeInContext(@NativeType("LLVMContextRef") long C, @NativeType("unsigned") int AddressSpace) {
        return $.PointerTypeInContext(C, AddressSpace);
    }

    // --- [ LLVMGetPointerAddressSpace ] ---

    /** {@code unsigned int LLVMGetPointerAddressSpace(LLVMTypeRef PointerTy)} */
    public static @NativeType("unsigned int") int LLVMGetPointerAddressSpace(@NativeType("LLVMTypeRef") long PointerTy) {
        return $.GetPointerAddressSpace(PointerTy);
    }

    // --- [ LLVMVectorType ] ---

    /** {@code LLVMTypeRef LLVMVectorType(LLVMTypeRef ElementType, unsigned int ElementCount)} */
    public static @NativeType("LLVMTypeRef") long LLVMVectorType(@NativeType("LLVMTypeRef") long ElementType, @NativeType("unsigned int") int ElementCount) {
        return $.VectorType(ElementType, ElementCount);
    }

    // --- [ LLVMScalableVectorType ] ---

    /** {@code LLVMTypeRef LLVMScalableVectorType(LLVMTypeRef ElementType, unsigned ElementCount)} */
    public static @NativeType("LLVMTypeRef") long LLVMScalableVectorType(@NativeType("LLVMTypeRef") long ElementType, @NativeType("unsigned") int ElementCount) {
        return $.ScalableVectorType(ElementType, ElementCount);
    }

    // --- [ LLVMGetVectorSize ] ---

    /** {@code unsigned int LLVMGetVectorSize(LLVMTypeRef VectorTy)} */
    public static @NativeType("unsigned int") int LLVMGetVectorSize(@NativeType("LLVMTypeRef") long VectorTy) {
        return $.GetVectorSize(VectorTy);
    }

    // --- [ LLVMGetConstantPtrAuthPointer ] ---

    /** {@code LLVMValueRef LLVMGetConstantPtrAuthPointer(LLVMValueRef PtrAuth)} */
    public static @NativeType("LLVMValueRef") long LLVMGetConstantPtrAuthPointer(@NativeType("LLVMValueRef") long PtrAuth) {
        return $.GetConstantPtrAuthPointer(PtrAuth);
    }

    // --- [ LLVMGetConstantPtrAuthKey ] ---

    /** {@code LLVMValueRef LLVMGetConstantPtrAuthKey(LLVMValueRef PtrAuth)} */
    public static @NativeType("LLVMValueRef") long LLVMGetConstantPtrAuthKey(@NativeType("LLVMValueRef") long PtrAuth) {
        return $.GetConstantPtrAuthKey(PtrAuth);
    }

    // --- [ LLVMGetConstantPtrAuthDiscriminator ] ---

    /** {@code LLVMValueRef LLVMGetConstantPtrAuthDiscriminator(LLVMValueRef PtrAuth)} */
    public static @NativeType("LLVMValueRef") long LLVMGetConstantPtrAuthDiscriminator(@NativeType("LLVMValueRef") long PtrAuth) {
        return $.GetConstantPtrAuthDiscriminator(PtrAuth);
    }

    // --- [ LLVMGetConstantPtrAuthAddrDiscriminator ] ---

    /** {@code LLVMValueRef LLVMGetConstantPtrAuthAddrDiscriminator(LLVMValueRef PtrAuth)} */
    public static @NativeType("LLVMValueRef") long LLVMGetConstantPtrAuthAddrDiscriminator(@NativeType("LLVMValueRef") long PtrAuth) {
        return $.GetConstantPtrAuthAddrDiscriminator(PtrAuth);
    }

    // --- [ LLVMVoidTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMVoidTypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMVoidTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.VoidTypeInContext(C);
    }

    // --- [ LLVMLabelTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMLabelTypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMLabelTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.LabelTypeInContext(C);
    }

    // --- [ LLVMX86MMXTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMX86MMXTypeInContext(LLVMContextRef C)} */
    @Deprecated
    public static @NativeType("LLVMTypeRef") long LLVMX86MMXTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.X86MMXTypeInContext(C);
    }

    // --- [ LLVMX86AMXTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMX86AMXTypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMX86AMXTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.X86AMXTypeInContext(C);
    }

    // --- [ LLVMTokenTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMTokenTypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMTokenTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.TokenTypeInContext(C);
    }

    // --- [ LLVMMetadataTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMMetadataTypeInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMMetadataTypeInContext(@NativeType("LLVMContextRef") long C) {
        return $.MetadataTypeInContext(C);
    }

    // --- [ LLVMVoidType ] ---

    /** {@code LLVMTypeRef LLVMVoidType(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMVoidType() {
        return $.VoidType();
    }

    // --- [ LLVMLabelType ] ---

    /** {@code LLVMTypeRef LLVMLabelType(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMLabelType() {
        return $.LabelType();
    }

    // --- [ LLVMX86MMXType ] ---

    /** {@code LLVMTypeRef LLVMX86MMXType(void)} */
    @Deprecated
    public static @NativeType("LLVMTypeRef") long LLVMX86MMXType() {
        return $.X86MMXType();
    }

    // --- [ LLVMX86AMXType ] ---

    /** {@code LLVMTypeRef LLVMX86AMXType(void)} */
    public static @NativeType("LLVMTypeRef") long LLVMX86AMXType() {
        return $.X86AMXType();
    }

    // --- [ LLVMTargetExtTypeInContext ] ---

    /** {@code LLVMTypeRef LLVMTargetExtTypeInContext(LLVMContextRef C, char const * Name, LLVMTypeRef * TypeParams, unsigned TypeParamCount, unsigned * IntParams, unsigned IntParamCount)} */
    public static @NativeType("LLVMTypeRef") long LLVMTargetExtTypeInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Name, @Nullable @NativeType("LLVMTypeRef *") PointerBuffer TypeParams, @Nullable @NativeType("unsigned *") IntBuffer IntParams) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.TargetExtTypeInContext(C, memAddress(Name), memAddressSafe(TypeParams), remainingSafe(TypeParams), memAddressSafe(IntParams), remainingSafe(IntParams));
    }

    /** {@code LLVMTypeRef LLVMTargetExtTypeInContext(LLVMContextRef C, char const * Name, LLVMTypeRef * TypeParams, unsigned TypeParamCount, unsigned * IntParams, unsigned IntParamCount)} */
    public static @NativeType("LLVMTypeRef") long LLVMTargetExtTypeInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Name, @Nullable @NativeType("LLVMTypeRef *") PointerBuffer TypeParams, @Nullable @NativeType("unsigned *") IntBuffer IntParams) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.TargetExtTypeInContext(C, NameEncoded, memAddressSafe(TypeParams), remainingSafe(TypeParams), memAddressSafe(IntParams), remainingSafe(IntParams));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetTargetExtTypeName ] ---

    /** {@code char const * LLVMGetTargetExtTypeName(LLVMTypeRef TargetExtTy)} */
    public static @Nullable @NativeType("char const *") String LLVMGetTargetExtTypeName(@NativeType("LLVMTypeRef") long TargetExtTy) {
        var __result = $.GetTargetExtTypeName(TargetExtTy);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMGetTargetExtTypeNumTypeParams ] ---

    /** {@code unsigned LLVMGetTargetExtTypeNumTypeParams(LLVMTypeRef TargetExtTy)} */
    public static @NativeType("unsigned") int LLVMGetTargetExtTypeNumTypeParams(@NativeType("LLVMTypeRef") long TargetExtTy) {
        return $.GetTargetExtTypeNumTypeParams(TargetExtTy);
    }

    // --- [ LLVMGetTargetExtTypeTypeParam ] ---

    /** {@code LLVMTypeRef LLVMGetTargetExtTypeTypeParam(LLVMTypeRef TargetExtTy, unsigned Idx)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetTargetExtTypeTypeParam(@NativeType("LLVMTypeRef") long TargetExtTy, @NativeType("unsigned") int Idx) {
        return $.GetTargetExtTypeTypeParam(TargetExtTy, Idx);
    }

    // --- [ LLVMGetTargetExtTypeNumIntParams ] ---

    /** {@code unsigned LLVMGetTargetExtTypeNumIntParams(LLVMTypeRef TargetExtTy)} */
    public static @NativeType("unsigned") int LLVMGetTargetExtTypeNumIntParams(@NativeType("LLVMTypeRef") long TargetExtTy) {
        return $.GetTargetExtTypeNumIntParams(TargetExtTy);
    }

    // --- [ LLVMGetTargetExtTypeIntParam ] ---

    /** {@code unsigned LLVMGetTargetExtTypeIntParam(LLVMTypeRef TargetExtTy, unsigned Idx)} */
    public static @NativeType("unsigned") int LLVMGetTargetExtTypeIntParam(@NativeType("LLVMTypeRef") long TargetExtTy, @NativeType("unsigned") int Idx) {
        return $.GetTargetExtTypeIntParam(TargetExtTy, Idx);
    }

    // --- [ LLVMTypeOf ] ---

    /** {@code LLVMTypeRef LLVMTypeOf(LLVMValueRef Val)} */
    public static @NativeType("LLVMTypeRef") long LLVMTypeOf(@NativeType("LLVMValueRef") long Val) {
        return $.TypeOf(Val);
    }

    // --- [ LLVMGetValueKind ] ---

    /** {@code LLVMValueKind LLVMGetValueKind(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueKind") int LLVMGetValueKind(@NativeType("LLVMValueRef") long Val) {
        return $.GetValueKind(Val);
    }

    // --- [ LLVMGetValueName2 ] ---

    /** {@code char const * LLVMGetValueName2(LLVMValueRef Val, size_t * Length)} */
    public static @NativeType("char const *") String LLVMGetValueName2(@NativeType("LLVMValueRef") long Val) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Length = stack.callocPointer(1);
            var __result = $.GetValueName2(Val, memAddress(Length));
            return memUTF8(__result, (int)Length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMSetValueName2 ] ---

    /** {@code void LLVMSetValueName2(LLVMValueRef Val, char const * Name, size_t NameLen)} */
    public static void LLVMSetValueName2(@NativeType("LLVMValueRef") long Val, @NativeType("char const *") ByteBuffer Name) {
        $.SetValueName2(Val, memAddress(Name), (long)Name.remaining());
    }

    /** {@code void LLVMSetValueName2(LLVMValueRef Val, char const * Name, size_t NameLen)} */
    public static void LLVMSetValueName2(@NativeType("LLVMValueRef") long Val, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            $.SetValueName2(Val, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDumpValue ] ---

    /** {@code void LLVMDumpValue(LLVMValueRef Val)} */
    public static void LLVMDumpValue(@NativeType("LLVMValueRef") long Val) {
        $.DumpValue(Val);
    }

    // --- [ LLVMPrintValueToString ] ---

    /** {@code char * LLVMPrintValueToString(LLVMValueRef Val)} */
    public static @NativeType("char *") String LLVMPrintValueToString(@NativeType("LLVMValueRef") long Val) {
        var __result = $.PrintValueToString(Val);
        return memUTF8(__result);
    }

    // --- [ LLVMGetValueContext ] ---

    /** {@code LLVMContextRef LLVMGetValueContext(LLVMValueRef Val)} */
    public static @NativeType("LLVMContextRef") long LLVMGetValueContext(@NativeType("LLVMValueRef") long Val) {
        return $.GetValueContext(Val);
    }

    // --- [ LLVMPrintDbgRecordToString ] ---

    /** {@code char * LLVMPrintDbgRecordToString(LLVMDbgRecordRef Record)} */
    public static @Nullable @NativeType("char *") String LLVMPrintDbgRecordToString(@NativeType("LLVMDbgRecordRef") long Record) {
        var __result = $.PrintDbgRecordToString(Record);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMReplaceAllUsesWith ] ---

    /** {@code void LLVMReplaceAllUsesWith(LLVMValueRef OldVal, LLVMValueRef NewVal)} */
    public static void LLVMReplaceAllUsesWith(@NativeType("LLVMValueRef") long OldVal, @NativeType("LLVMValueRef") long NewVal) {
        $.ReplaceAllUsesWith(OldVal, NewVal);
    }

    // --- [ LLVMIsConstant ] ---

    /** {@code LLVMBool LLVMIsConstant(LLVMValueRef Val)} */
    public static @NativeType("LLVMBool") boolean LLVMIsConstant(@NativeType("LLVMValueRef") long Val) {
        return $.IsConstant(Val);
    }

    // --- [ LLVMIsUndef ] ---

    /** {@code LLVMBool LLVMIsUndef(LLVMValueRef Val)} */
    public static @NativeType("LLVMBool") boolean LLVMIsUndef(@NativeType("LLVMValueRef") long Val) {
        return $.IsUndef(Val);
    }

    // --- [ LLVMIsPoison ] ---

    /** {@code LLVMBool LLVMIsPoison(LLVMValueRef Val)} */
    public static @NativeType("LLVMBool") boolean LLVMIsPoison(@NativeType("LLVMValueRef") long Val) {
        return $.IsPoison(Val);
    }

    // --- [ LLVMIsAArgument ] ---

    /** {@code LLVMValueRef LLVMIsAArgument(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAArgument(@NativeType("LLVMValueRef") long Val) {
        return $.IsAArgument(Val);
    }

    // --- [ LLVMIsABasicBlock ] ---

    /** {@code LLVMValueRef LLVMIsABasicBlock(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsABasicBlock(@NativeType("LLVMValueRef") long Val) {
        return $.IsABasicBlock(Val);
    }

    // --- [ LLVMIsAInlineAsm ] ---

    /** {@code LLVMValueRef LLVMIsAInlineAsm(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAInlineAsm(@NativeType("LLVMValueRef") long Val) {
        return $.IsAInlineAsm(Val);
    }

    // --- [ LLVMIsAUser ] ---

    /** {@code LLVMValueRef LLVMIsAUser(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAUser(@NativeType("LLVMValueRef") long Val) {
        return $.IsAUser(Val);
    }

    // --- [ LLVMIsAConstant ] ---

    /** {@code LLVMValueRef LLVMIsAConstant(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstant(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstant(Val);
    }

    // --- [ LLVMIsABlockAddress ] ---

    /** {@code LLVMValueRef LLVMIsABlockAddress(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsABlockAddress(@NativeType("LLVMValueRef") long Val) {
        return $.IsABlockAddress(Val);
    }

    // --- [ LLVMIsAConstantAggregateZero ] ---

    /** {@code LLVMValueRef LLVMIsAConstantAggregateZero(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantAggregateZero(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantAggregateZero(Val);
    }

    // --- [ LLVMIsAConstantArray ] ---

    /** {@code LLVMValueRef LLVMIsAConstantArray(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantArray(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantArray(Val);
    }

    // --- [ LLVMIsAConstantDataSequential ] ---

    /** {@code LLVMValueRef LLVMIsAConstantDataSequential(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantDataSequential(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantDataSequential(Val);
    }

    // --- [ LLVMIsAConstantDataArray ] ---

    /** {@code LLVMValueRef LLVMIsAConstantDataArray(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantDataArray(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantDataArray(Val);
    }

    // --- [ LLVMIsAConstantDataVector ] ---

    /** {@code LLVMValueRef LLVMIsAConstantDataVector(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantDataVector(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantDataVector(Val);
    }

    // --- [ LLVMIsAConstantExpr ] ---

    /** {@code LLVMValueRef LLVMIsAConstantExpr(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantExpr(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantExpr(Val);
    }

    // --- [ LLVMIsAConstantFP ] ---

    /** {@code LLVMValueRef LLVMIsAConstantFP(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantFP(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantFP(Val);
    }

    // --- [ LLVMIsAConstantInt ] ---

    /** {@code LLVMValueRef LLVMIsAConstantInt(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantInt(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantInt(Val);
    }

    // --- [ LLVMIsAConstantPointerNull ] ---

    /** {@code LLVMValueRef LLVMIsAConstantPointerNull(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantPointerNull(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantPointerNull(Val);
    }

    // --- [ LLVMIsAConstantStruct ] ---

    /** {@code LLVMValueRef LLVMIsAConstantStruct(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantStruct(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantStruct(Val);
    }

    // --- [ LLVMIsAConstantTokenNone ] ---

    /** {@code LLVMValueRef LLVMIsAConstantTokenNone(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantTokenNone(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantTokenNone(Val);
    }

    // --- [ LLVMIsAConstantVector ] ---

    /** {@code LLVMValueRef LLVMIsAConstantVector(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantVector(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantVector(Val);
    }

    // --- [ LLVMIsAConstantPtrAuth ] ---

    /** {@code LLVMValueRef LLVMIsAConstantPtrAuth(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAConstantPtrAuth(@NativeType("LLVMValueRef") long Val) {
        return $.IsAConstantPtrAuth(Val);
    }

    // --- [ LLVMIsAGlobalValue ] ---

    /** {@code LLVMValueRef LLVMIsAGlobalValue(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAGlobalValue(@NativeType("LLVMValueRef") long Val) {
        return $.IsAGlobalValue(Val);
    }

    // --- [ LLVMIsAGlobalAlias ] ---

    /** {@code LLVMValueRef LLVMIsAGlobalAlias(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAGlobalAlias(@NativeType("LLVMValueRef") long Val) {
        return $.IsAGlobalAlias(Val);
    }

    // --- [ LLVMIsAGlobalObject ] ---

    /** {@code LLVMValueRef LLVMIsAGlobalObject(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAGlobalObject(@NativeType("LLVMValueRef") long Val) {
        return $.IsAGlobalObject(Val);
    }

    // --- [ LLVMIsAFunction ] ---

    /** {@code LLVMValueRef LLVMIsAFunction(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAFunction(@NativeType("LLVMValueRef") long Val) {
        return $.IsAFunction(Val);
    }

    // --- [ LLVMIsAGlobalVariable ] ---

    /** {@code LLVMValueRef LLVMIsAGlobalVariable(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAGlobalVariable(@NativeType("LLVMValueRef") long Val) {
        return $.IsAGlobalVariable(Val);
    }

    // --- [ LLVMIsAGlobalIFunc ] ---

    /** {@code LLVMValueRef LLVMIsAGlobalIFunc(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAGlobalIFunc(@NativeType("LLVMValueRef") long Val) {
        return $.IsAGlobalIFunc(Val);
    }

    // --- [ LLVMIsAUndefValue ] ---

    /** {@code LLVMValueRef LLVMIsAUndefValue(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAUndefValue(@NativeType("LLVMValueRef") long Val) {
        return $.IsAUndefValue(Val);
    }

    // --- [ LLVMIsAPoisonValue ] ---

    /** {@code LLVMValueRef LLVMIsAPoisonValue(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAPoisonValue(@NativeType("LLVMValueRef") long Val) {
        return $.IsAPoisonValue(Val);
    }

    // --- [ LLVMIsAInstruction ] ---

    /** {@code LLVMValueRef LLVMIsAInstruction(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAInstruction(@NativeType("LLVMValueRef") long Val) {
        return $.IsAInstruction(Val);
    }

    // --- [ LLVMIsAUnaryOperator ] ---

    /** {@code LLVMValueRef LLVMIsAUnaryOperator(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAUnaryOperator(@NativeType("LLVMValueRef") long Val) {
        return $.IsAUnaryOperator(Val);
    }

    // --- [ LLVMIsABinaryOperator ] ---

    /** {@code LLVMValueRef LLVMIsABinaryOperator(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsABinaryOperator(@NativeType("LLVMValueRef") long Val) {
        return $.IsABinaryOperator(Val);
    }

    // --- [ LLVMIsACallInst ] ---

    /** {@code LLVMValueRef LLVMIsACallInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsACallInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsACallInst(Val);
    }

    // --- [ LLVMIsAIntrinsicInst ] ---

    /** {@code LLVMValueRef LLVMIsAIntrinsicInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAIntrinsicInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAIntrinsicInst(Val);
    }

    // --- [ LLVMIsADbgInfoIntrinsic ] ---

    /** {@code LLVMValueRef LLVMIsADbgInfoIntrinsic(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsADbgInfoIntrinsic(@NativeType("LLVMValueRef") long Val) {
        return $.IsADbgInfoIntrinsic(Val);
    }

    // --- [ LLVMIsADbgVariableIntrinsic ] ---

    /** {@code LLVMValueRef LLVMIsADbgVariableIntrinsic(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsADbgVariableIntrinsic(@NativeType("LLVMValueRef") long Val) {
        return $.IsADbgVariableIntrinsic(Val);
    }

    // --- [ LLVMIsADbgDeclareInst ] ---

    /** {@code LLVMValueRef LLVMIsADbgDeclareInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsADbgDeclareInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsADbgDeclareInst(Val);
    }

    // --- [ LLVMIsADbgLabelInst ] ---

    /** {@code LLVMValueRef LLVMIsADbgLabelInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsADbgLabelInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsADbgLabelInst(Val);
    }

    // --- [ LLVMIsAMemIntrinsic ] ---

    /** {@code LLVMValueRef LLVMIsAMemIntrinsic(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAMemIntrinsic(@NativeType("LLVMValueRef") long Val) {
        return $.IsAMemIntrinsic(Val);
    }

    // --- [ LLVMIsAMemCpyInst ] ---

    /** {@code LLVMValueRef LLVMIsAMemCpyInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAMemCpyInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAMemCpyInst(Val);
    }

    // --- [ LLVMIsAMemMoveInst ] ---

    /** {@code LLVMValueRef LLVMIsAMemMoveInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAMemMoveInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAMemMoveInst(Val);
    }

    // --- [ LLVMIsAMemSetInst ] ---

    /** {@code LLVMValueRef LLVMIsAMemSetInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAMemSetInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAMemSetInst(Val);
    }

    // --- [ LLVMIsACmpInst ] ---

    /** {@code LLVMValueRef LLVMIsACmpInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsACmpInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsACmpInst(Val);
    }

    // --- [ LLVMIsAFCmpInst ] ---

    /** {@code LLVMValueRef LLVMIsAFCmpInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAFCmpInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAFCmpInst(Val);
    }

    // --- [ LLVMIsAICmpInst ] ---

    /** {@code LLVMValueRef LLVMIsAICmpInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAICmpInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAICmpInst(Val);
    }

    // --- [ LLVMIsAExtractElementInst ] ---

    /** {@code LLVMValueRef LLVMIsAExtractElementInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAExtractElementInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAExtractElementInst(Val);
    }

    // --- [ LLVMIsAGetElementPtrInst ] ---

    /** {@code LLVMValueRef LLVMIsAGetElementPtrInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAGetElementPtrInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAGetElementPtrInst(Val);
    }

    // --- [ LLVMIsAInsertElementInst ] ---

    /** {@code LLVMValueRef LLVMIsAInsertElementInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAInsertElementInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAInsertElementInst(Val);
    }

    // --- [ LLVMIsAInsertValueInst ] ---

    /** {@code LLVMValueRef LLVMIsAInsertValueInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAInsertValueInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAInsertValueInst(Val);
    }

    // --- [ LLVMIsALandingPadInst ] ---

    /** {@code LLVMValueRef LLVMIsALandingPadInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsALandingPadInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsALandingPadInst(Val);
    }

    // --- [ LLVMIsAPHINode ] ---

    /** {@code LLVMValueRef LLVMIsAPHINode(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAPHINode(@NativeType("LLVMValueRef") long Val) {
        return $.IsAPHINode(Val);
    }

    // --- [ LLVMIsASelectInst ] ---

    /** {@code LLVMValueRef LLVMIsASelectInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsASelectInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsASelectInst(Val);
    }

    // --- [ LLVMIsAShuffleVectorInst ] ---

    /** {@code LLVMValueRef LLVMIsAShuffleVectorInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAShuffleVectorInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAShuffleVectorInst(Val);
    }

    // --- [ LLVMIsAStoreInst ] ---

    /** {@code LLVMValueRef LLVMIsAStoreInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAStoreInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAStoreInst(Val);
    }

    // --- [ LLVMIsABranchInst ] ---

    /** {@code LLVMValueRef LLVMIsABranchInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsABranchInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsABranchInst(Val);
    }

    // --- [ LLVMIsAIndirectBrInst ] ---

    /** {@code LLVMValueRef LLVMIsAIndirectBrInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAIndirectBrInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAIndirectBrInst(Val);
    }

    // --- [ LLVMIsAInvokeInst ] ---

    /** {@code LLVMValueRef LLVMIsAInvokeInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAInvokeInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAInvokeInst(Val);
    }

    // --- [ LLVMIsAReturnInst ] ---

    /** {@code LLVMValueRef LLVMIsAReturnInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAReturnInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAReturnInst(Val);
    }

    // --- [ LLVMIsASwitchInst ] ---

    /** {@code LLVMValueRef LLVMIsASwitchInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsASwitchInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsASwitchInst(Val);
    }

    // --- [ LLVMIsAUnreachableInst ] ---

    /** {@code LLVMValueRef LLVMIsAUnreachableInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAUnreachableInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAUnreachableInst(Val);
    }

    // --- [ LLVMIsAResumeInst ] ---

    /** {@code LLVMValueRef LLVMIsAResumeInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAResumeInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAResumeInst(Val);
    }

    // --- [ LLVMIsACleanupReturnInst ] ---

    /** {@code LLVMValueRef LLVMIsACleanupReturnInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsACleanupReturnInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsACleanupReturnInst(Val);
    }

    // --- [ LLVMIsACatchReturnInst ] ---

    /** {@code LLVMValueRef LLVMIsACatchReturnInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsACatchReturnInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsACatchReturnInst(Val);
    }

    // --- [ LLVMIsACatchSwitchInst ] ---

    /** {@code LLVMValueRef LLVMIsACatchSwitchInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsACatchSwitchInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsACatchSwitchInst(Val);
    }

    // --- [ LLVMIsACallBrInst ] ---

    /** {@code LLVMValueRef LLVMIsACallBrInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsACallBrInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsACallBrInst(Val);
    }

    // --- [ LLVMIsAFuncletPadInst ] ---

    /** {@code LLVMValueRef LLVMIsAFuncletPadInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAFuncletPadInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAFuncletPadInst(Val);
    }

    // --- [ LLVMIsACatchPadInst ] ---

    /** {@code LLVMValueRef LLVMIsACatchPadInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsACatchPadInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsACatchPadInst(Val);
    }

    // --- [ LLVMIsACleanupPadInst ] ---

    /** {@code LLVMValueRef LLVMIsACleanupPadInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsACleanupPadInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsACleanupPadInst(Val);
    }

    // --- [ LLVMIsAUnaryInstruction ] ---

    /** {@code LLVMValueRef LLVMIsAUnaryInstruction(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAUnaryInstruction(@NativeType("LLVMValueRef") long Val) {
        return $.IsAUnaryInstruction(Val);
    }

    // --- [ LLVMIsAAllocaInst ] ---

    /** {@code LLVMValueRef LLVMIsAAllocaInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAAllocaInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAAllocaInst(Val);
    }

    // --- [ LLVMIsACastInst ] ---

    /** {@code LLVMValueRef LLVMIsACastInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsACastInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsACastInst(Val);
    }

    // --- [ LLVMIsAAddrSpaceCastInst ] ---

    /** {@code LLVMValueRef LLVMIsAAddrSpaceCastInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAAddrSpaceCastInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAAddrSpaceCastInst(Val);
    }

    // --- [ LLVMIsABitCastInst ] ---

    /** {@code LLVMValueRef LLVMIsABitCastInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsABitCastInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsABitCastInst(Val);
    }

    // --- [ LLVMIsAFPExtInst ] ---

    /** {@code LLVMValueRef LLVMIsAFPExtInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAFPExtInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAFPExtInst(Val);
    }

    // --- [ LLVMIsAFPToSIInst ] ---

    /** {@code LLVMValueRef LLVMIsAFPToSIInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAFPToSIInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAFPToSIInst(Val);
    }

    // --- [ LLVMIsAFPToUIInst ] ---

    /** {@code LLVMValueRef LLVMIsAFPToUIInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAFPToUIInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAFPToUIInst(Val);
    }

    // --- [ LLVMIsAFPTruncInst ] ---

    /** {@code LLVMValueRef LLVMIsAFPTruncInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAFPTruncInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAFPTruncInst(Val);
    }

    // --- [ LLVMIsAIntToPtrInst ] ---

    /** {@code LLVMValueRef LLVMIsAIntToPtrInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAIntToPtrInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAIntToPtrInst(Val);
    }

    // --- [ LLVMIsAPtrToIntInst ] ---

    /** {@code LLVMValueRef LLVMIsAPtrToIntInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAPtrToIntInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAPtrToIntInst(Val);
    }

    // --- [ LLVMIsASExtInst ] ---

    /** {@code LLVMValueRef LLVMIsASExtInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsASExtInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsASExtInst(Val);
    }

    // --- [ LLVMIsASIToFPInst ] ---

    /** {@code LLVMValueRef LLVMIsASIToFPInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsASIToFPInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsASIToFPInst(Val);
    }

    // --- [ LLVMIsATruncInst ] ---

    /** {@code LLVMValueRef LLVMIsATruncInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsATruncInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsATruncInst(Val);
    }

    // --- [ LLVMIsAUIToFPInst ] ---

    /** {@code LLVMValueRef LLVMIsAUIToFPInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAUIToFPInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAUIToFPInst(Val);
    }

    // --- [ LLVMIsAZExtInst ] ---

    /** {@code LLVMValueRef LLVMIsAZExtInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAZExtInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAZExtInst(Val);
    }

    // --- [ LLVMIsAExtractValueInst ] ---

    /** {@code LLVMValueRef LLVMIsAExtractValueInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAExtractValueInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAExtractValueInst(Val);
    }

    // --- [ LLVMIsALoadInst ] ---

    /** {@code LLVMValueRef LLVMIsALoadInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsALoadInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsALoadInst(Val);
    }

    // --- [ LLVMIsAVAArgInst ] ---

    /** {@code LLVMValueRef LLVMIsAVAArgInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAVAArgInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAVAArgInst(Val);
    }

    // --- [ LLVMIsAFreezeInst ] ---

    /** {@code LLVMValueRef LLVMIsAFreezeInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAFreezeInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAFreezeInst(Val);
    }

    // --- [ LLVMIsAAtomicCmpXchgInst ] ---

    /** {@code LLVMValueRef LLVMIsAAtomicCmpXchgInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAAtomicCmpXchgInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAAtomicCmpXchgInst(Val);
    }

    // --- [ LLVMIsAAtomicRMWInst ] ---

    /** {@code LLVMValueRef LLVMIsAAtomicRMWInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAAtomicRMWInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAAtomicRMWInst(Val);
    }

    // --- [ LLVMIsAFenceInst ] ---

    /** {@code LLVMValueRef LLVMIsAFenceInst(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAFenceInst(@NativeType("LLVMValueRef") long Val) {
        return $.IsAFenceInst(Val);
    }

    // --- [ LLVMIsAMDNode ] ---

    /** {@code LLVMValueRef LLVMIsAMDNode(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAMDNode(@NativeType("LLVMValueRef") long Val) {
        return $.IsAMDNode(Val);
    }

    // --- [ LLVMIsAValueAsMetadata ] ---

    /** {@code LLVMValueRef LLVMIsAValueAsMetadata(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAValueAsMetadata(@NativeType("LLVMValueRef") long Val) {
        return $.IsAValueAsMetadata(Val);
    }

    // --- [ LLVMIsAMDString ] ---

    /** {@code LLVMValueRef LLVMIsAMDString(LLVMValueRef Val)} */
    public static @NativeType("LLVMValueRef") long LLVMIsAMDString(@NativeType("LLVMValueRef") long Val) {
        return $.IsAMDString(Val);
    }

    // --- [ LLVMGetValueName ] ---

    /** {@code char const * LLVMGetValueName(LLVMValueRef Val)} */
    public static @NativeType("char const *") String LLVMGetValueName(@NativeType("LLVMValueRef") long Val) {
        var __result = $.GetValueName(Val);
        return memUTF8(__result);
    }

    // --- [ LLVMSetValueName ] ---

    /** {@code void LLVMSetValueName(LLVMValueRef Val, char const * Name)} */
    public static void LLVMSetValueName(@NativeType("LLVMValueRef") long Val, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        $.SetValueName(Val, memAddress(Name));
    }

    /** {@code void LLVMSetValueName(LLVMValueRef Val, char const * Name)} */
    public static void LLVMSetValueName(@NativeType("LLVMValueRef") long Val, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            $.SetValueName(Val, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetFirstUse ] ---

    /** {@code LLVMUseRef LLVMGetFirstUse(LLVMValueRef Val)} */
    public static @NativeType("LLVMUseRef") long LLVMGetFirstUse(@NativeType("LLVMValueRef") long Val) {
        return $.GetFirstUse(Val);
    }

    // --- [ LLVMGetNextUse ] ---

    /** {@code LLVMUseRef LLVMGetNextUse(LLVMUseRef U)} */
    public static @NativeType("LLVMUseRef") long LLVMGetNextUse(@NativeType("LLVMUseRef") long U) {
        return $.GetNextUse(U);
    }

    // --- [ LLVMGetUser ] ---

    /** {@code LLVMValueRef LLVMGetUser(LLVMUseRef U)} */
    public static @NativeType("LLVMValueRef") long LLVMGetUser(@NativeType("LLVMUseRef") long U) {
        return $.GetUser(U);
    }

    // --- [ LLVMGetUsedValue ] ---

    /** {@code LLVMValueRef LLVMGetUsedValue(LLVMUseRef U)} */
    public static @NativeType("LLVMValueRef") long LLVMGetUsedValue(@NativeType("LLVMUseRef") long U) {
        return $.GetUsedValue(U);
    }

    // --- [ LLVMGetOperand ] ---

    /** {@code LLVMValueRef LLVMGetOperand(LLVMValueRef Val, unsigned int Index)} */
    public static @NativeType("LLVMValueRef") long LLVMGetOperand(@NativeType("LLVMValueRef") long Val, @NativeType("unsigned int") int Index) {
        return $.GetOperand(Val, Index);
    }

    // --- [ LLVMGetOperandUse ] ---

    /** {@code LLVMUseRef LLVMGetOperandUse(LLVMValueRef Val, unsigned int Index)} */
    public static @NativeType("LLVMUseRef") long LLVMGetOperandUse(@NativeType("LLVMValueRef") long Val, @NativeType("unsigned int") int Index) {
        return $.GetOperandUse(Val, Index);
    }

    // --- [ LLVMSetOperand ] ---

    /** {@code void LLVMSetOperand(LLVMValueRef User, unsigned int Index, LLVMValueRef Val)} */
    public static void LLVMSetOperand(@NativeType("LLVMValueRef") long User, @NativeType("unsigned int") int Index, @NativeType("LLVMValueRef") long Val) {
        $.SetOperand(User, Index, Val);
    }

    // --- [ LLVMGetNumOperands ] ---

    /** {@code int LLVMGetNumOperands(LLVMValueRef Val)} */
    public static int LLVMGetNumOperands(@NativeType("LLVMValueRef") long Val) {
        return $.GetNumOperands(Val);
    }

    // --- [ LLVMConstNull ] ---

    /** {@code LLVMValueRef LLVMConstNull(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNull(@NativeType("LLVMTypeRef") long Ty) {
        return $.ConstNull(Ty);
    }

    // --- [ LLVMConstAllOnes ] ---

    /** {@code LLVMValueRef LLVMConstAllOnes(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMValueRef") long LLVMConstAllOnes(@NativeType("LLVMTypeRef") long Ty) {
        return $.ConstAllOnes(Ty);
    }

    // --- [ LLVMGetUndef ] ---

    /** {@code LLVMValueRef LLVMGetUndef(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMValueRef") long LLVMGetUndef(@NativeType("LLVMTypeRef") long Ty) {
        return $.GetUndef(Ty);
    }

    // --- [ LLVMGetPoison ] ---

    /** {@code LLVMValueRef LLVMGetPoison(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPoison(@NativeType("LLVMTypeRef") long Ty) {
        return $.GetPoison(Ty);
    }

    // --- [ LLVMIsNull ] ---

    /** {@code LLVMBool LLVMIsNull(LLVMValueRef Val)} */
    public static @NativeType("LLVMBool") boolean LLVMIsNull(@NativeType("LLVMValueRef") long Val) {
        return $.IsNull(Val);
    }

    // --- [ LLVMConstPointerNull ] ---

    /** {@code LLVMValueRef LLVMConstPointerNull(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMValueRef") long LLVMConstPointerNull(@NativeType("LLVMTypeRef") long Ty) {
        return $.ConstPointerNull(Ty);
    }

    // --- [ LLVMConstInt ] ---

    /** {@code LLVMValueRef LLVMConstInt(LLVMTypeRef IntTy, unsigned long long N, LLVMBool SignExtend)} */
    public static @NativeType("LLVMValueRef") long LLVMConstInt(@NativeType("LLVMTypeRef") long IntTy, @NativeType("unsigned long long") long N, @NativeType("LLVMBool") boolean SignExtend) {
        return $.ConstInt(IntTy, N, SignExtend);
    }

    // --- [ LLVMConstIntOfArbitraryPrecision ] ---

    /** {@code LLVMValueRef LLVMConstIntOfArbitraryPrecision(LLVMTypeRef IntTy, unsigned int NumWords, uint64_t const * Words)} */
    public static @NativeType("LLVMValueRef") long LLVMConstIntOfArbitraryPrecision(@NativeType("LLVMTypeRef") long IntTy, @NativeType("uint64_t const *") LongBuffer Words) {
        return $.ConstIntOfArbitraryPrecision(IntTy, Words.remaining(), memAddress(Words));
    }

    // --- [ LLVMConstIntOfString ] ---

    /** {@code LLVMValueRef LLVMConstIntOfString(LLVMTypeRef IntTy, char const * Text, uint8_t Radix)} */
    public static @NativeType("LLVMValueRef") long LLVMConstIntOfString(@NativeType("LLVMTypeRef") long IntTy, @NativeType("char const *") ByteBuffer Text, @NativeType("uint8_t") byte Radix) {
        if (CHECKS) {
            checkNT1(Text);
        }
        return $.ConstIntOfString(IntTy, memAddress(Text), Radix);
    }

    /** {@code LLVMValueRef LLVMConstIntOfString(LLVMTypeRef IntTy, char const * Text, uint8_t Radix)} */
    public static @NativeType("LLVMValueRef") long LLVMConstIntOfString(@NativeType("LLVMTypeRef") long IntTy, @NativeType("char const *") CharSequence Text, @NativeType("uint8_t") byte Radix) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Text, true);
            var TextEncoded = stack.getPointerAddress();
            return $.ConstIntOfString(IntTy, TextEncoded, Radix);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMConstIntOfStringAndSize ] ---

    /** {@code LLVMValueRef LLVMConstIntOfStringAndSize(LLVMTypeRef IntTy, char const * Text, unsigned int SLen, uint8_t Radix)} */
    public static @NativeType("LLVMValueRef") long LLVMConstIntOfStringAndSize(@NativeType("LLVMTypeRef") long IntTy, @NativeType("char const *") ByteBuffer Text, @NativeType("uint8_t") byte Radix) {
        return $.ConstIntOfStringAndSize(IntTy, memAddress(Text), Text.remaining(), Radix);
    }

    /** {@code LLVMValueRef LLVMConstIntOfStringAndSize(LLVMTypeRef IntTy, char const * Text, unsigned int SLen, uint8_t Radix)} */
    public static @NativeType("LLVMValueRef") long LLVMConstIntOfStringAndSize(@NativeType("LLVMTypeRef") long IntTy, @NativeType("char const *") CharSequence Text, @NativeType("uint8_t") byte Radix) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var TextEncodedLength = stack.nUTF8(Text, false);
            var TextEncoded = stack.getPointerAddress();
            return $.ConstIntOfStringAndSize(IntTy, TextEncoded, TextEncodedLength, Radix);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMConstReal ] ---

    /** {@code LLVMValueRef LLVMConstReal(LLVMTypeRef RealTy, double N)} */
    public static @NativeType("LLVMValueRef") long LLVMConstReal(@NativeType("LLVMTypeRef") long RealTy, double N) {
        return $.ConstReal(RealTy, N);
    }

    // --- [ LLVMConstRealOfString ] ---

    /** {@code LLVMValueRef LLVMConstRealOfString(LLVMTypeRef RealTy, char const * Text)} */
    public static @NativeType("LLVMValueRef") long LLVMConstRealOfString(@NativeType("LLVMTypeRef") long RealTy, @NativeType("char const *") ByteBuffer Text) {
        if (CHECKS) {
            checkNT1(Text);
        }
        return $.ConstRealOfString(RealTy, memAddress(Text));
    }

    /** {@code LLVMValueRef LLVMConstRealOfString(LLVMTypeRef RealTy, char const * Text)} */
    public static @NativeType("LLVMValueRef") long LLVMConstRealOfString(@NativeType("LLVMTypeRef") long RealTy, @NativeType("char const *") CharSequence Text) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Text, true);
            var TextEncoded = stack.getPointerAddress();
            return $.ConstRealOfString(RealTy, TextEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMConstRealOfStringAndSize ] ---

    /** {@code LLVMValueRef LLVMConstRealOfStringAndSize(LLVMTypeRef RealTy, char const * Text, unsigned int SLen)} */
    public static @NativeType("LLVMValueRef") long LLVMConstRealOfStringAndSize(@NativeType("LLVMTypeRef") long RealTy, @NativeType("char const *") ByteBuffer Text) {
        return $.ConstRealOfStringAndSize(RealTy, memAddress(Text), Text.remaining());
    }

    /** {@code LLVMValueRef LLVMConstRealOfStringAndSize(LLVMTypeRef RealTy, char const * Text, unsigned int SLen)} */
    public static @NativeType("LLVMValueRef") long LLVMConstRealOfStringAndSize(@NativeType("LLVMTypeRef") long RealTy, @NativeType("char const *") CharSequence Text) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var TextEncodedLength = stack.nUTF8(Text, false);
            var TextEncoded = stack.getPointerAddress();
            return $.ConstRealOfStringAndSize(RealTy, TextEncoded, TextEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMConstFPFromBits ] ---

    /** {@code LLVMValueRef LLVMConstFPFromBits(LLVMTypeRef Ty, uint64_t const * N)} */
    public static @NativeType("LLVMValueRef") long LLVMConstFPFromBits(@NativeType("LLVMTypeRef") long Ty, @NativeType("uint64_t const *") LongBuffer N) {
        return $.ConstFPFromBits(Ty, memAddress(N));
    }

    // --- [ LLVMConstIntGetZExtValue ] ---

    /** {@code unsigned long long LLVMConstIntGetZExtValue(LLVMValueRef ConstantVal)} */
    public static @NativeType("unsigned long long") long LLVMConstIntGetZExtValue(@NativeType("LLVMValueRef") long ConstantVal) {
        return $.ConstIntGetZExtValue(ConstantVal);
    }

    // --- [ LLVMConstIntGetSExtValue ] ---

    /** {@code long long LLVMConstIntGetSExtValue(LLVMValueRef ConstantVal)} */
    public static @NativeType("long long") long LLVMConstIntGetSExtValue(@NativeType("LLVMValueRef") long ConstantVal) {
        return $.ConstIntGetSExtValue(ConstantVal);
    }

    // --- [ LLVMConstRealGetDouble ] ---

    /** {@code double LLVMConstRealGetDouble(LLVMValueRef ConstantVal, LLVMBool * losesInfo)} */
    public static double LLVMConstRealGetDouble(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMBool *") IntBuffer losesInfo) {
        if (CHECKS) {
            check(losesInfo, 1);
        }
        return $.ConstRealGetDouble(ConstantVal, memAddress(losesInfo));
    }

    // --- [ LLVMConstStringInContext ] ---

    /** {@code LLVMValueRef LLVMConstStringInContext(LLVMContextRef C, char const * Str, unsigned int Length, LLVMBool DontNullTerminate)} */
    public static @NativeType("LLVMValueRef") long LLVMConstStringInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Str, @NativeType("LLVMBool") boolean DontNullTerminate) {
        return $.ConstStringInContext(C, memAddress(Str), Str.remaining(), DontNullTerminate);
    }

    /** {@code LLVMValueRef LLVMConstStringInContext(LLVMContextRef C, char const * Str, unsigned int Length, LLVMBool DontNullTerminate)} */
    public static @NativeType("LLVMValueRef") long LLVMConstStringInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Str, @NativeType("LLVMBool") boolean DontNullTerminate) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var StrEncodedLength = stack.nUTF8(Str, false);
            var StrEncoded = stack.getPointerAddress();
            return $.ConstStringInContext(C, StrEncoded, StrEncodedLength, DontNullTerminate);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMConstStringInContext2 ] ---

    /** {@code LLVMValueRef LLVMConstStringInContext2(LLVMContextRef C, char const * Str, unsigned int Length, LLVMBool DontNullTerminate)} */
    public static @NativeType("LLVMValueRef") long LLVMConstStringInContext2(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Str, @NativeType("LLVMBool") boolean DontNullTerminate) {
        return $.ConstStringInContext2(C, memAddress(Str), Str.remaining(), DontNullTerminate);
    }

    /** {@code LLVMValueRef LLVMConstStringInContext2(LLVMContextRef C, char const * Str, unsigned int Length, LLVMBool DontNullTerminate)} */
    public static @NativeType("LLVMValueRef") long LLVMConstStringInContext2(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Str, @NativeType("LLVMBool") boolean DontNullTerminate) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var StrEncodedLength = stack.nUTF8(Str, false);
            var StrEncoded = stack.getPointerAddress();
            return $.ConstStringInContext2(C, StrEncoded, StrEncodedLength, DontNullTerminate);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMConstString ] ---

    /** {@code LLVMValueRef LLVMConstString(char const * Str, unsigned int Length, LLVMBool DontNullTerminate)} */
    public static @NativeType("LLVMValueRef") long LLVMConstString(@NativeType("char const *") ByteBuffer Str, @NativeType("LLVMBool") boolean DontNullTerminate) {
        return $.ConstString(memAddress(Str), Str.remaining(), DontNullTerminate);
    }

    /** {@code LLVMValueRef LLVMConstString(char const * Str, unsigned int Length, LLVMBool DontNullTerminate)} */
    public static @NativeType("LLVMValueRef") long LLVMConstString(@NativeType("char const *") CharSequence Str, @NativeType("LLVMBool") boolean DontNullTerminate) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var StrEncodedLength = stack.nUTF8(Str, false);
            var StrEncoded = stack.getPointerAddress();
            return $.ConstString(StrEncoded, StrEncodedLength, DontNullTerminate);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMIsConstantString ] ---

    /** {@code LLVMBool LLVMIsConstantString(LLVMValueRef c)} */
    public static @NativeType("LLVMBool") boolean LLVMIsConstantString(@NativeType("LLVMValueRef") long c) {
        return $.IsConstantString(c);
    }

    // --- [ LLVMGetAsString ] ---

    /** {@code char const * LLVMGetAsString(LLVMValueRef c, size_t * Length)} */
    public static @NativeType("char const *") String LLVMGetAsString(@NativeType("LLVMValueRef") long c) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Length = stack.callocPointer(1);
            var __result = $.GetAsString(c, memAddress(Length));
            return memUTF8(__result, (int)Length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetRawDataValues ] ---

    /** {@code char const * LLVMGetRawDataValues(LLVMValueRef c, size_t * SizeInBytes)} */
    public static @NativeType("char const *") ByteBuffer LLVMGetRawDataValues(@NativeType("LLVMValueRef") long c) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var SizeInBytes = stack.callocPointer(1);
        try {
            var __result = $.GetRawDataValues(c, memAddress(SizeInBytes));
            return memByteBuffer(__result, (int)SizeInBytes.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMConstStructInContext ] ---

    /** {@code LLVMValueRef LLVMConstStructInContext(LLVMContextRef C, LLVMValueRef * ConstantVals, unsigned int Count, LLVMBool Packed)} */
    public static @NativeType("LLVMValueRef") long LLVMConstStructInContext(@NativeType("LLVMContextRef") long C, @NativeType("LLVMValueRef *") PointerBuffer ConstantVals, @NativeType("LLVMBool") boolean Packed) {
        return $.ConstStructInContext(C, memAddress(ConstantVals), ConstantVals.remaining(), Packed);
    }

    // --- [ LLVMConstStruct ] ---

    /** {@code LLVMValueRef LLVMConstStruct(LLVMValueRef * ConstantVals, unsigned int Count, LLVMBool Packed)} */
    public static @NativeType("LLVMValueRef") long LLVMConstStruct(@NativeType("LLVMValueRef *") PointerBuffer ConstantVals, @NativeType("LLVMBool") boolean Packed) {
        return $.ConstStruct(memAddress(ConstantVals), ConstantVals.remaining(), Packed);
    }

    // --- [ LLVMConstArray ] ---

    /** {@code LLVMValueRef LLVMConstArray(LLVMTypeRef ElementTy, LLVMValueRef * ConstantVals, unsigned int Length)} */
    public static @NativeType("LLVMValueRef") long LLVMConstArray(@NativeType("LLVMTypeRef") long ElementTy, @NativeType("LLVMValueRef *") PointerBuffer ConstantVals) {
        return $.ConstArray(ElementTy, memAddress(ConstantVals), ConstantVals.remaining());
    }

    // --- [ LLVMConstArray2 ] ---

    /** {@code LLVMValueRef LLVMConstArray2(LLVMTypeRef ElementTy, LLVMValueRef * ConstantVals, uint64_t Length)} */
    public static @NativeType("LLVMValueRef") long LLVMConstArray2(@NativeType("LLVMTypeRef") long ElementTy, @NativeType("LLVMValueRef *") PointerBuffer ConstantVals) {
        return $.ConstArray2(ElementTy, memAddress(ConstantVals), (long)ConstantVals.remaining());
    }

    // --- [ LLVMConstDataArray ] ---

    /** {@code LLVMValueRef LLVMConstDataArray(LLVMTypeRef ElementTy, char const * Data, size_t SizeInBytes)} */
    public static @NativeType("LLVMValueRef") long LLVMConstDataArray(@NativeType("LLVMTypeRef") long ElementTy, @NativeType("char const *") ByteBuffer Data) {
        return $.ConstDataArray(ElementTy, memAddress(Data), (long)Data.remaining());
    }

    // --- [ LLVMConstNamedStruct ] ---

    /** {@code LLVMValueRef LLVMConstNamedStruct(LLVMTypeRef StructTy, LLVMValueRef * ConstantVals, unsigned int Count)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNamedStruct(@NativeType("LLVMTypeRef") long StructTy, @NativeType("LLVMValueRef *") PointerBuffer ConstantVals) {
        return $.ConstNamedStruct(StructTy, memAddress(ConstantVals), ConstantVals.remaining());
    }

    // --- [ LLVMGetAggregateElement ] ---

    /** {@code LLVMValueRef LLVMGetAggregateElement(LLVMValueRef C, unsigned Idx)} */
    public static @NativeType("LLVMValueRef") long LLVMGetAggregateElement(@NativeType("LLVMValueRef") long C, @NativeType("unsigned") int Idx) {
        return $.GetAggregateElement(C, Idx);
    }

    // --- [ LLVMGetElementAsConstant ] ---

    /** {@code LLVMValueRef LLVMGetElementAsConstant(LLVMValueRef C, unsigned int idx)} */
    public static @NativeType("LLVMValueRef") long LLVMGetElementAsConstant(@NativeType("LLVMValueRef") long C, @NativeType("unsigned int") int idx) {
        return $.GetElementAsConstant(C, idx);
    }

    // --- [ LLVMConstVector ] ---

    /** {@code LLVMValueRef LLVMConstVector(LLVMValueRef * ScalarConstantVals, unsigned int Size)} */
    public static @NativeType("LLVMValueRef") long LLVMConstVector(@NativeType("LLVMValueRef *") PointerBuffer ScalarConstantVals) {
        return $.ConstVector(memAddress(ScalarConstantVals), ScalarConstantVals.remaining());
    }

    // --- [ LLVMConstantPtrAuth ] ---

    /** {@code LLVMValueRef LLVMConstantPtrAuth(LLVMValueRef Ptr, LLVMValueRef Key, LLVMValueRef Disc, LLVMValueRef AddrDisc)} */
    public static @NativeType("LLVMValueRef") long LLVMConstantPtrAuth(@NativeType("LLVMValueRef") long Ptr, @NativeType("LLVMValueRef") long Key, @NativeType("LLVMValueRef") long Disc, @NativeType("LLVMValueRef") long AddrDisc) {
        return $.ConstantPtrAuth(Ptr, Key, Disc, AddrDisc);
    }

    // --- [ LLVMGetConstOpcode ] ---

    /** {@code LLVMOpcode LLVMGetConstOpcode(LLVMValueRef ConstantVal)} */
    public static @NativeType("LLVMOpcode") int LLVMGetConstOpcode(@NativeType("LLVMValueRef") long ConstantVal) {
        return $.GetConstOpcode(ConstantVal);
    }

    // --- [ LLVMAlignOf ] ---

    /** {@code LLVMValueRef LLVMAlignOf(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMValueRef") long LLVMAlignOf(@NativeType("LLVMTypeRef") long Ty) {
        return $.AlignOf(Ty);
    }

    // --- [ LLVMSizeOf ] ---

    /** {@code LLVMValueRef LLVMSizeOf(LLVMTypeRef Ty)} */
    public static @NativeType("LLVMValueRef") long LLVMSizeOf(@NativeType("LLVMTypeRef") long Ty) {
        return $.SizeOf(Ty);
    }

    // --- [ LLVMConstNeg ] ---

    /** {@code LLVMValueRef LLVMConstNeg(LLVMValueRef ConstantVal)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNeg(@NativeType("LLVMValueRef") long ConstantVal) {
        return $.ConstNeg(ConstantVal);
    }

    // --- [ LLVMConstNSWNeg ] ---

    /** {@code LLVMValueRef LLVMConstNSWNeg(LLVMValueRef ConstantVal)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNSWNeg(@NativeType("LLVMValueRef") long ConstantVal) {
        return $.ConstNSWNeg(ConstantVal);
    }

    // --- [ LLVMConstNUWNeg ] ---

    /** {@code LLVMValueRef LLVMConstNUWNeg(LLVMValueRef ConstantVal)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNUWNeg(@NativeType("LLVMValueRef") long ConstantVal) {
        return $.ConstNUWNeg(ConstantVal);
    }

    // --- [ LLVMConstFNeg ] ---

    /** {@code LLVMValueRef LLVMConstFNeg(LLVMValueRef ConstantVal)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFNeg(@NativeType("LLVMValueRef") long ConstantVal) {
        return $.ConstFNeg(ConstantVal);
    }

    // --- [ LLVMConstNot ] ---

    /** {@code LLVMValueRef LLVMConstNot(LLVMValueRef ConstantVal)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNot(@NativeType("LLVMValueRef") long ConstantVal) {
        return $.ConstNot(ConstantVal);
    }

    // --- [ LLVMConstAdd ] ---

    /** {@code LLVMValueRef LLVMConstAdd(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstAdd(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstAdd(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstNSWAdd ] ---

    /** {@code LLVMValueRef LLVMConstNSWAdd(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNSWAdd(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstNSWAdd(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstNUWAdd ] ---

    /** {@code LLVMValueRef LLVMConstNUWAdd(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNUWAdd(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstNUWAdd(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstFAdd ] ---

    /** {@code LLVMValueRef LLVMConstFAdd(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFAdd(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstFAdd(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstSub ] ---

    /** {@code LLVMValueRef LLVMConstSub(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstSub(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstSub(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstNSWSub ] ---

    /** {@code LLVMValueRef LLVMConstNSWSub(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNSWSub(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstNSWSub(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstNUWSub ] ---

    /** {@code LLVMValueRef LLVMConstNUWSub(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstNUWSub(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstNUWSub(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstFSub ] ---

    /** {@code LLVMValueRef LLVMConstFSub(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFSub(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstFSub(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstMul ] ---

    /** {@code LLVMValueRef LLVMConstMul(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstMul(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstMul(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstNSWMul ] ---

    /** {@code LLVMValueRef LLVMConstNSWMul(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstNSWMul(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstNSWMul(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstNUWMul ] ---

    /** {@code LLVMValueRef LLVMConstNUWMul(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstNUWMul(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstNUWMul(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstFMul ] ---

    /** {@code LLVMValueRef LLVMConstFMul(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFMul(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstFMul(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstUDiv ] ---

    /** {@code LLVMValueRef LLVMConstUDiv(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstUDiv(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstUDiv(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstExactUDiv ] ---

    /** {@code LLVMValueRef LLVMConstExactUDiv(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstExactUDiv(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstExactUDiv(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstSDiv ] ---

    /** {@code LLVMValueRef LLVMConstSDiv(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstSDiv(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstSDiv(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstExactSDiv ] ---

    /** {@code LLVMValueRef LLVMConstExactSDiv(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstExactSDiv(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstExactSDiv(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstFDiv ] ---

    /** {@code LLVMValueRef LLVMConstFDiv(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFDiv(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstFDiv(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstURem ] ---

    /** {@code LLVMValueRef LLVMConstURem(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstURem(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstURem(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstSRem ] ---

    /** {@code LLVMValueRef LLVMConstSRem(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstSRem(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstSRem(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstFRem ] ---

    /** {@code LLVMValueRef LLVMConstFRem(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFRem(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstFRem(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstAnd ] ---

    /** {@code LLVMValueRef LLVMConstAnd(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstAnd(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstAnd(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstOr ] ---

    /** {@code LLVMValueRef LLVMConstOr(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstOr(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstOr(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstXor ] ---

    /** {@code LLVMValueRef LLVMConstXor(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstXor(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstXor(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstICmp ] ---

    /** {@code LLVMValueRef LLVMConstICmp(LLVMIntPredicate Predicate, LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstICmp(@NativeType("LLVMIntPredicate") int Predicate, @NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstICmp(Predicate, LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstFCmp ] ---

    /** {@code LLVMValueRef LLVMConstFCmp(LLVMRealPredicate Predicate, LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFCmp(@NativeType("LLVMRealPredicate") int Predicate, @NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstFCmp(Predicate, LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstShl ] ---

    /** {@code LLVMValueRef LLVMConstShl(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstShl(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstShl(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstLShr ] ---

    /** {@code LLVMValueRef LLVMConstLShr(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstLShr(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstLShr(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstAShr ] ---

    /** {@code LLVMValueRef LLVMConstAShr(LLVMValueRef LHSConstant, LLVMValueRef RHSConstant)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstAShr(@NativeType("LLVMValueRef") long LHSConstant, @NativeType("LLVMValueRef") long RHSConstant) {
        return $.ConstAShr(LHSConstant, RHSConstant);
    }

    // --- [ LLVMConstGEP ] ---

    /** {@code LLVMValueRef LLVMConstGEP(LLVMValueRef ConstantVal, LLVMValueRef * ConstantIndices, unsigned int NumIndices)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstGEP(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMValueRef *") PointerBuffer ConstantIndices) {
        return $.ConstGEP(ConstantVal, memAddress(ConstantIndices), ConstantIndices.remaining());
    }

    // --- [ LLVMConstGEP2 ] ---

    /** {@code LLVMValueRef LLVMConstGEP2(LLVMTypeRef Ty, LLVMValueRef ConstantVal, LLVMValueRef * ConstantIndices, unsigned int NumIndices)} */
    public static @NativeType("LLVMValueRef") long LLVMConstGEP2(@NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMValueRef *") PointerBuffer ConstantIndices) {
        return $.ConstGEP2(Ty, ConstantVal, memAddress(ConstantIndices), ConstantIndices.remaining());
    }

    // --- [ LLVMConstInBoundsGEP ] ---

    /** {@code LLVMValueRef LLVMConstInBoundsGEP(LLVMValueRef ConstantVal, LLVMValueRef * ConstantIndices, unsigned int NumIndices)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstInBoundsGEP(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMValueRef *") PointerBuffer ConstantIndices) {
        return $.ConstInBoundsGEP(ConstantVal, memAddress(ConstantIndices), ConstantIndices.remaining());
    }

    // --- [ LLVMConstInBoundsGEP2 ] ---

    /** {@code LLVMValueRef LLVMConstInBoundsGEP2(LLVMTypeRef Ty, LLVMValueRef ConstantVal, LLVMValueRef * ConstantIndices, unsigned int NumIndices)} */
    public static @NativeType("LLVMValueRef") long LLVMConstInBoundsGEP2(@NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMValueRef *") PointerBuffer ConstantIndices) {
        return $.ConstInBoundsGEP2(Ty, ConstantVal, memAddress(ConstantIndices), ConstantIndices.remaining());
    }

    // --- [ LLVMConstGEPWithNoWrapFlags ] ---

    /** {@code LLVMValueRef LLVMConstGEPWithNoWrapFlags(LLVMTypeRef Ty, LLVMValueRef ConstantVal, LLVMValueRef * ConstantIndices, unsigned NumIndices, LLVMGEPNoWrapFlags NoWrapFlags)} */
    public static @NativeType("LLVMValueRef") long LLVMConstGEPWithNoWrapFlags(@NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMValueRef *") PointerBuffer ConstantIndices, @NativeType("LLVMGEPNoWrapFlags") int NoWrapFlags) {
        return $.ConstGEPWithNoWrapFlags(Ty, ConstantVal, memAddress(ConstantIndices), ConstantIndices.remaining(), NoWrapFlags);
    }

    // --- [ LLVMConstTrunc ] ---

    /** {@code LLVMValueRef LLVMConstTrunc(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    public static @NativeType("LLVMValueRef") long LLVMConstTrunc(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstTrunc(ConstantVal, ToType);
    }

    // --- [ LLVMConstSExt ] ---

    /** {@code LLVMValueRef LLVMConstSExt(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstSExt(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstSExt(ConstantVal, ToType);
    }

    // --- [ LLVMConstZExt ] ---

    /** {@code LLVMValueRef LLVMConstZExt(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstZExt(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstZExt(ConstantVal, ToType);
    }

    // --- [ LLVMConstFPTrunc ] ---

    /** {@code LLVMValueRef LLVMConstFPTrunc(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFPTrunc(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstFPTrunc(ConstantVal, ToType);
    }

    // --- [ LLVMConstFPExt ] ---

    /** {@code LLVMValueRef LLVMConstFPExt(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFPExt(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstFPExt(ConstantVal, ToType);
    }

    // --- [ LLVMConstUIToFP ] ---

    /** {@code LLVMValueRef LLVMConstUIToFP(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstUIToFP(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstUIToFP(ConstantVal, ToType);
    }

    // --- [ LLVMConstSIToFP ] ---

    /** {@code LLVMValueRef LLVMConstSIToFP(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstSIToFP(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstSIToFP(ConstantVal, ToType);
    }

    // --- [ LLVMConstFPToUI ] ---

    /** {@code LLVMValueRef LLVMConstFPToUI(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFPToUI(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstFPToUI(ConstantVal, ToType);
    }

    // --- [ LLVMConstFPToSI ] ---

    /** {@code LLVMValueRef LLVMConstFPToSI(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFPToSI(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstFPToSI(ConstantVal, ToType);
    }

    // --- [ LLVMConstPtrToInt ] ---

    /** {@code LLVMValueRef LLVMConstPtrToInt(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    public static @NativeType("LLVMValueRef") long LLVMConstPtrToInt(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstPtrToInt(ConstantVal, ToType);
    }

    // --- [ LLVMConstIntToPtr ] ---

    /** {@code LLVMValueRef LLVMConstIntToPtr(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    public static @NativeType("LLVMValueRef") long LLVMConstIntToPtr(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstIntToPtr(ConstantVal, ToType);
    }

    // --- [ LLVMConstBitCast ] ---

    /** {@code LLVMValueRef LLVMConstBitCast(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    public static @NativeType("LLVMValueRef") long LLVMConstBitCast(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstBitCast(ConstantVal, ToType);
    }

    // --- [ LLVMConstAddrSpaceCast ] ---

    /** {@code LLVMValueRef LLVMConstAddrSpaceCast(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    public static @NativeType("LLVMValueRef") long LLVMConstAddrSpaceCast(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstAddrSpaceCast(ConstantVal, ToType);
    }

    // --- [ LLVMConstZExtOrBitCast ] ---

    /** {@code LLVMValueRef LLVMConstZExtOrBitCast(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstZExtOrBitCast(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstZExtOrBitCast(ConstantVal, ToType);
    }

    // --- [ LLVMConstSExtOrBitCast ] ---

    /** {@code LLVMValueRef LLVMConstSExtOrBitCast(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstSExtOrBitCast(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstSExtOrBitCast(ConstantVal, ToType);
    }

    // --- [ LLVMConstTruncOrBitCast ] ---

    /** {@code LLVMValueRef LLVMConstTruncOrBitCast(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    public static @NativeType("LLVMValueRef") long LLVMConstTruncOrBitCast(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstTruncOrBitCast(ConstantVal, ToType);
    }

    // --- [ LLVMConstPointerCast ] ---

    /** {@code LLVMValueRef LLVMConstPointerCast(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    public static @NativeType("LLVMValueRef") long LLVMConstPointerCast(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstPointerCast(ConstantVal, ToType);
    }

    // --- [ LLVMConstIntCast ] ---

    /** {@code LLVMValueRef LLVMConstIntCast(LLVMValueRef ConstantVal, LLVMTypeRef ToType, LLVMBool isSigned)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstIntCast(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType, @NativeType("LLVMBool") boolean isSigned) {
        return $.ConstIntCast(ConstantVal, ToType, isSigned);
    }

    // --- [ LLVMConstFPCast ] ---

    /** {@code LLVMValueRef LLVMConstFPCast(LLVMValueRef ConstantVal, LLVMTypeRef ToType)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstFPCast(@NativeType("LLVMValueRef") long ConstantVal, @NativeType("LLVMTypeRef") long ToType) {
        return $.ConstFPCast(ConstantVal, ToType);
    }

    // --- [ LLVMConstSelect ] ---

    /** {@code LLVMValueRef LLVMConstSelect(LLVMValueRef ConstantCondition, LLVMValueRef ConstantIfTrue, LLVMValueRef ConstantIfFalse)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstSelect(@NativeType("LLVMValueRef") long ConstantCondition, @NativeType("LLVMValueRef") long ConstantIfTrue, @NativeType("LLVMValueRef") long ConstantIfFalse) {
        return $.ConstSelect(ConstantCondition, ConstantIfTrue, ConstantIfFalse);
    }

    // --- [ LLVMConstExtractElement ] ---

    /** {@code LLVMValueRef LLVMConstExtractElement(LLVMValueRef VectorConstant, LLVMValueRef IndexConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstExtractElement(@NativeType("LLVMValueRef") long VectorConstant, @NativeType("LLVMValueRef") long IndexConstant) {
        return $.ConstExtractElement(VectorConstant, IndexConstant);
    }

    // --- [ LLVMConstInsertElement ] ---

    /** {@code LLVMValueRef LLVMConstInsertElement(LLVMValueRef VectorConstant, LLVMValueRef ElementValueConstant, LLVMValueRef IndexConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstInsertElement(@NativeType("LLVMValueRef") long VectorConstant, @NativeType("LLVMValueRef") long ElementValueConstant, @NativeType("LLVMValueRef") long IndexConstant) {
        return $.ConstInsertElement(VectorConstant, ElementValueConstant, IndexConstant);
    }

    // --- [ LLVMConstShuffleVector ] ---

    /** {@code LLVMValueRef LLVMConstShuffleVector(LLVMValueRef VectorAConstant, LLVMValueRef VectorBConstant, LLVMValueRef MaskConstant)} */
    public static @NativeType("LLVMValueRef") long LLVMConstShuffleVector(@NativeType("LLVMValueRef") long VectorAConstant, @NativeType("LLVMValueRef") long VectorBConstant, @NativeType("LLVMValueRef") long MaskConstant) {
        return $.ConstShuffleVector(VectorAConstant, VectorBConstant, MaskConstant);
    }

    // --- [ LLVMConstExtractValue ] ---

    /** {@code LLVMValueRef LLVMConstExtractValue(LLVMValueRef AggConstant, unsigned int * IdxList, unsigned int NumIdx)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstExtractValue(@NativeType("LLVMValueRef") long AggConstant, @NativeType("unsigned int *") IntBuffer IdxList) {
        return $.ConstExtractValue(AggConstant, memAddress(IdxList), IdxList.remaining());
    }

    // --- [ LLVMConstInsertValue ] ---

    /** {@code LLVMValueRef LLVMConstInsertValue(LLVMValueRef AggConstant, LLVMValueRef ElementValueConstant, unsigned int * IdxList, unsigned int NumIdx)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMConstInsertValue(@NativeType("LLVMValueRef") long AggConstant, @NativeType("LLVMValueRef") long ElementValueConstant, @NativeType("unsigned int *") IntBuffer IdxList) {
        return $.ConstInsertValue(AggConstant, ElementValueConstant, memAddress(IdxList), IdxList.remaining());
    }

    // --- [ LLVMBlockAddress ] ---

    /** {@code LLVMValueRef LLVMBlockAddress(LLVMValueRef F, LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMValueRef") long LLVMBlockAddress(@NativeType("LLVMValueRef") long F, @NativeType("LLVMBasicBlockRef") long BB) {
        return $.BlockAddress(F, BB);
    }

    // --- [ LLVMGetBlockAddressFunction ] ---

    /** {@code LLVMValueRef LLVMGetBlockAddressFunction(LLVMValueRef BlockAddr)} */
    public static @NativeType("LLVMValueRef") long LLVMGetBlockAddressFunction(@NativeType("LLVMValueRef") long BlockAddr) {
        return $.GetBlockAddressFunction(BlockAddr);
    }

    // --- [ LLVMGetBlockAddressBasicBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMGetBlockAddressBasicBlock(LLVMValueRef BlockAddr)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetBlockAddressBasicBlock(@NativeType("LLVMValueRef") long BlockAddr) {
        return $.GetBlockAddressBasicBlock(BlockAddr);
    }

    // --- [ LLVMConstInlineAsm ] ---

    /** {@code LLVMValueRef LLVMConstInlineAsm(LLVMTypeRef Ty, char const * AsmString, char const * Constraints, LLVMBool HasSideEffects, LLVMBool IsAlignStack)} */
    public static @NativeType("LLVMValueRef") long LLVMConstInlineAsm(@NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") ByteBuffer AsmString, @NativeType("char const *") ByteBuffer Constraints, @NativeType("LLVMBool") boolean HasSideEffects, @NativeType("LLVMBool") boolean IsAlignStack) {
        if (CHECKS) {
            checkNT1(AsmString);
            checkNT1(Constraints);
        }
        return $.ConstInlineAsm(Ty, memAddress(AsmString), memAddress(Constraints), HasSideEffects, IsAlignStack);
    }

    /** {@code LLVMValueRef LLVMConstInlineAsm(LLVMTypeRef Ty, char const * AsmString, char const * Constraints, LLVMBool HasSideEffects, LLVMBool IsAlignStack)} */
    public static @NativeType("LLVMValueRef") long LLVMConstInlineAsm(@NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") CharSequence AsmString, @NativeType("char const *") CharSequence Constraints, @NativeType("LLVMBool") boolean HasSideEffects, @NativeType("LLVMBool") boolean IsAlignStack) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(AsmString, true);
            var AsmStringEncoded = stack.getPointerAddress();
            stack.nUTF8(Constraints, true);
            var ConstraintsEncoded = stack.getPointerAddress();
            return $.ConstInlineAsm(Ty, AsmStringEncoded, ConstraintsEncoded, HasSideEffects, IsAlignStack);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetGlobalParent ] ---

    /** {@code LLVMModuleRef LLVMGetGlobalParent(LLVMValueRef Global)} */
    public static @NativeType("LLVMModuleRef") long LLVMGetGlobalParent(@NativeType("LLVMValueRef") long Global) {
        return $.GetGlobalParent(Global);
    }

    // --- [ LLVMIsDeclaration ] ---

    /** {@code LLVMBool LLVMIsDeclaration(LLVMValueRef Global)} */
    public static @NativeType("LLVMBool") boolean LLVMIsDeclaration(@NativeType("LLVMValueRef") long Global) {
        return $.IsDeclaration(Global);
    }

    // --- [ LLVMGetLinkage ] ---

    /** {@code LLVMLinkage LLVMGetLinkage(LLVMValueRef Global)} */
    public static @NativeType("LLVMLinkage") int LLVMGetLinkage(@NativeType("LLVMValueRef") long Global) {
        return $.GetLinkage(Global);
    }

    // --- [ LLVMSetLinkage ] ---

    /** {@code void LLVMSetLinkage(LLVMValueRef Global, LLVMLinkage Linkage)} */
    public static void LLVMSetLinkage(@NativeType("LLVMValueRef") long Global, @NativeType("LLVMLinkage") int Linkage) {
        $.SetLinkage(Global, Linkage);
    }

    // --- [ LLVMGetSection ] ---

    /** {@code char const * LLVMGetSection(LLVMValueRef Global)} */
    public static @NativeType("char const *") String LLVMGetSection(@NativeType("LLVMValueRef") long Global) {
        var __result = $.GetSection(Global);
        return memUTF8(__result);
    }

    // --- [ LLVMSetSection ] ---

    /** {@code void LLVMSetSection(LLVMValueRef Global, char const * Section)} */
    public static void LLVMSetSection(@NativeType("LLVMValueRef") long Global, @NativeType("char const *") ByteBuffer Section) {
        if (CHECKS) {
            checkNT1(Section);
        }
        $.SetSection(Global, memAddress(Section));
    }

    /** {@code void LLVMSetSection(LLVMValueRef Global, char const * Section)} */
    public static void LLVMSetSection(@NativeType("LLVMValueRef") long Global, @NativeType("char const *") CharSequence Section) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Section, true);
            var SectionEncoded = stack.getPointerAddress();
            $.SetSection(Global, SectionEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetVisibility ] ---

    /** {@code LLVMVisibility LLVMGetVisibility(LLVMValueRef Global)} */
    public static @NativeType("LLVMVisibility") int LLVMGetVisibility(@NativeType("LLVMValueRef") long Global) {
        return $.GetVisibility(Global);
    }

    // --- [ LLVMSetVisibility ] ---

    /** {@code void LLVMSetVisibility(LLVMValueRef Global, LLVMVisibility Viz)} */
    public static void LLVMSetVisibility(@NativeType("LLVMValueRef") long Global, @NativeType("LLVMVisibility") int Viz) {
        $.SetVisibility(Global, Viz);
    }

    // --- [ LLVMGetDLLStorageClass ] ---

    /** {@code LLVMDLLStorageClass LLVMGetDLLStorageClass(LLVMValueRef Global)} */
    public static @NativeType("LLVMDLLStorageClass") int LLVMGetDLLStorageClass(@NativeType("LLVMValueRef") long Global) {
        return $.GetDLLStorageClass(Global);
    }

    // --- [ LLVMSetDLLStorageClass ] ---

    /** {@code void LLVMSetDLLStorageClass(LLVMValueRef Global, LLVMDLLStorageClass Class)} */
    public static void LLVMSetDLLStorageClass(@NativeType("LLVMValueRef") long Global, @NativeType("LLVMDLLStorageClass") int Class) {
        $.SetDLLStorageClass(Global, Class);
    }

    // --- [ LLVMGetUnnamedAddress ] ---

    /** {@code LLVMUnnamedAddr LLVMGetUnnamedAddress(LLVMValueRef Global)} */
    public static @NativeType("LLVMUnnamedAddr") int LLVMGetUnnamedAddress(@NativeType("LLVMValueRef") long Global) {
        return $.GetUnnamedAddress(Global);
    }

    // --- [ LLVMSetUnnamedAddress ] ---

    /** {@code void LLVMSetUnnamedAddress(LLVMValueRef Global, LLVMUnnamedAddr UnnamedAddr)} */
    public static void LLVMSetUnnamedAddress(@NativeType("LLVMValueRef") long Global, @NativeType("LLVMUnnamedAddr") int UnnamedAddr) {
        $.SetUnnamedAddress(Global, UnnamedAddr);
    }

    // --- [ LLVMGlobalGetValueType ] ---

    /** {@code LLVMTypeRef LLVMGlobalGetValueType(LLVMValueRef Global)} */
    public static @NativeType("LLVMTypeRef") long LLVMGlobalGetValueType(@NativeType("LLVMValueRef") long Global) {
        return $.GlobalGetValueType(Global);
    }

    // --- [ LLVMHasUnnamedAddr ] ---

    /** {@code LLVMBool LLVMHasUnnamedAddr(LLVMValueRef Global)} */
    public static @NativeType("LLVMBool") boolean LLVMHasUnnamedAddr(@NativeType("LLVMValueRef") long Global) {
        return $.HasUnnamedAddr(Global);
    }

    // --- [ LLVMSetUnnamedAddr ] ---

    /** {@code void LLVMSetUnnamedAddr(LLVMValueRef Global, LLVMBool HasUnnamedAddr)} */
    public static void LLVMSetUnnamedAddr(@NativeType("LLVMValueRef") long Global, @NativeType("LLVMBool") boolean HasUnnamedAddr) {
        $.SetUnnamedAddr(Global, HasUnnamedAddr);
    }

    // --- [ LLVMGetAlignment ] ---

    /** {@code unsigned int LLVMGetAlignment(LLVMValueRef V)} */
    public static @NativeType("unsigned int") int LLVMGetAlignment(@NativeType("LLVMValueRef") long V) {
        return $.GetAlignment(V);
    }

    // --- [ LLVMSetAlignment ] ---

    /** {@code void LLVMSetAlignment(LLVMValueRef V, unsigned int Bytes)} */
    public static void LLVMSetAlignment(@NativeType("LLVMValueRef") long V, @NativeType("unsigned int") int Bytes) {
        $.SetAlignment(V, Bytes);
    }

    // --- [ LLVMGlobalSetMetadata ] ---

    /** {@code void LLVMGlobalSetMetadata(LLVMValueRef Global, unsigned int Kind, LLVMMetadataRef MD)} */
    public static void LLVMGlobalSetMetadata(@NativeType("LLVMValueRef") long Global, @NativeType("unsigned int") int Kind, @NativeType("LLVMMetadataRef") long MD) {
        $.GlobalSetMetadata(Global, Kind, MD);
    }

    // --- [ LLVMGlobalAddMetadata ] ---

    /** {@code void LLVMGlobalAddMetadata(LLVMValueRef Global, unsigned Kind, LLVMMetadataRef MD)} */
    public static void LLVMGlobalAddMetadata(@NativeType("LLVMValueRef") long Global, @NativeType("unsigned") int Kind, @NativeType("LLVMMetadataRef") long MD) {
        $.GlobalAddMetadata(Global, Kind, MD);
    }

    // --- [ LLVMGlobalEraseMetadata ] ---

    /** {@code void LLVMGlobalEraseMetadata(LLVMValueRef Global, unsigned int Kind)} */
    public static void LLVMGlobalEraseMetadata(@NativeType("LLVMValueRef") long Global, @NativeType("unsigned int") int Kind) {
        $.GlobalEraseMetadata(Global, Kind);
    }

    // --- [ LLVMGlobalClearMetadata ] ---

    /** {@code void LLVMGlobalClearMetadata(LLVMValueRef Global)} */
    public static void LLVMGlobalClearMetadata(@NativeType("LLVMValueRef") long Global) {
        $.GlobalClearMetadata(Global);
    }

    // --- [ LLVMGlobalAddDebugInfo ] ---

    /** {@code void LLVMGlobalAddDebugInfo(LLVMValueRef Global, LLVMMetadataRef GVE)} */
    public static void LLVMGlobalAddDebugInfo(@NativeType("LLVMValueRef") long Global, @NativeType("LLVMMetadataRef") long GVE) {
        $.GlobalAddDebugInfo(Global, GVE);
    }

    // --- [ LLVMGlobalCopyAllMetadata ] ---

    /** {@code LLVMValueMetadataEntry * LLVMGlobalCopyAllMetadata(LLVMValueRef Value, size_t * NumEntries)} */
    public static @NativeType("LLVMValueMetadataEntry *") long LLVMGlobalCopyAllMetadata(@NativeType("LLVMValueRef") long Value, @NativeType("size_t *") PointerBuffer NumEntries) {
        if (CHECKS) {
            check(NumEntries, 1);
        }
        return $.GlobalCopyAllMetadata(Value, memAddress(NumEntries));
    }

    // --- [ LLVMDisposeValueMetadataEntries ] ---

    /** {@code void LLVMDisposeValueMetadataEntries(LLVMValueMetadataEntry * Entries)} */
    public static void LLVMDisposeValueMetadataEntries(@NativeType("LLVMValueMetadataEntry *") long Entries) {
        $.DisposeValueMetadataEntries(Entries);
    }

    // --- [ LLVMValueMetadataEntriesGetKind ] ---

    /** {@code unsigned int LLVMValueMetadataEntriesGetKind(LLVMValueMetadataEntry * Entries, unsigned int Index)} */
    public static @NativeType("unsigned int") int LLVMValueMetadataEntriesGetKind(@NativeType("LLVMValueMetadataEntry *") long Entries, @NativeType("unsigned int") int Index) {
        return $.ValueMetadataEntriesGetKind(Entries, Index);
    }

    // --- [ LLVMValueMetadataEntriesGetMetadata ] ---

    /** {@code LLVMMetadataRef LLVMValueMetadataEntriesGetMetadata(LLVMValueMetadataEntry * Entries, unsigned int Index)} */
    public static @NativeType("LLVMMetadataRef") long LLVMValueMetadataEntriesGetMetadata(@NativeType("LLVMValueMetadataEntry *") long Entries, @NativeType("unsigned int") int Index) {
        return $.ValueMetadataEntriesGetMetadata(Entries, Index);
    }

    // --- [ LLVMAddGlobal ] ---

    /** {@code LLVMValueRef LLVMAddGlobal(LLVMModuleRef M, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMAddGlobal(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.AddGlobal(M, Ty, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMAddGlobal(LLVMModuleRef M, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMAddGlobal(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.AddGlobal(M, Ty, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAddGlobalInAddressSpace ] ---

    /** {@code LLVMValueRef LLVMAddGlobalInAddressSpace(LLVMModuleRef M, LLVMTypeRef Ty, char const * Name, unsigned int AddressSpace)} */
    public static @NativeType("LLVMValueRef") long LLVMAddGlobalInAddressSpace(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") ByteBuffer Name, @NativeType("unsigned int") int AddressSpace) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.AddGlobalInAddressSpace(M, Ty, memAddress(Name), AddressSpace);
    }

    /** {@code LLVMValueRef LLVMAddGlobalInAddressSpace(LLVMModuleRef M, LLVMTypeRef Ty, char const * Name, unsigned int AddressSpace)} */
    public static @NativeType("LLVMValueRef") long LLVMAddGlobalInAddressSpace(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") CharSequence Name, @NativeType("unsigned int") int AddressSpace) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.AddGlobalInAddressSpace(M, Ty, NameEncoded, AddressSpace);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNamedGlobal ] ---

    /** {@code LLVMValueRef LLVMGetNamedGlobal(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedGlobal(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.GetNamedGlobal(M, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMGetNamedGlobal(LLVMModuleRef M, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedGlobal(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.GetNamedGlobal(M, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNamedGlobalWithLength ] ---

    /** {@code LLVMValueRef LLVMGetNamedGlobalWithLength(LLVMModuleRef M, char const * Name, size_t Length)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedGlobalWithLength(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        return $.GetNamedGlobalWithLength(M, memAddress(Name), (long)Name.remaining());
    }

    /** {@code LLVMValueRef LLVMGetNamedGlobalWithLength(LLVMModuleRef M, char const * Name, size_t Length)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedGlobalWithLength(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetNamedGlobalWithLength(M, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetFirstGlobal ] ---

    /** {@code LLVMValueRef LLVMGetFirstGlobal(LLVMModuleRef M)} */
    public static @NativeType("LLVMValueRef") long LLVMGetFirstGlobal(@NativeType("LLVMModuleRef") long M) {
        return $.GetFirstGlobal(M);
    }

    // --- [ LLVMGetLastGlobal ] ---

    /** {@code LLVMValueRef LLVMGetLastGlobal(LLVMModuleRef M)} */
    public static @NativeType("LLVMValueRef") long LLVMGetLastGlobal(@NativeType("LLVMModuleRef") long M) {
        return $.GetLastGlobal(M);
    }

    // --- [ LLVMGetNextGlobal ] ---

    /** {@code LLVMValueRef LLVMGetNextGlobal(LLVMValueRef GlobalVar)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNextGlobal(@NativeType("LLVMValueRef") long GlobalVar) {
        return $.GetNextGlobal(GlobalVar);
    }

    // --- [ LLVMGetPreviousGlobal ] ---

    /** {@code LLVMValueRef LLVMGetPreviousGlobal(LLVMValueRef GlobalVar)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPreviousGlobal(@NativeType("LLVMValueRef") long GlobalVar) {
        return $.GetPreviousGlobal(GlobalVar);
    }

    // --- [ LLVMDeleteGlobal ] ---

    /** {@code void LLVMDeleteGlobal(LLVMValueRef GlobalVar)} */
    public static void LLVMDeleteGlobal(@NativeType("LLVMValueRef") long GlobalVar) {
        $.DeleteGlobal(GlobalVar);
    }

    // --- [ LLVMGetInitializer ] ---

    /** {@code LLVMValueRef LLVMGetInitializer(LLVMValueRef GlobalVar)} */
    public static @NativeType("LLVMValueRef") long LLVMGetInitializer(@NativeType("LLVMValueRef") long GlobalVar) {
        return $.GetInitializer(GlobalVar);
    }

    // --- [ LLVMSetInitializer ] ---

    /** {@code void LLVMSetInitializer(LLVMValueRef GlobalVar, LLVMValueRef ConstantVal)} */
    public static void LLVMSetInitializer(@NativeType("LLVMValueRef") long GlobalVar, @NativeType("LLVMValueRef") long ConstantVal) {
        $.SetInitializer(GlobalVar, ConstantVal);
    }

    // --- [ LLVMIsThreadLocal ] ---

    /** {@code LLVMBool LLVMIsThreadLocal(LLVMValueRef GlobalVar)} */
    public static @NativeType("LLVMBool") boolean LLVMIsThreadLocal(@NativeType("LLVMValueRef") long GlobalVar) {
        return $.IsThreadLocal(GlobalVar);
    }

    // --- [ LLVMSetThreadLocal ] ---

    /** {@code void LLVMSetThreadLocal(LLVMValueRef GlobalVar, LLVMBool IsThreadLocal)} */
    public static void LLVMSetThreadLocal(@NativeType("LLVMValueRef") long GlobalVar, @NativeType("LLVMBool") boolean IsThreadLocal) {
        $.SetThreadLocal(GlobalVar, IsThreadLocal);
    }

    // --- [ LLVMIsGlobalConstant ] ---

    /** {@code LLVMBool LLVMIsGlobalConstant(LLVMValueRef GlobalVar)} */
    public static @NativeType("LLVMBool") boolean LLVMIsGlobalConstant(@NativeType("LLVMValueRef") long GlobalVar) {
        return $.IsGlobalConstant(GlobalVar);
    }

    // --- [ LLVMSetGlobalConstant ] ---

    /** {@code void LLVMSetGlobalConstant(LLVMValueRef GlobalVar, LLVMBool IsConstant)} */
    public static void LLVMSetGlobalConstant(@NativeType("LLVMValueRef") long GlobalVar, @NativeType("LLVMBool") boolean IsConstant) {
        $.SetGlobalConstant(GlobalVar, IsConstant);
    }

    // --- [ LLVMGetThreadLocalMode ] ---

    /** {@code LLVMThreadLocalMode LLVMGetThreadLocalMode(LLVMValueRef GlobalVar)} */
    public static @NativeType("LLVMThreadLocalMode") int LLVMGetThreadLocalMode(@NativeType("LLVMValueRef") long GlobalVar) {
        return $.GetThreadLocalMode(GlobalVar);
    }

    // --- [ LLVMSetThreadLocalMode ] ---

    /** {@code void LLVMSetThreadLocalMode(LLVMValueRef GlobalVar, LLVMThreadLocalMode Mode)} */
    public static void LLVMSetThreadLocalMode(@NativeType("LLVMValueRef") long GlobalVar, @NativeType("LLVMThreadLocalMode") int Mode) {
        $.SetThreadLocalMode(GlobalVar, Mode);
    }

    // --- [ LLVMIsExternallyInitialized ] ---

    /** {@code LLVMBool LLVMIsExternallyInitialized(LLVMValueRef GlobalVar)} */
    public static @NativeType("LLVMBool") boolean LLVMIsExternallyInitialized(@NativeType("LLVMValueRef") long GlobalVar) {
        return $.IsExternallyInitialized(GlobalVar);
    }

    // --- [ LLVMSetExternallyInitialized ] ---

    /** {@code void LLVMSetExternallyInitialized(LLVMValueRef GlobalVar, LLVMBool IsExtInit)} */
    public static void LLVMSetExternallyInitialized(@NativeType("LLVMValueRef") long GlobalVar, @NativeType("LLVMBool") boolean IsExtInit) {
        $.SetExternallyInitialized(GlobalVar, IsExtInit);
    }

    // --- [ LLVMAddAlias ] ---

    /** {@code LLVMValueRef LLVMAddAlias(LLVMModuleRef M, LLVMTypeRef Ty, LLVMValueRef Aliasee, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMAddAlias(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Aliasee, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.AddAlias(M, Ty, Aliasee, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMAddAlias(LLVMModuleRef M, LLVMTypeRef Ty, LLVMValueRef Aliasee, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMAddAlias(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Aliasee, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.AddAlias(M, Ty, Aliasee, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAddAlias2 ] ---

    /** {@code LLVMValueRef LLVMAddAlias2(LLVMModuleRef M, LLVMTypeRef ValueTy, unsigned AddrSpace, LLVMValueRef Aliasee, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMAddAlias2(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMTypeRef") long ValueTy, @NativeType("unsigned") int AddrSpace, @NativeType("LLVMValueRef") long Aliasee, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.AddAlias2(M, ValueTy, AddrSpace, Aliasee, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMAddAlias2(LLVMModuleRef M, LLVMTypeRef ValueTy, unsigned AddrSpace, LLVMValueRef Aliasee, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMAddAlias2(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMTypeRef") long ValueTy, @NativeType("unsigned") int AddrSpace, @NativeType("LLVMValueRef") long Aliasee, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.AddAlias2(M, ValueTy, AddrSpace, Aliasee, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNamedGlobalAlias ] ---

    /** {@code LLVMValueRef LLVMGetNamedGlobalAlias(LLVMModuleRef M, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedGlobalAlias(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        return $.GetNamedGlobalAlias(M, memAddress(Name), (long)Name.remaining());
    }

    /** {@code LLVMValueRef LLVMGetNamedGlobalAlias(LLVMModuleRef M, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedGlobalAlias(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetNamedGlobalAlias(M, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetFirstGlobalAlias ] ---

    /** {@code LLVMValueRef LLVMGetFirstGlobalAlias(LLVMModuleRef M)} */
    public static @NativeType("LLVMValueRef") long LLVMGetFirstGlobalAlias(@NativeType("LLVMModuleRef") long M) {
        return $.GetFirstGlobalAlias(M);
    }

    // --- [ LLVMGetLastGlobalAlias ] ---

    /** {@code LLVMValueRef LLVMGetLastGlobalAlias(LLVMModuleRef M)} */
    public static @NativeType("LLVMValueRef") long LLVMGetLastGlobalAlias(@NativeType("LLVMModuleRef") long M) {
        return $.GetLastGlobalAlias(M);
    }

    // --- [ LLVMGetNextGlobalAlias ] ---

    /** {@code LLVMValueRef LLVMGetNextGlobalAlias(LLVMValueRef GA)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNextGlobalAlias(@NativeType("LLVMValueRef") long GA) {
        return $.GetNextGlobalAlias(GA);
    }

    // --- [ LLVMGetPreviousGlobalAlias ] ---

    /** {@code LLVMValueRef LLVMGetPreviousGlobalAlias(LLVMValueRef GA)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPreviousGlobalAlias(@NativeType("LLVMValueRef") long GA) {
        return $.GetPreviousGlobalAlias(GA);
    }

    // --- [ LLVMAliasGetAliasee ] ---

    /** {@code LLVMValueRef LLVMAliasGetAliasee(LLVMValueRef Alias)} */
    public static @NativeType("LLVMValueRef") long LLVMAliasGetAliasee(@NativeType("LLVMValueRef") long Alias) {
        return $.AliasGetAliasee(Alias);
    }

    // --- [ LLVMAliasSetAliasee ] ---

    /** {@code void LLVMAliasSetAliasee(LLVMValueRef Alias, LLVMValueRef Aliasee)} */
    public static void LLVMAliasSetAliasee(@NativeType("LLVMValueRef") long Alias, @NativeType("LLVMValueRef") long Aliasee) {
        $.AliasSetAliasee(Alias, Aliasee);
    }

    // --- [ LLVMDeleteFunction ] ---

    /** {@code void LLVMDeleteFunction(LLVMValueRef Fn)} */
    public static void LLVMDeleteFunction(@NativeType("LLVMValueRef") long Fn) {
        $.DeleteFunction(Fn);
    }

    // --- [ LLVMHasPersonalityFn ] ---

    /** {@code LLVMBool LLVMHasPersonalityFn(LLVMValueRef Fn)} */
    public static @NativeType("LLVMBool") boolean LLVMHasPersonalityFn(@NativeType("LLVMValueRef") long Fn) {
        return $.HasPersonalityFn(Fn);
    }

    // --- [ LLVMGetPersonalityFn ] ---

    /** {@code LLVMValueRef LLVMGetPersonalityFn(LLVMValueRef Fn)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPersonalityFn(@NativeType("LLVMValueRef") long Fn) {
        return $.GetPersonalityFn(Fn);
    }

    // --- [ LLVMSetPersonalityFn ] ---

    /** {@code void LLVMSetPersonalityFn(LLVMValueRef Fn, LLVMValueRef PersonalityFn)} */
    public static void LLVMSetPersonalityFn(@NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef") long PersonalityFn) {
        $.SetPersonalityFn(Fn, PersonalityFn);
    }

    // --- [ LLVMLookupIntrinsicID ] ---

    /** {@code unsigned int LLVMLookupIntrinsicID(char const * Name, size_t NameLen)} */
    public static @NativeType("unsigned int") int LLVMLookupIntrinsicID(@NativeType("char const *") ByteBuffer Name) {
        return $.LookupIntrinsicID(memAddress(Name), (long)Name.remaining());
    }

    /** {@code unsigned int LLVMLookupIntrinsicID(char const * Name, size_t NameLen)} */
    public static @NativeType("unsigned int") int LLVMLookupIntrinsicID(@NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.LookupIntrinsicID(NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetIntrinsicID ] ---

    /** {@code unsigned int LLVMGetIntrinsicID(LLVMValueRef Fn)} */
    public static @NativeType("unsigned int") int LLVMGetIntrinsicID(@NativeType("LLVMValueRef") long Fn) {
        return $.GetIntrinsicID(Fn);
    }

    // --- [ LLVMGetIntrinsicDeclaration ] ---

    /** {@code LLVMValueRef LLVMGetIntrinsicDeclaration(LLVMModuleRef Mod, unsigned ID, LLVMTypeRef * ParamTypes, size_t ParamCount)} */
    public static @NativeType("LLVMValueRef") long LLVMGetIntrinsicDeclaration(@NativeType("LLVMModuleRef") long Mod, @NativeType("unsigned") int ID, @NativeType("LLVMTypeRef *") PointerBuffer ParamTypes) {
        return $.GetIntrinsicDeclaration(Mod, ID, memAddress(ParamTypes), (long)ParamTypes.remaining());
    }

    // --- [ LLVMIntrinsicGetType ] ---

    /** {@code LLVMValueRef LLVMIntrinsicGetType(LLVMContextRef Ctx, unsigned ID, LLVMTypeRef * ParamTypes, size_t ParamCount)} */
    public static @NativeType("LLVMValueRef") long LLVMIntrinsicGetType(@NativeType("LLVMContextRef") long Ctx, @NativeType("unsigned") int ID, @NativeType("LLVMTypeRef *") PointerBuffer ParamTypes) {
        return $.IntrinsicGetType(Ctx, ID, memAddress(ParamTypes), (long)ParamTypes.remaining());
    }

    // --- [ LLVMIntrinsicGetName ] ---

    /** {@code char const * LLVMIntrinsicGetName(unsigned ID, size_t * NameLength)} */
    public static @Nullable @NativeType("char const *") String LLVMIntrinsicGetName(@NativeType("unsigned") int ID) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameLength = stack.callocPointer(1);
            var __result = $.IntrinsicGetName(ID, memAddress(NameLength));
            return memUTF8Safe(__result, (int)NameLength.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMIntrinsicCopyOverloadedName ] ---

    /** {@code char * LLVMIntrinsicCopyOverloadedName(unsigned ID, LLVMTypeRef * ParamTypes, size_t ParamCount, size_t * NameLength)} */
    public static @Nullable @NativeType("char *") String LLVMIntrinsicCopyOverloadedName(@NativeType("unsigned") int ID, @NativeType("LLVMTypeRef *") PointerBuffer ParamTypes) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameLength = stack.callocPointer(1);
            var __result = $.IntrinsicCopyOverloadedName(ID, memAddress(ParamTypes), (long)ParamTypes.remaining(), memAddress(NameLength));
            return memUTF8Safe(__result, (int)NameLength.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMIntrinsicCopyOverloadedName2 ] ---

    /** {@code char * LLVMIntrinsicCopyOverloadedName2(LLVMModuleRef Mod, unsigned ID, LLVMTypeRef * ParamTypes, size_t ParamCount, size_t * NameLength)} */
    public static @Nullable @NativeType("char *") String LLVMIntrinsicCopyOverloadedName2(@NativeType("LLVMModuleRef") long Mod, @NativeType("unsigned") int ID, @NativeType("LLVMTypeRef *") PointerBuffer ParamTypes) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameLength = stack.callocPointer(1);
            var __result = $.IntrinsicCopyOverloadedName2(Mod, ID, memAddress(ParamTypes), (long)ParamTypes.remaining(), memAddress(NameLength));
            return memUTF8Safe(__result, (int)NameLength.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMIntrinsicIsOverloaded ] ---

    /** {@code LLVMBool LLVMIntrinsicIsOverloaded(unsigned ID)} */
    public static @NativeType("LLVMBool") boolean LLVMIntrinsicIsOverloaded(@NativeType("unsigned") int ID) {
        return $.IntrinsicIsOverloaded(ID);
    }

    // --- [ LLVMGetFunctionCallConv ] ---

    /** {@code unsigned int LLVMGetFunctionCallConv(LLVMValueRef Fn)} */
    public static @NativeType("unsigned int") int LLVMGetFunctionCallConv(@NativeType("LLVMValueRef") long Fn) {
        return $.GetFunctionCallConv(Fn);
    }

    // --- [ LLVMSetFunctionCallConv ] ---

    /** {@code void LLVMSetFunctionCallConv(LLVMValueRef Fn, unsigned int CC)} */
    public static void LLVMSetFunctionCallConv(@NativeType("LLVMValueRef") long Fn, @NativeType("unsigned int") int CC) {
        $.SetFunctionCallConv(Fn, CC);
    }

    // --- [ LLVMGetGC ] ---

    /** {@code char const * LLVMGetGC(LLVMValueRef Fn)} */
    public static @Nullable @NativeType("char const *") String LLVMGetGC(@NativeType("LLVMValueRef") long Fn) {
        var __result = $.GetGC(Fn);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMSetGC ] ---

    /** {@code void LLVMSetGC(LLVMValueRef Fn, char const * Name)} */
    public static void LLVMSetGC(@NativeType("LLVMValueRef") long Fn, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        $.SetGC(Fn, memAddress(Name));
    }

    /** {@code void LLVMSetGC(LLVMValueRef Fn, char const * Name)} */
    public static void LLVMSetGC(@NativeType("LLVMValueRef") long Fn, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            $.SetGC(Fn, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetPrefixData ] ---

    /** {@code LLVMValueRef LLVMGetPrefixData(LLVMValueRef Fn)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPrefixData(@NativeType("LLVMValueRef") long Fn) {
        return $.GetPrefixData(Fn);
    }

    // --- [ LLVMHasPrefixData ] ---

    /** {@code LLVMBool LLVMHasPrefixData(LLVMValueRef Fn)} */
    public static @NativeType("LLVMBool") boolean LLVMHasPrefixData(@NativeType("LLVMValueRef") long Fn) {
        return $.HasPrefixData(Fn);
    }

    // --- [ LLVMSetPrefixData ] ---

    /** {@code void LLVMSetPrefixData(LLVMValueRef Fn, LLVMValueRef prefixData)} */
    public static void LLVMSetPrefixData(@NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef") long prefixData) {
        $.SetPrefixData(Fn, prefixData);
    }

    // --- [ LLVMGetPrologueData ] ---

    /** {@code LLVMValueRef LLVMGetPrologueData(LLVMValueRef Fn)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPrologueData(@NativeType("LLVMValueRef") long Fn) {
        return $.GetPrologueData(Fn);
    }

    // --- [ LLVMHasPrologueData ] ---

    /** {@code LLVMBool LLVMHasPrologueData(LLVMValueRef Fn)} */
    public static @NativeType("LLVMBool") boolean LLVMHasPrologueData(@NativeType("LLVMValueRef") long Fn) {
        return $.HasPrologueData(Fn);
    }

    // --- [ LLVMSetPrologueData ] ---

    /** {@code void LLVMSetPrologueData(LLVMValueRef Fn, LLVMValueRef prologueData)} */
    public static void LLVMSetPrologueData(@NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef") long prologueData) {
        $.SetPrologueData(Fn, prologueData);
    }

    // --- [ LLVMAddAttributeAtIndex ] ---

    /** {@code void LLVMAddAttributeAtIndex(LLVMValueRef F, LLVMAttributeIndex Idx, LLVMAttributeRef A)} */
    public static void LLVMAddAttributeAtIndex(@NativeType("LLVMValueRef") long F, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("LLVMAttributeRef") long A) {
        $.AddAttributeAtIndex(F, Idx, A);
    }

    // --- [ LLVMGetAttributeCountAtIndex ] ---

    /** {@code unsigned int LLVMGetAttributeCountAtIndex(LLVMValueRef F, LLVMAttributeIndex Idx)} */
    public static @NativeType("unsigned int") int LLVMGetAttributeCountAtIndex(@NativeType("LLVMValueRef") long F, @NativeType("LLVMAttributeIndex") int Idx) {
        return $.GetAttributeCountAtIndex(F, Idx);
    }

    // --- [ LLVMGetAttributesAtIndex ] ---

    /** {@code void LLVMGetAttributesAtIndex(LLVMValueRef F, LLVMAttributeIndex Idx, LLVMAttributeRef * Attrs)} */
    public static void LLVMGetAttributesAtIndex(@NativeType("LLVMValueRef") long F, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("LLVMAttributeRef *") PointerBuffer Attrs) {
        if (CHECKS) {
            if (DEBUG) {
                check(Attrs, LLVMGetAttributeCountAtIndex(F, Idx));
            }
        }
        $.GetAttributesAtIndex(F, Idx, memAddress(Attrs));
    }

    // --- [ LLVMGetEnumAttributeAtIndex ] ---

    /** {@code LLVMAttributeRef LLVMGetEnumAttributeAtIndex(LLVMValueRef F, LLVMAttributeIndex Idx, unsigned int KindID)} */
    public static @NativeType("LLVMAttributeRef") long LLVMGetEnumAttributeAtIndex(@NativeType("LLVMValueRef") long F, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("unsigned int") int KindID) {
        return $.GetEnumAttributeAtIndex(F, Idx, KindID);
    }

    // --- [ LLVMGetStringAttributeAtIndex ] ---

    /** {@code LLVMAttributeRef LLVMGetStringAttributeAtIndex(LLVMValueRef F, LLVMAttributeIndex Idx, char const * K, unsigned int KLen)} */
    public static @NativeType("LLVMAttributeRef") long LLVMGetStringAttributeAtIndex(@NativeType("LLVMValueRef") long F, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("char const *") ByteBuffer K) {
        return $.GetStringAttributeAtIndex(F, Idx, memAddress(K), K.remaining());
    }

    /** {@code LLVMAttributeRef LLVMGetStringAttributeAtIndex(LLVMValueRef F, LLVMAttributeIndex Idx, char const * K, unsigned int KLen)} */
    public static @NativeType("LLVMAttributeRef") long LLVMGetStringAttributeAtIndex(@NativeType("LLVMValueRef") long F, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("char const *") CharSequence K) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var KEncodedLength = stack.nUTF8(K, false);
            var KEncoded = stack.getPointerAddress();
            return $.GetStringAttributeAtIndex(F, Idx, KEncoded, KEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMRemoveEnumAttributeAtIndex ] ---

    /** {@code void LLVMRemoveEnumAttributeAtIndex(LLVMValueRef F, LLVMAttributeIndex Idx, unsigned int KindID)} */
    public static void LLVMRemoveEnumAttributeAtIndex(@NativeType("LLVMValueRef") long F, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("unsigned int") int KindID) {
        $.RemoveEnumAttributeAtIndex(F, Idx, KindID);
    }

    // --- [ LLVMRemoveStringAttributeAtIndex ] ---

    /** {@code void LLVMRemoveStringAttributeAtIndex(LLVMValueRef F, LLVMAttributeIndex Idx, char const * K, unsigned int KLen)} */
    public static void LLVMRemoveStringAttributeAtIndex(@NativeType("LLVMValueRef") long F, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("char const *") ByteBuffer K) {
        $.RemoveStringAttributeAtIndex(F, Idx, memAddress(K), K.remaining());
    }

    /** {@code void LLVMRemoveStringAttributeAtIndex(LLVMValueRef F, LLVMAttributeIndex Idx, char const * K, unsigned int KLen)} */
    public static void LLVMRemoveStringAttributeAtIndex(@NativeType("LLVMValueRef") long F, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("char const *") CharSequence K) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var KEncodedLength = stack.nUTF8(K, false);
            var KEncoded = stack.getPointerAddress();
            $.RemoveStringAttributeAtIndex(F, Idx, KEncoded, KEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAddTargetDependentFunctionAttr ] ---

    /** {@code void LLVMAddTargetDependentFunctionAttr(LLVMValueRef Fn, char const * A, char const * V)} */
    public static void LLVMAddTargetDependentFunctionAttr(@NativeType("LLVMValueRef") long Fn, @NativeType("char const *") ByteBuffer A, @NativeType("char const *") ByteBuffer V) {
        if (CHECKS) {
            checkNT1(A);
            checkNT1(V);
        }
        $.AddTargetDependentFunctionAttr(Fn, memAddress(A), memAddress(V));
    }

    /** {@code void LLVMAddTargetDependentFunctionAttr(LLVMValueRef Fn, char const * A, char const * V)} */
    public static void LLVMAddTargetDependentFunctionAttr(@NativeType("LLVMValueRef") long Fn, @NativeType("char const *") CharSequence A, @NativeType("char const *") CharSequence V) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(A, true);
            var AEncoded = stack.getPointerAddress();
            stack.nUTF8(V, true);
            var VEncoded = stack.getPointerAddress();
            $.AddTargetDependentFunctionAttr(Fn, AEncoded, VEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMCountParams ] ---

    /** {@code unsigned int LLVMCountParams(LLVMValueRef Fn)} */
    public static @NativeType("unsigned int") int LLVMCountParams(@NativeType("LLVMValueRef") long Fn) {
        return $.CountParams(Fn);
    }

    // --- [ LLVMGetParams ] ---

    /** {@code void LLVMGetParams(LLVMValueRef Fn, LLVMValueRef * Params)} */
    public static void LLVMGetParams(@NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Params) {
        if (CHECKS) {
            if (DEBUG) {
                check(Params, LLVMCountParams(Fn));
            }
        }
        $.GetParams(Fn, memAddress(Params));
    }

    // --- [ LLVMGetParam ] ---

    /** {@code LLVMValueRef LLVMGetParam(LLVMValueRef Fn, unsigned int Index)} */
    public static @NativeType("LLVMValueRef") long LLVMGetParam(@NativeType("LLVMValueRef") long Fn, @NativeType("unsigned int") int Index) {
        return $.GetParam(Fn, Index);
    }

    // --- [ LLVMGetParamParent ] ---

    /** {@code LLVMValueRef LLVMGetParamParent(LLVMValueRef Inst)} */
    public static @NativeType("LLVMValueRef") long LLVMGetParamParent(@NativeType("LLVMValueRef") long Inst) {
        return $.GetParamParent(Inst);
    }

    // --- [ LLVMGetFirstParam ] ---

    /** {@code LLVMValueRef LLVMGetFirstParam(LLVMValueRef Fn)} */
    public static @NativeType("LLVMValueRef") long LLVMGetFirstParam(@NativeType("LLVMValueRef") long Fn) {
        return $.GetFirstParam(Fn);
    }

    // --- [ LLVMGetLastParam ] ---

    /** {@code LLVMValueRef LLVMGetLastParam(LLVMValueRef Fn)} */
    public static @NativeType("LLVMValueRef") long LLVMGetLastParam(@NativeType("LLVMValueRef") long Fn) {
        return $.GetLastParam(Fn);
    }

    // --- [ LLVMGetNextParam ] ---

    /** {@code LLVMValueRef LLVMGetNextParam(LLVMValueRef Arg)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNextParam(@NativeType("LLVMValueRef") long Arg) {
        return $.GetNextParam(Arg);
    }

    // --- [ LLVMGetPreviousParam ] ---

    /** {@code LLVMValueRef LLVMGetPreviousParam(LLVMValueRef Arg)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPreviousParam(@NativeType("LLVMValueRef") long Arg) {
        return $.GetPreviousParam(Arg);
    }

    // --- [ LLVMSetParamAlignment ] ---

    /** {@code void LLVMSetParamAlignment(LLVMValueRef Arg, unsigned int Align)} */
    public static void LLVMSetParamAlignment(@NativeType("LLVMValueRef") long Arg, @NativeType("unsigned int") int Align) {
        $.SetParamAlignment(Arg, Align);
    }

    // --- [ LLVMAddGlobalIFunc ] ---

    /** {@code LLVMValueRef LLVMAddGlobalIFunc(LLVMModuleRef M, char const * Name, size_t NameLen, LLVMTypeRef Ty, unsigned AddrSpace, LLVMValueRef Resolver)} */
    public static @NativeType("LLVMValueRef") long LLVMAddGlobalIFunc(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMTypeRef") long Ty, @NativeType("unsigned") int AddrSpace, @NativeType("LLVMValueRef") long Resolver) {
        return $.AddGlobalIFunc(M, memAddress(Name), (long)Name.remaining(), Ty, AddrSpace, Resolver);
    }

    /** {@code LLVMValueRef LLVMAddGlobalIFunc(LLVMModuleRef M, char const * Name, size_t NameLen, LLVMTypeRef Ty, unsigned AddrSpace, LLVMValueRef Resolver)} */
    public static @NativeType("LLVMValueRef") long LLVMAddGlobalIFunc(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name, @NativeType("LLVMTypeRef") long Ty, @NativeType("unsigned") int AddrSpace, @NativeType("LLVMValueRef") long Resolver) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.AddGlobalIFunc(M, NameEncoded, NameEncodedLength, Ty, AddrSpace, Resolver);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNamedGlobalIFunc ] ---

    /** {@code LLVMValueRef LLVMGetNamedGlobalIFunc(LLVMModuleRef M, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedGlobalIFunc(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") ByteBuffer Name) {
        return $.GetNamedGlobalIFunc(M, memAddress(Name), (long)Name.remaining());
    }

    /** {@code LLVMValueRef LLVMGetNamedGlobalIFunc(LLVMModuleRef M, char const * Name, size_t NameLen)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNamedGlobalIFunc(@NativeType("LLVMModuleRef") long M, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var NameEncodedLength = stack.nUTF8(Name, false);
            var NameEncoded = stack.getPointerAddress();
            return $.GetNamedGlobalIFunc(M, NameEncoded, NameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetFirstGlobalIFunc ] ---

    /** {@code LLVMValueRef LLVMGetFirstGlobalIFunc(LLVMModuleRef M)} */
    public static @NativeType("LLVMValueRef") long LLVMGetFirstGlobalIFunc(@NativeType("LLVMModuleRef") long M) {
        return $.GetFirstGlobalIFunc(M);
    }

    // --- [ LLVMGetLastGlobalIFunc ] ---

    /** {@code LLVMValueRef LLVMGetLastGlobalIFunc(LLVMModuleRef M)} */
    public static @NativeType("LLVMValueRef") long LLVMGetLastGlobalIFunc(@NativeType("LLVMModuleRef") long M) {
        return $.GetLastGlobalIFunc(M);
    }

    // --- [ LLVMGetNextGlobalIFunc ] ---

    /** {@code LLVMValueRef LLVMGetNextGlobalIFunc(LLVMValueRef IFunc)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNextGlobalIFunc(@NativeType("LLVMValueRef") long IFunc) {
        return $.GetNextGlobalIFunc(IFunc);
    }

    // --- [ LLVMGetPreviousGlobalIFunc ] ---

    /** {@code LLVMValueRef LLVMGetPreviousGlobalIFunc(LLVMValueRef IFunc)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPreviousGlobalIFunc(@NativeType("LLVMValueRef") long IFunc) {
        return $.GetPreviousGlobalIFunc(IFunc);
    }

    // --- [ LLVMGetGlobalIFuncResolver ] ---

    /** {@code LLVMValueRef LLVMGetGlobalIFuncResolver(LLVMValueRef IFunc)} */
    public static @NativeType("LLVMValueRef") long LLVMGetGlobalIFuncResolver(@NativeType("LLVMValueRef") long IFunc) {
        return $.GetGlobalIFuncResolver(IFunc);
    }

    // --- [ LLVMSetGlobalIFuncResolver ] ---

    /** {@code void LLVMSetGlobalIFuncResolver(LLVMValueRef IFunc, LLVMValueRef Resolver)} */
    public static void LLVMSetGlobalIFuncResolver(@NativeType("LLVMValueRef") long IFunc, @NativeType("LLVMValueRef") long Resolver) {
        $.SetGlobalIFuncResolver(IFunc, Resolver);
    }

    // --- [ LLVMEraseGlobalIFunc ] ---

    /** {@code void LLVMEraseGlobalIFunc(LLVMValueRef IFunc)} */
    public static void LLVMEraseGlobalIFunc(@NativeType("LLVMValueRef") long IFunc) {
        $.EraseGlobalIFunc(IFunc);
    }

    // --- [ LLVMRemoveGlobalIFunc ] ---

    /** {@code void LLVMRemoveGlobalIFunc(LLVMValueRef IFunc)} */
    public static void LLVMRemoveGlobalIFunc(@NativeType("LLVMValueRef") long IFunc) {
        $.RemoveGlobalIFunc(IFunc);
    }

    // --- [ LLVMMDStringInContext2 ] ---

    /** {@code LLVMMetadataRef LLVMMDStringInContext2(LLVMContextRef C, char const * Str, size_t SLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMMDStringInContext2(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Str) {
        return $.MDStringInContext2(C, memAddress(Str), (long)Str.remaining());
    }

    /** {@code LLVMMetadataRef LLVMMDStringInContext2(LLVMContextRef C, char const * Str, size_t SLen)} */
    public static @NativeType("LLVMMetadataRef") long LLVMMDStringInContext2(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var StrEncodedLength = stack.nUTF8(Str, false);
            var StrEncoded = stack.getPointerAddress();
            return $.MDStringInContext2(C, StrEncoded, StrEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMMDNodeInContext2 ] ---

    /** {@code LLVMMetadataRef LLVMMDNodeInContext2(LLVMContextRef C, LLVMMetadataRef * MDs, size_t Count)} */
    public static @NativeType("LLVMMetadataRef") long LLVMMDNodeInContext2(@NativeType("LLVMContextRef") long C, @NativeType("LLVMMetadataRef *") PointerBuffer MDs) {
        return $.MDNodeInContext2(C, memAddress(MDs), (long)MDs.remaining());
    }

    // --- [ LLVMMDStringInContext ] ---

    /** {@code LLVMValueRef LLVMMDStringInContext(LLVMContextRef C, char const * Str, unsigned int SLen)} */
    public static @NativeType("LLVMValueRef") long LLVMMDStringInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Str) {
        return $.MDStringInContext(C, memAddress(Str), Str.remaining());
    }

    /** {@code LLVMValueRef LLVMMDStringInContext(LLVMContextRef C, char const * Str, unsigned int SLen)} */
    public static @NativeType("LLVMValueRef") long LLVMMDStringInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var StrEncodedLength = stack.nUTF8(Str, false);
            var StrEncoded = stack.getPointerAddress();
            return $.MDStringInContext(C, StrEncoded, StrEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMMDString ] ---

    /** {@code LLVMValueRef LLVMMDString(char const * Str, unsigned int SLen)} */
    public static @NativeType("LLVMValueRef") long LLVMMDString(@NativeType("char const *") ByteBuffer Str) {
        return $.MDString(memAddress(Str), Str.remaining());
    }

    /** {@code LLVMValueRef LLVMMDString(char const * Str, unsigned int SLen)} */
    public static @NativeType("LLVMValueRef") long LLVMMDString(@NativeType("char const *") CharSequence Str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var StrEncodedLength = stack.nUTF8(Str, false);
            var StrEncoded = stack.getPointerAddress();
            return $.MDString(StrEncoded, StrEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMMDNodeInContext ] ---

    /** {@code LLVMValueRef LLVMMDNodeInContext(LLVMContextRef C, LLVMValueRef * Vals, unsigned int Count)} */
    public static @NativeType("LLVMValueRef") long LLVMMDNodeInContext(@NativeType("LLVMContextRef") long C, @NativeType("LLVMValueRef *") PointerBuffer Vals) {
        return $.MDNodeInContext(C, memAddress(Vals), Vals.remaining());
    }

    // --- [ LLVMMDNode ] ---

    /** {@code LLVMValueRef LLVMMDNode(LLVMValueRef * Vals, unsigned int Count)} */
    public static @NativeType("LLVMValueRef") long LLVMMDNode(@NativeType("LLVMValueRef *") PointerBuffer Vals) {
        return $.MDNode(memAddress(Vals), Vals.remaining());
    }

    // --- [ LLVMCreateOperandBundle ] ---

    /** {@code LLVMOperandBundleRef LLVMCreateOperandBundle(char const * Tag, size_t TagLen, LLVMValueRef * Args, unsigned NumArgs)} */
    public static @NativeType("LLVMOperandBundleRef") long LLVMCreateOperandBundle(@NativeType("char const *") ByteBuffer Tag, @NativeType("LLVMValueRef *") PointerBuffer Args) {
        return $.CreateOperandBundle(memAddress(Tag), (long)Tag.remaining(), memAddress(Args), Args.remaining());
    }

    /** {@code LLVMOperandBundleRef LLVMCreateOperandBundle(char const * Tag, size_t TagLen, LLVMValueRef * Args, unsigned NumArgs)} */
    public static @NativeType("LLVMOperandBundleRef") long LLVMCreateOperandBundle(@NativeType("char const *") CharSequence Tag, @NativeType("LLVMValueRef *") PointerBuffer Args) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var TagEncodedLength = stack.nUTF8(Tag, false);
            var TagEncoded = stack.getPointerAddress();
            return $.CreateOperandBundle(TagEncoded, TagEncodedLength, memAddress(Args), Args.remaining());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDisposeOperandBundle ] ---

    /** {@code void LLVMDisposeOperandBundle(LLVMOperandBundleRef Bundle)} */
    public static void LLVMDisposeOperandBundle(@NativeType("LLVMOperandBundleRef") long Bundle) {
        $.DisposeOperandBundle(Bundle);
    }

    // --- [ LLVMGetOperandBundleTag ] ---

    /** {@code char const * LLVMGetOperandBundleTag(LLVMOperandBundleRef Bundle, size_t * Len)} */
    public static @Nullable @NativeType("char const *") String LLVMGetOperandBundleTag(@NativeType("LLVMOperandBundleRef") long Bundle) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Len = stack.callocPointer(1);
            var __result = $.GetOperandBundleTag(Bundle, memAddress(Len));
            return memUTF8Safe(__result, (int)Len.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNumOperandBundleArgs ] ---

    /** {@code unsigned LLVMGetNumOperandBundleArgs(LLVMOperandBundleRef Bundle)} */
    public static @NativeType("unsigned") int LLVMGetNumOperandBundleArgs(@NativeType("LLVMOperandBundleRef") long Bundle) {
        return $.GetNumOperandBundleArgs(Bundle);
    }

    // --- [ LLVMGetOperandBundleArgAtIndex ] ---

    /** {@code LLVMValueRef LLVMGetOperandBundleArgAtIndex(LLVMOperandBundleRef Bundle, unsigned Index)} */
    public static @NativeType("LLVMValueRef") long LLVMGetOperandBundleArgAtIndex(@NativeType("LLVMOperandBundleRef") long Bundle, @NativeType("unsigned") int Index) {
        return $.GetOperandBundleArgAtIndex(Bundle, Index);
    }

    // --- [ LLVMMetadataAsValue ] ---

    /** {@code LLVMValueRef LLVMMetadataAsValue(LLVMContextRef C, LLVMMetadataRef MD)} */
    public static @NativeType("LLVMValueRef") long LLVMMetadataAsValue(@NativeType("LLVMContextRef") long C, @NativeType("LLVMMetadataRef") long MD) {
        return $.MetadataAsValue(C, MD);
    }

    // --- [ LLVMValueAsMetadata ] ---

    /** {@code LLVMMetadataRef LLVMValueAsMetadata(LLVMValueRef Val)} */
    public static @NativeType("LLVMMetadataRef") long LLVMValueAsMetadata(@NativeType("LLVMValueRef") long Val) {
        return $.ValueAsMetadata(Val);
    }

    // --- [ LLVMGetMDString ] ---

    /** {@code char const * LLVMGetMDString(LLVMValueRef V, unsigned int * Length)} */
    public static @Nullable @NativeType("char const *") String LLVMGetMDString(@NativeType("LLVMValueRef") long V) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var Length = stack.callocInt(1);
            var __result = $.GetMDString(V, memAddress(Length));
            return memUTF8Safe(__result, Length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetMDNodeNumOperands ] ---

    /** {@code unsigned int LLVMGetMDNodeNumOperands(LLVMValueRef V)} */
    public static @NativeType("unsigned int") int LLVMGetMDNodeNumOperands(@NativeType("LLVMValueRef") long V) {
        return $.GetMDNodeNumOperands(V);
    }

    // --- [ LLVMGetMDNodeOperands ] ---

    /** {@code void LLVMGetMDNodeOperands(LLVMValueRef V, LLVMValueRef * Dest)} */
    public static void LLVMGetMDNodeOperands(@NativeType("LLVMValueRef") long V, @NativeType("LLVMValueRef *") PointerBuffer Dest) {
        if (CHECKS) {
            if (DEBUG) {
                check(Dest, LLVMGetMDNodeNumOperands(V));
            }
        }
        $.GetMDNodeOperands(V, memAddress(Dest));
    }

    // --- [ LLVMReplaceMDNodeOperandWith ] ---

    /** {@code void LLVMReplaceMDNodeOperandWith(LLVMValueRef V, unsigned int Index, LLVMMetadataRef Replacement)} */
    public static void LLVMReplaceMDNodeOperandWith(@NativeType("LLVMValueRef") long V, @NativeType("unsigned int") int Index, @NativeType("LLVMMetadataRef") long Replacement) {
        $.ReplaceMDNodeOperandWith(V, Index, Replacement);
    }

    // --- [ LLVMBasicBlockAsValue ] ---

    /** {@code LLVMValueRef LLVMBasicBlockAsValue(LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMValueRef") long LLVMBasicBlockAsValue(@NativeType("LLVMBasicBlockRef") long BB) {
        return $.BasicBlockAsValue(BB);
    }

    // --- [ LLVMValueIsBasicBlock ] ---

    /** {@code LLVMBool LLVMValueIsBasicBlock(LLVMValueRef Val)} */
    public static @NativeType("LLVMBool") boolean LLVMValueIsBasicBlock(@NativeType("LLVMValueRef") long Val) {
        return $.ValueIsBasicBlock(Val);
    }

    // --- [ LLVMValueAsBasicBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMValueAsBasicBlock(LLVMValueRef Val)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMValueAsBasicBlock(@NativeType("LLVMValueRef") long Val) {
        return $.ValueAsBasicBlock(Val);
    }

    // --- [ LLVMGetBasicBlockName ] ---

    /** {@code char const * LLVMGetBasicBlockName(LLVMBasicBlockRef BB)} */
    public static @NativeType("char const *") String LLVMGetBasicBlockName(@NativeType("LLVMBasicBlockRef") long BB) {
        var __result = $.GetBasicBlockName(BB);
        return memUTF8(__result);
    }

    // --- [ LLVMGetBasicBlockParent ] ---

    /** {@code LLVMValueRef LLVMGetBasicBlockParent(LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMValueRef") long LLVMGetBasicBlockParent(@NativeType("LLVMBasicBlockRef") long BB) {
        return $.GetBasicBlockParent(BB);
    }

    // --- [ LLVMGetBasicBlockTerminator ] ---

    /** {@code LLVMValueRef LLVMGetBasicBlockTerminator(LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMValueRef") long LLVMGetBasicBlockTerminator(@NativeType("LLVMBasicBlockRef") long BB) {
        return $.GetBasicBlockTerminator(BB);
    }

    // --- [ LLVMCountBasicBlocks ] ---

    /** {@code unsigned int LLVMCountBasicBlocks(LLVMValueRef Fn)} */
    public static @NativeType("unsigned int") int LLVMCountBasicBlocks(@NativeType("LLVMValueRef") long Fn) {
        return $.CountBasicBlocks(Fn);
    }

    // --- [ LLVMGetBasicBlocks ] ---

    /** {@code void LLVMGetBasicBlocks(LLVMValueRef Fn, LLVMBasicBlockRef * BasicBlocks)} */
    public static void LLVMGetBasicBlocks(@NativeType("LLVMValueRef") long Fn, @NativeType("LLVMBasicBlockRef *") PointerBuffer BasicBlocks) {
        if (CHECKS) {
            if (DEBUG) {
                check(BasicBlocks, LLVMCountBasicBlocks(Fn));
            }
        }
        $.GetBasicBlocks(Fn, memAddress(BasicBlocks));
    }

    // --- [ LLVMGetFirstBasicBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMGetFirstBasicBlock(LLVMValueRef Fn)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetFirstBasicBlock(@NativeType("LLVMValueRef") long Fn) {
        return $.GetFirstBasicBlock(Fn);
    }

    // --- [ LLVMGetLastBasicBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMGetLastBasicBlock(LLVMValueRef Fn)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetLastBasicBlock(@NativeType("LLVMValueRef") long Fn) {
        return $.GetLastBasicBlock(Fn);
    }

    // --- [ LLVMGetNextBasicBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMGetNextBasicBlock(LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetNextBasicBlock(@NativeType("LLVMBasicBlockRef") long BB) {
        return $.GetNextBasicBlock(BB);
    }

    // --- [ LLVMGetPreviousBasicBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMGetPreviousBasicBlock(LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetPreviousBasicBlock(@NativeType("LLVMBasicBlockRef") long BB) {
        return $.GetPreviousBasicBlock(BB);
    }

    // --- [ LLVMGetEntryBasicBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMGetEntryBasicBlock(LLVMValueRef Fn)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetEntryBasicBlock(@NativeType("LLVMValueRef") long Fn) {
        return $.GetEntryBasicBlock(Fn);
    }

    // --- [ LLVMInsertExistingBasicBlockAfterInsertBlock ] ---

    /** {@code void LLVMInsertExistingBasicBlockAfterInsertBlock(LLVMBuilderRef Builder, LLVMBasicBlockRef BB)} */
    public static void LLVMInsertExistingBasicBlockAfterInsertBlock(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMBasicBlockRef") long BB) {
        $.InsertExistingBasicBlockAfterInsertBlock(Builder, BB);
    }

    // --- [ LLVMAppendExistingBasicBlock ] ---

    /** {@code void LLVMAppendExistingBasicBlock(LLVMValueRef Fn, LLVMBasicBlockRef BB)} */
    public static void LLVMAppendExistingBasicBlock(@NativeType("LLVMValueRef") long Fn, @NativeType("LLVMBasicBlockRef") long BB) {
        $.AppendExistingBasicBlock(Fn, BB);
    }

    // --- [ LLVMCreateBasicBlockInContext ] ---

    /** {@code LLVMBasicBlockRef LLVMCreateBasicBlockInContext(LLVMContextRef C, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMCreateBasicBlockInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.CreateBasicBlockInContext(C, memAddress(Name));
    }

    /** {@code LLVMBasicBlockRef LLVMCreateBasicBlockInContext(LLVMContextRef C, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMCreateBasicBlockInContext(@NativeType("LLVMContextRef") long C, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.CreateBasicBlockInContext(C, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAppendBasicBlockInContext ] ---

    /** {@code LLVMBasicBlockRef LLVMAppendBasicBlockInContext(LLVMContextRef C, LLVMValueRef Fn, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMAppendBasicBlockInContext(@NativeType("LLVMContextRef") long C, @NativeType("LLVMValueRef") long Fn, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.AppendBasicBlockInContext(C, Fn, memAddress(Name));
    }

    /** {@code LLVMBasicBlockRef LLVMAppendBasicBlockInContext(LLVMContextRef C, LLVMValueRef Fn, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMAppendBasicBlockInContext(@NativeType("LLVMContextRef") long C, @NativeType("LLVMValueRef") long Fn, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.AppendBasicBlockInContext(C, Fn, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAppendBasicBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMAppendBasicBlock(LLVMValueRef Fn, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMAppendBasicBlock(@NativeType("LLVMValueRef") long Fn, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.AppendBasicBlock(Fn, memAddress(Name));
    }

    /** {@code LLVMBasicBlockRef LLVMAppendBasicBlock(LLVMValueRef Fn, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMAppendBasicBlock(@NativeType("LLVMValueRef") long Fn, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.AppendBasicBlock(Fn, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMInsertBasicBlockInContext ] ---

    /** {@code LLVMBasicBlockRef LLVMInsertBasicBlockInContext(LLVMContextRef C, LLVMBasicBlockRef BB, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMInsertBasicBlockInContext(@NativeType("LLVMContextRef") long C, @NativeType("LLVMBasicBlockRef") long BB, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.InsertBasicBlockInContext(C, BB, memAddress(Name));
    }

    /** {@code LLVMBasicBlockRef LLVMInsertBasicBlockInContext(LLVMContextRef C, LLVMBasicBlockRef BB, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMInsertBasicBlockInContext(@NativeType("LLVMContextRef") long C, @NativeType("LLVMBasicBlockRef") long BB, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.InsertBasicBlockInContext(C, BB, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMInsertBasicBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMInsertBasicBlock(LLVMBasicBlockRef InsertBeforeBB, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMInsertBasicBlock(@NativeType("LLVMBasicBlockRef") long InsertBeforeBB, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.InsertBasicBlock(InsertBeforeBB, memAddress(Name));
    }

    /** {@code LLVMBasicBlockRef LLVMInsertBasicBlock(LLVMBasicBlockRef InsertBeforeBB, char const * Name)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMInsertBasicBlock(@NativeType("LLVMBasicBlockRef") long InsertBeforeBB, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.InsertBasicBlock(InsertBeforeBB, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDeleteBasicBlock ] ---

    /** {@code void LLVMDeleteBasicBlock(LLVMBasicBlockRef BB)} */
    public static void LLVMDeleteBasicBlock(@NativeType("LLVMBasicBlockRef") long BB) {
        $.DeleteBasicBlock(BB);
    }

    // --- [ LLVMRemoveBasicBlockFromParent ] ---

    /** {@code void LLVMRemoveBasicBlockFromParent(LLVMBasicBlockRef BB)} */
    public static void LLVMRemoveBasicBlockFromParent(@NativeType("LLVMBasicBlockRef") long BB) {
        $.RemoveBasicBlockFromParent(BB);
    }

    // --- [ LLVMMoveBasicBlockBefore ] ---

    /** {@code void LLVMMoveBasicBlockBefore(LLVMBasicBlockRef BB, LLVMBasicBlockRef MovePos)} */
    public static void LLVMMoveBasicBlockBefore(@NativeType("LLVMBasicBlockRef") long BB, @NativeType("LLVMBasicBlockRef") long MovePos) {
        $.MoveBasicBlockBefore(BB, MovePos);
    }

    // --- [ LLVMMoveBasicBlockAfter ] ---

    /** {@code void LLVMMoveBasicBlockAfter(LLVMBasicBlockRef BB, LLVMBasicBlockRef MovePos)} */
    public static void LLVMMoveBasicBlockAfter(@NativeType("LLVMBasicBlockRef") long BB, @NativeType("LLVMBasicBlockRef") long MovePos) {
        $.MoveBasicBlockAfter(BB, MovePos);
    }

    // --- [ LLVMGetFirstInstruction ] ---

    /** {@code LLVMValueRef LLVMGetFirstInstruction(LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMValueRef") long LLVMGetFirstInstruction(@NativeType("LLVMBasicBlockRef") long BB) {
        return $.GetFirstInstruction(BB);
    }

    // --- [ LLVMGetLastInstruction ] ---

    /** {@code LLVMValueRef LLVMGetLastInstruction(LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMValueRef") long LLVMGetLastInstruction(@NativeType("LLVMBasicBlockRef") long BB) {
        return $.GetLastInstruction(BB);
    }

    // --- [ LLVMHasMetadata ] ---

    /** {@code int LLVMHasMetadata(LLVMValueRef Val)} */
    public static @NativeType("int") boolean LLVMHasMetadata(@NativeType("LLVMValueRef") long Val) {
        return $.HasMetadata(Val);
    }

    // --- [ LLVMGetMetadata ] ---

    /** {@code LLVMValueRef LLVMGetMetadata(LLVMValueRef Val, unsigned int KindID)} */
    public static @NativeType("LLVMValueRef") long LLVMGetMetadata(@NativeType("LLVMValueRef") long Val, @NativeType("unsigned int") int KindID) {
        return $.GetMetadata(Val, KindID);
    }

    // --- [ LLVMSetMetadata ] ---

    /** {@code void LLVMSetMetadata(LLVMValueRef Val, unsigned int KindID, LLVMValueRef Node)} */
    public static void LLVMSetMetadata(@NativeType("LLVMValueRef") long Val, @NativeType("unsigned int") int KindID, @NativeType("LLVMValueRef") long Node) {
        $.SetMetadata(Val, KindID, Node);
    }

    // --- [ LLVMInstructionGetAllMetadataOtherThanDebugLoc ] ---

    /** {@code LLVMValueMetadataEntry * LLVMInstructionGetAllMetadataOtherThanDebugLoc(LLVMValueRef Instr, size_t * NumEntries)} */
    public static @NativeType("LLVMValueMetadataEntry *") long LLVMInstructionGetAllMetadataOtherThanDebugLoc(@NativeType("LLVMValueRef") long Instr, @NativeType("size_t *") PointerBuffer NumEntries) {
        if (CHECKS) {
            check(NumEntries, 1);
        }
        return $.InstructionGetAllMetadataOtherThanDebugLoc(Instr, memAddress(NumEntries));
    }

    // --- [ LLVMGetInstructionParent ] ---

    /** {@code LLVMBasicBlockRef LLVMGetInstructionParent(LLVMValueRef Inst)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetInstructionParent(@NativeType("LLVMValueRef") long Inst) {
        return $.GetInstructionParent(Inst);
    }

    // --- [ LLVMGetNextInstruction ] ---

    /** {@code LLVMValueRef LLVMGetNextInstruction(LLVMValueRef Inst)} */
    public static @NativeType("LLVMValueRef") long LLVMGetNextInstruction(@NativeType("LLVMValueRef") long Inst) {
        return $.GetNextInstruction(Inst);
    }

    // --- [ LLVMGetPreviousInstruction ] ---

    /** {@code LLVMValueRef LLVMGetPreviousInstruction(LLVMValueRef Inst)} */
    public static @NativeType("LLVMValueRef") long LLVMGetPreviousInstruction(@NativeType("LLVMValueRef") long Inst) {
        return $.GetPreviousInstruction(Inst);
    }

    // --- [ LLVMInstructionRemoveFromParent ] ---

    /** {@code void LLVMInstructionRemoveFromParent(LLVMValueRef Inst)} */
    public static void LLVMInstructionRemoveFromParent(@NativeType("LLVMValueRef") long Inst) {
        $.InstructionRemoveFromParent(Inst);
    }

    // --- [ LLVMInstructionEraseFromParent ] ---

    /** {@code void LLVMInstructionEraseFromParent(LLVMValueRef Inst)} */
    public static void LLVMInstructionEraseFromParent(@NativeType("LLVMValueRef") long Inst) {
        $.InstructionEraseFromParent(Inst);
    }

    // --- [ LLVMDeleteInstruction ] ---

    /** {@code void LLVMDeleteInstruction(LLVMValueRef Inst)} */
    public static void LLVMDeleteInstruction(@NativeType("LLVMValueRef") long Inst) {
        $.DeleteInstruction(Inst);
    }

    // --- [ LLVMGetInstructionOpcode ] ---

    /** {@code LLVMOpcode LLVMGetInstructionOpcode(LLVMValueRef Inst)} */
    public static @NativeType("LLVMOpcode") int LLVMGetInstructionOpcode(@NativeType("LLVMValueRef") long Inst) {
        return $.GetInstructionOpcode(Inst);
    }

    // --- [ LLVMGetICmpPredicate ] ---

    /** {@code LLVMIntPredicate LLVMGetICmpPredicate(LLVMValueRef Inst)} */
    public static @NativeType("LLVMIntPredicate") int LLVMGetICmpPredicate(@NativeType("LLVMValueRef") long Inst) {
        return $.GetICmpPredicate(Inst);
    }

    // --- [ LLVMGetICmpSameSign ] ---

    /** {@code LLVMBool LLVMGetICmpSameSign(LLVMValueRef Inst)} */
    public static @NativeType("LLVMBool") boolean LLVMGetICmpSameSign(@NativeType("LLVMValueRef") long Inst) {
        return $.GetICmpSameSign(Inst);
    }

    // --- [ LLVMSetICmpSameSign ] ---

    /** {@code void LLVMSetICmpSameSign(LLVMValueRef Inst, LLVMBool SameSign)} */
    public static void LLVMSetICmpSameSign(@NativeType("LLVMValueRef") long Inst, @NativeType("LLVMBool") boolean SameSign) {
        $.SetICmpSameSign(Inst, SameSign);
    }

    // --- [ LLVMGetFCmpPredicate ] ---

    /** {@code LLVMRealPredicate LLVMGetFCmpPredicate(LLVMValueRef Inst)} */
    public static @NativeType("LLVMRealPredicate") int LLVMGetFCmpPredicate(@NativeType("LLVMValueRef") long Inst) {
        return $.GetFCmpPredicate(Inst);
    }

    // --- [ LLVMInstructionClone ] ---

    /** {@code LLVMValueRef LLVMInstructionClone(LLVMValueRef Inst)} */
    public static @NativeType("LLVMValueRef") long LLVMInstructionClone(@NativeType("LLVMValueRef") long Inst) {
        return $.InstructionClone(Inst);
    }

    // --- [ LLVMIsATerminatorInst ] ---

    /** {@code LLVMValueRef LLVMIsATerminatorInst(LLVMValueRef Inst)} */
    public static @NativeType("LLVMValueRef") long LLVMIsATerminatorInst(@NativeType("LLVMValueRef") long Inst) {
        return $.IsATerminatorInst(Inst);
    }

    // --- [ LLVMGetFirstDbgRecord ] ---

    /** {@code LLVMDbgRecordRef LLVMGetFirstDbgRecord(LLVMValueRef Inst)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMGetFirstDbgRecord(@NativeType("LLVMValueRef") long Inst) {
        return $.GetFirstDbgRecord(Inst);
    }

    // --- [ LLVMGetLastDbgRecord ] ---

    /** {@code LLVMDbgRecordRef LLVMGetLastDbgRecord(LLVMValueRef Inst)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMGetLastDbgRecord(@NativeType("LLVMValueRef") long Inst) {
        return $.GetLastDbgRecord(Inst);
    }

    // --- [ LLVMGetNextDbgRecord ] ---

    /** {@code LLVMDbgRecordRef LLVMGetNextDbgRecord(LLVMDbgRecordRef DbgRecord)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMGetNextDbgRecord(@NativeType("LLVMDbgRecordRef") long DbgRecord) {
        return $.GetNextDbgRecord(DbgRecord);
    }

    // --- [ LLVMGetPreviousDbgRecord ] ---

    /** {@code LLVMDbgRecordRef LLVMGetPreviousDbgRecord(LLVMDbgRecordRef DbgRecord)} */
    public static @NativeType("LLVMDbgRecordRef") long LLVMGetPreviousDbgRecord(@NativeType("LLVMDbgRecordRef") long DbgRecord) {
        return $.GetPreviousDbgRecord(DbgRecord);
    }

    // --- [ LLVMDbgRecordGetDebugLoc ] ---

    /** {@code LLVMMetadataRef LLVMDbgRecordGetDebugLoc(LLVMDbgRecordRef Rec)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDbgRecordGetDebugLoc(@NativeType("LLVMDbgRecordRef") long Rec) {
        return $.DbgRecordGetDebugLoc(Rec);
    }

    // --- [ LLVMDbgRecordGetKind ] ---

    /** {@code LLVMDbgRecordKind LLVMDbgRecordGetKind(LLVMDbgRecordRef Rec)} */
    public static @NativeType("LLVMDbgRecordKind") int LLVMDbgRecordGetKind(@NativeType("LLVMDbgRecordRef") long Rec) {
        return $.DbgRecordGetKind(Rec);
    }

    // --- [ LLVMDbgVariableRecordGetValue ] ---

    /** {@code LLVMValueRef LLVMDbgVariableRecordGetValue(LLVMDbgRecordRef Rec, unsigned OpIdx)} */
    public static @NativeType("LLVMValueRef") long LLVMDbgVariableRecordGetValue(@NativeType("LLVMDbgRecordRef") long Rec, @NativeType("unsigned") int OpIdx) {
        return $.DbgVariableRecordGetValue(Rec, OpIdx);
    }

    // --- [ LLVMDbgVariableRecordGetVariable ] ---

    /** {@code LLVMMetadataRef LLVMDbgVariableRecordGetVariable(LLVMDbgRecordRef Rec)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDbgVariableRecordGetVariable(@NativeType("LLVMDbgRecordRef") long Rec) {
        return $.DbgVariableRecordGetVariable(Rec);
    }

    // --- [ LLVMDbgVariableRecordGetExpression ] ---

    /** {@code LLVMMetadataRef LLVMDbgVariableRecordGetExpression(LLVMDbgRecordRef Rec)} */
    public static @NativeType("LLVMMetadataRef") long LLVMDbgVariableRecordGetExpression(@NativeType("LLVMDbgRecordRef") long Rec) {
        return $.DbgVariableRecordGetExpression(Rec);
    }

    // --- [ LLVMGetNumArgOperands ] ---

    /** {@code unsigned int LLVMGetNumArgOperands(LLVMValueRef Instr)} */
    public static @NativeType("unsigned int") int LLVMGetNumArgOperands(@NativeType("LLVMValueRef") long Instr) {
        return $.GetNumArgOperands(Instr);
    }

    // --- [ LLVMSetInstructionCallConv ] ---

    /** {@code void LLVMSetInstructionCallConv(LLVMValueRef Instr, unsigned int CC)} */
    public static void LLVMSetInstructionCallConv(@NativeType("LLVMValueRef") long Instr, @NativeType("unsigned int") int CC) {
        $.SetInstructionCallConv(Instr, CC);
    }

    // --- [ LLVMGetInstructionCallConv ] ---

    /** {@code unsigned int LLVMGetInstructionCallConv(LLVMValueRef Instr)} */
    public static @NativeType("unsigned int") int LLVMGetInstructionCallConv(@NativeType("LLVMValueRef") long Instr) {
        return $.GetInstructionCallConv(Instr);
    }

    // --- [ LLVMSetInstrParamAlignment ] ---

    /** {@code void LLVMSetInstrParamAlignment(LLVMValueRef Instr, LLVMAttributeIndex index, unsigned int Align)} */
    public static void LLVMSetInstrParamAlignment(@NativeType("LLVMValueRef") long Instr, @NativeType("LLVMAttributeIndex") int index, @NativeType("unsigned int") int Align) {
        $.SetInstrParamAlignment(Instr, index, Align);
    }

    // --- [ LLVMAddCallSiteAttribute ] ---

    /** {@code void LLVMAddCallSiteAttribute(LLVMValueRef C, LLVMAttributeIndex Idx, LLVMAttributeRef A)} */
    public static void LLVMAddCallSiteAttribute(@NativeType("LLVMValueRef") long C, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("LLVMAttributeRef") long A) {
        $.AddCallSiteAttribute(C, Idx, A);
    }

    // --- [ LLVMGetCallSiteAttributeCount ] ---

    /** {@code unsigned int LLVMGetCallSiteAttributeCount(LLVMValueRef C, LLVMAttributeIndex Idx)} */
    public static @NativeType("unsigned int") int LLVMGetCallSiteAttributeCount(@NativeType("LLVMValueRef") long C, @NativeType("LLVMAttributeIndex") int Idx) {
        return $.GetCallSiteAttributeCount(C, Idx);
    }

    // --- [ LLVMGetCallSiteAttributes ] ---

    /** {@code void LLVMGetCallSiteAttributes(LLVMValueRef C, LLVMAttributeIndex Idx, LLVMAttributeRef * Attrs)} */
    public static void LLVMGetCallSiteAttributes(@NativeType("LLVMValueRef") long C, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("LLVMAttributeRef *") PointerBuffer Attrs) {
        if (CHECKS) {
            if (DEBUG) {
                check(Attrs, LLVMGetCallSiteAttributeCount(C, Idx));
            }
        }
        $.GetCallSiteAttributes(C, Idx, memAddress(Attrs));
    }

    // --- [ LLVMGetCallSiteEnumAttribute ] ---

    /** {@code LLVMAttributeRef LLVMGetCallSiteEnumAttribute(LLVMValueRef C, LLVMAttributeIndex Idx, unsigned int KindID)} */
    public static @NativeType("LLVMAttributeRef") long LLVMGetCallSiteEnumAttribute(@NativeType("LLVMValueRef") long C, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("unsigned int") int KindID) {
        return $.GetCallSiteEnumAttribute(C, Idx, KindID);
    }

    // --- [ LLVMGetCallSiteStringAttribute ] ---

    /** {@code LLVMAttributeRef LLVMGetCallSiteStringAttribute(LLVMValueRef C, LLVMAttributeIndex Idx, char const * K, unsigned int KLen)} */
    public static @NativeType("LLVMAttributeRef") long LLVMGetCallSiteStringAttribute(@NativeType("LLVMValueRef") long C, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("char const *") ByteBuffer K) {
        return $.GetCallSiteStringAttribute(C, Idx, memAddress(K), K.remaining());
    }

    /** {@code LLVMAttributeRef LLVMGetCallSiteStringAttribute(LLVMValueRef C, LLVMAttributeIndex Idx, char const * K, unsigned int KLen)} */
    public static @NativeType("LLVMAttributeRef") long LLVMGetCallSiteStringAttribute(@NativeType("LLVMValueRef") long C, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("char const *") CharSequence K) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var KEncodedLength = stack.nUTF8(K, false);
            var KEncoded = stack.getPointerAddress();
            return $.GetCallSiteStringAttribute(C, Idx, KEncoded, KEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMRemoveCallSiteEnumAttribute ] ---

    /** {@code void LLVMRemoveCallSiteEnumAttribute(LLVMValueRef C, LLVMAttributeIndex Idx, unsigned int KindID)} */
    public static void LLVMRemoveCallSiteEnumAttribute(@NativeType("LLVMValueRef") long C, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("unsigned int") int KindID) {
        $.RemoveCallSiteEnumAttribute(C, Idx, KindID);
    }

    // --- [ LLVMRemoveCallSiteStringAttribute ] ---

    /** {@code void LLVMRemoveCallSiteStringAttribute(LLVMValueRef C, LLVMAttributeIndex Idx, char const * K, unsigned int KLen)} */
    public static void LLVMRemoveCallSiteStringAttribute(@NativeType("LLVMValueRef") long C, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("char const *") ByteBuffer K) {
        $.RemoveCallSiteStringAttribute(C, Idx, memAddress(K), K.remaining());
    }

    /** {@code void LLVMRemoveCallSiteStringAttribute(LLVMValueRef C, LLVMAttributeIndex Idx, char const * K, unsigned int KLen)} */
    public static void LLVMRemoveCallSiteStringAttribute(@NativeType("LLVMValueRef") long C, @NativeType("LLVMAttributeIndex") int Idx, @NativeType("char const *") CharSequence K) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var KEncodedLength = stack.nUTF8(K, false);
            var KEncoded = stack.getPointerAddress();
            $.RemoveCallSiteStringAttribute(C, Idx, KEncoded, KEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetCalledFunctionType ] ---

    /** {@code LLVMTypeRef LLVMGetCalledFunctionType(LLVMValueRef C)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetCalledFunctionType(@NativeType("LLVMValueRef") long C) {
        return $.GetCalledFunctionType(C);
    }

    // --- [ LLVMGetCalledValue ] ---

    /** {@code LLVMValueRef LLVMGetCalledValue(LLVMValueRef Instr)} */
    public static @NativeType("LLVMValueRef") long LLVMGetCalledValue(@NativeType("LLVMValueRef") long Instr) {
        return $.GetCalledValue(Instr);
    }

    // --- [ LLVMGetNumOperandBundles ] ---

    /** {@code unsigned LLVMGetNumOperandBundles(LLVMValueRef C)} */
    public static @NativeType("unsigned") int LLVMGetNumOperandBundles(@NativeType("LLVMValueRef") long C) {
        return $.GetNumOperandBundles(C);
    }

    // --- [ LLVMGetOperandBundleAtIndex ] ---

    /** {@code LLVMOperandBundleRef LLVMGetOperandBundleAtIndex(LLVMValueRef C, unsigned Index)} */
    public static @NativeType("LLVMOperandBundleRef") long LLVMGetOperandBundleAtIndex(@NativeType("LLVMValueRef") long C, @NativeType("unsigned") int Index) {
        return $.GetOperandBundleAtIndex(C, Index);
    }

    // --- [ LLVMIsTailCall ] ---

    /** {@code LLVMBool LLVMIsTailCall(LLVMValueRef CallInst)} */
    public static @NativeType("LLVMBool") boolean LLVMIsTailCall(@NativeType("LLVMValueRef") long CallInst) {
        return $.IsTailCall(CallInst);
    }

    // --- [ LLVMSetTailCall ] ---

    /** {@code void LLVMSetTailCall(LLVMValueRef CallInst, LLVMBool IsTailCall)} */
    public static void LLVMSetTailCall(@NativeType("LLVMValueRef") long CallInst, @NativeType("LLVMBool") boolean IsTailCall) {
        $.SetTailCall(CallInst, IsTailCall);
    }

    // --- [ LLVMGetTailCallKind ] ---

    /** {@code LLVMTailCallKind LLVMGetTailCallKind(LLVMValueRef CallInst)} */
    public static @NativeType("LLVMTailCallKind") int LLVMGetTailCallKind(@NativeType("LLVMValueRef") long CallInst) {
        return $.GetTailCallKind(CallInst);
    }

    // --- [ LLVMSetTailCallKind ] ---

    /** {@code void LLVMSetTailCallKind(LLVMValueRef CallInst, LLVMTailCallKind kind)} */
    public static void LLVMSetTailCallKind(@NativeType("LLVMValueRef") long CallInst, @NativeType("LLVMTailCallKind") int kind) {
        $.SetTailCallKind(CallInst, kind);
    }

    // --- [ LLVMGetNormalDest ] ---

    /** {@code LLVMBasicBlockRef LLVMGetNormalDest(LLVMValueRef InvokeInst)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetNormalDest(@NativeType("LLVMValueRef") long InvokeInst) {
        return $.GetNormalDest(InvokeInst);
    }

    // --- [ LLVMGetUnwindDest ] ---

    /** {@code LLVMBasicBlockRef LLVMGetUnwindDest(LLVMValueRef InvokeInst)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetUnwindDest(@NativeType("LLVMValueRef") long InvokeInst) {
        return $.GetUnwindDest(InvokeInst);
    }

    // --- [ LLVMSetNormalDest ] ---

    /** {@code void LLVMSetNormalDest(LLVMValueRef InvokeInst, LLVMBasicBlockRef B)} */
    public static void LLVMSetNormalDest(@NativeType("LLVMValueRef") long InvokeInst, @NativeType("LLVMBasicBlockRef") long B) {
        $.SetNormalDest(InvokeInst, B);
    }

    // --- [ LLVMSetUnwindDest ] ---

    /** {@code void LLVMSetUnwindDest(LLVMValueRef InvokeInst, LLVMBasicBlockRef B)} */
    public static void LLVMSetUnwindDest(@NativeType("LLVMValueRef") long InvokeInst, @NativeType("LLVMBasicBlockRef") long B) {
        $.SetUnwindDest(InvokeInst, B);
    }

    // --- [ LLVMGetCallBrDefaultDest ] ---

    /** {@code LLVMBasicBlockRef LLVMGetCallBrDefaultDest(LLVMValueRef CallBr)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetCallBrDefaultDest(@NativeType("LLVMValueRef") long CallBr) {
        return $.GetCallBrDefaultDest(CallBr);
    }

    // --- [ LLVMGetCallBrNumIndirectDests ] ---

    /** {@code unsigned LLVMGetCallBrNumIndirectDests(LLVMValueRef CallBr)} */
    public static @NativeType("unsigned") int LLVMGetCallBrNumIndirectDests(@NativeType("LLVMValueRef") long CallBr) {
        return $.GetCallBrNumIndirectDests(CallBr);
    }

    // --- [ LLVMGetCallBrIndirectDest ] ---

    /** {@code LLVMBasicBlockRef LLVMGetCallBrIndirectDest(LLVMValueRef CallBr, unsigned Idx)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetCallBrIndirectDest(@NativeType("LLVMValueRef") long CallBr, @NativeType("unsigned") int Idx) {
        return $.GetCallBrIndirectDest(CallBr, Idx);
    }

    // --- [ LLVMGetNumSuccessors ] ---

    /** {@code unsigned int LLVMGetNumSuccessors(LLVMValueRef Term)} */
    public static @NativeType("unsigned int") int LLVMGetNumSuccessors(@NativeType("LLVMValueRef") long Term) {
        return $.GetNumSuccessors(Term);
    }

    // --- [ LLVMGetSuccessor ] ---

    /** {@code LLVMBasicBlockRef LLVMGetSuccessor(LLVMValueRef Term, unsigned int i)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetSuccessor(@NativeType("LLVMValueRef") long Term, @NativeType("unsigned int") int i) {
        return $.GetSuccessor(Term, i);
    }

    // --- [ LLVMSetSuccessor ] ---

    /** {@code void LLVMSetSuccessor(LLVMValueRef Term, unsigned int i, LLVMBasicBlockRef block)} */
    public static void LLVMSetSuccessor(@NativeType("LLVMValueRef") long Term, @NativeType("unsigned int") int i, @NativeType("LLVMBasicBlockRef") long block) {
        $.SetSuccessor(Term, i, block);
    }

    // --- [ LLVMIsConditional ] ---

    /** {@code LLVMBool LLVMIsConditional(LLVMValueRef Branch)} */
    public static @NativeType("LLVMBool") boolean LLVMIsConditional(@NativeType("LLVMValueRef") long Branch) {
        return $.IsConditional(Branch);
    }

    // --- [ LLVMGetCondition ] ---

    /** {@code LLVMValueRef LLVMGetCondition(LLVMValueRef Branch)} */
    public static @NativeType("LLVMValueRef") long LLVMGetCondition(@NativeType("LLVMValueRef") long Branch) {
        return $.GetCondition(Branch);
    }

    // --- [ LLVMSetCondition ] ---

    /** {@code void LLVMSetCondition(LLVMValueRef Branch, LLVMValueRef Cond)} */
    public static void LLVMSetCondition(@NativeType("LLVMValueRef") long Branch, @NativeType("LLVMValueRef") long Cond) {
        $.SetCondition(Branch, Cond);
    }

    // --- [ LLVMGetSwitchDefaultDest ] ---

    /** {@code LLVMBasicBlockRef LLVMGetSwitchDefaultDest(LLVMValueRef SwitchInstr)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetSwitchDefaultDest(@NativeType("LLVMValueRef") long SwitchInstr) {
        return $.GetSwitchDefaultDest(SwitchInstr);
    }

    // --- [ LLVMGetSwitchCaseValue ] ---

    /** {@code LLVMValueRef LLVMGetSwitchCaseValue(LLVMValueRef SwitchInstr, unsigned i)} */
    public static @NativeType("LLVMValueRef") long LLVMGetSwitchCaseValue(@NativeType("LLVMValueRef") long SwitchInstr, @NativeType("unsigned") int i) {
        return $.GetSwitchCaseValue(SwitchInstr, i);
    }

    // --- [ LLVMSetSwitchCaseValue ] ---

    /** {@code void LLVMSetSwitchCaseValue(LLVMValueRef SwitchInstr, unsigned i, LLVMValueRef CaseValue)} */
    public static void LLVMSetSwitchCaseValue(@NativeType("LLVMValueRef") long SwitchInstr, @NativeType("unsigned") int i, @NativeType("LLVMValueRef") long CaseValue) {
        $.SetSwitchCaseValue(SwitchInstr, i, CaseValue);
    }

    // --- [ LLVMGetAllocatedType ] ---

    /** {@code LLVMTypeRef LLVMGetAllocatedType(LLVMValueRef Alloca)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetAllocatedType(@NativeType("LLVMValueRef") long Alloca) {
        return $.GetAllocatedType(Alloca);
    }

    // --- [ LLVMIsInBounds ] ---

    /** {@code LLVMBool LLVMIsInBounds(LLVMValueRef GEP)} */
    public static @NativeType("LLVMBool") boolean LLVMIsInBounds(@NativeType("LLVMValueRef") long GEP) {
        return $.IsInBounds(GEP);
    }

    // --- [ LLVMSetIsInBounds ] ---

    /** {@code void LLVMSetIsInBounds(LLVMValueRef GEP, LLVMBool InBounds)} */
    public static void LLVMSetIsInBounds(@NativeType("LLVMValueRef") long GEP, @NativeType("LLVMBool") boolean InBounds) {
        $.SetIsInBounds(GEP, InBounds);
    }

    // --- [ LLVMGetGEPSourceElementType ] ---

    /** {@code LLVMTypeRef LLVMGetGEPSourceElementType(LLVMValueRef GEP)} */
    public static @NativeType("LLVMTypeRef") long LLVMGetGEPSourceElementType(@NativeType("LLVMValueRef") long GEP) {
        return $.GetGEPSourceElementType(GEP);
    }

    // --- [ LLVMGEPGetNoWrapFlags ] ---

    /** {@code LLVMGEPNoWrapFlags LLVMGEPGetNoWrapFlags(LLVMValueRef GEP)} */
    public static @NativeType("LLVMGEPNoWrapFlags") int LLVMGEPGetNoWrapFlags(@NativeType("LLVMValueRef") long GEP) {
        return $.GEPGetNoWrapFlags(GEP);
    }

    // --- [ LLVMGEPSetNoWrapFlags ] ---

    /** {@code void LLVMGEPSetNoWrapFlags(LLVMValueRef GEP, LLVMGEPNoWrapFlags NoWrapFlags)} */
    public static void LLVMGEPSetNoWrapFlags(@NativeType("LLVMValueRef") long GEP, @NativeType("LLVMGEPNoWrapFlags") int NoWrapFlags) {
        $.GEPSetNoWrapFlags(GEP, NoWrapFlags);
    }

    // --- [ LLVMAddIncoming ] ---

    /** {@code void LLVMAddIncoming(LLVMValueRef PhiNode, LLVMValueRef * IncomingValues, LLVMBasicBlockRef * IncomingBlocks, unsigned int Count)} */
    public static void LLVMAddIncoming(@NativeType("LLVMValueRef") long PhiNode, @NativeType("LLVMValueRef *") PointerBuffer IncomingValues, @NativeType("LLVMBasicBlockRef *") PointerBuffer IncomingBlocks) {
        if (CHECKS) {
            check(IncomingBlocks, IncomingValues.remaining());
        }
        $.AddIncoming(PhiNode, memAddress(IncomingValues), memAddress(IncomingBlocks), IncomingValues.remaining());
    }

    // --- [ LLVMCountIncoming ] ---

    /** {@code unsigned int LLVMCountIncoming(LLVMValueRef PhiNode)} */
    public static @NativeType("unsigned int") int LLVMCountIncoming(@NativeType("LLVMValueRef") long PhiNode) {
        return $.CountIncoming(PhiNode);
    }

    // --- [ LLVMGetIncomingValue ] ---

    /** {@code LLVMValueRef LLVMGetIncomingValue(LLVMValueRef PhiNode, unsigned int Index)} */
    public static @NativeType("LLVMValueRef") long LLVMGetIncomingValue(@NativeType("LLVMValueRef") long PhiNode, @NativeType("unsigned int") int Index) {
        return $.GetIncomingValue(PhiNode, Index);
    }

    // --- [ LLVMGetIncomingBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMGetIncomingBlock(LLVMValueRef PhiNode, unsigned int Index)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetIncomingBlock(@NativeType("LLVMValueRef") long PhiNode, @NativeType("unsigned int") int Index) {
        return $.GetIncomingBlock(PhiNode, Index);
    }

    // --- [ LLVMGetNumIndices ] ---

    /** {@code unsigned int LLVMGetNumIndices(LLVMValueRef Inst)} */
    public static @NativeType("unsigned int") int LLVMGetNumIndices(@NativeType("LLVMValueRef") long Inst) {
        return $.GetNumIndices(Inst);
    }

    // --- [ LLVMGetIndices ] ---

    /** {@code unsigned int const * LLVMGetIndices(LLVMValueRef Inst)} */
    public static @NativeType("unsigned int const *") IntBuffer LLVMGetIndices(@NativeType("LLVMValueRef") long Inst, @NativeType("unsigned int") int Count) {
        var __result = $.GetIndices(Inst);
        return memIntBuffer(__result, Count);
    }

    // --- [ LLVMCreateBuilderInContext ] ---

    /** {@code LLVMBuilderRef LLVMCreateBuilderInContext(LLVMContextRef C)} */
    public static @NativeType("LLVMBuilderRef") long LLVMCreateBuilderInContext(@NativeType("LLVMContextRef") long C) {
        return $.CreateBuilderInContext(C);
    }

    // --- [ LLVMCreateBuilder ] ---

    /** {@code LLVMBuilderRef LLVMCreateBuilder(void)} */
    public static @NativeType("LLVMBuilderRef") long LLVMCreateBuilder() {
        return $.CreateBuilder();
    }

    // --- [ LLVMPositionBuilder ] ---

    /** {@code void LLVMPositionBuilder(LLVMBuilderRef Builder, LLVMBasicBlockRef Block, LLVMValueRef Instr)} */
    public static void LLVMPositionBuilder(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMBasicBlockRef") long Block, @NativeType("LLVMValueRef") long Instr) {
        $.PositionBuilder(Builder, Block, Instr);
    }

    // --- [ LLVMPositionBuilderBeforeDbgRecords ] ---

    /** {@code void LLVMPositionBuilderBeforeDbgRecords(LLVMBuilderRef Builder, LLVMBasicBlockRef Block, LLVMValueRef Instr)} */
    public static void LLVMPositionBuilderBeforeDbgRecords(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMBasicBlockRef") long Block, @NativeType("LLVMValueRef") long Instr) {
        $.PositionBuilderBeforeDbgRecords(Builder, Block, Instr);
    }

    // --- [ LLVMPositionBuilderBefore ] ---

    /** {@code void LLVMPositionBuilderBefore(LLVMBuilderRef Builder, LLVMValueRef Instr)} */
    public static void LLVMPositionBuilderBefore(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Instr) {
        $.PositionBuilderBefore(Builder, Instr);
    }

    // --- [ LLVMPositionBuilderBeforeInstrAndDbgRecords ] ---

    /** {@code void LLVMPositionBuilderBeforeInstrAndDbgRecords(LLVMBuilderRef Builder, LLVMValueRef Instr)} */
    public static void LLVMPositionBuilderBeforeInstrAndDbgRecords(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Instr) {
        $.PositionBuilderBeforeInstrAndDbgRecords(Builder, Instr);
    }

    // --- [ LLVMPositionBuilderAtEnd ] ---

    /** {@code void LLVMPositionBuilderAtEnd(LLVMBuilderRef Builder, LLVMBasicBlockRef Block)} */
    public static void LLVMPositionBuilderAtEnd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMBasicBlockRef") long Block) {
        $.PositionBuilderAtEnd(Builder, Block);
    }

    // --- [ LLVMGetInsertBlock ] ---

    /** {@code LLVMBasicBlockRef LLVMGetInsertBlock(LLVMBuilderRef Builder)} */
    public static @NativeType("LLVMBasicBlockRef") long LLVMGetInsertBlock(@NativeType("LLVMBuilderRef") long Builder) {
        return $.GetInsertBlock(Builder);
    }

    // --- [ LLVMClearInsertionPosition ] ---

    /** {@code void LLVMClearInsertionPosition(LLVMBuilderRef Builder)} */
    public static void LLVMClearInsertionPosition(@NativeType("LLVMBuilderRef") long Builder) {
        $.ClearInsertionPosition(Builder);
    }

    // --- [ LLVMInsertIntoBuilder ] ---

    /** {@code void LLVMInsertIntoBuilder(LLVMBuilderRef Builder, LLVMValueRef Instr)} */
    public static void LLVMInsertIntoBuilder(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Instr) {
        $.InsertIntoBuilder(Builder, Instr);
    }

    // --- [ LLVMInsertIntoBuilderWithName ] ---

    /** {@code void LLVMInsertIntoBuilderWithName(LLVMBuilderRef Builder, LLVMValueRef Instr, char const * Name)} */
    public static void LLVMInsertIntoBuilderWithName(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Instr, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        $.InsertIntoBuilderWithName(Builder, Instr, memAddress(Name));
    }

    /** {@code void LLVMInsertIntoBuilderWithName(LLVMBuilderRef Builder, LLVMValueRef Instr, char const * Name)} */
    public static void LLVMInsertIntoBuilderWithName(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Instr, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            $.InsertIntoBuilderWithName(Builder, Instr, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMDisposeBuilder ] ---

    /** {@code void LLVMDisposeBuilder(LLVMBuilderRef Builder)} */
    public static void LLVMDisposeBuilder(@NativeType("LLVMBuilderRef") long Builder) {
        $.DisposeBuilder(Builder);
    }

    // --- [ LLVMGetCurrentDebugLocation2 ] ---

    /** {@code LLVMMetadataRef LLVMGetCurrentDebugLocation2(LLVMBuilderRef Builder)} */
    public static @NativeType("LLVMMetadataRef") long LLVMGetCurrentDebugLocation2(@NativeType("LLVMBuilderRef") long Builder) {
        return $.GetCurrentDebugLocation2(Builder);
    }

    // --- [ LLVMSetCurrentDebugLocation2 ] ---

    /** {@code void LLVMSetCurrentDebugLocation2(LLVMBuilderRef Builder, LLVMMetadataRef Loc)} */
    public static void LLVMSetCurrentDebugLocation2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long Loc) {
        $.SetCurrentDebugLocation2(Builder, Loc);
    }

    // --- [ LLVMSetInstDebugLocation ] ---

    /** {@code void LLVMSetInstDebugLocation(LLVMBuilderRef Builder, LLVMValueRef Inst)} */
    public static void LLVMSetInstDebugLocation(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Inst) {
        $.SetInstDebugLocation(Builder, Inst);
    }

    // --- [ LLVMAddMetadataToInst ] ---

    /** {@code void LLVMAddMetadataToInst(LLVMBuilderRef Builder, LLVMValueRef Inst)} */
    public static void LLVMAddMetadataToInst(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Inst) {
        $.AddMetadataToInst(Builder, Inst);
    }

    // --- [ LLVMBuilderGetDefaultFPMathTag ] ---

    /** {@code LLVMMetadataRef LLVMBuilderGetDefaultFPMathTag(LLVMBuilderRef Builder)} */
    public static @NativeType("LLVMMetadataRef") long LLVMBuilderGetDefaultFPMathTag(@NativeType("LLVMBuilderRef") long Builder) {
        return $.BuilderGetDefaultFPMathTag(Builder);
    }

    // --- [ LLVMBuilderSetDefaultFPMathTag ] ---

    /** {@code void LLVMBuilderSetDefaultFPMathTag(LLVMBuilderRef Builder, LLVMMetadataRef FPMathTag)} */
    public static void LLVMBuilderSetDefaultFPMathTag(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMMetadataRef") long FPMathTag) {
        $.BuilderSetDefaultFPMathTag(Builder, FPMathTag);
    }

    // --- [ LLVMGetBuilderContext ] ---

    /** {@code LLVMContextRef LLVMGetBuilderContext(LLVMBuilderRef Builder)} */
    public static @NativeType("LLVMContextRef") long LLVMGetBuilderContext(@NativeType("LLVMBuilderRef") long Builder) {
        return $.GetBuilderContext(Builder);
    }

    // --- [ LLVMSetCurrentDebugLocation ] ---

    /** {@code void LLVMSetCurrentDebugLocation(LLVMBuilderRef Builder, LLVMValueRef L)} */
    public static void LLVMSetCurrentDebugLocation(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long L) {
        $.SetCurrentDebugLocation(Builder, L);
    }

    // --- [ LLVMGetCurrentDebugLocation ] ---

    /** {@code LLVMValueRef LLVMGetCurrentDebugLocation(LLVMBuilderRef Builder)} */
    public static @NativeType("LLVMValueRef") long LLVMGetCurrentDebugLocation(@NativeType("LLVMBuilderRef") long Builder) {
        return $.GetCurrentDebugLocation(Builder);
    }

    // --- [ LLVMBuildRetVoid ] ---

    /** {@code LLVMValueRef LLVMBuildRetVoid(LLVMBuilderRef Builder)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildRetVoid(@NativeType("LLVMBuilderRef") long Builder) {
        return $.BuildRetVoid(Builder);
    }

    // --- [ LLVMBuildRet ] ---

    /** {@code LLVMValueRef LLVMBuildRet(LLVMBuilderRef Builder, LLVMValueRef V)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildRet(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V) {
        return $.BuildRet(Builder, V);
    }

    // --- [ LLVMBuildAggregateRet ] ---

    /** {@code LLVMValueRef LLVMBuildAggregateRet(LLVMBuilderRef Builder, LLVMValueRef * RetVals, unsigned int N)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAggregateRet(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef *") PointerBuffer RetVals) {
        return $.BuildAggregateRet(Builder, memAddress(RetVals), RetVals.remaining());
    }

    // --- [ LLVMBuildBr ] ---

    /** {@code LLVMValueRef LLVMBuildBr(LLVMBuilderRef Builder, LLVMBasicBlockRef Dest)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildBr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMBasicBlockRef") long Dest) {
        return $.BuildBr(Builder, Dest);
    }

    // --- [ LLVMBuildCondBr ] ---

    /** {@code LLVMValueRef LLVMBuildCondBr(LLVMBuilderRef Builder, LLVMValueRef If, LLVMBasicBlockRef Then, LLVMBasicBlockRef Else)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCondBr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long If, @NativeType("LLVMBasicBlockRef") long Then, @NativeType("LLVMBasicBlockRef") long Else) {
        return $.BuildCondBr(Builder, If, Then, Else);
    }

    // --- [ LLVMBuildSwitch ] ---

    /** {@code LLVMValueRef LLVMBuildSwitch(LLVMBuilderRef Builder, LLVMValueRef V, LLVMBasicBlockRef Else, unsigned int NumCases)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSwitch(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V, @NativeType("LLVMBasicBlockRef") long Else, @NativeType("unsigned int") int NumCases) {
        return $.BuildSwitch(Builder, V, Else, NumCases);
    }

    // --- [ LLVMBuildIndirectBr ] ---

    /** {@code LLVMValueRef LLVMBuildIndirectBr(LLVMBuilderRef B, LLVMValueRef Addr, unsigned int NumDests)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIndirectBr(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Addr, @NativeType("unsigned int") int NumDests) {
        return $.BuildIndirectBr(B, Addr, NumDests);
    }

    // --- [ LLVMBuildCallBr ] ---

    /** {@code LLVMValueRef LLVMBuildCallBr(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMBasicBlockRef DefaultDest, LLVMBasicBlockRef * IndirectDests, unsigned NumIndirectDests, LLVMValueRef * Args, unsigned NumArgs, LLVMOperandBundleRef * Bundles, unsigned NumBundles, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCallBr(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMBasicBlockRef") long DefaultDest, @NativeType("LLVMBasicBlockRef *") PointerBuffer IndirectDests, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMOperandBundleRef *") PointerBuffer Bundles, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildCallBr(B, Ty, Fn, DefaultDest, memAddress(IndirectDests), IndirectDests.remaining(), memAddress(Args), Args.remaining(), memAddress(Bundles), Bundles.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildCallBr(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMBasicBlockRef DefaultDest, LLVMBasicBlockRef * IndirectDests, unsigned NumIndirectDests, LLVMValueRef * Args, unsigned NumArgs, LLVMOperandBundleRef * Bundles, unsigned NumBundles, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCallBr(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMBasicBlockRef") long DefaultDest, @NativeType("LLVMBasicBlockRef *") PointerBuffer IndirectDests, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMOperandBundleRef *") PointerBuffer Bundles, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildCallBr(B, Ty, Fn, DefaultDest, memAddress(IndirectDests), IndirectDests.remaining(), memAddress(Args), Args.remaining(), memAddress(Bundles), Bundles.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildInvoke ] ---

    /** {@code LLVMValueRef LLVMBuildInvoke(LLVMBuilderRef Builder, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, LLVMBasicBlockRef Then, LLVMBasicBlockRef Catch, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildInvoke(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMBasicBlockRef") long Then, @NativeType("LLVMBasicBlockRef") long Catch, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildInvoke(Builder, Fn, memAddress(Args), Args.remaining(), Then, Catch, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildInvoke(LLVMBuilderRef Builder, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, LLVMBasicBlockRef Then, LLVMBasicBlockRef Catch, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildInvoke(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMBasicBlockRef") long Then, @NativeType("LLVMBasicBlockRef") long Catch, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildInvoke(Builder, Fn, memAddress(Args), Args.remaining(), Then, Catch, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildInvoke2 ] ---

    /** {@code LLVMValueRef LLVMBuildInvoke2(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, LLVMBasicBlockRef Then, LLVMBasicBlockRef Catch, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInvoke2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMBasicBlockRef") long Then, @NativeType("LLVMBasicBlockRef") long Catch, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildInvoke2(Builder, Ty, Fn, memAddress(Args), Args.remaining(), Then, Catch, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildInvoke2(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, LLVMBasicBlockRef Then, LLVMBasicBlockRef Catch, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInvoke2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMBasicBlockRef") long Then, @NativeType("LLVMBasicBlockRef") long Catch, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildInvoke2(Builder, Ty, Fn, memAddress(Args), Args.remaining(), Then, Catch, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildInvokeWithOperandBundles ] ---

    /** {@code LLVMValueRef LLVMBuildInvokeWithOperandBundles(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMValueRef * Args, unsigned NumArgs, LLVMBasicBlockRef Then, LLVMBasicBlockRef Catch, LLVMOperandBundleRef * Bundles, unsigned NumBundles, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInvokeWithOperandBundles(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMBasicBlockRef") long Then, @NativeType("LLVMBasicBlockRef") long Catch, @NativeType("LLVMOperandBundleRef *") PointerBuffer Bundles, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildInvokeWithOperandBundles(Builder, Ty, Fn, memAddress(Args), Args.remaining(), Then, Catch, memAddress(Bundles), Bundles.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildInvokeWithOperandBundles(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMValueRef * Args, unsigned NumArgs, LLVMBasicBlockRef Then, LLVMBasicBlockRef Catch, LLVMOperandBundleRef * Bundles, unsigned NumBundles, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInvokeWithOperandBundles(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMBasicBlockRef") long Then, @NativeType("LLVMBasicBlockRef") long Catch, @NativeType("LLVMOperandBundleRef *") PointerBuffer Bundles, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildInvokeWithOperandBundles(Builder, Ty, Fn, memAddress(Args), Args.remaining(), Then, Catch, memAddress(Bundles), Bundles.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildUnreachable ] ---

    /** {@code LLVMValueRef LLVMBuildUnreachable(LLVMBuilderRef Builder)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildUnreachable(@NativeType("LLVMBuilderRef") long Builder) {
        return $.BuildUnreachable(Builder);
    }

    // --- [ LLVMBuildResume ] ---

    /** {@code LLVMValueRef LLVMBuildResume(LLVMBuilderRef B, LLVMValueRef Exn)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildResume(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Exn) {
        return $.BuildResume(B, Exn);
    }

    // --- [ LLVMBuildLandingPad ] ---

    /** {@code LLVMValueRef LLVMBuildLandingPad(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef PersFn, unsigned int NumClauses, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildLandingPad(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long PersFn, @NativeType("unsigned int") int NumClauses, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildLandingPad(B, Ty, PersFn, NumClauses, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildLandingPad(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef PersFn, unsigned int NumClauses, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildLandingPad(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long PersFn, @NativeType("unsigned int") int NumClauses, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildLandingPad(B, Ty, PersFn, NumClauses, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildCleanupRet ] ---

    /** {@code LLVMValueRef LLVMBuildCleanupRet(LLVMBuilderRef B, LLVMValueRef CatchPad, LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCleanupRet(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long CatchPad, @NativeType("LLVMBasicBlockRef") long BB) {
        return $.BuildCleanupRet(B, CatchPad, BB);
    }

    // --- [ LLVMBuildCatchRet ] ---

    /** {@code LLVMValueRef LLVMBuildCatchRet(LLVMBuilderRef B, LLVMValueRef CatchPad, LLVMBasicBlockRef BB)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCatchRet(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long CatchPad, @NativeType("LLVMBasicBlockRef") long BB) {
        return $.BuildCatchRet(B, CatchPad, BB);
    }

    // --- [ LLVMBuildCatchPad ] ---

    /** {@code LLVMValueRef LLVMBuildCatchPad(LLVMBuilderRef B, LLVMValueRef ParentPad, LLVMValueRef * Args, unsigned int NumArgs, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCatchPad(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long ParentPad, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildCatchPad(B, ParentPad, memAddress(Args), Args.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildCatchPad(LLVMBuilderRef B, LLVMValueRef ParentPad, LLVMValueRef * Args, unsigned int NumArgs, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCatchPad(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long ParentPad, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildCatchPad(B, ParentPad, memAddress(Args), Args.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildCleanupPad ] ---

    /** {@code LLVMValueRef LLVMBuildCleanupPad(LLVMBuilderRef B, LLVMValueRef ParentPad, LLVMValueRef * Args, unsigned int NumArgs, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCleanupPad(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long ParentPad, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildCleanupPad(B, ParentPad, memAddress(Args), Args.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildCleanupPad(LLVMBuilderRef B, LLVMValueRef ParentPad, LLVMValueRef * Args, unsigned int NumArgs, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCleanupPad(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long ParentPad, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildCleanupPad(B, ParentPad, memAddress(Args), Args.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildCatchSwitch ] ---

    /** {@code LLVMValueRef LLVMBuildCatchSwitch(LLVMBuilderRef B, LLVMValueRef ParentPad, LLVMBasicBlockRef UnwindBB, unsigned int NumHandlers, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCatchSwitch(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long ParentPad, @NativeType("LLVMBasicBlockRef") long UnwindBB, @NativeType("unsigned int") int NumHandlers, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildCatchSwitch(B, ParentPad, UnwindBB, NumHandlers, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildCatchSwitch(LLVMBuilderRef B, LLVMValueRef ParentPad, LLVMBasicBlockRef UnwindBB, unsigned int NumHandlers, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCatchSwitch(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long ParentPad, @NativeType("LLVMBasicBlockRef") long UnwindBB, @NativeType("unsigned int") int NumHandlers, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildCatchSwitch(B, ParentPad, UnwindBB, NumHandlers, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAddCase ] ---

    /** {@code void LLVMAddCase(LLVMValueRef Switch, LLVMValueRef OnVal, LLVMBasicBlockRef Dest)} */
    public static void LLVMAddCase(@NativeType("LLVMValueRef") long Switch, @NativeType("LLVMValueRef") long OnVal, @NativeType("LLVMBasicBlockRef") long Dest) {
        $.AddCase(Switch, OnVal, Dest);
    }

    // --- [ LLVMAddDestination ] ---

    /** {@code void LLVMAddDestination(LLVMValueRef IndirectBr, LLVMBasicBlockRef Dest)} */
    public static void LLVMAddDestination(@NativeType("LLVMValueRef") long IndirectBr, @NativeType("LLVMBasicBlockRef") long Dest) {
        $.AddDestination(IndirectBr, Dest);
    }

    // --- [ LLVMGetNumClauses ] ---

    /** {@code unsigned int LLVMGetNumClauses(LLVMValueRef LandingPad)} */
    public static @NativeType("unsigned int") int LLVMGetNumClauses(@NativeType("LLVMValueRef") long LandingPad) {
        return $.GetNumClauses(LandingPad);
    }

    // --- [ LLVMGetClause ] ---

    /** {@code LLVMValueRef LLVMGetClause(LLVMValueRef LandingPad, unsigned int Idx)} */
    public static @NativeType("LLVMValueRef") long LLVMGetClause(@NativeType("LLVMValueRef") long LandingPad, @NativeType("unsigned int") int Idx) {
        return $.GetClause(LandingPad, Idx);
    }

    // --- [ LLVMAddClause ] ---

    /** {@code void LLVMAddClause(LLVMValueRef LandingPad, LLVMValueRef ClauseVal)} */
    public static void LLVMAddClause(@NativeType("LLVMValueRef") long LandingPad, @NativeType("LLVMValueRef") long ClauseVal) {
        $.AddClause(LandingPad, ClauseVal);
    }

    // --- [ LLVMIsCleanup ] ---

    /** {@code LLVMBool LLVMIsCleanup(LLVMValueRef LandingPad)} */
    public static @NativeType("LLVMBool") boolean LLVMIsCleanup(@NativeType("LLVMValueRef") long LandingPad) {
        return $.IsCleanup(LandingPad);
    }

    // --- [ LLVMSetCleanup ] ---

    /** {@code void LLVMSetCleanup(LLVMValueRef LandingPad, LLVMBool Val)} */
    public static void LLVMSetCleanup(@NativeType("LLVMValueRef") long LandingPad, @NativeType("LLVMBool") boolean Val) {
        $.SetCleanup(LandingPad, Val);
    }

    // --- [ LLVMAddHandler ] ---

    /** {@code void LLVMAddHandler(LLVMValueRef CatchSwitch, LLVMBasicBlockRef Dest)} */
    public static void LLVMAddHandler(@NativeType("LLVMValueRef") long CatchSwitch, @NativeType("LLVMBasicBlockRef") long Dest) {
        $.AddHandler(CatchSwitch, Dest);
    }

    // --- [ LLVMGetNumHandlers ] ---

    /** {@code unsigned int LLVMGetNumHandlers(LLVMValueRef CatchSwitch)} */
    public static @NativeType("unsigned int") int LLVMGetNumHandlers(@NativeType("LLVMValueRef") long CatchSwitch) {
        return $.GetNumHandlers(CatchSwitch);
    }

    // --- [ LLVMGetHandlers ] ---

    /** {@code void LLVMGetHandlers(LLVMValueRef CatchSwitch, LLVMBasicBlockRef * Handlers)} */
    public static void LLVMGetHandlers(@NativeType("LLVMValueRef") long CatchSwitch, @NativeType("LLVMBasicBlockRef *") PointerBuffer Handlers) {
        if (CHECKS) {
            if (DEBUG) {
                check(Handlers, LLVMGetNumHandlers(CatchSwitch));
            }
        }
        $.GetHandlers(CatchSwitch, memAddress(Handlers));
    }

    // --- [ LLVMGetArgOperand ] ---

    /** {@code LLVMValueRef LLVMGetArgOperand(LLVMValueRef Funclet, unsigned int i)} */
    public static @NativeType("LLVMValueRef") long LLVMGetArgOperand(@NativeType("LLVMValueRef") long Funclet, @NativeType("unsigned int") int i) {
        return $.GetArgOperand(Funclet, i);
    }

    // --- [ LLVMSetArgOperand ] ---

    /** {@code void LLVMSetArgOperand(LLVMValueRef Funclet, unsigned int i, LLVMValueRef value)} */
    public static void LLVMSetArgOperand(@NativeType("LLVMValueRef") long Funclet, @NativeType("unsigned int") int i, @NativeType("LLVMValueRef") long value) {
        $.SetArgOperand(Funclet, i, value);
    }

    // --- [ LLVMGetParentCatchSwitch ] ---

    /** {@code LLVMValueRef LLVMGetParentCatchSwitch(LLVMValueRef CatchPad)} */
    public static @NativeType("LLVMValueRef") long LLVMGetParentCatchSwitch(@NativeType("LLVMValueRef") long CatchPad) {
        return $.GetParentCatchSwitch(CatchPad);
    }

    // --- [ LLVMSetParentCatchSwitch ] ---

    /** {@code void LLVMSetParentCatchSwitch(LLVMValueRef CatchPad, LLVMValueRef CatchSwitch)} */
    public static void LLVMSetParentCatchSwitch(@NativeType("LLVMValueRef") long CatchPad, @NativeType("LLVMValueRef") long CatchSwitch) {
        $.SetParentCatchSwitch(CatchPad, CatchSwitch);
    }

    // --- [ LLVMBuildAdd ] ---

    /** {@code LLVMValueRef LLVMBuildAdd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAdd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildAdd(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildAdd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAdd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildAdd(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildNSWAdd ] ---

    /** {@code LLVMValueRef LLVMBuildNSWAdd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNSWAdd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNSWAdd(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNSWAdd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNSWAdd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNSWAdd(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildNUWAdd ] ---

    /** {@code LLVMValueRef LLVMBuildNUWAdd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNUWAdd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNUWAdd(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNUWAdd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNUWAdd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNUWAdd(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFAdd ] ---

    /** {@code LLVMValueRef LLVMBuildFAdd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFAdd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFAdd(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFAdd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFAdd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFAdd(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildSub ] ---

    /** {@code LLVMValueRef LLVMBuildSub(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSub(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildSub(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildSub(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSub(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildSub(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildNSWSub ] ---

    /** {@code LLVMValueRef LLVMBuildNSWSub(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNSWSub(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNSWSub(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNSWSub(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNSWSub(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNSWSub(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildNUWSub ] ---

    /** {@code LLVMValueRef LLVMBuildNUWSub(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNUWSub(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNUWSub(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNUWSub(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNUWSub(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNUWSub(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFSub ] ---

    /** {@code LLVMValueRef LLVMBuildFSub(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFSub(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFSub(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFSub(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFSub(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFSub(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildMul ] ---

    /** {@code LLVMValueRef LLVMBuildMul(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildMul(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildMul(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildMul(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildMul(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildMul(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildNSWMul ] ---

    /** {@code LLVMValueRef LLVMBuildNSWMul(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNSWMul(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNSWMul(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNSWMul(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNSWMul(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNSWMul(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildNUWMul ] ---

    /** {@code LLVMValueRef LLVMBuildNUWMul(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNUWMul(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNUWMul(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNUWMul(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNUWMul(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNUWMul(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFMul ] ---

    /** {@code LLVMValueRef LLVMBuildFMul(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFMul(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFMul(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFMul(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFMul(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFMul(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildUDiv ] ---

    /** {@code LLVMValueRef LLVMBuildUDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildUDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildUDiv(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildUDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildUDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildUDiv(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildExactUDiv ] ---

    /** {@code LLVMValueRef LLVMBuildExactUDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildExactUDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildExactUDiv(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildExactUDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildExactUDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildExactUDiv(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildSDiv ] ---

    /** {@code LLVMValueRef LLVMBuildSDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildSDiv(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildSDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildSDiv(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildExactSDiv ] ---

    /** {@code LLVMValueRef LLVMBuildExactSDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildExactSDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildExactSDiv(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildExactSDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildExactSDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildExactSDiv(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFDiv ] ---

    /** {@code LLVMValueRef LLVMBuildFDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFDiv(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFDiv(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFDiv(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFDiv(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildURem ] ---

    /** {@code LLVMValueRef LLVMBuildURem(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildURem(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildURem(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildURem(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildURem(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildURem(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildSRem ] ---

    /** {@code LLVMValueRef LLVMBuildSRem(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSRem(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildSRem(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildSRem(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSRem(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildSRem(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFRem ] ---

    /** {@code LLVMValueRef LLVMBuildFRem(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFRem(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFRem(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFRem(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFRem(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFRem(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildShl ] ---

    /** {@code LLVMValueRef LLVMBuildShl(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildShl(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildShl(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildShl(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildShl(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildShl(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildLShr ] ---

    /** {@code LLVMValueRef LLVMBuildLShr(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildLShr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildLShr(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildLShr(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildLShr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildLShr(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildAShr ] ---

    /** {@code LLVMValueRef LLVMBuildAShr(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAShr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildAShr(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildAShr(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAShr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildAShr(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildAnd ] ---

    /** {@code LLVMValueRef LLVMBuildAnd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAnd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildAnd(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildAnd(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAnd(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildAnd(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildOr ] ---

    /** {@code LLVMValueRef LLVMBuildOr(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildOr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildOr(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildOr(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildOr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildOr(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildXor ] ---

    /** {@code LLVMValueRef LLVMBuildXor(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildXor(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildXor(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildXor(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildXor(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildXor(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildBinOp ] ---

    /** {@code LLVMValueRef LLVMBuildBinOp(LLVMBuilderRef B, LLVMOpcode Op, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildBinOp(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMOpcode") int Op, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildBinOp(B, Op, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildBinOp(LLVMBuilderRef B, LLVMOpcode Op, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildBinOp(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMOpcode") int Op, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildBinOp(B, Op, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildNeg ] ---

    /** {@code LLVMValueRef LLVMBuildNeg(LLVMBuilderRef Builder, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNeg(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNeg(Builder, V, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNeg(LLVMBuilderRef Builder, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNeg(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNeg(Builder, V, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildNSWNeg ] ---

    /** {@code LLVMValueRef LLVMBuildNSWNeg(LLVMBuilderRef B, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNSWNeg(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long V, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNSWNeg(B, V, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNSWNeg(LLVMBuilderRef B, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNSWNeg(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long V, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNSWNeg(B, V, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildNUWNeg ] ---

    /** {@code LLVMValueRef LLVMBuildNUWNeg(LLVMBuilderRef B, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNUWNeg(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long V, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNUWNeg(B, V, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNUWNeg(LLVMBuilderRef B, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNUWNeg(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long V, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNUWNeg(B, V, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFNeg ] ---

    /** {@code LLVMValueRef LLVMBuildFNeg(LLVMBuilderRef Builder, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFNeg(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFNeg(Builder, V, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFNeg(LLVMBuilderRef Builder, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFNeg(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFNeg(Builder, V, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetNUW ] ---

    /** {@code LLVMBool LLVMGetNUW(LLVMValueRef ArithInst)} */
    public static @NativeType("LLVMBool") boolean LLVMGetNUW(@NativeType("LLVMValueRef") long ArithInst) {
        return $.GetNUW(ArithInst);
    }

    // --- [ LLVMSetNUW ] ---

    /** {@code void LLVMSetNUW(LLVMValueRef ArithInst, LLVMBool HasNUW)} */
    public static void LLVMSetNUW(@NativeType("LLVMValueRef") long ArithInst, @NativeType("LLVMBool") boolean HasNUW) {
        $.SetNUW(ArithInst, HasNUW);
    }

    // --- [ LLVMGetNSW ] ---

    /** {@code LLVMBool LLVMGetNSW(LLVMValueRef ArithInst)} */
    public static @NativeType("LLVMBool") boolean LLVMGetNSW(@NativeType("LLVMValueRef") long ArithInst) {
        return $.GetNSW(ArithInst);
    }

    // --- [ LLVMSetNSW ] ---

    /** {@code void LLVMSetNSW(LLVMValueRef ArithInst, LLVMBool HasNSW)} */
    public static void LLVMSetNSW(@NativeType("LLVMValueRef") long ArithInst, @NativeType("LLVMBool") boolean HasNSW) {
        $.SetNSW(ArithInst, HasNSW);
    }

    // --- [ LLVMGetExact ] ---

    /** {@code LLVMBool LLVMGetExact(LLVMValueRef DivOrShrInst)} */
    public static @NativeType("LLVMBool") boolean LLVMGetExact(@NativeType("LLVMValueRef") long DivOrShrInst) {
        return $.GetExact(DivOrShrInst);
    }

    // --- [ LLVMSetExact ] ---

    /** {@code void LLVMSetExact(LLVMValueRef DivOrShrInst, LLVMBool IsExact)} */
    public static void LLVMSetExact(@NativeType("LLVMValueRef") long DivOrShrInst, @NativeType("LLVMBool") boolean IsExact) {
        $.SetExact(DivOrShrInst, IsExact);
    }

    // --- [ LLVMGetNNeg ] ---

    /** {@code LLVMBool LLVMGetNNeg(LLVMValueRef NonNegInst)} */
    public static @NativeType("LLVMBool") boolean LLVMGetNNeg(@NativeType("LLVMValueRef") long NonNegInst) {
        return $.GetNNeg(NonNegInst);
    }

    // --- [ LLVMSetNNeg ] ---

    /** {@code void LLVMSetNNeg(LLVMValueRef NonNegInst, LLVMBool IsNonNeg)} */
    public static void LLVMSetNNeg(@NativeType("LLVMValueRef") long NonNegInst, @NativeType("LLVMBool") boolean IsNonNeg) {
        $.SetNNeg(NonNegInst, IsNonNeg);
    }

    // --- [ LLVMGetFastMathFlags ] ---

    /** {@code LLVMFastMathFlags LLVMGetFastMathFlags(LLVMValueRef FPMathInst)} */
    public static @NativeType("LLVMFastMathFlags") int LLVMGetFastMathFlags(@NativeType("LLVMValueRef") long FPMathInst) {
        return $.GetFastMathFlags(FPMathInst);
    }

    // --- [ LLVMSetFastMathFlags ] ---

    /** {@code void LLVMSetFastMathFlags(LLVMValueRef FPMathInst, LLVMFastMathFlags FMF)} */
    public static void LLVMSetFastMathFlags(@NativeType("LLVMValueRef") long FPMathInst, @NativeType("LLVMFastMathFlags") int FMF) {
        $.SetFastMathFlags(FPMathInst, FMF);
    }

    // --- [ LLVMCanValueUseFastMathFlags ] ---

    /** {@code LLVMBool LLVMCanValueUseFastMathFlags(LLVMValueRef Inst)} */
    public static @NativeType("LLVMBool") boolean LLVMCanValueUseFastMathFlags(@NativeType("LLVMValueRef") long Inst) {
        return $.CanValueUseFastMathFlags(Inst);
    }

    // --- [ LLVMGetIsDisjoint ] ---

    /** {@code LLVMBool LLVMGetIsDisjoint(LLVMValueRef Inst)} */
    public static @NativeType("LLVMBool") boolean LLVMGetIsDisjoint(@NativeType("LLVMValueRef") long Inst) {
        return $.GetIsDisjoint(Inst);
    }

    // --- [ LLVMSetIsDisjoint ] ---

    /** {@code void LLVMSetIsDisjoint(LLVMValueRef Inst, LLVMBool IsDisjoint)} */
    public static void LLVMSetIsDisjoint(@NativeType("LLVMValueRef") long Inst, @NativeType("LLVMBool") boolean IsDisjoint) {
        $.SetIsDisjoint(Inst, IsDisjoint);
    }

    // --- [ LLVMBuildNot ] ---

    /** {@code LLVMValueRef LLVMBuildNot(LLVMBuilderRef Builder, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNot(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildNot(Builder, V, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildNot(LLVMBuilderRef Builder, LLVMValueRef V, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildNot(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildNot(Builder, V, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildMalloc ] ---

    /** {@code LLVMValueRef LLVMBuildMalloc(LLVMBuilderRef Builder, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildMalloc(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildMalloc(Builder, Ty, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildMalloc(LLVMBuilderRef Builder, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildMalloc(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildMalloc(Builder, Ty, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildArrayMalloc ] ---

    /** {@code LLVMValueRef LLVMBuildArrayMalloc(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildArrayMalloc(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildArrayMalloc(Builder, Ty, Val, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildArrayMalloc(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildArrayMalloc(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildArrayMalloc(Builder, Ty, Val, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildMemSet ] ---

    /** {@code LLVMValueRef LLVMBuildMemSet(LLVMBuilderRef B, LLVMValueRef Ptr, LLVMValueRef Val, LLVMValueRef Len, unsigned Align)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildMemSet(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Ptr, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMValueRef") long Len, @NativeType("unsigned") int Align) {
        return $.BuildMemSet(B, Ptr, Val, Len, Align);
    }

    // --- [ LLVMBuildMemCpy ] ---

    /** {@code LLVMValueRef LLVMBuildMemCpy(LLVMBuilderRef B, LLVMValueRef Dst, unsigned DstAlign, LLVMValueRef Src, unsigned SrcAlign, LLVMValueRef Size)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildMemCpy(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Dst, @NativeType("unsigned") int DstAlign, @NativeType("LLVMValueRef") long Src, @NativeType("unsigned") int SrcAlign, @NativeType("LLVMValueRef") long Size) {
        return $.BuildMemCpy(B, Dst, DstAlign, Src, SrcAlign, Size);
    }

    // --- [ LLVMBuildMemMove ] ---

    /** {@code LLVMValueRef LLVMBuildMemMove(LLVMBuilderRef B, LLVMValueRef Dst, unsigned DstAlign, LLVMValueRef Src, unsigned SrcAlign, LLVMValueRef Size)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildMemMove(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Dst, @NativeType("unsigned") int DstAlign, @NativeType("LLVMValueRef") long Src, @NativeType("unsigned") int SrcAlign, @NativeType("LLVMValueRef") long Size) {
        return $.BuildMemMove(B, Dst, DstAlign, Src, SrcAlign, Size);
    }

    // --- [ LLVMBuildAlloca ] ---

    /** {@code LLVMValueRef LLVMBuildAlloca(LLVMBuilderRef Builder, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAlloca(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildAlloca(Builder, Ty, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildAlloca(LLVMBuilderRef Builder, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAlloca(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildAlloca(Builder, Ty, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildArrayAlloca ] ---

    /** {@code LLVMValueRef LLVMBuildArrayAlloca(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildArrayAlloca(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildArrayAlloca(Builder, Ty, Val, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildArrayAlloca(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildArrayAlloca(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildArrayAlloca(Builder, Ty, Val, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFree ] ---

    /** {@code LLVMValueRef LLVMBuildFree(LLVMBuilderRef Builder, LLVMValueRef PointerVal)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFree(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long PointerVal) {
        return $.BuildFree(Builder, PointerVal);
    }

    // --- [ LLVMBuildLoad ] ---

    /** {@code LLVMValueRef LLVMBuildLoad(LLVMBuilderRef Builder, LLVMValueRef PointerVal, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildLoad(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long PointerVal, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildLoad(Builder, PointerVal, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildLoad(LLVMBuilderRef Builder, LLVMValueRef PointerVal, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildLoad(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long PointerVal, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildLoad(Builder, PointerVal, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildLoad2 ] ---

    /** {@code LLVMValueRef LLVMBuildLoad2(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef PointerVal, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildLoad2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long PointerVal, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildLoad2(Builder, Ty, PointerVal, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildLoad2(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef PointerVal, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildLoad2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long PointerVal, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildLoad2(Builder, Ty, PointerVal, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildStore ] ---

    /** {@code LLVMValueRef LLVMBuildStore(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMValueRef Ptr)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildStore(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMValueRef") long Ptr) {
        return $.BuildStore(Builder, Val, Ptr);
    }

    // --- [ LLVMBuildGEP ] ---

    /** {@code LLVMValueRef LLVMBuildGEP(LLVMBuilderRef B, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned int NumIndices, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildGEP(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildGEP(B, Pointer, memAddress(Indices), Indices.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildGEP(LLVMBuilderRef B, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned int NumIndices, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildGEP(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildGEP(B, Pointer, memAddress(Indices), Indices.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildInBoundsGEP ] ---

    /** {@code LLVMValueRef LLVMBuildInBoundsGEP(LLVMBuilderRef B, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned int NumIndices, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildInBoundsGEP(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildInBoundsGEP(B, Pointer, memAddress(Indices), Indices.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildInBoundsGEP(LLVMBuilderRef B, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned int NumIndices, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildInBoundsGEP(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildInBoundsGEP(B, Pointer, memAddress(Indices), Indices.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildStructGEP ] ---

    /** {@code LLVMValueRef LLVMBuildStructGEP(LLVMBuilderRef B, LLVMValueRef Pointer, unsigned int Idx, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildStructGEP(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Pointer, @NativeType("unsigned int") int Idx, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildStructGEP(B, Pointer, Idx, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildStructGEP(LLVMBuilderRef B, LLVMValueRef Pointer, unsigned int Idx, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildStructGEP(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Pointer, @NativeType("unsigned int") int Idx, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildStructGEP(B, Pointer, Idx, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildGEP2 ] ---

    /** {@code LLVMValueRef LLVMBuildGEP2(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned int NumIndices, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildGEP2(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildGEP2(B, Ty, Pointer, memAddress(Indices), Indices.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildGEP2(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned int NumIndices, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildGEP2(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildGEP2(B, Ty, Pointer, memAddress(Indices), Indices.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildInBoundsGEP2 ] ---

    /** {@code LLVMValueRef LLVMBuildInBoundsGEP2(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned int NumIndices, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInBoundsGEP2(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildInBoundsGEP2(B, Ty, Pointer, memAddress(Indices), Indices.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildInBoundsGEP2(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned int NumIndices, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInBoundsGEP2(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildInBoundsGEP2(B, Ty, Pointer, memAddress(Indices), Indices.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildGEPWithNoWrapFlags ] ---

    /** {@code LLVMValueRef LLVMBuildGEPWithNoWrapFlags(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned NumIndices, char const * Name, LLVMGEPNoWrapFlags NoWrapFlags)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildGEPWithNoWrapFlags(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") ByteBuffer Name, @NativeType("LLVMGEPNoWrapFlags") int NoWrapFlags) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildGEPWithNoWrapFlags(B, Ty, Pointer, memAddress(Indices), Indices.remaining(), memAddress(Name), NoWrapFlags);
    }

    /** {@code LLVMValueRef LLVMBuildGEPWithNoWrapFlags(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Pointer, LLVMValueRef * Indices, unsigned NumIndices, char const * Name, LLVMGEPNoWrapFlags NoWrapFlags)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildGEPWithNoWrapFlags(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Pointer, @NativeType("LLVMValueRef *") PointerBuffer Indices, @NativeType("char const *") CharSequence Name, @NativeType("LLVMGEPNoWrapFlags") int NoWrapFlags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildGEPWithNoWrapFlags(B, Ty, Pointer, memAddress(Indices), Indices.remaining(), NameEncoded, NoWrapFlags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildStructGEP2 ] ---

    /** {@code LLVMValueRef LLVMBuildStructGEP2(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Pointer, unsigned int Idx, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildStructGEP2(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Pointer, @NativeType("unsigned int") int Idx, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildStructGEP2(B, Ty, Pointer, Idx, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildStructGEP2(LLVMBuilderRef B, LLVMTypeRef Ty, LLVMValueRef Pointer, unsigned int Idx, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildStructGEP2(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Pointer, @NativeType("unsigned int") int Idx, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildStructGEP2(B, Ty, Pointer, Idx, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildGlobalString ] ---

    /** {@code LLVMValueRef LLVMBuildGlobalString(LLVMBuilderRef B, char const * Str, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildGlobalString(@NativeType("LLVMBuilderRef") long B, @NativeType("char const *") ByteBuffer Str, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Str);
            checkNT1(Name);
        }
        return $.BuildGlobalString(B, memAddress(Str), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildGlobalString(LLVMBuilderRef B, char const * Str, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildGlobalString(@NativeType("LLVMBuilderRef") long B, @NativeType("char const *") CharSequence Str, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Str, true);
            var StrEncoded = stack.getPointerAddress();
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildGlobalString(B, StrEncoded, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildGlobalStringPtr ] ---

    /** {@code LLVMValueRef LLVMBuildGlobalStringPtr(LLVMBuilderRef B, char const * Str, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildGlobalStringPtr(@NativeType("LLVMBuilderRef") long B, @NativeType("char const *") ByteBuffer Str, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Str);
            checkNT1(Name);
        }
        return $.BuildGlobalStringPtr(B, memAddress(Str), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildGlobalStringPtr(LLVMBuilderRef B, char const * Str, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildGlobalStringPtr(@NativeType("LLVMBuilderRef") long B, @NativeType("char const *") CharSequence Str, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Str, true);
            var StrEncoded = stack.getPointerAddress();
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildGlobalStringPtr(B, StrEncoded, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetVolatile ] ---

    /** {@code LLVMBool LLVMGetVolatile(LLVMValueRef Inst)} */
    public static @NativeType("LLVMBool") boolean LLVMGetVolatile(@NativeType("LLVMValueRef") long Inst) {
        return $.GetVolatile(Inst);
    }

    // --- [ LLVMSetVolatile ] ---

    /** {@code void LLVMSetVolatile(LLVMValueRef MemoryAccessInst, LLVMBool IsVolatile)} */
    public static void LLVMSetVolatile(@NativeType("LLVMValueRef") long MemoryAccessInst, @NativeType("LLVMBool") boolean IsVolatile) {
        $.SetVolatile(MemoryAccessInst, IsVolatile);
    }

    // --- [ LLVMGetWeak ] ---

    /** {@code LLVMBool LLVMGetWeak(LLVMValueRef CmpXchgInst)} */
    public static @NativeType("LLVMBool") boolean LLVMGetWeak(@NativeType("LLVMValueRef") long CmpXchgInst) {
        return $.GetWeak(CmpXchgInst);
    }

    // --- [ LLVMSetWeak ] ---

    /** {@code void LLVMSetWeak(LLVMValueRef CmpXchgInst, LLVMBool IsWeak)} */
    public static void LLVMSetWeak(@NativeType("LLVMValueRef") long CmpXchgInst, @NativeType("LLVMBool") boolean IsWeak) {
        $.SetWeak(CmpXchgInst, IsWeak);
    }

    // --- [ LLVMGetOrdering ] ---

    /** {@code LLVMAtomicOrdering LLVMGetOrdering(LLVMValueRef MemoryAccessInst)} */
    public static @NativeType("LLVMAtomicOrdering") int LLVMGetOrdering(@NativeType("LLVMValueRef") long MemoryAccessInst) {
        return $.GetOrdering(MemoryAccessInst);
    }

    // --- [ LLVMSetOrdering ] ---

    /** {@code void LLVMSetOrdering(LLVMValueRef MemoryAccessInst, LLVMAtomicOrdering Ordering)} */
    public static void LLVMSetOrdering(@NativeType("LLVMValueRef") long MemoryAccessInst, @NativeType("LLVMAtomicOrdering") int Ordering) {
        $.SetOrdering(MemoryAccessInst, Ordering);
    }

    // --- [ LLVMGetAtomicRMWBinOp ] ---

    /** {@code LLVMAtomicRMWBinOp LLVMGetAtomicRMWBinOp(LLVMValueRef AtomicRMWInst)} */
    public static @NativeType("LLVMAtomicRMWBinOp") int LLVMGetAtomicRMWBinOp(@NativeType("LLVMValueRef") long AtomicRMWInst) {
        return $.GetAtomicRMWBinOp(AtomicRMWInst);
    }

    // --- [ LLVMSetAtomicRMWBinOp ] ---

    /** {@code void LLVMSetAtomicRMWBinOp(LLVMValueRef AtomicRMWInst, LLVMAtomicRMWBinOp BinOp)} */
    public static void LLVMSetAtomicRMWBinOp(@NativeType("LLVMValueRef") long AtomicRMWInst, @NativeType("LLVMAtomicRMWBinOp") int BinOp) {
        $.SetAtomicRMWBinOp(AtomicRMWInst, BinOp);
    }

    // --- [ LLVMBuildTrunc ] ---

    /** {@code LLVMValueRef LLVMBuildTrunc(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildTrunc(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildTrunc(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildTrunc(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildTrunc(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildTrunc(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildZExt ] ---

    /** {@code LLVMValueRef LLVMBuildZExt(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildZExt(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildZExt(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildZExt(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildZExt(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildZExt(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildSExt ] ---

    /** {@code LLVMValueRef LLVMBuildSExt(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSExt(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildSExt(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildSExt(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSExt(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildSExt(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFPToUI ] ---

    /** {@code LLVMValueRef LLVMBuildFPToUI(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPToUI(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFPToUI(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFPToUI(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPToUI(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFPToUI(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFPToSI ] ---

    /** {@code LLVMValueRef LLVMBuildFPToSI(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPToSI(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFPToSI(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFPToSI(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPToSI(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFPToSI(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildUIToFP ] ---

    /** {@code LLVMValueRef LLVMBuildUIToFP(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildUIToFP(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildUIToFP(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildUIToFP(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildUIToFP(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildUIToFP(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildSIToFP ] ---

    /** {@code LLVMValueRef LLVMBuildSIToFP(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSIToFP(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildSIToFP(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildSIToFP(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSIToFP(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildSIToFP(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFPTrunc ] ---

    /** {@code LLVMValueRef LLVMBuildFPTrunc(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPTrunc(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFPTrunc(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFPTrunc(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPTrunc(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFPTrunc(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFPExt ] ---

    /** {@code LLVMValueRef LLVMBuildFPExt(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPExt(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFPExt(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFPExt(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPExt(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFPExt(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildPtrToInt ] ---

    /** {@code LLVMValueRef LLVMBuildPtrToInt(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildPtrToInt(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildPtrToInt(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildPtrToInt(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildPtrToInt(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildPtrToInt(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildIntToPtr ] ---

    /** {@code LLVMValueRef LLVMBuildIntToPtr(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIntToPtr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildIntToPtr(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildIntToPtr(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIntToPtr(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildIntToPtr(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildBitCast ] ---

    /** {@code LLVMValueRef LLVMBuildBitCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildBitCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildBitCast(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildBitCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildBitCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildBitCast(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildAddrSpaceCast ] ---

    /** {@code LLVMValueRef LLVMBuildAddrSpaceCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAddrSpaceCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildAddrSpaceCast(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildAddrSpaceCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAddrSpaceCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildAddrSpaceCast(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildZExtOrBitCast ] ---

    /** {@code LLVMValueRef LLVMBuildZExtOrBitCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildZExtOrBitCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildZExtOrBitCast(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildZExtOrBitCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildZExtOrBitCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildZExtOrBitCast(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildSExtOrBitCast ] ---

    /** {@code LLVMValueRef LLVMBuildSExtOrBitCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSExtOrBitCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildSExtOrBitCast(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildSExtOrBitCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSExtOrBitCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildSExtOrBitCast(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildTruncOrBitCast ] ---

    /** {@code LLVMValueRef LLVMBuildTruncOrBitCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildTruncOrBitCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildTruncOrBitCast(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildTruncOrBitCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildTruncOrBitCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildTruncOrBitCast(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildCast ] ---

    /** {@code LLVMValueRef LLVMBuildCast(LLVMBuilderRef B, LLVMOpcode Op, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCast(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMOpcode") int Op, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildCast(B, Op, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildCast(LLVMBuilderRef B, LLVMOpcode Op, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCast(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMOpcode") int Op, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildCast(B, Op, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildPointerCast ] ---

    /** {@code LLVMValueRef LLVMBuildPointerCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildPointerCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildPointerCast(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildPointerCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildPointerCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildPointerCast(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildIntCast2 ] ---

    /** {@code LLVMValueRef LLVMBuildIntCast2(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, LLVMBool IsSigned, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIntCast2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("LLVMBool") boolean IsSigned, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildIntCast2(Builder, Val, DestTy, IsSigned, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildIntCast2(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, LLVMBool IsSigned, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIntCast2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("LLVMBool") boolean IsSigned, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildIntCast2(Builder, Val, DestTy, IsSigned, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildIntCast ] ---

    /** {@code LLVMValueRef LLVMBuildIntCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIntCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildIntCast(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildIntCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIntCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildIntCast(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetCastOpcode ] ---

    /** {@code LLVMOpcode LLVMGetCastOpcode(LLVMValueRef Src, LLVMBool SrcIsSigned, LLVMTypeRef DestTy, LLVMBool DestIsSigned)} */
    public static @NativeType("LLVMOpcode") int LLVMGetCastOpcode(@NativeType("LLVMValueRef") long Src, @NativeType("LLVMBool") boolean SrcIsSigned, @NativeType("LLVMTypeRef") long DestTy, @NativeType("LLVMBool") boolean DestIsSigned) {
        return $.GetCastOpcode(Src, SrcIsSigned, DestTy, DestIsSigned);
    }

    // --- [ LLVMBuildFPCast ] ---

    /** {@code LLVMValueRef LLVMBuildFPCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFPCast(Builder, Val, DestTy, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFPCast(LLVMBuilderRef Builder, LLVMValueRef Val, LLVMTypeRef DestTy, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFPCast(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMTypeRef") long DestTy, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFPCast(Builder, Val, DestTy, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildICmp ] ---

    /** {@code LLVMValueRef LLVMBuildICmp(LLVMBuilderRef Builder, LLVMIntPredicate Op, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildICmp(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMIntPredicate") int Op, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildICmp(Builder, Op, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildICmp(LLVMBuilderRef Builder, LLVMIntPredicate Op, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildICmp(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMIntPredicate") int Op, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildICmp(Builder, Op, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFCmp ] ---

    /** {@code LLVMValueRef LLVMBuildFCmp(LLVMBuilderRef Builder, LLVMRealPredicate Op, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFCmp(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMRealPredicate") int Op, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFCmp(Builder, Op, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFCmp(LLVMBuilderRef Builder, LLVMRealPredicate Op, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFCmp(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMRealPredicate") int Op, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFCmp(Builder, Op, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildPhi ] ---

    /** {@code LLVMValueRef LLVMBuildPhi(LLVMBuilderRef Builder, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildPhi(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildPhi(Builder, Ty, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildPhi(LLVMBuilderRef Builder, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildPhi(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildPhi(Builder, Ty, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildCall ] ---

    /** {@code LLVMValueRef LLVMBuildCall(LLVMBuilderRef Builder, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildCall(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildCall(Builder, Fn, memAddress(Args), Args.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildCall(LLVMBuilderRef Builder, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildCall(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildCall(Builder, Fn, memAddress(Args), Args.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildCall2 ] ---

    /** {@code LLVMValueRef LLVMBuildCall2(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCall2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildCall2(Builder, Ty, Fn, memAddress(Args), Args.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildCall2(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCall2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildCall2(Builder, Ty, Fn, memAddress(Args), Args.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildCallWithOperandBundles ] ---

    /** {@code LLVMValueRef LLVMBuildCallWithOperandBundles(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, LLVMOperandBundleRef * Bundles, unsigned NumBundles, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCallWithOperandBundles(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMOperandBundleRef *") PointerBuffer Bundles, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildCallWithOperandBundles(Builder, Ty, Fn, memAddress(Args), Args.remaining(), memAddress(Bundles), Bundles.remaining(), memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildCallWithOperandBundles(LLVMBuilderRef Builder, LLVMTypeRef Ty, LLVMValueRef Fn, LLVMValueRef * Args, unsigned int NumArgs, LLVMOperandBundleRef * Bundles, unsigned NumBundles, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildCallWithOperandBundles(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long Ty, @NativeType("LLVMValueRef") long Fn, @NativeType("LLVMValueRef *") PointerBuffer Args, @NativeType("LLVMOperandBundleRef *") PointerBuffer Bundles, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildCallWithOperandBundles(Builder, Ty, Fn, memAddress(Args), Args.remaining(), memAddress(Bundles), Bundles.remaining(), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildSelect ] ---

    /** {@code LLVMValueRef LLVMBuildSelect(LLVMBuilderRef Builder, LLVMValueRef If, LLVMValueRef Then, LLVMValueRef Else, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSelect(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long If, @NativeType("LLVMValueRef") long Then, @NativeType("LLVMValueRef") long Else, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildSelect(Builder, If, Then, Else, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildSelect(LLVMBuilderRef Builder, LLVMValueRef If, LLVMValueRef Then, LLVMValueRef Else, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildSelect(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long If, @NativeType("LLVMValueRef") long Then, @NativeType("LLVMValueRef") long Else, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildSelect(Builder, If, Then, Else, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildVAArg ] ---

    /** {@code LLVMValueRef LLVMBuildVAArg(LLVMBuilderRef Builder, LLVMValueRef List, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildVAArg(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long List, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildVAArg(Builder, List, Ty, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildVAArg(LLVMBuilderRef Builder, LLVMValueRef List, LLVMTypeRef Ty, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildVAArg(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long List, @NativeType("LLVMTypeRef") long Ty, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildVAArg(Builder, List, Ty, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildExtractElement ] ---

    /** {@code LLVMValueRef LLVMBuildExtractElement(LLVMBuilderRef Builder, LLVMValueRef VecVal, LLVMValueRef Index, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildExtractElement(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long VecVal, @NativeType("LLVMValueRef") long Index, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildExtractElement(Builder, VecVal, Index, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildExtractElement(LLVMBuilderRef Builder, LLVMValueRef VecVal, LLVMValueRef Index, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildExtractElement(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long VecVal, @NativeType("LLVMValueRef") long Index, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildExtractElement(Builder, VecVal, Index, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildInsertElement ] ---

    /** {@code LLVMValueRef LLVMBuildInsertElement(LLVMBuilderRef Builder, LLVMValueRef VecVal, LLVMValueRef EltVal, LLVMValueRef Index, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInsertElement(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long VecVal, @NativeType("LLVMValueRef") long EltVal, @NativeType("LLVMValueRef") long Index, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildInsertElement(Builder, VecVal, EltVal, Index, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildInsertElement(LLVMBuilderRef Builder, LLVMValueRef VecVal, LLVMValueRef EltVal, LLVMValueRef Index, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInsertElement(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long VecVal, @NativeType("LLVMValueRef") long EltVal, @NativeType("LLVMValueRef") long Index, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildInsertElement(Builder, VecVal, EltVal, Index, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildShuffleVector ] ---

    /** {@code LLVMValueRef LLVMBuildShuffleVector(LLVMBuilderRef Builder, LLVMValueRef V1, LLVMValueRef V2, LLVMValueRef Mask, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildShuffleVector(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V1, @NativeType("LLVMValueRef") long V2, @NativeType("LLVMValueRef") long Mask, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildShuffleVector(Builder, V1, V2, Mask, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildShuffleVector(LLVMBuilderRef Builder, LLVMValueRef V1, LLVMValueRef V2, LLVMValueRef Mask, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildShuffleVector(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long V1, @NativeType("LLVMValueRef") long V2, @NativeType("LLVMValueRef") long Mask, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildShuffleVector(Builder, V1, V2, Mask, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildExtractValue ] ---

    /** {@code LLVMValueRef LLVMBuildExtractValue(LLVMBuilderRef Builder, LLVMValueRef AggVal, unsigned int Index, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildExtractValue(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long AggVal, @NativeType("unsigned int") int Index, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildExtractValue(Builder, AggVal, Index, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildExtractValue(LLVMBuilderRef Builder, LLVMValueRef AggVal, unsigned int Index, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildExtractValue(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long AggVal, @NativeType("unsigned int") int Index, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildExtractValue(Builder, AggVal, Index, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildInsertValue ] ---

    /** {@code LLVMValueRef LLVMBuildInsertValue(LLVMBuilderRef Builder, LLVMValueRef AggVal, LLVMValueRef EltVal, unsigned int Index, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInsertValue(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long AggVal, @NativeType("LLVMValueRef") long EltVal, @NativeType("unsigned int") int Index, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildInsertValue(Builder, AggVal, EltVal, Index, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildInsertValue(LLVMBuilderRef Builder, LLVMValueRef AggVal, LLVMValueRef EltVal, unsigned int Index, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildInsertValue(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long AggVal, @NativeType("LLVMValueRef") long EltVal, @NativeType("unsigned int") int Index, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildInsertValue(Builder, AggVal, EltVal, Index, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFreeze ] ---

    /** {@code LLVMValueRef LLVMBuildFreeze(LLVMBuilderRef Builder, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFreeze(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFreeze(Builder, Val, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFreeze(LLVMBuilderRef Builder, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFreeze(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFreeze(Builder, Val, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildIsNull ] ---

    /** {@code LLVMValueRef LLVMBuildIsNull(LLVMBuilderRef Builder, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIsNull(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildIsNull(Builder, Val, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildIsNull(LLVMBuilderRef Builder, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIsNull(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildIsNull(Builder, Val, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildIsNotNull ] ---

    /** {@code LLVMValueRef LLVMBuildIsNotNull(LLVMBuilderRef Builder, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIsNotNull(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildIsNotNull(Builder, Val, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildIsNotNull(LLVMBuilderRef Builder, LLVMValueRef Val, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildIsNotNull(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long Val, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildIsNotNull(Builder, Val, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildPtrDiff ] ---

    /** {@code LLVMValueRef LLVMBuildPtrDiff(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildPtrDiff(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildPtrDiff(Builder, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildPtrDiff(LLVMBuilderRef Builder, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    @Deprecated
    public static @NativeType("LLVMValueRef") long LLVMBuildPtrDiff(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildPtrDiff(Builder, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildPtrDiff2 ] ---

    /** {@code LLVMValueRef LLVMBuildPtrDiff2(LLVMBuilderRef Builder, LLVMTypeRef ElemTy, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildPtrDiff2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long ElemTy, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildPtrDiff2(Builder, ElemTy, LHS, RHS, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildPtrDiff2(LLVMBuilderRef Builder, LLVMTypeRef ElemTy, LLVMValueRef LHS, LLVMValueRef RHS, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildPtrDiff2(@NativeType("LLVMBuilderRef") long Builder, @NativeType("LLVMTypeRef") long ElemTy, @NativeType("LLVMValueRef") long LHS, @NativeType("LLVMValueRef") long RHS, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildPtrDiff2(Builder, ElemTy, LHS, RHS, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFence ] ---

    /** {@code LLVMValueRef LLVMBuildFence(LLVMBuilderRef B, LLVMAtomicOrdering ordering, LLVMBool singleThread, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFence(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMAtomicOrdering") int ordering, @NativeType("LLVMBool") boolean singleThread, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFence(B, ordering, singleThread, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFence(LLVMBuilderRef B, LLVMAtomicOrdering ordering, LLVMBool singleThread, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFence(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMAtomicOrdering") int ordering, @NativeType("LLVMBool") boolean singleThread, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFence(B, ordering, singleThread, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildFenceSyncScope ] ---

    /** {@code LLVMValueRef LLVMBuildFenceSyncScope(LLVMBuilderRef B, LLVMAtomicOrdering ordering, unsigned SSID, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFenceSyncScope(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMAtomicOrdering") int ordering, @NativeType("unsigned") int SSID, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            checkNT1(Name);
        }
        return $.BuildFenceSyncScope(B, ordering, SSID, memAddress(Name));
    }

    /** {@code LLVMValueRef LLVMBuildFenceSyncScope(LLVMBuilderRef B, LLVMAtomicOrdering ordering, unsigned SSID, char const * Name)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildFenceSyncScope(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMAtomicOrdering") int ordering, @NativeType("unsigned") int SSID, @NativeType("char const *") CharSequence Name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.BuildFenceSyncScope(B, ordering, SSID, NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMBuildAtomicRMW ] ---

    /** {@code LLVMValueRef LLVMBuildAtomicRMW(LLVMBuilderRef B, LLVMAtomicRMWBinOp op, LLVMValueRef PTR, LLVMValueRef Val, LLVMAtomicOrdering ordering, LLVMBool singleThread)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAtomicRMW(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMAtomicRMWBinOp") int op, @NativeType("LLVMValueRef") long PTR, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMAtomicOrdering") int ordering, @NativeType("LLVMBool") boolean singleThread) {
        return $.BuildAtomicRMW(B, op, PTR, Val, ordering, singleThread);
    }

    // --- [ LLVMBuildAtomicRMWSyncScope ] ---

    /** {@code LLVMValueRef LLVMBuildAtomicRMWSyncScope(LLVMBuilderRef B, LLVMAtomicRMWBinOp op, LLVMValueRef PTR, LLVMValueRef Val, LLVMAtomicOrdering ordering, unsigned SSID)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAtomicRMWSyncScope(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMAtomicRMWBinOp") int op, @NativeType("LLVMValueRef") long PTR, @NativeType("LLVMValueRef") long Val, @NativeType("LLVMAtomicOrdering") int ordering, @NativeType("unsigned") int SSID) {
        return $.BuildAtomicRMWSyncScope(B, op, PTR, Val, ordering, SSID);
    }

    // --- [ LLVMBuildAtomicCmpXchg ] ---

    /** {@code LLVMValueRef LLVMBuildAtomicCmpXchg(LLVMBuilderRef B, LLVMValueRef Ptr, LLVMValueRef Cmp, LLVMValueRef New, LLVMAtomicOrdering SuccessOrdering, LLVMAtomicOrdering FailureOrdering, LLVMBool SingleThread)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAtomicCmpXchg(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Ptr, @NativeType("LLVMValueRef") long Cmp, @NativeType("LLVMValueRef") long New, @NativeType("LLVMAtomicOrdering") int SuccessOrdering, @NativeType("LLVMAtomicOrdering") int FailureOrdering, @NativeType("LLVMBool") boolean SingleThread) {
        return $.BuildAtomicCmpXchg(B, Ptr, Cmp, New, SuccessOrdering, FailureOrdering, SingleThread);
    }

    // --- [ LLVMBuildAtomicCmpXchgSyncScope ] ---

    /** {@code LLVMValueRef LLVMBuildAtomicCmpXchgSyncScope(LLVMBuilderRef B, LLVMValueRef Ptr, LLVMValueRef Cmp, LLVMValueRef New, LLVMAtomicOrdering SuccessOrdering, LLVMAtomicOrdering FailureOrdering, unsigned SSID)} */
    public static @NativeType("LLVMValueRef") long LLVMBuildAtomicCmpXchgSyncScope(@NativeType("LLVMBuilderRef") long B, @NativeType("LLVMValueRef") long Ptr, @NativeType("LLVMValueRef") long Cmp, @NativeType("LLVMValueRef") long New, @NativeType("LLVMAtomicOrdering") int SuccessOrdering, @NativeType("LLVMAtomicOrdering") int FailureOrdering, @NativeType("unsigned") int SSID) {
        return $.BuildAtomicCmpXchgSyncScope(B, Ptr, Cmp, New, SuccessOrdering, FailureOrdering, SSID);
    }

    // --- [ LLVMGetNumMaskElements ] ---

    /** {@code unsigned LLVMGetNumMaskElements(LLVMValueRef ShuffleVectorInst)} */
    public static @NativeType("unsigned") int LLVMGetNumMaskElements(@NativeType("LLVMValueRef") long ShuffleVectorInst) {
        return $.GetNumMaskElements(ShuffleVectorInst);
    }

    // --- [ LLVMGetUndefMaskElem ] ---

    /** {@code int LLVMGetUndefMaskElem(void)} */
    public static int LLVMGetUndefMaskElem() {
        return $.GetUndefMaskElem();
    }

    // --- [ LLVMGetMaskValue ] ---

    /** {@code int LLVMGetMaskValue(LLVMValueRef ShuffleVectorInst, unsigned Elt)} */
    public static int LLVMGetMaskValue(@NativeType("LLVMValueRef") long ShuffleVectorInst, @NativeType("unsigned") int Elt) {
        return $.GetMaskValue(ShuffleVectorInst, Elt);
    }

    // --- [ LLVMIsAtomicSingleThread ] ---

    /** {@code LLVMBool LLVMIsAtomicSingleThread(LLVMValueRef AtomicInst)} */
    public static @NativeType("LLVMBool") boolean LLVMIsAtomicSingleThread(@NativeType("LLVMValueRef") long AtomicInst) {
        return $.IsAtomicSingleThread(AtomicInst);
    }

    // --- [ LLVMSetAtomicSingleThread ] ---

    /** {@code void LLVMSetAtomicSingleThread(LLVMValueRef AtomicInst, LLVMBool SingleThread)} */
    public static void LLVMSetAtomicSingleThread(@NativeType("LLVMValueRef") long AtomicInst, @NativeType("LLVMBool") boolean SingleThread) {
        $.SetAtomicSingleThread(AtomicInst, SingleThread);
    }

    // --- [ LLVMIsAtomic ] ---

    /** {@code LLVMBool LLVMIsAtomic(LLVMValueRef Inst)} */
    public static @NativeType("LLVMBool") boolean LLVMIsAtomic(@NativeType("LLVMValueRef") long Inst) {
        return $.IsAtomic(Inst);
    }

    // --- [ LLVMGetAtomicSyncScopeID ] ---

    /** {@code unsigned LLVMGetAtomicSyncScopeID(LLVMValueRef AtomicInst)} */
    public static @NativeType("unsigned") int LLVMGetAtomicSyncScopeID(@NativeType("LLVMValueRef") long AtomicInst) {
        return $.GetAtomicSyncScopeID(AtomicInst);
    }

    // --- [ LLVMSetAtomicSyncScopeID ] ---

    /** {@code void LLVMSetAtomicSyncScopeID(LLVMValueRef AtomicInst, unsigned SSID)} */
    public static void LLVMSetAtomicSyncScopeID(@NativeType("LLVMValueRef") long AtomicInst, @NativeType("unsigned") int SSID) {
        $.SetAtomicSyncScopeID(AtomicInst, SSID);
    }

    // --- [ LLVMGetCmpXchgSuccessOrdering ] ---

    /** {@code LLVMAtomicOrdering LLVMGetCmpXchgSuccessOrdering(LLVMValueRef CmpXchgInst)} */
    public static @NativeType("LLVMAtomicOrdering") int LLVMGetCmpXchgSuccessOrdering(@NativeType("LLVMValueRef") long CmpXchgInst) {
        return $.GetCmpXchgSuccessOrdering(CmpXchgInst);
    }

    // --- [ LLVMSetCmpXchgSuccessOrdering ] ---

    /** {@code void LLVMSetCmpXchgSuccessOrdering(LLVMValueRef CmpXchgInst, LLVMAtomicOrdering Ordering)} */
    public static void LLVMSetCmpXchgSuccessOrdering(@NativeType("LLVMValueRef") long CmpXchgInst, @NativeType("LLVMAtomicOrdering") int Ordering) {
        $.SetCmpXchgSuccessOrdering(CmpXchgInst, Ordering);
    }

    // --- [ LLVMGetCmpXchgFailureOrdering ] ---

    /** {@code LLVMAtomicOrdering LLVMGetCmpXchgFailureOrdering(LLVMValueRef CmpXchgInst)} */
    public static @NativeType("LLVMAtomicOrdering") int LLVMGetCmpXchgFailureOrdering(@NativeType("LLVMValueRef") long CmpXchgInst) {
        return $.GetCmpXchgFailureOrdering(CmpXchgInst);
    }

    // --- [ LLVMSetCmpXchgFailureOrdering ] ---

    /** {@code void LLVMSetCmpXchgFailureOrdering(LLVMValueRef CmpXchgInst, LLVMAtomicOrdering Ordering)} */
    public static void LLVMSetCmpXchgFailureOrdering(@NativeType("LLVMValueRef") long CmpXchgInst, @NativeType("LLVMAtomicOrdering") int Ordering) {
        $.SetCmpXchgFailureOrdering(CmpXchgInst, Ordering);
    }

    // --- [ LLVMCreateModuleProviderForExistingModule ] ---

    /** {@code LLVMModuleProviderRef LLVMCreateModuleProviderForExistingModule(LLVMModuleRef M)} */
    public static @NativeType("LLVMModuleProviderRef") long LLVMCreateModuleProviderForExistingModule(@NativeType("LLVMModuleRef") long M) {
        return $.CreateModuleProviderForExistingModule(M);
    }

    // --- [ LLVMDisposeModuleProvider ] ---

    /** {@code void LLVMDisposeModuleProvider(LLVMModuleProviderRef M)} */
    public static void LLVMDisposeModuleProvider(@NativeType("LLVMModuleProviderRef") long M) {
        $.DisposeModuleProvider(M);
    }

    // --- [ LLVMCreateMemoryBufferWithContentsOfFile ] ---

    /** {@code LLVMBool LLVMCreateMemoryBufferWithContentsOfFile(char const * Path, LLVMMemoryBufferRef * OutMemBuf, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMCreateMemoryBufferWithContentsOfFile(@NativeType("char const *") ByteBuffer Path, @NativeType("LLVMMemoryBufferRef *") PointerBuffer OutMemBuf, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            checkNT1(Path);
            check(OutMemBuf, 1);
            check(OutMessage, 1);
        }
        return $.CreateMemoryBufferWithContentsOfFile(memAddress(Path), memAddress(OutMemBuf), memAddress(OutMessage));
    }

    /** {@code LLVMBool LLVMCreateMemoryBufferWithContentsOfFile(char const * Path, LLVMMemoryBufferRef * OutMemBuf, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMCreateMemoryBufferWithContentsOfFile(@NativeType("char const *") CharSequence Path, @NativeType("LLVMMemoryBufferRef *") PointerBuffer OutMemBuf, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            check(OutMemBuf, 1);
            check(OutMessage, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Path, true);
            var PathEncoded = stack.getPointerAddress();
            return $.CreateMemoryBufferWithContentsOfFile(PathEncoded, memAddress(OutMemBuf), memAddress(OutMessage));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMCreateMemoryBufferWithSTDIN ] ---

    /** {@code LLVMBool LLVMCreateMemoryBufferWithSTDIN(LLVMMemoryBufferRef * OutMemBuf, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMCreateMemoryBufferWithSTDIN(@NativeType("LLVMMemoryBufferRef *") PointerBuffer OutMemBuf, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            check(OutMemBuf, 1);
            check(OutMessage, 1);
        }
        return $.CreateMemoryBufferWithSTDIN(memAddress(OutMemBuf), memAddress(OutMessage));
    }

    // --- [ LLVMCreateMemoryBufferWithMemoryRange ] ---

    /** {@code LLVMMemoryBufferRef LLVMCreateMemoryBufferWithMemoryRange(char const * InputData, size_t InputDataLength, char const * BufferName, LLVMBool RequiresNullTerminator)} */
    public static @NativeType("LLVMMemoryBufferRef") long LLVMCreateMemoryBufferWithMemoryRange(@NativeType("char const *") ByteBuffer InputData, @NativeType("char const *") ByteBuffer BufferName, @NativeType("LLVMBool") boolean RequiresNullTerminator) {
        if (CHECKS) {
            checkNT1(BufferName);
        }
        return $.CreateMemoryBufferWithMemoryRange(memAddress(InputData), (long)InputData.remaining(), memAddress(BufferName), RequiresNullTerminator);
    }

    /** {@code LLVMMemoryBufferRef LLVMCreateMemoryBufferWithMemoryRange(char const * InputData, size_t InputDataLength, char const * BufferName, LLVMBool RequiresNullTerminator)} */
    public static @NativeType("LLVMMemoryBufferRef") long LLVMCreateMemoryBufferWithMemoryRange(@NativeType("char const *") ByteBuffer InputData, @NativeType("char const *") CharSequence BufferName, @NativeType("LLVMBool") boolean RequiresNullTerminator) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(BufferName, true);
            var BufferNameEncoded = stack.getPointerAddress();
            return $.CreateMemoryBufferWithMemoryRange(memAddress(InputData), (long)InputData.remaining(), BufferNameEncoded, RequiresNullTerminator);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMCreateMemoryBufferWithMemoryRangeCopy ] ---

    /** {@code LLVMMemoryBufferRef LLVMCreateMemoryBufferWithMemoryRangeCopy(char const * InputData, size_t InputDataLength, char const * BufferName)} */
    public static @NativeType("LLVMMemoryBufferRef") long LLVMCreateMemoryBufferWithMemoryRangeCopy(@NativeType("char const *") ByteBuffer InputData, @NativeType("char const *") ByteBuffer BufferName) {
        if (CHECKS) {
            checkNT1(BufferName);
        }
        return $.CreateMemoryBufferWithMemoryRangeCopy(memAddress(InputData), (long)InputData.remaining(), memAddress(BufferName));
    }

    /** {@code LLVMMemoryBufferRef LLVMCreateMemoryBufferWithMemoryRangeCopy(char const * InputData, size_t InputDataLength, char const * BufferName)} */
    public static @NativeType("LLVMMemoryBufferRef") long LLVMCreateMemoryBufferWithMemoryRangeCopy(@NativeType("char const *") ByteBuffer InputData, @NativeType("char const *") CharSequence BufferName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(BufferName, true);
            var BufferNameEncoded = stack.getPointerAddress();
            return $.CreateMemoryBufferWithMemoryRangeCopy(memAddress(InputData), (long)InputData.remaining(), BufferNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMGetBufferStart ] ---

    /** {@code char const * LLVMGetBufferStart(LLVMMemoryBufferRef MemBuf)} */
    public static @Nullable @NativeType("char const *") ByteBuffer LLVMGetBufferStart(@NativeType("LLVMMemoryBufferRef") long MemBuf) {
        var __result = $.GetBufferStart(MemBuf);
        return memByteBufferSafe(__result, (int)LLVMGetBufferSize(MemBuf));
    }

    /** {@code char const * LLVMGetBufferStart(LLVMMemoryBufferRef MemBuf)} */
    public static @Nullable @NativeType("char const *") ByteBuffer LLVMGetBufferStart(@NativeType("LLVMMemoryBufferRef") long MemBuf, long length) {
        var __result = $.GetBufferStart(MemBuf);
        return memByteBufferSafe(__result, (int)length);
    }

    // --- [ LLVMGetBufferSize ] ---

    /** {@code size_t LLVMGetBufferSize(LLVMMemoryBufferRef MemBuf)} */
    public static @NativeType("size_t") long LLVMGetBufferSize(@NativeType("LLVMMemoryBufferRef") long MemBuf) {
        return $.GetBufferSize(MemBuf);
    }

    // --- [ LLVMDisposeMemoryBuffer ] ---

    /** {@code void LLVMDisposeMemoryBuffer(LLVMMemoryBufferRef MemBuf)} */
    public static void LLVMDisposeMemoryBuffer(@NativeType("LLVMMemoryBufferRef") long MemBuf) {
        $.DisposeMemoryBuffer(MemBuf);
    }

    // --- [ LLVMGetGlobalPassRegistry ] ---

    /** {@code LLVMPassRegistryRef LLVMGetGlobalPassRegistry(void)} */
    @Deprecated
    public static @NativeType("LLVMPassRegistryRef") long LLVMGetGlobalPassRegistry() {
        return $.GetGlobalPassRegistry();
    }

    // --- [ LLVMCreatePassManager ] ---

    /** {@code LLVMPassManagerRef LLVMCreatePassManager(void)} */
    public static @NativeType("LLVMPassManagerRef") long LLVMCreatePassManager() {
        return $.CreatePassManager();
    }

    // --- [ LLVMCreateFunctionPassManagerForModule ] ---

    /** {@code LLVMPassManagerRef LLVMCreateFunctionPassManagerForModule(LLVMModuleRef M)} */
    public static @NativeType("LLVMPassManagerRef") long LLVMCreateFunctionPassManagerForModule(@NativeType("LLVMModuleRef") long M) {
        return $.CreateFunctionPassManagerForModule(M);
    }

    // --- [ LLVMCreateFunctionPassManager ] ---

    /** {@code LLVMPassManagerRef LLVMCreateFunctionPassManager(LLVMModuleProviderRef MP)} */
    public static @NativeType("LLVMPassManagerRef") long LLVMCreateFunctionPassManager(@NativeType("LLVMModuleProviderRef") long MP) {
        return $.CreateFunctionPassManager(MP);
    }

    // --- [ LLVMRunPassManager ] ---

    /** {@code LLVMBool LLVMRunPassManager(LLVMPassManagerRef PM, LLVMModuleRef M)} */
    public static @NativeType("LLVMBool") boolean LLVMRunPassManager(@NativeType("LLVMPassManagerRef") long PM, @NativeType("LLVMModuleRef") long M) {
        return $.RunPassManager(PM, M);
    }

    // --- [ LLVMInitializeFunctionPassManager ] ---

    /** {@code LLVMBool LLVMInitializeFunctionPassManager(LLVMPassManagerRef FPM)} */
    public static @NativeType("LLVMBool") boolean LLVMInitializeFunctionPassManager(@NativeType("LLVMPassManagerRef") long FPM) {
        return $.InitializeFunctionPassManager(FPM);
    }

    // --- [ LLVMRunFunctionPassManager ] ---

    /** {@code LLVMBool LLVMRunFunctionPassManager(LLVMPassManagerRef FPM, LLVMValueRef F)} */
    public static @NativeType("LLVMBool") boolean LLVMRunFunctionPassManager(@NativeType("LLVMPassManagerRef") long FPM, @NativeType("LLVMValueRef") long F) {
        return $.RunFunctionPassManager(FPM, F);
    }

    // --- [ LLVMFinalizeFunctionPassManager ] ---

    /** {@code LLVMBool LLVMFinalizeFunctionPassManager(LLVMPassManagerRef FPM)} */
    public static @NativeType("LLVMBool") boolean LLVMFinalizeFunctionPassManager(@NativeType("LLVMPassManagerRef") long FPM) {
        return $.FinalizeFunctionPassManager(FPM);
    }

    // --- [ LLVMDisposePassManager ] ---

    /** {@code void LLVMDisposePassManager(LLVMPassManagerRef PM)} */
    public static void LLVMDisposePassManager(@NativeType("LLVMPassManagerRef") long PM) {
        $.DisposePassManager(PM);
    }

    // --- [ LLVMStartMultithreaded ] ---

    /** {@code LLVMBool LLVMStartMultithreaded(void)} */
    public static @NativeType("LLVMBool") boolean LLVMStartMultithreaded() {
        return $.StartMultithreaded();
    }

    // --- [ LLVMStopMultithreaded ] ---

    /** {@code void LLVMStopMultithreaded(void)} */
    public static void LLVMStopMultithreaded() {
        $.StopMultithreaded();
    }

    // --- [ LLVMIsMultithreaded ] ---

    /** {@code LLVMBool LLVMIsMultithreaded(void)} */
    public static @NativeType("LLVMBool") boolean LLVMIsMultithreaded() {
        return $.IsMultithreaded();
    }

}