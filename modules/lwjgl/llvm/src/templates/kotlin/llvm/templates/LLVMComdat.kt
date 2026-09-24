/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val LLVMComdat = "LLVMComdat".nativeClass(
    Module.LLVM,
    prefixConstant = "LLVM",
    prefixMethod = "LLVM",
    binding = LLVM_BINDING_DELEGATE
) {
    LLVMComdatSelectionKind.values(
        "AnyComdatSelectionKind".."0",
        "ExactMatchComdatSelectionKind",
        "LargestComdatSelectionKind",
        "NoDeduplicateComdatSelectionKind",
        "SameSizeComdatSelectionKind"
    )

    LLVMComdatRef(
        "GetOrInsertComdat",

        LLVMModuleRef("M"),
        charUTF8.const.p("Name")
    )

    LLVMComdatRef(
        "GetComdat",

        LLVMValueRef("V")
    )

    void(
        "SetComdat",

        LLVMValueRef("V"),
        LLVMComdatRef("C")
    )

    LLVMComdatSelectionKind(
        "GetComdatSelectionKind",

        LLVMComdatRef("C")
    )

    void(
        "SetComdatSelectionKind",

        LLVMComdatRef("C"),
        LLVMComdatSelectionKind("Kind")
    )
}