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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMError {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long GetErrorTypeId(@FFMPointer long Err);
        void ConsumeError(@FFMPointer long Err);
        void CantFail(@FFMPointer long Err);
        @FFMPointer long GetErrorMessage(@FFMPointer long Err);
        void DisposeErrorMessage(@FFMPointer long ErrMsg);
        @FFMPointer long GetStringErrorTypeId();
        @FFMPointer long CreateStringError(@FFMPointer long ErrMsg);
    }

    public static final int LLVMErrorSuccess = 0;

    protected LLVMError() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMGetErrorTypeId ] ---

    /** {@code LLVMErrorTypeId LLVMGetErrorTypeId(LLVMErrorRef Err)} */
    public static @NativeType("LLVMErrorTypeId") long LLVMGetErrorTypeId(@NativeType("LLVMErrorRef") long Err) {
        return $.GetErrorTypeId(Err);
    }

    // --- [ LLVMConsumeError ] ---

    /** {@code void LLVMConsumeError(LLVMErrorRef Err)} */
    public static void LLVMConsumeError(@NativeType("LLVMErrorRef") long Err) {
        $.ConsumeError(Err);
    }

    // --- [ LLVMCantFail ] ---

    /** {@code void LLVMCantFail(LLVMErrorRef Err)} */
    public static void LLVMCantFail(@NativeType("LLVMErrorRef") long Err) {
        $.CantFail(Err);
    }

    // --- [ LLVMGetErrorMessage ] ---

    /** {@code char * LLVMGetErrorMessage(LLVMErrorRef Err)} */
    public static @Nullable @NativeType("char *") ByteBuffer LLVMGetErrorMessage(@NativeType("LLVMErrorRef") long Err) {
        var __result = $.GetErrorMessage(Err);
        return memByteBufferNT1Safe(__result);
    }

    // --- [ LLVMDisposeErrorMessage ] ---

    /** {@code void LLVMDisposeErrorMessage(char * ErrMsg)} */
    public static void LLVMDisposeErrorMessage(@NativeType("char *") ByteBuffer ErrMsg) {
        $.DisposeErrorMessage(memAddress(ErrMsg));
    }

    // --- [ LLVMGetStringErrorTypeId ] ---

    /** {@code LLVMErrorTypeId LLVMGetStringErrorTypeId(void)} */
    public static @NativeType("LLVMErrorTypeId") long LLVMGetStringErrorTypeId() {
        return $.GetStringErrorTypeId();
    }

    // --- [ LLVMCreateStringError ] ---

    /** {@code LLVMErrorRef LLVMCreateStringError(char const * ErrMsg)} */
    public static @NativeType("LLVMErrorRef") long LLVMCreateStringError(@NativeType("char const *") ByteBuffer ErrMsg) {
        if (CHECKS) {
            checkNT1(ErrMsg);
        }
        return $.CreateStringError(memAddress(ErrMsg));
    }

    /** {@code LLVMErrorRef LLVMCreateStringError(char const * ErrMsg)} */
    public static @NativeType("LLVMErrorRef") long LLVMCreateStringError(@NativeType("char const *") CharSequence ErrMsg) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(ErrMsg, true);
            var ErrMsgEncoded = stack.getPointerAddress();
            return $.CreateStringError(ErrMsgEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}