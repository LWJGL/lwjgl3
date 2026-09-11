/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMLTO {

    private static final SharedLibrary LTO = Library.loadNative(LLVMLTO.class, "org.lwjgl.llvm", Configuration.LLVM_LTO_LIBRARY_NAME, "LTO");

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(LTO, LLVMCore.LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("lto_")
    public interface Binding {
        @FFMPointer long get_version();
        @FFMPointer long get_error_message();
        boolean module_is_object_file(@FFMPointer long path);
        boolean module_is_object_file_for_target(@FFMPointer long path, @FFMPointer long target_triple_prefix);
        boolean module_has_objc_category(@FFMPointer long mem, long length);
        boolean module_is_object_file_in_memory(@FFMPointer long mem, long length);
        boolean module_is_object_file_in_memory_for_target(@FFMPointer long mem, long length, @FFMPointer long target_triple_prefix);
        @FFMPointer long module_create(@FFMPointer long path);
        @FFMPointer long module_create_from_memory(@FFMPointer long mem, long length);
        @FFMPointer long module_create_from_memory_with_path(@FFMPointer long mem, long length, @FFMPointer long path);
        @FFMPointer long module_create_in_local_context(@FFMPointer long mem, long length, @FFMPointer long path);
        @FFMPointer long module_create_in_codegen_context(@FFMPointer long mem, long length, @FFMPointer long path, @FFMPointer long cg);
        @FFMPointer long module_create_from_fd(int fd, @FFMPointer long path, long file_size);
        @FFMPointer long module_create_from_fd_at_offset(int fd, @FFMPointer long path, long file_size, long map_size, long offset);
        void module_dispose(@FFMPointer long mod);
        @FFMPointer long module_get_target_triple(@FFMPointer long mod);
        void module_set_target_triple(@FFMPointer long mod, @FFMPointer long triple);
        int module_get_num_symbols(@FFMPointer long mod);
        @FFMPointer long module_get_symbol_name(@FFMPointer long mod, @FFMUnsigned int index);
        int module_get_symbol_attribute(@FFMPointer long mod, @FFMUnsigned int index);
        int module_get_num_asm_undef_symbols(@FFMPointer long mod);
        @FFMPointer long module_get_asm_undef_symbol_name(@FFMPointer long mod, @FFMUnsigned int index);
        @FFMPointer long module_get_linkeropts(@FFMPointer long mod);
        boolean module_get_macho_cputype(@FFMPointer long mod, @FFMPointer long out_cputype, @FFMPointer long out_cpusubtype);
        boolean module_has_ctor_dtor(@FFMPointer long mod);
        void codegen_set_diagnostic_handler(@FFMPointer long cg, @FFMPointer long handler, @FFMPointer long ctxt);
        @FFMPointer long codegen_create();
        @FFMPointer long codegen_create_in_local_context();
        void codegen_dispose(@FFMPointer long cg);
        boolean codegen_add_module(@FFMPointer long cg, @FFMPointer long mod);
        void codegen_set_module(@FFMPointer long cg, @FFMPointer long mod);
        boolean codegen_set_debug_model(@FFMPointer long cg, @FFMUnsigned int model);
        boolean codegen_set_pic_model(@FFMPointer long cg, @FFMUnsigned int model);
        void codegen_set_cpu(@FFMPointer long cg, @FFMPointer long cpu);
        void codegen_set_assembler_path(@FFMPointer long cg, @FFMPointer long path);
        void codegen_set_assembler_args(@FFMPointer long cg, @FFMPointer long args, int nargs);
        void codegen_add_must_preserve_symbol(@FFMPointer long cg, @FFMPointer long symbol);
        boolean codegen_write_merged_modules(@FFMPointer long cg, @FFMPointer long path);
        @FFMPointer long codegen_compile(@FFMPointer long cg, @FFMPointer long length);
        boolean codegen_compile_to_file(@FFMPointer long cg, @FFMPointer long name);
        boolean codegen_optimize(@FFMPointer long cg);
        @FFMPointer long codegen_compile_optimized(@FFMPointer long cg, @FFMPointer long length);
        int api_version();
        void set_debug_options(@FFMPointer long options, int number);
        void codegen_debug_options(@FFMPointer long cg, @FFMPointer long options);
        void codegen_debug_options_array(@FFMPointer long cg, @FFMPointer long options, int number);
        void initialize_disassembler();
        void codegen_set_should_internalize(@FFMPointer long cg, boolean ShouldInternalize);
        void codegen_set_should_embed_uselists(@FFMPointer long cg, boolean ShouldEmbedUselists);
        @FFMPointer long input_create(@FFMPointer long buffer, long buffer_size, @FFMPointer long path);
        void input_dispose(@FFMPointer long input);
        int input_get_num_dependent_libraries(@FFMPointer long input);
        @FFMPointer long input_get_dependent_library(@FFMPointer long input, long index, @FFMPointer long size);
        @FFMPointer long runtime_lib_symbols_list(@FFMPointer long size);
        @FFMNoPrefix
        @FFMPointer long thinlto_create_codegen();
        @FFMNoPrefix
        void thinlto_codegen_dispose(@FFMPointer long cg);
        @FFMNoPrefix
        void thinlto_codegen_add_module(@FFMPointer long cg, @FFMPointer long identifier, @FFMPointer long data, int length);
        @FFMNoPrefix
        void thinlto_codegen_process(@FFMPointer long cg);
        @FFMNoPrefix
        int thinlto_module_get_num_objects(@FFMPointer long cg);
        @FFMNoPrefix
        @FFMByValue LTOObjectBuffer.FFM thinlto_module_get_object(SegmentAllocator __allocator, @FFMPointer long cg, @FFMUnsigned int index);
        @FFMNoPrefix
        int thinlto_module_get_num_object_files(@FFMPointer long cg);
        @FFMNoPrefix
        @FFMPointer long thinlto_module_get_object_file(@FFMPointer long cg, @FFMUnsigned int index);
        @FFMNoPrefix
        boolean thinlto_codegen_set_pic_model(@FFMPointer long cg, @FFMUnsigned int model);
        @FFMNoPrefix
        void thinlto_codegen_set_savetemps_dir(@FFMPointer long cg, @FFMPointer long save_temps_dir);
        @FFMNoPrefix
        void thinlto_set_generated_objects_dir(@FFMPointer long cg, @FFMPointer long save_temps_dir);
        @FFMNoPrefix
        void thinlto_codegen_set_cpu(@FFMPointer long cg, @FFMPointer long cpu);
        @FFMNoPrefix
        void thinlto_codegen_disable_codegen(@FFMPointer long cg, boolean disable);
        @FFMNoPrefix
        void thinlto_codegen_set_codegen_only(@FFMPointer long cg, boolean codegen_only);
        @FFMNoPrefix
        void thinlto_debug_options(@FFMPointer long options, int number);
        boolean module_is_thinlto(@FFMPointer long mod);
        @FFMNoPrefix
        void thinlto_codegen_add_must_preserve_symbol(@FFMPointer long cg, @FFMPointer long name, int length);
        @FFMNoPrefix
        void thinlto_codegen_add_cross_referenced_symbol(@FFMPointer long cg, @FFMPointer long name, int length);
        @FFMNoPrefix
        void thinlto_codegen_set_cache_dir(@FFMPointer long cg, @FFMPointer long cache_dir);
        @FFMNoPrefix
        void thinlto_codegen_set_cache_pruning_interval(@FFMPointer long cg, int interval);
        @FFMNoPrefix
        void thinlto_codegen_set_final_cache_size_relative_to_available_space(@FFMPointer long cg, @FFMUnsigned int percentage);
        @FFMNoPrefix
        void thinlto_codegen_set_cache_entry_expiration(@FFMPointer long cg, @FFMUnsigned int expiration);
        @FFMNoPrefix
        void thinlto_codegen_set_cache_size_bytes(@FFMPointer long cg, @FFMUnsigned int max_size_bytes);
        @FFMNoPrefix
        void thinlto_codegen_set_cache_size_megabytes(@FFMPointer long cg, @FFMUnsigned int max_size_megabytes);
        @FFMNoPrefix
        void thinlto_codegen_set_cache_size_files(@FFMPointer long cg, @FFMUnsigned int max_size_files);
    }

    /** Returns the LTO {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return LTO;
    }

    public static final int LTOAPI_VERSION = 30;

    public static final int
        LTOSYMBOL_ALIGNMENT_MASK              = 0x0000001F,
        LTOSYMBOL_PERMISSIONS_MASK            = 0x000000E0,
        LTOSYMBOL_PERMISSIONS_CODE            = 0x000000A0,
        LTOSYMBOL_PERMISSIONS_DATA            = 0x000000C0,
        LTOSYMBOL_PERMISSIONS_RODATA          = 0x00000080,
        LTOSYMBOL_DEFINITION_MASK             = 0x00000700,
        LTOSYMBOL_DEFINITION_REGULAR          = 0x00000100,
        LTOSYMBOL_DEFINITION_TENTATIVE        = 0x00000200,
        LTOSYMBOL_DEFINITION_WEAK             = 0x00000300,
        LTOSYMBOL_DEFINITION_UNDEFINED        = 0x00000400,
        LTOSYMBOL_DEFINITION_WEAKUNDEF        = 0x00000500,
        LTOSYMBOL_SCOPE_MASK                  = 0x00003800,
        LTOSYMBOL_SCOPE_INTERNAL              = 0x00000800,
        LTOSYMBOL_SCOPE_HIDDEN                = 0x00001000,
        LTOSYMBOL_SCOPE_PROTECTED             = 0x00002000,
        LTOSYMBOL_SCOPE_DEFAULT               = 0x00001800,
        LTOSYMBOL_SCOPE_DEFAULT_CAN_BE_HIDDEN = 0x00002800,
        LTOSYMBOL_COMDAT                      = 0x00004000,
        LTOSYMBOL_ALIAS                       = 0x00008000;

    public static final int
        LTODEBUG_MODEL_NONE  = 0,
        LTODEBUG_MODEL_DWARF = 1;

    public static final int
        LTOCODEGEN_PIC_MODEL_STATIC         = 0,
        LTOCODEGEN_PIC_MODEL_DYNAMIC        = 1,
        LTOCODEGEN_PIC_MODEL_DYNAMIC_NO_PIC = 2,
        LTOCODEGEN_PIC_MODEL_DEFAULT        = 3;

    public static final int
        LTODS_ERROR   = 0,
        LTODS_WARNING = 1,
        LTODS_REMARK  = 3,
        LTODS_NOTE    = 2;

    protected LLVMLTO() {
        throw new UnsupportedOperationException();
    }

    // --- [ lto_get_version ] ---

    /** {@code char const * lto_get_version(void)} */
    public static @NativeType("char const *") String lto_get_version() {
        var __result = $.get_version();
        return memUTF8(__result);
    }

    // --- [ lto_get_error_message ] ---

    /** {@code char const * lto_get_error_message(void)} */
    public static @Nullable @NativeType("char const *") String lto_get_error_message() {
        var __result = $.get_error_message();
        return memUTF8Safe(__result);
    }

    // --- [ lto_module_is_object_file ] ---

    /** {@code lto_bool_t lto_module_is_object_file(char const * path)} */
    public static @NativeType("lto_bool_t") boolean lto_module_is_object_file(@NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.module_is_object_file(memAddress(path));
    }

    /** {@code lto_bool_t lto_module_is_object_file(char const * path)} */
    public static @NativeType("lto_bool_t") boolean lto_module_is_object_file(@NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.module_is_object_file(pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_is_object_file_for_target ] ---

    /** {@code lto_bool_t lto_module_is_object_file_for_target(char const * path, char const * target_triple_prefix)} */
    public static @NativeType("lto_bool_t") boolean lto_module_is_object_file_for_target(@NativeType("char const *") ByteBuffer path, @NativeType("char const *") ByteBuffer target_triple_prefix) {
        if (CHECKS) {
            checkNT1(path);
            checkNT1(target_triple_prefix);
        }
        return $.module_is_object_file_for_target(memAddress(path), memAddress(target_triple_prefix));
    }

    /** {@code lto_bool_t lto_module_is_object_file_for_target(char const * path, char const * target_triple_prefix)} */
    public static @NativeType("lto_bool_t") boolean lto_module_is_object_file_for_target(@NativeType("char const *") CharSequence path, @NativeType("char const *") CharSequence target_triple_prefix) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            stack.nUTF8(target_triple_prefix, true);
            var target_triple_prefixEncoded = stack.getPointerAddress();
            return $.module_is_object_file_for_target(pathEncoded, target_triple_prefixEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_has_objc_category ] ---

    /** {@code lto_bool_t lto_module_has_objc_category(void const * mem, size_t length)} */
    public static @NativeType("lto_bool_t") boolean lto_module_has_objc_category(@NativeType("void const *") ByteBuffer mem) {
        return $.module_has_objc_category(memAddress(mem), (long)mem.remaining());
    }

    // --- [ lto_module_is_object_file_in_memory ] ---

    /** {@code lto_bool_t lto_module_is_object_file_in_memory(void const * mem, size_t length)} */
    public static @NativeType("lto_bool_t") boolean lto_module_is_object_file_in_memory(@NativeType("void const *") ByteBuffer mem) {
        return $.module_is_object_file_in_memory(memAddress(mem), (long)mem.remaining());
    }

    // --- [ lto_module_is_object_file_in_memory_for_target ] ---

    /** {@code lto_bool_t lto_module_is_object_file_in_memory_for_target(void const * mem, size_t length, char const * target_triple_prefix)} */
    public static @NativeType("lto_bool_t") boolean lto_module_is_object_file_in_memory_for_target(@NativeType("void const *") ByteBuffer mem, @NativeType("char const *") ByteBuffer target_triple_prefix) {
        if (CHECKS) {
            checkNT1(target_triple_prefix);
        }
        return $.module_is_object_file_in_memory_for_target(memAddress(mem), (long)mem.remaining(), memAddress(target_triple_prefix));
    }

    /** {@code lto_bool_t lto_module_is_object_file_in_memory_for_target(void const * mem, size_t length, char const * target_triple_prefix)} */
    public static @NativeType("lto_bool_t") boolean lto_module_is_object_file_in_memory_for_target(@NativeType("void const *") ByteBuffer mem, @NativeType("char const *") CharSequence target_triple_prefix) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(target_triple_prefix, true);
            var target_triple_prefixEncoded = stack.getPointerAddress();
            return $.module_is_object_file_in_memory_for_target(memAddress(mem), (long)mem.remaining(), target_triple_prefixEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_create ] ---

    /** {@code lto_module_t lto_module_create(char const * path)} */
    public static @NativeType("lto_module_t") long lto_module_create(@NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.module_create(memAddress(path));
    }

    /** {@code lto_module_t lto_module_create(char const * path)} */
    public static @NativeType("lto_module_t") long lto_module_create(@NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.module_create(pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_create_from_memory ] ---

    /** {@code lto_module_t lto_module_create_from_memory(void const * mem, size_t length)} */
    public static @NativeType("lto_module_t") long lto_module_create_from_memory(@NativeType("void const *") ByteBuffer mem) {
        return $.module_create_from_memory(memAddress(mem), (long)mem.remaining());
    }

    // --- [ lto_module_create_from_memory_with_path ] ---

    /** {@code lto_module_t lto_module_create_from_memory_with_path(void const * mem, size_t length, char const * path)} */
    public static @NativeType("lto_module_t") long lto_module_create_from_memory_with_path(@NativeType("void const *") ByteBuffer mem, @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.module_create_from_memory_with_path(memAddress(mem), (long)mem.remaining(), memAddress(path));
    }

    /** {@code lto_module_t lto_module_create_from_memory_with_path(void const * mem, size_t length, char const * path)} */
    public static @NativeType("lto_module_t") long lto_module_create_from_memory_with_path(@NativeType("void const *") ByteBuffer mem, @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.module_create_from_memory_with_path(memAddress(mem), (long)mem.remaining(), pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_create_in_local_context ] ---

    /** {@code lto_module_t lto_module_create_in_local_context(void const * mem, size_t length, char const * path)} */
    public static @NativeType("lto_module_t") long lto_module_create_in_local_context(@NativeType("void const *") ByteBuffer mem, @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.module_create_in_local_context(memAddress(mem), (long)mem.remaining(), memAddress(path));
    }

    /** {@code lto_module_t lto_module_create_in_local_context(void const * mem, size_t length, char const * path)} */
    public static @NativeType("lto_module_t") long lto_module_create_in_local_context(@NativeType("void const *") ByteBuffer mem, @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.module_create_in_local_context(memAddress(mem), (long)mem.remaining(), pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_create_in_codegen_context ] ---

    /** {@code lto_module_t lto_module_create_in_codegen_context(void const * mem, size_t length, char const * path, lto_code_gen_t cg)} */
    public static @NativeType("lto_module_t") long lto_module_create_in_codegen_context(@NativeType("void const *") ByteBuffer mem, @NativeType("char const *") ByteBuffer path, @NativeType("lto_code_gen_t") long cg) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.module_create_in_codegen_context(memAddress(mem), (long)mem.remaining(), memAddress(path), cg);
    }

    /** {@code lto_module_t lto_module_create_in_codegen_context(void const * mem, size_t length, char const * path, lto_code_gen_t cg)} */
    public static @NativeType("lto_module_t") long lto_module_create_in_codegen_context(@NativeType("void const *") ByteBuffer mem, @NativeType("char const *") CharSequence path, @NativeType("lto_code_gen_t") long cg) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.module_create_in_codegen_context(memAddress(mem), (long)mem.remaining(), pathEncoded, cg);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_create_from_fd ] ---

    /** {@code lto_module_t lto_module_create_from_fd(int fd, char const * path, size_t file_size)} */
    public static @NativeType("lto_module_t") long lto_module_create_from_fd(int fd, @NativeType("char const *") ByteBuffer path, @NativeType("size_t") long file_size) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.module_create_from_fd(fd, memAddress(path), file_size);
    }

    /** {@code lto_module_t lto_module_create_from_fd(int fd, char const * path, size_t file_size)} */
    public static @NativeType("lto_module_t") long lto_module_create_from_fd(int fd, @NativeType("char const *") CharSequence path, @NativeType("size_t") long file_size) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.module_create_from_fd(fd, pathEncoded, file_size);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_create_from_fd_at_offset ] ---

    /** {@code lto_module_t lto_module_create_from_fd_at_offset(int fd, char const * path, size_t file_size, size_t map_size, off_t offset)} */
    public static @NativeType("lto_module_t") long lto_module_create_from_fd_at_offset(int fd, @NativeType("char const *") ByteBuffer path, @NativeType("size_t") long file_size, @NativeType("size_t") long map_size, @NativeType("off_t") long offset) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.module_create_from_fd_at_offset(fd, memAddress(path), file_size, map_size, offset);
    }

    /** {@code lto_module_t lto_module_create_from_fd_at_offset(int fd, char const * path, size_t file_size, size_t map_size, off_t offset)} */
    public static @NativeType("lto_module_t") long lto_module_create_from_fd_at_offset(int fd, @NativeType("char const *") CharSequence path, @NativeType("size_t") long file_size, @NativeType("size_t") long map_size, @NativeType("off_t") long offset) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.module_create_from_fd_at_offset(fd, pathEncoded, file_size, map_size, offset);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_dispose ] ---

    /** {@code void lto_module_dispose(lto_module_t mod)} */
    public static void lto_module_dispose(@NativeType("lto_module_t") long mod) {
        $.module_dispose(mod);
    }

    // --- [ lto_module_get_target_triple ] ---

    /** {@code char const * lto_module_get_target_triple(lto_module_t mod)} */
    public static @Nullable @NativeType("char const *") String lto_module_get_target_triple(@NativeType("lto_module_t") long mod) {
        var __result = $.module_get_target_triple(mod);
        return memUTF8Safe(__result);
    }

    // --- [ lto_module_set_target_triple ] ---

    /** {@code void lto_module_set_target_triple(lto_module_t mod, char const * triple)} */
    public static void lto_module_set_target_triple(@NativeType("lto_module_t") long mod, @NativeType("char const *") ByteBuffer triple) {
        if (CHECKS) {
            checkNT1(triple);
        }
        $.module_set_target_triple(mod, memAddress(triple));
    }

    /** {@code void lto_module_set_target_triple(lto_module_t mod, char const * triple)} */
    public static void lto_module_set_target_triple(@NativeType("lto_module_t") long mod, @NativeType("char const *") CharSequence triple) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(triple, true);
            var tripleEncoded = stack.getPointerAddress();
            $.module_set_target_triple(mod, tripleEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_module_get_num_symbols ] ---

    /** {@code unsigned int lto_module_get_num_symbols(lto_module_t mod)} */
    public static @NativeType("unsigned int") int lto_module_get_num_symbols(@NativeType("lto_module_t") long mod) {
        return $.module_get_num_symbols(mod);
    }

    // --- [ lto_module_get_symbol_name ] ---

    /** {@code char const * lto_module_get_symbol_name(lto_module_t mod, unsigned int index)} */
    public static @Nullable @NativeType("char const *") String lto_module_get_symbol_name(@NativeType("lto_module_t") long mod, @NativeType("unsigned int") int index) {
        var __result = $.module_get_symbol_name(mod, index);
        return memUTF8Safe(__result);
    }

    // --- [ lto_module_get_symbol_attribute ] ---

    /** {@code lto_symbol_attributes lto_module_get_symbol_attribute(lto_module_t mod, unsigned int index)} */
    public static @NativeType("lto_symbol_attributes") int lto_module_get_symbol_attribute(@NativeType("lto_module_t") long mod, @NativeType("unsigned int") int index) {
        return $.module_get_symbol_attribute(mod, index);
    }

    // --- [ lto_module_get_num_asm_undef_symbols ] ---

    /** {@code unsigned int lto_module_get_num_asm_undef_symbols(lto_module_t mod)} */
    public static @NativeType("unsigned int") int lto_module_get_num_asm_undef_symbols(@NativeType("lto_module_t") long mod) {
        return $.module_get_num_asm_undef_symbols(mod);
    }

    // --- [ lto_module_get_asm_undef_symbol_name ] ---

    /** {@code char const * lto_module_get_asm_undef_symbol_name(lto_module_t mod, unsigned int index)} */
    public static @Nullable @NativeType("char const *") String lto_module_get_asm_undef_symbol_name(@NativeType("lto_module_t") long mod, @NativeType("unsigned int") int index) {
        var __result = $.module_get_asm_undef_symbol_name(mod, index);
        return memUTF8Safe(__result);
    }

    // --- [ lto_module_get_linkeropts ] ---

    /** {@code char const * lto_module_get_linkeropts(lto_module_t mod)} */
    public static @Nullable @NativeType("char const *") String lto_module_get_linkeropts(@NativeType("lto_module_t") long mod) {
        var __result = $.module_get_linkeropts(mod);
        return memUTF8Safe(__result);
    }

    // --- [ lto_module_get_macho_cputype ] ---

    /** {@code lto_bool_t lto_module_get_macho_cputype(lto_module_t mod, unsigned int * out_cputype, unsigned int * out_cpusubtype)} */
    public static @NativeType("lto_bool_t") boolean lto_module_get_macho_cputype(@NativeType("lto_module_t") long mod, @NativeType("unsigned int *") IntBuffer out_cputype, @NativeType("unsigned int *") IntBuffer out_cpusubtype) {
        if (CHECKS) {
            check(out_cputype, 1);
            check(out_cpusubtype, 1);
        }
        return $.module_get_macho_cputype(mod, memAddress(out_cputype), memAddress(out_cpusubtype));
    }

    // --- [ lto_module_has_ctor_dtor ] ---

    /** {@code lto_bool_t lto_module_has_ctor_dtor(lto_module_t mod)} */
    public static @NativeType("lto_bool_t") boolean lto_module_has_ctor_dtor(@NativeType("lto_module_t") long mod) {
        return $.module_has_ctor_dtor(mod);
    }

    // --- [ lto_codegen_set_diagnostic_handler ] ---

    /** {@code void lto_codegen_set_diagnostic_handler(lto_code_gen_t cg, void (*) (lto_codegen_diagnostic_severity_t, char const *, void *) handler, void * ctxt)} */
    public static void lto_codegen_set_diagnostic_handler(@NativeType("lto_code_gen_t") long cg, @NativeType("void (*) (lto_codegen_diagnostic_severity_t, char const *, void *)") LTODiagnosticHandler handler, @NativeType("void *") long ctxt) {
        $.codegen_set_diagnostic_handler(cg, handler.address(), ctxt);
    }

    // --- [ lto_codegen_create ] ---

    /** {@code lto_code_gen_t lto_codegen_create(void)} */
    public static @NativeType("lto_code_gen_t") long lto_codegen_create() {
        return $.codegen_create();
    }

    // --- [ lto_codegen_create_in_local_context ] ---

    /** {@code lto_code_gen_t lto_codegen_create_in_local_context(void)} */
    public static @NativeType("lto_code_gen_t") long lto_codegen_create_in_local_context() {
        return $.codegen_create_in_local_context();
    }

    // --- [ lto_codegen_dispose ] ---

    /** {@code void lto_codegen_dispose(lto_code_gen_t cg)} */
    public static void lto_codegen_dispose(@NativeType("lto_code_gen_t") long cg) {
        $.codegen_dispose(cg);
    }

    // --- [ lto_codegen_add_module ] ---

    /** {@code lto_bool_t lto_codegen_add_module(lto_code_gen_t cg, lto_module_t mod)} */
    public static @NativeType("lto_bool_t") boolean lto_codegen_add_module(@NativeType("lto_code_gen_t") long cg, @NativeType("lto_module_t") long mod) {
        return $.codegen_add_module(cg, mod);
    }

    // --- [ lto_codegen_set_module ] ---

    /** {@code void lto_codegen_set_module(lto_code_gen_t cg, lto_module_t mod)} */
    public static void lto_codegen_set_module(@NativeType("lto_code_gen_t") long cg, @NativeType("lto_module_t") long mod) {
        $.codegen_set_module(cg, mod);
    }

    // --- [ lto_codegen_set_debug_model ] ---

    /** {@code lto_bool_t lto_codegen_set_debug_model(lto_code_gen_t cg, lto_debug_model model)} */
    public static @NativeType("lto_bool_t") boolean lto_codegen_set_debug_model(@NativeType("lto_code_gen_t") long cg, @NativeType("lto_debug_model") int model) {
        return $.codegen_set_debug_model(cg, model);
    }

    // --- [ lto_codegen_set_pic_model ] ---

    /** {@code lto_bool_t lto_codegen_set_pic_model(lto_code_gen_t cg, lto_codegen_model model)} */
    public static @NativeType("lto_bool_t") boolean lto_codegen_set_pic_model(@NativeType("lto_code_gen_t") long cg, @NativeType("lto_codegen_model") int model) {
        return $.codegen_set_pic_model(cg, model);
    }

    // --- [ lto_codegen_set_cpu ] ---

    /** {@code void lto_codegen_set_cpu(lto_code_gen_t cg, char const * cpu)} */
    public static void lto_codegen_set_cpu(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer cpu) {
        if (CHECKS) {
            checkNT1(cpu);
        }
        $.codegen_set_cpu(cg, memAddress(cpu));
    }

    /** {@code void lto_codegen_set_cpu(lto_code_gen_t cg, char const * cpu)} */
    public static void lto_codegen_set_cpu(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") CharSequence cpu) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(cpu, true);
            var cpuEncoded = stack.getPointerAddress();
            $.codegen_set_cpu(cg, cpuEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_codegen_set_assembler_path ] ---

    /** {@code void lto_codegen_set_assembler_path(lto_code_gen_t cg, char const * path)} */
    public static void lto_codegen_set_assembler_path(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        $.codegen_set_assembler_path(cg, memAddress(path));
    }

    /** {@code void lto_codegen_set_assembler_path(lto_code_gen_t cg, char const * path)} */
    public static void lto_codegen_set_assembler_path(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            $.codegen_set_assembler_path(cg, pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_codegen_set_assembler_args ] ---

    /** {@code void lto_codegen_set_assembler_args(lto_code_gen_t cg, char const ** args, int nargs)} */
    public static void lto_codegen_set_assembler_args(@NativeType("lto_code_gen_t") long cg, @NativeType("char const **") PointerBuffer args) {
        $.codegen_set_assembler_args(cg, memAddress(args), args.remaining());
    }

    // --- [ lto_codegen_add_must_preserve_symbol ] ---

    /** {@code void lto_codegen_add_must_preserve_symbol(lto_code_gen_t cg, char const * symbol)} */
    public static void lto_codegen_add_must_preserve_symbol(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer symbol) {
        if (CHECKS) {
            checkNT1(symbol);
        }
        $.codegen_add_must_preserve_symbol(cg, memAddress(symbol));
    }

    /** {@code void lto_codegen_add_must_preserve_symbol(lto_code_gen_t cg, char const * symbol)} */
    public static void lto_codegen_add_must_preserve_symbol(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") CharSequence symbol) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(symbol, true);
            var symbolEncoded = stack.getPointerAddress();
            $.codegen_add_must_preserve_symbol(cg, symbolEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_codegen_write_merged_modules ] ---

    /** {@code lto_bool_t lto_codegen_write_merged_modules(lto_code_gen_t cg, char const * path)} */
    public static @NativeType("lto_bool_t") boolean lto_codegen_write_merged_modules(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.codegen_write_merged_modules(cg, memAddress(path));
    }

    /** {@code lto_bool_t lto_codegen_write_merged_modules(lto_code_gen_t cg, char const * path)} */
    public static @NativeType("lto_bool_t") boolean lto_codegen_write_merged_modules(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.codegen_write_merged_modules(cg, pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_codegen_compile ] ---

    /** {@code void const * lto_codegen_compile(lto_code_gen_t cg, size_t * length)} */
    public static @Nullable @NativeType("void const *") ByteBuffer lto_codegen_compile(@NativeType("lto_code_gen_t") long cg) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var length = stack.callocPointer(1);
        try {
            var __result = $.codegen_compile(cg, memAddress(length));
            return memByteBufferSafe(__result, (int)length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_codegen_compile_to_file ] ---

    /** {@code lto_bool_t lto_codegen_compile_to_file(lto_code_gen_t cg, char const ** name)} */
    public static @NativeType("lto_bool_t") boolean lto_codegen_compile_to_file(@NativeType("lto_code_gen_t") long cg, @NativeType("char const **") PointerBuffer name) {
        if (CHECKS) {
            check(name, 1);
        }
        return $.codegen_compile_to_file(cg, memAddress(name));
    }

    // --- [ lto_codegen_optimize ] ---

    /** {@code lto_bool_t lto_codegen_optimize(lto_code_gen_t cg)} */
    public static @NativeType("lto_bool_t") boolean lto_codegen_optimize(@NativeType("lto_code_gen_t") long cg) {
        return $.codegen_optimize(cg);
    }

    // --- [ lto_codegen_compile_optimized ] ---

    /** {@code void const * lto_codegen_compile_optimized(lto_code_gen_t cg, size_t * length)} */
    public static @Nullable @NativeType("void const *") ByteBuffer lto_codegen_compile_optimized(@NativeType("lto_code_gen_t") long cg) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var length = stack.callocPointer(1);
        try {
            var __result = $.codegen_compile_optimized(cg, memAddress(length));
            return memByteBufferSafe(__result, (int)length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_api_version ] ---

    /** {@code unsigned int lto_api_version(void)} */
    public static @NativeType("unsigned int") int lto_api_version() {
        return $.api_version();
    }

    // --- [ lto_set_debug_options ] ---

    /** {@code void lto_set_debug_options(char const * const * options, int number)} */
    public static void lto_set_debug_options(@NativeType("char const * const *") PointerBuffer options) {
        $.set_debug_options(memAddress(options), options.remaining());
    }

    // --- [ lto_codegen_debug_options ] ---

    /** {@code void lto_codegen_debug_options(lto_code_gen_t cg, char const * options)} */
    public static void lto_codegen_debug_options(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer options) {
        if (CHECKS) {
            checkNT1(options);
        }
        $.codegen_debug_options(cg, memAddress(options));
    }

    /** {@code void lto_codegen_debug_options(lto_code_gen_t cg, char const * options)} */
    public static void lto_codegen_debug_options(@NativeType("lto_code_gen_t") long cg, @NativeType("char const *") CharSequence options) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(options, true);
            var optionsEncoded = stack.getPointerAddress();
            $.codegen_debug_options(cg, optionsEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_codegen_debug_options_array ] ---

    /** {@code void lto_codegen_debug_options_array(lto_code_gen_t cg, char const * const * options, int number)} */
    public static void lto_codegen_debug_options_array(@NativeType("lto_code_gen_t") long cg, @NativeType("char const * const *") PointerBuffer options) {
        $.codegen_debug_options_array(cg, memAddress(options), options.remaining());
    }

    // --- [ lto_initialize_disassembler ] ---

    /** {@code void lto_initialize_disassembler(void)} */
    public static void lto_initialize_disassembler() {
        $.initialize_disassembler();
    }

    // --- [ lto_codegen_set_should_internalize ] ---

    /** {@code void lto_codegen_set_should_internalize(lto_code_gen_t cg, lto_bool_t ShouldInternalize)} */
    public static void lto_codegen_set_should_internalize(@NativeType("lto_code_gen_t") long cg, @NativeType("lto_bool_t") boolean ShouldInternalize) {
        $.codegen_set_should_internalize(cg, ShouldInternalize);
    }

    // --- [ lto_codegen_set_should_embed_uselists ] ---

    /** {@code void lto_codegen_set_should_embed_uselists(lto_code_gen_t cg, lto_bool_t ShouldEmbedUselists)} */
    public static void lto_codegen_set_should_embed_uselists(@NativeType("lto_code_gen_t") long cg, @NativeType("lto_bool_t") boolean ShouldEmbedUselists) {
        $.codegen_set_should_embed_uselists(cg, ShouldEmbedUselists);
    }

    // --- [ lto_input_create ] ---

    /** {@code lto_input_t lto_input_create(void const * buffer, size_t buffer_size, char const * path)} */
    public static @NativeType("lto_input_t") long lto_input_create(@NativeType("void const *") ByteBuffer buffer, @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.input_create(memAddress(buffer), (long)buffer.remaining(), memAddress(path));
    }

    /** {@code lto_input_t lto_input_create(void const * buffer, size_t buffer_size, char const * path)} */
    public static @NativeType("lto_input_t") long lto_input_create(@NativeType("void const *") ByteBuffer buffer, @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.input_create(memAddress(buffer), (long)buffer.remaining(), pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_input_dispose ] ---

    /** {@code void lto_input_dispose(lto_input_t input)} */
    public static void lto_input_dispose(@NativeType("lto_input_t") long input) {
        $.input_dispose(input);
    }

    // --- [ lto_input_get_num_dependent_libraries ] ---

    /** {@code unsigned lto_input_get_num_dependent_libraries(lto_input_t input)} */
    public static @NativeType("unsigned") int lto_input_get_num_dependent_libraries(@NativeType("lto_input_t") long input) {
        return $.input_get_num_dependent_libraries(input);
    }

    // --- [ lto_input_get_dependent_library ] ---

    /** {@code char const * lto_input_get_dependent_library(lto_input_t input, size_t index, size_t * size)} */
    public static @Nullable @NativeType("char const *") String lto_input_get_dependent_library(@NativeType("lto_input_t") long input, @NativeType("size_t") long index) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var size = stack.callocPointer(1);
            var __result = $.input_get_dependent_library(input, index, memAddress(size));
            return memUTF8Safe(__result, (int)size.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ lto_runtime_lib_symbols_list ] ---

    /** {@code char const * const * lto_runtime_lib_symbols_list(size_t * size)} */
    public static @Nullable @NativeType("char const * const *") PointerBuffer lto_runtime_lib_symbols_list() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var size = stack.callocPointer(1);
        try {
            var __result = $.runtime_lib_symbols_list(memAddress(size));
            return memPointerBufferSafe(__result, (int)size.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ thinlto_create_codegen ] ---

    /** {@code thinlto_code_gen_t thinlto_create_codegen(void)} */
    public static @NativeType("thinlto_code_gen_t") long thinlto_create_codegen() {
        return $.thinlto_create_codegen();
    }

    // --- [ thinlto_codegen_dispose ] ---

    /** {@code void thinlto_codegen_dispose(thinlto_code_gen_t cg)} */
    public static void thinlto_codegen_dispose(@NativeType("thinlto_code_gen_t") long cg) {
        $.thinlto_codegen_dispose(cg);
    }

    // --- [ thinlto_codegen_add_module ] ---

    /** {@code void thinlto_codegen_add_module(thinlto_code_gen_t cg, char const * identifier, char const * data, int length)} */
    public static void thinlto_codegen_add_module(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer identifier, @NativeType("char const *") ByteBuffer data) {
        if (CHECKS) {
            checkNT1(identifier);
        }
        $.thinlto_codegen_add_module(cg, memAddress(identifier), memAddress(data), data.remaining());
    }

    /** {@code void thinlto_codegen_add_module(thinlto_code_gen_t cg, char const * identifier, char const * data, int length)} */
    public static void thinlto_codegen_add_module(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") CharSequence identifier, @NativeType("char const *") ByteBuffer data) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(identifier, true);
            var identifierEncoded = stack.getPointerAddress();
            $.thinlto_codegen_add_module(cg, identifierEncoded, memAddress(data), data.remaining());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ thinlto_codegen_process ] ---

    /** {@code void thinlto_codegen_process(thinlto_code_gen_t cg)} */
    public static void thinlto_codegen_process(@NativeType("thinlto_code_gen_t") long cg) {
        $.thinlto_codegen_process(cg);
    }

    // --- [ thinlto_module_get_num_objects ] ---

    /** {@code unsigned int thinlto_module_get_num_objects(thinlto_code_gen_t cg)} */
    public static @NativeType("unsigned int") int thinlto_module_get_num_objects(@NativeType("thinlto_code_gen_t") long cg) {
        return $.thinlto_module_get_num_objects(cg);
    }

    // --- [ thinlto_module_get_object ] ---

    /** {@code LTOObjectBuffer thinlto_module_get_object(thinlto_code_gen_t cg, unsigned int index)} */
    public static void nthinlto_module_get_object(long cg, int index, long __result) {
        $.thinlto_module_get_object((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), cg, index);
    }

    /** {@code LTOObjectBuffer thinlto_module_get_object(thinlto_code_gen_t cg, unsigned int index)} */
    public static LTOObjectBuffer thinlto_module_get_object(@NativeType("thinlto_code_gen_t") long cg, @NativeType("unsigned int") int index, LTOObjectBuffer __result) {
        nthinlto_module_get_object(cg, index, __result.address());
        return __result;
    }

    // --- [ thinlto_module_get_num_object_files ] ---

    /** {@code unsigned int thinlto_module_get_num_object_files(thinlto_code_gen_t cg)} */
    public static @NativeType("unsigned int") int thinlto_module_get_num_object_files(@NativeType("thinlto_code_gen_t") long cg) {
        return $.thinlto_module_get_num_object_files(cg);
    }

    // --- [ thinlto_module_get_object_file ] ---

    /** {@code char const * thinlto_module_get_object_file(thinlto_code_gen_t cg, unsigned int index)} */
    public static @Nullable @NativeType("char const *") String thinlto_module_get_object_file(@NativeType("thinlto_code_gen_t") long cg, @NativeType("unsigned int") int index) {
        var __result = $.thinlto_module_get_object_file(cg, index);
        return memUTF8Safe(__result);
    }

    // --- [ thinlto_codegen_set_pic_model ] ---

    /** {@code lto_bool_t thinlto_codegen_set_pic_model(thinlto_code_gen_t cg, lto_codegen_model model)} */
    public static @NativeType("lto_bool_t") boolean thinlto_codegen_set_pic_model(@NativeType("thinlto_code_gen_t") long cg, @NativeType("lto_codegen_model") int model) {
        return $.thinlto_codegen_set_pic_model(cg, model);
    }

    // --- [ thinlto_codegen_set_savetemps_dir ] ---

    /** {@code void thinlto_codegen_set_savetemps_dir(thinlto_code_gen_t cg, char const * save_temps_dir)} */
    public static void thinlto_codegen_set_savetemps_dir(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer save_temps_dir) {
        if (CHECKS) {
            checkNT1(save_temps_dir);
        }
        $.thinlto_codegen_set_savetemps_dir(cg, memAddress(save_temps_dir));
    }

    /** {@code void thinlto_codegen_set_savetemps_dir(thinlto_code_gen_t cg, char const * save_temps_dir)} */
    public static void thinlto_codegen_set_savetemps_dir(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") CharSequence save_temps_dir) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(save_temps_dir, true);
            var save_temps_dirEncoded = stack.getPointerAddress();
            $.thinlto_codegen_set_savetemps_dir(cg, save_temps_dirEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ thinlto_set_generated_objects_dir ] ---

    /** {@code void thinlto_set_generated_objects_dir(thinlto_code_gen_t cg, char const * save_temps_dir)} */
    public static void thinlto_set_generated_objects_dir(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer save_temps_dir) {
        if (CHECKS) {
            checkNT1(save_temps_dir);
        }
        $.thinlto_set_generated_objects_dir(cg, memAddress(save_temps_dir));
    }

    /** {@code void thinlto_set_generated_objects_dir(thinlto_code_gen_t cg, char const * save_temps_dir)} */
    public static void thinlto_set_generated_objects_dir(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") CharSequence save_temps_dir) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(save_temps_dir, true);
            var save_temps_dirEncoded = stack.getPointerAddress();
            $.thinlto_set_generated_objects_dir(cg, save_temps_dirEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ thinlto_codegen_set_cpu ] ---

    /** {@code void thinlto_codegen_set_cpu(thinlto_code_gen_t cg, char const * cpu)} */
    public static void thinlto_codegen_set_cpu(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer cpu) {
        if (CHECKS) {
            checkNT1(cpu);
        }
        $.thinlto_codegen_set_cpu(cg, memAddress(cpu));
    }

    /** {@code void thinlto_codegen_set_cpu(thinlto_code_gen_t cg, char const * cpu)} */
    public static void thinlto_codegen_set_cpu(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") CharSequence cpu) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(cpu, true);
            var cpuEncoded = stack.getPointerAddress();
            $.thinlto_codegen_set_cpu(cg, cpuEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ thinlto_codegen_disable_codegen ] ---

    /** {@code void thinlto_codegen_disable_codegen(thinlto_code_gen_t cg, lto_bool_t disable)} */
    public static void thinlto_codegen_disable_codegen(@NativeType("thinlto_code_gen_t") long cg, @NativeType("lto_bool_t") boolean disable) {
        $.thinlto_codegen_disable_codegen(cg, disable);
    }

    // --- [ thinlto_codegen_set_codegen_only ] ---

    /** {@code void thinlto_codegen_set_codegen_only(thinlto_code_gen_t cg, lto_bool_t codegen_only)} */
    public static void thinlto_codegen_set_codegen_only(@NativeType("thinlto_code_gen_t") long cg, @NativeType("lto_bool_t") boolean codegen_only) {
        $.thinlto_codegen_set_codegen_only(cg, codegen_only);
    }

    // --- [ thinlto_debug_options ] ---

    /** {@code void thinlto_debug_options(char const * const * options, int number)} */
    public static void thinlto_debug_options(@NativeType("char const * const *") PointerBuffer options) {
        $.thinlto_debug_options(memAddress(options), options.remaining());
    }

    // --- [ lto_module_is_thinlto ] ---

    /** {@code lto_bool_t lto_module_is_thinlto(lto_module_t mod)} */
    public static @NativeType("lto_bool_t") boolean lto_module_is_thinlto(@NativeType("lto_module_t") long mod) {
        return $.module_is_thinlto(mod);
    }

    // --- [ thinlto_codegen_add_must_preserve_symbol ] ---

    /** {@code void thinlto_codegen_add_must_preserve_symbol(thinlto_code_gen_t cg, char const * name, int length)} */
    public static void thinlto_codegen_add_must_preserve_symbol(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer name) {
        $.thinlto_codegen_add_must_preserve_symbol(cg, memAddress(name), name.remaining());
    }

    /** {@code void thinlto_codegen_add_must_preserve_symbol(thinlto_code_gen_t cg, char const * name, int length)} */
    public static void thinlto_codegen_add_must_preserve_symbol(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var nameEncodedLength = stack.nUTF8(name, false);
            var nameEncoded = stack.getPointerAddress();
            $.thinlto_codegen_add_must_preserve_symbol(cg, nameEncoded, nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ thinlto_codegen_add_cross_referenced_symbol ] ---

    /** {@code void thinlto_codegen_add_cross_referenced_symbol(thinlto_code_gen_t cg, char const * name, int length)} */
    public static void thinlto_codegen_add_cross_referenced_symbol(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer name) {
        $.thinlto_codegen_add_cross_referenced_symbol(cg, memAddress(name), name.remaining());
    }

    /** {@code void thinlto_codegen_add_cross_referenced_symbol(thinlto_code_gen_t cg, char const * name, int length)} */
    public static void thinlto_codegen_add_cross_referenced_symbol(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var nameEncodedLength = stack.nUTF8(name, false);
            var nameEncoded = stack.getPointerAddress();
            $.thinlto_codegen_add_cross_referenced_symbol(cg, nameEncoded, nameEncodedLength);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ thinlto_codegen_set_cache_dir ] ---

    /** {@code void thinlto_codegen_set_cache_dir(thinlto_code_gen_t cg, char const * cache_dir)} */
    public static void thinlto_codegen_set_cache_dir(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") ByteBuffer cache_dir) {
        if (CHECKS) {
            checkNT1(cache_dir);
        }
        $.thinlto_codegen_set_cache_dir(cg, memAddress(cache_dir));
    }

    /** {@code void thinlto_codegen_set_cache_dir(thinlto_code_gen_t cg, char const * cache_dir)} */
    public static void thinlto_codegen_set_cache_dir(@NativeType("thinlto_code_gen_t") long cg, @NativeType("char const *") CharSequence cache_dir) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(cache_dir, true);
            var cache_dirEncoded = stack.getPointerAddress();
            $.thinlto_codegen_set_cache_dir(cg, cache_dirEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ thinlto_codegen_set_cache_pruning_interval ] ---

    /** {@code void thinlto_codegen_set_cache_pruning_interval(thinlto_code_gen_t cg, int interval)} */
    public static void thinlto_codegen_set_cache_pruning_interval(@NativeType("thinlto_code_gen_t") long cg, int interval) {
        $.thinlto_codegen_set_cache_pruning_interval(cg, interval);
    }

    // --- [ thinlto_codegen_set_final_cache_size_relative_to_available_space ] ---

    /** {@code void thinlto_codegen_set_final_cache_size_relative_to_available_space(thinlto_code_gen_t cg, unsigned int percentage)} */
    public static void thinlto_codegen_set_final_cache_size_relative_to_available_space(@NativeType("thinlto_code_gen_t") long cg, @NativeType("unsigned int") int percentage) {
        $.thinlto_codegen_set_final_cache_size_relative_to_available_space(cg, percentage);
    }

    // --- [ thinlto_codegen_set_cache_entry_expiration ] ---

    /** {@code void thinlto_codegen_set_cache_entry_expiration(thinlto_code_gen_t cg, unsigned int expiration)} */
    public static void thinlto_codegen_set_cache_entry_expiration(@NativeType("thinlto_code_gen_t") long cg, @NativeType("unsigned int") int expiration) {
        $.thinlto_codegen_set_cache_entry_expiration(cg, expiration);
    }

    // --- [ thinlto_codegen_set_cache_size_bytes ] ---

    /** {@code void thinlto_codegen_set_cache_size_bytes(thinlto_code_gen_t cg, unsigned int max_size_bytes)} */
    public static void thinlto_codegen_set_cache_size_bytes(@NativeType("thinlto_code_gen_t") long cg, @NativeType("unsigned int") int max_size_bytes) {
        $.thinlto_codegen_set_cache_size_bytes(cg, max_size_bytes);
    }

    // --- [ thinlto_codegen_set_cache_size_megabytes ] ---

    /** {@code void thinlto_codegen_set_cache_size_megabytes(thinlto_code_gen_t cg, unsigned int max_size_megabytes)} */
    public static void thinlto_codegen_set_cache_size_megabytes(@NativeType("thinlto_code_gen_t") long cg, @NativeType("unsigned int") int max_size_megabytes) {
        $.thinlto_codegen_set_cache_size_megabytes(cg, max_size_megabytes);
    }

    // --- [ thinlto_codegen_set_cache_size_files ] ---

    /** {@code void thinlto_codegen_set_cache_size_files(thinlto_code_gen_t cg, unsigned int max_size_files)} */
    public static void thinlto_codegen_set_cache_size_files(@NativeType("thinlto_code_gen_t") long cg, @NativeType("unsigned int") int max_size_files) {
        $.thinlto_codegen_set_cache_size_files(cg, max_size_files);
    }

}