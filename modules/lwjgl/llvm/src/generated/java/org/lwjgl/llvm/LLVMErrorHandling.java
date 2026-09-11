/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMErrorHandling {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InstallFatalErrorHandler(@FFMPointer long Handler);
        void ResetFatalErrorHandler();
        void EnablePrettyStackTrace();
    }

    protected LLVMErrorHandling() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInstallFatalErrorHandler ] ---

    /** {@code void LLVMInstallFatalErrorHandler(void (*) (char const *) Handler)} */
    public static void LLVMInstallFatalErrorHandler(@NativeType("void (*) (char const *)") LLVMFatalErrorHandler Handler) {
        $.InstallFatalErrorHandler(Handler.address());
    }

    // --- [ LLVMResetFatalErrorHandler ] ---

    /** {@code void LLVMResetFatalErrorHandler(void)} */
    public static void LLVMResetFatalErrorHandler() {
        $.ResetFatalErrorHandler();
    }

    // --- [ LLVMEnablePrettyStackTrace ] ---

    /** {@code void LLVMEnablePrettyStackTrace(void)} */
    public static void LLVMEnablePrettyStackTrace() {
        $.EnablePrettyStackTrace();
    }

}