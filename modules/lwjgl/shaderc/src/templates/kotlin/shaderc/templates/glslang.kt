/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package shaderc.templates

import shaderc.*
import org.lwjgl.generator.*

val glslang = "GLSLang".nativeClass(Module.SHADERC, prefix = "GLSLANG", prefixMethod = "glslang_", binding = simpleBinding(
    Module.SHADERC,
    libraryExpression = """Configuration.GLSLANG_LIBRARY_NAME, Shaderc::getLibrary"""
)) {
    glslang_stage_t.values(
        "STAGE_VERTEX".."0",
        "STAGE_TESSCONTROL",
        "STAGE_TESSEVALUATION",
        "STAGE_GEOMETRY",
        "STAGE_FRAGMENT",
        "STAGE_COMPUTE",
        "STAGE_RAYGEN",
        "STAGE_RAYGEN_NV".."GLSLANG_STAGE_RAYGEN",
        "STAGE_INTERSECT".."7",
        "STAGE_INTERSECT_NV".."GLSLANG_STAGE_INTERSECT",
        "STAGE_ANYHIT".."8",
        "STAGE_ANYHIT_NV".."GLSLANG_STAGE_ANYHIT",
        "STAGE_CLOSESTHIT".."9",
        "STAGE_CLOSESTHIT_NV".."GLSLANG_STAGE_CLOSESTHIT",
        "STAGE_MISS".."10",
        "STAGE_MISS_NV".."GLSLANG_STAGE_MISS",
        "STAGE_CALLABLE".."11",
        "STAGE_CALLABLE_NV".."GLSLANG_STAGE_CALLABLE",
        "STAGE_TASK".."12",
        "STAGE_TASK_NV".."GLSLANG_STAGE_TASK",
        "STAGE_MESH".."13",
        "STAGE_MESH_NV".."GLSLANG_STAGE_MESH"
    )

    glslang_stage_mask_t.values(
        "STAGE_VERTEX_MASK".."(1 << GLSLANG_STAGE_VERTEX)",
        "STAGE_TESSCONTROL_MASK".."(1 << GLSLANG_STAGE_TESSCONTROL)",
        "STAGE_TESSEVALUATION_MASK".."(1 << GLSLANG_STAGE_TESSEVALUATION)",
        "STAGE_GEOMETRY_MASK".."(1 << GLSLANG_STAGE_GEOMETRY)",
        "STAGE_FRAGMENT_MASK".."(1 << GLSLANG_STAGE_FRAGMENT)",
        "STAGE_COMPUTE_MASK".."(1 << GLSLANG_STAGE_COMPUTE)",
        "STAGE_RAYGEN_MASK".."(1 << GLSLANG_STAGE_RAYGEN)",
        "STAGE_RAYGEN_NV_MASK".."GLSLANG_STAGE_RAYGEN_MASK",
        "STAGE_INTERSECT_MASK".."(1 << GLSLANG_STAGE_INTERSECT)",
        "STAGE_INTERSECT_NV_MASK".."GLSLANG_STAGE_INTERSECT_MASK",
        "STAGE_ANYHIT_MASK".."(1 << GLSLANG_STAGE_ANYHIT)",
        "STAGE_ANYHIT_NV_MASK".."GLSLANG_STAGE_ANYHIT_MASK",
        "STAGE_CLOSESTHIT_MASK".."(1 << GLSLANG_STAGE_CLOSESTHIT)",
        "STAGE_CLOSESTHIT_NV_MASK".."GLSLANG_STAGE_CLOSESTHIT_MASK",
        "STAGE_MISS_MASK".."(1 << GLSLANG_STAGE_MISS)",
        "STAGE_MISS_NV_MASK".."GLSLANG_STAGE_MISS_MASK",
        "STAGE_CALLABLE_MASK".."(1 << GLSLANG_STAGE_CALLABLE)",
        "STAGE_CALLABLE_NV_MASK".."GLSLANG_STAGE_CALLABLE_MASK",
        "STAGE_TASK_MASK".."(1 << GLSLANG_STAGE_TASK)",
        "STAGE_TASK_NV_MASK".."GLSLANG_STAGE_TASK_MASK",
        "STAGE_MESH_MASK".."(1 << GLSLANG_STAGE_MESH)",
        "STAGE_MESH_NV_MASK".."GLSLANG_STAGE_MESH_MASK"
    )

    glslang_source_t.values(
        "SOURCE_NONE".."0",
        "SOURCE_GLSL",
        "SOURCE_HLSL"
    )

    glslang_client_t.values(
        "CLIENT_NONE".."0",
        "CLIENT_VULKAN",
        "CLIENT_OPENGL"
    )

    glslang_target_language_t.values(
        "TARGET_NONE".."0",
        "TARGET_SPV"
    )

    glslang_target_client_version_t.values(
        "TARGET_VULKAN_1_0".."(1 << 22)",
        "TARGET_VULKAN_1_1".."(1 << 22) | (1 << 12)",
        "TARGET_VULKAN_1_2".."(1 << 22) | (2 << 12)",
        "TARGET_VULKAN_1_3".."(1 << 22) | (3 << 12)",
        "TARGET_VULKAN_1_4".."(1 << 22) | (4 << 12)",
        "TARGET_OPENGL_450".."450"
    )

    glslang_target_language_version_t.values(
        "TARGET_SPV_1_0".."(1 << 16)",
        "TARGET_SPV_1_1".."(1 << 16) | (1 << 8)",
        "TARGET_SPV_1_2".."(1 << 16) | (2 << 8)",
        "TARGET_SPV_1_3".."(1 << 16) | (3 << 8)",
        "TARGET_SPV_1_4".."(1 << 16) | (4 << 8)",
        "TARGET_SPV_1_5".."(1 << 16) | (5 << 8)",
        "TARGET_SPV_1_6".."(1 << 16) | (6 << 8)"
    )

    glslang_executable_t.values(
        "EX_VERTEX_FRAGMENT".."0",
        "EX_FRAGMENT"
    )

    glslang_optimization_level_t.values(
        "OPT_NO_GENERATION".."0",
        "OPT_NONE",
        "OPT_SIMPLE",
        "OPT_FULL"
    )

    glslang_texture_sampler_transform_mode_t.values(
        "TEX_SAMP_TRANS_KEEP".."0",
        "TEX_SAMP_TRANS_UPGRADE_TEXTURE_REMOVE_SAMPLER"
    )

    glslang_messages_t.values(
        "MSG_DEFAULT_BIT".."0",
        "MSG_RELAXED_ERRORS_BIT".."(1 << 0)",
        "MSG_SUPPRESS_WARNINGS_BIT".."(1 << 1)",
        "MSG_AST_BIT".."(1 << 2)",
        "MSG_SPV_RULES_BIT".."(1 << 3)",
        "MSG_VULKAN_RULES_BIT".."(1 << 4)",
        "MSG_ONLY_PREPROCESSOR_BIT".."(1 << 5)",
        "MSG_READ_HLSL_BIT".."(1 << 6)",
        "MSG_CASCADING_ERRORS_BIT".."(1 << 7)",
        "MSG_KEEP_UNCALLED_BIT".."(1 << 8)",
        "MSG_HLSL_OFFSETS_BIT".."(1 << 9)",
        "MSG_DEBUG_INFO_BIT".."(1 << 10)",
        "MSG_HLSL_ENABLE_16BIT_TYPES_BIT".."(1 << 11)",
        "MSG_HLSL_LEGALIZATION_BIT".."(1 << 12)",
        "MSG_HLSL_DX9_COMPATIBLE_BIT".."(1 << 13)",
        "MSG_BUILTIN_SYMBOL_TABLE_BIT".."(1 << 14)",
        "MSG_ENHANCED".."(1 << 15)",
        "MSG_ABSOLUTE_PATH".."(1 << 16)",
        "MSG_DISPLAY_ERROR_COLUMN".."(1 << 17)",
        "MSG_LINK_TIME_OPTIMIZATION_BIT".."(1 << 18)",
        "MSG_VALIDATE_CROSS_STAGE_IO_BIT".."(1 << 19)",
        "MSG_RELAX_SET_BINDING_LIMITS_BIT".."(1 << 20)"
    )

    glslang_reflection_options_t.values(
        "REFLECTION_DEFAULT_BIT".."0",
        "REFLECTION_STRICT_ARRAY_SUFFIX_BIT".."(1 << 0)",
        "REFLECTION_BASIC_ARRAY_SUFFIX_BIT".."(1 << 1)",
        "REFLECTION_INTERMEDIATE_IOO_BIT".."(1 << 2)",
        "REFLECTION_SEPARATE_BUFFERS_BIT".."(1 << 3)",
        "REFLECTION_ALL_BLOCK_VARIABLES_BIT".."(1 << 4)",
        "REFLECTION_UNWRAP_IO_BLOCKS_BIT".."(1 << 5)",
        "REFLECTION_ALL_IO_VARIABLES_BIT".."(1 << 6)",
        "REFLECTION_SHARED_STD140_SSBO_BIT".."(1 << 7)",
        "REFLECTION_SHARED_STD140_UBO_BIT".."(1 << 8)"
    )

    glslang_profile_t.values(
        "BAD_PROFILE".."0",
        "NO_PROFILE".."(1 << 0)",
        "CORE_PROFILE".."(1 << 1)",
        "COMPATIBILITY_PROFILE".."(1 << 2)",
        "ES_PROFILE".."(1 << 3)"
    )

    glslang_shader_options_t.values(
        "SHADER_DEFAULT_BIT".."0",
        "SHADER_AUTO_MAP_BINDINGS".."(1 << 0)",
        "SHADER_AUTO_MAP_LOCATIONS".."(1 << 1)",
        "SHADER_VULKAN_RULES_RELAXED".."(1 << 2)",
        "SHADER_BINDINGS_PER_RESOURCE_TYPE".."(1 << 3)"
    )

    glslang_resource_type_t.values(
        "RESOURCE_TYPE_SAMPLER".."0",
        "RESOURCE_TYPE_TEXTURE",
        "RESOURCE_TYPE_IMAGE",
        "RESOURCE_TYPE_UBO",
        "RESOURCE_TYPE_SSBO",
        "RESOURCE_TYPE_UAV",
        "RESOURCE_TYPE_COMBINED_SAMPLER",
        "RESOURCE_TYPE_AS",
        "RESOURCE_TYPE_TENSOR"
    )

    void(
        "get_version",

        glslang_version_t.p("version")
    )

    intb(
        "initialize_process",

        void()
    )

    void(
        "finalize_process",

        void()
    )

    glslang_shader_t.p(
        "shader_create",

        glslang_input_t.const.p("input")
    )

    void(
        "shader_delete",

        glslang_shader_t.p("shader")
    )

    void(
        "shader_set_preamble",

        glslang_shader_t.p("shader"),
        charUTF8.const.p("s")
    )

    void(
        "shader_set_source_entry_point",

        glslang_shader_t.p("shader"),
        charUTF8.const.p("s")
    )

    void(
        "shader_set_entry_point",

        glslang_shader_t.p("shader"),
        charUTF8.const.p("s")
    )

    void(
        "shader_set_invert_y",

        glslang_shader_t.p("shader"),
        bool("y")
    )

    void(
        "shader_shift_binding",

        glslang_shader_t.p("shader"),
        glslang_resource_type_t("res"),
        unsigned_int("base")
    )

    void(
        "shader_shift_binding_for_set",

        glslang_shader_t.p("shader"),
        glslang_resource_type_t("res"),
        unsigned_int("base"),
        unsigned_int("set")
    )

    void(
        "shader_set_options",

        glslang_shader_t.p("shader"),
        int("options")
    )

    void(
        "shader_set_glsl_version",

        glslang_shader_t.p("shader"),
        int("version")
    )

    void(
        "shader_set_default_uniform_block_set_and_binding",

        glslang_shader_t.p("shader"),
        unsigned_int("set"),
        unsigned_int("binding")
    )

    void(
        "shader_set_default_uniform_block_name",

        glslang_shader_t.p("shader"),
        charUTF8.const.p("name")
    )

    void(
        "shader_set_resource_set_binding",

        glslang_shader_t.p("shader"),
        charUTF8.const.p.const.p("bindings"),
        AutoSize("bindings")..unsigned_int("num_bindings")
    )

    intb(
        "shader_preprocess",

        glslang_shader_t.p("shader"),
        glslang_input_t.const.p("input")
    )

    intb(
        "shader_parse",

        glslang_shader_t.p("shader"),
        glslang_input_t.const.p("input")
    )

    charUTF8.const.p(
        "shader_get_preprocessed_code",

        glslang_shader_t.p("shader")
    )

    void(
        "shader_set_preprocessed_code",

        glslang_shader_t.p("shader"),
        charUTF8.const.p("code")
    )

    charUTF8.const.p(
        "shader_get_info_log",

        glslang_shader_t.p("shader")
    )

    charUTF8.const.p(
        "shader_get_info_debug_log",

        glslang_shader_t.p("shader")
    )

    glslang_program_t.p(
        "program_create",

        void()
    )

    void(
        "program_delete",

        glslang_program_t.p("program")
    )

    void(
        "program_add_shader",

        glslang_program_t.p("program"),
        glslang_shader_t.p("shader")
    )

    intb(
        "program_link",

        glslang_program_t.p("program"),
        int("messages")
    )

    void(
        "program_add_source_text",

        glslang_program_t.p("program"),
        glslang_stage_t("stage"),
        charUTF8.const.p("text"),
        AutoSize("text")..size_t("len")
    )

    void(
        "program_set_source_file",

        glslang_program_t.p("program"),
        glslang_stage_t("stage"),
        charUTF8.const.p("file")
    )

    intb(
        "program_map_io",

        glslang_program_t.p("program")
    )

    intb(
        "program_map_io_with_resolver_and_mapper",

        glslang_program_t.p("program"),
        glslang_resolver_t.p("resolver"),
        glslang_mapper_t.p("mapper")
    )

    void(
        "program_SPIRV_generate",

        glslang_program_t.p("program"),
        glslang_stage_t("stage")
    )

    void(
        "program_SPIRV_generate_with_options",

        glslang_program_t.p("program"),
        glslang_stage_t("stage"),
        glslang_spv_options_t.p("spv_options")
    )

    size_t(
        "program_SPIRV_get_size",

        glslang_program_t.p("program")
    )

    void(
        "program_SPIRV_get",

        glslang_program_t.p("program"),
        Check("glslang_program_SPIRV_get_size(program)", debug = true)..unsigned_int.p("out")
    )

    MapPointer("(int)glslang_program_SPIRV_get_size(program)")..unsigned_int.p(
        "program_SPIRV_get_ptr",

        glslang_program_t.p("program")
    )

    charUTF8.const.p(
        "program_SPIRV_get_messages",

        glslang_program_t.p("program")
    )

    charUTF8.const.p(
        "program_get_info_log",

        glslang_program_t.p("program")
    )

    charUTF8.const.p(
        "program_get_info_debug_log",

        glslang_program_t.p("program")
    )

    glslang_mapper_t.p(
        "glsl_mapper_create",

        void()
    )

    void(
        "glsl_mapper_delete",

        glslang_mapper_t.p("mapper")
    )

    glslang_resolver_t.p(
        "glsl_resolver_create",

        glslang_program_t.p("program"),
        glslang_stage_t("stage")
    )

    void(
        "glsl_resolver_delete",

        glslang_resolver_t.p("resolver")
    )
}