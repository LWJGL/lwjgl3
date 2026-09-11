/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ClangIndex {

    private static final SharedLibrary CLANG = Library.loadNative(ClangIndex.class, "org.lwjgl.llvm", Configuration.LLVM_CLANG_LIBRARY_NAME, "clang", "libclang");

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(CLANG, LLVMCore.LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("clang_")
    public interface Binding {
        @FFMPointer long getCString(@FFMByValue CXString.FFM string);
        void disposeString(@FFMByValue CXString.FFM string);
        void disposeStringSet(@FFMPointer long set);
        @FFMPointer long createIndex(@FFMBooleanInt boolean excludeDeclarationsFromPCH, @FFMBooleanInt boolean displayDiagnostics);
        void disposeIndex(@FFMPointer long index);
        @FFMPointer long createIndexWithOptions(@FFMPointer long options);
        void CXIndex_setGlobalOptions(@FFMPointer long index, @FFMUnsigned int options);
        int CXIndex_getGlobalOptions(@FFMPointer long index);
        void CXIndex_setInvocationEmissionPathOption(@FFMPointer long index, @FFMNullable @FFMPointer long Path);
        @FFMByValue CXString.FFM getFileName(SegmentAllocator __allocator, @FFMPointer long SFile);
        long getFileTime(@FFMPointer long SFile);
        int getFileUniqueID(@FFMPointer long file, @FFMPointer long outID);
        @FFMBooleanInt boolean isFileMultipleIncludeGuarded(@FFMPointer long tu, @FFMPointer long file);
        @FFMPointer long getFile(@FFMPointer long tu, @FFMPointer long file_name);
        @FFMPointer long getFileContents(@FFMPointer long tu, @FFMPointer long file, @FFMPointer long size);
        @FFMBooleanInt boolean File_isEqual(@FFMNullable @FFMPointer long file1, @FFMNullable @FFMPointer long file2);
        @FFMByValue CXString.FFM File_tryGetRealPathName(SegmentAllocator __allocator, @FFMPointer long file);
        @FFMByValue CXSourceLocation.FFM getNullLocation(SegmentAllocator __allocator);
        @FFMBooleanInt boolean equalLocations(@FFMByValue CXSourceLocation.FFM loc1, @FFMByValue CXSourceLocation.FFM loc2);
        @FFMBooleanInt boolean isBeforeInTranslationUnit(@FFMByValue CXSourceLocation.FFM loc1, @FFMByValue CXSourceLocation.FFM loc2);
        @FFMByValue CXSourceLocation.FFM getLocation(SegmentAllocator __allocator, @FFMPointer long tu, @FFMPointer long file, @FFMUnsigned int line, @FFMUnsigned int column);
        @FFMByValue CXSourceLocation.FFM getLocationForOffset(SegmentAllocator __allocator, @FFMPointer long tu, @FFMPointer long file, @FFMUnsigned int offset);
        @FFMBooleanInt boolean Location_isInSystemHeader(@FFMByValue CXSourceLocation.FFM location);
        @FFMBooleanInt boolean Location_isFromMainFile(@FFMByValue CXSourceLocation.FFM location);
        @FFMByValue CXSourceRange.FFM getNullRange(SegmentAllocator __allocator);
        @FFMByValue CXSourceRange.FFM getRange(SegmentAllocator __allocator, @FFMByValue CXSourceLocation.FFM begin, @FFMByValue CXSourceLocation.FFM end);
        @FFMBooleanInt boolean equalRanges(@FFMByValue CXSourceRange.FFM range1, @FFMByValue CXSourceRange.FFM range2);
        @FFMBooleanInt boolean Range_isNull(@FFMByValue CXSourceRange.FFM range);
        void getExpansionLocation(@FFMByValue CXSourceLocation.FFM location, @FFMNullable @FFMPointer long file, @FFMNullable @FFMPointer long line, @FFMNullable @FFMPointer long column, @FFMNullable @FFMPointer long offset);
        void getPresumedLocation(@FFMByValue CXSourceLocation.FFM location, @FFMNullable @FFMPointer long filename, @FFMNullable @FFMPointer long line, @FFMNullable @FFMPointer long column);
        void getSpellingLocation(@FFMByValue CXSourceLocation.FFM location, @FFMNullable @FFMPointer long file, @FFMNullable @FFMPointer long line, @FFMNullable @FFMPointer long column, @FFMNullable @FFMPointer long offset);
        void getFileLocation(@FFMByValue CXSourceLocation.FFM location, @FFMNullable @FFMPointer long file, @FFMNullable @FFMPointer long line, @FFMNullable @FFMPointer long column, @FFMNullable @FFMPointer long offset);
        @FFMByValue CXSourceLocation.FFM getRangeStart(SegmentAllocator __allocator, @FFMByValue CXSourceRange.FFM range);
        @FFMByValue CXSourceLocation.FFM getRangeEnd(SegmentAllocator __allocator, @FFMByValue CXSourceRange.FFM range);
        @FFMPointer long getSkippedRanges(@FFMPointer long tu, @FFMPointer long file);
        @FFMPointer long getAllSkippedRanges(@FFMPointer long tu);
        void disposeSourceRangeList(@FFMPointer long ranges);
        int getNumDiagnosticsInSet(@FFMPointer long Diags);
        @FFMPointer long getDiagnosticInSet(@FFMPointer long Diags, @FFMUnsigned int Index);
        @FFMPointer long loadDiagnostics(@FFMPointer long file, @FFMPointer long error, @FFMPointer long errorString);
        void disposeDiagnosticSet(@FFMPointer long Diags);
        @FFMPointer long getChildDiagnostics(@FFMPointer long D);
        int getNumDiagnostics(@FFMPointer long Unit);
        @FFMPointer long getDiagnostic(@FFMPointer long Unit, @FFMUnsigned int Index);
        @FFMPointer long getDiagnosticSetFromTU(@FFMPointer long Unit);
        void disposeDiagnostic(@FFMPointer long Diagnostic);
        @FFMByValue CXString.FFM formatDiagnostic(SegmentAllocator __allocator, @FFMPointer long Diagnostic, @FFMUnsigned int Options);
        int defaultDiagnosticDisplayOptions();
        int getDiagnosticSeverity(@FFMPointer long Diagnostic);
        @FFMByValue CXSourceLocation.FFM getDiagnosticLocation(SegmentAllocator __allocator, @FFMPointer long Diagnostic);
        @FFMByValue CXString.FFM getDiagnosticSpelling(SegmentAllocator __allocator, @FFMPointer long Diagnostic);
        @FFMByValue CXString.FFM getDiagnosticOption(SegmentAllocator __allocator, @FFMPointer long Diag, @FFMNullable @FFMPointer long Disable);
        int getDiagnosticCategory(@FFMPointer long Diagnostic);
        @FFMByValue CXString.FFM getDiagnosticCategoryText(SegmentAllocator __allocator, @FFMPointer long Diagnostic);
        int getDiagnosticNumRanges(@FFMPointer long Diagnostic);
        @FFMByValue CXSourceRange.FFM getDiagnosticRange(SegmentAllocator __allocator, @FFMPointer long Diagnostic, @FFMUnsigned int Range);
        int getDiagnosticNumFixIts(@FFMPointer long Diagnostic);
        @FFMByValue CXString.FFM getDiagnosticFixIt(SegmentAllocator __allocator, @FFMPointer long Diagnostic, @FFMUnsigned int FixIt, @FFMPointer long ReplacementRange);
        @FFMByValue CXString.FFM getTranslationUnitSpelling(SegmentAllocator __allocator, @FFMPointer long CTUnit);
        @FFMPointer long createTranslationUnitFromSourceFile(@FFMPointer long CIdx, @FFMNullable @FFMPointer long source_filename, int num_clang_command_line_args, @FFMNullable @FFMPointer long clang_command_line_args, @FFMUnsigned int num_unsaved_files, @FFMNullable @FFMPointer long unsaved_files);
        @FFMPointer long createTranslationUnit(@FFMPointer long CIdx, @FFMPointer long ast_filename);
        int createTranslationUnit2(@FFMPointer long CIdx, @FFMPointer long ast_filename, @FFMPointer long out_TU);
        int defaultEditingTranslationUnitOptions();
        @FFMPointer long parseTranslationUnit(@FFMPointer long CIdx, @FFMNullable @FFMPointer long source_filename, @FFMNullable @FFMPointer long command_line_args, int num_command_line_args, @FFMNullable @FFMPointer long unsaved_files, @FFMUnsigned int num_unsaved_files, @FFMUnsigned int options);
        int parseTranslationUnit2(@FFMPointer long CIdx, @FFMNullable @FFMPointer long source_filename, @FFMNullable @FFMPointer long command_line_args, int num_command_line_args, @FFMNullable @FFMPointer long unsaved_files, @FFMUnsigned int num_unsaved_files, @FFMUnsigned int options, @FFMPointer long out_TU);
        int parseTranslationUnit2FullArgv(@FFMPointer long CIdx, @FFMNullable @FFMPointer long source_filename, @FFMPointer long command_line_args, int num_command_line_args, @FFMNullable @FFMPointer long unsaved_files, @FFMUnsigned int num_unsaved_files, @FFMUnsigned int options, @FFMPointer long out_TU);
        int defaultSaveOptions(@FFMPointer long TU);
        int saveTranslationUnit(@FFMPointer long TU, @FFMPointer long FileName, @FFMUnsigned int options);
        @FFMBooleanInt boolean suspendTranslationUnit(@FFMPointer long TU);
        void disposeTranslationUnit(@FFMPointer long TU);
        int defaultReparseOptions(@FFMPointer long TU);
        int reparseTranslationUnit(@FFMPointer long TU, @FFMUnsigned int num_unsaved_files, @FFMNullable @FFMPointer long unsaved_files, @FFMUnsigned int options);
        @FFMPointer long getTUResourceUsageName(@FFMUnsigned int kind);
        @FFMByValue CXTUResourceUsage.FFM getCXTUResourceUsage(SegmentAllocator __allocator, @FFMPointer long TU);
        void disposeCXTUResourceUsage(@FFMByValue CXTUResourceUsage.FFM usage);
        @FFMPointer long getTranslationUnitTargetInfo(@FFMPointer long CTUnit);
        void TargetInfo_dispose(@FFMPointer long Info);
        @FFMByValue CXString.FFM TargetInfo_getTriple(SegmentAllocator __allocator, @FFMPointer long Info);
        int TargetInfo_getPointerWidth(@FFMPointer long Info);
        @FFMByValue CXCursor.FFM getNullCursor(SegmentAllocator __allocator);
        @FFMByValue CXCursor.FFM getTranslationUnitCursor(SegmentAllocator __allocator, @FFMPointer long TU);
        @FFMBooleanInt boolean equalCursors(@FFMByValue CXCursor.FFM A, @FFMByValue CXCursor.FFM B);
        @FFMBooleanInt boolean Cursor_isNull(@FFMByValue CXCursor.FFM cursor);
        int hashCursor(@FFMByValue CXCursor.FFM cursor);
        int getCursorKind(@FFMByValue CXCursor.FFM cursor);
        @FFMBooleanInt boolean isDeclaration(@FFMUnsigned int kind);
        @FFMBooleanInt boolean isInvalidDeclaration(@FFMByValue CXCursor.FFM cursor);
        @FFMBooleanInt boolean isReference(@FFMUnsigned int kind);
        @FFMBooleanInt boolean isExpression(@FFMUnsigned int kind);
        @FFMBooleanInt boolean isStatement(@FFMUnsigned int kind);
        @FFMBooleanInt boolean isAttribute(@FFMUnsigned int kind);
        @FFMBooleanInt boolean Cursor_hasAttrs(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean isInvalid(@FFMUnsigned int kind);
        @FFMBooleanInt boolean isTranslationUnit(@FFMUnsigned int kind);
        @FFMBooleanInt boolean isPreprocessing(@FFMUnsigned int kind);
        @FFMBooleanInt boolean isUnexposed(@FFMUnsigned int kind);
        int getCursorLinkage(@FFMByValue CXCursor.FFM cursor);
        int getCursorVisibility(@FFMByValue CXCursor.FFM cursor);
        int getCursorAvailability(@FFMByValue CXCursor.FFM cursor);
        int getCursorPlatformAvailability(@FFMByValue CXCursor.FFM cursor, @FFMNullable @FFMPointer long always_deprecated, @FFMNullable @FFMPointer long deprecated_message, @FFMNullable @FFMPointer long always_unavailable, @FFMNullable @FFMPointer long unavailable_message, @FFMNullable @FFMPointer long availability, int availability_size);
        void disposeCXPlatformAvailability(@FFMPointer long availability);
        @FFMByValue CXCursor.FFM Cursor_getVarDeclInitializer(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        int Cursor_hasVarDeclGlobalStorage(@FFMByValue CXCursor.FFM cursor);
        int Cursor_hasVarDeclExternalStorage(@FFMByValue CXCursor.FFM cursor);
        int getCursorLanguage(@FFMByValue CXCursor.FFM cursor);
        int getCursorTLSKind(@FFMByValue CXCursor.FFM cursor);
        @FFMPointer long Cursor_getTranslationUnit(@FFMByValue CXCursor.FFM cursor);
        @FFMPointer long createCXCursorSet();
        void disposeCXCursorSet(@FFMPointer long cset);
        @FFMBooleanInt boolean CXCursorSet_contains(@FFMPointer long cset, @FFMByValue CXCursor.FFM cursor);
        @FFMBooleanInt boolean CXCursorSet_insert(@FFMPointer long cset, @FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXCursor.FFM getCursorSemanticParent(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXCursor.FFM getCursorLexicalParent(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        void getOverriddenCursors(@FFMByValue CXCursor.FFM cursor, @FFMPointer long overridden, @FFMPointer long num_overridden);
        void disposeOverriddenCursors(@FFMPointer long overridden);
        @FFMPointer long getIncludedFile(@FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXCursor.FFM getCursor(SegmentAllocator __allocator, @FFMPointer long TU, @FFMByValue CXSourceLocation.FFM location);
        @FFMByValue CXSourceLocation.FFM getCursorLocation(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXSourceRange.FFM getCursorExtent(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXType.FFM getCursorType(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        @FFMByValue CXString.FFM getTypeSpelling(SegmentAllocator __allocator, @FFMByValue CXType.FFM CT);
        @FFMByValue CXType.FFM getTypedefDeclUnderlyingType(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        @FFMByValue CXType.FFM getEnumDeclIntegerType(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        long getEnumConstantDeclValue(@FFMByValue CXCursor.FFM C);
        long getEnumConstantDeclUnsignedValue(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean Cursor_isBitField(@FFMByValue CXCursor.FFM C);
        int getFieldDeclBitWidth(@FFMByValue CXCursor.FFM C);
        int Cursor_getNumArguments(@FFMByValue CXCursor.FFM C);
        @FFMByValue CXCursor.FFM Cursor_getArgument(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C, @FFMUnsigned int i);
        int Cursor_getNumTemplateArguments(@FFMByValue CXCursor.FFM C);
        int Cursor_getTemplateArgumentKind(@FFMByValue CXCursor.FFM C, @FFMUnsigned int I);
        @FFMByValue CXType.FFM Cursor_getTemplateArgumentType(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C, @FFMUnsigned int I);
        long Cursor_getTemplateArgumentValue(@FFMByValue CXCursor.FFM C, @FFMUnsigned int I);
        long Cursor_getTemplateArgumentUnsignedValue(@FFMByValue CXCursor.FFM C, @FFMUnsigned int I);
        @FFMBooleanInt boolean equalTypes(@FFMByValue CXType.FFM A, @FFMByValue CXType.FFM B);
        @FFMByValue CXType.FFM getCanonicalType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        @FFMBooleanInt boolean isConstQualifiedType(@FFMByValue CXType.FFM T);
        @FFMBooleanInt boolean Cursor_isMacroFunctionLike(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean Cursor_isMacroBuiltin(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean Cursor_isFunctionInlined(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean isVolatileQualifiedType(@FFMByValue CXType.FFM T);
        @FFMBooleanInt boolean isRestrictQualifiedType(@FFMByValue CXType.FFM T);
        int getAddressSpace(@FFMByValue CXType.FFM T);
        @FFMByValue CXString.FFM getTypedefName(SegmentAllocator __allocator, @FFMByValue CXType.FFM CT);
        @FFMByValue CXType.FFM getPointeeType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM getUnqualifiedType(SegmentAllocator __allocator, @FFMByValue CXType.FFM CT);
        @FFMByValue CXType.FFM getNonReferenceType(SegmentAllocator __allocator, @FFMByValue CXType.FFM CT);
        @FFMByValue CXCursor.FFM getTypeDeclaration(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        @FFMByValue CXString.FFM getDeclObjCTypeEncoding(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        @FFMByValue CXString.FFM Type_getObjCEncoding(SegmentAllocator __allocator, @FFMByValue CXType.FFM type);
        @FFMByValue CXString.FFM getTypeKindSpelling(SegmentAllocator __allocator, @FFMUnsigned int K);
        int getFunctionTypeCallingConv(@FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM getResultType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        int getExceptionSpecificationType(@FFMByValue CXType.FFM T);
        int getNumArgTypes(@FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM getArgType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T, @FFMUnsigned int i);
        @FFMByValue CXType.FFM Type_getObjCObjectBaseType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        int Type_getNumObjCProtocolRefs(@FFMByValue CXType.FFM T);
        @FFMByValue CXCursor.FFM Type_getObjCProtocolDecl(SegmentAllocator __allocator, @FFMByValue CXType.FFM T, @FFMUnsigned int i);
        int Type_getNumObjCTypeArgs(@FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM Type_getObjCTypeArg(SegmentAllocator __allocator, @FFMByValue CXType.FFM T, @FFMUnsigned int i);
        @FFMBooleanInt boolean isFunctionTypeVariadic(@FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM getCursorResultType(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        int getCursorExceptionSpecificationType(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean isPODType(@FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM getElementType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        long getNumElements(@FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM getArrayElementType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        long getArraySize(@FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM Type_getNamedType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        @FFMBooleanInt boolean Type_isTransparentTagTypedef(@FFMByValue CXType.FFM T);
        int Type_getNullability(@FFMByValue CXType.FFM T);
        long Type_getAlignOf(@FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM Type_getClassType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        long Type_getSizeOf(@FFMByValue CXType.FFM T);
        long Type_getOffsetOf(@FFMByValue CXType.FFM T, @FFMPointer long S);
        @FFMByValue CXType.FFM Type_getModifiedType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM Type_getValueType(SegmentAllocator __allocator, @FFMByValue CXType.FFM CT);
        long Cursor_getOffsetOfField(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean Cursor_isAnonymous(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean Cursor_isAnonymousRecordDecl(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean Cursor_isInlineNamespace(@FFMByValue CXCursor.FFM C);
        int Type_getNumTemplateArguments(@FFMByValue CXType.FFM T);
        @FFMByValue CXType.FFM Type_getTemplateArgumentAsType(SegmentAllocator __allocator, @FFMByValue CXType.FFM T, @FFMUnsigned int i);
        int Type_getCXXRefQualifier(@FFMByValue CXType.FFM T);
        @FFMBooleanInt boolean isVirtualBase(@FFMByValue CXCursor.FFM cursor);
        long getOffsetOfBase(@FFMByValue CXCursor.FFM Parent, @FFMByValue CXCursor.FFM Base);
        int getCXXAccessSpecifier(@FFMByValue CXCursor.FFM cursor);
        int Cursor_getBinaryOpcode(@FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXString.FFM Cursor_getBinaryOpcodeStr(SegmentAllocator __allocator, @FFMUnsigned int Op);
        int Cursor_getStorageClass(@FFMByValue CXCursor.FFM cursor);
        int getNumOverloadedDecls(@FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXCursor.FFM getOverloadedDecl(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor, @FFMUnsigned int index);
        @FFMByValue CXType.FFM getIBOutletCollectionType(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMBooleanInt boolean visitChildren(@FFMByValue CXCursor.FFM parent, @FFMPointer long visitor, @FFMNullable @FFMPointer long client_data);
        @FFMByValue CXString.FFM getCursorUSR(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXString.FFM constructUSR_ObjCClass(SegmentAllocator __allocator, @FFMPointer long class_name);
        @FFMByValue CXString.FFM constructUSR_ObjCCategory(SegmentAllocator __allocator, @FFMPointer long class_name, @FFMPointer long category_name);
        @FFMByValue CXString.FFM constructUSR_ObjCProtocol(SegmentAllocator __allocator, @FFMPointer long protocol_name);
        @FFMByValue CXString.FFM constructUSR_ObjCIvar(SegmentAllocator __allocator, @FFMPointer long name, @FFMByValue CXString.FFM classUSR);
        @FFMByValue CXString.FFM constructUSR_ObjCMethod(SegmentAllocator __allocator, @FFMPointer long name, @FFMBooleanInt boolean isInstanceMethod, @FFMByValue CXString.FFM classUSR);
        @FFMByValue CXString.FFM constructUSR_ObjCProperty(SegmentAllocator __allocator, @FFMPointer long property, @FFMByValue CXString.FFM classUSR);
        @FFMByValue CXString.FFM getCursorSpelling(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXSourceRange.FFM Cursor_getSpellingNameRange(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor, @FFMUnsigned int pieceIndex, @FFMUnsigned int options);
        int PrintingPolicy_getProperty(@FFMPointer long Policy, @FFMUnsigned int Property);
        void PrintingPolicy_setProperty(@FFMPointer long Policy, @FFMUnsigned int Property, @FFMUnsigned int Value);
        @FFMPointer long getCursorPrintingPolicy(@FFMByValue CXCursor.FFM cursor);
        void PrintingPolicy_dispose(@FFMPointer long Policy);
        @FFMByValue CXString.FFM getCursorPrettyPrinted(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM Cursor, @FFMPointer long Policy);
        @FFMByValue CXString.FFM getTypePrettyPrinted(SegmentAllocator __allocator, @FFMByValue CXType.FFM CT, @FFMPointer long cxPolicy);
        @FFMByValue CXString.FFM getFullyQualifiedName(SegmentAllocator __allocator, @FFMByValue CXType.FFM CT, @FFMPointer long Policy, @FFMUnsigned int WithGlobalNsPrefix);
        @FFMByValue CXString.FFM getCursorDisplayName(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXCursor.FFM getCursorReferenced(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXCursor.FFM getCursorDefinition(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMBooleanInt boolean isCursorDefinition(@FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXCursor.FFM getCanonicalCursor(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        int Cursor_getObjCSelectorIndex(@FFMByValue CXCursor.FFM cursor);
        @FFMBooleanInt boolean Cursor_isDynamicCall(@FFMByValue CXCursor.FFM C);
        @FFMByValue CXType.FFM Cursor_getReceiverType(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        int Cursor_getObjCPropertyAttributes(@FFMByValue CXCursor.FFM C, @FFMUnsigned int reserved);
        @FFMByValue CXString.FFM Cursor_getObjCPropertyGetterName(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        @FFMByValue CXString.FFM Cursor_getObjCPropertySetterName(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        int Cursor_getObjCDeclQualifiers(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean Cursor_isObjCOptional(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean Cursor_isVariadic(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean Cursor_isExternalSymbol(@FFMByValue CXCursor.FFM C, @FFMNullable @FFMPointer long language, @FFMNullable @FFMPointer long definedIn, @FFMNullable @FFMPointer long isGenerated);
        @FFMByValue CXSourceRange.FFM Cursor_getCommentRange(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        @FFMByValue CXString.FFM Cursor_getRawCommentText(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        @FFMByValue CXString.FFM Cursor_getBriefCommentText(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        @FFMByValue CXString.FFM Cursor_getMangling(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
        @FFMPointer long Cursor_getCXXManglings(@FFMByValue CXCursor.FFM cursor);
        @FFMPointer long Cursor_getObjCManglings(@FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXString.FFM Cursor_getGCCAssemblyTemplate(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM Cursor);
        @FFMBooleanInt boolean Cursor_isGCCAssemblyHasGoto(@FFMByValue CXCursor.FFM Cursor);
        int Cursor_getGCCAssemblyNumOutputs(@FFMByValue CXCursor.FFM Cursor);
        int Cursor_getGCCAssemblyNumInputs(@FFMByValue CXCursor.FFM Cursor);
        @FFMBooleanInt boolean Cursor_getGCCAssemblyInput(@FFMByValue CXCursor.FFM Cursor, @FFMUnsigned int Index, @FFMNullable @FFMPointer long Constraint, @FFMNullable @FFMPointer long Expr);
        @FFMBooleanInt boolean Cursor_getGCCAssemblyOutput(@FFMByValue CXCursor.FFM Cursor, @FFMUnsigned int Index, @FFMNullable @FFMPointer long Constraint, @FFMNullable @FFMPointer long Expr);
        int Cursor_getGCCAssemblyNumClobbers(@FFMByValue CXCursor.FFM Cursor);
        @FFMByValue CXString.FFM Cursor_getGCCAssemblyClobber(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM Cursor, @FFMUnsigned int Index);
        @FFMBooleanInt boolean Cursor_isGCCAssemblyVolatile(@FFMByValue CXCursor.FFM Cursor);
        @FFMPointer long Cursor_getModule(@FFMByValue CXCursor.FFM C);
        @FFMPointer long getModuleForFile(@FFMPointer long TU, @FFMPointer long file);
        @FFMPointer long Module_getASTFile(@FFMPointer long Module);
        @FFMPointer long Module_getParent(@FFMPointer long Module);
        @FFMByValue CXString.FFM Module_getName(SegmentAllocator __allocator, @FFMPointer long Module);
        @FFMByValue CXString.FFM Module_getFullName(SegmentAllocator __allocator, @FFMPointer long Module);
        @FFMBooleanInt boolean Module_isSystem(@FFMPointer long Module);
        int Module_getNumTopLevelHeaders(@FFMPointer long TU, @FFMPointer long Module);
        @FFMPointer long Module_getTopLevelHeader(@FFMPointer long TU, @FFMPointer long Module, @FFMUnsigned int Index);
        @FFMBooleanInt boolean CXXConstructor_isConvertingConstructor(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXConstructor_isCopyConstructor(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXConstructor_isDefaultConstructor(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXConstructor_isMoveConstructor(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXField_isMutable(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXMethod_isDefaulted(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXMethod_isDeleted(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXMethod_isPureVirtual(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXMethod_isStatic(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXMethod_isVirtual(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXMethod_isCopyAssignmentOperator(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXMethod_isMoveAssignmentOperator(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXMethod_isExplicit(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXRecord_isAbstract(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean EnumDecl_isScoped(@FFMByValue CXCursor.FFM C);
        @FFMBooleanInt boolean CXXMethod_isConst(@FFMByValue CXCursor.FFM C);
        int getTemplateCursorKind(@FFMByValue CXCursor.FFM C);
        @FFMByValue CXCursor.FFM getSpecializedCursorTemplate(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        @FFMByValue CXSourceRange.FFM getCursorReferenceNameRange(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C, @FFMUnsigned int NameFlags, @FFMUnsigned int PieceIndex);
        @FFMPointer long getToken(@FFMPointer long TU, @FFMByValue CXSourceLocation.FFM Location);
        int getTokenKind(@FFMByValue CXToken.FFM token);
        @FFMByValue CXString.FFM getTokenSpelling(SegmentAllocator __allocator, @FFMPointer long TU, @FFMByValue CXToken.FFM token);
        @FFMByValue CXSourceLocation.FFM getTokenLocation(SegmentAllocator __allocator, @FFMPointer long TU, @FFMByValue CXToken.FFM token);
        @FFMByValue CXSourceRange.FFM getTokenExtent(SegmentAllocator __allocator, @FFMPointer long TU, @FFMByValue CXToken.FFM token);
        void tokenize(@FFMPointer long TU, @FFMByValue CXSourceRange.FFM Range, @FFMPointer long Tokens, @FFMPointer long NumTokens);
        void annotateTokens(@FFMPointer long TU, @FFMPointer long Tokens, @FFMUnsigned int NumTokens, @FFMPointer long Cursors);
        void disposeTokens(@FFMPointer long TU, @FFMPointer long Tokens, @FFMUnsigned int NumTokens);
        @FFMByValue CXString.FFM getCursorKindSpelling(SegmentAllocator __allocator, @FFMUnsigned int Kind);
        void getDefinitionSpellingAndExtent(@FFMByValue CXCursor.FFM cursor, @FFMNullable @FFMPointer long startBuf, @FFMNullable @FFMPointer long endBuf, @FFMNullable @FFMPointer long startLine, @FFMNullable @FFMPointer long startColumn, @FFMNullable @FFMPointer long endLine, @FFMNullable @FFMPointer long endColumn);
        void enableStackTraces();
        void executeOnThread(@FFMPointer long fn, @FFMNullable @FFMPointer long user_data, @FFMUnsigned int stack_size);
        int getCompletionChunkKind(@FFMPointer long completion_string, @FFMUnsigned int chunk_number);
        @FFMByValue CXString.FFM getCompletionChunkText(SegmentAllocator __allocator, @FFMPointer long completion_string, @FFMUnsigned int chunk_number);
        @FFMPointer long getCompletionChunkCompletionString(@FFMPointer long completion_string, @FFMUnsigned int chunk_number);
        int getNumCompletionChunks(@FFMPointer long completion_string);
        int getCompletionPriority(@FFMPointer long completion_string);
        int getCompletionAvailability(@FFMPointer long completion_string);
        int getCompletionNumAnnotations(@FFMPointer long completion_string);
        @FFMByValue CXString.FFM getCompletionAnnotation(SegmentAllocator __allocator, @FFMPointer long completion_string, @FFMUnsigned int annotation_number);
        @FFMByValue CXString.FFM getCompletionParent(SegmentAllocator __allocator, @FFMPointer long completion_string, @FFMNullable @FFMPointer long kind);
        @FFMByValue CXString.FFM getCompletionBriefComment(SegmentAllocator __allocator, @FFMPointer long completion_string);
        @FFMPointer long getCursorCompletionString(@FFMByValue CXCursor.FFM cursor);
        int getCompletionNumFixIts(@FFMPointer long results, @FFMUnsigned int completion_index);
        @FFMByValue CXString.FFM getCompletionFixIt(SegmentAllocator __allocator, @FFMPointer long results, @FFMUnsigned int completion_index, @FFMUnsigned int fixit_index, @FFMPointer long replacement_range);
        int defaultCodeCompleteOptions();
        @FFMPointer long codeCompleteAt(@FFMPointer long TU, @FFMPointer long complete_filename, @FFMUnsigned int complete_line, @FFMUnsigned int complete_column, @FFMNullable @FFMPointer long unsaved_files, @FFMUnsigned int num_unsaved_files, @FFMUnsigned int options);
        void sortCodeCompletionResults(@FFMPointer long Results, @FFMUnsigned int NumResults);
        void disposeCodeCompleteResults(@FFMPointer long Results);
        int codeCompleteGetNumDiagnostics(@FFMPointer long Results);
        @FFMPointer long codeCompleteGetDiagnostic(@FFMPointer long Results, @FFMUnsigned int Index);
        long codeCompleteGetContexts(@FFMPointer long Results);
        int codeCompleteGetContainerKind(@FFMPointer long Results, @FFMPointer long IsIncomplete);
        @FFMByValue CXString.FFM codeCompleteGetContainerUSR(SegmentAllocator __allocator, @FFMPointer long Results);
        @FFMByValue CXString.FFM codeCompleteGetObjCSelector(SegmentAllocator __allocator, @FFMPointer long Results);
        @FFMByValue CXString.FFM getClangVersion(SegmentAllocator __allocator);
        void toggleCrashRecovery(@FFMBooleanInt boolean isEnabled);
        void getInclusions(@FFMPointer long tu, @FFMPointer long visitor, @FFMNullable @FFMPointer long client_data);
        @FFMPointer long Cursor_Evaluate(@FFMByValue CXCursor.FFM C);
        int EvalResult_getKind(@FFMPointer long E);
        int EvalResult_getAsInt(@FFMPointer long E);
        long EvalResult_getAsLongLong(@FFMPointer long E);
        @FFMBooleanInt boolean EvalResult_isUnsignedInt(@FFMPointer long E);
        long EvalResult_getAsUnsigned(@FFMPointer long E);
        double EvalResult_getAsDouble(@FFMPointer long E);
        @FFMPointer long EvalResult_getAsStr(@FFMPointer long E);
        void EvalResult_dispose(@FFMPointer long E);
        @FFMPointer long getRemappings(@FFMPointer long path);
        @FFMPointer long getRemappingsFromFileList(@FFMPointer long filePaths, @FFMUnsigned int numFiles);
        int remap_getNumFiles(@FFMPointer long Remapping);
        void remap_getFilenames(@FFMPointer long Remapping, @FFMUnsigned int index, @FFMNullable @FFMPointer long original, @FFMNullable @FFMPointer long transformed);
        void remap_dispose(@FFMPointer long Remapping);
        int findReferencesInFile(@FFMByValue CXCursor.FFM cursor, @FFMPointer long file, @FFMByValue CXCursorAndRangeVisitor.FFM visitor);
        int findIncludesInFile(@FFMPointer long TU, @FFMPointer long file, @FFMByValue CXCursorAndRangeVisitor.FFM visitor);
        @FFMBooleanInt boolean index_isEntityObjCContainerKind(@FFMUnsigned int kind);
        @FFMPointer long index_getObjCContainerDeclInfo(@FFMPointer long info);
        @FFMPointer long index_getObjCInterfaceDeclInfo(@FFMPointer long info);
        @FFMPointer long index_getObjCCategoryDeclInfo(@FFMPointer long info);
        @FFMPointer long index_getObjCProtocolRefListInfo(@FFMPointer long info);
        @FFMPointer long index_getObjCPropertyDeclInfo(@FFMPointer long info);
        @FFMPointer long index_getIBOutletCollectionAttrInfo(@FFMPointer long info);
        @FFMPointer long index_getCXXClassDeclInfo(@FFMPointer long info);
        @FFMPointer long index_getClientContainer(@FFMPointer long info);
        void index_setClientContainer(@FFMPointer long info, @FFMPointer long container);
        @FFMPointer long index_getClientEntity(@FFMPointer long info);
        void index_setClientEntity(@FFMPointer long info, @FFMPointer long entity);
        @FFMPointer long IndexAction_create(@FFMPointer long CIdx);
        void IndexAction_dispose(@FFMPointer long action);
        int indexSourceFile(@FFMPointer long action, @FFMNullable @FFMPointer long client_data, @FFMPointer long index_callbacks, @FFMUnsigned int index_callbacks_size, @FFMUnsigned int index_options, @FFMPointer long source_filename, @FFMNullable @FFMPointer long command_line_args, int num_command_line_args, @FFMNullable @FFMPointer long unsaved_files, @FFMUnsigned int num_unsaved_files, @FFMNullable @FFMPointer long out_TU, @FFMUnsigned int TU_options);
        int indexSourceFileFullArgv(@FFMPointer long action, @FFMNullable @FFMPointer long client_data, @FFMPointer long index_callbacks, @FFMUnsigned int index_callbacks_size, @FFMUnsigned int index_options, @FFMPointer long source_filename, @FFMPointer long command_line_args, int num_command_line_args, @FFMNullable @FFMPointer long unsaved_files, @FFMUnsigned int num_unsaved_files, @FFMNullable @FFMPointer long out_TU, @FFMUnsigned int TU_options);
        @FFMBooleanInt boolean indexTranslationUnit(@FFMPointer long action, @FFMNullable @FFMPointer long client_data, @FFMPointer long index_callbacks, @FFMUnsigned int index_callbacks_size, @FFMUnsigned int index_options, @FFMPointer long TU);
        void indexLoc_getFileLocation(@FFMByValue CXIdxLoc.FFM loc, @FFMNullable @FFMPointer long indexFile, @FFMNullable @FFMPointer long file, @FFMNullable @FFMPointer long line, @FFMNullable @FFMPointer long column, @FFMNullable @FFMPointer long offset);
        @FFMByValue CXSourceLocation.FFM indexLoc_getCXSourceLocation(SegmentAllocator __allocator, @FFMByValue CXIdxLoc.FFM loc);
        @FFMBooleanInt boolean Type_visitFields(@FFMByValue CXType.FFM T, @FFMPointer long visitor, @FFMNullable @FFMPointer long client_data);
        @FFMBooleanInt boolean visitCXXBaseClasses(@FFMByValue CXType.FFM T, @FFMPointer long visitor, @FFMNullable @FFMPointer long client_data);
        @FFMBooleanInt boolean visitCXXMethods(@FFMByValue CXType.FFM T, @FFMPointer long visitor, @FFMNullable @FFMPointer long client_data);
        @FFMByValue CXString.FFM getBinaryOperatorKindSpelling(SegmentAllocator __allocator, @FFMUnsigned int kind);
        int getCursorBinaryOperatorKind(@FFMByValue CXCursor.FFM cursor);
        @FFMByValue CXString.FFM getUnaryOperatorKindSpelling(SegmentAllocator __allocator, @FFMUnsigned int kind);
        int getCursorUnaryOperatorKind(@FFMByValue CXCursor.FFM cursor);
    }

    /** Returns the CLANG {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return CLANG;
    }

    public static final int
        CINDEX_VERSION_MAJOR = 0,
        CINDEX_VERSION_MINOR = 64,
        CINDEX_VERSION       = CINDEX_VERSION_MAJOR*10000 + CINDEX_VERSION_MINOR;

    public static final String CINDEX_VERSION_STRING = "0.64";

    public static final int
        CXError_Success          = 0,
        CXError_Failure          = 1,
        CXError_Crashed          = 2,
        CXError_InvalidArguments = 3,
        CXError_ASTReadError     = 4;

    public static final int
        CXAvailability_Available     = 0,
        CXAvailability_Deprecated    = 1,
        CXAvailability_NotAvailable  = 2,
        CXAvailability_NotAccessible = 3;

    public static final int
        CXCursor_ExceptionSpecificationKind_None             = 0,
        CXCursor_ExceptionSpecificationKind_DynamicNone      = 1,
        CXCursor_ExceptionSpecificationKind_Dynamic          = 2,
        CXCursor_ExceptionSpecificationKind_MSAny            = 3,
        CXCursor_ExceptionSpecificationKind_BasicNoexcept    = 4,
        CXCursor_ExceptionSpecificationKind_ComputedNoexcept = 5,
        CXCursor_ExceptionSpecificationKind_Unevaluated      = 6,
        CXCursor_ExceptionSpecificationKind_Uninstantiated   = 7,
        CXCursor_ExceptionSpecificationKind_Unparsed         = 8,
        CXCursor_ExceptionSpecificationKind_NoThrow          = 9;

    public static final int
        CXChoice_Default  = 0,
        CXChoice_Enabled  = 1,
        CXChoice_Disabled = 2;

    public static final int
        CXGlobalOpt_None                                = 0x0,
        CXGlobalOpt_ThreadBackgroundPriorityForIndexing = 0x1,
        CXGlobalOpt_ThreadBackgroundPriorityForEditing  = 0x2,
        CXGlobalOpt_ThreadBackgroundPriorityForAll      = CXGlobalOpt_ThreadBackgroundPriorityForIndexing | CXGlobalOpt_ThreadBackgroundPriorityForEditing;

    public static final int
        CXDiagnostic_Ignored = 0,
        CXDiagnostic_Note    = 1,
        CXDiagnostic_Warning = 2,
        CXDiagnostic_Error   = 3,
        CXDiagnostic_Fatal   = 4;

    public static final int
        CXLoadDiag_None        = 0,
        CXLoadDiag_Unknown     = 1,
        CXLoadDiag_CannotLoad  = 2,
        CXLoadDiag_InvalidFile = 3;

    public static final int
        CXDiagnostic_DisplaySourceLocation = 0x01,
        CXDiagnostic_DisplayColumn         = 0x02,
        CXDiagnostic_DisplaySourceRanges   = 0x04,
        CXDiagnostic_DisplayOption         = 0x08,
        CXDiagnostic_DisplayCategoryId     = 0x10,
        CXDiagnostic_DisplayCategoryName   = 0x20;

    public static final int
        CXTranslationUnit_None                                 = 0x0,
        CXTranslationUnit_DetailedPreprocessingRecord          = 0x01,
        CXTranslationUnit_Incomplete                           = 0x02,
        CXTranslationUnit_PrecompiledPreamble                  = 0x04,
        CXTranslationUnit_CacheCompletionResults               = 0x08,
        CXTranslationUnit_ForSerialization                     = 0x10,
        CXTranslationUnit_CXXChainedPCH                        = 0x20,
        CXTranslationUnit_SkipFunctionBodies                   = 0x40,
        CXTranslationUnit_IncludeBriefCommentsInCodeCompletion = 0x80,
        CXTranslationUnit_CreatePreambleOnFirstParse           = 0x100,
        CXTranslationUnit_KeepGoing                            = 0x200,
        CXTranslationUnit_SingleFileParse                      = 0x400,
        CXTranslationUnit_LimitSkipFunctionBodiesToPreamble    = 0x800,
        CXTranslationUnit_IncludeAttributedTypes               = 0x1000,
        CXTranslationUnit_VisitImplicitAttributes              = 0x2000,
        CXTranslationUnit_IgnoreNonErrorsFromIncludedFiles     = 0x4000,
        CXTranslationUnit_RetainExcludedConditionalBlocks      = 0x8000;

    public static final int CXSaveTranslationUnit_None = 0x0;

    public static final int
        CXSaveError_None              = 0,
        CXSaveError_Unknown           = 1,
        CXSaveError_TranslationErrors = 2,
        CXSaveError_InvalidTU         = 3;

    public static final int CXReparse_None = 0x0;

    public static final int
        CXTUResourceUsage_AST                                = 1,
        CXTUResourceUsage_Identifiers                        = 2,
        CXTUResourceUsage_Selectors                          = 3,
        CXTUResourceUsage_GlobalCompletionResults            = 4,
        CXTUResourceUsage_SourceManagerContentCache          = 5,
        CXTUResourceUsage_AST_SideTables                     = 6,
        CXTUResourceUsage_SourceManager_Membuffer_Malloc     = 7,
        CXTUResourceUsage_SourceManager_Membuffer_MMap       = 8,
        CXTUResourceUsage_ExternalASTSource_Membuffer_Malloc = 9,
        CXTUResourceUsage_ExternalASTSource_Membuffer_MMap   = 10,
        CXTUResourceUsage_Preprocessor                       = 11,
        CXTUResourceUsage_PreprocessingRecord                = 12,
        CXTUResourceUsage_SourceManager_DataStructures       = 13,
        CXTUResourceUsage_Preprocessor_HeaderSearch          = 14,
        CXTUResourceUsage_MEMORY_IN_BYTES_BEGIN              = CXTUResourceUsage_AST,
        CXTUResourceUsage_MEMORY_IN_BYTES_END                = CXTUResourceUsage_Preprocessor_HeaderSearch,
        CXTUResourceUsage_First                              = CXTUResourceUsage_AST,
        CXTUResourceUsage_Last                               = CXTUResourceUsage_Preprocessor_HeaderSearch;

    public static final int
        CXCursor_UnexposedDecl                                    = 1,
        CXCursor_StructDecl                                       = 2,
        CXCursor_UnionDecl                                        = 3,
        CXCursor_ClassDecl                                        = 4,
        CXCursor_EnumDecl                                         = 5,
        CXCursor_FieldDecl                                        = 6,
        CXCursor_EnumConstantDecl                                 = 7,
        CXCursor_FunctionDecl                                     = 8,
        CXCursor_VarDecl                                          = 9,
        CXCursor_ParmDecl                                         = 10,
        CXCursor_ObjCInterfaceDecl                                = 11,
        CXCursor_ObjCCategoryDecl                                 = 12,
        CXCursor_ObjCProtocolDecl                                 = 13,
        CXCursor_ObjCPropertyDecl                                 = 14,
        CXCursor_ObjCIvarDecl                                     = 15,
        CXCursor_ObjCInstanceMethodDecl                           = 16,
        CXCursor_ObjCClassMethodDecl                              = 17,
        CXCursor_ObjCImplementationDecl                           = 18,
        CXCursor_ObjCCategoryImplDecl                             = 19,
        CXCursor_TypedefDecl                                      = 20,
        CXCursor_CXXMethod                                        = 21,
        CXCursor_Namespace                                        = 22,
        CXCursor_LinkageSpec                                      = 23,
        CXCursor_Constructor                                      = 24,
        CXCursor_Destructor                                       = 25,
        CXCursor_ConversionFunction                               = 26,
        CXCursor_TemplateTypeParameter                            = 27,
        CXCursor_NonTypeTemplateParameter                         = 28,
        CXCursor_TemplateTemplateParameter                        = 29,
        CXCursor_FunctionTemplate                                 = 30,
        CXCursor_ClassTemplate                                    = 31,
        CXCursor_ClassTemplatePartialSpecialization               = 32,
        CXCursor_NamespaceAlias                                   = 33,
        CXCursor_UsingDirective                                   = 34,
        CXCursor_UsingDeclaration                                 = 35,
        CXCursor_TypeAliasDecl                                    = 36,
        CXCursor_ObjCSynthesizeDecl                               = 37,
        CXCursor_ObjCDynamicDecl                                  = 38,
        CXCursor_CXXAccessSpecifier                               = 39,
        CXCursor_FirstDecl                                        = CXCursor_UnexposedDecl,
        CXCursor_LastDecl                                         = CXCursor_CXXAccessSpecifier,
        CXCursor_FirstRef                                         = 40,
        CXCursor_ObjCSuperClassRef                                = 40,
        CXCursor_ObjCProtocolRef                                  = 41,
        CXCursor_ObjCClassRef                                     = 42,
        CXCursor_TypeRef                                          = 43,
        CXCursor_CXXBaseSpecifier                                 = 44,
        CXCursor_TemplateRef                                      = 45,
        CXCursor_NamespaceRef                                     = 46,
        CXCursor_MemberRef                                        = 47,
        CXCursor_LabelRef                                         = 48,
        CXCursor_OverloadedDeclRef                                = 49,
        CXCursor_VariableRef                                      = 50,
        CXCursor_LastRef                                          = CXCursor_VariableRef,
        CXCursor_FirstInvalid                                     = 70,
        CXCursor_InvalidFile                                      = 70,
        CXCursor_NoDeclFound                                      = 71,
        CXCursor_NotImplemented                                   = 72,
        CXCursor_InvalidCode                                      = 73,
        CXCursor_LastInvalid                                      = CXCursor_InvalidCode,
        CXCursor_FirstExpr                                        = 100,
        CXCursor_UnexposedExpr                                    = 100,
        CXCursor_DeclRefExpr                                      = 101,
        CXCursor_MemberRefExpr                                    = 102,
        CXCursor_CallExpr                                         = 103,
        CXCursor_ObjCMessageExpr                                  = 104,
        CXCursor_BlockExpr                                        = 105,
        CXCursor_IntegerLiteral                                   = 106,
        CXCursor_FloatingLiteral                                  = 107,
        CXCursor_ImaginaryLiteral                                 = 108,
        CXCursor_StringLiteral                                    = 109,
        CXCursor_CharacterLiteral                                 = 110,
        CXCursor_ParenExpr                                        = 111,
        CXCursor_UnaryOperator                                    = 112,
        CXCursor_ArraySubscriptExpr                               = 113,
        CXCursor_BinaryOperator                                   = 114,
        CXCursor_CompoundAssignOperator                           = 115,
        CXCursor_ConditionalOperator                              = 116,
        CXCursor_CStyleCastExpr                                   = 117,
        CXCursor_CompoundLiteralExpr                              = 118,
        CXCursor_InitListExpr                                     = 119,
        CXCursor_AddrLabelExpr                                    = 120,
        CXCursor_StmtExpr                                         = 121,
        CXCursor_GenericSelectionExpr                             = 122,
        CXCursor_GNUNullExpr                                      = 123,
        CXCursor_CXXStaticCastExpr                                = 124,
        CXCursor_CXXDynamicCastExpr                               = 125,
        CXCursor_CXXReinterpretCastExpr                           = 126,
        CXCursor_CXXConstCastExpr                                 = 127,
        CXCursor_CXXFunctionalCastExpr                            = 128,
        CXCursor_CXXTypeidExpr                                    = 129,
        CXCursor_CXXBoolLiteralExpr                               = 130,
        CXCursor_CXXNullPtrLiteralExpr                            = 131,
        CXCursor_CXXThisExpr                                      = 132,
        CXCursor_CXXThrowExpr                                     = 133,
        CXCursor_CXXNewExpr                                       = 134,
        CXCursor_CXXDeleteExpr                                    = 135,
        CXCursor_UnaryExpr                                        = 136,
        CXCursor_ObjCStringLiteral                                = 137,
        CXCursor_ObjCEncodeExpr                                   = 138,
        CXCursor_ObjCSelectorExpr                                 = 139,
        CXCursor_ObjCProtocolExpr                                 = 140,
        CXCursor_ObjCBridgedCastExpr                              = 141,
        CXCursor_PackExpansionExpr                                = 142,
        CXCursor_SizeOfPackExpr                                   = 143,
        CXCursor_LambdaExpr                                       = 144,
        CXCursor_ObjCBoolLiteralExpr                              = 145,
        CXCursor_ObjCSelfExpr                                     = 146,
        CXCursor_ArraySectionExpr                                 = 147,
        CXCursor_ObjCAvailabilityCheckExpr                        = 148,
        CXCursor_FixedPointLiteral                                = 149,
        CXCursor_OMPArrayShapingExpr                              = 150,
        CXCursor_OMPIteratorExpr                                  = 151,
        CXCursor_CXXAddrspaceCastExpr                             = 152,
        CXCursor_ConceptSpecializationExpr                        = 153,
        CXCursor_RequiresExpr                                     = 154,
        CXCursor_CXXParenListInitExpr                             = 155,
        CXCursor_PackIndexingExpr                                 = 156,
        CXCursor_LastExpr                                         = CXCursor_PackIndexingExpr,
        CXCursor_FirstStmt                                        = 200,
        CXCursor_UnexposedStmt                                    = 200,
        CXCursor_LabelStmt                                        = 201,
        CXCursor_CompoundStmt                                     = 202,
        CXCursor_CaseStmt                                         = 203,
        CXCursor_DefaultStmt                                      = 204,
        CXCursor_IfStmt                                           = 205,
        CXCursor_SwitchStmt                                       = 206,
        CXCursor_WhileStmt                                        = 207,
        CXCursor_DoStmt                                           = 208,
        CXCursor_ForStmt                                          = 209,
        CXCursor_GotoStmt                                         = 210,
        CXCursor_IndirectGotoStmt                                 = 211,
        CXCursor_ContinueStmt                                     = 212,
        CXCursor_BreakStmt                                        = 213,
        CXCursor_ReturnStmt                                       = 214,
        CXCursor_GCCAsmStmt                                       = 215,
        CXCursor_AsmStmt                                          = CXCursor_GCCAsmStmt,
        CXCursor_ObjCAtTryStmt                                    = 216,
        CXCursor_ObjCAtCatchStmt                                  = 217,
        CXCursor_ObjCAtFinallyStmt                                = 218,
        CXCursor_ObjCAtThrowStmt                                  = 219,
        CXCursor_ObjCAtSynchronizedStmt                           = 220,
        CXCursor_ObjCAutoreleasePoolStmt                          = 221,
        CXCursor_ObjCForCollectionStmt                            = 222,
        CXCursor_CXXCatchStmt                                     = 223,
        CXCursor_CXXTryStmt                                       = 224,
        CXCursor_CXXForRangeStmt                                  = 225,
        CXCursor_SEHTryStmt                                       = 226,
        CXCursor_SEHExceptStmt                                    = 227,
        CXCursor_SEHFinallyStmt                                   = 228,
        CXCursor_MSAsmStmt                                        = 229,
        CXCursor_NullStmt                                         = 230,
        CXCursor_DeclStmt                                         = 231,
        CXCursor_OMPParallelDirective                             = 232,
        CXCursor_OMPSimdDirective                                 = 233,
        CXCursor_OMPForDirective                                  = 234,
        CXCursor_OMPSectionsDirective                             = 235,
        CXCursor_OMPSectionDirective                              = 236,
        CXCursor_OMPSingleDirective                               = 237,
        CXCursor_OMPParallelForDirective                          = 238,
        CXCursor_OMPParallelSectionsDirective                     = 239,
        CXCursor_OMPTaskDirective                                 = 240,
        CXCursor_OMPMasterDirective                               = 241,
        CXCursor_OMPCriticalDirective                             = 242,
        CXCursor_OMPTaskyieldDirective                            = 243,
        CXCursor_OMPBarrierDirective                              = 244,
        CXCursor_OMPTaskwaitDirective                             = 245,
        CXCursor_OMPFlushDirective                                = 246,
        CXCursor_SEHLeaveStmt                                     = 247,
        CXCursor_OMPOrderedDirective                              = 248,
        CXCursor_OMPAtomicDirective                               = 249,
        CXCursor_OMPForSimdDirective                              = 250,
        CXCursor_OMPParallelForSimdDirective                      = 251,
        CXCursor_OMPTargetDirective                               = 252,
        CXCursor_OMPTeamsDirective                                = 253,
        CXCursor_OMPTaskgroupDirective                            = 254,
        CXCursor_OMPCancellationPointDirective                    = 255,
        CXCursor_OMPCancelDirective                               = 256,
        CXCursor_OMPTargetDataDirective                           = 257,
        CXCursor_OMPTaskLoopDirective                             = 258,
        CXCursor_OMPTaskLoopSimdDirective                         = 259,
        CXCursor_OMPDistributeDirective                           = 260,
        CXCursor_OMPTargetEnterDataDirective                      = 261,
        CXCursor_OMPTargetExitDataDirective                       = 262,
        CXCursor_OMPTargetParallelDirective                       = 263,
        CXCursor_OMPTargetParallelForDirective                    = 264,
        CXCursor_OMPTargetUpdateDirective                         = 265,
        CXCursor_OMPDistributeParallelForDirective                = 266,
        CXCursor_OMPDistributeParallelForSimdDirective            = 267,
        CXCursor_OMPDistributeSimdDirective                       = 268,
        CXCursor_OMPTargetParallelForSimdDirective                = 269,
        CXCursor_OMPTargetSimdDirective                           = 270,
        CXCursor_OMPTeamsDistributeDirective                      = 271,
        CXCursor_OMPTeamsDistributeSimdDirective                  = 272,
        CXCursor_OMPTeamsDistributeParallelForSimdDirective       = 273,
        CXCursor_OMPTeamsDistributeParallelForDirective           = 274,
        CXCursor_OMPTargetTeamsDirective                          = 275,
        CXCursor_OMPTargetTeamsDistributeDirective                = 276,
        CXCursor_OMPTargetTeamsDistributeParallelForDirective     = 277,
        CXCursor_OMPTargetTeamsDistributeParallelForSimdDirective = 278,
        CXCursor_OMPTargetTeamsDistributeSimdDirective            = 279,
        CXCursor_BuiltinBitCastExpr                               = 280,
        CXCursor_OMPMasterTaskLoopDirective                       = 281,
        CXCursor_OMPParallelMasterTaskLoopDirective               = 282,
        CXCursor_OMPMasterTaskLoopSimdDirective                   = 283,
        CXCursor_OMPParallelMasterTaskLoopSimdDirective           = 284,
        CXCursor_OMPParallelMasterDirective                       = 285,
        CXCursor_OMPDepobjDirective                               = 286,
        CXCursor_OMPScanDirective                                 = 287,
        CXCursor_OMPTileDirective                                 = 288,
        CXCursor_OMPCanonicalLoop                                 = 289,
        CXCursor_OMPInteropDirective                              = 290,
        CXCursor_OMPDispatchDirective                             = 291,
        CXCursor_OMPMaskedDirective                               = 292,
        CXCursor_OMPUnrollDirective                               = 293,
        CXCursor_OMPMetaDirective                                 = 294,
        CXCursor_OMPGenericLoopDirective                          = 295,
        CXCursor_OMPTeamsGenericLoopDirective                     = 296,
        CXCursor_OMPTargetTeamsGenericLoopDirective               = 297,
        CXCursor_OMPParallelGenericLoopDirective                  = 298,
        CXCursor_OMPTargetParallelGenericLoopDirective            = 299,
        CXCursor_OMPParallelMaskedDirective                       = 300,
        CXCursor_OMPMaskedTaskLoopDirective                       = 301,
        CXCursor_OMPMaskedTaskLoopSimdDirective                   = 302,
        CXCursor_OMPParallelMaskedTaskLoopDirective               = 303,
        CXCursor_OMPParallelMaskedTaskLoopSimdDirective           = 304,
        CXCursor_OMPErrorDirective                                = 305,
        CXCursor_OMPScopeDirective                                = 306,
        CXCursor_OMPReverseDirective                              = 307,
        CXCursor_OMPInterchangeDirective                          = 308,
        CXCursor_OMPAssumeDirective                               = 309,
        CXCursor_OMPStripeDirective                               = 310,
        CXCursor_OMPFuseDirective                                 = 311,
        CXCursor_OpenACCComputeConstruct                          = 320,
        CXCursor_OpenACCLoopConstruct                             = 321,
        CXCursor_OpenACCCombinedConstruct                         = 322,
        CXCursor_OpenACCDataConstruct                             = 323,
        CXCursor_OpenACCEnterDataConstruct                        = 324,
        CXCursor_OpenACCExitDataConstruct                         = 325,
        CXCursor_OpenACCHostDataConstruct                         = 326,
        CXCursor_OpenACCWaitConstruct                             = 327,
        CXCursor_OpenACCInitConstruct                             = 328,
        CXCursor_OpenACCShutdownConstruct                         = 329,
        CXCursor_OpenACCSetConstruct                              = 330,
        CXCursor_OpenACCUpdateConstruct                           = 331,
        CXCursor_OpenACCAtomicConstruct                           = 332,
        CXCursor_OpenACCCacheConstruct                            = 333,
        CXCursor_LastStmt                                         = CXCursor_OpenACCCacheConstruct,
        CXCursor_TranslationUnit                                  = 350,
        CXCursor_FirstAttr                                        = 400,
        CXCursor_UnexposedAttr                                    = 400,
        CXCursor_IBActionAttr                                     = 401,
        CXCursor_IBOutletAttr                                     = 402,
        CXCursor_IBOutletCollectionAttr                           = 403,
        CXCursor_CXXFinalAttr                                     = 404,
        CXCursor_CXXOverrideAttr                                  = 405,
        CXCursor_AnnotateAttr                                     = 406,
        CXCursor_AsmLabelAttr                                     = 407,
        CXCursor_PackedAttr                                       = 408,
        CXCursor_PureAttr                                         = 409,
        CXCursor_ConstAttr                                        = 410,
        CXCursor_NoDuplicateAttr                                  = 411,
        CXCursor_CUDAConstantAttr                                 = 412,
        CXCursor_CUDADeviceAttr                                   = 413,
        CXCursor_CUDAGlobalAttr                                   = 414,
        CXCursor_CUDAHostAttr                                     = 415,
        CXCursor_CUDASharedAttr                                   = 416,
        CXCursor_VisibilityAttr                                   = 417,
        CXCursor_DLLExport                                        = 418,
        CXCursor_DLLImport                                        = 419,
        CXCursor_NSReturnsRetained                                = 420,
        CXCursor_NSReturnsNotRetained                             = 421,
        CXCursor_NSReturnsAutoreleased                            = 422,
        CXCursor_NSConsumesSelf                                   = 423,
        CXCursor_NSConsumed                                       = 424,
        CXCursor_ObjCException                                    = 425,
        CXCursor_ObjCNSObject                                     = 426,
        CXCursor_ObjCIndependentClass                             = 427,
        CXCursor_ObjCPreciseLifetime                              = 428,
        CXCursor_ObjCReturnsInnerPointer                          = 429,
        CXCursor_ObjCRequiresSuper                                = 430,
        CXCursor_ObjCRootClass                                    = 431,
        CXCursor_ObjCSubclassingRestricted                        = 432,
        CXCursor_ObjCExplicitProtocolImpl                         = 433,
        CXCursor_ObjCDesignatedInitializer                        = 434,
        CXCursor_ObjCRuntimeVisible                               = 435,
        CXCursor_ObjCBoxable                                      = 436,
        CXCursor_FlagEnum                                         = 437,
        CXCursor_ConvergentAttr                                   = 438,
        CXCursor_WarnUnusedAttr                                   = 439,
        CXCursor_WarnUnusedResultAttr                             = 440,
        CXCursor_AlignedAttr                                      = 441,
        CXCursor_LastAttr                                         = CXCursor_AlignedAttr,
        CXCursor_PreprocessingDirective                           = 500,
        CXCursor_MacroDefinition                                  = 501,
        CXCursor_MacroExpansion                                   = 502,
        CXCursor_MacroInstantiation                               = CXCursor_MacroExpansion,
        CXCursor_InclusionDirective                               = 503,
        CXCursor_FirstPreprocessing                               = CXCursor_PreprocessingDirective,
        CXCursor_LastPreprocessing                                = CXCursor_InclusionDirective,
        CXCursor_ModuleImportDecl                                 = 600,
        CXCursor_TypeAliasTemplateDecl                            = 601,
        CXCursor_StaticAssert                                     = 602,
        CXCursor_FriendDecl                                       = 603,
        CXCursor_ConceptDecl                                      = 604,
        CXCursor_FirstExtraDecl                                   = CXCursor_ModuleImportDecl,
        CXCursor_LastExtraDecl                                    = CXCursor_ConceptDecl,
        CXCursor_OverloadCandidate                                = 700;

    public static final int
        CXLinkage_Invalid        = 0,
        CXLinkage_NoLinkage      = 1,
        CXLinkage_Internal       = 2,
        CXLinkage_UniqueExternal = 3,
        CXLinkage_External       = 4;

    public static final int
        CXVisibility_Invalid   = 0,
        CXVisibility_Hidden    = 1,
        CXVisibility_Protected = 2,
        CXVisibility_Default   = 3;

    public static final int
        CXLanguage_Invalid   = 0,
        CXLanguage_C         = 1,
        CXLanguage_ObjC      = 2,
        CXLanguage_CPlusPlus = 3;

    public static final int
        CXTLS_None    = 0,
        CXTLS_Dynamic = 1,
        CXTLS_Static  = 2;

    public static final int
        CXType_Invalid                                              = 0,
        CXType_Unexposed                                            = 1,
        CXType_Void                                                 = 2,
        CXType_Bool                                                 = 3,
        CXType_Char_U                                               = 4,
        CXType_UChar                                                = 5,
        CXType_Char16                                               = 6,
        CXType_Char32                                               = 7,
        CXType_UShort                                               = 8,
        CXType_UInt                                                 = 9,
        CXType_ULong                                                = 10,
        CXType_ULongLong                                            = 11,
        CXType_UInt128                                              = 12,
        CXType_Char_S                                               = 13,
        CXType_SChar                                                = 14,
        CXType_WChar                                                = 15,
        CXType_Short                                                = 16,
        CXType_Int                                                  = 17,
        CXType_Long                                                 = 18,
        CXType_LongLong                                             = 19,
        CXType_Int128                                               = 20,
        CXType_Float                                                = 21,
        CXType_Double                                               = 22,
        CXType_LongDouble                                           = 23,
        CXType_NullPtr                                              = 24,
        CXType_Overload                                             = 25,
        CXType_Dependent                                            = 26,
        CXType_ObjCId                                               = 27,
        CXType_ObjCClass                                            = 28,
        CXType_ObjCSel                                              = 29,
        CXType_Float128                                             = 30,
        CXType_Half                                                 = 31,
        CXType_Float16                                              = 32,
        CXType_ShortAccum                                           = 33,
        CXType_Accum                                                = 34,
        CXType_LongAccum                                            = 35,
        CXType_UShortAccum                                          = 36,
        CXType_UAccum                                               = 37,
        CXType_ULongAccum                                           = 38,
        CXType_BFloat16                                             = 39,
        CXType_Ibm128                                               = 40,
        CXType_FirstBuiltin                                         = CXType_Void,
        CXType_LastBuiltin                                          = CXType_Ibm128,
        CXType_Complex                                              = 100,
        CXType_Pointer                                              = 101,
        CXType_BlockPointer                                         = 102,
        CXType_LValueReference                                      = 103,
        CXType_RValueReference                                      = 104,
        CXType_Record                                               = 105,
        CXType_Enum                                                 = 106,
        CXType_Typedef                                              = 107,
        CXType_ObjCInterface                                        = 108,
        CXType_ObjCObjectPointer                                    = 109,
        CXType_FunctionNoProto                                      = 110,
        CXType_FunctionProto                                        = 111,
        CXType_ConstantArray                                        = 112,
        CXType_Vector                                               = 113,
        CXType_IncompleteArray                                      = 114,
        CXType_VariableArray                                        = 115,
        CXType_DependentSizedArray                                  = 116,
        CXType_MemberPointer                                        = 117,
        CXType_Auto                                                 = 118,
        CXType_Elaborated                                           = 119,
        CXType_Pipe                                                 = 120,
        CXType_OCLImage1dRO                                         = 121,
        CXType_OCLImage1dArrayRO                                    = 122,
        CXType_OCLImage1dBufferRO                                   = 123,
        CXType_OCLImage2dRO                                         = 124,
        CXType_OCLImage2dArrayRO                                    = 125,
        CXType_OCLImage2dDepthRO                                    = 126,
        CXType_OCLImage2dArrayDepthRO                               = 127,
        CXType_OCLImage2dMSAARO                                     = 128,
        CXType_OCLImage2dArrayMSAARO                                = 129,
        CXType_OCLImage2dMSAADepthRO                                = 130,
        CXType_OCLImage2dArrayMSAADepthRO                           = 131,
        CXType_OCLImage3dRO                                         = 132,
        CXType_OCLImage1dWO                                         = 133,
        CXType_OCLImage1dArrayWO                                    = 134,
        CXType_OCLImage1dBufferWO                                   = 135,
        CXType_OCLImage2dWO                                         = 136,
        CXType_OCLImage2dArrayWO                                    = 137,
        CXType_OCLImage2dDepthWO                                    = 138,
        CXType_OCLImage2dArrayDepthWO                               = 139,
        CXType_OCLImage2dMSAAWO                                     = 140,
        CXType_OCLImage2dArrayMSAAWO                                = 141,
        CXType_OCLImage2dMSAADepthWO                                = 142,
        CXType_OCLImage2dArrayMSAADepthWO                           = 143,
        CXType_OCLImage3dWO                                         = 144,
        CXType_OCLImage1dRW                                         = 145,
        CXType_OCLImage1dArrayRW                                    = 146,
        CXType_OCLImage1dBufferRW                                   = 147,
        CXType_OCLImage2dRW                                         = 148,
        CXType_OCLImage2dArrayRW                                    = 149,
        CXType_OCLImage2dDepthRW                                    = 150,
        CXType_OCLImage2dArrayDepthRW                               = 151,
        CXType_OCLImage2dMSAARW                                     = 152,
        CXType_OCLImage2dArrayMSAARW                                = 153,
        CXType_OCLImage2dMSAADepthRW                                = 154,
        CXType_OCLImage2dArrayMSAADepthRW                           = 155,
        CXType_OCLImage3dRW                                         = 156,
        CXType_OCLSampler                                           = 157,
        CXType_OCLEvent                                             = 158,
        CXType_OCLQueue                                             = 159,
        CXType_OCLReserveID                                         = 160,
        CXType_ObjCObject                                           = 161,
        CXType_ObjCTypeParam                                        = 162,
        CXType_Attributed                                           = 163,
        CXType_OCLIntelSubgroupAVCMcePayload                        = 164,
        CXType_OCLIntelSubgroupAVCImePayload                        = 165,
        CXType_OCLIntelSubgroupAVCRefPayload                        = 166,
        CXType_OCLIntelSubgroupAVCSicPayload                        = 167,
        CXType_OCLIntelSubgroupAVCMceResult                         = 168,
        CXType_OCLIntelSubgroupAVCImeResult                         = 169,
        CXType_OCLIntelSubgroupAVCRefResult                         = 170,
        CXType_OCLIntelSubgroupAVCSicResult                         = 171,
        CXType_OCLIntelSubgroupAVCImeResultSingleReferenceStreamout = 172,
        CXType_OCLIntelSubgroupAVCImeResultDualReferenceStreamout   = 173,
        CXType_OCLIntelSubgroupAVCImeSingleReferenceStreamin        = 174,
        CXType_OCLIntelSubgroupAVCImeDualReferenceStreamin          = 175,
        CXType_OCLIntelSubgroupAVCImeResultSingleRefStreamout       = 172,
        CXType_OCLIntelSubgroupAVCImeResultDualRefStreamout         = 173,
        CXType_OCLIntelSubgroupAVCImeSingleRefStreamin              = 174,
        CXType_OCLIntelSubgroupAVCImeDualRefStreamin                = 175,
        CXType_ExtVector                                            = 176,
        CXType_Atomic                                               = 177,
        CXType_BTFTagAttributed                                     = 178,
        CXType_HLSLResource                                         = 179,
        CXType_HLSLAttributedResource                               = 180,
        CXType_HLSLInlineSpirv                                      = 181;

    public static final int
        CXCallingConv_Default            = 0,
        CXCallingConv_C                  = 1,
        CXCallingConv_X86StdCall         = 2,
        CXCallingConv_X86FastCall        = 3,
        CXCallingConv_X86ThisCall        = 4,
        CXCallingConv_X86Pascal          = 5,
        CXCallingConv_AAPCS              = 6,
        CXCallingConv_AAPCS_VFP          = 7,
        CXCallingConv_X86RegCall         = 8,
        CXCallingConv_IntelOclBicc       = 9,
        CXCallingConv_Win64              = 10,
        CXCallingConv_X86_64Win64        = CXCallingConv_Win64,
        CXCallingConv_X86_64SysV         = 11,
        CXCallingConv_X86VectorCall      = 12,
        CXCallingConv_Swift              = 13,
        CXCallingConv_PreserveMost       = 14,
        CXCallingConv_PreserveAll        = 15,
        CXCallingConv_AArch64VectorCall  = 16,
        CXCallingConv_SwiftAsync         = 17,
        CXCallingConv_AArch64SVEPCS      = 18,
        CXCallingConv_M68kRTD            = 19,
        CXCallingConv_PreserveNone       = 20,
        CXCallingConv_RISCVVectorCall    = 21,
        CXCallingConv_RISCVVLSCall_32    = 22,
        CXCallingConv_RISCVVLSCall_64    = 23,
        CXCallingConv_RISCVVLSCall_128   = 24,
        CXCallingConv_RISCVVLSCall_256   = 25,
        CXCallingConv_RISCVVLSCall_512   = 26,
        CXCallingConv_RISCVVLSCall_1024  = 27,
        CXCallingConv_RISCVVLSCall_2048  = 28,
        CXCallingConv_RISCVVLSCall_4096  = 29,
        CXCallingConv_RISCVVLSCall_8192  = 30,
        CXCallingConv_RISCVVLSCall_16384 = 31,
        CXCallingConv_RISCVVLSCall_32768 = 32,
        CXCallingConv_RISCVVLSCall_65536 = 33,
        CXCallingConv_Invalid            = 100,
        CXCallingConv_Unexposed          = 200;

    public static final int
        CXTemplateArgumentKind_Null              = 0,
        CXTemplateArgumentKind_Type              = 1,
        CXTemplateArgumentKind_Declaration       = 2,
        CXTemplateArgumentKind_NullPtr           = 3,
        CXTemplateArgumentKind_Integral          = 4,
        CXTemplateArgumentKind_Template          = 5,
        CXTemplateArgumentKind_TemplateExpansion = 6,
        CXTemplateArgumentKind_Expression        = 7,
        CXTemplateArgumentKind_Pack              = 8,
        CXTemplateArgumentKind_Invalid           = 9;

    public static final int
        CXTypeNullability_NonNull        = 0,
        CXTypeNullability_Nullable       = 1,
        CXTypeNullability_Unspecified    = 2,
        CXTypeNullability_Invalid        = 3,
        CXTypeNullability_NullableResult = 4;

    public static final int
        CXTypeLayoutError_Invalid          = -1,
        CXTypeLayoutError_Incomplete       = -2,
        CXTypeLayoutError_Dependent        = -3,
        CXTypeLayoutError_NotConstantSize  = -4,
        CXTypeLayoutError_InvalidFieldName = -5,
        CXTypeLayoutError_Undeduced        = -6;

    public static final int
        CXRefQualifier_None   = 0,
        CXRefQualifier_LValue = 1,
        CXRefQualifier_RValue = 2;

    public static final int
        CX_CXXInvalidAccessSpecifier = 0,
        CX_CXXPublic                 = 1,
        CX_CXXProtected              = 2,
        CX_CXXPrivate                = 3;

    public static final int
        CX_SC_Invalid              = 0,
        CX_SC_None                 = 1,
        CX_SC_Extern               = 2,
        CX_SC_Static               = 3,
        CX_SC_PrivateExtern        = 4,
        CX_SC_OpenCLWorkGroupLocal = 5,
        CX_SC_Auto                 = 6,
        CX_SC_Register             = 7;

    public static final int
        CX_BO_Invalid   = 0,
        CX_BO_PtrMemD   = 1,
        CX_BO_PtrMemI   = 2,
        CX_BO_Mul       = 3,
        CX_BO_Div       = 4,
        CX_BO_Rem       = 5,
        CX_BO_Add       = 6,
        CX_BO_Sub       = 7,
        CX_BO_Shl       = 8,
        CX_BO_Shr       = 9,
        CX_BO_Cmp       = 10,
        CX_BO_LT        = 11,
        CX_BO_GT        = 12,
        CX_BO_LE        = 13,
        CX_BO_GE        = 14,
        CX_BO_EQ        = 15,
        CX_BO_NE        = 16,
        CX_BO_And       = 17,
        CX_BO_Xor       = 18,
        CX_BO_Or        = 19,
        CX_BO_LAnd      = 20,
        CX_BO_LOr       = 21,
        CX_BO_Assign    = 22,
        CX_BO_MulAssign = 23,
        CX_BO_DivAssign = 24,
        CX_BO_RemAssign = 25,
        CX_BO_AddAssign = 26,
        CX_BO_SubAssign = 27,
        CX_BO_ShlAssign = 28,
        CX_BO_ShrAssign = 29,
        CX_BO_AndAssign = 30,
        CX_BO_XorAssign = 31,
        CX_BO_OrAssign  = 32,
        CX_BO_Comma     = 33,
        CX_BO_LAST      = CX_BO_Comma;

    public static final int
        CXChildVisit_Break    = 0,
        CXChildVisit_Continue = 1,
        CXChildVisit_Recurse  = 2;

    public static final int
        CXPrintingPolicy_Indentation                           = 0,
        CXPrintingPolicy_SuppressSpecifiers                    = 1,
        CXPrintingPolicy_SuppressTagKeyword                    = 2,
        CXPrintingPolicy_IncludeTagDefinition                  = 3,
        CXPrintingPolicy_SuppressScope                         = 4,
        CXPrintingPolicy_SuppressUnwrittenScope                = 5,
        CXPrintingPolicy_SuppressInitializers                  = 6,
        CXPrintingPolicy_ConstantArraySizeAsWritten            = 7,
        CXPrintingPolicy_AnonymousTagLocations                 = 8,
        CXPrintingPolicy_SuppressStrongLifetime                = 9,
        CXPrintingPolicy_SuppressLifetimeQualifiers            = 10,
        CXPrintingPolicy_SuppressTemplateArgsInCXXConstructors = 11,
        CXPrintingPolicy_Bool                                  = 12,
        CXPrintingPolicy_Restrict                              = 13,
        CXPrintingPolicy_Alignof                               = 14,
        CXPrintingPolicy_UnderscoreAlignof                     = 15,
        CXPrintingPolicy_UseVoidForZeroParams                  = 16,
        CXPrintingPolicy_TerseOutput                           = 17,
        CXPrintingPolicy_PolishForDeclaration                  = 18,
        CXPrintingPolicy_Half                                  = 19,
        CXPrintingPolicy_MSWChar                               = 20,
        CXPrintingPolicy_IncludeNewlines                       = 21,
        CXPrintingPolicy_MSVCFormatting                        = 22,
        CXPrintingPolicy_ConstantsAsWritten                    = 23,
        CXPrintingPolicy_SuppressImplicitBase                  = 24,
        CXPrintingPolicy_FullyQualifiedName                    = 25,
        CXPrintingPolicy_LastProperty                          = CXPrintingPolicy_FullyQualifiedName;

    public static final int
        CXObjCPropertyAttr_noattr            = 0x00,
        CXObjCPropertyAttr_readonly          = 0x01,
        CXObjCPropertyAttr_getter            = 0x02,
        CXObjCPropertyAttr_assign            = 0x04,
        CXObjCPropertyAttr_readwrite         = 0x08,
        CXObjCPropertyAttr_retain            = 0x10,
        CXObjCPropertyAttr_copy              = 0x20,
        CXObjCPropertyAttr_nonatomic         = 0x40,
        CXObjCPropertyAttr_setter            = 0x80,
        CXObjCPropertyAttr_atomic            = 0x100,
        CXObjCPropertyAttr_weak              = 0x200,
        CXObjCPropertyAttr_strong            = 0x400,
        CXObjCPropertyAttr_unsafe_unretained = 0x800,
        CXObjCPropertyAttr_class             = 0x1000;

    public static final int
        CXObjCDeclQualifier_None   = 0x0,
        CXObjCDeclQualifier_In     = 0x1,
        CXObjCDeclQualifier_Inout  = 0x2,
        CXObjCDeclQualifier_Out    = 0x4,
        CXObjCDeclQualifier_Bycopy = 0x8,
        CXObjCDeclQualifier_Byref  = 0x10,
        CXObjCDeclQualifier_Oneway = 0x20;

    public static final int
        CXNameRange_WantQualifier    = 0x1,
        CXNameRange_WantTemplateArgs = 0x2,
        CXNameRange_WantSinglePiece  = 0x4;

    public static final int
        CXToken_Punctuation = 0,
        CXToken_Keyword     = 1,
        CXToken_Identifier  = 2,
        CXToken_Literal     = 3,
        CXToken_Comment     = 4;

    public static final int
        CXCompletionChunk_Optional         = 0,
        CXCompletionChunk_TypedText        = 1,
        CXCompletionChunk_Text             = 2,
        CXCompletionChunk_Placeholder      = 3,
        CXCompletionChunk_Informative      = 4,
        CXCompletionChunk_CurrentParameter = 5,
        CXCompletionChunk_LeftParen        = 6,
        CXCompletionChunk_RightParen       = 7,
        CXCompletionChunk_LeftBracket      = 8,
        CXCompletionChunk_RightBracket     = 9,
        CXCompletionChunk_LeftBrace        = 10,
        CXCompletionChunk_RightBrace       = 11,
        CXCompletionChunk_LeftAngle        = 12,
        CXCompletionChunk_RightAngle       = 13,
        CXCompletionChunk_Comma            = 14,
        CXCompletionChunk_ResultType       = 15,
        CXCompletionChunk_Colon            = 16,
        CXCompletionChunk_SemiColon        = 17,
        CXCompletionChunk_Equal            = 18,
        CXCompletionChunk_HorizontalSpace  = 19,
        CXCompletionChunk_VerticalSpace    = 20;

    public static final int
        CXCodeComplete_IncludeMacros                = 0x01,
        CXCodeComplete_IncludeCodePatterns          = 0x02,
        CXCodeComplete_IncludeBriefComments         = 0x04,
        CXCodeComplete_SkipPreamble                 = 0x08,
        CXCodeComplete_IncludeCompletionsWithFixIts = 0x10;

    public static final int
        CXCompletionContext_Unexposed           = 0,
        CXCompletionContext_AnyType             = 1 << 0,
        CXCompletionContext_AnyValue            = 1 << 1,
        CXCompletionContext_ObjCObjectValue     = 1 << 2,
        CXCompletionContext_ObjCSelectorValue   = 1 << 3,
        CXCompletionContext_CXXClassTypeValue   = 1 << 4,
        CXCompletionContext_DotMemberAccess     = 1 << 5,
        CXCompletionContext_ArrowMemberAccess   = 1 << 6,
        CXCompletionContext_ObjCPropertyAccess  = 1 << 7,
        CXCompletionContext_EnumTag             = 1 << 8,
        CXCompletionContext_UnionTag            = 1 << 9,
        CXCompletionContext_StructTag           = 1 << 10,
        CXCompletionContext_ClassTag            = 1 << 11,
        CXCompletionContext_Namespace           = 1 << 12,
        CXCompletionContext_NestedNameSpecifier = 1 << 13,
        CXCompletionContext_ObjCInterface       = 1 << 14,
        CXCompletionContext_ObjCProtocol        = 1 << 15,
        CXCompletionContext_ObjCCategory        = 1 << 16,
        CXCompletionContext_ObjCInstanceMessage = 1 << 17,
        CXCompletionContext_ObjCClassMessage    = 1 << 18,
        CXCompletionContext_ObjCSelectorName    = 1 << 19,
        CXCompletionContext_MacroName           = 1 << 20,
        CXCompletionContext_NaturalLanguage     = 1 << 21,
        CXCompletionContext_IncludedFile        = 1 << 22,
        CXCompletionContext_Unknown             = ((1 << 23) - 1);

    public static final int
        CXEval_Int            = 1,
        CXEval_Float          = 2,
        CXEval_ObjCStrLiteral = 3,
        CXEval_StrLiteral     = 4,
        CXEval_CFStr          = 5,
        CXEval_Other          = 6,
        CXEval_UnExposed      = 0;

    public static final int
        CXVisit_Break    = 0,
        CXVisit_Continue = 1;

    public static final int
        CXResult_Success    = 0,
        CXResult_Invalid    = 1,
        CXResult_VisitBreak = 2;

    public static final int
        CXIdxEntity_Unexposed             = 0,
        CXIdxEntity_Typedef               = 1,
        CXIdxEntity_Function              = 2,
        CXIdxEntity_Variable              = 3,
        CXIdxEntity_Field                 = 4,
        CXIdxEntity_EnumConstant          = 5,
        CXIdxEntity_ObjCClass             = 6,
        CXIdxEntity_ObjCProtocol          = 7,
        CXIdxEntity_ObjCCategory          = 8,
        CXIdxEntity_ObjCInstanceMethod    = 9,
        CXIdxEntity_ObjCClassMethod       = 10,
        CXIdxEntity_ObjCProperty          = 11,
        CXIdxEntity_ObjCIvar              = 12,
        CXIdxEntity_Enum                  = 13,
        CXIdxEntity_Struct                = 14,
        CXIdxEntity_Union                 = 15,
        CXIdxEntity_CXXClass              = 16,
        CXIdxEntity_CXXNamespace          = 17,
        CXIdxEntity_CXXNamespaceAlias     = 18,
        CXIdxEntity_CXXStaticVariable     = 19,
        CXIdxEntity_CXXStaticMethod       = 20,
        CXIdxEntity_CXXInstanceMethod     = 21,
        CXIdxEntity_CXXConstructor        = 22,
        CXIdxEntity_CXXDestructor         = 23,
        CXIdxEntity_CXXConversionFunction = 24,
        CXIdxEntity_CXXTypeAlias          = 25,
        CXIdxEntity_CXXInterface          = 26,
        CXIdxEntity_CXXConcept            = 27;

    public static final int
        CXIdxEntityLang_None  = 0,
        CXIdxEntityLang_C     = 1,
        CXIdxEntityLang_ObjC  = 2,
        CXIdxEntityLang_CXX   = 3,
        CXIdxEntityLang_Swift = 4;

    public static final int
        CXIdxEntity_NonTemplate                   = 0,
        CXIdxEntity_Template                      = 1,
        CXIdxEntity_TemplatePartialSpecialization = 2,
        CXIdxEntity_TemplateSpecialization        = 3;

    public static final int
        CXIdxAttr_Unexposed          = 0,
        CXIdxAttr_IBAction           = 1,
        CXIdxAttr_IBOutlet           = 2,
        CXIdxAttr_IBOutletCollection = 3;

    public static final int CXIdxDeclFlag_Skipped = 0x1;

    public static final int
        CXIdxObjCContainer_ForwardRef     = 0,
        CXIdxObjCContainer_Interface      = 1,
        CXIdxObjCContainer_Implementation = 2;

    public static final int
        CXIdxEntityRef_Direct   = 1,
        CXIdxEntityRef_Implicit = 2;

    public static final int
        CXSymbolRole_None        = 0,
        CXSymbolRole_Declaration = 1 << 0,
        CXSymbolRole_Definition  = 1 << 1,
        CXSymbolRole_Reference   = 1 << 2,
        CXSymbolRole_Read        = 1 << 3,
        CXSymbolRole_Write       = 1 << 4,
        CXSymbolRole_Call        = 1 << 5,
        CXSymbolRole_Dynamic     = 1 << 6,
        CXSymbolRole_AddressOf   = 1 << 7,
        CXSymbolRole_Implicit    = 1 << 8;

    public static final int
        CXIndexOpt_None                                = 0x0,
        CXIndexOpt_SuppressRedundantRefs               = 0x1,
        CXIndexOpt_IndexFunctionLocalSymbols           = 0x2,
        CXIndexOpt_IndexImplicitTemplateInstantiations = 0x4,
        CXIndexOpt_SuppressWarnings                    = 0x8,
        CXIndexOpt_SkipParsedBodiesInSession           = 0x10;

    public static final int
        CXBinaryOperator_Invalid   = 0,
        CXBinaryOperator_PtrMemD   = 1,
        CXBinaryOperator_PtrMemI   = 2,
        CXBinaryOperator_Mul       = 3,
        CXBinaryOperator_Div       = 4,
        CXBinaryOperator_Rem       = 5,
        CXBinaryOperator_Add       = 6,
        CXBinaryOperator_Sub       = 7,
        CXBinaryOperator_Shl       = 8,
        CXBinaryOperator_Shr       = 9,
        CXBinaryOperator_Cmp       = 10,
        CXBinaryOperator_LT        = 11,
        CXBinaryOperator_GT        = 12,
        CXBinaryOperator_LE        = 13,
        CXBinaryOperator_GE        = 14,
        CXBinaryOperator_EQ        = 15,
        CXBinaryOperator_NE        = 16,
        CXBinaryOperator_And       = 17,
        CXBinaryOperator_Xor       = 18,
        CXBinaryOperator_Or        = 19,
        CXBinaryOperator_LAnd      = 20,
        CXBinaryOperator_LOr       = 21,
        CXBinaryOperator_Assign    = 22,
        CXBinaryOperator_MulAssign = 23,
        CXBinaryOperator_DivAssign = 24,
        CXBinaryOperator_RemAssign = 25,
        CXBinaryOperator_AddAssign = 26,
        CXBinaryOperator_SubAssign = 27,
        CXBinaryOperator_ShlAssign = 28,
        CXBinaryOperator_ShrAssign = 29,
        CXBinaryOperator_AndAssign = 30,
        CXBinaryOperator_XorAssign = 31,
        CXBinaryOperator_OrAssign  = 32,
        CXBinaryOperator_Comma     = 33,
        CXBinaryOperator_Last      = CXBinaryOperator_Comma;

    public static final int
        CXUnaryOperator_Invalid   = 0,
        CXUnaryOperator_PostInc   = 1,
        CXUnaryOperator_PostDec   = 2,
        CXUnaryOperator_PreInc    = 3,
        CXUnaryOperator_PreDec    = 4,
        CXUnaryOperator_AddrOf    = 5,
        CXUnaryOperator_Deref     = 6,
        CXUnaryOperator_Plus      = 7,
        CXUnaryOperator_Minus     = 8,
        CXUnaryOperator_Not       = 9,
        CXUnaryOperator_LNot      = 10,
        CXUnaryOperator_Real      = 11,
        CXUnaryOperator_Imag      = 12,
        CXUnaryOperator_Extension = 13,
        CXUnaryOperator_Coawait   = 14;

    protected ClangIndex() {
        throw new UnsupportedOperationException();
    }

    // --- [ clang_getCString ] ---

    /** {@code char const * clang_getCString(CXString string)} */
    public static long nclang_getCString(long string) {
        return $.getCString(CXString.$.ofAddress(string));
    }

    /** {@code char const * clang_getCString(CXString string)} */
    public static @Nullable @NativeType("char const *") String clang_getCString(CXString string) {
        var __result = nclang_getCString(string.address());
        return memUTF8Safe(__result);
    }

    // --- [ clang_disposeString ] ---

    /** {@code void clang_disposeString(CXString string)} */
    public static void nclang_disposeString(long string) {
        $.disposeString(CXString.$.ofAddress(string));
    }

    /** {@code void clang_disposeString(CXString string)} */
    public static void clang_disposeString(CXString string) {
        nclang_disposeString(string.address());
    }

    // --- [ clang_disposeStringSet ] ---

    /** {@code void clang_disposeStringSet(CXStringSet * set)} */
    public static void clang_disposeStringSet(@NativeType("CXStringSet *") CXStringSet set) {
        $.disposeStringSet(set.address());
    }

    // --- [ clang_createIndex ] ---

    /** {@code CXIndex clang_createIndex(int excludeDeclarationsFromPCH, int displayDiagnostics)} */
    public static @NativeType("CXIndex") long clang_createIndex(@NativeType("int") boolean excludeDeclarationsFromPCH, @NativeType("int") boolean displayDiagnostics) {
        return $.createIndex(excludeDeclarationsFromPCH, displayDiagnostics);
    }

    // --- [ clang_disposeIndex ] ---

    /** {@code void clang_disposeIndex(CXIndex index)} */
    public static void clang_disposeIndex(@NativeType("CXIndex") long index) {
        $.disposeIndex(index);
    }

    // --- [ clang_createIndexWithOptions ] ---

    /** {@code CXIndex clang_createIndexWithOptions(CXIndexOptions const * options)} */
    public static @NativeType("CXIndex") long clang_createIndexWithOptions(@NativeType("CXIndexOptions const *") CXIndexOptions options) {
        return $.createIndexWithOptions(options.address());
    }

    // --- [ clang_CXIndex_setGlobalOptions ] ---

    /** {@code void clang_CXIndex_setGlobalOptions(CXIndex index, unsigned options)} */
    public static void clang_CXIndex_setGlobalOptions(@NativeType("CXIndex") long index, @NativeType("unsigned") int options) {
        $.CXIndex_setGlobalOptions(index, options);
    }

    // --- [ clang_CXIndex_getGlobalOptions ] ---

    /** {@code unsigned clang_CXIndex_getGlobalOptions(CXIndex index)} */
    public static @NativeType("unsigned") int clang_CXIndex_getGlobalOptions(@NativeType("CXIndex") long index) {
        return $.CXIndex_getGlobalOptions(index);
    }

    // --- [ clang_CXIndex_setInvocationEmissionPathOption ] ---

    /** {@code void clang_CXIndex_setInvocationEmissionPathOption(CXIndex index, char const * Path)} */
    public static void clang_CXIndex_setInvocationEmissionPathOption(@NativeType("CXIndex") long index, @Nullable @NativeType("char const *") ByteBuffer Path) {
        if (CHECKS) {
            checkNT1Safe(Path);
        }
        $.CXIndex_setInvocationEmissionPathOption(index, memAddressSafe(Path));
    }

    /** {@code void clang_CXIndex_setInvocationEmissionPathOption(CXIndex index, char const * Path)} */
    public static void clang_CXIndex_setInvocationEmissionPathOption(@NativeType("CXIndex") long index, @Nullable @NativeType("char const *") CharSequence Path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(Path, true);
            var PathEncoded = Path == null ? NULL : stack.getPointerAddress();
            $.CXIndex_setInvocationEmissionPathOption(index, PathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_getFileName ] ---

    /** {@code CXString clang_getFileName(CXFile SFile)} */
    public static void nclang_getFileName(long SFile, long __result) {
        $.getFileName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), SFile);
    }

    /** {@code CXString clang_getFileName(CXFile SFile)} */
    public static CXString clang_getFileName(@NativeType("CXFile") long SFile, CXString __result) {
        nclang_getFileName(SFile, __result.address());
        return __result;
    }

    // --- [ clang_getFileTime ] ---

    /** {@code time_t clang_getFileTime(CXFile SFile)} */
    public static @NativeType("time_t") long clang_getFileTime(@NativeType("CXFile") long SFile) {
        return $.getFileTime(SFile);
    }

    // --- [ clang_getFileUniqueID ] ---

    /** {@code int clang_getFileUniqueID(CXFile file, CXFileUniqueID * outID)} */
    public static int clang_getFileUniqueID(@NativeType("CXFile") long file, @NativeType("CXFileUniqueID *") CXFileUniqueID outID) {
        return $.getFileUniqueID(file, outID.address());
    }

    // --- [ clang_isFileMultipleIncludeGuarded ] ---

    /** {@code unsigned clang_isFileMultipleIncludeGuarded(CXTranslationUnit tu, CXFile file)} */
    public static @NativeType("unsigned") boolean clang_isFileMultipleIncludeGuarded(@NativeType("CXTranslationUnit") long tu, @NativeType("CXFile") long file) {
        return $.isFileMultipleIncludeGuarded(tu, file);
    }

    // --- [ clang_getFile ] ---

    /** {@code CXFile clang_getFile(CXTranslationUnit tu, char const * file_name)} */
    public static @NativeType("CXFile") long clang_getFile(@NativeType("CXTranslationUnit") long tu, @NativeType("char const *") ByteBuffer file_name) {
        if (CHECKS) {
            checkNT1(file_name);
        }
        return $.getFile(tu, memAddress(file_name));
    }

    /** {@code CXFile clang_getFile(CXTranslationUnit tu, char const * file_name)} */
    public static @NativeType("CXFile") long clang_getFile(@NativeType("CXTranslationUnit") long tu, @NativeType("char const *") CharSequence file_name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file_name, true);
            var file_nameEncoded = stack.getPointerAddress();
            return $.getFile(tu, file_nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_getFileContents ] ---

    /** {@code char const * clang_getFileContents(CXTranslationUnit tu, CXFile file, size_t * size)} */
    public static @Nullable @NativeType("char const *") ByteBuffer clang_getFileContents(@NativeType("CXTranslationUnit") long tu, @NativeType("CXFile") long file) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var size = stack.callocPointer(1);
        try {
            var __result = $.getFileContents(tu, file, memAddress(size));
            return memByteBufferSafe(__result, (int)size.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_File_isEqual ] ---

    /** {@code int clang_File_isEqual(CXFile file1, CXFile file2)} */
    public static @NativeType("int") boolean clang_File_isEqual(@NativeType("CXFile") long file1, @NativeType("CXFile") long file2) {
        return $.File_isEqual(file1, file2);
    }

    // --- [ clang_File_tryGetRealPathName ] ---

    /** {@code CXString clang_File_tryGetRealPathName(CXFile file)} */
    public static void nclang_File_tryGetRealPathName(long file, long __result) {
        $.File_tryGetRealPathName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), file);
    }

    /** {@code CXString clang_File_tryGetRealPathName(CXFile file)} */
    public static CXString clang_File_tryGetRealPathName(@NativeType("CXFile") long file, CXString __result) {
        nclang_File_tryGetRealPathName(file, __result.address());
        return __result;
    }

    // --- [ clang_getNullLocation ] ---

    /** {@code CXSourceLocation clang_getNullLocation(void)} */
    public static void nclang_getNullLocation(long __result) {
        $.getNullLocation((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size));
    }

    /** {@code CXSourceLocation clang_getNullLocation(void)} */
    public static CXSourceLocation clang_getNullLocation(CXSourceLocation __result) {
        nclang_getNullLocation(__result.address());
        return __result;
    }

    // --- [ clang_equalLocations ] ---

    /** {@code unsigned clang_equalLocations(CXSourceLocation loc1, CXSourceLocation loc2)} */
    public static int nclang_equalLocations(long loc1, long loc2) {
        return $.equalLocations(CXSourceLocation.$.ofAddress(loc1), CXSourceLocation.$.ofAddress(loc2)) ? 1 : 0;
    }

    /** {@code unsigned clang_equalLocations(CXSourceLocation loc1, CXSourceLocation loc2)} */
    public static @NativeType("unsigned") boolean clang_equalLocations(CXSourceLocation loc1, CXSourceLocation loc2) {
        return nclang_equalLocations(loc1.address(), loc2.address()) != 0;
    }

    // --- [ clang_isBeforeInTranslationUnit ] ---

    /** {@code unsigned clang_isBeforeInTranslationUnit(CXSourceLocation loc1, CXSourceLocation loc2)} */
    public static int nclang_isBeforeInTranslationUnit(long loc1, long loc2) {
        return $.isBeforeInTranslationUnit(CXSourceLocation.$.ofAddress(loc1), CXSourceLocation.$.ofAddress(loc2)) ? 1 : 0;
    }

    /** {@code unsigned clang_isBeforeInTranslationUnit(CXSourceLocation loc1, CXSourceLocation loc2)} */
    public static @NativeType("unsigned") boolean clang_isBeforeInTranslationUnit(CXSourceLocation loc1, CXSourceLocation loc2) {
        return nclang_isBeforeInTranslationUnit(loc1.address(), loc2.address()) != 0;
    }

    // --- [ clang_getLocation ] ---

    /** {@code CXSourceLocation clang_getLocation(CXTranslationUnit tu, CXFile file, unsigned line, unsigned column)} */
    public static void nclang_getLocation(long tu, long file, int line, int column, long __result) {
        $.getLocation((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), tu, file, line, column);
    }

    /** {@code CXSourceLocation clang_getLocation(CXTranslationUnit tu, CXFile file, unsigned line, unsigned column)} */
    public static CXSourceLocation clang_getLocation(@NativeType("CXTranslationUnit") long tu, @NativeType("CXFile") long file, @NativeType("unsigned") int line, @NativeType("unsigned") int column, CXSourceLocation __result) {
        nclang_getLocation(tu, file, line, column, __result.address());
        return __result;
    }

    // --- [ clang_getLocationForOffset ] ---

    /** {@code CXSourceLocation clang_getLocationForOffset(CXTranslationUnit tu, CXFile file, unsigned offset)} */
    public static void nclang_getLocationForOffset(long tu, long file, int offset, long __result) {
        $.getLocationForOffset((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), tu, file, offset);
    }

    /** {@code CXSourceLocation clang_getLocationForOffset(CXTranslationUnit tu, CXFile file, unsigned offset)} */
    public static CXSourceLocation clang_getLocationForOffset(@NativeType("CXTranslationUnit") long tu, @NativeType("CXFile") long file, @NativeType("unsigned") int offset, CXSourceLocation __result) {
        nclang_getLocationForOffset(tu, file, offset, __result.address());
        return __result;
    }

    // --- [ clang_Location_isInSystemHeader ] ---

    /** {@code int clang_Location_isInSystemHeader(CXSourceLocation location)} */
    public static int nclang_Location_isInSystemHeader(long location) {
        return $.Location_isInSystemHeader(CXSourceLocation.$.ofAddress(location)) ? 1 : 0;
    }

    /** {@code int clang_Location_isInSystemHeader(CXSourceLocation location)} */
    public static @NativeType("int") boolean clang_Location_isInSystemHeader(CXSourceLocation location) {
        return nclang_Location_isInSystemHeader(location.address()) != 0;
    }

    // --- [ clang_Location_isFromMainFile ] ---

    /** {@code int clang_Location_isFromMainFile(CXSourceLocation location)} */
    public static int nclang_Location_isFromMainFile(long location) {
        return $.Location_isFromMainFile(CXSourceLocation.$.ofAddress(location)) ? 1 : 0;
    }

    /** {@code int clang_Location_isFromMainFile(CXSourceLocation location)} */
    public static @NativeType("int") boolean clang_Location_isFromMainFile(CXSourceLocation location) {
        return nclang_Location_isFromMainFile(location.address()) != 0;
    }

    // --- [ clang_getNullRange ] ---

    /** {@code CXSourceRange clang_getNullRange(void)} */
    public static void nclang_getNullRange(long __result) {
        $.getNullRange((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size));
    }

    /** {@code CXSourceRange clang_getNullRange(void)} */
    public static CXSourceRange clang_getNullRange(CXSourceRange __result) {
        nclang_getNullRange(__result.address());
        return __result;
    }

    // --- [ clang_getRange ] ---

    /** {@code CXSourceRange clang_getRange(CXSourceLocation begin, CXSourceLocation end)} */
    public static void nclang_getRange(long begin, long end, long __result) {
        $.getRange((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXSourceLocation.$.ofAddress(begin), CXSourceLocation.$.ofAddress(end));
    }

    /** {@code CXSourceRange clang_getRange(CXSourceLocation begin, CXSourceLocation end)} */
    public static CXSourceRange clang_getRange(CXSourceLocation begin, CXSourceLocation end, CXSourceRange __result) {
        nclang_getRange(begin.address(), end.address(), __result.address());
        return __result;
    }

    // --- [ clang_equalRanges ] ---

    /** {@code unsigned clang_equalRanges(CXSourceRange range1, CXSourceRange range2)} */
    public static int nclang_equalRanges(long range1, long range2) {
        return $.equalRanges(CXSourceRange.$.ofAddress(range1), CXSourceRange.$.ofAddress(range2)) ? 1 : 0;
    }

    /** {@code unsigned clang_equalRanges(CXSourceRange range1, CXSourceRange range2)} */
    public static @NativeType("unsigned") boolean clang_equalRanges(CXSourceRange range1, CXSourceRange range2) {
        return nclang_equalRanges(range1.address(), range2.address()) != 0;
    }

    // --- [ clang_Range_isNull ] ---

    /** {@code int clang_Range_isNull(CXSourceRange range)} */
    public static int nclang_Range_isNull(long range) {
        return $.Range_isNull(CXSourceRange.$.ofAddress(range)) ? 1 : 0;
    }

    /** {@code int clang_Range_isNull(CXSourceRange range)} */
    public static @NativeType("int") boolean clang_Range_isNull(CXSourceRange range) {
        return nclang_Range_isNull(range.address()) != 0;
    }

    // --- [ clang_getExpansionLocation ] ---

    /** {@code void clang_getExpansionLocation(CXSourceLocation location, CXFile * file, unsigned * line, unsigned * column, unsigned * offset)} */
    public static void nclang_getExpansionLocation(long location, long file, long line, long column, long offset) {
        $.getExpansionLocation(CXSourceLocation.$.ofAddress(location), file, line, column, offset);
    }

    /** {@code void clang_getExpansionLocation(CXSourceLocation location, CXFile * file, unsigned * line, unsigned * column, unsigned * offset)} */
    public static void clang_getExpansionLocation(CXSourceLocation location, @Nullable @NativeType("CXFile *") PointerBuffer file, @Nullable @NativeType("unsigned *") IntBuffer line, @Nullable @NativeType("unsigned *") IntBuffer column, @Nullable @NativeType("unsigned *") IntBuffer offset) {
        if (CHECKS) {
            checkSafe(file, 1);
            checkSafe(line, 1);
            checkSafe(column, 1);
            checkSafe(offset, 1);
        }
        nclang_getExpansionLocation(location.address(), memAddressSafe(file), memAddressSafe(line), memAddressSafe(column), memAddressSafe(offset));
    }

    // --- [ clang_getPresumedLocation ] ---

    /** {@code void clang_getPresumedLocation(CXSourceLocation location, CXString * filename, unsigned * line, unsigned * column)} */
    public static void nclang_getPresumedLocation(long location, long filename, long line, long column) {
        $.getPresumedLocation(CXSourceLocation.$.ofAddress(location), filename, line, column);
    }

    /** {@code void clang_getPresumedLocation(CXSourceLocation location, CXString * filename, unsigned * line, unsigned * column)} */
    public static void clang_getPresumedLocation(CXSourceLocation location, @NativeType("CXString *") CXString.@Nullable Buffer filename, @Nullable @NativeType("unsigned *") IntBuffer line, @Nullable @NativeType("unsigned *") IntBuffer column) {
        if (CHECKS) {
            checkSafe(filename, 1);
            checkSafe(line, 1);
            checkSafe(column, 1);
        }
        nclang_getPresumedLocation(location.address(), memAddressSafe(filename), memAddressSafe(line), memAddressSafe(column));
    }

    // --- [ clang_getSpellingLocation ] ---

    /** {@code void clang_getSpellingLocation(CXSourceLocation location, CXFile * file, unsigned * line, unsigned * column, unsigned * offset)} */
    public static void nclang_getSpellingLocation(long location, long file, long line, long column, long offset) {
        $.getSpellingLocation(CXSourceLocation.$.ofAddress(location), file, line, column, offset);
    }

    /** {@code void clang_getSpellingLocation(CXSourceLocation location, CXFile * file, unsigned * line, unsigned * column, unsigned * offset)} */
    public static void clang_getSpellingLocation(CXSourceLocation location, @Nullable @NativeType("CXFile *") PointerBuffer file, @Nullable @NativeType("unsigned *") IntBuffer line, @Nullable @NativeType("unsigned *") IntBuffer column, @Nullable @NativeType("unsigned *") IntBuffer offset) {
        if (CHECKS) {
            checkSafe(file, 1);
            checkSafe(line, 1);
            checkSafe(column, 1);
            checkSafe(offset, 1);
        }
        nclang_getSpellingLocation(location.address(), memAddressSafe(file), memAddressSafe(line), memAddressSafe(column), memAddressSafe(offset));
    }

    // --- [ clang_getFileLocation ] ---

    /** {@code void clang_getFileLocation(CXSourceLocation location, CXFile * file, unsigned * line, unsigned * column, unsigned * offset)} */
    public static void nclang_getFileLocation(long location, long file, long line, long column, long offset) {
        $.getFileLocation(CXSourceLocation.$.ofAddress(location), file, line, column, offset);
    }

    /** {@code void clang_getFileLocation(CXSourceLocation location, CXFile * file, unsigned * line, unsigned * column, unsigned * offset)} */
    public static void clang_getFileLocation(CXSourceLocation location, @Nullable @NativeType("CXFile *") PointerBuffer file, @Nullable @NativeType("unsigned *") IntBuffer line, @Nullable @NativeType("unsigned *") IntBuffer column, @Nullable @NativeType("unsigned *") IntBuffer offset) {
        if (CHECKS) {
            checkSafe(file, 1);
            checkSafe(line, 1);
            checkSafe(column, 1);
            checkSafe(offset, 1);
        }
        nclang_getFileLocation(location.address(), memAddressSafe(file), memAddressSafe(line), memAddressSafe(column), memAddressSafe(offset));
    }

    // --- [ clang_getRangeStart ] ---

    /** {@code CXSourceLocation clang_getRangeStart(CXSourceRange range)} */
    public static void nclang_getRangeStart(long range, long __result) {
        $.getRangeStart((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXSourceRange.$.ofAddress(range));
    }

    /** {@code CXSourceLocation clang_getRangeStart(CXSourceRange range)} */
    public static CXSourceLocation clang_getRangeStart(CXSourceRange range, CXSourceLocation __result) {
        nclang_getRangeStart(range.address(), __result.address());
        return __result;
    }

    // --- [ clang_getRangeEnd ] ---

    /** {@code CXSourceLocation clang_getRangeEnd(CXSourceRange range)} */
    public static void nclang_getRangeEnd(long range, long __result) {
        $.getRangeEnd((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXSourceRange.$.ofAddress(range));
    }

    /** {@code CXSourceLocation clang_getRangeEnd(CXSourceRange range)} */
    public static CXSourceLocation clang_getRangeEnd(CXSourceRange range, CXSourceLocation __result) {
        nclang_getRangeEnd(range.address(), __result.address());
        return __result;
    }

    // --- [ clang_getSkippedRanges ] ---

    /** {@code CXSourceRangeList * clang_getSkippedRanges(CXTranslationUnit tu, CXFile file)} */
    public static @Nullable @NativeType("CXSourceRangeList *") CXSourceRangeList clang_getSkippedRanges(@NativeType("CXTranslationUnit") long tu, @NativeType("CXFile") long file) {
        var __result = $.getSkippedRanges(tu, file);
        return CXSourceRangeList.createSafe(__result);
    }

    // --- [ clang_getAllSkippedRanges ] ---

    /** {@code CXSourceRangeList * clang_getAllSkippedRanges(CXTranslationUnit tu)} */
    public static @Nullable @NativeType("CXSourceRangeList *") CXSourceRangeList clang_getAllSkippedRanges(@NativeType("CXTranslationUnit") long tu) {
        var __result = $.getAllSkippedRanges(tu);
        return CXSourceRangeList.createSafe(__result);
    }

    // --- [ clang_disposeSourceRangeList ] ---

    /** {@code void clang_disposeSourceRangeList(CXSourceRangeList * ranges)} */
    public static void clang_disposeSourceRangeList(@NativeType("CXSourceRangeList *") CXSourceRangeList ranges) {
        $.disposeSourceRangeList(ranges.address());
    }

    // --- [ clang_getNumDiagnosticsInSet ] ---

    /** {@code unsigned clang_getNumDiagnosticsInSet(CXDiagnosticSet Diags)} */
    public static @NativeType("unsigned") int clang_getNumDiagnosticsInSet(@NativeType("CXDiagnosticSet") long Diags) {
        return $.getNumDiagnosticsInSet(Diags);
    }

    // --- [ clang_getDiagnosticInSet ] ---

    /** {@code CXDiagnostic clang_getDiagnosticInSet(CXDiagnosticSet Diags, unsigned Index)} */
    public static @NativeType("CXDiagnostic") long clang_getDiagnosticInSet(@NativeType("CXDiagnosticSet") long Diags, @NativeType("unsigned") int Index) {
        return $.getDiagnosticInSet(Diags, Index);
    }

    // --- [ clang_loadDiagnostics ] ---

    /** {@code CXDiagnosticSet clang_loadDiagnostics(char const * file, enum CXLoadDiag_Error * error, CXString * errorString)} */
    public static @NativeType("CXDiagnosticSet") long clang_loadDiagnostics(@NativeType("char const *") ByteBuffer file, @NativeType("enum CXLoadDiag_Error *") IntBuffer error, @NativeType("CXString *") CXString errorString) {
        if (CHECKS) {
            checkNT1(file);
            check(error, 1);
        }
        return $.loadDiagnostics(memAddress(file), memAddress(error), errorString.address());
    }

    /** {@code CXDiagnosticSet clang_loadDiagnostics(char const * file, enum CXLoadDiag_Error * error, CXString * errorString)} */
    public static @NativeType("CXDiagnosticSet") long clang_loadDiagnostics(@NativeType("char const *") CharSequence file, @NativeType("enum CXLoadDiag_Error *") IntBuffer error, @NativeType("CXString *") CXString errorString) {
        if (CHECKS) {
            check(error, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            return $.loadDiagnostics(fileEncoded, memAddress(error), errorString.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_disposeDiagnosticSet ] ---

    /** {@code void clang_disposeDiagnosticSet(CXDiagnosticSet Diags)} */
    public static void clang_disposeDiagnosticSet(@NativeType("CXDiagnosticSet") long Diags) {
        $.disposeDiagnosticSet(Diags);
    }

    // --- [ clang_getChildDiagnostics ] ---

    /** {@code CXDiagnosticSet clang_getChildDiagnostics(CXDiagnostic D)} */
    public static @NativeType("CXDiagnosticSet") long clang_getChildDiagnostics(@NativeType("CXDiagnostic") long D) {
        return $.getChildDiagnostics(D);
    }

    // --- [ clang_getNumDiagnostics ] ---

    /** {@code unsigned clang_getNumDiagnostics(CXTranslationUnit Unit)} */
    public static @NativeType("unsigned") int clang_getNumDiagnostics(@NativeType("CXTranslationUnit") long Unit) {
        return $.getNumDiagnostics(Unit);
    }

    // --- [ clang_getDiagnostic ] ---

    /** {@code CXDiagnostic clang_getDiagnostic(CXTranslationUnit Unit, unsigned Index)} */
    public static @NativeType("CXDiagnostic") long clang_getDiagnostic(@NativeType("CXTranslationUnit") long Unit, @NativeType("unsigned") int Index) {
        return $.getDiagnostic(Unit, Index);
    }

    // --- [ clang_getDiagnosticSetFromTU ] ---

    /** {@code CXDiagnosticSet clang_getDiagnosticSetFromTU(CXTranslationUnit Unit)} */
    public static @NativeType("CXDiagnosticSet") long clang_getDiagnosticSetFromTU(@NativeType("CXTranslationUnit") long Unit) {
        return $.getDiagnosticSetFromTU(Unit);
    }

    // --- [ clang_disposeDiagnostic ] ---

    /** {@code void clang_disposeDiagnostic(CXDiagnostic Diagnostic)} */
    public static void clang_disposeDiagnostic(@NativeType("CXDiagnostic") long Diagnostic) {
        $.disposeDiagnostic(Diagnostic);
    }

    // --- [ clang_formatDiagnostic ] ---

    /** {@code CXString clang_formatDiagnostic(CXDiagnostic Diagnostic, unsigned Options)} */
    public static void nclang_formatDiagnostic(long Diagnostic, int Options, long __result) {
        $.formatDiagnostic((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Diagnostic, Options);
    }

    /** {@code CXString clang_formatDiagnostic(CXDiagnostic Diagnostic, unsigned Options)} */
    public static CXString clang_formatDiagnostic(@NativeType("CXDiagnostic") long Diagnostic, @NativeType("unsigned") int Options, CXString __result) {
        nclang_formatDiagnostic(Diagnostic, Options, __result.address());
        return __result;
    }

    // --- [ clang_defaultDiagnosticDisplayOptions ] ---

    /** {@code unsigned clang_defaultDiagnosticDisplayOptions(void)} */
    public static @NativeType("unsigned") int clang_defaultDiagnosticDisplayOptions() {
        return $.defaultDiagnosticDisplayOptions();
    }

    // --- [ clang_getDiagnosticSeverity ] ---

    /** {@code enum CXDiagnosticSeverity clang_getDiagnosticSeverity(CXDiagnostic Diagnostic)} */
    public static @NativeType("enum CXDiagnosticSeverity") int clang_getDiagnosticSeverity(@NativeType("CXDiagnostic") long Diagnostic) {
        return $.getDiagnosticSeverity(Diagnostic);
    }

    // --- [ clang_getDiagnosticLocation ] ---

    /** {@code CXSourceLocation clang_getDiagnosticLocation(CXDiagnostic Diagnostic)} */
    public static void nclang_getDiagnosticLocation(long Diagnostic, long __result) {
        $.getDiagnosticLocation((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Diagnostic);
    }

    /** {@code CXSourceLocation clang_getDiagnosticLocation(CXDiagnostic Diagnostic)} */
    public static CXSourceLocation clang_getDiagnosticLocation(@NativeType("CXDiagnostic") long Diagnostic, CXSourceLocation __result) {
        nclang_getDiagnosticLocation(Diagnostic, __result.address());
        return __result;
    }

    // --- [ clang_getDiagnosticSpelling ] ---

    /** {@code CXString clang_getDiagnosticSpelling(CXDiagnostic Diagnostic)} */
    public static void nclang_getDiagnosticSpelling(long Diagnostic, long __result) {
        $.getDiagnosticSpelling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Diagnostic);
    }

    /** {@code CXString clang_getDiagnosticSpelling(CXDiagnostic Diagnostic)} */
    public static CXString clang_getDiagnosticSpelling(@NativeType("CXDiagnostic") long Diagnostic, CXString __result) {
        nclang_getDiagnosticSpelling(Diagnostic, __result.address());
        return __result;
    }

    // --- [ clang_getDiagnosticOption ] ---

    /** {@code CXString clang_getDiagnosticOption(CXDiagnostic Diag, CXString * Disable)} */
    public static void nclang_getDiagnosticOption(long Diag, long Disable, long __result) {
        $.getDiagnosticOption((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Diag, Disable);
    }

    /** {@code CXString clang_getDiagnosticOption(CXDiagnostic Diag, CXString * Disable)} */
    public static CXString clang_getDiagnosticOption(@NativeType("CXDiagnostic") long Diag, @Nullable @NativeType("CXString *") CXString Disable, CXString __result) {
        nclang_getDiagnosticOption(Diag, memAddressSafe(Disable), __result.address());
        return __result;
    }

    // --- [ clang_getDiagnosticCategory ] ---

    /** {@code unsigned clang_getDiagnosticCategory(CXDiagnostic Diagnostic)} */
    public static @NativeType("unsigned") int clang_getDiagnosticCategory(@NativeType("CXDiagnostic") long Diagnostic) {
        return $.getDiagnosticCategory(Diagnostic);
    }

    // --- [ clang_getDiagnosticCategoryText ] ---

    /** {@code CXString clang_getDiagnosticCategoryText(CXDiagnostic Diagnostic)} */
    public static void nclang_getDiagnosticCategoryText(long Diagnostic, long __result) {
        $.getDiagnosticCategoryText((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Diagnostic);
    }

    /** {@code CXString clang_getDiagnosticCategoryText(CXDiagnostic Diagnostic)} */
    public static CXString clang_getDiagnosticCategoryText(@NativeType("CXDiagnostic") long Diagnostic, CXString __result) {
        nclang_getDiagnosticCategoryText(Diagnostic, __result.address());
        return __result;
    }

    // --- [ clang_getDiagnosticNumRanges ] ---

    /** {@code unsigned clang_getDiagnosticNumRanges(CXDiagnostic Diagnostic)} */
    public static @NativeType("unsigned") int clang_getDiagnosticNumRanges(@NativeType("CXDiagnostic") long Diagnostic) {
        return $.getDiagnosticNumRanges(Diagnostic);
    }

    // --- [ clang_getDiagnosticRange ] ---

    /** {@code CXSourceRange clang_getDiagnosticRange(CXDiagnostic Diagnostic, unsigned Range)} */
    public static void nclang_getDiagnosticRange(long Diagnostic, int Range, long __result) {
        $.getDiagnosticRange((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Diagnostic, Range);
    }

    /** {@code CXSourceRange clang_getDiagnosticRange(CXDiagnostic Diagnostic, unsigned Range)} */
    public static CXSourceRange clang_getDiagnosticRange(@NativeType("CXDiagnostic") long Diagnostic, @NativeType("unsigned") int Range, CXSourceRange __result) {
        nclang_getDiagnosticRange(Diagnostic, Range, __result.address());
        return __result;
    }

    // --- [ clang_getDiagnosticNumFixIts ] ---

    /** {@code unsigned clang_getDiagnosticNumFixIts(CXDiagnostic Diagnostic)} */
    public static @NativeType("unsigned") int clang_getDiagnosticNumFixIts(@NativeType("CXDiagnostic") long Diagnostic) {
        return $.getDiagnosticNumFixIts(Diagnostic);
    }

    // --- [ clang_getDiagnosticFixIt ] ---

    /** {@code CXString clang_getDiagnosticFixIt(CXDiagnostic Diagnostic, unsigned FixIt, CXSourceRange * ReplacementRange)} */
    public static void nclang_getDiagnosticFixIt(long Diagnostic, int FixIt, long ReplacementRange, long __result) {
        $.getDiagnosticFixIt((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Diagnostic, FixIt, ReplacementRange);
    }

    /** {@code CXString clang_getDiagnosticFixIt(CXDiagnostic Diagnostic, unsigned FixIt, CXSourceRange * ReplacementRange)} */
    public static CXString clang_getDiagnosticFixIt(@NativeType("CXDiagnostic") long Diagnostic, @NativeType("unsigned") int FixIt, @NativeType("CXSourceRange *") CXSourceRange ReplacementRange, CXString __result) {
        nclang_getDiagnosticFixIt(Diagnostic, FixIt, ReplacementRange.address(), __result.address());
        return __result;
    }

    // --- [ clang_getTranslationUnitSpelling ] ---

    /** {@code CXString clang_getTranslationUnitSpelling(CXTranslationUnit CTUnit)} */
    public static void nclang_getTranslationUnitSpelling(long CTUnit, long __result) {
        $.getTranslationUnitSpelling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CTUnit);
    }

    /** {@code CXString clang_getTranslationUnitSpelling(CXTranslationUnit CTUnit)} */
    public static CXString clang_getTranslationUnitSpelling(@NativeType("CXTranslationUnit") long CTUnit, CXString __result) {
        nclang_getTranslationUnitSpelling(CTUnit, __result.address());
        return __result;
    }

    // --- [ clang_createTranslationUnitFromSourceFile ] ---

    /** {@code CXTranslationUnit clang_createTranslationUnitFromSourceFile(CXIndex CIdx, char const * source_filename, int num_clang_command_line_args, char const * const * clang_command_line_args, unsigned num_unsaved_files, struct CXUnsavedFile * unsaved_files)} */
    public static long nclang_createTranslationUnitFromSourceFile(long CIdx, long source_filename, int num_clang_command_line_args, long clang_command_line_args, int num_unsaved_files, long unsaved_files) {
        if (CHECKS) {
            if (unsaved_files != NULL) {
                Struct.validate(unsaved_files, num_unsaved_files, CXUnsavedFile.SIZEOF, CXUnsavedFile::validate);
            }
        }
        return $.createTranslationUnitFromSourceFile(CIdx, source_filename, num_clang_command_line_args, clang_command_line_args, num_unsaved_files, unsaved_files);
    }

    /** {@code CXTranslationUnit clang_createTranslationUnitFromSourceFile(CXIndex CIdx, char const * source_filename, int num_clang_command_line_args, char const * const * clang_command_line_args, unsigned num_unsaved_files, struct CXUnsavedFile * unsaved_files)} */
    public static @NativeType("CXTranslationUnit") long clang_createTranslationUnitFromSourceFile(@NativeType("CXIndex") long CIdx, @Nullable @NativeType("char const *") ByteBuffer source_filename, @Nullable @NativeType("char const * const *") PointerBuffer clang_command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files) {
        if (CHECKS) {
            checkNT1Safe(source_filename);
        }
        return nclang_createTranslationUnitFromSourceFile(CIdx, memAddressSafe(source_filename), remainingSafe(clang_command_line_args), memAddressSafe(clang_command_line_args), remainingSafe(unsaved_files), memAddressSafe(unsaved_files));
    }

    /** {@code CXTranslationUnit clang_createTranslationUnitFromSourceFile(CXIndex CIdx, char const * source_filename, int num_clang_command_line_args, char const * const * clang_command_line_args, unsigned num_unsaved_files, struct CXUnsavedFile * unsaved_files)} */
    public static @NativeType("CXTranslationUnit") long clang_createTranslationUnitFromSourceFile(@NativeType("CXIndex") long CIdx, @Nullable @NativeType("char const *") CharSequence source_filename, @Nullable @NativeType("char const * const *") PointerBuffer clang_command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(source_filename, true);
            var source_filenameEncoded = source_filename == null ? NULL : stack.getPointerAddress();
            return nclang_createTranslationUnitFromSourceFile(CIdx, source_filenameEncoded, remainingSafe(clang_command_line_args), memAddressSafe(clang_command_line_args), remainingSafe(unsaved_files), memAddressSafe(unsaved_files));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_createTranslationUnit ] ---

    /** {@code CXTranslationUnit clang_createTranslationUnit(CXIndex CIdx, char const * ast_filename)} */
    public static @NativeType("CXTranslationUnit") long clang_createTranslationUnit(@NativeType("CXIndex") long CIdx, @NativeType("char const *") ByteBuffer ast_filename) {
        if (CHECKS) {
            checkNT1(ast_filename);
        }
        return $.createTranslationUnit(CIdx, memAddress(ast_filename));
    }

    /** {@code CXTranslationUnit clang_createTranslationUnit(CXIndex CIdx, char const * ast_filename)} */
    public static @NativeType("CXTranslationUnit") long clang_createTranslationUnit(@NativeType("CXIndex") long CIdx, @NativeType("char const *") CharSequence ast_filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(ast_filename, true);
            var ast_filenameEncoded = stack.getPointerAddress();
            return $.createTranslationUnit(CIdx, ast_filenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_createTranslationUnit2 ] ---

    /** {@code enum CXErrorCode clang_createTranslationUnit2(CXIndex CIdx, char const * ast_filename, CXTranslationUnit * out_TU)} */
    public static @NativeType("enum CXErrorCode") int clang_createTranslationUnit2(@NativeType("CXIndex") long CIdx, @NativeType("char const *") ByteBuffer ast_filename, @NativeType("CXTranslationUnit *") PointerBuffer out_TU) {
        if (CHECKS) {
            checkNT1(ast_filename);
            check(out_TU, 1);
        }
        return $.createTranslationUnit2(CIdx, memAddress(ast_filename), memAddress(out_TU));
    }

    /** {@code enum CXErrorCode clang_createTranslationUnit2(CXIndex CIdx, char const * ast_filename, CXTranslationUnit * out_TU)} */
    public static @NativeType("enum CXErrorCode") int clang_createTranslationUnit2(@NativeType("CXIndex") long CIdx, @NativeType("char const *") CharSequence ast_filename, @NativeType("CXTranslationUnit *") PointerBuffer out_TU) {
        if (CHECKS) {
            check(out_TU, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(ast_filename, true);
            var ast_filenameEncoded = stack.getPointerAddress();
            return $.createTranslationUnit2(CIdx, ast_filenameEncoded, memAddress(out_TU));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_defaultEditingTranslationUnitOptions ] ---

    /** {@code unsigned clang_defaultEditingTranslationUnitOptions(void)} */
    public static @NativeType("unsigned") int clang_defaultEditingTranslationUnitOptions() {
        return $.defaultEditingTranslationUnitOptions();
    }

    // --- [ clang_parseTranslationUnit ] ---

    /** {@code CXTranslationUnit clang_parseTranslationUnit(CXIndex CIdx, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options)} */
    public static long nclang_parseTranslationUnit(long CIdx, long source_filename, long command_line_args, int num_command_line_args, long unsaved_files, int num_unsaved_files, int options) {
        if (CHECKS) {
            if (unsaved_files != NULL) {
                Struct.validate(unsaved_files, num_unsaved_files, CXUnsavedFile.SIZEOF, CXUnsavedFile::validate);
            }
        }
        return $.parseTranslationUnit(CIdx, source_filename, command_line_args, num_command_line_args, unsaved_files, num_unsaved_files, options);
    }

    /** {@code CXTranslationUnit clang_parseTranslationUnit(CXIndex CIdx, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options)} */
    public static @NativeType("CXTranslationUnit") long clang_parseTranslationUnit(@NativeType("CXIndex") long CIdx, @Nullable @NativeType("char const *") ByteBuffer source_filename, @Nullable @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @NativeType("unsigned") int options) {
        if (CHECKS) {
            checkNT1Safe(source_filename);
        }
        return nclang_parseTranslationUnit(CIdx, memAddressSafe(source_filename), memAddressSafe(command_line_args), remainingSafe(command_line_args), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), options);
    }

    /** {@code CXTranslationUnit clang_parseTranslationUnit(CXIndex CIdx, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options)} */
    public static @NativeType("CXTranslationUnit") long clang_parseTranslationUnit(@NativeType("CXIndex") long CIdx, @Nullable @NativeType("char const *") CharSequence source_filename, @Nullable @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @NativeType("unsigned") int options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(source_filename, true);
            var source_filenameEncoded = source_filename == null ? NULL : stack.getPointerAddress();
            return nclang_parseTranslationUnit(CIdx, source_filenameEncoded, memAddressSafe(command_line_args), remainingSafe(command_line_args), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_parseTranslationUnit2 ] ---

    /** {@code enum CXErrorCode clang_parseTranslationUnit2(CXIndex CIdx, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options, CXTranslationUnit * out_TU)} */
    public static int nclang_parseTranslationUnit2(long CIdx, long source_filename, long command_line_args, int num_command_line_args, long unsaved_files, int num_unsaved_files, int options, long out_TU) {
        if (CHECKS) {
            if (unsaved_files != NULL) {
                Struct.validate(unsaved_files, num_unsaved_files, CXUnsavedFile.SIZEOF, CXUnsavedFile::validate);
            }
        }
        return $.parseTranslationUnit2(CIdx, source_filename, command_line_args, num_command_line_args, unsaved_files, num_unsaved_files, options, out_TU);
    }

    /** {@code enum CXErrorCode clang_parseTranslationUnit2(CXIndex CIdx, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options, CXTranslationUnit * out_TU)} */
    public static @NativeType("enum CXErrorCode") int clang_parseTranslationUnit2(@NativeType("CXIndex") long CIdx, @Nullable @NativeType("char const *") ByteBuffer source_filename, @Nullable @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @NativeType("unsigned") int options, @NativeType("CXTranslationUnit *") PointerBuffer out_TU) {
        if (CHECKS) {
            checkNT1Safe(source_filename);
            check(out_TU, 1);
        }
        return nclang_parseTranslationUnit2(CIdx, memAddressSafe(source_filename), memAddressSafe(command_line_args), remainingSafe(command_line_args), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), options, memAddress(out_TU));
    }

    /** {@code enum CXErrorCode clang_parseTranslationUnit2(CXIndex CIdx, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options, CXTranslationUnit * out_TU)} */
    public static @NativeType("enum CXErrorCode") int clang_parseTranslationUnit2(@NativeType("CXIndex") long CIdx, @Nullable @NativeType("char const *") CharSequence source_filename, @Nullable @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @NativeType("unsigned") int options, @NativeType("CXTranslationUnit *") PointerBuffer out_TU) {
        if (CHECKS) {
            check(out_TU, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(source_filename, true);
            var source_filenameEncoded = source_filename == null ? NULL : stack.getPointerAddress();
            return nclang_parseTranslationUnit2(CIdx, source_filenameEncoded, memAddressSafe(command_line_args), remainingSafe(command_line_args), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), options, memAddress(out_TU));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_parseTranslationUnit2FullArgv ] ---

    /** {@code enum CXErrorCode clang_parseTranslationUnit2FullArgv(CXIndex CIdx, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options, CXTranslationUnit * out_TU)} */
    public static @NativeType("enum CXErrorCode") int clang_parseTranslationUnit2FullArgv(@NativeType("CXIndex") long CIdx, @Nullable @NativeType("char const *") ByteBuffer source_filename, @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @NativeType("unsigned") int options, @NativeType("CXTranslationUnit *") PointerBuffer out_TU) {
        if (CHECKS) {
            checkNT1Safe(source_filename);
            check(out_TU, 1);
        }
        return $.parseTranslationUnit2FullArgv(CIdx, memAddressSafe(source_filename), memAddress(command_line_args), command_line_args.remaining(), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), options, memAddress(out_TU));
    }

    /** {@code enum CXErrorCode clang_parseTranslationUnit2FullArgv(CXIndex CIdx, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options, CXTranslationUnit * out_TU)} */
    public static @NativeType("enum CXErrorCode") int clang_parseTranslationUnit2FullArgv(@NativeType("CXIndex") long CIdx, @Nullable @NativeType("char const *") CharSequence source_filename, @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @NativeType("unsigned") int options, @NativeType("CXTranslationUnit *") PointerBuffer out_TU) {
        if (CHECKS) {
            check(out_TU, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(source_filename, true);
            var source_filenameEncoded = source_filename == null ? NULL : stack.getPointerAddress();
            return $.parseTranslationUnit2FullArgv(CIdx, source_filenameEncoded, memAddress(command_line_args), command_line_args.remaining(), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), options, memAddress(out_TU));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_defaultSaveOptions ] ---

    /** {@code unsigned clang_defaultSaveOptions(CXTranslationUnit TU)} */
    public static @NativeType("unsigned") int clang_defaultSaveOptions(@NativeType("CXTranslationUnit") long TU) {
        return $.defaultSaveOptions(TU);
    }

    // --- [ clang_saveTranslationUnit ] ---

    /** {@code int clang_saveTranslationUnit(CXTranslationUnit TU, char const * FileName, unsigned options)} */
    public static int clang_saveTranslationUnit(@NativeType("CXTranslationUnit") long TU, @NativeType("char const *") ByteBuffer FileName, @NativeType("unsigned") int options) {
        if (CHECKS) {
            checkNT1(FileName);
        }
        return $.saveTranslationUnit(TU, memAddress(FileName), options);
    }

    /** {@code int clang_saveTranslationUnit(CXTranslationUnit TU, char const * FileName, unsigned options)} */
    public static int clang_saveTranslationUnit(@NativeType("CXTranslationUnit") long TU, @NativeType("char const *") CharSequence FileName, @NativeType("unsigned") int options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(FileName, true);
            var FileNameEncoded = stack.getPointerAddress();
            return $.saveTranslationUnit(TU, FileNameEncoded, options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_suspendTranslationUnit ] ---

    /** {@code unsigned clang_suspendTranslationUnit(CXTranslationUnit TU)} */
    public static @NativeType("unsigned") boolean clang_suspendTranslationUnit(@NativeType("CXTranslationUnit") long TU) {
        return $.suspendTranslationUnit(TU);
    }

    // --- [ clang_disposeTranslationUnit ] ---

    /** {@code void clang_disposeTranslationUnit(CXTranslationUnit TU)} */
    public static void clang_disposeTranslationUnit(@NativeType("CXTranslationUnit") long TU) {
        $.disposeTranslationUnit(TU);
    }

    // --- [ clang_defaultReparseOptions ] ---

    /** {@code unsigned clang_defaultReparseOptions(CXTranslationUnit TU)} */
    public static @NativeType("unsigned") int clang_defaultReparseOptions(@NativeType("CXTranslationUnit") long TU) {
        return $.defaultReparseOptions(TU);
    }

    // --- [ clang_reparseTranslationUnit ] ---

    /** {@code int clang_reparseTranslationUnit(CXTranslationUnit TU, unsigned num_unsaved_files, struct CXUnsavedFile * unsaved_files, unsigned options)} */
    public static int nclang_reparseTranslationUnit(long TU, int num_unsaved_files, long unsaved_files, int options) {
        if (CHECKS) {
            if (unsaved_files != NULL) {
                Struct.validate(unsaved_files, num_unsaved_files, CXUnsavedFile.SIZEOF, CXUnsavedFile::validate);
            }
        }
        return $.reparseTranslationUnit(TU, num_unsaved_files, unsaved_files, options);
    }

    /** {@code int clang_reparseTranslationUnit(CXTranslationUnit TU, unsigned num_unsaved_files, struct CXUnsavedFile * unsaved_files, unsigned options)} */
    public static int clang_reparseTranslationUnit(@NativeType("CXTranslationUnit") long TU, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @NativeType("unsigned") int options) {
        return nclang_reparseTranslationUnit(TU, remainingSafe(unsaved_files), memAddressSafe(unsaved_files), options);
    }

    // --- [ clang_getTUResourceUsageName ] ---

    /** {@code char const * clang_getTUResourceUsageName(enum CXTUResourceUsageKind kind)} */
    public static @Nullable @NativeType("char const *") String clang_getTUResourceUsageName(@NativeType("enum CXTUResourceUsageKind") int kind) {
        var __result = $.getTUResourceUsageName(kind);
        return memUTF8Safe(__result);
    }

    // --- [ clang_getCXTUResourceUsage ] ---

    /** {@code CXTUResourceUsage clang_getCXTUResourceUsage(CXTranslationUnit TU)} */
    public static void nclang_getCXTUResourceUsage(long TU, long __result) {
        $.getCXTUResourceUsage((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), TU);
    }

    /** {@code CXTUResourceUsage clang_getCXTUResourceUsage(CXTranslationUnit TU)} */
    public static CXTUResourceUsage clang_getCXTUResourceUsage(@NativeType("CXTranslationUnit") long TU, CXTUResourceUsage __result) {
        nclang_getCXTUResourceUsage(TU, __result.address());
        return __result;
    }

    // --- [ clang_disposeCXTUResourceUsage ] ---

    /** {@code void clang_disposeCXTUResourceUsage(CXTUResourceUsage usage)} */
    public static void nclang_disposeCXTUResourceUsage(long usage) {
        $.disposeCXTUResourceUsage(CXTUResourceUsage.$.ofAddress(usage));
    }

    /** {@code void clang_disposeCXTUResourceUsage(CXTUResourceUsage usage)} */
    public static void clang_disposeCXTUResourceUsage(CXTUResourceUsage usage) {
        nclang_disposeCXTUResourceUsage(usage.address());
    }

    // --- [ clang_getTranslationUnitTargetInfo ] ---

    /** {@code CXTargetInfo clang_getTranslationUnitTargetInfo(CXTranslationUnit CTUnit)} */
    public static @NativeType("CXTargetInfo") long clang_getTranslationUnitTargetInfo(@NativeType("CXTranslationUnit") long CTUnit) {
        return $.getTranslationUnitTargetInfo(CTUnit);
    }

    // --- [ clang_TargetInfo_dispose ] ---

    /** {@code void clang_TargetInfo_dispose(CXTargetInfo Info)} */
    public static void clang_TargetInfo_dispose(@NativeType("CXTargetInfo") long Info) {
        $.TargetInfo_dispose(Info);
    }

    // --- [ clang_TargetInfo_getTriple ] ---

    /** {@code CXString clang_TargetInfo_getTriple(CXTargetInfo Info)} */
    public static void nclang_TargetInfo_getTriple(long Info, long __result) {
        $.TargetInfo_getTriple((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Info);
    }

    /** {@code CXString clang_TargetInfo_getTriple(CXTargetInfo Info)} */
    public static CXString clang_TargetInfo_getTriple(@NativeType("CXTargetInfo") long Info, CXString __result) {
        nclang_TargetInfo_getTriple(Info, __result.address());
        return __result;
    }

    // --- [ clang_TargetInfo_getPointerWidth ] ---

    /** {@code int clang_TargetInfo_getPointerWidth(CXTargetInfo Info)} */
    public static int clang_TargetInfo_getPointerWidth(@NativeType("CXTargetInfo") long Info) {
        return $.TargetInfo_getPointerWidth(Info);
    }

    // --- [ clang_getNullCursor ] ---

    /** {@code CXCursor clang_getNullCursor(void)} */
    public static void nclang_getNullCursor(long __result) {
        $.getNullCursor((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size));
    }

    /** {@code CXCursor clang_getNullCursor(void)} */
    public static CXCursor clang_getNullCursor(CXCursor __result) {
        nclang_getNullCursor(__result.address());
        return __result;
    }

    // --- [ clang_getTranslationUnitCursor ] ---

    /** {@code CXCursor clang_getTranslationUnitCursor(CXTranslationUnit TU)} */
    public static void nclang_getTranslationUnitCursor(long TU, long __result) {
        $.getTranslationUnitCursor((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), TU);
    }

    /** {@code CXCursor clang_getTranslationUnitCursor(CXTranslationUnit TU)} */
    public static CXCursor clang_getTranslationUnitCursor(@NativeType("CXTranslationUnit") long TU, CXCursor __result) {
        nclang_getTranslationUnitCursor(TU, __result.address());
        return __result;
    }

    // --- [ clang_equalCursors ] ---

    /** {@code unsigned clang_equalCursors(CXCursor A, CXCursor B)} */
    public static int nclang_equalCursors(long A, long B) {
        return $.equalCursors(CXCursor.$.ofAddress(A), CXCursor.$.ofAddress(B)) ? 1 : 0;
    }

    /** {@code unsigned clang_equalCursors(CXCursor A, CXCursor B)} */
    public static @NativeType("unsigned") boolean clang_equalCursors(CXCursor A, CXCursor B) {
        return nclang_equalCursors(A.address(), B.address()) != 0;
    }

    // --- [ clang_Cursor_isNull ] ---

    /** {@code int clang_Cursor_isNull(CXCursor cursor)} */
    public static int nclang_Cursor_isNull(long cursor) {
        return $.Cursor_isNull(CXCursor.$.ofAddress(cursor)) ? 1 : 0;
    }

    /** {@code int clang_Cursor_isNull(CXCursor cursor)} */
    public static @NativeType("int") boolean clang_Cursor_isNull(CXCursor cursor) {
        return nclang_Cursor_isNull(cursor.address()) != 0;
    }

    // --- [ clang_hashCursor ] ---

    /** {@code unsigned clang_hashCursor(CXCursor cursor)} */
    public static int nclang_hashCursor(long cursor) {
        return $.hashCursor(CXCursor.$.ofAddress(cursor));
    }

    /** {@code unsigned clang_hashCursor(CXCursor cursor)} */
    public static @NativeType("unsigned") int clang_hashCursor(CXCursor cursor) {
        return nclang_hashCursor(cursor.address());
    }

    // --- [ clang_getCursorKind ] ---

    /** {@code enum CXCursorKind clang_getCursorKind(CXCursor cursor)} */
    public static int nclang_getCursorKind(long cursor) {
        return $.getCursorKind(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CXCursorKind clang_getCursorKind(CXCursor cursor)} */
    public static @NativeType("enum CXCursorKind") int clang_getCursorKind(CXCursor cursor) {
        return nclang_getCursorKind(cursor.address());
    }

    // --- [ clang_isDeclaration ] ---

    /** {@code unsigned clang_isDeclaration(enum CXCursorKind kind)} */
    public static @NativeType("unsigned") boolean clang_isDeclaration(@NativeType("enum CXCursorKind") int kind) {
        return $.isDeclaration(kind);
    }

    // --- [ clang_isInvalidDeclaration ] ---

    /** {@code unsigned clang_isInvalidDeclaration(CXCursor cursor)} */
    public static int nclang_isInvalidDeclaration(long cursor) {
        return $.isInvalidDeclaration(CXCursor.$.ofAddress(cursor)) ? 1 : 0;
    }

    /** {@code unsigned clang_isInvalidDeclaration(CXCursor cursor)} */
    public static @NativeType("unsigned") boolean clang_isInvalidDeclaration(CXCursor cursor) {
        return nclang_isInvalidDeclaration(cursor.address()) != 0;
    }

    // --- [ clang_isReference ] ---

    /** {@code unsigned clang_isReference(enum CXCursorKind kind)} */
    public static @NativeType("unsigned") boolean clang_isReference(@NativeType("enum CXCursorKind") int kind) {
        return $.isReference(kind);
    }

    // --- [ clang_isExpression ] ---

    /** {@code unsigned clang_isExpression(enum CXCursorKind kind)} */
    public static @NativeType("unsigned") boolean clang_isExpression(@NativeType("enum CXCursorKind") int kind) {
        return $.isExpression(kind);
    }

    // --- [ clang_isStatement ] ---

    /** {@code unsigned clang_isStatement(enum CXCursorKind kind)} */
    public static @NativeType("unsigned") boolean clang_isStatement(@NativeType("enum CXCursorKind") int kind) {
        return $.isStatement(kind);
    }

    // --- [ clang_isAttribute ] ---

    /** {@code unsigned clang_isAttribute(enum CXCursorKind kind)} */
    public static @NativeType("unsigned") boolean clang_isAttribute(@NativeType("enum CXCursorKind") int kind) {
        return $.isAttribute(kind);
    }

    // --- [ clang_Cursor_hasAttrs ] ---

    /** {@code unsigned clang_Cursor_hasAttrs(CXCursor C)} */
    public static int nclang_Cursor_hasAttrs(long C) {
        return $.Cursor_hasAttrs(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_hasAttrs(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_hasAttrs(CXCursor C) {
        return nclang_Cursor_hasAttrs(C.address()) != 0;
    }

    // --- [ clang_isInvalid ] ---

    /** {@code unsigned clang_isInvalid(enum CXCursorKind kind)} */
    public static @NativeType("unsigned") boolean clang_isInvalid(@NativeType("enum CXCursorKind") int kind) {
        return $.isInvalid(kind);
    }

    // --- [ clang_isTranslationUnit ] ---

    /** {@code unsigned clang_isTranslationUnit(enum CXCursorKind kind)} */
    public static @NativeType("unsigned") boolean clang_isTranslationUnit(@NativeType("enum CXCursorKind") int kind) {
        return $.isTranslationUnit(kind);
    }

    // --- [ clang_isPreprocessing ] ---

    /** {@code unsigned clang_isPreprocessing(enum CXCursorKind kind)} */
    public static @NativeType("unsigned") boolean clang_isPreprocessing(@NativeType("enum CXCursorKind") int kind) {
        return $.isPreprocessing(kind);
    }

    // --- [ clang_isUnexposed ] ---

    /** {@code unsigned clang_isUnexposed(enum CXCursorKind kind)} */
    public static @NativeType("unsigned") boolean clang_isUnexposed(@NativeType("enum CXCursorKind") int kind) {
        return $.isUnexposed(kind);
    }

    // --- [ clang_getCursorLinkage ] ---

    /** {@code enum CXLinkageKind clang_getCursorLinkage(CXCursor cursor)} */
    public static int nclang_getCursorLinkage(long cursor) {
        return $.getCursorLinkage(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CXLinkageKind clang_getCursorLinkage(CXCursor cursor)} */
    public static @NativeType("enum CXLinkageKind") int clang_getCursorLinkage(CXCursor cursor) {
        return nclang_getCursorLinkage(cursor.address());
    }

    // --- [ clang_getCursorVisibility ] ---

    /** {@code enum CXVisibilityKind clang_getCursorVisibility(CXCursor cursor)} */
    public static int nclang_getCursorVisibility(long cursor) {
        return $.getCursorVisibility(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CXVisibilityKind clang_getCursorVisibility(CXCursor cursor)} */
    public static @NativeType("enum CXVisibilityKind") int clang_getCursorVisibility(CXCursor cursor) {
        return nclang_getCursorVisibility(cursor.address());
    }

    // --- [ clang_getCursorAvailability ] ---

    /** {@code enum CXAvailabilityKind clang_getCursorAvailability(CXCursor cursor)} */
    public static int nclang_getCursorAvailability(long cursor) {
        return $.getCursorAvailability(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CXAvailabilityKind clang_getCursorAvailability(CXCursor cursor)} */
    public static @NativeType("enum CXAvailabilityKind") int clang_getCursorAvailability(CXCursor cursor) {
        return nclang_getCursorAvailability(cursor.address());
    }

    // --- [ clang_getCursorPlatformAvailability ] ---

    /** {@code int clang_getCursorPlatformAvailability(CXCursor cursor, int * always_deprecated, CXString * deprecated_message, int * always_unavailable, CXString * unavailable_message, CXPlatformAvailability * availability, int availability_size)} */
    public static int nclang_getCursorPlatformAvailability(long cursor, long always_deprecated, long deprecated_message, long always_unavailable, long unavailable_message, long availability, int availability_size) {
        return $.getCursorPlatformAvailability(CXCursor.$.ofAddress(cursor), always_deprecated, deprecated_message, always_unavailable, unavailable_message, availability, availability_size);
    }

    /** {@code int clang_getCursorPlatformAvailability(CXCursor cursor, int * always_deprecated, CXString * deprecated_message, int * always_unavailable, CXString * unavailable_message, CXPlatformAvailability * availability, int availability_size)} */
    public static int clang_getCursorPlatformAvailability(CXCursor cursor, @Nullable @NativeType("int *") IntBuffer always_deprecated, @Nullable @NativeType("CXString *") CXString deprecated_message, @Nullable @NativeType("int *") IntBuffer always_unavailable, @Nullable @NativeType("CXString *") CXString unavailable_message, @NativeType("CXPlatformAvailability *") CXPlatformAvailability.@Nullable Buffer availability) {
        if (CHECKS) {
            checkSafe(always_deprecated, 1);
            checkSafe(always_unavailable, 1);
            checkSafe(availability, 1);
        }
        return nclang_getCursorPlatformAvailability(cursor.address(), memAddressSafe(always_deprecated), memAddressSafe(deprecated_message), memAddressSafe(always_unavailable), memAddressSafe(unavailable_message), memAddressSafe(availability), remainingSafe(availability));
    }

    // --- [ clang_disposeCXPlatformAvailability ] ---

    /** {@code void clang_disposeCXPlatformAvailability(CXPlatformAvailability * availability)} */
    public static void clang_disposeCXPlatformAvailability(@NativeType("CXPlatformAvailability *") CXPlatformAvailability availability) {
        $.disposeCXPlatformAvailability(availability.address());
    }

    // --- [ clang_Cursor_getVarDeclInitializer ] ---

    /** {@code CXCursor clang_Cursor_getVarDeclInitializer(CXCursor cursor)} */
    public static void nclang_Cursor_getVarDeclInitializer(long cursor, long __result) {
        $.Cursor_getVarDeclInitializer((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXCursor clang_Cursor_getVarDeclInitializer(CXCursor cursor)} */
    public static CXCursor clang_Cursor_getVarDeclInitializer(CXCursor cursor, CXCursor __result) {
        nclang_Cursor_getVarDeclInitializer(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_hasVarDeclGlobalStorage ] ---

    /** {@code int clang_Cursor_hasVarDeclGlobalStorage(CXCursor cursor)} */
    public static int nclang_Cursor_hasVarDeclGlobalStorage(long cursor) {
        return $.Cursor_hasVarDeclGlobalStorage(CXCursor.$.ofAddress(cursor));
    }

    /** {@code int clang_Cursor_hasVarDeclGlobalStorage(CXCursor cursor)} */
    public static int clang_Cursor_hasVarDeclGlobalStorage(CXCursor cursor) {
        return nclang_Cursor_hasVarDeclGlobalStorage(cursor.address());
    }

    // --- [ clang_Cursor_hasVarDeclExternalStorage ] ---

    /** {@code int clang_Cursor_hasVarDeclExternalStorage(CXCursor cursor)} */
    public static int nclang_Cursor_hasVarDeclExternalStorage(long cursor) {
        return $.Cursor_hasVarDeclExternalStorage(CXCursor.$.ofAddress(cursor));
    }

    /** {@code int clang_Cursor_hasVarDeclExternalStorage(CXCursor cursor)} */
    public static int clang_Cursor_hasVarDeclExternalStorage(CXCursor cursor) {
        return nclang_Cursor_hasVarDeclExternalStorage(cursor.address());
    }

    // --- [ clang_getCursorLanguage ] ---

    /** {@code enum CXLanguageKind clang_getCursorLanguage(CXCursor cursor)} */
    public static int nclang_getCursorLanguage(long cursor) {
        return $.getCursorLanguage(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CXLanguageKind clang_getCursorLanguage(CXCursor cursor)} */
    public static @NativeType("enum CXLanguageKind") int clang_getCursorLanguage(CXCursor cursor) {
        return nclang_getCursorLanguage(cursor.address());
    }

    // --- [ clang_getCursorTLSKind ] ---

    /** {@code enum CXTLSKind clang_getCursorTLSKind(CXCursor cursor)} */
    public static int nclang_getCursorTLSKind(long cursor) {
        return $.getCursorTLSKind(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CXTLSKind clang_getCursorTLSKind(CXCursor cursor)} */
    public static @NativeType("enum CXTLSKind") int clang_getCursorTLSKind(CXCursor cursor) {
        return nclang_getCursorTLSKind(cursor.address());
    }

    // --- [ clang_Cursor_getTranslationUnit ] ---

    /** {@code CXTranslationUnit clang_Cursor_getTranslationUnit(CXCursor cursor)} */
    public static long nclang_Cursor_getTranslationUnit(long cursor) {
        return $.Cursor_getTranslationUnit(CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXTranslationUnit clang_Cursor_getTranslationUnit(CXCursor cursor)} */
    public static @NativeType("CXTranslationUnit") long clang_Cursor_getTranslationUnit(CXCursor cursor) {
        return nclang_Cursor_getTranslationUnit(cursor.address());
    }

    // --- [ clang_createCXCursorSet ] ---

    /** {@code CXCursorSet clang_createCXCursorSet(void)} */
    public static @NativeType("CXCursorSet") long clang_createCXCursorSet() {
        return $.createCXCursorSet();
    }

    // --- [ clang_disposeCXCursorSet ] ---

    /** {@code void clang_disposeCXCursorSet(CXCursorSet cset)} */
    public static void clang_disposeCXCursorSet(@NativeType("CXCursorSet") long cset) {
        $.disposeCXCursorSet(cset);
    }

    // --- [ clang_CXCursorSet_contains ] ---

    /** {@code unsigned clang_CXCursorSet_contains(CXCursorSet cset, CXCursor cursor)} */
    public static int nclang_CXCursorSet_contains(long cset, long cursor) {
        return $.CXCursorSet_contains(cset, CXCursor.$.ofAddress(cursor)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXCursorSet_contains(CXCursorSet cset, CXCursor cursor)} */
    public static @NativeType("unsigned") boolean clang_CXCursorSet_contains(@NativeType("CXCursorSet") long cset, CXCursor cursor) {
        return nclang_CXCursorSet_contains(cset, cursor.address()) != 0;
    }

    // --- [ clang_CXCursorSet_insert ] ---

    /** {@code unsigned clang_CXCursorSet_insert(CXCursorSet cset, CXCursor cursor)} */
    public static int nclang_CXCursorSet_insert(long cset, long cursor) {
        return $.CXCursorSet_insert(cset, CXCursor.$.ofAddress(cursor)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXCursorSet_insert(CXCursorSet cset, CXCursor cursor)} */
    public static @NativeType("unsigned") boolean clang_CXCursorSet_insert(@NativeType("CXCursorSet") long cset, CXCursor cursor) {
        return nclang_CXCursorSet_insert(cset, cursor.address()) != 0;
    }

    // --- [ clang_getCursorSemanticParent ] ---

    /** {@code CXCursor clang_getCursorSemanticParent(CXCursor cursor)} */
    public static void nclang_getCursorSemanticParent(long cursor, long __result) {
        $.getCursorSemanticParent((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXCursor clang_getCursorSemanticParent(CXCursor cursor)} */
    public static CXCursor clang_getCursorSemanticParent(CXCursor cursor, CXCursor __result) {
        nclang_getCursorSemanticParent(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_getCursorLexicalParent ] ---

    /** {@code CXCursor clang_getCursorLexicalParent(CXCursor cursor)} */
    public static void nclang_getCursorLexicalParent(long cursor, long __result) {
        $.getCursorLexicalParent((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXCursor clang_getCursorLexicalParent(CXCursor cursor)} */
    public static CXCursor clang_getCursorLexicalParent(CXCursor cursor, CXCursor __result) {
        nclang_getCursorLexicalParent(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_getOverriddenCursors ] ---

    /** {@code void clang_getOverriddenCursors(CXCursor cursor, CXCursor ** overridden, unsigned * num_overridden)} */
    public static void nclang_getOverriddenCursors(long cursor, long overridden, long num_overridden) {
        $.getOverriddenCursors(CXCursor.$.ofAddress(cursor), overridden, num_overridden);
    }

    /** {@code void clang_getOverriddenCursors(CXCursor cursor, CXCursor ** overridden, unsigned * num_overridden)} */
    public static void clang_getOverriddenCursors(CXCursor cursor, @NativeType("CXCursor **") PointerBuffer overridden, @NativeType("unsigned *") IntBuffer num_overridden) {
        if (CHECKS) {
            check(overridden, 1);
            check(num_overridden, 1);
        }
        nclang_getOverriddenCursors(cursor.address(), memAddress(overridden), memAddress(num_overridden));
    }

    // --- [ clang_disposeOverriddenCursors ] ---

    /** {@code void clang_disposeOverriddenCursors(CXCursor * overridden)} */
    public static void clang_disposeOverriddenCursors(@NativeType("CXCursor *") CXCursor.Buffer overridden) {
        $.disposeOverriddenCursors(overridden.address());
    }

    // --- [ clang_getIncludedFile ] ---

    /** {@code CXFile clang_getIncludedFile(CXCursor cursor)} */
    public static long nclang_getIncludedFile(long cursor) {
        return $.getIncludedFile(CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXFile clang_getIncludedFile(CXCursor cursor)} */
    public static @NativeType("CXFile") long clang_getIncludedFile(CXCursor cursor) {
        return nclang_getIncludedFile(cursor.address());
    }

    // --- [ clang_getCursor ] ---

    /** {@code CXCursor clang_getCursor(CXTranslationUnit TU, CXSourceLocation location)} */
    public static void nclang_getCursor(long TU, long location, long __result) {
        $.getCursor((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), TU, CXSourceLocation.$.ofAddress(location));
    }

    /** {@code CXCursor clang_getCursor(CXTranslationUnit TU, CXSourceLocation location)} */
    public static CXCursor clang_getCursor(@NativeType("CXTranslationUnit") long TU, CXSourceLocation location, CXCursor __result) {
        nclang_getCursor(TU, location.address(), __result.address());
        return __result;
    }

    // --- [ clang_getCursorLocation ] ---

    /** {@code CXSourceLocation clang_getCursorLocation(CXCursor cursor)} */
    public static void nclang_getCursorLocation(long cursor, long __result) {
        $.getCursorLocation((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXSourceLocation clang_getCursorLocation(CXCursor cursor)} */
    public static CXSourceLocation clang_getCursorLocation(CXCursor cursor, CXSourceLocation __result) {
        nclang_getCursorLocation(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_getCursorExtent ] ---

    /** {@code CXSourceRange clang_getCursorExtent(CXCursor cursor)} */
    public static void nclang_getCursorExtent(long cursor, long __result) {
        $.getCursorExtent((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXSourceRange clang_getCursorExtent(CXCursor cursor)} */
    public static CXSourceRange clang_getCursorExtent(CXCursor cursor, CXSourceRange __result) {
        nclang_getCursorExtent(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_getCursorType ] ---

    /** {@code CXType clang_getCursorType(CXCursor C)} */
    public static void nclang_getCursorType(long C, long __result) {
        $.getCursorType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXType clang_getCursorType(CXCursor C)} */
    public static CXType clang_getCursorType(CXCursor C, CXType __result) {
        nclang_getCursorType(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_getTypeSpelling ] ---

    /** {@code CXString clang_getTypeSpelling(CXType CT)} */
    public static void nclang_getTypeSpelling(long CT, long __result) {
        $.getTypeSpelling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(CT));
    }

    /** {@code CXString clang_getTypeSpelling(CXType CT)} */
    public static CXString clang_getTypeSpelling(CXType CT, CXString __result) {
        nclang_getTypeSpelling(CT.address(), __result.address());
        return __result;
    }

    // --- [ clang_getTypedefDeclUnderlyingType ] ---

    /** {@code CXType clang_getTypedefDeclUnderlyingType(CXCursor C)} */
    public static void nclang_getTypedefDeclUnderlyingType(long C, long __result) {
        $.getTypedefDeclUnderlyingType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXType clang_getTypedefDeclUnderlyingType(CXCursor C)} */
    public static CXType clang_getTypedefDeclUnderlyingType(CXCursor C, CXType __result) {
        nclang_getTypedefDeclUnderlyingType(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_getEnumDeclIntegerType ] ---

    /** {@code CXType clang_getEnumDeclIntegerType(CXCursor C)} */
    public static void nclang_getEnumDeclIntegerType(long C, long __result) {
        $.getEnumDeclIntegerType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXType clang_getEnumDeclIntegerType(CXCursor C)} */
    public static CXType clang_getEnumDeclIntegerType(CXCursor C, CXType __result) {
        nclang_getEnumDeclIntegerType(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_getEnumConstantDeclValue ] ---

    /** {@code long long clang_getEnumConstantDeclValue(CXCursor C)} */
    public static long nclang_getEnumConstantDeclValue(long C) {
        return $.getEnumConstantDeclValue(CXCursor.$.ofAddress(C));
    }

    /** {@code long long clang_getEnumConstantDeclValue(CXCursor C)} */
    public static @NativeType("long long") long clang_getEnumConstantDeclValue(CXCursor C) {
        return nclang_getEnumConstantDeclValue(C.address());
    }

    // --- [ clang_getEnumConstantDeclUnsignedValue ] ---

    /** {@code unsigned long long clang_getEnumConstantDeclUnsignedValue(CXCursor C)} */
    public static long nclang_getEnumConstantDeclUnsignedValue(long C) {
        return $.getEnumConstantDeclUnsignedValue(CXCursor.$.ofAddress(C));
    }

    /** {@code unsigned long long clang_getEnumConstantDeclUnsignedValue(CXCursor C)} */
    public static @NativeType("unsigned long long") long clang_getEnumConstantDeclUnsignedValue(CXCursor C) {
        return nclang_getEnumConstantDeclUnsignedValue(C.address());
    }

    // --- [ clang_Cursor_isBitField ] ---

    /** {@code unsigned clang_Cursor_isBitField(CXCursor C)} */
    public static int nclang_Cursor_isBitField(long C) {
        return $.Cursor_isBitField(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isBitField(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isBitField(CXCursor C) {
        return nclang_Cursor_isBitField(C.address()) != 0;
    }

    // --- [ clang_getFieldDeclBitWidth ] ---

    /** {@code int clang_getFieldDeclBitWidth(CXCursor C)} */
    public static int nclang_getFieldDeclBitWidth(long C) {
        return $.getFieldDeclBitWidth(CXCursor.$.ofAddress(C));
    }

    /** {@code int clang_getFieldDeclBitWidth(CXCursor C)} */
    public static int clang_getFieldDeclBitWidth(CXCursor C) {
        return nclang_getFieldDeclBitWidth(C.address());
    }

    // --- [ clang_Cursor_getNumArguments ] ---

    /** {@code int clang_Cursor_getNumArguments(CXCursor C)} */
    public static int nclang_Cursor_getNumArguments(long C) {
        return $.Cursor_getNumArguments(CXCursor.$.ofAddress(C));
    }

    /** {@code int clang_Cursor_getNumArguments(CXCursor C)} */
    public static int clang_Cursor_getNumArguments(CXCursor C) {
        return nclang_Cursor_getNumArguments(C.address());
    }

    // --- [ clang_Cursor_getArgument ] ---

    /** {@code CXCursor clang_Cursor_getArgument(CXCursor C, unsigned i)} */
    public static void nclang_Cursor_getArgument(long C, int i, long __result) {
        $.Cursor_getArgument((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C), i);
    }

    /** {@code CXCursor clang_Cursor_getArgument(CXCursor C, unsigned i)} */
    public static CXCursor clang_Cursor_getArgument(CXCursor C, @NativeType("unsigned") int i, CXCursor __result) {
        nclang_Cursor_getArgument(C.address(), i, __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getNumTemplateArguments ] ---

    /** {@code int clang_Cursor_getNumTemplateArguments(CXCursor C)} */
    public static int nclang_Cursor_getNumTemplateArguments(long C) {
        return $.Cursor_getNumTemplateArguments(CXCursor.$.ofAddress(C));
    }

    /** {@code int clang_Cursor_getNumTemplateArguments(CXCursor C)} */
    public static int clang_Cursor_getNumTemplateArguments(CXCursor C) {
        return nclang_Cursor_getNumTemplateArguments(C.address());
    }

    // --- [ clang_Cursor_getTemplateArgumentKind ] ---

    /** {@code enum CXTemplateArgumentKind clang_Cursor_getTemplateArgumentKind(CXCursor C, unsigned I)} */
    public static int nclang_Cursor_getTemplateArgumentKind(long C, int I) {
        return $.Cursor_getTemplateArgumentKind(CXCursor.$.ofAddress(C), I);
    }

    /** {@code enum CXTemplateArgumentKind clang_Cursor_getTemplateArgumentKind(CXCursor C, unsigned I)} */
    public static @NativeType("enum CXTemplateArgumentKind") int clang_Cursor_getTemplateArgumentKind(CXCursor C, @NativeType("unsigned") int I) {
        return nclang_Cursor_getTemplateArgumentKind(C.address(), I);
    }

    // --- [ clang_Cursor_getTemplateArgumentType ] ---

    /** {@code CXType clang_Cursor_getTemplateArgumentType(CXCursor C, unsigned I)} */
    public static void nclang_Cursor_getTemplateArgumentType(long C, int I, long __result) {
        $.Cursor_getTemplateArgumentType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C), I);
    }

    /** {@code CXType clang_Cursor_getTemplateArgumentType(CXCursor C, unsigned I)} */
    public static CXType clang_Cursor_getTemplateArgumentType(CXCursor C, @NativeType("unsigned") int I, CXType __result) {
        nclang_Cursor_getTemplateArgumentType(C.address(), I, __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getTemplateArgumentValue ] ---

    /** {@code long long clang_Cursor_getTemplateArgumentValue(CXCursor C, unsigned I)} */
    public static long nclang_Cursor_getTemplateArgumentValue(long C, int I) {
        return $.Cursor_getTemplateArgumentValue(CXCursor.$.ofAddress(C), I);
    }

    /** {@code long long clang_Cursor_getTemplateArgumentValue(CXCursor C, unsigned I)} */
    public static @NativeType("long long") long clang_Cursor_getTemplateArgumentValue(CXCursor C, @NativeType("unsigned") int I) {
        return nclang_Cursor_getTemplateArgumentValue(C.address(), I);
    }

    // --- [ clang_Cursor_getTemplateArgumentUnsignedValue ] ---

    /** {@code unsigned long long clang_Cursor_getTemplateArgumentUnsignedValue(CXCursor C, unsigned I)} */
    public static long nclang_Cursor_getTemplateArgumentUnsignedValue(long C, int I) {
        return $.Cursor_getTemplateArgumentUnsignedValue(CXCursor.$.ofAddress(C), I);
    }

    /** {@code unsigned long long clang_Cursor_getTemplateArgumentUnsignedValue(CXCursor C, unsigned I)} */
    public static @NativeType("unsigned long long") long clang_Cursor_getTemplateArgumentUnsignedValue(CXCursor C, @NativeType("unsigned") int I) {
        return nclang_Cursor_getTemplateArgumentUnsignedValue(C.address(), I);
    }

    // --- [ clang_equalTypes ] ---

    /** {@code unsigned clang_equalTypes(CXType A, CXType B)} */
    public static int nclang_equalTypes(long A, long B) {
        return $.equalTypes(CXType.$.ofAddress(A), CXType.$.ofAddress(B)) ? 1 : 0;
    }

    /** {@code unsigned clang_equalTypes(CXType A, CXType B)} */
    public static @NativeType("unsigned") boolean clang_equalTypes(CXType A, CXType B) {
        return nclang_equalTypes(A.address(), B.address()) != 0;
    }

    // --- [ clang_getCanonicalType ] ---

    /** {@code CXType clang_getCanonicalType(CXType T)} */
    public static void nclang_getCanonicalType(long T, long __result) {
        $.getCanonicalType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXType clang_getCanonicalType(CXType T)} */
    public static CXType clang_getCanonicalType(CXType T, CXType __result) {
        nclang_getCanonicalType(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_isConstQualifiedType ] ---

    /** {@code unsigned clang_isConstQualifiedType(CXType T)} */
    public static int nclang_isConstQualifiedType(long T) {
        return $.isConstQualifiedType(CXType.$.ofAddress(T)) ? 1 : 0;
    }

    /** {@code unsigned clang_isConstQualifiedType(CXType T)} */
    public static @NativeType("unsigned") boolean clang_isConstQualifiedType(CXType T) {
        return nclang_isConstQualifiedType(T.address()) != 0;
    }

    // --- [ clang_Cursor_isMacroFunctionLike ] ---

    /** {@code unsigned clang_Cursor_isMacroFunctionLike(CXCursor C)} */
    public static int nclang_Cursor_isMacroFunctionLike(long C) {
        return $.Cursor_isMacroFunctionLike(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isMacroFunctionLike(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isMacroFunctionLike(CXCursor C) {
        return nclang_Cursor_isMacroFunctionLike(C.address()) != 0;
    }

    // --- [ clang_Cursor_isMacroBuiltin ] ---

    /** {@code unsigned clang_Cursor_isMacroBuiltin(CXCursor C)} */
    public static int nclang_Cursor_isMacroBuiltin(long C) {
        return $.Cursor_isMacroBuiltin(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isMacroBuiltin(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isMacroBuiltin(CXCursor C) {
        return nclang_Cursor_isMacroBuiltin(C.address()) != 0;
    }

    // --- [ clang_Cursor_isFunctionInlined ] ---

    /** {@code unsigned clang_Cursor_isFunctionInlined(CXCursor C)} */
    public static int nclang_Cursor_isFunctionInlined(long C) {
        return $.Cursor_isFunctionInlined(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isFunctionInlined(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isFunctionInlined(CXCursor C) {
        return nclang_Cursor_isFunctionInlined(C.address()) != 0;
    }

    // --- [ clang_isVolatileQualifiedType ] ---

    /** {@code unsigned clang_isVolatileQualifiedType(CXType T)} */
    public static int nclang_isVolatileQualifiedType(long T) {
        return $.isVolatileQualifiedType(CXType.$.ofAddress(T)) ? 1 : 0;
    }

    /** {@code unsigned clang_isVolatileQualifiedType(CXType T)} */
    public static @NativeType("unsigned") boolean clang_isVolatileQualifiedType(CXType T) {
        return nclang_isVolatileQualifiedType(T.address()) != 0;
    }

    // --- [ clang_isRestrictQualifiedType ] ---

    /** {@code unsigned clang_isRestrictQualifiedType(CXType T)} */
    public static int nclang_isRestrictQualifiedType(long T) {
        return $.isRestrictQualifiedType(CXType.$.ofAddress(T)) ? 1 : 0;
    }

    /** {@code unsigned clang_isRestrictQualifiedType(CXType T)} */
    public static @NativeType("unsigned") boolean clang_isRestrictQualifiedType(CXType T) {
        return nclang_isRestrictQualifiedType(T.address()) != 0;
    }

    // --- [ clang_getAddressSpace ] ---

    /** {@code unsigned clang_getAddressSpace(CXType T)} */
    public static int nclang_getAddressSpace(long T) {
        return $.getAddressSpace(CXType.$.ofAddress(T));
    }

    /** {@code unsigned clang_getAddressSpace(CXType T)} */
    public static @NativeType("unsigned") int clang_getAddressSpace(CXType T) {
        return nclang_getAddressSpace(T.address());
    }

    // --- [ clang_getTypedefName ] ---

    /** {@code CXString clang_getTypedefName(CXType CT)} */
    public static void nclang_getTypedefName(long CT, long __result) {
        $.getTypedefName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(CT));
    }

    /** {@code CXString clang_getTypedefName(CXType CT)} */
    public static CXString clang_getTypedefName(CXType CT, CXString __result) {
        nclang_getTypedefName(CT.address(), __result.address());
        return __result;
    }

    // --- [ clang_getPointeeType ] ---

    /** {@code CXType clang_getPointeeType(CXType T)} */
    public static void nclang_getPointeeType(long T, long __result) {
        $.getPointeeType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXType clang_getPointeeType(CXType T)} */
    public static CXType clang_getPointeeType(CXType T, CXType __result) {
        nclang_getPointeeType(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_getUnqualifiedType ] ---

    /** {@code CXType clang_getUnqualifiedType(CXType CT)} */
    public static void nclang_getUnqualifiedType(long CT, long __result) {
        $.getUnqualifiedType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(CT));
    }

    /** {@code CXType clang_getUnqualifiedType(CXType CT)} */
    public static CXType clang_getUnqualifiedType(CXType CT, CXType __result) {
        nclang_getUnqualifiedType(CT.address(), __result.address());
        return __result;
    }

    // --- [ clang_getNonReferenceType ] ---

    /** {@code CXType clang_getNonReferenceType(CXType CT)} */
    public static void nclang_getNonReferenceType(long CT, long __result) {
        $.getNonReferenceType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(CT));
    }

    /** {@code CXType clang_getNonReferenceType(CXType CT)} */
    public static CXType clang_getNonReferenceType(CXType CT, CXType __result) {
        nclang_getNonReferenceType(CT.address(), __result.address());
        return __result;
    }

    // --- [ clang_getTypeDeclaration ] ---

    /** {@code CXCursor clang_getTypeDeclaration(CXType T)} */
    public static void nclang_getTypeDeclaration(long T, long __result) {
        $.getTypeDeclaration((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXCursor clang_getTypeDeclaration(CXType T)} */
    public static CXCursor clang_getTypeDeclaration(CXType T, CXCursor __result) {
        nclang_getTypeDeclaration(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_getDeclObjCTypeEncoding ] ---

    /** {@code CXString clang_getDeclObjCTypeEncoding(CXCursor C)} */
    public static void nclang_getDeclObjCTypeEncoding(long C, long __result) {
        $.getDeclObjCTypeEncoding((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXString clang_getDeclObjCTypeEncoding(CXCursor C)} */
    public static CXString clang_getDeclObjCTypeEncoding(CXCursor C, CXString __result) {
        nclang_getDeclObjCTypeEncoding(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_Type_getObjCEncoding ] ---

    /** {@code CXString clang_Type_getObjCEncoding(CXType type)} */
    public static void nclang_Type_getObjCEncoding(long type, long __result) {
        $.Type_getObjCEncoding((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(type));
    }

    /** {@code CXString clang_Type_getObjCEncoding(CXType type)} */
    public static CXString clang_Type_getObjCEncoding(CXType type, CXString __result) {
        nclang_Type_getObjCEncoding(type.address(), __result.address());
        return __result;
    }

    // --- [ clang_getTypeKindSpelling ] ---

    /** {@code CXString clang_getTypeKindSpelling(enum CXTypeKind K)} */
    public static void nclang_getTypeKindSpelling(int K, long __result) {
        $.getTypeKindSpelling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), K);
    }

    /** {@code CXString clang_getTypeKindSpelling(enum CXTypeKind K)} */
    public static CXString clang_getTypeKindSpelling(@NativeType("enum CXTypeKind") int K, CXString __result) {
        nclang_getTypeKindSpelling(K, __result.address());
        return __result;
    }

    // --- [ clang_getFunctionTypeCallingConv ] ---

    /** {@code enum CXCallingConv clang_getFunctionTypeCallingConv(CXType T)} */
    public static int nclang_getFunctionTypeCallingConv(long T) {
        return $.getFunctionTypeCallingConv(CXType.$.ofAddress(T));
    }

    /** {@code enum CXCallingConv clang_getFunctionTypeCallingConv(CXType T)} */
    public static @NativeType("enum CXCallingConv") int clang_getFunctionTypeCallingConv(CXType T) {
        return nclang_getFunctionTypeCallingConv(T.address());
    }

    // --- [ clang_getResultType ] ---

    /** {@code CXType clang_getResultType(CXType T)} */
    public static void nclang_getResultType(long T, long __result) {
        $.getResultType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXType clang_getResultType(CXType T)} */
    public static CXType clang_getResultType(CXType T, CXType __result) {
        nclang_getResultType(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_getExceptionSpecificationType ] ---

    /** {@code int clang_getExceptionSpecificationType(CXType T)} */
    public static int nclang_getExceptionSpecificationType(long T) {
        return $.getExceptionSpecificationType(CXType.$.ofAddress(T));
    }

    /** {@code int clang_getExceptionSpecificationType(CXType T)} */
    public static int clang_getExceptionSpecificationType(CXType T) {
        return nclang_getExceptionSpecificationType(T.address());
    }

    // --- [ clang_getNumArgTypes ] ---

    /** {@code int clang_getNumArgTypes(CXType T)} */
    public static int nclang_getNumArgTypes(long T) {
        return $.getNumArgTypes(CXType.$.ofAddress(T));
    }

    /** {@code int clang_getNumArgTypes(CXType T)} */
    public static int clang_getNumArgTypes(CXType T) {
        return nclang_getNumArgTypes(T.address());
    }

    // --- [ clang_getArgType ] ---

    /** {@code CXType clang_getArgType(CXType T, unsigned i)} */
    public static void nclang_getArgType(long T, int i, long __result) {
        $.getArgType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T), i);
    }

    /** {@code CXType clang_getArgType(CXType T, unsigned i)} */
    public static CXType clang_getArgType(CXType T, @NativeType("unsigned") int i, CXType __result) {
        nclang_getArgType(T.address(), i, __result.address());
        return __result;
    }

    // --- [ clang_Type_getObjCObjectBaseType ] ---

    /** {@code CXType clang_Type_getObjCObjectBaseType(CXType T)} */
    public static void nclang_Type_getObjCObjectBaseType(long T, long __result) {
        $.Type_getObjCObjectBaseType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXType clang_Type_getObjCObjectBaseType(CXType T)} */
    public static CXType clang_Type_getObjCObjectBaseType(CXType T, CXType __result) {
        nclang_Type_getObjCObjectBaseType(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_Type_getNumObjCProtocolRefs ] ---

    /** {@code unsigned clang_Type_getNumObjCProtocolRefs(CXType T)} */
    public static int nclang_Type_getNumObjCProtocolRefs(long T) {
        return $.Type_getNumObjCProtocolRefs(CXType.$.ofAddress(T));
    }

    /** {@code unsigned clang_Type_getNumObjCProtocolRefs(CXType T)} */
    public static @NativeType("unsigned") int clang_Type_getNumObjCProtocolRefs(CXType T) {
        return nclang_Type_getNumObjCProtocolRefs(T.address());
    }

    // --- [ clang_Type_getObjCProtocolDecl ] ---

    /** {@code CXCursor clang_Type_getObjCProtocolDecl(CXType T, unsigned i)} */
    public static void nclang_Type_getObjCProtocolDecl(long T, int i, long __result) {
        $.Type_getObjCProtocolDecl((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T), i);
    }

    /** {@code CXCursor clang_Type_getObjCProtocolDecl(CXType T, unsigned i)} */
    public static CXCursor clang_Type_getObjCProtocolDecl(CXType T, @NativeType("unsigned") int i, CXCursor __result) {
        nclang_Type_getObjCProtocolDecl(T.address(), i, __result.address());
        return __result;
    }

    // --- [ clang_Type_getNumObjCTypeArgs ] ---

    /** {@code unsigned clang_Type_getNumObjCTypeArgs(CXType T)} */
    public static int nclang_Type_getNumObjCTypeArgs(long T) {
        return $.Type_getNumObjCTypeArgs(CXType.$.ofAddress(T));
    }

    /** {@code unsigned clang_Type_getNumObjCTypeArgs(CXType T)} */
    public static @NativeType("unsigned") int clang_Type_getNumObjCTypeArgs(CXType T) {
        return nclang_Type_getNumObjCTypeArgs(T.address());
    }

    // --- [ clang_Type_getObjCTypeArg ] ---

    /** {@code CXType clang_Type_getObjCTypeArg(CXType T, unsigned i)} */
    public static void nclang_Type_getObjCTypeArg(long T, int i, long __result) {
        $.Type_getObjCTypeArg((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T), i);
    }

    /** {@code CXType clang_Type_getObjCTypeArg(CXType T, unsigned i)} */
    public static CXType clang_Type_getObjCTypeArg(CXType T, @NativeType("unsigned") int i, CXType __result) {
        nclang_Type_getObjCTypeArg(T.address(), i, __result.address());
        return __result;
    }

    // --- [ clang_isFunctionTypeVariadic ] ---

    /** {@code unsigned clang_isFunctionTypeVariadic(CXType T)} */
    public static int nclang_isFunctionTypeVariadic(long T) {
        return $.isFunctionTypeVariadic(CXType.$.ofAddress(T)) ? 1 : 0;
    }

    /** {@code unsigned clang_isFunctionTypeVariadic(CXType T)} */
    public static @NativeType("unsigned") boolean clang_isFunctionTypeVariadic(CXType T) {
        return nclang_isFunctionTypeVariadic(T.address()) != 0;
    }

    // --- [ clang_getCursorResultType ] ---

    /** {@code CXType clang_getCursorResultType(CXCursor C)} */
    public static void nclang_getCursorResultType(long C, long __result) {
        $.getCursorResultType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXType clang_getCursorResultType(CXCursor C)} */
    public static CXType clang_getCursorResultType(CXCursor C, CXType __result) {
        nclang_getCursorResultType(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_getCursorExceptionSpecificationType ] ---

    /** {@code int clang_getCursorExceptionSpecificationType(CXCursor C)} */
    public static int nclang_getCursorExceptionSpecificationType(long C) {
        return $.getCursorExceptionSpecificationType(CXCursor.$.ofAddress(C));
    }

    /** {@code int clang_getCursorExceptionSpecificationType(CXCursor C)} */
    public static int clang_getCursorExceptionSpecificationType(CXCursor C) {
        return nclang_getCursorExceptionSpecificationType(C.address());
    }

    // --- [ clang_isPODType ] ---

    /** {@code unsigned clang_isPODType(CXType T)} */
    public static int nclang_isPODType(long T) {
        return $.isPODType(CXType.$.ofAddress(T)) ? 1 : 0;
    }

    /** {@code unsigned clang_isPODType(CXType T)} */
    public static @NativeType("unsigned") boolean clang_isPODType(CXType T) {
        return nclang_isPODType(T.address()) != 0;
    }

    // --- [ clang_getElementType ] ---

    /** {@code CXType clang_getElementType(CXType T)} */
    public static void nclang_getElementType(long T, long __result) {
        $.getElementType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXType clang_getElementType(CXType T)} */
    public static CXType clang_getElementType(CXType T, CXType __result) {
        nclang_getElementType(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_getNumElements ] ---

    /** {@code long long clang_getNumElements(CXType T)} */
    public static long nclang_getNumElements(long T) {
        return $.getNumElements(CXType.$.ofAddress(T));
    }

    /** {@code long long clang_getNumElements(CXType T)} */
    public static @NativeType("long long") long clang_getNumElements(CXType T) {
        return nclang_getNumElements(T.address());
    }

    // --- [ clang_getArrayElementType ] ---

    /** {@code CXType clang_getArrayElementType(CXType T)} */
    public static void nclang_getArrayElementType(long T, long __result) {
        $.getArrayElementType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXType clang_getArrayElementType(CXType T)} */
    public static CXType clang_getArrayElementType(CXType T, CXType __result) {
        nclang_getArrayElementType(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_getArraySize ] ---

    /** {@code long long clang_getArraySize(CXType T)} */
    public static long nclang_getArraySize(long T) {
        return $.getArraySize(CXType.$.ofAddress(T));
    }

    /** {@code long long clang_getArraySize(CXType T)} */
    public static @NativeType("long long") long clang_getArraySize(CXType T) {
        return nclang_getArraySize(T.address());
    }

    // --- [ clang_Type_getNamedType ] ---

    /** {@code CXType clang_Type_getNamedType(CXType T)} */
    public static void nclang_Type_getNamedType(long T, long __result) {
        $.Type_getNamedType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXType clang_Type_getNamedType(CXType T)} */
    public static CXType clang_Type_getNamedType(CXType T, CXType __result) {
        nclang_Type_getNamedType(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_Type_isTransparentTagTypedef ] ---

    /** {@code unsigned clang_Type_isTransparentTagTypedef(CXType T)} */
    public static int nclang_Type_isTransparentTagTypedef(long T) {
        return $.Type_isTransparentTagTypedef(CXType.$.ofAddress(T)) ? 1 : 0;
    }

    /** {@code unsigned clang_Type_isTransparentTagTypedef(CXType T)} */
    public static @NativeType("unsigned") boolean clang_Type_isTransparentTagTypedef(CXType T) {
        return nclang_Type_isTransparentTagTypedef(T.address()) != 0;
    }

    // --- [ clang_Type_getNullability ] ---

    /** {@code enum CXTypeNullabilityKind clang_Type_getNullability(CXType T)} */
    public static int nclang_Type_getNullability(long T) {
        return $.Type_getNullability(CXType.$.ofAddress(T));
    }

    /** {@code enum CXTypeNullabilityKind clang_Type_getNullability(CXType T)} */
    public static @NativeType("enum CXTypeNullabilityKind") int clang_Type_getNullability(CXType T) {
        return nclang_Type_getNullability(T.address());
    }

    // --- [ clang_Type_getAlignOf ] ---

    /** {@code long long clang_Type_getAlignOf(CXType T)} */
    public static long nclang_Type_getAlignOf(long T) {
        return $.Type_getAlignOf(CXType.$.ofAddress(T));
    }

    /** {@code long long clang_Type_getAlignOf(CXType T)} */
    public static @NativeType("long long") long clang_Type_getAlignOf(CXType T) {
        return nclang_Type_getAlignOf(T.address());
    }

    // --- [ clang_Type_getClassType ] ---

    /** {@code CXType clang_Type_getClassType(CXType T)} */
    public static void nclang_Type_getClassType(long T, long __result) {
        $.Type_getClassType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXType clang_Type_getClassType(CXType T)} */
    public static CXType clang_Type_getClassType(CXType T, CXType __result) {
        nclang_Type_getClassType(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_Type_getSizeOf ] ---

    /** {@code long long clang_Type_getSizeOf(CXType T)} */
    public static long nclang_Type_getSizeOf(long T) {
        return $.Type_getSizeOf(CXType.$.ofAddress(T));
    }

    /** {@code long long clang_Type_getSizeOf(CXType T)} */
    public static @NativeType("long long") long clang_Type_getSizeOf(CXType T) {
        return nclang_Type_getSizeOf(T.address());
    }

    // --- [ clang_Type_getOffsetOf ] ---

    /** {@code long long clang_Type_getOffsetOf(CXType T, char const * S)} */
    public static long nclang_Type_getOffsetOf(long T, long S) {
        return $.Type_getOffsetOf(CXType.$.ofAddress(T), S);
    }

    /** {@code long long clang_Type_getOffsetOf(CXType T, char const * S)} */
    public static @NativeType("long long") long clang_Type_getOffsetOf(CXType T, @NativeType("char const *") ByteBuffer S) {
        if (CHECKS) {
            checkNT1(S);
        }
        return nclang_Type_getOffsetOf(T.address(), memAddress(S));
    }

    /** {@code long long clang_Type_getOffsetOf(CXType T, char const * S)} */
    public static @NativeType("long long") long clang_Type_getOffsetOf(CXType T, @NativeType("char const *") CharSequence S) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(S, true);
            var SEncoded = stack.getPointerAddress();
            return nclang_Type_getOffsetOf(T.address(), SEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_Type_getModifiedType ] ---

    /** {@code CXType clang_Type_getModifiedType(CXType T)} */
    public static void nclang_Type_getModifiedType(long T, long __result) {
        $.Type_getModifiedType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T));
    }

    /** {@code CXType clang_Type_getModifiedType(CXType T)} */
    public static CXType clang_Type_getModifiedType(CXType T, CXType __result) {
        nclang_Type_getModifiedType(T.address(), __result.address());
        return __result;
    }

    // --- [ clang_Type_getValueType ] ---

    /** {@code CXType clang_Type_getValueType(CXType CT)} */
    public static void nclang_Type_getValueType(long CT, long __result) {
        $.Type_getValueType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(CT));
    }

    /** {@code CXType clang_Type_getValueType(CXType CT)} */
    public static CXType clang_Type_getValueType(CXType CT, CXType __result) {
        nclang_Type_getValueType(CT.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getOffsetOfField ] ---

    /** {@code long long clang_Cursor_getOffsetOfField(CXCursor C)} */
    public static long nclang_Cursor_getOffsetOfField(long C) {
        return $.Cursor_getOffsetOfField(CXCursor.$.ofAddress(C));
    }

    /** {@code long long clang_Cursor_getOffsetOfField(CXCursor C)} */
    public static @NativeType("long long") long clang_Cursor_getOffsetOfField(CXCursor C) {
        return nclang_Cursor_getOffsetOfField(C.address());
    }

    // --- [ clang_Cursor_isAnonymous ] ---

    /** {@code unsigned clang_Cursor_isAnonymous(CXCursor C)} */
    public static int nclang_Cursor_isAnonymous(long C) {
        return $.Cursor_isAnonymous(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isAnonymous(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isAnonymous(CXCursor C) {
        return nclang_Cursor_isAnonymous(C.address()) != 0;
    }

    // --- [ clang_Cursor_isAnonymousRecordDecl ] ---

    /** {@code unsigned clang_Cursor_isAnonymousRecordDecl(CXCursor C)} */
    public static int nclang_Cursor_isAnonymousRecordDecl(long C) {
        return $.Cursor_isAnonymousRecordDecl(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isAnonymousRecordDecl(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isAnonymousRecordDecl(CXCursor C) {
        return nclang_Cursor_isAnonymousRecordDecl(C.address()) != 0;
    }

    // --- [ clang_Cursor_isInlineNamespace ] ---

    /** {@code unsigned clang_Cursor_isInlineNamespace(CXCursor C)} */
    public static int nclang_Cursor_isInlineNamespace(long C) {
        return $.Cursor_isInlineNamespace(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isInlineNamespace(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isInlineNamespace(CXCursor C) {
        return nclang_Cursor_isInlineNamespace(C.address()) != 0;
    }

    // --- [ clang_Type_getNumTemplateArguments ] ---

    /** {@code int clang_Type_getNumTemplateArguments(CXType T)} */
    public static int nclang_Type_getNumTemplateArguments(long T) {
        return $.Type_getNumTemplateArguments(CXType.$.ofAddress(T));
    }

    /** {@code int clang_Type_getNumTemplateArguments(CXType T)} */
    public static int clang_Type_getNumTemplateArguments(CXType T) {
        return nclang_Type_getNumTemplateArguments(T.address());
    }

    // --- [ clang_Type_getTemplateArgumentAsType ] ---

    /** {@code CXType clang_Type_getTemplateArgumentAsType(CXType T, unsigned i)} */
    public static void nclang_Type_getTemplateArgumentAsType(long T, int i, long __result) {
        $.Type_getTemplateArgumentAsType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(T), i);
    }

    /** {@code CXType clang_Type_getTemplateArgumentAsType(CXType T, unsigned i)} */
    public static CXType clang_Type_getTemplateArgumentAsType(CXType T, @NativeType("unsigned") int i, CXType __result) {
        nclang_Type_getTemplateArgumentAsType(T.address(), i, __result.address());
        return __result;
    }

    // --- [ clang_Type_getCXXRefQualifier ] ---

    /** {@code enum CXRefQualifierKind clang_Type_getCXXRefQualifier(CXType T)} */
    public static int nclang_Type_getCXXRefQualifier(long T) {
        return $.Type_getCXXRefQualifier(CXType.$.ofAddress(T));
    }

    /** {@code enum CXRefQualifierKind clang_Type_getCXXRefQualifier(CXType T)} */
    public static @NativeType("enum CXRefQualifierKind") int clang_Type_getCXXRefQualifier(CXType T) {
        return nclang_Type_getCXXRefQualifier(T.address());
    }

    // --- [ clang_isVirtualBase ] ---

    /** {@code unsigned clang_isVirtualBase(CXCursor cursor)} */
    public static int nclang_isVirtualBase(long cursor) {
        return $.isVirtualBase(CXCursor.$.ofAddress(cursor)) ? 1 : 0;
    }

    /** {@code unsigned clang_isVirtualBase(CXCursor cursor)} */
    public static @NativeType("unsigned") boolean clang_isVirtualBase(CXCursor cursor) {
        return nclang_isVirtualBase(cursor.address()) != 0;
    }

    // --- [ clang_getOffsetOfBase ] ---

    /** {@code long long clang_getOffsetOfBase(CXCursor Parent, CXCursor Base)} */
    public static long nclang_getOffsetOfBase(long Parent, long Base) {
        return $.getOffsetOfBase(CXCursor.$.ofAddress(Parent), CXCursor.$.ofAddress(Base));
    }

    /** {@code long long clang_getOffsetOfBase(CXCursor Parent, CXCursor Base)} */
    public static @NativeType("long long") long clang_getOffsetOfBase(CXCursor Parent, CXCursor Base) {
        return nclang_getOffsetOfBase(Parent.address(), Base.address());
    }

    // --- [ clang_getCXXAccessSpecifier ] ---

    /** {@code enum CX_CXXAccessSpecifier clang_getCXXAccessSpecifier(CXCursor cursor)} */
    public static int nclang_getCXXAccessSpecifier(long cursor) {
        return $.getCXXAccessSpecifier(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CX_CXXAccessSpecifier clang_getCXXAccessSpecifier(CXCursor cursor)} */
    public static @NativeType("enum CX_CXXAccessSpecifier") int clang_getCXXAccessSpecifier(CXCursor cursor) {
        return nclang_getCXXAccessSpecifier(cursor.address());
    }

    // --- [ clang_Cursor_getBinaryOpcode ] ---

    /** {@code enum CX_BinaryOperatorKind clang_Cursor_getBinaryOpcode(CXCursor cursor)} */
    public static int nclang_Cursor_getBinaryOpcode(long cursor) {
        return $.Cursor_getBinaryOpcode(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CX_BinaryOperatorKind clang_Cursor_getBinaryOpcode(CXCursor cursor)} */
    public static @NativeType("enum CX_BinaryOperatorKind") int clang_Cursor_getBinaryOpcode(CXCursor cursor) {
        return nclang_Cursor_getBinaryOpcode(cursor.address());
    }

    // --- [ clang_Cursor_getBinaryOpcodeStr ] ---

    /** {@code CXString clang_Cursor_getBinaryOpcodeStr(enum CX_BinaryOperatorKind Op)} */
    public static void nclang_Cursor_getBinaryOpcodeStr(int Op, long __result) {
        $.Cursor_getBinaryOpcodeStr((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Op);
    }

    /** {@code CXString clang_Cursor_getBinaryOpcodeStr(enum CX_BinaryOperatorKind Op)} */
    public static CXString clang_Cursor_getBinaryOpcodeStr(@NativeType("enum CX_BinaryOperatorKind") int Op, CXString __result) {
        nclang_Cursor_getBinaryOpcodeStr(Op, __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getStorageClass ] ---

    /** {@code enum CX_StorageClass clang_Cursor_getStorageClass(CXCursor cursor)} */
    public static int nclang_Cursor_getStorageClass(long cursor) {
        return $.Cursor_getStorageClass(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CX_StorageClass clang_Cursor_getStorageClass(CXCursor cursor)} */
    public static @NativeType("enum CX_StorageClass") int clang_Cursor_getStorageClass(CXCursor cursor) {
        return nclang_Cursor_getStorageClass(cursor.address());
    }

    // --- [ clang_getNumOverloadedDecls ] ---

    /** {@code unsigned clang_getNumOverloadedDecls(CXCursor cursor)} */
    public static int nclang_getNumOverloadedDecls(long cursor) {
        return $.getNumOverloadedDecls(CXCursor.$.ofAddress(cursor));
    }

    /** {@code unsigned clang_getNumOverloadedDecls(CXCursor cursor)} */
    public static @NativeType("unsigned") int clang_getNumOverloadedDecls(CXCursor cursor) {
        return nclang_getNumOverloadedDecls(cursor.address());
    }

    // --- [ clang_getOverloadedDecl ] ---

    /** {@code CXCursor clang_getOverloadedDecl(CXCursor cursor, unsigned index)} */
    public static void nclang_getOverloadedDecl(long cursor, int index, long __result) {
        $.getOverloadedDecl((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor), index);
    }

    /** {@code CXCursor clang_getOverloadedDecl(CXCursor cursor, unsigned index)} */
    public static CXCursor clang_getOverloadedDecl(CXCursor cursor, @NativeType("unsigned") int index, CXCursor __result) {
        nclang_getOverloadedDecl(cursor.address(), index, __result.address());
        return __result;
    }

    // --- [ clang_getIBOutletCollectionType ] ---

    /** {@code CXType clang_getIBOutletCollectionType(CXCursor cursor)} */
    public static void nclang_getIBOutletCollectionType(long cursor, long __result) {
        $.getIBOutletCollectionType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXType clang_getIBOutletCollectionType(CXCursor cursor)} */
    public static CXType clang_getIBOutletCollectionType(CXCursor cursor, CXType __result) {
        nclang_getIBOutletCollectionType(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_visitChildren ] ---

    /** {@code unsigned clang_visitChildren(CXCursor parent, enum CXChildVisitResult (*) (CXCursor, CXCursor, CXClientData) visitor, CXClientData client_data)} */
    public static int nclang_visitChildren(long parent, long visitor, long client_data) {
        return $.visitChildren(CXCursor.$.ofAddress(parent), visitor, client_data) ? 1 : 0;
    }

    /** {@code unsigned clang_visitChildren(CXCursor parent, enum CXChildVisitResult (*) (CXCursor, CXCursor, CXClientData) visitor, CXClientData client_data)} */
    public static @NativeType("unsigned") boolean clang_visitChildren(CXCursor parent, @NativeType("enum CXChildVisitResult (*) (CXCursor, CXCursor, CXClientData)") CXCursorVisitor visitor, @NativeType("CXClientData") long client_data) {
        return nclang_visitChildren(parent.address(), visitor.address(), client_data) != 0;
    }

    // --- [ clang_getCursorUSR ] ---

    /** {@code CXString clang_getCursorUSR(CXCursor cursor)} */
    public static void nclang_getCursorUSR(long cursor, long __result) {
        $.getCursorUSR((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXString clang_getCursorUSR(CXCursor cursor)} */
    public static CXString clang_getCursorUSR(CXCursor cursor, CXString __result) {
        nclang_getCursorUSR(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_constructUSR_ObjCClass ] ---

    /** {@code CXString clang_constructUSR_ObjCClass(char const * class_name)} */
    public static void nclang_constructUSR_ObjCClass(long class_name, long __result) {
        $.constructUSR_ObjCClass((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), class_name);
    }

    /** {@code CXString clang_constructUSR_ObjCClass(char const * class_name)} */
    public static CXString clang_constructUSR_ObjCClass(@NativeType("char const *") ByteBuffer class_name, CXString __result) {
        if (CHECKS) {
            checkNT1(class_name);
        }
        nclang_constructUSR_ObjCClass(memAddress(class_name), __result.address());
        return __result;
    }

    /** {@code CXString clang_constructUSR_ObjCClass(char const * class_name)} */
    public static CXString clang_constructUSR_ObjCClass(@NativeType("char const *") CharSequence class_name, CXString __result) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(class_name, true);
            var class_nameEncoded = stack.getPointerAddress();
            nclang_constructUSR_ObjCClass(class_nameEncoded, __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_constructUSR_ObjCCategory ] ---

    /** {@code CXString clang_constructUSR_ObjCCategory(char const * class_name, char const * category_name)} */
    public static void nclang_constructUSR_ObjCCategory(long class_name, long category_name, long __result) {
        $.constructUSR_ObjCCategory((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), class_name, category_name);
    }

    /** {@code CXString clang_constructUSR_ObjCCategory(char const * class_name, char const * category_name)} */
    public static CXString clang_constructUSR_ObjCCategory(@NativeType("char const *") ByteBuffer class_name, @NativeType("char const *") ByteBuffer category_name, CXString __result) {
        if (CHECKS) {
            checkNT1(class_name);
            checkNT1(category_name);
        }
        nclang_constructUSR_ObjCCategory(memAddress(class_name), memAddress(category_name), __result.address());
        return __result;
    }

    /** {@code CXString clang_constructUSR_ObjCCategory(char const * class_name, char const * category_name)} */
    public static CXString clang_constructUSR_ObjCCategory(@NativeType("char const *") CharSequence class_name, @NativeType("char const *") CharSequence category_name, CXString __result) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(class_name, true);
            var class_nameEncoded = stack.getPointerAddress();
            stack.nUTF8(category_name, true);
            var category_nameEncoded = stack.getPointerAddress();
            nclang_constructUSR_ObjCCategory(class_nameEncoded, category_nameEncoded, __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_constructUSR_ObjCProtocol ] ---

    /** {@code CXString clang_constructUSR_ObjCProtocol(char const * protocol_name)} */
    public static void nclang_constructUSR_ObjCProtocol(long protocol_name, long __result) {
        $.constructUSR_ObjCProtocol((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), protocol_name);
    }

    /** {@code CXString clang_constructUSR_ObjCProtocol(char const * protocol_name)} */
    public static CXString clang_constructUSR_ObjCProtocol(@NativeType("char const *") ByteBuffer protocol_name, CXString __result) {
        if (CHECKS) {
            checkNT1(protocol_name);
        }
        nclang_constructUSR_ObjCProtocol(memAddress(protocol_name), __result.address());
        return __result;
    }

    /** {@code CXString clang_constructUSR_ObjCProtocol(char const * protocol_name)} */
    public static CXString clang_constructUSR_ObjCProtocol(@NativeType("char const *") CharSequence protocol_name, CXString __result) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(protocol_name, true);
            var protocol_nameEncoded = stack.getPointerAddress();
            nclang_constructUSR_ObjCProtocol(protocol_nameEncoded, __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_constructUSR_ObjCIvar ] ---

    /** {@code CXString clang_constructUSR_ObjCIvar(char const * name, CXString classUSR)} */
    public static void nclang_constructUSR_ObjCIvar(long name, long classUSR, long __result) {
        $.constructUSR_ObjCIvar((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), name, CXString.$.ofAddress(classUSR));
    }

    /** {@code CXString clang_constructUSR_ObjCIvar(char const * name, CXString classUSR)} */
    public static CXString clang_constructUSR_ObjCIvar(@NativeType("char const *") ByteBuffer name, CXString classUSR, CXString __result) {
        if (CHECKS) {
            checkNT1(name);
        }
        nclang_constructUSR_ObjCIvar(memAddress(name), classUSR.address(), __result.address());
        return __result;
    }

    /** {@code CXString clang_constructUSR_ObjCIvar(char const * name, CXString classUSR)} */
    public static CXString clang_constructUSR_ObjCIvar(@NativeType("char const *") CharSequence name, CXString classUSR, CXString __result) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            nclang_constructUSR_ObjCIvar(nameEncoded, classUSR.address(), __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_constructUSR_ObjCMethod ] ---

    /** {@code CXString clang_constructUSR_ObjCMethod(char const * name, unsigned isInstanceMethod, CXString classUSR)} */
    public static void nclang_constructUSR_ObjCMethod(long name, int isInstanceMethod, long classUSR, long __result) {
        $.constructUSR_ObjCMethod((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), name, isInstanceMethod != 0, CXString.$.ofAddress(classUSR));
    }

    /** {@code CXString clang_constructUSR_ObjCMethod(char const * name, unsigned isInstanceMethod, CXString classUSR)} */
    public static CXString clang_constructUSR_ObjCMethod(@NativeType("char const *") ByteBuffer name, @NativeType("unsigned") boolean isInstanceMethod, CXString classUSR, CXString __result) {
        if (CHECKS) {
            checkNT1(name);
        }
        nclang_constructUSR_ObjCMethod(memAddress(name), isInstanceMethod ? 1 : 0, classUSR.address(), __result.address());
        return __result;
    }

    /** {@code CXString clang_constructUSR_ObjCMethod(char const * name, unsigned isInstanceMethod, CXString classUSR)} */
    public static CXString clang_constructUSR_ObjCMethod(@NativeType("char const *") CharSequence name, @NativeType("unsigned") boolean isInstanceMethod, CXString classUSR, CXString __result) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            nclang_constructUSR_ObjCMethod(nameEncoded, isInstanceMethod ? 1 : 0, classUSR.address(), __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_constructUSR_ObjCProperty ] ---

    /** {@code CXString clang_constructUSR_ObjCProperty(char const * property, CXString classUSR)} */
    public static void nclang_constructUSR_ObjCProperty(long property, long classUSR, long __result) {
        $.constructUSR_ObjCProperty((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), property, CXString.$.ofAddress(classUSR));
    }

    /** {@code CXString clang_constructUSR_ObjCProperty(char const * property, CXString classUSR)} */
    public static CXString clang_constructUSR_ObjCProperty(@NativeType("char const *") ByteBuffer property, CXString classUSR, CXString __result) {
        if (CHECKS) {
            checkNT1(property);
        }
        nclang_constructUSR_ObjCProperty(memAddress(property), classUSR.address(), __result.address());
        return __result;
    }

    /** {@code CXString clang_constructUSR_ObjCProperty(char const * property, CXString classUSR)} */
    public static CXString clang_constructUSR_ObjCProperty(@NativeType("char const *") CharSequence property, CXString classUSR, CXString __result) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(property, true);
            var propertyEncoded = stack.getPointerAddress();
            nclang_constructUSR_ObjCProperty(propertyEncoded, classUSR.address(), __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_getCursorSpelling ] ---

    /** {@code CXString clang_getCursorSpelling(CXCursor cursor)} */
    public static void nclang_getCursorSpelling(long cursor, long __result) {
        $.getCursorSpelling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXString clang_getCursorSpelling(CXCursor cursor)} */
    public static CXString clang_getCursorSpelling(CXCursor cursor, CXString __result) {
        nclang_getCursorSpelling(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getSpellingNameRange ] ---

    /** {@code CXSourceRange clang_Cursor_getSpellingNameRange(CXCursor cursor, unsigned pieceIndex, unsigned options)} */
    public static void nclang_Cursor_getSpellingNameRange(long cursor, int pieceIndex, int options, long __result) {
        $.Cursor_getSpellingNameRange((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor), pieceIndex, options);
    }

    /** {@code CXSourceRange clang_Cursor_getSpellingNameRange(CXCursor cursor, unsigned pieceIndex, unsigned options)} */
    public static CXSourceRange clang_Cursor_getSpellingNameRange(CXCursor cursor, @NativeType("unsigned") int pieceIndex, @NativeType("unsigned") int options, CXSourceRange __result) {
        nclang_Cursor_getSpellingNameRange(cursor.address(), pieceIndex, options, __result.address());
        return __result;
    }

    // --- [ clang_PrintingPolicy_getProperty ] ---

    /** {@code unsigned clang_PrintingPolicy_getProperty(CXPrintingPolicy Policy, enum CXPrintingPolicyProperty Property)} */
    public static @NativeType("unsigned") int clang_PrintingPolicy_getProperty(@NativeType("CXPrintingPolicy") long Policy, @NativeType("enum CXPrintingPolicyProperty") int Property) {
        return $.PrintingPolicy_getProperty(Policy, Property);
    }

    // --- [ clang_PrintingPolicy_setProperty ] ---

    /** {@code void clang_PrintingPolicy_setProperty(CXPrintingPolicy Policy, enum CXPrintingPolicyProperty Property, unsigned Value)} */
    public static void clang_PrintingPolicy_setProperty(@NativeType("CXPrintingPolicy") long Policy, @NativeType("enum CXPrintingPolicyProperty") int Property, @NativeType("unsigned") int Value) {
        $.PrintingPolicy_setProperty(Policy, Property, Value);
    }

    // --- [ clang_getCursorPrintingPolicy ] ---

    /** {@code CXPrintingPolicy clang_getCursorPrintingPolicy(CXCursor cursor)} */
    public static long nclang_getCursorPrintingPolicy(long cursor) {
        return $.getCursorPrintingPolicy(CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXPrintingPolicy clang_getCursorPrintingPolicy(CXCursor cursor)} */
    public static @NativeType("CXPrintingPolicy") long clang_getCursorPrintingPolicy(CXCursor cursor) {
        return nclang_getCursorPrintingPolicy(cursor.address());
    }

    // --- [ clang_PrintingPolicy_dispose ] ---

    /** {@code void clang_PrintingPolicy_dispose(CXPrintingPolicy Policy)} */
    public static void clang_PrintingPolicy_dispose(@NativeType("CXPrintingPolicy") long Policy) {
        $.PrintingPolicy_dispose(Policy);
    }

    // --- [ clang_getCursorPrettyPrinted ] ---

    /** {@code CXString clang_getCursorPrettyPrinted(CXCursor Cursor, CXPrintingPolicy Policy)} */
    public static void nclang_getCursorPrettyPrinted(long Cursor, long Policy, long __result) {
        $.getCursorPrettyPrinted((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(Cursor), Policy);
    }

    /** {@code CXString clang_getCursorPrettyPrinted(CXCursor Cursor, CXPrintingPolicy Policy)} */
    public static CXString clang_getCursorPrettyPrinted(CXCursor Cursor, @NativeType("CXPrintingPolicy") long Policy, CXString __result) {
        nclang_getCursorPrettyPrinted(Cursor.address(), Policy, __result.address());
        return __result;
    }

    // --- [ clang_getTypePrettyPrinted ] ---

    /** {@code CXString clang_getTypePrettyPrinted(CXType CT, CXPrintingPolicy cxPolicy)} */
    public static void nclang_getTypePrettyPrinted(long CT, long cxPolicy, long __result) {
        $.getTypePrettyPrinted((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(CT), cxPolicy);
    }

    /** {@code CXString clang_getTypePrettyPrinted(CXType CT, CXPrintingPolicy cxPolicy)} */
    public static CXString clang_getTypePrettyPrinted(CXType CT, @NativeType("CXPrintingPolicy") long cxPolicy, CXString __result) {
        nclang_getTypePrettyPrinted(CT.address(), cxPolicy, __result.address());
        return __result;
    }

    // --- [ clang_getFullyQualifiedName ] ---

    /** {@code CXString clang_getFullyQualifiedName(CXType CT, CXPrintingPolicy Policy, unsigned WithGlobalNsPrefix)} */
    public static void nclang_getFullyQualifiedName(long CT, long Policy, int WithGlobalNsPrefix, long __result) {
        $.getFullyQualifiedName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXType.$.ofAddress(CT), Policy, WithGlobalNsPrefix);
    }

    /** {@code CXString clang_getFullyQualifiedName(CXType CT, CXPrintingPolicy Policy, unsigned WithGlobalNsPrefix)} */
    public static CXString clang_getFullyQualifiedName(CXType CT, @NativeType("CXPrintingPolicy") long Policy, @NativeType("unsigned") int WithGlobalNsPrefix, CXString __result) {
        nclang_getFullyQualifiedName(CT.address(), Policy, WithGlobalNsPrefix, __result.address());
        return __result;
    }

    // --- [ clang_getCursorDisplayName ] ---

    /** {@code CXString clang_getCursorDisplayName(CXCursor cursor)} */
    public static void nclang_getCursorDisplayName(long cursor, long __result) {
        $.getCursorDisplayName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXString clang_getCursorDisplayName(CXCursor cursor)} */
    public static CXString clang_getCursorDisplayName(CXCursor cursor, CXString __result) {
        nclang_getCursorDisplayName(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_getCursorReferenced ] ---

    /** {@code CXCursor clang_getCursorReferenced(CXCursor cursor)} */
    public static void nclang_getCursorReferenced(long cursor, long __result) {
        $.getCursorReferenced((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXCursor clang_getCursorReferenced(CXCursor cursor)} */
    public static CXCursor clang_getCursorReferenced(CXCursor cursor, CXCursor __result) {
        nclang_getCursorReferenced(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_getCursorDefinition ] ---

    /** {@code CXCursor clang_getCursorDefinition(CXCursor cursor)} */
    public static void nclang_getCursorDefinition(long cursor, long __result) {
        $.getCursorDefinition((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXCursor clang_getCursorDefinition(CXCursor cursor)} */
    public static CXCursor clang_getCursorDefinition(CXCursor cursor, CXCursor __result) {
        nclang_getCursorDefinition(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_isCursorDefinition ] ---

    /** {@code unsigned clang_isCursorDefinition(CXCursor cursor)} */
    public static int nclang_isCursorDefinition(long cursor) {
        return $.isCursorDefinition(CXCursor.$.ofAddress(cursor)) ? 1 : 0;
    }

    /** {@code unsigned clang_isCursorDefinition(CXCursor cursor)} */
    public static @NativeType("unsigned") boolean clang_isCursorDefinition(CXCursor cursor) {
        return nclang_isCursorDefinition(cursor.address()) != 0;
    }

    // --- [ clang_getCanonicalCursor ] ---

    /** {@code CXCursor clang_getCanonicalCursor(CXCursor cursor)} */
    public static void nclang_getCanonicalCursor(long cursor, long __result) {
        $.getCanonicalCursor((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXCursor clang_getCanonicalCursor(CXCursor cursor)} */
    public static CXCursor clang_getCanonicalCursor(CXCursor cursor, CXCursor __result) {
        nclang_getCanonicalCursor(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getObjCSelectorIndex ] ---

    /** {@code int clang_Cursor_getObjCSelectorIndex(CXCursor cursor)} */
    public static int nclang_Cursor_getObjCSelectorIndex(long cursor) {
        return $.Cursor_getObjCSelectorIndex(CXCursor.$.ofAddress(cursor));
    }

    /** {@code int clang_Cursor_getObjCSelectorIndex(CXCursor cursor)} */
    public static int clang_Cursor_getObjCSelectorIndex(CXCursor cursor) {
        return nclang_Cursor_getObjCSelectorIndex(cursor.address());
    }

    // --- [ clang_Cursor_isDynamicCall ] ---

    /** {@code int clang_Cursor_isDynamicCall(CXCursor C)} */
    public static int nclang_Cursor_isDynamicCall(long C) {
        return $.Cursor_isDynamicCall(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code int clang_Cursor_isDynamicCall(CXCursor C)} */
    public static @NativeType("int") boolean clang_Cursor_isDynamicCall(CXCursor C) {
        return nclang_Cursor_isDynamicCall(C.address()) != 0;
    }

    // --- [ clang_Cursor_getReceiverType ] ---

    /** {@code CXType clang_Cursor_getReceiverType(CXCursor C)} */
    public static void nclang_Cursor_getReceiverType(long C, long __result) {
        $.Cursor_getReceiverType((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXType clang_Cursor_getReceiverType(CXCursor C)} */
    public static CXType clang_Cursor_getReceiverType(CXCursor C, CXType __result) {
        nclang_Cursor_getReceiverType(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getObjCPropertyAttributes ] ---

    /** {@code unsigned clang_Cursor_getObjCPropertyAttributes(CXCursor C, unsigned reserved)} */
    public static int nclang_Cursor_getObjCPropertyAttributes(long C, int reserved) {
        return $.Cursor_getObjCPropertyAttributes(CXCursor.$.ofAddress(C), reserved);
    }

    /** {@code unsigned clang_Cursor_getObjCPropertyAttributes(CXCursor C, unsigned reserved)} */
    public static @NativeType("unsigned") int clang_Cursor_getObjCPropertyAttributes(CXCursor C, @NativeType("unsigned") int reserved) {
        return nclang_Cursor_getObjCPropertyAttributes(C.address(), reserved);
    }

    // --- [ clang_Cursor_getObjCPropertyGetterName ] ---

    /** {@code CXString clang_Cursor_getObjCPropertyGetterName(CXCursor C)} */
    public static void nclang_Cursor_getObjCPropertyGetterName(long C, long __result) {
        $.Cursor_getObjCPropertyGetterName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXString clang_Cursor_getObjCPropertyGetterName(CXCursor C)} */
    public static CXString clang_Cursor_getObjCPropertyGetterName(CXCursor C, CXString __result) {
        nclang_Cursor_getObjCPropertyGetterName(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getObjCPropertySetterName ] ---

    /** {@code CXString clang_Cursor_getObjCPropertySetterName(CXCursor C)} */
    public static void nclang_Cursor_getObjCPropertySetterName(long C, long __result) {
        $.Cursor_getObjCPropertySetterName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXString clang_Cursor_getObjCPropertySetterName(CXCursor C)} */
    public static CXString clang_Cursor_getObjCPropertySetterName(CXCursor C, CXString __result) {
        nclang_Cursor_getObjCPropertySetterName(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getObjCDeclQualifiers ] ---

    /** {@code unsigned clang_Cursor_getObjCDeclQualifiers(CXCursor C)} */
    public static int nclang_Cursor_getObjCDeclQualifiers(long C) {
        return $.Cursor_getObjCDeclQualifiers(CXCursor.$.ofAddress(C));
    }

    /** {@code unsigned clang_Cursor_getObjCDeclQualifiers(CXCursor C)} */
    public static @NativeType("unsigned") int clang_Cursor_getObjCDeclQualifiers(CXCursor C) {
        return nclang_Cursor_getObjCDeclQualifiers(C.address());
    }

    // --- [ clang_Cursor_isObjCOptional ] ---

    /** {@code unsigned clang_Cursor_isObjCOptional(CXCursor C)} */
    public static int nclang_Cursor_isObjCOptional(long C) {
        return $.Cursor_isObjCOptional(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isObjCOptional(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isObjCOptional(CXCursor C) {
        return nclang_Cursor_isObjCOptional(C.address()) != 0;
    }

    // --- [ clang_Cursor_isVariadic ] ---

    /** {@code unsigned clang_Cursor_isVariadic(CXCursor C)} */
    public static int nclang_Cursor_isVariadic(long C) {
        return $.Cursor_isVariadic(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isVariadic(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isVariadic(CXCursor C) {
        return nclang_Cursor_isVariadic(C.address()) != 0;
    }

    // --- [ clang_Cursor_isExternalSymbol ] ---

    /** {@code unsigned clang_Cursor_isExternalSymbol(CXCursor C, CXString * language, CXString * definedIn, unsigned * isGenerated)} */
    public static int nclang_Cursor_isExternalSymbol(long C, long language, long definedIn, long isGenerated) {
        return $.Cursor_isExternalSymbol(CXCursor.$.ofAddress(C), language, definedIn, isGenerated) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isExternalSymbol(CXCursor C, CXString * language, CXString * definedIn, unsigned * isGenerated)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isExternalSymbol(CXCursor C, @NativeType("CXString *") CXString.@Nullable Buffer language, @NativeType("CXString *") CXString.@Nullable Buffer definedIn, @Nullable @NativeType("unsigned *") IntBuffer isGenerated) {
        if (CHECKS) {
            checkSafe(language, 1);
            checkSafe(definedIn, 1);
            checkSafe(isGenerated, 1);
        }
        return nclang_Cursor_isExternalSymbol(C.address(), memAddressSafe(language), memAddressSafe(definedIn), memAddressSafe(isGenerated)) != 0;
    }

    // --- [ clang_Cursor_getCommentRange ] ---

    /** {@code CXSourceRange clang_Cursor_getCommentRange(CXCursor C)} */
    public static void nclang_Cursor_getCommentRange(long C, long __result) {
        $.Cursor_getCommentRange((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXSourceRange clang_Cursor_getCommentRange(CXCursor C)} */
    public static CXSourceRange clang_Cursor_getCommentRange(CXCursor C, CXSourceRange __result) {
        nclang_Cursor_getCommentRange(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getRawCommentText ] ---

    /** {@code CXString clang_Cursor_getRawCommentText(CXCursor C)} */
    public static void nclang_Cursor_getRawCommentText(long C, long __result) {
        $.Cursor_getRawCommentText((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXString clang_Cursor_getRawCommentText(CXCursor C)} */
    public static CXString clang_Cursor_getRawCommentText(CXCursor C, CXString __result) {
        nclang_Cursor_getRawCommentText(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getBriefCommentText ] ---

    /** {@code CXString clang_Cursor_getBriefCommentText(CXCursor C)} */
    public static void nclang_Cursor_getBriefCommentText(long C, long __result) {
        $.Cursor_getBriefCommentText((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXString clang_Cursor_getBriefCommentText(CXCursor C)} */
    public static CXString clang_Cursor_getBriefCommentText(CXCursor C, CXString __result) {
        nclang_Cursor_getBriefCommentText(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getMangling ] ---

    /** {@code CXString clang_Cursor_getMangling(CXCursor cursor)} */
    public static void nclang_Cursor_getMangling(long cursor, long __result) {
        $.Cursor_getMangling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXString clang_Cursor_getMangling(CXCursor cursor)} */
    public static CXString clang_Cursor_getMangling(CXCursor cursor, CXString __result) {
        nclang_Cursor_getMangling(cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_getCXXManglings ] ---

    /** {@code CXStringSet * clang_Cursor_getCXXManglings(CXCursor cursor)} */
    public static long nclang_Cursor_getCXXManglings(long cursor) {
        return $.Cursor_getCXXManglings(CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXStringSet * clang_Cursor_getCXXManglings(CXCursor cursor)} */
    public static @Nullable @NativeType("CXStringSet *") CXStringSet clang_Cursor_getCXXManglings(CXCursor cursor) {
        var __result = nclang_Cursor_getCXXManglings(cursor.address());
        return CXStringSet.createSafe(__result);
    }

    // --- [ clang_Cursor_getObjCManglings ] ---

    /** {@code CXStringSet * clang_Cursor_getObjCManglings(CXCursor cursor)} */
    public static long nclang_Cursor_getObjCManglings(long cursor) {
        return $.Cursor_getObjCManglings(CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXStringSet * clang_Cursor_getObjCManglings(CXCursor cursor)} */
    public static @Nullable @NativeType("CXStringSet *") CXStringSet clang_Cursor_getObjCManglings(CXCursor cursor) {
        var __result = nclang_Cursor_getObjCManglings(cursor.address());
        return CXStringSet.createSafe(__result);
    }

    // --- [ clang_Cursor_getGCCAssemblyTemplate ] ---

    /** {@code CXString clang_Cursor_getGCCAssemblyTemplate(CXCursor Cursor)} */
    public static void nclang_Cursor_getGCCAssemblyTemplate(long Cursor, long __result) {
        $.Cursor_getGCCAssemblyTemplate((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(Cursor));
    }

    /** {@code CXString clang_Cursor_getGCCAssemblyTemplate(CXCursor Cursor)} */
    public static CXString clang_Cursor_getGCCAssemblyTemplate(CXCursor Cursor, CXString __result) {
        nclang_Cursor_getGCCAssemblyTemplate(Cursor.address(), __result.address());
        return __result;
    }

    // --- [ clang_Cursor_isGCCAssemblyHasGoto ] ---

    /** {@code unsigned clang_Cursor_isGCCAssemblyHasGoto(CXCursor Cursor)} */
    public static int nclang_Cursor_isGCCAssemblyHasGoto(long Cursor) {
        return $.Cursor_isGCCAssemblyHasGoto(CXCursor.$.ofAddress(Cursor)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isGCCAssemblyHasGoto(CXCursor Cursor)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isGCCAssemblyHasGoto(CXCursor Cursor) {
        return nclang_Cursor_isGCCAssemblyHasGoto(Cursor.address()) != 0;
    }

    // --- [ clang_Cursor_getGCCAssemblyNumOutputs ] ---

    /** {@code unsigned clang_Cursor_getGCCAssemblyNumOutputs(CXCursor Cursor)} */
    public static int nclang_Cursor_getGCCAssemblyNumOutputs(long Cursor) {
        return $.Cursor_getGCCAssemblyNumOutputs(CXCursor.$.ofAddress(Cursor));
    }

    /** {@code unsigned clang_Cursor_getGCCAssemblyNumOutputs(CXCursor Cursor)} */
    public static @NativeType("unsigned") int clang_Cursor_getGCCAssemblyNumOutputs(CXCursor Cursor) {
        return nclang_Cursor_getGCCAssemblyNumOutputs(Cursor.address());
    }

    // --- [ clang_Cursor_getGCCAssemblyNumInputs ] ---

    /** {@code unsigned clang_Cursor_getGCCAssemblyNumInputs(CXCursor Cursor)} */
    public static int nclang_Cursor_getGCCAssemblyNumInputs(long Cursor) {
        return $.Cursor_getGCCAssemblyNumInputs(CXCursor.$.ofAddress(Cursor));
    }

    /** {@code unsigned clang_Cursor_getGCCAssemblyNumInputs(CXCursor Cursor)} */
    public static @NativeType("unsigned") int clang_Cursor_getGCCAssemblyNumInputs(CXCursor Cursor) {
        return nclang_Cursor_getGCCAssemblyNumInputs(Cursor.address());
    }

    // --- [ clang_Cursor_getGCCAssemblyInput ] ---

    /** {@code unsigned clang_Cursor_getGCCAssemblyInput(CXCursor Cursor, unsigned Index, CXString * Constraint, CXCursor * Expr)} */
    public static int nclang_Cursor_getGCCAssemblyInput(long Cursor, int Index, long Constraint, long Expr) {
        return $.Cursor_getGCCAssemblyInput(CXCursor.$.ofAddress(Cursor), Index, Constraint, Expr) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_getGCCAssemblyInput(CXCursor Cursor, unsigned Index, CXString * Constraint, CXCursor * Expr)} */
    public static @NativeType("unsigned") boolean clang_Cursor_getGCCAssemblyInput(CXCursor Cursor, @NativeType("unsigned") int Index, @Nullable @NativeType("CXString *") CXString Constraint, @Nullable @NativeType("CXCursor *") CXCursor Expr) {
        return nclang_Cursor_getGCCAssemblyInput(Cursor.address(), Index, memAddressSafe(Constraint), memAddressSafe(Expr)) != 0;
    }

    // --- [ clang_Cursor_getGCCAssemblyOutput ] ---

    /** {@code unsigned clang_Cursor_getGCCAssemblyOutput(CXCursor Cursor, unsigned Index, CXString * Constraint, CXCursor * Expr)} */
    public static int nclang_Cursor_getGCCAssemblyOutput(long Cursor, int Index, long Constraint, long Expr) {
        return $.Cursor_getGCCAssemblyOutput(CXCursor.$.ofAddress(Cursor), Index, Constraint, Expr) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_getGCCAssemblyOutput(CXCursor Cursor, unsigned Index, CXString * Constraint, CXCursor * Expr)} */
    public static @NativeType("unsigned") boolean clang_Cursor_getGCCAssemblyOutput(CXCursor Cursor, @NativeType("unsigned") int Index, @Nullable @NativeType("CXString *") CXString Constraint, @Nullable @NativeType("CXCursor *") CXCursor Expr) {
        return nclang_Cursor_getGCCAssemblyOutput(Cursor.address(), Index, memAddressSafe(Constraint), memAddressSafe(Expr)) != 0;
    }

    // --- [ clang_Cursor_getGCCAssemblyNumClobbers ] ---

    /** {@code unsigned clang_Cursor_getGCCAssemblyNumClobbers(CXCursor Cursor)} */
    public static int nclang_Cursor_getGCCAssemblyNumClobbers(long Cursor) {
        return $.Cursor_getGCCAssemblyNumClobbers(CXCursor.$.ofAddress(Cursor));
    }

    /** {@code unsigned clang_Cursor_getGCCAssemblyNumClobbers(CXCursor Cursor)} */
    public static @NativeType("unsigned") int clang_Cursor_getGCCAssemblyNumClobbers(CXCursor Cursor) {
        return nclang_Cursor_getGCCAssemblyNumClobbers(Cursor.address());
    }

    // --- [ clang_Cursor_getGCCAssemblyClobber ] ---

    /** {@code CXString clang_Cursor_getGCCAssemblyClobber(CXCursor Cursor, unsigned Index)} */
    public static void nclang_Cursor_getGCCAssemblyClobber(long Cursor, int Index, long __result) {
        $.Cursor_getGCCAssemblyClobber((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(Cursor), Index);
    }

    /** {@code CXString clang_Cursor_getGCCAssemblyClobber(CXCursor Cursor, unsigned Index)} */
    public static CXString clang_Cursor_getGCCAssemblyClobber(CXCursor Cursor, @NativeType("unsigned") int Index, CXString __result) {
        nclang_Cursor_getGCCAssemblyClobber(Cursor.address(), Index, __result.address());
        return __result;
    }

    // --- [ clang_Cursor_isGCCAssemblyVolatile ] ---

    /** {@code unsigned clang_Cursor_isGCCAssemblyVolatile(CXCursor Cursor)} */
    public static int nclang_Cursor_isGCCAssemblyVolatile(long Cursor) {
        return $.Cursor_isGCCAssemblyVolatile(CXCursor.$.ofAddress(Cursor)) ? 1 : 0;
    }

    /** {@code unsigned clang_Cursor_isGCCAssemblyVolatile(CXCursor Cursor)} */
    public static @NativeType("unsigned") boolean clang_Cursor_isGCCAssemblyVolatile(CXCursor Cursor) {
        return nclang_Cursor_isGCCAssemblyVolatile(Cursor.address()) != 0;
    }

    // --- [ clang_Cursor_getModule ] ---

    /** {@code CXModule clang_Cursor_getModule(CXCursor C)} */
    public static long nclang_Cursor_getModule(long C) {
        return $.Cursor_getModule(CXCursor.$.ofAddress(C));
    }

    /** {@code CXModule clang_Cursor_getModule(CXCursor C)} */
    public static @NativeType("CXModule") long clang_Cursor_getModule(CXCursor C) {
        return nclang_Cursor_getModule(C.address());
    }

    // --- [ clang_getModuleForFile ] ---

    /** {@code CXModule clang_getModuleForFile(CXTranslationUnit TU, CXFile file)} */
    public static @NativeType("CXModule") long clang_getModuleForFile(@NativeType("CXTranslationUnit") long TU, @NativeType("CXFile") long file) {
        return $.getModuleForFile(TU, file);
    }

    // --- [ clang_Module_getASTFile ] ---

    /** {@code CXFile clang_Module_getASTFile(CXModule Module)} */
    public static @NativeType("CXFile") long clang_Module_getASTFile(@NativeType("CXModule") long Module) {
        return $.Module_getASTFile(Module);
    }

    // --- [ clang_Module_getParent ] ---

    /** {@code CXModule clang_Module_getParent(CXModule Module)} */
    public static @NativeType("CXModule") long clang_Module_getParent(@NativeType("CXModule") long Module) {
        return $.Module_getParent(Module);
    }

    // --- [ clang_Module_getName ] ---

    /** {@code CXString clang_Module_getName(CXModule Module)} */
    public static void nclang_Module_getName(long Module, long __result) {
        $.Module_getName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Module);
    }

    /** {@code CXString clang_Module_getName(CXModule Module)} */
    public static CXString clang_Module_getName(@NativeType("CXModule") long Module, CXString __result) {
        nclang_Module_getName(Module, __result.address());
        return __result;
    }

    // --- [ clang_Module_getFullName ] ---

    /** {@code CXString clang_Module_getFullName(CXModule Module)} */
    public static void nclang_Module_getFullName(long Module, long __result) {
        $.Module_getFullName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Module);
    }

    /** {@code CXString clang_Module_getFullName(CXModule Module)} */
    public static CXString clang_Module_getFullName(@NativeType("CXModule") long Module, CXString __result) {
        nclang_Module_getFullName(Module, __result.address());
        return __result;
    }

    // --- [ clang_Module_isSystem ] ---

    /** {@code int clang_Module_isSystem(CXModule Module)} */
    public static @NativeType("int") boolean clang_Module_isSystem(@NativeType("CXModule") long Module) {
        return $.Module_isSystem(Module);
    }

    // --- [ clang_Module_getNumTopLevelHeaders ] ---

    /** {@code unsigned clang_Module_getNumTopLevelHeaders(CXTranslationUnit TU, CXModule Module)} */
    public static @NativeType("unsigned") int clang_Module_getNumTopLevelHeaders(@NativeType("CXTranslationUnit") long TU, @NativeType("CXModule") long Module) {
        return $.Module_getNumTopLevelHeaders(TU, Module);
    }

    // --- [ clang_Module_getTopLevelHeader ] ---

    /** {@code CXFile clang_Module_getTopLevelHeader(CXTranslationUnit TU, CXModule Module, unsigned Index)} */
    public static @NativeType("CXFile") long clang_Module_getTopLevelHeader(@NativeType("CXTranslationUnit") long TU, @NativeType("CXModule") long Module, @NativeType("unsigned") int Index) {
        return $.Module_getTopLevelHeader(TU, Module, Index);
    }

    // --- [ clang_CXXConstructor_isConvertingConstructor ] ---

    /** {@code unsigned clang_CXXConstructor_isConvertingConstructor(CXCursor C)} */
    public static int nclang_CXXConstructor_isConvertingConstructor(long C) {
        return $.CXXConstructor_isConvertingConstructor(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXConstructor_isConvertingConstructor(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXConstructor_isConvertingConstructor(CXCursor C) {
        return nclang_CXXConstructor_isConvertingConstructor(C.address()) != 0;
    }

    // --- [ clang_CXXConstructor_isCopyConstructor ] ---

    /** {@code unsigned clang_CXXConstructor_isCopyConstructor(CXCursor C)} */
    public static int nclang_CXXConstructor_isCopyConstructor(long C) {
        return $.CXXConstructor_isCopyConstructor(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXConstructor_isCopyConstructor(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXConstructor_isCopyConstructor(CXCursor C) {
        return nclang_CXXConstructor_isCopyConstructor(C.address()) != 0;
    }

    // --- [ clang_CXXConstructor_isDefaultConstructor ] ---

    /** {@code unsigned clang_CXXConstructor_isDefaultConstructor(CXCursor C)} */
    public static int nclang_CXXConstructor_isDefaultConstructor(long C) {
        return $.CXXConstructor_isDefaultConstructor(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXConstructor_isDefaultConstructor(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXConstructor_isDefaultConstructor(CXCursor C) {
        return nclang_CXXConstructor_isDefaultConstructor(C.address()) != 0;
    }

    // --- [ clang_CXXConstructor_isMoveConstructor ] ---

    /** {@code unsigned clang_CXXConstructor_isMoveConstructor(CXCursor C)} */
    public static int nclang_CXXConstructor_isMoveConstructor(long C) {
        return $.CXXConstructor_isMoveConstructor(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXConstructor_isMoveConstructor(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXConstructor_isMoveConstructor(CXCursor C) {
        return nclang_CXXConstructor_isMoveConstructor(C.address()) != 0;
    }

    // --- [ clang_CXXField_isMutable ] ---

    /** {@code unsigned clang_CXXField_isMutable(CXCursor C)} */
    public static int nclang_CXXField_isMutable(long C) {
        return $.CXXField_isMutable(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXField_isMutable(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXField_isMutable(CXCursor C) {
        return nclang_CXXField_isMutable(C.address()) != 0;
    }

    // --- [ clang_CXXMethod_isDefaulted ] ---

    /** {@code unsigned clang_CXXMethod_isDefaulted(CXCursor C)} */
    public static int nclang_CXXMethod_isDefaulted(long C) {
        return $.CXXMethod_isDefaulted(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXMethod_isDefaulted(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXMethod_isDefaulted(CXCursor C) {
        return nclang_CXXMethod_isDefaulted(C.address()) != 0;
    }

    // --- [ clang_CXXMethod_isDeleted ] ---

    /** {@code unsigned clang_CXXMethod_isDeleted(CXCursor C)} */
    public static int nclang_CXXMethod_isDeleted(long C) {
        return $.CXXMethod_isDeleted(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXMethod_isDeleted(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXMethod_isDeleted(CXCursor C) {
        return nclang_CXXMethod_isDeleted(C.address()) != 0;
    }

    // --- [ clang_CXXMethod_isPureVirtual ] ---

    /** {@code unsigned clang_CXXMethod_isPureVirtual(CXCursor C)} */
    public static int nclang_CXXMethod_isPureVirtual(long C) {
        return $.CXXMethod_isPureVirtual(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXMethod_isPureVirtual(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXMethod_isPureVirtual(CXCursor C) {
        return nclang_CXXMethod_isPureVirtual(C.address()) != 0;
    }

    // --- [ clang_CXXMethod_isStatic ] ---

    /** {@code unsigned clang_CXXMethod_isStatic(CXCursor C)} */
    public static int nclang_CXXMethod_isStatic(long C) {
        return $.CXXMethod_isStatic(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXMethod_isStatic(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXMethod_isStatic(CXCursor C) {
        return nclang_CXXMethod_isStatic(C.address()) != 0;
    }

    // --- [ clang_CXXMethod_isVirtual ] ---

    /** {@code unsigned clang_CXXMethod_isVirtual(CXCursor C)} */
    public static int nclang_CXXMethod_isVirtual(long C) {
        return $.CXXMethod_isVirtual(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXMethod_isVirtual(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXMethod_isVirtual(CXCursor C) {
        return nclang_CXXMethod_isVirtual(C.address()) != 0;
    }

    // --- [ clang_CXXMethod_isCopyAssignmentOperator ] ---

    /** {@code unsigned clang_CXXMethod_isCopyAssignmentOperator(CXCursor C)} */
    public static int nclang_CXXMethod_isCopyAssignmentOperator(long C) {
        return $.CXXMethod_isCopyAssignmentOperator(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXMethod_isCopyAssignmentOperator(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXMethod_isCopyAssignmentOperator(CXCursor C) {
        return nclang_CXXMethod_isCopyAssignmentOperator(C.address()) != 0;
    }

    // --- [ clang_CXXMethod_isMoveAssignmentOperator ] ---

    /** {@code unsigned clang_CXXMethod_isMoveAssignmentOperator(CXCursor C)} */
    public static int nclang_CXXMethod_isMoveAssignmentOperator(long C) {
        return $.CXXMethod_isMoveAssignmentOperator(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXMethod_isMoveAssignmentOperator(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXMethod_isMoveAssignmentOperator(CXCursor C) {
        return nclang_CXXMethod_isMoveAssignmentOperator(C.address()) != 0;
    }

    // --- [ clang_CXXMethod_isExplicit ] ---

    /** {@code unsigned clang_CXXMethod_isExplicit(CXCursor C)} */
    public static int nclang_CXXMethod_isExplicit(long C) {
        return $.CXXMethod_isExplicit(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXMethod_isExplicit(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXMethod_isExplicit(CXCursor C) {
        return nclang_CXXMethod_isExplicit(C.address()) != 0;
    }

    // --- [ clang_CXXRecord_isAbstract ] ---

    /** {@code unsigned clang_CXXRecord_isAbstract(CXCursor C)} */
    public static int nclang_CXXRecord_isAbstract(long C) {
        return $.CXXRecord_isAbstract(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXRecord_isAbstract(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXRecord_isAbstract(CXCursor C) {
        return nclang_CXXRecord_isAbstract(C.address()) != 0;
    }

    // --- [ clang_EnumDecl_isScoped ] ---

    /** {@code unsigned clang_EnumDecl_isScoped(CXCursor C)} */
    public static int nclang_EnumDecl_isScoped(long C) {
        return $.EnumDecl_isScoped(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_EnumDecl_isScoped(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_EnumDecl_isScoped(CXCursor C) {
        return nclang_EnumDecl_isScoped(C.address()) != 0;
    }

    // --- [ clang_CXXMethod_isConst ] ---

    /** {@code unsigned clang_CXXMethod_isConst(CXCursor C)} */
    public static int nclang_CXXMethod_isConst(long C) {
        return $.CXXMethod_isConst(CXCursor.$.ofAddress(C)) ? 1 : 0;
    }

    /** {@code unsigned clang_CXXMethod_isConst(CXCursor C)} */
    public static @NativeType("unsigned") boolean clang_CXXMethod_isConst(CXCursor C) {
        return nclang_CXXMethod_isConst(C.address()) != 0;
    }

    // --- [ clang_getTemplateCursorKind ] ---

    /** {@code enum CXCursorKind clang_getTemplateCursorKind(CXCursor C)} */
    public static int nclang_getTemplateCursorKind(long C) {
        return $.getTemplateCursorKind(CXCursor.$.ofAddress(C));
    }

    /** {@code enum CXCursorKind clang_getTemplateCursorKind(CXCursor C)} */
    public static @NativeType("enum CXCursorKind") int clang_getTemplateCursorKind(CXCursor C) {
        return nclang_getTemplateCursorKind(C.address());
    }

    // --- [ clang_getSpecializedCursorTemplate ] ---

    /** {@code CXCursor clang_getSpecializedCursorTemplate(CXCursor C)} */
    public static void nclang_getSpecializedCursorTemplate(long C, long __result) {
        $.getSpecializedCursorTemplate((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXCursor clang_getSpecializedCursorTemplate(CXCursor C)} */
    public static CXCursor clang_getSpecializedCursorTemplate(CXCursor C, CXCursor __result) {
        nclang_getSpecializedCursorTemplate(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_getCursorReferenceNameRange ] ---

    /** {@code CXSourceRange clang_getCursorReferenceNameRange(CXCursor C, unsigned NameFlags, unsigned PieceIndex)} */
    public static void nclang_getCursorReferenceNameRange(long C, int NameFlags, int PieceIndex, long __result) {
        $.getCursorReferenceNameRange((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C), NameFlags, PieceIndex);
    }

    /** {@code CXSourceRange clang_getCursorReferenceNameRange(CXCursor C, unsigned NameFlags, unsigned PieceIndex)} */
    public static CXSourceRange clang_getCursorReferenceNameRange(CXCursor C, @NativeType("unsigned") int NameFlags, @NativeType("unsigned") int PieceIndex, CXSourceRange __result) {
        nclang_getCursorReferenceNameRange(C.address(), NameFlags, PieceIndex, __result.address());
        return __result;
    }

    // --- [ clang_getToken ] ---

    /** {@code CXToken * clang_getToken(CXTranslationUnit TU, CXSourceLocation Location)} */
    public static long nclang_getToken(long TU, long Location) {
        return $.getToken(TU, CXSourceLocation.$.ofAddress(Location));
    }

    /** {@code CXToken * clang_getToken(CXTranslationUnit TU, CXSourceLocation Location)} */
    public static @Nullable @NativeType("CXToken *") CXToken clang_getToken(@NativeType("CXTranslationUnit") long TU, CXSourceLocation Location) {
        var __result = nclang_getToken(TU, Location.address());
        return CXToken.createSafe(__result);
    }

    // --- [ clang_getTokenKind ] ---

    /** {@code CXTokenKind clang_getTokenKind(CXToken token)} */
    public static int nclang_getTokenKind(long token) {
        return $.getTokenKind(CXToken.$.ofAddress(token));
    }

    /** {@code CXTokenKind clang_getTokenKind(CXToken token)} */
    public static @NativeType("CXTokenKind") int clang_getTokenKind(CXToken token) {
        return nclang_getTokenKind(token.address());
    }

    // --- [ clang_getTokenSpelling ] ---

    /** {@code CXString clang_getTokenSpelling(CXTranslationUnit TU, CXToken token)} */
    public static void nclang_getTokenSpelling(long TU, long token, long __result) {
        $.getTokenSpelling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), TU, CXToken.$.ofAddress(token));
    }

    /** {@code CXString clang_getTokenSpelling(CXTranslationUnit TU, CXToken token)} */
    public static CXString clang_getTokenSpelling(@NativeType("CXTranslationUnit") long TU, CXToken token, CXString __result) {
        nclang_getTokenSpelling(TU, token.address(), __result.address());
        return __result;
    }

    // --- [ clang_getTokenLocation ] ---

    /** {@code CXSourceLocation clang_getTokenLocation(CXTranslationUnit TU, CXToken token)} */
    public static void nclang_getTokenLocation(long TU, long token, long __result) {
        $.getTokenLocation((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), TU, CXToken.$.ofAddress(token));
    }

    /** {@code CXSourceLocation clang_getTokenLocation(CXTranslationUnit TU, CXToken token)} */
    public static CXSourceLocation clang_getTokenLocation(@NativeType("CXTranslationUnit") long TU, CXToken token, CXSourceLocation __result) {
        nclang_getTokenLocation(TU, token.address(), __result.address());
        return __result;
    }

    // --- [ clang_getTokenExtent ] ---

    /** {@code CXSourceRange clang_getTokenExtent(CXTranslationUnit TU, CXToken token)} */
    public static void nclang_getTokenExtent(long TU, long token, long __result) {
        $.getTokenExtent((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), TU, CXToken.$.ofAddress(token));
    }

    /** {@code CXSourceRange clang_getTokenExtent(CXTranslationUnit TU, CXToken token)} */
    public static CXSourceRange clang_getTokenExtent(@NativeType("CXTranslationUnit") long TU, CXToken token, CXSourceRange __result) {
        nclang_getTokenExtent(TU, token.address(), __result.address());
        return __result;
    }

    // --- [ clang_tokenize ] ---

    /** {@code void clang_tokenize(CXTranslationUnit TU, CXSourceRange Range, CXToken ** Tokens, unsigned * NumTokens)} */
    public static void nclang_tokenize(long TU, long Range, long Tokens, long NumTokens) {
        $.tokenize(TU, CXSourceRange.$.ofAddress(Range), Tokens, NumTokens);
    }

    /** {@code void clang_tokenize(CXTranslationUnit TU, CXSourceRange Range, CXToken ** Tokens, unsigned * NumTokens)} */
    public static void clang_tokenize(@NativeType("CXTranslationUnit") long TU, CXSourceRange Range, @NativeType("CXToken **") PointerBuffer Tokens, @NativeType("unsigned *") IntBuffer NumTokens) {
        if (CHECKS) {
            check(Tokens, 1);
            check(NumTokens, 1);
        }
        nclang_tokenize(TU, Range.address(), memAddress(Tokens), memAddress(NumTokens));
    }

    // --- [ clang_annotateTokens ] ---

    /** {@code void clang_annotateTokens(CXTranslationUnit TU, CXToken * Tokens, unsigned NumTokens, CXCursor * Cursors)} */
    public static void clang_annotateTokens(@NativeType("CXTranslationUnit") long TU, @NativeType("CXToken *") CXToken.Buffer Tokens, @NativeType("CXCursor *") CXCursor.Buffer Cursors) {
        if (CHECKS) {
            check(Cursors, Tokens.remaining());
        }
        $.annotateTokens(TU, Tokens.address(), Tokens.remaining(), Cursors.address());
    }

    // --- [ clang_disposeTokens ] ---

    /** {@code void clang_disposeTokens(CXTranslationUnit TU, CXToken * Tokens, unsigned NumTokens)} */
    public static void clang_disposeTokens(@NativeType("CXTranslationUnit") long TU, @NativeType("CXToken *") CXToken.Buffer Tokens) {
        $.disposeTokens(TU, Tokens.address(), Tokens.remaining());
    }

    // --- [ clang_getCursorKindSpelling ] ---

    /** {@code CXString clang_getCursorKindSpelling(enum CXCursorKind Kind)} */
    public static void nclang_getCursorKindSpelling(int Kind, long __result) {
        $.getCursorKindSpelling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Kind);
    }

    /** {@code CXString clang_getCursorKindSpelling(enum CXCursorKind Kind)} */
    public static CXString clang_getCursorKindSpelling(@NativeType("enum CXCursorKind") int Kind, CXString __result) {
        nclang_getCursorKindSpelling(Kind, __result.address());
        return __result;
    }

    // --- [ clang_getDefinitionSpellingAndExtent ] ---

    /** {@code void clang_getDefinitionSpellingAndExtent(CXCursor cursor, char const ** startBuf, char const ** endBuf, unsigned * startLine, unsigned * startColumn, unsigned * endLine, unsigned * endColumn)} */
    public static void nclang_getDefinitionSpellingAndExtent(long cursor, long startBuf, long endBuf, long startLine, long startColumn, long endLine, long endColumn) {
        $.getDefinitionSpellingAndExtent(CXCursor.$.ofAddress(cursor), startBuf, endBuf, startLine, startColumn, endLine, endColumn);
    }

    /** {@code void clang_getDefinitionSpellingAndExtent(CXCursor cursor, char const ** startBuf, char const ** endBuf, unsigned * startLine, unsigned * startColumn, unsigned * endLine, unsigned * endColumn)} */
    public static void clang_getDefinitionSpellingAndExtent(CXCursor cursor, @Nullable @NativeType("char const **") PointerBuffer startBuf, @Nullable @NativeType("char const **") PointerBuffer endBuf, @Nullable @NativeType("unsigned *") IntBuffer startLine, @Nullable @NativeType("unsigned *") IntBuffer startColumn, @Nullable @NativeType("unsigned *") IntBuffer endLine, @Nullable @NativeType("unsigned *") IntBuffer endColumn) {
        if (CHECKS) {
            checkSafe(startBuf, 1);
            checkSafe(endBuf, 1);
            checkSafe(startLine, 1);
            checkSafe(startColumn, 1);
            checkSafe(endLine, 1);
            checkSafe(endColumn, 1);
        }
        nclang_getDefinitionSpellingAndExtent(cursor.address(), memAddressSafe(startBuf), memAddressSafe(endBuf), memAddressSafe(startLine), memAddressSafe(startColumn), memAddressSafe(endLine), memAddressSafe(endColumn));
    }

    // --- [ clang_enableStackTraces ] ---

    /** {@code void clang_enableStackTraces(void)} */
    public static void clang_enableStackTraces() {
        $.enableStackTraces();
    }

    // --- [ clang_executeOnThread ] ---

    /** {@code void clang_executeOnThread(void (*) (void *) fn, void * user_data, unsigned stack_size)} */
    public static void clang_executeOnThread(@NativeType("void (*) (void *)") CXExecuteOnThread fn, @NativeType("void *") long user_data, @NativeType("unsigned") int stack_size) {
        $.executeOnThread(fn.address(), user_data, stack_size);
    }

    // --- [ clang_getCompletionChunkKind ] ---

    /** {@code enum CXCompletionChunkKind clang_getCompletionChunkKind(CXCompletionString completion_string, unsigned chunk_number)} */
    public static @NativeType("enum CXCompletionChunkKind") int clang_getCompletionChunkKind(@NativeType("CXCompletionString") long completion_string, @NativeType("unsigned") int chunk_number) {
        return $.getCompletionChunkKind(completion_string, chunk_number);
    }

    // --- [ clang_getCompletionChunkText ] ---

    /** {@code CXString clang_getCompletionChunkText(CXCompletionString completion_string, unsigned chunk_number)} */
    public static void nclang_getCompletionChunkText(long completion_string, int chunk_number, long __result) {
        $.getCompletionChunkText((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), completion_string, chunk_number);
    }

    /** {@code CXString clang_getCompletionChunkText(CXCompletionString completion_string, unsigned chunk_number)} */
    public static CXString clang_getCompletionChunkText(@NativeType("CXCompletionString") long completion_string, @NativeType("unsigned") int chunk_number, CXString __result) {
        nclang_getCompletionChunkText(completion_string, chunk_number, __result.address());
        return __result;
    }

    // --- [ clang_getCompletionChunkCompletionString ] ---

    /** {@code CXCompletionString clang_getCompletionChunkCompletionString(CXCompletionString completion_string, unsigned chunk_number)} */
    public static @NativeType("CXCompletionString") long clang_getCompletionChunkCompletionString(@NativeType("CXCompletionString") long completion_string, @NativeType("unsigned") int chunk_number) {
        return $.getCompletionChunkCompletionString(completion_string, chunk_number);
    }

    // --- [ clang_getNumCompletionChunks ] ---

    /** {@code unsigned clang_getNumCompletionChunks(CXCompletionString completion_string)} */
    public static @NativeType("unsigned") int clang_getNumCompletionChunks(@NativeType("CXCompletionString") long completion_string) {
        return $.getNumCompletionChunks(completion_string);
    }

    // --- [ clang_getCompletionPriority ] ---

    /** {@code unsigned clang_getCompletionPriority(CXCompletionString completion_string)} */
    public static @NativeType("unsigned") int clang_getCompletionPriority(@NativeType("CXCompletionString") long completion_string) {
        return $.getCompletionPriority(completion_string);
    }

    // --- [ clang_getCompletionAvailability ] ---

    /** {@code enum CXAvailabilityKind clang_getCompletionAvailability(CXCompletionString completion_string)} */
    public static @NativeType("enum CXAvailabilityKind") int clang_getCompletionAvailability(@NativeType("CXCompletionString") long completion_string) {
        return $.getCompletionAvailability(completion_string);
    }

    // --- [ clang_getCompletionNumAnnotations ] ---

    /** {@code unsigned clang_getCompletionNumAnnotations(CXCompletionString completion_string)} */
    public static @NativeType("unsigned") int clang_getCompletionNumAnnotations(@NativeType("CXCompletionString") long completion_string) {
        return $.getCompletionNumAnnotations(completion_string);
    }

    // --- [ clang_getCompletionAnnotation ] ---

    /** {@code CXString clang_getCompletionAnnotation(CXCompletionString completion_string, unsigned annotation_number)} */
    public static void nclang_getCompletionAnnotation(long completion_string, int annotation_number, long __result) {
        $.getCompletionAnnotation((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), completion_string, annotation_number);
    }

    /** {@code CXString clang_getCompletionAnnotation(CXCompletionString completion_string, unsigned annotation_number)} */
    public static CXString clang_getCompletionAnnotation(@NativeType("CXCompletionString") long completion_string, @NativeType("unsigned") int annotation_number, CXString __result) {
        nclang_getCompletionAnnotation(completion_string, annotation_number, __result.address());
        return __result;
    }

    // --- [ clang_getCompletionParent ] ---

    /** {@code CXString clang_getCompletionParent(CXCompletionString completion_string, enum CXCursorKind * kind)} */
    public static void nclang_getCompletionParent(long completion_string, long kind, long __result) {
        $.getCompletionParent((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), completion_string, kind);
    }

    /** {@code CXString clang_getCompletionParent(CXCompletionString completion_string, enum CXCursorKind * kind)} */
    public static CXString clang_getCompletionParent(@NativeType("CXCompletionString") long completion_string, @Nullable @NativeType("enum CXCursorKind *") IntBuffer kind, CXString __result) {
        if (CHECKS) {
            checkSafe(kind, 1);
        }
        nclang_getCompletionParent(completion_string, memAddressSafe(kind), __result.address());
        return __result;
    }

    // --- [ clang_getCompletionBriefComment ] ---

    /** {@code CXString clang_getCompletionBriefComment(CXCompletionString completion_string)} */
    public static void nclang_getCompletionBriefComment(long completion_string, long __result) {
        $.getCompletionBriefComment((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), completion_string);
    }

    /** {@code CXString clang_getCompletionBriefComment(CXCompletionString completion_string)} */
    public static CXString clang_getCompletionBriefComment(@NativeType("CXCompletionString") long completion_string, CXString __result) {
        nclang_getCompletionBriefComment(completion_string, __result.address());
        return __result;
    }

    // --- [ clang_getCursorCompletionString ] ---

    /** {@code CXCompletionString clang_getCursorCompletionString(CXCursor cursor)} */
    public static long nclang_getCursorCompletionString(long cursor) {
        return $.getCursorCompletionString(CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXCompletionString clang_getCursorCompletionString(CXCursor cursor)} */
    public static @NativeType("CXCompletionString") long clang_getCursorCompletionString(CXCursor cursor) {
        return nclang_getCursorCompletionString(cursor.address());
    }

    // --- [ clang_getCompletionNumFixIts ] ---

    /** {@code unsigned clang_getCompletionNumFixIts(CXCodeCompleteResults * results, unsigned completion_index)} */
    public static @NativeType("unsigned") int clang_getCompletionNumFixIts(@NativeType("CXCodeCompleteResults *") CXCodeCompleteResults results, @NativeType("unsigned") int completion_index) {
        return $.getCompletionNumFixIts(results.address(), completion_index);
    }

    // --- [ clang_getCompletionFixIt ] ---

    /** {@code CXString clang_getCompletionFixIt(CXCodeCompleteResults * results, unsigned completion_index, unsigned fixit_index, CXSourceRange * replacement_range)} */
    public static void nclang_getCompletionFixIt(long results, int completion_index, int fixit_index, long replacement_range, long __result) {
        $.getCompletionFixIt((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), results, completion_index, fixit_index, replacement_range);
    }

    /** {@code CXString clang_getCompletionFixIt(CXCodeCompleteResults * results, unsigned completion_index, unsigned fixit_index, CXSourceRange * replacement_range)} */
    public static CXString clang_getCompletionFixIt(@NativeType("CXCodeCompleteResults *") CXCodeCompleteResults results, @NativeType("unsigned") int completion_index, @NativeType("unsigned") int fixit_index, @NativeType("CXSourceRange *") CXSourceRange replacement_range, CXString __result) {
        nclang_getCompletionFixIt(results.address(), completion_index, fixit_index, replacement_range.address(), __result.address());
        return __result;
    }

    // --- [ clang_defaultCodeCompleteOptions ] ---

    /** {@code unsigned clang_defaultCodeCompleteOptions(void)} */
    public static @NativeType("unsigned") int clang_defaultCodeCompleteOptions() {
        return $.defaultCodeCompleteOptions();
    }

    // --- [ clang_codeCompleteAt ] ---

    /** {@code CXCodeCompleteResults * clang_codeCompleteAt(CXTranslationUnit TU, char const * complete_filename, unsigned complete_line, unsigned complete_column, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options)} */
    public static @Nullable @NativeType("CXCodeCompleteResults *") CXCodeCompleteResults clang_codeCompleteAt(@NativeType("CXTranslationUnit") long TU, @NativeType("char const *") ByteBuffer complete_filename, @NativeType("unsigned") int complete_line, @NativeType("unsigned") int complete_column, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @NativeType("unsigned") int options) {
        if (CHECKS) {
            checkNT1(complete_filename);
        }
        var __result = $.codeCompleteAt(TU, memAddress(complete_filename), complete_line, complete_column, memAddressSafe(unsaved_files), remainingSafe(unsaved_files), options);
        return CXCodeCompleteResults.createSafe(__result);
    }

    /** {@code CXCodeCompleteResults * clang_codeCompleteAt(CXTranslationUnit TU, char const * complete_filename, unsigned complete_line, unsigned complete_column, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, unsigned options)} */
    public static @Nullable @NativeType("CXCodeCompleteResults *") CXCodeCompleteResults clang_codeCompleteAt(@NativeType("CXTranslationUnit") long TU, @NativeType("char const *") CharSequence complete_filename, @NativeType("unsigned") int complete_line, @NativeType("unsigned") int complete_column, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @NativeType("unsigned") int options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(complete_filename, true);
            var complete_filenameEncoded = stack.getPointerAddress();
            var __result = $.codeCompleteAt(TU, complete_filenameEncoded, complete_line, complete_column, memAddressSafe(unsaved_files), remainingSafe(unsaved_files), options);
            return CXCodeCompleteResults.createSafe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_sortCodeCompletionResults ] ---

    /** {@code void clang_sortCodeCompletionResults(CXCompletionResult * Results, unsigned NumResults)} */
    public static void clang_sortCodeCompletionResults(@NativeType("CXCompletionResult *") CXCompletionResult.Buffer Results) {
        $.sortCodeCompletionResults(Results.address(), Results.remaining());
    }

    // --- [ clang_disposeCodeCompleteResults ] ---

    /** {@code void clang_disposeCodeCompleteResults(CXCodeCompleteResults * Results)} */
    public static void clang_disposeCodeCompleteResults(@NativeType("CXCodeCompleteResults *") CXCodeCompleteResults Results) {
        $.disposeCodeCompleteResults(Results.address());
    }

    // --- [ clang_codeCompleteGetNumDiagnostics ] ---

    /** {@code unsigned clang_codeCompleteGetNumDiagnostics(CXCodeCompleteResults * Results)} */
    public static @NativeType("unsigned") int clang_codeCompleteGetNumDiagnostics(@NativeType("CXCodeCompleteResults *") CXCodeCompleteResults Results) {
        return $.codeCompleteGetNumDiagnostics(Results.address());
    }

    // --- [ clang_codeCompleteGetDiagnostic ] ---

    /** {@code CXDiagnostic clang_codeCompleteGetDiagnostic(CXCodeCompleteResults * Results, unsigned Index)} */
    public static @NativeType("CXDiagnostic") long clang_codeCompleteGetDiagnostic(@NativeType("CXCodeCompleteResults *") CXCodeCompleteResults Results, @NativeType("unsigned") int Index) {
        return $.codeCompleteGetDiagnostic(Results.address(), Index);
    }

    // --- [ clang_codeCompleteGetContexts ] ---

    /** {@code unsigned long long clang_codeCompleteGetContexts(CXCodeCompleteResults * Results)} */
    public static @NativeType("unsigned long long") long clang_codeCompleteGetContexts(@NativeType("CXCodeCompleteResults *") CXCodeCompleteResults Results) {
        return $.codeCompleteGetContexts(Results.address());
    }

    // --- [ clang_codeCompleteGetContainerKind ] ---

    /** {@code enum CXCursorKind clang_codeCompleteGetContainerKind(CXCodeCompleteResults * Results, unsigned * IsIncomplete)} */
    public static @NativeType("enum CXCursorKind") int clang_codeCompleteGetContainerKind(@NativeType("CXCodeCompleteResults *") CXCodeCompleteResults Results, @NativeType("unsigned *") IntBuffer IsIncomplete) {
        if (CHECKS) {
            check(IsIncomplete, 1);
        }
        return $.codeCompleteGetContainerKind(Results.address(), memAddress(IsIncomplete));
    }

    // --- [ clang_codeCompleteGetContainerUSR ] ---

    /** {@code CXString clang_codeCompleteGetContainerUSR(CXCodeCompleteResults * Results)} */
    public static void nclang_codeCompleteGetContainerUSR(long Results, long __result) {
        $.codeCompleteGetContainerUSR((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Results);
    }

    /** {@code CXString clang_codeCompleteGetContainerUSR(CXCodeCompleteResults * Results)} */
    public static CXString clang_codeCompleteGetContainerUSR(@NativeType("CXCodeCompleteResults *") CXCodeCompleteResults Results, CXString __result) {
        nclang_codeCompleteGetContainerUSR(Results.address(), __result.address());
        return __result;
    }

    // --- [ clang_codeCompleteGetObjCSelector ] ---

    /** {@code CXString clang_codeCompleteGetObjCSelector(CXCodeCompleteResults * Results)} */
    public static void nclang_codeCompleteGetObjCSelector(long Results, long __result) {
        $.codeCompleteGetObjCSelector((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), Results);
    }

    /** {@code CXString clang_codeCompleteGetObjCSelector(CXCodeCompleteResults * Results)} */
    public static CXString clang_codeCompleteGetObjCSelector(@NativeType("CXCodeCompleteResults *") CXCodeCompleteResults Results, CXString __result) {
        nclang_codeCompleteGetObjCSelector(Results.address(), __result.address());
        return __result;
    }

    // --- [ clang_getClangVersion ] ---

    /** {@code CXString clang_getClangVersion(void)} */
    public static void nclang_getClangVersion(long __result) {
        $.getClangVersion((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size));
    }

    /** {@code CXString clang_getClangVersion(void)} */
    public static CXString clang_getClangVersion(CXString __result) {
        nclang_getClangVersion(__result.address());
        return __result;
    }

    // --- [ clang_toggleCrashRecovery ] ---

    /** {@code void clang_toggleCrashRecovery(unsigned isEnabled)} */
    public static void clang_toggleCrashRecovery(@NativeType("unsigned") boolean isEnabled) {
        $.toggleCrashRecovery(isEnabled);
    }

    // --- [ clang_getInclusions ] ---

    /** {@code void clang_getInclusions(CXTranslationUnit tu, void (*) (CXFile, CXSourceLocation *, unsigned, CXClientData) visitor, CXClientData client_data)} */
    public static void clang_getInclusions(@NativeType("CXTranslationUnit") long tu, @NativeType("void (*) (CXFile, CXSourceLocation *, unsigned, CXClientData)") CXInclusionVisitor visitor, @NativeType("CXClientData") long client_data) {
        $.getInclusions(tu, visitor.address(), client_data);
    }

    // --- [ clang_Cursor_Evaluate ] ---

    /** {@code CXEvalResult clang_Cursor_Evaluate(CXCursor C)} */
    public static long nclang_Cursor_Evaluate(long C) {
        return $.Cursor_Evaluate(CXCursor.$.ofAddress(C));
    }

    /** {@code CXEvalResult clang_Cursor_Evaluate(CXCursor C)} */
    public static @NativeType("CXEvalResult") long clang_Cursor_Evaluate(CXCursor C) {
        return nclang_Cursor_Evaluate(C.address());
    }

    // --- [ clang_EvalResult_getKind ] ---

    /** {@code CXEvalResultKind clang_EvalResult_getKind(CXEvalResult E)} */
    public static @NativeType("CXEvalResultKind") int clang_EvalResult_getKind(@NativeType("CXEvalResult") long E) {
        return $.EvalResult_getKind(E);
    }

    // --- [ clang_EvalResult_getAsInt ] ---

    /** {@code int clang_EvalResult_getAsInt(CXEvalResult E)} */
    public static int clang_EvalResult_getAsInt(@NativeType("CXEvalResult") long E) {
        return $.EvalResult_getAsInt(E);
    }

    // --- [ clang_EvalResult_getAsLongLong ] ---

    /** {@code long long clang_EvalResult_getAsLongLong(CXEvalResult E)} */
    public static @NativeType("long long") long clang_EvalResult_getAsLongLong(@NativeType("CXEvalResult") long E) {
        return $.EvalResult_getAsLongLong(E);
    }

    // --- [ clang_EvalResult_isUnsignedInt ] ---

    /** {@code unsigned clang_EvalResult_isUnsignedInt(CXEvalResult E)} */
    public static @NativeType("unsigned") boolean clang_EvalResult_isUnsignedInt(@NativeType("CXEvalResult") long E) {
        return $.EvalResult_isUnsignedInt(E);
    }

    // --- [ clang_EvalResult_getAsUnsigned ] ---

    /** {@code unsigned long long clang_EvalResult_getAsUnsigned(CXEvalResult E)} */
    public static @NativeType("unsigned long long") long clang_EvalResult_getAsUnsigned(@NativeType("CXEvalResult") long E) {
        return $.EvalResult_getAsUnsigned(E);
    }

    // --- [ clang_EvalResult_getAsDouble ] ---

    /** {@code double clang_EvalResult_getAsDouble(CXEvalResult E)} */
    public static double clang_EvalResult_getAsDouble(@NativeType("CXEvalResult") long E) {
        return $.EvalResult_getAsDouble(E);
    }

    // --- [ clang_EvalResult_getAsStr ] ---

    /** {@code char const * clang_EvalResult_getAsStr(CXEvalResult E)} */
    public static @Nullable @NativeType("char const *") String clang_EvalResult_getAsStr(@NativeType("CXEvalResult") long E) {
        var __result = $.EvalResult_getAsStr(E);
        return memUTF8Safe(__result);
    }

    // --- [ clang_EvalResult_dispose ] ---

    /** {@code void clang_EvalResult_dispose(CXEvalResult E)} */
    public static void clang_EvalResult_dispose(@NativeType("CXEvalResult") long E) {
        $.EvalResult_dispose(E);
    }

    // --- [ clang_getRemappings ] ---

    /** {@code CXRemapping clang_getRemappings(char const * path)} */
    public static @NativeType("CXRemapping") long clang_getRemappings(@NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.getRemappings(memAddress(path));
    }

    /** {@code CXRemapping clang_getRemappings(char const * path)} */
    public static @NativeType("CXRemapping") long clang_getRemappings(@NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.getRemappings(pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_getRemappingsFromFileList ] ---

    /** {@code CXRemapping clang_getRemappingsFromFileList(char const ** filePaths, unsigned numFiles)} */
    public static @NativeType("CXRemapping") long clang_getRemappingsFromFileList(@NativeType("char const **") PointerBuffer filePaths) {
        return $.getRemappingsFromFileList(memAddress(filePaths), filePaths.remaining());
    }

    // --- [ clang_remap_getNumFiles ] ---

    /** {@code unsigned clang_remap_getNumFiles(CXRemapping Remapping)} */
    public static @NativeType("unsigned") int clang_remap_getNumFiles(@NativeType("CXRemapping") long Remapping) {
        return $.remap_getNumFiles(Remapping);
    }

    // --- [ clang_remap_getFilenames ] ---

    /** {@code void clang_remap_getFilenames(CXRemapping Remapping, unsigned index, CXString * original, CXString * transformed)} */
    public static void clang_remap_getFilenames(@NativeType("CXRemapping") long Remapping, @NativeType("unsigned") int index, @Nullable @NativeType("CXString *") CXString original, @Nullable @NativeType("CXString *") CXString transformed) {
        $.remap_getFilenames(Remapping, index, memAddressSafe(original), memAddressSafe(transformed));
    }

    // --- [ clang_remap_dispose ] ---

    /** {@code void clang_remap_dispose(CXRemapping Remapping)} */
    public static void clang_remap_dispose(@NativeType("CXRemapping") long Remapping) {
        $.remap_dispose(Remapping);
    }

    // --- [ clang_findReferencesInFile ] ---

    /** {@code CXResult clang_findReferencesInFile(CXCursor cursor, CXFile file, CXCursorAndRangeVisitor visitor)} */
    public static int nclang_findReferencesInFile(long cursor, long file, long visitor) {
        if (CHECKS) {
            CXCursorAndRangeVisitor.validate(visitor);
        }
        return $.findReferencesInFile(CXCursor.$.ofAddress(cursor), file, CXCursorAndRangeVisitor.$.ofAddress(visitor));
    }

    /** {@code CXResult clang_findReferencesInFile(CXCursor cursor, CXFile file, CXCursorAndRangeVisitor visitor)} */
    public static @NativeType("CXResult") int clang_findReferencesInFile(CXCursor cursor, @NativeType("CXFile") long file, CXCursorAndRangeVisitor visitor) {
        return nclang_findReferencesInFile(cursor.address(), file, visitor.address());
    }

    // --- [ clang_findIncludesInFile ] ---

    /** {@code CXResult clang_findIncludesInFile(CXTranslationUnit TU, CXFile file, CXCursorAndRangeVisitor visitor)} */
    public static int nclang_findIncludesInFile(long TU, long file, long visitor) {
        if (CHECKS) {
            CXCursorAndRangeVisitor.validate(visitor);
        }
        return $.findIncludesInFile(TU, file, CXCursorAndRangeVisitor.$.ofAddress(visitor));
    }

    /** {@code CXResult clang_findIncludesInFile(CXTranslationUnit TU, CXFile file, CXCursorAndRangeVisitor visitor)} */
    public static @NativeType("CXResult") int clang_findIncludesInFile(@NativeType("CXTranslationUnit") long TU, @NativeType("CXFile") long file, CXCursorAndRangeVisitor visitor) {
        return nclang_findIncludesInFile(TU, file, visitor.address());
    }

    // --- [ clang_index_isEntityObjCContainerKind ] ---

    /** {@code int clang_index_isEntityObjCContainerKind(CXIdxEntityKind kind)} */
    public static @NativeType("int") boolean clang_index_isEntityObjCContainerKind(@NativeType("CXIdxEntityKind") int kind) {
        return $.index_isEntityObjCContainerKind(kind);
    }

    // --- [ clang_index_getObjCContainerDeclInfo ] ---

    /** {@code CXIdxObjCContainerDeclInfo const * clang_index_getObjCContainerDeclInfo(CXIdxDeclInfo const * info)} */
    public static @Nullable @NativeType("CXIdxObjCContainerDeclInfo const *") CXIdxObjCContainerDeclInfo clang_index_getObjCContainerDeclInfo(@NativeType("CXIdxDeclInfo const *") CXIdxDeclInfo info) {
        var __result = $.index_getObjCContainerDeclInfo(info.address());
        return CXIdxObjCContainerDeclInfo.createSafe(__result);
    }

    // --- [ clang_index_getObjCInterfaceDeclInfo ] ---

    /** {@code CXIdxObjCInterfaceDeclInfo const * clang_index_getObjCInterfaceDeclInfo(CXIdxDeclInfo const * info)} */
    public static @Nullable @NativeType("CXIdxObjCInterfaceDeclInfo const *") CXIdxObjCInterfaceDeclInfo clang_index_getObjCInterfaceDeclInfo(@NativeType("CXIdxDeclInfo const *") CXIdxDeclInfo info) {
        var __result = $.index_getObjCInterfaceDeclInfo(info.address());
        return CXIdxObjCInterfaceDeclInfo.createSafe(__result);
    }

    // --- [ clang_index_getObjCCategoryDeclInfo ] ---

    /** {@code CXIdxObjCCategoryDeclInfo const * clang_index_getObjCCategoryDeclInfo(CXIdxDeclInfo const * info)} */
    public static @Nullable @NativeType("CXIdxObjCCategoryDeclInfo const *") CXIdxObjCCategoryDeclInfo clang_index_getObjCCategoryDeclInfo(@NativeType("CXIdxDeclInfo const *") CXIdxDeclInfo info) {
        var __result = $.index_getObjCCategoryDeclInfo(info.address());
        return CXIdxObjCCategoryDeclInfo.createSafe(__result);
    }

    // --- [ clang_index_getObjCProtocolRefListInfo ] ---

    /** {@code CXIdxObjCProtocolRefListInfo const * clang_index_getObjCProtocolRefListInfo(CXIdxDeclInfo const * info)} */
    public static @Nullable @NativeType("CXIdxObjCProtocolRefListInfo const *") CXIdxObjCProtocolRefListInfo clang_index_getObjCProtocolRefListInfo(@NativeType("CXIdxDeclInfo const *") CXIdxDeclInfo info) {
        var __result = $.index_getObjCProtocolRefListInfo(info.address());
        return CXIdxObjCProtocolRefListInfo.createSafe(__result);
    }

    // --- [ clang_index_getObjCPropertyDeclInfo ] ---

    /** {@code CXIdxObjCPropertyDeclInfo const * clang_index_getObjCPropertyDeclInfo(CXIdxDeclInfo const * info)} */
    public static @Nullable @NativeType("CXIdxObjCPropertyDeclInfo const *") CXIdxObjCPropertyDeclInfo clang_index_getObjCPropertyDeclInfo(@NativeType("CXIdxDeclInfo const *") CXIdxDeclInfo info) {
        var __result = $.index_getObjCPropertyDeclInfo(info.address());
        return CXIdxObjCPropertyDeclInfo.createSafe(__result);
    }

    // --- [ clang_index_getIBOutletCollectionAttrInfo ] ---

    /** {@code CXIdxIBOutletCollectionAttrInfo const * clang_index_getIBOutletCollectionAttrInfo(CXIdxAttrInfo const * info)} */
    public static @Nullable @NativeType("CXIdxIBOutletCollectionAttrInfo const *") CXIdxIBOutletCollectionAttrInfo clang_index_getIBOutletCollectionAttrInfo(@NativeType("CXIdxAttrInfo const *") CXIdxAttrInfo info) {
        var __result = $.index_getIBOutletCollectionAttrInfo(info.address());
        return CXIdxIBOutletCollectionAttrInfo.createSafe(__result);
    }

    // --- [ clang_index_getCXXClassDeclInfo ] ---

    /** {@code CXIdxCXXClassDeclInfo const * clang_index_getCXXClassDeclInfo(CXIdxDeclInfo const * info)} */
    public static @Nullable @NativeType("CXIdxCXXClassDeclInfo const *") CXIdxCXXClassDeclInfo clang_index_getCXXClassDeclInfo(@NativeType("CXIdxDeclInfo const *") CXIdxDeclInfo info) {
        var __result = $.index_getCXXClassDeclInfo(info.address());
        return CXIdxCXXClassDeclInfo.createSafe(__result);
    }

    // --- [ clang_index_getClientContainer ] ---

    /** {@code CXIdxClientContainer clang_index_getClientContainer(CXIdxContainerInfo const * info)} */
    public static @NativeType("CXIdxClientContainer") long clang_index_getClientContainer(@NativeType("CXIdxContainerInfo const *") CXIdxContainerInfo info) {
        return $.index_getClientContainer(info.address());
    }

    // --- [ clang_index_setClientContainer ] ---

    /** {@code void clang_index_setClientContainer(CXIdxContainerInfo const * info, CXIdxClientContainer container)} */
    public static void clang_index_setClientContainer(@NativeType("CXIdxContainerInfo const *") CXIdxContainerInfo info, @NativeType("CXIdxClientContainer") long container) {
        $.index_setClientContainer(info.address(), container);
    }

    // --- [ clang_index_getClientEntity ] ---

    /** {@code CXIdxClientEntity clang_index_getClientEntity(CXIdxEntityInfo const * info)} */
    public static @NativeType("CXIdxClientEntity") long clang_index_getClientEntity(@NativeType("CXIdxEntityInfo const *") CXIdxEntityInfo info) {
        return $.index_getClientEntity(info.address());
    }

    // --- [ clang_index_setClientEntity ] ---

    /** {@code void clang_index_setClientEntity(CXIdxEntityInfo const * info, CXIdxClientEntity entity)} */
    public static void clang_index_setClientEntity(@NativeType("CXIdxEntityInfo const *") CXIdxEntityInfo info, @NativeType("CXIdxClientEntity") long entity) {
        $.index_setClientEntity(info.address(), entity);
    }

    // --- [ clang_IndexAction_create ] ---

    /** {@code CXIndexAction clang_IndexAction_create(CXIndex CIdx)} */
    public static @NativeType("CXIndexAction") long clang_IndexAction_create(@NativeType("CXIndex") long CIdx) {
        return $.IndexAction_create(CIdx);
    }

    // --- [ clang_IndexAction_dispose ] ---

    /** {@code void clang_IndexAction_dispose(CXIndexAction action)} */
    public static void clang_IndexAction_dispose(@NativeType("CXIndexAction") long action) {
        $.IndexAction_dispose(action);
    }

    // --- [ clang_indexSourceFile ] ---

    /** {@code int clang_indexSourceFile(CXIndexAction action, CXClientData client_data, IndexerCallbacks * index_callbacks, unsigned index_callbacks_size, unsigned index_options, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, CXTranslationUnit * out_TU, unsigned TU_options)} */
    public static int clang_indexSourceFile(@NativeType("CXIndexAction") long action, @NativeType("CXClientData") long client_data, @NativeType("IndexerCallbacks *") IndexerCallbacks index_callbacks, @NativeType("unsigned") int index_callbacks_size, @NativeType("unsigned") int index_options, @NativeType("char const *") ByteBuffer source_filename, @Nullable @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @Nullable @NativeType("CXTranslationUnit *") PointerBuffer out_TU, @NativeType("unsigned") int TU_options) {
        if (CHECKS) {
            checkNT1(source_filename);
            checkSafe(out_TU, 1);
        }
        return $.indexSourceFile(action, client_data, index_callbacks.address(), index_callbacks_size, index_options, memAddress(source_filename), memAddressSafe(command_line_args), remainingSafe(command_line_args), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), memAddressSafe(out_TU), TU_options);
    }

    /** {@code int clang_indexSourceFile(CXIndexAction action, CXClientData client_data, IndexerCallbacks * index_callbacks, unsigned index_callbacks_size, unsigned index_options, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, CXTranslationUnit * out_TU, unsigned TU_options)} */
    public static int clang_indexSourceFile(@NativeType("CXIndexAction") long action, @NativeType("CXClientData") long client_data, @NativeType("IndexerCallbacks *") IndexerCallbacks index_callbacks, @NativeType("unsigned") int index_callbacks_size, @NativeType("unsigned") int index_options, @NativeType("char const *") CharSequence source_filename, @Nullable @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @Nullable @NativeType("CXTranslationUnit *") PointerBuffer out_TU, @NativeType("unsigned") int TU_options) {
        if (CHECKS) {
            checkSafe(out_TU, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(source_filename, true);
            var source_filenameEncoded = stack.getPointerAddress();
            return $.indexSourceFile(action, client_data, index_callbacks.address(), index_callbacks_size, index_options, source_filenameEncoded, memAddressSafe(command_line_args), remainingSafe(command_line_args), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), memAddressSafe(out_TU), TU_options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_indexSourceFileFullArgv ] ---

    /** {@code int clang_indexSourceFileFullArgv(CXIndexAction action, CXClientData client_data, IndexerCallbacks * index_callbacks, unsigned index_callbacks_size, unsigned index_options, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, CXTranslationUnit * out_TU, unsigned TU_options)} */
    public static int clang_indexSourceFileFullArgv(@NativeType("CXIndexAction") long action, @NativeType("CXClientData") long client_data, @NativeType("IndexerCallbacks *") IndexerCallbacks index_callbacks, @NativeType("unsigned") int index_callbacks_size, @NativeType("unsigned") int index_options, @NativeType("char const *") ByteBuffer source_filename, @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @Nullable @NativeType("CXTranslationUnit *") PointerBuffer out_TU, @NativeType("unsigned") int TU_options) {
        if (CHECKS) {
            checkNT1(source_filename);
            checkSafe(out_TU, 1);
        }
        return $.indexSourceFileFullArgv(action, client_data, index_callbacks.address(), index_callbacks_size, index_options, memAddress(source_filename), memAddress(command_line_args), command_line_args.remaining(), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), memAddressSafe(out_TU), TU_options);
    }

    /** {@code int clang_indexSourceFileFullArgv(CXIndexAction action, CXClientData client_data, IndexerCallbacks * index_callbacks, unsigned index_callbacks_size, unsigned index_options, char const * source_filename, char const * const * command_line_args, int num_command_line_args, struct CXUnsavedFile * unsaved_files, unsigned num_unsaved_files, CXTranslationUnit * out_TU, unsigned TU_options)} */
    public static int clang_indexSourceFileFullArgv(@NativeType("CXIndexAction") long action, @NativeType("CXClientData") long client_data, @NativeType("IndexerCallbacks *") IndexerCallbacks index_callbacks, @NativeType("unsigned") int index_callbacks_size, @NativeType("unsigned") int index_options, @NativeType("char const *") CharSequence source_filename, @NativeType("char const * const *") PointerBuffer command_line_args, @NativeType("struct CXUnsavedFile *") CXUnsavedFile.@Nullable Buffer unsaved_files, @Nullable @NativeType("CXTranslationUnit *") PointerBuffer out_TU, @NativeType("unsigned") int TU_options) {
        if (CHECKS) {
            checkSafe(out_TU, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(source_filename, true);
            var source_filenameEncoded = stack.getPointerAddress();
            return $.indexSourceFileFullArgv(action, client_data, index_callbacks.address(), index_callbacks_size, index_options, source_filenameEncoded, memAddress(command_line_args), command_line_args.remaining(), memAddressSafe(unsaved_files), remainingSafe(unsaved_files), memAddressSafe(out_TU), TU_options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_indexTranslationUnit ] ---

    /** {@code int clang_indexTranslationUnit(CXIndexAction action, CXClientData client_data, IndexerCallbacks * index_callbacks, unsigned index_callbacks_size, unsigned index_options, CXTranslationUnit TU)} */
    public static @NativeType("int") boolean clang_indexTranslationUnit(@NativeType("CXIndexAction") long action, @NativeType("CXClientData") long client_data, @NativeType("IndexerCallbacks *") IndexerCallbacks index_callbacks, @NativeType("unsigned") int index_callbacks_size, @NativeType("unsigned") int index_options, @NativeType("CXTranslationUnit") long TU) {
        return $.indexTranslationUnit(action, client_data, index_callbacks.address(), index_callbacks_size, index_options, TU);
    }

    // --- [ clang_indexLoc_getFileLocation ] ---

    /** {@code void clang_indexLoc_getFileLocation(CXIdxLoc loc, CXIdxClientFile * indexFile, CXFile * file, unsigned * line, unsigned * column, unsigned * offset)} */
    public static void nclang_indexLoc_getFileLocation(long loc, long indexFile, long file, long line, long column, long offset) {
        $.indexLoc_getFileLocation(CXIdxLoc.$.ofAddress(loc), indexFile, file, line, column, offset);
    }

    /** {@code void clang_indexLoc_getFileLocation(CXIdxLoc loc, CXIdxClientFile * indexFile, CXFile * file, unsigned * line, unsigned * column, unsigned * offset)} */
    public static void clang_indexLoc_getFileLocation(CXIdxLoc loc, @Nullable @NativeType("CXIdxClientFile *") PointerBuffer indexFile, @Nullable @NativeType("CXFile *") PointerBuffer file, @Nullable @NativeType("unsigned *") IntBuffer line, @Nullable @NativeType("unsigned *") IntBuffer column, @Nullable @NativeType("unsigned *") IntBuffer offset) {
        if (CHECKS) {
            checkSafe(indexFile, 1);
            checkSafe(file, 1);
            checkSafe(line, 1);
            checkSafe(column, 1);
            checkSafe(offset, 1);
        }
        nclang_indexLoc_getFileLocation(loc.address(), memAddressSafe(indexFile), memAddressSafe(file), memAddressSafe(line), memAddressSafe(column), memAddressSafe(offset));
    }

    // --- [ clang_indexLoc_getCXSourceLocation ] ---

    /** {@code CXSourceLocation clang_indexLoc_getCXSourceLocation(CXIdxLoc loc)} */
    public static void nclang_indexLoc_getCXSourceLocation(long loc, long __result) {
        $.indexLoc_getCXSourceLocation((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXIdxLoc.$.ofAddress(loc));
    }

    /** {@code CXSourceLocation clang_indexLoc_getCXSourceLocation(CXIdxLoc loc)} */
    public static CXSourceLocation clang_indexLoc_getCXSourceLocation(CXIdxLoc loc, CXSourceLocation __result) {
        nclang_indexLoc_getCXSourceLocation(loc.address(), __result.address());
        return __result;
    }

    // --- [ clang_Type_visitFields ] ---

    /** {@code unsigned clang_Type_visitFields(CXType T, enum CXVisitorResult (*) (CXCursor, CXClientData) visitor, CXClientData client_data)} */
    public static int nclang_Type_visitFields(long T, long visitor, long client_data) {
        return $.Type_visitFields(CXType.$.ofAddress(T), visitor, client_data) ? 1 : 0;
    }

    /** {@code unsigned clang_Type_visitFields(CXType T, enum CXVisitorResult (*) (CXCursor, CXClientData) visitor, CXClientData client_data)} */
    public static @NativeType("unsigned") boolean clang_Type_visitFields(CXType T, @NativeType("enum CXVisitorResult (*) (CXCursor, CXClientData)") CXFieldVisitor visitor, @NativeType("CXClientData") long client_data) {
        return nclang_Type_visitFields(T.address(), visitor.address(), client_data) != 0;
    }

    // --- [ clang_visitCXXBaseClasses ] ---

    /** {@code unsigned clang_visitCXXBaseClasses(CXType T, enum CXVisitorResult (*) (CXCursor, CXClientData) visitor, CXClientData client_data)} */
    public static int nclang_visitCXXBaseClasses(long T, long visitor, long client_data) {
        return $.visitCXXBaseClasses(CXType.$.ofAddress(T), visitor, client_data) ? 1 : 0;
    }

    /** {@code unsigned clang_visitCXXBaseClasses(CXType T, enum CXVisitorResult (*) (CXCursor, CXClientData) visitor, CXClientData client_data)} */
    public static @NativeType("unsigned") boolean clang_visitCXXBaseClasses(CXType T, @NativeType("enum CXVisitorResult (*) (CXCursor, CXClientData)") CXFieldVisitor visitor, @NativeType("CXClientData") long client_data) {
        return nclang_visitCXXBaseClasses(T.address(), visitor.address(), client_data) != 0;
    }

    // --- [ clang_visitCXXMethods ] ---

    /** {@code unsigned clang_visitCXXMethods(CXType T, enum CXVisitorResult (*) (CXCursor, CXClientData) visitor, CXClientData client_data)} */
    public static int nclang_visitCXXMethods(long T, long visitor, long client_data) {
        return $.visitCXXMethods(CXType.$.ofAddress(T), visitor, client_data) ? 1 : 0;
    }

    /** {@code unsigned clang_visitCXXMethods(CXType T, enum CXVisitorResult (*) (CXCursor, CXClientData) visitor, CXClientData client_data)} */
    public static @NativeType("unsigned") boolean clang_visitCXXMethods(CXType T, @NativeType("enum CXVisitorResult (*) (CXCursor, CXClientData)") CXFieldVisitor visitor, @NativeType("CXClientData") long client_data) {
        return nclang_visitCXXMethods(T.address(), visitor.address(), client_data) != 0;
    }

    // --- [ clang_getBinaryOperatorKindSpelling ] ---

    /** {@code CXString clang_getBinaryOperatorKindSpelling(enum CXBinaryOperatorKind kind)} */
    public static void nclang_getBinaryOperatorKindSpelling(int kind, long __result) {
        $.getBinaryOperatorKindSpelling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), kind);
    }

    /** {@code CXString clang_getBinaryOperatorKindSpelling(enum CXBinaryOperatorKind kind)} */
    public static CXString clang_getBinaryOperatorKindSpelling(@NativeType("enum CXBinaryOperatorKind") int kind, CXString __result) {
        nclang_getBinaryOperatorKindSpelling(kind, __result.address());
        return __result;
    }

    // --- [ clang_getCursorBinaryOperatorKind ] ---

    /** {@code enum CXBinaryOperatorKind clang_getCursorBinaryOperatorKind(CXCursor cursor)} */
    public static int nclang_getCursorBinaryOperatorKind(long cursor) {
        return $.getCursorBinaryOperatorKind(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CXBinaryOperatorKind clang_getCursorBinaryOperatorKind(CXCursor cursor)} */
    public static @NativeType("enum CXBinaryOperatorKind") int clang_getCursorBinaryOperatorKind(CXCursor cursor) {
        return nclang_getCursorBinaryOperatorKind(cursor.address());
    }

    // --- [ clang_getUnaryOperatorKindSpelling ] ---

    /** {@code CXString clang_getUnaryOperatorKindSpelling(enum CXUnaryOperatorKind kind)} */
    public static void nclang_getUnaryOperatorKindSpelling(int kind, long __result) {
        $.getUnaryOperatorKindSpelling((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), kind);
    }

    /** {@code CXString clang_getUnaryOperatorKindSpelling(enum CXUnaryOperatorKind kind)} */
    public static CXString clang_getUnaryOperatorKindSpelling(@NativeType("enum CXUnaryOperatorKind") int kind, CXString __result) {
        nclang_getUnaryOperatorKindSpelling(kind, __result.address());
        return __result;
    }

    // --- [ clang_getCursorUnaryOperatorKind ] ---

    /** {@code enum CXUnaryOperatorKind clang_getCursorUnaryOperatorKind(CXCursor cursor)} */
    public static int nclang_getCursorUnaryOperatorKind(long cursor) {
        return $.getCursorUnaryOperatorKind(CXCursor.$.ofAddress(cursor));
    }

    /** {@code enum CXUnaryOperatorKind clang_getCursorUnaryOperatorKind(CXCursor cursor)} */
    public static @NativeType("enum CXUnaryOperatorKind") int clang_getCursorUnaryOperatorKind(CXCursor cursor) {
        return nclang_getCursorUnaryOperatorKind(cursor.address());
    }

}