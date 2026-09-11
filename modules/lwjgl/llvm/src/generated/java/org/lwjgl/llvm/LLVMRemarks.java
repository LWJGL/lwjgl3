/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMRemarks {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long RemarkStringGetData(@FFMPointer long String);
        int RemarkStringGetLen(@FFMPointer long String);
        @FFMPointer long RemarkDebugLocGetSourceFilePath(@FFMPointer long DL);
        int RemarkDebugLocGetSourceLine(@FFMPointer long DL);
        int RemarkDebugLocGetSourceColumn(@FFMPointer long DL);
        @FFMPointer long RemarkArgGetKey(@FFMPointer long Arg);
        @FFMPointer long RemarkArgGetValue(@FFMPointer long Arg);
        @FFMPointer long RemarkArgGetDebugLoc(@FFMPointer long Arg);
        void RemarkEntryDispose(@FFMPointer long Remark);
        int RemarkEntryGetType(@FFMPointer long Remark);
        @FFMPointer long RemarkEntryGetPassName(@FFMPointer long Remark);
        @FFMPointer long RemarkEntryGetRemarkName(@FFMPointer long Remark);
        @FFMPointer long RemarkEntryGetFunctionName(@FFMPointer long Remark);
        @FFMPointer long RemarkEntryGetDebugLoc(@FFMPointer long Remark);
        long RemarkEntryGetHotness(@FFMPointer long Remark);
        int RemarkEntryGetNumArgs(@FFMPointer long Remark);
        @FFMPointer long RemarkEntryGetFirstArg(@FFMPointer long Remark);
        @FFMPointer long RemarkEntryGetNextArg(@FFMPointer long It, @FFMPointer long Remark);
        @FFMPointer long RemarkParserCreateYAML(@FFMPointer long Buf, long Size);
        @FFMPointer long RemarkParserCreateBitstream(@FFMPointer long Buf, long Size);
        @FFMPointer long RemarkParserGetNext(@FFMPointer long Parser);
        @FFMBooleanInt boolean RemarkParserHasError(@FFMPointer long Parser);
        @FFMPointer long RemarkParserGetErrorMessage(@FFMPointer long Parser);
        void RemarkParserDispose(@FFMPointer long Parser);
        int RemarkVersion();
    }

    public static final int REMARKS_API_VERSION = 1;

    public static final int
        LLVMRemarkTypeUnknown           = 0,
        LLVMRemarkTypePassed            = 1,
        LLVMRemarkTypeMissed            = 2,
        LLVMRemarkTypeAnalysis          = 3,
        LLVMRemarkTypeAnalysisFPCommute = 4,
        LLVMRemarkTypeAnalysisAliasing  = 5,
        LLVMRemarkTypeFailure           = 6;

    protected LLVMRemarks() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMRemarkStringGetData ] ---

    /** {@code char const * LLVMRemarkStringGetData(LLVMRemarkStringRef String)} */
    public static @Nullable @NativeType("char const *") String LLVMRemarkStringGetData(@NativeType("LLVMRemarkStringRef") long String) {
        var __result = $.RemarkStringGetData(String);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMRemarkStringGetLen ] ---

    /** {@code uint32_t LLVMRemarkStringGetLen(LLVMRemarkStringRef String)} */
    public static @NativeType("uint32_t") int LLVMRemarkStringGetLen(@NativeType("LLVMRemarkStringRef") long String) {
        return $.RemarkStringGetLen(String);
    }

    // --- [ LLVMRemarkDebugLocGetSourceFilePath ] ---

    /** {@code LLVMRemarkStringRef LLVMRemarkDebugLocGetSourceFilePath(LLVMRemarkDebugLocRef DL)} */
    public static @NativeType("LLVMRemarkStringRef") long LLVMRemarkDebugLocGetSourceFilePath(@NativeType("LLVMRemarkDebugLocRef") long DL) {
        return $.RemarkDebugLocGetSourceFilePath(DL);
    }

    // --- [ LLVMRemarkDebugLocGetSourceLine ] ---

    /** {@code uint32_t LLVMRemarkDebugLocGetSourceLine(LLVMRemarkDebugLocRef DL)} */
    public static @NativeType("uint32_t") int LLVMRemarkDebugLocGetSourceLine(@NativeType("LLVMRemarkDebugLocRef") long DL) {
        return $.RemarkDebugLocGetSourceLine(DL);
    }

    // --- [ LLVMRemarkDebugLocGetSourceColumn ] ---

    /** {@code uint32_t LLVMRemarkDebugLocGetSourceColumn(LLVMRemarkDebugLocRef DL)} */
    public static @NativeType("uint32_t") int LLVMRemarkDebugLocGetSourceColumn(@NativeType("LLVMRemarkDebugLocRef") long DL) {
        return $.RemarkDebugLocGetSourceColumn(DL);
    }

    // --- [ LLVMRemarkArgGetKey ] ---

    /** {@code LLVMRemarkStringRef LLVMRemarkArgGetKey(LLVMRemarkArgRef Arg)} */
    public static @NativeType("LLVMRemarkStringRef") long LLVMRemarkArgGetKey(@NativeType("LLVMRemarkArgRef") long Arg) {
        return $.RemarkArgGetKey(Arg);
    }

    // --- [ LLVMRemarkArgGetValue ] ---

    /** {@code LLVMRemarkStringRef LLVMRemarkArgGetValue(LLVMRemarkArgRef Arg)} */
    public static @NativeType("LLVMRemarkStringRef") long LLVMRemarkArgGetValue(@NativeType("LLVMRemarkArgRef") long Arg) {
        return $.RemarkArgGetValue(Arg);
    }

    // --- [ LLVMRemarkArgGetDebugLoc ] ---

    /** {@code LLVMRemarkDebugLocRef LLVMRemarkArgGetDebugLoc(LLVMRemarkArgRef Arg)} */
    public static @NativeType("LLVMRemarkDebugLocRef") long LLVMRemarkArgGetDebugLoc(@NativeType("LLVMRemarkArgRef") long Arg) {
        return $.RemarkArgGetDebugLoc(Arg);
    }

    // --- [ LLVMRemarkEntryDispose ] ---

    /** {@code void LLVMRemarkEntryDispose(LLVMRemarkEntryRef Remark)} */
    public static void LLVMRemarkEntryDispose(@NativeType("LLVMRemarkEntryRef") long Remark) {
        $.RemarkEntryDispose(Remark);
    }

    // --- [ LLVMRemarkEntryGetType ] ---

    /** {@code enum LLVMRemarkType LLVMRemarkEntryGetType(LLVMRemarkEntryRef Remark)} */
    public static @NativeType("enum LLVMRemarkType") int LLVMRemarkEntryGetType(@NativeType("LLVMRemarkEntryRef") long Remark) {
        return $.RemarkEntryGetType(Remark);
    }

    // --- [ LLVMRemarkEntryGetPassName ] ---

    /** {@code LLVMRemarkStringRef LLVMRemarkEntryGetPassName(LLVMRemarkEntryRef Remark)} */
    public static @NativeType("LLVMRemarkStringRef") long LLVMRemarkEntryGetPassName(@NativeType("LLVMRemarkEntryRef") long Remark) {
        return $.RemarkEntryGetPassName(Remark);
    }

    // --- [ LLVMRemarkEntryGetRemarkName ] ---

    /** {@code LLVMRemarkStringRef LLVMRemarkEntryGetRemarkName(LLVMRemarkEntryRef Remark)} */
    public static @NativeType("LLVMRemarkStringRef") long LLVMRemarkEntryGetRemarkName(@NativeType("LLVMRemarkEntryRef") long Remark) {
        return $.RemarkEntryGetRemarkName(Remark);
    }

    // --- [ LLVMRemarkEntryGetFunctionName ] ---

    /** {@code LLVMRemarkStringRef LLVMRemarkEntryGetFunctionName(LLVMRemarkEntryRef Remark)} */
    public static @NativeType("LLVMRemarkStringRef") long LLVMRemarkEntryGetFunctionName(@NativeType("LLVMRemarkEntryRef") long Remark) {
        return $.RemarkEntryGetFunctionName(Remark);
    }

    // --- [ LLVMRemarkEntryGetDebugLoc ] ---

    /** {@code LLVMRemarkDebugLocRef LLVMRemarkEntryGetDebugLoc(LLVMRemarkEntryRef Remark)} */
    public static @NativeType("LLVMRemarkDebugLocRef") long LLVMRemarkEntryGetDebugLoc(@NativeType("LLVMRemarkEntryRef") long Remark) {
        return $.RemarkEntryGetDebugLoc(Remark);
    }

    // --- [ LLVMRemarkEntryGetHotness ] ---

    /** {@code uint64_t LLVMRemarkEntryGetHotness(LLVMRemarkEntryRef Remark)} */
    public static @NativeType("uint64_t") long LLVMRemarkEntryGetHotness(@NativeType("LLVMRemarkEntryRef") long Remark) {
        return $.RemarkEntryGetHotness(Remark);
    }

    // --- [ LLVMRemarkEntryGetNumArgs ] ---

    /** {@code uint32_t LLVMRemarkEntryGetNumArgs(LLVMRemarkEntryRef Remark)} */
    public static @NativeType("uint32_t") int LLVMRemarkEntryGetNumArgs(@NativeType("LLVMRemarkEntryRef") long Remark) {
        return $.RemarkEntryGetNumArgs(Remark);
    }

    // --- [ LLVMRemarkEntryGetFirstArg ] ---

    /** {@code LLVMRemarkArgRef LLVMRemarkEntryGetFirstArg(LLVMRemarkEntryRef Remark)} */
    public static @NativeType("LLVMRemarkArgRef") long LLVMRemarkEntryGetFirstArg(@NativeType("LLVMRemarkEntryRef") long Remark) {
        return $.RemarkEntryGetFirstArg(Remark);
    }

    // --- [ LLVMRemarkEntryGetNextArg ] ---

    /** {@code LLVMRemarkArgRef LLVMRemarkEntryGetNextArg(LLVMRemarkArgRef It, LLVMRemarkEntryRef Remark)} */
    public static @NativeType("LLVMRemarkArgRef") long LLVMRemarkEntryGetNextArg(@NativeType("LLVMRemarkArgRef") long It, @NativeType("LLVMRemarkEntryRef") long Remark) {
        return $.RemarkEntryGetNextArg(It, Remark);
    }

    // --- [ LLVMRemarkParserCreateYAML ] ---

    /** {@code LLVMRemarkParserRef LLVMRemarkParserCreateYAML(void const * Buf, uint64_t Size)} */
    public static @NativeType("LLVMRemarkParserRef") long LLVMRemarkParserCreateYAML(@NativeType("void const *") ByteBuffer Buf) {
        return $.RemarkParserCreateYAML(memAddress(Buf), (long)Buf.remaining());
    }

    // --- [ LLVMRemarkParserCreateBitstream ] ---

    /** {@code LLVMRemarkParserRef LLVMRemarkParserCreateBitstream(void const * Buf, uint64_t Size)} */
    public static @NativeType("LLVMRemarkParserRef") long LLVMRemarkParserCreateBitstream(@NativeType("void const *") ByteBuffer Buf) {
        return $.RemarkParserCreateBitstream(memAddress(Buf), (long)Buf.remaining());
    }

    // --- [ LLVMRemarkParserGetNext ] ---

    /** {@code LLVMRemarkEntryRef LLVMRemarkParserGetNext(LLVMRemarkParserRef Parser)} */
    public static @NativeType("LLVMRemarkEntryRef") long LLVMRemarkParserGetNext(@NativeType("LLVMRemarkParserRef") long Parser) {
        return $.RemarkParserGetNext(Parser);
    }

    // --- [ LLVMRemarkParserHasError ] ---

    /** {@code LLVMBool LLVMRemarkParserHasError(LLVMRemarkParserRef Parser)} */
    public static @NativeType("LLVMBool") boolean LLVMRemarkParserHasError(@NativeType("LLVMRemarkParserRef") long Parser) {
        return $.RemarkParserHasError(Parser);
    }

    // --- [ LLVMRemarkParserGetErrorMessage ] ---

    /** {@code char const * LLVMRemarkParserGetErrorMessage(LLVMRemarkParserRef Parser)} */
    public static @Nullable @NativeType("char const *") String LLVMRemarkParserGetErrorMessage(@NativeType("LLVMRemarkParserRef") long Parser) {
        var __result = $.RemarkParserGetErrorMessage(Parser);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMRemarkParserDispose ] ---

    /** {@code void LLVMRemarkParserDispose(LLVMRemarkParserRef Parser)} */
    public static void LLVMRemarkParserDispose(@NativeType("LLVMRemarkParserRef") long Parser) {
        $.RemarkParserDispose(Parser);
    }

    // --- [ LLVMRemarkVersion ] ---

    /** {@code uint32_t LLVMRemarkVersion(void)} */
    public static @NativeType("uint32_t") int LLVMRemarkVersion() {
        return $.RemarkVersion();
    }

}