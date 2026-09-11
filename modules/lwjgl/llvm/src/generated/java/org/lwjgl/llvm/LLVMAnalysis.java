/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMAnalysis {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMBooleanInt boolean VerifyModule(@FFMPointer long M, @FFMUnsigned int Action, @FFMPointer long OutMessage);
        @FFMBooleanInt boolean VerifyFunction(@FFMPointer long Fn, @FFMUnsigned int Action);
        void ViewFunctionCFG(@FFMPointer long Fn);
        void ViewFunctionCFGOnly(@FFMPointer long Fn);
    }

    public static final int
        LLVMAbortProcessAction = 0,
        LLVMPrintMessageAction = 1,
        LLVMReturnStatusAction = 2;

    protected LLVMAnalysis() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMVerifyModule ] ---

    /** {@code LLVMBool LLVMVerifyModule(LLVMModuleRef M, LLVMVerifierFailureAction Action, char ** OutMessage)} */
    public static @NativeType("LLVMBool") boolean LLVMVerifyModule(@NativeType("LLVMModuleRef") long M, @NativeType("LLVMVerifierFailureAction") int Action, @NativeType("char **") PointerBuffer OutMessage) {
        if (CHECKS) {
            check(OutMessage, 1);
        }
        return $.VerifyModule(M, Action, memAddress(OutMessage));
    }

    // --- [ LLVMVerifyFunction ] ---

    /** {@code LLVMBool LLVMVerifyFunction(LLVMValueRef Fn, LLVMVerifierFailureAction Action)} */
    public static @NativeType("LLVMBool") boolean LLVMVerifyFunction(@NativeType("LLVMValueRef") long Fn, @NativeType("LLVMVerifierFailureAction") int Action) {
        return $.VerifyFunction(Fn, Action);
    }

    // --- [ LLVMViewFunctionCFG ] ---

    /** {@code void LLVMViewFunctionCFG(LLVMValueRef Fn)} */
    public static void LLVMViewFunctionCFG(@NativeType("LLVMValueRef") long Fn) {
        $.ViewFunctionCFG(Fn);
    }

    // --- [ LLVMViewFunctionCFGOnly ] ---

    /** {@code void LLVMViewFunctionCFGOnly(LLVMValueRef Fn)} */
    public static void LLVMViewFunctionCFGOnly(@NativeType("LLVMValueRef") long Fn) {
        $.ViewFunctionCFGOnly(Fn);
    }

}