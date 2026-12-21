/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.shaderc;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class Shaderc {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary SHADERC = Library.loadNative(Shaderc.class, "org.lwjgl.shaderc", Configuration.SHADERC_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("shaderc")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(SHADERC, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("shaderc_")
    public interface Binding {
        @FFMPointer long compiler_initialize();
        void compiler_release(@FFMPointer long compiler);
        @FFMPointer long compile_options_initialize();
        @FFMPointer long compile_options_clone(@FFMNullable @FFMPointer long options);
        void compile_options_release(@FFMNullable @FFMPointer long options);
        void compile_options_add_macro_definition(@FFMPointer long options, @FFMPointer long name, long name_length, @FFMNullable @FFMPointer long value, long value_length);
        void compile_options_set_source_language(@FFMPointer long options, @FFMUnsigned int lang);
        void compile_options_set_generate_debug_info(@FFMPointer long options);
        void compile_options_set_generate_nonsemantic_debug_info(@FFMPointer long options);
        void compile_options_set_generate_nonsemantic_debug_source(@FFMPointer long options);
        void compile_options_set_optimization_level(@FFMPointer long options, @FFMUnsigned int level);
        void compile_options_set_forced_version_profile(@FFMPointer long options, int version, @FFMUnsigned int profile);
        void compile_options_set_include_callbacks(@FFMPointer long options, @FFMNullable @FFMPointer long resolver, @FFMNullable @FFMPointer long result_releaser, @FFMNullable @FFMPointer long user_data);
        void compile_options_set_suppress_warnings(@FFMPointer long options);
        void compile_options_set_target_env(@FFMPointer long options, @FFMUnsigned int target, @FFMUnsigned int version);
        void compile_options_set_target_spirv(@FFMPointer long options, @FFMUnsigned int version);
        void compile_options_set_warnings_as_errors(@FFMPointer long options);
        void compile_options_set_limit(@FFMPointer long options, @FFMUnsigned int limit, int value);
        void compile_options_set_auto_bind_uniforms(@FFMPointer long options, boolean auto_bind);
        void compile_options_set_auto_combined_image_sampler(@FFMPointer long options, boolean upgrade);
        void compile_options_set_hlsl_io_mapping(@FFMPointer long options, boolean hlsl_iomap);
        void compile_options_set_hlsl_offsets(@FFMPointer long options, boolean hlsl_offsets);
        void compile_options_set_binding_base(@FFMPointer long options, @FFMUnsigned int kind, @FFMUnsigned int base);
        void compile_options_set_binding_base_for_stage(@FFMPointer long options, @FFMUnsigned int shader_kind, @FFMUnsigned int kind, @FFMUnsigned int base);
        void compile_options_set_preserve_bindings(@FFMPointer long options, boolean preserve_bindings);
        void compile_options_set_max_id_bound(@FFMPointer long options, @FFMUnsigned int max_id_bound);
        void compile_options_set_auto_map_locations(@FFMPointer long options, boolean auto_map);
        void compile_options_set_hlsl_register_set_and_binding_for_stage(@FFMPointer long options, @FFMUnsigned int shader_kind, @FFMPointer long reg, @FFMPointer long set, @FFMPointer long binding);
        void compile_options_set_hlsl_register_set_and_binding(@FFMPointer long options, @FFMPointer long reg, @FFMPointer long set, @FFMPointer long binding);
        void compile_options_set_hlsl_functionality1(@FFMPointer long options, boolean enable);
        void compile_options_set_hlsl_16bit_types(@FFMPointer long options, boolean enable);
        void compile_options_set_vulkan_rules_relaxed(@FFMPointer long options, boolean enable);
        void compile_options_set_invert_y(@FFMPointer long options, boolean enable);
        void compile_options_set_nan_clamp(@FFMPointer long options, boolean enable);
        @FFMPointer long compile_into_spv(@FFMPointer long compiler, @FFMPointer long source_text, long source_text_size, @FFMUnsigned int shader_kind, @FFMPointer long input_file_name, @FFMPointer long entry_point_name, @FFMNullable @FFMPointer long additional_options);
        @FFMPointer long compile_into_spv_assembly(@FFMPointer long compiler, @FFMPointer long source_text, long source_text_size, @FFMUnsigned int shader_kind, @FFMPointer long input_file_name, @FFMPointer long entry_point_name, @FFMNullable @FFMPointer long additional_options);
        @FFMPointer long compile_into_preprocessed_text(@FFMPointer long compiler, @FFMPointer long source_text, long source_text_size, @FFMUnsigned int shader_kind, @FFMPointer long input_file_name, @FFMPointer long entry_point_name, @FFMNullable @FFMPointer long additional_options);
        @FFMPointer long assemble_into_spv(@FFMPointer long compiler, @FFMPointer long source_assembly, long source_assembly_size, @FFMNullable @FFMPointer long additional_options);
        void result_release(@FFMPointer long result);
        long result_get_length(@FFMNullable @FFMPointer long result);
        long result_get_num_warnings(@FFMNullable @FFMPointer long result);
        long result_get_num_errors(@FFMNullable @FFMPointer long result);
        int result_get_compilation_status(@FFMNullable @FFMPointer long result);
        @FFMPointer long result_get_bytes(@FFMNullable @FFMPointer long result);
        @FFMPointer long result_get_error_message(@FFMNullable @FFMPointer long result);
        void get_spv_version(@FFMPointer long version, @FFMPointer long revision);
        boolean parse_version_profile(@FFMPointer long str, @FFMPointer long version, @FFMPointer long profile);
    }

    /** Returns the shaderc {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return SHADERC;
    }

    public static final int
        shaderc_target_env_vulkan        = 0,
        shaderc_target_env_opengl        = 1,
        shaderc_target_env_opengl_compat = 2,
        shaderc_target_env_webgpu        = 3,
        shaderc_target_env_default       = shaderc_target_env_vulkan;

    public static final int
        shaderc_env_version_vulkan_1_0 = ((1 << 22)),
        shaderc_env_version_vulkan_1_1 = ((1 << 22) | (1 << 12)),
        shaderc_env_version_vulkan_1_2 = ((1 << 22) | (2 << 12)),
        shaderc_env_version_vulkan_1_3 = ((1 << 22) | (3 << 12)),
        shaderc_env_version_vulkan_1_4 = ((1 << 22) | (4 << 12)),
        shaderc_env_version_opengl_4_5 = 450,
        shaderc_env_version_webgpu     = 451;

    public static final int
        shaderc_spirv_version_1_0 = 0x10000,
        shaderc_spirv_version_1_1 = 0x10100,
        shaderc_spirv_version_1_2 = 0x10200,
        shaderc_spirv_version_1_3 = 0x10300,
        shaderc_spirv_version_1_4 = 0x10400,
        shaderc_spirv_version_1_5 = 0x10500,
        shaderc_spirv_version_1_6 = 0x10600;

    public static final int
        shaderc_compilation_status_success              = 0,
        shaderc_compilation_status_invalid_stage        = 1,
        shaderc_compilation_status_compilation_error    = 2,
        shaderc_compilation_status_internal_error       = 3,
        shaderc_compilation_status_null_result_object   = 4,
        shaderc_compilation_status_invalid_assembly     = 5,
        shaderc_compilation_status_validation_error     = 6,
        shaderc_compilation_status_transformation_error = 7,
        shaderc_compilation_status_configuration_error  = 8;

    public static final int
        shaderc_source_language_glsl = 0,
        shaderc_source_language_hlsl = 1;

    public static final int
        shaderc_vertex_shader                       = 0,
        shaderc_fragment_shader                     = 1,
        shaderc_compute_shader                      = 2,
        shaderc_geometry_shader                     = 3,
        shaderc_tess_control_shader                 = 4,
        shaderc_tess_evaluation_shader              = 5,
        shaderc_glsl_vertex_shader                  = shaderc_vertex_shader,
        shaderc_glsl_fragment_shader                = shaderc_fragment_shader,
        shaderc_glsl_compute_shader                 = shaderc_compute_shader,
        shaderc_glsl_geometry_shader                = shaderc_geometry_shader,
        shaderc_glsl_tess_control_shader            = shaderc_tess_control_shader,
        shaderc_glsl_tess_evaluation_shader         = shaderc_tess_evaluation_shader,
        shaderc_glsl_infer_from_source              = 6,
        shaderc_glsl_default_vertex_shader          = 7,
        shaderc_glsl_default_fragment_shader        = 8,
        shaderc_glsl_default_compute_shader         = 9,
        shaderc_glsl_default_geometry_shader        = 10,
        shaderc_glsl_default_tess_control_shader    = 11,
        shaderc_glsl_default_tess_evaluation_shader = 12,
        shaderc_spirv_assembly                      = 13,
        shaderc_raygen_shader                       = 14,
        shaderc_anyhit_shader                       = 15,
        shaderc_closesthit_shader                   = 16,
        shaderc_miss_shader                         = 17,
        shaderc_intersection_shader                 = 18,
        shaderc_callable_shader                     = 19,
        shaderc_glsl_raygen_shader                  = shaderc_raygen_shader,
        shaderc_glsl_anyhit_shader                  = shaderc_anyhit_shader,
        shaderc_glsl_closesthit_shader              = shaderc_closesthit_shader,
        shaderc_glsl_miss_shader                    = shaderc_miss_shader,
        shaderc_glsl_intersection_shader            = shaderc_intersection_shader,
        shaderc_glsl_callable_shader                = shaderc_callable_shader,
        shaderc_glsl_default_raygen_shader          = 20,
        shaderc_glsl_default_anyhit_shader          = 21,
        shaderc_glsl_default_closesthit_shader      = 22,
        shaderc_glsl_default_miss_shader            = 23,
        shaderc_glsl_default_intersection_shader    = 24,
        shaderc_glsl_default_callable_shader        = 25,
        shaderc_task_shader                         = 26,
        shaderc_mesh_shader                         = 27,
        shaderc_glsl_task_shader                    = shaderc_task_shader,
        shaderc_glsl_mesh_shader                    = shaderc_mesh_shader,
        shaderc_glsl_default_task_shader            = 28,
        shaderc_glsl_default_mesh_shader            = 29;

    public static final int
        shaderc_profile_none          = 0,
        shaderc_profile_core          = 1,
        shaderc_profile_compatibility = 2,
        shaderc_profile_es            = 3;

    public static final int
        shaderc_optimization_level_zero        = 0,
        shaderc_optimization_level_size        = 1,
        shaderc_optimization_level_performance = 2;

    public static final int
        shaderc_limit_max_lights                                    = 0,
        shaderc_limit_max_clip_planes                               = 1,
        shaderc_limit_max_texture_units                             = 2,
        shaderc_limit_max_texture_coords                            = 3,
        shaderc_limit_max_vertex_attribs                            = 4,
        shaderc_limit_max_vertex_uniform_components                 = 5,
        shaderc_limit_max_varying_floats                            = 6,
        shaderc_limit_max_vertex_texture_image_units                = 7,
        shaderc_limit_max_combined_texture_image_units              = 8,
        shaderc_limit_max_texture_image_units                       = 9,
        shaderc_limit_max_fragment_uniform_components               = 10,
        shaderc_limit_max_draw_buffers                              = 11,
        shaderc_limit_max_vertex_uniform_vectors                    = 12,
        shaderc_limit_max_varying_vectors                           = 13,
        shaderc_limit_max_fragment_uniform_vectors                  = 14,
        shaderc_limit_max_vertex_output_vectors                     = 15,
        shaderc_limit_max_fragment_input_vectors                    = 16,
        shaderc_limit_min_program_texel_offset                      = 17,
        shaderc_limit_max_program_texel_offset                      = 18,
        shaderc_limit_max_clip_distances                            = 19,
        shaderc_limit_max_compute_work_group_count_x                = 20,
        shaderc_limit_max_compute_work_group_count_y                = 21,
        shaderc_limit_max_compute_work_group_count_z                = 22,
        shaderc_limit_max_compute_work_group_size_x                 = 23,
        shaderc_limit_max_compute_work_group_size_y                 = 24,
        shaderc_limit_max_compute_work_group_size_z                 = 25,
        shaderc_limit_max_compute_uniform_components                = 26,
        shaderc_limit_max_compute_texture_image_units               = 27,
        shaderc_limit_max_compute_image_uniforms                    = 28,
        shaderc_limit_max_compute_atomic_counters                   = 29,
        shaderc_limit_max_compute_atomic_counter_buffers            = 30,
        shaderc_limit_max_varying_components                        = 31,
        shaderc_limit_max_vertex_output_components                  = 32,
        shaderc_limit_max_geometry_input_components                 = 33,
        shaderc_limit_max_geometry_output_components                = 34,
        shaderc_limit_max_fragment_input_components                 = 35,
        shaderc_limit_max_image_units                               = 36,
        shaderc_limit_max_combined_image_units_and_fragment_outputs = 37,
        shaderc_limit_max_combined_shader_output_resources          = 38,
        shaderc_limit_max_image_samples                             = 39,
        shaderc_limit_max_vertex_image_uniforms                     = 40,
        shaderc_limit_max_tess_control_image_uniforms               = 41,
        shaderc_limit_max_tess_evaluation_image_uniforms            = 42,
        shaderc_limit_max_geometry_image_uniforms                   = 43,
        shaderc_limit_max_fragment_image_uniforms                   = 44,
        shaderc_limit_max_combined_image_uniforms                   = 45,
        shaderc_limit_max_geometry_texture_image_units              = 46,
        shaderc_limit_max_geometry_output_vertices                  = 47,
        shaderc_limit_max_geometry_total_output_components          = 48,
        shaderc_limit_max_geometry_uniform_components               = 49,
        shaderc_limit_max_geometry_varying_components               = 50,
        shaderc_limit_max_tess_control_input_components             = 51,
        shaderc_limit_max_tess_control_output_components            = 52,
        shaderc_limit_max_tess_control_texture_image_units          = 53,
        shaderc_limit_max_tess_control_uniform_components           = 54,
        shaderc_limit_max_tess_control_total_output_components      = 55,
        shaderc_limit_max_tess_evaluation_input_components          = 56,
        shaderc_limit_max_tess_evaluation_output_components         = 57,
        shaderc_limit_max_tess_evaluation_texture_image_units       = 58,
        shaderc_limit_max_tess_evaluation_uniform_components        = 59,
        shaderc_limit_max_tess_patch_components                     = 60,
        shaderc_limit_max_patch_vertices                            = 61,
        shaderc_limit_max_tess_gen_level                            = 62,
        shaderc_limit_max_viewports                                 = 63,
        shaderc_limit_max_vertex_atomic_counters                    = 64,
        shaderc_limit_max_tess_control_atomic_counters              = 65,
        shaderc_limit_max_tess_evaluation_atomic_counters           = 66,
        shaderc_limit_max_geometry_atomic_counters                  = 67,
        shaderc_limit_max_fragment_atomic_counters                  = 68,
        shaderc_limit_max_combined_atomic_counters                  = 69,
        shaderc_limit_max_atomic_counter_bindings                   = 70,
        shaderc_limit_max_vertex_atomic_counter_buffers             = 71,
        shaderc_limit_max_tess_control_atomic_counter_buffers       = 72,
        shaderc_limit_max_tess_evaluation_atomic_counter_buffers    = 73,
        shaderc_limit_max_geometry_atomic_counter_buffers           = 74,
        shaderc_limit_max_fragment_atomic_counter_buffers           = 75,
        shaderc_limit_max_combined_atomic_counter_buffers           = 76,
        shaderc_limit_max_atomic_counter_buffer_size                = 77,
        shaderc_limit_max_transform_feedback_buffers                = 78,
        shaderc_limit_max_transform_feedback_interleaved_components = 79,
        shaderc_limit_max_cull_distances                            = 80,
        shaderc_limit_max_combined_clip_and_cull_distances          = 81,
        shaderc_limit_max_samples                                   = 82,
        shaderc_limit_max_mesh_output_vertices_nv                   = 83,
        shaderc_limit_max_mesh_output_primitives_nv                 = 84,
        shaderc_limit_max_mesh_work_group_size_x_nv                 = 85,
        shaderc_limit_max_mesh_work_group_size_y_nv                 = 86,
        shaderc_limit_max_mesh_work_group_size_z_nv                 = 87,
        shaderc_limit_max_task_work_group_size_x_nv                 = 88,
        shaderc_limit_max_task_work_group_size_y_nv                 = 89,
        shaderc_limit_max_task_work_group_size_z_nv                 = 90,
        shaderc_limit_max_mesh_view_count_nv                        = 91,
        shaderc_limit_max_mesh_output_vertices_ext                  = 92,
        shaderc_limit_max_mesh_output_primitives_ext                = 93,
        shaderc_limit_max_mesh_work_group_size_x_ext                = 94,
        shaderc_limit_max_mesh_work_group_size_y_ext                = 95,
        shaderc_limit_max_mesh_work_group_size_z_ext                = 96,
        shaderc_limit_max_task_work_group_size_x_ext                = 97,
        shaderc_limit_max_task_work_group_size_y_ext                = 98,
        shaderc_limit_max_task_work_group_size_z_ext                = 99,
        shaderc_limit_max_mesh_view_count_ext                       = 100,
        shaderc_limit_max_dual_source_draw_buffers_ext              = 101;

    public static final int
        shaderc_uniform_kind_image                 = 0,
        shaderc_uniform_kind_sampler               = 1,
        shaderc_uniform_kind_texture               = 2,
        shaderc_uniform_kind_buffer                = 3,
        shaderc_uniform_kind_storage_buffer        = 4,
        shaderc_uniform_kind_unordered_access_view = 5;

    public static final int
        shaderc_include_type_relative = 0,
        shaderc_include_type_standard = 1;

    protected Shaderc() {
        throw new UnsupportedOperationException();
    }

    // --- [ shaderc_compiler_initialize ] ---

    /** {@code shaderc_compiler_t shaderc_compiler_initialize(void)} */
    public static @NativeType("shaderc_compiler_t") long shaderc_compiler_initialize() {
        return $.compiler_initialize();
    }

    // --- [ shaderc_compiler_release ] ---

    /** {@code void shaderc_compiler_release(shaderc_compiler_t compiler)} */
    public static void shaderc_compiler_release(@NativeType("shaderc_compiler_t") long compiler) {
        $.compiler_release(compiler);
    }

    // --- [ shaderc_compile_options_initialize ] ---

    /** {@code shaderc_compile_options_t shaderc_compile_options_initialize(void)} */
    public static @NativeType("shaderc_compile_options_t") long shaderc_compile_options_initialize() {
        return $.compile_options_initialize();
    }

    // --- [ shaderc_compile_options_clone ] ---

    /** {@code shaderc_compile_options_t shaderc_compile_options_clone(shaderc_compile_options_t const options)} */
    public static @NativeType("shaderc_compile_options_t") long shaderc_compile_options_clone(@NativeType("shaderc_compile_options_t const") long options) {
        return $.compile_options_clone(options);
    }

    // --- [ shaderc_compile_options_release ] ---

    /** {@code void shaderc_compile_options_release(shaderc_compile_options_t options)} */
    public static void shaderc_compile_options_release(@NativeType("shaderc_compile_options_t") long options) {
        $.compile_options_release(options);
    }

    // --- [ shaderc_compile_options_add_macro_definition ] ---

    /** {@code void shaderc_compile_options_add_macro_definition(shaderc_compile_options_t options, char const * name, size_t name_length, char const * value, size_t value_length)} */
    public static void shaderc_compile_options_add_macro_definition(@NativeType("shaderc_compile_options_t") long options, @NativeType("char const *") ByteBuffer name, @Nullable @NativeType("char const *") ByteBuffer value) {
        $.compile_options_add_macro_definition(options, memAddress(name), (long)name.remaining(), memAddressSafe(value), (long)remainingSafe(value));
    }

    /** {@code void shaderc_compile_options_add_macro_definition(shaderc_compile_options_t options, char const * name, size_t name_length, char const * value, size_t value_length)} */
    public static void shaderc_compile_options_add_macro_definition(@NativeType("shaderc_compile_options_t") long options, @NativeType("char const *") CharSequence name, @Nullable @NativeType("char const *") CharSequence value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var nameEncodedLength = stack.nUTF8(name, false);
            var nameEncoded = stack.getPointerAddress();
            var valueEncodedLength = stack.nUTF8Safe(value, false);
            var valueEncoded = value == null ? NULL : stack.getPointerAddress();
            $.compile_options_add_macro_definition(options, nameEncoded, nameEncodedLength, valueEncoded, valueEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ shaderc_compile_options_set_source_language ] ---

    /** {@code void shaderc_compile_options_set_source_language(shaderc_compile_options_t options, shaderc_source_language lang)} */
    public static void shaderc_compile_options_set_source_language(@NativeType("shaderc_compile_options_t") long options, @NativeType("shaderc_source_language") int lang) {
        $.compile_options_set_source_language(options, lang);
    }

    // --- [ shaderc_compile_options_set_generate_debug_info ] ---

    /** {@code void shaderc_compile_options_set_generate_debug_info(shaderc_compile_options_t options)} */
    public static void shaderc_compile_options_set_generate_debug_info(@NativeType("shaderc_compile_options_t") long options) {
        $.compile_options_set_generate_debug_info(options);
    }

    // --- [ shaderc_compile_options_set_generate_nonsemantic_debug_info ] ---

    /** {@code void shaderc_compile_options_set_generate_nonsemantic_debug_info(shaderc_compile_options_t options)} */
    public static void shaderc_compile_options_set_generate_nonsemantic_debug_info(@NativeType("shaderc_compile_options_t") long options) {
        $.compile_options_set_generate_nonsemantic_debug_info(options);
    }

    // --- [ shaderc_compile_options_set_generate_nonsemantic_debug_source ] ---

    /** {@code void shaderc_compile_options_set_generate_nonsemantic_debug_source(shaderc_compile_options_t options)} */
    public static void shaderc_compile_options_set_generate_nonsemantic_debug_source(@NativeType("shaderc_compile_options_t") long options) {
        $.compile_options_set_generate_nonsemantic_debug_source(options);
    }

    // --- [ shaderc_compile_options_set_optimization_level ] ---

    /** {@code void shaderc_compile_options_set_optimization_level(shaderc_compile_options_t options, shaderc_optimization_level level)} */
    public static void shaderc_compile_options_set_optimization_level(@NativeType("shaderc_compile_options_t") long options, @NativeType("shaderc_optimization_level") int level) {
        $.compile_options_set_optimization_level(options, level);
    }

    // --- [ shaderc_compile_options_set_forced_version_profile ] ---

    /** {@code void shaderc_compile_options_set_forced_version_profile(shaderc_compile_options_t options, int version, shaderc_profile profile)} */
    public static void shaderc_compile_options_set_forced_version_profile(@NativeType("shaderc_compile_options_t") long options, int version, @NativeType("shaderc_profile") int profile) {
        $.compile_options_set_forced_version_profile(options, version, profile);
    }

    // --- [ shaderc_compile_options_set_include_callbacks ] ---

    /** {@code void shaderc_compile_options_set_include_callbacks(shaderc_compile_options_t options, shaderc_include_resolve_fn resolver, shaderc_include_result_release_fn result_releaser, void * user_data)} */
    public static void shaderc_compile_options_set_include_callbacks(@NativeType("shaderc_compile_options_t") long options, @Nullable @NativeType("shaderc_include_resolve_fn") ShadercIncludeResolve resolver, @Nullable @NativeType("shaderc_include_result_release_fn") ShadercIncludeResultRelease result_releaser, @NativeType("void *") long user_data) {
        $.compile_options_set_include_callbacks(options, memAddressSafe(resolver), memAddressSafe(result_releaser), user_data);
    }

    // --- [ shaderc_compile_options_set_suppress_warnings ] ---

    /** {@code void shaderc_compile_options_set_suppress_warnings(shaderc_compile_options_t options)} */
    public static void shaderc_compile_options_set_suppress_warnings(@NativeType("shaderc_compile_options_t") long options) {
        $.compile_options_set_suppress_warnings(options);
    }

    // --- [ shaderc_compile_options_set_target_env ] ---

    /** {@code void shaderc_compile_options_set_target_env(shaderc_compile_options_t options, shaderc_target_env target, uint32_t version)} */
    public static void shaderc_compile_options_set_target_env(@NativeType("shaderc_compile_options_t") long options, @NativeType("shaderc_target_env") int target, @NativeType("uint32_t") int version) {
        $.compile_options_set_target_env(options, target, version);
    }

    // --- [ shaderc_compile_options_set_target_spirv ] ---

    /** {@code void shaderc_compile_options_set_target_spirv(shaderc_compile_options_t options, shaderc_spirv_version version)} */
    public static void shaderc_compile_options_set_target_spirv(@NativeType("shaderc_compile_options_t") long options, @NativeType("shaderc_spirv_version") int version) {
        $.compile_options_set_target_spirv(options, version);
    }

    // --- [ shaderc_compile_options_set_warnings_as_errors ] ---

    /** {@code void shaderc_compile_options_set_warnings_as_errors(shaderc_compile_options_t options)} */
    public static void shaderc_compile_options_set_warnings_as_errors(@NativeType("shaderc_compile_options_t") long options) {
        $.compile_options_set_warnings_as_errors(options);
    }

    // --- [ shaderc_compile_options_set_limit ] ---

    /** {@code void shaderc_compile_options_set_limit(shaderc_compile_options_t options, shaderc_limit limit, int value)} */
    public static void shaderc_compile_options_set_limit(@NativeType("shaderc_compile_options_t") long options, @NativeType("shaderc_limit") int limit, int value) {
        $.compile_options_set_limit(options, limit, value);
    }

    // --- [ shaderc_compile_options_set_auto_bind_uniforms ] ---

    /** {@code void shaderc_compile_options_set_auto_bind_uniforms(shaderc_compile_options_t options, bool auto_bind)} */
    public static void shaderc_compile_options_set_auto_bind_uniforms(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean auto_bind) {
        $.compile_options_set_auto_bind_uniforms(options, auto_bind);
    }

    // --- [ shaderc_compile_options_set_auto_combined_image_sampler ] ---

    /** {@code void shaderc_compile_options_set_auto_combined_image_sampler(shaderc_compile_options_t options, bool upgrade)} */
    public static void shaderc_compile_options_set_auto_combined_image_sampler(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean upgrade) {
        $.compile_options_set_auto_combined_image_sampler(options, upgrade);
    }

    // --- [ shaderc_compile_options_set_hlsl_io_mapping ] ---

    /** {@code void shaderc_compile_options_set_hlsl_io_mapping(shaderc_compile_options_t options, bool hlsl_iomap)} */
    public static void shaderc_compile_options_set_hlsl_io_mapping(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean hlsl_iomap) {
        $.compile_options_set_hlsl_io_mapping(options, hlsl_iomap);
    }

    // --- [ shaderc_compile_options_set_hlsl_offsets ] ---

    /** {@code void shaderc_compile_options_set_hlsl_offsets(shaderc_compile_options_t options, bool hlsl_offsets)} */
    public static void shaderc_compile_options_set_hlsl_offsets(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean hlsl_offsets) {
        $.compile_options_set_hlsl_offsets(options, hlsl_offsets);
    }

    // --- [ shaderc_compile_options_set_binding_base ] ---

    /** {@code void shaderc_compile_options_set_binding_base(shaderc_compile_options_t options, shaderc_uniform_kind kind, uint32_t base)} */
    public static void shaderc_compile_options_set_binding_base(@NativeType("shaderc_compile_options_t") long options, @NativeType("shaderc_uniform_kind") int kind, @NativeType("uint32_t") int base) {
        $.compile_options_set_binding_base(options, kind, base);
    }

    // --- [ shaderc_compile_options_set_binding_base_for_stage ] ---

    /** {@code void shaderc_compile_options_set_binding_base_for_stage(shaderc_compile_options_t options, shaderc_shader_kind shader_kind, shaderc_uniform_kind kind, uint32_t base)} */
    public static void shaderc_compile_options_set_binding_base_for_stage(@NativeType("shaderc_compile_options_t") long options, @NativeType("shaderc_shader_kind") int shader_kind, @NativeType("shaderc_uniform_kind") int kind, @NativeType("uint32_t") int base) {
        $.compile_options_set_binding_base_for_stage(options, shader_kind, kind, base);
    }

    // --- [ shaderc_compile_options_set_preserve_bindings ] ---

    /** {@code void shaderc_compile_options_set_preserve_bindings(shaderc_compile_options_t options, bool preserve_bindings)} */
    public static void shaderc_compile_options_set_preserve_bindings(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean preserve_bindings) {
        $.compile_options_set_preserve_bindings(options, preserve_bindings);
    }

    // --- [ shaderc_compile_options_set_max_id_bound ] ---

    /** {@code void shaderc_compile_options_set_max_id_bound(shaderc_compile_options_t options, uint32_t max_id_bound)} */
    public static void shaderc_compile_options_set_max_id_bound(@NativeType("shaderc_compile_options_t") long options, @NativeType("uint32_t") int max_id_bound) {
        $.compile_options_set_max_id_bound(options, max_id_bound);
    }

    // --- [ shaderc_compile_options_set_auto_map_locations ] ---

    /** {@code void shaderc_compile_options_set_auto_map_locations(shaderc_compile_options_t options, bool auto_map)} */
    public static void shaderc_compile_options_set_auto_map_locations(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean auto_map) {
        $.compile_options_set_auto_map_locations(options, auto_map);
    }

    // --- [ shaderc_compile_options_set_hlsl_register_set_and_binding_for_stage ] ---

    /** {@code void shaderc_compile_options_set_hlsl_register_set_and_binding_for_stage(shaderc_compile_options_t options, shaderc_shader_kind shader_kind, char const * reg, char const * set, char const * binding)} */
    public static void shaderc_compile_options_set_hlsl_register_set_and_binding_for_stage(@NativeType("shaderc_compile_options_t") long options, @NativeType("shaderc_shader_kind") int shader_kind, @NativeType("char const *") ByteBuffer reg, @NativeType("char const *") ByteBuffer set, @NativeType("char const *") ByteBuffer binding) {
        if (CHECKS) {
            checkNT1(reg);
            checkNT1(set);
            checkNT1(binding);
        }
        $.compile_options_set_hlsl_register_set_and_binding_for_stage(options, shader_kind, memAddress(reg), memAddress(set), memAddress(binding));
    }

    /** {@code void shaderc_compile_options_set_hlsl_register_set_and_binding_for_stage(shaderc_compile_options_t options, shaderc_shader_kind shader_kind, char const * reg, char const * set, char const * binding)} */
    public static void shaderc_compile_options_set_hlsl_register_set_and_binding_for_stage(@NativeType("shaderc_compile_options_t") long options, @NativeType("shaderc_shader_kind") int shader_kind, @NativeType("char const *") CharSequence reg, @NativeType("char const *") CharSequence set, @NativeType("char const *") CharSequence binding) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(reg, true);
            var regEncoded = stack.getPointerAddress();
            stack.nUTF8(set, true);
            var setEncoded = stack.getPointerAddress();
            stack.nUTF8(binding, true);
            var bindingEncoded = stack.getPointerAddress();
            $.compile_options_set_hlsl_register_set_and_binding_for_stage(options, shader_kind, regEncoded, setEncoded, bindingEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ shaderc_compile_options_set_hlsl_register_set_and_binding ] ---

    /** {@code void shaderc_compile_options_set_hlsl_register_set_and_binding(shaderc_compile_options_t options, char const * reg, char const * set, char const * binding)} */
    public static void shaderc_compile_options_set_hlsl_register_set_and_binding(@NativeType("shaderc_compile_options_t") long options, @NativeType("char const *") ByteBuffer reg, @NativeType("char const *") ByteBuffer set, @NativeType("char const *") ByteBuffer binding) {
        if (CHECKS) {
            checkNT1(reg);
            checkNT1(set);
            checkNT1(binding);
        }
        $.compile_options_set_hlsl_register_set_and_binding(options, memAddress(reg), memAddress(set), memAddress(binding));
    }

    /** {@code void shaderc_compile_options_set_hlsl_register_set_and_binding(shaderc_compile_options_t options, char const * reg, char const * set, char const * binding)} */
    public static void shaderc_compile_options_set_hlsl_register_set_and_binding(@NativeType("shaderc_compile_options_t") long options, @NativeType("char const *") CharSequence reg, @NativeType("char const *") CharSequence set, @NativeType("char const *") CharSequence binding) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(reg, true);
            var regEncoded = stack.getPointerAddress();
            stack.nUTF8(set, true);
            var setEncoded = stack.getPointerAddress();
            stack.nUTF8(binding, true);
            var bindingEncoded = stack.getPointerAddress();
            $.compile_options_set_hlsl_register_set_and_binding(options, regEncoded, setEncoded, bindingEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ shaderc_compile_options_set_hlsl_functionality1 ] ---

    /** {@code void shaderc_compile_options_set_hlsl_functionality1(shaderc_compile_options_t options, bool enable)} */
    public static void shaderc_compile_options_set_hlsl_functionality1(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean enable) {
        $.compile_options_set_hlsl_functionality1(options, enable);
    }

    // --- [ shaderc_compile_options_set_hlsl_16bit_types ] ---

    /** {@code void shaderc_compile_options_set_hlsl_16bit_types(shaderc_compile_options_t options, bool enable)} */
    public static void shaderc_compile_options_set_hlsl_16bit_types(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean enable) {
        $.compile_options_set_hlsl_16bit_types(options, enable);
    }

    // --- [ shaderc_compile_options_set_vulkan_rules_relaxed ] ---

    /** {@code void shaderc_compile_options_set_vulkan_rules_relaxed(shaderc_compile_options_t options, bool enable)} */
    public static void shaderc_compile_options_set_vulkan_rules_relaxed(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean enable) {
        $.compile_options_set_vulkan_rules_relaxed(options, enable);
    }

    // --- [ shaderc_compile_options_set_invert_y ] ---

    /** {@code void shaderc_compile_options_set_invert_y(shaderc_compile_options_t options, bool enable)} */
    public static void shaderc_compile_options_set_invert_y(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean enable) {
        $.compile_options_set_invert_y(options, enable);
    }

    // --- [ shaderc_compile_options_set_nan_clamp ] ---

    /** {@code void shaderc_compile_options_set_nan_clamp(shaderc_compile_options_t options, bool enable)} */
    public static void shaderc_compile_options_set_nan_clamp(@NativeType("shaderc_compile_options_t") long options, @NativeType("bool") boolean enable) {
        $.compile_options_set_nan_clamp(options, enable);
    }

    // --- [ shaderc_compile_into_spv ] ---

    /** {@code shaderc_compilation_result_t shaderc_compile_into_spv(shaderc_compiler_t const compiler, char const * source_text, size_t source_text_size, shaderc_shader_kind shader_kind, char const * input_file_name, char const * entry_point_name, shaderc_compile_options_t const additional_options)} */
    public static @NativeType("shaderc_compilation_result_t") long shaderc_compile_into_spv(@NativeType("shaderc_compiler_t const") long compiler, @NativeType("char const *") ByteBuffer source_text, @NativeType("shaderc_shader_kind") int shader_kind, @NativeType("char const *") ByteBuffer input_file_name, @NativeType("char const *") ByteBuffer entry_point_name, @NativeType("shaderc_compile_options_t const") long additional_options) {
        if (CHECKS) {
            checkNT1(input_file_name);
            checkNT1(entry_point_name);
        }
        return $.compile_into_spv(compiler, memAddress(source_text), (long)source_text.remaining(), shader_kind, memAddress(input_file_name), memAddress(entry_point_name), additional_options);
    }

    /** {@code shaderc_compilation_result_t shaderc_compile_into_spv(shaderc_compiler_t const compiler, char const * source_text, size_t source_text_size, shaderc_shader_kind shader_kind, char const * input_file_name, char const * entry_point_name, shaderc_compile_options_t const additional_options)} */
    public static @NativeType("shaderc_compilation_result_t") long shaderc_compile_into_spv(@NativeType("shaderc_compiler_t const") long compiler, @NativeType("char const *") CharSequence source_text, @NativeType("shaderc_shader_kind") int shader_kind, @NativeType("char const *") CharSequence input_file_name, @NativeType("char const *") CharSequence entry_point_name, @NativeType("shaderc_compile_options_t const") long additional_options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var source_textEncodedLength = stack.nUTF8(source_text, false);
            var source_textEncoded = stack.getPointerAddress();
            stack.nUTF8(input_file_name, true);
            var input_file_nameEncoded = stack.getPointerAddress();
            stack.nUTF8(entry_point_name, true);
            var entry_point_nameEncoded = stack.getPointerAddress();
            return $.compile_into_spv(compiler, source_textEncoded, source_textEncodedLength, shader_kind, input_file_nameEncoded, entry_point_nameEncoded, additional_options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ shaderc_compile_into_spv_assembly ] ---

    /** {@code shaderc_compilation_result_t shaderc_compile_into_spv_assembly(shaderc_compiler_t const compiler, char const * source_text, size_t source_text_size, shaderc_shader_kind shader_kind, char const * input_file_name, char const * entry_point_name, shaderc_compile_options_t const additional_options)} */
    public static @NativeType("shaderc_compilation_result_t") long shaderc_compile_into_spv_assembly(@NativeType("shaderc_compiler_t const") long compiler, @NativeType("char const *") ByteBuffer source_text, @NativeType("shaderc_shader_kind") int shader_kind, @NativeType("char const *") ByteBuffer input_file_name, @NativeType("char const *") ByteBuffer entry_point_name, @NativeType("shaderc_compile_options_t const") long additional_options) {
        if (CHECKS) {
            checkNT1(input_file_name);
            checkNT1(entry_point_name);
        }
        return $.compile_into_spv_assembly(compiler, memAddress(source_text), (long)source_text.remaining(), shader_kind, memAddress(input_file_name), memAddress(entry_point_name), additional_options);
    }

    /** {@code shaderc_compilation_result_t shaderc_compile_into_spv_assembly(shaderc_compiler_t const compiler, char const * source_text, size_t source_text_size, shaderc_shader_kind shader_kind, char const * input_file_name, char const * entry_point_name, shaderc_compile_options_t const additional_options)} */
    public static @NativeType("shaderc_compilation_result_t") long shaderc_compile_into_spv_assembly(@NativeType("shaderc_compiler_t const") long compiler, @NativeType("char const *") CharSequence source_text, @NativeType("shaderc_shader_kind") int shader_kind, @NativeType("char const *") CharSequence input_file_name, @NativeType("char const *") CharSequence entry_point_name, @NativeType("shaderc_compile_options_t const") long additional_options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var source_textEncodedLength = stack.nUTF8(source_text, false);
            var source_textEncoded = stack.getPointerAddress();
            stack.nUTF8(input_file_name, true);
            var input_file_nameEncoded = stack.getPointerAddress();
            stack.nUTF8(entry_point_name, true);
            var entry_point_nameEncoded = stack.getPointerAddress();
            return $.compile_into_spv_assembly(compiler, source_textEncoded, source_textEncodedLength, shader_kind, input_file_nameEncoded, entry_point_nameEncoded, additional_options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ shaderc_compile_into_preprocessed_text ] ---

    /** {@code shaderc_compilation_result_t shaderc_compile_into_preprocessed_text(shaderc_compiler_t const compiler, char const * source_text, size_t source_text_size, shaderc_shader_kind shader_kind, char const * input_file_name, char const * entry_point_name, shaderc_compile_options_t const additional_options)} */
    public static @NativeType("shaderc_compilation_result_t") long shaderc_compile_into_preprocessed_text(@NativeType("shaderc_compiler_t const") long compiler, @NativeType("char const *") ByteBuffer source_text, @NativeType("shaderc_shader_kind") int shader_kind, @NativeType("char const *") ByteBuffer input_file_name, @NativeType("char const *") ByteBuffer entry_point_name, @NativeType("shaderc_compile_options_t const") long additional_options) {
        if (CHECKS) {
            checkNT1(input_file_name);
            checkNT1(entry_point_name);
        }
        return $.compile_into_preprocessed_text(compiler, memAddress(source_text), (long)source_text.remaining(), shader_kind, memAddress(input_file_name), memAddress(entry_point_name), additional_options);
    }

    /** {@code shaderc_compilation_result_t shaderc_compile_into_preprocessed_text(shaderc_compiler_t const compiler, char const * source_text, size_t source_text_size, shaderc_shader_kind shader_kind, char const * input_file_name, char const * entry_point_name, shaderc_compile_options_t const additional_options)} */
    public static @NativeType("shaderc_compilation_result_t") long shaderc_compile_into_preprocessed_text(@NativeType("shaderc_compiler_t const") long compiler, @NativeType("char const *") CharSequence source_text, @NativeType("shaderc_shader_kind") int shader_kind, @NativeType("char const *") CharSequence input_file_name, @NativeType("char const *") CharSequence entry_point_name, @NativeType("shaderc_compile_options_t const") long additional_options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var source_textEncodedLength = stack.nUTF8(source_text, false);
            var source_textEncoded = stack.getPointerAddress();
            stack.nUTF8(input_file_name, true);
            var input_file_nameEncoded = stack.getPointerAddress();
            stack.nUTF8(entry_point_name, true);
            var entry_point_nameEncoded = stack.getPointerAddress();
            return $.compile_into_preprocessed_text(compiler, source_textEncoded, source_textEncodedLength, shader_kind, input_file_nameEncoded, entry_point_nameEncoded, additional_options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ shaderc_assemble_into_spv ] ---

    /** {@code shaderc_compilation_result_t shaderc_assemble_into_spv(shaderc_compiler_t const compiler, char const * source_assembly, size_t source_assembly_size, shaderc_compile_options_t const additional_options)} */
    public static @NativeType("shaderc_compilation_result_t") long shaderc_assemble_into_spv(@NativeType("shaderc_compiler_t const") long compiler, @NativeType("char const *") ByteBuffer source_assembly, @NativeType("shaderc_compile_options_t const") long additional_options) {
        return $.assemble_into_spv(compiler, memAddress(source_assembly), (long)source_assembly.remaining(), additional_options);
    }

    /** {@code shaderc_compilation_result_t shaderc_assemble_into_spv(shaderc_compiler_t const compiler, char const * source_assembly, size_t source_assembly_size, shaderc_compile_options_t const additional_options)} */
    public static @NativeType("shaderc_compilation_result_t") long shaderc_assemble_into_spv(@NativeType("shaderc_compiler_t const") long compiler, @NativeType("char const *") CharSequence source_assembly, @NativeType("shaderc_compile_options_t const") long additional_options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var source_assemblyEncodedLength = stack.nUTF8(source_assembly, false);
            var source_assemblyEncoded = stack.getPointerAddress();
            return $.assemble_into_spv(compiler, source_assemblyEncoded, source_assemblyEncodedLength, additional_options);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ shaderc_result_release ] ---

    /** {@code void shaderc_result_release(shaderc_compilation_result_t result)} */
    public static void shaderc_result_release(@NativeType("shaderc_compilation_result_t") long result) {
        $.result_release(result);
    }

    // --- [ shaderc_result_get_length ] ---

    /** {@code size_t shaderc_result_get_length(shaderc_compilation_result_t const result)} */
    public static @NativeType("size_t") long shaderc_result_get_length(@NativeType("shaderc_compilation_result_t const") long result) {
        return $.result_get_length(result);
    }

    // --- [ shaderc_result_get_num_warnings ] ---

    /** {@code size_t shaderc_result_get_num_warnings(shaderc_compilation_result_t const result)} */
    public static @NativeType("size_t") long shaderc_result_get_num_warnings(@NativeType("shaderc_compilation_result_t const") long result) {
        return $.result_get_num_warnings(result);
    }

    // --- [ shaderc_result_get_num_errors ] ---

    /** {@code size_t shaderc_result_get_num_errors(shaderc_compilation_result_t const result)} */
    public static @NativeType("size_t") long shaderc_result_get_num_errors(@NativeType("shaderc_compilation_result_t const") long result) {
        return $.result_get_num_errors(result);
    }

    // --- [ shaderc_result_get_compilation_status ] ---

    /** {@code shaderc_compilation_status shaderc_result_get_compilation_status(shaderc_compilation_result_t const result)} */
    public static @NativeType("shaderc_compilation_status") int shaderc_result_get_compilation_status(@NativeType("shaderc_compilation_result_t const") long result) {
        return $.result_get_compilation_status(result);
    }

    // --- [ shaderc_result_get_bytes ] ---

    /** {@code char const * shaderc_result_get_bytes(shaderc_compilation_result_t const result)} */
    public static @Nullable @NativeType("char const *") ByteBuffer shaderc_result_get_bytes(@NativeType("shaderc_compilation_result_t const") long result) {
        var __result = $.result_get_bytes(result);
        return memByteBufferSafe(__result, (int)shaderc_result_get_length(result));
    }

    /** {@code char const * shaderc_result_get_bytes(shaderc_compilation_result_t const result)} */
    public static @Nullable @NativeType("char const *") ByteBuffer shaderc_result_get_bytes(@NativeType("shaderc_compilation_result_t const") long result, long length) {
        var __result = $.result_get_bytes(result);
        return memByteBufferSafe(__result, (int)length);
    }

    // --- [ shaderc_result_get_error_message ] ---

    /** {@code char const * shaderc_result_get_error_message(shaderc_compilation_result_t const result)} */
    public static @Nullable @NativeType("char const *") String shaderc_result_get_error_message(@NativeType("shaderc_compilation_result_t const") long result) {
        var __result = $.result_get_error_message(result);
        return memUTF8Safe(__result);
    }

    // --- [ shaderc_get_spv_version ] ---

    /** {@code void shaderc_get_spv_version(unsigned int * version, unsigned int * revision)} */
    public static void shaderc_get_spv_version(@NativeType("unsigned int *") IntBuffer version, @NativeType("unsigned int *") IntBuffer revision) {
        if (CHECKS) {
            check(version, 1);
            check(revision, 1);
        }
        $.get_spv_version(memAddress(version), memAddress(revision));
    }

    // --- [ shaderc_parse_version_profile ] ---

    /** {@code bool shaderc_parse_version_profile(char const * str, int * version, shaderc_profile * profile)} */
    public static @NativeType("bool") boolean shaderc_parse_version_profile(@NativeType("char const *") ByteBuffer str, @NativeType("int *") IntBuffer version, @NativeType("shaderc_profile *") IntBuffer profile) {
        if (CHECKS) {
            checkNT1(str);
            check(version, 1);
            check(profile, 1);
        }
        return $.parse_version_profile(memAddress(str), memAddress(version), memAddress(profile));
    }

    /** {@code bool shaderc_parse_version_profile(char const * str, int * version, shaderc_profile * profile)} */
    public static @NativeType("bool") boolean shaderc_parse_version_profile(@NativeType("char const *") CharSequence str, @NativeType("int *") IntBuffer version, @NativeType("shaderc_profile *") IntBuffer profile) {
        if (CHECKS) {
            check(version, 1);
            check(profile, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.parse_version_profile(strEncoded, memAddress(version), memAddress(profile));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}