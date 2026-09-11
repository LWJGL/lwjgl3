/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMLLJIT {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long OrcCreateLLJITBuilder();
        void OrcDisposeLLJITBuilder(@FFMPointer long Builder);
        void OrcLLJITBuilderSetJITTargetMachineBuilder(@FFMPointer long Builder, @FFMPointer long JTMB);
        void OrcLLJITBuilderSetObjectLinkingLayerCreator(@FFMPointer long Builder, @FFMPointer long F, @FFMPointer long Ctx);
        @FFMPointer long OrcCreateLLJIT(@FFMPointer long Result, @FFMPointer long Builder);
        @FFMPointer long OrcDisposeLLJIT(@FFMPointer long J);
        @FFMPointer long OrcLLJITGetExecutionSession(@FFMPointer long J);
        @FFMPointer long OrcLLJITGetMainJITDylib(@FFMPointer long J);
        @FFMPointer long OrcLLJITGetTripleString(@FFMPointer long J);
        byte OrcLLJITGetGlobalPrefix(@FFMPointer long J);
        @FFMPointer long OrcLLJITMangleAndIntern(@FFMPointer long J, @FFMPointer long UnmangledName);
        @FFMPointer long OrcLLJITAddObjectFile(@FFMPointer long J, @FFMPointer long JD, @FFMPointer long ObjBuffer);
        @FFMPointer long OrcLLJITAddObjectFileWithRT(@FFMPointer long J, @FFMPointer long RT, @FFMPointer long ObjBuffer);
        @FFMPointer long OrcLLJITAddLLVMIRModule(@FFMPointer long J, @FFMPointer long JD, @FFMPointer long TSM);
        @FFMPointer long OrcLLJITAddLLVMIRModuleWithRT(@FFMPointer long J, @FFMPointer long JD, @FFMPointer long TSM);
        @FFMPointer long OrcLLJITLookup(@FFMPointer long J, @FFMPointer long Result, @FFMPointer long Name);
        @FFMPointer long OrcLLJITGetObjLinkingLayer(@FFMPointer long J);
        @FFMPointer long OrcLLJITGetObjTransformLayer(@FFMPointer long J);
        @FFMPointer long OrcLLJITGetIRTransformLayer(@FFMPointer long J);
        @FFMPointer long OrcLLJITGetDataLayoutStr(@FFMPointer long J);
    }

    protected LLVMLLJIT() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMOrcCreateLLJITBuilder ] ---

    /** {@code LLVMOrcLLJITBuilderRef LLVMOrcCreateLLJITBuilder(void)} */
    public static @NativeType("LLVMOrcLLJITBuilderRef") long LLVMOrcCreateLLJITBuilder() {
        return $.OrcCreateLLJITBuilder();
    }

    // --- [ LLVMOrcDisposeLLJITBuilder ] ---

    /** {@code void LLVMOrcDisposeLLJITBuilder(LLVMOrcLLJITBuilderRef Builder)} */
    public static void LLVMOrcDisposeLLJITBuilder(@NativeType("LLVMOrcLLJITBuilderRef") long Builder) {
        $.OrcDisposeLLJITBuilder(Builder);
    }

    // --- [ LLVMOrcLLJITBuilderSetJITTargetMachineBuilder ] ---

    /** {@code void LLVMOrcLLJITBuilderSetJITTargetMachineBuilder(LLVMOrcLLJITBuilderRef Builder, LLVMOrcJITTargetMachineBuilderRef JTMB)} */
    public static void LLVMOrcLLJITBuilderSetJITTargetMachineBuilder(@NativeType("LLVMOrcLLJITBuilderRef") long Builder, @NativeType("LLVMOrcJITTargetMachineBuilderRef") long JTMB) {
        $.OrcLLJITBuilderSetJITTargetMachineBuilder(Builder, JTMB);
    }

    // --- [ LLVMOrcLLJITBuilderSetObjectLinkingLayerCreator ] ---

    /** {@code void LLVMOrcLLJITBuilderSetObjectLinkingLayerCreator(LLVMOrcLLJITBuilderRef Builder, LLVMOrcObjectLayerRef (*) (void *, LLVMOrcExecutionSessionRef, char const *) F, void * Ctx)} */
    public static void LLVMOrcLLJITBuilderSetObjectLinkingLayerCreator(@NativeType("LLVMOrcLLJITBuilderRef") long Builder, @NativeType("LLVMOrcObjectLayerRef (*) (void *, LLVMOrcExecutionSessionRef, char const *)") LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction F, @NativeType("void *") long Ctx) {
        $.OrcLLJITBuilderSetObjectLinkingLayerCreator(Builder, F.address(), Ctx);
    }

    // --- [ LLVMOrcCreateLLJIT ] ---

    /** {@code LLVMErrorRef LLVMOrcCreateLLJIT(LLVMOrcLLJITRef * Result, LLVMOrcLLJITBuilderRef Builder)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcCreateLLJIT(@NativeType("LLVMOrcLLJITRef *") PointerBuffer Result, @NativeType("LLVMOrcLLJITBuilderRef") long Builder) {
        if (CHECKS) {
            check(Result, 1);
        }
        return $.OrcCreateLLJIT(memAddress(Result), Builder);
    }

    // --- [ LLVMOrcDisposeLLJIT ] ---

    /** {@code LLVMErrorRef LLVMOrcDisposeLLJIT(LLVMOrcLLJITRef J)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcDisposeLLJIT(@NativeType("LLVMOrcLLJITRef") long J) {
        return $.OrcDisposeLLJIT(J);
    }

    // --- [ LLVMOrcLLJITGetExecutionSession ] ---

    /** {@code LLVMOrcExecutionSessionRef LLVMOrcLLJITGetExecutionSession(LLVMOrcLLJITRef J)} */
    public static @NativeType("LLVMOrcExecutionSessionRef") long LLVMOrcLLJITGetExecutionSession(@NativeType("LLVMOrcLLJITRef") long J) {
        return $.OrcLLJITGetExecutionSession(J);
    }

    // --- [ LLVMOrcLLJITGetMainJITDylib ] ---

    /** {@code LLVMOrcJITDylibRef LLVMOrcLLJITGetMainJITDylib(LLVMOrcLLJITRef J)} */
    public static @NativeType("LLVMOrcJITDylibRef") long LLVMOrcLLJITGetMainJITDylib(@NativeType("LLVMOrcLLJITRef") long J) {
        return $.OrcLLJITGetMainJITDylib(J);
    }

    // --- [ LLVMOrcLLJITGetTripleString ] ---

    /** {@code char const * LLVMOrcLLJITGetTripleString(LLVMOrcLLJITRef J)} */
    public static @Nullable @NativeType("char const *") String LLVMOrcLLJITGetTripleString(@NativeType("LLVMOrcLLJITRef") long J) {
        var __result = $.OrcLLJITGetTripleString(J);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMOrcLLJITGetGlobalPrefix ] ---

    /** {@code char LLVMOrcLLJITGetGlobalPrefix(LLVMOrcLLJITRef J)} */
    public static @NativeType("char") byte LLVMOrcLLJITGetGlobalPrefix(@NativeType("LLVMOrcLLJITRef") long J) {
        return $.OrcLLJITGetGlobalPrefix(J);
    }

    // --- [ LLVMOrcLLJITMangleAndIntern ] ---

    /** {@code LLVMOrcSymbolStringPoolEntryRef LLVMOrcLLJITMangleAndIntern(LLVMOrcLLJITRef J, char const * UnmangledName)} */
    public static @NativeType("LLVMOrcSymbolStringPoolEntryRef") long LLVMOrcLLJITMangleAndIntern(@NativeType("LLVMOrcLLJITRef") long J, @NativeType("char const *") ByteBuffer UnmangledName) {
        if (CHECKS) {
            checkNT1(UnmangledName);
        }
        return $.OrcLLJITMangleAndIntern(J, memAddress(UnmangledName));
    }

    /** {@code LLVMOrcSymbolStringPoolEntryRef LLVMOrcLLJITMangleAndIntern(LLVMOrcLLJITRef J, char const * UnmangledName)} */
    public static @NativeType("LLVMOrcSymbolStringPoolEntryRef") long LLVMOrcLLJITMangleAndIntern(@NativeType("LLVMOrcLLJITRef") long J, @NativeType("char const *") CharSequence UnmangledName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(UnmangledName, true);
            var UnmangledNameEncoded = stack.getPointerAddress();
            return $.OrcLLJITMangleAndIntern(J, UnmangledNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcLLJITAddObjectFile ] ---

    /** {@code LLVMErrorRef LLVMOrcLLJITAddObjectFile(LLVMOrcLLJITRef J, LLVMOrcJITDylibRef JD, LLVMMemoryBufferRef ObjBuffer)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcLLJITAddObjectFile(@NativeType("LLVMOrcLLJITRef") long J, @NativeType("LLVMOrcJITDylibRef") long JD, @NativeType("LLVMMemoryBufferRef") long ObjBuffer) {
        return $.OrcLLJITAddObjectFile(J, JD, ObjBuffer);
    }

    // --- [ LLVMOrcLLJITAddObjectFileWithRT ] ---

    /** {@code LLVMErrorRef LLVMOrcLLJITAddObjectFileWithRT(LLVMOrcLLJITRef J, LLVMOrcResourceTrackerRef RT, LLVMMemoryBufferRef ObjBuffer)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcLLJITAddObjectFileWithRT(@NativeType("LLVMOrcLLJITRef") long J, @NativeType("LLVMOrcResourceTrackerRef") long RT, @NativeType("LLVMMemoryBufferRef") long ObjBuffer) {
        return $.OrcLLJITAddObjectFileWithRT(J, RT, ObjBuffer);
    }

    // --- [ LLVMOrcLLJITAddLLVMIRModule ] ---

    /** {@code LLVMErrorRef LLVMOrcLLJITAddLLVMIRModule(LLVMOrcLLJITRef J, LLVMOrcJITDylibRef JD, LLVMOrcThreadSafeModuleRef TSM)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcLLJITAddLLVMIRModule(@NativeType("LLVMOrcLLJITRef") long J, @NativeType("LLVMOrcJITDylibRef") long JD, @NativeType("LLVMOrcThreadSafeModuleRef") long TSM) {
        return $.OrcLLJITAddLLVMIRModule(J, JD, TSM);
    }

    // --- [ LLVMOrcLLJITAddLLVMIRModuleWithRT ] ---

    /** {@code LLVMErrorRef LLVMOrcLLJITAddLLVMIRModuleWithRT(LLVMOrcLLJITRef J, LLVMOrcResourceTrackerRef JD, LLVMOrcThreadSafeModuleRef TSM)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcLLJITAddLLVMIRModuleWithRT(@NativeType("LLVMOrcLLJITRef") long J, @NativeType("LLVMOrcResourceTrackerRef") long JD, @NativeType("LLVMOrcThreadSafeModuleRef") long TSM) {
        return $.OrcLLJITAddLLVMIRModuleWithRT(J, JD, TSM);
    }

    // --- [ LLVMOrcLLJITLookup ] ---

    /** {@code LLVMErrorRef LLVMOrcLLJITLookup(LLVMOrcLLJITRef J, LLVMOrcExecutorAddress * Result, char const * Name)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcLLJITLookup(@NativeType("LLVMOrcLLJITRef") long J, @NativeType("LLVMOrcExecutorAddress *") LongBuffer Result, @NativeType("char const *") ByteBuffer Name) {
        if (CHECKS) {
            check(Result, 1);
            checkNT1(Name);
        }
        return $.OrcLLJITLookup(J, memAddress(Result), memAddress(Name));
    }

    /** {@code LLVMErrorRef LLVMOrcLLJITLookup(LLVMOrcLLJITRef J, LLVMOrcExecutorAddress * Result, char const * Name)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcLLJITLookup(@NativeType("LLVMOrcLLJITRef") long J, @NativeType("LLVMOrcExecutorAddress *") LongBuffer Result, @NativeType("char const *") CharSequence Name) {
        if (CHECKS) {
            check(Result, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Name, true);
            var NameEncoded = stack.getPointerAddress();
            return $.OrcLLJITLookup(J, memAddress(Result), NameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMOrcLLJITGetObjLinkingLayer ] ---

    /** {@code LLVMOrcObjectLayerRef LLVMOrcLLJITGetObjLinkingLayer(LLVMOrcLLJITRef J)} */
    public static @NativeType("LLVMOrcObjectLayerRef") long LLVMOrcLLJITGetObjLinkingLayer(@NativeType("LLVMOrcLLJITRef") long J) {
        return $.OrcLLJITGetObjLinkingLayer(J);
    }

    // --- [ LLVMOrcLLJITGetObjTransformLayer ] ---

    /** {@code LLVMOrcObjectTransformLayerRef LLVMOrcLLJITGetObjTransformLayer(LLVMOrcLLJITRef J)} */
    public static @NativeType("LLVMOrcObjectTransformLayerRef") long LLVMOrcLLJITGetObjTransformLayer(@NativeType("LLVMOrcLLJITRef") long J) {
        return $.OrcLLJITGetObjTransformLayer(J);
    }

    // --- [ LLVMOrcLLJITGetIRTransformLayer ] ---

    /** {@code LLVMOrcIRTransformLayerRef LLVMOrcLLJITGetIRTransformLayer(LLVMOrcLLJITRef J)} */
    public static @NativeType("LLVMOrcIRTransformLayerRef") long LLVMOrcLLJITGetIRTransformLayer(@NativeType("LLVMOrcLLJITRef") long J) {
        return $.OrcLLJITGetIRTransformLayer(J);
    }

    // --- [ LLVMOrcLLJITGetDataLayoutStr ] ---

    /** {@code char const * LLVMOrcLLJITGetDataLayoutStr(LLVMOrcLLJITRef J)} */
    public static @Nullable @NativeType("char const *") String LLVMOrcLLJITGetDataLayoutStr(@NativeType("LLVMOrcLLJITRef") long J) {
        var __result = $.OrcLLJITGetDataLayoutStr(J);
        return memUTF8Safe(__result);
    }

}