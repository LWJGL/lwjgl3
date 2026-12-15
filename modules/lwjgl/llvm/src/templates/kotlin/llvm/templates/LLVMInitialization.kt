/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val LLVMInitialization = "LLVMInitialization".nativeClass(
    Module.LLVM,
    prefixConstant = "LLVM",
    prefixMethod = "LLVM",
    binding = LLVM_BINDING_DELEGATE
) {
    DeprecatedFunction..void("InitializeCore", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeTransformUtils", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeScalarOpts", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeObjCARCOpts", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeVectorization", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeInstCombine", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeAggressiveInstCombiner", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeIPO", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeInstrumentation", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeAnalysis", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeIPA", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeCodeGen", LLVMPassRegistryRef("R"))
    DeprecatedFunction..void("InitializeTarget", LLVMPassRegistryRef("R"))
}