/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val ClangRewrite = "ClangRewrite".nativeClass(
    Module.LLVM,
    prefixConstant = "CX",
    prefixMethod = "clang_CXRewriter_",
    binding = CLANG_BINDING_DELEGATE
) {
    nativeImport("clang-c/Rewrite.h")
    CXRewriter(
        "create",

        CXTranslationUnit("TU")
    )

    void(
        "insertTextBefore",

        CXRewriter("Rew"),
        CXSourceLocation("Loc"),
        charUTF8.const.p("Insert")
    )

    void(
        "replaceText",

        CXRewriter("Rew"),
        CXSourceRange("ToBeReplaced"),
        charUTF8.const.p("Replacement")
    )

    void(
        "removeText",

        CXRewriter("Rew"),
        CXSourceRange("ToBeRemoved")
    )

    intb(
        "overwriteChangedFiles",

        CXRewriter("Rew")
    )

    void(
        "writeMainFileToStdOut",

        CXRewriter("Rew")
    )

    void(
        "dispose",

        CXRewriter("Rew")
    )
}