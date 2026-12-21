/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package shaderc.templates

import shaderc.*
import org.lwjgl.generator.*

val spv = "SPV".nativeClass(Module.SHADERC, prefix = "SPV", prefixMethod = "spv", binding = simpleBinding(
    Module.SHADERC,
    libraryExpression = """Configuration.SPIRV_TOOLS_LIBRARY_NAME, Shaderc::getLibrary"""
)) {
    spv_result_t.values(
        "SUCCESS".."0",
        "UNSUPPORTED",
        "END_OF_STREAM",
        "WARNING",
        "FAILED_MATCH",
        "REQUESTED_TERMINATION",
        "ERROR_INTERNAL".."-1",
        "ERROR_OUT_OF_MEMORY".."-2",
        "ERROR_INVALID_POINTER".."-3",
        "ERROR_INVALID_BINARY".."-4",
        "ERROR_INVALID_TEXT".."-5",
        "ERROR_INVALID_TABLE".."-6",
        "ERROR_INVALID_VALUE".."-7",
        "ERROR_INVALID_DIAGNOSTIC".."-8",
        "ERROR_INVALID_LOOKUP".."-9",
        "ERROR_INVALID_ID".."-10",
        "ERROR_INVALID_CFG".."-11",
        "ERROR_INVALID_LAYOUT".."-12",
        "ERROR_INVALID_CAPABILITY".."-13",
        "ERROR_INVALID_DATA".."-14",
        "ERROR_MISSING_EXTENSION".."-15",
        "ERROR_WRONG_VERSION".."-16",
        "ERROR_FNVAR".."-17"
    )

    spv_message_level_t.values(
        "MSG_FATAL".."0",
        "MSG_INTERNAL_ERROR",
        "MSG_ERROR",
        "MSG_WARNING",
        "MSG_INFO",
        "MSG_DEBUG"
    )

    spv_endianness_t.values(
        "ENDIANNESS_LITTLE".."0",
        "ENDIANNESS_BIG"
    )

    spv_operand_type_t.values(
        "OPERAND_TYPE_NONE".."0",
        "OPERAND_TYPE_ID",
        "OPERAND_TYPE_TYPE_ID",
        "OPERAND_TYPE_RESULT_ID",
        "OPERAND_TYPE_MEMORY_SEMANTICS_ID",
        "OPERAND_TYPE_SCOPE_ID",
        "OPERAND_TYPE_LITERAL_INTEGER",
        "OPERAND_TYPE_EXTENSION_INSTRUCTION_NUMBER",
        "OPERAND_TYPE_SPEC_CONSTANT_OP_NUMBER",
        "OPERAND_TYPE_TYPED_LITERAL_NUMBER",
        "OPERAND_TYPE_LITERAL_FLOAT",
        "OPERAND_TYPE_LITERAL_STRING",
        "OPERAND_TYPE_SOURCE_LANGUAGE",
        "OPERAND_TYPE_EXECUTION_MODEL",
        "OPERAND_TYPE_ADDRESSING_MODEL",
        "OPERAND_TYPE_MEMORY_MODEL",
        "OPERAND_TYPE_EXECUTION_MODE",
        "OPERAND_TYPE_STORAGE_CLASS",
        "OPERAND_TYPE_DIMENSIONALITY",
        "OPERAND_TYPE_SAMPLER_ADDRESSING_MODE",
        "OPERAND_TYPE_SAMPLER_FILTER_MODE",
        "OPERAND_TYPE_SAMPLER_IMAGE_FORMAT",
        "OPERAND_TYPE_IMAGE_CHANNEL_ORDER",
        "OPERAND_TYPE_IMAGE_CHANNEL_DATA_TYPE",
        "OPERAND_TYPE_FP_ROUNDING_MODE",
        "OPERAND_TYPE_LINKAGE_TYPE",
        "OPERAND_TYPE_ACCESS_QUALIFIER",
        "OPERAND_TYPE_FUNCTION_PARAMETER_ATTRIBUTE",
        "OPERAND_TYPE_DECORATION",
        "OPERAND_TYPE_BUILT_IN",
        "OPERAND_TYPE_GROUP_OPERATION",
        "OPERAND_TYPE_KERNEL_ENQ_FLAGS",
        "OPERAND_TYPE_KERNEL_PROFILING_INFO",
        "OPERAND_TYPE_CAPABILITY",
        "OPERAND_TYPE_FPENCODING",
        "OPERAND_TYPE_IMAGE",
        "OPERAND_TYPE_FP_FAST_MATH_MODE",
        "OPERAND_TYPE_SELECTION_CONTROL",
        "OPERAND_TYPE_LOOP_CONTROL",
        "OPERAND_TYPE_FUNCTION_CONTROL",
        "OPERAND_TYPE_MEMORY_ACCESS",
        "OPERAND_TYPE_FRAGMENT_SHADING_RATE",
        "OPERAND_TYPE_OPTIONAL_ID",
        "OPERAND_TYPE_OPTIONAL_IMAGE",
        "OPERAND_TYPE_OPTIONAL_MEMORY_ACCESS",
        "OPERAND_TYPE_OPTIONAL_LITERAL_INTEGER",
        "OPERAND_TYPE_OPTIONAL_LITERAL_NUMBER",
        "OPERAND_TYPE_OPTIONAL_TYPED_LITERAL_INTEGER",
        "OPERAND_TYPE_OPTIONAL_LITERAL_STRING",
        "OPERAND_TYPE_OPTIONAL_ACCESS_QUALIFIER",
        "OPERAND_TYPE_OPTIONAL_CIV",
        "OPERAND_TYPE_OPTIONAL_FPENCODING",
        "OPERAND_TYPE_VARIABLE_ID",
        "OPERAND_TYPE_VARIABLE_LITERAL_INTEGER",
        "OPERAND_TYPE_VARIABLE_LITERAL_INTEGER_ID",
        "OPERAND_TYPE_VARIABLE_ID_LITERAL_INTEGER",
        "OPERAND_TYPE_DEBUG_INFO_FLAGS",
        "OPERAND_TYPE_DEBUG_BASE_TYPE_ATTRIBUTE_ENCODING",
        "OPERAND_TYPE_DEBUG_COMPOSITE_TYPE",
        "OPERAND_TYPE_DEBUG_TYPE_QUALIFIER",
        "OPERAND_TYPE_DEBUG_OPERATION",
        "OPERAND_TYPE_CLDEBUG100_DEBUG_INFO_FLAGS",
        "OPERAND_TYPE_CLDEBUG100_DEBUG_BASE_TYPE_ATTRIBUTE_ENCODING",
        "OPERAND_TYPE_CLDEBUG100_DEBUG_COMPOSITE_TYPE",
        "OPERAND_TYPE_CLDEBUG100_DEBUG_TYPE_QUALIFIER",
        "OPERAND_TYPE_CLDEBUG100_DEBUG_OPERATION",
        "OPERAND_TYPE_CLDEBUG100_DEBUG_IMPORTED_ENTITY",
        "OPERAND_TYPE_FPDENORM_MODE",
        "OPERAND_TYPE_FPOPERATION_MODE",
        "OPERAND_TYPE_QUANTIZATION_MODES",
        "OPERAND_TYPE_OVERFLOW_MODES",
        "OPERAND_TYPE_RAY_FLAGS",
        "OPERAND_TYPE_RAY_QUERY_INTERSECTION",
        "OPERAND_TYPE_RAY_QUERY_COMMITTED_INTERSECTION_TYPE",
        "OPERAND_TYPE_RAY_QUERY_CANDIDATE_INTERSECTION_TYPE",
        "OPERAND_TYPE_PACKED_VECTOR_FORMAT",
        "OPERAND_TYPE_OPTIONAL_PACKED_VECTOR_FORMAT",
        "OPERAND_TYPE_COOPERATIVE_MATRIX_OPERANDS",
        "OPERAND_TYPE_OPTIONAL_COOPERATIVE_MATRIX_OPERANDS",
        "OPERAND_TYPE_COOPERATIVE_MATRIX_LAYOUT",
        "OPERAND_TYPE_COOPERATIVE_MATRIX_USE",
        "OPERAND_TYPE_INITIALIZATION_MODE_QUALIFIER",
        "OPERAND_TYPE_HOST_ACCESS_QUALIFIER",
        "OPERAND_TYPE_LOAD_CACHE_CONTROL",
        "OPERAND_TYPE_STORE_CACHE_CONTROL",
        "OPERAND_TYPE_NAMED_MAXIMUM_NUMBER_OF_REGISTERS",
        "OPERAND_TYPE_RAW_ACCESS_CHAIN_OPERANDS",
        "OPERAND_TYPE_OPTIONAL_RAW_ACCESS_CHAIN_OPERANDS",
        "OPERAND_TYPE_TENSOR_CLAMP_MODE",
        "OPERAND_TYPE_COOPERATIVE_MATRIX_REDUCE",
        "OPERAND_TYPE_TENSOR_ADDRESSING_OPERANDS",
        "OPERAND_TYPE_MATRIX_MULTIPLY_ACCUMULATE_OPERANDS",
        "OPERAND_TYPE_OPTIONAL_MATRIX_MULTIPLY_ACCUMULATE_OPERANDS",
        "OPERAND_TYPE_COOPERATIVE_VECTOR_MATRIX_LAYOUT",
        "OPERAND_TYPE_COMPONENT_TYPE",
        "OPERAND_TYPE_KERNEL_PROPERTY_FLAGS",
        "OPERAND_TYPE_SHDEBUG100_BUILD_IDENTIFIER_FLAGS",
        "OPERAND_TYPE_SHDEBUG100_DEBUG_BASE_TYPE_ATTRIBUTE_ENCODING",
        "OPERAND_TYPE_SHDEBUG100_DEBUG_COMPOSITE_TYPE",
        "OPERAND_TYPE_SHDEBUG100_DEBUG_IMPORTED_ENTITY",
        "OPERAND_TYPE_SHDEBUG100_DEBUG_INFO_FLAGS",
        "OPERAND_TYPE_SHDEBUG100_DEBUG_OPERATION",
        "OPERAND_TYPE_SHDEBUG100_DEBUG_TYPE_QUALIFIER",
        "OPERAND_TYPE_TENSOR_OPERANDS",
        "OPERAND_TYPE_OPTIONAL_TENSOR_OPERANDS",
        "OPERAND_TYPE_OPTIONAL_CAPABILITY",
        "OPERAND_TYPE_VARIABLE_CAPABILITY",
        "OPERAND_TYPE_GATHER_MODES",
        "OPERAND_TYPE_NUM_OPERAND_TYPES"
    )

    spv_ext_inst_type_t.values(
        "EXT_INST_TYPE_NONE".."0",
        "EXT_INST_TYPE_GLSL_STD_450",
        "EXT_INST_TYPE_OPENCL_STD",
        "EXT_INST_TYPE_SPV_AMD_SHADER_EXPLICIT_VERTEX_PARAMETER",
        "EXT_INST_TYPE_SPV_AMD_SHADER_TRINARY_MINMAX",
        "EXT_INST_TYPE_SPV_AMD_GCN_SHADER",
        "EXT_INST_TYPE_SPV_AMD_SHADER_BALLOT",
        "EXT_INST_TYPE_DEBUGINFO",
        "EXT_INST_TYPE_OPENCL_DEBUGINFO_100",
        "EXT_INST_TYPE_NONSEMANTIC_CLSPVREFLECTION",
        "EXT_INST_TYPE_NONSEMANTIC_GRAPH_DEBUGINFO",
        "EXT_INST_TYPE_NONSEMANTIC_SHADER_DEBUGINFO_100",
        "EXT_INST_TYPE_NONSEMANTIC_VKSPREFLECTION",
        "EXT_INST_TYPE_TOSA_001000_1",
        "EXT_INST_TYPE_ARM_MOTION_ENGINE_100",
        "EXT_INST_TYPE_ARM_EXPERIMENTAL_ML_OPERATIONS",
        "EXT_INST_TYPE_NONSEMANTIC_DEBUGPRINTF",
        "EXT_INST_TYPE_NONSEMANTIC_UNKNOWN"
    )

    spv_number_kind_t.values(
        "NUMBER_NONE".."0",
        "NUMBER_UNSIGNED_INT",
        "NUMBER_SIGNED_INT",
        "NUMBER_FLOATING"
    )

    spv_fp_encoding_t.values(
        "FP_ENCODING_UNKNOWN".."0",
        "FP_ENCODING_IEEE754_BINARY16",
        "FP_ENCODING_IEEE754_BINARY32",
        "FP_ENCODING_IEEE754_BINARY64",
        "FP_ENCODING_BFLOAT16",
        "FP_ENCODING_FLOAT8_E4M3",
        "FP_ENCODING_FLOAT8_E5M2",
        "FP_ENCODING_FLOAT6_E2M3",
        "FP_ENCODING_FLOAT6_E3M2",
        "FP_ENCODING_FLOAT4_E2M1",
        "FP_ENCODING_FLOAT8_UNSIGNED_E8M0",
        "FP_ENCODING_MXINT8"
    )

    "spv_text_to_binary_options_t".enum(
        "TEXT_TO_BINARY_OPTION_NONE".."1 << 0",
        "TEXT_TO_BINARY_OPTION_PRESERVE_NUMERIC_IDS".."1 << 1"
    )

    "spv_binary_to_text_options_t".enum(
        "BINARY_TO_TEXT_OPTION_NONE".."1 << 0",
        "BINARY_TO_TEXT_OPTION_PRINT".."1 << 1",
        "BINARY_TO_TEXT_OPTION_COLOR".."1 << 2",
        "BINARY_TO_TEXT_OPTION_INDENT".."1 << 3",
        "BINARY_TO_TEXT_OPTION_SHOW_BYTE_OFFSET".."1 << 4",
        "BINARY_TO_TEXT_OPTION_NO_HEADER".."1 << 5",
        "BINARY_TO_TEXT_OPTION_FRIENDLY_NAMES".."1 << 6",
        "BINARY_TO_TEXT_OPTION_COMMENT".."1 << 7",
        "BINARY_TO_TEXT_OPTION_NESTED_INDENT".."1 << 8",
        "BINARY_TO_TEXT_OPTION_REORDER_BLOCKS".."1 << 9",
        "BINARY_TO_TEXT_OPTION_HANDLE_UNKNOWN_OPCODES".."1 << 10"
    )

    ints(
        "kDefaultMaxIdBound"..0x3FFFFF
    ).noPrefix()

    spv_target_env.values(
        "ENV_UNIVERSAL_1_0".."0",
        "ENV_VULKAN_1_0",
        "ENV_UNIVERSAL_1_1",
        "ENV_OPENCL_2_1",
        "ENV_OPENCL_2_2",
        "ENV_OPENGL_4_0",
        "ENV_OPENGL_4_1",
        "ENV_OPENGL_4_2",
        "ENV_OPENGL_4_3",
        "ENV_OPENGL_4_5",
        "ENV_UNIVERSAL_1_2",
        "ENV_OPENCL_1_2",
        "ENV_OPENCL_EMBEDDED_1_2",
        "ENV_OPENCL_2_0",
        "ENV_OPENCL_EMBEDDED_2_0",
        "ENV_OPENCL_EMBEDDED_2_1",
        "ENV_OPENCL_EMBEDDED_2_2",
        "ENV_UNIVERSAL_1_3",
        "ENV_VULKAN_1_1",
        "ENV_WEBGPU_0",
        "ENV_UNIVERSAL_1_4",
        "ENV_VULKAN_1_1_SPIRV_1_4",
        "ENV_UNIVERSAL_1_5",
        "ENV_VULKAN_1_2",
        "ENV_UNIVERSAL_1_6",
        "ENV_VULKAN_1_3",
        "ENV_VULKAN_1_4"
    )

    spv_validator_limit.values(
        "spv_validator_limit_max_struct_members".."0",
        "spv_validator_limit_max_struct_depth",
        "spv_validator_limit_max_local_variables",
        "spv_validator_limit_max_global_variables",
        "spv_validator_limit_max_switch_branches",
        "spv_validator_limit_max_function_args",
        "spv_validator_limit_max_control_flow_nesting_depth",
        "spv_validator_limit_max_access_chain_indexes",
        "spv_validator_limit_max_id_bound"
    ).noPrefix()

    charASCII.const.p(
        "SoftwareVersionString",

        void()
    )

    charASCII.const.p(
        "SoftwareVersionDetailsString",

        void()
    )

    charASCII.const.p(
        "TargetEnvDescription",

        spv_target_env("env")
    )

    bool(
        "ParseTargetEnv",

        charASCII.const.p("s"),
        Check(1)..spv_target_env.p("env")
    )

    bool(
        "ParseVulkanEnv",

        uint32_t("vulkan_ver"),
        uint32_t("spirv_ver"),
        Check(1)..spv_target_env.p("env")
    )

    spv_context(
        "ContextCreate",

        spv_target_env("env")
    )

    void(
        "ContextDestroy",

        spv_context("context")
    )

    spv_validator_options(
        "ValidatorOptionsCreate",

        void()
    )

    void(
        "ValidatorOptionsDestroy",

        spv_validator_options("options")
    )

    void(
        "ValidatorOptionsSetUniversalLimit",

        spv_validator_options("options"),
        spv_validator_limit("limit_type"),
        uint32_t("limit")
    )

    void(
        "ValidatorOptionsSetRelaxStoreStruct",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetRelaxLogicalPointer",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetBeforeHlslLegalization",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetRelaxBlockLayout",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetUniformBufferStandardLayout",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetScalarBlockLayout",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetWorkgroupScalarBlockLayout",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetSkipBlockLayout",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetAllowLocalSizeId",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetAllowOffsetTextureOperand",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetAllowVulkan32BitBitwise",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetFriendlyNames",

        spv_validator_options("options"),
        bool("val")
    )

    void(
        "ValidatorOptionsSetBufferDescriptorLayout",

        spv_validator_options("options"),
        uint32_t("size"),
        uint32_t("alignment")
    )

    void(
        "ValidatorOptionsSetImageDescriptorLayout",

        spv_validator_options("options"),
        uint32_t("size"),
        uint32_t("alignment")
    )

    void(
        "ValidatorOptionsSetSamplerDescriptorLayout",

        spv_validator_options("options"),
        uint32_t("size"),
        uint32_t("alignment")
    )

    void(
        "ValidatorOptionsSetTensorDescriptorLayout",

        spv_validator_options("options"),
        uint32_t("size"),
        uint32_t("alignment")
    )

    spv_optimizer_options(
        "OptimizerOptionsCreate",

        void()
    )

    void(
        "OptimizerOptionsDestroy",

        spv_optimizer_options("options")
    )

    void(
        "OptimizerOptionsSetRunValidator",

        spv_optimizer_options("options"),
        bool("val")
    )

    void(
        "OptimizerOptionsSetValidatorOptions",

        spv_optimizer_options("options"),
        spv_validator_options("val")
    )

    void(
        "OptimizerOptionsSetMaxIdBound",

        spv_optimizer_options("options"),
        uint32_t("val")
    )

    void(
        "OptimizerOptionsSetPreserveBindings",

        spv_optimizer_options("options"),
        bool("val")
    )

    void(
        "OptimizerOptionsSetPreserveSpecConstants",

        spv_optimizer_options("options"),
        bool("val")
    )

    spv_reducer_options(
        "ReducerOptionsCreate",

        void()
    )

    void(
        "ReducerOptionsDestroy",

        spv_reducer_options("options")
    )

    void(
        "ReducerOptionsSetStepLimit",

        spv_reducer_options("options"),
        uint32_t("step_limit")
    )

    void(
        "ReducerOptionsSetFailOnValidationError",

        spv_reducer_options("options"),
        bool("fail_on_validation_error")
    )

    void(
        "ReducerOptionsSetTargetFunction",

        spv_reducer_options("options"),
        uint32_t("target_function")
    )

    spv_fuzzer_options(
        "FuzzerOptionsCreate",

        void()
    )

    void(
        "FuzzerOptionsDestroy",

        spv_fuzzer_options("options")
    )

    void(
        "FuzzerOptionsEnableReplayValidation",

        spv_fuzzer_options("options")
    )

    void(
        "FuzzerOptionsSetRandomSeed",

        spv_fuzzer_options("options"),
        uint32_t("seed")
    )

    void(
        "FuzzerOptionsSetReplayRange",

        spv_fuzzer_options("options"),
        int32_t("replay_range")
    )

    void(
        "FuzzerOptionsSetShrinkerStepLimit",

        spv_fuzzer_options("options"),
        uint32_t("shrinker_step_limit")
    )

    void(
        "FuzzerOptionsEnableFuzzerPassValidation",

        spv_fuzzer_options("options")
    )

    void(
        "FuzzerOptionsEnableAllPasses",

        spv_fuzzer_options("options")
    )

    spv_result_t(
        "TextToBinary",

        spv_const_context.const("context"),
        charUTF8.const.p("text"),
        AutoSize("text")..size_t.const("length"),
        Check(1)..spv_binary.p("binary"),
        Check(1)..nullable..spv_diagnostic.p("diagnostic")
    )

    spv_result_t(
        "TextToBinaryWithOptions",

        spv_const_context.const("context"),
        charUTF8.const.p("text"),
        AutoSize("text")..size_t.const("length"),
        uint32_t("options"),
        Check(1)..spv_binary.p("binary"),
        Check(1)..nullable..spv_diagnostic.p("diagnostic")
    )

    void(
        "TextDestroy",

        nullable..spv_text("text")
    )

    spv_result_t(
        "BinaryToText",

        spv_const_context.const("context"),
        uint32_t.const.p("binary"),
        AutoSize("binary")..size_t.const("word_count"),
        uint32_t("options"),
        Check(1)..spv_text.p("text"),
        Check(1)..nullable..spv_diagnostic.p("diagnostic")
    )

    void(
        "BinaryDestroy",

        spv_binary("binary")
    )

    spv_result_t(
        "Validate",

        spv_const_context.const("context"),
        spv_const_binary.const("binary"),
        Check(1)..nullable..spv_diagnostic.p("diagnostic")
    )

    spv_result_t(
        "ValidateWithOptions",

        spv_const_context.const("context"),
        spv_const_validator_options.const("options"),
        spv_const_binary.const("binary"),
        Check(1)..nullable..spv_diagnostic.p("diagnostic")
    )

    spv_result_t(
        "ValidateBinary",

        spv_const_context.const("context"),
        uint32_t.const.p("words"),
        AutoSize("words")..size_t.const("num_words"),
        Check(1)..nullable..spv_diagnostic.p("diagnostic")
    )

    spv_diagnostic(
        "DiagnosticCreate",

        spv_position.const("position"),
        charUTF8.const.p("message")
    )

    void(
        "DiagnosticDestroy",

        spv_diagnostic("diagnostic")
    )

    spv_result_t(
        "DiagnosticPrint",

        spv_diagnostic.const("diagnostic")
    )

    charASCII.const.p(
        "OpcodeString",

        uint32_t.const("opcode")
    )

    spv_result_t(
        "BinaryParse",

        spv_const_context.const("context"),
        nullable..opaque_p("user_data"),
        uint32_t.const.p("words"),
        AutoSize("words")..size_t.const("num_words"),
        nullable..spv_parsed_header_fn_t("parse_header"),
        nullable..spv_parsed_instruction_fn_t("parse_instruction"),
        Check(1)..nullable..spv_diagnostic.p("diagnostic")
    )
}