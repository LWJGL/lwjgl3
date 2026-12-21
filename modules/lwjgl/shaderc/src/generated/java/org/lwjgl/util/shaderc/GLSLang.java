/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.shaderc;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLSLang {

    private static final SharedLibrary SHADERC = Library.loadNative(GLSLang.class, "org.lwjgl.shaderc", Configuration.GLSLANG_LIBRARY_NAME, Shaderc::getLibrary);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(SHADERC, Shaderc.LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("glslang_")
    public interface Binding {
        void get_version(@FFMPointer long version);
        @FFMBooleanInt boolean initialize_process();
        void finalize_process();
        @FFMPointer long shader_create(@FFMPointer long input);
        void shader_delete(@FFMPointer long shader);
        void shader_set_preamble(@FFMPointer long shader, @FFMPointer long s);
        void shader_set_source_entry_point(@FFMPointer long shader, @FFMPointer long s);
        void shader_set_entry_point(@FFMPointer long shader, @FFMPointer long s);
        void shader_set_invert_y(@FFMPointer long shader, boolean y);
        void shader_shift_binding(@FFMPointer long shader, @FFMUnsigned int res, @FFMUnsigned int base);
        void shader_shift_binding_for_set(@FFMPointer long shader, @FFMUnsigned int res, @FFMUnsigned int base, @FFMUnsigned int set);
        void shader_set_options(@FFMPointer long shader, int options);
        void shader_set_glsl_version(@FFMPointer long shader, int version);
        void shader_set_default_uniform_block_set_and_binding(@FFMPointer long shader, @FFMUnsigned int set, @FFMUnsigned int binding);
        void shader_set_default_uniform_block_name(@FFMPointer long shader, @FFMPointer long name);
        void shader_set_resource_set_binding(@FFMPointer long shader, @FFMPointer long bindings, @FFMUnsigned int num_bindings);
        @FFMBooleanInt boolean shader_preprocess(@FFMPointer long shader, @FFMPointer long input);
        @FFMBooleanInt boolean shader_parse(@FFMPointer long shader, @FFMPointer long input);
        @FFMPointer long shader_get_preprocessed_code(@FFMPointer long shader);
        void shader_set_preprocessed_code(@FFMPointer long shader, @FFMPointer long code);
        @FFMPointer long shader_get_info_log(@FFMPointer long shader);
        @FFMPointer long shader_get_info_debug_log(@FFMPointer long shader);
        @FFMPointer long program_create();
        void program_delete(@FFMPointer long program);
        void program_add_shader(@FFMPointer long program, @FFMPointer long shader);
        @FFMBooleanInt boolean program_link(@FFMPointer long program, int messages);
        void program_add_source_text(@FFMPointer long program, @FFMUnsigned int stage, @FFMPointer long text, long len);
        void program_set_source_file(@FFMPointer long program, @FFMUnsigned int stage, @FFMPointer long file);
        @FFMBooleanInt boolean program_map_io(@FFMPointer long program);
        @FFMBooleanInt boolean program_map_io_with_resolver_and_mapper(@FFMPointer long program, @FFMPointer long resolver, @FFMPointer long mapper);
        void program_SPIRV_generate(@FFMPointer long program, @FFMUnsigned int stage);
        void program_SPIRV_generate_with_options(@FFMPointer long program, @FFMUnsigned int stage, @FFMPointer long spv_options);
        long program_SPIRV_get_size(@FFMPointer long program);
        void program_SPIRV_get(@FFMPointer long program, @FFMPointer long out);
        @FFMPointer long program_SPIRV_get_ptr(@FFMPointer long program);
        @FFMPointer long program_SPIRV_get_messages(@FFMPointer long program);
        @FFMPointer long program_get_info_log(@FFMPointer long program);
        @FFMPointer long program_get_info_debug_log(@FFMPointer long program);
        @FFMPointer long glsl_mapper_create();
        void glsl_mapper_delete(@FFMPointer long mapper);
        @FFMPointer long glsl_resolver_create(@FFMPointer long program, @FFMUnsigned int stage);
        void glsl_resolver_delete(@FFMPointer long resolver);
    }

    /** Returns the shaderc {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return SHADERC;
    }

    public static final int
        GLSLANG_STAGE_VERTEX         = 0,
        GLSLANG_STAGE_TESSCONTROL    = 1,
        GLSLANG_STAGE_TESSEVALUATION = 2,
        GLSLANG_STAGE_GEOMETRY       = 3,
        GLSLANG_STAGE_FRAGMENT       = 4,
        GLSLANG_STAGE_COMPUTE        = 5,
        GLSLANG_STAGE_RAYGEN         = 6,
        GLSLANG_STAGE_RAYGEN_NV      = GLSLANG_STAGE_RAYGEN,
        GLSLANG_STAGE_INTERSECT      = 7,
        GLSLANG_STAGE_INTERSECT_NV   = GLSLANG_STAGE_INTERSECT,
        GLSLANG_STAGE_ANYHIT         = 8,
        GLSLANG_STAGE_ANYHIT_NV      = GLSLANG_STAGE_ANYHIT,
        GLSLANG_STAGE_CLOSESTHIT     = 9,
        GLSLANG_STAGE_CLOSESTHIT_NV  = GLSLANG_STAGE_CLOSESTHIT,
        GLSLANG_STAGE_MISS           = 10,
        GLSLANG_STAGE_MISS_NV        = GLSLANG_STAGE_MISS,
        GLSLANG_STAGE_CALLABLE       = 11,
        GLSLANG_STAGE_CALLABLE_NV    = GLSLANG_STAGE_CALLABLE,
        GLSLANG_STAGE_TASK           = 12,
        GLSLANG_STAGE_TASK_NV        = GLSLANG_STAGE_TASK,
        GLSLANG_STAGE_MESH           = 13,
        GLSLANG_STAGE_MESH_NV        = GLSLANG_STAGE_MESH;

    public static final int
        GLSLANG_STAGE_VERTEX_MASK         = (1 << GLSLANG_STAGE_VERTEX),
        GLSLANG_STAGE_TESSCONTROL_MASK    = (1 << GLSLANG_STAGE_TESSCONTROL),
        GLSLANG_STAGE_TESSEVALUATION_MASK = (1 << GLSLANG_STAGE_TESSEVALUATION),
        GLSLANG_STAGE_GEOMETRY_MASK       = (1 << GLSLANG_STAGE_GEOMETRY),
        GLSLANG_STAGE_FRAGMENT_MASK       = (1 << GLSLANG_STAGE_FRAGMENT),
        GLSLANG_STAGE_COMPUTE_MASK        = (1 << GLSLANG_STAGE_COMPUTE),
        GLSLANG_STAGE_RAYGEN_MASK         = (1 << GLSLANG_STAGE_RAYGEN),
        GLSLANG_STAGE_RAYGEN_NV_MASK      = GLSLANG_STAGE_RAYGEN_MASK,
        GLSLANG_STAGE_INTERSECT_MASK      = (1 << GLSLANG_STAGE_INTERSECT),
        GLSLANG_STAGE_INTERSECT_NV_MASK   = GLSLANG_STAGE_INTERSECT_MASK,
        GLSLANG_STAGE_ANYHIT_MASK         = (1 << GLSLANG_STAGE_ANYHIT),
        GLSLANG_STAGE_ANYHIT_NV_MASK      = GLSLANG_STAGE_ANYHIT_MASK,
        GLSLANG_STAGE_CLOSESTHIT_MASK     = (1 << GLSLANG_STAGE_CLOSESTHIT),
        GLSLANG_STAGE_CLOSESTHIT_NV_MASK  = GLSLANG_STAGE_CLOSESTHIT_MASK,
        GLSLANG_STAGE_MISS_MASK           = (1 << GLSLANG_STAGE_MISS),
        GLSLANG_STAGE_MISS_NV_MASK        = GLSLANG_STAGE_MISS_MASK,
        GLSLANG_STAGE_CALLABLE_MASK       = (1 << GLSLANG_STAGE_CALLABLE),
        GLSLANG_STAGE_CALLABLE_NV_MASK    = GLSLANG_STAGE_CALLABLE_MASK,
        GLSLANG_STAGE_TASK_MASK           = (1 << GLSLANG_STAGE_TASK),
        GLSLANG_STAGE_TASK_NV_MASK        = GLSLANG_STAGE_TASK_MASK,
        GLSLANG_STAGE_MESH_MASK           = (1 << GLSLANG_STAGE_MESH),
        GLSLANG_STAGE_MESH_NV_MASK        = GLSLANG_STAGE_MESH_MASK;

    public static final int
        GLSLANG_SOURCE_NONE = 0,
        GLSLANG_SOURCE_GLSL = 1,
        GLSLANG_SOURCE_HLSL = 2;

    public static final int
        GLSLANG_CLIENT_NONE   = 0,
        GLSLANG_CLIENT_VULKAN = 1,
        GLSLANG_CLIENT_OPENGL = 2;

    public static final int
        GLSLANG_TARGET_NONE = 0,
        GLSLANG_TARGET_SPV  = 1;

    public static final int
        GLSLANG_TARGET_VULKAN_1_0 = (1 << 22),
        GLSLANG_TARGET_VULKAN_1_1 = (1 << 22) | (1 << 12),
        GLSLANG_TARGET_VULKAN_1_2 = (1 << 22) | (2 << 12),
        GLSLANG_TARGET_VULKAN_1_3 = (1 << 22) | (3 << 12),
        GLSLANG_TARGET_VULKAN_1_4 = (1 << 22) | (4 << 12),
        GLSLANG_TARGET_OPENGL_450 = 450;

    public static final int
        GLSLANG_TARGET_SPV_1_0 = (1 << 16),
        GLSLANG_TARGET_SPV_1_1 = (1 << 16) | (1 << 8),
        GLSLANG_TARGET_SPV_1_2 = (1 << 16) | (2 << 8),
        GLSLANG_TARGET_SPV_1_3 = (1 << 16) | (3 << 8),
        GLSLANG_TARGET_SPV_1_4 = (1 << 16) | (4 << 8),
        GLSLANG_TARGET_SPV_1_5 = (1 << 16) | (5 << 8),
        GLSLANG_TARGET_SPV_1_6 = (1 << 16) | (6 << 8);

    public static final int
        GLSLANG_EX_VERTEX_FRAGMENT = 0,
        GLSLANG_EX_FRAGMENT        = 1;

    public static final int
        GLSLANG_OPT_NO_GENERATION = 0,
        GLSLANG_OPT_NONE          = 1,
        GLSLANG_OPT_SIMPLE        = 2,
        GLSLANG_OPT_FULL          = 3;

    public static final int
        GLSLANG_TEX_SAMP_TRANS_KEEP                           = 0,
        GLSLANG_TEX_SAMP_TRANS_UPGRADE_TEXTURE_REMOVE_SAMPLER = 1;

    public static final int
        GLSLANG_MSG_DEFAULT_BIT                  = 0,
        GLSLANG_MSG_RELAXED_ERRORS_BIT           = (1 << 0),
        GLSLANG_MSG_SUPPRESS_WARNINGS_BIT        = (1 << 1),
        GLSLANG_MSG_AST_BIT                      = (1 << 2),
        GLSLANG_MSG_SPV_RULES_BIT                = (1 << 3),
        GLSLANG_MSG_VULKAN_RULES_BIT             = (1 << 4),
        GLSLANG_MSG_ONLY_PREPROCESSOR_BIT        = (1 << 5),
        GLSLANG_MSG_READ_HLSL_BIT                = (1 << 6),
        GLSLANG_MSG_CASCADING_ERRORS_BIT         = (1 << 7),
        GLSLANG_MSG_KEEP_UNCALLED_BIT            = (1 << 8),
        GLSLANG_MSG_HLSL_OFFSETS_BIT             = (1 << 9),
        GLSLANG_MSG_DEBUG_INFO_BIT               = (1 << 10),
        GLSLANG_MSG_HLSL_ENABLE_16BIT_TYPES_BIT  = (1 << 11),
        GLSLANG_MSG_HLSL_LEGALIZATION_BIT        = (1 << 12),
        GLSLANG_MSG_HLSL_DX9_COMPATIBLE_BIT      = (1 << 13),
        GLSLANG_MSG_BUILTIN_SYMBOL_TABLE_BIT     = (1 << 14),
        GLSLANG_MSG_ENHANCED                     = (1 << 15),
        GLSLANG_MSG_ABSOLUTE_PATH                = (1 << 16),
        GLSLANG_MSG_DISPLAY_ERROR_COLUMN         = (1 << 17),
        GLSLANG_MSG_LINK_TIME_OPTIMIZATION_BIT   = (1 << 18),
        GLSLANG_MSG_VALIDATE_CROSS_STAGE_IO_BIT  = (1 << 19),
        GLSLANG_MSG_RELAX_SET_BINDING_LIMITS_BIT = (1 << 20);

    public static final int
        GLSLANG_REFLECTION_DEFAULT_BIT             = 0,
        GLSLANG_REFLECTION_STRICT_ARRAY_SUFFIX_BIT = (1 << 0),
        GLSLANG_REFLECTION_BASIC_ARRAY_SUFFIX_BIT  = (1 << 1),
        GLSLANG_REFLECTION_INTERMEDIATE_IOO_BIT    = (1 << 2),
        GLSLANG_REFLECTION_SEPARATE_BUFFERS_BIT    = (1 << 3),
        GLSLANG_REFLECTION_ALL_BLOCK_VARIABLES_BIT = (1 << 4),
        GLSLANG_REFLECTION_UNWRAP_IO_BLOCKS_BIT    = (1 << 5),
        GLSLANG_REFLECTION_ALL_IO_VARIABLES_BIT    = (1 << 6),
        GLSLANG_REFLECTION_SHARED_STD140_SSBO_BIT  = (1 << 7),
        GLSLANG_REFLECTION_SHARED_STD140_UBO_BIT   = (1 << 8);

    public static final int
        GLSLANG_BAD_PROFILE           = 0,
        GLSLANG_NO_PROFILE            = (1 << 0),
        GLSLANG_CORE_PROFILE          = (1 << 1),
        GLSLANG_COMPATIBILITY_PROFILE = (1 << 2),
        GLSLANG_ES_PROFILE            = (1 << 3);

    public static final int
        GLSLANG_SHADER_DEFAULT_BIT                = 0,
        GLSLANG_SHADER_AUTO_MAP_BINDINGS          = (1 << 0),
        GLSLANG_SHADER_AUTO_MAP_LOCATIONS         = (1 << 1),
        GLSLANG_SHADER_VULKAN_RULES_RELAXED       = (1 << 2),
        GLSLANG_SHADER_BINDINGS_PER_RESOURCE_TYPE = (1 << 3);

    public static final int
        GLSLANG_RESOURCE_TYPE_SAMPLER          = 0,
        GLSLANG_RESOURCE_TYPE_TEXTURE          = 1,
        GLSLANG_RESOURCE_TYPE_IMAGE            = 2,
        GLSLANG_RESOURCE_TYPE_UBO              = 3,
        GLSLANG_RESOURCE_TYPE_SSBO             = 4,
        GLSLANG_RESOURCE_TYPE_UAV              = 5,
        GLSLANG_RESOURCE_TYPE_COMBINED_SAMPLER = 6,
        GLSLANG_RESOURCE_TYPE_AS               = 7,
        GLSLANG_RESOURCE_TYPE_TENSOR           = 8;

    protected GLSLang() {
        throw new UnsupportedOperationException();
    }

    // --- [ glslang_get_version ] ---

    /** {@code void glslang_get_version(glslang_version_t * version)} */
    public static void glslang_get_version(@NativeType("glslang_version_t *") GLSLangVersion version) {
        $.get_version(version.address());
    }

    // --- [ glslang_initialize_process ] ---

    /** {@code int glslang_initialize_process(void)} */
    public static @NativeType("int") boolean glslang_initialize_process() {
        return $.initialize_process();
    }

    // --- [ glslang_finalize_process ] ---

    /** {@code void glslang_finalize_process(void)} */
    public static void glslang_finalize_process() {
        $.finalize_process();
    }

    // --- [ glslang_shader_create ] ---

    /** {@code glslang_shader_t * glslang_shader_create(glslang_input_t const * input)} */
    public static @NativeType("glslang_shader_t *") long glslang_shader_create(@NativeType("glslang_input_t const *") GLSLangInput input) {
        return $.shader_create(input.address());
    }

    // --- [ glslang_shader_delete ] ---

    /** {@code void glslang_shader_delete(glslang_shader_t * shader)} */
    public static void glslang_shader_delete(@NativeType("glslang_shader_t *") long shader) {
        $.shader_delete(shader);
    }

    // --- [ glslang_shader_set_preamble ] ---

    /** {@code void glslang_shader_set_preamble(glslang_shader_t * shader, char const * s)} */
    public static void glslang_shader_set_preamble(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") ByteBuffer s) {
        if (CHECKS) {
            checkNT1(s);
        }
        $.shader_set_preamble(shader, memAddress(s));
    }

    /** {@code void glslang_shader_set_preamble(glslang_shader_t * shader, char const * s)} */
    public static void glslang_shader_set_preamble(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") CharSequence s) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(s, true);
            var sEncoded = stack.getPointerAddress();
            $.shader_set_preamble(shader, sEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glslang_shader_set_source_entry_point ] ---

    /** {@code void glslang_shader_set_source_entry_point(glslang_shader_t * shader, char const * s)} */
    public static void glslang_shader_set_source_entry_point(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") ByteBuffer s) {
        if (CHECKS) {
            checkNT1(s);
        }
        $.shader_set_source_entry_point(shader, memAddress(s));
    }

    /** {@code void glslang_shader_set_source_entry_point(glslang_shader_t * shader, char const * s)} */
    public static void glslang_shader_set_source_entry_point(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") CharSequence s) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(s, true);
            var sEncoded = stack.getPointerAddress();
            $.shader_set_source_entry_point(shader, sEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glslang_shader_set_entry_point ] ---

    /** {@code void glslang_shader_set_entry_point(glslang_shader_t * shader, char const * s)} */
    public static void glslang_shader_set_entry_point(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") ByteBuffer s) {
        if (CHECKS) {
            checkNT1(s);
        }
        $.shader_set_entry_point(shader, memAddress(s));
    }

    /** {@code void glslang_shader_set_entry_point(glslang_shader_t * shader, char const * s)} */
    public static void glslang_shader_set_entry_point(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") CharSequence s) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(s, true);
            var sEncoded = stack.getPointerAddress();
            $.shader_set_entry_point(shader, sEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glslang_shader_set_invert_y ] ---

    /** {@code void glslang_shader_set_invert_y(glslang_shader_t * shader, bool y)} */
    public static void glslang_shader_set_invert_y(@NativeType("glslang_shader_t *") long shader, @NativeType("bool") boolean y) {
        $.shader_set_invert_y(shader, y);
    }

    // --- [ glslang_shader_shift_binding ] ---

    /** {@code void glslang_shader_shift_binding(glslang_shader_t * shader, glslang_resource_type_t res, unsigned int base)} */
    public static void glslang_shader_shift_binding(@NativeType("glslang_shader_t *") long shader, @NativeType("glslang_resource_type_t") int res, @NativeType("unsigned int") int base) {
        $.shader_shift_binding(shader, res, base);
    }

    // --- [ glslang_shader_shift_binding_for_set ] ---

    /** {@code void glslang_shader_shift_binding_for_set(glslang_shader_t * shader, glslang_resource_type_t res, unsigned int base, unsigned int set)} */
    public static void glslang_shader_shift_binding_for_set(@NativeType("glslang_shader_t *") long shader, @NativeType("glslang_resource_type_t") int res, @NativeType("unsigned int") int base, @NativeType("unsigned int") int set) {
        $.shader_shift_binding_for_set(shader, res, base, set);
    }

    // --- [ glslang_shader_set_options ] ---

    /** {@code void glslang_shader_set_options(glslang_shader_t * shader, int options)} */
    public static void glslang_shader_set_options(@NativeType("glslang_shader_t *") long shader, int options) {
        $.shader_set_options(shader, options);
    }

    // --- [ glslang_shader_set_glsl_version ] ---

    /** {@code void glslang_shader_set_glsl_version(glslang_shader_t * shader, int version)} */
    public static void glslang_shader_set_glsl_version(@NativeType("glslang_shader_t *") long shader, int version) {
        $.shader_set_glsl_version(shader, version);
    }

    // --- [ glslang_shader_set_default_uniform_block_set_and_binding ] ---

    /** {@code void glslang_shader_set_default_uniform_block_set_and_binding(glslang_shader_t * shader, unsigned int set, unsigned int binding)} */
    public static void glslang_shader_set_default_uniform_block_set_and_binding(@NativeType("glslang_shader_t *") long shader, @NativeType("unsigned int") int set, @NativeType("unsigned int") int binding) {
        $.shader_set_default_uniform_block_set_and_binding(shader, set, binding);
    }

    // --- [ glslang_shader_set_default_uniform_block_name ] ---

    /** {@code void glslang_shader_set_default_uniform_block_name(glslang_shader_t * shader, char const * name)} */
    public static void glslang_shader_set_default_uniform_block_name(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        $.shader_set_default_uniform_block_name(shader, memAddress(name));
    }

    /** {@code void glslang_shader_set_default_uniform_block_name(glslang_shader_t * shader, char const * name)} */
    public static void glslang_shader_set_default_uniform_block_name(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.shader_set_default_uniform_block_name(shader, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glslang_shader_set_resource_set_binding ] ---

    /** {@code void glslang_shader_set_resource_set_binding(glslang_shader_t * shader, char const * const * bindings, unsigned int num_bindings)} */
    public static void glslang_shader_set_resource_set_binding(@NativeType("glslang_shader_t *") long shader, @NativeType("char const * const *") PointerBuffer bindings) {
        $.shader_set_resource_set_binding(shader, memAddress(bindings), bindings.remaining());
    }

    // --- [ glslang_shader_preprocess ] ---

    /** {@code int glslang_shader_preprocess(glslang_shader_t * shader, glslang_input_t const * input)} */
    public static @NativeType("int") boolean glslang_shader_preprocess(@NativeType("glslang_shader_t *") long shader, @NativeType("glslang_input_t const *") GLSLangInput input) {
        return $.shader_preprocess(shader, input.address());
    }

    // --- [ glslang_shader_parse ] ---

    /** {@code int glslang_shader_parse(glslang_shader_t * shader, glslang_input_t const * input)} */
    public static @NativeType("int") boolean glslang_shader_parse(@NativeType("glslang_shader_t *") long shader, @NativeType("glslang_input_t const *") GLSLangInput input) {
        return $.shader_parse(shader, input.address());
    }

    // --- [ glslang_shader_get_preprocessed_code ] ---

    /** {@code char const * glslang_shader_get_preprocessed_code(glslang_shader_t * shader)} */
    public static @Nullable @NativeType("char const *") String glslang_shader_get_preprocessed_code(@NativeType("glslang_shader_t *") long shader) {
        var __result = $.shader_get_preprocessed_code(shader);
        return memUTF8Safe(__result);
    }

    // --- [ glslang_shader_set_preprocessed_code ] ---

    /** {@code void glslang_shader_set_preprocessed_code(glslang_shader_t * shader, char const * code)} */
    public static void glslang_shader_set_preprocessed_code(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") ByteBuffer code) {
        if (CHECKS) {
            checkNT1(code);
        }
        $.shader_set_preprocessed_code(shader, memAddress(code));
    }

    /** {@code void glslang_shader_set_preprocessed_code(glslang_shader_t * shader, char const * code)} */
    public static void glslang_shader_set_preprocessed_code(@NativeType("glslang_shader_t *") long shader, @NativeType("char const *") CharSequence code) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(code, true);
            var codeEncoded = stack.getPointerAddress();
            $.shader_set_preprocessed_code(shader, codeEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glslang_shader_get_info_log ] ---

    /** {@code char const * glslang_shader_get_info_log(glslang_shader_t * shader)} */
    public static @Nullable @NativeType("char const *") String glslang_shader_get_info_log(@NativeType("glslang_shader_t *") long shader) {
        var __result = $.shader_get_info_log(shader);
        return memUTF8Safe(__result);
    }

    // --- [ glslang_shader_get_info_debug_log ] ---

    /** {@code char const * glslang_shader_get_info_debug_log(glslang_shader_t * shader)} */
    public static @Nullable @NativeType("char const *") String glslang_shader_get_info_debug_log(@NativeType("glslang_shader_t *") long shader) {
        var __result = $.shader_get_info_debug_log(shader);
        return memUTF8Safe(__result);
    }

    // --- [ glslang_program_create ] ---

    /** {@code glslang_program_t * glslang_program_create(void)} */
    public static @NativeType("glslang_program_t *") long glslang_program_create() {
        return $.program_create();
    }

    // --- [ glslang_program_delete ] ---

    /** {@code void glslang_program_delete(glslang_program_t * program)} */
    public static void glslang_program_delete(@NativeType("glslang_program_t *") long program) {
        $.program_delete(program);
    }

    // --- [ glslang_program_add_shader ] ---

    /** {@code void glslang_program_add_shader(glslang_program_t * program, glslang_shader_t * shader)} */
    public static void glslang_program_add_shader(@NativeType("glslang_program_t *") long program, @NativeType("glslang_shader_t *") long shader) {
        $.program_add_shader(program, shader);
    }

    // --- [ glslang_program_link ] ---

    /** {@code int glslang_program_link(glslang_program_t * program, int messages)} */
    public static @NativeType("int") boolean glslang_program_link(@NativeType("glslang_program_t *") long program, int messages) {
        return $.program_link(program, messages);
    }

    // --- [ glslang_program_add_source_text ] ---

    /** {@code void glslang_program_add_source_text(glslang_program_t * program, glslang_stage_t stage, char const * text, size_t len)} */
    public static void glslang_program_add_source_text(@NativeType("glslang_program_t *") long program, @NativeType("glslang_stage_t") int stage, @NativeType("char const *") ByteBuffer text) {
        $.program_add_source_text(program, stage, memAddress(text), (long)text.remaining());
    }

    /** {@code void glslang_program_add_source_text(glslang_program_t * program, glslang_stage_t stage, char const * text, size_t len)} */
    public static void glslang_program_add_source_text(@NativeType("glslang_program_t *") long program, @NativeType("glslang_stage_t") int stage, @NativeType("char const *") CharSequence text) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var textEncodedLength = stack.nUTF8(text, false);
            var textEncoded = stack.getPointerAddress();
            $.program_add_source_text(program, stage, textEncoded, textEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glslang_program_set_source_file ] ---

    /** {@code void glslang_program_set_source_file(glslang_program_t * program, glslang_stage_t stage, char const * file)} */
    public static void glslang_program_set_source_file(@NativeType("glslang_program_t *") long program, @NativeType("glslang_stage_t") int stage, @NativeType("char const *") ByteBuffer file) {
        if (CHECKS) {
            checkNT1(file);
        }
        $.program_set_source_file(program, stage, memAddress(file));
    }

    /** {@code void glslang_program_set_source_file(glslang_program_t * program, glslang_stage_t stage, char const * file)} */
    public static void glslang_program_set_source_file(@NativeType("glslang_program_t *") long program, @NativeType("glslang_stage_t") int stage, @NativeType("char const *") CharSequence file) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            $.program_set_source_file(program, stage, fileEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glslang_program_map_io ] ---

    /** {@code int glslang_program_map_io(glslang_program_t * program)} */
    public static @NativeType("int") boolean glslang_program_map_io(@NativeType("glslang_program_t *") long program) {
        return $.program_map_io(program);
    }

    // --- [ glslang_program_map_io_with_resolver_and_mapper ] ---

    /** {@code int glslang_program_map_io_with_resolver_and_mapper(glslang_program_t * program, glslang_resolver_t * resolver, glslang_mapper_t * mapper)} */
    public static @NativeType("int") boolean glslang_program_map_io_with_resolver_and_mapper(@NativeType("glslang_program_t *") long program, @NativeType("glslang_resolver_t *") long resolver, @NativeType("glslang_mapper_t *") long mapper) {
        return $.program_map_io_with_resolver_and_mapper(program, resolver, mapper);
    }

    // --- [ glslang_program_SPIRV_generate ] ---

    /** {@code void glslang_program_SPIRV_generate(glslang_program_t * program, glslang_stage_t stage)} */
    public static void glslang_program_SPIRV_generate(@NativeType("glslang_program_t *") long program, @NativeType("glslang_stage_t") int stage) {
        $.program_SPIRV_generate(program, stage);
    }

    // --- [ glslang_program_SPIRV_generate_with_options ] ---

    /** {@code void glslang_program_SPIRV_generate_with_options(glslang_program_t * program, glslang_stage_t stage, glslang_spv_options_t * spv_options)} */
    public static void glslang_program_SPIRV_generate_with_options(@NativeType("glslang_program_t *") long program, @NativeType("glslang_stage_t") int stage, @NativeType("glslang_spv_options_t *") GLSLangSPVOptions spv_options) {
        $.program_SPIRV_generate_with_options(program, stage, spv_options.address());
    }

    // --- [ glslang_program_SPIRV_get_size ] ---

    /** {@code size_t glslang_program_SPIRV_get_size(glslang_program_t * program)} */
    public static @NativeType("size_t") long glslang_program_SPIRV_get_size(@NativeType("glslang_program_t *") long program) {
        return $.program_SPIRV_get_size(program);
    }

    // --- [ glslang_program_SPIRV_get ] ---

    /** {@code void glslang_program_SPIRV_get(glslang_program_t * program, unsigned int * out)} */
    public static void glslang_program_SPIRV_get(@NativeType("glslang_program_t *") long program, @NativeType("unsigned int *") IntBuffer out) {
        if (CHECKS) {
            if (DEBUG) {
                check(out, glslang_program_SPIRV_get_size(program));
            }
        }
        $.program_SPIRV_get(program, memAddress(out));
    }

    // --- [ glslang_program_SPIRV_get_ptr ] ---

    /** {@code unsigned int * glslang_program_SPIRV_get_ptr(glslang_program_t * program)} */
    public static @Nullable @NativeType("unsigned int *") IntBuffer glslang_program_SPIRV_get_ptr(@NativeType("glslang_program_t *") long program) {
        var __result = $.program_SPIRV_get_ptr(program);
        return memIntBufferSafe(__result, (int)glslang_program_SPIRV_get_size(program));
    }

    /** {@code unsigned int * glslang_program_SPIRV_get_ptr(glslang_program_t * program)} */
    public static @Nullable @NativeType("unsigned int *") IntBuffer glslang_program_SPIRV_get_ptr(@NativeType("glslang_program_t *") long program, long length) {
        var __result = $.program_SPIRV_get_ptr(program);
        return memIntBufferSafe(__result, (int)length);
    }

    // --- [ glslang_program_SPIRV_get_messages ] ---

    /** {@code char const * glslang_program_SPIRV_get_messages(glslang_program_t * program)} */
    public static @Nullable @NativeType("char const *") String glslang_program_SPIRV_get_messages(@NativeType("glslang_program_t *") long program) {
        var __result = $.program_SPIRV_get_messages(program);
        return memUTF8Safe(__result);
    }

    // --- [ glslang_program_get_info_log ] ---

    /** {@code char const * glslang_program_get_info_log(glslang_program_t * program)} */
    public static @Nullable @NativeType("char const *") String glslang_program_get_info_log(@NativeType("glslang_program_t *") long program) {
        var __result = $.program_get_info_log(program);
        return memUTF8Safe(__result);
    }

    // --- [ glslang_program_get_info_debug_log ] ---

    /** {@code char const * glslang_program_get_info_debug_log(glslang_program_t * program)} */
    public static @Nullable @NativeType("char const *") String glslang_program_get_info_debug_log(@NativeType("glslang_program_t *") long program) {
        var __result = $.program_get_info_debug_log(program);
        return memUTF8Safe(__result);
    }

    // --- [ glslang_glsl_mapper_create ] ---

    /** {@code glslang_mapper_t * glslang_glsl_mapper_create(void)} */
    public static @NativeType("glslang_mapper_t *") long glslang_glsl_mapper_create() {
        return $.glsl_mapper_create();
    }

    // --- [ glslang_glsl_mapper_delete ] ---

    /** {@code void glslang_glsl_mapper_delete(glslang_mapper_t * mapper)} */
    public static void glslang_glsl_mapper_delete(@NativeType("glslang_mapper_t *") long mapper) {
        $.glsl_mapper_delete(mapper);
    }

    // --- [ glslang_glsl_resolver_create ] ---

    /** {@code glslang_resolver_t * glslang_glsl_resolver_create(glslang_program_t * program, glslang_stage_t stage)} */
    public static @NativeType("glslang_resolver_t *") long glslang_glsl_resolver_create(@NativeType("glslang_program_t *") long program, @NativeType("glslang_stage_t") int stage) {
        return $.glsl_resolver_create(program, stage);
    }

    // --- [ glslang_glsl_resolver_delete ] ---

    /** {@code void glslang_glsl_resolver_delete(glslang_resolver_t * resolver)} */
    public static void glslang_glsl_resolver_delete(@NativeType("glslang_resolver_t *") long resolver) {
        $.glsl_resolver_delete(resolver);
    }

}