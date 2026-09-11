/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class ClangFatalErrorHandler {

    public static final Binding $ = ffmGenerate(Binding.class, ClangIndex.LIBRARY_CONFIG);

    @FFMPrefix("clang_")
    public interface Binding {
        void install_aborting_llvm_fatal_error_handler();
        void uninstall_llvm_fatal_error_handler();
    }

    protected ClangFatalErrorHandler() {
        throw new UnsupportedOperationException();
    }

    // --- [ clang_install_aborting_llvm_fatal_error_handler ] ---

    /** {@code void clang_install_aborting_llvm_fatal_error_handler(void)} */
    public static void clang_install_aborting_llvm_fatal_error_handler() {
        $.install_aborting_llvm_fatal_error_handler();
    }

    // --- [ clang_uninstall_llvm_fatal_error_handler ] ---

    /** {@code void clang_uninstall_llvm_fatal_error_handler(void)} */
    public static void clang_uninstall_llvm_fatal_error_handler() {
        $.uninstall_llvm_fatal_error_handler();
    }

}