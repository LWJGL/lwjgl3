/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class LLVMInitialization {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        void InitializeCore(@FFMPointer long R);
        void InitializeTransformUtils(@FFMPointer long R);
        void InitializeScalarOpts(@FFMPointer long R);
        void InitializeObjCARCOpts(@FFMPointer long R);
        void InitializeVectorization(@FFMPointer long R);
        void InitializeInstCombine(@FFMPointer long R);
        void InitializeAggressiveInstCombiner(@FFMPointer long R);
        void InitializeIPO(@FFMPointer long R);
        void InitializeInstrumentation(@FFMPointer long R);
        void InitializeAnalysis(@FFMPointer long R);
        void InitializeIPA(@FFMPointer long R);
        void InitializeCodeGen(@FFMPointer long R);
        void InitializeTarget(@FFMPointer long R);
    }

    protected LLVMInitialization() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMInitializeCore ] ---

    /** {@code void LLVMInitializeCore(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeCore(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeCore(R);
    }

    // --- [ LLVMInitializeTransformUtils ] ---

    /** {@code void LLVMInitializeTransformUtils(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeTransformUtils(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeTransformUtils(R);
    }

    // --- [ LLVMInitializeScalarOpts ] ---

    /** {@code void LLVMInitializeScalarOpts(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeScalarOpts(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeScalarOpts(R);
    }

    // --- [ LLVMInitializeObjCARCOpts ] ---

    /** {@code void LLVMInitializeObjCARCOpts(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeObjCARCOpts(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeObjCARCOpts(R);
    }

    // --- [ LLVMInitializeVectorization ] ---

    /** {@code void LLVMInitializeVectorization(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeVectorization(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeVectorization(R);
    }

    // --- [ LLVMInitializeInstCombine ] ---

    /** {@code void LLVMInitializeInstCombine(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeInstCombine(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeInstCombine(R);
    }

    // --- [ LLVMInitializeAggressiveInstCombiner ] ---

    /** {@code void LLVMInitializeAggressiveInstCombiner(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeAggressiveInstCombiner(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeAggressiveInstCombiner(R);
    }

    // --- [ LLVMInitializeIPO ] ---

    /** {@code void LLVMInitializeIPO(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeIPO(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeIPO(R);
    }

    // --- [ LLVMInitializeInstrumentation ] ---

    /** {@code void LLVMInitializeInstrumentation(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeInstrumentation(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeInstrumentation(R);
    }

    // --- [ LLVMInitializeAnalysis ] ---

    /** {@code void LLVMInitializeAnalysis(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeAnalysis(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeAnalysis(R);
    }

    // --- [ LLVMInitializeIPA ] ---

    /** {@code void LLVMInitializeIPA(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeIPA(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeIPA(R);
    }

    // --- [ LLVMInitializeCodeGen ] ---

    /** {@code void LLVMInitializeCodeGen(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeCodeGen(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeCodeGen(R);
    }

    // --- [ LLVMInitializeTarget ] ---

    /** {@code void LLVMInitializeTarget(LLVMPassRegistryRef R)} */
    @Deprecated
    public static void LLVMInitializeTarget(@NativeType("LLVMPassRegistryRef") long R) {
        $.InitializeTarget(R);
    }

}