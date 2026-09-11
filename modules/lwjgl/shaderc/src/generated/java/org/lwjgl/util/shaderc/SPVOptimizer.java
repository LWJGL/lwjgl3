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

public class SPVOptimizer {

    private static final SharedLibrary SHADERC = Library.loadNative(SPVOptimizer.class, "org.lwjgl.shaderc", Configuration.SPIRV_TOOLS_OPTIMIZER_LIBRARY_NAME, Shaderc::getLibrary);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(SHADERC, Shaderc.LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("spv")
    public interface Binding {
        @FFMPointer long OptimizerCreate(@FFMUnsigned int env);
        void OptimizerDestroy(@FFMPointer long optimizer);
        void OptimizerSetMessageConsumer(@FFMPointer long optimizer, @FFMNullable @FFMPointer long consumer);
        void OptimizerRegisterLegalizationPasses(@FFMPointer long optimizer);
        void OptimizerRegisterPerformancePasses(@FFMPointer long optimizer);
        void OptimizerRegisterSizePasses(@FFMPointer long optimizer);
        boolean OptimizerRegisterPassFromFlag(@FFMPointer long optimizer, @FFMPointer long flag);
        boolean OptimizerRegisterPassesFromFlags(@FFMPointer long optimizer, @FFMPointer long flags, long flag_count);
        boolean OptimizerRegisterPassesFromFlagsWhilePreservingTheInterface(@FFMPointer long optimizer, @FFMPointer long flags, long flag_count);
        int OptimizerRun(@FFMPointer long optimizer, @FFMPointer long binary, long word_count, @FFMPointer long optimized_binary, @FFMPointer long options);
    }

    /** Returns the shaderc {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return SHADERC;
    }

    protected SPVOptimizer() {
        throw new UnsupportedOperationException();
    }

    // --- [ spvOptimizerCreate ] ---

    /** {@code spv_optimizer_t * spvOptimizerCreate(spv_target_env env)} */
    public static @NativeType("spv_optimizer_t *") long spvOptimizerCreate(@NativeType("spv_target_env") int env) {
        return $.OptimizerCreate(env);
    }

    // --- [ spvOptimizerDestroy ] ---

    /** {@code void spvOptimizerDestroy(spv_optimizer_t * optimizer)} */
    public static void spvOptimizerDestroy(@NativeType("spv_optimizer_t *") long optimizer) {
        $.OptimizerDestroy(optimizer);
    }

    // --- [ spvOptimizerSetMessageConsumer ] ---

    /** {@code void spvOptimizerSetMessageConsumer(spv_optimizer_t * optimizer, spv_message_consumer consumer)} */
    public static void spvOptimizerSetMessageConsumer(@NativeType("spv_optimizer_t *") long optimizer, @Nullable @NativeType("spv_message_consumer") SPVMessageConsumer consumer) {
        $.OptimizerSetMessageConsumer(optimizer, memAddressSafe(consumer));
    }

    // --- [ spvOptimizerRegisterLegalizationPasses ] ---

    /** {@code void spvOptimizerRegisterLegalizationPasses(spv_optimizer_t * optimizer)} */
    public static void spvOptimizerRegisterLegalizationPasses(@NativeType("spv_optimizer_t *") long optimizer) {
        $.OptimizerRegisterLegalizationPasses(optimizer);
    }

    // --- [ spvOptimizerRegisterPerformancePasses ] ---

    /** {@code void spvOptimizerRegisterPerformancePasses(spv_optimizer_t * optimizer)} */
    public static void spvOptimizerRegisterPerformancePasses(@NativeType("spv_optimizer_t *") long optimizer) {
        $.OptimizerRegisterPerformancePasses(optimizer);
    }

    // --- [ spvOptimizerRegisterSizePasses ] ---

    /** {@code void spvOptimizerRegisterSizePasses(spv_optimizer_t * optimizer)} */
    public static void spvOptimizerRegisterSizePasses(@NativeType("spv_optimizer_t *") long optimizer) {
        $.OptimizerRegisterSizePasses(optimizer);
    }

    // --- [ spvOptimizerRegisterPassFromFlag ] ---

    /** {@code bool spvOptimizerRegisterPassFromFlag(spv_optimizer_t * optimizer, char const * flag)} */
    public static @NativeType("bool") boolean spvOptimizerRegisterPassFromFlag(@NativeType("spv_optimizer_t *") long optimizer, @NativeType("char const *") ByteBuffer flag) {
        if (CHECKS) {
            checkNT1(flag);
        }
        return $.OptimizerRegisterPassFromFlag(optimizer, memAddress(flag));
    }

    /** {@code bool spvOptimizerRegisterPassFromFlag(spv_optimizer_t * optimizer, char const * flag)} */
    public static @NativeType("bool") boolean spvOptimizerRegisterPassFromFlag(@NativeType("spv_optimizer_t *") long optimizer, @NativeType("char const *") CharSequence flag) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(flag, true);
            var flagEncoded = stack.getPointerAddress();
            return $.OptimizerRegisterPassFromFlag(optimizer, flagEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ spvOptimizerRegisterPassesFromFlags ] ---

    /** {@code bool spvOptimizerRegisterPassesFromFlags(spv_optimizer_t * optimizer, char const ** flags, size_t const flag_count)} */
    public static @NativeType("bool") boolean spvOptimizerRegisterPassesFromFlags(@NativeType("spv_optimizer_t *") long optimizer, @NativeType("char const **") PointerBuffer flags) {
        return $.OptimizerRegisterPassesFromFlags(optimizer, memAddress(flags), (long)flags.remaining());
    }

    // --- [ spvOptimizerRegisterPassesFromFlagsWhilePreservingTheInterface ] ---

    /** {@code bool spvOptimizerRegisterPassesFromFlagsWhilePreservingTheInterface(spv_optimizer_t * optimizer, char const ** flags, size_t const flag_count)} */
    public static @NativeType("bool") boolean spvOptimizerRegisterPassesFromFlagsWhilePreservingTheInterface(@NativeType("spv_optimizer_t *") long optimizer, @NativeType("char const **") PointerBuffer flags) {
        return $.OptimizerRegisterPassesFromFlagsWhilePreservingTheInterface(optimizer, memAddress(flags), (long)flags.remaining());
    }

    // --- [ spvOptimizerRun ] ---

    /** {@code spv_result_t spvOptimizerRun(spv_optimizer_t * optimizer, uint32_t const * binary, size_t const word_count, spv_binary * optimized_binary, spv_optimizer_options const options)} */
    public static @NativeType("spv_result_t") int spvOptimizerRun(@NativeType("spv_optimizer_t *") long optimizer, @NativeType("uint32_t const *") IntBuffer binary, @NativeType("spv_binary *") PointerBuffer optimized_binary, @NativeType("spv_optimizer_options const") long options) {
        if (CHECKS) {
            check(optimized_binary, 1);
        }
        return $.OptimizerRun(optimizer, memAddress(binary), (long)binary.remaining(), memAddress(optimized_binary), options);
    }

}